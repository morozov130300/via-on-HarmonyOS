import { webview } from '@kit.ArkWeb'
import { fileIo } from '@kit.CoreFileKit'
import { emitter, BusinessError } from '@kit.BasicServicesKit'
import { DownloadEngine } from './DownloadEngine'
import { DownloadNotifier } from './DownloadNotifier'
import { BlobDownloader } from './BlobDownloader'
import { util } from '@kit.ArkTS'
import { TabItem } from './Types'
import { CrxDocument } from '../crx/CrxDocument'
import { CrxExtension } from '../crx/CrxExtension'
import { CrxStore } from '../crx/CrxStore'

// 下载前确认弹层（可编辑文件名 + 文件大小 + 取消/下载）
// 10003 已被 OPEN_DOWNLOADS_EVENT_ID 占用，取 10007（原 10003 冲突会串扰打开下载页）
export const DOWNLOAD_CONFIRM_EVENT_ID: number = 10007

interface PendingWebDownload {
  url: string
  fileName: string
  mime: string
}

interface DocumentTransfer {
  item: webview.WebDownloadItem
  extension: CrxExtension
  session: string
  path: string
  disposition: string
}

// WebDownloadItem 持有原始响应，Content-Disposition 由同一 Web 的 onDownloadStart 提供。
// 按来源 Web 关联这两次回调，显式下载没有主文档导航，不进入扩展。
export class DocumentDownloads {
  private navigation: string = ''
  private waiting?: DocumentTransfer
  private transfers: Map<string, DocumentTransfer> = new Map<string, DocumentTransfer>()

  navigating(url: string): void {
    this.navigation = url
  }

  bind(tab: TabItem, cache: string): void {
    const coordinator = DownloadCoordinator.getInstance()
    const delegate = new webview.WebDownloadDelegate()
    delegate.onBeforeDownload((item: webview.WebDownloadItem): void => {
      const url = item.getUrl()
      const main = !!this.navigation && (this.navigation === url || this.navigation === item.getOriginalUrl())
      this.navigation = ''
      const ext = !tab.incognito && !tab.isClosed() && main && /^https?:\/\//i.test(url) ?
        CrxStore.getInstance().mimeExtension(item.getMimeType().split(';')[0].trim().toLowerCase()) : undefined
      if (!ext || !cache || this.waiting) {
        coordinator.handleBefore(item)
        return
      }
      const transfer: DocumentTransfer = { item: item, extension: ext, session: ext.session,
        path: cache + '/crx-' + util.generateRandomUUID(false), disposition: '' }
      this.waiting = transfer
      setTimeout((): void => {
        if (this.waiting === transfer) {
          this.waiting = undefined
          coordinator.handleBefore(item)
        }
      }, 1000)
    })
    delegate.onDownloadFinish((item: webview.WebDownloadItem): void => this.finish(tab, item, true))
    delegate.onDownloadFailed((item: webview.WebDownloadItem): void => this.finish(tab, item, false))
    tab.controller.setDownloadDelegate(delegate)
  }

  received(event: OnDownloadStartEvent): void {
    const pending = this.waiting
    if (!pending || pending.item.getUrl() !== event.url) {
      return
    }
    this.waiting = undefined
    const disposition = event.contentDisposition.trim()
    if (!disposition || /^inline\s*(;|$)/i.test(disposition) || /^filename\*?\s*=/i.test(disposition)) {
      pending.disposition = disposition
      const guid = pending.item.getGuid()
      this.transfers.set(guid, pending)
      try {
        pending.item.start(pending.path)
        return
      } catch (_) {
        this.transfers.delete(guid)
      }
    }
    DownloadCoordinator.getInstance().handleBefore(pending.item)
  }

  private finish(tab: TabItem, item: webview.WebDownloadItem, success: boolean): void {
    const transfer = this.transfers.get(item.getGuid())
    if (!transfer) {
      return
    }
    this.transfers.delete(item.getGuid())
    const ext = transfer.extension
    const stream = new CrxDocument(ext.origin, item.getUrl(), item.getMimeType(), transfer.disposition,
      transfer.path, true)
    if (success && !tab.isClosed() && !tab.incognito && transfer.session === ext.session &&
      CrxStore.getInstance().openDocument(ext, ext.mimeHandler, stream)) {
      return
    }
    stream.release()
    if (!tab.isClosed()) {
      DownloadCoordinator.getInstance().handleBefore(item)
    }
  }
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

  private emitConfirm(data: Record<string, Object>): void {
    emitter.emit(
      { eventId: DOWNLOAD_CONFIRM_EVENT_ID },
      { data: data }
    )
  }

  // 暂存下载项并弹确认层，未确认不 start
  handleBefore(item: webview.WebDownloadItem): void {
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
}

interface PendingUrlDownload {
  id: number
  url: string
  referer: string
  ua: string
  fileName: string
  sourceTabId: number
}
