if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { consumeSearchTarget, SearchTargetHost } from "@normalized:N&&&entry/src/main/ets/common/SettingsSearchLocator&";
import { TOAST_SHORT } from "@normalized:N&&&entry/src/main/ets/common/ToastDuration&";
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { buildNavSlide } from "@normalized:N&&&entry/src/main/ets/view/PageTransitions&";
import { SettingsEdgeBackTracker } from "@normalized:N&&&entry/src/main/ets/common/SettingsEdgeBack&";
import { VIEW_DRAG_CURVE } from "@normalized:N&&&entry/src/main/ets/common/SwipeBackGesture&";
import { SITE_MODE_DEFAULT, SITE_MODE_ON, SITE_MODE_OFF, SITE_PERM_ASK } from "@normalized:N&&&entry/src/main/ets/common/Types&";
import type { SiteSetting } from "@normalized:N&&&entry/src/main/ets/common/Types&";
import { dialogTransition } from "@normalized:N&&&entry/src/main/ets/common/Transitions&";
import { SettingCheckControl, SettingCheckRow, SettingNavRow } from "@normalized:N&&&entry/src/main/ets/components/SettingRows&";
import { AppBar, AppBarSpacer } from "@normalized:N&&&entry/src/main/ets/components/AppBar&";
import { UiaIcon } from "@normalized:N&&&entry/src/main/ets/components/UiaIcon&";
import type { BusinessError } from "@ohos:base";
import { ZoomSlider } from "@normalized:N&&&entry/src/main/ets/components/ZoomSlider&";
import { computeDialogWidthVp } from "@normalized:N&&&entry/src/main/ets/components/UiaDialogCard&";
import { ViaListDialog } from "@normalized:N&&&entry/src/main/ets/components/ViaListDialog&";
import { hostOf } from "@normalized:N&&&entry/src/main/ets/common/SearchEngines&";
// 原版 z8/f.c() zh：字体缩放预览诗
const FONT_ZOOM_PREVIEW: string = '莫忧世事兼身事，须著人间比梦间。';
// 网站设定子页（原版 jb 包 1:1）：
// SiteAllPage = hb/w6 所有网站；FontSizePage = jb/k5 字体大小；
// PermissionPage = jb/e0(f3/j2/t/u2/q3/z5/c1) 权限类八种；
// CookiesSettingPage = jb/i0；PopupSettingPage = jb/u3；AdBlockExceptionPage = jb/i
// 原版 w6.n3/m3、q3.k3 输入归一化：含 "://" 时截取 host（i6/i0.e），再 ba/c.f（trim + 小写）
function normalizeHostInput(input: string): string {
    let text = input.trim();
    if (text.indexOf('://') >= 0) {
        text = hostOf(text);
    }
    return text.trim().toLowerCase();
}
export class SiteAllPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.settings = AppSettings.getInstance();
        this.navPathStack = new NavPathStack();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.slideOffset = '0';
        this.addDialogId = -1;
        this.addHostInput = '';
        this.renameDialogId = -1;
        this.renameFrom = '';
        this.renameInput = '';
        this.scroller = new Scroller();
        this.hlX = 0;
        this.hlY = 0;
        this.hlW = 0;
        this.hlH = 0;
        this.hlAlpha = 0;
        this.menuTitle = '';
        this.menuItems = [];
        this.menuOnSelect = (index: number) => { };
        this.menuDialogId = -1;
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.slideOffset = '0';
        this.addDialogId = -1;
        this.addHostInput = '';
        this.renameDialogId = -1;
        this.renameFrom = '';
        this.renameInput = '';
        this.hlX = 0;
        this.hlY = 0;
        this.hlW = 0;
        this.hlH = 0;
        this.hlAlpha = 0;
        this.menuTitle = '';
        this.menuItems = [];
    }
    private settings: AppSettings;
    private navPathStack: NavPathStack;
    private settingsEdgeBackTracker: SettingsEdgeBackTracker;
    // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
    @Local
    slideOffset: string;
    // w6.n3：新建输入弹窗
    @Local
    addDialogId: number;
    @Local
    addHostInput: string;
    // w6.q3：重命名弹窗
    @Local
    renameDialogId: number;
    @Local
    renameFrom: string;
    @Local
    renameInput: string;
    private bindAppBar(): void {
        AppBar.show({
            title: { "id": 16777289, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            rightText: { "id": 16777476, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            onBack: () => {
                this.navPathStack.pop();
            },
            onRight: () => {
                this.openAddDialog();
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
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSubPages.ets", line: 121, col: 9 });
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
                    If.create();
                    if (this.settings.siteSettings.length === 0) {
                        this.ifElseBranchUpdateFunction(0, () => {
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Column.create();
                                Column.width('100%');
                                Column.layoutWeight(1);
                                Column.justifyContent(FlexAlign.Center);
                            }, Column);
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Text.create('¯\\_(ツ)_/¯');
                                Text.fontSize(20);
                                Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                            }, Text);
                            Text.pop();
                            Column.pop();
                        });
                    }
                    else {
                        this.ifElseBranchUpdateFunction(1, () => {
                            if (!If.canRetake('searchScroll')) {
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
                                    // w6.r3：k8.p 域名序纯域名列表，点击进 jb/u4，长按 [编辑, 删除]
                                    ForEach.create();
                                    const forEachItemGenFunction = _item => {
                                        const host = _item;
                                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                                            Text.create(host);
                                            Text.fontSize(15);
                                            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                            Text.maxLines(1);
                                            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                                            Text.width('100%');
                                            Text.padding({ left: 16, right: 16, top: 14, bottom: 14 });
                                            Text.onClick(() => {
                                                this.openSite(host);
                                            });
                                            globalThis.Gesture.create(GesturePriority.Low);
                                            LongPressGesture.create();
                                            LongPressGesture.onAction(() => {
                                                this.showSiteMenu(host);
                                            });
                                            LongPressGesture.pop();
                                            globalThis.Gesture.pop();
                                        }, Text);
                                        Text.pop();
                                    };
                                    this.forEachUpdateFunction(elmtId, this.settings.sortedSiteHosts(), forEachItemGenFunction, (host: string) => host, false, false);
                                }, ForEach);
                                // w6.r3：k8.p 域名序纯域名列表，点击进 jb/u4，长按 [编辑, 删除]
                                ForEach.pop();
                                Column.pop();
                                Scroll.pop();
                            }
                        });
                    }
                }, If);
                If.pop();
                Column.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/SiteSubPages" });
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
    // w6.s3：带 result 监听跳转 jb/u4（domain）
    private openSite(host: string): void {
        this.navPathStack.pushPathByName('siteDetail', host, true);
    }
    // w6.t3：长按菜单 [D 编辑, x 删除]（原版 w5.k.F 标题为 host 的纯文本列表）
    private showSiteMenu(host: string): void {
        this.menuTitle = host;
        this.menuItems = [{ "id": 16777393, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777355, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
        this.menuOnSelect = (index: number): void => {
            this.closeMenuDialog();
            if (index === 0) {
                this.openRenameDialog(host);
            }
            else {
                this.settings.removeSiteSetting(host);
            }
        };
        this.openMenuDialog();
    }
    // ---- 原版 w5.k 列表弹窗共享状态（本页仅一处菜单，单实例即可）----
    @Local
    menuTitle: ResourceStr;
    @Local
    menuItems: ResourceStr[];
    private menuOnSelect: (index: number) => void;
    private menuDialogId: number;
    private openMenuDialog(): void {
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.MenuDialog();
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: true,
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.menuDialogId = dialogId;
        }).catch((error: BusinessError) => {
            console.error(`open site menu dialog failed: ${error.message}`);
        });
    }
    MenuDialog(parent = null) {
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new ViaListDialog(this, {
                        title: this.menuTitle,
                        items: this.menuItems,
                        onSelect: (index: number): void => {
                            this.menuOnSelect(index);
                        }
                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSubPages.ets", line: 266, col: 5 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            title: this.menuTitle,
                            items: this.menuItems,
                            onSelect: (index: number): void => {
                                this.menuOnSelect(index);
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        title: this.menuTitle,
                        items: this.menuItems
                    });
                }
            }, { name: "ViaListDialog" });
        }
    }
    private closeMenuDialog(): void {
        if (this.menuDialogId < 0) {
            return;
        }
        this.getUIContext().getPromptAction().closeCustomDialog(this.menuDialogId);
        this.menuDialogId = -1;
    }
    // w6.n3：w5.k.l().d0(ac 新建).u(false).i('', 'www.example.com', 1).V(ok).N(cancel)
    private openAddDialog(): void {
        this.addHostInput = '';
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.AddHostDialog('新建');
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: true,
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.addDialogId = dialogId;
        }).catch((error: BusinessError) => {
            console.error(`open add site dialog failed: ${error.message}`);
        });
    }
    // w6.q3：w5.k.l().d0(D 编辑).u(false).i(现值, 'www.example.com', 1).V(k3).N(cancel)
    private openRenameDialog(host: string): void {
        this.renameFrom = host;
        this.renameInput = host;
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.RenameHostDialog();
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: true,
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.renameDialogId = dialogId;
        }).catch((error: BusinessError) => {
            console.error(`open rename site dialog failed: ${error.message}`);
        });
    }
    HostInputRow(placeholder: string, input: string, onChange: (value: string) => void, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // w5.k.g type1 单行输入：margin start16/top8/bottom12，底边线
            Row.create();
            // w5.k.g type1 单行输入：margin start16/top8/bottom12，底边线
            Row.width('100%');
            // w5.k.g type1 单行输入：margin start16/top8/bottom12，底边线
            Row.margin({ left: 16, right: 12, top: 8, bottom: 12 });
            // w5.k.g type1 单行输入：margin start16/top8/bottom12，底边线
            Row.border({ width: { bottom: 1 }, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            TextInput.create({ placeholder: placeholder, text: input });
            TextInput.fontSize(14);
            TextInput.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.placeholderColor({ "id": 16777890, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.placeholderFont({ size: 14 });
            TextInput.backgroundColor(Color.Transparent);
            TextInput.padding({ left: 0, right: 0 });
            TextInput.height(40);
            TextInput.layoutWeight(1);
            TextInput.onChange((value: string) => {
                onChange(value);
            });
        }, TextInput);
        // w5.k.g type1 单行输入：margin start16/top8/bottom12，底边线
        Row.pop();
    }
    DialogActions(onCancel: () => void, onOk: () => void, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.margin({ left: 16, right: 16 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Blank.create();
        }, Blank);
        Blank.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                onCancel();
            });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                onOk();
            });
        }, Text);
        Text.pop();
        Row.pop();
    }
    AddHostDialog(title: string, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.padding({ top: 12, bottom: 12 });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(title);
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.width('100%');
            Text.padding({ top: 8, bottom: 8 });
            Text.margin({ left: 16, right: 16, bottom: 6 });
        }, Text);
        Text.pop();
        this.HostInputRow.bind(this)('www.example.com', this.addHostInput, (value: string) => {
            this.addHostInput = value;
        });
        this.DialogActions.bind(this)(() => {
            this.closeAddDialog();
        }, () => {
            // w6.m3：归一化后直接进 jb/u4（空输入不动作）
            const host = normalizeHostInput(this.addHostInput);
            if (host === '') {
                return;
            }
            this.closeAddDialog();
            this.openSite(host);
        });
        Column.pop();
    }
    private closeAddDialog(): void {
        if (this.addDialogId < 0) {
            return;
        }
        this.getUIContext().getPromptAction().closeCustomDialog(this.addDialogId);
        this.addDialogId = -1;
    }
    RenameHostDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.padding({ top: 12, bottom: 12 });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777393, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.width('100%');
            Text.padding({ top: 8, bottom: 8 });
            Text.margin({ left: 16, right: 16, bottom: 6 });
        }, Text);
        Text.pop();
        this.HostInputRow.bind(this)('www.example.com', this.renameInput, (value: string) => {
            this.renameInput = value;
        });
        this.DialogActions.bind(this)(() => {
            this.closeRenameDialog();
        }, () => {
            // w6.k3：空/同名不动作；重名 toast Kc「%1$s 的网站设定已存在。」
            const host = normalizeHostInput(this.renameInput);
            if (host === '' || host === this.renameFrom) {
                return;
            }
            const renamed = this.settings.renameSiteSetting(this.renameFrom, host);
            this.closeRenameDialog();
            if (!renamed) {
                this.getUIContext().getPromptAction().showToast({
                    message: `${host} 的网站设定已存在。`,
                    duration: TOAST_SHORT
                });
            }
        });
        Column.pop();
    }
    private closeRenameDialog(): void {
        if (this.renameDialogId < 0) {
            return;
        }
        this.getUIContext().getPromptAction().closeCustomDialog(this.renameDialogId);
        this.renameDialogId = -1;
    }
    rerender() {
        this.updateDirtyElements();
    }
}
export class FontSizePage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.settings = AppSettings.getInstance();
        this.navPathStack = new NavPathStack();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.slideOffset = '0';
        this.pageZoom = 100;
        this.addDialogId = -1;
        this.addHostInput = '';
        this.siteDialogId = -1;
        this.siteDialogHost = '';
        this.siteDialogZoom = 100;
        this.siteDialogEditing = false;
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
        this.pageZoom = 100;
        this.addDialogId = -1;
        this.addHostInput = '';
        this.siteDialogId = -1;
        this.siteDialogHost = '';
        this.siteDialogZoom = 100;
        this.siteDialogEditing = false;
        this.hlX = 0;
        this.hlY = 0;
        this.hlW = 0;
        this.hlH = 0;
        this.hlAlpha = 0;
    }
    private settings: AppSettings;
    private navPathStack: NavPathStack;
    private settingsEdgeBackTracker: SettingsEdgeBackTracker;
    // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
    @Local
    slideOffset: string;
    // ib.x 拖动实时值（z.a 实时改 % 值与预览字号），抬手提交（z.a onStopTrackingTouch → l5.s）
    @Local
    pageZoom: number;
    // r3() 添加例外输入弹窗
    @Local
    addDialogId: number;
    @Local
    addHostInput: string;
    // v3() 站点缩放滑条弹窗
    @Local
    siteDialogId: number;
    @Local
    siteDialogHost: string;
    @Local
    siteDialogZoom: number;
    @Local
    siteDialogEditing: boolean;
    aboutToAppear(): void {
        this.pageZoom = this.settings.textZoom;
    }
    private bindAppBar(): void {
        AppBar.show({
            title: { "id": 16777833, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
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
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSubPages.ets", line: 556, col: 9 });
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
                    Column.padding({ bottom: 20 });
                }, Column);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    // ib.a0 滑条行：pad 16/20，标题+值同行（14sp，值 fg_secondary minWidth32 居中），
                    // 全宽滑条（max 30、步进 5），预览诗（14sp×zoom/100、minHeight 36、maxLines 3）
                    Column.create();
                    // ib.a0 滑条行：pad 16/20，标题+值同行（14sp，值 fg_secondary minWidth32 居中），
                    // 全宽滑条（max 30、步进 5），预览诗（14sp×zoom/100、minHeight 36、maxLines 3）
                    Column.width('100%');
                    // ib.a0 滑条行：pad 16/20，标题+值同行（14sp，值 fg_secondary minWidth32 居中），
                    // 全宽滑条（max 30、步进 5），预览诗（14sp×zoom/100、minHeight 36、maxLines 3）
                    Column.padding({ left: 16, right: 16, top: 20, bottom: 20 });
                    // ib.a0 滑条行：pad 16/20，标题+值同行（14sp，值 fg_secondary minWidth32 居中），
                    // 全宽滑条（max 30、步进 5），预览诗（14sp×zoom/100、minHeight 36、maxLines 3）
                    Column.id('ssi_k5_1');
                }, Column);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Row.create();
                    Row.width('100%');
                }, Row);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Text.create({ "id": 16777833, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.fontSize(14);
                    Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.maxLines(1);
                    Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                    Text.layoutWeight(1);
                }, Text);
                Text.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Text.create(`${this.pageZoom}%`);
                    Text.fontSize(14);
                    Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.textAlign(TextAlign.Center);
                    Text.constraintSize({ minWidth: 32 });
                }, Text);
                Text.pop();
                Row.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    __Common__.create();
                    __Common__.width('100%');
                    __Common__.margin({ top: 4, bottom: 4 });
                }, __Common__);
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new ZoomSlider(this, {
                                zoom: this.pageZoom,
                                highlightZoom: -1,
                                onZoomChange: (zoom: number): void => {
                                    this.pageZoom = zoom;
                                    // 拖动中实时生效：@Trace textZoom 驱动各 TabWeb textZoomRatio 即时变化（不落盘）
                                    this.settings.textZoom = zoom;
                                },
                                onZoomEnd: (zoom: number): void => {
                                    this.pageZoom = zoom;
                                    // 松手持久化（拖动中已实时写入内存值）
                                    this.settings.setTextZoom(zoom);
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSubPages.ets", line: 576, col: 15 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    zoom: this.pageZoom,
                                    highlightZoom: -1,
                                    onZoomChange: (zoom: number): void => {
                                        this.pageZoom = zoom;
                                        // 拖动中实时生效：@Trace textZoom 驱动各 TabWeb textZoomRatio 即时变化（不落盘）
                                        this.settings.textZoom = zoom;
                                    },
                                    onZoomEnd: (zoom: number): void => {
                                        this.pageZoom = zoom;
                                        // 松手持久化（拖动中已实时写入内存值）
                                        this.settings.setTextZoom(zoom);
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                zoom: this.pageZoom,
                                highlightZoom: -1
                            });
                        }
                    }, { name: "ZoomSlider" });
                }
                __Common__.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Text.create(FONT_ZOOM_PREVIEW);
                    Text.fontSize(14 * this.pageZoom / 100);
                    Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.maxLines(3);
                    Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                    Text.constraintSize({ minHeight: 36 });
                    Text.width('100%');
                    Text.padding({ left: 16, right: 16 });
                    Text.margin({ top: 12 });
                }, Text);
                Text.pop();
                // ib.a0 滑条行：pad 16/20，标题+值同行（14sp，值 fg_secondary minWidth32 居中），
                // 全宽滑条（max 30、步进 5），预览诗（14sp×zoom/100、minHeight 36、maxLines 3）
                Column.pop();
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new 
                            // a6.n 强制缩放（a6.o：pad 16/20，右侧圆形复选框）
                            SettingCheckRow(this, {
                                rowLabel: { "id": 16777601, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_k5_3',
                                isChecked: this.settings.forceZoom,
                                onCheckRow: (isOn: boolean) => {
                                    this.settings.setForceZoom(isOn);
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSubPages.ets", line: 607, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777601, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'ssi_k5_3',
                                    isChecked: this.settings.forceZoom,
                                    onCheckRow: (isOn: boolean) => {
                                        this.settings.setForceZoom(isOn);
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777601, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_k5_3',
                                isChecked: this.settings.forceZoom
                            });
                        }
                    }, { name: "SettingCheckRow" });
                }
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    // a6.e 添加例外网站（a6.f：18dp 图标 + drawablePadding 18 + 14sp 文字，pad 16/20）
                    Row.create({ space: 18 });
                    // a6.e 添加例外网站（a6.f：18dp 图标 + drawablePadding 18 + 14sp 文字，pad 16/20）
                    Row.width('100%');
                    // a6.e 添加例外网站（a6.f：18dp 图标 + drawablePadding 18 + 14sp 文字，pad 16/20）
                    Row.padding({ left: 16, right: 16, top: 20, bottom: 20 });
                    // a6.e 添加例外网站（a6.f：18dp 图标 + drawablePadding 18 + 14sp 文字，pad 16/20）
                    Row.id('ssi_k5_2');
                    // a6.e 添加例外网站（a6.f：18dp 图标 + drawablePadding 18 + 14sp 文字，pad 16/20）
                    Row.onClick(() => {
                        this.openAddHostDialog();
                    });
                }, Row);
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new UiaIcon(this, { icon: { "id": 16777972, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 18, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSubPages.ets", line: 617, col: 15 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    icon: { "id": 16777972, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    iconSize: 18,
                                    iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                icon: { "id": 16777972, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 18, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                            });
                        }
                    }, { name: "UiaIcon" });
                }
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Text.create({ "id": 16777529, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.fontSize(14);
                    Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.maxLines(1);
                    Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                }, Text);
                Text.pop();
                // a6.e 添加例外网站（a6.f：18dp 图标 + drawablePadding 18 + 14sp 文字，pad 16/20）
                Row.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    If.create();
                    // a6.l 例外表头（a6.m：12sp 粗体 accent，padH16 T12 B4）+ a6.q 站点行（a6.r）
                    if (this.settings.siteFontZoomHosts().length > 0) {
                        this.ifElseBranchUpdateFunction(0, () => {
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Text.create({ "id": 16777577, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                Text.fontSize(12);
                                Text.fontWeight(FontWeight.Bold);
                                Text.fontColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                Text.width('100%');
                                Text.padding({ left: 16, right: 16, top: 12, bottom: 4 });
                            }, Text);
                            Text.pop();
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                ForEach.create();
                                const forEachItemGenFunction = _item => {
                                    const host = _item;
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        Column.create();
                                        Column.width('100%');
                                        Column.padding({ left: 16, right: 16, top: 20, bottom: 20 });
                                        Column.alignItems(HorizontalAlign.Start);
                                        Column.onClick(() => {
                                            this.openSiteZoomDialog(host, true);
                                        });
                                    }, Column);
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        Text.create(host);
                                        Text.fontSize(14);
                                        Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                        Text.maxLines(1);
                                        Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                                        Text.width('100%');
                                    }, Text);
                                    Text.pop();
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        Text.create(`${this.settings.getSiteFontZoom(host)}%`);
                                        Text.fontSize(12);
                                        Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                        Text.maxLines(3);
                                        Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                                        Text.width('100%');
                                    }, Text);
                                    Text.pop();
                                    Column.pop();
                                };
                                this.forEachUpdateFunction(elmtId, this.settings.siteFontZoomHosts(), forEachItemGenFunction, (host: string) => host, false, false);
                            }, ForEach);
                            ForEach.pop();
                        });
                    }
                    else {
                        this.ifElseBranchUpdateFunction(1, () => {
                        });
                    }
                }, If);
                If.pop();
                Column.pop();
                Scroll.pop();
                Column.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/SiteSubPages" });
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
    // 原版 k5.r3()：w5.k.l().e0(bc 添加例外网站).i("", "www.example.com", 1)
    // .V(ok, p3).N(cancel, null).f0()
    private openAddHostDialog(): void {
        this.addHostInput = '';
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.AddHostDialog();
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: true,
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.addDialogId = dialogId;
        }).catch((error: BusinessError) => {
            console.error(`open add host dialog failed: ${error.message}`);
        });
    }
    AddHostDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.padding({ top: 12, bottom: 12 });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777529, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.width('100%');
            Text.padding({ top: 8, bottom: 8 });
            Text.margin({ left: 16, right: 16, bottom: 6 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // w5.k.g type1 单行输入：margin start16/top8/bottom12，底边线
            Row.create();
            // w5.k.g type1 单行输入：margin start16/top8/bottom12，底边线
            Row.width('100%');
            // w5.k.g type1 单行输入：margin start16/top8/bottom12，底边线
            Row.margin({ left: 16, right: 12, top: 8, bottom: 12 });
            // w5.k.g type1 单行输入：margin start16/top8/bottom12，底边线
            Row.border({ width: { bottom: 1 }, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            TextInput.create({ placeholder: 'www.example.com', text: this.addHostInput });
            TextInput.fontSize(14);
            TextInput.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.placeholderColor({ "id": 16777890, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.placeholderFont({ size: 14 });
            TextInput.backgroundColor(Color.Transparent);
            TextInput.padding({ left: 0, right: 0 });
            TextInput.height(40);
            TextInput.layoutWeight(1);
            TextInput.onChange((value: string) => {
                this.addHostInput = value;
            });
        }, TextInput);
        // w5.k.g type1 单行输入：margin start16/top8/bottom12，底边线
        Row.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.margin({ left: 16, right: 16 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Blank.create();
        }, Blank);
        Blank.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                this.closeAddHostDialog();
            });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                // 原版 p3：输入为空不动作（g6.e.e 校验失败）
                const host = normalizeHostInput(this.addHostInput);
                if (host === '') {
                    return;
                }
                const zoom = this.settings.textZoom;
                this.closeAddHostDialog();
                // 原版 v3(ba.c.f(input), m() 全局缩放, false)
                this.openSiteZoomDialog(host, false, zoom);
            });
        }, Text);
        Text.pop();
        Row.pop();
        Column.pop();
    }
    private closeAddHostDialog(): void {
        if (this.addDialogId < 0) {
            return;
        }
        this.getUIContext().getPromptAction().closeCustomDialog(this.addDialogId);
        this.addDialogId = -1;
    }
    // 原版 k5.v3(host, zoom, editing)：预览诗（k3）+ w0 滑条（h3）+ 确定/取消 +（editing）删除
    private openSiteZoomDialog(host: string, editing: boolean, zoom?: number): void {
        this.siteDialogHost = host;
        this.siteDialogEditing = editing;
        const initial = zoom !== undefined ? zoom : this.settings.getSiteFontZoom(host);
        this.siteDialogZoom = initial > 0 ? initial : this.settings.textZoom;
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.SiteZoomDialog();
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: true,
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.siteDialogId = dialogId;
        }).catch((error: BusinessError) => {
            console.error(`open site zoom dialog failed: ${error.message}`);
        });
    }
    SiteZoomDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.padding({ top: 12, bottom: 12 });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // k5.k3 + class a：预览诗，固定高 76dp，14sp×zoom/100，居中
            Text.create(FONT_ZOOM_PREVIEW);
            // k5.k3 + class a：预览诗，固定高 76dp，14sp×zoom/100，居中
            Text.fontSize(14 * this.siteDialogZoom / 100);
            // k5.k3 + class a：预览诗，固定高 76dp，14sp×zoom/100，居中
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            // k5.k3 + class a：预览诗，固定高 76dp，14sp×zoom/100，居中
            Text.width('100%');
            // k5.k3 + class a：预览诗，固定高 76dp，14sp×zoom/100，居中
            Text.height(76);
            // k5.k3 + class a：预览诗，固定高 76dp，14sp×zoom/100，居中
            Text.textAlign(TextAlign.Center);
            // k5.k3 + class a：预览诗，固定高 76dp，14sp×zoom/100，居中
            Text.margin({ left: 12, right: 12, top: 16 });
        }, Text);
        // k5.k3 + class a：预览诗，固定高 76dp，14sp×zoom/100，居中
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            __Common__.create();
            __Common__.width('100%');
            __Common__.margin({ left: 16, right: 16, bottom: 16 });
        }, __Common__);
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new 
                    // k5.h3：max 30、progress=(zoom-50)/5、highlight=(全局-50)/5、步进 5
                    ZoomSlider(this, {
                        zoom: this.siteDialogZoom,
                        highlightZoom: this.settings.textZoom,
                        onZoomChange: (value: number): void => {
                            this.siteDialogZoom = value;
                        },
                        onZoomEnd: (value: number): void => {
                            this.siteDialogZoom = value;
                        }
                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSubPages.ets", line: 864, col: 7 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            zoom: this.siteDialogZoom,
                            highlightZoom: this.settings.textZoom,
                            onZoomChange: (value: number): void => {
                                this.siteDialogZoom = value;
                            },
                            onZoomEnd: (value: number): void => {
                                this.siteDialogZoom = value;
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        zoom: this.siteDialogZoom,
                        highlightZoom: this.settings.textZoom
                    });
                }
            }, { name: "ZoomSlider" });
        }
        __Common__.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.margin({ left: 16, right: 16 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.siteDialogEditing) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        // w5.k.R(x 删除) → l5.r(host)
                        Text.create({ "id": 16777355, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        // w5.k.R(x 删除) → l5.r(host)
                        Text.fontSize(14);
                        // w5.k.R(x 删除) → l5.r(host)
                        Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        // w5.k.R(x 删除) → l5.r(host)
                        Text.textAlign(TextAlign.Center);
                        // w5.k.R(x 删除) → l5.r(host)
                        Text.constraintSize({ minWidth: 56 });
                        // w5.k.R(x 删除) → l5.r(host)
                        Text.padding(16);
                        // w5.k.R(x 删除) → l5.r(host)
                        Text.onClick(() => {
                            this.settings.removeSiteFontZoom(this.siteDialogHost);
                            this.closeSiteZoomDialog();
                        });
                    }, Text);
                    // w5.k.R(x 删除) → l5.r(host)
                    Text.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Blank.create();
        }, Blank);
        Blank.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                this.closeSiteZoomDialog();
            });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // w5.k.V(ok) → o3：l5.l(host, progress*5+50)
            Text.create({ "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            // w5.k.V(ok) → o3：l5.l(host, progress*5+50)
            Text.fontSize(14);
            // w5.k.V(ok) → o3：l5.l(host, progress*5+50)
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            // w5.k.V(ok) → o3：l5.l(host, progress*5+50)
            Text.textAlign(TextAlign.Center);
            // w5.k.V(ok) → o3：l5.l(host, progress*5+50)
            Text.constraintSize({ minWidth: 56 });
            // w5.k.V(ok) → o3：l5.l(host, progress*5+50)
            Text.padding(16);
            // w5.k.V(ok) → o3：l5.l(host, progress*5+50)
            Text.onClick(() => {
                this.settings.setSiteFontZoom(this.siteDialogHost, this.siteDialogZoom);
                this.closeSiteZoomDialog();
            });
        }, Text);
        // w5.k.V(ok) → o3：l5.l(host, progress*5+50)
        Text.pop();
        Row.pop();
        Column.pop();
    }
    private closeSiteZoomDialog(): void {
        if (this.siteDialogId < 0) {
            return;
        }
        this.getUIContext().getPromptAction().closeCustomDialog(this.siteDialogId);
        this.siteDialogId = -1;
    }
    rerender() {
        this.updateDirtyElements();
    }
}
// 权限类子页形状（jb/e0 同构族）
// 0 = tri：全局三态行（剪贴板 e0 / 打开应用 f3）
// 1 = ask：全局复选行 已禁止↔优先询问（位置信息 j2 / 摄像头 t / 麦克风 u2）
// 2 = toggle+分组（页面重定向 q3 / 返回不重载 c1）
// 3 = 单开关（振动 z5）
const PERM_SHAPE_TRI: number = 0;
const PERM_SHAPE_ASK: number = 1;
const PERM_SHAPE_TOGGLE: number = 2;
const PERM_SHAPE_SINGLE: number = 3;
// Cookies 页（jb/i0）两行标识：只作稳定选择符传参，状态始终经 this 读取
const COOKIE_ROW_MAIN: string = 'cookies';
const COOKIE_ROW_THIRD_PARTY: string = 'cookies_3rd';
// 例外分组标题标识（同上：只传标识，文案在 Builder 内取）
const GROUP_DENIED: string = 'denied';
const GROUP_ALLOWED: string = 'allowed';
export class PermissionPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.settings = AppSettings.getInstance();
        this.navPathStack = new NavPathStack();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.slideOffset = '0';
        this.pageKind = 'clipboard';
        this.addDialogId = -1;
        this.addHostInput = '';
        this.addAskCheck = false;
        this.siteDialogHost = '';
        this.scroller = new Scroller();
        this.hlX = 0;
        this.hlY = 0;
        this.hlW = 0;
        this.hlH = 0;
        this.hlAlpha = 0;
        this.pickDialogTitle = '';
        this.pickDialogOptions = [];
        this.pickDialogChecked = -1;
        this.pickDialogShowOk = false;
        this.pickDialogNegative = '';
        this.pickDialogOnPick = (_index: number): void => {
        };
        this.pickDialogId = -1;
        this.pickDialogOnNegative = (_host: string): void => {
        };
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.slideOffset = '0';
        this.pageKind = 'clipboard';
        this.addDialogId = -1;
        this.addHostInput = '';
        this.addAskCheck = false;
        this.siteDialogHost = '';
        this.hlX = 0;
        this.hlY = 0;
        this.hlW = 0;
        this.hlH = 0;
        this.hlAlpha = 0;
        this.pickDialogTitle = '';
        this.pickDialogOptions = [];
        this.pickDialogChecked = -1;
        this.pickDialogShowOk = false;
        this.pickDialogNegative = '';
        this.pickDialogOnPick = (_index: number): void => {
        };
        this.pickDialogOnNegative = (_host: string): void => {
        };
    }
    private settings: AppSettings;
    private navPathStack: NavPathStack;
    private settingsEdgeBackTracker: SettingsEdgeBackTracker;
    // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
    @Local
    slideOffset: string;
    @Local
    pageKind: string;
    // e0.o3/f3.o3/j2.o3/t.o3/u2.o3/q3.o3/c1.o3：添加例外弹窗
    @Local
    addDialogId: number;
    @Local
    addHostInput: string;
    @Local
    addAskCheck: boolean;
    // e0.q3 站点三态弹窗宿主（e0.u3 全局弹窗与站点弹窗共用通用单选弹窗）
    @Local
    siteDialogHost: string;
    private bindAppBar(): void {
        AppBar.show({
            title: this.permTitle(this.pageKind),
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
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSubPages.ets", line: 1032, col: 9 });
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
                    Column.padding({ bottom: 20 });
                }, Column);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    If.create();
                    if (this.permShape(this.pageKind) === PERM_SHAPE_TRI) {
                        this.ifElseBranchUpdateFunction(0, () => {
                            {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    if (isInitialRender) {
                                        let componentCall = new 
                                        // e0.p3 / f3.p3：q(1, 名称, 状态整句) 全局三态行
                                        SettingNavRow(this, {
                                            rowLabel: this.permTitle(this.pageKind),
                                            rowValue: this.globalValueText(),
                                            searchId: this.permGlobalSearchId(),
                                            onTapRow: () => {
                                                this.openGlobalTriState();
                                            }
                                        }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSubPages.ets", line: 1037, col: 15 });
                                        ViewV2.create(componentCall);
                                        let paramsLambda = () => {
                                            return {
                                                rowLabel: this.permTitle(this.pageKind),
                                                rowValue: this.globalValueText(),
                                                searchId: this.permGlobalSearchId(),
                                                onTapRow: () => {
                                                    this.openGlobalTriState();
                                                }
                                            };
                                        };
                                        componentCall.paramsGenerator_ = paramsLambda;
                                    }
                                    else {
                                        this.updateStateVarsOfChildByElmtId(elmtId, {
                                            rowLabel: this.permTitle(this.pageKind),
                                            rowValue: this.globalValueText(),
                                            searchId: this.permGlobalSearchId()
                                        });
                                    }
                                }, { name: "SettingNavRow" });
                            }
                        });
                    }
                    else if (this.permShape(this.pageKind) === PERM_SHAPE_ASK) {
                        this.ifElseBranchUpdateFunction(1, () => {
                            {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    if (isInitialRender) {
                                        let componentCall = new 
                                        // j2.p3 / t.p3 / u2.p3：a6.g 复选行（选中 = 优先询问，否则已禁用/已禁止）
                                        SettingCheckRow(this, {
                                            rowLabel: this.permTitle(this.pageKind),
                                            rowDesc: this.globalValueText(),
                                            searchId: this.permGlobalSearchId(),
                                            isChecked: this.globalAskOn(),
                                            onCheckRow: (isOn: boolean) => {
                                                this.setGlobalAsk(isOn);
                                            }
                                        }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSubPages.ets", line: 1047, col: 15 });
                                        ViewV2.create(componentCall);
                                        let paramsLambda = () => {
                                            return {
                                                rowLabel: this.permTitle(this.pageKind),
                                                rowDesc: this.globalValueText(),
                                                searchId: this.permGlobalSearchId(),
                                                isChecked: this.globalAskOn(),
                                                onCheckRow: (isOn: boolean) => {
                                                    this.setGlobalAsk(isOn);
                                                }
                                            };
                                        };
                                        componentCall.paramsGenerator_ = paramsLambda;
                                    }
                                    else {
                                        this.updateStateVarsOfChildByElmtId(elmtId, {
                                            rowLabel: this.permTitle(this.pageKind),
                                            rowDesc: this.globalValueText(),
                                            searchId: this.permGlobalSearchId(),
                                            isChecked: this.globalAskOn()
                                        });
                                    }
                                }, { name: "SettingCheckRow" });
                            }
                        });
                    }
                    else {
                        this.ifElseBranchUpdateFunction(2, () => {
                            // q3.p3 / c1.p3：a6.n 开关行（含动态值）；z5：单开关行（无例外分组）
                            this.GlobalToggleRow.bind(this)();
                        });
                    }
                }, If);
                If.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    If.create();
                    if (this.permShape(this.pageKind) !== PERM_SHAPE_SINGLE) {
                        this.ifElseBranchUpdateFunction(0, () => {
                            if (!If.canRetake(this.permAddSearchId())) {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    // a6.e 添加例外网站（lb.b + Rd 加号图标）
                                    Row.create({ space: 18 });
                                    // a6.e 添加例外网站（lb.b + Rd 加号图标）
                                    Row.width('100%');
                                    // a6.e 添加例外网站（lb.b + Rd 加号图标）
                                    Row.padding({ left: 16, right: 16, top: 20, bottom: 20 });
                                    // a6.e 添加例外网站（lb.b + Rd 加号图标）
                                    Row.id(this.permAddSearchId());
                                    // a6.e 添加例外网站（lb.b + Rd 加号图标）
                                    Row.onClick(() => {
                                        this.openAddDialog();
                                    });
                                }, Row);
                                {
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        if (isInitialRender) {
                                            let componentCall = new UiaIcon(this, { icon: { "id": 16777972, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 18, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSubPages.ets", line: 1063, col: 17 });
                                            ViewV2.create(componentCall);
                                            let paramsLambda = () => {
                                                return {
                                                    icon: { "id": 16777972, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                                    iconSize: 18,
                                                    iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                                };
                                            };
                                            componentCall.paramsGenerator_ = paramsLambda;
                                        }
                                        else {
                                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                                icon: { "id": 16777972, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 18, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                            });
                                        }
                                    }, { name: "UiaIcon" });
                                }
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    Text.create({ "id": 16777529, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                    Text.fontSize(14);
                                    Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                    Text.maxLines(1);
                                    Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                                }, Text);
                                Text.pop();
                                // a6.e 添加例外网站（lb.b + Rd 加号图标）
                                Row.pop();
                            }
                            this.ExceptionGroups.bind(this)();
                        });
                    }
                    else {
                        this.ifElseBranchUpdateFunction(1, () => {
                        });
                    }
                }, If);
                If.pop();
                Column.pop();
                Scroll.pop();
                Column.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/SiteSubPages" });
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
                this.readParams(ctx);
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
    private readParams(ctx: NavDestinationContext): void {
        try {
            const rawParams: string | undefined = JSON.stringify(ctx.pathStack.getParamByName('permissionPage'));
            const params: string[] = rawParams !== undefined && rawParams !== 'undefined' && rawParams !== '[]' ? JSON.parse(rawParams) as string[] : [];
            if (params.length > 0) {
                const param: string = params[params.length - 1];
                if (typeof param === 'string' && param !== '') {
                    const obj = JSON.parse(param) as Record<string, string>;
                    this.pageKind = obj['kind'] ?? 'clipboard';
                }
            }
        }
        catch (error) {
            console.error('read permission params failed');
        }
    }
    // ---- jb/e0 同构族的每 kind 常量（文案来源见 values-zh-rCN strings.xml 资源名注释）----
    // ---- 搜索定位 id（SettingsSearchLocator：目标页按 id 测量行矩形后高亮）----
    // 对应原版 hVar.b(1, …) 的页面首行；c8 无索引，故返回空串。
    private permGlobalSearchId(): string {
        const kind = this.pageKind;
        if (kind === 'clipboard') {
            return 'ssi_e0_1';
        }
        if (kind === 'openapp') {
            return 'ssi_f3_1';
        }
        if (kind === 'geo') {
            return 'ssi_j2_1';
        }
        if (kind === 'camera') {
            return 'ssi_t_1';
        }
        if (kind === 'mic') {
            return 'ssi_u2_1';
        }
        if (kind === 'redirect') {
            return 'ssi_q3_1';
        }
        if (kind === 'vibrate') {
            return 'ssi_z5_1';
        }
        return 'ssi_c1_1';
    }
    // 对应原版 hVar.b(2, f14312z0 = 添加例外网站) 的页面第二行
    private permAddSearchId(): string {
        const kind = this.pageKind;
        if (kind === 'clipboard') {
            return 'ssi_e0_2';
        }
        if (kind === 'openapp') {
            return 'ssi_f3_2';
        }
        if (kind === 'geo') {
            return 'ssi_j2_2';
        }
        if (kind === 'camera') {
            return 'ssi_t_2';
        }
        if (kind === 'mic') {
            return 'ssi_u2_2';
        }
        if (kind === 'redirect') {
            return 'ssi_q3_2';
        }
        return 'ssi_c1_2';
    }
    private permShape(kind: string): number {
        if (kind === 'clipboard' || kind === 'openapp') {
            return PERM_SHAPE_TRI;
        }
        if (kind === 'geo' || kind === 'camera' || kind === 'mic') {
            return PERM_SHAPE_ASK;
        }
        if (kind === 'redirect' || kind === 'backreload') {
            return PERM_SHAPE_TOGGLE;
        }
        return PERM_SHAPE_SINGLE;
    }
    private permTitle(kind: string): string {
        if (kind === 'clipboard') {
            return '剪贴板';
        }
        if (kind === 'openapp') {
            return '打开应用';
        }
        if (kind === 'geo') {
            return '位置信息';
        }
        if (kind === 'camera') {
            return '摄像头';
        }
        if (kind === 'mic') {
            return '麦克风';
        }
        if (kind === 'redirect') {
            return '页面重定向';
        }
        if (kind === 'vibrate') {
            return '振动';
        }
        return '返回不重载';
    }
    // 全局态整句值：e0 e0/e1/e2、f3 p2/p3/p4、j2 mk、t d9、u2 nq、q3 q8/q9、z5 a1g/gf、c1 无
    private globalValueText(): string {
        const kind = this.pageKind;
        if (kind === 'clipboard') {
            if (this.settings.clipboardState === 3) {
                return '网站需先询问并得到许可才能使用剪贴板';
            }
            return this.settings.clipboardState === 2 ? '禁止网站使用剪贴板' : '允许网站使用剪贴板';
        }
        if (kind === 'openapp') {
            if (this.settings.openAppState === 3) {
                return '网站需先询问并得到许可才能打开应用';
            }
            return this.settings.openAppState === 2 ? '禁止网站打开应用' : '允许网站打开应用';
        }
        if (kind === 'geo') {
            return this.settings.geoAskFirst ? '网站需先询问并得到许可才能获取你的位置信息' : '已禁止';
        }
        if (kind === 'camera') {
            return this.settings.cameraAskFirst ? '网站需先询问并得到许可才能使用摄像头' : '已禁用';
        }
        if (kind === 'mic') {
            return this.settings.micAskFirst ? '网站需先询问并得到许可才能使用麦克风' : '已禁止';
        }
        if (kind === 'redirect') {
            return this.settings.redirectAskFirst ? '当页面重定向到非同源页面前先询问' : '允许页面重定向到任何页面';
        }
        if (kind === 'vibrate') {
            return this.settings.vibrateEnabled ? '允许网页振动' : '已禁用';
        }
        return this.settings.backReloadEnabled ? '打开' : '关闭';
    }
    private globalAskOn(): boolean {
        if (this.pageKind === 'geo') {
            return this.settings.geoAskFirst;
        }
        if (this.pageKind === 'camera') {
            return this.settings.cameraAskFirst;
        }
        return this.settings.micAskFirst;
    }
    private setGlobalAsk(on: boolean): void {
        // j2/t/u2：t(i ? 2 : 3)——选中 = 优先询问，取消 = 已禁用
        if (this.pageKind === 'geo') {
            this.settings.setGeoAskFirst(on);
        }
        else if (this.pageKind === 'camera') {
            this.settings.setCameraAskFirst(on);
        }
        else {
            this.settings.setMicAskFirst(on);
        }
    }
    // 全局开关态：q3 p() = k() = 允许；c1 = bit512；z5 = bit1073741824
    private globalToggleState(): boolean {
        if (this.pageKind === 'redirect') {
            return !this.settings.redirectAskFirst;
        }
        if (this.pageKind === 'vibrate') {
            return this.settings.vibrateEnabled;
        }
        return this.settings.backReloadEnabled;
    }
    private setGlobalToggle(on: boolean): void {
        if (this.pageKind === 'redirect') {
            // q3：t(z) → N(z) = c(134217728, !z)
            this.settings.setRedirectAskFirst(!on);
        }
        else if (this.pageKind === 'vibrate') {
            this.settings.setVibrateEnabled(on);
        }
        else {
            this.settings.setBackReloadEnabled(on);
        }
    }
    // ---- 站点字段读写（对应 SiteConf 各权限位）----
    private sitePermMode(site: SiteSetting | null): number {
        if (site === null) {
            return SITE_MODE_DEFAULT;
        }
        if (this.pageKind === 'clipboard') {
            return site.clipboardMode;
        }
        if (this.pageKind === 'openapp') {
            return site.openAppMode;
        }
        if (this.pageKind === 'geo') {
            return site.geoMode;
        }
        if (this.pageKind === 'camera') {
            return site.cameraMode;
        }
        if (this.pageKind === 'mic') {
            return site.micMode;
        }
        if (this.pageKind === 'redirect') {
            return site.redirectMode;
        }
        if (this.pageKind === 'backreload') {
            return site.backReloadMode;
        }
        return 0;
    }
    // u4 H3/I3/a4/T3 首项（fc %1$s（默认））用的全局短标签：c8 允许 / cx 已禁止 / ch 优先询问 /
    // os 打开 / oo 关闭 / q_ 重定向到非同源页面前先询问
    private globalShortValue(): string {
        const kind = this.pageKind;
        if (kind === 'clipboard') {
            if (this.settings.clipboardState === 3) {
                return '优先询问';
            }
            return this.settings.clipboardState === 2 ? '已禁止' : '允许';
        }
        if (kind === 'openapp') {
            if (this.settings.openAppState === 3) {
                return '优先询问';
            }
            return this.settings.openAppState === 2 ? '已禁止' : '允许';
        }
        if (kind === 'geo') {
            return this.settings.geoAskFirst ? '优先询问' : '已禁止';
        }
        if (kind === 'camera') {
            return this.settings.cameraAskFirst ? '优先询问' : '已禁止';
        }
        if (kind === 'mic') {
            return this.settings.micAskFirst ? '优先询问' : '已禁止';
        }
        if (kind === 'redirect') {
            return this.settings.redirectAskFirst ? '重定向到非同源页面前先询问' : '允许';
        }
        return this.settings.backReloadEnabled ? '打开' : '关闭';
    }
    private setSitePermMode(host: string, mode: number): void {
        // 原版写入路径统一为 S(true) + 对应位；mode 0 = 清除覆盖，空站点条目随删（f0.s 等）
        const site = this.settings.obtainSiteSetting(host);
        site.enabled = true;
        if (this.pageKind === 'clipboard') {
            site.clipboardMode = mode;
        }
        else if (this.pageKind === 'openapp') {
            site.openAppMode = mode;
        }
        else if (this.pageKind === 'geo') {
            site.geoMode = mode;
        }
        else if (this.pageKind === 'camera') {
            site.cameraMode = mode;
        }
        else if (this.pageKind === 'mic') {
            site.micMode = mode;
        }
        else if (this.pageKind === 'redirect') {
            site.redirectMode = mode;
        }
        else if (this.pageKind === 'backreload') {
            site.backReloadMode = mode;
        }
        if (mode === SITE_MODE_DEFAULT) {
            if (site.isEmptyConf()) {
                this.settings.removeSiteSetting(host);
            }
            else {
                this.settings.applySiteConf(site);
            }
        }
        else {
            this.settings.applySiteConf(site);
        }
    }
    // ---- 分组列表（kb.d / kb.a 语义）----
    private groupDeniedHosts(): string[] {
        const result: string[] = [];
        for (let i = 0; i < this.settings.siteSettings.length; i++) {
            const site = this.settings.siteSettings[i];
            if (site.enabled && this.sitePermMode(site) === 2) {
                result.push(site.host);
            }
        }
        result.sort((a: string, b: string): number => {
            if (a === b) {
                return 0;
            }
            return a < b ? -1 : 1;
        });
        return result;
    }
    private groupAllowedHosts(): string[] {
        const result: string[] = [];
        for (let i = 0; i < this.settings.siteSettings.length; i++) {
            const site = this.settings.siteSettings[i];
            const mode = this.sitePermMode(site);
            if (site.enabled && (mode === 1 || mode === SITE_PERM_ASK)) {
                result.push(site.host);
            }
        }
        result.sort((a: string, b: string): number => {
            if (a === b) {
                return 0;
            }
            return a < b ? -1 : 1;
        });
        return result;
    }
    // 第二组表头：全局 != 禁止 → c8 允许，否则 i4 例外（e0.p3/f3.p3/j2.p3/t.p3/u2.p3）；
    // q3/c1 两态页为 允许|打开 : 例外
    private groupAllowedHeader(): string {
        if (this.pageKind === 'redirect') {
            return this.globalToggleState() ? '允许' : '例外';
        }
        if (this.pageKind === 'backreload') {
            return this.settings.backReloadEnabled ? '打开' : '例外';
        }
        if (this.pageKind === 'clipboard') {
            return this.settings.clipboardState !== 2 ? '允许' : '例外';
        }
        if (this.pageKind === 'openapp') {
            return this.settings.openAppState !== 2 ? '允许' : '例外';
        }
        if (this.pageKind === 'geo') {
            return this.settings.geoAskFirst ? '例外' : '允许';
        }
        if (this.pageKind === 'camera') {
            return this.settings.cameraAskFirst ? '例外' : '允许';
        }
        return this.settings.micAskFirst ? '例外' : '允许';
    }
    // a6.m 分组标题。只传稳定选择符，文案在 Builder 内按当前状态取（传字符串会按值丢失刷新）
    GroupHeader(which: string, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // a6.m：12sp 粗体 accent，padH16 T12 B4
            Text.create(this.groupHeaderText(which));
            // a6.m：12sp 粗体 accent，padH16 T12 B4
            Text.fontSize(12);
            // a6.m：12sp 粗体 accent，padH16 T12 B4
            Text.fontWeight(FontWeight.Bold);
            // a6.m：12sp 粗体 accent，padH16 T12 B4
            Text.fontColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            // a6.m：12sp 粗体 accent，padH16 T12 B4
            Text.width('100%');
            // a6.m：12sp 粗体 accent，padH16 T12 B4
            Text.padding({ left: 16, right: 16, top: 12, bottom: 4 });
        }, Text);
        // a6.m：12sp 粗体 accent，padH16 T12 B4
        Text.pop();
    }
    private groupHeaderText(which: string): string {
        return which === GROUP_DENIED ? '已禁止' : this.groupAllowedHeader();
    }
    // a6.q 站点行。副标签随站点权限态变化，必须在 Builder 内读取
    SiteRow(host: string, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.padding({ left: 16, right: 16, top: 20, bottom: 20 });
            Column.alignItems(HorizontalAlign.Start);
            Column.onClick(() => {
                this.openSiteDialog(host);
            });
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(host);
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
            Text.width('100%');
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.siteRowSubLabel(host) !== '') {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create(this.siteRowSubLabel(host));
                        Text.fontSize(12);
                        Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.maxLines(1);
                        Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                        Text.width('100%');
                    }, Text);
                    Text.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        Column.pop();
    }
    private siteRowSubLabel(host: string): string {
        return this.sitePermMode(this.settings.getSiteSetting(host)) === SITE_PERM_ASK ? '优先询问' : '';
    }
    ExceptionGroups(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            // 第一组：cx 已禁止（state2）
            if (this.groupDeniedHosts().length > 0) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.GroupHeader.bind(this)(GROUP_DENIED);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        ForEach.create();
                        const forEachItemGenFunction = _item => {
                            const host = _item;
                            this.SiteRow.bind(this)(host);
                        };
                        this.forEachUpdateFunction(elmtId, this.groupDeniedHosts(), forEachItemGenFunction, (host: string) => `d-${host}`, false, false);
                    }, ForEach);
                    ForEach.pop();
                });
            }
            // 第二组：允许|例外（state3 + state1），state3 行带 优先询问 副标签
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            // 第二组：允许|例外（state3 + state1），state3 行带 优先询问 副标签
            if (this.groupAllowedHosts().length > 0) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.GroupHeader.bind(this)(GROUP_ALLOWED);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        ForEach.create();
                        const forEachItemGenFunction = _item => {
                            const host = _item;
                            this.SiteRow.bind(this)(host);
                        };
                        this.forEachUpdateFunction(elmtId, this.groupAllowedHosts(), forEachItemGenFunction, (host: string) => `a-${host}`, false, false);
                    }, ForEach);
                    ForEach.pop();
                });
            }
            else // 全局开关行：q3（页面重定向）/ c1（返回不重载）/ z5（振动）。
             {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
    }
    // 全局开关行：q3（页面重定向）/ c1（返回不重载）/ z5（振动）。
    // 状态与文案一律在 Builder 内经 this 读取——@Builder 按值传参会丢失刷新，
    // 多个参数时也不刷新（官方 arkts-builder「按值传递参数」/「两个或两个以上参数」），
    // 故不得把 isOn/value 当参数传入。
    GlobalToggleRow(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create({ space: 12 });
            Row.width('100%');
            Row.padding({ left: 16, right: 16, top: 13, bottom: 13 });
            Row.alignItems(VerticalAlign.Center);
            Row.id(this.permGlobalSearchId());
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.alignItems(HorizontalAlign.Start);
            Column.layoutWeight(1);
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(this.permTitle(this.pageKind));
            Text.fontSize(15);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(this.globalValueText());
            Text.fontSize(13);
            Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(2);
            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
            Text.margin({ top: 2 });
        }, Text);
        Text.pop();
        Column.pop();
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new SettingCheckControl(this, {
                        isChecked: this.globalToggleState(),
                        onChange: (state: boolean): void => {
                            this.setGlobalToggle(state);
                        }
                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSubPages.ets", line: 1570, col: 7 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            isChecked: this.globalToggleState(),
                            onChange: (state: boolean): void => {
                                this.setGlobalToggle(state);
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        isChecked: this.globalToggleState()
                    });
                }
            }, { name: "SettingCheckControl" });
        }
        Row.pop();
    }
    // ---- 弹窗（w5.k 复刻）----
    // e0.u3：全局三态弹窗 d0(名称).b0([允许, 禁止, 优先询问]).f0()（无按钮，点击即生效并关闭）
    private openGlobalTriState(): void {
        const state = this.pageKind === 'clipboard' ? this.settings.clipboardState : this.settings.openAppState;
        const checked = state === 2 ? 1 : (state === 3 ? 2 : 0);
        this.openPickDialog(this.permTitle(this.pageKind), ['允许', '禁止', '优先询问'], checked, false, '', (index: number): void => {
            // e0.s3：idx2→3 优先询问、idx1→2 禁止、idx0→1 允许
            const mode = index === 2 ? 3 : (index === 1 ? 2 : 1);
            if (this.pageKind === 'clipboard') {
                this.settings.setClipboardState(mode);
            }
            else {
                this.settings.setOpenAppState(mode);
            }
        }, (_host: string): void => {
        });
    }
    // e0.q3 / f3.q3 / j2.q3 / t.q3 / u2.q3 / q3.q3 / c1.q3：
    // 站点弹窗 e0(host).b0([fc 全局值（默认）, 允许, 禁止, (优先询问)]).V(ok).R(删除)
    // 首项 = 跟随全局（mode 0），点击即改选项、确认提交
    private openSiteDialog(host: string): void {
        const mode = this.sitePermMode(this.settings.getSiteSetting(host));
        const isToggleShape = this.permShape(this.pageKind) === PERM_SHAPE_TOGGLE;
        let options: string[] = [];
        if (this.pageKind === 'redirect') {
            // q3.b4：[f4 全局（默认）, 允许, q_]
            options = [`${this.globalShortValue()}（默认）`, '允许', '重定向到非同源页面前先询问'];
        }
        else if (isToggleShape) {
            // c1.O3：[f4 全局（默认）, 打开, 关闭]
            options = [`${this.globalShortValue()}（默认）`, '打开', '关闭'];
        }
        else {
            // e0.I3 等：[f4 全局（默认）, c2 允许, cr 禁止, ch 优先询问]
            options = [`${this.globalShortValue()}（默认）`, '允许', '禁止', '优先询问'];
        }
        this.siteDialogHost = host;
        this.openPickDialog(host, options, mode, true, '删除', (index: number): void => {
            let mode2: number;
            if (isToggleShape || this.pageKind === 'redirect') {
                mode2 = index <= 0 ? SITE_MODE_DEFAULT : (index === 1 ? 1 : 2);
            }
            else {
                // u3/t3/C3/p3/r3：0→0（跟随）、3→3（优先询问）、1→1、2→2
                mode2 = index <= 0 ? SITE_MODE_DEFAULT : index;
            }
            this.setSitePermMode(this.siteDialogHost, mode2);
        }, (_host: string): void => {
            // R(x 删除) → f0.s：清覆盖，空站点条目随删
            this.setSitePermMode(this.siteDialogHost, SITE_MODE_DEFAULT);
        });
    }
    // e0.o3：添加弹窗 e0(bc 添加例外网站).J(随全局态的 message).i(...).V(ok).N(cancel)
    // 全局为禁止时追加 w(ch 优先询问) 复选框
    private openAddDialog(): void {
        this.addHostInput = '';
        this.addAskCheck = false;
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.AddExceptionDialog();
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: true,
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.addDialogId = dialogId;
        }).catch((error: BusinessError) => {
            console.error(`open add exception dialog failed: ${error.message}`);
        });
    }
    // e0.i3：l(host, 复选 ? 3 : (全局==2 ? 1 : 2))；j2.m3：l(host, 复选 ? 3 : (m()==2 ? 1 : 2))；
    // q3.j3 / c1：l(host, !zP)
    private addException(): void {
        const host = normalizeHostInput(this.addHostInput);
        if (host === '') {
            return;
        }
        const shape = this.permShape(this.pageKind);
        let mode: number;
        if (shape === PERM_SHAPE_TOGGLE) {
            mode = this.globalToggleState() ? 2 : 1;
        }
        else if (shape === PERM_SHAPE_ASK) {
            // 全局已禁止 → 例外=允许(1)；全局优先询问 → 例外=禁止(2)
            mode = this.globalAskOn() ? 2 : 1;
        }
        else if (this.addAskCheck) {
            mode = SITE_PERM_ASK;
        }
        else {
            const global = this.pageKind === 'clipboard' ? this.settings.clipboardState : this.settings.openAppState;
            mode = global === 2 ? 1 : 2;
        }
        this.setSitePermMode(host, mode);
    }
    // e0.o3：message 随全局态取反义文案（各 kind 对应资源名见注释）
    private addDialogMessage(): string {
        const kind = this.pageKind;
        if (kind === 'clipboard') {
            // dz / dy
            return this.settings.clipboardState !== 2 ? '禁止特定网站使用剪贴板。' : '允许特定网站使用剪贴板。';
        }
        if (kind === 'openapp') {
            // p1 / p0
            return this.settings.openAppState !== 2 ? '禁止特定网站打开应用。' : '允许特定网站打开应用。';
        }
        if (kind === 'geo') {
            // mj / mi
            return this.settings.geoAskFirst ? '允许特定网站使用位置信息。' : '禁止特定网站使用位置信息。';
        }
        if (kind === 'camera') {
            // d8 / d7
            return this.settings.cameraAskFirst ? '允许特定网站使用摄像头。' : '禁止特定网站使用摄像头。';
        }
        if (kind === 'mic') {
            // np / no
            return this.settings.micAskFirst ? '允许特定网站使用麦克风。' : '禁止特定网站使用麦克风。';
        }
        if (kind === 'redirect') {
            // q7 / q6
            return this.settings.redirectAskFirst ? '允许特定网站重定向到任何页面。' : '在特定网站重定向到非同源页面前先询问。';
        }
        // c1：r5 / r6
        return this.settings.backReloadEnabled ? '为特定网站关闭返回不重载。' : '为特定网站打开返回不重载。';
    }
    private addDialogShowAskCheck(): boolean {
        // e0.o3：仅全局为禁止（==2）时显示 优先询问 复选框
        if (this.pageKind === 'clipboard') {
            return this.settings.clipboardState === 2;
        }
        if (this.pageKind === 'openapp') {
            return this.settings.openAppState === 2;
        }
        return false;
    }
    AddExceptionDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.padding({ top: 12, bottom: 12 });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777529, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.width('100%');
            Text.padding({ top: 8, bottom: 8 });
            Text.margin({ left: 16, right: 16, bottom: 6 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // w5.k.J(message)
            Text.create(this.addDialogMessage());
            // w5.k.J(message)
            Text.fontSize(14);
            // w5.k.J(message)
            Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            // w5.k.J(message)
            Text.width('100%');
            // w5.k.J(message)
            Text.margin({ left: 16, right: 16, bottom: 4 });
        }, Text);
        // w5.k.J(message)
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.margin({ left: 16, right: 12, top: 8, bottom: 12 });
            Row.border({ width: { bottom: 1 }, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            TextInput.create({ placeholder: 'www.example.com', text: this.addHostInput });
            TextInput.fontSize(14);
            TextInput.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.placeholderColor({ "id": 16777890, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.placeholderFont({ size: 14 });
            TextInput.backgroundColor(Color.Transparent);
            TextInput.padding({ left: 0, right: 0 });
            TextInput.height(40);
            TextInput.layoutWeight(1);
            TextInput.onChange((value: string) => {
                this.addHostInput = value;
            });
        }, TextInput);
        Row.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.addDialogShowAskCheck()) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        // w5.k.w(ch 优先询问)：16dp 圆形复选框 + drawablePadding 24
                        Row.create({ space: 24 });
                        // w5.k.w(ch 优先询问)：16dp 圆形复选框 + drawablePadding 24
                        Row.width('100%');
                        // w5.k.w(ch 优先询问)：16dp 圆形复选框 + drawablePadding 24
                        Row.padding({ left: 16, right: 16, top: 12, bottom: 12 });
                        // w5.k.w(ch 优先询问)：16dp 圆形复选框 + drawablePadding 24
                        Row.onClick(() => {
                            this.addAskCheck = !this.addAskCheck;
                        });
                    }, Row);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Circle.create({ width: 16, height: 16 });
                        Circle.fill(this.addAskCheck ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : Color.Transparent);
                        Circle.stroke(this.addAskCheck ? Color.Transparent : { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Circle.strokeWidth(2);
                    }, Circle);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create({ "id": 16777535, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.fontSize(14);
                        Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.maxLines(1);
                    }, Text);
                    Text.pop();
                    // w5.k.w(ch 优先询问)：16dp 圆形复选框 + drawablePadding 24
                    Row.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.margin({ left: 16, right: 16 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Blank.create();
        }, Blank);
        Blank.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                this.closeAddDialog();
            });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                this.addException();
                this.closeAddDialog();
            });
        }, Text);
        Text.pop();
        Row.pop();
        Column.pop();
    }
    private closeAddDialog(): void {
        if (this.addDialogId < 0) {
            return;
        }
        this.getUIContext().getPromptAction().closeCustomDialog(this.addDialogId);
        this.addDialogId = -1;
    }
    // w5.k.b0 单选列表弹窗（layout u.xml 卡片 + v.xml 单选项；showOk = 有 V(ok)/R(负按钮)）
    @Local
    pickDialogTitle: string;
    @Local
    pickDialogOptions: string[];
    @Local
    pickDialogChecked: number;
    @Local
    pickDialogShowOk: boolean;
    @Local
    pickDialogNegative: string;
    @Local
    pickDialogOnPick: (index: number) => void;
    private pickDialogId: number;
    @Local
    pickDialogOnNegative: (host: string) => void;
    private openPickDialog(title: string, options: string[], checked: number, showOk: boolean, negative: string, onPick: (index: number) => void, onNegative: (host: string) => void): void {
        this.pickDialogTitle = title;
        this.pickDialogOptions = options;
        this.pickDialogChecked = checked;
        this.pickDialogShowOk = showOk;
        this.pickDialogNegative = negative;
        this.pickDialogOnPick = onPick;
        this.pickDialogOnNegative = onNegative;
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.PickDialog();
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: true,
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.pickDialogId = dialogId;
        }).catch((error: BusinessError) => {
            console.error(`open pick dialog failed: ${error.message}`);
        });
    }
    PickDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.padding({ top: 12, bottom: 12 });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(this.pickDialogTitle);
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.width('100%');
            Text.padding({ top: 8, bottom: 8 });
            Text.margin({ left: 16, right: 16, bottom: 6 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            ForEach.create();
            const forEachItemGenFunction = (_item, index: number) => {
                const label = _item;
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    // 原版 layout v.xml + w5.d：16dp 圆形复选框在左，drawablePadding 24，padV 12 padH 16
                    Row.create({ space: 24 });
                    // 原版 layout v.xml + w5.d：16dp 圆形复选框在左，drawablePadding 24，padV 12 padH 16
                    Row.width('100%');
                    // 原版 layout v.xml + w5.d：16dp 圆形复选框在左，drawablePadding 24，padV 12 padH 16
                    Row.padding({ left: 16, right: 16, top: 12, bottom: 12 });
                    // 原版 layout v.xml + w5.d：16dp 圆形复选框在左，drawablePadding 24，padV 12 padH 16
                    Row.onClick(() => {
                        if (this.pickDialogShowOk) {
                            // 有确认键的单选：原地改选，确认时提交
                            this.pickDialogChecked = index;
                        }
                        else {
                            const pick = this.pickDialogOnPick;
                            this.closePickDialog();
                            pick(index);
                        }
                    });
                }, Row);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Circle.create({ width: 16, height: 16 });
                    Circle.fill(this.pickDialogChecked === index ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : Color.Transparent);
                    Circle.stroke(this.pickDialogChecked === index ? Color.Transparent : { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Circle.strokeWidth(2);
                }, Circle);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Text.create(label);
                    Text.fontSize(14);
                    Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.maxLines(2);
                    Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                    Text.layoutWeight(1);
                }, Text);
                Text.pop();
                // 原版 layout v.xml + w5.d：16dp 圆形复选框在左，drawablePadding 24，padV 12 padH 16
                Row.pop();
            };
            this.forEachUpdateFunction(elmtId, this.pickDialogOptions, forEachItemGenFunction, (label: string) => label, true, false);
        }, ForEach);
        ForEach.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.pickDialogShowOk) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Row.create();
                        Row.width('100%');
                        Row.margin({ left: 16, right: 16 });
                    }, Row);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        If.create();
                        if (this.pickDialogNegative !== '') {
                            this.ifElseBranchUpdateFunction(0, () => {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    Text.create(this.pickDialogNegative);
                                    Text.fontSize(14);
                                    Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                    Text.textAlign(TextAlign.Center);
                                    Text.constraintSize({ minWidth: 56 });
                                    Text.padding(16);
                                    Text.onClick(() => {
                                        const negative = this.pickDialogOnNegative;
                                        this.closePickDialog();
                                        negative(this.siteDialogHost);
                                    });
                                }, Text);
                                Text.pop();
                            });
                        }
                        else {
                            this.ifElseBranchUpdateFunction(1, () => {
                            });
                        }
                    }, If);
                    If.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Blank.create();
                    }, Blank);
                    Blank.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create({ "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.fontSize(14);
                        Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.textAlign(TextAlign.Center);
                        Text.constraintSize({ minWidth: 56 });
                        Text.padding(16);
                        Text.onClick(() => {
                            this.closePickDialog();
                        });
                    }, Text);
                    Text.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create({ "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.fontSize(14);
                        Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.textAlign(TextAlign.Center);
                        Text.constraintSize({ minWidth: 56 });
                        Text.padding(16);
                        Text.onClick(() => {
                            const pick = this.pickDialogOnPick;
                            this.closePickDialog();
                            pick(this.pickDialogChecked);
                        });
                    }, Text);
                    Text.pop();
                    Row.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        Column.pop();
    }
    private closePickDialog(): void {
        if (this.pickDialogId < 0) {
            return;
        }
        this.getUIContext().getPromptAction().closeCustomDialog(this.pickDialogId);
        this.pickDialogId = -1;
    }
    rerender() {
        this.updateDirtyElements();
    }
}
export class CookiesSettingPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.settings = AppSettings.getInstance();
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
    private settings: AppSettings;
    private navPathStack: NavPathStack;
    private settingsEdgeBackTracker: SettingsEdgeBackTracker;
    // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
    @Local
    slideOffset: string;
    private bindAppBar(): void {
        AppBar.show({
            title: 'Cookies',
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
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSubPages.ets", line: 2026, col: 9 });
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
                    Column.padding({ bottom: 20 });
                }, Column);
                // n(1, eg Cookies, h3(zI3)=eh 允许网站保存和读取 Cookie 数据 / cx, zI3)
                this.CookieRow.bind(this)(COOKIE_ROW_MAIN);
                // n(2, cs 拦截第三方 Cookies, checked=j3()=!C()，!zI3 时禁用)
                this.CookieRow.bind(this)(COOKIE_ROW_THIRD_PARTY);
                Column.pop();
                Scroll.pop();
                Column.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/SiteSubPages" });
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
    // n(1)/n(2)：Cookies 两行开关。状态/文案/禁用位一律经 this 读取（@Builder 按值传参不刷新）。
    CookieRow(which: string, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create({ space: 12 });
            Row.width('100%');
            Row.padding({ left: 16, right: 16, top: 13, bottom: 13 });
            Row.alignItems(VerticalAlign.Center);
            Row.id(which === COOKIE_ROW_MAIN ? 'ssi_i0_1' : 'ssi_i0_2');
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.alignItems(HorizontalAlign.Start);
            Column.layoutWeight(1);
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(which === COOKIE_ROW_MAIN ? 'Cookies' : '拦截第三方 Cookies');
            Text.fontSize(15);
            Text.fontColor(this.cookieRowDisabled(which) ? { "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (which === COOKIE_ROW_MAIN) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create(this.settings.cookiesEnabled ? '允许网站保存和读取 Cookie 数据' : '已禁止');
                        Text.fontSize(13);
                        Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.maxLines(2);
                        Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                        Text.margin({ top: 2 });
                    }, Text);
                    Text.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        Column.pop();
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new SettingCheckControl(this, {
                        isChecked: this.cookieRowChecked(which),
                        disabled: this.cookieRowDisabled(which),
                        onChange: (state: boolean): void => {
                            if (this.cookieRowDisabled(which)) {
                                return;
                            }
                            if (which === COOKIE_ROW_MAIN) {
                                this.settings.setCookiesEnabled(state);
                            }
                            else {
                                this.settings.setCookiesBlockThirdParty(state);
                            }
                        }
                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSubPages.ets", line: 2122, col: 7 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            isChecked: this.cookieRowChecked(which),
                            disabled: this.cookieRowDisabled(which),
                            onChange: (state: boolean): void => {
                                if (this.cookieRowDisabled(which)) {
                                    return;
                                }
                                if (which === COOKIE_ROW_MAIN) {
                                    this.settings.setCookiesEnabled(state);
                                }
                                else {
                                    this.settings.setCookiesBlockThirdParty(state);
                                }
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        isChecked: this.cookieRowChecked(which),
                        disabled: this.cookieRowDisabled(which)
                    });
                }
            }, { name: "SettingCheckControl" });
        }
        Row.pop();
    }
    private cookieRowChecked(which: string): boolean {
        return which === COOKIE_ROW_MAIN ? this.settings.cookiesEnabled : this.settings.cookiesBlockThirdParty;
    }
    // j3() = !C()：全局 Cookies 关闭时第二行整行禁用（原版 c() 逻辑）
    private cookieRowDisabled(which: string): boolean {
        return which === COOKIE_ROW_THIRD_PARTY && !this.settings.cookiesEnabled;
    }
    rerender() {
        this.updateDirtyElements();
    }
}
export class PopupSettingPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.settings = AppSettings.getInstance();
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
    private settings: AppSettings;
    private navPathStack: NavPathStack;
    private settingsEdgeBackTracker: SettingsEdgeBackTracker;
    // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
    @Local
    slideOffset: string;
    private bindAppBar(): void {
        AppBar.show({
            title: { "id": 16777655, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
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
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSubPages.ets", line: 2229, col: 9 });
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
                    Column.padding({ bottom: 20 });
                }, Column);
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new 
                            // n(1, qw 弹出式窗口, h3=z10 ? c8 允许 : qx，z10 = !h())
                            SettingCheckRow(this, {
                                rowLabel: { "id": 16777655, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_u3_1',
                                rowDesc: this.settings.popupAskFirst ? { "id": 16777656, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777729, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                isChecked: !this.settings.popupAskFirst,
                                onCheckRow: (isOn: boolean): void => {
                                    this.settings.setPopupAskFirst(!isOn);
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSubPages.ets", line: 2233, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777655, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'ssi_u3_1',
                                    rowDesc: this.settings.popupAskFirst ? { "id": 16777656, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777729, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    isChecked: !this.settings.popupAskFirst,
                                    onCheckRow: (isOn: boolean): void => {
                                        this.settings.setPopupAskFirst(!isOn);
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777655, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_u3_1',
                                rowDesc: this.settings.popupAskFirst ? { "id": 16777656, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777729, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                isChecked: !this.settings.popupAskFirst
                            });
                        }
                    }, { name: "SettingCheckRow" });
                }
                Column.pop();
                Scroll.pop();
                Column.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/SiteSubPages" });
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
    rerender() {
        this.updateDirtyElements();
    }
}
export class AdBlockExceptionPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.settings = AppSettings.getInstance();
        this.navPathStack = new NavPathStack();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.slideOffset = '0';
        this.addDialogId = -1;
        this.addHostInput = '';
        this.siteDialogId = -1;
        this.siteDialogHost = '';
        this.pickDialogChecked = -1;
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
        this.addDialogId = -1;
        this.addHostInput = '';
        this.siteDialogId = -1;
        this.siteDialogHost = '';
        this.pickDialogChecked = -1;
        this.hlX = 0;
        this.hlY = 0;
        this.hlW = 0;
        this.hlH = 0;
        this.hlAlpha = 0;
    }
    private settings: AppSettings;
    private navPathStack: NavPathStack;
    private settingsEdgeBackTracker: SettingsEdgeBackTracker;
    // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
    @Local
    slideOffset: string;
    @Local
    addDialogId: number;
    @Local
    addHostInput: string;
    @Local
    siteDialogId: number;
    @Local
    siteDialogHost: string;
    @Local
    pickDialogChecked: number;
    private bindAppBar(): void {
        AppBar.show({
            title: { "id": 16777223, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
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
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSubPages.ets", line: 2394, col: 9 });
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
                    Column.padding({ bottom: 20 });
                }, Column);
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new 
                            // n(1, ct, z10 = 全局广告拦截)
                            SettingCheckRow(this, {
                                rowLabel: { "id": 16777223, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_i_1',
                                isChecked: this.settings.adBlockOn,
                                onCheckRow: (isOn: boolean): void => {
                                    this.settings.setAdBlockOn(isOn);
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSubPages.ets", line: 2398, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777223, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'ssi_i_1',
                                    isChecked: this.settings.adBlockOn,
                                    onCheckRow: (isOn: boolean): void => {
                                        this.settings.setAdBlockOn(isOn);
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777223, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_i_1',
                                isChecked: this.settings.adBlockOn
                            });
                        }
                    }, { name: "SettingCheckRow" });
                }
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    // a6.e 添加例外网站
                    Row.create({ space: 18 });
                    // a6.e 添加例外网站
                    Row.width('100%');
                    // a6.e 添加例外网站
                    Row.padding({ left: 16, right: 16, top: 20, bottom: 20 });
                    // a6.e 添加例外网站
                    Row.id('ssi_i_2');
                    // a6.e 添加例外网站
                    Row.onClick(() => {
                        this.openAddDialog();
                    });
                }, Row);
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new UiaIcon(this, { icon: { "id": 16777972, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 18, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSubPages.ets", line: 2407, col: 15 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    icon: { "id": 16777972, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    iconSize: 18,
                                    iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                icon: { "id": 16777972, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 18, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                            });
                        }
                    }, { name: "UiaIcon" });
                }
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Text.create({ "id": 16777529, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.fontSize(14);
                    Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.maxLines(1);
                    Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                }, Text);
                Text.pop();
                // a6.e 添加例外网站
                Row.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    If.create();
                    // 第一组：Y8 关闭（站点不拦截）
                    if (this.groupOffHosts().length > 0) {
                        this.ifElseBranchUpdateFunction(0, () => {
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Text.create({ "id": 16777331, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                Text.fontSize(12);
                                Text.fontWeight(FontWeight.Bold);
                                Text.fontColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                Text.width('100%');
                                Text.padding({ left: 16, right: 16, top: 12, bottom: 4 });
                            }, Text);
                            Text.pop();
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                ForEach.create();
                                const forEachItemGenFunction = _item => {
                                    const host = _item;
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        Text.create(host);
                                        Text.fontSize(14);
                                        Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                        Text.maxLines(1);
                                        Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                                        Text.width('100%');
                                        Text.padding({ left: 16, right: 16, top: 20, bottom: 20 });
                                        Text.onClick(() => {
                                            this.openSiteDialog(host);
                                        });
                                    }, Text);
                                    Text.pop();
                                };
                                this.forEachUpdateFunction(elmtId, this.groupOffHosts(), forEachItemGenFunction, (host: string) => `off-${host}`, false, false);
                            }, ForEach);
                            ForEach.pop();
                        });
                    }
                    // 第二组：z10 ? os 打开 : i4 例外
                    else {
                        this.ifElseBranchUpdateFunction(1, () => {
                        });
                    }
                }, If);
                If.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    If.create();
                    // 第二组：z10 ? os 打开 : i4 例外
                    if (this.groupOnHosts().length > 0) {
                        this.ifElseBranchUpdateFunction(0, () => {
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Text.create(this.settings.adBlockOn ? { "id": 16777492, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777577, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                Text.fontSize(12);
                                Text.fontWeight(FontWeight.Bold);
                                Text.fontColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                Text.width('100%');
                                Text.padding({ left: 16, right: 16, top: 12, bottom: 4 });
                            }, Text);
                            Text.pop();
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                ForEach.create();
                                const forEachItemGenFunction = _item => {
                                    const host = _item;
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        Text.create(host);
                                        Text.fontSize(14);
                                        Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                        Text.maxLines(1);
                                        Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                                        Text.width('100%');
                                        Text.padding({ left: 16, right: 16, top: 20, bottom: 20 });
                                        Text.onClick(() => {
                                            this.openSiteDialog(host);
                                        });
                                    }, Text);
                                    Text.pop();
                                };
                                this.forEachUpdateFunction(elmtId, this.groupOnHosts(), forEachItemGenFunction, (host: string) => `on-${host}`, false, false);
                            }, ForEach);
                            ForEach.pop();
                        });
                    }
                    else {
                        this.ifElseBranchUpdateFunction(1, () => {
                        });
                    }
                }, If);
                If.pop();
                Column.pop();
                Scroll.pop();
                Column.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/SiteSubPages" });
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
    // kb.a 分组：组0 = M(true) 站点拦截广告，组1 = M(false) 站点放行
    private groupOnHosts(): string[] {
        const result: string[] = [];
        for (let i = 0; i < this.settings.siteSettings.length; i++) {
            const site = this.settings.siteSettings[i];
            if (site.enabled && site.adBlockMode === SITE_MODE_ON) {
                result.push(site.host);
            }
        }
        result.sort((a: string, b: string): number => {
            if (a === b) {
                return 0;
            }
            return a < b ? -1 : 1;
        });
        return result;
    }
    private groupOffHosts(): string[] {
        const result: string[] = [];
        for (let i = 0; i < this.settings.siteSettings.length; i++) {
            const site = this.settings.siteSettings[i];
            if (site.enabled && site.adBlockMode === SITE_MODE_OFF) {
                result.push(site.host);
            }
        }
        result.sort((a: string, b: string): number => {
            if (a === b) {
                return 0;
            }
            return a < b ? -1 : 1;
        });
        return result;
    }
    // i.q3：站点弹窗 e0(host).b0([f4 全局（默认）, 打开, 关闭], m()?…:0).V(ok).R(删除)
    // 首项 = 跟随全局（mode 0）
    private openSiteDialog(host: string): void {
        const site = this.settings.getSiteSetting(host);
        const mode = site !== null ? site.adBlockMode : SITE_MODE_DEFAULT;
        this.siteDialogHost = host;
        this.pickDialogChecked = mode;
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.SiteDialog();
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: true,
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.siteDialogId = dialogId;
        }).catch((error: BusinessError) => {
            console.error(`open adblock site dialog failed: ${error.message}`);
        });
    }
    // i.q3 listener / j.l(str, z)：S(true) → M(z) → bit16；mode 0 = 跟随全局（清覆盖，空条目随删）
    private setSiteAdblockMode(host: string, mode: number): void {
        const site = this.settings.obtainSiteSetting(host);
        site.enabled = true;
        site.adBlockMode = mode;
        if (mode === SITE_MODE_DEFAULT && site.isEmptyConf()) {
            this.settings.removeSiteSetting(host);
        }
        else {
            this.settings.applySiteConf(site);
        }
    }
    SiteDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.padding({ top: 12, bottom: 12 });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(this.siteDialogHost);
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.width('100%');
            Text.padding({ top: 8, bottom: 8 });
            Text.margin({ left: 16, right: 16, bottom: 6 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 首项：f4 全局值（默认）→ mode 0（跟随全局）
            Row.create({ space: 24 });
            // 首项：f4 全局值（默认）→ mode 0（跟随全局）
            Row.width('100%');
            // 首项：f4 全局值（默认）→ mode 0（跟随全局）
            Row.padding({ left: 16, right: 16, top: 12, bottom: 12 });
            // 首项：f4 全局值（默认）→ mode 0（跟随全局）
            Row.onClick(() => {
                this.pickDialogChecked = 0;
            });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Circle.create({ width: 16, height: 16 });
            Circle.fill(this.pickDialogChecked === 0 ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : Color.Transparent);
            Circle.stroke(this.pickDialogChecked === 0 ? Color.Transparent : { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Circle.strokeWidth(2);
        }, Circle);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(`${this.settings.adBlockOn ? '打开' : '关闭'}（默认）`);
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.layoutWeight(1);
        }, Text);
        Text.pop();
        // 首项：f4 全局值（默认）→ mode 0（跟随全局）
        Row.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create({ space: 24 });
            Row.width('100%');
            Row.padding({ left: 16, right: 16, top: 12, bottom: 12 });
            Row.onClick(() => {
                this.pickDialogChecked = 1;
            });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Circle.create({ width: 16, height: 16 });
            Circle.fill(this.pickDialogChecked === 1 ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : Color.Transparent);
            Circle.stroke(this.pickDialogChecked === 1 ? Color.Transparent : { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Circle.strokeWidth(2);
        }, Circle);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777492, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.layoutWeight(1);
        }, Text);
        Text.pop();
        Row.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create({ space: 24 });
            Row.width('100%');
            Row.padding({ left: 16, right: 16, top: 12, bottom: 12 });
            Row.onClick(() => {
                this.pickDialogChecked = 2;
            });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Circle.create({ width: 16, height: 16 });
            Circle.fill(this.pickDialogChecked === 2 ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : Color.Transparent);
            Circle.stroke(this.pickDialogChecked === 2 ? Color.Transparent : { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Circle.strokeWidth(2);
        }, Circle);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777331, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.layoutWeight(1);
        }, Text);
        Text.pop();
        Row.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.margin({ left: 16, right: 16 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777355, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                // R(x 删除) → j.s：D() 清覆盖（mode 0），空站点条目随删
                this.setSiteAdblockMode(this.siteDialogHost, SITE_MODE_DEFAULT);
                this.closeSiteDialog();
            });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Blank.create();
        }, Blank);
        Blank.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                this.closeSiteDialog();
            });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                // A3：0→D() 跟随、1→W(true) 打开、2→W(false) 关闭
                this.setSiteAdblockMode(this.siteDialogHost, this.pickDialogChecked);
                this.closeSiteDialog();
            });
        }, Text);
        Text.pop();
        Row.pop();
        Column.pop();
    }
    private closeSiteDialog(): void {
        if (this.siteDialogId < 0) {
            return;
        }
        this.getUIContext().getPromptAction().closeCustomDialog(this.siteDialogId);
        this.siteDialogId = -1;
    }
    // i.o3：d0(bc).J(zP ? o0 b4 : p0 b5).i(...).V(j3: l(host, !zP)).N(cancel)
    private openAddDialog(): void {
        this.addHostInput = '';
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.AddExceptionDialog();
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: true,
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.addDialogId = dialogId;
        }).catch((error: BusinessError) => {
            console.error(`open adblock add dialog failed: ${error.message}`);
        });
    }
    AddExceptionDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.padding({ top: 12, bottom: 12 });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777529, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.width('100%');
            Text.padding({ top: 8, bottom: 8 });
            Text.margin({ left: 16, right: 16, bottom: 6 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // b4 为特定网站关闭广告拦截。/ b5 为特定网站打开广告拦截。
            Text.create(this.settings.adBlockOn ? { "id": 16777526, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777527, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            // b4 为特定网站关闭广告拦截。/ b5 为特定网站打开广告拦截。
            Text.fontSize(14);
            // b4 为特定网站关闭广告拦截。/ b5 为特定网站打开广告拦截。
            Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            // b4 为特定网站关闭广告拦截。/ b5 为特定网站打开广告拦截。
            Text.width('100%');
            // b4 为特定网站关闭广告拦截。/ b5 为特定网站打开广告拦截。
            Text.margin({ left: 16, right: 16, bottom: 4 });
        }, Text);
        // b4 为特定网站关闭广告拦截。/ b5 为特定网站打开广告拦截。
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.margin({ left: 16, right: 12, top: 8, bottom: 12 });
            Row.border({ width: { bottom: 1 }, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            TextInput.create({ placeholder: 'www.example.com', text: this.addHostInput });
            TextInput.fontSize(14);
            TextInput.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.placeholderColor({ "id": 16777890, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.placeholderFont({ size: 14 });
            TextInput.backgroundColor(Color.Transparent);
            TextInput.padding({ left: 0, right: 0 });
            TextInput.height(40);
            TextInput.layoutWeight(1);
            TextInput.onChange((value: string) => {
                this.addHostInput = value;
            });
        }, TextInput);
        Row.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.margin({ left: 16, right: 16 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Blank.create();
        }, Blank);
        Blank.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                this.closeAddDialog();
            });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                // j3：l(host, !zP)——S(true) 置启用位；全局开 → 站点放行(2)；全局关 → 站点拦截(1)
                const host = normalizeHostInput(this.addHostInput);
                if (host !== '') {
                    const site = this.settings.obtainSiteSetting(host);
                    site.enabled = true;
                    site.adBlockMode = this.settings.adBlockOn ? SITE_MODE_OFF : SITE_MODE_ON;
                    this.settings.applySiteConf(site);
                }
                this.closeAddDialog();
            });
        }, Text);
        Text.pop();
        Row.pop();
        Column.pop();
    }
    private closeAddDialog(): void {
        if (this.addDialogId < 0) {
            return;
        }
        this.getUIContext().getPromptAction().closeCustomDialog(this.addDialogId);
        this.addDialogId = -1;
    }
    rerender() {
        this.updateDirtyElements();
    }
}
export function SiteAllPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new SiteAllPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSubPages.ets", line: 2820, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "SiteAllPage" });
    }
}
export function FontSizePageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new FontSizePage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSubPages.ets", line: 2825, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "FontSizePage" });
    }
}
export function PermissionPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new PermissionPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSubPages.ets", line: 2830, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "PermissionPage" });
    }
}
export function CookiesSettingPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new CookiesSettingPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSubPages.ets", line: 2835, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "CookiesSettingPage" });
    }
}
export function PopupSettingPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new PopupSettingPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSubPages.ets", line: 2840, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "PopupSettingPage" });
    }
}
export function AdBlockExceptionPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new AdBlockExceptionPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SiteSubPages.ets", line: 2845, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "AdBlockExceptionPage" });
    }
}
(function () {
    if (typeof NavigationBuilderRegister === "function") {
        NavigationBuilderRegister("siteAll", wrapBuilder(SiteAllPageBuilder));
        NavigationBuilderRegister("fontSettings", wrapBuilder(FontSizePageBuilder));
        NavigationBuilderRegister("permissionPage", wrapBuilder(PermissionPageBuilder));
        NavigationBuilderRegister("cookiesSetting", wrapBuilder(CookiesSettingPageBuilder));
        NavigationBuilderRegister("popupSetting", wrapBuilder(PopupSettingPageBuilder));
        NavigationBuilderRegister("adBlockException", wrapBuilder(AdBlockExceptionPageBuilder));
    }
})();
