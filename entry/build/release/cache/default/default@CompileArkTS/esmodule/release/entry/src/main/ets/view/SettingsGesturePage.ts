if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { consumeSearchTarget, SearchTargetHost } from "@normalized:N&&&entry/src/main/ets/common/SettingsSearchLocator&";
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { SettingCheckRow, SettingNavRow } from "@normalized:N&&&entry/src/main/ets/components/SettingRows&";
import { AppBar, AppBarSpacer } from "@normalized:N&&&entry/src/main/ets/components/AppBar&";
import { UiaIcon } from "@normalized:N&&&entry/src/main/ets/components/UiaIcon&";
import { computeDialogWidthVp } from "@normalized:N&&&entry/src/main/ets/components/UiaDialogCard&";
import { dialogTransition } from "@normalized:N&&&entry/src/main/ets/common/Transitions&";
import { buildNavSlide } from "@normalized:N&&&entry/src/main/ets/view/PageTransitions&";
import { SettingsEdgeBackTracker } from "@normalized:N&&&entry/src/main/ets/common/SettingsEdgeBack&";
import { VIEW_DRAG_CURVE } from "@normalized:N&&&entry/src/main/ets/common/SwipeBackGesture&";
import { TOOLBAR_ACTION_NAMES } from "@normalized:N&&&entry/src/main/ets/view/SettingsToolbarPage&";
const ROW_H: number = 48;
// 原版 ib/m 的 5 个按钮槽 → 动作存储键 target（同 SettingsToolbarPage 语义）
type SlotTarget = 'back' | 'forward' | 'home' | 'tab' | 'menu';
export class SettingsGesturePage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.settings = AppSettings.getInstance();
        this.navPathStack = new NavPathStack();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.slideOffset = '0';
        this.pickerDialogId = -1;
        this.pickerTarget = '';
        this.pickerValue = 0;
        this.snackbarText = '';
        this.snackbarActionText = '';
        this.snackbarCallback = null;
        this.snackbarTimer = -1;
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
        this.pickerDialogId = -1;
        this.pickerTarget = '';
        this.pickerValue = 0;
        this.snackbarText = '';
        this.snackbarActionText = '';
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
    // 动作选择弹窗状态（原版 hb/l6 disposable 模式：点行立即写入返回）
    @Local
    pickerDialogId: number;
    @Local
    pickerTarget: string;
    @Local
    pickerValue: number;
    // Snackbar 状态（原版 g6/n.t：底部深色条 + 「修改」动作按钮，2750ms 自动消失）
    @Local
    snackbarText: string;
    @Local
    snackbarActionText: string;
    private snackbarCallback: (() => void) | null;
    private snackbarTimer: number;
    private bindAppBar(): void {
        AppBar.show({
            title: { "id": 16777683, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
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
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsGesturePage.ets", line: 102, col: 9 });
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
                            let componentCall = new SettingCheckRow(this, {
                                rowLabel: { "id": 16777536, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_v4_1',
                                isChecked: this.settings.swipeSwitchTab,
                                onCheckRow: (isOn: boolean) => {
                                    this.settings.setSwipeSwitchTab(isOn);
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsGesturePage.ets", line: 105, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777536, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'ssi_v4_1',
                                    isChecked: this.settings.swipeSwitchTab,
                                    onCheckRow: (isOn: boolean) => {
                                        this.settings.setSwipeSwitchTab(isOn);
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777536, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_v4_1',
                                isChecked: this.settings.swipeSwitchTab
                            });
                        }
                    }, { name: "SettingCheckRow" });
                }
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new SettingCheckRow(this, {
                                rowLabel: { "id": 16777514, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_v4_2',
                                isChecked: this.settings.volumePageFlip,
                                onCheckRow: (isOn: boolean) => {
                                    this.settings.setVolumePageFlip(isOn);
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsGesturePage.ets", line: 112, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777514, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'ssi_v4_2',
                                    isChecked: this.settings.volumePageFlip,
                                    onCheckRow: (isOn: boolean) => {
                                        this.settings.setVolumePageFlip(isOn);
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777514, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_v4_2',
                                isChecked: this.settings.volumePageFlip
                            });
                        }
                    }, { name: "SettingCheckRow" });
                }
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new SettingCheckRow(this, {
                                rowLabel: { "id": 16777573, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_v4_4',
                                rowDesc: { "id": 16777574, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                isChecked: this.settings.videoGesture,
                                onCheckRow: (isOn: boolean) => {
                                    this.settings.setVideoGesture(isOn);
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsGesturePage.ets", line: 119, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777573, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'ssi_v4_4',
                                    rowDesc: { "id": 16777574, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    isChecked: this.settings.videoGesture,
                                    onCheckRow: (isOn: boolean) => {
                                        this.settings.setVideoGesture(isOn);
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777573, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_v4_4',
                                rowDesc: { "id": 16777574, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                isChecked: this.settings.videoGesture
                            });
                        }
                    }, { name: "SettingCheckRow" });
                }
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new 
                            // v7.5.0 对齐（原版 mark/via/data/preference/VideoGesture 位掩码）：
                            // 滑动快进快退/长按倍速/音量调节/亮度调节 四项细分开关（总开关关闭时禁用）
                            SettingCheckRow(this, {
                                rowLabel: { "id": 16777860, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_c8_1',
                                isChecked: (this.settings.videoGestureFlags & 1) !== 0,
                                disabled: !this.settings.videoGesture,
                                onCheckRow: (isOn: boolean) => {
                                    this.settings.setVideoGestureFlags(isOn
                                        ? this.settings.videoGestureFlags | 1
                                        : this.settings.videoGestureFlags & ~1);
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsGesturePage.ets", line: 129, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777860, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'ssi_c8_1',
                                    isChecked: (this.settings.videoGestureFlags & 1) !== 0,
                                    disabled: !this.settings.videoGesture,
                                    onCheckRow: (isOn: boolean) => {
                                        this.settings.setVideoGestureFlags(isOn
                                            ? this.settings.videoGestureFlags | 1
                                            : this.settings.videoGestureFlags & ~1);
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777860, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_c8_1',
                                isChecked: (this.settings.videoGestureFlags & 1) !== 0,
                                disabled: !this.settings.videoGesture
                            });
                        }
                    }, { name: "SettingCheckRow" });
                }
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new SettingCheckRow(this, {
                                rowLabel: { "id": 16777859, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_c8_2',
                                isChecked: (this.settings.videoGestureFlags & 2) !== 0,
                                disabled: !this.settings.videoGesture,
                                onCheckRow: (isOn: boolean) => {
                                    this.settings.setVideoGestureFlags(isOn
                                        ? this.settings.videoGestureFlags | 2
                                        : this.settings.videoGestureFlags & ~2);
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsGesturePage.ets", line: 139, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777859, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'ssi_c8_2',
                                    isChecked: (this.settings.videoGestureFlags & 2) !== 0,
                                    disabled: !this.settings.videoGesture,
                                    onCheckRow: (isOn: boolean) => {
                                        this.settings.setVideoGestureFlags(isOn
                                            ? this.settings.videoGestureFlags | 2
                                            : this.settings.videoGestureFlags & ~2);
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777859, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_c8_2',
                                isChecked: (this.settings.videoGestureFlags & 2) !== 0,
                                disabled: !this.settings.videoGesture
                            });
                        }
                    }, { name: "SettingCheckRow" });
                }
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new SettingCheckRow(this, {
                                rowLabel: { "id": 16777861, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_c8_4',
                                isChecked: (this.settings.videoGestureFlags & 4) !== 0,
                                disabled: !this.settings.videoGesture,
                                onCheckRow: (isOn: boolean) => {
                                    this.settings.setVideoGestureFlags(isOn
                                        ? this.settings.videoGestureFlags | 4
                                        : this.settings.videoGestureFlags & ~4);
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsGesturePage.ets", line: 149, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777861, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'ssi_c8_4',
                                    isChecked: (this.settings.videoGestureFlags & 4) !== 0,
                                    disabled: !this.settings.videoGesture,
                                    onCheckRow: (isOn: boolean) => {
                                        this.settings.setVideoGestureFlags(isOn
                                            ? this.settings.videoGestureFlags | 4
                                            : this.settings.videoGestureFlags & ~4);
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777861, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_c8_4',
                                isChecked: (this.settings.videoGestureFlags & 4) !== 0,
                                disabled: !this.settings.videoGesture
                            });
                        }
                    }, { name: "SettingCheckRow" });
                }
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new SettingCheckRow(this, {
                                rowLabel: { "id": 16777858, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_c8_8',
                                isChecked: (this.settings.videoGestureFlags & 8) !== 0,
                                disabled: !this.settings.videoGesture,
                                onCheckRow: (isOn: boolean) => {
                                    this.settings.setVideoGestureFlags(isOn
                                        ? this.settings.videoGestureFlags | 8
                                        : this.settings.videoGestureFlags & ~8);
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsGesturePage.ets", line: 159, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777858, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'ssi_c8_8',
                                    isChecked: (this.settings.videoGestureFlags & 8) !== 0,
                                    disabled: !this.settings.videoGesture,
                                    onCheckRow: (isOn: boolean) => {
                                        this.settings.setVideoGestureFlags(isOn
                                            ? this.settings.videoGestureFlags | 8
                                            : this.settings.videoGestureFlags & ~8);
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777858, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_c8_8',
                                isChecked: (this.settings.videoGestureFlags & 8) !== 0,
                                disabled: !this.settings.videoGesture
                            });
                        }
                    }, { name: "SettingCheckRow" });
                }
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new SettingNavRow(this, { rowLabel: { "id": 16777618, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_v4_3', onTapRow: () => {
                                    this.navPathStack.pushPathByName('keyboardShortcuts', '', true);
                                } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsGesturePage.ets", line: 169, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777618, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'ssi_v4_3',
                                    onTapRow: () => {
                                        this.navPathStack.pushPathByName('keyboardShortcuts', '', true);
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777618, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_v4_3'
                            });
                        }
                    }, { name: "SettingNavRow" });
                }
                // 原版 u4.X1 尾部 add("")：String 行由 ib.m 渲染 = 工具栏动作分配预览
                this.ToolbarActionPreview.bind(this)();
                Column.pop();
                Scroll.pop();
                this.SnackbarHost.bind(this)();
                Column.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/SettingsGesturePage" });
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
    // ============ 原版 ib/m：工具栏动作分配预览 ============
    // 说明文字（x7.u.Gg→zu）+ 一条 5 槽工具栏（g0.i：back/forward/home/tabs/menu）。
    // 点击槽位 → n3 → 直接开 hb/l6 动作选择器（disposable）；
    // 长按槽位 → m3 → Snackbar 显示当前动作 + 「修改」按钮 → 选择器；
    // 横滑整条（|比例| >= 0.8，拖距 84dp）→ n3(5/6) → 左/右滑动动作选择器。
    ToolbarActionPreview(parent = null) {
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
            // 原版 g0.i()：五个图标槽各 weight 1（预览无地址槽）
            Row.create();
            // 原版 g0.i()：五个图标槽各 weight 1（预览无地址槽）
            Row.width('100%');
            // 原版 g0.i()：五个图标槽各 weight 1（预览无地址槽）
            Row.height(ROW_H);
            globalThis.Gesture.create(GesturePriority.Low);
            PanGesture.create({ fingers: 1, direction: PanDirection.Horizontal, distance: 1 });
            PanGesture.onActionEnd((event: GestureEvent) => {
                const fraction = px2vp(event.offsetX) / 84;
                if (Math.abs(fraction) < 0.8) {
                    return;
                }
                // 原版 ib/m.m：f10>0 → b(5) 左滑动作；否则 b(6) 右滑动作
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
        // 原版 g0.i()：五个图标槽各 weight 1（预览无地址槽）
        Row.pop();
        Column.pop();
    }
    // 原版 g0.g()：图标 22dp accent 着色；点击 = b(i) 选择器，长按 = a(i) Snackbar
    PreviewSlot(target: SlotTarget, icon: Resource, rotate: number, parent = null) {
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
                this.showActionSnackbar(this.actionValueOf(target), target);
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
                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsGesturePage.ets", line: 286, col: 7 });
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
                this.showActionSnackbar(this.actionValueOf('tab'), 'tab');
            });
            LongPressGesture.pop();
            globalThis.Gesture.pop();
        }, Stack);
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new UiaIcon(this, { icon: { "id": 16778014, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 22, iconColor: { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsGesturePage.ets", line: 309, col: 7 });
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
        return this.settings.gesturetoolbarright;
    }
    private actionNameOf(action: number): string {
        return this.actionText(action);
    }
    // 资源名 → 当前语言文案（表内是资源键，绝非中文）
    private actionText(action: number): string {
        const key = TOOLBAR_ACTION_NAMES[action];
        if (key === undefined) {
            return '';
        }
        const context = this.getUIContext().getHostContext();
        if (context === undefined) {
            return key;
        }
        try {
            return context.resourceManager.getStringByNameSync(key);
        }
        catch (error) {
            return key;
        }
    }
    private groupTitleText(key: string): string {
        const context = this.getUIContext().getHostContext();
        if (context === undefined) {
            return key;
        }
        try {
            return context.resourceManager.getStringByNameSync(key);
        }
        catch (error) {
            return key;
        }
    }
    // 原版 u4.m3(i10)：g6.n.t(当前动作名, Z0(u.M=ab 修改), click→n3)
    // Snackbar 文案 = v4.b(当前动作)（不带槽位前缀，与工具栏设置页 zq/zr 格式不同）
    private showActionSnackbar(action: number, target: string): void {
        this.showSnackbar(this.actionNameOf(action), this.modifyLabel(), (): void => {
            this.openActionPicker(target);
        });
    }
    // x7.u.M → ab「修改」（Snackbar 动作按钮文案；跟随系统语言取资源）
    private modifyLabel(): string {
        const context = this.getUIContext().getHostContext();
        if (context === undefined) {
            return '修改';
        }
        try {
            return context.resourceManager.getStringByNameSync('orig_ab');
        }
        catch (error) {
            return '修改';
        }
    }
    // 原版 g6/n.t → u()：Snackbar（消息 + 动作按钮，2750ms 自动消失）
    private showSnackbar(text: string, actionText: string, onAction: () => void): void {
        this.snackbarText = text;
        this.snackbarActionText = actionText;
        this.snackbarCallback = onAction;
        if (this.snackbarTimer >= 0) {
            clearTimeout(this.snackbarTimer);
        }
        this.snackbarTimer = setTimeout(() => {
            this.snackbarText = '';
            this.snackbarActionText = '';
            this.snackbarCallback = null;
            this.snackbarTimer = -1;
        }, 2750);
    }
    private dismissSnackbar(): void {
        if (this.snackbarTimer >= 0) {
            clearTimeout(this.snackbarTimer);
            this.snackbarTimer = -1;
        }
        const cb = this.snackbarCallback;
        this.snackbarText = '';
        this.snackbarActionText = '';
        this.snackbarCallback = null;
        if (cb !== null) {
            cb();
        }
    }
    // 原版 Snackbar 视图（f6.i.c 进场：alpha 0→1 + translationY 20→0；y/f6.i 布局）：
    // 底部深色圆角条，消息白 14sp 左侧，动作按钮强调色加粗右侧，2750ms 自动消失
    SnackbarHost(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.snackbarText !== '') {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Row.create();
                        Row.width('100%');
                        Row.padding({ left: 16, right: 16, top: 12, bottom: 12 });
                        Row.backgroundColor('#323232');
                        Row.borderRadius(8);
                        Row.margin({ left: 16, right: 16, bottom: 16 });
                        Row.transition(dialogTransition());
                    }, Row);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create(this.snackbarText);
                        Text.fontSize(14);
                        Text.fontColor(Color.White);
                        Text.maxLines(2);
                        Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                        Text.layoutWeight(1);
                    }, Text);
                    Text.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        If.create();
                        if (this.snackbarActionText !== '') {
                            this.ifElseBranchUpdateFunction(0, () => {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    Text.create(this.snackbarActionText);
                                    Text.fontSize(14);
                                    Text.fontWeight(FontWeight.Bold);
                                    Text.fontColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                    Text.maxLines(1);
                                    Text.margin({ left: 16 });
                                    Text.onClick(() => {
                                        this.dismissSnackbar();
                                    });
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
                    Row.pop();
                });
            }
            else // ============ 原版 hb/l6：动作选择器（disposable 模式） ============
             {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
    }
    // ============ 原版 hb/l6：动作选择器（disposable 模式） ============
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
    // 原版 u4.h3：disposable 选择器点击行立即写入（Q1/t/l2/G0/B0/f0/J0 按槽分派）
    private saveActionPicker(): void {
        if (this.pickerTarget === 'swipe0' || this.pickerTarget === 'swipe1') {
            this.settings.setGestureToolbar(this.pickerTarget === 'swipe0' ? 0 : 1, this.pickerValue);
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
    // 原版 hb/l6.i3() 列表结构 = 无操作 + 四分组（与 SettingsToolbarPage 共用数据），
    // 此处仅弹窗壳（w5.k 卡片），不重复分组数据定义
    ActionPicker(parent = null) {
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
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            ForEach.create();
            const forEachItemGenFunction = _item => {
                const group = _item;
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Text.create(this.groupTitleText(group.titleKey));
                    Text.fontSize(14);
                    Text.fontWeight(FontWeight.Bold);
                    Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.width('100%');
                    Text.padding({ left: 16, right: 16, top: 12, bottom: 4 });
                }, Text);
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
            this.forEachUpdateFunction(elmtId, ACTION_PICKER_GROUPS, forEachItemGenFunction, (group: ActionPickerGroup) => `grp-${group.titleKey}`, false, false);
        }, ForEach);
        ForEach.pop();
        Column.pop();
        Scroll.pop();
        Column.pop();
    }
    // a6/i 行：14sp，选中 accent；点击立即写入返回（l6 disposable）
    ActionRow(action: number, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.padding({ left: 16, right: 16, top: 13, bottom: 13 });
            ViewStackProcessor.visualState("pressed");
            Row.backgroundColor('rgba(128,128,128,0.19)');
            ViewStackProcessor.visualState("normal");
            Row.backgroundColor(Color.Transparent);
            ViewStackProcessor.visualState();
            Row.onClick(() => {
                this.pickerValue = action;
                this.saveActionPicker();
            });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(this.actionPickerLabel(action));
            Text.fontSize(14);
            Text.fontColor(this.pickerValue === action ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777891, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
            Text.layoutWeight(1);
        }, Text);
        Text.pop();
        Row.pop();
    }
    // 原版 hb/v4.b()：动作编号 → 文案（复用 SettingsToolbarPage 的名称表，表内是资源键）
    private actionPickerLabel(action: number): string {
        return this.actionText(action);
    }
    rerender() {
        this.updateDirtyElements();
    }
}
// 原版 hb/l6.i3()：无操作 + 四分组（顺序与归属逐项照搬）。
// 「操作设定」页与「工具栏设置」页共用同一份分组数据（l6 被两处调用）。
class ActionPickerGroup {
    titleKey: string;
    items: number[];
    constructor(titleKey: string, items: number[]) {
        this.titleKey = titleKey;
        this.items = items;
    }
}
const ACTION_PICKER_GROUPS: ActionPickerGroup[] = [
    new ActionPickerGroup('orig_vp', [5, 10, 11, 12, 13, 9, 16, 27]),
    new ActionPickerGroup('orig_j7', [7, 30, 8, 23, 28, 26, 14, 15, 24, 25, 29]),
    new ActionPickerGroup('orig_bg', [4]),
    new ActionPickerGroup('orig_a1r', [19, 1, 20, 6, 18, 17, 2, 3])
];
export function SettingsGesturePageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new SettingsGesturePage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsGesturePage.ets", line: 605, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "SettingsGesturePage" });
    }
}
(function () {
    if (typeof NavigationBuilderRegister === "function") {
        NavigationBuilderRegister("settingsGesture", wrapBuilder(SettingsGesturePageBuilder));
    }
})();
