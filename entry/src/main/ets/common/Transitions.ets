import { curves } from '@kit.ArkUI'

// 窗口/控件动画
//  - 插值器：弹窗用 bounce，菜单用 accelerate，页面平移用 accelerate_decelerate，淡出用 decelerate
//  - 代码内动效统一曲线 = PathInterpolator(0.2,0.2,0.8,0.8)

// ── AOSP 插值器逐帧复刻 ────────────────────────────────────────────────
// BounceInterpolator：s = input * 1.1226，分段二次反弹
function bounceValue(t: number): number {
  const x = t * 1.1226
  if (x < 0.3535) {
    return x * x * 8.0
  }
  if (x < 0.7408) {
    const d = x - 0.54719
    return d * d * 8.0 + 0.7
  }
  if (x < 0.9644) {
    const d = x - 0.8526
    return d * d * 8.0 + 0.9
  }
  const d = x - 1.0435
  return d * d * 8.0 + 0.95
}

// AccelerateInterpolator(factor=1.0)：t^2
function accelerateValue(t: number): number {
  return t * t
}

// AccelerateDecelerateInterpolator：cos((t+1)*π)/2 + 0.5
function accelerateDecelerateValue(t: number): number {
  return Math.cos((t + 1) * Math.PI) / 2.0 + 0.5
}

export const BOUNCE_CURVE: ICurve = curves.customCurve((t: number): number => bounceValue(t))
export const ACCELERATE_CURVE: ICurve = curves.customCurve((t: number): number => accelerateValue(t))
export const ACCELERATE_DECELERATE_CURVE: ICurve =
  curves.customCurve((t: number): number => accelerateDecelerateValue(t))

// 代码统一曲线：PathInterpolator(0.2, 0.2, 0.8, 0.8)
// 注意：@ohos.curves 里 cubicBezier() 返回 string，cubicBezierCurve() 才返回 ICurve，
// 这里要当 ICurve 复用，必须用 cubicBezierCurve。
// 数学性质：两个控制点 (0.2,0.2) 与 (0.8,0.8) 均落在 y=x 对角线上，
// 故 x(s)≡y(s)，该 PathInterpolator 的 getInterpolation(t) 恒等于 t（**线性插值**）。
// 这解释了为何 280ms 三关键帧拆成 2×140ms 各自跑完整 bezier 仍等价，
// 也解释了 TabPanel 复合曲线里 BEZIER_0202_CURVE.interpolate(t) 可直接视作 t。
export const BEZIER_0202_CURVE: ICurve = curves.cubicBezierCurve(0.2, 0.2, 0.8, 0.8)

// 窗口动画里 translate 的 ±120px（px 单位，运行时换算 vp）
function animPxToVp(uiContext: UIContext, px: number): number {
  return uiContext.px2vp(px)
}

// 弹窗窗口动画（进场/退场反向），时长 240ms：
//   set: alpha 0→1（xml 无 interpolator 属性 → 线性）；translate fromYDelta=+10%→0（bounce）；
//        scale 0.9→1（bounce），pivotX=50%、pivotY=100%（底部中心）
// 注意：ArkUI 的 .animation() 默认曲线是 Curve.EaseInOut，不等于"无插值器"的线性，
// 故 alpha 段必须显式传 Curve.Linear。
export function dialogTransition(): TransitionEffect {
  return TransitionEffect.OPACITY.animation({ duration: 240, curve: Curve.Linear })
    .combine(TransitionEffect.translate({ y: '10%' }).animation({ duration: 240, curve: BOUNCE_CURVE }))
    .combine(TransitionEffect.scale({ x: 0.9, y: 0.9, centerX: '50%', centerY: '100%' })
      .animation({ duration: 240, curve: BOUNCE_CURVE }))
}

// —— 贴底/贴顶的动画归属（关键，此前接反过）——
// 窗口动画按 gravity 选择：
//   (gravity & 48) == 48 → 贴顶（含 48）→ 位移 -120；
//   否则 → 贴底（80）→ 位移 +120。
// 两处口径一致：贴底一律 +120（从下方升起）、贴顶一律 -120（从上方落下），且进场退场同号。
//
// 底部菜单（gravity 含 80）：时长 160ms、插值器 accelerate：
//     进场：alpha 0→1；translate fromYDelta=+120 → toYDelta=0（从下方滑入）
//     退场：alpha 1→0；translate fromYDelta=0 → toYDelta=+120（向下滑出）
// ★ ArkUI 的 TransitionEffect.translate(t) 表示「组件在过渡两端的偏移量」：
//   插入时是起始偏移、删除时是结束偏移。进场/退场同号，故两段传同一个 +slide。
export function menuTransition(uiContext: UIContext): TransitionEffect {
  const slide = animPxToVp(uiContext, 120)
  const enter = TransitionEffect.OPACITY.animation({ duration: 160, curve: Curve.Linear })
    .combine(TransitionEffect.translate({ y: slide })
      .animation({ duration: 160, curve: ACCELERATE_CURVE }))
  const exit = TransitionEffect.OPACITY.animation({ duration: 160, curve: Curve.Linear })
    .combine(TransitionEffect.translate({ y: slide })
      .animation({ duration: 160, curve: ACCELERATE_CURVE }))
  return TransitionEffect.asymmetric(enter, exit)
}

// 顶部菜单（gravity 含 48）：时长 160ms、插值器 accelerate：
//     进场：alpha 0→1；translate fromYDelta=-120 → toYDelta=0（从上方落下）
//     退场：alpha 1→0；translate fromYDelta=0 → toYDelta=-120（向上收走）
export function menuTransitionTop(uiContext: UIContext): TransitionEffect {
  const slide = animPxToVp(uiContext, 120)
  const enter = TransitionEffect.OPACITY.animation({ duration: 160, curve: Curve.Linear })
    .combine(TransitionEffect.translate({ y: -slide })
      .animation({ duration: 160, curve: ACCELERATE_CURVE }))
  const exit = TransitionEffect.OPACITY.animation({ duration: 160, curve: Curve.Linear })
    .combine(TransitionEffect.translate({ y: -slide })
      .animation({ duration: 160, curve: ACCELERATE_CURVE }))
  return TransitionEffect.asymmetric(enter, exit)
}

// 蒙层淡入淡出（backgroundDimAmount 随窗口 animation 同步：0.4，菜单 0.2）
// dim 由窗口 alpha 变化驱动，同窗口动画一样是线性，故显式 Curve.Linear。
export function dimTransition(duration: number): TransitionEffect {
  return TransitionEffect.OPACITY.animation({ duration, curve: Curve.Linear })
}

// 页面左右平移转场：时长 220ms，曲线为余弦型加减速（ACCELERATE_DECELERATE_CURVE）。
//   进场：自身从 +100% 移到 0           （从右侧推入）
//   退场：自身从 0 移到 -30%            （旧页向左让位 30%）
//   返回进场：自身从 -30% 移到 0        （回归页回到原位）
//   返回退场：自身从 0 移到 +100%       （退出页向右移出）
// 落地方式：页面左右位移由 view/PageTransitions.ets 的 buildNavSlide() 在 NavDestination
//   的 customTransition 回调内用 animateTo 驱动，主页视差由 Index 的 setInterception 驱动；
//   两处共用本文件的 ACCELERATE_DECELERATE_CURVE 与 buildNavSlide 导出的时长/幅度常量。

// 淡入/淡出：均为 240ms，无 interpolator → 线性 alpha
export function fadeInTransition(): TransitionEffect {
  return TransitionEffect.OPACITY.animation({ duration: 240, curve: Curve.Linear })
}

// 淡出（alpha 1→0，240ms 线性）：供需要显式淡出的调用方使用
export function fadeOutTransition(): TransitionEffect {
  return TransitionEffect.OPACITY.animation({ duration: 240, curve: Curve.Linear })
}

// AOSP DecelerateInterpolator：1 - (1-t)^2
function decelerateValue(t: number): number {
  const v = 1.0 - t
  return 1.0 - v * v
}

export const DECELERATE_CURVE: ICurve = curves.customCurve((t: number): number => decelerateValue(t))

