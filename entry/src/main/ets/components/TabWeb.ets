import { showViaList } from './ViaListDialog'
import { ImmersiveLight } from '../common/ImmersiveLight'
import { CrxStore } from '../crx/CrxStore'
import { baseNameOrPath, decodedName, fileUriPath, imageNameFromUrl } from '../common/FileName'
import { formatDateStamp, formatTimeStamp } from '../common/DateFormat'
import { showViaToastOptions } from './ViaToast'
import { applyCookiePolicy } from '../common/WebCookie'
import { pasteboard, emitter, systemDateTime } from '@kit.BasicServicesKit'
import { showViaConfirm, ViaDialogCheck, ViaDialogText } from './ViaConfirmDialog'
import { WebMessageAction, WebMessageRate } from '../common/WebMessageRate'
import { common } from '@kit.AbilityKit'
import { abilityAccessCtrl, Permissions, PermissionRequestResult } from '@kit.AbilityKit'
import { webview, WebNetErrorList } from '@kit.ArkWeb'
import Logger from '../common/Logger'
import { http } from '@kit.NetworkKit'
import { copyLink, shareLink } from '../common/LinkShare'
import { fileIo } from '@kit.CoreFileKit'
import { picker } from '@kit.CoreFileKit'
import { image } from '@kit.ImageKit'
import lazy { decodeImageFile } from '../common/QrImageDecoder'
import lazy { QrImageGenerator } from '../common/QrImageGenerator'
import { camera, cameraPicker } from '@kit.CameraKit'
import { TabItem, NetworkLogEntry, globMatches, parseJsonArray, SiteSetting, SITE_MODE_ON, SITE_MODE_OFF, SITE_PERM_ASK } from '../common/Types'
import { computeDialogWidthVp } from './UiaDialogCard'
import { dialogTransition } from '../common/Transitions'
import { AppSettings } from '../common/Settings'
import { buildBlockedPageHtml, TYPE_ALL_MASK, TYPE_DOCUMENT } from '../common/AdBlock'
import { AdBlocker } from '../common/AdBlocker'
import { PageTimers } from '../common/PageTimers'
import { BrowserDb } from '../common/Database'
import { ensureHomeFaviconFallback, HOME_FAVICON_UPDATED_EVENT_ID, downloadFaviconCache,
  saveFaviconCache, faviconHost } from '../common/FavIcons'
import { TabStore } from '../common/TabStore'
import { hostOf, hostOfUrl, buildSearchUrl, isUrlLike, normalizeUrl, siteKeyOf, authorityOf } from '../common/SearchEngines'
import { availableImageSearchEngines } from '../common/ImageSearch'
import { RedirectControl } from '../common/RedirectControl'
import { Reader } from '../common/Reader'
import { DocumentDownloads, DownloadCoordinator } from '../common/Downloads'
import { BlobDownloader } from '../common/BlobDownloader'
import { DOCUMENT_BRIDGE_JS, DocumentRegistry, DocumentCommandQueue, inDocument } from '../common/DocumentBridge'
import { copyImageToPasteboard, saveImageToGallery, ensureImageVideoPermission } from '../common/ImageActions'
import { GmBridge, gmSecret, gmFakeTampermonkeyJs, gmSandboxJs, GmRequireStore } from '../common/GmRuntime'
import { FontStore } from '../common/FontStore'
import { NetMonitor } from '../common/NetState'
import { skipsMediaDetection, skipsUserScripts } from '../common/SiteRules'
import { ThemeColorCache } from '../common/ThemeColorCache'
import { usesHomeColors } from '../common/ChromeColors'
import { VideoOverlayState } from './VideoPlayerOverlay'
import { TranslateState } from './TranslatePanel'
import { openTranslateMenu } from './TranslateMenu'
import { FreeSelectState } from './FreeSelectPanel'
import { ContextMenuState, CtxMenuEntry, filterCtxEntries } from './ContextMenuPopup'
import { freeSelectArmJs } from '../common/FreeSelect'
import { UiaIcon } from './UiaIcon'
// 横滑指示层（返回图标 rotate180 复用）
// 横滑前进/后退状态机（网页+主页两触点共用）
import { SwipeNavGesture } from '../common/SwipeNavGesture'
// 横滑指示层（TabWeb/HomePage 共用）
import { SwipeNavIndicator } from './SwipeNavIndicator'
import lazy { PdfViewerView } from '../view/PdfViewerPage'
import { ACCELERATE_DECELERATE_CURVE } from '../common/Transitions'
import { SslWarning, sslSession } from '../common/SslWhitelist'
import { showSslWarning } from './SslWarningDialog'
// 严格 http:// 或 https:// 判定（blocker/jump 守卫，与 DeepLink 共用）
import { isJavaScriptUrl, isStrictHttp, UIA_CMD_EVENT_ID, UIA_REDIRECT_EVENT_ID, parseUiaDeepLink, parseAppLaunch,
  urlExtension } from '../common/DeepLink'
// 按档位分发拉起外部应用（openLink/makeCall/startAbility）
import { dispatchAppLaunch } from './AppLaunch'
// 主页文档（file:// 加载的生成页）与主页收藏长按菜单事件
import { HomeDocFile, HomeDocSource, isHomeDocUrl, homeDocSettingsSignature, parseHomeFavId, HOME_FAV_MENU_EVENT_ID,
  HOME_DOC_REQUEST_EVENT_ID } from '../common/HomePageDoc'
import { SuggestRequest, suggestSourceKeyOf, pushSuggestionsJs } from '../common/SearchSuggest'

// 桌面模式下保留首次测得的宽度，视口宽度至少为 1280。
const DESKTOP_ZOOM_JS: string = `
;(function () {
  function apply() {
    if (!document.head) return;
    let target = document.querySelector('meta[name=viewport][data-width]');
    if (!target) {
      target = document.createElement('meta');
      target.name = 'viewport';
      target.setAttribute('data-width', String(window.innerWidth));
    }
    document.querySelectorAll('meta[name=viewport]').forEach(item => {
      if (item !== target) item.remove();
    });
    target.content = 'width=' + Math.max(1280, Number(target.getAttribute('data-width')) || 0) + ', user-scalable=1';
    if (!target.parentNode) document.head.appendChild(target);
  }
  apply();
  if (document.readyState !== 'complete') window.addEventListener('load', apply, { once: true });
})();`

// 仅在作为独立文档打开时展示源码，不改变网页引用脚本和样式表时的类型。
const LOCAL_TEXT_EXTENSIONS: string[] = ['txt', 'text', 'asc', 'po', 'diff', 'log', 'inf', 'csv',
  'md', 'markdown', 'markdn', 'mdown', 'js', 'jscript', 'javascript', 'css']

// 媒体类资源扩展名白名单（75 项）
const MEDIA_EXTENSIONS: string[] = ['aa', 'aac', 'aax', 'act', 'aiff', 'amr', 'amv', 'ape', 'asf', 'au',
  'avi', 'awb', 'dat', 'dct', 'drc', 'dss', 'dvf', 'f4a', 'f4b', 'f4p', 'f4v', 'flac', 'flv', 'gsm',
  'iklax', 'ivs', 'm2ts', 'm2v', 'm3u8', 'm4a', 'm4b', 'm4p', 'm4v', 'mkv', 'mmf', 'mng', 'mogg', 'mov',
  'mp2', 'mp3', 'mp4', 'mpc', 'mpe', 'mpeg', 'mpg', 'mpv', 'msv', 'mts', 'mxf', 'nsf', 'nsv', 'oga',
  'ogg', 'ogv', 'opus', 'qt', 'ra', 'raw', 'rm', 'rmvb', 'roq', 'sln', 'svi', 'tta', 'vob', 'vox',
  'wav', 'webm', 'wma', 'wmv', 'wv', 'yuv', '3g2', '3gp', '8svx']

// 1x1 GIF 占位（像素级解码）
const GIF_PLACEHOLDER: Uint8Array = new Uint8Array([
  0x47, 0x49, 0x46, 0x38, 0x39, 0x61, 0x01, 0x00, 0x01, 0x00, 0x80, 0xFF,
  0x00, 0xC0, 0xC0, 0xC0, 0x00, 0x00, 0x00, 0x21, 0xF9, 0x04, 0x01, 0x00,
  0x00, 0x00, 0x00, 0x2C, 0x00, 0x00, 0x00, 0x00, 0x01, 0x00, 0x01, 0x00,
  0x00, 0x02, 0x02, 0x44, 0x01, 0x00, 0x3B
])

// @font-face ViaCustomFont + body 字体族 CSS（排除图标字体），__PATH__ 运行时替换
const CUSTOM_FONT_JS: string = '(function(){var i=\'via_custom_font\';var f=\'@font-face{font-family:ViaCustomFont;font-display:swap;src:url("__PATH__")}body,body :not(.bi):not(.bx):not(.bxr):not(.docon):not(.fa):not(.fab):not(.fad):not(.fal):not(.far):not(.fas):not(.glyphicon):not(.icon):not(.la):not(.las):not(.material-icons):not(.material-icons-outlined):not(.material-icons-round):not(.material-icons-sharp):not(.material-icons-two-tone):not(.material-symbols-outlined):not(.material-symbols-rounded):not(.material-symbols-sharp):not(.md):not(.typcn):not(.uni-btn-icon):not(.uni-icons):not(ion-icon):not(mat-icon):not(maticon):not(mdui-icon):not(i[data-feather]):not(span[data-feather]):not(i[class^="ri-"]):not(span[class^="ri-"]):not([class*="fa-"]):not([class*="mce-i-"]):not([class*=FONT]):not([class*=Font]):not([class*=ICON]):not([class*=Icon]):not([class*=arrow]):not([class*=font]):not([class*=icon]):not([class*=player]):not([class*=sf]){font-family:ViaCustomFont,system-ui,-apple-system,"Segoe UI",Roboto,"Helvetica Neue",Arial,"Noto Sans","Liberation Sans",sans-serif,"Apple Color Emoji","Segoe UI Emoji","Segoe UI Symbol","Noto Color Emoji"!important}\';var s=document.getElementById(i);if(s){s.innerHTML=f}else{s=document.createElement(\'style\');s.id=i;s.type=\'text/css\';s.innerHTML=f;(document.head||document.documentElement).appendChild(s)}})();'

interface ScriptRunMsg {
  request?: string
  index?: number
  lines?: string[]
  stage?: number
  main?: boolean
  blocked?: boolean
  failed?: number[]
  indices?: number[]
  url?: string
  action: number | string
  name?: string
  document?: string
  origin?: string
  remove?: boolean
  runAt: number
  from: string
  // window.top===window，@noframes 脚本过滤 iframe 用（旧桥消息缺省视为顶层）
  top?: boolean
  // 自由复制（action 121）选中文本
  text?: string
  active?: boolean
  paused?: boolean
  rate?: number
  currentTime?: number
  filter?: string
  session?: string
  target?: string
  duration?: number
  width?: number
  height?: number
  priority?: number
  area?: number
  locked?: boolean
}

// ArkWeb ProtectedResourceType 实际取值（SDK component/web.d.ts declare enum ProtectedResourceType）。
// onPermissionRequest 的 getAccessibleResource() 返回的是这些鸿蒙串；
// 与 Android 的 android.webkit.resource.* 不同，
// 直接比 Android 串会导致三个分支全部落空 → 空桶 → 静默 deny。
const PROTECTED_RES_VIDEO: string = 'TYPE_VIDEO_CAPTURE'
const PROTECTED_RES_AUDIO: string = 'TYPE_AUDIO_CAPTURE'

// 划词菜单自定义项 id（过滤系统 TRANSLATE 项后追加）：
// 搜索=划词搜索、查找=页内查找、翻译=划词翻译面板
const EDIT_MENU_ID_UIA_SEARCH: string = 'uia_search'
const EDIT_MENU_ID_UIA_FIND: string = 'uia_find'
const EDIT_MENU_ID_UIA_TRANSLATE: string = 'uia_translate'

// 「看图模式」脚本：收集页面 >99px 图片以 Viewer.js 画廊打开
// （window.open 经 onWindowNew 落为新标签）；无图片时 alert「无图片」
const PICTURE_MODE_JS: string =
  '(function(){var b=document.getElementsByTagName("img"),f=b.length,d=0,e=new Set,a=[];' +
  'a.push(\'<html><head><meta charset="utf-8"><meta name="viewport" content="width=device-width,initial-scale=1,user-scalable=1,minimal-ui"><title>Images</title>\');' +
  'a.push(\'<link href="https://fastly.jsdelivr.net/npm/viewerjs@1.11.7/dist/viewer.min.css" rel="stylesheet">\');' +
  'a.push(\'<script src="https://fastly.jsdelivr.net/npm/viewerjs@1.11.7/dist/viewer.min.js">\\x3c/script>\');' +
  'a.push(\'<style type="text/css">*{padding:0;margin:0}body{background-color:#fff}p{color:#000}@media (prefers-color-scheme:dark){body{background-color:#000}p{color:#fff}}#images img{display:block;margin:auto;text-align:center;max-width:100%}.viewer-backdrop{background-color:rgba(0,0,0,.9)}.viewer-toolbar>ul>li{width:32px;height:32px;padding:4px;box-sizing:border-box}.viewer-download{content:"Download";background-color:transparent;background-image:url(\\\'data:image/svg+xml,%3Csvg xmlns="http://www.w3.org/2000/svg" viewBox="-494 -494 1500 1500"%3E%3Cpath fill="%23fff" d="M288 32c0-17.7-14.3-32-32-32s-32 14.3-32 32l0 242.7-73.4-73.4c-12.5-12.5-32.8-12.5-45.3 0s-12.5 32.8 0 45.3l128 128c12.5 12.5 32.8 12.5 45.3 0l128-128c12.5-12.5 12.5-32.8 0-45.3s-32.8-12.5-45.3 0L288 274.7 288 32zM64 352c-35.3 0-64 28.7-64 64l0 32c0 35.3 28.7 64 64 64l384 0c35.3 0 64-28.7 64-64l0-32c0-35.3-28.7-64-64-64l-101.5 0-45.3 45.3c-25 25-65.5 25-90.5 0L165.5 352 64 352zm368 56a24 24 0 1 1 0 48 24 24 0 1 1 0-48z"/%3E%3C/svg%3E\\\');background-repeat:no-repeat;background-size:32px;color:transparent;display:block;font-size:0;line-height:0}</style>\');' +
  'a.push("</head><body>");a.push(\'<div><ul id="images">\');' +
  'for(var c=0;c<f;c++)e.has(b[c].src)||(e.add(b[c].src),b[c].src&&99<b[c].height&&99<b[c].width&&(a.push(\'<li><img src="\'+b[c].src+\'"/></li>\'),d++));' +
  'a.push("</ul></div>");' +
  '0==d?alert("无图片"):(a.push(\'<script>var viewer = new Viewer(document.getElementById("images"), {toolbar: {zoomIn: true, zoomOut: true, oneToOne: true, reset: true, prev: true, next: true, rotateLeft: true\'),a.push("},});\\x3c/script>"),a.push("</body></html>"),b=window.open(""),' +
  'b.document.write(a.join("")),b.focus())})();'

// window.uia 桥对象（postMessage 通道；桥名统一 uia）
class ViaBridge {
  handler: (msg: string) => void = (): void => {
  }
  callHandler: (msg: string) => string = (_msg: string): string => 'null'

  postMessage(msg: string): void {
    this.handler(msg)
  }

  send(msg: string): void {
    this.handler(msg)
  }

  call(msg: string): string {
    return this.callHandler(msg)
  }
}

// 各标签按主机共享频率，提示和确认各自计时。
const alertRate = new WebMessageRate()
const confirmRate = new WebMessageRate()

@ComponentV2
export struct TabWeb {
  private closeWebMessage?: () => void
  @Param @Require tab: TabItem
  @Param @Require isPageVisible: () => boolean
  @Local settings: AppSettings = AppSettings.getInstance()
  private adBlocker: AdBlocker = AdBlocker.getInstance()
  private db: BrowserDb = BrowserDb.getInstance()
  @Param tabStore: TabStore = TabStore.getInstance()
  @Local privacyScripts: Array<ScriptItem> = []
  @Local crxStore: CrxStore = CrxStore.getInstance()
  private documentDownloads: DocumentDownloads = new DocumentDownloads()

  @Computed
  get documentScripts(): ScriptItem[] {
    if (!this.settings.crxEnabled) {
      return this.privacyScripts
    }
    const scripts = this.privacyScripts.slice()
    for (const ext of this.crxStore.items) {
      if (ext.enabled && (!this.tab.incognito || ext.prefs.privateMode) && ext.injection) {
        scripts.push({ script: ext.injection, scriptRules: ['*'] })
      }
    }
    return scripts
  }
  @Computed
  get activeNightMode(): boolean {
    const epoch: number = this.settings.colorEpoch
    return epoch >= 0 && this.settings.isNightActive()
  }
  private schemeHandler: webview.WebSchemeHandler = new webview.WebSchemeHandler()

  // onInterceptRequest 已记录的 URL 时间戳：SchemeHandler 侧据此去重，
  // 避免同一次请求（拦截器放行后继续走网络栈）在日志里记两遍
  private interceptRecordedAt: Map<string, number> = new Map()
  private viaBridge: ViaBridge = new ViaBridge()
  private documents: DocumentRegistry = new DocumentRegistry()
  private documentCommands: DocumentCommandQueue = new DocumentCommandQueue()
  private activeVideoDocument: string = ''
  private activeVideoTarget: string = ''
  private activeVideoPriority: number = 0
  private activeVideoArea: number = 0
  private activeVideoPaused: boolean = true
  // window.via_gm GM_* 分派桥（每 tab 一实例）
  private gmBridge: GmBridge = new GmBridge()
  // Web 获焦时按键先经宿主分发再进网页
  @Param onPcKey: (event: KeyEvent) => boolean = (_event: KeyEvent): boolean => false
  // 页面回调：仅模式2 且已隐藏时确保 FAB 显示
  @Param onPageSettle: () => void = (): void => {}
  // 网页进度（0..100）→ 宿主顶部加载进度条
  @Param onLoadProgress: (webProgress: number) => void = (_webProgress: number): void => {}
  @Param onReaderReady: () => void = (): void => {}
  // 定制菜单（37）等菜单条目跳转设置页，经 Index.openPage 导航
  @Param onOpenPage: (page: string) => void = (page: string): void => {}
  // 划词菜单「查找」→ 打开页内查找条并预填划词文本（经 Index.openFindBar）
  @Param onFindInPage: (text: string) => void = (text: string): void => {}
  // —— 竖滑隐藏操作栏触摸转发。ArkWeb 原生层吃事件、父容器手势收不到，
  // 故在 Web 组件上并行挂 PanGesture（All 方向，与横滑前进/后退共存），把
  // down/move/up/cancel 喂给 Index 注入的状态机。
  @Param onAutoHideTouch: (action: number, x: number, y: number) => void =
    (_action: number, _x: number, _y: number): void => {}
  // file:// 且 .pdf → 内嵌全屏 PdfViewerView 查看器
  @Local pdfPreviewPath: string = ''
  @Local pdfPreviewName: string = ''
  // 首个页面加载完成时清一次历史：抵消 ArkWeb 初始 about:blank 入栈导致的
  // 「新标签第一个页面就显示可后退」。
  private clearHistoryOnce: boolean = false
  // 当前显示的是主页文档（主页标签以 file:// 生成页呈现主页）
  private homeDocAlive: boolean = false
  private homeDocLoaded: boolean = false
  private homeSuggestRequest: SuggestRequest = new SuggestRequest()
  private timers: PageTimers = new PageTimers()
  private viewGeneration: number = 0
  private pageProbe = (js: string): Promise<string> => this.tab.controller.runJavaScript(js)

  private releasePageProbe(): void {
    const source = HomeDocSource.getInstance()
    if (source.pageProbe === this.pageProbe) {
      source.pageProbe = null
    }
  }
  // 主页设置变化后的延迟重载计时器（-1 = 无待执行）
  private homeDocReloadTimer: number = -1
  // 主页相关设置签名：变化即重新生成并重载主页文档
  @Computed
  get homeDocSettingsSig(): string {
    return homeDocSettingsSignature(this.settings)
  }
  // emitter.off 必须带回调引用，否则会摘掉同事件 ID 的全部监听（其他标签页、主页预览等）
  private onFaviconUpdated: () => void = (): void => {
    this.onHomeFavsChanged()
  }
  private onDocRequest: () => void = (): void => {
    if (this.tabStore.current() === this.tab) {
      this.ensureHomeDoc(true)
    }
  }

  @Monitor('homeDocSettingsSig')
  onHomeDocSettingsChanged(): void {
    // 设置变化（含清除图标缓存）后重新读取收藏并重写文档；
    // 正在显示的主页延迟重载一次，使改动立即呈现（连续调节时合并为最后一次）
    HomeDocSource.getInstance().invalidate()
    this.ensureHomeDoc(false)
    if (this.homeDocReloadTimer !== -1) {
      this.timers.cancel(this.homeDocReloadTimer)
    }
    this.homeDocReloadTimer = this.timers.schedule((): void => {
      this.homeDocReloadTimer = -1
      this.ensureHomeDoc(true)
    }, 250)
  }

  aboutToDisappear(): void {
    this.crxStore.disconnect(this.tab.controller)
    this.viewGeneration++
    this.timers.clear()
    this.builtinDocTimer = -1
    this.initialDocFallbackTimer = -1
    this.homeDocReloadTimer = -1
    this.releasePageProbe()
    if (this.tab.prepareNavigation === this.prepareNavigation) {
      this.tab.prepareNavigation = undefined
    }
    if (this.tab.prepareBackNavigation === this.prepareBackNavigation) {
      this.tab.prepareBackNavigation = undefined
    }
    this.cancelColorSample()
    this.closeWebMessage?.()
    sslSession.detach(this.tab.pageId)
    this.tab.pageText.cancel()
    this.documents.clear()
    this.documentCommands.clear()
    this.tab.marker.resetForDocument()
    BlobDownloader.getInstance().releaseDocument(this.tab.pageId, '')
    emitter.off(HOME_FAVICON_UPDATED_EVENT_ID, this.onFaviconUpdated)
    emitter.off(HOME_DOC_REQUEST_EVENT_ID, this.onDocRequest)
    ContextMenuState.getInstance().hideIfOwner(this.ctxOwner())
    this.homeSuggestRequest.cancel()
  }

  private needsHomeDoc(): boolean {
    return this.settings.homepageMode === 0 && this.tab.isHomePage() && !this.tab.pendingWindow && !this.tab.parked
  }

  // 生成主页文档（仅默认主页模式且标签在主页时）。
  // reload=false：只重写文件，正在显示的主页不重载，下次加载主页时生效；
  // reload=true：收藏变化或回主页，重写后立即加载
  private ensureHomeDoc(reload: boolean): void {
    // 新建窗口标签在目标页落定前 URL 为空，但不是主页标签，不能向其 WebView 载入主页文档
    if (!this.needsHomeDoc()) {
      return
    }
    const ctx = this.getUIContext().getHostContext()
    if (ctx === undefined) {
      return
    }
    const generation = this.viewGeneration
    HomeDocSource.getInstance().ensure(ctx, this.settings).then((url: string): void => {
      if (generation !== this.viewGeneration || !this.needsHomeDoc() || (this.homeDocAlive && !reload)) {
        return
      }
      if (url === '') {
        // 主页文档生成失败：回主页路径下页面空白时先回空白页
        if (reload && !this.homeDocAlive) {
          this.loadHomeDoc('')
        }
        return
      }
      this.loadHomeDoc(url)
    }).catch(() => {
      console.error('prepare home document failed')
    })
  }

  // 主页文档无站点：无条件恢复系统默认 UA。桌面 UA 下页面不按 viewport meta 布局（按 980px 宽），
  // 主页会被整页缩小；且内核对 UA 的记忆可跨 WebView 实例保留，不能按本地记录判等跳过。
  private resetUaForHome(): void {
    try {
      this.tab.controller.setCustomUserAgent('')
      this.lastAppliedUa = ''
    } catch (error) {
      console.error('reset user agent failed')
    }
  }

  private loadHomeDoc(url: string): void {
    // 主页文档无站点：先恢复系统默认 UA
    this.resetUaForHome()
    try {
      if (this.homeDocAlive && url !== '' && this.tab.controller.getUrl() === url) {
        this.tab.controller.refresh()
      } else {
        this.tab.controller.loadUrl(url === '' ? 'about:blank' : url)
      }
      // 组件自带的初始空白文档也在历史栈里，首次加载主页文档后清一次
      if (url !== '' && !this.homeDocLoaded) {
        this.homeDocLoaded = true
        this.clearHistoryOnce = true
        this.restoreScroll(500)
      }
    } catch (error) {
      console.error('load home doc failed')
    }
  }

  private onHomeFavsChanged(): void {
    HomeDocSource.getInstance().invalidate()
    this.ensureHomeDoc(true)
  }

  // 页面给出的触屏图标地址按当前页面来源解析为 http(s) 绝对地址
  private resolveTouchIconUrl(iconUrl: string, pageUrl: string): string {
    const raw = iconUrl.trim()
    if (raw === '') {
      return ''
    }
    let resolved = raw
    const schemeEnd = pageUrl.indexOf('://')
    if (schemeEnd > 0) {
      if (raw.startsWith('//')) {
        resolved = `${pageUrl.substring(0, schemeEnd)}:${raw}`
      } else if (raw.startsWith('/')) {
        const hostStart = schemeEnd + 3
        const pathStart = pageUrl.indexOf('/', hostStart)
        const origin = pathStart > 0 ? pageUrl.substring(0, pathStart) : pageUrl
        resolved = `${origin}${raw}`
      }
    }
    if (resolved.startsWith('http://') || resolved.startsWith('https://')) {
      return resolved
    }
    return ''
  }

  // 站点未声明触屏图标时，页面落定后把内核 favicon 回调已落盘的站点图标压平
  // 写入主页图标缓存；延迟执行给触屏图标下载让路，已有文件不覆盖
  private fallbackHomeIcon(pageUrl: string): void {
    if (pageUrl === '' || !(pageUrl.startsWith('http://') || pageUrl.startsWith('https://'))) {
      return
    }
    const ctx = this.getUIContext().getHostContext()
    if (ctx === undefined) {
      return
    }
    this.timers.schedule((): void => {
      ensureHomeFaviconFallback(pageUrl, ctx.filesDir).then(async (saved: string): Promise<void> => {
        if (saved === '') {
          return
        }
        await BrowserDb.getInstance().setHomeFavIconByUrl(pageUrl, saved)
        emitter.emit({ eventId: HOME_FAVICON_UPDATED_EVENT_ID })
      }).catch(() => {
      })
    }, 3000)
  }

  // 主页文档开始加载：标签保持主页态
  private onHomeDocBegin(): void {
    this.homeDocAlive = true
    HomeDocSource.getInstance().pageProbe = this.pageProbe
    this.tab.url = ''
    this.firstPageCommitted = true
    this.tab.loading = true
    this.tab.isError = false
    this.tab.sniffedMedia = []
    this.tab.liveZoom = 0
    this.tab.readerActive = false
    this.tab.readerDocumentVersion++
    this.tabStore.snapshot(this.settings)
    this.cancelColorSample()
    this.tab.themeColor = ''
    this.updateNavState()
    this.onPageSettle()
  }

  private onHomeDocEnd(): void {
    this.homeDocAlive = true
    this.tab.url = ''
    this.tabStore.snapshot(this.settings)
    this.tab.loading = false
    this.tab.progress = 100
    this.onLoadProgress(100)
    if (this.clearHistoryOnce) {
      this.clearHistoryOnce = false
      try {
        this.tab.controller.clearHistory()
      } catch (error) {
        console.error('clear home doc history failed')
      }
    }
    this.updateNavState()
    // 历史栈返回的主页文档带着离开时的站点 UA（按 980px 宽布局）：落定后复位，
    // 内核随即按默认 UA 重载当前文档（即主页自身）。回调外发起，避免打断进行中的导航
    if (this.lastAppliedUa !== '') {
      this.timers.schedule((): void => {
        this.resetUaForHome()
      }, 0)
    }
  }

  // 主页页内搜索框建议（action 106）：网络建议回推给页内 OpenSuggestion
  private pushHomeSuggestions(text: string): void {
    if (!this.homeDocAlive) {
      return
    }
    const query = text.trim()
    const sourceKey = suggestSourceKeyOf(this.settings.engineKey)
    if (query === '' || sourceKey === '' || !this.settings.isNetworkSuggestOn() || query.length > 200) {
      this.homeSuggestRequest.cancel()
      this.runHomeSuggestJs([])
      return
    }
    this.homeSuggestRequest.fetch(sourceKey, query).then((words: string[]): void => {
      this.runHomeSuggestJs(words)
    }).catch((): void => {
    })
  }

  private runHomeSuggestJs(words: string[]): void {
    if (!this.homeDocAlive) {
      return
    }
    this.tab.controller.runJavaScript(pushSuggestionsJs(words)).catch((): void => {
    })
  }

  // 主页收藏链接（href 为收藏 id）：当前标签打开该收藏网址
  private openHomeFavLink(url: string): boolean {
    const id = parseHomeFavId(url)
    if (id < 0) {
      return false
    }
    const fav = HomeDocSource.getInstance().favById(id)
    if (fav !== null && fav.url !== '' && !isJavaScriptUrl(fav.url)) {
      const target = fav.url
      if (this.tabStore.openFromHome(this.tab, target)) {
        return true
      }
      // 拦截回调内直接 loadUrl 会使内核重载当前文档并打断这次导航，
      // 延后到回调之外发起
      this.timers.schedule((): void => {
        if (this.isCurrentTab()) {
          this.tabStore.navigate(target)
        }
      }, 0)
    }
    return true
  }

  // 主页收藏长按：交给主页收藏菜单宿主（HomeFavHost）弹出
  private openHomeFavMenu(link: string, xWindowVp: number, yWindowVp: number): boolean {
    const id = parseHomeFavId(link)
    if (id < 0) {
      return false
    }
    emitter.emit({ eventId: HOME_FAV_MENU_EVENT_ID },
      { data: { 'owner': this.ctxOwner(), 'id': `${id}`, 'x': `${xWindowVp}`, 'y': `${yWindowVp}` } })
    return true
  }
  // 组件自带 about:blank 文档（Web({ src: 'about:blank' })）的生命周期窗口。
  // 这段窗口内的页面回调必须忽略，
  // 否则会把已恢复的 tab.url 顶成 about:blank（主页覆盖层闪出、快照写成空 URL）。
  // 该文档落定（onPageEnd）后才是真正的首屏加载时机，见 loadInitialUrl。
  private builtinDocAlive: boolean = true
  // 初始 about:blank 文档的「真实提交」已见标记（onPageBegin/onPageEnd 谁先见谁触发）。
  // 与 builtinDocAlive 区分：后者只是 UI 状态闸（400ms 兜底即翻转），不代表提交已发生；
  // PC 上提交可晚至 attach 后数秒，此间宿主 loadUrl 必被 abort，故补载只认本标记。
  private initialDocSeen: boolean = false
  // 极端不回调（onPageBegin/onPageEnd 都不来）时的放行兜底计时器
  private initialDocFallbackTimer: number = -1
  // 组件属性回调之外的兜底计时器：初始空白文档若不回调 onPageEnd，也要能推进首屏
  private builtinDocTimer: number = -1
  // 本标签首个真实页面已提交（onPageBegin 见到非初始空白文档）。
  // 此前 Web 透明且无内容，视口由不透明底色垫住，不透出下层。
  @Local firstPageCommitted: boolean = false
  // 首屏 initialUrl 只加载一次（onPageEnd 与兜底计时器谁先到谁执行）
  private initialUrlLoaded: boolean = false
  private initialSrc: string = 'about:blank'
  // 恢复调用返回时尚未提交目标文档，不能把随后提交的空白页写入标签。
  private restoringHistory: boolean = false
  // 本组件持有指示层的可视载体与横滑状态机实例。
  @Local swipeIndicatorVisible: boolean = false
  @Local swipeIndicatorShift: number = 0
  @Local swipeIndicatorAlpha: number = 1
  @Local swipeIndicatorForward: boolean = false
  private swipeNavWidth: number = 0
  private swipeNavHeight: number = 0
  private swipeNav: SwipeNavGesture = new SwipeNavGesture(4, 500)
  // —— 权限询问弹窗 ——
  @Local permDialogTitle: string = ''
  @Local permDialogLines: string[] = []
  @Local permRemember: boolean = false
  private permPendingGrant: Array<string> = []
  private permDialogId: number = -1
  // granted 全集 + remember；询问结果回调
  private permAskCallback: ((granted: string[], remember: boolean) => void) | null = null
  // —— 定位询问弹窗 ——
  @Local geoDialogMessage: string = ''
  private geoDialogId: number = -1
  private geoInvoke: ((origin: string, allow: boolean, retain: boolean) => void) | null = null
  private geoPendingOrigin: string = ''
  private geoPageOrigin: string = ''
  // —— 链接二维码弹窗 ——
  @Local qrPixelMap: image.PixelMap | undefined = undefined
  private qrDialogId: number = -1
  // —— 长按上下文菜单（触点锚定卡片，窗口级覆盖层）——
  // 锚点与条目由根层 ContextMenuPopup 绘制；这里只保存窗口坐标锚点与候选条目
  private ctxEntries: CtxMenuEntry[] = []
  private ctxAnchorX: number = 0
  private ctxAnchorY: number = 0
  // 最近一次触摸/鼠标指针的窗口坐标（vp）与时间，用于把长按/右键锚点换算到窗口坐标
  private pointerWindowX: number = -1
  private pointerWindowY: number = -1
  private pointerWindowTime: number = 0
  // 过滤前的完整候选条目，展开「更多选项」时重新过滤。
  private ctxCandidates: CtxMenuEntry[] = []
  // 网页菜单的主列表条目数下限为 0
  private ctxSize2: number = 0
  // —— 页面重定向控制 ——
  // 「允许一次」的一次性放行标记落在 RedirectControl 单例（Snackbar 在 Index 宿主层点击，
  // 跨组件共享）。

  private prepareNavigation = (url: string): void => {
    this.restoringHistory = false
    if (this.pdfPreviewPath !== '' && url.startsWith('file://')) {
      this.closePdfPreview()
    }
    sslSession.cancelTab(this.tab.pageId)
    this.applyUa(url)
  }

  private prepareBackNavigation = (url: string): void => {
    sslSession.cancelTab(this.tab.pageId)
    this.applyBackForwardCache(url)
  }

  aboutToAppear(): void {
    this.swipeNav = new SwipeNavGesture(4, this.getUIContext().px2vp(500))
    // 状态机宿主绑定
    // （ArkTS 禁无类型对象字面量，用 lambda 字段逐项绑定）
    this.swipeNav.onNavigate = (action: number): void => {
      // 1=后退、2=前进；
      // TabStore 的 goBack/goForward 已含隐身/普通分流
      if (action === 1) {
        this.tabStore.goBack(this.tab)
      } else if (action === 2) {
        this.tabStore.goForward(this.tab)
      }
    }
    this.swipeNav.onSetIcon = (forward: boolean): void => {
      this.swipeIndicatorForward = forward
    }
    this.swipeNav.indicatorWidth = (): number => 72
    this.swipeNav.viewportWidth = (): number => this.swipeNavWidth
    this.swipeNav.edgeGapVp = (): number => this.getUIContext().px2vp(10)
    this.swipeNav.setIndicatorAlpha = (alpha: number): void => {
      if (alpha === 0) {
        // ALPHA 1→0 动画 300ms（加速减速插值器），
        // 结束后 translationX 复位由下次 down 承担；本端在动画完成后
        // 复位可见性，防止 alpha=0 的节点残留
        this.getUIContext().animateTo({
          duration: 300,
          curve: ACCELERATE_DECELERATE_CURVE,
          onFinish: (): void => {
            this.swipeIndicatorVisible = false
            this.swipeIndicatorAlpha = 1
            this.swipeIndicatorShift = 0
          }
        }, () => {
          this.swipeIndicatorAlpha = 0
        })
      } else {
        this.swipeIndicatorAlpha = alpha
      }
    }
    this.swipeNav.setIndicatorTranslationX = (x: number): void => {
      this.swipeIndicatorShift = x
    }
    this.swipeNav.setIndicatorVisible = (visible: boolean): void => {
      this.swipeIndicatorVisible = visible
    }
    this.swipeNav.animateIndicatorBack = (targetX: number, durationMs: number): void => {
      this.getUIContext().animateTo({ duration: durationMs, curve: ACCELERATE_DECELERATE_CURVE }, () => {
        this.swipeIndicatorShift = targetX
      })
    }
    this.swipeNav.resetIndicator = (): void => {
      this.swipeIndicatorVisible = false
      this.swipeIndicatorAlpha = 1
      this.swipeIndicatorShift = 0
    }
    this.viaBridge.handler = (msg: string): void => {
      this.onViaMessage(msg)
    }
    this.viaBridge.callHandler = (msg: string): string => this.callViaBridge(msg)
    // GM 桥宿主回调接线
    this.gmBridge.onSetClipboard = (data: string, type: string): void => {
      if (type !== 'text/plain' && type !== 'text' && type !== 'text/unicode') {
        return
      }
      pasteboard.getSystemPasteboard()
          .setData(pasteboard.createData(pasteboard.MIMETYPE_TEXT_PLAIN, data)).catch(() => {
      })
    }
    this.gmBridge.onDownload = (url: string, name: string): void => {
      let pageUa = ''
      try {
        pageUa = this.tab.controller.getUserAgent()
      } catch (error) {
      }
      DownloadCoordinator.getInstance().requestUrlDownload(url, this.tab.url, pageUa, name, this.tab.pageId)
    }
    this.gmBridge.onOpenInTab = (url: string, active: boolean, insert: number): void => {
      // 新开标签；本端 insert 忽略
      this.tabStore.newTabAt(url, !active)
    }
    this.gmBridge.evaluateJs = (js: string): void => {
      this.tab.controller.runJavaScript(js).catch((error: BusinessError) => {
        console.error(`gm evaluate failed: ${error.message}`)
      })
    }
    this.gmBridge.userAgent = (): string => {
      try {
        return this.tab.controller.getUserAgent()
      } catch (error) {
        return ''
      }
    }
    this.refreshPrivacyScripts(this.tab.url)
    // 主页收藏/图标变化 → 重新生成主页文档
    emitter.on({ eventId: HOME_FAVICON_UPDATED_EVENT_ID }, this.onFaviconUpdated)
    emitter.on({ eventId: HOME_DOC_REQUEST_EVENT_ID }, this.onDocRequest)
    // 首次创建时只消费一次已就绪的主页，避免先提交空白文档。
    const startupHome = this.tab.startupHomeUrl
    this.tab.startupHomeConsumed = true
    this.tab.startupHomeUrl = ''
    // 新容器直接以站点地址作为首个文档，避免把空白页压入后退栈。
    if (this.tab.directStart && isStrictHttp(this.tab.initialUrl)) {
      this.initialSrc = this.tab.initialUrl
      this.tab.directStart = false
    }
    if (this.needsHomeDoc() && (this.tab.initialUrl === '' || this.tab.initialUrl === 'about:blank')) {
      if (HomeDocSource.getInstance().isDirty()) {
        this.tab.savedWebState = undefined
      } else if (startupHome && !this.tab.savedWebState && this.tab.pendingLoad === '') {
        this.initialSrc = startupHome
        this.initialUrlLoaded = true
        this.homeDocLoaded = true
      }
      const context = this.getUIContext().getHostContext()
      if (context !== undefined) {
        HomeDocSource.getInstance().prepare(context, this.settings).catch((error: BusinessError) => {
          console.error(`prepare home doc failed: ${error.message}`)
        })
      }
    }
    NetMonitor.getInstance().start()
  }

  // 图片加载判定：(wifiOnly&&onWifi) || (!wifiOnly&&允许图片)
  private imageAllowedNow(): boolean {
    return this.settings.siteImagesEnabled(hostOf(this.tab.url), NetMonitor.getInstance().onWifi)
  }

  // 划词菜单：过滤系统翻译项，追加自定义「搜索/查找/翻译」。
  // 搜索→划词搜索新标签；查找→页内查找；翻译→划词翻译面板
  private buildEditMenu(menuItems: Array<TextMenuItem>): Array<TextMenuItem> {
    const result: Array<TextMenuItem> = []
    for (let i = 0; i < menuItems.length; i++) {
      const item: TextMenuItem = menuItems[i]
      if (item.id.equals(TextMenuItemId.TRANSLATE)) {
        continue
      }
      result.push(item)
    }
    result.push({
      content: $r('app.string.search'),
      id: TextMenuItemId.of(EDIT_MENU_ID_UIA_SEARCH)
    })
    result.push({
      content: '查找',
      id: TextMenuItemId.of(EDIT_MENU_ID_UIA_FIND)
    })
    result.push({
      content: $r('app.string.translate'),
      id: TextMenuItemId.of(EDIT_MENU_ID_UIA_TRANSLATE)
    })
    return result
  }

  // 取当前选中文本（window.getSelection）
  private fetchSelection(onText: (text: string) => void): void {
    const js: string = 'JSON.stringify(window.getSelection().toString())'
    this.tab.controller.runJavaScript(js).then((result: string) => {
      let text: string = ''
      try {
        text = JSON.parse(result) as string
      } catch (error) {
        text = result
      }
      onText(text)
    }).catch(() => {
    })
  }

  // 划词为网址直接打开，否则按当前引擎搜索，均新标签打开
  private searchSelection(text: string): void {
    const trimmed = text.trim()
    if (trimmed === '') {
      return
    }
    let target: string
    if (isUrlLike(trimmed)) {
      target = normalizeUrl(trimmed)
    } else {
      target = buildSearchUrl(this.settings.engineKey, this.settings.activeEngineTemplate(), trimmed)
    }
    this.tabStore.newTabAt(target, false)
  }

  private onEditMenuItemClick(menuItem: TextMenuItem): boolean {
    if (menuItem.id.equals(TextMenuItemId.of(EDIT_MENU_ID_UIA_SEARCH))) {
      this.fetchSelection((text: string): void => {
        this.searchSelection(text)
      })
      return true
    }
    if (menuItem.id.equals(TextMenuItemId.of(EDIT_MENU_ID_UIA_FIND))) {
      // 划词查找：取选中文本后打开查找条预填并立即查找
      this.fetchSelection((text: string): void => {
        this.onFindInPage(text)
      })
      return true
    }
    if (menuItem.id.equals(TextMenuItemId.of(EDIT_MENU_ID_UIA_TRANSLATE))) {
      this.fetchSelection((text: string): void => {
        TranslateState.getInstance().open(text)
      })
      return true
    }
    return false
  }

  // 组件自带 about:blank 文档落定后加载首屏。
  // ArkWeb 的初始 src 提交是异步排队的，在 onControllerAttached 里抢先 loadUrl
  // 会被它 abort（真机日志：LoadUrl 目标页 → LoadUrl about:blank → ERR_ABORTED），
  // 表现为恢复的标签闪一下又回到空白。
  private loadInitialUrl(): void {
    if (this.initialUrlLoaded || this.tab.parked || this.tab.isClosed()) {
      return
    }
    this.initialUrlLoaded = true
    const saved = this.tab.savedWebState
    this.tab.savedWebState = undefined
    if (this.tab.pendingLoad !== '') {
      // 初始文档提交后由 flushPendingLoad 加载最新请求。
      this.tab.savedScroll = undefined
      this.tab.forwardLimit = -1
      return
    }
    if (!this.tab.isHomePage()) {
      this.applyUa(this.tab.initialUrl)
    }
    if (saved) {
      this.restoringHistory = true
      try {
        this.tab.controller.restoreWebState(saved)
        return
      } catch {
        this.restoringHistory = false
        console.warn('restore page history failed')
      }
    }
    this.loadInitialDocument()
  }

  // 恢复失败与无访问栈共用同一条加载路径，保留滚动位置直到目标文档加载。
  private loadInitialDocument(): void {
    this.tab.forwardLimit = -1
    try {
      if (this.tab.isHomePage()) {
        this.ensureHomeDoc(true)
        return
      }
      this.tab.controller.loadUrl(this.tab.initialUrl)
      this.restoreScroll(500)
      // Web 组件的初始 src 是 about:blank，首次 loadUrl 会让它进入历史栈，
      // 使新标签第一个页面就「可后退」到空白页。
      // 首个页面落定后清一次历史，保证首屏不可后退（后退到底走关标签分支）。
      this.clearHistoryOnce = true
    } catch (error) {
      console.error('restore tab loadUrl failed')
    }
  }

  // 从恢复访问栈或重新发起加载时计时，用户已向下滚动超过 1000 像素时不再干预。
  private restoreScroll(delay: number): void {
    const offset = this.tab.savedScroll
    if (!offset) {
      return
    }
    this.tab.savedScroll = undefined
    const url = this.tab.url
    const controller = this.tab.controller
    const generation = this.tab.webGeneration
    this.timers.schedule((): void => {
      if (this.tab.isClosed() || generation !== this.tab.webGeneration || this.tab.url !== url) {
        return
      }
      try {
        // 慢响应时仍处于初始空白文档，留到目标文档加载完成再定位。
        if (delay > 0 && !this.firstPageCommitted && controller.getUrl() === 'about:blank') {
          this.tab.savedScroll = offset
          return
        }
        // 内核返回的偏移可带不同符号，scrollTo 接收非负滚动距离。
        if (this.getUIContext().vp2px(Math.abs(controller.getPageOffset().y)) <= 1000) {
          controller.scrollTo(Math.abs(offset.x), Math.abs(offset.y))
        }
      } catch {
        console.warn('restore page scroll position failed')
      }
    }, delay)
  }

  // 初始空白文档落定（onPageEnd）与兜底计时器共用的收敛点
  private settleBuiltinDoc(): void {
    if (!this.builtinDocAlive) {
      return
    }
    this.builtinDocAlive = false
    if (this.builtinDocTimer !== -1) {
      this.timers.cancel(this.builtinDocTimer)
      this.builtinDocTimer = -1
    }
    this.loadInitialUrl()
  }

  // 初始 about:blank 文档提交完成的收敛点（onPageEnd 首次见 about:blank 时触发）。
  // onPageEnd 晚于 commit，此后宿主发出的新导航不会再被空白文档 abort；
  // 排队中的 pendingLoad（冷启动窗口内 navigate/gotoHome）在此补载。
  private markInitialDoc(url: string): void {
    if (this.initialDocSeen || url !== this.initialSrc) {
      return
    }
    this.initialDocSeen = true
    this.tab.initialDocCommitted = true
    if (this.initialDocFallbackTimer !== -1) {
      this.timers.cancel(this.initialDocFallbackTimer)
      this.initialDocFallbackTimer = -1
    }
    if (this.builtinDocAlive) {
      this.settleBuiltinDoc()
    }
    this.flushPendingLoad()
  }

  // 补载初始文档提交窗口内排队的导航（TabStore.navigate/gotoHome 未提交期间入队）
  private flushPendingLoad(): void {
    if (this.tab.pendingLoad === '') {
      return
    }
    const url = this.tab.pendingLoad
    this.tab.pendingLoad = ''
    try {
      this.applyUa(url)
      this.tab.controller.loadUrl(url)
      // 排队的是主页文档：初始空白文档仍在历史栈里，主页文档落定后清一次
      if (isHomeDocUrl(url)) {
        this.homeDocLoaded = true
        this.clearHistoryOnce = true
      }
    } catch (error) {
      console.error('flush pending load failed')
    }
  }

  build() {
    Stack() {
      // 非主页标签首个页面提交前的视口底色（Web 透明，见下方 backgroundColor）
      if (!this.firstPageCommitted && !this.tab.isHomePage()) {
        Column()
          .width('100%')
          .height('100%')
          .backgroundColor($r('app.color.page_bg'))
          .hitTestBehavior(HitTestMode.None)
      }
      Web({ src: this.initialSrc, controller: this.tab.controller, incognitoMode: this.tab.incognito })
        // incognitoMode 在 WebView 实例创建时固定，隐身状态变化会重建该标签组件。
        // WebView 背景透明，主页壁纸由外壳绘制透出；普通网页自绘白底不受影响
        .backgroundColor(Color.Transparent)
        .id(this.webHostId())
        // 长按/右键菜单锚点取指针的窗口坐标（vp）：记录按下与触摸移动位置，
        // 菜单在根层按窗口坐标定位，不随网页视口与工具栏的位移漂移
        .onTouch((event: TouchEvent) => {
          this.recordTouchAnchor(event)
        })
        .onMouse((event: MouseEvent) => {
          this.recordMouseAnchor(event)
        })
        // 站点 JavaScript 覆盖优先于全局设置
        .javaScriptAccess(this.settings.siteJavaScriptEnabled(
          hostOf(this.tab.isHomePage() ? '' : this.tab.url)))
        .domStorageAccess(true)
        .databaseAccess(true)
        .fileAccess(true)
        .zoomAccess(true)
        .forceEnableZoom(this.settings.forceZoom && !this.tab.isHomePage())
        .multiWindowAccess(this.tabStore.closeCustomTab === undefined)
        .imageAccess(this.imageAllowedNow())
        // ArkWeb 自动填充由系统密码保险箱提供；管理页面保持独立实现。
        .enableAutoFill(true)
        .mixedMode(MixedMode.Compatible)
        .textZoomRatio(this.textZoomForTab(this.tab.isHomePage() ? '' : this.tab.url))
        // 强制网页深色由全局夜间设置控制；主页文档不强制深色，
        // 但其深浅色（prefers-color-scheme）跟随应用夜间，样式表按此写基础配色与互补分支。
        .darkMode(this.tab.isHomePage() ? (this.settings.getApplicationDark() ? WebDarkMode.On : WebDarkMode.Off)
          : (this.settings.isNightActive() && this.settings.nightCss ? WebDarkMode.On : WebDarkMode.Off))
        .forceDarkAccess(!this.tab.isHomePage() && this.settings.isNightActive() && this.settings.nightCss)
        .runJavaScriptOnDocumentStart(this.documentScripts)
        // window.uia 桥
        .javaScriptProxy({
          object: this.viaBridge,
          name: 'uia',
          methodList: ['postMessage', 'send', 'call'],
          controller: this.tab.controller
        })
        // 划词菜单：默认项 + 自定义「翻译」开翻译面板
        .editMenuOptions({
          onCreateMenu: (menuItems: Array<TextMenuItem>): Array<TextMenuItem> => this.buildEditMenu(menuItems),
          onMenuItemClick: (menuItem: TextMenuItem): boolean => this.onEditMenuItemClick(menuItem)
        })
        .onDownloadStart((event: OnDownloadStartEvent): void => {
          this.documentDownloads.received(event)
        })
        // 主文档导航先分发内部命令，再处理外部拉起或正常加载。
        .onLoadIntercept((event: OnLoadInterceptEvent) => {
          const url = event.data.getRequestUrl()
          if (event.data.isMainFrame()) {
            this.documentDownloads.navigating(url)
            Logger.info('WebNavigation', `intercept url=${url} current=${this.tab.url} ` +
              `redirect=${event.data.isRedirect()} gesture=${event.data.isRequestGesture()} ` +
              `method=${event.data.getRequestMethod()}`)
          }
          if (event.data.isMainFrame() && isStrictHttp(url)) {
            this.applyBackForwardCache(this.tab.url)
          }
          // file:// 且后缀 pdf → 打开 PDF 查看器
          if (url.startsWith('file://') && urlExtension(url) === 'pdf') {
            Logger.info('WebNavigation', `intercept pdf url=${url}`)
            this.openPdfPreview(url)
            return true
          }
          // v://blocker/jump?url= → 解码、加会话放行并重新加载。必须留在本组件内完成
          // （addBypassHost 是会话级状态），不能改道 Index 分发器。
          const blockerPrefix = 'v://blocker/jump?url='
          if (url.length >= blockerPrefix.length &&
            url.substring(0, blockerPrefix.length).toLowerCase() === blockerPrefix) {
            let target = ''
            try {
              target = decodeURIComponent(url.substring(blockerPrefix.length))
            } catch (error) {
            }
            // 严格 http:// 或 https:// 前缀才打开
            //（不是宽泛的 startsWith('http')，那样 'httpfoo:' 也会放行）。
            if (isStrictHttp(target)) {
              Logger.info('WebNavigation', `intercept blocker redirect from=${url} to=${target}`)
              this.adBlocker.addBypassHost(hostOf(target))
              try {
                this.tab.controller.loadUrl(target)
              } catch (error) {
                console.error('blocker jump load failed')
              }
            }
            return true
          }
          // 主页收藏链接：按 id 取收藏网址在当前标签打开
          if (event.data.isMainFrame() && this.homeDocAlive && this.openHomeFavLink(url)) {
            return true
          }
          // 内部命令消费即拦住不让 Web 加载。
          // v:// 内部命令、thunder/qqdl/flashget 下载、baidubox 忽略、file://pdf（上方已接）
          // 统一转交 Index 分发器（与 EntryAbility 外部入口同一条管线）。
          if (event.data.isMainFrame() && parseUiaDeepLink(url) !== null) {
            Logger.info('WebNavigation', `intercept internal command url=${url}`)
            AppStorage.setOrCreate('uia_internal_cmd', url)
            emitter.emit({ eventId: UIA_CMD_EVENT_ID }, { data: {} })
            return true
          }
          // mailto/tel/sms/magnet/intent://tg/
          // 自定义 scheme → 按档位（1 直接 / 2 禁止 / 3 询问）拉起外部应用，消费即拦截。
          if (event.data.isMainFrame()) {
            const launch = parseAppLaunch(url)
            if (launch !== null) {
              Logger.info('WebNavigation', `intercept external scheme url=${url}`)
              dispatchAppLaunch(this.getUIContext(), this.settings, launch, this.tab.url)
              return true
            }
          }
          // 页面重定向控制。
          // 命中「需询问」时拦住本次加载；标签在前台才投递 Snackbar 请求，
          // 不在前台则只拦不弹。用户点「允许一次」后由 Index.applyRedirectAllowOnce
          // 重新 loadUrl，RedirectControl 据此放行这一次导航。
          const isMainFrame = event.data.isMainFrame()
          if (this.shouldAskRedirect(url, isMainFrame)) {
            Logger.info('WebNavigation', `intercept redirect confirmation url=${url} mainFrame=${event.data.isMainFrame()}`)
            if (this.isCurrentTab()) {
              this.askRedirectNavigation(url)
            }
            return true
          }
          if (event.data.isMainFrame() && isStrictHttp(url)) {
            // 主页自定义内容中的普通链接也要在独立容器打开，表单提交保留请求体。
            if (this.homeDocAlive && event.data.getRequestMethod() === 'GET' &&
              this.tabStore.openFromHome(this.tab, url)) {
              return true
            }
            Logger.info('WebNavigation', `allow main-frame navigation url=${url}`)
            sslSession.cancelTab(this.tab.pageId)
            this.timers.schedule((): void => {
              this.applyUa(url)
            }, 0)
            this.cancelColorSample()
          }
          return false
        })
        .onControllerAttached(() => {
          sslSession.attach(this.tab.pageId, this.tab.controller)
          if (!this.tab.incognito) {
            this.documentDownloads.bind(this.tab, this.getUIContext().getHostContext()?.cacheDir ?? '')
          }
          this.tab.prepareNavigation = this.prepareNavigation
          this.tab.prepareBackNavigation = this.prepareBackNavigation
          this.setupSchemeHandler()
          this.applyAdvancedSettings()
          this.applyBackForwardCache(this.tab.url)
          // 第二个桥：window.uia_gm
          // ArkWeb 属性式 javaScriptProxy 仅支持注册一个对象，uia_gm 走 controller 注册
          try {
            this.tab.controller.registerJavaScriptProxy(this.gmBridge, 'uia_gm', ['call'])
          } catch (error) {
            console.error('register via_gm proxy failed')
          }
          if (isStrictHttp(this.initialSrc)) {
            this.applyUa(this.initialSrc)
            this.initialUrlLoaded = true
            this.builtinDocAlive = false
            this.initialDocSeen = true
            this.tab.initialDocCommitted = true
            return
          }
          // 新窗口由发起页直接驱动导航，首个回调就可能是目标页，不等待组件的空白文档。
          if (this.tab.pendingWindow) {
            this.initialUrlLoaded = true
            this.markInitialDoc(this.initialSrc)
            return
          }
          // 此处**不得** loadUrl/refresh。真机日志（2026-11-25）：
          //   LoadUrl url:<目标页>          ← 本回调里抢先 loadUrl（navigationId:1）
          //   LoadUrl url:about:blank       ← 组件构造时 src 的提交，滞后到这里（navigationId:2）
          //   OnLoadError ERR_ABORTED url:<目标页>
          // 组件的初始 src 提交是异步排队的，谁先谁后不可控，抢先的 loadUrl 必被它 abort；
          // refresh() 同样只是再排一次空白文档提交，问题一样。
          // 故改为等初始空白文档落定（onPageEnd）后再加载，见 loadInitialUrl。
          // 兜底：初始空白文档万一不回调 onPageEnd，400ms 后也强行推进首屏，避免卡在空白
          if (this.builtinDocTimer === -1) {
            this.builtinDocTimer = this.timers.schedule((): void => {
              this.builtinDocTimer = -1
              this.settleBuiltinDoc()
            }, 400)
          }
          // 初始文档（重）附着：重置真实提交标记，重新进入「loadUrl 前排队」窗口
          this.initialDocSeen = false
          this.tab.initialDocCommitted = false
          // 极端不回调（onPageBegin/onPageEnd 均无）时的放行兜底：10s 后允许直载，
          // 避免 pendingLoad 永久排队（正常设备此前早已提交并清除本计时器）
          if (this.initialDocFallbackTimer === -1) {
            this.initialDocFallbackTimer = this.timers.schedule((): void => {
              this.initialDocFallbackTimer = -1
              if (!this.initialDocSeen) {
                this.initialDocSeen = true
                this.tab.initialDocCommitted = true
                this.flushPendingLoad()
              }
            }, 10000)
          }
        })
        .onPageBegin((event: OnPageBeginEvent) => {
          if (this.tab.parked || this.tab.isClosed()) {
            return
          }
          this.tab.marker.stop()
          Logger.info('WebNavigation', `page begin url=${event.url} initialDocSeen=${this.initialDocSeen}`)
          if (this.restoringHistory && (event.url === 'about:blank' || event.url === '')) {
            return
          }
          // 主页文档：标签保持主页态（url 为空），只走主页相关的状态更新
          if (isHomeDocUrl(event.url)) {
            this.onHomeDocBegin()
            return
          }
          this.homeDocAlive = false
          this.releasePageProbe()
          // 不过滤就会把已恢复的 tab.url 顶成主页。
          // 注意 onPageBegin 出现时 about:blank 尚未 commit：真机日志（2026-12-07
          // MateBook）在 begin 补载的 loadUrl 9ms 后仍被 commit 以 ERR_ABORTED 打掉，
          // 故 begin 只忽略、不放行；补载与放行统一收敛在 onPageEnd 的 markInitialDoc。
          if (!this.initialDocSeen && event.url === 'about:blank') {
            return
          }
          if (this.builtinDocAlive) {
            return
          }
          this.tab.url = event.url
          this.firstPageCommitted = true
          this.applyBackForwardCache(event.url)
          this.tabStore.snapshot(this.settings)
          this.tab.loading = event.url !== 'about:blank' && event.url !== ''
          // 窗口待定标记随首个真实页面 commit 失效
          if (this.tab.pendingWindow) {
            this.tab.pendingWindow = false
          }
          this.tab.isError = false
          if (!event.url.startsWith('http')) {
            this.tab.sniffedMedia = []
          }
          // 网络日志清空随本轮主文档请求进行（见 onInterceptRequest 主文档分支）。
          // 此处**不得**再清：ArkWeb 的 onPageBegin 回调时机晚于首屏子资源拦截，
          // 在此清空会把本轮已采集的子资源日志整批抹掉（真机表现为日志只剩零星几条）。
          // 故以「主文档请求到达」作为代次切换点，语义等价且不会丢记录。
          // 页面开始重新应用正式缩放，预览值失效
          this.tab.liveZoom = 0
          // 主文档变化时失效旧页面的阅读状态和异步操作。
          this.tab.readerActive = false
          this.tab.readerDocumentVersion++
          this.refreshPrivacyScripts(event.url)
          this.applyAdvancedSettings()
          this.updateNavState()
          // 目标页不是主页/内部页时作废「最近关闭」记录，
          // 这样前进到底才不会误重开一个早已被新导航顶掉的旧标签。
          if (!this.tab.isHomePage()) {
            this.tabStore.invalidateLastClosed()
          }
          // 确保模式2 隐藏态下 FAB 在场
          this.onPageSettle()
          this.cancelColorSample()
          this.tab.themeColor = ThemeColorCache.getInstance().get(event.url)
        })
        .onRefreshAccessedHistory((event: OnRefreshAccessedHistoryEvent) => {
          if (event.isRefreshed && event.isMainFrame && !isHomeDocUrl(event.url)) {
            this.cancelColorSample()
            ThemeColorCache.getInstance().remove(event.url)
            this.tab.themeColor = ''
          }
        })
        .onPageEnd((event: OnPageEndEvent) => {
          this.documentDownloads.navigating('')
          if (this.tab.parked || this.tab.isClosed()) {
            return
          }
          Logger.info('WebNavigation', `page end url=${event.url} title=${this.tab.title}`)
          // 组件自带 about:blank 文档落定（commit 已完成）：此后才是首屏加载时机，
          // 本回调本身不推进 UI；真实提交首次在此确认——补载排队导航、放行后续直载。
          if (!this.initialDocSeen && event.url === this.initialSrc) {
            this.markInitialDoc(event.url)
            if (event.url === 'about:blank') {
              return
            }
          }
          if (this.builtinDocAlive) {
            this.settleBuiltinDoc()
            return
          }
          if (this.restoringHistory) {
            this.restoringHistory = false
            if (event.url === 'about:blank' || event.url === '') {
              Logger.warn('WebNavigation', 'history restored a blank document, reloading saved target')
              this.loadInitialDocument()
              return
            }
            this.homeDocLoaded = isHomeDocUrl(event.url)
            this.restoreScroll(100)
          } else if (event.url !== 'about:blank' && (event.url === this.tab.initialUrl ||
            (isHomeDocUrl(event.url) && this.tab.isHomePage()))) {
            this.restoreScroll(0)
          }
          if (isHomeDocUrl(event.url)) {
            this.onHomeDocEnd()
            return
          }
          this.homeDocAlive = false
          this.tab.url = event.url
          // blob 传输来源页变化检测
          BlobDownloader.getInstance().onPageEnd(this.tab.pageId, event.url)
          this.tabStore.snapshot(this.settings)
          this.tab.loading = false
          this.tab.progress = 100
          // 页面加载完成时收尾进度条。
          this.onLoadProgress(100)
          if (this.clearHistoryOnce) {
            this.clearHistoryOnce = false
            try {
              this.tab.controller.clearHistory()
            } catch (error) {
              console.error('clear initial history failed')
            }
          }
          this.updateNavState()
          this.saveHistory(event.url)
          this.injectPrivacy(event.url)
          this.injectBlockerCss(event.url)
          this.injectCustomFont()
          this.prepareReader()
          this.expandFullText()
          this.settings.persistAdBlockTotal()
          this.scheduleColorSample()
          this.fallbackHomeIcon(event.url)
        })
        .onProgressChange((event: OnProgressChangeEvent) => {
          if (this.homeDocAlive || this.tab.parked || this.tab.isClosed()) {
            return
          }
          this.tab.progress = event.newProgress
          this.onLoadProgress(event.newProgress)
          if (event.newProgress > 70 && event.newProgress <= 100) {
            this.scheduleColorSample()
          }
        })
        // 同文档导航（history.pushState / replaceState / 锚点跳转）不触发 onPageBegin/onPageEnd，
        // 但会新增/切换历史项。不回填 canBack/canForward 的话，单页应用里按钮状态永远停在旧值。
        // 点击路径本身已改为实时查 accessBackward()/accessForward()，
        // 此回调只负责让「状态变量」与其保持同步（横滑方向闸、UI 依赖方使用）。
        .onNavigationEntryCommitted((details: LoadCommittedDetails) => {
          if (!this.clearHistoryOnce && details.isMainFrame &&
            details.navigationType === WebNavigationType.MAIN_FRAME_NEW_ENTRY &&
            !details.didReplaceEntry && isStrictHttp(details.url)) {
            this.tabStore.discardForwardPages(this.tab)
          }
          this.updateNavState()
        })
        .onTitleReceive((event: OnTitleReceiveEvent) => {
          Logger.info('WebNavigation', `title received title=${event.title}`)
          // ArkWeb 初始 about:blank 文档会把自身标题「about:blank」回传；
          // 主页和空白页使用本地化标题，排除初始文档标题，
          // 否则离开主页导航后、真实标题到达前，地址栏标题模式显示残留的 about:blank。
          if (event.title === 'about:blank' || this.homeDocAlive) {
            return
          }
          this.tab.title = event.title
          this.tabStore.snapshot(this.settings)
          // 标题落定同样确保 FAB 在场
          this.onPageSettle()
        })
        // 「标记广告」回传通道：注入的选择器经 console 回传广告域名，
        // 命中后加入自定义拦截规则并刷新页面
        .onConsole((event: OnConsoleEvent) => {
          const prefix = 'uia_mark_ad:'
          const msg: string = event.message.getMessage()
          if (msg.indexOf(prefix) === 0) {
            const domain = msg.substring(prefix.length).trim().toLowerCase()
            if (domain !== '') {
              this.settings.addRule(domain, false)
              this.adBlocker.refresh()
              try {
                this.tab.controller.refresh()
              } catch (error) {
                console.error('refresh after mark ad failed')
              }
            }
          }
          return false
        })
        .onErrorReceive((event: OnErrorReceiveEvent) => {
          Logger.warn('WebNavigation', `load error url=${event.request.getRequestUrl()} mainFrame=${event.request.isMainFrame()} error=${event.error.getErrorInfo()}`)
          if (this.homeDocAlive || this.tab.parked || this.tab.isClosed() ||
            (!this.tab.loading && event.error.getErrorCode() === WebNetErrorList.ERR_ABORTED)) {
            return
          }
          if (event.request.isMainFrame()) {
            this.cancelColorSample()
            this.tab.isError = true
            this.tab.errorDesc = event.error.getErrorInfo()
            this.tab.loading = false
          }
        })
        .onPermissionRequest((event: OnPermissionRequestEvent) => {
          // 仅认 PROTECTED_MEDIA_ID / AUDIO_CAPTURE / VIDEO_CAPTURE，
          // 其它资源（TYPE_SENSOR 等）全部丢弃 → 两桶皆空时静默 deny，不弹窗
          const resources: string[] = event.request.getAccessibleResource()
          if (resources.length === 0) {
            event.request.deny()
            return
          }
          const origin = event.request.getOrigin()
          // host 提取：getOrigin host，有端口则 host:port，空则 ""
          const host = this.permRequestHost(origin)
          const autoGrant: string[] = []
          const askRes: string[] = []
          for (const res of resources) {
            if (res === PROTECTED_RES_AUDIO) {
              const mode = this.sitePermModeFor(host, this.settings.micAskFirst, (_s: SiteSetting): number => _s.micMode)
              if (mode === SITE_MODE_ON) {
                autoGrant.push(res)
              } else if (mode === SITE_PERM_ASK) {
                askRes.push(res)
              }
            } else if (res === PROTECTED_RES_VIDEO) {
              const mode = this.sitePermModeFor(host, this.settings.cameraAskFirst, (_s: SiteSetting): number => _s.cameraMode)
              if (mode === SITE_MODE_ON) {
                autoGrant.push(res)
              } else if (mode === SITE_PERM_ASK) {
                askRes.push(res)
              }
            }
            // 未知资源（TYPE_SENSOR / TYPE_MIDI_SYSEX）不进任何桶（丢弃语义）
          }
          if (autoGrant.length === 0 && askRes.length === 0) {
            event.request.deny()
            return
          }
          if (askRes.length === 0) {
            // 无需用户询问 → 直接走系统权限申请
            this.grantWithSystemPermission(event.request, autoGrant)
            return
          }
          // 询问桶非空 → 弹窗；勾选「不再询问」后写入网站设定，下次命中分支
          this.showPermissionDialog(host, askRes, (granted: string[], remember: boolean): void => {
            if (granted.length > 0) {
              if (remember) {
                this.rememberPermChoice(host, askRes, SITE_MODE_ON)
              }
              // 询问桶 grant 结果与自动桶合并后统一走系统权限
              const merged = autoGrant.concat(granted)
              this.grantWithSystemPermission(event.request, merged)
            } else {
              if (remember) {
                this.rememberPermChoice(host, askRes, SITE_MODE_OFF)
              }
              // 自动桶仍有内容时（如 PROTECTED_MEDIA_ID）不 deny 而是 grant 余下
              if (autoGrant.length === 0) {
                event.request.deny()
              } else {
                this.grantWithSystemPermission(event.request, autoGrant)
              }
            }
          })
        })
        // 每个请求只有一个处理入口，证书解析与用户交互共享同一份待处理记录。
        .onSslErrorEvent((event: SslErrorEvent): void => {
          const ui = this.getUIContext()
          sslSession.request(event, this.tab.pageId, (): number => this.settings.sslWarningMask,
            (warning: SslWarning): (() => void) => showSslWarning(ui, warning))
        })
        // 站点 geoMode / 全局 geoAskFirst 分流：禁止→立即拒绝；允许→直接放行+系统定位权限；
        // 其余→弹「允许网站访问地理位置」询问框，勾选「不再询问」写入网站设定
        .onGeolocationShow((event: OnGeolocationShowEvent) => {
          // 使用定位请求的 origin，而不是当前顶层页面 URL。
          const host = hostOfUrl(event.origin).toLowerCase()
          if (host === '') {
            event.geolocation.invoke(event.origin, false, false)
            return
          }
          const mode = this.sitePermModeFor(host, this.settings.geoAskFirst, (_s: SiteSetting): number => _s.geoMode)
          if (mode === SITE_MODE_OFF) {
            event.geolocation.invoke(event.origin, false, false)
            return
          }
          if (mode === SITE_MODE_ON) {
            this.requestGeoSystemPermission((granted: boolean): void => {
              event.geolocation.invoke(event.origin, granted, granted)
            })
            return
          }
          // 不能覆盖仍在等待用户选择的请求，否则前一个 ArkWeb 回调永远得不到结果。
          if (this.geoInvoke !== null) {
            event.geolocation.invoke(event.origin, false, false)
            return
          }
          // 询问分支弹窗：允许网站访问地理位置（%1$s 想要使用你的位置信息。）
          //   含「不再询问」复选、「允许」「拒绝」按钮
          this.permRemember = false
          this.geoPendingOrigin = event.origin
          this.geoPageOrigin = host
          this.geoInvoke = (origin: string, allow: boolean, retain: boolean): void => {
            event.geolocation.invoke(origin, allow, retain)
          }
          const rm = (this.getUIContext().getHostContext() as common.UIAbilityContext).resourceManager
          this.geoDialogMessage = rm.getStringByNameSync('geo_request_message',
            host === '' ? rm.getStringByNameSync('perm_unknown_site') : host)
          this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
              this.GeoAskDialog()
            },
            isModal: true,
            backgroundColor: ImmersiveLight.hostColor,
            systemMaterial: ImmersiveLight.current?.dialog,
            autoCancel: true,
            onWillDismiss: (action: DismissDialogAction) => {
              // 点遮罩/返回键 = invoke(false,false)
              action.dismiss()
              this.finishGeoDialog(false, false)
            },
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
          }).then((dialogId: number) => {
            this.geoDialogId = dialogId
          }).catch((_error: BusinessError) => {
            this.finishGeoDialog(false, false)
            console.error('open geo dialog failed')
          })
        })
        .onSearchResultReceive((event: OnSearchResultReceiveEvent) => {
          if (event.isDoneCounting) {
            this.tab.matchOrdinal = event.activeMatchOrdinal
            this.tab.matchCount = event.numberOfMatches
          }
        })
        .onAlert((event: OnAlertEvent): boolean => {
          this.showWebMessage(event.url, event.message, event.result, false)
          return true
        })
        .onConfirm((event: OnConfirmEvent): boolean => {
          this.showWebMessage(event.url, event.message, event.result, true)
          return true
        })
        .onPrompt((event: OnPromptEvent): boolean => {
          this.showWebMessage(event.url, event.message, event.result, true, new ViaDialogText(event.value ?? ''))
          return true
        })
        // 仅全局「优先询问」且非用户手势触发的 window.open 被拦截并询问。
        // 拒绝时明确向 ArkWeb 报告不创建窗口；允许时将新 controller 绑定到新标签。
        .onWindowNew((event: OnWindowNewEvent) => {
          if (this.settings.popupAskFirst && !event.isUserTrigger) {
            this.askPopupCreation(event)
            return
          }
          this.openPopupTab(event)
        })
        // 网页 <input type=file> 文件选择：拍照或选择文件，临时照片落 cacheDir/uploads。
        .onShowFileSelector((event) => {
          if (event === undefined) {
            return false
          }
          this.showUploadSheet(event.result,
            event.fileSelector.getMode() === FileSelectorMode.FileOpenMultipleMode)
          return true
        })
        // 捕获站点图标供标签列表使用
        .onFaviconReceived((event: OnFaviconReceivedEvent) => {
          if (this.homeDocAlive) {
            return
          }
          this.tab.iconHost = faviconHost(this.tab.url)
          this.tab.icon = event.favicon
          // 网页回调图标按原样存入站点图标目录（filesDir/favicons），不用于主页；
          // 已有文件不覆盖
          const iconUrl = this.tab.url
          const ctx = this.getUIContext().getHostContext()
          if (ctx !== undefined) {
            saveFaviconCache(event.favicon, iconUrl, ctx.filesDir, false).catch(() => {
            })
          }
        })
        // 网页声明触屏图标地址：下载原图并压缩写入主页图标缓存
        .onTouchIconUrlReceived((event: OnTouchIconUrlReceivedEvent) => {
          if (this.homeDocAlive) {
            return
          }
          const rawUrl = event.url
          if (rawUrl === '' || rawUrl.indexOf('favicon.ico') >= 0) {
            return
          }
          const pageUrl = this.tab.url
          if (pageUrl === '' || pageUrl.startsWith('file://')) {
            return
          }
          const iconUrl = this.resolveTouchIconUrl(rawUrl, pageUrl)
          if (iconUrl === '') {
            return
          }
          const ctx = this.getUIContext().getHostContext()
          if (ctx === undefined) {
            return
          }
          // 已有图标文件不覆盖；仅本次新写入时回写收藏记录并广播刷新（缓存命中返回空串）
          downloadFaviconCache(iconUrl, pageUrl, ctx.filesDir, false).then(async (iconPath: string): Promise<void> => {
            if (iconPath !== '') {
              await BrowserDb.getInstance().setHomeFavIconByUrl(pageUrl, iconPath)
              emitter.emit({ eventId: HOME_FAVICON_UPDATED_EVENT_ID })
            }
          }).catch(() => {
          })
        })
        .onContextMenuShow((event?: OnContextMenuShowEvent) => {
          return this.handleContextMenu(event)
        })
        // 按键先于网页处理（返回 true 消费）
        .onInterceptKeyEvent((event: KeyEvent) => {
          return this.onPcKey(event)
        })
        .onInterceptRequest((event: OnInterceptRequestEvent) => {
          const request = event.request
          const requestUrl = request.getRequestUrl()
          if (this.settings.crxEnabled) {
            const response = this.crxStore.intercept(requestUrl, this.tab.url, request.isMainFrame(), this.tab.incognito, this.tab.id)
            if (response !== null) {
              this.recordNetworkRequest(requestUrl, true, false)
              return response
            }
          }
          if (requestUrl.startsWith('file:///') && !request.isMainFrame()) {
            const style = HomeDocFile.getInstance().styleResponse(requestUrl)
            if (style !== null) {
              return style
            }
          }
          if (requestUrl.startsWith('file:///') && request.isMainFrame() && requestUrl === this.tab.url &&
            (requestUrl === this.tab.externalTextUrl || LOCAL_TEXT_EXTENSIONS.includes(urlExtension(requestUrl)))) {
            return this.localTextResponse(requestUrl)
          }
          // 首段 Range 请求（Range: bytes=0-）→ 媒体标记（无扩展名直链视频拉流）
          const requestHeaders = request.getRequestHeader()
          let rangeFirst = false
          for (let i = 0; i < requestHeaders.length; i++) {
            if (requestHeaders[i].headerKey.toLowerCase() === 'range' &&
              requestHeaders[i].headerValue.startsWith('bytes=0-')) {
              rangeFirst = true
              break
            }
          }
          // blocked = 拦截器返回的响应非 null（字体替换同样计入）
          // 字体请求（后缀 = URL 编码字体名）优先于一切拦截
          const fontResponse = this.interceptFont(requestUrl)
          if (fontResponse !== null) {
            this.recordNetworkRequest(requestUrl, true, rangeFirst)
            return fontResponse
          }
          // 内部页/非 http 放行
          if (!requestUrl.startsWith('http')) {
            return null
          }
          if (request.isMainFrame()) {
            // 主文档请求即新一轮页面，此处切代次。不能放到 onPageBegin——ArkWeb 的该回调
            // 晚于首屏子资源拦截，会把本轮刚采集的记录整批清掉。
            this.interceptRecordedAt.clear()
            this.tab.sniffedMedia = []
            this.tab.networkLogs = []
            this.tab.networkLogSequence = 0
            // 主文档：先匹配计数，会话放行后再放行页面
            const filter = this.adBlocker.matchFilter(requestUrl, TYPE_DOCUMENT, requestUrl)
            if (filter === null || filter.isException()) {
              this.recordNetworkRequest(requestUrl, false, rangeFirst)
              return null
            }
            this.tab.adCount = this.tab.adCount + 1
            this.settings.addAdBlocked(1)
            if (this.adBlocker.hasBypassHost(hostOf(requestUrl))) {
              this.recordNetworkRequest(requestUrl, false, rangeFirst)
              return null
            }
            const html = buildBlockedPageHtml(requestUrl, filter.toRuleString(),
              this.resourceText('block_page_blocked'), this.resourceText('block_page_reason'),
              this.resourceText('block_page_continue'), this.settings.isNightActive())
            const response: WebResourceResponse = new WebResourceResponse()
            response.setResponseCode(200)
            response.setReasonMessage('OK')
            response.setResponseMimeType('text/html')
            response.setResponseEncoding('utf-8')
            response.setResponseData(html)
            response.setResponseHeader([
              { headerKey: 'Cache-Control', headerValue: 'no-cache' },
              { headerKey: 'Access-Control-Allow-Origin', headerValue: '*' },
              { headerKey: 'Content-Type', headerValue: 'text/css' }
            ])
            this.recordNetworkRequest(requestUrl, true, rangeFirst)
            return response
          }
          // 子请求类型位不可得，按全类型位匹配，保留类型限定规则。
          const pageUrl = this.tab.url
          const filter = this.adBlocker.shouldBlock(requestUrl, TYPE_ALL_MASK & ~TYPE_DOCUMENT, pageUrl)
          if (filter === null) {
            this.recordNetworkRequest(requestUrl, false, rangeFirst)
            return null
          }
          this.tab.adCount = this.tab.adCount + 1
          this.settings.addAdBlocked(1)
          // 扩展名 html|htm|css|js → 空 text/plain，否则 GIF 占位图
          const queryIndex = requestUrl.indexOf('?')
          const path = queryIndex >= 0 ? requestUrl.substring(0, queryIndex) : requestUrl
          const dotIndex = path.lastIndexOf('.')
          let ext = ''
          if (dotIndex > path.lastIndexOf('/')) {
            ext = path.substring(dotIndex + 1).toLowerCase()
          }
          const response: WebResourceResponse = new WebResourceResponse()
          if (ext === 'html' || ext === 'htm' || ext === 'css' || ext === 'js') {
            response.setResponseCode(200)
            response.setReasonMessage('OK')
            response.setResponseMimeType('text/plain')
            response.setResponseData('')
          } else {
            response.setResponseCode(200)
            response.setReasonMessage('OK')
            response.setResponseMimeType('image/gif')
            response.setResponseData(GIF_PLACEHOLDER.buffer)
          }
          response.setResponseHeader([{ headerKey: 'Cache-Control', headerValue: 'no-store' }])
          this.recordNetworkRequest(requestUrl, true, rangeFirst)
          return response
        })
        // 进入全屏唤起视频播放器覆盖层
        .onFullScreenEnter((event: FullScreenEnterEvent) => {
          const state = VideoOverlayState.getInstance()
          state.begin(this.tab, event.handler, this.getUIContext().getHostContext(),
            (op: string, value: Object): void => this.dispatchActiveVideoCommand(op, value))
          if (event.videoWidth !== undefined && event.videoWidth > 0) {
            const vw = event.videoWidth
            const vh = event.videoHeight === undefined ? 0 : event.videoHeight
            state.setVideoSize(vw, vh)
          }
        })
        // 退出全屏，恢复状态栏/方向/亮度
        .onFullScreenExit(() => {
          VideoOverlayState.getInstance().end()
        })
        // 状态机绑定的是独立指示视图，Web 本身不位移也不改变透明度
        .onAreaChange((_old: Area, newArea: Area) => {
          this.swipeNavWidth = Number(newArea.width)
          this.swipeNavHeight = Number(newArea.height)
        })
        // 触摸事件全量喂给状态机（竖滑 AutoHideGesture + 横滑 SwipeNavGesture 并存，
        // 状态机内部 |dx|>=|dy| 让位横滑）。
        // ArkWeb 原生层吃事件，须把 PanGesture 直接挂 Web 组件且方向 All 才收得到。
        .parallelGesture(PanGesture({ fingers: 1, direction: PanDirection.All, distance: 1 })
          .onActionStart((event: GestureEvent) => {
            // 记录**屏幕绝对坐标**；ArkUI GestureEvent.globalX/globalY 语义一致（见 gestureGlobalPoint）。
            const startPoint = this.gestureGlobalPoint(event)
            this.onAutoHideTouch(0, startPoint[0] - event.offsetX, startPoint[1] - event.offsetY)
            this.swipeNav.onDown(startPoint[0], startPoint[1], this.directionBits())
          })
          .onActionUpdate((event: GestureEvent) => {
            // 同坐标系绝对坐标（见上）；横滑 move 也走绝对坐标
            const movePoint = this.gestureGlobalPoint(event)
            this.onAutoHideTouch(2, movePoint[0], movePoint[1])
            this.swipeNav.onMove(movePoint[0], movePoint[1], event.velocityX, event.velocityY)
          })
          .onActionEnd(() => {
            this.onAutoHideTouch(1, 0, 0)
            this.swipeNav.onFinish()
          })
          .onActionCancel(() => {
            this.onAutoHideTouch(3, 0, 0)
            // 取消动画、alpha=1、translationX=0
            this.swipeNav.onCancel()
            this.swipeIndicatorVisible = false
            this.swipeIndicatorAlpha = 1
          }))
      // 横滑指示层（参数链逐项换算见 SwipeNavIndicator.ets 文件头）。
      // position x = -73dp + 状态机 translationX；y = 垂直居中。
      SwipeNavIndicator({
        visible: this.settings.swipeSwitchTab && this.swipeIndicatorVisible,
        forward: this.swipeIndicatorForward,
        shiftX: this.swipeIndicatorShift,
        alpha: this.swipeIndicatorAlpha,
        centerY: this.swipeNavHeight / 2 - 30
      })
      if (this.settings.isNightActive() && this.settings.nightFilter > 0 && !usesHomeColors(this.tab, this.settings)) {
        Column()
          .width('100%')
          .height('100%')
          .backgroundColor(this.pageMaskRgba())
          .hitTestBehavior(HitTestMode.None)
      }
      if (this.tab.isError) {
        this.ErrorView()
      }
      // file:// pdf 导航被拦截后全屏打开查看器
      if (this.pdfPreviewPath !== '') {
        PdfViewerView({
          pdfPath: this.pdfPreviewPath,
          pdfTitle: this.pdfPreviewName,
          inOverlay: true,
          onClose: () => {
            this.closePdfPreview()
          }
        })
      }
    }
  }

  @Builder
  ErrorView() {
    Column({ space: 16 }) {
      UiaIcon({ icon: $r('app.media.uia_skin_ic_warning'), iconSize: 48, iconColor: $r('app.color.fg_secondary') })
      Text($r('app.string.page_failed_load'))
        .fontSize(16)
        .fontColor($r('app.color.fg'))
      if (this.tab.errorDesc !== '') {
        Text(this.tab.errorDesc)
          .fontSize(13)
          .fontColor($r('app.color.fg_secondary'))
          .maxLines(2)
          .textAlign(TextAlign.Center)
      }
      Row({ space: 12 }) {
        Button($r('app.string.page_error_retry'))
          .fontSize(14)
          .height(36)
          .backgroundColor($r('app.color.accent'))
          .onClick(() => {
            this.tab.isError = false
            try {
              this.tab.controller.refresh()
            } catch (error) {
              console.error('refresh failed')
            }
          })
        Button($r('app.string.home_page'))
          .fontSize(14)
          .height(36)
          .backgroundColor($r('app.color.surface'))
          .fontColor($r('app.color.fg'))
          .onClick(() => {
            this.tabStore.gotoHome()
          })
      }
    }
    .width('100%')
    .height('100%')
    .backgroundColor($r('app.color.page_bg'))
    .justifyContent(FlexAlign.Center)
    .gesture(PanGesture({ fingers: 1, direction: PanDirection.Horizontal })
      .onActionEnd((event: GestureEvent) => {
        // 「滑动屏幕前进后退」（默认开启）：右滑后退、左滑前进
        if (!this.settings.swipeSwitchTab) {
          return
        }
        if (Math.abs(event.offsetX) < 80 || Math.abs(event.offsetX) < Math.abs(event.offsetY)) {
          return
        }
        const tab = this.tabStore.current()
        // 方向闸实时查询，导航走后退/前进
        if (event.offsetX > 0 && this.tabStore.canNavigateBack(tab)) {
          this.tabStore.goBack(tab)
        } else if (event.offsetX < 0 && this.tabStore.canNavigateForward(tab)) {
          this.tabStore.goForward(tab)
        }
      }))
  }

  // ==================== 权限询问 ====================

  // host 提取：非 http(s) 的 origin 直接取整串。
  // ArkWeb getOrigin() 返回 "http://host:port/" 形式，截 scheme:// 与尾部 '/'。
  private permRequestHost(origin: string): string {
    if (!origin.startsWith('http')) {
      return origin
    }
    return authorityOf(origin).toLowerCase()
  }

  // host 空 / 无站点配置 / 未启用 / 该位为 0 → 全局默认（询问?3:拒绝2）；否则站点值
  private sitePermModeFor(host: string, globalAskFirst: boolean, pick: (_s: SiteSetting) => number): number {
    const fallback = globalAskFirst ? SITE_PERM_ASK : SITE_MODE_OFF
    const site = host === '' ? null : this.settings.getSiteSetting(host)
    if (site === null || !site.enabled) {
      return fallback
    }
    const mode = pick(site)
    return mode === 0 ? fallback : mode
  }

  // 勾选「不再询问」→ 写站点配置；允许=1 / 拒绝=2，仅写询问中出现的资源位
  private rememberPermChoice(host: string, askedRes: string[], mode: number): void {
    if (host === '') {
      return
    }
    const site = this.settings.obtainSiteSetting(host)
    site.enabled = true
    for (const res of askedRes) {
      if (res === PROTECTED_RES_AUDIO) {
        site.micMode = mode
      } else if (res === PROTECTED_RES_VIDEO) {
        site.cameraMode = mode
      }
    }
    this.settings.upsertSiteSetting(site)
  }

  // grant 前系统权限申请（RECORD_AUDIO→MICROPHONE、CAMERA→CAMERA）。
  // 用户已授权则直接 grant；系统拒绝则从集合剔除后 grant 余下，全空则 deny
  private grantWithSystemPermission(request: PermissionRequest, wanted: string[]): void {
    const sysPerms: Permissions[] = []
    if (wanted.includes(PROTECTED_RES_AUDIO)) {
      sysPerms.push('ohos.permission.MICROPHONE' as Permissions)
    }
    if (wanted.includes(PROTECTED_RES_VIDEO)) {
      sysPerms.push('ohos.permission.CAMERA' as Permissions)
    }
    if (sysPerms.length === 0) {
      try {
        request.grant(wanted)
      } catch (error) {
        console.error('grant permission failed')
      }
      return
    }
    const context = this.getUIContext().getHostContext() as common.UIAbilityContext
    abilityAccessCtrl.createAtManager().requestPermissionsFromUser(context, sysPerms)
      .then((result: PermissionRequestResult) => {
        const granted: string[] = []
        const micOk = !wanted.includes(PROTECTED_RES_AUDIO) || this.sysPermGranted(result, 'ohos.permission.MICROPHONE')
        const camOk = !wanted.includes(PROTECTED_RES_VIDEO) || this.sysPermGranted(result, 'ohos.permission.CAMERA')
        for (const res of wanted) {
          if (res === PROTECTED_RES_AUDIO && !micOk) {
            continue
          }
          if (res === PROTECTED_RES_VIDEO && !camOk) {
            continue
          }
          granted.push(res)
        }
        if (granted.length === 0) {
          request.deny()
        } else {
          try {
            request.grant(granted)
          } catch (error) {
            console.error('grant permission failed')
          }
        }
      })
      .catch(() => {
        request.deny()
      })
  }

  private sysPermGranted(result: PermissionRequestResult, perm: string): boolean {
    const index = result.permissions.indexOf(perm)
    if (index < 0) {
      return false
    }
    return result.authResults[index] === 0
  }

  // 资源 key → 「标签：说明」；未知 key 原样返回
  private permResourceLine(res: string): string {
    const context = this.getUIContext().getHostContext() as common.UIAbilityContext
    const rm = context.resourceManager
    if (res === PROTECTED_RES_AUDIO) {
      return rm.getStringByNameSync('perm_res_item', rm.getStringByNameSync('perm_mic_label'),
        rm.getStringByNameSync('perm_mic_desc'))
    }
    if (res === PROTECTED_RES_VIDEO) {
      return rm.getStringByNameSync('perm_res_item', rm.getStringByNameSync('perm_camera_label'),
        rm.getStringByNameSync('perm_camera_desc'))
    }
    return res
  }

  // 权限询问弹窗：
  // 标题「%1$s 请求使用」（host 空补「未知网站」），
  // 正文逐行「- %1$s」（资源描述，\n 分隔），按钮允许/拒绝
  private showPermissionDialog(host: string, askRes: string[],
    callback: (granted: string[], remember: boolean) => void): void {
    const context = this.getUIContext().getHostContext() as common.UIAbilityContext
    const rm = context.resourceManager
    this.permPendingGrant = askRes
    this.permAskCallback = callback
    this.permRemember = false
    this.permDialogTitle = rm.getStringByNameSync('perm_request_use',
      host === '' ? rm.getStringByNameSync('perm_unknown_site') : host)
    const lines: string[] = []
    for (const res of askRes) {
      lines.push(rm.getStringByNameSync('perm_line_prefix', this.permResourceLine(res)))
    }
    this.permDialogLines = lines
    // 模态、可取消（cancel → deny）
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.PermissionAskDialog()
      },
      isModal: true,
      backgroundColor: ImmersiveLight.hostColor,
      systemMaterial: ImmersiveLight.current?.dialog,
      autoCancel: true,
      onWillDismiss: (action: DismissDialogAction) => {
        // 点遮罩/返回键 = deny
        action.dismiss()
        this.finishPermDialog([], this.permRemember)
      },
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.permDialogId = dialogId
    }).catch((_error: BusinessError) => {
      console.error('open permission dialog failed')
    })
  }

  private finishPermDialog(granted: string[], remember: boolean): void {
    this.permDialogVisibleOff()
    const callback = this.permAskCallback
    this.permAskCallback = null
    if (callback !== null) {
      callback(granted, remember)
    }
  }

  private permDialogVisibleOff(): void {
    if (this.permDialogId >= 0) {
      this.getUIContext().getPromptAction().closeCustomDialog(this.permDialogId)
      this.permDialogId = -1
    }
  }

  @Builder
  PermissionAskDialog() {
    Column() {
      Text(this.permDialogTitle)
        .fontSize(16)
        .fontWeight(FontWeight.Bold)
        .fontColor($r('app.color.fg'))
        .maxLines(1)
        .textOverflow({ overflow: TextOverflow.Ellipsis })
        .width('100%')
        .padding({ left: 16, right: 16, top: 8, bottom: 8 })
        .margin({ bottom: 6 })
      // 正文多行 \n 连接
      Column() {
        ForEach(this.permDialogLines, (line: string) => {
          Text(line)
            .fontSize(14)
            .fontColor($r('app.color.fg'))
            .width('100%')
        }, (line: string) => line)
      }
      .alignItems(HorizontalAlign.Start)
      .width('100%')
      .padding({ left: 16, right: 16, top: 8, bottom: 8 })
      // 「不再询问」复选框默认不勾
      Row({ space: 10 }) {
        Checkbox()
          .select(this.permRemember)
          .selectedColor($r('app.color.accent'))
          .onChange((value: boolean) => {
            this.permRemember = value
          })
        Text($r('app.string.perm_remember_choice'))
          .fontSize(14)
          .fontColor($r('app.color.fg'))
          .layoutWeight(1)
          .onClick(() => {
            this.permRemember = !this.permRemember
          })
      }
      .width('100%')
      .alignItems(VerticalAlign.Center)
      .padding({ left: 16, right: 16, top: 8, bottom: 8 })
      // 按钮行右对齐：拒绝在左、允许在右
      Row() {
        Blank()
        Text($r('app.string.perm_refuse'))
          .fontSize(14)
          .fontColor($r('app.color.dialog_action'))
          .textAlign(TextAlign.Center)
          .constraintSize({ minWidth: 56 })
          .padding(16)
          .onClick(() => {
            const remember = this.permRemember
            this.finishPermDialog([], remember)
          })
        Text($r('app.string.perm_allow'))
          .fontSize(14)
          .fontColor($r('app.color.dialog_action'))
          .textAlign(TextAlign.Center)
          .constraintSize({ minWidth: 56 })
          .padding(16)
          .onClick(() => {
            const granted = this.permPendingGrant
            const remember = this.permRemember
            this.finishPermDialog(granted, remember)
          })
      }
      .width('100%')
      .margin({ left: 16, right: 16, top: 12 })
    }
    .width(computeDialogWidthVp())
    .padding({ top: 12, bottom: 12 })
    .backgroundColor(ImmersiveLight.innerColor($r('app.color.dialog_bg')))
    .borderRadius(18)
    .border({ width: 1, color: ImmersiveLight.innerColor($r('app.color.dialog_border')) })
    .transition(ImmersiveLight.current ? TransitionEffect.IDENTITY : dialogTransition())
  }

  // 先取得鸿蒙系统权限，再向 ArkWeb 返回结果；系统拒绝时不能向网页报告允许。
  private requestGeoSystemPermission(callback: (granted: boolean) => void): void {
    const context = this.getUIContext().getHostContext() as common.UIAbilityContext
    const permission = 'ohos.permission.APPROXIMATELY_LOCATION'
    const perms: Permissions[] = [permission as Permissions]
    abilityAccessCtrl.createAtManager().requestPermissionsFromUser(context, perms)
      .then((result: PermissionRequestResult) => {
        callback(this.sysPermGranted(result, permission))
      })
      .catch(() => {
        callback(false)
      })
  }

  private closeGeoDialog(): void {
    if (this.geoDialogId >= 0) {
      this.getUIContext().getPromptAction().closeCustomDialog(this.geoDialogId)
      this.geoDialogId = -1
    }
  }

  private finishGeoDialog(allow: boolean, remember: boolean): void {
    this.closeGeoDialog()
    const invoke = this.geoInvoke
    this.geoInvoke = null
    if (invoke === null) {
      return
    }
    const origin = this.geoPendingOrigin
    if (allow) {
      const host = this.geoPageOrigin
      this.requestGeoSystemPermission((granted: boolean): void => {
        invoke(origin, granted, granted && remember)
        if (granted && remember && host !== '') {
          const site = this.settings.obtainSiteSetting(host)
          site.enabled = true
          site.geoMode = SITE_MODE_ON
          this.settings.upsertSiteSetting(site)
        }
      })
    } else {
      // invoke(origin,false,false)——retain 恒 false
      invoke(origin, false, false)
      if (remember && this.geoPageOrigin !== '') {
        // 拒绝记忆 = 模式2
        const site = this.settings.obtainSiteSetting(this.geoPageOrigin)
        site.enabled = true
        site.geoMode = SITE_MODE_OFF
        this.settings.upsertSiteSetting(site)
      }
    }
  }

  @Builder
  GeoAskDialog() {
    Column() {
      Text($r('app.string.geo_allow_title'))
        .fontSize(16)
        .fontWeight(FontWeight.Bold)
        .fontColor($r('app.color.fg'))
        .maxLines(1)
        .textOverflow({ overflow: TextOverflow.Ellipsis })
        .width('100%')
        .padding({ left: 16, right: 16, top: 8, bottom: 8 })
        .margin({ bottom: 6 })
      // 「%1$s 想要使用你的位置信息。」
      Text(this.geoDialogMessage)
        .fontSize(14)
        .fontColor($r('app.color.fg'))
        .width('100%')
        .padding({ left: 16, right: 16, top: 8, bottom: 8 })
      // 「不再询问」复选框
      Row({ space: 10 }) {
        Checkbox()
          .select(this.permRemember)
          .selectedColor($r('app.color.accent'))
          .onChange((value: boolean) => {
            this.permRemember = value
          })
        Text($r('app.string.perm_remember_choice'))
          .fontSize(14)
          .fontColor($r('app.color.fg'))
          .layoutWeight(1)
          .onClick(() => {
            this.permRemember = !this.permRemember
          })
      }
      .width('100%')
      .alignItems(VerticalAlign.Center)
      .padding({ left: 16, right: 16, top: 8, bottom: 8 })
      // 拒绝在左、允许在右
      Row() {
        Blank()
        Text($r('app.string.perm_refuse'))
          .fontSize(14)
          .fontColor($r('app.color.dialog_action'))
          .textAlign(TextAlign.Center)
          .constraintSize({ minWidth: 56 })
          .padding(16)
          .onClick(() => {
            const remember = this.permRemember
            this.finishGeoDialog(false, remember)
          })
        Text($r('app.string.perm_allow'))
          .fontSize(14)
          .fontColor($r('app.color.dialog_action'))
          .textAlign(TextAlign.Center)
          .constraintSize({ minWidth: 56 })
          .padding(16)
          .onClick(() => {
            const remember = this.permRemember
            this.finishGeoDialog(true, remember)
          })
      }
      .width('100%')
      .margin({ left: 16, right: 16, top: 12 })
    }
    .width(computeDialogWidthVp())
    .padding({ top: 12, bottom: 12 })
    .backgroundColor(ImmersiveLight.innerColor($r('app.color.dialog_bg')))
    .borderRadius(18)
    .border({ width: 1, color: ImmersiveLight.innerColor($r('app.color.dialog_border')) })
    .transition(ImmersiveLight.current ? TransitionEffect.IDENTITY : dialogTransition())
  }

  // 方向位：down 时实时查询。
  //   bit1 后退 = 可后退 || 非主页（退到底会关标签仍算有动作）
  //   bit2 前进 = 可前进 || 有最近关闭标签可重开
  // 「页面横向可滚时方向位=0」的滚动闸无 ArkWeb 等价查询接口，
  // 不实现（已记入 SwipeNavGesture.ets 差异说明）。
  private directionBits(): number {
    if (!this.settings.swipeSwitchTab) {
      return 0
    }
    let bits = 0
    if (this.tabStore.canNavigateBack(this.tab)) {
      bits |= 1
    }
    if (this.tabStore.canNavigateForward(this.tab)) {
      bits |= 2
    }
    return bits
  }

  // 取手势触点的屏幕绝对坐标：ArkUI 把 globalX/globalY 放在 GestureEvent.fingerList[i]
  // （component/gesture.d.ts:592 FingerInfo），GestureEvent 本身只有 offsetX/offsetY（相对起点）
  // 与 localX/localY（相对组件），语义等同 FingerInfo.globalX/globalY。
  // 返回 [x, y]；fingerList 为空（键盘/手柄触发）时退回 0,0。
  // ★ 捏合缩放（Pinch）期间系统会做未处理触摸的补偿分发（CompensateTouchMoveEvent），
  //   此时 fingerList 可能长度>0 但首元素为 undefined；真机日志（2026-11-25）：
  //   Cannot read property globalX of undefined → JS_ERROR 进程退出（闪退）。
  //   故除判空数组外还必须逐元素校验，取到 undefined 即退回 0,0，绝不可直接读属性。
  private gestureGlobalPoint(event: GestureEvent): number[] {
    const fingers = event.fingerList
    if (fingers !== undefined) {
      for (let i = 0; i < fingers.length; i++) {
        const finger = fingers[i]
        if (finger !== undefined && finger !== null) {
          try {
            const globalX = finger.globalX
            const globalY = finger.globalY
            if (globalX !== undefined && globalY !== undefined) {
              return [globalX, globalY]
            }
          } catch (error) {
            // 系统补偿触摸事件可能提供失效 FingerInfo，忽略该触点并继续兜底。
            console.error('read gesture global point failed')
          }
        }
      }
    }
    return [0, 0]
  }

  // 指示层复位：取消动画、alpha=1、
  // translationX=0、隐藏（复位语义已并入 SwipeNavGesture 回调与手势回调，见上）
  // ============ 页面重定向控制 ============
  // 加载拦截规则按以下顺序执行，不可调换：
  //   1. 预览标签激活时全拦，本端无预览功能，略；
  //   2. 应用发起的加载放行——本端等价物是
  //      RedirectControl「允许一次」重放标记（ArkWeb 的 loadUrl 会再进
  //      onLoadIntercept，应用发起加载不回调，故需标记，取用即消费；
  //   3. 当前页或目标非 http(s) → 放行；
  //   4. 站点已允许重定向 → 放行，查表键是当前页 authority，含端口；
  //   5. 当前站点键非空且与目标键相等（忽略大小写）→ 放行；
  //   6. 其余一律拦截，仅对当前标签弹出询问。
  // 「点击跳转」与「服务端 3xx」一视同仁进入本判定，不按手势区分
  // （isRedirect 与无手势标志不参与询问判定）。
  private shouldAskRedirect(url: string, isMainFrame: boolean): boolean {
    if (!isMainFrame || url === '') {
      return false
    }
    // 2：「允许一次」的重放放行，取用即消费
    if (RedirectControl.getInstance().consume(url)) {
      return false
    }
    // 3：仅 http(s) 参与判定
    if (!isStrictHttp(url) || !isStrictHttp(this.tab.url)) {
      return false
    }
    // 4：该站点已允许重定向（站点配置覆盖全局）。
    // 查表键是当前页 authority（"://" 后到首个 "/"，含端口、
    // 保留大小写），不是注册域也不是去端口的 host。
    if (this.settings.siteRedirectAllowed(authorityOf(this.tab.url))) {
      return false
    }
    // 5：同站键相等 → 放行。当前键为空不视为同站。
    const currentKey = siteKeyOf(this.tab.url)
    const targetKey = siteKeyOf(url)
    return !(currentKey !== '' && targetKey.toLowerCase() === currentKey.toLowerCase())
  }

  private isCurrentTab(): boolean {
    return !this.tab.isClosed() && this.tabStore.current() === this.tab
  }

  // 命中询问时弹 Snackbar：
  //   文案 = 目标站点键非空 ? 「允许页面重定向到 %s 吗？」 : 「允许页面重定向吗？」
  //   动作 = 「允许一次」，点击 → 重新 loadUrl（放行这一次导航）
  private askRedirectNavigation(url: string): void {
    const targetKey = siteKeyOf(url)
    const message = targetKey === ''
      ? this.redirectAskText('orig_redirect_ask', '允许页面重定向吗？')
      : this.redirectAskText('orig_redirect_ask_host', '允许页面重定向到 %s 吗？').replace('%s', targetKey)
    AppStorage.setOrCreate('uia_redirect_request', JSON.stringify({
      'tabId': this.tab.pageId,
      'url': url,
      'message': message,
      'action': this.redirectAskText('orig_redirect_allow_once', '允许一次')
    }))
    emitter.emit({ eventId: UIA_REDIRECT_EVENT_ID }, { data: {} })
  }

  private redirectAskText(name: string, fallback: string): string {
    const context = this.getUIContext().getHostContext()
    if (context === undefined) {
      return fallback
    }
    try {
      return context.resourceManager.getStringByNameSync(name)
    } catch (error) {
      return fallback
    }
  }

  // file:// uri 解析为沙箱路径后进查看器
  private openPdfPreview(url: string): void {
    const path = fileUriPath(url)
    if (path === '') {
      return
    }
    this.pdfPreviewPath = path
    this.pdfPreviewName = baseNameOrPath(path)
  }

  private closePdfPreview(): void {
    this.pdfPreviewPath = ''
    this.pdfPreviewName = ''
  }

  private pageMaskRgba(): string {
    const alpha = this.settings.isNightActive()
      ? Math.max(0, Math.min(255, Math.round(this.settings.nightFilter))) / 255
      : 0
    return `rgba(0,0,0,${alpha.toFixed(3)})`
  }

  // 内部页 100；有站点缩放用站点值否则全局；
  // liveZoom>0 时为缩放弹窗拖动实时预览
  private textZoomForTab(url: string): number {
    if (this.tab.liveZoom > 0) {
      return this.tab.liveZoom
    }
    if (!url.startsWith('http')) {
      return 100
    }
    const host = hostOf(url)
    const siteZoom = this.settings.getSiteFontZoom(host)
    if (siteZoom > 0) {
      return siteZoom
    }
    return this.settings.textZoom
  }

  private recordNetworkRequest(url: string, blocked: boolean, rangeFirst: boolean = false): void {
    if (!url.startsWith('http://') && !url.startsWith('https://')) {
      return
    }
    // 拦截器出口：内部页（file:// 内部 html）与注入 CSS 不进日志
    if (url.endsWith('via_inject_blocker.css')) {
      return
    }
    const lower = url.toLowerCase()
    const queryIndex = lower.indexOf('?')
    const hashIndex = lower.indexOf('#')
    let endIndex = lower.length
    if (queryIndex >= 0 && queryIndex < endIndex) {
      endIndex = queryIndex
    }
    if (hashIndex >= 0 && hashIndex < endIndex) {
      endIndex = hashIndex
    }
    const path = lower.substring(0, endIndex)
    const dotIndex = path.lastIndexOf('.')
    let resourceType = ''
    if (dotIndex > path.lastIndexOf('/') && dotIndex >= path.lastIndexOf(':') + 3) {
      resourceType = path.substring(dotIndex + 1)
    }
    const mediaTypes: string[] = MEDIA_EXTENSIONS
    // 媒体判定 = 扩展名白名单命中 或 首段 Range 请求（bytes=0-）；
    // 后者捕获无扩展名的直链视频（<video> 拉流带 Range）
    const isMedia = mediaTypes.indexOf(resourceType) >= 0 || rangeFirst
    // 媒体白名单页（v.qq/youku/iqiyi/mgtv/bilibili/ximalaya/film.qq）
    // 已置白名单标记时不记录媒体类资源
    if (isMedia && skipsMediaDetection(hostOf(this.tab.url))) {
      return
    }
    // 记录去重时间戳：拦截器放行的请求随后仍会到达网络栈
    // （SchemeHandler 回调），SchemeHandler 侧凭此窗口跳过重复记录
    if (this.interceptRecordedAt.size > 1000) {
      this.interceptRecordedAt.clear()
    }
    this.interceptRecordedAt.set(url, Date.now())
    this.tab.networkLogSequence = this.tab.networkLogSequence + 1
    this.tab.networkLogs.push(new NetworkLogEntry(this.tab.networkLogSequence, url, resourceType,
      isMedia, blocked, Date.now()))
    // 地址栏和菜单共用去重列表，最近一次请求排在最前。
    if (isMedia && this.tab.sniffedMedia[0] !== url) {
      const next = this.tab.sniffedMedia.filter((item: string): boolean => item !== url)
      next.unshift(url)
      this.tab.sniffedMedia = next
    }
  }

  // BFCache 是 ArkWeb 对保留 WebView 栈的近似：网页不满足缓存条件或内存不足时仍可能重载。
  private applyBackForwardCache(url: string): void {
    try {
      const options = new webview.BackForwardCacheOptions()
      options.size = this.settings.siteBackReloadAllowed(hostOf(url)) ? 5 : 0
      options.timeToLive = 600
      this.tab.controller.setBackForwardCacheOptions(options)
    } catch (error) {
      console.error('set back-forward cache options failed')
    }
  }

  private applyAdvancedSettings(): void {
    try {
      this.tab.controller.enableSafeBrowsing(true)
    } catch (error) {
      console.error('enableSafeBrowsing failed')
    }
    applyCookiePolicy(this.settings.cookiesEnabled, this.settings.cookiesBlockThirdParty)
  }
  private lastAppliedUa: string = ''

  private showWebMessage(url: string, message: string, result: JsResult, canCancel: boolean,
    input?: ViaDialogText): void {
    if (!this.isCurrentTab() || !this.isPageVisible() || this.closeWebMessage !== undefined) {
      result.handleCancel()
      return
    }
    // 百度客户端桥接探测不需要用户输入。
    if (input !== undefined && message.startsWith('BdboxApp:{"obj":"')) {
      result.handlePromptConfirm('')
      return
    }
    const host = hostOfUrl(url)
    const key = host || 'default'
    // 输入框不消耗提示框或确认框的频率额度。
    const rate = input !== undefined ? undefined : (canCancel ? confirmRate : alertRate)
    const action = rate?.request(key, systemDateTime.getUptime(systemDateTime.TimeType.STARTUP))
    if (action === WebMessageAction.CANCEL) {
      result.handleCancel()
      return
    }
    const check = action === WebMessageAction.OFFER_MUTE
      ? new ViaDialogCheck($r('app.string.web_message_ignore_minute')) : undefined
    let finished = false
    const finish = (accepted: boolean, button: boolean): void => {
      if (finished) {
        return
      }
      finished = true
      this.closeWebMessage = undefined
      if (button && rate !== undefined) {
        rate.respond(key, systemDateTime.getUptime(systemDateTime.TimeType.STARTUP), check?.checked === true)
      }
      if (!accepted) {
        result.handleCancel()
      } else if (input !== undefined) {
        result.handlePromptConfirm(input.text)
      } else {
        result.handleConfirm()
      }
    }
    try {
      const close = showViaConfirm(this.getUIContext(), {
        title: host === '' ? $r('app.string.web_message_title') : $r('app.string.web_message_from', host),
        message: message,
        check: check,
        input: input,
        autoCancel: false,
        primaryButton: canCancel ? {
          value: $r('app.string.cancel'),
          action: (): void => finish(false, true)
        } : undefined,
        secondaryButton: {
          value: $r('app.string.confirm'),
          action: (): void => finish(true, true)
        },
        cancel: (): void => finish(false, false)
      })
      if (!finished) {
        this.closeWebMessage = close
      }
    } catch {
      finish(false, false)
    }
  }

  private openPopupTab(event: OnWindowNewEvent): void {
    const newTab = this.tabStore.openWindowTab()
    try {
      event.handler.setWebController(newTab.controller)
    } catch (error) {
      const index = this.tabStore.tabs.findIndex((tab: TabItem): boolean => tab.id === newTab.id)
      if (index >= 0) {
        this.tabStore.closeTab(index)
      }
      this.rejectPopup(event)
      console.error('setWebController for new window failed')
    }
  }

  private askPopupCreation(event: OnWindowNewEvent): void {
    const host = hostOf(this.tab.url)
    const prompt = host === '' ? '允许页面打开弹出窗口吗？' : `允许 ${host} 打开弹出窗口吗？`
    showViaConfirm(this.getUIContext(), {
      title: $r('app.string.EntryAbility_label'),
      message: prompt,
      autoCancel: false,
      primaryButton: {
        value: $r('app.string.cancel'),
        action: (): void => {
          this.rejectPopup(event)
        }
      },
      secondaryButton: {
        value: $r('app.string.confirm'),
        action: (): void => {
          this.openPopupTab(event)
        }
      },
      cancel: (): void => {
        this.rejectPopup(event)
      }
    })
  }

  private rejectPopup(event: OnWindowNewEvent): void {
    try {
      event.handler.setWebController(null as never)
    } catch (error) {
      console.error('reject popup controller failed')
    }
  }

  private applyUa(url: string): void {
    const ua = this.settings.uaForHost(hostOf(url))
    if ((ua ?? '') === this.lastAppliedUa) {
      return
    }
    if (ua !== null) {
      try {
        this.tab.controller.setCustomUserAgent(ua)
        this.lastAppliedUa = ua
      } catch (error) {
        console.error('setCustomUserAgent failed')
      }
    } else if (this.lastAppliedUa !== '') {
      // 切回默认 UA 时恢复系统默认
      try {
        this.tab.controller.setCustomUserAgent('')
        this.lastAppliedUa = ''
      } catch (error) {
        console.error('reset user agent failed')
      }
    }
  }

  private updateNavState(): void {    try {
      this.tab.canBack = this.tab.controller.accessBackward()
      this.tab.canForward = this.tab.controller.accessForward()
    } catch (error) {
      console.error('access nav state failed')
    }
  }

  private saveHistory(url: string): void {
    if (this.tab.incognito || !url.startsWith('http')) {
      return
    }
    const title = this.tab.title !== '' ? this.tab.title : url
    this.db.addHistory(title, url).catch((error: BusinessError) => {
      console.error(`add history failed: ${error.message}`)
    })
    this.tabStore.snapshot(this.settings)
  }

  // 统一上下文菜单（普通网页分支）：
  // 图片/链接同一菜单，条目集/顺序/条件固定，
  // 展示形态 = 触点锚定卡片（40% 遮罩 + 18dp 圆角 + min(240, 短边×4/7) 宽），
  // 按隐藏设置过滤，尾部保留「更多选项」(36) 和「定制菜单」(37)。
  private handleContextMenu(event?: OnContextMenuShowEvent): boolean {
    if (event === undefined) {
      return false
    }
    const anchor = this.contextMenuAnchor(event.param.x(), event.param.y())
    if (event.param.getInputFieldType() === 2) {
      try {
        event.result.requestPasswordAutoFill()
      } catch (error) {
        console.error('request password autofill failed')
      }
      event.result.closeContextMenu()
      return true
    }
    // 主页文档：收藏链接走主页收藏菜单；logo（via://bookmarks）、
    // 空白区域等非收藏元素一律不弹菜单
    if (this.homeDocAlive) {
      this.openHomeFavMenu(event.param.getLinkUrl(), anchor[0], anchor[1])
      event.result.closeContextMenu()
      return true
    }
    const link = event.param.getLinkUrl()
    const src = event.param.getSourceUrl()
    if (link === '' && src === '') {
      return false
    }
    this.openWebContextMenu(event, link, src, anchor)
    // 应用已展示自有菜单：关闭 ArkWeb 原生菜单并释放其上下文，否则下一次长按不再回调
    event.result.closeContextMenu()
    return true
  }

  // 窗口坐标锚点（vp）：优先取最近一次触摸/右键指针的窗口坐标；
  // 无近期指针事件（键盘触发等）时用 Web 组件矩形把组件内坐标换算到窗口坐标
  private contextMenuAnchor(xPx: number, yPx: number): number[] {
    if (this.pointerWindowX >= 0 && Date.now() - this.pointerWindowTime <= 2000) {
      return [this.pointerWindowX, this.pointerWindowY]
    }
    const ui = this.getUIContext()
    let ox = 0
    let oy = 0
    try {
      const rect = ui.getComponentUtils().getRectangleById(this.webHostId())
      ox = ui.px2vp(rect.windowOffset.x)
      oy = ui.px2vp(rect.windowOffset.y)
    } catch (error) {
      console.error('get web rect failed')
    }
    return [ox + ui.px2vp(xPx), oy + ui.px2vp(yPx)]
  }

  private webHostId(): string {
    return `uia_tabweb_${this.tab.pageId}`
  }

  private ctxOwner(): string {
    return `tab_${this.tab.pageId}`
  }

  private recordTouchAnchor(event: TouchEvent): void {
    if (event.type !== TouchType.Down && event.type !== TouchType.Move) {
      return
    }
    if (event.touches.length > 0) {
      this.pointerWindowX = event.touches[0].windowX
      this.pointerWindowY = event.touches[0].windowY
      this.pointerWindowTime = Date.now()
    }
  }

  private recordMouseAnchor(event: MouseEvent): void {
    if (event.action !== MouseAction.Press && event.action !== MouseAction.Release) {
      return
    }
    this.pointerWindowX = event.windowX
    this.pointerWindowY = event.windowY
    this.pointerWindowTime = Date.now()
  }

  // 构建候选条目，过滤后展示。
  // 触摸/右键的窗口锚点由调用方换算后传入（vp）。
  private openWebContextMenu(event: OnContextMenuShowEvent, link: string, src: string, anchor: number[]): void {
    const selection = event.param.getSelectionText()
    const pageHttp = this.tab.url.startsWith('http://') || this.tab.url.startsWith('https://')
    // 按图片 src 判定：http/data:/file:// 均可分享/识码
    const shareable = src.startsWith('http://') || src.startsWith('https://') ||
      src.startsWith('data:') || src.startsWith('file://')
    const networkLink = link.startsWith('http://') || link.startsWith('https://')
    const candidates: CtxMenuEntry[] = []
    if (networkLink) {
      candidates.push(new CtxMenuEntry(0, $r('app.string.open_in_background'), (): void => {
        this.tabStore.newTabAt(link, true)
      }))
      candidates.push(new CtxMenuEntry(1, $r('app.string.open_new_tab_short'), (): void => {
        this.tabStore.newTabAt(link, false)
      }))
      candidates.push(new CtxMenuEntry(41, $r('app.string.save_link_as'), (): void => {
        this.downloadLink(link)
      }))
    }
    if (src !== '') {
      // 查看图片(2)：图片地址新标签打开
      candidates.push(new CtxMenuEntry(2, $r('app.string.orig_b0'), (): void => {
        this.tabStore.newTabAt(src, false)
      }))
      // 下载图片(38)：下载管线（mime image/*）
      candidates.push(new CtxMenuEntry(38, $r('app.string.orig_a1'), (): void => {
        this.downloadLink(src)
      }))
      // 保存图片(6)：写入系统相册
      candidates.push(new CtxMenuEntry(6, $r('app.string.orig_aq'), (): void => {
        this.saveImageToGallery(src)
      }))
      if (shareable) {
        // 复制图片(39) → 剪贴板 →「已复制图片」
        candidates.push(new CtxMenuEntry(39, $r('app.string.copy_image'), (): void => {
          this.copyImage(src)
        }))
        // 分享图片(33)：系统分享
        candidates.push(new CtxMenuEntry(33, $r('app.string.orig_ts'), (): void => {
          shareLink(() => this.getUIContext(), src)
        }))
      }
      if (isStrictHttp(src) && availableImageSearchEngines(this.settings.longPressHidden).length > 0) {
        // 网络图片允许从已启用的引擎中选择搜索。
        candidates.push(new CtxMenuEntry(7, $r('app.string.orig_sw'), (): void => {
          this.showImageSearchMenu(src)
        }))
      }
      if (pageHttp && this.imageAllowedNow()) {
        // 看图模式(8)
        candidates.push(new CtxMenuEntry(8, $r('app.string.orig_ak'), (): void => {
          this.openPictureMode()
        }))
      }
    }
    // 页面信息(22)
    candidates.push(new CtxMenuEntry(22, $r('app.string.page_info'), (): void => {
      this.showPageInfo(link)
    }))
    const pageHost = hostOf(this.tab.url)
    if (pageHttp && this.settings.siteAdBlockEnabled(pageHost) && this.settings.siteJavaScriptEnabled(pageHost)) {
      candidates.push(new CtxMenuEntry(23, $r('app.string.mark_ad'), (): void => {
        this.tab.marker.start()
      }))
    }
    if (selection !== '') {
      // 复制链接文本(29)（ArkWeb 无锚文本源，以当前选中文本近似）
      candidates.push(new CtxMenuEntry(29, $r('app.string.orig_u'), (): void => {
        this.copyText(selection)
      }))
    }
    if (link !== '' && this.settings.jsEnabled) {
      // 自由复制(35)：注入自由复制选段脚本
      candidates.push(new CtxMenuEntry(35, $r('app.string.free_select'), (): void => {
        try {
          this.tab.controller.runJavaScript(freeSelectArmJs())
        } catch (error) {
          console.error('arm free select failed')
        }
      }))
    }
    if (shareable) {
      // 扫描二维码(34)：下载后识码
      candidates.push(new CtxMenuEntry(34, $r('app.string.scan_qr_code'), (): void => {
        this.scanQrFromImage(src)
      }))
    }
    if (link !== '') {
      // 复制链接 / 分享 / 二维码
      candidates.push(new CtxMenuEntry(3, $r('app.string.copy_link'), (): void => {
        copyLink(this.getUIContext(), link)
      }))
      candidates.push(new CtxMenuEntry(31, $r('app.string.share'), (): void => {
        shareLink(() => this.getUIContext(), link)
      }))
      candidates.push(new CtxMenuEntry(40, $r('app.string.qr_code'), (): void => {
        this.showQrDialog(link)
      }))
    }
    this.ctxCandidates = candidates
    this.ctxSize2 = 0
    this.ctxAnchorX = anchor[0]
    this.ctxAnchorY = anchor[1]
    this.applyCtxFilter(false)
    if (this.ctxEntries.length > 0) {
      ContextMenuState.getInstance().show(this.ctxEntries, this.ctxAnchorX, this.ctxAnchorY, this.ctxOwner())
    }
  }

  // 通过 ContextMenuPopup.filterCtxEntries 过滤尾部菜单项。
  // 「更多选项」(36) 展开重过滤，「定制菜单」(37) 打开设置页
  private applyCtxFilter(expand: boolean): void {
    this.ctxEntries = filterCtxEntries(this.ctxCandidates, this.settings.longPressHidden, expand,
      this.ctxSize2, $r('app.string.more_options'), $r('app.string.customize_menu'),
      (): void => {
        this.applyCtxFilter(true)
        ContextMenuState.getInstance().show(this.ctxEntries, this.ctxAnchorX, this.ctxAnchorY, this.ctxOwner())
      }, (): void => {
        this.onOpenPage('longPressCustom')
      })
  }


  // 使用已启用的图片搜索引擎，在新标签中打开结果。
  private showImageSearchMenu(src: string): void {
    let encoded = src
    try {
      encoded = encodeURIComponent(src)
    } catch (error) {
      encoded = src
    }
    const engines = availableImageSearchEngines(this.settings.longPressHidden)
    if (engines.length === 0) {
      return
    }
    showViaList(this.getUIContext(), {
      title: '以图搜图',
      items: engines.map(engine => engine.name),
      onSelect: (index: number) => this.tabStore.newTabAt(engines[index].template + encoded, false)
    })
  }

  // 看图模式注入（无图片时 alert「无图片」）
  private openPictureMode(): void {
    try {
      this.tab.controller.runJavaScript(PICTURE_MODE_JS)
    } catch (error) {
      console.error('open picture mode failed')
    }
  }

  // 页面信息弹窗：正文 标题：/页面链接：/选中链接：
  private showPageInfo(link: string): void {
    showViaConfirm(this.getUIContext(), {
      title: '页面信息',
      message: `标题：${this.tab.title}\n\n页面链接：${this.tab.url}\n\n选中链接：${link}`,
      primaryButton: {
        value: $r('app.string.confirm'),
        action: () => {
        }
      },
      cancel: () => {
      }
    })
  }

  private copyText(text: string): void {
    const data = pasteboard.createData(pasteboard.MIMETYPE_TEXT_PLAIN, text)
    pasteboard.getSystemPasteboard().setData(data).then(() => {
      showViaToastOptions(this.getUIContext(), { message: $r('app.string.copied')})
    }).catch(() => {
      console.error('copy text failed')
    })
  }

  // 下载图片后识码（结果弹窗：确定=当前页打开、复制）。
  // ArkTS：http 拉图落盘 cache → decodeImageFile（系统 detectBarcode 优先，无 ScanKit 时库解码）→ 结果弹窗，用后即删临时文件
  private scanQrFromImage(src: string): void {
    if (!src.startsWith('http')) {
      return
    }
    const context = this.getUIContext().getHostContext() as common.UIAbilityContext
    const client = http.createHttp()
    client.request(src, {
      method: http.RequestMethod.GET,
      expectDataType: http.HttpDataType.ARRAY_BUFFER
    }).then((resp: http.HttpResponse) => {
      client.destroy()
      const data = resp.result instanceof ArrayBuffer ? resp.result : new ArrayBuffer(0)
      const path = `${context.cacheDir}/via_qr_image`
      const file = fileIo.openSync(path,
        fileIo.OpenMode.READ_WRITE | fileIo.OpenMode.CREATE | fileIo.OpenMode.TRUNC)
      fileIo.writeSync(file.fd, data)
      fileIo.closeSync(file)
      decodeImageFile(path).then((value: string) => {
        try {
          fileIo.unlinkSync(path)
        } catch (error) {
          console.error('remove qr temp image failed')
        }
        if (value === '') {
          return
        }
        showViaConfirm(this.getUIContext(), {
          title: '提示',
          message: value,
          primaryButton: {
            value: $r('app.string.confirm'),
            action: () => {
              this.tabStore.navigate(value)
            }
          },
          secondaryButton: {
            value: $r('app.string.copy'),
            action: () => {
              this.copyText(value)
            }
          },
          cancel: () => {
          }
        })
      }).catch(() => {
        try {
          fileIo.unlinkSync(path)
        } catch (error) {
          console.error('remove qr temp image failed')
        }
        console.error('decode qr image failed')
      })
    }).catch(() => {
      client.destroy()
      console.error('fetch qr image failed')
    })
  }

  // 链接二维码：超过 1024 字节时提示，弹窗展示并保存到公共 Download。
  private showQrDialog(link: string): void {
    if (link.length > 1024) {
      showViaToastOptions(this.getUIContext(), { message: $r('app.string.qr_url_too_long')})
      return
    }
    QrImageGenerator.generate(link, 512).then((pixelMap: image.PixelMap) => {
      this.qrPixelMap = pixelMap
      this.getUIContext().getPromptAction().openCustomDialog({
        width: computeDialogWidthVp(),
        builder: (): void => {
          this.QrDialog()
        },
        isModal: true,
        backgroundColor: ImmersiveLight.hostColor,
        systemMaterial: ImmersiveLight.current?.dialog,
        autoCancel: true,
        onWillDismiss: (action: DismissDialogAction) => {
          action.dismiss()
          this.closeQrDialog()
        },
        alignment: DialogAlignment.Center,
        maskColor: 'rgba(0,0,0,0.4)'
      }).then((dialogId: number) => {
        this.qrDialogId = dialogId
      }).catch((_error: BusinessError) => {
        this.releaseQrPixelMap()
        console.error('open qr dialog failed')
      })
    }).catch(() => {
      console.error('generate qr failed')
    })
  }

  private releaseQrPixelMap(): void {
    if (this.qrPixelMap !== undefined) {
      this.qrPixelMap.release()
      this.qrPixelMap = undefined
    }
  }

  private closeQrDialog(): void {
    if (this.qrDialogId >= 0) {
      this.getUIContext().getPromptAction().closeCustomDialog(this.qrDialogId)
      this.qrDialogId = -1
    }
    this.releaseQrPixelMap()
  }

  // 保存二维码：系统保存器默认落 Download，文件名为 qrcode-yyyyMMdd-HHmmss.png。
  private saveQrImage(): void {
    const pixelMap = this.qrPixelMap
    if (pixelMap === undefined) {
      return
    }
    const context = this.getUIContext().getHostContext()
    if (context === undefined) {
      return
    }
    const now = new Date()
    const name = `qrcode-${formatDateStamp(now)}-${formatTimeStamp(now)}.png`
    const options = new picker.DocumentSaveOptions()
    options.newFileNames = [name]
    const docPicker = new picker.DocumentViewPicker(context)
    docPicker.save(options).then((uris: Array<string>) => {
      if (uris.length === 0) {
        return
      }
      const packer = image.createImagePacker()
      packer.packToData(pixelMap, { format: 'image/png', quality: 100 }).then((data: ArrayBuffer) => {
        packer.release()
        const file = fileIo.openSync(uris[0], fileIo.OpenMode.READ_WRITE | fileIo.OpenMode.TRUNC)
        fileIo.writeSync(file.fd, data)
        fileIo.closeSync(file)
        this.closeQrDialog()
        showViaToastOptions(this.getUIContext(), { message: $r('app.string.qr_saved')})
      }).catch(() => {
        packer.release()
        console.error('pack qr png failed')
      })
    }).catch(() => {
      console.error('save qr image failed')
    })
  }

  @Builder
  QrDialog() {
    Column() {
      if (this.qrPixelMap !== undefined) {
        Image(this.qrPixelMap)
          .width(240)
          .height(240)
          .objectFit(ImageFit.Contain)
          .margin({ top: 16 })
      }
  // 粗体、居中、可点击保存。
      Text($r('app.string.save'))
        .fontSize(16)
        .fontWeight(FontWeight.Bold)
        .fontColor($r('app.color.dialog_action'))
        .textAlign(TextAlign.Center)
        .width('100%')
        .padding(16)
        .margin({ top: 8, bottom: 8 })
        .onClick(() => {
          this.saveQrImage()
        })
    }
    .width(computeDialogWidthVp())
    .backgroundColor(ImmersiveLight.innerColor($r('app.color.dialog_bg')))
    .borderRadius(18)
    .border({ width: 1, color: ImmersiveLight.innerColor($r('app.color.dialog_border')) })
    .transition(ImmersiveLight.current ? TransitionEffect.IDENTITY : dialogTransition())
  }

  // —— 网页文件选择：拍照或选择文件；临时照片保存到 cacheDir/uploads ——
  private showUploadSheet(finish: FileSelectorResult, multiple: boolean): void {
    const context = this.getUIContext().getHostContext()
    if (context === undefined) {
      finish.handleFileList([])
      return
    }
    showViaList(this.getUIContext(), {
      title: $r('app.string.choose_file'),
      items: [$r('app.string.take_photo'), $r('app.string.choose_file')],
      onSelect: (index: number) => {
        if (index === 0) {
          this.pickPhotoForUpload(finish)
        } else {
          this.pickFileForUpload(finish, multiple)
        }
      }
    })
  }

  // 拍照：系统相机（CameraKit cameraPicker）→ 复制进沙箱 cacheDir/uploads → 回传
  private pickPhotoForUpload(finish: FileSelectorResult): void {
    const context = this.getUIContext().getHostContext()
    if (context === undefined) {
      finish.handleFileList([])
      return
    }
    const profile: cameraPicker.PickerProfile = {
      cameraPosition: camera.CameraPosition.CAMERA_POSITION_BACK
    }
    cameraPicker.pick(context, [cameraPicker.PickerMediaType.PHOTO], profile)
      .then((result: cameraPicker.PickerResult) => {
        if (result.resultCode !== 0 || result.resultUri === undefined || result.resultUri === '') {
          finish.handleFileList([])
          return
        }
        try {
          const dir = `${context.cacheDir}/uploads`
          if (!fileIo.accessSync(dir)) {
            fileIo.mkdirSync(dir)
          }
          const dest = `${dir}/photo-${Date.now()}-${Math.floor(Math.random() * 10000)}.jpg`
          fileIo.copyFileSync(result.resultUri, dest)
          finish.handleFileList([dest])
        } catch (error) {
          console.error('copy camera photo failed')
          finish.handleFileList([])
        }
      })
      .catch(() => {
        console.error('camera picker failed')
        finish.handleFileList([])
      })
  }

  // 选择文件：系统文档选择器，多选按网页 isMultipleSelection
  private pickFileForUpload(finish: FileSelectorResult, multiple: boolean): void {
    const context = this.getUIContext().getHostContext()
    if (context === undefined) {
      finish.handleFileList([])
      return
    }
    const options = new picker.DocumentSelectOptions()
    options.maxSelectNumber = multiple ? 50 : 1
    const docPicker = new picker.DocumentViewPicker(context)
    docPicker.select(options).then((uris: Array<string>) => {
      finish.handleFileList(uris)
    }).catch(() => {
      finish.handleFileList([])
    })
  }

  private downloadLink(link: string): void {
    // 下载链接与网页下载同走确认弹层
    const pageUa = this.settings.uaForHost(hostOf(this.tab.url)) ?? ''
    DownloadCoordinator.getInstance().requestUrlDownload(link, this.tab.url, pageUa, '', this.tab.pageId)
  }

  // 复制图片到剪贴板 →「已复制图片」toast
  private copyImage(src: string): void {
    let ua = ''
    try {
      ua = this.tab.controller.getUserAgent()
    } catch (error) {
    }
    copyImageToPasteboard(src, this.tab.url, ua).then((ok: boolean) => {
      showViaToastOptions(this.getUIContext(), {
        message: ok ? $r('app.string.image_copied') : $r('app.string.image_copy_failed')})
    }).catch(() => {
    })
  }

  // 保存图片写入系统相册（photoAccessHelper + WRITE_IMAGEVIDEO）
  private saveImageToGallery(src: string): void {
    const context = this.getUIContext().getHostContext() as common.UIAbilityContext
    let ua = ''
    try {
      ua = this.tab.controller.getUserAgent()
    } catch (error) {
    }
    const name = imageNameFromUrl(src)
    ensureImageVideoPermission(context).then((granted: boolean) => {
      if (!granted) {
        showViaToastOptions(this.getUIContext(), {
          message: $r('app.string.image_save_failed')})
        return
      }
      saveImageToGallery(context, src, this.tab.url, ua, name).then((ok: boolean) => {
        showViaToastOptions(this.getUIContext(), {
          message: ok ? $r('app.string.image_saved') : $r('app.string.image_save_failed')})
      }).catch(() => {
      })
    }).catch(() => {
    })
  }

  // 元素隐藏 CSS（via_inject_blocker.css）
  // 命中视频站白名单（youku/iqiyi/mgtv/qq）时
  // 跳过元素隐藏 CSS 注入，视频站不被干扰
  private injectBlockerCss(pageUrl: string): void {
    if (hostOf(pageUrl) === 'challenges.cloudflare.com' || pageUrl.includes('/cdn-cgi/')) {
      return
    }
    const script = this.adBlocker.cssInjectScript(pageUrl)
    if (script === '') {
      return
    }
    try {
      this.tab.controller.runJavaScript(script)
    } catch (error) {
      console.error('inject blocker css failed')
    }
  }

  // 文档开始和加载完成时共用同一路径。无效名称只跳过字体，不影响其余脚本。
  private customFontScript(): string {
    const name = this.settings.uiFont
    if (name === '') {
      return ''
    }
    try {
      const encoded = encodeURIComponent(name).replace(/'/g, '%27')
      return CUSTOM_FONT_JS.replace('__PATH__', `/${encoded}`)
    } catch (error) {
      return ''
    }
  }

  private injectCustomFont(): void {
    const js = this.customFontScript()
    if (js === '') {
      return
    }
    this.tab.controller.runJavaScript(js).catch(() => {
      console.error('inject custom font failed')
    })
  }

  // 用只读句柄传递文本，避免 CSV 等文件触发下载。句柄交给 ArkWeb 后由其关闭。
  private localTextResponse(url: string): WebResourceResponse {
    const response = new WebResourceResponse()
    response.setResponseIsReady(false)
    response.setResponseMimeType('text/plain')
    response.setResponseEncoding('utf-8')
    const path = fileUriPath(url.split(/[?#]/, 1)[0])
    fileIo.open(path, fileIo.OpenMode.READ_ONLY).then((file: fileIo.File) => {
      response.setResponseCode(200)
      response.setReasonMessage('OK')
      response.setResponseData(file.fd)
    }).catch(() => {
      response.setResponseCode(404)
      response.setReasonMessage('Not Found')
      response.setResponseData(this.resourceText('file_not_exist'))
    }).finally(() => {
      response.setResponseIsReady(true)
    })
    return response
  }

  // 请求 URL 末段（解码后）等于所选字体名 → 回源 fonts 目录，
  // 头 Cache-Control immutable / ACAO * / Content-Type（mime 按扩展名，默认 font/ttf）
  private interceptFont(requestUrl: string): WebResourceResponse | null {
    const fontName = this.settings.uiFont
    if (fontName === '') {
      return null
    }
    const queryIndex = requestUrl.indexOf('?')
    const path = queryIndex >= 0 ? requestUrl.substring(0, queryIndex) : requestUrl
    if (decodedName(path) !== fontName) {
      return null
    }
    const context = this.getUIContext().getHostContext()
    if (context === undefined) {
      return null
    }
    const bytes = FontStore.getInstance().readBytes(context, fontName)
    if (bytes === null) {
      return null
    }
    const mime = FontStore.getInstance().mimeOf(fontName)
    const response = new WebResourceResponse()
    response.setResponseCode(200)
    response.setReasonMessage('OK')
    response.setResponseMimeType(mime)
    response.setResponseData(bytes)
    response.setResponseHeader([
      { headerKey: 'Cache-Control', headerValue: 'immutable' },
      { headerKey: 'Access-Control-Allow-Origin', headerValue: '*' },
      { headerKey: 'Content-Type', headerValue: mime }
    ])
    return response
  }

  private async prepareReader(): Promise<void> {
    if (this.tab.isHomePage() || !Reader.supportsUrl(this.tab.url) ||
      !this.settings.siteJavaScriptEnabled(hostOf(this.tab.url))) {
      return
    }
    const documentVersion = this.tab.readerDocumentVersion
    await Reader.injectReaderScripts(this.tab)
    if (this.tab.readerDocumentVersion === documentVersion) {
      this.onReaderReady()
    }
  }

  private expandFullText(): void {
    if (!this.settings.autoExpandFullText || this.tab.incognito || this.tab.isHomePage()) {
      return
    }
    const js = '(function(){var k=/(展开全文|阅读全文|查看全文|显示全文|展开剩余|show more|read more|view more)/i;if(k.test(document.body?document.body.innerText:"")){var els=document.querySelectorAll("button,a,div,span,p");for(var i=0;i<els.length;i++){var t=(els[i].innerText||"").trim();if(t&&t.length<=10&&k.test(t)){els[i].click();break}}}})()'
    this.tab.controller.runJavaScript(js).catch(() => {
    })
  }

  private colorTimer: number = -1
  private colorGeneration: number = 0

  private cancelColorSample(): void {
    this.colorGeneration++
    if (this.colorTimer !== -1) {
      clearTimeout(this.colorTimer)
      this.colorTimer = -1
    }
  }

  @Monitor('settings.nightMode2', 'tab.readerActive')
  onColorModeChange(): void {
    if (this.settings.isNightActive() || this.tab.readerActive) {
      this.cancelColorSample()
    } else if (this.tab.progress > 70 && !this.tab.readerActive && this.tab.themeColor === '') {
      this.scheduleColorSample()
    }
  }

  // 进度和加载完成共用一次延迟采样。切换文档、进入阅读或关闭后丢弃旧结果。
  private scheduleColorSample(): void {
    const tab = this.tab
    const url = tab.url
    if (this.colorTimer !== -1 || !this.firstPageCommitted || this.homeDocAlive || tab.isHomePage() ||
      tab.isError || tab.readerActive || this.settings.isNightActive() || tab.themeColor !== '' ||
      ThemeColorCache.keyOf(url) === '') {
      return
    }
    const cache = ThemeColorCache.getInstance()
    const cached = cache.get(url)
    if (cached !== '') {
      tab.themeColor = cached
      return
    }
    const generation = this.colorGeneration
    const valid = (): boolean => generation === this.colorGeneration && !tab.isClosed() &&
      tab.url === url && !tab.readerActive && !this.settings.isNightActive() && !tab.isError
    this.colorTimer = setTimeout(async (): Promise<void> => {
      const color = await cache.sample(url, tab.controller, valid)
      if (generation === this.colorGeneration) {
        this.colorTimer = -1
        if (color !== '' && valid()) {
          tab.themeColor = color
        }
      }
    }, 200)
  }

  // 每个文档只安装一次。上下文菜单允许一次复制，询问时使用实际文档域名。
  private clipboardGuardJs(host: string): string {
    const mode = this.settings.siteClipboardMode(host)
    const message = this.getUIContext().getHostContext()?.resourceManager
      .getStringSync($r('app.string.clipboard_copy_from').id) ?? ''
    return `(function(mode,prompt){
      const restricted=mode===2||mode===3;
      function denied(){return new DOMException('NotAllowedError','NotAllowedError')}
      function install(win){
        try{
          const doc=win.document, nav=win.navigator, api=nav.clipboard;
          if(!restricted&&api)return;
          const key='__uia_clipboard_guard';
          if(win[key]){win[key]();return}
          let permit=false,asking=false;
          function allow(){
            if(!restricted)return true;
            if(permit){permit=false;return true}
            if(mode!==3||asking||!prompt)return false;
            asking=true;
            try{return win.confirm(prompt.replace('%DOMAIN%',win.location.hostname||win.location.origin||''))}
            finally{asking=false}
          }
          if(restricted){
            win[key]=function(){
              if(doc[key]===doc.documentElement)return;
              doc[key]=doc.documentElement;
              permit=false;
              doc.addEventListener('copy',e=>{if(!allow()){e.preventDefault();e.stopImmediatePropagation()}},true);
              doc.addEventListener('contextmenu',()=>{permit=true});
              doc.addEventListener('mousedown',()=>{permit=false});
            };
            win[key]();
          }
          const nativeText=api&&api.writeText&&api.writeText.bind(api);
          const nativeWrite=api&&api.write&&api.write.bind(api);
          async function text(value){
            if(nativeText)return nativeText(value);
            if(!restricted&&!doc.hasFocus())throw new Error('Document not focused');
            const el=doc.createElement('textarea');
            el.value=String(value);
            el.style.cssText='position:fixed;left:-9999px;top:-9999px';
            doc.body.appendChild(el);
            try{
              el.focus();el.select();permit=true;
              if(!doc.execCommand('copy'))throw new Error('execCommand copy failed');
            }finally{permit=false;doc.body.removeChild(el)}
          }
          async function plain(item){
            const blob=await item.getType('text/plain');
            if(blob.text)return blob.text();
            return new Promise((resolve,reject)=>{
              const reader=new FileReader();
              reader.onload=()=>resolve(String(reader.result||''));
              reader.onerror=reject;reader.readAsText(blob);
            });
          }
          const wrapper={
            async writeText(value){if(!allow())throw denied();return text(value)},
            async write(items){
              if(!allow())throw denied();
              const parts=[];
              for(const item of Array.isArray(items)?items:[items]){
                if(item&&item.types&&item.getType&&item.types.includes('text/plain')){
                  const part=plain(item);
                  parts.push(restricted?part.catch(()=>''):part);
                }
              }
              const values=await Promise.all(parts);
              const content=(restricted?values.filter(Boolean):values).join('\\n');
              if(content||!restricted)return text(content);
              if(nativeWrite)return nativeWrite(items);
              throw denied();
            }
          };
          if(api)Object.assign(api,wrapper);
          else try{Object.defineProperty(nav,'clipboard',{value:wrapper,configurable:true})}
          catch(e){nav.clipboard=wrapper}
        }catch(e){}
      }
      install(window);
      if(restricted&&!document.__uia_clip_frames){
        document.__uia_clip_frames=true;
        function frame(el){if(el.tagName==='IFRAME'&&el.contentDocument)install(el.contentWindow)}
        document.addEventListener('load',e=>frame(e.target),true);
        for(const el of document.getElementsByTagName('iframe'))frame(el);
      }
    })(${mode},${JSON.stringify(message)});`
  }

  // 隐私设置注入脚本：defineProperty 只读属性，页面脚本无法读取真实值或提前缓存。
  // documentStart（API 15+）在文档根元素创建后、页面任何脚本执行前注入；
  // onPageEnd 兜底再执行一次，覆盖设置变更后已打开页面的补生效场景
  private buildPrivacyScript(url: string): string {
    let js = ''
    const clip = url.startsWith('http') ? this.clipboardGuardJs(hostOf(url)) : ''
    js += clip
    if (this.settings.doNotTrack) {
      js += 'try{Object.defineProperty(navigator,"doNotTrack",{get:function(){return "1";},configurable:true});}catch(e){}'
    }
    if (this.settings.doNotSell) {
      js += 'try{Object.defineProperty(navigator,"globalPrivacyControl",{get:function(){return true;},configurable:true});}catch(e){}'
    }
    if (this.settings.disableWebRtc) {
      js += 'try{window.RTCPeerConnection=undefined;window.webkitRTCPeerConnection=undefined;'
        + 'if(navigator.mediaDevices){navigator.mediaDevices.getUserMedia=function(){return Promise.reject(new Error("disabled"))}}}catch(e){}'
    }
    return js
  }

  private refreshPrivacyScripts(url: string): void {
    // 桥 JS 始终在文档开始注入，隐私脚本按需拼接；
    // 自定义字体同样在文档开始注入，首帧即按所选字体渲染
    const script = this.buildPrivacyScript(url) + DOCUMENT_BRIDGE_JS + this.customFontScript()
    this.privacyScripts = [{ script: script, scriptRules: ['*'] }]
  }

  // 隐私设置注入：JS 层暴露 DNT/GPC 并屏蔽 WebRTC（引擎级开关 ArkWeb 未提供），
  // 请求级的 DNT/Sec-GPC 头需 WebSchemeHandler 全量代理，涉及网络栈接管另行决策
  private injectPrivacy(url: string): void {
    if (url.startsWith('http') === false) {
      return
    }
    let js = this.buildPrivacyScript(url)
    const host = hostOf(url)
    if (host !== '' && host !== 'music.163.com' && host !== 'taobao.com' && this.settings.siteDesktopEnabled(host)) {
      js += DESKTOP_ZOOM_JS
    }
    if (js !== '') {
      this.tab.controller.runJavaScript(js).catch(() => {
      })
    }
  }

  // 请求头代理（实验性，settings.privacyProxy 开关默认关闭）：
  // 拦截 http/https 请求由应用侧转发并附加 DNT/Sec-GPC 头，服务器可感知。
  // 代价：全量流量走应用网络栈，Cookie 与内核不互通（登录态可能受影响）、POST 体不透传、
  // Range/流式场景降级，性能开销大。注册一次、回调内按开关动态放行，无需重建 Web
  private setupSchemeHandler(): void {
    try {
      this.schemeHandler.onRequestStart((request: webview.WebSchemeHandlerRequest,
        resourceHandler: webview.WebResourceHandler): boolean => {
        // 网络栈全量记录：Service Worker 发起的请求不经过 onInterceptRequest，
        // 只在此层可见，先补记再走放行/代理分支（重复请求凭时间戳窗口去重）
        this.recordSchemeRequest(request)
        if (!this.settings.privacyProxy || (!this.settings.doNotTrack && !this.settings.doNotSell)) {
          return false
        }
        this.proxyRequest(request, resourceHandler)
        return true
      })
      this.tab.controller.setWebSchemeHandler('http', this.schemeHandler)
      this.tab.controller.setWebSchemeHandler('https', this.schemeHandler)
    } catch (error) {
      console.error('setup scheme handler failed')
    }
  }

  // 网络栈层补记：仅记 onInterceptRequest 覆盖不到的请求
  // （同 URL 1 秒内已被拦截器记录过的直接跳过，避免双记）
  private recordSchemeRequest(request: webview.WebSchemeHandlerRequest): void {
    const url = request.getRequestUrl()
    if (!url.startsWith('http://') && !url.startsWith('https://')) {
      return
    }
    if (url.endsWith('via_inject_blocker.css')) {
      return
    }
    const last = this.interceptRecordedAt.get(url)
    if (last !== undefined && Date.now() - last < 1000) {
      return
    }
    const headers = request.getHeader()
    let rangeFirst = false
    for (let i = 0; i < headers.length; i++) {
      if (headers[i].headerKey.toLowerCase() === 'range' &&
        headers[i].headerValue.startsWith('bytes=0-')) {
        rangeFirst = true
        break
      }
    }
    this.recordNetworkRequest(url, false, rangeFirst)
  }

  private proxyRequest(request: webview.WebSchemeHandlerRequest,
    resourceHandler: webview.WebResourceHandler): void {
    const httpRequest = http.createHttp()
    const header: Record<string, string> = {}
    if (this.settings.doNotTrack) {
      header['DNT'] = '1'
    }
    if (this.settings.doNotSell) {
      header['Sec-GPC'] = '1'
    }
    const originHeaders = request.getHeader()
    for (let i = 0; i < originHeaders.length; i++) {
      const key = originHeaders[i].headerKey
      if (key !== 'DNT' && key !== 'Sec-GPC') {
        header[key] = originHeaders[i].headerValue
      }
    }
    const options: http.HttpRequestOptions = {
      method: this.toHttpMethod(request.getRequestMethod()),
      header: header,
      expectDataType: http.HttpDataType.ARRAY_BUFFER,
      usingCache: false
    }
    httpRequest.request(request.getRequestUrl(), options).then((resp: http.HttpResponse) => {
      // 请求已在 onRequestStart 入口统一补记（recordSchemeRequest），此处不重复记日志
      this.deliverProxyResponse(resp, resourceHandler)
    }).catch(() => {
      try {
        resourceHandler.didFail(WebNetErrorList.ERR_FAILED)
      } catch (error) {
        console.error('didFail failed')
      }
    }).finally(() => {
      httpRequest.destroy()
    })
  }

  private toHttpMethod(method: string): http.RequestMethod {
    if (method === 'POST') {
      return http.RequestMethod.POST
    }
    if (method === 'PUT') {
      return http.RequestMethod.PUT
    }
    if (method === 'DELETE') {
      return http.RequestMethod.DELETE
    }
    if (method === 'HEAD') {
      return http.RequestMethod.HEAD
    }
    return http.RequestMethod.GET
  }

  private deliverProxyResponse(resp: http.HttpResponse, resourceHandler: webview.WebResourceHandler): void {
    const response = new webview.WebSchemeHandlerResponse()
    response.setStatus(resp.responseCode)
    response.setStatusText('OK')
    response.setNetErrorCode(WebNetErrorList.NET_OK)
    response.setMimeType(this.responseMime(resp.header))
    const headers = resp.header as Record<string, string>
    for (const key of Object.keys(headers)) {
      if (key.toLowerCase() !== 'content-length' && key.toLowerCase() !== 'transfer-encoding'
        && key.toLowerCase() !== 'content-encoding') {
        response.setHeaderByName(key, headers[key], true)
      }
    }
    const body = resp.result instanceof ArrayBuffer ? resp.result : new ArrayBuffer(0)
    try {
      resourceHandler.didReceiveResponse(response)
      resourceHandler.didReceiveResponseBody(body)
      resourceHandler.didFinish()
    } catch (error) {
      console.error('deliver proxy response failed')
    }
  }

  private responseMime(header: Object): string {
    const headers = header as Record<string, string>
    const contentType = headers['content-type'] ?? headers['Content-Type'] ?? ''
    const mime = contentType.split(';')[0].trim()
    return mime !== '' ? mime : 'text/html'
  }

  private registerDocument(id: string, from: string, top: boolean): void {
    if (top) {
      this.tab.pageText.cancel()
      BlobDownloader.getInstance().releaseDocument(this.tab.pageId, '')
      this.documentCommands.clear()
      this.tab.marker.resetForDocument()
    }
    this.documents.register(id, from, top)
  }

  private onViaMessage(msg: string): void {
    try {
      const parsed = JSON.parse(msg) as ScriptRunMsg
      const id = parsed.document ?? ''
      const top = parsed.top !== false
      const blobs = BlobDownloader.getInstance()
      if (typeof parsed.action === 'string') {
        if (typeof id !== 'string' || !/^\d{1,10}(-\d{1,10}){3}$/.test(id) || typeof parsed.from !== 'string') {
          return
        }
        if (parsed.action === 'startDocument') {
          this.registerDocument(id, parsed.from, top)
          return
        }
        if (!this.documents.accepts(id, parsed.from, top)) {
          return
        }
        if (parsed.action === 'frameUnload') {
          if (top) {
            this.tab.pageText.cancel()
          }
          this.documents.unload(id)
          this.documentCommands.clearDocument(id)
          if (top) {
            this.tab.marker.resetForDocument()
          } else {
            this.tab.marker.unload(id)
          }
          if (this.activeVideoDocument === id) {
            this.activeVideoDocument = ''
            this.activeVideoTarget = ''
            this.activeVideoPriority = 0
            this.activeVideoArea = 0
            this.activeVideoPaused = true
          }
          blobs.releaseDocument(this.tab.pageId, top ? '' : id)
          return
        }
        if (parsed.action === 'markerReady') {
          this.tab.marker.bind(id, (op: string, value: Object): string => {
            return this.dispatchMarkerCommand(id, op, value)
          })
          return
        }
        if (parsed.action === 'selectFilter' && typeof parsed.session === 'string' && typeof parsed.filter === 'string') {
          this.tab.marker.updateSelector(id, parsed.session, parsed.filter)
          return
        }
        if (parsed.action === 'pageText' && typeof parsed.request === 'string' &&
          typeof parsed.index === 'number' && parsed.lines !== undefined) {
          this.tab.pageText.receive(parsed.request, parsed.index, parsed.lines)
          return
        }
        if (parsed.action === 'blobUrl' && typeof parsed.url === 'string') {
          blobs.trackUrl(this.tab.pageId, id, top, parsed.url, parsed.remove === true)
          return
        }
        if (parsed.action === 'updateDownloadFilename' && typeof parsed.url === 'string' &&
          typeof parsed.name === 'string') {
          DownloadCoordinator.getInstance().rememberFilename(this.tab.pageId, parsed.url, parsed.name)
          return
        }
        if (parsed.action === 'videoState' && typeof parsed.paused === 'boolean') {
          if (typeof parsed.target === 'string' && parsed.target !== '') {
            const priority = typeof parsed.priority === 'number' ? parsed.priority : 0
            const area = typeof parsed.area === 'number' ? parsed.area : 0
            const currentTarget = this.activeVideoDocument === id && this.activeVideoTarget === parsed.target
            const take = currentTarget || parsed.active === true || this.activeVideoDocument === '' ||
              priority > this.activeVideoPriority ||
              (priority === this.activeVideoPriority && !parsed.paused && this.activeVideoPaused) ||
              (priority === this.activeVideoPriority && parsed.paused === this.activeVideoPaused && area > this.activeVideoArea)
            if (take) {
              this.activeVideoDocument = id
              this.activeVideoTarget = parsed.target
              this.activeVideoPriority = priority
              this.activeVideoArea = area
              this.activeVideoPaused = parsed.paused
              VideoOverlayState.getInstance().syncPlaybackState(parsed.paused,
                typeof parsed.rate === 'number' ? parsed.rate : 1,
                typeof parsed.currentTime === 'number' ? parsed.currentTime : 0)
            }
          }
          return
        }
        if (parsed.action === 'pictureInPicture' && typeof parsed.active === 'boolean') {
          // API 26 的 ArkWeb 直接实现 W3C 画中画，状态由网页事件回传并同步到宿主。
          VideoOverlayState.getInstance().syncPictureInPicture(parsed.active)
          return
        }
        if (parsed.action === 'pictureInPictureError') {
          VideoOverlayState.getInstance().syncPictureInPicture(false)
          return
        }
      }
      if (parsed.action === 'runScript' || parsed.action === 101) {
        const source = this.tab.controller.getLastJavascriptProxyCallingFrameUrl()
        if (!source || source !== parsed.from || ![1, 2, 4].includes(parsed.runAt)) {
          return
        }
        if (parsed.action === 101 || this.documents.beginStage(id, parsed.runAt)) {
          this.runUserScripts(parsed.runAt, source, top, id)
        }
      } else if (parsed.action === 'translate' || parsed.action === 108) {
        openTranslateMenu()
      } else if ((parsed.action === 'requestSuggestions' || parsed.action === 106) && top) {
        this.pushHomeSuggestions(typeof parsed.text === 'string' ? parsed.text : '')
      } else if (parsed.action === 'blobDownload' || parsed.action === 120) {
        blobs.onPageMessage(this.tab.pageId, msg)
      } else if (parsed.action === 'freeSelect' || parsed.action === 121) {
        if (typeof parsed.text === 'string' && parsed.text !== '') {
          FreeSelectState.getInstance().open(parsed.text)
        }
      }
    } catch (error) {
      return
    }
  }

  private callViaBridge(msg: string): string {
    try {
      if (this.settings.crxEnabled && msg.startsWith('crx:')) {
        return this.crxStore.call(msg, this.tab.controller, 'content', this.tab.id, '')
      }
      const parsed = JSON.parse(msg) as ScriptRunMsg
      const action = parsed.action
      const id = parsed.document ?? ''
      const top = parsed.top !== false
      if (typeof action !== 'string' || typeof parsed.from !== 'string' ||
        !/^\d{1,10}(-\d{1,10}){3}$/.test(id)) {
        return 'null'
      }
      if (action === 'startDocument') {
        this.registerDocument(id, parsed.from, top)
        return JSON.stringify(true)
      }
      if (!this.documents.accepts(id, parsed.from, top)) {
        return 'null'
      }
      if (action === 'getScripts' && typeof parsed.stage === 'number' && parsed.url === parsed.from &&
        typeof parsed.main === 'boolean' && parsed.main === top && typeof parsed.blocked === 'boolean') {
        const scripts = this.buildUserScripts(parsed.stage, parsed.from, top)
        return JSON.stringify(parsed.blocked ? [[], scripts] : [scripts, []])
      }
      if (action === 'takeCommand' && typeof parsed.request === 'string' && typeof parsed.origin === 'string') {
        return this.documentCommands.take(parsed.request, id, parsed.origin)
      }
      if (action === 'finishUsers' && typeof parsed.stage === 'number' && parsed.failed !== undefined) {
        const scripts = this.buildUserScripts(parsed.stage, parsed.from, top)
        const retry: string[] = []
        for (let i = 0; i < parsed.failed.length; i++) {
          const index: number = parsed.failed[i]
          if (Number.isInteger(index) && index >= 0 && index < scripts.length) {
            retry.push(scripts[index])
          }
        }
        return JSON.stringify(retry)
      }
      if (action === 'getSettings') {
        return JSON.stringify((this.settings.clipboardState & 3) | (this.settings.disableWebRtc ? 4 : 0))
      }
      return 'null'
    } catch (error) {
      return 'null'
    }
  }

  private dispatchActiveVideoCommand(op: string, value: Object): void {
    const id = this.activeVideoDocument
    const videoTarget = this.activeVideoTarget
    if (id === '' || videoTarget === '') {
      return
    }
    const origin = this.documents.originOf(id)
    if (origin === '') {
      return
    }
    const request = this.documentCommands.issue(id, origin, op, value, id, videoTarget)
    const payload = JSON.stringify({ viaCommand: request, viaTarget: id })
    const js = `(function visit(w){try{if(w.__uiaDocument&&w.__uiaDocument.id===${JSON.stringify(id)}){w.postMessage(${JSON.stringify(payload)},'*');return true}}catch(e){}for(let i=0;i<w.length;i++){try{if(visit(w[i]))return true}catch(e){}}return false})(window)`
    this.tab.controller.runJavaScript(js).catch((): void => {
      this.documentCommands.clearDocument(id)
    })
  }

  private dispatchMarkerCommand(id: string, op: string, value: Object): string {
    const origin = this.documents.originOf(id)
    if (origin === '') {
      return ''
    }
    const request = this.documentCommands.issue(id, origin, op, value, id)
    const payload = JSON.stringify({ viaCommand: request, viaTarget: id })
    // 跨域子帧的文档标识只能由接收端核对。消息按来源投递，命令由目标文档领取一次。
    const js = `(function visit(w){
      w.postMessage(${payload},${JSON.stringify(origin)});
      for(let i=0;i<w.length;i++)visit(w[i]);
    })(window)`
    this.tab.controller.runJavaScript(js).catch((): void => {
      this.documentCommands.cancel(request)
    })
    return request
  }

  // 非空非 file:// 才执行；runAt 1/2 时脚本站 host 注入假 Tampermonkey；
  // 每脚本 wrap = !script.unwrap，code 非空门，
  // 拼接顺序 = [wrap头] + 沙盒(脚本id, secret, grant) + 各 require 内容 + '\n\n' + code + [wrap尾]；
  // @noframes 脚本仅在顶层页面执行（isTop=false 即 iframe 上下文时跳过）
  private runUserScripts(runAt: number, from: string, isTop: boolean, id: string): void {
    if (from === '' || from.startsWith('file://') || skipsUserScripts(hostOf(from))) {
      return
    }
    if (runAt === 1 || runAt === 2) {
      const scriptSiteHost = authorityOf(from).toLowerCase()
      if (scriptSiteHost.indexOf('greasyfork.org') >= 0 || scriptSiteHost.indexOf('userscript.zone') >= 0 ||
        scriptSiteHost.indexOf('openuserjs.org') >= 0 || scriptSiteHost.indexOf('sleazyfork.org') >= 0) {
        this.tab.controller.runJavaScript(inDocument(id, gmFakeTampermonkeyJs(gmSecret()), isTop)).catch(() => {
        })
      }
    }
    const scripts = this.settings.userScripts
    for (let i = 0; i < scripts.length; i++) {
      const script = scripts[i]
      if (!script.enabled || (script.runAt & runAt) === 0) {
        continue
      }
      if (script.noframes && !isTop) {
        continue
      }
      let matched = false
      const includes = parseJsonArray(script.includes)
      for (let j = 0; j < includes.length; j++) {
        if (globMatches(includes[j], from)) {
          matched = true
          break
        }
      }
      if (!matched) {
        continue
      }
      const excludes = parseJsonArray(script.excludes)
      let excluded = false
      for (let j = 0; j < excludes.length; j++) {
        if (globMatches(excludes[j], from)) {
          excluded = true
          break
        }
      }
      if (excluded) {
        continue
      }
      if (script.code === '') {
        continue
      }
      const wrap = !script.unwrap
      let code = wrap ? '(function(){\n' : ''
      code += gmSandboxJs(String(script.id), gmSecret(), script.grantBits)
      const requires = parseJsonArray(script.requires)
      for (let j = 0; j < requires.length; j++) {
        code += GmRequireStore.getInstance().readCached(requires[j])
        code += '\n\n'
      }
      code += script.code
      if (wrap) {
        code += '\n})();'
      }
      this.tab.controller.runJavaScript(inDocument(id, code, isTop)).catch((error: BusinessError) => {
        console.error(`run user script failed: ${error.message}`)
      })
    }
  }

  private buildUserScripts(runAt: number, from: string, isTop: boolean): string[] {
    if (from === '' || from.startsWith('file://') || skipsUserScripts(hostOf(from))) {
      return []
    }
    const output: string[] = []
    if (runAt === 1 || runAt === 2) {
      const host = authorityOf(from).toLowerCase()
      if (host.includes('greasyfork.org') || host.includes('userscript.zone') ||
        host.includes('openuserjs.org') || host.includes('sleazyfork.org')) {
        output.push(gmFakeTampermonkeyJs(gmSecret()))
      }
    }
    for (const script of this.settings.userScripts) {
      if (!script.enabled || (script.runAt & runAt) === 0 || (script.noframes && !isTop) || script.code === '') {
        continue
      }
      const includes = parseJsonArray(script.includes)
      if (!includes.some((pattern: string): boolean => globMatches(pattern, from))) {
        continue
      }
      if (parseJsonArray(script.excludes).some((pattern: string): boolean => globMatches(pattern, from))) {
        continue
      }
      let code = script.unwrap ? '' : '(function(){\n'
      code += gmSandboxJs(String(script.id), gmSecret(), script.grantBits)
      for (const requireUrl of parseJsonArray(script.requires)) {
        code += GmRequireStore.getInstance().readCached(requireUrl) + '\n\n'
      }
      code += script.code
      if (!script.unwrap) {
        code += '\n})();'
      }
      output.push(code)
    }
    return output
  }

  private resourceText(key: string): string {
    try {
      const context = this.getUIContext().getHostContext() as common.UIAbilityContext
      return context.resourceManager.getStringByNameSync(key)
    } catch (error) {
      return key
    }
  }
}
