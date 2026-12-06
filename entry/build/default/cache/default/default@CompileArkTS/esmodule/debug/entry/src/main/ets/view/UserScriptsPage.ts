if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { TOAST_SHORT } from "@normalized:N&&&entry/src/main/ets/common/ToastDuration&";
import { showViaConfirm } from "@normalized:N&&&entry/src/main/ets/components/ViaConfirmDialog&";
import fileIo from "@ohos:file.fs";
import picker from "@ohos:file.picker";
import type { BusinessError } from "@ohos:base";
import pasteboard from "@ohos:pasteboard";
import preferences from "@ohos:data.preferences";
import { parseUserScriptMeta } from "@normalized:N&&&entry/src/main/ets/common/Types&";
import type { UserScriptRec } from "@normalized:N&&&entry/src/main/ets/common/Types&";
import { fetchScriptRequires } from "@normalized:N&&&entry/src/main/ets/common/GmRuntime&";
import { fetchScriptText } from "@normalized:N&&&entry/src/main/ets/common/ScriptUpdater&";
import { META_STORE_NAME, metaStoreSaveScript, prefetchScriptResources, scriptIdOf } from "@normalized:N&&&entry/src/main/ets/common/ScriptResources&";
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { TabStore } from "@normalized:N&&&entry/src/main/ets/common/TabStore&";
import { AppBar, AppBarSpacer } from "@normalized:N&&&entry/src/main/ets/components/AppBar&";
import { AppIcon } from "@normalized:N&&&entry/src/main/ets/components/AppIcon&";
import { SettingCheckControl, SettingCheckRow } from "@normalized:N&&&entry/src/main/ets/components/SettingRows&";
import { UiaDialogButton } from "@normalized:N&&&entry/src/main/ets/components/UiaDialogButton&";
import { buildNavSlide } from "@normalized:N&&&entry/src/main/ets/view/PageTransitions&";
import { SettingsEdgeBackTracker } from "@normalized:N&&&entry/src/main/ets/common/SettingsEdgeBack&";
import { VIEW_DRAG_CURVE } from "@normalized:N&&&entry/src/main/ets/common/SwipeBackGesture&";
// 原版 x7/j 数组 j + strings o4/i2/i1/i3/i0（sa/d1.java:315）
const SCRIPT_UPDATE_DAYS: number[] = [0, 1, 3, 7, 15];
const SCRIPT_INTERVAL_LABELS: string[] = ['从不', '每天', '每 3 天', '每周', '每 15 天'];
export class UserScriptsPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.settings = AppSettings.getInstance();
        this.navPathStack = new NavPathStack();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.slideOffset = '0';
        this.updating = false;
        this.editing = null;
        this.adding = false;
        this.downloadInputShow = false;
        this.updateSelectShow = false;
        this.updateNames = [];
        this.updateChecked = [];
        this.updateTargets = [];
        this.editingDirty = false;
        this.saveRequested = 0;
        this.helpRequested = 0;
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.slideOffset = '0';
        this.updating = false;
        this.editing = null;
        this.adding = false;
        this.downloadInputShow = false;
        this.updateSelectShow = false;
        this.updateNames = [];
        this.updateChecked = [];
        this.editingDirty = false;
        this.saveRequested = 0;
        this.helpRequested = 0;
    }
    private settings: AppSettings;
    private navPathStack: NavPathStack;
    // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
    // 滑动返回（原版 x.a0(fragment, view, U2(), W2()) 给每个 Fragment 包的 d0 容器）
    private settingsEdgeBackTracker: SettingsEdgeBackTracker;
    @Local
    slideOffset: string;
    @Local
    updating: boolean;
    @Local
    editing: UserScriptRec | null;
    @Local
    adding: boolean;
    @Local
    downloadInputShow: boolean;
    // q4 多选弹窗状态（w5.k.L：全选初始态）
    @Local
    updateSelectShow: boolean;
    @Local
    updateNames: string[];
    @Local
    updateChecked: boolean[];
    private updateTargets: UserScriptRec[];
    @Local
    editingDirty: boolean;
    @Local
    saveRequested: number;
    @Local
    helpRequested: number;
    // X3：z10 = 存在带下载地址的脚本（决定「更新」入口与「自动更新」行）
    private anyScriptWithUrl(): boolean {
        for (let i = 0; i < this.settings.userScripts.length; i++) {
            if (this.settings.userScripts[i].downloadUrl !== '') {
                return true;
            }
        }
        return false;
    }
    private intervalLabel(): string {
        const days = this.settings.scriptAutoUpdate;
        for (let i = SCRIPT_UPDATE_DAYS.length - 1; i >= 0; i--) {
            if (days >= SCRIPT_UPDATE_DAYS[i]) {
                return SCRIPT_INTERVAL_LABELS[i];
            }
        }
        return SCRIPT_INTERVAL_LABELS[0];
    }
    private bindAppBar(): void {
        if (this.editing !== null || this.adding) {
            AppBar.show({
                title: this.scriptEditorTitle(),
                rightText2: { "id": 16777603, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                rightText: { "id": 16777793, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                onBack: () => {
                    this.closeEditor();
                },
                onRight2: () => {
                    this.showScriptHelp();
                },
                onRight: () => {
                    this.saveEditor();
                }
            }, this);
            return;
        }
        AppBar.show({
            title: { "id": 16777802, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            rightText2: this.anyScriptWithUrl() ? { "id": 16777849, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : '',
            rightIcon: { "id": 125831481, "type": 40000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            // 原版 ua/t.java:103：添加键描述 f14190v0→ba「添加脚本」
            rightIconDesc: { "id": 16777226, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            onBack: () => {
                this.navPathStack.pop();
            },
            onRight2: () => {
                this.updateAll();
            },
            onRight: () => {
                this.showAddMenu();
            }
        }, this);
    }
    private scriptEditorTitle(): ResourceStr {
        return this.editing === null ? { "id": 16777226, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777393, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
    }
    private closeEditor(): void {
        if (!this.editingDirty) {
            this.dismissEditor();
            return;
        }
        showViaConfirm(this.getUIContext(), {
            title: { "id": 16777279, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            message: { "id": 16777278, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            primaryButton: {
                value: { "id": 16777403, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: () => {
                    this.dismissEditor();
                }
            },
            secondaryButton: {
                value: { "id": 16777270, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: () => {
                    this.saveEditor();
                }
            }
        });
    }
    private dismissEditor(): void {
        this.editing = null;
        this.adding = false;
        this.editingDirty = false;
        this.bindAppBar();
    }
    private saveEditor(): void {
        this.saveRequested++;
    }
    private showScriptHelp(): void {
        this.helpRequested++;
    }
    // U3：添加菜单 [添加脚本/下载脚本/导入脚本]（sa/d1.java:533-540）
    private showAddMenu(): void {
        ActionSheet.show({
            title: { "id": 16777802, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            message: '',
            sheets: [
                { title: { "id": 16777226, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, action: (): void => { this.adding = true; this.editingDirty = false; this.bindAppBar(); } },
                { title: { "id": 16777612, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, action: (): void => { this.downloadInputShow = true; } },
                { title: { "id": 16777611, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, action: (): void => { this.importScript(); } }
            ]
        });
    }
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            NavDestination.create(() => {
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Column.create();
                    Column.width('100%');
                    Column.height('100%');
                }, Column);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    If.create();
                    if (this.editing !== null || this.adding) {
                        this.ifElseBranchUpdateFunction(0, () => {
                            {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    if (isInitialRender) {
                                        let componentCall = new ScriptEditOverlay(this, {
                                            script: this.editing,
                                            onClose: () => {
                                                this.editing = null;
                                                this.adding = false;
                                                this.editingDirty = false;
                                                this.saveRequested = 0;
                                                this.helpRequested = 0;
                                                this.bindAppBar();
                                            },
                                            onSaved: () => {
                                                this.editing = null;
                                                this.adding = false;
                                                this.editingDirty = false;
                                                this.saveRequested = 0;
                                                this.helpRequested = 0;
                                                this.bindAppBar();
                                            },
                                            onDirtyChange: (dirty: boolean) => {
                                                this.editingDirty = dirty;
                                            },
                                            saveRequest: this.saveRequested,
                                            helpRequest: this.helpRequested
                                        }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/UserScriptsPage.ets", line: 161, col: 11 });
                                        ViewV2.create(componentCall);
                                        let paramsLambda = () => {
                                            return {
                                                script: this.editing,
                                                onClose: () => {
                                                    this.editing = null;
                                                    this.adding = false;
                                                    this.editingDirty = false;
                                                    this.saveRequested = 0;
                                                    this.helpRequested = 0;
                                                    this.bindAppBar();
                                                },
                                                onSaved: () => {
                                                    this.editing = null;
                                                    this.adding = false;
                                                    this.editingDirty = false;
                                                    this.saveRequested = 0;
                                                    this.helpRequested = 0;
                                                    this.bindAppBar();
                                                },
                                                onDirtyChange: (dirty: boolean) => {
                                                    this.editingDirty = dirty;
                                                },
                                                saveRequest: this.saveRequested,
                                                helpRequest: this.helpRequested
                                            };
                                        };
                                        componentCall.paramsGenerator_ = paramsLambda;
                                    }
                                    else {
                                        this.updateStateVarsOfChildByElmtId(elmtId, {
                                            script: this.editing,
                                            saveRequest: this.saveRequested,
                                            helpRequest: this.helpRequested
                                        });
                                    }
                                }, { name: "ScriptEditOverlay" });
                            }
                        });
                    }
                    else {
                        this.ifElseBranchUpdateFunction(1, () => {
                            {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    if (isInitialRender) {
                                        let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/UserScriptsPage.ets", line: 186, col: 11 });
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
                                Scroll.create();
                            }, Scroll);
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Column.create();
                                Column.width('100%');
                                Column.layoutWeight(1);
                                Column.align(Alignment.Top);
                            }, Column);
                            {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    if (isInitialRender) {
                                        let componentCall = new SettingCheckRow(this, {
                                            rowLabel: { "id": 16777399, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                            isChecked: this.settings.scriptEnabled,
                                            onCheckRow: (isOn: boolean): void => {
                                                this.settings.setScriptEnabled(isOn);
                                            }
                                        }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/UserScriptsPage.ets", line: 189, col: 13 });
                                        ViewV2.create(componentCall);
                                        let paramsLambda = () => {
                                            return {
                                                rowLabel: { "id": 16777399, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                                isChecked: this.settings.scriptEnabled,
                                                onCheckRow: (isOn: boolean): void => {
                                                    this.settings.setScriptEnabled(isOn);
                                                }
                                            };
                                        };
                                        componentCall.paramsGenerator_ = paramsLambda;
                                    }
                                    else {
                                        this.updateStateVarsOfChildByElmtId(elmtId, {
                                            rowLabel: { "id": 16777399, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                            isChecked: this.settings.scriptEnabled
                                        });
                                    }
                                }, { name: "SettingCheckRow" });
                            }
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                If.create();
                                // a6.q(2)：自动更新（仅有带源地址脚本时显示，a0l）
                                if (this.anyScriptWithUrl()) {
                                    this.ifElseBranchUpdateFunction(0, () => {
                                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                                            Row.create();
                                            Row.width('100%');
                                            Row.height(48);
                                            Row.padding({ left: 16, right: 16 });
                                            Row.onClick(() => {
                                                this.pickAutoUpdate();
                                            });
                                        }, Row);
                                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                                            Text.create({ "id": 16777299, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                            Text.fontSize(15);
                                            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                            Text.layoutWeight(1);
                                        }, Text);
                                        Text.pop();
                                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                                            Text.create(this.intervalLabel());
                                            Text.fontSize(14);
                                            Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                        }, Text);
                                        Text.pop();
                                        {
                                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                                if (isInitialRender) {
                                                    let componentCall = new AppIcon(this, { icon: { "id": 125832664, "type": 40000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 16, iconColor: { "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/UserScriptsPage.ets", line: 206, col: 17 });
                                                    ViewV2.create(componentCall);
                                                    let paramsLambda = () => {
                                                        return {
                                                            icon: { "id": 125832664, "type": 40000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                                            iconSize: 16,
                                                            iconColor: { "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                                        };
                                                    };
                                                    componentCall.paramsGenerator_ = paramsLambda;
                                                }
                                                else {
                                                    this.updateStateVarsOfChildByElmtId(elmtId, {
                                                        icon: { "id": 125832664, "type": 40000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 16, iconColor: { "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                                    });
                                                }
                                            }, { name: "AppIcon" });
                                        }
                                        Row.pop();
                                    });
                                }
                                // a6.l：脚本分区标题（tq）
                                else {
                                    this.ifElseBranchUpdateFunction(1, () => {
                                    });
                                }
                            }, If);
                            If.pop();
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                // a6.l：脚本分区标题（tq）
                                Text.create({ "id": 16777802, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                // a6.l：脚本分区标题（tq）
                                Text.fontSize(13);
                                // a6.l：脚本分区标题（tq）
                                Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                // a6.l：脚本分区标题（tq）
                                Text.width('100%');
                                // a6.l：脚本分区标题（tq）
                                Text.padding({ left: 16, top: 10, bottom: 6 });
                            }, Text);
                            // a6.l：脚本分区标题（tq）
                            Text.pop();
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                ForEach.create();
                                const forEachItemGenFunction = _item => {
                                    const script = _item;
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        If.create();
                                        // v7.5.0 对齐（原版 x8/j0）：负数 id 为内置脚本（翻译引擎等），不在脚本列表展示
                                        if (script.id >= 0) {
                                            this.ifElseBranchUpdateFunction(0, () => {
                                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                                    // a6.o + sa/h1.m：名称行 + 版本号行（f123j，空隐藏）+ 启用开关；
                                                    // sa/h1:54：全局脚本停用或脚本不完整（无内容）时整行 alpha 0.5
                                                    Column.create();
                                                    // a6.o + sa/h1.m：名称行 + 版本号行（f123j，空隐藏）+ 启用开关；
                                                    // sa/h1:54：全局脚本停用或脚本不完整（无内容）时整行 alpha 0.5
                                                    Column.width('100%');
                                                    // a6.o + sa/h1.m：名称行 + 版本号行（f123j，空隐藏）+ 启用开关；
                                                    // sa/h1:54：全局脚本停用或脚本不完整（无内容）时整行 alpha 0.5
                                                    Column.opacity(!this.settings.scriptEnabled || script.code === '' ? 0.5 : 1);
                                                    // a6.o + sa/h1.m：名称行 + 版本号行（f123j，空隐藏）+ 启用开关；
                                                    // sa/h1:54：全局脚本停用或脚本不完整（无内容）时整行 alpha 0.5
                                                    Column.onClick(() => {
                                                        // sa/d1.D3：条目点击（开关自身消费点击，不触发）
                                                        this.onScriptClick(script);
                                                    });
                                                    globalThis.Gesture.create(GesturePriority.Low);
                                                    LongPressGesture.create();
                                                    LongPressGesture.onActionEnd(() => {
                                                        this.showScriptMenu(script);
                                                    });
                                                    LongPressGesture.pop();
                                                    globalThis.Gesture.pop();
                                                }, Column);
                                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                                    Row.create();
                                                    Row.width('100%');
                                                    Row.height(48);
                                                    Row.padding({ left: 16, right: 16 });
                                                }, Row);
                                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                                    Text.create(script.name);
                                                    Text.fontSize(15);
                                                    Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                                    Text.maxLines(1);
                                                    Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                                                    Text.layoutWeight(1);
                                                }, Text);
                                                Text.pop();
                                                {
                                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                                        if (isInitialRender) {
                                                            let componentCall = new SettingCheckControl(this, {
                                                                isChecked: script.enabled,
                                                                // 原版全局关闭仅降低整行透明度，单脚本开关仍可独立操作；空脚本不可启用。
                                                                disabled: script.code === '',
                                                                onChange: (isOn: boolean): void => {
                                                                    script.enabled = isOn;
                                                                    this.settings.saveScript(script);
                                                                }
                                                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/UserScriptsPage.ets", line: 234, col: 19 });
                                                            ViewV2.create(componentCall);
                                                            let paramsLambda = () => {
                                                                return {
                                                                    isChecked: script.enabled,
                                                                    // 原版全局关闭仅降低整行透明度，单脚本开关仍可独立操作；空脚本不可启用。
                                                                    disabled: script.code === '',
                                                                    onChange: (isOn: boolean): void => {
                                                                        script.enabled = isOn;
                                                                        this.settings.saveScript(script);
                                                                    }
                                                                };
                                                            };
                                                            componentCall.paramsGenerator_ = paramsLambda;
                                                        }
                                                        else {
                                                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                                                isChecked: script.enabled,
                                                                // 原版全局关闭仅降低整行透明度，单脚本开关仍可独立操作；空脚本不可启用。
                                                                disabled: script.code === ''
                                                            });
                                                        }
                                                    }, { name: "SettingCheckControl" });
                                                }
                                                Row.pop();
                                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                                    If.create();
                                                    if (script.version !== '') {
                                                        this.ifElseBranchUpdateFunction(0, () => {
                                                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                                                Text.create(script.version);
                                                                Text.fontSize(12);
                                                                Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                                                Text.maxLines(1);
                                                                Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                                                                Text.width('100%');
                                                                Text.padding({ left: 16, right: 16, bottom: 4 });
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
                                                // a6.o + sa/h1.m：名称行 + 版本号行（f123j，空隐藏）+ 启用开关；
                                                // sa/h1:54：全局脚本停用或脚本不完整（无内容）时整行 alpha 0.5
                                                Column.pop();
                                            });
                                        }
                                        else {
                                            this.ifElseBranchUpdateFunction(1, () => {
                                            });
                                        }
                                    }, If);
                                    If.pop();
                                };
                                this.forEachUpdateFunction(elmtId, this.settings.userScripts, forEachItemGenFunction, (script: UserScriptRec) => `${script.id}_${script.enabled}_${script.name}_${script.code.length}`, false, false);
                            }, ForEach);
                            ForEach.pop();
                            Column.pop();
                            Scroll.pop();
                        });
                    }
                }, If);
                If.pop();
                Column.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    If.create();
                    if (this.downloadInputShow) {
                        this.ifElseBranchUpdateFunction(0, () => {
                            {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    if (isInitialRender) {
                                        let componentCall = new ScriptDownloadOverlay(this, {
                                            onClose: () => {
                                                this.downloadInputShow = false;
                                            },
                                            onConfirm: (url: string) => {
                                                this.downloadInputShow = false;
                                                // sa/d1.q3：地址校验 i6.i0.s（http:// 或 https:// 前缀，a0z 链接无效。）
                                                if (!url.startsWith('http://') && !url.startsWith('https://')) {
                                                    this.toast('链接无效。');
                                                    return;
                                                }
                                                this.downloadAndInstall(url, 0);
                                            }
                                        }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/UserScriptsPage.ets", line: 278, col: 9 });
                                        ViewV2.create(componentCall);
                                        let paramsLambda = () => {
                                            return {
                                                onClose: () => {
                                                    this.downloadInputShow = false;
                                                },
                                                onConfirm: (url: string) => {
                                                    this.downloadInputShow = false;
                                                    // sa/d1.q3：地址校验 i6.i0.s（http:// 或 https:// 前缀，a0z 链接无效。）
                                                    if (!url.startsWith('http://') && !url.startsWith('https://')) {
                                                        this.toast('链接无效。');
                                                        return;
                                                    }
                                                    this.downloadAndInstall(url, 0);
                                                }
                                            };
                                        };
                                        componentCall.paramsGenerator_ = paramsLambda;
                                    }
                                    else {
                                        this.updateStateVarsOfChildByElmtId(elmtId, {});
                                    }
                                }, { name: "ScriptDownloadOverlay" });
                            }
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
                    if (this.updateSelectShow) {
                        this.ifElseBranchUpdateFunction(0, () => {
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                // q4/M3：多选更新弹窗（a0j 更新标题，全选初始态，确认仅更新勾选项）
                                Column.create();
                                // q4/M3：多选更新弹窗（a0j 更新标题，全选初始态，确认仅更新勾选项）
                                Column.width('100%');
                                // q4/M3：多选更新弹窗（a0j 更新标题，全选初始态，确认仅更新勾选项）
                                Column.height('100%');
                                // q4/M3：多选更新弹窗（a0j 更新标题，全选初始态，确认仅更新勾选项）
                                Column.justifyContent(FlexAlign.Center);
                                // q4/M3：多选更新弹窗（a0j 更新标题，全选初始态，确认仅更新勾选项）
                                Column.backgroundColor('rgba(0,0,0,0.4)');
                                // q4/M3：多选更新弹窗（a0j 更新标题，全选初始态，确认仅更新勾选项）
                                Column.onClick(() => {
                                    this.updateSelectShow = false;
                                });
                            }, Column);
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Column.create({ space: 16 });
                                Column.width('100%');
                                Column.padding(20);
                                Column.borderRadius(18);
                                Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
                                Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                            }, Column);
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Text.create({ "id": 16777849, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                Text.fontSize(16);
                                Text.fontWeight(FontWeight.Bold);
                                Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                            }, Text);
                            Text.pop();
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Scroll.create();
                                Scroll.constraintSize({ maxHeight: 320 });
                                Scroll.width('100%');
                            }, Scroll);
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Column.create();
                                Column.width('100%');
                            }, Column);
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                ForEach.create();
                                const forEachItemGenFunction = (_item, index: number) => {
                                    const name = _item;
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        Row.create();
                                        Row.width('100%');
                                        Row.height(36);
                                    }, Row);
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        Checkbox.create();
                                        Checkbox.select(this.updateChecked[index]);
                                        Checkbox.selectedColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                        Checkbox.onChange((selected: boolean) => {
                                            this.updateChecked[index] = selected;
                                        });
                                    }, Checkbox);
                                    Checkbox.pop();
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        Text.create(name);
                                        Text.fontSize(14);
                                        Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                        Text.maxLines(1);
                                        Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                                        Text.layoutWeight(1);
                                    }, Text);
                                    Text.pop();
                                    Row.pop();
                                };
                                this.forEachUpdateFunction(elmtId, this.updateNames, forEachItemGenFunction, (name: string, index: number) => `${index}_${name}`, true, true);
                            }, ForEach);
                            ForEach.pop();
                            Column.pop();
                            Scroll.pop();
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
                                                this.updateSelectShow = false;
                                            } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/UserScriptsPage.ets", line: 328, col: 15 });
                                        ViewV2.create(componentCall);
                                        let paramsLambda = () => {
                                            return {
                                                label: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                                onAction: () => {
                                                    this.updateSelectShow = false;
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
                                        let componentCall = new UiaDialogButton(this, { label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, onAction: () => {
                                                this.updateSelectShow = false;
                                                const selected: UserScriptRec[] = [];
                                                for (let i = 0; i < this.updateTargets.length; i++) {
                                                    if (this.updateChecked[i]) {
                                                        selected.push(this.updateTargets[i]);
                                                    }
                                                }
                                                if (selected.length === 0) {
                                                    return;
                                                }
                                                this.runUpdateAll(selected);
                                            } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/UserScriptsPage.ets", line: 331, col: 15 });
                                        ViewV2.create(componentCall);
                                        let paramsLambda = () => {
                                            return {
                                                label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                                onAction: () => {
                                                    this.updateSelectShow = false;
                                                    const selected: UserScriptRec[] = [];
                                                    for (let i = 0; i < this.updateTargets.length; i++) {
                                                        if (this.updateChecked[i]) {
                                                            selected.push(this.updateTargets[i]);
                                                        }
                                                    }
                                                    if (selected.length === 0) {
                                                        return;
                                                    }
                                                    this.runUpdateAll(selected);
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
                            // q4/M3：多选更新弹窗（a0j 更新标题，全选初始态，确认仅更新勾选项）
                            Column.pop();
                        });
                    }
                    else {
                        this.ifElseBranchUpdateFunction(1, () => {
                        });
                    }
                }, If);
                If.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/UserScriptsPage" });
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
            NavDestination.onBackPressed(() => {
                if (this.editing !== null || this.adding) {
                    this.closeEditor();
                    return true;
                }
                return false;
            });
        }, NavDestination);
        NavDestination.pop();
    }
    // r4/x3：自动更新间隔 {0,1,3,7,15} 天
    private pickAutoUpdate(): void {
        const sheets: SheetInfo[] = [];
        for (let i = 0; i < SCRIPT_UPDATE_DAYS.length; i++) {
            const value = SCRIPT_UPDATE_DAYS[i];
            const label = SCRIPT_INTERVAL_LABELS[i];
            sheets.push({
                title: this.settings.scriptAutoUpdate === value ? `${label} ✓` : label,
                action: (): void => {
                    this.settings.setScriptAutoUpdate(value);
                }
            });
        }
        ActionSheet.show({
            title: { "id": 16777299, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            message: '',
            sheets: sheets
        });
    }
    // P3/T3：长按菜单 [编辑 a3 / 更新 a0j / 主页 km / 复制链接 s / 删除 x]
    // （sa/d1.java:209-274——原版长按菜单无 GM registerMenuCommand 命令，
    //   GM 命令展示在「网页脚本」页 ua.i，见 WebScriptsPage）
    private showScriptMenu(script: UserScriptRec): void {
        const sheets: SheetInfo[] = [];
        sheets.push({
            title: { "id": 16777393, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            action: (): void => {
                this.editing = script;
                this.editingDirty = false;
                this.bindAppBar();
            }
        });
        if (script.downloadUrl !== '') {
            sheets.push({
                title: { "id": 16777849, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: (): void => {
                    // sa/d1.u4 → l4：长按「更新」无预确认，直接下载（确认在解析后 t2.n 弹窗）
                    this.downloadAndInstall(script.downloadUrl, script.id);
                }
            });
        }
        if (script.homepageUrl !== '') {
            sheets.push({
                title: { "id": 16777432, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: (): void => {
                    this.openHomepage(script);
                }
            });
        }
        // P3:4：复制链接无条件显示
        sheets.push({
            title: { "id": 16777346, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            action: (): void => {
                this.copyLink(script);
            }
        });
        sheets.push({
            title: { "id": 16777355, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            action: (): void => {
                this.confirmDelete(script);
            }
        });
        ActionSheet.show({
            title: script.name,
            message: '',
            sheets: sheets
        });
    }
    // sa/d1.D3：点击条目——不完整脚本（无内容，p5/b.w）先询问下载完整脚本（ro），其余进入编辑
    private onScriptClick(script: UserScriptRec): void {
        if (script.code === '') {
            showViaConfirm(this.getUIContext(), {
                title: script.name,
                message: { "id": 16777662, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                primaryButton: {
                    value: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                    action: () => {
                    }
                },
                secondaryButton: {
                    value: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                    action: () => {
                        // sa/d1.r3 → l4(下载地址, id)：下载并走解析确认流程
                        this.downloadAndInstall(script.downloadUrl, script.id);
                    }
                }
            });
            return;
        }
        this.editing = script;
        this.editingDirty = false;
        this.bindAppBar();
    }
    private openHomepage(script: UserScriptRec): void {
        // z8.b0.P：在浏览器内打开脚本主页
        TabStore.getInstance().newTabAt(script.homepageUrl, false);
    }
    private copyLink(script: UserScriptRec): void {
        // T3:4：复制下载链接（pg 已复制链接）
        const data = pasteboard.createData(pasteboard.MIMETYPE_TEXT_PLAIN, script.downloadUrl);
        pasteboard.getSystemPasteboard().setData(data).then(() => {
            this.getUIContext().getPromptAction().showToast({ message: { "id": 16777343, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: TOAST_SHORT });
        }).catch(() => {
        });
    }
    // Y3：删除确认 fl「你确定删除 %s 吗？」（R.string.ok / R.string.cancel）
    private confirmDelete(script: UserScriptRec): void {
        showViaConfirm(this.getUIContext(), {
            message: `你确定删除 ${script.name} 吗？`,
            primaryButton: {
                value: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: () => {
                }
            },
            secondaryButton: {
                value: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: () => {
                    this.settings.removeScript(script.id);
                }
            }
        });
    }
    // g4：导入脚本（文件选择 → h3 → j4：z3 读全文 → G3 解析）
    private importScript(): void {
        try {
            const docPicker = new picker.DocumentViewPicker();
            // sa/d1.g4：MIME 过滤 text/plain、application/javascript、text/javascript；
            // 鸿蒙 DocumentSelectOptions 仅支持后缀过滤，取等价后缀集合
            docPicker.select({ fileSuffixFilters: ['.txt', '.js', '.user.js'] }).then((uris: Array<string>) => {
                if (uris.length === 0) {
                    return;
                }
                try {
                    const content = fileIo.readTextSync(uris[0]);
                    // j4：解析前提示 zg 解析脚本中…
                    this.toast('解析脚本中…');
                    // 原版传全文（r5.b.p 存完整内容），不做截断
                    this.installFromCode(content, '', 0);
                }
                catch (error) {
                    this.toast('解析脚本失败！');
                }
            }).catch((error: BusinessError) => {
                console.error(`select script file failed: ${error.message}`);
            });
        }
        catch (error) {
            console.error('open file picker failed');
        }
    }
    // l4/k4：下载并安装脚本（zg 解析脚本中… → s4/t2.n 确认）；s5.b.d 下载含镜像回退
    private downloadAndInstall(url: string, id: number): void {
        this.toast('解析脚本中…');
        fetchScriptText(url).then((code: string | null) => {
            if (code === null || code.trim() === '') {
                // s4：解析结果为空 → tg 解析脚本失败！
                this.toast('解析脚本失败！');
                return;
            }
            this.installFromCode(code, url, id);
        }).catch((error: BusinessError) => {
            console.error(`download script failed: ${error.message}`);
            this.toast('解析脚本失败！');
        });
    }
    // G3/H3（z8/t2.n）：解析后按「新脚本 / 已存在且版本相同 / 已存在且版本不同」三态确认：
    // yy+na 安装脚本 / z2+nf 重新安装脚本 / z9+nl 更新脚本（版本空回退旧版本，再回退 "0.1"，字符串等值比较）
    private installFromCode(code: string, sourceUrl: string, id: number): void {
        const parsed = parseUserScriptMeta(code, sourceUrl);
        if (parsed === null) {
            this.toast('解析脚本失败！');
            return;
        }
        const existing = this.findExistingScript(parsed, id);
        const oldVersion = existing !== null ? existing.version : '';
        // t2.n:124-125：新版本为空回退旧版本，再回退 "0.1"
        let newVersion = parsed.version;
        if (newVersion === '') {
            newVersion = oldVersion !== '' ? oldVersion : '0.1';
        }
        let title = '';
        let message = '';
        if (existing === null) {
            title = '安装脚本';
            message = `你确定安装 "${parsed.name}"(${newVersion}) 吗？`;
        }
        else if (newVersion === oldVersion) {
            title = '重新安装脚本';
            message = `你确定重新安装 "${parsed.name}"(${newVersion}) 吗？`;
        }
        else {
            title = '更新脚本';
            message = `你确定更新脚本 "${parsed.name}"(${oldVersion !== '' ? oldVersion : '0.1'} -> ${newVersion}) 吗？`;
        }
        showViaConfirm(this.getUIContext(), {
            title: title,
            message: message,
            primaryButton: {
                value: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: () => {
                }
            },
            secondaryButton: {
                value: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: () => {
                    this.persistScript(parsed, existing, id);
                }
            }
        });
    }
    // p5/b.i：已装脚本查找——id > 0 按 id；否则 download_url 与 script_id（MD5(host+name)，
    // r5/a.f:289）双判据（script_id = ? OR download_url = ?）
    private findExistingScript(parsed: UserScriptRec, id: number): UserScriptRec | null {
        const scripts = this.settings.userScripts;
        if (id > 0) {
            for (let i = 0; i < scripts.length; i++) {
                if (scripts[i].id === id) {
                    return scripts[i];
                }
            }
            return null;
        }
        if (parsed.downloadUrl !== '') {
            for (let i = 0; i < scripts.length; i++) {
                if (scripts[i].downloadUrl === parsed.downloadUrl) {
                    return scripts[i];
                }
            }
        }
        if (parsed.scriptId !== '') {
            for (let i = 0; i < scripts.length; i++) {
                if (scriptIdOf(scripts[i]) === parsed.scriptId) {
                    return scripts[i];
                }
            }
        }
        return null;
    }
    // t2.f 确认分支：p5/b.p 持久化（更新/重装保留原启用位 t2.n:147 aVar.g(cVar.j())，
    // 新脚本默认启用）→ toast zj 安装成功
    private persistScript(parsed: UserScriptRec, existing: UserScriptRec | null, id: number): void {
        if (existing !== null) {
            parsed.id = existing.id;
            parsed.enabled = existing.enabled;
        }
        else if (id > 0) {
            parsed.id = id;
            parsed.enabled = true;
        }
        else {
            parsed.id = Date.now();
            parsed.enabled = true;
        }
        this.settings.saveScript(parsed);
        this.persistScriptMeta(parsed);
        fetchScriptRequires(parsed);
        // p5.a.J：@resource 依赖预取（缺失/过期即下载）
        prefetchScriptResources(parsed);
        this.toast(`安装 "${parsed.name}" 成功！`);
    }
    // p5 scripts 表扩展列（icon_url/support_url/resources/script_id/last_updated_at）旁路持久化，
    // metaStoreSaveScript 同步刷新 last_updated_at（r5/a.f:231-232，避免下个自动更新周期立即重拉）
    private persistScriptMeta(script: UserScriptRec): void {
        const context = this.getUIContext().getHostContext();
        if (context === undefined) {
            return;
        }
        preferences.getPreferences(context, META_STORE_NAME).then((store: preferences.Preferences) => {
            metaStoreSaveScript(store, script);
        }).catch((error: BusinessError) => {
            console.error(`save script meta failed: ${error.message}`);
        });
    }
    // q4/w4：更新全部（ch 更新 → a0q 开始更新… → a0r 脚本更新完成。）
    private updateAll(): void {
        if (this.updating) {
            return;
        }
        const targets: UserScriptRec[] = [];
        for (let i = 0; i < this.settings.userScripts.length; i++) {
            const script = this.settings.userScripts[i];
            // sa/d1.q4：enabled && i6.i0.s(downloadUrl)（http:// 或 https:// 前缀）
            if (script.enabled && (script.downloadUrl.startsWith('http://') ||
                script.downloadUrl.startsWith('https://'))) {
                targets.push(script);
            }
        }
        if (targets.length === 0) {
            return;
        }
        if (targets.length === 1) {
            // q4 单目标：rn 你确认更新 %s 吗？ → w4
            showViaConfirm(this.getUIContext(), {
                title: { "id": 16777849, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                message: `你确认更新 ${targets[0].name} 吗？`,
                primaryButton: {
                    value: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                    action: () => {
                    }
                },
                secondaryButton: {
                    value: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                    action: () => {
                        this.runUpdateAll(targets);
                    }
                }
            });
            return;
        }
        // q4 多目标：w5.k.L 多选列表（全选初始态，a0j 更新），确认 → M3 取所选 → w4
        this.updateTargets = targets;
        this.updateNames = targets.map((s: UserScriptRec): string => s.name);
        this.updateChecked = targets.map((): boolean => true);
        this.updateSelectShow = true;
    }
    private runUpdateAll(targets: UserScriptRec[]): void {
        this.updating = true;
        this.toast('开始更新…');
        let done = 0;
        const finish = (): void => {
            done++;
            if (done >= targets.length) {
                this.updating = false;
                this.settings.markScriptsUpdated();
                this.toast('脚本更新完成。');
            }
        };
        for (let i = 0; i < targets.length; i++) {
            const script = targets[i];
            // sa/d1.v4 → s5.b.d：更新下载同样走镜像回退
            fetchScriptText(script.downloadUrl).then((code: string | null) => {
                if (code !== null && code.trim() !== '') {
                    const parsed = parseUserScriptMeta(code, script.downloadUrl);
                    if (parsed !== null) {
                        parsed.id = script.id;
                        parsed.enabled = script.enabled;
                        this.settings.saveScript(parsed);
                        this.persistScriptMeta(parsed);
                        fetchScriptRequires(parsed);
                        prefetchScriptResources(parsed);
                    }
                }
                finish();
            }).catch((error: BusinessError) => {
                console.error(`update script ${script.name} failed: ${error.message}`);
                finish();
            });
        }
    }
    private toast(message: string): void {
        this.getUIContext().getPromptAction().showToast({ message: message, duration: TOAST_SHORT });
    }
    rerender() {
        this.updateDirtyElements();
    }
}
class ScriptDownloadOverlay extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.onClose = "onClose" in params ? params.onClose : () => { };
        this.onConfirm = "onConfirm" in params ? params.onConfirm : (url: string) => { };
        this.url = '';
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.onClose = "onClose" in params ? params.onClose : () => { };
        this.onConfirm = "onConfirm" in params ? params.onConfirm : (url: string) => { };
        this.url = '';
    }
    @Event
    onClose: () => void;
    @Event
    onConfirm: (url: string) => void;
    @Local
    url: string;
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
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777612, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            TextInput.create({ text: this.url, placeholder: { "id": 16777339, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            TextInput.height(40);
            TextInput.fontSize(14);
            TextInput.backgroundColor({ "id": 16777931, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.placeholderColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.caretColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.onChange((value: string) => {
                this.url = value;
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
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/UserScriptsPage.ets", line: 810, col: 11 });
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
                    let componentCall = new UiaDialogButton(this, { label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, onAction: () => {
                            const url = this.url.trim();
                            if (url === '') {
                                this.onClose();
                                return;
                            }
                            this.onConfirm(url);
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/UserScriptsPage.ets", line: 813, col: 11 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                const url = this.url.trim();
                                if (url === '') {
                                    this.onClose();
                                    return;
                                }
                                this.onConfirm(url);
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
    rerender() {
        this.updateDirtyElements();
    }
}
// sa/o.java：脚本编辑器 1:1（标题 a3 编辑 / ba 添加脚本；工具动作 k9 帮助 + ap 保存；
// 正文 = 等宽代码编辑器（提示 sl「代码 (JavaScript)」）；新建脚本使用默认模板（X1:304，
// 作用网址替换 @match、namespace 追加 6 位随机后缀 g6.p.b(6)）；
// 保存解析失败 → yh/mz 询问添加默认 Metadata 块（e3：在正文开头插入）；未保存关闭 → g6/nt
// 确认（sa 保存并退出 / i9 退出）；帮助弹窗 u3 HTML + m_ 了解更多（Tampermonkey 文档）
const SCRIPT_TEMPLATE: string = '// ==UserScript==\n// @name         New Userscript\n' +
    '// @namespace    https://uiayoo.com/\n// @version      0.1\n' +
    '// @description  try to take over the world!\n// @author       You\n' +
    '// @run-at       document-end\n// @match        https://*/*\n// @grant        none\n' +
    '// ==/UserScript==\n\n(function() {\n    \'use strict\';\n\n    // Your code here...\n})();';
// sa/o.e3：解析失败时插入正文开头的默认 Metadata 块（与原版逐字一致）
const META_BLOCK_TEMPLATE: string = '// ==UserScript==\n// @name         New Userscript\n' +
    '// @namespace    https://uiayoo.com/\n// @version      0.1\n' +
    '// @description  try to take over the world!\n// @author       You\n' +
    '// @run-at       document-end\n// @match        https://*/*\n// @grant        none\n// ==/UserScript==\n\n';
// sa/o 帮助弹窗正文（x7.u.u3，Html.fromHtml 富文本）
const HELP_HTML: string = '<b>Metadata 块</b><br /> Metadata 必须使用如下格式:<br /> <tt> // ==UserScript==' +
    '<br /> // @key value<br /> // ==/UserScript== </tt> <br /><br /> <b><tt>@name</tt></b>：脚本名称。 ' +
    '<br /><br /> <b><tt>@namespace</tt></b>：<tt>@namespace</tt> 和 <tt>@name</tt> 是脚本的唯一 ID。 ' +
    '<br /><br /> <b><tt>@match/@exclude-match</tt></b>：定义了脚本的作用域。推荐使用 <tt>@match</tt> 而不是 ' +
    '<tt>@include</tt>。 <br /><br /> <b><tt>@include/@exclude</tt></b>：旧版本中定义作用域的方式。 ' +
    '<br /><br /> <b><tt>@noframes</tt></b>：仅在顶层页面运行脚本，不在 frame 或 iframe 中运行。此标记无需填写值。 ' +
    '<br /><br /> <b><tt>@version</tt></b>：脚本版本。 <br /><br /> <b><tt>@description</tt></b>：脚本描述。 ' +
    '<br /><br /> <b><tt>@author</tt></b>：脚本作者。 <br /><br /> <b><tt>@require</tt></b>：脚本的前置依赖，' +
    '例如： <br /><tt>// @require https://my.cdn.com/jquery.js</tt>。 <br /><br /> <b><tt>@run-at</tt></b>：' +
    '脚本的运行时机。 <tt>document-start</tt> 用于在页面 DOM 加载前注入脚本， <tt>document-end</tt> 用于在页面 ' +
    'DOM 加载完成后注入脚本， <tt>document-idle</tt> 用于在页面空闲后注入脚本。 <br /><br /> <b><tt>@grant</tt>' +
    '</b>：定义脚本所使用和应被授权的特殊 GM_* API。<br /> <br /><br /> <b><tt>@downloadURL</tt></b>：脚本的' +
    '下载地址。 <br /><br /> <b><tt>@supportURL</tt></b>：脚本的支持地址。 <br /><br /> <b><tt>@homepageURL' +
    '</tt></b>：脚本的主页。 <br /><br /> <b>GM_* API</b><br /> <tt>GM_*</tt> 是一组 Uia 提供的特殊 API 集合。' +
    '当前支持的特殊 API 包括：<br/> <tt>GM_getValue/GM_setValue/GM_deleteValue/GM_listValues/' +
    'GM_getResourceText/GM_getResourceURL/GM_addElement/GM_addStyle/GM_setClipboard/GM_xmlhttpRequest/' +
    'GM_download/GM_registerMenuCommand/GM_unregisterMenuCommand</tt>. <br /><br /> <b>匹配</b><br /> ' +
    '<tt>@match</tt> 定义了脚本生效的作用域。 <tt>@exclude-match</tt> 定义了脚本不应生效的作用域，' +
    '类似 <tt>@exclude</tt>。 <br /><br /> 例如:<br /> <tt> // @match https://www.google.com/something ' +
    '<br /> // @match https://www.google.com/any/* <br /> // @exclude-match ' +
    'https://www.google.com/any/not_me </tt> <br /><br />';
// g6.p.b(6)：6 位随机小写字母数字（namespace 后缀）
function randomToken(length: number): string {
    const chars = 'abcdefghijklmnopqrstuvwxyz0123456789';
    let result = '';
    for (let i = 0; i < length; i++) {
        result += chars.charAt(Math.floor(Math.random() * chars.length));
    }
    return result;
}
// sa/o.X1:304：新建脚本默认模板——作用网址 i6.i0.s 有效时替换 @match；namespace 追加 6 位随机后缀
function newScriptTemplate(url: string): string {
    const validUrl = url.startsWith('http://') || url.startsWith('https://');
    let template = validUrl ? SCRIPT_TEMPLATE.replace('https://*/*', url) : SCRIPT_TEMPLATE;
    return template.replace('https://uiayoo.com/', 'https://uiayoo.com/' + randomToken(6));
}
export class ScriptEditOverlay extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.initParam("script", (params && "script" in params) ? params.script : null);
        this.initParam("initUrl", (params && "initUrl" in params) ? params.initUrl : '');
        this.onClose = "onClose" in params ? params.onClose : () => { };
        this.onSaved = "onSaved" in params ? params.onSaved : () => { };
        this.onDirtyChange = "onDirtyChange" in params ? params.onDirtyChange : (dirty: boolean) => { };
        this.initParam("saveRequest", (params && "saveRequest" in params) ? params.saveRequest : 0);
        this.initParam("helpRequest", (params && "helpRequest" in params) ? params.helpRequest : 0);
        this.code = '';
        this.helpShow = false;
        this.codeController = new TextAreaController();
        this.initialCode = '';
        this.settings = AppSettings.getInstance();
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.resetParam("script", (params && "script" in params) ? params.script : null);
        this.resetParam("initUrl", (params && "initUrl" in params) ? params.initUrl : '');
        this.onClose = "onClose" in params ? params.onClose : () => { };
        this.onSaved = "onSaved" in params ? params.onSaved : () => { };
        this.onDirtyChange = "onDirtyChange" in params ? params.onDirtyChange : (dirty: boolean) => { };
        this.resetParam("saveRequest", (params && "saveRequest" in params) ? params.saveRequest : 0);
        this.resetParam("helpRequest", (params && "helpRequest" in params) ? params.helpRequest : 0);
        this.code = '';
        this.helpShow = false;
        this.resetMonitorsOnReuse();
    }
    @Param
    readonly script: UserScriptRec | null;
    @Param
    readonly initUrl: string;
    @Event
    onClose: () => void;
    @Event
    onSaved: () => void;
    @Event
    onDirtyChange: (dirty: boolean) => void;
    @Param
    readonly saveRequest: number;
    @Param
    readonly helpRequest: number;
    @Local
    code: string;
    @Local
    helpShow: boolean;
    private codeController: TextAreaController;
    private initialCode: string;
    private settings: AppSettings;
    aboutToAppear(): void {
        if (this.script !== null) {
            this.code = this.script.code;
        }
        else {
            this.code = newScriptTemplate(this.initUrl);
        }
        this.initialCode = this.code;
        this.onDirtyChange(false);
    }
    @Monitor('saveRequest')
    onSaveRequestChanged(): void {
        this.save();
    }
    @Monitor('helpRequest')
    onHelpRequestChanged(): void {
        this.helpShow = true;
    }
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.height('100%');
        }, Column);
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/UserScriptsPage.ets", line: 934, col: 7 });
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
            TextArea.create({ text: { value: this.code, changeEvent: newValue => { this.code = newValue; } }, placeholder: { "id": 16777668, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, controller: this.codeController });
            TextArea.layoutWeight(1);
            TextArea.width('100%');
            TextArea.fontSize(13);
            TextArea.fontFamily('monospace');
            TextArea.backgroundColor(Color.Transparent);
            TextArea.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextArea.placeholderColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextArea.caretColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextArea.padding({ left: 16, right: 16, top: 12, bottom: 12 });
            TextArea.onChange((value: string) => {
                this.code = value;
                this.onDirtyChange(value !== this.initialCode);
            });
        }, TextArea);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.helpShow) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.helpDialog.bind(this)();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        Column.pop();
    }
    // sa/o.a：帮助弹窗（标题 k9 帮助，正文 u3 富文本，OK 关闭，m_ 了解更多打开 Tampermonkey 文档）
    helpDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.height('100%');
            Column.justifyContent(FlexAlign.Center);
            Column.backgroundColor('rgba(0,0,0,0.4)');
            Column.onClick(() => {
                this.helpShow = false;
            });
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create({ space: 12 });
            Column.width('100%');
            Column.padding(20);
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777603, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Scroll.create();
            Scroll.align(Alignment.Top);
            Scroll.scrollBar(BarState.Auto);
        }, Scroll);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            RichText.create(HELP_HTML);
            RichText.width('100%');
            RichText.height(360);
        }, RichText);
        Scroll.pop();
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
                    let componentCall = new UiaDialogButton(this, { label: { "id": 16777619, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, onAction: () => {
                            // z8.b0.P：浏览器内打开 Tampermonkey 文档
                            TabStore.getInstance().newTabAt('https://www.tampermonkey.net/documentation.php', false);
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/UserScriptsPage.ets", line: 975, col: 11 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777619, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                // z8.b0.P：浏览器内打开 Tampermonkey 文档
                                TabStore.getInstance().newTabAt('https://www.tampermonkey.net/documentation.php', false);
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        label: { "id": 16777619, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                    });
                }
            }, { name: "UiaDialogButton" });
        }
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new UiaDialogButton(this, { label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, onAction: () => {
                            this.helpShow = false;
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/UserScriptsPage.ets", line: 979, col: 11 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                this.helpShow = false;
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
    // sa/o.s3：未保存判定（空内容或与初始内容一致视为未改动）
    private unchanged(): boolean {
        return this.code === '' || this.code === this.initialCode;
    }
    // sa/o.u3：关闭路径——未改动直接关闭，否则 g6/nt 确认（sa 保存并退出 / i9 退出）
    // sa/o.w3/v3：保存——未改动直接关闭；解析失败 → yh/mz 询问添加默认 Metadata 块；
    // 成功 → d3/b3 持久化后关闭
    private save(): void {
        if (this.unchanged()) {
            this.onClose();
            return;
        }
        // sa/o.v3:245：基址取既有脚本的下载地址（新脚本为空）
        const baseUrl = this.script !== null ? this.script.downloadUrl : '';
        const parsed = parseUserScriptMeta(this.code, baseUrl);
        if (parsed === null) {
            showViaConfirm(this.getUIContext(), {
                title: { "id": 16777706, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                message: { "id": 16777622, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                primaryButton: {
                    value: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                    action: () => {
                    }
                },
                secondaryButton: {
                    value: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                    action: () => {
                        // sa/o.e3：在正文开头插入默认 Metadata 块
                        this.code = META_BLOCK_TEMPLATE + this.code;
                        this.onDirtyChange(this.code !== this.initialCode);
                    }
                }
            });
            return;
        }
        this.persistParsed(parsed);
    }
    // sa/o.d3/b3：更新保留原启用位（aVar.g(cVar.j())），新脚本默认启用；保存后关闭
    private persistParsed(parsed: UserScriptRec): void {
        if (this.script !== null) {
            parsed.id = this.script.id;
            parsed.enabled = this.script.enabled;
        }
        else {
            parsed.id = Date.now();
            parsed.enabled = true;
        }
        this.settings.saveScript(parsed);
        this.persistScriptMeta(parsed);
        fetchScriptRequires(parsed);
        // p5.a.J：@resource 依赖预取
        prefetchScriptResources(parsed);
        this.initialCode = this.code;
        this.onDirtyChange(false);
        this.onSaved();
    }
    // p5 scripts 表扩展列旁路持久化（metaStoreSaveScript 同步刷新 last_updated_at）
    private persistScriptMeta(script: UserScriptRec): void {
        const context = this.getUIContext().getHostContext();
        if (context === undefined) {
            return;
        }
        preferences.getPreferences(context, META_STORE_NAME).then((store: preferences.Preferences) => {
            metaStoreSaveScript(store, script);
        }).catch((error: BusinessError) => {
            console.error(`save script meta failed: ${error.message}`);
        });
    }
    public updateStateVars(params) {
        if (params === undefined) {
            return;
        }
        if ("script" in params) {
            this.updateParam("script", params.script);
        }
        if ("initUrl" in params) {
            this.updateParam("initUrl", params.initUrl);
        }
        if ("saveRequest" in params) {
            this.updateParam("saveRequest", params.saveRequest);
        }
        if ("helpRequest" in params) {
            this.updateParam("helpRequest", params.helpRequest);
        }
    }
    rerender() {
        this.updateDirtyElements();
    }
}
export function UserScriptsPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new UserScriptsPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/UserScriptsPage.ets", line: 1074, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "UserScriptsPage" });
    }
}
(function () {
    if (typeof NavigationBuilderRegister === "function") {
        NavigationBuilderRegister("userScripts", wrapBuilder(UserScriptsPageBuilder));
    }
})();
