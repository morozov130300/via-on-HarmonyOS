import { fileIo } from '@kit.CoreFileKit'
import { util } from '@kit.ArkTS'
import { homeImageColor } from './HomeImageColor'
import { notifyHomeFavsChanged } from './HomePageDoc'
import zlib from '@ohos.zlib'
import { preferences, relationalStore } from '@kit.ArkData'
import { AppContextHolder } from './Reader'
import { BrowserDb } from './Database'
import { AppSettings } from './Settings'
import { BackupSettings } from './BackupSettings'
import { ClosedTabsStore, ClosedTabEntry } from './ClosedTabsStore'
import { LegacyBackup } from './LegacyBackup'
import { SyncFavorite, parseSyncFavorites } from './WebDavRecords'
import { BACKUP_SIZE_LIMIT, ZipStoreWriter } from './ZipWriter'
import { BackupCrypto } from './BackupCrypto'
import { favIconBaseName, pageIconByBase, probeFaviconByBase } from './FavIcons'
import { BookmarkRec, BookmarkFolderRec } from './Types'
import { parseBookmarksHtml, buildBookmarksHtml, remapForMerge, flattenForLegacyExport,
  ParsedBookmarkTree } from './BookmarkHtml'

// settings.txt 附带文件（script-*.txt / filters-*.txt / filters-custom.txt）
class SettingsAttachment {
  name: string
  content: string

  constructor(name: string, content: string) {
    this.name = name
    this.content = content
  }
}

// Java String.hashCode（int32 溢出语义）
function javaStringHash(s: string): number {
  let h = 0
  for (let i = 0; i < s.length; i++) {
    h = (Math.imul(h, 31) + s.charCodeAt(i)) | 0
  }
  return h
}

// data-for-older-versions.txt 的键序：
// org.json.JSONObject(HashMap) 按 HashMap 迭代序输出（容量 16，桶序 + 链序）
function javaHashMapOrderedRecord(source: Record<string, Object>): Record<string, Object> {
  const keys = Object.keys(source)
  const buckets: string[][] = []
  for (let i = 0; i < 16; i++) {
    buckets.push([])
  }
  for (let i = 0; i < keys.length; i++) {
    const h = javaStringHash(keys[i])
    buckets[(h ^ (h >>> 16)) & 15].push(keys[i])
  }
  const ordered: Record<string, Object> = {}
  for (let i = 0; i < 16; i++) {
    for (let j = 0; j < buckets[i].length; j++) {
      const key = buckets[i][j]
      ordered[key] = source[key]
    }
  }
  return ordered
}

// 整数字符串判定（文件夹/父目录 id 解析）
function isIntegerString(s: string): boolean {
  return /^[+-]?\d+$/.test(s)
}

interface TimedLink {
  title: string
  url: string
  updatedAt: number
}

function timedLinkLine(title: string, url: string, updatedAt: number): string {
  const obj: Record<string, Object> = {}
  obj['title'] = title
  obj['url'] = url
  obj['updated_at'] = updatedAt
  return JSON.stringify(obj) + '\n'
}

// 历史记录逐行去除首尾空白，最近关闭的标签保留原行。缺失时间记为 0。
function parseTimedLinks(text: string, trimLines: boolean): TimedLink[] {
  const result: TimedLink[] = []
  const lines = text.split('\n')
  for (let i = 0; i < lines.length; i++) {
    const line = trimLines ? lines[i].trim() : lines[i]
    if (line === '') {
      continue
    }
    try {
      const obj = JSON.parse(line) as Record<string, Object>
      const title = obj['title']
      const url = obj['url']
      const updatedAt = obj['updated_at']
      let time = 0
      if (updatedAt !== undefined) {
        const value = typeof updatedAt === 'string' ? updatedAt : String(updatedAt)
        if (!isIntegerString(value)) {
          continue
        }
        time = Number(value)
        if (!Number.isSafeInteger(time)) {
          continue
        }
      }
      if (typeof title === 'string' && typeof url === 'string' && url !== '') {
        result.push({ title: title, url: url, updatedAt: time })
      }
    } catch (error) {
      continue
    }
  }
  return result
}

class RestorePlan {
  tree: ParsedBookmarkTree = new ParsedBookmarkTree()
  bookmarks: BookmarkRec[] = []
  favorites: SyncFavorite[] = []
  history: TimedLink[] = []
  tabs: ClosedTabEntry[] = []
  settings: string | Record<string, Object> | null = null
  readText: (name: string) => string | null = (): string | null => null
  image?: (name: string, logo: boolean) => Promise<string>
  icons: Map<string, string> = new Map<string, string>()
  csv: string = ''
  private previous: Map<string, string> = new Map<string, string>()

  protect(path: string, dir: string): void {
    if (this.previous.has(path)) {
      return
    }
    let copy = ''
    if (fileIo.accessSync(path)) {
      copy = dir + '/restore_previous_' + this.previous.size
      fileIo.copyFileSync(path, copy)
    }
    this.previous.set(path, copy)
  }

  rollback(): void {
    this.previous.forEach((copy: string, path: string) => {
      if (copy !== '') {
        fileIo.copyFileSync(copy, path)
      } else if (fileIo.accessSync(path)) {
        fileIo.unlinkSync(path)
      }
    })
  }
}

export class BackupManager {
  private static instance: BackupManager | null = null

  static getInstance(): BackupManager {
    if (BackupManager.instance === null) {
      BackupManager.instance = new BackupManager()
    }
    return BackupManager.instance
  }

  async applyBackupJson(raw: string, context?: Context): Promise<void> {
    const parsed = JSON.parse(raw) as Record<string, Object>
    if (parsed === null || typeof parsed !== 'object' || Array.isArray(parsed)) {
      throw new Error('Invalid backup data')
    }
    const plan = new RestorePlan()
    const legacy = LegacyBackup.decode(parsed)
    plan.tree = legacy.tree
    plan.favorites = Array.from(parseSyncFavorites(legacy.favorites).values())
    if (legacy.settings !== '' || Object.keys(legacy.files).length > 0) {
      plan.settings = legacy.settings
      plan.readText = (key: string): string | null => legacy.files[key] ?? null
    }
    for (const field of ['bookmarks', 'history']) {
      const items = parsed[field]
      if (!Array.isArray(items)) {
        continue
      }
      for (const item of items as Record<string, Object>[]) {
        if (item === null || typeof item['title'] !== 'string' || typeof item['url'] !== 'string' ||
          item['url'] === '') {
          throw new Error('Invalid link in backup')
        }
        const title = item['title'] as string
        const url = item['url'] as string
        if (field === 'history') {
          plan.history.push({ title: title, url: url, updatedAt: Number(item['visited']) || 0 })
        } else {
          const rec = new BookmarkRec()
          rec.title = title
          rec.url = url
          rec.folder = typeof item['folder'] === 'string' ? item['folder'] as string : ''
          rec.folderId = Number(item['folderId']) || 0
          rec.ordering = Number(item['ordering']) || 0
          rec.created = Number(item['created']) || Date.now()
          rec.updatedAt = Number(item['updatedAt']) || rec.created
          rec.id = -1
          plan.bookmarks.push(rec)
        }
      }
    }
    const kv = parsed['settings']
    if (typeof kv === 'object' && kv !== null && !Array.isArray(kv)) {
      plan.settings = kv as Record<string, Object>
    }
    await this.restore(plan, context, '')
  }

  private async restore(plan: RestorePlan, context: Context | undefined, dir: string): Promise<void> {
    if (plan.tree.folders.length + plan.tree.bookmarks.length + plan.bookmarks.length +
      plan.favorites.length + plan.history.length + plan.tabs.length === 0 && plan.settings === null &&
      plan.csv.trim().split('\n').length < 2) {
      throw new Error('No readable data in backup')
    }
    const db = BrowserDb.getInstance()
    const s = AppSettings.getInstance()
    const tabs = ClosedTabsStore.getInstance()
    if (plan.tabs.length > 0) {
      await tabs.ensureInit()
    }
    const previousTabs = tabs.entries
    const changesSettings = plan.settings !== null || plan.csv !== ''
    if (changesSettings) {
      await s.beginRestore()
    }
    let committed = false
    try {
      await db.restoreTransaction(async (tx: relationalStore.Transaction): Promise<void> => {
        if (plan.tree.folders.length + plan.tree.bookmarks.length > 0) {
          await this.mergeParsedBookmarkTree(plan.tree, tx)
        }
        for (const rec of plan.bookmarks) {
          await db.replaceBookmarkByUrl(rec, tx)
        }
        for (const item of plan.favorites) {
          await db.replaceHomeFavByUrl(item.title, item.url, item.order, tx)
          const icon = plan.icons.get(item.url)
          if (icon !== undefined && context !== undefined) {
            const dest = context.filesDir + '/icon/' + (await favIconBaseName(item.url)) + '.png'
            plan.protect(dest, dir)
            fileIo.copyFileSync(icon, dest)
            await db.setHomeFavIconByUrl(item.url, 'file://' + dest, tx)
          }
        }
        let visited = Math.floor(Date.now() / 1000) - plan.history.length
        for (const link of plan.history) {
          await db.addHistoryWithTime(link.title, link.url, link.updatedAt || visited++, tx)
        }
        if (plan.settings !== null) {
          await BackupSettings.applySettingsTxt(plan.settings, plan.readText, s, context, false,
            -1, '', '', plan.image, (path: string): void => plan.protect(path, dir))
        }
        if (plan.csv !== '' && plan.csv.trim().split('\n').length > 1) {
          if (await BackupManager.importPassCsv(plan.csv) === 0) {
            throw new Error('Invalid encrypted records')
          }
        }
        if (plan.tabs.length > 0) {
          await tabs.addAllDedup(plan.tabs)
        }
      })
      committed = true
    } finally {
      try {
        if (!committed) {
          plan.rollback()
          if (plan.tabs.length > 0 && tabs.entries !== previousTabs) {
            await tabs.restoreEntries(previousTabs)
          }
        }
      } finally {
        if (changesSettings) {
          await s.finishRestore(committed)
        }
      }
    }
    if (plan.favorites.length > 0) {
      notifyHomeFavsChanged()
    }
  }

  static readonly EXPORT_BIT_SETTINGS: number = 1
  static readonly EXPORT_BIT_BOOKMARKS: number = 2
  static readonly EXPORT_BIT_FAVORITES: number = 4
  static readonly EXPORT_BIT_HISTORY: number = 8
  static readonly EXPORT_BIT_PASSWORDS: number = 32

  // 生成不带连字符的 UUID。
  private randomUuid32(): string {
    const bytes = BackupCrypto.randomBytes(16)
    bytes[6] = (bytes[6] & 0x0F) | 0x40
    bytes[8] = (bytes[8] & 0x3F) | 0x80
    let s = ''
    for (let i = 0; i < bytes.length; i++) {
      s += (bytes[i] < 16 ? '0' : '') + bytes[i].toString(16)
    }
    return s
  }

  // 按标志位打包 ZIP，包含密码时需提供加密口令。
  async buildZipBackup(flags: number, context: Context, password: string | null): Promise<ZipStoreWriter> {
    if (flags === 0) {
      throw new Error('no export scope selected')
    }
    const db = BrowserDb.getInstance()
    const writer = new ZipStoreWriter()

    // ---- info.enc（bit32 最先；uuid 同时作 PBKDF2 盐）----
    let uuid: string | null = null
    if (password !== null && (flags & BackupManager.EXPORT_BIT_PASSWORDS) !== 0) {
      uuid = this.randomUuid32()
      writer.addBytes('info.enc', BackupCrypto.xorInfo(uuid))
    }

    // ---- bookmarks.html（文件夹+书签非全空才产出）----
    let folders: BookmarkFolderRec[] = []
    let bookmarks: BookmarkRec[] = []
    if ((flags & BackupManager.EXPORT_BIT_BOOKMARKS) !== 0) {
      folders = await db.listAllBookmarkFolders()
      bookmarks = await db.listAllBookmarks()
      if (folders.length > 0 || bookmarks.length > 0) {
        writer.addText('bookmarks.html', buildBookmarksHtml(folders, bookmarks))
      }
    }

    // ---- favorites.txt + icons.zip ----
    if ((flags & BackupManager.EXPORT_BIT_FAVORITES) !== 0) {
      const favs = await db.listHomeFavs()
      if (favs.length > 0) {
        let favText = ''
        for (let i = 0; i < favs.length; i++) {
          const item = favs[i]
          const obj: Record<string, Object> = {}
          obj['title'] = item.title
          obj['url'] = item.url
          obj['order'] = item.position
          favText += JSON.stringify(obj) + '\n'
        }
        writer.addText('favorites.txt', favText)
        // 仅收集存在的图标文件，至少有一个条目才写入 icons.zip。
        const iconWriter = new ZipStoreWriter()
        const icons = new Set<string>()
        for (const item of favs) {
          const base = await favIconBaseName(item.url)
          const name = base + '.png'
          if (base === '' || /[\\/]/.test(base) || icons.has(name)) {
            continue
          }
          let iconPath = item.icon.replace(/^file:\/\//, '')
          if (!iconPath.startsWith(context.filesDir + '/') || !fileIo.accessSync(iconPath)) {
            iconPath = (probeFaviconByBase(base, context.filesDir) ||
              pageIconByBase(base, context.filesDir)).replace(/^file:\/\//, '')
          }
          if (iconPath === '' || !fileIo.statSync(iconPath).isFile()) {
            continue
          }
          icons.add(name)
          iconWriter.addBytes(name, this.readFileBytes(iconPath))
        }
        if (icons.size > 0) {
          writer.addBytes('icons.zip', iconWriter.toBytes())
        }
      }
    }

    // ---- history.txt（非空才产出）----
    if ((flags & BackupManager.EXPORT_BIT_HISTORY) !== 0) {
      const pageSize = 1024
      let historyText = ''
      for (let offset = 0; ; offset += pageSize) {
        const history = await db.listHistory(offset, pageSize)
        for (const item of history) {
          historyText += timedLinkLine(item.title, item.url, item.visited)
        }
        if (history.length < pageSize) {
          break
        }
      }
      if (historyText !== '') {
        writer.addText('history.txt', historyText)
      }
    }

    // ---- settings.txt + 附件（settings.txt 条目最先，附件随后）----
    if ((flags & BackupManager.EXPORT_BIT_SETTINGS) !== 0) {
      const attachments: SettingsAttachment[] = []
      const images: string[] = []
      const settingsTxt = await BackupSettings.buildSettingsTxt(AppSettings.getInstance(), context,
        (name: string, content: string): void => {
          attachments.push(new SettingsAttachment(name, content))
        }, false, (path: string, logo: boolean): string => {
          if (!path.startsWith(context.filesDir + '/home/') || !fileIo.accessSync(path)) {
            return ''
          }
          const extension = path.match(/\.(?:jpe?g|png|webp|gif|bmp|heic|heif|img)$/i)
          const name = (logo ? 'logo' : 'bg') + (extension === null ? '.img' : extension[0])
          images.push(name, path)
          return name
        })
      writer.addText('settings.txt', settingsTxt)
      for (let i = 0; i < images.length; i += 2) {
        writer.addBytes(images[i], this.readFileBytes(images[i + 1]))
      }
      for (let i = 0; i < attachments.length; i++) {
        writer.addText(attachments[i].name, attachments[i].content)
      }
    }

    // ---- pass.enc（pass.csv 表头 + AES/CBC → pass.enc）----
    if (password !== null && uuid !== null && (flags & BackupManager.EXPORT_BIT_PASSWORDS) !== 0) {
      // PBKDF2WithHmacSHA1(password, salt=UTF-8(uuid), 10000, 256bit)
      const key = BackupCrypto.pbkdf2Sha1(password, BackupCrypto.utf8Encode(uuid), 10000, 32)
      // 豁免：本工程不维护原生密码库；勾选 bit32 时仍写入空密码载荷以保持备份格式兼容。
      // 仅写 CSV 表头以维持安卓端 pass.enc 格式可解析（真互通）
      const csv = 'name,url,username,password,note\n'
      const enc = await BackupCrypto.aesCbcEncrypt(key, BackupCrypto.utf8Encode(csv))
      writer.addBytes('pass.enc', enc)
    }

    // 四项基础数据齐选时附带兼容文本。
    if ((flags & 15) === 15) {
      const values: Record<string, Object> = {}
      const s = AppSettings.getInstance()
      const state = BackupSettings.collectExportState(s)
      // adrules：{custom?, subscribed?}，空对象→""
      const adrulesObj: Record<string, Object> = {}
      if (s.customRulesText !== '') {
        adrulesObj['custom'] = s.customRulesText
      }
      if (s.ruleSubscriptions.length > 0) {
        let subbed = ''
        for (let i = 0; i < s.ruleSubscriptions.length; i++) {
          const sub = s.ruleSubscriptions[i]
          if (sub.url === '') {
            continue
          }
          subbed += JSON.stringify({ 'url': sub.url } as Record<string, Object>) + '\n'
        }
        adrulesObj['subscribed'] = subbed
      }
      values['adrules'] = Object.keys(adrulesObj).length === 0 ? ''
        : BackupCrypto.base64Wrap76(BackupCrypto.utf8Encode(JSON.stringify(adrulesObj)))
      // bookmark：展平行 → trim → Base64
      const flat = flattenForLegacyExport(folders, bookmarks)
      values['bookmark'] = flat === '' ? ''
        : BackupCrypto.base64Wrap76(BackupCrypto.utf8Encode(flat))
      // settings：序列化 → trim → Base64
      values['settings'] = BackupCrypto.base64Wrap76(BackupCrypto.utf8Encode(
        JSON.stringify(BackupSettings.buildSettingsRecord(s, state))))
      // other：脚本倒序，行 {scriptId,enabled,url,codeV2} → trim → Base64
      let scriptText = ''
      for (let i = s.userScripts.length - 1; i >= 0; i--) {
        const script = s.userScripts[i]
        if (script.id < 0) {
          continue
        }
        const obj: Record<string, Object> = {}
        obj['scriptId'] = String(script.id)
        obj['enabled'] = script.enabled
        obj['url'] = script.downloadUrl
        obj['codeV2'] = script.code
        scriptText += JSON.stringify(obj) + '\n'
      }
      values['other'] = BackupCrypto.base64Wrap76(BackupCrypto.utf8Encode(scriptText.trim()))
      // favorite：行 {title,url,order} → trim → Base64
      const favs = await db.listHomeFavs()
      let favOlderText = ''
      for (let i = 0; i < favs.length; i++) {
        const obj: Record<string, Object> = {}
        obj['title'] = favs[i].title
        obj['url'] = favs[i].url
        obj['order'] = favs[i].position
        favOlderText += JSON.stringify(obj) + '\n'
      }
      values['favorite'] = BackupCrypto.base64Wrap76(BackupCrypto.utf8Encode(favOlderText.trim()))
      // settingsData 记录数组（比较基准均为 uachoice）
      values['kvdata'] = BackupCrypto.base64Wrap76(BackupCrypto.utf8Encode(
        JSON.stringify(BackupSettings.settingsDataRecords(s, state, 1))))
      // conf：host → siteConf 序列化
      values['conf'] = BackupCrypto.base64Wrap76(BackupCrypto.utf8Encode(
        JSON.stringify(BackupSettings.siteConfMap(s))))
      writer.addText('data-for-older-versions.txt',
        JSON.stringify(javaHashMapOrderedRecord(values)))
    }

    writer.ensureNotEmpty()
    return writer
  }

  private readFileBytes(path: string): Uint8Array {
    const file = fileIo.openSync(path, fileIo.OpenMode.READ_ONLY)
    try {
      const stat = fileIo.statSync(file.fd)
      if (stat.size > BACKUP_SIZE_LIMIT) {
        throw new Error('Attachment too large')
      }
      const buf = new ArrayBuffer(stat.size)
      if (fileIo.readSync(file.fd, buf) !== stat.size) {
        throw new Error('Short attachment read')
      }
      return new Uint8Array(buf)
    } finally {
      fileIo.closeSync(file)
    }
  }

  // 校验返回三态
  //   SUCCESS：全部还原（含密码库成功）
  //   SKIPPED：ZIP 含 pass.enc 但未提供密码/解出空库 → 密码位跳过
  //   FAILED：提供了密码但解密失败
  static readonly RESTORE_SUCCESS: number = 0
  static readonly RESTORE_SKIPPED: number = 1
  static readonly RESTORE_FAILED: number = 2

  // 以合并方式还原 ZIP 备份。
  // password：勾选「保存的密码」位且 ZIP 含 pass.enc 时由调用方弹窗索取（豁免项5 导出空库的对称导入侧）。
  async restoreFromZipBackup(uri: string, context: Context, password?: string): Promise<number> {
    const plan = new RestorePlan()
    const stamp = Date.now().toString()
    const zipPath = `${context.cacheDir}/backup_import_${stamp}.zip`
    const outDir = `${context.cacheDir}/backup_import_${stamp}`
    try {
      const srcFile = fileIo.openSync(uri, fileIo.OpenMode.READ_ONLY)
      try {
        if (fileIo.statSync(srcFile.fd).size > BACKUP_SIZE_LIMIT) {
          throw new Error('Backup too large')
        }
        fileIo.copyFileSync(srcFile.fd, zipPath)
      } finally {
        fileIo.closeSync(srcFile)
      }
      fileIo.mkdirSync(outDir, true)
      await zlib.decompressFile(zipPath, outDir)
      const roots = [outDir]
      for (const name of fileIo.listFileSync(outDir)) {
        const path = `${outDir}/${name}`
        if (fileIo.statSync(path).isDirectory()) {
          roots.push(path)
        }
      }
      const entryPath = (name: string): string | null => {
        if (!name || name === '.' || name === '..' || /[\\/\x00]/.test(name)) {
          return null
        }
        for (const root of roots) {
          const path = `${root}/${name}`
          if (fileIo.accessSync(path) && fileIo.statSync(path).isFile()) {
            return path
          }
        }
        return null
      }
      const readEntryText = (name: string): string | null => {
        const path = entryPath(name)
        return path !== null ? fileIo.readTextSync(path) : null
      }
      if (!['bookmarks.html', 'favorites.txt', 'history.txt', 'tabs.txt', 'settings.txt', 'pass.enc']
        .some((name: string): boolean => entryPath(name) !== null)) {
        return BackupManager.RESTORE_FAILED
      }
      const passEntry = entryPath('pass.enc')
      if (passEntry !== null) {
        const info = entryPath('info.enc')
        if (info === null) {
          return BackupManager.RESTORE_FAILED
        }
        if (!password) {
          return BackupManager.RESTORE_SKIPPED
        }
        try {
          const uuid = BackupCrypto.xorInfoDecode(this.readFileBytes(info))
          const key = BackupCrypto.pbkdf2Sha1(password, BackupCrypto.utf8Encode(uuid), 10000, 32)
          plan.csv = BackupCrypto.utf8Decode(await BackupCrypto.aesCbcDecrypt(key, this.readFileBytes(passEntry)))
          if (!/^name,url,username,password,note(\r?\n|$)/.test(plan.csv)) {
            return BackupManager.RESTORE_FAILED
          }
        } catch (error) {
          return BackupManager.RESTORE_FAILED
        }
      }
      plan.readText = readEntryText
      plan.image = async (name: string, logo: boolean): Promise<string> => {
        const path = entryPath(name)
        if (path === null) {
          throw new Error('Missing image attachment')
        }
        const dir = context.filesDir + '/home'
        const suffix = name.match(/\.(?:jpe?g|png|webp|gif|bmp|heic|heif|img)$/i)
        const destination = dir + (logo ? '/logo_' : '/bg_') + stamp + (suffix === null ? '.img' : suffix[0])
        await homeImageColor(path)
        if (!fileIo.accessSync(dir)) {
          fileIo.mkdirSync(dir, true)
        }
        plan.protect(destination, outDir)
        fileIo.copyFileSync(path, destination)
        return destination
      }
      const html = readEntryText('bookmarks.html')
      if (html !== null) {
        plan.tree = parseBookmarksHtml(html)
        if (plan.tree.folders.length + plan.tree.bookmarks.length === 0) {
          throw new Error('Invalid bookmarks')
        }
      }
      const favorites = readEntryText('favorites.txt')
      if (favorites !== null) {
        plan.favorites = Array.from(parseSyncFavorites(favorites).values())
        if (plan.favorites.length === 0) {
          throw new Error('Invalid favorites')
        }
      }
      const icons = entryPath('icons.zip')
      if (icons !== null) {
        const extracted = outDir + '/icons'
        fileIo.mkdirSync(extracted, true)
        await zlib.decompressFile(icons, extracted)
        if (!fileIo.accessSync(context.filesDir + '/icon')) {
          fileIo.mkdirSync(context.filesDir + '/icon', true)
        }
        for (const fav of plan.favorites) {
          const base = await favIconBaseName(fav.url)
          const src = extracted + '/' + base + '.png'
          if (base !== '' && !/[\\/]/.test(base) && fileIo.accessSync(src)) {
            await homeImageColor(src)
            plan.icons.set(fav.url, src)
          }
        }
        if (plan.icons.size === 0) {
          throw new Error('No matching favorite icons')
        }
      }
      for (const file of ['history.txt', 'tabs.txt']) {
        const body = readEntryText(file)
        if (body === null) {
          continue
        }
        const links = parseTimedLinks(body, file === 'history.txt')
        if (links.length === 0 || links.length !== body.split('\n').filter((l: string): boolean => l.trim() !== '').length) {
          throw new Error('Invalid link records')
        }
        if (file === 'history.txt') {
          plan.history = links
        } else {
          plan.tabs = links.map((item: TimedLink): ClosedTabEntry =>
            new ClosedTabEntry('', item.url, item.title, item.updatedAt))
        }
      }
      plan.settings = readEntryText('settings.txt')
      await BrowserDb.getInstance().init(context)
      await this.restore(plan, context, outDir)
      return BackupManager.RESTORE_SUCCESS
    } finally {
      try {
        fileIo.unlinkSync(zipPath)
      } catch (error) {
      }
      this.removeImportTree(outDir)
    }
  }

  private removeImportTree(path: string): void {
    try {
      const entries = fileIo.listFileSync(path)
      for (let i = 0; i < entries.length; i++) {
        const childPath = `${path}/${entries[i]}`
        try {
          if (fileIo.statSync(childPath).isDirectory()) {
            this.removeImportTree(childPath)
          } else {
            fileIo.unlinkSync(childPath)
          }
        } catch (error) {
        }
      }
      fileIo.rmdirSync(path)
    } catch (error) {
    }
  }

  // CSV（头 name,url,username,password,note）逐行入库。
  // 豁免：本工程不维护原生密码表；导入的兼容条目暂存于 preferences，不代表网页自动填充已实现。
  private static async importPassCsv(csv: string): Promise<number> {
    const lines = csv.split('\n')
    const items: Record<string, Object>[] = []
    for (let i = 1; i < lines.length; i++) {
      const line = lines[i]
      if (line.trim() === '') {
        continue
      }
      // 简易 CSV 解析：支持双引号包裹与 "" 转义
      const cols: string[] = []
      let cur = ''
      let inQuote = false
      for (let j = 0; j < line.length; j++) {
        const ch = line[j]
        if (inQuote) {
          if (ch === '"') {
            if (j + 1 < line.length && line[j + 1] === '"') {
              cur += '"'
              j++
            } else {
              inQuote = false
            }
          } else {
            cur += ch
          }
        } else if (ch === '"') {
          inQuote = true
        } else if (ch === ',') {
          cols.push(cur)
          cur = ''
        } else {
          cur += ch
        }
      }
      cols.push(cur)
      if (cols.length < 4 || cols[1] === '') {
        continue
      }
      const item: Record<string, Object> = {}
      item['name'] = cols[0]
      item['url'] = cols[1]
      item['username'] = cols[2]
      item['password'] = cols[3]
      item['note'] = cols.length > 4 ? cols[4] : ''
      item['createdAt'] = Date.now()
      items.push(item)
    }
    if (items.length === 0) {
      return 0
    }
    const context = AppContextHolder.getContext()
    if (context === null) {
      return 0
    }
    const store = await preferences.getPreferences(context, 'uia_settings')
    const existingRaw = await store.get('saved_passwords', '[]')
    let existing: Record<string, Object>[] = []
    try {
      existing = JSON.parse(typeof existingRaw === 'string' ? existingRaw : '[]') as Record<string, Object>[]
    } catch (error) {
      existing = []
    }
    // 按 name+username 去重合并（主键 delete+insert）
    for (let i = 0; i < items.length; i++) {
      const item = items[i]
      for (let j = existing.length - 1; j >= 0; j--) {
        if (existing[j]['name'] === item['name'] && existing[j]['username'] === item['username']) {
          existing.splice(j, 1)
        }
      }
      existing.push(item)
    }
    await store.put('saved_passwords', JSON.stringify(existing))
    await store.flush()
    return items.length
  }

  // 使用同一个解码器处理跨段 UTF-8 字符，两个导入入口共用一次文件读取和解析。
  async importTextFile(uri: string, bookmarks: boolean, context: Context): Promise<number> {
    const file = await fileIo.open(uri, fileIo.OpenMode.READ_ONLY)
    const parts: string[] = []
    try {
      if (fileIo.statSync(file.fd).size > BACKUP_SIZE_LIMIT) {
        throw new Error('Backup too large')
      }
      const buffer = new ArrayBuffer(64 * 1024)
      const decoder = util.TextDecoder.create('utf-8')
      let length = await fileIo.read(file.fd, buffer)
      while (length > 0) {
        parts.push(decoder.decodeToString(new Uint8Array(buffer, 0, length), { stream: true }))
        length = await fileIo.read(file.fd, buffer)
      }
      parts.push(decoder.decodeToString(new Uint8Array(0)))
    } finally {
      await fileIo.close(file)
    }
    await BrowserDb.getInstance().init(context)
    if (bookmarks) {
      const plan = new RestorePlan()
      plan.tree = parseBookmarksHtml(parts.join(''))
      await this.restore(plan, context, '')
      return plan.tree.bookmarks.length
    }
    await this.applyBackupJson(parts.join(''), context)
    return 0
  }

  // 合并时先按标题和父目录匹配已有文件夹。
  // 文件夹按 ID 更新，书签按 URL 合并；新目录登记 ID，时间由秒转为毫秒。
  private async mergeParsedBookmarkTree(tree: ParsedBookmarkTree, tx: relationalStore.Transaction): Promise<void> {
    const db = BrowserDb.getInstance()
    const existing = await db.listAllBookmarkFolders(tx)
    remapForMerge(tree, existing)
    // 解析 id → 实际落库 id（'f'+序号 新建后登记；数字 id 原样）
    const idMap: Record<string, number> = {}
    // 父目录先于子目录出现，新建后立即登记其数据库 ID。
    for (let i = 0; i < tree.folders.length; i++) {
      const pf = tree.folders[i]
      const parentId = this.resolveParsedParentId(pf.parent, idMap)
      const rec = new BookmarkFolderRec()
      if (isIntegerString(pf.id)) {
        rec.id = Number(pf.id)
      }
      rec.title = pf.title
      rec.parentId = parentId
      rec.ordering = pf.ordering
      rec.created = pf.created * 1000
      rec.updatedAt = pf.updatedAt * 1000
      idMap[pf.id] = await db.replaceBookmarkFolderById(rec, tx)
    }
    for (let i = 0; i < tree.bookmarks.length; i++) {
      const pb = tree.bookmarks[i]
      const rec = new BookmarkRec()
      rec.id = -1
      rec.title = pb.title
      rec.url = pb.url
      rec.folder = ''
      rec.folderId = this.resolveParsedParentId(pb.parent, idMap)
      rec.ordering = pb.ordering
      rec.created = pb.created * 1000
      rec.updatedAt = pb.updatedAt * 1000
      await db.replaceBookmarkByUrl(rec, tx)
    }
  }

  // 父目录 id 解析：''→0；数字→原值；'f'+序号→映射（缺省 0）
  private resolveParsedParentId(parent: string, idMap: Record<string, number>): number {
    if (parent === '') {
      return 0
    }
    if (isIntegerString(parent)) {
      return Number(parent)
    }
    const mapped = idMap[parent]
    return mapped !== undefined ? mapped : 0
  }

  async listBookmarksForExport(): Promise<string> {
    const db = BrowserDb.getInstance()
    const folders = await db.listAllBookmarkFolders()
    const bookmarks = await db.listAllBookmarks()
    return buildBookmarksHtml(folders, bookmarks)
  }
}
