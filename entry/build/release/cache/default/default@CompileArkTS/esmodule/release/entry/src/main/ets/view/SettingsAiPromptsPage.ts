if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { CopilotStore } from "@normalized:N&&&entry/src/main/ets/common/CopilotStore&";
import type { AiSuggestion } from "@normalized:N&&&entry/src/main/ets/common/CopilotStore&";
import { AppBar, AppBarSpacer } from "@normalized:N&&&entry/src/main/ets/components/AppBar&";
import { buildNavSlide } from "@normalized:N&&&entry/src/main/ets/view/PageTransitions&";
import { SettingsEdgeBackTracker } from "@normalized:N&&&entry/src/main/ets/common/SettingsEdgeBack&";
import { VIEW_DRAG_CURVE } from "@normalized:N&&&entry/src/main/ets/common/SwipeBackGesture&";
import type { BusinessError } from "@ohos:base";
import { computeDialogWidthVp } from "@normalized:N&&&entry/src/main/ets/components/UiaDialogCard&";
import { ViaListDialog } from "@normalized:N&&&entry/src/main/ets/components/ViaListDialog&";
export class SettingsAiPromptsPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.store = CopilotStore.getInstance();
        this.navPathStack = new NavPathStack();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.slideOffset = '0';
        this.systemPrompts = [];
        this.templatePrompts = [];
        this.isEmpty = false;
        this.menuItems = [];
        this.menuOnSelect = (index: number) => { };
        this.menuDialogId = -1;
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.slideOffset = '0';
        this.systemPrompts = [];
        this.templatePrompts = [];
        this.isEmpty = false;
        this.menuItems = [];
    }
    private store: CopilotStore;
    private navPathStack: NavPathStack;
    private settingsEdgeBackTracker: SettingsEdgeBackTracker;
    // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
    @Local
    slideOffset: string;
    @Local
    systemPrompts: AiSuggestion[];
    @Local
    templatePrompts: AiSuggestion[];
    @Local
    isEmpty: boolean;
    private bindAppBar(): void {
        AppBar.show({
            title: { "id": 16777266, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            // 原版 z.b(1,1,ic_add,「新建」)：右上角加号 → 弹类型选择（系统提示词/消息模板）
            rightIcon: { "id": 16777972, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            onRight: () => {
                this.pickNewType();
            },
            onBack: () => {
                this.navPathStack.pop();
            }
        }, this);
    }
    // 原版 t3()/q3()：加载并按 type 分组
    private async reload(): Promise<void> {
        const all = await this.store.suggestions();
        const system: AiSuggestion[] = [];
        const template: AiSuggestion[] = [];
        for (let i = 0; i < all.length; i++) {
            if (all[i].type === 1) {
                system.push(all[i]);
            }
            else if (all[i].type === 2) {
                template.push(all[i]);
            }
        }
        this.systemPrompts = system;
        this.templatePrompts = template;
        this.isEmpty = system.length === 0 && template.length === 0;
    }
    // 原版 a9/z.s3(view, null)：新建时弹「系统提示词/消息模板」选择（无标题纯文本列表）
    private pickNewType(): void {
        this.menuItems = [{ "id": 16777275, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777256, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
        this.menuOnSelect = (index: number): void => {
            this.closeMenuDialog();
            if (index === 0) {
                this.navPathStack.pushPathByName('aiPromptEdit', JSON.stringify({ type: 1 }), true);
            }
            else {
                this.navPathStack.pushPathByName('aiPromptEdit', JSON.stringify({ type: 2 }), true);
            }
        };
        this.openMenuDialog();
    }
    // ---- 原版 w5.k 列表弹窗共享状态（本页两处菜单共用，一次只显示一个）----
    @Local
    menuItems: ResourceStr[];
    private menuOnSelect: (index: number) => void;
    private menuDialogId: number;
    private openMenuDialog(): void {
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.MenuDialog();
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: true,
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.menuDialogId = dialogId;
        }).catch((error: BusinessError) => {
            console.error(`open prompts menu dialog failed: ${error.message}`);
        });
    }
    MenuDialog(parent = null) {
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new ViaListDialog(this, {
                        items: this.menuItems,
                        onSelect: (index: number): void => {
                            this.menuOnSelect(index);
                        }
                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsAiPromptsPage.ets", line: 96, col: 5 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            items: this.menuItems,
                            onSelect: (index: number): void => {
                                this.menuOnSelect(index);
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        items: this.menuItems
                    });
                }
            }, { name: "ViaListDialog" });
        }
    }
    private closeMenuDialog(): void {
        if (this.menuDialogId < 0) {
            return;
        }
        this.getUIContext().getPromptAction().closeCustomDialog(this.menuDialogId);
        this.menuDialogId = -1;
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
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsAiPromptsPage.ets", line: 115, col: 9 });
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
                    // 原版 z8/r3.b：空列表占位视图
                    if (this.isEmpty) {
                        this.ifElseBranchUpdateFunction(0, () => {
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Text.create('¯\\_(ツ)_/¯');
                                Text.fontSize(18);
                                Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                Text.margin({ top: 64 });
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
                    If.create();
                    if (this.systemPrompts.length > 0) {
                        this.ifElseBranchUpdateFunction(0, () => {
                            this.GroupHeader.bind(this)({ "id": 16777275, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                ForEach.create();
                                const forEachItemGenFunction = _item => {
                                    const item = _item;
                                    this.PromptRow.bind(this)(item);
                                };
                                this.forEachUpdateFunction(elmtId, this.systemPrompts, forEachItemGenFunction, (item: AiSuggestion) => `sys_${item.id}_${item.name}`, false, false);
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
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    If.create();
                    if (this.templatePrompts.length > 0) {
                        this.ifElseBranchUpdateFunction(0, () => {
                            this.GroupHeader.bind(this)({ "id": 16777256, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                ForEach.create();
                                const forEachItemGenFunction = _item => {
                                    const item = _item;
                                    this.PromptRow.bind(this)(item);
                                };
                                this.forEachUpdateFunction(elmtId, this.templatePrompts, forEachItemGenFunction, (item: AiSuggestion) => `tpl_${item.id}_${item.name}`, false, false);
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
                Column.pop();
                Scroll.pop();
                Column.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/SettingsAiPromptsPage" });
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
                this.bindAppBar();
                this.reload();
            });
            NavDestination.onWillAppear(() => {
                this.bindAppBar();
                this.reload();
            });
            NavDestination.onShown(() => {
                this.bindAppBar();
                this.reload();
            });
            NavDestination.onWillDisappear(() => {
                AppBar.maybeHide(this);
            });
        }, NavDestination);
        NavDestination.pop();
    }
    GroupHeader(label: ResourceStr, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(label);
            Text.fontSize(13);
            Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.width('100%');
            Text.padding({ left: 16, right: 16, top: 14, bottom: 6 });
        }, Text);
        Text.pop();
    }
    PromptRow(item: AiSuggestion, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.alignItems(HorizontalAlign.Start);
            Column.padding({ left: 16, right: 16, top: 13, bottom: 13 });
            Column.onClick(() => {
                // 原版 a9/z.s3(view, id)：点击进入编辑页
                this.navPathStack.pushPathByName('aiPromptEdit', JSON.stringify({ id: item.id }), true);
            });
            globalThis.Gesture.create(GesturePriority.Low);
            LongPressGesture.create();
            LongPressGesture.onAction(() => {
                this.itemMenu(item);
            });
            LongPressGesture.pop();
            globalThis.Gesture.pop();
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(item.name);
            Text.fontSize(15);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
        }, Text);
        Text.pop();
        Column.pop();
    }
    // 原版 a9/z.p3：长按弹「编辑/删除」列表对话框（w5.k.F 无标题两项）
    private itemMenu(item: AiSuggestion): void {
        this.menuItems = [{ "id": 16777247, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777246, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
        this.menuOnSelect = (index: number): void => {
            this.closeMenuDialog();
            if (index === 0) {
                this.navPathStack.pushPathByName('aiPromptEdit', JSON.stringify({ id: item.id }), true);
            }
            else {
                this.store.deleteSuggestion(item.id).then(() => {
                    this.reload();
                });
            }
        };
        this.openMenuDialog();
    }
    rerender() {
        this.updateDirtyElements();
    }
}
export function SettingsAiPromptsPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new SettingsAiPromptsPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsAiPromptsPage.ets", line: 254, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "SettingsAiPromptsPage" });
    }
}
(function () {
    if (typeof NavigationBuilderRegister === "function") {
        NavigationBuilderRegister("aiPrompts", wrapBuilder(SettingsAiPromptsPageBuilder));
    }
})();
