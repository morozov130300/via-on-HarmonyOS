if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import pasteboard from "@ohos:pasteboard";
import emitter from "@ohos:events.emitter";
import { showViaConfirm } from "@normalized:N&&&entry/src/main/ets/components/ViaConfirmDialog&";
import type common from "@ohos:app.ability.common";
import abilityAccessCtrl from "@ohos:abilityAccessCtrl";
import type { Permissions } from "@ohos:abilityAccessCtrl";
import type { PermissionRequestResult } from "@ohos:abilityAccessCtrl";
import webview from "@ohos:web.webview";
import { WebNetErrorList } from "@ohos:web.netErrorList";
import http from "@ohos:net.http";
import systemShare from "@hms:collaboration.systemShare";
import utd from "@ohos:data.uniformTypeDescriptor";
import fileIo from "@ohos:file.fs";
import { decodeImageFile } from "@normalized:N&&&entry/src/main/ets/common/QrImageDecoder&";
import { NetworkLogEntry, globMatches, parseJsonArray, SITE_MODE_ON, SITE_MODE_OFF, SITE_PERM_ASK } from "@normalized:N&&&entry/src/main/ets/common/Types&";
import type { TabItem, SiteSetting } from "@normalized:N&&&entry/src/main/ets/common/Types&";
import { computeDialogWidthVp } from "@normalized:N&&&entry/src/main/ets/components/ViaDialogCard&";
import { dialogTransition } from "@normalized:N&&&entry/src/main/ets/common/Transitions&";
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { AdBlocker, buildBlockedPageHtml, TYPE_ALL_MASK, TYPE_DOCUMENT } from "@normalized:N&&&entry/src/main/ets/common/AdBlock&";
import { BrowserDb } from "@normalized:N&&&entry/src/main/ets/common/Database&";
import { TabStore } from "@normalized:N&&&entry/src/main/ets/common/TabStore&";
import { hostOf, hostOfUrl, buildSearchUrl, isUrlLike, normalizeUrl, siteKeyOf } from "@normalized:N&&&entry/src/main/ets/common/SearchEngines&";
import { RedirectControl } from "@normalized:N&&&entry/src/main/ets/common/RedirectControl&";
import { Reader, READER_THEME_COLORS } from "@normalized:N&&&entry/src/main/ets/common/Reader&";
import { DownloadCoordinator } from "@normalized:N&&&entry/src/main/ets/common/Downloads&";
import { BlobDownloader } from "@normalized:N&&&entry/src/main/ets/common/BlobDownloader&";
import { copyImageToPasteboard, saveImageToGallery, ensureImageVideoPermission } from "@normalized:N&&&entry/src/main/ets/common/ImageActions&";
import { GmBridge, gmSecret, gmFakeTampermonkeyJs, gmSandboxJs, GmRequireStore } from "@normalized:N&&&entry/src/main/ets/common/GmRuntime&";
import { FontStore } from "@normalized:N&&&entry/src/main/ets/common/FontStore&";
import { NetMonitor } from "@normalized:N&&&entry/src/main/ets/common/NetState&";
import { RemoteConfig } from "@normalized:N&&&entry/src/main/ets/common/RemoteConfig&";
import { ThemeColorCache } from "@normalized:N&&&entry/src/main/ets/common/ThemeColorCache&";
import { VideoOverlayState } from "@normalized:N&&&entry/src/main/ets/components/VideoPlayerOverlay&";
import { TranslateState } from "@normalized:N&&&entry/src/main/ets/components/TranslatePanel&";
import { openTranslateMenu } from "@normalized:N&&&entry/src/main/ets/components/TranslateMenu&";
import { FreeSelectState } from "@normalized:N&&&entry/src/main/ets/components/FreeSelectPanel&";
import { MARK_AD_INJECT_JS } from "@normalized:N&&&entry/src/main/ets/components/MenuSheet&";
import { AppIcon } from "@normalized:N&&&entry/src/main/ets/components/AppIcon&";
import { SwipeNavGesture } from "@normalized:N&&&entry/src/main/ets/common/SwipeNavGesture&";
import { SwipeNavIndicator } from "@normalized:N&&&entry/src/main/ets/components/SwipeNavIndicator&";
import { PdfViewerView } from "@normalized:N&&&entry/src/main/ets/view/PdfViewerPage&";
import { ACCELERATE_DECELERATE_CURVE } from "@normalized:N&&&entry/src/main/ets/common/Transitions&";
import { SslWhitelistStore, SSL_BIT_UNTRUSTED, SSL_BIT_DATE_INVALID, SSL_BIT_ID_MISMATCH, SSL_BIT_INVALID } from "@normalized:N&&&entry/src/main/ets/common/SslWhitelist&";
import { isStrictHttp, UIA_CMD_EVENT_ID, UIA_REDIRECT_EVENT_ID, parseUiaDeepLink, parseAppLaunch } from "@normalized:N&&&entry/src/main/ets/common/DeepLink&";
import { dispatchAppLaunch } from "@normalized:N&&&entry/src/main/ets/components/AppLaunch&";
// 原版 i6/i0.r()：媒体类资源扩展名白名单（75 项，由 dex 哈希常量反推验证）
const MEDIA_EXTENSIONS: string[] = ['aa', 'aac', 'aax', 'act', 'aiff', 'amr', 'amv', 'ape', 'asf', 'au',
    'avi', 'awb', 'dat', 'dct', 'drc', 'dss', 'dvf', 'f4a', 'f4b', 'f4p', 'f4v', 'flac', 'flv', 'gsm',
    'iklax', 'ivs', 'm2ts', 'm2v', 'm3u8', 'm4a', 'm4b', 'm4p', 'm4v', 'mkv', 'mmf', 'mng', 'mogg', 'mov',
    'mp2', 'mp3', 'mp4', 'mpc', 'mpe', 'mpeg', 'mpg', 'mpv', 'msv', 'mts', 'mxf', 'nsf', 'nsv', 'oga',
    'ogg', 'ogv', 'opus', 'qt', 'ra', 'raw', 'rm', 'rmvb', 'roq', 'sln', 'svi', 'tta', 'vob', 'vox',
    'wav', 'webm', 'wma', 'wmv', 'wv', 'yuv', '3g2', '3gp', '8svx'];
// 1x1 GIF 占位（原版 u4/a.f12819d base64 1:1 解码）
const GIF_PLACEHOLDER: Uint8Array = new Uint8Array([
    0x47, 0x49, 0x46, 0x38, 0x39, 0x61, 0x01, 0x00, 0x01, 0x00, 0x80, 0xFF,
    0x00, 0xC0, 0xC0, 0xC0, 0x00, 0x00, 0x00, 0x21, 0xF9, 0x04, 0x01, 0x00,
    0x00, 0x00, 0x00, 0x2C, 0x00, 0x00, 0x00, 0x00, 0x01, 0x00, 0x01, 0x00,
    0x00, 0x02, 0x02, 0x44, 0x01, 0x00, 0x3B
]);
// 原版 i6/r.java 用户脚本桥 1:1：runAt 1=文档开始/2=DOMContentLoaded/4=load，
// 经 window.uia.postMessage({action:101,runAt,from}) 回传主线程分发（豁免项5）；
// v7.5.0 对齐：附加 top=window.top===window 供 @noframes 脚本过滤 iframe
const USER_SCRIPT_BRIDGE_JS: string = '(function(){' +
    'var e=function(r){try{window.uia.postMessage(JSON.stringify({action:101,runAt:r,from:location.href,top:window.top===window}))}catch(x){}};' +
    'new MutationObserver(function(){e(1);this.disconnect()}).observe(document.documentElement,{childList:true,subtree:true});' +
    'if(document.readyState==="loading"){document.addEventListener("DOMContentLoaded",function(){e(2)})}else{e(2)}' +
    'if(document.readyState==="complete"){e(4)}else{window.addEventListener("load",function(){e(4)})}' +
    '})()';
// 原版 c8/ta.a 1:1：@font-face ViaCustomFont + body 字体族 CSS（排除图标），__PATH__ 运行时替换
const CUSTOM_FONT_JS: string = '(function(){var i=\'via_custom_font\';var f=\'@font-face{font-family:ViaCustomFont;font-display:swap;src:url("__PATH__")}body,body :not(.bi):not(.bx):not(.bxr):not(.docon):not(.fa):not(.fab):not(.fad):not(.fal):not(.far):not(.fas):not(.glyphicon):not(.icon):not(.la):not(.las):not(.material-icons):not(.material-icons-outlined):not(.material-icons-round):not(.material-icons-sharp):not(.material-icons-two-tone):not(.material-symbols-outlined):not(.material-symbols-rounded):not(.material-symbols-sharp):not(.md):not(.typcn):not(.uni-btn-icon):not(.uni-icons):not(ion-icon):not(mat-icon):not(maticon):not(mdui-icon):not(i[data-feather]):not(span[data-feather]):not(i[class^="ri-"]):not(span[class^="ri-"]):not([class*="fa-"]):not([class*="mce-i-"]):not([class*=FONT]):not([class*=Font]):not([class*=ICON]):not([class*=Icon]):not([class*=arrow]):not([class*=font]):not([class*=icon]):not([class*=player]){font-family:ViaCustomFont,system-ui,-apple-system,"Segoe UI",Roboto,"Helvetica Neue",Arial,"Noto Sans","Liberation Sans",sans-serif,"Apple Color Emoji","Segoe UI Emoji","Segoe UI Symbol","Noto Color Emoji"!important}\';var s=document.getElementById(i);if(s){s.innerHTML=f}else{s=document.createElement(\'style\');s.id=i;s.type=\'text/css\';s.innerHTML=f;document.head.appendChild(s)}})();';
interface ScriptRunMsg {
    action: number;
    runAt: number;
    from: string;
    // v7.5.0：window.top===window，@noframes 脚本过滤 iframe 用（旧桥消息缺省视为顶层）
    top?: boolean;
    // v7.5.0：自由复制（action 121）选中文本
    text?: string;
}
// ArkWeb ProtectedResourceType 实际取值（SDK component/web.d.ts:1794 declare enum ProtectedResourceType）。
// onPermissionRequest 的 getAccessibleResource() 返回的是这些鸿蒙串，不是原版 Android 的
// android.webkit.resource.*；直接比 Android 串会导致三个分支全部落空 → 空桶 → 静默 deny。
const PROTECTED_RES_VIDEO: string = 'TYPE_VIDEO_CAPTURE';
const PROTECTED_RES_AUDIO: string = 'TYPE_AUDIO_CAPTURE';
// 划词菜单自定义项 id（过滤系统 TRANSLATE 项后追加）：
// 搜索=划词搜索（k6.C → Ua(str,false,true)）、查找=页内查找（k6.C → ob）、翻译=划词翻译面板
const EDIT_MENU_ID_UIA_SEARCH: string = 'uia_search';
const EDIT_MENU_ID_UIA_FIND: string = 'uia_find';
const EDIT_MENU_ID_UIA_TRANSLATE: string = 'uia_translate';
// 原版 k6.Qa（k6.java:5651）以图搜图引擎表：12 引擎名称与 URL 模板 1:1（k6.k6 分发）
class ImageSearchEngine {
    name: string;
    template: string;
    constructor(name: string, template: string) {
        this.name = name;
        this.template = template;
    }
}
const IMAGE_SEARCH_ENGINES: ImageSearchEngine[] = [
    new ImageSearchEngine('谷歌', 'https://www.google.com/searchbyimage?safe=off&sbisrc=tg&image_url='),
    new ImageSearchEngine('谷歌 Lens', 'https://lens.google.com/uploadbyurl?url='),
    new ImageSearchEngine('必应', 'https://www.bing.com/images/search?view=detailv2&iss=sbi&form=SBIVSP&sbisrc=UrlPaste&q=imgurl:'),
    new ImageSearchEngine('TinEye', 'https://tineye.com/search/?url='),
    new ImageSearchEngine('Yandex', 'https://yandex.com/images/touch/search?family=yes&rpt=imageview&url='),
    new ImageSearchEngine('百度', 'https://graph.baidu.com/details?isfromtusoupc=1&tn=pc&carousel=0&promotion_name=pc_image_shituindex&extUiData%5bisLogoShow%5d=1&image='),
    new ImageSearchEngine('360 搜索', 'https://st.so.com/r?img_url='),
    new ImageSearchEngine('SauceNAO', 'https://saucenao.com/search.php?db=999&url='),
    new ImageSearchEngine('IQDB', 'https://iqdb.org/?url='),
    new ImageSearchEngine('3D IQDB', 'https://3d.iqdb.org/?url='),
    new ImageSearchEngine('WhatAnime', 'https://trace.moe/?url='),
    new ImageSearchEngine('Ascii2D', 'https://ascii2d.net/search/url/')
];
// 原版 c8/db.a「看图模式」脚本 1:1：收集页面 >99px 图片以 Viewer.js 画廊打开
// （window.open 经 onWindowNew 落为新标签）；无图片时 alert od「无图片」
const PICTURE_MODE_JS: string = '(function(){var b=document.getElementsByTagName("img"),f=b.length,d=0,e=new Set,a=[];' +
    'a.push(\'<html><head><meta charset="utf-8"><meta name="viewport" content="width=device-width,initial-scale=1,user-scalable=1,minimal-ui"><title>Images</title>\');' +
    'a.push(\'<link href="https://fastly.jsdelivr.net/npm/viewerjs@1.11.7/dist/viewer.min.css" rel="stylesheet">\');' +
    'a.push(\'<script src="https://fastly.jsdelivr.net/npm/viewerjs@1.11.7/dist/viewer.min.js">\\x3c/script>\');' +
    'a.push(\'<style type="text/css">*{padding:0;margin:0}body{background-color:#fff}p{color:#000}@media (prefers-color-scheme:dark){body{background-color:#000}p{color:#fff}}#images img{display:block;margin:auto;text-align:center;max-width:100%}.viewer-backdrop{background-color:rgba(0,0,0,.9)}.viewer-toolbar>ul>li{width:32px;height:32px;padding:4px;box-sizing:border-box}.viewer-download{content:"Download";background-color:transparent;background-image:url(\\\'data:image/svg+xml,%3Csvg xmlns="http://www.w3.org/2000/svg" viewBox="-494 -494 1500 1500"%3E%3Cpath fill="%23fff" d="M288 32c0-17.7-14.3-32-32-32s-32 14.3-32 32l0 242.7-73.4-73.4c-12.5-12.5-32.8-12.5-45.3 0s-12.5 32.8 0 45.3l128 128c12.5 12.5 32.8 12.5 45.3 0l128-128c12.5-12.5 12.5-32.8 0-45.3s-32.8-12.5-45.3 0L288 274.7 288 32zM64 352c-35.3 0-64 28.7-64 64l0 32c0 35.3 28.7 64 64 64l384 0c35.3 0 64-28.7 64-64l0-32c0-35.3-28.7-64-64-64l-101.5 0-45.3 45.3c-25 25-65.5 25-90.5 0L165.5 352 64 352zm368 56a24 24 0 1 1 0 48 24 24 0 1 1 0-48z"/%3E%3C/svg%3E\\\');background-repeat:no-repeat;background-size:32px;color:transparent;display:block;font-size:0;line-height:0}</style>\');' +
    'a.push("</head><body>");a.push(\'<div><ul id="images">\');' +
    'for(var c=0;c<f;c++)e.has(b[c].src)||(e.add(b[c].src),b[c].src&&99<b[c].height&&99<b[c].width&&(a.push(\'<li><img src="\'+b[c].src+\'"/></li>\'),d++));' +
    'a.push("</ul></div>");' +
    '0==d?alert("无图片"):(a.push(\'<script>var viewer = new Viewer(document.getElementById("images"), {toolbar: {zoomIn: true, zoomOut: true, oneToOne: true, reset: true, prev: true, next: true, rotateLeft: true\'),a.push("},});\\x3c/script>"),a.push("</body></html>"),b=window.open(""),' +
    'b.document.write(a.join("")),b.focus())})();';
// window.uia 桥对象（k6:1487 postMessage 通道；豁免项5：桥名统一 uia）
class ViaBridge {
    handler: (msg: string) => void = (): void => {
    };
    postMessage(msg: string): void {
        this.handler(msg);
    }
}
export class TabWeb extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.initParam("tab", (params && "tab" in params) ? params.tab : undefined);
        this.settings = AppSettings.getInstance();
        this.adBlocker = AdBlocker.getInstance();
        this.db = BrowserDb.getInstance();
        this.tabStore = TabStore.getInstance();
        this.privacyScripts = [];
        this.schemeHandler = new webview.WebSchemeHandler();
        this.viaBridge = new ViaBridge();
        this.gmBridge = new GmBridge();
        this.initParam("onPcKey", (params && "onPcKey" in params) ? params.onPcKey : (_event: KeyEvent): boolean => false);
        this.initParam("onPageSettle", (params && "onPageSettle" in params) ? params.onPageSettle : (): void => { });
        this.initParam("onPageThemeColor", (params && "onPageThemeColor" in params) ? params.onPageThemeColor : (): void => { });
        this.initParam("onAutoHideTouch", (params && "onAutoHideTouch" in params) ? params.onAutoHideTouch : (_action: number, _x: number, _y: number): void => { });
        this.pdfPreviewPath = '';
        this.pdfPreviewName = '';
        this.clearHistoryOnce = false;
        this.builtinDocAlive = true;
        this.builtinDocTimer = -1;
        this.initialUrlLoaded = false;
        this.swipeIndicatorVisible = false;
        this.swipeIndicatorShift = 0;
        this.swipeIndicatorAlpha = 1;
        this.swipeIndicatorForward = false;
        this.swipeNavWidth = 0;
        this.swipeNavHeight = 0;
        this.swipeNav = new SwipeNavGesture(4, px2vp(500));
        this.permDialogTitle = '';
        this.permDialogLines = [];
        this.permRemember = false;
        this.permPendingGrant = [];
        this.permPendingHost = '';
        this.permDialogId = -1;
        this.permAskCallback = null;
        this.geoDialogMessage = '';
        this.geoDialogHost = '';
        this.geoDialogId = -1;
        this.geoInvoke = null;
        this.geoPendingOrigin = '';
        this.geoPageOrigin = '';
        this.lastAppliedUa = '';
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.resetParam("tab", (params && "tab" in params) ? params.tab : undefined);
        this.privacyScripts = [];
        this.resetComputed("activeNightMode");
        this.resetParam("onPcKey", (params && "onPcKey" in params) ? params.onPcKey : (_event: KeyEvent): boolean => false);
        this.resetParam("onPageSettle", (params && "onPageSettle" in params) ? params.onPageSettle : (): void => { });
        this.resetParam("onPageThemeColor", (params && "onPageThemeColor" in params) ? params.onPageThemeColor : (): void => { });
        this.resetParam("onAutoHideTouch", (params && "onAutoHideTouch" in params) ? params.onAutoHideTouch : (_action: number, _x: number, _y: number): void => { });
        this.pdfPreviewPath = '';
        this.pdfPreviewName = '';
        this.swipeIndicatorVisible = false;
        this.swipeIndicatorShift = 0;
        this.swipeIndicatorAlpha = 1;
        this.swipeIndicatorForward = false;
        this.permDialogTitle = '';
        this.permDialogLines = [];
        this.permRemember = false;
        this.geoDialogMessage = '';
        this.geoDialogHost = '';
    }
    @Param
    readonly tab: TabItem;
    private settings: AppSettings;
    private adBlocker: AdBlocker;
    private db: BrowserDb;
    private tabStore: TabStore;
    @Local
    privacyScripts: Array<ScriptItem>;
    @Computed
    get activeNightMode(): boolean {
        const epoch: number = this.settings.colorEpoch;
        return epoch >= 0 && this.settings.isNightActive();
    }
    private schemeHandler: webview.WebSchemeHandler;
    private viaBridge: ViaBridge;
    // 原版 o5/a：window.via_gm GM_* 分派桥（每 tab 一实例，宿主回调 1:1 k6.s）
    private gmBridge: GmBridge;
    // 原版 Shell.dispatchKeyEvent → k6.n8：Web 获焦时按键先经宿主分发再进网页（onInterceptKeyEvent 等价层）
    @Param
    readonly onPcKey: (event: KeyEvent) => boolean;
    // 原版 k6.b0（r4.f 页面回调）→ d9() → pb()：仅模式2 且已隐藏时确保 FAB 显示
    @Param
    readonly onPageSettle: () => void;
    // 原版 e8/k0.j0（页面回调 → k6.j0 → k6.Nb）：网页 theme-color 落定 → 宿主刷新
    // 工具栏/系统栏配色（k6.Z7 统一算色分发）
    @Param
    readonly onPageThemeColor: () => void;
    // —— 原版 GestureTouchEvent 竖滑隐藏操作栏：WebView OnTouchListener（e8/i.java:124）
    // → k6.E → GestureTouchEvent.g() 全量转发。ArkWeb 原生层吃事件、父容器手势收不到，
    // 故在 Web 组件上并行挂 PanGesture（All 方向，与横滑前进/后退共存），把
    // down/move/up/cancel 喂给 Index 注入的状态机。
    @Param
    readonly onAutoHideTouch: (action: number, x: number, y: number) => void;
    // 原版 k6.java:8592-8596：file:// 且 .pdf → za.g 查看器（本端为内嵌全屏 PdfViewerView）
    @Local
    pdfPreviewPath: string;
    @Local
    pdfPreviewName: string;
    // 首个页面加载完成时清一次历史：抵消 ArkWeb 初始 about:blank 入栈导致的
    // 「新标签第一个页面就显示可后退」。原版 WebView 构造后空白不入历史栈。
    private clearHistoryOnce: boolean;
    // 组件自带 about:blank 文档（Web({ src: 'about:blank' })）的生命周期窗口。
    // 原版 WebView（e8/i.C）建好后是纯空白文档，且**不给宿主发页面回调**；
    // ArkWeb 则会为它完整回调 onPageBegin/onPageEnd。这段窗口内的回调必须忽略，
    // 否则会把已恢复的 tab.url 顶成 about:blank（主页覆盖层闪出、快照写成空 URL）。
    // 该文档落定（onPageEnd）后才是真正的首屏加载时机，见 loadInitialUrl。
    private builtinDocAlive: boolean;
    // 组件属性回调之外的兜底计时器：初始空白文档若不回调 onPageEnd，也要能推进首屏
    private builtinDocTimer: number;
    // 首屏 initialUrl 只加载一次（onPageEnd 与兜底计时器谁先到谁执行）
    private initialUrlLoaded: boolean;
    // 本组件持有指示层的可视载体与横滑状态机实例。
    @Local
    swipeIndicatorVisible: boolean;
    @Local
    swipeIndicatorShift: number;
    @Local
    swipeIndicatorAlpha: number;
    @Local
    swipeIndicatorForward: boolean;
    private swipeNavWidth: number;
    private swipeNavHeight: number;
    private swipeNav: SwipeNavGesture;
    // —— 原版权限询问弹窗（k6.Ca + e8/y0 1:1）——
    @Local
    permDialogTitle: string;
    @Local
    permDialogLines: string[];
    @Local
    permRemember: boolean;
    private permPendingGrant: Array<string>;
    private permPendingHost: string;
    private permDialogId: number;
    // 原版 z0.a 回调语义：granted 全集 + remember；询问结果回调
    private permAskCallback: ((granted: string[], remember: boolean) => void) | null;
    // —— 原版定位询问弹窗（e8/y0.h + w5.k 1:1）——
    @Local
    geoDialogMessage: string;
    @Local
    geoDialogHost: string;
    private geoDialogId: number;
    private geoInvoke: ((origin: string, allow: boolean, retain: boolean) => void) | null;
    private geoPendingOrigin: string;
    private geoPageOrigin: string;
    // —— 原版 q4.p.n + p8.d1：页面重定向控制 ——
    // 「允许一次」的一次性放行标记落在 RedirectControl 单例（Snackbar 在 Index 宿主层点击，
    // 跨组件共享），等价原版二次加载携带的 k.a()==0。
    aboutToAppear(): void {
        // 原版 k6.java:4104 new GestureTouchEvent(指示视图, f8())：状态机宿主绑定
        // （ArkTS 禁无类型对象字面量，用 lambda 字段逐项绑定，语义同原版 b 接口）
        this.swipeNav.onNavigate = (action: number): void => {
            // 原版 k6.a.h(i10)（391-402）：1=后退（隐身 I9 / 普通 U8）、2=前进 V8；
            // TabStore 的 goBack/goForward 已含该分流
            if (action === 1) {
                this.tabStore.goBack(this.tab);
            }
            else if (action === 2) {
                this.tabStore.goForward(this.tab);
            }
        };
        this.swipeNav.onSetIcon = (forward: boolean): void => {
            this.swipeIndicatorForward = forward;
        };
        this.swipeNav.indicatorWidth = (): number => 72;
        this.swipeNav.viewportWidth = (): number => this.swipeNavWidth;
        this.swipeNav.edgeGapVp = (): number => px2vp(10);
        this.swipeNav.setIndicatorAlpha = (alpha: number): void => {
            if (alpha === 0) {
                // 原版 e()：ALPHA 1→0 ObjectAnimator 300ms（默认加速减速插值器），
                // 结束后 translationX 复位由下次 down 的 j() 承担；本端在动画完成后
                // 复位可见性，防止 alpha=0 的节点残留
                this.getUIContext().animateTo({
                    duration: 300,
                    curve: ACCELERATE_DECELERATE_CURVE,
                    onFinish: (): void => {
                        this.swipeIndicatorVisible = false;
                        this.swipeIndicatorAlpha = 1;
                        this.swipeIndicatorShift = 0;
                    }
                }, () => {
                    this.swipeIndicatorAlpha = 0;
                });
            }
            else {
                this.swipeIndicatorAlpha = alpha;
            }
        };
        this.swipeNav.setIndicatorTranslationX = (x: number): void => {
            this.swipeIndicatorShift = x;
        };
        this.swipeNav.setIndicatorVisible = (visible: boolean): void => {
            this.swipeIndicatorVisible = visible;
        };
        this.swipeNav.animateIndicatorBack = (targetX: number, durationMs: number): void => {
            this.getUIContext().animateTo({ duration: durationMs, curve: ACCELERATE_DECELERATE_CURVE }, () => {
                this.swipeIndicatorShift = targetX;
            });
        };
        this.swipeNav.resetIndicator = (): void => {
            this.swipeIndicatorVisible = false;
            this.swipeIndicatorAlpha = 1;
            this.swipeIndicatorShift = 0;
        };
        this.viaBridge.handler = (msg: string): void => {
            this.onViaMessage(msg);
        };
        // k6.s 宿主回调接线
        this.gmBridge.onSetClipboard = (data: string, type: string): void => {
            if (type !== 'text/plain' && type !== 'text' && type !== 'text/unicode') {
                return;
            }
            pasteboard.getSystemPasteboard()
                .setData(pasteboard.createData(pasteboard.MIMETYPE_TEXT_PLAIN, data)).catch(() => {
            });
        };
        this.gmBridge.onDownload = (url: string, name: string): void => {
            let pageUa = '';
            try {
                pageUa = this.tab.controller.getUserAgent();
            }
            catch (error) {
            }
            DownloadCoordinator.getInstance().requestUrlDownload(url, this.tab.url, pageUa, name);
        };
        this.gmBridge.onOpenInTab = (url: string, active: boolean, insert: number): void => {
            // 原版 g1(url, active, insert)；本端 insert 忽略
            this.tabStore.newTabAt(url, !active);
        };
        this.gmBridge.evaluateJs = (js: string): void => {
            this.tab.controller.runJavaScript(js).catch((error: BusinessError) => {
                console.error(`gm evaluate failed: ${error.message}`);
            });
        };
        this.gmBridge.userAgent = (): string => {
            try {
                return this.tab.controller.getUserAgent();
            }
            catch (error) {
                return '';
            }
        };
        this.refreshPrivacyScripts(this.tab.url);
        // 原版 w9/p.x()：监听 Wi-Fi 状态，供「仅 Wi-Fi 有图」判断
        NetMonitor.getInstance().start();
        try {
            webview.WebviewController.setWebDebuggingAccess(this.settings.allowDebugWeb);
        }
        catch (error) {
            console.error('setWebDebuggingAccess failed');
        }
    }
    // 原版 w9/p.H()：(r&&x) || (!r&&q)；q=noImage 取反、r=wifiOnlyImages、x=onWifi
    private imageAllowedNow(): boolean {
        return this.settings.siteImagesEnabled(hostOf(this.tab.url), NetMonitor.getInstance().onWifi);
    }
    // 划词菜单：过滤系统翻译项，追加自定义「搜索/查找/翻译」。
    // 原版 e8/i.C(t4.b)（e8/i.java:135-153）划词 ActionMode 自定义项 1:1：
    // 搜索(sy)→k6.C Ua(str,false,true) 划词搜索新标签；查找(jh)→ob(str) 页内查找；
    // 翻译项为已拍板划词翻译功能（k6.Eb → f8.w0 面板），保留
    private buildEditMenu(menuItems: Array<TextMenuItem>): Array<TextMenuItem> {
        const result: Array<TextMenuItem> = [];
        for (let i = 0; i < menuItems.length; i++) {
            const item: TextMenuItem = menuItems[i];
            if (item.id.equals(TextMenuItemId.TRANSLATE)) {
                continue;
            }
            result.push(item);
        }
        result.push({
            content: { "id": 16777804, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            id: TextMenuItemId.of(EDIT_MENU_ID_UIA_SEARCH)
        });
        result.push({
            content: '查找',
            id: TextMenuItemId.of(EDIT_MENU_ID_UIA_FIND)
        });
        result.push({
            content: { "id": 16777837, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            id: TextMenuItemId.of(EDIT_MENU_ID_UIA_TRANSLATE)
        });
        return result;
    }
    // 取当前选中文本（window.getSelection）
    private fetchSelection(onText: (text: string) => void): void {
        const js: string = 'JSON.stringify(window.getSelection().toString())';
        this.tab.controller.runJavaScript(js).then((result: string) => {
            let text: string = '';
            try {
                text = JSON.parse(result) as string;
            }
            catch (error) {
                text = result;
            }
            onText(text);
        }).catch(() => {
        });
    }
    // 原版 k6.C(n4.a) id=f4823f → Ua(str, false, true)（k6.java:5994）：
    // 划词为网址直接打开，否则按当前引擎搜索，均新标签打开（z11=true → i1）
    private searchSelection(text: string): void {
        const trimmed = text.trim();
        if (trimmed === '') {
            return;
        }
        let target: string;
        if (isUrlLike(trimmed)) {
            target = normalizeUrl(trimmed);
        }
        else {
            target = buildSearchUrl(this.settings.engineKey, this.settings.activeEngineTemplate(), trimmed);
        }
        this.tabStore.newTabAt(target, false);
    }
    private onEditMenuItemClick(menuItem: TextMenuItem, range: TextRange): boolean {
        if (menuItem.id.equals(TextMenuItemId.of(EDIT_MENU_ID_UIA_SEARCH))) {
            this.fetchSelection((text: string): void => {
                this.searchSelection(text);
            });
            return true;
        }
        if (menuItem.id.equals(TextMenuItemId.of(EDIT_MENU_ID_UIA_FIND))) {
            // 原版 k6.C id=f4824g → ob(str)：页内查找（预填划词）。
            // ArkTS FindBar 无法从本组件拉起，直接以同一 searchAllAsync 管线执行查找
            this.fetchSelection((text: string): void => {
                try {
                    this.tab.controller.searchAllAsync(text);
                }
                catch (error) {
                    console.error('find selection failed');
                }
            });
            return true;
        }
        if (menuItem.id.equals(TextMenuItemId.of(EDIT_MENU_ID_UIA_TRANSLATE))) {
            this.fetchSelection((text: string): void => {
                TranslateState.getInstance().open(text);
            });
            return true;
        }
        return false;
    }
    // 组件自带 about:blank 文档落定后加载首屏。原版 e8/i.C 建好 WebView 后由 na 决定何时
    // loadUrl；ArkWeb 的初始 src 提交是异步排队的，在 onControllerAttached 里抢先 loadUrl
    // 会被它 abort（真机日志：LoadUrl 目标页 → LoadUrl about:blank → ERR_ABORTED），
    // 表现为恢复的标签闪一下又回到空白。
    private loadInitialUrl(): void {
        if (this.initialUrlLoaded) {
            return;
        }
        this.initialUrlLoaded = true;
        // 空白主页（主页模式=空白页/普通主页）无需加载，HomePage 覆盖层直接呈现
        if (this.tab.initialUrl === '' || this.tab.initialUrl === 'about:blank') {
            return;
        }
        try {
            if (this.settings.dataSaver) {
                this.tab.controller.loadUrl(this.tab.initialUrl, [{ headerKey: 'Save-Data', headerValue: 'on' }]);
            }
            else {
                this.tab.controller.loadUrl(this.tab.initialUrl);
            }
            // Web 组件的初始 src 是 about:blank，首次 loadUrl 会让它进入历史栈，
            // 使新标签第一个页面就「可后退」到空白页。原版 WebView 构造后为空白且不入栈，
            // 首个页面 canGoBack() 为 false（后退到底走 U8 的关标签分支）。
            // 故首个页面落定后清一次历史，与原版首屏一致。
            this.clearHistoryOnce = true;
        }
        catch (error) {
            console.error('restore tab loadUrl failed');
        }
    }
    // 初始空白文档落定（onPageEnd）与兜底计时器共用的收敛点
    private settleBuiltinDoc(): void {
        if (!this.builtinDocAlive) {
            return;
        }
        this.builtinDocAlive = false;
        if (this.builtinDocTimer !== -1) {
            clearTimeout(this.builtinDocTimer);
            this.builtinDocTimer = -1;
        }
        this.loadInitialUrl();
    }
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Stack.create();
        }, Stack);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Web.create({ src: 'about:blank', controller: this.tab.controller, incognitoMode: this.tab.incognito });
            Web.backgroundColor(Color.Transparent);
            Web.javaScriptAccess(this.settings.siteJavaScriptEnabled(hostOf(this.tab.url)));
            Web.domStorageAccess(true);
            Web.databaseAccess(true);
            Web.fileAccess(true);
            Web.zoomAccess(true);
            Web.multiWindowAccess(true);
            Web.imageAccess(this.imageAllowedNow());
            Web.mixedMode(MixedMode.Compatible);
            Web.textZoomRatio(this.textZoomForTab(this.tab.url));
            Web.darkMode(this.settings.isNightActive() && this.settings.nightFilter > 0 &&
                this.settings.nightMode2 === 3 && this.settings.nightCss
                ? WebDarkMode.On : WebDarkMode.Off);
            Web.forceDarkAccess(this.settings.isNightActive() && this.settings.nightFilter > 0 &&
                this.settings.nightMode2 === 3 && this.settings.nightCss);
            Web.runJavaScriptOnDocumentStart(this.privacyScripts);
            Web.javaScriptProxy({
                object: this.viaBridge,
                name: 'uia',
                methodList: ['postMessage'],
                controller: this.tab.controller
            });
            Web.editMenuOptions({
                onCreateMenu: (menuItems: Array<TextMenuItem>): Array<TextMenuItem> => this.buildEditMenu(menuItems),
                onMenuItemClick: (menuItem: TextMenuItem, range: TextRange): boolean => this.onEditMenuItemClick(menuItem, range)
            });
            Web.onLoadIntercept((event: OnLoadInterceptEvent) => {
                const url = event.data.getRequestUrl();
                if (event.data.isMainFrame() && isStrictHttp(url)) {
                    this.applyBackForwardCache(this.tab.url);
                    // UA 是 WebView 级设置，子框架导航不能覆盖主页面的 UA。
                    // 拦截时设置是否覆盖当前请求受 ArkWeb 实际时序约束。
                    this.applyUa(url);
                }
                // 原版 k6.java:8592-8596：file:// 且后缀 pdf → 打开 PDF 查看器（za.g，参数 pdfPath）
                if (url.startsWith('file://') && this.urlPdfExtension(url)) {
                    this.openPdfPreview(url);
                    return true;
                }
                // 原版 k6.u() 8598-8609 + w2.o（w2.C 忽略大小写）：v://blocker/jump?url= →
                // 解码、加会话放行并重新加载。必须留在本组件内完成（addBypassHost 是会话级状态），
                // 不能改道 Index 分发器。
                const blockerPrefix = 'v://blocker/jump?url=';
                if (url.length >= blockerPrefix.length &&
                    url.substring(0, blockerPrefix.length).toLowerCase() === blockerPrefix) {
                    let target = '';
                    try {
                        target = decodeURIComponent(url.substring(blockerPrefix.length));
                    }
                    catch (error) {
                    }
                    // 原版 k6.u() 8598-8609：`if (i6.i0.s(str))` 才打开；
                    // i0.s()（i6/i0.java:481-486）= m() || n()，即严格 http:// 或 https:// 前缀，
                    // 不是宽泛的 startsWith('http')（那样 'httpfoo:' 也会放行）。
                    if (isStrictHttp(target)) {
                        this.adBlocker.addBypassHost(hostOf(target));
                        try {
                            this.tab.controller.loadUrl(target);
                        }
                        catch (error) {
                            console.error('blocker jump load failed');
                        }
                    }
                    return true;
                }
                // 原版 e8/i.E 191-193：h0(str)=k6.u(str) 消费即 return 3（拦住不让 Web 加载）。
                // v:// 内部命令、thunder/qqdl/flashget 下载、baidubox 忽略、file://pdf（上方已接）
                // 统一转交 Index 分发器（与 EntryAbility 外部入口同一条管线）。
                if (event.data.isMainFrame() && parseUiaDeepLink(url) !== null) {
                    AppStorage.setOrCreate('uia_internal_cmd', url);
                    emitter.emit({ eventId: UIA_CMD_EVENT_ID }, { data: {} });
                    return true;
                }
                // 原版 k6.u() 8593 → V9(str)（k6.java:6108-6158）：mailto/tel/sms/magnet/intent://tg/
                // 自定义 scheme → 按档位（1 直接 / 2 禁止 / 3 询问）拉起外部应用，消费即拦截。
                if (event.data.isMainFrame()) {
                    const launch = parseAppLaunch(url);
                    if (launch !== null) {
                        dispatchAppLaunch(this.getUIContext(), this.settings, launch, this.tab.url);
                        return true;
                    }
                }
                // 原版 q4.p.n(bVar, kVar)（q4.java:1039-1066）：页面重定向控制。
                // 命中「需询问」时拦住本次加载；标签在前台才投递 Snackbar 请求（原版 o1() 判定），
                // 不在前台则只拦不弹。用户点「允许一次」后由 Index.applyRedirectAllowOnce
                // 走原版 r4.a.u(str) 路径重新 loadUrl，RedirectControl 据此放行这一次导航。
                if (this.shouldAskRedirect(url, event.data.isMainFrame())) {
                    if (this.canShowRedirectAsk()) {
                        this.askRedirectNavigation(url);
                    }
                    return true;
                }
                // 原版 e8/k0.D（onPageStarted 即查 d8.g 缓存 → j0 → k6.Nb）：配色在**导航发起**
                // 瞬间切换，不等页面回调链。ArkWeb 的 onPageBegin 要等主文档实际开始加载才回调，
                // 真机比 loadUrl 晚数百 ms —— 网页已渲染出背景、底栏/导航条避让处仍停留主页色。
                // onLoadIntercept 在请求发出前触发，等价 Android onPageStarted 时机；
                // 放在最终放行点（return false 前），被上方分支拦下的导航不切色，
                // 与原版 shouldOverrideUrlLoading 消费完才走 onPageStarted 的顺序一致。
                // 未缓存站点立即回落默认底色（原版 j0(0) → Nb 兜底），theme-color 仍由
                // onPageEnd 的 syncThemeColor 落定（原版 k0.G 同为页尾读 meta）。
                if (event.data.isMainFrame() && isStrictHttp(url)) {
                    this.tab.themeColor = ThemeColorCache.getInstance().get(url);
                    this.onPageThemeColor();
                }
                return false;
            });
            Web.onControllerAttached(() => {
                this.setupSchemeHandler();
                this.applyAdvancedSettings();
                this.applyBackForwardCache(this.tab.url);
                // 原版 k6:1487 registerJavaScriptProxy 之外的第二个桥：window.via_gm（o5/a.call）
                // ArkWeb 属性式 javaScriptProxy 仅支持注册一个对象，via_gm 走 controller 注册
                try {
                    this.tab.controller.registerJavaScriptProxy(this.gmBridge, 'uia_gm', ['call']);
                }
                catch (error) {
                    console.error('register via_gm proxy failed');
                }
                // 此处**不得** loadUrl/refresh。真机日志（2026-11-25）：
                //   LoadUrl url:<目标页>          ← 本回调里抢先 loadUrl（navigationId:1）
                //   LoadUrl url:about:blank       ← 组件构造时 src 的提交，滞后到这里（navigationId:2）
                //   OnLoadError ERR_ABORTED url:<目标页>
                // 组件的初始 src 提交是异步排队的，谁先谁后不可控，抢先的 loadUrl 必被它 abort；
                // refresh() 同样只是再排一次空白文档提交，问题一样。
                // 原版 WebView（e8/i.C）建好后就是纯空白文档、由 na 决定何时 loadUrl，
                // 故本端也改为等初始空白文档落定（onPageEnd）后再加载，见 loadInitialUrl。
                // 兜底：初始空白文档万一不回调 onPageEnd，400ms 后也强行推进首屏，避免卡在空白
                if (this.builtinDocTimer === -1) {
                    this.builtinDocTimer = setTimeout((): void => {
                        this.builtinDocTimer = -1;
                        this.settleBuiltinDoc();
                    }, 400);
                }
            });
            Web.onPageBegin((event: OnPageBeginEvent) => {
                // 组件自带 about:blank 文档的页面回调一律忽略：原版 WebView 建好后是纯空白、
                // 不给宿主发页面回调；ArkWeb 会发，不过滤就会把已恢复的 tab.url 顶成主页。
                if (this.builtinDocAlive) {
                    return;
                }
                this.tab.url = event.url;
                this.applyBackForwardCache(event.url);
                this.tabStore.snapshot(this.settings);
                this.tab.loading = event.url !== 'about:blank' && event.url !== '';
                // 原版 k6.b5 的窗口待定标记随首个真实页面 commit 失效
                if (this.tab.pendingWindow) {
                    this.tab.pendingWindow = false;
                }
                this.tab.isError = false;
                this.tab.sniffedMedia = [];
                // 网络日志清空随本轮主文档请求进行（见 onInterceptRequest 主文档分支）。
                // 此处**不得**再清：ArkWeb 的 onPageBegin 回调时机晚于首屏子资源拦截，
                // 在此清空会把本轮已采集的子资源日志整批抹掉（真机表现为日志只剩零星几条）。
                // 原版 d8/d.i 清空发生在 onPageStarted，与主文档 shouldInterceptRequest 同一轮次，
                // 故以「主文档请求到达」作为代次切换点，语义等价且不会丢记录。
                // 原版 e8/i.M() 页面开始重新应用正式缩放，qb 预览值失效
                this.tab.liveZoom = 0;
                this.refreshPrivacyScripts(event.url);
                this.applyAdvancedSettings();
                this.applyUa(event.url);
                this.updateNavState();
                // 原版 k6.i0（k6.java:7300-7306，由 e8/n0.java:136 在 onPageStarted 触发）：
                // 目标页不是主页/内部页（u9.d.k）时 na.s0() 作废「最近关闭」记录，
                // 这样前进到底才不会误重开一个早已被新导航顶掉的旧标签。
                if (!this.tab.isHomePage()) {
                    this.tabStore.invalidateLastClosed();
                }
                // 原版 k6.b0 → d9() → pb()：确保模式2 隐藏态下 FAB 在场
                this.onPageSettle();
                // 原版 e8/k0.D（tabShown bitmask1）→ j0(缓存色)：页面开始即查 d8.g 缓存，
                // 重访同站配色秒变（theme-color/主页自设色），不等加载完成。
                // 主页走自设背景（k0.D 的 l() 内部页分支 → j0(0) → Nb 兜底默认色）。
                this.tab.themeColor = ThemeColorCache.getInstance().get(event.url);
                this.onPageThemeColor();
            });
            Web.onPageEnd((event: OnPageEndEvent) => {
                // 组件自带 about:blank 文档落定：此后才是首屏加载时机，本回调本身不推进 UI
                if (this.builtinDocAlive) {
                    this.settleBuiltinDoc();
                    return;
                }
                this.tab.url = event.url;
                // v7.5.0 对齐：blob 传输来源页变化检测（原版 B05）
                BlobDownloader.getInstance().onPageEnd(this.tab.id, event.url);
                this.tabStore.snapshot(this.settings);
                this.tab.loading = false;
                this.tab.progress = 100;
                if (this.clearHistoryOnce) {
                    this.clearHistoryOnce = false;
                    try {
                        this.tab.controller.clearHistory();
                    }
                    catch (error) {
                        console.error('clear initial history failed');
                    }
                }
                this.updateNavState();
                this.saveHistory(event.url);
                this.injectPrivacy(event.url);
                this.injectBlockerCss(event.url);
                this.injectCustomFont();
                this.prepareReader();
                this.expandFullText();
                this.settings.persistAdBlockTotal();
                this.syncThemeColor();
            });
            Web.onProgressChange((event: OnProgressChangeEvent) => {
                this.tab.progress = event.newProgress;
            });
            Web.onNavigationEntryCommitted((_details: LoadCommittedDetails) => {
                this.updateNavState();
            });
            Web.onTitleReceive((event: OnTitleReceiveEvent) => {
                this.tab.title = event.title;
                this.tabStore.snapshot(this.settings);
                // 原版 k6.b0 → d9() → pb()：标题落定同样确保 FAB 在场
                this.onPageSettle();
            });
            Web.onConsole((event: OnConsoleEvent) => {
                const prefix = 'uia_mark_ad:';
                const msg: string = event.message.getMessage();
                if (msg.indexOf(prefix) === 0) {
                    const domain = msg.substring(prefix.length).trim().toLowerCase();
                    if (domain !== '') {
                        this.settings.addRule(domain, false);
                        this.adBlocker.rebuildCustomRules();
                        try {
                            this.tab.controller.refresh();
                        }
                        catch (error) {
                            console.error('refresh after mark ad failed');
                        }
                    }
                }
                return false;
            });
            Web.onErrorReceive((event: OnErrorReceiveEvent) => {
                if (event.request.isMainFrame()) {
                    this.tab.isError = true;
                    this.tab.errorDesc = event.error.getErrorInfo();
                    this.tab.loading = false;
                }
            });
            Web.onPermissionRequest((event: OnPermissionRequestEvent) => {
                // 原版 e8/y0.p(PermissionRequest) 1:1：
                // 仅认 PROTECTED_MEDIA_ID / AUDIO_CAPTURE / VIDEO_CAPTURE，
                // 其它资源（TYPE_SENSOR 等）全部丢弃 → 两桶皆空时静默 deny，不弹窗
                const resources: string[] = event.request.getAccessibleResource();
                if (resources.length === 0) {
                    event.request.deny();
                    return;
                }
                const origin = event.request.getOrigin();
                // 原版 host 提取（y0.p:222-230）：getOrigin host，有端口则 host:port，空则 ""
                const host = this.permRequestHost(origin);
                const autoGrant: string[] = [];
                const askRes: string[] = [];
                for (const res of resources) {
                    if (res === PROTECTED_RES_AUDIO) {
                        const mode = this.sitePermModeFor(host, this.settings.micAskFirst, (_s: SiteSetting): number => _s.micMode);
                        if (mode === SITE_MODE_ON) {
                            autoGrant.push(res);
                        }
                        else if (mode === SITE_PERM_ASK) {
                            askRes.push(res);
                        }
                    }
                    else if (res === PROTECTED_RES_VIDEO) {
                        const mode = this.sitePermModeFor(host, this.settings.cameraAskFirst, (_s: SiteSetting): number => _s.cameraMode);
                        if (mode === SITE_MODE_ON) {
                            autoGrant.push(res);
                        }
                        else if (mode === SITE_PERM_ASK) {
                            askRes.push(res);
                        }
                    }
                    // 未知资源（TYPE_SENSOR / TYPE_MIDI_SYSEX）不进任何桶（y0.p 丢弃语义）
                }
                if (autoGrant.length === 0 && askRes.length === 0) {
                    event.request.deny();
                    return;
                }
                if (askRes.length === 0) {
                    // 原版 R()：无需用户询问 → 直接走系统权限申请
                    this.grantWithSystemPermission(event.request, autoGrant);
                    return;
                }
                // 询问桶非空 → k6.Ca 弹窗；勾选「不再询问」后 ba/d 记忆（y0.L），下次命中分支
                this.showPermissionDialog(host, askRes, (granted: string[], remember: boolean): void => {
                    if (granted.length > 0) {
                        if (remember) {
                            this.rememberPermChoice(host, askRes, SITE_MODE_ON);
                        }
                        // 原版 L→R：询问桶 grant 结果与自动桶合并后统一走系统权限
                        const merged = autoGrant.concat(granted);
                        this.grantWithSystemPermission(event.request, merged);
                    }
                    else {
                        if (remember) {
                            this.rememberPermChoice(host, askRes, SITE_MODE_OFF);
                        }
                        // 原版 R：自动桶仍有内容时（如 PROTECTED_MEDIA_ID）不 deny 而是 grant 余下
                        if (autoGrant.length === 0) {
                            event.request.deny();
                        }
                        else {
                            this.grantWithSystemPermission(event.request, autoGrant);
                        }
                    }
                });
            });
            Web.onSslErrorEventReceive((event: OnSslErrorEventReceiveEvent) => {
                const bits: number = this.sslBitsOf(event.error);
                const mask: number = SslWhitelistStore.getInstance().mask;
                // 原版 (mask & bits) == bits 才放行；bits 为 0（无法识别）时不放行
                if (bits !== 0 && (mask & bits) === bits) {
                    event.handler.handleConfirm();
                    return;
                }
                // 超集：本工程既有全局「忽略 SSL 证书警告」布尔开关（设置页写入），
                // 原版无此键（原版只有位掩码），保留以避免破坏既有用户设置。
                if (this.settings.ignoreSslWarning) {
                    event.handler.handleConfirm();
                }
                else {
                    event.handler.handleCancel();
                }
            });
            Web.onGeolocationShow((event: OnGeolocationShowEvent) => {
                // 原版 c8/v1.h 使用定位请求的 origin，而不是当前顶层页面 URL。
                const host = hostOfUrl(event.origin).toLowerCase();
                if (host === '') {
                    event.geolocation.invoke(event.origin, false, false);
                    return;
                }
                const mode = this.sitePermModeFor(host, this.settings.geoAskFirst, (_s: SiteSetting): number => _s.geoMode);
                if (mode === SITE_MODE_OFF) {
                    event.geolocation.invoke(event.origin, false, false);
                    return;
                }
                if (mode === SITE_MODE_ON) {
                    this.requestGeoSystemPermission((granted: boolean): void => {
                        event.geolocation.invoke(event.origin, granted, granted);
                    });
                    return;
                }
                // 不能覆盖仍在等待用户选择的请求，否则前一个 ArkWeb 回调永远得不到结果。
                if (this.geoInvoke !== null) {
                    event.geolocation.invoke(event.origin, false, false);
                    return;
                }
                // 询问分支（y0.h:179-194）：d0(mg 允许网站访问地理位置).J(u9 %1$s 想要使用你的位置信息。)
                //   .w(rh 不再询问,false).V(f 允许).P(z 拒绝)
                this.permRemember = false;
                this.geoPendingOrigin = event.origin;
                this.geoPageOrigin = host;
                this.geoInvoke = (origin: string, allow: boolean, retain: boolean): void => {
                    event.geolocation.invoke(origin, allow, retain);
                };
                this.geoDialogHost = host;
                const rm = (this.getUIContext().getHostContext() as common.UIAbilityContext).resourceManager;
                this.geoDialogMessage = rm.getStringByNameSync('geo_request_message', host === '' ? rm.getStringByNameSync('perm_unknown_site') : host);
                this.getUIContext().getPromptAction().openCustomDialog({
                    width: computeDialogWidthVp(),
                    builder: (): void => {
                        this.GeoAskDialog();
                    },
                    isModal: true,
                    backgroundColor: Color.Transparent,
                    autoCancel: true,
                    onWillDismiss: (action: DismissDialogAction) => {
                        // 原版 T(OnCancelListener)：点遮罩/返回键 = invoke(false,false)
                        action.dismiss();
                        this.finishGeoDialog(false, false);
                    },
                    alignment: DialogAlignment.Center,
                    maskColor: 'rgba(0,0,0,0.4)'
                }).then((dialogId: number) => {
                    this.geoDialogId = dialogId;
                }).catch((_error: BusinessError) => {
                    this.finishGeoDialog(false, false);
                    console.error('open geo dialog failed');
                });
            });
            Web.onSearchResultReceive((event: OnSearchResultReceiveEvent) => {
                if (event.isDoneCounting) {
                    this.tab.matchOrdinal = event.activeMatchOrdinal;
                    this.tab.matchCount = event.numberOfMatches;
                }
            });
            Web.onConfirm((event: OnConfirmEvent): boolean => {
                this.showJavaScriptConfirm(event.url, event.message, event.result);
                return true;
            });
            Web.onWindowNew((event: OnWindowNewEvent) => {
                if (this.settings.popupAskFirst && !event.isUserTrigger) {
                    this.askPopupCreation(event);
                    return;
                }
                this.openPopupTab(event);
            });
            Web.onFaviconReceived((event: OnFaviconReceivedEvent) => {
                this.tab.icon = event.favicon;
            });
            Web.onContextMenuShow((event?: OnContextMenuShowEvent) => {
                return this.handleContextMenu(event);
            });
            Web.onInterceptKeyEvent((event: KeyEvent) => {
                return this.onPcKey(event);
            });
            Web.onInterceptRequest((event: OnInterceptRequestEvent) => {
                const request = event.request;
                const requestUrl = request.getRequestUrl();
                // 原版 e8/j.F：blocked = 拦截器返回的响应非 null（字体替换同样计入）
                // 原版 na.E0 首段：字体请求（后缀 = URL 编码字体名）优先于一切拦截
                const fontResponse = this.interceptFont(requestUrl);
                if (fontResponse !== null) {
                    this.recordNetworkRequest(requestUrl, true);
                    return fontResponse;
                }
                // 原版 na.U1：内部页/非 http 放行
                if (!requestUrl.startsWith('http')) {
                    return null;
                }
                if (request.isMainFrame()) {
                    // 原版 d8/d.i（e8/j.D onPageStarted 位掩码含 1 → 清空 + 换资源代次 + 重设 wlr）：
                    // 主文档请求即新一轮页面，此处切代次。不能放到 onPageBegin——ArkWeb 的该回调
                    // 晚于首屏子资源拦截，会把本轮刚采集的记录整批清掉。
                    this.tab.networkLogs = [];
                    this.tab.networkLogSequence = 0;
                    // 主文档（na.E0 主文档分支）：先匹配计数（U1），会话放行后再放行页面
                    const filter = this.adBlocker.matchFilter(requestUrl, TYPE_DOCUMENT, requestUrl);
                    if (filter === null || filter.isException()) {
                        this.recordNetworkRequest(requestUrl, false);
                        return null;
                    }
                    this.tab.adCount = this.tab.adCount + 1;
                    this.settings.addAdBlocked(1);
                    if (this.adBlocker.hasBypassHost(hostOf(requestUrl))) {
                        this.recordNetworkRequest(requestUrl, false);
                        return null;
                    }
                    const html = buildBlockedPageHtml(requestUrl, filter.toRuleString(), this.blockPageText('block_page_blocked'), this.blockPageText('block_page_reason'), this.blockPageText('block_page_continue'));
                    const response: WebResourceResponse = new WebResourceResponse();
                    response.setResponseCode(200);
                    response.setReasonMessage('OK');
                    response.setResponseMimeType('text/html');
                    response.setResponseEncoding('utf-8');
                    response.setResponseData(html);
                    response.setResponseHeader([
                        { headerKey: 'Cache-Control', headerValue: 'no-cache' },
                        { headerKey: 'Access-Control-Allow-Origin', headerValue: '*' },
                        { headerKey: 'Content-Type', headerValue: 'text/css' }
                    ]);
                    this.recordNetworkRequest(requestUrl, true);
                    return response;
                }
                // 子请求：类型位不可得，按全类型位匹配（w4/d 类型限定规则仍生效）
                this.sniffMedia(requestUrl);
                const pageUrl = this.tab.url;
                const filter = this.adBlocker.shouldBlock(requestUrl, TYPE_ALL_MASK & ~TYPE_DOCUMENT, pageUrl);
                if (filter === null) {
                    this.recordNetworkRequest(requestUrl, false);
                    return null;
                }
                this.tab.adCount = this.tab.adCount + 1;
                this.settings.addAdBlocked(1);
                // 原版 na.E0:717-718（z8.b0.F）：扩展名 html|htm|css|js → 空 text/plain，否则 GIF
                const queryIndex = requestUrl.indexOf('?');
                const path = queryIndex >= 0 ? requestUrl.substring(0, queryIndex) : requestUrl;
                const dotIndex = path.lastIndexOf('.');
                let ext = '';
                if (dotIndex > path.lastIndexOf('/')) {
                    ext = path.substring(dotIndex + 1).toLowerCase();
                }
                const response: WebResourceResponse = new WebResourceResponse();
                if (ext === 'html' || ext === 'htm' || ext === 'css' || ext === 'js') {
                    response.setResponseCode(200);
                    response.setReasonMessage('OK');
                    response.setResponseMimeType('text/plain');
                    response.setResponseData('');
                }
                else {
                    response.setResponseCode(200);
                    response.setReasonMessage('OK');
                    response.setResponseMimeType('image/gif');
                    response.setResponseData(GIF_PLACEHOLDER.buffer);
                }
                response.setResponseHeader([{ headerKey: 'Cache-Control', headerValue: 'no-store' }]);
                this.recordNetworkRequest(requestUrl, true);
                return response;
            });
            Web.onFullScreenEnter((event: FullScreenEnterEvent) => {
                const state = VideoOverlayState.getInstance();
                state.begin(this.tab, event.handler, this.getUIContext().getHostContext());
                if (event.videoWidth !== undefined && event.videoWidth > 0) {
                    const vw = event.videoWidth;
                    const vh = event.videoHeight === undefined ? 0 : event.videoHeight;
                    state.setVideoSize(vw, vh);
                }
            });
            Web.onFullScreenExit(() => {
                VideoOverlayState.getInstance().end();
            });
            Web.onAreaChange((_old: Area, newArea: Area) => {
                this.swipeNavWidth = Number(newArea.width);
                this.swipeNavHeight = Number(newArea.height);
            });
            globalThis.Gesture.create(GesturePriority.Parallel);
            PanGesture.create({ fingers: 1, direction: PanDirection.All, distance: 1 });
            PanGesture.onActionStart((event: GestureEvent) => {
                // 原版 GestureTouchEvent.l()（g6:360-368）记录的是 MotionEvent.getRawX()/getRawY()，
                // 即**屏幕绝对坐标**；ArkUI GestureEvent.globalX/globalY 语义一致（见 gestureGlobalPoint）。
                // GestureEvent.timestamp 单位 μs，换算 ms 供速度窗口。
                const startPoint = this.gestureGlobalPoint(event);
                this.onAutoHideTouch(0, startPoint[0], startPoint[1]);
                this.swipeNav.onDown(startPoint[0], startPoint[1], 0, this.directionBits());
            });
            PanGesture.onActionUpdate((event: GestureEvent) => {
                // 同坐标系绝对坐标（见上）；横滑 move 也走绝对坐标（原版 o(f10) 用 rawX）
                const movePoint = this.gestureGlobalPoint(event);
                this.onAutoHideTouch(2, movePoint[0], movePoint[1]);
                this.swipeNav.onMove(movePoint[0], movePoint[1], event.velocityX, event.velocityY);
            });
            PanGesture.onActionEnd(() => {
                this.onAutoHideTouch(1, 0, 0);
                this.swipeNav.onFinish();
            });
            PanGesture.onActionCancel(() => {
                this.onAutoHideTouch(3, 0, 0);
                // 原版 i() → j()：取消动画、alpha=1、translationX=0
                this.swipeNav.onCancel();
                this.swipeIndicatorVisible = false;
                this.swipeIndicatorAlpha = 1;
            });
            PanGesture.pop();
            globalThis.Gesture.pop();
        }, Web);
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new 
                    // 原版 y7.f2940p 横滑指示层（参数链逐项换算见 SwipeNavIndicator.ets 文件头）。
                    // position x = -73dp（原版 marginStart）+ 状态机 translationX；y = 垂直居中。
                    SwipeNavIndicator(this, {
                        visible: this.settings.swipeSwitchTab && this.swipeIndicatorVisible,
                        forward: this.swipeIndicatorForward,
                        shiftX: this.swipeIndicatorShift,
                        alpha: this.swipeIndicatorAlpha,
                        centerY: this.swipeNavHeight / 2 - 30
                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/TabWeb.ets", line: 1039, col: 7 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            visible: this.settings.swipeSwitchTab && this.swipeIndicatorVisible,
                            forward: this.swipeIndicatorForward,
                            shiftX: this.swipeIndicatorShift,
                            alpha: this.swipeIndicatorAlpha,
                            centerY: this.swipeNavHeight / 2 - 30
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        visible: this.settings.swipeSwitchTab && this.swipeIndicatorVisible,
                        forward: this.swipeIndicatorForward,
                        shiftX: this.swipeIndicatorShift,
                        alpha: this.swipeIndicatorAlpha,
                        centerY: this.swipeNavHeight / 2 - 30
                    });
                }
            }, { name: "SwipeNavIndicator" });
        }
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            // 原版 k6 f2570c1：网页容器前景黑色蒙版，夜间生效时 alpha=nightfilter（默认 77）
            if (this.settings.isNightActive() && this.settings.nightFilter > 0) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Column.create();
                        Column.width('100%');
                        Column.height('100%');
                        Column.backgroundColor(`#${this.maskAlphaHex()}000000`);
                        Column.hitTestBehavior(HitTestMode.None);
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
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.tab.isError) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.ErrorView.bind(this)();
                });
            }
            // 原版 g6.i.h(za.g.class, pdfPath)：file:// pdf 导航被拦截后全屏打开查看器
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            // 原版 g6.i.h(za.g.class, pdfPath)：file:// pdf 导航被拦截后全屏打开查看器
            if (this.pdfPreviewPath !== '') {
                this.ifElseBranchUpdateFunction(0, () => {
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new PdfViewerView(this, {
                                    pdfPath: this.pdfPreviewPath,
                                    pdfTitle: this.pdfPreviewName,
                                    inOverlay: true,
                                    onClose: () => {
                                        this.closePdfPreview();
                                    }
                                }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/TabWeb.ets", line: 1059, col: 9 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        pdfPath: this.pdfPreviewPath,
                                        pdfTitle: this.pdfPreviewName,
                                        inOverlay: true,
                                        onClose: () => {
                                            this.closePdfPreview();
                                        }
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                    pdfPath: this.pdfPreviewPath,
                                    pdfTitle: this.pdfPreviewName,
                                    inOverlay: true
                                });
                            }
                        }, { name: "PdfViewerView" });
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
    }
    ErrorView(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create({ space: 16 });
            Column.width('100%');
            Column.height('100%');
            Column.backgroundColor({ "id": 16777921, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.justifyContent(FlexAlign.Center);
            globalThis.Gesture.create(GesturePriority.Low);
            PanGesture.create({ fingers: 1, direction: PanDirection.Horizontal });
            PanGesture.onActionEnd((event: GestureEvent) => {
                // 原版「滑动屏幕前进后退」（cm，默认开启）：右滑后退、左滑前进（k6.java:6892）
                if (!this.settings.swipeSwitchTab) {
                    return;
                }
                if (Math.abs(event.offsetX) < 80 || Math.abs(event.offsetX) < Math.abs(event.offsetY)) {
                    return;
                }
                const tab = this.tabStore.current();
                // 方向闸实时查询（V7/W7 语义），导航走 U8/V8 等价实现
                if (event.offsetX > 0 && this.tabStore.canNavigateBack(tab)) {
                    this.tabStore.goBack(tab);
                }
                else if (event.offsetX < 0 && this.tabStore.canNavigateForward(tab)) {
                    this.tabStore.goForward(tab);
                }
            });
            PanGesture.pop();
            globalThis.Gesture.pop();
        }, Column);
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new AppIcon(this, { icon: { "id": 125832515, "type": 40000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 48, iconColor: { "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/TabWeb.ets", line: 1074, col: 7 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            icon: { "id": 125832515, "type": 40000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            iconSize: 48,
                            iconColor: { "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        icon: { "id": 125832515, "type": 40000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 48, iconColor: { "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                    });
                }
            }, { name: "AppIcon" });
        }
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777719, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(16);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.tab.errorDesc !== '') {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create(this.tab.errorDesc);
                        Text.fontSize(13);
                        Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.maxLines(2);
                        Text.textAlign(TextAlign.Center);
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
            Row.create({ space: 12 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Button.createWithLabel({ "id": 16777718, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Button.fontSize(14);
            Button.height(36);
            Button.backgroundColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Button.onClick(() => {
                this.tab.isError = false;
                try {
                    this.tab.controller.refresh();
                }
                catch (error) {
                    console.error('refresh failed');
                }
            });
        }, Button);
        Button.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Button.createWithLabel({ "id": 16777432, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Button.fontSize(14);
            Button.height(36);
            Button.backgroundColor({ "id": 16777931, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Button.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Button.onClick(() => {
                TabStore.getInstance().gotoHome();
            });
        }, Button);
        Button.pop();
        Row.pop();
        Column.pop();
    }
    // ==================== 权限询问（原版 e8/y0 + k6.Ca 1:1） ====================
    // 原版 y0.p:222-230 host 提取：非 http(s) 的 origin 直接取整串；i6/i0.e 取 scheme:// 后段。
    // ArkWeb getOrigin() 返回 "http://host:port/" 形式，截 scheme:// 与尾部 '/'。
    private permRequestHost(origin: string): string {
        if (origin === '') {
            return '';
        }
        if (!origin.startsWith('http')) {
            return origin;
        }
        const schemeIndex = origin.indexOf('://');
        if (schemeIndex < 0) {
            return '';
        }
        let rest = origin.substring(schemeIndex + 3);
        const slashIndex = rest.indexOf('/');
        if (slashIndex >= 0) {
            rest = rest.substring(0, slashIndex);
        }
        return rest.toLowerCase();
    }
    // 原版 y0.O/M/N：host 空 / 无站点配置 / 未启用(s) / 该位为 0 → 全局默认（u/v/i → 询问?3:拒绝2）；否则站点值
    private sitePermModeFor(host: string, globalAskFirst: boolean, pick: (_s: SiteSetting) => number): number {
        const fallback = globalAskFirst ? SITE_PERM_ASK : SITE_MODE_OFF;
        const site = host === '' ? null : this.settings.getSiteSetting(host);
        if (site === null || !site.enabled) {
            return fallback;
        }
        const mode = pick(site);
        return mode === 0 ? fallback : mode;
    }
    // 原版 y0.L：勾选「不再询问」→ ba/d 写站点配置；允许=1 / 拒绝=2，仅写询问中出现的资源位
    private rememberPermChoice(host: string, askedRes: string[], mode: number): void {
        if (host === '') {
            return;
        }
        const site = this.settings.obtainSiteSetting(host);
        site.enabled = true;
        for (const res of askedRes) {
            if (res === PROTECTED_RES_AUDIO) {
                site.micMode = mode;
            }
            else if (res === PROTECTED_RES_VIDEO) {
                site.cameraMode = mode;
            }
        }
        this.settings.upsertSiteSetting(site);
    }
    // 原版 y0.R / k6.Ba：grant 前系统权限申请（RECORD_AUDIO→MICROPHONE、CAMERA→CAMERA）。
    // 用户已授权则直接 grant；系统拒绝则从集合剔除后 grant 余下（y0.G），全空则 deny
    private grantWithSystemPermission(request: PermissionRequest, wanted: string[]): void {
        const sysPerms: Permissions[] = [];
        if (wanted.includes(PROTECTED_RES_AUDIO)) {
            sysPerms.push('ohos.permission.MICROPHONE' as Permissions);
        }
        if (wanted.includes(PROTECTED_RES_VIDEO)) {
            sysPerms.push('ohos.permission.CAMERA' as Permissions);
        }
        if (sysPerms.length === 0) {
            try {
                request.grant(wanted);
            }
            catch (error) {
                console.error('grant permission failed');
            }
            return;
        }
        const context = this.getUIContext().getHostContext() as common.UIAbilityContext;
        abilityAccessCtrl.createAtManager().requestPermissionsFromUser(context, sysPerms)
            .then((result: PermissionRequestResult) => {
            const granted: string[] = [];
            const micOk = !wanted.includes(PROTECTED_RES_AUDIO) || this.sysPermGranted(result, 'ohos.permission.MICROPHONE');
            const camOk = !wanted.includes(PROTECTED_RES_VIDEO) || this.sysPermGranted(result, 'ohos.permission.CAMERA');
            for (const res of wanted) {
                if (res === PROTECTED_RES_AUDIO && !micOk) {
                    continue;
                }
                if (res === PROTECTED_RES_VIDEO && !camOk) {
                    continue;
                }
                granted.push(res);
            }
            if (granted.length === 0) {
                request.deny();
            }
            else {
                try {
                    request.grant(granted);
                }
                catch (error) {
                    console.error('grant permission failed');
                }
            }
        })
            .catch(() => {
            request.deny();
        });
    }
    private sysPermGranted(result: PermissionRequestResult, perm: string): boolean {
        const index = result.permissions.indexOf(perm);
        if (index < 0) {
            return false;
        }
        return result.authResults[index] === 0;
    }
    // 原版 k6.B9：资源 key → 「标签：说明」；未知 key 原样返回
    private permResourceLine(res: string): string {
        const context = this.getUIContext().getHostContext() as common.UIAbilityContext;
        const rm = context.resourceManager;
        if (res === PROTECTED_RES_AUDIO) {
            return rm.getStringByNameSync('perm_res_item', rm.getStringByNameSync('perm_mic_label'), rm.getStringByNameSync('perm_mic_desc'));
        }
        if (res === PROTECTED_RES_VIDEO) {
            return rm.getStringByNameSync('perm_res_item', rm.getStringByNameSync('perm_camera_label'), rm.getStringByNameSync('perm_camera_desc'));
        }
        return res;
    }
    // 原版 k6.Ca(str, resources, callback)：
    // 标题 nd「%1$s 请求使用」（host 空补 Vg 未知网站），
    // 正文逐行 C7「- %1$s」（B9 资源描述，\n 分隔），按钮 V(f 允许)/P(z 拒绝)
    private showPermissionDialog(host: string, askRes: string[], callback: (granted: string[], remember: boolean) => void): void {
        const context = this.getUIContext().getHostContext() as common.UIAbilityContext;
        const rm = context.resourceManager;
        this.permPendingHost = host;
        this.permPendingGrant = askRes;
        this.permAskCallback = callback;
        this.permRemember = false;
        this.permDialogTitle = rm.getStringByNameSync('perm_request_use', host === '' ? rm.getStringByNameSync('perm_unknown_site') : host);
        const lines: string[] = [];
        for (const res of askRes) {
            lines.push(rm.getStringByNameSync('perm_line_prefix', this.permResourceLine(res)));
        }
        this.permDialogLines = lines;
        // 原版 w5.k.f0()：模态、可取消（cancel → deny）
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.PermissionAskDialog();
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: true,
            onWillDismiss: (action: DismissDialogAction) => {
                // 原版 T(OnCancelListener)：点遮罩/返回键 = deny
                action.dismiss();
                this.finishPermDialog([], this.permRemember);
            },
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.permDialogId = dialogId;
        }).catch((_error: BusinessError) => {
            console.error('open permission dialog failed');
        });
    }
    private finishPermDialog(granted: string[], remember: boolean): void {
        this.permDialogVisibleOff();
        const callback = this.permAskCallback;
        this.permAskCallback = null;
        if (callback !== null) {
            callback(granted, remember);
        }
    }
    private permDialogVisibleOff(): void {
        if (this.permDialogId >= 0) {
            this.getUIContext().getPromptAction().closeCustomDialog(this.permDialogId);
            this.permDialogId = -1;
        }
    }
    PermissionAskDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width(computeDialogWidthVp());
            Column.padding({ top: 12, bottom: 12 });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(this.permDialogTitle);
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.width('100%');
            Text.padding({ top: 8, bottom: 8 });
            Text.margin({ left: 16, right: 16, bottom: 6 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 原版正文 J(sb)：多行 \n 连接
            Column.create();
            // 原版正文 J(sb)：多行 \n 连接
            Column.alignItems(HorizontalAlign.Start);
            // 原版正文 J(sb)：多行 \n 连接
            Column.width('100%');
            // 原版正文 J(sb)：多行 \n 连接
            Column.padding({ left: 16, right: 16, top: 8, bottom: 8 });
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            ForEach.create();
            const forEachItemGenFunction = _item => {
                const line = _item;
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Text.create(line);
                    Text.fontSize(14);
                    Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.width('100%');
                }, Text);
                Text.pop();
            };
            this.forEachUpdateFunction(elmtId, this.permDialogLines, forEachItemGenFunction, (line: string) => line, false, false);
        }, ForEach);
        ForEach.pop();
        // 原版正文 J(sb)：多行 \n 连接
        Column.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 原版 w(Ta rh 不再询问, false)：复选框默认不勾
            Row.create({ space: 10 });
            // 原版 w(Ta rh 不再询问, false)：复选框默认不勾
            Row.width('100%');
            // 原版 w(Ta rh 不再询问, false)：复选框默认不勾
            Row.alignItems(VerticalAlign.Center);
            // 原版 w(Ta rh 不再询问, false)：复选框默认不勾
            Row.padding({ left: 16, right: 16, top: 8, bottom: 8 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Checkbox.create();
            Checkbox.select(this.permRemember);
            Checkbox.selectedColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Checkbox.onChange((value: boolean) => {
                this.permRemember = value;
            });
        }, Checkbox);
        Checkbox.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777739, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.layoutWeight(1);
            Text.onClick(() => {
                this.permRemember = !this.permRemember;
            });
        }, Text);
        Text.pop();
        // 原版 w(Ta rh 不再询问, false)：复选框默认不勾
        Row.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 原版按钮行 gravity=end：拒绝(eo)在左、允许(eq)在右
            Row.create();
            // 原版按钮行 gravity=end：拒绝(eo)在左、允许(eq)在右
            Row.width('100%');
            // 原版按钮行 gravity=end：拒绝(eo)在左、允许(eq)在右
            Row.margin({ left: 16, right: 16, top: 12 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Blank.create();
        }, Blank);
        Blank.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777738, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                const remember = this.permRemember;
                this.finishPermDialog([], remember);
            });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777729, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                const granted = this.permPendingGrant;
                const remember = this.permRemember;
                this.finishPermDialog(granted, remember);
            });
        }, Text);
        Text.pop();
        // 原版按钮行 gravity=end：拒绝(eo)在左、允许(eq)在右
        Row.pop();
        Column.pop();
    }
    // 先取得鸿蒙系统权限，再向 ArkWeb 返回结果；系统拒绝时不能向网页报告允许。
    private requestGeoSystemPermission(callback: (granted: boolean) => void): void {
        const context = this.getUIContext().getHostContext() as common.UIAbilityContext;
        const permission = 'ohos.permission.APPROXIMATELY_LOCATION';
        const perms: Permissions[] = [permission as Permissions];
        abilityAccessCtrl.createAtManager().requestPermissionsFromUser(context, perms)
            .then((result: PermissionRequestResult) => {
            callback(this.sysPermGranted(result, permission));
        })
            .catch(() => {
            callback(false);
        });
    }
    private closeGeoDialog(): void {
        if (this.geoDialogId >= 0) {
            this.getUIContext().getPromptAction().closeCustomDialog(this.geoDialogId);
            this.geoDialogId = -1;
        }
    }
    private finishGeoDialog(allow: boolean, remember: boolean): void {
        this.closeGeoDialog();
        const invoke = this.geoInvoke;
        this.geoInvoke = null;
        if (invoke === null) {
            return;
        }
        const origin = this.geoPendingOrigin;
        if (allow) {
            const host = this.geoPageOrigin;
            this.requestGeoSystemPermission((granted: boolean): void => {
                invoke(origin, granted, granted && remember);
                if (granted && remember && host !== '') {
                    const site = this.settings.obtainSiteSetting(host);
                    site.enabled = true;
                    site.geoMode = SITE_MODE_ON;
                    this.settings.upsertSiteSetting(site);
                }
            });
        }
        else {
            // 原版 y0.H：invoke(origin,false,false)——retain 恒 false
            invoke(origin, false, false);
            if (remember && this.geoPageOrigin !== '') {
                // 原版 y0.S：拒绝记忆 = f=2
                const site = this.settings.obtainSiteSetting(this.geoPageOrigin);
                site.enabled = true;
                site.geoMode = SITE_MODE_OFF;
                this.settings.upsertSiteSetting(site);
            }
        }
    }
    GeoAskDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width(computeDialogWidthVp());
            Column.padding({ top: 12, bottom: 12 });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777423, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.width('100%');
            Text.padding({ top: 8, bottom: 8 });
            Text.margin({ left: 16, right: 16, bottom: 6 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 原版 J(Nc u9「%1$s 想要使用你的位置信息。」)
            Text.create(this.geoDialogMessage);
            // 原版 J(Nc u9「%1$s 想要使用你的位置信息。」)
            Text.fontSize(14);
            // 原版 J(Nc u9「%1$s 想要使用你的位置信息。」)
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            // 原版 J(Nc u9「%1$s 想要使用你的位置信息。」)
            Text.width('100%');
            // 原版 J(Nc u9「%1$s 想要使用你的位置信息。」)
            Text.padding({ left: 16, right: 16, top: 8, bottom: 8 });
        }, Text);
        // 原版 J(Nc u9「%1$s 想要使用你的位置信息。」)
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 原版 w(Ta rh 不再询问, false)
            Row.create({ space: 10 });
            // 原版 w(Ta rh 不再询问, false)
            Row.width('100%');
            // 原版 w(Ta rh 不再询问, false)
            Row.alignItems(VerticalAlign.Center);
            // 原版 w(Ta rh 不再询问, false)
            Row.padding({ left: 16, right: 16, top: 8, bottom: 8 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Checkbox.create();
            Checkbox.select(this.permRemember);
            Checkbox.selectedColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Checkbox.onChange((value: boolean) => {
                this.permRemember = value;
            });
        }, Checkbox);
        Checkbox.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777739, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.layoutWeight(1);
            Text.onClick(() => {
                this.permRemember = !this.permRemember;
            });
        }, Text);
        Text.pop();
        // 原版 w(Ta rh 不再询问, false)
        Row.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 原版 P(z 拒绝) 在左、V(f 允许) 在右
            Row.create();
            // 原版 P(z 拒绝) 在左、V(f 允许) 在右
            Row.width('100%');
            // 原版 P(z 拒绝) 在左、V(f 允许) 在右
            Row.margin({ left: 16, right: 16, top: 12 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Blank.create();
        }, Blank);
        Blank.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777738, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                const remember = this.permRemember;
                this.finishGeoDialog(false, remember);
            });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777729, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                const remember = this.permRemember;
                this.finishGeoDialog(true, remember);
            });
        }, Text);
        Text.pop();
        // 原版 P(z 拒绝) 在左、V(f 允许) 在右
        Row.pop();
        Column.pop();
    }
    // 原版 k6.a.f(view)（371-383）方向位：down 时实时查询。
    //   bit1 后退 = V7()（可后退 || 非主页，退到底会关标签仍算有动作）
    //   bit2 前进 = W7()（可前进 || 有最近关闭标签可重开 na.W0）
    // 原版还有「页面横向可滚时方向位=0」的 canScrollHorizontally 闸（k6.a.f:377），
    // ArkWeb 无等价查询接口，不实现（已记入 SwipeNavGesture.ets 差异说明）。
    private directionBits(): number {
        if (!this.settings.swipeSwitchTab) {
            return 0;
        }
        let bits = 0;
        if (this.tabStore.canNavigateBack(this.tab)) {
            bits |= 1;
        }
        if (this.tabStore.canNavigateForward(this.tab)) {
            bits |= 2;
        }
        return bits;
    }
    // 原版 e8/h0.java I()（102-121）：把 SslError 的错误类型映射成位集合。
    // Android 侧 hasError(n) 的 n 与位对应关系见调用处注释；ArkWeb 枚举只有 4 值，
    // 按语义映射：
    //   Untrusted(3)    → bit0 SSL_BIT_UNTRUSTED   (原版 hasError(3))
    //   DateInvalid(2)  → bit1 SSL_BIT_DATE_INVALID(原版 hasError(4))
    //   HostMismatch(1) → bit3 SSL_BIT_ID_MISMATCH (原版 hasError(2))
    //   Invalid(0)      → bit5 SSL_BIT_INVALID     (原版 hasError(5))
    // 原版还有 SSL_EXPIRED(bit2)/SSL_NOTYETVALID(bit4)，ArkWeb 无对应枚举值，
    // 因此这两项在白名单页勾选后不会生效（属平台枚举粒度限制，已记入差异说明）。
    // 取手势触点的屏幕绝对坐标：ArkUI 把 globalX/globalY 放在 GestureEvent.fingerList[i]
    // （component/gesture.d.ts:592 FingerInfo），GestureEvent 本身只有 offsetX/offsetY（相对起点）
    // 与 localX/localY（相对组件）。原版 GestureTouchEvent.l()/k() 用 MotionEvent.getRawX/getRawY，
    // 语义等同 FingerInfo.globalX/globalY。
    // 返回 [x, y]；fingerList 为空（键盘/手柄触发）时退回 0,0，与原版无触点时行为一致。
    // ★ 捏合缩放（Pinch）期间系统会做未处理触摸的补偿分发（CompensateTouchMoveEvent），
    //   此时 fingerList 可能长度>0 但首元素为 undefined；真机日志（2026-11-25）：
    //   Cannot read property globalX of undefined → JS_ERROR 进程退出（闪退）。
    //   故除判空数组外还必须逐元素校验，取到 undefined 即退回 0,0，绝不可直接读属性。
    private gestureGlobalPoint(event: GestureEvent): number[] {
        const fingers = event.fingerList;
        if (fingers !== undefined) {
            for (let i = 0; i < fingers.length; i++) {
                const finger = fingers[i];
                if (finger !== undefined && finger !== null) {
                    try {
                        const globalX = finger.globalX;
                        const globalY = finger.globalY;
                        if (globalX !== undefined && globalY !== undefined) {
                            return [globalX, globalY];
                        }
                    }
                    catch (error) {
                        // 系统补偿触摸事件可能提供失效 FingerInfo，忽略该触点并继续兜底。
                        console.error('read gesture global point failed');
                    }
                }
            }
        }
        return [0, 0];
    }
    private sslBitsOf(error: SslError): number {
        if (error === SslError.Untrusted) {
            return SSL_BIT_UNTRUSTED;
        }
        if (error === SslError.DateInvalid) {
            return SSL_BIT_DATE_INVALID;
        }
        if (error === SslError.HostMismatch) {
            return SSL_BIT_ID_MISMATCH;
        }
        if (error === SslError.Invalid) {
            return SSL_BIT_INVALID;
        }
        return 0;
    }
    // 原版 j()（333-342）/ i()（325-331）的指示层复位：取消动画、alpha=1、
    // translationX=0、隐藏（复位语义已并入 SwipeNavGesture 回调与手势回调，见上）
    // 原版 i6/i0.c(str)：取 URL 路径扩展名（忽略查询串），判断是否 pdf
    private urlPdfExtension(url: string): boolean {
        const queryIndex = url.indexOf('?');
        const path = queryIndex >= 0 ? url.substring(0, queryIndex) : url;
        const dotIndex = path.lastIndexOf('.');
        if (dotIndex < 0 || dotIndex < path.lastIndexOf('/')) {
            return false;
        }
        return path.substring(dotIndex + 1).toLowerCase() === 'pdf';
    }
    // ============ 原版 q4.p.n：页面重定向控制（q4.java:1039-1066）============
    // 原版判断链（逐条对齐，顺序不可调换）：
    //   1. V7()（分享面板已打开）→ 拦。V7() = f9478h1 > 0，f9478h1 是「已发起分享的标签 id」
    //      （q4.java:4996）。本端分享走系统 ShareKit、无此宿主忙态，对应无分支，故略；
    //   2. kVar.a() == 0 → 放行。a() 是 q4.k 的第 2 字段：正常导航为 1，
    //      只有 r4.a.u(str)（r4/d.java:578 的 new k(str, 0, ...)）二次加载为 0——
    //      即「允许一次」之后的这次重放必须无条件通过，这就是原版的放行机制；
    //   3. 当前页或目标非 http(s) → 放行；
    //   4. p8.d1(当前页 url) 为真（该站点已允许重定向）→ 放行；
    //   5. a2.c 同源键相等 → 放行；
    //   6. 否则 → 询问。
    // 原版对「点击跳转」与「服务端 3xx」一视同仁，都以 a()==1 进入本判定；
    // k.d()（手势标志）未参与 n() 的决策，故本端也不按手势短路。
    private shouldAskRedirect(url: string, isMainFrame: boolean): boolean {
        if (!isMainFrame || url === '') {
            return false;
        }
        // 2：「允许一次」的重放放行，取用即消费（等价原版 k.a()==0）
        if (RedirectControl.getInstance().consume(url)) {
            return false;
        }
        // 3：仅 http(s) 参与判定（原版 a2.t）
        if (!isStrictHttp(url) || !isStrictHttp(this.tab.url)) {
            return false;
        }
        // 4：该站点已允许重定向（站点三态覆盖全局）。
        // 注意原版 p8.d1 的查表键是 a2.f(str) = host（含子域、去端口），
        // 不是 a2.c 的注册域；这里必须用 hostOf，不能复用 siteKeyOf。
        if (this.settings.siteRedirectAllowed(hostOf(this.tab.url))) {
            return false;
        }
        // 5：同源键相等 → 放行（原版 strC2.equalsIgnoreCase(strC)）
        const currentKey = siteKeyOf(this.tab.url);
        const targetKey = siteKeyOf(url);
        if (currentKey !== '' && targetKey.toLowerCase() === currentKey.toLowerCase()) {
            return false;
        }
        return true;
    }
    // 原版 q4.java:1056 `if (!q4.this.o1()) return true;`：
    // o1() = Fragment 已 attached（g1()）且非隐藏（!i1()）且视图已附着窗口且可见。
    // 不满足时**拦截但不弹询问**——弹了用户也看不到，且原版随后仍 return true（拦住本次加载）。
    // 本端等价物：该标签就是当前选中标签（非当前标签的 Web 不在前台）。
    private canShowRedirectAsk(): boolean {
        const tabs = this.tabStore.tabs;
        if (this.tabStore.currentIndex >= tabs.length) {
            return false;
        }
        return tabs[this.tabStore.currentIndex].id === this.tab.id;
    }
    // 原版 q4.java:1057-1065：命中询问时弹 Snackbar：
    //   文案 = 目标站点键非空 ? Z0(c7「允许页面重定向到 %s 吗？」) : Y0(c6「允许页面重定向吗？」)
    //   动作 = f13968a1(c8「允许一次」)，点击 → r4.a.u(str)（r4/d.java:561-591）
    private askRedirectNavigation(url: string): void {
        const targetKey = siteKeyOf(url);
        const message = targetKey === ''
            ? this.redirectAskText('orig_redirect_ask', '允许页面重定向吗？')
            : this.redirectAskText('orig_redirect_ask_host', '允许页面重定向到 %s 吗？').replace('%s', targetKey);
        AppStorage.setOrCreate('uia_redirect_request', JSON.stringify({
            'tabId': this.tab.id,
            'url': url,
            'message': message,
            'action': this.redirectAskText('orig_redirect_allow_once', '允许一次')
        }));
        emitter.emit({ eventId: UIA_REDIRECT_EVENT_ID }, { data: {} });
    }
    private redirectAskText(name: string, fallback: string): string {
        const context = this.getUIContext().getHostContext();
        if (context === undefined) {
            return fallback;
        }
        try {
            return context.resourceManager.getStringByNameSync(name);
        }
        catch (error) {
            return fallback;
        }
    }
    // 原版 k6.java:8595：g6.i.h(za.g.class, pdfPath) —— file:// uri 解析为沙箱路径后进查看器
    private openPdfPreview(url: string): void {
        let path = url.substring('file://'.length);
        try {
            path = decodeURIComponent(path);
        }
        catch (error) {
        }
        if (path === '') {
            return;
        }
        this.pdfPreviewPath = path;
        this.pdfPreviewName = this.pdfBaseName(path);
    }
    private closePdfPreview(): void {
        this.pdfPreviewPath = '';
        this.pdfPreviewName = '';
    }
    private pdfBaseName(path: string): string {
        const index = path.lastIndexOf('/');
        if (index >= 0 && index < path.length - 1) {
            return path.substring(index + 1);
        }
        return path;
    }
    private maskAlphaHex(): string {
        const alpha = Math.max(0, Math.min(255, Math.round(this.settings.nightFilter)));
        const h = alpha.toString(16);
        return h.length === 1 ? `0${h}` : h;
    }
    // 原版 e8/i.M()：内部页 100；有站点缩放（ba.b.i(F0)）用站点值否则全局 F0()；
    // liveZoom>0 时为 qb 弹窗拖动实时预览（k6.g.onProgressChanged setTextZoom）
    private textZoomForTab(url: string): number {
        if (this.tab.liveZoom > 0) {
            return this.tab.liveZoom;
        }
        if (!url.startsWith('http')) {
            return 100;
        }
        const host = hostOf(url);
        const siteZoom = this.settings.getSiteFontZoom(host);
        if (siteZoom > 0) {
            return siteZoom;
        }
        return this.settings.textZoom;
    }
    private recordNetworkRequest(url: string, blocked: boolean): void {
        if (!url.startsWith('http://') && !url.startsWith('https://')) {
            return;
        }
        // 原版 na.E0 → 拦截器出口：内部页（file:// 内部 html）与注入 CSS 不进日志
        if (url.endsWith('via_inject_blocker.css')) {
            return;
        }
        const lower = url.toLowerCase();
        const queryIndex = lower.indexOf('?');
        const hashIndex = lower.indexOf('#');
        let endIndex = lower.length;
        if (queryIndex >= 0 && queryIndex < endIndex) {
            endIndex = queryIndex;
        }
        if (hashIndex >= 0 && hashIndex < endIndex) {
            endIndex = hashIndex;
        }
        const path = lower.substring(0, endIndex);
        const dotIndex = path.lastIndexOf('.');
        let resourceType = '';
        if (dotIndex > path.lastIndexOf('/') && dotIndex >= path.lastIndexOf(':') + 3) {
            resourceType = path.substring(dotIndex + 1);
        }
        const mediaTypes: string[] = MEDIA_EXTENSIONS;
        // 原版 d8/c.a：wlr 白名单页（v.qq/youku/iqiyi/mgtv/bilibili/ximalaya/film.qq）
        // 已置 wlr 标记（d8/d.i 于页开始按当前页 URL 设置）时不记录媒体类资源
        const inWlr = RemoteConfig.getInstance().isInWlr(this.tab.url);
        if (inWlr && mediaTypes.indexOf(resourceType) >= 0) {
            return;
        }
        this.tab.networkLogSequence = this.tab.networkLogSequence + 1;
        this.tab.networkLogs.push(new NetworkLogEntry(this.tab.networkLogSequence, url, resourceType, mediaTypes.indexOf(resourceType) >= 0, blocked, Date.now()));
    }
    private sniffMedia(url: string): void {
        if (!this.settings.autoSniffButton) {
            return;
        }
        // 原版 e8/j.o → d8.d.i：页开始按 wlr 白名单（v.qq/youku/iqiyi/mgtv/bilibili/ximalaya/film.qq）
        // 标记本页；d8/c.a：wlr 页跳过媒体类资源记录（cVar.e() && f4593e → return）
        if (RemoteConfig.getInstance().isInWlr(this.tab.url)) {
            return;
        }
        const lower = url.toLowerCase();
        const queryIndex = lower.indexOf('?');
        const path = queryIndex >= 0 ? lower.substring(0, queryIndex) : lower;
        const exts: string[] = ['.mp4', '.m3u8', '.mp3', '.m4a', '.webm', '.flv', '.mov', '.aac', '.ogg', '.mpd'];
        let matched = false;
        for (let i = 0; i < exts.length; i++) {
            if (path.endsWith(exts[i])) {
                matched = true;
                break;
            }
        }
        if (!matched) {
            return;
        }
        if (this.tab.sniffedMedia.indexOf(url) >= 0) {
            return;
        }
        const next: string[] = this.tab.sniffedMedia.slice();
        next.push(url);
        if (next.length > 20) {
            next.splice(0, next.length - 20);
        }
        this.tab.sniffedMedia = next;
    }
    // BFCache 是 ArkWeb 对原版保留 WebView 栈的近似：网页不满足缓存条件或内存不足时仍可能重载。
    private applyBackForwardCache(url: string): void {
        try {
            const options = new webview.BackForwardCacheOptions();
            options.size = this.settings.siteBackReloadAllowed(hostOf(url)) ? 5 : 0;
            options.timeToLive = 600;
            this.tab.controller.setBackForwardCacheOptions(options);
        }
        catch (error) {
            console.error('set back-forward cache options failed');
        }
    }
    private applyAdvancedSettings(): void {
        try {
            webview.WebviewController.setWebDebuggingAccess(this.settings.allowDebugWeb);
        }
        catch (error) {
            console.error('setWebDebuggingAccess failed');
        }
        try {
            this.tab.controller.enableSafeBrowsing(!this.settings.disableSafeBrowsing);
        }
        catch (error) {
            console.error('enableSafeBrowsing failed');
        }
        // 原版 e8/i.java:281-284 按 w9/p.C()（bit16384）调用 setAcceptThirdPartyCookies；
        // Cookie 总开关对应 CookieManager.setAcceptCookie。鸿蒙等价 API：
        // WebCookieManager.putAcceptCookieEnabled / putAcceptThirdPartyCookieEnabled
        try {
            webview.WebCookieManager.putAcceptCookieEnabled(this.settings.cookiesEnabled);
        }
        catch (error) {
            console.error('putAcceptCookieEnabled failed');
        }
        try {
            // 原版语义：cookiesBlockThirdParty=true → 不接受第三方 Cookie
            webview.WebCookieManager.putAcceptThirdPartyCookieEnabled(!this.settings.cookiesBlockThirdParty);
        }
        catch (error) {
            console.error('putAcceptThirdPartyCookieEnabled failed');
        }
    }
    // 原版 p8.w1(str)：站点设定页带 changed&1 返回时——
    //   1. 清掉本 WebView 的站点配置缓存标记（c8/i.f2217e tag 置 null），下次 Q() 重算；
    //   2. L0().s() → 重新应用该站点全部设置；
    //   3. reload() 让新设置立刻生效。
    // ArkWeb 无「站点配置缓存标记」，但 .javaScriptAccess/.imageAccess/.textZoomRatio/.darkMode
    // 等 WebAttribute 均为响应式属性，settings 值变化即触发重建；UA 走 controller 需显式重设，
    // 故此处再调一次 applyUa，最后 reload。
    reloadForSiteConfChange(): void {
        if (this.tab.isHomePage()) {
            return;
        }
        try {
            this.applyUa(this.tab.url);
            this.tab.controller.refresh();
        }
        catch (error) {
            console.error('reload after site conf change failed');
        }
    }
    private lastAppliedUa: string;
    private showJavaScriptConfirm(url: string, message: string, result: JsResult): void {
        const host = hostOf(url);
        const text = host === '' ? message : `${host}\n${message}`;
        showViaConfirm(this.getUIContext(), {
            title: { "id": 16777216, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            message: text,
            autoCancel: false,
            primaryButton: {
                value: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: (): void => {
                    result.handleCancel();
                }
            },
            secondaryButton: {
                value: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: (): void => {
                    result.handleConfirm();
                }
            },
            cancel: (): void => {
                result.handleCancel();
            }
        });
    }
    private openPopupTab(event: OnWindowNewEvent): void {
        const newTab = this.tabStore.openWindowTab();
        try {
            event.handler.setWebController(newTab.controller);
        }
        catch (error) {
            const index = this.tabStore.tabs.findIndex((tab: TabItem): boolean => tab.id === newTab.id);
            if (index >= 0) {
                this.tabStore.closeTab(index);
            }
            this.rejectPopup(event);
            console.error('setWebController for new window failed');
        }
    }
    private askPopupCreation(event: OnWindowNewEvent): void {
        const host = hostOf(this.tab.url);
        const prompt = host === '' ? '允许页面打开弹出窗口吗？' : `允许 ${host} 打开弹出窗口吗？`;
        showViaConfirm(this.getUIContext(), {
            title: { "id": 16777216, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            message: prompt,
            autoCancel: false,
            primaryButton: {
                value: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: (): void => {
                    this.rejectPopup(event);
                }
            },
            secondaryButton: {
                value: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: (): void => {
                    this.openPopupTab(event);
                }
            },
            cancel: (): void => {
                this.rejectPopup(event);
            }
        });
    }
    private rejectPopup(event: OnWindowNewEvent): void {
        try {
            event.handler.setWebController(null as never);
        }
        catch (error) {
            console.error('reject popup controller failed');
        }
    }
    private applyUa(url: string): void {
        const ua = this.settings.uaForHost(hostOf(url));
        if (ua !== null) {
            try {
                this.tab.controller.setCustomUserAgent(ua);
                this.lastAppliedUa = ua;
            }
            catch (error) {
                console.error('setCustomUserAgent failed');
            }
        }
        else if (this.lastAppliedUa !== '') {
            // 原版默认 UA 为系统 WebView 默认：切回默认时恢复
            try {
                this.tab.controller.setCustomUserAgent('');
                this.lastAppliedUa = '';
            }
            catch (error) {
                console.error('reset user agent failed');
            }
        }
    }
    private updateNavState(): void {
        try {
            this.tab.canBack = this.tab.controller.accessBackward();
            this.tab.canForward = this.tab.controller.accessForward();
        }
        catch (error) {
            console.error('access nav state failed');
        }
    }
    private saveHistory(url: string): void {
        if (this.tab.incognito || this.settings.siteIncognitoEnabled(hostOf(url), false) || !url.startsWith('http')) {
            return;
        }
        const title = this.tab.title !== '' ? this.tab.title : url;
        this.db.addHistory(title, url).catch((error: BusinessError) => {
            console.error(`add history failed: ${error.message}`);
        });
        TabStore.getInstance().snapshot(this.settings);
    }
    // 原版 k6.A9（k6.java:3623）统一上下文菜单：str=链接、str2=图片、str3=锚文本。
    // 普通网页（iD==-1）分支：图片 src 非空走图片菜单（10 项），否则链接非空走链接菜单
    private handleContextMenu(event?: OnContextMenuShowEvent): boolean {
        if (event === undefined) {
            return false;
        }
        const link = event.param.getLinkUrl();
        const src = event.param.getSourceUrl();
        if (src !== '') {
            this.showImageMenu(event, link, src);
            return true;
        }
        if (link === '') {
            return false;
        }
        this.showLinkMenu(link);
        return true;
    }
    // 原版 A9 链接分支（普通网页 iD==-1）：后台打开(0)/新标签打开(1)/复制链接(3)/分享(31)。
    // 原版无「打开」「下载链接」项；无标题无正文（w5.k 仅条目列表）。
    // 保留工程 longPressHidden 定制管线过滤条目
    private showLinkMenu(link: string): void {
        const hidden = this.settings.longPressHidden;
        const sheets: SheetInfo[] = [];
        if (hidden.indexOf('open_background') < 0) {
            sheets.push({
                title: '后台打开',
                action: (): void => {
                    this.tabStore.newTabAt(link, true);
                }
            });
        }
        if (hidden.indexOf('open_new_tab') < 0) {
            sheets.push({
                title: '新标签打开',
                action: (): void => {
                    this.tabStore.newTabAt(link, false);
                }
            });
        }
        if (hidden.indexOf('copy_link') < 0) {
            sheets.push({
                title: '复制链接',
                action: (): void => {
                    this.copyLink(link);
                }
            });
        }
        if (hidden.indexOf('share') < 0) {
            sheets.push({
                title: '分享',
                action: (): void => {
                    this.shareLink(link);
                }
            });
        }
        if (sheets.length === 0) {
            return;
        }
        ActionSheet.show({
            // ArkUI ActionSheetOptions 的 title/message 为必填（API 18 起），原版菜单无标题正文
            title: '',
            message: '',
            sheets: sheets
        });
    }
    // 原版 A9 普通网页图片分支（str2 非空）10 项 + 链接 2 项，
    // 项集/顺序/条件/文案 1:1（条件 z11=s||k||l，点击分发见 k6.Q3 k6.java:1984）
    private showImageMenu(event: OnContextMenuShowEvent, link: string, src: string): void {
        const pageUrl = this.tab.url;
        const pageHttp = pageUrl.startsWith('http://') || pageUrl.startsWith('https://');
        // A9 z11 = s(http)||k(data:)||l(file://)（按图片 src 判定）
        const shareable = src.startsWith('http://') || src.startsWith('https://') ||
            src.startsWith('data:') || src.startsWith('file://');
        const selection = event.param.getSelectionText();
        const hidden = this.settings.longPressHidden;
        const sheets: SheetInfo[] = [];
        // (2, b0) 查看图片：Q3 case2 → na.k1 图片地址新标签打开
        sheets.push({
            title: '查看图片',
            action: (): void => {
                this.tabStore.newTabAt(src, false);
            }
        });
        // (38, a1) 下载图片：Q3 case38 → q8 下载管线（mime image/*）
        sheets.push({
            title: '下载图片',
            action: (): void => {
                this.downloadLink(src);
            }
        });
        // v7.5.0 新增（原版 PageImageActions）：复制图片 → 剪贴板 →「已复制图片」。
        // 项序对齐原版 7.5.0 长按菜单（下载图片之后）
        if (hidden.indexOf('copy_image') < 0) {
            sheets.push({
                title: '复制图片',
                action: (): void => {
                    this.copyImage(src);
                }
            });
        }
        // (6, aq) 保存图片：v7.5.0 对齐（用户确认）→ photoAccessHelper 写入系统相册
        sheets.push({
            title: '保存图片',
            action: (): void => {
                this.saveImageToGallery(src);
            }
        });
        if (shareable) {
            // (33, ts) 分享图片：Q3 case33 → hb → Ea(str,1) 系统分享
            sheets.push({
                title: '分享图片',
                action: (): void => {
                    this.shareLink(src);
                }
            });
        }
        if (src.startsWith('http')) {
            // (7, sw) 以图搜图：Q3 case7 → Qa 12 引擎选择弹窗
            sheets.push({
                title: '以图搜图',
                action: (): void => {
                    this.showImageSearchMenu(src);
                }
            });
        }
        if (pageHttp && this.imageAllowedNow()) {
            // (8, ak) 看图模式：Q3 case8 → z8 → y9(db.a)（条件 e1=当前有图）
            sheets.push({
                title: '看图模式',
                action: (): void => {
                    this.openPictureMode();
                }
            });
        }
        // (22, ah) 页面信息：Q3 case22 标题/页面链接/选中链接
        sheets.push({
            title: '页面信息',
            action: (): void => {
                this.showPageInfo(link);
            }
        });
        if (pageHttp && this.settings.siteAdBlockEnabled(hostOf(this.tab.url))) {
            // (23, aa) 标记广告：Q3 case23 → C9() 注入元素选择器（条件 b1=广告拦截开启）
            sheets.push({
                title: '标记广告',
                action: (): void => {
                    try {
                        this.tab.controller.runJavaScript(MARK_AD_INJECT_JS);
                    }
                    catch (error) {
                        console.error('inject mark ad failed');
                    }
                }
            });
        }
        if (selection !== '') {
            // (29, u) 复制链接文本：Q3 case29（原版取 requestFocusNodeHref 锚文本，
            // ArkWeb 无锚文本源，以当前选中文本近似）
            sheets.push({
                title: '复制链接文本',
                action: (): void => {
                    this.copyText(selection);
                }
            });
        }
        if (shareable) {
            // (34, si) 扫描二维码：Q3 case34 → Pa → Ea(str,2) 下载后识码
            sheets.push({
                title: '扫描二维码',
                action: (): void => {
                    this.scanQrFromImage(src);
                }
            });
        }
        if (link !== '') {
            // (3, s) 复制链接 / (31, at) 分享
            sheets.push({
                title: '复制链接',
                action: (): void => {
                    this.copyLink(link);
                }
            });
            sheets.push({
                title: '分享',
                action: (): void => {
                    this.shareLink(link);
                }
            });
        }
        ActionSheet.show({
            // ArkUI ActionSheetOptions 的 title/message 为必填（API 18 起），原版菜单无标题正文
            title: '',
            message: '',
            sheets: sheets
        });
    }
    // 原版 k6.Qa（k6.java:5651）：以图搜图 12 引擎选择（标题 sw），k6.k6 拼 URL 新标签打开
    private showImageSearchMenu(src: string): void {
        let encoded = src;
        try {
            encoded = encodeURIComponent(src);
        }
        catch (error) {
            encoded = src;
        }
        const sheets: SheetInfo[] = [];
        for (let i = 0; i < IMAGE_SEARCH_ENGINES.length; i++) {
            const engine = IMAGE_SEARCH_ENGINES[i];
            const template = engine.template;
            sheets.push({
                title: engine.name,
                action: (): void => {
                    this.tabStore.newTabAt(template + encoded, false);
                }
            });
        }
        ActionSheet.show({
            title: '以图搜图',
            message: '',
            sheets: sheets
        });
    }
    // 原版 c8/db.a：看图模式注入（无图片 alert od「无图片」）
    private openPictureMode(): void {
        try {
            this.tab.controller.runJavaScript(PICTURE_MODE_JS);
        }
        catch (error) {
            console.error('open picture mode failed');
        }
    }
    // 原版 Q3 case22：AlertDialog 标题 ah「页面信息」，正文 标题：/页面链接：/选中链接：
    private showPageInfo(link: string): void {
        showViaConfirm(this.getUIContext(), {
            title: '页面信息',
            message: `标题：${this.tab.title}\n\n页面链接：${this.tab.url}\n\n选中链接：${link}`,
            primaryButton: {
                value: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: () => {
                }
            },
            cancel: () => {
            }
        });
    }
    private copyText(text: string): void {
        const data = pasteboard.createData(pasteboard.MIMETYPE_TEXT_PLAIN, text);
        pasteboard.getSystemPasteboard().setData(data).then(() => {
            this.getUIContext().getPromptAction().showToast({ message: { "id": 16777342, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: 1500 });
        }).catch(() => {
            console.error('copy text failed');
        });
    }
    // 原版 Q3 case34 → Pa → Ea(str,2)：下载图片后识码（k6 t1 911 结果弹窗：确定=当前页打开、复制）。
    // ArkTS：http 拉图落盘 cache → decodeImageFile（系统 detectBarcode 优先，无 ScanKit 时库解码）→ 结果弹窗，用后即删临时文件
    private scanQrFromImage(src: string): void {
        if (!src.startsWith('http')) {
            return;
        }
        const context = this.getUIContext().getHostContext() as common.UIAbilityContext;
        const client = http.createHttp();
        client.request(src, {
            method: http.RequestMethod.GET,
            expectDataType: http.HttpDataType.ARRAY_BUFFER
        }).then((resp: http.HttpResponse) => {
            client.destroy();
            const data = resp.result instanceof ArrayBuffer ? resp.result : new ArrayBuffer(0);
            const path = `${context.cacheDir}/via_qr_image`;
            const file = fileIo.openSync(path, fileIo.OpenMode.READ_WRITE | fileIo.OpenMode.CREATE | fileIo.OpenMode.TRUNC);
            fileIo.writeSync(file.fd, data);
            fileIo.closeSync(file);
            decodeImageFile(path).then((value: string) => {
                try {
                    fileIo.unlinkSync(path);
                }
                catch (error) {
                    console.error('remove qr temp image failed');
                }
                if (value === '') {
                    return;
                }
                showViaConfirm(this.getUIContext(), {
                    title: '提示',
                    message: value,
                    primaryButton: {
                        value: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                        action: () => {
                            this.tabStore.navigate(value);
                        }
                    },
                    secondaryButton: {
                        value: { "id": 16777344, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                        action: () => {
                            this.copyText(value);
                        }
                    },
                    cancel: () => {
                    }
                });
            }).catch(() => {
                try {
                    fileIo.unlinkSync(path);
                }
                catch (error) {
                    console.error('remove qr temp image failed');
                }
                console.error('decode qr image failed');
            });
        }).catch(() => {
            client.destroy();
            console.error('fetch qr image failed');
        });
    }
    private copyLink(link: string): void {
        const data = pasteboard.createData(pasteboard.MIMETYPE_TEXT_PLAIN, link);
        pasteboard.getSystemPasteboard().setData(data).then(() => {
            this.getUIContext().getPromptAction().showToast({ message: { "id": 16777453, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: 1500 });
        }).catch(() => {
            console.error('copy link failed');
        });
    }
    private downloadLink(link: string): void {
        // 原版下载链接与网页下载同走确认弹层（mark/via/download/m.java）
        const pageUa = this.settings.uaForHost(hostOf(this.tab.url)) ?? '';
        DownloadCoordinator.getInstance().requestUrlDownload(link, this.tab.url, pageUa);
    }
    private shareLink(link: string): void {
        const shareData: systemShare.SharedData = new systemShare.SharedData({
            utd: utd.UniformDataType.HYPERLINK,
            content: link,
            title: link,
            description: link
        });
        const controller: systemShare.ShareController = new systemShare.ShareController(shareData);
        const context = this.getUIContext().getHostContext() as common.UIAbilityContext;
        controller.show(context, {
            selectionMode: systemShare.SelectionMode.SINGLE,
            previewMode: systemShare.SharePreviewMode.DETAIL
        }).catch(() => {
            console.error('share link failed');
        });
    }
    // v7.5.0 新增（原版 PageImageActions）：复制图片到剪贴板 →「已复制图片」toast
    private copyImage(src: string): void {
        const context = this.getUIContext().getHostContext() as common.UIAbilityContext;
        let ua = '';
        try {
            ua = this.tab.controller.getUserAgent();
        }
        catch (error) {
        }
        copyImageToPasteboard(src, this.tab.url, ua).then((ok: boolean) => {
            this.getUIContext().getPromptAction().showToast({
                message: ok ? { "id": 16777434, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777435, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                duration: 1500
            });
        }).catch(() => {
        });
    }
    // v7.5.0 对齐（用户确认）：保存图片写入系统相册（photoAccessHelper + WRITE_IMAGEVIDEO）
    private saveImageToGallery(src: string): void {
        const context = this.getUIContext().getHostContext() as common.UIAbilityContext;
        let ua = '';
        try {
            ua = this.tab.controller.getUserAgent();
        }
        catch (error) {
        }
        const name = this.fileNameFromUrl(src);
        ensureImageVideoPermission(context).then((granted: boolean) => {
            if (!granted) {
                this.getUIContext().getPromptAction().showToast({
                    message: { "id": 16777439, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: 2000
                });
                return;
            }
            saveImageToGallery(context, src, this.tab.url, ua, name).then((ok: boolean) => {
                this.getUIContext().getPromptAction().showToast({
                    message: ok ? { "id": 16777440, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777439, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                    duration: 1500
                });
            }).catch(() => {
            });
        }).catch(() => {
        });
    }
    // m5 引擎同名逻辑：从 URL 提取文件名（复制/保存用）
    private fileNameFromUrl(url: string): string {
        const queryStart = url.indexOf('?');
        const base = queryStart >= 0 ? url.substring(0, queryStart) : url;
        const slash = base.lastIndexOf('/');
        let name = slash >= 0 ? base.substring(slash + 1) : '';
        name = name.replace(/[\\/:*?"<>|]/g, '_');
        if (name.length > 60) {
            name = name.substring(name.length - 60);
        }
        if (name === '') {
            return `img_${Date.now()}`;
        }
        return name;
    }
    // 原版 na.E0()：元素隐藏 CSS（via_inject_blocker.css）
    // 原版 k6.Ja(i10=1):4573：b1(url) 命中 wlb 白名单（youku/iqiyi/mgtv/qq）时
    // 跳过 m8.b.b（via_inject_blocker.css 注入豁免），视频站不被元素隐藏 CSS 干扰
    private injectBlockerCss(pageUrl: string): void {
        if (RemoteConfig.getInstance().isInWlb(pageUrl)) {
            return;
        }
        const script = this.adBlocker.cssInjectScript(pageUrl);
        if (script === '') {
            return;
        }
        try {
            this.tab.controller.runJavaScript(script);
        }
        catch (error) {
            console.error('inject blocker css failed');
        }
    }
    // 原版 k6:4612-4614（onPageFinished 脚本注入段）：uifont 非空注入 ta.a，路径 "/"+字体名
    private injectCustomFont(): void {
        if (this.settings.uiFont === '') {
            return;
        }
        const js = CUSTOM_FONT_JS.replace('__PATH__', `/${this.settings.uiFont}`);
        this.tab.controller.runJavaScript(js).catch(() => {
            console.error('inject custom font failed');
        });
    }
    // 原版 na.E0:707-711 + s9/d.f：请求 URL 以 URL 编码后的字体名结尾（i6.u.b）→ 回源 fonts 目录，
    // 头 Cache-Control immutable / ACAO * / Content-Type（mime 按扩展名，默认 font/ttf）
    private interceptFont(requestUrl: string): WebResourceResponse | null {
        const fontName = this.settings.uiFont;
        if (fontName === '') {
            return null;
        }
        let encoded = '';
        try {
            encoded = encodeURIComponent(fontName);
        }
        catch (error) {
            encoded = fontName;
        }
        if (!requestUrl.endsWith(encoded)) {
            return null;
        }
        const context = getContext(this) as common.Context;
        const bytes = FontStore.getInstance().readBytes(context, fontName);
        if (bytes === null) {
            return null;
        }
        const mime = FontStore.getInstance().mimeOf(fontName);
        const response = new WebResourceResponse();
        response.setResponseCode(200);
        response.setReasonMessage('OK');
        response.setResponseMimeType(mime);
        response.setResponseEncoding('UTF-8');
        response.setResponseData(bytes);
        response.setResponseHeader([
            { headerKey: 'Cache-Control', headerValue: 'immutable' },
            { headerKey: 'Access-Control-Allow-Origin', headerValue: '*' },
            { headerKey: 'Content-Type', headerValue: mime }
        ]);
        return response;
    }
    // 原版 c0.q + 自动阅读（c0.g/w.i state 5 时自动进入）：
    // 页面加载完成后注入 Readability + isProbablyReaderable，自动开启场景下检查状态
    private prepareReader(): void {
        if (this.tab.incognito || this.tab.isHomePage() || !this.tab.url.startsWith('http')) {
            return;
        }
        if (!Reader.isScriptableUrl(this.tab.url)) {
            return;
        }
        Reader.injectReaderScripts(this.tab).then(() => {
            if (!this.settings.readerAuto) {
                return;
            }
            // 原版 w.i state 5：用户已确认自动进入（localStorage.__via_reader_enabled__）
            return Reader.checkState(this.tab).then((state: number) => {
                if (state === 5) {
                    // 原版 Q4 state 5 → B8()：wld 命中 → g6.n.q(O1)「不支持该网站」，不进入阅读
                    if (RemoteConfig.getInstance().isInWld(this.tab.url)) {
                        this.getUIContext().getPromptAction().showToast({
                            message: { "id": 16777820, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            duration: 1500
                        });
                        return false;
                    }
                    // 原版 B8 → c0.j → R4 state0 → T7()：进阅读后 d8.g.f(url,color) + Nb(color)
                    // （k6.java:2229-2231），配色联动经 onPageThemeColor 回调宿主统一处理
                    const themeColor = READER_THEME_COLORS[this.settings.readerTheme];
                    return Reader.enterReader(this.tab, themeColor, this.settings.readerFontSize, this.settings.readerCustomCss).then((ok: boolean) => {
                        if (ok) {
                            const effective = themeColor === 0 ? '#FFFFFF' :
                                `#${(themeColor & 0xFFFFFF).toString(16).padStart(6, '0')}`;
                            ThemeColorCache.getInstance().put(this.tab.url, effective);
                            this.tab.themeColor = effective;
                            this.onPageThemeColor();
                        }
                        return ok;
                    });
                }
                return false;
            });
        }).catch(() => {
            console.error('auto reader failed');
        });
    }
    private expandFullText(): void {
        // 原版 k6:5262/7538：!r9.g.a().e(url)——wls 白名单（v.qq.com/film.qq.com）豁免，不自动展开
        if (!this.settings.autoExpandFullText || this.tab.incognito || this.tab.isHomePage() ||
            RemoteConfig.getInstance().isInWls(this.tab.url)) {
            return;
        }
        const js = '(function(){var k=/(展开全文|阅读全文|查看全文|显示全文|展开剩余|show more|read more|view more)/i;if(k.test(document.body?document.body.innerText:"")){var els=document.querySelectorAll("button,a,div,span,p");for(var i=0;i<els.length;i++){var t=(els[i].innerText||"").trim();if(t&&t.length<=10&&k.test(t)){els[i].click();break}}}})()';
        this.tab.controller.runJavaScript(js).catch(() => {
        });
    }
    // 原版 k6.Nb()：网页 meta theme-color 决定工具栏/地址栏/系统栏配色（颜色模式开关控制）。
    // 探得色值写入 d8.g 等价缓存（ThemeColorCache），重访同站时 onPageBegin 命中即上屏。
    // view-source: 前缀与原版 i6.i0.u() 一致跳过（k0.H）。
    private syncThemeColor(): void {
        if (this.tab.isHomePage()) {
            this.tab.themeColor = '';
            this.onPageThemeColor();
            return;
        }
        if (this.tab.url.substring(0, 12).toLowerCase() === 'view-source:') {
            return;
        }
        const js = '(function(){var m=document.querySelector("meta[name=theme-color]");' +
            'return (m&&m.content)?m.content:"";})()';
        this.tab.controller.runJavaScript(js).then((result: string) => {
            const raw = typeof result === 'string' ? result.trim() : '';
            this.tab.themeColor = raw;
            if (raw !== '') {
                // 原版 k0.G：normalize 后落缓存（k0.H 内 d8.g.f(url, 0) 同位）
                ThemeColorCache.getInstance().put(this.tab.url, raw);
            }
            this.onPageThemeColor();
        }).catch(() => {
            this.tab.themeColor = '';
            this.onPageThemeColor();
        });
    }
    // 原版 c8/ra.a/b/c 的网页 Clipboard API 补丁。平台没有宿主级剪贴板读写授权钩子，
    // 因此该脚本只影响网页写入 API 和 copy 事件；原生选择菜单/宿主 pasteboard 不受它控制。
    private clipboardGuardJs(host: string): string {
        const mode = this.settings.siteClipboardMode(host);
        if (mode === 2) {
            return '(function(){if(window.__uia_clip_deny__)return;window.__uia_clip_deny__=!0;' +
                'var permit=false,R=function(){return Promise.reject(new DOMException("NotAllowedError","NotAllowedError"))};' +
                'try{var n=navigator,c=n.clipboard;if(c){["writeText","write"].forEach(function(k){' +
                'var f=c[k];if(typeof f!=="function")return;c[k]=function(v){if(!permit)return R();' +
                'permit=false;return f.call(c,v)}})}else{' +
                'Object.defineProperty(n,"clipboard",{value:{writeText:R,write:R},configurable:!0})}}catch(e){}' +
                'document.addEventListener("contextmenu",function(){permit=true},{passive:!0});' +
                'document.addEventListener("mousedown",function(){permit=false},{passive:!0});' +
                'document.addEventListener("copy",function(e){if(permit){permit=false;return}' +
                'e.preventDefault();e.stopImmediatePropagation()},{capture:!0,passive:!1});})();';
        }
        if (mode === 3) {
            // ArkWeb 的 confirm 回调返回 true 后由宿主调用 JsResult，写入仍交给原生 Clipboard API。
            const promptMessage = JSON.stringify(`是否从 ${host} 复制文本？`);
            return '(function(){if(window.__uia_clip_ask__)return;window.__uia_clip_ask__=!0;' +
                'var M=' + promptMessage + ',inside=false,permit=false,deny=function(){return Promise.reject(new DOMException("NotAllowedError","NotAllowedError"))};' +
                'var ask=function(){if(permit){permit=false;return true}return window.confirm(M)};' +
                'var wrap=function(c,name){var original=c[name];if(typeof original!=="function")return;' +
                'c[name]=function(v){if(!ask())return deny();inside=true;' +
                'try{return original.call(c,v)}finally{inside=false}}};' +
                'try{var c=navigator.clipboard;if(c){wrap(c,"writeText");wrap(c,"write")}}catch(e){}' +
                'document.addEventListener("contextmenu",function(){permit=true},{passive:!0});' +
                'document.addEventListener("mousedown",function(){permit=false},{passive:!0});' +
                'document.addEventListener("copy",function(e){if(!inside&&!ask()){' +
                'e.preventDefault();e.stopImmediatePropagation()}},{capture:!0,passive:!1})})();';
        }
        // 原版 ra.c：仅当引擎没有 navigator.clipboard 时安装 execCommand 兼容实现
        return '(function(){if(navigator&&"clipboard"in navigator&&navigator.clipboard)return;' +
            'if(window.__uia_clip_allow__)return;window.__uia_clip_allow__=!0;' +
            'var e=function(t){return new Promise(function(ok,no){try{if(!document.hasFocus())' +
            'return no(new Error("Document not focused"));var a=document.createElement("textarea");' +
            'a.value=t;Object.assign(a.style,{position:"fixed",top:0,left:0,width:"1px",height:"1px",opacity:0});' +
            'document.body.appendChild(a);a.select();var r=document.execCommand("copy");' +
            'document.body.removeChild(a);r?ok():no(new Error("execCommand failed"))}catch(x){no(x)}})};' +
            'var c={writeText:e,write:function(v){var a=Array.isArray(v)?v:[v];' +
            'return Promise.all(a.flatMap(function(x){return(x.types||[]).indexOf("text/plain")>=0?' +
            '[x.getType("text/plain").then(function(y){return y.text()})]:[]})).then(function(a){return e(a.join("\\n"))})}};' +
            'try{Object.defineProperty(navigator,"clipboard",{value:c,configurable:!0})}catch(x){navigator.clipboard=c}})();';
    }
    // 隐私设置注入脚本：defineProperty 只读属性，页面脚本无法读取真实值或提前缓存。
    // documentStart（API 15+）在文档根元素创建后、页面任何脚本执行前注入；
    // onPageEnd 兜底再执行一次，覆盖设置变更后已打开页面的补生效场景
    private buildPrivacyScript(url: string): string {
        let js = '';
        // 原版 k6.Ja（k6.java:4598-4612）顺序：vibrate 屏蔽 → 剪贴板 → DNT/GPC
        if (!this.settings.vibrateEnabled) {
            // 原版 c8.k6.Ja：`via-fake-vibrate` —— navigator.vibrate 直接返回 true 吞掉振动
            js += 'try{if(!window["via-fake-vibrate"]){window["via-fake-vibrate"]=!0;' +
                'window.navigator.vibrate=function(){return!0}}}catch(e){}';
        }
        const clip = url.startsWith('http') ? this.clipboardGuardJs(hostOf(url)) : '';
        js += clip;
        if (this.settings.doNotTrack) {
            js += 'try{Object.defineProperty(navigator,"doNotTrack",{get:function(){return "1";},configurable:true});}catch(e){}';
        }
        if (this.settings.doNotSell) {
            js += 'try{Object.defineProperty(navigator,"globalPrivacyControl",{get:function(){return true;},configurable:true});}catch(e){}';
        }
        if (this.settings.disableWebRtc) {
            js += 'try{window.RTCPeerConnection=undefined;window.webkitRTCPeerConnection=undefined;'
                + 'if(navigator.mediaDevices){navigator.mediaDevices.getUserMedia=function(){return Promise.reject(new Error("disabled"))}}}catch(e){}';
        }
        // 原版 c8/kc.b（k6.Ja runAt=1：w9.p bit 524288 forceZoom 时注入）
        if (this.settings.forceZoom) {
            js += '(function(){var b=document.querySelector("meta[name=viewport]");if(b){for(var d=b.getAttribute("content").split(","),e=[],c=0;c<d.length;c++){var a=d[c].trim();(a.startsWith("width")||a.startsWith("initial-scale")||a.startsWith("minimum-scale"))&&e.push(a)}b.setAttribute("content",e.join(",").trim())}})();';
        }
        return js;
    }
    private refreshPrivacyScripts(url: string): void {
        // 桥 JS（i6/s M()）始终在文档开始注入，隐私脚本按需拼接
        const script = this.buildPrivacyScript(url) + USER_SCRIPT_BRIDGE_JS;
        this.privacyScripts = [{ script: script, scriptRules: ['*'] }];
    }
    // 隐私设置注入：JS 层暴露 DNT/GPC 并屏蔽 WebRTC（引擎级开关 ArkWeb 未提供），
    // 请求级的 DNT/Sec-GPC 头需 WebSchemeHandler 全量代理，涉及网络栈接管另行决策
    private injectPrivacy(url: string): void {
        if (url.startsWith('http') === false) {
            return;
        }
        const js = this.buildPrivacyScript(url);
        if (js !== '') {
            this.tab.controller.runJavaScript(js).catch(() => {
            });
        }
    }
    // 请求头代理（实验性，settings.privacyProxy 开关默认关闭）：
    // 拦截 http/https 请求由应用侧转发并附加 DNT/Sec-GPC 头，服务器可感知。
    // 代价：全量流量走应用网络栈，Cookie 与内核不互通（登录态可能受影响）、POST 体不透传、
    // Range/流式场景降级，性能开销大。注册一次、回调内按开关动态放行，无需重建 Web
    private setupSchemeHandler(): void {
        try {
            this.schemeHandler.onRequestStart((request: webview.WebSchemeHandlerRequest, resourceHandler: webview.WebResourceHandler): boolean => {
                if (!this.settings.privacyProxy || (!this.settings.doNotTrack && !this.settings.doNotSell)) {
                    return false;
                }
                this.proxyRequest(request, resourceHandler);
                return true;
            });
            this.tab.controller.setWebSchemeHandler('http', this.schemeHandler);
            this.tab.controller.setWebSchemeHandler('https', this.schemeHandler);
        }
        catch (error) {
            console.error('setup scheme handler failed');
        }
    }
    private proxyRequest(request: webview.WebSchemeHandlerRequest, resourceHandler: webview.WebResourceHandler): void {
        const httpRequest = http.createHttp();
        const header: Record<string, string> = {};
        if (this.settings.doNotTrack) {
            header['DNT'] = '1';
        }
        if (this.settings.doNotSell) {
            header['Sec-GPC'] = '1';
        }
        const originHeaders = request.getHeader();
        for (let i = 0; i < originHeaders.length; i++) {
            const key = originHeaders[i].headerKey;
            if (key !== 'DNT' && key !== 'Sec-GPC') {
                header[key] = originHeaders[i].headerValue;
            }
        }
        const options: http.HttpRequestOptions = {
            method: this.toHttpMethod(request.getRequestMethod()),
            header: header,
            expectDataType: http.HttpDataType.ARRAY_BUFFER,
            usingCache: false
        };
        httpRequest.request(request.getRequestUrl(), options).then((resp: http.HttpResponse) => {
            // 该请求已被 SchemeHandler 接管，onInterceptRequest 不会回调，此处补记保证日志完整
            this.recordNetworkRequest(request.getRequestUrl(), false);
            this.deliverProxyResponse(resp, resourceHandler);
        }).catch(() => {
            try {
                resourceHandler.didFail(WebNetErrorList.ERR_FAILED);
            }
            catch (error) {
                console.error('didFail failed');
            }
        }).finally(() => {
            httpRequest.destroy();
        });
    }
    private toHttpMethod(method: string): http.RequestMethod {
        if (method === 'POST') {
            return http.RequestMethod.POST;
        }
        if (method === 'PUT') {
            return http.RequestMethod.PUT;
        }
        if (method === 'DELETE') {
            return http.RequestMethod.DELETE;
        }
        if (method === 'HEAD') {
            return http.RequestMethod.HEAD;
        }
        return http.RequestMethod.GET;
    }
    private deliverProxyResponse(resp: http.HttpResponse, resourceHandler: webview.WebResourceHandler): void {
        const response = new webview.WebSchemeHandlerResponse();
        response.setStatus(resp.responseCode);
        response.setStatusText('OK');
        response.setNetErrorCode(WebNetErrorList.NET_OK);
        response.setMimeType(this.responseMime(resp.header));
        const headers = resp.header as Record<string, string>;
        for (const key of Object.keys(headers)) {
            if (key.toLowerCase() !== 'content-length' && key.toLowerCase() !== 'transfer-encoding'
                && key.toLowerCase() !== 'content-encoding') {
                response.setHeaderByName(key, headers[key], true);
            }
        }
        const body = resp.result instanceof ArrayBuffer ? resp.result : new ArrayBuffer(0);
        try {
            resourceHandler.didReceiveResponse(response);
            resourceHandler.didReceiveResponseBody(body);
            resourceHandler.didFinish();
        }
        catch (error) {
            console.error('deliver proxy response failed');
        }
    }
    private responseMime(header: Object): string {
        const headers = header as Record<string, string>;
        const contentType = headers['content-type'] ?? headers['Content-Type'] ?? '';
        const mime = contentType.split(';')[0].trim();
        return mime !== '' ? mime : 'text/html';
    }
    // k6:1487-1512：window.via.postMessage 分发（101=注入用户脚本；108=翻译脚本被 CSP 拦截 → 弹翻译菜单）
    private onViaMessage(msg: string): void {
        try {
            const parsed = JSON.parse(msg) as ScriptRunMsg;
            if (parsed.action === 101) {
                this.runUserScripts(parsed.runAt, parsed.from, parsed.top !== false);
            }
            else if (parsed.action === 108) {
                // v7.5.0 对齐（原版 q4 case108 → D9）：CSP 拦截回落 → 百度/谷歌跳转菜单
                openTranslateMenu();
            }
            else if (parsed.action === 120) {
                // v7.5.0 对齐（原版 q9 分片回传）：blob 下载 chunk/end/error
                BlobDownloader.getInstance().onPageMessage(this.tab.id, msg);
            }
            else if (parsed.action === 121) {
                // v7.5.0 新增（原版 FreeSelectController action 111）：自由复制选中文本回传
                if (typeof parsed.text === 'string' && parsed.text !== '') {
                    FreeSelectState.getInstance().open(parsed.text);
                }
            }
        }
        catch (error) {
        }
    }
    // n5/a.b() 1:1：非空非 file:// 才执行；runAt 1/2 时脚本站 host 注入假 Tampermonkey；
    // 每脚本 wrap = (b() & 1) == 0 即 !script.unwrap，code 非空门，
    // 拼接顺序 = [wrap头] + 沙盒(脚本id, secret, grant) + 各 require 内容 + '\n\n' + code + [wrap尾]；
    // v7.5.0 对齐：@noframes 脚本仅在顶层页面执行（isTop=false 即 iframe 上下文时跳过）
    private runUserScripts(runAt: number, from: string, isTop: boolean): void {
        if (from === '' || from.startsWith('file://')) {
            return;
        }
        if (runAt === 1 || runAt === 2) {
            const scriptSiteHost = this.urlAuthority(from);
            if (scriptSiteHost.indexOf('greasyfork.org') >= 0 || scriptSiteHost.indexOf('userscript.zone') >= 0 ||
                scriptSiteHost.indexOf('openuserjs.org') >= 0 || scriptSiteHost.indexOf('sleazyfork.org') >= 0) {
                this.tab.controller.runJavaScript(gmFakeTampermonkeyJs(gmSecret())).catch(() => {
                });
            }
        }
        const scripts = this.settings.userScripts;
        for (let i = 0; i < scripts.length; i++) {
            const script = scripts[i];
            if (!script.enabled || (script.runAt & runAt) === 0) {
                continue;
            }
            if (script.noframes && !isTop) {
                continue;
            }
            let matched = false;
            const includes = parseJsonArray(script.includes);
            for (let j = 0; j < includes.length; j++) {
                if (globMatches(includes[j], from)) {
                    matched = true;
                    break;
                }
            }
            if (!matched) {
                continue;
            }
            const excludes = parseJsonArray(script.excludes);
            let excluded = false;
            for (let j = 0; j < excludes.length; j++) {
                if (globMatches(excludes[j], from)) {
                    excluded = true;
                    break;
                }
            }
            if (excluded) {
                continue;
            }
            if (script.code === '') {
                continue;
            }
            const wrap = !script.unwrap;
            let code = wrap ? '(function(){\n' : '';
            code += gmSandboxJs(String(script.id), gmSecret(), script.grantBits);
            const requires = parseJsonArray(script.requires);
            for (let j = 0; j < requires.length; j++) {
                code += GmRequireStore.getInstance().readCached(requires[j]);
                code += '\n\n';
            }
            code += script.code;
            if (wrap) {
                code += '\n})();';
            }
            this.tab.controller.runJavaScript(code).catch((error: BusinessError) => {
                console.error(`run user script failed: ${error.message}`);
            });
        }
    }
    // n5/a.e()：取 URL 的 host:port（小写），非网络 URL 返回空串
    private urlAuthority(url: string): string {
        const schemeIndex = url.indexOf('://');
        if (schemeIndex < 0) {
            return '';
        }
        const start = schemeIndex + 3;
        let end = url.indexOf('/', start);
        if (end < 0) {
            end = url.length;
        }
        return url.substring(start, end).toLowerCase();
    }
    private blockPageText(key: string): string {
        try {
            const context = this.getUIContext().getHostContext() as common.UIAbilityContext;
            const id = context.resourceManager.getStringByNameSync(key);
            return id;
        }
        catch (error) {
            return key;
        }
    }
    public updateStateVars(params) {
        if (params === undefined) {
            return;
        }
        if ("tab" in params) {
            this.updateParam("tab", params.tab);
        }
        if ("onPcKey" in params) {
            this.updateParam("onPcKey", params.onPcKey);
        }
        if ("onPageSettle" in params) {
            this.updateParam("onPageSettle", params.onPageSettle);
        }
        if ("onPageThemeColor" in params) {
            this.updateParam("onPageThemeColor", params.onPageThemeColor);
        }
        if ("onAutoHideTouch" in params) {
            this.updateParam("onAutoHideTouch", params.onAutoHideTouch);
        }
    }
    rerender() {
        this.updateDirtyElements();
    }
}
