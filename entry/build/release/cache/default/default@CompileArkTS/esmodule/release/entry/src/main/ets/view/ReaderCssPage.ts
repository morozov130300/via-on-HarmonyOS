if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { AppBar, AppBarSpacer } from "@normalized:N&&&entry/src/main/ets/components/AppBar&";
import { computeDialogWidthVp } from "@normalized:N&&&entry/src/main/ets/components/UiaDialogCard&";
import { dialogTransition } from "@normalized:N&&&entry/src/main/ets/common/Transitions&";
import { buildNavSlide } from "@normalized:N&&&entry/src/main/ets/view/PageTransitions&";
import { SettingsEdgeBackTracker } from "@normalized:N&&&entry/src/main/ets/common/SettingsEdgeBack&";
import { VIEW_DRAG_CURVE } from "@normalized:N&&&entry/src/main/ets/common/SwipeBackGesture&";
export class ReaderCssPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.settings = AppSettings.getInstance();
        this.navPathStack = new NavPathStack();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.slideOffset = '0';
        this.cssText = '';
        this.savedCss = '';
        this.unsavedDialogId = -1;
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.slideOffset = '0';
        this.cssText = '';
        this.savedCss = '';
    }
    private settings: AppSettings;
    private navPathStack: NavPathStack;
    // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
    // 滑动返回（原版 x.a0(fragment, view, U2(), W2()) 给每个 Fragment 包的 d0 容器）
    private settingsEdgeBackTracker: SettingsEdgeBackTracker;
    @Local
    slideOffset: string;
    @Local
    cssText: string;
    @Local
    savedCss: string;
    private unsavedDialogId: number;
    private bindAppBar(): void {
        AppBar.show({
            title: { "id": 16777348, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            rightText: { "id": 16777793, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            onBack: () => {
                this.onExitRequested();
            },
            onRight: () => {
                this.saveAndExit();
            }
        }, this);
    }
    private isUnchanged(): boolean {
        return this.cssText === this.savedCss;
    }
    // 原版 hb/i1.j3(false)：保存并退出（无变化时不写存储直接退出）
    private saveAndExit(): void {
        if (!this.isUnchanged()) {
            this.settings.setReaderCustomCss(this.cssText);
        }
        this.navPathStack.pop();
    }
    // 原版 hb/i1.V2→j3(true)：返回时内容有变则弹确认
    private onExitRequested(): void {
        if (this.isUnchanged()) {
            this.navPathStack.pop();
            return;
        }
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.UnsavedDialog();
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: true,
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.unsavedDialogId = dialogId;
        }).catch(() => {
            console.error('open unsaved css dialog failed');
        });
    }
    private closeUnsavedDialog(): void {
        if (this.unsavedDialogId < 0) {
            return;
        }
        this.getUIContext().getPromptAction().closeCustomDialog(this.unsavedDialogId);
        this.unsavedDialogId = -1;
    }
    // 原版 hb/i1.j3(true) 弹窗：w5.k.l().d0(g6 提示).I(nt 修改的内容未保存，是否保存？)
    // .V(sa 保存并退出).N(i9 退出).f0()，样式 = w5.k 卡片（layout u.xml）
    UnsavedDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.constraintSize({ maxWidth: 300 });
            Column.padding({ top: 12, bottom: 12 });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777279, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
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
            Text.create({ "id": 16777278, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.lineHeight(21);
            Text.width('100%');
            Text.padding({ left: 16, right: 16, top: 8, bottom: 8 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.margin({ left: 16, right: 16, top: 12 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Blank.create();
        }, Blank);
        Blank.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777403, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                this.closeUnsavedDialog();
                this.navPathStack.pop();
            });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777270, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                this.closeUnsavedDialog();
                this.saveAndExit();
            });
        }, Text);
        Text.pop();
        Row.pop();
        Column.pop();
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
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/ReaderCssPage.ets", line: 139, col: 9 });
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
                    // 原版 hb/i1.e3/Z2：多行 EditText，gravity top，14sp（x8.h.r），
                    // code=true → 等宽字体，pad 16，hint = N2 文案
                    TextArea.create({ text: this.cssText, placeholder: { "id": 16777348, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
                    // 原版 hb/i1.e3/Z2：多行 EditText，gravity top，14sp（x8.h.r），
                    // code=true → 等宽字体，pad 16，hint = N2 文案
                    TextArea.width('100%');
                    // 原版 hb/i1.e3/Z2：多行 EditText，gravity top，14sp（x8.h.r），
                    // code=true → 等宽字体，pad 16，hint = N2 文案
                    TextArea.layoutWeight(1);
                    // 原版 hb/i1.e3/Z2：多行 EditText，gravity top，14sp（x8.h.r），
                    // code=true → 等宽字体，pad 16，hint = N2 文案
                    TextArea.fontSize(14);
                    // 原版 hb/i1.e3/Z2：多行 EditText，gravity top，14sp（x8.h.r），
                    // code=true → 等宽字体，pad 16，hint = N2 文案
                    TextArea.fontFamily('monospace');
                    // 原版 hb/i1.e3/Z2：多行 EditText，gravity top，14sp（x8.h.r），
                    // code=true → 等宽字体，pad 16，hint = N2 文案
                    TextArea.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    // 原版 hb/i1.e3/Z2：多行 EditText，gravity top，14sp（x8.h.r），
                    // code=true → 等宽字体，pad 16，hint = N2 文案
                    TextArea.placeholderColor({ "id": 16777890, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    // 原版 hb/i1.e3/Z2：多行 EditText，gravity top，14sp（x8.h.r），
                    // code=true → 等宽字体，pad 16，hint = N2 文案
                    TextArea.backgroundColor(Color.Transparent);
                    // 原版 hb/i1.e3/Z2：多行 EditText，gravity top，14sp（x8.h.r），
                    // code=true → 等宽字体，pad 16，hint = N2 文案
                    TextArea.padding(16);
                    // 原版 hb/i1.e3/Z2：多行 EditText，gravity top，14sp（x8.h.r），
                    // code=true → 等宽字体，pad 16，hint = N2 文案
                    TextArea.align(Alignment.Top);
                    // 原版 hb/i1.e3/Z2：多行 EditText，gravity top，14sp（x8.h.r），
                    // code=true → 等宽字体，pad 16，hint = N2 文案
                    TextArea.onChange((value: string) => {
                        this.cssText = value;
                    });
                }, TextArea);
                Column.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/ReaderCssPage" });
            NavDestination.backgroundColor({ "id": 16777921, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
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
            NavDestination.translate({ x: this.slideOffset });
            NavDestination.customTransition((operation: NavigationOperation, isEnter: boolean): Array<NavDestinationTransition> | undefined => {
                return buildNavSlide(operation, isEnter, (value: string): void => {
                    this.slideOffset = value;
                });
            });
            NavDestination.onReady((ctx: NavDestinationContext) => {
                this.navPathStack = ctx.pathStack;
                this.savedCss = this.settings.readerCustomCss;
                this.cssText = this.savedCss;
                this.bindAppBar();
            });
            NavDestination.onWillAppear(() => {
                this.bindAppBar();
            });
            NavDestination.onShown(() => {
                this.bindAppBar();
            });
            NavDestination.onBackPressed(() => {
                this.onExitRequested();
                return true;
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
export function ReaderCssPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new ReaderCssPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/ReaderCssPage.ets", line: 223, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "ReaderCssPage" });
    }
}
(function () {
    if (typeof NavigationBuilderRegister === "function") {
        NavigationBuilderRegister("readerCss", wrapBuilder(ReaderCssPageBuilder));
    }
})();
