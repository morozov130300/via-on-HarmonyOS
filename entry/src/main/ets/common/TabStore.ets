import { TabItem } from './Types'
import { AppSettings, SavedTab } from './Settings'
import { ClosedTabsStore, ClosedBatchResult, ClosedSingleResult } from './ClosedTabsStore'
import { emitter } from '@kit.BasicServicesKit'
import { BusinessError } from '@kit.BasicServicesKit'
import { hostOf } from './SearchEngines'
import { normalizeBookmarkletUrl } from './DeepLink'
import { webview } from '@kit.ArkWeb'
import { HomeDocFile, HOME_DOC_REQUEST_EVENT_ID } from './HomePageDoc'

const BLANK_URL: string = 'about:blank'
// 主页模式=书签：新标签打开书签页
// 10004 已被 UIA_CMD_EVENT_ID 占用，取 10008（原 10004 冲突会顺带打开书签页）
export const OPEN_BOOKMARKS_EVENT_ID: number = 10008
// 后台新开标签预构建请求（Index 持 TabsController，监听后 preloadItems 强制构建该
// TabContent，让 Web 挂载并后台加载。
// 10010 空闲（10002-10009/10012/10013 已占用，30001/30002 另段）
export const PRELOAD_TAB_EVENT_ID: number = 10010

@ObservedV2
export class TabStore {
  private static instance: TabStore | null = null
  @Trace tabs: TabItem[] = []
  @Trace currentIndex: number = 0
  // 隐身为全局会话模型：true 时菜单显示「退出隐身浏览」
  @Trace sessionIncognito: boolean = false
  @Trace privateIncognitoCleanup: boolean = false
  private nextTabId: number = 1
  // 最近一次关闭标签的 URL。
  //   「刚关过标签且 URL 非空」→ 前进到底时可重开
  //   重开 = 取 URL 建新标签
  //   作废 = （成功前进 / 新页面落定后清空，防误重开）
  // 原实现代次字段只用于异步回调防乱序；本端关闭流程是同步的，
  // 直接覆盖即为「最后一次关闭生效」，故不引入代次。
  private lastClosedUrl: string = ''

  readonly closeCustomTab?: (openInBrowser: boolean) => void

  private constructor(initialTab?: TabItem, closeCustomTab?: (openInBrowser: boolean) => void) {
    this.tabs.push(initialTab ?? new TabItem(this.nextTabId++, false))
    this.closeCustomTab = closeCustomTab
  }

  // 临时页与普通标签共用 ID 分配器，独立保存导航状态，不写入恢复快照或最近关闭列表。
  createCustomTab(url: string, onClose: (openInBrowser: boolean) => void): TabStore {
    return new TabStore(this.createUrlTab(url), onClose)
  }

  static getInstance(): TabStore {
    if (TabStore.instance === null) {
      TabStore.instance = new TabStore()
    }
    return TabStore.instance
  }

  async init(settings: AppSettings): Promise<void> {
    // 崩溃快照存在时强制恢复，
    // 不受 restoreTabsMode 设置约束。鸿蒙侧以 ClosedTabsStore 的 lastQuitClean 标记
    // 等价判定：EntryAbility 正常退出写 true，本方法读取后置回 false。
    await ClosedTabsStore.getInstance().ensureInit()
    const flags = await ClosedTabsStore.getInstance().consumeQuitFlags()
    if (flags[0] && !flags[1]) {
      const crashed = await settings.readTabsSnapshot()
      if (this.hasRestorableTabs(crashed)) {
        this.restoreSaved(crashed, await settings.readTabsSnapshotIndex())
      }
      return
    }
    // 三态：0 禁用 / 1 总是恢复 / 2 优先询问（默认 0）
    if (settings.restoreTabsMode === 2) {
      const saved = await settings.readTabsSnapshot()
      if (this.hasRestorableTabs(saved)) {
        AppStorage.setOrCreate('uia_pending_restore_tabs', JSON.stringify(saved))
        AppStorage.setOrCreate('uia_pending_restore_index', await settings.readTabsSnapshotIndex())
      }
      return
    }
    if (settings.restoreTabsMode !== 1) {
      return
    }
    const saved = await settings.readTabsSnapshot()
    if (!this.hasRestorableTabs(saved)) {
      return
    }
    this.restoreSaved(saved, await settings.readTabsSnapshotIndex())
  }

  private hasRestorableTabs(saved: SavedTab[]): boolean {
    for (let i = 0; i < saved.length; i++) {
      if (!saved[i].incognito && saved[i].url !== '' && saved[i].url !== 'about:blank') {
        return true
      }
    }
    return false
  }

  // restore_tabs 数组重建标签列表并选中 selected 项（快照已含 title）。
  // selected 无有效命中（-1/越界/指向被过滤项）时选末位
  restoreSaved(saved: SavedTab[], savedIndex: number): void {
    const tabs: TabItem[] = []
    let restoredActiveIndex = -1
    for (let i = 0; i < saved.length; i++) {
      const entry = saved[i]
      if (entry.incognito || entry.url === '' || entry.url === 'about:blank') {
        continue
      }
      if (i === savedIndex) {
        restoredActiveIndex = tabs.length
      }
      const tab = new TabItem(this.nextTabId, this.isIncognitoForUrl(entry.url))
      this.nextTabId = this.nextTabId + 1
      tab.initialUrl = entry.url
      tab.url = entry.url
      // 快照可能带上被 ArkWeb 初始 about:blank 文档污染的标题，还原时丢弃
      tab.title = entry.title === 'about:blank' ? '' : entry.title
      tabs.push(tab)
    }
    if (tabs.length === 0) {
      return
    }
    this.tabs = tabs
    if (restoredActiveIndex < 0 || restoredActiveIndex >= tabs.length) {
      restoredActiveIndex = tabs.length - 1
    }
    this.currentIndex = restoredActiveIndex
  }

  async restoreFromSnapshot(settings: AppSettings): Promise<void> {
    const saved = await settings.readTabsSnapshot()
    if (saved.length === 0) {
      return
    }
    this.restoreSaved(saved, await settings.readTabsSnapshotIndex())
  }

  // 备份导入（tabs.txt）：追加导入标签，按 url 与现有标签去重，不切换当前页
  restoreBackupTabs(saved: SavedTab[]): void {
    for (let i = 0; i < saved.length; i++) {
      const entry = saved[i]
      if (entry.url === '') {
        continue
      }
      let dup = false
      for (let j = 0; j < this.tabs.length; j++) {
        if (this.tabs[j].url === entry.url) {
          dup = true
          break
        }
      }
      if (dup) {
        continue
      }
      const tab = new TabItem(this.nextTabId, this.isIncognitoForUrl(entry.url))
      this.nextTabId = this.nextTabId + 1
      tab.initialUrl = entry.url
      tab.url = entry.url
      // 同 restoreSaved：丢弃被 about:blank 初始文档污染的标题
      tab.title = entry.title === 'about:blank' ? '' : entry.title
      this.tabs.push(tab)
    }
    this.snapshot(AppSettings.getInstance())
  }

  // 按 id 恢复标签并选中
  // selected 指定项；仅恢复存在的 id，找不到的忽略。
  // 本工程标签数字 id 仅存在于内存存活标签（快照 SavedTab 无 id 字段），
  // 故语义为：命中现有标签则选中，全部缺失时不动作
  restoreByIds(ids: string[], selected: string): void {
    if (ids.length === 0) {
      return
    }
    const matched: TabItem[] = []
    for (let i = 0; i < this.tabs.length; i++) {
      if (ids.indexOf(String(this.tabs[i].id)) >= 0) {
        matched.push(this.tabs[i])
      }
    }
    if (matched.length === 0) {
      return
    }
    // selected 匹配不到时选末位
    let selectIdx = matched.length - 1
    if (selected !== '') {
      for (let i = 0; i < matched.length; i++) {
        if (String(matched[i].id) === selected) {
          selectIdx = i
          break
        }
      }
    }
    const target = matched[selectIdx]
    for (let i = 0; i < this.tabs.length; i++) {
      if (this.tabs[i].id === target.id) {
        this.currentIndex = i
        break
      }
    }
    this.snapshot(AppSettings.getInstance())
  }

  current(): TabItem {
    return this.tabs[this.currentIndex]
  }

  // 关闭首个标签时索引可能不变，当前文档的身份仍会变化。
  @Computed
  get activeTabId(): number {
    return this.current()?.id ?? -1
  }

  // 可后退/可前进**每次实时查询 WebView**，不读缓存标志位。
  // 缓存值只在 onPageBegin/onPageEnd 更新，同文档导航（pushState/锚点/replaceState）不触发这两个回调，
  // 用缓存值会导致单页应用里按钮与横滑「该亮不亮、点了没反应」。
  canGoBack(tab: TabItem): boolean {
    try {
      return tab.controller.accessBackward()
    } catch (error) {
      return tab.canBack
    }
  }

  canGoForward(tab: TabItem): boolean {
    try {
      return tab.controller.accessForward()
    } catch (error) {
      return tab.canForward
    }
  }

  // 右滑后退可用 = 可后退 || 当前不是主页（退到底会关标签，仍算有动作）
  canNavigateBack(tab: TabItem): boolean {
    return this.canGoBack(tab) || !tab.isHomePage()
  }

  // 左滑前进可用 = 可前进 || 有最近关闭的标签可重开
  canNavigateForward(tab: TabItem): boolean {
    return this.canGoForward(tab) || this.hasLastClosed()
  }

  // 最近关闭标签记录存在
  hasLastClosed(): boolean {
    return this.lastClosedUrl !== ''
  }

  // 前进到底时重开最近关闭的标签（按 URL 恢复并选中），随后清记录
  reopenLastClosed(): boolean {
    const url: string = this.lastClosedUrl
    if (url === '') {
      return false
    }
    this.lastClosedUrl = ''
    const store = ClosedTabsStore.getInstance()
    const ids: string[] = []
    for (let i = store.entries.length - 1; i >= 0; i--) {
      if (store.entries[i].url === url) {
        ids.push(store.entries[i].id)
        break
      }
    }
    store.removeByIds(ids)
    this.newTabAt(url, false)
    return true
  }

  // 作废最近关闭记录（新页面打开 / 已成功前进，避免误重开）
  invalidateLastClosed(): void {
    this.lastClosedUrl = ''
  }

  // 记录最近一次关闭的标签
  private noteLastClosedUrl(url: string): void {
    if (url !== '') {
      this.lastClosedUrl = url
    }
  }

  // 后退：
  //   可后退 → 加载中先 stopLoading 再 goBack；
  //   不可后退 → 主页/内部页则什么都不做，否则关闭当前标签。
  goBack(tab: TabItem): boolean {
    if (this.canGoBack(tab)) {
      // q() = progress < 100 → s() = stopLoading
      if (tab.progress < 100) {
        try {
          tab.controller.stop()
        } catch (error) {
          console.error('stop before back failed')
        }
      }
      try {
        const entries = tab.controller.getBackForwardEntries()
        const target = entries.getItemAtIndex(entries.currentIndex - 1)
        if (target !== undefined) {
          tab.prepareBackNavigation?.(target.historyUrl)
        }
        tab.controller.backward()
        return true
      } catch (error) {
        console.error('backward failed')
        return false
      }
    }
    if (tab.isHomePage()) {
      return false
    }
    if (this.closeCustomTab) {
      this.closeCustomTab(false)
      return true
    }
    let index = this.currentIndex
    for (let i = 0; i < this.tabs.length; i++) {
      if (this.tabs[i].id === tab.id) {
        index = i
        break
      }
    }
    this.closeTab(index)
    return true
  }

  // 前进：
  //   不可前进 → 重开最近关闭的标签；可前进 → 加载中先 stopLoading 再 goForward，
  //   前进成功后作废「最近关闭」记录（避免后续误重开）。
  goForward(tab: TabItem): boolean {
    if (!this.canGoForward(tab)) {
      return this.reopenLastClosed()
    }
    if (tab.progress < 100) {
      try {
        tab.controller.stop()
      } catch (error) {
        console.error('stop before forward failed')
      }
    }
    try {
      tab.controller.forward()
    } catch (error) {
      console.error('forward failed')
      return false
    }
    this.invalidateLastClosed()
    return true
  }

  private isIncognitoForUrl(url: string, requested: boolean = false): boolean {
    if (this.sessionIncognito) {
      return true
    }
    if (requested) {
      return true
    }
    return AppSettings.getInstance().siteIncognitoEnabled(hostOf(url), false)
  }

  newTab(incognito: boolean): boolean {
    const settings = AppSettings.getInstance()
    const homeUrl = settings.homepageMode === 1 ? settings.homeUrl : ''
    const tab = new TabItem(this.nextTabId, this.isIncognitoForUrl(homeUrl, incognito))
    this.nextTabId = this.nextTabId + 1
    if (!tab.incognito) {
      // 主页四选：0=主页 1=自定义 2=空白页 3=书签
      if (settings.homepageMode === 1 && settings.homeUrl !== '') {
        tab.initialUrl = settings.homeUrl
        tab.url = settings.homeUrl
      } else if (settings.homepageMode === 2) {
        tab.initialUrl = 'about:blank'
        tab.url = 'about:blank'
      } else if (settings.homepageMode === 3) {
        emitter.emit({ eventId: OPEN_BOOKMARKS_EVENT_ID, priority: emitter.EventPriority.HIGH })
      }
    }
    this.tabs.push(tab)
    this.currentIndex = this.tabs.length - 1
    return true
  }

  // 外部入口打开链接前先查同 URL 是否已在某个标签中，
  // 命中则直接切换到该标签，不重复开新标签。
  // 仅在 URL 为严格 http(s) 时做此判定，其他 scheme 一律新开。
  indexOfUrl(url: string): number {
    if (url === '') {
      return -1
    }
    const incognito = this.isIncognitoForUrl(url)
    for (let i = 0; i < this.tabs.length; i++) {
      if (this.tabs[i].url === url && this.tabs[i].incognito === incognito) {
        return i
      }
    }
    return -1
  }

  private createUrlTab(url: string): TabItem {
    const tab = new TabItem(this.nextTabId++, this.isIncognitoForUrl(url))
    tab.initialUrl = url
    tab.url = url
    return tab
  }

  newTabAt(url: string, background: boolean): boolean {
    if (this.closeCustomTab) {
      if (this.current().isClosed()) {
        return false
      }
      const opened = TabStore.getInstance().newTabAt(url, background)
      if (opened && !background) {
        this.closeCustomTab(true)
      }
      return opened
    }
    const tab = this.createUrlTab(url)
    this.tabs.push(tab)
    if (!background) {
      this.currentIndex = this.tabs.length - 1
    } else {
      // 后台标签请求宿主预构建：Tabs/TabContent 懒构建，不预构建则 Web 永不挂载、
      // 页面不在此处加载，后台标签照常加载。
      emitter.emit({ eventId: PRELOAD_TAB_EVENT_ID, priority: emitter.EventPriority.HIGH },
        { data: { 'tabId': tab.id } })
    }
    return true
  }

  // 查看源码的新标签插在**当前标签之后**并选中。
  // 目标本加载 "view-source:"+原URL；ArkWeb 未提供 view-source 协议渲染（WebView 族同
  // 限制），故正文由调用方以纯文本 HTML 生成后传入 file:// 地址。
  newTabAtAfterCurrent(url: string): boolean {
    const tab = this.createUrlTab(url)
    // 插入到当前标签之后并选中
    const insertAt = Math.min(this.currentIndex + 1, this.tabs.length)
    this.tabs.splice(insertAt, 0, tab)
    this.currentIndex = insertAt
    return true
  }

  // 关闭标签入恢复库（非隐身非主页标签关闭时写入恢复库）
  private isPrivateForRecords(tab: TabItem): boolean {
    return tab.incognito || this.privateIncognitoCleanup || this.isIncognitoForUrl(tab.url)
  }

  private closeInfoOf(tab: TabItem): ClosedSingleResult | null {
    if (this.isPrivateForRecords(tab) || tab.isHomePage() || tab.url === '') {
      return null
    }
    // 关闭成功才记「最近关闭」，供前进到底重开
    this.noteLastClosedUrl(tab.url)
    const entry = ClosedTabsStore.getInstance().add(tab.url, tab.title)
    if (entry === null) {
      return null
    }
    return new ClosedSingleResult(tab.url, tab.title, entry.id)
  }

  // 关闭当前标签时先选前一个（有前者选前者，否则有后继选后继），再删除。
  // 返回关闭信息供撤销 snackbar（已关闭 %1$s），无信息（主页/隐身）返回 null
  closeTab(index: number): ClosedSingleResult | null {
    if (index < 0 || index >= this.tabs.length) {
      return null
    }
    const closed = this.tabs[index]
    const info = this.closeInfoOf(closed)
    const wasCurrent = index === this.currentIndex
    closed.close()
    this.tabs.splice(index, 1)
    if (this.tabs.length === 0) {
      const tab = new TabItem(this.nextTabId, this.isIncognitoForUrl(''))
      this.nextTabId = this.nextTabId + 1
      this.tabs.push(tab)
      this.currentIndex = 0
      this.snapshot(AppSettings.getInstance())
      return info
    }
    if (wasCurrent) {
      // 选中前一个，首个则选中后继
      this.currentIndex = index > 0 ? index - 1 : 0
    } else if (index < this.currentIndex) {
      this.currentIndex = this.currentIndex - 1
    }
    this.snapshot(AppSettings.getInstance())
    return info
  }

  // 批量关闭收集（4=所有 2=下方 1=其它 3=上方，被关标签入恢复库）
  private batchInfoOf(removed: TabItem[]): ClosedBatchResult {
    const urls: string[] = []
    const titles: string[] = []
    for (let i = 0; i < removed.length; i++) {
      if (this.isPrivateForRecords(removed[i]) || removed[i].isHomePage() || removed[i].url === '') {
        continue
      }
      const entry = ClosedTabsStore.getInstance().add(removed[i].url, removed[i].title)
      if (entry !== null) {
        // 逐项刷新「最近关闭」记录
        this.noteLastClosedUrl(entry.url)
        urls.push(entry.url)
        titles.push(entry.title)
      }
    }
    return new ClosedBatchResult(urls, titles, urls.length - 1)
  }

  closeOthers(index: number): ClosedBatchResult | null {
    if (index < 0 || index >= this.tabs.length) {
      return null
    }
    const kept = this.tabs[index]
    const removed: TabItem[] = []
    for (let i = 0; i < this.tabs.length; i++) {
      if (i !== index) {
        removed.push(this.tabs[i])
      }
    }
    const info = this.batchInfoOf(removed)
    for (let i = 0; i < removed.length; i++) {
      removed[i].close()
    }
    this.tabs = [kept]
    this.currentIndex = 0
    this.snapshot(AppSettings.getInstance())
    return info
  }

  // 关闭所有标签页删除全部，随后留空白新页
  closeAll(): ClosedBatchResult | null {
    const info = this.batchInfoOf(this.tabs)
    for (let i = 0; i < this.tabs.length; i++) {
      this.tabs[i].close()
    }
    this.tabs = []
    const tab = new TabItem(this.nextTabId, this.isIncognitoForUrl(''))
    this.nextTabId = this.nextTabId + 1
    this.tabs.push(tab)
    this.currentIndex = 0
    this.snapshot(AppSettings.getInstance())
    return info
  }

  // 关闭上方（0..index-1）
  closeAbove(index: number): ClosedBatchResult | null {
    if (index <= 0 || index >= this.tabs.length) {
      return null
    }
    const removed = this.tabs.slice(0, index)
    const info = this.batchInfoOf(removed)
    removed.forEach((tab: TabItem) => tab.close())
    this.tabs = this.tabs.slice(index)
    this.currentIndex = this.currentIndex >= index ? this.currentIndex - index : 0
    this.snapshot(AppSettings.getInstance())
    return info
  }

  // 关闭下方（index+1..末尾）
  closeBelow(index: number): ClosedBatchResult | null {
    if (index < 0 || index >= this.tabs.length - 1) {
      return null
    }
    const removed = this.tabs.slice(index + 1)
    const info = this.batchInfoOf(removed)
    removed.forEach((tab: TabItem) => tab.close())
    this.tabs = this.tabs.slice(0, index + 1)
    if (this.currentIndex > index) {
      this.currentIndex = index
    }
    this.snapshot(AppSettings.getInstance())
    return info
  }

  // 撤销批量关闭——按恢复库条目重建标签（第一个转前台，其余后台）。
  // 懒恢复：不带 WebView，行标题使用保存值，
  // 激活时才建 WebView 加载；故此处不走 newTabAt（会触发后台预加载急载），
  // 直接构造标签并还原保存的标题。
  restoreClosedBatch(result: ClosedBatchResult | null): void {
    if (result === null) {
      return
    }
    const settings = AppSettings.getInstance()
    for (let i = 0; i < result.urls.length; i++) {
      const url = result.urls[i]
      const siteIncognito = this.isIncognitoForUrl(url)
      const tab = new TabItem(this.nextTabId, siteIncognito)
      this.nextTabId = this.nextTabId + 1
      tab.initialUrl = url
      tab.url = url
      // 同 restoreSaved：丢弃被 about:blank 初始文档污染的标题
      tab.title = result.titles[i] === 'about:blank' ? '' : result.titles[i]
      this.tabs.push(tab)
      if (i === 0) {
        this.currentIndex = this.tabs.length - 1
      }
    }
    // 撤销后从恢复库移除已重建条目（恢复的标签加载后移除对应条目）
    const store = ClosedTabsStore.getInstance()
    const entryIds: string[] = []
    for (let i = 0; i < result.urls.length; i++) {
      const all = store.entries
      for (let j = 0; j < all.length; j++) {
        if (all[j].url === result.urls[i]) {
          entryIds.push(all[j].id)
          break
        }
      }
    }
    store.removeByIds(entryIds)
  }

  // 标签重复：副本插到源标签之后并切前台。
  // 恢复标签状态，激活时恢复页面数据。
  // 还原 WebView 状态）+ 切换到副本；ArkWeb 无 WebView 状态保存/恢复 API，
  // 状态恢复不可达，以 initialUrl 按 URL 重载为等效降级，标题沿用源标签保存值。
  duplicateTab(index: number): void {
    if (index < 0 || index >= this.tabs.length) {
      return
    }
    const src = this.tabs[index]
    const copy = new TabItem(this.nextTabId, src.incognito)
    this.nextTabId = this.nextTabId + 1
    copy.initialUrl = src.url
    copy.url = src.url
    copy.title = src.title
    this.tabs.splice(index + 1, 0, copy)
    this.currentIndex = index + 1
    this.snapshot(AppSettings.getInstance())
  }

  switchTo(index: number): void {
    if (index < 0 || index >= this.tabs.length) {
      return
    }
    if (this.currentIndex === index) {
      return
    }
    this.currentIndex = index
    this.snapshot(AppSettings.getInstance())
  }

  // 切换到当前标签 ±delta 的位置；
  //   越下界取末页，越上界取 0（即回绕）。此分支不触发标签增删回调，仅切索引。
  stepTab(delta: number): void {
    const total = this.tabs.length
    if (total <= 1) {
      return
    }
    let target = this.currentIndex + delta
    if (target < 0) {
      target = total - 1
    } else if (target >= total) {
      target = 0
    }
    this.currentIndex = target
  }

  // 新建后台标签，不切换当前页
  newTabBackground(incognito: boolean): void {
    const tab = new TabItem(this.nextTabId, this.isIncognitoForUrl('', incognito))
    this.nextTabId = this.nextTabId + 1
    this.tabs.push(tab)
  }

  // 拖拽重排；仅被拖的是当前标签时 current 才跟随到 to
  moveTab(from: number, to: number): void {
    if (from < 0 || from >= this.tabs.length || to < 0 || to >= this.tabs.length || from === to) {
      return
    }
    const currentId = this.tabs[this.currentIndex].id
    const moved = this.tabs.splice(from, 1)[0]
    this.tabs.splice(to, 0, moved)
    for (let i = 0; i < this.tabs.length; i++) {
      if (this.tabs[i].id === currentId) {
        this.currentIndex = i
        break
      }
    }
    this.snapshot(AppSettings.getInstance())
  }

  gotoHome(): void {
    if (this.closeCustomTab) {
      this.closeCustomTab(false)
      return
    }
    const settings = AppSettings.getInstance()
    const tab = this.current()
    tab.pendingWindow = false
    if (settings.homepageMode === 1 && settings.homeUrl !== '') {
      this.navigate(settings.homeUrl)
      return
    }
    tab.isError = false
    tab.errorDesc = ''
    tab.initialUrl = ''
    tab.url = settings.homepageMode === 2 ? BLANK_URL : ''
    tab.leavingHome = false
    tab.title = ''
    tab.loading = false
    tab.progress = 100
    tab.pendingLoad = ''
    this.snapshot(settings)
    // 默认主页：由主页标签重新生成并加载主页文档（文档未就绪时先回空白页）
    if (settings.homepageMode === 0) {
      try {
        // 初始空白文档未真实提交前 loadUrl 必被其 abort（ERR_ABORTED），先排队
        if (!tab.initialDocCommitted) {
          tab.pendingLoad = HomeDocFile.getInstance().url() === '' ? BLANK_URL : HomeDocFile.getInstance().url()
        }
      } finally {
        emitter.emit({ eventId: HOME_DOC_REQUEST_EVENT_ID })
      }
      return
    }
    try {
      // 初始空白文档未真实提交前 loadUrl 必被其 abort（ERR_ABORTED），先排队
      if (!tab.initialDocCommitted) {
        tab.pendingLoad = BLANK_URL
        return
      }
      tab.controller.loadUrl(BLANK_URL)
    } catch (error) {
      const err = error as BusinessError
      console.error(`gotoHome loadUrl failed: ${err.code} ${err.message}`)
    }
  }

  // 仅从用户选中的书签或收藏进入。脚本由当前文档处理，不能写入标签地址和恢复快照。
  openBookmark(url: string): void {
    const address = url.trim()
    if (address === '') {
      return
    }
    const tab = this.current()
    const scriptUrl = normalizeBookmarkletUrl(address)
    if (scriptUrl === undefined) {
      if (tab) {
        this.navigate(address)
      } else {
        this.newTabAt(address, false)
      }
      return
    }
    if (!tab || tab.isClosed() || !tab.initialDocCommitted ||
      !AppSettings.getInstance().siteJavaScriptEnabled(hostOf(tab.isHomeShown() ? '' : tab.url))) {
      return
    }
    try {
      // 交给网页处理完整的 javascript: URL，保留百分号编码和返回字符串的浏览器语义。
      tab.controller.runJavaScript(`window.location.href = ${JSON.stringify(scriptUrl)}; void 0`)
        .catch(() => {
          console.error('Bookmarklet execution failed')
        })
    } catch {
      console.error('Bookmarklet controller unavailable')
    }
  }

  navigate(url: string): void {
    const tab = this.current()
    tab.isError = false
    tab.errorDesc = ''
    tab.initialUrl = ''
    tab.pendingWindow = false
    // 加载新址时 url 需即刻落定（数据/快照随之切换），视图在目标页开始加载前仍按主页呈现
    //（WebView 内此间显示的仍是主页文档），由 leavingHome 标记。
    tab.leavingHome = tab.isHomePage()
    tab.url = url
    // PC 冷启动窗口：Web 初始 about:blank 文档尚未真实提交（提交晚于 attach 数秒），
    // 此刻 loadUrl 会被排队中的空白文档 abort（ERR_ABORTED，MateBook 真机日志复现）；
    // 先记入 pendingLoad，TabWeb 在初始文档提交完成点（onPageEnd(about:blank)）补载。
    if (!tab.initialDocCommitted) {
      tab.pendingLoad = url
      return
    }
    try {
      tab.prepareNavigation?.(url)
      tab.controller.loadUrl(url)
    } catch (error) {
      const err = error as BusinessError
      console.error(`navigate loadUrl failed: ${err.code} ${err.message}`)
    }
  }

  // 快照含 url/title/selected，隐身标签不入快照
  snapshot(settings: AppSettings): void {
    try {
      this.saveSnapshot(settings)
    } catch (error) {
      const err = error as BusinessError
      console.error(`save tab snapshot failed: ${err.message}`)
    }
  }

  saveSnapshot(settings: AppSettings): void {
    if (this.closeCustomTab) {
      return
    }
    const saved: SavedTab[] = []
    // -1 = 当前标签未入快照（主页/隐身/空白），恢复时选末位
    let activeIndex = -1
    for (let i = 0; i < this.tabs.length; i++) {
      const tab = this.tabs[i]
      if (this.isPrivateForRecords(tab) || tab.isHomePage() || tab.url === '' || tab.url === 'about:blank' || tab.pendingWindow) {
        continue
      }
      if (i === this.currentIndex) {
        activeIndex = saved.length
      }
      saved.push(new SavedTab(tab.url, false, tab.title))
    }
    settings.saveTabsSnapshotSync(saved, activeIndex)
  }

  setSessionIncognito(enabled: boolean): void {
    if (this.sessionIncognito === enabled) {
      return
    }
    this.sessionIncognito = enabled
    const settings = AppSettings.getInstance()
    for (let i = 0; i < this.tabs.length; i++) {
      const tab = this.tabs[i]
      const incognito = this.isIncognitoForUrl(tab.url)
      if (tab.incognito !== incognito) {
        const url = tab.url
        try {
          tab.controller.stop()
        } catch (error) {
          console.warn(`stop tab ${tab.id} before privacy switch failed`)
        }
        tab.controller = new webview.WebviewController()
        tab.initialUrl = url
        tab.pendingLoad = ''
        tab.initialDocCommitted = false
        tab.loading = false
        tab.progress = 0
        tab.canBack = false
        tab.canForward = false
        tab.incognito = incognito
        tab.webGeneration++
      }
    }
    this.snapshot(settings)
  }

  // 新窗口即新标签，返回待绑定的 TabItem。
  // 这类标签要打 pendingWindow 标，目标页落定前不按主页呈现。
  openWindowTab(): TabItem {
    const current = this.tabs[this.currentIndex]
    const currentUrl = current !== undefined ? current.url : ''
    const tab = new TabItem(this.nextTabId, this.isIncognitoForUrl(currentUrl,
      current !== undefined && current.incognito))
    this.nextTabId = this.nextTabId + 1
    tab.pendingWindow = true
    // 新窗口标签插在当前标签之后并立即选中
    const insertAt = Math.min(this.currentIndex + 1, this.tabs.length)
    this.tabs.splice(insertAt, 0, tab)
    this.currentIndex = insertAt
    return tab
  }

  incognitoTabCount(): number {
    let count = 0
    for (let i = 0; i < this.tabs.length; i++) {
      if (this.tabs[i].incognito) {
        count = count + 1
      }
    }
    return count
  }

  exitIncognitoSession(closeAll: boolean): void {
    if (closeAll) {
      this.privateIncognitoCleanup = true
      const oldTabs = this.tabs
      const replacement = new TabItem(this.nextTabId, false)
      this.nextTabId = this.nextTabId + 1
      this.tabs = [replacement]
      this.currentIndex = 0
      for (let i = oldTabs.length - 1; i >= 0; i--) {
        oldTabs[i].close()
      }
    }
    this.setSessionIncognito(false)
    this.privateIncognitoCleanup = false
    this.snapshot(AppSettings.getInstance())
  }
}
