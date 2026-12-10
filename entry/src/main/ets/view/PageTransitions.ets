// 设置子页 / 记录页 的左右推入转场
//
// 规格（对应 FragmentTransaction.setCustomAnimations 四参 enter/exit/popEnter/popExit）：
//   PUSH + 进入页：自身从 +100% 移到 0
//   PUSH + 旧栈顶：自身从 0 移到 -30%（露出右侧新页的视差）
//   POP  + 回归页：自身从 -30% 移到 0
//   POP  + 退出页：自身从 0 移到 +100%
//   时长 220ms，插值器 accelerate_decelerate
//
// 同一页 300ms 内不重复跳转的节流属于"跳转发起侧"，
// 本文件只负责转场视觉，跳转节流由各调用方按需处理。
// 分场景单列（原生侧无对应默认值，必须显式给曲线）：
//   · 窗口动画 XML 的 alpha 段无 interpolator → Animation 体系默认 LinearInterpolator
//     → ArkUI 用 Curve.Linear（已在 common/Transitions.ets 落地）
//   · x.r.c(view) 即 ViewPropertyAnimator 未显式 .e(...) → 内部沿用 ValueAnimator 默认，
//     即 AccelerateDecelerateInterpolator（不是 Decelerate；AOSP ViewPropertyAnimator.getInterpolator
//     在 mInterpolatorSet=false 时返回 mTempValueAnimator.getInterpolator()）
//   · ValueAnimator/ObjectAnimator.ofFloat 未 setInterpolator → 默认 AccelerateDecelerateInterpolator
//   · ArkUI 的 .animation()/animateTo 默认是 Curve.EaseInOut，与以上三者都不同 → 一律禁止省略 curve
import { ACCELERATE_DECELERATE_CURVE } from '../common/Transitions'

// 平移幅度：入场 100%，旧页让位 -30%
const SLIDE_FULL: string = '100%'
const SLIDE_PARALLAX: string = '-30%'
const SLIDE_NONE: string = '0'
// integer/b = 220。导出：主页视差（Index 的 setInterception 驱动）与页面转场共用同一时长
export const NAV_SLIDE_DURATION_MS: number = 220
// fractions/b = 30%。导出：主页视差按 -30% × 主页实测宽换算 vp 位移用
export const NAV_SLIDE_PARALLAX_RATIO: number = 0.3

// 生成 NavDestination 自定义转场。
// setTranslate 用于把起始偏移写进页面状态（必须在 delegate 返回前写入，系统随后从该状态开始过渡）。
//
// 注意（API 限制，属精度损失，非"最接近即可"）：
//   NavDestinationTransition.curve 的声明类型是 Curve 枚举（nav_destination.d.ts:565 `curve?: Curve;`），
//   不接受 ICurve，故 ACCELERATE_DECELERATE_CURVE（curves.customCurve 复刻的 cos((t+1)π)/2+0.5）无法传入。
//   此处退而取 Curve.EaseInOut = cubic-bezier(0.42, 0, 0.58, 1)。
//   两者形态相近但**不相等**：AOSP AccelerateDecelerateInterpolator 是余弦曲线，
//   中段斜率峰值比 cubic-bezier(0.42,0,0.58,1) 更缓、端部更平。
//   即：本例存在可感知但轻微的曲线偏差，等 ArkUI 放开 ICurve 或提供 spring/curve 自定义能力后应回归精确值。
export function buildNavSlide(
  operation: NavigationOperation,
  isEnter: boolean,
  setTranslate: (value: string) => void
): Array<NavDestinationTransition> | undefined {
  let fromX: string = SLIDE_NONE
  let toX: string = SLIDE_NONE
  if (operation === NavigationOperation.PUSH) {
    if (isEnter) {
      // 新页自右侧 +100% 滑入
      fromX = SLIDE_FULL
      toX = SLIDE_NONE
    } else {
      // 旧页向左让位 30%
      fromX = SLIDE_NONE
      toX = SLIDE_PARALLAX
    }
  } else if (operation === NavigationOperation.POP) {
    if (isEnter) {
      // 回归页自 -30% 回到 0
      fromX = SLIDE_PARALLAX
      toX = SLIDE_NONE
    } else {
      // 退出页向右 +100% 移出
      fromX = SLIDE_NONE
      toX = SLIDE_FULL
    }
  } else {
    // REPLACE：无对应窗口动画，交回系统默认
    return undefined
  }
  // 起始偏移必须先落盘，event 内再驱动到终值（官方 customTransition 示例同此写法）
  setTranslate(fromX)
  const slide: NavDestinationTransition = {
    duration: NAV_SLIDE_DURATION_MS,
    delay: 0,
    curve: Curve.EaseInOut,
    event: (): void => {
      setTranslate(toX)
    }
  }
  return [slide]
}
