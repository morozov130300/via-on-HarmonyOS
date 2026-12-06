if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { TOAST_SHORT } from "@normalized:N&&&entry/src/main/ets/common/ToastDuration&";
import { showViaConfirm } from "@normalized:N&&&entry/src/main/ets/components/ViaConfirmDialog&";
import type { HistoryRec } from '../common/Types';
import { BrowserDb } from "@normalized:N&&&entry/src/main/ets/common/Database&";
import { TabStore } from "@normalized:N&&&entry/src/main/ets/common/TabStore&";
import { AppIcon } from "@normalized:N&&&entry/src/main/ets/components/AppIcon&";
import { UiaIcon } from "@normalized:N&&&entry/src/main/ets/components/UiaIcon&";
import { RecordBackController } from "@normalized:N&&&entry/src/main/ets/view/RecordTypes&";
import { UiInsets } from "@normalized:N&&&entry/src/main/ets/common/Immersive&";
import type { BusinessError } from "@ohos:base";
import pasteboard from "@ohos:pasteboard";
import type common from "@ohos:app.ability.common";
import systemShare from "@hms:collaboration.systemShare";
import utd from "@ohos:data.uniformTypeDescriptor";
// 原版 db/n.java 1:1 移植（历史页）：
// - 日期分组头（v8.b + v8.a）：今天(zo)/昨天(a1z)/同年「MM月dd日 EEE」/跨年「yyyy年MM月dd日 EEE」
// - 底栏 a0：普通态 [标签页(vt)|编辑(a3)、清空(y)]，多选态 [全选(ta)/取消全选(d_)、
//   删除(x)/删除(N)(fj)|完成(gm)]（n.C1/w3）
// - 清空 K0 → p3：无搜索词时弹分组清除菜单（Y2：过去一小时(m7)/今天(zo)/今天和昨天(zp)/
//   过去 7 天(m8)/所有时间(c1)，标题 fk 清除浏览历史，跳过 0 计数并倒序）；有搜索词时
//   确认删除全部所示（q3）
// - 长按菜单 b3 = [后台打开(af)/新标签打开(ag)/删除(x)/复制链接(s)/分享(at)]
// - 多选 + 拖选（n8.b 左缘拖选等价：选中态下纵向拖动扩展选择范围）+ 批量删除确认（fl/fm）
// 行模型（v8.b 分组：头/条目二态）
class HistoryRow {
    isHeader: boolean;
    header: string;
    item: HistoryRec | null;
    constructor(isHeader: boolean, header: string, item: HistoryRec | null) {
        this.isHeader = isHeader;
        this.header = header;
        this.item = item;
    }
}
// 分组清除项（bb.v.t：w.d(boundary, count) + 名称）
class ClearGroup {
    name: string;
    boundary: number;
    count: number;
    constructor(name: string, boundary: number, count: number) {
        this.name = name;
        this.boundary = boundary;
        this.count = count;
    }
}
export class HistoryPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.db = BrowserDb.getInstance();
        this.tabStore = TabStore.getInstance();
        this.initParam("backController", (params && "backController" in params) ? params.backController : new RecordBackController());
        this.onRequestPop = "onRequestPop" in params ? params.onRequestPop : () => { };
        this.items = [];
        this.rows = [];
        this.nextOffset = 0;
        this.loadingPage = false;
        this.hasMore = true;
        this.totalItemCount = 0;
        this.reloadGeneration = 0;
        this.searchTimer = -1;
        this.query = '';
        this.selecting = false;
        this.selectedIds = [];
        this.menuRowId = -1;
        this.clearMenuOpen = false;
        this.clearGroupsCache = [];
        this.faviconFailed = {};
        this.insets = UiInsets.getInstance();
        this.dragAnchorIndex = -1;
        this.dragTargetSelected = false;
        this.dragSnapshot = [];
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.resetParam("backController", (params && "backController" in params) ? params.backController : new RecordBackController());
        this.onRequestPop = "onRequestPop" in params ? params.onRequestPop : () => { };
        this.items = [];
        this.rows = [];
        this.query = '';
        this.selecting = false;
        this.selectedIds = [];
        this.menuRowId = -1;
        this.clearMenuOpen = false;
        this.clearGroupsCache = [];
        this.faviconFailed = {};
    }
    private db: BrowserDb;
    private tabStore: TabStore;
    // 容器页（RecordContainerPage）注入：返回拦截回调（原版 db.n.W()/l() 语义）
    //   true = 已消费返回（退出多选/清空搜索），容器不得 pop
    @Param
    readonly backController: RecordBackController;
    // 容器页注入：请求弹出整个容器页（原版容器 N0().e1() 的等价动作）
    @Event
    onRequestPop: () => void;
    @Local
    items: HistoryRec[];
    @Local
    rows: HistoryRow[];
    // 原版 db.v 每次初始/重置读取 120 条；搜索最多读取 1024 条。
    private static readonly PAGE_SIZE: number = 120;
    private static readonly SEARCH_LIMIT: number = 1024;
    private nextOffset: number;
    private loadingPage: boolean;
    private hasMore: boolean;
    private totalItemCount: number;
    private reloadGeneration: number;
    private searchTimer: number;
    // 原版历史页搜索框（sz 搜索历史同款交互）
    @Local
    query: string;
    // 多选（原版 b6.a + N0「编辑」）
    @Local
    selecting: boolean;
    @Local
    selectedIds: number[];
    // 长按行锚定（n.b3）
    @Local
    menuRowId: number;
    // 分组清除菜单（n.Y2）
    @Local
    clearMenuOpen: boolean;
    @Local
    clearGroupsCache: ClearGroup[];
    // favicon 加载失败回退
    @Local
    faviconFailed: Record<number, boolean>;
    private insets: UiInsets;
    aboutToAppear(): void {
        // 原版 db.n.W()（458-469）返回拦截顺序：多选退出 → 清空搜索 → 未消费
        this.backController.handlers.set(1, (): boolean => {
            if (this.selecting) {
                this.selecting = false;
                this.selectedIds = [];
                return true;
            }
            if (this.query.length > 0) {
                this.query = '';
                this.reload();
                return true;
            }
            return false;
        });
        this.reload();
    }
    aboutToDisappear(): void {
        if (this.searchTimer >= 0) {
            clearTimeout(this.searchTimer);
            this.searchTimer = -1;
        }
    }
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.height('100%');
            Column.backgroundColor({ "id": 16777921, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.query.length > 0 || this.items.length > 0) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        TextInput.create({ placeholder: { "id": 16777804, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
                        TextInput.height(33);
                        TextInput.fontSize(14);
                        TextInput.placeholderFont({ size: 14 });
                        TextInput.placeholderColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        TextInput.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        TextInput.caretColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        TextInput.backgroundColor(Color.Transparent);
                        TextInput.borderRadius(0);
                        TextInput.margin({ left: 12, right: 12, top: 5, bottom: 5 });
                        TextInput.onChange((value: string) => {
                            this.query = value;
                            if (this.searchTimer >= 0) {
                                clearTimeout(this.searchTimer);
                            }
                            this.searchTimer = setTimeout(() => {
                                this.searchTimer = -1;
                                this.reload();
                            }, 100);
                        });
                    }, TextInput);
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
            if (this.visibleItems().length === 0) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Column.create();
                        Column.width('100%');
                        Column.layoutWeight(1);
                        Column.justifyContent(FlexAlign.Center);
                    }, Column);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        // 原版 z8/r3.e：空态文本描述 hg「空空如也…」（empty_page_placeholder 同值）
                        Text.create({ "id": 16777397, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        // 原版 z8/r3.e：空态文本描述 hg「空空如也…」（empty_page_placeholder 同值）
                        Text.accessibilityText({ "id": 16777398, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        // 原版 z8/r3.e：空态文本描述 hg「空空如也…」（empty_page_placeholder 同值）
                        Text.fontSize(14);
                        // 原版 z8/r3.e：空态文本描述 hg「空空如也…」（empty_page_placeholder 同值）
                        Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    }, Text);
                    // 原版 z8/r3.e：空态文本描述 hg「空空如也…」（empty_page_placeholder 同值）
                    Text.pop();
                    Column.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        List.create({ space: 1 });
                        List.width('100%');
                        List.layoutWeight(1);
                        List.onReachEnd(() => {
                            this.loadNextPage();
                        });
                    }, List);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        // 官方约束：Repeat.virtualScroll 模式下 each 内禁止 if/else 条件渲染，
                        // 违反导致节点复用映射失效、列表点击无响应（2dd1708 引入后真机复现）。
                        // 分页数据量（每页 120）用普通 ForEach 全量渲染即可，header/item 二态分支保留。
                        ForEach.create();
                        const forEachItemGenFunction = _item => {
                            const row = _item;
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                If.create();
                                if (row.isHeader) {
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
                                                    Text.create(row.header);
                                                    Text.fontSize(12);
                                                    Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                                    Text.width('100%');
                                                    Text.height(32);
                                                    Text.padding({ left: 16, right: 16 });
                                                    Text.textAlign(TextAlign.Start);
                                                }, Text);
                                                Text.pop();
                                                ListItem.pop();
                                            };
                                            this.observeComponentCreation2(itemCreation2, ListItem);
                                            ListItem.pop();
                                        }
                                    });
                                }
                                else if (row.item !== null) {
                                    this.ifElseBranchUpdateFunction(1, () => {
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
                                                this.ItemRow.bind(this)(row.item);
                                                ListItem.pop();
                                            };
                                            this.observeComponentCreation2(itemCreation2, ListItem);
                                            ListItem.pop();
                                        }
                                    });
                                }
                                else {
                                    this.ifElseBranchUpdateFunction(2, () => {
                                    });
                                }
                            }, If);
                            If.pop();
                        };
                        this.forEachUpdateFunction(elmtId, this.rows, forEachItemGenFunction, (row: HistoryRow) => row.isHeader ? `h${row.header}` : `r${row.item === null ? 0 : row.item.id}`, false, false);
                    }, ForEach);
                    // 官方约束：Repeat.virtualScroll 模式下 each 内禁止 if/else 条件渲染，
                    // 违反导致节点复用映射失效、列表点击无响应（2dd1708 引入后真机复现）。
                    // 分页数据量（每页 120）用普通 ForEach 全量渲染即可，header/item 二态分支保留。
                    ForEach.pop();
                    List.pop();
                });
            }
        }, If);
        If.pop();
        this.BottomBar.bind(this)();
        Column.pop();
    }
    ItemRow(item: HistoryRec, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create({ space: 16 });
            Row.width('100%');
            Row.height('auto');
            Row.padding({ left: 16, right: 16, top: 10, bottom: 10 });
            Row.opacity(this.isSelected(item.id) || !this.selecting ? 1 : 0.5);
            Row.onClick(() => {
                if (this.selecting) {
                    this.toggleSelect(item.id);
                    return;
                }
                this.tabStore.navigate(item.url);
                this.onRequestPop();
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
                        this.menuRowId = -1;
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
            If.create();
            if (this.selecting) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.SelectCircle.bind(this)(item.id);
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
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
                                let componentCall = new UiaIcon(this, { icon: { "id": 16778024, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 22, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/HistoryPage.ets", line: 189, col: 11 });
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
            Text.create(item.url);
            Text.fontSize(12);
            Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
        }, Text);
        Text.pop();
        Column.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            // 原版 n8.b 拖选热区（db/n.java:518 p(±48dp)：LTR 下为行右缘 48dp 无把手热区）。
            // 仅多选态渲染、PanGesture 只挂热区——非多选态整行点击/长按不受任何手势仲裁影响。
            if (this.selecting) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Column.create();
                        Column.width(48);
                        Column.height('100%');
                        globalThis.Gesture.create(GesturePriority.Low);
                        PanGesture.create({ fingers: 1, direction: PanDirection.Vertical, distance: 8 });
                        PanGesture.onActionStart(() => {
                            if (!this.selecting) {
                                return;
                            }
                            // 原版 n8.b.n(true, row)：快照初始选中态 → 翻转锚点行 → 进入拖选态
                            const anchor = this.rowIndexOf(item.id);
                            if (anchor < 0) {
                                return;
                            }
                            this.dragSnapshot = this.snapshotSelection();
                            this.dragAnchorIndex = anchor;
                            this.toggleSelect(item.id);
                            this.dragTargetSelected = this.isSelected(item.id);
                        });
                        PanGesture.onActionUpdate((event: GestureEvent) => {
                            if (!this.selecting || this.dragAnchorIndex < 0) {
                                return;
                            }
                            const steps = Math.round(px2vp(event.offsetY) / 56);
                            this.applyDragRange(this.dragAnchorIndex + steps);
                        });
                        PanGesture.onActionEnd(() => {
                            this.dragAnchorIndex = -1;
                            this.dragSnapshot = [];
                        });
                        PanGesture.pop();
                        globalThis.Gesture.pop();
                    }, Column);
                    Column.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        Row.pop();
    }
    SelectCircle(id: number, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Stack.create({ alignContent: Alignment.Center });
            Stack.width(24);
            Stack.height(24);
        }, Stack);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Circle.create();
            Circle.width(20);
            Circle.height(20);
            Circle.fill(this.isSelected(id) ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : Color.Transparent);
            Circle.stroke(this.isSelected(id) ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Circle.strokeWidth(1.5);
        }, Circle);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.isSelected(id)) {
                this.ifElseBranchUpdateFunction(0, () => {
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new AppIcon(this, { icon: { "id": 125831490, "type": 40000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 13, iconColor: Color.White }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/HistoryPage.ets", line: 292, col: 9 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        icon: { "id": 125831490, "type": 40000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                        iconSize: 13,
                                        iconColor: Color.White
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                    icon: { "id": 125831490, "type": 40000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 13, iconColor: Color.White
                                });
                            }
                        }, { name: "AppIcon" });
                    }
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        Stack.pop();
    }
    // 长按菜单（n.b3：[后台打开 af/新标签打开 ag/删除 x/复制链接 s/分享 at]）
    RowMenu(item: HistoryRec, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width(200);
            Column.padding({ top: 8, bottom: 8 });
            Column.backgroundColor({ "id": 16777911, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
        }, Column);
        this.MenuItem.bind(this)('后台打开', (): void => {
            this.tabStore.newTabAt(item.url, true);
            this.toastMsg('已在后台打开');
        });
        this.MenuItem.bind(this)('新标签打开', (): void => {
            this.tabStore.newTabAt(item.url, false);
            this.onRequestPop();
        });
        this.MenuItem.bind(this)('删除', (): void => {
            // 原版 u3：菜单单删无确认
            this.db.deleteHistory(item.id).then(() => {
                this.reload();
            }).catch((error: BusinessError) => {
                console.error(`delete history failed: ${error.message}`);
            });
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
                this.menuRowId = -1;
                action();
            });
        }, Text);
        Text.pop();
    }
    // ===== 底栏（n.C1/w3 1:1）=====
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
            Row.bindPopup(this.clearMenuOpen, {
                builder: (): void => {
                    this.ClearGroupsMenu();
                },
                placement: Placement.Top,
                popupColor: Color.Transparent,
                enableArrow: false,
                autoCancel: true,
                onStateChange: (e: PopupStateChangeParam) => {
                    if (!e.isVisible) {
                        this.clearMenuOpen = false;
                    }
                }
            });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.selecting) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.BarButton.bind(this)(this.allSelected() ? '取消全选' : '全选', false, (): void => {
                        this.toggleSelectAll();
                    }, false);
                    this.BarButton.bind(this)(this.selectedIds.length > 0 ? `删除(${this.selectedIds.length})` : '删除', this.selectedIds.length <= 0, (): void => {
                        this.confirmDeleteSelected();
                    }, true);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Blank.create();
                    }, Blank);
                    Blank.pop();
                    this.BarButton.bind(this)('完成', false, (): void => {
                        this.exitSelection();
                    }, false);
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                    this.BarButton.bind(this)('标签页', false, (): void => {
                        // 原版 T0 → bb.v.N → bb.i.b3 → ic 关闭的标签页页
                        this.openClosedTabs();
                    }, false);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Blank.create();
                    }, Blank);
                    Blank.pop();
                    this.BarButton.bind(this)('编辑', this.totalItemCount === 0, (): void => {
                        this.enterSelection();
                    }, false);
                    this.BarButton.bind(this)('清空', this.totalItemCount === 0, (): void => {
                        if (this.query.trim() !== '') {
                            this.confirmDeleteQuery();
                            return;
                        }
                        this.clearMenuOpen = !this.clearMenuOpen;
                        if (this.clearMenuOpen) {
                            this.loadClearGroups();
                        }
                    }, false);
                });
            }
        }, If);
        If.pop();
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
    // 分组清除菜单（n.Y2：[所有时间/过去 7 天/今天和昨天/今天/过去一小时] 倒序，0 计数跳过）
    ClearGroupsMenu(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width(200);
            Column.padding({ top: 8, bottom: 8 });
            Column.backgroundColor({ "id": 16777911, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            ForEach.create();
            const forEachItemGenFunction = _item => {
                const group = _item;
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Text.create(`${group.name} (${group.count})`);
                    Text.fontSize(14);
                    Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.width('100%');
                    Text.padding({ left: 16, right: 16, top: 12, bottom: 12 });
                    Text.maxLines(1);
                    Text.textAlign(TextAlign.Start);
                    Text.onClick(() => {
                        this.clearMenuOpen = false;
                        this.confirmClearGroup(group);
                    });
                }, Text);
                Text.pop();
            };
            this.forEachUpdateFunction(elmtId, this.clearGroups(), forEachItemGenFunction, (group: ClearGroup) => `${group.name}_${group.boundary}`, false, false);
        }, ForEach);
        ForEach.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.clearGroups().length === 0) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create('没有可清除的记录');
                        Text.fontSize(14);
                        Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.padding({ left: 16, right: 16, top: 12, bottom: 12 });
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
        Column.pop();
    }
    // ===== 行为（n 1:1）=====
    private openClosedTabs(): void {
        try {
            // 路由名 'closedTabs'：经容器页的路由栈压入（原版 n.t3 → ViewPager 同栈）
            this.backController.pushPage('closedTabs', '');
        }
        catch (error) {
            console.error('open closed tabs page failed');
        }
    }
    private enterSelection(): void {
        this.selecting = true;
        this.selectedIds = [];
    }
    private exitSelection(): void {
        this.selecting = false;
        this.selectedIds = [];
    }
    private isSelected(id: number): boolean {
        return this.selectedIds.indexOf(id) >= 0;
    }
    private toggleSelect(id: number): void {
        const next: number[] = [];
        for (let i = 0; i < this.selectedIds.length; i++) {
            if (this.selectedIds[i] !== id) {
                next.push(this.selectedIds[i]);
            }
        }
        if (!this.isSelected(id)) {
            next.push(id);
        }
        this.selectedIds = next;
    }
    private allSelected(): boolean {
        return this.selectedIds.length > 0 && this.selectedIds.length === this.items.length;
    }
    private toggleSelectAll(): void {
        if (this.allSelected()) {
            this.selectedIds = [];
            return;
        }
        const ids: number[] = [];
        for (let i = 0; i < this.items.length; i++) {
            ids.push(this.items[i].id);
        }
        this.selectedIds = ids;
    }
    // 拖选（原版 n8.b mode0 r()）：热区拖动时锚点行 + 触点步数决定区间，区间内统一设为
    // 锚点行翻转后的状态；拖出区间的行恢复拖选开始时的快照选中态（n8.b f10249w）。
    private dragAnchorIndex: number;
    private dragTargetSelected: boolean;
    private dragSnapshot: boolean[];
    private rowIndexOf(id: number): number {
        const items = this.visibleItems();
        for (let i = 0; i < items.length; i++) {
            if (items[i].id === id) {
                return i;
            }
        }
        return -1;
    }
    private snapshotSelection(): boolean[] {
        const items = this.visibleItems();
        const snapshot: boolean[] = [];
        for (let i = 0; i < items.length; i++) {
            snapshot.push(this.isSelected(items[i].id));
        }
        return snapshot;
    }
    private applyDragRange(target: number): void {
        const items = this.visibleItems();
        const from = Math.min(Math.max(this.dragAnchorIndex, 0), items.length - 1);
        const to = Math.min(Math.max(target, 0), items.length - 1);
        const lo = Math.min(from, to);
        const hi = Math.max(from, to);
        const next: number[] = [];
        for (let i = 0; i < items.length; i++) {
            if (i >= lo && i <= hi) {
                if (this.dragTargetSelected) {
                    next.push(items[i].id);
                }
            }
            else if (this.dragSnapshot[i]) {
                next.push(items[i].id);
            }
        }
        this.selectedIds = next;
    }
    // 批量删除确认（n.q3：1 条 →「你确定删除 %1$s 吗？」(fl)，多条 →「你确定删除 %1$d 个条目吗?」(fm)）
    private confirmDeleteSelected(): void {
        if (this.selectedIds.length === 0) {
            return;
        }
        let message = '';
        if (this.selectedIds.length === 1) {
            const item = this.itemById(this.selectedIds[0]);
            message = `你确定删除 ${item === null ? '' : (item.title !== '' ? item.title : item.url)} 吗？`;
        }
        else {
            message = `你确定删除 ${this.selectedIds.length} 个条目吗?`;
        }
        showViaConfirm(this.getUIContext(), {
            title: { "id": 16777355, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            message: message,
            primaryButton: {
                value: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: () => {
                }
            },
            secondaryButton: {
                value: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: () => {
                    this.deleteByIds(this.selectedIds);
                    this.exitSelection();
                }
            }
        });
    }
    private deleteByIds(ids: number[]): void {
        let pending = ids.length;
        for (let i = 0; i < ids.length; i++) {
            this.db.deleteHistory(ids[i]).then(() => {
                pending--;
                if (pending <= 0) {
                    this.reload();
                }
            }).catch((error: BusinessError) => {
                pending--;
                console.error(`delete history failed: ${error.message}`);
                if (pending <= 0) {
                    this.reload();
                }
            });
        }
    }
    private itemById(id: number): HistoryRec | null {
        for (let i = 0; i < this.items.length; i++) {
            if (this.items[i].id === id) {
                return this.items[i];
            }
        }
        return null;
    }
    private confirmDeleteQuery(): void {
        const keyword = this.query.trim();
        if (keyword === '') {
            return;
        }
        showViaConfirm(this.getUIContext(), {
            title: { "id": 16777355, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            message: `删除匹配“${keyword}”的历史记录？`,
            primaryButton: { value: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, action: () => { } },
            secondaryButton: {
                value: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: () => {
                    this.db.deleteHistoryByQuery(keyword).then(() => this.reload()).catch((error: BusinessError) => {
                        console.error(`delete queried history failed: ${error.message}`);
                    });
                }
            }
        });
    }
    // 分组清除（bb.v.A：删除 visited >= boundary 的条目）
    private confirmClearGroup(group: ClearGroup): void {
        showViaConfirm(this.getUIContext(), {
            title: { "id": 16777324, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            message: `${group.name} (${group.count})`,
            primaryButton: {
                value: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: () => {
                }
            },
            secondaryButton: {
                value: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: () => {
                    this.db.deleteHistoryByBoundary(group.boundary).then(() => {
                        this.clearGroupsCache = [];
                        this.reload();
                    }).catch((error: BusinessError) => {
                        console.error(`clear history group failed: ${error.message}`);
                    });
                }
            }
        });
    }
    // ===== 分组与过滤 =====
    private visibleItems(): HistoryRec[] {
        return this.items;
    }
    // 日期分组行（v8.b/v8.a：按自然日分组；今天/昨天/同年「MM月dd日 EEE」/跨年「yyyy年MM月dd日 EEE」）
    private buildRows(items: HistoryRec[], lastDayStart: number = -1): HistoryRow[] {
        const rows: HistoryRow[] = [];
        const now = new Date();
        const todayStart = new Date(now.getFullYear(), now.getMonth(), now.getDate()).getTime();
        for (let i = 0; i < items.length; i++) {
            const item = items[i];
            const dayStart = this.dayStartOf(item.visited * 1000);
            if (dayStart !== lastDayStart) {
                lastDayStart = dayStart;
                rows.push(new HistoryRow(true, this.headerText(dayStart, todayStart), null));
            }
            rows.push(new HistoryRow(false, '', item));
        }
        return rows;
    }
    private dayStartOf(timeMs: number): number {
        const d = new Date(timeMs);
        return new Date(d.getFullYear(), d.getMonth(), d.getDate()).getTime();
    }
    private headerText(dayStart: number, todayStart: number): string {
        if (dayStart === todayStart) {
            return '今天';
        }
        if (dayStart === todayStart - 86400000) {
            return '昨天';
        }
        const d = new Date(dayStart);
        const now = new Date();
        const weekday = new Intl.DateTimeFormat('zh-CN', { weekday: 'short' }).format(d);
        if (d.getFullYear() === now.getFullYear()) {
            return `${d.getMonth() + 1}月${d.getDate()}日 ${weekday}`;
        }
        return `${d.getFullYear()}年${d.getMonth() + 1}月${d.getDate()}日 ${weekday}`;
    }
    // 分组清除数据（bb.v.t：5 个边界 [过去一小时/今天/今天和昨天/过去 7 天/所有时间]，倒序展示）
    private clearGroups(): ClearGroup[] {
        return this.clearGroupsCache;
    }
    private loadClearGroups(): void {
        const now = Date.now();
        const day = new Date(now);
        const todayStart = new Date(day.getFullYear(), day.getMonth(), day.getDate()).getTime();
        const boundaries: number[] = [now - 3600000, todayStart, todayStart - 86400000,
            todayStart - 6 * 86400000, 0];
        this.db.countHistoryGroups(boundaries).then((counts: number[]) => {
            if (counts.length !== boundaries.length) {
                return;
            }
            this.clearGroupsCache = [
                new ClearGroup('过去一小时', boundaries[0], counts[0]),
                new ClearGroup('今天', boundaries[1], counts[1]),
                new ClearGroup('今天和昨天', boundaries[2], counts[2]),
                new ClearGroup('过去 7 天', boundaries[3], counts[3]),
                new ClearGroup('所有时间', boundaries[4], counts[4])
            ];
        }).catch((error: BusinessError) => {
            console.error(`count clear history groups failed: ${error.message}`);
        });
    }
    private faviconUrl(url: string): string {
        const withoutScheme = url.replace(/^https?:\/\//, '');
        const slash = withoutScheme.indexOf('/');
        const host = slash < 0 ? withoutScheme : withoutScheme.substring(0, slash);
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
            console.error('share history url failed');
        });
    }
    private toastMsg(message: string): void {
        this.getUIContext().getPromptAction().showToast({ message: message, duration: TOAST_SHORT });
    }
    private reload(): void {
        const generation = this.reloadGeneration + 1;
        this.reloadGeneration = generation;
        this.nextOffset = 0;
        this.hasMore = true;
        this.loadingPage = false;
        this.items = [];
        this.rows = [];
        this.clearGroupsCache = [];
        const keyword = this.query.trim();
        this.db.countHistory(keyword).then((count: number) => {
            if (generation === this.reloadGeneration) {
                this.totalItemCount = keyword === '' ? count : Math.min(count, HistoryPage.SEARCH_LIMIT);
            }
        }).catch((error: BusinessError) => {
            console.error(`count history failed: ${error.message}`);
        });
        this.loadNextPage(generation);
    }
    private loadNextPage(generation: number = this.reloadGeneration): void {
        if (this.loadingPage || !this.hasMore || generation !== this.reloadGeneration) {
            return;
        }
        const keyword = this.query.trim();
        const searching = keyword !== '';
        const limit = searching ? HistoryPage.SEARCH_LIMIT : HistoryPage.PAGE_SIZE;
        const offset = searching ? 0 : this.nextOffset;
        this.loadingPage = true;
        this.db.listHistory(offset, limit, keyword).then((items: HistoryRec[]) => {
            if (generation !== this.reloadGeneration) {
                return;
            }
            if (searching) {
                this.items = items;
                this.rows = this.buildRows(items);
                this.nextOffset = items.length;
                this.hasMore = false;
            }
            else {
                const previousItems = this.items;
                const lastItem = previousItems.length > 0 ? previousItems[previousItems.length - 1] : null;
                const lastDayStart = lastItem === null ? -1 : this.dayStartOf(lastItem.visited * 1000);
                const newRows = this.buildRows(items, lastDayStart);
                const mergedItems = previousItems.slice();
                for (let i = 0; i < items.length; i++) {
                    mergedItems.push(items[i]);
                }
                const mergedRows = this.rows.slice();
                for (let i = 0; i < newRows.length; i++) {
                    mergedRows.push(newRows[i]);
                }
                this.items = mergedItems;
                this.rows = mergedRows;
                this.nextOffset += items.length;
                this.hasMore = items.length === limit;
            }
        }).catch((error: BusinessError) => {
            console.error(`list history failed: ${error.message}`);
        }).finally(() => {
            if (generation === this.reloadGeneration) {
                this.loadingPage = false;
            }
        });
    }
    public updateStateVars(params) {
        if (params === undefined) {
            return;
        }
        if ("backController" in params) {
            this.updateParam("backController", params.backController);
        }
    }
    rerender() {
        this.updateDirtyElements();
    }
}
