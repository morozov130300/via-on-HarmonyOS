import { image } from '@kit.ImageKit'
import { componentSnapshot, UIContext } from '@kit.ArkUI'
import { VIEW_DRAG_CURVE } from './SwipeBackGesture'

// 滑动返回「下层页露层 + 标题栏跟手 + 提交结算」全局状态层 —— 原版 d0 容器另一半视觉的等价物。
//
// 原版依据（com/tuyafeng/support/widget/d0.java，x.a0() 给每个 Fragment 包裹）：
//   · d0 包住整个 Fragment 视图（标题栏在内）：拖动时整页连同标题一起右移。
//     本端标题栏是 Index 级全局唯一实体（components/AppBar.ets），由本层 slideVp
//     驱动其 translate，实现同样的「标题随页跟手」。
//   · d0.b.b：拖动捕获时取 backstack 上一 Fragment，置 VISIBLE 并设
//     translationX = ±max(宽 × 0.3, dimen)（f3727c）；d0.b.a 每帧
//     setTranslationX(f3727c × (1 - progress)) —— 下层页以 -30% 视差滑入。
//     本端 Navigation 静止时不渲染下层 NavDestination，故用 navHost 快照
//     在 Index 露层（pages/Index.ets 的 SwipeBackGhostHost）里复现同样视差。
//   · d0.s（drawChild）：露出区蒙层 α = 64/255 × (1 - progress)。
//   · d0.c.l 提交：ViewDragHelper 按松手速度结算滑出（i()，≤600ms 五次方曲线），
//     滑出到位后 d0.b.e() 才 popBackStack（期间下层页已滑到 0 位、蒙层散尽）。
//     本层 settleCommit 同语义：先结算滑出再 pop，并把本次 pop 的两页转场
//     抑制为瞬切（NAV_INSTANT），避免系统回放 anim/h、anim/i 造成「先弹回 0 再滑出」。
//
// 快照策略（coverStack 与导航栈同构，栈深 ≤2 控内存）：
//   · 被覆盖页 onWillDisappear → capture(this)：抓 navHost（此刻该页仍在屏），
//     存为它的覆盖快照；该页 onDisappear（仅 pop 销毁触发）→ notePop(this)：
//     栈顶快照出栈释放、标题槽位清除。
//   · 根内容（浏览器）没有 onWillDisappear —— Index 的根级 push（openPage 等
//     直推点）先 capture(null) 抓根内容，存 cachedRoot；首层页拖动时露它。
//   · capture 异步返回，期间若发生 pop（popCount 变化）则丢弃，避免拍到转场中画面。

// d0.b.b：f3727c = 宽 × 0.3（LTR 取负）—— 下层页视差起点
export const SWIPE_BACK_PARALLAX: number = 0.3

// 提交结算后的 pop 转场：两页瞬切（d0.b.e 的 setTranslationX(0) + popBackStackImmediate ——
// 下层页已在 0 位、退出页已在屏外，回放不可见）。duration 用 1ms：0 会被系统当默认时长。
export const NAV_INSTANT: Array<NavDestinationTransition> = [
  {
    duration: 1,
    delay: 0,
    curve: Curve.Linear,
    event: (): void => {
    }
  }
]

// 露层里复刻的下层页标题栏槽位（components/AppBar.ets 在 apply() 时 rememberBar 冻结）
export interface GhostBarSlots {
  title: ResourceStr
  rightText: ResourceStr
  rightIcon: Resource | null
  rightText2: ResourceStr
  rightIcon2: Resource | null
}

class CoverEntry {
  pm: image.PixelMap
  bar: GhostBarSlots | null

  constructor(pm: image.PixelMap, bar: GhostBarSlots | null) {
    this.pm = pm
    this.bar = bar
  }
}

@ObservedV2
export class SwipeBackLayer {
  private static instance: SwipeBackLayer | null = null

  // 拖动/结算中的可观察状态：Index 露层 + AppBarHeader translate 据此渲染
  @Trace active: boolean = false
  @Trace slideVp: number = 0
  @Trace progress: number = 0
  @Trace widthVp: number = 0
  @Trace frozen: image.PixelMap | null = null
  @Trace frozenBar: GhostBarSlots | null = null

  private ui: UIContext | null = null
  private coverStack: CoverEntry[] = []
  private cachedRoot: image.PixelMap | null = null
  private slotsByOwner: Map<object, GhostBarSlots> = new Map()
  private popCount: number = 0
  private freshTouch: boolean = false
  private pendingRelease: image.PixelMap[] = []
  private finishTimer: number = -1
  private suppressArmed: boolean = false
  private suppressAt: number = 0
  private animGen: number = 0

  static getInstance(): SwipeBackLayer {
    if (SwipeBackLayer.instance === null) {
      SwipeBackLayer.instance = new SwipeBackLayer()
    }
    return SwipeBackLayer.instance
  }

  attachUi(ui: UIContext): void {
    this.ui = ui
  }

  // components/AppBar.ets apply() 时冻结当前标题栏槽位（按页面实例；notePop 时清除）
  rememberBar(owner: object, slots: GhostBarSlots): void {
    this.slotsByOwner.set(owner, slots)
  }

  // Index 根级 push 前调用（owner=null，抓根内容/浏览器）；被覆盖页 onWillDisappear
  // 调用（owner=页面实例，抓该页被覆盖时刻的画面）。截图失败 → 露层保持关闭，优雅降级。
  capture(owner: object | null): void {
    const startPops: number = this.popCount
    const bar: GhostBarSlots | null = owner !== null ? (this.slotsByOwner.get(owner) ?? null) : null
    componentSnapshot.get('navHost')
      .then((pm: image.PixelMap): void => {
        if (this.popCount !== startPops) {
          // 抓取期间发生 pop：画面已不可信，丢弃
          pm.release()
          return
        }
        if (owner === null) {
          if (this.cachedRoot !== null && this.cachedRoot !== this.frozen) {
            this.cachedRoot.release()
          }
          this.cachedRoot = pm
          return
        }
        this.coverStack.push(new CoverEntry(pm, bar))
        if (this.coverStack.length > 2) {
          const dropped: CoverEntry | undefined = this.coverStack.shift()
          if (dropped !== undefined) {
            this.releaseSnapshot(dropped.pm)
          }
        }
      })
      .catch((): void => {
      })
  }

  // 页面 onDisappear（仅 pop 销毁触发）时调用：栈顶覆盖快照出栈（新栈顶页不再被覆盖）、
  // 该页标题槽位清除。抑制转场窗口一并解除（被新触摸打断时同样走 beginTouch 解除）。
  notePop(owner: object): void {
    this.popCount += 1
    this.slotsByOwner.delete(owner)
    const entry: CoverEntry | undefined = this.coverStack.pop()
    if (entry !== undefined) {
      this.releaseSnapshot(entry.pm)
    }
  }

  // onPanStart（tracker.onPanStart）：新触摸 —— 打断挂起的回弹/结算 onFinish（d0 同款：
  // 结算中重新捕获则继续拖）、终止露层收尾定时器并立即复位（真实页接管）。
  beginTouch(): void {
    this.freshTouch = true
    this.suppressArmed = false
    this.animGen += 1
    if (this.finishTimer >= 0) {
      clearTimeout(this.finishTimer)
      this.finishTimer = -1
      this.finish()
    }
  }

  // 拖动进度写入（tracker.onPanUpdate 每帧调用）：首次/新触摸时冻结露层快照
  // （coverStack 栈顶，首层页退 cachedRoot），随后每帧更新视差/蒙层/标题栏偏移。
  dragTo(progress: number, widthVp: number): void {
    if (!this.active || this.freshTouch) {
      this.freshTouch = false
      this.releasePending()
      this.active = true
      this.widthVp = widthVp
      const top: CoverEntry | undefined = this.coverStack.length > 0 ?
        this.coverStack[this.coverStack.length - 1] : undefined
      if (top !== undefined) {
        this.frozen = top.pm
        this.frozenBar = top.bar
      } else {
        this.frozen = this.cachedRoot
        this.frozenBar = null
      }
    }
    this.progress = progress
    this.slideVp = progress * widthVp
  }

  // 未提交/取消回弹（tracker.onPanEnd !commit / onPanCancel）：与页面自身 animateTo
  // 同一帧、同曲线、同时长启动，露层与页面严格同步回位。
  springBack(duration: number): void {
    const ui: UIContext | null = this.ui
    if (ui === null || !this.active) {
      this.finish()
      return
    }
    const gen: number = this.animGen + 1
    this.animGen = gen
    ui.animateTo({
      duration: duration,
      curve: VIEW_DRAG_CURVE,
      onFinish: (): void => {
        if (gen === this.animGen) {
          this.finish()
        }
      }
    }, (): void => {
      this.progress = 0
      this.slideVp = 0
    })
  }

  // 提交结算滑出（progress→1：下层页视差滑到 0 位、蒙层散尽 —— d0.b.a 的终态）
  private settleOut(widthVp: number): void {
    this.progress = 1
    this.slideVp = widthVp
  }

  // 提交（tracker.commitSettle）：d0.c.l 的速度结算滑出 + d0.b.e 的到位后 pop。
  // animatePage 在结算闭包里把页面自身 translate 写到整屏宽（与露层同帧同曲线）；
  // 滑出完成后抑制两页转场为瞬切再 pop，100ms 后撤露层（真实下层页已瞬切挂载、
  // 标题栏已由下层页 onWillAppear 重新绑定，像素一致无闪切）。结算中被新触摸打断
  // （gen 失配）则不 pop —— 原版 ViewDragHelper 同款：重新捕获继续拖。
  settleCommit(duration: number, widthVp: number, navPathStack: NavPathStack, animatePage: () => void): void {
    const ui: UIContext | null = this.ui
    if (ui === null || !this.active) {
      if (this.active) {
        animatePage()
      }
      navPathStack.pop()
      this.finish()
      return
    }
    const gen: number = this.animGen + 1
    this.animGen = gen
    ui.animateTo({
      duration: duration,
      curve: VIEW_DRAG_CURVE,
      onFinish: (): void => {
        if (gen !== this.animGen) {
          return
        }
        this.suppressArmed = true
        this.suppressAt = Date.now()
        navPathStack.pop()
        this.finishTimer = setTimeout((): void => {
          this.finishTimer = -1
          this.finish()
        }, 100)
      }
    }, (): void => {
      animatePage()
      this.settleOut(widthVp)
    })
  }

  // customTransition 抑制判定（退出页/回归页各查一次）：仅在提交结算 pop 后的
  // 短暂窗口内为真（finish/beginTouch 解除，600ms 时间戳兜底）。
  isPopSuppressed(): boolean {
    return this.suppressArmed && Date.now() - this.suppressAt <= 600
  }

  // 复位露层（回弹到位 / 提交 pop 后真实页接管）
  finish(): void {
    this.suppressArmed = false
    this.active = false
    this.slideVp = 0
    this.progress = 0
    this.frozen = null
    this.frozenBar = null
    this.releasePending()
  }

  // 出栈快照若正被露层显示（=== frozen）则延后释放（下次冻结切换 / finish 时统一释放）
  private releaseSnapshot(pm: image.PixelMap): void {
    if (pm === this.frozen) {
      this.pendingRelease.push(pm)
      return
    }
    pm.release()
  }

  private releasePending(): void {
    for (let i = 0; i < this.pendingRelease.length; i++) {
      this.pendingRelease[i].release()
    }
    this.pendingRelease = []
  }
}
