if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { AppBar } from "@normalized:N&&&entry/src/main/ets/components/AppBar&";
import { ViaIcon } from "@normalized:N&&&entry/src/main/ets/components/ViaIcon&";
import { UiInsets } from "@normalized:N&&&entry/src/main/ets/common/Immersive&";
import { buildNavSlide } from "@normalized:N&&&entry/src/main/ets/view/PageTransitions&";
import { RecordBackController } from "@normalized:N&&&entry/src/main/ets/view/RecordTypes&";
import { BookmarkPage } from "@normalized:N&&&entry/src/main/ets/view/BookmarkPage&";
import { HistoryPage } from "@normalized:N&&&entry/src/main/ets/view/HistoryPage&";
import { OfflinePage } from "@normalized:N&&&entry/src/main/ets/view/OfflinePage&";
import { SWIPE_BACK_DIM, SwipeBackGesture, VIEW_DRAG_CURVE } from "@normalized:N&&&entry/src/main/ets/common/SwipeBackGesture&";
// 原版 bb\i.java（RecordContainerFragment）1:1 移植——记录容器页：
// 所有「打开记录」入口（主页 logo cmd257→ja(true)→aa(null)、工具栏7/8、菜单书签/历史/
// 离线 case13、v://bookmarks、v://history）都进这一页，仅默认标签不同
// （n3(draggable,page)：1=书签 2=历史 3=离线页面，bb/i.java:157-161）。
//
// 结构（o8\h.java C1 + bb\i.java，竖直 LinearLayout，从状态栏下直接起）：
//   d0 滑动返回容器（x.a0(fragment, 内容, true, true)，x.java:509-515）
//   └ LinearLayout(vertical)
//     ├ z 顶栏（54dp：返回键 + 三个标签；底部 2px 分割线）
//     └ ViewPager2（三 Fragment：cb.e0 书签 / db.n 历史 / eb.s 离线页面）
//
// 顶栏 z（com.tuyafeng.support.widget.z）：
//   · 返回键 = drawable r（x7.o.f13759r=0x7f080022=b2）+ contentDescription「向上导航」
//     （x7.u.C8=0x7f100225=o1，values-zh-rCN:545），点击 = activity.onBackPressed（z.java:47-58）
//   · 底部 2px 分割线（z.java:262-267 onDraw）
// 标签名称 m3()（bb/i.java:310-321）：1→u.f14026j=书签 / 2→u.H=历史 / 3→u.f13929c0=离线页面
// 返回拦截（o8\h.V2 + bb\i.k3）：当前子页 W()=true（多选退出/清搜索/回上级文件夹）则不弹，
// 否则弹出容器。子页按标签位经 RecordBackController 注入。
// 本端路由：'bookmarks'/'history'/'offlinePage' 三个路由名都落到本页（router_map），
// 默认标签由路由名决定 —— 等价原版三个 n3(true,page) 调用点。
//
// 滑动返回（bb/i.f1848s0 即 d0，手势本体见 common/SwipeBackGesture.ets）：
//   · 手势闸门 bb/i.c3 + b：setGestureEnabled(可滑 && currentItem == 0)
//     —— 只有停在第一页（书签）时整屏右滑才起返回，其余页右滑归 ViewPager 翻页。
//   · 拖动中内容页 translateX = progress × 宽，露出区蒙层 α = 64/255 × (1 - progress)（d0.s()）
//   · 抬手提交 = 内容归零 + 容器 pop（d0.b.e() → popBackStackImmediate，转场走 anim/i 右移 100%）
class RecordTabSpec {
    // 原版 f2116t0 的 page 值（1=书签 2=历史 3=离线页面）
    page: number;
    label: ResourceStr;
    constructor(page: number, label: ResourceStr) {
        this.page = page;
        this.label = label;
    }
}
// bb.i.m3() 的三个标签名（x7.u.f14026j/H/f13929c0 → values-zh-rCN j/a7/as）
const RECORD_TABS: RecordTabSpec[] = [
    new RecordTabSpec(1, { "id": 16777318, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }),
    new RecordTabSpec(2, { "id": 16777426, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }),
    new RecordTabSpec(3, { "id": 16777491, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" })
];
// 路由名 → 原版 page 值（k6.java 各入口 n3(true,page) 的落点）
function defaultPageOfRoute(route: string): number {
    if (route === 'history') {
        return 2;
    }
    if (route === 'offlinePage') {
        return 3;
    }
    return 1;
}
export class RecordContainerPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.navPathStack = new NavPathStack();
        this.backController = new RecordBackController();
        this.tabsController = new TabsController();
        this.insets = UiInsets.getInstance();
        this.slideOffset = '0';
        this.routeName = 'bookmarks';
        this.folderParamId = 0;
        this.folderParamName = '';
        this.currentIndex = 0;
        this.initialIndex = 0;
        this.dragOffset = 0;
        this.dimAlpha = 0;
        this.swipeBack = new SwipeBackGesture();
        this.contentWidth = 0;
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.slideOffset = '0';
        this.routeName = 'bookmarks';
        this.folderParamId = 0;
        this.folderParamName = '';
        this.currentIndex = 0;
        this.initialIndex = 0;
        this.dragOffset = 0;
        this.dimAlpha = 0;
    }
    private navPathStack: NavPathStack;
    private backController: RecordBackController;
    private tabsController: TabsController;
    private insets: UiInsets;
    // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
    @Local
    slideOffset: string;
    // 路由名（onReady 读出），决定默认标签 = 原版 n3(true,page) 的 page
    @Local
    routeName: string;
    // 原版 v://bookmarks 深链的文件夹定位参数（cb.e0.T3 预置，经 @Param 透传 BookmarkPage）
    @Local
    folderParamId: number;
    @Local
    folderParamName: string;
    // TabLayout 当前选中索引（原版 TabLayout.f4281o）
    @Local
    currentIndex: number;
    // Tabs 初始索引（onReady 在 build 前不可用，用 @Local 承接）
    @Local
    initialIndex: number;
    // 滑动返回：内容页拖动位移（vp）与露出区蒙层不透明度（原版 d0.f3714o / f3715p）
    @Local
    dragOffset: number;
    @Local
    dimAlpha: number;
    private swipeBack: SwipeBackGesture;
    private contentWidth: number;
    // 原版 z.java 返回键：contentDescription「向上导航」，点击 = 容器返回
    private handleBack(): void {
        if (this.backController.handle()) {
            return;
        }
        this.navPathStack.pop();
    }
    // 原版 d0 的 c.l 拖动回调：d0.k(view,...) → f3714o = |x| / 宽 → v(progress)
    private onSwipeMove(offsetX: number, offsetY: number): void {
        // bb/i.c3：只有停在第一页时父容器才接手势（否则右滑是 ViewPager 回翻）
        if (this.currentIndex !== 0) {
            return;
        }
        const progress: number = this.swipeBack.onMove(offsetX, offsetY);
        if (progress < 0) {
            return;
        }
        this.dragOffset = progress * this.contentWidth;
        this.dimAlpha = SWIPE_BACK_DIM * (1 - progress);
    }
    // d0.c.l 抬手：提交 = 内容归零 + pop（d0.b.e()）；否则按 d 的结算时长回弹
    private onSwipeEnd(velocityX: number, velocityY: number): void {
        if (this.currentIndex !== 0) {
            return;
        }
        const commit: boolean = this.swipeBack.onUp(velocityX, velocityY);
        const duration: number = this.swipeBack.settleDuration(commit, velocityX);
        if (commit) {
            // d0.e()：先把视差位移归零，随后 popBackStackImmediate 由 anim/i 把整页右移 100%
            this.dragOffset = 0;
            this.dimAlpha = 0;
            this.navPathStack.pop();
            return;
        }
        if (this.dragOffset !== 0) {
            this.getUIContext().animateTo({ duration: duration, curve: VIEW_DRAG_CURVE }, () => {
                this.dragOffset = 0;
                this.dimAlpha = 0;
            });
        }
    }
    // d0.c.j(0) → 取消：同样回弹
    private onSwipeCancel(): void {
        const duration: number = this.swipeBack.settleDuration(false, 0);
        this.swipeBack.onCancel();
        this.getUIContext().animateTo({ duration: duration, curve: VIEW_DRAG_CURVE }, () => {
            this.dragOffset = 0;
            this.dimAlpha = 0;
        });
    }
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            NavDestination.create(() => {
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Stack.create({ alignContent: Alignment.TopStart });
                    Stack.width('100%');
                    Stack.height('100%');
                    globalThis.Gesture.create(GesturePriority.Parallel);
                    PanGesture.create({ fingers: 1, direction: PanDirection.Horizontal, distance: 5 });
                    PanGesture.onActionStart(() => {
                        this.swipeBack.onDown();
                    });
                    PanGesture.onActionUpdate((event: GestureEvent) => {
                        this.onSwipeMove(event.offsetX, event.offsetY);
                    });
                    PanGesture.onActionEnd((event: GestureEvent) => {
                        this.onSwipeEnd(event.velocityX, event.velocityY);
                    });
                    PanGesture.onActionCancel(() => {
                        this.onSwipeCancel();
                    });
                    PanGesture.pop();
                    globalThis.Gesture.pop();
                }, Stack);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    // 原版 d0.s()：露出区蒙层（dim 上限 64/255，随 progress 反比淡出）
                    Column.create();
                    // 原版 d0.s()：露出区蒙层（dim 上限 64/255，随 progress 反比淡出）
                    Column.width('100%');
                    // 原版 d0.s()：露出区蒙层（dim 上限 64/255，随 progress 反比淡出）
                    Column.height('100%');
                    // 原版 d0.s()：露出区蒙层（dim 上限 64/255，随 progress 反比淡出）
                    Column.backgroundColor(Color.Black);
                    // 原版 d0.s()：露出区蒙层（dim 上限 64/255，随 progress 反比淡出）
                    Column.opacity(this.dimAlpha);
                    // 原版 d0.s()：露出区蒙层（dim 上限 64/255，随 progress 反比淡出）
                    Column.hitTestBehavior(HitTestMode.None);
                }, Column);
                // 原版 d0.s()：露出区蒙层（dim 上限 64/255，随 progress 反比淡出）
                Column.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Column.create();
                    Column.width('100%');
                    Column.height('100%');
                    Column.backgroundColor({ "id": 16777921, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Column.translate({ x: this.dragOffset });
                    Column.onAreaChange((_old: Area, area: Area) => {
                        this.contentWidth = Number(area.width);
                        this.swipeBack.setWidth(this.contentWidth);
                    });
                }, Column);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Blank.create();
                    Blank.width('100%');
                    Blank.height(this.insets.top);
                }, Blank);
                Blank.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    // 原版 bb.i：返回键与三个标签共用同一行，标签紧接返回键排列。
                    Row.create();
                    // 原版 bb.i：返回键与三个标签共用同一行，标签紧接返回键排列。
                    Row.width('100%');
                    // 原版 bb.i：返回键与三个标签共用同一行，标签紧接返回键排列。
                    Row.height(54);
                }, Row);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Stack.create({ alignContent: Alignment.Center });
                    Stack.width(48);
                    Stack.height(54);
                    Stack.padding({ left: 13, right: 13 });
                    Stack.accessibilityText({ "id": 16777626, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Stack.onClick(() => {
                        this.handleBack();
                    });
                }, Stack);
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new ViaIcon(this, { icon: { "id": 16777974, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 22, iconColor: { "id": 16777880, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/RecordContainerPage.ets", line: 162, col: 15 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    icon: { "id": 16777974, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    iconSize: 22,
                                    iconColor: { "id": 16777880, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                icon: { "id": 16777974, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 22, iconColor: { "id": 16777880, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                            });
                        }
                    }, { name: "ViaIcon" });
                }
                Stack.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    ForEach.create();
                    const forEachItemGenFunction = (_item, idx: number) => {
                        const tab = _item;
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            Text.create(tab.label);
                            Text.fontSize(14);
                            Text.fontColor(idx === this.currentIndex ? { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777895, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                            Text.fontWeight(FontWeight.Medium);
                            Text.maxLines(1);
                            Text.padding({ left: 12, right: 12, top: 10, bottom: 10 });
                            Text.onClick(() => {
                                this.tabsController.changeIndex(idx);
                            });
                        }, Text);
                        Text.pop();
                    };
                    this.forEachUpdateFunction(elmtId, RECORD_TABS, forEachItemGenFunction, (tab: RecordTabSpec) => `tab${tab.page}`, true, false);
                }, ForEach);
                ForEach.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Blank.create();
                    Blank.layoutWeight(1);
                }, Blank);
                Blank.pop();
                // 原版 bb.i：返回键与三个标签共用同一行，标签紧接返回键排列。
                Row.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Divider.create();
                    Divider.vertical(false);
                    Divider.strokeWidth(2);
                    Divider.color({ "id": 16777879, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                }, Divider);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    // ===== ViewPager2（bb/i.d FragmentStateAdapter，可横滑）=====
                    Tabs.create({ index: this.initialIndex, controller: this.tabsController });
                    // ===== ViewPager2（bb/i.d FragmentStateAdapter，可横滑）=====
                    Tabs.scrollable(true);
                    // ===== ViewPager2（bb/i.d FragmentStateAdapter，可横滑）=====
                    Tabs.animationDuration(0);
                    // ===== ViewPager2（bb/i.d FragmentStateAdapter，可横滑）=====
                    Tabs.barHeight(0);
                    // ===== ViewPager2（bb/i.d FragmentStateAdapter，可横滑）=====
                    Tabs.onChange((index: number) => {
                        // 原版 TabLayout.d.c()：ViewPager 落定页 → 文字选中态
                        this.currentIndex = index;
                        this.backController.activeIndex = index;
                    });
                    // ===== ViewPager2（bb/i.d FragmentStateAdapter，可横滑）=====
                    Tabs.layoutWeight(1);
                    // ===== ViewPager2（bb/i.d FragmentStateAdapter，可横滑）=====
                    Tabs.width('100%');
                }, Tabs);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    TabContent.create(() => {
                        {
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                if (isInitialRender) {
                                    let componentCall = new BookmarkPage(this, {
                                        backController: this.backController,
                                        folderParamId: this.folderParamId,
                                        folderParamName: this.folderParamName,
                                        onRequestPop: (): void => {
                                            this.navPathStack.pop();
                                        }
                                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/RecordContainerPage.ets", line: 195, col: 15 });
                                    ViewV2.create(componentCall);
                                    let paramsLambda = () => {
                                        return {
                                            backController: this.backController,
                                            folderParamId: this.folderParamId,
                                            folderParamName: this.folderParamName,
                                            onRequestPop: (): void => {
                                                this.navPathStack.pop();
                                            }
                                        };
                                    };
                                    componentCall.paramsGenerator_ = paramsLambda;
                                }
                                else {
                                    this.updateStateVarsOfChildByElmtId(elmtId, {
                                        backController: this.backController,
                                        folderParamId: this.folderParamId,
                                        folderParamName: this.folderParamName
                                    });
                                }
                            }, { name: "BookmarkPage" });
                        }
                    });
                }, TabContent);
                TabContent.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    TabContent.create(() => {
                        {
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                if (isInitialRender) {
                                    let componentCall = new HistoryPage(this, {
                                        backController: this.backController,
                                        onRequestPop: (): void => {
                                            this.navPathStack.pop();
                                        }
                                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/RecordContainerPage.ets", line: 205, col: 15 });
                                    ViewV2.create(componentCall);
                                    let paramsLambda = () => {
                                        return {
                                            backController: this.backController,
                                            onRequestPop: (): void => {
                                                this.navPathStack.pop();
                                            }
                                        };
                                    };
                                    componentCall.paramsGenerator_ = paramsLambda;
                                }
                                else {
                                    this.updateStateVarsOfChildByElmtId(elmtId, {
                                        backController: this.backController
                                    });
                                }
                            }, { name: "HistoryPage" });
                        }
                    });
                }, TabContent);
                TabContent.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    TabContent.create(() => {
                        {
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                if (isInitialRender) {
                                    let componentCall = new OfflinePage(this, {
                                        backController: this.backController,
                                        onRequestPop: (): void => {
                                            this.navPathStack.pop();
                                        }
                                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/RecordContainerPage.ets", line: 213, col: 15 });
                                    ViewV2.create(componentCall);
                                    let paramsLambda = () => {
                                        return {
                                            backController: this.backController,
                                            onRequestPop: (): void => {
                                                this.navPathStack.pop();
                                            }
                                        };
                                    };
                                    componentCall.paramsGenerator_ = paramsLambda;
                                }
                                else {
                                    this.updateStateVarsOfChildByElmtId(elmtId, {
                                        backController: this.backController
                                    });
                                }
                            }, { name: "OfflinePage" });
                        }
                    });
                }, TabContent);
                TabContent.pop();
                // ===== ViewPager2（bb/i.d FragmentStateAdapter，可横滑）=====
                Tabs.pop();
                Column.pop();
                Stack.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/RecordContainerPage" });
            NavDestination.hideTitleBar(true);
            NavDestination.backgroundColor({ "id": 16777921, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            NavDestination.translate({ x: this.slideOffset });
            NavDestination.customTransition((operation: NavigationOperation, isEnter: boolean): Array<NavDestinationTransition> | undefined => {
                return buildNavSlide(operation, isEnter, (value: string): void => {
                    this.slideOffset = value;
                });
            });
            NavDestination.onReady((ctx: NavDestinationContext) => {
                this.navPathStack = ctx.pathStack;
                // 子页 pushPage（closedTabs / pdfViewer）复用容器的路由栈
                this.backController.navPathStack = ctx.pathStack;
                this.routeName = ctx.pathInfo.name;
                // 原版 bb/i X1：y0().getInt("page",0) → l3(page) → viewPager.j(index,false)
                this.initialIndex = this.pageToIndex(defaultPageOfRoute(this.routeName));
                this.currentIndex = this.initialIndex;
                this.backController.activeIndex = this.initialIndex;
                // v://bookmarks 深链的文件夹参数（原版 k6.u 8665 aa(str) → cb.e0.T3）
                const rawParam: string | object | undefined = ctx.pathStack.getParamByName(this.routeName);
                if (typeof rawParam === 'string' && rawParam !== '') {
                    try {
                        const obj = JSON.parse(rawParam) as Record<string, string>;
                        const folderRaw = obj['folder'] ?? '';
                        if (folderRaw !== '' && !Number.isNaN(Number(folderRaw))) {
                            this.folderParamId = Number(folderRaw);
                            this.folderParamName = obj['folderName'] ?? '';
                        }
                    }
                    catch (error) {
                        console.error('read record container param failed');
                    }
                }
            });
            NavDestination.onWillDisappear(() => {
                AppBar.maybeHide(this);
            });
            NavDestination.onBackPressed(() => {
                // o8\h.V2 + bb\i.k3：当前子页已消费返回（多选/搜索/文件夹层级）→ true 吞掉本次返回
                // 不弹容器；未消费 → false 交回系统默认 pop 弹出容器
                return this.backController.handle();
            });
        }, NavDestination);
        NavDestination.pop();
    }
    private pageToIndex(page: number): number {
        if (page === 2) {
            return 1;
        }
        if (page === 3) {
            return 2;
        }
        return 0;
    }
    rerender() {
        this.updateDirtyElements();
    }
}
// 三路由共用（router_map name → 默认标签由 onReady 的 ctx.name 决定）
export function BookmarkPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new RecordContainerPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/RecordContainerPage.ets", line: 316, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "RecordContainerPage" });
    }
}
export function HistoryPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new RecordContainerPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/RecordContainerPage.ets", line: 321, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "RecordContainerPage" });
    }
}
export function OfflinePageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new RecordContainerPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/RecordContainerPage.ets", line: 326, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "RecordContainerPage" });
    }
}
(function () {
    if (typeof NavigationBuilderRegister === "function") {
        NavigationBuilderRegister("bookmarks", wrapBuilder(BookmarkPageBuilder));
        NavigationBuilderRegister("history", wrapBuilder(HistoryPageBuilder));
        NavigationBuilderRegister("offlinePage", wrapBuilder(OfflinePageBuilder));
    }
})();
