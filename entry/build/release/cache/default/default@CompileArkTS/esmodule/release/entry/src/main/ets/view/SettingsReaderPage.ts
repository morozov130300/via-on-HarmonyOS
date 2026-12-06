if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { consumeSearchTarget, SearchTargetHost } from "@normalized:N&&&entry/src/main/ets/common/SettingsSearchLocator&";
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { SettingCheckRow, SettingNavRow } from "@normalized:N&&&entry/src/main/ets/components/SettingRows&";
import { AppBar, AppBarSpacer } from "@normalized:N&&&entry/src/main/ets/components/AppBar&";
import { buildNavSlide } from "@normalized:N&&&entry/src/main/ets/view/PageTransitions&";
import { SettingsEdgeBackTracker } from "@normalized:N&&&entry/src/main/ets/common/SettingsEdgeBack&";
import { VIEW_DRAG_CURVE } from "@normalized:N&&&entry/src/main/ets/common/SwipeBackGesture&";
import i18n from "@ohos:i18n";
import ConfigurationConstant from "@ohos:app.ability.ConfigurationConstant";
import type common from "@ohos:app.ability.common";
// 原版 g8/j.java:18 f6283d 主题底色（ARGB int）
// 0 表示默认主题（原版 GradientDrawable.setColor(0) 即透明圆点）
const READER_THEME_ARG_BS: number[] = [0, -462365, -4133433, -11908531, -15592942];
// 原版 g6/y.java G(i10, -16777216, 0.3f)：暗色下每个通道 = ch * 0.3（截断）
function blendDotColorToDark(argb: number): string {
    if (argb === 0) {
        return '#00000000';
    }
    const r = Math.floor(((argb >> 16) & 255) * 0.3);
    const g = Math.floor(((argb >> 8) & 255) * 0.3);
    const b = Math.floor((argb & 255) * 0.3);
    const toHex = (v: number): string => v.toString(16).padStart(2, '0');
    return `#${toHex(r)}${toHex(g)}${toHex(b)}`;
}
function dotColorOf(argb: number, isDark: boolean): string {
    if (argb === 0) {
        return '#00000000';
    }
    return isDark ? blendDotColorToDark(argb) : `#${(argb & 0xFFFFFF).toString(16).padStart(6, '0')}`;
}
export class SettingsReaderPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.settings = AppSettings.getInstance();
        this.navPathStack = new NavPathStack();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.slideOffset = '0';
        this.scroller = new Scroller();
        this.hlX = 0;
        this.hlY = 0;
        this.hlW = 0;
        this.hlH = 0;
        this.hlAlpha = 0;
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.slideOffset = '0';
        this.hlX = 0;
        this.hlY = 0;
        this.hlW = 0;
        this.hlH = 0;
        this.hlAlpha = 0;
    }
    private settings: AppSettings;
    private navPathStack: NavPathStack;
    private settingsEdgeBackTracker: SettingsEdgeBackTracker;
    // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
    @Local
    slideOffset: string;
    private isDarkMode(): boolean {
        try {
            const ctx = this.getUIContext().getHostContext() as common.UIAbilityContext;
            return ctx.config.colorMode === ConfigurationConstant.ColorMode.COLOR_MODE_DARK;
        }
        catch (error) {
            return false;
        }
    }
    // 原版 z8/f.c()：CN 地区（Locale country）显示中文文案，否则 Less is more.
    private fontPreviewText(): string {
        if (i18n.System.getSystemRegion().toUpperCase() === 'CN') {
            return '莫忧世事兼身事，须著人间比梦间。';
        }
        return 'Less is more.';
    }
    private bindAppBar(): void {
        AppBar.show({
            title: { "id": 16777768, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            onBack: () => {
                this.navPathStack.pop();
            }
        }, this);
    }
    private scroller: Scroller;
    // 搜索定位高亮（页级 overlay，SettingsSearchLocator 触发）
    @Local
    hlX: number;
    @Local
    hlY: number;
    @Local
    hlW: number;
    @Local
    hlH: number;
    @Local
    hlAlpha: number;
    // 原版 ValueAnimator：alpha 85→25→85→0 共 1800ms，四段各 450ms
    showHighlight(x: number, y: number, w: number, h: number): void {
        this.hlX = x;
        this.hlY = y;
        this.hlW = w;
        this.hlH = h;
        this.hlAlpha = 0.333;
        this.getUIContext().animateTo({ duration: 450, curve: Curve.Linear }, () => {
            this.hlAlpha = 0.098;
        });
        setTimeout(() => {
            this.getUIContext().animateTo({ duration: 450, curve: Curve.Linear }, () => {
                this.hlAlpha = 0.333;
            });
        }, 450);
        setTimeout(() => {
            this.getUIContext().animateTo({ duration: 450, curve: Curve.Linear }, () => {
                this.hlAlpha = 0;
            });
        }, 900);
        setTimeout(() => {
            this.hlAlpha = 0;
            this.hlH = 0;
        }, 1800);
    }
    // 原版 ItemDecoration 高亮：18dp 圆角矩形，颜色随主题亮暗（base/dark 双色资源）
    HlBox(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.hlH > 0) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Rect.create();
                        Rect.width(this.hlW);
                        Rect.height(this.hlH);
                        Rect.radius(18);
                        Rect.fill({ "id": 16777925, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Rect.opacity(this.hlAlpha);
                        Rect.position({ x: this.hlX, y: this.hlY });
                    }, Rect);
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
    }
    private consumeTarget(params: string): void {
        const host = new SearchTargetHost(this.scroller, (x: number, y: number, w: number, h: number): void => {
            this.showHighlight(x, y, w, h);
        });
        consumeSearchTarget(this.getUIContext(), params, host);
    }
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            NavDestination.create(() => {
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Column.create();
                    Column.width('100%');
                    Column.height('100%');
                }, Column);
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsReaderPage.ets", line: 126, col: 9 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {};
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {});
                        }
                    }, { name: "AppBarSpacer" });
                }
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Scroll.create(this.scroller);
                    Scroll.width('100%');
                    Scroll.layoutWeight(1);
                    Scroll.align(Alignment.Top);
                    Scroll.id('searchScroll');
                }, Scroll);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Column.create();
                    Column.width('100%');
                }, Column);
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new 
                            // 原版 hb/o5：row1 = 二次确认开关（rp=开启阅读模式需要二次确认，
                            // 副标题 rr/rq 随开合切换：开=先展示菜单、关=开启阅读模式）
                            SettingCheckRow(this, {
                                rowLabel: { "id": 16777765, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_o5_1',
                                rowDesc: this.settings.readerConfirm
                                    ? { "id": 16777767, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777766, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                isChecked: this.settings.readerConfirm,
                                onCheckRow: (isOn: boolean) => {
                                    this.settings.setReaderConfirm(isOn);
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsReaderPage.ets", line: 131, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777765, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'ssi_o5_1',
                                    rowDesc: this.settings.readerConfirm
                                        ? { "id": 16777767, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777766, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    isChecked: this.settings.readerConfirm,
                                    onCheckRow: (isOn: boolean) => {
                                        this.settings.setReaderConfirm(isOn);
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777765, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_o5_1',
                                rowDesc: this.settings.readerConfirm
                                    ? { "id": 16777767, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777766, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                isChecked: this.settings.readerConfirm
                            });
                        }
                    }, { name: "SettingCheckRow" });
                }
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    // 原版 hb/o5：外观（主题点阵 g8.j）+ 自定义阅读模式 CSS
                    Text.create({ "id": 16777293, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    // 原版 hb/o5：外观（主题点阵 g8.j）+ 自定义阅读模式 CSS
                    Text.fontSize(13);
                    // 原版 hb/o5：外观（主题点阵 g8.j）+ 自定义阅读模式 CSS
                    Text.fontColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    // 原版 hb/o5：外观（主题点阵 g8.j）+ 自定义阅读模式 CSS
                    Text.width('100%');
                    // 原版 hb/o5：外观（主题点阵 g8.j）+ 自定义阅读模式 CSS
                    Text.padding({ left: 16, right: 16, top: 18, bottom: 8 });
                    // 原版 hb/o5：外观（主题点阵 g8.j）+ 自定义阅读模式 CSS
                    Text.id('ssi_o5_m10003');
                }, Text);
                // 原版 hb/o5：外观（主题点阵 g8.j）+ 自定义阅读模式 CSS
                Text.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    // 原版 g8/j.d/l/k：横向 LinearLayout（padH 16）五个 weight=1 色块，
                    // 高 42dp、圆角 18dp（x8.h.e = dimen ae）、描边恒 2dp：
                    // 选中色 = accent（x8.h.j），未选中 = #30808080（color o）；
                    // 填充色 = 主题色，暗色下非 0 色按 30% 向黑混合（y.G），色 0 = 透明
                    Row.create({ space: 8 });
                    // 原版 g8/j.d/l/k：横向 LinearLayout（padH 16）五个 weight=1 色块，
                    // 高 42dp、圆角 18dp（x8.h.e = dimen ae）、描边恒 2dp：
                    // 选中色 = accent（x8.h.j），未选中 = #30808080（color o）；
                    // 填充色 = 主题色，暗色下非 0 色按 30% 向黑混合（y.G），色 0 = 透明
                    Row.width('100%');
                    // 原版 g8/j.d/l/k：横向 LinearLayout（padH 16）五个 weight=1 色块，
                    // 高 42dp、圆角 18dp（x8.h.e = dimen ae）、描边恒 2dp：
                    // 选中色 = accent（x8.h.j），未选中 = #30808080（color o）；
                    // 填充色 = 主题色，暗色下非 0 色按 30% 向黑混合（y.G），色 0 = 透明
                    Row.padding({ left: 16, right: 16 });
                }, Row);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    ForEach.create();
                    const forEachItemGenFunction = (_item, index: number) => {
                        const argb = _item;
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            Column.create();
                            Column.layoutWeight(1);
                            Column.height(42);
                            Column.backgroundColor(dotColorOf(argb, this.isDarkMode()));
                            Column.borderRadius(18);
                            Column.border({
                                width: 2,
                                color: this.settings.readerTheme === index
                                    ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                            });
                            Column.onClick(() => {
                                this.settings.setReaderTheme(index);
                            });
                        }, Column);
                        Column.pop();
                    };
                    this.forEachUpdateFunction(elmtId, READER_THEME_ARG_BS, forEachItemGenFunction, (argb: number) => argb.toString(), true, false);
                }, ForEach);
                ForEach.pop();
                // 原版 g8/j.d/l/k：横向 LinearLayout（padH 16）五个 weight=1 色块，
                // 高 42dp、圆角 18dp（x8.h.e = dimen ae）、描边恒 2dp：
                // 选中色 = accent（x8.h.j），未选中 = #30808080（color o）；
                // 填充色 = 主题色，暗色下非 0 色按 30% 向黑混合（y.G），色 0 = 透明
                Row.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Text.create({ "id": 16777414, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.fontSize(15);
                    Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.width('100%');
                    Text.padding({ left: 16, right: 16, top: 20 });
                    Text.id('ssi_o5_2');
                }, Text);
                Text.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Row.create();
                    Row.width('100%');
                    Row.padding({ left: 16, right: 16, top: 4 });
                }, Row);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Text.create(`${this.settings.readerFontSize}px`);
                    Text.fontSize(13);
                    Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.width(44);
                }, Text);
                Text.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Slider.create({
                        value: this.settings.readerFontSize,
                        min: 10,
                        max: 30,
                        step: 1,
                        style: SliderStyle.OutSet
                    });
                    Slider.layoutWeight(1);
                    Slider.selectedColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Slider.trackColor({ "id": 16777892, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Slider.blockColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Slider.onChange((value: number, mode: SliderChangeMode) => {
                        const size = Math.round(value);
                        if (mode === SliderChangeMode.End || mode === SliderChangeMode.Click) {
                            // 松手持久化（拖动中已实时写入内存值）
                            this.settings.setReaderFontSize(size);
                        }
                        else {
                            // 拖动中实时生效：@Trace readerFontSize 驱动下方预览文本即时缩放（不落盘）
                            this.settings.readerFontSize = size;
                        }
                    });
                }, Slider);
                Row.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    // 原版 ib.x + z8/f.c()：字体预览文案（中文=「莫忆世事兼身事，须著人间比梦间。」，否则 Less is more.）
                    Column.create({ space: 2 });
                    // 原版 ib.x + z8/f.c()：字体预览文案（中文=「莫忆世事兼身事，须著人间比梦间。」，否则 Less is more.）
                    Column.margin({ top: 4 });
                }, Column);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Text.create(this.fontPreviewText());
                    Text.fontSize(this.settings.readerFontSize);
                    Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.width('100%');
                    Text.padding({ left: 16, right: 16 });
                    Text.maxLines(2);
                    Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                }, Text);
                Text.pop();
                // 原版 ib.x + z8/f.c()：字体预览文案（中文=「莫忆世事兼身事，须著人间比梦间。」，否则 Less is more.）
                Column.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    __Common__.create();
                    __Common__.margin({ top: 14 });
                }, __Common__);
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new SettingNavRow(this, {
                                rowLabel: { "id": 16777348, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_o5_3',
                                onTapRow: () => {
                                    this.navPathStack.pushPathByName('readerCss', '', true);
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsReaderPage.ets", line: 223, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777348, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'ssi_o5_3',
                                    onTapRow: () => {
                                        this.navPathStack.pushPathByName('readerCss', '', true);
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777348, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_o5_3'
                            });
                        }
                    }, { name: "SettingNavRow" });
                }
                __Common__.pop();
                Column.pop();
                Scroll.pop();
                Column.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/SettingsReaderPage" });
            NavDestination.backgroundColor(AppSettings.getInstance().isShowSettingsBackground()
                ? Color.Transparent : { "id": 16777921, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            NavDestination.hideTitleBar(true);
            globalThis.Gesture.create(GesturePriority.Low);
            PanGesture.create({ fingers: 1, direction: PanDirection.Horizontal, distance: 44 });
            PanGesture.onActionStart((event: GestureEvent): void => {
                this.settingsEdgeBackTracker.onPanStart(event);
            });
            PanGesture.onActionUpdate((event: GestureEvent): void => {
                const progress: number = this.settingsEdgeBackTracker.onPanUpdate(event);
                if (progress >= 0) {
                    this.slideOffset = `${progress * this.settingsEdgeBackTracker.width()}`;
                }
            });
            PanGesture.onActionEnd((event: GestureEvent): void => {
                const commit: boolean = this.settingsEdgeBackTracker.onPanEnd(event);
                if (commit) {
                    this.navPathStack.pop();
                    return;
                }
                // 未提交：按 b0/d 的结算时长与五次方曲线回弹
                const duration: number = this.settingsEdgeBackTracker.settleDuration(false, event.velocityX);
                this.getUIContext().animateTo({ duration: duration, curve: VIEW_DRAG_CURVE }, () => {
                    this.slideOffset = '0';
                });
            });
            PanGesture.onActionCancel((): void => {
                const duration: number = this.settingsEdgeBackTracker.onPanCancel();
                this.getUIContext().animateTo({ duration: duration, curve: VIEW_DRAG_CURVE }, () => {
                    this.slideOffset = '0';
                });
            });
            PanGesture.pop();
            globalThis.Gesture.pop();
            NavDestination.id('searchRoot');
            NavDestination.overlay({ builder: () => {
                    this.HlBox.call(this);
                } }, { align: Alignment.TopStart });
            NavDestination.translate({ x: this.slideOffset });
            NavDestination.customTransition((operation: NavigationOperation, isEnter: boolean): Array<NavDestinationTransition> | undefined => {
                return buildNavSlide(operation, isEnter, (value: string): void => {
                    this.slideOffset = value;
                });
            });
            NavDestination.onReady((ctx: NavDestinationContext) => {
                this.navPathStack = ctx.pathStack;
                this.consumeTarget(typeof ctx.pathInfo.param === 'string' ? ctx.pathInfo.param : '');
                this.bindAppBar();
            });
            NavDestination.onWillAppear(() => {
                this.bindAppBar();
            });
            NavDestination.onShown(() => {
                this.bindAppBar();
            });
            NavDestination.onWillDisappear(() => {
                AppBar.maybeHide(this);
            });
        }, NavDestination);
        NavDestination.pop();
    }
    rerender() {
        this.updateDirtyElements();
    }
}
export function SettingsReaderPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new SettingsReaderPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsReaderPage.ets", line: 302, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "SettingsReaderPage" });
    }
}
(function () {
    if (typeof NavigationBuilderRegister === "function") {
        NavigationBuilderRegister("settingsReader", wrapBuilder(SettingsReaderPageBuilder));
    }
})();
