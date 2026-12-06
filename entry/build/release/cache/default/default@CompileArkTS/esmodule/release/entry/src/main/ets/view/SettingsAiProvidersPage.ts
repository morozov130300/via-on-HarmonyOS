if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { consumeSearchTarget, SearchTargetHost } from "@normalized:N&&&entry/src/main/ets/common/SettingsSearchLocator&";
import { CopilotStore, presetBackend, AI_PRESET_ORDER_ZH } from "@normalized:N&&&entry/src/main/ets/common/CopilotStore&";
import type { AiBackend } from "@normalized:N&&&entry/src/main/ets/common/CopilotStore&";
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { SettingRadioRow } from "@normalized:N&&&entry/src/main/ets/components/SettingRows&";
import { AppBar, AppBarSpacer } from "@normalized:N&&&entry/src/main/ets/components/AppBar&";
import { buildNavSlide } from "@normalized:N&&&entry/src/main/ets/view/PageTransitions&";
import { SettingsEdgeBackTracker } from "@normalized:N&&&entry/src/main/ets/common/SettingsEdgeBack&";
import { VIEW_DRAG_CURVE } from "@normalized:N&&&entry/src/main/ets/common/SwipeBackGesture&";
import type { BusinessError } from "@ohos:base";
import { computeDialogWidthVp } from "@normalized:N&&&entry/src/main/ets/components/UiaDialogCard&";
import { ViaListDialog } from "@normalized:N&&&entry/src/main/ets/components/ViaListDialog&";
export class SettingsAiProvidersPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.settings = AppSettings.getInstance();
        this.store = CopilotStore.getInstance();
        this.navPathStack = new NavPathStack();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.slideOffset = '0';
        this.rows = [];
        this.noneSelected = false;
        this.menuTitle = '';
        this.menuItems = [];
        this.menuOnSelect = (index: number) => { };
        this.menuDialogId = -1;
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
        this.rows = [];
        this.noneSelected = false;
        this.menuTitle = '';
        this.menuItems = [];
        this.hlX = 0;
        this.hlY = 0;
        this.hlW = 0;
        this.hlH = 0;
        this.hlAlpha = 0;
    }
    private settings: AppSettings;
    private store: CopilotStore;
    private navPathStack: NavPathStack;
    private settingsEdgeBackTracker: SettingsEdgeBackTracker;
    // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
    @Local
    slideOffset: string;
    @Local
    rows: AiBackend[];
    @Local
    noneSelected: boolean;
    private bindAppBar(): void {
        AppBar.show({
            title: { "id": 16777267, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            rightIcon: { "id": 16777972, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            onRight: () => {
                this.pickNew();
            },
            onBack: () => {
                this.navPathStack.pop();
            }
        }, this);
    }
    // k.t3()/n3()：加载服务商列表
    private async reload(): Promise<void> {
        const list = await this.store.backends();
        const current = this.settings.aiBackend;
        let none = true;
        const rows: AiBackend[] = [];
        for (let i = 0; i < list.length; i++) {
            if (list[i].id === current) {
                none = false;
            }
            rows.push(list[i]);
        }
        this.rows = rows;
        this.noneSelected = none;
    }
    // k.s3(null)：新建 → 预设选择（p9.s.d() 中文序；presetBackend 空则「自定义」）
    private pickNew(): void {
        const keys = AI_PRESET_ORDER_ZH;
        if (keys.length === 0) {
            this.navPathStack.pushPathByName('aiProviderEdit', '', true);
            return;
        }
        const items: ResourceStr[] = [];
        for (let i = 0; i < keys.length; i++) {
            const preset = presetBackend(keys[i]);
            items.push(preset === null ? { "id": 16777245, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : preset.name);
        }
        this.menuTitle = { "id": 16777257, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        this.menuItems = items;
        this.menuOnSelect = (index: number): void => {
            this.closeMenuDialog();
            if (index >= 0 && index < keys.length) {
                // k.h3()：g6.i.g(r0, G3(strArrD[i10]))
                this.navPathStack.pushPathByName('aiProviderEdit', JSON.stringify({ preset: keys[index] }), true);
            }
        };
        this.openMenuDialog();
    }
    // ---- 原版 w5.k 列表弹窗共享状态（本页两处菜单共用，一次只显示一个）----
    @Local
    menuTitle: ResourceStr;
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
            console.error(`open providers menu dialog failed: ${error.message}`);
        });
    }
    MenuDialog(parent = null) {
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new ViaListDialog(this, {
                        title: this.menuTitle,
                        items: this.menuItems,
                        onSelect: (index: number): void => {
                            this.menuOnSelect(index);
                        }
                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsAiProvidersPage.ets", line: 107, col: 5 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            title: this.menuTitle,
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
                        title: this.menuTitle,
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
    // k.u3()：选择服务商（相同则忽略；「无」= 置空）
    private async pick(id: string): Promise<void> {
        const current = this.settings.aiBackend;
        const same = id === '' ? current === '' : id === current;
        if (same) {
            return;
        }
        this.settings.setAiBackend(id);
        this.reload();
    }
    // k.r3()：删除服务商（删除当前项 → u3(null) 置空，否则刷新）
    private async remove(id: string): Promise<void> {
        await this.store.deleteBackend(id);
        if (id === this.settings.aiBackend) {
            this.pick('');
        }
        else {
            this.reload();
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
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsAiProvidersPage.ets", line: 203, col: 9 });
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
                            // q3()：首行「无」
                            SettingRadioRow(this, {
                                rowLabel: { "id": 16777262, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_o_1',
                                isSelected: this.noneSelected,
                                onTapRow: () => {
                                    this.pick('');
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsAiProvidersPage.ets", line: 207, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777262, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'ssi_o_1',
                                    isSelected: this.noneSelected,
                                    onTapRow: () => {
                                        this.pick('');
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777262, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_o_1',
                                isSelected: this.noneSelected
                            });
                        }
                    }, { name: "SettingRadioRow" });
                }
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    ForEach.create();
                    const forEachItemGenFunction = _item => {
                        const backend = _item;
                        {
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                if (isInitialRender) {
                                    let componentCall = new SettingRadioRow(this, {
                                        rowLabel: backend.name,
                                        isSelected: backend.id === this.settings.aiBackend,
                                        onTapRow: () => {
                                            this.pick(backend.id);
                                        },
                                        onLongPressRow: () => {
                                            this.itemMenu(backend);
                                        }
                                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsAiProvidersPage.ets", line: 215, col: 15 });
                                    ViewV2.create(componentCall);
                                    let paramsLambda = () => {
                                        return {
                                            rowLabel: backend.name,
                                            isSelected: backend.id === this.settings.aiBackend,
                                            onTapRow: () => {
                                                this.pick(backend.id);
                                            },
                                            onLongPressRow: () => {
                                                this.itemMenu(backend);
                                            }
                                        };
                                    };
                                    componentCall.paramsGenerator_ = paramsLambda;
                                }
                                else {
                                    this.updateStateVarsOfChildByElmtId(elmtId, {
                                        rowLabel: backend.name,
                                        isSelected: backend.id === this.settings.aiBackend
                                    });
                                }
                            }, { name: "SettingRadioRow" });
                        }
                    };
                    this.forEachUpdateFunction(elmtId, this.rows, forEachItemGenFunction, (backend: AiBackend) => `${backend.id}_${backend.name}_${backend.id === this.settings.aiBackend}`, false, false);
                }, ForEach);
                ForEach.pop();
                Column.pop();
                Scroll.pop();
                Column.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/SettingsAiProvidersPage" });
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
                this.reload();
            });
            NavDestination.onWillAppear(() => {
                this.bindAppBar();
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
    // k.k3()/j3()：长按菜单 [编辑, 删除]（原版 w5.k.F 无标题两项列表）
    private itemMenu(backend: AiBackend): void {
        this.menuTitle = '';
        this.menuItems = [{ "id": 16777247, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777246, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
        this.menuOnSelect = (index: number): void => {
            this.closeMenuDialog();
            if (index === 0) {
                this.navPathStack.pushPathByName('aiProviderEdit', JSON.stringify({ id: backend.id }), true);
            }
            else {
                this.remove(backend.id);
            }
        };
        this.openMenuDialog();
    }
    rerender() {
        this.updateDirtyElements();
    }
}
export function SettingsAiProvidersPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new SettingsAiProvidersPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsAiProvidersPage.ets", line: 315, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "SettingsAiProvidersPage" });
    }
}
(function () {
    if (typeof NavigationBuilderRegister === "function") {
        NavigationBuilderRegister("aiProviders", wrapBuilder(SettingsAiProvidersPageBuilder));
    }
})();
