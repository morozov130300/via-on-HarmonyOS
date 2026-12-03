import { consumeSearchTarget, SearchTargetHost } from '../common/SettingsSearchLocator'
import { AppSettings } from '../common/Settings'
import { SettingCheckRow } from '../components/SettingRows'
import { AppBar, AppBarSpacer } from '../components/AppBar'
import { buildNavSlide } from './PageTransitions'
import { SettingsEdgeBackTracker } from '../common/SettingsEdgeBack'
import { VIEW_DRAG_CURVE } from '../common/SwipeBackGesture'

// 原版 sa/d1.java：脚本设置页（脚本列表页由 UserScriptsPage 承载，本页仅保留入口行）
@ComponentV2
export struct SettingsScriptPage {
  private settings: AppSettings = AppSettings.getInstance()
  private navPathStack: NavPathStack = new NavPathStack()
  private settingsEdgeBackTracker: SettingsEdgeBackTracker = new SettingsEdgeBackTracker()
  // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
  @Local slideOffset: string = '0'

  private bindAppBar(): void {
    AppBar.show({
      title: $r('app.string.scripts'),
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
            SettingCheckRow({ rowLabel: $r('app.string.enable_script'), searchId: 'ssi_f1_1', isChecked: this.settings.scriptEnabled, onCheckRow: (isOn: boolean) => {
              this.settings.setScriptEnabled(isOn)
            } })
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
}

@Builder
export function SettingsScriptPageBuilder() {
  SettingsScriptPage()
}
