import { ComponentContent, UIContext } from '@kit.ArkUI'
import { BusinessError } from '@kit.BasicServicesKit'
import { AppSettings } from '../common/Settings'
import { ViaIcon } from './ViaIcon'

// 底部气泡 toast：深色圆角气泡（#CC1E1E1E、圆角 30vp）、可选图标固定在最左（22vp、白色）、
// 白字 14fp（随字体大小缩放）、底部居中距底 120vp，默认 1600ms 自动消失；
// 出现/消失为 180ms 淡入上移/淡出下移；同一时刻只保留一个，新的会立即替换旧的。
@ObservedV2
class ViaToastRuntime {
  message: ResourceStr = ''
  icon: Resource | null = null
  @Trace shown: boolean = false
}

@ComponentV2
struct ViaToastBubble {
  @Param runtime: ViaToastRuntime = new ViaToastRuntime()
  @Local settings: AppSettings = AppSettings.getInstance()

  build() {
    Column() {
      Row() {
        if (this.runtime.icon !== null) {
          ViaIcon({ icon: this.runtime.icon, iconSize: 22, iconColor: '#FFFFFF' })
            .margin({ right: 4 })
        }
        Text(this.runtime.message)
          .fontSize(`${14 * this.settings.textZoom / 100}fp`)
          .fontColor('#FFFFFF')
          .padding({ left: 4, right: 4, top: 14, bottom: 14 })
          .constraintSize({ maxWidth: 360 })
      }
      .padding({ left: 16, right: 16 })
      .backgroundColor('#CC1E1E1E')
      .borderRadius(30)
      .margin({ left: 16, right: 16, top: 16 })
      .alignItems(VerticalAlign.Center)
      .opacity(this.runtime.shown ? 1 : 0)
      .translate({ y: this.runtime.shown ? 0 : 20 })
      .onAppear(() => {
        this.getUIContext().animateTo({ duration: 180, curve: Curve.EaseOut }, (): void => {
          this.runtime.shown = true
        })
      })
    }
    .width('100%')
    .alignItems(HorizontalAlign.Center)
  }
}

@Builder
function viaToastContent(rt: ViaToastRuntime): void {
  ViaToastBubble({ runtime: rt })
}

let toastContent: ComponentContent<ViaToastRuntime> | null = null
let toastRuntime: ViaToastRuntime | null = null
let toastHideTimer: number = -1
let toastCloseTimer: number = -1

function closeToastContent(ui: UIContext, content: ComponentContent<ViaToastRuntime>): void {
  ui.getPromptAction().closeCustomDialog(content).then((): void => {
    content.dispose()
  }).catch((_error: BusinessError): void => {
    content.dispose()
  })
}

function disposeCurrentToast(ui: UIContext): void {
  if (toastHideTimer >= 0) {
    clearTimeout(toastHideTimer)
    toastHideTimer = -1
  }
  if (toastCloseTimer >= 0) {
    clearTimeout(toastCloseTimer)
    toastCloseTimer = -1
  }
  const content = toastContent
  toastContent = null
  toastRuntime = null
  if (content !== null) {
    closeToastContent(ui, content)
  }
}

function hideViaToast(ui: UIContext): void {
  toastHideTimer = -1
  const rt = toastRuntime
  const content = toastContent
  if (rt === null || content === null) {
    return
  }
  ui.animateTo({ duration: 180, curve: Curve.EaseIn }, (): void => {
    rt.shown = false
  })
  toastCloseTimer = setTimeout((): void => {
    toastCloseTimer = -1
    if (toastContent !== content) {
      return
    }
    toastContent = null
    toastRuntime = null
    closeToastContent(ui, content)
  }, 180)
}

export interface ViaToastOptions {
  message: ResourceStr
  icon?: Resource | null
  duration?: number
}

export function showViaToastOptions(ui: UIContext, options: ViaToastOptions): void {
  showViaToast(ui, options.message, options.icon ?? null, options.duration ?? 1600)
}

// 展示气泡 toast；icon 为空时不显示图标，duration 默认 1600ms
export function showViaToast(ui: UIContext, message: ResourceStr, icon: Resource | null = null,
  duration: number = 1600): void {
  disposeCurrentToast(ui)
  const rt = new ViaToastRuntime()
  rt.message = message
  rt.icon = icon
  const content = new ComponentContent<ViaToastRuntime>(
    ui,
    wrapBuilder<[ViaToastRuntime]>(viaToastContent),
    rt
  )
  toastContent = content
  toastRuntime = rt
  ui.getPromptAction().openCustomDialog(content, {
    isModal: false,
    autoCancel: false,
    alignment: DialogAlignment.Bottom,
    offset: { dx: 0, dy: -120 }
  }).catch((error: BusinessError): void => {
    if (toastContent === content) {
      toastContent = null
      toastRuntime = null
    }
    content.dispose()
    console.error(`open toast failed: ${error.message}`)
  })
  toastHideTimer = setTimeout((): void => {
    hideViaToast(ui)
  }, duration)
}
