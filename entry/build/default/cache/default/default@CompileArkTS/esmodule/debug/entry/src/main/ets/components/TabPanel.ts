if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import curves from "@native:ohos.curves";
import display from "@ohos:display";
import type { TabItem } from '../common/Types';
import { TabStore } from "@normalized:N&&&entry/src/main/ets/common/TabStore&";
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { ClosedTabsStore, OPEN_CLOSED_TABS_EVENT_ID } from "@normalized:N&&&entry/src/main/ets/common/ClosedTabsStore&";
import type { ClosedSingleResult, ClosedBatchResult } from "@normalized:N&&&entry/src/main/ets/common/ClosedTabsStore&";
import { AppIcon } from "@normalized:N&&&entry/src/main/ets/components/AppIcon&";
import { ViaIcon } from "@normalized:N&&&entry/src/main/ets/components/ViaIcon&";
import type { BusinessError } from "@ohos:base";
import pasteboard from "@ohos:pasteboard";
import emitter from "@ohos:events.emitter";
import { UiInsets } from "@normalized:N&&&entry/src/main/ets/common/Immersive&";
import { ACCELERATE_DECELERATE_CURVE, BEZIER_0202_CURVE, dialogTransition } from "@normalized:N&&&entry/src/main/ets/common/Transitions&";
import { computeDialogWidthVp } from "@normalized:N&&&entry/src/main/ets/components/ViaDialogCard&";
// 原版 f8/l0.java:400-404 面板高度动画：
//   ValueAnimator.ofInt(旧高, 旧高, 新高) —— 三值关键帧（0 / 0.5 / 1）
//   setInterpolator(x8.h.b() = PathInterpolator(0.2,0.2,0.8,0.8))、setDuration(350L)
// ValueAnimator 三值语义：归一化进度 t 先经插值器得 f，再把 f 线性映射到三个关键值——
//   f ∈ [0,0.5] → 停在旧高（不动）；f ∈ [0.5,1] → 旧高 → 新高，且只走完 bezier 的后半段。
// 鸿蒙对应做法：一条 350ms 的 animateTo，曲线直接复合出这条映射关系
//   c(t) = 0                         (bezier(t) <= 0.5)
//        = (bezier(t)-0.5)/0.5       (bezier(t) >  0.5)
// 这样才会「先静置一半时长、再用 bezier 后半段伸缩」；若拆成两段各 175ms 的
// keyframeAnimateTo，第二段会各自跑一遍完整 bezier，曲线形状与原版不同。
const PANEL_HEIGHT_CURVE: ICurve = curves.customCurve((t: number): number => {
    const eased: number = BEZIER_0202_CURVE.interpolate(t);
    if (eased <= 0.5) {
        return 0;
    }
    return (eased - 0.5) / 0.5;
});
export class TabPanel extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.onClose = "onClose" in params ? params.onClose : () => { };
        this.tabStore = TabStore.getInstance();
        this.settings = AppSettings.getInstance();
        this.insets = UiInsets.getInstance();
        this.undoDialogId = -1;
        this.undoMessage = '';
        this.pendingSingle = null;
        this.pendingBatch = null;
        this.swipeOffsets = {};
        this.rowTouchStartX = 0;
        this.rowTouchStartY = 0;
        this.rowTouchStartTime = 0;
        this.rowSwiping = false;
        this.rowLongPressTimer = -1;
        this.rowTapSuppressed = false;
        this.longPressIndex = -1;
        this.panelMaxHeight = 0;
        this.rootHeightVp = 0;
        this.panelWidth = 0;
        this.dragFromIndex = -1;
        this.dragToIndex = -1;
        this.faviconFailed = {};
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.onClose = "onClose" in params ? params.onClose : () => { };
        this.undoDialogId = -1;
        this.undoMessage = '';
        this.pendingSingle = null;
        this.pendingBatch = null;
        this.swipeOffsets = {};
        this.longPressIndex = -1;
        this.panelMaxHeight = 0;
        this.rootHeightVp = 0;
        this.panelWidth = 0;
        this.dragFromIndex = -1;
        this.dragToIndex = -1;
        this.faviconFailed = {};
        this.resetComputed("panelTextColor");
        this.resetComputed("panelIconColor");
        this.resetComputed("panelCurrentTextColor");
    }
    @Event
    onClose: () => void;
    private tabStore: TabStore;
    private settings: AppSettings;
    private insets: UiInsets;
    @Local
    undoDialogId: number;
    @Local
    undoMessage: string;
    // 撤销数据（原版 na.f0/R：单关 e4「已关闭 %1$s」，批闭复数 plurals g「已关闭 %d 个标签页」）
    @Local
    pendingSingle: ClosedSingleResult | null;
    @Local
    pendingBatch: ClosedBatchResult | null;
    @Local
    swipeOffsets: Record<number, number>;
    private rowTouchStartX: number;
    private rowTouchStartY: number;
    private rowTouchStartTime: number;
    private rowSwiping: boolean;
    private rowLongPressTimer: number;
    private rowTapSuppressed: boolean;
    @Local
    longPressIndex: number;
    @Local
    panelMaxHeight: number;
    @Local
    rootHeightVp: number;
    // 面板实测宽（vp）：滑动删除阈值与面板宽度定位用（onAreaChange 回写）
    @Local
    panelWidth: number;
    // 原版 f8/y.java：行首图标按下触发 ItemTouchHelper 拖拽（l0.b3：列表 <2 不启动）
    @Local
    dragFromIndex: number;
    @Local
    dragToIndex: number;
    // 原版 f8/y.java：favicon 加载失败回退 e9 默认图标（tint k.f13662h）
    @Local
    faviconFailed: Record<number, boolean>;
    // 原版取色全部走主题属性，明暗两套自动切换，无硬编码：
    //   当前标签文字 = v8.h.j() = ?attr/a8 = colorPrimary（#6F8DE1 / #617AC1）
    //   其余标签文字 = v8.h.o() = ?attr/ad（#DE000000 / #BEFFFFFF）
    //   图标 tint    = b0.java:57 r3.n() = ?attr/a_（#232323 / #9F9F9F）
    @Computed
    get panelTextColor(): ResourceColor {
        return { "id": 16777881, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
    }
    @Computed
    get panelIconColor(): ResourceColor {
        return { "id": 16777880, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
    }
    @Computed
    get panelCurrentTextColor(): ResourceColor {
        return { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
    }
    // 原版 ItemTouchHelper.A() 拖拽中行底色 = f.b(ctx, w7.m.f13738b) = color/l = #30808080；
    // 松手 c() → f.e(ctx, w7.o.f13786e) = drawable q（按下态 #30808080，常态透明）。
    private static readonly ROW_PRESS_BG: string = '#30808080';
    // 原版 f8/l0.java:364-366 l3()：列表高 = min(max(0, max_height - 48dp - 8dp*2), 48dp*条数)。
    // 上下各 dimen af = 8dp（w7.n.f13764q）。
    private static readonly LIST_VERTICAL_PAD: number = 8;
    // 原版 b0.java:45/57：图标列与关闭列宽 = w7.n.A / w7.n.B = dimen b_ / ba = 48dp。
    private static readonly ROW_SIDE_COL: number = 48;
    // 原版 b0.java:45：图标列 .M(13dp) = setPaddingRelative(13,...)——内边距非外边距，
    //   48 - 13*2 = 22dp 内容区正好容纳 22dp 图形；整行本身无左右内边距。
    private static readonly ROW_ICON_PAD: number = 13;
    // 原版 b0.java:57：关闭图标 .N(1,14) = setPaddingRelative(14,...)——内边距非外边距，
    //   48 - 14*2 = 20dp 内容区，22dp 图形经 FIT_CENTER 缩到 20dp。
    private static readonly ROW_CLOSE_PAD: number = 14;
    private static readonly ROW_CLOSE_ICON: number = 20;
    // 原版 y.java:78-79：favicon 绘制边长 = w7.n.f13753f = dimen i = 22dp。
    private static readonly ROW_ICON_SIZE: number = 22;
    // 原版 b0.java:28：文字字号 = v8.h.q() = w7.n.f13759l = dimen a_ = 14（sp）。
    private static readonly ROW_TEXT_SIZE: number = 14;
    // 原版 l0.java:299：底部「新建标签」ImageView 高 = w7.n.B = dimen ba = 48dp。
    private static readonly ADD_ROW_HEIGHT: number = 48;
    // 原版 f8/c.java:63：iE = v8.h.e() = f.d(ctx, n.f13763p) = dimen ae = 18dp。
    private static readonly PANEL_RADIUS: number = 18;
    aboutToAppear(): void {
        // 关闭标签入恢复库依赖 ClosedTabsStore（EntryAbility 已注入 AppContextHolder）
        ClosedTabsStore.getInstance().ensureInit().catch((error: BusinessError) => {
            console.error(`closed tabs init failed: ${error.message}`);
        });
        // 原版面板初始化不产生高度动画：f8/l0.java:295 建视图时就把 RecyclerView 高度设为 n3()，
        // 随后 p3(true) 走 ValueAnimator.ofInt(h, h, n3())，因 h 与目标相等，位移恒为 0。
        // 故这里直接落终值（不调用 animateTo），避免凭空多出一段「从 120 长到目标」的假动画。
        this.rootHeightVp = this.maxPanelHeight();
        this.panelMaxHeight = this.targetPanelHeight();
        AppStorage.setOrCreate('uia_menu_root_height_vp', this.rootHeightVp);
    }
    // 原版 f8/l0.java:379-381 o3() → p3(true)：标签增删后重算高度并做 350ms 三值动画。
    // 由本文件内所有会改变标签条数的操作（关闭单条/滑删/批量关闭）在改完数据后调用。
    private refreshPanelHeight(): void {
        const target: number = this.targetPanelHeight();
        if (target === this.panelMaxHeight) {
            return;
        }
        // 三值 ValueAnimator 语义见文件头 PANEL_HEIGHT_CURVE：前一半时长静置、后一半才伸缩。
        this.getUIContext().animateTo({
            duration: 350,
            curve: PANEL_HEIGHT_CURVE
        }, () => {
            this.panelMaxHeight = target;
        });
    }
    // 原版 f8/l0.java:373-377 n3(): RecyclerView 高度 = min(48dp * 标签数, max(0, max_height - 48dp - 2*10dp))。
    // Cb() 传入 max_height = 应用根视图高度 - 16dp；本值仅约束列表，底部新建 ImageView 独立 WRAP_CONTENT。
    // 原版 k6.Cb()：gravity 纵向分量 = W0==1（工具栏在上布局）? TOP : BOTTOM——由 Index 经
    // AppStorage 'uia_menu_layout' 提供，与 MenuSheet 同一接线。
    private menuLayoutTop(): boolean {
        return (AppStorage.get<number>('uia_menu_layout') ?? 0) === 1;
    }
    // 原版 f8/c.java:79：面板内容 FrameLayout.LayoutParams(width=N8(), height=WRAP, gravity)。
    // N8() 与菜单同源（k6.Cb:4027 j(N8())）——由 Index 经 AppStorage 'uia_menu_size_vp' 提供。
    private panelWidthVp(): number {
        const size: number = AppStorage.get<number>('uia_menu_size_vp') ?? 0;
        return size > 0 ? size : 0;
    }
    private targetPanelHeight(): number {
        const listMaxHeight: number = Math.max(0, this.maxPanelHeight() - TabPanel.ADD_ROW_HEIGHT - TabPanel.LIST_VERTICAL_PAD * 2);
        return Math.min(this.tabStore.tabs.length * TabPanel.ADD_ROW_HEIGHT, listMaxHeight);
    }
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 原版 k6.Cb()（k6.java:4027）：标签面板 f8.l0 gravity = (W0==1?48:80)|8388613（END）、
            // 宽 = N8() —— 与菜单同款：纵向贴底（布局1贴顶）、横向**贴右缘**。手机竖屏 N8()=短边
            // = 全宽无差异；横屏（宽>>面板宽）时必须贴右，居中是移植偏差。
            Stack.create({ alignContent: this.menuLayoutTop() ? Alignment.TopEnd : Alignment.BottomEnd });
            // 原版 k6.Cb()（k6.java:4027）：标签面板 f8.l0 gravity = (W0==1?48:80)|8388613（END）、
            // 宽 = N8() —— 与菜单同款：纵向贴底（布局1贴顶）、横向**贴右缘**。手机竖屏 N8()=短边
            // = 全宽无差异；横屏（宽>>面板宽）时必须贴右，居中是移植偏差。
            Stack.width('100%');
            // 原版 k6.Cb()（k6.java:4027）：标签面板 f8.l0 gravity = (W0==1?48:80)|8388613（END）、
            // 宽 = N8() —— 与菜单同款：纵向贴底（布局1贴顶）、横向**贴右缘**。手机竖屏 N8()=短边
            // = 全宽无差异；横屏（宽>>面板宽）时必须贴右，居中是移植偏差。
            Stack.height('100%');
            // 原版 k6.Cb()（k6.java:4027）：标签面板 f8.l0 gravity = (W0==1?48:80)|8388613（END）、
            // 宽 = N8() —— 与菜单同款：纵向贴底（布局1贴顶）、横向**贴右缘**。手机竖屏 N8()=短边
            // = 全宽无差异；横屏（宽>>面板宽）时必须贴右，居中是移植偏差。
            Stack.hitTestBehavior(HitTestMode.None);
        }, Stack);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // ★ 原版 z5.f9814n 压暗层：在 f9811c(RelativeLayout) 里与面板 f9815o **同一个父节点**，
            //   且 addView 顺序 f9814n(143) 先于 f9815o(144) → 压暗层在面板**下方**、
            //   顶栏 f9816p(145)/底栏 f9817q(146) 再在其上（两栏不被压暗、仍可点）。
            //   ArkUI 的 hitTestBehavior 只对同一父节点的兄弟生效，所以它必须与本面板
            //   位于同一个 Stack 内；放到 Index 或包一层容器都够不到、点外面关不掉。
            //   不设 hitTestBehavior（默认 Default）= 自身响应并阻塞兄弟节点，等价原版
            //   View.setOnClickListener 消费掉这次点击（不会穿透到网页）。
            // 三段式：顶栏占位 / 压暗块 / 底栏占位 —— 压暗块精确覆盖两栏之间的内容区，
            //   与原版 BELOW(顶栏)+ABOVE(底栏) 一致，两栏本身不被压暗、仍可点击。
            Column.create();
            // ★ 原版 z5.f9814n 压暗层：在 f9811c(RelativeLayout) 里与面板 f9815o **同一个父节点**，
            //   且 addView 顺序 f9814n(143) 先于 f9815o(144) → 压暗层在面板**下方**、
            //   顶栏 f9816p(145)/底栏 f9817q(146) 再在其上（两栏不被压暗、仍可点）。
            //   ArkUI 的 hitTestBehavior 只对同一父节点的兄弟生效，所以它必须与本面板
            //   位于同一个 Stack 内；放到 Index 或包一层容器都够不到、点外面关不掉。
            //   不设 hitTestBehavior（默认 Default）= 自身响应并阻塞兄弟节点，等价原版
            //   View.setOnClickListener 消费掉这次点击（不会穿透到网页）。
            // 三段式：顶栏占位 / 压暗块 / 底栏占位 —— 压暗块精确覆盖两栏之间的内容区，
            //   与原版 BELOW(顶栏)+ABOVE(底栏) 一致，两栏本身不被压暗、仍可点击。
            Column.width('100%');
            // ★ 原版 z5.f9814n 压暗层：在 f9811c(RelativeLayout) 里与面板 f9815o **同一个父节点**，
            //   且 addView 顺序 f9814n(143) 先于 f9815o(144) → 压暗层在面板**下方**、
            //   顶栏 f9816p(145)/底栏 f9817q(146) 再在其上（两栏不被压暗、仍可点）。
            //   ArkUI 的 hitTestBehavior 只对同一父节点的兄弟生效，所以它必须与本面板
            //   位于同一个 Stack 内；放到 Index 或包一层容器都够不到、点外面关不掉。
            //   不设 hitTestBehavior（默认 Default）= 自身响应并阻塞兄弟节点，等价原版
            //   View.setOnClickListener 消费掉这次点击（不会穿透到网页）。
            // 三段式：顶栏占位 / 压暗块 / 底栏占位 —— 压暗块精确覆盖两栏之间的内容区，
            //   与原版 BELOW(顶栏)+ABOVE(底栏) 一致，两栏本身不被压暗、仍可点击。
            Column.height('100%');
            // ★ 原版 z5.f9814n 压暗层：在 f9811c(RelativeLayout) 里与面板 f9815o **同一个父节点**，
            //   且 addView 顺序 f9814n(143) 先于 f9815o(144) → 压暗层在面板**下方**、
            //   顶栏 f9816p(145)/底栏 f9817q(146) 再在其上（两栏不被压暗、仍可点）。
            //   ArkUI 的 hitTestBehavior 只对同一父节点的兄弟生效，所以它必须与本面板
            //   位于同一个 Stack 内；放到 Index 或包一层容器都够不到、点外面关不掉。
            //   不设 hitTestBehavior（默认 Default）= 自身响应并阻塞兄弟节点，等价原版
            //   View.setOnClickListener 消费掉这次点击（不会穿透到网页）。
            // 三段式：顶栏占位 / 压暗块 / 底栏占位 —— 压暗块精确覆盖两栏之间的内容区，
            //   与原版 BELOW(顶栏)+ABOVE(底栏) 一致，两栏本身不被压暗、仍可点击。
            Column.hitTestBehavior(HitTestMode.None);
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.height(this.topBarHeightVp());
            Column.hitTestBehavior(HitTestMode.None);
        }, Column);
        Column.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.layoutWeight(1);
            Column.hitTestBehavior(HitTestMode.BLOCK_HIERARCHY);
            Column.backgroundColor(this.settings.isBlurEffect() ? '#20808080' : '#40808080');
            Column.transition(TransitionEffect.OPACITY.animation({
                duration: 160,
                curve: ACCELERATE_DECELERATE_CURVE
            }));
            Column.onClick(() => {
                this.onClose();
            });
        }, Column);
        Column.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.height(this.bottomBarHeightVp());
            Column.hitTestBehavior(HitTestMode.None);
        }, Column);
        Column.pop();
        // ★ 原版 z5.f9814n 压暗层：在 f9811c(RelativeLayout) 里与面板 f9815o **同一个父节点**，
        //   且 addView 顺序 f9814n(143) 先于 f9815o(144) → 压暗层在面板**下方**、
        //   顶栏 f9816p(145)/底栏 f9817q(146) 再在其上（两栏不被压暗、仍可点）。
        //   ArkUI 的 hitTestBehavior 只对同一父节点的兄弟生效，所以它必须与本面板
        //   位于同一个 Stack 内；放到 Index 或包一层容器都够不到、点外面关不掉。
        //   不设 hitTestBehavior（默认 Default）= 自身响应并阻塞兄弟节点，等价原版
        //   View.setOnClickListener 消费掉这次点击（不会穿透到网页）。
        // 三段式：顶栏占位 / 压暗块 / 底栏占位 —— 压暗块精确覆盖两栏之间的内容区，
        //   与原版 BELOW(顶栏)+ABOVE(底栏) 一致，两栏本身不被压暗、仍可点击。
        Column.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width(this.panelWidthVp() > 0 ? this.panelWidthVp() : '100%');
            Column.hitTestBehavior(HitTestMode.BLOCK_HIERARCHY);
            Column.onAreaChange((_old: Area, newArea: Area) => {
                this.panelWidth = Number(newArea.width);
            });
            Column.constraintSize({ maxHeight: this.maxPanelHeight() });
            Column.padding({ top: TabPanel.LIST_VERTICAL_PAD, bottom: TabPanel.LIST_VERTICAL_PAD });
            Column.margin(this.menuLayoutTop() ? { top: this.topBarHeightVp() } : { bottom: this.bottomBarHeightVp() });
            Column.backgroundColor({ "id": 16777940, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(this.menuLayoutTop()
                ? { bottomLeft: TabPanel.PANEL_RADIUS, bottomRight: TabPanel.PANEL_RADIUS }
                : { topLeft: TabPanel.PANEL_RADIUS, topRight: TabPanel.PANEL_RADIUS });
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Scroll.create();
            Scroll.width('100%');
            Scroll.height(this.panelMaxHeight);
            Scroll.align(Alignment.Bottom);
            Scroll.scrollBar(BarState.Off);
        }, Scroll);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            ForEach.create();
            const forEachItemGenFunction = (_item, index: number) => {
                const tab = _item;
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    // 原版 b0.java:43-66 行结构：水平 LinearLayout，整行无内边距、无间距——
                    //   图标列宽 dimen b_(48dp)、内边距 13dp；文字 TextView weight=1；
                    //   关闭列宽 dimen ba(48dp)、marginStart 14dp。
                    Row.create();
                    // 原版 b0.java:43-66 行结构：水平 LinearLayout，整行无内边距、无间距——
                    //   图标列宽 dimen b_(48dp)、内边距 13dp；文字 TextView weight=1；
                    //   关闭列宽 dimen ba(48dp)、marginStart 14dp。
                    Row.width('100%');
                    // 原版 b0.java:43-66 行结构：水平 LinearLayout，整行无内边距、无间距——
                    //   图标列宽 dimen b_(48dp)、内边距 13dp；文字 TextView weight=1；
                    //   关闭列宽 dimen ba(48dp)、marginStart 14dp。
                    Row.height(TabPanel.ADD_ROW_HEIGHT);
                    ViewStackProcessor.visualState("pressed");
                    // 原版 b0.java:43-66 行结构：水平 LinearLayout，整行无内边距、无间距——
                    //   图标列宽 dimen b_(48dp)、内边距 13dp；文字 TextView weight=1；
                    //   关闭列宽 dimen ba(48dp)、marginStart 14dp。
                    Row.backgroundColor(TabPanel.ROW_PRESS_BG);
                    ViewStackProcessor.visualState("normal");
                    // 原版 b0.java:43-66 行结构：水平 LinearLayout，整行无内边距、无间距——
                    //   图标列宽 dimen b_(48dp)、内边距 13dp；文字 TextView weight=1；
                    //   关闭列宽 dimen ba(48dp)、marginStart 14dp。
                    Row.backgroundColor(Color.Transparent);
                    ViewStackProcessor.visualState();
                    // 原版 b0.java:43-66 行结构：水平 LinearLayout，整行无内边距、无间距——
                    //   图标列宽 dimen b_(48dp)、内边距 13dp；文字 TextView weight=1；
                    //   关闭列宽 dimen ba(48dp)、marginStart 14dp。
                    Row.translate({ x: this.swipeOffsets[tab.id] ?? 0 });
                    // 原版 b0.java:43-66 行结构：水平 LinearLayout，整行无内边距、无间距——
                    //   图标列宽 dimen b_(48dp)、内边距 13dp；文字 TextView weight=1；
                    //   关闭列宽 dimen ba(48dp)、marginStart 14dp。
                    Row.onClick(() => {
                        if (this.rowTapSuppressed) {
                            this.rowTapSuppressed = false;
                            return;
                        }
                        this.tabStore.switchTo(index);
                        this.onClose();
                    });
                    globalThis.Gesture.create(GesturePriority.Low, GestureMask.Normal);
                    GestureGroup.create(GestureMode.Exclusive);
                    LongPressGesture.create({ repeat: false, duration: 500 });
                    LongPressGesture.onAction(() => {
                        this.longPressIndex = index;
                    });
                    LongPressGesture.pop();
                    PanGesture.create({ fingers: 1, direction: PanDirection.Horizontal, distance: 5 });
                    PanGesture.onActionUpdate((event: GestureEvent) => {
                        const nextOffsets: Record<number, number> = {};
                        const keys: string[] = Object.keys(this.swipeOffsets);
                        for (let i = 0; i < keys.length; i++) {
                            const key: number = Number(keys[i]);
                            nextOffsets[key] = this.swipeOffsets[key];
                        }
                        nextOffsets[tab.id] = event.offsetX;
                        this.swipeOffsets = nextOffsets;
                    });
                    PanGesture.onActionEnd((event: GestureEvent) => {
                        const offsetVp: number = event.offsetX;
                        const resetOffsets: Record<number, number> = {};
                        const keys: string[] = Object.keys(this.swipeOffsets);
                        for (let i = 0; i < keys.length; i++) {
                            const key: number = Number(keys[i]);
                            resetOffsets[key] = this.swipeOffsets[key];
                        }
                        resetOffsets[tab.id] = 0;
                        this.swipeOffsets = resetOffsets;
                        const thresholdVp: number = this.panelWidth > 0 ? this.panelWidth * 0.5 : 80;
                        const vx: number = event.velocityX;
                        const vy: number = event.velocityY;
                        const velocityDirectionMatches: boolean = offsetVp > 0 ? vx > 0 : vx < 0;
                        const fastSwipe: boolean = Math.abs(vx) > 120 && Math.abs(vx) > Math.abs(vy) && velocityDirectionMatches;
                        if (fastSwipe || Math.abs(offsetVp) > thresholdVp) {
                            this.removeTab(index);
                        }
                    });
                    PanGesture.onActionCancel(() => {
                        const resetOffsets: Record<number, number> = {};
                        const keys: string[] = Object.keys(this.swipeOffsets);
                        for (let i = 0; i < keys.length; i++) {
                            const key: number = Number(keys[i]);
                            resetOffsets[key] = this.swipeOffsets[key];
                        }
                        resetOffsets[tab.id] = 0;
                        this.swipeOffsets = resetOffsets;
                    });
                    PanGesture.pop();
                    GestureGroup.pop();
                    globalThis.Gesture.pop();
                    // 原版 b0.java:43-66 行结构：水平 LinearLayout，整行无内边距、无间距——
                    //   图标列宽 dimen b_(48dp)、内边距 13dp；文字 TextView weight=1；
                    //   关闭列宽 dimen ba(48dp)、marginStart 14dp。
                    Row.bindPopup(this.longPressIndex === index, {
                        builder: (): void => {
                            this.TabMenu(index);
                        },
                        placement: Placement.Top,
                        popupColor: Color.Transparent,
                        enableArrow: false,
                        autoCancel: true,
                        transition: dialogTransition(),
                        onStateChange: (e: PopupStateChangeParam) => {
                            if (!e.isVisible) {
                                this.longPressIndex = -1;
                            }
                        }
                    });
                }, Row);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    // 原版 f8/y.b()：行首图标 = 标签 icon ?: favicon ?: e9 默认（无隐身月亮）；
                    // onTouch ACTION_DOWN → startDrag（f8/l0.b3）
                    Column.create();
                    // 原版 f8/y.b()：行首图标 = 标签 icon ?: favicon ?: e9 默认（无隐身月亮）；
                    // onTouch ACTION_DOWN → startDrag（f8/l0.b3）
                    Column.width(TabPanel.ROW_SIDE_COL);
                    // 原版 f8/y.b()：行首图标 = 标签 icon ?: favicon ?: e9 默认（无隐身月亮）；
                    // onTouch ACTION_DOWN → startDrag（f8/l0.b3）
                    Column.height('100%');
                    // 原版 f8/y.b()：行首图标 = 标签 icon ?: favicon ?: e9 默认（无隐身月亮）；
                    // onTouch ACTION_DOWN → startDrag（f8/l0.b3）
                    Column.padding({ left: TabPanel.ROW_ICON_PAD, right: TabPanel.ROW_ICON_PAD });
                    // 原版 f8/y.b()：行首图标 = 标签 icon ?: favicon ?: e9 默认（无隐身月亮）；
                    // onTouch ACTION_DOWN → startDrag（f8/l0.b3）
                    Column.justifyContent(FlexAlign.Center);
                    globalThis.Gesture.create(GesturePriority.Low);
                    PanGesture.create({ fingers: 1, direction: PanDirection.Vertical, distance: 8 });
                    PanGesture.onActionStart(() => {
                        if (this.tabStore.tabs.length < 2) {
                            return;
                        }
                        this.dragFromIndex = index;
                        this.dragToIndex = index;
                    });
                    PanGesture.onActionUpdate((event: GestureEvent) => {
                        if (this.dragFromIndex < 0) {
                            return;
                        }
                        const steps = Math.round(px2vp(event.offsetY) / 48);
                        const total = this.tabStore.tabs.length;
                        let target = this.dragFromIndex + steps;
                        if (target < 0) {
                            target = 0;
                        }
                        if (target > total - 1) {
                            target = total - 1;
                        }
                        if (target !== this.dragToIndex) {
                            // 原版 j.i(3,48) 垂直拖拽 + y() onMoved
                            this.tabStore.moveTab(this.dragToIndex, target);
                            this.dragToIndex = target;
                        }
                    });
                    PanGesture.onActionEnd(() => {
                        this.dragFromIndex = -1;
                        this.dragToIndex = -1;
                    });
                    PanGesture.pop();
                    globalThis.Gesture.pop();
                }, Column);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    If.create();
                    if (tab.isHomePage()) {
                        this.ifElseBranchUpdateFunction(0, () => {
                            {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    if (isInitialRender) {
                                        let componentCall = new 
                                        // 原版主页标签走默认 e9 网页图标（无公开地球图标位）
                                        ViaIcon(this, { icon: { "id": 16777997, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                            iconSize: TabPanel.ROW_ICON_SIZE, iconColor: this.panelIconColor }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/TabPanel.ets", line: 221, col: 21 });
                                        ViewV2.create(componentCall);
                                        let paramsLambda = () => {
                                            return {
                                                icon: { "id": 16777997, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                                iconSize: TabPanel.ROW_ICON_SIZE,
                                                iconColor: this.panelIconColor
                                            };
                                        };
                                        componentCall.paramsGenerator_ = paramsLambda;
                                    }
                                    else {
                                        this.updateStateVarsOfChildByElmtId(elmtId, {
                                            icon: { "id": 16777997, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                            iconSize: TabPanel.ROW_ICON_SIZE, iconColor: this.panelIconColor
                                        });
                                    }
                                }, { name: "ViaIcon" });
                            }
                        });
                    }
                    else if (tab.icon !== null) {
                        this.ifElseBranchUpdateFunction(1, () => {
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                // 原版 p4/c.java:110 onReceivedIcon：优先显示捕获的站点图标
                                Image.create(tab.icon);
                                // 原版 p4/c.java:110 onReceivedIcon：优先显示捕获的站点图标
                                Image.width(TabPanel.ROW_ICON_SIZE);
                                // 原版 p4/c.java:110 onReceivedIcon：优先显示捕获的站点图标
                                Image.height(TabPanel.ROW_ICON_SIZE);
                                // 原版 p4/c.java:110 onReceivedIcon：优先显示捕获的站点图标
                                Image.objectFit(ImageFit.Contain);
                            }, Image);
                        });
                    }
                    else if (this.faviconFailed[tab.id] === true) {
                        this.ifElseBranchUpdateFunction(2, () => {
                            {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    if (isInitialRender) {
                                        let componentCall = new 
                                        // 原版 e9（L1）默认网页图标
                                        ViaIcon(this, { icon: { "id": 16778024, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                            iconSize: TabPanel.ROW_ICON_SIZE, iconColor: this.panelIconColor }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/TabPanel.ets", line: 231, col: 21 });
                                        ViewV2.create(componentCall);
                                        let paramsLambda = () => {
                                            return {
                                                icon: { "id": 16778024, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                                iconSize: TabPanel.ROW_ICON_SIZE,
                                                iconColor: this.panelIconColor
                                            };
                                        };
                                        componentCall.paramsGenerator_ = paramsLambda;
                                    }
                                    else {
                                        this.updateStateVarsOfChildByElmtId(elmtId, {
                                            icon: { "id": 16778024, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                            iconSize: TabPanel.ROW_ICON_SIZE, iconColor: this.panelIconColor
                                        });
                                    }
                                }, { name: "ViaIcon" });
                            }
                        });
                    }
                    else {
                        this.ifElseBranchUpdateFunction(3, () => {
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Image.create(this.faviconUrl(tab.url));
                                Image.width(TabPanel.ROW_ICON_SIZE);
                                Image.height(TabPanel.ROW_ICON_SIZE);
                                Image.objectFit(ImageFit.Contain);
                                Image.onError(() => {
                                    this.faviconFailed[tab.id] = true;
                                });
                            }, Image);
                        });
                    }
                }, If);
                If.pop();
                // 原版 f8/y.b()：行首图标 = 标签 icon ?: favicon ?: e9 默认（无隐身月亮）；
                // onTouch ACTION_DOWN → startDrag（f8/l0.b3）
                Column.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    // 原版 b0.java:27-35：14sp（dimen a_）、单行、垂直居中；fadingEdge 24dp 无 ArkUI 等价
                    Text.create(tab.isHomePage() ? { "id": 16777432, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : this.rowTitle(tab));
                    // 原版 b0.java:27-35：14sp（dimen a_）、单行、垂直居中；fadingEdge 24dp 无 ArkUI 等价
                    Text.fontSize(TabPanel.ROW_TEXT_SIZE);
                    // 原版 b0.java:27-35：14sp（dimen a_）、单行、垂直居中；fadingEdge 24dp 无 ArkUI 等价
                    Text.fontWeight(index === this.tabStore.currentIndex ? FontWeight.Bold : FontWeight.Normal);
                    // 原版 b0.java:27-35：14sp（dimen a_）、单行、垂直居中；fadingEdge 24dp 无 ArkUI 等价
                    Text.fontColor(index === this.tabStore.currentIndex
                        ? this.panelCurrentTextColor : this.panelTextColor);
                    // 原版 b0.java:27-35：14sp（dimen a_）、单行、垂直居中；fadingEdge 24dp 无 ArkUI 等价
                    Text.maxLines(1);
                    // 原版 b0.java:27-35：14sp（dimen a_）、单行、垂直居中；fadingEdge 24dp 无 ArkUI 等价
                    Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                    // 原版 b0.java:27-35：14sp（dimen a_）、单行、垂直居中；fadingEdge 24dp 无 ArkUI 等价
                    Text.layoutWeight(1);
                }, Text);
                // 原版 b0.java:27-35：14sp（dimen a_）、单行、垂直居中；fadingEdge 24dp 无 ArkUI 等价
                Text.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    // 原版 b0.java:57：关闭 ImageView 宽 dimen b_(48dp)、
                    //   .N(1,14) = setPaddingRelative(14,14,14,14) —— 同样是**内边距**，
                    //   48-14*2 = 20dp 内容区，22dp 图形经 FIT_CENTER 缩到 20dp。
                    Column.create();
                    // 原版 b0.java:57：关闭 ImageView 宽 dimen b_(48dp)、
                    //   .N(1,14) = setPaddingRelative(14,14,14,14) —— 同样是**内边距**，
                    //   48-14*2 = 20dp 内容区，22dp 图形经 FIT_CENTER 缩到 20dp。
                    Column.width(TabPanel.ROW_SIDE_COL);
                    // 原版 b0.java:57：关闭 ImageView 宽 dimen b_(48dp)、
                    //   .N(1,14) = setPaddingRelative(14,14,14,14) —— 同样是**内边距**，
                    //   48-14*2 = 20dp 内容区，22dp 图形经 FIT_CENTER 缩到 20dp。
                    Column.height('100%');
                    // 原版 b0.java:57：关闭 ImageView 宽 dimen b_(48dp)、
                    //   .N(1,14) = setPaddingRelative(14,14,14,14) —— 同样是**内边距**，
                    //   48-14*2 = 20dp 内容区，22dp 图形经 FIT_CENTER 缩到 20dp。
                    Column.padding({ left: TabPanel.ROW_CLOSE_PAD, right: TabPanel.ROW_CLOSE_PAD });
                    // 原版 b0.java:57：关闭 ImageView 宽 dimen b_(48dp)、
                    //   .N(1,14) = setPaddingRelative(14,14,14,14) —— 同样是**内边距**，
                    //   48-14*2 = 20dp 内容区，22dp 图形经 FIT_CENTER 缩到 20dp。
                    Column.justifyContent(FlexAlign.Center);
                    // 原版 b0.java:57：关闭 ImageView 宽 dimen b_(48dp)、
                    //   .N(1,14) = setPaddingRelative(14,14,14,14) —— 同样是**内边距**，
                    //   48-14*2 = 20dp 内容区，22dp 图形经 FIT_CENTER 缩到 20dp。
                    Column.accessibilityText({ "id": 16777551, "type": 10003, params: [this.rowTitle(tab)], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    // 原版 b0.java:57：关闭 ImageView 宽 dimen b_(48dp)、
                    //   .N(1,14) = setPaddingRelative(14,14,14,14) —— 同样是**内边距**，
                    //   48-14*2 = 20dp 内容区，22dp 图形经 FIT_CENTER 缩到 20dp。
                    Column.onClick(() => {
                        this.rowTapSuppressed = true;
                        // 原版 na.M/f0：单关入恢复库 + snackbar「已关闭 %1$s」（标题）
                        const info = this.tabStore.closeTab(index);
                        if (info !== null) {
                            this.showUndoSingle(info);
                        }
                        // 原版 closeTab → o3()：条数变化后做 350ms 三值高度动画
                        this.refreshPanelHeight();
                    });
                }, Column);
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new AppIcon(this, { icon: { "id": 125831487, "type": 40000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                iconSize: TabPanel.ROW_CLOSE_ICON, iconColor: this.panelIconColor }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/TabPanel.ets", line: 292, col: 19 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    icon: { "id": 125831487, "type": 40000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    iconSize: TabPanel.ROW_CLOSE_ICON,
                                    iconColor: this.panelIconColor
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                icon: { "id": 125831487, "type": 40000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                iconSize: TabPanel.ROW_CLOSE_ICON, iconColor: this.panelIconColor
                            });
                        }
                    }, { name: "AppIcon" });
                }
                // 原版 b0.java:57：关闭 ImageView 宽 dimen b_(48dp)、
                //   .N(1,14) = setPaddingRelative(14,14,14,14) —— 同样是**内边距**，
                //   48-14*2 = 20dp 内容区，22dp 图形经 FIT_CENTER 缩到 20dp。
                Column.pop();
                // 原版 b0.java:43-66 行结构：水平 LinearLayout，整行无内边距、无间距——
                //   图标列宽 dimen b_(48dp)、内边距 13dp；文字 TextView weight=1；
                //   关闭列宽 dimen ba(48dp)、marginStart 14dp。
                Row.pop();
            };
            this.forEachUpdateFunction(elmtId, this.tabStore.tabs, forEachItemGenFunction, (tab: TabItem) => tab.id.toString(), true, false);
        }, ForEach);
        ForEach.pop();
        Column.pop();
        Scroll.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 原版 f8/l0.java:299-304 底部「新建标签」ImageView：
            //   FrameLayout.LayoutParams(MATCH_PARENT, dimen ba = 48dp)、padding 全 13dp（E(13dp)）、
            //   图 drawable aw（22dp 固有）FIT_CENTER、tint ?attr/a_、底色 drawable q。
            Row.create();
            // 原版 f8/l0.java:299-304 底部「新建标签」ImageView：
            //   FrameLayout.LayoutParams(MATCH_PARENT, dimen ba = 48dp)、padding 全 13dp（E(13dp)）、
            //   图 drawable aw（22dp 固有）FIT_CENTER、tint ?attr/a_、底色 drawable q。
            Row.width('100%');
            // 原版 f8/l0.java:299-304 底部「新建标签」ImageView：
            //   FrameLayout.LayoutParams(MATCH_PARENT, dimen ba = 48dp)、padding 全 13dp（E(13dp)）、
            //   图 drawable aw（22dp 固有）FIT_CENTER、tint ?attr/a_、底色 drawable q。
            Row.height(TabPanel.ADD_ROW_HEIGHT);
            // 原版 f8/l0.java:299-304 底部「新建标签」ImageView：
            //   FrameLayout.LayoutParams(MATCH_PARENT, dimen ba = 48dp)、padding 全 13dp（E(13dp)）、
            //   图 drawable aw（22dp 固有）FIT_CENTER、tint ?attr/a_、底色 drawable q。
            Row.accessibilityText({ "id": 16777520, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            // 原版 f8/l0.java:299-304 底部「新建标签」ImageView：
            //   FrameLayout.LayoutParams(MATCH_PARENT, dimen ba = 48dp)、padding 全 13dp（E(13dp)）、
            //   图 drawable aw（22dp 固有）FIT_CENTER、tint ?attr/a_、底色 drawable q。
            Row.justifyContent(FlexAlign.Center);
            // 原版 f8/l0.java:299-304 底部「新建标签」ImageView：
            //   FrameLayout.LayoutParams(MATCH_PARENT, dimen ba = 48dp)、padding 全 13dp（E(13dp)）、
            //   图 drawable aw（22dp 固有）FIT_CENTER、tint ?attr/a_、底色 drawable q。
            Row.padding(TabPanel.ROW_ICON_PAD);
            // 原版 f8/l0.java:299-304 底部「新建标签」ImageView：
            //   FrameLayout.LayoutParams(MATCH_PARENT, dimen ba = 48dp)、padding 全 13dp（E(13dp)）、
            //   图 drawable aw（22dp 固有）FIT_CENTER、tint ?attr/a_、底色 drawable q。
            Row.onClick(() => {
                // 原版隐身会话中新建标签同为隐身（k6.cb/l8 会话模型）
                this.tabStore.newTab(this.tabStore.sessionIncognito);
                this.onClose();
            });
            globalThis.Gesture.create(GesturePriority.Low);
            LongPressGesture.create({ repeat: false, duration: 500 });
            LongPressGesture.onAction(() => {
                this.openClosedTabs();
            });
            LongPressGesture.pop();
            globalThis.Gesture.pop();
        }, Row);
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new ViaIcon(this, { icon: { "id": 16777972, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                        iconSize: TabPanel.ROW_ICON_SIZE, iconColor: this.panelIconColor }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/TabPanel.ets", line: 412, col: 11 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            icon: { "id": 16777972, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            iconSize: TabPanel.ROW_ICON_SIZE,
                            iconColor: this.panelIconColor
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        icon: { "id": 16777972, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                        iconSize: TabPanel.ROW_ICON_SIZE, iconColor: this.panelIconColor
                    });
                }
            }, { name: "ViaIcon" });
        }
        // 原版 f8/l0.java:299-304 底部「新建标签」ImageView：
        //   FrameLayout.LayoutParams(MATCH_PARENT, dimen ba = 48dp)、padding 全 13dp（E(13dp)）、
        //   图 drawable aw（22dp 固有）FIT_CENTER、tint ?attr/a_、底色 drawable q。
        Row.pop();
        Column.pop();
        // 原版 k6.Cb()（k6.java:4027）：标签面板 f8.l0 gravity = (W0==1?48:80)|8388613（END）、
        // 宽 = N8() —— 与菜单同款：纵向贴底（布局1贴顶）、横向**贴右缘**。手机竖屏 N8()=短边
        // = 全宽无差异；横屏（宽>>面板宽）时必须贴右，居中是移植偏差。
        Stack.pop();
    }
    // 原版面板夹在顶栏与底栏之间（f9815o 的 BELOW/ABOVE 规则）。
    private topBarHeightVp(): number {
        return AppStorage.get<number>('uia_top_bar_height_vp') ?? 48;
    }
    private bottomBarHeightVp(): number {
        return AppStorage.get<number>('uia_bottom_bar_height_vp') ?? 48;
    }
    // 原版 Cb() 传入 max_height = 应用根容器实测高度 - 16px（转换为vp）。
    private maxPanelHeight(): number {
        const rootHeight: number = AppStorage.get<number>('uia_menu_root_height_vp') ?? 0;
        if (rootHeight > 0) {
            return Math.max(0, rootHeight - px2vp(16));
        }
        try {
            const d = display.getDefaultDisplaySync();
            return Math.max(0, d.height / d.densityPixels - px2vp(16));
        }
        catch (error) {
            return 784;
        }
    }
    private removeTab(index: number): void {
        const info = this.tabStore.closeTab(index);
        if (info !== null) {
            this.showUndoSingle(info);
        }
        // 原版 closeTab → o3() → p3(true)：条数变化后重算面板高度（350ms 三值动画）
        this.refreshPanelHeight();
    }
    // 行标题渲染层回退（不改 Types）：空标题且无 URL→「无标题」（bh）
    private rowTitle(tab: TabItem): string {
        if (tab.title !== '') {
            return tab.title;
        }
        if (tab.url !== '') {
            return tab.url;
        }
        return '无标题';
    }
    // TabPanel 无 NavPathStack：经 emitter 由 Index openPage（原版 k6.ia）——需主控接线监听
    private openClosedTabs(): void {
        emitter.emit({ eventId: OPEN_CLOSED_TABS_EVENT_ID, priority: emitter.EventPriority.HIGH });
        this.onClose();
    }
    // 原版 f8.l0.t3 长按菜单项与顺序（w5.k 弹出卡片：宽 min(240dp, 屏宽*4/7)，
    // item = layout w：pad 16/12、14sp fg（style a6）左对齐）
    TabMenu(index: number, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width(Math.min(240, this.screenWidthVp() / 7 * 4));
            Column.padding({ top: 8, bottom: 8 });
            Column.backgroundColor({ "id": 16777911, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.tabStore.tabs.length > 1) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.MenuItem.bind(this)({ "id": 16777327, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, (): void => {
                        // 原版 j8 i11==4 → i8：批量关闭入恢复库 + 撤销 snackbar（na.R）
                        const result = this.tabStore.closeAll();
                        this.showUndoBatch(result);
                        this.onClose();
                    });
                    this.MenuItem.bind(this)({ "id": 16777332, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, (): void => {
                        const result = this.tabStore.closeOthers(index);
                        this.showUndoBatch(result);
                        this.refreshPanelHeight();
                    });
                });
            }
            // 原版 t3：该行既非首也非尾才同时给「关闭上方/下方」（f8/l0.java:459）
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            // 原版 t3：该行既非首也非尾才同时给「关闭上方/下方」（f8/l0.java:459）
            if (index > 0 && index < this.tabStore.tabs.length - 1) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.MenuItem.bind(this)({ "id": 16777333, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, (): void => {
                        const result = this.tabStore.closeAbove(index);
                        this.showUndoBatch(result);
                        this.refreshPanelHeight();
                    });
                    this.MenuItem.bind(this)({ "id": 16777334, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, (): void => {
                        const result = this.tabStore.closeBelow(index);
                        this.showUndoBatch(result);
                        this.refreshPanelHeight();
                    });
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        this.MenuItem.bind(this)({ "id": 16777359, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, (): void => {
            const info = this.tabStore.closeTab(index);
            if (info !== null) {
                this.showUndoSingle(info);
            }
            this.refreshPanelHeight();
            this.longPressIndex = -1;
        });
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.isHttpTab(index)) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.MenuItem.bind(this)({ "id": 16777392, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, (): void => {
                        this.tabStore.duplicateTab(index);
                        // 原版 f8/l0.H(int)（r4.f 回调）→ o3()：条数变化后重算面板高度
                        this.refreshPanelHeight();
                    });
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.isCopyableTab(index)) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.MenuItem.bind(this)({ "id": 16777346, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, (): void => {
                        this.copyLink(this.tabStore.tabs[index].url);
                    });
                });
            }
            else // 原版 w5.k.g0：宽 = min(240dp, 屏宽/7*4)
             {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        Column.pop();
    }
    private screenWidthVp(): number {
        try {
            const d = display.getDefaultDisplaySync();
            return d.width / d.densityPixels;
        }
        catch (error) {
            return 360;
        }
    }
    MenuItem(label: ResourceStr, action: () => void, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(label);
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.width('100%');
            Text.padding({ left: 16, right: 16, top: 12, bottom: 12 });
            Text.maxLines(1);
            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
            Text.textAlign(TextAlign.Start);
            Text.onClick(() => {
                action();
                this.longPressIndex = -1;
            });
        }, Text);
        Text.pop();
    }
    // 原版：复制标签页条件 URL 为 http(s)（i0.s）
    private isHttpTab(index: number): boolean {
        const url = this.tabStore.tabs[index].url;
        return url.startsWith('http://') || url.startsWith('https://');
    }
    // 原版：复制链接条件非 file://（i0.l）
    private isCopyableTab(index: number): boolean {
        const url = this.tabStore.tabs[index].url;
        return !url.startsWith('file://') && url !== '';
    }
    private copyLink(url: string): void {
        try {
            pasteboard.getSystemPasteboard().setData(pasteboard.createData(pasteboard.MIMETYPE_TEXT_PLAIN, url));
            // 原版 case5：g6.n.a 弹「已复制链接」（f8/l0.java:131）
            this.getUIContext().getPromptAction().showToast({ message: { "id": 16777343, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
        }
        catch (error) {
            console.error('copy link failed');
        }
    }
    private faviconUrl(url: string): string {
        const host = url.replace(/^https?:\/\//, '').split('/')[0];
        if (host === '') {
            return '';
        }
        return `https://${host}/favicon.ico`;
    }
    // 单关撤销 snackbar（原版 na.f0：undoCloseToast 关闭位 gate；文案 e4「已关闭 %1$s」标题）
    private showUndoSingle(info: ClosedSingleResult): void {
        if (!this.settings.undoCloseToast) {
            return;
        }
        this.pendingSingle = info;
        this.pendingBatch = null;
        this.openUndoDialog(`已关闭 ${info.title}`);
    }
    // 批量关闭撤销 snackbar（原版 na.R：单条且有标题 → e4，否则复数 plurals g）
    private showUndoBatch(result: ClosedBatchResult | null): void {
        if (result === null || result.count() === 0) {
            return;
        }
        if (!this.settings.undoCloseToast) {
            return;
        }
        this.pendingSingle = null;
        this.pendingBatch = result;
        if (result.count() === 1) {
            this.openUndoDialog(`已关闭 ${result.titles[0]}`);
            return;
        }
        this.openUndoDialog(`已关闭 ${result.count()} 个标签页`);
    }
    private openUndoDialog(message: string): void {
        this.undoMessage = message;
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.UndoDialog();
            },
            isModal: false,
            backgroundColor: Color.Transparent,
            autoCancel: false,
            alignment: DialogAlignment.Bottom
        }).then((dialogId: number) => {
            this.undoDialogId = dialogId;
            setTimeout(() => {
                this.closeUndoToast(dialogId);
            }, 3000);
        }).catch((error: BusinessError) => {
            console.error(`open undo toast failed: ${error.message}`);
        });
    }
    private closeUndoToast(dialogId: number): void {
        if (this.undoDialogId !== dialogId) {
            return;
        }
        this.getUIContext().getPromptAction().closeCustomDialog(dialogId);
        this.undoDialogId = -1;
    }
    UndoDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('92%');
            Row.padding({ left: 16, right: 8, top: 12, bottom: 12 });
            Row.backgroundColor({ "id": 16777911, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Row.borderRadius(12);
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(this.undoMessage);
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.layoutWeight(1);
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777848, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.padding({ left: 12, right: 12, top: 8, bottom: 8 });
            Text.onClick(() => {
                const single = this.pendingSingle;
                const batch = this.pendingBatch;
                this.closeUndoToast(this.undoDialogId);
                if (single !== null) {
                    // 原版 F1：撤销恢复后从恢复库移除条目（K1）
                    this.tabStore.newTabAt(single.url, false);
                    ClosedTabsStore.getInstance().removeByIds([single.entryId]);
                    return;
                }
                if (batch !== null) {
                    this.tabStore.restoreClosedBatch(batch);
                }
            });
        }, Text);
        Text.pop();
        Row.pop();
    }
    rerender() {
        this.updateDirtyElements();
    }
}
