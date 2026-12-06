if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import i18n from "@ohos:i18n";
import { showViaConfirm } from "@normalized:N&&&entry/src/main/ets/components/ViaConfirmDialog&";
import type common from "@ohos:app.ability.common";
import type Want from "@ohos:app.ability.Want";
import print from "@ohos:print";
import type { BusinessError } from "@ohos:base";
import emitter from "@ohos:events.emitter";
import productViewManager from "@hms:core.appgalleryservice.productViewManager";
import fileIo from "@ohos:file.fs";
import webview from "@ohos:web.webview";
import http from "@ohos:net.http";
import type window from "@ohos:window";
import display from "@ohos:display";
import { AppSettings, applyOrientationSetting, UA_MODE_DEFAULT } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { TabStore } from "@normalized:N&&&entry/src/main/ets/common/TabStore&";
import { BrowserDb } from "@normalized:N&&&entry/src/main/ets/common/Database&";
import { hostOf } from "@normalized:N&&&entry/src/main/ets/common/SearchEngines&";
import { ScanOutcome, canUseSystemScanner, resolveScanTarget, scanWithSystem } from "@normalized:N&&&entry/src/main/ets/common/ScanLauncher&";
import type { ScanAttempt } from "@normalized:N&&&entry/src/main/ets/common/ScanLauncher&";
import { RemoteConfig } from "@normalized:N&&&entry/src/main/ets/common/RemoteConfig&";
import { scriptPatternMatches } from "@normalized:N&&&entry/src/main/ets/common/ScriptMatch&";
import { isMenuId, MENU_DEFAULT_ORDER, menuIcon, menuLabel, menuSkinIconName } from "@normalized:N&&&entry/src/main/ets/common/MenuItems&";
import type { CustomUaEntry } from '../common/UaTable';
import { ViaIcon } from "@normalized:N&&&entry/src/main/ets/components/ViaIcon&";
import { ZoomSlider } from "@normalized:N&&&entry/src/main/ets/components/ZoomSlider&";
import { triggerTranslateEngine } from "@normalized:N&&&entry/src/main/ets/components/TranslateMenu&";
import { computeDialogWidthVp } from "@normalized:N&&&entry/src/main/ets/components/ViaDialogCard&";
import { UiInsets, applyStatusBarVisible } from "@normalized:N&&&entry/src/main/ets/common/Immersive&";
import { UiaDialogButton } from "@normalized:N&&&entry/src/main/ets/components/UiaDialogButton&";
import { dialogTransition, menuTransition, menuTransitionTop, dimTransition } from "@normalized:N&&&entry/src/main/ets/common/Transitions&";
import { ViewSource } from "@normalized:N&&&entry/src/main/ets/common/ViewSource&";
import { TAB_BOUNCE_EVENT_ID } from "@normalized:N&&&entry/src/main/ets/components/Toolbar&";
import { clearAllCache } from "@normalized:N&&&entry/src/main/ets/common/DiskCleaner&";
import { pruneScriptCaches } from "@normalized:N&&&entry/src/main/ets/common/GmRuntime&";
// 「浏览器标识」弹窗选项：文案与原版录屏逐字一致
class UaChoice {
    key: string;
    label: string;
    constructor(key: string, label: string) {
        this.key = key;
        this.label = label;
    }
}
const UA_CHOICES: UaChoice[] = [
    new UaChoice('default', '默认'),
    new UaChoice('android_phone', 'Android (手机)'),
    new UaChoice('android_tablet', 'Android (平板)'),
    new UaChoice('win_chrome', 'Windows (Chrome)'),
    new UaChoice('win_ie11', 'Windows (IE 11)'),
    new UaChoice('mac', 'macOS'),
    new UaChoice('iphone', 'iPhone'),
    new UaChoice('ipad', 'iPad'),
    new UaChoice('symbian', '塞班 (Symbian)')
];
// 原版 z8/h0.e + cleardata2：清除数据项（显示顺序与 array c 一致，鸿蒙已移除「表单数据」）
const CLEAR_DATA_ITEMS: string[] = [
    '缓存',
    '历史',
    '关闭的标签页',
    '网页存储',
    'Cookies (登录状态)',
    '应用缓存'
];
// 各项对应 cleardata2 位：缓存1|历史4|关闭的标签页64|网页存储8|Cookies16|应用缓存32（表单数据位2仅保留存储语义）
const CLEAR_DATA_BITS: number[] = [1, 4, 64, 8, 16, 32];
// 原版 h2.java：举报网站上报接口与鉴权（Bearer Token 与 7.4.0 抓包一致）
const REPORT_ENDPOINT: string = 'https://ra.viayoo.com/report_abuse';
const REPORT_TOKEN: string = 'Bearer tk_o4s4ghe1tqu60mj0ljy5im762ebrr';
// 原版 C9「标记广告」：注入元素选择器，点击广告元素后经 console 通道
// （TabWeb.onConsole）回传资源域名，加入自定义拦截规则并刷新。
// 图片长按菜单「标记广告」项（k6.Q3 case23 → C9()）复用同一注入脚本
export const MARK_AD_INJECT_JS: string = `(function(){if(window.__uia_mark_ad__){return;}`
    + `window.__uia_mark_ad__=true;var prev=null;`
    + `function host(u){try{var h=new URL(u,location.href).hostname;return h&&h!==location.hostname?h:'';}catch(e){return '';}}`
    + `function findUrl(el){var c=[el.getAttribute('src'),el.getAttribute('data-src'),el.getAttribute('href')];`
    + `var bg=getComputedStyle(el).backgroundImage;if(bg&&bg.indexOf('url(')>=0){c.push(bg.replace(/^.*url\\(["']?/,'').replace(/["']?\\).*$/,''));}`
    + `var img=el.querySelector('img[src],img[data-src]');if(img){c.push(img.getAttribute('src'));c.push(img.getAttribute('data-src'));}`
    + `for(var i=0;i<c.length;i++){if(c[i]){var h=host(c[i]);if(h){return h;}}}return '';}`
    + `document.addEventListener('click',function(e){e.preventDefault();e.stopPropagation();`
    + `if(prev){prev.style.outline='';}prev=e.target;prev.style.outline='2px solid #f00';`
    + `var h=findUrl(prev);if(h){console.log('uia_mark_ad:'+h);}},true);})();`;
export class MenuSheet extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.onClose = "onClose" in params ? params.onClose : () => { };
        this.onOpenHarmonyScan = "onOpenHarmonyScan" in params ? params.onOpenHarmonyScan : () => { };
        this.onOpenPage = "onOpenPage" in params ? params.onOpenPage : (page: string) => { };
        this.onOpenUrlInNewTab = "onOpenUrlInNewTab" in params ? params.onOpenUrlInNewTab : (url: string) => { };
        this.onOpenBookmarkDialog = "onOpenBookmarkDialog" in params ? params.onOpenBookmarkDialog : () => { };
        this.onFindInPage = "onFindInPage" in params ? params.onFindInPage : () => { };
        this.onFreeSelect = "onFreeSelect" in params ? params.onFreeSelect : () => { };
        this.onShare = "onShare" in params ? params.onShare : () => { };
        this.onSavePage = "onSavePage" in params ? params.onSavePage : () => { };
        this.onOpenMedia = "onOpenMedia" in params ? params.onOpenMedia : (_urls: string[]) => { };
        this.onOpenAi = "onOpenAi" in params ? params.onOpenAi : () => { };
        this.onOpenReader = "onOpenReader" in params ? params.onOpenReader : () => { };
        this.onReadAloud = "onReadAloud" in params ? params.onReadAloud : () => { };
        this.settings = AppSettings.getInstance();
        this.tabStore = TabStore.getInstance();
        this.pageIndex = 0;
        this.showUaDialog = false;
        this.showClearDataDialog = false;
        this.clearDataSelection = [true, true, false, false, false, false];
        this.showImageModeDialog = false;
        this.showDlManagerDialog = false;
        this.showReportDialog = false;
        this.showOrientationDialog = false;
        this.showAddHomeFavDialog = false;
        this.showAddBookmarkDialog = false;
        this.reportFlag1 = false;
        this.reportFlag2 = false;
        this.reportFlag3 = false;
        this.reportRemarks = '';
        this.addHomeFavTitle = '';
        this.addHomeFavUrl = '';
        this.addBookmarkTitle = '';
        this.addBookmarkUrl = '';
        this.orientationIndex = 0;
        this.bookmarkUrls = [];
        this.homeFavUrls = [];
        this.swiperController = new SwiperController();
        this.insets = UiInsets.getInstance();
        this.showFontDialog = false;
        this.fontSiteMode = false;
        this.fontHost = '';
        this.fontDialogZoom = 100;
        this.fontHighlight = 100;
        this.shortcutTid = '';
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.onClose = "onClose" in params ? params.onClose : () => { };
        this.onOpenHarmonyScan = "onOpenHarmonyScan" in params ? params.onOpenHarmonyScan : () => { };
        this.onOpenPage = "onOpenPage" in params ? params.onOpenPage : (page: string) => { };
        this.onOpenUrlInNewTab = "onOpenUrlInNewTab" in params ? params.onOpenUrlInNewTab : (url: string) => { };
        this.onOpenBookmarkDialog = "onOpenBookmarkDialog" in params ? params.onOpenBookmarkDialog : () => { };
        this.onFindInPage = "onFindInPage" in params ? params.onFindInPage : () => { };
        this.onFreeSelect = "onFreeSelect" in params ? params.onFreeSelect : () => { };
        this.onShare = "onShare" in params ? params.onShare : () => { };
        this.onSavePage = "onSavePage" in params ? params.onSavePage : () => { };
        this.onOpenMedia = "onOpenMedia" in params ? params.onOpenMedia : (_urls: string[]) => { };
        this.onOpenAi = "onOpenAi" in params ? params.onOpenAi : () => { };
        this.onOpenReader = "onOpenReader" in params ? params.onOpenReader : () => { };
        this.onReadAloud = "onReadAloud" in params ? params.onReadAloud : () => { };
        this.pageIndex = 0;
        this.showUaDialog = false;
        this.showClearDataDialog = false;
        this.clearDataSelection = [true, true, false, false, false, false];
        this.showImageModeDialog = false;
        this.showDlManagerDialog = false;
        this.showReportDialog = false;
        this.showOrientationDialog = false;
        this.showAddHomeFavDialog = false;
        this.showAddBookmarkDialog = false;
        this.reportFlag1 = false;
        this.reportFlag2 = false;
        this.reportFlag3 = false;
        this.reportRemarks = '';
        this.addHomeFavTitle = '';
        this.addHomeFavUrl = '';
        this.addBookmarkTitle = '';
        this.addBookmarkUrl = '';
        this.orientationIndex = 0;
        this.bookmarkUrls = [];
        this.homeFavUrls = [];
        this.showFontDialog = false;
        this.fontDialogZoom = 100;
    }
    @Event
    onClose: () => void;
    @Event
    onOpenHarmonyScan: () => void;
    @Event
    onOpenPage: (page: string) => void;
    // 保留给 Index 的既有接线（Index 侧仍传入）。原版 a8/k 选中书签走 k6.K3 → k6.Ra
    // → Ta/Ua（k6.java:5994-6023）：当前标签存在时**在当前标签打开**，故 MenuSheet 内
    // 直接用 tabStore.navigate(url)，此回调不再参与该链路。
    @Event
    onOpenUrlInNewTab: (url: string) => void;
    // 原版 W9()：请求上层打开书签快捷选择对话框（承载在 Index，避免 MenuSheet 自建一份）
    @Event
    onOpenBookmarkDialog: () => void;
    @Event
    onFindInPage: () => void;
    // v7.5.0：自由复制（进入模式，下次点按选中文本块）
    @Event
    onFreeSelect: () => void;
    @Event
    onShare: () => void;
    @Event
    onSavePage: () => void;
    @Event
    onOpenMedia: (urls: string[]) => void;
    @Event
    onOpenAi: () => void;
    @Event
    onOpenReader: () => void;
    @Event
    onReadAloud: () => void;
    private settings: AppSettings;
    private tabStore: TabStore;
    @Local
    pageIndex: number;
    @Local
    showUaDialog: boolean;
    @Local
    showClearDataDialog: boolean;
    // 默认 cleardata2=7（缓存|历史），aboutToAppear 按 settings.clearData2 重算
    @Local
    clearDataSelection: boolean[];
    @Local
    showImageModeDialog: boolean;
    // 原版 k6.P9 case4 → A0()：下载管理选择弹窗
    @Local
    showDlManagerDialog: boolean;
    // 原版 k6.P9 case2 → W9() → a8.k：书签快捷选择对话框（承载在 Index，此处只发事件）
    @Local
    showReportDialog: boolean;
    @Local
    showOrientationDialog: boolean;
    @Local
    showAddHomeFavDialog: boolean;
    // 原版 k6.P9 case7 → Wa() → Xa → a8.u1：添加书签弹窗（标题/网址可编辑）
    @Local
    showAddBookmarkDialog: boolean;
    @Local
    reportFlag1: boolean;
    @Local
    reportFlag2: boolean;
    @Local
    reportFlag3: boolean;
    @Local
    reportRemarks: string;
    @Local
    addHomeFavTitle: string;
    @Local
    addHomeFavUrl: string;
    @Local
    addBookmarkTitle: string;
    @Local
    addBookmarkUrl: string;
    @Local
    orientationIndex: number;
    // 原版 i8/k:363-368：已收藏时「添加书签」条目文案变「已添加」
    @Local
    bookmarkUrls: string[];
    // 原版 i8/k x3 id40：已收藏时「添加主页收藏」文案变「已添加」
    @Local
    homeFavUrls: string[];
    // 统一翻页式菜单（工具箱即往后翻一页），由 SwiperController 驱动点击翻页
    private swiperController: SwiperController;
    private insets: UiInsets;
    aboutToAppear(): void {
        BrowserDb.getInstance().listBookmarks().then((items) => {
            const urls: string[] = [];
            for (const item of items) {
                urls.push(item.url);
            }
            this.bookmarkUrls = urls;
        });
        BrowserDb.getInstance().listHomeFavs().then((items) => {
            const urls: string[] = [];
            for (const item of items) {
                urls.push(item.url);
            }
            this.homeFavUrls = urls;
        });
        // 原版 cleardata2（w9/k e2）持久化上次清除数据勾选
        const selection: boolean[] = [];
        for (let i = 0; i < CLEAR_DATA_BITS.length; i++) {
            selection.push((this.settings.clearData2 & CLEAR_DATA_BITS[i]) !== 0);
        }
        this.clearDataSelection = selection;
    }
    // 原版 k6.java:8558：`int i10 = this.W0 == 1 ? 48 : 80;`（布局1=工具栏在上 → gravity 48 贴顶，
    // 其余 80 贴底）——菜单容器按布局切 Top/Bottom，由 Index 经 AppStorage 'uia_menu_layout' 提供。
    private menuLayout(): number {
        return AppStorage.get<number>('uia_menu_layout') ?? 0;
    }
    // 原版 N8()（k6.java:5072-5078）：菜单宽 = min(容器宽,容器高)；大屏非布局0 时
    //   min(短边-96dp, 384dp)。由 Index 经 AppStorage 'uia_menu_size_vp' 提供（含 384dp 宽限）。
    private menuWidthVp(): number {
        const size: number = AppStorage.get<number>('uia_menu_size_vp') ?? 0;
        return size > 0 ? size : 0;
    }
    // 原版 i8/k.java:8557-8558 gravity = i10 | 8388613（Gravity.END）+ i8/k.java:229-232 窗口参数：
    // 菜单横向**永远贴右缘**（TOP|END / BOTTOM|END），宽 = N8()。手机竖屏 N8()=短边=全宽看不出差异；
    // 横屏（窗口宽>>菜单宽）时必须贴右，纵向对齐按布局贴顶/贴底，居中渲染是移植偏差。
    private menuAlignEnd(): boolean {
        return true;
    }
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 原版 gravity = (W0==1?48:80)|8388613：纵向按布局贴顶/贴底、横向贴 END（右缘）。
            // ArkUI Stack 用九宫格 Alignment 等价表达：TopEnd/BottomEnd。
            Stack.create({ alignContent: this.menuAlignEnd()
                    ? (this.menuLayout() === 1 ? Alignment.TopEnd : Alignment.BottomEnd)
                    : (this.menuLayout() === 1 ? Alignment.Top : Alignment.Bottom) });
            // 原版 gravity = (W0==1?48:80)|8388613：纵向按布局贴顶/贴底、横向贴 END（右缘）。
            // ArkUI Stack 用九宫格 Alignment 等价表达：TopEnd/BottomEnd。
            Stack.width('100%');
            // 原版 gravity = (W0==1?48:80)|8388613：纵向按布局贴顶/贴底、横向贴 END（右缘）。
            // ArkUI Stack 用九宫格 Alignment 等价表达：TopEnd/BottomEnd。
            Stack.height('100%');
        }, Stack);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.height('100%');
            Column.backgroundColor('rgba(0,0,0,0.2)');
            Column.transition(dimTransition(160));
            Column.onClick(() => {
                this.onClose();
            });
        }, Column);
        Column.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width(this.menuWidthVp() > 0 ? this.menuWidthVp() : '92%');
            Column.margin({
                top: this.menuLayout() === 1 ? this.insets.top : 0,
                bottom: this.menuLayout() === 1 ? 0 : this.insets.bottom
            });
            Column.borderRadius(18);
            Column.clip(true);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.backgroundColor({ "id": 16777911, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.transition(this.menuLayout() === 1 ? menuTransitionTop() : menuTransition());
        }, Column);
        this.MainPager.bind(this)();
        this.DotsBar.bind(this)();
        this.BottomRow.bind(this)();
        Column.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.showUaDialog) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.UaDialog.bind(this)();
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
            if (this.showFontDialog) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.FontSizeDialog.bind(this)();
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
            if (this.showClearDataDialog) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.ClearDataDialog.bind(this)();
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
            if (this.showImageModeDialog) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.ImageModeDialog.bind(this)();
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
            if (this.showDlManagerDialog) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.DlManagerDialog.bind(this)();
                });
            }
            // 原版 a8.k 书签快捷选择对话框的承载统一收敛到 Index.ets（showBookmarkPicker），
            // 此处不再自建一份：菜单长按经 onOpenBookmarkDialog 交回 Index，避免双份入口。
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            // 原版 a8.k 书签快捷选择对话框的承载统一收敛到 Index.ets（showBookmarkPicker），
            // 此处不再自建一份：菜单长按经 onOpenBookmarkDialog 交回 Index，避免双份入口。
            if (this.showReportDialog) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.ReportDialog.bind(this)();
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
            if (this.showOrientationDialog) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.OrientationDialog.bind(this)();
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
            if (this.showAddHomeFavDialog) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.AddHomeFavDialog.bind(this)();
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
            if (this.showAddBookmarkDialog) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.AddBookmarkDialog.bind(this)();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        // 原版 gravity = (W0==1?48:80)|8388613：纵向按布局贴顶/贴底、横向贴 END（右缘）。
        // ArkUI Stack 用九宫格 Alignment 等价表达：TopEnd/BottomEnd。
        Stack.pop();
    }
    // v7.5.0 对齐（原版 q4:7253 w7.u.Rh=a1o）：有选中标识时标题显示「浏览器标识（名称）」，
    // 自定义 UA 取条目名，预设取 UA_CHOICES 名；无匹配回退原静态标题
    private uaDialogTitle(): string | Resource {
        const key = this.settings.uaKey;
        let name: string | null = null;
        if (key === 'custom') {
            const list = this.settings.customUaList;
            for (let i = 0; i < list.length; i++) {
                if (list[i].ua === this.settings.customUa) {
                    name = list[i].title;
                    break;
                }
            }
        }
        else {
            for (let i = 0; i < UA_CHOICES.length; i++) {
                if (UA_CHOICES[i].key === key) {
                    name = UA_CHOICES[i].label;
                    break;
                }
            }
        }
        return name !== null ? { "id": 16777847, "type": 10003, params: [name], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777319, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
    }
    // 「浏览器标识」居中弹窗：视频同款标题 + 单选列表
    UaDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Stack.create({ alignContent: Alignment.Center });
            Stack.width('100%');
            Stack.height('100%');
            Stack.backgroundColor('rgba(0,0,0,0.4)');
            Stack.transition(dimTransition(240));
            Stack.onClick(() => {
                this.showUaDialog = false;
            });
        }, Stack);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width(computeDialogWidthVp());
            Column.padding({ top: 12, bottom: 12 });
            Column.constraintSize({ maxHeight: '70%' });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(this.uaDialogTitle());
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
            Text.width('100%');
            Text.padding({ left: 16, right: 16, top: 8, bottom: 8 });
            Text.margin({ bottom: 6 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Scroll.create();
            Scroll.width('100%');
        }, Scroll);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            ForEach.create();
            const forEachItemGenFunction = _item => {
                const choice = _item;
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Row.create({ space: 24 });
                    Row.width('100%');
                    Row.padding({ left: 16, right: 16, top: 12, bottom: 12 });
                    Row.onClick(() => {
                        this.applyUaChoice(choice.key);
                    });
                }, Row);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Circle.create({ width: 16, height: 16 });
                    Circle.fill(this.settings.uaKey === choice.key ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : Color.Transparent);
                    Circle.stroke(this.settings.uaKey === choice.key ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Circle.strokeWidth(2);
                }, Circle);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Text.create(choice.label);
                    Text.fontSize(14);
                    Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.maxLines(1);
                    Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                    Text.layoutWeight(1);
                }, Text);
                Text.pop();
                Row.pop();
            };
            this.forEachUpdateFunction(elmtId, UA_CHOICES, forEachItemGenFunction, (choice: UaChoice) => choice.key, false, false);
        }, ForEach);
        ForEach.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 原版 z8.b4.e：固定 9 项后追加用户自定义 UA 列表（z8/b4.java:94-98）
            ForEach.create();
            const forEachItemGenFunction = _item => {
                const entry = _item;
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Row.create({ space: 24 });
                    Row.width('100%');
                    Row.padding({ left: 16, right: 16, top: 12, bottom: 12 });
                    Row.onClick(() => {
                        this.settings.setCustomUa(entry.ua);
                        this.applyUaChoice('custom');
                    });
                }, Row);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Circle.create({ width: 16, height: 16 });
                    Circle.fill(this.settings.uaKey === 'custom' && this.settings.customUa === entry.ua
                        ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : Color.Transparent);
                    Circle.stroke(this.settings.uaKey === 'custom' && this.settings.customUa === entry.ua
                        ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Circle.strokeWidth(2);
                }, Circle);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Text.create(entry.title);
                    Text.fontSize(14);
                    Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.maxLines(1);
                    Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                    Text.layoutWeight(1);
                }, Text);
                Text.pop();
                Row.pop();
            };
            this.forEachUpdateFunction(elmtId, this.settings.customUaList, forEachItemGenFunction, (entry: CustomUaEntry) => entry.title + entry.ua, false, false);
        }, ForEach);
        // 原版 z8.b4.e：固定 9 项后追加用户自定义 UA 列表（z8/b4.java:94-98）
        ForEach.pop();
        Column.pop();
        Scroll.pop();
        Column.pop();
        Stack.pop();
    }
    // 菜单条目顺序：定制菜单页写入的 settings.menuOrder 为主序，
    // 旧数据/新增条目按 MENU_DEFAULT_ORDER 补齐；隐藏条目（menuHidden）不渲染
    private mainItemIds(): string[] {
        const ids: string[] = [];
        for (const id of this.settings.menuOrder) {
            if (isMenuId(id) && !this.hidden(id) && ids.indexOf(id) < 0) {
                ids.push(id);
            }
        }
        for (const id of MENU_DEFAULT_ORDER) {
            if (ids.indexOf(id) < 0 && !this.hidden(id)) {
                ids.push(id);
            }
        }
        if (ids.length === 0) {
            return MENU_DEFAULT_ORDER.slice();
        }
        return ids;
    }
    // 原版 g8/k.V1（V1:247-249）：R0 = 总条目数 > 5 ? 2 : 1（横向 GridLayoutManager
    // 的 spanCount=行数，所有页恒同高）；网格高 = R0 × 行高（行高 ≈ 87dp：条目上下
    // padding 15×2 + 图标 24 + drawablePadding 2 + 两行 11sp 文本）。
    private gridRows(): number {
        return this.mainItemIds().length > 5 ? 2 : 1;
    }
    private gridHeightVp(): number {
        return this.gridRows() * 87;
    }
    MainPager(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Swiper.create(this.swiperController);
            Swiper.width('100%');
            Swiper.height(this.gridHeightVp());
            Swiper.margin({ top: 12 });
            Swiper.loop(false);
            Swiper.indicator(false);
            Swiper.onChange((index: number) => {
                this.pageIndex = index;
            });
        }, Swiper);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            ForEach.create();
            const forEachItemGenFunction = _item => {
                const page = _item;
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Grid.create();
                    Grid.columnsTemplate('1fr 1fr 1fr 1fr 1fr');
                    Grid.rowsTemplate(this.gridRows() > 1 ? '1fr 1fr' : '1fr');
                    Grid.rowsGap(6);
                    Grid.width('100%');
                    Grid.height(this.gridHeightVp());
                }, Grid);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    ForEach.create();
                    const forEachItemGenFunction = _item => {
                        const menuId = _item;
                        {
                            const itemCreation2 = (elmtId, isInitialRender) => {
                                GridItem.create(() => { }, false);
                            };
                            const observedDeepRender = () => {
                                this.observeComponentCreation2(itemCreation2, GridItem);
                                this.MainCell.bind(this)(menuId);
                                GridItem.pop();
                            };
                            observedDeepRender();
                        }
                    };
                    this.forEachUpdateFunction(elmtId, page, forEachItemGenFunction, (menuId: string) => menuId, false, false);
                }, ForEach);
                ForEach.pop();
                Grid.pop();
            };
            this.forEachUpdateFunction(elmtId, this.chunk(this.mainItemIds(), 10), forEachItemGenFunction, (page: string[], index: number) => `page_${index}_${page.length}`, false, true);
        }, ForEach);
        ForEach.pop();
        Swiper.pop();
    }
    // 视频同款：每页 5 列 × 2 行（10 个条目），工具箱页即下一页
    private chunk(list: string[], size: number): string[][] {
        const pages: string[][] = [];
        for (let i = 0; i < list.length; i += size) {
            pages.push(list.slice(i, i + size));
        }
        return pages;
    }
    MainCell(id: string, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            // 原版 g8/k.x3 的 enabled 状态，按 id 单独同步；checked 状态不影响可用性。
            if (id === 'save') {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.GridCellBody.bind(this)(menuIcon(id), menuLabel(id), this.menuItemEnabled(id), () => {
                        this.onClose();
                        this.onSavePage();
                    }, () => {
                    }, { "id": 16777913, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, null, null, '', menuSkinIconName(id));
                });
            }
            else if (id === 'night_mode') {
                this.ifElseBranchUpdateFunction(1, () => {
                    // 点击切换夜间模式，长按进夜间模式设置页（原版 O9 case1 / P9 case1）。
                    // 原版 h8/c 绑定：可见文字用 d()（纯标题「夜间模式」），「已开启/已关闭」只进 contentDescription；
                    // 激活时（f()）图标与文字染强调色（x8/h.j → colorPrimary #6f8de1/#617ac1）
                    this.GridCellBody.bind(this)(menuIcon(id), menuLabel(id), this.menuItemEnabled(id), () => {
                        this.menuAction(id);
                    }, () => {
                        this.onClose();
                        this.onOpenPage('settingsNight');
                    }, this.settings.isNightActive() ? this.menuAccent() : { "id": 16777913, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, null, this.settings.isNightActive() ? this.menuAccent() : null, this.nightAccessibilityText(), menuSkinIconName(id));
                });
            }
            else if (id === 'image_mode') {
                this.ifElseBranchUpdateFunction(2, () => {
                    // 原版 id=17：点击弹三选一弹窗（k6.O9 case17:5224-5234，标题 kt「图像」，
                    // 选项 有图模式 w6/无图模式 v6/仅 Wi-Fi 有图 u6，勾选当前态 r()?2:q()?0:1）；
                    // 标签随状态切换（i8/k.java:398-404），无图/仅 Wi-Fi 态染强调色（x3 aVarV310.j(z13)）
                    this.GridCellBody.bind(this)(menuIcon(id), this.imageModeLabel(), true, () => {
                        this.menuAction(id);
                    }, () => {
                    }, this.settings.noImage || this.settings.wifiOnlyImages ? this.menuAccent() : { "id": 16777913, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, null, null, '', menuSkinIconName(id));
                });
            }
            else if (id === 'add_bookmark' && this.bookmarkUrls.indexOf(this.tabStore.current().url) >= 0) {
                this.ifElseBranchUpdateFunction(3, () => {
                    // 原版 i8/k:363-368：已收藏时条目文案变「已添加」（x7.u.A1）并染强调色
                    this.GridCellBody.bind(this)(menuIcon(id), { "id": 16777316, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, true, () => {
                    }, () => {
                    }, this.menuAccent(), null, this.menuAccent(), '', menuSkinIconName(id));
                });
            }
            else if (id === 'add_home_fav' && this.homeFavUrls.indexOf(this.tabStore.current().url) >= 0) {
                this.ifElseBranchUpdateFunction(4, () => {
                    // 原版 i8/k x3 id40：已收藏时文案变「已添加」（x7.u.f14060l5）并染强调色
                    this.GridCellBody.bind(this)(menuIcon(id), { "id": 16777316, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, true, () => {
                    }, () => {
                    }, this.menuAccent(), null, this.menuAccent(), '', menuSkinIconName(id));
                });
            }
            else if (id === 'script') {
                this.ifElseBranchUpdateFunction(5, () => {
                    // 原版 i8/k x3 id27（i8/k:419-423）：文案随勾选态变「脚本 已开启/已关闭」
                    // （a1(lr/lq, uc)）并染强调色；勾选 = i0.s(url) && m2().D() && !wls(url) && p5.C(url)
                    this.GridCellBody.bind(this)(menuIcon(id), menuLabel(id), this.menuItemEnabled(id), () => {
                        this.scriptMenuAction();
                    }, () => {
                        this.menuLongPress(id);
                    }, this.scriptMenuChecked() ? this.menuAccent() : { "id": 16777913, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, this.scriptMenuChecked() ? '脚本 已开启' : '脚本 已关闭', this.scriptMenuChecked() ? this.menuAccent() : null, '', menuSkinIconName(id));
                });
            }
            else {
                this.ifElseBranchUpdateFunction(6, () => {
                    // 原版 i8/k x3：开启态条目染强调色（电脑模式/全屏/浏览器标识/字体大小/广告拦截/游戏模式/隐身）
                    // 原版 h8/c.java:49-57 激活态图标与文案**同时**染 colorPrimary，二者必须同色
                    this.GridCellBody.bind(this)(menuIcon(id), menuLabel(id), this.menuItemEnabled(id), () => {
                        this.menuAction(id);
                    }, () => {
                        this.menuLongPress(id);
                    }, this.menuItemColor(id), null, this.isMenuItemActive(id) ? this.menuAccent() : null, '', menuSkinIconName(id));
                });
            }
        }, If);
        If.pop();
    }
    // 原版 x8/h.j：条目激活态染 colorPrimary（#6f8de1/#617ac1）
    private menuItemColor(id: string): ResourceColor {
        return this.isMenuItemActive(id) ? this.menuAccent() : { "id": 16777913, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
    }
    // 原版 i8/k x3 的 f() 激活判定（逐项取自反编译 switch）
    private isMenuItemActive(id: string): boolean {
        const tab = this.tabStore.current();
        switch (id) {
            case 'incognito':
                return this.tabStore.sessionIncognito;
            case 'pc_mode':
                return this.settings.siteDesktopEnabled(hostOf(tab.url));
            case 'fullscreen':
                return this.settings.fullScreen;
            case 'ua':
                return this.settings.uaMode !== UA_MODE_DEFAULT || this.settings.uaKey !== 'default';
            case 'font_size':
                return this.settings.textZoom !== 100;
            case 'adblock':
                return this.settings.siteAdBlockEnabled(hostOf(tab.url));
            case 'game_mode':
                return this.settings.gameMode;
            default:
                return false;
        }
    }
    // 原版 h8/c.java:49-52 激活态 = x8.h.j(context) = attr colorPrimary 纯色直染
    // （res/values/colors.xml p=#6f8de1，values-night q=#617ac1），不经过任何资源解析。
    // 用字面 hex 而非 $r('app.color.accent') 是为了绕开 ViaIcon 的运行时解析链路：
    // getColorSync 一旦失败会回退 0xFFFFFFFF（纯白），把强调色显示成白图标。
    private menuAccent(): ResourceColor {
        const epoch: number = this.settings.colorEpoch;
        return epoch >= 0 && this.settings.isNightActive() ? '#617AC1' : '#6F8DE1';
    }
    // 原版 k6.P9（k6.java:5454-5556）：长按直达对应页面/弹窗（O9/P9 由 i8/k X2 按 flags 分发）
    //
    // 【B6 锚定结论——本菜单的所有长按弹层都是「居中」，原版也不用触点锚定】
    //   原版有两种弹层：
    //     (a) w5/k.f0()：WindowManager gravity = 17（居中），k8/a DialogFragment 同样 gravity 17。
    //         ← 本菜单长按全部走这一种：case2 W9→a8.k、case4 A0()→f0()、case7 Wa()、
    //           case14 Db(true)→f0()、case8 eb()。
    //     (b) w5/k.g0(i10,i11)：按触点 x/y + gravity(48 贴顶/80 贴底) 锚定的浮动菜单
    //         （w5/k.java:727-792，触点离边 <10px 夹到 12dp，距边 >半屏时翻到另一侧，
    //          再减系统栏 insets）——**只** 用于 WebView 上下文菜单：
    //           k6.java:3762（A9 图片/链接长按菜单）、k6.java:5673（Qa 以图搜图引擎菜单）。
    //   故本文件（菜单弹层宿主）不需要锚定；需要的锚定在 TabWeb 域（图片/链接长按 → 以图搜图），
    //   若将来要做：LongPressGesture 的 GestureEvent.fingerList[0].globalX/globalY 已是 vp 窗口坐标，
    //   菜单层是铺满窗口的 Stack，可直接用 .position()/bindPopup placement+offset 复现 g0 的夹边逻辑。
    private menuLongPress(id: string): void {
        switch (id) {
            case 'settings':
                // 原版 P9 case10 → i8.s：定制菜单页
                this.onClose();
                this.onOpenPage('menuCustom');
                break;
            case 'ua':
                // 原版 P9 case19 → hb.y7：浏览器标识页
                this.onClose();
                this.onOpenPage('uaPage');
                break;
            // 原版 k6.P9 case28（k6.java:5544-5546）：`g6.i.g(this, z7.d.class)`。
            // z7.d = 广告拦截**设置页**（5 行：主开关/内建规则/自定义规则/规则订阅/自动展开），
            // 对应本工程 view/SettingsAdBlockPage.ets（路由 settingsAdBlock）。
            // 注意：不是 'rules'（RulesPage = z7.v 自定义拦截规则编辑器）。
            case 'adblock':
                this.onClose();
                this.onOpenPage('settingsAdBlock');
                break;
            case 'font_size':
                // 原版 P9 case29 → jb.k5：字体大小页
                this.onClose();
                this.onOpenPage('fontSettings');
                break;
            case 'site_settings':
                // 原版 P9 case26 → jb.y4：网站设定页
                this.onClose();
                this.onOpenPage('siteSettings');
                break;
            case 'reading_mode':
                this.onClose();
                this.onOpenPage('settingsReader');
                break;
            case 'ai':
                // 原版 P9 case39 → a9.o：AI 设置页
                this.onClose();
                this.onOpenPage('aiSettings');
                break;
            // 原版 k6.P9 case2（k6.java:5454 段）→ W9() → a8.k：书签**快捷选择对话框**
            // （标题 hb/v4.java:127-128 H9=pn「打开书签对话框」，从当前页快速挑一个书签打开）。
            // 不是书签管理页；早期实现退化为跳 bookmarks，已改回对话框。
            case 'bookmarks':
                this.onClose();
                this.onOpenBookmarkDialog();
                break;
            // 原版 k6.P9 case3 → na.s1(3)：历史内部页
            case 'history':
                this.onClose();
                this.onOpenPage('history');
                break;
            // 原版 k6.P9 case4（k6.java:5467-5487）→ A0()：弹「下载管理」选择弹窗
            // （标题 x7.u.A0=bf「下载管理」，选项来自 download/j1.e().d() 枚举的下载器，
            // 勾选当前项，选中写 w9 dlmanager 键）。
            // 鸿蒙无法枚举第三方下载器，列表只保留「内建下载器」（Settings.dlManager='builtin'），
            // 与通用设置页「下载管理」行同一数据源与写回键（settings.setDlManager）。
            case 'downloads':
                this.showDlManagerDialog = true;
                break;
            // 原版 k6.P9 case6 → pa(S8())：分享当前页
            case 'share':
                this.onClose();
                this.onShare();
                break;
            // 原版 k6.P9 case7 → Wa() → Xa → a8.u1：添加书签弹窗（标题/网址可编辑后入库）
            case 'add_bookmark':
                this.openAddBookmarkDialog();
                break;
            // 原版 k6.P9 case8 → eb()：浏览器标识单选弹窗
            case 'pc_mode':
                this.showUaDialog = true;
                break;
            // 原版 k6.P9 case9 → na.t1()：资源嗅探
            case 'toolbox':
                this.sniffResources();
                break;
            // v7.5.0 对齐（原版菜单 id15 → W9）：点按内置翻译脚本 GM 菜单命令执行整页翻译
            case 'translate':
                this.onClose();
                triggerTranslateEngine();
                break;
            // 原版 k6.P9 case16 → hb.n7：工具栏设置页
            case 'fullscreen':
                this.onClose();
                this.onOpenPage('toolbarCustom');
                break;
            // 原版 k6.P9 case20 / case23 → z7.v：自定义拦截规则页（网络日志/标记广告长按同页）
            case 'netlog':
            case 'mark_ad':
                this.onClose();
                this.onOpenPage('rules');
                break;
            // 原版 k6.P9 case27 → sa.d1：脚本管理页
            case 'script':
                this.onClose();
                this.onOpenPage('userScripts');
                break;
            // 原版 k6.P9 case33 → ha()：朗读网页
            case 'read_aloud':
                this.readAloud();
                break;
            default:
                break;
        }
    }
    // ===== 原版 k6 O9 case27「脚本」（k6:5259-5281），ua.y「网页脚本」页由 view/WebScriptsPage 承载 =====
    // k6:5261-5264 z = i0.s(url) && !r9.g.a().e(url)（wls 豁免）&& lc.c().d().C(url)
    private scriptWouldRun(): boolean {
        const url = this.tabStore.current().url;
        if (!(url.startsWith('http://') || url.startsWith('https://'))) {
            return false;
        }
        if (RemoteConfig.getInstance().isInWls(url)) {
            return false;
        }
        return scriptPatternMatches(url, this.settings.userScripts);
    }
    // i8/k:421 勾选态 = z && m2().D()（w9/p.D() = !bit268435456，脚本已启用）
    private scriptMenuChecked(): boolean {
        return this.settings.scriptEnabled && this.scriptWouldRun();
    }
    private scriptMenuAction(): void {
        const wouldRun = this.scriptWouldRun();
        if (!this.settings.scriptEnabled) {
            // k6:5265-5273：i0(true) 开启脚本并持久化（g0），z 时 wa() 重载当前页并收起菜单；toast Jb「脚本已启用」
            this.settings.setScriptEnabled(true);
            if (wouldRun) {
                this.onClose();
                try {
                    this.tabStore.current().controller.refresh();
                }
                catch (error) {
                    console.error('refresh after script enable failed');
                }
            }
            this.getUIContext().getPromptAction().showToast({ message: '脚本已启用', duration: 1500 });
            return;
        }
        if (!wouldRun) {
            // k6:5274-5276：g6.i.g(sa.d1) → 脚本管理页
            this.onOpenPage('userScripts');
            return;
        }
        // k6:5277-5280：d9() 收起菜单 + yb(url) → ua.y「网页脚本」页（该网址匹配脚本 + GM 菜单命令）
        this.onOpenPage('webScripts');
    }
    // 原版 g8/k.x3：菜单项在当前 URL/页面状态下是否可用。
    private menuItemEnabled(id: string): boolean {
        const tab = this.tabStore.current();
        const url: string = tab.url;
        const httpUrl: boolean = url.startsWith('http://') || url.startsWith('https://');
        const homePage: boolean = tab.isHomePage();
        const fileUrl: boolean = url.startsWith('file://') || homePage;
        const internalPage: boolean = this.isViaInternalPage(url) || homePage;
        switch (id) {
            case 'save':
                return !fileUrl;
            case 'translate':
                return httpUrl;
            case 'view_source':
                return httpUrl || fileUrl;
            case 'font_size':
                return !fileUrl;
            case 'print':
            case 'read_aloud':
            case 'reading_mode':
            case 'open_with':
            case 'game_mode':
                return !internalPage;
            case 'mark_ad': {
                const host: string = hostOf(url);
                return httpUrl && this.settings.siteAdBlockEnabled(host) && this.settings.siteJavaScriptEnabled(host);
            }
            case 'report_site':
                return httpUrl;
            case 'screen_orientation':
                return this.orientationChangeAvailable();
            default:
                return true;
        }
    }
    private orientationChangeAvailable(): boolean {
        try {
            const currentDisplay = display.getDefaultDisplaySync();
            const density: number = currentDisplay.densityPixels > 0 ? currentDisplay.densityPixels : 1.0;
            const widthVp: number = currentDisplay.width / density;
            const heightVp: number = currentDisplay.height / density;
            return Math.min(widthVp, heightVp) < 600;
        }
        catch (error) {
            return true;
        }
    }
    private isViaInternalPage(url: string): boolean {
        if (!url.startsWith('file://')) {
            return false;
        }
        const context = this.getUIContext().getHostContext() as common.UIAbilityContext;
        const root: string = `file://${context.filesDir}/`;
        if (!url.startsWith(root)) {
            return false;
        }
        const relative: string = url.substring(root.length).split('?')[0].split('#')[0];
        const internalFiles: string[] = [
            'homepage.html', 'homepage2.html', 'bookmarks.html', 'folder.html', 'history.html',
            'catalog.html', 'log.html', 'res.html', 'save.html', 'blank.html', 'images.html'
        ];
        return internalFiles.indexOf(relative) >= 0;
    }
    // 原版三态标签：有图模式/无图模式/仅 Wi-Fi 有图
    private imageModeLabel(): Resource {
        const index = this.imageModeIndex();
        if (index === 1) {
            return { "id": 16777486, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        }
        if (index === 2) {
            return { "id": 16777438, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        }
        return { "id": 16777436, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
    }
    // 原版 k6.qb(false, 0)：菜单「字体大小」点击快捷弹窗。
    // 无标题无按钮，仅外点取消（X3：z10=false 时无操作）。
    // 内容 = 预览 "%d%%"（p5：16sp、居中、fg、上下 margin 16）+
    // w0 滑条（g5：max 30、progress=(当前-50)/5、highlight：站点模式取全局否则 100、
    // 步进 5、padH16、marginBottom16）+ 站点模式下提示「仅对当前网站生效」
    // （f6：12sp、居中、fg_secondary、margin 上 2 下 8）
    @Local
    showFontDialog: boolean;
    private fontSiteMode: boolean;
    private fontHost: string;
    @Local
    fontDialogZoom: number;
    private fontHighlight: number;
    private openFontDialog(): void {
        const tab = this.tabStore.current();
        const host = tab.url.startsWith('http') ? hostOf(tab.url) : '';
        const siteZoom = host !== '' ? this.settings.getSiteFontZoom(host) : 0;
        const siteMode = siteZoom > 0;
        this.fontSiteMode = siteMode;
        this.fontHost = host;
        this.fontDialogZoom = siteMode ? siteZoom : this.settings.textZoom;
        this.fontHighlight = siteMode ? this.settings.textZoom : 100;
        this.showFontDialog = true;
    }
    // 原版 k6.g.onProgressChanged：仅当当前页为网页时实时 setTextZoom
    private applyFontPreview(zoom: number): void {
        const tab = this.tabStore.current();
        if (tab.url.startsWith('http')) {
            tab.liveZoom = zoom;
        }
    }
    // 原版 k6.g.onStopTrackingTouch：站点模式 Q1(host) 否则 J() 全局
    private commitFontZoom(zoom: number): void {
        if (this.fontSiteMode && this.fontHost !== '') {
            this.settings.setSiteFontZoom(this.fontHost, zoom);
        }
        else {
            this.settings.setTextZoom(zoom);
        }
        this.tabStore.current().liveZoom = 0;
    }
    FontSizeDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Stack.create({ alignContent: Alignment.Center });
            Stack.width('100%');
            Stack.height('100%');
            Stack.backgroundColor('rgba(0,0,0,0.4)');
            Stack.transition(dimTransition(240));
            Stack.onClick(() => {
                this.showFontDialog = false;
            });
        }, Stack);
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
            Text.create(`${this.fontDialogZoom}%`);
            Text.fontSize(16);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.width('100%');
            Text.textAlign(TextAlign.Center);
            Text.margin({ top: 16, bottom: 16 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            __Common__.create();
            __Common__.margin({ left: 16, right: 16, bottom: 16 });
        }, __Common__);
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new ZoomSlider(this, {
                        zoom: this.fontDialogZoom,
                        highlightZoom: this.fontHighlight,
                        onZoomChange: (zoom: number): void => {
                            this.fontDialogZoom = zoom;
                            this.applyFontPreview(zoom);
                        },
                        onZoomEnd: (zoom: number): void => {
                            this.commitFontZoom(zoom);
                        }
                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/MenuSheet.ets", line: 822, col: 9 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            zoom: this.fontDialogZoom,
                            highlightZoom: this.fontHighlight,
                            onZoomChange: (zoom: number): void => {
                                this.fontDialogZoom = zoom;
                                this.applyFontPreview(zoom);
                            },
                            onZoomEnd: (zoom: number): void => {
                                this.commitFontZoom(zoom);
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        zoom: this.fontDialogZoom,
                        highlightZoom: this.fontHighlight
                    });
                }
            }, { name: "ZoomSlider" });
        }
        __Common__.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.fontSiteMode) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create('仅对当前网站生效');
                        Text.fontSize(12);
                        Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.width('100%');
                        Text.textAlign(TextAlign.Center);
                        Text.margin({ top: 2, bottom: 8 });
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
        Column.pop();
        Stack.pop();
    }
    // 清除数据弹窗：条目与设置-通用-清除数据完全一致
    ClearDataDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Stack.create({ alignContent: Alignment.Center });
            Stack.width('100%');
            Stack.height('100%');
            Stack.backgroundColor('rgba(0,0,0,0.4)');
            Stack.transition(dimTransition(240));
            Stack.onClick(() => {
                this.showClearDataDialog = false;
            });
        }, Stack);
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
            Text.create({ "id": 16777323, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
            Text.width('100%');
            Text.padding({ left: 16, right: 16, top: 8, bottom: 8 });
            Text.margin({ bottom: 6 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            ForEach.create();
            const forEachItemGenFunction = (_item, index: number) => {
                const label = _item;
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Row.create({ space: 24 });
                    Row.width('100%');
                    Row.padding({ left: 16, right: 16, top: 12, bottom: 12 });
                    Row.onClick(() => {
                        this.clearDataSelection[index] = !this.clearDataSelection[index];
                    });
                }, Row);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Circle.create({ width: 16, height: 16 });
                    Circle.fill(this.clearDataSelection[index] ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : Color.Transparent);
                    Circle.stroke(this.clearDataSelection[index] ? Color.Transparent : { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Circle.strokeWidth(2);
                }, Circle);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Text.create(label);
                    Text.fontSize(14);
                    Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.maxLines(1);
                    Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                    Text.layoutWeight(1);
                }, Text);
                Text.pop();
                Row.pop();
            };
            this.forEachUpdateFunction(elmtId, CLEAR_DATA_ITEMS, forEachItemGenFunction, (label: string) => label, true, false);
        }, ForEach);
        ForEach.pop();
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
                            this.showClearDataDialog = false;
                        }
                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/MenuSheet.ets", line: 894, col: 11 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: (): void => {
                                this.showClearDataDialog = false;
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
                            this.applyClearData();
                            this.showClearDataDialog = false;
                            this.onClose();
                        }
                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/MenuSheet.ets", line: 900, col: 11 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: (): void => {
                                this.applyClearData();
                                this.showClearDataDialog = false;
                                this.onClose();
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
        Stack.pop();
    }
    // 原版图片模式三选一：初始勾选 = r()?2:q()?0:1（w9/p：r=bit32 仅Wi-Fi，q=bit16 有图），
    // 即 wifiOnly→2、无图→1、有图→0（k6.O9 case17:5227）
    private imageModeIndex(): number {
        if (this.settings.wifiOnlyImages) {
            return 2;
        }
        if (this.settings.noImage) {
            return 1;
        }
        return 0;
    }
    // 原版 k6.P9 case4（k6.java:5467-5487）→ A0()：
    //   strArrD = download/j1.e().d(ctx)（[0]=下载器键, [1]=显示名；首项 "" + d5「内建下载器」）；
    //   当前项 = w9 K2()「dlmanager」在 [0] 中的下标；
    //   w5.k.l(I()).d0(x7.u.A0=bf「下载管理」).b0([1], 当前项, a5).f0()  —— f0() 是**居中**弹窗，
    //   不是 g0(i10,i11) 锚定弹层（锚定只用于图片长按/文本选择菜单，见 k6.java:3762/5673）。
    //   点击 → k6.a5：n0.E0(str) 写 dlmanager、O0.j(str) 应用、toast m4「已设置 %1$s 为 %2$s」。
    // 鸿蒙无法枚举第三方下载器（无 cross-app Intent 查询），列表只保留「内建下载器」（d5），
    // 写回键与通用设置页「下载管理」行一致（settings.dlManager='builtin'）。
    DlManagerDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Stack.create({ alignContent: Alignment.Center });
            Stack.width('100%');
            Stack.height('100%');
            Stack.backgroundColor('rgba(0,0,0,0.4)');
            Stack.transition(dimTransition(240));
            Stack.onClick(() => {
                this.showDlManagerDialog = false;
            });
        }, Stack);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width(computeDialogWidthVp());
            Column.padding({ top: 12, bottom: 12 });
            Column.constraintSize({ maxHeight: '70%' });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777530, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
            Text.width('100%');
            Text.padding({ left: 16, right: 16, top: 8, bottom: 8 });
            Text.margin({ bottom: 6 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
        }, Column);
        this.DlManagerRow.bind(this)('内建下载器', 'builtin');
        Column.pop();
        Column.pop();
        Stack.pop();
    }
    DlManagerRow(label: string, value: string, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create({ space: 24 });
            Row.width('100%');
            Row.padding({ left: 16, right: 16, top: 12, bottom: 12 });
            Row.onClick(() => {
                // 原版 k6.a5（k6.java:2699-2706）：写 dlmanager → 应用下载器 → toast m4「已设置 %1$s 为 %2$s」
                this.settings.setDlManager(value);
                this.showDlManagerDialog = false;
                this.onClose();
                this.getUIContext().getPromptAction().showToast({
                    message: `已设置 下载器 为 ${label}`, duration: 1500
                });
            });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Circle.create({ width: 16, height: 16 });
            Circle.fill(this.settings.dlManager === value ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : Color.Transparent);
            Circle.stroke(this.settings.dlManager === value ? Color.Transparent : { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Circle.strokeWidth(2);
        }, Circle);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(label);
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
            Text.layoutWeight(1);
        }, Text);
        Text.pop();
        Row.pop();
    }
    ImageModeDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Stack.create({ alignContent: Alignment.Center });
            Stack.width('100%');
            Stack.height('100%');
            Stack.backgroundColor('rgba(0,0,0,0.4)');
            Stack.transition(dimTransition(240));
            Stack.onClick(() => {
                this.showImageModeDialog = false;
            });
        }, Stack);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width(computeDialogWidthVp());
            Column.padding({ top: 12, bottom: 12 });
            Column.constraintSize({ maxHeight: '70%' });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 原版弹窗标题 = kt「图像」（k6.O9 case17 d0(x7.u.f14235y6)），非「有图模式」
            Text.create('图像');
            // 原版弹窗标题 = kt「图像」（k6.O9 case17 d0(x7.u.f14235y6)），非「有图模式」
            Text.fontSize(16);
            // 原版弹窗标题 = kt「图像」（k6.O9 case17 d0(x7.u.f14235y6)），非「有图模式」
            Text.fontWeight(FontWeight.Bold);
            // 原版弹窗标题 = kt「图像」（k6.O9 case17 d0(x7.u.f14235y6)），非「有图模式」
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            // 原版弹窗标题 = kt「图像」（k6.O9 case17 d0(x7.u.f14235y6)），非「有图模式」
            Text.maxLines(1);
            // 原版弹窗标题 = kt「图像」（k6.O9 case17 d0(x7.u.f14235y6)），非「有图模式」
            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
            // 原版弹窗标题 = kt「图像」（k6.O9 case17 d0(x7.u.f14235y6)），非「有图模式」
            Text.width('100%');
            // 原版弹窗标题 = kt「图像」（k6.O9 case17 d0(x7.u.f14235y6)），非「有图模式」
            Text.padding({ left: 16, right: 16, top: 8, bottom: 8 });
            // 原版弹窗标题 = kt「图像」（k6.O9 case17 d0(x7.u.f14235y6)），非「有图模式」
            Text.margin({ bottom: 6 });
        }, Text);
        // 原版弹窗标题 = kt「图像」（k6.O9 case17 d0(x7.u.f14235y6)），非「有图模式」
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
        }, Column);
        this.ImageModeRow.bind(this)(0, { "id": 16777436, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        this.ImageModeRow.bind(this)(1, { "id": 16777437, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        this.ImageModeRow.bind(this)(2, { "id": 16777438, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        Column.pop();
        Column.pop();
        Stack.pop();
    }
    ImageModeRow(index: number, label: Resource, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create({ space: 24 });
            Row.width('100%');
            Row.padding({ left: 16, right: 16, top: 12, bottom: 12 });
            Row.onClick(() => {
                this.applyImageMode(index);
            });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Circle.create({ width: 16, height: 16 });
            Circle.fill(this.imageModeIndex() === index ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : Color.Transparent);
            Circle.stroke(this.imageModeIndex() === index ? Color.Transparent : { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Circle.strokeWidth(2);
        }, Circle);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(label);
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
            Text.layoutWeight(1);
        }, Text);
        Text.pop();
        Row.pop();
    }
    // 原版举报网站弹窗：三复选（位 1/2/4）+ 备注，确认后 POST 上报
    ReportDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Stack.create({ alignContent: Alignment.Center });
            Stack.width('100%');
            Stack.height('100%');
            Stack.backgroundColor('rgba(0,0,0,0.4)');
            Stack.transition(dimTransition(240));
            Stack.onClick(() => {
                this.showReportDialog = false;
            });
        }, Stack);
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
            Text.create({ "id": 16777778, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
            Text.width('100%');
            Text.padding({ left: 16, right: 16, top: 8, bottom: 8 });
            Text.margin({ bottom: 6 });
        }, Text);
        Text.pop();
        this.ReportCheckRow.bind(this)(1, { "id": 16777776, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        this.ReportCheckRow.bind(this)(2, { "id": 16777775, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        this.ReportCheckRow.bind(this)(3, { "id": 16777774, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.padding({ left: 16, right: 16, top: 4, bottom: 4 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            TextInput.create({ text: this.reportRemarks, placeholder: { "id": 16777777, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            TextInput.fontSize(14);
            TextInput.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.placeholderColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.backgroundColor({ "id": 16777931, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.width('100%');
            TextInput.onChange((value: string) => {
                this.reportRemarks = value;
            });
        }, TextInput);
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
                            this.showReportDialog = false;
                        }
                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/MenuSheet.ets", line: 1102, col: 11 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: (): void => {
                                this.showReportDialog = false;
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
                            this.submitReport();
                        }
                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/MenuSheet.ets", line: 1108, col: 11 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: (): void => {
                                this.submitReport();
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
        Stack.pop();
    }
    ReportCheckRow(which: number, label: Resource, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // checked 经 this 读取：@Builder 按值传参不刷新，勾选圈必须绑定状态字段本身
            Row.create({ space: 24 });
            // checked 经 this 读取：@Builder 按值传参不刷新，勾选圈必须绑定状态字段本身
            Row.width('100%');
            // checked 经 this 读取：@Builder 按值传参不刷新，勾选圈必须绑定状态字段本身
            Row.padding({ left: 16, right: 16, top: 12, bottom: 12 });
            // checked 经 this 读取：@Builder 按值传参不刷新，勾选圈必须绑定状态字段本身
            Row.onClick(() => {
                this.toggleReport(which);
            });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Circle.create({ width: 16, height: 16 });
            Circle.fill(this.reportChecked(which) ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : Color.Transparent);
            Circle.stroke(this.reportChecked(which) ? Color.Transparent : { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Circle.strokeWidth(2);
        }, Circle);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(label);
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
            Text.layoutWeight(1);
        }, Text);
        Text.pop();
        // checked 经 this 读取：@Builder 按值传参不刷新，勾选圈必须绑定状态字段本身
        Row.pop();
    }
    private reportChecked(which: number): boolean {
        if (which === 1) {
            return this.reportFlag1;
        }
        if (which === 2) {
            return this.reportFlag2;
        }
        return this.reportFlag3;
    }
    private toggleReport(which: number): void {
        if (which === 1) {
            this.reportFlag1 = !this.reportFlag1;
        }
        else if (which === 2) {
            this.reportFlag2 = !this.reportFlag2;
        }
        else {
            this.reportFlag3 = !this.reportFlag3;
        }
    }
    // 原版屏幕方向四选一：跟随系统/自动/竖屏/横屏
    OrientationDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Stack.create({ alignContent: Alignment.Center });
            Stack.width('100%');
            Stack.height('100%');
            Stack.backgroundColor('rgba(0,0,0,0.4)');
            Stack.transition(dimTransition(240));
            Stack.onClick(() => {
                this.showOrientationDialog = false;
            });
        }, Stack);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width(computeDialogWidthVp());
            Column.padding({ top: 12, bottom: 12 });
            Column.constraintSize({ maxHeight: '70%' });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777799, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
            Text.width('100%');
            Text.padding({ left: 16, right: 16, top: 8, bottom: 8 });
            Text.margin({ bottom: 6 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
        }, Column);
        this.OrientationRow.bind(this)(0, { "id": 16777502, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        this.OrientationRow.bind(this)(1, { "id": 16777499, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        this.OrientationRow.bind(this)(2, { "id": 16777501, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        this.OrientationRow.bind(this)(3, { "id": 16777500, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        Column.pop();
        Column.pop();
        Stack.pop();
    }
    OrientationRow(index: number, label: Resource, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create({ space: 24 });
            Row.width('100%');
            Row.padding({ left: 16, right: 16, top: 12, bottom: 12 });
            Row.onClick(() => {
                this.applyOrientationChoice(index);
            });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Circle.create({ width: 16, height: 16 });
            Circle.fill(this.orientationIndex === index ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : Color.Transparent);
            Circle.stroke(this.orientationIndex === index ? Color.Transparent : { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Circle.strokeWidth(2);
        }, Circle);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(label);
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
            Text.layoutWeight(1);
        }, Text);
        Text.pop();
        Row.pop();
    }
    // 原版 x8 添加主页收藏：标题/网址可编辑，确认后写入书签
    AddHomeFavDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Stack.create({ alignContent: Alignment.Center });
            Stack.width('100%');
            Stack.height('100%');
            Stack.backgroundColor('rgba(0,0,0,0.4)');
            Stack.transition(dimTransition(240));
            Stack.onClick(() => {
                this.showAddHomeFavDialog = false;
            });
        }, Stack);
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
            Text.create({ "id": 16777225, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
            Text.width('100%');
            Text.padding({ left: 16, right: 16, top: 8, bottom: 8 });
            Text.margin({ bottom: 6 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create('标题');
            Text.fontSize(13);
            Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.width('100%');
            Text.padding({ left: 16, right: 16, top: 4, bottom: 4 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.padding({ left: 16, right: 16, bottom: 4 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            TextInput.create({ text: this.addHomeFavTitle });
            TextInput.fontSize(14);
            TextInput.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.backgroundColor({ "id": 16777931, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.width('100%');
            TextInput.onChange((value: string) => {
                this.addHomeFavTitle = value;
            });
        }, TextInput);
        Row.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create('网址');
            Text.fontSize(13);
            Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.width('100%');
            Text.padding({ left: 16, right: 16, top: 4, bottom: 4 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.padding({ left: 16, right: 16, bottom: 4 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            TextInput.create({ text: this.addHomeFavUrl });
            TextInput.fontSize(14);
            TextInput.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.backgroundColor({ "id": 16777931, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.width('100%');
            TextInput.onChange((value: string) => {
                this.addHomeFavUrl = value;
            });
        }, TextInput);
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
                            this.showAddHomeFavDialog = false;
                        }
                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/MenuSheet.ets", line: 1286, col: 11 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: (): void => {
                                this.showAddHomeFavDialog = false;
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
                            this.submitAddHomeFav();
                        }
                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/MenuSheet.ets", line: 1292, col: 11 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: (): void => {
                                this.submitAddHomeFav();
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
        Stack.pop();
    }
    // 原版 a8.u1 添加书签弹窗：标题/网址可编辑，确认入库（Xa → a8.u1.x3）
    AddBookmarkDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Stack.create({ alignContent: Alignment.Center });
            Stack.width('100%');
            Stack.height('100%');
            Stack.backgroundColor('rgba(0,0,0,0.4)');
            Stack.transition(dimTransition(240));
            Stack.onClick(() => {
                this.showAddBookmarkDialog = false;
            });
        }, Stack);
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
            Text.create({ "id": 16777224, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
            Text.width('100%');
            Text.padding({ left: 16, right: 16, top: 8, bottom: 8 });
            Text.margin({ bottom: 6 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create('标题');
            Text.fontSize(13);
            Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.width('100%');
            Text.padding({ left: 16, right: 16, top: 4, bottom: 4 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.padding({ left: 16, right: 16, bottom: 4 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            TextInput.create({ text: this.addBookmarkTitle });
            TextInput.fontSize(14);
            TextInput.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.backgroundColor({ "id": 16777931, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.width('100%');
            TextInput.onChange((value: string) => {
                this.addBookmarkTitle = value;
            });
        }, TextInput);
        Row.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create('网址');
            Text.fontSize(13);
            Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.width('100%');
            Text.padding({ left: 16, right: 16, top: 4, bottom: 4 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.padding({ left: 16, right: 16, bottom: 4 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            TextInput.create({ text: this.addBookmarkUrl });
            TextInput.fontSize(14);
            TextInput.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.backgroundColor({ "id": 16777931, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.width('100%');
            TextInput.onChange((value: string) => {
                this.addBookmarkUrl = value;
            });
        }, TextInput);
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
                            this.showAddBookmarkDialog = false;
                        }
                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/MenuSheet.ets", line: 1368, col: 11 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: (): void => {
                                this.showAddBookmarkDialog = false;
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
                            this.submitAddBookmark();
                        }
                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/MenuSheet.ets", line: 1374, col: 11 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: (): void => {
                                this.submitAddBookmark();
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
        Stack.pop();
    }
    // 原版同款：扫码入口。系统 ScanKit 优先，能力缺失时交给宿主弹自建取景器
    private startScan(): void {
        if (!canUseSystemScanner()) {
            this.onOpenHarmonyScan();
            return;
        }
        const context = this.getUIContext().getHostContext() as common.UIAbilityContext;
        if (context === undefined) {
            return;
        }
        this.onClose();
        scanWithSystem(context).then((attempt: ScanAttempt) => {
            if (attempt.outcome === ScanOutcome.UNAVAILABLE) {
                this.onOpenHarmonyScan();
                return;
            }
            const target = resolveScanTarget(attempt.text, this.settings.engineKey, this.settings.activeEngineTemplate());
            if (target !== '') {
                this.tabStore.navigate(target);
            }
        });
    }
    private applyClearData(): void {
        const selected = this.clearDataSelection;
        // 缓存（原版 h0.a bit1：b0.k Http缓存 + b0.o 内核缓存目录 + cVar.t 脚本资源白名单）
        if (selected[0]) {
            try {
                webview.WebviewController.removeAllCache(true);
            }
            catch (error) {
                console.error('clear web cache failed');
            }
            this.clearAppCache();
            const ctx = this.getUIContext().getHostContext();
            if (ctx !== undefined) {
                pruneScriptCaches(ctx);
            }
        }
        // 历史
        if (selected[1]) {
            BrowserDb.getInstance().clearHistory().catch((error: BusinessError) => {
                console.error(`clear history failed: ${error.message}`);
            });
            this.settings.clearSearchHistory();
        }
        // 关闭的标签页
        if (selected[2]) {
            AppStorage.setOrCreate('uia_undo_close_url', '');
        }
        // 网页存储
        if (selected[3]) {
            try {
                webview.WebStorage.deleteAllData();
            }
            catch (error) {
                console.error('clear web storage failed');
            }
        }
        // Cookies (登录状态)
        if (selected[4]) {
            webview.WebCookieManager.clearAllCookies().catch((error: BusinessError) => {
                console.error(`clear cookies failed: ${error.message}`);
            });
        }
        // 应用缓存
        if (selected[5]) {
            this.clearAppCache();
        }
        // 原版 l.I0(i10)：确认后持久化本次勾选（cleardata2）；
        // 「表单数据」位2已从 UI 移除，保留原存储值以保证与安卓端备份互操作
        let flags = this.settings.clearData2 & 2;
        for (let i = 0; i < CLEAR_DATA_BITS.length; i++) {
            if (selected[i]) {
                flags |= CLEAR_DATA_BITS[i];
            }
        }
        this.settings.setClearData2(flags);
        this.getUIContext().getPromptAction().showToast({ message: { "id": 16777326, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: 1500 });
    }
    private clearAppCache(): void {
        const context = this.getUIContext().getHostContext();
        if (context === undefined) {
            return;
        }
        clearAllCache(context);
    }
    private menuAction(id: string): void {
        switch (id) {
            case 'bookmarks':
                this.onOpenPage('bookmarks');
                break;
            case 'history':
                this.onOpenPage('history');
                break;
            case 'downloads':
                this.onOpenPage('downloads');
                break;
            case 'incognito':
                this.openIncognito();
                break;
            case 'share':
                this.onClose();
                this.onShare();
                break;
            case 'add_bookmark':
                this.addBookmark();
                break;
            // 原版行为：电脑模式切换当前站点桌面版标识（O9 case 8），toast「电脑模式 已开启/已关闭」
            case 'pc_mode':
                this.togglePcMode();
                break;
            // 工具箱即往后翻一页（与原版一致：菜单整体翻页，不存在独立的二级面板）；
            // 末页回绕到第 0 页（原版 i8/k m3：i11>=size→0、currentIndex→0）
            case 'toolbox': {
                const pageCount = this.chunk(this.mainItemIds(), 10).length;
                if (this.pageIndex >= pageCount - 1) {
                    this.swiperController.changeIndex(0, true);
                }
                else {
                    this.swiperController.showNext();
                }
                break;
            }
            case 'settings':
                this.onOpenPage('settings');
                break;
            // 原版 O9 case 1：点击直接切换夜间模式；长按 P9 → 夜间模式设置页
            case 'night_mode':
                this.toggleNightMode();
                break;
            case 'customize_menu':
                this.onClose();
                this.onOpenPage('menuCustom');
                break;
            case 'refresh_page':
                this.refreshCurrent();
                break;
            case 'res_sniffer':
                this.sniffResources();
                break;
            case 'find':
                this.onClose();
                this.onFindInPage();
                break;
            case 'offline':
                this.onOpenPage('offlinePage');
                break;
            case 'translate':
                // v7.5.0 对齐（原版菜单 id15 → W9）：触发内置整页翻译引擎
                this.onClose();
                triggerTranslateEngine();
                break;
            case 'add_to_desktop':
                this.addToDesktop();
                break;
            case 'script':
                this.scriptMenuAction();
                break;
            // 原版 k6.O9 case28（k6.java:5283-5289）：点击切换广告拦截开关 + 持久化 + 刷新当前页 + toast「广告拦截 已开启/已关闭」
            case 'adblock':
                this.toggleAdBlock();
                break;
            case 'ai':
                this.onClose();
                this.onOpenAi();
                break;
            case 'print':
                this.printPage();
                break;
            case 'netlog':
                // 原版 na.r1：F0(tabId)==-1 或 d8.d.f(tabId) 为空 → toast u.R8 不打开日志页
                if (this.tabStore.current().networkLogs.length === 0) {
                    this.onClose();
                    this.getUIContext().getPromptAction().showToast({
                        message: { "id": 16777471, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: 2500
                    });
                    break;
                }
                this.onOpenPage('netLog');
                break;
            case 'ua':
                this.showUaDialog = true;
                break;
            // 原版行为：菜单内直达当前站点/全局网站设定页
            case 'site_settings':
                this.onOpenPage('siteSettings');
                break;
            // 原版行为：抽取正文进入阅读模式
            case 'reading_mode':
                this.onClose();
                this.onOpenReader();
                break;
            // 原版行为：直接拉起扫码，结果按网址/搜索词处理
            case 'scan_qr':
                this.startScan();
                break;
            // v7.5.0 新增（原版 FreeSelectController）：进入自由复制模式，下次点按选中文本块
            case 'free_select':
                this.onClose();
                this.onFreeSelect();
                break;
            // 原版 i8/k z3() flags&1 → k6.O9 case29 → qb(false,0) 快捷滑条弹窗
            case 'font_size':
                this.openFontDialog();
                break;
            // 原版行为：弹出与设置页一致的清除数据多选框
            case 'clear_data':
                this.showClearDataDialog = true;
                break;
            // 原版 na.i2：新标签查看网页源码（SDK<21 同款 outerHTML 方案落盘 file:// 打开）
            case 'view_source':
                this.viewSource();
                break;
            // 原版 i3/k6:2806：切换全屏（沉浸系统栏），toast「全屏 已开启/已关闭」
            case 'fullscreen':
                this.toggleFullScreen();
                break;
            // 原版 e8/i.java:354：图片三态（有图/无图/仅 Wi-Fi 有图）
            case 'image_mode':
                this.showImageModeDialog = true;
                break;
            // 原版 C9/k6:3671：注入元素选择器标记广告
            case 'mark_ad':
                this.markAd();
                break;
            // 原版 Q7→s3：举报网站（POST ra.viayoo.com）
            case 'report_site':
                this.openReportDialog();
                break;
            // 原版 ya/k6:8291：隐式 Want 交由其它应用打开链接
            case 'open_with':
                this.openWith();
                break;
            // 原版 bb/k6:6074：游戏模式（隐藏工具栏，双击返回退出）
            case 'game_mode':
                this.toggleGameMode();
                break;
            // 原版读取正文朗读
            case 'read_aloud':
                this.readAloud();
                break;
            // 原版 f4/k6:2672：屏幕方向四选一，toast「已设置 屏幕方向 为 X」
            case 'screen_orientation':
                this.orientationIndex = Math.max(0, Math.min(3, this.settings.orientation - 1));
                this.showOrientationDialog = true;
                break;
            // 原版 Q7→x8：添加主页收藏（弹标题/网址编辑框，确认入书签）
            case 'add_home_fav':
                this.openAddHomeFavDialog();
                break;
            default:
                // 死分支：39 个菜单 id 均已有 case（save 在 MainCell 单独处理），仅为穷尽兜底
                if (this.tabStore.current().isHomePage()) {
                    this.homePageGuard();
                }
                else {
                    this.getUIContext().getPromptAction().showToast({ message: { "id": 16777410, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: 1500 });
                }
                break;
        }
    }
    DotsBar(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            // 原版 m1.java：半径 2dp、间距 4dp、仅一页时不渲染；m1 自身高 4dp（onMeasure
            // 半径×2），上/下边距 = 布局1（贴顶）? 4/2 : 2/4（g8/k.A1 A1:152 B/t）；
            // 选中色 = 主题 accent（attr ab），未选中 = #40808080（color a8）
            if (this.chunk(this.mainItemIds(), 10).length > 1) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Row.create({ space: 4 });
                        Row.width('100%');
                        Row.justifyContent(FlexAlign.Center);
                        Row.height(4);
                        Row.margin({
                            top: this.menuLayout() === 1 ? 4 : 2,
                            bottom: this.menuLayout() === 1 ? 2 : 4
                        });
                    }, Row);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        ForEach.create();
                        const forEachItemGenFunction = (_item, index: number) => {
                            const _ = _item;
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Circle.create({ width: 4, height: 4 });
                                Circle.fill(index === this.pageIndex ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : '#40808080');
                            }, Circle);
                        };
                        this.forEachUpdateFunction(elmtId, this.chunk(this.mainItemIds(), 10), forEachItemGenFunction, (_: string[], index: number) => `dot_${index}`, true, true);
                    }, ForEach);
                    ForEach.pop();
                    Row.pop();
                });
            }
            else // 菜单条目内容（GridCellBody 主体抽出，便于按描述类型分支挂 accessibilityText——
             {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
    }
    // 菜单条目内容（GridCellBody 主体抽出，便于按描述类型分支挂 accessibilityText——
    // 该属性重载只收 string / Resource 单类型，不接受联合）
    CellContent(icon: Resource, iconColor: ResourceColor, iconName: string, label: Resource, labelOverride: ResourceStr | null, labelColor: ResourceColor | null, textZoom: number, parent = null) {
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new ViaIcon(this, { icon: icon, iconSize: 24, iconColor: iconColor, iconName: iconName }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/MenuSheet.ets", line: 1689, col: 5 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            icon: icon,
                            iconSize: 24,
                            iconColor: iconColor,
                            iconName: iconName
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        icon: icon, iconSize: 24, iconColor: iconColor, iconName: iconName
                    });
                }
            }, { name: "ViaIcon" });
        }
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(labelOverride === null ? label : labelOverride);
            Text.fontSize(11 * textZoom / 100);
            Text.fontColor(labelColor === null ? { "id": 16777914, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : labelColor);
            Text.maxLines(2);
        }, Text);
        Text.pop();
    }
    GridCellBody(icon: Resource, label: Resource, enabled: boolean, action: () => void, longPress: () => void = () => { }, iconColor: ResourceColor = { "id": 16777913, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, labelOverride: ResourceStr | null = null, labelColor: ResourceColor | null = null, accessibilityText: string = '', iconName: string = '', parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (accessibilityText === '') {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        // 原版 h8/c.java:48：菜单条目描述默认 = 条目标签（aVar.a()）
                        Column.create({ space: 4 });
                        // 原版 h8/c.java:48：菜单条目描述默认 = 条目标签（aVar.a()）
                        Column.width('100%');
                        // 原版 h8/c.java:48：菜单条目描述默认 = 条目标签（aVar.a()）
                        Column.height('100%');
                        // 原版 h8/c.java:48：菜单条目描述默认 = 条目标签（aVar.a()）
                        Column.justifyContent(FlexAlign.Center);
                        // 原版 h8/c.java:48：菜单条目描述默认 = 条目标签（aVar.a()）
                        Column.alignItems(HorizontalAlign.Center);
                        // 原版 h8/c.java:48：菜单条目描述默认 = 条目标签（aVar.a()）
                        Column.opacity(enabled ? 1 : 0.35);
                        // 原版 h8/c.java:48：菜单条目描述默认 = 条目标签（aVar.a()）
                        Column.accessibilityText(label);
                        // 原版 h8/c.java:48：菜单条目描述默认 = 条目标签（aVar.a()）
                        Column.onClick(() => {
                            if (enabled) {
                                action();
                            }
                        });
                        globalThis.Gesture.create(GesturePriority.Parallel, GestureMask.Normal);
                        LongPressGesture.create({ repeat: false, duration: 400 });
                        LongPressGesture.onAction(() => {
                            if (enabled) {
                                longPress();
                            }
                        });
                        LongPressGesture.pop();
                        globalThis.Gesture.pop();
                    }, Column);
                    this.CellContent.bind(this)(icon, iconColor, iconName, label, labelOverride, labelColor, this.settings.textZoom);
                    // 原版 h8/c.java:48：菜单条目描述默认 = 条目标签（aVar.a()）
                    Column.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Column.create({ space: 4 });
                        Column.width('100%');
                        Column.height('100%');
                        Column.justifyContent(FlexAlign.Center);
                        Column.alignItems(HorizontalAlign.Center);
                        Column.opacity(enabled ? 1 : 0.35);
                        Column.accessibilityText(accessibilityText);
                        Column.onClick(() => {
                            if (enabled) {
                                action();
                            }
                        });
                        globalThis.Gesture.create(GesturePriority.Parallel, GestureMask.Normal);
                        LongPressGesture.create({ repeat: false, duration: 400 });
                        LongPressGesture.onAction(() => {
                            if (enabled) {
                                longPress();
                            }
                        });
                        LongPressGesture.pop();
                        globalThis.Gesture.pop();
                    }, Column);
                    this.CellContent.bind(this)(icon, iconColor, iconName, label, labelOverride, labelColor, this.settings.textZoom);
                    Column.pop();
                });
            }
        }, If);
        If.pop();
    }
    // 原版 g8/k.A1（A1:153,160-171）：底部行高 = f.d(w7.n.f13749b) = dimen b = 48dp；
    // 两个图标 ImageView height MATCH_PARENT + padding 13dp（dimen a）→ 图标本体 ≈ 22dp
    BottomRow(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.height(48);
            Row.alignItems(VerticalAlign.Center);
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 原版底部行：Space(weight3) + 退出(weight1) + 关闭(weight1)（g8/k.A1:159-174）
            Blank.create();
            // 原版底部行：Space(weight3) + 退出(weight1) + 关闭(weight1)（g8/k.A1:159-174）
            Blank.layoutWeight(3);
        }, Blank);
        // 原版底部行：Space(weight3) + 退出(weight1) + 关闭(weight1)（g8/k.A1:159-174）
        Blank.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.layoutWeight(1);
            Column.height(48);
            Column.justifyContent(FlexAlign.Center);
            Column.alignItems(HorizontalAlign.Center);
            Column.accessibilityText({ "id": 16777578, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.onClick(() => {
                this.exitApp();
            });
        }, Column);
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new ViaIcon(this, { icon: { "id": 16777994, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 22, iconColor: { "id": 16777913, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/MenuSheet.ets", line: 1755, col: 9 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            icon: { "id": 16777994, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            iconSize: 22,
                            iconColor: { "id": 16777913, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        icon: { "id": 16777994, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 22, iconColor: { "id": 16777913, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                    });
                }
            }, { name: "ViaIcon" });
        }
        Column.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.layoutWeight(1);
            Column.height(48);
            Column.justifyContent(FlexAlign.Center);
            Column.alignItems(HorizontalAlign.Center);
            Column.accessibilityText({ "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.onClick(() => {
                this.onClose();
            });
        }, Column);
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new ViaIcon(this, { icon: { "id": 16777992, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 22, iconColor: { "id": 16777913, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/MenuSheet.ets", line: 1768, col: 9 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            icon: { "id": 16777992, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            iconSize: 22,
                            iconColor: { "id": 16777913, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        icon: { "id": 16777992, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 22, iconColor: { "id": 16777913, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                    });
                }
            }, { name: "ViaIcon" });
        }
        Column.pop();
        Row.pop();
    }
    private shortcutTid: string;
    private addToDesktop(): void {
        const tab = this.tabStore.current();
        if (tab.isHomePage()) {
            this.homePageGuard();
            return;
        }
        const context = this.getUIContext().getHostContext() as common.UIAbilityContext;
        this.prepareShortcutIcon(context).then(() => {
            const want: Want = {
                bundleName: context.abilityInfo.bundleName,
                moduleName: 'entry',
                abilityName: 'EntryAbility',
                parameters: { 'uiaUrl': tab.url }
            };
            const label = tab.title.trim() !== '' ? tab.title.trim() : hostOf(tab.url);
            const iconPath = `${context.filesDir}/via_shortcut_icon.png`;
            return productViewManager.checkPinShortcutPermitted(context, `via_${Date.now()}`, want, label, iconPath, '');
        }).then((result: productViewManager.CheckShortcutResult) => {
            this.shortcutTid = result.tid ?? '';
            if (this.shortcutTid === '') {
                return Promise.reject(new Error('empty tid'));
            }
            return productViewManager.requestNewPinShortcut(context, this.shortcutTid);
        }).then(() => {
            this.onClose();
        }).catch((error: BusinessError) => {
            console.error(`add shortcut failed: ${error.message}`);
        });
    }
    private prepareShortcutIcon(context: common.UIAbilityContext): Promise<void> {
        const iconPath = `${context.filesDir}/via_shortcut_icon.png`;
        return context.resourceManager.getMediaContent({ "id": 16777218, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }.id).then((content: Uint8Array) => {
            const file = fileIo.openSync(iconPath, fileIo.OpenMode.READ_WRITE | fileIo.OpenMode.CREATE | fileIo.OpenMode.TRUNC);
            return fileIo.write(file.fd, content.buffer).finally(() => {
                fileIo.closeSync(file);
            });
        }).then(() => {
            return Promise.resolve();
        });
    }
    // 原版 k6.P9 case7 → Wa() → Xa → a8.u1：添加书签弹窗
    private openAddBookmarkDialog(): void {
        const tab = this.tabStore.current();
        if (tab.isHomePage()) {
            this.homePageGuard();
            return;
        }
        this.addBookmarkTitle = tab.title !== '' ? tab.title : hostOf(tab.url);
        this.addBookmarkUrl = tab.url;
        this.showAddBookmarkDialog = true;
    }
    private submitAddBookmark(): void {
        const title = this.addBookmarkTitle.trim();
        const url = this.addBookmarkUrl.trim();
        if (title === '' || url === '') {
            return;
        }
        BrowserDb.getInstance().addBookmark(title, url).then(() => {
            this.showAddBookmarkDialog = false;
            this.onClose();
            this.getUIContext().getPromptAction().showToast({
                message: { "id": 16777315, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: 1500
            });
        }).catch((error: BusinessError) => {
            console.error(`add bookmark dialog failed: ${error.message}`);
        });
    }
    private printPage(): void {
        const tab = this.tabStore.current();
        if (tab.isHomePage()) {
            this.homePageGuard();
            return;
        }
        try {
            const adapter = tab.controller.createWebPrintDocumentAdapter(`${hostOf(tab.url)}.pdf`);
            const context = this.getUIContext().getHostContext() as common.UIAbilityContext;
            print.print('uia_print_job', adapter, null, context);
            this.onClose();
        }
        catch (error) {
            console.error('launch print failed');
        }
    }
    // 选中浏览器标识：与 UaPage 一致仅持久化 uaKey 并刷新页面
    private applyUaChoice(key: string): void {
        this.settings.setUaKey(key);
        this.showUaDialog = false;
        try {
            this.tabStore.current().controller.refresh();
        }
        catch (error) {
            console.error('refresh after ua change failed');
        }
        this.onClose();
    }
    private refreshCurrent(): void {
        if (this.tabStore.current().isHomePage()) {
            this.homePageGuard();
            return;
        }
        try {
            this.tabStore.current().controller.refresh();
            this.onClose();
        }
        catch (error) {
            console.error('refresh failed');
        }
    }
    // 资源嗅探：原版 na.t1 —— wlr 白名单页（v.qq/youku/iqiyi/mgtv/bilibili/ximalaya/film.qq）
    // 直接 toast zn「该网站不支持资源嗅探」；否则空结果提示（页面无资源时的 Snackbar 文案逐字一致）
    private sniffResources(): void {
        const tab = this.tabStore.current();
        if (tab.isHomePage()) {
            this.homePageGuard();
            return;
        }
        if (RemoteConfig.getInstance().isInWlr(tab.url)) {
            this.onClose();
            this.getUIContext().getPromptAction().showToast({ message: { "id": 16777782, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: 2500 });
            return;
        }
        const urls: string[] = [];
        // 原版 na.u1：遍历该标签全部日志取 media 类条目（不截 64，64 只是 log.html 的展示上限）
        for (let i = tab.networkLogs.length - 1; i >= 0; i--) {
            const entry = tab.networkLogs[i];
            if (entry.media) {
                urls.push(entry.url);
            }
        }
        this.onClose();
        if (urls.length > 0) {
            this.onOpenMedia(urls);
            return;
        }
        this.getUIContext().getPromptAction().showToast({ message: { "id": 16777781, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: 2500 });
    }
    // 原版 k6.O9 case 8：切换全局 requestdesktopsite、保存并刷新当前页；首页也可切换
    private togglePcMode(): void {
        const next = this.settings.desktopAllSites !== 1;
        this.settings.setDesktopAllSites(next ? 1 : 0);
        this.getUIContext().getPromptAction().showToast({
            message: `${this.getUIContext().getHostContext()!.resourceManager.getStringSync({ "id": 16777728, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }.id)} ${next ? '已开启' : '已关闭'}`,
            duration: 1500
        });
        try {
            const tab = this.tabStore.current();
            if (!tab.isHomePage()) {
                tab.controller.refresh();
            }
        }
        catch (error) {
            console.error('refresh after pc mode toggle failed');
        }
        this.onClose();
    }
    private hidden(id: string): boolean {
        return this.settings.menuHidden.indexOf(id) >= 0;
    }
    private homePageGuard(): void {
        this.onClose();
        this.getUIContext().getPromptAction().showToast({ message: { "id": 16777487, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: 1500 });
    }
    // 原版 k6.cb()：!隐身→A8() 进入；已隐身且标签>1→确认框（关闭/保留）；否则 l8(true) 退出
    private openIncognito(): void {
        this.onClose();
        if (!this.tabStore.sessionIncognito) {
            this.tabStore.sessionIncognito = true;
            this.tabStore.newTab(true);
            this.getUIContext().getPromptAction().showToast({ message: { "id": 16777402, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: 1500 });
            // 原版 k6.A8()（k6.java:3592-3601）进入隐身前调用 g0.j() 标签栈回弹
            emitter.emit({ eventId: TAB_BOUNCE_EVENT_ID });
            return;
        }
        const incognitoCount = this.tabStore.incognitoTabCount();
        if (incognitoCount > 1) {
            showViaConfirm(this.getUIContext(), {
                title: { "id": 16777330, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                message: { "id": 16777405, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                primaryButton: {
                    value: { "id": 16777331, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                    action: () => {
                        this.exitIncognito(true);
                    }
                },
                secondaryButton: {
                    value: { "id": 16777447, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                    action: () => {
                        this.exitIncognito(false);
                    }
                },
                cancel: () => {
                }
            });
            return;
        }
        this.exitIncognito(false);
    }
    // 原版 l8(close)：close=关闭全部隐身标签后退出；否则保留标签仅退出会话；toast la「退出隐身浏览」
    private exitIncognito(close: boolean): void {
        this.tabStore.exitIncognitoSession(close);
        this.getUIContext().getPromptAction().showToast({ message: { "id": 16777404, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: 1500 });
    }
    private exitApp(): void {
        this.tabStore.snapshot(this.settings);
        this.settings.persistAdBlockTotal();
        const context = this.getUIContext().getHostContext() as common.UIAbilityContext;
        context.terminateSelf();
    }
    private addBookmark(): void {
        const tab = this.tabStore.current();
        if (tab.isHomePage()) {
            return;
        }
        const title = tab.title !== '' ? tab.title : hostOf(tab.url);
        BrowserDb.getInstance().addBookmark(title, tab.url).then(() => {
            this.onClose();
            this.getUIContext().getPromptAction().showToast({ message: { "id": 16777315, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: 1500 });
        }).catch((error: BusinessError) => {
            console.error(`add bookmark failed: ${error.message}`);
        });
    }
    // 原版 h8/c 绑定：contentDescription =「夜间模式 已开启/已关闭」（i8/k x3 → a1(lr/lq, ae)）
    private nightAccessibilityText(): string {
        const context = this.getUIContext().getHostContext();
        if (context === undefined) {
            return '';
        }
        const id = this.settings.isNightActive() ? { "id": 16777483, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }.id : { "id": 16777482, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }.id;
        return context.resourceManager.getStringSync(id);
    }
    // 夜间模式：点击切换（原版 O9 case1 → T0/Ib），进入跟随态时 toast「跟随系统暗模式已启用」
    private toggleNightMode(): void {
        this.onClose();
        const follow = this.settings.toggleNightMode();
        if (follow) {
            this.getUIContext().getPromptAction().showToast({ message: { "id": 16777479, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: 1500 });
        }
    }
    // 广告拦截：点击切换开关 + 刷新当前页 + toast（原版 k6.O9 case28，k6.java:5283-5289）
    private toggleAdBlock(): void {
        this.onClose();
        const next = !this.settings.adBlockOn;
        this.settings.setAdBlockOn(next);
        try {
            this.tabStore.current().controller.refresh();
        }
        catch (error) {
            console.error('refresh after adblock toggle failed');
        }
        const context = this.getUIContext().getHostContext();
        if (context !== undefined) {
            const template = context.resourceManager.getStringSync((next ? { "id": 16777826, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777825, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }).id);
            const label = context.resourceManager.getStringSync({ "id": 16777223, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }.id);
            this.getUIContext().getPromptAction().showToast({ message: `${label} ${template}`, duration: 1500 });
        }
    }
    // 原版 na.i2()：查看源码。URL 为空 → toast（M1「仅支持 http/https 开头的网址」）；
    // 否则 outerHTML 快照按原版 SDK<21 骨架落盘，新标签插入当前标签之后并选中。
    private viewSource(): void {
        const tab = this.tabStore.current();
        const context = this.getUIContext().getHostContext() as common.UIAbilityContext;
        if (context === undefined) {
            return;
        }
        const opened: boolean = ViewSource.open(context, tab, this.tabStore);
        if (!opened) {
            this.getUIContext().getPromptAction().showToast({
                message: { "id": 16777864, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: 2000
            });
            return;
        }
        this.onClose();
    }
    // 全屏：切换沉浸（隐藏状态栏），toast「全屏 已开启/已关闭」
    private toggleFullScreen(): void {
        const next = !this.settings.fullScreen;
        this.settings.setFullScreen(next);
        const win = AppStorage.get<window.Window>('mainWindow');
        if (win !== undefined) {
            applyStatusBarVisible(win, !next);
            setTimeout(() => {
                UiInsets.getInstance().refresh(win);
            }, 200);
        }
        this.getUIContext().getPromptAction().showToast({
            message: next ? { "id": 16777418, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777417, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            duration: 1500
        });
        this.onClose();
    }
    // 原版 k6.Z4（c8/k6.java:2548）：选中项写位（0 有图=U(false)T(true) / 1 无图=U(false)T(false) /
    // 2 仅 Wi-Fi=U(true)T(true)）→ 持久化 g0 → 工具栏刷新 m1(true) → toast 所选项文案。
    // 原版不重载当前页（na.n1 → r4/d.t 仅应用 WebView 设置，无 reload）
    private applyImageMode(index: number): void {
        this.settings.setWifiOnlyImages(index === 2);
        this.settings.setNoImage(index === 1);
        this.showImageModeDialog = false;
        const labels: Resource[] = [
            { "id": 16777436, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            { "id": 16777437, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            { "id": 16777438, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
        ];
        this.getUIContext().getPromptAction().showToast({ message: labels[index], duration: 1500 });
        this.onClose();
    }
    // 标记广告：非 http(s) 提示（dc），随后注入选择器
    private markAd(): void {
        const tab = this.tabStore.current();
        if (tab.isHomePage()) {
            this.homePageGuard();
            return;
        }
        if (!tab.url.startsWith('http')) {
            this.getUIContext().getPromptAction().showToast({
                message: { "id": 16777465, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                duration: 1500
            });
            return;
        }
        try {
            tab.controller.runJavaScript(MARK_AD_INJECT_JS);
            this.onClose();
        }
        catch (error) {
            console.error('inject mark ad failed');
        }
    }
    private openReportDialog(): void {
        const tab = this.tabStore.current();
        if (tab.isHomePage()) {
            this.homePageGuard();
            return;
        }
        this.reportFlag1 = false;
        this.reportFlag2 = false;
        this.reportFlag3 = false;
        this.reportRemarks = '';
        this.showReportDialog = true;
    }
    // 原版 s3：POST {url, reason(位1/2/4), title?, note?, locale}
    private submitReport(): void {
        const tab = this.tabStore.current();
        if (tab.url === '') {
            return;
        }
        let reason = 0;
        if (this.reportFlag1) {
            reason = reason | 1;
        }
        if (this.reportFlag2) {
            reason = reason | 2;
        }
        if (this.reportFlag3) {
            reason = reason | 4;
        }
        const note = this.reportRemarks.trim();
        if (reason === 0 && note === '') {
            return;
        }
        const body: Record<string, Object> = {
            'url': tab.url,
            'reason': reason,
            'locale': i18n.System.getSystemLanguage()
        };
        if (tab.title !== '') {
            body['title'] = tab.title;
        }
        if (note !== '') {
            body['note'] = note;
        }
        const client = http.createHttp();
        client.request(REPORT_ENDPOINT, {
            method: http.RequestMethod.POST,
            header: {
                'Authorization': REPORT_TOKEN,
                'Content-Type': 'application/json; charset=UTF-8'
            },
            extraData: JSON.stringify(body)
        }).then(() => {
            client.destroy();
            this.showReportDialog = false;
            this.getUIContext().getPromptAction().showToast({ message: { "id": 16777779, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: 1500 });
            this.onClose();
        }).catch((error: BusinessError) => {
            client.destroy();
            console.error(`report failed: ${error.code}`);
        });
    }
    // 其它应用打开：隐式 Want，失败 toast p5
    private openWith(): void {
        const tab = this.tabStore.current();
        if (tab.isHomePage()) {
            this.homePageGuard();
            return;
        }
        const context = this.getUIContext().getHostContext() as common.UIAbilityContext;
        const want: Want = {
            action: 'ohos.want.action.viewData',
            uri: tab.url,
            type: 'text/html'
        };
        context.startAbility(want).then(() => {
            this.onClose();
        }).catch((error: BusinessError) => {
            console.error(`open with failed: ${error.code}`);
            this.getUIContext().getPromptAction().showToast({
                message: { "id": 16777498, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                duration: 1500
            });
        });
    }
    private toggleGameMode(): void {
        const next = !this.settings.gameMode;
        this.settings.setGameMode(next);
        this.getUIContext().getPromptAction().showToast({
            message: next ? { "id": 16777421, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777420, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            duration: 2000
        });
        this.onClose();
    }
    // 朗读网页：交由主页处理（原版 va()：抽取正文 → j8 朗读管线）
    private readAloud(): void {
        this.onReadAloud();
        this.onClose();
    }
    private applyOrientationChoice(index: number): void {
        this.settings.setOrientation(index + 1);
        const context = this.getUIContext().getHostContext();
        if (context !== undefined) {
            applyOrientationSetting(context);
        }
        this.showOrientationDialog = false;
        const labels: Resource[] = [
            { "id": 16777502, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            { "id": 16777499, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            { "id": 16777501, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            { "id": 16777500, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
        ];
        const resourceContext = this.getUIContext().getHostContext();
        if (resourceContext !== undefined) {
            const template = resourceContext.resourceManager.getStringSync({ "id": 16777503, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }.id);
            const label = resourceContext.resourceManager.getStringSync(labels[index].id);
            this.getUIContext().getPromptAction().showToast({ message: template.replace('%s', label), duration: 1500 });
        }
        this.onClose();
    }
    private openAddHomeFavDialog(): void {
        const tab = this.tabStore.current();
        if (tab.isHomePage()) {
            this.homePageGuard();
            return;
        }
        this.addHomeFavTitle = tab.title !== '' ? tab.title : hostOf(tab.url);
        this.addHomeFavUrl = tab.url;
        this.showAddHomeFavDialog = true;
    }
    private submitAddHomeFav(): void {
        const title = this.addHomeFavTitle.trim();
        const url = this.addHomeFavUrl.trim();
        if (title === '' || url === '') {
            return;
        }
        const db = BrowserDb.getInstance();
        db.listHomeFavs().then((items) => {
            // 主页收藏为独立表（与书签分开）
            db.addHomeFav(title, url, '', items.length).then(() => {
                this.showAddHomeFavDialog = false;
                this.onClose();
                this.getUIContext().getPromptAction().showToast({ message: { "id": 16777428, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: 1500 });
            });
        }).catch((error: BusinessError) => {
            console.error(`add home fav failed: ${error.message}`);
        });
    }
    rerender() {
        this.updateDirtyElements();
    }
}
