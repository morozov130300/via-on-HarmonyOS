if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import pdfService from "@hms:officeservice.pdfservice";
import { pdfViewManager } from "@hms:officeservice.PdfView";
import { PdfView } from "@hms:officeservice.PdfView";
import { AppBar, AppBarSpacer } from "@normalized:N&&&entry/src/main/ets/components/AppBar&";
import { ACCELERATE_DECELERATE_CURVE } from "@normalized:N&&&entry/src/main/ets/common/Transitions&";
import { buildNavSlide } from "@normalized:N&&&entry/src/main/ets/view/PageTransitions&";
import { SettingsEdgeBackTracker } from "@normalized:N&&&entry/src/main/ets/common/SettingsEdgeBack&";
import { VIEW_DRAG_CURVE } from "@normalized:N&&&entry/src/main/ets/common/SwipeBackGesture&";
export class PdfViewerView extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.initParam("pdfPath", (params && "pdfPath" in params) ? params.pdfPath : undefined);
        this.initParam("pdfTitle", (params && "pdfTitle" in params) ? params.pdfTitle : '');
        this.initParam("inOverlay", (params && "inOverlay" in params) ? params.inOverlay : false);
        this.onClose = "onClose" in params ? params.onClose : (): void => {
        };
        this.controller = new pdfViewManager.PdfController();
        this.pageCount = 0;
        this.pageIndex = 0;
        this.indicatorOpacity = 0;
        this.loadFailed = false;
        this.hideTimer = -1;
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.resetParam("pdfPath", (params && "pdfPath" in params) ? params.pdfPath : undefined);
        this.resetParam("pdfTitle", (params && "pdfTitle" in params) ? params.pdfTitle : '');
        this.resetParam("inOverlay", (params && "inOverlay" in params) ? params.inOverlay : false);
        this.onClose = "onClose" in params ? params.onClose : (): void => {
        };
        this.pageCount = 0;
        this.pageIndex = 0;
        this.indicatorOpacity = 0;
        this.loadFailed = false;
    }
    @Param
    readonly pdfPath: string;
    @Param
    readonly pdfTitle: string;
    // TabWeb 内嵌全屏场景：无 NavDestination，由本组件绑定全局 AppBar 提供标题/返回
    @Param
    readonly inOverlay: boolean;
    @Event
    onClose: () => void;
    private controller: pdfViewManager.PdfController;
    @Local
    pageCount: number;
    @Local
    pageIndex: number;
    @Local
    indicatorOpacity: number;
    @Local
    loadFailed: boolean;
    private hideTimer: number;
    aboutToAppear(): void {
        if (this.inOverlay) {
            this.bindAppBar();
        }
        // 该监听方法只能在文档加载前调用一次（官方约束）
        this.controller.registerPageCountChangedListener((count: number) => {
            this.pageCount = count;
        });
        this.controller.registerPageChangedListener((index: number) => {
            this.onPageChanged(index);
        });
        this.controller.loadDocument(this.pdfPath).then((result: pdfService.ParseResult) => {
            if (result !== pdfService.ParseResult.PARSE_SUCCESS) {
                this.loadFailed = true;
            }
        }).catch(() => {
            this.loadFailed = true;
        });
    }
    aboutToDisappear(): void {
        this.cancelHideTimer();
        if (this.inOverlay) {
            AppBar.maybeHide(this);
        }
        try {
            this.controller.releaseDocument();
        }
        catch (error) {
            const err = error as BusinessError;
            console.error(`release pdf document failed: ${err.message}`);
        }
    }
    private bindAppBar(): void {
        AppBar.show({
            title: this.pdfTitle !== '' ? this.pdfTitle : { "id": 16777747, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            onBack: () => {
                this.onClose();
            }
        }, this);
    }
    // 原版 za/g.i3()/g3()：页码变化刷新「n / total」并渐入，2000ms 后渐隐
    //  - za/g.java:286  this.f14804r0.animate().alpha(1.0f).setDuration(120L).start()
    //  - za/g.java:258  this.f14804r0.animate().alpha(0.0f).setDuration(220L)...start()
    //  两处均未 setInterpolator → ViewPropertyAnimator 沿用 ValueAnimator 默认
    //  = AccelerateDecelerateInterpolator（AOSP ValueAnimator.sDefaultInterpolator），
    //  必须显式给曲线，不能省（ArkUI .animation()/animateTo 默认是 Curve.EaseInOut）。
    private onPageChanged(index: number): void {
        this.pageIndex = index;
        this.cancelHideTimer();
        this.getUIContext().animateTo({
            duration: 120, curve: ACCELERATE_DECELERATE_CURVE
        }, (): void => {
            this.indicatorOpacity = 1;
        });
        this.hideTimer = setTimeout((): void => {
            this.getUIContext().animateTo({
                duration: 220, curve: ACCELERATE_DECELERATE_CURVE
            }, (): void => {
                this.indicatorOpacity = 0;
            });
            this.hideTimer = -1;
        }, 2000);
    }
    private cancelHideTimer(): void {
        if (this.hideTimer >= 0) {
            clearTimeout(this.hideTimer);
            this.hideTimer = -1;
        }
    }
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.height('100%');
            Column.backgroundColor({ "id": 16777921, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.inOverlay) {
                this.ifElseBranchUpdateFunction(0, () => {
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/PdfViewerPage.ets", line: 103, col: 9 });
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
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Stack.create({ alignContent: Alignment.TopStart });
            Stack.width('100%');
            Stack.layoutWeight(1);
        }, Stack);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.loadFailed) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Column.create({ space: 16 });
                        Column.width('100%');
                        Column.height('100%');
                        Column.backgroundColor({ "id": 16777921, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Column.justifyContent(FlexAlign.Center);
                    }, Column);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create({ "id": 16777719, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.fontSize(16);
                        Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    }, Text);
                    Text.pop();
                    Column.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                    if (!If.canRetake('uia_pdf_view')) {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            __Common__.create();
                            __Common__.id('uia_pdf_view');
                            __Common__.width('100%');
                            __Common__.height('100%');
                        }, __Common__);
                        {
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                if (isInitialRender) {
                                    let componentCall = new PdfView(this, {
                                        controller: this.controller,
                                        pageFit: pdfService.PageFit.FIT_WIDTH,
                                        isContinuous: true,
                                        showScroll: true
                                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/PdfViewerPage.ets", line: 117, col: 11 });
                                    ViewPU.create(componentCall);
                                    let paramsLambda = () => {
                                        return {
                                            controller: this.controller,
                                            pageFit: pdfService.PageFit.FIT_WIDTH,
                                            isContinuous: true,
                                            showScroll: true
                                        };
                                    };
                                    componentCall.paramsGenerator_ = paramsLambda;
                                }
                                else {
                                    this.updateStateVarsOfChildByElmtId(elmtId, {});
                                }
                            }, { name: "PdfView" });
                        }
                        __Common__.pop();
                    }
                });
            }
        }, If);
        If.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 页码指示器（za/g f14804r0）：(页+1) / 总页数
            Text.create(`${this.pageIndex + 1} / ${this.pageCount}`);
            // 页码指示器（za/g f14804r0）：(页+1) / 总页数
            Text.fontSize(12);
            // 页码指示器（za/g f14804r0）：(页+1) / 总页数
            Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            // 页码指示器（za/g f14804r0）：(页+1) / 总页数
            Text.backgroundColor({ "id": 16777931, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            // 页码指示器（za/g f14804r0）：(页+1) / 总页数
            Text.borderRadius(16);
            // 页码指示器（za/g f14804r0）：(页+1) / 总页数
            Text.padding({ left: 8, right: 8, top: 4, bottom: 4 });
            // 页码指示器（za/g f14804r0）：(页+1) / 总页数
            Text.margin(12);
            // 页码指示器（za/g f14804r0）：(页+1) / 总页数
            Text.opacity(this.indicatorOpacity);
            // 页码指示器（za/g f14804r0）：(页+1) / 总页数
            Text.visibility(this.indicatorOpacity > 0 ? Visibility.Visible : Visibility.Hidden);
            // 页码指示器（za/g f14804r0）：(页+1) / 总页数
            Text.hitTestBehavior(HitTestMode.None);
        }, Text);
        // 页码指示器（za/g f14804r0）：(页+1) / 总页数
        Text.pop();
        Stack.pop();
        Column.pop();
    }
    public updateStateVars(params) {
        if (params === undefined) {
            return;
        }
        if ("pdfPath" in params) {
            this.updateParam("pdfPath", params.pdfPath);
        }
        if ("pdfTitle" in params) {
            this.updateParam("pdfTitle", params.pdfTitle);
        }
        if ("inOverlay" in params) {
            this.updateParam("inOverlay", params.inOverlay);
        }
    }
    rerender() {
        this.updateDirtyElements();
    }
}
function pdfBaseName(path: string): string {
    const index = path.lastIndexOf('/');
    if (index >= 0 && index < path.length - 1) {
        return path.substring(index + 1);
    }
    return path;
}
export class PdfViewerPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.navPathStack = new NavPathStack();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.slideOffset = '0';
        this.pdfPath = '';
        this.pdfTitle = '';
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.slideOffset = '0';
        this.pdfPath = '';
        this.pdfTitle = '';
    }
    private navPathStack: NavPathStack;
    // 滑动返回（原版 x.a0(fragment, view, U2(), W2()) 给每个 Fragment 包的 d0 容器）
    private settingsEdgeBackTracker: SettingsEdgeBackTracker;
    // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
    @Local
    slideOffset: string;
    @Local
    pdfPath: string;
    @Local
    pdfTitle: string;
    private bindAppBar(): void {
        AppBar.show({
            title: this.pdfTitle !== '' ? this.pdfTitle : { "id": 16777747, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            onBack: () => {
                this.navPathStack.pop();
            }
        }, this);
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
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/PdfViewerPage.ets", line: 179, col: 9 });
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
                    If.create();
                    if (this.pdfPath !== '') {
                        this.ifElseBranchUpdateFunction(0, () => {
                            {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    if (isInitialRender) {
                                        let componentCall = new PdfViewerView(this, { pdfPath: this.pdfPath, pdfTitle: this.pdfTitle }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/PdfViewerPage.ets", line: 181, col: 11 });
                                        ViewV2.create(componentCall);
                                        let paramsLambda = () => {
                                            return {
                                                pdfPath: this.pdfPath,
                                                pdfTitle: this.pdfTitle
                                            };
                                        };
                                        componentCall.paramsGenerator_ = paramsLambda;
                                    }
                                    else {
                                        this.updateStateVarsOfChildByElmtId(elmtId, {
                                            pdfPath: this.pdfPath, pdfTitle: this.pdfTitle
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
                Column.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/PdfViewerPage" });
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
            NavDestination.hideTitleBar(true);
            NavDestination.backgroundColor({ "id": 16777921, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            NavDestination.translate({ x: this.slideOffset });
            NavDestination.customTransition((operation: NavigationOperation, isEnter: boolean): Array<NavDestinationTransition> | undefined => {
                return buildNavSlide(operation, isEnter, (value: string): void => {
                    this.slideOffset = value;
                });
            });
            NavDestination.onReady((ctx: NavDestinationContext) => {
                this.navPathStack = ctx.pathStack;
                const param: Object | undefined = ctx.pathInfo.param === undefined ? undefined : ctx.pathInfo.param as Object;
                if (typeof param === 'string') {
                    this.pdfPath = param;
                    this.pdfTitle = pdfBaseName(param);
                }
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
export function PdfViewerPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new PdfViewerPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/PdfViewerPage.ets", line: 249, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "PdfViewerPage" });
    }
}
(function () {
    if (typeof NavigationBuilderRegister === "function") {
        NavigationBuilderRegister("pdfViewer", wrapBuilder(PdfViewerPageBuilder));
    }
})();
