if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { consumeSearchTarget, SearchTargetHost } from "@normalized:N&&&entry/src/main/ets/common/SettingsSearchLocator&";
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { showViaConfirm } from "@normalized:N&&&entry/src/main/ets/components/ViaConfirmDialog&";
import { SslWhitelistStore } from "@normalized:N&&&entry/src/main/ets/common/SslWhitelist&";
import type common from "@ohos:app.ability.common";
import type { BusinessError } from "@ohos:base";
import { computeDialogWidthVp } from "@normalized:N&&&entry/src/main/ets/components/UiaDialogCard&";
import { dialogTransition } from "@normalized:N&&&entry/src/main/ets/common/Transitions&";
import { SettingNavRow, SettingCheckRow } from "@normalized:N&&&entry/src/main/ets/components/SettingRows&";
import { AppBar, AppBarSpacer } from "@normalized:N&&&entry/src/main/ets/components/AppBar&";
import { buildNavSlide } from "@normalized:N&&&entry/src/main/ets/view/PageTransitions&";
import { SettingsEdgeBackTracker } from "@normalized:N&&&entry/src/main/ets/common/SettingsEdgeBack&";
import { VIEW_DRAG_CURVE } from "@normalized:N&&&entry/src/main/ets/common/SwipeBackGesture&";
export class SettingsAdvancedPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.settings = AppSettings.getInstance();
        this.sslStore = SslWhitelistStore.getInstance();
        this.navPathStack = new NavPathStack();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.slideOffset = '0';
        this.sslAck = false;
        this.sslConfirmShake = 0;
        this.sslDialogId = -1;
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
        this.sslAck = false;
        this.sslConfirmShake = 0;
        this.hlX = 0;
        this.hlY = 0;
        this.hlW = 0;
        this.hlH = 0;
        this.hlAlpha = 0;
    }
    private settings: AppSettings;
    private sslStore: SslWhitelistStore;
    private navPathStack: NavPathStack;
    private settingsEdgeBackTracker: SettingsEdgeBackTracker;
    // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
    @Local
    slideOffset: string;
    @Local
    sslAck: boolean;
    // 确认钮未勾选时的水平抖动位移（原版 w5/k y.X：±24dp/280ms ×2 反转）
    @Local
    sslConfirmShake: number;
    private sslDialogId: number;
    aboutToAppear(): void {
        const context = getContext(this) as common.Context;
        this.sslStore.init(context);
    }
    private bindAppBar(): void {
        AppBar.show({
            title: { "id": 16777230, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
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
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsAdvancedPage.ets", line: 100, col: 9 });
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
                                rowLabel: { "id": 16777353, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_z_4',
                                rowDesc: { "id": 16777354, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                isChecked: this.settings.dataSaver,
                                onCheckRow: (isOn: boolean) => {
                                    this.settings.setDataSaver(isOn);
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsAdvancedPage.ets", line: 103, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777353, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'ssi_z_4',
                                    rowDesc: { "id": 16777354, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    isChecked: this.settings.dataSaver,
                                    onCheckRow: (isOn: boolean) => {
                                        this.settings.setDataSaver(isOn);
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777353, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_z_4',
                                rowDesc: { "id": 16777354, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                isChecked: this.settings.dataSaver
                            });
                        }
                    }, { name: "SettingCheckRow" });
                }
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new SettingCheckRow(this, {
                                rowLabel: { "id": 16777298, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_z_1',
                                isChecked: this.settings.autoSniffButton,
                                onCheckRow: (isOn: boolean) => {
                                    this.settings.setAutoSniffButton(isOn);
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsAdvancedPage.ets", line: 111, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777298, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'ssi_z_1',
                                    isChecked: this.settings.autoSniffButton,
                                    onCheckRow: (isOn: boolean) => {
                                        this.settings.setAutoSniffButton(isOn);
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777298, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_z_1',
                                isChecked: this.settings.autoSniffButton
                            });
                        }
                    }, { name: "SettingCheckRow" });
                }
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new SettingCheckRow(this, {
                                rowLabel: { "id": 16777291, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_z_3',
                                isChecked: this.settings.allowDebugWeb,
                                onCheckRow: (isOn: boolean) => {
                                    this.toggleDebugWeb(isOn);
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsAdvancedPage.ets", line: 118, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777291, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'ssi_z_3',
                                    isChecked: this.settings.allowDebugWeb,
                                    onCheckRow: (isOn: boolean) => {
                                        this.toggleDebugWeb(isOn);
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777291, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_z_3',
                                isChecked: this.settings.allowDebugWeb
                            });
                        }
                    }, { name: "SettingCheckRow" });
                }
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new SettingCheckRow(this, {
                                rowLabel: { "id": 16777364, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_z_5',
                                rowDesc: { "id": 16777709, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                isChecked: this.settings.disableSafeBrowsing,
                                onCheckRow: (isOn: boolean) => {
                                    this.settings.setDisableSafeBrowsing(isOn);
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsAdvancedPage.ets", line: 125, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777364, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'ssi_z_5',
                                    rowDesc: { "id": 16777709, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    isChecked: this.settings.disableSafeBrowsing,
                                    onCheckRow: (isOn: boolean) => {
                                        this.settings.setDisableSafeBrowsing(isOn);
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777364, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_z_5',
                                rowDesc: { "id": 16777709, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                isChecked: this.settings.disableSafeBrowsing
                            });
                        }
                    }, { name: "SettingCheckRow" });
                }
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new 
                            // 原版 hb/z.k3：行摘要固定 yx「请小心，忽略 SSL 证书警告可能会使网站的连接不安全」；
                            // 点击 → 白名单空时弹窗（yv 标题 + n_ 正文 + yw 复选框默认不勾 + ok/cancel），
                            // 确定后进入 SSL 白名单页；本端白名单机制以全局开关落地（TabWeb 消费）
                            SettingNavRow(this, {
                                rowLabel: { "id": 16777433, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_z_6',
                                rowValue: { "id": 16777711, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                onTapRow: () => {
                                    this.onSslRowTap();
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsAdvancedPage.ets", line: 136, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777433, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'ssi_z_6',
                                    rowValue: { "id": 16777711, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    onTapRow: () => {
                                        this.onSslRowTap();
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777433, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_z_6',
                                rowValue: { "id": 16777711, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                            });
                        }
                    }, { name: "SettingNavRow" });
                }
                Column.pop();
                Scroll.pop();
                Column.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/SettingsAdvancedPage" });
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
    // 原版 hb/z.java:107-114：开启「允许调试网页」后弹说明对话框（u.Oh + u.Ph）
    private toggleDebugWeb(isOn: boolean): void {
        this.settings.setAllowDebugWeb(isOn);
        if (isOn) {
            showViaConfirm(this.getUIContext(), {
                title: { "id": 16777291, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                message: { "id": 16777515, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                confirm: {
                    value: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                    action: () => {
                    }
                }
            });
        }
    }
    // 原版 hb/z.java k3()（:133-144）：
    //   if (w9.l.G2() != 0) { g6.i.g(this, g4.class); }   ← 掩码非 0 直接进白名单页 hb/g4
    //   else { w5.k.l(I()).d0(Yf 忽略 SSL 证书警告).I(n_ 正文).w(Zf, false).M(true)
    //          .V(ok, z.g3).N(cancel, null).f0(); }
    // 掩码读工程已持久化的 ignoredsslwarning（SslWhitelistStore.mask，与 Settings.ets 同库 uia_settings）
    private onSslRowTap(): void {
        const context = getContext(this) as common.Context;
        this.sslStore.init(context).then(() => {
            if (this.sslStore.mask !== 0) {
                this.openSslWhitelist();
            }
            else {
                this.showSslWarningDialog();
            }
        }).catch((error: BusinessError) => {
            console.error(`read ssl whitelist mask failed: ${error.message}`);
            this.showSslWarningDialog();
        });
    }
    private openSslWhitelist(): void {
        this.navPathStack.pushPathByName('sslWhitelist', '', true);
    }
    // 原版 hb/z.k3：w5.k.l(I()).d0(yv 忽略 SSL 证书警告).I(n_ 正文)
    // .w(yw 我了解这可能导致连接不安全, false).M(true).V(ok).N(cancel).f0()
    private showSslWarningDialog(): void {
        this.sslAck = false;
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.SslDialog();
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: true,
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.sslDialogId = dialogId;
        }).catch(() => {
            console.error('open ssl dialog failed');
        });
    }
    private closeSslDialog(): void {
        if (this.sslDialogId < 0) {
            return;
        }
        this.getUIContext().getPromptAction().closeCustomDialog(this.sslDialogId);
        this.sslDialogId = -1;
    }
    // 原版 w5/k y.X（g6.y.X 同款）：±24dp、280ms、×2 反转的水平抖动
    private shakeSslConfirm(): void {
        this.getUIContext().keyframeAnimateTo({ iterations: 2 }, [
            { duration: 70, curve: Curve.Linear, event: () => { this.sslConfirmShake = -24; } },
            { duration: 70, curve: Curve.Linear, event: () => { this.sslConfirmShake = 24; } },
            { duration: 70, curve: Curve.Linear, event: () => { this.sslConfirmShake = -12; } },
            { duration: 70, curve: Curve.Linear, event: () => { this.sslConfirmShake = 0; } }
        ]);
    }
    SslDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.constraintSize({ maxWidth: 300 });
            Column.padding({ top: 12, bottom: 12 });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777433, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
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
            Text.create({ "id": 16777623, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.lineHeight(21);
            Text.width('100%');
            Text.padding({ left: 16, right: 16, top: 8, bottom: 8 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 原版 w5.k.w(Zf, false)：复选框默认不勾，文字 yw
            Row.create({ space: 10 });
            // 原版 w5.k.w(Zf, false)：复选框默认不勾，文字 yw
            Row.width('100%');
            // 原版 w5.k.w(Zf, false)：复选框默认不勾，文字 yw
            Row.alignItems(VerticalAlign.Center);
            // 原版 w5.k.w(Zf, false)：复选框默认不勾，文字 yw
            Row.padding({ left: 16, right: 16, top: 8, bottom: 8 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Checkbox.create();
            Checkbox.select(this.sslAck);
            Checkbox.selectedColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Checkbox.onChange((value: boolean) => {
                this.sslAck = value;
            });
        }, Checkbox);
        Checkbox.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777710, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.layoutWeight(1);
            Text.onClick(() => {
                this.sslAck = !this.sslAck;
            });
        }, Text);
        Text.pop();
        // 原版 w5.k.w(Zf, false)：复选框默认不勾，文字 yw
        Row.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.margin({ left: 16, right: 16, top: 12 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Blank.create();
        }, Blank);
        Blank.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                this.closeSslDialog();
            });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.translate({ x: this.sslConfirmShake });
            Text.onClick(() => {
                // 原版 w5/k.java:239 'if (!f13319h || f13338b)'：未勾选复选框时确认钮
                // 只执行 y.X 抖动（24dp/280ms ×2 反转），不回调跳页。
                if (!this.sslAck) {
                    this.shakeSslConfirm();
                    return;
                }
                // 原版 z.g3（hb/z.java:34-37）→ g6.i.g(z, g4.class)：确认后跳 SSL 白名单页，
                // 不写任何设置值（掩码只由白名单页 g4.j3 → w9/k.a → ignoredsslwarning 写入）
                this.closeSslDialog();
                this.openSslWhitelist();
            });
        }, Text);
        Text.pop();
        Row.pop();
        Column.pop();
    }
    rerender() {
        this.updateDirtyElements();
    }
}
export function SettingsAdvancedPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new SettingsAdvancedPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsAdvancedPage.ets", line: 372, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "SettingsAdvancedPage" });
    }
}
(function () {
    if (typeof NavigationBuilderRegister === "function") {
        NavigationBuilderRegister("settingsAdvanced", wrapBuilder(SettingsAdvancedPageBuilder));
    }
})();
