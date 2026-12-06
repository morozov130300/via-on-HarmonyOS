if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { TOAST_SHORT } from "@normalized:N&&&entry/src/main/ets/common/ToastDuration&";
import { showViaConfirm } from "@normalized:N&&&entry/src/main/ets/components/ViaConfirmDialog&";
import { BookmarkRec } from "@normalized:N&&&entry/src/main/ets/common/Types&";
import type { BookmarkFolderRec, HomeFavRec } from "@normalized:N&&&entry/src/main/ets/common/Types&";
import { UiaDialogButton } from "@normalized:N&&&entry/src/main/ets/components/UiaDialogButton&";
import { dialogTransition, dimTransition } from "@normalized:N&&&entry/src/main/ets/common/Transitions&";
import { BrowserDb } from "@normalized:N&&&entry/src/main/ets/common/Database&";
import { TabStore } from "@normalized:N&&&entry/src/main/ets/common/TabStore&";
import { BackupManager } from "@normalized:N&&&entry/src/main/ets/common/Backup&";
import { parseBookmarksHtml } from "@normalized:N&&&entry/src/main/ets/common/BookmarkHtml&";
import { UiaIcon } from "@normalized:N&&&entry/src/main/ets/components/UiaIcon&";
import { AppIcon } from "@normalized:N&&&entry/src/main/ets/components/AppIcon&";
import { UiInsets } from "@normalized:N&&&entry/src/main/ets/common/Immersive&";
import type { BusinessError } from "@ohos:base";
import pasteboard from "@ohos:pasteboard";
import type common from "@ohos:app.ability.common";
import util from "@ohos:util";
import fileIo from "@ohos:file.fs";
import picker from "@ohos:file.picker";
import systemShare from "@hms:collaboration.systemShare";
import utd from "@ohos:data.uniformTypeDescriptor";
import preferences from "@ohos:data.preferences";
import { RecordBackController } from "@normalized:N&&&entry/src/main/ets/view/RecordTypes&";
// 原版 cb/e0.java 1:1 移植（书签页）：
// - 底栏 a0（com.tuyafeng/support/widget/a0.java）：普通态 [更多(nu)|编辑(a3)]，
//   多选态 [全选(ta)/取消全选(d_)、移动(nw)、删除(x)/删除(N)(fj)、打开(ox)|完成(gm)]，
//   k()=隐藏 / j()=禁用 / i()=强调色文本（a0.java:242-243）
// - 更多弹层 c4（e0.c4）：添加书签(c)/新建文件夹(o6)/排序方式(uk)/显示细节(tw)|隐藏细节(ka)/
//   [根目录]导入书签(l0)/备份书签(ie)
// - 排序 d4：[最旧的优先(uj)/最新的优先(ui)/名称顺序(uh)]（cb/b.java 比较器 0=ordering 正序
//   1=ordering 倒序 2=标题）
// - 长按菜单：文件夹 Y3 = [后台打开(af)/新标签打开(ag)/编辑(a3)/添加到主页收藏(e)/删除(x)]，
//   书签 Z3 = 前 5 项 + 复制链接(s)/分享(at)（e0.Z3/Y3）
// - 视图 h0.r：0=紧凑 / 1=细节（第二行显示主机名/文件夹内条目数，h0.w）
// - HTML 导入 K3 → 计数提示 d4「%1$d 个书签已导入」/「无法导入」；导出 I3 →
//   「Uia_书签_yyyyMMdd.html」→ g8 提示「书签备份到：%1$s」，0 书签提示「没有书签~」（e0.a4/b4）
const UI_PREF_NAME: string = 'uia_bookmark_ui';
const KEY_SORT_MODE: string = 'bookmarkSortMode';
const KEY_DETAIL_MODE: string = 'bookmarkDetailMode';
// 文件夹层级导航状态（原版 fp「%1$s 文件夹」/ tb 选择文件夹）
class FolderStackEntry {
    id: number;
    title: string;
    constructor(id: number, title: string) {
        this.id = id;
        this.title = title;
    }
}
export class BookmarkPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.db = BrowserDb.getInstance();
        this.tabStore = TabStore.getInstance();
        this.insets = UiInsets.getInstance();
        this.initParam("backController", (params && "backController" in params) ? params.backController : new RecordBackController());
        this.initParam("folderParamId", (params && "folderParamId" in params) ? params.folderParamId : 0);
        this.initParam("folderParamName", (params && "folderParamName" in params) ? params.folderParamName : '');
        this.onRequestPop = "onRequestPop" in params ? params.onRequestPop : () => { };
        this.items = [];
        this.folders = [];
        this.folderItemCounts = new Map<number, number>();
        this.query = '';
        this.editing = null;
        this.creatingFolder = false;
        this.renamingFolder = null;
        this.currentFolderId = 0;
        this.folderStack = [];
        this.selecting = false;
        this.selectedKeys = [];
        this.detailMode = false;
        this.sortMode = 0;
        this.menuLevel = 0;
        this.menuRowKey = '';
        this.loading = false;
        this.showFolderPicker = false;
        this.faviconFailed = {};
        this.uiStore = null;
        this.dragAnchorIndex = -1;
        this.dragTargetSelected = false;
        this.dragSnapshot = [];
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.resetParam("backController", (params && "backController" in params) ? params.backController : new RecordBackController());
        this.resetParam("folderParamId", (params && "folderParamId" in params) ? params.folderParamId : 0);
        this.resetParam("folderParamName", (params && "folderParamName" in params) ? params.folderParamName : '');
        this.onRequestPop = "onRequestPop" in params ? params.onRequestPop : () => { };
        this.items = [];
        this.folders = [];
        this.folderItemCounts = new Map<number, number>();
        this.query = '';
        this.editing = null;
        this.creatingFolder = false;
        this.renamingFolder = null;
        this.currentFolderId = 0;
        this.folderStack = [];
        this.selecting = false;
        this.selectedKeys = [];
        this.detailMode = false;
        this.sortMode = 0;
        this.menuLevel = 0;
        this.menuRowKey = '';
        this.loading = false;
        this.showFolderPicker = false;
        this.faviconFailed = {};
        this.resetMonitorsOnReuse();
    }
    private db: BrowserDb;
    private tabStore: TabStore;
    private insets: UiInsets;
    // 容器页（RecordContainerPage）注入：返回拦截回调（原版 bb.i.c W()/l() 语义）
    //   true = 已消费返回（退出多选/回上级文件夹/清空搜索），容器不得 pop
    @Param
    readonly backController: RecordBackController;
    // 容器页注入：v://bookmarks 深链的文件夹定位（原版 cb.e0.T3 预置），@Monitor 感知变化
    @Param
    readonly folderParamId: number;
    @Param
    readonly folderParamName: string;
    // 容器页注入：请求弹出整个容器页（原版容器 N0().e1() 的等价动作）
    @Event
    onRequestPop: () => void;
    @Local
    items: BookmarkRec[];
    @Local
    folders: BookmarkFolderRec[];
    @Local
    folderItemCounts: Map<number, number>;
    @Local
    query: string;
    @Local
    editing: BookmarkRec | null;
    @Local
    creatingFolder: boolean;
    @Local
    renamingFolder: BookmarkFolderRec | null;
    // 0=根目录；非 0 表示当前浏览的文件夹
    @Local
    currentFolderId: number;
    @Local
    folderStack: FolderStackEntry[];
    // 多选（原版 b6.a 选择器 + N0「编辑」进入）
    @Local
    selecting: boolean;
    @Local
    selectedKeys: string[];
    // 视图模式（h0.r：0=紧凑 1=细节）
    @Local
    detailMode: boolean;
    // 排序（cb.b：0=最旧的优先 1=最新的优先 2=名称顺序）
    @Local
    sortMode: number;
    // 弹层开关（原版 w5.k 锚定弹卡等价 bindPopup）：0=关 1=更多弹层(c4) 2=排序子弹层(d4)
    @Local
    menuLevel: number;
    @Local
    menuRowKey: string;
    // 导入/导出加载态（原版 e4「稍等片刻…」Nh 非取消进度框）
    @Local
    loading: boolean;
    // 移动至文件夹弹层（Q3 → a8.b2）
    @Local
    showFolderPicker: boolean;
    // favicon 加载失败回退（TabPanel 同款管线）
    @Local
    faviconFailed: Record<string, boolean>;
    private uiStore: preferences.Preferences | null;
    aboutToAppear(): void {
        // 原版 cb.e0.W()（880-897）返回拦截顺序：多选退出 → 清空搜索 → 回上级文件夹 → 未消费
        this.backController.handlers.set(0, (): boolean => {
            if (this.selecting) {
                this.exitSelection();
                return true;
            }
            if (this.query.length > 0) {
                this.query = '';
                return true;
            }
            if (this.folderStack.length > 0) {
                this.folderStack.pop();
                const parent = this.folderStack.length > 0 ? this.folderStack[this.folderStack.length - 1] : null;
                this.currentFolderId = parent !== null ? parent.id : 0;
                this.reload();
                return true;
            }
            return false;
        });
        this.reload();
        this.loadUiPrefs();
    }
    // 深链文件夹定位（v://bookmarks?folder=）：容器页改 Param 后落到这里
    // （原版 k6.u 8665 aa(str) → cb.e0.T3(str) 预置定位）
    @Monitor('folderParamId')
    onFolderParamChange(): void {
        if (this.folderParamId > 0 && this.folderParamId !== this.currentFolderId) {
            this.currentFolderId = this.folderParamId;
            this.folderStack = [new FolderStackEntry(this.folderParamId, this.folderParamName)];
            this.reload();
        }
    }
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Stack.create();
            Stack.width('100%');
            Stack.height('100%');
            Stack.backgroundColor({ "id": 16777921, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        }, Stack);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.height('100%');
            Column.backgroundColor({ "id": 16777921, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.query.trim() !== '' || this.visibleFolders().length + this.visibleBookmarks().length > 0) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.SearchField.bind(this)();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            List.create({ space: 0 });
            List.width('100%');
            List.layoutWeight(1);
            List.onItemDragStart((event: ItemDragInfo, index: number) => {
                return { builder: () => {
                        this.dragItemBuilder.call(this, this.dragTitle(index));
                    } };
            });
            List.onItemDrop((event: ItemDragInfo, itemIndex: number, insertIndex: number, isSuccess: boolean) => {
                if (!isSuccess || insertIndex < 0 || itemIndex === insertIndex) {
                    return;
                }
                this.moveItem(itemIndex, insertIndex);
            });
        }, List);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            ForEach.create();
            const forEachItemGenFunction = _item => {
                const folder = _item;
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
                        this.FolderRow.bind(this)(folder);
                        ListItem.pop();
                    };
                    this.observeComponentCreation2(itemCreation2, ListItem);
                    ListItem.pop();
                }
            };
            this.forEachUpdateFunction(elmtId, this.visibleFolders(), forEachItemGenFunction, (folder: BookmarkFolderRec) => `f${folder.id}_${folder.title}`, false, false);
        }, ForEach);
        ForEach.pop();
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
                        this.BookmarkRowView.bind(this)(item);
                        ListItem.pop();
                    };
                    this.observeComponentCreation2(itemCreation2, ListItem);
                    ListItem.pop();
                }
            };
            this.forEachUpdateFunction(elmtId, this.visibleBookmarks(), forEachItemGenFunction, (item: BookmarkRec) => `b${item.id}_${item.title}`, false, false);
        }, ForEach);
        ForEach.pop();
        List.pop();
        this.BottomBar.bind(this)();
        Column.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.editing !== null) {
                this.ifElseBranchUpdateFunction(0, () => {
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new BookmarkEditOverlay(this, {
                                    bookmark: this.editing,
                                    folderId: this.currentFolderId,
                                    onClose: () => {
                                        this.editing = null;
                                    },
                                    onSaved: () => {
                                        this.editing = null;
                                        this.reload();
                                    }
                                }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/BookmarkPage.ets", line: 165, col: 11 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        bookmark: this.editing,
                                        folderId: this.currentFolderId,
                                        onClose: () => {
                                            this.editing = null;
                                        },
                                        onSaved: () => {
                                            this.editing = null;
                                            this.reload();
                                        }
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                    bookmark: this.editing,
                                    folderId: this.currentFolderId
                                });
                            }
                        }, { name: "BookmarkEditOverlay" });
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
            if (this.creatingFolder) {
                this.ifElseBranchUpdateFunction(0, () => {
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new NewFolderOverlay(this, {
                                    renameTarget: null,
                                    onClose: () => {
                                        this.creatingFolder = false;
                                    },
                                    onSaved: () => {
                                        this.creatingFolder = false;
                                        this.reload();
                                    }
                                }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/BookmarkPage.ets", line: 178, col: 11 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        renameTarget: null,
                                        onClose: () => {
                                            this.creatingFolder = false;
                                        },
                                        onSaved: () => {
                                            this.creatingFolder = false;
                                            this.reload();
                                        }
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                    renameTarget: null
                                });
                            }
                        }, { name: "NewFolderOverlay" });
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
            if (this.renamingFolder !== null) {
                this.ifElseBranchUpdateFunction(0, () => {
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new NewFolderOverlay(this, {
                                    renameTarget: this.renamingFolder,
                                    onClose: () => {
                                        this.renamingFolder = null;
                                    },
                                    onSaved: () => {
                                        this.renamingFolder = null;
                                        this.reload();
                                    }
                                }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/BookmarkPage.ets", line: 190, col: 11 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        renameTarget: this.renamingFolder,
                                        onClose: () => {
                                            this.renamingFolder = null;
                                        },
                                        onSaved: () => {
                                            this.renamingFolder = null;
                                            this.reload();
                                        }
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                    renameTarget: this.renamingFolder
                                });
                            }
                        }, { name: "NewFolderOverlay" });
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
            if (this.showFolderPicker) {
                this.ifElseBranchUpdateFunction(0, () => {
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new FolderPickerOverlay(this, {
                                    onClose: () => {
                                        this.showFolderPicker = false;
                                    },
                                    onPicked: (folderId: number) => {
                                        this.showFolderPicker = false;
                                        this.moveSelectedTo(folderId);
                                    }
                                }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/BookmarkPage.ets", line: 202, col: 11 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        onClose: () => {
                                            this.showFolderPicker = false;
                                        },
                                        onPicked: (folderId: number) => {
                                            this.showFolderPicker = false;
                                            this.moveSelectedTo(folderId);
                                        }
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {});
                            }
                        }, { name: "FolderPickerOverlay" });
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
            if (this.loading) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.LoadingOverlay.bind(this)();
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
    // ===== 行渲染 =====
    FolderRow(folder: BookmarkFolderRec, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create({ space: 12 });
            Row.width('100%');
            Row.height(this.detailMode ? 58 : 43);
            Row.padding({ left: 14, right: 14 });
            Row.opacity(this.isSelected(`f${folder.id}`) || !this.selecting ? 1 : 0.5);
            Row.onClick(() => {
                if (this.selecting) {
                    this.toggleSelect(`f${folder.id}`);
                    return;
                }
                this.enterFolder(folder);
            });
            Row.bindPopup(this.menuRowKey === `f${folder.id}`, {
                builder: (): void => {
                    this.FolderMenu(folder);
                },
                placement: Placement.Top,
                popupColor: Color.Transparent,
                enableArrow: false,
                autoCancel: true,
                onStateChange: (e: PopupStateChangeParam) => {
                    if (!e.isVisible) {
                        this.menuRowKey = '';
                    }
                }
            });
            globalThis.Gesture.create(GesturePriority.Low);
            LongPressGesture.create({ repeat: false, duration: 500 });
            LongPressGesture.onAction(() => {
                this.menuRowKey = `f${folder.id}`;
            });
            LongPressGesture.pop();
            globalThis.Gesture.pop();
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.selecting) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.SelectCircle.bind(this)(`f${folder.id}`);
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
                    let componentCall = new AppIcon(this, { icon: { "id": 125831897, "type": 40000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 22, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/BookmarkPage.ets", line: 229, col: 7 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            icon: { "id": 125831897, "type": 40000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            iconSize: 22,
                            iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        icon: { "id": 125831897, "type": 40000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 22, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                    });
                }
            }, { name: "AppIcon" });
        }
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create({ space: 2 });
            Column.layoutWeight(1);
            Column.alignItems(HorizontalAlign.Start);
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(folder.title);
            Text.fontSize(15);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.detailMode) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create({ "id": 16777949, "type": 10004, params: [this.folderChildCount(folder.id)], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.fontSize(12);
                        Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.maxLines(1);
                        Text.textOverflow({ overflow: TextOverflow.Ellipsis });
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
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            // 原版 cb.i0 + l8.b：多选态行尾 48dp 拖选热区（l8.b.p(LTR ? -48dp : +48dp)）
            if (this.selecting) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.DragStrip.bind(this)(this.rowIndexOf(`f${folder.id}`));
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
    BookmarkRowView(item: BookmarkRec, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create({ space: 12 });
            Row.width('100%');
            Row.height(this.detailMode ? 58 : 43);
            Row.padding({ left: 14, right: 14 });
            Row.opacity(this.isSelected(`b${item.id}`) || !this.selecting ? 1 : 0.5);
            Row.onClick(() => {
                if (this.selecting) {
                    this.toggleSelect(`b${item.id}`);
                    return;
                }
                // 原版点击书签记录热度（ea/b click_times）
                this.db.clickBookmark(item.id);
                this.tabStore.navigate(item.url);
                this.onRequestPop();
            });
            Row.bindPopup(this.menuRowKey === `b${item.id}`, {
                builder: (): void => {
                    this.BookmarkMenu(item);
                },
                placement: Placement.Top,
                popupColor: Color.Transparent,
                enableArrow: false,
                autoCancel: true,
                onStateChange: (e: PopupStateChangeParam) => {
                    if (!e.isVisible) {
                        this.menuRowKey = '';
                    }
                }
            });
            globalThis.Gesture.create(GesturePriority.Low);
            LongPressGesture.create({ repeat: false, duration: 500 });
            LongPressGesture.onAction(() => {
                this.menuRowKey = `b${item.id}`;
            });
            LongPressGesture.pop();
            globalThis.Gesture.pop();
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.selecting) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.SelectCircle.bind(this)(`b${item.id}`);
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
            if (this.faviconFailed[`b${item.id}`] === true) {
                this.ifElseBranchUpdateFunction(0, () => {
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new UiaIcon(this, { icon: { "id": 16778024, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 22, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/BookmarkPage.ets", line: 290, col: 11 });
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
                            this.faviconFailed[`b${item.id}`] = true;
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
            If.create();
            if (this.detailMode) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create(this.hostOf(item.url));
                        Text.fontSize(12);
                        Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.maxLines(1);
                        Text.textOverflow({ overflow: TextOverflow.Ellipsis });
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
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            // 原版 cb.i0 + l8.b：多选态行尾 48dp 拖选热区（l8.b.p(LTR ? -48dp : +48dp)）
            if (this.selecting) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.DragStrip.bind(this)(this.rowIndexOf(`b${item.id}`));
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
    // 原版 cb.i0 + l8.b（RowGesture）：多选态行尾 48dp 热区，纵向拖动按步长扩展选择区间。
    // 原版只认热区内的 ACTION_DOWN（l8.b.j(view, x)：LTR 下 x ≥ 宽 - 56dp），
    // 故热区仅在多选态渲染，非多选态整行点击/长按完全不受影响。
    DragStrip(index: number, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width(48);
            Column.height('100%');
            globalThis.Gesture.create(GesturePriority.Low);
            PanGesture.create({ fingers: 1, direction: PanDirection.Vertical, distance: 8 });
            PanGesture.onActionStart(() => {
                if (!this.selecting || index < 0) {
                    return;
                }
                // 原版 l8.b.n(true, row)：快照初始选中态 → 翻转锚点行 → 进入拖选态
                this.dragSnapshot = this.snapshotSelection();
                this.dragAnchorIndex = index;
                this.toggleSelect(this.rowAt(index));
                this.dragTargetSelected = this.isSelected(this.rowAt(index));
            });
            PanGesture.onActionUpdate((event: GestureEvent) => {
                if (!this.selecting || this.dragAnchorIndex < 0) {
                    return;
                }
                const steps = Math.round(px2vp(event.offsetY) / 54);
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
    }
    SelectCircle(key: string, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Stack.create({ alignContent: Alignment.Center });
            Stack.width(24);
            Stack.height(24);
        }, Stack);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Circle.create();
            Circle.width(20);
            Circle.height(20);
            Circle.fill(this.isSelected(key) ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : Color.Transparent);
            Circle.stroke(this.isSelected(key) ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Circle.strokeWidth(1.5);
        }, Circle);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.isSelected(key)) {
                this.ifElseBranchUpdateFunction(0, () => {
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new AppIcon(this, { icon: { "id": 125831490, "type": 40000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 13, iconColor: Color.White }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/BookmarkPage.ets", line: 399, col: 9 });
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
    LoadingOverlay(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 原版 e4：w5.k「稍等片刻…」非取消进度框（Nh）
            Column.create();
            // 原版 e4：w5.k「稍等片刻…」非取消进度框（Nh）
            Column.width('100%');
            // 原版 e4：w5.k「稍等片刻…」非取消进度框（Nh）
            Column.height('100%');
            // 原版 e4：w5.k「稍等片刻…」非取消进度框（Nh）
            Column.justifyContent(FlexAlign.Center);
            // 原版 e4：w5.k「稍等片刻…」非取消进度框（Nh）
            Column.backgroundColor('rgba(0,0,0,0.4)');
            // 原版 e4：w5.k「稍等片刻…」非取消进度框（Nh）
            Column.transition(dimTransition(240));
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create({ space: 14 });
            Column.padding(24);
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            LoadingProgress.create();
            LoadingProgress.width(36);
            LoadingProgress.height(36);
            LoadingProgress.color({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        }, LoadingProgress);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777763, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        }, Text);
        Text.pop();
        Column.pop();
        // 原版 e4：w5.k「稍等片刻…」非取消进度框（Nh）
        Column.pop();
    }
    // ===== 底栏（a0 1:1）=====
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
            Row.bindPopup(this.menuLevel > 0, {
                builder: (): void => {
                    if (this.menuLevel === 2) {
                        this.SortMenu();
                    }
                    else {
                        this.MoreMenu();
                    }
                },
                placement: Placement.Top,
                popupColor: Color.Transparent,
                enableArrow: false,
                autoCancel: true,
                onStateChange: (e: PopupStateChangeParam) => {
                    if (!e.isVisible) {
                        this.menuLevel = 0;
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
                    this.BarButton.bind(this)('移动', this.selectedKeys.length <= 0, (): void => {
                        this.showFolderPicker = true;
                    }, false);
                    this.BarButton.bind(this)(this.selectedKeys.length > 0 ? `删除(${this.selectedKeys.length})` : '删除', this.selectedKeys.length <= 0, (): void => {
                        this.confirmDeleteSelected();
                    }, true);
                    this.BarButton.bind(this)('打开', this.selectedKeys.length <= 0, (): void => {
                        this.openSelected();
                    }, false);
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
                    this.BarButton.bind(this)('更多', false, (): void => {
                        this.menuLevel = this.menuLevel === 1 ? 0 : 1;
                    }, false);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Blank.create();
                    }, Blank);
                    Blank.pop();
                    this.BarButton.bind(this)('编辑', false, (): void => {
                        this.enterSelection();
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
    // ===== 更多弹层（e0.c4 1:1）=====
    MoreMenu(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width(200);
            Column.padding({ top: 8, bottom: 8 });
            Column.backgroundColor({ "id": 16777911, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
        }, Column);
        this.MenuItem.bind(this)('添加书签', false, (): void => {
            this.menuLevel = 0;
            const rec = new BookmarkRec();
            rec.folderId = this.currentFolderId;
            this.editing = rec;
        });
        this.MenuItem.bind(this)('新建文件夹', false, (): void => {
            this.menuLevel = 0;
            this.creatingFolder = true;
        });
        this.MenuItem.bind(this)('排序方式', false, (): void => {
            this.menuLevel = 2;
        });
        this.MenuItem.bind(this)(this.detailMode ? '隐藏细节' : '显示细节', false, (): void => {
            this.menuLevel = 0;
            this.detailMode = !this.detailMode;
            this.persistUiPrefs();
        });
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.currentFolderId === 0) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.MenuItem.bind(this)('导入书签', false, (): void => {
                        this.menuLevel = 0;
                        this.importBookmarksHtml();
                    });
                    this.MenuItem.bind(this)('备份书签', false, (): void => {
                        this.menuLevel = 0;
                        this.exportBookmarksHtml();
                    });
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
    // 排序子弹层（e0.d4：[最旧的优先 uj / 最新的优先 ui / 名称顺序 uh]，勾选当前项）
    SortMenu(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width(200);
            Column.padding({ top: 8, bottom: 8 });
            Column.backgroundColor({ "id": 16777911, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
        }, Column);
        this.MenuItem.bind(this)('最旧的优先', this.sortMode === 0, (): void => {
            this.applySortMode(0);
        });
        this.MenuItem.bind(this)('最新的优先', this.sortMode === 1, (): void => {
            this.applySortMode(1);
        });
        this.MenuItem.bind(this)('名称顺序', this.sortMode === 2, (): void => {
            this.applySortMode(2);
        });
        Column.pop();
    }
    // q0：写回排序并刷新（原版 k1.q0：n1 持久化 + k0 重载）
    private applySortMode(mode: number): void {
        this.menuLevel = 0;
        if (this.sortMode !== mode) {
            this.sortMode = mode;
            this.persistUiPrefs();
        }
    }
    MenuItem(label: string, checked: boolean, action: () => void, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create({ space: 8 });
            Row.width('100%');
            Row.padding({ left: 16, right: 16, top: 12, bottom: 12 });
            Row.onClick(() => {
                action();
            });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(label);
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
            Text.layoutWeight(1);
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (checked) {
                this.ifElseBranchUpdateFunction(0, () => {
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new AppIcon(this, { icon: { "id": 125831490, "type": 40000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 14, iconColor: { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/BookmarkPage.ets", line: 595, col: 9 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        icon: { "id": 125831490, "type": 40000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                        iconSize: 14,
                                        iconColor: { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                    icon: { "id": 125831490, "type": 40000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 14, iconColor: { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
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
        Row.pop();
    }
    // ===== 长按菜单 =====
    // 文件夹菜单（e0.Y3：[后台打开 af/新标签打开 ag/编辑 a3/添加到主页收藏 e/删除 x]）
    FolderMenu(folder: BookmarkFolderRec, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width(200);
            Column.padding({ top: 8, bottom: 8 });
            Column.backgroundColor({ "id": 16777911, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
        }, Column);
        this.RowMenuItem.bind(this)('后台打开', (): void => {
            this.openFolderTabs(folder, true);
        });
        this.RowMenuItem.bind(this)('新标签打开', (): void => {
            this.openFolderTabs(folder, false);
        });
        this.RowMenuItem.bind(this)('编辑', (): void => {
            this.renamingFolder = folder;
        });
        this.RowMenuItem.bind(this)('添加到主页收藏', (): void => {
            this.addFolderToHome(folder);
        });
        this.RowMenuItem.bind(this)('删除', (): void => {
            this.confirmDeleteFolder(folder);
        });
        Column.pop();
    }
    // 书签菜单（e0.Z3：前 5 项同文件夹 + 复制链接 s/分享 at）
    BookmarkMenu(item: BookmarkRec, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width(200);
            Column.padding({ top: 8, bottom: 8 });
            Column.backgroundColor({ "id": 16777911, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
        }, Column);
        this.RowMenuItem.bind(this)('后台打开', (): void => {
            // 原版 l8.a mode 2：新后台标签 + toast pc 已在后台打开
            this.tabStore.newTabAt(item.url, true);
            this.toastMsg('已在后台打开');
        });
        this.RowMenuItem.bind(this)('新标签打开', (): void => {
            this.tabStore.newTabAt(item.url, false);
            this.onRequestPop();
        });
        this.RowMenuItem.bind(this)('编辑', (): void => {
            this.editing = item;
        });
        this.RowMenuItem.bind(this)('添加到主页收藏', (): void => {
            this.addBookmarkToHome(item);
        });
        this.RowMenuItem.bind(this)('删除', (): void => {
            this.confirmDeleteBookmark(item);
        });
        this.RowMenuItem.bind(this)('复制链接', (): void => {
            this.copyLink(item.url);
        });
        this.RowMenuItem.bind(this)('分享', (): void => {
            this.shareUrl(item.url);
        });
        Column.pop();
    }
    RowMenuItem(label: string, action: () => void, parent = null) {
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
                this.menuRowKey = '';
                action();
            });
        }, Text);
        Text.pop();
    }
    // ===== 行为（e0 1:1）=====
    // 文件夹长按打开（e0.q3 pos0/1 → a0(folder) 子书签列表 → I(list)：
    // 后台=全部 mode 2；新标签=首个 mode 1（前台并关页），其余 mode 3 后台）
    private openFolderTabs(folder: BookmarkFolderRec, background: boolean): void {
        this.db.listBookmarks(folder.id).then((folderItems: BookmarkRec[]) => {
            const urls: string[] = [];
            for (let i = 0; i < folderItems.length; i++) {
                urls.push(folderItems[i].url);
            }
            if (urls.length === 0) {
                return;
            }
            if (background) {
                for (let i = 0; i < urls.length; i++) {
                    this.tabStore.newTabAt(urls[i], true);
                }
                this.toastMsg('已在后台打开');
                return;
            }
            for (let i = 0; i < urls.length; i++) {
                this.tabStore.newTabAt(urls[i], i > 0);
            }
            this.onRequestPop();
        }).catch((error: BusinessError) => {
            console.error(`list folder bookmarks failed: ${error.message}`);
        });
    }
    // 添加到主页收藏（原版 bb.v.x → w9.n s：成功 toast be「已添加到主页收藏」）
    private addBookmarkToHome(item: BookmarkRec): void {
        this.addHomeFav(item.title !== '' ? item.title : item.url, item.url);
    }
    // 文件夹收藏为 folder:// 链接（原版 n9.b(w2.e(folderId, name), name)）
    private addFolderToHome(folder: BookmarkFolderRec): void {
        this.addHomeFav(folder.title, `folder://${folder.id}`);
    }
    private addHomeFav(title: string, url: string): void {
        this.db.listHomeFavs().then((favs: HomeFavRec[]) => {
            for (let i = 0; i < favs.length; i++) {
                if (favs[i].url === url) {
                    return;
                }
            }
            this.db.addHomeFav(title, url, '', favs.length).then(() => {
                this.toastMsg('已添加到主页收藏');
            }).catch((error: BusinessError) => {
                console.error(`add home fav failed: ${error.message}`);
            });
        }).catch((error: BusinessError) => {
            console.error(`list home favs failed: ${error.message}`);
        });
    }
    private copyLink(url: string): void {
        try {
            pasteboard.getSystemPasteboard().setData(pasteboard.createData(pasteboard.MIMETYPE_TEXT_PLAIN, url));
            this.toastMsg('已复制链接');
        }
        catch (error) {
            console.error('copy link failed');
        }
    }
    // 分享（原版 z8.f1.k：系统分享面板）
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
            console.error('share bookmark url failed');
        });
    }
    // 删除确认（原版 d3 case4：标题「删除」+「你确定删除 %1$s 吗？」）
    private confirmDeleteBookmark(item: BookmarkRec): void {
        const shown = item.title !== '' ? item.title : item.url;
        showViaConfirm(this.getUIContext(), {
            title: { "id": 16777355, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            message: `你确定删除 ${shown} 吗？`,
            primaryButton: {
                value: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: () => {
                }
            },
            secondaryButton: {
                value: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: () => {
                    this.db.deleteBookmark(item.id).then(() => {
                        this.reload();
                    }).catch((error: BusinessError) => {
                        console.error(`delete bookmark failed: ${error.message}`);
                    });
                }
            }
        });
    }
    // 原版 nz「你想要删除此文件夹吗？」：递归删除子文件夹与内含书签
    private confirmDeleteFolder(folder: BookmarkFolderRec): void {
        showViaConfirm(this.getUIContext(), {
            title: folder.title,
            message: { "id": 16777357, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            primaryButton: {
                value: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: () => {
                }
            },
            secondaryButton: {
                value: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: () => {
                    this.db.deleteBookmarkFolder(folder.id).then(() => {
                        this.reload();
                    }).catch((error: BusinessError) => {
                        console.error(`delete folder failed: ${error.message}`);
                    });
                }
            }
        });
    }
    // ===== 多选（b6.a 1:1）=====
    private enterSelection(): void {
        this.selecting = true;
        this.selectedKeys = [];
    }
    private exitSelection(): void {
        this.selecting = false;
        this.selectedKeys = [];
    }
    private isSelected(key: string): boolean {
        return this.selectedKeys.indexOf(key) >= 0;
    }
    private toggleSelect(key: string): void {
        const next: string[] = [];
        for (let i = 0; i < this.selectedKeys.length; i++) {
            if (this.selectedKeys[i] !== key) {
                next.push(this.selectedKeys[i]);
            }
        }
        if (!this.isSelected(key)) {
            next.push(key);
        }
        this.selectedKeys = next;
    }
    // ===== 拖选（原版 cb.i0 + l8.b，等价 db.n 的 n8.b 实现）=====
    // 行索引按「文件夹在前、书签在后」的可见顺序（与原版 adapter 展平顺序一致）。
    private dragAnchorIndex: number;
    private dragTargetSelected: boolean;
    private dragSnapshot: boolean[];
    // 行 key（f{id} / b{id}）按可见顺序取
    private rowKeyAt(index: number): string {
        const folders = this.visibleFolders();
        if (index < folders.length) {
            return `f${folders[index].id}`;
        }
        const bookmarks = this.visibleBookmarks();
        const idx = index - folders.length;
        return idx >= 0 && idx < bookmarks.length ? `b${bookmarks[idx].id}` : '';
    }
    private rowAt(index: number): string {
        return this.rowKeyAt(index);
    }
    private rowIndexOf(key: string): number {
        const folders = this.visibleFolders();
        for (let i = 0; i < folders.length; i++) {
            if (`f${folders[i].id}` === key) {
                return i;
            }
        }
        const bookmarks = this.visibleBookmarks();
        for (let i = 0; i < bookmarks.length; i++) {
            if (`b${bookmarks[i].id}` === key) {
                return folders.length + i;
            }
        }
        return -1;
    }
    private snapshotSelection(): boolean[] {
        const total = this.visibleFolders().length + this.visibleBookmarks().length;
        const snapshot: boolean[] = [];
        for (let i = 0; i < total; i++) {
            snapshot.push(this.isSelected(this.rowKeyAt(i)));
        }
        return snapshot;
    }
    // 原版 l8.b.r()：区间内统一设为锚点行翻转后的状态，区间外恢复拖选开始时的快照
    private applyDragRange(target: number): void {
        const total = this.visibleFolders().length + this.visibleBookmarks().length;
        if (total === 0) {
            return;
        }
        const from = Math.min(Math.max(this.dragAnchorIndex, 0), total - 1);
        const to = Math.min(Math.max(target, 0), total - 1);
        const lo = Math.min(from, to);
        const hi = Math.max(from, to);
        const next: string[] = [];
        for (let i = 0; i < total; i++) {
            const key = this.rowKeyAt(i);
            if (key === '') {
                continue;
            }
            if (i >= lo && i <= hi) {
                if (this.dragTargetSelected) {
                    next.push(key);
                }
            }
            else if (this.dragSnapshot[i] === true) {
                next.push(key);
            }
        }
        this.selectedKeys = next;
    }
    private allSelected(): boolean {
        return this.selectedKeys.length > 0 &&
            this.selectedKeys.length === this.visibleFolders().length + this.visibleBookmarks().length;
    }
    private toggleSelectAll(): void {
        if (this.allSelected()) {
            this.selectedKeys = [];
            return;
        }
        const keys: string[] = [];
        const folders = this.visibleFolders();
        for (let i = 0; i < folders.length; i++) {
            keys.push(`f${folders[i].id}`);
        }
        const bookmarks = this.visibleBookmarks();
        for (let i = 0; i < bookmarks.length; i++) {
            keys.push(`b${bookmarks[i].id}`);
        }
        this.selectedKeys = keys;
    }
    // 多选删除（e0.t3 M0：确认框「删除」+「你确定继续吗？」→ P(选中)）
    private confirmDeleteSelected(): void {
        if (this.selectedKeys.length === 0) {
            return;
        }
        showViaConfirm(this.getUIContext(), {
            title: { "id": 16777355, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            message: { "id": 16777785, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            primaryButton: {
                value: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: () => {
                }
            },
            secondaryButton: {
                value: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: () => {
                    this.deleteSelected();
                }
            }
        });
    }
    private deleteSelected(): void {
        const keys = this.selectedKeys;
        const folders = this.visibleFolders();
        const bookmarks = this.visibleBookmarks();
        let pending = 0;
        for (let i = 0; i < keys.length; i++) {
            const key = keys[i];
            if (key.startsWith('f')) {
                const folderId = Number(key.substring(1));
                for (let j = 0; j < folders.length; j++) {
                    if (folders[j].id === folderId) {
                        pending++;
                        this.db.deleteBookmarkFolder(folderId).catch((error: BusinessError) => {
                            console.error(`delete selected folder failed: ${error.message}`);
                        });
                    }
                }
            }
            else {
                const bookmarkId = Number(key.substring(1));
                for (let j = 0; j < bookmarks.length; j++) {
                    if (bookmarks[j].id === bookmarkId) {
                        pending++;
                        this.db.deleteBookmark(bookmarkId).catch((error: BusinessError) => {
                            console.error(`delete selected bookmark failed: ${error.message}`);
                        });
                    }
                }
            }
        }
        this.exitSelection();
        if (pending > 0) {
            setTimeout(() => {
                this.reload();
            }, 150);
        }
        else {
            this.reload();
        }
    }
    // 多选打开（e0.t3 R0 → k1.Y/t：选中文件夹的子书签 + 选中书签，首个前台、其余后台，随后关页）
    private async openSelected(): Promise<void> {
        const bookmarks = this.visibleBookmarks();
        const urls: string[] = [];
        for (let i = 0; i < this.selectedKeys.length; i++) {
            const key = this.selectedKeys[i];
            if (key.startsWith('f')) {
                const folderId = Number(key.substring(1));
                // 原版文件夹展开仅查询该目录中的书签，而非遍历全库缓存。
                const folderBookmarks = await this.db.listBookmarks(folderId);
                for (let j = 0; j < folderBookmarks.length; j++) {
                    urls.push(folderBookmarks[j].url);
                }
                continue;
            }
            const id = Number(key.substring(1));
            for (let j = 0; j < bookmarks.length; j++) {
                if (bookmarks[j].id === id) {
                    urls.push(bookmarks[j].url);
                    break;
                }
            }
        }
        if (urls.length === 0) {
            return;
        }
        for (let i = 0; i < urls.length; i++) {
            this.tabStore.newTabAt(urls[i], i > 0);
        }
        this.exitSelection();
        this.onRequestPop();
    }
    // 目标目录是否位于 folderId 内部（含自身）——移入自身/子孙会成环，跳过
    // （原版 k1.H：目标祖先链上的文件夹从移动列表剔除，等价效果）
    private async isFolderInsideOf(folderId: number, targetId: number): Promise<boolean> {
        let current = folderId;
        let guard = 0;
        while (current !== 0 && guard < 64) {
            guard++;
            if (current === targetId) {
                return true;
            }
            const parent = await this.db.getBookmarkFolder(current);
            if (parent === null) {
                break;
            }
            current = parent.parentId;
        }
        return false;
    }
    // 多选移动（e0.t3 Q0 → b2 选目录 → k1.j0：书签/文件夹均移入目标目录）
    private async moveSelectedTo(targetFolderId: number): Promise<void> {
        const keys = this.selectedKeys;
        if (keys.length === 0) {
            return;
        }
        const folders = this.visibleFolders();
        const bookmarks = this.visibleBookmarks();
        this.db.listBookmarks(targetFolderId).then(async (targetItems: BookmarkRec[]): Promise<void> => {
            let nextOrdering = 1;
            for (let i = 0; i < targetItems.length; i++) {
                if (targetItems[i].ordering >= nextOrdering) {
                    nextOrdering = targetItems[i].ordering + 1;
                }
            }
            let pending = 0;
            for (let i = 0; i < keys.length; i++) {
                const key = keys[i];
                if (key.startsWith('b')) {
                    const id = Number(key.substring(1));
                    for (let j = 0; j < bookmarks.length; j++) {
                        if (bookmarks[j].id === id) {
                            const rec = bookmarks[j];
                            rec.folderId = targetFolderId;
                            rec.ordering = nextOrdering;
                            nextOrdering++;
                            pending++;
                            this.db.replaceBookmarkByUrl(rec).catch((error: BusinessError) => {
                                console.error(`move bookmark failed: ${error.message}`);
                            });
                            break;
                        }
                    }
                }
                else {
                    const folderId = Number(key.substring(1));
                    // 目标在所选文件夹内部（或就是它）时跳过，避免目录成环（原版 k1.H 等价）
                    const createsCycle = await this.isFolderInsideOf(targetFolderId, folderId);
                    if (createsCycle) {
                        continue;
                    }
                    for (let j = 0; j < folders.length; j++) {
                        if (folders[j].id === folderId && folderId !== targetFolderId) {
                            const rec = folders[j];
                            rec.parentId = targetFolderId;
                            rec.ordering = nextOrdering;
                            nextOrdering++;
                            pending++;
                            this.db.replaceBookmarkFolderById(rec).catch((error: BusinessError) => {
                                console.error(`move folder failed: ${error.message}`);
                            });
                            break;
                        }
                    }
                }
            }
            this.exitSelection();
            if (pending > 0) {
                setTimeout(() => {
                    this.reload();
                }, 150);
            }
            else {
                this.reload();
            }
        }).catch((error: BusinessError) => {
            console.error(`move selected failed: ${error.message}`);
        });
    }
    // ===== HTML 导入/导出（e0.K3/I3 → k1.B/Q 1:1）=====
    // K3：选择 text/html → 解析合并 → b4：>0 toast「%1$d 个书签已导入」，否则「无法导入」
    private importBookmarksHtml(): void {
        const context = this.getUIContext().getHostContext();
        if (context === undefined) {
            return;
        }
        const docPicker = new picker.DocumentViewPicker(context as common.UIAbilityContext);
        const options = new picker.DocumentSelectOptions();
        options.maxSelectNumber = 1;
        docPicker.select(options).then((uris: string[]) => {
            if (uris === undefined || uris === null || uris.length === 0) {
                return;
            }
            this.loading = true;
            try {
                const file = fileIo.openSync(uris[0], fileIo.OpenMode.READ_ONLY);
                let html = '';
                try {
                    const stat = fileIo.statSync(file.fd);
                    const buf = new ArrayBuffer(stat.size);
                    fileIo.readSync(file.fd, buf);
                    html = util.TextDecoder.create('utf-8').decodeToString(new Uint8Array(buf));
                }
                finally {
                    fileIo.closeSync(file);
                }
                const tree = parseBookmarksHtml(html);
                const count = tree.bookmarks.length;
                BackupManager.getInstance().importBookmarksHtml(html).then(() => {
                    this.loading = false;
                    this.reload();
                    if (count > 0) {
                        this.toastMsg(`${count} 个书签已导入`);
                    }
                    else {
                        this.toastMsg('无法导入');
                    }
                }).catch((error: BusinessError) => {
                    this.loading = false;
                    console.error(`import bookmarks failed: ${error.message}`);
                    this.toastMsg('无法导入');
                });
            }
            catch (error) {
                this.loading = false;
                const err = error as BusinessError;
                console.error(`read bookmark html failed: ${err.code} ${err.message}`);
                this.toastMsg('无法导入');
            }
        }).catch((error: BusinessError) => {
            console.error(`pick bookmark html failed: ${error.message}`);
        });
    }
    // I3：建「Uia_书签_yyyyMMdd.html」→ 写 HTML → a4：0 书签 toast「没有书签~」，
    // 否则弹「提示 / 书签备份到：%1$s」
    private exportBookmarksHtml(): void {
        const context = this.getUIContext().getHostContext();
        if (context === undefined) {
            return;
        }
        const docPicker = new picker.DocumentViewPicker(context as common.UIAbilityContext);
        const options = new picker.DocumentSaveOptions();
        options.newFileNames = [`Uia_书签_${formatDateStamp(new Date())}.html`];
        options.fileSuffixChoices = ['.html'];
        docPicker.save(options).then((uris: string[]) => {
            if (uris === undefined || uris === null || uris.length === 0) {
                return;
            }
            this.loading = true;
            BackupManager.getInstance().listBookmarksForExport().then((html: string) => {
                const bookmarkCount = parseBookmarksHtml(html).bookmarks.length;
                try {
                    const target = fileIo.openSync(uris[0], fileIo.OpenMode.WRITE_ONLY | fileIo.OpenMode.TRUNC);
                    try {
                        fileIo.writeSync(target.fd, html);
                    }
                    finally {
                        fileIo.closeSync(target);
                    }
                    this.loading = false;
                    if (bookmarkCount === 0) {
                        this.toastMsg('没有书签~');
                        return;
                    }
                    showViaConfirm(this.getUIContext(), {
                        title: { "id": 16777279, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                        message: `书签备份到：${uris[0]}`,
                        primaryButton: {
                            value: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            action: () => {
                            }
                        }
                    });
                }
                catch (error) {
                    this.loading = false;
                    const err = error as BusinessError;
                    console.error(`write bookmark html failed: ${err.code} ${err.message}`);
                }
            }).catch((error: BusinessError) => {
                this.loading = false;
                console.error(`build bookmark html failed: ${error.message}`);
            });
        }).catch((error: BusinessError) => {
            console.error(`save bookmark html failed: ${error.message}`);
        });
    }
    // ===== 视图/排序/拖拽 =====
    // 拖拽重排（e0.e ItemTouchHelper：排序=名称顺序或搜索时禁用；仅书签行参与）
    private dragTitle(index: number): string {
        const folders = this.visibleFolders();
        if (index < folders.length) {
            return folders[index].title;
        }
        const item = this.visibleBookmarks()[index - folders.length];
        return item === undefined ? '' : item.title;
    }
    private moveItem(from: number, to: number): void {
        if (this.sortMode === 2 || this.query.trim() !== '') {
            // 原版 e.y：名称顺序排序与搜索态禁用拖拽
            this.reload();
            return;
        }
        const folders = this.visibleFolders();
        if (from < folders.length || to < folders.length) {
            return;
        }
        const fromIdx = from - folders.length;
        const toIdx = to - folders.length;
        const bookmarks = this.visibleBookmarks();
        if (fromIdx < 0 || toIdx < 0 || fromIdx >= bookmarks.length || toIdx >= bookmarks.length || fromIdx === toIdx) {
            return;
        }
        const next: BookmarkRec[] = [];
        for (let i = 0; i < bookmarks.length; i++) {
            next.push(bookmarks[i]);
        }
        const moved = next[fromIdx];
        next.splice(fromIdx, 1);
        next.splice(toIdx, 0, moved);
        const ids: number[] = [];
        for (let i = 0; i < next.length; i++) {
            ids.push(next[i].id);
        }
        this.db.reorderBookmarks(ids).then(() => {
            this.reload();
        }).catch((error: BusinessError) => {
            console.error(`reorder bookmarks failed: ${error.message}`);
        });
    }
    // ===== 数据 =====
    private visibleFolders(): BookmarkFolderRec[] {
        const list = this.sortedFolders();
        return list;
    }
    private visibleBookmarks(): BookmarkRec[] {
        return this.filteredSortedItems();
    }
    private sortedFolders(): BookmarkFolderRec[] {
        const result: BookmarkFolderRec[] = [];
        for (let i = 0; i < this.folders.length; i++) {
            result.push(this.folders[i]);
        }
        if (this.sortMode === 1) {
            result.sort((a: BookmarkFolderRec, b: BookmarkFolderRec): number => b.ordering - a.ordering);
        }
        else if (this.sortMode === 2) {
            result.sort((a: BookmarkFolderRec, b: BookmarkFolderRec): number => a.title.localeCompare(b.title, 'zh'));
        }
        else {
            result.sort((a: BookmarkFolderRec, b: BookmarkFolderRec): number => a.ordering - b.ordering);
        }
        return result;
    }
    // cb.b 比较器：0=ordering 正序（最旧的优先）1=ordering 倒序（最新的优先）2=标题（名称顺序）
    private filteredSortedItems(): BookmarkRec[] {
        const keyword = this.query.trim().toLowerCase();
        let list: BookmarkRec[] = [];
        if (keyword === '') {
            for (let i = 0; i < this.items.length; i++) {
                list.push(this.items[i]);
            }
        }
        else {
            for (let i = 0; i < this.items.length; i++) {
                const item = this.items[i];
                if (item.title.toLowerCase().includes(keyword) || item.url.toLowerCase().includes(keyword)) {
                    list.push(item);
                }
            }
        }
        if (this.sortMode === 1) {
            list = list.sort((a: BookmarkRec, b: BookmarkRec): number => b.ordering - a.ordering);
        }
        else if (this.sortMode === 2) {
            list = list.sort((a: BookmarkRec, b: BookmarkRec): number => a.title.localeCompare(b.title, 'zh'));
        }
        else {
            list = list.sort((a: BookmarkRec, b: BookmarkRec): number => a.ordering - b.ordering);
        }
        return list;
    }
    private folderChildCount(folderId: number): number {
        return this.folderItemCounts.get(folderId) ?? 0;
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
    private toastMsg(message: string): void {
        this.getUIContext().getPromptAction().showToast({ message: message, duration: TOAST_SHORT });
    }
    // 视图/排序持久化（原版 w9.l h(viewMode)/n1(sortMode) 设置位）
    private async loadUiPrefs(): Promise<void> {
        const context = this.getUIContext().getHostContext();
        if (context === undefined) {
            return;
        }
        try {
            this.uiStore = await preferences.getPreferences(context, UI_PREF_NAME);
            const sort = await this.uiStore.get(KEY_SORT_MODE, 0);
            const detail = await this.uiStore.get(KEY_DETAIL_MODE, false);
            if (typeof sort === 'number') {
                this.sortMode = sort;
            }
            if (typeof detail === 'boolean') {
                this.detailMode = detail;
            }
        }
        catch (error) {
            const err = error as BusinessError;
            console.error(`load bookmark ui prefs failed: ${err.message}`);
        }
    }
    private persistUiPrefs(): void {
        if (this.uiStore === null) {
            return;
        }
        this.uiStore.put(KEY_SORT_MODE, this.sortMode).catch((error: BusinessError) => {
            console.error(`put sort mode failed: ${error.message}`);
        });
        this.uiStore.put(KEY_DETAIL_MODE, this.detailMode).catch((error: BusinessError) => {
            console.error(`put detail mode failed: ${error.message}`);
        });
        this.uiStore.flush().catch((error: BusinessError) => {
            console.error(`flush bookmark ui prefs failed: ${error.message}`);
        });
    }
    // 深链文件夹定位方法（保留给容器页显式调用）
    applyFolderParam(folderId: number, folderName: string): void {
        if (Number.isNaN(folderId) || folderId === this.currentFolderId) {
            return;
        }
        this.currentFolderId = folderId;
        this.folderStack = [new FolderStackEntry(folderId, folderName)];
        this.reload();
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
            });
        }, TextInput);
    }
    dragItemBuilder(title: string, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width(200);
            Column.height(40);
            Column.padding({ left: 12, right: 12 });
            Column.justifyContent(FlexAlign.Center);
            Column.borderRadius(8);
            Column.backgroundColor({ "id": 16777931, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(title);
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
        }, Text);
        Text.pop();
        Column.pop();
    }
    private currentFolderTitle(): string {
        if (this.folderStack.length === 0) {
            return '';
        }
        return this.folderStack[this.folderStack.length - 1].title;
    }
    // 原版文件夹层级：进入子文件夹（fp %1$s 文件夹），返回上级或退出页面
    private enterFolder(folder: BookmarkFolderRec): void {
        this.folderStack.push(new FolderStackEntry(folder.id, folder.title));
        this.currentFolderId = folder.id;
        this.query = '';
        this.reload();
    }
    private navigateBack(): void {
        if (this.folderStack.length > 0) {
            this.folderStack.pop();
            const parent = this.folderStack.length > 0 ? this.folderStack[this.folderStack.length - 1] : null;
            this.currentFolderId = parent !== null ? parent.id : 0;
            this.reload();
            return;
        }
        this.onRequestPop();
    }
    private reload(): void {
        this.db.listBookmarks(this.currentFolderId).then((items: BookmarkRec[]) => {
            this.items = items;
        }).catch((error: BusinessError) => {
            console.error(`list bookmarks failed: ${error.message}`);
        });
        this.db.listBookmarkFolders(this.currentFolderId).then((folders: BookmarkFolderRec[]) => {
            this.folders = folders;
            const folderIds: number[] = [];
            for (let i = 0; i < folders.length; i++) {
                folderIds.push(folders[i].id);
            }
            return this.db.countBookmarkItemsByFolder(folderIds);
        }).then((counts: Map<number, number>) => {
            this.folderItemCounts = counts;
        }).catch((error: BusinessError) => {
            console.error(`list folder counts failed: ${error.message}`);
        });
    }
    public updateStateVars(params) {
        if (params === undefined) {
            return;
        }
        if ("backController" in params) {
            this.updateParam("backController", params.backController);
        }
        if ("folderParamId" in params) {
            this.updateParam("folderParamId", params.folderParamId);
        }
        if ("folderParamName" in params) {
            this.updateParam("folderParamName", params.folderParamName);
        }
    }
    rerender() {
        this.updateDirtyElements();
    }
}
// 原版 z8.t1.d（yyyyMMdd）
function formatDateStamp(date: Date): string {
    const y = date.getFullYear().toString();
    const m = date.getMonth() + 1;
    const d = date.getDate();
    const mm = m < 10 ? `0${m}` : m.toString();
    const dd = d < 10 ? `0${d}` : d.toString();
    return `${y}${mm}${dd}`;
}
class BookmarkEditOverlay extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.initParam("bookmark", (params && "bookmark" in params) ? params.bookmark : null);
        this.initParam("folderId", (params && "folderId" in params) ? params.folderId : 0);
        this.onClose = "onClose" in params ? params.onClose : () => { };
        this.onSaved = "onSaved" in params ? params.onSaved : () => { };
        this.name = '';
        this.address = '';
        this.db = BrowserDb.getInstance();
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.resetParam("bookmark", (params && "bookmark" in params) ? params.bookmark : null);
        this.resetParam("folderId", (params && "folderId" in params) ? params.folderId : 0);
        this.onClose = "onClose" in params ? params.onClose : () => { };
        this.onSaved = "onSaved" in params ? params.onSaved : () => { };
        this.name = '';
        this.address = '';
    }
    @Param
    readonly bookmark: BookmarkRec | null;
    @Param
    readonly folderId: number;
    @Event
    onClose: () => void;
    @Event
    onSaved: () => void;
    @Local
    name: string;
    @Local
    address: string;
    private db: BrowserDb;
    aboutToAppear(): void {
        if (this.bookmark !== null) {
            this.name = this.bookmark.title;
            this.address = this.bookmark.url;
        }
    }
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.height('100%');
            Column.justifyContent(FlexAlign.Center);
            Column.backgroundColor('rgba(0,0,0,0.4)');
            Column.transition(dimTransition(240));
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
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(this.bookmark !== null && this.bookmark.id === -1
                ? { "id": 16777472, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777394, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create({ space: 8 });
            Column.alignItems(HorizontalAlign.Start);
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777469, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(12);
            Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            TextInput.create({ text: this.name });
            TextInput.height(40);
            TextInput.fontSize(14);
            TextInput.backgroundColor({ "id": 16777931, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.caretColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.onChange((value: string) => {
                this.name = value;
            });
        }, TextInput);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777229, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(12);
            Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            TextInput.create({ text: this.address });
            TextInput.height(40);
            TextInput.fontSize(14);
            TextInput.backgroundColor({ "id": 16777931, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.caretColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.onChange((value: string) => {
                this.address = value;
            });
        }, TextInput);
        Column.pop();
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
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/BookmarkPage.ets", line: 1541, col: 11 });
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
                    let componentCall = new UiaDialogButton(this, { label: { "id": 16777793, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, onAction: () => {
                            this.save();
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/BookmarkPage.ets", line: 1544, col: 11 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777793, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                this.save();
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        label: { "id": 16777793, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                    });
                }
            }, { name: "UiaDialogButton" });
        }
        Row.pop();
        Column.pop();
        Column.pop();
    }
    private save(): void {
        const name = this.name.trim();
        const address = this.address.trim();
        if (name === '' || address === '') {
            this.getUIContext().getPromptAction().showToast({ message: { "id": 16777444, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: TOAST_SHORT });
            return;
        }
        const url = /^https?:\/\//i.test(address) ? address : `https://${address}`;
        if (this.bookmark !== null && this.bookmark.id === -1) {
            this.db.addBookmark(name, url, this.folderId).then(() => {
                this.onSaved();
            }).catch((error: BusinessError) => {
                console.error(`add bookmark failed: ${error.message}`);
            });
            return;
        }
        if (this.bookmark !== null) {
            this.db.updateBookmark(this.bookmark.id, name, url).then(() => {
                this.onSaved();
            }).catch((error: BusinessError) => {
                console.error(`update bookmark failed: ${error.message}`);
            });
        }
    }
    public updateStateVars(params) {
        if (params === undefined) {
            return;
        }
        if ("bookmark" in params) {
            this.updateParam("bookmark", params.bookmark);
        }
        if ("folderId" in params) {
            this.updateParam("folderId", params.folderId);
        }
    }
    rerender() {
        this.updateDirtyElements();
    }
}
class NewFolderOverlay extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.initParam("renameTarget", (params && "renameTarget" in params) ? params.renameTarget : null);
        this.onClose = "onClose" in params ? params.onClose : () => { };
        this.onSaved = "onSaved" in params ? params.onSaved : () => { };
        this.name = '';
        this.db = BrowserDb.getInstance();
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.resetParam("renameTarget", (params && "renameTarget" in params) ? params.renameTarget : null);
        this.onClose = "onClose" in params ? params.onClose : () => { };
        this.onSaved = "onSaved" in params ? params.onSaved : () => { };
        this.name = '';
    }
    @Param
    readonly renameTarget: BookmarkFolderRec | null;
    @Event
    onClose: () => void;
    @Event
    onSaved: () => void;
    @Local
    name: string;
    private db: BrowserDb;
    aboutToAppear(): void {
        if (this.renameTarget !== null) {
            this.name = this.renameTarget.title;
        }
    }
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.height('100%');
            Column.justifyContent(FlexAlign.Center);
            Column.backgroundColor('rgba(0,0,0,0.4)');
            Column.transition(dimTransition(240));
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
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(this.renameTarget !== null ? { "id": 16777393, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777475, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            TextInput.create({ placeholder: { "id": 16777469, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, text: this.name });
            TextInput.height(40);
            TextInput.fontSize(14);
            TextInput.backgroundColor({ "id": 16777931, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.caretColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.onChange((value: string) => {
                this.name = value;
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
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/BookmarkPage.ets", line: 1626, col: 11 });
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
                    let componentCall = new UiaDialogButton(this, { label: { "id": 16777793, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, onAction: () => {
                            this.save();
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/BookmarkPage.ets", line: 1629, col: 11 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777793, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                this.save();
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        label: { "id": 16777793, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                    });
                }
            }, { name: "UiaDialogButton" });
        }
        Row.pop();
        Column.pop();
        Column.pop();
    }
    private save(): void {
        const name = this.name.trim();
        if (name === '') {
            this.getUIContext().getPromptAction().showToast({ message: { "id": 16777444, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: TOAST_SHORT });
            return;
        }
        if (this.renameTarget !== null) {
            this.db.renameBookmarkFolder(this.renameTarget.id, name).then(() => {
                this.onSaved();
            }).catch((error: BusinessError) => {
                console.error(`rename folder failed: ${error.message}`);
            });
            return;
        }
        this.db.addBookmarkFolder(name, 0).then(() => {
            this.onSaved();
        }).catch((error: BusinessError) => {
            console.error(`add folder failed: ${error.message}`);
        });
    }
    public updateStateVars(params) {
        if (params === undefined) {
            return;
        }
        if ("renameTarget" in params) {
            this.updateParam("renameTarget", params.renameTarget);
        }
    }
    rerender() {
        this.updateDirtyElements();
    }
}
class FolderPickerOverlay extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.onClose = "onClose" in params ? params.onClose : () => { };
        this.onPicked = "onPicked" in params ? params.onPicked : (folderId: number) => { };
        this.folders = [];
        this.db = BrowserDb.getInstance();
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.onClose = "onClose" in params ? params.onClose : () => { };
        this.onPicked = "onPicked" in params ? params.onPicked : (folderId: number) => { };
        this.folders = [];
    }
    @Event
    onClose: () => void;
    @Event
    onPicked: (folderId: number) => void;
    @Local
    folders: BookmarkFolderRec[];
    private db: BrowserDb;
    aboutToAppear(): void {
        this.db.listAllBookmarkFolders().then((folders: BookmarkFolderRec[]) => {
            this.folders = folders;
        }).catch((error: BusinessError) => {
            console.error(`list all folders failed: ${error.message}`);
        });
    }
    // 目录深度（缩进用）：沿 parentId 上溯
    private depthOf(folder: BookmarkFolderRec): number {
        let depth = 0;
        let currentId = folder.parentId;
        let guard = 0;
        while (currentId !== 0 && guard < 32) {
            guard++;
            let found = false;
            for (let i = 0; i < this.folders.length; i++) {
                if (this.folders[i].id === currentId) {
                    currentId = this.folders[i].parentId;
                    found = true;
                    break;
                }
            }
            if (!found) {
                break;
            }
            depth++;
        }
        return depth;
    }
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.height('100%');
            Column.justifyContent(FlexAlign.Center);
            Column.backgroundColor('rgba(0,0,0,0.4)');
            Column.transition(dimTransition(240));
            Column.onClick(() => {
                this.onClose();
            });
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create({ space: 12 });
            Column.width('100%');
            Column.padding(20);
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create('移动至…');
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            List.create();
            List.width('100%');
            List.height(260);
            List.borderRadius(8);
            List.backgroundColor({ "id": 16777931, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        }, List);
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
                    Text.create({ "id": 16777318, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.fontSize(14);
                    Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.width('100%');
                    Text.height(40);
                    Text.padding({ left: 12, right: 12 });
                    Text.maxLines(1);
                    Text.onClick(() => {
                        this.onPicked(0);
                    });
                }, Text);
                Text.pop();
                ListItem.pop();
            };
            this.observeComponentCreation2(itemCreation2, ListItem);
            ListItem.pop();
        }
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            ForEach.create();
            const forEachItemGenFunction = _item => {
                const folder = _item;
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
                            Row.create({ space: 8 });
                            Row.width('100%');
                            Row.height(40);
                            Row.padding({ left: 12 + this.depthOf(folder) * 18, right: 12 });
                            Row.onClick(() => {
                                this.onPicked(folder.id);
                            });
                        }, Row);
                        {
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                if (isInitialRender) {
                                    let componentCall = new AppIcon(this, { icon: { "id": 125831897, "type": 40000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 18, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/BookmarkPage.ets", line: 1736, col: 17 });
                                    ViewV2.create(componentCall);
                                    let paramsLambda = () => {
                                        return {
                                            icon: { "id": 125831897, "type": 40000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                            iconSize: 18,
                                            iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                        };
                                    };
                                    componentCall.paramsGenerator_ = paramsLambda;
                                }
                                else {
                                    this.updateStateVarsOfChildByElmtId(elmtId, {
                                        icon: { "id": 125831897, "type": 40000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 18, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                    });
                                }
                            }, { name: "AppIcon" });
                        }
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            Text.create(folder.title);
                            Text.fontSize(14);
                            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                            Text.maxLines(1);
                            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                        }, Text);
                        Text.pop();
                        Row.pop();
                        ListItem.pop();
                    };
                    this.observeComponentCreation2(itemCreation2, ListItem);
                    ListItem.pop();
                }
            };
            this.forEachUpdateFunction(elmtId, this.folders, forEachItemGenFunction, (folder: BookmarkFolderRec) => `fp${folder.id}`, false, false);
        }, ForEach);
        ForEach.pop();
        List.pop();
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
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/BookmarkPage.ets", line: 1758, col: 11 });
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
        Row.pop();
        Column.pop();
        Column.pop();
    }
    rerender() {
        this.updateDirtyElements();
    }
}
