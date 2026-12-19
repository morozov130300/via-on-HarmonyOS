import { webview } from '@kit.ArkWeb'
import { emitter } from '@kit.BasicServicesKit'
import { AppSettings } from '../common/Settings'
import { HomeDocSource, homeDocSettingsSignature } from '../common/HomePageDoc'
import { HOME_FAVICON_UPDATED_EVENT_ID } from '../common/FavIcons'
import Logger from '../common/Logger'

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
  private pendingReload: boolean = false
  // 预览当前呈现的文档结构与样式
  private shownHtml: string = ''
  private shownCss: string = ''
  @Computed
  get docSig(): string {
    return homeDocSettingsSignature(this.settings)
  }

  @Monitor('docSig')
  onDocSettingsChanged(): void {
    this.load()
  }

  aboutToAppear(): void {
    emitter.on({ eventId: HOME_FAVICON_UPDATED_EVENT_ID }, () => {
      HomeDocSource.getInstance().invalidate()
      this.load()
    })
    this.load()
  }

  aboutToDisappear(): void {
    emitter.off(HOME_FAVICON_UPDATED_EVENT_ID)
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
      if (this.docUrl === '') {
        this.docUrl = url
        return
      }
      if (this.ready) {
        const source = HomeDocSource.getInstance()
        if (source.lastHtml === this.shownHtml) {
          if (source.lastCss !== this.shownCss) {
            Logger.info('HDP', 'applyCss')
            this.applyCss(source.lastCss)
          }
          return
        }
        { let i = 0
          while (i < source.lastHtml.length && i < this.shownHtml.length && source.lastHtml[i] === this.shownHtml[i]) {
            i++
          }
          Logger.info('HDP', 'reloadDoc diff@' + i + ' A=' + source.lastHtml.substring(Math.max(0, i - 60), i + 90) + ' B=' + this.shownHtml.substring(Math.max(0, i - 60), i + 90)) }
        this.reloadDoc()
      } else {
        this.pendingReload = true
      }
    })
  }

  // 主页样式：追加在样式表之后的样式节点，同优先级后者生效（顺序与样式文件一致）
  private applyCss(css: string): void {
    this.shownCss = css
    const js = `(function(){var d=document,id='uia_live_style',s=d.getElementById(id);` +
      `if(!s){s=d.createElement('style');s.id=id;(d.head||d.documentElement).appendChild(s)}` +
      `s.textContent=${JSON.stringify(css)}})()`
    try {
      this.controller.runJavaScript(js)
    } catch (error) {
      console.error('apply home preview css failed')
    }
  }

  private reloadDoc(): void {
    Logger.info('HDP', 'loadUrl')
    try {
      this.controller.loadUrl(this.docUrl)
    } catch (error) {
      console.error('reload home preview failed')
    }
  }

  build() {
    if (this.docUrl !== '') {
      Web({ src: this.docUrl, controller: this.controller })
        .backgroundColor(Color.Transparent)
        .javaScriptAccess(true)
        .fileAccess(true)
        .zoomAccess(false)
        // 深浅色跟随应用夜间（与主页文档一致）
        .darkMode(this.settings.isNightActive() ? WebDarkMode.On : WebDarkMode.Off)
        .forceDarkAccess(false)
        .width('100%')
        .height('100%')
        .hitTestBehavior(HitTestMode.None)
        .onPageBegin((e) => {
          Logger.info('HDP', 'pageBegin ' + e.url)
        })
        .onPageEnd(() => {
          Logger.info('HDP', 'pageEnd')
          // 重载后文档即最新生成结果
          const source = HomeDocSource.getInstance()
          this.shownHtml = source.lastHtml
          this.shownCss = source.lastCss
          this.ready = true
          if (this.pendingReload) {
            this.pendingReload = false
            this.reloadDoc()
          }
        })
    }
  }
}
