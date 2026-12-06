import curves from "@native:ohos.curves";
import display from "@ohos:display";
// 原版 Uia「滑动返回容器」com.tuyafeng.support.widget.d0 + b0.d(ViewDragHelper) 的 1:1 移植。
//
// 参数来源（com/tuyafeng/support/utils/x.java:509-515，x.a0() 是所有 Fragment 的统一挂载点）：
//   setEdgeSize(-2)               → 可起手区域 = 整屏宽（d0.A()：f3712m == -2 → G(width)）
//   setScrollThresholdSize(200dp) → 提交阈值 = min(200dp / 宽, 0.46)（d0.A()）
//   l(parent, 0.18f)              → 触摸 slop 放大 1/0.18（b0/d.java:130-134）= 8dp / 0.18 ≈ 44dp
//   dim 默认 64/255               → 露出区蒙层 α = 64/255 × (1 - progress)（d0.s()/drawChild）
//   setEdgeOrientation(LTR ? 1 : 2) → 仅右滑（左边界钳制，b0/d.java.c.a()）
//
// 松手判定（d0.c.l，b0/d.java.c.l()）：
//   progress > 阈值 → 提交；否则 vx > 300px/s 且 vx > |vy| 且 progress > 阈值 × 2/5 → 提交。
//
// 结算时长（b0/d.java i()）：速度非 0 → round(|f/v| × 1000) × 4，否则 (|dist| + 1) × 256；
//   一律封顶 600ms（d.java:598）。结算曲线 = b0/d 内部 a：f(t) = (t - 1)^5 + 1（五次方 ease-out）。
// b0/d.java 内部插值器（五次方 ease-out）
export const VIEW_DRAG_CURVE: ICurve = curves.customCurve((t: number): number => {
    const x = t - 1;
    return x * x * x * x * x + 1;
});
// getScaledTouchSlop / 0.18（b0/d.java:130-134，8dp → ≈44dp）
const TOUCH_SLOP_VP: number = 44;
// setScrollThresholdSize(h(context, 200.0f))（x.java:514）
const THRESHOLD_SIZE_VP: number = 200;
// d0.A()：f3710c = min(阈值 / 宽, 0.46)
const THRESHOLD_MAX: number = 0.46;
// d0.s()：dim 上限 64/255（d0 构造 f3721v = 64）
export const SWIPE_BACK_DIM: number = 64 / 255;
// d0.c.l 的 300px/s 速度门槛：px → vp 必须在运行期换算（模块加载期没有 UI 上下文）
function flingVelocityVp(): number {
    try {
        return px2vp(300);
    }
    catch (error) {
        return 150;
    }
}
// 结算封顶（b0/d.java:598）
const SETTLE_MAX_MS: number = 600;
// 视口宽（vp）：d0.A() 用它把 200dp 阈值换算成比例。调用方还没喂宽时按屏幕宽兜底
// （NavDestination 页面铺满窗口，与原版 Fragment 容器同宽）。
export function viewportWidthVp(): number {
    try {
        const d = display.getDefaultDisplaySync();
        return d.width / d.densityPixels;
    }
    catch (error) {
        return 360;
    }
}
export class SwipeBackGesture {
    private widthVp: number = 0;
    private threshold: number = THRESHOLD_MAX;
    private dragging: boolean = false;
    private prog: number = 0;
    constructor() {
        this.setWidth(viewportWidthVp());
    }
    // d0.A()：宽度就绪后换算阈值（min(200dp / 宽, 0.46)）
    setWidth(widthVp: number): void {
        if (widthVp <= 0) {
            return;
        }
        this.widthVp = widthVp;
        this.threshold = Math.min(THRESHOLD_SIZE_VP / widthVp, THRESHOLD_MAX);
    }
    width(): number {
        return this.widthVp;
    }
    get progress(): number {
        return this.prog;
    }
    // ViewDragHelper 在 ACTION_DOWN 只重置状态（b0/d.java:144-146 a()）
    onDown(): void {
        this.dragging = false;
        this.prog = 0;
    }
    // ACTION_MOVE：返回当前位置进度（vp 位移 / 视口宽），-1 表示尚未捕获（b0/d.java:420-455）
    onMove(offsetX: number, offsetY: number): number {
        if (this.widthVp <= 0) {
            return -1;
        }
        if (!this.dragging) {
            // d0 只挂左边界（orientation 1）：向左拖时钳制结果不变 → 不捕获，交还子级
            if (offsetX <= 0 || offsetX < TOUCH_SLOP_VP) {
                return -1;
            }
            // b0/d.c()：|dx| < |dy| × 0.5 判为纵向，不捕获
            if (offsetX < Math.abs(offsetY) * 0.5) {
                return -1;
            }
            this.dragging = true;
        }
        // b0/d k()：f3714o = |x| / 宽，x 自按下点累计（不含 slop 抵消）
        this.prog = Math.min(Math.max(offsetX / this.widthVp, 0), 1);
        return this.prog;
    }
    // ACTION_UP：返回是否提交返回（d0.c.l 的判定）
    onUp(velocityX: number, velocityY: number): boolean {
        const commit: boolean = this.shouldCommit(velocityX, velocityY);
        this.dragging = false;
        return commit;
    }
    // ACTION_CANCEL：d0.c.j(0) → w(0)，回弹不提交
    onCancel(): void {
        this.dragging = false;
        this.prog = 0;
    }
    private shouldCommit(velocityX: number, velocityY: number): boolean {
        if (!this.dragging) {
            return false;
        }
        if (this.prog > this.threshold) {
            return true;
        }
        return velocityX > flingVelocityVp() && velocityX > Math.abs(velocityY) &&
            this.prog > this.threshold * 2 / 5;
    }
    // b0/d.java i()：结算时长（提交跑完剩余距离，取消跑回 0），封顶 600ms
    settleDuration(commit: boolean, velocityX: number): number {
        if (this.widthVp <= 0) {
            return 0;
        }
        const dist: number = Math.abs(commit ? 1 - this.prog : this.prog) * this.widthVp;
        const half: number = this.widthVp / 2;
        // d.java o()：f = half + sin((min(1, dist / 宽) - 0.5) × 0.47123894) × half
        const shaped: number = half + Math.sin((Math.min(1, dist / this.widthVp) - 0.5) * 0.47123894) * half;
        const speed: number = Math.abs(velocityX);
        const ms: number = speed > 0 ? Math.round(Math.abs(shaped / speed) * 1000) * 4
            : Math.round((dist + 1) * 256);
        return Math.min(ms, SETTLE_MAX_MS);
    }
}
