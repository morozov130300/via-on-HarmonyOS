import { fileIo as fs } from '@kit.CoreFileKit'
import { relationalStore } from '@kit.ArkData'
import { BookmarkRec, BookmarkFolderRec, HistoryRec, DownloadRec, HomeFavRec } from './Types'
import { SyncFavorite, syncValue } from './WebDavRecords'

const SQL_CREATE_DOWNLOADS: string = 'CREATE TABLE IF NOT EXISTS downloads ' +
  '(id INTEGER PRIMARY KEY AUTOINCREMENT, url TEXT NOT NULL, path TEXT NOT NULL, ' +
  'mime TEXT DEFAULT \'\', size INTEGER DEFAULT 0, received INTEGER DEFAULT 0, ' +
  "status INTEGER DEFAULT 0, created INTEGER, error_message TEXT DEFAULT '', state INTEGER DEFAULT 0, " +
  "speed REAL DEFAULT 0, chunks INTEGER DEFAULT 1, flags INTEGER DEFAULT 0, priority INTEGER DEFAULT 0, " +
  "header TEXT DEFAULT '', updated_at INTEGER DEFAULT 0)"
// 下载器分块表
const SQL_CREATE_DOWNLOAD_CHUNKS: string = 'CREATE TABLE IF NOT EXISTS download_chunks ' +
  '(id INTEGER PRIMARY KEY AUTOINCREMENT, task_id INTEGER, start INTEGER, ' +
  'length INTEGER, downloaded INTEGER, flags INTEGER)'
const SYNC_TABLES: string[] = ['bookmarks', 'bookmark_folders', 'history', 'settings', 'home_favs']

export const CLOUD_COLUMNS: Record<string, string> = {
  'bookmarks': 'id, title, url, folder, created, click_times, folder_id, updated_at, ordering, sync_uuid',
  'bookmark_folders': 'id, title, parent_id, ordering, created, updated_at, sync_uuid',
  'history': 'id, title, url, visited',
  'home_favs': 'id, title, url, icon, position'
}

let syncUuidSeq: number = 0

// 稳定同步 uuid（时间-序号-随机）
export function genSyncUuid(): string {
  syncUuidSeq = (syncUuidSeq + 1) % 0xffffffff
  const rand = Math.floor(Math.random() * 0xffffffff).toString(16)
  return `${Date.now().toString(16)}-${syncUuidSeq.toString(16)}-${rand}`
}

// 同步树条目（时间为毫秒；url null = 文件夹）
export class SyncBookmarkEntry {
  uuid: string
  parentUuid: string = ''
  title: string = ''
  url: string | null = null
  order: number = 0
  created: number = 0
  updated: number = 0

  constructor(uuid: string) {
    this.uuid = uuid
  }
}

function readBookmark(resultSet: relationalStore.ResultSet): BookmarkRec {
  const rec = new BookmarkRec()
  rec.id = resultSet.getDouble(resultSet.getColumnIndex('id'))
  rec.title = resultSet.getString(resultSet.getColumnIndex('title'))
  rec.url = resultSet.getString(resultSet.getColumnIndex('url'))
  rec.folder = resultSet.getString(resultSet.getColumnIndex('folder'))
  rec.folderId = resultSet.getDouble(resultSet.getColumnIndex('folder_id'))
  rec.ordering = resultSet.getDouble(resultSet.getColumnIndex('ordering'))
  rec.created = resultSet.getDouble(resultSet.getColumnIndex('created'))
  rec.updatedAt = resultSet.getDouble(resultSet.getColumnIndex('updated_at'))
  return rec
}

function readBookmarkFolder(resultSet: relationalStore.ResultSet): BookmarkFolderRec {
  const rec = new BookmarkFolderRec()
  rec.id = resultSet.getDouble(resultSet.getColumnIndex('id'))
  rec.title = resultSet.getString(resultSet.getColumnIndex('title'))
  rec.parentId = resultSet.getDouble(resultSet.getColumnIndex('parent_id'))
  rec.ordering = resultSet.getDouble(resultSet.getColumnIndex('ordering'))
  rec.created = resultSet.getDouble(resultSet.getColumnIndex('created'))
  rec.updatedAt = resultSet.getDouble(resultSet.getColumnIndex('updated_at'))
  return rec
}

function readDownload(resultSet: relationalStore.ResultSet): DownloadRec {
  const rec = new DownloadRec()
  rec.id = resultSet.getDouble(resultSet.getColumnIndex('id'))
  rec.url = resultSet.getString(resultSet.getColumnIndex('url'))
  rec.path = resultSet.getString(resultSet.getColumnIndex('path'))
  rec.mime = resultSet.getString(resultSet.getColumnIndex('mime'))
  rec.size = resultSet.getDouble(resultSet.getColumnIndex('size'))
  rec.received = resultSet.getDouble(resultSet.getColumnIndex('received'))
  rec.status = resultSet.getDouble(resultSet.getColumnIndex('status'))
  rec.created = resultSet.getDouble(resultSet.getColumnIndex('created'))
  rec.errorMessage = resultSet.getString(resultSet.getColumnIndex('error_message'))
  rec.state = resultSet.getDouble(resultSet.getColumnIndex('state'))
  rec.speed = resultSet.getDouble(resultSet.getColumnIndex('speed'))
  rec.chunks = resultSet.getDouble(resultSet.getColumnIndex('chunks'))
  rec.flags = resultSet.getDouble(resultSet.getColumnIndex('flags'))
  rec.priority = resultSet.getDouble(resultSet.getColumnIndex('priority'))
  rec.header = resultSet.getString(resultSet.getColumnIndex('header'))
  rec.updatedAt = resultSet.getDouble(resultSet.getColumnIndex('updated_at'))
  return rec
}

export class BrowserDb {
  private static instance: BrowserDb | null = null
  private rdb: relationalStore.RdbStore | null = null
  private initPromise: Promise<void> | null = null
  private baseTables: Promise<void> | null = null
  private idSeq: number = 0
  private cloud: relationalStore.RdbStore | null = null

  static getInstance(): BrowserDb {
    if (BrowserDb.instance === null) {
      BrowserDb.instance = new BrowserDb()
    }
    return BrowserDb.instance
  }

  async init(context: Context): Promise<void> {
    // 拿到连接时旧库可能尚未补列。依赖完整表结构的调用方须等待同一次迁移。
    if (this.initPromise !== null) {
      await this.initPromise
      return
    }
    if (this.rdb !== null) {
      return
    }
    this.initPromise = this.openStore(context)
    try {
      await this.initPromise
    } catch (error) {
      this.rdb = null
      throw error as Error
    } finally {
      this.initPromise = null
    }
  }

  private async createTables(db: relationalStore.RdbStore, remote: boolean): Promise<void> {
    for (const name of Object.keys(CLOUD_COLUMNS)) {
      const schema = CLOUD_COLUMNS[name].split(', ').map((field: string): string => {
        if (field === 'id') {
          return 'id INTEGER PRIMARY KEY'
        }
        return field + (['title', 'url', 'folder', 'icon', 'sync_uuid'].includes(field) ?
          " TEXT DEFAULT ''" : ' INTEGER DEFAULT 0')
      })
      if (remote && name === 'home_favs') {
        schema.push('picture ASSET')
      }
      await db.executeSql('CREATE TABLE IF NOT EXISTS ' + name + ' (' + schema.join(', ') + ')')
    }
    if (remote) {
      await db.executeSql('CREATE TABLE IF NOT EXISTS settings (id INTEGER PRIMARY KEY, data TEXT, attachments ASSETS)')
      return
    }
    await db.executeSql(SQL_CREATE_DOWNLOADS)
    await db.executeSql(SQL_CREATE_DOWNLOAD_CHUNKS)
    await db.executeSql('CREATE TABLE IF NOT EXISTS favorite_sync_receipts (state_key TEXT PRIMARY KEY, operation_id TEXT NOT NULL)')
    await db.executeSql('CREATE TABLE IF NOT EXISTS cloud_state (id INTEGER PRIMARY KEY, baseline TEXT, last_success INTEGER)')
  }

  private async openLocal(context: Context): Promise<void> {
    const db = await relationalStore.getRdbStore(context, {
      name: 'uia_local.db', securityLevel: relationalStore.SecurityLevel.S1
    })
    try {
      await this.createTables(db, false)
      if (db.version === 0) {
        const oldPath = context.databaseDir + '/rdb/uia.db'
        if (!fs.accessSync(context.databaseDir + '/rdb/uia_local.db')) {
          throw new Error('Cannot locate local database')
        }
        if (fs.accessSync(oldPath)) {
          await this.importLegacy(context, db)
        }
        db.version = 1
      }
      this.rdb = db
    } catch (error) {
      await db.close()
      throw error as Error
    }
  }

  // 旧库只用作迁移来源。全部表在同一个事务中核实后才启用新库。
  private async importLegacy(context: Context, db: relationalStore.RdbStore): Promise<void> {
    await db.attach(context, { name: 'uia.db', securityLevel: relationalStore.SecurityLevel.S1 }, 'previous')
    try {
      const tables = new Set<string>()
      const names = await db.querySql("SELECT name FROM previous.sqlite_master WHERE type='table'")
      while (names.goToNextRow()) {
        tables.add(names.getString(0))
      }
      names.close()
      if (!tables.has('bookmarks') || !tables.has('history')) {
        throw new Error('Cannot read legacy data')
      }
      db.beginTransaction()
      try {
        for (const name of Object.keys(CLOUD_COLUMNS).concat(['downloads', 'download_chunks', 'favorite_sync_receipts'])) {
          const source = tables.has('local_' + name) ? 'local_' + name : name
          if (!tables.has(source)) {
            continue
          }
          const old = db.querySqlSync('SELECT * FROM previous.' + source + ' LIMIT 0')
          const columns = old.columnNames
          old.close()
          const current = db.querySqlSync('SELECT * FROM main.' + name + ' LIMIT 0')
          const fields = current.columnNames.filter((k: string): boolean =>
            columns.includes(k) || (k === 'sync_uuid' && columns.includes('uuid')))
          current.close()
          const select = fields.map((k: string): string => {
            if (k === 'sync_uuid' && columns.includes('uuid')) {
              return columns.includes(k) ? "COALESCE(NULLIF(sync_uuid,''),uuid,'')" : 'uuid'
            }
            return k
          }).join(',')
          const read = 'SELECT ' + select + ' FROM previous.' + source
          const written = 'SELECT ' + fields.join(',') + ' FROM main.' + name
          if (fields.length === 0) {
            throw new Error('No compatible columns in ' + name)
          }
          db.executeSync('INSERT OR IGNORE INTO main.' + name + '(' + fields.join(',') + ') ' + read)
          for (const sql of [read + ' EXCEPT ' + written, written + ' EXCEPT ' + read]) {
            const diff = db.querySqlSync(sql + ' LIMIT 1')
            const ok = diff.rowCount === 0
            diff.close()
            if (!ok) {
              throw new Error('Legacy comparison failed for ' + name)
            }
          }
        }
        for (const table of ['bookmarks', 'bookmark_folders']) {
          const missing = db.querySqlSync("SELECT id FROM " + table + " WHERE COALESCE(sync_uuid,'')=''")
          const ids: number[] = []
          while (missing.goToNextRow()) {
            ids.push(missing.getDouble(0))
          }
          missing.close()
          for (const id of ids) {
            db.updateSync({ sync_uuid: genSyncUuid() }, new relationalStore.RdbPredicates(table).equalTo('id', id))
          }
        }
        db.commit()
      } catch (error) {
        db.rollBack()
        throw error as Error
      }
    } finally {
      await db.detach('previous')
    }
  }

  private async openStore(context: Context): Promise<void> {
    this.baseTables = this.openLocal(context)
    try {
      await this.baseTables
    } finally {
      this.baseTables = null
    }
    try {
      const cloud = await relationalStore.getRdbStore(context, {
        name: 'uia.db', customDir: 'cloud', securityLevel: relationalStore.SecurityLevel.S1
      })
      await this.createTables(cloud, true)
      await cloud.setDistributedTables(SYNC_TABLES, relationalStore.DistributedType.DISTRIBUTED_CLOUD,
        { autoSync: false, autoSyncSwitch: false, asyncDownloadAsset: false })
      this.cloud = cloud
    } catch (error) {
      console.error('Cloud registration failed ' + (error as BusinessError).code)
    }
  }

  private genId(): number {
    this.idSeq = (this.idSeq + 1) % 1000
    return Date.now() * 1000 + this.idSeq
  }

  async clickBookmark(id: number): Promise<void> {
    if (this.rdb === null) {
      return
    }
    await this.rdb.executeSql(`UPDATE bookmarks SET click_times = click_times + 1 WHERE id = ${id}`)
  }

  async localStore(): Promise<relationalStore.RdbStore> {
    if (this.initPromise !== null) {
      await this.initPromise
    }
    if (this.rdb === null) {
      throw new Error('Database unavailable')
    }
    return this.rdb
  }

  async cloudStore(): Promise<relationalStore.RdbStore> {
    if (this.initPromise !== null) {
      await this.initPromise
    }
    if (this.cloud === null) {
      throw new Error('Cloud registration unavailable')
    }
    return this.cloud
  }

  transferCloud(mode: relationalStore.SyncMode): Promise<void> {
    return new Promise<void>((resolve, reject) => {
      if (this.cloud === null) {
        reject(new Error('Cloud registration unavailable'))
        return
      }
      let accepted = false
      let finished = false
      const timeout = setTimeout(() => reject(new Error('Cloud sync timed out')), 120000)
      const finish = (error?: Error): void => {
        if (error !== undefined) {
          clearTimeout(timeout)
          reject(error)
        } else if (accepted && finished) {
          clearTimeout(timeout)
          resolve()
        }
      }
      try {
        this.cloud.cloudSync(mode, SYNC_TABLES,
          (progress: relationalStore.ProgressDetails) => {
            if (progress.schedule !== relationalStore.Progress.SYNC_FINISH) {
              return
            }
            if (progress.code !== relationalStore.ProgressCode.SUCCESS) {
              finish(new Error('Cloud sync status ' + progress.code))
              return
            }
            for (const name of SYNC_TABLES) {
              const table = progress.details?.[name]
              if (table === undefined) {
                finish(new Error('Missing cloud sync table ' + name))
                return
              }
              if (!this.completeTransfer(table.upload) || !this.completeTransfer(table.download)) {
                finish(new Error('Incomplete cloud transfer for ' + name))
                return
              }
            }
            finished = true
            finish()
          }, (error: BusinessError) => {
            if (error) {
              finish(new Error('Cloud sync request failed ' + error.code))
              return
            }
            accepted = true
            finish()
          })
      } catch (error) {
        finish(error as Error)
      }
    })
  }

  private completeTransfer(stats: relationalStore.Statistic): boolean {
    return Number.isSafeInteger(stats.total) && stats.total >= 0 && stats.successful === stats.total &&
      stats.failed === 0 && stats.remained === 0
  }

  async restoreTransaction(action: (tx: relationalStore.Transaction) => Promise<void>): Promise<void> {
    if (this.rdb === null) {
      throw new Error('Database unavailable')
    }
    const tx = await this.rdb.createTransaction()
    try {
      await action(tx)
      await tx.commit()
    } catch (error) {
      await tx.rollback()
      throw error as Error
    }
  }

  // 查询书签（ordering 排序）
  async listBookmarks(folderId: number = 0): Promise<BookmarkRec[]> {
    const result: BookmarkRec[] = []
    if (this.rdb === null) {
      return result
    }
    const predicates = new relationalStore.RdbPredicates('bookmarks')
    predicates.equalTo('folder_id', folderId)
    predicates.orderByAsc('ordering')
    const resultSet = await this.rdb.query(predicates)
    while (resultSet.goToNextRow()) {
      result.push(readBookmark(resultSet))
    }
    resultSet.close()
    return result
  }

  async countBookmarkItemsByFolder(folderIds: number[]): Promise<Map<number, number>> {
    const counts: Map<number, number> = new Map<number, number>()
    if (this.rdb === null || folderIds.length === 0) {
      return counts
    }
    const ids: string[] = []
    for (let i = 0; i < folderIds.length; i++) {
      ids.push(Math.floor(folderIds[i]).toString())
    }
    const resultSet = await this.rdb.querySql(
      `SELECT folder_id, COUNT(*) AS item_count FROM bookmarks WHERE folder_id IN (${ids.join(',')}) GROUP BY folder_id`)
    while (resultSet.goToNextRow()) {
      counts.set(resultSet.getDouble(resultSet.getColumnIndex('folder_id')),
        resultSet.getDouble(resultSet.getColumnIndex('item_count')))
    }
    resultSet.close()
    return counts
  }

  // 备份导出用：全量书签
  async listAllBookmarks(): Promise<BookmarkRec[]> {
    const result: BookmarkRec[] = []
    if (this.rdb === null) {
      return result
    }
    const predicates = new relationalStore.RdbPredicates('bookmarks')
    predicates.orderByAsc('folder_id')
    predicates.orderByAsc('ordering')
    const resultSet = await this.rdb.query(predicates)
    while (resultSet.goToNextRow()) {
      result.push(readBookmark(resultSet))
    }
    resultSet.close()
    return result
  }

  // 备份导出用：全量文件夹（查询 bookmark_folders 全表）
  async listAllBookmarkFolders(tx?: relationalStore.Transaction): Promise<BookmarkFolderRec[]> {
    const result: BookmarkFolderRec[] = []
    const source = tx ?? this.rdb
    if (source === null) {
      return result
    }
    const predicates = new relationalStore.RdbPredicates('bookmark_folders')
    predicates.orderByAsc('parent_id')
    predicates.orderByAsc('ordering')
    const resultSet = await source.query(predicates)
    while (resultSet.goToNextRow()) {
      result.push(readBookmarkFolder(resultSet))
    }
    resultSet.close()
    return result
  }

  private async nextBookmarkOrdering(folderId: number): Promise<number> {
    if (this.rdb === null) {
      return 0
    }
    const resultSet = await this.rdb.querySql(
      `SELECT COALESCE(MAX(ordering), -1) + 1 AS next FROM bookmarks WHERE folder_id = ${folderId}`)
    let next = 0
    while (resultSet.goToNextRow()) {
      next = resultSet.getDouble(resultSet.getColumnIndex('next'))
    }
    resultSet.close()
    return next
  }

  async addBookmark(title: string, url: string, folderId: number = 0): Promise<number> {
    if (this.rdb === null) {
      return -1
    }
    const now = Date.now()
    const bucket: relationalStore.ValuesBucket = {
      'id': this.genId(),
      'sync_uuid': genSyncUuid(),
      'title': title,
      'url': url,
      'folder': '',
      'folder_id': folderId,
      'ordering': await this.nextBookmarkOrdering(folderId),
      'created': now,
      'updated_at': now
    }
    return await this.rdb.insert('bookmarks', bucket)
  }

  async getBookmark(id: number): Promise<BookmarkRec | null> {
    return this.findBookmark('id', id)
  }

  // 按 URL 查找书签（添加弹窗先查是否已存在→编辑模式）
  async findBookmarkByUrl(url: string): Promise<BookmarkRec | null> {
    return this.findBookmark('url', url)
  }

  private async findBookmark(column: string, value: string | number): Promise<BookmarkRec | null> {
    if (this.rdb === null) {
      return null
    }
    const predicates = new relationalStore.RdbPredicates('bookmarks')
    predicates.equalTo(column, value)
    const resultSet = await this.rdb.query(predicates)
    let rec: BookmarkRec | null = null
    while (resultSet.goToNextRow()) {
      rec = readBookmark(resultSet)
    }
    resultSet.close()
    return rec
  }

  // 更新书签（含文件夹移动）
  async updateBookmarkWithFolder(id: number, title: string, url: string, folderId: number): Promise<void> {
    if (this.rdb === null) {
      throw new Error('Bookmark store unavailable')
    }
    const bucket: relationalStore.ValuesBucket = {
      'title': title,
      'url': url,
      'folder_id': folderId,
      'updated_at': Date.now()
    }
    const predicates = new relationalStore.RdbPredicates('bookmarks')
    predicates.equalTo('id', id)
    if (await this.rdb.update(bucket, predicates) === 0) {
      throw new Error('Bookmark no longer exists')
    }
  }

  // ===== 书签文件夹 =====

  async listBookmarkFolders(parentId: number): Promise<BookmarkFolderRec[]> {
    const result: BookmarkFolderRec[] = []
    if (this.rdb === null) {
      return result
    }
    const predicates = new relationalStore.RdbPredicates('bookmark_folders')
    predicates.equalTo('parent_id', parentId)
    predicates.orderByAsc('created')
    const resultSet = await this.rdb.query(predicates)
    while (resultSet.goToNextRow()) {
      result.push(readBookmarkFolder(resultSet))
    }
    resultSet.close()
    return result
  }

  async addBookmarkFolder(title: string, parentId: number): Promise<number> {
    if (this.rdb === null) {
      return -1
    }
    const bucket: relationalStore.ValuesBucket = {
      'id': this.genId(),
      'sync_uuid': genSyncUuid(),
      'title': title,
      'parent_id': parentId,
      'ordering': 0,
      'created': Date.now(),
      'updated_at': Date.now()
    }
    return await this.rdb.insert('bookmark_folders', bucket)
  }

  // 单条编辑和批量移动都不能移入自身、子目录或失效的父目录。
  async canMoveBookmarkFolder(id: number, parentId: number): Promise<boolean> {
    const visited = new Set<number>()
    let current = parentId
    while (current !== 0) {
      if (current === id || visited.has(current)) {
        return false
      }
      visited.add(current)
      const parent = await this.getBookmarkFolder(current)
      if (parent === null) {
        return false
      }
      current = parent.parentId
    }
    return true
  }

  async updateBookmarkFolder(id: number, title: string, parentId: number): Promise<void> {
    if (this.rdb === null || !await this.canMoveBookmarkFolder(id, parentId)) {
      throw new Error('Invalid folder destination')
    }
    const bucket: relationalStore.ValuesBucket = {
      'title': title,
      'parent_id': parentId,
      'updated_at': Date.now()
    }
    const predicates = new relationalStore.RdbPredicates('bookmark_folders')
    predicates.equalTo('id', id)
    if (await this.rdb.update(bucket, predicates) === 0) {
      throw new Error('Bookmark folder no longer exists')
    }
  }

  async getBookmarkFolder(id: number): Promise<BookmarkFolderRec | null> {
    if (this.rdb === null) {
      return null
    }
    const predicates = new relationalStore.RdbPredicates('bookmark_folders')
    predicates.equalTo('id', id)
    const resultSet = await this.rdb.query(predicates)
    let rec: BookmarkFolderRec | null = null
    while (resultSet.goToNextRow()) {
      rec = readBookmarkFolder(resultSet)
    }
    resultSet.close()
    return rec
  }

  // 删除文件夹递归删除子文件夹及内含书签（同时删除文件夹内的书签）
  async deleteBookmarkFolder(id: number): Promise<void> {
    if (this.rdb === null) {
      return
    }
    const children = await this.listBookmarkFolders(id)
    for (let i = 0; i < children.length; i++) {
      await this.deleteBookmarkFolder(children[i].id)
    }
    const bookmarkPredicates = new relationalStore.RdbPredicates('bookmarks')
    bookmarkPredicates.equalTo('folder_id', id)
    await this.rdb.delete(bookmarkPredicates)
    const predicates = new relationalStore.RdbPredicates('bookmark_folders')
    predicates.equalTo('id', id)
    await this.rdb.delete(predicates)
  }

  async deleteBookmark(id: number): Promise<void> {
    if (this.rdb === null) {
      return
    }
    const predicates = new relationalStore.RdbPredicates('bookmarks')
    predicates.equalTo('id', id)
    await this.rdb.delete(predicates)
  }

  async reorderBookmarks(ids: number[]): Promise<void> {
    if (this.rdb === null) {
      return
    }
    for (let i = 0; i < ids.length; i++) {
      const bucket: relationalStore.ValuesBucket = {
        'ordering': i
      }
      const predicates = new relationalStore.RdbPredicates('bookmarks')
      predicates.equalTo('id', ids[i])
      await this.rdb.update(bucket, predicates)
    }
  }

  // 已有目录原位更新以保留同步身份，新目录一次写入完整记录并返回主键。
  async replaceBookmarkFolderById(rec: BookmarkFolderRec, tx?: relationalStore.Transaction): Promise<number> {
    const source = tx ?? this.rdb
    if (source === null) {
      throw new Error('Bookmark store unavailable')
    }
    const bucket: relationalStore.ValuesBucket = {
      'title': rec.title,
      'parent_id': rec.parentId,
      'ordering': rec.ordering,
      'created': rec.created,
      'updated_at': rec.updatedAt
    }
    if (rec.id < 0) {
      bucket['id'] = this.genId()
      bucket['sync_uuid'] = genSyncUuid()
      return await source.insert('bookmark_folders', bucket)
    }
    const predicates = new relationalStore.RdbPredicates('bookmark_folders')
    predicates.equalTo('id', rec.id)
    if (await source.update(bucket, predicates) === 0) {
      throw new Error('Bookmark folder no longer exists')
    }
    return rec.id
  }

  // 按网址合并时沿用已有书签的主键、同步标识和点击次数。
  async replaceBookmarkByUrl(rec: BookmarkRec, tx?: relationalStore.Transaction): Promise<void> {
    const source = tx ?? this.rdb
    if (source === null) {
      return
    }
    const predicates = new relationalStore.RdbPredicates('bookmarks')
    predicates.equalTo('url', rec.url)
    const bucket: relationalStore.ValuesBucket = {
      'title': rec.title,
      'url': rec.url,
      'folder': rec.folder,
      'folder_id': rec.folderId,
      'ordering': rec.ordering,
      'created': rec.created,
      'updated_at': rec.updatedAt
    }
    if (await source.update(bucket, predicates) === 0) {
      bucket['id'] = rec.id >= 0 ? rec.id : this.genId()
      bucket['sync_uuid'] = genSyncUuid()
      await source.insert('bookmarks', bucket)
    }
  }

  // ===== 书签同步树（WebDAV 三方合并用；时间毫秒、父以 uuid 表示） =====

  // 读取本地书签树（文件夹 + 书签，uuid 身份）
  async listBookmarkSyncTree(tx?: relationalStore.Transaction): Promise<SyncBookmarkEntry[]> {
    const result: SyncBookmarkEntry[] = []
    if (this.rdb === null) {
      throw new Error('Database unavailable')
    }
    const source = tx ?? this.rdb
    const folderIdToUuid = new Map<number, string>()
    const folders = await source.querySql(
      'SELECT id, sync_uuid, parent_id, title, ordering, created, updated_at FROM bookmark_folders ORDER BY id')
    const folderRows: number[][] = []
    const folderMeta: string[][] = []
    while (folders.goToNextRow()) {
      const id = folders.getDouble(folders.getColumnIndex('id'))
      const uuid = folders.getString(folders.getColumnIndex('sync_uuid'))
      folderIdToUuid.set(id, uuid)
      folderRows.push([id, folders.getDouble(folders.getColumnIndex('parent_id')),
        folders.getDouble(folders.getColumnIndex('ordering')),
        folders.getDouble(folders.getColumnIndex('created')),
        folders.getDouble(folders.getColumnIndex('updated_at'))])
      folderMeta.push([uuid, folders.getString(folders.getColumnIndex('title'))])
    }
    folders.close()
    for (let i = 0; i < folderRows.length; i++) {
      const e = new SyncBookmarkEntry(folderMeta[i][0])
      e.parentUuid = folderIdToUuid.get(folderRows[i][1]) ?? ''
      e.title = folderMeta[i][1]
      e.url = null
      e.order = folderRows[i][2]
      e.created = folderRows[i][3]
      e.updated = folderRows[i][4]
      result.push(e)
    }
    const bookmarks = await source.querySql(
      'SELECT sync_uuid, folder_id, title, url, ordering, created, updated_at FROM bookmarks ORDER BY id')
    while (bookmarks.goToNextRow()) {
      const e = new SyncBookmarkEntry(bookmarks.getString(bookmarks.getColumnIndex('sync_uuid')))
      e.parentUuid = folderIdToUuid.get(bookmarks.getDouble(bookmarks.getColumnIndex('folder_id'))) ?? ''
      e.title = bookmarks.getString(bookmarks.getColumnIndex('title'))
      e.url = bookmarks.getString(bookmarks.getColumnIndex('url'))
      e.order = bookmarks.getDouble(bookmarks.getColumnIndex('ordering'))
      e.created = bookmarks.getDouble(bookmarks.getColumnIndex('created'))
      e.updated = bookmarks.getDouble(bookmarks.getColumnIndex('updated_at'))
      result.push(e)
    }
    bookmarks.close()
    return result
  }

  // 应用合并结果：按 uuid upsert、缺失删除、保留 click_times；父先于子处理
  async applyBookmarkSyncTree(entries: SyncBookmarkEntry[], expected: SyncBookmarkEntry[]): Promise<void> {
    await this.restoreTransaction(async (tx: relationalStore.Transaction): Promise<void> => {
      const current = await this.listBookmarkSyncTree(tx)
      if (JSON.stringify(current) !== JSON.stringify(expected)) {
        throw new Error('Local bookmarks changed during sync')
      }
      await this.writeBookmarkTree(tx, entries)
    })
  }

  private async writeBookmarkTree(tx: relationalStore.Transaction, entries: SyncBookmarkEntry[]): Promise<void> {
    const folderEntries: SyncBookmarkEntry[] = []
    const bookmarkEntries: SyncBookmarkEntry[] = []
    for (let i = 0; i < entries.length; i++) {
      if (entries[i].url === null) {
        folderEntries.push(entries[i])
      } else {
        bookmarkEntries.push(entries[i])
      }
    }
    const keepUuids = new Set<string>()
    for (let i = 0; i < entries.length; i++) {
      keepUuids.add(entries[i].uuid)
    }
    // 现有文件夹 uuid → id；删除不在结果中的文件夹
    const existingFolderIds = new Map<string, number>()
    const folderRs = await tx.querySql('SELECT id, sync_uuid FROM bookmark_folders')
    const staleFolderIds: number[] = []
    while (folderRs.goToNextRow()) {
      const id = folderRs.getDouble(folderRs.getColumnIndex('id'))
      const uuid = folderRs.getString(folderRs.getColumnIndex('sync_uuid'))
      if (keepUuids.has(uuid)) {
        existingFolderIds.set(uuid, id)
      } else {
        staleFolderIds.push(id)
      }
    }
    folderRs.close()
    for (let i = 0; i < staleFolderIds.length; i++) {
      const predicates = new relationalStore.RdbPredicates('bookmark_folders')
      predicates.equalTo('id', staleFolderIds[i])
      await tx.delete(predicates)
    }
    // 文件夹 upsert（循环处理父先于子；无法推进则挂到根，防死循环）
    const folderUuidToId = new Map<string, number>(existingFolderIds)
    const pending = folderEntries.slice()
    let progress = true
    while (pending.length > 0 && progress) {
      progress = false
      let i = 0
      while (i < pending.length) {
        const e = pending[i]
        const parentId = e.parentUuid === '' ? 0 : folderUuidToId.get(e.parentUuid)
        if (e.parentUuid !== '' && parentId === undefined) {
          i++
          continue
        }
        const bucket: relationalStore.ValuesBucket = {
          'title': e.title,
          'parent_id': parentId ?? 0,
          'ordering': e.order,
          'updated_at': e.updated
        }
        const existingId = folderUuidToId.get(e.uuid)
        if (existingId !== undefined) {
          const predicates = new relationalStore.RdbPredicates('bookmark_folders')
          predicates.equalTo('id', existingId)
          await tx.update(bucket, predicates)
        } else {
          const newId = this.genId()
          bucket['id'] = newId
          bucket['sync_uuid'] = e.uuid
          bucket['created'] = e.created
          await tx.insert('bookmark_folders', bucket)
          folderUuidToId.set(e.uuid, newId)
        }
        pending.splice(i, 1)
        progress = true
      }
    }
    for (let i = 0; i < pending.length; i++) {
      const e = pending[i]
      const bucket: relationalStore.ValuesBucket = {
        'id': this.genId(),
        'sync_uuid': e.uuid,
        'title': e.title,
        'parent_id': 0,
        'ordering': e.order,
        'created': e.created,
        'updated_at': e.updated
      }
      await tx.insert('bookmark_folders', bucket)
    }
    // 现有书签 uuid → id；删除不在结果中的书签
    const existingBookmarkIds = new Map<string, number>()
    const bookmarkRs = await tx.querySql('SELECT id, sync_uuid FROM bookmarks')
    const staleBookmarkIds: number[] = []
    while (bookmarkRs.goToNextRow()) {
      const id = bookmarkRs.getDouble(bookmarkRs.getColumnIndex('id'))
      const uuid = bookmarkRs.getString(bookmarkRs.getColumnIndex('sync_uuid'))
      if (keepUuids.has(uuid)) {
        existingBookmarkIds.set(uuid, id)
      } else {
        staleBookmarkIds.push(id)
      }
    }
    bookmarkRs.close()
    for (let i = 0; i < staleBookmarkIds.length; i++) {
      const predicates = new relationalStore.RdbPredicates('bookmarks')
      predicates.equalTo('id', staleBookmarkIds[i])
      await tx.delete(predicates)
    }
    // 书签 upsert（保留 click_times：update 不触碰该列）
    for (let i = 0; i < bookmarkEntries.length; i++) {
      const e = bookmarkEntries[i]
      const parentId = e.parentUuid === '' ? 0 : folderUuidToId.get(e.parentUuid)
      const folderId = e.parentUuid === '' ? 0 : (parentId ?? 0)
      const bucket: relationalStore.ValuesBucket = {
        'title': e.title,
        'url': e.url as string,
        'folder_id': folderId,
        'ordering': e.order,
        'updated_at': e.updated
      }
      const existingId = existingBookmarkIds.get(e.uuid)
      if (existingId !== undefined) {
        const predicates = new relationalStore.RdbPredicates('bookmarks')
        predicates.equalTo('id', existingId)
        await tx.update(bucket, predicates)
      } else {
        bucket['id'] = this.genId()
        bucket['sync_uuid'] = e.uuid
        bucket['folder'] = ''
        bucket['created'] = e.created
        bucket['folder_id'] = folderId
        bucket['ordering'] = e.order
        await tx.insert('bookmarks', bucket)
      }
    }
  }

  private historyWhere(query: string): string {
    const keyword = query.trim()
    if (keyword === '') {
      return ''
    }
    const escaped = keyword.replace(/\\/g, '\\\\').replace(/%/g, '\\%').replace(/_/g, '\\_').replace(/'/g, "''")
    const lower = keyword.toLowerCase()
    if (lower.startsWith('http://') || lower.startsWith('https://')) {
      return ` WHERE url LIKE '${escaped}%' ESCAPE '\\'`
    }
    const contains = `%_${escaped}%`
    return ` WHERE title LIKE '${contains}' ESCAPE '\\' OR url LIKE '${contains}' ESCAPE '\\' OR url LIKE '${escaped}%' ESCAPE '\\'`
  }

  // 每页 120 条，搜索结果最多 1024 条。
  async listHistory(offset: number = 0, limit: number = 120, query: string = ''): Promise<HistoryRec[]> {
    const result: HistoryRec[] = []
    if (this.rdb === null) {
      return result
    }
    const safeOffset = Math.max(0, Math.floor(offset))
    const safeLimit = Math.min(1024, Math.max(1, Math.floor(limit)))
    let sql = `SELECT id, title, url, visited FROM history${this.historyWhere(query)}`
    sql += ` ORDER BY visited DESC LIMIT ${safeLimit} OFFSET ${safeOffset}`
    const resultSet = await this.rdb.querySql(sql)
    while (resultSet.goToNextRow()) {
      const rec = new HistoryRec()
      rec.id = resultSet.getDouble(resultSet.getColumnIndex('id'))
      rec.title = resultSet.getString(resultSet.getColumnIndex('title'))
      rec.url = resultSet.getString(resultSet.getColumnIndex('url'))
      rec.visited = resultSet.getDouble(resultSet.getColumnIndex('visited'))
      result.push(rec)
    }
    resultSet.close()
    return result
  }

  // 历史时间戳为秒级
  async addHistory(title: string, url: string): Promise<void> {
    await this.addHistoryWithTime(title, url, Math.floor(Date.now() / 1000))
  }

  // 同一网址再次访问时保留记录主键，访问时间以秒为单位。
  async addHistoryWithTime(title: string, url: string, visited: number, tx?: relationalStore.Transaction): Promise<void> {
    const source = tx ?? this.rdb
    if (source === null) {
      return
    }
    const predicates = new relationalStore.RdbPredicates('history')
    predicates.equalTo('url', url)
    const bucket: relationalStore.ValuesBucket = {
      'title': title,
      'url': url,
      'visited': visited
    }
    if (await source.update(bucket, predicates) === 0) {
      bucket['id'] = this.genId()
      await source.insert('history', bucket)
    }
  }

  async deleteHistory(id: number): Promise<void> {
    if (this.rdb === null) {
      return
    }
    const predicates = new relationalStore.RdbPredicates('history')
    predicates.equalTo('id', id)
    await this.rdb.delete(predicates)
  }

  async deleteHistoryByQuery(query: string): Promise<void> {
    if (this.rdb === null) {
      return
    }
    const keyword = query.trim()
    if (keyword === '') {
      return
    }
    await this.rdb.executeSql(`DELETE FROM history${this.historyWhere(keyword)}`)
  }

  async deleteHistoryByBoundary(boundary: number): Promise<void> {
    if (this.rdb === null) {
      return
    }
    await this.rdb.executeSql(`DELETE FROM history WHERE visited * 1000 >= ${Math.floor(boundary)}`)
  }

  async countHistory(query: string = ''): Promise<number> {
    if (this.rdb === null) {
      return 0
    }
    const sql = `SELECT COUNT(*) AS item_count FROM history${this.historyWhere(query)}`
    const resultSet = await this.rdb.querySql(sql)
    let count = 0
    if (resultSet.goToNextRow()) {
      count = resultSet.getDouble(resultSet.getColumnIndex('item_count'))
    }
    resultSet.close()
    return count
  }

  async countHistoryGroups(boundaries: number[]): Promise<number[]> {
    const counts: number[] = []
    if (this.rdb === null || boundaries.length === 0) {
      return counts
    }
    const expressions: string[] = []
    for (let i = 0; i < boundaries.length; i++) {
      expressions.push(`SUM(CASE WHEN visited * 1000 >= ${Math.floor(boundaries[i])} THEN 1 ELSE 0 END) AS c${i}`)
    }
    const resultSet = await this.rdb.querySql(`SELECT ${expressions.join(', ')} FROM history`)
    if (resultSet.goToNextRow()) {
      for (let i = 0; i < boundaries.length; i++) {
        counts.push(resultSet.getDouble(resultSet.getColumnIndex(`c${i}`)))
      }
    }
    resultSet.close()
    return counts
  }

  async clearHistory(): Promise<void> {
    if (this.rdb === null) {
      return
    }
    await this.rdb.delete(new relationalStore.RdbPredicates('history'))
  }

  async insertDownload(rec: DownloadRec): Promise<number> {
    if (this.rdb === null) {
      return -1
    }
    const bucket: relationalStore.ValuesBucket = {
      'url': rec.url,
      'path': rec.path,
      'mime': rec.mime,
      'size': rec.size,
      'received': rec.received,
      'status': rec.status,
      'created': rec.created,
      'error_message': rec.errorMessage,
      'state': rec.state,
      'speed': rec.speed,
      'chunks': rec.chunks,
      'flags': rec.flags,
      'priority': rec.priority,
      'header': rec.header,
      'updated_at': rec.updatedAt
    }
    return await this.rdb.insert('downloads', bucket)
  }

  async getDownloadById(id: number): Promise<DownloadRec | null> {
    if (this.rdb === null) {
      return null
    }
    const predicates = new relationalStore.RdbPredicates('downloads')
    predicates.equalTo('id', id)
    const resultSet = await this.rdb.query(predicates)
    let rec: DownloadRec | null = null
    if (resultSet.goToNextRow()) {
      rec = readDownload(resultSet)
    }
    resultSet.close()
    return rec
  }

  async listDownloads(): Promise<DownloadRec[]> {
    const result: DownloadRec[] = []
    if (this.rdb === null) {
      return result
    }
    const predicates = new relationalStore.RdbPredicates('downloads')
    predicates.orderByDesc('created')
    const resultSet = await this.rdb.query(predicates)
    while (resultSet.goToNextRow()) {
      result.push(readDownload(resultSet))
    }
    resultSet.close()
    return result
  }

  // ===== 下载引擎持久化（tasks/chunks CRUD） =====

  // 任务字段全量更新
  async updateEngineTask(rec: DownloadRec): Promise<void> {
    if (this.rdb === null) {
      return
    }
    const bucket: relationalStore.ValuesBucket = {
      'path': rec.path,
      'mime': rec.mime,
      'size': rec.size,
      'received': rec.received,
      'status': rec.status,
      'error_message': rec.errorMessage,
      'state': rec.state,
      'speed': rec.speed,
      'chunks': rec.chunks,
      'flags': rec.flags,
      'priority': rec.priority,
      'header': rec.header,
      'updated_at': rec.updatedAt
    }
    const predicates = new relationalStore.RdbPredicates('downloads')
    predicates.equalTo('id', rec.id)
    await this.rdb.update(bucket, predicates)
  }

  // 按状态查任务（state IN (...)，created ASC）
  async listDownloadsByState(states: number[]): Promise<DownloadRec[]> {
    const result: DownloadRec[] = []
    if (this.rdb === null || states.length === 0) {
      return result
    }
    const inList = states.join(',')
    const resultSet = await this.rdb.querySql(
      `SELECT * FROM downloads WHERE state IN (${inList}) ORDER BY created ASC`)
    while (resultSet.goToNextRow()) {
      result.push(readDownload(resultSet))
    }
    resultSet.close()
    return result
  }

  // 批量插入分块
  async insertChunks(taskId: number, chunks: number[][]): Promise<void> {
    if (this.rdb === null) {
      return
    }
    for (let i = 0; i < chunks.length; i++) {
      const bucket: relationalStore.ValuesBucket = {
        'task_id': taskId,
        'start': chunks[i][0],
        'length': chunks[i][1],
        'downloaded': 0,
        'flags': 0
      }
      await this.rdb.insert('download_chunks', bucket)
    }
  }

  // 读取任务分块
  async listChunks(taskId: number): Promise<number[][]> {
    const result: number[][] = []
    if (this.rdb === null) {
      return result
    }
    const resultSet = await this.rdb.querySql(
      `SELECT id, start, length, downloaded FROM download_chunks WHERE task_id = ${taskId}`)
    while (resultSet.goToNextRow()) {
      result.push([resultSet.getDouble(resultSet.getColumnIndex('id')),
        resultSet.getDouble(resultSet.getColumnIndex('start')),
        resultSet.getDouble(resultSet.getColumnIndex('length')),
        resultSet.getDouble(resultSet.getColumnIndex('downloaded'))])
    }
    resultSet.close()
    return result
  }

  // 引擎运行期高频分块进度更新（内存+周期落盘优化空间，此处直写）
  async updateChunkDownloaded(chunkId: number, downloaded: number): Promise<void> {
    if (this.rdb === null) {
      return
    }
    const predicates = new relationalStore.RdbPredicates('download_chunks')
    predicates.equalTo('id', chunkId)
    const bucket: relationalStore.ValuesBucket = {
      'downloaded': downloaded
    }
    await this.rdb.update(bucket, predicates)
  }

  // 清零任务全部分块进度
  async resetChunks(taskId: number): Promise<void> {
    if (this.rdb === null) {
      return
    }
    const predicates = new relationalStore.RdbPredicates('download_chunks')
    predicates.equalTo('task_id', taskId)
    const bucket: relationalStore.ValuesBucket = {
      'downloaded': 0
    }
    await this.rdb.update(bucket, predicates)
  }

  // 删除任务分块
  async deleteChunks(taskId: number): Promise<void> {
    if (this.rdb === null) {
      return
    }
    const predicates = new relationalStore.RdbPredicates('download_chunks')
    predicates.equalTo('task_id', taskId)
    await this.rdb.delete(predicates)
  }

  async deleteDownload(id: number): Promise<void> {
    if (this.rdb === null) {
      return
    }
    const predicates = new relationalStore.RdbPredicates('downloads')
    predicates.equalTo('id', id)
    await this.rdb.delete(predicates)
    await this.deleteChunks(id)
  }

  // ===== 主页收藏（独立于书签的主页宫格数据） =====
  async listHomeFavs(requireReady: boolean = false): Promise<HomeFavRec[]> {
    if (this.baseTables !== null) {
      await this.baseTables
    }
    const result: HomeFavRec[] = []
    if (this.rdb === null) {
      if (requireReady) {
        throw new Error('database unavailable')
      }
      return result
    }
    const predicates = new relationalStore.RdbPredicates('home_favs')
    predicates.orderByAsc('position')
    const resultSet = await this.rdb.query(predicates)
    while (resultSet.goToNextRow()) {
      const rec = new HomeFavRec()
      rec.id = resultSet.getDouble(resultSet.getColumnIndex('id'))
      rec.title = resultSet.getString(resultSet.getColumnIndex('title'))
      rec.url = resultSet.getString(resultSet.getColumnIndex('url'))
      rec.icon = resultSet.getString(resultSet.getColumnIndex('icon'))
      rec.position = resultSet.getDouble(resultSet.getColumnIndex('position'))
      result.push(rec)
    }
    resultSet.close()
    return result
  }

  async addHomeFav(title: string, url: string, icon: string, position: number): Promise<number> {
    if (this.rdb === null) {
      return -1
    }
    const bucket: relationalStore.ValuesBucket = {
      'id': this.genId(),
      'title': title,
      'url': url,
      'icon': icon,

      'position': position
    }
    return await this.rdb.insert('home_favs', bucket)
  }

  hasFavoriteSyncReceipt(stateKey: string, operationId: string): boolean {
    if (this.rdb === null) {
      throw new Error('database unavailable')
    }
    const predicates = new relationalStore.RdbPredicates('favorite_sync_receipts')
    predicates.equalTo('state_key', stateKey).equalTo('operation_id', operationId)
    const rows = this.rdb.querySync(predicates)
    try {
      return rows.goToFirstRow()
    } finally {
      rows.close()
    }
  }

  // 比较快照、替换收藏和记录恢复凭据在同一事务内完成，保留现有图标及条目 ID。
  applySyncedHomeFavs(expected: HomeFavRec[], target: SyncFavorite[], stateKey: string, operationId: string): boolean {
    if (this.rdb === null) {
      throw new Error('database unavailable')
    }
    this.rdb.beginTransaction()
    try {
      if (this.hasFavoriteSyncReceipt(stateKey, operationId)) {
        this.rdb.commit()
        return true
      }
      const current: HomeFavRec[] = []
      const rows = this.rdb.querySync(new relationalStore.RdbPredicates('home_favs'))
      try {
        while (rows.goToNextRow()) {
          const item = new HomeFavRec()
          item.id = rows.getDouble(rows.getColumnIndex('id'))
          item.title = rows.getString(rows.getColumnIndex('title'))
          item.url = rows.getString(rows.getColumnIndex('url'))
          item.icon = rows.getString(rows.getColumnIndex('icon'))
          item.position = rows.getDouble(rows.getColumnIndex('position'))
          current.push(item)
        }
      } finally {
        rows.close()
      }
      const byId = (left: HomeFavRec, right: HomeFavRec): number => left.id - right.id
      if (syncValue(current.slice().sort(byId)) !== syncValue(expected.slice().sort(byId))) {
        this.rdb.rollBack()
        return false
      }
      this.rdb.deleteSync(new relationalStore.RdbPredicates('home_favs'))
      for (const item of target) {
        const previous = current.find((entry: HomeFavRec): boolean => entry.url === item.url)
        const values: relationalStore.ValuesBucket = {
          id: previous?.id ?? this.genId(), title: item.title, url: item.url,
          icon: previous?.icon ?? '', position: item.order
        }
        this.rdb.insertSync('home_favs', values)
      }
      const receipt: relationalStore.ValuesBucket = { state_key: stateKey, operation_id: operationId }
      this.rdb.insertSync('favorite_sync_receipts', receipt, relationalStore.ConflictResolution.ON_CONFLICT_REPLACE)
      this.rdb.commit()
      return true
    } catch (error) {
      this.rdb.rollBack()
      throw error as Error
    }
  }

  async updateHomeFav(id: number, title: string, url: string, icon: string): Promise<void> {
    if (this.rdb === null) {
      return
    }
    const bucket: relationalStore.ValuesBucket = {
      'title': title,
      'url': url,
      'icon': icon,

    }
    const predicates = new relationalStore.RdbPredicates('home_favs')
    predicates.equalTo('id', id)
    await this.rdb.update(bucket, predicates)
  }

  async deleteHomeFav(id: number): Promise<void> {
    if (this.rdb === null) {
      return
    }
    const predicates = new relationalStore.RdbPredicates('home_favs')
    predicates.equalTo('id', id)
    await this.rdb.delete(predicates)
  }

  async reorderHomeFavs(ids: number[]): Promise<void> {
    if (this.rdb === null) {
      return
    }
    for (let i = 0; i < ids.length; i++) {
      const bucket: relationalStore.ValuesBucket = {
        'position': i
      }
      const predicates = new relationalStore.RdbPredicates('home_favs')
      predicates.equalTo('id', ids[i])
      await this.rdb.update(bucket, predicates)
    }
  }

  async clearHomeFavIcons(): Promise<void> {
    if (this.rdb === null) {
      return
    }
    const bucket: relationalStore.ValuesBucket = {
      'icon': ''
    }
    await this.rdb.update(bucket, new relationalStore.RdbPredicates('home_favs'))
  }

  // icons.zip 导入后：仅当派生路径图标文件存在时回写 icon 列
  // （对齐渲染期按文件存在性探测图标的语义）
  async setHomeFavIconByUrl(url: string, icon: string, tx?: relationalStore.Transaction): Promise<void> {
    const source = tx ?? this.rdb
    if (source === null) {
      return
    }
    const bucket: relationalStore.ValuesBucket = {
      'icon': icon,

    }
    const predicates = new relationalStore.RdbPredicates('home_favs')
    predicates.equalTo('url', url)
    await source.update(bucket, predicates)
  }

  // 导入时只更新名称和位置，保留收藏主键与图标。
  async replaceHomeFavByUrl(title: string, url: string, position: number, tx?: relationalStore.Transaction): Promise<void> {
    const source = tx ?? this.rdb
    if (source === null) {
      return
    }
    const where = new relationalStore.RdbPredicates('home_favs').equalTo('url', url)
    if (await source.update({ title: title, position: position }, where) === 0) {
      await source.insert('home_favs', { id: this.genId(), title: title, url: url, position: position })
    }
  }
}
