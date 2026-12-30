import { preferences } from '@kit.ArkData'
import { BusinessError } from '@kit.BasicServicesKit'
import { AppContextHolder } from './Reader'

// 关闭标签条目（id / url / title / 时间毫秒）
export class ClosedTabEntry {
  id: string
  url: string
  title: string
  time: number

  constructor(id: string, url: string, title: string, time: number) {
    this.id = id
    this.url = url
    this.title = title
    this.time = time
  }

  static fromJson(obj: Record<string, Object>): ClosedTabEntry | null {
    const id = obj['id']
    const url = obj['url']
    if (typeof id === 'string' && id !== '' && typeof url === 'string') {
      const entry = new ClosedTabEntry(id, url, '', 0)
      const title = obj['title']
      const time = obj['time']
      if (typeof title === 'string') {
        entry.title = title
      }
      if (typeof time === 'number') {
        entry.time = time
      }
      return entry
    }
    return null
  }
}

// 批量关闭信息（撤销 snackbar 数据源）
export class ClosedBatchResult {
  urls: string[]
  titles: string[]
  // 撤销重建后选中的标签（批量中最后关闭的当前页）
  selectedIndex: number

  constructor(urls: string[], titles: string[], selectedIndex: number) {
    this.urls = urls
    this.titles = titles
    this.selectedIndex = selectedIndex
  }

  count(): number {
    return this.urls.length
  }
}

// 单个关闭信息（撤销 snackbar「已关闭 %1$s」+ 按 id 撤销）
export class ClosedSingleResult {
  url: string
  title: string
  entryId: string

  constructor(url: string, title: string, entryId: string) {
    this.url = url
    this.title = title
    this.entryId = entryId
  }
}

// TabPanel「+」长按打开「关闭的标签页」页。
// TabPanel 无 NavPathStack，经 emitter 由 Index 监听 openPage（需主控接线）。
// 10005 已被 EXIT_CLEAR_EVENT_ID 占用，取 10006
export const OPEN_CLOSED_TABS_EVENT_ID: number = 10006

const PREF_NAME: string = 'uia_closed_tabs'
const KEY_ENTRIES: string = 'entries'
// 异常退出标记（RESTORED_TABS 崩溃快照存在检测的等价实现）。
// EntryAbility 退出时 markCleanQuit() 写 true；TabStore.init 读取后置回 false——
// 下次启动读到 false 即判定异常退出，强制恢复快照（不受 restoreTabsMode 约束）
const KEY_QUIT_FLAG_WRITTEN: string = 'quitFlagWritten'
const KEY_LAST_QUIT_CLEAN: string = 'lastQuitClean'

// 关闭标签持久库（preferences 持久化 JSON 数组）。
// 同 URL 旧条目先移除再入新条目；返回全量，页面按时间倒序展示
@ObservedV2
export class ClosedTabsStore {
  private static instance: ClosedTabsStore | null = null
  @Trace entries: ClosedTabEntry[] = []
  private store: preferences.Preferences | null = null
  private seq: number = 0

  private constructor() {
  }

  static getInstance(): ClosedTabsStore {
    if (ClosedTabsStore.instance === null) {
      ClosedTabsStore.instance = new ClosedTabsStore()
    }
    return ClosedTabsStore.instance
  }

  async init(context: Context): Promise<void> {
    if (this.store !== null) {
      return
    }
    try {
      this.store = await preferences.getPreferences(context, PREF_NAME)
      const raw = await this.store.get(KEY_ENTRIES, '[]')
      this.entries = this.parseEntries(typeof raw === 'string' ? raw : '[]')
    } catch (error) {
      const err = error as BusinessError
      console.error(`closed tabs init failed: ${err.code} ${err.message}`)
    }
  }

  // 无调用方上下文时自举（EntryAbility.onCreate 已 initReaderContext 注入）
  async ensureInit(): Promise<void> {
    if (this.store !== null) {
      return
    }
    const context = AppContextHolder.getContext()
    if (context !== null) {
      await this.init(context)
    }
  }

  private parseEntries(raw: string): ClosedTabEntry[] {
    const result: ClosedTabEntry[] = []
    try {
      const parsed = JSON.parse(raw) as Object[]
      for (let i = 0; i < parsed.length; i++) {
        const entry = ClosedTabEntry.fromJson(parsed[i] as Record<string, Object>)
        if (entry !== null) {
          result.push(entry)
        }
      }
    } catch (error) {
      console.error('parse closed tabs failed')
    }
    return result
  }

  private async persist(): Promise<boolean> {
    if (this.store === null) {
      return false
    }
    const payload: Record<string, Object>[] = []
    for (let i = 0; i < this.entries.length; i++) {
      const entry: Record<string, Object> = {}
      entry['id'] = this.entries[i].id
      entry['url'] = this.entries[i].url
      entry['title'] = this.entries[i].title
      entry['time'] = this.entries[i].time
      payload.push(entry)
    }
    try {
      this.store.putSync(KEY_ENTRIES, JSON.stringify(payload))
      await this.store.flush()
      return true
    } catch (error) {
      console.error(`closed tabs persist failed: ${(error as BusinessError).code}`)
      return false
    }
  }

  private nextId(): string {
    this.seq = this.seq + 1
    return `t${Date.now()}_${this.seq}`
  }

  // 入库（同 URL 旧条目先移除）；批量由 TabStore 逐条调用；
  // 隐身/主页/空 URL 由调用方过滤
  add(url: string, title: string): ClosedTabEntry | null {
    if (url === '') {
      return null
    }
    for (let i = this.entries.length - 1; i >= 0; i--) {
      if (this.entries[i].url === url) {
        this.entries.splice(i, 1)
      }
    }
    const entry = new ClosedTabEntry(this.nextId(), url, title, Date.now())
    this.entries.push(entry)
    this.persist()
    return entry
  }

  // 按 id 删除（撤销恢复、单删共用）
  removeByIds(ids: string[]): void {
    if (ids.length === 0) {
      return
    }
    let changed = false
    for (let i = this.entries.length - 1; i >= 0; i--) {
      if (ids.indexOf(this.entries[i].id) >= 0) {
        this.entries.splice(i, 1)
        changed = true
      }
    }
    if (changed) {
      this.persist()
    }
  }

  // 清空
  clear(): Promise<boolean> {
    this.entries = []
    return this.persist()
  }

  // 备份导入批量入库，按 URL 去重（同 URL 旧条目移除后追加新条目）
  async addAllDedup(items: ClosedTabEntry[]): Promise<void> {
    const incoming = new Map<string, ClosedTabEntry>()
    for (const item of items) {
      if (item.url === '') {
        continue
      }
      // 重复网址按最后一次出现的位置排列。
      incoming.delete(item.url)
      incoming.set(item.url, new ClosedTabEntry(this.nextId(), item.url, item.title, item.time))
    }
    if (incoming.size === 0) {
      return
    }
    const old = this.entries
    const merged = old.filter((entry: ClosedTabEntry): boolean => !incoming.has(entry.url))
      .concat(Array.from(incoming.values()))
    this.entries = merged
    if (!await this.persist()) {
      if (this.entries === merged) {
        this.entries = old
      }
      throw new Error('Could not save imported closed tabs')
    }
  }

  async restoreEntries(previous: ClosedTabEntry[]): Promise<void> {
    this.entries = previous
    if (!await this.persist()) {
      throw new Error('Could not restore closed tabs')
    }
  }

  // url/title 模糊搜索
  search(query: string, limit: number): ClosedTabEntry[] {
    const keyword = query.trim().toLowerCase()
    const result: ClosedTabEntry[] = []
    if (keyword === '') {
      for (let i = this.entries.length - 1; i >= 0 && result.length < limit; i--) {
        result.push(this.entries[i])
      }
      return result
    }
    for (let i = this.entries.length - 1; i >= 0 && result.length < limit; i--) {
      const entry = this.entries[i]
      if (entry.url.toLowerCase().includes(keyword) || entry.title.toLowerCase().includes(keyword)) {
        result.push(entry)
      }
    }
    return result
  }

  // 崩溃标记读取；written=false 表示 EntryAbility 尚未接线（保持原行为）
  async readQuitFlags(): Promise<boolean[]> {
    if (this.store === null) {
      return [false, false]
    }
    try {
      const written = await this.store.get(KEY_QUIT_FLAG_WRITTEN, false)
      const clean = await this.store.get(KEY_LAST_QUIT_CLEAN, false)
      return [typeof written === 'boolean' && written, typeof clean === 'boolean' && clean]
    } catch (error) {
      const err = error as BusinessError
      console.error(`read quit flags failed: ${err.code} ${err.message}`)
      return [false, false]
    }
  }

  // 消费标记：读取后置回 false（本次会话视为未正常退出，直到下次 markCleanQuit）
  async consumeQuitFlags(): Promise<boolean[]> {
    const flags = await this.readQuitFlags()
    if (this.store !== null && flags[0]) {
      try {
        this.store.putSync(KEY_LAST_QUIT_CLEAN, false)
        this.store.flushSync()
      } catch (error) {
        const err = error as BusinessError
        console.error(`reset quit flag failed: ${err.code} ${err.message}`)
      }
    }
    return flags
  }

  markCleanQuit(): void {
    if (this.store === null) {
      return
    }
    try {
      this.store.putSync(KEY_QUIT_FLAG_WRITTEN, true)
      this.store.putSync(KEY_LAST_QUIT_CLEAN, true)
      this.store.flushSync()
    } catch (error) {
      const err = error as BusinessError
      console.error(`mark clean quit failed: ${err.code} ${err.message}`)
    }
  }
}
