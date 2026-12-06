if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import type { TabItem, BookmarkFolderRec } from '../common/Types';
import { showViaConfirm } from "@normalized:N&&&entry/src/main/ets/components/ViaConfirmDialog&";
import { UiaDialogButton } from "@normalized:N&&&entry/src/main/ets/components/UiaDialogButton&";
import { AppSettings, applyOrientationSetting } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import type { SavedTab } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { ensureBuiltinTranslateScript } from "@normalized:N&&&entry/src/main/ets/common/BuiltinScripts&";
import { LogFileService } from "@normalized:N&&&entry/src/main/ets/common/LogFileService&";
import Logger from "@normalized:N&&&entry/src/main/ets/common/Logger&";
import { AdBlocker } from "@normalized:N&&&entry/src/main/ets/common/AdBlock&";
import { RuleSubManager } from "@normalized:N&&&entry/src/main/ets/common/RuleSubscriptions&";
import { BrowserDb } from "@normalized:N&&&entry/src/main/ets/common/Database&";
import { TabStore, OPEN_BOOKMARKS_EVENT_ID } from "@normalized:N&&&entry/src/main/ets/common/TabStore&";
import { DownloadCoordinator, DOWNLOAD_CONFIRM_EVENT_ID } from "@normalized:N&&&entry/src/main/ets/common/Downloads&";
import { BlobDownloader, blobToastText, BLOB_TOAST_EVENT_ID } from "@normalized:N&&&entry/src/main/ets/common/BlobDownloader&";
import { RedirectControl } from "@normalized:N&&&entry/src/main/ets/common/RedirectControl&";
import { TabWeb } from "@normalized:N&&&entry/src/main/ets/components/TabWeb&";
import { HomePage } from "@normalized:N&&&entry/src/main/ets/components/HomePage&";
import { parseHomeCss } from "@normalized:N&&&entry/src/main/ets/common/HomeCss&";
import { AddressBar } from "@normalized:N&&&entry/src/main/ets/components/AddressBar&";
import { Toolbar, toolbarBackgroundColor } from "@normalized:N&&&entry/src/main/ets/components/Toolbar&";
import { SearchOverlay } from "@normalized:N&&&entry/src/main/ets/components/SearchOverlay&";
import { SearchToolbar } from "@normalized:N&&&entry/src/main/ets/components/SearchToolbar&";
import { TabPanel } from "@normalized:N&&&entry/src/main/ets/components/TabPanel&";
import { AppBarHeader } from "@normalized:N&&&entry/src/main/ets/components/AppBar&";
import { MenuSheet } from "@normalized:N&&&entry/src/main/ets/components/MenuSheet&";
import { OpenHarmonyQrScanner } from "@normalized:N&&&entry/src/main/ets/components/OpenHarmonyQrScanner&";
import { TranslateMenuDialog } from "@normalized:N&&&entry/src/main/ets/components/TranslateMenu&";
import { buildAutoPageTranslateJs } from "@normalized:N&&&entry/src/main/ets/common/TranslateInject&";
import { FindBar } from "@normalized:N&&&entry/src/main/ets/components/FindBar&";
import { BookmarkPickerDialog } from "@normalized:N&&&entry/src/main/ets/components/BookmarkPickerDialog&";
import { Reader, READER_THEME_COLORS } from "@normalized:N&&&entry/src/main/ets/common/Reader&";
import { ViewSource } from "@normalized:N&&&entry/src/main/ets/common/ViewSource&";
import { ReadAloudController, ReadAloudTask, sentencesFromJson } from "@normalized:N&&&entry/src/main/ets/common/ReadAloud&";
import type { ReadAloudListener } from "@normalized:N&&&entry/src/main/ets/common/ReadAloud&";
import { ReadAloudEngine } from "@normalized:N&&&entry/src/main/ets/common/Tts&";
import { ReadAloudPanel } from "@normalized:N&&&entry/src/main/ets/components/ReadAloudPanel&";
import { ReadAloudFloat } from "@normalized:N&&&entry/src/main/ets/components/ReadAloudFloat&";
import { TranslatePanel, TranslateState } from "@normalized:N&&&entry/src/main/ets/components/TranslatePanel&";
import { FreeSelectPanel } from "@normalized:N&&&entry/src/main/ets/components/FreeSelectPanel&";
import { freeSelectArmJs } from "@normalized:N&&&entry/src/main/ets/common/FreeSelect&";
import { AiPanel } from "@normalized:N&&&entry/src/main/ets/components/AiPanel&";
import { CopilotStore, AiAttachment } from "@normalized:N&&&entry/src/main/ets/common/CopilotStore&";
import { MediaListPage } from "@normalized:N&&&entry/src/main/ets/components/MediaListPage&";
import { VideoPlayerOverlay, VideoOverlayState } from "@normalized:N&&&entry/src/main/ets/components/VideoPlayerOverlay&";
import systemShare from "@hms:collaboration.systemShare";
import utd from "@ohos:data.uniformTypeDescriptor";
import preferences from "@ohos:data.preferences";
import type common from "@ohos:app.ability.common";
import type webview from "@ohos:web.webview";
import type window from "@ohos:window";
import type mediaquery from "@ohos:mediaquery";
import display from "@ohos:display";
import fileIo from "@ohos:file.fs";
import type { BusinessError } from "@ohos:base";
import emitter from "@ohos:events.emitter";
import pasteboard from "@ohos:pasteboard";
import inputConsumer from "@ohos:multimodalInput.inputConsumer";
import type { KeyEvent as InputKeyEvent } from "@ohos:multimodalInput.keyEvent";
import { KeyCode } from "@ohos:multimodalInput.keyCode";
import util from "@ohos:util";
import { hostOf, buildSearchUrl, isUrlLike, extractUrlsFromText } from "@normalized:N&&&entry/src/main/ets/common/SearchEngines&";
import { ScanOutcome, resolveScanTarget, scanWithSystem } from "@normalized:N&&&entry/src/main/ets/common/ScanLauncher&";
import type { ScanAttempt } from "@normalized:N&&&entry/src/main/ets/common/ScanLauncher&";
import { parseUiaDeepLink, parseAppLaunch, UiaCmdKind, UIA_CMD_EVENT_ID, UIA_REDIRECT_EVENT_ID, UIA_SITE_CONF_CHANGED_EVENT_ID, isStrictHttp, isJavaScriptUrl } from "@normalized:N&&&entry/src/main/ets/common/DeepLink&";
import { dispatchAppLaunch } from "@normalized:N&&&entry/src/main/ets/components/AppLaunch&";
import { RemoteConfig } from "@normalized:N&&&entry/src/main/ets/common/RemoteConfig&";
import { UiInsets, applyStatusBarVisible, applySystemBarContentColor, applyWindowBackgroundColor } from "@normalized:N&&&entry/src/main/ets/common/Immersive&";
import { systemBarDarkContent, resolveColorHex, homeWallpaperThrough } from "@normalized:N&&&entry/src/main/ets/common/ChromeColors&";
import { ThemeColorCache } from "@normalized:N&&&entry/src/main/ets/common/ThemeColorCache&";
import { computeDialogWidthVp } from "@normalized:N&&&entry/src/main/ets/components/ViaDialogCard&";
import { menuTransition, menuTransitionTop, dimTransition, fadeInTransition, DECELERATE_CURVE, ACCELERATE_CURVE, BEZIER_0202_CURVE } from "@normalized:N&&&entry/src/main/ets/common/Transitions&";
import { AutoHideGesture } from "@normalized:N&&&entry/src/main/ets/common/AutoHideGesture&";
import type { AutoHideHost } from "@normalized:N&&&entry/src/main/ets/common/AutoHideGesture&";
const EXIT_INTERVAL: number = 1500;
// 原版进度条渐变（x8/h.x）：#59C2E5 → #A687E0
const PROGRESS_GRADIENT: LinearGradient = {
    angle: 90,
    colors: [['#59C2E5', 0], ['#A687E0', 1]]
};
const EXTERNAL_LINK_EVENT_ID = 10002;
const OPEN_DOWNLOADS_EVENT_ID = 10003;
// 原版 k6.i9() 双击返回显式退出 → m0.r0()（z8/h0.c 退出清除）：退出清除仅在显式退出时执行
const EXIT_CLEAR_EVENT_ID = 10005;
// 原版 i6/w.e()：抽取正文 innerText（阅读模式覆盖层；豁免项5：类名统一 uia-reader-body）
const READ_ALOUD_EXTRACT_JS: string = '(function(){try{var e=document.getElementsByClassName("uia-reader-body"),n=e.length>0?e[0].innerText:document.body.innerText;return JSON.stringify(n.split("\\n"))}catch(e){}})()';
// 保存网页降级序列化：canvas 转 img data URL（跨域污染 catch 跳过）+ outerHTML
const SAVE_PAGE_SERIALIZE_JS: string = '(function(){try{var cs=document.querySelectorAll("canvas");' +
    'for(var i=0;i<cs.length;i++){var c=cs[i];try{var d=c.toDataURL("image/png");' +
    'if(d&&d.length>0){var img=document.createElement("img");img.src=d;' +
    'img.width=c.width;img.height=c.height;img.style.cssText=c.style.cssText;' +
    'c.parentNode.replaceChild(img,c)}}catch(e){}}}catch(e){}' +
    'return document.documentElement.outerHTML})()';
// 原版 z8.c1.n：trim、[/\:*?"<>|]→'-'、UTF-8 ≤200 字节
function sanitizeFileName(raw: string): string {
    const trimmed = raw.trim();
    if (trimmed === '') {
        return '';
    }
    let cleaned = trimmed.replace(/[/\\:*?"<>|]/g, '-');
    const encoder = new util.TextEncoder();
    if (encoder.encodeInto(cleaned).length > 200) {
        let lo = 0;
        let hi = cleaned.length;
        while (lo < hi) {
            const mid = Math.ceil((lo + hi) / 2);
            if (encoder.encodeInto(cleaned.substring(0, mid)).length <= 200) {
                lo = mid;
            }
            else {
                hi = mid - 1;
            }
        }
        cleaned = cleaned.substring(0, lo);
    }
    return cleaned;
}
// 原版应用布局（Ya()）：0=传统 1=工具栏在上 2=工具栏在下 3=双行
const LAYOUT_TRADITIONAL: number = 0;
const LAYOUT_TOOLBAR_TOP: number = 1;
const LAYOUT_TOOLBAR_BOTTOM: number = 2;
const LAYOUT_DOUBLE: number = 3;
// 原版 Z7 配色过渡动画时长（x7.q.f13864a = integer a = 240，integers.xml）
const COLOR_ANIM_DURATION: number = 240;
// 原版 k6.f2591r1 隐藏进度的载体：@Trace 保证每帧进度写入只更新
// 读取该属性的位移节点（顶栏/底栏/网页视口），Index 整树不随帧重建。
@ObservedV2
class ToolbarAnimState {
    @Trace
    progress: number = 0;
}
class Index extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.settings = AppSettings.getInstance();
        this.systemBarsVisible = true;
        this.systemBarsHiddenByToolbar = false;
        this.animatedToolbarBg = '';
        this.tabStore = TabStore.getInstance();
        this.db = BrowserDb.getInstance();
        this.downloads = DownloadCoordinator.getInstance();
        this.mainNavStack = new NavPathStack();
        this.ready = false;
        this.showSearch = false;
        this.searchInitialText = '';
        this.showTabPanel = false;
        this.showMenu = false;
        this.showOpenHarmonyScanner = false;
        this.showFindBar = false;
        this.showAi = false;
        this.aiAttachment = null;
        this.aiInitThreadId = '';
        this.aiPanelHeightVp = 0;
        this.aiPanelWidthVp = 0;
        this.aiBackHandler = null;
        this.showMediaList = false;
        this.mediaList = [];
        this.exitHintTime = 0;
        this.gameModeBackTime = 0;
        this.downloadConfirm = null;
        this.showSavePage = false;
        this.savePageName = '';
        this.saveAsPdf = false;
        this.readAloudController = ReadAloudController.getInstance();
        this.showReadAloudPanel = false;
        this.readAloudFloatVisible = false;
        this.readAloudPlaying = false;
        this.readAloudTaskId = null;
        this.readAloudListener = (task: ReadAloudTask) => {
            this.onReadAloudTaskChanged(task);
        };
        this.snackbarText = '';
        this.snackbarActionText = '';
        this.snackbarCallback = null;
        this.snackbarTimer = -1;
        this.videoOverlay = VideoOverlayState.getInstance();
        this.insets = UiInsets.getInstance();
        this.isLandscape = false;
        this.landscapeListener = null;
        this.physicalLandscape = false;
        this.displayChangeCallback = (id: number): void => {
            this.refreshPhysicalOrientation();
            // 原版 k8()（onConfigurationChanged）方向变化即重算 Ya()：面板类（菜单/标签/查找条）
            // 的 N8() 宽与贴边距依赖窗口短边，旋转后必须重新发布，否则横屏残留竖屏尺寸。
            this.publishMenuMetrics();
        };
        this.foldStatusCallback = (status: display.FoldStatus): void => {
            const s = this.settings;
            let changed = false;
            if (status === display.FoldStatus.FOLD_STATUS_EXPANDED) {
                if (s.foldAutoPcMode && s.desktopAllSites !== 1) {
                    s.setDesktopAllSites(1);
                    changed = true;
                }
            }
            else if (status === display.FoldStatus.FOLD_STATUS_FOLDED) {
                if (s.foldAutoClosePcMode && s.desktopAllSites === 1) {
                    s.setDesktopAllSites(0);
                    changed = true;
                }
            }
            if (changed && s.foldPcModeCurrentPage) {
                try {
                    const tab = this.tabStore.current();
                    if (!tab.isHomePage()) {
                        tab.controller.refresh();
                    }
                }
                catch (error) {
                    console.error('refresh after fold pc mode change failed');
                }
            }
        };
        this.toolbarAnim = new ToolbarAnimState();
        this.toolbarShown = true;
        this.toolbarAnimRunning = false;
        this.fabVisible = false;
        this.fabAlpha = 0;
        this.fabOffsetX = 0;
        this.fabOffsetY = 0;
        this.fabAlignLeft = false;
        this.fabAlignRight = true;
        this.fabAlignTop = false;
        this.fabAlignBottom = true;
        this.fabCenterH = false;
        this.fabCenterV = false;
        this.fabMargin = 36;
        this.fabSize = 42;
        this.fabShown = false;
        this.fabDragBaseX = 0;
        this.fabDragBaseY = 0;
        this.fabFreeDrag = false;
        this.autoHideGesture = new AutoHideGesture(vp2px(8));
        this.topBarHeightVp = 0;
        this.bottomBarHeightVp = 0;
        this.autoHideHost = new IndexAutoHideHost(this);
        this.volumeKeyConsumed = false;
        this.volumeUpFunc = () => {
        };
        this.volumeDownFunc = () => {
        };
        this.showBookmarkPicker = false;
        this.fabLongPressTimer = -1;
        this.fabTouchDownTime = 0;
        this.fabTouchStartX = 0;
        this.fabTouchStartY = 0;
        this.fabAbsBaseX = 0;
        this.fabAbsBaseY = 0;
        this.fabAxisLock = 0;
        this.fabLastTouchX = 0;
        this.fabLastTouchY = 0;
        this.fabDirFlag = 0;
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.settings = AppSettings.getInstance();
        this.systemBarsVisible = true;
        this.animatedToolbarBg = '';
        this.tabStore = TabStore.getInstance();
        this.ready = false;
        this.showSearch = false;
        this.searchInitialText = '';
        this.showTabPanel = false;
        this.showMenu = false;
        this.showOpenHarmonyScanner = false;
        this.showFindBar = false;
        this.showAi = false;
        this.aiAttachment = null;
        this.aiInitThreadId = '';
        this.aiPanelHeightVp = 0;
        this.aiPanelWidthVp = 0;
        this.showMediaList = false;
        this.mediaList = [];
        this.exitHintTime = 0;
        this.gameModeBackTime = 0;
        this.downloadConfirm = null;
        this.showSavePage = false;
        this.savePageName = '';
        this.saveAsPdf = false;
        this.showReadAloudPanel = false;
        this.readAloudFloatVisible = false;
        this.readAloudPlaying = false;
        this.snackbarText = '';
        this.snackbarActionText = '';
        this.isLandscape = false;
        this.physicalLandscape = false;
        this.fabVisible = false;
        this.fabAlpha = 0;
        this.fabOffsetX = 0;
        this.fabOffsetY = 0;
        this.fabAlignLeft = false;
        this.fabAlignRight = true;
        this.fabAlignTop = false;
        this.fabAlignBottom = true;
        this.fabCenterH = false;
        this.fabCenterV = false;
        this.fabMargin = 36;
        this.fabSize = 42;
        this.fabFreeDrag = false;
        this.topBarHeightVp = 0;
        this.bottomBarHeightVp = 0;
        this.showBookmarkPicker = false;
        this.fabDirFlag = 0;
        this.resetMonitorsOnReuse();
    }
    // @Local 仅为让 @Monitor('settings.xxx') 的监听根成为合法状态变量
    // （官方约束：未被 @Local/@Param/@Provider/@Consumer/@Computed 装饰的变量无法被 @Monitor 监听）；
    // 仍持有 AppSettings 单例引用，不新建实例，初始化时机不变。
    @Local
    settings: AppSettings;
    // 用户拍板（2026-11-08）：两栏收起时同步隐藏系统状态栏/导航栏，
    // 避免「网页在下、状态栏在上」的重叠。这是刻意偏离原版的移植决策，
    // 原版 c8/k6.db() 只位移四个视图、不碰 l3.n(window,true)（仅菜单「全屏」触发）。
    // 反映系统栏当前是否可见：@Local 让 effectiveInset* 与布局随联动自动刷新。
    @Local
    systemBarsVisible: boolean;
    private systemBarsHiddenByToolbar: boolean;
    // 原版 k6.U0：工具栏当前背景色的动画值（Z7 尾部 ArgbEvaluator 240ms 渐变驱动）。
    // 空串 = 未初始化（首次直接落值不动画，对应原版 i13==i10 首帧路径）。
    @Local
    animatedToolbarBg: string;
    // 同上：@Monitor('tabStore.currentIndex') 的监听根需为状态变量
    @Local
    tabStore: TabStore;
    private db: BrowserDb;
    private downloads: DownloadCoordinator;
    private mainNavStack: NavPathStack;
    @Local
    ready: boolean;
    @Local
    showSearch: boolean;
    @Local
    searchInitialText: string;
    @Local
    showTabPanel: boolean;
    @Local
    showMenu: boolean;
    @Local
    showOpenHarmonyScanner: boolean;
    @Local
    showFindBar: boolean;
    @Local
    showAi: boolean;
    // b9/g 面板呈现参数（ba() 时计算）：附件、绑定线程、宽高
    @Local
    aiAttachment: AiAttachment | null;
    @Local
    aiInitThreadId: string;
    @Local
    aiPanelHeightVp: number;
    @Local
    aiPanelWidthVp: number;
    // e0 面板返回键处理（registerBack 注册）
    private aiBackHandler: (() => boolean) | null;
    @Local
    showMediaList: boolean;
    @Local
    mediaList: string[];
    @Local
    exitHintTime: number;
    // 游戏模式双击返回退出计时
    @Local
    gameModeBackTime: number;
    // 下载确认弹层（原版 mark/via/download/m.java）
    @Local
    downloadConfirm: PendingDownloadUi | null;
    // 保存网页弹窗（原版 k6.m0：标题/输入/保存为 PDF 复选框）
    @Local
    showSavePage: boolean;
    @Local
    savePageName: string;
    @Local
    saveAsPdf: boolean;
    // 朗读：悬浮控件/面板/Snackbar（原版 k6.xb/ha/p3）
    private readAloudController: ReadAloudController;
    @Local
    showReadAloudPanel: boolean;
    @Local
    readAloudFloatVisible: boolean;
    @Local
    readAloudPlaying: boolean;
    private readAloudTaskId: string | null;
    private readAloudListener: ReadAloudListener;
    @Local
    snackbarText: string;
    @Local
    snackbarActionText: string;
    private snackbarCallback: (() => void) | null;
    private snackbarTimer: number;
    // 全屏视频播放器（原版 k6.z/V + com.tuyafeng.support.widget.v）
    videoOverlay: VideoOverlayState;
    private insets: UiInsets;
    @Local
    isLandscape: boolean;
    private landscapeListener: mediaquery.MediaQueryListener | null;
    // 原版 k6.C1 = getConfiguration().orientation（设备物理方向），仅用于 Ya() 的布局映射：
    //   C1==2(横屏) 时布局 0→1、3→2。原版取系统方向，不取窗口宽高比；
    //   鸿蒙 PC/平板宽窗口的 mediaquery (orientation:landscape) 恒为真，会误把「传统」改成布局1。
    // 故单独用 display.Display.orientation 物理枚举判定（display.d.ts:929-966）。
    @Local
    physicalLandscape: boolean;
    private displayChangeCallback: (id: number) => void;
    // 折叠屏电脑模式三开关（实验页，仅可折叠设备注册）：
    // 「展开后打开」展开置全局电脑模式、「合上后关闭」合上关闭全局电脑模式，
    // 默认当前页不重载（后续页面 onPageBegin→applyUa 自动按新模式 UA 发请求）；
    // 「立即应用」开启时当前页在模式切换后立即刷新应用新模式
    private foldStatusCallback: (status: display.FoldStatus) => void;
    // ============ 自动隐藏操作栏（原版 fullscreenmode 三态 + GestureTouchEvent 竖滑） ============
    // 原版 k6.f2591r1：隐藏进度，0=显示 1=隐藏（初始 0.0，k6.java:284）；
    // db(p)（6969-6993）：顶栏 ty=-p*h、底栏 ty=+p*h、网页容器 ty=h*(1-p)（工具栏在上时）。
    // 原版每帧仅 setTranslationY 改 RenderNode；此处用 @ObservedV2/@Trace 细粒度状态对齐：
    // 进度每帧变化只刷新绑定它的三个位移节点，不触发整页重建（掉帧根因）。
    toolbarAnim: ToolbarAnimState;
    // 原版 k6.f2589q1：显示态（初始 true，k6.java:281）
    private toolbarShown: boolean;
    // 原版 k6.f2593s1：S7 动画期间防重入（X7 取消用）
    private toolbarAnimRunning: boolean;
    // 原版 k6.f2596u0：点击隐藏（模式2）的 FAB（f2594t0，帧动画 160ms 淡入）
    @Local
    fabVisible: boolean;
    @Local
    fabAlpha: number;
    @Local
    fabOffsetX: number;
    @Local
    fabOffsetY: number;
    @Local
    fabAlignLeft: boolean;
    @Local
    fabAlignRight: boolean;
    @Local
    fabAlignTop: boolean;
    @Local
    fabAlignBottom: boolean;
    // 原版 Ga()：既非 LEFT 也非 RIGHT → 水平居中；非 BOTTOM → 垂直居中
    @Local
    fabCenterH: boolean;
    @Local
    fabCenterV: boolean;
    @Local
    fabMargin: number;
    @Local
    fabSize: number;
    private fabShown: boolean;
    private fabDragBaseX: number;
    private fabDragBaseY: number;
    @Local
    fabFreeDrag: boolean;
    // 竖滑手势状态机（GestureTouchEvent 1:1，slop 用 8vp≈系统 touchSlop）
    private autoHideGesture: AutoHideGesture;
    // 原版 db(f) 位移基准 = 实测栏高（f2604y0/f2600w0.getHeight()）；由 onAreaChange 回填
    @Local
    topBarHeightVp: number;
    @Local
    bottomBarHeightVp: number;
    // 宿主实现（对象字面量需显式类型，拆为独立类避免 arkts-no-untyped-obj-literals）
    private autoHideHost: IndexAutoHideHost;
    // 音量键翻页（原版操作设定）：开启时消费音量上/下键滚动网页
    private volumeKeyConsumed: boolean;
    private volumeUpFunc: (event: InputKeyEvent) => void;
    private volumeDownFunc: (event: InputKeyEvent) => void;
    @Monitor('settings.volumePageFlip')
    onVolumePageFlipChange(): void {
        this.syncVolumeKeyConsumers();
    }
    // 设置变更（显示状态栏 / 全屏开关）时按当前两栏状态重算系统栏显隐
    @Monitor('settings.showStatusBar', 'settings.fullScreen')
    onSystemBarSettingChange(): void {
        const baseVisible = this.settings.showStatusBar && !this.settings.fullScreen;
        this.applySystemBarsVisible(baseVisible && !this.systemBarsHiddenByToolbar);
    }
    // 夜间态切换时同步系统栏内容明暗（原版 k6.Z7 → l3.p()/o()）
    @Monitor('settings.nightMode2')
    onNightModeChange(): void {
        this.syncSystemBarContentColor();
    }
    // 原版 Nb → Z7 触发链（e8/k0.java j0 → k6.Nb → Z7 的本端等价）：
    // 系统栏内容明暗跟随「工具栏当前实际背景」的亮度（k6.Z7 6566 g6.y.C 判定统一分发），
    // 非只跟随夜间开关。theme-color 自适应到深色网页、主页深色自设背景时必须切白色内容，
    // 否则黑字叠深底 → 状态栏时间/电量隐形。
    // darkContent 的取色口径与 Toolbar.toolbarAccent 完全一致（toolbarBackgroundColor +
    // resolveColorHex），保证「工具栏图标变白」与「状态栏文字变白」永远同帧。
    private syncSystemBarContentColor(): void {
        const win = AppStorage.get<window.Window>('mainWindow');
        if (win === undefined) {
            return;
        }
        const ctx = this.getUIContext().getHostContext() as common.UIAbilityContext;
        applySystemBarContentColor(win, systemBarDarkContent(this.tabStore.current(), this.settings, ctx));
        // 原版 Z7 尾部：配色变化触发 240ms 渐变（ValueAnimator + ArgbEvaluator）
        this.runToolbarColorAnimation();
    }
    // 原版 e8/k0.j0（页面回调 → k6.j0 → Nb）：网页 theme-color 落定即刷新配色。
    // @Monitor 路径不支持方法调用（tabStore.current().themeColor 非法），按原版回调架构
    // 由 TabWeb syncThemeColor 落定后经 onPageThemeColor 回调宿主。
    onTabThemeColorSettled(): void {
        this.syncSystemBarContentColor();
    }
    // 原版 Z7 尾部（k6.java:6610-6627）：背景色变化时 ValueAnimator + ArgbEvaluator
    // 240ms 渐变到新色（c4 回调逐帧 setBackgroundColor）；颜色没变则瞬切。本端用
    // animateTo 驱动 @Local 动画色，底栏容器与工具栏背景统一从这里取值。
    private runToolbarColorAnimation(): void {
        const tab = this.tabStore.current();
        if (tab === undefined) {
            return;
        }
        const targetHex = resolveColorHex(toolbarBackgroundColor(tab, this.settings), this.getUIContext().getHostContext() as common.UIAbilityContext);
        if (targetHex === this.animatedToolbarBg) {
            return;
        }
        // animateTo 闭包内改 @Local 状态即按 duration 补间（隐式动画），ArgbEvaluator 等价
        this.getUIContext().animateTo({ duration: COLOR_ANIM_DURATION, curve: Curve.Linear }, () => {
            this.animatedToolbarBg = targetHex;
        });
    }
    // 原版 f8/k 切标签 → k6.Nb：切标签后系统栏跟随新标签的工具栏背景
    @Monitor('tabStore.currentIndex')
    onCurrentTabChange(): void {
        this.syncSystemBarContentColor();
    }
    // 原版 k6.Nb：theme-color 开关/主页背景变化都会改变工具栏实际底色，系统栏跟随
    @Monitor('settings.toolbarColorAdapt', 'settings.homeBgColor')
    onToolbarBgSettingChange(): void {
        this.syncSystemBarContentColor();
    }
    private syncVolumeKeyConsumers(): void {
        if (this.settings.volumePageFlip && !this.volumeKeyConsumed) {
            try {
                const up: inputConsumer.KeyPressedConfig = {
                    key: KeyCode.KEYCODE_VOLUME_UP,
                    action: 1,
                    isRepeat: false
                };
                const down: inputConsumer.KeyPressedConfig = {
                    key: KeyCode.KEYCODE_VOLUME_DOWN,
                    action: 1,
                    isRepeat: false
                };
                this.volumeUpFunc = (_event: InputKeyEvent) => {
                    this.scrollCurrentPage(-1);
                };
                this.volumeDownFunc = (_event: InputKeyEvent) => {
                    this.scrollCurrentPage(1);
                };
                inputConsumer.on('keyPressed', up, this.volumeUpFunc);
                inputConsumer.on('keyPressed', down, this.volumeDownFunc);
                this.volumeKeyConsumed = true;
            }
            catch (error) {
                console.error('subscribe volume key failed');
            }
        }
        else if (!this.settings.volumePageFlip && this.volumeKeyConsumed) {
            try {
                inputConsumer.off('keyPressed', this.volumeUpFunc);
                inputConsumer.off('keyPressed', this.volumeDownFunc);
            }
            catch (error) {
                console.error('unsubscribe volume key failed');
            }
            this.volumeKeyConsumed = false;
        }
    }
    // 原版音量键翻页：按一屏高度滚动当前网页
    private scrollCurrentPage(direction: number): void {
        const tab = this.tabStore.current();
        if (tab.isHomePage()) {
            return;
        }
        try {
            tab.controller.runJavaScript(`window.scrollBy(0, ${direction} * window.innerHeight * 0.8)`);
        }
        catch (error) {
            console.error('volume page flip failed');
        }
    }
    aboutToAppear(): void {
        this.bootstrap();
        // 竖滑手势状态机绑定宿主（k6 构造 GestureTouchEvent(container, f8())）
        this.autoHideGesture.bind(this.autoHideHost);
        // 原版 Ya()：横屏时布局 0→1、3→2
        this.landscapeListener = this.getUIContext().getMediaQuery()
            .matchMediaSync('(orientation: landscape)');
        this.landscapeListener.on('change', (result: mediaquery.MediaQueryResult) => {
            this.isLandscape = result.matches;
            // 窗口宽高比变化即重算面板尺寸（N8() 依赖窗口短边；PC/平板分屏拖拽也走这里）
            this.publishMenuMetrics();
        });
        this.isLandscape = this.landscapeListener.matches;
        // 原版 C1：设备物理方向初值 + 旋转订阅（display.on('change') 在方向变化时回调）
        this.refreshPhysicalOrientation();
        try {
            display.on('change', this.displayChangeCallback);
        }
        catch (error) {
            console.error(`display.on change failed: ${error}`);
        }
        // 可折叠设备才注册折叠状态监听（foldStatusChange 仅折叠屏有意义）
        let foldable = false;
        try {
            foldable = display.isFoldable();
        }
        catch (error) {
            console.error(`display.isFoldable failed: ${error}`);
        }
        if (foldable) {
            try {
                display.on('foldStatusChange', this.foldStatusCallback);
            }
            catch (error) {
                console.error(`display.on foldStatusChange failed: ${error}`);
            }
        }
        emitter.on({ eventId: EXTERNAL_LINK_EVENT_ID }, (event: emitter.EventData) => {
            const data = event.data as Record<string, Object>;
            const linkUrl = data['linkUrl'];
            const external = data['external'];
            if (typeof linkUrl === 'string' && linkUrl !== '') {
                // 原版 b0.A ACTION_SEND → i0.v：分享文本走 URL 判定/搜索，不走外链确认
                if (data['sharedText'] === true) {
                    // EntryAbility 侧同时写了 AppStorage 兜底（getSharedData 异步，可能在订阅前完成），
                    // 这里立即消费并清空，避免 bootstrap 末尾再重复打开一次
                    AppStorage.setOrCreate('uia_launch_url', '');
                    AppStorage.setOrCreate('uia_launch_external', false);
                    AppStorage.setOrCreate('uia_shared_text', false);
                    this.openReceivedText(linkUrl);
                    return;
                }
                this.openExternalLink(linkUrl, external !== false);
            }
        });
        // 热启动 uia:// 内部命令（EntryAbility.onNewWant → AppStorage 'uia_internal_cmd'）
        emitter.on({ eventId: UIA_CMD_EVENT_ID }, () => {
            this.handleInternalCmd();
        });
        // 原版 q4.p.n（q4.java:1057-1065）：跨源重定向需询问时，TabWeb 拦住导航并投递请求，
        // 宿主层用 Snackbar 呈现「允许页面重定向到 %s 吗？」+「允许一次」（g6.n.t）。
        // 点击动作 = 原版 r4.a.u(str)：放行该次并 loadUrl 目标。
        emitter.on({ eventId: UIA_REDIRECT_EVENT_ID }, () => {
            const raw = AppStorage.get<string>('uia_redirect_request');
            if (typeof raw !== 'string' || raw === '') {
                return;
            }
            let req: Record<string, Object>;
            try {
                req = JSON.parse(raw) as Record<string, Object>;
            }
            catch (error) {
                return;
            }
            const tabId = req['tabId'];
            const targetUrl = req['url'];
            const message = req['message'];
            const actionText = req['action'];
            if (typeof tabId !== 'number' || typeof targetUrl !== 'string' ||
                typeof message !== 'string' || typeof actionText !== 'string') {
                return;
            }
            this.showSnackbar(message, actionText, (): void => {
                // 原版点击即消费：先清掉请求再放行，避免重复点击复用陈旧目标
                AppStorage.delete('uia_redirect_request');
                this.applyRedirectAllowOnce(tabId, targetUrl);
            });
        });
        // 原版 p8.w1(str)：站点设定页带 changed&1 返回时——
        //   1. 清该 WebView 的站点配置缓存标记（c8/i.f2217e 置 null）→ ArkWeb 无此标记，
        //      但 .javaScriptAccess/.imageAccess/.textZoomRatio 等均为响应式属性，settings 变更即重建；
        //   2. L0().s() → 重新应用站点设置（UA 由 onLoadIntercept/onPageBegin 的 applyUa 重设）；
        //   3. reload() 让新设置立刻生效。
        emitter.on({ eventId: UIA_SITE_CONF_CHANGED_EVENT_ID }, () => {
            const tabs = this.tabStore.tabs;
            for (let i = 0; i < tabs.length; i++) {
                if (tabs[i].isHomePage()) {
                    continue;
                }
                try {
                    tabs[i].controller.refresh();
                }
                catch (error) {
                    console.error('reload after site conf change failed');
                }
            }
        });
        emitter.on({ eventId: DOWNLOAD_CONFIRM_EVENT_ID }, (event: emitter.EventData) => {
            const data = event.data as Record<string, Object>;
            const kind = data['kind'];
            const guid = data['guid'];
            const url = data['url'];
            const fileName = data['fileName'];
            const size = data['size'];
            if (typeof url !== 'string' || typeof fileName !== 'string') {
                return;
            }
            // 网页内下载转自研引擎：带上触发页面 Referer 与 Web UA，保证登录态下载
            let referer = '';
            let pageUa = '';
            try {
                const currentTab = this.tabStore.current();
                referer = currentTab.url;
                pageUa = currentTab.controller.getUserAgent();
            }
            catch (error) {
            }
            this.downloadConfirm = new PendingDownloadUi(kind === 'blob' ? 'blob' : (kind === 'url' ? 'url' : 'web'), typeof guid === 'string' ? guid : '', url, fileName, typeof size === 'number' ? size : 0, referer, pageUa);
        });
        // 主页模式=书签：新标签打开书签页（原版 via://bookmark）
        emitter.on({ eventId: OPEN_BOOKMARKS_EVENT_ID }, () => {
            this.openPage('bookmarks');
        });
        // v7.5.0 对齐：blob 传输 toast（开始/错误码 B00-B07，原版 DownloadController.O）
        emitter.on({ eventId: BLOB_TOAST_EVENT_ID }, (event: emitter.EventData) => {
            const data = event.data as Record<string, Object>;
            const key = data['key'];
            const code = data['code'];
            if (typeof key !== 'string') {
                return;
            }
            const context = this.getUIContext().getHostContext();
            if (context === undefined) {
                return;
            }
            this.getUIContext().getPromptAction().showToast({
                message: blobToastText(context as common.UIAbilityContext, key, typeof code === 'number' ? code : -1),
                duration: 2500
            });
        });
        // 下载通知点击：打开下载页
        emitter.on({ eventId: OPEN_DOWNLOADS_EVENT_ID }, () => {
            this.openPage('downloads');
        });
        // 朗读任务监听（原版 k6.va：I1.b(d) → xb）
        this.readAloudController.addListener(this.readAloudListener);
    }
    aboutToDisappear(): void {
        if (this.landscapeListener !== null) {
            this.landscapeListener.off('change');
            this.landscapeListener = null;
        }
        try {
            display.off('change', this.displayChangeCallback);
        }
        catch (error) {
            console.error(`display.off change failed: ${error}`);
        }
        try {
            display.off('foldStatusChange', this.foldStatusCallback);
        }
        catch (error) {
            console.error(`display.off foldStatusChange failed: ${error}`);
        }
        this.readAloudController.removeListener(this.readAloudListener);
        ReadAloudEngine.getInstance().shutdown();
        this.syncVolumeKeyConsumers();
        this.tabStore.snapshot(this.settings);
        this.settings.persistAdBlockTotal();
    }
    // 原版 k6.u() + z8/w2 + z8/b0.Q()：via://(v://) 内部命令全量分发（深链/Trampoline 入口）
    // 原版 W9() → a8.k.o3()：打开书签快捷选择对话框（菜单长按书签 / 工具栏动作 30）。
    // 与「书签管理页」不同：这是从当前页快速挑一个书签在新标签打开的对话框。
    @Local
    showBookmarkPicker: boolean;
    private openBookmarkDialog(): void {
        this.showBookmarkPicker = true;
    }
    // 原版 k6.Ua()（k6.java:5994-6023）书签对话框选中后的落地：
    //   r4.a aVarD = this.L0.d();
    //   if (aVarD == null || z11) { this.f2580m0.i1(strV, true); }   // 无当前标签才新开
    //   else { aVarD.v(strV); aVarD.o(); }                             // 否则由当前标签加载
    // 书签对话框走 Ra(str) → Ta(str,false) → Ua(str,false,false)，即 z11=false，
    // 故**当前标签存在时用当前标签打开**，不是新标签。
    private navigateFromBookmarkPicker(url: string): void {
        if (url === '') {
            return;
        }
        const current: TabItem = this.tabStore.current();
        if (current === null || current === undefined) {
            this.tabStore.newTabAt(url, false);
            return;
        }
        this.tabStore.navigate(url);
    }
    // 原版 k6.d9()（6945-6953）：点击地址栏左图标前，若当前有面板/内部页面栈非空，
    // 先弹栈关面板（pb() + h9()）并 return true 拦截本次点击。
    // 调用点：k6.java:676-690（f.a() 里 id==n0.f9702v 分支先 `if (k6.this.d9()) return;`）。
    // 弹层优先级直接复用现有 onBackPress 的处理顺序。
    private closeTopPanelsForLeftIcon(): boolean {
        if (this.showMenu) {
            this.showMenu = false;
            return true;
        }
        if (this.showTabPanel) {
            this.showTabPanel = false;
            return true;
        }
        if (this.showSearch) {
            this.showSearch = false;
            return true;
        }
        if (this.showAi) {
            if (this.aiBackHandler !== null) {
                this.aiBackHandler();
            }
            else {
                this.showAi = false;
            }
            return true;
        }
        if (this.showMediaList) {
            this.showMediaList = false;
            return true;
        }
        if (this.showBookmarkPicker) {
            this.showBookmarkPicker = false;
            return true;
        }
        if (this.showFindBar) {
            this.showFindBar = false;
            try {
                this.tabStore.current().controller.clearMatches();
            }
            catch (error) {
            }
            return true;
        }
        return false;
    }
    private handleInternalCmd(): void {
        const raw = AppStorage.get<string>('uia_internal_cmd') ?? '';
        if (raw === '') {
            return;
        }
        AppStorage.setOrCreate('uia_internal_cmd', '');
        const cmd = parseUiaDeepLink(raw);
        if (cmd === null) {
            return;
        }
        switch (cmd.kind) {
            // k6.u 8657：v://bookmarks[/?folder=&folderName=] → 书签页；folder 有值时进对应文件夹
            case UiaCmdKind.BOOKMARKS:
                if (cmd.folder !== '' && !Number.isNaN(Number(cmd.folder))) {
                    this.openBookmarksAtFolder(Number(cmd.folder), cmd.folderName);
                }
                else {
                    this.openPage('bookmarks');
                }
                break;
            // k6.u 8641：v://history → fa() 历史页
            case UiaCmdKind.HISTORY:
                this.openPage('history');
                break;
            // k6.u 8649：v://downloader → ca() 下载页
            case UiaCmdKind.DOWNLOADER:
                this.openPage('downloads');
                break;
            // k6.u 8628：v://skins → lb.k 皮肤页
            case UiaCmdKind.SKINS:
                this.openPage('skinPage');
                break;
            // z8/b0.Q "log" → s1(6)：log.html → netLog（na.r1 空记录守卫）
            case UiaCmdKind.LOG:
                if (this.tabStore.current().networkLogs.length === 0) {
                    this.getUIContext().getPromptAction().showToast({
                        message: { "id": 16777471, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: 2500
                    });
                    break;
                }
                this.mainNavStack.pushPathByName('netLog', '', true);
                break;
            // z8/b0.Q "offline" → s1(7)：save.html 离线页面
            case UiaCmdKind.OFFLINE:
                this.openPage('offlinePage');
                break;
            // z8/b0.Q "about" → s1(4)：about.html → 关于
            case UiaCmdKind.ABOUT:
                this.openPage('settingsAbout');
                break;
            // z8/b0.Q "home" → V0()：回主页
            case UiaCmdKind.HOME:
                if (!this.tabStore.current().isHomePage()) {
                    this.tabStore.gotoHome();
                }
                else {
                    // 原版 k6.ra case4（8269-8271）：回主页动作 → ub() 前段 → na()。
                    // 主页已显示时同样恢复操作栏（ub: 8718-8725 非隐藏或进度>0 → S7(true)）
                    this.showToolbarsForPage();
                }
                break;
            // k6.u 8632：v://search 空 q → na() 打开搜索；带 q → Ta(q,true) 默认引擎搜索
            case UiaCmdKind.SEARCH:
                if (cmd.query === '') {
                    this.searchInitialText = '';
                    this.showSearch = true;
                }
                else {
                    this.tabStore.navigate(buildSearchUrl(this.settings.engineKey, this.settings.activeEngineTemplate(), cmd.query));
                }
                break;
            // k6.u 8653：v://readaloud → ha() 朗读当前页
            case UiaCmdKind.READ_ALOUD:
                this.startReadAloud();
                break;
            // k6.u 8577：history:// → s1(3) 历史页
            case UiaCmdKind.HISTORY_URI:
                this.openPage('history');
                break;
            // k6.u 8567：folder://X → Z9(解码X) 按名称定位书签文件夹后进入（找不到落根目录）
            case UiaCmdKind.FOLDER: {
                let folderId = 0;
                let folderTitle = '';
                try {
                    folderTitle = decodeURIComponent(cmd.url);
                }
                catch (error) {
                    folderTitle = cmd.url;
                }
                if (folderTitle !== '') {
                    BrowserDb.getInstance().listAllBookmarkFolders().then((folders: BookmarkFolderRec[]) => {
                        for (let i = 0; i < folders.length; i++) {
                            if (folders[i].title === folderTitle) {
                                this.openBookmarksAtFolder(folders[i].id, folders[i].title);
                                return;
                            }
                        }
                        this.openPage('bookmarks');
                    }).catch(() => {
                        this.openPage('bookmarks');
                    });
                }
                else {
                    this.openPage('bookmarks');
                }
                break;
            }
            // k6.u 8598 / 8612：拦截页 / 错误页「继续」跳转。两条分支守卫不同：
            //  · blocker/jump（k6.java:8598-8609）：i6.i0.s(url) 为真才打开 ——
            //    严格 http:// 或 https:// 前缀（i6/i0.java:481-486 = m() 或 n()）。
            //  · error/jump（k6.java:8612-8622）：非空且 !i6.i0.p(url) 才打开 ——
            //    p()（i6/i0.java:347-356）判前 11 字符是否为 javascript:，**明确阻止**。
            // 早期实现无条件 navigate，既能被 javascript: 注入（error/jump），
            // 也与原版「非 http(s) 不跳」不符。
            case UiaCmdKind.BLOCKER_JUMP:
            case UiaCmdKind.ERROR_JUMP: {
                // DeepLink 解析层已按各自守卫过滤（isStrictHttp / isJavaScriptUrl），
                // 此处再兜一层，避免将来有人绕过 parseUiaDeepLink 直接构造 cmd
                const jumpUrl: string = cmd.url;
                if (jumpUrl === '' || isJavaScriptUrl(jumpUrl)) {
                    break;
                }
                if (cmd.kind === UiaCmdKind.BLOCKER_JUMP && !isStrictHttp(jumpUrl)) {
                    break;
                }
                this.tabStore.navigate(jumpUrl);
                break;
            }
            // k6.u 8624：v://scanner → ga() 扫码（与菜单「扫描二维码」同一管线）
            case UiaCmdKind.SCANNER:
                this.startScan();
                break;
            // k6.u 8669：v://translator/translate?text= → Eb(text) 翻译文本弹窗（f8.w0）
            case UiaCmdKind.TRANSLATE_TEXT:
                TranslateState.getInstance().open(cmd.text);
                break;
            // k6.u 8682：v://tabs/restore?ids=&selected= → F1(ids, selected) 按 id 恢复标签并选中
            case UiaCmdKind.TABS_RESTORE:
                this.tabStore.restoreByIds(cmd.ids, cmd.selected);
                break;
            // z8/b0.Q() 默认 id5 → u9/d.java:129 catalog.html：站点目录页（6 入口）
            case UiaCmdKind.CATALOG:
                this.openPage('catalog');
                break;
            // 原版 k6.u 8582-8588：thunder:// / qqdl:// / flashget:// → z8.b0.D 解出直链后
            //   mb(new e.b().j(直链).k(L1).c("attachment").d(-1).b()) 走下载管线
            case UiaCmdKind.SCHEME_DOWNLOAD: {
                const link: string = cmd.url;
                if (link !== '') {
                    let pageUa = '';
                    try {
                        pageUa = this.tabStore.current().controller.getUserAgent();
                    }
                    catch (error) {
                        pageUa = '';
                    }
                    this.downloads.requestUrlDownload(link, this.tabStore.current().url, pageUa, '');
                }
                break;
            }
            // 原版 k6.u 8589-8591：baidubox:// 系列 → 直接 return true（什么都不做）；
            // thunder/qqdl/flashget 解出空直链时同样已消费
            case UiaCmdKind.SCHEME_IGNORED:
                break;
            // 原版 k6.u 8592-8596：file:// 且扩展名 pdf → g6.i.h(za.g.class, pdfPath)
            // PdfViewerPage 的 param 是沙箱文件路径（同 TabWeb.openPdfPreview 的
            // 「去 file:// 前缀 + decodeURIComponent」换算），不是 URI
            case UiaCmdKind.SCHEME_PDF: {
                let pdfPath: string = cmd.url.substring('file://'.length);
                try {
                    pdfPath = decodeURIComponent(pdfPath);
                }
                catch (error) {
                    pdfPath = cmd.url.substring('file://'.length);
                }
                if (pdfPath !== '') {
                    this.mainNavStack.pushPathByName('pdfViewer', pdfPath, true);
                }
                break;
            }
            default:
                break;
        }
    }
    // 原版 restoreclosedtabs=2：启动时优先询问是否恢复未关闭标签
    private askPendingRestore(): void {
        const pending = AppStorage.get<string>('uia_pending_restore_tabs') ?? '';
        if (pending === '') {
            return;
        }
        const activeIndex = AppStorage.get<number>('uia_pending_restore_index') ?? 0;
        showViaConfirm(this.getUIContext(), {
            message: { "id": 16777789, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            primaryButton: {
                value: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: () => {
                }
            },
            secondaryButton: {
                value: { "id": 16777787, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: () => {
                    try {
                        const saved = JSON.parse(pending) as SavedTab[];
                        this.tabStore.restoreSaved(saved, activeIndex);
                    }
                    catch (error) {
                        console.error(`restore pending tabs failed: ${error instanceof Error ? error.message : String(error)}`);
                    }
                    finally {
                        AppStorage.setOrCreate('uia_pending_restore_tabs', '');
                        AppStorage.setOrCreate('uia_pending_restore_index', 0);
                    }
                }
            },
            cancel: () => {
            },
            autoCancel: false
        });
    }
    private async bootstrap(): Promise<void> {
        const context = this.getUIContext().getHostContext();
        if (context === undefined) {
            console.error('host context unavailable');
            return;
        }
        await this.settings.init(context);
        // v7.5.0 对齐（原版 la/d 启动即装 x8/j0.d）：确保内置整页翻译脚本存在（id -101）
        ensureBuiltinTranslateScript(context as common.UIAbilityContext, this.settings);
        // 日志文件服务：开关状态读自 AppSettings，注入 Logger 的写盘 sink 与详细日志判定
        LogFileService.getInstance().init(context as common.UIAbilityContext);
        Logger.setFileSink((level: string, tag: string, message: string): void => {
            LogFileService.getInstance().append(level, tag, message);
        });
        Logger.setVerboseGate((): boolean => LogFileService.getInstance().isVerbose());
        this.syncVolumeKeyConsumers();
        this.setupImmersiveWindow();
        // 原版 k6.m9（7633-7643）：Y0 = r2()==2（点击隐藏模式）→ Jb/Ya 初始化工具栏
        this.initFabPosition();
        applyOrientationSetting(context);
        this.db.init(context).catch((error: BusinessError) => {
            console.error(`database initialization failed: ${error.message}`);
        });
        CopilotStore.getInstance().init(context).catch((error: BusinessError) => {
            console.error(`copilot initialization failed: ${error.message}`);
        });
        this.downloads.register(context);
        // v7.5.0 对齐：blob: 下载分片接收通道（原版 download/i + q9）
        BlobDownloader.getInstance().register(context as common.UIAbilityContext);
        const adBlocker = AdBlocker.getInstance();
        adBlocker.init(this.settings);
        try {
            const rawRules = await context.resourceManager.getRawFileContent('simple.txt');
            const decoder = util.TextDecoder.create('utf-8');
            adBlocker.setBuiltinRules(decoder.decodeToString(rawRules).split('\n'));
        }
        catch (error) {
            console.error(`load builtin ad rules failed: ${error instanceof Error ? error.message : String(error)}`);
            adBlocker.setBuiltinRules([]);
        }
        await this.tabStore.init(this.settings);
        this.handleInternalCmd();
        this.askPendingRestore();
        if (AppStorage.get<boolean>('uia_open_downloads') === true) {
            AppStorage.setOrCreate('uia_open_downloads', false);
            this.openPage('downloads');
        }
        this.ready = true;
        this.loadPostStartupServices(context, adBlocker);
        const launchUrl = AppStorage.get<string>('uia_launch_url') ?? '';
        if (launchUrl !== '') {
            AppStorage.setOrCreate('uia_launch_url', '');
            const launchExternal = AppStorage.get<boolean>('uia_launch_external') ?? false;
            AppStorage.setOrCreate('uia_launch_external', false);
            const launchSharedText = AppStorage.get<boolean>('uia_shared_text') ?? false;
            AppStorage.setOrCreate('uia_shared_text', false);
            if (launchSharedText) {
                this.openReceivedText(launchUrl);
            }
            else {
                this.openExternalLink(launchUrl, launchExternal);
            }
        }
    }
    private loadPostStartupServices(context: common.Context, adBlocker: AdBlocker): void {
        CopilotStore.getInstance().init(context).catch((error: BusinessError) => {
            console.error(`copilot initialization failed: ${error.message}`);
        });
        this.loadSubscriptionRules(context, adBlocker).catch((error: BusinessError) => {
            console.error(`load subscription rules failed: ${error.message}`);
        });
    }
    private async loadSubscriptionRules(context: common.Context, adBlocker: AdBlocker): Promise<void> {
        const manager = RuleSubManager.getInstance();
        await manager.loadEnabledInto(context, this.settings.ruleSubscriptions, adBlocker);
        const updated = await manager.maybeAutoUpdate(context, this.settings.ruleSubscriptions, this.settings.ruleAutoUpdate);
        if (updated === null) {
            return;
        }
        for (let i = 0; i < updated.length; i++) {
            this.settings.updateRuleSubEntry(updated[i].key, updated[i].ruleCount, updated[i].lastUpdate);
        }
        await manager.loadEnabledInto(context, this.settings.ruleSubscriptions, adBlocker);
    }
    // 原版 z8/b0.A ACTION_SEND 分支 → i6.i0.v 产出候选串 → na.l（c8/na.java:435-520）：
    //   1) i0.t(str) 为真（严格 URL）→ i0.p(str)（javascript:）则按引擎搜索，否则直开；
    //   2) 否则用 i6.g0.e 从文本中抽 URL：0 条 → 按引擎搜索；1 条 → 直开该条；
    //      多条 → 弹选择框（k6.P，标题「提示」+ 正文原文 + 逐条 + 「打开全部」）。
    // 直开统一走 na.y（c8/na.java:595-619）：严格 http(s) 且已有同 URL 标签时切过去，不重复开。
    private openReceivedText(text: string): void {
        const trimmed = text.trim();
        if (trimmed === '') {
            return;
        }
        if (isUrlLike(trimmed)) {
            if (isJavaScriptUrl(trimmed)) {
                this.navigateBySearch(trimmed);
                return;
            }
            this.openIncomingUrl(trimmed);
            return;
        }
        const found = extractUrlsFromText(trimmed);
        if (found.length === 0) {
            this.navigateBySearch(trimmed);
            return;
        }
        if (found.length === 1) {
            this.openIncomingUrl(found[0]);
            return;
        }
        this.showIncomingUrlChooser(trimmed, found);
    }
    private navigateBySearch(query: string): void {
        this.tabStore.navigate(buildSearchUrl(this.settings.engineKey, this.settings.activeEngineTemplate(), query));
    }
    // 原版 na.y：严格 http(s) 且已有同 URL 标签 → 切换；否则新开标签。
    // 其余 scheme（file:/data:/about: 等）不比重复，直接新开。
    private openIncomingUrl(url: string): void {
        if (isStrictHttp(url)) {
            const index = this.tabStore.indexOfUrl(url);
            if (index >= 0) {
                this.tabStore.switchTo(index);
                return;
            }
        }
        this.openExternalLink(url, false);
    }
    // 原版 k6.P（c8/k6.java:7972-7994）：多条 URL 选择框。
    // 标题 x7.u.g6「提示」，正文为原文；点单条 = na.i1(url, true)（后台新标签，留在弹窗继续挑）；
    // 确定钮 x7.u.oy「打开全部」= k6.j3 逐条新标签、最后一条前台。
    private showIncomingUrlChooser(text: string, urls: string[]): void {
        const sheets: SheetInfo[] = [];
        for (let i = 0; i < urls.length; i++) {
            const url = urls[i];
            sheets.push({
                title: url,
                action: (): void => {
                    this.openIncomingUrlInNewTab(url, true);
                }
            });
        }
        sheets.push({
            title: { "id": 16777630, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            action: (): void => {
                for (let i = 0; i < urls.length; i++) {
                    this.openIncomingUrlInNewTab(urls[i], i < urls.length - 1);
                }
            }
        });
        ActionSheet.show({
            title: '提示',
            message: text,
            sheets: sheets
        });
    }
    // 原版 na.i1(url, background) → g1(str, background, L0()+1)：新标签，
    // background=true 时不切前台（用户可继续在弹窗里挑下一条）
    private openIncomingUrlInNewTab(url: string, background: boolean): void {
        this.tabStore.newTabAt(url, background);
    }
    // 原版 z8/b0.A() VIEW 分支 → k6.c0 → k6.u()：外部链接先过内部命令分发器。
    // 原版 k6.u()（8562-8687）本身就是所有 URL 的入口：先判 v:// 内部命令，
    // 不匹配再走 8581-8597 的特殊 scheme（thunder/qqdl/flashget 下载、baidubox 忽略、
    // file://*.pdf 内置查看器），最后才 V9() 交给系统 Intent。
    // 因此外部入口必须先尝试 parseUiaDeepLink，命中即按命令处理，未命中才开标签。
    private openExternalLink(url: string, external: boolean): void {
        const cmd = parseUiaDeepLink(url);
        if (cmd === null) {
            // 非 v://、非特殊 scheme → 原版 na.l 477-497 → k6.u → V9()：mailto/tel/sms/magnet/
            // intent:///自定义 scheme 按档位拉起外部应用，其余（http(s) 等）才开标签
            const launch = parseAppLaunch(url);
            if (launch !== null) {
                dispatchAppLaunch(this.getUIContext(), this.settings, launch, this.tabStore.current().url);
                return;
            }
            this.tabStore.navigate(url);
            return;
        }
        if (cmd.kind === UiaCmdKind.SCHEME_DOWNLOAD) {
            let pageUa = '';
            try {
                pageUa = this.tabStore.current().controller.getUserAgent();
            }
            catch (error) {
                pageUa = '';
            }
            this.downloads.requestUrlDownload(cmd.url, '', pageUa, '');
            return;
        }
        if (cmd.kind === UiaCmdKind.SCHEME_IGNORED) {
            return;
        }
        if (cmd.kind === UiaCmdKind.SCHEME_PDF) {
            this.openPdfViewer(cmd.url);
            return;
        }
        // 其余 v:// 内部命令（含未知 → CATALOG、NONE → 无动作）统一交给同一分发器，
        // 绝不再把 v://xxx 当网页 URL 塞进标签（原版 k6.u 对这些分支一律 return true）
        AppStorage.setOrCreate('uia_internal_cmd', url);
        this.handleInternalCmd();
    }
    // 原版 k6.u 8592-8596：file:// 且扩展名 pdf → g6.i.h(za.g.class, "pdfPath", str)。
    // PdfViewerPage 的 param 是沙箱文件路径（与 TabWeb.openPdfPreview 同口径换算），不是 URI。
    private openPdfViewer(fileUri: string): void {
        let pdfPath: string = fileUri.substring('file://'.length);
        try {
            pdfPath = decodeURIComponent(pdfPath);
        }
        catch (error) {
            pdfPath = fileUri.substring('file://'.length);
        }
        if (pdfPath !== '') {
            this.mainNavStack.pushPathByName('pdfViewer', pdfPath, true);
        }
    }
    private setupImmersiveWindow(): void {
        const win = AppStorage.get<window.Window>('mainWindow');
        if (win === undefined) {
            return;
        }
        // 窗口背景色同步页面底色：旋转空帧不露白（详见 applyWindowBackgroundColor 注释）。
        // 夜间切换走 settings.addNightListener 统一刷新。
        applyWindowBackgroundColor(win);
        // 基础值由设置决定；若此刻两栏已收起，则按拍板联动一并隐藏
        const baseVisible = this.settings.showStatusBar && !this.settings.fullScreen;
        this.applySystemBarsVisible(baseVisible && !this.systemBarsHiddenByToolbar);
        // 原版 k6.Z7 尾部 l3.p()/o()：系统栏内容明暗跟随工具栏实际背景亮度（夜间态强制白）
        this.syncSystemBarContentColor();
        this.insets.refresh(win);
        try {
            win.on('avoidAreaChange', () => {
                this.insets.refresh(win);
            });
        }
        catch (error) {
            console.error('watch avoidAreaChange failed');
        }
        // 夜间切换后窗口背景随 colorMode 重新解析（page_bg base/dark 两套）
        this.settings.addNightListener(() => {
            applyWindowBackgroundColor(win);
            // 夜间态变化同帧刷新系统栏内容明暗（原版 k6.Hb 夜间切换 → Nb 链）
            this.syncSystemBarContentColor();
        });
    }
    // 系统栏显隐统一入口（原版 z8/l3.n(window,true) 的 hide(systemBars()) 等价：
    // 状态栏+导航栏整体切换）。仅当期望值变化时才调用窗口接口。
    private applySystemBarsVisible(visible: boolean): void {
        if (visible === this.systemBarsVisible) {
            return;
        }
        this.systemBarsVisible = visible;
        const win = AppStorage.get<window.Window>('mainWindow');
        if (win === undefined) {
            return;
        }
        applyStatusBarVisible(win, visible);
    }
    // 用户拍板联动：两栏收起（隐藏落定）→ 隐藏系统栏；两栏恢复显示 → 还原。
    // 还原时尊重设置：showStatusBar=false 或 fullScreen=true 时本就不显示。
    private syncSystemBarsForToolbar(hidden: boolean): void {
        this.systemBarsHiddenByToolbar = hidden;
        const baseVisible = this.settings.showStatusBar && !this.settings.fullScreen;
        this.applySystemBarsVisible(baseVisible && !hidden);
    }
    onBackPress(): boolean {
        // 原版 k6 返回键：全屏视频时 V() 退出全屏播放
        if (this.videoOverlay.active) {
            this.videoOverlay.requestExit();
            return true;
        }
        // 原版返回键：Fragment 栈顶 f8.w0 翻译面板先出栈
        if (TranslateState.getInstance().visible) {
            TranslateState.getInstance().close();
            return true;
        }
        if (this.showMediaList) {
            this.showMediaList = false;
            return true;
        }
        if (this.showSearch) {
            this.showSearch = false;
            return true;
        }
        if (this.showAi) {
            // 原版 b9/g.onBackPressed：交由 e0 的返回键处理（panelBack）
            if (this.aiBackHandler !== null) {
                this.aiBackHandler();
            }
            else {
                this.showAi = false;
            }
            return true;
        }
        if (this.showMenu) {
            this.showMenu = false;
            return true;
        }
        if (this.showTabPanel) {
            this.showTabPanel = false;
            return true;
        }
        if (this.showFindBar) {
            this.showFindBar = false;
            try {
                this.tabStore.current().controller.clearMatches();
            }
            catch (error) {
                console.error('clearMatches failed');
            }
            return true;
        }
        // 原版游戏模式：1500ms 内双击退出，首次提示 R5「再按一次返回键退出游戏模式」，第二次 bb(false) 关闭
        if (this.settings.gameMode) {
            const now = Date.now();
            if (now - this.gameModeBackTime < 1500) {
                this.gameModeBackTime = 0;
                this.settings.setGameMode(false);
                this.getUIContext().getPromptAction().showToast({ message: { "id": 16777420, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: 1500 });
                // 原版 bb(false)（6822-6844）→ else 分支 → g9()：退出游戏模式隐藏操作栏（模式2）
                this.hideToolbarsForPage();
            }
            else {
                this.gameModeBackTime = now;
                this.getUIContext().getPromptAction().showToast({ message: { "id": 16777746, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: 1500 });
            }
            return true;
        }
        const tab = this.tabStore.current();
        // 原版隐身会话（f2583n1，k6.I9:4483-4494）：可后退则后退，多标签关当前标签（B0），否则结束会话
        if (this.tabStore.sessionIncognito && tab.incognito) {
            if (this.tabStore.canGoBack(tab)) {
                this.tabStore.goBack(tab);
                return true;
            }
            if (this.tabStore.tabs.length > 1) {
                this.tabStore.closeTab(this.tabStore.currentIndex);
                return true;
            }
            this.tabStore.exitIncognitoSession(false);
            return true;
        }
        if (!tab.isHomePage()) {
            // 原版 k6.I9(4496-4498) → U8：可后退则后退（加载中先 stop）；
            // 不可后退且非主页 → 关闭当前标签（f2580m0.B0()）
            this.tabStore.goBack(tab);
            return true;
        }
        // 主页且多标签 → 关当前标签（k6.I9:4500-4501）
        if (this.tabStore.tabs.length > 1) {
            this.tabStore.closeTab(this.tabStore.currentIndex);
            return true;
        }
        const now = Date.now();
        if (now - this.exitHintTime < EXIT_INTERVAL) {
            // 原版 k6.i9()：双击返回显式退出 → na.r0()（z8/h0.c）执行退出清除
            emitter.emit({ eventId: EXIT_CLEAR_EVENT_ID }, { data: {} });
            return false;
        }
        this.exitHintTime = now;
        this.getUIContext().getPromptAction().showToast({ message: { "id": 16777745, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: 1500 });
        return true;
    }
    // ===== 原版 PC 键盘快捷键（mark/via/Shell.dispatchKeyEvent → c8/k6.n8 → L9/M9）=====
    // 原版 k6.n8：宿主按键分发入口（onInterceptKeyEvent / onKeyEvent 双通道共用）
    private handlePcKey(event: KeyEvent): boolean {
        if (event.type !== KeyType.Down) {
            return false;
        }
        const ctrl = this.pcModifierDown(event, 'Ctrl');
        const alt = this.pcModifierDown(event, 'Alt');
        const shift = this.pcModifierDown(event, 'Shift');
        return this.dispatchPcKey(event.keyCode, ctrl, alt, shift);
    }
    // KeyEvent.getModifierKeyState（API 12）：查询 Ctrl/Alt/Shift 按下态
    private pcModifierDown(event: KeyEvent, modifier: string): boolean {
        try {
            if (event.getModifierKeyState !== undefined) {
                return event.getModifierKeyState([modifier]);
            }
        }
        catch (error) {
            console.error('getModifierKeyState failed');
        }
        return false;
    }
    // 原版 k6.w9()：Fragment 栈空（无弹层）才进入快捷键主流程
    private pcOverlayOpen(): boolean {
        return this.showMenu || this.showSearch || this.showTabPanel || this.showFindBar || this.showAi ||
            this.showMediaList || this.downloadConfirm !== null || this.showReadAloudPanel ||
            TranslateState.getInstance().visible;
    }
    // 主场景：无弹层且未进入设置等二级页（原版设置页为独立 Activity，k6 不可见不处理）
    private pcMainScene(): boolean {
        return !this.pcOverlayOpen() && this.mainNavStack.size() === 0;
    }
    // 原版 k6.n8 弹层分支：仅 ESC（keyCode 111 → d9/e1）关闭顶层弹层，其余按键放行
    private pcEscape(): void {
        if (this.pcOverlayOpen()) {
            this.pcCloseTopOverlay();
        }
        // 原版 L9 case 111：无弹层时消费、无动作
    }
    // 关闭顶层弹层（顺序与 onBackPress 一致）
    private pcCloseTopOverlay(): void {
        // f8.w0 翻译面板：Fragment 栈顶，最先关闭
        if (TranslateState.getInstance().visible) {
            TranslateState.getInstance().close();
            return;
        }
        if (this.showMediaList) {
            this.showMediaList = false;
            return;
        }
        if (this.showSearch) {
            this.showSearch = false;
            return;
        }
        if (this.showAi) {
            if (this.aiBackHandler !== null) {
                this.aiBackHandler();
            }
            else {
                this.showAi = false;
            }
            return;
        }
        if (this.showMenu) {
            this.showMenu = false;
            return;
        }
        if (this.showTabPanel) {
            this.showTabPanel = false;
            return;
        }
        if (this.showFindBar) {
            this.showFindBar = false;
            try {
                this.tabStore.current().controller.clearMatches();
            }
            catch (error) {
                console.error('clearMatches failed');
            }
            return;
        }
        if (this.downloadConfirm !== null) {
            const info = this.downloadConfirm;
            if (info.kind === 'web') {
                this.downloads.cancelPendingDownload(info.guid);
            }
            else if (info.kind === 'blob') {
                // v7.5.0 对齐：blob 确认前无传输态
            }
            else {
                this.downloads.cancelPendingUrlDownload();
            }
            this.downloadConfirm = null;
            return;
        }
        if (this.showReadAloudPanel) {
            this.showReadAloudPanel = false;
        }
    }
    // 原版 k6.L9：主场景 keyCode → 动作 1:1（Ctrl/Alt/F 系全量分支）
    private dispatchPcKey(keyCode: number, ctrl: boolean, alt: boolean, shift: boolean): boolean {
        if (keyCode === KeyCode.KEYCODE_ESCAPE) {
            this.pcEscape();
            return true;
        }
        if (this.pcOverlayOpen() || this.mainNavStack.size() > 0) {
            return false;
        }
        if (keyCode === KeyCode.KEYCODE_HOME) {
            // 原版 case 3：Alt+Home → na.V0() 回主页
            if (alt) {
                this.pcGotoHome();
                return true;
            }
            return false;
        }
        if (keyCode === KeyCode.KEYCODE_DPAD_LEFT) {
            // 原版 case 21：Alt+← → ra(12)=U8 网页后退
            if (alt) {
                this.pcBackward();
                return true;
            }
            return false;
        }
        if (keyCode === KeyCode.KEYCODE_DPAD_RIGHT) {
            // 原版 case 22：Alt+→ → ra(13)=V8 网页前进
            if (alt) {
                this.pcForward();
                return true;
            }
            return false;
        }
        if (keyCode === KeyCode.KEYCODE_TAB) {
            // 原版 case 61：Ctrl+Tab → ra(11) 下一个标签；Ctrl+Shift+Tab → ra(10) 上一个标签
            if (ctrl) {
                if (shift) {
                    this.pcSwitchTab(-1);
                }
                else {
                    this.pcSwitchTab(1);
                }
                return true;
            }
            return false;
        }
        if (keyCode === KeyCode.KEYCODE_MENU) {
            // 原版 case 82：菜单键 → tb() 打开菜单
            this.pcMenu();
            return true;
        }
        if (keyCode === KeyCode.KEYCODE_SEARCH) {
            // 原版 case 84：搜索键 → ra(4) 聚焦地址栏
            this.pcFocusAddress();
            return true;
        }
        if (keyCode === KeyCode.KEYCODE_F5) {
            // 原版 case 135：F5 → ra(1) 刷新
            this.pcRefresh();
            return true;
        }
        if (keyCode === KeyCode.KEYCODE_PAGE_UP) {
            // 原版 case 92：上翻页 → z8.b0.V(wv, 2)
            this.pcPageUp();
            return true;
        }
        if (keyCode === KeyCode.KEYCODE_PAGE_DOWN) {
            // 原版 case 93：下翻页 → z8.b0.V(wv, 3)
            this.pcPageDown();
            return true;
        }
        if (ctrl) {
            if (keyCode === KeyCode.KEYCODE_T) {
                // 原版 case 48：Ctrl+T → ra(5) 新建标签 + na() 聚焦地址
                this.pcNewTab();
                return true;
            }
            if (keyCode === KeyCode.KEYCODE_U) {
                // 原版 case 49：Ctrl+U → ra(20) 查看源码
                this.pcSource();
                return true;
            }
            if (keyCode === KeyCode.KEYCODE_W) {
                // 原版 case 51：Ctrl+W → ra(9)=na.B0() 关闭标签
                this.pcCloseTab();
                return true;
            }
            if (keyCode === KeyCode.KEYCODE_B) {
                // 原版 case 30：Ctrl+Shift+B → ra(7) 书签
                if (shift) {
                    this.pcBookmarks();
                    return true;
                }
                return false;
            }
            if (keyCode === KeyCode.KEYCODE_L) {
                // 原版 case 40：Ctrl+L → ra(4) 输入网址
                this.pcFocusAddress();
                return true;
            }
            if (keyCode === KeyCode.KEYCODE_R) {
                // 原版 case 46：Ctrl+R → ra(1) 刷新
                this.pcRefresh();
                return true;
            }
            if (keyCode === KeyCode.KEYCODE_D) {
                // 原版 case 32：Ctrl+D → ra(6)=P7() 添加书签
                this.pcAddBookmark();
                return true;
            }
            if (keyCode === KeyCode.KEYCODE_F) {
                // 原版 case 34：Ctrl+F → ra(14) 页内查找
                this.pcFind();
                return true;
            }
            if (keyCode === KeyCode.KEYCODE_G) {
                // 原版 case 35：Ctrl+G → ra(21)=E8(true) 查找下一个；+Shift → ra(22) 上一个
                if (shift) {
                    this.pcFindPrev();
                }
                else {
                    this.pcFindNext();
                }
                return true;
            }
            if (keyCode === KeyCode.KEYCODE_H) {
                // 原版 case 36：Ctrl+H → ra(8) 历史
                this.pcHistory();
                return true;
            }
            if (keyCode === KeyCode.KEYCODE_0) {
                // 原版 case 16：Ctrl+0 → 切换到最后一个标签
                this.pcTabDigit(0);
                return true;
            }
            if (keyCode >= KeyCode.KEYCODE_1 && keyCode <= KeyCode.KEYCODE_9) {
                // 原版 case 8-15：Ctrl+1..9 → 切换到第 N 个标签
                this.pcTabDigit(keyCode - KeyCode.KEYCODE_1 + 1);
                return true;
            }
            return false;
        }
        if (alt && keyCode === KeyCode.KEYCODE_F) {
            // 原版 case 34 Alt 分支：Alt+F → tb() 菜单
            this.pcMenu();
            return true;
        }
        return false;
    }
    // 原版 ra(5)+na()：新建前台标签（隐身会话内为隐身标签）并打开地址输入
    private pcNewTab(): void {
        if (!this.pcMainScene()) {
            return;
        }
        this.tabStore.newTab(this.tabStore.sessionIncognito);
        this.searchInitialText = '';
        this.showSearch = true;
    }
    // 原版 ra(9)=na.B0()：关闭当前标签
    private pcCloseTab(): void {
        if (!this.pcMainScene()) {
            return;
        }
        this.tabStore.closeTab(this.tabStore.currentIndex);
    }
    // 原版 ra(10/11)：上/下一个标签（越界回绕）
    private pcSwitchTab(delta: number): void {
        if (!this.pcMainScene()) {
            return;
        }
        const count = this.tabStore.tabs.length;
        if (count === 0) {
            return;
        }
        let target = this.tabStore.currentIndex + delta;
        if (target < 0) {
            target = count - 1;
        }
        else if (target >= count) {
            target = 0;
        }
        this.tabStore.switchTo(target);
    }
    // 原版 ra(12)=U8：网页后退（可退则退+stop，退到底非主页关标签，实时查询）
    private pcBackward(): void {
        if (!this.pcMainScene()) {
            return;
        }
        this.tabStore.goBack(this.tabStore.current());
    }
    // 原版 ra(13)=V8：网页前进（可前进前进+stop+s0，不可前进重开最近关闭标签 na.U0）
    private pcForward(): void {
        if (!this.pcMainScene()) {
            return;
        }
        this.tabStore.goForward(this.tabStore.current());
    }
    // 原版 tb()：打开菜单（k6.java:8547-8558 —— 先算 N8() 宽与 i10 贴边距）
    private pcMenu(): void {
        if (!this.pcMainScene()) {
            return;
        }
        this.publishMenuMetrics();
        this.showMenu = true;
    }
    // 原版 ra(7)=ja(true)：书签页
    private pcBookmarks(): void {
        if (!this.pcMainScene()) {
            return;
        }
        this.openPage('bookmarks');
    }
    // 原版 ra(8)=ja(false)：历史页
    private pcHistory(): void {
        if (!this.pcMainScene()) {
            return;
        }
        this.openPage('history');
    }
    // 原版 ra(14)：页内查找（弹层打开则先关闭再开查找，等价 d9 判断）
    private pcFind(): void {
        if (!this.pcMainScene()) {
            return;
        }
        this.showFindBar = true;
    }
    // 原版 ra(4)=ub()+na()：聚焦地址栏（带入当前网址/剪贴板语义同地址栏点击）
    private pcFocusAddress(): void {
        if (!this.pcMainScene()) {
            return;
        }
        this.searchInitialText = this.addressTapInitialText();
        this.showSearch = true;
    }
    // 原版 ra(1)=wa()：刷新当前网页
    private pcRefresh(): void {
        if (!this.pcMainScene()) {
            return;
        }
        const tab = this.tabStore.current();
        if (tab.isHomePage()) {
            return;
        }
        try {
            tab.controller.refresh();
        }
        catch (error) {
            console.error('refresh failed');
        }
    }
    // 原版 ra(20)=na.i2()：查看源码（复用工具栏命令实现）
    private pcSource(): void {
        if (!this.pcMainScene()) {
            return;
        }
        this.handleToolbarCommand('viewSource');
    }
    // 原版 ra(6)=P7()：添加书签（复用工具栏命令实现）
    private pcAddBookmark(): void {
        if (!this.pcMainScene()) {
            return;
        }
        this.handleToolbarCommand('addBookmark');
    }
    // 原版 ra(21)=E8(true)：查找下一个
    private pcFindNext(): void {
        if (!this.pcMainScene()) {
            return;
        }
        try {
            this.tabStore.current().controller.searchNext(true);
        }
        catch (error) {
            console.error('searchNext failed');
        }
    }
    // 原版 ra(22)=E8(false)：查找上一个
    private pcFindPrev(): void {
        if (!this.pcMainScene()) {
            return;
        }
        try {
            this.tabStore.current().controller.searchNext(false);
        }
        catch (error) {
            console.error('searchNext failed');
        }
    }
    // 原版 na.V0()：回主页（已在主页则不动作）
    private pcGotoHome(): void {
        if (!this.pcMainScene()) {
            return;
        }
        if (!this.tabStore.current().isHomePage()) {
            this.tabStore.gotoHome();
        }
    }
    // 原版 z8.b0.V(wv, 2)：上翻页（0.8 屏动画滚动）
    private pcPageUp(): void {
        if (!this.pcMainScene()) {
            return;
        }
        this.scrollCurrentPage(-1);
    }
    // 原版 z8.b0.V(wv, 3)：下翻页
    private pcPageDown(): void {
        if (!this.pcMainScene()) {
            return;
        }
        this.scrollCurrentPage(1);
    }
    // 原版 case 8-16：Ctrl+数字切换标签（0=最后一个）
    private pcTabDigit(digit: number): void {
        if (!this.pcMainScene()) {
            return;
        }
        const count = this.tabStore.tabs.length;
        if (count === 0) {
            return;
        }
        const target = digit === 0 ? count - 1 : digit - 1;
        if (target < count) {
            this.tabStore.switchTo(target);
        }
    }
    // 原版 k6.h 粘贴项：剪贴板文本经 AppStorage 传递后带入搜索输入框
    private addressTapInitialText(): string {
        const paste = AppStorage.get<string>('uia_paste_url') ?? '';
        if (paste !== '') {
            AppStorage.setOrCreate('uia_paste_url', '');
            return paste;
        }
        const tab = this.tabStore.current();
        return tab.isHomePage() ? '' : tab.url;
    }
    // ============ 原版菜单窗口尺寸（k6.tb / N8，供 MenuSheet 取用） ============
    // 原版 c8/k6.java:8557-8558：
    //   int i10 = this.W0 == 1 ? 48 : 80;                       // 贴边距
    //   i8.k.y3(S8(), Q8(), N8(), i10 | 8388613);              // 宽 = N8()，gravity=LEFT|TOP
    // 原版 N8()（5072-5078）：
    //   int iMin = min(f2606z0.getMeasuredWidth(), f2606z0.getMeasuredHeight());  // 容器短边
    //   if (iMin == 0) iMin = g6.y.p(I());                     // 短边 = min(屏宽,屏高)
    //   return (!this.Z0 || this.W0 == 0) ? iMin
    //        : Math.min(iMin - g6.y.h(I(), 96.0f), g6.y.h(I(), 384.0f));  // 大屏且非布局0
    // Z0 = g6.y.E(context)（k6.java:8398）：screenLayout 为 LARGE/XLARGE 且对角线 >= 7 英寸。
    // 鸿蒙侧等价判据：窗口短边 vp >= 600（ViaDialogCard 同口径的大屏分界）。
    private largeScreenByShortSide(): boolean {
        const shortVp: number = this.windowShortSideVp();
        return shortVp >= 600;
    }
    // 应用窗口短边（vp）：分屏/悬浮窗时需要窗口尺寸而非物理屏，
    // 与 computeDialogWidthVp 同口径（AppStorage 的 mainWindow → windowRect，失败退物理屏）
    private windowShortSideVp(): number {
        try {
            let wPx: number = 0;
            let hPx: number = 0;
            const win = AppStorage.get<window.Window>('mainWindow');
            if (win) {
                const rect = win.getWindowProperties().windowRect;
                wPx = rect.width;
                hPx = rect.height;
            }
            if (wPx <= 0 || hPx <= 0) {
                const d = display.getDefaultDisplaySync();
                wPx = d.width;
                hPx = d.height;
            }
            const density: number = display.getDefaultDisplaySync().densityPixels;
            if (density <= 0 || wPx <= 0) {
                return 360;
            }
            const wVp: number = wPx / density;
            const hVp: number = hPx / density;
            return Math.min(wVp, hVp);
        }
        catch (error) {
            return 360;
        }
    }
    // 应用窗口宽（vp）：查找条等贴 END 面板的右缘定位基准（原版 gravity END 等价）
    private windowWidthVp(): number {
        try {
            let wPx: number = 0;
            const win = AppStorage.get<window.Window>('mainWindow');
            if (win) {
                wPx = win.getWindowProperties().windowRect.width;
            }
            if (wPx <= 0) {
                wPx = display.getDefaultDisplaySync().width;
            }
            const density: number = display.getDefaultDisplaySync().densityPixels;
            return density > 0 && wPx > 0 ? wPx / density : 360;
        }
        catch (error) {
            return 360;
        }
    }
    // 应用窗口高（vp）：菜单根高度基准（'uia_menu_root_height_vp' 发布源）
    private windowHeightVp(): number {
        try {
            let hPx: number = 0;
            const win = AppStorage.get<window.Window>('mainWindow');
            if (win) {
                hPx = win.getWindowProperties().windowRect.height;
            }
            if (hPx <= 0) {
                hPx = display.getDefaultDisplaySync().height;
            }
            const density: number = display.getDefaultDisplaySync().densityPixels;
            return density > 0 && hPx > 0 ? hPx / density : 800;
        }
        catch (error) {
            return 800;
        }
    }
    // 原版 N8()：菜单可用边长
    menuAvailableSizeVp(): number {
        const shortVp: number = this.windowShortSideVp();
        if (!this.largeScreenByShortSide() || this.effectiveLayout() === LAYOUT_TRADITIONAL) {
            return shortVp;
        }
        return Math.min(shortVp - 96, 384);
    }
    // 原版 q4.tb()（q4.java:3345-3361）：`int i10 = this.W0 == 1 ? 48 : 80;` —— 48/80 是
    // Gravity.TOP/BOTTOM 常量而非 dp 间距，仅决定弹窗贴顶/贴底，不产生任何边距。
    menuSideGapVp(): number {
        return this.effectiveLayout() === LAYOUT_TOOLBAR_TOP ? 48 : 80;
    }
    // 打开菜单前把尺寸参数发布给 MenuSheet（MenuSheet 不在本域，取用端由主控接线）：
    //   AppStorage 'uia_menu_size_vp'     : number  菜单可用边长（原版 N8()）
    //   AppStorage 'uia_menu_side_gap_vp' : number  贴边距（原版 i10）
    //   AppStorage 'uia_menu_layout'      : number  Ya() 后的有效布局（0/1/2/3）
    private publishMenuMetrics(): void {
        AppStorage.setOrCreate('uia_menu_root_height_vp', this.windowHeightVp());
        AppStorage.setOrCreate('uia_menu_size_vp', this.menuAvailableSizeVp());
        AppStorage.setOrCreate('uia_menu_side_gap_vp', this.menuSideGapVp());
        AppStorage.setOrCreate('uia_menu_layout', this.effectiveLayout());
        // 标签面板（原版 f8/l0 的父容器 f9815o）由 BELOW(顶栏)/ABOVE(底栏) 规则夹住：
        // 面板贴的是内容区上下沿而非屏幕边缘，故一并发布实测栏高。
        AppStorage.setOrCreate('uia_top_bar_height_vp', this.topBarHeightVp);
        AppStorage.setOrCreate('uia_bottom_bar_height_vp', this.bottomBarHeightVp);
    }
    // 原版 k6.c4 动画帧 + Z7 落定：底栏容器背景取动画值 animatedToolbarBg（ArgbEvaluator
    // 渐变）；未初始化（空串）回退直接计算值——与原版首帧 i13==i10 不起动画一致。
    private animatedOrComputedBg(): ResourceColor {
        // 原版 Z7 透明分支直接 setBackgroundColor(0) 返回、不起 240ms 动画（k6.java:6626）
        if (this.barBgThrough()) {
            return Color.Transparent;
        }
        if (this.animatedToolbarBg !== '') {
            return this.animatedToolbarBg;
        }
        return toolbarBackgroundColor(this.tabStore.current(), this.settings);
    }
    // 原版 k6.Z7 z13&&zB9（k6.java:6626-6631）：主页有自定义背景图（bginfo bit7）时
    // 底栏容器 f2600w0 / 搜索工具栏 B0 背景全透明，壁纸透出；顶栏容器同口径。
    private barBgThrough(): boolean {
        return homeWallpaperThrough(this.tabStore.current(), this.settings);
    }
    private bottomBg(): ResourceColor {
        // 原版 Z7 透明分支：主页背景图透出时顶栏容器同底栏一样全透明
        if (this.barBgThrough()) {
            return Color.Transparent;
        }
        // pendingWindow 标签（target=_blank）目标页落定前不按主页呈现自设背景色
        if (this.tabStore.current().isHomePage() && !this.tabStore.current().pendingWindow
            && this.settings.homeBgColor !== '') {
            // 原版夜间联动：自设背景色经黑滤镜后用于工具栏
            return this.settings.nightBlend(this.settings.homeBgColor);
        }
        return { "id": 16777901, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
    }
    // 原版 k6.oa U0（工具栏当前背景色）：仅 theme-color 适配生效（背景为 hex 自定义色）时
    // 返回该色，否则空串（对应 U0==0）。夜间强制默认色（z11 的 n0.d() 拦截，bit2=false）。
    private toolbarCustomBg(): string {
        if (this.settings.isNightActive()) {
            return '';
        }
        const bg = toolbarBackgroundColor(this.tabStore.current(), this.settings);
        return typeof bg === 'string' ? bg : '';
    }
    // 原版 k6.C1 = getConfiguration().orientation：设备物理方向。
    // display.Orientation: PORTRAIT=0 / LANDSCAPE=1 / PORTRAIT_INVERTED=2 / LANDSCAPE_INVERTED=3
    // 仅 LANDSCAPE(1) 与 LANDSCAPE_INVERTED(3) 为横屏；PC/平板未旋转时是 PORTRAIT，不触发映射。
    private refreshPhysicalOrientation(): void {
        try {
            const o = display.getDefaultDisplaySync().orientation;
            this.physicalLandscape = o === display.Orientation.LANDSCAPE
                || o === display.Orientation.LANDSCAPE_INVERTED;
        }
        catch (error) {
            this.physicalLandscape = false;
        }
    }
    // 原版 Ya()：横屏时布局 0→1、3→2（k6.java:6414-6418，判据为设备物理方向 C1==2）。
    // ★ 用户拍板的偏离项（2026-11-12，见 AGENTS.md 豁免项 0）：传统布局(0) 禁止做横屏映射。
    //   PC/平板屏幕物理上恒为横向，display.Orientation 永远是 LANDSCAPE，若照原版映射，
    //   用户选「传统布局」会被静默改写成布局1（地址栏与按钮挤成一行、整条贴顶），设置等于失效。
    private effectiveLayout(): number {
        const layout = this.settings.appLayout;
        if (layout === LAYOUT_TRADITIONAL) {
            return LAYOUT_TRADITIONAL;
        }
        if (!this.physicalLandscape) {
            return layout;
        }
        if (layout === LAYOUT_DOUBLE) {
            return LAYOUT_TOOLBAR_BOTTOM;
        }
        return layout;
    }
    // ==================== 自动隐藏操作栏（原版 k6 全链路 1:1） ====================
    // 原版总开关：fullscreenmode（w9/k.java:1340 d3，默认 0）
    //   0=总是显示、1=滑动隐藏/显示、2=点击隐藏/显示（arrays d = jt/ju/jv）
    // X0（k6.Jb:4637-4659）：仅布局 1/2（工具栏上/下）支持自动隐藏；传统(0)/双行(3)恒显。
    // 原版语义（k6.java 逐行核对）：
    //   f2591r1 = 隐藏进度：0=显示 1=隐藏（初始 0.0）；db(p)：顶栏 ty=-p*h、底栏 ty=+p*h、
    //   网页容器 ty=h*(1-p)（工具栏在上时贴顶，4296-4310/G8）。
    //   f2589q1 = 显示态（初始 true）。G8(show)/S7(show)/j(show)/e(show) 的参数=显示。
    //   ub() = S7(true) 显示（FAB 点击/回主页/退出游戏模式）；g9() = S7(false) 隐藏（模式2）。
    // 原版 k6.a.k(view)（415-418）：r2==1 || (r2==2 && 进度<1)，且 X0==1（Jb 默认布局
    // 非0时 X0=1，传统/双行也成立——原版所有布局都能隐藏，db() 内部对非 X0==1 布局
    // 强制进度 0）、非全屏视频（f2590r0）、非游戏模式（f2578k1）、非自定义视图
    private canAutoHideGesture(): boolean {
        const mode = this.settings.toolbarAutoHide;
        if (mode !== 1 && !(mode === 2 && this.toolbarAnim.progress < 1)) {
            return false;
        }
        if (this.settings.gameMode || this.videoOverlay.active) {
            return false;
        }
        if (this.showSearch || this.showMenu || this.showTabPanel || this.showAi || this.showFindBar) {
            return false;
        }
        return true;
    }
    // 原版 GestureTouchEvent.n() → k6.ta()（8539-8545）：拖动开始
    //   X7()（取消 S7 动画）+ Y7()（清各栏 animator）+ 双栏 VISIBLE + db(当前进度)
    private onToolbarDragStart(): void {
        this.toolbarAnimRunning = false;
    }
    // —— IndexAutoHideHost 桥接（类在文件底部，需要跨 struct 访问）——
    autoHideIsHidden(): boolean {
        // 原版 a() 返回 f2589q1 = 显示态；宿主接口 isHidden 语义 = !f2589q1
        return !this.toolbarShown;
    }
    autoHideOnDragStart(): void {
        this.onToolbarDragStart();
    }
    autoHideOnProgress(f: number): void {
        this.applyToolbarProgress(f);
    }
    autoHideOnSettle(show: boolean): void {
        this.setToolbarsShownAnimated(show);
    }
    autoHideOnCommitImmediate(show: boolean): void {
        this.setToolbarsShownImmediate(show);
    }
    autoHideCanGesture(): boolean {
        return this.canAutoHideGesture();
    }
    autoHideExtentPx(): number {
        return vp2px(this.autoHideExtentVp());
    }
    autoHideProgress(): number {
        return this.toolbarAnim.progress;
    }
    autoHideSwipeModeOnly(): boolean {
        return this.settings.toolbarAutoHide === 1;
    }
    // 原版 k6.db(f)（6969-6993）：隐藏进度钳制到 [0,1]（X0==1 时，Jb 对一切
    // 非传统特例布局都置 X0=1）；顶栏 ty=-p*h、底栏 ty=+p*h
    private applyToolbarProgress(f: number): void {
        this.toolbarAnim.progress = Math.max(0, Math.min(1, f));
    }
    // 原版 k6.S7(show)（5759-5778）：ValueAnimator 当前进度→db(show?0:1) 目标，
    //   时长 = |目标-当前| * 180ms，插值器 x8.h.b() = PathInterpolator(0.2,0.2,0.8,0.8)，
    //   结束 G8(show) 落定可见性
    private setToolbarsShownAnimated(show: boolean): void {
        const target = show ? 0 : 1;
        if (Math.abs(this.toolbarAnim.progress - target) < 0.001) {
            this.finishToolbarsState(show);
            return;
        }
        this.toolbarAnimRunning = true;
        this.getUIContext().animateTo({
            duration: Math.max(1, Math.round(Math.abs(target - this.toolbarAnim.progress) * 180)),
            curve: BEZIER_0202_CURVE,
            onFinish: (): void => {
                this.toolbarAnimRunning = false;
                this.finishToolbarsState(show);
            }
        }, () => {
            this.toolbarAnim.progress = target;
        });
    }
    // 原版 k6.G8(show)（4293-4318）：db(show?0:1) 落定位移；显示恢复 VISIBLE，
    //   隐藏后置 GONE；f2589q1=show 状态落定。FAB 联动：显示→f9(true)，隐藏→pb()
    private finishToolbarsState(show: boolean): void {
        this.toolbarAnim.progress = show ? 0 : 1;
        this.toolbarShown = show;
        // 用户拍板联动（刻意偏离原版）：两栏收起→隐藏系统栏，恢复→还原，
        // 避免网页铺满后与常显状态栏重叠。
        this.syncSystemBarsForToolbar(!show);
        if (show) {
            this.hideFab();
        }
        else {
            this.maybeShowFab();
        }
    }
    // 原版拖动中越界（GestureTouchEvent.d → b.e(show) → k6.G8）：立即落定，无动画
    private setToolbarsShownImmediate(show: boolean): void {
        this.toolbarAnimRunning = false;
        this.finishToolbarsState(show);
    }
    // 原版 k6.ub()（8718-8725）：X0!=0 且（!f2589q1 或 进度>0）→ S7(true) 显示。
    //   调用点：FAB 点击（t0.j→c.d）、主页动作（ra case4）、退出游戏模式（bb(false)）
    showToolbarsForPage(): void {
        if (this.settings.toolbarAutoHide === 0) {
            return;
        }
        if (!this.toolbarShown || this.toolbarAnim.progress > 0) {
            this.setToolbarsShownAnimated(true);
        }
    }
    // 原版 k6.g9()（7200-7207）：X0!=0 且（f2589q1 或 进度<1）→ S7(false) 隐藏。
    //   调用点：游戏模式开启（bb(true)→g9）。原版页面加载/标题落定（d9）不触发
    //   隐藏——只做 pb() FAB 保活。
    hideToolbarsForPage(): void {
        if (this.settings.toolbarAutoHide === 0) {
            return;
        }
        if (this.toolbarShown || this.toolbarAnim.progress < 1) {
            this.setToolbarsShownAnimated(false);
        }
    }
    // 原版 k6.pb()（8051-8065）：G8(false) 隐藏落定后浮现 FAB——
    //   闸：f2578k1(游戏模式)/f2597u1(已显)/!Y0(非点击模式)/f2589q1(已显示) 直接返回；
    //   k9() 首次创建（尺寸 42dp=dimen v、内边距 10dp、背景 cr=N1 白圆），随后
    //   alpha 0→1 / translation 32dp→0，160ms（ViewPropertyAnimator 默认插值器）
    private maybeShowFab(): void {
        if (this.settings.toolbarAutoHide !== 2 || this.settings.gameMode
            || this.fabShown || this.toolbarShown) {
            return;
        }
        this.fabShown = true;
        this.fabVisible = true;
        this.getUIContext().animateTo({ duration: 160, curve: DECELERATE_CURVE }, () => {
            this.fabAlpha = 1;
            this.fabOffsetX = 0;
            this.fabOffsetY = 0;
        });
    }
    // v7.5.0 对齐（原版 FabPreferenceViewDelegate + t0）：悬浮球常驻开关——
    // 开启时非主页始终显示（点击显示工具栏、四向动作、长按拖动吸附同 t0 语义）
    private fabBallActive(): boolean {
        return this.settings.fabEnabled && !this.settings.gameMode
            && !this.tabStore.current().isHomePage();
    }
    // 原版 k6.f9(show=true)（7091-7107）：显示工具栏时 FAB 淡出
    //   （alpha→0 位移-32dp 160ms 后 GONE；false 分支直接 GONE）
    private hideFab(): void {
        if (!this.fabShown) {
            return;
        }
        this.fabShown = false;
        this.getUIContext().animateTo({
            duration: 160,
            curve: DECELERATE_CURVE,
            onFinish: (): void => {
                this.fabVisible = false;
            }
        }, () => {
            this.fabAlpha = 0;
            this.fabOffsetX = -vp2px(32);
            this.fabOffsetY = -vp2px(32);
        });
    }
    // 原版 t0.j()（226-228）：FAB 点击（未拖动、<300ms）→ c.d() 回调 → k6.ub() 显示
    private onFabTap(): void {
        this.showToolbarsForPage();
    }
    // 原版 t0.i()（176-206）→ c.b(dir)（k6.a.b:584-603）：FAB 拖动松手按方向执行
    // 五方向动作键（fab 键：fableftaction=12 后退 / fabrightaction=13 前进 /
    // fabupaction=23 上翻页 / fabdownaction=1 刷新；1=左 2=右 4=上 8=下）
    private onFabFling(dir: number): void {
        let action = 0;
        if (dir === 1) {
            action = this.settings.fableftaction;
        }
        else if (dir === 2) {
            action = this.settings.fabrightaction;
        }
        else if (dir === 4) {
            action = this.settings.fabupaction;
        }
        else if (dir === 8) {
            action = this.settings.fabdownaction;
        }
        if (action === 12) {
            // 原版 ra(12) → U8
            this.tabStore.goBack(this.tabStore.current());
        }
        else if (action === 13) {
            // 原版 ra(13) → V8
            this.tabStore.goForward(this.tabStore.current());
        }
        else if (action === 23) {
            try {
                this.tabStore.current().controller.runJavaScript('window.scrollBy(0, -window.innerHeight)');
            }
            catch (error) {
                console.error('fab page up failed');
            }
        }
        else if (action === 1) {
            try {
                this.tabStore.current().controller.refresh();
            }
            catch (error) {
                console.error('fab refresh failed');
            }
        }
    }
    // 原版 t0.h()：FAB 拖动方向判定（f9782l = 位移超 30dp 的方向位：1=左 2=右 4=上 8=下）
    private fabDragDir(offsetX: number, offsetY: number): number {
        if (Math.abs(offsetX) > 30) {
            return offsetX <= 0 ? 1 : 2;
        }
        if (Math.abs(offsetY) > 30) {
            return offsetY <= 0 ? 4 : 8;
        }
        return 0;
    }
    // ============ FAB 触摸三段语义（t0.java 1:1） ============
    // DOWN：300ms 定时器把 f9774d=true（长按→自由拖动，alpha 0.5 + 震动）
    // MOVE：f9774d → 自由拖动 translation 跟手；否则单轴 0.75 增益限幅拖动，
    //       拖出方向超 30dp（f9783m）记 f9782l 位（1左/2右/4上/8下）并 c(dir) 换图标
    // UP：  f9774d → 吸附九宫 e()（fab(int) 持久化）回位；拖出方向 → b(dir) 动作键；
    //       <300ms 未动 → d() = ub() 显示工具栏
    private fabLongPressTimer: number;
    private fabTouchDownTime: number;
    private fabTouchStartX: number;
    private fabTouchStartY: number;
    // 自由拖动基准（绝对坐标，vp）：DOWN 时由锚定基准换算
    private fabAbsBaseX: number;
    private fabAbsBaseY: number;
    // 原版 t0.h()：非长按态的单轴限幅拖动。返回 translation [x, y]（相对锚点位）
    private fabClampedDrag(dx: number, dy: number): number[] {
        // 方向锁：首次超 6dp（f9772b）锁定横/竖（f9776f：3=横、12=竖）
        if (this.fabAxisLock === 0) {
            if (Math.abs(dx) > 6 || Math.abs(dy) > 6) {
                this.fabAxisLock = Math.abs(dx) > Math.abs(dy) ? 3 : 12;
            }
            else {
                return [0, 0];
            }
        }
        if ((this.fabAxisLock & 3) !== 0) {
            // 原版单侧限位：贴左（i10&1==0）不允许负位移、贴右（i10&2==0）不允许正位移
            const allowLeft = !this.fabAlignLeft;
            const allowRight = !this.fabAlignRight;
            const scaled = dx * 0.75;
            let tx = this.fabDragBaseX + scaled;
            if (!allowLeft) {
                tx = Math.max(0, tx);
            }
            if (!allowRight) {
                tx = Math.min(0, tx);
            }
            return [tx, 0];
        }
        const allowUp = !this.fabAlignTop;
        const allowDown = !this.fabAlignBottom;
        const scaledY = dy * 0.75;
        let ty = this.fabDragBaseY + scaledY;
        if (!allowUp) {
            ty = Math.max(0, ty);
        }
        if (!allowDown) {
            ty = Math.min(0, ty);
        }
        return [0, ty];
    }
    private fabAxisLock: number;
    private handleFabTouch(action: number, x: number, y: number): void {
        // action 0=down 1=up 2=move 3=cancel；x/y 为窗口坐标（windowX/windowY，vp），
        // 不随 FAB 自身 translate 漂移，保证拖动增量稳定。
        if (action === 0) {
            this.fabTouchDownTime = Date.now();
            this.fabTouchStartX = x;
            this.fabTouchStartY = y;
            this.fabLastTouchX = x;
            this.fabLastTouchY = y;
            this.fabAxisLock = 0;
            this.fabDragBaseX = 0;
            this.fabDragBaseY = 0;
            this.fabDirFlag = 0;
            this.fabFreeDrag = false;
            this.fabAlpha = 1;
            // 原版 f9771a：300ms 后进入自由拖动
            this.fabLongPressTimer = setTimeout(() => {
                this.fabFreeDrag = true;
                this.fabAlpha = 0.5;
            }, 300);
            return;
        }
        if (action === 2) {
            const dx = x - this.fabTouchStartX;
            const dy = y - this.fabTouchStartY;
            if (this.fabFreeDrag) {
                // 自由拖动：translation 跟手（无增益，原版 setTranslation 直接累加 raw 差值）
                this.fabOffsetX = this.fabOffsetX + (x - this.fabLastTouchX);
                this.fabOffsetY = this.fabOffsetY + (y - this.fabLastTouchY);
            }
            else {
                const t = this.fabClampedDrag(dx, dy);
                this.fabOffsetX = t[0];
                this.fabOffsetY = t[1];
                // f9782l：单轴位移超 30dp 记方向位
                if (Math.abs(this.fabOffsetX) > 30) {
                    this.fabDirFlag = this.fabOffsetX <= 0 ? 1 : 2;
                }
                else if (Math.abs(this.fabOffsetY) > 30) {
                    this.fabDirFlag = this.fabOffsetY <= 0 ? 4 : 8;
                }
                else {
                    this.fabDirFlag = 0;
                }
            }
            this.fabLastTouchX = x;
            this.fabLastTouchY = y;
            return;
        }
        // UP / CANCEL
        if (this.fabLongPressTimer >= 0) {
            clearTimeout(this.fabLongPressTimer);
            this.fabLongPressTimer = -1;
        }
        if (action === 3) {
            // CANCEL：原版 onTouch 不处理 action==3（半透明态残留至下次 DOWN 复位）
            this.fabFreeDrag = false;
            this.fabAlpha = 1;
            this.fabOffsetX = 0;
            this.fabOffsetY = 0;
            return;
        }
        const elapsed = Date.now() - this.fabTouchDownTime;
        if (this.fabFreeDrag) {
            // 长按自由拖动松手：吸附九宫 + fab(int) 持久化 + 回位
            this.fabFreeDrag = false;
            this.fabAlpha = 1;
            this.snapFabToGrid();
        }
        else if (this.fabDirFlag !== 0) {
            // 快速拖出方向：b(dir) 执行五方向动作键，图标复位 c(0)
            this.onFabFling(this.fabDirFlag);
            this.fabDirFlag = 0;
            this.fabOffsetX = 0;
            this.fabOffsetY = 0;
        }
        else if (elapsed < 300) {
            // t0.j()：短按（<300ms、未拖动、未长按）→ d() → ub() 显示工具栏
            this.onFabTap();
            this.fabOffsetX = 0;
            this.fabOffsetY = 0;
        }
        else {
            // 长按未拖动：回位
            this.fabOffsetX = 0;
            this.fabOffsetY = 0;
        }
    }
    private fabLastTouchX: number;
    private fabLastTouchY: number;
    @Local
    fabDirFlag: number;
    // 原版 c.e()（k6.java:624-668）吸附：x 三分（左/中/右）、y 下 1/4 分界（上/中/下），
    // 结果写回设置 fab(int)（o2），位置由 Gravity 重排（Ga）
    private snapFabToGrid(): void {
        // 取 FAB 中心点（把当前 translation 加到锚定基准上，换算为屏幕三分判定）
        const parentW = this.fabParentW();
        const parentH = this.fabParentH();
        if (parentW <= 0 || parentH <= 0) {
            this.fabOffsetX = 0;
            this.fabOffsetY = 0;
            return;
        }
        const size = this.fabSize;
        const margin = this.fabMargin;
        // 当前中心（锚定基准 + translation）
        const baseCenterX = this.fabAlignLeft ? margin + size / 2 : parentW - margin - size / 2;
        const baseCenterY = this.fabAlignTop ? margin + size / 2 : parentH - margin - size / 2;
        const cx = baseCenterX + this.fabOffsetX;
        const cy = baseCenterY + this.fabOffsetY;
        // 原版三分判定（e()）：x < w/3 → 左、x > 2w/3 → 右；y ≥ 3h/4-margin → 底、
        // y ≥ h/2 → 中、否则顶。命中后写 fab(int)，Ga() 按 Gravity 重排
        let gravityX = 0;
        if (cx < parentW / 3) {
            gravityX = 3;
        }
        else if (cx > parentW / 3 * 2) {
            gravityX = 5;
        }
        else {
            gravityX = 1;
        }
        let gravityY = 0;
        if (cy >= parentH / 4 * 3 - margin) {
            gravityY = 80;
        }
        else if (cy >= parentH / 2) {
            gravityY = 16;
        }
        else {
            gravityY = 16;
            // 原版顶部三分无独立重力（16=TOP），中带与顶带同落 TOP
        }
        const newGravity = gravityX | gravityY;
        this.settings.setFab(newGravity);
        this.initFabPosition();
        this.fabOffsetX = 0;
        this.fabOffsetY = 0;
    }
    // 原版 Jb()：X0==0 时网页容器用 BELOW/ABOVE 规则夹在两栏之间。
    // 布局 2/3（工具栏在下/双行）原版 Ya 令顶栏 height=0，故顶侧不让位；
    // 游戏模式/全屏视频时双栏 GONE（P1），两值均归零。
    private webTopPadding(): number {
        if (this.settings.toolbarAutoHide !== 0
            || this.settings.gameMode || this.videoOverlay.active) {
            return 0;
        }
        const layout = this.effectiveLayout();
        return (layout === LAYOUT_TRADITIONAL || layout === LAYOUT_TOOLBAR_TOP)
            ? this.topBarHeightVp : 0;
    }
    private webBottomPadding(): number {
        if (this.settings.toolbarAutoHide !== 0
            || this.settings.gameMode || this.videoOverlay.active) {
            return 0;
        }
        return this.bottomBarHeightVp;
    }
    // 原版 db()：f2586p0.setTranslationY(height*(1-f2591r1))，仅 X0==1 生效。
    private webViewportTranslate(): number {
        if (this.settings.toolbarAutoHide === 0
            || this.settings.gameMode || this.videoOverlay.active) {
            return 0;
        }
        return this.topBarHeightVp * (1 - this.toolbarAnim.progress);
    }
    private fabParentW(): number {
        const ctx = this.getUIContext().getHostContext();
        if (ctx === undefined) {
            return 0;
        }
        const d = display.getDefaultDisplaySync();
        return d.width / d.densityPixels;
    }
    private fabParentH(): number {
        const ctx = this.getUIContext().getHostContext();
        if (ctx === undefined) {
            return 0;
        }
        const d = display.getDefaultDisplaySync();
        return d.height / d.densityPixels;
    }
    // 系统栏隐藏后 decor 不再为状态栏留白，顶栏自然贴屏幕顶端。
    // 两种隐藏来源：菜单「全屏」设置，或用户拍板的「两栏收起联动」。
    // 若系统栏已隐藏却仍按 insets 留白，就会出现顶部空白与网页重叠的观感。
    private effectiveInsetTop(): number {
        return (this.settings.fullScreen || !this.systemBarsVisible) ? 0 : this.insets.top;
    }
    private effectiveInsetBottom(): number {
        return (this.settings.fullScreen || !this.systemBarsVisible) ? 0 : this.insets.bottom;
    }
    // 原版 f2594t0 悬浮钮本体（42dp、内边距 10dp、白圆、图标 u0.a 五态）。
    // 摆放由外层全屏容器 align 决定（Ga gravity）；本体内只做两件事：
    //  默认态挂 36dp margin（f13688g），拖动态用 translate 跟手位移。
    FabButton(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Stack.create();
            Stack.width(this.fabSize);
            Stack.height(this.fabSize);
            Stack.padding(10);
            Stack.borderRadius(this.fabSize / 2);
            Stack.backgroundColor('#FFFFFF');
            Stack.shadow({ radius: 12, color: 'rgba(0,0,0,0.26)', offsetY: 2 });
            Stack.opacity(this.fabAlpha);
            Stack.accessibilityText({ "id": 16777585, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Stack.margin({
                left: this.fabFreeDrag ? 0 : (this.fabAlignLeft ? this.fabMargin : 0),
                right: this.fabFreeDrag ? 0 : (this.fabAlignRight ? this.fabMargin : 0),
                top: this.fabFreeDrag ? 0 : (this.fabAlignTop ? this.fabMargin : 0),
                bottom: this.fabFreeDrag ? 0 : (this.fabAlignBottom ? this.fabMargin : 0)
            });
            Stack.translate({ x: this.fabFreeDrag ? this.fabOffsetX : 0, y: this.fabFreeDrag ? this.fabOffsetY : 0 });
            Stack.onTouch((event: TouchEvent) => {
                this.onFabTouchEvent(event);
            });
        }, Stack);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Image.create(this.fabDirFlag === 0 ? { "id": 16778002, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777971, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Image.width(22);
            Image.height(22);
            Image.fillColor('#61000000');
            Image.rotate({
                angle: this.fabDirFlag === 2 ? 180 : (this.fabDirFlag === 4 ? 90 : (this.fabDirFlag === 8 ? -90 : 0))
            });
        }, Image);
        Stack.pop();
    }
    private onFabTouchEvent(event: TouchEvent): void {
        // 用窗口坐标（windowX/windowY，vp）：组件 translate/position 后局部 x/y
        // 会随组件漂移形成反馈误差，窗口坐标恒定。
        const t = event.touches[0];
        const px = t.windowX;
        const py = t.windowY;
        if (event.type === TouchType.Down) {
            // 由当前 gravity 摆放换算为绝对坐标（Ga 的 margin 36dp）
            const w = this.fabParentW();
            const h = this.fabParentH();
            const size = this.fabSize;
            const m = this.fabMargin;
            if (this.fabCenterH) {
                this.fabAbsBaseX = (w - size) / 2;
            }
            else if (this.fabAlignLeft) {
                this.fabAbsBaseX = m;
            }
            else {
                this.fabAbsBaseX = w - m - size;
            }
            if (this.fabCenterV) {
                this.fabAbsBaseY = (h - size) / 2;
            }
            else if (this.fabAlignTop) {
                this.fabAbsBaseY = m;
            }
            else {
                this.fabAbsBaseY = h - m - size;
            }
            this.handleFabTouch(0, px, py);
        }
        else if (event.type === TouchType.Move) {
            this.handleFabTouch(2, px, py);
        }
        else if (event.type === TouchType.Up) {
            this.handleFabTouch(1, px, py);
        }
        else if (event.type === TouchType.Cancel) {
            this.handleFabTouch(3, px, py);
        }
    }
    TopBarArea(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            // 原版 db(f)：顶栏 translationY = -p * height（p=1 全隐藏）
            if (this.effectiveLayout() === LAYOUT_TRADITIONAL) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Column.create();
                        Column.padding({ top: this.effectiveInsetTop() });
                        Column.backgroundColor(this.bottomBg());
                        Column.translate({ y: -this.topBarTranslate() });
                        Column.onAreaChange((_old: Area, newArea: Area) => {
                            this.topBarHeightVp = Number(newArea.height);
                        });
                    }, Column);
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new AddressBar(this, {
                                    tab: this.tabStore.current(),
                                    style: 'plain',
                                    onAddressTap: () => {
                                        // 原版主页地址栏保留，点击进搜索且不带文本
                                        this.searchInitialText = this.addressTapInitialText();
                                        this.showSearch = true;
                                    },
                                    onOpenMedia: (urls: string[]) => {
                                        this.mediaList = urls;
                                        this.showMediaList = true;
                                    },
                                    onSiteInfo: () => {
                                        this.openPage('siteSettings');
                                    },
                                    onScan: () => {
                                        this.startScan();
                                    },
                                    // 原版 k6.d9()：面板打开时点左图标先关面板并拦截本次点击
                                    onTryClosePanels: (): boolean => this.closeTopPanelsForLeftIcon()
                                }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/pages/Index.ets", line: 2430, col: 9 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        tab: this.tabStore.current(),
                                        style: 'plain',
                                        onAddressTap: () => {
                                            // 原版主页地址栏保留，点击进搜索且不带文本
                                            this.searchInitialText = this.addressTapInitialText();
                                            this.showSearch = true;
                                        },
                                        onOpenMedia: (urls: string[]) => {
                                            this.mediaList = urls;
                                            this.showMediaList = true;
                                        },
                                        onSiteInfo: () => {
                                            this.openPage('siteSettings');
                                        },
                                        onScan: () => {
                                            this.startScan();
                                        },
                                        // 原版 k6.d9()：面板打开时点左图标先关面板并拦截本次点击
                                        onTryClosePanels: (): boolean => this.closeTopPanelsForLeftIcon()
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                    tab: this.tabStore.current(),
                                    style: 'plain'
                                });
                            }
                        }, { name: "AddressBar" });
                    }
                    Column.pop();
                });
            }
            else if (this.effectiveLayout() === LAYOUT_TOOLBAR_TOP) {
                this.ifElseBranchUpdateFunction(1, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Column.create();
                        Column.padding({ top: this.effectiveInsetTop() });
                        Column.backgroundColor(this.animatedOrComputedBg());
                        Column.translate({ y: -this.topBarTranslate() });
                        Column.onAreaChange((_old: Area, newArea: Area) => {
                            this.topBarHeightVp = Number(newArea.height);
                        });
                    }, Column);
                    this.ChromeToolbar.bind(this)(true);
                    Column.pop();
                });
            }
            else // 原版 db(f)：顶栏位移量 = 隐藏进度 × 顶栏实测高（ty=-p*h）
             {
                this.ifElseBranchUpdateFunction(2, () => {
                });
            }
        }, If);
        If.pop();
    }
    // 原版 db(f)：顶栏位移量 = 隐藏进度 × 顶栏实测高（ty=-p*h）
    private topBarTranslate(): number {
        if (this.toolbarAnim.progress <= 0) {
            return 0;
        }
        const h = this.topBarHeightVp > 0 ? this.topBarHeightVp : (48 + this.effectiveInsetTop());
        return h * this.toolbarAnim.progress;
    }
    // 原版 db(f)：底栏位移量 = 隐藏进度 × 底栏实测高（ty=+p*h）
    private bottomBarTranslate(): number {
        if (this.toolbarAnim.progress <= 0) {
            return 0;
        }
        const h = this.bottomBarHeightVp > 0 ? this.bottomBarHeightVp : 48;
        return h * this.toolbarAnim.progress;
    }
    // 竖滑宿主 barExtentPx()：vp 转 px 供手势状态机使用
    private autoHideExtentVp(): number {
        return Math.max(this.topBarHeightVp > 0 ? this.topBarHeightVp : 48 + this.effectiveInsetTop(), this.bottomBarHeightVp > 0 ? this.bottomBarHeightVp : 48);
    }
    BottomBarArea(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            // 原版 z8/l3.m + k6.r9：窗口全屏布局、系统导航栏透明，背景铺到导航条下，
            // 仅交互组件用 insets.bottom 避让。故底栏容器自身必须有底色，
            // 否则 padding 出来的导航条那一段没有背景（背景缺肉）。
            // 原版 k6.n9/Rb：搜索工具栏 B0 是 RelativeLayout 独立子视图，rule=ABOVE(底栏)，
            // 悬浮在网页之上、底栏正上方 —— 所有布局都在底部区域，不随顶栏收放。
            if (this.effectiveLayout() === LAYOUT_TOOLBAR_TOP) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Column.create();
                        Column.backgroundColor(this.animatedOrComputedBg());
                    }, Column);
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new 
                                // 原版布局1：底栏 f2600w0 高 0，B0 ABOVE(底栏) → 贴屏幕最底（工程在下方垫
                                // 导航条避让条，B0 随之贴垫条顶）
                                SearchToolbar(this, {
                                    tab: this.tabStore.current(),
                                    onOpenSettings: () => {
                                        this.openPage('settingsSearch');
                                    }
                                }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/pages/Index.ets", line: 2510, col: 9 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        tab: this.tabStore.current(),
                                        onOpenSettings: () => {
                                            this.openPage('settingsSearch');
                                        }
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                    tab: this.tabStore.current()
                                });
                            }
                        }, { name: "SearchToolbar" });
                    }
                    Column.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Column.create();
                        Column.height(6 + this.effectiveInsetBottom());
                        Column.backgroundColor(this.animatedOrComputedBg());
                    }, Column);
                    Column.pop();
                });
            }
            else if (this.effectiveLayout() === LAYOUT_TOOLBAR_BOTTOM) {
                this.ifElseBranchUpdateFunction(1, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Column.create();
                        Column.padding({ bottom: this.effectiveInsetBottom() });
                        Column.backgroundColor(this.animatedOrComputedBg());
                        Column.translate({ y: this.bottomBarTranslate() });
                        Column.onAreaChange((_old: Area, newArea: Area) => {
                            this.bottomBarHeightVp = Number(newArea.height);
                        });
                    }, Column);
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new SearchToolbar(this, {
                                    tab: this.tabStore.current(),
                                    onOpenSettings: () => {
                                        this.openPage('settingsSearch');
                                    }
                                }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/pages/Index.ets", line: 2525, col: 9 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        tab: this.tabStore.current(),
                                        onOpenSettings: () => {
                                            this.openPage('settingsSearch');
                                        }
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                    tab: this.tabStore.current()
                                });
                            }
                        }, { name: "SearchToolbar" });
                    }
                    this.ChromeToolbar.bind(this)(true);
                    Column.pop();
                });
            }
            else if (this.effectiveLayout() === LAYOUT_DOUBLE) {
                this.ifElseBranchUpdateFunction(2, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Column.create();
                        Column.padding({ bottom: this.effectiveInsetBottom() });
                        Column.backgroundColor(this.animatedOrComputedBg());
                        Column.translate({ y: this.bottomBarTranslate() });
                        Column.onAreaChange((_old: Area, newArea: Area) => {
                            this.bottomBarHeightVp = Number(newArea.height);
                        });
                    }, Column);
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new SearchToolbar(this, {
                                    tab: this.tabStore.current(),
                                    onOpenSettings: () => {
                                        this.openPage('settingsSearch');
                                    }
                                }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/pages/Index.ets", line: 2542, col: 9 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        tab: this.tabStore.current(),
                                        onOpenSettings: () => {
                                            this.openPage('settingsSearch');
                                        }
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                    tab: this.tabStore.current()
                                });
                            }
                        }, { name: "SearchToolbar" });
                    }
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new 
                                // 原版主页地址栏保留（uiautomator home.xml 实证），点击进搜索不带文本
                                AddressBar(this, {
                                    tab: this.tabStore.current(),
                                    style: 'pill',
                                    onAddressTap: () => {
                                        this.searchInitialText = this.addressTapInitialText();
                                        this.showSearch = true;
                                    },
                                    onOpenMedia: (urls: string[]) => {
                                        this.mediaList = urls;
                                        this.showMediaList = true;
                                    },
                                    onSiteInfo: () => {
                                        this.openPage('siteSettings');
                                    },
                                    onScan: () => {
                                        this.startScan();
                                    },
                                    // 原版 k6.d9()：面板打开时点左图标先关面板并拦截本次点击
                                    onTryClosePanels: (): boolean => this.closeTopPanelsForLeftIcon()
                                }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/pages/Index.ets", line: 2549, col: 9 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        tab: this.tabStore.current(),
                                        style: 'pill',
                                        onAddressTap: () => {
                                            this.searchInitialText = this.addressTapInitialText();
                                            this.showSearch = true;
                                        },
                                        onOpenMedia: (urls: string[]) => {
                                            this.mediaList = urls;
                                            this.showMediaList = true;
                                        },
                                        onSiteInfo: () => {
                                            this.openPage('siteSettings');
                                        },
                                        onScan: () => {
                                            this.startScan();
                                        },
                                        // 原版 k6.d9()：面板打开时点左图标先关面板并拦截本次点击
                                        onTryClosePanels: (): boolean => this.closeTopPanelsForLeftIcon()
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                    tab: this.tabStore.current(),
                                    style: 'pill'
                                });
                            }
                        }, { name: "AddressBar" });
                    }
                    this.ChromeToolbar.bind(this)(false);
                    Column.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(3, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Column.create();
                        Column.padding({ bottom: this.effectiveInsetBottom() });
                        Column.backgroundColor(this.animatedOrComputedBg());
                        Column.translate({ y: this.bottomBarTranslate() });
                        Column.onAreaChange((_old: Area, newArea: Area) => {
                            this.bottomBarHeightVp = Number(newArea.height);
                        });
                    }, Column);
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new SearchToolbar(this, {
                                    tab: this.tabStore.current(),
                                    onOpenSettings: () => {
                                        this.openPage('settingsSearch');
                                    }
                                }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/pages/Index.ets", line: 2580, col: 9 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        tab: this.tabStore.current(),
                                        onOpenSettings: () => {
                                            this.openPage('settingsSearch');
                                        }
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                    tab: this.tabStore.current()
                                });
                            }
                        }, { name: "SearchToolbar" });
                    }
                    this.ChromeToolbar.bind(this)(false);
                    Column.pop();
                });
            }
        }, If);
        If.pop();
    }
    ChromeToolbar(embedAddress: boolean, parent = null) {
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new Toolbar(this, {
                        tab: this.tabStore.current(),
                        embedAddress: embedAddress,
                        onOpenSearch: () => {
                            this.searchInitialText = this.tabStore.current().isHomePage() ? '' : this.tabStore.current().url;
                            this.showSearch = true;
                        },
                        onOpenBookmarks: () => {
                            this.openPage('bookmarks');
                        },
                        // 原版 W9()（a8.k 书签快捷选择对话框）：工具栏动作 30 打开
                        onBookmarkDialog: () => {
                            this.openBookmarkDialog();
                        },
                        onOpenHistory: () => {
                            this.openPage('history');
                        },
                        onSiteInfoLong: () => {
                            this.openPage('siteSettings');
                        },
                        onBack: () => {
                            // 原版 k6.U8()：可后退则后退（加载中先 stop），否则非主页 → 关当前标签。
                            // 每次点击实时查询 accessBackward()，不读 onPageBegin/onPageEnd 更新的缓存值。
                            this.tabStore.goBack(this.tabStore.current());
                        },
                        onForward: () => {
                            // 原版 k6.V8()：可前进则前进，否则重开最近关闭的标签（na.U0）
                            this.tabStore.goForward(this.tabStore.current());
                        },
                        onHome: () => {
                            if (!this.tabStore.current().isHomePage()) {
                                this.tabStore.gotoHome();
                            }
                            else {
                                // 原版 ra case4：主页点击主页键 → ub() 恢复操作栏
                                this.showToolbarsForPage();
                            }
                        },
                        onTabs: () => {
                            // 面板已开时再次点击为关闭（原版压暗层外、工具栏标签键 toggle 弹栈关闭）
                            if (this.showTabPanel) {
                                this.showTabPanel = false;
                                this.maybeShowFab();
                                return;
                            }
                            // 原版 Q9()（k6.java:4023）：打开标签面板前同样按 N8()/gravity/max_height 计算窗口参数，
                            // 故与菜单一致先发布尺寸再挂载面板。
                            this.publishMenuMetrics();
                            this.showTabPanel = true;
                        },
                        onMenu: () => {
                            // 原版 tb()：菜单打开前按 N8()/i10 计算可用宽高与贴边距
                            this.publishMenuMetrics();
                            this.showMenu = true;
                        },
                        onAddressTap: () => {
                            this.searchInitialText = this.tabStore.current().isHomePage() ? '' : this.tabStore.current().url;
                            this.showSearch = true;
                        },
                        onOpenMedia: (urls: string[]) => {
                            this.mediaList = urls;
                            this.showMediaList = true;
                        },
                        // 原版 v4.b 动作中需要页面级能力的项
                        onCommand: (cmd: string) => {
                            this.handleToolbarCommand(cmd);
                        }
                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/pages/Index.ets", line: 2601, col: 5 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            tab: this.tabStore.current(),
                            embedAddress: embedAddress,
                            onOpenSearch: () => {
                                this.searchInitialText = this.tabStore.current().isHomePage() ? '' : this.tabStore.current().url;
                                this.showSearch = true;
                            },
                            onOpenBookmarks: () => {
                                this.openPage('bookmarks');
                            },
                            // 原版 W9()（a8.k 书签快捷选择对话框）：工具栏动作 30 打开
                            onBookmarkDialog: () => {
                                this.openBookmarkDialog();
                            },
                            onOpenHistory: () => {
                                this.openPage('history');
                            },
                            onSiteInfoLong: () => {
                                this.openPage('siteSettings');
                            },
                            onBack: () => {
                                // 原版 k6.U8()：可后退则后退（加载中先 stop），否则非主页 → 关当前标签。
                                // 每次点击实时查询 accessBackward()，不读 onPageBegin/onPageEnd 更新的缓存值。
                                this.tabStore.goBack(this.tabStore.current());
                            },
                            onForward: () => {
                                // 原版 k6.V8()：可前进则前进，否则重开最近关闭的标签（na.U0）
                                this.tabStore.goForward(this.tabStore.current());
                            },
                            onHome: () => {
                                if (!this.tabStore.current().isHomePage()) {
                                    this.tabStore.gotoHome();
                                }
                                else {
                                    // 原版 ra case4：主页点击主页键 → ub() 恢复操作栏
                                    this.showToolbarsForPage();
                                }
                            },
                            onTabs: () => {
                                // 面板已开时再次点击为关闭（原版压暗层外、工具栏标签键 toggle 弹栈关闭）
                                if (this.showTabPanel) {
                                    this.showTabPanel = false;
                                    this.maybeShowFab();
                                    return;
                                }
                                // 原版 Q9()（k6.java:4023）：打开标签面板前同样按 N8()/gravity/max_height 计算窗口参数，
                                // 故与菜单一致先发布尺寸再挂载面板。
                                this.publishMenuMetrics();
                                this.showTabPanel = true;
                            },
                            onMenu: () => {
                                // 原版 tb()：菜单打开前按 N8()/i10 计算可用宽高与贴边距
                                this.publishMenuMetrics();
                                this.showMenu = true;
                            },
                            onAddressTap: () => {
                                this.searchInitialText = this.tabStore.current().isHomePage() ? '' : this.tabStore.current().url;
                                this.showSearch = true;
                            },
                            onOpenMedia: (urls: string[]) => {
                                this.mediaList = urls;
                                this.showMediaList = true;
                            },
                            // 原版 v4.b 动作中需要页面级能力的项
                            onCommand: (cmd: string) => {
                                this.handleToolbarCommand(cmd);
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        tab: this.tabStore.current(),
                        embedAddress: embedAddress
                    });
                }
            }, { name: "Toolbar" });
        }
    }
    // 原版 k6.Ga()（4332-4360）1:1：FAB 是 RelativeLayout 子节点，位置 **只** 由
    // gravity 规则 + 四边 margin 决定，从不使用绝对坐标。
    //   f13689h = dimen v = 42dp（FAB 尺寸）
    //   f13688g = dimen u = 36dp（四边 margin，不是 12dp）
    //   (iS&3)==3 → addRule(9)=LEFT；(iS&5)==5 → addRule(11)=RIGHT；
    //   否则 addRule(14)+addRule(12)（居中）+ 四边 margin
    //   (iS&80)==80 → addRule(12)=BOTTOM；否则 addRule(15)=CENTER_VERTICAL
    // 设置默认 fab=80 → RIGHT|BOTTOM（右下角）。
    private initFabPosition(): void {
        const gravity = this.settings.fab;
        this.fabMargin = 36;
        this.fabSize = 42;
        const left = (gravity & 3) === 3;
        const right = (gravity & 5) === 5;
        const bottom = (gravity & 80) === 80;
        // 原版：非 LEFT 且非 RIGHT 时是水平居中；非 BOTTOM 时垂直居中
        this.fabAlignLeft = left;
        this.fabAlignRight = right;
        this.fabAlignTop = !bottom;
        this.fabAlignBottom = bottom;
        this.fabCenterH = !left && !right;
        this.fabCenterV = !bottom;
    }
    // 原版 na.Z1()（c8/na.java:47524）：k6.ra case15 页内翻译按搜索引擎分流——
    //   M1()（引擎 id）== -1（谷歌）→ a2() element.js；否则 b2() translate.js client.edge。
    // 二者均先过 isNetworkUrl 判定（失败 toast x7.u.M1），成功后 toast Nh「稍等片刻…」。
    private autoPageTranslate(): void {
        const tab = this.tabStore.current();
        if (!tab.url.startsWith('http://') && !tab.url.startsWith('https://')) {
            this.getUIContext().getPromptAction().showToast({
                message: { "id": 16777465, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                duration: 1500
            });
            return;
        }
        try {
            tab.controller.runJavaScript(buildAutoPageTranslateJs(this.settings.engineKey));
            this.getUIContext().getPromptAction().showToast({
                message: { "id": 16777844, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                duration: 1500
            });
        }
        catch (error) {
            console.error('inject page translate failed');
        }
    }
    // 原版 k6.Da()（k6.java:4061-4068）：w5.k 居中确认框——
    //   标题 x7.u.Pf、正文 x7.u.T7、确认按钮 x7.u.f14054l、取消 x7.u.J，
    //   确认后 o5()（k6.java:3245-3259）从末页往前逐个 i8() 关闭全部标签。
    private confirmCloseAllTabs(): void {
        const count = this.tabStore.tabs.length;
        if (count <= 1) {
            return;
        }
        showViaConfirm(this.getUIContext(), {
            title: { "id": 16777330, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            message: { "id": 16777329, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            primaryButton: {
                value: { "id": 16777328, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: () => {
                    this.tabStore.closeAll();
                }
            },
            secondaryButton: {
                value: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: () => {
                }
            },
            cancel: () => {
            }
        });
    }
    private handleToolbarCommand(cmd: string): void {
        const tab = this.tabStore.current();
        switch (cmd) {
            case 'addBookmark':
                if (!tab.isHomePage() && tab.url !== '') {
                    this.db.addBookmark(tab.title, tab.url).then(() => {
                        this.getUIContext().getPromptAction().showToast({ message: { "id": 16777315, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
                    });
                }
                break;
            case 'find':
                this.showFindBar = true;
                break;
            case 'findNext':
                // 原版 k6.ra case21 → E8(true)
                this.pcFindNext();
                break;
            case 'findPrev':
                // 原版 k6.ra case22 → E8(false)
                this.pcFindPrev();
                break;
            case 'inputUrl':
                // 原版 k6.ra case4（k6.java:8269-8272）= ub() + na()：
                // 先恢复被自动隐藏的工具栏，再打开网址输入（带当前网址预填）。
                this.showToolbarsForPage();
                this.searchInitialText = this.tabStore.current().isHomePage() ? '' : this.tabStore.current().url;
                this.showSearch = true;
                break;
            case 'closeAllTabs':
                // 原版 k6.ra case16 → Da()（k6.java:4061-4068）：确认框后才关闭全部
                this.confirmCloseAllTabs();
                break;
            case 'translate':
                // 原版 k6.ra(15) → na.Z1()：按当前搜索引擎分流页内翻译
                //   （谷歌 element.js / 其余 translate.js client.edge），完成后 toast「稍等片刻…」
                this.autoPageTranslate();
                break;
            case 'savePage':
                this.showSavePageDialog();
                break;
            case 'viewSource': {
                // 原版 na.i2()：URL 为空 → toast（M1）；否则按原版骨架落盘快照并插到当前标签之后
                const sourceContext = this.getUIContext().getHostContext() as common.UIAbilityContext;
                if (sourceContext === undefined) {
                    break;
                }
                const opened: boolean = ViewSource.open(sourceContext, tab, this.tabStore);
                if (!opened) {
                    this.getUIContext().getPromptAction().showToast({
                        message: { "id": 16777864, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: 2000
                    });
                }
                break;
            }
            case 'tts':
                this.startReadAloud();
                break;
            case 'reader':
                this.toggleReader();
                // 原版 n0.v(true)：阅读模式触发地址栏左图标脉冲
                emitter.emit({ eventId: 30001 });
                break;
            case 'settings':
                this.openPage('settingsGeneral');
                break;
            case 'downloads':
                this.openPage('downloads');
                break;
            case 'ai':
                this.openAi();
                break;
            default:
                break;
        }
    }
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 原版 c8/y7（Shell 根布局）：RelativeLayout 全屏容器，网页 f2586p0 铺满
            // （Jb:4645 RelativeLayout.LayoutParams(-1,-1)），顶栏 f2604y0 / 底栏 f2600w0
            // 悬浮其上，db(p) 用 translationY 收放 —— 网页不位移，隐藏时自然扩到全屏。
            Stack.create();
            // 原版 c8/y7（Shell 根布局）：RelativeLayout 全屏容器，网页 f2586p0 铺满
            // （Jb:4645 RelativeLayout.LayoutParams(-1,-1)），顶栏 f2604y0 / 底栏 f2600w0
            // 悬浮其上，db(p) 用 translationY 收放 —— 网页不位移，隐藏时自然扩到全屏。
            Stack.width('100%');
            // 原版 c8/y7（Shell 根布局）：RelativeLayout 全屏容器，网页 f2586p0 铺满
            // （Jb:4645 RelativeLayout.LayoutParams(-1,-1)），顶栏 f2604y0 / 底栏 f2600w0
            // 悬浮其上，db(p) 用 translationY 收放 —— 网页不位移，隐藏时自然扩到全屏。
            Stack.height('100%');
            // 原版 c8/y7（Shell 根布局）：RelativeLayout 全屏容器，网页 f2586p0 铺满
            // （Jb:4645 RelativeLayout.LayoutParams(-1,-1)），顶栏 f2604y0 / 底栏 f2600w0
            // 悬浮其上，db(p) 用 translationY 收放 —— 网页不位移，隐藏时自然扩到全屏。
            Stack.onKeyEvent((event: KeyEvent): boolean => this.handlePcKey(event));
            // 原版 c8/y7（Shell 根布局）：RelativeLayout 全屏容器，网页 f2586p0 铺满
            // （Jb:4645 RelativeLayout.LayoutParams(-1,-1)），顶栏 f2604y0 / 底栏 f2600w0
            // 悬浮其上，db(p) 用 translationY 收放 —— 网页不位移，隐藏时自然扩到全屏。
            Stack.keyboardShortcut('t', [ModifierKey.CTRL], (): void => this.pcNewTab());
            // 原版 c8/y7（Shell 根布局）：RelativeLayout 全屏容器，网页 f2586p0 铺满
            // （Jb:4645 RelativeLayout.LayoutParams(-1,-1)），顶栏 f2604y0 / 底栏 f2600w0
            // 悬浮其上，db(p) 用 translationY 收放 —— 网页不位移，隐藏时自然扩到全屏。
            Stack.keyboardShortcut('w', [ModifierKey.CTRL], (): void => this.pcCloseTab());
            // 原版 c8/y7（Shell 根布局）：RelativeLayout 全屏容器，网页 f2586p0 铺满
            // （Jb:4645 RelativeLayout.LayoutParams(-1,-1)），顶栏 f2604y0 / 底栏 f2600w0
            // 悬浮其上，db(p) 用 translationY 收放 —— 网页不位移，隐藏时自然扩到全屏。
            Stack.keyboardShortcut('l', [ModifierKey.CTRL], (): void => this.pcFocusAddress());
            // 原版 c8/y7（Shell 根布局）：RelativeLayout 全屏容器，网页 f2586p0 铺满
            // （Jb:4645 RelativeLayout.LayoutParams(-1,-1)），顶栏 f2604y0 / 底栏 f2600w0
            // 悬浮其上，db(p) 用 translationY 收放 —— 网页不位移，隐藏时自然扩到全屏。
            Stack.keyboardShortcut('h', [ModifierKey.CTRL], (): void => this.pcHistory());
            // 原版 c8/y7（Shell 根布局）：RelativeLayout 全屏容器，网页 f2586p0 铺满
            // （Jb:4645 RelativeLayout.LayoutParams(-1,-1)），顶栏 f2604y0 / 底栏 f2600w0
            // 悬浮其上，db(p) 用 translationY 收放 —— 网页不位移，隐藏时自然扩到全屏。
            Stack.keyboardShortcut('u', [ModifierKey.CTRL], (): void => this.pcSource());
            // 原版 c8/y7（Shell 根布局）：RelativeLayout 全屏容器，网页 f2586p0 铺满
            // （Jb:4645 RelativeLayout.LayoutParams(-1,-1)），顶栏 f2604y0 / 底栏 f2600w0
            // 悬浮其上，db(p) 用 translationY 收放 —— 网页不位移，隐藏时自然扩到全屏。
            Stack.keyboardShortcut('d', [ModifierKey.CTRL], (): void => this.pcAddBookmark());
            // 原版 c8/y7（Shell 根布局）：RelativeLayout 全屏容器，网页 f2586p0 铺满
            // （Jb:4645 RelativeLayout.LayoutParams(-1,-1)），顶栏 f2604y0 / 底栏 f2600w0
            // 悬浮其上，db(p) 用 translationY 收放 —— 网页不位移，隐藏时自然扩到全屏。
            Stack.keyboardShortcut('f', [ModifierKey.CTRL], (): void => this.pcFind());
            // 原版 c8/y7（Shell 根布局）：RelativeLayout 全屏容器，网页 f2586p0 铺满
            // （Jb:4645 RelativeLayout.LayoutParams(-1,-1)），顶栏 f2604y0 / 底栏 f2600w0
            // 悬浮其上，db(p) 用 translationY 收放 —— 网页不位移，隐藏时自然扩到全屏。
            Stack.keyboardShortcut('f', [ModifierKey.ALT], (): void => this.pcMenu());
            // 原版 c8/y7（Shell 根布局）：RelativeLayout 全屏容器，网页 f2586p0 铺满
            // （Jb:4645 RelativeLayout.LayoutParams(-1,-1)），顶栏 f2604y0 / 底栏 f2600w0
            // 悬浮其上，db(p) 用 translationY 收放 —— 网页不位移，隐藏时自然扩到全屏。
            Stack.keyboardShortcut('b', [ModifierKey.CTRL, ModifierKey.SHIFT], (): void => this.pcBookmarks());
            // 原版 c8/y7（Shell 根布局）：RelativeLayout 全屏容器，网页 f2586p0 铺满
            // （Jb:4645 RelativeLayout.LayoutParams(-1,-1)），顶栏 f2604y0 / 底栏 f2600w0
            // 悬浮其上，db(p) 用 translationY 收放 —— 网页不位移，隐藏时自然扩到全屏。
            Stack.keyboardShortcut('r', [ModifierKey.CTRL], (): void => this.pcRefresh());
            // 原版 c8/y7（Shell 根布局）：RelativeLayout 全屏容器，网页 f2586p0 铺满
            // （Jb:4645 RelativeLayout.LayoutParams(-1,-1)），顶栏 f2604y0 / 底栏 f2600w0
            // 悬浮其上，db(p) 用 translationY 收放 —— 网页不位移，隐藏时自然扩到全屏。
            Stack.keyboardShortcut('g', [ModifierKey.CTRL], (): void => this.pcFindNext());
            // 原版 c8/y7（Shell 根布局）：RelativeLayout 全屏容器，网页 f2586p0 铺满
            // （Jb:4645 RelativeLayout.LayoutParams(-1,-1)），顶栏 f2604y0 / 底栏 f2600w0
            // 悬浮其上，db(p) 用 translationY 收放 —— 网页不位移，隐藏时自然扩到全屏。
            Stack.keyboardShortcut('g', [ModifierKey.CTRL, ModifierKey.SHIFT], (): void => this.pcFindPrev());
            // 原版 c8/y7（Shell 根布局）：RelativeLayout 全屏容器，网页 f2586p0 铺满
            // （Jb:4645 RelativeLayout.LayoutParams(-1,-1)），顶栏 f2604y0 / 底栏 f2600w0
            // 悬浮其上，db(p) 用 translationY 收放 —— 网页不位移，隐藏时自然扩到全屏。
            Stack.keyboardShortcut(FunctionKey.F5, [], (): void => this.pcRefresh());
            // 原版 c8/y7（Shell 根布局）：RelativeLayout 全屏容器，网页 f2586p0 铺满
            // （Jb:4645 RelativeLayout.LayoutParams(-1,-1)），顶栏 f2604y0 / 底栏 f2600w0
            // 悬浮其上，db(p) 用 translationY 收放 —— 网页不位移，隐藏时自然扩到全屏。
            Stack.keyboardShortcut(FunctionKey.ESC, [], (): void => this.pcEscape());
            // 原版 c8/y7（Shell 根布局）：RelativeLayout 全屏容器，网页 f2586p0 铺满
            // （Jb:4645 RelativeLayout.LayoutParams(-1,-1)），顶栏 f2604y0 / 底栏 f2600w0
            // 悬浮其上，db(p) 用 translationY 收放 —— 网页不位移，隐藏时自然扩到全屏。
            Stack.keyboardShortcut('1', [ModifierKey.CTRL], (): void => this.pcTabDigit(1));
            // 原版 c8/y7（Shell 根布局）：RelativeLayout 全屏容器，网页 f2586p0 铺满
            // （Jb:4645 RelativeLayout.LayoutParams(-1,-1)），顶栏 f2604y0 / 底栏 f2600w0
            // 悬浮其上，db(p) 用 translationY 收放 —— 网页不位移，隐藏时自然扩到全屏。
            Stack.keyboardShortcut('2', [ModifierKey.CTRL], (): void => this.pcTabDigit(2));
            // 原版 c8/y7（Shell 根布局）：RelativeLayout 全屏容器，网页 f2586p0 铺满
            // （Jb:4645 RelativeLayout.LayoutParams(-1,-1)），顶栏 f2604y0 / 底栏 f2600w0
            // 悬浮其上，db(p) 用 translationY 收放 —— 网页不位移，隐藏时自然扩到全屏。
            Stack.keyboardShortcut('3', [ModifierKey.CTRL], (): void => this.pcTabDigit(3));
            // 原版 c8/y7（Shell 根布局）：RelativeLayout 全屏容器，网页 f2586p0 铺满
            // （Jb:4645 RelativeLayout.LayoutParams(-1,-1)），顶栏 f2604y0 / 底栏 f2600w0
            // 悬浮其上，db(p) 用 translationY 收放 —— 网页不位移，隐藏时自然扩到全屏。
            Stack.keyboardShortcut('4', [ModifierKey.CTRL], (): void => this.pcTabDigit(4));
            // 原版 c8/y7（Shell 根布局）：RelativeLayout 全屏容器，网页 f2586p0 铺满
            // （Jb:4645 RelativeLayout.LayoutParams(-1,-1)），顶栏 f2604y0 / 底栏 f2600w0
            // 悬浮其上，db(p) 用 translationY 收放 —— 网页不位移，隐藏时自然扩到全屏。
            Stack.keyboardShortcut('5', [ModifierKey.CTRL], (): void => this.pcTabDigit(5));
            // 原版 c8/y7（Shell 根布局）：RelativeLayout 全屏容器，网页 f2586p0 铺满
            // （Jb:4645 RelativeLayout.LayoutParams(-1,-1)），顶栏 f2604y0 / 底栏 f2600w0
            // 悬浮其上，db(p) 用 translationY 收放 —— 网页不位移，隐藏时自然扩到全屏。
            Stack.keyboardShortcut('6', [ModifierKey.CTRL], (): void => this.pcTabDigit(6));
            // 原版 c8/y7（Shell 根布局）：RelativeLayout 全屏容器，网页 f2586p0 铺满
            // （Jb:4645 RelativeLayout.LayoutParams(-1,-1)），顶栏 f2604y0 / 底栏 f2600w0
            // 悬浮其上，db(p) 用 translationY 收放 —— 网页不位移，隐藏时自然扩到全屏。
            Stack.keyboardShortcut('7', [ModifierKey.CTRL], (): void => this.pcTabDigit(7));
            // 原版 c8/y7（Shell 根布局）：RelativeLayout 全屏容器，网页 f2586p0 铺满
            // （Jb:4645 RelativeLayout.LayoutParams(-1,-1)），顶栏 f2604y0 / 底栏 f2600w0
            // 悬浮其上，db(p) 用 translationY 收放 —— 网页不位移，隐藏时自然扩到全屏。
            Stack.keyboardShortcut('8', [ModifierKey.CTRL], (): void => this.pcTabDigit(8));
            // 原版 c8/y7（Shell 根布局）：RelativeLayout 全屏容器，网页 f2586p0 铺满
            // （Jb:4645 RelativeLayout.LayoutParams(-1,-1)），顶栏 f2604y0 / 底栏 f2600w0
            // 悬浮其上，db(p) 用 translationY 收放 —— 网页不位移，隐藏时自然扩到全屏。
            Stack.keyboardShortcut('9', [ModifierKey.CTRL], (): void => this.pcTabDigit(9));
            // 原版 c8/y7（Shell 根布局）：RelativeLayout 全屏容器，网页 f2586p0 铺满
            // （Jb:4645 RelativeLayout.LayoutParams(-1,-1)），顶栏 f2604y0 / 底栏 f2600w0
            // 悬浮其上，db(p) 用 translationY 收放 —— 网页不位移，隐藏时自然扩到全屏。
            Stack.keyboardShortcut('0', [ModifierKey.CTRL], (): void => this.pcTabDigit(0));
        }, Stack);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            // 原版 c8/y7：主页背景图由外壳全屏绘制（f2942r ImageView），网页透明
            // （k6.i9 f2586p0.setBackgroundColor(0)），工具栏 Z7 透明分支直接透出同一张图。
            // 主页场景在此全屏画一次；HomePage 不再自绘（避免 cover 裁切不一致出现接缝）。
            if (!this.isSettingsStackActive() && homeWallpaperThrough(this.tabStore.current(), this.settings)) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Image.create(this.homeBackgroundImageUrl());
                        Image.width('100%');
                        Image.height('100%');
                        Image.objectFit(ImageFit.Cover);
                        Image.blur(this.showTabPanel && this.settings.isBlurEffect() ? px2vp(30) : 0);
                        Image.hitTestBehavior(HitTestMode.None);
                    }, Image);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        // 原版背景图不透明度遮罩画在壁纸 drawable 内（setWindowFilterColor → y7.b
                        // layer1，g(i10)），随壁纸铺满全窗 —— 工具栏区域与视口统一，无色带接缝。
                        Column.create();
                        // 原版背景图不透明度遮罩画在壁纸 drawable 内（setWindowFilterColor → y7.b
                        // layer1，g(i10)），随壁纸铺满全窗 —— 工具栏区域与视口统一，无色带接缝。
                        Column.width('100%');
                        // 原版背景图不透明度遮罩画在壁纸 drawable 内（setWindowFilterColor → y7.b
                        // layer1，g(i10)），随壁纸铺满全窗 —— 工具栏区域与视口统一，无色带接缝。
                        Column.height('100%');
                        // 原版背景图不透明度遮罩画在壁纸 drawable 内（setWindowFilterColor → y7.b
                        // layer1，g(i10)），随壁纸铺满全窗 —— 工具栏区域与视口统一，无色带接缝。
                        Column.backgroundColor(`#${this.homeBgOverlayAlpha()}000000`);
                        // 原版背景图不透明度遮罩画在壁纸 drawable 内（setWindowFilterColor → y7.b
                        // layer1，g(i10)），随壁纸铺满全窗 —— 工具栏区域与视口统一，无色带接缝。
                        Column.hitTestBehavior(HitTestMode.None);
                    }, Column);
                    // 原版背景图不透明度遮罩画在壁纸 drawable 内（setWindowFilterColor → y7.b
                    // layer1，g(i10)），随壁纸铺满全窗 —— 工具栏区域与视口统一，无色带接缝。
                    Column.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.settings.isShowSettingsBackground()
                && this.isSettingsStackActive()
                && (this.settings.homeBgImage !== '' || this.homeCssBackgroundUrl() !== '')) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Image.create(this.homeBackgroundImageUrl());
                        Image.width('100%');
                        Image.height('100%');
                        Image.objectFit(ImageFit.Cover);
                        Image.blur(this.settings.isShowSettingsBackground() && this.settings.isBlurEffect() ? 30 : 0);
                        Image.hitTestBehavior(HitTestMode.None);
                    }, Image);
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Navigation.create(this.mainNavStack, { moduleName: "entry", pagePath: "entry/src/main/ets/pages/Index", isUserCreateStack: true });
            Navigation.width('100%');
            Navigation.height('100%');
            Navigation.backgroundColor((this.settings.isShowSettingsBackground() && this.isSettingsStackActive())
                || (!this.isSettingsStackActive() && homeWallpaperThrough(this.tabStore.current(), this.settings))
                ? Color.Transparent : { "id": 16777921, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Navigation.hideTitleBar(true);
            Navigation.mode(NavigationMode.Stack);
        }, Navigation);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Stack.create();
            Stack.width('100%');
            Stack.height('100%');
        }, Stack);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.ready) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Tabs.create({ index: this.tabStore.currentIndex });
                        Tabs.scrollable(false);
                        Tabs.barHeight(0);
                        Tabs.animationDuration(0);
                        Tabs.width('100%');
                        Tabs.height('100%');
                        Tabs.padding({ top: this.webTopPadding(), bottom: this.webBottomPadding() });
                        Tabs.translate({ y: this.webViewportTranslate() });
                        Tabs.blur(this.showTabPanel && this.settings.isBlurEffect() ? px2vp(30) : 0);
                    }, Tabs);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        ForEach.create();
                        const forEachItemGenFunction = _item => {
                            const tab = _item;
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                TabContent.create(() => {
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        Stack.create();
                                    }, Stack);
                                    {
                                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                                            if (isInitialRender) {
                                                let componentCall = new TabWeb(this, {
                                                    tab: tab,
                                                    // 原版 Shell.dispatchKeyEvent：Web 获焦时按键先经宿主处理（k6.n8 1:1）
                                                    onPcKey: (event: KeyEvent): boolean => this.handlePcKey(event),
                                                    // 原版 k6.b0 → d9() → pb()：页面加载/标题落定时确保 FAB 在场
                                                    onPageSettle: (): void => this.maybeShowFab(),
                                                    // 原版 e8/k0.j0 → k6.Nb：网页 theme-color 落定 → 系统栏/工具栏配色刷新
                                                    onPageThemeColor: (): void => this.onTabThemeColorSettled(),
                                                    // 原版 WebView OnTouchListener → k6.E → GestureTouchEvent.g()：
                                                    // 触摸事件全量喂竖滑状态机（action 0=down 1=up 2=move 3=cancel）
                                                    onAutoHideTouch: (action: number, x: number, y: number): void => {
                                                        this.autoHideGesture.onTouch(action, x, y);
                                                    }
                                                }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/pages/Index.ets", line: 2861, col: 19 });
                                                ViewV2.create(componentCall);
                                                let paramsLambda = () => {
                                                    return {
                                                        tab: tab,
                                                        // 原版 Shell.dispatchKeyEvent：Web 获焦时按键先经宿主处理（k6.n8 1:1）
                                                        onPcKey: (event: KeyEvent): boolean => this.handlePcKey(event),
                                                        // 原版 k6.b0 → d9() → pb()：页面加载/标题落定时确保 FAB 在场
                                                        onPageSettle: (): void => this.maybeShowFab(),
                                                        // 原版 e8/k0.j0 → k6.Nb：网页 theme-color 落定 → 系统栏/工具栏配色刷新
                                                        onPageThemeColor: (): void => this.onTabThemeColorSettled(),
                                                        // 原版 WebView OnTouchListener → k6.E → GestureTouchEvent.g()：
                                                        // 触摸事件全量喂竖滑状态机（action 0=down 1=up 2=move 3=cancel）
                                                        onAutoHideTouch: (action: number, x: number, y: number): void => {
                                                            this.autoHideGesture.onTouch(action, x, y);
                                                        }
                                                    };
                                                };
                                                componentCall.paramsGenerator_ = paramsLambda;
                                            }
                                            else {
                                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                                    tab: tab,
                                                    // 原版 Shell.dispatchKeyEvent：Web 获焦时按键先经宿主处理（k6.n8 1:1）
                                                    onPcKey: (event: KeyEvent): boolean => this.handlePcKey(event),
                                                    // 原版 k6.b0 → d9() → pb()：页面加载/标题落定时确保 FAB 在场
                                                    onPageSettle: (): void => this.maybeShowFab(),
                                                    // 原版 e8/k0.j0 → k6.Nb：网页 theme-color 落定 → 系统栏/工具栏配色刷新
                                                    onPageThemeColor: (): void => this.onTabThemeColorSettled(),
                                                    // 原版 WebView OnTouchListener → k6.E → GestureTouchEvent.g()：
                                                    // 触摸事件全量喂竖滑状态机（action 0=down 1=up 2=move 3=cancel）
                                                    onAutoHideTouch: (action: number, x: number, y: number): void => {
                                                        this.autoHideGesture.onTouch(action, x, y);
                                                    }
                                                });
                                            }
                                        }, { name: "TabWeb" });
                                    }
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        If.create();
                                        // 主页是同一 WebView 的内部页（原版 u9.d.m 主页 = WebView 内 about:page），
                                        // 手势触点同样在 WebView 上——HomePage 覆盖层把手势回调透传给状态机。
                                        // 原版 k6.b5 给新建窗口标签打标 e8.i.f4821d，目标页落定前不按主页呈现，
                                        // 故 pendingWindow 的空 URL 标签不放出覆盖层（否则跳转新站前闪主页）
                                        if (tab.isHomePage() && !tab.pendingWindow) {
                                            this.ifElseBranchUpdateFunction(0, () => {
                                                {
                                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                                        if (isInitialRender) {
                                                            let componentCall = new HomePage(this, {
                                                                searchOpen: this.showSearch,
                                                                onSearchTap: () => {
                                                                    this.searchInitialText = '';
                                                                    this.showSearch = true;
                                                                },
                                                                onScanResult: (text: string) => {
                                                                    const target = resolveScanTarget(text, this.settings.engineKey, this.settings.activeEngineTemplate());
                                                                    if (target !== '') {
                                                                        this.tabStore.navigate(target);
                                                                    }
                                                                },
                                                                onLogoTap: () => {
                                                                    // 原版 logo 点击 via.cmd(257)→ja(true)→aa(null)：打开书签管理页（RecordContainerFragment 标签 1）
                                                                    this.openPage('bookmarks');
                                                                },
                                                                onAutoHideTouch: (action: number, x: number, y: number): void => {
                                                                    this.autoHideGesture.onTouch(action, x, y);
                                                                },
                                                                // 原版 isGestureDisabled → via.cmd(515)：工具栏隐藏时禁用主页下拉搜索
                                                                gestureEnabledQuery: (): boolean => this.toolbarShown || this.fabVisible || this.fabBallActive()
                                                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/pages/Index.ets", line: 2880, col: 21 });
                                                            ViewV2.create(componentCall);
                                                            let paramsLambda = () => {
                                                                return {
                                                                    searchOpen: this.showSearch,
                                                                    onSearchTap: () => {
                                                                        this.searchInitialText = '';
                                                                        this.showSearch = true;
                                                                    },
                                                                    onScanResult: (text: string) => {
                                                                        const target = resolveScanTarget(text, this.settings.engineKey, this.settings.activeEngineTemplate());
                                                                        if (target !== '') {
                                                                            this.tabStore.navigate(target);
                                                                        }
                                                                    },
                                                                    onLogoTap: () => {
                                                                        // 原版 logo 点击 via.cmd(257)→ja(true)→aa(null)：打开书签管理页（RecordContainerFragment 标签 1）
                                                                        this.openPage('bookmarks');
                                                                    },
                                                                    onAutoHideTouch: (action: number, x: number, y: number): void => {
                                                                        this.autoHideGesture.onTouch(action, x, y);
                                                                    },
                                                                    // 原版 isGestureDisabled → via.cmd(515)：工具栏隐藏时禁用主页下拉搜索
                                                                    gestureEnabledQuery: (): boolean => this.toolbarShown || this.fabVisible || this.fabBallActive()
                                                                };
                                                            };
                                                            componentCall.paramsGenerator_ = paramsLambda;
                                                        }
                                                        else {
                                                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                                                searchOpen: this.showSearch,
                                                                onAutoHideTouch: (action: number, x: number, y: number): void => {
                                                                    this.autoHideGesture.onTouch(action, x, y);
                                                                }
                                                            });
                                                        }
                                                    }, { name: "HomePage" });
                                                }
                                            });
                                        }
                                        else {
                                            this.ifElseBranchUpdateFunction(1, () => {
                                            });
                                        }
                                    }, If);
                                    If.pop();
                                    Stack.pop();
                                });
                            }, TabContent);
                            TabContent.pop();
                        };
                        this.forEachUpdateFunction(elmtId, this.tabStore.tabs, forEachItemGenFunction, (tab: TabItem) => tab.id.toString(), false, false);
                    }, ForEach);
                    ForEach.pop();
                    Tabs.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        If.create();
                        // 压暗层 z5.f9814n 已按原版结构放回 TabPanel 内部：
                        //   原版它和面板 f9815o 是同一父节点 f9811c 的兄弟（先加入 → 在面板下方），
                        //   放在 Index 会与面板分属两层，点击先被全屏的面板容器接管，够不到压暗层。
                        if (this.showTabPanel) {
                            this.ifElseBranchUpdateFunction(0, () => {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    __Common__.create();
                                    __Common__.transition(TransitionEffect.asymmetric(TransitionEffect.OPACITY.animation({ duration: 160, curve: ACCELERATE_CURVE })
                                        .combine(TransitionEffect.translate({ y: this.effectiveLayout() === LAYOUT_TOOLBAR_TOP
                                            ? -px2vp(120) : px2vp(120) })
                                        .animation({ duration: 160, curve: ACCELERATE_CURVE })), TransitionEffect.OPACITY.animation({ duration: 160, curve: ACCELERATE_CURVE })
                                        .combine(TransitionEffect.translate({ y: this.effectiveLayout() === LAYOUT_TOOLBAR_TOP
                                            ? -px2vp(120) : px2vp(120) })
                                        .animation({ duration: 160, curve: ACCELERATE_CURVE }))));
                                }, __Common__);
                                {
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        if (isInitialRender) {
                                            let componentCall = new TabPanel(this, {
                                                onClose: () => {
                                                    this.showTabPanel = false;
                                                    this.maybeShowFab();
                                                }
                                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/pages/Index.ets", line: 2935, col: 13 });
                                            ViewV2.create(componentCall);
                                            let paramsLambda = () => {
                                                return {
                                                    onClose: () => {
                                                        this.showTabPanel = false;
                                                        this.maybeShowFab();
                                                    }
                                                };
                                            };
                                            componentCall.paramsGenerator_ = paramsLambda;
                                        }
                                        else {
                                            this.updateStateVarsOfChildByElmtId(elmtId, {});
                                        }
                                    }, { name: "TabPanel" });
                                }
                                __Common__.pop();
                            });
                        }
                        // 原版 y7：顶栏 f2604y0（RelativeLayout alignParentTop）与底栏 f2600w0
                        // （alignParentBottom）是各自锚定边的兄弟视图——用全屏包裹容器分别贴顶/
                        // 贴底（不能靠 Stack 全局 alignContent，传统布局两栏同现会叠到同一边）。
                        // 包裹容器自身 HitTestMode.None：空白区不拦截触摸、不阻塞子节点，
                        // 网页/主页照常收到手势与点击。
                        else {
                            this.ifElseBranchUpdateFunction(1, () => {
                            });
                        }
                    }, If);
                    If.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        If.create();
                        // 原版 y7：顶栏 f2604y0（RelativeLayout alignParentTop）与底栏 f2600w0
                        // （alignParentBottom）是各自锚定边的兄弟视图——用全屏包裹容器分别贴顶/
                        // 贴底（不能靠 Stack 全局 alignContent，传统布局两栏同现会叠到同一边）。
                        // 包裹容器自身 HitTestMode.None：空白区不拦截触摸、不阻塞子节点，
                        // 网页/主页照常收到手势与点击。
                        if (!this.settings.gameMode && !this.videoOverlay.active) {
                            this.ifElseBranchUpdateFunction(0, () => {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    Column.create();
                                    Column.width('100%');
                                    Column.height('100%');
                                    Column.justifyContent(FlexAlign.Start);
                                    Column.hitTestBehavior(HitTestMode.None);
                                }, Column);
                                this.TopBarArea.bind(this)();
                                Column.pop();
                            });
                        }
                        else {
                            this.ifElseBranchUpdateFunction(1, () => {
                            });
                        }
                    }, If);
                    If.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        If.create();
                        if (!this.settings.gameMode && !this.videoOverlay.active) {
                            this.ifElseBranchUpdateFunction(0, () => {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    Column.create();
                                    Column.width('100%');
                                    Column.height('100%');
                                    Column.justifyContent(FlexAlign.End);
                                    Column.hitTestBehavior(HitTestMode.None);
                                }, Column);
                                this.BottomBarArea.bind(this)();
                                Column.pop();
                            });
                        }
                        else {
                            this.ifElseBranchUpdateFunction(1, () => {
                            });
                        }
                    }, If);
                    If.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        Stack.pop();
        Navigation.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            __Common__.create();
            __Common__.position({ x: 0, y: 0 });
        }, __Common__);
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new 
                    // 全局唯一标题栏：由各 NavDestination 页面在 onReady/onWillAppear 时改写其内容
                    AppBarHeader(this, { transparentBackground: this.settings.isShowSettingsBackground()
                            && this.isSettingsStackActive() }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/pages/Index.ets", line: 2989, col: 7 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            transparentBackground: this.settings.isShowSettingsBackground()
                                && this.isSettingsStackActive()
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        transparentBackground: this.settings.isShowSettingsBackground()
                            && this.isSettingsStackActive()
                    });
                }
            }, { name: "AppBarHeader" });
        }
        __Common__.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.tabStore.current().loading) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        // 原版进度条：#59C2E5 → #A687E0 渐变，高 2dp（x8/h.x）
                        // 进度条显隐由 com.tuyafeng.support.widget.w 控制：f4373a.setVisibility(0)/8 直接切换，
                        // 无窗口动画、无淡入淡出（w.java 131、181、121 行），故此处不加 transition。
                        // 原版 db(f)：进度条 translationY 同步 —— 顶栏隐藏时随顶栏上移出屏、
                        // 底栏隐藏时 f12*p*height2（height2=-顶栏高或进度条高，见 6978-6983）
                        Progress.create({ value: this.tabStore.current().progress, total: 100, type: ProgressType.Linear });
                        // 原版进度条：#59C2E5 → #A687E0 渐变，高 2dp（x8/h.x）
                        // 进度条显隐由 com.tuyafeng.support.widget.w 控制：f4373a.setVisibility(0)/8 直接切换，
                        // 无窗口动画、无淡入淡出（w.java 131、181、121 行），故此处不加 transition。
                        // 原版 db(f)：进度条 translationY 同步 —— 顶栏隐藏时随顶栏上移出屏、
                        // 底栏隐藏时 f12*p*height2（height2=-顶栏高或进度条高，见 6978-6983）
                        Progress.width('100%');
                        // 原版进度条：#59C2E5 → #A687E0 渐变，高 2dp（x8/h.x）
                        // 进度条显隐由 com.tuyafeng.support.widget.w 控制：f4373a.setVisibility(0)/8 直接切换，
                        // 无窗口动画、无淡入淡出（w.java 131、181、121 行），故此处不加 transition。
                        // 原版 db(f)：进度条 translationY 同步 —— 顶栏隐藏时随顶栏上移出屏、
                        // 底栏隐藏时 f12*p*height2（height2=-顶栏高或进度条高，见 6978-6983）
                        Progress.height(2);
                        // 原版进度条：#59C2E5 → #A687E0 渐变，高 2dp（x8/h.x）
                        // 进度条显隐由 com.tuyafeng.support.widget.w 控制：f4373a.setVisibility(0)/8 直接切换，
                        // 无窗口动画、无淡入淡出（w.java 131、181、121 行），故此处不加 transition。
                        // 原版 db(f)：进度条 translationY 同步 —— 顶栏隐藏时随顶栏上移出屏、
                        // 底栏隐藏时 f12*p*height2（height2=-顶栏高或进度条高，见 6978-6983）
                        Progress.color(PROGRESS_GRADIENT);
                        // 原版进度条：#59C2E5 → #A687E0 渐变，高 2dp（x8/h.x）
                        // 进度条显隐由 com.tuyafeng.support.widget.w 控制：f4373a.setVisibility(0)/8 直接切换，
                        // 无窗口动画、无淡入淡出（w.java 131、181、121 行），故此处不加 transition。
                        // 原版 db(f)：进度条 translationY 同步 —— 顶栏隐藏时随顶栏上移出屏、
                        // 底栏隐藏时 f12*p*height2（height2=-顶栏高或进度条高，见 6978-6983）
                        Progress.backgroundColor(Color.Transparent);
                        // 原版进度条：#59C2E5 → #A687E0 渐变，高 2dp（x8/h.x）
                        // 进度条显隐由 com.tuyafeng.support.widget.w 控制：f4373a.setVisibility(0)/8 直接切换，
                        // 无窗口动画、无淡入淡出（w.java 131、181、121 行），故此处不加 transition。
                        // 原版 db(f)：进度条 translationY 同步 —— 顶栏隐藏时随顶栏上移出屏、
                        // 底栏隐藏时 f12*p*height2（height2=-顶栏高或进度条高，见 6978-6983）
                        Progress.position({ x: 0, y: this.effectiveInsetTop() });
                        // 原版进度条：#59C2E5 → #A687E0 渐变，高 2dp（x8/h.x）
                        // 进度条显隐由 com.tuyafeng.support.widget.w 控制：f4373a.setVisibility(0)/8 直接切换，
                        // 无窗口动画、无淡入淡出（w.java 131、181、121 行），故此处不加 transition。
                        // 原版 db(f)：进度条 translationY 同步 —— 顶栏隐藏时随顶栏上移出屏、
                        // 底栏隐藏时 f12*p*height2（height2=-顶栏高或进度条高，见 6978-6983）
                        Progress.translate({ y: this.effectiveLayout() === LAYOUT_TOOLBAR_TOP
                                ? -this.topBarTranslate() : this.bottomBarTranslate() });
                    }, Progress);
                });
            }
            // 原版 k6.f2594t0：模式2（点击隐藏）隐藏后的悬浮钮——
            // 尺寸 42dp（dimen v）、内边距 10dp、白圆底（drawable N1=cr.xml）、阴影 12dp。
            // 触摸三段（t0 1:1）：短按<300ms=显示工具栏；快拖出方向=五方向动作键；
            // 长按 300ms（alpha 0.5）=自由拖动，松手吸附九宫并持久化 fab(int)。
            // 摆放（Ga 1:1）：默认态 **只用** align + 四边 margin 36dp，绝不用 position
            // （position 传 undefined 会被当 0 → 飞到左上角，这就是之前「点不到」的原因）；
            // 仅自由拖动态才切 position 绝对定位。
            // 图标（u0.a 五态）：默认 cm 菜单，拖出方向换 b2 箭头并旋转
            // （左 0° / 右 180° / 上 90° / 下 -90°）。
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            // 原版 k6.f2594t0：模式2（点击隐藏）隐藏后的悬浮钮——
            // 尺寸 42dp（dimen v）、内边距 10dp、白圆底（drawable N1=cr.xml）、阴影 12dp。
            // 触摸三段（t0 1:1）：短按<300ms=显示工具栏；快拖出方向=五方向动作键；
            // 长按 300ms（alpha 0.5）=自由拖动，松手吸附九宫并持久化 fab(int)。
            // 摆放（Ga 1:1）：默认态 **只用** align + 四边 margin 36dp，绝不用 position
            // （position 传 undefined 会被当 0 → 飞到左上角，这就是之前「点不到」的原因）；
            // 仅自由拖动态才切 position 绝对定位。
            // 图标（u0.a 五态）：默认 cm 菜单，拖出方向换 b2 箭头并旋转
            // （左 0° / 右 180° / 上 90° / 下 -90°）。
            if (this.fabVisible || this.fabBallActive()) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        // 定位完全由这个包裹容器承担（原版 RelativeLayout + gravity/margin）：
                        // 拖动态容器全屏 + position 绝对；默认态容器全屏 + align 四象限，
                        // 内部 FAB 只挂 36dp margin（Ga 的 f13688g）。@Builder 返回 void
                        // 无法链式挂属性，故属性一律写在容器上。
                        Stack.create();
                        // 定位完全由这个包裹容器承担（原版 RelativeLayout + gravity/margin）：
                        // 拖动态容器全屏 + position 绝对；默认态容器全屏 + align 四象限，
                        // 内部 FAB 只挂 36dp margin（Ga 的 f13688g）。@Builder 返回 void
                        // 无法链式挂属性，故属性一律写在容器上。
                        Stack.width('100%');
                        // 定位完全由这个包裹容器承担（原版 RelativeLayout + gravity/margin）：
                        // 拖动态容器全屏 + position 绝对；默认态容器全屏 + align 四象限，
                        // 内部 FAB 只挂 36dp margin（Ga 的 f13688g）。@Builder 返回 void
                        // 无法链式挂属性，故属性一律写在容器上。
                        Stack.height('100%');
                        // 定位完全由这个包裹容器承担（原版 RelativeLayout + gravity/margin）：
                        // 拖动态容器全屏 + position 绝对；默认态容器全屏 + align 四象限，
                        // 内部 FAB 只挂 36dp margin（Ga 的 f13688g）。@Builder 返回 void
                        // 无法链式挂属性，故属性一律写在容器上。
                        Stack.align(this.fabCenterH
                            ? (this.fabAlignBottom ? Alignment.Bottom : Alignment.Top)
                            : (this.fabAlignRight
                                ? (this.fabAlignBottom ? Alignment.BottomEnd : Alignment.TopEnd)
                                : (this.fabAlignBottom ? Alignment.BottomStart : Alignment.TopStart)));
                        // 定位完全由这个包裹容器承担（原版 RelativeLayout + gravity/margin）：
                        // 拖动态容器全屏 + position 绝对；默认态容器全屏 + align 四象限，
                        // 内部 FAB 只挂 36dp margin（Ga 的 f13688g）。@Builder 返回 void
                        // 无法链式挂属性，故属性一律写在容器上。
                        Stack.hitTestBehavior(this.fabFreeDrag ? HitTestMode.Default : HitTestMode.None);
                    }, Stack);
                    this.FabButton.bind(this)();
                    // 定位完全由这个包裹容器承担（原版 RelativeLayout + gravity/margin）：
                    // 拖动态容器全屏 + position 绝对；默认态容器全屏 + align 四象限，
                    // 内部 FAB 只挂 36dp margin（Ga 的 f13688g）。@Builder 返回 void
                    // 无法链式挂属性，故属性一律写在容器上。
                    Stack.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.showSearch) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        // 原版 tb/k0（UrlInputFragment）：Fragment 根 RelativeLayout 本身就是压暗层
                        // （color a8 = #40808080，I3:783 g6.g().h(...).i(0x70808080)），点击空白处关闭。
                        // 输入行 f12383p0 用 ALIGN_PARENT_TOP/BOTTOM 贴顶/贴底（C3 uiflags bit1，k6.oa z10），
                        // 全宽 edge-to-edge；建议列表 f12391x0 是独立兄弟视图（BELOW/ABOVE），不是合并的卡片。
                        Column.create();
                        // 原版 tb/k0（UrlInputFragment）：Fragment 根 RelativeLayout 本身就是压暗层
                        // （color a8 = #40808080，I3:783 g6.g().h(...).i(0x70808080)），点击空白处关闭。
                        // 输入行 f12383p0 用 ALIGN_PARENT_TOP/BOTTOM 贴顶/贴底（C3 uiflags bit1，k6.oa z10），
                        // 全宽 edge-to-edge；建议列表 f12391x0 是独立兄弟视图（BELOW/ABOVE），不是合并的卡片。
                        Column.width('100%');
                        // 原版 tb/k0（UrlInputFragment）：Fragment 根 RelativeLayout 本身就是压暗层
                        // （color a8 = #40808080，I3:783 g6.g().h(...).i(0x70808080)），点击空白处关闭。
                        // 输入行 f12383p0 用 ALIGN_PARENT_TOP/BOTTOM 贴顶/贴底（C3 uiflags bit1，k6.oa z10），
                        // 全宽 edge-to-edge；建议列表 f12391x0 是独立兄弟视图（BELOW/ABOVE），不是合并的卡片。
                        Column.height('100%');
                        // 原版 tb/k0（UrlInputFragment）：Fragment 根 RelativeLayout 本身就是压暗层
                        // （color a8 = #40808080，I3:783 g6.g().h(...).i(0x70808080)），点击空白处关闭。
                        // 输入行 f12383p0 用 ALIGN_PARENT_TOP/BOTTOM 贴顶/贴底（C3 uiflags bit1，k6.oa z10），
                        // 全宽 edge-to-edge；建议列表 f12391x0 是独立兄弟视图（BELOW/ABOVE），不是合并的卡片。
                        Column.backgroundColor('#40808080');
                        // 原版 tb/k0（UrlInputFragment）：Fragment 根 RelativeLayout 本身就是压暗层
                        // （color a8 = #40808080，I3:783 g6.g().h(...).i(0x70808080)），点击空白处关闭。
                        // 输入行 f12383p0 用 ALIGN_PARENT_TOP/BOTTOM 贴顶/贴底（C3 uiflags bit1，k6.oa z10），
                        // 全宽 edge-to-edge；建议列表 f12391x0 是独立兄弟视图（BELOW/ABOVE），不是合并的卡片。
                        Column.transition(fadeInTransition());
                        // 原版 tb/k0（UrlInputFragment）：Fragment 根 RelativeLayout 本身就是压暗层
                        // （color a8 = #40808080，I3:783 g6.g().h(...).i(0x70808080)），点击空白处关闭。
                        // 输入行 f12383p0 用 ALIGN_PARENT_TOP/BOTTOM 贴顶/贴底（C3 uiflags bit1，k6.oa z10），
                        // 全宽 edge-to-edge；建议列表 f12391x0 是独立兄弟视图（BELOW/ABOVE），不是合并的卡片。
                        Column.onClick(() => {
                            this.showSearch = false;
                        });
                    }, Column);
                    // 原版 tb/k0（UrlInputFragment）：Fragment 根 RelativeLayout 本身就是压暗层
                    // （color a8 = #40808080，I3:783 g6.g().h(...).i(0x70808080)），点击空白处关闭。
                    // 输入行 f12383p0 用 ALIGN_PARENT_TOP/BOTTOM 贴顶/贴底（C3 uiflags bit1，k6.oa z10），
                    // 全宽 edge-to-edge；建议列表 f12391x0 是独立兄弟视图（BELOW/ABOVE），不是合并的卡片。
                    Column.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Column.create();
                        Column.width('100%');
                        Column.height('100%');
                        Column.justifyContent(this.effectiveLayout() === LAYOUT_TOOLBAR_BOTTOM || this.effectiveLayout() === LAYOUT_DOUBLE
                            ? FlexAlign.End : FlexAlign.Start);
                        Column.padding(this.effectiveLayout() === LAYOUT_TOOLBAR_BOTTOM || this.effectiveLayout() === LAYOUT_DOUBLE
                            ? { bottom: this.effectiveInsetBottom() } : { top: this.effectiveInsetTop() });
                        Column.hitTestBehavior(HitTestMode.None);
                        Column.transition(fadeInTransition());
                    }, Column);
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new SearchOverlay(this, {
                                    initialText: this.searchInitialText,
                                    // 布局 2/3 输入条贴底（k6.oa：z10 = (W0==2||W0==3)?false:true）
                                    barAtTop: this.effectiveLayout() !== LAYOUT_TOOLBAR_BOTTOM
                                        && this.effectiveLayout() !== LAYOUT_DOUBLE,
                                    // 原版 k6.oa U0：工具栏当前背景色（theme-color 适配）；等于默认色时传空串
                                    // （bit2 zB2 = U0!=0 && 非夜间强制），面板据此反色并复用背景色
                                    toolbarBg: this.toolbarCustomBg(),
                                    nightActive: this.settings.isNightActive(),
                                    themeEpoch: this.settings.colorEpoch,
                                    onClose: () => {
                                        this.showSearch = false;
                                    }
                                }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/pages/Index.ets", line: 3061, col: 11 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        initialText: this.searchInitialText,
                                        // 布局 2/3 输入条贴底（k6.oa：z10 = (W0==2||W0==3)?false:true）
                                        barAtTop: this.effectiveLayout() !== LAYOUT_TOOLBAR_BOTTOM
                                            && this.effectiveLayout() !== LAYOUT_DOUBLE,
                                        // 原版 k6.oa U0：工具栏当前背景色（theme-color 适配）；等于默认色时传空串
                                        // （bit2 zB2 = U0!=0 && 非夜间强制），面板据此反色并复用背景色
                                        toolbarBg: this.toolbarCustomBg(),
                                        nightActive: this.settings.isNightActive(),
                                        themeEpoch: this.settings.colorEpoch,
                                        onClose: () => {
                                            this.showSearch = false;
                                        }
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                    initialText: this.searchInitialText,
                                    // 布局 2/3 输入条贴底（k6.oa：z10 = (W0==2||W0==3)?false:true）
                                    barAtTop: this.effectiveLayout() !== LAYOUT_TOOLBAR_BOTTOM
                                        && this.effectiveLayout() !== LAYOUT_DOUBLE,
                                    // 原版 k6.oa U0：工具栏当前背景色（theme-color 适配）；等于默认色时传空串
                                    // （bit2 zB2 = U0!=0 && 非夜间强制），面板据此反色并复用背景色
                                    toolbarBg: this.toolbarCustomBg(),
                                    nightActive: this.settings.isNightActive(),
                                    themeEpoch: this.settings.colorEpoch
                                });
                            }
                        }, { name: "SearchOverlay" });
                    }
                    Column.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.showOpenHarmonyScanner) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        __Common__.create();
                        __Common__.width('100%');
                        __Common__.height('100%');
                        __Common__.zIndex(40);
                    }, __Common__);
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new OpenHarmonyQrScanner(this, {
                                    context: this.getUIContext().getHostContext() as common.UIAbilityContext,
                                    onResult: (scanned: string): void => {
                                        this.showOpenHarmonyScanner = false;
                                        const target = resolveScanTarget(scanned, this.settings.engineKey, this.settings.activeEngineTemplate());
                                        if (target !== '') {
                                            this.tabStore.navigate(target);
                                        }
                                    },
                                    onClose: (): void => {
                                        this.showOpenHarmonyScanner = false;
                                    }
                                }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/pages/Index.ets", line: 3088, col: 9 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        context: this.getUIContext().getHostContext() as common.UIAbilityContext,
                                        onResult: (scanned: string): void => {
                                            this.showOpenHarmonyScanner = false;
                                            const target = resolveScanTarget(scanned, this.settings.engineKey, this.settings.activeEngineTemplate());
                                            if (target !== '') {
                                                this.tabStore.navigate(target);
                                            }
                                        },
                                        onClose: (): void => {
                                            this.showOpenHarmonyScanner = false;
                                        }
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                    context: this.getUIContext().getHostContext() as common.UIAbilityContext
                                });
                            }
                        }, { name: "OpenHarmonyQrScanner" });
                    }
                    __Common__.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.showMenu) {
                this.ifElseBranchUpdateFunction(0, () => {
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new MenuSheet(this, {
                                    onClose: () => {
                                        this.showMenu = false;
                                    },
                                    onOpenHarmonyScan: (): void => {
                                        // 菜单已判定系统扫码不可用时直接弹自建取景器，不再绕回 startScan 重试一遍
                                        this.showOpenHarmonyScanner = true;
                                    },
                                    onOpenPage: (page: string) => {
                                        this.showMenu = false;
                                        this.openPage(page);
                                    },
                                    onFindInPage: () => {
                                        this.showFindBar = true;
                                    },
                                    onFreeSelect: (): void => {
                                        // v7.5.0（原版 FreeSelectController）：当前页进入自由复制模式
                                        try {
                                            this.tabStore.current().controller.runJavaScript(freeSelectArmJs()).catch(() => {
                                            });
                                        }
                                        catch (error) {
                                            console.error('start free select failed');
                                        }
                                    },
                                    onShare: () => {
                                        this.shareCurrentPage();
                                    },
                                    onSavePage: () => {
                                        this.showSavePageDialog();
                                    },
                                    onOpenMedia: (urls: string[]) => {
                                        this.mediaList = urls;
                                        this.showMediaList = true;
                                    },
                                    onOpenAi: () => {
                                        this.openAi();
                                    },
                                    onOpenReader: () => {
                                        this.toggleReader();
                                    },
                                    onReadAloud: () => {
                                        this.startReadAloud();
                                    },
                                    // 原版 P9 case2 → W9()：菜单长按书签请求打开书签快捷选择对话框（承载在本页）
                                    onOpenBookmarkDialog: () => {
                                        this.openBookmarkDialog();
                                    },
                                    // 原版 W9()（a8.k 书签快捷选择对话框）选中书签 → 由**当前标签**打开。
                                    // 该回调已不使用（对话框承载统一收敛到 Index 的 showBookmarkPicker 块），
                                    // 保留仅为 MenuSheet 侧接口完整性；行为按原版语义实现以免误用。
                                    onOpenUrlInNewTab: (url: string) => {
                                        this.navigateFromBookmarkPicker(url);
                                    }
                                }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/pages/Index.ets", line: 3107, col: 9 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        onClose: () => {
                                            this.showMenu = false;
                                        },
                                        onOpenHarmonyScan: (): void => {
                                            // 菜单已判定系统扫码不可用时直接弹自建取景器，不再绕回 startScan 重试一遍
                                            this.showOpenHarmonyScanner = true;
                                        },
                                        onOpenPage: (page: string) => {
                                            this.showMenu = false;
                                            this.openPage(page);
                                        },
                                        onFindInPage: () => {
                                            this.showFindBar = true;
                                        },
                                        onFreeSelect: (): void => {
                                            // v7.5.0（原版 FreeSelectController）：当前页进入自由复制模式
                                            try {
                                                this.tabStore.current().controller.runJavaScript(freeSelectArmJs()).catch(() => {
                                                });
                                            }
                                            catch (error) {
                                                console.error('start free select failed');
                                            }
                                        },
                                        onShare: () => {
                                            this.shareCurrentPage();
                                        },
                                        onSavePage: () => {
                                            this.showSavePageDialog();
                                        },
                                        onOpenMedia: (urls: string[]) => {
                                            this.mediaList = urls;
                                            this.showMediaList = true;
                                        },
                                        onOpenAi: () => {
                                            this.openAi();
                                        },
                                        onOpenReader: () => {
                                            this.toggleReader();
                                        },
                                        onReadAloud: () => {
                                            this.startReadAloud();
                                        },
                                        // 原版 P9 case2 → W9()：菜单长按书签请求打开书签快捷选择对话框（承载在本页）
                                        onOpenBookmarkDialog: () => {
                                            this.openBookmarkDialog();
                                        },
                                        // 原版 W9()（a8.k 书签快捷选择对话框）选中书签 → 由**当前标签**打开。
                                        // 该回调已不使用（对话框承载统一收敛到 Index 的 showBookmarkPicker 块），
                                        // 保留仅为 MenuSheet 侧接口完整性；行为按原版语义实现以免误用。
                                        onOpenUrlInNewTab: (url: string) => {
                                            this.navigateFromBookmarkPicker(url);
                                        }
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {});
                            }
                        }, { name: "MenuSheet" });
                    }
                });
            }
            // 原版 a8.k 书签快捷选择对话框（W9()）：工具栏动作 30 入口
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            // 原版 a8.k 书签快捷选择对话框（W9()）：工具栏动作 30 入口
            if (this.showBookmarkPicker) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Stack.create({ alignContent: Alignment.Center });
                        Stack.width('100%');
                        Stack.height('100%');
                        Stack.backgroundColor('rgba(0,0,0,0.4)');
                        Stack.transition(dimTransition(240));
                        Stack.onClick(() => {
                            this.showBookmarkPicker = false;
                        });
                    }, Stack);
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new BookmarkPickerDialog(this, {
                                    onPickUrl: (url: string): void => {
                                        this.showBookmarkPicker = false;
                                        this.navigateFromBookmarkPicker(url);
                                    },
                                    onDismiss: (): void => {
                                        this.showBookmarkPicker = false;
                                    }
                                }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/pages/Index.ets", line: 3165, col: 11 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        onPickUrl: (url: string): void => {
                                            this.showBookmarkPicker = false;
                                            this.navigateFromBookmarkPicker(url);
                                        },
                                        onDismiss: (): void => {
                                            this.showBookmarkPicker = false;
                                        }
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {});
                            }
                        }, { name: "BookmarkPickerDialog" });
                    }
                    Stack.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.showFindBar) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        // 原版 k6.ob（7887）：查找条 f8.h 宽 = N8()、gravity = BOTTOM|END —— 贴窗口底部、靠右缘。
                        // 竖屏 N8()=全宽无差异；横屏宽受限且贴右（与菜单/标签面板同规格）。
                        Row.create();
                        // 原版 k6.ob（7887）：查找条 f8.h 宽 = N8()、gravity = BOTTOM|END —— 贴窗口底部、靠右缘。
                        // 竖屏 N8()=全宽无差异；横屏宽受限且贴右（与菜单/标签面板同规格）。
                        Row.width(this.menuAvailableSizeVp());
                        // 原版 k6.ob（7887）：查找条 f8.h 宽 = N8()、gravity = BOTTOM|END —— 贴窗口底部、靠右缘。
                        // 竖屏 N8()=全宽无差异；横屏宽受限且贴右（与菜单/标签面板同规格）。
                        Row.alignItems(VerticalAlign.Center);
                        // 原版 k6.ob（7887）：查找条 f8.h 宽 = N8()、gravity = BOTTOM|END —— 贴窗口底部、靠右缘。
                        // 竖屏 N8()=全宽无差异；横屏宽受限且贴右（与菜单/标签面板同规格）。
                        Row.position({
                            x: this.windowWidthVp() - this.menuAvailableSizeVp(),
                            y: this.windowHeightVp() - this.bottomBarHeightVp
                        });
                    }, Row);
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new FindBar(this, {
                                    tab: this.tabStore.current(),
                                    onClose: () => {
                                        this.showFindBar = false;
                                    }
                                }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/pages/Index.ets", line: 3187, col: 11 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        tab: this.tabStore.current(),
                                        onClose: () => {
                                            this.showFindBar = false;
                                        }
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                    tab: this.tabStore.current()
                                });
                            }
                        }, { name: "FindBar" });
                    }
                    // 原版 k6.ob（7887）：查找条 f8.h 宽 = N8()、gravity = BOTTOM|END —— 贴窗口底部、靠右缘。
                    // 竖屏 N8()=全宽无差异；横屏宽受限且贴右（与菜单/标签面板同规格）。
                    Row.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.showAi) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        // 原版 b9/g Dialog：b9/g.java 232-233 行 —— attributes.dimAmount = 0.2f，
                        // windowAnimations = (gravity & 48) == 48 ? style q(anim/m,l) : style r(anim/k,n)。
                        // 竖屏贴底 → style r（anim/k 160ms accelerate 上滑）；横屏居中 → style q（anim/m 下落）。
                        Column.create();
                        // 原版 b9/g Dialog：b9/g.java 232-233 行 —— attributes.dimAmount = 0.2f，
                        // windowAnimations = (gravity & 48) == 48 ? style q(anim/m,l) : style r(anim/k,n)。
                        // 竖屏贴底 → style r（anim/k 160ms accelerate 上滑）；横屏居中 → style q（anim/m 下落）。
                        Column.width('100%');
                        // 原版 b9/g Dialog：b9/g.java 232-233 行 —— attributes.dimAmount = 0.2f，
                        // windowAnimations = (gravity & 48) == 48 ? style q(anim/m,l) : style r(anim/k,n)。
                        // 竖屏贴底 → style r（anim/k 160ms accelerate 上滑）；横屏居中 → style q（anim/m 下落）。
                        Column.height('100%');
                        // 原版 b9/g Dialog：b9/g.java 232-233 行 —— attributes.dimAmount = 0.2f，
                        // windowAnimations = (gravity & 48) == 48 ? style q(anim/m,l) : style r(anim/k,n)。
                        // 竖屏贴底 → style r（anim/k 160ms accelerate 上滑）；横屏居中 → style q（anim/m 下落）。
                        Column.backgroundColor('#33000000');
                        // 原版 b9/g Dialog：b9/g.java 232-233 行 —— attributes.dimAmount = 0.2f，
                        // windowAnimations = (gravity & 48) == 48 ? style q(anim/m,l) : style r(anim/k,n)。
                        // 竖屏贴底 → style r（anim/k 160ms accelerate 上滑）；横屏居中 → style q（anim/m 下落）。
                        Column.transition(dimTransition(160));
                        // 原版 b9/g Dialog：b9/g.java 232-233 行 —— attributes.dimAmount = 0.2f，
                        // windowAnimations = (gravity & 48) == 48 ? style q(anim/m,l) : style r(anim/k,n)。
                        // 竖屏贴底 → style r（anim/k 160ms accelerate 上滑）；横屏居中 → style q（anim/m 下落）。
                        Column.onClick(() => {
                            this.showAi = false;
                        });
                    }, Column);
                    // 原版 b9/g Dialog：b9/g.java 232-233 行 —— attributes.dimAmount = 0.2f，
                    // windowAnimations = (gravity & 48) == 48 ? style q(anim/m,l) : style r(anim/k,n)。
                    // 竖屏贴底 → style r（anim/k 160ms accelerate 上滑）；横屏居中 → style q（anim/m 下落）。
                    Column.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        // 竖屏：底部面板，宽 MATCH 高 max/9*5；横屏：居中面板，宽 min(440dp, max/2) 高 MATCH
                        Column.create();
                        // 竖屏：底部面板，宽 MATCH 高 max/9*5；横屏：居中面板，宽 min(440dp, max/2) 高 MATCH
                        Column.width(this.isLandscape ? this.aiPanelWidthVp : '100%');
                        // 竖屏：底部面板，宽 MATCH 高 max/9*5；横屏：居中面板，宽 min(440dp, max/2) 高 MATCH
                        Column.height(this.isLandscape ? '100%' : this.aiPanelHeightVp);
                        // 竖屏：底部面板，宽 MATCH 高 max/9*5；横屏：居中面板，宽 min(440dp, max/2) 高 MATCH
                        Column.justifyContent(this.isLandscape ? FlexAlign.Center : FlexAlign.End);
                        // 竖屏：底部面板，宽 MATCH 高 max/9*5；横屏：居中面板，宽 min(440dp, max/2) 高 MATCH
                        Column.alignItems(this.isLandscape ? HorizontalAlign.Center : HorizontalAlign.Start);
                        // 竖屏：底部面板，宽 MATCH 高 max/9*5；横屏：居中面板，宽 min(440dp, max/2) 高 MATCH
                        Column.transition(this.isLandscape ? menuTransitionTop() : menuTransition());
                        // 竖屏：底部面板，宽 MATCH 高 max/9*5；横屏：居中面板，宽 min(440dp, max/2) 高 MATCH
                        Column.onClick(() => {
                            this.showAi = false;
                        });
                    }, Column);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        __Common__.create();
                        __Common__.width('100%');
                        __Common__.height('100%');
                        __Common__.backgroundColor({ "id": 16777921, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        __Common__.padding(this.isLandscape ? { top: this.effectiveInsetTop() } : { bottom: this.effectiveInsetBottom() });
                    }, __Common__);
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new AiPanel(this, {
                                    initAttachment: this.aiAttachment,
                                    initThreadId: this.aiInitThreadId,
                                    onClose: () => {
                                        this.showAi = false;
                                    },
                                    onOpenSettings: () => {
                                        this.showAi = false;
                                        this.openPage('aiSettings');
                                    },
                                    registerBack: (handler: () => boolean) => {
                                        this.aiBackHandler = handler;
                                    }
                                }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/pages/Index.ets", line: 3215, col: 11 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        initAttachment: this.aiAttachment,
                                        initThreadId: this.aiInitThreadId,
                                        onClose: () => {
                                            this.showAi = false;
                                        },
                                        onOpenSettings: () => {
                                            this.showAi = false;
                                            this.openPage('aiSettings');
                                        },
                                        registerBack: (handler: () => boolean) => {
                                            this.aiBackHandler = handler;
                                        }
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                    initAttachment: this.aiAttachment,
                                    initThreadId: this.aiInitThreadId
                                });
                            }
                        }, { name: "AiPanel" });
                    }
                    __Common__.pop();
                    // 竖屏：底部面板，宽 MATCH 高 max/9*5；横屏：居中面板，宽 min(440dp, max/2) 高 MATCH
                    Column.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.showMediaList) {
                this.ifElseBranchUpdateFunction(0, () => {
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new MediaListPage(this, {
                                    mediaUrls: this.mediaList,
                                    onClose: () => {
                                        this.showMediaList = false;
                                    }
                                }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/pages/Index.ets", line: 3245, col: 9 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        mediaUrls: this.mediaList,
                                        onClose: () => {
                                            this.showMediaList = false;
                                        }
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                    mediaUrls: this.mediaList
                                });
                            }
                        }, { name: "MediaListPage" });
                    }
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.downloadConfirm !== null) {
                this.ifElseBranchUpdateFunction(0, () => {
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new DownloadConfirmOverlay(this, {
                                    info: this.downloadConfirm,
                                    onDone: () => {
                                        this.downloadConfirm = null;
                                    }
                                }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/pages/Index.ets", line: 3253, col: 9 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        info: this.downloadConfirm,
                                        onDone: () => {
                                            this.downloadConfirm = null;
                                        }
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                    info: this.downloadConfirm
                                });
                            }
                        }, { name: "DownloadConfirmOverlay" });
                    }
                });
            }
            // 保存网页弹窗（原版 k6.m0：标题 ar、预填标题、hint kg、复选框 sb）
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            // 保存网页弹窗（原版 k6.m0：标题 ar、预填标题、hint kg、复选框 sb）
            if (this.showSavePage) {
                this.ifElseBranchUpdateFunction(0, () => {
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new SavePageDialog(this, {
                                    initialName: this.savePageName,
                                    asPdf: this.saveAsPdf,
                                    onCancel: () => {
                                        this.showSavePage = false;
                                    },
                                    onConfirm: (name: string, asPdf: boolean) => {
                                        this.savePageName = name;
                                        this.saveAsPdf = asPdf;
                                        this.applySavePage();
                                    }
                                }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/pages/Index.ets", line: 3262, col: 9 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        initialName: this.savePageName,
                                        asPdf: this.saveAsPdf,
                                        onCancel: () => {
                                            this.showSavePage = false;
                                        },
                                        onConfirm: (name: string, asPdf: boolean) => {
                                            this.savePageName = name;
                                            this.saveAsPdf = asPdf;
                                            this.applySavePage();
                                        }
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                    initialName: this.savePageName,
                                    asPdf: this.saveAsPdf
                                });
                            }
                        }, { name: "SavePageDialog" });
                    }
                });
            }
            // 原版 k6.xb：朗读悬浮控件（贴左边缘、可纵向拖拽）
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            // 原版 k6.xb：朗读悬浮控件（贴左边缘、可纵向拖拽）
            if (this.readAloudFloatVisible) {
                this.ifElseBranchUpdateFunction(0, () => {
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new ReadAloudFloat(this, {
                                    playing: this.readAloudPlaying,
                                    onAction: (action: number) => {
                                        this.onReadAloudAction(action);
                                    }
                                }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/pages/Index.ets", line: 3278, col: 9 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        playing: this.readAloudPlaying,
                                        onAction: (action: number) => {
                                            this.onReadAloudAction(action);
                                        }
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                    playing: this.readAloudPlaying
                                });
                            }
                        }, { name: "ReadAloudFloat" });
                    }
                });
            }
            // 原版 k6.ha()/j8.p：朗读面板（min(4/5W,450)×min(4/5H,600) 弹窗）
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            // 原版 k6.ha()/j8.p：朗读面板（min(4/5W,450)×min(4/5H,600) 弹窗）
            if (this.showReadAloudPanel) {
                this.ifElseBranchUpdateFunction(0, () => {
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new ReadAloudPanel(this, {
                                    onClose: () => {
                                        this.showReadAloudPanel = false;
                                    },
                                    onSpeedChanged: (speed: number) => {
                                        this.readAloudController.getEngine().setSpeed(speed);
                                    }
                                }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/pages/Index.ets", line: 3288, col: 9 });
                                ViewPU.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        onClose: () => {
                                            this.showReadAloudPanel = false;
                                        },
                                        onSpeedChanged: (speed: number) => {
                                            this.readAloudController.getEngine().setSpeed(speed);
                                        }
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {});
                            }
                        }, { name: "ReadAloudPanel" });
                    }
                });
            }
            // 原版 k6.Eb/f8.w0：划词翻译浮层
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new 
                    // 原版 k6.Eb/f8.w0：划词翻译浮层
                    TranslatePanel(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/pages/Index.ets", line: 3299, col: 7 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {};
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {});
                }
            }, { name: "TranslatePanel" });
        }
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new 
                    // 原版 k6.Db(boolean)：翻译菜单弹窗（菜单长按/长按翻译键；CSP 回落时仅 3 项）
                    TranslateMenuDialog(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/pages/Index.ets", line: 3302, col: 7 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {};
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {});
                }
            }, { name: "TranslateMenuDialog" });
        }
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new 
                    // v7.5.0 新增（原版 FreeSelectController + t.xml 面板）：自由复制底部面板
                    FreeSelectPanel(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/pages/Index.ets", line: 3305, col: 7 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {};
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {});
                }
            }, { name: "FreeSelectPanel" });
        }
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            // 原版 g6.n.r：Snackbar（底部深色条 + 动作按钮）
            if (this.snackbarText !== '') {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Column.create();
                        Column.width('100%');
                        Column.height('100%');
                        Column.justifyContent(FlexAlign.End);
                        Column.alignItems(HorizontalAlign.Center);
                        Column.hitTestBehavior(HitTestMode.Transparent);
                    }, Column);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Row.create();
                        Row.width('100%');
                        Row.padding({ left: 16, right: 8, top: 12, bottom: 12 });
                        Row.backgroundColor('#F0322F2F');
                        Row.borderRadius(4);
                        Row.margin({ left: 12, right: 12, bottom: 56 });
                        Row.transition(TransitionEffect.OPACITY.animation({ duration: 180, curve: DECELERATE_CURVE })
                            .combine(TransitionEffect.translate({ y: 20 })
                            .animation({ duration: 180, curve: DECELERATE_CURVE })));
                    }, Row);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create(this.snackbarText);
                        Text.fontSize(14);
                        Text.fontColor('#DEFFFFFF');
                        Text.maxLines(2);
                        Text.layoutWeight(1);
                    }, Text);
                    Text.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        If.create();
                        if (this.snackbarActionText !== '') {
                            this.ifElseBranchUpdateFunction(0, () => {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    Text.create(this.snackbarActionText);
                                    Text.fontSize(14);
                                    Text.fontWeight(FontWeight.Medium);
                                    Text.fontColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                    Text.padding({ left: 12, right: 4, top: 6, bottom: 6 });
                                    Text.onClick(() => {
                                        const cb = this.snackbarCallback;
                                        this.snackbarText = '';
                                        this.snackbarActionText = '';
                                        this.snackbarCallback = null;
                                        if (this.snackbarTimer >= 0) {
                                            clearTimeout(this.snackbarTimer);
                                            this.snackbarTimer = -1;
                                        }
                                        if (cb !== null) {
                                            cb();
                                        }
                                    });
                                }, Text);
                                Text.pop();
                            });
                        }
                        else {
                            this.ifElseBranchUpdateFunction(1, () => {
                            });
                        }
                    }, If);
                    If.pop();
                    Row.pop();
                    Column.pop();
                });
            }
            // 原版 k6 自定义视图（全屏视频容器）：置于内容之上、整窗夜间滤镜之下
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new 
                    // 原版 k6 自定义视图（全屏视频容器）：置于内容之上、整窗夜间滤镜之下
                    VideoPlayerOverlay(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/pages/Index.ets", line: 3356, col: 7 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {};
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {});
                }
            }, { name: "VideoPlayerOverlay" });
        }
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            // 原版 k6 Hb()：整窗黑色滤镜，夜间生效时 alpha=max(128, 主页背景不透明度/100*255)
            if (this.settings.isNightActive()) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Column.create();
                        Column.width('100%');
                        Column.height('100%');
                        Column.backgroundColor(`#${this.windowFilterAlphaHex()}000000`);
                        Column.hitTestBehavior(HitTestMode.None);
                        Column.transition(TransitionEffect.opacity(0.2).animation({ duration: 300, curve: ACCELERATE_CURVE }));
                    }, Column);
                    Column.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        // 原版 c8/y7（Shell 根布局）：RelativeLayout 全屏容器，网页 f2586p0 铺满
        // （Jb:4645 RelativeLayout.LayoutParams(-1,-1)），顶栏 f2604y0 / 底栏 f2600w0
        // 悬浮其上，db(p) 用 translationY 收放 —— 网页不位移，隐藏时自然扩到全屏。
        Stack.pop();
    }
    private windowFilterAlphaHex(): string {
        // 原版 k6.Hb：alpha = max(背景亮度>=192 ? 128 : 64, 不透明度%*255)
        const dim = Math.round(this.settings.homeBgOpacity / 100 * 255);
        const bgColor = this.settings.homeBgColor;
        let floorAlpha = 128;
        if (this.tabStore.current().isHomePage() && bgColor !== '' && bgColor.length >= 7) {
            const r = parseInt(bgColor.substring(1, 3), 16);
            const g = parseInt(bgColor.substring(3, 5), 16);
            const b = parseInt(bgColor.substring(5, 7), 16);
            floorAlpha = (r * 0.299 + g * 0.587 + b * 0.114) >= 192 ? 128 : 64;
        }
        const alpha = Math.max(floorAlpha, dim);
        const h = alpha.toString(16);
        return h.length === 1 ? `0${h}` : h;
    }
    // 原版阅读模式开关（c0.j 进入 / c0.i 退出）：注入到当前标签的 Web 组件内。
    // 配色联动对齐原版：进阅读 T7() → Nb(阅读主题色,true)（k6.java:5883）——工具栏与
    // 系统栏整体切到阅读主题色并写入 d8.g 缓存；退出 c3() → d8.g.e(url) 清缓存 +
    // Nb(-1,false) 恢复默认配色（k6.java:2739-2741）。
    private toggleReader(): void {
        const tab = this.tabStore.current();
        if (tab.isHomePage()) {
            this.getUIContext().getPromptAction().showToast({
                message: { "id": 16777719, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: 1500
            });
            return;
        }
        Reader.isInReader(tab).then((inReader: boolean) => {
            if (inReader) {
                // 原版 c3（k6.java:2728-2743）：退出 → 清缓存 + setAccentColor(-1) + Nb(-1)
                ThemeColorCache.getInstance().remove(tab.url);
                tab.themeColor = '';
                this.syncSystemBarContentColor();
                return Reader.exitReader(tab);
            }
            // 原版 k6.B8：进入阅读前 wld 命中 → g6.n.q(O1)「不支持该网站」，不执行阅读检查
            if (RemoteConfig.getInstance().isInWld(tab.url)) {
                this.getUIContext().getPromptAction().showToast({
                    message: { "id": 16777820, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: 1500
                });
                return;
            }
            const themeColor = READER_THEME_COLORS[this.settings.readerTheme];
            return Reader.injectReaderScripts(tab).then(() => {
                return Reader.enterReader(tab, themeColor, this.settings.readerFontSize, this.settings.readerCustomCss);
            }).then((ok: boolean) => {
                if (ok) {
                    // 原版 T7（k6.java:5870-5884）：c0.f 注入主题 + d8.g.f(url,color) + Nb(color,true)
                    // ARGB 0 → 原版 c0.f/f6985a.f 转 -1（白）
                    const effective = themeColor === 0 ? '#FFFFFF' :
                        `#${(themeColor & 0xFFFFFF).toString(16).padStart(6, '0')}`;
                    ThemeColorCache.getInstance().put(tab.url, effective);
                    tab.themeColor = effective;
                    this.syncSystemBarContentColor();
                }
                else {
                    this.getUIContext().getPromptAction().showToast({
                        message: { "id": 16777719, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: 1500
                    });
                }
            });
        }).catch(() => {
            console.error('toggle reader failed');
        });
    }
    private openPage(page: string): void {
        if (page.startsWith('settings') && !this.isSettingsStackActive()) {
            this.settings.refreshSettingsBackgroundVisible();
        }
        this.mainNavStack.pushPathByName(page, '', true);
    }
    private isSettingsStackActive(): boolean {
        return this.mainNavStack.getAllPathName().some((name: string): boolean => name.startsWith('settings'));
    }
    private isSettingsRouteName(name: string): boolean {
        return name.startsWith('settings') || name.startsWith('ai') ||
            name === 'siteSettings' || name === 'rules' || name === 'userScripts' ||
            name === 'webScripts' || name === 'menuCustom' || name === 'toolbarCustom' ||
            name === 'longPressCustom' || name === 'uaPage' || name === 'uaEditPage' ||
            name === 'fontPage' || name === 'syncPage' || name === 'licensePage' ||
            name === 'readerCss' || name === 'homeCss' || name === 'keyboardShortcuts' ||
            name === 'siteAll' || name === 'fontSettings' || name === 'permissionPage' ||
            name === 'cookiesSetting' || name === 'popupSetting' || name === 'adBlockException' ||
            name === 'siteDetail' || name === 'desktopMode' || name === 'uaException' ||
            name === 'imageSetting' || name === 'jsSetting' || name === 'sslWhitelist';
    }
    private homeCssBackgroundUrl(): string {
        return parseHomeCss(this.settings.customCss).urlValue(['body', 'html', '#content']);
    }
    private isBlurSupported(): boolean {
        return true;
    }
    private homeBackgroundImageUrl(): string {
        const path = this.settings.homeBgImage !== '' ? this.settings.homeBgImage : this.homeCssBackgroundUrl();
        return path.startsWith('file://') ? path : `file://${path}`;
    }
    // 原版背景图遮罩 alpha：bginfo 低 7 位不透明度 0-100 → 00-FF（与 HomePage 同式）
    private homeBgOverlayAlpha(): string {
        const alpha = Math.round(this.settings.homeBgOpacity * 2.55);
        return alpha.toString(16).padStart(2, '0');
    }
    // 书签页带文件夹参数（原版 k6.u 8657/8567：?folder= 数字 id / folder://X 名称）：
    // param JSON 由 BookmarkPage onReady 读取
    private openBookmarksAtFolder(folderId: number, folderName: string): void {
        const param: Record<string, string> = new Object() as Record<string, string>;
        param['folder'] = String(folderId);
        param['folderName'] = folderName;
        this.mainNavStack.pushPathByName('bookmarks', JSON.stringify(param), true);
    }
    // 原版 k6.ga()：扫码入口。系统 ScanKit 优先（手机走系统界面），能力缺失时回落自建取景器
    private startScan(): void {
        const context = this.getUIContext().getHostContext() as common.UIAbilityContext;
        if (context === undefined) {
            return;
        }
        this.showMenu = false;
        scanWithSystem(context).then((attempt: ScanAttempt) => {
            if (attempt.outcome === ScanOutcome.UNAVAILABLE) {
                this.showOpenHarmonyScanner = true;
                return;
            }
            // CANCELLED / EMPTY 都无需动作
            const target = resolveScanTarget(attempt.text, this.settings.engineKey, this.settings.activeEngineTemplate());
            if (target !== '') {
                this.tabStore.navigate(target);
            }
        });
    }
    // ===== 原版朗读（k6.va/G3/p3/E3/xb/ha）=====
    // 原版 k6.va()：朗读入口 —— JS 禁用提示 → 初始化控制器/引擎 → 稍等提示 → 抽取正文
    private startReadAloud(): void {
        const tab = this.tabStore.current();
        // 原版 na.e1(url)：全局 JS 开关（webflag 位8）被网站设定 JavaScript 覆盖（ca.d 按 host 查 ba.b.B(zT)）
        const jsEnabled = this.settings.siteJavaScriptEnabled(hostOf(tab.url));
        if (!jsEnabled) {
            this.getUIContext().getPromptAction().showToast({
                message: { "id": 16777757, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: 1500
            });
            return;
        }
        const context = this.getUIContext().getHostContext() as common.UIAbilityContext;
        if (context !== undefined) {
            this.readAloudController.initService(context);
        }
        // 原版 I1.g().g(settings.O())：引擎语速
        this.readAloudController.getEngine().setSpeed(this.settings.readAloudSpeed);
        const state = this.readAloudController.getEngine().getState();
        if (state !== 0 && state !== 1 && state !== 2) {
            this.getUIContext().getPromptAction().showToast({
                message: { "id": 16777756, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: 1500
            });
            return;
        }
        this.getUIContext().getPromptAction().showToast({
            message: { "id": 16777763, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: 1500
        });
        const taskId = `ra${Date.now()}${Math.floor(Math.random() * 100000)}`;
        const url = tab.url;
        const title = tab.title;
        try {
            tab.controller.runJavaScript(READ_ALOUD_EXTRACT_JS, (error: BusinessError, result: string) => {
                if (error) {
                    console.error(`read aloud extract failed: ${error.code}`);
                    this.getUIContext().getPromptAction().showToast({
                        message: { "id": 16777753, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: 1500
                    });
                    return;
                }
                this.submitReadAloud(taskId, url, title, result);
            });
        }
        catch (error) {
            console.error('runJavaScript read aloud failed');
            this.getUIContext().getPromptAction().showToast({
                message: { "id": 16777753, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: 1500
            });
        }
    }
    // 原版 k6.G3 → p3：切分句子 → 提交任务 → 播放 → Snackbar「开始朗读/查看」→ 显示悬浮控件
    private submitReadAloud(taskId: string, url: string, title: string, json: string): void {
        const sentences = sentencesFromJson(json);
        if (sentences.length === 0) {
            this.getUIContext().getPromptAction().showToast({
                message: { "id": 16777753, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: 1500
            });
            return;
        }
        const task = new ReadAloudTask(taskId, url, title, sentences, 0);
        const submitted = this.readAloudController.submit(task);
        if (submitted === null) {
            return;
        }
        this.readAloudTaskId = submitted;
        this.readAloudController.commandPlay(submitted);
        this.readAloudFloatVisible = true;
        this.readAloudPlaying = true;
        const ctx = this.getUIContext().getHostContext();
        if (ctx !== undefined) {
            this.showSnackbar(ctx.resourceManager.getStringSync({ "id": 16777761, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }.id), ctx.resourceManager.getStringSync({ "id": 16777762, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }.id), () => {
                this.showReadAloudPanel = true;
            });
        }
    }
    // 原版 k6.xb：任务变化 → 悬浮控件 setPlaying(t.h())
    private onReadAloudTaskChanged(task: ReadAloudTask): void {
        this.readAloudFloatVisible = true;
        this.readAloudPlaying = task.playing();
    }
    // 原版 k6.E3：悬浮控件回调 1=播放 2=暂停 3=停止 4=面板
    private onReadAloudAction(action: number): void {
        if (action === 1) {
            if (this.readAloudTaskId !== null) {
                this.readAloudController.commandPlay(this.readAloudTaskId);
            }
        }
        else if (action === 2) {
            if (this.readAloudTaskId !== null) {
                this.readAloudController.commandPause(this.readAloudTaskId);
            }
        }
        else if (action === 3) {
            this.readAloudController.commandStop();
            this.readAloudTaskId = null;
            this.readAloudFloatVisible = false;
        }
        else if (action === 4) {
            this.showReadAloudPanel = true;
        }
    }
    // 原版 r4.a.u(str)（r4/d.java:561-591）在宿主层的分派：
    // 按 tabId 找到发起拦截的标签 → TabWeb.allowRedirectOnce 放行并 loadUrl 目标。
    // 标签已关闭或不在当前集合时静默忽略（原版 aVarD.getId() != i10 同样直接 return）。
    private applyRedirectAllowOnce(tabId: number, targetUrl: string): void {
        const tabs = this.tabStore.tabs;
        for (let i = 0; i < tabs.length; i++) {
            const tab = tabs[i];
            if (tab.id !== tabId) {
                continue;
            }
            RedirectControl.getInstance().allow(targetUrl);
            try {
                tab.controller.loadUrl(targetUrl);
            }
            catch (error) {
                console.error('allow redirect load failed');
            }
            return;
        }
    }
    // 原版 g6.n.r：Snackbar（消息 + 动作按钮，2750ms 自动消失）
    private showSnackbar(text: string, actionText: string, onAction: (() => void) | null): void {
        this.snackbarText = text;
        this.snackbarActionText = actionText;
        this.snackbarCallback = onAction;
        if (this.snackbarTimer >= 0) {
            clearTimeout(this.snackbarTimer);
        }
        this.snackbarTimer = setTimeout(() => {
            this.snackbarText = '';
            this.snackbarActionText = '';
            this.snackbarCallback = null;
            this.snackbarTimer = -1;
        }, 2750);
    }
    // 原版 k6.ba()：AI 入口 —— aibackend 空 → push AI 设置页；
    // 否则当前标签为可脚本化网页时抽正文构造附件（带 urlThreadId 绑定）再开面板，否则无附件开面板
    private openAi(): void {
        if (this.settings.aiBackend === '') {
            this.openPage('aiSettings');
            return;
        }
        const tab = this.tabStore.current();
        this.aiBackHandler = null;
        this.aiAttachment = null;
        this.aiInitThreadId = '';
        this.computeAiPanelSize();
        const scriptable = !tab.isHomePage() &&
            (tab.url.startsWith('http://') || tab.url.startsWith('https://'));
        if (!scriptable) {
            this.showAi = true;
            return;
        }
        const url = tab.url;
        const title = tab.title;
        const threadId = CopilotStore.getInstance().threadIdOfUrl(url);
        if (threadId !== null) {
            this.aiInitThreadId = threadId;
        }
        Reader.extractText(tab).then((text: string) => {
            const att = new AiAttachment();
            att.url = url;
            att.title = title;
            att.content = text;
            this.aiAttachment = att;
            this.showAi = true;
        }).catch(() => {
            this.showAi = true;
        });
    }
    // 原版 b9/g 呈现规格：竖屏宽 MATCH 高 max(w,h)/9*5 底部；横屏宽 min(440dp, max/2) 高 MATCH 居中
    private computeAiPanelSize(): void {
        try {
            const d = display.getDefaultDisplaySync();
            const px2vpFn = this.getUIContext().px2vp;
            const maxVp = Math.max(px2vpFn(d.width), px2vpFn(d.height));
            this.aiPanelHeightVp = maxVp / 9 * 5;
            this.aiPanelWidthVp = Math.min(440, maxVp / 2);
        }
        catch (error) {
            this.aiPanelHeightVp = 400;
            this.aiPanelWidthVp = 440;
        }
    }
    private shareCurrentPage(): void {
        const tab = this.tabStore.current();
        const title = tab.title.trim() !== '' ? tab.title : tab.url;
        const shareData: systemShare.SharedData = new systemShare.SharedData({
            utd: utd.UniformDataType.HYPERLINK,
            content: tab.url,
            title: title,
            description: tab.url
        });
        const controller: systemShare.ShareController = new systemShare.ShareController(shareData);
        const context = this.getUIContext().getHostContext() as common.UIAbilityContext;
        controller.show(context, {
            selectionMode: systemShare.SelectionMode.SINGLE,
            previewMode: systemShare.SharePreviewMode.DETAIL
        }).catch((error: BusinessError) => {
            console.error(`share failed: ${error.code} ${error.message}`);
        });
    }
    // ===== 保存网页（原版 na.P1 → k6.m0/e5 → na.O1/X）=====
    // 原版 na.P1：内部页提示 dc，否则弹 m0（预填标题，空则 UUID 大写）
    private showSavePageDialog(): void {
        const tab = this.tabStore.current();
        if (tab.isHomePage() || tab.url === '') {
            this.getUIContext().getPromptAction().showToast({
                message: { "id": 16777465, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: 1500
            });
            return;
        }
        const title = tab.title.trim();
        this.savePageName = title !== '' ? title : util.generateRandomUUID(true).toUpperCase();
        this.loadSaveAsPdfPref();
        this.showSavePage = true;
    }
    // 原版 k6.m0：复选框初始态 = w9.a.p()
    private loadSaveAsPdfPref(): void {
        const context = this.getUIContext().getHostContext() as common.UIAbilityContext;
        preferences.getPreferences(context, 'uia_settings').then((store: preferences.Preferences) => {
            this.saveAsPdf = store.getSync('save_as_pdf', false) as boolean;
        }).catch((error: BusinessError) => {
            console.error(`load save_as_pdf failed: ${error.message}`);
        });
    }
    // 原版 k6.e5：勾选态变化时持久化 w9.a.I
    private persistSaveAsPdf(value: boolean): void {
        const context = this.getUIContext().getHostContext() as common.UIAbilityContext;
        preferences.getPreferences(context, 'uia_settings').then((store: preferences.Preferences) => {
            store.put('save_as_pdf', value).then(() => {
                store.flush();
            }).catch((error: BusinessError) => {
                console.error(`persist save_as_pdf failed: ${error.message}`);
            });
        }).catch((error: BusinessError) => {
            console.error(`persist save_as_pdf failed: ${error.message}`);
        });
    }
    private applySavePage(): void {
        this.showSavePage = false;
        this.persistSaveAsPdf(this.saveAsPdf);
        const tab = this.tabStore.current();
        let name = sanitizeFileName(this.savePageName);
        if (name === '') {
            name = sanitizeFileName(tab.title) !== '' ? sanitizeFileName(tab.title) : hostOf(tab.url);
        }
        if (this.saveAsPdf) {
            this.savePageAsPdf(name);
        }
        else {
            this.savePageAsMht(name);
        }
    }
    private ensureOfflineDir(): string {
        const context = this.getUIContext().getHostContext() as common.UIAbilityContext;
        const dir = `${context.filesDir}/offline`;
        if (!fileIo.accessSync(dir)) {
            fileIo.mkdirSync(dir, true);
        }
        return dir;
    }
    // 原版 z8.c1.L：name (n) 递增唯一化
    private uniqueOfflineName(dir: string, name: string, ext: string): string {
        let candidate = `${name}${ext}`;
        let n = 0;
        while (fileIo.accessSync(`${dir}/${candidate}`)) {
            n++;
            candidate = `${name} (${n})${ext}`;
        }
        return candidate;
    }
    // 原版 na.X 非 PDF 分支：saveWebArchive 存 .mht 单文件网页存档；
    // ArkWeb 对应 WebviewController.storeWebArchive（autoName=false，baseName 为完整路径）
    private savePageAsMht(name: string): void {
        const tab = this.tabStore.current();
        const dir = this.ensureOfflineDir();
        const baseName = `${dir}/${this.uniqueOfflineName(dir, name, '.mht')}`;
        tab.controller.storeWebArchive(baseName, false).then((archivePath: string) => {
            if (archivePath !== '' && fileIo.accessSync(archivePath)) {
                this.showSavedSnackbar();
            }
            else {
                this.savePageAsHtmlFallback(name);
            }
        }).catch((error: BusinessError) => {
            console.error(`store web archive failed: ${error.code}`);
            this.savePageAsHtmlFallback(name);
        });
    }
    // storeWebArchive 失败时降级：单文件 HTML（同步 JS 内联 canvas，跨域污染 catch 跳过；外部资源仍引用原 URL）
    private savePageAsHtmlFallback(name: string): void {
        const tab = this.tabStore.current();
        const dir = this.ensureOfflineDir();
        const path = `${dir}/${this.uniqueOfflineName(dir, name, '.html')}`;
        try {
            tab.controller.runJavaScript(SAVE_PAGE_SERIALIZE_JS, (error: BusinessError, result: string) => {
                if (error) {
                    console.error(`serialize page failed: ${error.code}`);
                    return;
                }
                try {
                    const file = fileIo.openSync(path, fileIo.OpenMode.READ_WRITE | fileIo.OpenMode.CREATE | fileIo.OpenMode.TRUNC);
                    fileIo.writeSync(file.fd, result);
                    fileIo.closeSync(file);
                    this.showSavedSnackbar();
                }
                catch (ioError) {
                    console.error('write offline html failed');
                }
            });
        }
        catch (error) {
            console.error('runJavaScript save page failed');
        }
    }
    // 原版 na.X PDF 分支：z8.v1.a 静默写 offline 目录（ISO_A4/无页边距）
    private savePageAsPdf(name: string): void {
        const tab = this.tabStore.current();
        const dir = this.ensureOfflineDir();
        const path = `${dir}/${this.uniqueOfflineName(dir, name, '.pdf')}`;
        const pdfConfig: webview.PdfConfiguration = {
            width: 8.27,
            height: 11.69,
            marginTop: 0,
            marginBottom: 0,
            marginRight: 0,
            marginLeft: 0,
            shouldPrintBackground: true
        };
        tab.controller.createPdf(pdfConfig).then((result: webview.PdfData) => {
            try {
                const file = fileIo.openSync(path, fileIo.OpenMode.READ_WRITE | fileIo.OpenMode.CREATE | fileIo.OpenMode.TRUNC);
                fileIo.write(file.fd, result.pdfArrayBuffer().buffer).then(() => {
                    this.showSavedSnackbar();
                }).catch((error: BusinessError) => {
                    console.error(`write pdf failed: ${error.message}`);
                }).finally(() => {
                    fileIo.closeSync(file);
                });
            }
            catch (error) {
                console.error('save pdf failed');
            }
        }).catch((error: BusinessError) => {
            console.error(`create pdf failed: ${error.message}`);
        });
    }
    // 原版 k6.u5：Snackbar「网页已保存至：书签 > 离线页面」+ 查看 → ka()
    private showSavedSnackbar(): void {
        const ctx = this.getUIContext().getHostContext();
        if (ctx === undefined) {
            return;
        }
        this.showSnackbar(ctx.resourceManager.getStringSync({ "id": 16777722, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }.id), ctx.resourceManager.getStringSync({ "id": 16777862, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }.id), () => {
            this.openPage('offlinePage');
        });
    }
    rerender() {
        this.updateDirtyElements();
    }
    static getEntryName(): string {
        return "Index";
    }
}
// 下载确认弹层数据（原版 k6.mb → mark/via/download/m.java）
class PendingDownloadUi {
    kind: string = 'web';
    guid: string = '';
    url: string = '';
    fileName: string = '';
    size: number = 0;
    referer: string = '';
    ua: string = '';
    constructor(kind: string, guid: string, url: string, fileName: string, size: number, referer: string = '', ua: string = '') {
        this.kind = kind;
        this.guid = guid;
        this.url = url;
        this.fileName = fileName;
        this.size = size;
        this.referer = referer;
        this.ua = ua;
    }
}
class DownloadConfirmOverlay extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.initParam("info", (params && "info" in params) ? params.info : new PendingDownloadUi('web', '', '', '', 0));
        this.onDone = "onDone" in params ? params.onDone : () => { };
        this.fileName = '';
        this.coordinator = DownloadCoordinator.getInstance();
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.resetParam("info", (params && "info" in params) ? params.info : new PendingDownloadUi('web', '', '', '', 0));
        this.onDone = "onDone" in params ? params.onDone : () => { };
        this.fileName = '';
    }
    @Param
    readonly info: PendingDownloadUi;
    @Event
    onDone: () => void;
    @Local
    fileName: string;
    private coordinator: DownloadCoordinator;
    aboutToAppear(): void {
        this.fileName = this.info.fileName;
    }
    // 原版 k6.mb：文件大于 64198568 字节时显示复制链接按钮
    private static readonly COPY_LINK_THRESHOLD: number = 64198568;
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.height('100%');
            Column.justifyContent(FlexAlign.Center);
            Column.alignItems(HorizontalAlign.Center);
            Column.backgroundColor('rgba(0,0,0,0.4)');
            Column.onClick(() => {
                this.cancel();
            });
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create({ space: 12 });
            Column.width(computeDialogWidthVp());
            Column.padding({ top: 12, bottom: 12 });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777379, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.width('100%');
            Text.padding({ left: 16, right: 16, top: 8, bottom: 8 });
            Text.margin({ bottom: 6 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.padding({ left: 16, right: 16 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            TextInput.create({ text: this.fileName });
            TextInput.height(40);
            TextInput.fontSize(14);
            TextInput.backgroundColor({ "id": 16777931, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.caretColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.width('100%');
            TextInput.onChange((value: string) => {
                this.fileName = value;
            });
        }, TextInput);
        Row.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.info.size > 0) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create({ "id": 16777412, "type": 10003, params: [this.sizeText(this.info.size)], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.fontSize(14);
                        Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.width('100%');
                        Text.padding({ left: 16, right: 16 });
                    }, Text);
                    Text.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.info.size > DownloadConfirmOverlay.COPY_LINK_THRESHOLD) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create({ "id": 16777346, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.fontSize(14);
                        Text.fontColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.width('100%');
                        Text.padding({ left: 16, right: 16 });
                        Text.onClick(() => {
                            this.copyUrl();
                        });
                    }, Text);
                    Text.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.margin({ left: 16, right: 16, top: 12 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Blank.create();
            Blank.layoutWeight(1);
        }, Blank);
        Blank.pop();
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new UiaDialogButton(this, {
                        label: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                        onAction: (): void => {
                            this.cancel();
                        }
                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/pages/Index.ets", line: 4002, col: 11 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: (): void => {
                                this.cancel();
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        label: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                    });
                }
            }, { name: "UiaDialogButton" });
        }
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new UiaDialogButton(this, {
                        label: { "id": 16777378, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                        onAction: (): void => {
                            this.confirm();
                        }
                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/pages/Index.ets", line: 4008, col: 11 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777378, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: (): void => {
                                this.confirm();
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        label: { "id": 16777378, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                    });
                }
            }, { name: "UiaDialogButton" });
        }
        Row.pop();
        Column.pop();
        Column.pop();
    }
    private sizeText(size: number): string {
        if (size < 1024) {
            return `${size} B`;
        }
        if (size < 1024 * 1024) {
            return `${(size / 1024).toFixed(1)} KB`;
        }
        return `${(size / 1024 / 1024).toFixed(1)} MB`;
    }
    private copyUrl(): void {
        const data = pasteboard.createData(pasteboard.MIMETYPE_TEXT_PLAIN, this.info.url);
        pasteboard.getSystemPasteboard().setData(data).then(() => {
            this.getUIContext().getPromptAction().showToast({ message: { "id": 16777343, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: 1500 });
        }).catch(() => {
            console.error('copy download url failed');
        });
    }
    private cancel(): void {
        if (this.info.kind === 'web') {
            this.coordinator.cancelPendingDownload(this.info.guid);
        }
        else if (this.info.kind === 'blob') {
            // v7.5.0 对齐：blob 确认前未启动传输，取消即清理确认层
        }
        else {
            this.coordinator.cancelPendingUrlDownload();
        }
        this.onDone();
    }
    private confirm(): void {
        if (this.info.kind === 'web') {
            this.coordinator.confirmWebDownload(this.info.guid, this.fileName, this.info.referer, this.info.ua);
        }
        else if (this.info.kind === 'blob') {
            // v7.5.0 对齐（原版 DownloadController.L blob 分支）：来源页注入分片读取
            const tab = TabStore.getInstance().current();
            BlobDownloader.getInstance().startTransfer(tab.id, tab.url, tab.controller, this.info.url, this.fileName);
        }
        else {
            this.coordinator.confirmUrlDownload(this.fileName);
        }
        this.getUIContext().getPromptAction().showToast({ message: { "id": 16777386, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: 1500 });
        this.onDone();
    }
    public updateStateVars(params) {
        if (params === undefined) {
            return;
        }
        if ("info" in params) {
            this.updateParam("info", params.info);
        }
    }
    rerender() {
        this.updateDirtyElements();
    }
}
class SavePageDialog extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.initParam("initialName", (params && "initialName" in params) ? params.initialName : '');
        this.initParam("asPdf", (params && "asPdf" in params) ? params.asPdf : false);
        this.onCancel = "onCancel" in params ? params.onCancel : () => { };
        this.onConfirm = "onConfirm" in params ? params.onConfirm : () => { };
        this.name = '';
        this.pdf = false;
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.resetParam("initialName", (params && "initialName" in params) ? params.initialName : '');
        this.resetParam("asPdf", (params && "asPdf" in params) ? params.asPdf : false);
        this.onCancel = "onCancel" in params ? params.onCancel : () => { };
        this.onConfirm = "onConfirm" in params ? params.onConfirm : () => { };
        this.name = '';
        this.pdf = false;
    }
    @Param
    readonly initialName: string;
    @Param
    readonly asPdf: boolean;
    @Event
    onCancel: () => void;
    @Event
    onConfirm: (name: string, asPdf: boolean) => void;
    @Local
    name: string;
    @Local
    pdf: boolean;
    aboutToAppear(): void {
        this.name = this.initialName;
        this.pdf = this.asPdf;
    }
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.height('100%');
            Column.justifyContent(FlexAlign.Center);
            Column.alignItems(HorizontalAlign.Center);
            Column.backgroundColor('rgba(0,0,0,0.4)');
            Column.onClick(() => {
                this.onCancel();
            });
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create({ space: 12 });
            Column.width(computeDialogWidthVp());
            Column.padding({ top: 12, bottom: 12 });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777796, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.width('100%');
            Text.padding({ left: 16, right: 16, top: 8, bottom: 8 });
            Text.margin({ bottom: 6 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.padding({ left: 16, right: 16 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            TextInput.create({ text: this.name, placeholder: { "id": 16777795, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            TextInput.height(40);
            TextInput.fontSize(14);
            TextInput.backgroundColor({ "id": 16777931, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.caretColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.width('100%');
            TextInput.onChange((value: string) => {
                this.name = value;
            });
        }, TextInput);
        Row.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create({ space: 24 });
            Row.width('100%');
            Row.padding({ left: 16, right: 16 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Checkbox.create();
            Checkbox.select(this.pdf);
            Checkbox.selectedColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Checkbox.onChange((value: boolean) => {
                this.pdf = value;
            });
        }, Checkbox);
        Checkbox.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777794, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        }, Text);
        Text.pop();
        Row.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.margin({ left: 16, right: 16, top: 12 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Blank.create();
            Blank.layoutWeight(1);
        }, Blank);
        Blank.pop();
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new UiaDialogButton(this, {
                        label: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                        onAction: (): void => {
                            this.onCancel();
                        }
                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/pages/Index.ets", line: 4133, col: 11 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: (): void => {
                                this.onCancel();
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        label: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                    });
                }
            }, { name: "UiaDialogButton" });
        }
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new UiaDialogButton(this, {
                        label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                        onAction: (): void => {
                            this.onConfirm(this.name, this.pdf);
                        }
                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/pages/Index.ets", line: 4139, col: 11 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: (): void => {
                                this.onConfirm(this.name, this.pdf);
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                    });
                }
            }, { name: "UiaDialogButton" });
        }
        Row.pop();
        Column.pop();
        Column.pop();
    }
    public updateStateVars(params) {
        if (params === undefined) {
            return;
        }
        if ("initialName" in params) {
            this.updateParam("initialName", params.initialName);
        }
        if ("asPdf" in params) {
            this.updateParam("asPdf", params.asPdf);
        }
    }
    rerender() {
        this.updateDirtyElements();
    }
}
// 原版 GestureTouchEvent.b 宿主（k6 内部类 a 的等价层）。
// 对象字面量实现接口在 ArkTS 中受限，拆为独立类持有 Index 引用。
class IndexAutoHideHost implements AutoHideHost {
    private owner: Index;
    constructor(owner: Index) {
        this.owner = owner;
    }
    isHidden(): boolean {
        return this.owner.autoHideIsHidden();
    }
    onDragStart(): void {
        this.owner.autoHideOnDragStart();
    }
    onProgress(f: number): void {
        this.owner.autoHideOnProgress(f);
    }
    onSettle(show: boolean): void {
        this.owner.autoHideOnSettle(show);
    }
    onCommitImmediate(show: boolean): void {
        this.owner.autoHideOnCommitImmediate(show);
    }
    canGesture(): boolean {
        return this.owner.autoHideCanGesture();
    }
    barExtentPx(): number {
        return this.owner.autoHideExtentPx();
    }
    progress(): number {
        return this.owner.autoHideProgress();
    }
    swipeModeOnly(): boolean {
        return this.owner.autoHideSwipeModeOnly();
    }
}
registerNamedRoute(() => new Index(undefined, {}), "", { bundleName: "cn.edu.whut.uia", moduleName: "entry", pagePath: "pages/Index", pageFullPath: "entry/src/main/ets/pages/Index", integratedHsp: "false", moduleType: "followWithHap" });
