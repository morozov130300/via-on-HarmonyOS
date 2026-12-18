import { consumeSearchTarget, SearchTargetHost } from '../common/SettingsSearchLocator'
import { AppSettings } from '../common/Settings'
import { showViaConfirm } from '../components/ViaConfirmDialog'
import { SslWhitelistStore } from '../common/SslWhitelist'
import { common } from '@kit.AbilityKit'
import { BusinessError } from '@kit.BasicServicesKit'
import { computeDialogWidthVp } from '../components/UiaDialogCard'
import { dialogTransition } from '../common/Transitions'
import { SettingNavRow, SettingCheckRow } from '../components/SettingRows'
import { AppBar, AppBarSpacer } from '../components/AppBar'
import { buildNavSlide } from './PageTransitions'
import { SettingsEdgeBackTracker } from '../common/SettingsEdgeBack'
import { VIEW_DRAG_CURVE } from '../common/SwipeBackGesture'

@ComponentV2
export struct SettingsAdvancedPage {
  private settings: AppSettings = AppSettings.getInstance()
  private sslStore: SslWhitelistStore = SslWhitelistStore.getInstance()
  private navPathStack: NavPathStack = new NavPathStack()
  private settingsEdgeBackTracker: SettingsEdgeBackTracker = new SettingsEdgeBackTracker()
  // 左右推入转场：本页横向偏移由转场 delegate 驱动
  @Local slideOffset: string = '0'
  @Local sslAck: boolean = false
  // 确认钮未勾选时的水平抖动位移（±24dp/280ms ×2 反转）
  @Local sslConfirmShake: number = 0
  private sslDialogId: number = -1

  aboutToAppear(): void {
    const context = this.getUIContext().getHostContext() as common.Context
    this.sslStore.init(context)
  }

  private bindAppBar(): void {
    AppBar.show({
      title: $r('app.string.advanced'),
      onBack: () => {
        this.navPathStack.pop()
      }
    }, this)
  }

  private scroller: Scroller = new Scroller()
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
        AppBarSpacer()
        Scroll(this.scroller) {
          Column() {
            SettingCheckRow({
              rowLabel: $r('app.string.data_saver'), searchId: 'ssi_z_4',
              rowDesc: $r('app.string.data_saver_desc'),
              isChecked: this.settings.dataSaver,
              onCheckRow: (isOn: boolean) => {
                this.settings.setDataSaver(isOn)
              }
            })
            SettingCheckRow({
              rowLabel: $r('app.string.auto_sniff_button'), searchId: 'ssi_z_1',
              isChecked: this.settings.autoSniffButton,
              onCheckRow: (isOn: boolean) => {
                this.settings.setAutoSniffButton(isOn)
              }
            })
            SettingCheckRow({
              rowLabel: $r('app.string.allow_web_debug'), searchId: 'ssi_z_3',
              isChecked: this.settings.allowDebugWeb,
              onCheckRow: (isOn: boolean) => {
                this.toggleDebugWeb(isOn)
              }
            })
            SettingCheckRow({
              rowLabel: $r('app.string.disable_safe_browsing'), searchId: 'ssi_z_5',
              rowDesc: $r('app.string.orig_yo'),
              isChecked: this.settings.disableSafeBrowsing,
              onCheckRow: (isOn: boolean) => {
                this.settings.setDisableSafeBrowsing(isOn)
              }
            })
            // 行摘要固定「请小心，忽略 SSL 证书警告可能会使网站的连接不安全」；
            // 点击 → 白名单空时弹窗（标题 + 正文 + 复选框默认不勾 + ok/cancel），
            // 确定后进入 SSL 白名单页；本端白名单机制以全局开关落地（TabWeb 消费）
            SettingNavRow({
              rowLabel: $r('app.string.ignore_ssl_warning'), searchId: 'ssi_z_6',
              rowValue: $r('app.string.orig_yx'),
              onTapRow: () => {
                this.onSslRowTap()
              }
            })
          }
          .width('100%')
        }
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
        // 未提交：按结算时长与五次方曲线回弹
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
    .id('searchRoot_SettingsAdvancedPage')
    .overlay(this.HlBox(), { align: Alignment.TopStart })
    .translate({ x: this.slideOffset })
    // 左右推入转场（时长 220ms、加速减速曲线）——改用鸿蒙原生 NavDestination 转场接口
    .customTransition((operation: NavigationOperation, isEnter: boolean):
      Array<NavDestinationTransition> | undefined => {
      return buildNavSlide(this.getUIContext(), operation, isEnter, (value: string): void => {
        this.slideOffset = value
      })
    })
    .onReady((ctx: NavDestinationContext) => {
      this.navPathStack = ctx.pathStack
      this.consumeTarget(typeof ctx.pathInfo.param === 'string' ? ctx.pathInfo.param : '')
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

  // 开启「允许调试网页」后弹说明对话框
  private toggleDebugWeb(isOn: boolean): void {
    this.settings.setAllowDebugWeb(isOn)
    if (isOn) {
      showViaConfirm(this.getUIContext(), {
        title: $r('app.string.allow_web_debug'),
        message: $r('app.string.orig_a1o'),
        confirm: {
          value: $r('app.string.confirm'),
          action: () => {
          }
        }
      })
    }
  }

  //   掩码非 0 → 直接进白名单页；
  //   否则 → 弹「忽略 SSL 证书警告」说明对话框（复选框默认不勾，确认进白名单页）。
  // 掩码读工程已持久化的 ignoredsslwarning（SslWhitelistStore.mask，与 Settings.ets 同库 uia_settings）
  private onSslRowTap(): void {
    const context = this.getUIContext().getHostContext() as common.Context
    this.sslStore.init(context).then(() => {
      if (this.sslStore.mask !== 0) {
        this.openSslWhitelist()
      } else {
        this.showSslWarningDialog()
      }
    }).catch((error: BusinessError) => {
      console.error(`read ssl whitelist mask failed: ${error.message}`)
      this.showSslWarningDialog()
    })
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
      backgroundColor: Color.Transparent,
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

  // ±24dp、280ms、×2 反转的水平抖动
  private shakeSslConfirm(): void {
    this.getUIContext().keyframeAnimateTo({ iterations: 2 }, [
      { duration: 70, curve: Curve.Linear, event: () => { this.sslConfirmShake = -24 } },
      { duration: 70, curve: Curve.Linear, event: () => { this.sslConfirmShake = 24 } },
      { duration: 70, curve: Curve.Linear, event: () => { this.sslConfirmShake = -12 } },
      { duration: 70, curve: Curve.Linear, event: () => { this.sslConfirmShake = 0 } }
    ])
  }

  @Builder
  SslDialog() {
    Column() {
      Text($r('app.string.ignore_ssl_warning'))
        .fontSize(16)
        .fontWeight(FontWeight.Bold)
        .fontColor($r('app.color.fg'))
        .maxLines(1)
        .textOverflow({ overflow: TextOverflow.Ellipsis })
        .width('100%')
        .padding({ left: 16, right: 16, top: 8, bottom: 8 })
        .margin({ bottom: 6 })
      Text($r('app.string.orig_n_'))
        .fontSize(14)
        .fontColor($r('app.color.fg'))
        .lineHeight(21)
        .width('100%')
        .padding({ left: 16, right: 16, top: 8, bottom: 8 })
      // 复选框默认不勾
      Row({ space: 12 }) {
        Checkbox()
          .select(this.sslAck)
          .selectedColor($r('app.color.accent'))
          .onChange((value: boolean) => {
            this.sslAck = value
          })
        Text($r('app.string.orig_yw'))
          .fontSize(14)
          .fontColor($r('app.color.fg'))
          .layoutWeight(1)
      }
      .width('100%')
      .height(48)
      .alignItems(VerticalAlign.Center)
      .padding({ left: 16, right: 16 })
      .onClick(() => {
        this.sslAck = !this.sslAck
      })
      Row() {
        Blank()
        Text($r('app.string.cancel'))
          .fontSize(14)
          .fontColor($r('app.color.dialog_action'))
          .textAlign(TextAlign.Center)
          .constraintSize({ minWidth: 56 })
          .padding(16)
          .onClick(() => {
            this.closeSslDialog()
          })
        Text($r('app.string.confirm'))
          .fontSize(14)
          .fontColor($r('app.color.dialog_action'))
          .textAlign(TextAlign.Center)
          .constraintSize({ minWidth: 56 })
          .padding(16)
          .translate({ x: this.sslConfirmShake })
          .onClick(() => {
            // 未勾选复选框时确认钮只执行抖动（24dp/280ms ×2 反转），不跳页。
            if (!this.sslAck) {
              this.shakeSslConfirm()
              return
            }
            // 确认后跳 SSL 白名单页，不写任何设置值（掩码只由白名单页写入）
            this.closeSslDialog()
            this.openSslWhitelist()
          })
      }
      .width('100%')
      .margin({ left: 16, right: 16, top: 12 })
    }
    .width('100%')
    .constraintSize({ maxWidth: 300 })
    .padding({ top: 12, bottom: 12 })
    .backgroundColor($r('app.color.dialog_bg'))
    .borderRadius(18)
    .border({ width: 1, color: $r('app.color.dialog_border') })
    .transition(dialogTransition())
  }
}

@Builder
export function SettingsAdvancedPageBuilder() {
  SettingsAdvancedPage()
}
