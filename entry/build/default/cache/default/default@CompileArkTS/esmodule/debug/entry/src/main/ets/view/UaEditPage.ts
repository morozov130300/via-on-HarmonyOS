if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { TOAST_SHORT } from "@normalized:N&&&entry/src/main/ets/common/ToastDuration&";
import { showViaConfirm } from "@normalized:N&&&entry/src/main/ets/components/ViaConfirmDialog&";
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { CustomUaEntry, cleanUaInput } from "@normalized:N&&&entry/src/main/ets/common/UaTable&";
import { AppBar, AppBarSpacer } from "@normalized:N&&&entry/src/main/ets/components/AppBar&";
import { buildNavSlide } from "@normalized:N&&&entry/src/main/ets/view/PageTransitions&";
import { SettingsEdgeBackTracker } from "@normalized:N&&&entry/src/main/ets/common/SettingsEdgeBack&";
import { VIEW_DRAG_CURVE } from "@normalized:N&&&entry/src/main/ets/common/SwipeBackGesture&";
export class UaEditPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.settings = AppSettings.getInstance();
        this.navPathStack = new NavPathStack();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.slideOffset = '0';
        this.titleInput = '';
        this.uaInput = '';
        this.isNew = true;
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.slideOffset = '0';
        this.titleInput = '';
        this.uaInput = '';
        this.isNew = true;
    }
    private settings: AppSettings;
    private navPathStack: NavPathStack;
    private settingsEdgeBackTracker: SettingsEdgeBackTracker;
    // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
    @Local
    slideOffset: string;
    @Local
    titleInput: string;
    @Local
    uaInput: string;
    @Local
    isNew: boolean;
    private bindAppBar(): void {
        AppBar.show({
            title: this.isNew ? { "id": 16777476, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777393, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            rightText: { "id": 16777793, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            onBack: () => {
                this.confirmExit();
            },
            onRight: () => {
                this.save();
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
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/UaEditPage.ets", line: 40, col: 9 });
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
                    Scroll.create();
                    Scroll.width('100%');
                    Scroll.layoutWeight(1);
                    Scroll.align(Alignment.Top);
                }, Scroll);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Column.create();
                    Column.width('100%');
                }, Column);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    TextInput.create({ placeholder: { "id": 16777341, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, text: this.titleInput });
                    TextInput.height(48);
                    TextInput.fontSize(15);
                    TextInput.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    TextInput.placeholderColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    TextInput.backgroundColor({ "id": 16777921, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    TextInput.borderRadius(0);
                    TextInput.margin({ left: 16, right: 16 });
                    TextInput.onChange((value: string) => {
                        this.titleInput = value;
                    });
                }, TextInput);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    TextArea.create({ placeholder: { "id": 16777319, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, text: this.uaInput });
                    TextArea.fontSize(14);
                    TextArea.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    TextArea.placeholderColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    TextArea.backgroundColor({ "id": 16777921, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    TextArea.borderRadius(0);
                    TextArea.margin({ left: 16, right: 16, top: 8 });
                    TextArea.constraintSize({ minHeight: 120 });
                    TextArea.onChange((value: string) => {
                        this.uaInput = value;
                    });
                }, TextArea);
                Column.pop();
                Scroll.pop();
                Column.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/UaEditPage" });
            NavDestination.backgroundColor({ "id": 16777921, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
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
                    this.confirmExit();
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
            NavDestination.translate({ x: this.slideOffset });
            NavDestination.customTransition((operation: NavigationOperation, isEnter: boolean): Array<NavDestinationTransition> | undefined => {
                return buildNavSlide(operation, isEnter, (value: string): void => {
                    this.slideOffset = value;
                });
            });
            NavDestination.onReady((ctx: NavDestinationContext) => {
                this.navPathStack = ctx.pathStack;
                const param: Object | undefined = ctx.pathInfo.param === undefined ? undefined : ctx.pathInfo.param as Object;
                if (typeof param === 'string' && param !== '' && param !== 'new') {
                    const entry = this.findEntry(param);
                    if (entry !== null) {
                        this.titleInput = entry.title;
                        this.uaInput = entry.ua;
                        this.isNew = false;
                    }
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
    private findEntry(title: string): CustomUaEntry | null {
        const found = this.settings.customUaList.find((item: CustomUaEntry): boolean => item.title === title);
        if (found !== undefined) {
            return found;
        }
        return null;
    }
    // 原版 o3：内容未变化则直接退出，否则弹确认
    private confirmExit(): void {
        if (this.isNew) {
            if (this.titleInput.trim() === '' && this.uaInput.trim() === '') {
                this.navPathStack.pop();
                return;
            }
        }
        else {
            const entry = this.findEntry(this.titleInput);
            if (entry !== null && entry.title === this.titleInput && entry.ua === this.uaInput) {
                this.navPathStack.pop();
                return;
            }
        }
        showViaConfirm(this.getUIContext(), {
            title: { "id": 16777279, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            message: { "id": 16777278, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            primaryButton: {
                value: { "id": 16777270, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: (): void => {
                    this.save();
                }
            },
            secondaryButton: {
                value: { "id": 16777403, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: (): void => {
                    this.navPathStack.pop();
                }
            }
        });
    }
    private save(): void {
        const title = this.titleInput.trim();
        // 原版 z8/b4.g：[\t\n\r]+ → 空格 + trim（保存前归一化）
        const ua = cleanUaInput(this.uaInput);
        if (title === '') {
            this.getUIContext().getPromptAction().showToast({ message: { "id": 16777707, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: TOAST_SHORT });
            return;
        }
        if (ua === '') {
            this.getUIContext().getPromptAction().showToast({ message: { "id": 16777509, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: TOAST_SHORT });
            return;
        }
        const oldTitle = this.isNew ? '' : this.titleInput;
        if (!this.isNew && oldTitle !== title) {
            this.settings.removeCustomUaEntry(oldTitle);
        }
        this.settings.saveCustomUaEntry(new CustomUaEntry(title, ua));
        this.navPathStack.pop();
    }
    rerender() {
        this.updateDirtyElements();
    }
}
export function UaEditPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new UaEditPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/UaEditPage.ets", line: 200, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "UaEditPage" });
    }
}
(function () {
    if (typeof NavigationBuilderRegister === "function") {
        NavigationBuilderRegister("uaEditPage", wrapBuilder(UaEditPageBuilder));
    }
})();
