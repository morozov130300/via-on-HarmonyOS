import { AppSettings } from '../common/Settings'
import { CopilotStore, AiSuggestion } from '../common/CopilotStore'
import { AppBar, AppBarSpacer } from '../components/AppBar'
import { buildNavSlide } from './PageTransitions'
import { SettingsEdgeBackTracker } from '../common/SettingsEdgeBack'
import { VIEW_DRAG_CURVE } from '../common/SwipeBackGesture'
import { BusinessError } from '@kit.BasicServicesKit'
import { computeDialogWidthVp } from '../components/UiaDialogCard'
import { ViaListDialog } from '../components/ViaListDialog'

// 原版 a9/z：AI 提示词列表页
// q3()：分组「系统提示词」(type1)/「消息模板」(type2)，组非空才显示组头
// 新建：AppBar 加号 → [系统提示词/消息模板] 选择 → 编辑页
// 长按行 → [编辑/删除] 对话框；点击行 → 编辑页
@ComponentV2
export struct SettingsAiPromptsPage {
  private store: CopilotStore = CopilotStore.getInstance()
  private navPathStack: NavPathStack = new NavPathStack()
  private settingsEdgeBackTracker: SettingsEdgeBackTracker = new SettingsEdgeBackTracker()
  // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
  @Local slideOffset: string = '0'
  @Local systemPrompts: AiSuggestion[] = []
  @Local templatePrompts: AiSuggestion[] = []
  @Local isEmpty: boolean = false

  private bindAppBar(): void {
    AppBar.show({
      title: $r('app.string.ai_prompts'),
      // 原版 z.b(1,1,ic_add,「新建」)：右上角加号 → 弹类型选择（系统提示词/消息模板）
      rightIcon: $r('app.media.uia_ic_add'),
      onRight: () => {
        this.pickNewType()
      },
      onBack: () => {
        this.navPathStack.pop()
      }
    }, this)
  }

  // 原版 t3()/q3()：加载并按 type 分组
  private async reload(): Promise<void> {
    const all = await this.store.suggestions()
    const system: AiSuggestion[] = []
    const template: AiSuggestion[] = []
    for (let i = 0; i < all.length; i++) {
      if (all[i].type === 1) {
        system.push(all[i])
      } else if (all[i].type === 2) {
        template.push(all[i])
      }
    }
    this.systemPrompts = system
    this.templatePrompts = template
    this.isEmpty = system.length === 0 && template.length === 0
  }

  // 原版 a9/z.s3(view, null)：新建时弹「系统提示词/消息模板」选择（无标题纯文本列表）
  private pickNewType(): void {
    this.menuItems = [$r('app.string.ai_system_prompts'), $r('app.string.ai_msg_templates')]
    this.menuOnSelect = (index: number): void => {
      this.closeMenuDialog()
      if (index === 0) {
        this.navPathStack.pushPathByName('aiPromptEdit', JSON.stringify({ type: 1 }), true)
      } else {
        this.navPathStack.pushPathByName('aiPromptEdit', JSON.stringify({ type: 2 }), true)
      }
    }
    this.openMenuDialog()
  }

  // ---- 原版 w5.k 列表弹窗共享状态（本页两处菜单共用，一次只显示一个）----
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
      console.error(`open prompts menu dialog failed: ${error.message}`)
    })
  }

  @Builder
  MenuDialog() {
    ViaListDialog({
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

  build() {
    NavDestination() {
      Column() {
        AppBarSpacer()
        Scroll() {
          Column() {
            // 原版 z8/r3.b：空列表占位视图
            if (this.isEmpty) {
              Text('¯\\_(ツ)_/¯')
                .fontSize(18)
                .fontColor($r('app.color.fg_secondary'))
                .margin({ top: 64 })
            }
            if (this.systemPrompts.length > 0) {
              this.GroupHeader($r('app.string.ai_system_prompts'))
              ForEach(this.systemPrompts, (item: AiSuggestion) => {
                this.PromptRow(item)
              }, (item: AiSuggestion) => `sys_${item.id}_${item.name}`)
            }
            if (this.templatePrompts.length > 0) {
              this.GroupHeader($r('app.string.ai_msg_templates'))
              ForEach(this.templatePrompts, (item: AiSuggestion) => {
                this.PromptRow(item)
              }, (item: AiSuggestion) => `tpl_${item.id}_${item.name}`)
            }
          }
          .width('100%')
        }
        .width('100%')
        .layoutWeight(1)
        .align(Alignment.Top)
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
      this.bindAppBar()
      this.reload()
    })
    .onWillAppear(() => {
      this.bindAppBar()
      this.reload()
    })
    .onShown(() => {
      this.bindAppBar()
      this.reload()
    })
    .onWillDisappear(() => {
      AppBar.maybeHide(this)
    })
  }

  @Builder
  GroupHeader(label: ResourceStr) {
    Text(label)
      .fontSize(13)
      .fontColor($r('app.color.fg_secondary'))
      .width('100%')
      .padding({ left: 16, right: 16, top: 14, bottom: 6 })
  }

  @Builder
  PromptRow(item: AiSuggestion) {
    Column() {
      Text(item.name)
        .fontSize(15)
        .fontColor($r('app.color.fg'))
        .maxLines(1)
    }
    .width('100%')
    .alignItems(HorizontalAlign.Start)
    .padding({ left: 16, right: 16, top: 13, bottom: 13 })
    .onClick(() => {
      // 原版 a9/z.s3(view, id)：点击进入编辑页
      this.navPathStack.pushPathByName('aiPromptEdit', JSON.stringify({ id: item.id }), true)
    })
    .gesture(LongPressGesture()
      .onAction(() => {
        this.itemMenu(item)
      }))
  }

  // 原版 a9/z.p3：长按弹「编辑/删除」列表对话框（w5.k.F 无标题两项）
  private itemMenu(item: AiSuggestion): void {
    this.menuItems = [$r('app.string.ai_edit'), $r('app.string.ai_delete')]
    this.menuOnSelect = (index: number): void => {
      this.closeMenuDialog()
      if (index === 0) {
        this.navPathStack.pushPathByName('aiPromptEdit', JSON.stringify({ id: item.id }), true)
      } else {
        this.store.deleteSuggestion(item.id).then(() => {
          this.reload()
        })
      }
    }
    this.openMenuDialog()
  }
}

@Builder
export function SettingsAiPromptsPageBuilder() {
  SettingsAiPromptsPage()
}
