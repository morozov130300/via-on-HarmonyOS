import { EdgeStretch } from '../common/EdgeStretch'
import { AppSettings } from '../common/Settings'
import { SSL_ROWS, SslRow } from '../common/SslWhitelist'
import { AppBar, AppBarHeader } from '../components/AppBar'
import { SettingsPageMotion } from '../common/SettingsEdgeBack'
import { SettingRadioRow } from '../components/SettingRows'
import { showViaConfirm } from '../components/ViaConfirmDialog'

@ComponentV2
export struct SslWhitelistPage {
  private readonly edgeStretch: EdgeStretch = new EdgeStretch(this.getUIContext())
  private navPathStack: NavPathStack = new NavPathStack()
  private pageMotion: SettingsPageMotion = new SettingsPageMotion()
  private pageBar: AppBar = new AppBar()
  @Local settings: AppSettings = AppSettings.getInstance()

  private bindAppBar(): void {
    this.pageBar.apply({
      title: $r('app.string.ignore_ssl_warning'),
      rightText: $r('app.string.orig_k9'),
      onBack: () => {
        this.navPathStack.pop()
      },
      onRight: () => {
        this.openHelpDialog()
      }
    })
  }

  build() {
    NavDestination() {
      Column() {
        AppBarHeader({ bar: this.pageBar })
        Scroll(this.edgeStretch.scroller) {
          Column() {
            ForEach(SSL_ROWS, (row: SslRow) => {
              SettingRadioRow({
                rowLabel: row.label,
                compact: false,
                isSelected: (this.settings.sslWarningMask & row.bit) !== 0,
                searchId: `ssl_warning_${row.bit}`,
                onTapRow: (): void => this.settings.toggleSslWarning(row.bit)
              })
            }, (row: SslRow): string => `${row.bit}`)
          }
          .width('100%')
          .padding({ bottom: 20 })
        }
        .attributeModifier(this.edgeStretch)
        .width('100%')
        .layoutWeight(1)
        .align(Alignment.Top)
      }
      .width('100%')
      .height('100%')
    }
    .backgroundColor($r('app.color.page_bg'))
    .hideTitleBar(true)
    .gestureModifier(this.pageMotion)
    .translate({ x: this.pageMotion.x })
    .clipShape(this.pageMotion.clip)
    .customTransition(this.pageMotion.transition)
    .onReady((ctx: NavDestinationContext) => {
      this.navPathStack = ctx.pathStack
      this.pageMotion.attach(ctx, this.getUIContext())
      this.bindAppBar()
    })
    .onWillAppear(() => {
      this.bindAppBar()
    })
    .onShown(() => {
      this.bindAppBar()
    })
    .onDisAppear(() => {
      this.pageMotion.detach()
    })
  }

  private openHelpDialog(): void {
    showViaConfirm(this.getUIContext(), {
      title: $r('app.string.ignore_ssl_warning'),
      message: $r('app.string.orig_n_'),
      confirm: { value: $r('app.string.confirm') }
    })
  }
}

@Builder
export function SslWhitelistPageBuilder() {
  SslWhitelistPage()
}
