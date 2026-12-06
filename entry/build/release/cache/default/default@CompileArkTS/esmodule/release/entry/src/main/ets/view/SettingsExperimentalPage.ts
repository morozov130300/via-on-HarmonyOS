if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { consumeSearchTarget, SearchTargetHost } from "@normalized:N&&&entry/src/main/ets/common/SettingsSearchLocator&";
import { TOAST_SHORT } from "@normalized:N&&&entry/src/main/ets/common/ToastDuration&";
import type common from "@ohos:app.ability.common";
import display from "@ohos:display";
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { LogFileService } from "@normalized:N&&&entry/src/main/ets/common/LogFileService&";
import { AppBar, AppBarSpacer } from "@normalized:N&&&entry/src/main/ets/components/AppBar&";
import { SettingCheckRow, SettingNavRow } from "@normalized:N&&&entry/src/main/ets/components/SettingRows&";
import { buildNavSlide } from "@normalized:N&&&entry/src/main/ets/view/PageTransitions&";
import { SettingsEdgeBackTracker } from "@normalized:N&&&entry/src/main/ets/common/SettingsEdgeBack&";
import { VIEW_DRAG_CURVE } from "@normalized:N&&&entry/src/main/ets/common/SwipeBackGesture&";
export class SettingsExperimentalPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.settings = AppSettings.getInstance();
        this.navPathStack = new NavPathStack();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.exportingLog = false;
        this.isFoldableDevice = false;
        this.slideOffset = '0';
        this.scroller = new Scroller();
        this.hlX = 0;
        this.hlY = 0;
        this.hlW = 0;
        this.hlH = 0;
        this.hlAlpha = 0;
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.exportingLog = false;
        this.isFoldableDevice = false;
        this.slideOffset = '0';
        this.hlX = 0;
        this.hlY = 0;
        this.hlW = 0;
        this.hlH = 0;
        this.hlAlpha = 0;
    }
    private settings: AppSettings;
    private navPathStack: NavPathStack;
    private settingsEdgeBackTracker: SettingsEdgeBackTracker;
    // 导出中状态：防止重复触发导出
    @Local
    exportingLog: boolean;
    // 仅可折叠设备（display.isFoldable()）显示折叠屏电脑模式相关开关
    @Local
    isFoldableDevice: boolean;
    aboutToAppear(): void {
        try {
            this.isFoldableDevice = display.isFoldable();
        }
        catch (error) {
            console.error('display.isFoldable failed');
        }
    }
    // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
    @Local
    slideOffset: string;
    private toast(message: ResourceStr): void {
        this.getUIContext().getPromptAction().showToast({ message: message, duration: TOAST_SHORT });
    }
    // 导出日志：系统文件管理器选位置 → 复制沙箱日志到用户 URI；成功后删除本地文件，
    // 后续日志由 append 重建（取消/失败原文件不动）
    private exportLog(): void {
        if (this.exportingLog) {
            return;
        }
        const service: LogFileService = LogFileService.getInstance();
        if (service.readAll() === '') {
            this.toast({ "id": 16777457, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            return;
        }
        const context = this.getUIContext().getHostContext();
        if (context === undefined) {
            this.toast({ "id": 16777456, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            return;
        }
        this.exportingLog = true;
        service.exportToUser(context as common.UIAbilityContext, service.defaultExportFileName())
            .then((result: string): void => {
            this.exportingLog = false;
            if (result === 'ok') {
                this.toast({ "id": 16777455, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            }
            else if (result === 'error') {
                this.toast({ "id": 16777456, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            }
        });
    }
    private bindAppBar(): void {
        AppBar.show({
            title: { "id": 16777581, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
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
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsExperimentalPage.ets", line: 137, col: 9 });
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
                            // 原版 y1.k3：皮肤行 → lb.k 皮肤页
                            SettingNavRow(this, {
                                rowLabel: { "id": 16777695, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_b2_2',
                                onTapRow: () => {
                                    this.navPathStack.pushPathByName('skinPage', '', true);
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsExperimentalPage.ets", line: 141, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777695, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'ssi_b2_2',
                                    onTapRow: () => {
                                        this.navPathStack.pushPathByName('skinPage', '', true);
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777695, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_b2_2'
                            });
                        }
                    }, { name: "SettingNavRow" });
                }
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new SettingCheckRow(this, {
                                rowLabel: { "id": 16777541, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_b2_1',
                                rowDesc: { "id": 16777542, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                isChecked: this.settings.isBlurEffect(),
                                onCheckRow: (isOn: boolean): void => {
                                    this.settings.setBlurEffect(isOn);
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsExperimentalPage.ets", line: 147, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777541, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'ssi_b2_1',
                                    rowDesc: { "id": 16777542, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    isChecked: this.settings.isBlurEffect(),
                                    onCheckRow: (isOn: boolean): void => {
                                        this.settings.setBlurEffect(isOn);
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777541, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_b2_1',
                                rowDesc: { "id": 16777542, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                isChecked: this.settings.isBlurEffect()
                            });
                        }
                    }, { name: "SettingCheckRow" });
                }
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new SettingCheckRow(this, {
                                rowLabel: { "id": 16777685, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_b2_3',
                                isChecked: this.settings.isShowSettingsBackground(),
                                onCheckRow: (isOn: boolean): void => {
                                    this.settings.setShowSettingsBackground(isOn);
                                    this.getUIContext().getPromptAction()
                                        .showToast({ message: { "id": 16777686, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: TOAST_SHORT });
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsExperimentalPage.ets", line: 155, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777685, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'ssi_b2_3',
                                    isChecked: this.settings.isShowSettingsBackground(),
                                    onCheckRow: (isOn: boolean): void => {
                                        this.settings.setShowSettingsBackground(isOn);
                                        this.getUIContext().getPromptAction()
                                            .showToast({ message: { "id": 16777686, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: TOAST_SHORT });
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777685, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_b2_3',
                                isChecked: this.settings.isShowSettingsBackground()
                            });
                        }
                    }, { name: "SettingCheckRow" });
                }
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    If.create();
                    // 折叠屏电脑模式：仅可折叠设备显示（display.isFoldable()），三开关：
                    // 展开后打开 / 合上后关闭 / 立即应用
                    if (this.isFoldableDevice) {
                        this.ifElseBranchUpdateFunction(0, () => {
                            {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    if (isInitialRender) {
                                        let componentCall = new SettingCheckRow(this, {
                                            rowLabel: { "id": 16778136, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                            rowDesc: { "id": 16778137, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                            isChecked: this.settings.foldAutoPcMode,
                                            onCheckRow: (isOn: boolean): void => {
                                                this.settings.setFoldAutoPcMode(isOn);
                                            }
                                        }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsExperimentalPage.ets", line: 167, col: 15 });
                                        ViewV2.create(componentCall);
                                        let paramsLambda = () => {
                                            return {
                                                rowLabel: { "id": 16778136, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                                rowDesc: { "id": 16778137, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                                isChecked: this.settings.foldAutoPcMode,
                                                onCheckRow: (isOn: boolean): void => {
                                                    this.settings.setFoldAutoPcMode(isOn);
                                                }
                                            };
                                        };
                                        componentCall.paramsGenerator_ = paramsLambda;
                                    }
                                    else {
                                        this.updateStateVarsOfChildByElmtId(elmtId, {
                                            rowLabel: { "id": 16778136, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                            rowDesc: { "id": 16778137, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                            isChecked: this.settings.foldAutoPcMode
                                        });
                                    }
                                }, { name: "SettingCheckRow" });
                            }
                            {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    if (isInitialRender) {
                                        let componentCall = new SettingCheckRow(this, {
                                            rowLabel: { "id": 16778134, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                            rowDesc: { "id": 16778135, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                            isChecked: this.settings.foldAutoClosePcMode,
                                            onCheckRow: (isOn: boolean): void => {
                                                this.settings.setFoldAutoClosePcMode(isOn);
                                            }
                                        }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsExperimentalPage.ets", line: 175, col: 15 });
                                        ViewV2.create(componentCall);
                                        let paramsLambda = () => {
                                            return {
                                                rowLabel: { "id": 16778134, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                                rowDesc: { "id": 16778135, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                                isChecked: this.settings.foldAutoClosePcMode,
                                                onCheckRow: (isOn: boolean): void => {
                                                    this.settings.setFoldAutoClosePcMode(isOn);
                                                }
                                            };
                                        };
                                        componentCall.paramsGenerator_ = paramsLambda;
                                    }
                                    else {
                                        this.updateStateVarsOfChildByElmtId(elmtId, {
                                            rowLabel: { "id": 16778134, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                            rowDesc: { "id": 16778135, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                            isChecked: this.settings.foldAutoClosePcMode
                                        });
                                    }
                                }, { name: "SettingCheckRow" });
                            }
                            {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    if (isInitialRender) {
                                        let componentCall = new SettingCheckRow(this, {
                                            rowLabel: { "id": 16778138, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                            rowDesc: { "id": 16778139, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                            isChecked: this.settings.foldPcModeCurrentPage
                                                && (this.settings.foldAutoPcMode || this.settings.foldAutoClosePcMode),
                                            disabled: !this.settings.foldAutoPcMode && !this.settings.foldAutoClosePcMode,
                                            onCheckRow: (isOn: boolean): void => {
                                                this.settings.setFoldPcModeCurrentPage(isOn);
                                            }
                                        }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsExperimentalPage.ets", line: 183, col: 15 });
                                        ViewV2.create(componentCall);
                                        let paramsLambda = () => {
                                            return {
                                                rowLabel: { "id": 16778138, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                                rowDesc: { "id": 16778139, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                                isChecked: this.settings.foldPcModeCurrentPage
                                                    && (this.settings.foldAutoPcMode || this.settings.foldAutoClosePcMode),
                                                disabled: !this.settings.foldAutoPcMode && !this.settings.foldAutoClosePcMode,
                                                onCheckRow: (isOn: boolean): void => {
                                                    this.settings.setFoldPcModeCurrentPage(isOn);
                                                }
                                            };
                                        };
                                        componentCall.paramsGenerator_ = paramsLambda;
                                    }
                                    else {
                                        this.updateStateVarsOfChildByElmtId(elmtId, {
                                            rowLabel: { "id": 16778138, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                            rowDesc: { "id": 16778139, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                            isChecked: this.settings.foldPcModeCurrentPage
                                                && (this.settings.foldAutoPcMode || this.settings.foldAutoClosePcMode),
                                            disabled: !this.settings.foldAutoPcMode && !this.settings.foldAutoClosePcMode
                                        });
                                    }
                                }, { name: "SettingCheckRow" });
                            }
                        });
                    }
                    // 日志开关：WARN/ERROR 级写盘；详细开关开启后 DEBUG/INFO 也写
                    else {
                        this.ifElseBranchUpdateFunction(1, () => {
                        });
                    }
                }, If);
                If.pop();
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new 
                            // 日志开关：WARN/ERROR 级写盘；详细开关开启后 DEBUG/INFO 也写
                            SettingCheckRow(this, {
                                rowLabel: { "id": 16777460, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'about_debugging_log',
                                rowDesc: { "id": 16777459, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                isChecked: this.settings.logFileEnabled,
                                onCheckRow: (isOn: boolean): void => {
                                    LogFileService.getInstance().setEnabled(isOn);
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsExperimentalPage.ets", line: 195, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777460, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'about_debugging_log',
                                    rowDesc: { "id": 16777459, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    isChecked: this.settings.logFileEnabled,
                                    onCheckRow: (isOn: boolean): void => {
                                        LogFileService.getInstance().setEnabled(isOn);
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777460, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'about_debugging_log',
                                rowDesc: { "id": 16777459, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                isChecked: this.settings.logFileEnabled
                            });
                        }
                    }, { name: "SettingCheckRow" });
                }
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new SettingCheckRow(this, {
                                rowLabel: { "id": 16777462, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                rowDesc: { "id": 16777461, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                isChecked: this.settings.logFileEnabled && this.settings.logFileVerbose,
                                disabled: !this.settings.logFileEnabled,
                                onCheckRow: (isOn: boolean): void => {
                                    LogFileService.getInstance().setVerbose(isOn);
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsExperimentalPage.ets", line: 203, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777462, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    rowDesc: { "id": 16777461, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    isChecked: this.settings.logFileEnabled && this.settings.logFileVerbose,
                                    disabled: !this.settings.logFileEnabled,
                                    onCheckRow: (isOn: boolean): void => {
                                        LogFileService.getInstance().setVerbose(isOn);
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777462, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                rowDesc: { "id": 16777461, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                isChecked: this.settings.logFileEnabled && this.settings.logFileVerbose,
                                disabled: !this.settings.logFileEnabled
                            });
                        }
                    }, { name: "SettingCheckRow" });
                }
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new 
                            // 导出日志行：与导航行同款卡片
                            SettingNavRow(this, {
                                rowLabel: { "id": 16777458, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                rowDesc: { "id": 16777454, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                onTapRow: (): void => {
                                    this.exportLog();
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsExperimentalPage.ets", line: 213, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777458, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    rowDesc: { "id": 16777454, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    onTapRow: (): void => {
                                        this.exportLog();
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777458, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                rowDesc: { "id": 16777454, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                            });
                        }
                    }, { name: "SettingNavRow" });
                }
                Column.pop();
                Scroll.pop();
                Column.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/SettingsExperimentalPage" });
            NavDestination.backgroundColor(this.settings.isShowSettingsBackground()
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
    rerender() {
        this.updateDirtyElements();
    }
}
export function SettingsExperimentalPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new SettingsExperimentalPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsExperimentalPage.ets", line: 292, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "SettingsExperimentalPage" });
    }
}
(function () {
    if (typeof NavigationBuilderRegister === "function") {
        NavigationBuilderRegister("settingsExperimental", wrapBuilder(SettingsExperimentalPageBuilder));
    }
})();
