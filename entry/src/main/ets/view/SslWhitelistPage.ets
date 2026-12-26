import { AppSettings } from '../common/Settings'
import { SSL_BIT_UNTRUSTED, SSL_BIT_DATE_INVALID, SSL_BIT_ID_MISMATCH, SSL_BIT_INVALID } from '../common/SslWhitelist'
import { AppBar, AppBarSpacer } from '../components/AppBar'
import { buildNavSlide } from './PageTransitions'
import { SettingsEdgeBackTracker } from '../common/SettingsEdgeBack'
import { VIEW_DRAG_CURVE } from '../common/SwipeBackGesture'
import { BusinessError } from '@kit.BasicServicesKit'
import { computeDialogWidthVp } from '../components/UiaDialogCard'
import { dialogTransition } from '../common/Transitions'

// 仅列出 Web 组件能独立报告的错误类型。

export class SslRow {
  readonly bit: number
  readonly label: string

  constructor(bit: number, label: string) {
    this.bit = bit
    this.label = label
  }

  static rows(): SslRow[] {
    return [
      new SslRow(SSL_BIT_UNTRUSTED, '证书不受信任'),
      new SslRow(SSL_BIT_DATE_INVALID, '证书日期无效（含已过期或尚未生效）'),
      new SslRow(SSL_BIT_ID_MISMATCH, '证书域名与网站域名不匹配'),
      new SslRow(SSL_BIT_INVALID, '证书无效')
    ]
  }
}

@ComponentV2
export struct SslWhitelistPage {
  private navPathStack: NavPathStack = new NavPathStack()
  private settingsEdgeBackTracker: SettingsEdgeBackTracker = new SettingsEdgeBackTracker()
  // 左右推入转场：本页横向偏移由转场 delegate 驱动
  @Local slideOffset: string = '0'
  @Local settings: AppSettings = AppSettings.getInstance()
  @Local helpDialogId: number = -1

  private bindAppBar(): void {
    AppBar.show({
      title: $r('app.string.ignore_ssl_warning'),
      rightText: $r('app.string.orig_k9'),
      onBack: () => {
        this.navPathStack.pop()
      },
      onRight: () => {
        this.openHelpDialog()
      }
    }, this)
  }

  build() {
    NavDestination() {
      Column() {
        AppBarSpacer()
        Scroll() {
          Column() {
            ForEach(SslRow.rows(), (row: SslRow) => {
              Row({ space: 12 }) {
                Column() {
                  Text(row.label)
                    .fontSize(15)
                    .fontColor($r('app.color.fg'))
                    .maxLines(2)
                    .textOverflow({ overflow: TextOverflow.Ellipsis })
                }
                .alignItems(HorizontalAlign.Start)
                .layoutWeight(1)
                Circle({ width: 20, height: 20 })
                  .fill((this.settings.sslWarningMask & row.bit) === row.bit ? $r('app.color.accent') : Color.Transparent)
                  .stroke((this.settings.sslWarningMask & row.bit) === row.bit ? $r('app.color.accent') : $r('app.color.fg_secondary'))
                  .strokeWidth(1.5)
              }
              .width('100%')
              .padding({ left: 16, right: 16, top: 20, bottom: 20 })
              .alignItems(VerticalAlign.Center)
              .onClick(() => {
                this.settings.toggleSslWarning(row.bit)
              })
            }, (row: SslRow) => `${row.bit}`)
          }
          .width('100%')
          .padding({ bottom: 20 })
        }
        .width('100%')
        .layoutWeight(1)
        .align(Alignment.Top)
      }
      .width('100%')
      .height('100%')
    }
    .backgroundColor($r('app.color.page_bg'))
    .hideTitleBar(true)
    .gesture(PanGesture({ fingers: 1, direction: PanDirection.Horizontal, distance: 44 })
      .onActionStart((event: GestureEvent): void => {
        this.settingsEdgeBackTracker.onPanStart(event)
      })
      .onActionUpdate((event: GestureEvent): void => {
        const progress: number = this.settingsEdgeBackTracker.onPanUpdate(event)
        if (progress >= 0) {
          this.slideOffset = `${progress * this.settingsEdgeBackTracker.width()}`
        }
      })
      .onActionEnd((event: GestureEvent): void => {
        const commit: boolean = this.settingsEdgeBackTracker.onPanEnd(event)
        if (commit) {
          this.navPathStack.pop()
          return
        }
        // 未提交：按 b0/d 的结算时长与五次方曲线回弹
        const duration: number = this.settingsEdgeBackTracker.settleDuration(false, event.velocityX)
        this.getUIContext().animateTo({ duration: duration, curve: VIEW_DRAG_CURVE }, () => {
          this.slideOffset = '0'
        })
      })
      .onActionCancel((): void => {
        const duration: number = this.settingsEdgeBackTracker.onPanCancel()
        this.getUIContext().animateTo({ duration: duration, curve: VIEW_DRAG_CURVE }, () => {
          this.slideOffset = '0'
        })
      }))
    .translate({ x: this.slideOffset })
    // 转场时长 220ms、accelerate_decelerate，改用鸿蒙原生 NavDestination 转场接口
    .customTransition((operation: NavigationOperation, isEnter: boolean):
      Array<NavDestinationTransition> | undefined => {
      return buildNavSlide(this.getUIContext(), operation, isEnter, (value: string): void => {
        this.slideOffset = value
      })
    })
    .onReady((ctx: NavDestinationContext) => {
      this.navPathStack = ctx.pathStack
      this.bindAppBar()
    })
    .onWillAppear(() => {
      this.bindAppBar()
    })
    .onShown(() => {
      this.bindAppBar()
    })
    .onWillDisappear(() => {
      AppBar.maybeHide(this)
    })
  }

  // a3()：工具栏 k9 帮助 → d0(yv).I(n_).V(ok).f0()
  private openHelpDialog(): void {
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.HelpDialog()
      },
      isModal: true,
      backgroundColor: Color.Transparent,
      autoCancel: true,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.helpDialogId = dialogId
    }).catch((error: BusinessError) => {
      console.error(`open ssl help dialog failed: ${error.message}`)
    })
  }

  @Builder
  HelpDialog() {
    Column() {
      Text($r('app.string.ignore_ssl_warning'))
        .fontSize(16)
        .fontWeight(FontWeight.Bold)
        .fontColor($r('app.color.fg'))
        .maxLines(1)
        .width('100%')
        .padding({ top: 8, bottom: 8 })
        .margin({ left: 16, right: 16, bottom: 6 })
      Scroll() {
        Text($r('app.string.orig_n_'))
          .fontSize(14)
          .fontColor($r('app.color.fg_secondary'))
          .width('100%')
      }
      .constraintSize({ maxHeight: 360 })
      .margin({ left: 16, right: 16 })
      Row() {
        Blank()
        Text($r('app.string.confirm'))
          .fontSize(14)
          .fontColor($r('app.color.dialog_action'))
          .textAlign(TextAlign.Center)
          .constraintSize({ minWidth: 56 })
          .padding(16)
          .onClick(() => {
            this.closeHelpDialog()
          })
      }
      .width('100%')
      .margin({ left: 16, right: 16 })
    }
    .width('100%')
    .padding({ top: 12, bottom: 12 })
    .backgroundColor($r('app.color.dialog_bg'))
    .borderRadius(18)
    .border({ width: 1, color: $r('app.color.dialog_border') })
    .transition(dialogTransition())
  }

  private closeHelpDialog(): void {
    if (this.helpDialogId < 0) {
      return
    }
    this.getUIContext().getPromptAction().closeCustomDialog(this.helpDialogId)
    this.helpDialogId = -1
  }
}

@Builder
export function SslWhitelistPageBuilder() {
  SslWhitelistPage()
}
