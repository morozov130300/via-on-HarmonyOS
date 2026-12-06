if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { consumeSearchTarget, SearchTargetHost } from "@normalized:N&&&entry/src/main/ets/common/SettingsSearchLocator&";
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { RemoteConfig } from "@normalized:N&&&entry/src/main/ets/common/RemoteConfig&";
import { SettingNavRow, SettingCheckRow } from "@normalized:N&&&entry/src/main/ets/components/SettingRows&";
import { AppBar, AppBarSpacer } from "@normalized:N&&&entry/src/main/ets/components/AppBar&";
import { buildNavSlide } from "@normalized:N&&&entry/src/main/ets/view/PageTransitions&";
import { SettingsEdgeBackTracker } from "@normalized:N&&&entry/src/main/ets/common/SettingsEdgeBack&";
import { VIEW_DRAG_CURVE } from "@normalized:N&&&entry/src/main/ets/common/SwipeBackGesture&";
export class SettingsAdBlockPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.settings = AppSettings.getInstance();
        this.navPathStack = new NavPathStack();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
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
    // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
    @Local
    slideOffset: string;
    private bindAppBar(): void {
        AppBar.show({
            title: { "id": 16777223, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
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
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsAdBlockPage.ets", line: 85, col: 9 });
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
                                rowLabel: { "id": 16777223, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_d_1',
                                // 原版 z7/d.java:45：关→「未启用」(g_)；开→「已拦截 %1$d 个广告，共节省 %2$s」(b6)
                                rowDesc: this.settings.adBlockOn
                                    ? `已拦截 ${this.settings.adBlockTotal} 个广告，共节省 ${this.formatBytes(this.settings.adBlockSavedBytes)}`
                                    : { "id": 16777800, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                isChecked: this.settings.adBlockOn,
                                onCheckRow: (isOn: boolean) => {
                                    this.settings.setAdBlockOn(isOn);
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsAdBlockPage.ets", line: 88, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777223, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'ssi_d_1',
                                    // 原版 z7/d.java:45：关→「未启用」(g_)；开→「已拦截 %1$d 个广告，共节省 %2$s」(b6)
                                    rowDesc: this.settings.adBlockOn
                                        ? `已拦截 ${this.settings.adBlockTotal} 个广告，共节省 ${this.formatBytes(this.settings.adBlockSavedBytes)}`
                                        : { "id": 16777800, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    isChecked: this.settings.adBlockOn,
                                    onCheckRow: (isOn: boolean) => {
                                        this.settings.setAdBlockOn(isOn);
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777223, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_d_1',
                                // 原版 z7/d.java:45：关→「未启用」(g_)；开→「已拦截 %1$d 个广告，共节省 %2$s」(b6)
                                rowDesc: this.settings.adBlockOn
                                    ? `已拦截 ${this.settings.adBlockTotal} 个广告，共节省 ${this.formatBytes(this.settings.adBlockSavedBytes)}`
                                    : { "id": 16777800, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                isChecked: this.settings.adBlockOn
                            });
                        }
                    }, { name: "SettingCheckRow" });
                }
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new SettingCheckRow(this, {
                                rowLabel: { "id": 16777570, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_d_2',
                                rowDesc: { "id": 16777571, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                isChecked: this.settings.adBlockBuiltin,
                                onCheckRow: (isOn: boolean) => {
                                    this.settings.setAdBlockBuiltin(isOn);
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsAdBlockPage.ets", line: 99, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777570, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'ssi_d_2',
                                    rowDesc: { "id": 16777571, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    isChecked: this.settings.adBlockBuiltin,
                                    onCheckRow: (isOn: boolean) => {
                                        this.settings.setAdBlockBuiltin(isOn);
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777570, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_d_2',
                                rowDesc: { "id": 16777571, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                isChecked: this.settings.adBlockBuiltin
                            });
                        }
                    }, { name: "SettingCheckRow" });
                }
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new SettingNavRow(this, {
                                rowLabel: { "id": 16777349, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_d_3',
                                rowDesc: { "id": 16777555, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                onTapRow: () => {
                                    this.navPathStack.pushPathByName('rules', '', true);
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsAdBlockPage.ets", line: 107, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777349, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'ssi_d_3',
                                    rowDesc: { "id": 16777555, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    onTapRow: () => {
                                        this.navPathStack.pushPathByName('rules', '', true);
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777349, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_d_3',
                                rowDesc: { "id": 16777555, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                            });
                        }
                    }, { name: "SettingNavRow" });
                }
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new SettingNavRow(this, {
                                rowLabel: { "id": 16777595, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_d_4',
                                rowDesc: { "id": 16777596, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                onTapRow: () => {
                                    this.navPathStack.pushPathByName('ruleSub', '', true);
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsAdBlockPage.ets", line: 114, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777595, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'ssi_d_4',
                                    rowDesc: { "id": 16777596, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    onTapRow: () => {
                                        this.navPathStack.pushPathByName('ruleSub', '', true);
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777595, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_d_4',
                                rowDesc: { "id": 16777596, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                            });
                        }
                    }, { name: "SettingNavRow" });
                }
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    If.create();
                    // 原版 z7/d.java:49-55：r9 fl1 位开关（h.e() = !(第1位)，默认可见）控制第 5 项显隐
                    if (RemoteConfig.getInstance().autoExpandSwitchVisible) {
                        this.ifElseBranchUpdateFunction(0, () => {
                            {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    if (isInitialRender) {
                                        let componentCall = new SettingCheckRow(this, {
                                            rowLabel: { "id": 16777579, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_d_5',
                                            rowDesc: { "id": 16777580, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                            isChecked: this.settings.autoExpandFullText,
                                            onCheckRow: (isOn: boolean) => {
                                                this.settings.setAutoExpandFullText(isOn);
                                            }
                                        }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsAdBlockPage.ets", line: 123, col: 15 });
                                        ViewV2.create(componentCall);
                                        let paramsLambda = () => {
                                            return {
                                                rowLabel: { "id": 16777579, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                                searchId: 'ssi_d_5',
                                                rowDesc: { "id": 16777580, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                                isChecked: this.settings.autoExpandFullText,
                                                onCheckRow: (isOn: boolean) => {
                                                    this.settings.setAutoExpandFullText(isOn);
                                                }
                                            };
                                        };
                                        componentCall.paramsGenerator_ = paramsLambda;
                                    }
                                    else {
                                        this.updateStateVarsOfChildByElmtId(elmtId, {
                                            rowLabel: { "id": 16777579, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_d_5',
                                            rowDesc: { "id": 16777580, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                            isChecked: this.settings.autoExpandFullText
                                        });
                                    }
                                }, { name: "SettingCheckRow" });
                            }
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
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/SettingsAdBlockPage" });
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
    private formatBytes(bytes: number): string {
        if (bytes < 1024) {
            return `${bytes.toFixed(1)} B`;
        }
        if (bytes < 1024 * 1024) {
            return `${(bytes / 1024).toFixed(1)} KB`;
        }
        if (bytes < 1024 * 1024 * 1024) {
            return `${(bytes / 1024 / 1024).toFixed(1)} MB`;
        }
        return `${(bytes / 1024 / 1024 / 1024).toFixed(1)} GB`;
    }
    rerender() {
        this.updateDirtyElements();
    }
}
export function SettingsAdBlockPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new SettingsAdBlockPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsAdBlockPage.ets", line: 217, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "SettingsAdBlockPage" });
    }
}
(function () {
    if (typeof NavigationBuilderRegister === "function") {
        NavigationBuilderRegister("settingsAdBlock", wrapBuilder(SettingsAdBlockPageBuilder));
    }
})();
