import { consumeSearchTarget, SearchTargetHost } from '../common/SettingsSearchLocator'
import { i18n } from '@kit.LocalizationKit'
import { AppSettings } from '../common/Settings'
import { SEARCH_ENGINES, SearchEngineDef, getBuiltinEngines } from '../common/SearchEngines'
import { AppBar, AppBarSpacer } from '../components/AppBar'
import { SettingCheckRow } from '../components/SettingRows'
import { buildNavSlide } from './PageTransitions'
import { SettingsEdgeBackTracker } from '../common/SettingsEdgeBack'
import { VIEW_DRAG_CURVE } from '../common/SwipeBackGesture'

interface EngineRow {
  // 引擎 int id（内置负数、自定义记录主键 ≥1）
  id: number
  key: string
  name: string
  subtitle: string
  enabled: boolean
}

// 搜索工具栏设置页
// 行1 = 启用搜索工具栏开关（默认启用）；
// 「搜索引擎」分节 = 内置+自定义引擎行：副标题「默认」仅默认引擎，
// 勾选 = 从禁用表(searchToolbarDisabled)增删（默认引擎不可禁用），
// 长按拖拽重排写 searchToolbarOrder；未出现在顺序表的引擎排在最后
@ComponentV2
export struct SettingsSearchToolbarPage {
  private settings: AppSettings = AppSettings.getInstance()
  private navPathStack: NavPathStack = new NavPathStack()
  private settingsEdgeBackTracker: SettingsEdgeBackTracker = new SettingsEdgeBackTracker()
  // 左右推入转场：本页横向偏移由转场 delegate 驱动
  @Local slideOffset: string = '0'
  @Local rows: EngineRow[] = []

  private bindAppBar(): void {
    AppBar.show({
      title: $r('app.string.orig_t9'),
      onBack: () => {
        this.navPathStack.pop()
      }
    }, this)
  }

  aboutToAppear(): void {
    this.reload()
  }

  private allEngines(): SearchEngineDef[] {
    const locale = i18n.System.getSystemLanguage()
    const isChina = i18n.System.getSystemRegion().toUpperCase() === 'CN'
    const engines = getBuiltinEngines(isChina, locale.startsWith('ru'))
    const all: SearchEngineDef[] = []
    for (let i = 0; i < engines.length; i++) {
      all.push(engines[i])
    }
    for (let i = 0; i < this.settings.customEngines.length; i++) {
      const entry = this.settings.customEngines[i]
      all.push(new SearchEngineDef(`custom:${entry.id}`, entry.name, entry.template, entry.id))
    }
    // 按 searchToolbarOrder（int id 逗号串）中的位置排序，未登记的排最后（保持原相对序）
    const order = this.settings.searchToolbarOrder
    const rank = (engine: SearchEngineDef): number => {
      const idx = order.indexOf(String(engine.id))
      return idx >= 0 ? idx : Number.MAX_SAFE_INTEGER
    }
    all.sort((a: SearchEngineDef, b: SearchEngineDef): number => rank(a) - rank(b))
    return all
  }

  private reload(): void {
    const disabled = this.settings.searchToolbarDisabled.split(',')
    const defKey = this.settings.engineKey
    const rows: EngineRow[] = []
    const engines = this.allEngines()
    for (let i = 0; i < engines.length; i++) {
      const engine = engines[i]
      rows.push({
        id: engine.id,
        key: engine.key,
        name: engine.name,
        subtitle: engine.key === defKey ? '默认' : '',
        enabled: engine.key === defKey || disabled.indexOf(String(engine.id)) < 0
      })
    }
    this.rows = rows
  }

  // 存储格式：引擎 int id 逗号串
  private persistDisabled(): void {
    const disabled: string[] = []
    for (let i = 0; i < this.rows.length; i++) {
      if (!this.rows[i].enabled) {
        disabled.push(String(this.rows[i].id))
      }
    }
    this.settings.setSearchToolbarDisabled(disabled.join(','))
  }

  private persistOrder(): void {
    const ids: string[] = []
    for (let i = 0; i < this.rows.length; i++) {
      ids.push(String(this.rows[i].id))
    }
    this.settings.setSearchToolbarOrder(ids.join(','))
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
    consumeSearchTarget(this.getUIContext(), params, host, 'searchScroll_SettingsSearchToolbarPage', 'searchRoot_SettingsSearchToolbarPage')
  }

  build() {
    NavDestination() {
      Column() {
        AppBarSpacer()
        // 单一列表，[0]=开关行 [1]=「搜索引擎」分组头 [2..]=引擎行；
        // ItemTouchHelper 长按拖拽仅对 index≥2 生效，落下后 v3() 把顺序写入 e2 键（searchToolbarOrder）
        List() {
          ListItem() {
            SettingCheckRow({
              rowLabel: $r('app.string.orig_hn'), searchId: 'ssi_i6_1',
              isChecked: this.settings.searchToolbarEnabled,
              onCheckRow: (isOn: boolean) => {
                this.settings.setSearchToolbarEnabled(isOn)
              }
            })
          }
          ListItem() {
            Row() {
              Text($r('app.string.search_engine'))
                .fontSize(13)
                .fontColor($r('app.color.fg_secondary'))
            }
            .width('100%')
            .padding({ left: 16, right: 16, top: 14, bottom: 6 })
          }
          ForEach(this.rows, (row: EngineRow, index: number) => {
            ListItem() {
              Row({ space: 12 }) {
                Column({ space: 2 }) {
                  Text(row.name)
                    .fontSize(15)
                    .fontColor(this.settings.searchToolbarEnabled ? $r('app.color.fg') : $r('app.color.fg_secondary'))
                  if (row.subtitle !== '') {
                    Text(row.subtitle)
                      .fontSize(12)
                      .fontColor($r('app.color.fg_secondary'))
                  }
                }
                .alignItems(HorizontalAlign.Start)
                .layoutWeight(1)
                Checkbox()
                  .select(row.enabled)
                  .enabled(this.settings.searchToolbarEnabled && row.subtitle === '')
                  .onChange((value: boolean) => {
                    // 副标题非空（默认引擎）不可切换
                    if (row.subtitle !== '') {
                      return
                    }
                    this.rows[index].enabled = value
                    this.persistDisabled()
                  })
              }
              .width('100%')
              .height(52)
              .padding({ left: 16, right: 16 })
              .opacity(this.settings.searchToolbarEnabled ? 1 : 0.5)
              .onClick(() => {
                if (!this.settings.searchToolbarEnabled || row.subtitle !== '') {
                  return
                }
                this.rows[index].enabled = !this.rows[index].enabled
                this.persistDisabled()
                this.reload()
              })
            }
          }, (row: EngineRow) => `${row.key}_${row.enabled}_${row.subtitle}`)
        }
        .width('100%')
        .layoutWeight(1)
        .edgeEffect(EdgeEffect.Spring)
        .id('searchScroll_SettingsSearchToolbarPage')
        .onItemDragStart((event: ItemDragInfo, index: number) => {
          // index<2（开关/分组头）不可拖拽
          if (index < 2) {
            return
          }
          return this.DragPreview(this.rows[index - 2])
        })
        .onItemDrop((event: ItemDragInfo, itemIndex: number, insertIndex: number, isSuccess: boolean) => {
          if (!isSuccess || itemIndex < 2 || insertIndex < 2 || itemIndex === insertIndex) {
            return
          }
          const from = itemIndex - 2
          const to = insertIndex - 2
          const moved = this.rows.splice(from, 1)[0]
          this.rows.splice(to, 0, moved)
          // 拖拽落下后顺序写入 searchToolbarOrder
          this.persistOrder()
        })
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
    .id('searchRoot_SettingsSearchToolbarPage')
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

  @Builder
  DragPreview(row: EngineRow) {
    Column() {
      Text(row.name)
        .fontSize(15)
        .fontColor($r('app.color.fg'))
    }
    .alignItems(HorizontalAlign.Start)
    .padding({ left: 16, right: 16 })
    .constraintSize({ minWidth: '100%' })
    .height(52)
    .justifyContent(FlexAlign.Center)
    .backgroundColor($r('app.color.surface'))
  }
}

@Builder
export function SettingsSearchToolbarPageBuilder() {
  SettingsSearchToolbarPage()
}
