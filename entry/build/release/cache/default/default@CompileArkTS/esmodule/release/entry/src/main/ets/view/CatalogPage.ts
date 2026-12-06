if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { AppBar, AppBarSpacer } from "@normalized:N&&&entry/src/main/ets/components/AppBar&";
import { buildNavSlide } from "@normalized:N&&&entry/src/main/ets/view/PageTransitions&";
import { SettingsEdgeBackTracker } from "@normalized:N&&&entry/src/main/ets/common/SettingsEdgeBack&";
import { VIEW_DRAG_CURVE } from "@normalized:N&&&entry/src/main/ets/common/SwipeBackGesture&";
import { TabStore } from "@normalized:N&&&entry/src/main/ets/common/TabStore&";
// 原版 u9/c.f()（154-172）+ u9/c.e()（140-152）+ u9/d.b()（57-74）的站点目录页：
// v:// 未知命令 → z8/b0.Q()（c8/k6.java:8674）返回 id5 → u9/d.java:129 catalog.html。
//
// catalog.html 由 u9/c.f() 生成：
//   d.h(getString(u.f13958e1))                        → <head> 标题
//   d.j(d.g(context, 1))                              → 内联 CSS
//   <body><div class='frosted-glass' id='gesture-indicator'></div><div id="content">
//   逐条 d.b(bVar.g(), bVar.e(), "tag")               → 6 个入口
//   </div></body></html>
// u9/d.b（57-74）每条输出：
//   <div class="box"><div class="icon_handle"><div class="tag icon"></div></div>
//     <a href="v://xxx" title="名称"></a><p class="title">名称</p></div>
// 注意 "tag icon" 是**纯 CSS 绘制的同一个标签字形**（不是每项一个不同图标），
// 6 项只有名称与 href 不同 —— 见 u9/d.g(context,1) 的 .tag.icon 规则。
//
// 6 个入口的名称与命令（u9/c.e 的数组顺序固定，与 catalog.html 完全一致；
// 名称按资源解码链 sources/x7/u.java 十进制 → 0x 十六进制 → public.xml → strings.xml）：
//   f14026j  2131755017 → 0x7f100009 → string "j"  → values-zh-rCN/strings.xml:12  = 书签      → v://bookmarks
//   H        2131755041 → 0x7f100021 → string "a7" → values-zh-rCN/strings.xml:36  = 历史      → v://history
//   E8       2131755559 → 0x7f100227 → string "o3" → values-zh-rCN/strings.xml:547 = 网络日志  → v://log
//   f13929c0 2131755062 → 0x7f100036 → string "as" → values-zh-rCN/strings.xml:57  = 离线页面  → v://offline
//   f14144r6 2131755431 → 0x7f1001a7 → string "km" → values-zh-rCN/strings.xml:420 = 主页      → v://home
//   f14109oc 2131755762 → 0x7f1002f2 → string "tk" → values-zh-rCN/strings.xml:749 = 关于      → v://about
// 页面标题 = u.f13958e1 = 0x7f100072 → string "ce" → values-zh-rCN/strings.xml:116 = Uia
class CatalogEntry {
    label: string;
    cmd: string;
    // 点击后落到的本端 NavDestination 路由名（空串表示「回主页」动作，不压栈）
    route: string;
    constructor(label: string, cmd: string, route: string) {
        this.label = label;
        this.cmd = cmd;
        this.route = route;
    }
}
const CATALOG_ENTRIES: CatalogEntry[] = [
    // k6.u 8657 v://bookmarks → 书签页（aa/X9/s1 分支的本端等价路由）
    new CatalogEntry('书签', 'v://bookmarks', 'bookmarks'),
    // k6.u 8641 v://history → 历史页（fa()）
    new CatalogEntry('历史', 'v://history', 'history'),
    // z8/b0.Q "log" → s1(6) → log.html（本端 netLog）
    new CatalogEntry('网络日志', 'v://log', 'netLog'),
    // z8/b0.Q "offline" → s1(7) → save.html（本端 offlinePage）
    new CatalogEntry('离线页面', 'v://offline', 'offlinePage'),
    // z8/b0.Q "home" → V0()：回主页（动作，不入路由栈）
    new CatalogEntry('主页', 'v://home', ''),
    // z8/b0.Q "about" → s1(4) → about.html（本端 settingsAbout）
    new CatalogEntry('关于', 'v://about', 'settingsAbout')
];
// u9/d.g(context,1) 的 .tag.icon 是 CSS 手绘的**标签字形**：
//   .tag.icon 本体 = 7x7 方块，border-radius 1px 1px 1px 0，左/上 1px currentColor 描边；
//   ::before = 旋转 -45° 的折角三角，::after = 2x2 圆点挂孔（u9/d.java:213-215）。
// 6 项共用同一字形。此处用 Path 在 7x7 viewBox 内 1:1 复刻：右上缺角的标签轮廓 +
// 左上折角 + 挂孔圆点，描边 1px（currentColor）。
const TAG_GLYPH: string = 'M6 0 L0 0 L0 7 L7 7 L7 1 Z M0 0 L2 0 L0 2 Z M5 1.5 A1 1 0 1 0 5 1.51 Z';
export class CatalogPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.navPathStack = new NavPathStack();
        this.tabStore = TabStore.getInstance();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.slideOffset = '0';
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.slideOffset = '0';
    }
    private navPathStack: NavPathStack;
    private tabStore: TabStore;
    // 滑动返回（原版 x.a0(fragment, view, U2(), W2()) 给每个 Fragment 包的 d0 容器）
    private settingsEdgeBackTracker: SettingsEdgeBackTracker;
    // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
    @Local
    slideOffset: string;
    private bindAppBar(): void {
        AppBar.show({
            title: 'Uia',
            onBack: () => {
                this.navPathStack.pop();
            }
        }, this);
    }
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            NavDestination.create(() => {
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Column.create();
                    Column.width('100%');
                    Column.height('100%');
                }, Column);
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/CatalogPage.ets", line: 88, col: 9 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {};
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {});
                        }
                    }, { name: "AppBarSpacer" });
                }
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Scroll.create();
                    Scroll.width('100%');
                    Scroll.layoutWeight(1);
                    Scroll.align(Alignment.Top);
                }, Scroll);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Column.create();
                    Column.width('100%');
                }, Column);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    ForEach.create();
                    const forEachItemGenFunction = _item => {
                        const entry = _item;
                        this.CatalogRow.bind(this)(entry);
                    };
                    this.forEachUpdateFunction(elmtId, CATALOG_ENTRIES, forEachItemGenFunction, (entry: CatalogEntry) => entry.cmd, false, false);
                }, ForEach);
                ForEach.pop();
                Column.pop();
                Scroll.pop();
                Column.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/CatalogPage" });
            NavDestination.backgroundColor({ "id": 16777921, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            globalThis.Gesture.create(GesturePriority.Low);
            PanGesture.create({ fingers: 1, direction: PanDirection.Horizontal, distance: 44 });
            PanGesture.onActionStart((event: GestureEvent): void => {
                this.settingsEdgeBackTracker.onPanStart(event);
            });
            PanGesture.onActionUpdate((event: GestureEvent): void => {
                const progress: number = this.settingsEdgeBackTracker.onPanUpdate(event);
                if (progress >= 0) {
                    this.slideOffset = `${progress * this.settingsEdgeBackTracker.width()}`;
                }
            });
            PanGesture.onActionEnd((event: GestureEvent): void => {
                const commit: boolean = this.settingsEdgeBackTracker.onPanEnd(event);
                if (commit) {
                    this.navPathStack.pop();
                    return;
                }
                // 未提交：按 b0/d 的结算时长与五次方曲线回弹
                const duration: number = this.settingsEdgeBackTracker.settleDuration(false, event.velocityX);
                this.getUIContext().animateTo({ duration: duration, curve: VIEW_DRAG_CURVE }, () => {
                    this.slideOffset = '0';
                });
            });
            PanGesture.onActionCancel((): void => {
                const duration: number = this.settingsEdgeBackTracker.onPanCancel();
                this.getUIContext().animateTo({ duration: duration, curve: VIEW_DRAG_CURVE }, () => {
                    this.slideOffset = '0';
                });
            });
            PanGesture.pop();
            globalThis.Gesture.pop();
            NavDestination.hideTitleBar(true);
            NavDestination.translate({ x: this.slideOffset });
            NavDestination.customTransition((operation: NavigationOperation, isEnter: boolean): Array<NavDestinationTransition> | undefined => {
                return buildNavSlide(operation, isEnter, (value: string): void => {
                    this.slideOffset = value;
                });
            });
            NavDestination.onReady((ctx: NavDestinationContext) => {
                this.navPathStack = ctx.pathStack;
                this.bindAppBar();
            });
            NavDestination.onWillAppear(() => {
                this.bindAppBar();
            });
            NavDestination.onWillDisappear(() => {
                AppBar.maybeHide(this);
            });
        }, NavDestination);
        NavDestination.pop();
    }
    // 原版 u9/d.b(名称, href, "tag")，样式取 u9/d.g(context, 1)（i10==1 分支）：
    //   #content { text-align: left }
    //   .box     { display:block; padding: 20px 14px; border-bottom: 0 }
    //   .title   { padding-left: 28px; font-size: 15px; color: str4;
    //              white-space: nowrap; overflow: hidden; text-overflow: ellipsis }
    //   .tag.icon{ color: str6; position:absolute; margin-left:3px; margin-top:5px;
    //              width:7px; height:7px; border-radius:1px 1px 1px 0;
    //              border-left:solid 1px; border-top:solid 1px }
    // str4 = 夜间 #fafafa / 白天 #1b1b1b（正文），str6 = 夜间 #e9e9e9 / 白天 #313131（图标）。
    CatalogRow(entry: CatalogEntry, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.padding({ left: 14, right: 14, top: 20, bottom: 20 });
            Row.onClick(() => {
                this.onEntryTap(entry);
            });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 标签字形（.tag.icon）：margin-left 3dp、7x7dp 轮廓
            Path.create();
            // 标签字形（.tag.icon）：margin-left 3dp、7x7dp 轮廓
            Path.width(12);
            // 标签字形（.tag.icon）：margin-left 3dp、7x7dp 轮廓
            Path.height(12);
            // 标签字形（.tag.icon）：margin-left 3dp、7x7dp 轮廓
            Path.commands(TAG_GLYPH);
            // 标签字形（.tag.icon）：margin-left 3dp、7x7dp 轮廓
            Path.fill(Color.Transparent);
            // 标签字形（.tag.icon）：margin-left 3dp、7x7dp 轮廓
            Path.stroke({ "id": 16777895, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            // 标签字形（.tag.icon）：margin-left 3dp、7x7dp 轮廓
            Path.strokeWidth(1);
            // 标签字形（.tag.icon）：margin-left 3dp、7x7dp 轮廓
            Path.margin({ left: 3 });
        }, Path);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // .title：padding-left 28px 为绝对定位的图标让位
            Text.create(entry.label);
            // .title：padding-left 28px 为绝对定位的图标让位
            Text.fontSize(15);
            // .title：padding-left 28px 为绝对定位的图标让位
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            // .title：padding-left 28px 为绝对定位的图标让位
            Text.layoutWeight(1);
            // .title：padding-left 28px 为绝对定位的图标让位
            Text.maxLines(1);
            // .title：padding-left 28px 为绝对定位的图标让位
            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
            // .title：padding-left 28px 为绝对定位的图标让位
            Text.margin({ left: 14 });
        }, Text);
        // .title：padding-left 28px 为绝对定位的图标让位
        Text.pop();
        Row.pop();
    }
    // 原版 catalog.html 的 <a href="v://xxx"> 点击 → WebView 再次进入 k6.u() 分发。
    // 本页已位于 NavDestination 栈顶，等价做法是把当前页**替换**成目标页（避免多压一层
    // 目录页）；"回主页" 是动作而非页面，直接 gotoHome 后 pop。
    private onEntryTap(entry: CatalogEntry): void {
        if (entry.route === '') {
            // z8/b0.Q "home" → k6.V0()：回主页
            this.tabStore.gotoHome();
            this.navPathStack.pop();
            return;
        }
        this.navPathStack.replacePathByName(entry.route, '', true);
    }
    rerender() {
        this.updateDirtyElements();
    }
}
export function CatalogPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new CatalogPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/CatalogPage.ets", line: 206, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "CatalogPage" });
    }
}
(function () {
    if (typeof NavigationBuilderRegister === "function") {
        NavigationBuilderRegister("catalog", wrapBuilder(CatalogPageBuilder));
    }
})();
