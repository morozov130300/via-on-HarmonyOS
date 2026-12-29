import { ComponentContent, UIContext } from '@kit.ArkUI'
import { BusinessError } from '@kit.BasicServicesKit'
import { UiaDialogButton } from './UiaDialogButton'
import { ViaDialogInput, ViaStandardDialog } from './ViaStandardDialog'

@ObservedV2
export class ViaDialogText {
  readonly initialText: string
  @Trace text: string

  constructor(initialText: string) {
    this.initialText = initialText
    this.text = initialText
  }
}

@ObservedV2
export class ViaDialogCheck {
  label: ResourceStr
  @Trace checked: boolean = false

  constructor(label: ResourceStr) {
    this.label = label
  }
}

// 确认弹窗（卡片式）：
// 标题 16sp 粗体、正文 14sp、动作 14sp 蓝字右对齐、18dp 圆角 + 1dp 描边、dim 0.4。
// 用于统一替换鸿蒙系统 AlertDialog（系统样式与卡片不一致）。
@ComponentV2
export struct ViaConfirmDialog {
  @Param title: ResourceStr = ''
  @Param @Require message: ResourceStr
  @Param leftLabel: ResourceStr = ''
  @Param rightLabel: ResourceStr = ''
  @Param check: ViaDialogCheck | undefined = undefined
  @Param input: ViaDialogText | undefined = undefined
  @Event onLeft: () => void = (): void => {}
  @Event onRight: () => void = (): void => {}

  build() {
    ViaStandardDialog({ title: this.title }) {
      Column() {
      if (this.message !== '') {
        Scroll() {
          Text(this.message)
            .fontSize(14)
            .fontColor($r('app.color.dialog_text'))
            .width('100%')
            .padding({ left: 16, right: 16, top: 8, bottom: 8 })
        }
        .constraintSize({ maxHeight: 320 })
      }

      if (this.input !== undefined) {
        ViaDialogInput({
          inputText: this.input.text,
          placeholderText: this.input.initialText,
          selectOnFocus: true,
          onInput: (text: string): void => {
            if (this.input !== undefined) {
              this.input.text = text
            }
          }
        })
      }

      if (this.check !== undefined) {
        Row({ space: 10 }) {
          Checkbox()
            .select(this.check.checked)
            .selectedColor($r('app.color.accent'))
            .onChange((value: boolean) => {
              if (this.check !== undefined) {
                this.check.checked = value
              }
            })
          Text(this.check.label)
            .fontSize(14)
            .fontColor($r('app.color.dialog_text'))
            .layoutWeight(1)
            .onClick(() => {
              if (this.check !== undefined) {
                this.check.checked = !this.check.checked
              }
            })
        }
        .width('100%')
        .padding({ left: 16, right: 16, top: 8, bottom: 8 })
      }

      Row() {
        Blank()
        UiaDialogButton({
          label: this.leftLabel,
          actionEnabled: this.leftLabel !== '',
          onAction: (): void => {
            this.onLeft()
          }
        })
        UiaDialogButton({
          label: this.rightLabel,
          actionEnabled: this.rightLabel !== '',
          onAction: (): void => {
            this.onRight()
          }
        })
      }
      .width('100%')
      .height(48)
      .alignItems(VerticalAlign.Center)
      }
    }
  }
}

export class ViaDialogButtonSpec {
  value: ResourceStr = ''
  action?: () => void
  // 允许单项自定义文字色（如删除项用强调色）
  fontColor?: ResourceColor
}

// 兼容 AlertDialog.show / showAlertDialog 的原参数形态，便于逐点替换。
export class ViaConfirmOptions {
  title?: ResourceStr
  message: ResourceStr = ''
  check?: ViaDialogCheck
  input?: ViaDialogText
  primaryButton?: ViaDialogButtonSpec
  secondaryButton?: ViaDialogButtonSpec
  confirm?: ViaDialogButtonSpec
  cancel?: () => void
  autoCancel?: boolean
}

// ComponentContent 为 @Builder 提供 ArkUI 组件构建上下文。
class ViaConfirmRuntime {
  title: ResourceStr = ''
  message: ResourceStr = ''
  check?: ViaDialogCheck
  input?: ViaDialogText
  leftLabel: ResourceStr = ''
  rightLabel: ResourceStr = ''
  onLeft: () => void = (): void => {}
  onRight: () => void = (): void => {}
}

@Builder
function viaConfirmContent(rt: ViaConfirmRuntime): void {
  ViaConfirmDialog({
    title: rt.title,
    message: rt.message,
    check: rt.check,
    input: rt.input,
    leftLabel: rt.leftLabel,
    rightLabel: rt.rightLabel,
    onLeft: rt.onLeft,
    onRight: rt.onRight
  })
}

// 以卡片样式打开确认框；按钮按原顺序左右排布。
export function showViaConfirm(ctx: UIContext, opts: ViaConfirmOptions): () => void {
  let content: ComponentContent<ViaConfirmRuntime> | null = null
  const closeThen = (action?: () => void): void => {
    const dialogContent = content
    if (dialogContent === null) {
      return
    }
    content = null
    try {
      ctx.getPromptAction().closeCustomDialog(dialogContent).then((): void => {
        dialogContent.dispose()
      }).catch((error: BusinessError): void => {
        console.error(`close confirm dialog failed: ${error.message}`)
        dialogContent.dispose()
      })
    } catch {
      dialogContent.dispose()
    } finally {
      action?.()
    }
  }

  let leftLabel: ResourceStr = ''
  let rightLabel: ResourceStr = ''
  let leftAction: () => void = (): void => closeThen(opts.cancel)
  let rightAction: () => void = (): void => closeThen(opts.cancel)

  const primary = opts.primaryButton
  const secondary = opts.secondaryButton
  const confirmBtn = opts.confirm
  if (secondary !== undefined) {
    leftLabel = primary !== undefined ? primary.value : ''
    leftAction = (): void => closeThen(primary !== undefined ? primary.action : opts.cancel)
    rightLabel = secondary.value
    rightAction = (): void => closeThen(secondary.action)
  } else if (confirmBtn !== undefined) {
    rightLabel = confirmBtn.value
    rightAction = (): void => closeThen(confirmBtn.action)
  } else if (primary !== undefined) {
    rightLabel = primary.value
    rightAction = (): void => closeThen(primary.action)
  }

  const runtime = new ViaConfirmRuntime()
  runtime.title = opts.title !== undefined ? opts.title : ''
  runtime.message = opts.message
  runtime.check = opts.check
  runtime.input = opts.input
  runtime.leftLabel = leftLabel
  runtime.rightLabel = rightLabel
  runtime.onLeft = leftAction
  runtime.onRight = rightAction
  const dialogContent = new ComponentContent<ViaConfirmRuntime>(
    ctx,
    wrapBuilder<[ViaConfirmRuntime]>(viaConfirmContent),
    runtime
  )
  content = dialogContent
  // 系统返回、弹窗打开失败和按钮关闭只允许一个路径完成回调。
  const dismissed = (): void => {
    if (content === dialogContent) {
      content = null
      dialogContent.dispose()
      opts.cancel?.()
    }
  }
  try {
    ctx.getPromptAction().openCustomDialog(dialogContent, {
      isModal: true,
      autoCancel: opts.autoCancel !== undefined ? opts.autoCancel : true,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)',
      onDidDisappear: dismissed
    }).catch((error: BusinessError): void => {
      dismissed()
      console.error(`open confirm dialog failed: ${error.message}`)
    })
  } catch {
    dismissed()
  }
  return (): void => closeThen(opts.cancel)
}
