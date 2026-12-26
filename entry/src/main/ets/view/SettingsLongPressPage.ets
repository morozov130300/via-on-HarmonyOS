import { consumeSearchTarget, SearchTargetHost } from '../common/SettingsSearchLocator'
import { AppSettings } from '../common/Settings'
import { IMAGE_SEARCH_ENGINES } from '../common/ImageSearch'
import { SearchEngineDef } from '../common/SearchEngines'
import { showViaConfirm } from '../components/ViaConfirmDialog'
import { AppBar, AppBarSpacer } from '../components/AppBar'
import { buildNavSlide } from './PageTransitions'
import { SettingsEdgeBackTracker } from '../common/SettingsEdgeBack'
import { VIEW_DRAG_CURVE } from '../common/SwipeBackGesture'
import { SettingCheckRow } from '../components/SettingRows'
import { ctxMenuIcon, ctxMenuIdOfSettings, ctxMenuSkinName } from '../components/ContextMenuPopup'

  // 长按菜单 16 项（顺序与文案逐项对齐，
// id 沿用 TabWeb 已消费的 open_new_tab/open_background/copy_link/share，
// 其余为图片/链接长按动作）
class LongPressEntry {
  id: string
  menuId: number
  label: string

  constructor(id: string, label: string) {
    this.id = id
    this.menuId = ctxMenuIdOfSettings(id)
    this.label = label
  }
}

const LONG_PRESS_ENTRIES: LongPressEntry[] = [
  new LongPressEntry('open_background', '后台打开'),
  new LongPressEntry('open_new_tab', '新标签打开'),
  new LongPressEntry('view_image', '查看图片'),
  new LongPressEntry('save_image', '保存图片'),
  new LongPressEntry('download_image', '下载图片'),
  new LongPressEntry('copy_image', '复制图片'),
  new LongPressEntry('share_image', '分享图片'),
  new LongPressEntry('search_by_image', '以图搜图'),
  new LongPressEntry('picture_mode', '看图模式'),
  new LongPressEntry('page_info', '页面信息'),
  new LongPressEntry('mark_ad', '标记广告'),
  new LongPressEntry('copy_link_text', '复制链接文本'),
  new LongPressEntry('free_select', '自由复制'),
  new LongPressEntry('scan_qr', '扫描二维码'),
  new LongPressEntry('copy_link', '复制链接'),
  new LongPressEntry('share', '分享')
]

// 定制长按菜单行 id → 本工程条目 id
const LP_SEARCH_IDS: Record<string, string> = {
  "open_background": "ssi_w_0",
  "open_new_tab": "ssi_w_1",
  "view_image": "ssi_w_2",
  "save_image": "ssi_w_6",
  "download_image": "ssi_w_38",
  "copy_image": "ssi_w_39",
  "share_image": "ssi_w_33",
  "search_by_image": "ssi_w_7",
  "picture_mode": "ssi_w_8",
  "page_info": "ssi_w_22",
  "mark_ad": "ssi_w_23",
  "copy_link_text": "ssi_w_29",
  "free_select": "ssi_w_35",
  "scan_qr": "ssi_w_34",
  "copy_link": "ssi_w_3",
  "share": "ssi_w_31"
}

@ComponentV2
export struct SettingsLongPressPage {
  private settings: AppSettings = AppSettings.getInstance()
  private navPathStack: NavPathStack = new NavPathStack()
  private settingsEdgeBackTracker: SettingsEdgeBackTracker = new SettingsEdgeBackTracker()
  // 左右推入转场：本页横向偏移由转场 delegate 驱动
  @Local slideOffset: string = '0'

  private bindAppBar(): void {
    AppBar.show({
      title: $r('app.string.customize_long_press_menu'),
      // AppBar 右上「重置」，弹确认框后恢复默认（仅隐藏 保存图片）
      rightText: $r('app.string.reset'),
      onRight: () => {
        this.confirmReset()
      },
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
    consumeSearchTarget(this.getUIContext(), params, host, 'searchScroll_SettingsLongPressPage', 'searchRoot_SettingsLongPressPage')
  }

  build() {
    NavDestination() {
      Column() {
        AppBarSpacer()
        Scroll(this.scroller) {
        Column() {
          ForEach(LONG_PRESS_ENTRIES, (entry: LongPressEntry) => {
            SettingCheckRow({
              rowLabel: entry.label,
              rowIcon: ctxMenuIcon(entry.menuId),
              rowIconName: ctxMenuSkinName(entry.menuId),
              searchId: LP_SEARCH_IDS[entry.id] ?? '',
              isChecked: !this.isHidden(entry.id),
              onCheckRow: (isOn: boolean): void => {
                this.setHidden(entry.id, !isOn)
              }
            })
          }, (entry: LongPressEntry) => entry.id)
          Text($r('app.string.orig_sw'))
            .fontSize(13)
            .fontColor($r('app.color.fg_secondary'))
            .width('100%')
            .padding({ left: 16, right: 16, top: 20, bottom: 8 })
          ForEach(IMAGE_SEARCH_ENGINES, (engine: SearchEngineDef) => {
            SettingCheckRow({
              rowLabel: engine.name,
              isChecked: !this.isHidden(engine.key),
              onCheckRow: (isOn: boolean): void => {
                this.setHidden(engine.key, !isOn)
              }
            })
          }, (engine: SearchEngineDef) => engine.key)
        }
        .width('100%')
        }
        .width('100%')
        .layoutWeight(1)
        .align(Alignment.Top)
.id('searchScroll_SettingsLongPressPage')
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
    .id('searchRoot_SettingsLongPressPage')
    .overlay(this.HlBox(), { align: Alignment.TopStart })
    .translate({ x: this.slideOffset })
    // 转场动画：页面推入自右滑入、返回自左滑出，
    // 时长 integer/b=220、accelerate_decelerate —— 改用鸿蒙原生 NavDestination 转场接口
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

  private isHidden(id: string): boolean {
    return this.settings.longPressHidden.indexOf(id) >= 0
  }

  private setHidden(id: string, hidden: boolean): void {
    const next: string[] = []
    for (let i = 0; i < this.settings.longPressHidden.length; i++) {
      if (this.settings.longPressHidden[i] !== id) {
        next.push(this.settings.longPressHidden[i])
      }
    }
    if (hidden) {
      next.push(id)
    }
    this.settings.setLongPressHidden(next)
  }

  // 「这将重置为默认长按菜单。」(rq) → 恢复默认，单按钮「重置」(at)
  // （E1 默认隐藏：保存图片/复制链接文本/复制图片）
  private confirmReset(): void {
    showViaConfirm(this.getUIContext(), {
      message: $r('app.string.reset_long_press_menu_msg'),
      confirm: {
        value: $r('app.string.reset'),
        action: () => {
          this.settings.setLongPressHidden(['save_image', 'copy_link_text', 'copy_image'])
        }
      }
    })
  }
}

@Builder
export function SettingsLongPressPageBuilder() {
  SettingsLongPressPage()
}
