import { webview } from '@kit.ArkWeb'
import { picker } from '@kit.CoreFileKit'
import { CrxExtension } from './CrxExtension'
import { CrxStore } from './CrxStore'
import { extensionApi } from './CrxScripts'
import { TabItem } from '../common/Types'
import { TabStore } from '../common/TabStore'
import { BlobDownloader } from '../common/BlobDownloader'

@ComponentV2
export struct CrxSiteMenu {
  @Param @Require pageId: number
  @Event onClose: () => void = () => {}
  @Local store: CrxStore = CrxStore.getInstance()
  @Local popupSession: string = ''

  @Computed
  get popup(): CrxExtension | undefined {
    return this.store.items.find((ext: CrxExtension): boolean => ext.session === this.popupSession &&
      ext.enabled && ext.popup !== '')
  }

  build() {
    Column() {
      if (this.popup) {
        CrxHost({ extension: this.popup, onClose: this.onClose })
          .width(320)
          .height(480)
      } else {
        Column({ space: 8 }) {
          Text($r('app.string.crx_installed'))
            .fontSize(16)
            .fontColor($r('app.color.fg'))
            .width('100%')
          if (this.store.items.length === 0) {
            Text(this.store.loading ? $r('app.string.crx_busy') :
              this.store.failed > 0 ? $r('app.string.crx_restore_failed') : $r('app.string.crx_empty'))
              .fontSize(14)
              .fontColor($r('app.color.fg_secondary'))
              .width('100%')
          } else {
            Scroll() {
              Column() {
                ForEach(this.store.items, (ext: CrxExtension) => {
                  Column({ space: 2 }) {
                    Text(ext.name)
                      .fontSize(14)
                      .fontColor($r('app.color.fg'))
                      .maxLines(2)
                      .textOverflow({ overflow: TextOverflow.Ellipsis })
                      .width('100%')
                    if (!ext.enabled || !ext.popup) {
                      Text(ext.enabled ? $r('app.string.crx_no_popup') : $r('app.string.orig_gf'))
                        .fontSize(12)
                        .fontColor($r('app.color.fg_secondary'))
                        .width('100%')
                    }
                  }
                  .padding({ top: 10, bottom: 10 })
                  .constraintSize({ minHeight: 40 })
                  .enabled(ext.enabled && ext.popup !== '')
                  .onClick((): void => {
                    this.store.activate(ext, this.pageId)
                    this.popupSession = ext.session
                  })
                }, (ext: CrxExtension): string => ext.session)
              }
              .width('100%')
            }
            .constraintSize({ maxHeight: 320 })
          }
        }
        .width(260)
        .padding(16)
      }
    }
  }
}

@ComponentV2
export struct CrxTabHost {
  @Param @Require tab: TabItem
  @Local store: CrxStore = CrxStore.getInstance()

  @Computed
  get extension(): CrxExtension | undefined {
    return this.store.items.find((ext: CrxExtension): boolean =>
      ext.enabled && ext.session === this.tab.crxSession && !this.tab.incognito)
  }

  build() {
    Column() {
      if (this.extension) {
        CrxHost({ extension: this.extension, tab: this.tab, onClose: (): void => {
          const store = TabStore.getInstance()
          const index = store.tabs.indexOf(this.tab)
          if (index >= 0) {
            store.closeTab(index)
          }
        } })
      } else {
        Text($r('app.string.crx_unsupported'))
      }
    }.width('100%').height('100%')
  }
}

class CrxHostProxy {
  dispatch: (raw: string) => string = (): string => 'null'
  receive: (raw: string) => void = () => {}

  postMessage(raw: string): void {
    this.receive(raw)
  }

  call(raw: string): string {
    return this.dispatch(raw)
  }
}

@ComponentV2
export struct CrxHost {
  @Param @Require extension: CrxExtension
  @Param backgroundPage: boolean = false
  @Param tab: TabItem | undefined = undefined
  @Event onClose: () => void = () => {}
  @Local scripts: ScriptItem[] = []
  private proxy: CrxHostProxy = new CrxHostProxy()
  private controller: webview.WebviewController = new webview.WebviewController()
  private store: CrxStore = CrxStore.getInstance()

  private canSave(): boolean {
    return !!this.tab && !this.tab.incognito && !this.tab.isClosed() && this.extension.enabled &&
      this.tab.crxSession === this.extension.session && !!this.extension.manifest.permissions?.includes('fileSystem.write')
  }

  aboutToAppear(): void {
    const kind = this.backgroundPage ? 'background' : this.tab ? 'tab' : 'popup'
    if (this.tab) {
      this.controller = this.tab.controller
      this.tab.title = this.extension.name
      this.proxy.receive = (raw: string): void => {
        if (this.tab && this.controller.getLastJavascriptProxyCallingFrameUrl().startsWith(this.extension.origin)) {
          BlobDownloader.getInstance().onPageMessage(this.tab.pageId, raw)
        }
      }
    }
    this.proxy.dispatch = (raw: string): string => {
      if (!this.backgroundPage && raw === 'crx:close' &&
        this.controller.getLastJavascriptProxyCallingFrameUrl() ===
          (this.tab?.url ?? this.extension.origin + this.extension.popup)) {
        setTimeout((): void => this.onClose(), 0)
        return 'true'
      }
      return this.store.call(raw, this.controller, kind, this.tab?.id ?? -1, this.extension.id)
    }
    this.scripts = [{ script: ';' + extensionApi(this.extension, kind) + ';', scriptRules: ['*'] }]
  }

  aboutToDisappear(): void {
    if (this.tab) {
      BlobDownloader.getInstance().releaseDocument(this.tab.pageId, '')
    }
    this.proxy.receive = () => {}
    this.proxy.dispatch = (): string => 'null'
    this.store.disconnect(this.controller)
  }

  build() {
    Web({
      src: this.tab?.initialUrl ?? this.extension.origin + (this.backgroundPage ? this.extension.background : this.extension.popup),
      controller: this.controller
    })
      .fileAccess(false)
      .javaScriptAccess(true)
      .domStorageAccess(true)
      // 扩展弹窗按容器的逻辑尺寸显示，避免未声明视口的页面被整页缩小。
      .overviewModeAccess(this.backgroundPage)
      .javaScriptProxy({ object: this.proxy, name: 'uia', methodList: this.tab ? ['call', 'postMessage'] : ['call'],
        controller: this.controller })
      .runJavaScriptOnDocumentStart(this.scripts)
      .onControllerAttached((): void => {
        if (this.tab) {
          this.store.bindWorkers()
        }
      })
      .onLoadIntercept((event: OnLoadInterceptEvent): boolean => {
        const path = this.extension.resourcePath(event.data.getRequestUrl())
        if (!path || !this.extension.archive.files.has(path)) {
          return true
        }
        if (this.tab) {
          return event.data.isMainFrame() ? !this.extension.isPage(event.data.getRequestUrl()) :
            !/\.html?$/i.test(path)
        }
        // 弹窗和后台页的子框架只允许清单中的沙箱页。
        return this.extension.sandboxPages.has(path) === event.data.isMainFrame()
      })
      .onInterceptRequest((event: OnInterceptRequestEvent): WebResourceResponse => {
        const url = event.request.getRequestUrl()
        const stream = this.tab?.crxDocument
        if (stream && stream.streamUrl === url && !event.request.isMainFrame() && this.extension.enabled &&
          this.tab?.crxSession === this.extension.session) {
          return stream.response()
        }
        return this.store.resource(url, this.extension.id, '', !!this.tab)
      })
      .onTitleReceive((event: OnTitleReceiveEvent): void => {
        if (this.tab && event.title && !event.title.startsWith(this.extension.origin)) {
          this.tab.title = event.title
        }
      })
      .onPageEnd((event: OnPageEndEvent): void => {
        if (this.tab && this.extension.isPage(event.url)) {
          this.tab.url = event.url
          this.tab.initialDocCommitted = true
          this.tab.loading = false
          this.tab.progress = 100
        }
      })
      .onPermissionRequest((event: OnPermissionRequestEvent): void => {
        event.request.deny()
      })
      .onGeolocationShow((event: OnGeolocationShowEvent): void => {
        event.geolocation.invoke(event.origin, false, false)
      })
      .onShowFileSelector((event: OnShowFileSelectorEvent): boolean => {
        const context = this.getUIContext().getHostContext()
        if (!context || !this.canSave() || TabStore.getInstance().current() !== this.tab ||
          event.fileSelector.getMode() !== FileSelectorMode.FileSaveMode) {
          event.result.handleFileList([])
          return true
        }
        const options = new picker.DocumentSaveOptions()
        options.newFileNames = [event.fileSelector.getSuggestedName().replace(/[\/\\\x00-\x1f]/g, '_')]
        const docPicker = new picker.DocumentViewPicker(context)
        docPicker.save(options).then((uris: string[]): void => {
          if (!this.canSave() || !uris.length) {
            event.result.handleFileList([])
            return
          }
          this.store.selectSaveTarget(this.controller, uris[0])
          event.result.handleFileList([uris[0]])
        }).catch((): void => event.result.handleFileList([]))
        return true
      })
      .width('100%')
      .height('100%')
  }
}
