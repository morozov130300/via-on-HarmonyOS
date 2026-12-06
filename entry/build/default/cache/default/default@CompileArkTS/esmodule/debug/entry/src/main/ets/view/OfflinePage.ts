if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { TOAST_SHORT } from "@normalized:N&&&entry/src/main/ets/common/ToastDuration&";
import { RecordBackController } from "@normalized:N&&&entry/src/main/ets/view/RecordTypes&";
import { UiInsets } from "@normalized:N&&&entry/src/main/ets/common/Immersive&";
import { UiaDialogButton } from "@normalized:N&&&entry/src/main/ets/components/UiaDialogButton&";
import { AppIcon } from "@normalized:N&&&entry/src/main/ets/components/AppIcon&";
import { TabStore } from "@normalized:N&&&entry/src/main/ets/common/TabStore&";
import { ZipStoreWriter } from "@normalized:N&&&entry/src/main/ets/common/ZipWriter&";
import type common from "@ohos:app.ability.common";
import fileIo from "@ohos:file.fs";
import picker from "@ohos:file.picker";
import filePreview from "@hms:filemanagement.filepreview";
import type { BusinessError } from "@ohos:base";
import systemShare from "@hms:collaboration.systemShare";
import utd from "@ohos:data.uniformTypeDescriptor";
// 原版 eb.s 搜索防抖 200ms（B3：u8.c.a(editText).f(200L)）
const SEARCH_DEBOUNCE_MS: number = 200;
// 原版 n9.d：离线条目（d()名称 / e()大小 / b()时间 / g()isPdf / f()路径）
class OfflineEntry {
    name: string = '';
    path: string = '';
    size: number = 0;
    mtime: number = 0;
    isPdf: boolean = false;
}
// 原版 z8.b0.w（b0.java:753）：≥819.2→KB、≥838860.8→MB、≥858993459.2→GB，%.1f 单位
function formatSize(size: number): string {
    let v = size;
    let unit = 'B';
    if (v >= 858993459.2) {
        v = v / 1024 / 1024 / 1024;
        unit = 'GB';
    }
    else if (v >= 838860.8) {
        v = v / 1024 / 1024;
        unit = 'MB';
    }
    else if (v >= 819.2) {
        v = v / 1024;
        unit = 'KB';
    }
    return `${v.toFixed(1)} ${unit}`;
}
// 原版 z8.t1.d（t1.java:63）：yyyyMMdd
function formatDateStamp(date: Date): string {
    const y = date.getFullYear().toString();
    const m = date.getMonth() + 1;
    const d = date.getDate();
    const mm = m < 10 ? `0${m}` : m.toString();
    const dd = d < 10 ? `0${d}` : d.toString();
    return `${y}${mm}${dd}`;
}
export class OfflinePage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.tabStore = TabStore.getInstance();
        this.insets = UiInsets.getInstance();
        this.initParam("backController", (params && "backController" in params) ? params.backController : new RecordBackController());
        this.onRequestPop = "onRequestPop" in params ? params.onRequestPop : () => { };
        this.items = [];
        this.searchText = '';
        this.editMode = false;
        this.selected = [];
        this.showDelete = false;
        this.deleteCount = 0;
        this.deleteName = '';
        this.showExportDialog = false;
        this.exportPath = '';
        this.pendingDelete = [];
        this.searchTimer = -1;
        this.searchPending = '';
        this.dragAnchorIndex = -1;
        this.dragTargetSelected = false;
        this.dragSnapshot = [];
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.resetParam("backController", (params && "backController" in params) ? params.backController : new RecordBackController());
        this.onRequestPop = "onRequestPop" in params ? params.onRequestPop : () => { };
        this.items = [];
        this.searchText = '';
        this.editMode = false;
        this.selected = [];
        this.showDelete = false;
        this.deleteCount = 0;
        this.deleteName = '';
        this.showExportDialog = false;
        this.exportPath = '';
    }
    private tabStore: TabStore;
    private insets: UiInsets;
    // 容器页（RecordContainerPage）注入：返回拦截回调（原版 eb.s.W()/l() 语义）
    //   true = 已消费返回（退出多选/清空搜索），容器不得 pop
    @Param
    readonly backController: RecordBackController;
    // 容器页注入：请求弹出整个容器页（原版容器 N0().e1() 的等价动作）
    @Event
    onRequestPop: () => void;
    @Local
    items: OfflineEntry[];
    @Local
    searchText: string;
    @Local
    editMode: boolean;
    @Local
    selected: string[];
    // 删除确认弹窗（原版 eb.s s3/t3：fl/fm）
    @Local
    showDelete: boolean;
    @Local
    deleteCount: number;
    @Local
    deleteName: string;
    // 原版 eb.Y2/e3：导出成功弹「导出数据到：%s」对话框（提示 g6），路径为空才 toast「导出成功」(il)
    @Local
    showExportDialog: boolean;
    @Local
    exportPath: string;
    private pendingDelete: OfflineEntry[];
    private searchTimer: number;
    private searchPending: string;
    private offlineDir(): string {
        const context = this.getUIContext().getHostContext() as common.UIAbilityContext;
        return `${context.filesDir}/offline`;
    }
    aboutToAppear(): void {
        // 原版 eb.s.W()（622-633）返回拦截顺序：多选退出 → 清空搜索 → 未消费
        this.backController.handlers.set(2, (): boolean => {
            if (this.editMode) {
                this.editMode = false;
                this.selected = [];
                return true;
            }
            if (this.searchText.length > 0) {
                this.searchText = '';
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
    // 原版 ha.e：扫描 offline 目录（仅 mht/pdf，鸿蒙端另含 html），按 lastModified 降序
    private reload(): void {
        const dir = this.offlineDir();
        if (!fileIo.accessSync(dir)) {
            this.items = [];
            this.pruneSelection();
            return;
        }
        fileIo.listFile(dir).then((names: string[]) => {
            const result: OfflineEntry[] = [];
            for (let i = 0; i < names.length; i++) {
                const path = `${dir}/${names[i]}`;
                const lower = names[i].toLowerCase();
                if (!lower.endsWith('.pdf') && !lower.endsWith('.mht') && !lower.endsWith('.html')) {
                    continue;
                }
                try {
                    const stat = fileIo.statSync(path);
                    const entry = new OfflineEntry();
                    entry.path = path;
                    entry.size = stat.size;
                    entry.mtime = stat.mtime;
                    entry.isPdf = lower.endsWith('.pdf');
                    entry.name = names[i].substring(0, names[i].lastIndexOf('.'));
                    result.push(entry);
                }
                catch (error) {
                    console.error('stat offline file failed');
                }
            }
            result.sort((a: OfflineEntry, b: OfflineEntry): number => {
                if (a.mtime === b.mtime) {
                    return 0;
                }
                return a.mtime > b.mtime ? -1 : 1;
            });
            this.items = result;
            this.pruneSelection();
        }).catch(() => {
            console.error('scan offline dir failed');
        });
    }
    // 删除后同步勾选状态
    private pruneSelection(): void {
        const kept: string[] = [];
        for (let i = 0; i < this.selected.length; i++) {
            if (this.items.some((e: OfflineEntry): boolean => e.path === this.selected[i])) {
                kept.push(this.selected[i]);
            }
        }
        if (kept.length !== this.selected.length) {
            this.selected = kept;
        }
    }
    // 原版 eb.b3：搜索 200ms 防抖
    private onSearchInput(text: string): void {
        this.searchPending = text;
        if (this.searchTimer >= 0) {
            clearTimeout(this.searchTimer);
        }
        this.searchTimer = setTimeout(() => {
            this.searchTimer = -1;
            this.searchText = this.searchPending.trim();
        }, SEARCH_DEBOUNCE_MS);
    }
    private visibleItems(): OfflineEntry[] {
        if (this.searchText === '') {
            return this.items;
        }
        const kw = this.searchText.toLowerCase();
        return this.items.filter((e: OfflineEntry): boolean => e.name.toLowerCase().includes(kw));
    }
    // ===== 选择 =====
    private toggleSelect(path: string): void {
        const index = this.selected.indexOf(path);
        if (index >= 0) {
            this.selected.splice(index, 1);
        }
        else {
            this.selected.push(path);
        }
    }
    private isSelected(path: string): boolean {
        return this.selected.indexOf(path) >= 0;
    }
    // 原版 eb.Z2 S0 分支：全选 ↔ 取消全选
    private toggleSelectAll(): void {
        const visible = this.visibleItems();
        const allSelected = this.selected.length > 0 && this.selected.length === visible.length;
        if (allSelected) {
            this.selected = [];
        }
        else {
            const paths: string[] = [];
            for (let i = 0; i < visible.length; i++) {
                paths.push(visible[i].path);
            }
            this.selected = paths;
        }
    }
    // ===== 拖选（原版 eb.t + l8.b）=====
    private dragAnchorIndex: number;
    private dragTargetSelected: boolean;
    private dragSnapshot: boolean[];
    private rowIndexOf(path: string): number {
        const visible = this.visibleItems();
        for (let i = 0; i < visible.length; i++) {
            if (visible[i].path === path) {
                return i;
            }
        }
        return -1;
    }
    private snapshotSelection(): boolean[] {
        const visible = this.visibleItems();
        const snapshot: boolean[] = [];
        for (let i = 0; i < visible.length; i++) {
            snapshot.push(this.isSelected(visible[i].path));
        }
        return snapshot;
    }
    // 原版 l8.b.r()：区间内统一设为锚点行翻转后的状态，区间外恢复拖选开始时的快照
    private applyDragRange(target: number): void {
        const visible = this.visibleItems();
        if (visible.length === 0) {
            return;
        }
        const from = Math.min(Math.max(this.dragAnchorIndex, 0), visible.length - 1);
        const to = Math.min(Math.max(target, 0), visible.length - 1);
        const lo = Math.min(from, to);
        const hi = Math.max(from, to);
        const next: string[] = [];
        for (let i = 0; i < visible.length; i++) {
            if (i >= lo && i <= hi) {
                if (this.dragTargetSelected) {
                    next.push(visible[i].path);
                }
            }
            else if (this.dragSnapshot[i] === true) {
                next.push(visible[i].path);
            }
        }
        this.selected = next;
    }
    // ===== 打开（原版 eb.C3：0=当前标签 1=新标签 2=后台）=====
    private openEntry(entry: OfflineEntry, mode: number): void {
        // 原版 eb.C3：pdf 一律走内置查看器（za.g 等价 = pdfViewer 路由），不分标签模式
        if (entry.isPdf) {
            this.backController.pushPage('pdfViewer', entry.path);
            return;
        }
        const url = `file://${entry.path}`;
        if (mode === 1) {
            this.tabStore.newTabAt(url, false);
            this.onRequestPop();
        }
        else if (mode === 2) {
            this.tabStore.newTabAt(url, true);
        }
        else {
            this.tabStore.navigate(url);
            this.onRequestPop();
        }
    }
    // ===== 长按菜单（原版 eb.H3/d3）=====
    private showItemMenu(entry: OfflineEntry): void {
        if (this.editMode) {
            this.toggleSelect(entry.path);
            return;
        }
        const sheets: SheetInfo[] = [];
        if (entry.isPdf) {
            sheets.push({
                title: { "id": 16777747, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: (): void => {
                    this.openEntry(entry, 0);
                }
            });
            sheets.push({
                title: { "id": 16777497, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: (): void => {
                    this.openExternal(entry);
                }
            });
        }
        else {
            sheets.push({
                title: { "id": 16777493, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: (): void => {
                    this.openEntry(entry, 2);
                }
            });
            sheets.push({
                title: { "id": 16777494, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: (): void => {
                    this.openEntry(entry, 1);
                }
            });
        }
        sheets.push({
            title: { "id": 16777814, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            action: (): void => {
                this.shareEntry(entry);
            }
        });
        sheets.push({
            title: { "id": 16777406, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            action: (): void => {
                this.exportEntries([entry]);
            }
        });
        sheets.push({
            title: { "id": 16777355, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            action: (): void => {
                this.confirmDelete([entry]);
            }
        });
        ActionSheet.show({
            title: entry.name,
            message: '',
            sheets: sheets
        });
    }
    // 原版 eb.d3 case 2（pdf）：系统选择器打开
    private openExternal(entry: OfflineEntry): void {
        if (!fileIo.accessSync(entry.path)) {
            this.getUIContext().getPromptAction().showToast({
                message: { "id": 16777411, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: TOAST_SHORT
            });
            return;
        }
        const context = this.getUIContext().getHostContext() as common.UIAbilityContext;
        const info: filePreview.PreviewInfo = {
            title: entry.name,
            uri: `file://${entry.path}`,
            mimeType: 'application/pdf'
        };
        filePreview.openPreview(context, info).catch((error: BusinessError) => {
            console.error(`open preview failed: ${error.code} ${error.message}`);
            this.getUIContext().getPromptAction().showToast({
                message: { "id": 16777485, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: TOAST_SHORT
            });
        });
    }
    // 原版 eb.d3 case 7：分享文件
    private shareEntry(entry: OfflineEntry): void {
        if (!fileIo.accessSync(entry.path)) {
            this.getUIContext().getPromptAction().showToast({
                message: { "id": 16777411, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: TOAST_SHORT
            });
            return;
        }
        const shareData: systemShare.SharedData = new systemShare.SharedData({
            utd: utd.UniformDataType.FILE,
            uri: `file://${entry.path}`,
            title: entry.name
        });
        const controller: systemShare.ShareController = new systemShare.ShareController(shareData);
        const context = this.getUIContext().getHostContext() as common.UIAbilityContext;
        controller.show(context, {
            selectionMode: systemShare.SelectionMode.SINGLE,
            previewMode: systemShare.SharePreviewMode.DETAIL
        }).catch(() => {
            console.error('share offline file failed');
        });
    }
    // ===== 删除（原版 eb.s3/t3/g3/j3）=====
    private confirmDelete(entries: OfflineEntry[]): void {
        if (entries.length === 0) {
            return;
        }
        this.pendingDelete = entries;
        this.deleteCount = entries.length;
        this.deleteName = entries[0].name;
        this.showDelete = true;
    }
    private applyDelete(): void {
        this.showDelete = false;
        for (let i = 0; i < this.pendingDelete.length; i++) {
            try {
                fileIo.unlinkSync(this.pendingDelete[i].path);
            }
            catch (error) {
                console.error('delete offline file failed');
            }
        }
        this.pendingDelete = [];
        // 原版 eb.j3：批量删除后退出选择模式
        if (this.deleteCount > 1) {
            this.editMode = false;
            this.selected = [];
        }
        this.deleteCount = 0;
        this.reload();
    }
    // ===== 导出（原版 eb.x3/w3/v3/i3/Y2/e3）=====
    private readAllBytes(path: string): Uint8Array | null {
        try {
            const stat = fileIo.statSync(path);
            const file = fileIo.openSync(path, fileIo.OpenMode.READ_ONLY);
            try {
                const buffer = new ArrayBuffer(stat.size);
                fileIo.readSync(file.fd, buffer);
                return new Uint8Array(buffer);
            }
            finally {
                fileIo.closeSync(file);
            }
        }
        catch (error) {
            console.error('read offline file failed');
            return null;
        }
    }
    private entryExt(entry: OfflineEntry): string {
        const lower = entry.path.toLowerCase();
        if (lower.endsWith('.pdf')) {
            return 'pdf';
        }
        if (lower.endsWith('.mht')) {
            return 'mht';
        }
        return 'html';
    }
    // 原版 eb.x3：单个 → 原文件导出；多个 → 离线页面_yyyyMMdd.zip
    private async exportEntries(entries: OfflineEntry[]): Promise<void> {
        if (entries.length === 0) {
            return;
        }
        try {
            const docPicker = new picker.DocumentViewPicker(this.getUIContext().getHostContext() as common.UIAbilityContext);
            const options = new picker.DocumentSaveOptions();
            let payload: Uint8Array | null = null;
            let saveName = '';
            if (entries.length === 1) {
                const ext = this.entryExt(entries[0]);
                saveName = `${entries[0].name}.${ext}`;
                options.newFileNames = [saveName];
                options.fileSuffixChoices = [`.${ext}`];
                payload = this.readAllBytes(entries[0].path);
            }
            else {
                const ctx = this.getUIContext().getHostContext() as common.UIAbilityContext;
                saveName = `${ctx.resourceManager.getStringSync({ "id": 16777491, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }.id)}_` +
                    `${formatDateStamp(new Date())}.zip`;
                const writer = new ZipStoreWriter();
                for (let i = 0; i < entries.length; i++) {
                    const bytes = this.readAllBytes(entries[i].path);
                    if (bytes !== null) {
                        writer.addBytes(`${entries[i].name}.${this.entryExt(entries[i])}`, bytes);
                    }
                }
                payload = writer.toBytes();
                options.newFileNames = [saveName];
                options.fileSuffixChoices = ['.zip'];
            }
            if (payload === null) {
                this.getUIContext().getPromptAction().showToast({
                    message: { "id": 16777411, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: TOAST_SHORT
                });
                return;
            }
            const uris = await docPicker.save(options);
            if (uris === undefined || uris === null || uris.length === 0) {
                return;
            }
            const target = fileIo.openSync(uris[0], fileIo.OpenMode.WRITE_ONLY | fileIo.OpenMode.TRUNC);
            try {
                fileIo.writeSync(target.fd, payload.buffer);
            }
            finally {
                fileIo.closeSync(target);
            }
            // 原版 eb.e3/Y2：导出成功弹「导出数据到：%s」对话框（标题 g6 提示）；路径为空才 toast il 导出成功
            if (uris[0] !== '') {
                this.exportPath = uris[0];
                this.showExportDialog = true;
            }
            else {
                this.getUIContext().getPromptAction().showToast({
                    message: { "id": 16777583, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: TOAST_SHORT
                });
            }
        }
        catch (error) {
            console.error('export offline files failed');
        }
    }
    DeleteDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create({ space: 14 });
            Column.width('100%');
            Column.padding(20);
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777355, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.width('100%');
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 原版 eb.t3：1 条 → fl；多条 → fm
            Text.create(this.deleteCount === 1 ? { "id": 16777489, "type": 10003, params: [this.deleteName], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777358, "type": 10003, params: [this.deleteCount], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            // 原版 eb.t3：1 条 → fl；多条 → fm
            Text.fontSize(14);
            // 原版 eb.t3：1 条 → fl；多条 → fm
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            // 原版 eb.t3：1 条 → fl；多条 → fm
            Text.width('100%');
        }, Text);
        // 原版 eb.t3：1 条 → fl；多条 → fm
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
                            this.showDelete = false;
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/OfflinePage.ets", line: 524, col: 9 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                this.showDelete = false;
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
                            this.applyDelete();
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/OfflinePage.ets", line: 527, col: 9 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                this.applyDelete();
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
    }
    // 原版 eb.Y2/e3：导出成功对话框（g6 提示 + ii 导出数据到：%s + 确定单键）
    ExportDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create({ space: 14 });
            Column.width('100%');
            Column.padding(20);
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777279, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.width('100%');
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777250, "type": 10003, params: [this.exportPath], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.width('100%');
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
                    let componentCall = new UiaDialogButton(this, { label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, onAction: () => {
                            this.showExportDialog = false;
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/OfflinePage.ets", line: 555, col: 9 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                this.showExportDialog = false;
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
    }
    // 原版 eb.l：条目图标 = ae/ag（48dp 圆形 accent 底 + 32dp c_/de 字形）
    EntryIcon(entry: OfflineEntry, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Stack.create();
        }, Stack);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Circle.create();
            Circle.width(48);
            Circle.height(48);
            Circle.fill({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        }, Circle);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Image.create(entry.isPdf ? { "id": 16778064, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16778065, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Image.width(32);
            Image.height(32);
            Image.objectFit(ImageFit.Contain);
        }, Image);
        Stack.pop();
    }
    ItemRow(entry: OfflineEntry, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create({ space: 12 });
            Row.width('100%');
            Row.padding({ left: 16, right: 16, top: 10, bottom: 10 });
            Row.alignItems(VerticalAlign.Center);
            Row.onClick(() => {
                // 原版 eb.c3：选择模式切换勾选，否则打开（0=当前标签）
                if (this.editMode) {
                    this.toggleSelect(entry.path);
                }
                else {
                    this.openEntry(entry, 0);
                }
            });
            globalThis.Gesture.create(GesturePriority.Low);
            LongPressGesture.create();
            LongPressGesture.onAction(() => {
                this.showItemMenu(entry);
            });
            LongPressGesture.pop();
            globalThis.Gesture.pop();
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.editMode) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Checkbox.create();
                        Checkbox.select(this.isSelected(entry.path));
                        Checkbox.onChange((value: boolean) => {
                            if (value === this.isSelected(entry.path)) {
                                return;
                            }
                            this.toggleSelect(entry.path);
                        });
                    }, Checkbox);
                    Checkbox.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        this.EntryIcon.bind(this)(entry);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create({ space: 3 });
            Column.layoutWeight(1);
            Column.alignItems(HorizontalAlign.Start);
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(entry.name);
            Text.fontSize(15);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(formatSize(entry.size));
            Text.fontSize(12);
            Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
        }, Text);
        Text.pop();
        Column.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            // 原版 eb.t + l8.b：选择模式行尾 48dp 拖选热区（l8.b.p(LTR ? -48dp : +48dp)）
            if (this.editMode) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Column.create();
                        Column.width(48);
                        Column.height('100%');
                        globalThis.Gesture.create(GesturePriority.Low);
                        PanGesture.create({ fingers: 1, direction: PanDirection.Vertical, distance: 8 });
                        PanGesture.onActionStart(() => {
                            const index = this.rowIndexOf(entry.path);
                            if (index < 0) {
                                return;
                            }
                            // 原版 l8.b.n(true, row)：快照 → 翻转锚点行 → 进入拖选态
                            this.dragSnapshot = this.snapshotSelection();
                            this.dragAnchorIndex = index;
                            this.toggleSelect(entry.path);
                            this.dragTargetSelected = this.isSelected(entry.path);
                        });
                        PanGesture.onActionUpdate((event: GestureEvent) => {
                            if (this.dragAnchorIndex < 0) {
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
    // 原版 eb.C1/Z2：普通模式仅「编辑」；选择模式「全选/取消全选」「删除(N)」「导出」「完成」
    BottomBar(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.alignItems(VerticalAlign.Center);
            Row.padding({ bottom: this.insets.bottom });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (!this.editMode) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Blank.create();
                    }, Blank);
                    Blank.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create({ "id": 16777393, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.fontSize(14);
                        Text.fontColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.enabled(this.items.length > 0);
                        Text.padding({ left: 16, right: 16 });
                        Text.height(48);
                        Text.onClick(() => {
                            this.editMode = true;
                            this.selected = [];
                        });
                    }, Text);
                    Text.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create(this.selected.length > 0 && this.selected.length === this.visibleItems().length ? { "id": 16777321, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777812, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.fontSize(14);
                        Text.fontColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.padding({ left: 16, right: 16 });
                        Text.height(48);
                        Text.onClick(() => {
                            this.toggleSelectAll();
                        });
                    }, Text);
                    Text.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create(this.selected.length === 0 ? { "id": 16777355, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777356, "type": 10003, params: [this.selected.length], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.fontSize(14);
                        Text.fontColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.enabled(this.selected.length > 0);
                        Text.padding({ left: 16, right: 16 });
                        Text.height(48);
                        Text.onClick(() => {
                            this.confirmDelete(this.selectedEntries());
                        });
                    }, Text);
                    Text.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create({ "id": 16777406, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.fontSize(14);
                        Text.fontColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.enabled(this.selected.length > 0);
                        Text.padding({ left: 16, right: 16 });
                        Text.height(48);
                        Text.onClick(() => {
                            this.exportEntries(this.selectedEntries());
                        });
                    }, Text);
                    Text.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Blank.create();
                    }, Blank);
                    Blank.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create({ "id": 16777377, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.fontSize(14);
                        Text.fontColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.padding({ left: 16, right: 16 });
                        Text.height(48);
                        Text.onClick(() => {
                            this.editMode = false;
                            this.selected = [];
                        });
                    }, Text);
                    Text.pop();
                });
            }
        }, If);
        If.pop();
        Row.pop();
    }
    private selectedEntries(): OfflineEntry[] {
        const result: OfflineEntry[] = [];
        for (let i = 0; i < this.items.length; i++) {
            if (this.isSelected(this.items[i].path)) {
                result.push(this.items[i]);
            }
        }
        return result;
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
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            // 原版 eb.b3：搜索词非空或离线列表非空时显示搜索栏。
            if (this.searchText.length > 0 || this.items.length > 0) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Row.create({ space: 8 });
                        Row.width('100%');
                        Row.padding({ left: 16, right: 16, top: 6, bottom: 6 });
                    }, Row);
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new AppIcon(this, { icon: { "id": 125831500, "type": 40000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 16,
                                    iconColor: { "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/OfflinePage.ets", line: 738, col: 13 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        icon: { "id": 125831500, "type": 40000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                        iconSize: 16,
                                        iconColor: { "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                    icon: { "id": 125831500, "type": 40000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 16,
                                    iconColor: { "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                });
                            }
                        }, { name: "AppIcon" });
                    }
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        TextInput.create({ placeholder: { "id": 16777804, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
                        TextInput.fontSize(14);
                        TextInput.height(36);
                        TextInput.layoutWeight(1);
                        TextInput.backgroundColor({ "id": 16777921, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        TextInput.padding({ left: 0, right: 0 });
                        TextInput.onChange((text: string) => {
                            this.onSearchInput(text);
                        });
                    }, TextInput);
                    Row.pop();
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
            if (this.items.length === 0) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        // 原版 eb.V2：空视图（hg + or）
                        Column.create({ space: 8 });
                        // 原版 eb.V2：空视图（hg + or）
                        Column.width('100%');
                        // 原版 eb.V2：空视图（hg + or）
                        Column.layoutWeight(1);
                        // 原版 eb.V2：空视图（hg + or）
                        Column.justifyContent(FlexAlign.Center);
                        // 原版 eb.V2：空视图（hg + or）
                        Column.padding({ left: 32, right: 32 });
                    }, Column);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create({ "id": 16777398, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.fontSize(14);
                        Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    }, Text);
                    Text.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create({ "id": 16777490, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.fontSize(13);
                        Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    }, Text);
                    Text.pop();
                    // 原版 eb.V2：空视图（hg + or）
                    Column.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        List.create({ space: 1 });
                        List.width('100%');
                        List.layoutWeight(1);
                        List.scrollBar(BarState.Off);
                        List.edgeEffect(EdgeEffect.Spring);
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
                                    this.ItemRow.bind(this)(entry);
                                    ListItem.pop();
                                };
                                this.observeComponentCreation2(itemCreation2, ListItem);
                                ListItem.pop();
                            }
                        };
                        this.forEachUpdateFunction(elmtId, this.visibleItems(), forEachItemGenFunction, (entry: OfflineEntry) => entry.path, false, false);
                    }, ForEach);
                    ForEach.pop();
                    List.pop();
                });
            }
        }, If);
        If.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Divider.create();
            Divider.strokeWidth(0.5);
            Divider.color({ "id": 16777892, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        }, Divider);
        this.BottomBar.bind(this)();
        Column.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.showDelete) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Column.create();
                        Column.width('100%');
                        Column.height('100%');
                        Column.justifyContent(FlexAlign.Center);
                        Column.backgroundColor('rgba(0,0,0,0.4)');
                        Column.onClick(() => {
                            this.showDelete = false;
                        });
                    }, Column);
                    this.DeleteDialog.bind(this)();
                    Column.pop();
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
            if (this.showExportDialog) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Column.create();
                        Column.width('100%');
                        Column.height('100%');
                        Column.justifyContent(FlexAlign.Center);
                        Column.backgroundColor('rgba(0,0,0,0.4)');
                        Column.onClick(() => {
                            this.showExportDialog = false;
                        });
                    }, Column);
                    this.ExportDialog.bind(this)();
                    Column.pop();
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
