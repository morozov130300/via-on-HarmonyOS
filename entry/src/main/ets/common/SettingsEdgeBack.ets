import { SwipeBackGesture, VIEW_DRAG_CURVE } from './SwipeBackGesture'
import { image } from '@kit.ImageKit'

@ObservedV2
export class SettingsSwipeRevealState {
  @Trace active: boolean = false
  @Trace progress: number = 0
  @Trace preview: image.PixelMap | undefined = undefined
  private frames: Map<number, image.PixelMap> = new Map()
  private ui: UIContext | undefined = undefined
  private depth: number = 0
  private generation: number = 0

  push(ui: UIContext, depth: number): void {
    this.ui = ui
    this.depth = depth
    try {
      this.frames.set(depth, ui.getComponentSnapshot().getSync('uiaSettingsWindow'))
    } catch {
      this.frames.delete(depth)
    }
    this.preview = this.frames.get(depth)
  }

  pop(depth: number): void {
    this.reset()
    while (this.depth > depth) {
      this.frames.delete(this.depth--)
    }
    this.preview = this.frames.get(this.depth)
    if (this.depth === 0) {
      this.ui = undefined
    }
  }

  drag(progress: number): void {
    if (this.preview !== undefined && progress >= 0) {
      this.generation++
      this.active = true
      this.progress = progress
    }
  }

  rebound(duration: number): void {
    if (!this.active) {
      return
    }
    const generation = this.generation
    this.ui?.animateTo({
      duration: duration, curve: VIEW_DRAG_CURVE,
      onFinish: (): void => {
        if (generation === this.generation) {
          this.reset()
        }
      }
    }, () => {
      this.progress = 0
    })
  }
  private static instance: SettingsSwipeRevealState = new SettingsSwipeRevealState()

  static getInstance(): SettingsSwipeRevealState {
    return SettingsSwipeRevealState.instance
  }

  reset(): void {
    this.generation++
    this.active = false
    this.progress = 0
  }
}

// 全站页面共用的「滑动返回」跟踪器。
//
// 语义对齐滑动返回容器：
// 判定细节在 common/SwipeBackGesture.ets：整屏可起手（setEdgeSize(-2)）、
// 阈值 = min(200dp / 宽, 0.46)（setScrollThresholdSize(200dp)）、
// 松手速度门槛 300px/s 且大于 |vy| 且大于阈值 2/5（d0.c.l）。
//
// 页面用法（d0.B()/c.l 的等价）：
//   onPanUpdate 返回进度（<0 = 尚未捕获，页面不动）→ 页面写 slideOffset = progress × 宽
//   onPanEnd 返回是否提交；未提交时用 settleDuration 跑回弹（曲线 VIEW_DRAG_CURVE）
export class SettingsEdgeBackTracker {
  private gesture: SwipeBackGesture = new SwipeBackGesture()

  // 视口宽（vp）：d0.A() 用它把 200dp 阈值换算成比例
  setWidth(widthVp: number): void {
    this.gesture.setWidth(widthVp)
  }

  width(): number {
    return this.gesture.width()
  }

  onPanStart(event: GestureEvent): void {
    this.gesture.onDown()
  }

  // 返回当前进度：-1 = 尚未捕获（页面据此不动）
  onPanUpdate(event: GestureEvent): number {
    const progress: number = this.gesture.onMove(event.offsetX, event.offsetY)
    SettingsSwipeRevealState.getInstance().drag(progress)
    return progress
  }

  // 抬手判定：true = 提交返回（页面直接 pop），false = 回弹
  onPanEnd(event: GestureEvent): boolean {
    const commit: boolean = this.gesture.onUp(event.velocityX, event.velocityY)
    if (!commit) {
      SettingsSwipeRevealState.getInstance().rebound(this.gesture.settleDuration(false, event.velocityX))
    }
    return commit
  }

  // 结算时长，封顶 600ms
  settleDuration(commit: boolean, velocityX: number): number {
    return this.gesture.settleDuration(commit, velocityX)
  }

  // d0.c.j(0)：取消 → 回弹
  onPanCancel(): number {
    const duration: number = this.gesture.settleDuration(false, 0)
    SettingsSwipeRevealState.getInstance().rebound(duration)
    this.gesture.onCancel()
    return duration
  }
}
