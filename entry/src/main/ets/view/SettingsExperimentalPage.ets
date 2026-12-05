import { consumeSearchTarget, SearchTargetHost } from '../common/SettingsSearchLocator'
import { TOAST_SHORT } from '../common/ToastDuration'
import { common } from '@kit.AbilityKit'
import { display } from '@kit.ArkUI'
import { AppSettings } from '../common/Settings'
import { LogFileService } from '../common/LogFileService'
import { AppBar, AppBarSpacer } from '../components/AppBar'
import { SettingCheckRow, SettingNavRow } from '../components/SettingRows'
import { buildNavSlide } from './PageTransitions'
import { SettingsEdgeBackTracker } from '../common/SettingsEdgeBack'
import { VIEW_DRAG_CURVE } from '../common/SwipeBackGesture'

// 原版实验页（hb/y1，标题 u.R4 = 实验），行序 i3()：
// 1. 皮肤行（a6.q，标题 u.Tc「皮肤」）→ k3：g6.i.g(lb.k) 进皮肤页
// 2. 「模糊效果」开关（a6.n，SDK>=31；u.cy/u.cz，w9.d 位2）
// 3. 「在设置中显示背景」开关（a6.n，z8.l3.f14720a=SDK>=29 恒真；u.tu，w9.d 位4），
//    切换 j3 → toast u.tv「将在下次打开设置时生效」
@ComponentV2
export struct SettingsExperimentalPage {
  private settings: AppSettings = AppSettings.getInstance()
  private navPathStack: NavPathStack = new NavPathStack()
  private settingsEdgeBackTracker: SettingsEdgeBackTracker = new SettingsEdgeBackTracker()
  // 导出中状态：防止重复触发导出
  @Local exportingLog: boolean = false
  // 仅可折叠设备（display.isFoldable()）显示折叠屏电脑模式相关开关
  @Local isFoldableDevice: boolean = false

  aboutToAppear(): void {
    try {
      this.isFoldableDevice = display.isFoldable()
    } catch (error) {
      console.error('display.isFoldable failed')
    }
  }
  // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
  @Local slideOffset: string = '0'

  private toast(message: ResourceStr): void {
    this.getUIContext().getPromptAction().showToast({ message: message, duration: TOAST_SHORT })
  }

  // 导出日志：系统文件管理器选位置 → 复制沙箱日志到用户 URI；成功后删除本地文件，
  // 后续日志由 append 重建（取消/失败原文件不动）
  private exportLog(): void {
    if (this.exportingLog) {
      return
    }
    const service: LogFileService = LogFileService.getInstance()
    if (service.readAll() === '') {
      this.toast($r('app.string.log_export_none'))
      return
    }
    const context = this.getUIContext().getHostContext()
    if (context === undefined) {
      this.toast($r('app.string.log_export_failed'))
      return
    }
    this.exportingLog = true
    service.exportToUser(context as common.UIAbilityContext, service.defaultExportFileName())
      .then((result: string): void => {
        this.exportingLog = false
        if (result === 'ok') {
          this.toast($r('app.string.log_export_done'))
        } else if (result === 'error') {
          this.toast($r('app.string.log_export_failed'))
        }
      })
  }

  private bindAppBar(): void {
    AppBar.show({
      title: $r('app.string.orig_ic'),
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
            // 原版 y1.k3：皮肤行 → lb.k 皮肤页
            SettingNavRow({
              rowLabel: $r('app.string.orig_uf'), searchId: 'ssi_b2_2',
              onTapRow: () => {
                this.navPathStack.pushPathByName('skinPage', '', true)
              }
            })
            SettingCheckRow({
              rowLabel: $r('app.string.orig_cy'), searchId: 'ssi_b2_1',
              rowDesc: $r('app.string.orig_cz'),
              isChecked: this.settings.isBlurEffect(),
              onCheckRow: (isOn: boolean): void => {
                this.settings.setBlurEffect(isOn)
              }
            })
            SettingCheckRow({
              rowLabel: $r('app.string.orig_tu'), searchId: 'ssi_b2_3',
              isChecked: this.settings.isShowSettingsBackground(),
              onCheckRow: (isOn: boolean): void => {
                this.settings.setShowSettingsBackground(isOn)
                this.getUIContext().getPromptAction()
                  .showToast({ message: $r('app.string.orig_tv'), duration: TOAST_SHORT })
              }
            })
            // 折叠屏电脑模式：仅可折叠设备显示（display.isFoldable()），三开关：
            // 展开后打开 / 合上后关闭 / 立即应用
            if (this.isFoldableDevice) {
              SettingCheckRow({
                rowLabel: $r('app.string.fold_auto_pc_mode'),
                rowDesc: $r('app.string.fold_auto_pc_mode_desc'),
                isChecked: this.settings.foldAutoPcMode,
                onCheckRow: (isOn: boolean): void => {
                  this.settings.setFoldAutoPcMode(isOn)
                }
              })
              SettingCheckRow({
                rowLabel: $r('app.string.fold_auto_close_pc_mode'),
                rowDesc: $r('app.string.fold_auto_close_pc_mode_desc'),
                isChecked: this.settings.foldAutoClosePcMode,
                onCheckRow: (isOn: boolean): void => {
                  this.settings.setFoldAutoClosePcMode(isOn)
                }
              })
              SettingCheckRow({
                rowLabel: $r('app.string.fold_pc_mode_current_page'),
                rowDesc: $r('app.string.fold_pc_mode_current_page_desc'),
                isChecked: this.settings.foldPcModeCurrentPage
                  && (this.settings.foldAutoPcMode || this.settings.foldAutoClosePcMode),
                disabled: !this.settings.foldAutoPcMode && !this.settings.foldAutoClosePcMode,
                onCheckRow: (isOn: boolean): void => {
                  this.settings.setFoldPcModeCurrentPage(isOn)
                }
              })
            }
            // 日志开关：WARN/ERROR 级写盘；详细开关开启后 DEBUG/INFO 也写
            SettingCheckRow({
              rowLabel: $r('app.string.log_file_title'), searchId: 'about_debugging_log',
              rowDesc: $r('app.string.log_file_desc'),
              isChecked: this.settings.logFileEnabled,
              onCheckRow: (isOn: boolean): void => {
                LogFileService.getInstance().setEnabled(isOn)
              }
            })
            SettingCheckRow({
              rowLabel: $r('app.string.log_verbose_title'),
              rowDesc: $r('app.string.log_verbose_desc'),
              isChecked: this.settings.logFileEnabled && this.settings.logFileVerbose,
              disabled: !this.settings.logFileEnabled,
              onCheckRow: (isOn: boolean): void => {
                LogFileService.getInstance().setVerbose(isOn)
              }
            })
            // 导出日志行：与导航行同款卡片
            SettingNavRow({
              rowLabel: $r('app.string.log_export_title'),
              rowDesc: $r('app.string.log_export_desc'),
              onTapRow: (): void => {
                this.exportLog()
              }
            })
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
    .backgroundColor(this.settings.isShowSettingsBackground()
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
export function SettingsExperimentalPageBuilder() {
  SettingsExperimentalPage()
}
