if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { ProxyManager } from "@normalized:N&&&entry/src/main/ets/common/ProxyConfig&";
import { dialogTransition } from "@normalized:N&&&entry/src/main/ets/common/Transitions&";
import { SettingNavRow, SettingCheckRow } from "@normalized:N&&&entry/src/main/ets/components/SettingRows&";
import { AppBar, AppBarSpacer } from "@normalized:N&&&entry/src/main/ets/components/AppBar&";
import { buildNavSlide } from "@normalized:N&&&entry/src/main/ets/view/PageTransitions&";
import { SettingsEdgeBackTracker } from "@normalized:N&&&entry/src/main/ets/common/SettingsEdgeBack&";
import { VIEW_DRAG_CURVE } from "@normalized:N&&&entry/src/main/ets/common/SwipeBackGesture&";
import type { BusinessError } from "@ohos:base";
import { computeDialogWidthVp } from "@normalized:N&&&entry/src/main/ets/components/UiaDialogCard&";
import { UiaDialogButton } from "@normalized:N&&&entry/src/main/ets/components/UiaDialogButton&";
export class SettingsProxyPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.navPathStack = new NavPathStack();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.slideOffset = '0';
        this.manager = ProxyManager.getInstance();
        this.proxyEnabled = false;
        this.reverse = false;
        this.proxyUrl = '';
        this.rules = [];
        this.urlInput = '';
        this.addInput = '';
        this.editInput = '';
        this.editRuleKey = '';
        this.urlDialogId = -1;
        this.addDialogId = -1;
        this.editDialogId = -1;
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.slideOffset = '0';
        this.proxyEnabled = false;
        this.reverse = false;
        this.proxyUrl = '';
        this.rules = [];
        this.urlInput = '';
        this.addInput = '';
        this.editInput = '';
        this.editRuleKey = '';
    }
    private navPathStack: NavPathStack;
    private settingsEdgeBackTracker: SettingsEdgeBackTracker;
    // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
    @Local
    slideOffset: string;
    private manager: ProxyManager;
    @Local
    proxyEnabled: boolean;
    @Local
    reverse: boolean;
    @Local
    proxyUrl: string;
    @Local
    rules: string[];
    @Local
    urlInput: string;
    @Local
    addInput: string;
    @Local
    editInput: string;
    @Local
    editRuleKey: string;
    private urlDialogId: number;
    private addDialogId: number;
    private editDialogId: number;
    private bindAppBar(): void {
        AppBar.show({
            title: 'Proxy',
            onBack: () => {
                this.navPathStack.pop();
            }
        }, this);
    }
    // 原版 h5.s3()：从 config 刷新界面
    private syncFromConfig(): void {
        const context = this.getUIContext().getHostContext();
        if (context === undefined) {
            return;
        }
        const config = this.manager.getConfig(context);
        this.proxyEnabled = config.enabled;
        this.reverse = config.reverseBypassRules;
        this.proxyUrl = config.proxyUrl;
        this.rules = config.sortedRules();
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
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsProxyPage.ets", line: 61, col: 9 });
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
                    If.create();
                    // 原版 h5.p3：特性不支持时整页仅一行 Enable Proxy / Proxy is not supported.
                    if (!this.manager.isSupported()) {
                        this.ifElseBranchUpdateFunction(0, () => {
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Column.create();
                                Column.width('100%');
                                Column.padding({ left: 16, right: 16, top: 13, bottom: 13 });
                                Column.alignItems(HorizontalAlign.Start);
                            }, Column);
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Text.create('Enable Proxy');
                                Text.fontSize(15);
                                Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                Text.maxLines(1);
                            }, Text);
                            Text.pop();
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Text.create('Proxy is not supported.');
                                Text.fontSize(12);
                                Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                Text.maxLines(2);
                                Text.margin({ top: 2 });
                            }, Text);
                            Text.pop();
                            Column.pop();
                        });
                    }
                    else {
                        this.ifElseBranchUpdateFunction(1, () => {
                            {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    if (isInitialRender) {
                                        let componentCall = new SettingCheckRow(this, {
                                            rowLabel: 'Enable proxy',
                                            isChecked: this.proxyEnabled,
                                            onCheckRow: (isOn: boolean) => {
                                                this.toggleEnabled(isOn);
                                            }
                                        }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsProxyPage.ets", line: 81, col: 15 });
                                        ViewV2.create(componentCall);
                                        let paramsLambda = () => {
                                            return {
                                                rowLabel: 'Enable proxy',
                                                isChecked: this.proxyEnabled,
                                                onCheckRow: (isOn: boolean) => {
                                                    this.toggleEnabled(isOn);
                                                }
                                            };
                                        };
                                        componentCall.paramsGenerator_ = paramsLambda;
                                    }
                                    else {
                                        this.updateStateVarsOfChildByElmtId(elmtId, {
                                            rowLabel: 'Enable proxy',
                                            isChecked: this.proxyEnabled
                                        });
                                    }
                                }, { name: "SettingCheckRow" });
                            }
                            {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    if (isInitialRender) {
                                        let componentCall = new SettingNavRow(this, {
                                            rowLabel: 'Proxy url',
                                            rowValue: this.proxyUrl,
                                            onTapRow: () => {
                                                this.openUrlDialog();
                                            }
                                        }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsProxyPage.ets", line: 88, col: 15 });
                                        ViewV2.create(componentCall);
                                        let paramsLambda = () => {
                                            return {
                                                rowLabel: 'Proxy url',
                                                rowValue: this.proxyUrl,
                                                onTapRow: () => {
                                                    this.openUrlDialog();
                                                }
                                            };
                                        };
                                        componentCall.paramsGenerator_ = paramsLambda;
                                    }
                                    else {
                                        this.updateStateVarsOfChildByElmtId(elmtId, {
                                            rowLabel: 'Proxy url',
                                            rowValue: this.proxyUrl
                                        });
                                    }
                                }, { name: "SettingNavRow" });
                            }
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                // 原版 h5.p3：Reverse bypass rules 开关，!d() 时禁用
                                Row.create();
                                // 原版 h5.p3：Reverse bypass rules 开关，!d() 时禁用
                                Row.width('100%');
                                // 原版 h5.p3：Reverse bypass rules 开关，!d() 时禁用
                                Row.alignItems(VerticalAlign.Center);
                                // 原版 h5.p3：Reverse bypass rules 开关，!d() 时禁用
                                Row.padding({ left: 16, right: 16, top: 20, bottom: 20 });
                                // 原版 h5.p3：Reverse bypass rules 开关，!d() 时禁用
                                Row.opacity(this.manager.isReverseBypassSupported() ? 1 : 0.4);
                                // 原版 h5.p3：Reverse bypass rules 开关，!d() 时禁用
                                Row.onClick(() => {
                                    if (this.manager.isReverseBypassSupported()) {
                                        this.toggleReverse(!this.reverse);
                                    }
                                });
                            }, Row);
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Text.create('Reverse bypass rules');
                                Text.fontSize(15);
                                Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                Text.maxLines(1);
                                Text.layoutWeight(1);
                            }, Text);
                            Text.pop();
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Circle.create({ width: 20, height: 20 });
                                Circle.fill(this.reverse ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : Color.Transparent);
                                Circle.stroke(this.reverse ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                Circle.strokeWidth(1.5);
                            }, Circle);
                            // 原版 h5.p3：Reverse bypass rules 开关，!d() 时禁用
                            Row.pop();
                            {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    if (isInitialRender) {
                                        let componentCall = new SettingNavRow(this, {
                                            rowLabel: this.reverse ? 'Add proxy rule' : 'Add bypass rule',
                                            onTapRow: () => {
                                                this.openAddDialog();
                                            }
                                        }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsProxyPage.ets", line: 116, col: 15 });
                                        ViewV2.create(componentCall);
                                        let paramsLambda = () => {
                                            return {
                                                rowLabel: this.reverse ? 'Add proxy rule' : 'Add bypass rule',
                                                onTapRow: () => {
                                                    this.openAddDialog();
                                                }
                                            };
                                        };
                                        componentCall.paramsGenerator_ = paramsLambda;
                                    }
                                    else {
                                        this.updateStateVarsOfChildByElmtId(elmtId, {
                                            rowLabel: this.reverse ? 'Add proxy rule' : 'Add bypass rule'
                                        });
                                    }
                                }, { name: "SettingNavRow" });
                            }
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                If.create();
                                if (this.rules.length > 0) {
                                    this.ifElseBranchUpdateFunction(0, () => {
                                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                                            Text.create(this.reverse ? 'Proxy rules' : 'Bypass rules');
                                            Text.fontSize(14);
                                            Text.fontColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                            Text.width('100%');
                                            Text.padding({ left: 16, right: 16, top: 12, bottom: 4 });
                                        }, Text);
                                        Text.pop();
                                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                                            ForEach.create();
                                            const forEachItemGenFunction = _item => {
                                                const rule = _item;
                                                {
                                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                                        if (isInitialRender) {
                                                            let componentCall = new SettingNavRow(this, {
                                                                rowLabel: rule,
                                                                onTapRow: () => {
                                                                    this.openEditDialog(rule);
                                                                }
                                                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsProxyPage.ets", line: 129, col: 19 });
                                                            ViewV2.create(componentCall);
                                                            let paramsLambda = () => {
                                                                return {
                                                                    rowLabel: rule,
                                                                    onTapRow: () => {
                                                                        this.openEditDialog(rule);
                                                                    }
                                                                };
                                                            };
                                                            componentCall.paramsGenerator_ = paramsLambda;
                                                        }
                                                        else {
                                                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                                                rowLabel: rule
                                                            });
                                                        }
                                                    }, { name: "SettingNavRow" });
                                                }
                                            };
                                            this.forEachUpdateFunction(elmtId, this.rules, forEachItemGenFunction, (rule: string) => rule, false, false);
                                        }, ForEach);
                                        ForEach.pop();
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
                }, If);
                If.pop();
                Column.pop();
                Scroll.pop();
                Column.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/SettingsProxyPage" });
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
            NavDestination.translate({ x: this.slideOffset });
            NavDestination.customTransition((operation: NavigationOperation, isEnter: boolean): Array<NavDestinationTransition> | undefined => {
                return buildNavSlide(operation, isEnter, (value: string): void => {
                    this.slideOffset = value;
                });
            });
            NavDestination.onReady((ctx: NavDestinationContext) => {
                this.navPathStack = ctx.pathStack;
                this.syncFromConfig();
                this.bindAppBar();
            });
            NavDestination.onWillAppear(() => {
                this.syncFromConfig();
                this.bindAppBar();
            });
            NavDestination.onShown(() => {
                this.bindAppBar();
            });
            NavDestination.onWillDisappear(() => {
                this.applyOnLeave();
                AppBar.maybeHide(this);
            });
        }, NavDestination);
        NavDestination.pop();
    }
    // 原版 h5.t3()：Enable proxy 开关
    private toggleEnabled(isOn: boolean): void {
        const context = this.getUIContext().getHostContext();
        if (context === undefined) {
            return;
        }
        this.manager.getConfig(context).enabled = isOn;
        this.proxyEnabled = isOn;
    }
    // 原版 h5.u3()：Reverse bypass rules 开关
    private toggleReverse(isOn: boolean): void {
        const context = this.getUIContext().getHostContext();
        if (context === undefined) {
            return;
        }
        this.manager.getConfig(context).reverseBypassRules = isOn;
        this.reverse = isOn;
    }
    // 原版 h5.r3()：Proxy url 输入对话框（placeholder socks://127.0.0.1:1080）
    private openUrlDialog(): void {
        this.urlInput = this.proxyUrl;
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.UrlDialog();
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: true,
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.urlDialogId = dialogId;
        }).catch((error: BusinessError) => {
            console.error(`open proxy url dialog failed: ${error.message}`);
        });
    }
    private closeUrlDialog(): void {
        if (this.urlDialogId < 0) {
            return;
        }
        this.getUIContext().getPromptAction().closeCustomDialog(this.urlDialogId);
        this.urlDialogId = -1;
    }
    // 原版 h5.o3()：添加规则对话框（placeholder *example.com）
    private openAddDialog(): void {
        this.addInput = '';
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.AddRuleDialog();
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: true,
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.addDialogId = dialogId;
        }).catch((error: BusinessError) => {
            console.error(`open add proxy rule dialog failed: ${error.message}`);
        });
    }
    private closeAddDialog(): void {
        if (this.addDialogId < 0) {
            return;
        }
        this.getUIContext().getPromptAction().closeCustomDialog(this.addDialogId);
        this.addDialogId = -1;
    }
    // 原版 h5.q3()：编辑规则对话框（OK 保存 / Cancel / 中立按钮删除）
    private openEditDialog(rule: string): void {
        this.editRuleKey = rule;
        this.editInput = rule;
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.EditRuleDialog();
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: true,
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.editDialogId = dialogId;
        }).catch((error: BusinessError) => {
            console.error(`open edit proxy rule dialog failed: ${error.message}`);
        });
    }
    private closeEditDialog(): void {
        if (this.editDialogId < 0) {
            return;
        }
        this.getUIContext().getPromptAction().closeCustomDialog(this.editDialogId);
        this.editDialogId = -1;
    }
    // 原版 h5.F1()：离开页面，config 有变化则保存并即时重设代理
    private applyOnLeave(): void {
        const context = this.getUIContext().getHostContext();
        if (context === undefined) {
            return;
        }
        const config = this.manager.getConfig(context);
        if (config.isChanged()) {
            config.save();
            if (config.enabled) {
                this.manager.stop(context);
                this.manager.start(context);
            }
            else {
                this.manager.stop(context);
            }
        }
    }
    UrlDialog(parent = null) {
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
            Text.create('Proxy url');
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.width('100%');
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            TextInput.create({ text: this.urlInput, placeholder: 'socks://127.0.0.1:1080' });
            TextInput.width('100%');
            TextInput.height(44);
            TextInput.fontSize(14);
            TextInput.placeholderColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.onChange((value: string) => {
                this.urlInput = value;
            });
        }, TextInput);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Blank.create();
            Blank.layoutWeight(1);
        }, Blank);
        Blank.pop();
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new UiaDialogButton(this, { label: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, onAction: () => {
                            this.closeUrlDialog();
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsProxyPage.ets", line: 347, col: 9 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                this.closeUrlDialog();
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
                    let componentCall = new UiaDialogButton(this, { label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, onAction: () => {
                            const context = this.getUIContext().getHostContext();
                            if (context !== undefined) {
                                this.manager.getConfig(context).proxyUrl = this.urlInput.trim();
                            }
                            this.syncFromConfig();
                            this.closeUrlDialog();
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsProxyPage.ets", line: 350, col: 9 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                const context = this.getUIContext().getHostContext();
                                if (context !== undefined) {
                                    this.manager.getConfig(context).proxyUrl = this.urlInput.trim();
                                }
                                this.syncFromConfig();
                                this.closeUrlDialog();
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
    AddRuleDialog(parent = null) {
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
            Text.create(this.reverse ? 'Add proxy rule' : 'Add bypass rule');
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.width('100%');
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            TextInput.create({ text: this.addInput, placeholder: '*example.com' });
            TextInput.width('100%');
            TextInput.height(44);
            TextInput.fontSize(14);
            TextInput.placeholderColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.onChange((value: string) => {
                this.addInput = value;
            });
        }, TextInput);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Blank.create();
            Blank.layoutWeight(1);
        }, Blank);
        Blank.pop();
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new UiaDialogButton(this, { label: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, onAction: () => {
                            this.closeAddDialog();
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsProxyPage.ets", line: 387, col: 9 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                this.closeAddDialog();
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
                    let componentCall = new UiaDialogButton(this, { label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, onAction: () => {
                            const context = this.getUIContext().getHostContext();
                            if (context !== undefined) {
                                this.manager.getConfig(context).addRule(this.addInput.trim());
                            }
                            this.syncFromConfig();
                            this.closeAddDialog();
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsProxyPage.ets", line: 390, col: 9 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                const context = this.getUIContext().getHostContext();
                                if (context !== undefined) {
                                    this.manager.getConfig(context).addRule(this.addInput.trim());
                                }
                                this.syncFromConfig();
                                this.closeAddDialog();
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
    EditRuleDialog(parent = null) {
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
            Text.create(this.reverse ? 'Edit proxy rule' : 'Edit bypass rule');
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.width('100%');
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            TextInput.create({ text: this.editInput, placeholder: '*example.com' });
            TextInput.width('100%');
            TextInput.height(44);
            TextInput.fontSize(14);
            TextInput.placeholderColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.onChange((value: string) => {
                this.editInput = value;
            });
        }, TextInput);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
        }, Row);
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new 
                    // 原版 h5.q3 中立按钮 x7.u.f14215x = Delete/删除（w5.k 三键：中立在最左、Space 推右两键）
                    UiaDialogButton(this, { label: { "id": 16777355, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, onAction: () => {
                            const context = this.getUIContext().getHostContext();
                            if (context !== undefined) {
                                this.manager.getConfig(context).removeRule(this.editRuleKey);
                            }
                            this.syncFromConfig();
                            this.closeEditDialog();
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsProxyPage.ets", line: 427, col: 9 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777355, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                const context = this.getUIContext().getHostContext();
                                if (context !== undefined) {
                                    this.manager.getConfig(context).removeRule(this.editRuleKey);
                                }
                                this.syncFromConfig();
                                this.closeEditDialog();
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        label: { "id": 16777355, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                    });
                }
            }, { name: "UiaDialogButton" });
        }
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Blank.create();
            Blank.layoutWeight(1);
        }, Blank);
        Blank.pop();
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new UiaDialogButton(this, { label: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, onAction: () => {
                            this.closeEditDialog();
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsProxyPage.ets", line: 436, col: 9 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                this.closeEditDialog();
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
                    let componentCall = new UiaDialogButton(this, { label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, onAction: () => {
                            const context = this.getUIContext().getHostContext();
                            if (context !== undefined) {
                                const config = this.manager.getConfig(context);
                                config.removeRule(this.editRuleKey);
                                config.addRule(this.editInput.trim());
                            }
                            this.syncFromConfig();
                            this.closeEditDialog();
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsProxyPage.ets", line: 439, col: 9 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                const context = this.getUIContext().getHostContext();
                                if (context !== undefined) {
                                    const config = this.manager.getConfig(context);
                                    config.removeRule(this.editRuleKey);
                                    config.addRule(this.editInput.trim());
                                }
                                this.syncFromConfig();
                                this.closeEditDialog();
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
export function SettingsProxyPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new SettingsProxyPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsProxyPage.ets", line: 463, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "SettingsProxyPage" });
    }
}
(function () {
    if (typeof NavigationBuilderRegister === "function") {
        NavigationBuilderRegister("settingsProxy", wrapBuilder(SettingsProxyPageBuilder));
    }
})();
