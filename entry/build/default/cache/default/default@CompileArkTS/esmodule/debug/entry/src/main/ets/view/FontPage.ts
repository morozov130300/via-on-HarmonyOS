if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { TOAST_SHORT } from "@normalized:N&&&entry/src/main/ets/common/ToastDuration&";
import type common from "@ohos:app.ability.common";
import picker from "@ohos:file.picker";
import type { BusinessError } from "@ohos:base";
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { FontEntry, FontStore } from "@normalized:N&&&entry/src/main/ets/common/FontStore&";
import { AppBar, AppBarSpacer } from "@normalized:N&&&entry/src/main/ets/components/AppBar&";
import { buildNavSlide } from "@normalized:N&&&entry/src/main/ets/view/PageTransitions&";
import { SettingsEdgeBackTracker } from "@normalized:N&&&entry/src/main/ets/common/SettingsEdgeBack&";
import { VIEW_DRAG_CURVE } from "@normalized:N&&&entry/src/main/ets/common/SwipeBackGesture&";
import { SettingRadioRow } from "@normalized:N&&&entry/src/main/ets/components/SettingRows&";
import { computeDialogWidthVp } from "@normalized:N&&&entry/src/main/ets/components/UiaDialogCard&";
import { UiaDialogButton } from "@normalized:N&&&entry/src/main/ets/components/UiaDialogButton&";
import { ViaListDialog } from "@normalized:N&&&entry/src/main/ets/components/ViaListDialog&";
export class FontPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.settings = AppSettings.getInstance();
        this.store = FontStore.getInstance();
        this.navPathStack = new NavPathStack();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.slideOffset = '0';
        this.entries = [];
        this.renaming = null;
        this.menuItems = [];
        this.menuOnSelect = (index: number) => { };
        this.menuDialogId = -1;
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.slideOffset = '0';
        this.entries = [];
        this.renaming = null;
        this.menuItems = [];
    }
    private settings: AppSettings;
    private store: FontStore;
    private navPathStack: NavPathStack;
    private settingsEdgeBackTracker: SettingsEdgeBackTracker;
    // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
    @Local
    slideOffset: string;
    @Local
    entries: FontEntry[];
    @Local
    renaming: FontEntry | null;
    private getContextCtx(): common.Context {
        return getContext(this) as common.Context;
    }
    private reload(): void {
        this.entries = this.store.list(this.getContextCtx());
    }
    private bindAppBar(): void {
        AppBar.show({
            title: { "id": 16777599, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            rightIcon: { "id": 16777972, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            onBack: () => {
                this.navPathStack.pop();
            },
            onRight: () => {
                this.pickFont();
            }
        }, this);
    }
    // 原版 j2.t3：文件选择器（font/ttf, font/otf, font/woff, font/woff2）
    private pickFont(): void {
        try {
            const docPicker = new picker.DocumentViewPicker(this.getContextCtx());
            const options = new picker.DocumentSelectOptions();
            options.maxSelectNumber = 1;
            options.fileSuffixFilters = ['.ttf', '.otf', '.woff', '.woff2'];
            docPicker.select(options).then((uris: Array<string>) => {
                if (uris.length > 0) {
                    this.importFont(uris[0]);
                }
            }).catch((error: BusinessError) => {
                console.error(`pick font failed: ${error.message}`);
            });
        }
        catch (error) {
            console.error('pick font failed');
        }
    }
    // 原版 j2.x3 → i3：导入，失败 toast a08（j3 → g6.n.s）
    private importFont(uri: string): void {
        const code = this.store.importFromFile(this.getContextCtx(), uri);
        if (code !== 0) {
            this.toast(`添加字体失败，错误码：${code}`);
            return;
        }
        this.reload();
    }
    // 原版 j2.B3：选中（与当前相同则忽略）
    private selectFont(entry: FontEntry): void {
        if (entry.name === this.settings.uiFont) {
            return;
        }
        this.settings.setUiFont(entry.name);
    }
    // 原版 j2.g3：长按菜单（默认项不弹）[编辑/删除]
    // 原版 w5.k.F 长按菜单无标题，纯文本列表（layout w.xml）
    private showFontMenu(entry: FontEntry): void {
        if (entry.name === '') {
            return;
        }
        this.menuItems = [{ "id": 16777393, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777355, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
        this.menuOnSelect = (index: number): void => {
            this.closeMenuDialog();
            if (index === 0) {
                this.renaming = entry;
            }
            else {
                this.deleteFont(entry);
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
            console.error(`open font menu dialog failed: ${error.message}`);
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
                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/FontPage.ets", line: 133, col: 5 });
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
    // 原版 j2.v3：删除（若删除的是当前字体则回退默认），无确认弹窗
    private deleteFont(entry: FontEntry): void {
        if (entry.name === '') {
            return;
        }
        if (this.settings.uiFont === entry.name) {
            this.settings.setUiFont('');
        }
        this.store.remove(this.getContextCtx(), entry.name);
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
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/FontPage.ets", line: 172, col: 9 });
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
                                                rowLabel: entry.name === '' ? { "id": 16777846, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : entry.name,
                                                isSelected: this.settings.uiFont === entry.name,
                                                onTapRow: () => {
                                                    this.selectFont(entry);
                                                },
                                                onLongPressRow: () => {
                                                    this.showFontMenu(entry);
                                                }
                                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/FontPage.ets", line: 176, col: 15 });
                                            ViewV2.create(componentCall);
                                            let paramsLambda = () => {
                                                return {
                                                    rowLabel: entry.name === '' ? { "id": 16777846, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : entry.name,
                                                    isSelected: this.settings.uiFont === entry.name,
                                                    onTapRow: () => {
                                                        this.selectFont(entry);
                                                    },
                                                    onLongPressRow: () => {
                                                        this.showFontMenu(entry);
                                                    }
                                                };
                                            };
                                            componentCall.paramsGenerator_ = paramsLambda;
                                        }
                                        else {
                                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                                rowLabel: entry.name === '' ? { "id": 16777846, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : entry.name,
                                                isSelected: this.settings.uiFont === entry.name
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
                    this.forEachUpdateFunction(elmtId, this.entries, forEachItemGenFunction, (entry: FontEntry) => `${entry.name}_${this.settings.uiFont}`, false, false);
                }, ForEach);
                ForEach.pop();
                List.pop();
                Column.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    If.create();
                    if (this.renaming !== null) {
                        this.ifElseBranchUpdateFunction(0, () => {
                            {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    if (isInitialRender) {
                                        let componentCall = new FontRenameOverlay(this, {
                                            entry: this.renaming,
                                            onClose: () => {
                                                this.renaming = null;
                                            },
                                            onRenamed: () => {
                                                this.renaming = null;
                                                this.reload();
                                            }
                                        }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/FontPage.ets", line: 196, col: 9 });
                                        ViewV2.create(componentCall);
                                        let paramsLambda = () => {
                                            return {
                                                entry: this.renaming,
                                                onClose: () => {
                                                    this.renaming = null;
                                                },
                                                onRenamed: () => {
                                                    this.renaming = null;
                                                    this.reload();
                                                }
                                            };
                                        };
                                        componentCall.paramsGenerator_ = paramsLambda;
                                    }
                                    else {
                                        this.updateStateVarsOfChildByElmtId(elmtId, {
                                            entry: this.renaming
                                        });
                                    }
                                }, { name: "FontRenameOverlay" });
                            }
                        });
                    }
                    else {
                        this.ifElseBranchUpdateFunction(1, () => {
                        });
                    }
                }, If);
                If.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/FontPage" });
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
class FontRenameOverlay extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.initParam("entry", (params && "entry" in params) ? params.entry : new FontEntry('', ''));
        this.onClose = "onClose" in params ? params.onClose : () => { };
        this.onRenamed = "onRenamed" in params ? params.onRenamed : () => { };
        this.text = '';
        this.store = FontStore.getInstance();
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.resetParam("entry", (params && "entry" in params) ? params.entry : new FontEntry('', ''));
        this.onClose = "onClose" in params ? params.onClose : () => { };
        this.onRenamed = "onRenamed" in params ? params.onRenamed : () => { };
        this.text = '';
    }
    @Param
    readonly entry: FontEntry;
    @Event
    onClose: () => void;
    @Event
    onRenamed: () => void;
    @Local
    text: string;
    private store: FontStore;
    aboutToAppear(): void {
        const dot = this.entry.name.lastIndexOf('.');
        this.text = dot > 0 ? this.entry.name.substring(0, dot) : this.entry.name;
    }
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.height('100%');
            Column.justifyContent(FlexAlign.Center);
            Column.backgroundColor('rgba(0,0,0,0.4)');
            Column.onClick(() => {
                this.onClose();
            });
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create({ space: 16 });
            Column.width('100%');
            Column.padding(20);
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777773, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            TextInput.create({ text: this.text });
            TextInput.height(40);
            TextInput.fontSize(14);
            TextInput.backgroundColor({ "id": 16777931, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.caretColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.onChange((value: string) => {
                this.text = value;
            });
        }, TextInput);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Blank.create();
            Blank.layoutWeight(1);
        }, Blank);
        Blank.pop();
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new UiaDialogButton(this, { label: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, onAction: () => {
                            this.onClose();
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/FontPage.ets", line: 296, col: 11 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                this.onClose();
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        label: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                    });
                }
            }, { name: "UiaDialogButton" });
        }
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new 
                    // 原版 j2.A3（hb/j2.java:222）重命名弹窗确认钮 = R.string.ok「确定」，非 done「完成」
                    UiaDialogButton(this, { label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, onAction: () => {
                            this.confirm();
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/FontPage.ets", line: 300, col: 11 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                this.confirm();
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                    });
                }
            }, { name: "UiaDialogButton" });
        }
        Row.pop();
        Column.pop();
        Column.pop();
    }
    private confirm(): void {
        const name = this.text.trim();
        if (name === '' || name === this.entry.name) {
            this.onClose();
            return;
        }
        const context = getContext(this) as common.Context;
        const dot = this.entry.name.lastIndexOf('.');
        const base = dot > 0 ? this.entry.name.substring(0, dot) : this.entry.name;
        if (name === base) {
            this.onClose();
            return;
        }
        this.store.rename(context, this.entry.name, name);
        this.onRenamed();
    }
    public updateStateVars(params) {
        if (params === undefined) {
            return;
        }
        if ("entry" in params) {
            this.updateParam("entry", params.entry);
        }
    }
    rerender() {
        this.updateDirtyElements();
    }
}
export function FontPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new FontPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/FontPage.ets", line: 341, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "FontPage" });
    }
}
(function () {
    if (typeof NavigationBuilderRegister === "function") {
        NavigationBuilderRegister("fontPage", wrapBuilder(FontPageBuilder));
    }
})();
