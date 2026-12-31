import { ComponentContent, UIContext } from '@kit.ArkUI'
import { BusinessError } from '@kit.BasicServicesKit'
import { AppSettings } from '../common/Settings'
import { UiaIcon } from './UiaIcon'

// 底部提示气泡使用主题前景色，首部可显示 22vp 图标。
// 文字 14fp（随字体大小缩放）、底部居中距底 120vp，默认 1600ms 自动消失。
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
          UiaIcon({ icon: this.runtime.icon, iconSize: 22, iconColor: $r('app.color.feedback_bubble_fg') })
            .margin({ right: 4 })
        }
        Text(this.runtime.message)
          .fontSize(`${14 * this.settings.textZoom / 100}fp`)
          .fontColor($r('app.color.feedback_bubble_fg'))
          .padding({ left: 4, right: 4, top: 14, bottom: 14 })
          .constraintSize({ maxWidth: 360 })
      }
      .padding({ left: 16, right: 16 })
      .backgroundColor($r('app.color.feedback_bubble_bg'))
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
    .height('100%')
    .justifyContent(FlexAlign.End)
    .padding({ bottom: 120 })
    .alignItems(HorizontalAlign.Center)
    .hitTestBehavior(HitTestMode.None)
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
  try {
    ui.getOverlayManager().removeComponentContent(content)
  } catch {
    // 窗口销毁后无需再移除浮层。
  } finally {
    content.dispose()
  }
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
  // 普通浮层不接管返回键，提示期间的下一次返回仍交给当前页面。
  try {
    ui.getOverlayManager().addComponentContent(content)
  } catch (error) {
    toastContent = null
    toastRuntime = null
    content.dispose()
    console.error(`open toast failed: ${(error as BusinessError).message}`)
    return
  }
  toastHideTimer = setTimeout((): void => {
    hideViaToast(ui)
  }, duration)
}
