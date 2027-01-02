import { UIContext } from '@kit.ArkUI'
import { PageTimers } from '../common/PageTimers'
import { AppSettings } from '../common/Settings'
import { UiaIcon } from './UiaIcon'

const FADE_MS: number = 180

// 根页面只绘制一个气泡。替换时同时取消上一条的隐藏和移除回调。
@ObservedV2
class ViaToastRuntime {
  @Trace message: ResourceStr | null = null
  @Trace icon: Resource | null = null
  @Trace shown: boolean = false
  private readonly timers: PageTimers = new PageTimers()

  show(ui: UIContext, message: ResourceStr, icon: Resource | null, duration: number): void {
    this.timers.clear()
    this.message = message
    this.icon = icon
    this.shown = false
    ui.animateTo({ duration: FADE_MS, curve: Curve.EaseOut }, (): void => {
      this.shown = true
    })
    this.timers.schedule((): void => {
      ui.animateTo({ duration: FADE_MS, curve: Curve.EaseIn }, (): void => {
        this.shown = false
      })
      this.timers.schedule((): void => this.clear(), FADE_MS)
    }, duration)
  }

  clear(): void {
    this.timers.clear()
    this.shown = false
    this.message = null
    this.icon = null
  }
}

const toastRuntime = new ViaToastRuntime()

@ComponentV2
export struct ViaToastHost {
  private readonly runtime: ViaToastRuntime = toastRuntime
  @Local settings: AppSettings = AppSettings.getInstance()

  aboutToDisappear(): void {
    this.runtime.clear()
  }

  build() {
    if (this.runtime.message !== null) {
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
          .flexShrink(1)
      }
      .padding({ left: 16, right: 16 })
      .backgroundColor($r('app.color.feedback_bubble_bg'))
      .borderRadius(30)
      .constraintSize({ maxWidth: 'calc(100% - 32vp)' })
      .alignItems(VerticalAlign.Center)
      .position({ x: '50%', y: '100%' })
      .markAnchor({ x: '50%', y: '100%' })
      .zIndex(41)
      .opacity(this.runtime.shown ? 1 : 0)
      .translate({ y: this.runtime.shown ? -120 : -100 })
      // 气泡、图标和文字在进场、停留、退场期间均不参与触摸测试。
      .hitTestBehavior(HitTestMode.BLOCK_DESCENDANTS)
    }
  }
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
  toastRuntime.show(ui, message, icon, duration)
}
