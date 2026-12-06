if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { showViaConfirm } from "@normalized:N&&&entry/src/main/ets/components/ViaConfirmDialog&";
import { TOAST_SHORT } from "@normalized:N&&&entry/src/main/ets/common/ToastDuration&";
import pasteboard from "@ohos:pasteboard";
import type common from "@ohos:app.ability.common";
import type Want from "@ohos:app.ability.Want";
import i18n from "@ohos:i18n";
import { TabStore } from "@normalized:N&&&entry/src/main/ets/common/TabStore&";
import { UpdateChecker } from "@normalized:N&&&entry/src/main/ets/common/UpdateChecker&";
import { consumeSearchTarget, SearchTargetHost } from "@normalized:N&&&entry/src/main/ets/common/SettingsSearchLocator&";
import { AppBar, AppBarSpacer } from "@normalized:N&&&entry/src/main/ets/components/AppBar&";
import { buildNavSlide } from "@normalized:N&&&entry/src/main/ets/view/PageTransitions&";
import { SettingsEdgeBackTracker } from "@normalized:N&&&entry/src/main/ets/common/SettingsEdgeBack&";
import { VIEW_DRAG_CURVE } from "@normalized:N&&&entry/src/main/ets/common/SwipeBackGesture&";
const PRIVACY_POLICY_URL: string = 'https://agreement-drcn.hispace.dbankcloud.cn/index.html?lang=zh&agreementId=2088394613189516032';
const CONTACT_EMAIL: string = 'jihuanyu417@126.com';
export class SettingsAboutPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.tabStore = TabStore.getInstance();
        this.navPathStack = new NavPathStack();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.slideOffset = '0';
        this.scroller = new Scroller();
        this.hlX = 0;
        this.hlY = 0;
        this.hlW = 0;
        this.hlH = 0;
        this.hlAlpha = 0;
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.slideOffset = '0';
        this.hlX = 0;
        this.hlY = 0;
        this.hlW = 0;
        this.hlH = 0;
        this.hlAlpha = 0;
    }
    private tabStore: TabStore;
    private navPathStack: NavPathStack;
    private settingsEdgeBackTracker: SettingsEdgeBackTracker;
    // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
    @Local
    slideOffset: string;
    private bindAppBar(): void {
        AppBar.show({
            title: { "id": 16777222, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            onBack: () => {
                this.navPathStack.pop();
            }
        }, this);
    }
    private scroller: Scroller;
    // 搜索定位高亮（页级 overlay，SettingsSearchLocator 触发）
    @Local
    hlX: number;
    @Local
    hlY: number;
    @Local
    hlW: number;
    @Local
    hlH: number;
    @Local
    hlAlpha: number;
    // 原版 ValueAnimator：alpha 85→25→85→0 共 1800ms，四段各 450ms
    showHighlight(x: number, y: number, w: number, h: number): void {
        this.hlX = x;
        this.hlY = y;
        this.hlW = w;
        this.hlH = h;
        this.hlAlpha = 0.333;
        this.getUIContext().animateTo({ duration: 450, curve: Curve.Linear }, () => {
            this.hlAlpha = 0.098;
        });
        setTimeout(() => {
            this.getUIContext().animateTo({ duration: 450, curve: Curve.Linear }, () => {
                this.hlAlpha = 0.333;
            });
        }, 450);
        setTimeout(() => {
            this.getUIContext().animateTo({ duration: 450, curve: Curve.Linear }, () => {
                this.hlAlpha = 0;
            });
        }, 900);
        setTimeout(() => {
            this.hlAlpha = 0;
            this.hlH = 0;
        }, 1800);
    }
    // 原版 ItemDecoration 高亮：18dp 圆角矩形，颜色随主题亮暗（base/dark 双色资源）
    HlBox(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.hlH > 0) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Rect.create();
                        Rect.width(this.hlW);
                        Rect.height(this.hlH);
                        Rect.radius(18);
                        Rect.fill({ "id": 16777925, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Rect.opacity(this.hlAlpha);
                        Rect.position({ x: this.hlX, y: this.hlY });
                    }, Rect);
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
    }
    private consumeTarget(params: string): void {
        const host = new SearchTargetHost(this.scroller, (x: number, y: number, w: number, h: number): void => {
            this.showHighlight(x, y, w, h);
        });
        consumeSearchTarget(this.getUIContext(), params, host);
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
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsAboutPage.ets", line: 93, col: 9 });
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
                    Scroll.create(this.scroller);
                    Scroll.width('100%');
                    Scroll.layoutWeight(1);
                    Scroll.align(Alignment.Top);
                    Scroll.id('searchScroll');
                }, Scroll);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Column.create();
                    Column.width('100%');
                }, Column);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    // 原版 ib/e.d() + hb/d.X1：头部 = 应用图标(60dp, drawable cy) + Uia(16sp 加粗,
                    // dimen a8, attr ac 色) + 版本号(14sp, dimen a_, attr ac 色, condensed)；
                    // 版本点击 → g6.n.m 弹窗(标题=版本号, 内容=slogan, 确定按钮)；
                    // 图标点击 → 检查更新(n0)，图标长按 → SHOW_DEV_UI(安卓专属, 不移植)
                    Column.create({ space: 0 });
                    // 原版 ib/e.d() + hb/d.X1：头部 = 应用图标(60dp, drawable cy) + Uia(16sp 加粗,
                    // dimen a8, attr ac 色) + 版本号(14sp, dimen a_, attr ac 色, condensed)；
                    // 版本点击 → g6.n.m 弹窗(标题=版本号, 内容=slogan, 确定按钮)；
                    // 图标点击 → 检查更新(n0)，图标长按 → SHOW_DEV_UI(安卓专属, 不移植)
                    Column.width('100%');
                    // 原版 ib/e.d() + hb/d.X1：头部 = 应用图标(60dp, drawable cy) + Uia(16sp 加粗,
                    // dimen a8, attr ac 色) + 版本号(14sp, dimen a_, attr ac 色, condensed)；
                    // 版本点击 → g6.n.m 弹窗(标题=版本号, 内容=slogan, 确定按钮)；
                    // 图标点击 → 检查更新(n0)，图标长按 → SHOW_DEV_UI(安卓专属, 不移植)
                    Column.alignItems(HorizontalAlign.Center);
                    // 原版 ib/e.d() + hb/d.X1：头部 = 应用图标(60dp, drawable cy) + Uia(16sp 加粗,
                    // dimen a8, attr ac 色) + 版本号(14sp, dimen a_, attr ac 色, condensed)；
                    // 版本点击 → g6.n.m 弹窗(标题=版本号, 内容=slogan, 确定按钮)；
                    // 图标点击 → 检查更新(n0)，图标长按 → SHOW_DEV_UI(安卓专属, 不移植)
                    Column.padding({ top: 24, bottom: 24 });
                }, Column);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Stack.create();
                    Stack.width(60);
                    Stack.height(60);
                    Stack.margin({ bottom: 12 });
                    Stack.onClick(() => {
                        this.checkUpdate();
                    });
                }, Stack);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Image.create({ "id": 16777217, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Image.width(60);
                    Image.height(60);
                    Image.objectFit(ImageFit.Cover);
                }, Image);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Image.create({ "id": 16777218, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Image.width(60);
                    Image.height(60);
                    Image.objectFit(ImageFit.Cover);
                }, Image);
                Stack.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Text.create('Uia');
                    Text.fontSize(16);
                    Text.fontWeight(FontWeight.Bold);
                    Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.maxLines(1);
                }, Text);
                Text.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Text.create('7.4.0');
                    Text.fontSize(14);
                    Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.margin({ top: 2 });
                    Text.onClick(() => {
                        showViaConfirm(this.getUIContext(), {
                            title: '7.4.0',
                            message: this.sloganText(),
                            confirm: {
                                value: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                action: () => {
                                }
                            }
                        });
                    });
                }, Text);
                Text.pop();
                // 原版 ib/e.d() + hb/d.X1：头部 = 应用图标(60dp, drawable cy) + Uia(16sp 加粗,
                // dimen a8, attr ac 色) + 版本号(14sp, dimen a_, attr ac 色, condensed)；
                // 版本点击 → g6.n.m 弹窗(标题=版本号, 内容=slogan, 确定按钮)；
                // 图标点击 → 检查更新(n0)，图标长按 → SHOW_DEV_UI(安卓专属, 不移植)
                Column.pop();
                this.AboutRow.bind(this)('检查更新', () => {
                    this.checkUpdate();
                }, 'ssi_d_12');
                this.AboutValueRow.bind(this)('QQ 群组', '1137069520', 'ssi_d_6');
                this.AboutRow.bind(this)('通过邮件联系我', () => {
                    this.copyEmail();
                }, 'ssi_d_13');
                this.AboutRow.bind(this)('隐私政策', () => {
                    this.openLink(PRIVACY_POLICY_URL);
                }, 'ssi_d_3');
                this.AboutRow.bind(this)('开源许可协议', () => {
                    this.navPathStack.pushPathByName('licensePage', '', true);
                }, 'ssi_d_1');
                this.AboutValueRow.bind(this)('备案号', '无');
                Column.pop();
                Scroll.pop();
                Column.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/SettingsAboutPage" });
            NavDestination.backgroundColor(AppSettings.getInstance().isShowSettingsBackground()
                ? Color.Transparent : { "id": 16777921, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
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
            NavDestination.id('searchRoot');
            NavDestination.overlay({ builder: () => {
                    this.HlBox.call(this);
                } }, { align: Alignment.TopStart });
            NavDestination.translate({ x: this.slideOffset });
            NavDestination.customTransition((operation: NavigationOperation, isEnter: boolean): Array<NavDestinationTransition> | undefined => {
                return buildNavSlide(operation, isEnter, (value: string): void => {
                    this.slideOffset = value;
                });
            });
            NavDestination.onReady((ctx: NavDestinationContext) => {
                this.navPathStack = ctx.pathStack;
                this.consumeTarget(typeof ctx.pathInfo.param === 'string' ? ctx.pathInfo.param : '');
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
    // 原版 z8/f.c()：CN 地区（Locale country）显示中文 slogan，否则 Less is more.
    private sloganText(): string {
        if (i18n.System.getSystemRegion().toUpperCase() === 'CN') {
            return '莫忧世事兼身事，须著人间比梦间。';
        }
        return 'Less is more.';
    }
    AboutRow(label: string, action: () => void, searchId: string = '', parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(label);
            Text.fontSize(15);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.width('100%');
            Text.padding({ left: 16, right: 16, top: 13, bottom: 13 });
            Text.onClick(() => {
                action();
            });
        }, Text);
        Text.pop();
    }
    AboutValueRow(label: string, value: string, searchId: string = '', parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.padding({ left: 16, right: 16, top: 13, bottom: 13 });
            Column.alignItems(HorizontalAlign.Start);
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(label);
            Text.fontSize(15);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(value);
            Text.fontSize(13);
            Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.margin({ top: 2 });
        }, Text);
        Text.pop();
        Column.pop();
    }
    private openLink(url: string): void {
        this.tabStore.navigate(url);
        this.navPathStack.pop();
    }
    // 原版 hb/d case 13（z8/f1.g）：通过邮件联系我 → 拉起邮件应用写信；
    // 鸿蒙无邮件应用时回退为复制邮箱并提示
    private copyEmail(): void {
        const context = this.getUIContext().getHostContext() as common.UIAbilityContext;
        const want: Want = {
            action: 'ohos.want.action.sendData',
            uri: `mailto:${CONTACT_EMAIL}`,
            type: 'text/plain'
        };
        context.startAbility(want).catch(() => {
            const data = pasteboard.createData('text/plain', CONTACT_EMAIL);
            pasteboard.getSystemPasteboard().setData(data).then(() => {
                this.getUIContext().getPromptAction().showToast({ message: { "id": 16777395, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: TOAST_SHORT });
            }).catch(() => {
                console.error('copy email failed');
            });
        });
    }
    // 原版关于页「检查更新」：y8/h.k() 拉取配置 → y8/h.h() 流程；
    // 豁免项11：检查更新直接拉起华为应用市场本应用详情页——
    // 市场内自会显示是否有新版本并提供更新入口，本地不再连原版服务器比对版本 JSON。
    private checkUpdate(): void {
        const context = this.getUIContext().getHostContext() as common.UIAbilityContext;
        UpdateChecker.openAppGalleryDetail(context);
    }
    rerender() {
        this.updateDirtyElements();
    }
}
export function SettingsAboutPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new SettingsAboutPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsAboutPage.ets", line: 298, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "SettingsAboutPage" });
    }
}
(function () {
    if (typeof NavigationBuilderRegister === "function") {
        NavigationBuilderRegister("settingsAbout", wrapBuilder(SettingsAboutPageBuilder));
    }
})();
