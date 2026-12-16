import { showViaToastOptions } from './ViaToast'
import { TabStore } from '../common/TabStore'
import { AppSettings } from '../common/Settings'
import { TranslateState } from './TranslatePanel'
import { dialogTransition, dimTransition } from '../common/Transitions'
import { buildBaiduPageTranslateUrl, buildGooglePageTranslateUrl } from '../common/TranslateInject'
import { translateEngineTriggerJs } from '../common/BuiltinScripts'
import { gmSecret } from '../common/GmRuntime'

// 翻译菜单：
//   · 菜单「翻译」→ triggerTranslateEngine()：点按内置翻译脚本的 GM 菜单命令（Translate to <lang>），
//     脚本页内横幅执行整页翻译；脚本未运行（返回 "false"）时静默关闭；
//     页面 JS 停用 → 弹跳转菜单 D9()
//   · CSP 回落（postMessage action 108）→ 同一跳转菜单：百度翻译 / 谷歌翻译（新标签 URL 跳转）
@ObservedV2
export class TranslateMenuState {
  private static instance: TranslateMenuState | null = null

  static getInstance(): TranslateMenuState {
    if (TranslateMenuState.instance === null) {
      TranslateMenuState.instance = new TranslateMenuState()
    }
    return TranslateMenuState.instance
  }

  @Trace visible: boolean = false

  open(): void {
    this.visible = true
  }

  close(): void {
    this.visible = false
  }
}

@ComponentV2
export struct TranslateMenuDialog {
  private state: TranslateMenuState = TranslateMenuState.getInstance()
  private tabStore: TabStore = TabStore.getInstance()
  private settings: AppSettings = AppSettings.getInstance()

  // 非 http(s) 页 toast 提示并返回 false
  private httpGuard(): boolean {
    const tab = this.tabStore.current()
    if (!tab.url.startsWith('http://') && !tab.url.startsWith('https://')) {
      showViaToastOptions(this.getUIContext(), {
        message: $r('app.string.mark_ad_http_only')})
      return false
    }
    return true
  }

  // 百度翻译网页（新标签，to 用短语言码）
  private baiduPage(): void {
    if (!this.httpGuard()) {
      return
    }
    this.tabStore.newTabAt(buildBaiduPageTranslateUrl(this.tabStore.current().url), false)
    this.state.close()
  }

  // 谷歌翻译网页（新标签，tl 用完整语言码）
  private googlePage(): void {
    if (!this.httpGuard()) {
      return
    }
    this.tabStore.newTabAt(buildGooglePageTranslateUrl(this.tabStore.current().url), false)
    this.state.close()
  }

  // 文本翻译面板（划词翻译）
  private textPanel(): void {
    this.state.close()
    TranslateState.getInstance().open('')
  }

  build() {
    Stack({ alignContent: Alignment.Center }) {
      if (this.state.visible) {
        Column()
          .width('100%')
          .height('100%')
          .backgroundColor('rgba(0,0,0,0.2)')
          .transition(dimTransition(240))
          .onClick(() => {
            this.state.close()
          })
        Column() {
          Text($r('app.string.translate'))
            .fontSize(17)
            .fontWeight(FontWeight.Medium)
            .fontColor($r('app.color.fg'))
            .width('100%')
            .padding({ left: 20, top: 18, bottom: 8 })
          Column() {
            // JS 停用/CSP 回落弹窗仅百度、谷歌两项跳转
            this.MenuRow($r('app.string.orig_zx'), (): void => {
              this.baiduPage()
            })
            this.MenuRow($r('app.string.orig_zy'), (): void => {
              this.googlePage()
            })
          }
          .width('100%')
          .padding({ bottom: 12 })
        }
        .width('100%')
        .constraintSize({ maxHeight: '70%' })
        .borderRadius(20)
        .backgroundColor($r('app.color.menu_bg'))
        .shadow({ radius: 24, color: 'rgba(0,0,0,0.5)', offsetY: 4 })
        .transition(dialogTransition())
      }
    }
    .width('100%')
    .height('100%')
    // 弹层自身不拦截空白区之外的点击（外圈 dim 层已处理关闭）
    .hitTestBehavior(HitTestMode.Transparent)
  }

  @Builder
  MenuRow(label: Resource, action: () => void) {
    Text(label)
      .fontSize(15)
      .fontColor($r('app.color.fg'))
      .width('100%')
      .height(44)
      .padding({ left: 20, right: 20 })
      .onClick(() => {
        action()
      })
  }
}

// CSP 回落（TabWeb action 108）：弹跳转菜单
export function openTranslateMenu(): void {
  TranslateMenuState.getInstance().open()
}

// 菜单「翻译」：触发内置引擎；JS 停用或非网络页 → 跳转菜单；
// 脚本未运行（结果非 "true"）→ 静默关闭菜单
export function triggerTranslateEngine(): void {
  const state = TranslateMenuState.getInstance()
  const tabStore = TabStore.getInstance()
  const settings = AppSettings.getInstance()
  const tab = tabStore.current()
  if (!tab.url.startsWith('http://') && !tab.url.startsWith('https://')) {
    state.close()
    return
  }
  if (!settings.jsEnabled) {
    state.close()
    openTranslateMenu()
    return
  }
  tab.controller.runJavaScript(translateEngineTriggerJs(gmSecret())).then((result: string) => {
    if (result !== 'true') {
      state.close()
    }
  }).catch(() => {
    state.close()
  })
}
