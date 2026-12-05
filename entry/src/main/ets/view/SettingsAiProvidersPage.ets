import { consumeSearchTarget, SearchTargetHost } from '../common/SettingsSearchLocator'
import { CopilotStore, AiBackend, presetBackend, AI_PRESET_ORDER_ZH } from '../common/CopilotStore'
import { AppSettings } from '../common/Settings'
import { SettingRadioRow } from '../components/SettingRows'
import { AppBar, AppBarSpacer } from '../components/AppBar'
import { buildNavSlide } from './PageTransitions'
import { SettingsEdgeBackTracker } from '../common/SettingsEdgeBack'
import { VIEW_DRAG_CURVE } from '../common/SwipeBackGesture'
import { BusinessError } from '@kit.BasicServicesKit'
import { computeDialogWidthVp } from '../components/UiaDialogCard'
import { ViaListDialog } from '../components/ViaListDialog'

// 原版 a9/k：AI 服务商列表页
// q3()：顶部「无」行 + 各服务商单选行（选中 = aibackend）
// s3(null)：右上「新建」→ 预设服务商选择（自定义 + 预设清单）→ 编辑页
// k3()：长按非「无」行 → [编辑, 删除]
@ComponentV2
export struct SettingsAiProvidersPage {
  private settings: AppSettings = AppSettings.getInstance()
  private store: CopilotStore = CopilotStore.getInstance()
  private navPathStack: NavPathStack = new NavPathStack()
  private settingsEdgeBackTracker: SettingsEdgeBackTracker = new SettingsEdgeBackTracker()
  // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
  @Local slideOffset: string = '0'
  @Local rows: AiBackend[] = []
  @Local noneSelected: boolean = false

  private bindAppBar(): void {
    AppBar.show({
      title: $r('app.string.ai_provider'),
      rightIcon: $r('app.media.uia_ic_add'),
      onRight: () => {
        this.pickNew()
      },
      onBack: () => {
        this.navPathStack.pop()
      }
    }, this)
  }

  // k.t3()/n3()：加载服务商列表
  private async reload(): Promise<void> {
    const list = await this.store.backends()
    const current = this.settings.aiBackend
    let none = true
    const rows: AiBackend[] = []
    for (let i = 0; i < list.length; i++) {
      if (list[i].id === current) {
        none = false
      }
      rows.push(list[i])
    }
    this.rows = rows
    this.noneSelected = none
  }

  // k.s3(null)：新建 → 预设选择（p9.s.d() 中文序；presetBackend 空则「自定义」）
  private pickNew(): void {
    const keys = AI_PRESET_ORDER_ZH
    if (keys.length === 0) {
      this.navPathStack.pushPathByName('aiProviderEdit', '', true)
      return
    }
    const items: ResourceStr[] = []
    for (let i = 0; i < keys.length; i++) {
      const preset = presetBackend(keys[i])
      items.push(preset === null ? $r('app.string.ai_custom_label') : preset.name)
    }
    this.menuTitle = $r('app.string.ai_new_label')
    this.menuItems = items
    this.menuOnSelect = (index: number): void => {
      this.closeMenuDialog()
      if (index >= 0 && index < keys.length) {
        // k.h3()：g6.i.g(r0, G3(strArrD[i10]))
        this.navPathStack.pushPathByName('aiProviderEdit', JSON.stringify({ preset: keys[index] }), true)
      }
    }
    this.openMenuDialog()
  }

  // ---- 原版 w5.k 列表弹窗共享状态（本页两处菜单共用，一次只显示一个）----
  @Local menuTitle: ResourceStr = ''
  @Local menuItems: ResourceStr[] = []
  private menuOnSelect: (index: number) => void = (index: number) => {}
  private menuDialogId: number = -1

  private openMenuDialog(): void {
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.MenuDialog()
      },
      isModal: true,
      backgroundColor: Color.Transparent,
      autoCancel: true,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.menuDialogId = dialogId
    }).catch((error: BusinessError) => {
      console.error(`open providers menu dialog failed: ${error.message}`)
    })
  }

  @Builder
  MenuDialog() {
    ViaListDialog({
      title: this.menuTitle,
      items: this.menuItems,
      onSelect: (index: number): void => {
        this.menuOnSelect(index)
      }
    })
  }

  private closeMenuDialog(): void {
    if (this.menuDialogId < 0) {
      return
    }
    this.getUIContext().getPromptAction().closeCustomDialog(this.menuDialogId)
    this.menuDialogId = -1
  }

  // k.u3()：选择服务商（相同则忽略；「无」= 置空）
  private async pick(id: string): Promise<void> {
    const current = this.settings.aiBackend
    const same = id === '' ? current === '' : id === current
    if (same) {
      return
    }
    this.settings.setAiBackend(id)
    this.reload()
  }

  // k.r3()：删除服务商（删除当前项 → u3(null) 置空，否则刷新）
  private async remove(id: string): Promise<void> {
    await this.store.deleteBackend(id)
    if (id === this.settings.aiBackend) {
      this.pick('')
    } else {
      this.reload()
    }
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
            // q3()：首行「无」
            SettingRadioRow({
              rowLabel: $r('app.string.ai_none_label'), searchId: 'ssi_o_1',
              isSelected: this.noneSelected,
              onTapRow: () => {
                this.pick('')
              }
            })
            ForEach(this.rows, (backend: AiBackend) => {
              SettingRadioRow({
                rowLabel: backend.name,
                isSelected: backend.id === this.settings.aiBackend,
                onTapRow: () => {
                  this.pick(backend.id)
                },
                onLongPressRow: () => {
                  this.itemMenu(backend)
                }
              })
            }, (backend: AiBackend) => `${backend.id}_${backend.name}_${backend.id === this.settings.aiBackend}`)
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
      this.reload()
    })
    .onWillAppear(() => {
      this.bindAppBar()
    })
    .onShown(() => {
      this.bindAppBar()
      this.reload()
    })
    .onWillDisappear(() => {
      AppBar.maybeHide(this)
    })
  }

  // k.k3()/j3()：长按菜单 [编辑, 删除]（原版 w5.k.F 无标题两项列表）
  private itemMenu(backend: AiBackend): void {
    this.menuTitle = ''
    this.menuItems = [$r('app.string.ai_edit'), $r('app.string.ai_delete')]
    this.menuOnSelect = (index: number): void => {
      this.closeMenuDialog()
      if (index === 0) {
        this.navPathStack.pushPathByName('aiProviderEdit', JSON.stringify({ id: backend.id }), true)
      } else {
        this.remove(backend.id)
      }
    }
    this.openMenuDialog()
  }
}

@Builder
export function SettingsAiProvidersPageBuilder() {
  SettingsAiProvidersPage()
}
