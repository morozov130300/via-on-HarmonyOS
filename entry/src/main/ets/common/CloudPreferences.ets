import { preferences, relationalStore } from '@kit.ArkData'
import { fileIo as fs } from '@kit.CoreFileKit'
import { BrowserDb, CLOUD_COLUMNS } from './Database'
import { favoriteAsset, settingAssets, fileDestinations, verifiedAssetHash, uploadFile, FileRestore } from './CloudFiles'
import { syncValue } from './WebDavRecords'

export enum CloudAction {
  Upload = '覆盖云空间',
  Sync = '和云空间合并',
  RestoreMerge = '合并本地数据',
  RestoreReplace = '覆盖本地数据'
}

const TABLES = Object.keys(CLOUD_COLUMNS).concat(['settings'])
const INVALID = '云空间数据或附件不完整，操作已停止。'
const CHANGED = '云空间或本地数据在同步时发生变化，请重试。'

function rowId(key: string): number {
  let code = 0
  for (let i = 0; i < key.length; i++) {
    code = (Math.imul(31, code) + key.charCodeAt(i)) >>> 0
  }
  return code + 2
}

interface CloudValue {
  key: string
  value: Object
  attachments: number
  signature: string
  ts: number
}

type Bucket = relationalStore.ValuesBucket

class Item {
  row: Bucket
  files: relationalStore.Assets = []
  targets: string[] = []
  hashes: string[] = []
  remote: boolean
  stamp: number = 0
  valid: boolean = true

  constructor(row: Bucket, remote: boolean) {
    this.row = row
    this.remote = remote
  }

  value(): string {
    return syncValue(this.row) + '|' + this.hashes.join(',')
  }
}

type Items = Map<string, Item>
type Snapshot = Map<string, Items>

function table(data: Snapshot, name: string): Items {
  return data.get(name) as Items
}

function identity(name: string, row: Bucket): string {
  if (name === 'settings') {
    return row['key'] as string
  }
  if (name === 'bookmarks' || name === 'bookmark_folders') {
    return row['sync_uuid'] as string
  }
  return row['url'] as string
}

function put(items: Items, key: string, item: Item): void {
  if (!key || items.has(key) || !Number.isSafeInteger(item.row['id'])) {
    throw new Error(INVALID)
  }
  items.set(key, item)
}

function snapshotText(data: Snapshot, allowMissing: boolean = false): string {
  const list: string[] = []
  for (const name of TABLES) {
    const items = table(data, name)
    for (const key of Array.from(items.keys()).sort()) {
      const item = items.get(key) as Item
      if (!item.valid && !allowMissing) {
        throw new Error(INVALID)
      }
      list.push(JSON.stringify([name, key, item.valid ? item.value() : 'missing:' + item.value()]))
    }
  }
  return list.join('\n')
}

function readBase(raw: string): Map<string, string> {
  const result = new Map<string, string>()
  if (raw !== '') {
    for (const line of raw.split('\n')) {
      const values = JSON.parse(line) as string[]
      result.set(values[0] + ':' + values[1], values[2])
    }
  }
  return result
}

function validate(data: Snapshot): void {
  const parents = new Map<number, number>()
  const files = new Map<string, string>()
  for (const item of table(data, 'bookmark_folders').values()) {
    parents.set(Number(item.row['id']), Number(item.row['parent_id']))
  }
  for (const name of TABLES) {
    const ids = new Set<number>()
    for (const item of table(data, name).values()) {
      const id = Number(item.row['id'])
      if (!item.valid || ids.has(id) || (name !== 'settings' && typeof item.row['title'] !== 'string') ||
        (name !== 'bookmark_folders' && name !== 'settings' && !item.row['url'])) {
        throw new Error(INVALID)
      }
      ids.add(id)
      if (name === 'bookmarks' || name === 'bookmark_folders') {
        let cursor = Number(item.row[name === 'bookmarks' ? 'folder_id' : 'parent_id'])
        const seen = new Set<number>()
        while (cursor !== 0) {
          if (!parents.has(cursor) || seen.has(cursor)) {
            throw new Error(INVALID)
          }
          seen.add(cursor)
          cursor = parents.get(cursor) as number
        }
      }
      for (let i = 0; i < item.targets.length; i++) {
        const path = item.targets[i]
        if (files.has(path) && files.get(path) !== item.hashes[i]) {
          throw new Error(INVALID)
        }
        files.set(path, item.hashes[i])
      }
    }
  }
}

function choose(name: string, base: string | undefined, local?: Item, remote?: Item): Item | undefined {
  if (local === undefined || remote === undefined) {
    const remaining = local ?? remote
    return remaining?.value() === base ? undefined : remaining
  }
  if (!remote.valid && local.valid && local.row['value'] === remote.row['value'] &&
    local.row['icon'] === remote.row['icon'] && local.files.length > 0) {
    return local
  }
  if (!local.valid || !remote.valid) {
    throw new Error(INVALID)
  }
  if (local.value() === remote.value() || local.value() === base) {
    return remote
  }
  if (remote.value() === base) {
    return local
  }
  if (name === 'settings') {
    return remote.stamp > local.stamp && local.stamp > 0 ? remote : local
  }
  if (name === 'history') {
    return Number(remote.row['visited']) > Number(local.row['visited']) ? remote : local
  }
  const previous = base === undefined ? null : JSON.parse(base.substring(0, base.lastIndexOf('|'))) as Bucket
  const newer = name === 'home_favs' || (previous !== null &&
    Number(remote.row['updated_at']) > Number(local.row['updated_at']))
  const chosen = newer ? remote : local
  const row: Bucket = {}
  for (const key of Object.keys(local.row)) {
    const l = local.row[key]
    const r = remote.row[key]
    row[key] = previous !== null && previous[key] === l ? r :
      previous !== null && previous[key] === r ? l : chosen.row[key]
  }
  const source = row['icon'] === chosen.row['icon'] ? chosen : newer ? local : remote
  const result = new Item(row, source.remote)
  result.files = source.files
  result.hashes = source.hashes
  result.targets = source.targets
  return result
}

function combine(action: CloudAction, local: Snapshot, cloud: Snapshot, base: Map<string, string>): Snapshot {
  const result: Snapshot = new Map<string, Items>()
  for (const name of TABLES) {
    const left = table(local, name)
    const right = table(cloud, name)
    const merged: Items = new Map<string, Item>()
    const keys = new Set<string>(Array.from(left.keys()).concat(Array.from(right.keys())))
    for (const key of keys) {
      const l = left.get(key)
      const r = right.get(key)
      const target = action === CloudAction.Upload ? l : action === CloudAction.RestoreReplace ? r :
        action === CloudAction.RestoreMerge ? r ?? l : choose(name, base.get(name + ':' + key), l, r)
      if (target !== undefined) {
        put(merged, key, target)
      }
    }
    if ((action === CloudAction.Upload || action === CloudAction.RestoreReplace) &&
      merged.size === 0 && (left.size + right.size > 0 || name === 'settings')) {
      throw new Error('云空间覆盖已停止，来源数据为空。')
    }
    result.set(name, merged)
  }
  validate(result)
  return result
}

export class CloudPreferences {
  private context: Context
  private store: preferences.Preferences
  private keys: string[]
  private db: BrowserDb = BrowserDb.getInstance()

  constructor(context: Context, store: preferences.Preferences, keys: string[]) {
    this.context = context
    this.store = store
    this.keys = keys
  }

  private async checkFiles(item: Item, key: string, value: Object, count: number, signature: string): Promise<void> {
    const root = this.context.filesDir
    try {
      if (!item.remote) {
        if (key === 'icon') {
          const icon = favoriteAsset(root, value as string)
          item.files = icon === null ? [] : [icon]
        } else {
          item.files = settingAssets(root, key, value)
          count = item.files.length
          if ((key === 'homeBgImage' || key === 'homeLogoImage') && item.files.length > 0) {
            value = item.files[0].name
            item.row['value'] = value as string
          }
        }
      }
      item.files.sort((a: relationalStore.Asset, b: relationalStore.Asset): number =>
        a.name === b.name ? 0 : a.name < b.name ? -1 : 1)
      item.targets = fileDestinations(root, key, value, item.files, count)
      for (let i = 0; i < item.files.length; i++) {
        const file = item.files[i]
        const path = item.targets[i]
        const base = this.context.distributedFilesDir + '/uia'
        const suffix = path.substring(root.length)
        item.hashes.push(await verifiedAssetHash(file, item.remote, base, suffix))
      }
      if (item.remote && signature.startsWith('sha256:') && signature !== 'sha256:' + item.hashes.join(',')) {
        throw new Error(INVALID)
      }
    } catch (error) {
      item.valid = false
    }
  }

  private async settings(source: relationalStore.RdbStore | relationalStore.Transaction, remote: boolean): Promise<Items> {
    const result: Items = new Map<string, Item>()
    if (!remote) {
      const values = this.store.getAllSync() as Record<string, preferences.ValueType>
      const stamps = JSON.parse(this.store.getSync('uia_cloud_pending', '{}') as string) as Record<string, number>
      for (const key of this.keys) {
        const value = values[key]
        if (value === undefined) {
          continue
        }
        if (typeof value !== 'boolean' && typeof value !== 'number' && typeof value !== 'string') {
          throw new Error(INVALID)
        }
        const item = new Item({ id: rowId(key), key: key, value: value }, false)
        item.stamp = stamps[key] ?? 0
        await this.checkFiles(item, key, value, 0, '')
        put(result, key, item)
      }
      return result
    }
    const rows = await source.querySql('SELECT id,data,attachments FROM settings ORDER BY id')
    let legacy: Record<string, Object> | undefined
    try {
      if (rows.rowCount < 0) {
        throw new Error(INVALID)
      }
      while (rows.goToNextRow()) {
        const id = rows.getDouble(0)
        if (id === 1) {
          legacy = (JSON.parse(rows.getString(1)) as Record<string, Object>)['kv'] as Record<string, Object>
          continue
        }
        const data = JSON.parse(rows.getString(1)) as CloudValue
        const value = data.value
        if (rowId(data.key) !== id || !this.keys.includes(data.key) || !Number.isSafeInteger(data.ts) ||
          (typeof value !== 'number' && typeof value !== 'string' && typeof value !== 'boolean')) {
          throw new Error(INVALID)
        }
        const item = new Item({ id: id, key: data.key, value: value }, true)
        item.stamp = data.ts
        item.files = rows.isColumnNull(2) ? [] : rows.getAssets(2)
        await this.checkFiles(item, data.key, value, data.attachments, data.signature ?? '')
        put(result, data.key, item)
      }
    } finally {
      rows.close()
    }
    if (legacy !== undefined && result.size === 0) {
      for (const key of this.keys) {
        const value = legacy[key]
        if (typeof value === 'string' || typeof value === 'boolean' || typeof value === 'number') {
          const item = new Item({ id: rowId(key), key: key, value: value }, true)
          await this.checkFiles(item, key, value, 0, '')
          put(result, key, item)
        }
      }
    }
    return result
  }

  private async snapshot(source: relationalStore.RdbStore | relationalStore.Transaction, remote: boolean): Promise<Snapshot> {
    const result: Snapshot = new Map<string, Items>()
    for (const name of Object.keys(CLOUD_COLUMNS)) {
      const items: Items = new Map<string, Item>()
      const picture = remote && name === 'home_favs'
      const rows = await source.querySql('SELECT ' + CLOUD_COLUMNS[name] + (picture ? ', picture' : '') +
        ' FROM ' + name + ' ORDER BY id')
      try {
        if (rows.rowCount < 0) {
          throw new Error(INVALID)
        }
        while (rows.goToNextRow()) {
          const row: Bucket = {}
          const fields = CLOUD_COLUMNS[name].split(', ')
          for (let i = 0; i < fields.length; i++) {
            const key = fields[i]
            row[key] = ['title', 'url', 'folder', 'sync_uuid', 'icon'].includes(key) ?
              rows.getString(i) : rows.getDouble(i)
          }
          const item = new Item(row, remote)
          if (name === 'home_favs') {
            const icon = row['icon'] as string
            if (picture && !rows.isColumnNull(fields.length)) {
              item.files = [rows.getAsset(fields.length)]
            }
            await this.checkFiles(item, 'icon', icon, icon.startsWith('file://') ? 1 : 0, '')
          }
          put(items, identity(name, row), item)
        }
        if (rows.rowCount !== items.size) {
          throw new Error(INVALID)
        }
      } finally {
        rows.close()
      }
      result.set(name, items)
    }
    result.set('settings', await this.settings(source, remote))
    return result
  }

  private async write(tx: relationalStore.Transaction, name: string, before: Items, after: Items,
    remote: boolean): Promise<void> {
    for (const key of before.keys()) {
      const existing = before.get(key) as Item
      const changed = after.get(key)
      if (changed === undefined || existing.row['id'] !== changed.row['id']) {
        await tx.delete(new relationalStore.RdbPredicates(name).equalTo('id', existing.row['id']))
      }
    }
    for (const key of after.keys()) {
      const next = after.get(key) as Item
      const current = before.get(key)
      if (current?.valid && current.value() === next.value()) {
        continue
      }
      let row: Bucket = {}
      for (const field of Object.keys(next.row)) {
        row[field] = next.row[field]
      }
      if (remote && (name === 'settings' || name === 'home_favs')) {
        const files: relationalStore.Assets = []
        for (let i = 0; i < next.files.length; i++) {
          files.push(next.remote ? next.files[i] : await uploadFile(this.context, next.files[i], next.hashes[i]))
        }
        if (name === 'settings') {
          const data: CloudValue = { key: key, value: row['value'] as Object, attachments: files.length,
            ts: Math.max(Date.now(), (current?.stamp ?? 0) + 1), signature: 'sha256:' + next.hashes.join(',') }
          row = { id: rowId(key), data: JSON.stringify(data), attachments: files.length > 0 ? files : null }
        } else {
          row['picture'] = files.length === 0 ? null : files[0]
        }
      }
      const where = new relationalStore.RdbPredicates(name).equalTo('id', row['id'])
      if (current === undefined || current.row['id'] !== row['id']) {
        await tx.insert(name, row)
      } else if (await tx.update(row, where) !== 1) {
        throw new Error(CHANGED)
      }
    }
  }

  private async publish(store: relationalStore.RdbStore, cloud: Snapshot, result: Snapshot): Promise<void> {
    const tx = await store.createTransaction()
    try {
      for (const name of TABLES) {
        await this.write(tx, name, table(cloud, name), table(result, name), true)
      }
      await tx.delete(new relationalStore.RdbPredicates('settings').equalTo('id', 1))
      await tx.commit()
    } catch (error) {
      await tx.rollback()
      throw error as Error
    }
    await this.db.transferCloud(relationalStore.SyncMode.SYNC_MODE_TIME_FIRST)
    await this.db.transferCloud(relationalStore.SyncMode.SYNC_MODE_CLOUD_FIRST)
    const verified = await this.snapshot(store, true)
    if (snapshotText(verified) !== snapshotText(result)) {
      throw new Error('云空间回读与预期不一致，请重试。')
    }
  }

  private async restoreFiles(result: Snapshot, files: FileRestore, dir: string): Promise<void> {
    for (const name of ['settings', 'home_favs']) {
      for (const item of table(result, name).values()) {
        if (item.remote) {
          for (let i = 0; i < item.files.length; i++) {
            await files.replace(item.files[i], item.targets[i], dir, item.hashes[i])
          }
        }
      }
    }
  }

  private applySettings(items: Items): void {
    for (const key of this.keys) {
      const item = items.get(key)
      if (item === undefined) {
        if (this.store.hasSync(key)) {
          this.store.deleteSync(key)
        }
      } else {
        const value = (key === 'homeBgImage' || key === 'homeLogoImage') && item.targets.length > 0 ?
          item.targets[0] : item.row['value'] as preferences.ValueType
        if (this.store.getSync(key, '') !== value || !this.store.hasSync(key)) {
          this.store.putSync(key, value)
        }
      }
    }
    this.store.flushSync()
  }

  async run(action: CloudAction, reload: () => Promise<void>, begin: () => Promise<void>,
    finish: (success: boolean) => Promise<void>): Promise<void> {
    const source = await this.db.localStore()
    const cache = await this.db.cloudStore()
    const state = await source.querySql('SELECT baseline FROM cloud_state WHERE id=1')
    const base = readBase(state.goToFirstRow() ? state.getString(0) : '')
    state.close()
    await this.db.transferCloud(relationalStore.SyncMode.SYNC_MODE_CLOUD_FIRST)
    const local = await this.snapshot(source, false)
    const cloud = await this.snapshot(cache, true)
    const result = combine(action, local, cloud, base)
    const sending = action === CloudAction.Upload || action === CloudAction.Sync
    if (sending) {
      await this.publish(cache, cloud, result)
    }
    const dir = this.context.cacheDir + '/cloud_restore_' + Date.now()
    const files = new FileRestore()
    const apply = action !== CloudAction.Upload
    let committed = false
    if (apply) {
      await begin()
    }
    try {
      await this.db.restoreTransaction(async (tx: relationalStore.Transaction): Promise<void> => {
        const current = await this.snapshot(tx, false)
        // 恢复前本地文件可能缺失。并发检查仍比较原记录和缺失状态，写入后再做完整校验。
        if (snapshotText(current, !sending) !== snapshotText(local, !sending)) {
          throw new Error(CHANGED)
        }
        if (apply) {
          fs.mkdirSync(dir, true)
          await this.restoreFiles(result, files, dir)
          for (const name of Object.keys(CLOUD_COLUMNS)) {
            await this.write(tx, name, table(local, name), table(result, name), false)
          }
          this.applySettings(table(result, 'settings'))
          await reload()
          if (snapshotText(await this.snapshot(tx, false)) !== snapshotText(result)) {
            throw new Error('云空间恢复校验未通过，已停止恢复。')
          }
        }
        const baseline = snapshotText(sending ? result : cloud)
        await tx.execute('INSERT OR REPLACE INTO cloud_state(id,baseline,last_success) VALUES (1,?,?)', [baseline, Date.now()])
      })
      committed = true
    } finally {
      if (apply) {
        try {
          if (!committed) {
            files.rollback()
          }
        } finally {
          await finish(committed)
          if (fs.accessSync(dir)) {
            fs.rmdirSync(dir)
          }
        }
      }
    }
  }
}
