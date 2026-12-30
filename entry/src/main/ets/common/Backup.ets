import { fileIo } from '@kit.CoreFileKit'
import { util } from '@kit.ArkTS'
import { homeImageColor } from './HomeImageColor'
import { notifyHomeFavsChanged } from './HomePageDoc'
import zlib from '@ohos.zlib'
import { BusinessError } from '@kit.BasicServicesKit'
import { preferences } from '@kit.ArkData'
import { AppContextHolder } from './Reader'
import { BrowserDb } from './Database'
import { AppSettings } from './Settings'
import { BackupSettings } from './BackupSettings'
import { ClosedTabsStore, ClosedTabEntry } from './ClosedTabsStore'
import { ZipStoreWriter } from './ZipWriter'
import { BackupCrypto } from './BackupCrypto'
import { favIconBaseName } from './FavIcons'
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

// 全量导出与还原
// - 导出条目顺序 info.enc → bookmarks.html → favorites.txt → icons.zip →
//   history.txt → tabs.txt → settings.txt(+附件) → pass.enc → data-for-older-versions.txt
// - 还原 handler 序 bookmarks,favorites,history,tabs,settings（mode 0），
//   pass.enc 仅在提供密码时解密，data-for-older 不恢复
// - bookmarks.html 导出条件：文件夹+书签非全空；导入 mode0 =
//   重映射 + 合并，无 clear）
// - favorites.txt + icons.zip；导入：空行/坏行跳过、必需字段校验、url 为空跳过
// - history.txt；导入：空行/坏 JSON/非法时间跳过、url 为空跳过、mode0 无 clear
// - tabs.txt；导入：空行/坏 JSON 跳过、url 为空跳过、追加去重
// - pass.csv 表头 name,url,username,password,note → AES → pass.enc
// - (flags&31)==31 时写 data-for-older-versions.txt
//   JSON 序列化
// - 七键值；值均为 base64(trim(...))
// - 图标文件名：空=untitled、http(s) 取 host 小写、其余 md5hex(小写)

// 时间制：导出 /1000、导入 *1000（秒↔毫秒）；history 例外——
// 本工程 history.visited 即秒，导出原样、导入原样）
export class BackupManager {
  private static instance: BackupManager | null = null

  static getInstance(): BackupManager {
    if (BackupManager.instance === null) {
      BackupManager.instance = new BackupManager()
    }
    return BackupManager.instance
  }

  // 豁免项12：云备份(JSON)恢复必须是合并语义——书签按 url replaceBookmarkByUrl
  //（云端覆盖同 url、本地独有保留），历史按 url 去重追加（addHistoryWithTime 同款
  // delete+insert 语义），文件夹结构保留；禁止清空重插完全按云端推翻本地数据。
  async applyBackupJson(raw: string, context?: Context): Promise<void> {
    const parsed = JSON.parse(raw) as Record<string, Object>
    if (parsed === null || typeof parsed !== 'object' || Array.isArray(parsed) ||
      (!Array.isArray(parsed['bookmarks']) && !Array.isArray(parsed['history']) &&
        (parsed['settings'] === null || typeof parsed['settings'] !== 'object' || Array.isArray(parsed['settings'])))) {
      throw new Error('No readable data in backup')
    }
    const db = BrowserDb.getInstance()
    const bookmarkRaw = parsed['bookmarks']
    if (Array.isArray(bookmarkRaw)) {
      const items = bookmarkRaw as Object[]
      for (let i = 0; i < items.length; i++) {
        const element = items[i] as Record<string, Object>
        if (element === null || typeof element !== 'object') {
          continue
        }
        const title = element['title']
        const url = element['url']
        if (typeof title === 'string' && typeof url === 'string' && url !== '') {
          const rec = new BookmarkRec()
          rec.title = title
          rec.url = url
          const folder = element['folder']
          rec.folder = typeof folder === 'string' ? folder : ''
          const folderId = element['folderId']
          rec.folderId = typeof folderId === 'number' ? folderId : 0
          const ordering = element['ordering']
          rec.ordering = typeof ordering === 'number' ? ordering : 0
          const created = element['created']
          rec.created = typeof created === 'number' ? created : Math.floor(Date.now() / 1000)
          const updatedAt = element['updatedAt']
          rec.updatedAt = typeof updatedAt === 'number' ? updatedAt : rec.created
          rec.id = -1
          await db.replaceBookmarkByUrl(rec)
        }
      }
    }
    const historyRaw = parsed['history']
    if (Array.isArray(historyRaw)) {
      const items = historyRaw as Object[]
      for (let i = 0; i < items.length; i++) {
        const element = items[i] as Record<string, Object>
        if (element === null || typeof element !== 'object') {
          continue
        }
        const title = element['title']
        const url = element['url']
        if (typeof title === 'string' && typeof url === 'string' && url !== '') {
          const visited = element['visited']
          await db.addHistoryWithTime(title, url, typeof visited === 'number' ? visited : Math.floor(Date.now() / 1000))
        }
      }
    }
    const kv = parsed['settings']
    if (typeof kv === 'object' && kv !== null && !Array.isArray(kv)) {
      const settings = AppSettings.getInstance()
      const values = kv as Record<string, Object>
      if (typeof values['appui2'] === 'number' || typeof values['webflag'] === 'number' ||
        typeof values['appflag'] === 'number') {
        await BackupSettings.applySettingsTxt(JSON.stringify({ 'settings': values } as Record<string, Object>),
          (): string | null => null, settings, context)
      } else {
        await settings.applyBackupKv(values)
      }
    }
  }

  // 位表：0→2书签 1→4主页收藏 2→8历史 3→16关闭的标签页 4→1设置 5→32保存的密码
  static readonly EXPORT_BIT_SETTINGS: number = 1
  static readonly EXPORT_BIT_BOOKMARKS: number = 2
  static readonly EXPORT_BIT_FAVORITES: number = 4
  static readonly EXPORT_BIT_HISTORY: number = 8
  static readonly EXPORT_BIT_TABS: number = 16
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

  // 图标文件基名（逻辑在 FavIcons.favIconBaseName 共用）
  private async iconBaseName(url: string): Promise<string> {
    return favIconBaseName(url)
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
        let iconCount = 0
        for (let i = 0; i < favs.length; i++) {
          const item = favs[i]
          if (item.icon === '') {
            continue
          }
          const iconPath = item.icon.startsWith('file://') ? item.icon.substring(7) : item.icon
          try {
            if (!fileIo.statSync(iconPath).isFile()) {
              continue
            }
          } catch (error) {
            continue
          }
          const name = `${await this.iconBaseName(item.url)}.png`
          iconWriter.addBytes(name, this.readFileBytes(iconPath))
          iconCount++
        }
        if (iconCount > 0) {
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

    // ---- tabs.txt（数据源 = 最近关闭标签库，非当前打开标签）----
    if ((flags & BackupManager.EXPORT_BIT_TABS) !== 0) {
      await ClosedTabsStore.getInstance().ensureInit()
      const closed = ClosedTabsStore.getInstance().entries
      let tabsText = ''
      for (let i = 0; i < closed.length; i++) {
        const entry = closed[i]
        if (entry.url === '' || entry.url === 'about:blank') {
          continue
        }
        tabsText += timedLinkLine(entry.title, entry.url, entry.time)
      }
      if (tabsText !== '') {
        writer.addText('tabs.txt', tabsText)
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

    // ---- data-for-older-versions.txt（(flags&31)==31 才产出）----
    if ((flags & 31) === 31) {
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

    return writer
  }

  private readFileBytes(path: string): Uint8Array {
    const file = fileIo.openSync(path, fileIo.OpenMode.READ_ONLY)
    try {
      const stat = fileIo.statSync(file.fd)
      const buf = new ArrayBuffer(stat.size)
      fileIo.readSync(file.fd, buf)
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
    let result: number = BackupManager.RESTORE_SUCCESS
    const stamp = Date.now().toString()
    const zipPath = `${context.cacheDir}/backup_import_${stamp}.zip`
    const outDir = `${context.cacheDir}/backup_import_${stamp}`
    try {
      const srcFile = fileIo.openSync(uri, fileIo.OpenMode.READ_ONLY)
      try {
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
      const restoreImage = async (name: string, logo: boolean): Promise<string> => {
        const path = entryPath(name)
        if (path === null) {
          return ''
        }
        const dir = `${context.filesDir}/home`
        const suffix = name.match(/\.(?:jpe?g|png|webp|gif|bmp|heic|heif|img)$/i)
        const destination = `${dir}/${logo ? 'logo' : 'bg'}_${stamp}${suffix === null ? '.img' : suffix[0]}`
        try {
          await homeImageColor(path)
          if (!fileIo.accessSync(dir)) {
            fileIo.mkdirSync(dir, true)
          }
          fileIo.copyFileSync(path, destination)
          return destination
        } catch (error) {
          console.error('Invalid backup image')
          return ''
        }
      }
      const db = BrowserDb.getInstance()
      await db.init(context)

      // ---- bookmarks.html 解析 + 重映射 + 合并（mode 0）----
      const bookmarksHtml = readEntryText('bookmarks.html')
      if (bookmarksHtml !== null) {
        await this.importBookmarksHtml(bookmarksHtml)
      }

      // ---- favorites.txt 合并，随后 icons.zip 解压（mode 0）----
      const favText = readEntryText('favorites.txt')
      if (favText !== null) {
        const favs: Record<string, Object>[] = []
        const lines = favText.split('\n')
        for (let i = 0; i < lines.length; i++) {
          const line = lines[i].trim()
          if (line === '') {
            continue
          }
          try {
            const obj = JSON.parse(line) as Record<string, Object>
            const title = obj['title']
            const url = obj['url']
            const order = obj['order']
            const orderText = typeof order === 'number' ? order.toString() :
              typeof order === 'string' ? order : ''
            if (typeof title === 'string' && typeof url === 'string' && url !== '' &&
              isIntegerString(orderText)) {
              const orderValue = Number(orderText)
              if (!Number.isSafeInteger(orderValue) || orderValue < -2147483648 || orderValue > 2147483647) {
                continue
              }
              const rec: Record<string, Object> = {}
              rec['title'] = title
              rec['url'] = url
              rec['order'] = orderValue
              favs.push(rec)
            }
          } catch (error) {
            continue
          }
        }
        for (let i = 0; i < favs.length; i++) {
          await db.replaceHomeFavByUrl(favs[i]['title'] as string, favs[i]['url'] as string,
            favs[i]['order'] as number)
        }
        // 解压后按文件名匹配收藏并回写图标路径。
        const iconsEntry = entryPath('icons.zip')
        if (iconsEntry !== null) {
          try {
            await this.restoreIconsZip(iconsEntry, context)
          } catch (error) {
            // 图标是独立附件，损坏时仍需继续恢复历史和设置。
            console.error('Could not restore favorite icons')
            result = BackupManager.RESTORE_FAILED
          }
        }
        if (favs.length > 0 || iconsEntry !== null) {
          notifyHomeFavsChanged()
        }
      }

      // ---- history.txt 逐行合并，空行/坏行跳过（mode 0）----
      const historyText = readEntryText('history.txt')
      if (historyText !== null) {
        const historyItems = parseTimedLinks(historyText, true)
        const defaultVisited = Math.floor(Date.now() / 1000) - historyItems.length
        for (let i = 0; i < historyItems.length; i++) {
          const item = historyItems[i]
          const visited = item.updatedAt
          await db.addHistoryWithTime(item.title, item.url, visited === 0 ? defaultVisited + i : visited)
        }
      }

      // ---- tabs.txt 逐行收集，追加去重 ----
      const tabsText = readEntryText('tabs.txt')
      if (tabsText !== null) {
        const saved = parseTimedLinks(tabsText, false)
        if (saved.length > 0) {
          // 解析后入最近关闭标签库（按 URL 去重），非当前标签
          const closedItems: ClosedTabEntry[] = []
          for (let i = 0; i < saved.length; i++) {
            closedItems.push(new ClosedTabEntry('', saved[i].url, saved[i].title, saved[i].updatedAt))
          }
          const tabs = ClosedTabsStore.getInstance()
          await tabs.ensureInit()
          await tabs.addAllDedup(closedItems)
        }
      }

      // ---- settings.txt 恢复（含附件 script-*/filters-* 读取）----
      const settingsText = readEntryText('settings.txt')
      if (settingsText !== null) {
        await BackupSettings.applySettingsTxt(settingsText, readEntryText,
          AppSettings.getInstance(), context, false, -1, '', '', restoreImage)
      }
      // 仅在提供密码时解密并导入 pass.enc。
      // 链路：info.enc XOR 解出 uuid → PBKDF2-HMAC-SHA1(password, uuid, 10000, 256)
      // → AES-256-CBC（前 16 字节 IV）解出 pass.csv → CSV 逐行（头 name,url,username,password,note）
      const passEntry = entryPath('pass.enc')
      if (passEntry !== null) {
        if (password === undefined || password === '') {
          result = BackupManager.RESTORE_SKIPPED
        } else {
          const infoPath = entryPath('info.enc')
          if (infoPath === null) {
            result = BackupManager.RESTORE_FAILED
          } else {
            const uuid = BackupCrypto.xorInfoDecode(this.readFileBytes(infoPath))
            const key = BackupCrypto.pbkdf2Sha1(password, BackupCrypto.utf8Encode(uuid), 10000, 32)
            try {
              const plain = await BackupCrypto.aesCbcDecrypt(key, this.readFileBytes(passEntry))
              const csv = BackupCrypto.utf8Decode(plain)
              const imported = await BackupManager.importPassCsv(csv)
              result = imported > 0 ? BackupManager.RESTORE_SUCCESS : BackupManager.RESTORE_SKIPPED
            } catch (error) {
              console.error(`pass.enc decrypt failed: ${(error as BusinessError).message}`)
              result = BackupManager.RESTORE_FAILED
            }
          }
        }
      }
      // data-for-older-versions.txt：导入不恢复
    } finally {
      try {
        fileIo.unlinkSync(zipPath)
      } catch (error) {
      }
      this.removeImportTree(outDir)
    }
    return result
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

  // icons.zip 还原：解压到临时目录，把文件复制到 filesDir/icon/，
  // 按派生文件名匹配收藏并回写图标路径。
  private async restoreIconsZip(iconsZipPath: string, context: Context): Promise<void> {
    const stamp = Date.now().toString()
    const tempZip = `${context.cacheDir}/icons_import_${stamp}.zip`
    const extractDir = `${context.cacheDir}/icons_import_${stamp}`
    const destDir = `${context.filesDir}/icon`
    try {
      fileIo.copyFileSync(iconsZipPath, tempZip)
      fileIo.mkdirSync(extractDir, true)
      await zlib.decompressFile(tempZip, extractDir)
      if (!fileIo.accessSync(destDir)) {
        fileIo.mkdirSync(destDir, true)
      }
      const db = BrowserDb.getInstance()
      const favs = await db.listHomeFavs()
      const entries = new Set<string>(fileIo.listFileSync(extractDir))
      for (const fav of favs) {
        const name = `${await this.iconBaseName(fav.url)}.png`
        if (!entries.has(name)) {
          continue
        }
        const srcPath = `${extractDir}/${name}`
        if (fileIo.statSync(srcPath).isFile()) {
          const destPath = `${destDir}/${name}`
          fileIo.copyFileSync(srcPath, destPath)
          await db.setHomeFavIconByUrl(fav.url, `file://${destPath}`)
        }
      }
    } finally {
      try {
        fileIo.unlinkSync(tempZip)
      } catch (error) {
      }
      this.removeImportTree(extractDir)
    }
  }

  // 使用同一个解码器处理跨段 UTF-8 字符，两个导入入口共用一次文件读取和解析。
  async importTextFile(uri: string, bookmarks: boolean, context: Context): Promise<number> {
    const file = await fileIo.open(uri, fileIo.OpenMode.READ_ONLY)
    const parts: string[] = []
    try {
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
      return this.importBookmarksHtml(parts.join(''), true)
    }
    await this.applyBackupJson(parts.join(''), context)
    return 0
  }

  private async importBookmarksHtml(html: string, standalone: boolean = false): Promise<number> {
    const tree = parseBookmarksHtml(html)
    if (tree.folders.length === 0 && tree.bookmarks.length === 0) {
      if (standalone) {
        throw new Error('No bookmarks in file')
      }
      return 0
    }
    await this.mergeParsedBookmarkTree(tree)
    return tree.bookmarks.length
  }

  // 合并时先按标题和父目录匹配已有文件夹。
  // 文件夹按 ID 更新，书签按 URL 合并；新目录登记 ID，时间由秒转为毫秒。
  private async mergeParsedBookmarkTree(tree: ParsedBookmarkTree): Promise<void> {
    const db = BrowserDb.getInstance()
    const existing = await db.listAllBookmarkFolders()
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
      idMap[pf.id] = await db.replaceBookmarkFolderById(rec)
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
      await db.replaceBookmarkByUrl(rec)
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
