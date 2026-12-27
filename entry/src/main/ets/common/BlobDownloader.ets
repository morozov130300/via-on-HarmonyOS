import { fileIo } from '@kit.CoreFileKit'
import { util } from '@kit.ArkTS'
import { webview } from '@kit.ArkWeb'
import { emitter } from '@kit.BasicServicesKit'
import { common } from '@kit.AbilityKit'
import { BrowserDb } from './Database'
import { DownloadRec, DownloadStatus } from './Types'
import { ENGINE_STATE_COMPLETED } from './DownloadEngine'
import { DownloadNotifier } from './DownloadNotifier'
import { DownloadPaths } from './DownloadPaths'
import { inDocument } from './DocumentBridge'

// blob 下载分支：
// blob: 下载经页面 fetch→Blob→分片 FileReader(readAsDataURL)→window.uia 桥(action 120)回传，
// 宿主落缓存文件后并入下载管线（入库/通知/下载页）。错误反馈：
//   B01 无法在来源页面执行下载 / B02 无法获取 Blob 数据 / B03 Blob 数据读取失败 /
//   B04 Blob 数据传输超时 / B05 页面变化，Blob 下载已中断 / B06 Blob 缓存文件处理失败 /
//   B07 Blob 传输数据异常 / B00 Blob 下载失败，toast 格式「%1$s (B%2$02d)」
export const BLOB_TOAST_EVENT_ID: number = 10009

const CHUNK_SIZE: number = 1048576
const CHUNK_TIMEOUT_MS: number = 30000

interface BlobOwner {
  document: string
  top: boolean
}

interface BlobTransfer {
  document: string
  id: string
  url: string
  fileName: string
  tabId: number
  sourcePageUrl: string
  mime: string
  size: number
  received: number
  targetPath: string
  file: fileIo.File | null
  pendingChunks: Uint8Array[]
  pendingBytes: number
  lastChunkAt: number
  timerId: number
  finished: boolean
}

interface BlobBridgeMsg {
  action: number | string
  document?: string
  id: string
  phase: string
  size?: number
  mime?: string
  data?: string
  code?: number
}

export class BlobDownloader {
  private static instance: BlobDownloader | null = null
  private db: BrowserDb = BrowserDb.getInstance()
  private transfers: Map<string, BlobTransfer> = new Map<string, BlobTransfer>()
  private owners: Map<number, Map<string, BlobOwner>> = new Map<number, Map<string, BlobOwner>>()

  sourceTab(url: string): number {
    for (const entry of this.owners.entries()) {
      if (entry[1].has(url)) {
        return entry[0]
      }
    }
    return -1
  }

  trackUrl(tabId: number, document: string, top: boolean, url: string, remove: boolean): void {
    if (!url.startsWith('blob:')) {
      return
    }
    let entries = this.owners.get(tabId)
    if (entries === undefined) {
      if (remove) {
        return
      }
      entries = new Map<string, BlobOwner>()
      this.owners.set(tabId, entries)
    }
    if (!remove && !entries.has(url)) {
      entries.set(url, { document: document, top: top })
    } else if (remove && entries.get(url)?.document === document) {
      entries.delete(url)
    }
  }

  releaseDocument(tabId: number, document: string): void {
    const entries = this.owners.get(tabId)
    if (document === '') {
      this.owners.delete(tabId)
    } else if (entries !== undefined) {
      for (const pair of entries.entries()) {
        if (pair[1].document === document) {
          entries.delete(pair[0])
        }
      }
    }
    for (const transfer of Array.from(this.transfers.values())) {
      if (transfer.tabId === tabId && (document === '' || transfer.document === document)) {
        this.fail(transfer, 5)
      }
    }
  }
  private appContext: Context | null = null

  static getInstance(): BlobDownloader {
    if (BlobDownloader.instance === null) {
      BlobDownloader.instance = new BlobDownloader()
    }
    return BlobDownloader.instance
  }

  register(context: common.Context): void {
    if (this.appContext !== null) {
      return
    }
    this.appContext = context
    const dir = `${context.cacheDir}/blob`
    try {
      if (!fileIo.accessSync(dir)) {
        fileIo.mkdirSync(dir, true)
      }
    } catch (error) {
      console.error('create blob cache dir failed')
    }
  }

  hasTransferForTab(tabId: number): boolean {
    for (const t of this.transfers.values()) {
      if (t.tabId === tabId) {
        return true
      }
    }
    return false
  }

  // 页面加载结束：来源页变化即中断（页面变化检测）
  onPageEnd(tabId: number, newUrl: string): void {
    for (const t of Array.from(this.transfers.values())) {
      if (t.tabId === tabId && t.sourcePageUrl !== newUrl) {
        this.fail(t, 5)
      }
    }
  }

  // 确认层「下载」：在来源页注入分片读取脚本（fetch blob 须同源上下文）
  startTransfer(tabId: number, pageUrl: string, controller: webview.WebviewController,
    url: string, fileName: string): void {
    if (this.appContext === null) {
      return
    }
    const id = `blob_${Date.now()}_${Math.floor(Math.random() * 1000000)}`
    const owner = this.owners.get(tabId)?.get(url)
    this.transfers.set(id, {
      document: owner?.document ?? '',
      id: id,
      url: url,
      fileName: fileName,
      tabId: tabId,
      sourcePageUrl: pageUrl,
      mime: '',
      size: 0,
      received: 0,
      targetPath: '',
      file: null,
      pendingChunks: [],
      pendingBytes: 0,
      lastChunkAt: Date.now(),
      timerId: 0,
      finished: false
    })
    const t = this.transfers.get(id)
    if (t === undefined) {
      return
    }
    t.timerId = this.armTimeout(id)
    this.toastStart()
    try {
      const js = inDocument(t.document, blobTransferJs(id, url), owner?.top ?? true)
      controller.runJavaScript(js).then((result: string) => {
        if (result === 'false') {
          this.fail(t, 5)
        }
      }).catch(() => {
        this.fail(t, 1)
      })
    } catch (error) {
      this.fail(t, 1)
    }
  }

  private armTimeout(id: string): number {
    return setInterval((): void => {
      const t = this.transfers.get(id)
      if (t === undefined) {
        return
      }
      if (Date.now() - t.lastChunkAt > CHUNK_TIMEOUT_MS) {
        this.fail(t, 4)
      }
    }, 5000)
  }

  // TabWeb 桥 action 120 分发
  onPageMessage(tabId: number, msg: string): void {
    let parsed: BlobBridgeMsg
    try {
      parsed = JSON.parse(msg) as BlobBridgeMsg
    } catch (error) {
      return
    }
    if (parsed.action !== 120 && parsed.action !== 'blobDownload') {
      return
    }
    const t = this.transfers.get(parsed.id)
    if (t === undefined || t.finished || t.tabId !== tabId ||
      (t.document !== '' && parsed.document !== t.document)) {
      return
    }
    switch (parsed.phase) {
      case 'meta': {
        t.mime = typeof parsed.mime === 'string' && parsed.mime !== '' ? parsed.mime : 'application/octet-stream'
        t.size = typeof parsed.size === 'number' ? parsed.size : 0
        DownloadPaths.createTarget(t.fileName, `${this.appContext?.filesDir}/Download`).then((path: string) => {
          if (t.finished) {
            return
          }
          t.targetPath = path
          try {
            t.file = fileIo.openSync(DownloadPaths.filePath(path),
              fileIo.OpenMode.READ_WRITE | fileIo.OpenMode.CREATE | fileIo.OpenMode.TRUNC)
            for (let i = 0; i < t.pendingChunks.length; i++) {
              fileIo.writeSync(t.file.fd, t.pendingChunks[i].buffer, {
                offset: t.pendingBytes,
                length: t.pendingChunks[i].byteLength
              })
              t.pendingBytes += t.pendingChunks[i].byteLength
            }
            t.pendingChunks = []
          } catch (error) {
            this.fail(t, 6)
          }
        }).catch(() => {
          this.fail(t, 6)
        })
        break
      }
      case 'chunk': {
        t.lastChunkAt = Date.now()
        const data = typeof parsed.data === 'string' ? parsed.data : ''
        if (data === '') {
          this.fail(t, 7)
          return
        }
        let bytes: Uint8Array
        try {
          bytes = new util.Base64Helper().decodeSync(data)
        } catch (error) {
          this.fail(t, 7)
          return
        }
        try {
          if (t.file === null) {
            t.pendingChunks.push(bytes)
            t.pendingBytes += bytes.byteLength
          } else {
            const offset = t.received
            fileIo.writeSync(t.file.fd, bytes.buffer, {
              offset: offset,
              length: bytes.byteLength
            })
          }
        } catch (error) {
          this.fail(t, 6)
          return
        }
        t.received += bytes.byteLength
        break
      }
      case 'end': {
        this.complete(t)
        break
      }
      case 'error': {
        this.fail(t, typeof parsed.code === 'number' ? parsed.code : 2)
        break
      }
      default:
        break
    }
  }

  // 确认层「取消」：终止该页全部 blob 传输
  abortByTab(tabId: number): void {
    for (const t of Array.from(this.transfers.values())) {
      if (t.tabId === tabId) {
        this.fail(t, 0)
      }
    }
  }

  private cleanup(t: BlobTransfer): void {
    t.finished = true
    clearInterval(t.timerId)
    if (t.file !== null) {
      try {
        fileIo.closeSync(t.file)
      } catch (error) {
      }
      t.file = null
    }
    this.transfers.delete(t.id)
  }

  private fail(t: BlobTransfer, code: number): void {
    if (t.finished) {
      return
    }
    this.cleanup(t)
    try {
      if (t.targetPath !== '' && DownloadPaths.exists(t.targetPath)) {
        DownloadPaths.delete(t.targetPath)
      }
    } catch (error) {
    }
    this.toastError(code)
  }

  private complete(t: BlobTransfer): void {
    if (t.finished) {
      return
    }
    if (t.file !== null) {
      try {
        fileIo.closeSync(t.file)
      } catch (error) {
      }
      t.file = null
    }
    if (t.targetPath === '' || !DownloadPaths.exists(t.targetPath)) {
      this.fail(t, 6)
      return
    }
    this.cleanup(t)
    const rec = new DownloadRec()
    rec.url = t.url
    rec.path = t.targetPath
    rec.mime = t.mime
    rec.size = t.size > 0 ? t.size : t.received
    rec.received = rec.size
    rec.status = DownloadStatus.Completed
    rec.created = Date.now()
    rec.state = ENGINE_STATE_COMPLETED
    rec.updatedAt = Date.now()
    this.db.insertDownload(rec).then((id: number) => {
      rec.id = id
      DownloadNotifier.getInstance().notify(rec)
    }).catch(() => {
    })
  }

  // 开始传输 toast「处理 blob 数据中…」
  private toastStart(): void {
    this.emitToast('blob_processing', -1)
  }

  // 错误码 toast「%1$s (B%2$02d)」
  private toastError(code: number): void {
    this.emitToast('blob_err_failed', code)
  }

  private emitToast(fallbackKey: string, code: number): void {
    let key = fallbackKey
    if (code > 0) {
      switch (code) {
        case 1:
          key = 'blob_err_source_page'
          break
        case 2:
          key = 'blob_err_fetch'
          break
        case 3:
          key = 'blob_err_read'
          break
        case 4:
          key = 'blob_err_timeout'
          break
        case 5:
          key = 'blob_err_page_changed'
          break
        case 6:
          key = 'blob_err_cache'
          break
        case 7:
          key = 'blob_err_data'
          break
        default:
          key = 'blob_err_failed'
          break
      }
    }
    emitter.emit({ eventId: BLOB_TOAST_EVENT_ID }, { data: { 'key': key, 'code': code } })
  }
}

// blob_err_* 资源名 → 文案由 Index 在 UI 上下文解析（%1$s (B%2$02d)）
export function blobToastText(context: common.Context, key: string, code: number): string {
  let message = ''
  try {
    message = context.resourceManager.getStringByNameSync(key)
  } catch (error) {
    message = 'Blob'
  }
  return code >= 0 ? `${message} (B${String(code).padStart(2, '0')})` : message
}

// 注入脚本：fetch blob → FileReader 分片 dataURL
// → window.uia.postMessage(action 120: meta/chunk/end/error)，错误码对齐
function blobTransferJs(id: string, url: string): string {
  return '(function(){var T=' + JSON.stringify(id) + ',U=' + JSON.stringify(url) + ';' +
    'if(!window.__uiaBlob)window.__uiaBlob={};window.__uiaBlob[T]={stop:false};' +
    'var S=window.__uiaBlob[T];' +
    'function send(o){if(window.__uiaDocument)window.__uiaDocument.send("blobDownload",o);else window.uia.postMessage(JSON.stringify(o))}' +
    'fetch(U).then(function(r){return r.blob()}).then(function(b){' +
    'if(S.stop)return;' +
    'send({action:120,id:T,phase:"meta",size:b.size,mime:b.type||"application/octet-stream"});' +
    'var off=0;' +
    'function next(){' +
    'if(S.stop)return;' +
    'if(off>=b.size){send({action:120,id:T,phase:"end"});return;}' +
    'var sl=b.slice(off,Math.min(off+' + CHUNK_SIZE + ',b.size));' +
    'var fr=new FileReader();' +
    'fr.onloadend=function(){' +
    'if(S.stop)return;' +
    'var r=fr.result||"";var c=r.indexOf(",");' +
    'if(r.substring(0,5)!=="data:"||c<0){send({action:120,id:T,phase:"error",code:3});return;}' +
    'try{send({action:120,id:T,phase:"chunk",data:r.substring(c+1)})}catch(e){send({action:120,id:T,phase:"error",code:7});return;}' +
    'off+=sl.size;next();' +
    '};' +
    'fr.onerror=function(){S.stop=true;send({action:120,id:T,phase:"error",code:3});};' +
    'fr.readAsDataURL(sl);' +
    '}' +
    'next();' +
    '}).catch(function(){send({action:120,id:T,phase:"error",code:2})});' +
    '})();'
}
