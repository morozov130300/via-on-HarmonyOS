import { preferences } from '@kit.ArkData'
import { BrowserDb, CloudRow } from './Database'
import { settingAssets, localSetting } from './CloudFiles'

const REVISIONS: string = 'uia_cloud_revisions'
const PENDING: string = 'uia_cloud_pending'
const LEGACY: string = 'uia_snapshot_ts'

interface CloudValue {
  key: string
  ts: number
  value: Object
  attachments: number
  signature: string
}

// 主键只由键名决定，新增和重排设置不改变既有行。1 保留给旧快照。
function rowId(key: string): number {
  let hash = 0
  for (let i = 0; i < key.length; i++) {
    hash = (Math.imul(31, hash) + key.charCodeAt(i)) >>> 0
  }
  return hash + 2
}

export class CloudPreferences {
  private store: preferences.Preferences
  private root: string
  private keys: string[]
  private pending: Record<string, number>
  private versions: Record<string, number>
  private queue: Promise<boolean> = Promise.resolve(false)

  constructor(store: preferences.Preferences, filesDir: string, keys: string[]) {
    this.store = store
    this.root = filesDir
    this.keys = keys
    this.pending = JSON.parse(store.getSync(PENDING, '{}') as string) as Record<string, number>
    this.versions = JSON.parse(store.getSync(REVISIONS, '{}') as string) as Record<string, number>
  }

  mark(keys: string[]): void {
    for (const key of keys) {
      if (this.keys.includes(key)) {
        this.pending[key] = Math.max(Date.now(), (this.pending[key] ?? 0) + 1, (this.versions[key] ?? 0) + 1)
      }
    }
    this.store.putSync(PENDING, JSON.stringify(this.pending))
  }

  reconcile(write: boolean): Promise<boolean> {
    this.queue = this.queue.catch((): boolean => false).then((): Promise<boolean> => this.merge(write))
    return this.queue
  }

  private async merge(write: boolean): Promise<boolean> {
    const db = BrowserDb.getInstance()
    const rows = await db.loadSettingsRows()
    const legacy = rows.get(1)
    const old = legacy === undefined ? null : JSON.parse(legacy.data) as Record<string, Object>
    const oldValues = old?.['kv'] as Record<string, Object> | undefined
    const oldTime = Number(old?.['ts']) || 0
    const localTime = Number(this.store.getSync(LEGACY, 0))
    const local = this.store.getAllSync() as Record<string, preferences.ValueType>
    const changes = new Map<number, CloudRow>()
    const written: Record<string, number> = {}
    let applied = false
    for (const key of this.keys) {
      const id = rowId(key)
      const row = rows.get(id)
      const remote = row === undefined ? null : JSON.parse(row.data) as CloudValue
      if (remote !== null && (remote.key !== key || !Number.isSafeInteger(remote.ts))) {
        throw new Error('Invalid cloud settings row')
      }
      const pending = this.pending[key] ?? 0
      const seen = this.versions[key] ?? 0
      const stamp = remote?.ts ?? oldTime
      const incoming = remote === null ? oldValues?.[key] : remote.value
      const previous = local[key]
      const hasLegacy = remote === null && oldTime > localTime && seen === 0 && incoming !== undefined &&
        !['homeBgImage', 'homeLogoImage', 'skin', 'uifont'].includes(key)
      if ((remote !== null || hasLegacy) && stamp > seen && stamp > pending &&
        (typeof incoming === 'string' || typeof incoming === 'boolean' || typeof incoming === 'number')) {
        const value = localSetting(this.root, key, incoming, row?.files ?? [], remote?.attachments ?? 0)
        if (value !== previous) {
          this.store.putSync(key, value as preferences.ValueType)
          applied = true
        }
        this.versions[key] = stamp
        if (pending !== 0) {
          this.pending[key] = 0
        }
        continue
      }
      if (!write || previous === undefined || (pending === 0 && remote !== null && remote.ts < seen)) {
        continue
      }
      const files = settingAssets(this.root, key, previous)
      const signature = files.map((file): string => file.name + ':' + file.size + ':' + file.modifyTime).join('|')
      const value: Object = (key === 'homeBgImage' || key === 'homeLogoImage') && files.length > 0 ?
        files[0].name : previous
      if (remote !== null && value === remote.value && signature === remote.signature) {
        this.pending[key] = 0
        this.versions[key] = remote.ts
        continue
      }
      const ts = Math.max(pending || Date.now(), seen + 1, stamp + 1)
      const record: CloudValue = { key: key, value: value, ts: ts, signature: signature, attachments: files.length }
      changes.set(id, new CloudRow(JSON.stringify(record), files))
      written[key] = ts
    }
    if (applied) {
      this.store.flushSync()
    }
    await db.saveSettingsRows(changes)
    for (const key of Object.keys(written)) {
      this.versions[key] = written[key]
      if ((this.pending[key] ?? 0) <= written[key]) {
        this.pending[key] = 0
      }
    }
    this.store.putSync(REVISIONS, JSON.stringify(this.versions))
    this.store.putSync(PENDING, JSON.stringify(this.pending))
    this.store.flushSync()
    return applied
  }
}
