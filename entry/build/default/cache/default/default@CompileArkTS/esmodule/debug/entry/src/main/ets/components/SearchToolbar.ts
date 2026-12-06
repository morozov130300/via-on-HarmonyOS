if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { TabItem } from "@normalized:N&&&entry/src/main/ets/common/Types&";
import { showViaConfirm } from "@normalized:N&&&entry/src/main/ets/components/ViaConfirmDialog&";
import { TabStore } from "@normalized:N&&&entry/src/main/ets/common/TabStore&";
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { SearchEngineDef, getBuiltinEngines, applyTemplate, matchSearchWord, isUrlLike } from "@normalized:N&&&entry/src/main/ets/common/SearchEngines&";
import pasteboard from "@ohos:pasteboard";
import i18n from "@ohos:i18n";
import type common from "@ohos:app.ability.common";
import { chromeTextColor, resolveColorHex, toolbarBackgroundColor } from "@normalized:N&&&entry/src/main/ets/common/ChromeColors&";
import { ACCELERATE_DECELERATE_CURVE } from "@normalized:N&&&entry/src/main/ets/common/Transitions&";
export class SearchToolbar extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.initParam("tab", (params && "tab" in params) ? params.tab : new TabItem(0, false));
        this.onOpenSettings = "onOpenSettings" in params ? params.onOpenSettings : () => { };
        this.pressedKey = '';
        this.footerPressed = false;
        this.settings = AppSettings.getInstance();
        this.tabStore = TabStore.getInstance();
        this.scroller = new Scroller();
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.resetParam("tab", (params && "tab" in params) ? params.tab : new TabItem(0, false));
        this.onOpenSettings = "onOpenSettings" in params ? params.onOpenSettings : () => { };
        this.pressedKey = '';
        this.footerPressed = false;
        this.resetComputed("footerIconTint");
        this.resetComputed("visibleEngines");
        this.resetComputed("matchIdx");
        this.resetComputed("matchWord");
        this.resetComputed("visibleToolbar");
        this.resetMonitorsOnReuse();
    }
    @Param
    readonly tab: TabItem;
    @Event
    onOpenSettings: () => void;
    // chip 按压态（StateListDrawable pressed 项：填充 #30808080、描边透明，覆盖选中描边）
    @Local
    pressedKey: string;
    // footer 按压态（ripple：按压 #30808080，松手 300ms 淡出）
    @Local
    footerPressed: boolean;
    // 原版 k4 → m.l(iB, 文字色)：footer 图标 tint 随工具栏背景亮度取色——
    // 夜间 a2 #beffffff、亮背景 a1 #de000000、暗背景白色（与顶栏 chromeTextColor 同口径）。
    @Computed
    get footerIconTint(): string {
        const epoch: number = this.settings.colorEpoch;
        if (epoch < 0) {
            return '#FFFFFF';
        }
        const ctx = this.getUIContext().getHostContext() as common.UIAbilityContext;
        const bgHex = resolveColorHex(toolbarBackgroundColor(this.tab, this.settings), ctx);
        return chromeTextColor(bgHex, this.settings.isNightActive()) as string;
    }
    // fillColor 只对 SVG 生效，本图标是位图（调色板黑+α 通道承载形状），用 colorFilter
    // 直接把 RGB 置为目标色、α 按目标 alpha 缩放源 α（保留 tRNS 抗锯齿边缘）。
    private tintFilter(hex: string): number[] {
        let v = hex.replace('#', '');
        if (v.length === 3) {
            v = `${v[0]}${v[0]}${v[1]}${v[1]}${v[2]}${v[2]}`;
        }
        if (v.length === 6) {
            v = `ff${v}`;
        }
        const a = parseInt(v.substring(0, 2), 16) / 255;
        const r = parseInt(v.substring(2, 4), 16) / 255;
        const g = parseInt(v.substring(4, 6), 16) / 255;
        const b = parseInt(v.substring(6, 8), 16) / 255;
        return [0, 0, 0, 0, r, 0, 0, 0, 0, g, 0, 0, 0, 0, b, 0, 0, 0, a, 0];
    }
    private settings: AppSettings;
    private tabStore: TabStore;
    private scroller: Scroller;
    private allEngines(): SearchEngineDef[] {
        const locale = i18n.System.getSystemLanguage();
        const engines = getBuiltinEngines(locale.startsWith('zh'), locale.startsWith('ru'));
        const all: SearchEngineDef[] = [];
        for (let i = 0; i < engines.length; i++) {
            all.push(engines[i]);
        }
        for (let i = 0; i < this.settings.customEngines.length; i++) {
            const entry = this.settings.customEngines[i];
            all.push(new SearchEngineDef(`custom:${entry.id}`, entry.name, entry.template, entry.id));
        }
        return all;
    }
    // 原版 ib.q：searchToolbarOrder（int id 逗号串）登记过的按登记序，未登记的按原相对序排后
    private enginesInOrder(): SearchEngineDef[] {
        const all = this.allEngines();
        const order = this.settings.searchToolbarOrder;
        const rank = (engine: SearchEngineDef): number => {
            const idx = order.indexOf(String(engine.id));
            return idx >= 0 ? idx : Number.MAX_SAFE_INTEGER;
        };
        all.sort((a: SearchEngineDef, b: SearchEngineDef): number => rank(a) - rank(b));
        return all;
    }
    // 原版 k6.J3：禁用表(searchToolbarDisabled，int id 逗号串)内引擎不显示，但当前搜索引擎(M1)始终保留
    @Computed
    get visibleEngines(): SearchEngineDef[] {
        const disabled = this.settings.searchToolbarDisabled.split(',');
        const defKey = this.settings.engineKey;
        const result: SearchEngineDef[] = [];
        const ordered = this.enginesInOrder();
        for (let i = 0; i < ordered.length; i++) {
            const engine = ordered[i];
            if (engine.key === defKey || disabled.indexOf(String(engine.id)) < 0) {
                result.push(engine);
            }
        }
        return result;
    }
    // 原版 m.j：遍历可见引擎 g0.g(url, 模板)，取首个非空词命中的下标；无命中返回 -1
    @Computed
    get matchIdx(): number {
        const url = this.tab.url;
        if (url === '' || url === 'about:blank') {
            return -1;
        }
        const engines = this.visibleEngines;
        for (let i = 0; i < engines.length; i++) {
            const word = matchSearchWord(url, engines[i].template);
            if (word !== null && word !== '') {
                return i;
            }
        }
        return -1;
    }
    // 原版 m.i / k6.b.a：当前页命中的引擎搜索词（用于在其他引擎上重建搜索）
    @Computed
    get matchWord(): string {
        const url = this.tab.url;
        if (url === '' || url === 'about:blank') {
            return '';
        }
        const engines = this.visibleEngines;
        for (let i = 0; i < engines.length; i++) {
            const word = matchSearchWord(url, engines[i].template);
            if (word !== null && word !== '') {
                return word;
            }
        }
        return '';
    }
    // 原版 k6.Rb + m.n + u9.d.m：设置开启 && 非无痕 && 非主页 && 有命中引擎
    @Computed
    get visibleToolbar(): boolean {
        return this.settings.searchToolbarEnabled && !this.tab.incognito &&
            !this.tab.isHomePage() && this.matchIdx >= 0;
    }
    // URL 变化时滚动到选中引擎（原版 m.n 中 x1(selected)）
    @Monitor('tab.url')
    onTabUrlChange(): void {
        this.scrollToSelected();
    }
    aboutToAppear(): void {
        this.scrollToSelected();
    }
    private scrollToSelected(): void {
        if (this.matchIdx >= 0) {
            this.scroller.scrollToIndex(this.matchIdx, false, ScrollAlign.CENTER);
        }
    }
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.visibleToolbar) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        List.create({ scroller: this.scroller });
                        List.listDirection(Axis.Horizontal);
                        List.scrollBar(BarState.Off);
                        List.edgeEffect(EdgeEffect.None);
                        List.width('100%');
                        List.height(40);
                        List.padding({ left: 12, right: 12 });
                    }, List);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        ForEach.create();
                        const forEachItemGenFunction = (_item, index: number) => {
                            const engine = _item;
                            {
                                const itemCreation = (elmtId, isInitialRender) => {
                                    ViewStackProcessor.StartGetAccessRecordingFor(elmtId);
                                    ListItem.create(deepRenderFunction, true);
                                    if (!isInitialRender) {
                                        ListItem.pop();
                                    }
                                    ViewStackProcessor.StopGetAccessRecording();
                                };
                                const itemCreation2 = (elmtId, isInitialRender) => {
                                    ListItem.create(deepRenderFunction, true);
                                };
                                const deepRenderFunction = (elmtId, isInitialRender) => {
                                    itemCreation(elmtId, isInitialRender);
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        Text.create(engine.name);
                                        Text.fontSize(12);
                                        Text.fontColor(index === this.matchIdx ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777929, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                        Text.maxLines(1);
                                        Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                                        Text.constraintSize({ maxWidth: 96 });
                                        Text.textAlign(TextAlign.Center);
                                        Text.height(28);
                                        Text.padding({ left: 12, right: 12 });
                                        Text.borderRadius(18);
                                        Text.border({
                                            width: 1,
                                            color: this.pressedKey === engine.key ? Color.Transparent :
                                                (index === this.matchIdx ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : '#30808080')
                                        });
                                        Text.backgroundColor(this.pressedKey === engine.key ? '#30808080' : Color.Transparent);
                                        Text.margin({ left: 4, right: 4, top: 6, bottom: 6 });
                                        Text.onClick(() => {
                                            this.selectEngine(index);
                                        });
                                        Text.onTouch((event: TouchEvent) => {
                                            if (event.type === TouchType.Down) {
                                                this.pressedKey = engine.key;
                                            }
                                            else if (event.type === TouchType.Up || event.type === TouchType.Cancel) {
                                                this.pressedKey = '';
                                            }
                                        });
                                    }, Text);
                                    Text.pop();
                                    ListItem.pop();
                                };
                                this.observeComponentCreation2(itemCreation2, ListItem);
                                ListItem.pop();
                            }
                        };
                        this.forEachUpdateFunction(elmtId, this.visibleEngines, forEachItemGenFunction, (engine: SearchEngineDef) => engine.key, true, false);
                    }, ForEach);
                    ForEach.pop();
                    {
                        const itemCreation = (elmtId, isInitialRender) => {
                            ViewStackProcessor.StartGetAccessRecordingFor(elmtId);
                            ListItem.create(deepRenderFunction, true);
                            if (!isInitialRender) {
                                // 原版 m.h + k6.b.b：尾部「+」钮（图标 di、48dp 宽、按压 #30808080 圆角 18dp 300ms 淡出）
                                ListItem.pop();
                            }
                            ViewStackProcessor.StopGetAccessRecording();
                        };
                        const itemCreation2 = (elmtId, isInitialRender) => {
                            ListItem.create(deepRenderFunction, true);
                        };
                        const deepRenderFunction = (elmtId, isInitialRender) => {
                            itemCreation(elmtId, isInitialRender);
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Row.create();
                                Row.width(48);
                                Row.height(28);
                                Row.justifyContent(FlexAlign.Center);
                                Row.borderRadius(18);
                                Row.backgroundColor(this.footerPressed ? '#30808080' : Color.Transparent);
                                Row.margin({ left: 4, right: 4, top: 6, bottom: 6 });
                                Row.onClick(() => {
                                    this.onOpenSettings();
                                });
                                Row.onTouch((event: TouchEvent) => {
                                    if (event.type === TouchType.Down) {
                                        this.footerPressed = true;
                                    }
                                    else if (event.type === TouchType.Up || event.type === TouchType.Cancel) {
                                        // 原版 ripple r/m/o.xml：exitFadeDuration=300ms。
                                        // framework RippleForeground 的退出淡出用 ObjectAnimator 未 setInterpolator
                                        // → 默认 AccelerateDecelerateInterpolator，故显式补 curve。
                                        this.getUIContext().animateTo({ duration: 300, curve: ACCELERATE_DECELERATE_CURVE }, (): void => {
                                            this.footerPressed = false;
                                        });
                                    }
                                });
                            }, Row);
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Image.create({ "id": 16778072, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                Image.width(24);
                                Image.height(24);
                                Image.colorFilter(this.tintFilter(this.footerIconTint));
                            }, Image);
                            Row.pop();
                            // 原版 m.h + k6.b.b：尾部「+」钮（图标 di、48dp 宽、按压 #30808080 圆角 18dp 300ms 淡出）
                            ListItem.pop();
                        };
                        this.observeComponentCreation2(itemCreation2, ListItem);
                        // 原版 m.h + k6.b.b：尾部「+」钮（图标 di、48dp 宽、按压 #30808080 圆角 18dp 300ms 淡出）
                        ListItem.pop();
                    }
                    List.pop();
                });
            }
            else // 原版 m.c + k6.b.a：已选中引擎不响应；用当前页搜索词在目标引擎上重建 URL 加载；
             {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
    }
    // 原版 m.c + k6.b.a：已选中引擎不响应；用当前页搜索词在目标引擎上重建 URL 加载；
    // g0.h 结果为空或 i0.t 校验失败不加载，校验失败弹「无效链接」对话框
    private selectEngine(index: number): void {
        if (index === this.matchIdx) {
            return;
        }
        const word = this.matchWord;
        if (word === '') {
            return;
        }
        const target = applyTemplate(this.visibleEngines[index].template, word);
        if (target === '') {
            return;
        }
        if (!isUrlLike(target)) {
            this.showInvalidUrl(target);
            return;
        }
        this.tabStore.navigate(target);
    }
    // 原版 k6.b.a L459-467：标题「无效链接」(ln)、内容新 URL、复制(R.string.copy)/取消
    private showInvalidUrl(url: string): void {
        showViaConfirm(this.getUIContext(), {
            title: { "id": 16777445, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            message: url,
            primaryButton: {
                value: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: (): void => { }
            },
            secondaryButton: {
                value: { "id": 16777344, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                action: (): void => {
                    const data = pasteboard.createData(pasteboard.MIMETYPE_TEXT_PLAIN, url);
                    pasteboard.getSystemPasteboard().setData(data).catch(() => { });
                }
            }
        });
    }
    public updateStateVars(params) {
        if (params === undefined) {
            return;
        }
        if ("tab" in params) {
            this.updateParam("tab", params.tab);
        }
    }
    rerender() {
        this.updateDirtyElements();
    }
}
