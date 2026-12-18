import { computeDialogWidthVp, dialogTransition } from './ViaDialogCard'
import { UiaDialogButton } from './UiaDialogButton'

export class ViaStandardDialogItem {
  label: ResourceStr = ''
  selected: boolean = false
  selectable: boolean = true
  action: () => void = (): void => {}
}

export class ViaStandardDialogAction {
  label: ResourceStr = ''
  action: () => void = (): void => {}
}

@ComponentV2
export struct ViaStandardDialog {
  @Param title: ResourceStr = ''
  @Param items: ViaStandardDialogItem[] = []
  @Param actions: ViaStandardDialogAction[] = []
  // ep 左槽按钮（layout/t.xml 按钮行最左侧 TextView，visibility=gone，需要时传入）
  @Param leadingAction: ViaStandardDialogAction | null = null
  @Param selectable: boolean = false
  @Param message: ResourceStr = ''
  @Param maxListHeight: number = 384
  @BuilderParam content: () => void

  build() {
    Column() {
      if (this.title !== '') {
        Text(this.title)
          .fontSize(16)
          .fontWeight(FontWeight.Bold)
          .fontColor($r('app.color.fg'))
          .maxLines(1)
          .textOverflow({ overflow: TextOverflow.Ellipsis })
          .width('100%')
          .padding({ left: 16, right: 16, top: 8, bottom: 8 })
          .margin({ bottom: 6 })
      }
      if (this.message !== '') {
        // f9：padding 16/8（t.xml），style a6 14sp
        Text(this.message)
          .fontSize(14)
          .fontColor($r('app.color.fg'))
          .width('100%')
          .padding({ left: 16, right: 16, top: 8, bottom: 8 })
      }
      if (this.items.length > 0) {
        Scroll() {
          Column() {
            ForEach(this.items, (entry: ViaStandardDialogItem) => {
              Row({ space: this.selectable ? 24 : 0 }) {
                if (this.selectable) {
                  Circle({ width: 16, height: 16 })
                    .fill(entry.selected ? $r('app.color.accent') : Color.Transparent)
                    .stroke(entry.selected ? Color.Transparent : $r('app.color.dialog_border'))
                    .strokeWidth(2)
                }
                Text(entry.label)
                  .fontSize(14)
                  .fontColor($r('app.color.fg'))
                  .maxLines(1)
                  .textOverflow({ overflow: TextOverflow.Ellipsis })
                  .layoutWeight(1)
              }
              .width('100%')
              .padding({ left: 16, right: 16, top: 12, bottom: 12 })
              .onClick(() => {
                entry.action()
              })
            }, (entry: ViaStandardDialogItem) => `${entry.label}_${entry.selected ? 1 : 0}`)
          }
          .width('100%')
        }
        .constraintSize({ maxHeight: this.maxListHeight })
        .width('100%')
      }
      this.content()
      // 按钮行（t.xml：gravity end，ep 左槽 + Space(weight 1) + eo/eq，行本身无 margin）；
      // 行前 Space 12 无条件存在，无任何按钮时保留为底部 12dp 留白
      if (this.actions.length > 0 || this.leadingAction !== null) {
        Row() {
          if (this.leadingAction !== null) {
            UiaDialogButton({
              label: this.leadingAction.label,
              onAction: (): void => {
                if (this.leadingAction !== null) {
                  this.leadingAction.action()
                }
              }
            })
          }
          Blank().layoutWeight(1)
          ForEach(this.actions, (entry: ViaStandardDialogAction, index: number) => {
            UiaDialogButton({ label: entry.label, onAction: (): void => {
              entry.action()
            } })
          }, (_entry: ViaStandardDialogAction, index: number) => `dialog-action-${index}`)
        }
        .width('100%')
        .justifyContent(FlexAlign.End)
        .margin({ top: 12 })
      } else {
        Row().height(12)
      }
    }
    .width(computeDialogWidthVp())
    .padding({ top: 12 })
    .backgroundColor($r('app.color.dialog_bg'))
    .borderRadius(18)
    .border({ width: 1, color: $r('app.color.dialog_border') })
    .transition(dialogTransition())
    // 卡片吞掉点击：防止点标题/空白等无手势区域透传到调用方遮罩误关弹窗
    .onClick(() => {
    })
  }
}
