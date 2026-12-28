import { consumeSearchTarget, SearchTargetHost } from '../common/SettingsSearchLocator'
import { AppSettings } from '../common/Settings'
import { SettingNavRow } from '../components/SettingRows'
import { AppBar, AppBarSpacer } from '../components/AppBar'
import { buildNavSlide } from './PageTransitions'
import { SettingsEdgeBackTracker } from '../common/SettingsEdgeBack'
import { VIEW_DRAG_CURVE } from '../common/SwipeBackGesture'

// 每项进入独立子页，副标题实时读取全局设置。
@ComponentV2
export struct SiteSettingsPage {
  private settings: AppSettings = AppSettings.getInstance()
  private navPathStack: NavPathStack = new NavPathStack()
  private settingsEdgeBackTracker: SettingsEdgeBackTracker = new SettingsEdgeBackTracker()
  // 左右推入转场：本页横向偏移由转场 delegate 驱动
  @Local slideOffset: string = '0'

  private bindAppBar(): void {
    AppBar.show({
      title: $r('app.string.site_settings'),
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
    consumeSearchTarget(this.getUIContext(), params, host, 'searchScroll_SiteSettingsPage', 'searchRoot_SiteSettingsPage')
  }

  build() {
    NavDestination() {
      Column() {
        AppBarSpacer()
        Scroll(this.scroller) {
          Column() {
            SettingNavRow({
              rowLabel: $r('app.string.all_sites'), searchId: 'ssi_y4_1',
              onTapRow: () => {
                this.navPathStack.pushPathByName('siteAll', '', true)
              }
            })
            Text($r('app.string.ai_content_label'))
              .fontSize(13)
              .fontColor($r('app.color.accent'))
              .width('100%')
              .padding({ left: 16, top: 14, bottom: 4 })
            SettingNavRow({
              rowLabel: $r('app.string.text_size'), searchId: 'mark_via_settings_site_TextSizeSettingsFragment_1',
              rowValue: `${this.settings.textZoom}%`,
              onTapRow: () => {
                this.navPathStack.pushPathByName('fontSettings', '', true)
              }
            })
            SettingNavRow({
              rowLabel: $r('app.string.browser_ua'), searchId: 'mark_via_settings_site_UserAgentSettingsFragment_1',
              rowValue: this.settings.uaLabel(),
              onTapRow: () => {
                this.navPathStack.pushPathByName('uaException', '', true)
              }
            })
            SettingNavRow({
              rowLabel: $r('app.string.pc_mode'), searchId: 'mark_via_settings_site_DesktopModeSettingsFragment_1',
              rowValue: this.settings.desktopAllSites === 1 ? $r('app.string.open_action') : $r('app.string.close_btn'),
              onTapRow: () => {
                this.navPathStack.pushPathByName('desktopMode', '', true)
              }
            })
            SettingNavRow({
              rowLabel: $r('app.string.orig_kt'), searchId: 'mark_via_settings_site_ImagesSettingsFragment_1',
              rowValue: this.settings.imagePolicyLabel(),
              onTapRow: () => {
                this.navPathStack.pushPathByName('imageSetting', '', true)
              }
            })
            SettingNavRow({
              rowLabel: 'JavaScript', searchId: 'mark_via_settings_site_JavaScriptSettingsFragment_1',
              rowValue: this.settings.jsEnabled ? $r('app.string.perm_allow') : $r('app.string.orig_cx'),
              onTapRow: () => {
                this.navPathStack.pushPathByName('jsSetting', '', true)
              }
            })
            SettingNavRow({
              rowLabel: 'Cookies', searchId: 'mark_via_settings_site_CookiesSettingsFragment_1',
              rowValue: this.cookiesValue(),
              onTapRow: () => {
                this.navPathStack.pushPathByName('cookiesSetting', '', true)
              }
            })
            SettingNavRow({
              rowLabel: $r('app.string.orig_qw'), searchId: 'mark_via_settings_site_PopupsSettingsFragment_1',
              rowValue: this.settings.popupAskFirst ? $r('app.string.orig_ch') : $r('app.string.perm_allow'),
              onTapRow: () => {
                this.navPathStack.pushPathByName('popupSetting', '', true)
              }
            })
            Text($r('app.string.orig_dg'))
              .fontSize(13)
              .fontColor($r('app.color.accent'))
              .width('100%')
              .padding({ left: 16, top: 14, bottom: 4 })
            SettingNavRow({
              rowLabel: $r('app.string.ad_block'), searchId: 'mark_via_blocker_AdBlockFragment_1',
              rowValue: this.settings.adBlockOn ? $r('app.string.open_action') : $r('app.string.close_btn'),
              onTapRow: () => {
                this.navPathStack.pushPathByName('adBlockException', '', true)
              }
            })
            Text($r('app.string.orig_di'))
              .fontSize(13)
              .fontColor($r('app.color.accent'))
              .width('100%')
              .padding({ left: 16, top: 14, bottom: 4 })
            SettingNavRow({
              rowLabel: $r('app.string.orig_dx'), searchId: 'mark_via_settings_site_ClipboardSettingsFragment_1',
              rowValue: this.triStateValue(this.settings.clipboardState),
              onTapRow: () => {
                this.openPermission('clipboard')
              }
            })
            SettingNavRow({
              rowLabel: $r('app.string.orig_oz'), searchId: 'mark_via_settings_site_OpenAppSettingsFragment_1',
              rowValue: this.triStateValue(this.settings.openAppState),
              onTapRow: () => {
                this.openPermission('openapp')
              }
            })
            SettingNavRow({
              rowLabel: $r('app.string.orig_mh'), searchId: 'mark_via_settings_site_LocationSettingsFragment_1',
              rowValue: this.settings.geoAskFirst ? $r('app.string.orig_ch') : $r('app.string.orig_cx'),
              onTapRow: () => {
                this.openPermission('geo')
              }
            })
            SettingNavRow({
              rowLabel: $r('app.string.perm_camera_label'), searchId: 'mark_via_settings_site_CameraSettingsFragment_1',
              rowValue: this.settings.cameraAskFirst ? $r('app.string.orig_ch') : $r('app.string.orig_cx'),
              onTapRow: () => {
                this.openPermission('camera')
              }
            })
            SettingNavRow({
              rowLabel: $r('app.string.perm_mic_label'), searchId: 'mark_via_settings_site_MicrophoneSettingsFragment_1',
              rowValue: this.settings.micAskFirst ? $r('app.string.orig_ch') : $r('app.string.orig_cx'),
              onTapRow: () => {
                this.openPermission('mic')
              }
            })
            SettingNavRow({
              rowLabel: $r('app.string.orig_q5'), searchId: 'mark_via_settings_site_PageRedirectionSettingsFragment_1',
              rowValue: this.settings.redirectAskFirst ? $r('app.string.orig_q_') : $r('app.string.perm_allow'),
              onTapRow: () => {
                this.openPermission('redirect')
              }
            })
            Text($r('app.string.advanced'))
              .fontSize(13)
              .fontColor($r('app.color.accent'))
              .width('100%')
              .padding({ left: 16, top: 14, bottom: 4 })
            SettingNavRow({
              rowLabel: $r('app.string.orig_r4'), searchId: 'mark_via_settings_site_GoBackWithoutReloadingSettingsFragment_1',
              rowValue: this.settings.backReloadEnabled ? $r('app.string.open_action') : $r('app.string.close_btn'),
              onTapRow: () => {
                this.openPermission('backreload')
              }
            })
          }
          .width('100%')
          .padding({ bottom: 20 })
        }
        .width('100%')
        .layoutWeight(1)
        .align(Alignment.Top)
.id('searchScroll_SiteSettingsPage')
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
    .id('searchRoot_SiteSettingsPage')
    .overlay(this.HlBox(), { align: Alignment.TopStart })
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

  // 允许 Cookies 但拦截第三方时，副标题单独标明例外。
  private cookiesValue(): string {
    if (!this.settings.cookiesEnabled) {
      return '已禁止'
    }
    return this.settings.cookiesBlockThirdParty ? '允许（第三方除外）' : '允许'
  }

  // 权限值 1、2、3 分别表示允许、已禁止、优先询问。
  private triStateValue(state: number): string {
    if (state === 3) {
      return '优先询问'
    }
    return state === 2 ? '已禁止' : '允许'
  }

  private openPermission(kind: string): void {
    const payload: Record<string, string> = { 'kind': kind } as Record<string, string>
    this.navPathStack.pushPathByName('permissionPage', JSON.stringify(payload), true)
  }
}

@Builder
export function SiteSettingsPageBuilder() {
  SiteSettingsPage()
}
