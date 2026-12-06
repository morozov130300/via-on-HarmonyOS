if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import type common from "@ohos:app.ability.common";
import type Want from "@ohos:app.ability.Want";
import { buildNavSlide } from "@normalized:N&&&entry/src/main/ets/view/PageTransitions&";
import { SettingsEdgeBackTracker } from "@normalized:N&&&entry/src/main/ets/common/SettingsEdgeBack&";
import { VIEW_DRAG_CURVE } from "@normalized:N&&&entry/src/main/ets/common/SwipeBackGesture&";
interface LicenseEntry {
    name: string;
    license: string;
    url: string;
}
// 原版 hb/j4.java:21-41 共 21 项：名称带作者后缀，VasDolly=BSD 3-Clause，
// Viewer.js / translate=MIT，其余 Apache License 2.0；每行点击 z8.b0.P 跳 GitHub URL。
const LICENSES: LicenseEntry[] = [
    { name: 'AndroidX - AndroidX', license: 'Apache License 2.0', url: 'https://github.com/androidx/androidx' },
    { name: 'Dagger - Google', license: 'Apache License 2.0', url: 'https://github.com/google/dagger' },
    { name: 'RxJava - ReactiveX', license: 'Apache License 2.0', url: 'https://github.com/ReactiveX/RxJava' },
    { name: 'RxAndroid - ReactiveX', license: 'Apache License 2.0', url: 'https://github.com/ReactiveX/RxAndroid' },
    { name: 'AutoDispose - Uber', license: 'Apache License 2.0', url: 'https://github.com/uber/AutoDispose' },
    { name: 'OkHttp - Square', license: 'Apache License 2.0', url: 'https://github.com/square/okhttp' },
    { name: 'LeakCanary - Square', license: 'Apache License 2.0', url: 'https://github.com/square/leakcanary/' },
    { name: 'AndResGuard - shwenzhang', license: 'Apache License 2.0', url: 'https://github.com/shwenzhang/AndResGuard' },
    { name: 'VasDolly - Tencent', license: 'BSD 3-Clause License', url: 'https://github.com/Tencent/VasDolly' },
    { name: 'Timber - Jake Wharton', license: 'Apache License 2.0', url: 'https://github.com/JakeWharton/timber' },
    { name: 'TinyPinyin - promeG', license: 'Apache License 2.0', url: 'https://github.com/promeG/TinyPinyin' },
    { name: 'ZXing - ZXing', license: 'Apache License 2.0', url: 'https://github.com/zxing/zxing' },
    { name: '@ohos/zxing - OpenHarmony TPC', license: 'Apache License 2.0', url: 'https://gitcode.com/openharmony-tpc/zxing' },
    { name: 'okhttp-digest - rburgst', license: 'Apache License 2.0', url: 'https://github.com/rburgst/okhttp-digest' },
    { name: 'sardine-android - The Grizzly Labs', license: 'Apache License 2.0', url: 'https://github.com/thegrizzlylabs/sardine-android' },
    { name: 'AutoUnfold - AirBashX', license: 'Apache License 2.0', url: 'https://github.com/AirBashX/UserScript' },
    { name: 'readability - mozilla', license: 'Apache License 2.0', url: 'https://github.com/mozilla/readability' },
    { name: 'drag-select-recyclerview - afollestad', license: 'Apache License 2.0', url: 'https://github.com/afollestad/drag-select-recyclerview' },
    { name: 'Viewer.js - Chen Fengyuan', license: 'MIT License', url: 'https://github.com/fengyuanchen/viewerjs' },
    { name: 'translate - xnx3', license: 'MIT License', url: 'https://github.com/xnx3/translate' },
    { name: 'okhttp-eventsource - LaunchDarkly', license: 'Apache License 2.0', url: 'https://github.com/launchdarkly/okhttp-eventsource' },
    { name: 'Markwon - Dimitry', license: 'Apache License 2.0', url: 'https://github.com/noties/Markwon' }
];
export class LicensePage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.navPathStack = new NavPathStack();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.slideOffset = '0';
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.slideOffset = '0';
    }
    private navPathStack: NavPathStack;
    // 滑动返回（原版 x.a0(fragment, view, U2(), W2()) 给每个 Fragment 包的 d0 容器）
    private settingsEdgeBackTracker: SettingsEdgeBackTracker;
    // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
    @Local
    slideOffset: string;
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            NavDestination.create(() => {
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Scroll.create();
                    Scroll.width('100%');
                    Scroll.height('100%');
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
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            Row.create();
                            Row.width('100%');
                            Row.padding({ left: 16, right: 16, top: 13, bottom: 13 });
                            Row.alignItems(VerticalAlign.Center);
                            Row.onClick(() => {
                                // 原版 z8/b0.P：点击每行打开对应开源项目 URL（工程内既有 Want 写法）
                                const context = this.getUIContext().getHostContext() as common.UIAbilityContext;
                                const want: Want = {
                                    action: 'ohos.want.action.viewData',
                                    entities: ['entity.system.browsable'],
                                    uri: entry.url
                                };
                                context.startAbility(want).catch(() => { });
                            });
                        }, Row);
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            Text.create(entry.name);
                            Text.fontSize(15);
                            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                            Text.maxLines(1);
                            Text.layoutWeight(1);
                        }, Text);
                        Text.pop();
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            Text.create(entry.license);
                            Text.fontSize(13);
                            Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                            Text.maxLines(1);
                        }, Text);
                        Text.pop();
                        Row.pop();
                    };
                    this.forEachUpdateFunction(elmtId, LICENSES, forEachItemGenFunction, (entry: LicenseEntry) => entry.name, false, false);
                }, ForEach);
                ForEach.pop();
                Column.pop();
                Scroll.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/LicensePage" });
            NavDestination.backgroundColor({ "id": 16777921, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            NavDestination.hideTitleBar(true);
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
            NavDestination.translate({ x: this.slideOffset });
            NavDestination.customTransition((operation: NavigationOperation, isEnter: boolean): Array<NavDestinationTransition> | undefined => {
                return buildNavSlide(operation, isEnter, (value: string): void => {
                    this.slideOffset = value;
                });
            });
            NavDestination.onReady((ctx: NavDestinationContext) => {
                this.navPathStack = ctx.pathStack;
            });
            NavDestination.title({ "id": 16777496, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        }, NavDestination);
        NavDestination.pop();
    }
    rerender() {
        this.updateDirtyElements();
    }
}
export function LicensePageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new LicensePage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/LicensePage.ets", line: 133, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "LicensePage" });
    }
}
(function () {
    if (typeof NavigationBuilderRegister === "function") {
        NavigationBuilderRegister("licensePage", wrapBuilder(LicensePageBuilder));
    }
})();
