import { webview } from '@kit.ArkWeb'
import { emitter } from '@kit.BasicServicesKit'
import { AppSettings } from '../common/Settings'
import { HomeDocSource, homeDocSettingsSignature } from '../common/HomePageDoc'
import { HOME_FAVICON_UPDATED_EVENT_ID } from '../common/FavIcons'

// 主页文档预览：定制页内嵌，加载生成的主页文档；主页设置或收藏变化即重新加载。
// 不接收触摸，交互由定制页自身处理。
@ComponentV2
export struct HomeDocWeb {
  private controller: webview.WebviewController = new webview.WebviewController()
  private settings: AppSettings = AppSettings.getInstance()
  @Local docUrl: string = ''
  // 首个文档落定前不得 loadUrl（会被组件初始空白文档的提交 abort）
  private ready: boolean = false
  private pendingReload: boolean = false
  // 预览背景的文档开始脚本：随主页背景设置重新生成
  @Local bgScript: Array<ScriptItem> = []
  @Computed
  get docSig(): string {
    return homeDocSettingsSignature(this.settings)
  }

  // 预览当前呈现的文档结构 / 样式 / 文档背景样式（空串 = 尚未呈现）
  private shownHtml: string = ''
  private shownCss: string = ''
  private shownBgCss: string = ''
  // 当前设置对应的文档背景样式
  private bgCss: string = ''

  @Monitor('docSig')
  onDocSettingsChanged(): void {
    this.refreshBgScript()
    this.load()
  }

  aboutToAppear(): void {
    emitter.on({ eventId: HOME_FAVICON_UPDATED_EVENT_ID }, () => {
      HomeDocSource.getInstance().invalidate()
      this.load()
    })
    this.refreshBgScript()
    this.load()
  }

  // 预览 Web 的画布不透明，主页背景由文档自己绘制：
  // 文档开始时给 html 设置主页背景（背景图 + 遮罩，或自设背景色，或默认主页色）
  private refreshBgScript(): void {
    let css = ''
    if (this.settings.homeBgImage !== '') {
      const path = this.settings.homeBgImage
      const url = path.startsWith('file://') ? path : `file://${path}`
      // 遮罩叠在背景图之上
      const ratio = (Math.round(this.settings.homeBgOpacity * 2.55) / 255).toFixed(3)
      css = `html{background:linear-gradient(rgba(0,0,0,${ratio}),rgba(0,0,0,${ratio})),url("${url}") center/cover no-repeat}`
    } else {
      let color = this.settings.homeBgColor
      if (color === '') {
        try {
          const ctx = this.getUIContext().getHostContext()
          const argb: number = ctx === undefined ? 0xFFFAFAFA
            : ctx.resourceManager.getColorSync($r('app.color.home_bg').id)
          color = `#${(argb & 0xFFFFFF).toString(16).padStart(6, '0')}`
        } catch (error) {
          color = '#fafafa'
        }
      }
      css = `html{background:${this.settings.nightBlend(color)}}`
    }
    this.bgCss = css
    this.bgScript = [{ script: `try{var s=document.createElement('style');s.textContent='${css}';(document.head||document.documentElement).appendChild(s)}catch(e){}`,
      scriptRules: ['*'] }]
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
      const source = HomeDocSource.getInstance()
      // 结构与文档背景未变（仅样式变化，如拖动尺寸滑杆）：原位替换样式，不重载文档，
      // 已呈现的收藏图标保持不闪
      if (this.ready && source.lastHtml === this.shownHtml && source.lastCss !== this.shownCss
        && this.bgCss === this.shownBgCss) {
        this.applyCss(source.lastCss)
        return
      }
      if (this.ready) {
        this.reloadDoc()
      } else {
        this.pendingReload = true
      }
    })
  }

  // 把新生成的主页样式追加到文档末尾覆盖原样式表（同优先级后者生效，顺序与样式文件一致）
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
        .darkMode(WebDarkMode.On)
        .forceDarkAccess(false)
        .runJavaScriptOnDocumentStart(this.bgScript)
        .width('100%')
        .height('100%')
        .hitTestBehavior(HitTestMode.None)
        .onPageEnd(() => {
          // 重载后文档即最新生成结果
          const source = HomeDocSource.getInstance()
          this.shownHtml = source.lastHtml
          this.shownCss = source.lastCss
          this.shownBgCss = this.bgCss
          this.ready = true
          if (this.pendingReload) {
            this.pendingReload = false
            this.reloadDoc()
          }
        })
    }
  }
}
