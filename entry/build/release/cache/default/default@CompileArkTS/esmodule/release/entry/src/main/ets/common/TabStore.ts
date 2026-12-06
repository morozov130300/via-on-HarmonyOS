import { TabItem } from "@normalized:N&&&entry/src/main/ets/common/Types&";
import { AppSettings, SavedTab } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { ClosedTabsStore, ClosedBatchResult, ClosedSingleResult } from "@normalized:N&&&entry/src/main/ets/common/ClosedTabsStore&";
import emitter from "@ohos:events.emitter";
import type { BusinessError } from "@ohos:base";
import { hostOf } from "@normalized:N&&&entry/src/main/ets/common/SearchEngines&";
const BLANK_URL: string = 'about:blank';
// 主页模式=书签：新标签打开书签页（原版 uia://bookmark）
// 10004 已被 UIA_CMD_EVENT_ID 占用，取 10008（原 10004 冲突会顺带打开书签页）
export const OPEN_BOOKMARKS_EVENT_ID: number = 10008;
@ObservedV2
export class TabStore {
    private static instance: TabStore | null = null;
    @Trace
    tabs: TabItem[] = [];
    @Trace
    currentIndex: number = 0;
    // 原版隐身为全局会话模型（k6.cb()/n0.m2().s()）：true 时菜单显示「退出隐身浏览」
    @Trace
    sessionIncognito: boolean = false;
    private nextTabId: number = 1;
    // 原版 na.f2721v：最近一次关闭标签的 URL。
    //   W0() = 「刚关过标签且 URL 非空」→ 前进到底时可重开（k6.W7 → na.W0）
    //   U0() = 重开该标签（k6.V8 → na.U0，取 URL 建新标签）
    //   s0() = 作废（成功前进 / 新页面落定后清空，防误重开）
    // 原版的代次字段 f2720u 只用于异步回调防乱序（na.java:382）；本端关闭流程是同步的，
    // 直接覆盖即为「最后一次关闭生效」，故不引入代次。
    private lastClosedUrl: string = '';
    private constructor() {
        this.tabs.push(new TabItem(this.nextTabId, false));
        this.nextTabId = this.nextTabId + 1;
        this.currentIndex = 0;
    }
    static getInstance(): TabStore {
        if (TabStore.instance === null) {
            TabStore.instance = new TabStore();
        }
        return TabStore.instance;
    }
    async init(settings: AppSettings): Promise<void> {
        // 原版 na.k（c8/na.java:420）：崩溃快照存在（na.e.d RESTORED_TABS）时强制恢复，
        // 不受 restoreTabsMode 设置约束。鸿蒙侧以 ClosedTabsStore 的 lastQuitClean 标记
        // 等价判定：EntryAbility 正常退出写 true，本方法读取后置回 false。
        await ClosedTabsStore.getInstance().ensureInit();
        const flags = await ClosedTabsStore.getInstance().consumeQuitFlags();
        if (flags[0] && !flags[1]) {
            const crashed = await settings.readTabsSnapshot();
            if (this.hasRestorableTabs(crashed)) {
                this.restoreSaved(crashed, await settings.readTabsSnapshotIndex());
            }
            return;
        }
        // 原版三态：0 禁用 / 1 总是恢复 / 2 优先询问（restoreclosedtabs，默认 0）
        if (settings.restoreTabsMode === 2) {
            const saved = await settings.readTabsSnapshot();
            if (this.hasRestorableTabs(saved)) {
                AppStorage.setOrCreate('uia_pending_restore_tabs', JSON.stringify(saved));
                AppStorage.setOrCreate('uia_pending_restore_index', await settings.readTabsSnapshotIndex());
            }
            return;
        }
        if (settings.restoreTabsMode !== 1) {
            return;
        }
        const saved = await settings.readTabsSnapshot();
        if (!this.hasRestorableTabs(saved)) {
            return;
        }
        this.restoreSaved(saved, await settings.readTabsSnapshotIndex());
    }
    private hasRestorableTabs(saved: SavedTab[]): boolean {
        for (let i = 0; i < saved.length; i++) {
            if (!saved[i].incognito && saved[i].url !== '' && saved[i].url !== 'about:blank') {
                return true;
            }
        }
        return false;
    }
    // 原版 k6.ia()：restore_tabs 数组重建标签列表并选中 selected 项（快照已含 title）
    restoreSaved(saved: SavedTab[], savedIndex: number): void {
        const tabs: TabItem[] = [];
        let restoredActiveIndex = 0;
        for (let i = 0; i < saved.length; i++) {
            const entry = saved[i];
            if (entry.incognito || entry.url === '' || entry.url === 'about:blank') {
                continue;
            }
            if (i === savedIndex) {
                restoredActiveIndex = tabs.length;
            }
            const tab = new TabItem(this.nextTabId, false);
            this.nextTabId = this.nextTabId + 1;
            tab.initialUrl = entry.url;
            tab.url = entry.url;
            tab.title = entry.title;
            tabs.push(tab);
        }
        if (tabs.length === 0) {
            return;
        }
        this.tabs = tabs;
        if (restoredActiveIndex < 0 || restoredActiveIndex >= tabs.length) {
            restoredActiveIndex = 0;
        }
        this.currentIndex = restoredActiveIndex;
    }
    async restoreFromSnapshot(settings: AppSettings): Promise<void> {
        const saved = await settings.readTabsSnapshot();
        if (saved.length === 0) {
            return;
        }
        this.restoreSaved(saved, await settings.readTabsSnapshotIndex());
    }
    // 备份导入（m9/l tabs.txt）：追加导入标签，按 url 与现有标签去重，不切换当前页
    restoreBackupTabs(saved: SavedTab[]): void {
        for (let i = 0; i < saved.length; i++) {
            const entry = saved[i];
            if (entry.url === '') {
                continue;
            }
            let dup = false;
            for (let j = 0; j < this.tabs.length; j++) {
                if (this.tabs[j].url === entry.url) {
                    dup = true;
                    break;
                }
            }
            if (dup) {
                continue;
            }
            const tab = new TabItem(this.nextTabId, false);
            this.nextTabId = this.nextTabId + 1;
            tab.initialUrl = entry.url;
            tab.url = entry.url;
            tab.title = entry.title;
            this.tabs.push(tab);
        }
        this.snapshot(AppSettings.getInstance());
    }
    // 原版 c8/na.F1（k6.u 8682：v://tabs/restore?ids=&selected=）：按 id 恢复标签并选中
    // selected 指定项；仅恢复存在的 id，找不到的忽略。
    // 本工程标签数字 id 仅存在于内存存活标签（快照 SavedTab 无 id 字段），
    // 故语义为：命中现有标签则选中，全部缺失时不动作
    restoreByIds(ids: string[], selected: string): void {
        if (ids.length === 0) {
            return;
        }
        const matched: TabItem[] = [];
        for (let i = 0; i < this.tabs.length; i++) {
            if (ids.indexOf(String(this.tabs[i].id)) >= 0) {
                matched.push(this.tabs[i]);
            }
        }
        if (matched.length === 0) {
            return;
        }
        // 原版 F1：selected 匹配不到时选末位
        let selectIdx = matched.length - 1;
        if (selected !== '') {
            for (let i = 0; i < matched.length; i++) {
                if (String(matched[i].id) === selected) {
                    selectIdx = i;
                    break;
                }
            }
        }
        const target = matched[selectIdx];
        for (let i = 0; i < this.tabs.length; i++) {
            if (this.tabs[i].id === target.id) {
                this.currentIndex = i;
                break;
            }
        }
        this.snapshot(AppSettings.getInstance());
    }
    current(): TabItem {
        return this.tabs[this.currentIndex];
    }
    // 原版 r4/d.j()/n()：可后退/可前进**每次实时查询 WebView**，不读缓存标志位。
    // 缓存值只在 onPageBegin/onPageEnd 更新，同文档导航（pushState/锚点/replaceState）不触发这两个回调，
    // 用缓存值会导致单页应用里按钮与横滑「该亮不亮、点了没反应」。
    canGoBack(tab: TabItem): boolean {
        try {
            return tab.controller.accessBackward();
        }
        catch (error) {
            return tab.canBack;
        }
    }
    canGoForward(tab: TabItem): boolean {
        try {
            return tab.controller.accessForward();
        }
        catch (error) {
            return tab.canForward;
        }
    }
    // 原版 k6.V7()：右滑后退可用 = 可后退 || 当前不是主页（退到底会关标签，仍算有动作）
    canNavigateBack(tab: TabItem): boolean {
        return this.canGoBack(tab) || !tab.isHomePage();
    }
    // 原版 k6.W7()：左滑前进可用 = 可前进 || 有最近关闭的标签可重开（na.W0）
    canNavigateForward(tab: TabItem): boolean {
        return this.canGoForward(tab) || this.hasLastClosed();
    }
    // 原版 na.W0()：最近关闭标签记录存在
    hasLastClosed(): boolean {
        return this.lastClosedUrl !== '';
    }
    // 原版 na.U0()：前进到底时重开最近关闭的标签（F1 按 URL 恢复并选中），随后清记录
    reopenLastClosed(): boolean {
        const url: string = this.lastClosedUrl;
        if (url === '') {
            return false;
        }
        this.lastClosedUrl = '';
        const store = ClosedTabsStore.getInstance();
        const ids: string[] = [];
        for (let i = store.entries.length - 1; i >= 0; i--) {
            if (store.entries[i].url === url) {
                ids.push(store.entries[i].id);
                break;
            }
        }
        store.removeByIds(ids);
        this.newTabAt(url, false);
        return true;
    }
    // 原版 na.s0()：作废最近关闭记录（新页面打开 / 已成功前进，避免误重开）
    invalidateLastClosed(): void {
        this.lastClosedUrl = '';
    }
    // 原版 na.K1 → na.f0：记录最近一次关闭的标签
    private noteLastClosedUrl(url: string): void {
        if (url !== '') {
            this.lastClosedUrl = url;
        }
    }
    // 原版 k6.U8()（k6.java:5970-5986）：
    //   可后退 → 加载中先 stopLoading 再 goBack；
    //   不可后退 → 主页/内部页则什么都不做，否则关闭当前标签（na.B0）。
    goBack(tab: TabItem): boolean {
        if (this.canGoBack(tab)) {
            // q() = progress < 100 → s() = stopLoading
            if (tab.progress < 100) {
                try {
                    tab.controller.stop();
                }
                catch (error) {
                    console.error('stop before back failed');
                }
            }
            try {
                tab.controller.backward();
                return true;
            }
            catch (error) {
                console.error('backward failed');
                return false;
            }
        }
        if (tab.isHomePage()) {
            return false;
        }
        let index = this.currentIndex;
        for (let i = 0; i < this.tabs.length; i++) {
            if (this.tabs[i].id === tab.id) {
                index = i;
                break;
            }
        }
        this.closeTab(index);
        return true;
    }
    // 原版 k6.V8()（k6.java:6088-6101）：
    //   不可前进 → 重开最近关闭的标签（na.U0）；可前进 → 加载中先 stopLoading 再 goForward，
    //   前进成功后作废「最近关闭」记录（na.s0，避免后续误重开）。
    goForward(tab: TabItem): boolean {
        if (!this.canGoForward(tab)) {
            return this.reopenLastClosed();
        }
        if (tab.progress < 100) {
            try {
                tab.controller.stop();
            }
            catch (error) {
                console.error('stop before forward failed');
            }
        }
        try {
            tab.controller.forward();
        }
        catch (error) {
            console.error('forward failed');
            return false;
        }
        this.invalidateLastClosed();
        return true;
    }
    newTab(incognito: boolean): boolean {
        const tab = new TabItem(this.nextTabId, incognito);
        this.nextTabId = this.nextTabId + 1;
        const settings = AppSettings.getInstance();
        if (!incognito) {
            // 原版 hb/c4 主页四选：0=主页 1=自定义 2=空白页 3=书签
            if (settings.homepageMode === 1 && settings.homeUrl !== '') {
                tab.initialUrl = settings.homeUrl;
                tab.url = settings.homeUrl;
            }
            else if (settings.homepageMode === 2) {
                tab.initialUrl = 'about:blank';
                tab.url = 'about:blank';
            }
            else if (settings.homepageMode === 3) {
                emitter.emit({ eventId: OPEN_BOOKMARKS_EVENT_ID, priority: emitter.EventPriority.HIGH });
            }
        }
        this.tabs.push(tab);
        this.currentIndex = this.tabs.length - 1;
        return true;
    }
    // 原版 na.y（c8/na.java:595-619）：外部入口打开链接前先查同 URL 是否已在某个标签中，
    // 命中则直接切换到该标签（X1(index)），不重复开新标签。
    // 仅在 URL 为严格 http(s) 时做此判定（原版 i0.s()），其他 scheme 一律新开。
    indexOfUrl(url: string): number {
        if (url === '') {
            return -1;
        }
        for (let i = 0; i < this.tabs.length; i++) {
            if (this.tabs[i].url === url) {
                return i;
            }
        }
        return -1;
    }
    newTabAt(url: string, background: boolean): boolean {
        const settings = AppSettings.getInstance();
        // 原版 na.g1(url, …) 建标签前按 p8.X1(url) 判定该站点是否隐身；
        // 站点隐身 = 整 WebView 实例级隔离（incognitoMode），不能只在历史/恢复库层面过滤。
        const siteIncognito = settings.siteIncognitoEnabled(hostOf(url), this.sessionIncognito);
        const tab = new TabItem(this.nextTabId, siteIncognito);
        this.nextTabId = this.nextTabId + 1;
        tab.initialUrl = url;
        tab.url = url;
        this.tabs.push(tab);
        if (!background) {
            this.currentIndex = this.tabs.length - 1;
        }
        return true;
    }
    // 原版 na.i2() → g1(url, true, L0() + 1)：查看源码的新标签插在**当前标签之后**并选中。
    // 原版加载的是 "view-source:"+原URL；ArkWeb 未提供 view-source 协议渲染（WebView 族同
    // 限制），故正文由调用方以纯文本 HTML 生成后传入 file:// 地址，插入位置与原版一致。
    newTabAtAfterCurrent(url: string): boolean {
        const settings = AppSettings.getInstance();
        const siteIncognito = settings.siteIncognitoEnabled(hostOf(url), this.sessionIncognito);
        const tab = new TabItem(this.nextTabId, siteIncognito);
        this.nextTabId = this.nextTabId + 1;
        tab.initialUrl = url;
        tab.url = url;
        // 原版 g1(str, true, L0() + 1)：插入到当前标签之后并选中
        const insertAt = Math.min(this.currentIndex + 1, this.tabs.length);
        this.tabs.splice(insertAt, 0, tab);
        this.currentIndex = insertAt;
        return true;
    }
    // 关闭标签入恢复库（原版 na.M：非隐身非主页标签关闭时写入 na.h 恢复库）
    private isPrivateForRecords(tab: TabItem): boolean {
        return tab.incognito || AppSettings.getInstance().siteIncognitoEnabled(hostOf(tab.url), false);
    }
    private closeInfoOf(tab: TabItem): ClosedSingleResult | null {
        if (this.isPrivateForRecords(tab) || tab.isHomePage() || tab.url === '') {
            return null;
        }
        // 原版 na.K1 → na.f0：关闭成功才记「最近关闭」，供前进到底重开（na.U0/W0）
        this.noteLastClosedUrl(tab.url);
        const entry = ClosedTabsStore.getInstance().add(tab.url, tab.title);
        if (entry === null) {
            return null;
        }
        return new ClosedSingleResult(tab.url, tab.title, entry.id);
    }
    // 原版 o4/c.b(i10)：关闭当前标签时先选前一个（i11>0 ? i11-1 : 有后继则后继），再删除。
    // 返回关闭信息供撤销 snackbar（原版 na.f0：已关闭 %1$s），无信息（主页/隐身）返回 null
    closeTab(index: number): ClosedSingleResult | null {
        if (index < 0 || index >= this.tabs.length) {
            return null;
        }
        const closed = this.tabs[index];
        const info = this.closeInfoOf(closed);
        const wasCurrent = index === this.currentIndex;
        closed.close();
        this.tabs.splice(index, 1);
        if (this.tabs.length === 0) {
            const tab = new TabItem(this.nextTabId, false);
            this.nextTabId = this.nextTabId + 1;
            this.tabs.push(tab);
            this.currentIndex = 0;
            this.snapshot(AppSettings.getInstance());
            return info;
        }
        if (wasCurrent) {
            // 原版 j(i11>0 ? i11-1 : (i11<size-1 ? i11+1 : -1))：选中前一个，首个则选中后继
            this.currentIndex = index > 0 ? index - 1 : 0;
        }
        else if (index < this.currentIndex) {
            this.currentIndex = this.currentIndex - 1;
        }
        this.snapshot(AppSettings.getInstance());
        return info;
    }
    // 批量关闭收集（原版 k6.j8：4=所有 2=下方 1=其它 3=上方，被关标签入恢复库）
    private batchInfoOf(removed: TabItem[]): ClosedBatchResult {
        const urls: string[] = [];
        const titles: string[] = [];
        for (let i = 0; i < removed.length; i++) {
            if (this.isPrivateForRecords(removed[i]) || removed[i].isHomePage() || removed[i].url === '') {
                continue;
            }
            const entry = ClosedTabsStore.getInstance().add(removed[i].url, removed[i].title);
            if (entry !== null) {
                // 原版 j8 逐项走 K1 → f0，同样刷新「最近关闭」记录
                this.noteLastClosedUrl(entry.url);
                urls.push(entry.url);
                titles.push(entry.title);
            }
        }
        return new ClosedBatchResult(urls, titles, urls.length - 1);
    }
    closeOthers(index: number): ClosedBatchResult | null {
        if (index < 0 || index >= this.tabs.length) {
            return null;
        }
        const kept = this.tabs[index];
        const removed: TabItem[] = [];
        for (let i = 0; i < this.tabs.length; i++) {
            if (i !== index) {
                removed.push(this.tabs[i]);
            }
        }
        const info = this.batchInfoOf(removed);
        for (let i = 0; i < removed.length; i++) {
            removed[i].close();
        }
        this.tabs = [kept];
        this.currentIndex = 0;
        this.snapshot(AppSettings.getInstance());
        return info;
    }
    // 原版 k6.j8：关闭所有标签页删除全部，随后留空白新页
    closeAll(): ClosedBatchResult | null {
        const info = this.batchInfoOf(this.tabs);
        for (let i = 0; i < this.tabs.length; i++) {
            this.tabs[i].close();
        }
        this.tabs = [];
        const tab = new TabItem(this.nextTabId, false);
        this.nextTabId = this.nextTabId + 1;
        this.tabs.push(tab);
        this.currentIndex = 0;
        this.snapshot(AppSettings.getInstance());
        return info;
    }
    // 原版 k6.j8 i11==3：关闭上方（0..index-1）
    closeAbove(index: number): ClosedBatchResult | null {
        if (index <= 0 || index >= this.tabs.length) {
            return null;
        }
        const info = this.batchInfoOf(this.tabs.slice(0, index));
        this.tabs = this.tabs.slice(index);
        this.currentIndex = this.currentIndex >= index ? this.currentIndex - index : 0;
        this.snapshot(AppSettings.getInstance());
        return info;
    }
    // 原版 k6.j8 i11==2：关闭下方（index+1..末尾）
    closeBelow(index: number): ClosedBatchResult | null {
        if (index < 0 || index >= this.tabs.length - 1) {
            return null;
        }
        const info = this.batchInfoOf(this.tabs.slice(index + 1));
        this.tabs = this.tabs.slice(0, index + 1);
        if (this.currentIndex > index) {
            this.currentIndex = index;
        }
        this.snapshot(AppSettings.getInstance());
        return info;
    }
    // 原版 na.F1：撤销批量关闭——按恢复库条目重建标签（第一个转前台，其余后台）
    restoreClosedBatch(result: ClosedBatchResult | null): void {
        if (result === null) {
            return;
        }
        for (let i = 0; i < result.urls.length; i++) {
            this.newTabAt(result.urls[i], i > 0);
        }
        // 撤销后从恢复库移除已重建条目（原版 K1：恢复的标签加载后移除对应条目）
        const store = ClosedTabsStore.getInstance();
        const entryIds: string[] = [];
        for (let i = 0; i < result.urls.length; i++) {
            const all = store.entries;
            for (let j = 0; j < all.length; j++) {
                if (all[j].url === result.urls[i]) {
                    entryIds.push(all[j].id);
                    break;
                }
            }
        }
        store.removeByIds(entryIds);
    }
    duplicateTab(index: number): void {
        if (index < 0 || index >= this.tabs.length) {
            return;
        }
        const src = this.tabs[index];
        const copy = new TabItem(this.nextTabId, src.incognito);
        this.nextTabId = this.nextTabId + 1;
        copy.url = src.url;
        copy.title = src.title;
        this.tabs.splice(index + 1, 0, copy);
    }
    switchTo(index: number): void {
        if (index < 0 || index >= this.tabs.length) {
            return;
        }
        if (this.currentIndex === index) {
            return;
        }
        this.currentIndex = index;
        this.snapshot(AppSettings.getInstance());
    }
    // 原版 k6.ra case10/11（k6.java:8286-8297）：iL0 = 当前+delta；
    //   iL0 < 0 → 取末页，iL0 < total → 取 iL0，越上界保持原值（即回绕）。
    // 原版此分支不发 d9()（d9 只用于标签增删回调），故此处仅切索引。
    stepTab(delta: number): void {
        const total = this.tabs.length;
        if (total <= 1) {
            return;
        }
        let target = this.currentIndex + delta;
        if (target < 0) {
            target = total - 1;
        }
        else if (target >= total) {
            target = 0;
        }
        this.currentIndex = target;
    }
    // 原版 k6.d9()+ia()：新建后台标签，不切换当前页
    newTabBackground(incognito: boolean): void {
        const tab = new TabItem(this.nextTabId, incognito);
        this.nextTabId = this.nextTabId + 1;
        this.tabs.push(tab);
    }
    // 原版 o4/c.p(from,to)：拖拽重排；仅被拖的是当前标签时 current 才跟随到 to
    moveTab(from: number, to: number): void {
        if (from < 0 || from >= this.tabs.length || to < 0 || to >= this.tabs.length || from === to) {
            return;
        }
        const currentId = this.tabs[this.currentIndex].id;
        const moved = this.tabs.splice(from, 1)[0];
        this.tabs.splice(to, 0, moved);
        for (let i = 0; i < this.tabs.length; i++) {
            if (this.tabs[i].id === currentId) {
                this.currentIndex = i;
                break;
            }
        }
        this.snapshot(AppSettings.getInstance());
    }
    gotoHome(): void {
        const settings = AppSettings.getInstance();
        if (settings.homepageMode === 1 && settings.homeUrl !== '') {
            this.navigate(settings.homeUrl);
            return;
        }
        const tab = this.current();
        tab.isError = false;
        tab.errorDesc = '';
        tab.initialUrl = '';
        try {
            tab.controller.loadUrl(BLANK_URL);
        }
        catch (error) {
            const err = error as BusinessError;
            console.error(`gotoHome loadUrl failed: ${err.code} ${err.message}`);
        }
    }
    navigate(url: string): void {
        const tab = this.current();
        tab.isError = false;
        tab.errorDesc = '';
        tab.initialUrl = '';
        // 原版 na 加载新址时 url 即刻落定（u9.d.m 主页判断随之失效），主页覆盖层当场切走，
        // 视口先呈空白/背景色，不等 onPageBegin —— 否则导航发起至加载开始之间会闪主页。
        tab.url = url;
        try {
            const settings = AppSettings.getInstance();
            if (settings.dataSaver) {
                tab.controller.loadUrl(url, [{ headerKey: 'Save-Data', headerValue: 'on' }]);
            }
            else {
                tab.controller.loadUrl(url);
            }
        }
        catch (error) {
            const err = error as BusinessError;
            console.error(`navigate loadUrl failed: ${err.code} ${err.message}`);
        }
    }
    // 原版快照含 url/title/selected（ic.java D1()），隐身标签不入快照
    snapshot(settings: AppSettings): void {
        try {
            this.saveSnapshot(settings);
        }
        catch (error) {
            const err = error as BusinessError;
            console.error(`save tab snapshot failed: ${err.message}`);
        }
    }
    saveSnapshot(settings: AppSettings): void {
        const saved: SavedTab[] = [];
        let activeIndex = 0;
        const current = this.tabs[this.currentIndex];
        for (let i = 0; i < this.tabs.length; i++) {
            const tab = this.tabs[i];
            if (this.isPrivateForRecords(tab) || tab.isHomePage() || tab.url === '' || tab.url === 'about:blank' || tab.pendingWindow) {
                continue;
            }
            if (i === this.currentIndex) {
                activeIndex = saved.length;
            }
            saved.push(new SavedTab(tab.url, false, tab.title));
        }
        if (current !== undefined && this.isPrivateForRecords(current)) {
            activeIndex = saved.length;
        }
        settings.saveTabsSnapshotSync(saved, activeIndex);
    }
    // 原版 p4/c.java:55 onCreateWindow：新窗口即新标签，返回待绑定的 TabItem。
    // 原版 k6.b5 会给这类标签打标 e8.i.f4821d，目标页落定前不按主页呈现，此处对齐打 pendingWindow
    openWindowTab(): TabItem {
        const current = this.tabs[this.currentIndex];
        const tab = new TabItem(this.nextTabId, current !== undefined ? current.incognito : false);
        this.nextTabId = this.nextTabId + 1;
        tab.pendingWindow = true;
        this.tabs.push(tab);
        this.currentIndex = this.tabs.length - 1;
        return tab;
    }
    incognitoTabCount(): number {
        let count = 0;
        for (let i = 0; i < this.tabs.length; i++) {
            if (this.tabs[i].incognito) {
                count = count + 1;
            }
        }
        return count;
    }
    // 原版 k6.l8(false)：关闭全部隐身标签，无普通标签时补空白页，退出隐身会话
    exitIncognitoSession(closeAll: boolean): void {
        if (closeAll) {
            const kept: TabItem[] = [];
            for (let i = 0; i < this.tabs.length; i++) {
                if (!this.tabs[i].incognito) {
                    kept.push(this.tabs[i]);
                }
                else {
                    this.tabs[i].close();
                }
            }
            if (kept.length === 0) {
                kept.push(new TabItem(this.nextTabId, false));
                this.nextTabId = this.nextTabId + 1;
            }
            this.tabs = kept;
            if (this.currentIndex >= kept.length) {
                this.currentIndex = kept.length - 1;
            }
        }
        this.sessionIncognito = false;
        this.snapshot(AppSettings.getInstance());
    }
}
