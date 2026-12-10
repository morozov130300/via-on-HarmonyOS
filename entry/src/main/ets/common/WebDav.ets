import { http } from '@kit.NetworkKit'
import { util } from '@kit.ArkTS'
import { AppSettings } from './Settings'
import { BackupManager } from './Backup'
import { BackupSettings } from './BackupSettings'
import { BrowserDb } from './Database'
import { BookmarkRec } from './Types'
import { parseBookmarksHtml, remapForMerge } from './BookmarkHtml'
import { AppContextHolder } from './Reader'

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

  private authHeader(): string {
    const settings = AppSettings.getInstance()
    const helper = new util.Base64Helper()
    const raw = `${settings.webdavUser}:${settings.webdavPwd}`
    return `Basic ${helper.encodeToStringSync(new util.TextEncoder().encodeInto(raw))}`
  }

  private async request(method: http.RequestMethod, path: string, data?: string): Promise<string> {
    const client = http.createHttp()
    try {
      const header: Record<string, string> = { 'Authorization': this.authHeader() }
      if (data !== undefined) {
        header['Content-Type'] = 'text/plain; charset=utf-8'
      }
      const response = await client.request(path, {
        method: method,
        header: header,
        extraData: data,
        connectTimeout: 15000,
        readTimeout: 30000
      })
      if (response.responseCode < 200 || response.responseCode >= 300) {
        throw new Error(`webdav request failed: ${method} ${response.responseCode}`)
      }
      return typeof response.result === 'string' ? response.result : ''
    } finally {
      client.destroy()
    }
  }

  private async filePath(name: string): Promise<string> {
    const base = this.baseUrl()
    if (base === '') {
      throw new Error('webdav url empty')
    }
    const folder = `${base}/Via/`
    const options: http.HttpRequestOptions = {
      method: http.RequestMethod.GET,
      header: { 'Authorization': this.authHeader() },
      connectTimeout: 15000,
      readTimeout: 30000
    }
    const client = http.createHttp()
    try {
      const response = await client.request(folder, options)
      if (response.responseCode === 404) {
        const createOptions: http.HttpRequestOptions = {
          method: http.RequestMethod.POST,
          header: { 'Authorization': this.authHeader(), 'X-HTTP-Method-Override': 'MKCOL' },
          connectTimeout: 15000,
          readTimeout: 30000
        }
        await client.request(folder, createOptions)
      }
    } finally {
      client.destroy()
    }
    return `${folder}${name}`
  }

  async backup(): Promise<void> {
    const context = AppContextHolder.getContext()
    if (context === null) {
      throw new Error('application context unavailable')
    }
    const db = BrowserDb.getInstance()
    const folders = await db.listAllBookmarkFolders()
    const bookmarks = await db.listAllBookmarks()
    const bookmarkPath = await this.filePath('bookmarks.html')
    const settingsPath = await this.filePath('settings.txt')
    const favoritesPath = await this.filePath('favorites.txt')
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
    if (bookmarkText !== '') {
      await this.request(http.RequestMethod.PUT, bookmarkPath, bookmarkText)
    }
    await this.request(http.RequestMethod.PUT, favoritesPath, favoriteText)
    await this.request(http.RequestMethod.PUT, settingsPath, settingsText)
    const attachmentNames = Object.keys(attachmentTexts)
    for (let i = 0; i < attachmentNames.length; i++) {
      const name = attachmentNames[i]
      await this.request(http.RequestMethod.PUT, await this.filePath(name), attachmentTexts[name])
    }
  }

  async restore(): Promise<void> {
    const context = AppContextHolder.getContext()
    if (context === null) {
      throw new Error('application context unavailable')
    }
    const db = BrowserDb.getInstance()
    const bookmarkPath = await this.filePath('bookmarks.html')
    const settingsPath = await this.filePath('settings.txt')
    const favoritesPath = await this.filePath('favorites.txt')
    const bookmarkText = await this.request(http.RequestMethod.GET, bookmarkPath)
    if (bookmarkText.trim() !== '') {
      const tree = parseBookmarksHtml(bookmarkText)
      if (tree.folders.length > 0 || tree.bookmarks.length > 0) {
        const existing = await db.listAllBookmarkFolders()
        remapForMerge(tree, existing)
        for (let i = 0; i < tree.bookmarks.length; i++) {
          const bookmark = tree.bookmarks[i]
          const record = new BookmarkRec()
          record.title = bookmark.title
          record.url = bookmark.url
          record.created = bookmark.created * 1000
          record.updatedAt = bookmark.updatedAt * 1000
          record.ordering = bookmark.ordering
          record.id = -1
          await db.replaceBookmarkByUrl(record)
        }
      }
    }
    const favoriteText = await this.request(http.RequestMethod.GET, favoritesPath)
    const favoriteLines = favoriteText.split('\n')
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
    const settingsText = await this.request(http.RequestMethod.GET, settingsPath)
    await BackupSettings.applySettingsTxt(settingsText, (name: string): string | null => null,
      AppSettings.getInstance(), context)
  }
}
