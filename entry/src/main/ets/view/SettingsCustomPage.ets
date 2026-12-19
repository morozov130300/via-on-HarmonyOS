import { showViaToastOptions } from '../components/ViaToast'
import { TOAST_SHORT } from '../common/ToastDuration'
// 定制页：
// 上方实时预览（HomePage），底部「分类标签行」与「参数条目行」；
// 点数值型条目在条目上方展开主题色导轨滑杆实时调节预览；
// 点选项型条目弹单选弹窗（Logo）或循环切换（样式/风格）；
// 背景色/主题色条目展开调色板；清除图标/重置弹确认框；自定义 CSS 跳独立编辑页。
import { HomeDocWeb } from '../components/HomeDocWeb'
import { AppSettings } from '../common/Settings'
import { BrowserDb } from '../common/Database'
import { clearFaviconCache } from '../common/FavIcons'
import { luminanceOf } from '../common/ChromeColors'
import { AppBar, AppBarSpacer } from '../components/AppBar'
import { AppIcon } from '../components/AppIcon'
import { UiaIcon } from '../components/UiaIcon'
import { UiaDialogButton } from '../components/UiaDialogButton'
import { computeDialogWidthVp } from '../components/UiaDialogCard'
import { UiInsets } from '../common/Immersive'
import { buildNavSlide } from './PageTransitions'
import { SettingsEdgeBackTracker } from '../common/SettingsEdgeBack'
import { VIEW_DRAG_CURVE } from '../common/SwipeBackGesture'
import { fileIo } from '@kit.CoreFileKit'
import { photoAccessHelper } from '@kit.MediaLibraryKit'
import { curves } from '@kit.ArkUI'
import { BusinessError } from '@kit.BasicServicesKit'
import {
  HOME_ADV_AREAS,
  HOME_ADV_EFFECTS,
  HOME_BG_COLORS,
  HOME_DIM_MAX,
  HOME_DIM_MIN,
  HOME_FAV_DIM_MAX,
  HOME_FAV_DIM_MIN,
  HOME_FAV_ICON_STYLES,
  HOME_FAV_SHADOWS,
  HOME_LOGO_FONT_MAX,
  HOME_LOGO_FONT_MIN,
  HOME_LOGO_STYLES,
  HOME_PCT_MAX,
  HOME_PCT_MIN,
  HOME_PILL_STYLES,
  HOME_STROKE_MAX
} from '../common/HomeStyle'

const KIND_SLIDER: string = 'slider'
const KIND_ACTION: string = 'action'
// 分类索引（分类标签行顺序：Logo / 搜索框 / 背景 / 收藏 / 高级）
const TAB_BG: number = 2
// 背景色板单元格类型（默认项 / 图片项 / 色块项三态）
const PALETTE_DEFAULT: number = 0
const PALETTE_IMAGE: number = 1
const PALETTE_COLOR: number = 2

// 收起/展开参数面板：200ms、cubicBezier(0.2,0.2,0.8,0.8)；
// 收起位移 = 面板自身高度（滑到 TabBar 背后），展开从下方滑回。对应鸿蒙 translate 动画。
const PANEL_ANIM_MS: number = 200
const PANEL_CURVE: ICurve = curves.cubicBezierCurve(0.2, 0.2, 0.8, 0.8)
// 参数面板容器固定高 136vp（滑杆位 40 + 条目行 96）
const PANEL_BOX_HEIGHT: number = 136
// 面板与分类栏底色：80% 不透明深色
const PANEL_BG: string = '#CC121212'
// 面板与分类栏收起时顶部圆角半径
const PANEL_RADIUS: number = 24
// 页面与预览的默认底色
const PANEL_BG_FALLBACK: string = '#121212'
// 分区条目每页个数
const PAGE_SIZE: number = 5
// 条目行高度（底部留 12vp）
const STRIP_HEIGHT: number = 96
// 面板/分类栏文字与图标常规色（深色底上）
const PANEL_TEXT: ResourceColor = '#FFFFFF'

// 选项文案资源（HomeStyle 的同名 string 数组供 HomePage 做语义判断用），
// 这里单独持有 Resource 版供定制页显示，避免破坏主页逻辑。
const LOGO_STYLES_R: ResourceStr[] = [
  '', $r('app.string.orig_d0'), $r('app.string.orig_lu'), $r('app.string.orig_bold_italic')
]
const LOGO_TYPES_R: Resource[] = [
  $r('app.string.orig_fd'), $r('app.string.orig_qr'), $r('app.string.orig_y9'),
  $r('app.string.orig_kn'), $r('app.string.orig_oj')
]
const PILL_STYLES_R: Resource[] = [$r('app.string.orig_sv'), $r('app.string.orig_su')]
const FAV_ICON_STYLES_R: Resource[] = [$r('app.string.orig_j5'), $r('app.string.orig_j6')]
const FAV_SHADOWS_R: Resource[] = [$r('app.string.orig_j2'), $r('app.string.orig_j3')]
const ADV_EFFECTS_R: Resource[] = [$r('app.string.orig_ss'), $r('app.string.orig_sr')]
const ADV_AREAS_R: Resource[] = [$r('app.string.orig_t3'), $r('app.string.orig_t2')]
// 高级「搜索位置」：0 地址栏 1 主页
const ADV_SEARCH_POS_R: Resource[] = [$r('app.string.orig_sy'), $r('app.string.home_page')]

class CustomParam {
  id: string
  icon: Resource
  label: ResourceStr
  kind: string
  min: number = 0
  max: number = 100
  unit: string = ''
  zeroLabel: Resource = $r('app.string.orig_b3')
  // zeroValue：滑杆停在该值即代表「自适应」，存 0。
  // -1 = 无该语义（如圆角值、描边粗细）。
  zeroValue: number = -1
  // 部分图标是同一 PNG 旋转 90° 复用（宽高条目共用本体），用旋转角度等价
  rotateDeg: number = 0

  constructor(id: string, icon: Resource, label: ResourceStr, kind: string) {
    this.id = id
    this.icon = icon
    this.label = label
    this.kind = kind
  }
}

@ComponentV2
export struct SettingsCustomPage {
  private settings: AppSettings = AppSettings.getInstance()
  private navPathStack: NavPathStack = new NavPathStack()
  private settingsEdgeBackTracker: SettingsEdgeBackTracker = new SettingsEdgeBackTracker()
  // 本页横向偏移由转场 delegate 驱动
  @Local slideOffset: string = '0'
  private insets: UiInsets = UiInsets.getInstance()
  @Local activeTab: number = -1
  // 分类 accent 高亮在点击瞬间切换/清除
  // （clearCheck/check 同步），与面板内容态（activeTab，动画结束才落 -1）分离
  // 初始收起：无分类选中、面板隐藏（-1 = 收起态）
  @Local tabHighlight: number = -1
  @Local activeSlider: string = ''
  @Local sliderPos: number = 0
  // 面板实际宽度（vp）：色板每格宽 = ceil(容器宽 / 56vp) 再摊平
  @Local panelWidth: number = 0
  // 背景分类不是「参数条目」，而是整块换成色板视图
  // （无背景图 → 直接上色板；有背景图 → 先上参数条目，点「背景」条目再换色板）。
  // 两个视图互斥，不是叠加。
  @Local bgPalette: boolean = false
  @Local logoDialogShow: boolean = false
  @Local confirmKind: string = ''
  @Local textDraft: string = ''
  // 与同组弹窗状态一致必须是 @Local：V2 下普通 private 赋值不触发重渲染，
  // 否则选「文字」/「HTML 代码」后 TextInputDialog 永远不出现（点不动）。
  @Local textKind: string = ''
  // 参数面板（滑杆 + 条目行）收起/展开动画：-1 收起态；展开/收起期间保持上一次
  // 有效分类，动画结束才真正切 activeTab，避免内容在动画中途被清空跳变。
  @Local panelTab: number = 0
  @Local panelShift: number = 160
  // 分类栏是否处于「面板已展开」态（展开结束后顶部圆角取消）
  @Local tabExpanded: boolean = false
  // 面板动画结束回调的定时器句柄（-1 = 无）
  private panelTimer: number = -1
  // 条目行当前页（切分类时回到第一页）
  @Local stripIndex: number = 0
  // 拖动中的滑杆值镜像：拖动回调只更新条目对象并
  // 重绑那一条（数值文本逐帧刷新）；滑杆本体
  // 纯手势驱动不被代码回写。移植等价：value 用 sliderPos（滑杆自己的镜像，onChange
  // 不回写它以外的状态），条目数值文本用 dragValue。两者分离才能保证 Slider 组件
  // 不被逐帧重建、accent 进度条/滑块严格跟手（重建会打断手势）。
  @Local dragValue: number = -1

  private tabs: Resource[] = [
    $r('app.string.orig_ud'), $r('app.string.orig_ue'), $r('app.string.orig_ub'),
    $r('app.string.orig_a4'), $r('app.string.orig_tl')
  ]

  private dialogWidth(): number {
    return computeDialogWidthVp()
  }

  private homeImageUrl(): string {
    const path = this.settings.homeBgImage
    return path.startsWith('file://') ? path : `file://${path}`
  }

  // 壁纸遮罩不透明度：夜间有下限（自设背景色亮度 >=192 为 128，否则 64；未设置按白色计），
  // 取下限与「不透明度% × 255」的较大者；非夜间下限为 0
  private homeBgOverlayAlpha(): string {
    const night = this.settings.isNightActive()
    const color = this.settings.homeBgColor === '' ? '#ffffff' : this.settings.homeBgColor
    const floor = !night ? 0 : (luminanceOf(color) >= 192 ? 128 : 64)
    const alpha = Math.max(floor, Math.round(this.settings.homeBgOpacity * 2.55))
    return alpha.toString(16).padStart(2, '0')
  }

  // 预览底色：自设主页背景色（夜间按夜间混合），未设置取默认主页色
  private previewBackColor(): ResourceColor {
    if (this.settings.homeBgColor !== '') {
      return this.settings.nightBlend(this.settings.homeBgColor)
    }
    return $r('app.color.home_bg')
  }

  private bindAppBar(): void {
    AppBar.show({
      title: $r('app.string.customize'),
      dark: true,
      onBack: () => {
        this.navPathStack.pop()
      }
    }, this)
  }

  build() {
    NavDestination() {
      // 全屏弹窗必须显式层叠在主内容之上。NavDestination 只声明「子组件个数：多个」，
      // 并非 Stack 层叠语义；主内容 Column 已 height('100%') 占满，内联的全屏弹窗会被
      // 排到视口之外 → 点「Logo」参数项状态已变但弹窗看不见、点不到（即「点不动」）。
      // 与 OfflinePage 一致：外层 Stack 包裹，后入栈的弹窗覆盖主内容并优先接收点击。
      Stack() {
        Column() {
          AppBarSpacer()
          // 预览占满标题栏与分类栏之间；分区面板悬浮叠在预览底部（不挤占预览高度）
          Stack({ alignContent: Alignment.Bottom }) {
            // 预览整体缩放 0.95 居中，壁纸/遮罩/主页内容共用 24vp 圆角裁切区域。
            Stack() {
              // 主页背景色由预览下方这层原生视图绘制，网页透明透出
              Column()
                .width('100%')
                .height('100%')
                .backgroundColor(this.previewBackColor())
                .hitTestBehavior(HitTestMode.None)
              if (this.settings.homeBgImage !== '') {
                Image(this.homeImageUrl())
                  .width('100%')
                  .height('100%')
                  .objectFit(ImageFit.Cover)
                  .hitTestBehavior(HitTestMode.None)
                Column()
                  .width('100%')
                  .height('100%')
                  .backgroundColor(`#${this.homeBgOverlayAlpha()}000000`)
                  .hitTestBehavior(HitTestMode.None)
              }
              HomeDocWeb()
                .width('100%')
                .height('100%')
            }
            .width('100%')
            .height('100%')
            .scale({ x: 0.95, y: 0.95 })
            .borderRadius(24)
            .clip(true)

            // 分区面板：固定高 136vp（上 40vp 滑杆位 + 下 96vp 条目位），内容顶对齐；
            // 底色 #CC121212、顶部 24vp 圆角。始终挂载，收起 = 整体下移到自身高度处
            // （被预览区裁切），展开 = 滑回 0；均为 200ms、cubic(0.2,0.2,0.8,0.8)。
            Column() {
              this.SliderRail()
              if (this.activeTab === TAB_BG && this.bgPalette) {
                this.PaletteRow()
              } else {
                this.ParamStrip()
              }
            }
            .width('100%')
            .height(PANEL_BOX_HEIGHT)
            .translate({ y: this.panelShift })
            .borderRadius({ topLeft: 24, topRight: 24 })
            .backgroundColor(PANEL_BG)
            .hitTestBehavior(this.panelShift === 0 ? HitTestMode.Default : HitTestMode.None)
            .onAreaChange((_old: Area, area: Area) => {
              this.panelWidth = Number(area.width)
            })
          }
          .width('100%')
          .layoutWeight(1)
          .clip(true)

          this.TabBar()
        }
        .width('100%')
        .height('100%')

        if (this.logoDialogShow) {
          this.LogoTypeDialog()
        }
        if (this.confirmKind !== '') {
          this.ConfirmDialog()
        }
        if (this.textKind !== '') {
          this.TextInputDialog()
        }
      }
      .width('100%')
      .height('100%')
    }
    .backgroundColor(AppSettings.getInstance().isShowSettingsBackground()
      ? Color.Transparent : PANEL_BG_FALLBACK)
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
    // 页面转场：220ms、先加速后减速曲线 —— 改用鸿蒙原生 NavDestination 转场接口
    .customTransition((operation: NavigationOperation, isEnter: boolean):
      Array<NavDestinationTransition> | undefined => {
      return buildNavSlide(this.getUIContext(), operation, isEnter, (value: string): void => {
        this.slideOffset = value
      })
    })
    .onReady((ctx: NavDestinationContext) => {
      this.navPathStack = ctx.pathStack
      this.bindAppBar()
      // 搜索定位：section 选定分区
      const param = typeof ctx.pathInfo.param === 'string' ? ctx.pathInfo.param : ''
      if (param !== '') {
        try {
          const obj = JSON.parse(param) as Record<string, string>
          const sections: Record<string, number> = { 'logo': 0, 'search': 1, 'bg': 2, 'fav': 3, 'adv': 4 }
          if (obj.section !== undefined && sections[obj.section] !== undefined) {
            this.animatePanel(sections[obj.section])
          }
        } catch (e) {
        }
      }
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

  // ---------- 分类条目 ----------

  // Logo 分区条目随类型变化：
  //   默认/图片 → Logo + 宽度 + 高度 + 圆角值；
  //   文字 → Logo + 字体大小 + 字体风格；
  //   HTML 代码/无 → 仅 Logo。
  private logoParams(): CustomParam[] {
    const params: CustomParam[] = []
    const logoType = new CustomParam('logo_type', $r('app.media.uia_ic_c_logo_text'), $r('app.string.orig_ud'), KIND_ACTION)
    params.push(logoType)
    if (this.settings.homeLogoType === 0 || this.settings.homeLogoType === 1) {
      // 宽度图标（双向箭头，横向本体）、
      // 高度图标（同一图经 90° 旋转 → 竖向）
      params.push(this.dimParam('logo_width', $r('app.media.uia_ic_c_fav_width'), $r('app.string.orig_a1v'), HOME_DIM_MIN, HOME_DIM_MAX, 0))
      params.push(this.dimParam('logo_height', $r('app.media.uia_ic_c_fav_width'), $r('app.string.orig_k8'), HOME_DIM_MIN, HOME_DIM_MAX, 90))
      params.push(this.pctParam('logo_corner', $r('app.media.uia_ic_c_corner'), $r('app.string.orig_en')))
    } else if (this.settings.homeLogoType === 2) {
      const font = new CustomParam('logo_font', $r('app.media.uia_ic_c_font_size'), $r('app.string.orig_ua'), KIND_SLIDER)
      font.min = HOME_LOGO_FONT_MIN
      font.max = HOME_LOGO_FONT_MAX
      font.unit = 'px'
      params.push(font)
      params.push(new CustomParam('logo_style', $r('app.media.uia_ic_c_font_style'), $r('app.string.orig_jo'), KIND_ACTION))
    }
    return params
  }

  // 数值条目：min/max + zeroValue（零值文案）。
  // 滑杆最左 = min，而 min 就是「自适应」哨兵值——滑杆停在 zeroValue 时存 0（自适应），
  // 否则存实际值。
  // Logo 宽高 min=10，收藏宽高 min=24。
  // rotateDeg：高度条目 = 宽度图标本体旋转 90° 复用
  private dimParam(id: string, icon: Resource, label: Resource, min: number, max: number, rotateDeg: number = 0): CustomParam {
    const param = new CustomParam(id, icon, label, KIND_SLIDER)
    param.min = min
    param.max = max
    param.unit = 'px'
    param.zeroLabel = $r('app.string.orig_b3')
    param.zeroValue = min
    param.rotateDeg = rotateDeg
    return param
  }

  // 参数条目是纯描述对象（id/图标/标签/区间）：构造时不读 @Trace 设置值。
  // 条目数值在拖动时逐帧
  // 更新条目对象而非重建列表。条目数值一律经 displayValue/paramValue 按需读取，
  // 避免拖动某条滑杆时 currentParams() 因读取其它 @Trace 字段而整列重建 → Slider
  // 被销毁重建、accent 脱离手指。
  private pctParam(id: string, icon: Resource, label: Resource): CustomParam {
    const param = new CustomParam(id, icon, label, KIND_SLIDER)
    param.min = HOME_PCT_MIN
    param.max = HOME_PCT_MAX
    param.unit = '%'
    return param
  }

  private searchParams(): CustomParam[] {
    const params: CustomParam[] = []
    params.push(this.pctParam('pill_corner', $r('app.media.uia_ic_c_corner'), $r('app.string.orig_en')))
    // 不透明度图标（实心圆角矩形，横向本体）
    params.push(this.pctParam('pill_opacity', $r('app.media.uia_ic_c_rect_solid'), $r('app.string.orig_ow')))
    // 描边宽度 x7.o.f13779x1=du（三条渐粗横线）
    const stroke = new CustomParam('pill_stroke_w', $r('app.media.uia_ic_c_stroke_width'), $r('app.string.orig_v3'), KIND_SLIDER)
    stroke.min = 0
    stroke.max = HOME_STROKE_MAX
    stroke.unit = 'px'
    params.push(stroke)
    // 描边不透明度 x7.o.f13776w1=dt（空心圆角矩形，横向）
    params.push(this.pctParam('pill_stroke_o', $r('app.media.uia_ic_c_rect_outline'), $r('app.string.orig_v2')))
    // 搜索框样式 x7.o.f13771v=b4（空心圆角矩形，横向）
    params.push(new CustomParam('pill_style', $r('app.media.uia_ic_c_rect_outline'), $r('app.string.orig_st'), KIND_ACTION))
    return params
  }

  private bgParams(): CustomParam[] {
    const params: CustomParam[] = []
    // 条目名「背景」，点击展开色板；图标为空心圆角矩形旋转 90°（竖向）
    const bgColor = new CustomParam('bg_color', $r('app.media.uia_ic_c_rect_outline'), $r('app.string.orig_ub'), KIND_ACTION)
    bgColor.rotateDeg = 90
    params.push(bgColor)
    // 仅图片背景时追加「主题色」（暗/亮二态）与「不透明度」(0-80)
    // 主题色图标（铅笔）
    if (this.settings.homeBgImage !== '') {
      params.push(new CustomParam('theme_color', $r('app.media.uia_ic_c_theme_color'), $r('app.string.orig_yc'), KIND_ACTION))
      // 不透明度图标（实心圆角矩形旋转 90°，竖向）
      const bgOpacity = this.pctParam('bg_opacity', $r('app.media.uia_ic_c_rect_solid'), $r('app.string.orig_ow'))
      bgOpacity.max = 80
      bgOpacity.rotateDeg = 90
      params.push(bgOpacity)
    }
    return params
  }
  private favParams(): CustomParam[] {
    const params: CustomParam[] = []
    // 宽高图标同一本体（高度旋转 90°）
    params.push(this.dimParam('fav_width', $r('app.media.uia_ic_c_fav_width'), $r('app.string.orig_a1v'), HOME_FAV_DIM_MIN, HOME_FAV_DIM_MAX, 0))
    params.push(this.dimParam('fav_height', $r('app.media.uia_ic_c_fav_width'), $r('app.string.orig_k8'), HOME_FAV_DIM_MIN, HOME_FAV_DIM_MAX, 90))
    params.push(this.pctParam('fav_corner', $r('app.media.uia_ic_c_corner'), $r('app.string.orig_en')))
    params.push(new CustomParam('fav_icon_style', $r('app.media.uia_ic_c_fav_icon_style'), $r('app.string.orig_j4'), KIND_ACTION))
    params.push(new CustomParam('fav_shadow', $r('app.media.uia_ic_c_fav_icon_color'), $r('app.string.orig_j1'), KIND_ACTION))
    return params
  }

  private advParams(): CustomParam[] {
    const params: CustomParam[] = []
    // 图标：效果=空心圆角矩形、区域、CSS（加号）、
    // 清除图标（垃圾桶）、重置（循环箭头）
    // 高级分区条目顺序：搜索位置、搜索框效果、搜索区域、自定义 CSS、清除图标、重置
    params.push(new CustomParam('adv_search_pos', $r('app.media.uia_ic_c_rect_outline'), $r('app.string.orig_sx'), KIND_ACTION))
    params.push(new CustomParam('adv_effect', $r('app.media.uia_ic_c_rect_outline'), $r('app.string.orig_sq'), KIND_ACTION))
    params.push(new CustomParam('adv_area', $r('app.media.uia_ic_c_adv_area'), $r('app.string.orig_t1'), KIND_ACTION))
    params.push(new CustomParam('adv_css', $r('app.media.uia_ic_c_adv_css'), $r('app.string.orig_et'), KIND_ACTION))
    params.push(new CustomParam('adv_clear', $r('app.media.uia_ic_c_clear_icon'), $r('app.string.orig_j0'), KIND_ACTION))
    params.push(new CustomParam('adv_reset', $r('app.media.uia_ic_c_reset'), $r('app.string.orig_ez'), KIND_ACTION))
    return params
  }

  // 进「背景」分类时按有无背景图二选一：
  //   有背景图 → 先显示参数条目 [背景=图片 / 主题色 / 不透明度]，点「背景」条目再切色板；
  //   无背景图 → 直接上色板。
  // 色板与条目列表同一时刻只显示一个视图。
  private syncBgPalette(): void {
    if (this.activeTab === TAB_BG) {
      this.bgPalette = this.settings.homeBgImage === ''
    } else {
      this.bgPalette = false
    }
  }

  // 收起/展开动画：200ms、cubicBezier(0.2,0.2,0.8,0.8)，只做 translateY。
  // 收起 = 0 → 面板高度 136vp（整体移出预览区被裁切），结束后内容清空、分类栏恢复顶部圆角；
  // 展开 = 首次从 160vp、其后从 136vp 滑回 0，结束后分类栏圆角取消（变直角）。
  // 已展开时切换分类：内容即时切换、无位移。
  private animatePanel(target: number): void {
    const ctx = this.getUIContext()
    // 高亮即时切换：check()/clearCheck() 同步执行，不等待 200ms 动画
    this.tabHighlight = target
    if (target < 0) {
      // 收起：动画期间内容保持，结束后才清空
      ctx.animateTo({ duration: PANEL_ANIM_MS, curve: PANEL_CURVE }, () => {
        this.panelShift = PANEL_BOX_HEIGHT
      })
      this.schedulePanel(PANEL_ANIM_MS, () => {
        this.activeTab = -1
        this.tabExpanded = false
      })
      return
    }
    this.activeTab = target
    this.panelTab = target
    // 切分类回到第一页
    this.stripIndex = 0
    // 进分类即决定显示色板还是条目列表，切换分类同步决定
    this.syncBgPalette()
    if (this.panelShift !== 0) {
      ctx.animateTo({ duration: PANEL_ANIM_MS, curve: PANEL_CURVE }, () => {
        this.panelShift = 0
      })
      this.schedulePanel(PANEL_ANIM_MS, () => {
        this.tabExpanded = true
      })
    }
  }

  // 面板动画结束回调：同一时刻只保留一个，连点时以最后一次为准
  private schedulePanel(delay: number, action: () => void): void {
    if (this.panelTimer >= 0) {
      clearTimeout(this.panelTimer)
    }
    this.panelTimer = setTimeout(() => {
      this.panelTimer = -1
      action()
    }, delay)
  }

  private currentParams(): CustomParam[] {
    // 收起态：参数区不渲染内容
    if (this.activeTab < 0) {
      return []
    }
    if (this.activeTab === 0) {
      return this.logoParams()
    }
    if (this.activeTab === 1) {
      return this.searchParams()
    }
    if (this.activeTab === 2) {
      // 背景分类切到色板时显示色板，参数条目列表不存在
      return this.bgPalette ? [] : this.bgParams()
    }
    if (this.activeTab === 3) {
      return this.favParams()
    }
    return this.advParams()
  }

  // 数值文本：拖动中的条目读 dragValue（单条重绑效果），
  // 其余条目读设置值。拖动中 dragValue 只驱动这一条 Text 刷新，Slider 组件不受影响。
  private displayValue(param: CustomParam): ResourceStr {
    if (param.id === this.activeSlider && this.dragValue >= 0) {
      const zeroLabel = param.zeroValue >= 0 && this.dragValue === param.zeroValue
      const unit = param.unit
      return zeroLabel ? $r('app.string.orig_b3') : `${this.dragValue}${unit}`
    }
    return this.paramValue(param)
  }

  private paramValue(param: CustomParam): ResourceStr {
    switch (param.id) {
      case 'logo_type':
        return this.logoTypeResource(this.settings.homeLogoType)
      case 'logo_width':
        return this.settings.homeLogoWidth === 0 ? $r('app.string.orig_b3') : `${this.settings.homeLogoWidth}px`
      case 'logo_height':
        return this.settings.homeLogoHeight === 0 ? $r('app.string.orig_b3') : `${this.settings.homeLogoHeight}px`
      case 'logo_corner':
        return `${this.settings.homeLogoCorner}%`
      case 'logo_font':
        return `${this.settings.homeLogoSize}px`
      case 'logo_style':
        return LOGO_STYLES_R[this.settings.homeLogoStyle]
      case 'pill_corner':
        return `${this.settings.homePillCorner}%`
      case 'pill_opacity':
        return `${this.settings.homePillOpacity}%`
      case 'pill_stroke_w':
        return `${this.settings.homePillStrokeWidth}px`
      case 'pill_stroke_o':
        return `${this.settings.homePillStrokeOpacity}%`
      case 'pill_style':
        return PILL_STYLES_R[this.settings.homePillStyle]
      case 'bg_color':
        if (this.settings.homeBgImage !== '') {
          return $r('app.string.orig_qr')
        }
        return this.settings.homeBgColor === '' ? $r('app.string.orig_fd') : $r('app.string.orig_cn')
      case 'theme_color':
        return this.settings.homeThemeColor === 'dark' ? $r('app.string.orig_yd') : $r('app.string.orig_ye')
      case 'bg_opacity':
        return `${this.settings.homeBgOpacity}%`
      case 'fav_width':
        return this.settings.homeFavWidth === 0 ? $r('app.string.orig_b3') : `${this.settings.homeFavWidth}px`
      case 'fav_height':
        return this.settings.homeFavHeight === 0 ? $r('app.string.orig_b3') : `${this.settings.homeFavHeight}px`
      case 'fav_corner':
        return `${this.settings.homeFavCorner}%`
      case 'fav_icon_style':
        return FAV_ICON_STYLES_R[this.settings.homeFavIconStyle]
      case 'fav_shadow':
        return FAV_SHADOWS_R[this.settings.homeFavShadow]
      case 'adv_effect':
        return ADV_EFFECTS_R[this.settings.homeAdvEffect]
      case 'adv_area':
        return ADV_AREAS_R[this.settings.homeAdvArea]
      case 'adv_search_pos':
        return ADV_SEARCH_POS_R[this.settings.homeSearchPosition]
      default:
        return ''
    }
  }

  private paramLabel(param: CustomParam): ResourceStr {
    return param.label
  }

  private logoTypeResource(index: number): Resource {
    switch (index) {
      case 0: return $r('app.string.orig_fd')
      case 1: return $r('app.string.orig_qr')
      case 2: return $r('app.string.orig_y9')
      case 3: return $r('app.string.orig_kn')
      default: return $r('app.string.orig_oj')
    }
  }

  private sliderValueOf(param: CustomParam): number {
    switch (param.id) {
      // 存 0 时滑杆停在 min（10），不是 72
      case 'logo_width':
        return this.settings.homeLogoWidth === 0 ? HOME_DIM_MIN : this.settings.homeLogoWidth
      case 'logo_height':
        return this.settings.homeLogoHeight === 0 ? HOME_DIM_MIN : this.settings.homeLogoHeight
      case 'logo_corner':
        return this.settings.homeLogoCorner
      case 'logo_font':
        return this.settings.homeLogoSize
      case 'pill_corner':
        return this.settings.homePillCorner
      case 'pill_opacity':
        return this.settings.homePillOpacity
      case 'pill_stroke_w':
        return this.settings.homePillStrokeWidth
      case 'pill_stroke_o':
        return this.settings.homePillStrokeOpacity
      case 'bg_opacity':
        return this.settings.homeBgOpacity
      case 'fav_width':
        return this.settings.homeFavWidth === 0 ? 24 : this.settings.homeFavWidth
      case 'fav_height':
        return this.settings.homeFavHeight === 0 ? 24 : this.settings.homeFavHeight
      case 'fav_corner':
        return this.settings.homeFavCorner
      default:
        return 0
    }
  }

  // 拖动中实时生效（用户要求所有设置项实时生效）：applySlider 更新 dragValue 数值文本镜像，
  // applyLive 直接写 @Trace 设置字段——HomePage 预览/条目数值随拖动逐帧刷新。
  // 这些字段均不被 SliderRail/ParamStrip 的 ForEach 数据源（currentParams）读取，
  // Slider 组件不会因此重建、accent 轨道严格跟手；End/Click 时 commitSlider 持久化。
  private applySlider(param: CustomParam, value: number): void {
    const raw = Math.round(value)
    // 条目数值对象随拖动逐帧更新，
    // 重绑时据此刷新数值文本。dragValue 即该逐帧镜像（@Local，只被 ParamStrip
    // 的 displayValue 读取），与 sliderPos（Slider 自己的值）分离。
    this.dragValue = raw
  }

  // 拖动中的实时生效：只写内存 @Trace 字段（预览立即变化），不落盘——
  // 持久化统一延迟到松手（commitSlider），避免拖动全程每帧 preferences flush。
  private applyLive(param: CustomParam, value: number): void {
    const raw = Math.round(value)
    const v = (param.zeroValue >= 0 && raw === param.zeroValue) ? 0 : raw
    switch (param.id) {
      case 'logo_width':
        this.settings.homeLogoWidth = v
        break
      case 'logo_height':
        this.settings.homeLogoHeight = v
        break
      case 'logo_corner':
        this.settings.homeLogoCorner = v
        break
      case 'logo_font':
        this.settings.homeLogoSize = v
        break
      case 'pill_corner':
        this.settings.homePillCorner = v
        break
      case 'pill_opacity':
        this.settings.homePillOpacity = v
        break
      case 'pill_stroke_w':
        this.settings.homePillStrokeWidth = v
        break
      case 'pill_stroke_o':
        this.settings.homePillStrokeOpacity = v
        break
      case 'bg_opacity':
        this.settings.homeBgOpacity = v
        break
      case 'fav_width':
        this.settings.homeFavWidth = v
        break
      case 'fav_height':
        this.settings.homeFavHeight = v
        break
      case 'fav_corner':
        this.settings.homeFavCorner = v
        break
      default:
        break
    }
  }

  // 松手提交：滑杆停到 zeroValue（=min）时写 0（「自适应」），
  // 其余写实际值；此处才持久化设置（拖动中内存值已由 applyLive 实时写入）。
  private commitSlider(param: CustomParam): void {
    if (this.dragValue < 0) {
      return
    }
    const raw = this.dragValue
    const v = (param.zeroValue >= 0 && raw === param.zeroValue) ? 0 : raw
    switch (param.id) {
      case 'logo_width':
        this.settings.setHomeLogoWidth(v)
        break
      case 'logo_height':
        this.settings.setHomeLogoHeight(v)
        break
      case 'logo_corner':
        this.settings.setHomeLogoCorner(v)
        break
      case 'logo_font':
        this.settings.setHomeLogoSize(v)
        break
      case 'pill_corner':
        this.settings.setHomePillCorner(v)
        break
      case 'pill_opacity':
        this.settings.setHomePillOpacity(v)
        break
      case 'pill_stroke_w':
        this.settings.setHomePillStrokeWidth(v)
        break
      case 'pill_stroke_o':
        this.settings.setHomePillStrokeOpacity(v)
        break
      case 'bg_opacity':
        this.settings.setHomeBgOpacity(v)
        break
      case 'fav_width':
        this.settings.setHomeFavWidth(v)
        break
      case 'fav_height':
        this.settings.setHomeFavHeight(v)
        break
      case 'fav_corner':
        this.settings.setHomeFavCorner(v)
        break
      default:
        break
    }
  }

  private onParamTap(param: CustomParam): void {
    if (param.kind === KIND_SLIDER) {
      if (this.activeSlider === param.id) {
        this.activeSlider = ''
        this.dragValue = -1
        return
      }
      this.activeSlider = param.id
      this.sliderPos = this.sliderValueOf(param)
      // displayValue 从设置值切换到 dragValue 镜像：先置 -1 走 paramValue，
      // 首次 onChange 才接管（避免展开瞬间显示未初始化值）
      this.dragValue = -1
      return
    }
    this.activeSlider = ''
    this.dragValue = -1
    if (param.id === 'adv_search_pos') {
      this.settings.setHomeSearchPosition(this.settings.homeSearchPosition === 0 ? 1 : 0)
      return
    }
    switch (param.id) {
      case 'logo_type':
        this.logoDialogShow = true
        break
      case 'logo_style':
        this.settings.setHomeLogoStyle((this.settings.homeLogoStyle + 1) % HOME_LOGO_STYLES.length)
        break
      case 'pill_style':
        this.settings.setHomePillStyle((this.settings.homePillStyle + 1) % HOME_PILL_STYLES.length)
        break
      case 'bg_color':
        // 已在参数条目态时点「背景」切到色板（单向，无 toggle）。
        // 色板切回参数条目只有一条路径：选图成功。
        this.bgPalette = true
        break
      case 'theme_color':
        this.settings.setHomeThemeColor(this.settings.homeThemeColor === 'light' ? 'dark' : 'light')
        break
      case 'bg_image':
        this.pickImage(false)
        break
      case 'fav_icon_style':
        this.settings.setHomeFavIconStyle((this.settings.homeFavIconStyle + 1) % HOME_FAV_ICON_STYLES.length)
        break
      case 'fav_shadow':
        this.settings.setHomeFavShadow((this.settings.homeFavShadow + 1) % HOME_FAV_SHADOWS.length)
        break
      case 'adv_effect':
        this.settings.setHomeAdvEffect((this.settings.homeAdvEffect + 1) % HOME_ADV_EFFECTS.length)
        break
      case 'adv_area':
        this.settings.setHomeAdvArea((this.settings.homeAdvArea + 1) % HOME_ADV_AREAS.length)
        break
      case 'adv_css':
        this.navPathStack.pushPathByName('homeCss', '', true)
        break
      case 'adv_clear':
        this.confirmKind = 'clear'
        break
      case 'adv_reset':
        this.confirmKind = 'reset'
        break
      default:
        break
    }
  }

  // ---------- 视图 ----------

  // 主题色导轨：选中数值条目后在条目上方展开，拖动实时更新预览（实时生效）。
  // Slider 值走本地双向镜像 sliderPos（构造参数非响应式），展开/切换时从设置同步。
  // 拖动中 onChange 走 applySlider（dragValue 数值文本镜像）+ applyLive（写 @Trace
  // 设置字段驱动 HomePage 预览），但两者都不回写参与 SliderRail/ParamStrip 渲染
  // 数据源（currentParams 的条目构造不读设置值）→ Slider 组件不被逐帧重建，
  // accent 进度条/滑块严格跟手。End/Click 时 commitSlider 持久化。
  @Builder
  SliderRail() {
    // 滑杆位固定 40vp：未选数值条目时留空占位，条目行位置不随滑杆显隐跳动
    Column() {
      if (this.activeSlider !== '') {
        ForEach(this.currentParams(), (param: CustomParam) => {
          if (param.id === this.activeSlider) {
            Slider({ value: this.sliderPos, min: param.min, max: param.max, step: 1, style: SliderStyle.OutSet })
              .width('100%')
              .trackColor('#4A4E5C')
              .selectedColor($r('app.color.accent'))
              .blockColor($r('app.color.accent'))
              .trackThickness(3)
              .blockSize({ width: 14, height: 14 })
              .onChange((value: number, mode: SliderChangeMode) => {
                if (mode === SliderChangeMode.End || mode === SliderChangeMode.Click) {
                  // 松手/点击：先落镜像再持久化（applyLive 已在拖动中实时写过内存值）
                  this.sliderPos = value
                  this.applySlider(param, value)
                  this.commitSlider(param)
                } else {
                  // 拖动中：数值文本镜像 + 实时写设置字段（预览即时变化，不落盘）
                  this.applySlider(param, value)
                  this.applyLive(param, value)
                }
              })
          }
        }, (param: CustomParam) => `${this.activeTab}_${param.id}`)
      }
    }
    .width('100%')
    .height(PANEL_BOX_HEIGHT - STRIP_HEIGHT)
    .padding({ left: 24, right: 24, top: 9, bottom: 12 })
  }

  // 条目分页：每页 PAGE_SIZE 个，页间横向滑动翻页（不足一页的条目右侧留空）
  private pagesOf(params: CustomParam[]): CustomParam[][] {
    const pages: CustomParam[][] = []
    for (let i = 0; i < params.length; i += PAGE_SIZE) {
      pages.push(params.slice(i, i + PAGE_SIZE))
    }
    return pages
  }

  // 条目行高 96vp（底部留 12vp）；条目 = 24vp 图标（顶距 12vp）+ 名称（最多两行）+ 数值（单行，空则不显示）
  @Builder
  ParamStrip() {
    Swiper() {
      // 页与条目的 key 都带分类号：切换分类时整组换新，不复用上一分类的页节点
      ForEach(this.pagesOf(this.currentParams()), (page: CustomParam[], pageIndex: number) => {
        Row() {
          ForEach(page, (param: CustomParam) => {
            Column({ space: 2 }) {
              // 选中态：图标着色 accent，未选中用常规文字色。
              // 图标是带自身 RGB 的 PNG，Image.fillColor 只对 SVG 生效，PNG 会原样渲染成灰色，
              // 必须用 colorFilter（UiaIcon 的等价 SRC_IN 着色）才是深色。
              // rotateDeg：宽高条目图标本体旋转 90° 复用
              UiaIcon({
                icon: param.icon,
                iconSize: 24,
                iconColor: this.activeSlider === param.id ? $r('app.color.accent') : PANEL_TEXT,
                rotateDeg: param.rotateDeg
              })
                .margin({ top: 12 })
              Text(this.paramLabel(param))
                .fontSize(11)
                .fontColor(this.activeSlider === param.id ? $r('app.color.accent') : PANEL_TEXT)
                .maxLines(2)
                .textOverflow({ overflow: TextOverflow.Ellipsis })
                .textAlign(TextAlign.Center)
                .padding({ left: 4, right: 4, top: 2 })
              // 名称行与数值行同用一套配色（常规=文字色、选中=accent）；
              // 数值为空（如 Logo 字体风格「常规」、搜索框「线条」态）时不占行
              if (this.displayValue(param) !== '') {
                Text(this.displayValue(param))
                  .fontSize(11)
                  .fontColor(this.activeSlider === param.id ? $r('app.color.accent') : PANEL_TEXT)
                  .maxLines(1)
                  .textOverflow({ overflow: TextOverflow.Ellipsis })
                  .textAlign(TextAlign.Center)
                  .padding({ left: 4, right: 4, top: 2 })
              }
            }
            .layoutWeight(1)
            .padding({ bottom: 4 })
            .alignItems(HorizontalAlign.Center)
            .onClick(() => {
              this.onParamTap(param)
            })
            // ForEach key 只取稳定 id：滑杆拖动时 paramValue 每帧变化，若拼进 key 会被判定整项替换、
            // 销毁重建 item（含 Image 图标）→ 图标闪烁。V2 下 Text(paramValue) 读 @Trace 字段自动局部刷新。
          }, (param: CustomParam) => `${this.activeTab}_${param.id}`)
          // 末页不足 5 个：右侧补空位，条目宽度与满页一致
          if (page.length < PAGE_SIZE) {
            Blank().layoutWeight(PAGE_SIZE - page.length)
          }
        }
        .width('100%')
      }, (_page: CustomParam[], pageIndex: number) => `${this.activeTab}_${pageIndex}`)
    }
    .id(`custom_strip_${this.activeTab}`)
    .width('100%')
    .height(STRIP_HEIGHT)
    .index(this.stripIndex)
    .loop(false)
    .indicator(false)
    .onChange((index: number) => {
      this.stripIndex = index
    })
  }

  // 背景色板（24 项）
  //   项 0 = 默认（点选写 -1 清空自设背景色）
  //   项 1 = 图片（跳相册选图）
  //   项 2..23 = 22 个色块（HOME_BG_COLORS）
  // 布局：色板行固定 96vp、paddingBottom 12vp；每格宽 = round(容器宽/列数)，
  // 列数 = max(1, ceil(容器宽/56vp))。
  @Builder
  PaletteRow() {
    Scroll() {
      Row() {
        // 项 0：默认
        this.PaletteCell('', PALETTE_DEFAULT)
        // 项 1：图片
        this.PaletteCell('', PALETTE_IMAGE)
        ForEach(HOME_BG_COLORS, (colorHex: string) => {
          this.PaletteCell(colorHex, PALETTE_COLOR)
        }, (colorHex: string) => colorHex)
      }
    }
    .scrollable(ScrollDirection.Horizontal)
    .width('100%')
    .height(96)
    .padding({ bottom: 12 })
    .align(Alignment.Center)
  }

  // 色板单元格：
  //   条目 = 48vp 见方，padding 6vp → 内容区 36vp；
  //   圆角恒 32vp，36vp 见方自然成圆。
  //   选中态不是描边：48vp 实心半透明灰圆，色块 36vp 压在上面露出一圈半透明灰环；未选中为按压反馈。
  //   默认项 = 透明填充 + 1vp 描边。
  //   图片项 = 透明底 2vp 描边 + 内缩的相册图标。
  // 选中态必须经 this 计算：@Builder 按值传参不刷新（官方 arkts-builder「按值传递参数」）
  @Builder
  PaletteCell(colorHex: string, kind: number) {
    Stack() {
      // 选中背景环（48dp，色块/圆环 36dp 压在上面露一圈）
      Column()
        .width(48)
        .height(48)
        .borderRadius(24)
        .backgroundColor(this.paletteCellSelected(colorHex, kind) ? $r('app.color.palette_selected') : Color.Transparent)
      if (kind === PALETTE_IMAGE) {
        // 图片项：透明圆描边 2vp + 相册图标
        Column()
          .width(36)
          .height(36)
          .borderRadius(18)
          .backgroundColor(Color.Transparent)
          .border({ width: 2, color: $r('app.color.palette_stroke') })
        UiaIcon({ icon: $r('app.media.uia_ic_c_image_pick'), iconSize: 16, iconColor: $r('app.color.palette_stroke') })
      } else {
        // 色块本体（36vp）/ 默认项（透明底 + 1vp 描边）
        Column()
          .width(36)
          .height(36)
          .borderRadius(18)
          .backgroundColor(colorHex === '' ? Color.Transparent : colorHex)
          .border({
            width: colorHex === '' ? 1 : 0,
            color: $r('app.color.palette_stroke')
          })
      }
    }
    .width(this.paletteCellWidth())
    .height('100%')
    .alignContent(Alignment.Center)
    .onClick(() => {
      if (kind === PALETTE_IMAGE) {
        this.pickImage(false)
        return
      }
      // 色块点选 → 清图片路径、写背景色（默认项写 -1 即「未设」），
      // 之后只刷新参数数据、仍留在色板。
      // 只有选图片成功后才切回参数条目（见 pickImage）。
      this.settings.setHomeBgImage('')
      this.settings.setHomeBgColor(colorHex)
      this.bgPalette = true
    })
  }

  private paletteCellSelected(colorHex: string, kind: number): boolean {
    if (kind === PALETTE_DEFAULT) {
      return this.paletteSelectedDefault()
    }
    if (kind === PALETTE_IMAGE) {
      return false
    }
    return this.paletteSelectedColor(colorHex)
  }

  // 每格宽 = round(容器宽 / 列数)；
  // 列数 = ceil(容器宽 / 56vp)，下限 1。
  private paletteCellWidth(): number {
    const w = this.panelWidth > 0 ? this.panelWidth : 360
    const cells = Math.max(1, Math.ceil(w / 56))
    return Math.round(w / cells)
  }

  private paletteSelectedDefault(): boolean {
    return this.settings.homeBgImage === '' && this.settings.homeBgColor === ''
  }

  private paletteSelectedColor(colorHex: string): boolean {
    return this.settings.homeBgImage === '' && this.settings.homeBgColor === colorHex
  }

  @Builder
  TabBar() {
    Column() {
      Row() {
        ForEach(this.tabs, (tab: Resource, index: number) => {
          Text(tab)
            .fontSize(14)
            // 分类高亮 = 单选选中态（选中→accent，
            // 其余 fg），点击瞬时切换，不参与 200ms 面板动画
            .fontColor(this.tabHighlight === index ? $r('app.color.accent') : PANEL_TEXT)
            .layoutWeight(1)
            .textAlign(TextAlign.Center)
            .height(48)
            .onClick(() => {
              // 点已选中的分类 = 面板下滑收起并清除高亮；
              // 点其它分类 = 面板从下方滑回并切换内容。activeTab=-1 表示收起态。
              this.activeSlider = ''
              this.dragValue = -1
              if (this.activeTab === index) {
                this.animatePanel(-1)
              } else {
                this.animatePanel(index)
              }
            })
        }, (_tab: Resource, index: number) => index.toString())
      }
      .width('100%')
      .height(48)
    }
    .width('100%')
    // 底部组件避让导航条：容器 padding 把标签行推入安全区，容器自身底色铺满含导航条的
    // 整段（背景不避让），否则导航条那一段没有背景会「缺肉」。与 HistoryPage 底栏一致。
    .padding({ bottom: this.insets.bottom })
    // 底色同分区面板；收起时顶部 24vp 圆角，面板展开结束后变直角
    .borderRadius({
      topLeft: this.tabExpanded ? 0 : PANEL_RADIUS,
      topRight: this.tabExpanded ? 0 : PANEL_RADIUS
    })
    .backgroundColor(PANEL_BG)
  }

  // ---------- 弹窗 ----------

  // Logo 单选弹窗（视频 3s：默认/图片/文字/HTML 代码/无，左侧单选圆点）
  @Builder
  LogoTypeDialog() {
    Stack({ alignContent: Alignment.Center }) {
      Column() {
        Text($r('app.string.orig_ud'))
          .fontSize(16)
          .fontWeight(FontWeight.Bold)
          .fontColor($r('app.color.fg'))
          .width('100%')
          .padding({ left: 16, right: 16, top: 8, bottom: 8 })
          .margin({ bottom: 6 })
        ForEach(LOGO_TYPES_R, (_label: Resource, index: number) => {
          Row({ space: 24 }) {
            Circle({ width: 16, height: 16 })
              .fill(this.settings.homeLogoType === index ? $r('app.color.accent') : Color.Transparent)
              .stroke(this.settings.homeLogoType === index ? Color.Transparent : $r('app.color.dialog_border'))
              .strokeWidth(2)
            Text(LOGO_TYPES_R[index])
              .fontSize(14)
              .fontColor($r('app.color.fg'))
              .maxLines(1)
              .textOverflow({ overflow: TextOverflow.Ellipsis })
              .layoutWeight(1)
          }
          .width('100%')
          .padding({ left: 16, right: 16, top: 12, bottom: 12 })
          .onClick(() => {
            this.logoDialogShow = false
            // 类型在对应动作完成后才生效：文字/HTML 以输入弹窗确认、图片以选图成功为准，
            // 取消则维持原类型
            if (index === 0) {
              this.applyDefaultLogo()
            } else if (index === 1) {
              this.pickImage(true)
            } else if (index === 2) {
              this.openTextInput('text')
            } else if (index === 3) {
              this.openTextInput('html')
            } else if (index === 4) {
              this.settings.setHomeLogoHtml('<br>')
              this.settings.setHomeLogoType(4)
            }
          })
        }, (_label: Resource, index: number) => index.toString())
      }
      .width(this.dialogWidth())
      .borderRadius(18)
      .border({ width: 1, color: $r('app.color.dialog_border') })
      .backgroundColor($r('app.color.dialog_bg'))
      .padding({ top: 12, bottom: 12 })
      // 卡片吞掉点击：防止点标题/空白等无手势区域透传到遮罩误关弹窗
      .onClick(() => {
      })
    }
    .width('100%')
    .height('100%')
    .backgroundColor('rgba(0,0,0,0.4)')
    .onClick(() => {
      this.logoDialogShow = false
    })
  }

  // 文字 / HTML 代码输入弹窗（视频 8-10s）
  @Builder
  TextInputDialog() {
    Stack({ alignContent: Alignment.Center }) {
      Column({ space: 12 }) {
        Text(this.textKind === 'html' ? $r('app.string.orig_kn') : $r('app.string.orig_y9'))
          .fontSize(16)
          .fontWeight(FontWeight.Bold)
          .fontColor($r('app.color.fg'))
          .width('100%')
          .padding({ left: 16, right: 16, top: 8, bottom: 8 })
          .margin({ bottom: 6 })
        Row() {
          TextArea({ text: this.textDraft })
            .fontSize(14)
            .height(this.textKind === 'html' ? 110 : 70)
            .backgroundColor(Color.Transparent)
            .fontColor($r('app.color.fg'))
            .caretColor($r('app.color.accent'))
            .padding(0)
            .width('100%')
            .onChange((value: string) => {
              this.textDraft = value
            })
        }
        .width('100%')
        .padding({ left: 16, right: 16 })
        Row() {
          Blank().layoutWeight(1)
          UiaDialogButton({ label: $r('app.string.cancel'), onAction: () => {
            this.textKind = ''
          } })
          UiaDialogButton({ label: $r('app.string.confirm'), onAction: () => {
            if (this.textKind === 'html') {
              this.settings.setHomeLogoHtml(this.textDraft)
              this.settings.setHomeLogoType(3)
            } else {
              this.settings.setHomeLogoText(this.textDraft)
              this.settings.setHomeLogoType(2)
            }
            this.textKind = ''
          } })
        }
        .width('100%')
        .margin({ left: 16, right: 16, top: 12 })
      }
      .width(this.dialogWidth())
      .padding({ top: 12, bottom: 12 })
      .borderRadius(18)
      .border({ width: 1, color: $r('app.color.dialog_border') })
      .backgroundColor($r('app.color.dialog_bg'))
      // 卡片吞掉点击：防止点标题/正文/空白等无手势区域透传到遮罩误关弹窗
      .onClick(() => {
      })
    }
    .width('100%')
    .height('100%')
    .backgroundColor('rgba(0,0,0,0.4)')
    .onClick(() => {
      this.textKind = ''
    })
  }

  // 确认弹窗：清除网站图标缓存 / 重置为默认设置
  @Builder
  ConfirmDialog() {
    Stack({ alignContent: Alignment.Center }) {
      Column({ space: 12 }) {
        Text(this.confirmKind === 'clear' ? $r('app.string.orig_dv') : $r('app.string.orig_rw'))
          .fontSize(16)
          .fontWeight(FontWeight.Bold)
          .fontColor($r('app.color.fg'))
          .width('100%')
          .padding({ left: 16, right: 16, top: 8, bottom: 8 })
          .margin({ bottom: 6 })
        Text(this.confirmKind === 'clear' ? $r('app.string.orig_dw') : $r('app.string.orig_g8'))
          .fontSize(14)
          .fontColor($r('app.color.fg'))
          .width('100%')
          .padding({ left: 16, right: 16 })
        Row() {
          Blank().layoutWeight(1)
          UiaDialogButton({ label: $r('app.string.cancel'), onAction: () => {
            this.confirmKind = ''
          } })
          UiaDialogButton({ label: $r('app.string.confirm'), onAction: () => {
            if (this.confirmKind === 'clear') {
              this.settings.bumpIconEpoch()
              BrowserDb.getInstance().clearHomeFavIcons()
              const ctx = this.getUIContext().getHostContext()
              if (ctx !== undefined) {
                clearFaviconCache(ctx.filesDir)
              }
              showViaToastOptions(this.getUIContext(), { message: $r('app.string.cleared')})
            } else {
              this.settings.resetHomeStyle()
            }
            this.confirmKind = ''
            this.activeSlider = ''
            this.dragValue = -1
            // 重置后留在当前分类，条目按重置后的值刷新（背景分类按有无背景图决定色板/条目）
            this.syncBgPalette()
          } })
        }
        .width('100%')
        .margin({ left: 16, right: 16, top: 12 })
      }
      .width(this.dialogWidth())
      .padding({ top: 12, bottom: 12 })
      .borderRadius(18)
      .border({ width: 1, color: $r('app.color.dialog_border') })
      .backgroundColor($r('app.color.dialog_bg'))
      // 卡片吞掉点击：防止点标题/正文/空白等无手势区域透传到遮罩误关弹窗
      .onClick(() => {
      })
    }
    .width('100%')
    .height('100%')
    .backgroundColor('rgba(0,0,0,0.4)')
    .onClick(() => {
      this.confirmKind = ''
    })
  }

  // Logo 选「默认」：清 HTML、宽度 72、高度与圆角归 0（自适应）
  private applyDefaultLogo(): void {
    this.settings.setHomeLogoHtml('')
    this.settings.setHomeLogoWidth(72)
    this.settings.setHomeLogoHeight(0)
    this.settings.setHomeLogoCorner(0)
    this.settings.setHomeLogoType(0)
  }

  private openTextInput(kind: string): void {
    this.textDraft = kind === 'html' ? this.settings.homeLogoHtml : this.settings.homeLogoText
    this.textKind = kind
  }

  private pickImage(isLogo: boolean): void {
    const context = this.getUIContext().getHostContext()
    if (context === undefined) {
      return
    }
    try {
      const photoPicker = new photoAccessHelper.PhotoViewPicker()
      const options = new photoAccessHelper.PhotoSelectOptions()
      options.MIMEType = photoAccessHelper.PhotoViewMIMETypes.IMAGE_TYPE
      options.maxSelectNumber = 1
      photoPicker.select(options).then((result: photoAccessHelper.PhotoSelectResult) => {
        if (result.photoUris.length === 0) {
          return
        }
        // 将 Picker 临时 Uri 复制到私有目录，并保留源图格式，避免非 PNG 字节被误标成 PNG。
        const old = isLogo ? this.settings.homeLogoImage : this.settings.homeBgImage
        const dir = `${context.filesDir}/home`
        const uriPath = result.photoUris[0].split('?')[0]
        const uriName = uriPath.substring(uriPath.lastIndexOf('/') + 1)
        const dotIndex = uriName.lastIndexOf('.')
        const rawExtension = dotIndex >= 0 ? uriName.substring(dotIndex).toLowerCase() : '.img'
        const extension = ['.jpg', '.jpeg', '.png', '.webp', '.gif', '.bmp', '.heic', '.heif'].includes(rawExtension)
          ? rawExtension : '.img'
        const dest = `${dir}/${isLogo ? 'logo' : 'bg'}_${Date.now()}${extension}`
        try {
          if (!fileIo.accessSync(dir)) {
            fileIo.mkdirSync(dir, true)
          }
          const src = fileIo.openSync(result.photoUris[0], fileIo.OpenMode.READ_ONLY)
          const dst = fileIo.openSync(dest, fileIo.OpenMode.WRITE_ONLY | fileIo.OpenMode.CREATE | fileIo.OpenMode.TRUNC)
          fileIo.copyFileSync(src.fd, dst.fd)
          fileIo.closeSync(dst)
          fileIo.closeSync(src)
        } catch (error) {
          console.error(`copy home image failed: ${(error as BusinessError).message}`)
          return
        }
        if (isLogo) {
          // 选图片后类型 1、宽80/高80/圆角100
          this.settings.setHomeLogoImage(dest)
          this.settings.setHomeLogoWidth(80)
          this.settings.setHomeLogoHeight(80)
          this.settings.setHomeLogoCorner(100)
          this.settings.setHomeLogoType(1)
        } else {
          // 取图片左上角像素做界面主色取样，
          // 清空自设背景色、写图片路径，随后把列表换回参数条目。
          this.settings.setHomeBgColor('')
          this.settings.setHomeBgImage(dest)
          this.bgPalette = false
        }
        // 新路径已生效并驱动重渲染后再删旧文件（旧文件已不在组件树）
        if (old !== '' && old !== dest) {
          try {
            fileIo.unlinkSync(old)
          } catch (error) {
            // 旧文件不存在/已清理：忽略
          }
        }
      }).catch((error: BusinessError) => {
        console.error(`pick image failed: ${error.message}`)
      })
    } catch (error) {
      console.error('open photo picker failed')
    }
  }
}

@Builder
export function SettingsCustomPageBuilder() {
  SettingsCustomPage()
}

//以下是预览器使用的，冗余代码，闲时可以删除
@Entry
@ComponentV2
struct SettingsCustomPreview {
  build() {
    Navigation() {
      SettingsCustomPage()
    }
    .hideTitleBar(true)
    .mode(NavigationMode.Stack)
  }
}