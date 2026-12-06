if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import type { BusinessError } from "@ohos:base";
import display from "@ohos:display";
import type window from "@ohos:window";
import type { BookmarkRec, BookmarkFolderRec } from '../common/Types';
import { BrowserDb } from "@normalized:N&&&entry/src/main/ets/common/Database&";
import { dialogTransition } from "@normalized:N&&&entry/src/main/ets/common/Transitions&";
import { ViaIcon } from "@normalized:N&&&entry/src/main/ets/components/ViaIcon&";
import { UiaDialogButton } from "@normalized:N&&&entry/src/main/ets/components/UiaDialogButton&";
// 原版 a8/k.T1()（a8/k.java:197-206）：
//   int iMin  = min(g6.y.p(I())*4/5, g6.y.h(I(), 450.0f));   // 宽
//   int iMin2 = min(g6.y.p(I())*4/5, g6.y.h(I(), 600.0f));   // 高
//   Z2().getWindow().setLayout(iMin, iMin2);
// g6.y.p = 屏宽 px、g6.y.h = dp→px；这里统一换算成 vp（与窗口 rect 一致，兼容分屏/悬浮窗）。
function a8kWindowSizeVp(): number[] {
    try {
        let wPx = 0;
        let hPx = 0;
        const win = AppStorage.get<window.Window>('mainWindow');
        if (win !== undefined) {
            const rect = win.getWindowProperties().windowRect;
            wPx = rect.width;
            hPx = rect.height;
        }
        if (wPx <= 0 || hPx <= 0) {
            const d = display.getDefaultDisplaySync();
            wPx = d.width;
            hPx = d.height;
        }
        const density = display.getDefaultDisplaySync().densityPixels;
        if (density <= 0 || wPx <= 0) {
            return [288, 480];
        }
        const wVp = wPx / density;
        const hVp = hPx / density;
        return [Math.min(wVp * 4 / 5, 450), Math.min(hVp * 4 / 5, 600)];
    }
    catch (error) {
        const err = error as BusinessError;
        console.error(`resolve dialog size failed: ${err.code}`);
        return [288, 480];
    }
}
// 原版 a8/k.java（extends k8/a.java DialogFragment）：书签快捷选择对话框。
// 入口：k6.W9()（k6.java:6224-6227，P9 case2 长按「书签」）
//   与 k6.ra case30（k6.java:8357-8359，工具栏动作 30），
//   动作文案 hb/v4.java:127-128 = x7.u.H9 = pn「打开书签对话框」。
//
// 原版结构（a8/k.java）：
//   · X1()：F0 = 标题 TextView（x7.p.H1，Typeface.DEFAULT_BOLD）；E0 = 空态 TextView（r3.e 写入
//     "¯\\_(ツ)_/¯"）；D0 = RecyclerView 名单；R = 右上角 ImageView，点击 q3() 进书签管理
//   · k3(folderId)：非根目录先插「..」上级（标题字面量 ".."，跳 parentFolderId），
//     再文件夹（o9.a）、再书签（o9.b）；无搜索框
//   · j3()：标题 = 根目录 j「书签」，否则文件夹名，空标题回退 bh=a0i「无标题」
//   · l3()：点文件夹 → n3(该 id) 下钻；点书签 → l8.a(url,0) 并 X2() 关闭，
//     onDismiss 回传 result → k6.K3 → k6.Ra(url) → Ta/Ua 在当前标签打开
//   · T1()：窗口 = min(屏宽*4/5, 450dp) × min(屏高*4/5, 600dp)
//   · 排序 cb/b.c：先「..」再文件夹再书签
// 对话框条目：文件夹 / 「..」上级 / 书签
export class PickerEntry {
    isFolder: boolean = false;
    isParent: boolean = false;
    title: string = '';
    url: string = '';
    // 文件夹 id 或书签 id（用于稳定 key）
    id: number = 0;
}
export class BookmarkPickerDialog extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.initParam("initialFolderId", (params && "initialFolderId" in params) ? params.initialFolderId : 0);
        this.onPickUrl = "onPickUrl" in params ? params.onPickUrl : (url: string): void => {
        };
        this.onDismiss = "onDismiss" in params ? params.onDismiss : (): void => {
        };
        this.db = BrowserDb.getInstance();
        this.currentFolderId = 0;
        this.folderChain = [];
        this.entries = [];
        this.dialogWidthVp = 288;
        this.dialogHeightVp = 480;
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.resetParam("initialFolderId", (params && "initialFolderId" in params) ? params.initialFolderId : 0);
        this.onPickUrl = "onPickUrl" in params ? params.onPickUrl : (url: string): void => {
        };
        this.onDismiss = "onDismiss" in params ? params.onDismiss : (): void => {
        };
        this.currentFolderId = 0;
        this.folderChain = [];
        this.entries = [];
        this.dialogWidthVp = 288;
        this.dialogHeightVp = 480;
    }
    // 初始文件夹（原版 p3(bundle.folder)；W9() 走 o3() 无参 → 根目录）
    @Param
    readonly initialFolderId: number;
    // 选中书签后回调（原版 l3 → onDismiss result → k6.K3 → k6.Ra）
    @Event
    onPickUrl: (url: string) => void;
    @Event
    onDismiss: () => void;
    private db: BrowserDb;
    @Local
    currentFolderId: number;
    // 从根到当前文件夹的路径（用于「..」上级与标题）
    @Local
    folderChain: BookmarkFolderRec[];
    @Local
    entries: PickerEntry[];
    // 原版 a8/k.T1()：窗口 = min(屏宽*4/5,450dp) × min(屏高*4/5,600dp)
    @Local
    dialogWidthVp: number;
    @Local
    dialogHeightVp: number;
    aboutToAppear(): void {
        const size: number[] = a8kWindowSizeVp();
        this.dialogWidthVp = size[0];
        this.dialogHeightVp = size[1];
        this.currentFolderId = this.initialFolderId;
        this.openFolder(this.initialFolderId);
    }
    // 原版 n3(folderId)：切到指定文件夹并按 parentId 重建路径后重载条目
    private openFolder(folderId: number): void {
        this.currentFolderId = folderId;
        this.buildChain(folderId).then((chain: BookmarkFolderRec[]) => {
            this.folderChain = chain;
            this.reloadEntries();
        }).catch((error: BusinessError) => {
            console.error(`walk bookmark folders failed: ${error.message}`);
            this.folderChain = [];
            this.reloadEntries();
        });
    }
    // 原版 o9.a.d()（parentFolderId）逐级上溯到根（根 id = 0）
    private async buildChain(folderId: number): Promise<BookmarkFolderRec[]> {
        const chain: BookmarkFolderRec[] = [];
        let cursor: number = folderId;
        let guard: number = 0;
        while (cursor !== 0 && guard < 32) {
            const rec: BookmarkFolderRec | null = await this.db.getBookmarkFolder(cursor);
            if (rec === null) {
                break;
            }
            chain.unshift(rec);
            cursor = rec.parentId;
            guard = guard + 1;
        }
        return chain;
    }
    // 原版 k3：组装当前文件夹条目（「..」上级 + 文件夹 + 书签）
    private reloadEntries(): void {
        const folderId: number = this.currentFolderId;
        this.db.listBookmarkFolders(folderId).then((folders: BookmarkFolderRec[]) => {
            this.db.listBookmarks(folderId).then((marks: BookmarkRec[]) => {
                const list: PickerEntry[] = [];
                if (folderId !== 0) {
                    const parent: PickerEntry = new PickerEntry();
                    parent.isFolder = true;
                    parent.isParent = true;
                    parent.title = '..';
                    list.push(parent);
                }
                for (let i = 0; i < folders.length; i++) {
                    const f: BookmarkFolderRec = folders[i];
                    const e: PickerEntry = new PickerEntry();
                    e.isFolder = true;
                    e.title = f.title;
                    e.id = f.id;
                    list.push(e);
                }
                for (let i = 0; i < marks.length; i++) {
                    const m: BookmarkRec = marks[i];
                    const e: PickerEntry = new PickerEntry();
                    e.isFolder = false;
                    e.title = m.title;
                    e.url = m.url;
                    e.id = m.id;
                    list.push(e);
                }
                this.entries = list;
            }).catch((error: BusinessError) => {
                console.error(`load bookmarks failed: ${error.message}`);
                this.entries = [];
            });
        }).catch((error: BusinessError) => {
            console.error(`load bookmark folders failed: ${error.message}`);
            this.entries = [];
        });
    }
    // 原版 j3：根目录标题 = j「书签」；文件夹标题为空回退 a0i「无标题」
    private dialogTitle(): string {
        if (this.folderChain.length === 0) {
            return '书签';
        }
        const cur: BookmarkFolderRec = this.folderChain[this.folderChain.length - 1];
        return cur.title.trim() === '' ? '无标题' : cur.title;
    }
    // 原版 l3：文件夹（含「..」）→ 下钻/回上级；书签 → 回调关闭
    private onEntryTap(entry: PickerEntry): void {
        if (entry.isFolder) {
            if (entry.isParent) {
                if (this.folderChain.length <= 1) {
                    this.openFolder(0);
                    return;
                }
                this.openFolder(this.folderChain[this.folderChain.length - 2].id);
                return;
            }
            this.openFolder(entry.id);
            return;
        }
        if (entry.url !== '') {
            this.onPickUrl(entry.url);
        }
    }
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width(this.dialogWidthVp);
            Column.height(this.dialogHeightVp);
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 标题（原版 F0 / x7.p.H1：16sp 加粗单行）
            Text.create(this.dialogTitle());
            // 标题（原版 F0 / x7.p.H1：16sp 加粗单行）
            Text.fontSize(16);
            // 标题（原版 F0 / x7.p.H1：16sp 加粗单行）
            Text.fontWeight(FontWeight.Bold);
            // 标题（原版 F0 / x7.p.H1：16sp 加粗单行）
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            // 标题（原版 F0 / x7.p.H1：16sp 加粗单行）
            Text.maxLines(1);
            // 标题（原版 F0 / x7.p.H1：16sp 加粗单行）
            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
            // 标题（原版 F0 / x7.p.H1：16sp 加粗单行）
            Text.width('100%');
            // 标题（原版 F0 / x7.p.H1：16sp 加粗单行）
            Text.padding({ left: 16, right: 16, top: 12, bottom: 8 });
        }, Text);
        // 标题（原版 F0 / x7.p.H1：16sp 加粗单行）
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.entries.length === 0) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        // 原版 r3.e：空态文案 "¯\\_(ツ)_/¯"
                        Text.create('¯\\_(ツ)_/¯');
                        // 原版 r3.e：空态文案 "¯\\_(ツ)_/¯"
                        Text.fontSize(14);
                        // 原版 r3.e：空态文案 "¯\\_(ツ)_/¯"
                        Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        // 原版 r3.e：空态文案 "¯\\_(ツ)_/¯"
                        Text.width('100%');
                        // 原版 r3.e：空态文案 "¯\\_(ツ)_/¯"
                        Text.textAlign(TextAlign.Center);
                        // 原版 r3.e：空态文案 "¯\\_(ツ)_/¯"
                        Text.padding({ top: 32, bottom: 32 });
                    }, Text);
                    // 原版 r3.e：空态文案 "¯\\_(ツ)_/¯"
                    Text.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        List.create();
                        List.width('100%');
                        List.layoutWeight(1);
                        List.scrollBar(BarState.Auto);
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
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        Row.create({ space: 12 });
                                        Row.width('100%');
                                        Row.padding({ left: 16, right: 16, top: 10, bottom: 10 });
                                        Row.onClick(() => {
                                            this.onEntryTap(entry);
                                        });
                                    }, Row);
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        If.create();
                                        // 原版 cb/a 行：文件夹用文件夹图标（x7.o.f13721e0），书签用站点 favicon
                                        if (entry.isFolder) {
                                            this.ifElseBranchUpdateFunction(0, () => {
                                                {
                                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                                        if (isInitialRender) {
                                                            let componentCall = new ViaIcon(this, { icon: { "id": 16777975, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 22, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/BookmarkPickerDialog.ets", line: 222, col: 19 });
                                                            ViewV2.create(componentCall);
                                                            let paramsLambda = () => {
                                                                return {
                                                                    icon: { "id": 16777975, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                                                    iconSize: 22,
                                                                    iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                                                };
                                                            };
                                                            componentCall.paramsGenerator_ = paramsLambda;
                                                        }
                                                        else {
                                                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                                                icon: { "id": 16777975, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 22, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                                            });
                                                        }
                                                    }, { name: "ViaIcon" });
                                                }
                                            });
                                        }
                                        else {
                                            this.ifElseBranchUpdateFunction(1, () => {
                                                {
                                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                                        if (isInitialRender) {
                                                            let componentCall = new ViaIcon(this, { icon: { "id": 16778024, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 22, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/BookmarkPickerDialog.ets", line: 224, col: 19 });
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
                                                    }, { name: "ViaIcon" });
                                                }
                                            });
                                        }
                                    }, If);
                                    If.pop();
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        Column.create({ space: 2 });
                                        Column.layoutWeight(1);
                                        Column.alignItems(HorizontalAlign.Start);
                                    }, Column);
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        Text.create(entry.title.trim() === '' ? '无标题' : entry.title);
                                        Text.fontSize(14);
                                        Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                        Text.maxLines(1);
                                        Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                                        Text.width('100%');
                                        Text.textAlign(TextAlign.Start);
                                    }, Text);
                                    Text.pop();
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        If.create();
                                        if (!entry.isFolder && entry.url !== '') {
                                            this.ifElseBranchUpdateFunction(0, () => {
                                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                                    Text.create(entry.url);
                                                    Text.fontSize(12);
                                                    Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                                    Text.maxLines(1);
                                                    Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                                                    Text.width('100%');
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
                                    Row.pop();
                                    ListItem.pop();
                                };
                                this.observeComponentCreation2(itemCreation2, ListItem);
                                ListItem.pop();
                            }
                        };
                        this.forEachUpdateFunction(elmtId, this.entries, forEachItemGenFunction, (entry: PickerEntry) => `${entry.isFolder ? 'f' : 'b'}${entry.id}_${entry.isParent ? 'up' : ''}`, false, false);
                    }, ForEach);
                    ForEach.pop();
                    List.pop();
                });
            }
        }, If);
        If.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 原版无按钮，靠外点/返回键取消；此处给出显式取消入口
            Row.create();
            // 原版无按钮，靠外点/返回键取消；此处给出显式取消入口
            Row.width('100%');
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Blank.create();
        }, Blank);
        Blank.pop();
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new UiaDialogButton(this, { label: '关闭', onAction: () => {
                            this.onDismiss();
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/BookmarkPickerDialog.ets", line: 262, col: 9 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: '关闭',
                            onAction: () => {
                                this.onDismiss();
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        label: '关闭'
                    });
                }
            }, { name: "UiaDialogButton" });
        }
        // 原版无按钮，靠外点/返回键取消；此处给出显式取消入口
        Row.pop();
        Column.pop();
    }
    public updateStateVars(params) {
        if (params === undefined) {
            return;
        }
        if ("initialFolderId" in params) {
            this.updateParam("initialFolderId", params.initialFolderId);
        }
    }
    rerender() {
        this.updateDirtyElements();
    }
}
