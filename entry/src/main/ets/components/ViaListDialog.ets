import { UIContext } from '@kit.ArkUI'
import { ImmersiveLight } from '../common/ImmersiveLight'
import { computeDialogWidthVp } from './UiaDialogCard'
import { EdgeStretch } from '../common/EdgeStretch'
import { ViaStandardDialog } from './ViaStandardDialog'
import { UiaDialogButton } from './UiaDialogButton'

export interface ListOptions {
  title?: ResourceStr
  message?: ResourceStr
  items: ResourceStr[]
  checked?: number
  onSelect: (index: number) => void
  actionLabel?: ResourceStr
  onAction?: () => void
}

@Builder
function listContent(options: ListOptions, close: () => void) {
  ViaListDialog({
    title: options.title ?? '', message: options.message ?? '', items: options.items,
    isRadio: options.checked !== undefined, checkedIndex: options.checked ?? -1,
    actionLabel: options.actionLabel ?? '',
    onSelect: (index: number) => {
      if (!options.onAction) {
        close()
      }
      options.onSelect(index)
    },
    onAction: () => {
      close()
      options.onAction?.()
    }
  })
}

export function showViaList(ctx: UIContext, options: ListOptions): void {
  const prompt = ctx.getPromptAction()
  let id = -1
  const close = (): void => {
    if (id >= 0) {
      prompt.closeCustomDialog(id)
      id = -1
    }
  }
  prompt.openCustomDialog({
    width: computeDialogWidthVp(),
    builder: (): void => listContent(options, close),
    isModal: true,
    backgroundColor: ImmersiveLight.hostColor,
    systemMaterial: ImmersiveLight.current?.dialog,
    autoCancel: true,
    alignment: DialogAlignment.Center,
    maskColor: 'rgba(0,0,0,0.2)'
  }).then((value: number) => {
    id = value
  }).catch(() => {
    console.error('Failed to open list dialog')
  })
}


// 列表弹窗的共享实现，供全局长按菜单/选择列表复用：
//  - e0 / F：居中纯文本列表条目（layout w.xml：14sp style a6、padH 16、padV 12、居中）
//  - d0：单选列表条目（layout v.xml：左侧 16dp 圆形勾选圈、drawablePadding 24、14sp）
//  - Q/R：可选正文；T/U：可选底部动作按钮；f0：可选标题（16sp 粗体）
// 卡片壳 = layout u.xml：圆角 18dp、1dp 描边、上下 12dp 留白、遮罩 0.4、dialogTransition。
// 打开/关闭由调用方通过 getPromptAction().openCustomDialog / closeCustomDialog 控制。
@ComponentV2
export struct ViaListDialog {
  private readonly edgeStretch: EdgeStretch = new EdgeStretch(this.getUIContext())
  @Param title: ResourceStr = ''
  @Param message: ResourceStr = ''
  @Param @Require items: ResourceStr[] = []
  // >= 0 时单选模式该项画选中圈；isRadio = false 时不渲染圈
  @Param checkedIndex: number = -1
  @Param isRadio: boolean = false
  @Param actionLabel: ResourceStr = ''
  @Event onSelect: (index: number) => void = (index: number) => {}
  @Event onAction: () => void = () => {}

  // 16dp 圆形复选框在左，drawablePadding 24，
  // 14sp 文字（style a6），padV 12（a3）、padH 16
  @Builder
  RadioItem(label: ResourceStr, index: number) {
    Row({ space: 24 }) {
      Circle({ width: 16, height: 16 })
        .fill(this.checkedIndex === index ? $r('app.color.accent') : Color.Transparent)
        .stroke(this.checkedIndex === index ? Color.Transparent : $r('app.color.dialog_border'))
        .strokeWidth(2)
      Text(label)
        .fontSize(14)
        .fontColor($r('app.color.fg'))
        .maxLines(1)
        .textOverflow({ overflow: TextOverflow.Ellipsis })
        .layoutWeight(1)
    }
    .width('100%')
    .padding({ left: 16, right: 16, top: 12, bottom: 12 })
    .onClick(() => {
      this.onSelect(index)
    })
  }

  // 居中 TextView，padH 16、padV 12，14sp
  @Builder
  PlainItem(label: ResourceStr, index: number) {
    Text(label)
      .fontSize(14)
      .fontColor($r('app.color.fg'))
      .maxLines(1)
      .textOverflow({ overflow: TextOverflow.Ellipsis })
      .width('100%')
      .textAlign(TextAlign.Center)
      .padding({ left: 16, right: 16, top: 12, bottom: 12 })
      .onClick(() => {
        this.onSelect(index)
      })
  }

  build() {
    ViaStandardDialog({ systemBacked: true, title: this.title }) {
      Column() {
      if (this.message !== ('' as ResourceStr)) {
        Text(this.message)
          .fontSize(14)
          .fontColor($r('app.color.fg'))
          .maxLines(4)
          .textOverflow({ overflow: TextOverflow.Ellipsis })
          .width('100%')
          .padding({ left: 16, right: 16, top: 4, bottom: 4 })
      }
      Scroll(this.edgeStretch.scroller) {
        Column() {
          ForEach(this.items, (label: ResourceStr, index: number) => {
            if (this.isRadio) {
              this.RadioItem(label, index)
            } else {
              this.PlainItem(label, index)
            }
          }, (_label: ResourceStr, index: number) => `${index}`)
        }
        .width('100%')
      }
      .attributeModifier(this.edgeStretch)
      .constraintSize({ maxHeight: 384 })
      .width('100%')
      if (this.actionLabel !== ('' as ResourceStr)) {
        Row() {
          Blank().layoutWeight(1)
          UiaDialogButton({
            label: this.actionLabel,
            onAction: (): void => {
              this.onAction()
            }
          })
        }
        .width('100%')
        .margin({ left: 16, right: 16, top: 12 })
      }
      }
    }
  }
}
