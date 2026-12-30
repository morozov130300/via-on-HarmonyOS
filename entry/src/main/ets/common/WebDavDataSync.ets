import { util } from '@kit.ArkTS'
import { WebDavClient, WebDavError } from './WebDav'
import { WebDavJournal, SyncTextState, SyncTextOperation } from './WebDavJournal'
import { BrowserDb } from './Database'
import { AppSettings } from './Settings'
import { BackupSettings } from './BackupSettings'
import { AppContextHolder } from './Reader'
import { HomeFavRec } from './Types'
import { SyncFavorite, parseSyncFavorites, writeSyncFavorites, mergeSyncFavorites,
  parseSyncSettings, normalizeSyncSettings, mergeSyncSettings, syncValue } from './WebDavRecords'
import { decodeSyncScript } from './SyncScriptCodec'

interface DataSnapshot {
  text: string
  favorites: HomeFavRec[]
  attachments: Record<string, string>
  revision: number
}

function canonical(kind: string, text: string): string {
  if (text === '') {
    return ''
  }
  if (kind === 'favorites') {
    return writeSyncFavorites(parseSyncFavorites(text))
  }
  const records = parseSyncSettings(text)
  return Array.from(records.keys()).sort().map((key: string): string =>
    `${key}:${syncValue(records.get(key)?.data)}`).join('\n')
}

function merge(kind: string, base: string, local: string, remote: string, remoteBase: string = base): string {
  return kind === 'favorites' ? mergeSyncFavorites(base, local, remote) :
    remote === '' ? local : mergeSyncSettings(base, local, remote, remoteBase)
}

async function snapshot(kind: string): Promise<DataSnapshot> {
  const settings = AppSettings.getInstance()
  const context = AppContextHolder.getContext()
  if (context === null) {
    throw new Error('application context unavailable')
  }
  for (let attempt = 0; attempt < 3; attempt++) {
    const result: DataSnapshot = { text: '', favorites: [], attachments: {}, revision: settings.mutationRevision }
    if (kind === 'favorites') {
      result.favorites = await BrowserDb.getInstance().listHomeFavs(true)
      const records = new Map<string, SyncFavorite>()
      for (const item of result.favorites) {
        records.set(item.url, new SyncFavorite(item.url, item.title, item.position))
      }
      result.text = writeSyncFavorites(records)
      return result
    }
    result.text = await BackupSettings.buildSettingsTxt(settings, context,
      (name: string, content: string): void => { result.attachments[name] = content }, true)
    if (settings.mutationRevision === result.revision) {
      result.text = normalizeSyncSettings(result.text)
      return result
    }
  }
  throw new Error('Local settings changed during synchronization')
}

async function prepareSettings(client: WebDavClient, target: string,
  localAttachments: Record<string, string>): Promise<Record<string, string>> {
  const attachments: Record<string, string> = {}
  for (const item of parseSyncSettings(target).values()) {
    const path = item.data['path']
    if ((item.type === 'script' || item.type === 'filters') && typeof path === 'string' && path !== '') {
      if (path.includes('/') || path.includes('\\') || path === '.' || path === '..') {
        throw new Error('Invalid settings attachment path')
      }
      if (localAttachments[path] !== undefined) {
        attachments[path] = localAttachments[path]
      } else {
        const remote = await client.getRemoteFile(client.remoteFilePath(path))
        if (!remote.exists) {
          throw new Error(`Missing settings attachment: ${path}`)
        }
        attachments[path] = remote.body
      }
    }
    if (item.type === 'script' && typeof item.data['code'] === 'string') {
      await decodeSyncScript(item.data['code'] as string)
    }
  }
  return attachments
}

async function publishAttachments(client: WebDavClient, target: string,
  local: Record<string, string>): Promise<void> {
  for (const item of parseSyncSettings(target).values()) {
    const path = item.data['path']
    if (typeof path === 'string' && local[path] !== undefined) {
      try {
        await client.putRemoteFile(client.remoteFilePath(path), local[path], 'text/plain', { 'If-None-Match': '*' })
      } catch (error) {
        if (!(error instanceof WebDavError) || error.status !== 412) {
          throw error as Error
        }
        const existing = await client.getRemoteFile(client.remoteFilePath(path))
        if (existing.body !== local[path]) {
          throw new Error('Settings attachment changed during synchronization')
        }
      }
    }
  }
}

// 每个服务器、账号和数据类型使用独立基线；先持久化操作，再执行远端与本地提交。
export async function syncWebDavData(kind: string, mode: string): Promise<void> {
  const client = WebDavClient.getInstance()
  const settings = AppSettings.getInstance()
  const db = BrowserDb.getInstance()
  const context = AppContextHolder.getContext()
  if (context === null) {
    throw new Error('application context unavailable')
  }
  const path = client.remoteFilePath(kind === 'favorites' ? 'favorites.txt' : 'settings.txt')
  const journal = await WebDavJournal.open(`${path}\n${settings.webdavUser}`)
  await client.ensureDirectory()
  for (let attempt = 0; attempt < 3; attempt++) {
    const state = journal.read()
    const current = await snapshot(kind)
    const remote = await client.getRemoteFile(path)
    if (mode === 'pull' && !remote.exists) {
      throw new WebDavError('GET', 404)
    }
    const before = remote.exists ? remote.body : ''
    if (kind === 'settings' && remote.exists && mode !== 'push' &&
      !parseSyncSettings(before).has('settings\u0000')) {
      throw new Error('Missing settings record')
    }
    const remoteFingerprint = canonical(kind, before)
    let local = current.text
    let base = state.local
    const pending = state.operation
    if (pending !== null && mode === 'sync') {
      const applied = kind === 'favorites' ? db.hasFavoriteSyncReceipt(journal.key, pending.id) :
        settings.hasSettingsSyncReceipt(journal.key, pending.id)
      if (applied) {
        base = pending.target
      } else if (pending.confirmed || remoteFingerprint === canonical(kind, pending.target)) {
        local = merge(kind, pending.original, local, pending.target)
        base = pending.target
      } else if (pending.upload && remoteFingerprint !== canonical(kind, pending.before)) {
        throw new Error(`Remote ${kind} changed after an interrupted upload. Choose download or upload.`)
      } else {
        local = merge(kind, pending.original, local, pending.target)
      }
    }
    const target = mode === 'push' ? current.text : mode === 'pull' ? before : !remote.exists ? local :
      merge(kind, base, local, before, pending === null ? state.remote : base)
    if (kind === 'favorites' && mode === 'sync' && current.favorites.length > 0 && target.trim() === '') {
      throw new Error('Empty favorites require explicit download')
    }
    const fingerprint = canonical(kind, target)
    const upload = mode !== 'pull' && (!remote.exists || fingerprint !== remoteFingerprint)
    const unchanged = mode === 'sync' && pending === null && kind === 'settings' &&
      canonical(kind, state.local) === canonical(kind, current.text) && canonical(kind, state.remote) === fingerprint
    const applyLocal = mode !== 'push' && !unchanged && (fingerprint !== canonical(kind, current.text) ||
      kind === 'favorites' && parseSyncFavorites(target).size !== current.favorites.length)
    const attachments: Record<string, string> = kind === 'settings' && applyLocal ?
      await prepareSettings(client, target, current.attachments) : {}
    if (upload && mode === 'sync' && remote.exists && kind === 'favorites' &&
      (remote.etag === '' || remote.etag.startsWith('W/'))) {
      throw new Error('Safe favorites upload requires a strong ETag. Use manual upload to replace the remote file.')
    }
    const operationId = util.generateRandomUUID(false)
    const operation: SyncTextOperation = {
      id: operationId, original: current.text, target: target, before: before,
      confirmed: !upload, upload: upload
    }
    const next: SyncTextState = { local: state.local, remote: state.remote, operation: operation }
    if (upload || applyLocal) {
      journal.write(next)
    }
    if (upload) {
      if (kind === 'settings') {
        await publishAttachments(client, target, current.attachments)
      }
      try {
        await client.putRemoteFile(path, target, 'text/plain', mode === 'push' ? undefined : WebDavClient.conditionalHeaders(remote))
      } catch (error) {
        if (error instanceof WebDavError && error.status === 412) {
          journal.write({ local: state.local, remote: state.remote, operation: null })
          if (mode === 'sync' && attempt < 2) {
            continue
          }
        }
        throw error as Error
      }
      operation.confirmed = true
      journal.write(next)
    }
    let localBase = applyLocal ? target : current.text
    client.checkIdentity()
    if (applyLocal) {
      if (kind === 'favorites') {
        if (!db.applySyncedHomeFavs(current.favorites, Array.from(parseSyncFavorites(target).values()), journal.key, operationId)) {
          if (mode === 'sync' && attempt < 2) {
            continue
          }
          throw new Error('Local favorites changed during synchronization')
        }
      } else {
        const latest = await snapshot(kind)
        if (canonical(kind, latest.text) !== canonical(kind, current.text)) {
          if (mode === 'sync' && attempt < 2) {
            continue
          }
          throw new Error('Local settings changed during download')
        }
        try {
          const revision = await BackupSettings.applySettingsTxt(target, (name: string): string | null => attachments[name] ?? null,
            settings, context, true, latest.revision, journal.key, operationId)
          if (revision === settings.mutationRevision) {
            const restored = await snapshot(kind)
            if (restored.revision === revision) {
              localBase = restored.text
            }
          }
        } catch (error) {
          if (mode === 'sync' && attempt < 2 && settings.mutationRevision !== latest.revision &&
            !settings.hasSettingsSyncReceipt(journal.key, operationId)) {
            continue
          }
          throw error as Error
        }
      }
    }
    if (upload || applyLocal || pending !== null || state.local !== localBase || state.remote !== target) {
      journal.write({ local: localBase, remote: target, operation: null })
    }
    client.checkIdentity()
    const times = settings.readWebDavSyncState()
    settings.writeWebDavSyncState(times['bookmarks'], kind === 'favorites' ? Date.now() : times['favorites'],
      kind === 'settings' ? Date.now() : times['settings'])
    return
  }
  throw new Error(`${kind} changed during synchronization. Try again.`)
}
