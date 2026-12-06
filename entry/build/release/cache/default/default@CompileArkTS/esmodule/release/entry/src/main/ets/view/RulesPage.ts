if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { dialogTransition } from "@normalized:N&&&entry/src/main/ets/common/Transitions&";
import { AdBlocker, isValidRuleLine } from "@normalized:N&&&entry/src/main/ets/common/AdBlock&";
import { AppBar, AppBarSpacer } from "@normalized:N&&&entry/src/main/ets/components/AppBar&";
import { buildNavSlide } from "@normalized:N&&&entry/src/main/ets/view/PageTransitions&";
import { SettingsEdgeBackTracker } from "@normalized:N&&&entry/src/main/ets/common/SettingsEdgeBack&";
import { VIEW_DRAG_CURVE } from "@normalized:N&&&entry/src/main/ets/common/SwipeBackGesture&";
import type { BusinessError } from "@ohos:base";
import type common from "@ohos:app.ability.common";
import { computeDialogWidthVp } from "@normalized:N&&&entry/src/main/ets/components/UiaDialogCard&";
import { UiaDialogButton } from "@normalized:N&&&entry/src/main/ets/components/UiaDialogButton&";
export class RulesPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.settings = AppSettings.getInstance();
        this.navPathStack = new NavPathStack();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.slideOffset = '0';
        this.rulesDraft = '';
        this.dirty = false;
        this.invalidLinesText = '';
        this.helpDialogId = -1;
        this.unsavedDialogId = -1;
        this.invalidDialogId = -1;
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.slideOffset = '0';
        this.rulesDraft = '';
        this.dirty = false;
        this.invalidLinesText = '';
    }
    private settings: AppSettings;
    private navPathStack: NavPathStack;
    // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
    // 滑动返回（原版 x.a0(fragment, view, U2(), W2()) 给每个 Fragment 包的 d0 容器）
    private settingsEdgeBackTracker: SettingsEdgeBackTracker;
    @Local
    slideOffset: string;
    @Local
    rulesDraft: string;
    @Local
    dirty: boolean;
    @Local
    invalidLinesText: string;
    private helpDialogId: number;
    private unsavedDialogId: number;
    private invalidDialogId: number;
    aboutToAppear(): void {
        this.rulesDraft = this.settings.customRulesText;
    }
    private bindAppBar(): void {
        AppBar.show({
            title: { "id": 16777349, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            rightText2: { "id": 16777603, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            rightText: { "id": 16777793, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            onBack: () => {
                this.navPathStack.pop();
            },
            onRight: () => {
                // 原版 z7.v.x3：未改动直接退出；有改动走校验保存退出
                if (!this.dirty) {
                    this.navPathStack.pop();
                    return;
                }
                this.validateSaveExit();
            },
            onRight2: () => {
                this.showHelp();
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
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/RulesPage.ets", line: 57, col: 9 });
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
                    // 原版 z7.v.n3：hint = ot「一个过滤规则一行。」，等宽字体，顶部对齐
                    TextArea.create({ text: this.rulesDraft, placeholder: { "id": 16777628, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
                    // 原版 z7.v.n3：hint = ot「一个过滤规则一行。」，等宽字体，顶部对齐
                    TextArea.fontSize(14);
                    // 原版 z7.v.n3：hint = ot「一个过滤规则一行。」，等宽字体，顶部对齐
                    TextArea.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    // 原版 z7.v.n3：hint = ot「一个过滤规则一行。」，等宽字体，顶部对齐
                    TextArea.fontFamily('monospace');
                    // 原版 z7.v.n3：hint = ot「一个过滤规则一行。」，等宽字体，顶部对齐
                    TextArea.backgroundColor(Color.Transparent);
                    // 原版 z7.v.n3：hint = ot「一个过滤规则一行。」，等宽字体，顶部对齐
                    TextArea.placeholderColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    // 原版 z7.v.n3：hint = ot「一个过滤规则一行。」，等宽字体，顶部对齐
                    TextArea.caretColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    // 原版 z7.v.n3：hint = ot「一个过滤规则一行。」，等宽字体，顶部对齐
                    TextArea.constraintSize({ minHeight: 200 });
                    // 原版 z7.v.n3：hint = ot「一个过滤规则一行。」，等宽字体，顶部对齐
                    TextArea.width('100%');
                    // 原版 z7.v.n3：hint = ot「一个过滤规则一行。」，等宽字体，顶部对齐
                    TextArea.layoutWeight(1);
                    // 原版 z7.v.n3：hint = ot「一个过滤规则一行。」，等宽字体，顶部对齐
                    TextArea.padding({ left: 16, right: 16, top: 12 });
                    // 原版 z7.v.n3：hint = ot「一个过滤规则一行。」，等宽字体，顶部对齐
                    TextArea.onChange((value: string) => {
                        this.rulesDraft = value;
                        this.dirty = value !== this.settings.customRulesText;
                        this.bindAppBar();
                    });
                }, TextArea);
                Column.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/RulesPage" });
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
            NavDestination.onBackPressed(() => {
                // 原版 z7.v.l()：未改动放行；有改动弹未保存确认
                if (!this.dirty) {
                    return false;
                }
                this.showUnsaved();
                return true;
            });
        }, NavDestination);
        NavDestination.pop();
    }
    // 原版 z7.v.e3（q0.i() 保存）+ q3/i3（非法行收集与警告）
    private validateSaveExit(): void {
        this.doSave();
        const invalid: string[] = [];
        const lines = this.rulesDraft.split('\n');
        for (let i = 0; i < lines.length; i++) {
            const line = lines[i];
            if (line !== '' && line.charAt(0) !== '!' && !isValidRuleLine(line)) {
                invalid.push(line);
            }
        }
        if (invalid.length > 0) {
            // 原版 q3：列表头部插入 jm「下列规则格式不正确：」
            invalid.unshift('下列规则格式不正确：');
            this.invalidLinesText = invalid.join('\n');
            this.showInvalid();
            return;
        }
        this.navPathStack.pop();
    }
    private doSave(): void {
        // 原版保存无 toast（q0.i() 写盘 + 重载）
        this.settings.setCustomRulesText(this.rulesDraft);
        AdBlocker.getInstance().rebuildCustomRules();
        this.dirty = false;
        this.bindAppBar();
    }
    private showHelp(): void {
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.HelpDialog();
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: true,
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.helpDialogId = dialogId;
        }).catch((error: BusinessError) => {
            console.error(`open help dialog failed: ${error.message}`);
        });
    }
    private closeHelp(): void {
        if (this.helpDialogId < 0) {
            return;
        }
        this.getUIContext().getPromptAction().closeCustomDialog(this.helpDialogId);
        this.helpDialogId = -1;
    }
    private openHelpDoc(): void {
        const context = this.getUIContext().getHostContext() as common.UIAbilityContext | undefined;
        this.closeHelp();
        if (context === undefined) {
            return;
        }
        try {
            context.openLink('https://help.eyeo.com/en/adblockplus/how-to-write-filters');
        }
        catch (error) {
            console.error('open help doc failed');
        }
    }
    // 原版 z7.v.v3：未保存退出确认弹窗
    private showUnsaved(): void {
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.UnsavedDialog();
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: false,
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.unsavedDialogId = dialogId;
        }).catch((error: BusinessError) => {
            console.error(`open unsaved dialog failed: ${error.message}`);
        });
    }
    private closeUnsaved(): void {
        if (this.unsavedDialogId < 0) {
            return;
        }
        this.getUIContext().getPromptAction().closeCustomDialog(this.unsavedDialogId);
        this.unsavedDialogId = -1;
    }
    // 原版 z7.v.i3：非法行警告弹窗（确定后退出）
    private showInvalid(): void {
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.InvalidDialog();
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: false,
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.invalidDialogId = dialogId;
        }).catch((error: BusinessError) => {
            console.error(`open invalid dialog failed: ${error.message}`);
        });
    }
    private closeInvalid(): void {
        if (this.invalidDialogId < 0) {
            return;
        }
        this.getUIContext().getPromptAction().closeCustomDialog(this.invalidDialogId);
        this.invalidDialogId = -1;
    }
    UnsavedDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create({ space: 14 });
            Column.width('100%');
            Column.padding(24);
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
            Text.width('100%');
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777278, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.width('100%');
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.margin({ top: 4 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Blank.create();
            Blank.layoutWeight(1);
        }, Blank);
        Blank.pop();
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new UiaDialogButton(this, { label: { "id": 16777270, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, onAction: () => {
                            this.closeUnsaved();
                            // 原版 sa → w3：保存 + 非法行校验 + 退出
                            this.validateSaveExit();
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/RulesPage.ets", line: 277, col: 9 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777270, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                this.closeUnsaved();
                                // 原版 sa → w3：保存 + 非法行校验 + 退出
                                this.validateSaveExit();
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        label: { "id": 16777270, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                    });
                }
            }, { name: "UiaDialogButton" });
        }
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new UiaDialogButton(this, { label: { "id": 16777403, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, onAction: () => {
                            this.closeUnsaved();
                            // 原版 i9 → runnable：不保存直接退出
                            this.navPathStack.pop();
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/RulesPage.ets", line: 282, col: 9 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777403, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                this.closeUnsaved();
                                // 原版 i9 → runnable：不保存直接退出
                                this.navPathStack.pop();
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        label: { "id": 16777403, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                    });
                }
            }, { name: "UiaDialogButton" });
        }
        Row.pop();
        Column.pop();
    }
    InvalidDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create({ space: 14 });
            Column.width('100%');
            Column.padding(24);
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777713, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.width('100%');
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(this.invalidLinesText);
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.width('100%');
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.margin({ top: 4 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Blank.create();
            Blank.layoutWeight(1);
        }, Blank);
        Blank.pop();
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new UiaDialogButton(this, { label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, onAction: () => {
                            this.closeInvalid();
                            this.navPathStack.pop();
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/RulesPage.ets", line: 313, col: 9 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                this.closeInvalid();
                                this.navPathStack.pop();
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
    }
    HelpDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create({ space: 14 });
            Column.width('100%');
            Column.padding(24);
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777603, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.width('100%');
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create({ space: 12 });
            Column.width('100%');
            Column.alignItems(HorizontalAlign.Start);
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create('Uia 几乎支持所有的 Adblock Plus 规则。\n你可以这样拦截 example.com 的所有请求：\n||example.com^（或 example.com）');
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create('通配符也是支持的，比如：\n||example.com/js/ads_*.js');
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create('你也可以允许指定的请求，例如：\n@@||example.com^');
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create('对于网页的元素，规则类似：\nexample.com###ad');
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        }, Text);
        Text.pop();
        Column.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.margin({ top: 4 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Blank.create();
            Blank.layoutWeight(1);
        }, Blank);
        Blank.pop();
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new UiaDialogButton(this, { label: { "id": 16777619, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, onAction: () => {
                            this.openHelpDoc();
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/RulesPage.ets", line: 355, col: 9 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777619, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                this.openHelpDoc();
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        label: { "id": 16777619, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                    });
                }
            }, { name: "UiaDialogButton" });
        }
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new UiaDialogButton(this, { label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, onAction: () => {
                            this.closeHelp();
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/RulesPage.ets", line: 358, col: 9 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                this.closeHelp();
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
    }
    rerender() {
        this.updateDirtyElements();
    }
}
export function RulesPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new RulesPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/RulesPage.ets", line: 376, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "RulesPage" });
    }
}
(function () {
    if (typeof NavigationBuilderRegister === "function") {
        NavigationBuilderRegister("rules", wrapBuilder(RulesPageBuilder));
    }
})();
