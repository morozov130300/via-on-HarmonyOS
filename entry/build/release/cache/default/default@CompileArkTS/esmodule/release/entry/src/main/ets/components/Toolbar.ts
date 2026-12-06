if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import type { TabItem } from '../common/Types';
import { TabStore } from "@normalized:N&&&entry/src/main/ets/common/TabStore&";
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { AddressBar } from "@normalized:N&&&entry/src/main/ets/components/AddressBar&";
import { ViaIcon } from "@normalized:N&&&entry/src/main/ets/components/ViaIcon&";
import type common from "@ohos:app.ability.common";
import emitter from "@ohos:events.emitter";
import { toolbarBackgroundColor, homeWallpaperThrough } from "@normalized:N&&&entry/src/main/ets/common/ChromeColors&";
import { BEZIER_0202_CURVE } from "@normalized:N&&&entry/src/main/ets/common/Transitions&";
// 原版 g0.j() 的触发事件：k6.A8()（进隐身）与 k6.b0()（标签事件且标签数>1）两处。
// 退出隐身 l8() 原版不调用，禁止在此路径触发。
export const TAB_BOUNCE_EVENT_ID: number = 30002;
export { toolbarBackgroundColor } from "@normalized:N&&&entry/src/main/ets/common/ChromeColors&";
const BAR_HEIGHT: number = 48;
// 原版 dimens a=13dp 内边距 → 88px(@4x)=22dp 图标本体
const ICON_SIZE: number = 22;
export class Toolbar extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.initParam("tab", (params && "tab" in params) ? params.tab : undefined);
        this.initParam("embedAddress", (params && "embedAddress" in params) ? params.embedAddress : false);
        this.onOpenSearch = "onOpenSearch" in params ? params.onOpenSearch : () => { };
        this.onOpenBookmarks = "onOpenBookmarks" in params ? params.onOpenBookmarks : () => { };
        this.onBookmarkDialog = "onBookmarkDialog" in params ? params.onBookmarkDialog : () => { };
        this.onOpenHistory = "onOpenHistory" in params ? params.onOpenHistory : () => { };
        this.onSiteInfoLong = "onSiteInfoLong" in params ? params.onSiteInfoLong : () => { };
        this.onBack = "onBack" in params ? params.onBack : () => { };
        this.onForward = "onForward" in params ? params.onForward : () => { };
        this.onHome = "onHome" in params ? params.onHome : () => { };
        this.onTabs = "onTabs" in params ? params.onTabs : () => { };
        this.onMenu = "onMenu" in params ? params.onMenu : () => { };
        this.onAddressTap = "onAddressTap" in params ? params.onAddressTap : () => { };
        this.onOpenMedia = "onOpenMedia" in params ? params.onOpenMedia : (urls: string[]) => {
        };
        this.onCommand = "onCommand" in params ? params.onCommand : (cmd: string) => {
        };
        this.tabStore = TabStore.getInstance();
        this.settings = AppSettings.getInstance();
        this.swipeOffset = 0;
        this.swipePreviewCur = -1;
        this.swipeDir = 0;
        this.swipeDistance = 84;
        this.barWidth = 0;
        this.tabBounceY = 0;
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.resetParam("tab", (params && "tab" in params) ? params.tab : undefined);
        this.resetParam("embedAddress", (params && "embedAddress" in params) ? params.embedAddress : false);
        this.onOpenSearch = "onOpenSearch" in params ? params.onOpenSearch : () => { };
        this.onOpenBookmarks = "onOpenBookmarks" in params ? params.onOpenBookmarks : () => { };
        this.onBookmarkDialog = "onBookmarkDialog" in params ? params.onBookmarkDialog : () => { };
        this.onOpenHistory = "onOpenHistory" in params ? params.onOpenHistory : () => { };
        this.onSiteInfoLong = "onSiteInfoLong" in params ? params.onSiteInfoLong : () => { };
        this.onBack = "onBack" in params ? params.onBack : () => { };
        this.onForward = "onForward" in params ? params.onForward : () => { };
        this.onHome = "onHome" in params ? params.onHome : () => { };
        this.onTabs = "onTabs" in params ? params.onTabs : () => { };
        this.onMenu = "onMenu" in params ? params.onMenu : () => { };
        this.onAddressTap = "onAddressTap" in params ? params.onAddressTap : () => { };
        this.onOpenMedia = "onOpenMedia" in params ? params.onOpenMedia : (urls: string[]) => {
        };
        this.onCommand = "onCommand" in params ? params.onCommand : (cmd: string) => {
        };
        this.swipeOffset = 0;
        this.swipePreviewCur = -1;
        this.barWidth = 0;
        this.tabBounceY = 0;
        this.resetComputed("toolbarAccent");
    }
    @Param
    readonly tab: TabItem;
    // 原版 g0.f()/k()：地址栏内嵌进工具栏首槽（应用布局 1/2），否则独立成行（布局 0/3）
    @Param
    readonly embedAddress: boolean;
    @Event
    onOpenSearch: () => void;
    @Event
    onOpenBookmarks: () => void;
    // 原版 W9()：打开书签快捷选择对话框（工具栏动作 30）
    @Event
    onBookmarkDialog: () => void;
    @Event
    onOpenHistory: () => void;
    @Event
    onSiteInfoLong: () => void;
    @Event
    onBack: () => void;
    @Event
    onForward: () => void;
    @Event
    onHome: () => void;
    @Event
    onTabs: () => void;
    @Event
    onMenu: () => void;
    @Event
    onAddressTap: () => void;
    @Event
    onOpenMedia: (urls: string[]) => void;
    // 原版 v4.b 动作中需要页面级能力的项，由 Index 统一分发
    @Event
    onCommand: (cmd: string) => void;
    private tabStore: TabStore;
    private settings: AppSettings;
    @Local
    swipeOffset: number;
    // 原版 k6.B1：横滑预览方向（0 无 / -1 上一标签 / +1 下一标签），预览时标签图标 alpha 0.15（g0.l）
    @Local
    swipePreviewCur: number;
    private swipeDir: number;
    // 原版 DragContainer：拖拽距离 84dp，比例 |f10| > 0.8 触发（k6.W4）
    private swipeDistance: number;
    @Local
    barWidth: number;
    // 原版 g0.j()：标签栈 translationY 回弹（0 → -0.3*height → 0，280ms，0.2/0.2/0.8/0.8）
    @Local
    tabBounceY: number;
    private toolbarBg(): ResourceColor {
        // 原版 Z7 z13&&zB9：主页有背景图时工具栏背景全透明，壁纸透出
        if (homeWallpaperThrough(this.tab, this.settings)) {
            return Color.Transparent;
        }
        return toolbarBackgroundColor(this.tab, this.settings);
    }
    // 原版 k6.Z7（change color）三分支：工具栏图标/标签数着色
    //   夜间(zD) → color u = #9F9F9F
    //   非夜间且工具栏背景偏亮（y.C 亮度>=192）→ color t = #232323
    //   其余（非夜间暗背景）→ 白色
    // @Computed 保证图标 Text 同一次取值——普通方法在 build 中各元素独立求值，
    // colorMode 这类非状态量变化时 Text 不会重算（曾出现图标白/数字仍 #232323 的分裂）。
    @Computed
    get toolbarAccent(): ResourceColor {
        const epoch: number = this.settings.colorEpoch;
        if (epoch < 0) {
            return '#FFFFFF';
        }
        if (this.settings.isNightActive()) {
            return '#9F9F9F';
        }
        const bg = this.toolbarBg();
        let hex = '';
        if (typeof bg === 'string') {
            hex = bg;
        }
        else if (typeof bg === 'object' && (bg as Resource).id !== undefined) {
            // Resource 色（home_bg）：按应用当前 colorMode 实际解析值判亮度。
            // 夜间分支只拦 isNightActive()（nightMode2 1/3）；「夜间关 + 系统深色」时
            // 应用 colorMode 仍跟随系统为深色，home_bg 解析为 #1C1B1D——
            // 若像旧实现硬编码 #FFFFFF 判亮，会算出 #232323 深图标叠深底 → 按钮全部隐形。
            hex = this.resolveResourceHex(bg as Resource);
        }
        hex = hex.replace('#', '');
        if (hex.length === 8) {
            hex = hex.substring(2);
        }
        if (hex.length === 6) {
            const r = parseInt(hex.substring(0, 2), 16);
            const g = parseInt(hex.substring(2, 4), 16);
            const b = parseInt(hex.substring(4, 6), 16);
            if (r * 0.299 + g * 0.587 + b * 0.114 >= 192) {
                return '#232323';
            }
        }
        return '#FFFFFF';
    }
    // 解析 Resource 颜色在**当前应用 colorMode** 下的实际 #RRGGBB（ChromeColors 同口径）
    private resolveResourceHex(res: Resource): string {
        try {
            const ctx = this.getUIContext().getHostContext() as common.UIAbilityContext;
            // FAQ faqs-arkui-354：传完整 Resource 不按深浅色限定词解析，传 res.id 才会
            const argb = ctx.resourceManager.getColorSync(res.id);
            const r = (argb >> 16) & 0xFF;
            const g = (argb >> 8) & 0xFF;
            const b = argb & 0xFF;
            const to2 = (v: number): string => v.toString(16).padStart(2, '0');
            return `#${to2(r)}${to2(g)}${to2(b)}`;
        }
        catch (error) {
            return '#FFFFFF';
        }
    }
    // 原版 g0.m()：按宽度决定返回/前进是否显示及地址槽权重
    private wideBar(): boolean {
        if (!this.embedAddress) {
            return true;
        }
        const w = this.barWidth;
        if (w <= 0) {
            return false;
        }
        const col = w < 420 ? w / 7 : w > 900 ? 72 : 60;
        return w / (col <= 0 ? 6 : col) > 8;
    }
    private addressWeight(): number {
        const w = this.barWidth;
        if (w <= 0) {
            return 4;
        }
        const col = w < 420 ? w / 7 : w > 900 ? 72 : 60;
        const cols = w / (col <= 0 ? 6 : col);
        return Math.max(Math.round(cols - 3 - (cols > 8 ? 2 : 0)), 1);
    }
    private tabCountText(): string {
        const count = this.tabStore.tabs.length;
        return count <= 99 ? String(count) : ':)';
    }
    // 原版 g0.java:203/249 的 contentDescription：普通态播报标签总数（plurals e，
    // 鸿蒙用「N 个标签页」单元串等价）；横滑预览态播报 vr「第 %1$d 个标签，共 %2$d 个」。
    private tabAccessibilityText(): string {
        const total = this.tabStore.tabs.length;
        if (this.swipePreviewCur >= 0) {
            try {
                return this.getUIContext().getHostContext()!.resourceManager
                    .getStringSync({ "id": 16777699, "type": 10003, params: [this.swipePreviewCur, total], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }.id);
            }
            catch (error) {
                return `${this.swipePreviewCur}/${total}`;
            }
        }
        let unit: string = '';
        try {
            unit = this.getUIContext().getHostContext()!.resourceManager
                .getStringSync({ "id": 16777831, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }.id);
        }
        catch (error) {
            unit = '';
        }
        if (total > 99) {
            return String(total);
        }
        return `${total} ${unit}`;
    }
    // 原版 g0.j()：ObjectAnimator.ofFloat(f9648m, "translationY", 0, -0.3f*height, 0)
    //   .setDuration(280) + PathInterpolator(0.2,0.2,0.8,0.8)。
    // 关键帧 0 / 0.5 / 1 即两段 140ms。只动标签栈，不动整条工具栏。
    // 触发点仅两处（原版实测）：k6.A8() 进隐身、k6.b0() 标签事件且标签数>1。
    playTabBounce(): void {
        const amplitude: number = BAR_HEIGHT * 0.3;
        const frames: KeyframeState[] = [
            {
                duration: 140,
                curve: BEZIER_0202_CURVE,
                event: (): void => {
                    this.tabBounceY = -amplitude;
                }
            },
            {
                duration: 140,
                curve: BEZIER_0202_CURVE,
                event: (): void => {
                    this.tabBounceY = 0;
                }
            }
        ];
        this.getUIContext().keyframeAnimateTo({ delay: 0, iterations: 1 }, frames);
    }
    aboutToAppear(): void {
        emitter.on({ eventId: TAB_BOUNCE_EVENT_ID }, () => {
            this.playTabBounce();
        });
    }
    aboutToDisappear(): void {
        emitter.off(TAB_BOUNCE_EVENT_ID);
    }
    // 原版 g0.l(cur, total)：cur>=0 时标签数显示 "%d/%d" 且标签图标 alpha 0.15；cur<0 恢复
    private swipePreviewText(): string {
        if (this.swipePreviewCur >= 0) {
            return `${this.swipePreviewCur}/${this.tabStore.tabs.length}`;
        }
        return this.tabCountText();
    }
    // 原版 k6.W4 预览分支：|f10|>0.8 时按方向动作键映射 i10（10→-1，11→+1），
    // i11 = k()+1+i10（越下界取 total，越上界保持 1）
    private updateSwipePreview(fraction: number): void {
        let action: number = 0;
        if (Math.abs(fraction) > 0.8) {
            action = fraction > 0 ? this.settings.gesturetoolbarleft : this.settings.gesturetoolbarright;
        }
        if (action === this.swipeDir) {
            return;
        }
        this.swipeDir = action;
        if (action !== 10 && action !== 11) {
            this.swipePreviewCur = -1;
            return;
        }
        const total: number = this.tabStore.tabs.length;
        const delta: number = action === 10 ? -1 : 1;
        const target: number = this.tabStore.currentIndex + 1 + delta;
        if (target <= 0) {
            this.swipePreviewCur = total;
        }
        else if (target <= total) {
            this.swipePreviewCur = target;
        }
        else {
            this.swipePreviewCur = 1;
        }
    }
    // 原版 hb/v4.b()：长按动作全集（v4.java:65-130）
    // 0=无 1=刷新 2=回顶部 3=到底部 4=输入网址 5=新建标签 6=添加书签 7=书签 8=历史
    // 9=关闭标签 10=上一标签 11=下一标签 12=网页后退 13=网页前进 14=页内查找 15=翻译
    // 16=关闭所有 17=上翻页 18=下翻页 19=保存网页 20=源码 23=标签面板 24=朗读
    // 25=阅读模式 26=设置 27=复制标签页 28=下载 29=AI 30=书签对话框
    private longPressAction(key: number): void {
        switch (key) {
            case 1:
                try {
                    this.tab.controller.refresh();
                }
                catch (error) {
                    console.error('long press refresh failed');
                }
                break;
            case 2:
            case 3:
                try {
                    const pos = key === 2 ? '0' : 'document.body.scrollHeight';
                    this.tab.controller.runJavaScript(`window.scrollTo(0, ${pos})`);
                }
                catch (error) {
                    console.error('long press scroll failed');
                }
                break;
            case 4:
                this.onOpenSearch();
                break;
            case 5:
                this.tabStore.newTab(false);
                break;
            case 6:
                this.onCommand('addBookmark');
                break;
            case 7:
                // 原版 k6.ra case7（k6.java:8279-8281）→ ja(true) → aa(null)（k6.java:6731-6740）
                // → g6.i.i(this, bb.i, bb.i.n3(true,1))：打开 bb.i 记录容器（f2116t0={1,2,3}，1=e0）
                // = **书签管理页**（不是对话框）；case8 同分支 ja(false) → fa() = 历史页。
                // 动作文案 hb/v4.java:81-84：case7 = po「打开书签」、case8 = K9「历史」。
                this.onOpenBookmarks();
                break;
            case 30:
                // 原版 k6.ra case30（k6.java:8357-8359）→ W9()（k6.java:6224-6227）
                // → open a8.k：书签**快捷选择对话框**（动作文案 hb/v4.java:127-128 = x7.u.H9 = pn
                // 「打开书签对话框」），点书签后在当前标签打开（a8/k.onDismiss → k6.K3 → k6.Ra）。
                // 不是跳书签管理页，也不是 case7 的「添加书签」（Wa()/a8.u1）。
                this.onBookmarkDialog();
                break;
            case 8:
                this.onOpenHistory();
                break;
            case 9:
                this.tabStore.closeTab(this.tabStore.currentIndex);
                break;
            case 10:
                this.tabStore.stepTab(-1);
                break;
            case 11:
                this.tabStore.stepTab(1);
                break;
            case 12:
                this.onBack();
                break;
            case 13:
                this.onForward();
                break;
            case 14:
                this.onCommand('find');
                break;
            case 15:
                this.onCommand('translate');
                break;
            case 16:
                this.tabStore.closeAll();
                break;
            case 17:
            case 18:
                try {
                    const dir = key === 17 ? '-' : '';
                    this.tab.controller.runJavaScript(`window.scrollBy(0, ${dir}window.innerHeight)`);
                }
                catch (error) {
                    console.error('long press page scroll failed');
                }
                break;
            case 19:
                this.onCommand('savePage');
                break;
            case 20:
                this.onCommand('viewSource');
                break;
            case 23:
                this.onTabs();
                break;
            case 24:
                this.onCommand('tts');
                break;
            case 25:
                this.onCommand('reader');
                break;
            case 26:
                this.onCommand('settings');
                break;
            case 27:
                this.tabStore.duplicateTab(this.tabStore.currentIndex);
                break;
            case 28:
                this.onCommand('downloads');
                break;
            case 29:
                this.onCommand('ai');
                break;
            default:
                break;
        }
    }
    private keyOf(button: string): number {
        if (button === 'back') {
            return this.settings.keyback;
        }
        if (button === 'forward') {
            return this.settings.keyforward;
        }
        if (button === 'home') {
            return this.settings.keyhome;
        }
        if (button === 'tabs') {
            return this.settings.keytab;
        }
        return this.settings.keymenu;
    }
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.height(BAR_HEIGHT);
            Row.backgroundColor(Color.Transparent);
            Row.alignItems(VerticalAlign.Center);
            Row.onAreaChange((_old: Area, newArea: Area) => {
                this.barWidth = Number(newArea.width);
            });
            globalThis.Gesture.create(GesturePriority.Low);
            PanGesture.create({ fingers: 1, direction: PanDirection.Horizontal, distance: 5 });
            PanGesture.onActionUpdate((event: GestureEvent) => {
                this.swipeOffset = event.offsetX;
                this.updateSwipePreview(px2vp(this.swipeOffset) / this.swipeDistance);
            });
            PanGesture.onActionEnd(() => {
                const fraction: number = px2vp(this.swipeOffset) / this.swipeDistance;
                if (Math.abs(fraction) > 0.8) {
                    const action: number = fraction > 0
                        ? this.settings.gesturetoolbarleft : this.settings.gesturetoolbarright;
                    this.longPressAction(action);
                }
                this.swipeOffset = 0;
                this.updateSwipePreview(0);
            });
            PanGesture.onActionCancel(() => {
                this.swipeOffset = 0;
                this.updateSwipePreview(0);
            });
            PanGesture.pop();
            globalThis.Gesture.pop();
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.embedAddress) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Row.create();
                        Row.layoutWeight(this.addressWeight());
                        Row.height('100%');
                        Row.padding({ left: 12, right: 0 });
                    }, Row);
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new AddressBar(this, {
                                    tab: this.tab,
                                    // 原版 k6.Tb()：布局 1/2 的嵌入式地址栏带 4dp 内缩的圆角底（非透明）
                                    style: 'card',
                                    onAddressTap: () => {
                                        this.onAddressTap();
                                    },
                                    onOpenMedia: (urls: string[]) => {
                                        this.onOpenMedia(urls);
                                    },
                                    onReader: () => {
                                        this.onCommand('reader');
                                    }
                                }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/Toolbar.ets", line: 378, col: 11 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        tab: this.tab,
                                        // 原版 k6.Tb()：布局 1/2 的嵌入式地址栏带 4dp 内缩的圆角底（非透明）
                                        style: 'card',
                                        onAddressTap: () => {
                                            this.onAddressTap();
                                        },
                                        onOpenMedia: (urls: string[]) => {
                                            this.onOpenMedia(urls);
                                        },
                                        onReader: () => {
                                            this.onCommand('reader');
                                        }
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                    tab: this.tab,
                                    // 原版 k6.Tb()：布局 1/2 的嵌入式地址栏带 4dp 内缩的圆角底（非透明）
                                    style: 'card'
                                });
                            }
                        }, { name: "AddressBar" });
                    }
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
            if (this.showNavButtons('back')) {
                this.ifElseBranchUpdateFunction(0, () => {
                    // 原版 g0.g()/k6.f.a()：不可后退时按钮仍可点，由 U8() 决定后退或关闭当前标签。
                    this.ToolButton.bind(this)('back', { "id": 16777974, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, true, () => {
                        this.onBack();
                    });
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
            if (this.showNavButtons('forward')) {
                this.ifElseBranchUpdateFunction(0, () => {
                    // 原版前进 = drawable/a3.xml：<rotate drawable=@drawable/b2 180°>
                    // 原版 V8()：可前进则前进，否则重开最近关闭的标签（na.U0），同样恒可点。
                    this.ToolButton.bind(this)('forward', { "id": 16777974, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, true, () => {
                        this.onForward();
                    }, 180);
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
            if (!this.hidden('home')) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.ToolButton.bind(this)('home', { "id": 16777998, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, true, () => {
                        this.onHome();
                    });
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
            if (!this.hidden('tabs')) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        // 原版 g0.h()：栈叠图标 + 加粗标签数叠加（>99 显示 :)）
                        // g0.l(cur,total) 只由 k6.W4 横滑预览分支调用（k6.java:2471/2480），不涉隐身；
                        // g0.j() 回弹的调用点只有 k6.A8()（进隐身）与 k6.b0()（标签事件且数>1）——
                        // 退出隐身 l8()（k6.java:7551-7572）全文无 j()，不要往退出路径加动画。
                        // 图标与数字色 = setAccentColor 三分支（k6.Z7）：夜间 #9F9F9F / 亮背景 #232323 / 其余白
                        Stack.create();
                        // 原版 g0.h()：栈叠图标 + 加粗标签数叠加（>99 显示 :)）
                        // g0.l(cur,total) 只由 k6.W4 横滑预览分支调用（k6.java:2471/2480），不涉隐身；
                        // g0.j() 回弹的调用点只有 k6.A8()（进隐身）与 k6.b0()（标签事件且数>1）——
                        // 退出隐身 l8()（k6.java:7551-7572）全文无 j()，不要往退出路径加动画。
                        // 图标与数字色 = setAccentColor 三分支（k6.Z7）：夜间 #9F9F9F / 亮背景 #232323 / 其余白
                        Stack.layoutWeight(1);
                        // 原版 g0.h()：栈叠图标 + 加粗标签数叠加（>99 显示 :)）
                        // g0.l(cur,total) 只由 k6.W4 横滑预览分支调用（k6.java:2471/2480），不涉隐身；
                        // g0.j() 回弹的调用点只有 k6.A8()（进隐身）与 k6.b0()（标签事件且数>1）——
                        // 退出隐身 l8()（k6.java:7551-7572）全文无 j()，不要往退出路径加动画。
                        // 图标与数字色 = setAccentColor 三分支（k6.Z7）：夜间 #9F9F9F / 亮背景 #232323 / 其余白
                        Stack.height('100%');
                        // 原版 g0.h()：栈叠图标 + 加粗标签数叠加（>99 显示 :)）
                        // g0.l(cur,total) 只由 k6.W4 横滑预览分支调用（k6.java:2471/2480），不涉隐身；
                        // g0.j() 回弹的调用点只有 k6.A8()（进隐身）与 k6.b0()（标签事件且数>1）——
                        // 退出隐身 l8()（k6.java:7551-7572）全文无 j()，不要往退出路径加动画。
                        // 图标与数字色 = setAccentColor 三分支（k6.Z7）：夜间 #9F9F9F / 亮背景 #232323 / 其余白
                        Stack.alignContent(Alignment.Center);
                        // 原版 g0.h()：栈叠图标 + 加粗标签数叠加（>99 显示 :)）
                        // g0.l(cur,total) 只由 k6.W4 横滑预览分支调用（k6.java:2471/2480），不涉隐身；
                        // g0.j() 回弹的调用点只有 k6.A8()（进隐身）与 k6.b0()（标签事件且数>1）——
                        // 退出隐身 l8()（k6.java:7551-7572）全文无 j()，不要往退出路径加动画。
                        // 图标与数字色 = setAccentColor 三分支（k6.Z7）：夜间 #9F9F9F / 亮背景 #232323 / 其余白
                        Stack.opacity(this.swipePreviewCur >= 0 ? 0.15 : 1);
                        // 原版 g0.h()：栈叠图标 + 加粗标签数叠加（>99 显示 :)）
                        // g0.l(cur,total) 只由 k6.W4 横滑预览分支调用（k6.java:2471/2480），不涉隐身；
                        // g0.j() 回弹的调用点只有 k6.A8()（进隐身）与 k6.b0()（标签事件且数>1）——
                        // 退出隐身 l8()（k6.java:7551-7572）全文无 j()，不要往退出路径加动画。
                        // 图标与数字色 = setAccentColor 三分支（k6.Z7）：夜间 #9F9F9F / 亮背景 #232323 / 其余白
                        Stack.translate({ y: this.tabBounceY });
                        // 原版 g0.h()：栈叠图标 + 加粗标签数叠加（>99 显示 :)）
                        // g0.l(cur,total) 只由 k6.W4 横滑预览分支调用（k6.java:2471/2480），不涉隐身；
                        // g0.j() 回弹的调用点只有 k6.A8()（进隐身）与 k6.b0()（标签事件且数>1）——
                        // 退出隐身 l8()（k6.java:7551-7572）全文无 j()，不要往退出路径加动画。
                        // 图标与数字色 = setAccentColor 三分支（k6.Z7）：夜间 #9F9F9F / 亮背景 #232323 / 其余白
                        Stack.accessibilityGroup(true);
                        // 原版 g0.h()：栈叠图标 + 加粗标签数叠加（>99 显示 :)）
                        // g0.l(cur,total) 只由 k6.W4 横滑预览分支调用（k6.java:2471/2480），不涉隐身；
                        // g0.j() 回弹的调用点只有 k6.A8()（进隐身）与 k6.b0()（标签事件且数>1）——
                        // 退出隐身 l8()（k6.java:7551-7572）全文无 j()，不要往退出路径加动画。
                        // 图标与数字色 = setAccentColor 三分支（k6.Z7）：夜间 #9F9F9F / 亮背景 #232323 / 其余白
                        Stack.accessibilityText(this.tabAccessibilityText() as string);
                        // 原版 g0.h()：栈叠图标 + 加粗标签数叠加（>99 显示 :)）
                        // g0.l(cur,total) 只由 k6.W4 横滑预览分支调用（k6.java:2471/2480），不涉隐身；
                        // g0.j() 回弹的调用点只有 k6.A8()（进隐身）与 k6.b0()（标签事件且数>1）——
                        // 退出隐身 l8()（k6.java:7551-7572）全文无 j()，不要往退出路径加动画。
                        // 图标与数字色 = setAccentColor 三分支（k6.Z7）：夜间 #9F9F9F / 亮背景 #232323 / 其余白
                        Stack.onClick(() => {
                            this.onTabs();
                        });
                        globalThis.Gesture.create(GesturePriority.Low);
                        LongPressGesture.create({ repeat: false, duration: 400 });
                        LongPressGesture.onAction(() => {
                            this.longPressAction(this.keyOf('tabs'));
                        });
                        LongPressGesture.pop();
                        globalThis.Gesture.pop();
                    }, Stack);
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new ViaIcon(this, {
                                    icon: { "id": 16778014, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    iconSize: ICON_SIZE,
                                    iconColor: this.toolbarAccent,
                                    imageDraggable: false
                                }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/Toolbar.ets", line: 423, col: 11 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        icon: { "id": 16778014, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                        iconSize: ICON_SIZE,
                                        iconColor: this.toolbarAccent,
                                        imageDraggable: false
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                    icon: { "id": 16778014, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    iconSize: ICON_SIZE,
                                    iconColor: this.toolbarAccent,
                                    imageDraggable: false
                                });
                            }
                        }, { name: "ViaIcon" });
                    }
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create(this.swipePreviewText());
                        Text.fontSize(11);
                        Text.fontWeight(FontWeight.Bold);
                        Text.fontColor(this.toolbarAccent);
                        Text.maxLines(1);
                    }, Text);
                    Text.pop();
                    // 原版 g0.h()：栈叠图标 + 加粗标签数叠加（>99 显示 :)）
                    // g0.l(cur,total) 只由 k6.W4 横滑预览分支调用（k6.java:2471/2480），不涉隐身；
                    // g0.j() 回弹的调用点只有 k6.A8()（进隐身）与 k6.b0()（标签事件且数>1）——
                    // 退出隐身 l8()（k6.java:7551-7572）全文无 j()，不要往退出路径加动画。
                    // 图标与数字色 = setAccentColor 三分支（k6.Z7）：夜间 #9F9F9F / 亮背景 #232323 / 其余白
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
            if (!this.hidden('menu')) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.ToolButton.bind(this)('menu', { "id": 16778002, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, true, () => {
                        this.onMenu();
                    });
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        Row.pop();
    }
    // 原版 k()：地址栏未内嵌时返回/前进恒显；内嵌时仅宽屏显示
    private showNavButtons(id: string): boolean {
        if (this.hidden(id)) {
            return false;
        }
        return !this.embedAddress || this.wideBar();
    }
    private hidden(id: string): boolean {
        return this.settings.toolbarHidden.indexOf(id) >= 0;
    }
    ToolButton(id: string, icon: Resource, enabled: boolean, action: () => void, rotate: number = 0, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.layoutWeight(1);
            Column.height('100%');
            Column.justifyContent(FlexAlign.Center);
            Column.alignItems(HorizontalAlign.Center);
            globalThis.Gesture.create(GesturePriority.Low);
            LongPressGesture.create({ repeat: false, duration: 400 });
            LongPressGesture.onAction(() => {
                this.longPressAction(this.keyOf(id));
            });
            LongPressGesture.pop();
            globalThis.Gesture.pop();
            Column.onClick(() => {
                if (enabled) {
                    action();
                }
            });
        }, Column);
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new 
                    // 原版 g0.setAccentColor（k6.Z7 三分支）：工具栏图标着色随背景明暗
                    ViaIcon(this, {
                        icon: icon,
                        iconSize: ICON_SIZE,
                        iconColor: this.toolbarAccent,
                        rotateDeg: rotate
                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/Toolbar.ets", line: 512, col: 7 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            icon: icon,
                            iconSize: ICON_SIZE,
                            iconColor: this.toolbarAccent,
                            rotateDeg: rotate
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        icon: icon,
                        iconSize: ICON_SIZE,
                        iconColor: this.toolbarAccent,
                        rotateDeg: rotate
                    });
                }
            }, { name: "ViaIcon" });
        }
        Column.pop();
    }
    public updateStateVars(params) {
        if (params === undefined) {
            return;
        }
        if ("tab" in params) {
            this.updateParam("tab", params.tab);
        }
        if ("embedAddress" in params) {
            this.updateParam("embedAddress", params.embedAddress);
        }
    }
    rerender() {
        this.updateDirtyElements();
    }
}
