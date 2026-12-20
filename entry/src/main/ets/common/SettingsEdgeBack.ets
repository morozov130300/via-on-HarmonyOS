import { SwipeBackGesture } from './SwipeBackGesture'

@ObservedV2
export class SettingsSwipeRevealState {
  @Trace active: boolean = false
  @Trace committing: boolean = false
  @Trace progress: number = 0
  private proxy: NavigationTransitionProxy | undefined = undefined
  private finishRequested: boolean = false
  private cancelRequested: boolean = false

  private static instance: SettingsSwipeRevealState = new SettingsSwipeRevealState()

  static getInstance(): SettingsSwipeRevealState {
    return SettingsSwipeRevealState.instance
  }

  start(): void {
    this.active = true
    this.committing = false
    this.progress = 0
    this.finishRequested = false
    this.cancelRequested = false
    this.proxy = undefined
  }

  setProxy(proxy: NavigationTransitionProxy): void {
    this.proxy = proxy
    proxy.updateTransition?.(this.progress)
    if (this.finishRequested) {
      this.finishRequested = false
      proxy.finishTransition()
    } else if (this.cancelRequested) {
      this.cancelRequested = false
      proxy.cancelTransition?.()
    }
  }

  update(progress: number): void {
    this.progress = progress
    this.proxy?.updateTransition?.(progress)
  }

  beginCommit(): void {
    this.committing = true
    if (this.proxy === undefined) {
      this.finishRequested = true
    } else {
      this.proxy.finishTransition()
    }
  }

  cancel(): void {
    this.committing = false
    if (this.proxy === undefined) {
      this.cancelRequested = true
    } else {
      this.proxy.cancelTransition?.()
    }
  }

  finishCancel(): void {
    this.active = false
    this.committing = false
    this.progress = 0
    this.proxy = undefined
  }

  finishCommit(): void {
    this.active = false
    this.committing = false
    this.progress = 0
    this.proxy = undefined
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
    return this.gesture.onMove(event.offsetX, event.offsetY)
  }

  // 抬手判定：true = 提交返回（页面直接 pop），false = 回弹
  onPanEnd(event: GestureEvent): boolean {
    return this.gesture.onUp(event.velocityX, event.velocityY)
  }

  // 结算时长，封顶 600ms
  settleDuration(commit: boolean, velocityX: number): number {
    return this.gesture.settleDuration(commit, velocityX)
  }

  // d0.c.j(0)：取消 → 回弹
  onPanCancel(): number {
    const duration: number = this.gesture.settleDuration(false, 0)
    this.gesture.onCancel()
    return duration
  }
}
