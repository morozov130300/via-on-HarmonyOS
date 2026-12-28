import { AnimatorResult, RectShape } from '@kit.ArkUI'
import { createLinearAnimatorOptions } from './SmoothProgress'
import { SwipeBackGesture, TOUCH_SLOP_VP, VIEW_DRAG_CURVE } from './SwipeBackGesture'
import { buildNavSlide, NAV_SLIDE_EXIT_RATIO } from '../view/PageTransitions'

// 非设置页面仍由自己的返回回调完成出栈。
export class SettingsEdgeBackTracker {
  private gesture: SwipeBackGesture = new SwipeBackGesture()

  width(): number {
    return this.gesture.width()
  }

  onPanStart(event: GestureEvent): void {
    this.gesture.onDown()
  }

  onPanUpdate(event: GestureEvent): number {
    return this.gesture.onMove(event.offsetX, event.offsetY)
  }

  onPanEnd(event: GestureEvent): boolean {
    return this.gesture.onUp(event.velocityX, event.velocityY)
  }

  settleDuration(commit: boolean, velocityX: number): number {
    return this.gesture.settleDuration(commit, velocityX)
  }

  onPanCancel(): number {
    const duration = this.gesture.settleDuration(false, 0)
    this.gesture.onCancel()
    return duration
  }
}

// 一个导航栈只允许一组页面参与交互返回。按实例 ID 匹配，允许同名路由多次入栈。
@ObservedV2
export class SettingsSwipeRevealState {
  private static stacks: WeakMap<NavPathStack, SettingsSwipeRevealState> = new WeakMap()
  private pages: Map<string, SettingsPageMotion> = new Map()
  private front?: SettingsPageMotion
  private back?: SettingsPageMotion
  private proxy?: NavigationTransitionProxy
  private animator?: AnimatorResult
  private onRestored?: () => void
  private finishPending?: boolean
  private widthVp: number = 0
  @Trace active: boolean = false
  @Trace progress: number = 0
  @Trace revealHome: boolean = false
  @Trace homeX: number = 0
  @Trace homeClip?: RectShape

  static forStack(stack: NavPathStack): SettingsSwipeRevealState {
    let state = SettingsSwipeRevealState.stacks.get(stack)
    if (state === undefined) {
      state = new SettingsSwipeRevealState()
      SettingsSwipeRevealState.stacks.set(stack, state)
    }
    return state
  }

  register(id: string, page: SettingsPageMotion): void {
    this.pages.set(id, page)
  }

  unregister(id: string): void {
    this.pages.delete(id)
  }

  begin(page: SettingsPageMotion, stack: NavPathStack, widthVp: number): void {
    if (this.active || stack.size() === 0) {
      return
    }
    this.front = page
    this.widthVp = widthVp
    this.active = true
    this.revealHome = stack.size() === 1
    stack.pop()
  }

  transition(operation: NavigationOperation, ended: (success: boolean) => void): NavigationAnimatedTransition | undefined {
    if (!this.active || operation !== NavigationOperation.POP) {
      return undefined
    }
    return {
      isInteractive: true,
      transition: (proxy: NavigationTransitionProxy): void => {
        this.proxy = proxy
        this.back = this.pages.get(proxy.to.navDestinationId ?? '')
        this.move(this.progress)
        if (this.finishPending !== undefined) {
          this.finish(this.finishPending)
        }
      },
      onTransitionEnd: (success: boolean): void => {
        const restored = this.onRestored
        ended(success)
        this.reset()
        if (!success) {
          restored?.()
        }
      }
    }
  }

  move(progress: number): void {
    this.progress = progress
    const x = this.widthVp * progress
    const backX = -Math.max(this.widthVp * NAV_SLIDE_EXIT_RATIO, 66) * (1 - progress)
    // 设置背景可透明，限制上一级的可见范围，避免文字穿过当前页。
    const clip = new RectShape({ width: x - backX, height: '100%' })
    if (this.front) {
      this.front.x = x
    }
    if (this.back) {
      this.back.x = backX
      this.back.clip = clip
    } else if (this.revealHome) {
      this.homeX = backX
      this.homeClip = clip
    }
    this.proxy?.updateTransition?.(progress)
  }

  settle(ui: UIContext, commit: boolean, duration: number, onRestored?: () => void): void {
    this.onRestored = onRestored
    const start = this.progress
    const end = commit ? 1 : 0
    if (start === end || duration === 0) {
      this.finish(commit)
      return
    }
    const animator = ui.createAnimator(createLinearAnimatorOptions(duration))
    this.animator = animator
    animator.onFrame = (t: number): void => {
      this.move(start + (end - start) * VIEW_DRAG_CURVE.interpolate(t))
    }
    animator.onFinish = (): void => {
      this.animator = undefined
      this.move(end)
      this.finish(commit)
    }
    animator.play()
  }

  private finish(commit: boolean): void {
    const proxy = this.proxy
    if (!proxy) {
      // 极短的拖动可能先于导航回调结束。
      this.finishPending = commit
    } else if (commit) {
      proxy.finishTransition()
    } else {
      proxy.cancelTransition?.()
    }
  }

  reset(): void {
    const animator = this.animator
    if (animator) {
      animator.onFinish = (): void => {}
      animator.onFrame = (): void => {}
      animator.cancel()
      this.animator = undefined
    }
    if (this.front) {
      this.front.x = 0
    }
    if (this.back) {
      this.back.x = 0
      this.back.clip = undefined
    }
    this.front = undefined
    this.back = undefined
    this.proxy = undefined
    this.onRestored = undefined
    this.finishPending = undefined
    this.revealHome = false
    this.homeClip = undefined
    this.active = false
    this.progress = 0
  }
}

// 手势安装在整个目的页，标题栏、正文和空白处使用相同的位移。
@ObservedV2
export class SettingsPageMotion implements GestureModifier {
  @Trace x: number | string = 0
  @Trace clip?: RectShape
  private gesture: SwipeBackGesture = new SwipeBackGesture()
  private stack?: NavPathStack
  private ui?: UIContext
  private state?: SettingsSwipeRevealState
  private id: string = ''
  private dragging: boolean = false
  private guard?: () => boolean
  private confirm?: () => void

  attach(ctx: NavDestinationContext, ui: UIContext, guard?: () => boolean, confirm?: () => void): void {
    this.stack = ctx.pathStack
    this.ui = ui
    this.id = ctx.navDestinationId ?? ''
    this.state = SettingsSwipeRevealState.forStack(ctx.pathStack)
    this.state.register(this.id, this)
    this.guard = guard
    this.confirm = confirm
  }

  detach(): void {
    // 手势触发的临时出栈可能取消，只在节点卸载后释放页面。
    this.state?.unregister(this.id)
  }

  transition = (operation: NavigationOperation, enter: boolean): NavDestinationTransition[] | undefined => {
    const ui = this.ui
    if (ui === undefined || this.state?.active) {
      return undefined
    }
    return buildNavSlide(ui, operation, enter, (value: string): void => {
      this.x = value
    })
  }

  applyGesture(event: UIGestureEvent): void {
    event.addGesture(new PanGestureHandler({ fingers: 1, direction: PanDirection.Horizontal, distance: TOUCH_SLOP_VP })
      .onActionStart((event: GestureEvent): void => {
        this.gesture.setWidth(Number(event.target.area.width))
        this.gesture.onDown()
        this.update(event)
      })
      .onActionUpdate((event: GestureEvent): void => this.update(event))
      .onActionEnd((event: GestureEvent): void => {
        this.release(this.gesture.onUp(event.velocityX, event.velocityY), event.velocityX)
      })
      .onActionCancel((): void => {
        this.release(false, 0)
        this.gesture.onCancel()
      }))
  }

  private update(event: GestureEvent): void {
    const state = this.state
    const stack = this.stack
    if (!state || !stack || (!this.dragging && state.active)) {
      return
    }
    const progress = this.gesture.onMove(event.offsetX, event.offsetY)
    if (progress < 0) {
      return
    }
    if (!this.dragging) {
      state.begin(this, stack, this.gesture.width())
      this.dragging = state.active
    }
    if (this.dragging) {
      state.move(progress)
    }
  }

  private release(commit: boolean, velocity: number): void {
    const ui = this.ui
    if (!this.dragging || !ui) {
      return
    }
    this.dragging = false
    // 需要确认时先恢复路由和页面，确认框的操作再决定是否退出。
    const blocked = commit && this.guard?.() === true
    const leave = commit && !blocked
    this.state?.settle(ui, leave, this.gesture.settleDuration(leave, velocity), blocked ? this.confirm : undefined)
  }
}
