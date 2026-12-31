import { UiaIcon } from './UiaIcon'
import { display, AnimatorOptions, AnimatorResult } from '@kit.ArkUI'
import { ACCELERATE_DECELERATE_CURVE } from '../common/Transitions'

// 朗读悬浮控件
// 贴左边缘的圆角控制条，36vp 热区内显示 22vp 图标，
// 垂直拖拽范围 [88dp, 父高-控件高-88dp]，
// 播放中左图标 3000ms 线性旋转、右图标（停止）隐藏
let lastFloatY: number = -1

const DRAG_BOUND_VP: number = 88
const WIDGET_HEIGHT_VP: number = 48

// 旋转动画：线性、3000ms、无限循环、每次从当前角度再转 360°。
const SPIN_DURATION: number = 3000

@ComponentV2
export struct ReadAloudFloat {
  @Param playing: boolean = false
  @Event onAction: (action: number) => void = (_action: number) => {
  }
  @Local spinAngle: number = 0
  @Local posY: number = -1
  private screenH: number = 0
  private dragStartY: number = 0
  // 旋转动画器
  private spinAnimator: AnimatorResult | null = null

  aboutToAppear(): void {
    // 初次显示 translationY = 父高/2；记录值跨实例保留
    try {
      const d = display.getDefaultDisplaySync()
      this.screenH = d.height / (d.densityPixels > 0 ? d.densityPixels : 1)
    } catch (error) {
      this.screenH = 640
    }
    if (lastFloatY >= 0) {
      this.posY = lastFloatY
    } else {
      this.posY = this.screenH / 2
    }
    this.syncSpin(this.playing)
  }

  aboutToDisappear(): void {
    // 控件销毁：显式取消动画
    this.stopSpin()
  }

  // 状态变化时启停旋转动画
  @Monitor('playing')
  onPlayingChanged(): void {
    this.syncSpin(this.playing)
  }

  private syncSpin(playing: boolean): void {
    if (playing) {
      this.startSpin()
    } else {
      this.stopSpin()
    }
  }

  // 播放分支：动画器为 null 才新建
  private startSpin(): void {
    if (this.spinAnimator !== null) {
      return
    }
    const from = this.spinAngle
    const options: AnimatorOptions = {
      duration: SPIN_DURATION,
      easing: 'linear',
      delay: 0,
      fill: 'forwards',
      direction: 'normal',
      iterations: -1,
      begin: from,
      end: from + 360
    }
    const animator = this.getUIContext().createAnimator(options)
    this.spinAnimator = animator
    animator.onFrame = (progress: number): void => {
      this.spinAngle = progress
    }
    animator.play()
  }

  // 停止分支：已启动则 cancel，置 null
  private stopSpin(): void {
    if (this.spinAnimator === null) {
      return
    }
    this.spinAnimator.cancel()
    this.spinAnimator = null
  }

  private clampY(y: number): number {
    const max = this.screenH - WIDGET_HEIGHT_VP - DRAG_BOUND_VP
    return Math.max(DRAG_BOUND_VP, Math.min(y, max))
  }

  build() {
    Row() {
      // 面板入口（播放中 3000ms 线性旋转）
      Stack() {
        UiaIcon({ icon: $r('app.media.uia_skin_ic_menu_read_aloud'),
          iconName: 'ic_menu_read_aloud', iconSize: 22 })
      }
        .width(36)
        .height(36)
        .margin({ top: 6, bottom: 6 })
        .rotate({ angle: this.playing ? this.spinAngle : 0 })
        .onClick(() => {
          this.onAction(4)
        })
      // 播放/暂停（描述：暂停/恢复）
      Stack() {
        UiaIcon({ icon: this.playing ? $r('app.media.uia_skin_ic_pause') : $r('app.media.uia_skin_ic_play'),
          iconName: this.playing ? 'ic_pause' : 'ic_play', iconSize: 22 })
      }
        .width(36)
        .height(36)
        .margin({ top: 7, bottom: 7 })
        .accessibilityText(this.playing ? $r('app.string.orig_gp') : $r('app.string.orig_gq'))
        .onClick(() => {
          this.onAction(this.playing ? 2 : 1)
        })
      // 停止（播放中隐藏，描述=停止朗读）
      if (!this.playing) {
        Stack() {
          UiaIcon({ icon: $r('app.media.uia_skin_ic_close'),
            iconName: 'ic_close', iconSize: 22 })
        }
          .width(36)
          .height(36)
          .margin({ top: 7, bottom: 7 })
          .onClick(() => {
            this.onAction(3)
          })
      }
    }
    .backgroundColor($r('app.color.page_bg'))
    .borderRadius({ topLeft: 0, topRight: 24, bottomRight: 24, bottomLeft: 0 })
    .position({ x: 0, y: this.clampY(this.posY) })
    .gesture(
      // 仅纵向拖动
      PanGesture({ fingers: 1, direction: PanDirection.Vertical })
        .onActionStart(() => {
          this.dragStartY = this.posY
        })
        .onActionUpdate((event: GestureEvent) => {
          this.posY = this.clampY(this.dragStartY + event.offsetY)
          lastFloatY = this.posY
        })
    )
    // 显隐：透明 → 定位（父高/2 或缓存值）→ 加速减速淡入 100ms
    .transition(TransitionEffect.OPACITY.animation({ duration: 100, curve: ACCELERATE_DECELERATE_CURVE }))
  }
}
