// 原版 anim/f..i 的平移幅度：入场 100%，旧页让位 -30%
const SLIDE_FULL: string = '100%';
const SLIDE_PARALLAX: string = '-30%';
const SLIDE_NONE: string = '0';
// integer/b = 220
const SLIDE_DURATION: number = 220;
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
export function buildNavSlide(operation: NavigationOperation, isEnter: boolean, setTranslate: (value: string) => void): Array<NavDestinationTransition> | undefined {
    let fromX: string = SLIDE_NONE;
    let toX: string = SLIDE_NONE;
    if (operation === NavigationOperation.PUSH) {
        if (isEnter) {
            // anim/f：新页自右侧 +100% 滑入
            fromX = SLIDE_FULL;
            toX = SLIDE_NONE;
        }
        else {
            // anim/g：旧页向左让位 30%
            fromX = SLIDE_NONE;
            toX = SLIDE_PARALLAX;
        }
    }
    else if (operation === NavigationOperation.POP) {
        if (isEnter) {
            // anim/h：回归页自 -30% 回到 0
            fromX = SLIDE_PARALLAX;
            toX = SLIDE_NONE;
        }
        else {
            // anim/i：退出页向右 +100% 移出
            fromX = SLIDE_NONE;
            toX = SLIDE_FULL;
        }
    }
    else {
        // REPLACE：原版无对应窗口动画，交回系统默认
        return undefined;
    }
    // 起始偏移必须先落盘，event 内再驱动到终值（官方 customTransition 示例同此写法）
    setTranslate(fromX);
    const slide: NavDestinationTransition = {
        duration: SLIDE_DURATION,
        delay: 0,
        curve: Curve.EaseInOut,
        event: (): void => {
            setTranslate(toX);
        }
    };
    return [slide];
}
