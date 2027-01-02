import { webview } from '@kit.ArkWeb'
import { TabStore } from '../common/TabStore'
import { CrxExtension, RegisteredScript } from './CrxExtension'
import { CrxSaveTarget } from './CrxDocument'
import { CrxAlarm, CrxAlarmRequest, CrxAlarms } from './CrxAlarms'
import { crxConnection, CrxInjection, injectionArguments } from './CrxScripts'
import { CrxPage, crxWebPage } from './CrxPage'
import { DownloadCoordinator } from '../common/Downloads'

interface CrxData extends CrxInjection {
  scripts?: RegisteredScript[]
  area?: string
  alarm: CrxAlarmRequest
  request: string
  payload?: Object
  tab: number
  values: Object
  changes: Object
  win: number
  format: string
  quality: number
  part: string
  token: string
  offset: number
  size: number
  parts?: boolean
  error?: string
  name: string
  url: string
  active: boolean
  listening: boolean
  ignored?: boolean
}

interface CrxCall {
  id: string
  session: string
  port: string
  key: string
  op: string
  top: boolean
  data: CrxData
}

interface CrxTab {
  id: number
  active: boolean
  windowId: number
  url?: string
  title?: string
  index?: number
  status?: string
  incognito?: boolean
  pinned?: boolean
  highlighted?: boolean
  discarded?: boolean
}

interface CrxSender {
  id: string
  tab?: CrxTab
  frameId?: number
  url?: string
}

interface CrxPacket {
  type: string
  ignored?: boolean
  area?: string
  request?: string
  payload?: Object
  sender?: CrxSender
  error?: string
  name?: string
}

interface CrxChannel {
  source: CrxPeer
  receivers: CrxPeer[]
}

interface CrxContext {
  contextId: string
  contextType: string
  tabId: number
  windowId: number
  frameId: number
  incognito: boolean
  documentUrl?: string
}

class CrxPeer {
  extension: CrxExtension
  controller: webview.WebviewController
  port: string
  key: string
  kind: string
  tab: number
  dynamicOnly: boolean = false
  listens: boolean = false
  acceptsPorts: boolean = false
  partId: string = ''
  parts: string = ''
  target?: CrxSaveTarget

  constructor(extension: CrxExtension, controller: webview.WebviewController, call: CrxCall, kind: string, tab: number) {
    this.extension = extension
    this.controller = controller
    this.port = call.port
    this.key = call.key
    this.kind = kind
    this.tab = tab
  }

  invoke(args: string): string {
    return 'window[' + JSON.stringify(this.port) + ']?.(' + JSON.stringify(this.key) + ',' + args + ')'
  }
}

function activeTab(ext: CrxExtension, controller?: webview.WebviewController): number {
  const tab = TabStore.getInstance().current()
  return tab && (!tab.incognito || ext.prefs.privateMode) && ext.permits(tab.url, tab.id) && (!controller || tab.controller === controller) &&
    crxWebPage(tab.url) ? tab.id : -1
}

export class CrxBridge {
  private peers: CrxPeer[] = []
  private channels: Map<string, CrxChannel> = new Map<string, CrxChannel>()
  private page?: CrxPage
  private alarms: Map<CrxExtension, CrxAlarms> = new Map<CrxExtension, CrxAlarms>()

  selectSaveTarget(controller: webview.WebviewController, uri: string): void {
    const peer = this.peers.find((p: CrxPeer): boolean => p.controller === controller && p.kind === 'tab')
    if (peer && peer.extension.enabled && peer.extension.manifest.permissions?.includes('fileSystem.write')) {
      peer.target = new CrxSaveTarget(uri)
    }
  }

  removed(id: number): void {
    for (const peer of this.peers) {
      if (peer.kind !== 'content') {
        this.post(peer, { type: 'tabRemoved', payload: id })
      }
    }
  }

  private ownTabs(ext: CrxExtension): CrxTab[] {
    const store = TabStore.getInstance()
    const records: CrxTab[] = []
    store.tabs.forEach((item, index: number): void => {
      if (!item.incognito && item.crxSession === ext.session && !item.isClosed()) {
        records.push({ id: item.id, windowId: 1, index: index, active: index === store.currentIndex,
          highlighted: index === store.currentIndex, title: item.title, url: item.url, incognito: false,
          pinned: false, discarded: false, status: item.loading ? 'loading' : 'complete' })
      }
    })
    return records
  }

  activate(ext: CrxExtension, pageId: number): void {
    const tab = TabStore.getInstance().current()
    if (!tab || tab.pageId !== pageId || (tab.incognito && !ext.prefs.privateMode)) {
      return
    }
    if (ext.prefs.mode === 2 && crxWebPage(tab.url) && !ext.permits(tab.url, tab.id)) {
      ext.grantedTab = tab.id
      ext.grantedSite = ext.site(tab.url)
      tab.controller.refresh()
    }
    if (!ext.popup && activeTab(ext) >= 0) {
      this.broadcast(ext, { type: 'clicked', payload: tab.id }, false)
    }
    this.page = ext.activeTab && activeTab(ext) >= 0 && tab.pageId === pageId ? new CrxPage(ext, tab) : undefined
  }

  private contexts(ext: CrxExtension): string {
    const records: CrxContext[] = []
    for (const p of this.peers) {
      const content = p.kind === 'content'
      if (p.extension !== ext || !this.allowed(p) || (content && activeTab(p.extension, p.controller) !== p.tab)) {
        continue
      }
      const record: CrxContext = {
        contextId: p.port, contextType: content ? 'TAB' : p.kind.toUpperCase(),
        tabId: p.tab, windowId: p.kind === 'background' ? -1 : 1,
        frameId: p.kind === 'background' ? -1 : 0, incognito: false
      }
      if (p.kind === 'tab') {
        record.documentUrl = this.ownTabs(ext).find((t: CrxTab): boolean => t.id === p.tab)?.url
      } else if (!content) {
        record.documentUrl = ext.origin + (p.kind === 'background' ? ext.background : ext.popup)
      } else if (this.page?.valid(ext)) {
        record.documentUrl = this.page.url
      }
      records.push(record)
    }
    return JSON.stringify(records)
  }

  private navigate(peer: CrxPeer, data: CrxData): string {
    if (!data.request.startsWith(peer.port + ':')) {
      return 'false'
    }
    const ext = peer.extension
    const target = data.tab ?? peer.tab
    const owned = this.ownTabs(ext).some((t: CrxTab): boolean => t.id === target)
    const pageTarget = (data.action === 'create' || (data.action === 'update' && owned)) &&
      typeof data.url === 'string' && ext.isPage(data.url)
    if (pageTarget || (owned && data.action === 'reload')) {
      setTimeout((): void => {
        try {
          const store = TabStore.getInstance()
          if (!this.allowed(peer) || !ext.enabled || store.sessionIncognito || store.current().incognito) {
            throw new Error('Extension tab unavailable')
          }
          let id = target
          if (data.action === 'create') {
            if (!store.newTabAt(data.url, !data.active, ext.session)) {
              throw new Error('Cannot create tab')
            }
            id = store.tabs[store.tabs.length - 1].id
          } else {
            const index = store.tabs.findIndex((item): boolean => item.id === target &&
              item.crxSession === ext.session && !item.incognito)
            const tab = store.tabs[index]
            if (data.action === 'reload') {
              tab.controller.refresh()
            } else {
              tab.url = data.url
              tab.initialUrl = data.url
              tab.controller.loadUrl(data.url)
              if (data.active) {
                store.currentIndex = index
              }
            }
          }
          const result = this.ownTabs(ext).find((t: CrxTab): boolean => t.id === id)
          this.post(peer, { type: 'reply', request: data.request, payload: result })
        } catch (_) {
          this.post(peer, { type: 'reply', request: data.request, error: 'Extension tab operation failed' })
        }
      }, 0)
      return 'true'
    }
    const page = this.page
    if (!page || !page.valid(peer.extension) ||
      (data.tab !== undefined && data.tab !== page.id)) {
      return 'false'
    }
    setTimeout((): void => {
      try {
        if (!this.allowed(peer) || this.page !== page) {
          throw new Error('Page unavailable')
        }
        const id = page.navigate(data.action, data.url, data.active)
        const store = TabStore.getInstance()
        const index = store.tabs.findIndex((item): boolean => item.id === id)
        const result: CrxTab = { id: id, active: store.currentIndex === index, windowId: 1,
          index: index, incognito: false, status: 'loading' }
        if (data.action !== 'create' || data.active) {
          this.page = undefined
        }
        this.post(peer, { type: 'reply', request: data.request, payload: result })
      } catch (_) {
        this.post(peer, { type: 'reply', request: data.request, error: 'Tab operation failed' })
      }
    }, 0)
    return 'true'
  }

  private allowed(peer: CrxPeer): boolean {
    return this.peers.includes(peer) && (!peer.dynamicOnly ||
      (this.page?.controller === peer.controller && this.page.valid(peer.extension)))
  }

  disconnect(controller?: webview.WebviewController, extension?: CrxExtension): void {
    // 关闭一个弹窗只断开它自己的端口，停用、更新或移除扩展才结束整个会话。
    if (this.page && (!controller || this.page.controller === controller) &&
      (!extension || this.page.extension === extension)) {
      this.page = undefined
    }
    if (!controller) {
      if (extension) {
        extension.grantedTab = -1
        extension.storageAreas.delete('session')
        extension.installed = undefined
        this.alarms.get(extension)?.clear()
        this.alarms.delete(extension)
      } else {
        this.alarms.forEach((alarms: CrxAlarms): void => alarms.clear())
        this.alarms.clear()
      }
    }
    this.peers = this.peers.filter((p: CrxPeer): boolean =>
      (!!controller && p.controller !== controller) || (!!extension && p.extension !== extension))
    this.channels.forEach((channel: CrxChannel, request: string): void => {
      if (!this.peers.includes(channel.source)) {
        this.closeChannel(request, channel, channel.source)
      } else {
        for (const receiver of channel.receivers.slice()) {
          if (!this.peers.includes(receiver)) {
            this.closeChannel(request, channel, receiver)
          }
        }
      }
    })
  }

  private broadcast(ext: CrxExtension, packet: CrxPacket, includeContent: boolean): void {
    for (const peer of this.peers) {
      if (peer.extension === ext && (includeContent || peer.kind !== 'content')) {
        this.post(peer, packet)
      }
    }
  }

  private alarmCall(ext: CrxExtension, data: CrxData): string {
    let alarms = this.alarms.get(ext)
    if (!alarms) {
      alarms = new CrxAlarms((alarm: CrxAlarm): void => {
        this.broadcast(ext, { type: 'alarm', payload: alarm }, false)
      })
      this.alarms.set(ext, alarms)
    }
    return alarms.handle(data.action, data.alarm)
  }

  private post(peer: CrxPeer, packet: CrxPacket, page?: CrxPage): void {
    // 代理调用在 Web 的同步栈中，回送消息必须等到该栈退出。
    setTimeout((): void => {
      this.deliver(peer, packet, page).catch((): void => {
        if (this.peers.includes(peer)) {
          this.disconnect(peer.controller, peer.extension)
        }
      })
    }, 0)
  }

  private async deliver(peer: CrxPeer, packet: CrxPacket, page?: CrxPage): Promise<void> {
    if (!this.allowed(peer) || (page && (page !== this.page || !page.valid(peer.extension)))) {
      return
    }
    const raw = JSON.stringify(packet)
    const size = 256 * 1024
    if (raw.length <= size) {
      await peer.controller.runJavaScript(peer.invoke(raw))
      return
    }
    // 大图按请求编号拆包，切换文档或关闭端口后停止传输。
    for (let start = 0; start < raw.length; start += size) {
      if (!this.allowed(peer) || (page && (page !== this.page || !page.valid(peer.extension)))) {
        return
      }
      const part = '{type:"part",request:' + JSON.stringify(packet.request) + ',part:' +
        JSON.stringify(raw.slice(start, start + size)) + ',last:' + (start + size >= raw.length) + '}'
      await peer.controller.runJavaScript(peer.invoke(part))
    }
  }

  private pageRequest(peer: CrxPeer, op: string, data: CrxData): string {
    const page = this.page
    if (!page || !page.valid(peer.extension) || !data.request.startsWith(peer.port + ':')) {
      return 'false'
    }
    const fail = (): void => {
      this.post(peer, { type: 'reply', request: data.request, error: 'Page operation failed' })
    }
    if (op === 'capture') {
      if (data.win !== 1 && data.win !== -2) {
        return 'false'
      }
      setTimeout((): void => {
        if (this.page !== page || !this.allowed(peer)) {
          fail()
          return
        }
        page.capture(data.format, data.quality).then((url: string): void => {
          if (this.page === page && page.valid(peer.extension)) {
            this.post(peer, { type: 'reply', request: data.request, payload: url }, page)
          } else {
            fail()
          }
        }).catch(fail)
      }, 0)
      return 'true'
    }
    const target = this.peers.find((p: CrxPeer): boolean => p.kind === 'content' &&
      p.extension === peer.extension && p.controller === page.controller && p.tab === data.tab)
    if (!peer.extension.scripting || !target || data.tab !== page.id) {
      return 'false'
    }
    const script = target.invoke(injectionArguments(peer.extension, data, data.request))
    setTimeout((): void => {
      if (page !== this.page || !page.valid(peer.extension) || !this.allowed(peer) || !this.allowed(target)) {
        fail()
        return
      }
      try {
        target.controller.runJavaScript(script).then((value: string): void => {
          if (value !== 'true') {
            fail()
          }
        }).catch(fail)
      } catch (_) {
        fail()
      }
    }, 0)
    return 'true'
  }

  private closeChannel(request: string, channel: CrxChannel, peer: CrxPeer): void {
    if (channel.source === peer) {
      for (const receiver of channel.receivers) {
        this.post(receiver, { type: 'portClose', request: request })
      }
    } else {
      channel.receivers = channel.receivers.filter((receiver: CrxPeer): boolean => receiver !== peer)
      if (channel.receivers.length) {
        return
      }
      this.post(channel.source, { type: 'portClose', request: request })
    }
    this.channels.delete(request)
  }

  private portOperation(peer: CrxPeer, op: string, data: CrxData): string {
    const channel = this.channels.get(data.request)
    if (!channel || (peer !== channel.source && !channel.receivers.includes(peer))) {
      return 'false'
    }
    if (op === 'portClose') {
      this.closeChannel(data.request, channel, peer)
      return 'true'
    }
    const targets = peer === channel.source ? channel.receivers : [channel.source]
    let delivered = false
    for (const target of targets) {
      if (this.allowed(target) && (target.kind !== 'content' || activeTab(target.extension, target.controller) === target.tab)) {
        this.post(target, { type: 'portMessage', request: data.request, payload: data.payload })
        delivered = true
      }
    }
    return JSON.stringify(delivered)
  }

  private message(peer: CrxPeer, data: CrxData, open: boolean): string {
    if (typeof data.request !== 'string' || !data.request.startsWith(peer.port + ':')) {
      return 'false'
    }
    const contactTab = data.tab !== -1
    if (contactTab && (peer.kind === 'content' || data.tab !== activeTab(peer.extension))) {
      return 'false'
    }
    const sender: CrxSender = { id: peer.extension.id }
    if (peer.kind === 'tab') {
      sender.tab = this.ownTabs(peer.extension).find((t: CrxTab): boolean => t.id === peer.tab)
      sender.url = sender.tab?.url
      sender.frameId = 0
    }
    if (peer.kind === 'content') {
      sender.tab = { id: peer.tab, active: peer.tab === activeTab(peer.extension, peer.controller), windowId: 1 }
      sender.frameId = 0
      if (this.page?.controller === peer.controller && this.page.valid(peer.extension)) {
        sender.tab.url = this.page.url
        sender.url = this.page.url
      }
    }
    if (open && (this.channels.size >= 512 || this.channels.has(data.request))) {
      return 'false'
    }
    const receivers: CrxPeer[] = []
    for (const other of this.peers) {
      if (other === peer || other.extension !== peer.extension || !this.allowed(other) ||
        !(open ? other.acceptsPorts : other.listens)) {
        continue
      }
      if (contactTab ? other.kind === 'content' && other.tab === data.tab &&
        data.tab === activeTab(other.extension, other.controller) : other.kind !== 'content') {
        receivers.push(other)
        this.post(other, { type: open ? 'portOpen' : 'message', sender: sender, request: data.request,
          name: data.name, payload: data.payload },
          contactTab && this.page?.extension === peer.extension ? this.page : undefined)
      }
    }
    if (open && receivers.length) {
      this.channels.set(data.request, { source: peer, receivers: receivers })
    }
    // 多个扩展页面同时监听时，只有全部忽略才能向发送方返回空结果。
    return JSON.stringify(receivers.length)
  }

  handle(raw: string, controller: webview.WebviewController, items: CrxExtension[], kind: string,
    tab: number, owner: string, persist: (ext: CrxExtension, area: string, text: string) => void): string {
    try {
      if (raw.length > 2 * 1024 * 1024 || !raw.startsWith('crx:')) {
        return 'null'
      }
      const call = JSON.parse(raw.substring(4)) as CrxCall
      const ext = items.find((e: CrxExtension): boolean => e.id === call.id && e.enabled && e.session === call.session)
      if (!ext || !/^__crx_\d{1,10}(_\d{1,10}){3}$/.test(call.port) || !/^\d{1,10}(_\d{1,10}){3}$/.test(call.key)) {
        return 'null'
      }
      const frame = controller.getLastJavascriptProxyCallingFrameUrl()
      const content = kind === 'content'
      const sourceTab = content ? TabStore.getInstance().tabs.find((item): boolean =>
        item.id === tab && item.controller === controller && !item.isClosed()) : undefined
      if (content && sourceTab && call.op === 'connect' && call.top && ext.grantedTab === tab &&
        ext.site(frame) !== ext.grantedSite) {
        ext.grantedTab = -1
      }
      if (content ? !sourceTab || (sourceTab.incognito && !ext.prefs.privateMode) ||
        (!crxWebPage(frame) && !frame.startsWith('file:///')) || !ext.permits(frame, tab) ||
        (call.top !== true && !ext.permits(sourceTab.url, tab)) : owner !== ext.id || !frame.startsWith(ext.origin) ||
          ext.sandboxPages.has(ext.resourcePath(frame))) {
        return 'null'
      }
      if (call.op === 'connect') {
        const matches = content ? ext.matching(frame, call.top === true) : []
        const users = content ? ext.userMatches(frame, call.top === true, tab) : []
        const dormant = content && matches.length === 0 && !users.length
        if (dormant && (!ext.scripting || call.top !== true)) {
          return '[]'
        }
        if (call.top === true) {
          this.disconnect(controller, ext)
          const connected = new CrxPeer(ext, controller, call, kind, tab)
          connected.dynamicOnly = dormant
          this.peers.push(connected)
        }
        return crxConnection(ext, matches, users, sourceTab?.incognito ?? (kind === 'popup' && ext.prefs.privateMode &&
          !!TabStore.getInstance().current()?.incognito))
      }
      const peer = this.peers.find((p: CrxPeer): boolean => p.controller === controller && p.extension === ext &&
        p.port === call.port && p.key === call.key && p.kind === kind)
      if (peer && !this.allowed(peer)) {
        return 'null'
      }
      if (!peer && (call.top !== false || !content || (!ext.matching(frame, false).length && !ext.userMatches(frame, false, tab).length))) {
        return 'null'
      }
      if (call.op === 'error') {
        ext.log(kind + ' · ' + String(call.data.error))
        return 'true'
      }
      if (call.op === 'users' && peer && !content && ext.userAllowed()) {
        const scripts = call.data.scripts
        if (scripts !== undefined) {
          if (!Array.isArray(scripts) || scripts.length > 512 || scripts.some((s: RegisteredScript): boolean =>
            !s.id || !Array.isArray(s.matches) || !s.matches.length || !Array.isArray(s.js) || !s.js.length ||
            s.js.some((part): boolean => typeof part.code !== 'string' &&
              (!part.file || !ext.archive.files.has(part.file))))) {
            return 'null'
          }
          persist(ext, 'registered', JSON.stringify(scripts))
          ext.registered = scripts
        }
        return JSON.stringify(ext.registered)
      }
      if (call.op === 'alive') {
        return 'true'
      }
      if (call.op === 'contexts' && !content) {
        return this.contexts(ext)
      }
      if (call.op === 'tabs' && !content && peer) {
        return JSON.stringify(this.ownTabs(ext))
      }
      if (call.op === 'currentTab' && kind === 'tab' && peer) {
        return JSON.stringify(this.ownTabs(ext).find((t: CrxTab): boolean => t.id === peer.tab) ?? false)
      }
      if (kind === 'tab' && peer && call.op === 'saveTarget') {
        return JSON.stringify(peer.target?.token ?? '')
      }
      if (kind === 'tab' && peer && call.op === 'writeFile') {
        const data = call.data
        if (!peer.target || data.token !== peer.target.token || !data.request.startsWith(peer.port + ':')) {
          return 'false'
        }
        peer.target.write(data.part, data.offset, data.size).then((ok: boolean): void => {
          this.post(peer, { type: 'reply', request: data.request, error: ok ? undefined : 'File write failed' })
        })
        return 'true'
      }
      if (kind === 'tab' && peer && (call.op === 'stream' || call.op === 'abortStream' || call.op === 'download')) {
        const source = TabStore.getInstance().tabs.find((item): boolean => item.crxSession === ext.session &&
          item.id === peer.tab && !item.incognito && !item.isClosed() && item.controller === controller)
        if (!source) {
          return 'false'
        }
        if (call.op === 'download') {
          if (!ext.manifest.permissions?.includes('downloads') ||
            !call.data.url.startsWith('blob:' + ext.origin) || /[\/\\\x00-\x1f]/.test(call.data.name)) {
            return 'false'
          }
          DownloadCoordinator.getInstance().requestUrlDownload(call.data.url, source.url, '', call.data.name, source.pageId)
          return 'true'
        }
        if (call.op === 'abortStream') {
          source.crxDocument?.release()
          return 'true'
        }
        return source.crxDocument?.info(peer.tab) ?? 'false'
      }
      if (call.op === 'listen' && peer) {
        if (call.data.action === 'port') {
          peer.acceptsPorts = call.data.listening === true
        } else {
          peer.listens = call.data.listening === true
        }
        return 'true'
      }
      if (call.op === 'active' && !content) {
        const id = activeTab(ext)
        const store = TabStore.getInstance()
        const current: CrxTab = { id: id, active: true, windowId: 1, index: store.currentIndex,
          incognito: store.current()?.incognito ?? false, highlighted: true, pinned: false, discarded: false,
          status: store.current()?.loading ? 'loading' : 'complete' }
        if (this.page?.valid(ext)) {
          current.url = this.page.url
          current.title = store.current().title
        }
        return id < 0 ? '[]' : JSON.stringify([current])
      }
      if (call.op === 'installed' && kind === 'background') {
        const event = ext.installed
        ext.installed = undefined
        return event ? JSON.stringify(event) : 'false'
      }
      const data = call.data
      if (!content && peer && call.op === 'navigate') {
        return this.navigate(peer, data)
      }
      if (!content && peer && (call.op === 'inject' || call.op === 'capture')) {
        return this.pageRequest(peer, call.op, data)
      }
      if (!content && peer && call.op === 'part' && this.page?.valid(ext) &&
        data.request.startsWith(peer.port + ':') && typeof data.part === 'string') {
        if (peer.partId !== data.request) {
          peer.partId = data.request
          peer.parts = ''
        }
        if (peer.parts.length + data.part.length > 40 * 1024 * 1024) {
          peer.parts = ''
          return 'null'
        }
        peer.parts += data.part
        return 'true'
      }
      if (!content && ext.alarms && call.op === 'alarm') {
        return this.alarmCall(ext, data)
      }
      if (ext.storage && (call.op === 'read' || call.op === 'write')) {
        const area = data?.area ?? 'local'
        if (area !== 'local' && area !== 'sync' && (area !== 'session' || content)) {
          return 'null'
        }
        if (call.op === 'read') {
          return ext.storageAreas.get(area) ?? '{}'
        }
        if (!data.values || typeof data.values !== 'object' || Array.isArray(data.values)) {
          return 'null'
        }
        persist(ext, area, JSON.stringify(data.values))
        this.broadcast(ext, { type: 'changed', payload: data.changes, area: area }, area !== 'session')
        return 'true'
      }
      if (peer && (call.op === 'portClose' || call.op === 'portMessage')) {
        return this.portOperation(peer, call.op, data)
      }
      if (peer && (call.op === 'message' || call.op === 'portOpen')) {
        if (data.parts) {
          const parts = peer.parts
          peer.parts = ''
          if (content || !this.page?.valid(ext) || peer.partId !== data.request || data.tab !== this.page.id) {
            return 'false'
          }
          data.payload = JSON.parse(parts) as Object
        }
        return this.message(peer, data, call.op === 'portOpen')
      }
      if (peer && call.op === 'reply') {
        const target = this.peers.find((p: CrxPeer): boolean =>
          p.extension === ext && data.request.startsWith(p.port + ':'))
        if (target) {
          this.post(target, { type: 'reply', request: data.request, payload: data.payload,
            error: data.error, ignored: data.ignored })
        }
        return 'true'
      }
    } catch (_) {
      return 'null'
    }
    return 'null'
  }
}
