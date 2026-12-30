import { showViaToastOptions } from '../components/ViaToast'
import { showViaConfirm } from '../components/ViaConfirmDialog'
import { AppSettings } from '../common/Settings'
import { AppBar, AppBarHeader } from '../components/AppBar'
import { SettingsPageMotion } from '../common/SettingsEdgeBack'

@ComponentV2
struct CssEditorPage {
  @Param home: boolean = false
  private settings: AppSettings = AppSettings.getInstance()
  private navPathStack: NavPathStack = new NavPathStack()
  private pageMotion: SettingsPageMotion = new SettingsPageMotion()
  private pageBar: AppBar = new AppBar()

  private savedCss: string = ''
  @Local cssText: string = ''

  private editorTitle(): Resource {
    return this.home ? $r('app.string.orig_et') : $r('app.string.custom_reader_css')
  }

  private saveAndExit(): void {
    if (this.cssText !== this.savedCss) {
      const saved = this.home ? this.settings.setCustomCss(this.cssText) :
        this.settings.setReaderCustomCss(this.cssText)
      if (!saved) {
        showViaToastOptions(this.getUIContext(), { message: $r('app.string.operation_failed') })
        return
      }
    }
    this.navPathStack.pop()
  }

  private confirmExit(): void {
    if (this.cssText === this.savedCss) {
      this.navPathStack.pop()
      return
    }
    showViaConfirm(this.getUIContext(), {
      title: $r('app.string.ai_unsaved_title'),
      message: $r('app.string.ai_unsaved_msg'),
      primaryButton: {
        value: $r('app.string.ai_save_and_exit'),
        action: (): void => this.saveAndExit()
      },
      secondaryButton: {
        value: $r('app.string.exit_app'),
        action: (): void => {
          this.navPathStack.pop()
        }
      }
    })
  }

  private bindAppBar(): void {
    this.pageBar.apply({
      title: this.editorTitle(),
      rightText: $r('app.string.save'),
      onBack: () => {
        this.confirmExit()
      },
      onRight: () => {
        this.saveAndExit()
      }
    })
  }

  build() {
    NavDestination() {
      Column() {
        AppBarHeader({ bar: this.pageBar })
        TextArea({ text: this.cssText, placeholder: this.editorTitle() })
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
      this.pageMotion.attach(ctx, this.getUIContext(), () => this.cssText !== this.savedCss, () => this.confirmExit())
      this.savedCss = this.home ? this.settings.customCss : this.settings.readerCustomCss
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
      this.confirmExit()
      return true
    })
    .onDisAppear(() => {
      this.pageMotion.detach()
    })
  }
}

@Builder
export function HomeCssPageBuilder() {
  CssEditorPage({ home: true })
}

@Builder
export function ReaderCssPageBuilder() {
  CssEditorPage()
}
