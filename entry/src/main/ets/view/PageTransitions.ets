// 设置子页 / 记录页 的左右推入转场
//
// 位移规则（PUSH/POP 各两段）：
//   PUSH + 进入页：自身从 +100% 移到 0
//   PUSH + 旧栈顶：自身从 0 移到 -30%
//   POP  + 回归页：自身从 -30% 移到 0
//   POP  + 退出页：自身从 0 移到 +100%
//   时长 220ms，曲线为余弦型加减速（ACCELERATE_DECELERATE_CURVE）。
//
// 同一页 300ms 内不重复跳转的节流属于"跳转发起侧"，
// 本文件只负责转场视觉，跳转节流由各调用方按需处理。
// 曲线必须显式指定：ArkUI 的 .animation()/animateTo 未传 curve 时默认 Curve.EaseInOut，
// 不是本文件使用的余弦型加减速，因此任何位移/透明度动画都不得省略 curve。
import { ACCELERATE_DECELERATE_CURVE } from '../common/Transitions'

// 页面进入/退出使用全宽，旧页让位 30%
const SLIDE_FULL: string = '100%'
const SLIDE_PARALLAX: string = '-30%'
const SLIDE_NONE: string = '0'
// 页面与主页内容转场共用同一时长
export const NAV_SLIDE_DURATION_MS: number = 220
// fractions/b = -30%，旧页退出时左移 30%
export const NAV_SLIDE_EXIT_RATIO: number = 0.3

// 生成 NavDestination 自定义转场。
// setTranslate 写入页面位移状态（slideOffset），由调用方所在页面的 UIContext 驱动动画。
//
// 位移曲线：NavDestinationTransition.curve 的声明类型是 Curve 枚举（nav_destination.d.ts `curve?: Curve;`），
// 不接受自定义 ICurve，无法直接指定余弦型加减速。
// 因此位移不交给转场项的 event 驱动：delegate 内先写入起始偏移，再用 uiContext.animateTo +
// ACCELERATE_DECELERATE_CURVE 在 220ms 内驱动到终值，与主页视差（Index 的 animateTo）同曲线、同时长。
// 返回的 NavDestinationTransition 仅声明 220ms 时长、Curve.Linear 与空 event，不修改任何属性。
export function buildNavSlide(
  uiContext: UIContext,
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
    // REPLACE：不配置自定义位移，交回系统默认转场
    return undefined
  }
  // 起始偏移先写入，随后由调用页面 UIContext 的 animateTo 以余弦型加减速曲线驱动到终值
  // 返回时退出页已在手指松开的位置，直接从当前位置继续移出。
  if (operation !== NavigationOperation.POP || isEnter) {
    setTranslate(fromX)
  }
  uiContext.animateTo({
    duration: NAV_SLIDE_DURATION_MS,
    curve: ACCELERATE_DECELERATE_CURVE
  }, () => {
    setTranslate(toX)
  })
  // 返回的转场项只声明时长与线性曲线，event 为空，不通过系统属性动画改位移
  const lifecycle: NavDestinationTransition = {
    duration: NAV_SLIDE_DURATION_MS,
    delay: 0,
    curve: Curve.Linear,
    event: (): void => {
    }
  }
  return [lifecycle]
}
