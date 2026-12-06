if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { TOAST_SHORT } from "@normalized:N&&&entry/src/main/ets/common/ToastDuration&";
import { showViaConfirm } from "@normalized:N&&&entry/src/main/ets/components/ViaConfirmDialog&";
import type { DownloadRec } from '../common/Types';
import { BrowserDb } from "@normalized:N&&&entry/src/main/ets/common/Database&";
import { DownloadCoordinator } from "@normalized:N&&&entry/src/main/ets/common/Downloads&";
import { DownloadEngine } from "@normalized:N&&&entry/src/main/ets/common/DownloadEngine&";
import { DownloadNotifier, dlStatusText, dlTitleOf, baseNameOf, DL_STATE_PAUSED, DL_STATE_WAIT_NET } from "@normalized:N&&&entry/src/main/ets/common/DownloadNotifier&";
import { AppIcon } from "@normalized:N&&&entry/src/main/ets/components/AppIcon&";
import { UiaDialogButton } from "@normalized:N&&&entry/src/main/ets/components/UiaDialogButton&";
import { AppBar, AppBarSpacer } from "@normalized:N&&&entry/src/main/ets/components/AppBar&";
import { UiInsets } from "@normalized:N&&&entry/src/main/ets/common/Immersive&";
import { buildNavSlide } from "@normalized:N&&&entry/src/main/ets/view/PageTransitions&";
import { SettingsEdgeBackTracker } from "@normalized:N&&&entry/src/main/ets/common/SettingsEdgeBack&";
import { VIEW_DRAG_CURVE } from "@normalized:N&&&entry/src/main/ets/common/SwipeBackGesture&";
import filePreview from "@hms:filemanagement.filepreview";
import type common from "@ohos:app.ability.common";
import type { BusinessError } from "@ohos:base";
import pasteboard from "@ohos:pasteboard";
import fileIo from "@ohos:file.fs";
import systemShare from "@hms:collaboration.systemShare";
import utd from "@ohos:data.uniformTypeDescriptor";
import { decodeImageFile } from "@normalized:N&&&entry/src/main/ets/common/QrImageDecoder&";
const SEARCH_DEBOUNCE_MS: number = 100;
// 原版 b1.x3 tab 顺序：全部/文档/压缩包/安装包/图片/视频/音频/其它 → 分类 0/6/5/3/7/2/1/8
const TAB_CATS: number[] = [0, 6, 5, 3, 7, 2, 1, 8];
// 原版 b1.h4 扩展名表
const DOC_EXTS: string = ',mht,docx,doc,xml,xul,xls,xlsx,json,jsonld,epub,js,pdf,ppt,pptx,ts,azw,rtf,odp,ods,odt,sh,php,py,';
const ZIP_EXTS: string = ',zip,rar,gz,7z,tar,gtar,bz,bz2,xz,lzma,z,arj,cab,lzh,iso,jar,ace,tgz,';
const QR_MAX_BYTES: number = 204800;
function stateIsCompleted(state: number): boolean {
    return state >= 100 && state < 200;
}
function stateIsActive(state: number): boolean {
    return state > 0 && state < 100 && state !== DL_STATE_PAUSED;
}
function stateIsFailed(state: number): boolean {
    return state >= 200 && state < 300;
}
// 原版 b1.h4：按扩展名 + MIME 判定分类（1 音频 2 视频 3 安装包 5 压缩包 6 文档 7 图片 8 其它）
function categoryOf(item: DownloadRec): number {
    const name = baseNameOf(item.path).toLowerCase();
    const dot = name.lastIndexOf('.');
    const ext = dot > 0 ? name.substring(dot + 1) : '';
    const mime = item.mime;
    if (ext === '' && mime === '') {
        return 8;
    }
    if (mime.startsWith('audio/')) {
        return 1;
    }
    if (mime.startsWith('video/')) {
        return 2;
    }
    if (mime.startsWith('image/')) {
        return 7;
    }
    if (ext === 'apk' || ext === 'xapk') {
        return 3;
    }
    if (mime.startsWith('text/')) {
        return 6;
    }
    if (ext !== '' && DOC_EXTS.includes(`,${ext},`)) {
        return 6;
    }
    if (ext !== '' && ZIP_EXTS.includes(`,${ext},`)) {
        return 5;
    }
    return 8;
}
// 原版 DownloadTaskViewDelegate.v：分类 → 图标
function categoryIconOf(item: DownloadRec): Resource {
    const mime = item.mime;
    if (mime.startsWith('audio/')) {
        return { "id": 16777964, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
    }
    if (mime.startsWith('video/')) {
        return { "id": 16777970, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
    }
    if (mime.startsWith('image/')) {
        return { "id": 16777966, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
    }
    if (mime === 'application/vnd.android.package-archive') {
        return { "id": 16777962, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
    }
    if (mime.startsWith('text/') || mime.includes('document') || mime === 'application/pdf') {
        return { "id": 16777965, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
    }
    if (mime.includes('zip') || mime.includes('compress')) {
        return { "id": 16777963, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
    }
    return { "id": 16777967, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
}
function fileNameFromUrl(url: string): string {
    const queryStart = url.indexOf('?');
    const base = queryStart >= 0 ? url.substring(0, queryStart) : url;
    const slash = base.lastIndexOf('/');
    let name = slash >= 0 ? base.substring(slash + 1) : '';
    name = name.replace(/[\\/:*?"<>|]/g, '_');
    if (name.length > 100) {
        name = name.substring(name.length - 100);
    }
    return name;
}
export class DownloadPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.db = BrowserDb.getInstance();
        this.coordinator = DownloadCoordinator.getInstance();
        this.engine = DownloadEngine.getInstance();
        this.navPathStack = new NavPathStack();
        this.insets = UiInsets.getInstance();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.slideOffset = '0';
        this.items = [];
        this.tab = 0;
        this.searchText = '';
        this.editMode = false;
        this.selected = [];
        this.showNew = false;
        this.newUrl = 'https://';
        this.newName = '';
        this.showRename = false;
        this.renameText = '';
        this.renameRec = null;
        this.showDelete = false;
        this.deleteBatch = false;
        this.deleteWithFile = false;
        this.deleteRec = null;
        this.showQr = false;
        this.qrText = '';
        this.qrRec = null;
        this.qrCache = new Map<number, string>();
        this.searchTimer = -1;
        this.searchPending = '';
        this.visibleTaskIds = new Set<number>();
        this.visibleStart = 0;
        this.visibleEnd = -1;
        this.loadedOnce = false;
        this.changeListener = (task: DownloadRec): void => {
            this.refreshVisibleTask(task);
        };
        this.dragAnchorIndex = -1;
        this.dragTargetSelected = false;
        this.dragSnapshot = [];
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.slideOffset = '0';
        this.items = [];
        this.tab = 0;
        this.searchText = '';
        this.editMode = false;
        this.selected = [];
        this.showNew = false;
        this.newUrl = 'https://';
        this.newName = '';
        this.showRename = false;
        this.renameText = '';
        this.showDelete = false;
        this.deleteBatch = false;
        this.deleteWithFile = false;
        this.showQr = false;
        this.qrText = '';
    }
    private db: BrowserDb;
    private coordinator: DownloadCoordinator;
    private engine: DownloadEngine;
    private navPathStack: NavPathStack;
    private insets: UiInsets;
    // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
    // 滑动返回（原版 x.a0(fragment, view, U2(), W2()) 给每个 Fragment 包的 d0 容器）
    private settingsEdgeBackTracker: SettingsEdgeBackTracker;
    @Local
    slideOffset: string;
    @Local
    items: DownloadRec[];
    @Local
    tab: number;
    @Local
    searchText: string;
    @Local
    editMode: boolean;
    @Local
    selected: number[];
    // 新建下载弹窗（原版 b1.s4）
    @Local
    showNew: boolean;
    @Local
    newUrl: string;
    @Local
    newName: string;
    // 重命名弹窗（原版 b1.o4）
    @Local
    showRename: boolean;
    @Local
    renameText: string;
    private renameRec: DownloadRec | null;
    // 删除确认弹窗（原版 b1.q4/p4）
    @Local
    showDelete: boolean;
    @Local
    deleteBatch: boolean;
    @Local
    deleteWithFile: boolean;
    private deleteRec: DownloadRec | null;
    // 二维码结果弹窗（原版 b1.y4）
    @Local
    showQr: boolean;
    @Local
    qrText: string;
    private qrRec: DownloadRec | null;
    // 二维码解码缓存（原版 b1.J0）
    private qrCache: Map<number, string>;
    private searchTimer: number;
    private searchPending: string;
    private visibleTaskIds: Set<number>;
    private visibleStart: number;
    private visibleEnd: number;
    private loadedOnce: boolean;
    private changeListener: (task: DownloadRec) => void;
    aboutToAppear(): void {
        this.reload();
        this.engine.addTaskChangeListener(this.changeListener);
    }
    aboutToDisappear(): void {
        this.clearSearchDebounce();
        this.engine.removeTaskChangeListener(this.changeListener);
    }
    private refreshVisibleTaskIds(): void {
        const visibleItems = this.visibleItems();
        const nextIds: Set<number> = new Set<number>();
        const start = Math.min(this.visibleStart, visibleItems.length);
        const end = Math.min(this.visibleEnd, visibleItems.length - 1);
        for (let i = start; i <= end; i++) {
            nextIds.add(visibleItems[i].id);
        }
        this.visibleTaskIds = nextIds;
    }
    private refreshVisibleTask(task: DownloadRec): void {
        if (!this.loadedOnce || !this.visibleTaskIds.has(task.id)) {
            return;
        }
        const next = this.items.slice();
        const index = next.findIndex((item: DownloadRec): boolean => item.id === task.id);
        if (index < 0) {
            return;
        }
        next[index] = task;
        this.items = next;
        this.decodeQr(task);
    }
    // 原版 b1.X1：搜索 100ms 防抖（u8.c.B(1).f(100ms)）
    private onSearchInput(text: string): void {
        this.searchPending = text;
        if (this.searchTimer >= 0) {
            clearTimeout(this.searchTimer);
        }
        this.searchTimer = setTimeout(() => {
            this.searchTimer = -1;
            this.searchText = this.searchPending.trim();
            this.refreshVisibleTaskIds();
        }, SEARCH_DEBOUNCE_MS);
    }
    private clearSearchDebounce(): void {
        if (this.searchTimer >= 0) {
            clearTimeout(this.searchTimer);
            this.searchTimer = -1;
        }
    }
    private bindAppBar(): void {
        AppBar.show({
            title: { "id": 16777389, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            onBack: () => {
                this.navPathStack.pop();
            }
        }, this);
    }
    // 原版 b1.y3/g4：tab + 搜索过滤
    private visibleItems(): DownloadRec[] {
        const result: DownloadRec[] = [];
        for (let i = 0; i < this.items.length; i++) {
            const item = this.items[i];
            if (this.tab !== 0 && categoryOf(item) !== this.tab) {
                continue;
            }
            if (this.searchText !== '' && !baseNameOf(item.path).toLowerCase()
                .includes(this.searchText.toLowerCase())) {
                continue;
            }
            result.push(item);
        }
        return result;
    }
    private reload(): void {
        this.loadedOnce = false;
        this.db.listDownloads().then((items: DownloadRec[]) => {
            this.items = items;
            this.loadedOnce = true;
            for (let i = 0; i < items.length; i++) {
                this.decodeQr(items[i]);
            }
        }).catch((error: BusinessError) => {
            console.error(`list downloads failed: ${error.message}`);
        });
    }
    // 原版 b1.t4：完成 + image/* + ≤204800B 的条目后台解码二维码缓存
    private decodeQr(item: DownloadRec): void {
        if (this.qrCache.has(item.id)) {
            return;
        }
        if (!stateIsCompleted(item.state) || !item.mime.startsWith('image/') || item.received > QR_MAX_BYTES) {
            return;
        }
        this.qrCache.set(item.id, '');
        // 系统 detectBarcode 优先，无 ScanKit 时回落库解码（见 QrImageDecoder）
        decodeImageFile(item.path).then((text: string) => {
            if (text === '') {
                this.qrCache.delete(item.id);
                return;
            }
            this.qrCache.set(item.id, text);
        }).catch(() => {
            this.qrCache.delete(item.id);
        });
    }
    // ===== 条目交互 =====
    // 原版 b1.E3：点击条目（选择模式切换 / 完成后打开）
    private onItemTap(item: DownloadRec): void {
        if (this.editMode) {
            this.toggleSelect(item.id);
            return;
        }
        if (stateIsCompleted(item.state)) {
            this.openFile(item);
        }
    }
    // 原版 b1.c3：暂停/恢复图标（活跃→暂停，其余→恢复）
    private onIconTap(item: DownloadRec): void {
        if (stateIsActive(item.state)) {
            this.engine.pauseById(item.id).catch(() => {
            });
        }
        else {
            this.engine.resumeById(item.id).catch(() => {
            });
        }
    }
    private toggleSelect(id: number): void {
        const index = this.selected.indexOf(id);
        if (index >= 0) {
            this.selected.splice(index, 1);
        }
        else {
            this.selected.push(id);
        }
    }
    private isSelected(id: number): boolean {
        return this.selected.indexOf(id) >= 0;
    }
    // 原版 b1.z4：长按菜单
    private showItemMenu(item: DownloadRec): void {
        if (this.editMode) {
            this.toggleSelect(item.id);
            return;
        }
        const qr = this.qrCache.get(item.id);
        const sheets: SheetInfo[] = [];
        if (stateIsCompleted(item.state)) {
            sheets.push({
                title: { "id": 16777497, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: (): void => {
                    this.openFile(item);
                }
            });
            sheets.push({
                title: { "id": 16777773, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: (): void => {
                    this.renameRec = item;
                    this.renameText = baseNameOf(item.path);
                    this.showRename = true;
                }
            });
        }
        if (!stateIsActive(item.state) && item.url !== '') {
            sheets.push({
                title: { "id": 16777792, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: (): void => {
                    this.confirmRedownload(item);
                }
            });
        }
        if (item.url !== '') {
            sheets.push({
                title: { "id": 16777345, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: (): void => {
                    this.copyText(item.url, { "id": 16777343, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                }
            });
        }
        if (qr !== undefined && qr !== '') {
            sheets.push({
                title: { "id": 16777798, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: (): void => {
                    this.qrRec = item;
                    this.qrText = qr;
                    this.showQr = true;
                }
            });
        }
        sheets.push({
            title: { "id": 16777814, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            action: (): void => {
                this.shareItem(item);
            }
        });
        sheets.push({
            title: { "id": 16777355, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            action: (): void => {
                this.confirmDelete(item);
            }
        });
        ActionSheet.show({
            title: dlTitleOf(item),
            message: '',
            sheets: sheets
        });
    }
    // 原版 b1.u4/H3：重新下载确认
    private confirmRedownload(item: DownloadRec): void {
        showViaConfirm(this.getUIContext(), {
            message: { "id": 16777769, "type": 10003, params: [baseNameOf(item.path)], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            primaryButton: {
                value: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: () => {
                }
            },
            secondaryButton: {
                value: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: () => {
                    this.engine.restartById(item.id).then(() => {
                        this.reload();
                    }).catch(() => {
                    });
                }
            },
            cancel: () => {
            },
            autoCancel: true
        });
    }
    // 原版 b1.q4：删除确认（完成→W7+勾选；未完成→X7）
    private confirmDelete(item: DownloadRec): void {
        this.deleteRec = item;
        this.deleteBatch = false;
        this.deleteWithFile = false;
        if (stateIsCompleted(item.state)) {
            this.showDelete = true;
        }
        else {
            showViaConfirm(this.getUIContext(), {
                message: { "id": 16777361, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                primaryButton: {
                    value: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                    action: () => {
                    }
                },
                secondaryButton: {
                    value: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                    action: () => {
                        this.deleteItem(item, true);
                    }
                },
                cancel: () => {
                },
                autoCancel: true
            });
        }
    }
    // 原版 b1.p4：批量删除确认
    private confirmBatchDelete(): void {
        if (this.selected.length === 0) {
            return;
        }
        this.deleteBatch = true;
        this.deleteWithFile = false;
        this.showDelete = true;
    }
    // 原版 b1.e4：删库 + 按条件删文件
    private deleteItem(item: DownloadRec, deleteFile: boolean): void {
        if (item.state > 0 && (stateIsActive(item.state) || item.state === DL_STATE_WAIT_NET)) {
            this.engine.pauseById(item.id).catch(() => {
            });
        }
        if (deleteFile && item.path !== '') {
            try {
                fileIo.unlinkSync(item.path);
            }
            catch (error) {
                console.error('delete download file failed');
            }
        }
        DownloadNotifier.getInstance().cancel(item.id);
        this.db.deleteDownload(item.id).then(() => {
            this.reload();
        }).catch((error: BusinessError) => {
            console.error(`delete download failed: ${error.message}`);
        });
    }
    private applyDeleteConfirm(): void {
        if (this.deleteBatch) {
            const ids: number[] = Array.from(this.selected);
            for (let i = 0; i < ids.length; i++) {
                const rec = this.findItem(ids[i]);
                if (rec !== null) {
                    const deleteFile = !stateIsCompleted(rec.state) || this.deleteWithFile;
                    this.deleteItem(rec, deleteFile);
                }
            }
            this.selected = [];
            this.editMode = false;
        }
        else {
            const rec = this.deleteRec;
            if (rec !== null) {
                const deleteFile = !stateIsCompleted(rec.state) || this.deleteWithFile;
                this.deleteItem(rec, deleteFile);
            }
        }
        this.showDelete = false;
    }
    private findItem(id: number): DownloadRec | null {
        for (let i = 0; i < this.items.length; i++) {
            if (this.items[i].id === id) {
                return this.items[i];
            }
        }
        return null;
    }
    // ===== 底部操作栏（原版 b1.h3/w4/s3）=====
    // 原版 b1.s4/B3：新建下载
    private showNewDialog(): void {
        this.newUrl = 'https://';
        this.newName = '';
        this.showNew = true;
    }
    private applyNewDownload(): void {
        this.showNew = false;
        const url = this.newUrl.trim();
        if (!url.startsWith('http://') && !url.startsWith('https://')) {
            this.getUIContext().getPromptAction().showToast({
                message: { "id": 16777856, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: TOAST_SHORT
            });
            return;
        }
        let name = this.newName.trim();
        if (name === '') {
            name = fileNameFromUrl(url);
        }
        if (name === '') {
            name = `download_${Date.now()}`;
        }
        // 原版 B3：state 90、8 线程入队
        this.engine.createTask(url, name, '', '', 8).then(() => {
            this.tab = 0;
            this.reload();
        }).catch((error: BusinessError) => {
            console.error(`create download task failed: ${error.message}`);
            this.getUIContext().getPromptAction().showToast({
                message: { "id": 16777380, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: TOAST_SHORT
            });
        });
    }
    // 原版 b1.s3 全选分支：全选 ↔ 取消全选
    // ===== 拖选（原版 mark/via/download/m1 + l8.b）=====
    private dragAnchorIndex: number;
    private dragTargetSelected: boolean;
    private dragSnapshot: boolean[];
    private rowIndexOf(id: number): number {
        const visible = this.visibleItems();
        for (let i = 0; i < visible.length; i++) {
            if (visible[i].id === id) {
                return i;
            }
        }
        return -1;
    }
    private snapshotSelection(): boolean[] {
        const visible = this.visibleItems();
        const snapshot: boolean[] = [];
        for (let i = 0; i < visible.length; i++) {
            snapshot.push(this.isSelected(visible[i].id));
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
        const next: number[] = [];
        for (let i = 0; i < visible.length; i++) {
            if (i >= lo && i <= hi) {
                if (this.dragTargetSelected) {
                    next.push(visible[i].id);
                }
            }
            else if (this.dragSnapshot[i] === true) {
                next.push(visible[i].id);
            }
        }
        this.selected = next;
    }
    private toggleSelectAll(): void {
        const visible = this.visibleItems();
        if (this.selected.length > 0 && this.selected.length === visible.length) {
            this.selected = [];
        }
        else {
            const ids: number[] = [];
            for (let i = 0; i < visible.length; i++) {
                ids.push(visible[i].id);
            }
            this.selected = ids;
        }
    }
    // ===== 工具操作 =====
    private copyText(text: string, toast: ResourceStr): void {
        const data = pasteboard.createData(pasteboard.MIMETYPE_TEXT_PLAIN, text);
        pasteboard.getSystemPasteboard().setData(data).then(() => {
            this.getUIContext().getPromptAction().showToast({ message: toast, duration: TOAST_SHORT });
        }).catch(() => {
            console.error('copy text failed');
        });
    }
    // 原版 b1.n4：打开文件（完成态）
    private openFile(item: DownloadRec): void {
        if (!stateIsCompleted(item.state)) {
            return;
        }
        if (item.path === '' || !fileIo.accessSync(item.path)) {
            this.getUIContext().getPromptAction().showToast({
                message: { "id": 16777411, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: TOAST_SHORT
            });
            return;
        }
        const context = this.getUIContext().getHostContext() as common.UIAbilityContext;
        const info: filePreview.PreviewInfo = {
            title: baseNameOf(item.path),
            uri: `file://${item.path}`,
            mimeType: item.mime
        };
        filePreview.openPreview(context, info).catch((error: BusinessError) => {
            console.error(`open preview failed: ${error.code} ${error.message}`);
            this.getUIContext().getPromptAction().showToast({
                message: { "id": 16777485, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: TOAST_SHORT
            });
        });
    }
    // 原版 b1.x4：分享（文件优先，回退 URL 文本）
    private shareItem(item: DownloadRec): void {
        if (!stateIsCompleted(item.state) || item.path === '' || !fileIo.accessSync(item.path)) {
            if (item.url !== '') {
                this.shareUrl(item.url);
            }
            return;
        }
        const shareData: systemShare.SharedData = new systemShare.SharedData({
            utd: utd.UniformDataType.FILE,
            uri: `file://${item.path}`,
            title: baseNameOf(item.path)
        });
        const controller: systemShare.ShareController = new systemShare.ShareController(shareData);
        const context = this.getUIContext().getHostContext() as common.UIAbilityContext;
        controller.show(context, {
            selectionMode: systemShare.SelectionMode.SINGLE,
            previewMode: systemShare.SharePreviewMode.DETAIL
        }).catch(() => {
            if (item.url !== '') {
                this.shareUrl(item.url);
            }
        });
    }
    private shareUrl(url: string): void {
        const shareData: systemShare.SharedData = new systemShare.SharedData({
            utd: utd.UniformDataType.HYPERLINK,
            content: url,
            title: url,
            description: url
        });
        const controller: systemShare.ShareController = new systemShare.ShareController(shareData);
        const context = this.getUIContext().getHostContext() as common.UIAbilityContext;
        controller.show(context, {
            selectionMode: systemShare.SelectionMode.SINGLE,
            previewMode: systemShare.SharePreviewMode.DETAIL
        }).catch(() => {
            console.error('share failed');
        });
    }
    // 原版 b1.o3/j3：重命名（改名 + 扩展名变化时更新 MIME）
    private applyRename(): void {
        this.showRename = false;
        const rec = this.renameRec;
        if (rec === null) {
            return;
        }
        const newName = this.renameText.trim();
        const oldName = baseNameOf(rec.path);
        if (newName === '' || newName === oldName) {
            return;
        }
        const dir = rec.path.substring(0, rec.path.length - oldName.length);
        const newPath = `${dir}${newName}`;
        try {
            fileIo.renameSync(rec.path, newPath);
        }
        catch (error) {
            console.error('rename download file failed');
            return;
        }
        const oldDot = oldName.lastIndexOf('.');
        const newDot = newName.lastIndexOf('.');
        const oldExt = oldDot > 0 ? oldName.substring(oldDot + 1).toLowerCase() : '';
        const newExt = newDot > 0 ? newName.substring(newDot + 1).toLowerCase() : '';
        if (oldExt !== newExt) {
            rec.mime = newExt === 'pdf' ? 'application/pdf' : 'application/octet-stream';
        }
        rec.path = newPath;
        this.db.updateEngineTask(rec).then(() => {
            this.reload();
        }).catch((error: BusinessError) => {
            console.error(`rename download failed: ${error.message}`);
        });
    }
    // ===== 弹窗 =====
    NewDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create({ space: 14 });
            Column.width('100%');
            Column.padding(20);
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777473, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.width('100%');
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            TextInput.create({ text: this.newUrl, placeholder: { "id": 16777387, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            TextInput.fontSize(14);
            TextInput.height(44);
            TextInput.onChange((text: string) => {
                this.newUrl = text;
            });
        }, TextInput);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            TextInput.create({ text: this.newName, placeholder: { "id": 16777382, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            TextInput.fontSize(14);
            TextInput.height(44);
            TextInput.onChange((text: string) => {
                this.newName = text;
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
                            this.showNew = false;
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/DownloadPage.ets", line: 736, col: 9 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                this.showNew = false;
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
                    let componentCall = new UiaDialogButton(this, { label: { "id": 16777474, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, onAction: () => {
                            this.applyNewDownload();
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/DownloadPage.ets", line: 739, col: 9 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777474, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                this.applyNewDownload();
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        label: { "id": 16777474, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                    });
                }
            }, { name: "UiaDialogButton" });
        }
        Row.pop();
        Column.pop();
    }
    RenameDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create({ space: 14 });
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
            Text.width('100%');
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            TextInput.create({ text: this.renameText });
            TextInput.fontSize(14);
            TextInput.height(44);
            TextInput.onChange((text: string) => {
                this.renameText = text;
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
                            this.showRename = false;
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/DownloadPage.ets", line: 768, col: 9 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                this.showRename = false;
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
                            this.applyRename();
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/DownloadPage.ets", line: 771, col: 9 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                this.applyRename();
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
            Text.create(this.deleteBatch ? { "id": 16777362, "type": 10003, params: [this.selected.length], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777360, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.width('100%');
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create({ space: 8 });
            Row.width('100%');
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Checkbox.create();
            Checkbox.select(this.deleteWithFile);
            Checkbox.onChange((value: boolean) => {
                this.deleteWithFile = value;
            });
        }, Checkbox);
        Checkbox.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777363, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        }, Text);
        Text.pop();
        Row.pop();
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
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/DownloadPage.ets", line: 811, col: 9 });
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
                            this.applyDeleteConfirm();
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/DownloadPage.ets", line: 814, col: 9 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                this.applyDeleteConfirm();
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
    // 原版 b1.y4：二维码结果（URL→打开，否则→复制文本）
    QrDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create({ space: 14 });
            Column.width('100%');
            Column.padding(20);
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(this.qrRec !== null ? dlTitleOf(this.qrRec) : '');
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.width('100%');
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(this.qrText);
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.width('100%');
            Text.maxLines(6);
            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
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
                            this.showQr = false;
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/DownloadPage.ets", line: 844, col: 9 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                this.showQr = false;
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
                    let componentCall = new UiaDialogButton(this, {
                        label: this.qrText.startsWith('http://') || this.qrText.startsWith('https://') ? { "id": 16777492, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777347, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                        onAction: () => {
                            if (this.qrText.startsWith('http://') || this.qrText.startsWith('https://')) {
                                const context = this.getUIContext().getHostContext() as common.UIAbilityContext;
                                try {
                                    context.openLink(this.qrText);
                                }
                                catch (error) {
                                    console.error('open qr link failed');
                                }
                            }
                            else {
                                this.copyText(this.qrText, { "id": 16777342, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                            }
                            this.showQr = false;
                        }
                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/DownloadPage.ets", line: 847, col: 9 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: this.qrText.startsWith('http://') || this.qrText.startsWith('https://') ? { "id": 16777492, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777347, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                if (this.qrText.startsWith('http://') || this.qrText.startsWith('https://')) {
                                    const context = this.getUIContext().getHostContext() as common.UIAbilityContext;
                                    try {
                                        context.openLink(this.qrText);
                                    }
                                    catch (error) {
                                        console.error('open qr link failed');
                                    }
                                }
                                else {
                                    this.copyText(this.qrText, { "id": 16777342, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                }
                                this.showQr = false;
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        label: this.qrText.startsWith('http://') || this.qrText.startsWith('https://') ? { "id": 16777492, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777347, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                    });
                }
            }, { name: "UiaDialogButton" });
        }
        Row.pop();
        Column.pop();
    }
    TabLabel(cat: number, label: ResourceStr, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(label);
            Text.fontSize(13);
            Text.fontColor(this.tab === cat ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.padding({ left: 10, right: 10, top: 8, bottom: 8 });
            Text.onClick(() => {
                if (this.tab !== cat) {
                    this.tab = cat;
                    this.refreshVisibleTaskIds();
                }
            });
        }, Text);
        Text.pop();
    }
    ItemRow(item: DownloadRec, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create({ space: 12 });
            Row.width('100%');
            Row.padding({ left: 16, right: 16, top: 10, bottom: 10 });
            Row.alignItems(VerticalAlign.Center);
            Row.onClick(() => {
                this.onItemTap(item);
            });
            globalThis.Gesture.create(GesturePriority.Low);
            LongPressGesture.create();
            LongPressGesture.onAction(() => {
                this.showItemMenu(item);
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
                        Checkbox.select(this.isSelected(item.id));
                        Checkbox.onChange((value: boolean) => {
                            if (value === this.isSelected(item.id)) {
                                return;
                            }
                            this.toggleSelect(item.id);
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
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Image.create(categoryIconOf(item));
            Image.width(24);
            Image.height(24);
            Image.objectFit(ImageFit.Contain);
        }, Image);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create({ space: 3 });
            Column.layoutWeight(1);
            Column.alignItems(HorizontalAlign.Start);
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(dlTitleOf(item));
            Text.fontSize(15);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(dlStatusText(item));
            Text.fontSize(12);
            Text.fontColor(stateIsCompleted(item.state) || stateIsFailed(item.state) ? { "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (stateIsActive(item.state)) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        // 原版 DownloadTaskViewDelegate.z：仅活跃态显示，千分进度
                        Progress.create({
                            value: item.size > 0 ? Math.floor(item.received * 1000 / item.size) : 1000,
                            total: 1000,
                            type: ProgressType.Linear
                        });
                        // 原版 DownloadTaskViewDelegate.z：仅活跃态显示，千分进度
                        Progress.width('100%');
                        // 原版 DownloadTaskViewDelegate.z：仅活跃态显示，千分进度
                        Progress.height(3);
                        // 原版 DownloadTaskViewDelegate.z：仅活跃态显示，千分进度
                        Progress.color({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        // 原版 DownloadTaskViewDelegate.z：仅活跃态显示，千分进度
                        Progress.backgroundColor({ "id": 16777931, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    }, Progress);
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
            // 原版 mark/via/download/m1 + l8.b：编辑态行尾 48dp 拖选热区
            if (this.editMode) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Column.create();
                        Column.width(48);
                        Column.height('100%');
                        globalThis.Gesture.create(GesturePriority.Low);
                        PanGesture.create({ fingers: 1, direction: PanDirection.Vertical, distance: 8 });
                        PanGesture.onActionStart(() => {
                            const index = this.rowIndexOf(item.id);
                            if (index < 0) {
                                return;
                            }
                            this.dragSnapshot = this.snapshotSelection();
                            this.dragAnchorIndex = index;
                            this.toggleSelect(item.id);
                            this.dragTargetSelected = this.isSelected(item.id);
                        });
                        PanGesture.onActionUpdate((event: GestureEvent) => {
                            if (this.dragAnchorIndex < 0) {
                                return;
                            }
                            const steps = Math.round(px2vp(event.offsetY) / 62);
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
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (!this.editMode && !stateIsCompleted(item.state)) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        // 原版 DownloadTaskViewDelegate:379：活跃→N3「暂停」，其余→O3「恢复」
                        Image.create(stateIsActive(item.state) ? { "id": 16777968, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777969, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        // 原版 DownloadTaskViewDelegate:379：活跃→N3「暂停」，其余→O3「恢复」
                        Image.width(22);
                        // 原版 DownloadTaskViewDelegate:379：活跃→N3「暂停」，其余→O3「恢复」
                        Image.height(22);
                        // 原版 DownloadTaskViewDelegate:379：活跃→N3「暂停」，其余→O3「恢复」
                        Image.objectFit(ImageFit.Contain);
                        // 原版 DownloadTaskViewDelegate:379：活跃→N3「暂停」，其余→O3「恢复」
                        Image.accessibilityText(stateIsActive(item.state)
                            ? { "id": 16777566, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777567, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        // 原版 DownloadTaskViewDelegate:379：活跃→N3「暂停」，其余→O3「恢复」
                        Image.onClick(() => {
                            this.onIconTap(item);
                        });
                    }, Image);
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
                        // 原版 w4：普通模式只显示「新建」（左）与「编辑」（右）
                        Text.create({ "id": 16777473, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        // 原版 w4：普通模式只显示「新建」（左）与「编辑」（右）
                        Text.fontSize(14);
                        // 原版 w4：普通模式只显示「新建」（左）与「编辑」（右）
                        Text.fontColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        // 原版 w4：普通模式只显示「新建」（左）与「编辑」（右）
                        Text.padding({ left: 16, right: 16 });
                        // 原版 w4：普通模式只显示「新建」（左）与「编辑」（右）
                        Text.height(48);
                        // 原版 w4：普通模式只显示「新建」（左）与「编辑」（右）
                        Text.onClick(() => {
                            this.showNewDialog();
                        });
                    }, Text);
                    // 原版 w4：普通模式只显示「新建」（左）与「编辑」（右）
                    Text.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Blank.create();
                    }, Blank);
                    Blank.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create({ "id": 16777393, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.fontSize(14);
                        Text.fontColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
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
                        // 原版 w4：编辑模式显示「全选/取消全选」「删除（N）」（左）与「完成」（右）
                        Text.create(this.selected.length > 0 && this.selected.length === this.visibleItems().length ? { "id": 16777321, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777812, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        // 原版 w4：编辑模式显示「全选/取消全选」「删除（N）」（左）与「完成」（右）
                        Text.fontSize(14);
                        // 原版 w4：编辑模式显示「全选/取消全选」「删除（N）」（左）与「完成」（右）
                        Text.fontColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        // 原版 w4：编辑模式显示「全选/取消全选」「删除（N）」（左）与「完成」（右）
                        Text.padding({ left: 16, right: 16 });
                        // 原版 w4：编辑模式显示「全选/取消全选」「删除（N）」（左）与「完成」（右）
                        Text.height(48);
                        // 原版 w4：编辑模式显示「全选/取消全选」「删除（N）」（左）与「完成」（右）
                        Text.onClick(() => {
                            this.toggleSelectAll();
                        });
                    }, Text);
                    // 原版 w4：编辑模式显示「全选/取消全选」「删除（N）」（左）与「完成」（右）
                    Text.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create(this.selected.length === 0 ? { "id": 16777355, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777356, "type": 10003, params: [this.selected.length], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.fontSize(14);
                        Text.fontColor(this.selected.length > 0 ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.enabled(this.selected.length > 0);
                        Text.padding({ left: 16, right: 16 });
                        Text.height(48);
                        Text.onClick(() => {
                            this.confirmBatchDelete();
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
                }, Column);
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/DownloadPage.ets", line: 1052, col: 11 });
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
                    // 搜索框（原版 b1.Z2 顶部 EditText，hint 搜索）
                    Row.create({ space: 8 });
                    // 搜索框（原版 b1.Z2 顶部 EditText，hint 搜索）
                    Row.width('100%');
                    // 搜索框（原版 b1.Z2 顶部 EditText，hint 搜索）
                    Row.padding({ left: 16, right: 16, top: 6, bottom: 6 });
                }, Row);
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new AppIcon(this, { icon: { "id": 125831500, "type": 40000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 16,
                                iconColor: { "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/DownloadPage.ets", line: 1055, col: 13 });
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
                // 搜索框（原版 b1.Z2 顶部 EditText，hint 搜索）
                Row.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    If.create();
                    // tab 行（原版 b1.x3：全部/文档/压缩包/安装包/图片/视频/音频/其它）
                    // 原版 b1.m4：数据集为空且当前 tab 为「全部」(0) 时隐藏 tab 行，显示居中空态；有数据恢复
                    if (this.items.length > 0 || this.tab !== 0) {
                        this.ifElseBranchUpdateFunction(0, () => {
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Scroll.create();
                                Scroll.scrollable(ScrollDirection.Horizontal);
                                Scroll.scrollBar(BarState.Off);
                                Scroll.width('100%');
                            }, Scroll);
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Row.create();
                            }, Row);
                            this.TabLabel.bind(this)(TAB_CATS[0], { "id": 16777366, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                            this.TabLabel.bind(this)(TAB_CATS[1], { "id": 16777370, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                            this.TabLabel.bind(this)(TAB_CATS[2], { "id": 16777368, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                            this.TabLabel.bind(this)(TAB_CATS[3], { "id": 16777367, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                            this.TabLabel.bind(this)(TAB_CATS[4], { "id": 16777371, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                            this.TabLabel.bind(this)(TAB_CATS[5], { "id": 16777373, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                            this.TabLabel.bind(this)(TAB_CATS[6], { "id": 16777369, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                            this.TabLabel.bind(this)(TAB_CATS[7], { "id": 16777372, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                            Row.pop();
                            Scroll.pop();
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
                                // 原版 b1.m4：空列表视图（z8/r3.e 描述 hg「空空如也…」）
                                Column.create();
                                // 原版 b1.m4：空列表视图（z8/r3.e 描述 hg「空空如也…」）
                                Column.width('100%');
                                // 原版 b1.m4：空列表视图（z8/r3.e 描述 hg「空空如也…」）
                                Column.layoutWeight(1);
                                // 原版 b1.m4：空列表视图（z8/r3.e 描述 hg「空空如也…」）
                                Column.justifyContent(FlexAlign.Center);
                            }, Column);
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Text.create({ "id": 16777396, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                Text.accessibilityText({ "id": 16777398, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                Text.fontSize(14);
                                Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                            }, Text);
                            Text.pop();
                            // 原版 b1.m4：空列表视图（z8/r3.e 描述 hg「空空如也…」）
                            Column.pop();
                        });
                    }
                    else {
                        this.ifElseBranchUpdateFunction(1, () => {
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                List.create({ space: 1 });
                                List.width('100%');
                                List.layoutWeight(1);
                                List.onScrollIndex((start: number, end: number) => {
                                    this.visibleStart = start;
                                    this.visibleEnd = end;
                                    this.refreshVisibleTaskIds();
                                });
                                List.scrollBar(BarState.Off);
                                List.edgeEffect(EdgeEffect.Spring);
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
                                this.forEachUpdateFunction(elmtId, this.visibleItems(), forEachItemGenFunction, (item: DownloadRec) => item.id.toString(), false, false);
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
                    // 弹窗层
                    if (this.showNew || this.showRename || this.showDelete || this.showQr) {
                        this.ifElseBranchUpdateFunction(0, () => {
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Column.create();
                                Column.width('100%');
                                Column.height('100%');
                                Column.justifyContent(FlexAlign.Center);
                                Column.backgroundColor('rgba(0,0,0,0.4)');
                                Column.onClick(() => {
                                    this.showNew = false;
                                    this.showRename = false;
                                    this.showDelete = false;
                                    this.showQr = false;
                                });
                            }, Column);
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                If.create();
                                if (this.showNew) {
                                    this.ifElseBranchUpdateFunction(0, () => {
                                        this.NewDialog.bind(this)();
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
                                if (this.showRename) {
                                    this.ifElseBranchUpdateFunction(0, () => {
                                        this.RenameDialog.bind(this)();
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
                                if (this.showDelete) {
                                    this.ifElseBranchUpdateFunction(0, () => {
                                        this.DeleteDialog.bind(this)();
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
                                if (this.showQr) {
                                    this.ifElseBranchUpdateFunction(0, () => {
                                        this.QrDialog.bind(this)();
                                    });
                                }
                                else {
                                    this.ifElseBranchUpdateFunction(1, () => {
                                    });
                                }
                            }, If);
                            If.pop();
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
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/DownloadPage" });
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
                this.bindAppBar();
            });
            NavDestination.onWillAppear(() => {
                this.bindAppBar();
            });
            NavDestination.onShown(() => {
                this.bindAppBar();
                this.reload();
            });
            NavDestination.onHidden(() => {
                this.visibleTaskIds.clear();
            });
            NavDestination.onWillDisappear(() => {
                this.visibleTaskIds.clear();
                AppBar.maybeHide(this);
            });
            NavDestination.onBackPressed(() => {
                // 原版 b1.V2：选择模式返回键先退出选择
                if (this.editMode) {
                    this.editMode = false;
                    this.selected = [];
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
export function DownloadPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new DownloadPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/DownloadPage.ets", line: 1226, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "DownloadPage" });
    }
}
(function () {
    if (typeof NavigationBuilderRegister === "function") {
        NavigationBuilderRegister("downloads", wrapBuilder(DownloadPageBuilder));
    }
})();
