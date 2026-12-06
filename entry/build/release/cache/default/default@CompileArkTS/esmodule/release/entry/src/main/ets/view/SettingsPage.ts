if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { SettingNavRow } from "@normalized:N&&&entry/src/main/ets/components/SettingRows&";
import { AppBar, AppBarSpacer } from "@normalized:N&&&entry/src/main/ets/components/AppBar&";
import { buildNavSlide } from "@normalized:N&&&entry/src/main/ets/view/PageTransitions&";
import { SettingsEdgeBackTracker } from "@normalized:N&&&entry/src/main/ets/common/SettingsEdgeBack&";
import { VIEW_DRAG_CURVE } from "@normalized:N&&&entry/src/main/ets/common/SwipeBackGesture&";
import { searchSettingsEntries, resolveText } from "@normalized:N&&&entry/src/main/ets/common/SettingsSearchIndex&";
import type { SettingsIndexEntry } from "@normalized:N&&&entry/src/main/ets/common/SettingsSearchIndex&";
export class SettingsPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.settings = AppSettings.getInstance();
        this.navPathStack = new NavPathStack();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.lastTitleTap = 0;
        this.titleTapCount = 0;
        this.slideOffset = '0';
        this.searchKeyword = '';
        this.searchResults = [];
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.slideOffset = '0';
        this.searchKeyword = '';
        this.searchResults = [];
    }
    private settings: AppSettings;
    private navPathStack: NavPathStack;
    private settingsEdgeBackTracker: SettingsEdgeBackTracker;
    private lastTitleTap: number;
    private titleTapCount: number;
    // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
    @Local
    slideOffset: string;
    // 设置内搜索
    @Local
    searchKeyword: string;
    @Local
    searchResults: SettingsIndexEntry[];
    private bindAppBar(): void {
        AppBar.show({
            title: { "id": 16777813, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            onBack: () => {
                this.navPathStack.pop();
            },
            onTitle: () => {
                this.onTitleTap();
            }
        }, this);
    }
    // 原版 o6.h3：500ms 内连点 5 次标题切换 labflag 位1（实验入口）
    private onTitleTap(): void {
        const now = Date.now();
        if (now - this.lastTitleTap < 500) {
            this.titleTapCount++;
        }
        else {
            this.titleTapCount = 1;
        }
        this.lastTitleTap = now;
        if (this.titleTapCount === 5) {
            const flags = this.settings.labFlag;
            this.settings.setLabFlag((flags & 1) !== 0 ? (flags & ~1) : (flags | 1));
            this.titleTapCount = 0;
        }
    }
    // 面包屑展示（原版 TextUtils.join(" → ", 面包屑)）；无面包屑时退回 desc
    private crumbText(entry: SettingsIndexEntry): string {
        const context = this.getUIContext().getHostContext();
        if (context === undefined) {
            return '';
        }
        if (entry.crumbs.length === 0) {
            return entry.desc !== undefined ? resolveText(context, entry.desc) : '';
        }
        const parts: string[] = [];
        for (let i = 0; i < entry.crumbs.length; i++) {
            parts.push(resolveText(context, entry.crumbs[i]));
        }
        return parts.join(' → ');
    }
    private onSearchChange(value: string): void {
        this.searchKeyword = value;
        if (value.trim() === '') {
            this.searchResults = [];
            return;
        }
        const context = this.getUIContext().getHostContext();
        if (context === undefined) {
            this.searchResults = [];
            return;
        }
        this.searchResults = searchSettingsEntries(context, value);
    }
    private openEntry(entry: SettingsIndexEntry): void {
        // 跳转参数合并：既有 params（kind/section/syncMode）+ 本条目行定位 target
        let params = '';
        try {
            const obj: Record<string, string> = entry.params !== undefined && entry.params !== ''
                ? (JSON.parse(entry.params) as Record<string, string>) : {};
            obj.target = entry.targetId;
            params = JSON.stringify(obj);
        }
        catch (e) {
            params = '';
        }
        this.navPathStack.pushPathByName(entry.route, params, true);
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
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsPage.ets", line: 100, col: 9 });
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
                    // 顶部搜索框（原版设置页搜索条目入口，文案取 search：搜索/Search）
                    Row.create();
                    // 顶部搜索框（原版设置页搜索条目入口，文案取 search：搜索/Search）
                    Row.width('100%');
                    // 顶部搜索框（原版设置页搜索条目入口，文案取 search：搜索/Search）
                    Row.padding({ left: 16, right: 16, top: 8, bottom: 8 });
                }, Row);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    TextInput.create({ placeholder: { "id": 16777804, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, text: this.searchKeyword });
                    TextInput.width('100%');
                    TextInput.height(40);
                    TextInput.fontSize(14);
                    TextInput.backgroundColor({ "id": 16777931, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    TextInput.borderRadius(20);
                    TextInput.onChange((value: string) => {
                        this.onSearchChange(value);
                    });
                }, TextInput);
                // 顶部搜索框（原版设置页搜索条目入口，文案取 search：搜索/Search）
                Row.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Scroll.create();
                    Scroll.width('100%');
                    Scroll.layoutWeight(1);
                    Scroll.align(Alignment.Top);
                    Scroll.width('100%');
                    Scroll.height('100%');
                }, Scroll);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    If.create();
                    if (this.searchKeyword.trim() === '') {
                        this.ifElseBranchUpdateFunction(0, () => {
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Column.create();
                                Column.width('100%');
                            }, Column);
                            {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    if (isInitialRender) {
                                        let componentCall = new SettingNavRow(this, { rowLabel: { "id": 16777422, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, onTapRow: () => {
                                                this.navPathStack.pushPathByName('settingsGeneral', '', true);
                                            } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsPage.ets", line: 118, col: 15 });
                                        ViewV2.create(componentCall);
                                        let paramsLambda = () => {
                                            return {
                                                rowLabel: { "id": 16777422, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                                onTapRow: () => {
                                                    this.navPathStack.pushPathByName('settingsGeneral', '', true);
                                                }
                                            };
                                        };
                                        componentCall.paramsGenerator_ = paramsLambda;
                                    }
                                    else {
                                        this.updateStateVarsOfChildByElmtId(elmtId, {
                                            rowLabel: { "id": 16777422, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                        });
                                    }
                                }, { name: "SettingNavRow" });
                            }
                            {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    if (isInitialRender) {
                                        let componentCall = new SettingNavRow(this, { rowLabel: { "id": 16777350, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, onTapRow: () => {
                                                this.navPathStack.pushPathByName('settingsCustom', '', true);
                                            } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsPage.ets", line: 121, col: 15 });
                                        ViewV2.create(componentCall);
                                        let paramsLambda = () => {
                                            return {
                                                rowLabel: { "id": 16777350, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                                onTapRow: () => {
                                                    this.navPathStack.pushPathByName('settingsCustom', '', true);
                                                }
                                            };
                                        };
                                        componentCall.paramsGenerator_ = paramsLambda;
                                    }
                                    else {
                                        this.updateStateVarsOfChildByElmtId(elmtId, {
                                            rowLabel: { "id": 16777350, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                        });
                                    }
                                }, { name: "SettingNavRow" });
                            }
                            {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    if (isInitialRender) {
                                        let componentCall = new SettingNavRow(this, { rowLabel: { "id": 16777749, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, onTapRow: () => {
                                                this.navPathStack.pushPathByName('settingsPrivacy', '', true);
                                            } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsPage.ets", line: 124, col: 15 });
                                        ViewV2.create(componentCall);
                                        let paramsLambda = () => {
                                            return {
                                                rowLabel: { "id": 16777749, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                                onTapRow: () => {
                                                    this.navPathStack.pushPathByName('settingsPrivacy', '', true);
                                                }
                                            };
                                        };
                                        componentCall.paramsGenerator_ = paramsLambda;
                                    }
                                    else {
                                        this.updateStateVarsOfChildByElmtId(elmtId, {
                                            rowLabel: { "id": 16777749, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                        });
                                    }
                                }, { name: "SettingNavRow" });
                            }
                            {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    if (isInitialRender) {
                                        let componentCall = new SettingNavRow(this, { rowLabel: { "id": 16777230, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, onTapRow: () => {
                                                this.navPathStack.pushPathByName('settingsAdvanced', '', true);
                                            } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsPage.ets", line: 127, col: 15 });
                                        ViewV2.create(componentCall);
                                        let paramsLambda = () => {
                                            return {
                                                rowLabel: { "id": 16777230, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                                onTapRow: () => {
                                                    this.navPathStack.pushPathByName('settingsAdvanced', '', true);
                                                }
                                            };
                                        };
                                        componentCall.paramsGenerator_ = paramsLambda;
                                    }
                                    else {
                                        this.updateStateVarsOfChildByElmtId(elmtId, {
                                            rowLabel: { "id": 16777230, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                        });
                                    }
                                }, { name: "SettingNavRow" });
                            }
                            {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    if (isInitialRender) {
                                        let componentCall = new SettingNavRow(this, { rowLabel: { "id": 16777802, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, onTapRow: () => {
                                                this.navPathStack.pushPathByName('userScripts', '', true);
                                            } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsPage.ets", line: 130, col: 15 });
                                        ViewV2.create(componentCall);
                                        let paramsLambda = () => {
                                            return {
                                                rowLabel: { "id": 16777802, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                                onTapRow: () => {
                                                    this.navPathStack.pushPathByName('userScripts', '', true);
                                                }
                                            };
                                        };
                                        componentCall.paramsGenerator_ = paramsLambda;
                                    }
                                    else {
                                        this.updateStateVarsOfChildByElmtId(elmtId, {
                                            rowLabel: { "id": 16777802, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                        });
                                    }
                                }, { name: "SettingNavRow" });
                            }
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                If.create();
                                if (this.settings.isLabEntryVisible()) {
                                    this.ifElseBranchUpdateFunction(0, () => {
                                        {
                                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                                if (isInitialRender) {
                                                    let componentCall = new SettingNavRow(this, { rowLabel: { "id": 16777581, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, onTapRow: () => {
                                                            this.navPathStack.pushPathByName('settingsExperimental', '', true);
                                                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsPage.ets", line: 134, col: 17 });
                                                    ViewV2.create(componentCall);
                                                    let paramsLambda = () => {
                                                        return {
                                                            rowLabel: { "id": 16777581, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                                            onTapRow: () => {
                                                                this.navPathStack.pushPathByName('settingsExperimental', '', true);
                                                            }
                                                        };
                                                    };
                                                    componentCall.paramsGenerator_ = paramsLambda;
                                                }
                                                else {
                                                    this.updateStateVarsOfChildByElmtId(elmtId, {
                                                        rowLabel: { "id": 16777581, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                                    });
                                                }
                                            }, { name: "SettingNavRow" });
                                        }
                                    });
                                }
                                else {
                                    this.ifElseBranchUpdateFunction(1, () => {
                                    });
                                }
                            }, If);
                            If.pop();
                            {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    if (isInitialRender) {
                                        let componentCall = new SettingNavRow(this, { rowLabel: { "id": 16777222, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, onTapRow: () => {
                                                this.navPathStack.pushPathByName('settingsAbout', '', true);
                                            } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsPage.ets", line: 138, col: 15 });
                                        ViewV2.create(componentCall);
                                        let paramsLambda = () => {
                                            return {
                                                rowLabel: { "id": 16777222, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                                onTapRow: () => {
                                                    this.navPathStack.pushPathByName('settingsAbout', '', true);
                                                }
                                            };
                                        };
                                        componentCall.paramsGenerator_ = paramsLambda;
                                    }
                                    else {
                                        this.updateStateVarsOfChildByElmtId(elmtId, {
                                            rowLabel: { "id": 16777222, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                        });
                                    }
                                }, { name: "SettingNavRow" });
                            }
                            Column.pop();
                        });
                    }
                    else if (this.searchResults.length === 0) {
                        this.ifElseBranchUpdateFunction(1, () => {
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Column.create();
                                Column.width('100%');
                                Column.alignItems(HorizontalAlign.Center);
                            }, Column);
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                // 空态与原版列表空态一致（z8/r3）
                                Text.create('¯\\_(ツ)_/¯');
                                // 空态与原版列表空态一致（z8/r3）
                                Text.fontSize(15);
                                // 空态与原版列表空态一致（z8/r3）
                                Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                // 空态与原版列表空态一致（z8/r3）
                                Text.margin({ top: 32 });
                            }, Text);
                            // 空态与原版列表空态一致（z8/r3）
                            Text.pop();
                            Column.pop();
                        });
                    }
                    else {
                        this.ifElseBranchUpdateFunction(2, () => {
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Column.create();
                                Column.width('100%');
                            }, Column);
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                ForEach.create();
                                const forEachItemGenFunction = (_item, index: number) => {
                                    const entry = _item;
                                    {
                                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                                            if (isInitialRender) {
                                                let componentCall = new SettingNavRow(this, {
                                                    rowLabel: entry.label,
                                                    rowValue: this.crumbText(entry),
                                                    onTapRow: () => {
                                                        this.openEntry(entry);
                                                    }
                                                }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsPage.ets", line: 156, col: 17 });
                                                ViewV2.create(componentCall);
                                                let paramsLambda = () => {
                                                    return {
                                                        rowLabel: entry.label,
                                                        rowValue: this.crumbText(entry),
                                                        onTapRow: () => {
                                                            this.openEntry(entry);
                                                        }
                                                    };
                                                };
                                                componentCall.paramsGenerator_ = paramsLambda;
                                            }
                                            else {
                                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                                    rowLabel: entry.label,
                                                    rowValue: this.crumbText(entry)
                                                });
                                            }
                                        }, { name: "SettingNavRow" });
                                    }
                                };
                                this.forEachUpdateFunction(elmtId, this.searchResults, forEachItemGenFunction, (entry: SettingsIndexEntry, index: number) => `${entry.route}_${index}`, true, true);
                            }, ForEach);
                            ForEach.pop();
                            Column.pop();
                        });
                    }
                }, If);
                If.pop();
                Scroll.pop();
                Column.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/SettingsPage" });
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
                if (this.searchKeyword.trim() !== '') {
                    this.searchKeyword = '';
                    this.searchResults = [];
                    return true;
                }
                return false;
            });
        }, NavDestination);
        NavDestination.pop();
    }
    rerender() {
        this.updateDirtyElements();
    }
}
export function SettingsPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new SettingsPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsPage.ets", line: 244, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "SettingsPage" });
    }
}
(function () {
    if (typeof NavigationBuilderRegister === "function") {
        NavigationBuilderRegister("settings", wrapBuilder(SettingsPageBuilder));
    }
})();
