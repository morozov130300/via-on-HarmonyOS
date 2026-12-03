import { consumeSearchTarget, SearchTargetHost } from '../common/SettingsSearchLocator'
import { AppSettings } from '../common/Settings'
import { SettingCheckRow, SettingNavRow } from '../components/SettingRows'
import { AppBar, AppBarSpacer } from '../components/AppBar'
import { buildNavSlide } from './PageTransitions'
import { SettingsEdgeBackTracker } from '../common/SettingsEdgeBack'
import { VIEW_DRAG_CURVE } from '../common/SwipeBackGesture'
import { i18n } from '@kit.LocalizationKit'
import { ConfigurationConstant, common } from '@kit.AbilityKit'

// 原版 g8/j.java:18 f6283d 主题底色（ARGB int）
// 0 表示默认主题（原版 GradientDrawable.setColor(0) 即透明圆点）
const READER_THEME_ARG_BS: number[] = [0, -462365, -4133433, -11908531, -15592942]

// 原版 g6/y.java G(i10, -16777216, 0.3f)：暗色下每个通道 = ch * 0.3（截断）
function blendDotColorToDark(argb: number): string {
  if (argb === 0) {
    return '#00000000'
  }
  const r = Math.floor(((argb >> 16) & 255) * 0.3)
  const g = Math.floor(((argb >> 8) & 255) * 0.3)
  const b = Math.floor((argb & 255) * 0.3)
  const toHex = (v: number): string => v.toString(16).padStart(2, '0')
  return `#${toHex(r)}${toHex(g)}${toHex(b)}`
}

function dotColorOf(argb: number, isDark: boolean): string {
  if (argb === 0) {
    return '#00000000'
  }
  return isDark ? blendDotColorToDark(argb) : `#${(argb & 0xFFFFFF).toString(16).padStart(6, '0')}`
}

@ComponentV2
export struct SettingsReaderPage {
  private settings: AppSettings = AppSettings.getInstance()
  private navPathStack: NavPathStack = new NavPathStack()
  private settingsEdgeBackTracker: SettingsEdgeBackTracker = new SettingsEdgeBackTracker()
  // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
  @Local slideOffset: string = '0'

  private isDarkMode(): boolean {
    try {
      const ctx = this.getUIContext().getHostContext() as common.UIAbilityContext
      return ctx.config.colorMode === ConfigurationConstant.ColorMode.COLOR_MODE_DARK
    } catch (error) {
      return false
    }
  }

  // 原版 z8/f.c()：CN 地区（Locale country）显示中文文案，否则 Less is more.
  private fontPreviewText(): string {
    if (i18n.System.getSystemRegion().toUpperCase() === 'CN') {
      return '莫忧世事兼身事，须著人间比梦间。'
    }
    return 'Less is more.'
  }

  private bindAppBar(): void {
    AppBar.show({
      title: $r('app.string.reader_mode'),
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
            // 原版 hb/o5：row1 = 二次确认开关（rp=开启阅读模式需要二次确认，
            // 副标题 rr/rq 随开合切换：开=先展示菜单、关=开启阅读模式）
            SettingCheckRow({
              rowLabel: $r('app.string.reader_confirm'), searchId: 'ssi_o5_1',
              rowDesc: this.settings.readerConfirm
                ? $r('app.string.reader_confirm_desc_on')
                : $r('app.string.reader_confirm_desc_off'),
              isChecked: this.settings.readerConfirm,
              onCheckRow: (isOn: boolean) => {
                this.settings.setReaderConfirm(isOn)
              }
            })

            // 原版 hb/o5：外观（主题点阵 g8.j）+ 自定义阅读模式 CSS
            Text($r('app.string.appearance'))
              .fontSize(13)
              .fontColor($r('app.color.accent'))
              .width('100%')
              .padding({ left: 16, right: 16, top: 18, bottom: 8 })
              .id('ssi_o5_m10003')
            // 原版 g8/j.d/l/k：横向 LinearLayout（padH 16）五个 weight=1 色块，
            // 高 42dp、圆角 18dp（x8.h.e = dimen ae）、描边恒 2dp：
            // 选中色 = accent（x8.h.j），未选中 = #30808080（color o）；
            // 填充色 = 主题色，暗色下非 0 色按 30% 向黑混合（y.G），色 0 = 透明
            Row({ space: 8 }) {
              ForEach(READER_THEME_ARG_BS, (argb: number, index: number) => {
                Column()
                  .layoutWeight(1)
                  .height(42)
                  .backgroundColor(dotColorOf(argb, this.isDarkMode()))
                  .borderRadius(18)
                  .border({
                    width: 2,
                    color: this.settings.readerTheme === index
                      ? $r('app.color.accent') : $r('app.color.dialog_border')
                  })
                  // 原版 g8/j.java 无任何动画：点击后 i() 只调 y.O(view, k(context, tag, true/false))
                  // 直接换 GradientDrawable（描边色切换），没有 animate()/setDuration()/Interpolator。
                  // 故此处不能加 .animation(...)——原先的 duration:150 属移植侧自造，已移除。
                  .onClick(() => {
                    this.settings.setReaderTheme(index)
                  })
              }, (argb: number) => argb.toString())
            }
            .width('100%')
            .padding({ left: 16, right: 16 })

            Text($r('app.string.font_size'))
              .fontSize(15)
              .fontColor($r('app.color.fg'))
              .width('100%')
              .padding({ left: 16, right: 16, top: 20 })
              .id('ssi_o5_2')
            Row() {
              Text(`${this.settings.readerFontSize}px`)
                .fontSize(13)
                .fontColor($r('app.color.fg'))
                .width(44)
              Slider({
                value: this.settings.readerFontSize,
                min: 10,
                max: 30,
                step: 1,
                style: SliderStyle.OutSet
              })
                .layoutWeight(1)
                .selectedColor($r('app.color.accent'))
                .trackColor($r('app.color.divider'))
                .blockColor($r('app.color.accent'))
                .onChange((value: number, mode: SliderChangeMode) => {
                  const size = Math.round(value)
                  if (mode === SliderChangeMode.End || mode === SliderChangeMode.Click) {
                    // 松手持久化（拖动中已实时写入内存值）
                    this.settings.setReaderFontSize(size)
                  } else {
                    // 拖动中实时生效：@Trace readerFontSize 驱动下方预览文本即时缩放（不落盘）
                    this.settings.readerFontSize = size
                  }
                })
            }
            .width('100%')
            .padding({ left: 16, right: 16, top: 4 })
            // 原版 ib.x + z8/f.c()：字体预览文案（中文=「莫忆世事兼身事，须著人间比梦间。」，否则 Less is more.）
            Column({ space: 2 }) {
              Text(this.fontPreviewText())
                .fontSize(this.settings.readerFontSize)
                .fontColor($r('app.color.fg'))
                .width('100%')
                .padding({ left: 16, right: 16 })
                .maxLines(2)
                .textOverflow({ overflow: TextOverflow.Ellipsis })
            }
            .margin({ top: 4 })

            SettingNavRow({
              rowLabel: $r('app.string.custom_reader_css'), searchId: 'ssi_o5_3',
              onTapRow: () => {
                this.navPathStack.pushPathByName('readerCss', '', true)
              }
            })
            .margin({ top: 14 })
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
export function SettingsReaderPageBuilder() {
  SettingsReaderPage()
}
