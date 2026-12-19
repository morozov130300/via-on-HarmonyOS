import { showViaToastOptions } from '../components/ViaToast'
import { TOAST_SHORT } from '../common/ToastDuration'
import { showViaConfirm } from '../components/ViaConfirmDialog'
import { DownloadRec } from '../common/Types'
import { BrowserDb } from '../common/Database'
import { DownloadEngine, mimeOfExt } from '../common/DownloadEngine'
import {
  DownloadNotifier,
  dlStatusText,
  dlTitleOf,
  baseNameOf,
  DL_STATE_PAUSED,
  DL_STATE_WAIT_NET
} from '../common/DownloadNotifier'
import { computeDialogWidthVp } from '../components/UiaDialogCard'
import { UiaDialogButton } from '../components/UiaDialogButton'
import { UiaIcon } from '../components/UiaIcon'
import { AppBar, AppBarSpacer } from '../components/AppBar'
import { TabStore } from '../common/TabStore'
import { UiInsets } from '../common/Immersive'
import { buildNavSlide } from './PageTransitions'
import { SettingsEdgeBackTracker } from '../common/SettingsEdgeBack'
import { VIEW_DRAG_CURVE } from '../common/SwipeBackGesture'
import { filePreview } from '@kit.PreviewKit'
import { common, Want, wantConstant } from '@kit.AbilityKit'
import { BusinessError, pasteboard } from '@kit.BasicServicesKit'
import { fileIo } from '@kit.CoreFileKit'
import { systemShare } from '@kit.ShareKit'
import { uniformTypeDescriptor as utd } from '@kit.ArkData'
import { media } from '@kit.MediaKit'
import { image } from '@kit.ImageKit'
import { decodeImageFile } from '../common/QrImageDecoder'
import { DownloadPaths } from '../common/DownloadPaths'

const SEARCH_DEBOUNCE_MS: number = 100
const QR_MAX_BYTES: number = 204800
const VIDEO_THUMB_LRU: number = 64
// 空态：可见文本为 ¯\_(ツ)_/¯，无障碍描述 空空如也…
const EMPTY_SHRUG: string = '¯\\_(ツ)_/¯'
// 搜索放大镜图标 tint #232323；PNG 不吃 fillColor，用 colorFilter 矩阵置 RGB
const SEARCH_ICON_TINT: number[] = [0, 0, 0, 0, 35 / 255,
  0, 0, 0, 0, 35 / 255, 0, 0, 0, 0, 35 / 255, 0, 0, 0, 1, 0]

// tab 顺序：全部/文档/压缩包/安装包/图片/视频/音频/其它 → 分类 0/6/5/3/7/2/1/8
const TAB_CATS: number[] = [0, 6, 5, 3, 7, 2, 1, 8]
// 扩展名表
const DOC_EXTS: string = ',mht,docx,doc,xml,xul,xls,xlsx,json,jsonld,epub,js,pdf,ppt,pptx,ts,azw,rtf,odp,ods,odt,sh,php,py,'
const ZIP_EXTS: string = ',zip,rar,gz,7z,tar,gtar,bz,bz2,xz,lzma,z,arj,cab,lzh,iso,jar,ace,tgz,'

function stateIsCompleted(state: number): boolean {
  return state >= 100 && state < 200
}

function stateIsActive(state: number): boolean {
  return state > 0 && state < 100 && state !== DL_STATE_PAUSED
}

function progressWidthOf(item: DownloadRec): string {
  if (!stateIsActive(item.state)) {
    return '0%'
  }
  if (item.size <= 0) {
    return '100%'
  }
  const ratio = Math.max(0, Math.min(1, item.received / item.size))
  return `${Math.floor(ratio * 1000) / 10}%`
}

// 按扩展名 + MIME 判定分类（1 音频 2 视频 3 安装包 5 压缩包 6 文档 7 图片 8 其它）
function categoryOf(item: DownloadRec): number {
  const name = baseNameOf(item.path).toLowerCase()
  const dot = name.lastIndexOf('.')
  const ext = dot > 0 ? name.substring(dot + 1) : ''
  const mime = item.mime
  if (ext === '' && mime === '') {
    return 8
  }
  if (mime.startsWith('audio/')) {
    return 1
  }
  if (mime.startsWith('video/')) {
    return 2
  }
  if (mime.startsWith('image/')) {
    return 7
  }
  if (ext === 'apk' || ext === 'xapk') {
    return 3
  }
  if (mime.startsWith('text/')) {
    return 6
  }
  if (ext !== '' && DOC_EXTS.includes(`,${ext},`)) {
    return 6
  }
  if (ext !== '' && ZIP_EXTS.includes(`,${ext},`)) {
    return 5
  }
  return 8
}

// 分类 → 图标（按 MIME 判定；MIME 为空或通用 octet-stream 时用扩展名回推，与 probe 兜底逻辑一致）
function categoryIconOf(item: DownloadRec): Resource {
  let mime = item.mime
  if (mime === '' || mime === 'application/octet-stream') {
    const name = baseNameOf(item.path).toLowerCase()
    const dot = name.lastIndexOf('.')
    const ext = dot > 0 ? name.substring(dot + 1) : ''
    mime = mimeOfExt(ext, mime)
  }
  if (mime.startsWith('audio/')) {
    return $r('app.media.uia_dl_audio')
  }
  if (mime.startsWith('video/')) {
    return $r('app.media.uia_dl_video')
  }
  if (mime.startsWith('image/')) {
    return $r('app.media.uia_dl_image')
  }
  if (mime === 'application/vnd.android.package-archive') {
    return $r('app.media.uia_dl_apk')
  }
  if (mime.startsWith('text/') || mime.includes('document') || mime === 'application/pdf') {
    return $r('app.media.uia_dl_doc')
  }
  if (mime.includes('zip') || mime.includes('compress')) {
    return $r('app.media.uia_dl_archive')
  }
  return $r('app.media.uia_dl_other')
}

function fileNameFromUrl(url: string): string {
  const queryStart = url.indexOf('?')
  const base = queryStart >= 0 ? url.substring(0, queryStart) : url
  const slash = base.lastIndexOf('/')
  let name = slash >= 0 ? base.substring(slash + 1) : ''
  try {
    name = decodeURIComponent(name)
  } catch (error) {
  }
  name = name.replace(/[\\/:*?"<>|]/g, '_')
  if (name.length > 100) {
    name = name.substring(name.length - 100)
  }
  return name
}

// 列表行模型（含日期分组头，按 今天/昨天/日期 分组）
class DlRow {
  isHeader: boolean = false
  header: string = ''
  item: DownloadRec | null = null
  key: string = ''

  constructor(isHeader: boolean, header: string, item: DownloadRec | null, key: string) {
    this.isHeader = isHeader
    this.header = header
    this.item = item
    this.key = key
  }
}

@ComponentV2
export struct DownloadPage {
  private db: BrowserDb = BrowserDb.getInstance()
  private engine: DownloadEngine = DownloadEngine.getInstance()
  private tabStore: TabStore = TabStore.getInstance()
  private navPathStack: NavPathStack = new NavPathStack()
  private insets: UiInsets = UiInsets.getInstance()
  // 本页横向偏移由转场 delegate 驱动（含滑动返回）
  private settingsEdgeBackTracker: SettingsEdgeBackTracker = new SettingsEdgeBackTracker()
  private listScroller: Scroller = new Scroller()
  @Local slideOffset: string = '0'
  @Local items: DownloadRec[] = []
  @Local rows: DlRow[] = []
  @Local tab: number = 0
  // D0：搜索框原文（p4 可见性判据）；m4 用 trim 后文本过滤
  @Local searchInput: string = ''
  private searchText: string = ''
  @Local editMode: boolean = false
  @Local selected: number[] = []
  // 新建下载弹窗
  @Local showNew: boolean = false
  @Local newUrl: string = 'https://'
  @Local newName: string = ''
  // 重命名弹窗
  @Local showRename: boolean = false
  @Local renameText: string = ''
  private renameRec: DownloadRec | null = null
  // 删除确认弹窗
  @Local showDelete: boolean = false
  @Local deleteBatch: boolean = false
  @Local deleteWithFile: boolean = false
  private deleteRec: DownloadRec | null = null
  // 二维码结果弹窗
  @Local showQr: boolean = false
  @Local qrText: string = ''
  private qrRec: DownloadRec | null = null
  // 二维码解码缓存（懒解码，菜单打开时触发）
  private qrCache: Map<number, string> = new Map<number, string>()
  @Local qrGen: number = 0
  // 长按行锚定弹窗（锚定对应行）
  @Local menuRowId: number = -1
  // 缩略图状态（LRU 64：完成态 image/video/apk 异步缩略图）
  @Local imageThumbFail: Record<number, boolean> = {}
  @Local videoThumbReady: Record<number, boolean> = {}
  private videoThumbs: Map<number, image.PixelMap> = new Map<number, image.PixelMap>()
  private videoThumbLoading: Set<number> = new Set<number>()
  private searchTimer: number = -1
  private searchPending: string = ''
  private loadedOnce: boolean = false
  private changeListener: (task: DownloadRec) => void = (task: DownloadRec): void => {
    this.refreshVisibleTask(task)
  }

  aboutToAppear(): void {
    this.reload()
    this.engine.addTaskChangeListener(this.changeListener)
  }

  aboutToDisappear(): void {
    this.clearSearchDebounce()
    this.engine.removeTaskChangeListener(this.changeListener)
  }

  private refreshVisibleTask(task: DownloadRec): void {
    if (!this.loadedOnce) {
      return
    }
    const next = this.items.slice()
    const index = next.findIndex((item: DownloadRec): boolean => item.id === task.id)
    if (index < 0) {
      this.reload()
      return
    }
    next[index] = task
    this.items = next
    this.refreshRows()
  }

  // 搜索 100ms 防抖
  private onSearchInput(text: string): void {
    this.searchInput = text
    this.searchPending = text
    if (this.searchTimer >= 0) {
      clearTimeout(this.searchTimer)
    }
    this.searchTimer = setTimeout(() => {
      this.searchTimer = -1
      this.searchText = this.searchPending.trim()
      this.applyFilter(true)
    }, SEARCH_DEBOUNCE_MS)
  }

  private clearSearchDebounce(): void {
    if (this.searchTimer >= 0) {
      clearTimeout(this.searchTimer)
      this.searchTimer = -1
    }
  }

  private bindAppBar(): void {
    AppBar.show({
      title: $r('app.string.downloads'),
      onBack: () => {
        this.navPathStack.pop()
      }
    }, this)
  }

  // tab + 搜索过滤（contains 区分大小写）
  private visibleItems(): DownloadRec[] {
    const result: DownloadRec[] = []
    for (let i = 0; i < this.items.length; i++) {
      const item = this.items[i]
      if (this.tab !== 0 && categoryOf(item) !== this.tab) {
        continue
      }
      if (this.searchText !== '' && !baseNameOf(item.path).includes(this.searchText)) {
        continue
      }
      result.push(item)
    }
    return result
  }

  // 过滤结果落地——过滤后为空退出选择态；tab/搜索变更时清空选择
  private applyFilter(filterChanged: boolean): void {
    if (filterChanged && this.editMode) {
      this.selected = []
    }
    this.refreshRows()
  }

  // 按 created 分组——今天/昨天/同年「MM月dd日 EEE」/跨年「yyyy年MM月dd日 EEE」
  private headerTextOf(timeMs: number): string {
    const d = new Date(timeMs)
    const now = new Date()
    const todayStart = new Date(now.getFullYear(), now.getMonth(), now.getDate()).getTime()
    const dayStart = new Date(d.getFullYear(), d.getMonth(), d.getDate()).getTime()
    if (dayStart === todayStart) {
      return '今天'
    }
    if (dayStart === todayStart - 86400000) {
      return '昨天'
    }
    const weekday = new Intl.DateTimeFormat('zh-CN', { weekday: 'short' }).format(d)
    if (d.getFullYear() === now.getFullYear()) {
      const month = `${d.getMonth() + 1}`
      const day = `${d.getDate()}`
      return `${month}月${day}日 ${weekday}`
    }
    return `${d.getFullYear()}年${d.getMonth() + 1}月${d.getDate()}日 ${weekday}`
  }

  private refreshRows(): void {
    const visible = this.visibleItems()
    const rows: DlRow[] = []
    let lastDayStart = -1
    for (let i = 0; i < visible.length; i++) {
      const item = visible[i]
      const created = item.created > 0 ? item.created : 0
      const cd = new Date(created)
      const start = new Date(cd.getFullYear(), cd.getMonth(), cd.getDate()).getTime()
      if (start !== lastDayStart) {
        lastDayStart = start
        rows.push(new DlRow(true, this.headerTextOf(created), null, `h_${item.id}`))
      }
      rows.push(new DlRow(false, '', item, `r_${item.id}`))
    }
    this.rows = rows
    this.loadVideoThumbs(visible)
  }

  private reload(): void {
    this.loadedOnce = false
    const context = this.getUIContext().getHostContext()
    if (context === undefined) {
      return
    }
    this.db.init(context).then((): Promise<DownloadRec[]> => {
      return this.db.listDownloads()
    }).then((items: DownloadRec[]) => {
      this.items = items
      this.loadedOnce = true
      this.applyFilter(false)
    }).catch((error: BusinessError) => {
      console.error(`list downloads failed: ${error.message}`)
    })
  }

  // ===== 二维码懒解码（菜单打开时触发，≤204800B 完成 image/*）=====

  private ensureQrDecoded(item: DownloadRec): void {
    if (this.qrCache.has(item.id)) {
      return
    }
    if (!stateIsCompleted(item.state) || !item.mime.startsWith('image/') || item.received > QR_MAX_BYTES) {
      return
    }
    this.qrCache.set(item.id, '')
    decodeImageFile(item.path).then((text: string) => {
      if (text === '') {
        this.qrCache.delete(item.id)
        return
      }
      this.qrCache.set(item.id, text)
      // 解码完成且菜单仍开着 → 原位刷新菜单项
      this.qrGen++
    }).catch(() => {
      this.qrCache.delete(item.id)
    })
  }

  // ===== 条目交互 =====

  // 点击条目（选择模式切换 / 完成后打开）
  private onItemTap(item: DownloadRec): void {
    if (this.editMode) {
      this.toggleSelect(item.id)
      return
    }
    if (stateIsCompleted(item.state)) {
      this.openFile(item)
    }
  }

  // 每次操作读取持久化状态，避免快速启停沿用旧列表项状态。
  private onIconTap(item: DownloadRec): void {
    this.db.getDownloadById(item.id).then((latest: DownloadRec | null) => {
      if (latest === null) {
        return
      }
      const action = stateIsActive(latest.state) ?
        this.engine.pauseById(latest.id) : this.engine.resumeById(latest.id)
      action.then(() => {
        this.reload()
      }).catch(() => {
      })
    }).catch(() => {
    })
  }

  private toggleSelect(id: number): void {
    const next = this.selected.slice()
    const index = next.indexOf(id)
    if (index >= 0) {
      next.splice(index, 1)
    } else {
      next.push(id)
    }
    this.selected = next
  }

  private isSelected(id: number): boolean {
    return this.selected.indexOf(id) >= 0
  }

  // ===== 拖选（编辑态行右缘 48vp 热区 + 行长按启动）=====
  private dragAnchorIndex: number = -1
  private dragTargetSelected: boolean = false
  private dragSnapshot: boolean[] = []

  private rowIndexOf(id: number): number {
    const visible = this.visibleItems()
    for (let i = 0; i < visible.length; i++) {
      if (visible[i].id === id) {
        return i
      }
    }
    return -1
  }

  private snapshotSelection(): boolean[] {
    const visible = this.visibleItems()
    const snapshot: boolean[] = []
    for (let i = 0; i < visible.length; i++) {
      snapshot.push(this.isSelected(visible[i].id))
    }
    return snapshot
  }

  private startDragSelect(item: DownloadRec): void {
    const index = this.rowIndexOf(item.id)
    if (index < 0) {
      return
    }
    this.dragSnapshot = this.snapshotSelection()
    this.dragAnchorIndex = index
    this.toggleSelect(item.id)
    this.dragTargetSelected = this.isSelected(item.id)
  }

  // 区间内统一设为锚点行翻转后的状态，区间外恢复拖选开始时的快照
  private applyDragRange(target: number): void {
    const visible = this.visibleItems()
    if (visible.length === 0) {
      return
    }
    const from = Math.min(Math.max(this.dragAnchorIndex, 0), visible.length - 1)
    const to = Math.min(Math.max(target, 0), visible.length - 1)
    const lo = Math.min(from, to)
    const hi = Math.max(from, to)
    const next: number[] = []
    for (let i = 0; i < visible.length; i++) {
      if (i >= lo && i <= hi) {
        if (this.dragTargetSelected) {
          next.push(visible[i].id)
        }
      } else if (this.dragSnapshot[i] === true) {
        next.push(visible[i].id)
      }
    }
    this.selected = next
  }

  private toggleSelectAll(): void {
    const visible = this.visibleItems()
    if (this.selected.length > 0 && this.selected.length === visible.length) {
      this.selected = []
    } else {
      const ids: number[] = []
      for (let i = 0; i < visible.length; i++) {
        ids.push(visible[i].id)
      }
      this.selected = ids
    }
  }

  // ===== 底部操作栏 =====

  // 新建下载
  private showNewDialog(): void {
    this.newUrl = 'https://'
    this.newName = ''
    this.showNew = true
  }

  private applyNewDownload(): void {
    this.showNew = false
    const url = this.newUrl.trim()
    if (!url.startsWith('http://') && !url.startsWith('https://')) {
      showViaToastOptions(this.getUIContext(), {
        message: $r('app.string.url_invalid_toast')})
      return
    }
    let name = this.newName.trim()
    if (name === '') {
      name = fileNameFromUrl(url)
    }
    if (name === '') {
      name = `download_${Date.now()}`
    }
    // state 90、8 线程入队
    this.engine.createTask(url, name, '', '', 8).then(() => {
      // 当前 tab 非「全部」→ 切回「全部」；滚回顶部
      this.tab = 0
      this.searchText = this.searchInput.trim()
      this.reload()
      this.listScroller.scrollToIndex(0)
    }).catch((error: BusinessError) => {
      console.error(`create download task failed: ${error.message}`)
      showViaToastOptions(this.getUIContext(), {
        message: $r('app.string.download_failed')})
    })
  }

  // ===== 删除 =====

  // 单条删除确认（完成→弹窗可选连文件删；未完成→直接连文件删）
  private confirmDelete(item: DownloadRec): void {
    this.deleteRec = item
    this.deleteBatch = false
    this.deleteWithFile = false
    if (stateIsCompleted(item.state)) {
      this.showDelete = true
    } else {
      showViaConfirm(this.getUIContext(), {
        message: $r('app.string.delete_task_with_file_confirm'),
        primaryButton: {
          value: $r('app.string.cancel'),
          action: () => {
          }
        },
        secondaryButton: {
          value: $r('app.string.confirm'),
          action: () => {
            this.deleteItem(item, true).then(() => {
              this.reload()
            })
          }
        },
        cancel: () => {
        },
        autoCancel: true
      })
    }
  }

  // 批量删除确认
  private confirmBatchDelete(): void {
    if (this.selected.length === 0) {
      return
    }
    this.deleteBatch = true
    this.deleteWithFile = false
    this.showDelete = true
  }

  // 删库 + 按条件删文件
  private async deleteItem(item: DownloadRec, deleteFile: boolean): Promise<void> {
    try {
      if (item.state > 0 && item.state < 100) {
        await this.engine.pauseById(item.id)
      }
      await this.db.deleteDownload(item.id)
      DownloadNotifier.getInstance().cancel(item.id)
      if (deleteFile && item.path !== '') {
        try {
          fileIo.unlinkSync(item.path)
        } catch (error) {
          console.error('delete download file failed')
        }
      }
    } catch (error) {
      const businessError = error as BusinessError
      console.error(`delete download failed: ${businessError.message}`)
    }
  }

  private async applyDeleteConfirm(): Promise<void> {
    this.showDelete = false
    if (this.deleteBatch) {
      const ids: number[] = Array.from(this.selected)
      for (let i = 0; i < ids.length; i++) {
        const rec = this.findItem(ids[i])
        if (rec !== null) {
          const deleteFile = !stateIsCompleted(rec.state) || this.deleteWithFile
          await this.deleteItem(rec, deleteFile)
        }
      }
      // 批量删除后退出选择态
      this.selected = []
      this.editMode = false
    } else {
      const rec = this.deleteRec
      if (rec !== null) {
        const deleteFile = !stateIsCompleted(rec.state) || this.deleteWithFile
        await this.deleteItem(rec, deleteFile)
      }
    }
    this.reload()
  }

  private findItem(id: number): DownloadRec | null {
    for (let i = 0; i < this.items.length; i++) {
      if (this.items[i].id === id) {
        return this.items[i]
      }
    }
    return null
  }

  // ===== 重新下载 =====

  // a.java:918（qn0.g）：正文「这将删除已有文件并重新下载 %1$s。」(nd)、单按钮「重新下载」(as)
  private confirmRedownload(item: DownloadRec): void {
    showViaConfirm(this.getUIContext(), {
      message: $r('app.string.redownload_confirm_msg', baseNameOf(item.path)),
      confirm: {
        value: $r('app.string.retry_download'),
        action: () => {
          // 先删除已下载文件，再重新入队
          if (item.path !== '') {
            try {
              fileIo.unlinkSync(item.path)
            } catch (error) {
              console.error('delete old download file failed')
            }
          }
          this.engine.restartById(item.id).then(() => {
            this.reload()
          }).catch(() => {
          })
        }
      },
      autoCancel: true
    })
  }

  // ===== 工具操作 =====

  private copyText(text: string, toast: ResourceStr, closeMenu: boolean = false): void {
    const data = pasteboard.createData(pasteboard.MIMETYPE_TEXT_PLAIN, text)
    pasteboard.getSystemPasteboard().setData(data).then(() => {
      showViaToastOptions(this.getUIContext(), { message: toast})
      if (closeMenu) {
        this.menuRowId = -1
      }
    }).catch(() => {
      console.error('copy text failed')
    })
  }

  // 打开文件（完成态；不存在→toast 文件不存在；PreviewKit 等效打开）
  private openFile(item: DownloadRec): void {
    if (!stateIsCompleted(item.state)) {
      return
    }
    if (item.path === '' || !fileIo.accessSync(item.path)) {
      showViaToastOptions(this.getUIContext(), {
        message: $r('app.string.file_not_exist')})
      return
    }
    const context = this.getUIContext().getHostContext() as common.UIAbilityContext
    const uri = DownloadPaths.fileUri(item.path)
    filePreview.canPreview(context, uri).then((canPreview: boolean) => {
      if (!canPreview) {
        this.openWithSystem(context, uri, item)
        return
      }
      this.openPreview(context, uri, item)
    }).catch((error: BusinessError) => {
      console.error(`check preview capability failed: ${error.code}`)
      this.openWithSystem(context, uri, item)
    })
  }

  private openWithSystem(context: common.UIAbilityContext, uri: string, item: DownloadRec): void {
    const params: Record<string, Object> = {
      'ohos.ability.params.showDefaultPicker': true
    }
    const want: Want = {
      action: 'ohos.want.action.viewData',
      uri: uri,
      type: item.mime !== '' && item.mime !== 'application/octet-stream' ? item.mime : undefined,
      flags: wantConstant.Flags.FLAG_AUTH_READ_URI_PERMISSION,
      parameters: params
    }
    context.startAbility(want).catch((error: BusinessError) => {
      console.error(`start file handler failed: ${error.code} ${error.message}`)
      showViaToastOptions(this.getUIContext(), {
        message: $r('app.string.no_app_to_open')})
    })
  }

  private openPreview(context: common.UIAbilityContext, uri: string, item: DownloadRec): void {
    const info: filePreview.PreviewInfo = {
      title: baseNameOf(item.path),
      uri: uri,
      mimeType: item.mime
    }
    filePreview.openPreview(context, info).catch((error: BusinessError) => {
      console.error(`open preview failed: ${error.code} ${error.message}`)
      showViaToastOptions(this.getUIContext(), {
        message: $r('app.string.no_app_to_open')})
    })
  }

  // 分享（完成态→文件；未完成→URL 文本）
  private shareItem(item: DownloadRec): void {
    if (stateIsCompleted(item.state) && (item.path === '' || !fileIo.accessSync(item.path))) {
      return
    }
    if (stateIsCompleted(item.state)) {
      const shareData: systemShare.SharedData = new systemShare.SharedData({
        utd: utd.UniformDataType.FILE,
        uri: DownloadPaths.fileUri(item.path),
        title: baseNameOf(item.path)
      })
      const controller: systemShare.ShareController = new systemShare.ShareController(shareData)
      const context = this.getUIContext().getHostContext() as common.UIAbilityContext
      controller.show(context, {
        selectionMode: systemShare.SelectionMode.SINGLE,
        previewMode: systemShare.SharePreviewMode.DETAIL
      }).catch(() => {
        console.error('share download file failed')
      })
      return
    }
    if (item.url === '') {
      return
    }
    this.shareUrl(item.url)
  }

  private shareUrl(url: string): void {
    const shareData: systemShare.SharedData = new systemShare.SharedData({
      utd: utd.UniformDataType.HYPERLINK,
      content: url,
      title: url,
      description: url
    })
    const controller: systemShare.ShareController = new systemShare.ShareController(shareData)
    const context = this.getUIContext().getHostContext() as common.UIAbilityContext
    controller.show(context, {
      selectionMode: systemShare.SelectionMode.SINGLE,
      previewMode: systemShare.SharePreviewMode.DETAIL
    }).catch(() => {
      console.error('share failed')
    })
  }

  // 重命名（改名 + 扩展名变化时更新 MIME）
  private applyRename(): void {
    this.showRename = false
    const rec = this.renameRec
    if (rec === null) {
      return
    }
    const newName = this.renameText.trim()
    const oldName = baseNameOf(rec.path)
    // 忽略大小写相同则跳过
    if (newName === '' || newName.toLowerCase() === oldName.toLowerCase()) {
      return
    }
    const dir = rec.path.substring(0, rec.path.length - oldName.length)
    const newPath = `${dir}${newName}`
    try {
      fileIo.renameSync(rec.path, newPath)
    } catch (error) {
      console.error('rename download file failed')
      return
    }
    const oldDot = oldName.lastIndexOf('.')
    const newDot = newName.lastIndexOf('.')
    const oldExt = oldDot > 0 ? oldName.substring(oldDot + 1).toLowerCase() : ''
    const newExt = newDot > 0 ? newName.substring(newDot + 1).toLowerCase() : ''
    if (oldExt !== newExt) {
      rec.mime = newExt === 'pdf' ? 'application/pdf' : 'application/octet-stream'
    }
    rec.path = newPath
    this.db.updateEngineTask(rec).then(() => {
      this.reload()
    }).catch((error: BusinessError) => {
      console.error(`rename download failed: ${error.message}`)
    })
  }

  // 二维码结果（URL→打开，否则→复制文本；正按钮为 确定）
  private applyQrAction(): void {
    const text = this.qrText
    this.showQr = false
    if (text.startsWith('http://') || text.startsWith('https://')) {
      // 在自家浏览器打开
      this.tabStore.navigate(text)
      this.navPathStack.pop()
    } else {
      this.copyText(text, $r('app.string.copied'))
    }
  }

  // ===== 视频首帧缩略图（AVImageGenerator + LRU 64）=====

  private loadVideoThumbs(visible: DownloadRec[]): void {
    for (let i = 0; i < visible.length; i++) {
      const item = visible[i]
      if (!stateIsCompleted(item.state) || categoryOf(item) !== 2) {
        continue
      }
      if (this.videoThumbs.has(item.id) || this.videoThumbLoading.has(item.id)) {
        continue
      }
      this.videoThumbLoading.add(item.id)
      this.loadVideoThumb(item)
    }
  }

  private async loadVideoThumb(item: DownloadRec): Promise<void> {
    let fd = -1
    let generator: media.AVImageGenerator | null = null
    try {
      const stat = fileIo.statSync(item.path)
      fd = fileIo.openSync(item.path, fileIo.OpenMode.READ_ONLY).fd
      generator = await media.createAVImageGenerator()
      generator.fdSrc = { fd: fd, offset: 0, length: stat.size }
      const pixelMap = await generator.fetchFrameByTime(0,
        media.AVImageQueryOptions.AV_IMAGE_QUERY_CLOSEST_SYNC, { width: 96, height: 96 })
      this.videoThumbs.set(item.id, pixelMap)
      if (this.videoThumbs.size > VIDEO_THUMB_LRU) {
        const eldest = this.videoThumbs.keys().next()
        if (eldest.done !== true) {
          const old = this.videoThumbs.get(eldest.value)
          if (old !== undefined) {
            old.release()
          }
          this.videoThumbs.delete(eldest.value)
        }
      }
      this.videoThumbReady[item.id] = true
    } catch (error) {
      console.error(`load video thumb failed: ${JSON.stringify(error)}`)
    } finally {
      if (generator !== null) {
        generator.release().catch(() => {
        })
      }
      if (fd >= 0) {
        try {
          fileIo.closeSync(fd)
        } catch (error) {
          console.error('close video fd failed')
        }
      }
      this.videoThumbLoading.delete(item.id)
    }
  }

  // ===== 弹窗 =====

  @Builder
  NewDialog() {
    Column({ space: 14 }) {
      Text($r('app.string.new_download'))
        .fontSize(16)
        .fontWeight(FontWeight.Bold)
        .fontColor($r('app.color.fg'))
        .maxLines(1)
        .textOverflow({ overflow: TextOverflow.Ellipsis })
        .width('100%')
        .padding({ left: 16, right: 16, top: 8, bottom: 8 })
        .margin({ bottom: 6 })
      TextInput({ text: this.newUrl, placeholder: $r('app.string.download_url_hint') })
        .fontSize(14)
        .height(44)
        .onChange((text: string) => {
          this.newUrl = text
        })
      TextInput({ text: this.newName, placeholder: $r('app.string.download_file_name_hint') })
        .fontSize(14)
        .height(44)
        .onChange((text: string) => {
          this.newName = text
        })
      Row() {
        Blank().layoutWeight(1)
        UiaDialogButton({ label: $r('app.string.cancel'), onAction: () => {
          this.showNew = false
        } })
        UiaDialogButton({ label: $r('app.string.new_download_download'), onAction: () => {
          this.applyNewDownload()
        } })
      }
      .width('100%')
    }
      .width(computeDialogWidthVp())
      .padding({ top: 12, bottom: 12 })
      .backgroundColor($r('app.color.dialog_bg'))
      .borderRadius(18)
      .border({ width: 1, color: $r('app.color.dialog_border') })
      // 卡片吞掉点击：防止点标题/正文文字等无手势区域透传到遮罩误关弹窗
      .onClick(() => {
    })
  }

  @Builder
  RenameDialog() {
    Column({ space: 14 }) {
      Text($r('app.string.rename_download'))
        .fontSize(16)
        .fontWeight(FontWeight.Bold)
        .fontColor($r('app.color.fg'))
        .maxLines(1)
        .textOverflow({ overflow: TextOverflow.Ellipsis })
        .width('100%')
        .padding({ left: 16, right: 16, top: 8, bottom: 8 })
        .margin({ bottom: 6 })
      TextInput({ text: this.renameText })
        .fontSize(14)
        .height(44)
        .onChange((text: string) => {
          this.renameText = text
        })
      Row() {
        Blank().layoutWeight(1)
        UiaDialogButton({ label: $r('app.string.cancel'), onAction: () => {
          this.showRename = false
        } })
        UiaDialogButton({ label: $r('app.string.confirm'), onAction: () => {
          this.applyRename()
        } })
      }
      .width('100%')
    }
    .width(computeDialogWidthVp())
    .padding({ top: 12, bottom: 12 })
    .backgroundColor($r('app.color.dialog_bg'))
    .borderRadius(18)
    .border({ width: 1, color: $r('app.color.dialog_border') })
    // 卡片吞掉点击：防止点标题/正文文字等无手势区域透传到遮罩误关弹窗
    .onClick(() => {
    })
  }

  @Builder
  DeleteDialog() {
    Column({ space: 14 }) {
      Text($r('app.string.delete'))
        .fontSize(16)
        .fontWeight(FontWeight.Bold)
        .fontColor($r('app.color.fg'))
        .maxLines(1)
        .textOverflow({ overflow: TextOverflow.Ellipsis })
        .width('100%')
        .padding({ left: 16, right: 16, top: 8, bottom: 8 })
        .margin({ bottom: 6 })
      Row() {
        Text(this.deleteBatch ?
          $r('app.string.delete_tasks_confirm', this.selected.length) :
          $r('app.string.delete_task_confirm'))
          .fontSize(14)
          .fontColor($r('app.color.fg'))
          .width('100%')
          .padding({ left: 16, right: 16, top: 8, bottom: 8 })
      }
      .width('100%')
      Row({ space: 12 }) {
        Checkbox()
          .select(this.deleteWithFile)
          .onChange((value: boolean) => {
            this.deleteWithFile = value
          })
        Text($r('app.string.delete_with_file_option'))
          .fontSize(14)
          .fontColor($r('app.color.fg'))
          .layoutWeight(1)
      }
      .width('100%')
      .height(48)
      .padding({ left: 16, right: 16 })
      .alignItems(VerticalAlign.Center)
      .onClick(() => {
        this.deleteWithFile = !this.deleteWithFile
      })
      Row() {
        Blank().layoutWeight(1)
        UiaDialogButton({ label: $r('app.string.cancel'), onAction: () => {
          this.showDelete = false
        } })
        UiaDialogButton({ label: $r('app.string.confirm'), onAction: () => {
          this.applyDeleteConfirm()
        } })
      }
      .width('100%')
    }
    .width(computeDialogWidthVp())
    .padding({ top: 12, bottom: 12 })
    .backgroundColor($r('app.color.dialog_bg'))
    .borderRadius(18)
    .border({ width: 1, color: $r('app.color.dialog_border') })
    // 卡片吞掉点击：防止点标题/正文文字等无手势区域透传到遮罩误关弹窗
    .onClick(() => {
    })
  }

  // 标题=文件名、消息=二维码文本、[打开|复制文本] + [确定]
  @Builder
  QrDialog() {
    Column({ space: 14 }) {
      Text(this.qrRec !== null ? dlTitleOf(this.qrRec) : '')
        .fontSize(16)
        .fontWeight(FontWeight.Bold)
        .fontColor($r('app.color.fg'))
        .maxLines(1)
        .textOverflow({ overflow: TextOverflow.Ellipsis })
        .width('100%')
        .padding({ left: 16, right: 16, top: 8, bottom: 8 })
        .margin({ bottom: 6 })
      Text(this.qrText)
        .fontSize(14)
        .fontColor($r('app.color.fg'))
        .width('100%')
        .maxLines(6)
        .textOverflow({ overflow: TextOverflow.Ellipsis })
      Row() {
        Blank().layoutWeight(1)
        UiaDialogButton({
          label: this.qrText.startsWith('http://') || this.qrText.startsWith('https://') ?
            $r('app.string.open_action') : $r('app.string.copy_text'),
          onAction: () => {
            this.applyQrAction()
          }
        })
        UiaDialogButton({ label: $r('app.string.confirm'), onAction: () => {
          this.showQr = false
        } })
      }
      .width('100%')
    }
    .width(computeDialogWidthVp())
    .padding({ top: 12, bottom: 12 })
    .backgroundColor($r('app.color.dialog_bg'))
    .borderRadius(18)
    .border({ width: 1, color: $r('app.color.dialog_border') })
    // 卡片吞掉点击：防止点标题/正文文字等无手势区域透传到遮罩误关弹窗
    .onClick(() => {
    })
  }

  // ===== 长按锚定菜单（锚定对应行）=====

  private menuItemsOf(item: DownloadRec): MenuItemInfo[] {
    // 解码完成且菜单仍开着时原位刷新菜单项
    const qr = this.qrCache.get(item.id)
    const menus: MenuItemInfo[] = []
    if (stateIsCompleted(item.state)) {
      menus.push(new MenuItemInfo(6, $r('app.string.open_with'), (): void => {
        this.openFile(item)
      }))
      menus.push(new MenuItemInfo(1, $r('app.string.rename_download'), (): void => {
        this.renameRec = item
        this.renameText = baseNameOf(item.path)
        this.showRename = true
      }))
    }
    if (item.state === DL_STATE_PAUSED || item.state === DL_STATE_WAIT_NET) {
      menus.push(new MenuItemInfo(8, $r('app.string.resume_download'), (): void => {
        this.engine.resumeById(item.id).catch(() => {
        })
      }))
    } else if (!stateIsActive(item.state) && item.url !== '' && !stateIsCompleted(item.state)) {
      menus.push(new MenuItemInfo(2, $r('app.string.retry_download'), (): void => {
        this.confirmRedownload(item)
      }))
    }
    if (item.url !== '') {
      menus.push(new MenuItemInfo(4, $r('app.string.copy_download_link'), (): void => {
        this.copyText(item.url, $r('app.string.copied_link'), true)
      }))
    }
    if (qr !== undefined && qr !== '') {
      menus.push(new MenuItemInfo(7, $r('app.string.scan_qr_code'), (): void => {
        this.qrRec = item
        this.qrText = qr
        this.showQr = true
      }))
    }
    menus.push(new MenuItemInfo(5, $r('app.string.share'), (): void => {
      this.shareItem(item)
    }))
    menus.push(new MenuItemInfo(3, $r('app.string.delete'), (): void => {
      this.confirmDelete(item)
    }))
    return menus
  }

  @Builder
  RowMenu(item: DownloadRec) {
    Column() {
      ForEach(this.menuItemsOf(item), (menu: MenuItemInfo) => {
        Text(menu.label)
          .fontSize(14)
          .fontColor($r('app.color.fg'))
          .width('100%')
          .padding({ left: 16, right: 16, top: 12, bottom: 12 })
          .maxLines(1)
          .textOverflow({ overflow: TextOverflow.Ellipsis })
          .textAlign(TextAlign.Start)
          .onClick(() => {
            this.menuRowId = -1
            menu.action()
          })
      }, (menu: MenuItemInfo) => `${menu.id}_${this.qrGen}`)
    }
    // 弹窗宽 min(240vp, 屏宽 4/7)
    .width(240)
    .padding({ top: 8, bottom: 8 })
    .backgroundColor($r('app.color.menu_bg'))
    .borderRadius(18)
    .border({ width: 1, color: $r('app.color.dialog_border') })
  }

  // ===== Tab（11sp 胶囊，选中 accent 描边）=====

  @Builder
  TabLabel(cat: number, label: ResourceStr) {
    Text(label)
      .fontSize(11)
      .fontColor(this.tab === cat ? $r('app.color.accent') : $r('app.color.fg'))
      .minFontSize(11)
      .maxFontSize(11)
      .height(28)
      .constraintSize({ minWidth: 48 })
      .padding({ left: 8, right: 8 })
      .margin(4)
      .borderRadius(14)
      .border({ width: 1, color: this.tab === cat ? $r('app.color.accent') : Color.Transparent })
      .maxLines(1)
      .textAlign(TextAlign.Center)
      .onClick(() => {
        if (this.tab !== cat) {
          this.tab = cat
          this.applyFilter(true)
        }
      })
  }

  // ===== 行 =====

  @Builder
  ItemRow(item: DownloadRec) {
    Row() {
      // 24vp 图标，marginStart 4 / marginEnd 8
      if (stateIsCompleted(item.state) && categoryOf(item) === 7 && this.imageThumbFail[item.id] !== true) {
        // 完成态 image 异步缩略图（24vp 圆角 2vp）
        Image(item.path)
          .width(24)
          .height(24)
          .objectFit(ImageFit.Cover)
          .borderRadius(2)
          .margin({ left: 4, right: 8 })
          .onError(() => {
            this.imageThumbFail[item.id] = true
          })
      } else if (stateIsCompleted(item.state) && categoryOf(item) === 2 && this.videoThumbReady[item.id] === true) {
        Image(this.videoThumbs.get(item.id))
          .width(24)
          .height(24)
          .objectFit(ImageFit.Cover)
          .borderRadius(2)
          .margin({ left: 4, right: 8 })
      } else {
        UiaIcon({ icon: categoryIconOf(item), iconSize: 24, iconColor: $r('app.color.icon') })
          .margin({ left: 4, right: 8 })
      }
      // 标题 14sp(中省略)/进度 2vp(渐变)/状态 11sp(尾省略, 3 行)
      Column() {
        Text(dlTitleOf(item))
          .fontSize(14)
          .fontColor($r('app.color.fg'))
          .maxLines(1)
          // 中部省略；ArkUI 无居中省略，用尾部省略等效（平台差异）
          .textOverflow({ overflow: TextOverflow.Ellipsis })
          .margin({ top: 4, bottom: 2 })
          .width('100%')
        if (stateIsActive(item.state)) {
          // 仅活跃态显示，千分进度；渐变 [#5B73B5 → #6F8DE1]，底色 #30808080
          Stack({ alignContent: Alignment.Start }) {
            Row()
              .width('100%')
              .height(2)
              .borderRadius(2)
              .backgroundColor($r('app.color.divider'))
            Row()
              .width(progressWidthOf(item))
              .height(2)
              .borderRadius(2)
              .linearGradient({
                angle: 90,
                colors: [[$r('app.color.accent_deep'), 0], [$r('app.color.accent'), 1]]
              })
          }
          .width('100%')
        }
        Text(dlStatusText(item))
          .fontSize(11)
          .fontColor($r('app.color.fg_secondary'))
          .maxLines(3)
          .textOverflow({ overflow: TextOverflow.Ellipsis })
          .margin({ top: 2, bottom: 4 })
          .width('100%')
      }
      .layoutWeight(1)
      .alignItems(HorizontalAlign.Start)
      .justifyContent(FlexAlign.Start)
      .padding({ left: 4, right: 4 })
      if (this.editMode) {
        // 16vp 复选框靠最右（marginStart 16 / marginEnd 4），不可点，行点击切换；
        // 右缘 48vp 同时是拖选热区
        Column() {
          Row()
            .width(16)
            .height(16)
            .borderRadius(8)
            .border({
              width: 1.5,
              color: this.isSelected(item.id) ? $r('app.color.accent') : $r('app.color.fg_secondary')
            })
            .backgroundColor(this.isSelected(item.id) ? $r('app.color.accent') : Color.Transparent)
            .margin({ left: 16, right: 4 })
        }
        .width(48)
        .justifyContent(FlexAlign.Center)
        .gesture(PanGesture({ fingers: 1, direction: PanDirection.Vertical, distance: 8 })
          .onActionStart(() => {
            this.startDragSelect(item)
          })
          .onActionUpdate((event: GestureEvent) => {
            if (this.dragAnchorIndex < 0) {
              return
            }
            const steps = Math.round(this.getUIContext().px2vp(event.offsetY) / 62)
            this.applyDragRange(this.dragAnchorIndex + steps)
          })
          .onActionEnd(() => {
            this.dragAnchorIndex = -1
            this.dragSnapshot = []
          }))
      } else if (!stateIsCompleted(item.state)) {
        // 48vp 热盒（图标 24vp，padding 12vp，margin 4vp），500ms 节流
        Stack() {
          UiaIcon({
            icon: stateIsActive(item.state) ? $r('app.media.uia_dl_pause') : $r('app.media.uia_dl_resume'),
            iconSize: 24,
            iconColor: $r('app.color.icon')
          })
          .accessibilityText(stateIsActive(item.state)
            ? $r('app.string.orig_gp') : $r('app.string.orig_gq'))
        }
        .width(48)
        .height(48)
        .margin({ left: 4, right: 4 })
        .onClick(() => {
          this.onIconTap(item)
        })
      }
    }
    .width('100%')
    .padding({ left: 12, right: 12, top: 8, bottom: 8 })
    .alignItems(VerticalAlign.Center)
    .bindPopup(this.menuRowId === item.id, {
      builder: (): void => {
        this.RowMenu(item)
      },
      placement: Placement.Top,
      popupColor: Color.Transparent,
      enableArrow: false,
      autoCancel: true,
      onStateChange: (e: PopupStateChangeParam) => {
        if (!e.isVisible) {
          this.menuRowId = -1
        }
      }
    })
    .priorityGesture(GestureGroup(GestureMode.Exclusive,
      LongPressGesture({ repeat: false, duration: 500 })
        .onAction(() => {
          if (this.editMode) {
            this.startDragSelect(item)
            return
          }
          this.ensureQrDecoded(item)
          this.menuRowId = item.id
        }),
      TapGesture()
        .onAction(() => {
          this.onItemTap(item)
        }),
      PanGesture({ fingers: 1, direction: PanDirection.Vertical, distance: 8 })
        .onActionUpdate((event: GestureEvent) => {
          if (!this.editMode || this.dragAnchorIndex < 0) {
            return
          }
          const steps = Math.round(this.getUIContext().px2vp(event.offsetY) / 62)
          this.applyDragRange(this.dragAnchorIndex + steps)
        })
        .onActionEnd(() => {
          this.dragAnchorIndex = -1
          this.dragSnapshot = []
        })))
  }

  // ===== 底栏（48vp 按钮；新建/编辑/全选/完成 fg，删除选中红）=====

  @Builder
  BarButton(label: ResourceStr, color: ResourceColor, action: () => void) {
    Text(label)
      .fontSize(14)
      .fontColor(color)
      .padding({ left: 16, right: 16 })
      .height(48)
      .maxLines(1)
      .textAlign(TextAlign.Center)
      .onClick(() => {
        action()
      })
  }

  @Builder
  BottomBar() {
    Row() {
      if (!this.editMode) {
        // 普通模式 [新建] … [编辑]
        this.BarButton($r('app.string.new_download'), $r('app.color.fg'), (): void => {
          this.showNewDialog()
        })
        Blank()
        this.BarButton($r('app.string.edit'), $r('app.color.fg'), (): void => {
          this.editMode = true
          this.selected = []
        })
      } else {
        // 编辑模式 [全选|取消全选] [删除|删除(N)] … [完成]
        this.BarButton(this.selected.length > 0 && this.selected.length === this.visibleItems().length ?
          $r('app.string.cancel_select_all') : $r('app.string.select_all'),
          $r('app.color.fg'), (): void => {
            this.toggleSelectAll()
          })
        Text(this.selected.length === 0 ? $r('app.string.delete') :
          $r('app.string.delete_count', this.selected.length))
          .fontSize(14)
          .fontColor(this.selected.length > 0 ? $r('app.color.danger') : $r('app.color.fg_secondary'))
          .padding({ left: 16, right: 16 })
          .height(48)
          .maxLines(1)
          .textAlign(TextAlign.Center)
          .onClick(() => {
            this.confirmBatchDelete()
          })
        Blank()
        this.BarButton($r('app.string.done'), $r('app.color.fg'), (): void => {
          this.editMode = false
          this.selected = []
        })
      }
    }
    .width('100%')
    .alignItems(VerticalAlign.Center)
    // 底部组件避让导航条：组件 padding 推入安全区
    .padding({ bottom: this.insets.bottom })
  }

  build() {
    NavDestination() {
      Stack() {
        Column() {
          AppBarSpacer()
          // 搜索框 + tab 行可见性 = 搜索框有文字 || 未过滤总数 > 0
          if (this.searchInput.length > 0 || this.items.length > 0) {
            // 搜索框：margin 14/10/14/4，圆角 18 背景 #40808080，
            // 内 padding 16/10，14sp fg，hint 搜索 #61000000，
            // 前置放大镜 22vp tint #232323，icon-文字间距 12，ime DONE
            Row({ space: 12 }) {
              Image($r('app.media.uia_dl_search'))
                .width(22)
                .height(22)
                .colorFilter(SEARCH_ICON_TINT)
                .objectFit(ImageFit.Contain)
              TextInput({ placeholder: $r('app.string.search') })
                .fontSize(14)
                .height(18)
                .padding(0)
                .layoutWeight(1)
                .fontColor($r('app.color.fg'))
                .placeholderFont({ size: 14 })
                .placeholderColor('#61000000')
                .caretColor($r('app.color.accent'))
                .enterKeyType(EnterKeyType.Done)
                .backgroundColor(Color.Transparent)
                .onChange((text: string) => {
                  this.onSearchInput(text)
                })
            }
            .width('100%')
            .height(38)
            .alignItems(VerticalAlign.Center)
            .padding({ left: 16, right: 16 })
            .backgroundColor($r('app.color.hc_40808080'))
            .borderRadius(18)
            .margin({ left: 14, right: 14, top: 10, bottom: 4 })
            // tab 行（36vp 横向滚动）
            Scroll() {
              Row() {
                this.TabLabel(TAB_CATS[0], $r('app.string.dl_tab_all'))
                this.TabLabel(TAB_CATS[1], $r('app.string.dl_tab_docs'))
                this.TabLabel(TAB_CATS[2], $r('app.string.dl_tab_archives'))
                this.TabLabel(TAB_CATS[3], $r('app.string.dl_tab_apk'))
                this.TabLabel(TAB_CATS[4], $r('app.string.dl_tab_images'))
                this.TabLabel(TAB_CATS[5], $r('app.string.dl_tab_video'))
                this.TabLabel(TAB_CATS[6], $r('app.string.dl_tab_audio'))
                this.TabLabel(TAB_CATS[7], $r('app.string.dl_tab_others'))
              }
            }
            .scrollable(ScrollDirection.Horizontal)
            .scrollBar(BarState.Off)
            .width('100%')
          }
          if (this.items.length === 0) {
            // 空态 ¯\_(ツ)_/¯，22sp 次要色居中，无障碍 空空如也…
            Column() {
              Text(EMPTY_SHRUG)
                .accessibilityText($r('app.string.empty_downloads'))
                .fontSize(22)
                .fontColor($r('app.color.fg_secondary'))
            }
            .width('100%')
            .layoutWeight(1)
            .justifyContent(FlexAlign.Center)
          } else if (this.visibleItems().length > 0) {
            List({ space: 0, scroller: this.listScroller }) {
              ForEach(this.rows, (row: DlRow) => {
                if (row.isHeader) {
                  // 分组头：今天/昨天/日期
                  ListItem() {
                    Text(row.header)
                      .fontSize(12)
                      .fontColor($r('app.color.fg_secondary'))
                      .width('100%')
                      .height(32)
                      .padding({ left: 16, right: 16 })
                      .textAlign(TextAlign.Start)
                  }
                } else if (row.item !== null) {
                  ListItem() {
                    this.ItemRow(row.item)
                  }
                }
              }, (row: DlRow) => row.isHeader ? row.key :
                `${row.key}_${row.item === null ? 0 : row.item.state}_${row.item === null ? 0 : row.item.received}_${row.item === null ? 0 : row.item.speed}_${row.item === null ? 0 : row.item.updatedAt}`)
            }
            .width('100%')
            .layoutWeight(1)
            .scrollBar(BarState.Off)
            .edgeEffect(EdgeEffect.Spring)
          }
          this.BottomBar()
        }
        .width('100%')
        .height('100%')
        // 弹窗层
        if (this.showNew || this.showRename || this.showDelete || this.showQr) {
          Column() {
            if (this.showNew) {
              this.NewDialog()
            }
            if (this.showRename) {
              this.RenameDialog()
            }
            if (this.showDelete) {
              this.DeleteDialog()
            }
            if (this.showQr) {
              this.QrDialog()
            }
          }
          .width('100%')
          .height('100%')
          .justifyContent(FlexAlign.Center)
          .backgroundColor('rgba(0,0,0,0.4)')
          .onClick(() => {
            this.showNew = false
            this.showRename = false
            this.showDelete = false
            this.showQr = false
          })
        }
      }
      .width('100%')
      .height('100%')
    }
    .gesture(PanGesture({ fingers: 1, direction: PanDirection.Horizontal, distance: 44 })
      .onActionStart((event: GestureEvent): void => {
        this.settingsEdgeBackTracker.onPanStart(event)
      })
      .onActionUpdate((event: GestureEvent): void => {
        const progress: number = this.settingsEdgeBackTracker.onPanUpdate(event)
        if (progress >= 0) {
          this.slideOffset = `${progress * this.settingsEdgeBackTracker.width()}`
        }
      })
      .onActionEnd((event: GestureEvent): void => {
        const commit: boolean = this.settingsEdgeBackTracker.onPanEnd(event)
        if (commit) {
          this.navPathStack.pop()
          return
        }
        // 未提交：按 b0/d 的结算时长与五次方曲线回弹
        const duration: number = this.settingsEdgeBackTracker.settleDuration(false, event.velocityX)
        this.getUIContext().animateTo({ duration: duration, curve: VIEW_DRAG_CURVE }, () => {
          this.slideOffset = '0'
        })
      })
      .onActionCancel((): void => {
        const duration: number = this.settingsEdgeBackTracker.onPanCancel()
        this.getUIContext().animateTo({ duration: duration, curve: VIEW_DRAG_CURVE }, () => {
          this.slideOffset = '0'
        })
      }))
    .hideTitleBar(true)
    .backgroundColor($r('app.color.page_bg'))
    .translate({ x: this.slideOffset })
    // 页面转场：220ms、先加速后减速曲线 —— 改用鸿蒙原生 NavDestination 转场接口
    .customTransition((operation: NavigationOperation, isEnter: boolean):
      Array<NavDestinationTransition> | undefined => {
      return buildNavSlide(this.getUIContext(), operation, isEnter, (value: string): void => {
        this.slideOffset = value
      })
    })
    .onReady((ctx: NavDestinationContext) => {
      this.navPathStack = ctx.pathStack
      this.bindAppBar()
    })
    .onWillAppear(() => {
      this.bindAppBar()
    })
    .onShown(() => {
      this.bindAppBar()
      this.reload()
    })
    .onHidden(() => {
    })
    .onWillDisappear(() => {
      AppBar.maybeHide(this)
    })
    .onBackPressed(() => {
      // 选择模式返回键先退出选择
      if (this.editMode) {
        this.editMode = false
        this.selected = []
        return true
      }
      return false
    })
  }
}

// 长按菜单项模型
class MenuItemInfo {
  id: number
  label: ResourceStr
  action: () => void

  constructor(id: number, label: ResourceStr, action: () => void) {
    this.id = id
    this.label = label
    this.action = action
  }
}

@Builder
export function DownloadPageBuilder() {
  DownloadPage()
}
