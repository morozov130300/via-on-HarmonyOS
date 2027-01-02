import { webview } from '@kit.ArkWeb'
import { sslSession } from './SslWhitelist'
import { PageTextCollector } from './DocumentBridge'
import { MarkerState } from './MarkerState'
import { CrxDocument } from '../crx/CrxDocument'
import { decodeUriPart } from './FileName'
import { image } from '@kit.ImageKit'
import { i18n } from '@kit.LocalizationKit'
import { util } from '@kit.ArkTS'
import { cryptoFramework } from '@kit.CryptoArchitectureKit'

export enum DownloadStatus {
  Running = 0,
  Completed = 1,
  Failed = 2,
  Canceled = 3,
  Paused = 4
}

@ObservedV2
export class NetworkLogEntry {
  id: number
  url: string
  resourceType: string
  media: boolean
  blocked: boolean
  timestamp: number
  // URL 中 host 段加粗：预先拆好三段供 UI 渲染
  urlHostPrefix: string
  urlHost: string
  urlHostSuffix: string

  constructor(id: number, url: string, resourceType: string, media: boolean, blocked: boolean, timestamp: number) {
    this.id = id
    this.url = url
    this.resourceType = resourceType
    this.blocked = blocked
    this.media = media
    this.timestamp = timestamp
    const schemeEnd = url.indexOf('://')
    if (schemeEnd < 0) {
      this.urlHostPrefix = url
      this.urlHost = ''
      this.urlHostSuffix = ''
    } else {
      const hostStart = schemeEnd + 3
      let hostEnd = url.length
      for (let i = hostStart; i < url.length; i++) {
        const ch = url.charAt(i)
        if (ch === '/' || ch === '?' || ch === '#') {
          hostEnd = i
          break
        }
      }
      if (hostEnd <= hostStart) {
        this.urlHostPrefix = url
        this.urlHost = ''
        this.urlHostSuffix = ''
      } else {
        this.urlHostPrefix = url.substring(0, hostStart)
        this.urlHost = url.substring(hostStart, hostEnd)
        this.urlHostSuffix = url.substring(hostEnd)
      }
    }
  }
}

@ObservedV2
export class TabItem {
  private static nextPageId: number = 1
  // 同一标签的各个文档容器共用标签编号，控制器及其回调按页面编号隔离。
  readonly id: number
  readonly pageId: number = TabItem.nextPageId++
  @Trace incognito: boolean
  @Trace webGeneration: number = 0
  @Trace title: string
  @Trace url: string
  @Trace progress: number
  @Trace adCount: number
  @Trace canBack: boolean
  @Trace canForward: boolean
  @Trace loading: boolean
  @Trace isError: boolean
  @Trace errorDesc: string
  @Trace initialUrl: string
  // 仅由扩展宿主创建，地址栏输入或恢复同一网址不授予扩展身份。
  crxSession: string = ''
  crxDocument?: CrxDocument
  @Trace matchOrdinal: number
  @Trace matchCount: number
  @Trace sniffedMedia: string[]
  @Trace networkLogs: NetworkLogEntry[]
  @Trace networkLogSequence: number
  // 字体缩放拖动实时预览：拖动中直接对当前 WebView 生效，
  // 不落库；页面跳转后重新应用正式缩放（此处 onPageBegin 清零）
  @Trace liveZoom: number = 0
  // 阅读模式激活标记：进入阅读模式成功置 true，退出或页面跳转（onPageBegin）清零
  @Trace readerActive: boolean = false
  @Trace readerDocumentVersion: number = 0
  // 标签捕获的站点图标
  @Trace icon: image.PixelMap | null
  @Trace iconHost: string = ''
  // 当前文档的站点采样色或阅读底色。空串表示使用默认底色。
  @Trace themeColor: string = ''
  // 新建窗口（window.open/onWindowNew 建出）的待定标签 url 为空，不代表主页——
  // 目标页落定前不呈现主页覆盖层（否则闪主页）。
  // 首个真实页面 commit 后即清除。
  @Trace pendingWindow: boolean = false
  savedWebState?: Uint8Array
  savedScroll?: webview.ScrollOffset
  // 从网页进入另一个容器时，旧的前进分支在当前位置截断。
  forwardLimit: number = -1
  directStart: boolean = false
  @Trace parked: boolean = false
  leftAt: number = 0
  // ArkWeb 初始 about:blank 文档「真实提交」标记（PC 自由窗口下提交晚于 onControllerAttached
  // 数秒）。提交前宿主 loadUrl 会被仍在排队的空白文档 abort（ERR_ABORTED），表现为冷启动后
  // 立刻搜索无响应；未提交期间 TabStore.navigate/gotoHome 先把目标记入 pendingLoad 排队，
  // 由 TabWeb 在初始文档提交完成（onPageEnd(about:blank)）时补载。
  initialDocCommitted: boolean = false
  startupHomeUrl: string = ''
  startupHomeConsumed: boolean = false
  pendingLoad: string = ''
  // 仅匹配本标签由外部指定的文件，刷新时仍按纯文本读取。
  externalTextUrl: string = ''
  prepareNavigation: ((url: string) => void) | undefined = undefined
  prepareBackNavigation: ((url: string) => void) | undefined = undefined
  private webController?: webview.WebviewController
  readonly pageText: PageTextCollector = new PageTextCollector()
  readonly marker: MarkerState = new MarkerState()
  private closed: boolean = false

  constructor(id: number, incognito: boolean) {
    this.id = id
    this.incognito = incognito
    this.title = ''
    this.url = ''
    this.progress = 0
    this.adCount = 0
    this.canBack = false
    this.canForward = false
    this.loading = false
    this.isError = false
    this.errorDesc = ''
    this.initialUrl = ''
    this.matchOrdinal = 0
    this.matchCount = 0
    this.sniffedMedia = []
    this.networkLogs = []
    this.networkLogSequence = 0
    this.icon = null
  }

  // 恢复历史会话时仅重建标签数据，首次使用才分配对应的 ArkWeb 控制器。
  get controller(): webview.WebviewController {
    if (!this.webController) {
      this.webController = new webview.WebviewController()
    }
    return this.webController
  }

  resetController(): void {
    try {
      this.webController?.stop()
    } catch (error) {
      console.warn(`stop tab ${this.id} before privacy switch failed`)
    }
    this.webController = undefined
    this.savedWebState = undefined
    this.savedScroll = undefined
    this.forwardLimit = -1
  }

  stopLoading(): void {
    if (!this.webController) {
      return
    }
    let progress = this.progress
    try {
      progress = this.webController.getProgress()
    } catch {
      // 无法读取内核进度时沿用最近一次进度回调。
    }
    if (!this.loading && progress >= 100) {
      return
    }
    try {
      this.webController.stop()
      this.loading = false
      this.progress = 100
    } catch {
      console.warn('stop page navigation failed')
    }
  }

  setPageActive(active: boolean): void {
    if (!active) {
      this.stopLoading()
      // 初始文档尚未提交时撤下容器，避免隐藏后首屏计时器重新发起请求。
      if (!this.initialDocCommitted) {
        this.park()
        return
      }
    }
    if (!this.webController || !this.prepareNavigation) {
      return
    }
    try {
      if (active) {
        this.webController.onActive()
      } else {
        this.marker.stop()
        sslSession.cancelTab(this.pageId)
        this.webController.onInactive()
      }
    } catch {
      console.warn('change web page activity failed')
    }
  }

  // 滚动位置独立于访问栈保存，超过内核建议的恢复大小时按地址重载。
  park(): void {
    if (this.parked || this.closed) {
      return
    }
    this.parked = true
    if (this.webController && this.initialDocCommitted && !this.isError) {
      try {
        const offset = this.webController.getPageOffset()
        this.savedScroll = offset.x !== 0 || offset.y !== 0 ? offset : undefined
      } catch {
        console.warn('save page scroll position failed')
      }
      try {
        const state = this.webController.serializeWebState()
        if (state.length > 0 && state.length <= 512 * 1024) {
          this.savedWebState = state
        }
      } catch {
        console.warn('save page history failed')
      }
    }
    this.initialUrl = this.url
    this.initialDocCommitted = false
    this.pendingLoad = ''
    this.loading = false
    this.progress = 100
    if (!this.savedWebState) {
      this.forwardLimit = -1
    }
    this.webController = undefined
    this.webGeneration++
  }

  isHomePage(): boolean {
    return this.url === '' || this.url === 'about:blank'
  }

  isClosed(): boolean {
    return this.closed
  }

  close(): void {
    if (this.closed) {
      return
    }
    this.closed = true
    this.crxDocument?.release()
    this.savedWebState = undefined
    this.savedScroll = undefined
    sslSession.detach(this.pageId)
    // ArkWeb 通过移除对应 TabContent 释放 Web 节点；不可调用未提供的 controller destroy API。
    // 主动停止关闭标签仍在进行的导航，避免移除后继续消耗资源。
    try {
      if (this.loading) {
        this.webController?.stop()
      }
    } catch (error) {
      console.warn(`stop closed tab ${this.id} failed`)
    }
  }
}

export class BookmarkRec {
  id: number
  title: string
  url: string
  folder: string
  // folder_id：0=根目录
  folderId: number
  // ordering：文件夹内排序，独立于 created
  ordering: number
  created: number
  updatedAt: number

  constructor() {
    this.id = -1
    this.title = ''
    this.url = ''
    this.folder = ''
    this.folderId = 0
    this.ordering = 0
    this.created = 0
    this.updatedAt = 0
  }

  static fromJson(obj: Record<string, Object>): BookmarkRec | null {
    const rec = new BookmarkRec()
    const id = obj['id']
    const title = obj['title']
    const url = obj['url']
    const folder = obj['folder']
    const folderId = obj['folderId']
    const ordering = obj['ordering']
    const created = obj['created']
    const updatedAt = obj['updatedAt']
    if (typeof id === 'number' && typeof title === 'string' && typeof url === 'string') {
      rec.id = id
      rec.title = title
      rec.url = url
      if (typeof folder === 'string') {
        rec.folder = folder
      }
      if (typeof folderId === 'number') {
        rec.folderId = folderId
      }
      if (typeof ordering === 'number') {
        rec.ordering = ordering
      }
      if (typeof created === 'number') {
        rec.created = created
      }
      if (typeof updatedAt === 'number') {
        rec.updatedAt = updatedAt
      }
      return rec
    }
    return null
  }
}

// 书签文件夹表记录
export class BookmarkFolderRec {
  id: number
  title: string
  parentId: number
  ordering: number
  created: number
  // 最后修改时间（lastModified）：输出 LAST_MODIFIED 用
  updatedAt: number

  constructor() {
    this.id = -1
    this.title = ''
    this.parentId = 0
    this.ordering = 0
    this.created = 0
    this.updatedAt = 0
  }

  static fromJson(obj: Record<string, Object>): BookmarkFolderRec | null {
    const rec = new BookmarkFolderRec()
    const id = obj['id']
    const title = obj['title']
    const parentId = obj['parentId']
    const ordering = obj['ordering']
    const created = obj['created']
    if (typeof id === 'number' && typeof title === 'string') {
      rec.id = id
      rec.title = title
      if (typeof parentId === 'number') {
        rec.parentId = parentId
      }
      if (typeof ordering === 'number') {
        rec.ordering = ordering
      }
      if (typeof created === 'number') {
        rec.created = created
      }
      return rec
    }
    return null
  }
}

export class HistoryRec {
  id: number
  title: string
  url: string
  visited: number

  constructor() {
    this.id = -1
    this.title = ''
    this.url = ''
    this.visited = 0
  }

  static fromJson(obj: Record<string, Object>): HistoryRec | null {
    const rec = new HistoryRec()
    const id = obj['id']
    const title = obj['title']
    const url = obj['url']
    const visited = obj['visited']
    if (typeof id === 'number' && typeof title === 'string' && typeof url === 'string') {
      rec.id = id
      rec.title = title
      rec.url = url
      if (typeof visited === 'number') {
        rec.visited = visited
      }
      return rec
    }
    return null
  }
}

export class DownloadRec {
  id: number
  url: string
  path: string
  mime: string
  size: number
  received: number
  status: DownloadStatus
  created: number
  errorMessage: string
  // downloader tasks 表列：引擎状态码（90/91/92/95/80/100/200+），0=非引擎托管
  state: number
  speed: number
  chunks: number
  flags: number
  priority: number
  header: string
  updatedAt: number

  constructor() {
    this.id = -1
    this.url = ''
    this.path = ''
    this.mime = ''
    this.size = 0
    this.received = 0
    this.status = DownloadStatus.Running
    this.created = 0
    this.errorMessage = ''
    this.state = 0
    this.speed = 0
    this.chunks = 1
    this.flags = 0
    this.priority = 0
    this.header = ''
    this.updatedAt = 0
  }

  static fromJson(obj: Record<string, Object>): DownloadRec | null {
    const rec = new DownloadRec()
    const id = obj['id']
    const url = obj['url']
    const path = obj['path']
    const mime = obj['mime']
    const size = obj['size']
    const received = obj['received']
    const status = obj['status']
    const created = obj['created']
    if (typeof id === 'number' && typeof url === 'string' && typeof path === 'string') {
      rec.id = id
      rec.url = url
      rec.path = path
      if (typeof mime === 'string') {
        rec.mime = mime
      }
      if (typeof size === 'number') {
        rec.size = size
      }
      if (typeof received === 'number') {
        rec.received = received
      }
      if (typeof status === 'number') {
        rec.status = status
      }
      if (typeof created === 'number') {
        rec.created = created
      }
      const errorMessage = obj['errorMessage']
      if (typeof errorMessage === 'string') {
        rec.errorMessage = errorMessage
      }
      const state = obj['state']
      if (typeof state === 'number') {
        rec.state = state
      }
      const speed = obj['speed']
      if (typeof speed === 'number') {
        rec.speed = speed
      }
      const chunks = obj['chunks']
      if (typeof chunks === 'number') {
        rec.chunks = chunks
      }
      const flags = obj['flags']
      if (typeof flags === 'number') {
        rec.flags = flags
      }
      const priority = obj['priority']
      if (typeof priority === 'number') {
        rec.priority = priority
      }
      const header = obj['header']
      if (typeof header === 'string') {
        rec.header = header
      }
      const updatedAt = obj['updatedAt']
      if (typeof updatedAt === 'number') {
        rec.updatedAt = updatedAt
      }
      return rec
    }
    return null
  }
}

// SiteConf 三态取值：0 = 跟随全局（无覆盖），1/2 = 开关两态覆盖
export const SITE_MODE_DEFAULT: number = 0
export const SITE_MODE_ON: number = 1
export const SITE_MODE_OFF: number = 2
// 权限类四态取值：0 跟随 / 1 允许 / 2 禁止 / 3 优先询问
export const SITE_PERM_ASK: number = 3

export class SiteSetting {
  host: string
  pcMode: boolean
  noImage: boolean
  allowAds: boolean
  forceDark: boolean
  // 网站设定 JavaScript：默认允许（true）
  javaScript: boolean
  // ---- SiteConf 扩展（单站点页）----
  // bit1：启用该网站的网站设定，未启用时各行为默认值
  enabled: boolean
  // 每站字体缩放，0 = 跟随全局
  fontZoom: number
  // 每站浏览器标识：'' = 跟随全局，'custom' = 自定义（customUa），其余为 UA_TABLE key
  uaMode: string
  // 每站自定义 UA
  customUa: string
  // 电脑模式
  desktopMode: number
  // 图像
  imageMode: number
  // JavaScript——0 跟随 / 1 允许 / 2 禁止
  javaScriptMode: number
  // 广告拦截
  adBlockMode: number
  // 隐身
  incognitoMode: number
  // 返回不重载
  backReloadMode: number
  // 页面重定向——0 跟随 / 1 允许 / 2 优先询问
  redirectMode: number
  // 权限四态（0 跟随 / 1 允许 / 2 禁止 / 3 优先询问）
  clipboardMode: number
  openAppMode: number
  geoMode: number
  cameraMode: number
  micMode: number

  constructor(host: string) {
    this.host = host
    this.pcMode = false
    this.noImage = false
    this.allowAds = false
    this.forceDark = false
    this.javaScript = true
    this.enabled = false
    this.fontZoom = 0
    this.uaMode = ''
    this.customUa = ''
    this.desktopMode = SITE_MODE_DEFAULT
    this.imageMode = SITE_MODE_DEFAULT
    this.javaScriptMode = SITE_MODE_DEFAULT
    this.adBlockMode = SITE_MODE_DEFAULT
    this.incognitoMode = SITE_MODE_DEFAULT
    this.backReloadMode = SITE_MODE_DEFAULT
    this.redirectMode = SITE_MODE_DEFAULT
    this.clipboardMode = SITE_MODE_DEFAULT
    this.openAppMode = SITE_MODE_DEFAULT
    this.geoMode = SITE_MODE_DEFAULT
    this.cameraMode = SITE_MODE_DEFAULT
    this.micMode = SITE_MODE_DEFAULT
  }

  // 全部字段均为默认值（无任何覆盖）时站点条目可删除；
  // 空判定用 (enabledFlags >> 1) == 0 —— 启用位(bit1)不计入
  isEmptyConf(): boolean {
    return this.customUa === '' && this.uaMode === '' && this.fontZoom === 0 &&
      this.desktopMode === SITE_MODE_DEFAULT && this.imageMode === SITE_MODE_DEFAULT &&
      this.javaScriptMode === SITE_MODE_DEFAULT && this.adBlockMode === SITE_MODE_DEFAULT &&
      this.incognitoMode === SITE_MODE_DEFAULT && this.backReloadMode === SITE_MODE_DEFAULT &&
      this.redirectMode === SITE_MODE_DEFAULT && this.clipboardMode === SITE_MODE_DEFAULT &&
      this.openAppMode === SITE_MODE_DEFAULT && this.geoMode === SITE_MODE_DEFAULT &&
      this.cameraMode === SITE_MODE_DEFAULT && this.micMode === SITE_MODE_DEFAULT
  }

  static fromJson(obj: Record<string, Object>): SiteSetting | null {
    const host = obj['host']
    if (typeof host !== 'string' || host === '') {
      return null
    }
    const setting = new SiteSetting(host)
    const pcMode = obj['pcMode']
    const noImage = obj['noImage']
    const allowAds = obj['allowAds']
    const forceDark = obj['forceDark']
    const javaScript = obj['javaScript']
    const enabled = obj['enabled']
    const fontZoom = obj['fontZoom']
    const uaMode = obj['uaMode']
    const customUa = obj['customUa']
    const desktopMode = obj['desktopMode']
    const imageMode = obj['imageMode']
    const javaScriptMode = obj['javaScriptMode']
    const adBlockMode = obj['adBlockMode']
    const incognitoMode = obj['incognitoMode']
    const backReloadMode = obj['backReloadMode']
    const redirectMode = obj['redirectMode']
    const clipboardMode = obj['clipboardMode']
    const openAppMode = obj['openAppMode']
    const geoMode = obj['geoMode']
    const cameraMode = obj['cameraMode']
    const micMode = obj['micMode']
    if (typeof enabled === 'boolean') {
      setting.enabled = enabled
    }
    if (typeof fontZoom === 'number' && fontZoom >= 0) {
      setting.fontZoom = fontZoom
    }
    if (typeof uaMode === 'string') {
      setting.uaMode = uaMode
    }
    if (typeof customUa === 'string') {
      setting.customUa = customUa
    }
    if (typeof desktopMode === 'number') {
      setting.desktopMode = desktopMode
    }
    if (typeof imageMode === 'number') {
      setting.imageMode = imageMode
    }
    if (typeof javaScriptMode === 'number') {
      setting.javaScriptMode = javaScriptMode
    }
    if (typeof adBlockMode === 'number') {
      setting.adBlockMode = adBlockMode
    }
    if (typeof incognitoMode === 'number') {
      setting.incognitoMode = incognitoMode
    }
    if (typeof backReloadMode === 'number') {
      setting.backReloadMode = backReloadMode
    }
    if (typeof redirectMode === 'number') {
      setting.redirectMode = redirectMode
    }
    if (typeof clipboardMode === 'number') {
      setting.clipboardMode = clipboardMode
    }
    if (typeof openAppMode === 'number') {
      setting.openAppMode = openAppMode
    }
    if (typeof geoMode === 'number') {
      setting.geoMode = geoMode
    }
    if (typeof cameraMode === 'number') {
      setting.cameraMode = cameraMode
    }
    if (typeof micMode === 'number') {
      setting.micMode = micMode
    }
    if (typeof pcMode === 'boolean') {
      setting.pcMode = pcMode
    }
    if (typeof noImage === 'boolean') {
      setting.noImage = noImage
    }
    if (typeof allowAds === 'boolean') {
      setting.allowAds = allowAds
    }
    if (typeof forceDark === 'boolean') {
      setting.forceDark = forceDark
    }
    if (typeof javaScript === 'boolean') {
      setting.javaScript = javaScript
    }
    return setting
  }
}

export class UserScriptRec {
  id: number
  name: string
  code: string
  enabled: boolean
  // 合并后的模式列表（JSON 数组串，includes=@include+@match，excludes=@exclude+@exclude-match）
  includes: string
  excludes: string
  // runAt（1=document-start/2=document-end/4=默认，打包位）与 grant 位（1=GM_setValue 已授予）
  runAt: number
  grantBits: number
  unwrap: boolean
  downloadUrl: string
  homepageUrl: string
  version: string
  // @require 解析结果（JSON 数组串）
  requires: string
  // script_id = MD5(来源 host + 脚本名)（isInstalled 的匹配键）
  scriptId: string
  lastUpdatedAt: number = 0
  userOverrides: string = ''
  // @icon 图标地址（icon_url 列）
  iconUrl: string
  // @supportURL 支持地址（support_url 列）
  supportUrl: string
  // @resource 解析结果（JSON 对象串 {资源名: 解析后 URL}，无资源为空串）
  resources: string
  // @noframes：仅在顶层页面运行，不在 frame/iframe 中运行（元数据标记，无需值）
  noframes: boolean

  constructor() {
    this.id = -1
    this.name = ''
    this.code = ''
    this.enabled = true
    this.includes = '[]'
    this.excludes = '[]'
    this.runAt = 4
    this.grantBits = 0
    this.unwrap = false
    this.downloadUrl = ''
    this.homepageUrl = ''
    this.version = ''
    this.requires = '[]'
    this.scriptId = ''
    this.iconUrl = ''
    this.supportUrl = ''
    this.resources = ''
    this.noframes = false
  }

  static fromJson(obj: Record<string, Object>): UserScriptRec | null {
    const rec = new UserScriptRec()
    const id = obj['id']
    const name = obj['name']
    const code = obj['code']
    const enabled = obj['enabled']
    const includes = obj['includes']
    const excludes = obj['excludes']
    const runAt = obj['runAt']
    const grantBits = obj['grantBits']
    const unwrap = obj['unwrap']
    const downloadUrl = obj['downloadUrl']
    const homepageUrl = obj['homepageUrl']
    const version = obj['version']
    if (typeof id === 'number' && typeof name === 'string' && typeof code === 'string') {
      rec.id = id
      rec.name = name
      rec.code = code
      if (typeof enabled === 'boolean') {
        rec.enabled = enabled
      }
      if (typeof includes === 'string') {
        rec.includes = includes
      }
      if (typeof excludes === 'string') {
        rec.excludes = excludes
      }
      if (typeof runAt === 'number') {
        rec.runAt = runAt
      }
      if (typeof grantBits === 'number') {
        rec.grantBits = grantBits
      }
      if (typeof unwrap === 'boolean') {
        rec.unwrap = unwrap
      }
      if (typeof downloadUrl === 'string') {
        rec.downloadUrl = downloadUrl
      }
      if (typeof homepageUrl === 'string') {
        rec.homepageUrl = homepageUrl
      }
      if (typeof version === 'string') {
        rec.version = version
      }
      const requires = obj['requires']
      if (typeof requires === 'string') {
        rec.requires = requires
      }
      const scriptId = obj['scriptId']
      if (typeof scriptId === 'string') {
        rec.scriptId = scriptId
      }
      const lastUpdatedAt = obj['lastUpdatedAt']
      if (typeof lastUpdatedAt === 'number') {
        rec.lastUpdatedAt = lastUpdatedAt
      }
      const overrides = obj['userOverrides']
      if (typeof overrides === 'string') {
        rec.userOverrides = overrides
      }
      const iconUrl = obj['iconUrl']
      if (typeof iconUrl === 'string') {
        rec.iconUrl = iconUrl
      }
      const supportUrl = obj['supportUrl']
      if (typeof supportUrl === 'string') {
        rec.supportUrl = supportUrl
      }
      const resources = obj['resources']
      if (typeof resources === 'string') {
        rec.resources = resources
      }
      const noframes = obj['noframes']
      if (typeof noframes === 'boolean') {
        rec.noframes = noframes
      }
      return rec
    }
    return null
  }
}

// MD5 十六进制小写（script_id 与 @resource 缓存文件名共用；失败返回空串）
export function md5Hex(text: string): string {
  if (text === '') {
    return ''
  }
  try {
    return digestHex('MD5', new util.TextEncoder().encodeInto(text))
  } catch (error) {
    return ''
  }
}

export function digestHex(algorithm: string, bytes: Uint8Array): string {
  const md = cryptoFramework.createMd(algorithm)
  md.updateSync({ data: bytes })
  const digest = md.digestSync().data
  let hex = ''
  for (let i = 0; i < digest.length; i++) {
    hex += (digest[i] < 16 ? '0' : '') + digest[i].toString(16)
  }
  return hex
}

// 规则匹配（模式与网址均小写化）：
// 空模式命中全部；/regex/ 为正则（未以 ^ 开头补 .*，未以 $ 结尾补 .*，非法正则不命中）；
// 不含 * 的模式要求与网址完全相等；含 * 走逐段回溯通配；
// 模式中 "://*." 位于下标 1~9 时，另以去首字符（即 "*."）再试一次
export function globMatches(pattern: string, url: string): boolean {
  const lowerPattern = pattern.toLowerCase()
  const lowerUrl = url.toLowerCase()
  if (lowerPattern.length === 0) {
    return true
  }
  if (lowerPattern.length >= 2 && lowerPattern.charAt(0) === '/' && lowerPattern.charAt(lowerPattern.length - 1) === '/') {
    let body = lowerPattern.charAt(1) !== '^' ? '.*' : ''
    body += lowerPattern.substring(1, lowerPattern.length - 1)
    if (lowerPattern.charAt(lowerPattern.length - 2) !== '$') {
      body += '.*'
    }
    try {
      return new RegExp(body).test(lowerUrl)
    } catch (error) {
      return false
    }
  }
  if (lowerPattern.indexOf('*') < 0) {
    return lowerPattern === lowerUrl
  }
  const starHostIndex = lowerPattern.indexOf('://*.')
  if (starHostIndex > 0 && starHostIndex < 10) {
    return wildcardOnlyMatch(lowerPattern, lowerUrl) ||
      wildcardOnlyMatch(lowerPattern.substring(starHostIndex + 3, starHostIndex + 5), lowerUrl)
  }
  return wildcardOnlyMatch(lowerPattern, lowerUrl)
}

// 仅 '*' 通配的逐段回溯匹配
export function wildcardOnlyMatch(pattern: string, text: string): boolean {
  let textIndex = 0
  let patternIndex = 0
  let lastStar = -1
  let starTextIndex = -1
  while (textIndex < text.length) {
    if (patternIndex < pattern.length && pattern.charAt(patternIndex) === text.charAt(textIndex)) {
      textIndex++
      patternIndex++
    } else if (patternIndex < pattern.length && pattern.charAt(patternIndex) === '*') {
      lastStar = patternIndex
      patternIndex++
      starTextIndex = textIndex
    } else {
      if (lastStar === -1) {
        return false
      }
      patternIndex = lastStar + 1
      starTextIndex++
      textIndex = starTextIndex
    }
  }
  while (patternIndex < pattern.length && pattern.charAt(patternIndex) === '*') {
    patternIndex++
  }
  return patternIndex === pattern.length
}

export function parseJsonArray(text: string): string[] {
  try {
    const parsed: object = JSON.parse(text)
    if (parsed instanceof Array) {
      const result: string[] = []
      for (let i = 0; i < parsed.length; i++) {
        if (typeof parsed[i] === 'string') {
          result.push(parsed[i])
        }
      }
      return result
    }
  } catch (error) {
  }
  return []
}

// @grant 位映射
export function grantBitOf(name: string): number {
  switch (name) {
    case 'GM_deleteValue':
      return 8
    case 'GM_getResourceText':
      return 32
    case 'GM_getResourceURL':
      return 16
    case 'GM_addStyle':
      return 64
    case 'GM_addElement':
      return 128
    case 'GM_xmlhttpRequest':
      return 256
    case 'GM_log':
      return 512
    case 'GM_setClipboard':
      return 1024
    case 'GM_info':
      return 524288
    case 'GM_getValue':
      return 2
    case 'GM_setValue':
      return 1
    case 'GM_listValues':
      return 4
    case 'GM_addValueChangeListener':
      return 8192
    case 'GM_removeValueChangeListener':
      return 16384
    case 'GM_registerMenuCommand':
      return 65536
    case 'GM_unregisterMenuCommand':
      return 131072
    case 'GM_notification':
      return 262144
    case 'GM_openInTab':
      return 32768
    case 'GM_download':
      return 2048
    case 'GM.getValue':
      return 2097152
    case 'GM.setValue':
      return 8388608
    case 'GM.listValues':
      return 4194304
    case 'GM.deleteValue':
      return 1048576
    case 'GM.addStyle':
      return 16777216
    case 'GM.addElement':
      return 33554432
    case 'GM.getResourceUrl':
      return 67108864
    case 'GM.openInTab':
      return 268435456
    case 'GM.registerMenuCommand':
      return 536870912
    case 'GM.setClipboard':
      return 1073741824
    case 'GM.notification':
      return 134217728
    case 'GM.xmlHttpRequest':
      return -2147483648
    case 'GM_info':
      return 4096
    case 'unsafeWindow':
    case 'none':
      return 0
    default:
      return 0
  }
}

// @require/@resource 相对地址解析——java.net.URL(base, spec) 语义：
// data: 直接返回；绝对 spec 原样；相对 spec = 基 origin + 基目录合并，并做 . / .. 段归一化
// （基址无路径时目录为根，如 https://example.com + lib.js → https://example.com/lib.js）；
// 基址缺失/非法且 spec 为相对地址时返回 null（调用方跳过）
function resolveRequireUrl(url: string, baseUrl: string): string | null {
  if (url.length > 5 && url.substring(0, 5).toLowerCase() === 'data:') {
    return url
  }
  if (/^[a-zA-Z][a-zA-Z0-9+.-]*:/.test(url)) {
    return url
  }
  if (url.startsWith('//')) {
    const colonIdx = baseUrl.indexOf('://')
    if (colonIdx < 0) {
      return null
    }
    return baseUrl.substring(0, colonIdx) + ':' + url
  }
  const schemeIdx = baseUrl.indexOf('://')
  if (baseUrl === '' || schemeIdx < 0) {
    return null
  }
  const originEnd = nextCharOf(baseUrl, schemeIdx + 3, '/?#')
  const origin = originEnd < 0 ? baseUrl : baseUrl.substring(0, originEnd)
  if (url.startsWith('/')) {
    return origin + url
  }
  const pathStart = originEnd < 0 ? baseUrl.length : originEnd
  const pathEnd = nextCharOf(baseUrl, pathStart, '?#')
  const basePath = pathEnd < 0 ? baseUrl.substring(pathStart) : baseUrl.substring(pathStart, pathEnd)
  let specPath = url
  let suffix = ''
  const queryIdx = url.indexOf('?')
  if (queryIdx >= 0) {
    specPath = url.substring(0, queryIdx)
    suffix = url.substring(queryIdx)
  }
  const dirIdx = basePath.lastIndexOf('/')
  const merged = dirIdx < 0 ? '/' + specPath : basePath.substring(0, dirIdx + 1) + specPath
  return origin + removeDotSegments(merged) + suffix
}

// 在 from 起始位置后查找首个属于 chars 的字符下标
function nextCharOf(text: string, from: number, chars: string): number {
  for (let i = from; i < text.length; i++) {
    if (chars.indexOf(text.charAt(i)) >= 0) {
      return i
    }
  }
  return -1
}

// RFC 3986 5.2.4：移除路径中的 . / .. 段（java.net.URL 相对解析的归一化行为）
function removeDotSegments(path: string): string {
  let output = ''
  let input = path
  while (input !== '') {
    if (input.startsWith('../')) {
      input = input.substring(3)
    } else if (input.startsWith('./')) {
      input = input.substring(2)
    } else if (input.startsWith('/./')) {
      input = '/' + input.substring(3)
    } else if (input === '/.') {
      input = '/'
    } else if (input.startsWith('/../')) {
      input = '/' + input.substring(4)
      output = removeLastSegment(output)
    } else if (input === '/..') {
      input = '/'
      output = removeLastSegment(output)
    } else if (input === '.' || input === '..') {
      input = ''
    } else {
      let idx = input.indexOf('/', 1)
      if (idx < 0) {
        idx = input.length
      }
      output += input.substring(0, idx)
      input = input.substring(idx)
    }
  }
  return output
}

function removeLastSegment(path: string): string {
  const idx = path.lastIndexOf('/')
  if (idx < 0) {
    return ''
  }
  return path.substring(0, idx)
}

// 解析用户脚本元数据块，未找到 ==/UserScript== 结束标记返回 null
export function parseUserScriptMeta(code: string, sourceUrl: string): UserScriptRec | null {
  if (code === null || code === '') {
    return null
  }
  const rec = new UserScriptRec()
  rec.code = code
  let fileName: string | null = null
  let sourceHost: string | null = null
  if (sourceUrl !== null && sourceUrl !== '') {
    const lastSlash = sourceUrl.lastIndexOf('/') + 1
    if (lastSlash !== 0 && lastSlash !== sourceUrl.length) {
      fileName = decodeUriPart(sourceUrl.substring(lastSlash).replace('.user.js', ''))
    }
    const schemeIdx = sourceUrl.indexOf('://')
    if (schemeIdx !== -1) {
      const hostStart = schemeIdx + 3
      let pathIdx = sourceUrl.indexOf('/', hostStart)
      if (pathIdx === -1) {
        pathIdx = sourceUrl.length
      }
      sourceHost = sourceUrl.substring(hostStart, pathIdx)
    }
    rec.downloadUrl = sourceUrl
  }
  const includes: string[] = []
  const matches: string[] = []
  const excludes: string[] = []
  const excludeMatches: string[] = []
  const requires: string[] = []
  const resourceMap: Record<string, string> = {} as Record<string, string>
  let localizedMetaName: string | null = null
  const lines = code.split('\n')
  // langTag = "name:" + 系统语言；country 识别 lang-COUNTRY 变体（zh-Hans-CN → CN）
  const sysLangSegments = i18n.System.getSystemLanguage().split('-')
  const langTag = `name:${sysLangSegments[0].toLowerCase()}`
  let sysCountry = ''
  if (sysLangSegments.length >= 3) {
    sysCountry = sysLangSegments[sysLangSegments.length - 1]
  } else if (sysLangSegments.length === 2 && sysLangSegments[1].length === 2 &&
    sysLangSegments[1] === sysLangSegments[1].toUpperCase()) {
    sysCountry = sysLangSegments[1]
  }
  let inMeta = false
  for (let i = 0; i < lines.length; i++) {
    const line = lines[i].trim()
    if (!inMeta) {
      if (line.startsWith('// ==UserScript==')) {
        inMeta = true
      }
      continue
    }
    if (line.startsWith('// ==/UserScript==')) {
      // 名称必填（本地化名 > @name > 来源文件名）；来源 host 允许为空
      // （编辑器新建脚本以 null 基址解析，仍须可保存）
      let name = localizedMetaName
      if (name === null) {
        name = fileName
      }
      if (name === null || name === '') {
        return null
      }
      rec.name = name
      rec.scriptId = md5Hex((sourceHost === null ? '' : sourceHost) + name)
      rec.includes = JSON.stringify(includes.concat(matches))
      rec.excludes = JSON.stringify(excludes.concat(excludeMatches))
      rec.requires = JSON.stringify(requires)
      if (Object.keys(resourceMap).length > 0) {
        rec.resources = JSON.stringify(resourceMap)
      }
      return rec
    }
    const metaMatch = /^\/\/[\s\u200B]*@(\S+)(?:[\s\u200B]+(.*))?$/.exec(line)
    if (metaMatch === null) {
      continue
    }
    const key = metaMatch[1]
    const value = metaMatch[2] ?? ''
    const trimmed = value.trim()
    if (key === 'unwrap') {
      rec.unwrap = true
    } else if (key === 'noframes') {
      // @noframes 仅顶层页面运行（同 unwrap 一样取元数据标记）
      rec.noframes = true
    } else if (trimmed !== '') {
      switch (key) {
        case 'exclude':
          excludes.push(trimmed)
          break
        case 'downloadURL':
          rec.downloadUrl = trimmed
          break
        case 'run-at':
          if (trimmed === 'document-start') {
            rec.runAt = 1
          } else if (trimmed === 'document-end' || trimmed === 'document-body') {
            rec.runAt = 2
          } else if (trimmed === 'context-menu') {
            rec.runAt = 8
          } else {
            rec.runAt = 4
          }
          break
        case 'supportURL':
          rec.supportUrl = trimmed
          break
        case 'exclude-match':
          excludeMatches.push(trimmed)
          break
        case 'resource': {
          // 值格式 "资源名 地址"（(\S+)\s+(.*)），地址按相对地址规则解析
          const resMatch = /^(\S+)\s+(.*)$/.exec(trimmed)
          if (resMatch !== null && resMatch[1] !== '') {
            const resolved = resolveRequireUrl(resMatch[2], sourceUrl)
            if (resolved !== null) {
              resourceMap[resMatch[1]] = resolved
            }
          }
          break
        }
        case 'icon':
          rec.iconUrl = trimmed
          break
        case 'name':
          fileName = trimmed
          break
        case 'grant':
          rec.grantBits |= grantBitOf(trimmed)
          break
        case 'match':
          matches.push(trimmed)
          break
        case 'version':
          rec.version = trimmed
          break
        case 'require': {
          // 解析失败（null）跳过
          const required = resolveRequireUrl(trimmed, sourceUrl)
          if (required !== null) {
            requires.push(required)
          }
          break
        }
        case 'namespace':
          break
        case 'homepageURL':
          rec.homepageUrl = trimmed
          break
        case 'include':
          includes.push(trimmed)
          break
        default:
          if (key.startsWith(langTag)) {
            // 首个 name:<系统语言>* 生效；其后仅精确语言键或
            // 国家变体（endsWith(country)，如 zh 系统 name:zh-CN）覆盖
            if (localizedMetaName === null || key === langTag ||
              (sysCountry !== '' && key.endsWith(sysCountry))) {
              localizedMetaName = trimmed
            }
          }
          break
      }
    }
  }
  return null
}

export class RuleEntry {
  domain: string
  isAllow: boolean

  constructor(domain: string, isAllow: boolean) {
    this.domain = domain
    this.isAllow = isAllow
  }

  static fromJson(obj: Record<string, Object>): RuleEntry | null {
    const domain = obj['domain']
    const isAllow = obj['isAllow']
    if (typeof domain === 'string' && typeof isAllow === 'boolean') {
      return new RuleEntry(domain, isAllow)
    }
    return null
  }
}

// 规则订阅条目：enabled/ruleCount/lastUpdate 可原地变更，
// 故加 V2 观测，使规则订阅页勾选、更新时间、规则数改动即时上屏
@ObservedV2
export class RuleSubEntry {
  readonly key: string
  @Trace name: string
  @Trace url: string
  @Trace enabled: boolean
  @Trace ruleCount: number
  @Trace lastUpdate: number
  readonly isPreset: boolean

  constructor(key: string, name: string, url: string, enabled: boolean, ruleCount: number, lastUpdate: number, isPreset: boolean) {
    this.key = key
    this.name = name
    this.url = url
    this.enabled = enabled
    this.ruleCount = ruleCount
    this.lastUpdate = lastUpdate
    this.isPreset = isPreset
  }
}

// 预设订阅 URL 与顺序（ZH 区域）
export const RULE_SUB_PRESETS: RuleSubEntry[] = [
  new RuleSubEntry('easylist', 'Easylist', 'https://easylist-downloads.adblockplus.org/easylist.txt', false, 0, 0, true),
  new RuleSubEntry('easylistchina', 'Easylist China', 'https://easylist-downloads.adblockplus.org/easylistchina.txt', false, 0, 0, true),
  new RuleSubEntry('cjx-annoyance', "CJX's Annoyance List", 'https://fastly.jsdelivr.net/gh/cjx82630/cjxlist/cjx-annoyance.txt', false, 0, 0, true),
  new RuleSubEntry('easyprivacy', 'Easylist Privacy', 'https://easylist-downloads.adblockplus.org/easyprivacy.txt', false, 0, 0, true),
  new RuleSubEntry('antiadblock', 'Easylist Warning Removal', 'https://easylist-downloads.adblockplus.org/antiadblockfilters.txt', false, 0, 0, true)
]

// 主页收藏独立存储，与书签是两个列表；icon 为本地图标文件路径
export class HomeFavRec {
  id: number
  title: string
  url: string
  icon: string
  position: number

  constructor() {
    this.id = -1
    this.title = ''
    this.url = ''
    this.icon = ''
    this.position = 0
  }
}
