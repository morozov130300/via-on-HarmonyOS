import { AnimatorOptions, AnimatorResult } from '@kit.ArkUI'
import { DECELERATE_CURVE } from './Transitions'

// 进度动画内部域 0..1000；80% 阈值 = 800
const PROGRESS_MAX: number = 1000
const PROGRESS_THRESHOLD: number = 800

// 进度动画四条分支
const KIND_RUSH: number = 0   // 冲 80% 阈值 + 走到目标
const KIND_QUAD: number = 1   // 二次方冲到阈值
const KIND_LINEAR: number = 2 // 线性走到目标
const KIND_FADE: number = 3   // 到 max 且 alpha 渐隐，结束隐藏归零

// 带平滑过渡的线性进度状态机：输入 0..1000 域的目标进度，
// 每次变化都经数值动画过渡；到 max 后淡出、隐藏并归零。
// 状态变更经 onChange 回调通知（value 仍为 0..1000 域）。
export class SmoothProgressAnimator {
  visible: boolean = false
  alpha: number = 1.0
  // 当前进度（0..1000 域）
  value: number = 0
  // 0 = 未显示，1 = 显示中
  private shown: number = 0
  private animator: AnimatorResult | null = null
  private readonly onChange: (visible: boolean, alpha: number, value: number) => void
  private readonly createAnimator: (duration: number) => AnimatorResult

  constructor(onChange: (visible: boolean, alpha: number, value: number) => void,
    createAnimator: (duration: number) => AnimatorResult) {
    this.onChange = onChange
    this.createAnimator = createAnimator
  }

  // 取消进行中的动画并归零到未显示
  reset(): void {
    this.cancelAnimator()
    this.value = 0
    this.shown = 0
    this.visible = false
    this.emit()
  }

  // 目标进度入栈：未显示且未到 max 时先显示
  feed(progress: number, force: boolean): void {
    if (this.shown === 0 && progress < PROGRESS_MAX) {
      this.alpha = 1.0
      this.visible = true
      this.shown = 1
      this.emit()
    }
    if (this.shown !== 0) {
      this.animateTo(progress, this.value, force)
    }
  }

  // 守卫：目标未到 max 且当前非 0 且间距 < max/8 → 不启动新动画
  private animateTo(target: number, current: number, force: boolean): void {
    if (target < PROGRESS_MAX && current !== 0 && Math.abs(target - current) < PROGRESS_MAX / 8) {
      return
    }
    // 先取消上一个动画并把 alpha 复位成 1
    this.cancelAnimator()
    this.alpha = 1.0
    let duration = Math.abs(current - target)
    const threshold = PROGRESS_THRESHOLD
    if (target < threshold) {
      if (force || current < target) {
        // 分支 a：时长 = |800-目标|*30 + |当前-目标|
        const rush = Math.abs(threshold - target) * 30 + duration
        const ratio = duration === 0 ? 0 : rush / duration
        this.startAnimator(target, current, rush, KIND_RUSH, ratio)
        return
      }
      // 分支 b：时长 = |800-当前|*30，二次方插值
      duration = Math.abs(threshold - current) * 30
      this.startAnimator(target, current, duration, KIND_QUAD, 0)
      return
    }
    if (target < PROGRESS_MAX) {
      // 分支 c：时长 = |当前-目标|，线性插值
      this.startAnimator(target, current, duration, KIND_LINEAR, 0)
      return
    }
    // 分支 d：目标已到 max，时长减半，进度冲到 max 且 alpha 1→0，结束后隐藏归零
    this.startAnimator(target, current, duration / 2, KIND_FADE, 0)
  }

  // 0..1 数值动画 + 减速插值
  private startAnimator(target: number, current: number, duration: number, kind: number,
    ratio: number): void {
    if (duration <= 0) {
      this.applyFrame(target, current, 1, kind, ratio)
      this.finish(kind)
      return
    }
    const animator = this.createAnimator(duration)
    this.animator = animator
    animator.onFrame = (progress: number): void => {
      const t = DECELERATE_CURVE.interpolate(progress)
      this.applyFrame(target, current, t, kind, ratio)
    }
    animator.onFinish = (): void => {
      if (this.animator === animator) {
        this.animator = null
      }
      this.finish(kind)
    }
    animator.play()
  }

  // 各分支的进度公式
  private applyFrame(target: number, current: number, f: number, kind: number, ratio: number): void {
    let next = 0
    if (kind === KIND_RUSH) {
      // a：current + min(ratio*f, 1)*(target-current) + f*|800-target|
      next = current + Math.min(ratio * f, 1.0) * (target - current) + f * Math.abs(PROGRESS_THRESHOLD - target)
    } else if (kind === KIND_QUAD) {
      // b：current + f²*|800-current|
      next = current + f * f * Math.abs(PROGRESS_THRESHOLD - current)
    } else if (kind === KIND_LINEAR) {
      // c：current + f*(target-current)
      next = current + f * (target - current)
    } else {
      // d：current + (max-current)*f，同时 alpha 1-f
      next = current + (PROGRESS_MAX - current) * f
      this.alpha = 1.0 - f
    }
    this.value = Math.max(0, Math.min(PROGRESS_MAX, Math.round(next)))
    this.emit()
  }

  // 渐隐分支结束：隐藏 + 归零 + 复位
  private finish(kind: number): void {
    if (kind !== KIND_FADE) {
      return
    }
    this.visible = false
    this.value = 0
    this.shown = 0
    this.emit()
  }

  private cancelAnimator(): void {
    if (this.animator !== null) {
      // 先摘掉回调再取消，避免 cancel 触发 onFinish 误走收尾
      const animator = this.animator
      this.animator = null
      animator.onFrame = (): void => {}
      animator.onFinish = (): void => {}
      animator.cancel()
    }
  }

  private emit(): void {
    this.onChange(this.visible, this.alpha, this.value)
  }
}

// 供组件创建 0..1 线性数值动画器的选项（减速插值由状态机在回调里叠加）
export function createLinearAnimatorOptions(duration: number): AnimatorOptions {
  return {
    duration: duration,
    // ArkUI 原生 animator 的 easing 是字符串曲线，无法直接传 ICurve。
    // 显式 'linear' 让 onFrame 的 progress 为 [begin,end] 线性原值。
    easing: 'linear',
    delay: 0,
    fill: 'forwards',
    direction: 'normal',
    iterations: 1,
    begin: 0,
    end: 1
  }
}
