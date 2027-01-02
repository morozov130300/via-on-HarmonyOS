import { fileIo } from '@kit.CoreFileKit'
import { util } from '@kit.ArkTS'
import { webview, WebNetErrorList } from '@kit.ArkWeb'
import { CrxArchive, readCrxFile, requireCrx } from './CrxArchive'
import { CrxBridge } from './CrxBridge'
import { CrxExtension, CrxPreferences, RegisteredScript } from './CrxExtension'
import { buildCrxInjection } from './CrxScripts'
import { AppSettings } from '../common/Settings'
import { BackupCrypto } from '../common/BackupCrypto'
import { TabStack, TabStore } from '../common/TabStore'
import { CrxDocument } from './CrxDocument'
import { decodedName, fileUriPath } from '../common/FileName'

const MIME: Record<string, string> = {
  'html': 'text/html', 'htm': 'text/html', 'js': 'application/javascript', 'mjs': 'application/javascript',
  'css': 'text/css', 'json': 'application/json', 'svg': 'image/svg+xml', 'png': 'image/png', 'jpg': 'image/jpeg',
  'jpeg': 'image/jpeg', 'gif': 'image/gif', 'ico': 'image/x-icon', 'webp': 'image/webp', 'avif': 'image/avif',
  'woff': 'font/woff', 'woff2': 'font/woff2', 'ttf': 'font/ttf', 'wasm': 'application/wasm', 'txt': 'text/plain'
}

function writeAtomic(path: string, data: ArrayBuffer): void {
  const tmp = path + '.tmp'
  try {
    const file = fileIo.openSync(tmp, fileIo.OpenMode.WRITE_ONLY | fileIo.OpenMode.CREATE | fileIo.OpenMode.TRUNC)
    try {
      requireCrx(fileIo.writeSync(file.fd, data) === data.byteLength)
      fileIo.fsyncSync(file.fd)
    } finally {
      fileIo.closeSync(file)
    }
    fileIo.renameSync(tmp, path)
  } finally {
    if (fileIo.accessSync(tmp)) {
      fileIo.unlinkSync(tmp)
    }
  }
}

const USER_AREA = 'registered'
const LEGACY_AREA = 'legacy'
const PERSISTENT_AREAS: string[] = ['local', 'sync']

function storagePath(dir: string, id: string, area: string): string {
  if (area === 'local') {
    return dir + id + '.json'
  }
  // 旧版的三个非 local 区域共用一个文件。新写入不覆盖旧文件。
  return dir + id + (area === LEGACY_AREA ? '.sync.json' : '.storage.' + area + '.json')
}

function legacyArea(text: string): string {
  const value = JSON.parse(text) as CrxPreferences
  if (Array.isArray(value)) {
    return USER_AREA
  }
  if (value && Object.keys(value).length === 8 && typeof value.privateMode === 'boolean' &&
    typeof value.files === 'boolean' && typeof value.users === 'boolean' && typeof value.pinned === 'boolean' &&
    typeof value.errors === 'boolean' && [0, 1, 2].includes(value.mode) &&
    Array.isArray(value.sites) && Array.isArray(value.grants)) {
    return 'preferences'
  }
  return 'sync'
}

function resourcePolicy(ext?: CrxExtension, path: string = '', owned: boolean = false, tab: boolean = false): string {
  const restrictions = "object-src 'none'; worker-src 'none'; form-action 'none'; base-uri 'none'"
  if (ext && ext.sandboxPages.has(path)) {
    // 沙箱不继承宿主源，只允许加载同一扩展包的脚本和资源。
    return "sandbox allow-scripts; default-src 'none'; frame-src 'none'; script-src " + ext.origin +
      " 'wasm-unsafe-eval'; connect-src " + ext.origin + "; img-src " + ext.origin +
      " data:; style-src " + ext.origin + " 'unsafe-inline'; " + restrictions
  }
  if (tab && ext && owned) {
    const wasm = ext.wasm ? " 'wasm-unsafe-eval'" : ''
    return "default-src 'self'; script-src 'self'" + wasm + "; worker-src 'self'; frame-src 'self'; " +
      "style-src 'self' 'unsafe-inline'; img-src 'self' data: blob:; connect-src 'self' blob:; " +
      "object-src 'self'; form-action 'none'; base-uri 'self'"
  }
  const frames = owned && ext ? ext.frameSources : "'none'"
  return "default-src 'self'; style-src 'self' 'unsafe-inline'; img-src 'self' data: blob:; frame-src " +
    frames + '; ' + restrictions
}

export function crxResponse(data?: Uint8Array, mime: string = 'text/plain',
  policy: string = resourcePolicy(), isolated: boolean = false): WebResourceResponse {
  const response = new WebResourceResponse()
  response.setResponseCode(data ? 200 : 403)
  response.setReasonMessage(data ? 'OK' : 'Forbidden')
  response.setResponseMimeType(mime)
  response.setResponseEncoding('utf-8')
  const headers: Header[] = [
    { headerKey: 'Cache-Control', headerValue: 'no-store' },
    { headerKey: 'Content-Type', headerValue: mime },
    { headerKey: 'X-Content-Type-Options', headerValue: 'nosniff' },
    { headerKey: 'Access-Control-Allow-Origin', headerValue: '*' },
    { headerKey: 'Content-Security-Policy', headerValue: policy }
  ]
  if (isolated) {
    headers.push({ headerKey: 'Cross-Origin-Opener-Policy', headerValue: 'same-origin' })
    headers.push({ headerKey: 'Cross-Origin-Embedder-Policy', headerValue: 'require-corp' })
    headers.push({ headerKey: 'Cross-Origin-Resource-Policy', headerValue: 'same-origin' })
  }
  response.setResponseHeader(headers)
  if (data) {
    response.setResponseData(data.buffer.slice(data.byteOffset, data.byteOffset + data.byteLength) as ArrayBuffer)
  } else {
    response.setResponseData('')
  }
  return response
}

@ObservedV2
export class CrxStore {
  private static shared: CrxStore | null = null
  @Trace items: CrxExtension[] = []
  @Trace loading: boolean = false
  @Trace failed: number = 0
  private directory: string = ''
  private generation: number = 0
  private pending: Promise<void> | null = null
  private bridge: CrxBridge = new CrxBridge()
  private workers?: webview.WebSchemeHandler

  bindWorkers(): void {
    if (this.workers) {
      return
    }
    const handler = new webview.WebSchemeHandler()
    handler.onRequestStart((request: webview.WebSchemeHandlerRequest, sink: webview.WebResourceHandler): boolean => {
      const url = request.getRequestUrl()
      if (!/^https:\/\/[a-p]{32}\.uia-crx\.invalid\//.test(url)) {
        return false
      }
      const ext = this.items.find((item: CrxExtension): boolean => item.enabled && url.startsWith(item.origin))
      // 子 Worker 由内核的独立网络通道加载，只放行同源 Worker 引用的包内脚本。
      if (!ext || request.getRequestResourceType() !== webview.WebResourceType.WORKER ||
        !request.getReferrer().startsWith(ext.origin) || !/\.m?js$/i.test(ext.resourcePath(url))) {
        return false
      }
      const resource = this.resource(url, ext.id, '', true)
      const reply = new webview.WebSchemeHandlerResponse()
      reply.setStatus(resource.getResponseCode())
      reply.setStatusText(resource.getReasonMessage())
      reply.setNetErrorCode(WebNetErrorList.NET_OK)
      reply.setMimeType(resource.getResponseMimeType())
      for (const header of resource.getResponseHeader()) {
        reply.setHeaderByName(header.headerKey, header.headerValue, true)
      }
      try {
        sink.didReceiveResponse(reply)
        const data = resource.getResponseDataEx()
        if (data instanceof ArrayBuffer) {
          sink.didReceiveResponseBody(data)
        }
        sink.didFinish()
      } catch (_) {
        console.warn('Extension worker request ended')
      }
      return true
    })
    webview.WebviewController.setServiceWorkerWebSchemeHandler('https', handler)
    this.workers = handler
  }

  static getInstance(): CrxStore {
    if (CrxStore.shared === null) {
      CrxStore.shared = new CrxStore()
    }
    return CrxStore.shared
  }

  private active(): boolean {
    return this.directory !== '' && AppSettings.getInstance().crxEnabled
  }

  selectSaveTarget(controller: webview.WebviewController, uri: string): void {
    this.bridge.selectSaveTarget(controller, uri)
  }

  mimeExtension(mime: string): CrxExtension | undefined {
    if (!this.active() || TabStore.getInstance().sessionIncognito) {
      return undefined
    }
    return this.items.find((ext: CrxExtension): boolean => ext.enabled && ext.mimeTypes.has(mime) &&
      ext.isPage(ext.origin + ext.mimeHandler))
  }

  openDocument(ext: CrxExtension, handler: string, stream: CrxDocument): boolean {
    const tabs = TabStore.getInstance()
    const url = ext.origin + handler
    return this.active() && ext.enabled && this.get(ext.id) === ext && ext.isPage(url) &&
      !tabs.sessionIncognito && !tabs.current().incognito && tabs.newTabAt(url, false, ext.session, stream)
  }

  openLocalFile(uri: string): boolean {
    if (!this.active() || !uri.startsWith('file://')) {
      return false
    }
    const name = decodedName(uri)
    const suffix = name.slice(name.lastIndexOf('.')).toLowerCase()
    for (const ext of this.items) {
      const handler = ext.fileHandlers.get(suffix)
      if (ext.enabled && ext.prefs.files && handler) {
        const stream = new CrxDocument(ext.origin, 'file:///' + encodeURIComponent(name), handler.mime,
          'inline; filename="' + name.replace(/["\r\n]/g, '_') + '"', uri.startsWith('file:///') ? fileUriPath(uri) : uri, false)
        return this.openDocument(ext, handler.action, stream)
      }
    }
    return false
  }

  configure(context: Context, enabled: boolean): Promise<void> {
    TabStack.onRemoved = enabled ? (id: number): void => this.bridge.removed(id) : undefined
    if (!enabled) {
      this.generation++
      this.items.forEach((ext: CrxExtension): void => { ext.storageAreas.delete('session') })
      this.bridge.disconnect()
      this.items = []
      this.directory = ''
      this.pending = null
      this.loading = false
      return Promise.resolve()
    }
    if (!this.pending) {
      this.directory = context.filesDir + '/crx/'
      this.pending = this.restore(++this.generation)
    }
    return this.pending
  }

  private async restore(generation: number): Promise<void> {
    this.loading = true
    this.failed = 0
    const dir = this.directory
    const loaded: CrxExtension[] = []
    try {
      if (!fileIo.accessSync(dir)) {
        fileIo.mkdirSync(dir, true)
      }
      for (const name of fileIo.listFileSync(dir)) {
        if (!/^[a-p]{32}\.crx(\.off)?$/.test(name)) {
          continue
        }
        try {
          const ext = new CrxExtension(await CrxArchive.open(await readCrxFile(dir + name)))
          if (generation !== this.generation) {
            return
          }
          requireCrx(name.startsWith(ext.id) && !loaded.some((item: CrxExtension): boolean => item.id === ext.id))
          ext.enabled = !name.endsWith('.off')
          this.prepare(ext, loaded)
          loaded.push(ext)
        } catch (_) {
          if (generation !== this.generation) {
            return
          }
          this.failed++
        }
      }
      this.items = loaded
    } catch (_) {
      this.failed++
    } finally {
      if (generation === this.generation) {
        this.loading = false
      }
    }
  }

  private prepare(ext: CrxExtension, others: CrxExtension[]): void {
    let size = ext.archive.size
    for (const other of others) {
      if (other.id !== ext.id) {
        size += other.archive.size
      }
    }
    requireCrx(size <= 96 * 1024 * 1024, 'size')
    const legacy = storagePath(this.directory, ext.id, LEGACY_AREA)
    const oldText = fileIo.accessSync(legacy) ? fileIo.readTextSync(legacy) : ''
    const oldArea = oldText ? legacyArea(oldText) : ''
    const readArea = (area: string): string => {
      const path = storagePath(this.directory, ext.id, area)
      return fileIo.accessSync(path) ? fileIo.readTextSync(path) : area === oldArea ? oldText : ''
    }
    const config = readArea('preferences')
    if (config) {
      ext.prefs = JSON.parse(config) as CrxPreferences
    }
    const scripts = readArea(USER_AREA)
    if (scripts) {
      ext.registered = JSON.parse(scripts) as RegisteredScript[]
    }
    this.applyPermissions(ext)
    if (ext.storage) {
      for (const area of PERSISTENT_AREAS) {
        const storage = readArea(area)
        if (storage) {
          ext.storageAreas.set(area, storage)
        }
      }
    }
    ext.injection = ext.enabled ? buildCrxInjection(ext) : ''
  }

  private applyPermissions(ext: CrxExtension): void {
    const permissions = ext.permissions()
    ext.storage = permissions.includes('storage')
    ext.alarms = permissions.includes('alarms')
    ext.activeTab = permissions.includes('activeTab')
    ext.scripting = ext.activeTab && (permissions.includes('scripting') || ext.manifest.manifest_version === 2)
  }

  configureExtension(ext: CrxExtension, update: (prefs: CrxPreferences) => void): void {
    requireCrx(this.active() && this.get(ext.id) === ext)
    const prefs = JSON.parse(JSON.stringify(ext.prefs)) as CrxPreferences
    update(prefs)
    writeAtomic(storagePath(this.directory, ext.id, 'preferences'),
      BackupCrypto.utf8Encode(JSON.stringify(prefs)).buffer as ArrayBuffer)
    const restart = prefs.users !== ext.prefs.users || prefs.mode !== ext.prefs.mode ||
      prefs.files !== ext.prefs.files || prefs.privateMode !== ext.prefs.privateMode ||
      JSON.stringify(prefs.grants) !== JSON.stringify(ext.prefs.grants) ||
      JSON.stringify(prefs.sites) !== JSON.stringify(ext.prefs.sites)
    ext.prefs = prefs
    if (!prefs.errors) {
      ext.logs = []
    }
    if (restart) {
      this.bridge.disconnect(undefined, ext)
      ext.session = util.generateRandomUUID(false)
      this.prepare(ext, this.items)
    }
    this.items = this.items.slice()
  }

  private path(ext: CrxExtension, enabled: boolean): string {
    return this.directory + ext.id + (enabled ? '.crx' : '.crx.off')
  }

  get(id: string): CrxExtension | undefined {
    return this.items.find((e: CrxExtension): boolean => e.id === id)
  }

  install(ext: CrxExtension, data: ArrayBuffer): void {
    requireCrx(this.active() && !this.loading)
    const old = this.get(ext.id)
    ext.enabled = old?.enabled ?? true
    this.prepare(ext, this.items)
    writeAtomic(this.path(ext, ext.enabled), data)
    if (ext.enabled && ext.background) {
      ext.installed = old ? { reason: 'update', previousVersion: old.manifest.version } : { reason: 'install' }
    }
    if (old) {
      this.bridge.disconnect(undefined, old)
      this.items = this.items.map((item: CrxExtension): CrxExtension => item === old ? ext : item)
    } else {
      this.items = this.items.concat([ext])
    }
  }

  toggle(ext: CrxExtension, on: boolean): void {
    requireCrx(this.active() && this.get(ext.id) === ext)
    if (on === ext.enabled) {
      return
    }
    const session = util.generateRandomUUID(false)
    fileIo.renameSync(this.path(ext, ext.enabled), this.path(ext, on))
    this.bridge.disconnect(undefined, ext)
    ext.session = session
    ext.enabled = on
    ext.injection = on ? buildCrxInjection(ext) : ''
    this.items = this.items.slice()
  }

  remove(ext: CrxExtension): void {
    requireCrx(this.active() && this.get(ext.id) === ext)
    fileIo.unlinkSync(this.path(ext, ext.enabled))
    this.bridge.disconnect(undefined, ext)
    this.items = this.items.filter((item: CrxExtension): boolean => item !== ext)
    for (const area of PERSISTENT_AREAS.concat([USER_AREA, 'preferences', LEGACY_AREA])) {
      const storage = storagePath(this.directory, ext.id, area)
      if (fileIo.accessSync(storage)) {
        fileIo.unlinkSync(storage)
      }
    }
  }

  activate(ext: CrxExtension, pageId: number): void {
    if (this.active() && ext.enabled && this.get(ext.id) === ext) {
      this.bridge.activate(ext, pageId)
    }
  }

  disconnect(controller: webview.WebviewController): void {
    this.bridge.disconnect(controller)
  }

  call(raw: string, controller: webview.WebviewController, kind: string, tab: number, owner: string): string {
    if (!this.active()) {
      return 'null'
    }
    return this.bridge.handle(raw, controller, this.items, kind, tab, owner,
      (ext: CrxExtension, area: string, text: string): void => {
        const bytes = BackupCrypto.utf8Encode(text)
        requireCrx(bytes.length <= 1024 * 1024, 'size')
        if (PERSISTENT_AREAS.includes(area) || area === USER_AREA) {
          writeAtomic(storagePath(this.directory, ext.id, area), bytes.buffer as ArrayBuffer)
        }
        if (area !== USER_AREA) {
          ext.storageAreas.set(area, text)
        }
      })
  }

  resource(address: string, owner: string, page: string, tab: boolean = false): WebResourceResponse {
    if (this.active()) {
      const ext = this.items.find((e: CrxExtension): boolean => e.enabled && address.startsWith(e.origin))
      if (ext && (!owner || owner === ext.id)) {
        try {
          const path = ext.resourcePath(address)
          const data = ext.archive.files.get(path)
          if (data && (owner === ext.id || ext.accessible(path, page))) {
            const suffix = path.slice(path.lastIndexOf('.') + 1).toLowerCase()
            let body = data
            if (tab && owner === ext.id && (suffix === 'js' || suffix === 'mjs' || suffix === 'html')) {
              // 包内的固定自身来源与运行时 getURL、同源消息使用同一个地址，不改写其他来源。
              const source = ext.archive.text(path)
              const own = 'chrome-extension://' + ext.id
              if (source.includes(own)) {
                body = new util.TextEncoder().encodeInto(source.split(own).join(ext.origin.slice(0, -1)))
              }
            }
            return crxResponse(body, MIME[suffix] ?? 'application/octet-stream',
              resourcePolicy(ext, path, owner === ext.id, tab), tab)
          }
        } catch (_) {
          return crxResponse()
        }
      }
    }
    return crxResponse()
  }

  intercept(address: string, page: string, main: boolean, privateMode: boolean, tab: number): WebResourceResponse | null {
    if (!this.active()) {
      return null
    }
    if (/^https:\/\/[a-p]{32}\.uia-crx\.invalid\//.test(address)) {
      const owner = this.items.find((item: CrxExtension): boolean => address.startsWith(item.origin))
      return main || !owner || (privateMode && !owner.prefs.privateMode) || !owner.permits(page, tab) ?
        crxResponse() : this.resource(address, '', page)
    }
    if (/^https?:\/\//.test(address)) {
      for (const ext of this.items) {
        if (ext.enabled && (!privateMode || ext.prefs.privateMode) && ext.permits(main ? address : page, tab) &&
          ext.permits(address, tab) && ext.rules.blocks(address, main)) {
          return crxResponse()
        }
      }
    }
    return null
  }
}
