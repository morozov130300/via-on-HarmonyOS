import { relationalStore } from '@kit.ArkData'
import { BookmarkRec, BookmarkFolderRec, HistoryRec, DownloadRec, DownloadStatus, HomeFavRec } from './Types'
import { SyncFavorite, syncValue } from './WebDavRecords'

const SQL_CREATE_BOOKMARKS: string = 'CREATE TABLE IF NOT EXISTS bookmarks ' +
  '(id INTEGER PRIMARY KEY, title TEXT, url TEXT, folder TEXT, created INTEGER)'
// 书签文件夹表
const SQL_CREATE_BOOKMARK_FOLDERS: string = 'CREATE TABLE IF NOT EXISTS bookmark_folders ' +
  '(id INTEGER PRIMARY KEY, title TEXT, parent_id INTEGER DEFAULT 0, ordering INTEGER DEFAULT 0, created INTEGER, updated_at INTEGER DEFAULT 0)'
const SQL_CREATE_HISTORY: string = 'CREATE TABLE IF NOT EXISTS history ' +
  '(id INTEGER PRIMARY KEY, title TEXT, url TEXT, visited INTEGER)'
const SQL_CREATE_DOWNLOADS: string = 'CREATE TABLE IF NOT EXISTS downloads ' +
  '(id INTEGER PRIMARY KEY AUTOINCREMENT, url TEXT NOT NULL, path TEXT NOT NULL, ' +
  'mime TEXT DEFAULT \'\', size INTEGER DEFAULT 0, received INTEGER DEFAULT 0, ' +
  'status INTEGER DEFAULT 0, created INTEGER)'
const SQL_CREATE_SETTINGS: string = 'CREATE TABLE IF NOT EXISTS settings ' +
  '(id INTEGER PRIMARY KEY, data TEXT)'
// 下载器分块表
const SQL_CREATE_DOWNLOAD_CHUNKS: string = 'CREATE TABLE IF NOT EXISTS download_chunks ' +
  '(id INTEGER PRIMARY KEY AUTOINCREMENT, task_id INTEGER, start INTEGER, ' +
  'length INTEGER, downloaded INTEGER, flags INTEGER)'
// 主页收藏为独立存储（与书签分开），icon 存本地图标文件路径
const SQL_CREATE_HOME_FAVS: string = 'CREATE TABLE IF NOT EXISTS home_favs ' +
  '(id INTEGER PRIMARY KEY, title TEXT, url TEXT, icon TEXT DEFAULT \'\', position INTEGER)'

const SYNC_TABLES: string[] = ['bookmarks', 'bookmark_folders', 'history', 'settings']
const SETTINGS_SNAPSHOT_ID: number = 1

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

export class BrowserDb {
  private static instance: BrowserDb | null = null
  private rdb: relationalStore.RdbStore | null = null
  private initPromise: Promise<void> | null = null
  private baseTables: Promise<void> | null = null
  private idSeq: number = 0
  private dataChangeListeners: (() => void)[] = []

  static getInstance(): BrowserDb {
    if (BrowserDb.instance === null) {
      BrowserDb.instance = new BrowserDb()
    }
    return BrowserDb.instance
  }

  async init(context: Context): Promise<void> {
    if (this.rdb !== null) {
      return
    }
    if (this.initPromise !== null) {
      await this.initPromise
      return
    }
    this.initPromise = this.openStore(context)
    try {
      await this.initPromise
    } finally {
      this.initPromise = null
    }
  }

  private async createBaseTables(context: Context): Promise<void> {
    const config: relationalStore.StoreConfig = {
      name: 'uia.db',
      securityLevel: relationalStore.SecurityLevel.S1
    }
    this.rdb = await relationalStore.getRdbStore(context, config)
    // 新安装必须先建基础表，再检查旧结构与补列；否则空库 ALTER TABLE 会中断启动。
    await this.rdb.executeSql(SQL_CREATE_BOOKMARKS)
    await this.rdb.executeSql(SQL_CREATE_BOOKMARK_FOLDERS)
    await this.rdb.executeSql(SQL_CREATE_HISTORY)
    await this.rdb.executeSql(SQL_CREATE_DOWNLOADS)
    await this.rdb.executeSql(SQL_CREATE_SETTINGS)
    await this.rdb.executeSql(SQL_CREATE_HOME_FAVS)
    await this.rdb.executeSql('CREATE TABLE IF NOT EXISTS favorite_sync_receipts (state_key TEXT PRIMARY KEY, operation_id TEXT NOT NULL)')
  }

  private async openStore(context: Context): Promise<void> {
    // 启动读取设置和主页收藏只依赖基础表，不必等待书签迁移和云同步注册。
    this.baseTables = this.createBaseTables(context)
    try {
      await this.baseTables
    } finally {
      this.baseTables = null
    }
    if (this.rdb === null) {
      return
    }
    await this.migrateLegacyTables()
    try {
      const distributedConfig: relationalStore.DistributedConfig = {
        autoSync: true
      }
      await this.rdb.setDistributedTables(SYNC_TABLES,
        relationalStore.DistributedType.DISTRIBUTED_CLOUD, distributedConfig)
      this.rdb.on('dataChange', relationalStore.SubscribeType.SUBSCRIBE_TYPE_REMOTE,
        (devices: Array<string>) => {
          this.notifyDataChange()
        })
    } catch (error) {
      console.error(`register cloud sync failed: ${JSON.stringify(error)}`)
    }
  }

  private genId(): number {
    this.idSeq = (this.idSeq + 1) % 1000
    return Date.now() * 1000 + this.idSeq
  }

  private async migrateLegacyTables(): Promise<void> {
    if (this.rdb === null) {
      return
    }
    await this.migrateLegacyTable('bookmarks', 'title, url, folder, created')
    await this.migrateLegacyTable('history', 'title, url, visited')
    // bookmarks 含 click_times（点击热度）
    await this.addColumnIfMissing('bookmarks', 'click_times', 'INTEGER DEFAULT 0')
    // bookmark_items.folder_id：0=根目录
    await this.addColumnIfMissing('bookmarks', 'folder_id', 'INTEGER DEFAULT 0')
    // bookmark_items.last_updated_at
    await this.addColumnIfMissing('bookmarks', 'updated_at', 'INTEGER DEFAULT 0')
await this.addColumnIfMissing('bookmark_folders', 'updated_at', 'INTEGER DEFAULT 0')
    // bookmark_items.ordering：文件夹内排序；老数据按 created 排名回填
    const addedOrdering = await this.addColumnIfMissing('bookmarks', 'ordering', 'INTEGER DEFAULT 0')
    if (addedOrdering) {
      await this.rdb.executeSql('UPDATE bookmarks SET ordering = (SELECT COUNT(*) FROM bookmarks b2 ' +
        'WHERE b2.folder_id = bookmarks.folder_id AND (b2.created < bookmarks.created ' +
        'OR (b2.created = bookmarks.created AND b2.id < bookmarks.id)))')
    }
    // downloads 错误信息（「下载失败：%1$s」）
    await this.addColumnIfMissing('downloads', 'error_message', "TEXT DEFAULT ''")
    // 同步身份列：书签/文件夹稳定 uuid（同步合并按 uuid upsert）
    await this.addColumnIfMissing('bookmarks', 'uuid', "TEXT DEFAULT ''")
    await this.addColumnIfMissing('bookmark_folders', 'uuid', "TEXT DEFAULT ''")
    await this.backfillSyncUuids()
    // downloader tasks 表引擎列
    await this.addColumnIfMissing('downloads', 'state', 'INTEGER DEFAULT 0')
    await this.addColumnIfMissing('downloads', 'speed', 'REAL DEFAULT 0')
    await this.addColumnIfMissing('downloads', 'chunks', 'INTEGER DEFAULT 1')
    await this.addColumnIfMissing('downloads', 'flags', 'INTEGER DEFAULT 0')
    await this.addColumnIfMissing('downloads', 'priority', 'INTEGER DEFAULT 0')
    await this.addColumnIfMissing('downloads', 'header', "TEXT DEFAULT ''")
    await this.addColumnIfMissing('downloads', 'updated_at', 'INTEGER DEFAULT 0')
    await this.rdb.executeSql(SQL_CREATE_DOWNLOAD_CHUNKS)
  }

  private async addColumnIfMissing(table: string, column: string, ddl: string): Promise<boolean> {
    if (this.rdb === null) {
      return false
    }
    const resultSet = await this.rdb.querySql(`PRAGMA table_info(${table})`)
    let exists = false
    while (resultSet.goToNextRow()) {
      if (resultSet.getString(resultSet.getColumnIndex('name')) === column) {
        exists = true
      }
    }
    resultSet.close()
    if (!exists) {
      await this.rdb.executeSql(`ALTER TABLE ${table} ADD COLUMN ${column} ${ddl}`)
      return true
    }
    return false
  }

  // 旧数据/新增缺 uuid 行回填（每次启动兜底一次，仅补空值）
  private async backfillSyncUuids(): Promise<void> {
    if (this.rdb === null) {
      return
    }
    const tables: string[] = ['bookmarks', 'bookmark_folders']
    for (let t = 0; t < tables.length; t++) {
      const table = tables[t]
      const resultSet = await this.rdb.querySql(
        `SELECT id FROM ${table} WHERE uuid IS NULL OR uuid = ''`)
      const ids: number[] = []
      while (resultSet.goToNextRow()) {
        ids.push(resultSet.getDouble(resultSet.getColumnIndex('id')))
      }
      resultSet.close()
      for (let i = 0; i < ids.length; i++) {
        const bucket: relationalStore.ValuesBucket = {
          'uuid': genSyncUuid()
        }
        const predicates = new relationalStore.RdbPredicates(table)
        predicates.equalTo('id', ids[i])
        await this.rdb.update(bucket, predicates)
      }
    }
  }

  async clickBookmark(id: number): Promise<void> {
    if (this.rdb === null) {
      return
    }
    await this.rdb.executeSql(`UPDATE bookmarks SET click_times = click_times + 1 WHERE id = ${id}`)
  }

  private async migrateLegacyTable(table: string, columns: string): Promise<void> {
    if (this.rdb === null) {
      return
    }
    const resultSet = await this.rdb.querySql(
      `SELECT sql FROM sqlite_master WHERE type='table' AND name='${table}'`)
    let ddl = ''
    while (resultSet.goToNextRow()) {
      ddl = resultSet.getString(resultSet.getColumnIndex('sql'))
    }
    resultSet.close()
    if (ddl === '' || ddl.indexOf('AUTOINCREMENT') < 0) {
      return
    }
    console.info(`migrating legacy table ${table}`)
    await this.rdb.executeSql(`ALTER TABLE ${table} RENAME TO ${table}_legacy`)
    if (table === 'bookmarks') {
      await this.rdb.executeSql(SQL_CREATE_BOOKMARKS)
    } else {
      await this.rdb.executeSql(SQL_CREATE_HISTORY)
    }
    const rows = await this.rdb.querySql(`SELECT ${columns} FROM ${table}_legacy`)
    const values: string[][] = []
    while (rows.goToNextRow()) {
      const row: string[] = []
      for (let i = 0; i < rows.columnCount; i++) {
        row.push(`${rows.getValue(i)}`)
      }
      values.push(row)
    }
    rows.close()
    for (let i = 0; i < values.length; i++) {
      const bucket: relationalStore.ValuesBucket = {}
      bucket['id'] = this.genId()
      const cols = columns.split(', ')
      for (let c = 0; c < cols.length; c++) {
        bucket[cols[c]] = values[i][c]
      }
      await this.rdb.insert(table, bucket)
    }
    await this.rdb.executeSql(`DROP TABLE ${table}_legacy`)
  }

  addDataChangeListener(listener: () => void): void {
    this.dataChangeListeners.push(listener)
  }

  private notifyDataChange(): void {
    for (let i = 0; i < this.dataChangeListeners.length; i++) {
      this.dataChangeListeners[i]()
    }
  }

  cloudSyncNow(): Promise<void> {
    return new Promise<void>((resolve, reject) => {
      if (this.rdb === null) {
        reject(new Error('db not ready'))
        return
      }
      try {
        this.rdb.cloudSync(relationalStore.SyncMode.SYNC_MODE_TIME_FIRST, SYNC_TABLES,
          (progress: relationalStore.ProgressDetails) => {
            console.info(`cloud sync progress: ${JSON.stringify(progress)}`)
          }, (error: BusinessError, result: void) => {
            if (error) {
              console.error(`cloud sync failed: ${error.code} ${error.message}`)
              reject(error)
              return
            }
            resolve()
          })
      } catch (error) {
        reject(error as BusinessError)
      }
    })
  }

  async saveSettingsSnapshot(json: string): Promise<void> {
    if (this.rdb === null) {
      return
    }
    const predicates = new relationalStore.RdbPredicates('settings')
    predicates.equalTo('id', SETTINGS_SNAPSHOT_ID)
    const bucket: relationalStore.ValuesBucket = {
      'id': SETTINGS_SNAPSHOT_ID,
      'data': json
    }
    const updated = await this.rdb.update(bucket, predicates)
    if (updated <= 0) {
      await this.rdb.insert('settings', bucket)
    }
  }

  async loadSettingsSnapshot(): Promise<string> {
    if (this.baseTables !== null) {
      try {
        await this.baseTables
      } catch (error) {
        return ''
      }
    }
    if (this.rdb === null) {
      return ''
    }
    const predicates = new relationalStore.RdbPredicates('settings')
    predicates.equalTo('id', SETTINGS_SNAPSHOT_ID)
    const resultSet = await this.rdb.query(predicates)
    let data = ''
    while (resultSet.goToNextRow()) {
      data = resultSet.getString(resultSet.getColumnIndex('data'))
    }
    resultSet.close()
    return data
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
      const rec = new BookmarkRec()
      rec.id = resultSet.getDouble(resultSet.getColumnIndex('id'))
      rec.title = resultSet.getString(resultSet.getColumnIndex('title'))
      rec.url = resultSet.getString(resultSet.getColumnIndex('url'))
      rec.folder = resultSet.getString(resultSet.getColumnIndex('folder'))
      rec.folderId = resultSet.getDouble(resultSet.getColumnIndex('folder_id'))
      rec.ordering = resultSet.getDouble(resultSet.getColumnIndex('ordering'))
      rec.created = resultSet.getDouble(resultSet.getColumnIndex('created'))
      rec.updatedAt = resultSet.getDouble(resultSet.getColumnIndex('updated_at'))
      result.push(rec)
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
      const rec = new BookmarkRec()
      rec.id = resultSet.getDouble(resultSet.getColumnIndex('id'))
      rec.title = resultSet.getString(resultSet.getColumnIndex('title'))
      rec.url = resultSet.getString(resultSet.getColumnIndex('url'))
      rec.folder = resultSet.getString(resultSet.getColumnIndex('folder'))
      rec.folderId = resultSet.getDouble(resultSet.getColumnIndex('folder_id'))
      rec.ordering = resultSet.getDouble(resultSet.getColumnIndex('ordering'))
      rec.created = resultSet.getDouble(resultSet.getColumnIndex('created'))
      rec.updatedAt = resultSet.getDouble(resultSet.getColumnIndex('updated_at'))
      result.push(rec)
    }
    resultSet.close()
    return result
  }

  // 备份导出用：全量文件夹（查询 bookmark_folders 全表）
  async listAllBookmarkFolders(): Promise<BookmarkFolderRec[]> {
    const result: BookmarkFolderRec[] = []
    if (this.rdb === null) {
      return result
    }
    const predicates = new relationalStore.RdbPredicates('bookmark_folders')
    predicates.orderByAsc('parent_id')
    predicates.orderByAsc('ordering')
    const resultSet = await this.rdb.query(predicates)
    while (resultSet.goToNextRow()) {
      const rec = new BookmarkFolderRec()
      rec.id = resultSet.getDouble(resultSet.getColumnIndex('id'))
      rec.title = resultSet.getString(resultSet.getColumnIndex('title'))
      rec.parentId = resultSet.getDouble(resultSet.getColumnIndex('parent_id'))
      rec.ordering = resultSet.getDouble(resultSet.getColumnIndex('ordering'))
      rec.created = resultSet.getDouble(resultSet.getColumnIndex('created'))
      result.push(rec)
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
      'uuid': genSyncUuid(),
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

  async updateBookmark(id: number, title: string, url: string): Promise<void> {
    if (this.rdb === null) {
      return
    }
    const bucket: relationalStore.ValuesBucket = {
      'title': title,
      'url': url,
      'updated_at': Date.now()
    }
    const predicates = new relationalStore.RdbPredicates('bookmarks')
    predicates.equalTo('id', id)
    await this.rdb.update(bucket, predicates)
  }

  // 按 URL 查找书签（添加弹窗先查是否已存在→编辑模式）
  async findBookmarkByUrl(url: string): Promise<BookmarkRec | null> {
    if (this.rdb === null) {
      return null
    }
    const predicates = new relationalStore.RdbPredicates('bookmarks')
    predicates.equalTo('url', url)
    const resultSet = await this.rdb.query(predicates)
    let rec: BookmarkRec | null = null
    while (resultSet.goToNextRow()) {
      rec = new BookmarkRec()
      rec.id = resultSet.getDouble(resultSet.getColumnIndex('id'))
      rec.title = resultSet.getString(resultSet.getColumnIndex('title'))
      rec.url = resultSet.getString(resultSet.getColumnIndex('url'))
      rec.folder = resultSet.getString(resultSet.getColumnIndex('folder'))
      rec.folderId = resultSet.getDouble(resultSet.getColumnIndex('folder_id'))
      rec.ordering = resultSet.getDouble(resultSet.getColumnIndex('ordering'))
      rec.created = resultSet.getDouble(resultSet.getColumnIndex('created'))
      rec.updatedAt = resultSet.getDouble(resultSet.getColumnIndex('updated_at'))
    }
    resultSet.close()
    return rec
  }

  // 更新书签（含文件夹移动）
  async updateBookmarkWithFolder(id: number, title: string, url: string, folderId: number): Promise<void> {
    if (this.rdb === null) {
      return
    }
    const bucket: relationalStore.ValuesBucket = {
      'title': title,
      'url': url,
      'folder_id': folderId,
      'updated_at': Date.now()
    }
    const predicates = new relationalStore.RdbPredicates('bookmarks')
    predicates.equalTo('id', id)
    await this.rdb.update(bucket, predicates)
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
      const rec = new BookmarkFolderRec()
      rec.id = resultSet.getDouble(resultSet.getColumnIndex('id'))
      rec.title = resultSet.getString(resultSet.getColumnIndex('title'))
      rec.parentId = resultSet.getDouble(resultSet.getColumnIndex('parent_id'))
      rec.ordering = resultSet.getDouble(resultSet.getColumnIndex('ordering'))
      rec.created = resultSet.getDouble(resultSet.getColumnIndex('created'))
      rec.updatedAt = resultSet.getDouble(resultSet.getColumnIndex('updated_at'))
      result.push(rec)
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
      'uuid': genSyncUuid(),
      'title': title,
      'parent_id': parentId,
      'ordering': 0,
      'created': Date.now(),
      'updated_at': Date.now()
    }
    return await this.rdb.insert('bookmark_folders', bucket)
  }

  async renameBookmarkFolder(id: number, title: string): Promise<void> {
    if (this.rdb === null) {
      return
    }
    const bucket: relationalStore.ValuesBucket = {
      'title': title,
      'updated_at': Date.now()
    }
    const predicates = new relationalStore.RdbPredicates('bookmark_folders')
    predicates.equalTo('id', id)
    await this.rdb.update(bucket, predicates)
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
      rec = new BookmarkFolderRec()
      rec.id = resultSet.getDouble(resultSet.getColumnIndex('id'))
      rec.title = resultSet.getString(resultSet.getColumnIndex('title'))
      rec.parentId = resultSet.getDouble(resultSet.getColumnIndex('parent_id'))
      rec.ordering = resultSet.getDouble(resultSet.getColumnIndex('ordering'))
      rec.created = resultSet.getDouble(resultSet.getColumnIndex('created'))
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

  // 文件夹替换：按 _id delete + insert（保留原 id/ordering/created/uuid）
  async replaceBookmarkFolderById(rec: BookmarkFolderRec): Promise<void> {
    if (this.rdb === null) {
      return
    }
    let keepUuid = ''
    const queryPredicates = new relationalStore.RdbPredicates('bookmark_folders')
    queryPredicates.equalTo('id', rec.id)
    const querySet = await this.rdb.query(queryPredicates)
    while (querySet.goToNextRow()) {
      keepUuid = querySet.getString(querySet.getColumnIndex('uuid'))
    }
    querySet.close()
    const predicates = new relationalStore.RdbPredicates('bookmark_folders')
    predicates.equalTo('id', rec.id)
    await this.rdb.delete(predicates)
    const bucket: relationalStore.ValuesBucket = {
      'id': rec.id,
      'uuid': keepUuid !== '' ? keepUuid : genSyncUuid(),
      'title': rec.title,
      'parent_id': rec.parentId,
      'ordering': rec.ordering,
      'created': rec.created
    }
    await this.rdb.insert('bookmark_folders', bucket)
  }

  // 书签替换：按 url delete + insert 全字段（保留 ordering/created/updated_at）
  async replaceBookmarkByUrl(rec: BookmarkRec): Promise<void> {
    if (this.rdb === null) {
      return
    }
    const predicates = new relationalStore.RdbPredicates('bookmarks')
    predicates.equalTo('url', rec.url)
    await this.rdb.delete(predicates)
    const bucket: relationalStore.ValuesBucket = {
      'id': rec.id >= 0 ? rec.id : this.genId(),
      'uuid': genSyncUuid(),
      'title': rec.title,
      'url': rec.url,
      'folder': rec.folder,
      'folder_id': rec.folderId,
      'ordering': rec.ordering,
      'created': rec.created,
      'updated_at': rec.updatedAt
    }
    await this.rdb.insert('bookmarks', bucket)
  }

  // ===== 书签同步树（WebDAV 三方合并用；时间毫秒、父以 uuid 表示） =====

  // 读取本地书签树（文件夹 + 书签，uuid 身份）
  async listBookmarkSyncTree(): Promise<SyncBookmarkEntry[]> {
    const result: SyncBookmarkEntry[] = []
    if (this.rdb === null) {
      return result
    }
    const folderIdToUuid = new Map<number, string>()
    const folders = await this.rdb.querySql(
      'SELECT id, uuid, parent_id, title, ordering, created, updated_at FROM bookmark_folders')
    const folderRows: number[][] = []
    const folderMeta: string[][] = []
    while (folders.goToNextRow()) {
      const id = folders.getDouble(folders.getColumnIndex('id'))
      const uuid = folders.getString(folders.getColumnIndex('uuid'))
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
    const bookmarks = await this.rdb.querySql(
      'SELECT uuid, folder_id, title, url, ordering, created, updated_at FROM bookmarks')
    while (bookmarks.goToNextRow()) {
      const e = new SyncBookmarkEntry(bookmarks.getString(bookmarks.getColumnIndex('uuid')))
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
  async applyBookmarkSyncTree(entries: SyncBookmarkEntry[]): Promise<void> {
    if (this.rdb === null) {
      return
    }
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
    const folderRs = await this.rdb.querySql('SELECT id, uuid FROM bookmark_folders')
    const staleFolderIds: number[] = []
    while (folderRs.goToNextRow()) {
      const id = folderRs.getDouble(folderRs.getColumnIndex('id'))
      const uuid = folderRs.getString(folderRs.getColumnIndex('uuid'))
      if (keepUuids.has(uuid)) {
        existingFolderIds.set(uuid, id)
      } else {
        staleFolderIds.push(id)
      }
    }
    folderRs.close()
    for (let i = 0; i < staleFolderIds.length; i++) {
      const bookmarkPredicates = new relationalStore.RdbPredicates('bookmarks')
      bookmarkPredicates.equalTo('folder_id', staleFolderIds[i])
      await this.rdb.delete(bookmarkPredicates)
      const predicates = new relationalStore.RdbPredicates('bookmark_folders')
      predicates.equalTo('id', staleFolderIds[i])
      await this.rdb.delete(predicates)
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
          await this.rdb.update(bucket, predicates)
        } else {
          bucket['id'] = this.genId()
          bucket['uuid'] = e.uuid
          bucket['created'] = e.created
          bucket['parent_id'] = parentId ?? 0
          bucket['ordering'] = e.order
          await this.rdb.insert('bookmark_folders', bucket)
          const rs = await this.rdb.querySql(
            `SELECT id FROM bookmark_folders WHERE uuid = '${e.uuid}'`)
          let newId = 0
          while (rs.goToNextRow()) {
            newId = rs.getDouble(rs.getColumnIndex('id'))
          }
          rs.close()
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
        'uuid': e.uuid,
        'title': e.title,
        'parent_id': 0,
        'ordering': e.order,
        'created': e.created,
        'updated_at': e.updated
      }
      await this.rdb.insert('bookmark_folders', bucket)
    }
    // 现有书签 uuid → id；删除不在结果中的书签
    const existingBookmarkIds = new Map<string, number>()
    const bookmarkRs = await this.rdb.querySql('SELECT id, uuid FROM bookmarks')
    const staleBookmarkIds: number[] = []
    while (bookmarkRs.goToNextRow()) {
      const id = bookmarkRs.getDouble(bookmarkRs.getColumnIndex('id'))
      const uuid = bookmarkRs.getString(bookmarkRs.getColumnIndex('uuid'))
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
      await this.rdb.delete(predicates)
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
        await this.rdb.update(bucket, predicates)
      } else {
        bucket['id'] = this.genId()
        bucket['uuid'] = e.uuid
        bucket['folder'] = ''
        bucket['created'] = e.created
        bucket['folder_id'] = folderId
        bucket['ordering'] = e.order
        await this.rdb.insert('bookmarks', bucket)
      }
    }
    this.notifyDataChange()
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

  // 按 url delete + insert，保留记录内 updated_at（秒）
  async addHistoryWithTime(title: string, url: string, visited: number): Promise<void> {
    if (this.rdb === null) {
      return
    }
    const predicates = new relationalStore.RdbPredicates('history')
    predicates.equalTo('url', url)
    await this.rdb.delete(predicates)
    const bucket: relationalStore.ValuesBucket = {
      'id': this.genId(),
      'title': title,
      'url': url,
      'visited': visited
    }
    await this.rdb.insert('history', bucket)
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
      rec = new DownloadRec()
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
    }
    resultSet.close()
    return rec
  }

  async updateDownload(id: number, received: number, status: DownloadStatus,
    errorMessage: string = ''): Promise<void> {
    if (this.rdb === null) {
      return
    }
    const bucket: relationalStore.ValuesBucket = {
      'received': received,
      'status': status,
      'error_message': errorMessage
    }
    const predicates = new relationalStore.RdbPredicates('downloads')
    predicates.equalTo('id', id)
    await this.rdb.update(bucket, predicates)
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
      const rec = new DownloadRec()
      rec.id = resultSet.getDouble(resultSet.getColumnIndex('id'))
      rec.url = resultSet.getString(resultSet.getColumnIndex('url'))
      rec.path = resultSet.getString(resultSet.getColumnIndex('path'))
      rec.mime = resultSet.getString(resultSet.getColumnIndex('mime'))
      rec.size = resultSet.getDouble(resultSet.getColumnIndex('size'))
      rec.received = resultSet.getDouble(resultSet.getColumnIndex('received'))
      const status = resultSet.getDouble(resultSet.getColumnIndex('status'))
      rec.status = status
      rec.created = resultSet.getDouble(resultSet.getColumnIndex('created'))
      rec.errorMessage = resultSet.getString(resultSet.getColumnIndex('error_message'))
      rec.state = resultSet.getDouble(resultSet.getColumnIndex('state'))
      rec.speed = resultSet.getDouble(resultSet.getColumnIndex('speed'))
      rec.chunks = resultSet.getDouble(resultSet.getColumnIndex('chunks'))
      rec.flags = resultSet.getDouble(resultSet.getColumnIndex('flags'))
      rec.priority = resultSet.getDouble(resultSet.getColumnIndex('priority'))
      rec.header = resultSet.getString(resultSet.getColumnIndex('header'))
      rec.updatedAt = resultSet.getDouble(resultSet.getColumnIndex('updated_at'))
      result.push(rec)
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
      result.push(rec)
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

  // 是否存在指定状态任务
  async hasDownloadInState(states: number[]): Promise<boolean> {
    if (this.rdb === null || states.length === 0) {
      return false
    }
    const inList = states.join(',')
    const resultSet = await this.rdb.querySql(
      `SELECT id FROM downloads WHERE state IN (${inList}) LIMIT 1`)
    const has = resultSet.goToNextRow()
    resultSet.close()
    return has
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

  async clearDownloads(): Promise<void> {
    if (this.rdb === null) {
      return
    }
    await this.rdb.delete(new relationalStore.RdbPredicates('downloads'))
  }

  async clearBookmarks(): Promise<void> {
    if (this.rdb === null) {
      return
    }
    await this.rdb.delete(new relationalStore.RdbPredicates('bookmarks'))
    await this.rdb.delete(new relationalStore.RdbPredicates('bookmark_folders'))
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
      'icon': icon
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

  async clearHomeFavs(): Promise<void> {
    if (this.rdb === null) {
      return
    }
    await this.rdb.delete(new relationalStore.RdbPredicates('home_favs'))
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
  async setHomeFavIconByUrl(url: string, icon: string): Promise<void> {
    if (this.rdb === null) {
      return
    }
    const bucket: relationalStore.ValuesBucket = {
      'icon': icon
    }
    const predicates = new relationalStore.RdbPredicates('home_favs')
    predicates.equalTo('url', url)
    await this.rdb.update(bucket, predicates)
  }

  // favorites 导入 mode 0：按 url delete + insert 合并（保留已有 icon）
  async replaceHomeFavByUrl(title: string, url: string, position: number): Promise<void> {
    if (this.rdb === null) {
      return
    }
    let icon = ''
    const queryPredicates = new relationalStore.RdbPredicates('home_favs')
    queryPredicates.equalTo('url', url)
    const resultSet = await this.rdb.query(queryPredicates)
    while (resultSet.goToNextRow()) {
      icon = resultSet.getString(resultSet.getColumnIndex('icon'))
    }
    resultSet.close()
    await this.rdb.delete(queryPredicates)
    const bucket: relationalStore.ValuesBucket = {
      'id': this.genId(),
      'title': title,
      'url': url,
      'icon': icon,
      'position': position
    }
    await this.rdb.insert('home_favs', bucket)
  }
}
