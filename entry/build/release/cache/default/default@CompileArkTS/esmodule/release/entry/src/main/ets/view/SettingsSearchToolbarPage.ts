if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { consumeSearchTarget, SearchTargetHost } from "@normalized:N&&&entry/src/main/ets/common/SettingsSearchLocator&";
import i18n from "@ohos:i18n";
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { SearchEngineDef, getBuiltinEngines } from "@normalized:N&&&entry/src/main/ets/common/SearchEngines&";
import { AppBar, AppBarSpacer } from "@normalized:N&&&entry/src/main/ets/components/AppBar&";
import { SettingCheckRow } from "@normalized:N&&&entry/src/main/ets/components/SettingRows&";
import { buildNavSlide } from "@normalized:N&&&entry/src/main/ets/view/PageTransitions&";
import { SettingsEdgeBackTracker } from "@normalized:N&&&entry/src/main/ets/common/SettingsEdgeBack&";
import { VIEW_DRAG_CURVE } from "@normalized:N&&&entry/src/main/ets/common/SwipeBackGesture&";
interface EngineRow {
    // 原版引擎 int id（内置负数、自定义记录主键 ≥1）
    id: number;
    key: string;
    name: string;
    subtitle: string;
    enabled: boolean;
}
export class SettingsSearchToolbarPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.settings = AppSettings.getInstance();
        this.navPathStack = new NavPathStack();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.slideOffset = '0';
        this.rows = [];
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
    rows: EngineRow[];
    private bindAppBar(): void {
        AppBar.show({
            title: { "id": 16777679, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            onBack: () => {
                this.navPathStack.pop();
            }
        }, this);
    }
    aboutToAppear(): void {
        this.reload();
    }
    private allEngines(): SearchEngineDef[] {
        const locale = i18n.System.getSystemLanguage();
        const engines = getBuiltinEngines(locale.startsWith('zh'), locale.startsWith('ru'));
        const all: SearchEngineDef[] = [];
        for (let i = 0; i < engines.length; i++) {
            all.push(engines[i]);
        }
        for (let i = 0; i < this.settings.customEngines.length; i++) {
            const entry = this.settings.customEngines[i];
            all.push(new SearchEngineDef(`custom:${entry.id}`, entry.name, entry.template, entry.id));
        }
        // 原版 ib.q：按 searchToolbarOrder（int id 逗号串）中的位置排序，未登记的排最后（保持原相对序）
        const order = this.settings.searchToolbarOrder;
        const rank = (engine: SearchEngineDef): number => {
            const idx = order.indexOf(String(engine.id));
            return idx >= 0 ? idx : Number.MAX_SAFE_INTEGER;
        };
        all.sort((a: SearchEngineDef, b: SearchEngineDef): number => rank(a) - rank(b));
        return all;
    }
    private reload(): void {
        const disabled = this.settings.searchToolbarDisabled.split(',');
        const defKey = this.settings.engineKey;
        const rows: EngineRow[] = [];
        const engines = this.allEngines();
        for (let i = 0; i < engines.length; i++) {
            const engine = engines[i];
            rows.push({
                id: engine.id,
                key: engine.key,
                name: engine.name,
                subtitle: engine.key === defKey ? '默认' : '',
                enabled: engine.key === defKey || disabled.indexOf(String(engine.id)) < 0
            });
        }
        this.rows = rows;
    }
    // 原版存储格式：引擎 int id 逗号串
    private persistDisabled(): void {
        const disabled: string[] = [];
        for (let i = 0; i < this.rows.length; i++) {
            if (!this.rows[i].enabled) {
                disabled.push(String(this.rows[i].id));
            }
        }
        this.settings.setSearchToolbarDisabled(disabled.join(','));
    }
    private persistOrder(): void {
        const ids: string[] = [];
        for (let i = 0; i < this.rows.length; i++) {
            ids.push(String(this.rows[i].id));
        }
        this.settings.setSearchToolbarOrder(ids.join(','));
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
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsSearchToolbarPage.ets", line: 163, col: 9 });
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
                    // 原版 hb/i6.X1：单一 RecyclerView，[0]=开关行 [1]=「搜索引擎」分组头 [2..]=引擎行；
                    // ItemTouchHelper 长按拖拽仅对 index≥2 生效，落下后 v3() 把顺序写入 e2 键（searchToolbarOrder）
                    List.create();
                    // 原版 hb/i6.X1：单一 RecyclerView，[0]=开关行 [1]=「搜索引擎」分组头 [2..]=引擎行；
                    // ItemTouchHelper 长按拖拽仅对 index≥2 生效，落下后 v3() 把顺序写入 e2 键（searchToolbarOrder）
                    List.width('100%');
                    // 原版 hb/i6.X1：单一 RecyclerView，[0]=开关行 [1]=「搜索引擎」分组头 [2..]=引擎行；
                    // ItemTouchHelper 长按拖拽仅对 index≥2 生效，落下后 v3() 把顺序写入 e2 键（searchToolbarOrder）
                    List.layoutWeight(1);
                    // 原版 hb/i6.X1：单一 RecyclerView，[0]=开关行 [1]=「搜索引擎」分组头 [2..]=引擎行；
                    // ItemTouchHelper 长按拖拽仅对 index≥2 生效，落下后 v3() 把顺序写入 e2 键（searchToolbarOrder）
                    List.edgeEffect(EdgeEffect.Spring);
                    // 原版 hb/i6.X1：单一 RecyclerView，[0]=开关行 [1]=「搜索引擎」分组头 [2..]=引擎行；
                    // ItemTouchHelper 长按拖拽仅对 index≥2 生效，落下后 v3() 把顺序写入 e2 键（searchToolbarOrder）
                    List.onItemDragStart((event: ItemDragInfo, index: number) => {
                        // 原版 c.y()/c.r()：index<2（开关/分组头）不可拖拽
                        if (index < 2) {
                            return;
                        }
                        return { builder: () => {
                                this.DragPreview.call(this, this.rows[index - 2]);
                            } };
                    });
                    // 原版 hb/i6.X1：单一 RecyclerView，[0]=开关行 [1]=「搜索引擎」分组头 [2..]=引擎行；
                    // ItemTouchHelper 长按拖拽仅对 index≥2 生效，落下后 v3() 把顺序写入 e2 键（searchToolbarOrder）
                    List.onItemDrop((event: ItemDragInfo, itemIndex: number, insertIndex: number, isSuccess: boolean) => {
                        if (!isSuccess || itemIndex < 2 || insertIndex < 2 || itemIndex === insertIndex) {
                            return;
                        }
                        const from = itemIndex - 2;
                        const to = insertIndex - 2;
                        const moved = this.rows.splice(from, 1)[0];
                        this.rows.splice(to, 0, moved);
                        // 原版 v3()：拖拽落下后顺序写入 searchToolbarOrder
                        this.persistOrder();
                    });
                }, List);
                {
                    const itemCreation = (elmtId, isInitialRender) => {
                        ViewStackProcessor.StartGetAccessRecordingFor(elmtId);
                        ListItem.create(deepRenderFunction, true);
                        if (!isInitialRender) {
                            ListItem.pop();
                        }
                        ViewStackProcessor.StopGetAccessRecording();
                    };
                    const itemCreation2 = (elmtId, isInitialRender) => {
                        ListItem.create(deepRenderFunction, true);
                    };
                    const deepRenderFunction = (elmtId, isInitialRender) => {
                        itemCreation(elmtId, isInitialRender);
                        {
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                if (isInitialRender) {
                                    let componentCall = new SettingCheckRow(this, {
                                        rowLabel: { "id": 16777572, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_i6_1',
                                        isChecked: this.settings.searchToolbarEnabled,
                                        onCheckRow: (isOn: boolean) => {
                                            this.settings.setSearchToolbarEnabled(isOn);
                                        }
                                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsSearchToolbarPage.ets", line: 168, col: 13 });
                                    ViewV2.create(componentCall);
                                    let paramsLambda = () => {
                                        return {
                                            rowLabel: { "id": 16777572, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                            searchId: 'ssi_i6_1',
                                            isChecked: this.settings.searchToolbarEnabled,
                                            onCheckRow: (isOn: boolean) => {
                                                this.settings.setSearchToolbarEnabled(isOn);
                                            }
                                        };
                                    };
                                    componentCall.paramsGenerator_ = paramsLambda;
                                }
                                else {
                                    this.updateStateVarsOfChildByElmtId(elmtId, {
                                        rowLabel: { "id": 16777572, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_i6_1',
                                        isChecked: this.settings.searchToolbarEnabled
                                    });
                                }
                            }, { name: "SettingCheckRow" });
                        }
                        ListItem.pop();
                    };
                    this.observeComponentCreation2(itemCreation2, ListItem);
                    ListItem.pop();
                }
                {
                    const itemCreation = (elmtId, isInitialRender) => {
                        ViewStackProcessor.StartGetAccessRecordingFor(elmtId);
                        ListItem.create(deepRenderFunction, true);
                        if (!isInitialRender) {
                            ListItem.pop();
                        }
                        ViewStackProcessor.StopGetAccessRecording();
                    };
                    const itemCreation2 = (elmtId, isInitialRender) => {
                        ListItem.create(deepRenderFunction, true);
                    };
                    const deepRenderFunction = (elmtId, isInitialRender) => {
                        itemCreation(elmtId, isInitialRender);
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            Row.create();
                            Row.width('100%');
                            Row.padding({ left: 16, right: 16, top: 14, bottom: 6 });
                        }, Row);
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            Text.create({ "id": 16777805, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                            Text.fontSize(13);
                            Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        }, Text);
                        Text.pop();
                        Row.pop();
                        ListItem.pop();
                    };
                    this.observeComponentCreation2(itemCreation2, ListItem);
                    ListItem.pop();
                }
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    ForEach.create();
                    const forEachItemGenFunction = (_item, index: number) => {
                        const row = _item;
                        {
                            const itemCreation = (elmtId, isInitialRender) => {
                                ViewStackProcessor.StartGetAccessRecordingFor(elmtId);
                                ListItem.create(deepRenderFunction, true);
                                if (!isInitialRender) {
                                    ListItem.pop();
                                }
                                ViewStackProcessor.StopGetAccessRecording();
                            };
                            const itemCreation2 = (elmtId, isInitialRender) => {
                                ListItem.create(deepRenderFunction, true);
                            };
                            const deepRenderFunction = (elmtId, isInitialRender) => {
                                itemCreation(elmtId, isInitialRender);
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    Row.create({ space: 12 });
                                    Row.width('100%');
                                    Row.height(52);
                                    Row.padding({ left: 16, right: 16 });
                                    Row.opacity(this.settings.searchToolbarEnabled ? 1 : 0.5);
                                    Row.onClick(() => {
                                        if (!this.settings.searchToolbarEnabled || row.subtitle !== '') {
                                            return;
                                        }
                                        this.rows[index].enabled = !this.rows[index].enabled;
                                        this.persistDisabled();
                                        this.reload();
                                    });
                                }, Row);
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    Column.create({ space: 2 });
                                    Column.alignItems(HorizontalAlign.Start);
                                    Column.layoutWeight(1);
                                }, Column);
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    Text.create(row.name);
                                    Text.fontSize(15);
                                    Text.fontColor(this.settings.searchToolbarEnabled ? { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                }, Text);
                                Text.pop();
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    If.create();
                                    if (row.subtitle !== '') {
                                        this.ifElseBranchUpdateFunction(0, () => {
                                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                                Text.create(row.subtitle);
                                                Text.fontSize(12);
                                                Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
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
                                Column.pop();
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    Checkbox.create();
                                    Checkbox.select(row.enabled);
                                    Checkbox.enabled(this.settings.searchToolbarEnabled && row.subtitle === '');
                                    Checkbox.onChange((value: boolean) => {
                                        // 原版 i6.k3：副标题非空（默认引擎）不可切换
                                        if (row.subtitle !== '') {
                                            return;
                                        }
                                        this.rows[index].enabled = value;
                                        this.persistDisabled();
                                    });
                                }, Checkbox);
                                Checkbox.pop();
                                Row.pop();
                                ListItem.pop();
                            };
                            this.observeComponentCreation2(itemCreation2, ListItem);
                            ListItem.pop();
                        }
                    };
                    this.forEachUpdateFunction(elmtId, this.rows, forEachItemGenFunction, (row: EngineRow) => `${row.key}_${row.enabled}_${row.subtitle}`, true, false);
                }, ForEach);
                ForEach.pop();
                // 原版 hb/i6.X1：单一 RecyclerView，[0]=开关行 [1]=「搜索引擎」分组头 [2..]=引擎行；
                // ItemTouchHelper 长按拖拽仅对 index≥2 生效，落下后 v3() 把顺序写入 e2 键（searchToolbarOrder）
                List.pop();
                Column.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/SettingsSearchToolbarPage" });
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
    DragPreview(row: EngineRow, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.alignItems(HorizontalAlign.Start);
            Column.padding({ left: 16, right: 16 });
            Column.constraintSize({ minWidth: '100%' });
            Column.height(52);
            Column.justifyContent(FlexAlign.Center);
            Column.backgroundColor({ "id": 16777931, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(row.name);
            Text.fontSize(15);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        }, Text);
        Text.pop();
        Column.pop();
    }
    rerender() {
        this.updateDirtyElements();
    }
}
export function SettingsSearchToolbarPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new SettingsSearchToolbarPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsSearchToolbarPage.ets", line: 328, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "SettingsSearchToolbarPage" });
    }
}
(function () {
    if (typeof NavigationBuilderRegister === "function") {
        NavigationBuilderRegister("settingsSearchToolbar", wrapBuilder(SettingsSearchToolbarPageBuilder));
    }
})();
