if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { TOAST_SHORT } from "@normalized:N&&&entry/src/main/ets/common/ToastDuration&";
import { showViaConfirm } from "@normalized:N&&&entry/src/main/ets/components/ViaConfirmDialog&";
import { RuleSubEntry, RULE_SUB_PRESETS } from "@normalized:N&&&entry/src/main/ets/common/Types&";
import { dialogTransition } from "@normalized:N&&&entry/src/main/ets/common/Transitions&";
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { RuleSubManager } from "@normalized:N&&&entry/src/main/ets/common/RuleSubscriptions&";
import { AdBlocker } from "@normalized:N&&&entry/src/main/ets/common/AdBlock&";
import { AppBar, AppBarSpacer } from "@normalized:N&&&entry/src/main/ets/components/AppBar&";
import { buildNavSlide } from "@normalized:N&&&entry/src/main/ets/view/PageTransitions&";
import { SettingsEdgeBackTracker } from "@normalized:N&&&entry/src/main/ets/common/SettingsEdgeBack&";
import { VIEW_DRAG_CURVE } from "@normalized:N&&&entry/src/main/ets/common/SwipeBackGesture&";
import type { BusinessError } from "@ohos:base";
import pasteboard from "@ohos:pasteboard";
import { computeDialogWidthVp } from "@normalized:N&&&entry/src/main/ets/components/UiaDialogCard&";
import { UiaDialogButton } from "@normalized:N&&&entry/src/main/ets/components/UiaDialogButton&";
const AUTO_UPDATE_DAYS: number[] = [0, 1, 3, 7, 15];
const AUTO_UPDATE_LABELS: string[] = ['从不', '每天', '每 3 天', '每周', '每 15 天'];
// z8/u3.a：相对时间（<1 分钟「刚刚」，DateUtils.getRelativeTimeSpanString zh 语义）
export function relativeUpdateTime(ts: number): string {
    const now = Date.now();
    if (ts <= 0 || ts > now) {
        return '从未更新';
    }
    const mins = Math.floor((now - ts) / 60000);
    if (mins < 1) {
        return '刚刚';
    }
    if (mins < 60) {
        return `${mins} 分钟前`;
    }
    const hours = Math.floor(mins / 60);
    if (hours < 24) {
        return `${hours} 小时前`;
    }
    const days = Math.floor(hours / 24);
    if (days === 1) {
        return '昨天';
    }
    if (days < 7) {
        return `${days} 天前`;
    }
    const d = new Date(ts);
    return `${d.getMonth() + 1}月${d.getDate()}日`;
}
export class SettingsRuleSubPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.settings = AppSettings.getInstance();
        this.navPathStack = new NavPathStack();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.subs = [];
        this.slideOffset = '0';
        this.updating = false;
        this.newUrl = 'https://';
        this.editUrl = '';
        this.editKey = '';
        this.addDialogId = -1;
        this.editDialogId = -1;
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.subs = [];
        this.slideOffset = '0';
        this.updating = false;
        this.newUrl = 'https://';
        this.editUrl = '';
        this.editKey = '';
    }
    private settings: AppSettings;
    private navPathStack: NavPathStack;
    private settingsEdgeBackTracker: SettingsEdgeBackTracker;
    // ForEach 数据源必须是本页可观测状态：settings 是普通成员（非 @Param/@Local），
    // 数组整体替换不会触发本页重建。故页面持有一份镜像，所有增删改后同步回写。
    @Local
    subs: RuleSubEntry[];
    // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
    @Local
    slideOffset: string;
    @Local
    updating: boolean;
    @Local
    newUrl: string;
    @Local
    editUrl: string;
    @Local
    editKey: string;
    private addDialogId: number;
    private editDialogId: number;
    private bindAppBar(): void {
        AppBar.show({
            title: { "id": 16777595, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            rightIcon2: { "id": 125831481, "type": 40000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            rightText: { "id": 16777849, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            onBack: () => {
                this.navPathStack.pop();
            },
            onRight: () => {
                this.updateAll();
            },
            onRight2: () => {
                this.pickToAdd();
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
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsRuleSubPage.ets", line: 87, col: 9 });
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
                    Column.create();
                    Column.width('100%');
                    Column.padding({ left: 16, right: 16, top: 13, bottom: 13 });
                    Column.alignItems(HorizontalAlign.Start);
                    Column.onClick(() => {
                        this.pickAutoUpdate();
                    });
                }, Column);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Text.create({ "id": 16777299, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.fontSize(15);
                    Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.maxLines(1);
                }, Text);
                Text.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Text.create(this.autoUpdateLabel());
                    Text.fontSize(12);
                    Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.maxLines(1);
                    Text.margin({ top: 2 });
                }, Text);
                Text.pop();
                Column.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Text.create({ "id": 16777595, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.fontSize(14);
                    Text.fontColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.width('100%');
                    Text.padding({ left: 16, right: 16, top: 12, bottom: 4 });
                }, Text);
                Text.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    ForEach.create();
                    const forEachItemGenFunction = _item => {
                        const sub = _item;
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            Row.create({ space: 12 });
                            Row.width('100%');
                            Row.padding({ left: 16, right: 16, top: 20, bottom: 20 });
                            Row.alignItems(VerticalAlign.Center);
                            Row.onClick(() => {
                                this.toggleSub(sub);
                            });
                            globalThis.Gesture.create(GesturePriority.Low);
                            LongPressGesture.create();
                            LongPressGesture.onAction(() => {
                                this.showSubMenu(sub);
                            });
                            LongPressGesture.pop();
                            globalThis.Gesture.pop();
                        }, Row);
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            Column.create();
                            Column.alignItems(HorizontalAlign.Start);
                            Column.layoutWeight(1);
                        }, Column);
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            // 原版 ib/g：名称 MIDDLE 省略；标题为空时回退 url 去 scheme
                            Text.create(this.displayName(sub));
                            // 原版 ib/g：名称 MIDDLE 省略；标题为空时回退 url 去 scheme
                            Text.fontSize(15);
                            // 原版 ib/g：名称 MIDDLE 省略；标题为空时回退 url 去 scheme
                            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                            // 原版 ib/g：名称 MIDDLE 省略；标题为空时回退 url 去 scheme
                            Text.maxLines(1);
                            // 原版 ib/g：名称 MIDDLE 省略；标题为空时回退 url 去 scheme
                            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                            // 原版 ib/g：名称 MIDDLE 省略；标题为空时回退 url 去 scheme
                            Text.ellipsisMode(EllipsisMode.CENTER);
                        }, Text);
                        // 原版 ib/g：名称 MIDDLE 省略；标题为空时回退 url 去 scheme
                        Text.pop();
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            // 原版 ib/g.java:28：「%1$d，%2$s」（规则数 + 相对更新时间 a0t/k7）
                            Text.create(`${sub.ruleCount}，${relativeUpdateTime(sub.lastUpdate)}`);
                            // 原版 ib/g.java:28：「%1$d，%2$s」（规则数 + 相对更新时间 a0t/k7）
                            Text.fontSize(12);
                            // 原版 ib/g.java:28：「%1$d，%2$s」（规则数 + 相对更新时间 a0t/k7）
                            Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                            // 原版 ib/g.java:28：「%1$d，%2$s」（规则数 + 相对更新时间 a0t/k7）
                            Text.maxLines(1);
                            // 原版 ib/g.java:28：「%1$d，%2$s」（规则数 + 相对更新时间 a0t/k7）
                            Text.margin({ top: 2 });
                        }, Text);
                        // 原版 ib/g.java:28：「%1$d，%2$s」（规则数 + 相对更新时间 a0t/k7）
                        Text.pop();
                        Column.pop();
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            // 原版 a6.o.c：CheckBox setClickable(false)/setFocusable(false) —— 纯显示。
                            // ArkUI Checkbox 无法禁用自身点击（设备 dump 中恒 clickable=true，点击仅切视觉不回写数据），
                            // 故同 SettingCheckRow 用纯绘制圆点，与原版 x8.h.d 的 16dp 圆形 drawable 一致；
                            // 交互唯一入口为整行 onClick（原版 z7/q0.F3）。
                            Circle.create({ width: 16, height: 16 });
                            // 原版 a6.o.c：CheckBox setClickable(false)/setFocusable(false) —— 纯显示。
                            // ArkUI Checkbox 无法禁用自身点击（设备 dump 中恒 clickable=true，点击仅切视觉不回写数据），
                            // 故同 SettingCheckRow 用纯绘制圆点，与原版 x8.h.d 的 16dp 圆形 drawable 一致；
                            // 交互唯一入口为整行 onClick（原版 z7/q0.F3）。
                            Circle.fill(sub.enabled ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : Color.Transparent);
                            // 原版 a6.o.c：CheckBox setClickable(false)/setFocusable(false) —— 纯显示。
                            // ArkUI Checkbox 无法禁用自身点击（设备 dump 中恒 clickable=true，点击仅切视觉不回写数据），
                            // 故同 SettingCheckRow 用纯绘制圆点，与原版 x8.h.d 的 16dp 圆形 drawable 一致；
                            // 交互唯一入口为整行 onClick（原版 z7/q0.F3）。
                            Circle.stroke(sub.enabled ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                            // 原版 a6.o.c：CheckBox setClickable(false)/setFocusable(false) —— 纯显示。
                            // ArkUI Checkbox 无法禁用自身点击（设备 dump 中恒 clickable=true，点击仅切视觉不回写数据），
                            // 故同 SettingCheckRow 用纯绘制圆点，与原版 x8.h.d 的 16dp 圆形 drawable 一致；
                            // 交互唯一入口为整行 onClick（原版 z7/q0.F3）。
                            Circle.strokeWidth(2);
                        }, Circle);
                        Row.pop();
                    };
                    this.forEachUpdateFunction(elmtId, this.subs, forEachItemGenFunction, (sub: RuleSubEntry) => `${sub.key}-${sub.enabled}-${sub.ruleCount}-${sub.lastUpdate}`, false, false);
                }, ForEach);
                ForEach.pop();
                Column.pop();
                Scroll.pop();
                Column.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/SettingsRuleSubPage" });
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
            NavDestination.translate({ x: this.slideOffset });
            NavDestination.customTransition((operation: NavigationOperation, isEnter: boolean): Array<NavDestinationTransition> | undefined => {
                return buildNavSlide(operation, isEnter, (value: string): void => {
                    this.slideOffset = value;
                });
            });
            NavDestination.onReady((ctx: NavDestinationContext) => {
                this.navPathStack = ctx.pathStack;
                this.syncFromSettings();
                this.bindAppBar();
            });
            NavDestination.onWillAppear(() => {
                this.syncFromSettings();
                this.bindAppBar();
            });
            NavDestination.onShown(() => {
                this.syncFromSettings();
                this.bindAppBar();
            });
            NavDestination.onWillDisappear(() => {
                AppBar.maybeHide(this);
            });
        }, NavDestination);
        NavDestination.pop();
    }
    // settings 侧数组变更后同步为本页可观测副本（触发 ForEach 重建）
    private syncFromSettings(): void {
        const src = this.settings.ruleSubscriptions;
        const next: RuleSubEntry[] = [];
        for (let i = 0; i < src.length; i++) {
            const s = src[i];
            next.push(new RuleSubEntry(s.key, s.name, s.url, s.enabled, s.ruleCount, s.lastUpdate, s.isPreset));
        }
        this.subs = next;
    }
    // 原版 ib/g.b()：标题为空时取 url 去掉 scheme 的前缀（仅用于展示，不改数据）
    private displayName(sub: RuleSubEntry): string {
        if (sub.name !== '') {
            return sub.name;
        }
        const url = sub.url;
        const cut = url.indexOf('://');
        return cut >= 0 ? url.substring(cut + 3) : url;
    }
    private autoUpdateLabel(): string {
        let index = 0;
        for (let i = 0; i < AUTO_UPDATE_DAYS.length; i++) {
            if (this.settings.ruleAutoUpdate >= AUTO_UPDATE_DAYS[i]) {
                index = i;
            }
        }
        return AUTO_UPDATE_LABELS[index];
    }
    private lastUpdateLabel(ts: number): string {
        return relativeUpdateTime(ts);
    }
    private pickAutoUpdate(): void {
        const sheets: SheetInfo[] = [];
        for (let i = 0; i < AUTO_UPDATE_DAYS.length; i++) {
            const days = AUTO_UPDATE_DAYS[i];
            sheets.push({
                title: AUTO_UPDATE_LABELS[i],
                action: (): void => {
                    this.settings.setRuleAutoUpdate(days);
                }
            });
        }
        ActionSheet.show({
            title: { "id": 16777299, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            message: '',
            sheets: sheets
        });
    }
    // 原版 G3/t3：长按菜单 [预览(W)/更新(ch)/编辑(D)/复制链接(s)/删除(x)]
    private showSubMenu(sub: RuleSubEntry): void {
        ActionSheet.show({
            title: sub.name,
            message: '',
            sheets: [
                {
                    title: { "id": 16777265, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                    action: (): void => {
                        this.previewSub(sub);
                    }
                },
                {
                    title: { "id": 16777849, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                    action: (): void => {
                        this.updateOne(sub);
                    }
                },
                {
                    title: { "id": 16777393, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                    action: (): void => {
                        this.openEditDialog(sub);
                    }
                },
                {
                    title: { "id": 16777346, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                    action: (): void => {
                        this.copyLink(sub);
                    }
                },
                {
                    title: { "id": 16777355, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                    action: (): void => {
                        this.confirmRemove(sub);
                    }
                }
            ]
        });
    }
    // 原版 t3:0：预览 → 独立预览页（z7/v0，参数 path/title）
    private previewSub(sub: RuleSubEntry): void {
        this.navPathStack.pushPathByName('rulePreview', { 'key': sub.key, 'title': sub.name } as Record<string, string>);
    }
    // 原版 t3:1：更新单条（a0q 开始更新…）
    private updateOne(sub: RuleSubEntry): void {
        const context = this.getUIContext().getHostContext();
        if (context === undefined || this.updating) {
            return;
        }
        this.getUIContext().getPromptAction().showToast({ message: { "id": 16777506, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: TOAST_SHORT });
        this.updating = true;
        RuleSubManager.getInstance().updateSubscription(context, sub).then((count: number) => {
            this.settings.updateRuleSubEntry(sub.key, count, Date.now());
            this.syncFromSettings();
            this.reloadBlocker();
            this.getUIContext().getPromptAction().showToast({ message: { "id": 16777505, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: TOAST_SHORT });
        }).catch((error: BusinessError) => {
            console.error(`update sub failed: ${error.message}`);
            this.getUIContext().getPromptAction().showToast({ message: `规则更新失败：${error.message}`, duration: TOAST_SHORT });
        }).finally(() => {
            this.updating = false;
        });
    }
    // 原版 K3：更新全部已启用（h3 正在开始下载… → a0k 订阅规则更新完成。）
    private updateAll(): void {
        const context = this.getUIContext().getHostContext();
        if (context === undefined || this.updating) {
            return;
        }
        const targets: RuleSubEntry[] = [];
        for (let i = 0; i < this.settings.ruleSubscriptions.length; i++) {
            if (this.settings.ruleSubscriptions[i].enabled) {
                targets.push(this.settings.ruleSubscriptions[i]);
            }
        }
        if (targets.length === 0) {
            return;
        }
        this.updating = true;
        this.getUIContext().getPromptAction().showToast({ message: { "id": 16777568, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: TOAST_SHORT });
        const manager = RuleSubManager.getInstance();
        let done = 0;
        let succeeded = 0;
        for (let i = 0; i < targets.length; i++) {
            const sub = targets[i];
            manager.updateSubscription(context, sub).then((count: number) => {
                this.settings.updateRuleSubEntry(sub.key, count, Date.now());
                this.syncFromSettings();
                succeeded++;
            }).catch((error: BusinessError) => {
                console.error(`update sub failed: ${sub.key}, ${error.message}`);
            }).finally(() => {
                done = done + 1;
                if (done === targets.length) {
                    this.updating = false;
                    this.reloadBlocker();
                    const message = succeeded === targets.length
                        ? { "id": 16777505, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : `规则更新完成：成功 ${succeeded}/${targets.length}，失败 ${targets.length - succeeded}`;
                    this.getUIContext().getPromptAction().showToast({ message: message, duration: TOAST_SHORT });
                }
            });
        }
    }
    // 原版 z7/q0.F3：点击仅切换启用（无自动下载超集行为）
    // 原版 cVar.h(!f()) + notifyItemChanged：按 key 回查当前值再取反，避免闭包持有过期套接字
    private toggleSub(sub: RuleSubEntry): void {
        const current = this.settings.ruleSubscriptions.find((s: RuleSubEntry): boolean => s.key === sub.key);
        const enabled = current !== undefined ? current.enabled : sub.enabled;
        this.settings.setRuleSubEnabled(sub.key, !enabled);
        this.syncFromSettings();
        this.reloadBlocker();
    }
    // 原版 l3：删除（fl 你确定删除 %s 吗？）
    private confirmRemove(sub: RuleSubEntry): void {
        showViaConfirm(this.getUIContext(), {
            message: `你确定删除 ${sub.name} 吗？`,
            primaryButton: {
                value: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: (): void => {
                }
            },
            secondaryButton: {
                value: { "id": 16777355, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                fontColor: { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: (): void => {
                    this.removeSub(sub);
                }
            }
        });
    }
    private removeSub(sub: RuleSubEntry): void {
        const context = this.getUIContext().getHostContext();
        if (context === undefined) {
            return;
        }
        this.settings.removeRuleSub(sub.key);
        this.syncFromSettings();
        RuleSubManager.getInstance().removeSubFiles(context, sub.key);
        this.reloadBlocker();
    }
    private reloadBlocker(): void {
        const context = this.getUIContext().getHostContext();
        if (context === undefined) {
            return;
        }
        RuleSubManager.getInstance().loadEnabledInto(context, this.settings.ruleSubscriptions, AdBlocker.getInstance());
    }
    // 原版 t3:3：复制链接（zd 已复制链接）
    private copyLink(sub: RuleSubEntry): void {
        const data = pasteboard.createData(pasteboard.MIMETYPE_TEXT_PLAIN, sub.url);
        pasteboard.getSystemPasteboard().setData(data).then(() => {
            this.getUIContext().getPromptAction().showToast({ message: { "id": 16777343, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: TOAST_SHORT });
        });
    }
    // 原版 z3/u3/m3：＋新建 → 未添加预设单选 + 自定义(ey)
    private pickToAdd(): void {
        const existing: string[] = [];
        for (let i = 0; i < this.settings.ruleSubscriptions.length; i++) {
            existing.push(this.settings.ruleSubscriptions[i].url);
        }
        const candidates: RuleSubEntry[] = [];
        for (let i = 0; i < RULE_SUB_PRESETS.length; i++) {
            if (existing.indexOf(RULE_SUB_PRESETS[i].url) < 0) {
                candidates.push(RULE_SUB_PRESETS[i]);
            }
        }
        const sheets: SheetInfo[] = [];
        for (let i = 0; i < candidates.length; i++) {
            const preset = candidates[i];
            sheets.push({
                title: preset.name,
                action: (): void => {
                    this.settings.addRuleSub(preset.name, preset.url);
                    this.syncFromSettings();
                }
            });
        }
        sheets.push({
            title: { "id": 16777245, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            action: (): void => {
                this.openAddDialog();
            }
        });
        ActionSheet.show({
            title: { "id": 16777528, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            message: '',
            sheets: sheets
        });
    }
    // 原版 B3(-1,null)：自定义添加对话框（b8 添加规则订阅，输入预填 https://，hint kh 地址）
    private openAddDialog(): void {
        this.newUrl = 'https://';
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.AddSubDialog();
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: true,
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.addDialogId = dialogId;
        }).catch((error: BusinessError) => {
            console.error(`open add sub dialog failed: ${error.message}`);
        });
    }
    private closeAddDialog(): void {
        if (this.addDialogId < 0) {
            return;
        }
        this.getUIContext().getPromptAction().closeCustomDialog(this.addDialogId);
        this.addDialogId = -1;
    }
    // 原版 y3：校验 URL（a0z 链接无效。）+ 去重（jd 此规则订阅已存在。），名称取 host
    private applyUrl(newUrl: string): boolean {
        const url = newUrl.trim();
        if (!url.startsWith('http://') && !url.startsWith('https://')) {
            this.getUIContext().getPromptAction().showToast({ message: { "id": 16777507, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: TOAST_SHORT });
            return false;
        }
        // 原版 D3：equalsIgnoreCase 比较 url
        for (let i = 0; i < this.settings.ruleSubscriptions.length; i++) {
            if (this.settings.ruleSubscriptions[i].url.toLowerCase() === url.toLowerCase()) {
                this.getUIContext().getPromptAction().showToast({ message: { "id": 16777594, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: TOAST_SHORT });
                return false;
            }
        }
        return true;
    }
    private hostOf(url: string): string {
        const rest = url.indexOf('://') >= 0 ? url.substring(url.indexOf('://') + 3) : url;
        const cut = rest.indexOf('/');
        return cut > 0 ? rest.substring(0, cut) : rest;
    }
    // 原版 B3(i10, cVar)：编辑对话框（hd 编辑规则订阅，输入预填当前 URL，hint kh 地址）
    private openEditDialog(sub: RuleSubEntry): void {
        this.editKey = sub.key;
        this.editUrl = sub.url;
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.EditSubDialog();
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: true,
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.editDialogId = dialogId;
        }).catch((error: BusinessError) => {
            console.error(`open edit sub dialog failed: ${error.message}`);
        });
    }
    private closeEditDialog(): void {
        if (this.editDialogId < 0) {
            return;
        }
        this.getUIContext().getPromptAction().closeCustomDialog(this.editDialogId);
        this.editDialogId = -1;
    }
    AddSubDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create({ space: 14 });
            Column.width('100%');
            Column.padding(24);
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777528, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.width('100%');
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            TextInput.create({ text: this.newUrl });
            TextInput.width('100%');
            TextInput.height(44);
            TextInput.fontSize(14);
            TextInput.placeholderColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.onChange((value: string) => {
                this.newUrl = value;
            });
        }, TextInput);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Blank.create();
            Blank.layoutWeight(1);
        }, Blank);
        Blank.pop();
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new UiaDialogButton(this, { label: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, onAction: () => {
                            this.closeAddDialog();
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsRuleSubPage.ets", line: 575, col: 9 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                this.closeAddDialog();
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        label: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                    });
                }
            }, { name: "UiaDialogButton" });
        }
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new UiaDialogButton(this, { label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, onAction: () => {
                            const url = this.newUrl.trim();
                            if (this.applyUrl(url)) {
                                this.settings.addRuleSub(this.hostOf(url), url);
                                this.syncFromSettings();
                                this.closeAddDialog();
                            }
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsRuleSubPage.ets", line: 578, col: 9 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                const url = this.newUrl.trim();
                                if (this.applyUrl(url)) {
                                    this.settings.addRuleSub(this.hostOf(url), url);
                                    this.syncFromSettings();
                                    this.closeAddDialog();
                                }
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                    });
                }
            }, { name: "UiaDialogButton" });
        }
        Row.pop();
        Column.pop();
    }
    EditSubDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create({ space: 14 });
            Column.width('100%');
            Column.padding(24);
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777569, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.width('100%');
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            TextInput.create({ text: this.editUrl });
            TextInput.width('100%');
            TextInput.height(44);
            TextInput.fontSize(14);
            TextInput.placeholderColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextInput.onChange((value: string) => {
                this.editUrl = value;
            });
        }, TextInput);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Blank.create();
            Blank.layoutWeight(1);
        }, Blank);
        Blank.pop();
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new UiaDialogButton(this, { label: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, onAction: () => {
                            this.closeEditDialog();
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsRuleSubPage.ets", line: 615, col: 9 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                this.closeEditDialog();
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        label: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                    });
                }
            }, { name: "UiaDialogButton" });
        }
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new UiaDialogButton(this, { label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, onAction: () => {
                            const url = this.editUrl.trim();
                            const sub = this.settings.ruleSubscriptions.find((s: RuleSubEntry): boolean => s.key === this.editKey);
                            const others: RuleSubEntry[] = this.settings.ruleSubscriptions.filter((s: RuleSubEntry): boolean => s.key !== this.editKey);
                            let dup = false;
                            for (let i = 0; i < others.length; i++) {
                                // 原版 D3：equalsIgnoreCase
                                if (others[i].url.toLowerCase() === url.toLowerCase()) {
                                    dup = true;
                                }
                            }
                            if (!url.startsWith('http://') && !url.startsWith('https://')) {
                                this.getUIContext().getPromptAction().showToast({ message: { "id": 16777507, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: TOAST_SHORT });
                                return;
                            }
                            if (dup) {
                                this.getUIContext().getPromptAction().showToast({ message: { "id": 16777594, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: TOAST_SHORT });
                                return;
                            }
                            if (sub !== undefined) {
                                sub.url = url;
                                this.settings.saveRuleSubs();
                                this.syncFromSettings();
                                this.reloadBlocker();
                            }
                            this.closeEditDialog();
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsRuleSubPage.ets", line: 618, col: 9 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                const url = this.editUrl.trim();
                                const sub = this.settings.ruleSubscriptions.find((s: RuleSubEntry): boolean => s.key === this.editKey);
                                const others: RuleSubEntry[] = this.settings.ruleSubscriptions.filter((s: RuleSubEntry): boolean => s.key !== this.editKey);
                                let dup = false;
                                for (let i = 0; i < others.length; i++) {
                                    // 原版 D3：equalsIgnoreCase
                                    if (others[i].url.toLowerCase() === url.toLowerCase()) {
                                        dup = true;
                                    }
                                }
                                if (!url.startsWith('http://') && !url.startsWith('https://')) {
                                    this.getUIContext().getPromptAction().showToast({ message: { "id": 16777507, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: TOAST_SHORT });
                                    return;
                                }
                                if (dup) {
                                    this.getUIContext().getPromptAction().showToast({ message: { "id": 16777594, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: TOAST_SHORT });
                                    return;
                                }
                                if (sub !== undefined) {
                                    sub.url = url;
                                    this.settings.saveRuleSubs();
                                    this.syncFromSettings();
                                    this.reloadBlocker();
                                }
                                this.closeEditDialog();
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                    });
                }
            }, { name: "UiaDialogButton" });
        }
        Row.pop();
        Column.pop();
    }
    rerender() {
        this.updateDirtyElements();
    }
}
export function SettingsRuleSubPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new SettingsRuleSubPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsRuleSubPage.ets", line: 659, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "SettingsRuleSubPage" });
    }
}
(function () {
    if (typeof NavigationBuilderRegister === "function") {
        NavigationBuilderRegister("ruleSub", wrapBuilder(SettingsRuleSubPageBuilder));
    }
})();
