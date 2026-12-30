import { fileIo as fs } from '@kit.CoreFileKit'
import { url as urlKit, util } from '@kit.ArkTS'
import { cryptoFramework } from '@kit.CryptoArchitectureKit'
import { BrowserDb, SyncBookmarkEntry } from './Database'
import { ParsedSyncDoc, RawSyncEntry, parseBookmarksHtmlSync, writeBookmarksHtmlSync } from './BookmarkHtml'
import { WebDavClient, WebDavError, webDavText } from './WebDav'
import { AppSettings } from './Settings'
import { AppContextHolder } from './Reader'
import { syncWebDavData } from './WebDavDataSync'
import { writeAtomicText } from './AtomicText'
import { BackupCrypto } from './BackupCrypto'

// 同步模式：自动合并、推送、合并、拉取。
export enum SyncOpMode {
  SYNC = 1,
  PUSH = 2,
  MERGE = 3,
  PULL = 4
}

const ID_RANGE_MAX: number = 9007199254740991

// 合并树条目（时间秒；url 为 null 表示文件夹）
export class BmEntry {
  uuid: string
  parent: string = ''
  title: string = ''
  url: string | null = null
  order: number = 0
  created: number = 0
  updated: number = 0
  id: string = ''
  tags: string = ''

  constructor(uuid: string) {
    this.uuid = uuid
  }

  copy(): BmEntry {
    const e = new BmEntry(this.uuid)
    e.parent = this.parent
    e.title = this.title
    e.url = this.url
    e.order = this.order
    e.created = this.created
    e.updated = this.updated
    e.id = this.id
    e.tags = this.tags
    return e
  }

  toJson(): Record<string, Object | null> {
    const o: Record<string, Object | null> = {
      'uuid': this.uuid,
      'parent': this.parent,
      'title': this.title,
      'url': this.url,
      'order': this.order,
      'created': this.created,
      'updated': this.updated,
      'id': this.id,
      'tags': this.tags
    }
    return o
  }

  static fromJson(o: Record<string, Object>): BmEntry {
    const e = new BmEntry(`${o['uuid']}`)
    e.parent = `${o['parent']}`
    e.title = `${o['title']}`
    const u = o['url']
    e.url = u === null || u === undefined ? null : `${u}`
    e.order = Number(o['order'])
    e.created = Number(o['created'])
    e.updated = Number(o['updated'])
    e.id = `${o['id']}`
    e.tags = `${o['tags']}`
    return e
  }
}

// 合并树（uuid → 条目；updatedIdx 为规范化远端时记录的远端更新时间）
export class BmTree {
  entries: Map<string, BmEntry> = new Map<string, BmEntry>()
  highestId: number = 0
  updatedIdx: Map<string, number> = new Map<string, number>()

  toJson(): Record<string, Object> {
    const list: Object[] = []
    const keys = Array.from(this.entries.keys())
    for (let i = 0; i < keys.length; i++) {
      const e = this.entries.get(keys[i]) as BmEntry
      list.push(e.toJson())
    }
    const o: Record<string, Object> = {
      'highestId': this.highestId,
      'entries': list
    }
    return o
  }

  static fromJson(o: Record<string, Object>): BmTree {
    const tree = new BmTree()
    tree.highestId = Number(o['highestId'])
    const rawList: Object[] = o['entries'] instanceof Array ? o['entries'] as Object[] : []
    for (let i = 0; i < rawList.length; i++) {
      const item = rawList[i]
      if (item instanceof Object) {
        const e = BmEntry.fromJson(item as Record<string, Object>)
        tree.entries.set(e.uuid, e)
      }
    }
    return tree
  }
}

// 同步错误：101 合并、201 推送、301 拉取、302 数据已变化。
export class SyncResultError extends Error {
  readonly code: number
  readonly isConflict: boolean
  readonly remoteTime: number
  readonly remoteSha: string
  readonly localTree: BmTree | null
  fatal: boolean = false
  directMessage: boolean = false

  constructor(code: number, message: string, isConflict: boolean = false,
    remoteTime: number = 0, remoteSha: string = '', localTree: BmTree | null = null) {
    super(message)
    this.code = code
    this.isConflict = isConflict
    this.remoteTime = remoteTime
    this.remoteSha = remoteSha
    this.localTree = localTree
  }
}

// 书签树合并引擎。

function valueEquals(a: string | null, b: string | null): boolean {
  return a === b
}

// k(a,b,c,z)：本地相对基准已改（且远端同步见证一致）取本地，否则取远端
function resolveField(base: string | null, local: string | null, remote: string | null, z: boolean): string | null {
  return (!valueEquals(base, local) && (!z || valueEquals(base, remote))) ? local : remote
}

// p(a,b)：标题/URL/父/创建/更新完全一致
function entriesEqual(a: BmEntry, b: BmEntry): boolean {
  return a.title === b.title && valueEquals(a.url, b.url) && a.parent === b.parent &&
    a.created === b.created && a.updated === b.updated
}

// o(tree, other, z)：键集一致且逐条目 p 相等 + 序相等（z 时还比较 id/tags）
function treesEqual(tree: BmTree, other: BmTree, includeIdTags: boolean): boolean {
  if (tree.entries.size !== other.entries.size) {
    return false
  }
  const keys = Array.from(tree.entries.keys())
  for (let i = 0; i < keys.length; i++) {
    const a = tree.entries.get(keys[i]) as BmEntry
    const b = other.entries.get(keys[i])
    if (b === undefined || !entriesEqual(a, b) || a.order !== b.order) {
      return false
    }
    if (includeIdTags && (a.id !== b.id || a.tags !== b.tags)) {
      return false
    }
  }
  return true
}

// e(str)：URL 归一化（≈ HttpUrl.toString()；解析失败回退原文）
export function normalizeUrlStr(str: string): string {
  try {
    return new urlKit.URL(str).toString()
  } catch (e) {
    return str
  }
}

// 为无 ID 的远端条目生成负数合成 ID，使用 32/64 位混合哈希。
function imul32(a: number, b: number): number {
  return Math.imul(a, b)
}

function synthEntryId(str: string): number {
  let h1: number = -559038737
  let h2: number = 1103547991
  for (let i = 0; i < str.length; i++) {
    const c = str.charCodeAt(i)
    h1 = imul32(h1 ^ c, -1640531535)
    h2 = imul32(h2 ^ c, 1597334677)
  }
  const mix = imul32((h1 >>> 16) ^ h1, -2048144789) ^ imul32((h2 >>> 13) ^ h2, -1028477387)
  const t = imul32((mix >>> 13) ^ mix, -1028477387) ^ imul32(h2 ^ (h2 >>> 16), -2048144789)
  const x = t & 2097151
  return -Math.max(1, x) * 4294967296 + (mix >>> 0)
}

// i(parent, entry)：firstSync 去重键
function dedupKey(parent: string, entry: BmEntry): string {
  if (entry.url === null) {
    return `${parent}\u0000folder\u0000${entry.title}`
  }
  return `${parent}\u0000bookmark\u0000${normalizeUrlStr(entry.url)}`
}

// j(base, local, remote, mode)：逐 uuid 三方合并
export function mergeTrees(base: BmTree, local: BmTree, remote: BmTree, mode: SyncOpMode): BmTree {
  const result = new BmTree()
  result.highestId = Math.max(base.highestId, remote.highestId)
  const uuids: string[] = Array.from(remote.entries.keys())
  const localKeys = Array.from(local.entries.keys())
  for (let i = 0; i < localKeys.length; i++) {
    if (!remote.entries.has(localKeys[i])) {
      uuids.push(localKeys[i])
    }
  }
  for (let i = 0; i < uuids.length; i++) {
    const uuid = uuids[i]
    const b = base.entries.get(uuid)
    const l = local.entries.get(uuid)
    const r = remote.entries.get(uuid)
    let merged: BmEntry | null = null
    if (mode === SyncOpMode.PULL) {
      merged = r ?? null
    } else if (mode === SyncOpMode.PUSH) {
      merged = l ?? null
    } else {
      if (l === undefined || r === undefined) {
        const survivor = l === undefined ? r : l
        merged = survivor === undefined ? null : survivor
        if (mode === SyncOpMode.SYNC && b !== undefined && survivor !== undefined &&
          entriesEqual(b, survivor) && (r === undefined || r.tags === b.tags)) {
          merged = null
        }
      } else {
        const z = b !== undefined && remote.updatedIdx.has(uuid) && l.updated > 0 &&
          (remote.updatedIdx.get(uuid) as number) > l.updated
        const m = new BmEntry(uuid)
        m.parent = resolveField(b === undefined ? null : b.parent, l.parent, r.parent, z) ?? ''
        m.title = resolveField(b === undefined ? null : b.title, l.title, r.title, z) ?? ''
        m.url = resolveField(b === undefined ? null : b.url, l.url, r.url, z)
        m.order = (b === undefined || l.order === b.order) ? r.order : l.order
        m.created = r.created
        m.updated = Math.max(l.updated, r.updated)
        merged = m
      }
    }
    if (merged !== null) {
      const idSrc = r !== undefined ? r : (b !== undefined ? b : undefined)
      const out = merged.copy()
      if (idSrc !== undefined) {
        out.id = idSrc.id
        out.tags = idSrc.tags
      } else {
        if (result.highestId >= ID_RANGE_MAX) {
          throw new SyncResultError(101, 'Bookmark ID range exhausted')
        }
        result.highestId += 1
        out.id = `${result.highestId}`
      }
      result.entries.set(uuid, out)
    }
  }
  reorderTree(result, base, local, remote, mode)
  return result
}

// n(remote, e)：远端序（父不一致或缺失时排最后）
function remoteOrderOf(remote: BmTree, e: BmEntry): number {
  const r = remote.entries.get(e.uuid)
  if (r === undefined || r.parent !== e.parent) {
    return Number.MAX_VALUE
  }
  return r.order
}

// d()：恢复本地排序（按 local 序；基准序单调且非 PUSH 时套回基准追踪条目的当前序）
function restoreLocalOrder(list: BmEntry[], base: BmTree, local: BmTree, parent: string,
  isFolder: boolean, mode: SyncOpMode): void {
  const sel: BmEntry[] = []
  for (let i = 0; i < list.length; i++) {
    const e = list[i]
    const le = local.entries.get(e.uuid)
    if ((e.url === null) === isFolder && le !== undefined && le.parent === parent) {
      sel.push(e)
    }
  }
  sel.sort((a: BmEntry, b: BmEntry): number => {
    const la = local.entries.get(a.uuid) as BmEntry
    const lb = local.entries.get(b.uuid) as BmEntry
    return la.order - lb.order
  })
  let needReorder = mode === SyncOpMode.PUSH
  let prev = Number.MIN_VALUE
  const baseTracked: BmEntry[] = []
  for (let i = 0; i < sel.length; i++) {
    const be = base.entries.get(sel[i].uuid)
    if (be !== undefined && be.parent === parent) {
      if (be.order < prev) {
        needReorder = true
      }
      prev = be.order
      baseTracked.push(sel[i])
    }
  }
  if (!needReorder && baseTracked.length > 1) {
    const trackedUuids = new Set<string>()
    for (let i = 0; i < baseTracked.length; i++) {
      trackedUuids.add(baseTracked[i].uuid)
    }
    const ordered: BmEntry[] = []
    for (let i = 0; i < list.length; i++) {
      if (trackedUuids.has(list[i].uuid)) {
        ordered.push(list[i])
      }
    }
    let k = 0
    for (let i = 0; i < sel.length; i++) {
      if (trackedUuids.has(sel[i].uuid)) {
        sel[i] = ordered[k]
        k++
      }
    }
  }
  const selUuids = new Set<string>()
  for (let i = 0; i < sel.length; i++) {
    selUuids.add(sel[i].uuid)
  }
  let j = 0
  for (let i = 0; i < list.length; i++) {
    if (selUuids.has(list[i].uuid)) {
      list[i] = sel[j]
      j++
    }
  }
}

// l()：按远端序 BFS 重排（每父 1..n）；文件夹环抛 MergeConflict
export function reorderTree(result: BmTree, base: BmTree, local: BmTree, remote: BmTree,
  mode: SyncOpMode): void {
  const groups = new Map<string, BmEntry[]>()
  const keys = Array.from(result.entries.keys())
  for (let i = 0; i < keys.length; i++) {
    const e = result.entries.get(keys[i]) as BmEntry
    let parent = e.parent
    if (parent !== '' && !result.entries.has(parent)) {
      parent = ''
    }
    let list = groups.get(parent)
    if (list === undefined) {
      list = []
      groups.set(parent, list)
    }
    list.push(e)
  }
  const queue: string[] = ['']
  let visited = 0
  while (queue.length > 0) {
    const parent = queue.shift() as string
    const list = groups.get(parent)
    if (list === undefined) {
      continue
    }
    list.sort((a: BmEntry, b: BmEntry): number => {
      const ra = remoteOrderOf(remote, a)
      const rb = remoteOrderOf(remote, b)
      return ra === rb ? 0 : (ra < rb ? -1 : 1)
    })
    if (mode !== SyncOpMode.PULL) {
      restoreLocalOrder(list, base, local, parent, true, mode)
      restoreLocalOrder(list, base, local, parent, false, mode)
    }
    for (let i = 0; i < list.length; i++) {
      const e = list[i]
      const re = e.copy()
      re.order = i + 1
      result.entries.set(e.uuid, re)
      if (re.url === null) {
        queue.push(re.uuid)
      }
      visited++
    }
  }
  if (visited !== result.entries.size) {
    throw new SyncResultError(101, 'Conflicting bookmark folder moves')
  }
}

// m()：规范化远端（HTML 原始条目 → 合并树；含 id→uuid 映射、firstSync 去重、合成 id）
export function normalizeRemoteTree(remoteDoc: ParsedSyncDoc | null, base: BmTree, local: BmTree,
  recovered: BmTree, firstSync: boolean, fallbackUpdatedSec: number): BmTree {
  const result = new BmTree()
  result.highestId = Math.max(remoteDoc === null ? 0 : remoteDoc.highestId, base.highestId)
  // id → uuid（基准 ∪ 恢复树）
  const idToUuid = new Map<string, string>()
  const baseKeys = Array.from(base.entries.keys())
  for (let i = 0; i < baseKeys.length; i++) {
    const e = base.entries.get(baseKeys[i]) as BmEntry
    if (e.id !== '') {
      idToUuid.set(e.id, e.uuid)
    }
  }
  const recKeys = Array.from(recovered.entries.keys())
  for (let i = 0; i < recKeys.length; i++) {
    const e = recovered.entries.get(recKeys[i]) as BmEntry
    if (e.id !== '') {
      idToUuid.set(e.id, e.uuid)
    }
  }
  // firstSync：本地未映射条目按 (父,类型,标题/URL) 排队
  const dedupQueues = new Map<string, string[]>()
  if (firstSync) {
    const localSorted: BmEntry[] = []
    const localKeys = Array.from(local.entries.keys())
    for (let i = 0; i < localKeys.length; i++) {
      localSorted.push(local.entries.get(localKeys[i]) as BmEntry)
    }
    localSorted.sort((a: BmEntry, b: BmEntry): number => {
      if (a.order !== b.order) {
        return a.order - b.order
      }
      return a.uuid < b.uuid ? -1 : (a.uuid > b.uuid ? 1 : 0)
    })
    const knownUuids = new Set<string>(idToUuid.values())
    for (let i = 0; i < localSorted.length; i++) {
      const e = localSorted[i]
      if (!knownUuids.has(e.uuid)) {
        const key = dedupKey(e.parent, e)
        let q = dedupQueues.get(key)
        if (q === undefined) {
          q = []
          dedupQueues.set(key, q)
        }
        q.push(e.uuid)
      }
    }
  }
  const seenIds = new Set<string>()
  seenIds.add('0')
  const remoteEntries: RawSyncEntry[] = remoteDoc === null ? [] : remoteDoc.entries
  for (let i = 0; i < remoteEntries.length; i++) {
    const id = remoteEntries[i].id
    if (id !== '') {
      if (seenIds.has(id)) {
        throw new SyncResultError(101, 'Duplicate remote bookmark ID')
      }
      seenIds.add(id)
      const v = Number(id)
      if (!Number.isNaN(v)) {
        result.highestId = Math.max(result.highestId, v)
      }
    }
  }
  const parentMap = new Map<string, string>()
  parentMap.set('', '')
  const occurrence = new Map<string, number>()
  const nowSec = Math.floor(Date.now() / 1000)
  for (let i = 0; i < remoteEntries.length; i++) {
    const re = remoteEntries[i]
    let parentUuid = parentMap.get(re.parent)
    if (parentUuid === undefined) {
      throw new SyncResultError(101, 'Missing bookmark parent')
    }
    let id = re.id
    if (id === '') {
      const rootId = parentUuid === '' ? '0' : (result.entries.get(parentUuid) as BmEntry).id
      let key: string
      if (re.url === null) {
        key = `folder\u0000${rootId}\u0000${re.title}`
      } else {
        key = `bookmark\u0000${normalizeUrlStr(re.url)}`
      }
      const n = occurrence.get(key)
      const count = n === undefined ? 0 : n
      occurrence.set(key, count + 1)
      let synth = synthEntryId(`${key}\u0000${count}`)
      while (seenIds.has(`${synth}`)) {
        synth = synth === -ID_RANGE_MAX ? -1 : synth - 1
      }
      seenIds.add(`${synth}`)
      id = `${synth}`
    }
    let uuid = idToUuid.get(id)
    if (uuid === undefined) {
      const q = dedupQueues.get(dedupKey(parentUuid, toBmEntry(re, parentUuid)))
      if (q !== undefined && q.length > 0) {
        uuid = q.shift()
      }
      if (uuid === undefined) {
        uuid = genUuid()
      }
    }
    const baseEntry = base.entries.get(uuid)
    const localEntry = local.entries.get(uuid)
    const fallback = baseEntry !== undefined ? baseEntry : localEntry
    const created = re.created !== 0 ? re.created : (fallback !== undefined ? fallback.created : nowSec)
    const updated = re.updated > 0 ? re.updated : (fallback !== undefined ? fallback.updated : created)
    result.updatedIdx.set(uuid, re.updated > 0 ? re.updated : fallbackUpdatedSec)
    const e = new BmEntry(uuid)
    e.parent = parentUuid
    e.title = re.title
    e.url = re.url
    e.order = re.order
    e.created = created
    e.updated = updated
    e.id = id
    e.tags = re.tags
    result.entries.set(uuid, e)
    if (re.url === null) {
      parentMap.set(re.uuid, uuid)
    }
  }
  return result
}

function toBmEntry(re: RawSyncEntry, parentUuid: string): BmEntry {
  const e = new BmEntry(re.uuid)
  e.parent = parentUuid
  e.title = re.title
  e.url = re.url
  e.order = re.order
  e.created = re.created
  e.updated = re.updated
  return e
}

let uuidSeq: number = 0

function genUuid(): string {
  uuidSeq = (uuidSeq + 1) % 0xffffffff
  const rand = Math.floor(Math.random() * 0xffffffff).toString(16)
  return `${Date.now().toString(16)}-${uuidSeq.toString(16)}-${rand}`
}

// ===== 事务状态文件 =====

interface SyncOpState {
  observed: BmTree
  baseline: BmTree
  target: BmTree
  confirmed: boolean
  before: string
  after: string
}

interface SyncStateFile {
  base: BmTree | null
  op: SyncOpState | null
}

async function stateFilePath(remote: string): Promise<string> {
  const context = AppContextHolder.getContext()
  if (context === null) {
    throw new Error('application context unavailable')
  }
  const key = await BackupCrypto.md5Hex(`${remote}\n${AppSettings.getInstance().webdavUser}`)
  return `${context.filesDir}/webdav_bookmark_${key}.json`
}

function readSyncState(path: string): SyncStateFile {
  if (path === '' || !fs.accessSync(path)) {
    return { base: null, op: null }
  }
  try {
    const text = fs.readTextSync(path)
    const parsed = JSON.parse(text) as Record<string, Object>
    let base: BmTree | null = null
    let op: SyncOpState | null = null
    const rawBase = parsed['base']
    if (rawBase instanceof Object) {
      base = BmTree.fromJson(rawBase as Record<string, Object>)
    }
    const rawOp = parsed['operation']
    if (rawOp instanceof Object) {
      const o = rawOp as Record<string, Object>
      const observed = o['observed']
      const baseline = o['baseline']
      const target = o['target']
      if (observed instanceof Object && baseline instanceof Object && target instanceof Object) {
        op = {
          observed: BmTree.fromJson(observed as Record<string, Object>),
          baseline: BmTree.fromJson(baseline as Record<string, Object>),
          target: BmTree.fromJson(target as Record<string, Object>),
          confirmed: Boolean(o['confirmed']),
          before: `${o['before']}`,
          after: `${o['after']}`
        }
      }
    }
    return { base: base, op: op }
  } catch (error) {
    throw new Error('Invalid bookmark sync state')
  }
}

function writeSyncState(path: string, state: SyncStateFile): void {
  if (path === '') {
    throw new Error('application context unavailable')
  }
  const o: Record<string, Object> = {}
  if (state.base !== null) {
    o['base'] = state.base.toJson()
  }
  if (state.op !== null) {
    const op: Record<string, Object> = {
      'observed': state.op.observed.toJson(),
      'baseline': state.op.baseline.toJson(),
      'target': state.op.target.toJson(),
      'confirmed': state.op.confirmed,
      'before': state.op.before,
      'after': state.op.after
    }
    o['operation'] = op
  }
  writeAtomicText(path, JSON.stringify(o))
}

// ===== SHA-256（远端内容指纹） =====

async function sha256Hex(text: string): Promise<string> {
  const md = cryptoFramework.createMd('SHA256')
  const bytes = new util.TextEncoder().encodeInto(text)
  await md.update({ data: bytes })
  const result = await md.digest()
  let hex = ''
  for (let i = 0; i < result.data.length; i++) {
    const part = result.data[i].toString(16)
    hex += part.length === 1 ? `0${part}` : part
  }
  return hex
}

// 远端锁包含 UUID，15 分钟有效，每 2 分钟刷新。

const LOCK_STALE_MS: number = 900000
const LOCK_REFRESH_MS: number = 120000

class RemoteBookmarkLock {
  private client: WebDavClient = WebDavClient.getInstance()
  private path: string
  private content: string
  private timerId: number = -1
  private broken: boolean = false

  constructor(path: string, content: string) {
    this.path = path
    this.content = content
  }

  static async acquire(path: string): Promise<RemoteBookmarkLock> {
    const client = WebDavClient.getInstance()
    const existing = await client.getRemoteFile(path)
    if (existing.exists) {
      if (existing.mtime <= 0 || Date.now() - existing.mtime < LOCK_STALE_MS) {
        const error = new SyncResultError(101, webDavText(existing.mtime <= 0 ?
          'webdav_failure_lock_age' : 'webdav_failure_lock_busy'))
        error.directMessage = true
        throw error
      }
    }
    const content = `<html><body>${util.generateRandomUUID(false)}</body></html>`
    const lock = new RemoteBookmarkLock(path, content)
    await client.putRemoteFile(path, content, 'text/html',
      existing.exists ? WebDavClient.conditionalHeaders(existing) : { 'If-None-Match': '*' })
    lock.timerId = setInterval(() => {
      lock.refresh()
    }, LOCK_REFRESH_MS)
    return lock
  }

  // 上传前刷新并确认锁的所有权；刷新失败时禁止继续写入。
  async check(): Promise<void> {
    if (this.broken) {
      throw new SyncResultError(101, 'Remote bookmark lock changed')
    }
    await this.refresh()
    if (this.broken) {
      throw new SyncResultError(101, 'Remote bookmark lock changed')
    }
  }

  async refresh(): Promise<void> {
    if (this.broken) {
      return
    }
    try {
      const current = await this.client.getRemoteFile(this.path)
      if (!current.exists || current.body !== this.content) {
        this.broken = true
        return
      }
      await this.client.putRemoteFile(this.path, this.content, 'text/html',
        WebDavClient.conditionalHeaders(current))
    } catch (error) {
      this.broken = true
    }
  }

  async release(): Promise<void> {
    if (this.timerId >= 0) {
      clearInterval(this.timerId)
      this.timerId = -1
    }
    try {
      const current = await this.client.getRemoteFile(this.path)
      if (current.exists && current.body === this.content) {
        await this.client.deleteRemoteFile(this.path, WebDavClient.conditionalHeaders(current))
      }
    } catch (error) {
      console.error('release remote bookmark lock failed')
    }
  }
}

// ===== 本地树读写（DB 毫秒 ↔ 合并秒） =====

function loadLocalTree(entries: SyncBookmarkEntry[]): BmTree {
  const tree = new BmTree()
  for (let i = 0; i < entries.length; i++) {
    const e = entries[i]
    const be = new BmEntry(e.uuid)
    be.parent = e.parentUuid
    be.title = e.title
    be.url = e.url
    be.order = e.order
    be.created = Math.floor(e.created / 1000)
    be.updated = Math.floor(e.updated / 1000)
    tree.entries.set(be.uuid, be)
  }
  return tree
}

async function applyTreeToLocal(tree: BmTree, expected: SyncBookmarkEntry[]): Promise<void> {
  const list: SyncBookmarkEntry[] = []
  const previous = new Map<string, SyncBookmarkEntry>()
  const siblings = new Map<string, SyncBookmarkEntry[]>()
  for (const item of expected) {
    previous.set(item.uuid, item)
    const key = (item.url === null ? 'f:' : 'b:') + item.parentUuid
    const group = siblings.get(key) ?? []
    group.push(item)
    siblings.set(key, group)
  }
  const incoming = new Map<string, SyncBookmarkEntry[]>()
  const keys = Array.from(tree.entries.keys())
  for (let i = 0; i < keys.length; i++) {
    const e = tree.entries.get(keys[i]) as BmEntry
    const se = new SyncBookmarkEntry(e.uuid)
    se.parentUuid = e.parent
    se.title = e.title
    se.url = e.url
    se.order = e.order
    se.created = e.created * 1000
    const old = previous.get(e.uuid)
    // 同步时间精度为秒。同一秒的记录沿用本地毫秒值。
    se.updated = old && Math.floor(old.updated / 1000) === e.updated ? old.updated : e.updated * 1000
    list.push(se)
    const key = (se.url === null ? 'f:' : 'b:') + se.parentUuid
    const group = incoming.get(key) ?? []
    group.push(se)
    incoming.set(key, group)
  }
  // HTML 使用连续序号。目录和书签分别比较同级顺序，未重排时保留本地排序值。
  for (const key of incoming.keys()) {
    const before = siblings.get(key)
    const after = incoming.get(key) as SyncBookmarkEntry[]
    if (before === undefined || before.length !== after.length) {
      continue
    }
    before.sort((a: SyncBookmarkEntry, b: SyncBookmarkEntry): number => a.order - b.order)
    after.sort((a: SyncBookmarkEntry, b: SyncBookmarkEntry): number => a.order - b.order)
    if (before.every((item: SyncBookmarkEntry, i: number): boolean => item.uuid === after[i].uuid)) {
      for (let i = 0; i < after.length; i++) {
        after[i].order = before[i].order
      }
    }
  }
  if (list.length === expected.length && list.every((entry: SyncBookmarkEntry): boolean =>
    JSON.stringify(entry) === JSON.stringify(previous.get(entry.uuid)))) {
    return
  }
  await BrowserDb.getInstance().applyBookmarkSyncTree(list, expected)
}

// WebDAV 书签同步事务。

export class WebDavBookmarkSync {
  private static instance: WebDavBookmarkSync | null = null
  private running: boolean = false

  static getInstance(): WebDavBookmarkSync {
    if (WebDavBookmarkSync.instance === null) {
      WebDavBookmarkSync.instance = new WebDavBookmarkSync()
    }
    return WebDavBookmarkSync.instance
  }

  // mode：SYNC/PUSH/MERGE/PULL；retry：冲突对话框选择后的重试载荷
  async sync(mode: SyncOpMode, retry: SyncResultError | null): Promise<SyncResultError | null> {
    if (this.running) {
      return new SyncResultError(302, 'sync already running')
    }
    this.running = true
    try {
      return await this.runSync(mode, retry)
    } finally {
      this.running = false
    }
  }

  private async runSync(mode: SyncOpMode, retry: SyncResultError | null): Promise<SyncResultError | null> {
    try {
      const client = WebDavClient.getInstance()
      await client.ensureDirectory()
      const bookmarksPath = client.remoteFilePath('bookmarks.html')
      const lockPath = client.remoteFilePath('bookmarks.html.lock')
      const writing = mode === SyncOpMode.SYNC || mode === SyncOpMode.PUSH
      let lock: RemoteBookmarkLock | null = null
      if (writing) {
        lock = await RemoteBookmarkLock.acquire(lockPath)
      }
      try {
        return await this.transact(client, bookmarksPath, mode, retry, lock)
      } finally {
        if (lock !== null) {
          await lock.release()
        }
      }
    } catch (error) {
      if (error instanceof SyncResultError) {
        return error
      }
      const message = error instanceof Error ? error.message : 'bookmark sync failed'
      const result = new SyncResultError(mode === SyncOpMode.PULL ? 301 : mode === SyncOpMode.PUSH ? 201 : 101, message)
      if (error instanceof WebDavError) {
        result.fatal = error.fatal
        result.directMessage = true
      }
      return result
    }
  }

  private async transact(client: WebDavClient, bookmarksPath: string, mode: SyncOpMode,
    retry: SyncResultError | null, lock: RemoteBookmarkLock | null): Promise<SyncResultError | null> {
    const statePath = await stateFilePath(bookmarksPath)
    const remote = await client.getRemoteFile(bookmarksPath)
    if (remote.exists && mode !== SyncOpMode.PUSH) {
      const opens = remote.body.match(/<dl\b[^>]*>/ig) ?? []
      const closes = remote.body.match(/<\/dl\s*>/ig) ?? []
      if (opens.length === 0 || opens.length !== closes.length ||
        !/<!(?:DOCTYPE\s+NETSCAPE-Bookmark-file-1|--- highestId)/i.test(remote.body)) {
        throw new SyncResultError(301, 'Invalid or incomplete bookmark file')
      }
    }
    // 冲突重试：远端或本地已变化 → 302
    if (retry !== null) {
      const remoteSha = await sha256Hex(remote.body)
      if (!remote.exists || retry.remoteSha !== remoteSha) {
        return new SyncResultError(302, 'remote bookmarks changed')
      }
    }
    if (!remote.exists && mode !== SyncOpMode.SYNC && mode !== SyncOpMode.PUSH) {
      throw new SyncResultError(301, 'Remote bookmarks are missing')
    }
    const expected = await BrowserDb.getInstance().listBookmarkSyncTree()
    const localTree = loadLocalTree(expected)
    if (retry !== null && retry.localTree !== null && !treesEqual(localTree, retry.localTree, false)) {
      return new SyncResultError(302, 'local bookmarks changed')
    }
    const state = readSyncState(statePath)
    const base = state.base === null ? new BmTree() : state.base
    let recovered = new BmTree()
    if (state.op !== null) {
      const op = state.op
      const remoteSha = remote.exists ? await sha256Hex(remote.body) : ''
      // 中断时本地可能尚未提交。恢复映射只用于认领远端 ID，删除判定始终沿用两端已提交的基线。
      if (op.confirmed || remoteSha === op.after) {
        recovered = op.target
      } else if (!remote.exists || remoteSha === op.before) {
        recovered = op.observed
      } else {
        if (mode === SyncOpMode.SYNC) {
          // 中断上传后 ID 语义不明：目标独有 ID 出现在远端 → 冲突
          const suspect = new Set<string>()
          const targetKeys = Array.from(op.target.entries.keys())
          for (let i = 0; i < targetKeys.length; i++) {
            const e = op.target.entries.get(targetKeys[i]) as BmEntry
            if (e.id !== '') {
              suspect.add(e.id)
            }
          }
          const observedKeys = Array.from(op.observed.entries.keys())
          for (let i = 0; i < observedKeys.length; i++) {
            const e = op.observed.entries.get(observedKeys[i]) as BmEntry
            suspect.delete(e.id)
          }
          const baseKeys = Array.from(base.entries.keys())
          for (let i = 0; i < baseKeys.length; i++) {
            const e = base.entries.get(baseKeys[i]) as BmEntry
            suspect.delete(e.id)
          }
          if (remote.exists) {
            const doc = parseBookmarksHtmlSync(remote.body)
            for (let i = 0; i < doc.entries.length; i++) {
              if (doc.entries[i].id !== '' && suspect.has(doc.entries[i].id)) {
                throw new SyncResultError(101,
                  'Ambiguous bookmark ID after interrupted upload. Choose pull or push to resolve.')
              }
            }
          }
        }
        recovered = op.observed
      }
    }
    const remoteDoc = remote.exists ? parseBookmarksHtmlSync(remote.body) : null
    if (remoteDoc !== null && mode !== SyncOpMode.PUSH &&
      remoteDoc.entries.length !== (remote.body.match(/<(?:a|h3)\b[^>]*>/ig) ?? []).length) {
      throw new SyncResultError(301, 'Incomplete bookmark records')
    }
    const firstSync = state.base === null
    const remoteNorm = normalizeRemoteTree(remoteDoc, base, localTree, recovered, firstSync,
      Math.floor(remote.mtime / 1000))
    const effectiveMode = remote.exists ? mode : SyncOpMode.PUSH
    let merged: BmTree
    try {
      merged = mergeTrees(base, localTree, remoteNorm, effectiveMode)
    } catch (error) {
      const message = error instanceof Error ? error.message : 'merge failed'
      if (remote.exists && (mode === SyncOpMode.SYNC || mode === SyncOpMode.MERGE)) {
        throw new SyncResultError(101, message, true, remote.mtime,
          await sha256Hex(remote.body), localTree)
      }
      throw new SyncResultError(
        mode === SyncOpMode.PULL ? 301 : (mode === SyncOpMode.PUSH ? 201 : 101), message)
    }
    if (mode === SyncOpMode.SYNC && localTree.entries.size > 0 && merged.entries.size === 0) {
      throw new SyncResultError(101, 'Empty remote bookmarks require confirmation', true, remote.mtime,
        await sha256Hex(remote.body), localTree)
    }
    if (effectiveMode === SyncOpMode.SYNC || effectiveMode === SyncOpMode.PUSH) {
      if (lock === null) {
        throw new SyncResultError(201, 'bookmark lock missing')
      }
      await lock.check()
      const html = writeBookmarksHtmlSync(treeToRawEntries(merged), merged.highestId)
      const op: SyncOpState = {
        observed: remoteNorm,
        baseline: merged,
        target: merged,
        confirmed: false,
        before: remote.exists ? await sha256Hex(remote.body) : '',
        after: await sha256Hex(html)
      }
      writeSyncState(statePath, { base: state.base, op: op })
      await client.putRemoteFile(bookmarksPath, html, 'text/html',
        remote.exists ? WebDavClient.conditionalHeaders(remote) : { 'If-None-Match': '*' })
      op.confirmed = true
      writeSyncState(statePath, { base: state.base, op: op })
    }
    client.checkIdentity()
    if (mode !== SyncOpMode.PUSH && !treesEqual(localTree, merged, false)) {
      await applyTreeToLocal(merged, expected)
    }
    writeSyncState(statePath, { base: lock === null ? remoteNorm : merged, op: null })
    return null
  }
}

function treeToRawEntries(tree: BmTree): RawSyncEntry[] {
  const list: RawSyncEntry[] = []
  const keys = Array.from(tree.entries.keys())
  for (let i = 0; i < keys.length; i++) {
    const e = tree.entries.get(keys[i]) as BmEntry
    const r = new RawSyncEntry(e.uuid)
    r.parent = e.parent
    r.title = e.title
    r.url = e.url
    r.order = e.order
    r.created = e.created
    r.updated = e.updated
    r.id = e.id
    r.tags = e.tags
    list.push(r)
  }
  return list
}

// 手动/自动同步编排结果：冲突载荷或按错误码汇总的问题列表
export class WebDavSyncIssue {
  readonly code: number
  readonly message: string
  readonly directMessage: boolean

  constructor(code: number, message: string, directMessage: boolean = false) {
    this.code = code
    this.message = message
    this.directMessage = directMessage
  }
}

export class WebDavSyncReport {
  conflict: SyncResultError | null = null
  issues: WebDavSyncIssue[] = []
  succeeded: number = 0
}

// 数据位：16 书签 / 32 设置 / 64 主页收藏
let webDavSyncRunning: boolean = false

export async function runWebDavSync(mode: SyncOpMode, flags: number,
  retry: SyncResultError | null): Promise<WebDavSyncReport> {
  if (!AppSettings.getInstance().webdavConfigured() || (flags & 112) === 0) {
    const invalid = new WebDavSyncReport()
    invalid.issues.push(new WebDavSyncIssue(101, webDavText('webdav_not_configured')))
    return invalid
  }
  if (webDavSyncRunning) {
    const busy = new WebDavSyncReport()
    busy.issues.push(new WebDavSyncIssue(302, 'sync already running'))
    return busy
  }
  webDavSyncRunning = true
  const client = WebDavClient.getInstance()
  client.beginSync()
  try {
    return await runWebDavSyncTransaction(mode, flags, retry)
  } finally {
    client.endSync()
    webDavSyncRunning = false
  }
}

async function runWebDavSyncTransaction(mode: SyncOpMode, flags: number,
  retry: SyncResultError | null): Promise<WebDavSyncReport> {
  const report = new WebDavSyncReport()
  const settings = AppSettings.getInstance()
  if ((flags & 16) !== 0) {
    const err = await WebDavBookmarkSync.getInstance().sync(mode, retry)
    if (err !== null) {
      if (err.isConflict) {
        report.conflict = err
      } else {
        report.issues.push(new WebDavSyncIssue(err.code, err.message, err.directMessage))
      }
      if (err.fatal) {
        return report
      }
    } else {
      report.succeeded++
    }
  }
  // 处理冲突时只重试书签，不重复推送或覆盖其他数据。
  if (retry !== null) {
    return report
  }
  const operation = mode === SyncOpMode.PULL ? 'pull' : mode === SyncOpMode.PUSH ? 'push' : 'sync'
  if ((flags & 64) !== 0) {
    try {
      await syncWebDavData('favorites', operation)
      report.succeeded++
    } catch (error) {
      report.issues.push(new WebDavSyncIssue(mode === SyncOpMode.PULL ? 301 : 201,
        error instanceof Error ? error.message : 'favorites sync failed', error instanceof WebDavError))
      if (error instanceof WebDavError && error.fatal) {
        return report
      }
    }
  }
  if ((flags & 32) !== 0) {
    try {
      await syncWebDavData('settings', operation)
      report.succeeded++
    } catch (error) {
      report.issues.push(new WebDavSyncIssue(mode === SyncOpMode.PULL ? 301 : 201,
        error instanceof Error ? error.message : 'settings sync failed', error instanceof WebDavError))
    }
  }
  if (report.succeeded > 0 && report.conflict === null && report.issues.length === 0) {
    WebDavClient.getInstance().checkIdentity()
    settings.setWebdavLastSyncTime(Date.now())
  }
  return report
}

// 启动自动同步：开关开启、配置完整、数据位非零，距上次同步至少 15 分钟。
// 静默执行，冲突/错误不弹 UI
export function maybeAutoWebDavSync(): void {
  const settings = AppSettings.getInstance()
  if (!settings.webdavAutoSync) {
    return
  }
  if (!settings.webdavConfigured()) {
    return
  }
  if ((settings.webdavSyncFlags & (16 | 32 | 64)) === 0) {
    return
  }
  const elapsed = Date.now() - settings.webdavLastSyncTime
  if (settings.webdavLastSyncTime !== 0 && elapsed >= 0 && elapsed < 900000) {
    return
  }
  runWebDavSync(SyncOpMode.SYNC, settings.webdavSyncFlags, null).then(() => {
  }).catch(() => {
  })
}
