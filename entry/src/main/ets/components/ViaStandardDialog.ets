import { ImmersiveLight } from '../common/ImmersiveLight'
import { EdgeStretch } from '../common/EdgeStretch'
import { computeDialogWidthVp, dialogTransition } from './UiaDialogCard'
import { UiaDialogButton } from './UiaDialogButton'

export class ViaStandardDialogItem {
  label: ResourceStr = ''
  selected: boolean = false
  selectable: boolean = true
  action: () => void = (): void => {}
}

export class ViaStandardDialogAction {
  label: ResourceStr
  action: () => void

  constructor(label: ResourceStr = '', action: () => void = (): void => {}) {
    this.label = label
    this.action = action
  }
}

export function dialogActions(onCancel: () => void, onConfirm: () => void,
  confirmLabel: ResourceStr = $r('app.string.confirm')): ViaStandardDialogAction[] {
  return [
    new ViaStandardDialogAction($r('app.string.cancel'), onCancel),
    new ViaStandardDialogAction(confirmLabel, onConfirm)
  ]
}

// 单选传当前下标，多选传各行的勾选状态。
export function dialogSelectionItems(labels: ResourceStr[], selected: number | boolean[],
  onSelect: (index: number) => void): ViaStandardDialogItem[] {
  const items: ViaStandardDialogItem[] = []
  for (let i = 0; i < labels.length; i++) {
    const item = new ViaStandardDialogItem()
    item.label = labels[i]
    item.selected = typeof selected === 'number' ? i === selected : selected[i]
    item.action = (): void => onSelect(i)
    items.push(item)
  }
  return items
}

@ComponentV2
export struct ViaDialogInput {
  @Param @Require inputText: string
  @Param @Require placeholderText: ResourceStr
  @Param description: ResourceStr = ''
  @Param selectOnFocus: boolean = false
  @Event onInput: (text: string) => void = (_text: string): void => {}

  build() {
    Column() {
      if (this.description !== '') {
        Text(this.description)
          .fontSize(14)
          .fontColor($r('app.color.fg_secondary'))
          .width('100%')
          .padding({ right: 4, bottom: 4 })
      }
      TextInput({ placeholder: this.placeholderText, text: this.inputText })
        .selectAll(this.selectOnFocus)
        .fontSize(14)
        .fontColor($r('app.color.fg'))
        .placeholderColor($r('app.color.dialog_hint'))
        .placeholderFont({ size: 14 })
        .backgroundColor(Color.Transparent)
        .padding(0)
        .width('100%')
        .height(40)
        .margin({ top: 8 })
        .borderRadius(0)
        .border({ width: { bottom: 1 }, color: $r('app.color.dialog_border') })
        .onChange((value: string): void => this.onInput(value))
    }
    .width('100%')
    .padding({ left: 16, right: 12 })
  }
}

@ComponentV2
export struct ViaStandardDialog {
  @Param systemBacked: boolean = false
  private readonly edgeStretch: EdgeStretch = new EdgeStretch(this.getUIContext())
  @Param title: ResourceStr = ''
  @Param items: ViaStandardDialogItem[] = []
  @Param actions: ViaStandardDialogAction[] = []
  // 可选的左侧操作，例如删除站点例外。
  @Param leadingAction: ViaStandardDialogAction | null = null
  @Param selectable: boolean = false
  @Param message: ResourceStr = ''
  @Param maxListHeight: number = 384
  @BuilderParam content: () => void = this.emptyContent

  @Builder
  emptyContent() {}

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
        Text(this.message)
          .fontSize(14)
          .fontColor($r('app.color.fg'))
          .width('100%')
          .padding({ left: 16, right: 16, top: 8, bottom: 8 })
      }
      if (this.items.length > 0) {
        Scroll(this.edgeStretch.scroller) {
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
            }, (entry: ViaStandardDialogItem, index: number) =>
              `${index}_${typeof entry.label === 'string' ? entry.label : entry.label.id}_${entry.selected ? 1 : 0}`)
          }
          .width('100%')
        }
        .attributeModifier(this.edgeStretch)
        .constraintSize({ maxHeight: this.maxListHeight })
        .width('100%')
      }
      this.content()
      // 没有按钮时保留 12vp 底部留白。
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
    .backgroundColor(ImmersiveLight.innerColor($r('app.color.dialog_bg'), this.systemBacked))
    .borderRadius(18)
    .border({ width: 1, color: ImmersiveLight.innerColor($r('app.color.dialog_border'), this.systemBacked) })
    .transition(this.systemBacked && ImmersiveLight.current ? TransitionEffect.IDENTITY : dialogTransition())
    // 卡片吞掉点击：防止点标题/空白等无手势区域透传到调用方遮罩误关弹窗
    .onClick(() => {
    })
  }
}
