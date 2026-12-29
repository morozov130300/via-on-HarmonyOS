import { ImmersiveLight } from '../common/ImmersiveLight'
import { AppSettings } from '../common/Settings'
import { AppBar, AppBarHeader } from '../components/AppBar'
import { computeDialogWidthVp } from '../components/UiaDialogCard'
import { SettingsPageMotion } from '../common/SettingsEdgeBack'
import { ViaStandardDialog, ViaStandardDialogAction } from '../components/ViaStandardDialog'

// 全屏 EditText 编辑页
// 标题 = N2「自定义阅读模式 CSS」，hint 同 N2，等宽字体 14sp，内容预填当前值；
// 工具栏唯一动作 Z=「保存」：内容有变则保存并退出，无变化直接退出；
// 返回时内容有变则弹确认（g6 提示 / nt 修改的内容未保存，是否保存？/
// sa 保存并退出 / i9 退出），无变化直接退出
@ComponentV2
export struct ReaderCssPage {
  private settings: AppSettings = AppSettings.getInstance()
  private navPathStack: NavPathStack = new NavPathStack()
  private pageMotion: SettingsPageMotion = new SettingsPageMotion()
  private pageBar: AppBar = new AppBar()
  @Local cssText: string = ''
  @Local savedCss: string = ''
  private unsavedDialogId: number = -1

  private bindAppBar(): void {
    this.pageBar.apply({
      title: $r('app.string.custom_reader_css'),
      rightText: $r('app.string.save'),
      onBack: () => {
        this.onExitRequested()
      },
      onRight: () => {
        this.saveAndExit()
      }
    })
  }

  private isUnchanged(): boolean {
    return this.cssText === this.savedCss
  }

  // 保存并退出（无变化时不写存储直接退出）
  private saveAndExit(): void {
    if (!this.isUnchanged()) {
      this.settings.setReaderCustomCss(this.cssText)
    }
    this.navPathStack.pop()
  }

  // 返回时内容有变则弹确认
  private onExitRequested(): void {
    if (this.isUnchanged()) {
      this.navPathStack.pop()
      return
    }
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.UnsavedDialog()
      },
      isModal: true,
      backgroundColor: ImmersiveLight.hostColor,
      systemMaterial: ImmersiveLight.current?.dialog,
      autoCancel: true,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.unsavedDialogId = dialogId
    }).catch(() => {
      console.error('open unsaved css dialog failed')
    })
  }

  private closeUnsavedDialog(): void {
    if (this.unsavedDialogId < 0) {
      return
    }
    this.getUIContext().getPromptAction().closeCustomDialog(this.unsavedDialogId)
    this.unsavedDialogId = -1
  }

  // 未保存确认弹窗：提示「修改的内容未保存，是否保存？」
  // 「保存并退出」「退出」双按钮，卡片样式
  @Builder
  UnsavedDialog() {
    ViaStandardDialog({
      systemBacked: true,
      title: $r('app.string.ai_unsaved_title'),
      actions: this.unsavedDialogActions()
    }) {
      Column() {
        Text($r('app.string.ai_unsaved_msg'))
          .fontSize(14)
          .fontColor($r('app.color.fg'))
          .lineHeight(21)
          .width('100%')
          .padding({ left: 16, right: 16, top: 8, bottom: 8 })
      }
    }
  }

  private unsavedDialogActions(): ViaStandardDialogAction[] {
    const actions: ViaStandardDialogAction[] = []
    const exit = new ViaStandardDialogAction()
    exit.label = $r('app.string.exit_app')
    exit.action = (): void => {
      this.closeUnsavedDialog()
      this.navPathStack.pop()
    }
    actions.push(exit)
    const save = new ViaStandardDialogAction()
    save.label = $r('app.string.ai_save_and_exit')
    save.action = (): void => {
      this.closeUnsavedDialog()
      this.saveAndExit()
    }
    actions.push(save)
    return actions
  }

  build() {
    NavDestination() {
      Column() {
        AppBarHeader({ bar: this.pageBar })

        // 多行输入框，gravity top，14sp，
        // code=true → 等宽字体，pad 16，hint = N2 文案
        TextArea({ text: this.cssText, placeholder: $r('app.string.custom_reader_css') })
          .width('100%')
          .layoutWeight(1)
          .fontSize(14)
          .fontFamily('monospace')
          .fontColor($r('app.color.fg'))
          .placeholderColor($r('app.color.dialog_hint'))
          .backgroundColor(Color.Transparent)
          .padding(16)
          .align(Alignment.Top)
          .onChange((value: string) => {
            this.cssText = value
          })
      }
      .width('100%')
      .height('100%')
    }
    .backgroundColor($r('app.color.page_bg'))
    .gestureModifier(this.pageMotion)
    .hideTitleBar(true)
    .translate({ x: this.pageMotion.x })
    .clipShape(this.pageMotion.clip)
    .customTransition(this.pageMotion.transition)
    .onReady((ctx: NavDestinationContext) => {
      this.navPathStack = ctx.pathStack
      this.pageMotion.attach(ctx, this.getUIContext())
      this.savedCss = this.settings.readerCustomCss
      this.cssText = this.savedCss
      this.bindAppBar()
    })
    .onWillAppear(() => {
      this.bindAppBar()
    })
    .onShown(() => {
      this.bindAppBar()
    })
    .onBackPressed(() => {
      this.onExitRequested()
      return true
    })
    .onDisAppear(() => {
      this.pageMotion.detach()
    })
  }
}

@Builder
export function ReaderCssPageBuilder() {
  ReaderCssPage()
}
