if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import type common from "@ohos:app.ability.common";
import preferences from "@ohos:data.preferences";
import { SslWhitelistStore, SSL_BIT_UNTRUSTED, SSL_BIT_DATE_INVALID, SSL_BIT_EXPIRED, SSL_BIT_ID_MISMATCH, SSL_BIT_NOT_YET_VALID, SSL_BIT_INVALID } from "@normalized:N&&&entry/src/main/ets/common/SslWhitelist&";
import { AppBar, AppBarSpacer } from "@normalized:N&&&entry/src/main/ets/components/AppBar&";
import { buildNavSlide } from "@normalized:N&&&entry/src/main/ets/view/PageTransitions&";
import { SettingsEdgeBackTracker } from "@normalized:N&&&entry/src/main/ets/common/SettingsEdgeBack&";
import { VIEW_DRAG_CURVE } from "@normalized:N&&&entry/src/main/ets/common/SwipeBackGesture&";
import type { BusinessError } from "@ohos:base";
import { computeDialogWidthVp } from "@normalized:N&&&entry/src/main/ets/components/UiaDialogCard&";
import { dialogTransition } from "@normalized:N&&&entry/src/main/ets/common/Transitions&";
// 原版 hb/g4：忽略 SSL 证书警告页（1:1）
// 6 个 a6.g 复选行（g4.i3：bit = 1 << i10，行序 = X1 添加顺序）：
//   ur 证书不受信任(bit1) / um 证书日期无效(bit2) / uo 证书已过期(bit4) /
//   un 证书域名与网站域名不匹配(bit8) / uq 证书尚未生效(bit16) / up 证书无效(bit32)
// 切换即时生效（g4.j3 → w9/k.a → ignoredsslwarning）。
// 工具栏右侧 k9 帮助 → 弹窗（标题 yv、正文 n_、确定）。
// Web 层消费点：TabWeb.onSslErrorEventReceive 按 e8/h0.v() 语义 (mask & I) == I 放行（主控接线）。
// 原版 n_（values-zh-rCN strings.xml）：SSL 证书说明正文
const SSL_HELP_MESSAGE: string = 'SSL 证书用于验证网站身份和加密连接。这就像是把信放在信封中再寄出，只有你和网站可以拆开这封信。\n\n' +
    '一旦你忽略 SSL 警告，则与网站的连接可能不安全，这意味着与网站传输的数据可能被人窃取。这就像把信放在一个破损的信封上然后寄出它，伪造证书的人可以拆开它。';
// g4.X1 行序与位表（1 << i10）
export class SslRow {
    readonly bit: number;
    readonly label: string;
    constructor(bit: number, label: string) {
        this.bit = bit;
        this.label = label;
    }
    static rows(): SslRow[] {
        return [
            new SslRow(SSL_BIT_UNTRUSTED, '证书不受信任'),
            new SslRow(SSL_BIT_DATE_INVALID, '证书日期无效'),
            new SslRow(SSL_BIT_EXPIRED, '证书已过期'),
            new SslRow(SSL_BIT_ID_MISMATCH, '证书域名与网站域名不匹配'),
            new SslRow(SSL_BIT_NOT_YET_VALID, '证书尚未生效'),
            new SslRow(SSL_BIT_INVALID, '证书无效')
        ];
    }
}
export class SslWhitelistPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.navPathStack = new NavPathStack();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.slideOffset = '0';
        this.store = SslWhitelistStore.getInstance();
        this.helpDialogId = -1;
        this.prefs = null;
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.slideOffset = '0';
        this.helpDialogId = -1;
    }
    private navPathStack: NavPathStack;
    private settingsEdgeBackTracker: SettingsEdgeBackTracker;
    // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
    @Local
    slideOffset: string;
    private store: SslWhitelistStore;
    // 帮助弹窗（w5.k.d0(yv).I(n_).V(ok).f0()）
    @Local
    helpDialogId: number;
    // 与 SslWhitelistStore 同一偏好文件，用于切换后立即 flush 落盘（put 只写内存）
    private prefs: preferences.Preferences | null;
    aboutToAppear(): void {
        const context = getContext(this) as common.Context;
        this.store.init(context);
        preferences.getPreferences(context, 'uia_settings').then((p: preferences.Preferences) => {
            this.prefs = p;
        }).catch((error: BusinessError) => {
            console.error(`ssl whitelist page open prefs failed: ${error.message}`);
        });
    }
    // 原版 g4.g3 → g4.j3（hb/g4.java:73-81）：切换一位后立即写 ignoredsslwarning
    // （w9.l.a(int) → q3），无"保存"按钮，点击即时生效
    private toggleRow(bit: number): void {
        this.store.toggleBit(bit);
        if (this.prefs !== null) {
            this.prefs.flush().catch((error: BusinessError) => {
                console.error(`ssl whitelist flush failed: ${error.message}`);
            });
        }
    }
    private bindAppBar(): void {
        AppBar.show({
            title: { "id": 16777433, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            rightText: { "id": 16777603, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            onBack: () => {
                this.navPathStack.pop();
            },
            onRight: () => {
                this.openHelpDialog();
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
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SslWhitelistPage.ets", line: 96, col: 9 });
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
                    Column.padding({ bottom: 20 });
                }, Column);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    ForEach.create();
                    const forEachItemGenFunction = _item => {
                        const row = _item;
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            Row.create({ space: 12 });
                            Row.width('100%');
                            Row.padding({ left: 16, right: 16, top: 20, bottom: 20 });
                            Row.alignItems(VerticalAlign.Center);
                            Row.onClick(() => {
                                // g4.j3：已置位则清除，否则置位
                                this.toggleRow(row.bit);
                            });
                        }, Row);
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            Column.create();
                            Column.alignItems(HorizontalAlign.Start);
                            Column.layoutWeight(1);
                        }, Column);
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            Text.create(row.label);
                            Text.fontSize(15);
                            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                            Text.maxLines(2);
                            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                        }, Text);
                        Text.pop();
                        Column.pop();
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            Circle.create({ width: 20, height: 20 });
                            Circle.fill((this.store.mask & row.bit) === row.bit ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : Color.Transparent);
                            Circle.stroke((this.store.mask & row.bit) === row.bit ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                            Circle.strokeWidth(1.5);
                        }, Circle);
                        Row.pop();
                    };
                    this.forEachUpdateFunction(elmtId, SslRow.rows(), forEachItemGenFunction, (row: SslRow) => `${row.bit}`, false, false);
                }, ForEach);
                ForEach.pop();
                Column.pop();
                Scroll.pop();
                Column.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/SslWhitelistPage" });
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
    // a3()：工具栏 k9 帮助 → d0(yv).I(n_).V(ok).f0()
    private openHelpDialog(): void {
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.HelpDialog();
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: true,
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.helpDialogId = dialogId;
        }).catch((error: BusinessError) => {
            console.error(`open ssl help dialog failed: ${error.message}`);
        });
    }
    HelpDialog(parent = null) {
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
            Text.create({ "id": 16777433, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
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
            Scroll.create();
            Scroll.constraintSize({ maxHeight: 360 });
            Scroll.margin({ left: 16, right: 16 });
        }, Scroll);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(SSL_HELP_MESSAGE);
            Text.fontSize(14);
            Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.width('100%');
        }, Text);
        Text.pop();
        Scroll.pop();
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
            Text.create({ "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                this.closeHelpDialog();
            });
        }, Text);
        Text.pop();
        Row.pop();
        Column.pop();
    }
    private closeHelpDialog(): void {
        if (this.helpDialogId < 0) {
            return;
        }
        this.getUIContext().getPromptAction().closeCustomDialog(this.helpDialogId);
        this.helpDialogId = -1;
    }
    rerender() {
        this.updateDirtyElements();
    }
}
export function SslWhitelistPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new SslWhitelistPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SslWhitelistPage.ets", line: 259, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "SslWhitelistPage" });
    }
}
(function () {
    if (typeof NavigationBuilderRegister === "function") {
        NavigationBuilderRegister("sslWhitelist", wrapBuilder(SslWhitelistPageBuilder));
    }
})();
