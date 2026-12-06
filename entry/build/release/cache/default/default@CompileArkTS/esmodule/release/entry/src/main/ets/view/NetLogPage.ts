if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { AppBar, AppBarSpacer } from "@normalized:N&&&entry/src/main/ets/components/AppBar&";
import type { NetworkLogEntry, TabItem } from '../common/Types';
import { TabStore } from "@normalized:N&&&entry/src/main/ets/common/TabStore&";
import { buildNavSlide } from "@normalized:N&&&entry/src/main/ets/view/PageTransitions&";
import { SettingsEdgeBackTracker } from "@normalized:N&&&entry/src/main/ets/common/SettingsEdgeBack&";
import { VIEW_DRAG_CURVE } from "@normalized:N&&&entry/src/main/ets/common/SwipeBackGesture&";
class NetLogSelectOption {
    value: string;
    constructor(value: string) {
        this.value = value;
    }
}
class NetLogFilterOption {
    label: string;
    value: string;
    constructor(label: string, value: string) {
        this.label = label;
        this.value = value;
    }
}
const NET_LOG_SELECT_OPTIONS: NetLogSelectOption[] = [
    new NetLogSelectOption('All'),
    new NetLogSelectOption('JS'),
    new NetLogSelectOption('CSS'),
    new NetLogSelectOption('Image'),
    new NetLogSelectOption('Blocked'),
    new NetLogSelectOption('Other')
];
const NET_LOG_FILTERS: NetLogFilterOption[] = [
    new NetLogFilterOption('All', ''),
    new NetLogFilterOption('JS', 'js'),
    new NetLogFilterOption('CSS', 'css'),
    new NetLogFilterOption('Image', 'ico|png|jpg|gif|jpeg|webp|svg|avif'),
    new NetLogFilterOption('Blocked', 'block'),
    new NetLogFilterOption('Other', '~js|css|ico|png|jpg|gif|jpeg|webp|svg|avif|block')
];
export class NetLogPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.navPathStack = new NavPathStack();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.tabStore = TabStore.getInstance();
        this.tab = this.tabStore.current();
        this.filterIndex = 0;
        this.slideOffset = '0';
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.tab = this.tabStore.current();
        this.filterIndex = 0;
        this.slideOffset = '0';
    }
    private navPathStack: NavPathStack;
    // 滑动返回（原版 x.a0(fragment, view, U2(), W2()) 给每个 Fragment 包的 d0 容器）
    private settingsEdgeBackTracker: SettingsEdgeBackTracker;
    private tabStore: TabStore;
    @Local
    tab: TabItem;
    @Local
    filterIndex: number;
    @Local
    slideOffset: string;
    private bindAppBar(): void {
        AppBar.show({
            title: { "id": 16777470, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            onBack: () => {
                this.navPathStack.pop();
            }
        }, this);
    }
    private isVisible(entry: NetworkLogEntry): boolean {
        const selected = NET_LOG_FILTERS[this.filterIndex];
        if (selected.value === '') {
            return true;
        }
        const inverted = selected.value.startsWith('~');
        const expression = inverted ? selected.value.substring(1) : selected.value;
        const rules = expression.split('|');
        let matched = false;
        const itemTitle = `${entry.blocked ? 'block' : 'load'}${entry.resourceType}`;
        for (let i = 0; i < rules.length; i++) {
            if (itemTitle.indexOf(rules[i]) >= 0) {
                matched = true;
                break;
            }
        }
        return inverted !== matched;
    }
    private formatTime(timestamp: number): string {
        const date = new Date(timestamp);
        const hours = String(date.getHours()).padStart(2, '0');
        const minutes = String(date.getMinutes()).padStart(2, '0');
        const seconds = String(date.getSeconds()).padStart(2, '0');
        return `${hours}:${minutes}:${seconds}`;
    }
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            NavDestination.create(() => {
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    // 原版 log.html：body{max-width:100%; width:600px; margin:auto} —— 600dp 定宽且**水平居中**。
                    // NavDestination 的直接子节点默认贴起始边，故外层 Column 撑满并居中，内层才是 600dp 内容块。
                    Column.create();
                    // 原版 log.html：body{max-width:100%; width:600px; margin:auto} —— 600dp 定宽且**水平居中**。
                    // NavDestination 的直接子节点默认贴起始边，故外层 Column 撑满并居中，内层才是 600dp 内容块。
                    Column.width('100%');
                    // 原版 log.html：body{max-width:100%; width:600px; margin:auto} —— 600dp 定宽且**水平居中**。
                    // NavDestination 的直接子节点默认贴起始边，故外层 Column 撑满并居中，内层才是 600dp 内容块。
                    Column.height('100%');
                    // 原版 log.html：body{max-width:100%; width:600px; margin:auto} —— 600dp 定宽且**水平居中**。
                    // NavDestination 的直接子节点默认贴起始边，故外层 Column 撑满并居中，内层才是 600dp 内容块。
                    Column.alignItems(HorizontalAlign.Center);
                }, Column);
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/NetLogPage.ets", line: 96, col: 9 });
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
                    Column.create();
                    Column.width('100%');
                    Column.layoutWeight(1);
                    Column.constraintSize({ maxWidth: 600 });
                }, Column);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    If.create();
                    if (this.tab.networkLogs.length > 0) {
                        this.ifElseBranchUpdateFunction(0, () => {
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                // 原版 #filter-box{padding:10px} #filter{border:1px solid <light/dark>;
                                // border-radius:2px;background:transparent;padding:5px;width:100%;font-size:15px;color}
                                // 下拉菜单选项需一并着色，否则深色模式下选项列表仍是系统白底黑字。
                                Select.create(NET_LOG_SELECT_OPTIONS);
                                // 原版 #filter-box{padding:10px} #filter{border:1px solid <light/dark>;
                                // border-radius:2px;background:transparent;padding:5px;width:100%;font-size:15px;color}
                                // 下拉菜单选项需一并着色，否则深色模式下选项列表仍是系统白底黑字。
                                Select.selected(this.filterIndex);
                                // 原版 #filter-box{padding:10px} #filter{border:1px solid <light/dark>;
                                // border-radius:2px;background:transparent;padding:5px;width:100%;font-size:15px;color}
                                // 下拉菜单选项需一并着色，否则深色模式下选项列表仍是系统白底黑字。
                                Select.font({ size: 15 });
                                // 原版 #filter-box{padding:10px} #filter{border:1px solid <light/dark>;
                                // border-radius:2px;background:transparent;padding:5px;width:100%;font-size:15px;color}
                                // 下拉菜单选项需一并着色，否则深色模式下选项列表仍是系统白底黑字。
                                Select.fontColor({ "id": 16777920, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                // 原版 #filter-box{padding:10px} #filter{border:1px solid <light/dark>;
                                // border-radius:2px;background:transparent;padding:5px;width:100%;font-size:15px;color}
                                // 下拉菜单选项需一并着色，否则深色模式下选项列表仍是系统白底黑字。
                                Select.selectedOptionFont({ size: 15 });
                                // 原版 #filter-box{padding:10px} #filter{border:1px solid <light/dark>;
                                // border-radius:2px;background:transparent;padding:5px;width:100%;font-size:15px;color}
                                // 下拉菜单选项需一并着色，否则深色模式下选项列表仍是系统白底黑字。
                                Select.selectedOptionFontColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                // 原版 #filter-box{padding:10px} #filter{border:1px solid <light/dark>;
                                // border-radius:2px;background:transparent;padding:5px;width:100%;font-size:15px;color}
                                // 下拉菜单选项需一并着色，否则深色模式下选项列表仍是系统白底黑字。
                                Select.selectedOptionBgColor({ "id": 16777889, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                // 原版 #filter-box{padding:10px} #filter{border:1px solid <light/dark>;
                                // border-radius:2px;background:transparent;padding:5px;width:100%;font-size:15px;color}
                                // 下拉菜单选项需一并着色，否则深色模式下选项列表仍是系统白底黑字。
                                Select.optionFont({ size: 15 });
                                // 原版 #filter-box{padding:10px} #filter{border:1px solid <light/dark>;
                                // border-radius:2px;background:transparent;padding:5px;width:100%;font-size:15px;color}
                                // 下拉菜单选项需一并着色，否则深色模式下选项列表仍是系统白底黑字。
                                Select.optionFontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                // 原版 #filter-box{padding:10px} #filter{border:1px solid <light/dark>;
                                // border-radius:2px;background:transparent;padding:5px;width:100%;font-size:15px;color}
                                // 下拉菜单选项需一并着色，否则深色模式下选项列表仍是系统白底黑字。
                                Select.optionBgColor({ "id": 16777911, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                // 原版 #filter-box{padding:10px} #filter{border:1px solid <light/dark>;
                                // border-radius:2px;background:transparent;padding:5px;width:100%;font-size:15px;color}
                                // 下拉菜单选项需一并着色，否则深色模式下选项列表仍是系统白底黑字。
                                Select.border({ width: 1, color: { "id": 16777915, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
                                // 原版 #filter-box{padding:10px} #filter{border:1px solid <light/dark>;
                                // border-radius:2px;background:transparent;padding:5px;width:100%;font-size:15px;color}
                                // 下拉菜单选项需一并着色，否则深色模式下选项列表仍是系统白底黑字。
                                Select.borderRadius(2);
                                // 原版 #filter-box{padding:10px} #filter{border:1px solid <light/dark>;
                                // border-radius:2px;background:transparent;padding:5px;width:100%;font-size:15px;color}
                                // 下拉菜单选项需一并着色，否则深色模式下选项列表仍是系统白底黑字。
                                Select.backgroundColor(Color.Transparent);
                                // 原版 #filter-box{padding:10px} #filter{border:1px solid <light/dark>;
                                // border-radius:2px;background:transparent;padding:5px;width:100%;font-size:15px;color}
                                // 下拉菜单选项需一并着色，否则深色模式下选项列表仍是系统白底黑字。
                                Select.width('100%');
                                // 原版 #filter-box{padding:10px} #filter{border:1px solid <light/dark>;
                                // border-radius:2px;background:transparent;padding:5px;width:100%;font-size:15px;color}
                                // 下拉菜单选项需一并着色，否则深色模式下选项列表仍是系统白底黑字。
                                Select.padding({ left: 10, right: 10, top: 10, bottom: 10 });
                                // 原版 #filter-box{padding:10px} #filter{border:1px solid <light/dark>;
                                // border-radius:2px;background:transparent;padding:5px;width:100%;font-size:15px;color}
                                // 下拉菜单选项需一并着色，否则深色模式下选项列表仍是系统白底黑字。
                                Select.onSelect((index: number, value?: string) => {
                                    this.filterIndex = index;
                                });
                            }, Select);
                            // 原版 #filter-box{padding:10px} #filter{border:1px solid <light/dark>;
                            // border-radius:2px;background:transparent;padding:5px;width:100%;font-size:15px;color}
                            // 下拉菜单选项需一并着色，否则深色模式下选项列表仍是系统白底黑字。
                            Select.pop();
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
                    if (this.tab.networkLogs.length === 0) {
                        this.ifElseBranchUpdateFunction(0, () => {
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Column.create();
                                Column.width('100%');
                                Column.layoutWeight(1);
                                Column.justifyContent(FlexAlign.Center);
                            }, Column);
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Text.create({ "id": 16777471, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                Text.fontSize(14);
                                Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                            }, Text);
                            Text.pop();
                            Column.pop();
                        });
                    }
                    else {
                        this.ifElseBranchUpdateFunction(1, () => {
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                List.create({ space: 0 });
                                List.width('100%');
                                List.layoutWeight(1);
                            }, List);
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                ForEach.create();
                                const forEachItemGenFunction = _item => {
                                    const entry = _item;
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        If.create();
                                        if (this.isVisible(entry)) {
                                            this.ifElseBranchUpdateFunction(0, () => {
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
                                                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                                                            Column.create({ space: 0 });
                                                            Column.width('100%');
                                                            Column.alignItems(HorizontalAlign.Start);
                                                            Column.padding(10);
                                                            Column.margin({ top: 12, bottom: 12 });
                                                            Column.opacity(entry.blocked ? 0.5 : 1);
                                                            Column.onClick(() => {
                                                                this.navPathStack.pop();
                                                                this.tabStore.navigate(entry.url);
                                                            });
                                                        }, Column);
                                                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                                                            Row.create({ space: 0 });
                                                            Row.width('100%');
                                                            Row.padding({ top: 4, bottom: 4 });
                                                        }, Row);
                                                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                                                            Text.create(this.formatTime(entry.timestamp));
                                                            Text.fontSize(15);
                                                            Text.fontColor({ "id": 16777919, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                                        }, Text);
                                                        Text.pop();
                                                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                                                            Text.create(entry.blocked ? 'block' : 'load');
                                                            Text.fontSize(12);
                                                            Text.fontColor({ "id": 16777917, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                                            Text.backgroundColor({ "id": 16777916, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                                            Text.padding({ left: 8, right: 8 });
                                                            Text.margin({ left: 4, right: 4 });
                                                        }, Text);
                                                        Text.pop();
                                                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                                                            If.create();
                                                            if (entry.resourceType !== '') {
                                                                this.ifElseBranchUpdateFunction(0, () => {
                                                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                                                        Text.create(entry.resourceType);
                                                                        Text.fontSize(12);
                                                                        Text.fontColor({ "id": 16777917, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                                                        Text.backgroundColor({ "id": 16777918, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                                                        Text.padding({ left: 8, right: 8 });
                                                                        Text.margin({ left: 4, right: 4 });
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
                                                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                                                            // 原版 .url{line-height:1.2em;max-height:4.8em;font-size:15px;word-break:break-all}
                                                            Text.create();
                                                            // 原版 .url{line-height:1.2em;max-height:4.8em;font-size:15px;word-break:break-all}
                                                            Text.fontSize(15);
                                                            // 原版 .url{line-height:1.2em;max-height:4.8em;font-size:15px;word-break:break-all}
                                                            Text.lineHeight(18);
                                                            // 原版 .url{line-height:1.2em;max-height:4.8em;font-size:15px;word-break:break-all}
                                                            Text.maxLines(4);
                                                            // 原版 .url{line-height:1.2em;max-height:4.8em;font-size:15px;word-break:break-all}
                                                            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                                                            // 原版 .url{line-height:1.2em;max-height:4.8em;font-size:15px;word-break:break-all}
                                                            Text.width('100%');
                                                            // 原版 .url{line-height:1.2em;max-height:4.8em;font-size:15px;word-break:break-all}
                                                            Text.wordBreak(WordBreak.BREAK_ALL);
                                                        }, Text);
                                                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                                                            Span.create(entry.urlHostPrefix);
                                                            Span.fontColor({ "id": 16777920, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                                        }, Span);
                                                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                                                            Span.create(entry.urlHost);
                                                            Span.fontColor({ "id": 16777920, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                                            Span.fontWeight(FontWeight.Bold);
                                                        }, Span);
                                                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                                                            Span.create(entry.urlHostSuffix);
                                                            Span.fontColor({ "id": 16777920, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                                        }, Span);
                                                        // 原版 .url{line-height:1.2em;max-height:4.8em;font-size:15px;word-break:break-all}
                                                        Text.pop();
                                                        Column.pop();
                                                        ListItem.pop();
                                                    };
                                                    this.observeComponentCreation2(itemCreation2, ListItem);
                                                    ListItem.pop();
                                                }
                                            });
                                        }
                                        else {
                                            this.ifElseBranchUpdateFunction(1, () => {
                                            });
                                        }
                                    }, If);
                                    If.pop();
                                };
                                this.forEachUpdateFunction(elmtId, this.tab.networkLogs.slice(Math.max(0, this.tab.networkLogs.length - 64)).reverse(), forEachItemGenFunction, (entry: NetworkLogEntry) => `${entry.id}-${entry.url}`, false, false);
                            }, ForEach);
                            ForEach.pop();
                            List.pop();
                        });
                    }
                }, If);
                If.pop();
                Column.pop();
                // 原版 log.html：body{max-width:100%; width:600px; margin:auto} —— 600dp 定宽且**水平居中**。
                // NavDestination 的直接子节点默认贴起始边，故外层 Column 撑满并居中，内层才是 600dp 内容块。
                Column.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/NetLogPage" });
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
            NavDestination.backgroundColor({ "id": 16777921, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            NavDestination.translate({ x: this.slideOffset });
            NavDestination.customTransition((operation: NavigationOperation, isEnter: boolean): Array<NavDestinationTransition> | undefined => {
                return buildNavSlide(operation, isEnter, (value: string): void => {
                    this.slideOffset = value;
                });
            });
            NavDestination.onReady((ctx: NavDestinationContext) => {
                this.navPathStack = ctx.pathStack;
                this.tab = this.tabStore.current();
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
export function NetLogPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new NetLogPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/NetLogPage.ets", line: 253, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "NetLogPage" });
    }
}
(function () {
    if (typeof NavigationBuilderRegister === "function") {
        NavigationBuilderRegister("netLog", wrapBuilder(NetLogPageBuilder));
    }
})();
