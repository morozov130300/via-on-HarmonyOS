if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { TOAST_SHORT } from "@normalized:N&&&entry/src/main/ets/common/ToastDuration&";
import { showViaConfirm } from "@normalized:N&&&entry/src/main/ets/components/ViaConfirmDialog&";
import type common from "@ohos:app.ability.common";
import picker from "@ohos:file.picker";
import type { BusinessError } from "@ohos:base";
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { SkinEntry, SkinStore } from "@normalized:N&&&entry/src/main/ets/common/SkinStore&";
import { AppBar, AppBarSpacer } from "@normalized:N&&&entry/src/main/ets/components/AppBar&";
import { buildNavSlide } from "@normalized:N&&&entry/src/main/ets/view/PageTransitions&";
import { SettingsEdgeBackTracker } from "@normalized:N&&&entry/src/main/ets/common/SettingsEdgeBack&";
import { VIEW_DRAG_CURVE } from "@normalized:N&&&entry/src/main/ets/common/SwipeBackGesture&";
import { SettingRadioRow } from "@normalized:N&&&entry/src/main/ets/components/SettingRows&";
export class SkinPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.settings = AppSettings.getInstance();
        this.store = SkinStore.getInstance();
        this.navPathStack = new NavPathStack();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.slideOffset = '0';
        this.entries = [];
        this.current = '';
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.slideOffset = '0';
        this.entries = [];
        this.current = '';
    }
    private settings: AppSettings;
    private store: SkinStore;
    private navPathStack: NavPathStack;
    // 滑动返回（原版 x.a0(fragment, view, U2(), W2()) 给每个 Fragment 包的 d0 容器）
    private settingsEdgeBackTracker: SettingsEdgeBackTracker;
    // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
    @Local
    slideOffset: string;
    @Local
    entries: SkinEntry[];
    @Local
    current: string;
    private getContextCtx(): common.Context {
        return getContext(this) as common.Context;
    }
    private reload(): void {
        this.entries = this.store.list(this.getContextCtx());
        this.current = this.settings.skin;
    }
    private bindAppBar(): void {
        AppBar.show({
            title: { "id": 16777695, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            rightIcon: { "id": 16777972, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            onBack: () => {
                this.navPathStack.pop();
            },
            onRight: () => {
                this.pickSkin();
            }
        }, this);
    }
    // 原版 k.r3：文件选择器（application/zip）
    private pickSkin(): void {
        try {
            const docPicker = new picker.DocumentViewPicker(this.getContextCtx());
            const options = new picker.DocumentSelectOptions();
            options.maxSelectNumber = 1;
            options.fileSuffixFilters = ['.zip'];
            docPicker.select(options).then((uris: Array<string>) => {
                if (uris.length > 0) {
                    this.importSkin(uris[0]);
                }
            }).catch((error: BusinessError) => {
                console.error(`pick skin failed: ${error.message}`);
            });
        }
        catch (error) {
            console.error('pick skin failed');
        }
    }
    // 原版 k.p3 → h3 → n3：导入，失败 toast u.E7（g6.n.s）
    private importSkin(uri: string): void {
        this.store.importFromUri(this.getContextCtx(), uri).then((name: string | null) => {
            if (name === null) {
                this.toast('加载皮肤失败');
                return;
            }
            this.reload();
        });
    }
    // 原版 k.t3：选中皮肤（写 skin 键）+ 弹确认框，确认冷重启
    private selectSkin(entry: SkinEntry): void {
        if (entry.name === this.current) {
            return;
        }
        this.settings.setSkin(entry.name);
        this.current = entry.name;
        this.showApplyDialog();
    }
    private showApplyDialog(): void {
        showViaConfirm(this.getUIContext(), {
            title: { "id": 16777692, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            message: { "id": 16777665, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            primaryButton: {
                value: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: () => {
                }
            },
            secondaryButton: {
                value: { "id": 16777553, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: () => {
                    const context = this.getUIContext().getHostContext() as common.UIAbilityContext;
                    this.store.restartApp(context);
                }
            }
        });
    }
    // 原版 k.k3：长按删除确认（默认项不响应）
    private confirmDelete(entry: SkinEntry): void {
        if (entry.name === '') {
            return;
        }
        showViaConfirm(this.getUIContext(), {
            title: { "id": 16777355, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            message: `你确定删除 ${entry.name} 吗？`,
            primaryButton: {
                value: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: () => {
                }
            },
            secondaryButton: {
                value: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: () => {
                    this.deleteSkin(entry);
                }
            }
        });
    }
    // 原版 k.g3：删除目录；若删中当前皮肤则 t3("")（重置默认并再次弹「皮肤已变更」）
    private deleteSkin(entry: SkinEntry): void {
        if (!this.store.remove(this.getContextCtx(), entry.name)) {
            return;
        }
        if (this.current === entry.name) {
            this.settings.setSkin('');
            this.current = '';
            this.showApplyDialog();
        }
        this.reload();
    }
    aboutToAppear(): void {
        this.reload();
    }
    private toast(message: string): void {
        this.getUIContext().getPromptAction().showToast({ message: message, duration: TOAST_SHORT });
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
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SkinPage.ets", line: 159, col: 9 });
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
                    List.create();
                    List.width('100%');
                    List.layoutWeight(1);
                    List.divider({ strokeWidth: 0.5, color: { "id": 16777879, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, startMargin: 16, endMargin: 16 });
                }, List);
                {
                    const itemCreation = (elmtId, isInitialRender) => {
                        ViewStackProcessor.StartGetAccessRecordingFor(elmtId);
                        ListItem.create(deepRenderFunction, true);
                        if (!isInitialRender) {
                            // 原版 s3：首项固定默认（mb.c("", u.fd「默认」, 0)）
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
                                    let componentCall = new SettingRadioRow(this, {
                                        rowLabel: { "id": 16777824, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                        isSelected: this.current === '',
                                        onTapRow: () => {
                                            this.selectSkin(new SkinEntry('', 0));
                                        }
                                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SkinPage.ets", line: 163, col: 13 });
                                    ViewV2.create(componentCall);
                                    let paramsLambda = () => {
                                        return {
                                            rowLabel: { "id": 16777824, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                            isSelected: this.current === '',
                                            onTapRow: () => {
                                                this.selectSkin(new SkinEntry('', 0));
                                            }
                                        };
                                    };
                                    componentCall.paramsGenerator_ = paramsLambda;
                                }
                                else {
                                    this.updateStateVarsOfChildByElmtId(elmtId, {
                                        rowLabel: { "id": 16777824, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                        isSelected: this.current === ''
                                    });
                                }
                            }, { name: "SettingRadioRow" });
                        }
                        // 原版 s3：首项固定默认（mb.c("", u.fd「默认」, 0)）
                        ListItem.pop();
                    };
                    this.observeComponentCreation2(itemCreation2, ListItem);
                    // 原版 s3：首项固定默认（mb.c("", u.fd「默认」, 0)）
                    ListItem.pop();
                }
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    ForEach.create();
                    const forEachItemGenFunction = _item => {
                        const entry = _item;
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
                                            let componentCall = new SettingRadioRow(this, {
                                                rowLabel: entry.name,
                                                isSelected: this.current === entry.name,
                                                onTapRow: () => {
                                                    this.selectSkin(entry);
                                                },
                                                onLongPressRow: () => {
                                                    this.confirmDelete(entry);
                                                }
                                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SkinPage.ets", line: 173, col: 15 });
                                            ViewV2.create(componentCall);
                                            let paramsLambda = () => {
                                                return {
                                                    rowLabel: entry.name,
                                                    isSelected: this.current === entry.name,
                                                    onTapRow: () => {
                                                        this.selectSkin(entry);
                                                    },
                                                    onLongPressRow: () => {
                                                        this.confirmDelete(entry);
                                                    }
                                                };
                                            };
                                            componentCall.paramsGenerator_ = paramsLambda;
                                        }
                                        else {
                                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                                rowLabel: entry.name,
                                                isSelected: this.current === entry.name
                                            });
                                        }
                                    }, { name: "SettingRadioRow" });
                                }
                                ListItem.pop();
                            };
                            this.observeComponentCreation2(itemCreation2, ListItem);
                            ListItem.pop();
                        }
                    };
                    this.forEachUpdateFunction(elmtId, this.entries, forEachItemGenFunction, (entry: SkinEntry) => entry.name, false, false);
                }, ForEach);
                ForEach.pop();
                List.pop();
                Column.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/SkinPage" });
            NavDestination.backgroundColor({ "id": 16777921, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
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
            NavDestination.hideTitleBar(true);
            NavDestination.translate({ x: this.slideOffset });
            NavDestination.customTransition((operation: NavigationOperation, isEnter: boolean): Array<NavDestinationTransition> | undefined => {
                return buildNavSlide(operation, isEnter, (value: string): void => {
                    this.slideOffset = value;
                });
            });
            NavDestination.onReady((ctx: NavDestinationContext) => {
                this.navPathStack = ctx.pathStack;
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
export function SkinPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new SkinPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SkinPage.ets", line: 250, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "SkinPage" });
    }
}
(function () {
    if (typeof NavigationBuilderRegister === "function") {
        NavigationBuilderRegister("skinPage", wrapBuilder(SkinPageBuilder));
    }
})();
