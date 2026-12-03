import { AppSettings } from '../common/Settings'
import { showViaConfirm } from '../components/ViaConfirmDialog'
import { TOAST_SHORT } from '../common/ToastDuration'
import { pasteboard } from '@kit.BasicServicesKit'
import { common, Want } from '@kit.AbilityKit'
import { i18n } from '@kit.LocalizationKit'
import { TabStore } from '../common/TabStore'
import { UpdateChecker } from '../common/UpdateChecker'
import { consumeSearchTarget, SearchTargetHost } from '../common/SettingsSearchLocator'
import { AppBar, AppBarSpacer } from '../components/AppBar'
import { buildNavSlide } from './PageTransitions'
import { SettingsEdgeBackTracker } from '../common/SettingsEdgeBack'
import { VIEW_DRAG_CURVE } from '../common/SwipeBackGesture'

const PRIVACY_POLICY_URL: string = 'https://agreement-drcn.hispace.dbankcloud.cn/index.html?lang=zh&agreementId=2088394613189516032'
const CONTACT_EMAIL: string = 'jihuanyu417@126.com'

@ComponentV2
export struct SettingsAboutPage {
  private tabStore: TabStore = TabStore.getInstance()
  private navPathStack: NavPathStack = new NavPathStack()
  private settingsEdgeBackTracker: SettingsEdgeBackTracker = new SettingsEdgeBackTracker()
  // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
  @Local slideOffset: string = '0'

  private bindAppBar(): void {
    AppBar.show({
      title: $r('app.string.about'),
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

  // 原版 ValueAnimator：alpha 85→25→85→0 共 1800ms，四段各 450ms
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

  // 原版 ItemDecoration 高亮：18dp 圆角矩形，颜色随主题亮暗（base/dark 双色资源）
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
    consumeSearchTarget(this.getUIContext(), params, host)
  }

  build() {
    NavDestination() {
      Column() {
        AppBarSpacer()
        Scroll(this.scroller) {
        Column() {
          // 原版 ib/e.d() + hb/d.X1：头部 = 应用图标(60dp, drawable cy) + Uia(16sp 加粗,
          // dimen a8, attr ac 色) + 版本号(14sp, dimen a_, attr ac 色, condensed)；
          // 版本点击 → g6.n.m 弹窗(标题=版本号, 内容=slogan, 确定按钮)；
          // 图标点击 → 检查更新(n0)，图标长按 → SHOW_DEV_UI(安卓专属, 不移植)
          Column({ space: 0 }) {
            Stack() {
              Image($r('app.media.background'))
                .width(60)
                .height(60)
                .objectFit(ImageFit.Cover)
              Image($r('app.media.foreground'))
                .width(60)
                .height(60)
                .objectFit(ImageFit.Cover)
            }
            .width(60)
            .height(60)
            .margin({ bottom: 12 })
            .onClick(() => {
              this.checkUpdate()
            })
            Text('Uia')
              .fontSize(16)
              .fontWeight(FontWeight.Bold)
              .fontColor($r('app.color.fg'))
              .maxLines(1)
            Text('7.4.0')
              .fontSize(14)
              .fontColor($r('app.color.fg'))
              .margin({ top: 2 })
              .onClick(() => {
                showViaConfirm(this.getUIContext(), {
                  title: '7.4.0',
                  message: this.sloganText(),
                  confirm: {
                    value: $r('app.string.confirm'),
                    action: () => {
                    }
                  }
                })
              })
          }
          .width('100%')
          .alignItems(HorizontalAlign.Center)
          .padding({ top: 24, bottom: 24 })

          this.AboutRow('检查更新', () => {
            this.checkUpdate()
          }, 'ssi_d_12')
          this.AboutValueRow('QQ 群组', '1137069520', 'ssi_d_6')
          this.AboutRow('通过邮件联系我', () => {
            this.copyEmail()
          }, 'ssi_d_13')
          this.AboutRow('隐私政策', () => {
            this.openLink(PRIVACY_POLICY_URL)
          }, 'ssi_d_3')
          this.AboutRow('开源许可协议', () => {
            this.navPathStack.pushPathByName('licensePage', '', true)
          }, 'ssi_d_1')
          this.AboutValueRow('备案号', '无')
        }
        .width('100%')
        }
        .width('100%')
        .layoutWeight(1)
        .align(Alignment.Top)
.id('searchScroll')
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
    .id('searchRoot')
    .overlay(this.HlBox(), { align: Alignment.TopStart })
    .translate({ x: this.slideOffset })
    // 原版 g6/i.java:67 = setCustomAnimations(anim/f, anim/g, anim/h, anim/i)，
    // 时长 integer/b=220、accelerate_decelerate —— 改用鸿蒙原生 NavDestination 转场接口
    .customTransition((operation: NavigationOperation, isEnter: boolean):
      Array<NavDestinationTransition> | undefined => {
      return buildNavSlide(operation, isEnter, (value: string): void => {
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

  // 原版 z8/f.c()：CN 地区（Locale country）显示中文 slogan，否则 Less is more.
  private sloganText(): string {
    if (i18n.System.getSystemRegion().toUpperCase() === 'CN') {
      return '莫忧世事兼身事，须著人间比梦间。'
    }
    return 'Less is more.'
  }

  @Builder
  AboutRow(label: string, action: () => void, searchId: string = '') {
    Text(label)
      .fontSize(15)
      .fontColor($r('app.color.fg'))
      .maxLines(1)
      .width('100%')
      .padding({ left: 16, right: 16, top: 13, bottom: 13 })
      .onClick(() => {
        action()
      })
  }

  @Builder
  AboutValueRow(label: string, value: string, searchId: string = '') {
    Column() {
      Text(label)
        .fontSize(15)
        .fontColor($r('app.color.fg'))
        .maxLines(1)
      Text(value)
        .fontSize(13)
        .fontColor($r('app.color.fg_secondary'))
        .margin({ top: 2 })
    }
    .width('100%')
    .padding({ left: 16, right: 16, top: 13, bottom: 13 })
    .alignItems(HorizontalAlign.Start)
  }

  private openLink(url: string): void {
    this.tabStore.navigate(url)
    this.navPathStack.pop()
  }

  // 原版 hb/d case 13（z8/f1.g）：通过邮件联系我 → 拉起邮件应用写信；
  // 鸿蒙无邮件应用时回退为复制邮箱并提示
  private copyEmail(): void {
    const context = this.getUIContext().getHostContext() as common.UIAbilityContext
    const want: Want = {
      action: 'ohos.want.action.sendData',
      uri: `mailto:${CONTACT_EMAIL}`,
      type: 'text/plain'
    }
    context.startAbility(want).catch(() => {
      const data = pasteboard.createData('text/plain', CONTACT_EMAIL)
      pasteboard.getSystemPasteboard().setData(data).then(() => {
        this.getUIContext().getPromptAction().showToast({ message: $r('app.string.email_copied'), duration: TOAST_SHORT })
      }).catch(() => {
        console.error('copy email failed')
      })
    })
  }

  // 原版关于页「检查更新」：y8/h.k() 拉取配置 → y8/h.h() 流程；
  // 豁免项11：检查更新直接拉起华为应用市场本应用详情页——
  // 市场内自会显示是否有新版本并提供更新入口，本地不再连原版服务器比对版本 JSON。
  private checkUpdate(): void {
    const context = this.getUIContext().getHostContext() as common.UIAbilityContext
    UpdateChecker.openAppGalleryDetail(context)
  }
}

@Builder
export function SettingsAboutPageBuilder() {
  SettingsAboutPage()
}
