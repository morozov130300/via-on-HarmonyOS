if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { consumeSearchTarget, SearchTargetHost } from "@normalized:N&&&entry/src/main/ets/common/SettingsSearchLocator&";
import { TOAST_SHORT } from "@normalized:N&&&entry/src/main/ets/common/ToastDuration&";
import i18n from "@ohos:i18n";
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { SettingNavRow, SettingCheckRow } from "@normalized:N&&&entry/src/main/ets/components/SettingRows&";
import { AppBar, AppBarSpacer } from "@normalized:N&&&entry/src/main/ets/components/AppBar&";
import { UiaDialogCard, computeDialogWidthVp } from "@normalized:N&&&entry/src/main/ets/components/UiaDialogCard&";
import { buildNavSlide } from "@normalized:N&&&entry/src/main/ets/view/PageTransitions&";
import { SettingsEdgeBackTracker } from "@normalized:N&&&entry/src/main/ets/common/SettingsEdgeBack&";
import { VIEW_DRAG_CURVE } from "@normalized:N&&&entry/src/main/ets/common/SwipeBackGesture&";
export class SettingsNightPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.settings = AppSettings.getInstance();
        this.navPathStack = new NavPathStack();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.slideOffset = '0';
        this.filterDraft = 0;
        this.filterDialogId = -1;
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
        this.filterDraft = 0;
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
    @Local
    filterDraft: number;
    private filterDialogId: number;
    private bindAppBar(): void {
        AppBar.show({
            // 原版 p4.a3：标题 u.P = 夜间模式
            title: { "id": 16777484, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            onBack: () => {
                this.navPathStack.pop();
            }
        }, this);
    }
    // 原版 z8.f.c()/h()：CN 地区显示中文文案，否则 Less is more.
    private previewText(): string {
        if (i18n.System.getSystemRegion().toUpperCase() === 'CN') {
            return '莫忧世事兼身事，须著人间比梦间。';
        }
        return 'Less is more.';
    }
    // 原版 p4.p3()：弹「网页蒙版滤镜」预览 + 滑杆
    private openFilterDialog(): void {
        this.filterDraft = this.settings.nightFilter;
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.FilterDialog();
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: true,
            alignment: DialogAlignment.Center
        }).then((dialogId: number) => {
            this.filterDialogId = dialogId;
        }).catch(() => {
            console.error('open night filter dialog failed');
        });
    }
    private closeFilterDialog(): void {
        if (this.filterDialogId >= 0) {
            try {
                this.getUIContext().getPromptAction().closeCustomDialog(this.filterDialogId);
            }
            catch (error) {
                console.error('close night filter dialog failed');
            }
        }
    }
    // 原版 p4.n3：开启强制网页暗色且未启用 JavaScript 时 toast（u.rs）
    private toggleForceDark(isOn: boolean): void {
        this.settings.setNightCss(isOn);
        if (isOn && !this.settings.jsEnabled) {
            this.getUIContext().getPromptAction().showToast({ message: { "id": 16777663, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: TOAST_SHORT });
        }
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
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsNightPage.ets", line: 139, col: 9 });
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
                            let componentCall = new SettingNavRow(this, {
                                // 原版 p4 行1：u.J8 = 网页蒙版滤镜
                                rowLabel: { "id": 16777478, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_o4_1',
                                onTapRow: () => {
                                    this.openFilterDialog();
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsNightPage.ets", line: 142, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    // 原版 p4 行1：u.J8 = 网页蒙版滤镜
                                    rowLabel: { "id": 16777478, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'ssi_o4_1',
                                    onTapRow: () => {
                                        this.openFilterDialog();
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                // 原版 p4 行1：u.J8 = 网页蒙版滤镜
                                rowLabel: { "id": 16777478, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_o4_1'
                            });
                        }
                    }, { name: "SettingNavRow" });
                }
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new 
                            // 原版 p4 行2：a6/n（u.M5 标题 + u.N5 desc）→ a6/o 行视图：
                            // 标题 14sp、desc 12sp、右侧 16dp 圆勾选框，行 padding 16/20
                            SettingCheckRow(this, {
                                rowLabel: { "id": 16777480, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_o4_2',
                                rowDesc: { "id": 16777481, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                isChecked: this.settings.nightCss,
                                onCheckRow: (isOn: boolean) => {
                                    this.toggleForceDark(isOn);
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsNightPage.ets", line: 151, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777480, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'ssi_o4_2',
                                    rowDesc: { "id": 16777481, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    isChecked: this.settings.nightCss,
                                    onCheckRow: (isOn: boolean) => {
                                        this.toggleForceDark(isOn);
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777480, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_o4_2',
                                rowDesc: { "id": 16777481, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                isChecked: this.settings.nightCss
                            });
                        }
                    }, { name: "SettingCheckRow" });
                }
                Column.pop();
                Scroll.pop();
                Column.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/SettingsNightPage" });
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
    // 原版 p4.p3() = w5.k.l(I()).y(m3()).f0()：视图塞进 u.xml 卡片（12dp 上下 Space +
    // t/u 底），无标题无正文无按钮 → 只剩自定义视图 + 上下 12dp 留白
    FilterDialog(parent = null) {
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new UiaDialogCard(this, {
                        content: () => {
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                // 原版 p4.m3()：预览 FrameLayout（margin 左右22/上下16，r(1,22,16,22,16) 展开）
                                // 内 TextView（padding 左右0/上下32、字号 dimen ae=18、居中、色 fg=ac）+ 圆角蒙版
                                // （g6.g().c(dimen ae=18dp).h(Color.argb(progress,0,0,0))：四角 18dp 圆角纯色层）；
                                // SeekBar margin 左右16/下16/上0、padding 左右16、max 154（k3）。
                                // 蒙版合成等价实现：原版 foreground 黑色层盖在预览上 = 每像素 RGB×(1−a)、alpha 不变。
                                // 直译两种都翻不了——Stack+height('100%') 被弹窗不定高约束撑满全屏（滑杆挤出屏外），
                                // overlay 百分比在该约束下解析为 0（蒙版不渲染，真机已踩坑）。故改背景涂抹：
                                // 容器背景 = 蒙版色 + 18dp 圆角，文字 RGB 乘 (1−a) 叠加其上 —— 逐像素等价、无独立图层。
                                Column.create({ space: 0 });
                                // 原版 p4.m3()：预览 FrameLayout（margin 左右22/上下16，r(1,22,16,22,16) 展开）
                                // 内 TextView（padding 左右0/上下32、字号 dimen ae=18、居中、色 fg=ac）+ 圆角蒙版
                                // （g6.g().c(dimen ae=18dp).h(Color.argb(progress,0,0,0))：四角 18dp 圆角纯色层）；
                                // SeekBar margin 左右16/下16/上0、padding 左右16、max 154（k3）。
                                // 蒙版合成等价实现：原版 foreground 黑色层盖在预览上 = 每像素 RGB×(1−a)、alpha 不变。
                                // 直译两种都翻不了——Stack+height('100%') 被弹窗不定高约束撑满全屏（滑杆挤出屏外），
                                // overlay 百分比在该约束下解析为 0（蒙版不渲染，真机已踩坑）。故改背景涂抹：
                                // 容器背景 = 蒙版色 + 18dp 圆角，文字 RGB 乘 (1−a) 叠加其上 —— 逐像素等价、无独立图层。
                                Column.width('100%');
                            }, Column);
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Text.create(this.previewText());
                                Text.fontSize(14);
                                Text.fontColor(this.previewDimmedColor());
                                Text.textAlign(TextAlign.Center);
                                Text.width('100%');
                                Text.padding({ top: 32, bottom: 32, left: 0, right: 0 });
                                Text.backgroundColor(this.maskRgba());
                                Text.borderRadius(18);
                                Text.margin({ top: 16, bottom: 16, left: 22, right: 22 });
                            }, Text);
                            Text.pop();
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Slider.create({
                                    value: this.filterDraft,
                                    min: 0,
                                    max: 154,
                                    step: 1,
                                    style: SliderStyle.OutSet
                                });
                                Slider.blockColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                Slider.trackColor({ "id": 16777897, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                Slider.selectedColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                Slider.trackThickness(5);
                                Slider.trackBorderRadius(2.5);
                                Slider.blockSize({ width: 12, height: 12 });
                                Slider.width('100%');
                                Slider.padding({ left: 16, right: 16 });
                                Slider.margin({ bottom: 16 });
                                Slider.onChange((value: number, mode: SliderChangeMode) => {
                                    // 原版拖动中只刷弹窗内蒙版（onProgressChanged 改 foreground），
                                    // 抬起时 onStopTrackingTouch → Y0 才持久化并全局生效
                                    this.filterDraft = Math.round(value);
                                    if (mode === SliderChangeMode.End || mode === SliderChangeMode.Click) {
                                        this.settings.setNightFilter(this.filterDraft);
                                    }
                                });
                            }, Slider);
                            // 原版 p4.m3()：预览 FrameLayout（margin 左右22/上下16，r(1,22,16,22,16) 展开）
                            // 内 TextView（padding 左右0/上下32、字号 dimen ae=18、居中、色 fg=ac）+ 圆角蒙版
                            // （g6.g().c(dimen ae=18dp).h(Color.argb(progress,0,0,0))：四角 18dp 圆角纯色层）；
                            // SeekBar margin 左右16/下16/上0、padding 左右16、max 154（k3）。
                            // 蒙版合成等价实现：原版 foreground 黑色层盖在预览上 = 每像素 RGB×(1−a)、alpha 不变。
                            // 直译两种都翻不了——Stack+height('100%') 被弹窗不定高约束撑满全屏（滑杆挤出屏外），
                            // overlay 百分比在该约束下解析为 0（蒙版不渲染，真机已踩坑）。故改背景涂抹：
                            // 容器背景 = 蒙版色 + 18dp 圆角，文字 RGB 乘 (1−a) 叠加其上 —— 逐像素等价、无独立图层。
                            Column.pop();
                        }
                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsNightPage.ets", line: 232, col: 5 });
                    ViewPU.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            content: () => {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    // 原版 p4.m3()：预览 FrameLayout（margin 左右22/上下16，r(1,22,16,22,16) 展开）
                                    // 内 TextView（padding 左右0/上下32、字号 dimen ae=18、居中、色 fg=ac）+ 圆角蒙版
                                    // （g6.g().c(dimen ae=18dp).h(Color.argb(progress,0,0,0))：四角 18dp 圆角纯色层）；
                                    // SeekBar margin 左右16/下16/上0、padding 左右16、max 154（k3）。
                                    // 蒙版合成等价实现：原版 foreground 黑色层盖在预览上 = 每像素 RGB×(1−a)、alpha 不变。
                                    // 直译两种都翻不了——Stack+height('100%') 被弹窗不定高约束撑满全屏（滑杆挤出屏外），
                                    // overlay 百分比在该约束下解析为 0（蒙版不渲染，真机已踩坑）。故改背景涂抹：
                                    // 容器背景 = 蒙版色 + 18dp 圆角，文字 RGB 乘 (1−a) 叠加其上 —— 逐像素等价、无独立图层。
                                    Column.create({ space: 0 });
                                    // 原版 p4.m3()：预览 FrameLayout（margin 左右22/上下16，r(1,22,16,22,16) 展开）
                                    // 内 TextView（padding 左右0/上下32、字号 dimen ae=18、居中、色 fg=ac）+ 圆角蒙版
                                    // （g6.g().c(dimen ae=18dp).h(Color.argb(progress,0,0,0))：四角 18dp 圆角纯色层）；
                                    // SeekBar margin 左右16/下16/上0、padding 左右16、max 154（k3）。
                                    // 蒙版合成等价实现：原版 foreground 黑色层盖在预览上 = 每像素 RGB×(1−a)、alpha 不变。
                                    // 直译两种都翻不了——Stack+height('100%') 被弹窗不定高约束撑满全屏（滑杆挤出屏外），
                                    // overlay 百分比在该约束下解析为 0（蒙版不渲染，真机已踩坑）。故改背景涂抹：
                                    // 容器背景 = 蒙版色 + 18dp 圆角，文字 RGB 乘 (1−a) 叠加其上 —— 逐像素等价、无独立图层。
                                    Column.width('100%');
                                }, Column);
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    Text.create(this.previewText());
                                    Text.fontSize(14);
                                    Text.fontColor(this.previewDimmedColor());
                                    Text.textAlign(TextAlign.Center);
                                    Text.width('100%');
                                    Text.padding({ top: 32, bottom: 32, left: 0, right: 0 });
                                    Text.backgroundColor(this.maskRgba());
                                    Text.borderRadius(18);
                                    Text.margin({ top: 16, bottom: 16, left: 22, right: 22 });
                                }, Text);
                                Text.pop();
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    Slider.create({
                                        value: this.filterDraft,
                                        min: 0,
                                        max: 154,
                                        step: 1,
                                        style: SliderStyle.OutSet
                                    });
                                    Slider.blockColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                    Slider.trackColor({ "id": 16777897, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                    Slider.selectedColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                    Slider.trackThickness(5);
                                    Slider.trackBorderRadius(2.5);
                                    Slider.blockSize({ width: 12, height: 12 });
                                    Slider.width('100%');
                                    Slider.padding({ left: 16, right: 16 });
                                    Slider.margin({ bottom: 16 });
                                    Slider.onChange((value: number, mode: SliderChangeMode) => {
                                        // 原版拖动中只刷弹窗内蒙版（onProgressChanged 改 foreground），
                                        // 抬起时 onStopTrackingTouch → Y0 才持久化并全局生效
                                        this.filterDraft = Math.round(value);
                                        if (mode === SliderChangeMode.End || mode === SliderChangeMode.Click) {
                                            this.settings.setNightFilter(this.filterDraft);
                                        }
                                    });
                                }, Slider);
                                // 原版 p4.m3()：预览 FrameLayout（margin 左右22/上下16，r(1,22,16,22,16) 展开）
                                // 内 TextView（padding 左右0/上下32、字号 dimen ae=18、居中、色 fg=ac）+ 圆角蒙版
                                // （g6.g().c(dimen ae=18dp).h(Color.argb(progress,0,0,0))：四角 18dp 圆角纯色层）；
                                // SeekBar margin 左右16/下16/上0、padding 左右16、max 154（k3）。
                                // 蒙版合成等价实现：原版 foreground 黑色层盖在预览上 = 每像素 RGB×(1−a)、alpha 不变。
                                // 直译两种都翻不了——Stack+height('100%') 被弹窗不定高约束撑满全屏（滑杆挤出屏外），
                                // overlay 百分比在该约束下解析为 0（蒙版不渲染，真机已踩坑）。故改背景涂抹：
                                // 容器背景 = 蒙版色 + 18dp 圆角，文字 RGB 乘 (1−a) 叠加其上 —— 逐像素等价、无独立图层。
                                Column.pop();
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {});
                }
            }, { name: "UiaDialogCard" });
        }
    }
    // 预览底色 = 黑色蒙版（alpha = 滑杆值，0~154 对应 0~0.604）
    private maskRgba(): string {
        const a = Math.max(0, Math.min(255, this.filterDraft)) / 255;
        return `rgba(0,0,0,${a.toFixed(3)})`;
    }
    // 原版蒙版（foreground 黑色层）盖在文字上：合成 = 文字 premultiplied RGB×(1−a)，
    // 文字自身 alpha 通道不变（原版文字色 attr ac：亮 #DE000000 / 暗 #BEFFFFFF）。
    // ArkUI 文字色需要显式 alpha：结果 = #AA·RRGGBB′，AA 不动、RGB 乘 (1−a)。
    private previewDimmedColor(): string {
        const isNight = this.settings.isNightActive();
        const baseAlpha = isNight ? 0xbe : 0xde;
        const baseRgb = isNight ? [0xef, 0xef, 0xef] : [0x00, 0x00, 0x00];
        const a = Math.max(0, Math.min(255, this.filterDraft)) / 255;
        const to2 = (v: number): string => {
            const h = Math.round(v).toString(16);
            return h.length === 1 ? `0${h}` : h;
        };
        return `#${to2(baseAlpha)}${to2(baseRgb[0] * (1 - a))}` +
            `${to2(baseRgb[1] * (1 - a))}${to2(baseRgb[2] * (1 - a))}`;
    }
    rerender() {
        this.updateDirtyElements();
    }
}
export function SettingsNightPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new SettingsNightPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsNightPage.ets", line: 306, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "SettingsNightPage" });
    }
}
(function () {
    if (typeof NavigationBuilderRegister === "function") {
        NavigationBuilderRegister("settingsNight", wrapBuilder(SettingsNightPageBuilder));
    }
})();
