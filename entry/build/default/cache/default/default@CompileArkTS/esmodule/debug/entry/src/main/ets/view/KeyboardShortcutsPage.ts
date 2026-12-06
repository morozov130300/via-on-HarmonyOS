if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { AppBar, AppBarSpacer } from "@normalized:N&&&entry/src/main/ets/components/AppBar&";
import { buildNavSlide } from "@normalized:N&&&entry/src/main/ets/view/PageTransitions&";
import { SettingsEdgeBackTracker } from "@normalized:N&&&entry/src/main/ets/common/SettingsEdgeBack&";
import { VIEW_DRAG_CURVE } from "@normalized:N&&&entry/src/main/ets/common/SwipeBackGesture&";
// 原版 ra/i.java：键盘快捷键静态列表页（14 项，无交互）
// 行布局 r/f/a3.xml：横向居中、padH 16dp、padV 12dp、ripple 背景；
// 按键列加粗 14sp accent，说明列 14sp accent 右对齐
class ShortcutItem {
    key: string;
    desc: string;
    constructor(key: string, desc: string) {
        this.key = key;
        this.desc = desc;
    }
}
export class KeyboardShortcutsPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.navPathStack = new NavPathStack();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.slideOffset = '0';
        this.items = [
            new ShortcutItem('Ctrl + t', '新建标签'),
            new ShortcutItem('Ctrl + Tab', '下一个标签'),
            new ShortcutItem('Ctrl + Shift + Tab', '上一个标签'),
            new ShortcutItem('Alt + ←', '网页后退'),
            new ShortcutItem('Alt + →', '网页前进'),
            new ShortcutItem('Ctrl + w', '关闭标签'),
            new ShortcutItem('Alt + f', '菜单'),
            new ShortcutItem('Ctrl + Shift + b', '书签'),
            new ShortcutItem('Ctrl + h', '历史'),
            new ShortcutItem('Ctrl + f', '页内查找'),
            new ShortcutItem('Ctrl + l', '输入网址'),
            new ShortcutItem('F5 / Ctrl + r', '刷新网页'),
            new ShortcutItem('Ctrl + u', '源码'),
            new ShortcutItem('Ctrl + d', '添加书签')
        ];
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.slideOffset = '0';
    }
    private navPathStack: NavPathStack;
    private settingsEdgeBackTracker: SettingsEdgeBackTracker;
    // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
    @Local
    slideOffset: string;
    // 原版 ra/i.X1 列表顺序与文案（x7.u.O/F9/E9/A9/B9/z9/p3/j/H/F/D9/M9/e0/c）
    private items: ShortcutItem[];
    private bindAppBar(): void {
        AppBar.show({
            title: { "id": 16777618, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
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
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/KeyboardShortcutsPage.ets", line: 55, col: 9 });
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
                        const item = _item;
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            Row.create();
                            Row.width('100%');
                            Row.alignItems(VerticalAlign.Center);
                            Row.padding({ left: 16, right: 16, top: 12, bottom: 12 });
                        }, Row);
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            Text.create(item.key);
                            Text.fontSize(14);
                            Text.fontWeight(FontWeight.Bold);
                            Text.fontColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                            Text.maxLines(1);
                        }, Text);
                        Text.pop();
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            Text.create(item.desc);
                            Text.fontSize(14);
                            Text.fontColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                            Text.maxLines(1);
                            Text.layoutWeight(1);
                            Text.textAlign(TextAlign.End);
                        }, Text);
                        Text.pop();
                        Row.pop();
                    };
                    this.forEachUpdateFunction(elmtId, this.items, forEachItemGenFunction, (item: ShortcutItem) => item.key, false, false);
                }, ForEach);
                ForEach.pop();
                Column.pop();
                Scroll.pop();
                Column.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/KeyboardShortcutsPage" });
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
            NavDestination.onShown(() => {
                this.bindAppBar();
            });
            NavDestination.onWillDisappear(() => {
                AppBar.maybeHide(this);
            });
        }, NavDestination);
        NavDestination.pop();
    }
    rerender() {
        this.updateDirtyElements();
    }
}
export function KeyboardShortcutsPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new KeyboardShortcutsPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/KeyboardShortcutsPage.ets", line: 143, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "KeyboardShortcutsPage" });
    }
}
(function () {
    if (typeof NavigationBuilderRegister === "function") {
        NavigationBuilderRegister("keyboardShortcuts", wrapBuilder(KeyboardShortcutsPageBuilder));
    }
})();
