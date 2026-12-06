if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { TOAST_SHORT } from "@normalized:N&&&entry/src/main/ets/common/ToastDuration&";
import { ClosedTabsStore } from "@normalized:N&&&entry/src/main/ets/common/ClosedTabsStore&";
import type { ClosedTabEntry } from "@normalized:N&&&entry/src/main/ets/common/ClosedTabsStore&";
import { UiaDialogButton } from "@normalized:N&&&entry/src/main/ets/components/UiaDialogButton&";
import { TabStore } from "@normalized:N&&&entry/src/main/ets/common/TabStore&";
import { UiaIcon } from "@normalized:N&&&entry/src/main/ets/components/UiaIcon&";
import { UiInsets } from "@normalized:N&&&entry/src/main/ets/common/Immersive&";
import { buildNavSlide } from "@normalized:N&&&entry/src/main/ets/view/PageTransitions&";
import { SettingsEdgeBackTracker } from "@normalized:N&&&entry/src/main/ets/common/SettingsEdgeBack&";
import { VIEW_DRAG_CURVE } from "@normalized:N&&&entry/src/main/ets/common/SwipeBackGesture&";
import type { BusinessError } from "@ohos:base";
import pasteboard from "@ohos:pasteboard";
import type common from "@ohos:app.ability.common";
import systemShare from "@hms:collaboration.systemShare";
import utd from "@ohos:data.uniformTypeDescriptor";
export class ClosedTabsPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.tabStore = TabStore.getInstance();
        this.store = ClosedTabsStore.getInstance();
        this.insets = UiInsets.getInstance();
        this.navPathStack = new NavPathStack();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.slideOffset = '0';
        this.items = [];
        this.query = '';
        this.menuRowId = '';
        this.showClearConfirm = false;
        this.faviconFailed = {};
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.slideOffset = '0';
        this.items = [];
        this.query = '';
        this.menuRowId = '';
        this.showClearConfirm = false;
        this.faviconFailed = {};
    }
    private tabStore: TabStore;
    private store: ClosedTabsStore;
    private insets: UiInsets;
    private navPathStack: NavPathStack;
    // 滑动返回（原版 x.a0(fragment, view, U2(), W2()) 给每个 Fragment 包的 d0 容器）
    private settingsEdgeBackTracker: SettingsEdgeBackTracker;
    // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
    @Local
    slideOffset: string;
    @Local
    items: ClosedTabEntry[];
    @Local
    query: string;
    @Local
    menuRowId: string;
    // 清空确认（q3：标题「清空」+ 正文「你确定继续吗？」）
    @Local
    showClearConfirm: boolean;
    @Local
    faviconFailed: Record<string, boolean>;
    aboutToAppear(): void {
        this.store.ensureInit().then(() => {
            this.reload();
        }).catch((error: BusinessError) => {
            console.error(`closed tabs init failed: ${error.message}`);
        });
    }
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            NavDestination.create(() => {
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Stack.create();
                    Stack.width('100%');
                    Stack.height('100%');
                }, Stack);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Column.create();
                    Column.width('100%');
                    Column.height('100%');
                    Column.backgroundColor({ "id": 16777921, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                }, Column);
                this.HeaderBar.bind(this)();
                this.SearchField.bind(this)();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    If.create();
                    if (this.items.length === 0) {
                        this.ifElseBranchUpdateFunction(0, () => {
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                // 原版 setEmpty：空态仅空视图（r3.b 无文案）
                                Column.create();
                                // 原版 setEmpty：空态仅空视图（r3.b 无文案）
                                Column.width('100%');
                                // 原版 setEmpty：空态仅空视图（r3.b 无文案）
                                Column.layoutWeight(1);
                            }, Column);
                            // 原版 setEmpty：空态仅空视图（r3.b 无文案）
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
                                    const item = _item;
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
                                            this.ItemRow.bind(this)(item);
                                            ListItem.pop();
                                        };
                                        this.observeComponentCreation2(itemCreation2, ListItem);
                                        ListItem.pop();
                                    }
                                };
                                this.forEachUpdateFunction(elmtId, this.items, forEachItemGenFunction, (item: ClosedTabEntry) => item.id, false, false);
                            }, ForEach);
                            ForEach.pop();
                            List.pop();
                        });
                    }
                }, If);
                If.pop();
                this.BottomBar.bind(this)();
                Column.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    If.create();
                    if (this.showClearConfirm) {
                        this.ifElseBranchUpdateFunction(0, () => {
                            this.ClearConfirmOverlay.bind(this)();
                        });
                    }
                    else {
                        this.ifElseBranchUpdateFunction(1, () => {
                        });
                    }
                }, If);
                If.pop();
                Stack.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/ClosedTabsPage" });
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
            NavDestination.padding({ top: this.insets.top });
            NavDestination.backgroundColor({ "id": 16777921, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            NavDestination.translate({ x: this.slideOffset });
            NavDestination.customTransition((operation: NavigationOperation, isEnter: boolean): Array<NavDestinationTransition> | undefined => {
                return buildNavSlide(operation, isEnter, (value: string): void => {
                    this.slideOffset = value;
                });
            });
            NavDestination.onReady((ctx: NavDestinationContext) => {
                this.navPathStack = ctx.pathStack;
            });
        }, NavDestination);
        NavDestination.pop();
    }
    HeaderBar(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.height(43);
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Stack.create({ alignContent: Alignment.Center });
            Stack.width(44);
            Stack.height(43);
            Stack.onClick(() => {
                this.navPathStack.pop();
            });
        }, Stack);
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new UiaIcon(this, { icon: { "id": 16777974, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 22, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/ClosedTabsPage.ets", line: 137, col: 9 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            icon: { "id": 16777974, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            iconSize: 22,
                            iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        icon: { "id": 16777974, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 22, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                    });
                }
            }, { name: "UiaIcon" });
        }
        Stack.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777661, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(15);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.layoutWeight(1);
            Text.padding({ left: 10, right: 10, top: 10, bottom: 10 });
            Text.maxLines(1);
            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
        }, Text);
        Text.pop();
        Row.pop();
    }
    SearchField(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            TextInput.create({ placeholder: { "id": 16777804, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            TextInput.height(33);
            TextInput.fontSize(14);
            TextInput.placeholderFont({ size: 14 });
            TextInput.placeholderColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.caretColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.backgroundColor({ "id": 16777931, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.borderRadius(17);
            TextInput.margin({ left: 12, right: 12, top: 5, bottom: 5 });
            TextInput.onChange((value: string) => {
                this.query = value;
                this.reload();
            });
        }, TextInput);
    }
    ItemRow(item: ClosedTabEntry, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create({ space: 12 });
            Row.width('100%');
            Row.height(56);
            Row.padding({ left: 16, right: 16 });
            Row.onClick(() => {
                this.restoreEntry(item, false);
            });
            Row.bindPopup(this.menuRowId === item.id, {
                builder: (): void => {
                    this.RowMenu(item);
                },
                placement: Placement.Top,
                popupColor: Color.Transparent,
                enableArrow: false,
                autoCancel: true,
                onStateChange: (e: PopupStateChangeParam) => {
                    if (!e.isVisible) {
                        this.menuRowId = '';
                    }
                }
            });
            globalThis.Gesture.create(GesturePriority.Low);
            LongPressGesture.create({ repeat: false, duration: 500 });
            LongPressGesture.onAction(() => {
                this.menuRowId = item.id;
            });
            LongPressGesture.pop();
            globalThis.Gesture.pop();
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.justifyContent(FlexAlign.Center);
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.faviconFailed[item.id] === true) {
                this.ifElseBranchUpdateFunction(0, () => {
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new UiaIcon(this, { icon: { "id": 16778024, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 22, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/ClosedTabsPage.ets", line: 179, col: 11 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        icon: { "id": 16778024, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                        iconSize: 22,
                                        iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                    icon: { "id": 16778024, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 22, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                });
                            }
                        }, { name: "UiaIcon" });
                    }
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Image.create(this.faviconUrl(item.url));
                        Image.width(22);
                        Image.height(22);
                        Image.objectFit(ImageFit.Contain);
                        Image.onError(() => {
                            this.faviconFailed[item.id] = true;
                        });
                    }, Image);
                });
            }
        }, If);
        If.pop();
        Column.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create({ space: 2 });
            Column.layoutWeight(1);
            Column.alignItems(HorizontalAlign.Start);
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(item.title !== '' ? item.title : item.url);
            Text.fontSize(15);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(this.hostOf(item.url));
            Text.fontSize(12);
            Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
        }, Text);
        Text.pop();
        Column.pop();
        Row.pop();
    }
    // 长按菜单（ic.e3：[后台打开 af/新标签打开 ag/删除 x/复制链接 s/分享 at]）
    RowMenu(item: ClosedTabEntry, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width(200);
            Column.padding({ top: 8, bottom: 8 });
            Column.backgroundColor({ "id": 16777911, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
        }, Column);
        this.MenuItem.bind(this)('后台打开', (): void => {
            this.restoreEntry(item, true);
        });
        this.MenuItem.bind(this)('新标签打开', (): void => {
            this.restoreEntry(item, false);
        });
        this.MenuItem.bind(this)('删除', (): void => {
            this.store.removeByIds([item.id]);
            this.reload();
        });
        this.MenuItem.bind(this)('复制链接', (): void => {
            try {
                pasteboard.getSystemPasteboard().setData(pasteboard.createData(pasteboard.MIMETYPE_TEXT_PLAIN, item.url));
                this.toastMsg('已复制链接');
            }
            catch (error) {
                console.error('copy link failed');
            }
        });
        this.MenuItem.bind(this)('分享', (): void => {
            this.shareUrl(item.url);
        });
        Column.pop();
    }
    MenuItem(label: string, action: () => void, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(label);
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.width('100%');
            Text.padding({ left: 16, right: 16, top: 12, bottom: 12 });
            Text.maxLines(1);
            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
            Text.textAlign(TextAlign.Start);
            Text.onClick(() => {
                this.menuRowId = '';
                action();
            });
        }, Text);
        Text.pop();
    }
    // ===== 底栏（ic.Z2：左 [更多 nu]，右 [清空 y] 强调色、空态禁用）=====
    BottomBar(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.padding({ bottom: this.insets.bottom });
            Column.backgroundColor({ "id": 16777931, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Divider.create();
            Divider.strokeWidth(2);
            Divider.color({ "id": 16777892, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        }, Divider);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.height(44);
        }, Row);
        this.BarButton.bind(this)('更多', false, (): void => {
            // 原版 P0 → hb.e7「标签页设置」页（路由 'closedTabsMore' 需主控登记）
            this.navPathStack.pushPathByName('closedTabsMore', '', true);
        }, false);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Blank.create();
        }, Blank);
        Blank.pop();
        this.BarButton.bind(this)('清空', this.items.length === 0, (): void => {
            this.showClearConfirm = true;
        }, true);
        Row.pop();
        Column.pop();
    }
    BarButton(label: string, disabled: boolean, action: () => void, accent: boolean, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(label);
            Text.fontSize(15);
            Text.fontColor(disabled ? { "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : (accent ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }));
            Text.opacity(disabled ? 0.5 : 1);
            Text.padding({ left: 16, right: 16, top: 10, bottom: 10 });
            Text.maxLines(1);
            Text.textAlign(TextAlign.Center);
            Text.onClick(() => {
                if (disabled) {
                    return;
                }
                action();
            });
        }, Text);
        Text.pop();
    }
    // 清空确认（ic.q3：g6.n.e(清空, 你确定继续吗？)）
    ClearConfirmOverlay(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.height('100%');
            Column.justifyContent(FlexAlign.Center);
            Column.backgroundColor('rgba(0,0,0,0.4)');
            Column.onClick(() => {
                this.showClearConfirm = false;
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
            Text.create({ "id": 16777701, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777785, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        }, Text);
        Text.pop();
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
                            this.showClearConfirm = false;
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/ClosedTabsPage.ets", line: 340, col: 11 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                this.showClearConfirm = false;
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
                            this.showClearConfirm = false;
                            this.store.clear();
                            this.reload();
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/ClosedTabsPage.ets", line: 343, col: 11 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                this.showClearConfirm = false;
                                this.store.clear();
                                this.reload();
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
    // 恢复条目（ic.l3 pos0/1：后台=toast pc 留在本页；前台=返回主界面）
    private restoreEntry(item: ClosedTabEntry, background: boolean): void {
        this.tabStore.newTabAt(item.url, background);
        this.store.removeByIds([item.id]);
        if (background) {
            this.toastMsg('已在后台打开');
            this.reload();
            return;
        }
        this.navPathStack.pop();
    }
    private hostOf(url: string): string {
        const withoutScheme = url.replace(/^https?:\/\//, '');
        const slash = withoutScheme.indexOf('/');
        return slash < 0 ? withoutScheme : withoutScheme.substring(0, slash);
    }
    private faviconUrl(url: string): string {
        const host = this.hostOf(url);
        if (host === '') {
            return '';
        }
        return `https://${host}/favicon.ico`;
    }
    private shareUrl(url: string): void {
        const context = this.getUIContext().getHostContext();
        if (context === undefined) {
            return;
        }
        const shareData: systemShare.SharedData = new systemShare.SharedData({
            utd: utd.UniformDataType.PLAIN_TEXT,
            content: url
        });
        const controller: systemShare.ShareController = new systemShare.ShareController(shareData);
        controller.show(context as common.UIAbilityContext, {
            selectionMode: systemShare.SelectionMode.SINGLE,
            previewMode: systemShare.SharePreviewMode.DETAIL
        }).catch(() => {
            console.error('share closed tab url failed');
        });
    }
    private toastMsg(message: string): void {
        this.getUIContext().getPromptAction().showToast({ message: message, duration: TOAST_SHORT });
    }
    // 时间倒序（ic.w3 Collections.sort desc）+ 搜索过滤（ic.v3：b(query, 1024)）
    private reload(): void {
        this.items = this.store.search(this.query, 1024);
    }
    rerender() {
        this.updateDirtyElements();
    }
}
export function ClosedTabsPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new ClosedTabsPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/ClosedTabsPage.ets", line: 422, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "ClosedTabsPage" });
    }
}
(function () {
    if (typeof NavigationBuilderRegister === "function") {
        NavigationBuilderRegister("closedTabs", wrapBuilder(ClosedTabsPageBuilder));
    }
})();
