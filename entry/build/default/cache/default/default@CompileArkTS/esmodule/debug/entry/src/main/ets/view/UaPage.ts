if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { consumeSearchTarget, SearchTargetHost } from "@normalized:N&&&entry/src/main/ets/common/SettingsSearchLocator&";
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { UA_TABLE, uaByKey, CustomUaEntry } from "@normalized:N&&&entry/src/main/ets/common/UaTable&";
import type { UaDef } from "@normalized:N&&&entry/src/main/ets/common/UaTable&";
import { SettingNavRow, SettingRadioRow, SettingCheckRow } from "@normalized:N&&&entry/src/main/ets/components/SettingRows&";
import { AppBar, AppBarSpacer } from "@normalized:N&&&entry/src/main/ets/components/AppBar&";
import type { BusinessError } from "@ohos:base";
import { computeDialogWidthVp } from "@normalized:N&&&entry/src/main/ets/components/UiaDialogCard&";
import { buildNavSlide } from "@normalized:N&&&entry/src/main/ets/view/PageTransitions&";
import { SettingsEdgeBackTracker } from "@normalized:N&&&entry/src/main/ets/common/SettingsEdgeBack&";
import { VIEW_DRAG_CURVE } from "@normalized:N&&&entry/src/main/ets/common/SwipeBackGesture&";
import { dialogTransition } from "@normalized:N&&&entry/src/main/ets/common/Transitions&";
import { ViaListDialog } from "@normalized:N&&&entry/src/main/ets/components/ViaListDialog&";
export class UaPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.settings = AppSettings.getInstance();
        this.navPathStack = new NavPathStack();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.slideOffset = '0';
        this.desktopDialogId = -1;
        this.desktopOptions = [];
        this.desktopChecked = -1;
        this.scroller = new Scroller();
        this.hlX = 0;
        this.hlY = 0;
        this.hlW = 0;
        this.hlH = 0;
        this.hlAlpha = 0;
        this.menuItems = [];
        this.menuOnSelect = (index: number) => { };
        this.menuDialogId = -1;
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.slideOffset = '0';
        this.desktopDialogId = -1;
        this.desktopOptions = [];
        this.desktopChecked = -1;
        this.hlX = 0;
        this.hlY = 0;
        this.hlW = 0;
        this.hlH = 0;
        this.hlAlpha = 0;
        this.menuItems = [];
    }
    private settings: AppSettings;
    private navPathStack: NavPathStack;
    private settingsEdgeBackTracker: SettingsEdgeBackTracker;
    // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
    @Local
    slideOffset: string;
    // y7.r3：电脑模式下的浏览器标识居中单选弹窗（b0 无按钮：点击即生效并关闭）
    @Local
    desktopDialogId: number;
    @Local
    desktopOptions: string[];
    @Local
    desktopChecked: number;
    private bindAppBar(): void {
        AppBar.show({
            title: { "id": 16777319, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            rightIcon: { "id": 125831481, "type": 40000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            onBack: () => {
                this.navPathStack.pop();
            },
            onRight: () => {
                this.navPathStack.pushPathByName('uaEditPage', 'new', true);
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
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/UaPage.ets", line: 101, col: 9 });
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
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    ForEach.create();
                    const forEachItemGenFunction = _item => {
                        const def = _item;
                        {
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                if (isInitialRender) {
                                    let componentCall = new SettingRadioRow(this, {
                                        rowLabel: def.label,
                                        isSelected: this.settings.uaKey === def.key,
                                        onTapRow: () => {
                                            this.settings.setUaKey(def.key);
                                        }
                                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/UaPage.ets", line: 105, col: 15 });
                                    ViewV2.create(componentCall);
                                    let paramsLambda = () => {
                                        return {
                                            rowLabel: def.label,
                                            isSelected: this.settings.uaKey === def.key,
                                            onTapRow: () => {
                                                this.settings.setUaKey(def.key);
                                            }
                                        };
                                    };
                                    componentCall.paramsGenerator_ = paramsLambda;
                                }
                                else {
                                    this.updateStateVarsOfChildByElmtId(elmtId, {
                                        rowLabel: def.label,
                                        isSelected: this.settings.uaKey === def.key
                                    });
                                }
                            }, { name: "SettingRadioRow" });
                        }
                    };
                    this.forEachUpdateFunction(elmtId, UA_TABLE, forEachItemGenFunction, (def: UaDef) => def.key, false, false);
                }, ForEach);
                ForEach.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    ForEach.create();
                    const forEachItemGenFunction = _item => {
                        const entry = _item;
                        {
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                if (isInitialRender) {
                                    let componentCall = new SettingRadioRow(this, {
                                        rowLabel: entry.title,
                                        isSelected: this.isCustomSelected(entry),
                                        onTapRow: () => {
                                            this.settings.setCustomUa(entry.ua);
                                            this.settings.setUaKey('custom');
                                        },
                                        onLongPressRow: () => {
                                            this.showCustomMenu(entry);
                                        }
                                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/UaPage.ets", line: 115, col: 15 });
                                    ViewV2.create(componentCall);
                                    let paramsLambda = () => {
                                        return {
                                            rowLabel: entry.title,
                                            isSelected: this.isCustomSelected(entry),
                                            onTapRow: () => {
                                                this.settings.setCustomUa(entry.ua);
                                                this.settings.setUaKey('custom');
                                            },
                                            onLongPressRow: () => {
                                                this.showCustomMenu(entry);
                                            }
                                        };
                                    };
                                    componentCall.paramsGenerator_ = paramsLambda;
                                }
                                else {
                                    this.updateStateVarsOfChildByElmtId(elmtId, {
                                        rowLabel: entry.title,
                                        isSelected: this.isCustomSelected(entry)
                                    });
                                }
                            }, { name: "SettingRadioRow" });
                        }
                    };
                    this.forEachUpdateFunction(elmtId, this.settings.customUaList, forEachItemGenFunction, (entry: CustomUaEntry) => entry.title, false, false);
                }, ForEach);
                ForEach.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Text.create({ "id": 16777230, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.fontSize(13);
                    Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.width('100%');
                    Text.padding({ left: 16, top: 16, bottom: 6 });
                }, Text);
                Text.pop();
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new SettingNavRow(this, {
                                rowLabel: { "id": 16777510, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_w7_1',
                                rowValue: this.desktopUaLabel(),
                                onTapRow: () => {
                                    this.pickDesktopUa();
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/UaPage.ets", line: 134, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777510, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'ssi_w7_1',
                                    rowValue: this.desktopUaLabel(),
                                    onTapRow: () => {
                                        this.pickDesktopUa();
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777510, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_w7_1',
                                rowValue: this.desktopUaLabel()
                            });
                        }
                    }, { name: "SettingNavRow" });
                }
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new SettingCheckRow(this, {
                                rowLabel: { "id": 16777511, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_w7_2',
                                rowDesc: { "id": 16777512, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                isChecked: this.settings.simplifyUa,
                                onCheckRow: (isOn: boolean) => {
                                    this.settings.setSimplifyUa(isOn);
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/UaPage.ets", line: 141, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777511, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'ssi_w7_2',
                                    rowDesc: { "id": 16777512, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    isChecked: this.settings.simplifyUa,
                                    onCheckRow: (isOn: boolean) => {
                                        this.settings.setSimplifyUa(isOn);
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777511, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_w7_2',
                                rowDesc: { "id": 16777512, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                isChecked: this.settings.simplifyUa
                            });
                        }
                    }, { name: "SettingCheckRow" });
                }
                Column.pop();
                Scroll.pop();
                Column.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/UaPage" });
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
    private isCustomSelected(entry: CustomUaEntry): boolean {
        return this.settings.uaKey === 'custom' && this.settings.customUa === entry.ua;
    }
    // 原版 r3：候选 = 默认/Chrome(PC)/IE11(PC)/macOS + 全部自定义
    private desktopCandidates(): Array<UaDef | CustomUaEntry> {
        const subsetKeys: string[] = ['default', 'win_chrome', 'win_ie11', 'mac'];
        const list: Array<UaDef | CustomUaEntry> = [];
        for (let i = 0; i < UA_TABLE.length; i++) {
            if (subsetKeys.indexOf(UA_TABLE[i].key) >= 0) {
                list.push(UA_TABLE[i]);
            }
        }
        for (let i = 0; i < this.settings.customUaList.length; i++) {
            list.push(this.settings.customUaList[i]);
        }
        return list;
    }
    private desktopUaLabel(): string {
        if (this.settings.desktopUaKey === 'custom') {
            const found = this.settings.customUaList.find((e: CustomUaEntry): boolean => e.ua === this.settings.desktopCustomUa);
            if (found !== undefined) {
                return found.title;
            }
            return '';
        }
        const def = uaByKey(this.settings.desktopUaKey);
        if (def !== null) {
            return def.label;
        }
        return UA_TABLE[3].label;
    }
    // 原版 y7.r3()：w5.k.l().e0(a12 电脑模式下的浏览器标识).b0(候选, 选中).f0()
    // 候选 = d()>0（自定义）∪ {0 默认, -3 Chrome(PC), -4 IE11(PC), -5 macOS}；居中单选，点击即生效
    private pickDesktopUa(): void {
        const candidates = this.desktopCandidates();
        const options: string[] = [];
        let checked = -1;
        for (let i = 0; i < candidates.length; i++) {
            const item = candidates[i];
            if (item instanceof CustomUaEntry) {
                options.push(item.title);
            }
            else {
                options.push((item as UaDef).label);
            }
            if (item instanceof CustomUaEntry) {
                if (this.settings.desktopUaKey === 'custom' && this.settings.desktopCustomUa === item.ua) {
                    checked = i;
                }
            }
            else if (this.settings.desktopUaKey === (item as UaDef).key) {
                checked = i;
            }
        }
        this.desktopOptions = options;
        this.desktopChecked = checked;
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.DesktopUaDialog();
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: true,
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.desktopDialogId = dialogId;
        }).catch((error: BusinessError) => {
            console.error(`open desktop ua dialog failed: ${error.message}`);
        });
    }
    DesktopUaDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.padding({ top: 12, bottom: 12 });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777510, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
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
            ForEach.create();
            const forEachItemGenFunction = (_item, index: number) => {
                const label = _item;
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    // 原版 layout v.xml + w5.d：16dp 圆形复选框 + drawablePadding 24 + 14sp
                    Row.create({ space: 24 });
                    // 原版 layout v.xml + w5.d：16dp 圆形复选框 + drawablePadding 24 + 14sp
                    Row.width('100%');
                    // 原版 layout v.xml + w5.d：16dp 圆形复选框 + drawablePadding 24 + 14sp
                    Row.padding({ left: 16, right: 16, top: 12, bottom: 12 });
                    // 原版 layout v.xml + w5.d：16dp 圆形复选框 + drawablePadding 24 + 14sp
                    Row.onClick(() => {
                        const candidates = this.desktopCandidates();
                        if (index >= 0 && index < candidates.length) {
                            const item = candidates[index];
                            if (item instanceof CustomUaEntry) {
                                this.settings.setDesktopUaKey('custom');
                                this.settings.setDesktopCustomUa(item.ua);
                            }
                            else {
                                this.settings.setDesktopUaKey((item as UaDef).key);
                            }
                        }
                        this.closeDesktopUaDialog();
                    });
                }, Row);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Circle.create({ width: 16, height: 16 });
                    Circle.fill(this.desktopChecked === index ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : Color.Transparent);
                    Circle.stroke(this.desktopChecked === index ? Color.Transparent : { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Circle.strokeWidth(2);
                }, Circle);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Text.create(label);
                    Text.fontSize(14);
                    Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.maxLines(1);
                    Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                    Text.layoutWeight(1);
                }, Text);
                Text.pop();
                // 原版 layout v.xml + w5.d：16dp 圆形复选框 + drawablePadding 24 + 14sp
                Row.pop();
            };
            this.forEachUpdateFunction(elmtId, this.desktopOptions, forEachItemGenFunction, (label: string) => label, true, false);
        }, ForEach);
        ForEach.pop();
        Column.pop();
    }
    private closeDesktopUaDialog(): void {
        if (this.desktopDialogId < 0) {
            return;
        }
        this.getUIContext().getPromptAction().closeCustomDialog(this.desktopDialogId);
        this.desktopDialogId = -1;
    }
    // 原版 m3：长按自定义 UA → [编辑, 删除]（原版 w5.k.F 无标题纯文本列表）
    private showCustomMenu(entry: CustomUaEntry): void {
        this.menuItems = [{ "id": 16777393, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777355, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
        this.menuOnSelect = (index: number): void => {
            this.closeMenuDialog();
            if (index === 0) {
                this.navPathStack.pushPathByName('uaEditPage', entry.title, true);
            }
            else {
                this.removeCustom(entry);
            }
        };
        this.openMenuDialog();
    }
    // ---- 原版 w5.k 列表弹窗共享状态（本页仅一处菜单，单实例即可）----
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
            console.error(`open custom ua menu dialog failed: ${error.message}`);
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
                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/UaPage.ets", line: 388, col: 5 });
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
    // 原版 k3：删除自定义；若为当前选中项则回退到列表首项（默认）
    private removeCustom(entry: CustomUaEntry): void {
        const wasSelected = this.isCustomSelected(entry);
        this.settings.removeCustomUaEntry(entry.title);
        if (wasSelected) {
            this.settings.setCustomUa('');
            this.settings.setUaKey('default');
        }
    }
    rerender() {
        this.updateDirtyElements();
    }
}
export function UaPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new UaPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/UaPage.ets", line: 417, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "UaPage" });
    }
}
(function () {
    if (typeof NavigationBuilderRegister === "function") {
        NavigationBuilderRegister("uaPage", wrapBuilder(UaPageBuilder));
    }
})();
