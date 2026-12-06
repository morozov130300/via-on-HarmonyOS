if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { consumeSearchTarget, SearchTargetHost } from "@normalized:N&&&entry/src/main/ets/common/SettingsSearchLocator&";
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { computeDialogWidthVp } from "@normalized:N&&&entry/src/main/ets/components/UiaDialogCard&";
import { dialogTransition } from "@normalized:N&&&entry/src/main/ets/common/Transitions&";
import { SettingCheckRow, SettingNavRow } from "@normalized:N&&&entry/src/main/ets/components/SettingRows&";
import { AppBar, AppBarSpacer } from "@normalized:N&&&entry/src/main/ets/components/AppBar&";
import { UiaIcon } from "@normalized:N&&&entry/src/main/ets/components/UiaIcon&";
import { buildNavSlide } from "@normalized:N&&&entry/src/main/ets/view/PageTransitions&";
import { SettingsEdgeBackTracker } from "@normalized:N&&&entry/src/main/ets/common/SettingsEdgeBack&";
import { VIEW_DRAG_CURVE } from "@normalized:N&&&entry/src/main/ets/common/SwipeBackGesture&";
const LAYOUT_TRADITIONAL: number = 0;
const LAYOUT_TOOLBAR_TOP: number = 1;
const LAYOUT_TOOLBAR_BOTTOM: number = 2;
const LAYOUT_DOUBLE: number = 3;
const ROW_H: number = 48;
class OptionItem {
    label: string;
    value: number;
    constructor(label: string, value: number) {
        this.label = label;
        this.value = value;
    }
}
// 原版 hb/v4.b()：动作编号 → 文案，值一律为 string.json 资源名（中英双语各一份），
// 取值经 resourceText()/getStringByNameSync，禁止硬编码中文否则英文环境失效。
// 语义逐条对应原版 x7.u：G9=无操作、M9=刷新、O9=回顶、y9=到底、D9=输入网址…
const ACTION_NAME_KEYS: Record<number, string> = {
    0: 'orig_pm',
    1: 'refresh',
    2: 'orig_pu',
    3: 'orig_pe',
    4: 'search_or_type_url',
    5: 'orig_ad',
    6: 'add_bookmark',
    7: 'orig_po',
    8: 'orig_pq',
    9: 'orig_pf',
    10: 'orig_pk',
    11: 'orig_pl',
    12: 'orig_pg',
    13: 'orig_ph',
    14: 'find_in_page',
    15: 'translate',
    16: 'close_all_tabs',
    17: 'orig_qa',
    18: 'orig_q1',
    19: 'save',
    20: 'view_source',
    23: 'orig_pt',
    24: 'read_aloud_menu',
    25: 'reader_mode',
    26: 'orig_pr',
    27: 'duplicate_tab',
    28: 'orig_pp',
    29: 'orig_pd',
    30: 'orig_pn'
};
class ActionGroup {
    // titleKey = string.json 资源名（中英各一份），渲染时按当前语言取。
    titleKey: string;
    items: number[];
    constructor(titleKey: string, items: number[]) {
        this.titleKey = titleKey;
        this.items = items;
    }
}
// 原版 hb/l6.i3()：分组顺序与归属（标题资源 x7.u.f14169t5/Nd/B0/Qh）
const ACTION_GROUPS: ActionGroup[] = [
    new ActionGroup('orig_vp', [5, 10, 11, 12, 13, 9, 16, 27]),
    new ActionGroup('orig_j7', [7, 30, 8, 23, 28, 26, 14, 15, 24, 25, 29]),
    new ActionGroup('orig_bg', [4]),
    new ActionGroup('orig_a1r', [19, 1, 20, 6, 18, 17, 2, 3])
];
// 动作编号 → 资源名（原版 hb/v4.b()），导出供「操作设定」页（hb/u4 预览 Snackbar）复用
export const TOOLBAR_ACTION_NAMES: Record<number, string> = ACTION_NAME_KEYS;
// 资源名 → 当前语言文案；取不到时回退为键名，绝不回退中文硬编码。
export function toolbarActionText(context: UIContext | undefined, action: number): string {
    const key = ACTION_NAME_KEYS[action];
    if (key === undefined) {
        return '';
    }
    if (context === undefined) {
        return key;
    }
    try {
        return context.getHostContext()!.resourceManager.getStringByNameSync(key);
    }
    catch (error) {
        return key;
    }
}
// 应用布局数组 = 原版 arrays array i（a07/a06/a05/a03）
const LAYOUT_OPTIONS: OptionItem[] = [
    new OptionItem('layout_traditional', LAYOUT_TRADITIONAL),
    new OptionItem('layout_toolbar_top', LAYOUT_TOOLBAR_TOP),
    new OptionItem('layout_toolbar_bottom', LAYOUT_TOOLBAR_BOTTOM),
    new OptionItem('layout_double_toolbar', LAYOUT_DOUBLE)
];
// 自动隐藏数组 = 原版 arrays array d（jt/ju/jv）
const AUTO_HIDE_OPTIONS: OptionItem[] = [
    new OptionItem('auto_hide_always', 0),
    new OptionItem('auto_hide_swipe', 1),
    new OptionItem('auto_hide_tap', 2)
];
// 地址栏内容数组 = 原版 arrays array k（kg/kh/a0y）
const ADDRESS_CONTENT_OPTIONS: OptionItem[] = [
    new OptionItem('content_title', 0),
    new OptionItem('content_address', 1),
    new OptionItem('content_domain', 2)
];
export class SettingsToolbarPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.settings = AppSettings.getInstance();
        this.navPathStack = new NavPathStack();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.slideOffset = '0';
        this.layoutDialogId = -1;
        this.autoHideDialogId = -1;
        this.addressContentDialogId = -1;
        this.tabBarPickDialogId = -1;
        this.pickerDialogId = -1;
        this.pickerTarget = '';
        this.pickerValue = 0;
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
        this.layoutDialogId = -1;
        this.autoHideDialogId = -1;
        this.addressContentDialogId = -1;
        this.tabBarPickDialogId = -1;
        this.pickerDialogId = -1;
        this.pickerTarget = '';
        this.pickerValue = 0;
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
    layoutDialogId: number;
    @Local
    autoHideDialogId: number;
    @Local
    addressContentDialogId: number;
    @Local
    tabBarPickDialogId: number;
    @Local
    pickerDialogId: number;
    @Local
    pickerTarget: string;
    @Local
    pickerValue: number;
    private bindAppBar(): void {
        AppBar.show({
            title: { "id": 16777835, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            onBack: () => {
                this.navPathStack.pop();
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
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsToolbarPage.ets", line: 206, col: 9 });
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
                // 原版 p3() 第一项 ib.b0：真实工具栏布局预览（ToolbarsViewDelegate）
                this.PreviewItem.bind(this)();
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new 
                            // v7.5.0 对齐（原版 FabPreferenceViewDelegate）：悬浮球常驻开关
                            SettingCheckRow(this, {
                                rowLabel: { "id": 16777409, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_v4_m10002',
                                rowDesc: { "id": 16777408, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                isChecked: this.settings.fabEnabled,
                                onCheckRow: (isOn: boolean): void => {
                                    this.settings.setFabEnabled(isOn);
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsToolbarPage.ets", line: 213, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777409, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'ssi_v4_m10002',
                                    rowDesc: { "id": 16777408, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    isChecked: this.settings.fabEnabled,
                                    onCheckRow: (isOn: boolean): void => {
                                        this.settings.setFabEnabled(isOn);
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777409, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_v4_m10002',
                                rowDesc: { "id": 16777408, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                isChecked: this.settings.fabEnabled
                            });
                        }
                    }, { name: "SettingCheckRow" });
                }
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new SettingNavRow(this, {
                                rowLabel: { "id": 16777292, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_l7_1',
                                rowValue: this.layoutLabel(),
                                onTapRow: () => {
                                    this.openLayoutDialog();
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsToolbarPage.ets", line: 222, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777292, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'ssi_l7_1',
                                    rowValue: this.layoutLabel(),
                                    onTapRow: () => {
                                        this.openLayoutDialog();
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777292, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_l7_1',
                                rowValue: this.layoutLabel()
                            });
                        }
                    }, { name: "SettingNavRow" });
                }
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new SettingNavRow(this, {
                                rowLabel: { "id": 16777297, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_l7_2',
                                rowValue: this.autoHideLabel(),
                                onTapRow: () => {
                                    this.openAutoHideDialog();
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsToolbarPage.ets", line: 229, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777297, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'ssi_l7_2',
                                    rowValue: this.autoHideLabel(),
                                    onTapRow: () => {
                                        this.openAutoHideDialog();
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777297, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_l7_2',
                                rowValue: this.autoHideLabel()
                            });
                        }
                    }, { name: "SettingNavRow" });
                }
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new SettingCheckRow(this, {
                                rowLabel: { "id": 16777400, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_l7_3',
                                isChecked: this.settings.tabBarEnabled,
                                onCheckRow: (isOn: boolean) => {
                                    this.toggleTabBar(isOn);
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsToolbarPage.ets", line: 236, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777400, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'ssi_l7_3',
                                    isChecked: this.settings.tabBarEnabled,
                                    onCheckRow: (isOn: boolean) => {
                                        this.toggleTabBar(isOn);
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777400, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_l7_3',
                                isChecked: this.settings.tabBarEnabled
                            });
                        }
                    }, { name: "SettingCheckRow" });
                }
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new SettingNavRow(this, {
                                rowLabel: { "id": 16777228, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_l7_4',
                                rowValue: this.addressContentLabel(),
                                onTapRow: () => {
                                    this.openAddressContentDialog();
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsToolbarPage.ets", line: 243, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777228, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'ssi_l7_4',
                                    rowValue: this.addressContentLabel(),
                                    onTapRow: () => {
                                        this.openAddressContentDialog();
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777228, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_l7_4',
                                rowValue: this.addressContentLabel()
                            });
                        }
                    }, { name: "SettingNavRow" });
                }
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new SettingCheckRow(this, {
                                rowLabel: { "id": 16777335, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_l7_5',
                                rowDesc: { "id": 16777336, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                isChecked: this.settings.toolbarColorAdapt,
                                onCheckRow: (isOn: boolean) => {
                                    this.settings.setToolbarColorAdapt(isOn);
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsToolbarPage.ets", line: 250, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777335, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'ssi_l7_5',
                                    rowDesc: { "id": 16777336, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    isChecked: this.settings.toolbarColorAdapt,
                                    onCheckRow: (isOn: boolean) => {
                                        this.settings.setToolbarColorAdapt(isOn);
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777335, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_l7_5',
                                rowDesc: { "id": 16777336, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                isChecked: this.settings.toolbarColorAdapt
                            });
                        }
                    }, { name: "SettingCheckRow" });
                }
                Column.pop();
                Scroll.pop();
                Column.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/SettingsToolbarPage" });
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
    // 原版 ib/m.d()：预览 = 说明文字 + 一条真实工具栏（g0）
    // 提示文案 x7.u.zu：「点击下列按钮来设置它的长按事件，长按查看它的事件。你也可以滑动工具栏来设置滑动事件。」
    // 文字 padding 16/10（h6.a.H(1,16,10,16,10)），工具栏高 48dp（dimen b），无圆角/描边/卡片容器
    PreviewItem(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777715, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.width('100%');
            Text.padding({ left: 16, right: 16, top: 10, bottom: 10 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 原版 g0.i()：地址槽未填充时宽度 0，五个图标槽各 weight 1
            Row.create();
            // 原版 g0.i()：地址槽未填充时宽度 0，五个图标槽各 weight 1
            Row.width('100%');
            // 原版 g0.i()：地址槽未填充时宽度 0，五个图标槽各 weight 1
            Row.height(ROW_H);
            globalThis.Gesture.create(GesturePriority.Low);
            PanGesture.create({ fingers: 1, direction: PanDirection.Horizontal, distance: 1 });
            PanGesture.onActionEnd((event: GestureEvent) => {
                const fraction = px2vp(event.offsetX) / 84;
                if (Math.abs(fraction) <= 0.8) {
                    return;
                }
                this.openActionPicker(fraction > 0 ? 'swipe0' : 'swipe1');
            });
            PanGesture.pop();
            globalThis.Gesture.pop();
        }, Row);
        this.PreviewSlot.bind(this)('back', { "id": 16777974, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 0);
        this.PreviewSlot.bind(this)('forward', { "id": 16777974, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 180);
        this.PreviewSlot.bind(this)('home', { "id": 16777998, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 0);
        this.PreviewTabsSlot.bind(this)();
        this.PreviewSlot.bind(this)('menu', { "id": 16778002, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 0);
        // 原版 g0.i()：地址槽未填充时宽度 0，五个图标槽各 weight 1
        Row.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 原版 ToolbarsViewDelegate.d()：FAB 演示悬浮球（mark.via.settings.helper.a），
            // 铺在预览工具栏下方 FrameLayout 右下角（x=80|RIGHT|BOTTOM，margin 12dp）；
            // 图标 fab ic（L1/Bf tint 强调色），padding 10dp，背景椭圆 shadow。
            // 点击 K(FAB) → toast it 提示；拖出四向（30dp 阈值，0.75 增益、40% 距离提交）
            // → Snackbar 显示当前动作 + 「修改」→ 选择器。
            Stack.create();
            // 原版 ToolbarsViewDelegate.d()：FAB 演示悬浮球（mark.via.settings.helper.a），
            // 铺在预览工具栏下方 FrameLayout 右下角（x=80|RIGHT|BOTTOM，margin 12dp）；
            // 图标 fab ic（L1/Bf tint 强调色），padding 10dp，背景椭圆 shadow。
            // 点击 K(FAB) → toast it 提示；拖出四向（30dp 阈值，0.75 增益、40% 距离提交）
            // → Snackbar 显示当前动作 + 「修改」→ 选择器。
            Stack.width('100%');
            // 原版 ToolbarsViewDelegate.d()：FAB 演示悬浮球（mark.via.settings.helper.a），
            // 铺在预览工具栏下方 FrameLayout 右下角（x=80|RIGHT|BOTTOM，margin 12dp）；
            // 图标 fab ic（L1/Bf tint 强调色），padding 10dp，背景椭圆 shadow。
            // 点击 K(FAB) → toast it 提示；拖出四向（30dp 阈值，0.75 增益、40% 距离提交）
            // → Snackbar 显示当前动作 + 「修改」→ 选择器。
            Stack.height(80);
            // 原版 ToolbarsViewDelegate.d()：FAB 演示悬浮球（mark.via.settings.helper.a），
            // 铺在预览工具栏下方 FrameLayout 右下角（x=80|RIGHT|BOTTOM，margin 12dp）；
            // 图标 fab ic（L1/Bf tint 强调色），padding 10dp，背景椭圆 shadow。
            // 点击 K(FAB) → toast it 提示；拖出四向（30dp 阈值，0.75 增益、40% 距离提交）
            // → Snackbar 显示当前动作 + 「修改」→ 选择器。
            Stack.alignContent(Alignment.BottomEnd);
        }, Stack);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width(42);
            Column.height(42);
            Column.justifyContent(FlexAlign.Center);
            Column.alignItems(HorizontalAlign.Center);
            Column.borderRadius(21);
            Column.backgroundColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.opacity(0.9);
            Column.shadow({ radius: 8, color: 'rgba(0,0,0,0.3)', offsetX: 0, offsetY: 2 });
            Column.onClick(() => {
                // 原版 helper/a 构造：setOnClickListener → K(FAB) → n7.K → toast f14018i5(it)
                this.getUIContext().getPromptAction().showToast({
                    message: { "id": 16777585, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: 2000
                });
            });
            globalThis.Gesture.create(GesturePriority.Low);
            PanGesture.create({ fingers: 1, direction: PanDirection.All, distance: 5 });
            PanGesture.onActionEnd((event: GestureEvent) => {
                const dir = this.fabDragDir(px2vp(event.offsetX), px2vp(event.offsetY));
                if (dir < 0) {
                    return;
                }
                // 原版 helper/a.b(dir)：回弹后 K(FAB_LEFT/RIGHT/UP/DOWN)
                // → n7.K → Snackbar zr「%1$s：%2$s」（iq/ir/is/ip 方向名 + v4.b 动作名）+ 修改
                const targets: string[] = ['fab0', 'fab1', 'fab2', 'fab3'];
                const dirNames: string[] = ['向左拖动', '向右拖动', '向上拖动', '向下拖动'];
                this.showActionSnackbar(dirNames[dir], this.actionValueOf(targets[dir]), targets[dir]);
            });
            PanGesture.pop();
            globalThis.Gesture.pop();
        }, Column);
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new 
                    // 原版 helper/a e(dir)→u0.a：拖动方向换动作图标（back/forward/up/down），
                    // 静止态 = fab 本体图标；预览里固定用菜单图标（与 Index FAB 静止态一致）
                    UiaIcon(this, {
                        icon: { "id": 16778002, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                        iconSize: 22,
                        iconColor: { "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsToolbarPage.ets", line: 369, col: 11 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            icon: { "id": 16778002, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            iconSize: 22,
                            iconColor: { "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        icon: { "id": 16778002, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                        iconSize: 22,
                        iconColor: { "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                    });
                }
            }, { name: "UiaIcon" });
        }
        Column.pop();
        // 原版 ToolbarsViewDelegate.d()：FAB 演示悬浮球（mark.via.settings.helper.a），
        // 铺在预览工具栏下方 FrameLayout 右下角（x=80|RIGHT|BOTTOM，margin 12dp）；
        // 图标 fab ic（L1/Bf tint 强调色），padding 10dp，背景椭圆 shadow。
        // 点击 K(FAB) → toast it 提示；拖出四向（30dp 阈值，0.75 增益、40% 距离提交）
        // → Snackbar 显示当前动作 + 「修改」→ 选择器。
        Stack.pop();
        Column.pop();
    }
    // 原版 helper/a.onTouchEvent：方向位 f9782l = 位移超 touchSlop 的主轴方向
    //（1=左 2=右 4=上 8=下，helper/a.f()）；预览里简化为四向索引，未超阈值返回 -1（视为点击）
    private fabDragDir(offsetX: number, offsetY: number): number {
        if (Math.abs(offsetX) > 30) {
            return offsetX <= 0 ? 0 : 1;
        }
        if (Math.abs(offsetY) > 30) {
            return offsetY <= 0 ? 2 : 3;
        }
        return -1;
    }
    // 原版 g6/n.t()：Snackbar（消息 + 动作按钮，2750ms 自动消失）。
    // 本页无 Index 级 Snackbar 容器，用 showToast 承载消息，动作「修改」改为
    // 直接由拖拽事件触发选择器打开（Snackbar 只展示信息）。
    // 原版 K() 分派：BACK/FORWARD/HOME/TABS/MENU → zq「%1$s按钮 · 长按：%2$s」；
    // SWIPE_BACK/FORWARD、FAB_* → zr「%1$s：%2$s」。
    private showActionSnackbar(label: string, action: number, target: string): void {
        const actionName = this.resourceText(ACTION_NAME_KEYS[action], ACTION_NAME_KEYS[action]);
        const message = `${label}：${actionName}`;
        this.getUIContext().getPromptAction().showToast({ message: message, duration: 2000 });
        this.openActionPicker(target);
    }
    // 原版 g0.g()：图标 22dp（48 - 13*2 内容区），accent 着色；点击/长按设置该按钮长按动作
    PreviewSlot(target: string, icon: Resource, rotate: number, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.layoutWeight(1);
            Column.height('100%');
            Column.justifyContent(FlexAlign.Center);
            Column.alignItems(HorizontalAlign.Center);
            Column.onClick(() => {
                this.openActionPicker(target);
            });
            globalThis.Gesture.create(GesturePriority.Low);
            LongPressGesture.create({ repeat: false, duration: 500 });
            LongPressGesture.onAction(() => {
                this.openActionPicker(target);
            });
            LongPressGesture.pop();
            globalThis.Gesture.pop();
        }, Column);
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new UiaIcon(this, {
                        icon: icon,
                        iconSize: 22,
                        iconColor: { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                        rotateDeg: rotate
                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsToolbarPage.ets", line: 437, col: 7 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            icon: icon,
                            iconSize: 22,
                            iconColor: { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            rotateDeg: rotate
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        icon: icon,
                        iconSize: 22,
                        iconColor: { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                        rotateDeg: rotate
                    });
                }
            }, { name: "UiaIcon" });
        }
        Column.pop();
    }
    // 原版 g0.h()：标签槽 = 方框图标 + 居中加粗数字
    PreviewTabsSlot(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Stack.create();
            Stack.layoutWeight(1);
            Stack.height('100%');
            Stack.alignContent(Alignment.Center);
            Stack.onClick(() => {
                this.openActionPicker('tab');
            });
            globalThis.Gesture.create(GesturePriority.Low);
            LongPressGesture.create({ repeat: false, duration: 500 });
            LongPressGesture.onAction(() => {
                this.openActionPicker('tab');
            });
            LongPressGesture.pop();
            globalThis.Gesture.pop();
        }, Stack);
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new UiaIcon(this, { icon: { "id": 16778014, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 22, iconColor: { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsToolbarPage.ets", line: 460, col: 7 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            icon: { "id": 16778014, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            iconSize: 22,
                            iconColor: { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        icon: { "id": 16778014, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 22, iconColor: { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                    });
                }
            }, { name: "UiaIcon" });
        }
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create('1');
            Text.fontSize(11);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
        }, Text);
        Text.pop();
        Stack.pop();
    }
    // 原版 hb/l6.i3()：动作选择列表（无操作 + 四分组，顺序与分组归属逐项照搬）。
    // 原版结构 = 全屏子页 hb/l6（o8.g），非弹窗：标题「选择行为」，右侧动作「保存」(u.ap)；
    // 点击行仅切换选中（l6.m3），「保存」写入并返回（l3→k3）；disposable=true 时无「保存」，
    // 点击行立即写入返回（u4.h3 / n7 通过 f6647t0 区分）。
    // 本页沿用原版的数据结构，但落地为原版 w5.k 中心弹窗样式（与 OptionDialog 同壳），
    // 避免为一个选择器新开 NavDestination 页面栈。
    private openActionPicker(target: string): void {
        this.pickerTarget = target;
        this.pickerValue = this.actionValueOf(target);
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.ActionPicker();
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: true,
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.pickerDialogId = dialogId;
        }).catch(() => {
            console.error('open action picker failed');
        });
    }
    private actionValueOf(target: string): number {
        if (target === 'back') {
            return this.settings.keyback;
        }
        if (target === 'forward') {
            return this.settings.keyforward;
        }
        if (target === 'home') {
            return this.settings.keyhome;
        }
        if (target === 'tab') {
            return this.settings.keytab;
        }
        if (target === 'menu') {
            return this.settings.keymenu;
        }
        if (target === 'swipe0') {
            return this.settings.gesturetoolbarleft;
        }
        if (target === 'swipe1') {
            return this.settings.gesturetoolbarright;
        }
        // 原版 n7.s3()：悬浮球四向动作键（fableft/right/up/downaction）
        if (target === 'fab0') {
            return this.settings.fableftaction;
        }
        if (target === 'fab1') {
            return this.settings.fabrightaction;
        }
        if (target === 'fab2') {
            return this.settings.fabupaction;
        }
        return this.settings.fabdownaction;
    }
    // 原版 l6.l3()：点「保存」才写入
    private saveActionPicker(): void {
        if (this.pickerTarget === 'swipe0' || this.pickerTarget === 'swipe1') {
            this.settings.setGestureToolbar(this.pickerTarget === 'swipe0' ? 0 : 1, this.pickerValue);
        }
        else if (this.pickerTarget === 'fab0' || this.pickerTarget === 'fab1' ||
            this.pickerTarget === 'fab2' || this.pickerTarget === 'fab3') {
            // 原版 n7.w3() case6-9：s0/v1/d2/t2 写入悬浮球四向动作键
            this.settings.setFabAction(Number(this.pickerTarget.substring(3)), this.pickerValue);
        }
        else {
            this.settings.setToolbarKey(this.pickerTarget, this.pickerValue);
        }
        this.closeActionPicker();
    }
    private closeActionPicker(): void {
        if (this.pickerDialogId < 0) {
            return;
        }
        try {
            this.getUIContext().getPromptAction().closeCustomDialog(this.pickerDialogId);
        }
        catch (error) {
            console.error('close action picker failed');
        }
        this.pickerDialogId = -1;
    }
    ActionPicker(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 原版 w5.k 弹窗卡（layout u + drawable t/u）：18dp 圆角 + 1dp 描边 + dialog_bg，
            // 标题 16sp 粗体（u.f13983fc 选择行为），分组标题 a6/m（14sp bold，attr a7 强调色），
            // 选项行 a6/i（14sp，attr ac，上下 20dp/左右 16dp padding，按压底 drawable p #30808080）
            Column.create();
            // 原版 w5.k 弹窗卡（layout u + drawable t/u）：18dp 圆角 + 1dp 描边 + dialog_bg，
            // 标题 16sp 粗体（u.f13983fc 选择行为），分组标题 a6/m（14sp bold，attr a7 强调色），
            // 选项行 a6/i（14sp，attr ac，上下 20dp/左右 16dp padding，按压底 drawable p #30808080）
            Column.width('100%');
            // 原版 w5.k 弹窗卡（layout u + drawable t/u）：18dp 圆角 + 1dp 描边 + dialog_bg，
            // 标题 16sp 粗体（u.f13983fc 选择行为），分组标题 a6/m（14sp bold，attr a7 强调色），
            // 选项行 a6/i（14sp，attr ac，上下 20dp/左右 16dp padding，按压底 drawable p #30808080）
            Column.padding({ top: 12, bottom: 12 });
            // 原版 w5.k 弹窗卡（layout u + drawable t/u）：18dp 圆角 + 1dp 描边 + dialog_bg，
            // 标题 16sp 粗体（u.f13983fc 选择行为），分组标题 a6/m（14sp bold，attr a7 强调色），
            // 选项行 a6/i（14sp，attr ac，上下 20dp/左右 16dp padding，按压底 drawable p #30808080）
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            // 原版 w5.k 弹窗卡（layout u + drawable t/u）：18dp 圆角 + 1dp 描边 + dialog_bg，
            // 标题 16sp 粗体（u.f13983fc 选择行为），分组标题 a6/m（14sp bold，attr a7 强调色），
            // 选项行 a6/i（14sp，attr ac，上下 20dp/左右 16dp padding，按压底 drawable p #30808080）
            Column.borderRadius(18);
            // 原版 w5.k 弹窗卡（layout u + drawable t/u）：18dp 圆角 + 1dp 描边 + dialog_bg，
            // 标题 16sp 粗体（u.f13983fc 选择行为），分组标题 a6/m（14sp bold，attr a7 强调色），
            // 选项行 a6/i（14sp，attr ac，上下 20dp/左右 16dp padding，按压底 drawable p #30808080）
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            // 原版 w5.k 弹窗卡（layout u + drawable t/u）：18dp 圆角 + 1dp 描边 + dialog_bg，
            // 标题 16sp 粗体（u.f13983fc 选择行为），分组标题 a6/m（14sp bold，attr a7 强调色），
            // 选项行 a6/i（14sp，attr ac，上下 20dp/左右 16dp padding，按压底 drawable p #30808080）
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777834, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777891, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.width('100%');
            Text.padding({ top: 8, bottom: 8 });
            Text.margin({ left: 16, right: 16, bottom: 6 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Scroll.create(this.scroller);
            Scroll.width('100%');
            Scroll.constraintSize({ maxHeight: 400 });
            Scroll.scrollBar(BarState.Auto);
        }, Scroll);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
        }, Column);
        this.ActionRow.bind(this)(0);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            ForEach.create();
            const forEachItemGenFunction = _item => {
                const group = _item;
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    // a6/m 分组标题：14sp bold attr a7，margin 左16 右16 上12 下4
                    Text.create(this.resourceText(group.titleKey, group.titleKey));
                    // a6/m 分组标题：14sp bold attr a7，margin 左16 右16 上12 下4
                    Text.fontSize(14);
                    // a6/m 分组标题：14sp bold attr a7，margin 左16 右16 上12 下4
                    Text.fontWeight(FontWeight.Bold);
                    // a6/m 分组标题：14sp bold attr a7，margin 左16 右16 上12 下4
                    Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    // a6/m 分组标题：14sp bold attr a7，margin 左16 右16 上12 下4
                    Text.width('100%');
                    // a6/m 分组标题：14sp bold attr a7，margin 左16 右16 上12 下4
                    Text.padding({ left: 16, right: 16, top: 12, bottom: 4 });
                }, Text);
                // a6/m 分组标题：14sp bold attr a7，margin 左16 右16 上12 下4
                Text.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    ForEach.create();
                    const forEachItemGenFunction = _item => {
                        const action = _item;
                        this.ActionRow.bind(this)(action);
                    };
                    this.forEachUpdateFunction(elmtId, group.items, forEachItemGenFunction, (action: number) => `act-${action}`, false, false);
                }, ForEach);
                ForEach.pop();
            };
            this.forEachUpdateFunction(elmtId, ACTION_GROUPS, forEachItemGenFunction, (group: ActionGroup) => `grp-${group.titleKey}`, false, false);
        }, ForEach);
        ForEach.pop();
        Column.pop();
        Scroll.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 底部按钮行：确认写入 + 取消。
            // 原版 hb/l6.java:83-88 的动作选择器只有一个确认按钮（点它才 l3()→k3() 写入并返回），
            // 文案即「保存」，绝不是「重置」——重置语义会把用户已选动作直接丢弃。
            Row.create();
            // 底部按钮行：确认写入 + 取消。
            // 原版 hb/l6.java:83-88 的动作选择器只有一个确认按钮（点它才 l3()→k3() 写入并返回），
            // 文案即「保存」，绝不是「重置」——重置语义会把用户已选动作直接丢弃。
            Row.width('100%');
            // 底部按钮行：确认写入 + 取消。
            // 原版 hb/l6.java:83-88 的动作选择器只有一个确认按钮（点它才 l3()→k3() 写入并返回），
            // 文案即「保存」，绝不是「重置」——重置语义会把用户已选动作直接丢弃。
            Row.justifyContent(FlexAlign.End);
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                this.closeActionPicker();
            });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777793, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                this.saveActionPicker();
            });
        }, Text);
        Text.pop();
        // 底部按钮行：确认写入 + 取消。
        // 原版 hb/l6.java:83-88 的动作选择器只有一个确认按钮（点它才 l3()→k3() 写入并返回），
        // 文案即「保存」，绝不是「重置」——重置语义会把用户已选动作直接丢弃。
        Row.pop();
        // 原版 w5.k 弹窗卡（layout u + drawable t/u）：18dp 圆角 + 1dp 描边 + dialog_bg，
        // 标题 16sp 粗体（u.f13983fc 选择行为），分组标题 a6/m（14sp bold，attr a7 强调色），
        // 选项行 a6/i（14sp，attr ac，上下 20dp/左右 16dp padding，按压底 drawable p #30808080）
        Column.pop();
    }
    ActionRow(action: number, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // a6/i 行：上下 20dp / 左右 16dp，14sp attr ac；选中 accent，未选中 fg；
            // 按压底 drawable p（#30808080），无圆角（原版全宽行）。
            // 选中态读 this.pickerValue：@Builder 按值传参不刷新，选中高亮必须经 this 取得
            Row.create();
            // a6/i 行：上下 20dp / 左右 16dp，14sp attr ac；选中 accent，未选中 fg；
            // 按压底 drawable p（#30808080），无圆角（原版全宽行）。
            // 选中态读 this.pickerValue：@Builder 按值传参不刷新，选中高亮必须经 this 取得
            Row.width('100%');
            // a6/i 行：上下 20dp / 左右 16dp，14sp attr ac；选中 accent，未选中 fg；
            // 按压底 drawable p（#30808080），无圆角（原版全宽行）。
            // 选中态读 this.pickerValue：@Builder 按值传参不刷新，选中高亮必须经 this 取得
            Row.padding({ left: 16, right: 16, top: 13, bottom: 13 });
            ViewStackProcessor.visualState("pressed");
            // a6/i 行：上下 20dp / 左右 16dp，14sp attr ac；选中 accent，未选中 fg；
            // 按压底 drawable p（#30808080），无圆角（原版全宽行）。
            // 选中态读 this.pickerValue：@Builder 按值传参不刷新，选中高亮必须经 this 取得
            Row.backgroundColor('rgba(128,128,128,0.19)');
            ViewStackProcessor.visualState("normal");
            // a6/i 行：上下 20dp / 左右 16dp，14sp attr ac；选中 accent，未选中 fg；
            // 按压底 drawable p（#30808080），无圆角（原版全宽行）。
            // 选中态读 this.pickerValue：@Builder 按值传参不刷新，选中高亮必须经 this 取得
            Row.backgroundColor(Color.Transparent);
            ViewStackProcessor.visualState();
            // a6/i 行：上下 20dp / 左右 16dp，14sp attr ac；选中 accent，未选中 fg；
            // 按压底 drawable p（#30808080），无圆角（原版全宽行）。
            // 选中态读 this.pickerValue：@Builder 按值传参不刷新，选中高亮必须经 this 取得
            Row.onClick(() => {
                this.pickerValue = action;
            });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(this.resourceText(ACTION_NAME_KEYS[action], ACTION_NAME_KEYS[action]));
            Text.fontSize(14);
            Text.fontColor(this.pickerValue === action ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777891, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
            Text.layoutWeight(1);
        }, Text);
        Text.pop();
        // a6/i 行：上下 20dp / 左右 16dp，14sp attr ac；选中 accent，未选中 fg；
        // 按压底 drawable p（#30808080），无圆角（原版全宽行）。
        // 选中态读 this.pickerValue：@Builder 按值传参不刷新，选中高亮必须经 this 取得
        Row.pop();
    }
    // 资源键统一走 string.json（en_US 已同步），禁止硬编码中文，否则英文环境失效。
    private resourceText(name: string, fallback: string): string {
        const context = this.getUIContext().getHostContext();
        if (context === undefined) {
            return fallback;
        }
        try {
            return context.resourceManager.getStringByNameSync(name);
        }
        catch (error) {
            return fallback;
        }
    }
    private layoutLabel(): string {
        const keys: string[] = ['layout_traditional', 'layout_toolbar_top', 'layout_toolbar_bottom',
            'layout_double_toolbar'];
        const index = Math.max(0, Math.min(keys.length - 1, this.settings.appLayout));
        return this.resourceText(keys[index], keys[index]);
    }
    private autoHideLabel(): string {
        const keys: string[] = ['auto_hide_always', 'auto_hide_swipe', 'auto_hide_tap'];
        const index = Math.max(0, Math.min(keys.length - 1, this.settings.toolbarAutoHide));
        return this.resourceText(keys[index], keys[index]);
    }
    private addressContentLabel(): string {
        const keys: string[] = ['content_title', 'content_address', 'content_domain'];
        const index = Math.max(0, Math.min(keys.length - 1, this.settings.addressBarContent));
        return this.resourceText(keys[index], keys[index]);
    }
    private toggleTabBar(isOn: boolean): void {
        if (!isOn) {
            this.settings.setTabBarEnabled(false);
            return;
        }
        if (this.settings.appLayout === LAYOUT_TRADITIONAL || this.settings.appLayout === LAYOUT_DOUBLE) {
            this.openTabBarPickDialog();
            return;
        }
        this.settings.setTabBarEnabled(true);
    }
    private openDialog(dialogKind: number): void {
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.OptionDialog(dialogKind);
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: true,
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.assignDialogId(dialogKind, dialogId);
        }).catch(() => {
            console.error('open toolbar dialog failed');
        });
    }
    private assignDialogId(dialogKind: number, dialogId: number): void {
        if (dialogKind === 0) {
            this.layoutDialogId = dialogId;
        }
        else if (dialogKind === 1) {
            this.autoHideDialogId = dialogId;
        }
        else if (dialogKind === 2) {
            this.addressContentDialogId = dialogId;
        }
        else {
            this.tabBarPickDialogId = dialogId;
        }
    }
    private openLayoutDialog(): void {
        this.openDialog(0);
    }
    private openAutoHideDialog(): void {
        this.openDialog(1);
    }
    private openAddressContentDialog(): void {
        this.openDialog(2);
    }
    private openTabBarPickDialog(): void {
        this.openDialog(3);
    }
    private closeDialog(dialogKind: number): void {
        let id = -1;
        if (dialogKind === 0) {
            id = this.layoutDialogId;
        }
        else if (dialogKind === 1) {
            id = this.autoHideDialogId;
        }
        else if (dialogKind === 2) {
            id = this.addressContentDialogId;
        }
        else {
            id = this.tabBarPickDialogId;
        }
        if (id < 0) {
            return;
        }
        try {
            this.getUIContext().getPromptAction().closeCustomDialog(id);
        }
        catch (error) {
            console.error('close toolbar dialog failed');
        }
        this.assignDialogId(dialogKind, -1);
    }
    private dialogTitle(kind: number): ResourceStr {
        if (kind === 1) {
            return { "id": 16777297, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        }
        return { "id": 16777292, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
    }
    private dialogOptions(kind: number): OptionItem[] {
        if (kind === 1) {
            return AUTO_HIDE_OPTIONS;
        }
        if (kind === 2) {
            return ADDRESS_CONTENT_OPTIONS;
        }
        if (kind === 3) {
            return [
                new OptionItem('layout_toolbar_top', LAYOUT_TOOLBAR_TOP),
                new OptionItem('layout_toolbar_bottom', LAYOUT_TOOLBAR_BOTTOM)
            ];
        }
        return LAYOUT_OPTIONS;
    }
    private dialogCurrentValue(kind: number): number {
        if (kind === 1) {
            return this.settings.toolbarAutoHide;
        }
        if (kind === 2) {
            return this.settings.addressBarContent;
        }
        return this.settings.appLayout;
    }
    private applyOption(kind: number, value: number): void {
        if (kind === 1) {
            this.settings.setToolbarAutoHide(value);
            this.closeDialog(1);
        }
        else if (kind === 2) {
            this.settings.setAddressBarContent(value);
        }
        else if (kind === 3) {
            this.settings.setAppLayout(value);
            this.settings.setTabBarEnabled(true);
            this.closeDialog(3);
        }
        else {
            this.settings.setAppLayout(value);
        }
    }
    // 原版 r3()：图形选择器对话框（com.tuyafeng.support.widget.c）
    // 标题 P5=自动隐藏操作栏；三个手机示意图 a8/a9/a_（50×90dp，圆角 6dp，1dp 描边）
    // 文案 jt/ju/jv；选中高亮 accent，未选中 icon 色；点击保存并关闭（m3）
    AutoHidePicker(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 原版 hb/n7.r3：图形选择器弹窗 = w5.k 中心弹窗卡（drawable t/u 壳）+
            // com.tuyafeng.support.widget.c：三个手机示意图 a8/a9/a_（50×90dp 圆角6dp 1dp描边），
            // 选中 accent、未选中 icon 色；点击立即保存关闭（n7.m3）
            Column.create();
            // 原版 hb/n7.r3：图形选择器弹窗 = w5.k 中心弹窗卡（drawable t/u 壳）+
            // com.tuyafeng.support.widget.c：三个手机示意图 a8/a9/a_（50×90dp 圆角6dp 1dp描边），
            // 选中 accent、未选中 icon 色；点击立即保存关闭（n7.m3）
            Column.width('100%');
            // 原版 hb/n7.r3：图形选择器弹窗 = w5.k 中心弹窗卡（drawable t/u 壳）+
            // com.tuyafeng.support.widget.c：三个手机示意图 a8/a9/a_（50×90dp 圆角6dp 1dp描边），
            // 选中 accent、未选中 icon 色；点击立即保存关闭（n7.m3）
            Column.padding({ top: 12, bottom: 16 });
            // 原版 hb/n7.r3：图形选择器弹窗 = w5.k 中心弹窗卡（drawable t/u 壳）+
            // com.tuyafeng.support.widget.c：三个手机示意图 a8/a9/a_（50×90dp 圆角6dp 1dp描边），
            // 选中 accent、未选中 icon 色；点击立即保存关闭（n7.m3）
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            // 原版 hb/n7.r3：图形选择器弹窗 = w5.k 中心弹窗卡（drawable t/u 壳）+
            // com.tuyafeng.support.widget.c：三个手机示意图 a8/a9/a_（50×90dp 圆角6dp 1dp描边），
            // 选中 accent、未选中 icon 色；点击立即保存关闭（n7.m3）
            Column.borderRadius(18);
            // 原版 hb/n7.r3：图形选择器弹窗 = w5.k 中心弹窗卡（drawable t/u 壳）+
            // com.tuyafeng.support.widget.c：三个手机示意图 a8/a9/a_（50×90dp 圆角6dp 1dp描边），
            // 选中 accent、未选中 icon 色；点击立即保存关闭（n7.m3）
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            // 原版 hb/n7.r3：图形选择器弹窗 = w5.k 中心弹窗卡（drawable t/u 壳）+
            // com.tuyafeng.support.widget.c：三个手机示意图 a8/a9/a_（50×90dp 圆角6dp 1dp描边），
            // 选中 accent、未选中 icon 色；点击立即保存关闭（n7.m3）
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777297, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777891, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.width('100%');
            Text.padding({ top: 8, bottom: 8 });
            Text.margin({ left: 16, right: 16, bottom: 6 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            ForEach.create();
            const forEachItemGenFunction = _item => {
                const option = _item;
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Column.create();
                    Column.layoutWeight(1);
                    Column.margin(4);
                    Column.onClick(() => {
                        this.applyOption(1, option.value);
                    });
                }, Column);
                this.PhoneSchematic.bind(this)(option.value);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Text.create(this.autoHideOptionText(option.value));
                    Text.fontSize(14);
                    Text.fontColor(this.settings.toolbarAutoHide === option.value ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777891, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.maxLines(1);
                    Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                    Text.margin({ top: 8 });
                }, Text);
                Text.pop();
                Column.pop();
            };
            this.forEachUpdateFunction(elmtId, AUTO_HIDE_OPTIONS, forEachItemGenFunction, (option: OptionItem) => `picker-${option.value}`, false, false);
        }, ForEach);
        ForEach.pop();
        Row.pop();
        // 原版 hb/n7.r3：图形选择器弹窗 = w5.k 中心弹窗卡（drawable t/u 壳）+
        // com.tuyafeng.support.widget.c：三个手机示意图 a8/a9/a_（50×90dp 圆角6dp 1dp描边），
        // 选中 accent、未选中 icon 色；点击立即保存关闭（n7.m3）
        Column.pop();
    }
    // 原版 drawable a8/a9/a_：layer-list 手机轮廓（50×90，圆角 6，1dp 描边）
    // 0=a8 内嵌全高操作条（上下 inset 10）；1=a9 中段操作条（上下 inset 6）；2=a_ 底部圆点（10dp，距底 10）
    PhoneSchematic(mode: number, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Stack.create();
            Stack.width(50);
            Stack.height(90);
        }, Stack);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width(50);
            Column.height(90);
            Column.borderRadius(6);
            Column.border({
                width: 1,
                color: this.schematicStroke(mode)
            });
        }, Column);
        Column.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (mode === 0 || mode === 1) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Column.create();
                        Column.width(50);
                        Column.height(mode === 0 ? 70 : 78);
                        Column.border({
                            width: 1,
                            color: this.schematicStroke(mode)
                        });
                    }, Column);
                    Column.pop();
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
            if (mode === 2) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Column.create();
                        Column.width(10);
                        Column.height(10);
                        Column.borderRadius(5);
                        Column.border({
                            width: 1,
                            color: this.schematicStroke(mode)
                        });
                        Column.position({ x: 20, y: 70 });
                    }, Column);
                    Column.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        Stack.pop();
    }
    // 原版 f()：选中 = accent（SRC_ATOP 着色），未选中 = itemDrawableTint（icon 色）
    private schematicStroke(mode: number): ResourceColor {
        return this.settings.toolbarAutoHide === mode ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777903, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
    }
    private autoHideOptionText(value: number): string {
        const keys: string[] = ['auto_hide_always', 'auto_hide_swipe', 'auto_hide_tap'];
        const index = Math.max(0, Math.min(keys.length - 1, value));
        return this.resourceText(keys[index], keys[index]);
    }
    // 原版 w5.k 单选对话框（layout u + w5.d 列表）：标题 16sp 粗体 + 选项行 14sp，
    // 16dp 圆形单选钮（drawable p checked=q #6f8de1 / unchecked=2dp 描边 #30808080）、
    // 行 padV 12 padH 16、图标-文字间距 24dp（dimen a4），点击选中关闭
    OptionDialog(kind: number, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (kind === 1) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.AutoHidePicker.bind(this)();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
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
                        Text.create(this.dialogTitle(kind));
                        Text.fontSize(16);
                        Text.fontWeight(FontWeight.Bold);
                        Text.fontColor({ "id": 16777891, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.maxLines(1);
                        Text.width('100%');
                        Text.padding({ top: 8, bottom: 8 });
                        Text.margin({ left: 16, right: 16, bottom: 6 });
                    }, Text);
                    Text.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        If.create();
                        if (kind === 3) {
                            this.ifElseBranchUpdateFunction(0, () => {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    Text.create({ "id": 16777830, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                    Text.fontSize(14);
                                    Text.fontColor({ "id": 16777891, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                    Text.width('100%');
                                    Text.padding({ left: 16, right: 16, top: 4, bottom: 4 });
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
                        ForEach.create();
                        const forEachItemGenFunction = _item => {
                            const option = _item;
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Row.create({ space: 24 });
                                Row.width('100%');
                                Row.padding({ left: 16, right: 16, top: 12, bottom: 12 });
                                ViewStackProcessor.visualState("pressed");
                                Row.backgroundColor('rgba(128,128,128,0.19)');
                                ViewStackProcessor.visualState("normal");
                                Row.backgroundColor(Color.Transparent);
                                ViewStackProcessor.visualState();
                                Row.onClick(() => {
                                    this.applyOption(kind, option.value);
                                });
                            }, Row);
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Circle.create({ width: 16, height: 16 });
                                Circle.fill(this.dialogCurrentValue(kind) === option.value ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : Color.Transparent);
                                Circle.stroke(this.dialogCurrentValue(kind) === option.value ? Color.Transparent : { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                Circle.strokeWidth(2);
                            }, Circle);
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Text.create(this.optionText(option));
                                Text.fontSize(14);
                                Text.fontColor({ "id": 16777891, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                Text.maxLines(1);
                                Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                                Text.layoutWeight(1);
                            }, Text);
                            Text.pop();
                            Row.pop();
                        };
                        this.forEachUpdateFunction(elmtId, this.dialogOptions(kind), forEachItemGenFunction, (option: OptionItem) => `${kind}-${option.value}`, false, false);
                    }, ForEach);
                    ForEach.pop();
                    Column.pop();
                });
            }
        }, If);
        If.pop();
    }
    private optionText(option: OptionItem): string {
        // option.label 本身即 string.json 的资源名（layout_* / content_*），直接按名取。
        return this.resourceText(option.label, option.label);
    }
    rerender() {
        this.updateDirtyElements();
    }
}
export function SettingsToolbarPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new SettingsToolbarPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsToolbarPage.ets", line: 993, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "SettingsToolbarPage" });
    }
}
(function () {
    if (typeof NavigationBuilderRegister === "function") {
        NavigationBuilderRegister("toolbarCustom", wrapBuilder(SettingsToolbarPageBuilder));
    }
})();
