import { webview } from '@kit.ArkWeb'
import { fileIo } from '@kit.CoreFileKit'
import { emitter, BusinessError } from '@kit.BasicServicesKit'
import { BrowserDb } from './Database'
import { DownloadRec } from './Types'
import { DownloadEngine } from './DownloadEngine'
import { DownloadNotifier } from './DownloadNotifier'
import { BlobDownloader } from './BlobDownloader'

// 下载前确认弹层（可编辑文件名 + 文件大小 + 取消/下载）
// 10003 已被 OPEN_DOWNLOADS_EVENT_ID 占用，取 10007（原 10003 冲突会串扰打开下载页）
export const DOWNLOAD_CONFIRM_EVENT_ID: number = 10007

interface PendingWebDownload {
  url: string
  fileName: string
  mime: string
}

export class DownloadCoordinator {
  private linkUrl: string = ''
  private linkName: string = ''
  private linkTab: number = -1
  private linkExpires: number = 0

  rememberFilename(tabId: number, url: string, name: string): void {
    const file = name.trim()
    if (url === '' || url.length > 1048576 || !file || file === '.' || file === '..' ||
      /[\\/\x00-\x1f]/.test(file) || file === 'undefined' || file === 'null') {
      return
    }
    this.linkUrl = url
    this.linkName = file
    this.linkTab = tabId
    this.linkExpires = Date.now() + 60000
  }

  private hasLink(url: string): boolean {
    return url === this.linkUrl && Date.now() < this.linkExpires
  }
  private static instance: DownloadCoordinator | null = null
  private db: BrowserDb = BrowserDb.getInstance()
  private saveDir: string = ''
  // 确认前的暂存（弹层期间不启动下载）
  private pendingWeb: Map<string, PendingWebDownload> = new Map<string, PendingWebDownload>()
  private pendingUrls: Map<number, PendingUrlDownload> = new Map<number, PendingUrlDownload>()
  private appContext: Context | null = null

  static getInstance(): DownloadCoordinator {
    if (DownloadCoordinator.instance === null) {
      DownloadCoordinator.instance = new DownloadCoordinator()
    }
    return DownloadCoordinator.instance
  }

  register(context: Context): void {
    if (this.saveDir !== '') {
      return
    }
    this.appContext = context
    DownloadEngine.getInstance().init(context)
    DownloadNotifier.getInstance().init(context)
    this.saveDir = `${context.filesDir}/Download`
    try {
      if (!fileIo.accessSync(this.saveDir)) {
        fileIo.mkdirSync(this.saveDir)
      }
    } catch (error) {
      console.error('create download dir failed')
    }
    // 网页下载只转交元数据，自研引擎在确认后创建任务
    const delegate: webview.WebDownloadDelegate = new webview.WebDownloadDelegate()
    delegate.onBeforeDownload((downloadItem: webview.WebDownloadItem) => {
      this.handleBefore(downloadItem)
    })
    delegate.onDownloadUpdated((downloadItem: webview.WebDownloadItem) => {
      console.info(`web download updated: ${downloadItem.getGuid()} (handled by DownloadEngine)`)
    })
    delegate.onDownloadFinish((downloadItem: webview.WebDownloadItem) => {
      console.info(`web download finish: ${downloadItem.getGuid()} (handled by DownloadEngine)`)
    })
    delegate.onDownloadFailed((downloadItem: webview.WebDownloadItem) => {
      console.info(`web download failed: ${downloadItem.getGuid()} (handled by DownloadEngine)`)
    })
    webview.WebDownloadManager.setDownloadDelegate(delegate)
  }

  private fileNameFromUrl(url: string): string {
    const queryStart = url.indexOf('?')
    const base = queryStart >= 0 ? url.substring(0, queryStart) : url
    const slash = base.lastIndexOf('/')
    let name = slash >= 0 ? base.substring(slash + 1) : ''
    try {
      name = decodeURIComponent(name)
    } catch (error) {
    }
    name = name.replace(/[\\/:*?"<>|]/g, '_')
    if (name.length > 100) {
      name = name.substring(name.length - 100)
    }
    if (name === '') {
      return `download_${Date.now()}`
    }
    return name
  }

  private emitConfirm(data: Record<string, Object>): void {
    emitter.emit(
      { eventId: DOWNLOAD_CONFIRM_EVENT_ID },
      { data: data }
    )
  }

  // 暂存下载项并弹确认层，未确认不 start
  private handleBefore(item: webview.WebDownloadItem): void {
    if (this.saveDir === '') {
      return
    }
    const url = item.getUrl()
    const hasLink = this.hasLink(url)
    const fileName = hasLink ? this.linkName : item.getSuggestedFileName()
    if (url.startsWith('blob:')) {
      const owner = BlobDownloader.getInstance().sourceTab(url)
      const size = item.getTotalBytes()
      const mime = item.getMimeType()
      try {
        item.cancel()
      } catch (error) {
        console.error('cancel blob web item failed')
      }
      this.emitConfirm({
        'kind': 'blob',
        'guid': '',
        'url': url,
        'sourceTabId': owner >= 0 ? owner : (hasLink ? this.linkTab : -1),
        'fileName': fileName,
        'size': size,
        'mime': mime
      })
      return
    }
    const guid = item.getGuid()
    const size = item.getTotalBytes()
    const mime = item.getMimeType()
    try {
      item.cancel()
    } catch (error) {
      console.error('cancel arkweb download item failed')
    }
    this.pendingWeb.set(guid, {
      url: url,
      fileName: fileName,
      mime: mime
    })
    this.emitConfirm({
      'kind': 'web',
      'sourceTabId': hasLink ? this.linkTab : -1,
      'guid': guid,
      'url': url,
      'fileName': fileName,
      'size': size,
      'mime': mime
    })
  }

  // 确认层「下载」：不调用 item.start()，取 URL/文件名/Cookie 转交自研分块引擎（与下载链接同链路）
  confirmWebDownload(guid: string, fileName: string, referer: string = '', ua: string = ''): void {
    const pending = this.pendingWeb.get(guid)
    if (pending === undefined) {
      return
    }
    this.pendingWeb.delete(guid)
    const safeName = fileName.trim() !== '' ? fileName.trim() : pending.fileName
    // 注入 Web Cookie 保证登录态下载（WebCookieManager.fetchCookieSync，API 11+）
    let cookie = ''
    try {
      cookie = webview.WebCookieManager.fetchCookieSync(pending.url)
    } catch (error) {
      console.error('fetch cookie for download failed')
    }
    DownloadEngine.getInstance().createTask(pending.url, safeName, referer, ua, 1, cookie, pending.mime)
      .catch((error: BusinessError) => {
        console.error(`create download task failed: ${error.message}`)
      })
  }

  // 确认层「取消」：仅清除待定登记
  cancelPendingDownload(guid: string): void {
    this.pendingWeb.delete(guid)
  }

  // 上下文菜单「下载链接」同样走确认层；GM_download 透传脚本指定文件名
  // 文件名仅使用 GM 指定名；为空时由弹窗使用页面名称或 UUID 兜底。
  requestUrlDownload(url: string, referer: string, ua: string, name: string = '', sourceTabId: number = -1): void {
    // blob: 链接走页面分片读取确认层（不进 HTTP 引擎）
    if (url.startsWith('blob:')) {
      this.emitConfirm({
        'kind': 'blob',
        'guid': '',
        'url': url,
        'fileName': name.trim(),
        'size': 0,
        'sourceTabId': sourceTabId
      })
      return
    }
    const requestId = Date.now()
    const pending: PendingUrlDownload = {
      id: requestId,
      url: url,
      referer: referer,
      ua: ua,
      fileName: name.trim(),
      sourceTabId: sourceTabId
    }
    this.pendingUrls.set(requestId, pending)
    this.emitConfirm({
      'kind': 'url',
      'guid': String(requestId),
      'url': url,
      'fileName': pending.fileName,
      'size': 0,
      'sourceTabId': sourceTabId
    })
  }

  cancelPendingUrlDownload(guid: string): void {
    const requestId = Number(guid)
    if (!Number.isNaN(requestId)) {
      this.pendingUrls.delete(requestId)
    }
  }

  confirmUrlDownload(guid: string, fileName: string): void {
    const requestId = Number(guid)
    const pending = this.pendingUrls.get(requestId)
    if (pending === undefined || this.appContext === null) {
      return
    }
    this.pendingUrls.delete(requestId)
    const safeName = fileName.trim() !== '' ? fileName.trim() : pending.fileName
    // 自研分块引擎
    DownloadEngine.getInstance().createTask(pending.url, safeName, pending.referer, pending.ua)
      .catch((error: BusinessError) => {
        console.error(`create download task failed: ${error.message}`)
      })
  }

  // ===== 下载状态机：暂停/继续/取消/重新下载 =====
  // 网页内下载与下载链接统一走自研引擎（state>0）；state=0 旧记录无运行态

  pauseDownload(rec: DownloadRec): void {
    if (rec.state > 0) {
      DownloadEngine.getInstance().pauseById(rec.id).catch(() => {
      })
    }
  }

  resumeDownload(rec: DownloadRec): void {
    if (rec.state > 0) {
      DownloadEngine.getInstance().resumeById(rec.id).catch(() => {
      })
    }
  }

  cancelDownload(rec: DownloadRec): void {
    if (rec.state > 0) {
      // 引擎任务：停跑 + 清库 + 清分块 + 撤通知
      DownloadEngine.getInstance().pauseById(rec.id).then(() => {
        return this.db.deleteDownload(rec.id)
      }).then(() => {
        DownloadNotifier.getInstance().cancel(rec.id)
      }).catch(() => {
      })
    }
  }

  // 「重新下载」：清 ETag/探测标记，8 线程重下
  retryDownload(rec: DownloadRec): void {
    if (rec.state > 0) {
      DownloadEngine.getInstance().restartById(rec.id).catch(() => {
      })
      return
    }
    if (this.appContext === null) {
      return
    }
    const name = this.fileNameFromUrl(rec.url)
    DownloadEngine.getInstance().createTask(rec.url, name, '', '')
      .catch((error: BusinessError) => {
        console.error(`restart download failed: ${error.message}`)
      })
  }
}

interface PendingUrlDownload {
  id: number
  url: string
  referer: string
  ua: string
  fileName: string
  sourceTabId: number
}
