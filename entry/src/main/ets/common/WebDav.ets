import { http } from '@kit.NetworkKit'
import { util } from '@kit.ArkTS'
import { cryptoFramework } from '@kit.CryptoArchitectureKit'
import { AppSettings } from './Settings'
import { BackupManager } from './Backup'
import { BackupSettings } from './BackupSettings'
import { BrowserDb } from './Database'
import { parseBookmarksHtml } from './BookmarkHtml'
import { AppContextHolder } from './Reader'

interface WebDavRemoteStat {
  path: string
  modified: number
}

interface WebDavDigestChallenge {
  realm: string
  nonce: string
  qop: string
  algorithm: string
  opaque: string
}

export class WebDavClient {
  private static instance: WebDavClient | null = null

  static getInstance(): WebDavClient {
    if (WebDavClient.instance === null) {
      WebDavClient.instance = new WebDavClient()
    }
    return WebDavClient.instance
  }

  private baseUrl(): string {
    let base = AppSettings.getInstance().webdavUrl.trim()
    while (base.endsWith('/')) {
      base = base.substring(0, base.length - 1)
    }
    return base
  }

  private basePath(): string {
    let path = AppSettings.getInstance().webdavPath.trim()
    if (path === '') {
      path = '/Via'
    }
    while (path.startsWith('/')) {
      path = path.substring(1)
    }
    while (path.endsWith('/')) {
      path = path.substring(0, path.length - 1)
    }
    return path
  }

  private authHeader(): string {
    const settings = AppSettings.getInstance()
    const helper = new util.Base64Helper()
    const raw = `${settings.webdavUser}:${settings.webdavPwd}`
    return `Basic ${helper.encodeToStringSync(new util.TextEncoder().encodeInto(raw))}`
  }

  private async request(path: string, method: http.RequestMethod, data?: string,
    customMethod?: string, extraHeaders?: Record<string, string>): Promise<http.HttpResponse> {
    const client = http.createHttp()
    try {
      const settings = AppSettings.getInstance()
      const header: Record<string, string> = { 'Depth': '0' }
      if (!settings.webdavDigestAuth) {
        header['Authorization'] = this.authHeader()
      }
      if (extraHeaders !== undefined) {
        const names = Object.keys(extraHeaders)
        for (let i = 0; i < names.length; i++) {
          const name = names[i]
          header[name] = extraHeaders[name]
        }
      }
      if (data !== undefined && header['Content-Type'] === undefined) {
        header['Content-Type'] = 'text/xml; charset=utf-8'
      }
      const options: http.HttpRequestOptions = {
        method: method,
        header: header,
        extraData: data,
        expectDataType: http.HttpDataType.STRING,
        connectTimeout: 15000,
        readTimeout: 30000
      }
      if (customMethod !== undefined) {
        options.customMethod = customMethod
      }
      return await client.request(path, options)
    } finally {
      client.destroy()
    }
  }

  private remoteUrl(path: string): string {
    const base = this.baseUrl()
    if (base === '') {
      throw new Error('webdav url empty')
    }
    let normalized = path
    while (normalized.startsWith('/')) {
      normalized = normalized.substring(1)
    }
    let root = this.basePath()
    if (root !== '') {
      root += '/'
    }
    return `${base}/${root}${normalized}`
  }

  private async digestHex(value: string): Promise<string> {
    const md = cryptoFramework.createMd('MD5')
    const bytes = new util.TextEncoder().encodeInto(value)
    await md.update({ data: bytes })
    const result = await md.digest()
    let hex = ''
    for (let i = 0; i < result.data.length; i++) {
      const part = result.data[i].toString(16)
      hex += part.length === 1 ? `0${part}` : part
    }
    return hex
  }

  private parseDigestChallenge(challenge: string): WebDavDigestChallenge {
    const realmMatch = challenge.match(new RegExp('realm="([^"]*)"', 'i'))
    const nonceMatch = challenge.match(new RegExp('nonce="([^"]*)"', 'i'))
    const qopMatch = challenge.match(new RegExp('qop="([^"]*)"', 'i'))
    const algorithmMatch = challenge.match(new RegExp('algorithm=([^,\\s]+)', 'i'))
    const opaqueMatch = challenge.match(new RegExp('opaque="([^"]*)"', 'i'))
    if (realmMatch === null || nonceMatch === null) {
      throw new Error('webdav digest challenge invalid')
    }
    const parsed: WebDavDigestChallenge = {
      realm: realmMatch[1],
      nonce: nonceMatch[1],
      qop: qopMatch === null ? '' : qopMatch[1].split(',').map((item: string): string => item.trim()).filter((item: string): boolean => item === 'auth')[0] ?? '',
      algorithm: algorithmMatch === null ? 'MD5' : algorithmMatch[1].replace(/"/g, ''),
      opaque: opaqueMatch === null ? '' : opaqueMatch[1]
    }
    return parsed
  }

  private async digestAuthorization(path: string, method: string, challenge: string): Promise<string> {
    const parsed = this.parseDigestChallenge(challenge)
    const settings = AppSettings.getInstance()
    const realm = parsed.realm
    const nonce = parsed.nonce
    const qop = parsed.qop
    if (parsed.algorithm.toLowerCase() !== 'md5' && parsed.algorithm.toLowerCase() !== 'md5-sess') {
      throw new Error(`unsupported webdav digest algorithm: ${parsed.algorithm}`)
    }
    if (qop === '' && challenge.includes('qop=')) {
      throw new Error('unsupported webdav digest quality of protection')
    }
    const uriStart = path.indexOf('/', path.indexOf('://') + 3)
    const uri = uriStart < 0 ? '/' : path.substring(uriStart)
    const cnonce = `${Date.now().toString(16)}${Math.floor(Math.random() * 0x7fffffff).toString(16)}`
    const nc = '00000001'
    let ha1 = await this.digestHex(`${settings.webdavUser}:${realm}:${settings.webdavPwd}`)
    if (parsed.algorithm.toLowerCase() === 'md5-sess') {
      ha1 = await this.digestHex(`${ha1}:${nonce}:${cnonce}`)
    }
    const ha2 = await this.digestHex(`${method}:${uri}`)
    const response = qop === ''
      ? await this.digestHex(`${ha1}:${nonce}:${ha2}`)
      : await this.digestHex(`${ha1}:${nonce}:${nc}:${cnonce}:${qop}:${ha2}`)
    const qopPart = qop === '' ? '' : `, qop=${qop}, nc=${nc}, cnonce="${cnonce}"`
    const algorithmPart = `, algorithm=${parsed.algorithm}`
    const opaquePart = parsed.opaque === '' ? '' : `, opaque="${parsed.opaque}"`
    return `Digest username="${settings.webdavUser}", realm="${realm}", nonce="${nonce}", uri="${uri}", response="${response}"${algorithmPart}${qopPart}${opaquePart}`
  }

  private async authenticatedRequest(path: string, method: http.RequestMethod, data?: string,
    customMethod?: string, extraHeaders?: Record<string, string>): Promise<http.HttpResponse> {
    const settings = AppSettings.getInstance()
    const response = await this.request(path, method, data, customMethod, extraHeaders)
    if (!settings.webdavDigestAuth || response.responseCode !== 401) {
      return response
    }
    const challenge = this.readDigestChallenge(response.header)
    if (typeof challenge !== 'string' || !challenge.toLowerCase().startsWith('digest')) {
      throw new Error('webdav digest challenge missing')
    }
    const actualMethod = customMethod === undefined ? method.toString() : customMethod
    const headers: Record<string, string> = { 'Authorization': await this.digestAuthorization(path, actualMethod, challenge) }
    if (extraHeaders !== undefined) {
      const names = Object.keys(extraHeaders)
      for (let i = 0; i < names.length; i++) {
        headers[names[i]] = extraHeaders[names[i]]
      }
    }
    const retried = await this.request(path, method, data, customMethod, headers)
    if (retried.responseCode === 401) {
      throw new Error('webdav digest authentication rejected')
    }
    return retried
  }

  private readDigestChallenge(header: Object): string {
    const text = JSON.stringify(header)
    const keyMatch = text.match(new RegExp('"([^"\\\\]*(?:www-authenticate)[^"\\\\]*)"\\s*:', 'i'))
    if (keyMatch === null) {
      return ''
    }
    const valueStart = text.indexOf(':', keyMatch.index ?? 0) + 1
    const valueText = text.substring(valueStart).trimStart()
    const valueMatch = valueText.match(new RegExp('^"((?:\\\\.|[^"\\\\])*)"'))
    return valueMatch === null ? '' : JSON.parse(`"${valueMatch[1]}"`) as string
  }

  private async ensureDirectory(): Promise<void> {
    const root = this.remoteUrl('')
    const rootStat = await this.authenticatedRequest(root, http.RequestMethod.GET, undefined, 'PROPFIND')
    if (rootStat.responseCode === 207 || rootStat.responseCode === 200 || rootStat.responseCode === 405) {
      return
    }
    if (rootStat.responseCode !== 404) {
      throw new Error(`webdav directory check failed: ${rootStat.responseCode}`)
    }
    const created = await this.authenticatedRequest(root, http.RequestMethod.GET, undefined, 'MKCOL')
    if (created.responseCode < 200 || created.responseCode >= 300) {
      throw new Error(`webdav directory creation failed: ${created.responseCode}`)
    }
  }

  private async listRemote(path: string): Promise<WebDavRemoteStat[]> {
    const body = '<?xml version="1.0" encoding="utf-8"?><d:propfind xmlns:d="DAV:"><d:prop><d:getlastmodified/><d:resourcetype/></d:prop></d:propfind>'
    const response = await this.authenticatedRequest(path, http.RequestMethod.GET, body, 'PROPFIND', { 'Depth': '1' })
    if (response.responseCode !== 207 && response.responseCode !== 200) {
      if (response.responseCode === 404) {
        return []
      }
      throw new Error(`webdav list failed: ${response.responseCode}`)
    }
    const xml = typeof response.result === 'string' ? response.result : ''
    const results: WebDavRemoteStat[] = []
    const responseBlocks = xml.match(new RegExp('<(?:[A-Za-z0-9_]+:)?response[\\s\\S]*?<\\/(?:[A-Za-z0-9_]+:)?response>', 'gi')) ?? []
    for (let i = 0; i < responseBlocks.length; i++) {
      const block = responseBlocks[i]
      const hrefMatch = block.match(new RegExp('<(?:[A-Za-z0-9_]+:)?href[^>]*>([\\s\\S]*?)<\\/(?:[A-Za-z0-9_]+:)?href>', 'i'))
      const modifiedMatch = block.match(new RegExp('<(?:[A-Za-z0-9_]+:)?getlastmodified[^>]*>([\\s\\S]*?)<\\/(?:[A-Za-z0-9_]+:)?getlastmodified>', 'i'))
      if (hrefMatch === null) {
        continue
      }
      const href = decodeURIComponent(hrefMatch[1].replace(/&amp;/g, '&'))
      const filename = href.substring(href.lastIndexOf('/') + 1)
      const modified = modifiedMatch === null ? 0 : Date.parse(modifiedMatch[1])
      results.push({ path: filename, modified: Number.isNaN(modified) ? 0 : modified })
    }
    return results
  }

  private async remoteModified(path: string): Promise<number> {
    const parent = path.substring(0, path.lastIndexOf('/') + 1)
    const file = path.substring(path.lastIndexOf('/') + 1)
    const entries = await this.listRemote(parent)
    for (let i = 0; i < entries.length; i++) {
      if (entries[i].path === file) {
        return entries[i].modified
      }
    }
    return 0
  }

  private async upload(path: string, body: string, mime: string, force: boolean,
    lastPushedAt: number): Promise<void> {
    const remoteTime = await this.remoteModified(path)
    if (!force && remoteTime > lastPushedAt) {
      throw new Error(`webdav remote newer: ${path}`)
    }
    const response = await this.authenticatedRequest(path, http.RequestMethod.PUT, body, 'PUT', {
      'Content-Type': `${mime}; charset=utf-8`
    })
    if (response.responseCode < 200 || response.responseCode >= 300) {
      throw new Error(`webdav upload failed: ${response.responseCode}`)
    }
    const settings = AppSettings.getInstance()
    const syncState = settings.readWebDavSyncState()
    settings.writeWebDavSyncState(
      path.endsWith('/bookmarks.html') ? Date.now() : syncState['bookmarks'],
      path.endsWith('/favorites.txt') ? Date.now() : syncState['favorites'],
      path.endsWith('/settings.txt') ? Date.now() : syncState['settings'])
  }

  private async download(path: string): Promise<string> {
    const response = await this.authenticatedRequest(path, http.RequestMethod.GET, undefined, 'GET')
    if (response.responseCode < 200 || response.responseCode >= 300) {
      throw new Error(`webdav download failed: ${response.responseCode}`)
    }
    return typeof response.result === 'string' ? response.result : ''
  }

  async backup(): Promise<void> {
    const context = AppContextHolder.getContext()
    if (context === null) {
      throw new Error('application context unavailable')
    }
    const db = BrowserDb.getInstance()
    await this.ensureDirectory()
    const folders = await db.listAllBookmarkFolders()
    const bookmarks = await db.listAllBookmarks()
    const bookmarkPath = this.remoteUrl('bookmarks.html')
    const settingsPath = this.remoteUrl('settings.txt')
    const favoritesPath = this.remoteUrl('favorites.txt')
    const bookmarkText = bookmarks.length > 0 || folders.length > 0
      ? await BackupManager.getInstance().listBookmarksForExport() : ''
    const favorites = await db.listHomeFavs()
    let favoriteText = ''
    for (let i = 0; i < favorites.length; i++) {
      const item = favorites[i]
      const record: Record<string, Object> = { 'title': item.title, 'url': item.url, 'order': item.position }
      favoriteText += `${JSON.stringify(record)}\n`
    }
    const attachmentTexts: Record<string, string> = {}
    const settingsText = await BackupSettings.buildSettingsTxt(AppSettings.getInstance(), context,
      (name: string, content: string): void => {
        attachmentTexts[name] = content
      })
    const syncState = AppSettings.getInstance().readWebDavSyncState()
    if (bookmarkText !== '') {
      await this.upload(bookmarkPath, bookmarkText, 'text/html', true, syncState['bookmarks'])
    }
    await this.upload(favoritesPath, favoriteText, 'text/html', true, syncState['favorites'])
    await this.upload(settingsPath, settingsText, 'text/plain', true, syncState['settings'])
    const attachmentNames = Object.keys(attachmentTexts)
    for (let i = 0; i < attachmentNames.length; i++) {
      const name = attachmentNames[i]
      await this.upload(this.remoteUrl(name), attachmentTexts[name], 'text/plain', true, 0)
    }
  }

  async restore(): Promise<void> {
    const context = AppContextHolder.getContext()
    if (context === null) {
      throw new Error('application context unavailable')
    }
    const db = BrowserDb.getInstance()
    await this.ensureDirectory()
    const bookmarkPath = this.remoteUrl('bookmarks.html')
    const settingsPath = this.remoteUrl('settings.txt')
    const favoritesPath = this.remoteUrl('favorites.txt')
    const bookmarkText = await this.downloadIfExists(bookmarkPath)
    if (bookmarkText !== null && bookmarkText.trim() !== '') {
      const tree = parseBookmarksHtml(bookmarkText)
      if (tree.folders.length > 0 || tree.bookmarks.length > 0) {
        await BackupManager.getInstance().importBookmarksHtml(bookmarkText)
      }
    }
    const favoriteText = await this.downloadIfExists(favoritesPath)
    const favoriteLines = favoriteText === null ? [] : favoriteText.split('\n')
    for (let i = 0; i < favoriteLines.length; i++) {
      const line = favoriteLines[i].trim()
      if (line === '') {
        continue
      }
      try {
        const record = JSON.parse(line) as Record<string, Object>
        const title = record['title']
        const url = record['url']
        const order = record['order']
        if (typeof title === 'string' && typeof url === 'string' && typeof order === 'number') {
          await db.replaceHomeFavByUrl(title, url, order)
        }
      } catch (error) {
        continue
      }
    }
    const settingsText = await this.downloadIfExists(settingsPath)
    const attachments: Record<string, string> = {}
    const names = await this.listRemote(this.remoteUrl(''))
    for (let i = 0; i < names.length; i++) {
      const name = names[i].path
      if (name.startsWith('script-') || name.startsWith('filters-')) {
        attachments[name] = await this.download(this.remoteUrl(name))
      }
    }
    if (settingsText !== null) {
      await BackupSettings.applySettingsTxt(settingsText, (name: string): string | null => {
      const content = attachments[name]
      return content === undefined ? null : content
      }, AppSettings.getInstance(), context)
    }
  }

  private async downloadIfExists(path: string): Promise<string | null> {
    try {
      return await this.download(path)
    } catch (error) {
      if (error instanceof Error && error.message.indexOf('404') >= 0) {
        return null
      }
      throw new Error(error instanceof Error ? error.message : 'webdav download failed')
    }
  }
}
