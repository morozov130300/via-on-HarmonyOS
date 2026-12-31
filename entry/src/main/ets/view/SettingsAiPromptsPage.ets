import { ImmersiveLight } from '../common/ImmersiveLight'
import { EdgeStretch } from '../common/EdgeStretch'
import { AppSettings } from '../common/Settings'
import { CopilotStore, AiSuggestion } from '../common/CopilotStore'
import { AppBar, AppBarHeader } from '../components/AppBar'
import { SettingsPageMotion } from '../common/SettingsEdgeBack'
import { BusinessError } from '@kit.BasicServicesKit'
import { computeDialogWidthVp } from '../components/UiaDialogCard'
import { ViaListDialog } from '../components/ViaListDialog'

// AI 提示词列表页
// 系统提示词和消息模板各自分组，空组隐藏。
// 新建：AppBar 加号 → [系统提示词/消息模板] 选择 → 编辑页
// 长按行 → [编辑/删除] 对话框；点击行 → 编辑页
@ComponentV2
export struct SettingsAiPromptsPage {
  private readonly edgeStretch: EdgeStretch = new EdgeStretch(this.getUIContext())
  private store: CopilotStore = CopilotStore.getInstance()
  private navPathStack: NavPathStack = new NavPathStack()
  private pageMotion: SettingsPageMotion = new SettingsPageMotion()
  private pageBar: AppBar = new AppBar()
  @Local systemPrompts: AiSuggestion[] = []
  @Local templatePrompts: AiSuggestion[] = []
  @Local isEmpty: boolean = false

  private bindAppBar(): void {
    this.pageBar.apply({
      title: $r('app.string.ai_prompts'),
      // 右上角加号「新建」→ 弹类型选择（系统提示词/消息模板）
        rightIcon: $r('app.media.uia_skin_ic_add'),
        rightIconName: 'ic_add',
      onRight: () => {
        this.pickNewType()
      },
      onBack: () => {
        this.navPathStack.pop()
      }
    })
  }

  // 加载并按 type 分组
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

  // 新建时弹「系统提示词/消息模板」选择（无标题纯文本列表）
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

  // ---- 列表弹窗共享状态（本页两处菜单共用，一次只显示一个）----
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
      backgroundColor: ImmersiveLight.hostColor,
      systemMaterial: ImmersiveLight.current?.dialog,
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
        AppBarHeader({ bar: this.pageBar })
        Scroll(this.edgeStretch.scroller) {
          Column() {
            // 空列表占位视图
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
        .attributeModifier(this.edgeStretch)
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
    .gestureModifier(this.pageMotion)
    .translate({ x: this.pageMotion.x })
    .clipShape(this.pageMotion.clip)
    .customTransition(this.pageMotion.transition)
    .onReady((ctx: NavDestinationContext) => {
      this.navPathStack = ctx.pathStack
      this.pageMotion.attach(ctx, this.getUIContext())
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
    .onDisAppear(() => {
      this.pageMotion.detach()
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
    .padding({ left: 16, right: 16, top: 20, bottom: 20 })
    .onClick(() => {
      // 点击进入编辑页
      this.navPathStack.pushPathByName('aiPromptEdit', JSON.stringify({ id: item.id }), true)
    })
    .gesture(LongPressGesture()
      .onAction(() => {
        this.itemMenu(item)
      }))
  }

  // 长按弹「编辑/删除」列表对话框（无标题两项）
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
