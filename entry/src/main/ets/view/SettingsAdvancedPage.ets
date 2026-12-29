import { ImmersiveLight } from '../common/ImmersiveLight'
import { EdgeStretch } from '../common/EdgeStretch'
import { consumeSearchTarget, SearchTargetHost } from '../common/SettingsSearchLocator'
import { AppSettings } from '../common/Settings'
import { showViaConfirm } from '../components/ViaConfirmDialog'
import { computeDialogWidthVp } from '../components/UiaDialogCard'
import { BEZIER_0202_CURVE } from '../common/Transitions'
import { ViaStandardDialog } from '../components/ViaStandardDialog'
import { UiaDialogButton } from '../components/UiaDialogButton'
import { SettingNavRow, SettingCheckRow, SettingCheckControl } from '../components/SettingRows'
import { AppBar, AppBarHeader } from '../components/AppBar'
import { SettingsPageMotion } from '../common/SettingsEdgeBack'

@ComponentV2
export struct SettingsAdvancedPage {
  @Local settings: AppSettings = AppSettings.getInstance()
  private navPathStack: NavPathStack = new NavPathStack()
  private pageMotion: SettingsPageMotion = new SettingsPageMotion()
  private pageBar: AppBar = new AppBar()
  @Local sslAck: boolean = false
  // 未勾选知情选项时，复选框行的水平抖动位移（0→24vp→0，280ms，重复两次）
  @Local sslAckShake: number = 0
  private sslDialogId: number = -1


  private bindAppBar(): void {
    this.pageBar.apply({
      title: $r('app.string.advanced'),
      onBack: () => {
        this.navPathStack.pop()
      }
    })
  }

  private scroller: Scroller = new Scroller()
  private readonly edgeStretch: EdgeStretch = new EdgeStretch(this.getUIContext(), { scroller: this.scroller })
  // 搜索定位高亮（页级 overlay，SettingsSearchLocator 触发）
  @Local hlX: number = 0
  @Local hlY: number = 0
  @Local hlW: number = 0
  @Local hlH: number = 0
  @Local hlAlpha: number = 0

  // alpha 85→25→85→0 共 1800ms，四段各 450ms
  showHighlight(x: number, y: number, w: number, h: number): void {
    this.hlX = x
    this.hlY = y
    this.hlW = w
    this.hlH = h
    this.hlAlpha = 0.333
    this.getUIContext().animateTo({ duration: 450, curve: Curve.Linear }, () => {
      this.hlAlpha = 0.098
    })
    setTimeout(() => {
      this.getUIContext().animateTo({ duration: 450, curve: Curve.Linear }, () => {
        this.hlAlpha = 0.333
      })
    }, 450)
    setTimeout(() => {
      this.getUIContext().animateTo({ duration: 450, curve: Curve.Linear }, () => {
        this.hlAlpha = 0
      })
    }, 900)
    setTimeout(() => {
      this.hlAlpha = 0
      this.hlH = 0
    }, 1800)
  }

  // 高亮：18dp 圆角矩形，颜色随主题亮暗（base/dark 双色资源）
  @Builder
  HlBox() {
    if (this.hlH > 0) {
      Rect()
        .width(this.hlW)
        .height(this.hlH)
        .radius(18)
        .fill($r('app.color.search_highlight'))
        .opacity(this.hlAlpha)
        .position({ x: this.hlX, y: this.hlY })
    }
  }

  private consumeTarget(params: string): void {
    const host = new SearchTargetHost(this.scroller, (x: number, y: number, w: number, h: number): void => {
      this.showHighlight(x, y, w, h)
    })
    consumeSearchTarget(this.getUIContext(), params, host, 'searchScroll_SettingsAdvancedPage', 'searchRoot_SettingsAdvancedPage')
  }

  build() {
    NavDestination() {
      Column() {
        AppBarHeader({ bar: this.pageBar })
        Scroll(this.scroller) {
          Column() {
            SettingCheckRow({
              rowLabel: $r('app.string.orig_jr'), searchId: 'ssi_z_9',
              labelFontSize: 14,
              isChecked: this.settings.forceZoom,
              onCheckRow: (isOn: boolean) => {
                this.settings.setForceZoom(isOn)
              }
            })
            SettingCheckRow({
              rowLabel: $r('app.string.auto_sniff_button'), searchId: 'ssi_z_1',
              labelFontSize: 14,
              isChecked: this.settings.autoSniffButton,
              onCheckRow: (isOn: boolean) => {
                this.settings.setAutoSniffButton(isOn)
              }
            })
            SettingCheckRow({
              rowLabel: $r('app.string.allow_web_debug'), searchId: 'ssi_z_3',
              labelFontSize: 14,
              isChecked: this.settings.allowDebugWeb,
              onCheckRow: (isOn: boolean) => {
                this.toggleDebugWeb(isOn)
              }
            })
            SettingCheckRow({
              rowLabel: $r('app.string.disable_custom_tabs'), searchId: 'ssi_z_7',
              rowDesc: $r('app.string.disable_custom_tabs_desc'),
              labelFontSize: 14,
              secondaryTextSpacing: 0,
              isChecked: this.settings.disableCustomTabs,
              onCheckRow: (isOn: boolean): void => {
                this.settings.setDisableCustomTabs(isOn)
              }
            })
            SettingNavRow({
              rowLabel: $r('app.string.ignore_ssl_warning'), searchId: 'ssi_z_6',
              rowDesc: $r('app.string.orig_yx'),
              secondaryTextSpacing: 0,
              onTapRow: () => {
                this.onSslRowTap()
              }
            })
          }
          .width('100%')
        }
        .attributeModifier(this.edgeStretch)
        .width('100%')
        .layoutWeight(1)
        .align(Alignment.Top)
        .id('searchScroll_SettingsAdvancedPage')
      }
      .width('100%')
      .height('100%')
    }
    .backgroundColor(AppSettings.getInstance().isShowSettingsBackground()
      ? Color.Transparent : $r('app.color.page_bg'))
    .hideTitleBar(true)
    .gestureModifier(this.pageMotion)
    .id('searchRoot_SettingsAdvancedPage')
    .overlay(this.HlBox(), { align: Alignment.TopStart })
    .translate({ x: this.pageMotion.x })
    .clipShape(this.pageMotion.clip)
    .customTransition(this.pageMotion.transition)
    .onReady((ctx: NavDestinationContext) => {
      this.navPathStack = ctx.pathStack
      this.pageMotion.attach(ctx, this.getUIContext())
      this.consumeTarget(typeof ctx.pathInfo.param === 'string' ? ctx.pathInfo.param : '')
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

  // 开启「允许调试网页」后弹说明对话框
  private toggleDebugWeb(isOn: boolean): void {
    this.settings.setAllowDebugWeb(isOn)
    if (isOn) {
      showViaConfirm(this.getUIContext(), {
        title: $r('app.string.allow_web_debug'),
        message: $r('app.string.orig_a1o'),
        confirm: { value: $r('app.string.confirm') }
      })
    }
  }

  private onSslRowTap(): void {
    if (this.settings.sslWarningMask !== 0) {
      this.openSslWhitelist()
    } else {
      this.showSslWarningDialog()
    }
  }

  private openSslWhitelist(): void {
    this.navPathStack.pushPathByName('sslWhitelist', '', true)
  }

  // 「忽略 SSL 证书警告」说明对话框（复选框「我了解这可能导致连接不安全」默认不勾）
  private showSslWarningDialog(): void {
    this.sslAck = false
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.SslDialog()
      },
      isModal: true,
      backgroundColor: ImmersiveLight.hostColor,
      systemMaterial: ImmersiveLight.current?.dialog,
      autoCancel: true,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.sslDialogId = dialogId
    }).catch(() => {
      console.error('open ssl dialog failed')
    })
  }

  private closeSslDialog(): void {
    if (this.sslDialogId < 0) {
      return
    }
    this.getUIContext().getPromptAction().closeCustomDialog(this.sslDialogId)
    this.sslDialogId = -1
  }

  // 0→24vp→0，每轮 280ms，共三轮
  private shakeSslAcknowledgement(): void {
    this.getUIContext().keyframeAnimateTo({ iterations: 3 }, [
      { duration: 140, curve: BEZIER_0202_CURVE, event: () => { this.sslAckShake = 24 } },
      { duration: 140, curve: BEZIER_0202_CURVE, event: () => { this.sslAckShake = 0 } }
    ])
  }

  @Builder
  SslDialog() {
    ViaStandardDialog({ systemBacked: true, title: $r('app.string.ignore_ssl_warning') }) {
      Column() {
        Scroll() {
          Text($r('app.string.orig_n_'))
            .fontSize(14)
            .fontColor($r('app.color.fg'))
            .lineHeight(21)
            .width('100%')
            .padding({ left: 16, right: 16, top: 8, bottom: 8 })
        }
        .constraintSize({ maxHeight: '50%' })
        Row({ space: 12 }) {
          SettingCheckControl({
            isChecked: this.sslAck,
            onChange: (checked: boolean): void => { this.sslAck = checked }
          })
          Text($r('app.string.orig_yw'))
            .fontSize(14)
            .fontColor($r('app.color.fg'))
            .layoutWeight(1)
        }
        .width('100%')
        .constraintSize({ minHeight: 48 })
        .alignItems(VerticalAlign.Center)
        .padding({ left: 16, right: 16 })
        .onClick((): void => {
          this.sslAck = !this.sslAck
        })
        .translate({ x: this.sslAckShake })
        Row() {
          Blank().layoutWeight(1)
          UiaDialogButton({
            label: $r('app.string.cancel'),
            onAction: (): void => this.closeSslDialog()
          })
          UiaDialogButton({
            label: $r('app.string.confirm'),
            onAction: (): void => {
              if (!this.sslAck) {
                this.shakeSslAcknowledgement()
                return
              }
              this.closeSslDialog()
              this.openSslWhitelist()
            }
          })
        }
        .width('100%')
        .margin({ top: 12 })
      }
    }
  }
}

@Builder
export function SettingsAdvancedPageBuilder() {
  SettingsAdvancedPage()
}
