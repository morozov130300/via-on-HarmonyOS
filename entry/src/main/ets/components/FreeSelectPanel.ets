import { pasteboard } from '@kit.BasicServicesKit'
import { TabStore } from '../common/TabStore'
import { AppSettings } from '../common/Settings'
import { buildSearchUrl } from '../common/SearchEngines'
import { TranslateState } from './TranslatePanel'
import { dialogTransition, dimTransition } from '../common/Transitions'
import { freeSelectCancelJs } from '../common/FreeSelect'

// v7.5.0 对齐（原版 7.5.0 layout/t.xml 重写形态 + FreeSelectController）：
// 自由复制底部面板——标题 + 可选中/可复制的文本区 + 文字按钮（复制/翻译/搜索/退出）。
// 文本区 Text 使用 copyOption(InApp) 等价原版 android:textIsSelectable。
@ObservedV2
export class FreeSelectState {
  private static instance: FreeSelectState | null = null

  static getInstance(): FreeSelectState {
    if (FreeSelectState.instance === null) {
      FreeSelectState.instance = new FreeSelectState()
    }
    return FreeSelectState.instance
  }

  @Trace visible: boolean = false
  @Trace text: string = ''

  open(text: string): void {
    this.text = text
    this.visible = true
  }

  close(): void {
    this.visible = false
    this.text = ''
    // 模式仍在页面待选状态时解除监听
    cancelFreeSelectOnCurrentTab()
  }
}

function cancelFreeSelectOnCurrentTab(): void {
  try {
    const tab = TabStore.getInstance().current()
    tab.controller.runJavaScript(freeSelectCancelJs()).catch(() => {
    })
  } catch (error) {
  }
}

@ComponentV2
export struct FreeSelectPanel {
  private state: FreeSelectState = FreeSelectState.getInstance()
  private tabStore: TabStore = TabStore.getInstance()
  private settings: AppSettings = AppSettings.getInstance()

  private copyText(): void {
    try {
      const data = pasteboard.createData(pasteboard.MIMETYPE_TEXT_PLAIN, this.state.text)
      pasteboard.getSystemPasteboard().setData(data).catch(() => {
      })
      this.getUIContext().getPromptAction().showToast({
        message: $r('app.string.copied'), duration: 1500
      })
    } catch (error) {
      console.error('free select copy failed')
    }
  }

  // 原版 k6.C → Ua(str,false,true)：划词搜索（新标签）
  private searchText(): void {
    const text = this.state.text
    this.state.close()
    if (text === '') {
      return
    }
    const url = buildSearchUrl(this.settings.engineKey, this.settings.activeEngineTemplate(), text)
    this.tabStore.newTabAt(url, false)
  }

  private translateText(): void {
    const text = this.state.text
    this.state.close()
    TranslateState.getInstance().open(text)
  }

  build() {
    Stack({ alignContent: Alignment.Bottom }) {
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
          // 原版 t.xml fk：标题
          Text($r('app.string.free_select'))
            .fontSize(16)
            .fontWeight(FontWeight.Medium)
            .fontColor($r('app.color.fg'))
            .width('100%')
            .padding({ left: 16, right: 16, top: 14, bottom: 4 })
          // 原版 t.xml f9：ScrollView 内 textIsSelectable 文本区
          Scroll() {
            Text(this.state.text)
              .fontSize(14)
              .fontColor($r('app.color.fg'))
              .copyOption(CopyOptions.InApp)
              .width('100%')
              .padding({ left: 16, right: 16, top: 8, bottom: 8 })
          }
          .width('100%')
          .constraintSize({ maxHeight: 240 })
          .align(Alignment.Top)
          // 原版 t.xml 底部按钮行：文字按钮（ep/eo/eq）
          Row() {
            TextButton({
              label: $r('app.string.copy'),
              action: (): void => {
                this.copyText()
              }
            })
            Blank()
            TextButton({
              label: $r('app.string.translate'),
              action: (): void => {
                this.translateText()
              }
            })
            TextButton({
              label: $r('app.string.search'),
              action: (): void => {
                this.searchText()
              }
            })
            TextButton({
              label: $r('app.string.exit_app'),
              action: (): void => {
                this.state.close()
              }
            })
          }
          .width('100%')
          .padding({ left: 16, right: 16, top: 6, bottom: 14 })
        }
        .width('100%')
        .borderRadius({ topLeft: 20, topRight: 20 })
        .backgroundColor($r('app.color.menu_bg'))
        .transition(dialogTransition())
      }
    }
    .width('100%')
    .height('100%')
    .hitTestBehavior(HitTestMode.Transparent)
  }
}

// 原版 t.xml 文字按钮（style/y：无背景、强调色文字）
@ComponentV2
struct TextButton {
  @Param label: Resource = $r('app.string.copy')
  @Event action: () => void = () => {}

  build() {
    Text(this.label)
      .fontSize(14)
      .fontColor($r('app.color.accent'))
      .padding({ left: 12, right: 12, top: 8, bottom: 8 })
      .onClick(() => {
        this.action()
      })
  }
}
