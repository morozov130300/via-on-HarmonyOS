import { computeDialogWidthVp } from './ViaDialogCard'
import { dialogTransition } from '../common/Transitions'
import { UiaDialogButton } from './UiaDialogButton'

// 原版 q5.k（7.4.0 混淆名 w5.k）列表弹窗的共享实现，供全局长按菜单/选择列表复用：
//  - e0 / F：居中纯文本列表条目（layout w.xml：14sp style a6、padH 16、padV 12、居中）
//  - d0：单选列表条目（layout v.xml：左侧 16dp 圆形勾选圈、drawablePadding 24、14sp）
//  - Q/R：可选正文；T/U：可选底部动作按钮；f0：可选标题（16sp 粗体）
// 卡片壳 = layout u.xml：圆角 18dp、1dp 描边、上下 12dp 留白、遮罩 0.4、dialogTransition。
// 打开/关闭由调用方通过 getPromptAction().openCustomDialog / closeCustomDialog 控制。
@ComponentV2
export struct ViaListDialog {
  @Param title: ResourceStr = ''
  @Param message: ResourceStr = ''
  @Param @Require items: ResourceStr[] = []
  // >= 0 时单选模式该项画选中圈；isRadio = false 时不渲染圈
  @Param checkedIndex: number = -1
  @Param isRadio: boolean = false
  @Param actionLabel: ResourceStr = ''
  @Event onSelect: (index: number) => void = (index: number) => {}
  @Event onAction: () => void = () => {}

  // 原版 layout v.xml + q5.d：16dp 圆形复选框在左，drawablePadding 24（dimen a4），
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

  // 原版 layout w.xml：居中 TextView，padH 16（a2）、padV 12（a3），14sp（style a6）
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
    Column() {
      if (this.title !== ('' as ResourceStr)) {
        Text(this.title)
          .fontSize(16)
          .fontWeight(FontWeight.Bold)
          .fontColor($r('app.color.fg'))
          .maxLines(1)
          .textOverflow({ overflow: TextOverflow.Ellipsis })
          .width('100%')
          .padding({ top: 8, bottom: 8 })
          .margin({ left: 16, right: 16, bottom: 6 })
      }
      if (this.message !== ('' as ResourceStr)) {
        Text(this.message)
          .fontSize(14)
          .fontColor($r('app.color.fg'))
          .maxLines(4)
          .textOverflow({ overflow: TextOverflow.Ellipsis })
          .width('100%')
          .padding({ left: 16, right: 16, top: 4, bottom: 4 })
      }
      Scroll() {
        Column() {
          ForEach(this.items, (label: ResourceStr, index: number) => {
            if (this.isRadio) {
              this.RadioItem(label, index)
            } else {
              this.PlainItem(label, index)
            }
          }, (label: ResourceStr, index: number) => `${index}`)
        }
        .width('100%')
      }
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
    .width(computeDialogWidthVp())
    .padding({ top: 12, bottom: 12 })
    .backgroundColor($r('app.color.dialog_bg'))
    .borderRadius(18)
    .border({ width: 1, color: $r('app.color.dialog_border') })
    .transition(dialogTransition())
  }
}
