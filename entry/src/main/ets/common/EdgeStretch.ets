import { AnimatorResult, AttributeUpdater, RectShape } from '@kit.ArkUI'
import { createLinearAnimatorOptions } from './SmoothProgress'

type StretchTarget = ScrollAttribute | ListAttribute | GridAttribute

interface EdgeStretchOptions {
  scroller?: Scroller
  horizontal?: boolean
  onEnd?: () => void
}

const MAX_STRETCH: number = 0.05
const STIFFNESS: number = 200
const DAMPING_RATIO: number = 0.75
const DECAY: number = Math.sqrt(STIFFNESS) * DAMPING_RATIO
const FREQUENCY: number = Math.sqrt(STIFFNESS - DECAY * DECAY)
const RETURN_MS: number = 600
// 回弹越过零点或结束时仍按视口裁剪；清空裁剪会让滚动内容越界绘制。
const VIEWPORT_CLIP: RectShape = new RectShape({ width: '100%', height: '100%' })

// 每个滚动视口独立跟踪触点和惯性，变换只更新当前节点，不改滚动位置。
export class EdgeStretch extends AttributeUpdater<StretchTarget> {
  readonly scroller: Scroller
  private readonly ui: UIContext
  private readonly horizontal: boolean
  private readonly onEnd?: () => void
  private extent: number = 0
  private finger: number = -1
  private last: number = 0
  private cross: number = 0
  private dragging: boolean = false
  private anchorStart: boolean = true
  private stretch: number = 0
  private animator?: AnimatorResult
  private frameTime: number = 0
  private velocity: number = 0

  constructor(ui: UIContext, options: EdgeStretchOptions = {}) {
    super()
    this.ui = ui
    this.scroller = options.scroller ?? new Scroller()
    this.horizontal = options.horizontal ?? false
    this.onEnd = options.onEnd
  }

  initializeModifier(node: StretchTarget): void {
    node.edgeEffect(EdgeEffect.None)
    node.onSizeChange((_old: SizeOptions, size: SizeOptions): void => {
      this.extent = Number(this.horizontal ? size.width : size.height)
      this.reset()
    })
    node.onTouch((event: TouchEvent): void => this.touch(event))
    node.onScrollFrameBegin((offset: number, state: ScrollState): OnScrollFrameBeginHandlerResult => {
      const now = Date.now()
      const elapsed = now - this.frameTime
      this.velocity = state === ScrollState.Fling && elapsed > 0 && elapsed < 100
        ? offset * 1000 / elapsed : 0
      this.frameTime = now
      return { offsetRemain: offset }
    })
    node.onReachStart((): void => this.absorb(true))
    node.onReachEnd((): void => {
      this.absorb(false)
      this.onEnd?.()
    })
    node.onDetach((): void => this.reset())
  }

  onComponentChanged(node: StretchTarget): void {
    this.reset()
    this.initializeModifier(node)
  }

  private touch(event: TouchEvent): void {
    if (event.type === TouchType.Up || event.type === TouchType.Cancel || event.touches.length !== 1) {
      this.finger = -1
      this.frameTime = Date.now()
      this.release()
      return
    }
    const point = event.touches[0]
    // 窗口坐标不随列表自身的缩放变化。
    const pos = this.horizontal ? point.windowX : point.windowY
    const cross = this.horizontal ? point.windowY : point.windowX
    if (event.type === TouchType.Down) {
      this.finger = point.id
      this.velocity = 0
      this.dragging = false
      this.last = pos
      this.cross = cross
      return
    }
    if (event.type !== TouchType.Move || this.finger !== point.id || this.extent <= 0) {
      return
    }
    const delta = pos - this.last
    if (!this.dragging) {
      if (Math.max(Math.abs(delta), Math.abs(cross - this.cross)) < 5) {
        return
      }
      if (Math.abs(delta) <= Math.abs(cross - this.cross)) {
        this.finger = -1
        return
      }
      this.dragging = true
    }
    this.last = pos
    if (delta === 0) {
      return
    }
    const start = delta > 0
    const offset = this.scroller.currentOffset()
    const atEdge = start ? (this.horizontal ? offset.xOffset : offset.yOffset) <= 0 : this.scroller.isAtEnd()
    if (!atEdge) {
      this.release()
      return
    }
    this.cancelReturn()
    if (start !== this.anchorStart) {
      this.anchorStart = start
      this.stretch = 0
    }
    const pull = Math.abs(delta) / this.extent * 0.15
    this.draw(Math.min(MAX_STRETCH, this.stretch + pull * (1 - this.stretch / MAX_STRETCH)))
  }

  private absorb(start: boolean): void {
    // 首次布局、内容变化和程序定位也会触发到边事件，只接收朝向该边界的惯性帧。
    const speed = start ? -this.velocity : this.velocity
    if (speed <= 0 || this.finger >= 0 || Date.now() - this.frameTime > 80) {
      return
    }
    this.velocity = 0
    this.cancelReturn()
    this.anchorStart = start
    this.draw(Math.min(MAX_STRETCH, this.ui.vp2px(speed) / 80000))
    this.release()
  }

  private draw(amount: number): void {
    this.stretch = amount
    const scale = 1 + amount
    const pivot = this.anchorStart ? '0%' : '100%'
    const node = this.attribute
    if (!node) {
      return
    }
    // 按缩放的倒数裁剪远端，避免覆盖视口外的标题、搜索栏和底栏。
    const span = this.extent / scale
    const inset = this.anchorStart ? 0 : this.extent - span
    if (this.horizontal) {
      node.scale({ x: scale, y: 1, centerX: pivot })
      node.clipShape(amount > 0 ? new RectShape({ width: span, height: '100%' }).offset({ x: inset, y: 0 }) : VIEWPORT_CLIP)
    } else {
      node.scale({ x: 1, y: scale, centerY: pivot })
      node.clipShape(amount > 0 ? new RectShape({ width: '100%', height: span }).offset({ x: 0, y: inset }) : VIEWPORT_CLIP)
    }
  }

  private release(): void {
    if (this.animator || this.stretch === 0) {
      return
    }
    const initial = this.stretch
    const anim = this.ui.createAnimator(createLinearAnimatorOptions(RETURN_MS))
    this.animator = anim
    anim.onFrame = (progress: number): void => {
      // 单位质量、初速度为零的欠阻尼弹簧，按实际时间求位移。
      const t = progress * RETURN_MS / 1000
      const phase = FREQUENCY * t
      this.draw(initial * Math.exp(-DECAY * t) * (Math.cos(phase) + DECAY / FREQUENCY * Math.sin(phase)))
    }
    anim.onFinish = (): void => {
      this.animator = undefined
      this.draw(0)
    }
    anim.play()
  }

  private cancelReturn(): void {
    if (this.animator) {
      this.animator.onFrame = (): void => {}
      this.animator.onFinish = (): void => {}
      this.animator.cancel()
      this.animator = undefined
    }
  }

  private reset(): void {
    this.cancelReturn()
    this.finger = -1
    this.velocity = 0
    this.frameTime = 0
    if (this.stretch !== 0) {
      this.draw(0)
    }
  }
}
