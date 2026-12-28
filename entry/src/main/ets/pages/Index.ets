import { freshWebCookie } from '../common/WebCookie'
import { showViaToastOptions } from '../components/ViaToast'
import { TabItem, BookmarkFolderRec } from '../common/Types'
import { decodeUriPart, fileUriPath } from '../common/FileName'
import { maybeAutoWebDavSync } from '../common/BookmarkSync'
import { showViaConfirm } from '../components/ViaConfirmDialog'
import { UiaDialogButton } from '../components/UiaDialogButton'
import { AppSettings, SavedTab, applyOrientationSetting } from '../common/Settings'
import { SkinStore } from '../common/SkinStore'
import { ensureBuiltinTranslateScript } from '../common/BuiltinScripts'
import { LogFileService } from '../common/LogFileService'
import Logger from '../common/Logger'
import { AdBlocker } from '../common/AdBlock'
import { RuleSubManager } from '../common/RuleSubscriptions'
import { BrowserDb } from '../common/Database'
import { TabStore, OPEN_BOOKMARKS_EVENT_ID, PRELOAD_TAB_EVENT_ID } from '../common/TabStore'
import { DownloadCoordinator, DOWNLOAD_CONFIRM_EVENT_ID } from '../common/Downloads'
import { guessFileName, extOfMime, headerValue, parseLong, sniffDataUrlMime, dataUrlSizeEstimate, dataUrlRandomName } from '../common/DownloadEngine'
import { fileSizeText } from '../common/FileSize'
import { http } from '@kit.NetworkKit'
import { BlobDownloader, blobToastText, BLOB_TOAST_EVENT_ID } from '../common/BlobDownloader'
import { RedirectControl } from '../common/RedirectControl'
import lazy { TabWeb } from '../components/TabWeb'
import lazy { HomeFavHost } from '../components/HomeFavHost'
import { HomeDocSource } from '../common/HomePageDoc'
import { startupRenderer } from '../common/StartupRenderer'
import { ContextMenuPopup, ContextMenuState } from '../components/ContextMenuPopup'
import { parseHomeCss } from '../common/HomeCss'
import { AddressBar } from '../components/AddressBar'
import { Toolbar, toolbarBackgroundColor } from '../components/Toolbar'
import lazy { SearchOverlay } from '../components/SearchOverlay'
import lazy { SearchToolbar } from '../components/SearchToolbar'
import lazy { TabPanel } from '../components/TabPanel'
import { AppBar, AppBarHeader } from '../components/AppBar'
import { CustomTabOptions, pendingEntryUrls } from '../common/EntryUrl'
import { CustomTabRoute } from '../view/CustomTabPage'
import lazy { MenuSheet } from '../components/MenuSheet'
import { showViaToast } from '../components/ViaToast'
import { UiaIcon } from '../components/UiaIcon'
import lazy { OpenHarmonyQrScanner } from '../components/OpenHarmonyQrScanner'
import { TranslateMenuDialog } from '../components/TranslateMenu'
import { buildAutoPageTranslateJs } from '../common/TranslateInject'
import lazy { FindBar } from '../components/FindBar'
import lazy { BookmarkPickerDialog } from '../components/BookmarkPickerDialog'
import { Reader, READER_STATE_AVAILABLE, READER_STATE_AUTO_ENTER, READER_STATE_IN_READER,
  READER_THEME_COLORS, readerThemeHex } from '../common/Reader'
import lazy { ViewSource } from '../common/ViewSource'
import { ReadAloudController, ReadAloudTask, ReadAloudListener, sentencesFromJson } from '../common/ReadAloud'
import { ReadAloudEngine } from '../common/Tts'
import lazy { ReadAloudPanel } from '../components/ReadAloudPanel'
import lazy { ReadAloudFloat } from '../components/ReadAloudFloat'
import { TranslatePanel, TranslateState } from '../components/TranslatePanel'
import { FreeSelectPanel } from '../components/FreeSelectPanel'
import lazy { MarkerPanel } from '../components/MarkerPanel'
import { freeSelectArmJs } from '../common/FreeSelect'
import lazy { AiPanel } from '../components/AiPanel'
import { CopilotStore, AiAttachment } from '../common/CopilotStore'
import lazy { MediaListPage } from '../components/MediaListPage'
import { VideoPlayerOverlay, VideoOverlayState } from '../components/VideoPlayerOverlay'
import { shareHyperlink } from '../common/LinkShare'
import { preferences } from '@kit.ArkData'
import { common } from '@kit.AbilityKit'
import { webview } from '@kit.ArkWeb'
import { window, mediaquery, display } from '@kit.ArkUI'
import { fileIo } from '@kit.CoreFileKit'
import { BusinessError, deviceInfo, emitter, pasteboard, systemDateTime } from '@kit.BasicServicesKit'
import { inputConsumer, KeyEvent as InputKeyEvent, KeyCode } from '@kit.InputKit'
import { util } from '@kit.ArkTS'
import { hostOf, buildSearchUrl, isUrlLike, extractUrlsFromText } from '../common/SearchEngines'
import lazy { ScanAttempt, ScanOutcome, resolveScanTarget, scanWithSystem } from '../common/ScanLauncher'
import { parseUiaDeepLink, parseAppLaunch, UiaCmdKind, UIA_CMD_EVENT_ID, UIA_REDIRECT_EVENT_ID, UIA_SITE_CONF_CHANGED_EVENT_ID, isStrictHttp, isJavaScriptUrl } from '../common/DeepLink'
import { dispatchAppLaunch } from '../components/AppLaunch'
import { UiInsets, applyStatusBarVisible, applySystemBarContentColor, applyWindowBackgroundColor, watchThreeKeyNavigation } from '../common/Immersive'
import { wallpaperAlpha, systemBarDarkContent, resolveColorHex, homeWallpaperThrough, toolbarMotionBackgroundColor } from '../common/ChromeColors'
import { ThemeColorCache } from '../common/ThemeColorCache'
import { computeDialogWidthVp } from '../components/UiaDialogCard'
import { menuTransition, menuTransitionTop, dimTransition, fadeInTransition, DECELERATE_CURVE, ACCELERATE_CURVE, ACCELERATE_DECELERATE_CURVE, BEZIER_0202_CURVE } from '../common/Transitions'
import { AutoHideGesture, AutoHideHost } from '../common/AutoHideGesture'
import { NAV_SLIDE_DURATION_MS, NAV_SLIDE_EXIT_RATIO } from '../view/PageTransitions'
import { SettingsSwipeRevealState } from '../common/SettingsEdgeBack'
import { SWIPE_BACK_DIM } from '../common/SwipeBackGesture'
import { SmoothProgressAnimator, createLinearAnimatorOptions } from '../common/SmoothProgress'
import { AnimatorResult } from '@kit.ArkUI'

const EXIT_INTERVAL: number = 1500
const PROGRESS_GRADIENT: LinearGradient = {
  angle: 90,
  colors: [['#59C2E5', 0], ['#A687E0', 1]]
}
const EXTERNAL_LINK_EVENT_ID = 10002
const OPEN_DOWNLOADS_EVENT_ID = 10003
// 双击返回显式退出；退出清除仅在显式退出时执行
const EXIT_CLEAR_EVENT_ID = 10005

// 保存网页降级序列化：canvas 转 img data URL（跨域污染 catch 跳过）+ outerHTML
const SAVE_PAGE_SERIALIZE_JS: string =
  '(function(){try{var cs=document.querySelectorAll("canvas");' +
  'for(var i=0;i<cs.length;i++){var c=cs[i];try{var d=c.toDataURL("image/png");' +
  'if(d&&d.length>0){var img=document.createElement("img");img.src=d;' +
  'img.width=c.width;img.height=c.height;img.style.cssText=c.style.cssText;' +
  'c.parentNode.replaceChild(img,c)}}catch(e){}}}catch(e){}' +
  'return document.documentElement.outerHTML})()'

// 文件名清洗：trim、[/\:*?"<>|]→'-'、UTF-8 ≤200 字节
function sanitizeFileName(raw: string): string {
  const trimmed = raw.trim()
  if (trimmed === '') {
    return ''
  }
  let cleaned = trimmed.replace(/[/\\:*?"<>|]/g, '-')
  const encoder = new util.TextEncoder()
  if (encoder.encodeInto(cleaned).length > 200) {
    let lo = 0
    let hi = cleaned.length
    while (lo < hi) {
      const mid = Math.ceil((lo + hi) / 2)
      if (encoder.encodeInto(cleaned.substring(0, mid)).length <= 200) {
        lo = mid
      } else {
        hi = mid - 1
      }
    }
    cleaned = cleaned.substring(0, lo)
  }
  return cleaned
}

// 应用布局：0=传统 1=工具栏在上 2=工具栏在下 3=双行
const LAYOUT_TRADITIONAL: number = 0
const LAYOUT_TOOLBAR_TOP: number = 1
const LAYOUT_TOOLBAR_BOTTOM: number = 2
const LAYOUT_DOUBLE: number = 3
// 站点配色过渡时长（ms）
const COLOR_ANIM_DURATION: number = 240

// 隐藏进度的载体：@Trace 保证每帧进度写入只更新
// 读取该属性的位移节点（顶栏/底栏/网页视口），Index 整树不随帧重建。
@ObservedV2
class ToolbarAnimState {
  @Trace progress: number = 0
}

@Entry
@ComponentV2
struct Index {
  // @Local 仅为让 @Monitor('settings.xxx') 的监听根成为合法状态变量
  // （官方约束：未被 @Local/@Param/@Provider/@Consumer/@Computed 装饰的变量无法被 @Monitor 监听）；
  // 仍持有 AppSettings 单例引用，不新建实例，初始化时机不变。
  @Local settings: AppSettings = AppSettings.getInstance()
  // 反映系统栏当前是否可见：@Local 让 effectiveInset* 与布局同步刷新。
  @Local systemBarsVisible: boolean = true
  private systemBarsHiddenByToolbar: boolean = false
  // 工具栏站点底色的当前显示值，由 240ms 补间驱动。
  // 空串 = 尚未写入初值（首次直接落值不动画）。主页自设背景色不走此值。
  @Local animatedToolbarBg: string = ''
  // 同上：@Monitor('tabStore.currentIndex') 的监听根需为状态变量
  @Local tabStore: TabStore = TabStore.getInstance()
  @Local private pageBar: AppBar = AppBar.getInstance()
  private db: BrowserDb = BrowserDb.getInstance()
  private downloads: DownloadCoordinator = DownloadCoordinator.getInstance()
  private mainNavStack: NavPathStack = new NavPathStack()
  // 主标签容器控制器：后台新开标签经 preloadItems 强制构建 TabContent
  // （Tabs/TabContent 懒构建，不构建则 Web 不挂载、页面不加载、标题不刷新）
  private tabsController: TabsController = new TabsController()
  // 主页内容位移（vp）：离开主页时左移 30%，返回时回到 0，
  // 由 setInterception.willShow 与页面转场同帧驱动（见 aboutToAppear）
  @Local homeSlideX: number = 0
  // 主页内容在普通覆盖期间停止渲染，返回前恢复
  @Local homeContentVisible: boolean = true
  @Local settingsSwipeReveal: SettingsSwipeRevealState = SettingsSwipeRevealState.forStack(this.mainNavStack)
  // 主页实测宽（vp）：视差位移按宽度换算（onAreaChange 回写）
  @Local homeWidthVp: number = 0
  private homeSlideGen: number = 0
  @Local settingsStackVisible: boolean = false
  @Local ready: boolean = false
  @Local showSearch: boolean = false
  @Local searchInitialText: string = ''
  @Local showTabPanel: boolean = false
  @Local showMenu: boolean = false
  @Local showOpenHarmonyScanner: boolean = false
  @Local showFindBar: boolean = false
  // 划词查找预填文本（非空优先于缓存恢复）
  @Local findInitialText: string = ''

  @Local showAi: boolean = false
  // 打开 AI 面板时携带当前网页附件和已有会话。
  @Local aiAttachment: AiAttachment | null = null
  @Local aiInitThreadId: string = ''
  // 面板返回键处理（registerBack 注册）
  private aiBackHandler: (() => boolean) | null = null
  private aiOpenRequest: number = 0
  @Local showMediaList: boolean = false
  @Local mediaList: string[] = []
  @Local exitHintTime: number = 0
  // 游戏模式双击返回退出计时
  private gameModeBackTime: number = -1
  private readerActions: Map<number, number> = new Map()
  // 下载确认弹层
  @Local downloadConfirm: PendingDownloadUi | null = null
  // 保存网页弹窗：标题/输入/保存为 PDF 复选框
  private savePageDialogActive: boolean = false
  private savePageDialogId: number = -1
  // 朗读：悬浮控件/面板/Snackbar
  private readAloudController: ReadAloudController = ReadAloudController.getInstance()
  @Local showReadAloudPanel: boolean = false
  @Local readAloudFloatVisible: boolean = false
  @Local readAloudPlaying: boolean = false
  private readAloudTaskId: string | null = null
  private readAloudListener: ReadAloudListener = (task: ReadAloudTask) => {
    this.onReadAloudTaskChanged(task)
  }
  @Local snackbarText: string = ''
  @Local snackbarActionText: string = ''
  @Local snackbarIcon: Resource | null = null
  // 加载进度条显隐 / 透明度 / 进度（0..100），由进度状态机驱动
  @Local loadBarVisible: boolean = false
  @Local loadBarAlpha: number = 1.0
  @Local loadBarValue: number = 0
  // 加载进度状态机：网页进度 +20 后进入内部域 0..1000，
  // 到满值后淡出、隐藏并归零
  private loadBar: SmoothProgressAnimator = new SmoothProgressAnimator(
    (visible: boolean, alpha: number, value: number): void => {
      this.loadBarVisible = visible
      this.loadBarAlpha = alpha
      this.loadBarValue = value / 10
    },
    (duration: number): AnimatorResult => this.getUIContext().createAnimator(createLinearAnimatorOptions(duration)))
  @Local snackbarActionPressed: boolean = false
  private snackbarCallback: (() => void) | null = null
  private snackbarTimer: number = -1
  // 全屏视频播放器
  videoOverlay: VideoOverlayState = VideoOverlayState.getInstance()
  private insets: UiInsets = UiInsets.getInstance()
  @Local isLandscape: boolean = false
  private landscapeListener: mediaquery.MediaQueryListener | null = null
  // 设备物理方向（display 的 orientation），仅用于布局映射：
  //   横屏时布局 0→1、3→2。取系统物理方向，不取窗口宽高比；
  //   鸿蒙 PC/平板宽窗口的 mediaquery (orientation:landscape) 恒为真，会误把「传统」改成布局1。
  // 故单独用 display.Display.orientation 物理枚举判定（display.d.ts:929-966）。
  @Local physicalLandscape: boolean = false
  private displayChangeCallback: (id: number) => void = (id: number): void => {
    this.refreshPhysicalOrientation()
    // 方向变化即重算布局：面板类（菜单/标签/查找条）
    // 的宽与贴边距依赖窗口短边，旋转后必须重新发布，否则横屏残留竖屏尺寸。
    this.publishMenuMetrics()
  }
  // 折叠屏电脑模式三开关（实验页，仅可折叠设备注册）：
  // 「展开后打开」展开置全局电脑模式、「合上后关闭」合上关闭全局电脑模式，
  // 默认当前页不重载（后续页面 onPageBegin→applyUa 自动按新模式 UA 发请求）；
  // 「立即应用」开启时当前页在模式切换后立即刷新应用新模式
  private foldStatusCallback: (status: display.FoldStatus) => void = (status: display.FoldStatus): void => {
    const s = this.settings
    let changed = false
    if (status === display.FoldStatus.FOLD_STATUS_EXPANDED) {
      if (s.foldAutoPcMode && s.desktopAllSites !== 1) {
        s.setDesktopAllSites(1)
        changed = true
      }
    } else if (status === display.FoldStatus.FOLD_STATUS_FOLDED) {
      if (s.foldAutoClosePcMode && s.desktopAllSites === 1) {
        s.setDesktopAllSites(0)
        changed = true
      }
    }
    if (changed && s.foldPcModeCurrentPage) {
      try {
        const tab = this.tabStore.current()
        if (!tab.isHomePage()) {
          tab.controller.refresh()
        }
      } catch (error) {
        console.error('refresh after fold pc mode change failed')
      }
    }
  }
  // ============ 自动隐藏操作栏（fullscreenmode 三态 + 竖滑手势） ============
  // 隐藏进度，0=显示 1=隐藏；
  // 顶栏 ty=-p*h、底栏 ty=+p*h、网页容器 ty=h*(1-p)（工具栏在上时）。
  // 每帧仅更新位移量；此处用 @ObservedV2/@Trace 细粒度状态对齐：
  // 进度每帧变化只刷新绑定它的三个位移节点，不触发整页重建（掉帧根因）。
  toolbarAnim: ToolbarAnimState = new ToolbarAnimState()
  // 工具栏显示态
  private toolbarShown: boolean = true
  // 动画期间防重入
  private toolbarAnimRunning: boolean = false
  // 点击隐藏（模式2）的 FAB
  @Local fabVisible: boolean = false
  @Local fabAlpha: number = 0
  @Local fabOffsetX: number = 0
  @Local fabOffsetY: number = 0
  @Local fabAlignLeft: boolean = false
  @Local fabAlignRight: boolean = true
  @Local fabAlignTop: boolean = false
  @Local fabAlignBottom: boolean = true
  // FAB 对齐：既非 LEFT 也非 RIGHT → 水平居中；非 BOTTOM → 垂直居中
  @Local fabCenterH: boolean = false
  @Local fabCenterV: boolean = false
  @Local fabMargin: number = 36
  @Local fabSize: number = 42
  private fabShown: boolean = false
  private fabDragBaseX: number = 0
  private fabDragBaseY: number = 0
  @Local fabFreeDrag: boolean = false
  // 竖滑手势状态机（slop 用 8vp≈系统 touchSlop）
  private autoHideGesture: AutoHideGesture = new AutoHideGesture(vp2px(8))
  // 位移基准 = 实测栏高；由 onAreaChange 回填
  @Local topBarHeightVp: number = 0
  @Local bottomBarHeightVp: number = 0
  // 宿主实现（对象字面量需显式类型，拆为独立类避免 arkts-no-untyped-obj-literals）
  private autoHideHost: IndexAutoHideHost = new IndexAutoHideHost(this)
  // 音量键翻页：开启时消费音量上/下键滚动网页
  private volumeKeyConsumed: boolean = false
  private volumeUpFunc: (event: InputKeyEvent) => void = () => {
  }
  private volumeDownFunc: (event: InputKeyEvent) => void = () => {
  }

  @Monitor('settings.allowDebugWeb')
  onWebDebugChange(): void {
    try {
      webview.WebviewController.setWebDebuggingAccess(this.settings.allowDebugWeb)
    } catch {
      console.error('setWebDebuggingAccess failed')
    }
  }

  @Monitor('settings.volumePageFlip', 'settings.gameMode')
  onVolumePageFlipChange(): void {
    this.syncVolumeKeyConsumers()
  }

  // 设置变更（显示状态栏 / 全屏开关）时按当前两栏状态重算系统栏显隐
  @Monitor('settings.showStatusBar', 'settings.fullScreen')
  onSystemBarSettingChange(): void {
    this.syncSystemBarsForToolbar(this.systemBarsHiddenByToolbar)
  }

  @Monitor('settings.readerTheme', 'settings.readerFontSize', 'settings.readerCustomCss')
  async onReaderAppearanceChange(): Promise<void> {
    const tab = this.tabStore.current()
    if (tab === undefined || !tab.readerActive) {
      return
    }
    const version = tab.readerDocumentVersion
    const url = tab.url
    const theme = READER_THEME_COLORS[this.settings.readerTheme] ?? 0
    const applied = await Reader.applyTheme(tab, theme, this.settings.readerFontSize, this.settings.readerCustomCss)
    if (applied && this.isCurrentReaderDocument(tab, version, url) && tab.readerActive &&
      theme === (READER_THEME_COLORS[this.settings.readerTheme] ?? 0)) {
      this.updateReaderColor(tab, theme)
    }
  }

  // 夜间态切换时同步系统栏内容明暗
  @Monitor('settings.nightMode2', 'pageBar.colorMode', 'pageBar.closeButton')
  onNightModeChange(): void {
    this.syncSystemBarContentColor()
  }

  // 系统栏内容明暗同步：
  // 系统栏内容明暗跟随「工具栏当前实际背景」的亮度，
  // 非只跟随夜间开关。theme-color 自适应到深色网页、主页深色自设背景时必须切白色内容，
  // 否则黑字叠深底 → 状态栏时间/电量隐形。
  // darkContent 的取色口径与 Toolbar.toolbarAccent 完全一致（toolbarBackgroundColor +
  // resolveColorHex），保证「工具栏图标变白」与「状态栏文字变白」永远同帧。
  private syncSystemBarContentColor(): void {
    const win = AppStorage.get<window.Window>('mainWindow')
    if (win === undefined) {
      return
    }
    const ctx = this.getUIContext().getHostContext() as common.UIAbilityContext
    const darkContent = this.pageBar.closeButton ?
      (this.pageBar.colorMode === ThemeColorMode.SYSTEM ? !this.settings.getApplicationDark()
        : this.pageBar.colorMode === ThemeColorMode.LIGHT) : systemBarDarkContent(this.tabStore.current(), this.settings, ctx)
    applySystemBarContentColor(win, darkContent)
    // 配色变化触发 240ms 渐变
    this.runToolbarColorAnimation()
  }

  // 网页 theme-color 落定即刷新配色。
  // @Monitor 路径不支持方法调用（tabStore.current().themeColor 非法），
  // 由 TabWeb syncThemeColor 落定后经 onPageThemeColor 回调宿主。
  onTabThemeColorSettled(): void {
    this.syncSystemBarContentColor()
  }

  // 站点底色变化时用 animateTo 驱动 @Local 动画色；颜色没变不动画。
  // 主页自设背景色不计入站点底色：主页上直接落站点初值，离开主页后无需等补间褪色。
  private runToolbarColorAnimation(): void {
    const tab = this.tabStore.current()
    if (tab === undefined) {
      return
    }
    const targetHex = resolveColorHex(toolbarMotionBackgroundColor(tab, this.settings),
      this.getUIContext().getHostContext() as common.UIAbilityContext)
    if (targetHex === this.animatedToolbarBg) {
      return
    }
    // 首次落值或处于主页时直接赋值：主页自设色由内容层即时显隐，
    // 站点动画只从真实站点底色出发，不能以不存在/过期的动画初值补间。
    if (this.animatedToolbarBg === '' || tab.isHomePage()) {
      this.animatedToolbarBg = targetHex
      return
    }
    this.getUIContext().animateTo({ duration: COLOR_ANIM_DURATION, curve: Curve.Linear }, () => {
      this.animatedToolbarBg = targetHex
    })
  }

  // 切标签后系统栏跟随新标签的工具栏背景
  @Monitor('tabStore.currentIndex')
  onCurrentTabChange(): void {
    // 切标签时关闭上一个标签的触点菜单（菜单宿主在根层，不随标签容器隐藏）
    ContextMenuState.getInstance().hide()
    this.syncSystemBarContentColor()
    this.onReaderAppearanceChange()
    // 进度条按新标签的当前加载状态重新起步
    this.loadBar.reset()
    this.onTabLoadProgress(this.tabStore.current(), this.tabStore.current().progress)
  }

  // 当前显示标签的网页进度 → 进度条（非当前标签的回调丢弃）。
  // 进度 = 网页进度 + 20：未到 80 即显示满值，到 100 走收尾淡出。
  // 主页加载一律按 100 收尾，进度条不出现。
  private onTabLoadProgress(tab: TabItem, webProgress: number): void {
    if (tab !== this.tabStore.current()) {
      return
    }
    this.loadBar.feed(((tab.isHomePage() ? 100 : webProgress) + 20) * 10, false)
  }

  // theme-color 开关/主页背景变化都会改变工具栏实际底色，系统栏跟随
  @Monitor('settings.toolbarColorAdapt', 'settings.homeBgColor', 'settings.homeBgImage', 'settings.homeThemeColor')
  onToolbarBgSettingChange(): void {
    this.syncSystemBarContentColor()
  }

  private syncVolumeKeyConsumers(): void {
    const pageFlipEnabled = this.settings.volumePageFlip && !this.settings.gameMode
    if (pageFlipEnabled && !this.volumeKeyConsumed) {
      try {
        const up: inputConsumer.KeyPressedConfig = {
          key: KeyCode.KEYCODE_VOLUME_UP,
          action: 1,
          isRepeat: false
        }
        const down: inputConsumer.KeyPressedConfig = {
          key: KeyCode.KEYCODE_VOLUME_DOWN,
          action: 1,
          isRepeat: false
        }
        this.volumeUpFunc = (_event: InputKeyEvent) => {
          this.scrollCurrentPage(-1)
        }
        this.volumeDownFunc = (_event: InputKeyEvent) => {
          this.scrollCurrentPage(1)
        }
        inputConsumer.on('keyPressed', up, this.volumeUpFunc)
        inputConsumer.on('keyPressed', down, this.volumeDownFunc)
        this.volumeKeyConsumed = true
      } catch (error) {
        console.error('subscribe volume key failed')
      }
    } else if (!pageFlipEnabled && this.volumeKeyConsumed) {
      try {
        inputConsumer.off('keyPressed', this.volumeUpFunc)
        inputConsumer.off('keyPressed', this.volumeDownFunc)
      } catch (error) {
        console.error('unsubscribe volume key failed')
      }
      this.volumeKeyConsumed = false
    }
  }

  // 音量键翻页：按一屏高度滚动当前网页
  private scrollCurrentPage(direction: number): void {
    const tab = this.tabStore.current()
    if (tab.isHomePage()) {
      return
    }
    try {
      tab.controller.runJavaScript(`window.scrollBy(0, ${direction} * window.innerHeight * 0.8)`)
    } catch (error) {
      console.error('volume page flip failed')
    }
  }

  aboutToAppear(): void {
    this.bootstrap()
    if (pendingEntryUrls.length === 0 && !AppStorage.get<boolean>('uia_open_downloads')) {
      startupRenderer.schedule(this.getUIContext())
    }
    // 主页内容转场钩子：打开设置、书签等二级页时，主页随旧页向左让位 30%，
    // 返回时 -30%→0，根设置页手势期间由 SettingsSwipeRevealState 控制揭示。
    // 主页是 Navigation 首页内容而非 NavDestination，页面侧 customTransition 管不到它，
    // 故经 setInterception.willShow（转场前回调）驱动 homeSlideX；
    // 曲线为余弦型加减速，与 buildNavSlide 内驱动页面位移的 animateTo 同曲线、同时长。
    this.mainNavStack.setInterception({
      willShow: (from: NavDestinationContext | NavBar, to: NavDestinationContext | NavBar,
        operation: NavigationOperation, isAnimated: boolean): void => {
        // 交互返回会临时出栈，松手确认前保留当前页的背景和主页显隐状态。
        if (this.settingsSwipeReveal.active) {
          return
        }
        this.settingsStackVisible = to !== 'navBar' && this.mainNavStack.getAllPathName()
          .some((name: string): boolean => name.startsWith('settings'))
        if (to === 'navBar' && operation === NavigationOperation.POP) {
          this.homeContentVisible = true
          this.homeSlideGen++
          this.homeSlideX = -this.homeWidthVp * NAV_SLIDE_EXIT_RATIO
          if (isAnimated) {
            this.getUIContext().animateTo({ duration: NAV_SLIDE_DURATION_MS, curve: ACCELERATE_DECELERATE_CURVE }, () => {
              this.homeSlideX = 0
            })
          } else {
            this.homeSlideX = 0
          }
        } else if (from === 'navBar' && operation === NavigationOperation.PUSH) {
          this.homeSlideGen++
          if (isAnimated) {
            const gen: number = this.homeSlideGen
            this.getUIContext().animateTo({
              duration: NAV_SLIDE_DURATION_MS,
              curve: ACCELERATE_DECELERATE_CURVE,
              onFinish: (): void => {
                if (gen === this.homeSlideGen) {
                  this.homeContentVisible = false
                }
              }
            }, () => {
              this.homeSlideX = -this.homeWidthVp * NAV_SLIDE_EXIT_RATIO
            })
          } else {
            this.homeSlideX = -this.homeWidthVp * NAV_SLIDE_EXIT_RATIO
            this.homeContentVisible = false
          }
        }
      }
    })
    // 竖滑手势状态机绑定宿主
    this.autoHideGesture.bind(this.autoHideHost)
    // 横屏时布局 0→1、3→2
    this.landscapeListener = this.getUIContext().getMediaQuery()
      .matchMediaSync('(orientation: landscape)')
    this.landscapeListener.on('change', (result: mediaquery.MediaQueryResult) => {
      this.isLandscape = result.matches
      // 窗口宽高比变化即重算面板尺寸，包括电脑和平板分屏拖拽。
      this.publishMenuMetrics()
    })
    this.isLandscape = this.landscapeListener.matches
    // 设备物理方向初值 + 旋转订阅（display.on('change') 在方向变化时回调）
    this.refreshPhysicalOrientation()
    try {
      display.on('change', this.displayChangeCallback)
    } catch (error) {
      console.error(`display.on change failed: ${error}`)
    }
    // 可折叠设备才注册折叠状态监听（foldStatusChange 仅折叠屏有意义）
    let foldable = false
    try {
      foldable = display.isFoldable()
    } catch (error) {
      console.error(`display.isFoldable failed: ${error}`)
    }
    if (foldable) {
      try {
        display.on('foldStatusChange', this.foldStatusCallback)
      } catch (error) {
        console.error(`display.on foldStatusChange failed: ${error}`)
      }
    }
    emitter.on({ eventId: EXTERNAL_LINK_EVENT_ID }, this.onEntryUrl)
    // 热启动 uia:// 内部命令（EntryAbility.onNewWant → AppStorage 'uia_internal_cmd'）
    emitter.on({ eventId: UIA_CMD_EVENT_ID }, () => {
      this.handleInternalCmd()
    })
    // 跨源重定向需询问时，TabWeb 拦住导航并投递请求，
    // 宿主层用 Snackbar 呈现「允许页面重定向到 %s 吗？」+「允许一次」。
    // 点击动作：放行该次并 loadUrl 目标。
    emitter.on({ eventId: UIA_REDIRECT_EVENT_ID }, () => {
      const raw = AppStorage.get<string>('uia_redirect_request')
      if (typeof raw !== 'string' || raw === '') {
        return
      }
      let req: Record<string, Object>
      try {
        req = JSON.parse(raw) as Record<string, Object>
      } catch (error) {
        return
      }
      const tabId = req['tabId']
      const targetUrl = req['url']
      const message = req['message']
      const actionText = req['action']
      if (typeof tabId !== 'number' || typeof targetUrl !== 'string' ||
        typeof message !== 'string' || typeof actionText !== 'string') {
        return
      }
      this.showSnackbar(message, actionText, (): void => {
        // 点击即消费：先清掉请求再放行，避免重复点击复用陈旧目标
        AppStorage.delete('uia_redirect_request')
        this.applyRedirectAllowOnce(tabId, targetUrl)
      })
    })
    // 站点设定页带 changed&1 返回时——
    //   1. 清该 WebView 的站点配置缓存标记 → ArkWeb 无此标记，
    //      但 .javaScriptAccess/.imageAccess/.textZoomRatio 等均为响应式属性，settings 变更即重建；
    //   2. 重新应用站点设置（UA 由 onLoadIntercept/onPageBegin 的 applyUa 重设）；
    //   3. reload() 让新设置立刻生效。
    emitter.on({ eventId: UIA_SITE_CONF_CHANGED_EVENT_ID }, () => {
      const tabs = this.tabStore.tabs
      for (let i = 0; i < tabs.length; i++) {
        if (tabs[i].isHomePage()) {
          continue
        }
        try {
          tabs[i].controller.refresh()
        } catch (error) {
          console.error('reload after site conf change failed')
        }
      }
    })
    emitter.on({ eventId: DOWNLOAD_CONFIRM_EVENT_ID }, (event: emitter.EventData) => {
      const data = event.data as Record<string, Object>
      const kind = data['kind']
      const guid = data['guid']
      const url = data['url']
      const fileName = data['fileName']
      const size = data['size']
      const sourceTabId = data['sourceTabId']
      const mime = data['mime']
      if (typeof url !== 'string' || typeof fileName !== 'string') {
        return
      }
      let sourceTab = typeof sourceTabId === 'number' ? this.sourceTabById(sourceTabId) : null
      if (sourceTab === null && kind === 'web' && (typeof sourceTabId !== 'number' || sourceTabId < 0)) {
        sourceTab = (this.currentCustomTab() ?? this.tabStore).current()
      }
      let pageUa = ''
      if (sourceTab !== null) {
        try {
          pageUa = sourceTab.controller.getUserAgent()
        } catch (error) {
          pageUa = ''
        }
      }
      // UA 仅 web 类透传；HEAD 请求不带 UA。
      this.downloadConfirm = new PendingDownloadUi(
        kind === 'blob' ? 'blob' : (kind === 'url' ? 'url' : 'web'),
        typeof guid === 'string' ? guid : '',
        url,
        fileName,
        typeof size === 'number' ? size : 0,
        sourceTab === null ? '' : sourceTab.url,
        kind === 'web' ? pageUa : '',
        sourceTab === null ? -1 : sourceTab.id,
        typeof mime === 'string' ? mime : ''
      )
      // 下载接管时来源标签进入下载地址的普通页状态：
      // 页面空白渲染、地址栏/标题为下载地址、右上角刷新、非主页态。
      // 标签已落在下载地址时（页面回调已同步）跳过。
      if (kind === 'web' && sourceTab !== null && sourceTab.url !== url) {
        sourceTab.url = url
        sourceTab.title = url
        sourceTab.loading = false
        sourceTab.progress = 100
        sourceTab.isError = false
        this.onTabLoadProgress(sourceTab, 100)
      }
    })
    // 主页模式=书签：新标签打开书签页
    emitter.on({ eventId: OPEN_BOOKMARKS_EVENT_ID }, () => {
      this.openPage('bookmarks')
    })
    // 后台新开标签：TabStore 发来预构建请求，强制构建该 TabContent，
    // 让 Web 挂载并后台加载，
    // 页面标题经 @Trace 实时刷新页签面板行。
    emitter.on({ eventId: PRELOAD_TAB_EVENT_ID }, (event: emitter.EventData) => {
      const data = event.data as Record<string, Object>
      const tabId = data['tabId']
      if (typeof tabId !== 'number') {
        return
      }
      this.preloadTabById(tabId, 0)
    })
    // blob 传输 toast（开始/错误码 B00-B07）
    emitter.on({ eventId: BLOB_TOAST_EVENT_ID }, (event: emitter.EventData) => {
      const data = event.data as Record<string, Object>
      const key = data['key']
      const code = data['code']
      if (typeof key !== 'string') {
        return
      }
      const context = this.getUIContext().getHostContext()
      if (context === undefined) {
        return
      }
      showViaToastOptions(this.getUIContext(), {
        message: blobToastText(context as common.UIAbilityContext, key, typeof code === 'number' ? code : -1)})
    })
    // 下载通知点击：打开下载页
    emitter.on({ eventId: OPEN_DOWNLOADS_EVENT_ID }, () => {
      this.openPage('downloads')
    })
    // 朗读任务监听
    this.readAloudController.addListener(this.readAloudListener)
  }

  aboutToDisappear(): void {
    emitter.off(EXTERNAL_LINK_EVENT_ID, this.onEntryUrl)
    startupRenderer.release()
    this.settings.startupWallpaper.clear()
    this.settingsSwipeReveal.reset()
    this.loadBar.reset()
    this.cancelToolbarAnimator()
    if (this.landscapeListener !== null) {
      this.landscapeListener.off('change')
      this.landscapeListener = null
    }
    try {
      display.off('change', this.displayChangeCallback)
    } catch (error) {
      console.error(`display.off change failed: ${error}`)
    }
    try {
      display.off('foldStatusChange', this.foldStatusCallback)
    } catch (error) {
      console.error(`display.off foldStatusChange failed: ${error}`)
    }
    this.readAloudController.removeListener(this.readAloudListener)
    ReadAloudEngine.getInstance().shutdown()
    this.syncVolumeKeyConsumers()
    this.tabStore.snapshot(this.settings)
    this.settings.persistAdBlockTotal()
  }

  // v:// 内部命令全量分发（深链/Trampoline 入口）
  // 打开书签快捷选择对话框（菜单长按书签 / 工具栏动作 30）。
  // 与「书签管理页」不同：这是从当前页快速挑一个书签在新标签打开的对话框。
  @Local showBookmarkPicker: boolean = false

  private openBookmarkDialog(): void {
    this.showBookmarkPicker = true
  }

  // 书签对话框选中后的落地：
  // 无当前标签才新开；否则由当前标签加载。
  // 即**当前标签存在时用当前标签打开**，不是新标签。
  private navigateFromBookmarkPicker(url: string): void {
    if (url === '') {
      return
    }
    const current: TabItem = this.tabStore.current()
    if (current === null || current === undefined) {
      this.tabStore.newTabAt(url, false)
      return
    }
    this.tabStore.navigate(url)
  }

  // 点击地址栏左图标前，若当前有面板/内部页面栈非空，
  // 先关面板并 return true 拦截本次点击。
  // 弹层优先级直接复用现有 onBackPress 的处理顺序。
  private closeTopPanelsForLeftIcon(): boolean {
    if (this.showMenu) {
      this.showMenu = false
      return true
    }
    if (this.showTabPanel) {
      this.showTabPanel = false
      return true
    }
    if (this.showSearch) {
      this.showSearch = false
      return true
    }
    if (this.showAi) {
      if (this.aiBackHandler !== null) {
        this.aiBackHandler()
      } else {
        this.showAi = false
      }
      return true
    }
    if (this.showMediaList) {
      this.showMediaList = false
      return true
    }
    if (this.showBookmarkPicker) {
      this.showBookmarkPicker = false
      return true
    }
    if (this.showFindBar) {
      this.closeFindBar()
      return true
    }
    return false
  }

  private handleInternalCmd(): void {
    const raw = AppStorage.get<string>('uia_internal_cmd') ?? ''
    if (raw === '') {
      return
    }
    AppStorage.setOrCreate('uia_internal_cmd', '')
    const cmd = parseUiaDeepLink(raw)
    if (cmd === null) {
      return
    }
    switch (cmd.kind) {
      // v://bookmarks[/?folder=&folderName=] → 书签页；folder 有值时进对应文件夹
      case UiaCmdKind.BOOKMARKS:
        if (cmd.folder !== '' && !Number.isNaN(Number(cmd.folder))) {
          this.openBookmarksAtFolder(Number(cmd.folder), cmd.folderName)
        } else {
          this.openPage('bookmarks')
        }
        break
      // v://history → 历史页
      case UiaCmdKind.HISTORY:
        this.openPage('history')
        break
      // v://downloader → 下载页
      case UiaCmdKind.DOWNLOADER:
        this.openPage('downloads')
        break
      // v://skins → 皮肤页
      case UiaCmdKind.SKINS:
        this.openPage('skinPage')
        break
      // v://log：网络日志页（空记录守卫）
      case UiaCmdKind.LOG:
        if (this.tabStore.current().networkLogs.length === 0) {
          showViaToastOptions(this.getUIContext(), {
            message: $r('app.string.net_log_empty')})
          break
        }
        this.mainNavStack.pushPathByName('netLog', '', true)
        break
      // v://offline：离线页面
      case UiaCmdKind.OFFLINE:
        this.openPage('offlinePage')
        break
      // v://about：关于
      case UiaCmdKind.ABOUT:
        this.openPage('settingsAbout')
        break
      // v://home：回主页
      case UiaCmdKind.HOME:
        if (!this.tabStore.current().isHomePage()) {
          this.tabStore.gotoHome()
        } else {
          // 主页已显示时同样恢复操作栏
          this.showToolbarsForPage()
        }
        break
      // v://search：空 q 打开搜索；带 q 默认引擎搜索
      case UiaCmdKind.SEARCH:
        if (cmd.query === '') {
          this.searchInitialText = ''
          this.showSearch = true
        } else {
          this.tabStore.navigate(
            buildSearchUrl(this.settings.engineKey, this.settings.activeEngineTemplate(), cmd.query))
        }
        break
      // v://readaloud：朗读当前页
      case UiaCmdKind.READ_ALOUD:
        this.startReadAloud()
        break
      // history:// → 历史页
      case UiaCmdKind.HISTORY_URI:
        this.openPage('history')
        break
      // folder://X：按名称定位书签文件夹后进入（找不到落根目录）
      case UiaCmdKind.FOLDER: {
        const folderTitle = decodeUriPart(cmd.url)
        if (folderTitle !== '') {
          BrowserDb.getInstance().listAllBookmarkFolders().then((folders: BookmarkFolderRec[]) => {
            for (let i = 0; i < folders.length; i++) {
              if (folders[i].title === folderTitle) {
                this.openBookmarksAtFolder(folders[i].id, folders[i].title)
                return
              }
            }
            this.openPage('bookmarks')
          }).catch(() => {
            this.openPage('bookmarks')
          })
        } else {
          this.openPage('bookmarks')
        }
        break
      }
      // 拦截页 / 错误页「继续」跳转。两条分支守卫不同：
      //  · blocker/jump：严格 http:// 或 https:// 前缀才打开。
      //  · error/jump：非空且非 javascript: 才打开（**明确阻止**脚本注入）。
      // 早期实现无条件 navigate，既能被 javascript: 注入（error/jump），
      // 也不符合「非 http(s) 不跳」的守卫要求。
      case UiaCmdKind.BLOCKER_JUMP:
      case UiaCmdKind.ERROR_JUMP: {
        // DeepLink 解析层已按各自守卫过滤（isStrictHttp / isJavaScriptUrl），
        // 此处再兜一层，避免将来有人绕过 parseUiaDeepLink 直接构造 cmd
        const jumpUrl: string = cmd.url
        if (jumpUrl === '' || isJavaScriptUrl(jumpUrl)) {
          break
        }
        if (cmd.kind === UiaCmdKind.BLOCKER_JUMP && !isStrictHttp(jumpUrl)) {
          break
        }
        this.tabStore.navigate(jumpUrl)
        break
      }
      // v://scanner → 扫码（与菜单「扫描二维码」同一管线）
      case UiaCmdKind.SCANNER:
        this.startScan()
        break
      // v://translator/translate?text= → 翻译文本弹窗
      case UiaCmdKind.TRANSLATE_TEXT:
        TranslateState.getInstance().open(cmd.text)
        break
      // v://tabs/restore?ids=&selected= → 按 id 恢复标签并选中
      case UiaCmdKind.TABS_RESTORE:
        this.tabStore.restoreByIds(cmd.ids, cmd.selected)
        break
      // v:// 未知命令 → 站点目录页（6 入口）
      case UiaCmdKind.CATALOG:
        this.openPage('catalog')
        break
      // thunder:// / qqdl:// / flashget:// → 解出直链后走下载管线
      case UiaCmdKind.SCHEME_DOWNLOAD: {
        const link: string = cmd.url
        if (link !== '') {
          let pageUa = ''
          try {
            pageUa = this.tabStore.current().controller.getUserAgent()
          } catch (error) {
            pageUa = ''
          }
          const sourceTab = this.tabStore.current()
          this.downloads.requestUrlDownload(link, sourceTab.url, pageUa, '', sourceTab.id)
        }
        break
      }
      // baidubox:// 系列 → 直接消费（什么都不做）；
      // thunder/qqdl/flashget 解出空直链时同样已消费
      case UiaCmdKind.SCHEME_IGNORED:
        break
      case UiaCmdKind.SCHEME_PDF:
        this.openPdfViewer(cmd.url)
        break
      default:
        break
    }
  }

  // restoreclosedtabs=2：启动时优先询问是否恢复未关闭标签。
  // 展示前即消费快照，返回关闭弹窗后不再重复询问。
  private askPendingRestore(): void {
    const pending = AppStorage.get<string>('uia_pending_restore_tabs') ?? ''
    if (pending === '') {
      return
    }
    const activeIndex = AppStorage.get<number>('uia_pending_restore_index') ?? 0
    AppStorage.setOrCreate('uia_pending_restore_tabs', '')
    AppStorage.setOrCreate('uia_pending_restore_index', 0)
    showViaConfirm(this.getUIContext(), {
      message: $r('app.string.restore_session_ask'),
      confirm: {
        value: $r('app.string.confirm'),
        action: (): void => {
          try {
            const saved = JSON.parse(pending) as SavedTab[]
            this.tabStore.restoreSaved(saved, activeIndex)
          } catch (error) {
            console.error(`restore pending tabs failed: ${error instanceof Error ? error.message : String(error)}`)
          }
        }
      },
      autoCancel: true
    })
  }

  private async readBuiltinRules(context: common.Context): Promise<string[]> {
    try {
      const rawRules = await context.resourceManager.getRawFileContent('simple.txt')
      return util.TextDecoder.create('utf-8').decodeToString(rawRules).split('\n')
    } catch (error) {
      console.error(`load builtin ad rules failed: ${error instanceof Error ? error.message : String(error)}`)
      return []
    }
  }

  private async bootstrap(): Promise<void> {
    const context = this.getUIContext().getHostContext()
    if (context === undefined) {
      console.error('host context unavailable')
      return
    }
    const builtinRules = this.readBuiltinRules(context)
    await this.settings.init(context)
    this.onWebDebugChange()
    // 皮肤目录在启动时快照生效，选择新皮肤后需重启应用
    SkinStore.getInstance().loadSkin(this.settings.skin)
    // 确保内置整页翻译脚本存在（id -101）
    ensureBuiltinTranslateScript(context as common.UIAbilityContext, this.settings)
    // 日志文件服务：开关状态读自 AppSettings，注入 Logger 的写盘 sink 与详细日志判定
    LogFileService.getInstance().init(context as common.UIAbilityContext)
    Logger.setFileSink((level: string, tag: string, message: string): void => {
      LogFileService.getInstance().append(level, tag, message)
    })
    Logger.setVerboseGate((): boolean => LogFileService.getInstance().isVerbose())
    this.syncVolumeKeyConsumers()
    this.setupImmersiveWindow()
    // 点击隐藏模式下初始化工具栏
    this.initFabPosition()
    applyOrientationSetting(context)
    this.db.init(context).catch((error: BusinessError) => {
      console.error(`database initialization failed: ${error.message}`)
    })
    const startupHome = this.settings.homepageMode === 0 && pendingEntryUrls.length === 0 ?
      HomeDocSource.getInstance().ensure(context, this.settings).catch((): string => '') : undefined
    CopilotStore.getInstance().init(context).catch((error: BusinessError) => {
      console.error(`copilot initialization failed: ${error.message}`)
    })
    this.downloads.register(context)
    // blob: 下载分片接收通道
    BlobDownloader.getInstance().register(context as common.UIAbilityContext)
    await this.tabStore.init(this.settings)
    const firstTab = this.tabStore.current()
    if (startupHome && firstTab && firstTab.isHomePage() && !firstTab.pendingWindow) {
      startupHome.then((url: string) => {
        if (!firstTab.startupHomeConsumed) {
          firstTab.startupHomeUrl = url
        }
      })
      // 先让已排队的 ArkWeb 预热任务执行，渲染进程启动期间再解析本地规则。
      if (startupRenderer.isWarming()) {
        await new Promise<void>((resolve) => setTimeout(resolve, 0))
      }
    }
    // 恢复标签只准备数据，首次创建 Web 前装好全部本地规则。
    const adBlocker = AdBlocker.getInstance()
    const builtin = await builtinRules
    try {
      const subscriptions = RuleSubManager.getInstance().readEnabledLines(context, this.settings.ruleSubscriptions)
      adBlocker.init(this.settings, builtin, subscriptions)
    } catch (error) {
      console.error(`load subscription rules failed: ${error instanceof Error ? error.message : String(error)}`)
      adBlocker.init(this.settings, builtin, [])
    }
    this.handleInternalCmd()
    this.askPendingRestore()
    if (AppStorage.get<boolean>('uia_open_downloads') === true) {
      AppStorage.setOrCreate('uia_open_downloads', false)
      this.openPage('downloads')
    }
    startupRenderer.cancelPending()
    if (!homeWallpaperThrough(this.tabStore.current(), this.settings) ||
      !this.settings.startupWallpaper.current(this.settings.homeBgImage)) {
      this.settings.startupWallpaper.clear()
    }
    this.ready = true
    maybeAutoWebDavSync()
    this.updateSubscriptionRules(context, adBlocker).catch((error: BusinessError) => {
      console.error(`update subscription rules failed: ${error.message}`)
    })
    this.onEntryUrl()
  }

  private onEntryUrl = (): void => {
    if (!this.ready) {
      return
    }
    for (const entry of pendingEntryUrls.splice(0)) {
      // 连续唤起时连同临时页打开的子页面一起收起，避免退回过期会话。
      const index = this.mainNavStack.getAllPathName().lastIndexOf('customTab')
      if (index >= 0) {
        const route = this.mainNavStack.getParamByIndex(index) as CustomTabRoute
        route.store.current().close()
        if (index === 0) {
          this.mainNavStack.clear(false)
        } else {
          this.mainNavStack.popToIndex(index - 1, false)
        }
      }
      if (entry.sharedText) {
        this.openReceivedText(entry.url)
      } else if (entry.customTab && !this.settings.disableCustomTabs) {
        this.openCustomTab(entry.url, entry.customTab)
      } else {
        this.openExternalLink(entry.url)
      }
    }
  }

  private currentCustomTab(): TabStore | undefined {
    const top = this.mainNavStack.size() - 1
    if (top < 0 || this.mainNavStack.getAllPathName()[top] !== 'customTab') {
      return undefined
    }
    return (this.mainNavStack.getParamByIndex(top) as CustomTabRoute).store
  }

  private sourceTabById(id: number): TabItem | null {
    const temporary = this.currentCustomTab()?.current()
    return temporary?.id === id ? temporary : this.tabStore.tabs.find((tab: TabItem): boolean => tab.id === id) ?? null
  }

  private async returnToCaller(): Promise<void> {
    try {
      const win = AppStorage.get<window.Window>('mainWindow')
      if (win && deviceInfo.deviceType === deviceInfo.DeviceTypes.TYPE_2IN1) {
        await win.minimize()
      } else {
        await (this.getUIContext().getHostContext() as common.UIAbilityContext).moveAbilityToBackground()
      }
    } catch {
      console.error('Unable to return to the calling application')
    }
  }

  private openCustomTab(url: string, options: CustomTabOptions): void {
    const session: TabStore = this.tabStore.createCustomTab(url, (openInBrowser: boolean): void => {
      if (this.currentCustomTab() !== session) {
        return
      }
      session.current().close()
      if (openInBrowser) {
        this.mainNavStack.clear(false)
        return
      }
      this.mainNavStack.pop(false)
      this.returnToCaller()
    })
    const route: CustomTabRoute = {
      store: session, options: options,
      onCommand: (command: string): void => this.handleToolbarCommand(command, session.current())
    }
    this.mainNavStack.pushPathByName('customTab', route, false)
  }

  private async updateSubscriptionRules(context: common.Context, adBlocker: AdBlocker): Promise<void> {
    const manager = RuleSubManager.getInstance()
    const updated = await manager.maybeAutoUpdate(
      context, this.settings.ruleSubscriptions, this.settings.ruleAutoUpdate)
    if (updated) {
      await manager.loadEnabledInto(context, this.settings.ruleSubscriptions, adBlocker)
    }
  }

  // 接收分享文本的入口：
  //   1) 严格 URL 且非 javascript: → 直开；javascript: → 按引擎搜索；
  //   2) 否则从文本中抽 URL：0 条 → 按引擎搜索；1 条 → 直开该条；
  //      多条 → 弹选择框（标题「提示」+ 正文原文 + 逐条 + 「打开全部」）。
  // 直开：严格 http(s) 且已有同 URL 标签时切过去，不重复开。
  private openReceivedText(text: string): void {
    const trimmed = text.trim()
    if (trimmed === '') {
      return
    }
    if (isUrlLike(trimmed)) {
      if (isJavaScriptUrl(trimmed)) {
        this.navigateBySearch(trimmed)
        return
      }
      this.openIncomingUrl(trimmed)
      return
    }
    const found = extractUrlsFromText(trimmed)
    if (found.length === 0) {
      this.navigateBySearch(trimmed)
      return
    }
    if (found.length === 1) {
      this.openIncomingUrl(found[0])
      return
    }
    this.showIncomingUrlChooser(trimmed, found)
  }

  private navigateBySearch(query: string): void {
    this.tabStore.navigate(
      buildSearchUrl(this.settings.engineKey, this.settings.activeEngineTemplate(), query))
  }

  // 严格 http(s) 且已有同 URL 标签 → 切换；否则新开标签。
  // 其余 scheme（file:/data:/about: 等）不比重复，直接新开。
  private openIncomingUrl(url: string): void {
    if (isStrictHttp(url)) {
      const index = this.tabStore.indexOfUrl(url)
      if (index >= 0) {
        this.tabStore.switchTo(index)
        return
      }
    }
    this.openExternalLink(url)
  }

  // 多条 URL 选择框。
  // 标题「提示」，正文为原文；点单条 = 后台新标签（留在弹窗继续挑）；
  // 确定钮「打开全部」= 逐条新标签、最后一条前台。
  private showIncomingUrlChooser(text: string, urls: string[]): void {
    const sheets: SheetInfo[] = []
    for (let i = 0; i < urls.length; i++) {
      const url = urls[i]
      sheets.push({
        title: url,
        action: (): void => {
          this.tabStore.newTabAt(url, true)
        }
      })
    }
    sheets.push({
      title: $r('app.string.orig_oy'),
      action: (): void => {
        for (let i = 0; i < urls.length; i++) {
          this.tabStore.newTabAt(urls[i], i < urls.length - 1)
        }
      }
    })
    this.getUIContext().showActionSheet({
      title: '提示',
      message: text,
      sheets: sheets
    })
  }

  // 后台标签预构建：按标签 id 定位（事件发出到处理之间索引可能因关闭/插入漂移）。
  // preloadItems 要求子节点已提交进 Tabs：TabContent 由 ForEach 异步提交，
  // 过早调用报 401 无效索引，按 50ms 退避重试；标签已被关掉则停。
  private preloadTabById(tabId: number, attempt: number): void {
    const tabs = this.tabStore.tabs
    let index = -1
    for (let i = 0; i < tabs.length; i++) {
      if (tabs[i].id === tabId) {
        index = i
        break
      }
    }
    if (index < 0) {
      return
    }
    try {
      this.tabsController.preloadItems([index]).then(() => {
      }).catch((error: BusinessError) => {
        this.retryPreloadTab(tabId, attempt, error)
      })
    } catch (error) {
      this.retryPreloadTab(tabId, attempt, error as BusinessError)
    }
  }

  private retryPreloadTab(tabId: number, attempt: number, error: BusinessError): void {
    if (attempt >= 10) {
      console.error(`preload tab ${tabId} failed: ${error.code} ${error.message}`)
      return
    }
    setTimeout(() => {
      this.preloadTabById(tabId, attempt + 1)
    }, 50)
  }

  // 外部链接先过内部命令分发器：先判 v:// 内部命令，
  // 不匹配再走特殊 scheme（thunder/qqdl/flashget 下载、baidubox 忽略、
  // file://*.pdf 内置查看器），最后才交给系统拉起。
  // 因此外部入口必须先尝试 parseUiaDeepLink，命中即按命令处理，未命中才开标签。
  private openExternalLink(url: string): void {
    const cmd = parseUiaDeepLink(url)
    if (cmd === null) {
      // 非 v://、非特殊 scheme：mailto/tel/sms/magnet/
      // intent:///自定义 scheme 按档位拉起外部应用，其余（http(s) 等）才开标签
      const launch = parseAppLaunch(url)
      if (launch !== null) {
        dispatchAppLaunch(this.getUIContext(), this.settings, launch, this.tabStore.current().url)
        return
      }
      this.tabStore.navigate(url)
      return
    }
    if (cmd.kind === UiaCmdKind.SCHEME_DOWNLOAD) {
      let pageUa = ''
      try {
        pageUa = this.tabStore.current().controller.getUserAgent()
      } catch (error) {
        pageUa = ''
      }
      const sourceTab = this.tabStore.current()
      this.downloads.requestUrlDownload(cmd.url, '', pageUa, '', sourceTab.id)
      return
    }
    if (cmd.kind === UiaCmdKind.SCHEME_IGNORED) {
      return
    }
    if (cmd.kind === UiaCmdKind.SCHEME_PDF) {
      this.openPdfViewer(cmd.url)
      return
    }
    // 其余 v:// 内部命令（含未知 → CATALOG、NONE → 无动作）统一交给同一分发器，
    // 绝不再把 v://xxx 当网页 URL 塞进标签
    AppStorage.setOrCreate('uia_internal_cmd', url)
    this.handleInternalCmd()
  }

  // file:// 且扩展名 pdf → 内置 PDF 查看器。
  // PDF 查看器接收沙箱文件路径。
  private openPdfViewer(fileUri: string): void {
    const pdfPath = fileUriPath(fileUri)
    if (pdfPath !== '') {
      this.mainNavStack.pushPathByName('pdfViewer', pdfPath, true)
    }
  }

  private setupImmersiveWindow(): void {
    const win = AppStorage.get<window.Window>('mainWindow')
    if (win === undefined) {
      return
    }
    // 窗口背景色同步页面底色：旋转空帧不露白（详见 applyWindowBackgroundColor 注释）。
    // 夜间切换走 settings.addNightListener 统一刷新。
    applyWindowBackgroundColor(win)
    // 基础值由设置决定；若此刻两栏已收起，则按拍板联动一并隐藏
    this.syncSystemBarsForToolbar(this.systemBarsHiddenByToolbar)
    // 系统栏内容明暗跟随工具栏实际背景亮度（夜间态强制白）
    this.syncSystemBarContentColor()
    this.insets.refresh(win)
    // 三键导航贴侧避让：观察 float_navigation_info，旋转（avoidAreaChange）时重跑 adapt 兜底
    const adaptThreeKey = watchThreeKeyNavigation(win)
    try {
      win.on('avoidAreaChange', () => {
        this.insets.refresh(win)
        adaptThreeKey()
      })
    } catch (error) {
      console.error('watch avoidAreaChange failed')
    }
    // 夜间切换后窗口背景随 colorMode 重新解析（page_bg base/dark 两套）
    this.settings.addNightListener(() => {
      applyWindowBackgroundColor(win)
      // 夜间态变化同帧刷新系统栏内容明暗
      this.syncSystemBarContentColor()
    })
  }

  // 系统栏显隐统一入口（状态栏+导航栏整体切换）。仅当期望值变化时才调用窗口接口。
  private applySystemBarsVisible(visible: boolean): void {
    if (visible === this.systemBarsVisible) {
      return
    }
    this.systemBarsVisible = visible
    const win = AppStorage.get<window.Window>('mainWindow')
    if (win === undefined) {
      return
    }
    applyStatusBarVisible(win, visible)
  }

  // 两栏收起联动系统状态栏：收起落定→隐藏，恢复→按状态栏设置与全屏状态显示。
  private syncSystemBarsForToolbar(hidden: boolean): void {
    this.systemBarsHiddenByToolbar = hidden
    const visible = this.settings.showStatusBar && !this.settings.fullScreen && !this.settings.gameMode && !hidden
    this.applySystemBarsVisible(visible)
  }

  onBackPress(): boolean {
    if (ContextMenuState.getInstance().dismissTabMenu()) {
      return true
    }
    // 全屏视频时先退出全屏播放
    if (this.videoOverlay.active) {
      this.videoOverlay.requestExit()
      return true
    }
    if (this.tabStore.current()?.marker.visible) {
      this.tabStore.current().marker.stop()
      return true
    }
    // 翻译面板先关闭
    if (TranslateState.getInstance().visible) {
      TranslateState.getInstance().close()
      return true
    }
    if (this.showMediaList) {
      this.showMediaList = false
      return true
    }
    if (this.showSearch) {
      this.showSearch = false
      return true
    }
    if (this.showAi) {
      // AI 面板优先交给自己的返回键处理（panelBack）
      if (this.aiBackHandler !== null) {
        this.aiBackHandler()
      } else {
        this.showAi = false
      }
      return true
    }
    if (this.showMenu) {
      this.showMenu = false
      return true
    }
    if (this.showTabPanel) {
      this.showTabPanel = false
      return true
    }
    if (this.showFindBar) {
      this.closeFindBar()
      return true
    }
    // 下载确认层：返回时取消并清理登记。
    if (this.downloadConfirm !== null) {
      const info = this.downloadConfirm
      if (info.kind === 'web') {
        this.downloads.cancelPendingDownload(info.guid)
      } else if (info.kind === 'blob') {
        // blob 确认前无传输态
      } else {
        this.downloads.cancelPendingUrlDownload(info.guid)
      }
      this.downloadConfirm = null
      return true
    }
    // 游戏模式：1500ms 内双击退出，首次提示「再按一次返回键退出游戏模式」，第二次关闭
    if (this.settings.gameMode) {
      const now = systemDateTime.getUptime(systemDateTime.TimeType.STARTUP)
      if (this.gameModeBackTime >= 0 && now - this.gameModeBackTime <= 1500) {
        this.setGameMode(false)
      } else {
        this.gameModeBackTime = now
        showViaToast(this.getUIContext(), $r('app.string.press_back_again_exit_game_mode'),
          $r('app.media.uia_menu_game_mode'))
      }
      return true
    }
    const tab = this.tabStore.current()
    // 隐身会话：可后退则后退，多标签关当前标签，否则结束会话
    if (this.tabStore.sessionIncognito) {
      if (this.tabStore.canGoBack(tab)) {
        this.tabStore.goBack(tab)
        return true
      }
      this.tabStore.closeTab(this.tabStore.currentIndex)
      return true
    }
    if (!tab.isHomePage()) {
      // 非主页：可后退则后退（加载中先 stop）；
      // 不可后退且非主页 → 关闭当前标签
      this.tabStore.goBack(tab)
      return true
    }
    // 主页且多标签 → 关当前标签
    if (this.tabStore.tabs.length > 1) {
      this.tabStore.closeTab(this.tabStore.currentIndex)
      return true
    }
    const now = Date.now()
    if (now - this.exitHintTime < EXIT_INTERVAL) {
      // 双击返回显式退出 → 执行退出清除
      emitter.emit({ eventId: EXIT_CLEAR_EVENT_ID }, { data: {} })
      return false
    }
    this.exitHintTime = now
    showViaToast(this.getUIContext(), $r('app.string.press_back_again_exit'), $r('app.media.uia_ic_exit'))
    return true
  }

  // ===== PC 键盘快捷键 =====

  // 宿主按键分发入口（onInterceptKeyEvent / onKeyEvent 双通道共用）
  private handlePcKey(event: KeyEvent): boolean {
    if (event.type !== KeyType.Down) {
      return false
    }
    const ctrl = this.pcModifierDown(event, 'Ctrl')
    const alt = this.pcModifierDown(event, 'Alt')
    const shift = this.pcModifierDown(event, 'Shift')
    return this.dispatchPcKey(event.keyCode, ctrl, alt, shift)
  }

  // KeyEvent.getModifierKeyState（API 12）：查询 Ctrl/Alt/Shift 按下态
  private pcModifierDown(event: KeyEvent, modifier: string): boolean {
    try {
      if (event.getModifierKeyState !== undefined) {
        return event.getModifierKeyState([modifier])
      }
    } catch (error) {
      console.error('getModifierKeyState failed')
    }
    return false
  }

  // 无弹层（无 Fragment 栈）才进入快捷键主流程
  private pcOverlayOpen(): boolean {
    return this.showMenu || this.showSearch || this.showTabPanel || this.showFindBar || this.showAi ||
      this.showMediaList || this.downloadConfirm !== null || this.showReadAloudPanel ||
      this.tabStore.current()?.marker.visible === true || TranslateState.getInstance().visible
  }

  // 主场景：无弹层且未进入设置等二级页
  private pcMainScene(): boolean {
    return !this.pcOverlayOpen() && this.mainNavStack.size() === 0
  }

  // 弹层分支：仅 ESC（keyCode 111）关闭顶层弹层，其余按键放行
  private pcEscape(): void {
    if (this.pcOverlayOpen()) {
      this.pcCloseTopOverlay()
    }
    // ESC：无弹层时消费、无动作
  }

  // 关闭顶层弹层（顺序与 onBackPress 一致）
  private pcCloseTopOverlay(): void {
    if (ContextMenuState.getInstance().dismissTabMenu()) {
      return
    }
    if (this.tabStore.current()?.marker.visible) {
      this.tabStore.current().marker.stop()
      return
    }
    // 翻译面板：栈顶，最先关闭
    if (TranslateState.getInstance().visible) {
      TranslateState.getInstance().close()
      return
    }
    if (this.showMediaList) {
      this.showMediaList = false
      return
    }
    if (this.showSearch) {
      this.showSearch = false
      return
    }
    if (this.showAi) {
      if (this.aiBackHandler !== null) {
        this.aiBackHandler()
      } else {
        this.showAi = false
      }
      return
    }
    if (this.showMenu) {
      this.showMenu = false
      return
    }
    if (this.showTabPanel) {
      this.showTabPanel = false
      return
    }
    if (this.showFindBar) {
      this.closeFindBar()
      return
    }
    if (this.downloadConfirm !== null) {
      const info = this.downloadConfirm
      if (info.kind === 'web') {
        this.downloads.cancelPendingDownload(info.guid)
        } else if (info.kind === 'blob') {
          // blob 确认前无传输态
        } else {
          this.downloads.cancelPendingUrlDownload(info.guid)
        }
      this.downloadConfirm = null
      return
    }
    if (this.showReadAloudPanel) {
      this.showReadAloudPanel = false
    }
  }

  // 主场景 keyCode → 动作一一对应（Ctrl/Alt/F 系全量分支）
  private dispatchPcKey(keyCode: number, ctrl: boolean, alt: boolean, shift: boolean): boolean {
    if (keyCode === KeyCode.KEYCODE_ESCAPE) {
      this.pcEscape()
      return true
    }
    if (this.pcOverlayOpen() || this.mainNavStack.size() > 0) {
      return false
    }
    if (keyCode === KeyCode.KEYCODE_HOME) {
      // Alt+Home → 回主页
      if (alt) {
        this.pcGotoHome()
        return true
      }
      return false
    }
    if (keyCode === KeyCode.KEYCODE_DPAD_LEFT) {
      // Alt+← → 网页后退
      if (alt) {
        this.pcBackward()
        return true
      }
      return false
    }
    if (keyCode === KeyCode.KEYCODE_DPAD_RIGHT) {
      // Alt+→ → 网页前进
      if (alt) {
        this.pcForward()
        return true
      }
      return false
    }
    if (keyCode === KeyCode.KEYCODE_TAB) {
      // Ctrl+Tab → 下一个标签；Ctrl+Shift+Tab → 上一个标签
      if (ctrl) {
        if (shift) {
          this.pcSwitchTab(-1)
        } else {
          this.pcSwitchTab(1)
        }
        return true
      }
      return false
    }
    if (keyCode === KeyCode.KEYCODE_MENU) {
      // 菜单键 → 打开菜单
      this.pcMenu()
      return true
    }
    if (keyCode === KeyCode.KEYCODE_SEARCH) {
      // 搜索键 → 聚焦地址栏
      this.pcFocusAddress()
      return true
    }
    if (keyCode === KeyCode.KEYCODE_F5) {
      // F5 → 刷新
      this.pcRefresh()
      return true
    }
    if (keyCode === KeyCode.KEYCODE_PAGE_UP) {
      // 上翻页
      this.pcPageUp()
      return true
    }
    if (keyCode === KeyCode.KEYCODE_PAGE_DOWN) {
      // 下翻页
      this.pcPageDown()
      return true
    }
    if (ctrl) {
      if (keyCode === KeyCode.KEYCODE_T) {
        // Ctrl+T → 新建标签并聚焦地址
        this.pcNewTab()
        return true
      }
      if (keyCode === KeyCode.KEYCODE_U) {
        // Ctrl+U → 查看源码
        this.pcSource()
        return true
      }
      if (keyCode === KeyCode.KEYCODE_W) {
        // Ctrl+W → 关闭标签
        this.pcCloseTab()
        return true
      }
      if (keyCode === KeyCode.KEYCODE_B) {
        // Ctrl+Shift+B → 书签
        if (shift) {
          this.pcBookmarks()
          return true
        }
        return false
      }
      if (keyCode === KeyCode.KEYCODE_L) {
        // Ctrl+L → 输入网址
        this.pcFocusAddress()
        return true
      }
      if (keyCode === KeyCode.KEYCODE_R) {
        // Ctrl+R → 刷新
        this.pcRefresh()
        return true
      }
      if (keyCode === KeyCode.KEYCODE_D) {
        // Ctrl+D → 添加书签
        this.pcAddBookmark()
        return true
      }
      if (keyCode === KeyCode.KEYCODE_F) {
        // Ctrl+F → 页内查找
        this.pcFind()
        return true
      }
      if (keyCode === KeyCode.KEYCODE_G) {
        // Ctrl+G → 查找下一个；+Shift → 上一个
        if (shift) {
          this.pcFindPrev()
        } else {
          this.pcFindNext()
        }
        return true
      }
      if (keyCode === KeyCode.KEYCODE_H) {
        // Ctrl+H → 历史
        this.pcHistory()
        return true
      }
      if (keyCode === KeyCode.KEYCODE_0) {
        // Ctrl+0 → 切换到最后一个标签
        this.pcTabDigit(0)
        return true
      }
      if (keyCode >= KeyCode.KEYCODE_1 && keyCode <= KeyCode.KEYCODE_9) {
        // Ctrl+1..9 → 切换到第 N 个标签
        this.pcTabDigit(keyCode - KeyCode.KEYCODE_1 + 1)
        return true
      }
      return false
    }
    if (alt && keyCode === KeyCode.KEYCODE_F) {
      // Alt+F → 菜单
      this.pcMenu()
      return true
    }
    return false
  }

  // 新建前台标签（隐身会话内为隐身标签）并打开地址输入
  private pcNewTab(): void {
    if (!this.pcMainScene()) {
      return
    }
    this.tabStore.newTab(this.tabStore.sessionIncognito)
    this.searchInitialText = ''
    this.showSearch = true
  }

  // 关闭当前标签
  private pcCloseTab(): void {
    if (!this.pcMainScene()) {
      return
    }
    this.tabStore.closeTab(this.tabStore.currentIndex)
  }

  // 上/下一个标签（越界回绕）
  private pcSwitchTab(delta: number): void {
    if (!this.pcMainScene()) {
      return
    }
    const count = this.tabStore.tabs.length
    if (count === 0) {
      return
    }
    let target = this.tabStore.currentIndex + delta
    if (target < 0) {
      target = count - 1
    } else if (target >= count) {
      target = 0
    }
    this.tabStore.switchTo(target)
  }

  // 网页后退（可退则退+stop，退到底非主页关标签，实时查询）
  private pcBackward(): void {
    if (!this.pcMainScene()) {
      return
    }
    this.tabStore.goBack(this.tabStore.current())
  }

  // 网页前进（可前进前进+stop，不可前进重开最近关闭标签）
  private pcForward(): void {
    if (!this.pcMainScene()) {
      return
    }
    this.tabStore.goForward(this.tabStore.current())
  }

  // 打开菜单（先发布菜单定位参数供 MenuSheet 取用）
  private pcMenu(): void {
    if (!this.pcMainScene()) {
      return
    }
    this.publishMenuMetrics()
    this.showMenu = true
  }

  // 书签页
  private pcBookmarks(): void {
    if (!this.pcMainScene()) {
      return
    }
    this.openPage('bookmarks')
  }

  // 历史页
  private pcHistory(): void {
    if (!this.pcMainScene()) {
      return
    }
    this.openPage('history')
  }

  // 页内查找（弹层打开则先关闭再开查找）
  private pcFind(): void {
    if (!this.pcMainScene()) {
      return
    }
    this.openFindBar('')
  }

  // 打开查找条：initialText 非空 = 划词预填并立即查找；空 = 恢复上次查找词。
  // 同时淡出 FAB（160ms alpha→0），关闭时浮回。
  private openFindBar(initialText: string): void {
    this.findInitialText = initialText
    this.showFindBar = true
    this.hideFab()
  }

  // 关闭查找条：复位匹配计数、FAB 浮回；页面高亮保留（导航/刷新才消失）
  private closeFindBar(): void {
    this.showFindBar = false
    const tab = this.tabStore.current()
    tab.matchOrdinal = -1
    tab.matchCount = 0
    this.maybeShowFab()
  }

  // 聚焦地址栏（带入当前网址/剪贴板语义同地址栏点击）
  private pcFocusAddress(): void {
    if (!this.pcMainScene()) {
      return
    }
    this.searchInitialText = this.addressTapInitialText()
    this.showSearch = true
  }

  // 刷新当前网页
  private pcRefresh(): void {
    if (!this.pcMainScene()) {
      return
    }
    const tab = this.tabStore.current()
    if (tab.isHomePage()) {
      return
    }
    try {
      tab.controller.refresh()
    } catch (error) {
      console.error('refresh failed')
    }
  }

  // 查看源码（复用工具栏命令实现）
  private pcSource(): void {
    if (!this.pcMainScene()) {
      return
    }
    this.handleToolbarCommand('viewSource')
  }

  // 添加书签（复用工具栏命令实现）
  private pcAddBookmark(): void {
    if (!this.pcMainScene()) {
      return
    }
    this.handleToolbarCommand('addBookmark')
  }

  // 查找下一个
  private pcFindNext(): void {
    if (!this.pcMainScene()) {
      return
    }
    try {
      this.tabStore.current().controller.searchNext(true)
    } catch (error) {
      console.error('searchNext failed')
    }
  }

  // 查找上一个
  private pcFindPrev(): void {
    if (!this.pcMainScene()) {
      return
    }
    try {
      this.tabStore.current().controller.searchNext(false)
    } catch (error) {
      console.error('searchNext failed')
    }
  }

  // 回主页（已在主页则不动作）
  private pcGotoHome(): void {
    if (!this.pcMainScene()) {
      return
    }
    if (!this.tabStore.current().isHomePage()) {
      this.tabStore.gotoHome()
    }
  }

  // 上翻页（0.8 屏动画滚动）
  private pcPageUp(): void {
    if (!this.pcMainScene()) {
      return
    }
    this.scrollCurrentPage(-1)
  }

  // 下翻页
  private pcPageDown(): void {
    if (!this.pcMainScene()) {
      return
    }
    this.scrollCurrentPage(1)
  }

  // Ctrl+数字切换标签（0=最后一个）
  private pcTabDigit(digit: number): void {
    if (!this.pcMainScene()) {
      return
    }
    const count = this.tabStore.tabs.length
    if (count === 0) {
      return
    }
    const target = digit === 0 ? count - 1 : digit - 1
    if (target < count) {
      this.tabStore.switchTo(target)
    }
  }

  // 剪贴板文本经 AppStorage 传递后带入搜索输入框
  private addressTapInitialText(): string {
    const paste = AppStorage.get<string>('uia_paste_url') ?? ''
    if (paste !== '') {
      AppStorage.setOrCreate('uia_paste_url', '')
      return paste
    }
    const tab = this.tabStore.current()
    return tab.isHomePage() ? '' : tab.url
  }

  // ============ 菜单窗口尺寸（供 MenuSheet 取用） ============
  // 菜单宽度 = min(容器短边, 上限)；贴边距布局 1 取 48、其余 80；gravity=LEFT|TOP。
  // 大屏（screenLayout LARGE/XLARGE 且对角线 >= 7 英寸）且非布局 0 时：
  //   宽 = min(短边 - 96dp, 384dp)。
  // 鸿蒙侧等价判据：窗口短边 vp >= 600（UiaDialogCard 同口径的大屏分界）。
  private largeScreenByShortSide(): boolean {
    const shortVp: number = this.windowShortSideVp()
    return shortVp >= 600
  }

  // 应用窗口短边（vp）：分屏/悬浮窗时需要窗口尺寸而非物理屏，
  // 与 computeDialogWidthVp 同口径（AppStorage 的 mainWindow → windowRect，失败退物理屏）
  private windowShortSideVp(): number {
    try {
      let wPx: number = 0
      let hPx: number = 0
      const win = AppStorage.get<window.Window>('mainWindow')
      if (win) {
        const rect = win.getWindowProperties().windowRect
        wPx = rect.width
        hPx = rect.height
      }
      if (wPx <= 0 || hPx <= 0) {
        const d = display.getDefaultDisplaySync()
        wPx = d.width
        hPx = d.height
      }
      const density: number = display.getDefaultDisplaySync().densityPixels
      if (density <= 0 || wPx <= 0) {
        return 360
      }
      const wVp: number = wPx / density
      const hVp: number = hPx / density
      return Math.min(wVp, hVp)
    } catch (error) {
      return 360
    }
  }

  // 应用窗口宽（vp）：查找条等贴右面板的右缘定位基准
  private windowWidthVp(): number {
    try {
      let wPx: number = 0
      const win = AppStorage.get<window.Window>('mainWindow')
      if (win) {
        wPx = win.getWindowProperties().windowRect.width
      }
      if (wPx <= 0) {
        wPx = display.getDefaultDisplaySync().width
      }
      const density: number = display.getDefaultDisplaySync().densityPixels
      return density > 0 && wPx > 0 ? wPx / density : 360
    } catch (error) {
      return 360
    }
  }

  // 应用窗口高（vp）：菜单根高度基准（'uia_menu_root_height_vp' 发布源）
  private windowHeightVp(): number {
    try {
      let hPx: number = 0
      const win = AppStorage.get<window.Window>('mainWindow')
      if (win) {
        hPx = win.getWindowProperties().windowRect.height
      }
      if (hPx <= 0) {
        hPx = display.getDefaultDisplaySync().height
      }
      const density: number = display.getDefaultDisplaySync().densityPixels
      return density > 0 && hPx > 0 ? hPx / density : 800
    } catch (error) {
      return 800
    }
  }

  // 菜单可用边长
  menuAvailableSizeVp(): number {
    const shortVp: number = this.windowShortSideVp()
    if (!this.largeScreenByShortSide() || this.effectiveLayout() === LAYOUT_TRADITIONAL) {
      return shortVp
    }
    return Math.min(shortVp - 96, 384)
  }

  // 贴顶/贴底参数：布局 1 取 48、其余 80 —— 仅决定弹窗贴顶/贴底，不产生任何边距。
  menuSideGapVp(): number {
    return this.effectiveLayout() === LAYOUT_TOOLBAR_TOP ? 48 : 80
  }

  // 打开菜单前把尺寸参数发布给 MenuSheet（MenuSheet 不在本域，取用端由主控接线）：
  //   AppStorage 'uia_menu_size_vp'     : number  菜单可用边长
  //   AppStorage 'uia_menu_side_gap_vp' : number  贴边距
  //   AppStorage 'uia_menu_layout'      : number  有效布局（0/1/2/3）
  private publishMenuMetrics(): void {
    AppStorage.setOrCreate('uia_menu_root_height_vp', this.windowHeightVp())
    AppStorage.setOrCreate('uia_menu_size_vp', this.menuAvailableSizeVp())
    AppStorage.setOrCreate('uia_menu_side_gap_vp', this.menuSideGapVp())
    AppStorage.setOrCreate('uia_menu_layout', this.effectiveLayout())
    // 标签面板由 BELOW(顶栏)/ABOVE(底栏) 规则夹住：
    // 面板贴的是内容区上下沿而非屏幕边缘，故一并发布实测栏高。
    AppStorage.setOrCreate('uia_top_bar_height_vp', this.topBarHeightVp)
    AppStorage.setOrCreate('uia_bottom_bar_height_vp', this.bottomBarHeightVp)
  }

  // 顶/底栏容器统一取色：主页自设背景色直接取自当前主页状态，随主页覆盖层即时显隐；
  // 其余情况取站点底色的动画值，未初始化时回退直接计算值，首帧不起动画。
  private animatedOrComputedBg(): ResourceColor {
    // 透明分支直接返回透明色、不起 240ms 动画
    if (this.barBgThrough()) {
      return Color.Transparent
    }
    const tab = this.tabStore.current()
    // pendingWindow 标签（target=_blank）目标页落定前不按主页呈现自设背景色
    if (tab.isHomeShown() && !tab.pendingWindow && this.settings.homeBgColor !== '') {
      return this.settings.nightBlend(this.settings.homeBgColor)
    }
    if (this.animatedToolbarBg !== '') {
      return this.animatedToolbarBg
    }
    return toolbarBackgroundColor(tab, this.settings)
  }

  // 主页有自定义背景图时底栏容器/搜索工具栏背景全透明，壁纸透出；顶栏容器同口径。
  private barBgThrough(): boolean {
    return homeWallpaperThrough(this.tabStore.current(), this.settings)
  }

  private bottomBg(): ResourceColor {
    // 主页背景图透出时顶栏容器同底栏一样全透明
    if (this.barBgThrough()) {
      return Color.Transparent
    }
    // 主页自设背景色仅在主页即时呈现，离开主页立即恢复默认底色。
    if (this.tabStore.current().isHomeShown() && !this.tabStore.current().pendingWindow
      && this.settings.homeBgColor !== '') {
      // 自设背景色在夜间按夜间混合规则处理。
      return this.settings.nightBlend(this.settings.homeBgColor)
    }
    return $r('app.color.home_bg')
  }

  // 传给搜索浮层的自定义底色：theme-color 适配或主页自设背景生效且为字符串色时返回，否则空串。
  // 夜间强制默认色。
  private toolbarCustomBg(): string {
    if (this.settings.isNightActive()) {
      return ''
    }
    const bg = toolbarBackgroundColor(this.tabStore.current(), this.settings)
    return typeof bg === 'string' ? bg : ''
  }

  // 设备物理方向。
  // display.Orientation: PORTRAIT=0 / LANDSCAPE=1 / PORTRAIT_INVERTED=2 / LANDSCAPE_INVERTED=3
  // 仅 LANDSCAPE(1) 与 LANDSCAPE_INVERTED(3) 为横屏；PC/平板未旋转时是 PORTRAIT，不触发映射。
  private refreshPhysicalOrientation(): void {
    try {
      const o = display.getDefaultDisplaySync().orientation
      this.physicalLandscape = o === display.Orientation.LANDSCAPE
        || o === display.Orientation.LANDSCAPE_INVERTED
    } catch (error) {
      this.physicalLandscape = false
    }
  }

  // 横屏时布局 0→1、3→2（判据为设备物理方向）。
  // ★ 用户拍板的偏离项（2026-11-12，见 AGENTS.md 豁免项 0）：传统布局(0) 禁止做横屏映射。
  //   PC/平板屏幕物理上恒为横向，display.Orientation 永远是 LANDSCAPE，若照映射，
  //   用户选「传统布局」会被静默改写成布局1（地址栏与按钮挤成一行、整条贴顶），设置等于失效。
  private effectiveLayout(): number {
    const layout = this.settings.appLayout
    if (layout === LAYOUT_TRADITIONAL) {
      return LAYOUT_TRADITIONAL
    }
    if (!this.physicalLandscape) {
      return layout
    }
    if (layout === LAYOUT_DOUBLE) {
      return LAYOUT_TOOLBAR_BOTTOM
    }
    return layout
  }

  // ==================== 自动隐藏操作栏 ====================
  // 总开关：fullscreenmode（默认 0）
  //   0=总是显示、1=滑动隐藏/显示、2=点击隐藏/显示
  // 仅布局 1/2（工具栏上/下）支持自动隐藏；传统(0)/双行(3)恒显。
  // 语义：
  //   隐藏进度：0=显示 1=隐藏（初始 0.0）；顶栏 ty=-p*h、底栏 ty=+p*h、
  //   网页容器 ty=h*(1-p)（工具栏在上时贴顶）。
  //   显示态（初始 true）。显示（FAB 点击/回主页/退出游戏模式）；隐藏（模式2）。

  // 滑动手势触发条件：模式 1，或模式 2 且进度<1；且非全屏视频、非游戏模式、无弹层
  private canAutoHideGesture(): boolean {
    const mode = this.settings.toolbarAutoHide
    if (mode !== 1 && !(mode === 2 && this.toolbarAnim.progress < 1)) {
      return false
    }
    return !this.settings.gameMode && !this.videoOverlay.active && !this.showSearch && !this.showMenu &&
      !this.showTabPanel && !this.showAi && !this.showFindBar
  }

  // 拖动开始：取消进行中的结算动画，其后进度完全由手指驱动
  private onToolbarDragStart(): void {
    this.cancelToolbarAnimator()
    this.toolbarAnimRunning = false
  }

  // —— IndexAutoHideHost 桥接（类在文件底部，需要跨 struct 访问）——
  autoHideIsHidden(): boolean {
    // 宿主接口 isHidden 语义 = !显示态
    return !this.toolbarShown
  }

  autoHideOnDragStart(): void {
    this.onToolbarDragStart()
  }

  autoHideOnProgress(f: number): void {
    this.applyToolbarProgress(f)
  }

  autoHideOnSettle(show: boolean): void {
    this.setToolbarsShownAnimated(show)
  }

  autoHideOnCommitImmediate(show: boolean): void {
    this.setToolbarsShownImmediate(show)
  }

  autoHideCanGesture(): boolean {
    return this.canAutoHideGesture()
  }

  autoHideExtentPx(): number {
    return this.getUIContext().vp2px(this.autoHideExtentVp())
  }

  autoHideProgress(): number {
    return this.toolbarAnim.progress
  }

  autoHideSwipeModeOnly(): boolean {
    return this.settings.toolbarAutoHide === 1
  }

  // 隐藏进度钳制到 [0,1]；顶栏 ty=-p*h、底栏 ty=+p*h
  private applyToolbarProgress(f: number): void {
    this.toolbarAnim.progress = Math.max(0, Math.min(1, f))
  }

  // 结算动画驱动器；拖动开始时取消，被取消动画的结束回调不再落定
  private toolbarAnimator: AnimatorResult | null = null

  // 取消进行中的结算动画（先摘回调再取消）
  private cancelToolbarAnimator(): void {
    const animator = this.toolbarAnimator
    if (animator === null) {
      return
    }
    this.toolbarAnimator = null
    animator.onFrame = (): void => {}
    animator.onFinish = (): void => {}
    animator.cancel()
  }

  // 动画到目标进度（ValueAnimator 当前进度→目标），
  //   时长 = |目标-当前| * 180ms，插值器 PathInterpolator(0.2,0.2,0.8,0.8)，
  //   结束落定可见性
  private setToolbarsShownAnimated(show: boolean): void {
    const target = show ? 0 : 1
    const from = this.toolbarAnim.progress
    if (Math.abs(from - target) < 0.001) {
      this.finishToolbarsState(show)
      return
    }
    this.toolbarAnimRunning = true
    const animator = this.getUIContext().createAnimator(
      createLinearAnimatorOptions(Math.max(1, Math.floor(Math.abs(target - from) * 180))))
    this.toolbarAnimator = animator
    animator.onFrame = (t: number): void => {
      this.toolbarAnim.progress = from + (target - from) * BEZIER_0202_CURVE.interpolate(t)
    }
    animator.onFinish = (): void => {
      if (this.toolbarAnimator !== animator) {
        return
      }
      this.toolbarAnimator = null
      this.toolbarAnimRunning = false
      this.finishToolbarsState(show)
    }
    animator.play()
  }

  // 落定位移；显示恢复可见，隐藏后隐藏；显示态落定。FAB 联动：显示→隐藏 FAB，隐藏→浮现 FAB
  private finishToolbarsState(show: boolean): void {
    this.toolbarAnim.progress = show ? 0 : 1
    this.toolbarShown = show
    // 用户拍板联动（刻意偏离）：两栏收起→隐藏系统栏，恢复→还原，
    // 避免网页铺满后与常显状态栏重叠。
    this.syncSystemBarsForToolbar(!show)
    if (show) {
      this.hideFab()
    } else {
      this.maybeShowFab()
    }
  }

  // 拖动中越界：立即落定，无动画
  private setToolbarsShownImmediate(show: boolean): void {
    this.cancelToolbarAnimator()
    this.toolbarAnimRunning = false
    this.finishToolbarsState(show)
  }

  // 显示工具栏。
  //   调用点：FAB 点击、主页动作
  showToolbarsForPage(): void {
    if (this.settings.toolbarAutoHide === 0) {
      return
    }
    if (!this.toolbarShown || this.toolbarAnim.progress > 0) {
      this.setToolbarsShownAnimated(true)
    }
  }

  private setGameMode(on: boolean): void {
    this.gameModeBackTime = -1
    this.autoHideGesture.reset()
    this.settings.setGameMode(on)
    this.setToolbarsShownImmediate(!on)
    showViaToast(this.getUIContext(), on ? $r('app.string.game_mode_toast_on') : $r('app.string.game_mode_toast_off'),
      $r('app.media.uia_menu_game_mode'))
  }

  // 隐藏落定后浮现 FAB——
  //   闸：游戏模式/已显/非点击模式/工具栏已显示 直接返回；
  //   首次创建（尺寸 42dp、内边距 10dp、白圆背景），随后
  //   alpha 0→1 / translation 32dp→0，160ms（减速插值器）
  private maybeShowFab(): void {
    if (this.settings.toolbarAutoHide !== 2 || this.settings.gameMode
      || this.fabShown || this.toolbarShown) {
      return
    }
    this.fabShown = true
    this.fabVisible = true
    this.getUIContext().animateTo({ duration: 160, curve: DECELERATE_CURVE }, () => {
      this.fabAlpha = 1
      this.fabOffsetX = 0
      this.fabOffsetY = 0
    })
  }

  // 悬浮球常驻开关——开启时非主页始终显示（点击显示工具栏、四向动作、长按拖动吸附）
  private fabBallActive(): boolean {
    return this.settings.fabEnabled && !this.settings.gameMode
      && !this.tabStore.current().isHomeShown()
  }

  // 显示工具栏时 FAB 淡出（alpha→0 位移-32dp 160ms 后隐藏）
  private hideFab(): void {
    if (!this.fabShown) {
      return
    }
    this.fabShown = false
    this.getUIContext().animateTo({
      duration: 160,
      curve: DECELERATE_CURVE,
      onFinish: (): void => {
        this.fabVisible = false
      }
    }, () => {
      this.fabAlpha = 0
      this.fabOffsetX = -this.getUIContext().vp2px(32)
      this.fabOffsetY = -this.getUIContext().vp2px(32)
    })
  }

  private onFabFling(dir: number): void {
    const action = dir === 1 ? this.settings.fableftaction : dir === 2 ? this.settings.fabrightaction :
      dir === 4 ? this.settings.fabupaction : dir === 8 ? this.settings.fabdownaction : this.settings.fabmiddleaction
    this.runShortcut(action)
  }

  // 长按动作全集：
  // 0=无 1=刷新 2=回顶部 3=到底部 4=输入网址 5=新建标签 6=添加书签 7=书签 8=历史
  // 9=关闭标签 10=上一标签 11=下一标签 12=网页后退 13=网页前进 14=页内查找 15=翻译
  // 16=关闭所有 17=上翻页 18=下翻页 19=保存网页 20=源码 23=标签面板 24=朗读
  // 25=阅读模式 26=设置 27=复制标签页 28=下载 29=AI 30=书签对话框
  private runShortcut(key: number, tab: TabItem = this.tabStore.current()): void {
    switch (key) {
      case 1:
        try {
          tab.controller.refresh()
        } catch (error) {
          console.error('long press refresh failed')
        }
        break
      case 2:
      case 3:
        try {
          const pos = key === 2 ? '0' : 'document.body.scrollHeight'
          tab.controller.runJavaScript(`window.scrollTo(0, ${pos})`)
        } catch (error) {
          console.error('long press scroll failed')
        }
        break
      case 4:
        this.searchInitialText = tab.isHomePage() ? '' : tab.url
        this.showSearch = true
        break
      case 5:
        this.tabStore.newTab(this.tabStore.sessionIncognito)
        break
      case 6:
        this.handleToolbarCommand('addBookmark')
        break
      case 7:
        // 动作 7 = 打开**书签管理页**（不是对话框）；动作 8 = 历史页。
        // 动作文案：case7 =「打开书签」、case8 =「历史」。
        this.openPage('bookmarks')
        break
      case 30:
        // 动作 30 = 书签**快捷选择对话框**（文案「打开书签对话框」），
        // 点书签后在当前标签打开。
        // 不是跳书签管理页，也不是「添加书签」。
        this.openBookmarkDialog()
        break
      case 8:
        this.openPage('history')
        break
      case 9: {
        const targetIndex: number = this.tabStore.tabs.findIndex((item: TabItem): boolean => item.id === tab.id)
        if (targetIndex >= 0) {
          this.tabStore.closeTab(targetIndex)
        }
        break
      }
      case 10:
        this.tabStore.stepTab(-1)
        break
      case 11:
        this.tabStore.stepTab(1)
        break
      case 12:
        this.tabStore.goBack(tab)
        break
      case 13:
        this.tabStore.goForward(tab)
        break
      case 14:
        this.handleToolbarCommand('find')
        break
      case 15:
        this.handleToolbarCommand('translate')
        break
      case 16:
        this.tabStore.closeAll()
        break
      case 17:
      case 18:
        try {
          const dir = key === 17 ? '-' : ''
          tab.controller.runJavaScript(`window.scrollBy(0, ${dir}window.innerHeight)`)
        } catch (error) {
          console.error('long press page scroll failed')
        }
        break
      case 19:
        this.handleToolbarCommand('savePage')
        break
      case 20:
        this.handleToolbarCommand('viewSource')
        break
      case 23:
        this.toggleShortcutTabs()
        break
      case 24:
        this.handleToolbarCommand('tts')
        break
      case 25:
        this.handleToolbarCommand('reader')
        break
      case 26:
        this.handleToolbarCommand('settings')
        break
      case 27: {
        const targetIndex: number = this.tabStore.tabs.findIndex((item: TabItem): boolean => item.id === tab.id)
        if (targetIndex >= 0) {
          this.tabStore.duplicateTab(targetIndex)
        }
        break
      }
      case 28:
        this.handleToolbarCommand('downloads')
        break
      case 29:
        this.handleToolbarCommand('ai')
        break
      default:
        break
    }
  }

  private toggleShortcutTabs(): void {
    if (this.showTabPanel) {
      this.showTabPanel = false
      this.maybeShowFab()
      return
    }
    this.publishMenuMetrics()
    this.showTabPanel = true
  }

  // ============ FAB 触摸三段语义 ============
  // DOWN：300ms 定时器进入自由拖动态（长按→自由拖动，alpha 0.5 + 震动）
  // MOVE：自由拖动态 → 自由拖动 translation 跟手；否则单轴 0.75 增益限幅拖动，
  //       拖出方向超 30dp 记方向位（1左/2右/4上/8下）并换图标
  // UP：  自由拖动态 → 吸附九宫回位（位置持久化）；
  //       拖出方向 → 动作键；<300ms 未动 → 显示工具栏
  private fabLongPressTimer: number = -1
  private fabTouchDownTime: number = 0
  private fabTouchStartX: number = 0
  private fabTouchStartY: number = 0
  // 自由拖动基准（绝对坐标，vp）：DOWN 时由锚定基准换算
  private fabAbsBaseX: number = 0
  private fabAbsBaseY: number = 0

  // 非长按态的单轴限幅拖动。返回 translation [x, y]（相对锚点位）
  private fabClampedDrag(dx: number, dy: number): number[] {
    // 方向锁：首次超 6dp 锁定横/竖
    if (this.fabAxisLock === 0) {
      if (Math.abs(dx) > 6 || Math.abs(dy) > 6) {
        this.fabAxisLock = Math.abs(dx) > Math.abs(dy) ? 3 : 12
      } else {
        return [0, 0]
      }
    }
    if ((this.fabAxisLock & 3) !== 0) {
      // 单侧限位：贴左不允许负位移、贴右不允许正位移
      const allowLeft = !this.fabAlignLeft
      const allowRight = !this.fabAlignRight
      const scaled = dx * 0.75
      let tx = this.fabDragBaseX + scaled
      if (!allowLeft) {
        tx = Math.max(0, tx)
      }
      if (!allowRight) {
        tx = Math.min(0, tx)
      }
      return [tx, 0]
    }
    const allowUp = !this.fabAlignTop
    const allowDown = !this.fabAlignBottom
    const scaledY = dy * 0.75
    let ty = this.fabDragBaseY + scaledY
    if (!allowUp) {
      ty = Math.max(0, ty)
    }
    if (!allowDown) {
      ty = Math.min(0, ty)
    }
    return [0, ty]
  }

  private fabAxisLock: number = 0

  private handleFabTouch(action: number, x: number, y: number): void {
    // action 0=down 1=up 2=move 3=cancel；x/y 为窗口坐标（windowX/windowY，vp），
    // 不随 FAB 自身 translate 漂移，保证拖动增量稳定。
    if (action === 0) {
      this.fabTouchDownTime = Date.now()
      this.fabTouchStartX = x
      this.fabTouchStartY = y
      this.fabLastTouchX = x
      this.fabLastTouchY = y
      this.fabAxisLock = 0
      this.fabDragBaseX = 0
      this.fabDragBaseY = 0
      this.fabDirFlag = 0
      this.fabFreeDrag = false
      this.fabAlpha = 1
      // 300ms 后进入自由拖动
      this.fabLongPressTimer = setTimeout(() => {
        this.fabFreeDrag = true
        this.fabAlpha = 0.5
      }, 300)
      return
    }
    if (action === 2) {
      const dx = x - this.fabTouchStartX
      const dy = y - this.fabTouchStartY
      if (this.fabFreeDrag) {
        // 自由拖动：translation 跟手（无增益，直接累加 raw 差值）
        this.fabOffsetX = this.fabOffsetX + (x - this.fabLastTouchX)
        this.fabOffsetY = this.fabOffsetY + (y - this.fabLastTouchY)
      } else {
        const t = this.fabClampedDrag(dx, dy)
        this.fabOffsetX = t[0]
        this.fabOffsetY = t[1]
        // 单轴位移超 30dp 记方向位
        if (Math.abs(this.fabOffsetX) > 30) {
          this.fabDirFlag = this.fabOffsetX <= 0 ? 1 : 2
        } else if (Math.abs(this.fabOffsetY) > 30) {
          this.fabDirFlag = this.fabOffsetY <= 0 ? 4 : 8
        } else {
          this.fabDirFlag = 0
        }
      }
      this.fabLastTouchX = x
      this.fabLastTouchY = y
      return
    }
    // UP / CANCEL
    if (this.fabLongPressTimer >= 0) {
      clearTimeout(this.fabLongPressTimer)
      this.fabLongPressTimer = -1
    }
    if (action === 3) {
      // CANCEL：复位半透明态
      this.fabFreeDrag = false
      this.fabAlpha = 1
      this.fabOffsetX = 0
      this.fabOffsetY = 0
      return
    }
    const elapsed = Date.now() - this.fabTouchDownTime
    if (this.fabFreeDrag) {
      // 长按自由拖动松手：吸附九宫 + fab(int) 持久化 + 回位
      this.fabFreeDrag = false
      this.fabAlpha = 1
      this.snapFabToGrid()
    } else if (this.fabDirFlag !== 0) {
      // 快速拖出方向：b(dir) 执行五方向动作键，图标复位 c(0)
      this.onFabFling(this.fabDirFlag)
      this.fabDirFlag = 0
      this.fabOffsetX = 0
      this.fabOffsetY = 0
    } else if (elapsed < 300) {
      this.onFabFling(0)
      this.fabOffsetX = 0
      this.fabOffsetY = 0
    } else {
      // 长按未拖动：回位
      this.fabOffsetX = 0
      this.fabOffsetY = 0
    }
  }

  private fabLastTouchX: number = 0
  private fabLastTouchY: number = 0
  @Local fabDirFlag: number = 0

  // 吸附：x 三分（左/中/右）、y 下 1/4 分界（上/中/下），
  // 结果写回设置 fab(int)，位置按 Gravity 重排
  private snapFabToGrid(): void {
    // 取 FAB 中心点（把当前 translation 加到锚定基准上，换算为屏幕三分判定）
    const parentW = this.fabParentW()
    const parentH = this.fabParentH()
    if (parentW <= 0 || parentH <= 0) {
      this.fabOffsetX = 0
      this.fabOffsetY = 0
      return
    }
    const size = this.fabSize
    const margin = this.fabMargin
    // 当前中心（锚定基准 + translation）
    const baseCenterX = this.fabAlignLeft ? margin + size / 2 : parentW - margin - size / 2
    const baseCenterY = this.fabAlignTop ? margin + size / 2 : parentH - margin - size / 2
    const cx = baseCenterX + this.fabOffsetX
    const cy = baseCenterY + this.fabOffsetY
    // 三分判定：x < w/3 → 左、x > 2w/3 → 右；y ≥ 3h/4-margin → 底、
    // y ≥ h/2 → 中、否则顶。命中后写 fab(int)，按 Gravity 重排
    let gravityX = 0
    if (cx < parentW / 3) {
      gravityX = 3
    } else if (cx > parentW / 3 * 2) {
      gravityX = 5
    } else {
      gravityX = 1
    }
    let gravityY = 0
    if (cy >= parentH / 4 * 3 - margin) {
      gravityY = 80
    } else if (cy >= parentH / 2) {
      gravityY = 16
    } else {
      gravityY = 16
      // 顶部三分无独立重力（16=TOP），中带与顶带同落 TOP
    }
    const newGravity = gravityX | gravityY
    this.settings.setFab(newGravity)
    this.initFabPosition()
    this.fabOffsetX = 0
    this.fabOffsetY = 0
  }

  // 无自动隐藏时网页容器用贴顶/贴底规则夹在两栏之间。
  // 布局 0/1：顶侧让位实测顶栏高；
  // 布局 2/3（工具栏在下/双行）：顶栏高 0，网页顶边从状态栏下沿开始，
  //   状态栏隐藏（菜单「全屏」或收起联动）时 insets 顶值归 0，网页顶到屏幕边。
  // 游戏模式/全屏视频时双栏隐藏，两值均归零。
  private webTopPadding(): number {
    if (this.settings.gameMode || this.videoOverlay.active) {
      return 0
    }
    const layout = this.effectiveLayout()
    if (layout === LAYOUT_TRADITIONAL || layout === LAYOUT_TOOLBAR_TOP) {
      return this.settings.toolbarAutoHide !== 0 ? 0 : this.topBarHeightVp
    }
    return this.effectiveInsetTop()
  }

  private webBottomPadding(): number {
    if (this.settings.toolbarAutoHide !== 0
      || this.settings.gameMode || this.videoOverlay.active) {
      return 0
    }
    return this.bottomBarHeightVp
  }

  // 网页容器位移：工具栏隐藏进度驱动（仅自动隐藏模式生效）。
  private webViewportTranslate(): number {
    if (this.settings.toolbarAutoHide === 0
      || this.settings.gameMode || this.videoOverlay.active
      || this.effectiveLayout() === LAYOUT_TOOLBAR_BOTTOM
      || this.effectiveLayout() === LAYOUT_DOUBLE) {
      return 0
    }
    return this.topBarHeightVp * (1 - this.toolbarAnim.progress)
  }

  private fabParentW(): number {
    const ctx = this.getUIContext().getHostContext()
    if (ctx === undefined) {
      return 0
    }
    const d = display.getDefaultDisplaySync()
    return d.width / d.densityPixels
  }

  private fabParentH(): number {
    const ctx = this.getUIContext().getHostContext()
    if (ctx === undefined) {
      return 0
    }
    const d = display.getDefaultDisplaySync()
    return d.height / d.densityPixels
  }

  // 系统栏隐藏后 decor 不再为状态栏留白，顶栏自然贴屏幕顶端。
  // 两种隐藏来源：菜单「全屏」设置，或用户拍板的「两栏收起联动」。
  // 若系统栏已隐藏却仍按 insets 留白，就会出现顶部空白与网页重叠的观感。
  private effectiveInsetTop(): number {
    return (this.settings.fullScreen || !this.systemBarsVisible) ? 0 : this.insets.top
  }

  private effectiveInsetBottom(): number {
    return (this.settings.fullScreen || !this.systemBarsVisible) ? 0 : this.insets.bottom
  }

  // 悬浮钮本体（42dp、内边距 10dp、白圆、图标五态）。
  // 摆放由外层全屏容器 align 决定；本体内只做两件事：
  //  默认态挂 36dp margin，拖动态用 translate 跟手位移。
  @Builder
  FabButton() {
    Stack() {
      Image(this.fabDirFlag === 0 ? $r('app.media.uia_ic_menu') : $r('app.media.uia_fab_arrow_back'))
        .width(22)
        .height(22)
        .fillColor('#61000000')
        .rotate({
          angle: this.fabDirFlag === 2 ? 180 : (this.fabDirFlag === 4 ? 90 : (this.fabDirFlag === 8 ? -90 : 0))
        })
    }
    .width(this.fabSize)
    .height(this.fabSize)
    .padding(10)
    .borderRadius(this.fabSize / 2)
    .backgroundColor('#FFFFFF')
    .shadow({ radius: 12, color: 'rgba(0,0,0,0.26)', offsetY: 2 })
    .opacity(this.fabAlpha)
    .accessibilityText($r('app.string.orig_it'))
    .margin({
      left: this.fabFreeDrag ? 0 : (this.fabAlignLeft ? this.fabMargin : 0),
      right: this.fabFreeDrag ? 0 : (this.fabAlignRight ? this.fabMargin : 0),
      top: this.fabFreeDrag ? 0 : (this.fabAlignTop ? this.fabMargin : 0),
      bottom: this.fabFreeDrag ? 0 : (this.fabAlignBottom ? this.fabMargin : 0)
    })
    // 拖动位移：相对原 gravity 位置的增量（窗口坐标算出的 offset）
    .translate({ x: this.fabFreeDrag ? this.fabOffsetX : 0, y: this.fabFreeDrag ? this.fabOffsetY : 0 })
    .onTouch((event: TouchEvent) => {
      this.onFabTouchEvent(event)
    })
  }

  private onFabTouchEvent(event: TouchEvent): void {
    // 用窗口坐标（windowX/windowY，vp）：组件 translate/position 后局部 x/y
    // 会随组件漂移形成反馈误差，窗口坐标恒定。
    const t = event.touches[0]
    const px = t.windowX
    const py = t.windowY
    if (event.type === TouchType.Down) {
      // 由当前 gravity 摆放换算为绝对坐标（Ga 的 margin 36dp）
      const w = this.fabParentW()
      const h = this.fabParentH()
      const size = this.fabSize
      const m = this.fabMargin
      if (this.fabCenterH) {
        this.fabAbsBaseX = (w - size) / 2
      } else if (this.fabAlignLeft) {
        this.fabAbsBaseX = m
      } else {
        this.fabAbsBaseX = w - m - size
      }
      if (this.fabCenterV) {
        this.fabAbsBaseY = (h - size) / 2
      } else if (this.fabAlignTop) {
        this.fabAbsBaseY = m
      } else {
        this.fabAbsBaseY = h - m - size
      }
      this.handleFabTouch(0, px, py)
    } else if (event.type === TouchType.Move) {
      this.handleFabTouch(2, px, py)
    } else if (event.type === TouchType.Up) {
      this.handleFabTouch(1, px, py)
    } else if (event.type === TouchType.Cancel) {
      this.handleFabTouch(3, px, py)
    }
  }

  @Builder
  TopBarArea() {
    // 顶栏 translationY = -p * height（p=1 全隐藏）
    if (this.effectiveLayout() === LAYOUT_TRADITIONAL) {
      Column() {
        AddressBar({
          tab: this.tabStore.current(),
          style: 'plain',
          onAddressTap: () => {
            // 主页地址栏保留，点击进搜索且不带文本
            this.searchInitialText = this.addressTapInitialText()
            this.showSearch = true
          },
          onOpenMedia: (urls: string[]) => {
            this.mediaList = urls
            this.showMediaList = true
          },
          onSiteInfo: () => {
            this.openPage('siteSettings')
          },
          onReader: (): void => { this.toggleReader() },
          onReaderCss: (): void => { this.openPage('readerCss') },
          onScan: () => {
            this.startScan()
          },
          // 面板打开时点左图标先关面板并拦截本次点击
          onTryClosePanels: (): boolean => this.closeTopPanelsForLeftIcon()
        })
      }
      // 标题栏上沿 = 状态栏下沿：padding 恰好一个状态栏高，既不重叠也无间隙
      .padding({ top: this.effectiveInsetTop() })
      .backgroundColor(this.bottomBg())
      .translate({ y: -this.topBarTranslate() })
      .onAreaChange((_old: Area, newArea: Area) => {
        this.topBarHeightVp = Number(newArea.height)
      })
    } else if (this.effectiveLayout() === LAYOUT_TOOLBAR_TOP) {
      Column() {
        this.ChromeToolbar(true)
      }
      // 同上：padding = 状态栏高，标题栏贴状态栏下沿
      .padding({ top: this.effectiveInsetTop() })
      .backgroundColor(this.animatedOrComputedBg())
      // 顶栏位移 = -p * height
      .translate({ y: -this.topBarTranslate() })
      .onAreaChange((_old: Area, newArea: Area) => {
        this.topBarHeightVp = Number(newArea.height)
      })
    } else if (this.effectiveLayout() === LAYOUT_TOOLBAR_BOTTOM
      || this.effectiveLayout() === LAYOUT_DOUBLE) {
      // 顶栏高 0，顶部仅剩状态栏高度的色带：与底栏取同一动画底色
      // （theme-color 适配渐变、壁纸贯穿时透明透出壁纸、默认色），
      // 状态栏隐藏时高度随 insets 顶值归 0 自然消失。
      // 纯视觉层：不拦截触摸、不参与栏高测量。
      Column()
        .width('100%')
        .height(this.effectiveInsetTop())
        .backgroundColor(this.animatedOrComputedBg())
        .hitTestBehavior(HitTestMode.None)
    }
  }

  // 进度条是否挂在顶栏下沿：布局 0（传统）/1（工具栏在上）顶栏内有地址栏或工具栏
  private progressAnchoredToTop(): boolean {
    const layout = this.effectiveLayout()
    return layout === LAYOUT_TRADITIONAL || layout === LAYOUT_TOOLBAR_TOP
  }

  // 顶栏位移量 = 隐藏进度 × 顶栏实测高（ty=-p*h）
  private topBarTranslate(): number {
    if (this.toolbarAnim.progress <= 0) {
      return 0
    }
    const h = this.topBarHeightVp > 0 ? this.topBarHeightVp : (48 + this.effectiveInsetTop())
    return h * this.toolbarAnim.progress
  }

  // 底栏位移量 = 隐藏进度 × 底栏实测高（ty=+p*h）
  private bottomBarTranslate(): number {
    if (this.toolbarAnim.progress <= 0) {
      return 0
    }
    const h = this.bottomBarHeightVp > 0 ? this.bottomBarHeightVp : 48
    return h * this.toolbarAnim.progress
  }

  // 竖滑宿主 barExtentPx()：vp 转 px 供手势状态机使用
  private autoHideExtentVp(): number {
    return Math.max(
      this.topBarHeightVp > 0 ? this.topBarHeightVp : 48 + this.effectiveInsetTop(),
      this.bottomBarHeightVp > 0 ? this.bottomBarHeightVp : 48)
  }

  @Builder
  BottomBarArea() {
    // 窗口全屏布局、系统导航栏透明，背景铺到导航条下，
    // 仅交互组件用 insets.bottom 避让。故底栏容器自身必须有底色，
    // 否则 padding 出来的导航条那一段没有背景（背景缺肉）。
    // 搜索工具栏是独立子视图，贴底栏上沿
    // 悬浮在网页之上、底栏正上方 —— 所有布局都在底部区域，不随顶栏收放。
    if (this.effectiveLayout() === LAYOUT_TOOLBAR_TOP) {
      Column() {
        // 布局1：底栏高 0，搜索工具栏贴屏幕最底（工程在下方垫
        // 导航条避让条，随之贴垫条顶）
        SearchToolbar({
          tab: this.tabStore.current(),
          onOpenSettings: () => {
            this.openPage('settingsSearch')
          }
        })
      }
      // 与底栏容器同帧的动画底色，不透出网页；此处与下方避让条取同一 animatedOrComputedBg
      .backgroundColor(this.animatedOrComputedBg())
      Column()
        .height(6 + this.effectiveInsetBottom())
        .backgroundColor(this.animatedOrComputedBg())
    } else if (this.effectiveLayout() === LAYOUT_TOOLBAR_BOTTOM) {
      Column() {
        SearchToolbar({
          tab: this.tabStore.current(),
          onOpenSettings: () => {
            this.openPage('settingsSearch')
          }
        })
        this.ChromeToolbar(true)
      }
      .padding({ bottom: this.effectiveInsetBottom() })
      .backgroundColor(this.animatedOrComputedBg())
      // 底栏位移 = +p * height
      .translate({ y: this.bottomBarTranslate() })
      .onAreaChange((_old: Area, newArea: Area) => {
        this.bottomBarHeightVp = Number(newArea.height)
      })
    } else if (this.effectiveLayout() === LAYOUT_DOUBLE) {
      Column() {
        SearchToolbar({
          tab: this.tabStore.current(),
          onOpenSettings: () => {
            this.openPage('settingsSearch')
          }
        })
        // 主页地址栏保留，点击进搜索不带文本
        AddressBar({
          tab: this.tabStore.current(),
          style: 'pill',
          onAddressTap: () => {
            this.searchInitialText = this.addressTapInitialText()
            this.showSearch = true
          },
          onOpenMedia: (urls: string[]) => {
            this.mediaList = urls
            this.showMediaList = true
          },
          onSiteInfo: () => {
            this.openPage('siteSettings')
          },
          onReader: (): void => { this.toggleReader() },
          onReaderCss: (): void => { this.openPage('readerCss') },
          onScan: () => {
            this.startScan()
          },
          // 面板打开时点左图标先关面板并拦截本次点击
          onTryClosePanels: (): boolean => this.closeTopPanelsForLeftIcon()
        })
        this.ChromeToolbar(false)
      }
      .padding({ bottom: this.effectiveInsetBottom() })
      .backgroundColor(this.animatedOrComputedBg())
      // 双行布局：地址栏+工具栏整块，ty=+p*h
      .translate({ y: this.bottomBarTranslate() })
      .onAreaChange((_old: Area, newArea: Area) => {
        this.bottomBarHeightVp = Number(newArea.height)
      })
    } else {
      Column() {
        SearchToolbar({
          tab: this.tabStore.current(),
          onOpenSettings: () => {
            this.openPage('settingsSearch')
          }
        })
        this.ChromeToolbar(false)
      }
      .padding({ bottom: this.effectiveInsetBottom() })
      .backgroundColor(this.animatedOrComputedBg())
      // 传统布局：工具栏在底栏容器（高 = tabbar 36dp + 工具栏
      // 48dp），ty=+p*h —— 与顶栏地址栏同步收放
      .translate({ y: this.bottomBarTranslate() })
      .onAreaChange((_old: Area, newArea: Area) => {
        this.bottomBarHeightVp = Number(newArea.height)
      })
    }
  }

  @Builder
  ChromeToolbar(embedAddress: boolean) {
    Toolbar({
      tab: this.tabStore.current(),
      embedAddress: embedAddress,
      onTryCloseTabPanel: (): boolean => {
        if (!this.showTabPanel) {
          return false
        }
        this.showTabPanel = false
        this.maybeShowFab()
        return true
      },
      longPressAction: (key: number) => {
        this.runShortcut(key)
      },
      onSiteInfoLong: () => {
        this.openPage('siteSettings')
      },
      onReaderCss: (): void => { this.openPage('readerCss') },
      onTryClosePanels: (): boolean => this.closeTopPanelsForLeftIcon(),
      onBack: () => {
        // 可后退则后退（加载中先 stop），否则非主页 → 关当前标签。
        // 每次点击实时查询可后退态，不读页面开始/结束更新的缓存值。
        this.tabStore.goBack(this.tabStore.current())
      },
      onForward: () => {
        // 可前进则前进，否则重开最近关闭的标签
        this.tabStore.goForward(this.tabStore.current())
      },
      onHome: () => {
        if (!this.tabStore.current().isHomePage()) {
          this.tabStore.gotoHome()
        } else {
          // 主页点击主页键 → 恢复操作栏
          this.showToolbarsForPage()
        }
      },
      onTabs: () => {
        this.toggleShortcutTabs()
      },
      onMenu: () => {
        // 菜单打开前按可用宽高与贴边距计算窗口参数
        this.publishMenuMetrics()
        this.showMenu = true
      },
      onAddressTap: () => {
        this.searchInitialText = this.tabStore.current().isHomePage() ? '' : this.tabStore.current().url
        this.showSearch = true
      },
      onOpenMedia: (urls: string[]) => {
        this.mediaList = urls
        this.showMediaList = true
      },
      // 动作中需要页面级能力的项
      onCommand: (cmd: string) => {
        this.handleToolbarCommand(cmd)
      }
    })
  }

  // FAB 位置 **只** 由 gravity 规则 + 四边 margin 决定，从不使用绝对坐标。
  //   FAB 尺寸 42dp；四边 margin 36dp。
  //   (gravity&3)==3 → 贴左；(gravity&5)==5 → 贴右；
  //   否则水平居中 + 四边 margin
  //   (gravity&80)==80 → 贴底；否则垂直居中
  // 设置默认 fab=80 → 右下角。
  private initFabPosition(): void {
    const gravity = this.settings.fab
    this.fabMargin = 36
    this.fabSize = 42
    const left = (gravity & 3) === 3
    const right = (gravity & 5) === 5
    const bottom = (gravity & 80) === 80
    // 非 LEFT 且非 RIGHT 时是水平居中；非 BOTTOM 时垂直居中
    this.fabAlignLeft = left
    this.fabAlignRight = right
    this.fabAlignTop = !bottom
    this.fabAlignBottom = bottom
    this.fabCenterH = !left && !right
    this.fabCenterV = !bottom
  }

  // 页内翻译按搜索引擎分流——
  //   引擎 id == -1（谷歌）→ element.js；否则 translate.js client.edge。
  // 二者均先过网络 URL 判定（失败 toast），成功后 toast「稍等片刻…」。
  private autoPageTranslate(tab: TabItem): void {
    if (!tab.url.startsWith('http://') && !tab.url.startsWith('https://')) {
      showViaToastOptions(this.getUIContext(), {
        message: $r('app.string.mark_ad_http_only')})
      return
    }
    try {
      tab.controller.runJavaScript(buildAutoPageTranslateJs(this.settings.engineKey))
      showViaToastOptions(this.getUIContext(), {
        message: $r('app.string.translate_wait')})
    } catch (error) {
      console.error('inject page translate failed')
    }
  }

  // 关闭全部标签的居中确认框——确认后从末页往前逐个关闭全部标签。
  private confirmCloseAllTabs(): void {
    const count = this.tabStore.tabs.length
    if (count <= 1) {
      return
    }
    showViaConfirm(this.getUIContext(), {
      title: $r('app.string.close_all_tabs_title'),
      message: $r('app.string.close_all_tabs_message'),
      primaryButton: {
        value: $r('app.string.close_all_tabs_confirm'),
        action: () => {
          this.tabStore.closeAll()
        }
      },
      secondaryButton: {
        value: $r('app.string.cancel'),
        action: () => {
        }
      },
      cancel: () => {
      }
    })
  }

  private handleToolbarCommand(cmd: string, tab: TabItem = this.tabStore.current()): void {
    switch (cmd) {
      case 'addBookmark':
        if (!tab.isHomePage() && tab.url !== '') {
          this.db.addBookmark(tab.title, tab.url).then(() => {
            showViaToastOptions(this.getUIContext(), { message: $r('app.string.bookmark_added') })
          })
        }
        break
      case 'find':
        this.openFindBar('')
        break
      case 'findNext':
        this.pcFindNext()
        break
      case 'findPrev':
        this.pcFindPrev()
        break
      case 'inputUrl':
        // 先恢复被自动隐藏的工具栏，再打开网址输入（带当前网址预填）。
        this.showToolbarsForPage()
        this.searchInitialText = this.tabStore.current().isHomePage() ? '' : this.tabStore.current().url
        this.showSearch = true
        break
      case 'closeAllTabs':
        // 确认框后才关闭全部
        this.confirmCloseAllTabs()
        break
      case 'translate':
        // 按当前搜索引擎分流页内翻译
        //   （谷歌 element.js / 其余 translate.js client.edge），完成后 toast「稍等片刻…」
        this.autoPageTranslate(tab)
        break
      case 'savePage':
        this.showSavePageDialog()
        break
      case 'viewSource': {
        // URL 为空 → toast；否则落盘快照并插到当前标签之后
        const sourceContext = this.getUIContext().getHostContext() as common.UIAbilityContext
        if (sourceContext === undefined) {
          break
        }
        const opened: boolean = ViewSource.open(sourceContext, tab, this.tabStore)
        if (!opened) {
          showViaToastOptions(this.getUIContext(), {
            message: $r('app.string.view_source_http_only')})
        }
        break
      }
      case 'tts':
        this.startReadAloud()
        break
      case 'reader':
        this.toggleReader()
        break
      case 'settings':
        this.openPage('settingsGeneral')
        break
      case 'downloads':
        this.openPage('downloads')
        break
      case 'ai':
        this.openAi()
        break
      default:
        break
    }
  }

  build() {
    // 根布局：全屏容器，网页铺满，
    // 顶栏/底栏悬浮其上，用 translationY 收放 —— 网页不位移，隐藏时自然扩到全屏。
    Stack() {
      // 主页和设置共用一张全窗壁纸，出入设置栈时保留已解码的图像。
      if (this.barBgThrough() || (this.showSettingsBackground() &&
        (this.settings.homeBgImage !== '' || this.homeCssBackgroundUrl() !== ''))) {
        Image(this.settings.startupWallpaper.current(this.settings.homeBgImage) ?? this.homeBackgroundImageUrl())
          .syncLoad(this.settings.startupWallpaper.current(this.settings.homeBgImage) !== undefined)
          .onDisAppear(() => this.settings.startupWallpaper.clear())
          .width('100%')
          .height('100%')
          .objectFit(ImageFit.Cover)
          // 标签面板弹出时壁纸一并 30px 模糊。
          .blur(this.showTabPanel && this.settings.isBlurEffect() ? this.getUIContext().px2vp(30) : 0)
          .hitTestBehavior(HitTestMode.None)
        // 只模糊设置页覆盖的区域，左侧露出的壁纸保持主页效果。
        if (this.showSettingsBackground() && this.settings.isBlurEffect()) {
          Column()
            .width('100%')
            .height('100%')
            .backdropBlur(30)
            .translate({ x: this.homeWidthVp - this.settingsBackgroundWidth() })
            .hitTestBehavior(HitTestMode.None)
        }
      }
      // 纯色底和壁纸遮罩都贴着滑动边界揭示，转场完成时已经覆盖整个主页。
      if (this.barBgThrough() || this.homeBackColorActive()) {
        Column()
          .width('100%')
          .height('100%')
          .backgroundColor(this.barBgThrough() ? `#${wallpaperAlpha(this.settings)}000000` : this.homeBackColor())
          .translate({ x: -this.settingsBackgroundWidth() })
          .hitTestBehavior(HitTestMode.None)
      }
      Navigation(this.mainNavStack) {
        Stack() {
          if (this.ready) {
          Tabs({ index: this.tabStore.currentIndex, controller: this.tabsController }) {
            ForEach(this.tabStore.tabs, (tab: TabItem) => {
              TabContent() {
                Stack() {
                  TabWeb({
                    tab: tab,
                    // Web 获焦时按键先经宿主处理
                    onPcKey: (event: KeyEvent): boolean => this.handlePcKey(event),
                    // 页面加载/标题落定时确保 FAB 在场
                    onPageSettle: (): void => this.maybeShowFab(),
                    // 网页进度 → 顶部加载进度条
                    onLoadProgress: (webProgress: number): void => this.onTabLoadProgress(tab, webProgress),
                    // 网页 theme-color 落定 → 系统栏/工具栏配色刷新
                    onPageThemeColor: (): void => this.onTabThemeColorSettled(),
                    onReaderReady: (): void => { this.onReaderReady(tab) },
                    // 长按菜单「定制菜单」等条目跳转设置页
                    onOpenPage: (page: string): void => {
                      this.openPage(page)
                    },
                    // 划词菜单「查找」→ 打开查找条预填划词文本
                    onFindInPage: (text: string): void => {
                      this.openFindBar(text)
                    },
                    // 触摸事件全量喂竖滑状态机（action 0=down 1=up 2=move 3=cancel）
                    onAutoHideTouch: (action: number, x: number, y: number): void => {
                      if (action === 0 && this.insets.gestureBottom > 0 &&
                        y >= this.windowHeightVp() - this.insets.gestureBottom) {
                        this.autoHideGesture.reset()
                        return
                      }
                      this.autoHideGesture.onTouch(action, x, y)
                    }
                  })
                  // 主页内容是同一 WebView 内加载的主页文档（file:// 生成页）。
                  // 覆盖层只承载主页收藏的长按菜单、编辑对话框与收藏管理弹层，自身不接收触摸。
                  // 新建窗口标签目标页落定前不按主页呈现（pendingWindow 的空 URL 标签不放覆盖层）。
                  // 空白页主页（homepageMode=2）无主页文档。
                  if (tab.isHomePage() && !tab.pendingWindow && this.settings.homepageMode !== 2) {
                    HomeFavHost({
                      ownerKey: `tab_${tab.id}`,
                      // 长按收藏菜单「定制菜单」跳转设置页
                      onOpenPage: (page: string): void => {
                        this.openPage(page)
                      }
                    })
                  }
                }
              }
              .onWillHide((): void => tab.marker.stop())
            }, (tab: TabItem) => `${tab.id}_${tab.webGeneration}`)
          }
          .scrollable(false)
          .barHeight(0)
          // 标签切换无滑动补间，
          // 故将 Tabs 内置切换动画时长置 0，避免引入多余过渡。
          .animationDuration(0)
          .width('100%')
          .height('100%')
          // 网页容器视口不能与顶栏重叠，否则网页内 position:fixed 的常驻头部会被
          // 浏览器地址栏盖住。
          //  · 未开自动隐藏：网页容器夹在两栏之间 → padding 等价。
          //  · 开自动隐藏：全屏布局，translationY=顶栏高×(1-p)：
          //    显示态让出顶栏、隐藏态铺满。
          // 游戏模式 / 全屏视频（双栏隐藏）时无栏可让位，内缩归零。
          .padding({ top: this.webTopPadding(), bottom: this.webBottomPadding() })
          .translate({ y: this.webViewportTranslate() })
          // 标签面板弹出时网页层叠加 30px 模糊，
          // 与压暗层 alpha 同帧（160ms）；关闭时撤掉。模糊半径 30f 为 px，故转 vp。
          .blur(this.showTabPanel && this.settings.isBlurEffect() ? this.getUIContext().px2vp(30) : 0)
          }

          // 压暗层按结构放回 TabPanel 内部：
          //   它和面板是同一父节点的兄弟（先加入 → 在面板下方），
          //   放在 Index 会与面板分属两层，点击先被全屏的面板容器接管，够不到压暗层。

          if (this.showTabPanel) {
            TabPanel({
              onClose: () => {
                this.showTabPanel = false
                this.maybeShowFab()
              }
            })
              .transition(TransitionEffect.asymmetric(
                TransitionEffect.OPACITY.animation({ duration: 160, curve: ACCELERATE_CURVE })
                  .combine(TransitionEffect.translate({ y: this.effectiveLayout() === LAYOUT_TOOLBAR_TOP
                    ? -this.getUIContext().px2vp(120) : this.getUIContext().px2vp(120) })
                    .animation({ duration: 160, curve: ACCELERATE_CURVE })),
                TransitionEffect.OPACITY.animation({ duration: 160, curve: ACCELERATE_CURVE })
                  .combine(TransitionEffect.translate({ y: this.effectiveLayout() === LAYOUT_TOOLBAR_TOP
                    ? -this.getUIContext().px2vp(120) : this.getUIContext().px2vp(120) })
                    .animation({ duration: 160, curve: ACCELERATE_CURVE }))))
          }

          // 顶栏（贴顶）与底栏（贴底）是各自锚定边的兄弟视图——
          // 用全屏包裹容器分别贴顶/贴底（不能靠 Stack 全局 alignContent，
          // 传统布局两栏同现会叠到同一边）。
          // 包裹容器自身 HitTestMode.None：空白区不拦截触摸、不阻塞子节点，
          // 网页/主页照常收到手势与点击。
          // 工具栏随主页内容做视差位移。
          if (!this.settings.gameMode && !this.videoOverlay.active) {
            Column() {
              this.TopBarArea()
            }
            .width('100%')
            .height('100%')
            .justifyContent(FlexAlign.Start)
            .hitTestBehavior(HitTestMode.None)
          }
          if (!this.settings.gameMode && !this.videoOverlay.active) {
            Column() {
              this.BottomBarArea()
            }
            .width('100%')
            .height('100%')
            .justifyContent(FlexAlign.End)
            .hitTestBehavior(HitTestMode.None)
          }
        }
        .width('100%')
        .height(LayoutPolicy.matchParent)
        // 网页和工具栏从窗口顶边开始布局，由各自的内边距处理状态栏避让。
        .ignoreLayoutSafeArea([LayoutSafeAreaType.SYSTEM], [LayoutSafeAreaEdge.TOP])
        .translate({ x: this.settingsSwipeReveal.revealHome ? this.settingsSwipeReveal.homeX : this.homeSlideX })
        .clipShape(this.settingsSwipeReveal.homeClip)
        .visibility(this.homeContentVisible || this.settingsSwipeReveal.revealHome ? Visibility.Visible : Visibility.None)
      }
      .width('100%')
      .height('100%')
      // 导航背景延伸到状态栏下方。
      .expandSafeArea([SafeAreaType.SYSTEM], [SafeAreaEdge.TOP])
      // 主页（背景图或背景色）在下方的全屏底层绘制，此层透明透出
      .backgroundColor(this.settingsSwipeReveal.revealHome
        || this.showSettingsBackground()
        || (!this.isSettingsStackActive() && (this.barBgThrough() || this.homeBackColorActive()))
        ? Color.Transparent : $r('app.color.page_bg'))
      .hideTitleBar(true)
      .mode(NavigationMode.Stack)
      .customNavContentTransition((_from: NavContentInfo, _to: NavContentInfo, operation: NavigationOperation) => {
        return this.settingsSwipeReveal.transition(operation, (success: boolean): void => {
          if (success) {
            this.settingsStackVisible = this.mainNavStack.getAllPathName()
              .some((name: string): boolean => name.startsWith('settings'))
            if (this.settingsSwipeReveal.revealHome) {
              this.homeSlideGen++
              this.homeSlideX = 0
              this.homeContentVisible = true
            }
          }
        })
      })

      // 使用全局标题栏的页面在此处渲染，设置页的标题栏位于各自的目的页内。
      WithTheme({ colorMode: this.pageBar.colorMode }) {
        AppBarHeader({ transparentBackground: !this.pageBar.closeButton && this.showSettingsBackground() })
          .position({ x: 0, y: 0 })
      }

      if (this.loadBarVisible) {
        // 进度条：#59C2E5 → #A687E0 渐变，高 3dp、圆角 2dp，底色透明。
        // 显隐、透明度、进度值由进度状态机驱动（到满值后淡出再隐藏）。
        // 进度条锚点：布局 0（传统）/1（工具栏在上）顶栏有子视图 → 顶栏下沿；
        // 布局 2（工具栏在下）/3（双行）顶栏无子视图 → 底栏上沿（窗口高 - 底栏实测高）。
        // 收起位移 = p * 所属栏高：布局 0/1 随顶栏上移，布局 2/3 随底栏下移。
        // 工具栏收起落定后（进度 = 1）位移归零、锚点失效，进度条回到屏幕最顶端。
        Stack({ alignContent: Alignment.Start }) {
          Column()
            .width(`${this.loadBarValue}%`)
            .height('100%')
            .linearGradient(PROGRESS_GRADIENT)
        }
          .width('100%')
          .height(3)
          .borderRadius(2)
          .clip(true)
          .opacity(this.loadBarAlpha)
          .position({ x: 0, y: this.toolbarAnim.progress >= 1 ? 0 : (this.progressAnchoredToTop()
            ? (this.topBarHeightVp > 0 ? this.topBarHeightVp : (48 + this.effectiveInsetTop()))
            : (this.windowHeightVp() - this.bottomBarHeightVp)) })
          .translate({ y: this.toolbarAnim.progress >= 1 ? 0 : (this.progressAnchoredToTop()
            ? -this.topBarTranslate() : this.bottomBarTranslate()) })
      }

      // 模式2（点击隐藏）隐藏后的悬浮钮——
      // 尺寸 42dp、内边距 10dp、白圆底、阴影 12dp。
      // 触摸三段：短按<300ms=显示工具栏；快拖出方向=五方向动作键；
      // 长按 300ms（alpha 0.5）=自由拖动，松手吸附九宫并持久化 fab(int)。
      // 摆放：默认态 **只用** align + 四边 margin 36dp，绝不用 position
      // （position 传 undefined 会被当 0 → 飞到左上角，这就是之前「点不到」的原因）；
      // 仅自由拖动态才切 position 绝对定位。
      // 图标五态：默认菜单，拖出方向换箭头并旋转
      // （左 0° / 右 180° / 上 90° / 下 -90°）。
      if (this.fabVisible || this.fabBallActive()) {
        // 定位完全由这个包裹容器承担：
        // 拖动态容器全屏 + position 绝对；默认态容器全屏 + align 四象限，
        // 内部 FAB 只挂 36dp margin。
        // @Builder 返回 void 无法链式挂属性，故属性一律写在容器上。
        Stack() {
          this.FabButton()
        }
        .width('100%')
        .height('100%')
        .align(this.fabCenterH
          ? (this.fabAlignBottom ? Alignment.Bottom : Alignment.Top)
          : (this.fabAlignRight
            ? (this.fabAlignBottom ? Alignment.BottomEnd : Alignment.TopEnd)
            : (this.fabAlignBottom ? Alignment.BottomStart : Alignment.TopStart)))
        .hitTestBehavior(this.fabFreeDrag ? HitTestMode.Default : HitTestMode.None)
      }

      if (this.showSearch) {
        // 搜索面板：根容器本身就是压暗层
        // （#40808080），点击空白处关闭。
        // 输入行贴顶/贴底，全宽 edge-to-edge；
        // 建议列表是独立兄弟视图，不是合并的卡片。
        Column()
          .width('100%')
          .height('100%')
          .backgroundColor('#40808080')
          // 进场淡入 240ms 线性、关闭时淡出 240ms 线性，底层内容全程不动。
          // ArkUI 的 .transition(effect) 未用 asymmetric 时，同一 effect 同时作用于出现/消失，
          // 且 fadeInTransition 的 OPACITY 在消失时自动反向为 1→0，故无需另写 asymmetric。
          .transition(fadeInTransition())
          .onClick(() => {
            this.showSearch = false
          })
        Column() {
          SearchOverlay({
            initialText: this.searchInitialText,
            // 布局 2/3 输入条贴底
            barAtTop: this.effectiveLayout() !== LAYOUT_TOOLBAR_BOTTOM
              && this.effectiveLayout() !== LAYOUT_DOUBLE,
            // 工具栏当前背景色（theme-color 适配）；等于默认色时传空串，
            // 面板据此反色并复用背景色
            toolbarBg: this.toolbarCustomBg(),
            nightActive: this.settings.isNightActive(),
            themeEpoch: this.settings.colorEpoch,
            onClose: () => {
              this.showSearch = false
            },
            // 地址栏输入的内部命令走与外部深链同一分发管线
            onOpenCommand: (url: string): void => {
              this.openExternalLink(url)
            }
          })
        }
        .width('100%')
        .height('100%')
        .justifyContent(this.effectiveLayout() === LAYOUT_TOOLBAR_BOTTOM || this.effectiveLayout() === LAYOUT_DOUBLE
          ? FlexAlign.End : FlexAlign.Start)
        .padding(this.effectiveLayout() === LAYOUT_TOOLBAR_BOTTOM || this.effectiveLayout() === LAYOUT_DOUBLE
          ? { bottom: this.effectiveInsetBottom() } : { top: this.effectiveInsetTop() })
        // 空白区域点击穿透到下方压暗层（关闭）；面板自身 Default 拦截，避免点输入框时误关
        .hitTestBehavior(HitTestMode.None)
        // 同上：整块搜索面板随进场动画淡入（alpha 240ms 线性）
        .transition(fadeInTransition())
      }
      if (this.showOpenHarmonyScanner) {
        OpenHarmonyQrScanner({
          context: this.getUIContext().getHostContext() as common.UIAbilityContext,
          onResult: (scanned: string): void => {
            this.showOpenHarmonyScanner = false
            const target = resolveScanTarget(scanned, this.settings.engineKey,
              this.settings.activeEngineTemplate())
            if (target !== '') {
              this.tabStore.navigate(target)
            }
          },
          onClose: (): void => {
            this.showOpenHarmonyScanner = false
          }
        })
          .width('100%')
          .height('100%')
          .zIndex(40)
      }
      if (this.showMenu) {
        MenuSheet({
          onClose: () => {
            this.showMenu = false
          },
          onOpenHarmonyScan: (): void => {
            // 菜单已判定系统扫码不可用时直接弹自建取景器，不再绕回 startScan 重试一遍
            this.showOpenHarmonyScanner = true
          },
          onOpenPage: (page: string) => {
            this.showMenu = false
            this.openPage(page)
          },
          onFindInPage: () => {
            this.openFindBar('')
          },
          onFreeSelect: (): void => {
            // 当前页进入自由复制模式
            try {
              this.tabStore.current().controller.runJavaScript(freeSelectArmJs()).catch(() => {
              })
            } catch (error) {
              console.error('start free select failed')
            }
          },
          onShare: () => {
            this.shareCurrentPage()
          },
          onSavePage: () => {
            this.showSavePageDialog()
          },
          onOpenMedia: (urls: string[]) => {
            this.mediaList = urls
            this.showMediaList = true
          },
          onOpenAi: () => {
            this.openAi()
          },
          onOpenReader: () => {
            this.toggleReader()
          },
          onToggleGameMode: (): void => { this.setGameMode(!this.settings.gameMode) },
          onReadAloud: () => {
            this.startReadAloud()
          },
          // 菜单长按书签请求打开书签快捷选择对话框（承载在本页）
          onOpenBookmarkDialog: () => {
            this.openBookmarkDialog()
          },
          // 书签快捷选择对话框选中书签 → 由**当前标签**打开。
          // 该回调已不使用（对话框承载统一收敛到 Index 的 showBookmarkPicker 块），
          // 保留仅为 MenuSheet 侧接口完整性。
          onOpenUrlInNewTab: (url: string) => {
            this.navigateFromBookmarkPicker(url)
          }
        })
      }
      // 书签快捷选择对话框：工具栏动作 30 入口
      if (this.showBookmarkPicker) {
        Stack({ alignContent: Alignment.Center }) {
          BookmarkPickerDialog({
            onManage: (folder: number, title: string): void => {
              this.showBookmarkPicker = false
              this.openBookmarksAtFolder(folder, title)
            },
            onPickUrl: (url: string): void => {
              this.showBookmarkPicker = false
              this.navigateFromBookmarkPicker(url)
            },
            onDismiss: (): void => {
              this.showBookmarkPicker = false
            }
          })
        }
        .width('100%')
        .height('100%')
        .backgroundColor('rgba(0,0,0,0.4)')
        .transition(dimTransition(240))
        .onClick(() => {
          this.showBookmarkPicker = false
        })
      }
      if (this.showFindBar) {
        // 查找条全宽锚定内容区：布局 1（顶栏置顶）贴顶，其余贴底；
        // 百分比定位不依赖窗口/屏幕数值，自由窗口、分屏、悬浮窗下均不越界。
        FindBar({
          tab: this.tabStore.current(),
          initialText: this.findInitialText,
          anchoredTop: this.effectiveLayout() === LAYOUT_TOOLBAR_TOP,
          onClose: () => {
            this.closeFindBar()
          }
        })
          .position(this.effectiveLayout() === LAYOUT_TOOLBAR_TOP ? { x: 0, y: 0 } : { x: 0, y: '100%' })
          .markAnchor(this.effectiveLayout() === LAYOUT_TOOLBAR_TOP ? { y: 0 } : { y: '100%' })
      }
      if (this.showAi) {
        Column()
          .width('100%')
          .height('100%')
          .backgroundColor('#33000000')
          .transition(dimTransition(160))
          .onClick(() => {
            this.showAi = false
          })
        Column() {
          AiPanel({
            initAttachment: this.aiAttachment,
            initThreadId: this.aiInitThreadId,
            onClose: () => {
              this.showAi = false
            },
            onOpenSettings: () => {
              this.showAi = false
              this.openPage('aiSettings')
            },
            onOpenWebLink: (url: string) => {
              this.showAi = false
              this.tabStore.navigate(url)
            },
            registerBack: (handler: () => boolean) => {
              this.aiBackHandler = handler
            }
          })
            .width(this.isLandscape ? Math.min(440, this.aiWindowLongSide() / 2) : '100%')
            .height(this.isLandscape ? '100%' : this.aiWindowLongSide() / 9 * 5)
            .backgroundColor($r('app.color.page_bg'))
            .padding(this.isLandscape || this.effectiveLayout() === LAYOUT_TOOLBAR_TOP
              ? { top: this.effectiveInsetTop() } : { bottom: this.effectiveInsetBottom() })
            .hitTestBehavior(HitTestMode.Default)
            .transition(this.effectiveLayout() === LAYOUT_TOOLBAR_TOP
              ? menuTransitionTop(this.getUIContext()) : menuTransition(this.getUIContext()))
        }
        .width('100%')
        .height('100%')
        .justifyContent(this.effectiveLayout() === LAYOUT_TOOLBAR_TOP ? FlexAlign.Start : FlexAlign.End)
        .alignItems(this.isLandscape ? HorizontalAlign.End : HorizontalAlign.Start)
        .hitTestBehavior(HitTestMode.Transparent)
      }
      if (this.showMediaList) {
        MediaListPage({
          mediaUrls: this.mediaList,
          onClose: () => {
            this.showMediaList = false
          }
        })
      }
      if (this.downloadConfirm !== null) {
        DownloadConfirmOverlay({
          info: this.downloadConfirm,
          findSourceTab: (id: number): TabItem | null => this.sourceTabById(id),
          onStarted: () => {
            const ctx = this.getUIContext().getHostContext()
            if (ctx !== undefined) {
              this.showSnackbar(
                '正在开始下载…',
                '查看',
                (): void => {
                  this.openPage('downloads')
                },
                $r('app.media.uia_ic_downloader')
              )
            }
          },
          onDone: () => {
            const info = this.downloadConfirm
            if (info !== null && info.kind === 'web') {
              this.downloads.cancelPendingDownload(info.guid)
            } else if (info !== null && info.kind === 'url') {
              this.downloads.cancelPendingUrlDownload(info.guid)
            }
            this.downloadConfirm = null
          }
        })
      }
      // 朗读悬浮控件（贴左边缘、可纵向拖拽）
      if (this.readAloudFloatVisible) {
        ReadAloudFloat({
          playing: this.readAloudPlaying,
          onAction: (action: number) => {
            this.onReadAloudAction(action)
          }
        })
      }

      // 朗读面板（min(4/5W,450)×min(4/5H,600) 弹窗）
      if (this.showReadAloudPanel) {
        ReadAloudPanel({
          onClose: () => {
            this.showReadAloudPanel = false
          },
          onSpeedChanged: (speed: number) => {
            this.readAloudController.getEngine().setSpeed(speed)
          }
        })
      }

      // 划词翻译浮层
      TranslatePanel()

      // 翻译菜单弹窗（菜单长按/长按翻译键；CSP 回落时仅 3 项）
      TranslateMenuDialog()

      // 自由复制底部面板
      FreeSelectPanel()

      // 标记广告操作面板
      if (this.ready && this.tabStore.current()) {
        MarkerPanel({ state: this.tabStore.current().marker })
      }

      if (this.snackbarText !== '') {
        Column() {
          Row() {
            if (this.snackbarIcon !== null) {
              UiaIcon({ icon: this.snackbarIcon, iconSize: 22, iconColor: '#FFFFFF' })
                .margin({ right: 4 })
            }
            Text(this.snackbarText)
              .fontSize(14)
              .fontColor('#FFFFFF')
              .padding({ left: 4, right: 4, top: 14, bottom: 14 })
              .constraintSize({ maxWidth: 360 })
              .flexShrink(1)
              .maxLines(1)
              .textOverflow({ overflow: TextOverflow.Ellipsis })
          if (this.snackbarActionText !== '') {
            Text(this.snackbarActionText)
              .fontSize(14)
              .fontWeight(FontWeight.Bold)
              .fontColor($r('app.color.accent'))
              .padding(8)
              .textAlign(TextAlign.Center)
              .textCase(TextCase.UpperCase)
              .constraintSize({ minWidth: 56, maxWidth: 200 })
              .flexShrink(0)
              .onTouch((event: TouchEvent) => {
                if (event.type === TouchType.Down) {
                  this.snackbarActionPressed = true
                } else if (event.type === TouchType.Up || event.type === TouchType.Cancel) {
                  this.snackbarActionPressed = false
                }
                return false
              })
              .onClick(() => {
                const cb = this.snackbarCallback
                this.snackbarText = ''
                this.snackbarActionText = ''
                this.snackbarIcon = null
                this.snackbarCallback = null
                if (this.snackbarTimer >= 0) {
                  clearTimeout(this.snackbarTimer)
                  this.snackbarTimer = -1
                }
                if (cb !== null) {
                  cb()
                }
              })
          }
        }
        .width('auto')
        .constraintSize({ maxWidth: 360 })
        .padding({ left: 16, right: 16 })
        .backgroundColor('#CC1E1E1E')
        .borderRadius(30)
        .margin({ left: 16, right: 16, top: 16, bottom: 120 + this.effectiveInsetBottom() })
          // Snackbar 进场 alpha 0→1 与 translationY 20→0 同播，180ms 减速插值
          .transition(TransitionEffect.OPACITY.animation({ duration: 180, curve: DECELERATE_CURVE })
            .combine(TransitionEffect.translate({ y: 20 })
              .animation({ duration: 180, curve: DECELERATE_CURVE })))
      }
        .width('100%')
        .height('100%')
        .justifyContent(FlexAlign.End)
        .alignItems(HorizontalAlign.Center)
        .hitTestBehavior(HitTestMode.Transparent)
      }

      // 自定义视图（全屏视频容器）：置于内容之上、整窗夜间滤镜之下
      VideoPlayerOverlay()

      // 触点锚定菜单：根层最上方，独立于 Web 视口与工具栏层叠
      WithTheme({ colorMode: this.pageBar.colorMode }) {
        ContextMenuPopup()
      }

      if (this.settingsSwipeReveal.active) {
        Column()
          .width('100%')
          .height('100%')
          .expandSafeArea([SafeAreaType.SYSTEM], [SafeAreaEdge.TOP])
          .backgroundColor(Color.Black)
          .opacity(SWIPE_BACK_DIM * (1 - this.settingsSwipeReveal.progress))
          .position({ x: 0, y: 0 })
          .translate({ x: this.homeWidthVp * (this.settingsSwipeReveal.progress - 1) })
          .hitTestBehavior(HitTestMode.None)
      }
    }
    .onAreaChange((_old: Area, area: Area) => {
      this.homeWidthVp = Number(area.width)
    })
    .width('100%')
    .height('100%')
    // 横屏沉浸式下三键贴侧时整窗右侧避让（键区宽，其余形态为 0）
    .padding({ right: this.insets.right })
    // 无获焦组件时按键经根节点分发
    .onKeyEvent((event: KeyEvent): boolean => this.handlePcKey(event))
    // 快捷键组合键窗口级响应（Web 获焦/无获焦场景兜底，动作经 pc* 门控一致）
    .keyboardShortcut('t', [ModifierKey.CTRL], (): void => this.pcNewTab())
    .keyboardShortcut('w', [ModifierKey.CTRL], (): void => this.pcCloseTab())
    .keyboardShortcut('l', [ModifierKey.CTRL], (): void => this.pcFocusAddress())
    .keyboardShortcut('h', [ModifierKey.CTRL], (): void => this.pcHistory())
    .keyboardShortcut('u', [ModifierKey.CTRL], (): void => this.pcSource())
    .keyboardShortcut('d', [ModifierKey.CTRL], (): void => this.pcAddBookmark())
    .keyboardShortcut('f', [ModifierKey.CTRL], (): void => this.pcFind())
    .keyboardShortcut('f', [ModifierKey.ALT], (): void => this.pcMenu())
    .keyboardShortcut('b', [ModifierKey.CTRL, ModifierKey.SHIFT], (): void => this.pcBookmarks())
    .keyboardShortcut('r', [ModifierKey.CTRL], (): void => this.pcRefresh())
    .keyboardShortcut('g', [ModifierKey.CTRL], (): void => this.pcFindNext())
    .keyboardShortcut('g', [ModifierKey.CTRL, ModifierKey.SHIFT], (): void => this.pcFindPrev())
    .keyboardShortcut(FunctionKey.F5, [], (): void => this.pcRefresh())
    .keyboardShortcut(FunctionKey.ESC, [], (): void => this.pcEscape())
    .keyboardShortcut('1', [ModifierKey.CTRL], (): void => this.pcTabDigit(1))
    .keyboardShortcut('2', [ModifierKey.CTRL], (): void => this.pcTabDigit(2))
    .keyboardShortcut('3', [ModifierKey.CTRL], (): void => this.pcTabDigit(3))
    .keyboardShortcut('4', [ModifierKey.CTRL], (): void => this.pcTabDigit(4))
    .keyboardShortcut('5', [ModifierKey.CTRL], (): void => this.pcTabDigit(5))
    .keyboardShortcut('6', [ModifierKey.CTRL], (): void => this.pcTabDigit(6))
    .keyboardShortcut('7', [ModifierKey.CTRL], (): void => this.pcTabDigit(7))
    .keyboardShortcut('8', [ModifierKey.CTRL], (): void => this.pcTabDigit(8))
    .keyboardShortcut('9', [ModifierKey.CTRL], (): void => this.pcTabDigit(9))
    .keyboardShortcut('0', [ModifierKey.CTRL], (): void => this.pcTabDigit(0))
  }

  private isCurrentReaderDocument(tab: TabItem, version: number, url: string): boolean {
    return tab === this.tabStore.current() && tab.readerDocumentVersion === version && tab.url === url
  }

  private async onReaderReady(tab: TabItem): Promise<void> {
    const version = tab.readerDocumentVersion
    const url = tab.url
    if (!this.isCurrentReaderDocument(tab, version, url) || this.readerActions.get(tab.id) === version) {
      return
    }
    const state = await Reader.checkState(tab)
    if (!this.isCurrentReaderDocument(tab, version, url) || this.readerActions.get(tab.id) === version) {
      return
    }
    if (state === READER_STATE_AVAILABLE && !tab.readerActive) {
      emitter.emit({ eventId: 30001 }, { data: { tabId: tab.id } })
    } else if (state === READER_STATE_AUTO_ENTER) {
      await this.toggleReader(true)
    } else if (state === READER_STATE_IN_READER && !tab.readerActive) {
      tab.readerActive = true
      await this.onReaderAppearanceChange()
    }
  }

  private updateReaderColor(tab: TabItem, theme: number): void {
    const effective = readerThemeHex(theme)
    ThemeColorCache.getInstance().put(tab.url, effective)
    tab.themeColor = effective
    if (tab === this.tabStore.current()) {
      this.syncSystemBarContentColor()
    }
  }

  private async toggleReader(autoEnter: boolean = false): Promise<void> {
    const tab = this.tabStore.current()
    const url = tab.url
    const version = tab.readerDocumentVersion
    if (tab.isHomePage() || !Reader.supportsUrl(url)) {
      showViaToastOptions(this.getUIContext(), { message: $r('app.string.view_source_http_only') })
      return
    }
    if (!this.settings.siteJavaScriptEnabled(hostOf(url))) {
      showViaToastOptions(this.getUIContext(), { message: $r('app.string.read_aloud_js_disabled') })
      return
    }
    if (this.readerActions.get(tab.id) === version) {
      return
    }
    this.readerActions.set(tab.id, version)
    try {
      const inReader = autoEnter ? false : await Reader.isInReader(tab)
      if (!this.isCurrentReaderDocument(tab, version, url)) {
        return
      }
      if (inReader) {
        if (await Reader.exitReader(tab) && tab.readerDocumentVersion === version && tab.url === url) {
          tab.readerActive = false
          ThemeColorCache.getInstance().remove(url)
          tab.themeColor = ''
          if (tab === this.tabStore.current()) {
            this.syncSystemBarContentColor()
            showViaToast(this.getUIContext(), $r('app.string.reader_toast_off'), $r('app.media.uia_skin_ic_reader'))
          }
        }
        return
      }
      if (!autoEnter) {
        await Reader.injectReaderScripts(tab)
        if (!this.isCurrentReaderDocument(tab, version, url)) {
          return
        }
      }
      const theme = READER_THEME_COLORS[this.settings.readerTheme] ?? 0
      const entered = await Reader.enterReader(tab, theme, this.settings.readerFontSize, this.settings.readerCustomCss)
      if (tab.readerDocumentVersion !== version || tab.url !== url) {
        return
      }
      if (entered) {
        tab.readerActive = true
        this.updateReaderColor(tab, theme)
      }
      if (tab === this.tabStore.current()) {
        if (entered) {
          showViaToast(this.getUIContext(), $r('app.string.reader_toast_on'), $r('app.media.uia_skin_ic_reader'))
        } else {
          showViaToastOptions(this.getUIContext(), { message: $r('app.string.reader_page_not_loaded') })
        }
      }
    } finally {
      if (this.readerActions.get(tab.id) === version) {
        this.readerActions.delete(tab.id)
      }
    }
  }

  private openPage(page: string): void {
    const before: string = this.mainNavStack.getAllPathName().join(',')
    Logger.info('SettingsRoute', `open page=${page} before=${before}`)
    if (page.startsWith('settings') && !this.isSettingsStackActive()) {
      this.settings.refreshSettingsBackgroundVisible()
    }
    this.mainNavStack.pushPathByName(page, '', true)
    Logger.info('SettingsRoute', `push requested page=${page} after=${this.mainNavStack.getAllPathName().join(',')}`)
  }

  private isSettingsStackActive(): boolean {
    return this.settingsStackVisible
  }

  private showSettingsBackground(): boolean {
    return this.isSettingsStackActive() && this.settings.isShowSettingsBackground()
  }

  private settingsBackgroundWidth(): number {
    if (!this.showSettingsBackground()) {
      return 0
    }
    return this.settingsSwipeReveal.revealHome
      ? this.homeWidthVp * (1 - this.settingsSwipeReveal.progress) : this.homeWidthVp
  }

  private homeCssBackgroundUrl(): string {
    return parseHomeCss(this.settings.customCss).urlValue(['body', 'html', '#content'])
  }

  // 主页底色：主页标签的 WebView 透明，背景色由外壳在其下方绘制。
  // 窗口待定标签目标页落定前、空白页主页不绘制；有背景图时透明露出壁纸
  private homeBackColorActive(): boolean {
    const tab = this.tabStore.current()
    return tab.isHomeShown() && !tab.pendingWindow && this.settings.homepageMode !== 2 &&
      !homeWallpaperThrough(tab, this.settings)
  }

  private homeBackColor(): ResourceColor {
    if (this.settings.homeBgColor !== '') {
      // 自设背景色在夜间按夜间混合规则处理
      return this.settings.nightBlend(this.settings.homeBgColor)
    }
    return $r('app.color.home_bg')
  }

  private homeBackgroundImageUrl(): string {
    const path = this.settings.homeBgImage !== '' ? this.settings.homeBgImage : this.homeCssBackgroundUrl()
    return path.startsWith('file://') ? path : `file://${path}`
  }

  // 背景图遮罩 alpha：不透明度 0-100 → 00-FF（与 HomePage 同式）
  // 书签页带文件夹参数（?folder= 数字 id / folder://X 名称）：
  // param JSON 由 BookmarkPage onReady 读取
  private openBookmarksAtFolder(folderId: number, folderName: string): void {
    const param: Record<string, string> = new Object() as Record<string, string>
    param['folder'] = String(folderId)
    param['folderName'] = folderName
    this.mainNavStack.pushPathByName('bookmarks', JSON.stringify(param), true)
  }

  // 扫码入口。系统 ScanKit 优先（手机走系统界面），能力缺失时回落自建取景器
  private startScan(): void {
    const context = this.getUIContext().getHostContext() as common.UIAbilityContext
    if (context === undefined) {
      return
    }
    this.showMenu = false
    scanWithSystem(context).then((attempt: ScanAttempt) => {
      if (attempt.outcome === ScanOutcome.UNAVAILABLE) {
        this.showOpenHarmonyScanner = true
        return
      }
      // CANCELLED / EMPTY 都无需动作
      const target = resolveScanTarget(attempt.text, this.settings.engineKey,
        this.settings.activeEngineTemplate())
      if (target !== '') {
        this.tabStore.navigate(target)
      }
    })
  }

  // ===== 朗读 =====

  // 朗读入口 —— JS 禁用提示 → 初始化控制器/引擎 → 稍等提示 → 抽取正文
  private startReadAloud(): void {
    const tab = this.tabStore.current()
    // 全局 JS 开关可被网站级 JavaScript 设定覆盖（按 host 查询）
    const jsEnabled = this.settings.siteJavaScriptEnabled(hostOf(tab.url))
    if (!jsEnabled) {
      showViaToastOptions(this.getUIContext(), {
        message: $r('app.string.read_aloud_js_disabled')})
      return
    }
    const context = this.getUIContext().getHostContext() as common.UIAbilityContext
    if (context !== undefined) {
      this.readAloudController.initService(context)
    }
    // 引擎语速
    this.readAloudController.getEngine().setSpeed(this.settings.readAloudSpeed)
    const state = this.readAloudController.getEngine().getState()
    if (state !== 0 && state !== 1 && state !== 2) {
      showViaToastOptions(this.getUIContext(), {
        message: $r('app.string.read_aloud_engine_failed')})
      return
    }
    showViaToastOptions(this.getUIContext(), {
      message: $r('app.string.read_aloud_wait')})
    const taskId = `ra${Date.now()}${Math.floor(Math.random() * 100000)}`
    const url = tab.url
    const title = tab.title
    tab.pageText.collect(tab.controller, (result: string): void => {
      if (this.tabStore.current() === tab && tab.url === url) {
        this.submitReadAloud(taskId, url, title, result)
      }
    })
  }

  // 切分句子 → 提交任务 → 播放 → Snackbar「开始朗读/查看」→ 显示悬浮控件
  private submitReadAloud(taskId: string, url: string, title: string, json: string): void {
    const sentences = sentencesFromJson(json)
    if (sentences.length === 0) {
      showViaToastOptions(this.getUIContext(), {
        message: $r('app.string.read_aloud_cannot')})
      return
    }
    const task = new ReadAloudTask(taskId, url, title, sentences, 0)
    const submitted = this.readAloudController.submit(task)
    if (submitted === null) {
      return
    }
    this.readAloudTaskId = submitted
    this.readAloudController.commandPlay(submitted)
    this.readAloudFloatVisible = true
    this.readAloudPlaying = true
    const ctx = this.getUIContext().getHostContext()
    if (ctx !== undefined) {
      this.showSnackbar(
        ctx.resourceManager.getStringSync($r('app.string.read_aloud_started').id),
        ctx.resourceManager.getStringSync($r('app.string.read_aloud_view').id),
        () => {
          this.showReadAloudPanel = true
        }
      )
    }
  }

  // 任务变化 → 悬浮控件同步播放态
  private onReadAloudTaskChanged(task: ReadAloudTask): void {
    this.readAloudFloatVisible = true
    this.readAloudPlaying = task.playing()
  }

  // 悬浮控件回调 1=播放 2=暂停 3=停止 4=面板
  private onReadAloudAction(action: number): void {
    if (action === 1) {
      if (this.readAloudTaskId !== null) {
        this.readAloudController.commandPlay(this.readAloudTaskId)
      }
    } else if (action === 2) {
      if (this.readAloudTaskId !== null) {
        this.readAloudController.commandPause(this.readAloudTaskId)
      }
    } else if (action === 3) {
      this.readAloudController.commandStop()
      this.readAloudTaskId = null
      this.readAloudFloatVisible = false
    } else if (action === 4) {
      this.showReadAloudPanel = true
    }
  }

  // 重定向放行在宿主层分派：
  // 点击「允许一次」时当前标签 id 与询问时一致才放行并 loadUrl 目标
  // （中途切换/关闭标签则放弃）；放行后由 RedirectControl 标记消费这一次重放。
  private applyRedirectAllowOnce(tabId: number, targetUrl: string): void {
    const current = (this.currentCustomTab() ?? this.tabStore).current()
    if (!current || current.id !== tabId) {
      return
    }
    RedirectControl.getInstance().allow(targetUrl)
    try {
      current.controller.loadUrl(targetUrl)
    } catch (error) {
      console.error('allow redirect load failed')
    }
  }

  private showSnackbar(text: string, actionText: string, onAction: (() => void) | null,
    icon: Resource | null = null): void {
    this.snackbarText = text
    this.snackbarActionText = actionText
    this.snackbarIcon = icon
    this.snackbarCallback = onAction
    if (this.snackbarTimer >= 0) {
      clearTimeout(this.snackbarTimer)
    }
    this.snackbarTimer = setTimeout(() => {
      this.snackbarText = ''
      this.snackbarActionText = ''
      this.snackbarIcon = null
      this.snackbarCallback = null
      this.snackbarTimer = -1
    }, actionText === '' ? 1600 : 3500)
  }

  private async openAi(): Promise<void> {
    const request = ++this.aiOpenRequest
    const tab = this.tabStore.current()
    const url = tab.url
    const webGeneration = tab.webGeneration
    const lowerUrl = url.toLowerCase()
    let attachment: AiAttachment | null = null
    if (!tab.isHomePage() && (lowerUrl.startsWith('http://') || lowerUrl.startsWith('https://')) &&
      this.settings.siteJavaScriptEnabled(hostOf(url))) {
      attachment = new AiAttachment()
      attachment.url = url
      attachment.title = tab.title
      attachment.content = await Reader.extractText(tab)
    }
    const current = this.tabStore.current()
    if (request !== this.aiOpenRequest || this.showAi || current.id !== tab.id ||
      current.url !== url || current.webGeneration !== webGeneration) {
      return
    }
    this.aiBackHandler = null
    this.aiAttachment = attachment
    this.aiInitThreadId = CopilotStore.getInstance().threadIdOfUrl(url) ?? ''
    this.showAi = true
  }

  private aiWindowLongSide(): number {
    return Math.max(this.windowWidthVp(), this.windowHeightVp())
  }

  private shareCurrentPage(): void {
    const tab = this.tabStore.current()
    const title = tab.title.trim() !== '' ? tab.title : tab.url
    shareHyperlink(() => this.getUIContext(), tab.url, title, tab.url).catch((error: BusinessError) => {
      console.error(`share failed: ${error.code} ${error.message}`)
    })
  }

  // ===== 保存网页 =====

  // 内部页提示，否则弹保存对话框（预填标题，空则 UUID 大写）
  private async showSavePageDialog(): Promise<void> {
    if (this.savePageDialogActive) {
      return
    }
    const tab = this.tabStore.current()
    if (tab.isHomePage() || tab.url === '') {
      showViaToastOptions(this.getUIContext(), {
        message: $r('app.string.mark_ad_http_only')})
      return
    }
    const title = tab.title.trim()
    const name = title !== '' ? title : util.generateRandomUUID(true).toUpperCase()
    const ctx = this.getUIContext()
    this.savePageDialogActive = true
    let store: preferences.Preferences | undefined
    let asPdf = false
    try {
      const context = ctx.getHostContext()
      if (context !== undefined) {
        store = await preferences.getPreferences(context, 'uia_settings')
        asPdf = store.getSync('save_as_pdf', false) === true
      }
    } catch (error) {
      console.error('load save_as_pdf failed')
    }
    try {
      const baseWidth = this.windowShortSideVp() - 72
      const isWideWindow = this.windowWidthVp() >= 600 || this.windowWidthVp() > this.windowHeightVp()
      this.savePageDialogId = await ctx.getPromptAction().openCustomDialog({
        width: isWideWindow && baseWidth > 480 ? 420 : baseWidth,
        builder: (): void => {
          this.SavePageDialogContent(name, asPdf, store)
        },
        isModal: true,
        autoCancel: true,
        alignment: DialogAlignment.Center,
        backgroundColor: Color.Transparent,
        maskColor: 'rgba(0,0,0,0.4)',
        onDidDisappear: (): void => {
          this.savePageDialogId = -1
          this.savePageDialogActive = false
        }
      })
    } catch (error) {
      this.savePageDialogActive = false
      console.error('open save page dialog failed')
    }
  }

  @Builder
  private SavePageDialogContent(name: string, asPdf: boolean, store: preferences.Preferences | undefined) {
    SavePageDialog({
      initialName: name,
      asPdf: asPdf,
      onCancel: (): void => {
        this.closeSavePageDialog()
      },
      onConfirm: (value: string, pdf: boolean): void => {
        if (!this.closeSavePageDialog() || value === '') {
          return
        }
        if (pdf !== asPdf) {
          this.persistSaveAsPdf(store, pdf)
        }
        this.applySavePage(value, pdf)
      }
    })
  }

  private closeSavePageDialog(): boolean {
    if (this.savePageDialogId < 0) {
      return false
    }
    this.getUIContext().getPromptAction().closeCustomDialog(this.savePageDialogId)
    this.savePageDialogId = -1
    return true
  }

  private persistSaveAsPdf(store: preferences.Preferences | undefined, value: boolean): void {
    if (store === undefined) {
      return
    }
    try {
      store.putSync('save_as_pdf', value)
      store.flush().catch((error: BusinessError) => {
        console.error(`persist save_as_pdf failed: ${error.message}`)
      })
    } catch (error) {
      console.error('persist save_as_pdf failed')
    }
  }

  private applySavePage(title: string, asPdf: boolean): void {
    const tab = this.tabStore.current()
    let name = sanitizeFileName(title)
    if (name === '') {
      name = sanitizeFileName(tab.title) !== '' ? sanitizeFileName(tab.title) : hostOf(tab.url)
    }
    if (asPdf) {
      this.savePageAsPdf(name)
    } else {
      this.savePageAsMht(name)
    }
  }

  private ensureOfflineDir(): string {
    const context = this.getUIContext().getHostContext() as common.UIAbilityContext
    const dir = `${context.filesDir}/offline`
    if (!fileIo.accessSync(dir)) {
      fileIo.mkdirSync(dir, true)
    }
    return dir
  }

  // name (n) 递增唯一化
  private uniqueOfflineName(dir: string, name: string, ext: string): string {
    let candidate = `${name}${ext}`
    let n = 0
    while (fileIo.accessSync(`${dir}/${candidate}`)) {
      n++
      candidate = `${name} (${n})${ext}`
    }
    return candidate
  }

  // 非 PDF 分支：saveWebArchive 存 .mht 单文件网页存档；
  // ArkWeb 对应 WebviewController.storeWebArchive（autoName=false，baseName 为完整路径）
  private savePageAsMht(name: string): void {
    const tab = this.tabStore.current()
    const dir = this.ensureOfflineDir()
    const baseName = `${dir}/${this.uniqueOfflineName(dir, name, '.mht')}`
    tab.controller.storeWebArchive(baseName, false).then((archivePath: string) => {
      if (archivePath !== '' && fileIo.accessSync(archivePath)) {
        this.showSavedSnackbar()
      } else {
        this.savePageAsHtmlFallback(name)
      }
    }).catch((error: BusinessError) => {
      console.error(`store web archive failed: ${error.code}`)
      this.savePageAsHtmlFallback(name)
    })
  }

  // storeWebArchive 失败时降级：单文件 HTML（同步 JS 内联 canvas，跨域污染 catch 跳过；外部资源仍引用原 URL）
  private savePageAsHtmlFallback(name: string): void {
    const tab = this.tabStore.current()
    const dir = this.ensureOfflineDir()
    const path = `${dir}/${this.uniqueOfflineName(dir, name, '.html')}`
    try {
      tab.controller.runJavaScript(SAVE_PAGE_SERIALIZE_JS,
        (error: BusinessError, result: string) => {
          if (error) {
            console.error(`serialize page failed: ${error.code}`)
            return
          }
          try {
            const file = fileIo.openSync(path,
              fileIo.OpenMode.READ_WRITE | fileIo.OpenMode.CREATE | fileIo.OpenMode.TRUNC)
            fileIo.writeSync(file.fd, result)
            fileIo.closeSync(file)
            this.showSavedSnackbar()
          } catch (ioError) {
            console.error('write offline html failed')
          }
        })
    } catch (error) {
      console.error('runJavaScript save page failed')
    }
  }

  // PDF 分支：静默写 offline 目录（ISO_A4/无页边距）
  private savePageAsPdf(name: string): void {
    const tab = this.tabStore.current()
    const dir = this.ensureOfflineDir()
    const path = `${dir}/${this.uniqueOfflineName(dir, name, '.pdf')}`
    const pdfConfig: webview.PdfConfiguration = {
      width: 8.27,
      height: 11.69,
      marginTop: 0,
      marginBottom: 0,
      marginRight: 0,
      marginLeft: 0,
      shouldPrintBackground: true
    }
    tab.controller.createPdf(pdfConfig).then((result: webview.PdfData) => {
      try {
        const file = fileIo.openSync(path, fileIo.OpenMode.READ_WRITE | fileIo.OpenMode.CREATE | fileIo.OpenMode.TRUNC)
        fileIo.write(file.fd, result.pdfArrayBuffer().buffer).then(() => {
          this.showSavedSnackbar()
        }).catch((error: BusinessError) => {
          console.error(`write pdf failed: ${error.message}`)
        }).finally(() => {
          fileIo.closeSync(file)
        })
      } catch (error) {
        console.error('save pdf failed')
      }
    }).catch((error: BusinessError) => {
      console.error(`create pdf failed: ${error.message}`)
    })
  }

  // Snackbar「网页已保存至：书签 > 离线页面」+ 查看 → 离线页面
  private showSavedSnackbar(): void {
    const ctx = this.getUIContext().getHostContext()
    if (ctx === undefined) {
      return
    }
    this.showSnackbar(
      ctx.resourceManager.getStringSync($r('app.string.page_saved_to_offline').id),
      ctx.resourceManager.getStringSync($r('app.string.view_action').id),
      () => {
        this.openPage('offlinePage')
      }
    )
  }
}

// 下载确认弹层数据，平台不提供 Content-Disposition 时留空。
class PendingDownloadUi {
  kind: string = 'web'
  guid: string = ''
  url: string = ''
  fileName: string = ''
  size: number = 0
  referer: string = ''
  ua: string = ''
  sourceTabId: number = -1
  mime: string = ''
  disposition: string = ''

  constructor(kind: string, guid: string, url: string, fileName: string, size: number,
    referer: string = '', ua: string = '', sourceTabId: number = -1, mime: string = '') {
    this.kind = kind
    this.guid = guid
    this.url = url
    this.fileName = fileName
    this.size = size
    this.referer = referer
    this.ua = ua
    this.sourceTabId = sourceTabId
    this.mime = mime
  }
}

// 下载确认弹层
// 标题「你想要下载此文件吗？」+ 文件名输入（hint「文件名」）+ 文件大小行（恒显）+
// 按钮行（复制链接 | 取消 | 确定）。
// - 复制链接位于按钮行最左，样式与取消、确定一致，点击复制并提示「已复制链接」。
//   blob 隐藏；HEAD 探得 >64198568 隐藏，
//   data: 估算大小超过 1019904 字节时隐藏。
// - 大小行恒显，按字节数选择单位。
// - 网络源大小未知时在弹层内发 HEAD 请求，200 响应提供
//   大小(-1 未知)/Content-Type(去';')/Content-Disposition/覆盖文件名(guessFileName+.apk 修)，
//   失败时不提示，data: 源采样估算大小。
// - 聚焦时无扩展名或扩展名至少 7 字符则全选，否则选到扩展名前。
// - 点遮罩不关闭。
@ComponentV2
struct DownloadConfirmOverlay {
  @Param info: PendingDownloadUi = new PendingDownloadUi('web', '', '', '', 0)
  @Event findSourceTab: (id: number) => TabItem | null = (_id: number): TabItem | null => null
  @Event onDone: () => void = () => {}
  @Event onStarted: () => void = () => {}
  @Local fileName: string = ''
  @Local fileSize: number = 0
  @Local mime: string = ''
  @Local disposition: string = ''
  @Local copyLinkVisible: boolean = true
  @Local inputFocused: boolean = false
  private inputController: TextInputController = new TextInputController()
  // 在途 HEAD 探测会话，绑定弹窗生命周期，关闭即中断。
  private headSession: http.HttpRequest | null = null
  private coordinator: DownloadCoordinator = DownloadCoordinator.getInstance()

  aboutToAppear(): void {
    // data: 和 file: 再入时先修正 MIME 和文件名，仍为空则推断文件名并修正 APK 后缀。
    this.mime = this.info.mime
    this.disposition = this.info.disposition
    this.fileSize = this.info.size
    this.copyLinkVisible = this.info.kind !== 'blob'
    const isData = this.info.url.startsWith('data:')
    const isTempReentry = this.info.kind === 'blob'
    let name = this.info.fileName
    if (isData || isTempReentry) {
      if (isData && (this.mime === '' || this.mime.includes('/*') ||
        this.mime === 'application/octet-stream')) {
        this.mime = sniffDataUrlMime(this.info.url)
      }
      if (name === '') {
        name = dataUrlRandomName(this.mime)
      } else if (name.indexOf('.', Math.max(0, name.length - 7)) < 0 && this.mime !== '') {
        const ext = extOfMime(this.mime)
        if (ext !== null) {
          name = `${name}.${ext}`
        }
      }
    }
    if (name === '') {
      name = guessFileName(this.info.url, this.disposition, this.mime)
      if (name.endsWith('.apk')) {
        this.mime = 'application/vnd.android.package-archive'
      }
    }
    this.fileName = name
    // 大小未知时，网络源发 HEAD 请求，data: 源采样估算。
    if (isStrictHttp(this.info.url)) {
      if (this.fileSize <= 0) {
        this.probeHead()
      }
    } else if (isData && this.fileSize <= 0) {
      this.fileSize = dataUrlSizeEstimate(this.info.url)
      if (this.fileSize > 1019904) {
        this.copyLinkVisible = false
      }
    }
  }

  // 弹窗销毁即中断在途 HEAD 请求，响应不落已销毁组件。
  aboutToDisappear(): void {
    if (this.headSession !== null) {
      try {
        this.headSession.destroy()
      } catch (error) {
        console.error('destroy head probe session failed')
      }
      this.headSession = null
    }
  }

  build() {
    Column() {
      Column({ space: 12 }) {
        Text($r('app.string.download_confirm_title'))
          .fontSize(16)
          .fontWeight(FontWeight.Bold)
          .fontColor($r('app.color.fg'))
          .maxLines(1)
          .textOverflow({ overflow: TextOverflow.Ellipsis })
          .width('100%')
          .padding({ left: 16, right: 16, top: 8, bottom: 8 })
          .margin({ bottom: 6 })
        Row() {
          TextInput({
            text: this.fileName,
            placeholder: $r('app.string.download_file_name_hint'),
            controller: this.inputController
          })
            .height(40)
            .fontSize(14)
            .backgroundColor($r('app.color.surface'))
            .fontColor($r('app.color.fg'))
            .caretColor($r('app.color.accent'))
            .enterKeyType(EnterKeyType.Done)
            .width('100%')
            .onChange((value: string) => {
              this.fileName = value
            })
            .onFocus(() => {
              this.inputFocused = true
              this.applyFocusSelection()
            })
            .onBlur(() => {
              this.inputFocused = false
            })
        }
        .width('100%')
        .padding({ left: 16, right: 16 })
        Text($r('app.string.file_size_label', fileSizeText(this.fileSize)))
          .fontSize(14)
          .fontColor($r('app.color.fg'))
          .width('100%')
          .padding({ left: 16, right: 16 })
        Row() {
          if (this.copyLinkVisible) {
            UiaDialogButton({
              label: $r('app.string.copy_link'),
              onAction: (): void => {
                this.copyUrl()
              }
            })
          }
          Blank().layoutWeight(1)
          UiaDialogButton({
            label: $r('app.string.cancel'),
            onAction: (): void => {
              this.cancel()
            }
          })
          UiaDialogButton({
            label: $r('app.string.confirm'),
            onAction: (): void => {
              this.confirm()
            }
          })
        }
        .width('100%')
        .margin({ left: 16, right: 16, top: 12 })
      }
      .width(computeDialogWidthVp())
      .padding({ top: 12, bottom: 12 })
      .backgroundColor($r('app.color.dialog_bg'))
      .borderRadius(18)
      .border({ width: 1, color: $r('app.color.dialog_border') })
      // 卡片吞掉点击：防止点标题/文件信息文字等无手势区域透传到遮罩
      .onClick(() => {
      })
    }
    .width('100%')
    .height('100%')
    .justifyContent(FlexAlign.Center)
    .alignItems(HorizontalAlign.Center)
    .backgroundColor('rgba(0,0,0,0.4)')
    // 点遮罩不关闭
  }

  // 聚焦选择，无扩展名或扩展名至少 7 字符则全选，否则选到扩展名前。
  private applyFocusSelection(): void {
    const text = this.fileName
    const dot = text.lastIndexOf('.')
    if (dot === -1 || text.length - dot >= 7) {
      this.inputController.setTextSelection(0, text.length)
    } else {
      this.inputController.setTextSelection(0, dot)
    }
  }

  // HEAD 探测使用 Cookie、当前地址作为 Referer 以及网页 UA，失败时不提示。
  private probeHead(): void {
    const session = http.createHttp()
    this.headSession = session
    const header: Record<string, string> = {}
    const cookie = freshWebCookie(this.info.url)
    if (cookie !== '') {
      header['Cookie'] = cookie
    }
    header['Referer'] = this.info.url
    if (this.info.ua !== '') {
      header['User-Agent'] = this.info.ua
    }
    const options: http.HttpRequestOptions = {
      method: http.RequestMethod.HEAD,
      header: header,
      expectDataType: http.HttpDataType.STRING
    }
    session.request(this.info.url, options).then((response: http.HttpResponse) => {
      // 弹窗已关（会话已被 aboutToDisappear 销毁）则丢弃响应
      if (this.headSession !== session) {
        return
      }
      this.headSession = null
      if (response.responseCode === 200) {
        this.applyHeadResponse(response.header)
      }
      session.destroy()
    }).catch((error: BusinessError) => {
      if (this.headSession !== session) {
        return
      }
      this.headSession = null
      console.error(`download head probe failed: ${error.message}`)
      session.destroy()
    })
  }

  // 200 响应更新大小、MIME、文件描述和文件名，大于 64198568 字节时隐藏复制链接。
  private applyHeadResponse(header: Object): void {
    const headers = header as Record<string, string>
    this.fileSize = parseLong(headerValue(headers, 'Content-Length'))
    const contentType = headerValue(headers, 'Content-Type')
    if (contentType !== '') {
      const semi = contentType.indexOf(';')
      this.mime = semi > 0 ? contentType.substring(0, semi) : contentType
    }
    const disposition = headerValue(headers, 'Content-Disposition')
    if (disposition !== '') {
      this.disposition = disposition
    }
    const name = guessFileName(this.info.url, this.disposition, this.mime)
    if (name.endsWith('.apk')) {
      this.mime = 'application/vnd.android.package-archive'
    }
    if (this.fileName !== name) {
      this.fileName = name
      // 聚焦态直接重设选择区
      if (this.inputFocused) {
        this.applyFocusSelection()
      }
    }
    this.copyLinkVisible = !(this.fileSize > 64198568)
  }

  private copyUrl(): void {
    const data = pasteboard.createData(pasteboard.MIMETYPE_TEXT_PLAIN, this.info.url)
    pasteboard.getSystemPasteboard().setData(data).then(() => {
      showViaToastOptions(this.getUIContext(), { message: $r('app.string.copied_link')})
    }).catch(() => {
      console.error('copy download url failed')
    })
  }

  private cancel(): void {
    if (this.info.kind === 'web') {
      this.coordinator.cancelPendingDownload(this.info.guid)
    } else if (this.info.kind === 'blob') {
      // blob 确认前未启动传输，取消即清理确认层
    } else {
      this.coordinator.cancelPendingUrlDownload(this.info.guid)
    }
    this.onDone()
  }

  private confirm(): void {
    if (this.info.kind === 'web') {
      this.coordinator.confirmWebDownload(this.info.guid, this.fileName, this.info.referer, this.info.ua)
    } else if (this.info.kind === 'blob') {
      // blob 分支：来源页注入分片读取
      const source = this.findSourceTab(this.info.sourceTabId)
      if (source === null) {
        showViaToastOptions(this.getUIContext(), {
          message: $r('app.string.blob_err_source_page')})
        this.onDone()
        return
      }
      if (source.url !== this.info.referer) {
        showViaToastOptions(this.getUIContext(), {
          message: $r('app.string.blob_err_page_changed')})
        this.onDone()
        return
      }
      BlobDownloader.getInstance().startTransfer(
        source.id, source.url, source.controller, this.info.url, this.fileName)
    } else {
      this.coordinator.confirmUrlDownload(this.info.guid, this.fileName)
    }
    // 任务创建后弹「正在开始下载…」锚定条（操作「查看」），3500ms
    this.onStarted()
    this.onDone()
  }

}

// 保存网页对话框：标题「保存网页」+ 预填输入 + hint「标题」+ 复选框「保存为 PDF」+ 取消/确定
@ComponentV2
struct SavePageDialog {
  @Param initialName: string = ''
  @Param asPdf: boolean = false
  @Event onCancel: () => void = () => {}
  @Event onConfirm: (name: string, asPdf: boolean) => void = () => {}
  @Local name: string = ''
  @Local pdf: boolean = false

  aboutToAppear(): void {
    this.name = this.initialName
    this.pdf = this.asPdf
  }

  build() {
    Column() {
      Text($r('app.string.save_page_title'))
        .fontSize(16)
        .fontWeight(FontWeight.Bold)
        .fontColor($r('app.color.fg'))
        .maxLines(1)
        .textOverflow({ overflow: TextOverflow.Ellipsis })
        .width('100%')
        .padding({ left: 16, right: 16, top: 8, bottom: 8 })
        .margin({ bottom: 6 })
      Row() {
        TextInput({ text: this.name, placeholder: $r('app.string.save_page_name_hint') })
          .height(40)
          .fontSize(14)
          .backgroundColor($r('app.color.surface'))
          .fontColor($r('app.color.fg'))
          .caretColor($r('app.color.accent'))
          .selectAll(true)
          .enterKeyType(EnterKeyType.Next)
          .width('100%')
          .onChange((value: string) => {
            this.name = value
          })
      }
      .width('100%')
      .padding({ left: 16, right: 16 })
      Row({ space: 12 }) {
        Checkbox()
          .select(this.pdf)
          .selectedColor($r('app.color.accent'))
          .accessibilityText($r('app.string.save_as_pdf'))
          .onChange((value: boolean) => {
            this.pdf = value
          })
        Text($r('app.string.save_as_pdf'))
          .fontSize(14)
          .fontColor($r('app.color.fg'))
          .layoutWeight(1)
          .height(44)
          .onClick(() => {
            this.pdf = !this.pdf
          })
      }
      .width('100%')
      .padding({ left: 16, right: 16 })
      Row() {
        Blank().layoutWeight(1)
        UiaDialogButton({ label: $r('app.string.cancel'), onAction: this.onCancel })
        UiaDialogButton({
          label: $r('app.string.confirm'),
          onAction: (): void => {
            this.onConfirm(this.name, this.pdf)
          }
        })
      }
      .width('100%')
      .margin({ top: 12 })
    }
    .width('100%')
    .padding({ top: 12, bottom: 12 })
    .backgroundColor($r('app.color.dialog_bg'))
    .borderRadius(18)
    .border({ width: 1, color: $r('app.color.dialog_border') })
  }
}

// 竖滑手势宿主。
// 对象字面量实现接口在 ArkTS 中受限，拆为独立类持有 Index 引用。
class IndexAutoHideHost implements AutoHideHost {
  private owner: Index

  constructor(owner: Index) {
    this.owner = owner
  }

  isHidden(): boolean {
    return this.owner.autoHideIsHidden()
  }

  onDragStart(): void {
    this.owner.autoHideOnDragStart()
  }

  onProgress(f: number): void {
    this.owner.autoHideOnProgress(f)
  }

  onSettle(show: boolean): void {
    this.owner.autoHideOnSettle(show)
  }

  onCommitImmediate(show: boolean): void {
    this.owner.autoHideOnCommitImmediate(show)
  }

  canGesture(): boolean {
    return this.owner.autoHideCanGesture()
  }

  barExtentPx(): number {
    return this.owner.autoHideExtentPx()
  }

  progress(): number {
    return this.owner.autoHideProgress()
  }

  swipeModeOnly(): boolean {
    return this.owner.autoHideSwipeModeOnly()
  }
}
