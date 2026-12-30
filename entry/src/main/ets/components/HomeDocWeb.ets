import { webview } from '@kit.ArkWeb'
import { emitter } from '@kit.BasicServicesKit'
import { AppSettings } from '../common/Settings'
import { HomeDocFile, HomeDocSource, homeDocSettingsSignature } from '../common/HomePageDoc'
import { HOME_FAVICON_UPDATED_EVENT_ID } from '../common/FavIcons'

// 主页文档预览：定制页内嵌，加载生成的主页文档。
// 豁免项：主页设置变化且文档结构未变（仅样式变化，如拖动滑杆）时，不整篇重载，
// 只在文档内原位替换样式，已呈现的收藏图标保持不闪；结构变化（Logo 类型/文字、收藏变化）才重载。
// 网页透明，主页背景色/壁纸由定制页预览区下方的原生视图绘制透出。
// 不接收触摸，交互由定制页自身处理。
@ComponentV2
export struct HomeDocWeb {
  private controller: webview.WebviewController = new webview.WebviewController()
  private settings: AppSettings = AppSettings.getInstance()
  @Local docUrl: string = ''
  // 首个文档落定前不得 loadUrl（会被组件初始空白文档的提交 abort）
  private ready: boolean = false
  // 预览当前呈现的文档结构与样式
  private shownHtml: string = ''
  private shownCss: string = ''
  // emitter.off 必须带回调引用，否则会摘掉同事件 ID 的全部监听
  private onFaviconUpdated: () => void = (): void => {
    HomeDocSource.getInstance().invalidate()
    this.load()
  }
  @Computed
  get docSig(): string {
    return homeDocSettingsSignature(this.settings)
  }

  @Monitor('docSig')
  onDocSettingsChanged(): void {
    this.load()
  }

  aboutToAppear(): void {
    emitter.on({ eventId: HOME_FAVICON_UPDATED_EVENT_ID }, this.onFaviconUpdated)
    this.load()
  }

  aboutToDisappear(): void {
    emitter.off(HOME_FAVICON_UPDATED_EVENT_ID, this.onFaviconUpdated)
  }

  private load(): void {
    const ctx = this.getUIContext().getHostContext()
    if (ctx === undefined) {
      return
    }
    HomeDocSource.getInstance().ensure(ctx, this.settings).then((url: string): void => {
      if (url === '') {
        return
      }
      const source = HomeDocSource.getInstance()
      if (this.docUrl === '') {
        this.shownHtml = source.lastHtml
        this.shownCss = source.lastCss
        this.docUrl = url
        return
      }
      this.syncPreview()
    })
  }

  // 加载或替换样式期间的变更在完成后合并处理，不把尚未显示的内容记为已应用。
  private syncPreview(): void {
    if (!this.ready) {
      return
    }
    const source = HomeDocSource.getInstance()
    if (source.lastHtml !== this.shownHtml) {
      this.reloadDoc()
    } else if (source.lastCss !== this.shownCss) {
      this.applyCss(source.lastCss)
    }
  }

  // 在同一位置替换整张样式表，删除的规则和旧的 !important 不再参与层叠。
  private async applyCss(css: string): Promise<void> {
    this.ready = false
    const js = `(function(){const old=document.head.querySelector('#uia_home_style');` +
      `if(!old)return false;const style=document.createElement('style');style.id=old.id;` +
      `style.textContent=${JSON.stringify(css)};old.replaceWith(style);return true})()`
    try {
      if (await this.controller.runJavaScript(js) !== 'true') {
        this.reloadDoc()
        return
      }
    } catch (error) {
      this.reloadDoc()
      return
    }
    this.shownCss = css
    this.ready = true
    this.syncPreview()
  }

  private reloadDoc(): void {
    const source = HomeDocSource.getInstance()
    this.ready = false
    try {
      this.controller.refresh()
      this.shownHtml = source.lastHtml
      this.shownCss = source.lastCss
    } catch (error) {
      this.ready = true
      console.error('reload home preview failed')
    }
  }

  build() {
    if (this.docUrl !== '') {
      Web({ src: this.docUrl, controller: this.controller })
        .backgroundColor(Color.Transparent)
        .javaScriptAccess(true)
        .fileAccess(true)
        .cacheMode(CacheMode.Online)
        .onInterceptRequest((event: OnInterceptRequestEvent) => {
          return event.request.isMainFrame() ? null :
            HomeDocFile.getInstance().styleResponse(event.request.getRequestUrl())
        })
        .zoomAccess(false)
        // 深浅色跟随应用夜间（与主页文档一致）
        .darkMode(this.settings.getApplicationDark() ? WebDarkMode.On : WebDarkMode.Off)
        .forceDarkAccess(false)
        .width('100%')
        .height('100%')
        .hitTestBehavior(HitTestMode.None)
        .onPageEnd((event) => {
          if (event?.url === this.docUrl) {
            this.ready = true
            this.syncPreview()
          }
        })
    }
  }
}
