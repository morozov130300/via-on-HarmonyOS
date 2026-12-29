import { ImmersiveLight } from '../common/ImmersiveLight'
import { EdgeStretch } from '../common/EdgeStretch'
import { AppBar, AppBarHeader } from '../components/AppBar'
import { SettingsPageMotion } from '../common/SettingsEdgeBack'
import { RuleSubManager } from '../common/RuleSubscriptions'
import { common } from '@kit.AbilityKit'
import { BusinessError } from '@kit.BasicServicesKit'
import { computeDialogWidthVp } from '../components/UiaDialogCard'
import { UiaDialogButton } from '../components/UiaDialogButton'

// 规则订阅预览页——标题=订阅名（空回退「预览」），
// 规则行列表，点击行弹单行「预览」对话框（g6.n.l(W, line)）
@ComponentV2
export struct RulePreviewPage {
  private readonly edgeStretch: EdgeStretch = new EdgeStretch(this.getUIContext())
  private navPathStack: NavPathStack = new NavPathStack()
  private pageMotion: SettingsPageMotion = new SettingsPageMotion()
  private pageBar: AppBar = new AppBar()

  @Local lines: string[] = []
  @Local title: string = ''
  @Local dialogLine: string = ''
  private lineDialogId: number = -1

  private bindAppBar(): void {
    this.pageBar.apply({
      title: this.title,
      onBack: () => {
        this.navPathStack.pop()
      }
    })
  }

  build() {
    NavDestination() {
      Column() {
        AppBarHeader({ bar: this.pageBar })
        Scroll(this.edgeStretch.scroller) {
          Column() {
            if (this.lines.length === 0) {
              Text('暂无规则')
                .fontSize(14)
                .fontColor($r('app.color.fg_secondary'))
                .margin({ top: 20 })
                .width('100%')
                .textAlign(TextAlign.Center)
            }
            ForEach(this.lines, (line: string, index: number) => {
              // 单行文本，点击弹「预览」对话框
              Text(line)
                .fontSize(13)
                .fontColor($r('app.color.fg'))
                .width('100%')
                .maxLines(1)
                .textOverflow({ overflow: TextOverflow.Ellipsis })
                .padding({ left: 16, right: 16, top: 9, bottom: 9 })
                .onClick(() => {
                  this.showLineDialog(line)
                })
            }, (line: string, index: number) => `${index}-${line}`)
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
    .backgroundColor($r('app.color.page_bg'))
    .gestureModifier(this.pageMotion)
    .hideTitleBar(true)
    .translate({ x: this.pageMotion.x })
    .clipShape(this.pageMotion.clip)
    .customTransition(this.pageMotion.transition)
    .onReady((ctx: NavDestinationContext) => {
      this.navPathStack = ctx.pathStack
      this.pageMotion.attach(ctx, this.getUIContext())
      const param: object | undefined = ctx.pathInfo.param === undefined ? undefined : ctx.pathInfo.param as object
      if (param !== undefined) {
        const record = param as Record<string, string>
        const key = record['key'] ?? ''
        this.title = record['title'] !== undefined && record['title'] !== '' ? record['title'] : '预览'
        const context = this.getUIContext().getHostContext() as common.UIAbilityContext
        if (key !== '') {
          this.lines = RuleSubManager.getInstance().readSubLines(context, key)
        }
      } else {
        this.title = '预览'
      }
      this.bindAppBar()
    })
    .onWillAppear(() => {
      this.bindAppBar()
    })
    .onDisAppear(() => {
      this.pageMotion.detach()
    })
  }

  // 点击行弹对话框（标题「预览」+ 单键确定）
  private showLineDialog(line: string): void {
    this.dialogLine = line
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.LineDialog()
      },
      isModal: true,
      backgroundColor: ImmersiveLight.hostColor,
      systemMaterial: ImmersiveLight.current?.dialog,
      autoCancel: true,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.lineDialogId = dialogId
    }).catch((error: BusinessError) => {
      console.error(`open line dialog failed: ${error.message}`)
    })
  }

  private closeLineDialog(): void {
    if (this.lineDialogId < 0) {
      return
    }
    this.getUIContext().getPromptAction().closeCustomDialog(this.lineDialogId)
    this.lineDialogId = -1
  }

  @Builder
  LineDialog() {
    Column({ space: 14 }) {
      Text($r('app.string.ai_preview'))
        .fontSize(16)
        .fontWeight(FontWeight.Bold)
        .fontColor($r('app.color.fg'))
        .maxLines(1)
        .textOverflow({ overflow: TextOverflow.Ellipsis })
        .width('100%')
        .padding({ left: 16, right: 16, top: 8, bottom: 8 })
        .margin({ bottom: 6 })
      Text(this.dialogLine)
        .fontSize(13)
        .fontColor($r('app.color.fg'))
        .width('100%')
      Row() {
        Blank().layoutWeight(1)
        UiaDialogButton({ label: $r('app.string.confirm'), onAction: () => {
          this.closeLineDialog()
        } })
      }
      .width('100%')
      .margin({ top: 4 })
    }
    .width('100%')
    .padding(24)
    .backgroundColor(ImmersiveLight.innerColor($r('app.color.dialog_bg')))
    .borderRadius(18)
    .border({ width: 1, color: ImmersiveLight.innerColor($r('app.color.dialog_border')) })
  }
}

@Builder
export function RulePreviewPageBuilder() {
  RulePreviewPage()
}
