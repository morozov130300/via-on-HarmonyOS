if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { computeDialogWidthVp } from "@normalized:N&&&entry/src/main/ets/components/UiaDialogCard&";
import { AppBar, AppBarSpacer } from "@normalized:N&&&entry/src/main/ets/components/AppBar&";
import { UiaIcon } from "@normalized:N&&&entry/src/main/ets/components/UiaIcon&";
import { menuKeyToNumericId } from "@normalized:N&&&entry/src/main/ets/common/MenuItems&";
import { consumeSearchTarget, SearchTargetHost } from "@normalized:N&&&entry/src/main/ets/common/SettingsSearchLocator&";
import { MENU_DEFAULT_ORDER, MENU_INITIAL_DISPLAYED, MENU_INITIAL_HIDDEN, isMenuId, menuIcon, menuLabel, menuSkinIconName } from "@normalized:N&&&entry/src/main/ets/common/MenuItems&";
import { ACCELERATE_DECELERATE_CURVE } from "@normalized:N&&&entry/src/main/ets/common/Transitions&";
import { buildNavSlide } from "@normalized:N&&&entry/src/main/ets/view/PageTransitions&";
import { SettingsEdgeBackTracker } from "@normalized:N&&&entry/src/main/ets/common/SettingsEdgeBack&";
import { VIEW_DRAG_CURVE } from "@normalized:N&&&entry/src/main/ets/common/SwipeBackGesture&";
const KIND_ACTIVE: string = 'active';
const KIND_SEPARATOR_TOP: string = 'sep_top';
const KIND_SEPARATOR_BOTTOM: string = 'sep_bottom';
const KIND_POOL: string = 'pool';
// 提示行高度：14sp 文字 + 上下 margin16/padding16 ≈ 16+16+22 ≈ 54vp
const SEP_HEIGHT: number = 54;
// 单元格高度：15dp padding + 图标(24) + 2dp + 文字(2×15) + 15dp ≈ 76dp（i8/o.d 数值）
const CELL_HEIGHT: number = 76;
// 原版 i8/s.A3() → adapter.p(...) → notifyItemMoved → DefaultItemAnimator.X()（move 分支）
//   X() 用 setDuration(n())，n() 返回 RecyclerView.l.f1246e，初值 250（RecyclerView.java:1366）
//   插值器：e.java:536-540 e0() 里 f1391s = new ValueAnimator().getInterpolator()
//   = ValueAnimator.sDefaultInterpolator = AccelerateDecelerateInterpolator
// （四个 getter 别再混：l()=120 add / m()=250 change / n()=250 move / o()=120 remove）
// 故此处为 250ms + accelerate_decelerate，不是移植侧原先自造的 220ms + EaseOut。
const MENU_MOVE_DURATION: number = 250;
class FlatMenuItem {
    kind: string;
    id: string;
    constructor(kind: string, id: string) {
        this.kind = kind;
        this.id = id;
    }
}
export class SettingsMenuPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.settings = AppSettings.getInstance();
        this.navPathStack = new NavPathStack();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.slideOffset = '0';
        this.items = [];
        this.layoutOptions = {
            regularSize: [1, 1],
            irregularIndexes: [0]
        };
        this.persistTimer = -1;
        this.resetDialogId = -1;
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
        this.items = [];
        this.layoutOptions = {
            regularSize: [1, 1],
            irregularIndexes: [0]
        };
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
    // 单一扁平数组：sep_top → active… → sep_bottom → pool…（与 i8/s.y3 同构）
    @Local
    items: FlatMenuItem[];
    // 两条全宽提示行都依赖 irregularIndexes
    @Local
    layoutOptions: GridLayoutOptions;
    // 拖拽过程中 onMove 连续落位，持久化做防抖（原版在 onPause/onSave 一次性 z3()）
    private persistTimer: number;
    aboutToAppear(): void {
        this.loadFromSettings();
    }
    async aboutToDisappear(): Promise<void> {
        if (this.persistTimer >= 0) {
            clearTimeout(this.persistTimer);
            this.persistTimer = -1;
        }
        await this.persistNow();
    }
    // 对应 i8/s.w3()：displayedmenus(t0) 顺序构建当前菜单区；hiddenmenus(F2) 构建池区；
    // c() 集合里未出现在两表中的 id（新版新增条目）按升序补进池区尾部。
    private loadFromSettings(): void {
        const active: string[] = [];
        const pool: string[] = [];
        const seen: Set<string> = new Set<string>();
        // t0(): menuOrder 中的 id 进当前菜单区
        for (let i = 0; i < this.settings.menuOrder.length; i++) {
            const id = this.settings.menuOrder[i];
            if (isMenuId(id) && !seen.has(id)) {
                seen.add(id);
                active.push(id);
            }
        }
        // F2(): menuHidden 中的 id 进池区（保持用户排序）
        for (let i = 0; i < this.settings.menuHidden.length; i++) {
            const id = this.settings.menuHidden[i];
            if (isMenuId(id) && !seen.has(id)) {
                seen.add(id);
                pool.push(id);
            }
        }
        // c() 集合剩余（从未写入 order/hidden 的新条目）：排序后补进池区（i8/s.w3 else 分支）
        for (let i = 0; i < MENU_DEFAULT_ORDER.length; i++) {
            const id = MENU_DEFAULT_ORDER[i];
            if (!seen.has(id)) {
                seen.add(id);
                pool.push(id);
            }
        }
        // i8/s.p3：设置(id10)必须留在当前菜单区
        if (active.indexOf('settings') < 0) {
            active.push('settings');
        }
        const flat: FlatMenuItem[] = [new FlatMenuItem(KIND_SEPARATOR_TOP, '')];
        for (let i = 0; i < active.length; i++) {
            flat.push(new FlatMenuItem(KIND_ACTIVE, active[i]));
        }
        flat.push(new FlatMenuItem(KIND_SEPARATOR_BOTTOM, ''));
        for (let i = 0; i < pool.length; i++) {
            flat.push(new FlatMenuItem(KIND_POOL, pool[i]));
        }
        this.items = flat;
        this.refreshSeparatorIndex();
    }
    private separatorIndexes(): number[] {
        const out: number[] = [];
        for (let i = 0; i < this.items.length; i++) {
            if (this.items[i].kind === KIND_SEPARATOR_TOP || this.items[i].kind === KIND_SEPARATOR_BOTTOM) {
                out.push(i);
            }
        }
        return out;
    }
    private refreshSeparatorIndex(): void {
        this.layoutOptions = {
            regularSize: [1, 1],
            irregularIndexes: this.separatorIndexes()
        };
    }
    // 第一条提示行之后、第二条提示行之前 = 当前菜单区（u3/v3 语义）
    private activeRange(): number[] {
        let start = -1;
        let end = -1;
        for (let i = 0; i < this.items.length; i++) {
            if (this.items[i].kind === KIND_SEPARATOR_TOP) {
                start = i;
            }
            else if (this.items[i].kind === KIND_SEPARATOR_BOTTOM) {
                end = i;
                break;
            }
        }
        const range: number[] = [start, end];
        return range;
    }
    // 对应 i8/s.A3()：active 移除后插入 pool 首位；pool 移除后追加 active，随后 y3() 重建列表。
    // 设置(id10)不可移出菜单区（g3 里 b()==10 直接 return）。
    private onCellClick(item: FlatMenuItem): void {
        if (item.id === 'settings') {
            return;
        }
        const clickedIndex = this.indexOfItem(item);
        if (clickedIndex < 0) {
            return;
        }
        const active: string[] = [];
        const pool: string[] = [];
        for (let i = 0; i < this.items.length; i++) {
            const row = this.items[i];
            if (row.kind === KIND_ACTIVE) {
                active.push(row.id);
            }
            else if (row.kind === KIND_POOL) {
                pool.push(row.id);
            }
        }
        const activeIndex = active.indexOf(item.id);
        if (activeIndex >= 0) {
            active.splice(activeIndex, 1);
            pool.unshift(item.id);
        }
        else {
            const poolIndex = pool.indexOf(item.id);
            if (poolIndex < 0) {
                return;
            }
            pool.splice(poolIndex, 1);
            active.push(item.id);
        }
        this.getUIContext().animateTo({
            duration: MENU_MOVE_DURATION, curve: ACCELERATE_DECELERATE_CURVE
        }, () => {
            this.rebuildItems(active, pool);
            this.persistNow().catch((error: Error) => {
                console.error(`persist menu layout failed: ${error.message}`);
            });
        });
    }
    private rebuildItems(active: string[], pool: string[]): void {
        const rebuilt: FlatMenuItem[] = [new FlatMenuItem(KIND_SEPARATOR_TOP, '')];
        for (let i = 0; i < active.length; i++) {
            rebuilt.push(new FlatMenuItem(KIND_ACTIVE, active[i]));
        }
        rebuilt.push(new FlatMenuItem(KIND_SEPARATOR_BOTTOM, ''));
        for (let i = 0; i < pool.length; i++) {
            rebuilt.push(new FlatMenuItem(KIND_POOL, pool[i]));
        }
        this.items = rebuilt;
        this.refreshSeparatorIndex();
    }
    private indexOfItem(item: FlatMenuItem): number {
        for (let i = 0; i < this.items.length; i++) {
            if (this.items[i].id === item.id && this.items[i].kind === item.kind) {
                return i;
            }
        }
        return -1;
    }
    // 对应 i8/s.x3()：按原版 s3/u3/v3/o3/t3 将 adapter 目标行映射到分区数组下标。
    private onFlatMove(from: number, to: number): void {
        if (from === to || from < 0 || to < 0 || from >= this.items.length || to >= this.items.length) {
            return;
        }
        const moving = this.items[from];
        if (moving.kind !== KIND_ACTIVE && moving.kind !== KIND_POOL) {
            return;
        }
        const active: string[] = [];
        const pool: string[] = [];
        for (let i = 0; i < this.items.length; i++) {
            if (this.items[i].kind === KIND_ACTIVE) {
                active.push(this.items[i].id);
            }
            else if (this.items[i].kind === KIND_POOL) {
                pool.push(this.items[i].id);
            }
        }
        const activeIndex = active.indexOf(moving.id);
        const poolIndex = pool.indexOf(moving.id);
        const wasActive = activeIndex >= 0;
        if (!wasActive && poolIndex < 0) {
            return;
        }
        const oldS3 = active.length + 1;
        if (moving.id === 'settings' && wasActive && to >= oldS3) {
            return;
        }
        const newActive = active.slice();
        const newPool = pool.slice();
        if (wasActive) {
            newActive.splice(activeIndex, 1);
        }
        else {
            newPool.splice(poolIndex, 1);
        }
        const newS3 = newActive.length + 1;
        if (to === newS3) {
            if (wasActive) {
                newActive.push(moving.id);
            }
            else {
                newPool.unshift(moving.id);
            }
        }
        else if (to > 0 && to < newS3) {
            const target = Math.max(0, Math.min(to - 1, newActive.length));
            newActive.splice(target, 0, moving.id);
        }
        else if (to > newS3 && to < this.items.length) {
            const target = Math.max(0, Math.min(to - newS3 - 1, newPool.length));
            newPool.splice(target, 0, moving.id);
        }
        else {
            return;
        }
        this.rebuildItems(newActive, newPool);
        this.schedulePersist();
    }
    private schedulePersist(): void {
        if (this.persistTimer >= 0) {
            clearTimeout(this.persistTimer);
        }
        this.persistTimer = setTimeout(() => {
            this.persistTimer = -1;
            this.persistNow().catch((error: Error) => {
                console.error(`persist menu layout failed: ${error.message}`);
            });
        }, 300);
    }
    // 对应 i8/s.z3()：保存 displayedmenus / hiddenmenus（settings.p3 保证设置在菜单区）
    private async persistNow(): Promise<void> {
        const order: string[] = [];
        const hidden: string[] = [];
        for (let i = 0; i < this.items.length; i++) {
            const item = this.items[i];
            if (item.kind === KIND_ACTIVE) {
                order.push(item.id);
            }
            else if (item.kind === KIND_POOL) {
                hidden.push(item.id);
            }
        }
        if (order.indexOf('settings') < 0) {
            order.push('settings');
        }
        await this.persistCurrentLayout(order, hidden);
    }
    private persistCurrentLayout(order: string[], hidden: string[]): Promise<void> {
        return this.settings.setMenuLayout(order, hidden);
    }
    private resetToDefault(): void {
        const defaultOrder = MENU_INITIAL_DISPLAYED.slice();
        const defaultHidden = MENU_INITIAL_HIDDEN.slice();
        this.settings.menuOrder = defaultOrder;
        this.settings.menuHidden = defaultHidden;
        this.settings.menuOrderInitialized = true;
        this.persistCurrentLayout(defaultOrder, defaultHidden).catch((error: Error) => {
            console.error(`reset menu layout failed: ${error.message}`);
        });
        this.loadFromSettings();
    }
    // i8/s.a3：右上「重置」→ w5/k 确认弹窗（标题 rw「重置为默认设置」/ 正文 g8「你确定继续吗？」/
    // 确认 ao「重置」/ 取消 R.string.cancel）。布局 u：标题16sp粗体、正文14sp、按钮14sp #6f8de1。
    // 弹窗背景 drawable t/u：圆角 18dp、描边 1dp #30808080、底色 日#ffffff/夜#1c1b1d、dim 0.4。
    // 圆角/底色/描边都落在内容根节点自身（openCustomDialog backgroundColor 透明，
    // 避免 openCustomDialog 默认底板再套一层圆角）。
    private confirmReset(): void {
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.ResetConfirmDialog();
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: true,
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.resetDialogId = dialogId;
        }).catch(() => {
            console.error('open menu reset dialog failed');
        });
    }
    private resetDialogId: number;
    private closeResetDialog(): void {
        if (this.resetDialogId < 0) {
            return;
        }
        this.getUIContext().getPromptAction().closeCustomDialog(this.resetDialogId);
        this.resetDialogId = -1;
    }
    ResetConfirmDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // w5/k.m + layout u + drawable t/u：根节点自身就是弹窗卡（圆角18dp+描边+底色），
            // 圆角画在最外层内容节点上，openCustomDialog 底板透明，不再多套一层壳
            Column.create();
            // w5/k.m + layout u + drawable t/u：根节点自身就是弹窗卡（圆角18dp+描边+底色），
            // 圆角画在最外层内容节点上，openCustomDialog 底板透明，不再多套一层壳
            Column.width('100%');
            // w5/k.m + layout u + drawable t/u：根节点自身就是弹窗卡（圆角18dp+描边+底色），
            // 圆角画在最外层内容节点上，openCustomDialog 底板透明，不再多套一层壳
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            // w5/k.m + layout u + drawable t/u：根节点自身就是弹窗卡（圆角18dp+描边+底色），
            // 圆角画在最外层内容节点上，openCustomDialog 底板透明，不再多套一层壳
            Column.borderRadius(18);
            // w5/k.m + layout u + drawable t/u：根节点自身就是弹窗卡（圆角18dp+描边+底色），
            // 圆角画在最外层内容节点上，openCustomDialog 底板透明，不再多套一层壳
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 标题 style a7→a0：16sp 粗体 attr ac，padding 上下8 左右16，margin 底 6
            Text.create({ "id": 16777786, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            // 标题 style a7→a0：16sp 粗体 attr ac，padding 上下8 左右16，margin 底 6
            Text.fontSize(16);
            // 标题 style a7→a0：16sp 粗体 attr ac，padding 上下8 左右16，margin 底 6
            Text.fontWeight(FontWeight.Bold);
            // 标题 style a7→a0：16sp 粗体 attr ac，padding 上下8 左右16，margin 底 6
            Text.fontColor({ "id": 16777891, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            // 标题 style a7→a0：16sp 粗体 attr ac，padding 上下8 左右16，margin 底 6
            Text.maxLines(1);
            // 标题 style a7→a0：16sp 粗体 attr ac，padding 上下8 左右16，margin 底 6
            Text.textAlign(TextAlign.Start);
            // 标题 style a7→a0：16sp 粗体 attr ac，padding 上下8 左右16，margin 底 6
            Text.width('100%');
            // 标题 style a7→a0：16sp 粗体 attr ac，padding 上下8 左右16，margin 底 6
            Text.padding({ left: 16, right: 16, top: 20, bottom: 8 });
            // 标题 style a7→a0：16sp 粗体 attr ac，padding 上下8 左右16，margin 底 6
            Text.margin({ bottom: 6 });
        }, Text);
        // 标题 style a7→a0：16sp 粗体 attr ac，padding 上下8 左右16，margin 底 6
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 正文 style a6：14sp attr ac，行距 4dp，padding 上下8 左右16
            Text.create({ "id": 16777785, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            // 正文 style a6：14sp attr ac，行距 4dp，padding 上下8 左右16
            Text.fontSize(14);
            // 正文 style a6：14sp attr ac，行距 4dp，padding 上下8 左右16
            Text.fontColor({ "id": 16777891, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            // 正文 style a6：14sp attr ac，行距 4dp，padding 上下8 左右16
            Text.lineHeight(22);
            // 正文 style a6：14sp attr ac，行距 4dp，padding 上下8 左右16
            Text.width('100%');
            // 正文 style a6：14sp attr ac，行距 4dp，padding 上下8 左右16
            Text.padding({ left: 16, right: 16, top: 8, bottom: 8 });
        }, Text);
        // 正文 style a6：14sp attr ac，行距 4dp，padding 上下8 左右16
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 按钮行：gravity end，取消在左，重置在右（style y：14sp @color/p、minWidth 56、padding16）
            Row.create();
            // 按钮行：gravity end，取消在左，重置在右（style y：14sp @color/p、minWidth 56、padding16）
            Row.width('100%');
            // 按钮行：gravity end，取消在左，重置在右（style y：14sp @color/p、minWidth 56、padding16）
            Row.justifyContent(FlexAlign.End);
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                this.closeResetDialog();
            });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777784, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding(16);
            Text.onClick(() => {
                this.resetToDefault();
                this.closeResetDialog();
            });
        }, Text);
        Text.pop();
        // 按钮行：gravity end，取消在左，重置在右（style y：14sp @color/p、minWidth 56、padding16）
        Row.pop();
        // w5/k.m + layout u + drawable t/u：根节点自身就是弹窗卡（圆角18dp+描边+底色），
        // 圆角画在最外层内容节点上，openCustomDialog 底板透明，不再多套一层壳
        Column.pop();
    }
    private bindAppBar(): void {
        AppBar.show({
            title: { "id": 16777352, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            rightText: { "id": 16777783, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            onBack: () => {
                this.navPathStack.pop();
            },
            onRight: () => {
                this.confirmReset();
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
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsMenuPage.ets", line: 483, col: 9 });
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
                    if (this.items.length > 0) {
                        this.ifElseBranchUpdateFunction(0, () => {
                            if (!If.canRetake('searchScroll')) {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    Grid.create(this.scroller, this.layoutOptions);
                                    Grid.columnsTemplate('1fr 1fr 1fr 1fr 1fr');
                                    Grid.columnsGap(0);
                                    Grid.rowsGap(0);
                                    Grid.scrollBar(BarState.Off);
                                    Grid.layoutWeight(1);
                                    Grid.padding({ left: 0, right: 0 });
                                    Grid.id('searchScroll');
                                }, Grid);
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    ForEach.create();
                                    ForEach.onMove((from: number, to: number) => {
                                        this.onFlatMove(from, to);
                                    });
                                    const forEachItemGenFunction = _item => {
                                        const item = _item;
                                        {
                                            const itemCreation2 = (elmtId, isInitialRender) => {
                                                GridItem.create(() => { }, false);
                                                GridItem.id('ssi_s_' + menuKeyToNumericId(item.id));
                                                GridItem.id('ssi_s_' + menuKeyToNumericId(item.id));
                                                GridItem.height(item.kind === KIND_ACTIVE || item.kind === KIND_POOL ? CELL_HEIGHT : SEP_HEIGHT);
                                            };
                                            const observedDeepRender = () => {
                                                this.observeComponentCreation2(itemCreation2, GridItem);
                                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                                    If.create();
                                                    if (item.kind === KIND_SEPARATOR_TOP) {
                                                        this.ifElseBranchUpdateFunction(0, () => {
                                                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                                                // i8/y.d：上下 margin16、左右 padding16、14sp、色 attr ad
                                                                // 原版 i8/s.y3() 无条件添加两条提示行——区空也显示，与原版一致
                                                                Text.create({ "id": 16777391, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                                                // i8/y.d：上下 margin16、左右 padding16、14sp、色 attr ad
                                                                // 原版 i8/s.y3() 无条件添加两条提示行——区空也显示，与原版一致
                                                                Text.fontSize(14);
                                                                // i8/y.d：上下 margin16、左右 padding16、14sp、色 attr ad
                                                                // 原版 i8/s.y3() 无条件添加两条提示行——区空也显示，与原版一致
                                                                Text.fontColor({ "id": 16777912, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                                                // i8/y.d：上下 margin16、左右 padding16、14sp、色 attr ad
                                                                // 原版 i8/s.y3() 无条件添加两条提示行——区空也显示，与原版一致
                                                                Text.width('100%');
                                                                // i8/y.d：上下 margin16、左右 padding16、14sp、色 attr ad
                                                                // 原版 i8/s.y3() 无条件添加两条提示行——区空也显示，与原版一致
                                                                Text.textAlign(TextAlign.Center);
                                                                // i8/y.d：上下 margin16、左右 padding16、14sp、色 attr ad
                                                                // 原版 i8/s.y3() 无条件添加两条提示行——区空也显示，与原版一致
                                                                Text.height('100%');
                                                                // i8/y.d：上下 margin16、左右 padding16、14sp、色 attr ad
                                                                // 原版 i8/s.y3() 无条件添加两条提示行——区空也显示，与原版一致
                                                                Text.padding({ left: 16, right: 16, top: 16, bottom: 16 });
                                                            }, Text);
                                                            // i8/y.d：上下 margin16、左右 padding16、14sp、色 attr ad
                                                            // 原版 i8/s.y3() 无条件添加两条提示行——区空也显示，与原版一致
                                                            Text.pop();
                                                        });
                                                    }
                                                    else if (item.kind === KIND_SEPARATOR_BOTTOM) {
                                                        this.ifElseBranchUpdateFunction(1, () => {
                                                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                                                Text.create({ "id": 16777390, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                                                Text.fontSize(14);
                                                                Text.fontColor({ "id": 16777912, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                                                Text.width('100%');
                                                                Text.textAlign(TextAlign.Center);
                                                                Text.height('100%');
                                                                Text.padding({ left: 16, right: 16, top: 16, bottom: 16 });
                                                            }, Text);
                                                            Text.pop();
                                                        });
                                                    }
                                                    else {
                                                        this.ifElseBranchUpdateFunction(2, () => {
                                                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                                                // i8/o.d + l：Column 上下 padding15 左右5、图标上文字下 2dp 间距、11sp 双行
                                                                Column.create({ space: 2 });
                                                                // i8/o.d + l：Column 上下 padding15 左右5、图标上文字下 2dp 间距、11sp 双行
                                                                Column.width('100%');
                                                                // i8/o.d + l：Column 上下 padding15 左右5、图标上文字下 2dp 间距、11sp 双行
                                                                Column.height('100%');
                                                                // i8/o.d + l：Column 上下 padding15 左右5、图标上文字下 2dp 间距、11sp 双行
                                                                Column.padding({ top: 15, bottom: 15, left: 5, right: 5 });
                                                                // i8/o.d + l：Column 上下 padding15 左右5、图标上文字下 2dp 间距、11sp 双行
                                                                Column.justifyContent(FlexAlign.Center);
                                                                // i8/o.d + l：Column 上下 padding15 左右5、图标上文字下 2dp 间距、11sp 双行
                                                                Column.alignItems(HorizontalAlign.Center);
                                                                // i8/o.d + l：Column 上下 padding15 左右5、图标上文字下 2dp 间距、11sp 双行
                                                                Column.borderRadius(18);
                                                                ViewStackProcessor.visualState("pressed");
                                                                // i8/o.d + l：Column 上下 padding15 左右5、图标上文字下 2dp 间距、11sp 双行
                                                                Column.backgroundColor('rgba(128,128,128,0.19)');
                                                                ViewStackProcessor.visualState("normal");
                                                                // i8/o.d + l：Column 上下 padding15 左右5、图标上文字下 2dp 间距、11sp 双行
                                                                Column.backgroundColor(Color.Transparent);
                                                                ViewStackProcessor.visualState();
                                                                // i8/o.d + l：Column 上下 padding15 左右5、图标上文字下 2dp 间距、11sp 双行
                                                                Column.onClick(() => {
                                                                    this.onCellClick(item);
                                                                });
                                                            }, Column);
                                                            {
                                                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                                                    if (isInitialRender) {
                                                                        let componentCall = new UiaIcon(this, {
                                                                            icon: menuIcon(item.id),
                                                                            iconSize: 24,
                                                                            iconColor: { "id": 16777913, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                                                            imageDraggable: false,
                                                                            iconName: menuSkinIconName(item.id)
                                                                        }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsMenuPage.ets", line: 509, col: 19 });
                                                                        ViewV2.create(componentCall);
                                                                        let paramsLambda = () => {
                                                                            return {
                                                                                icon: menuIcon(item.id),
                                                                                iconSize: 24,
                                                                                iconColor: { "id": 16777913, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                                                                imageDraggable: false,
                                                                                iconName: menuSkinIconName(item.id)
                                                                            };
                                                                        };
                                                                        componentCall.paramsGenerator_ = paramsLambda;
                                                                    }
                                                                    else {
                                                                        this.updateStateVarsOfChildByElmtId(elmtId, {
                                                                            icon: menuIcon(item.id),
                                                                            iconSize: 24,
                                                                            iconColor: { "id": 16777913, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                                                            imageDraggable: false,
                                                                            iconName: menuSkinIconName(item.id)
                                                                        });
                                                                    }
                                                                }, { name: "UiaIcon" });
                                                            }
                                                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                                                Text.create(menuLabel(item.id));
                                                                Text.fontSize(11);
                                                                Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                                                Text.maxLines(2);
                                                                Text.lineHeight(15);
                                                                Text.textAlign(TextAlign.Center);
                                                                Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                                                            }, Text);
                                                            Text.pop();
                                                            // i8/o.d + l：Column 上下 padding15 左右5、图标上文字下 2dp 间距、11sp 双行
                                                            Column.pop();
                                                        });
                                                    }
                                                }, If);
                                                If.pop();
                                                GridItem.pop();
                                            };
                                            observedDeepRender();
                                        }
                                    };
                                    this.forEachUpdateFunction(elmtId, this.items, forEachItemGenFunction, (item: FlatMenuItem) => `${item.kind}_${item.id}`, false, false);
                                }, ForEach);
                                ForEach.pop();
                                Grid.pop();
                            }
                        });
                    }
                    else {
                        this.ifElseBranchUpdateFunction(1, () => {
                        });
                    }
                }, If);
                If.pop();
                Column.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/SettingsMenuPage" });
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
export function SettingsMenuPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new SettingsMenuPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsMenuPage.ets", line: 627, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "SettingsMenuPage" });
    }
}
(function () {
    if (typeof NavigationBuilderRegister === "function") {
        NavigationBuilderRegister("menuCustom", wrapBuilder(SettingsMenuPageBuilder));
    }
})();
