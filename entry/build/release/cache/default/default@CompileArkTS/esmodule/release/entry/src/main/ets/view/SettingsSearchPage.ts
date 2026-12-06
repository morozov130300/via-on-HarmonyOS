if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { consumeSearchTarget, SearchTargetHost } from "@normalized:N&&&entry/src/main/ets/common/SettingsSearchLocator&";
import i18n from "@ohos:i18n";
import type { BusinessError } from "@ohos:base";
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { SEARCH_ENGINES, SearchEngineDef, getBuiltinEngines } from "@normalized:N&&&entry/src/main/ets/common/SearchEngines&";
import { SearchEngineDialog } from "@normalized:N&&&entry/src/main/ets/components/SearchEngineDialog&";
import { dialogTransition } from "@normalized:N&&&entry/src/main/ets/common/Transitions&";
import { SettingNavRow } from "@normalized:N&&&entry/src/main/ets/components/SettingRows&";
import { AppBar, AppBarSpacer } from "@normalized:N&&&entry/src/main/ets/components/AppBar&";
import { computeDialogWidthVp } from "@normalized:N&&&entry/src/main/ets/components/UiaDialogCard&";
import { UiaDialogButton } from "@normalized:N&&&entry/src/main/ets/components/UiaDialogButton&";
import { buildNavSlide } from "@normalized:N&&&entry/src/main/ets/view/PageTransitions&";
import { SettingsEdgeBackTracker } from "@normalized:N&&&entry/src/main/ets/common/SettingsEdgeBack&";
import { VIEW_DRAG_CURVE } from "@normalized:N&&&entry/src/main/ets/common/SwipeBackGesture&";
class SuggestItem {
    label: string = '';
    bit: number = 0;
    constructor(label: string, bit: number) {
        this.label = label;
        this.bit = bit;
    }
}
export class SettingsSearchPage extends ViewV2 {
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
        this.pickDialogId = -1;
        this.suggestChecks = [false, false, false, false, false, false];
        this.suggestDialogId = -1;
        this.engineTemplateInput = '';
        this.engineNameInput = '';
        this.engineDialogId = -1;
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.slideOffset = '0';
        this.hlX = 0;
        this.hlY = 0;
        this.hlW = 0;
        this.hlH = 0;
        this.hlAlpha = 0;
        this.suggestChecks = [false, false, false, false, false, false];
        this.engineTemplateInput = '';
        this.engineNameInput = '';
    }
    private settings: AppSettings;
    private navPathStack: NavPathStack;
    private settingsEdgeBackTracker: SettingsEdgeBackTracker;
    // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
    @Local
    slideOffset: string;
    // 原版 hb/b6.n3：多选项按序 [收藏, 书签, 标签页, 历史, 搜索引擎, 搜索历史]，位 = 1<<下标
    // 搜索建议源位表（la/a.a + ka/g.l）：收藏1/书签2/标签页4/历史8/搜索引擎16/搜索历史32
    private static readonly SUGGEST_ITEMS: SuggestItem[] = [
        new SuggestItem('收藏', 1),
        new SuggestItem('书签', 2),
        new SuggestItem('标签页', 4),
        new SuggestItem('历史', 8),
        new SuggestItem('搜索引擎', 16),
        new SuggestItem('搜索历史', 32)
    ];
    private bindAppBar(): void {
        AppBar.show({
            title: { "id": 16777808, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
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
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsSearchPage.ets", line: 114, col: 9 });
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
                            let componentCall = new SettingNavRow(this, {
                                rowLabel: { "id": 16777805, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_b6_1',
                                rowValue: this.engineLabel(),
                                onTapRow: () => {
                                    this.pickEngine();
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsSearchPage.ets", line: 117, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777805, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'ssi_b6_1',
                                    rowValue: this.engineLabel(),
                                    onTapRow: () => {
                                        this.pickEngine();
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777805, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_b6_1',
                                rowValue: this.engineLabel()
                            });
                        }
                    }, { name: "SettingNavRow" });
                }
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new SettingNavRow(this, {
                                rowLabel: { "id": 16777809, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_b6_2',
                                rowValue: this.suggestValue(),
                                onTapRow: () => {
                                    this.openSuggestDialog();
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsSearchPage.ets", line: 124, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777809, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'ssi_b6_2',
                                    rowValue: this.suggestValue(),
                                    onTapRow: () => {
                                        this.openSuggestDialog();
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777809, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_b6_2',
                                rowValue: this.suggestValue()
                            });
                        }
                    }, { name: "SettingNavRow" });
                }
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new 
                            // 原版 hb/b6.k3 第三项（id3）：搜索工具栏，值 = 已启用/已禁用（w9.a.r）
                            SettingNavRow(this, {
                                rowLabel: { "id": 16777679, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_b6_3',
                                rowValue: this.settings.searchToolbarEnabled ? { "id": 16777801, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777564, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                onTapRow: () => {
                                    this.navPathStack.pushPathByName('settingsSearchToolbar', '', true);
                                }
                            }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsSearchPage.ets", line: 132, col: 13 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    rowLabel: { "id": 16777679, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    searchId: 'ssi_b6_3',
                                    rowValue: this.settings.searchToolbarEnabled ? { "id": 16777801, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777564, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    onTapRow: () => {
                                        this.navPathStack.pushPathByName('settingsSearchToolbar', '', true);
                                    }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                rowLabel: { "id": 16777679, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, searchId: 'ssi_b6_3',
                                rowValue: this.settings.searchToolbarEnabled ? { "id": 16777801, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777564, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                            });
                        }
                    }, { name: "SettingNavRow" });
                }
                Column.pop();
                Scroll.pop();
                Column.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/SettingsSearchPage" });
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
    // 原版 b6.k3：已选建议项以 '/' 连接展示
    private suggestValue(): string {
        const labels: string[] = [];
        const items = SettingsSearchPage.SUGGEST_ITEMS;
        for (let i = 0; i < items.length; i++) {
            if ((this.settings.searchSuggestion & items[i].bit) !== 0) {
                labels.push(items[i].label);
            }
        }
        return labels.join('/');
    }
    private engineLabel(): string {
        const key = this.settings.engineKey;
        if (key.startsWith('custom')) {
            const rec = this.settings.resolveCustomEngineKey(key);
            if (rec !== null) {
                return rec.name;
            }
            if (key === 'custom' && this.settings.customEngineTemplate !== '') {
                return '自定义';
            }
        }
        const matched = SEARCH_ENGINES.find((engine: SearchEngineDef): boolean => engine.key === key);
        return matched !== undefined ? matched.name : '百度';
    }
    // 原版 hb/b6：搜索引擎选择走 w5.k 居中卡片单选窗（与地址栏长按/搜索面板同壳），
    // 条目 = 按 locale 排序的内置引擎 + 自定义引擎，末尾「添加自定义搜索引擎」
    private static readonly ADD_ENGINE_KEY = '__add_custom_engine__';
    private pickDialogId: number;
    private pickEngine(): void {
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.PickEngineDialog();
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: true,
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.pickDialogId = dialogId;
        }).catch((error: BusinessError) => {
            console.error(`open engine pick dialog failed: ${error.message}`);
        });
    }
    private closePickDialog(): void {
        if (this.pickDialogId < 0) {
            return;
        }
        this.getUIContext().getPromptAction().closeCustomDialog(this.pickDialogId);
        this.pickDialogId = -1;
    }
    private pickEngineItems(): SearchEngineDef[] {
        const items: SearchEngineDef[] = [];
        const locale = i18n.System.getSystemLanguage();
        const engines = getBuiltinEngines(locale.startsWith('zh'), locale.startsWith('ru'));
        for (let i = 0; i < engines.length; i++) {
            items.push(engines[i]);
        }
        for (let i = 0; i < this.settings.customEngines.length; i++) {
            const rec = this.settings.customEngines[i];
            items.push(new SearchEngineDef(`custom:${rec.id}`, rec.name, rec.template, rec.id));
        }
        items.push(new SearchEngineDef(SettingsSearchPage.ADD_ENGINE_KEY, '添加自定义搜索引擎', '', 0));
        return items;
    }
    PickEngineDialog(parent = null) {
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new SearchEngineDialog(this, {
                        title: { "id": 16777805, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                        items: this.pickEngineItems(),
                        selectedKey: this.settings.engineKey,
                        onSelect: (key: string): void => {
                            if (key === SettingsSearchPage.ADD_ENGINE_KEY) {
                                this.closePickDialog();
                                this.inputCustomEngine();
                                return;
                            }
                            this.settings.setEngineKey(key);
                            this.closePickDialog();
                        }
                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsSearchPage.ets", line: 284, col: 5 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            title: { "id": 16777805, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            items: this.pickEngineItems(),
                            selectedKey: this.settings.engineKey,
                            onSelect: (key: string): void => {
                                if (key === SettingsSearchPage.ADD_ENGINE_KEY) {
                                    this.closePickDialog();
                                    this.inputCustomEngine();
                                    return;
                                }
                                this.settings.setEngineKey(key);
                                this.closePickDialog();
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        title: { "id": 16777805, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                        items: this.pickEngineItems(),
                        selectedKey: this.settings.engineKey
                    });
                }
            }, { name: "SearchEngineDialog" });
        }
    }
    // 原版 b6.n3：搜索建议多选弹窗（标题 搜索建议，说明 使用地址栏时，从下列内容获取建议，确定/取消）
    @Local
    suggestChecks: boolean[];
    private suggestDialogId: number;
    private openSuggestDialog(): void {
        const items = SettingsSearchPage.SUGGEST_ITEMS;
        for (let i = 0; i < items.length; i++) {
            this.suggestChecks[i] = (this.settings.searchSuggestion & items[i].bit) !== 0;
        }
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.SuggestDialog();
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: true,
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.suggestDialogId = dialogId;
        }).catch((error: BusinessError) => {
            console.error(`open suggest dialog failed: ${error.message}`);
        });
    }
    SuggestDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create({ space: 12 });
            Column.width('100%');
            Column.padding({ top: 12, bottom: 12 });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777809, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.width('100%');
            Text.padding({ left: 16, right: 16, top: 8, bottom: 8 });
            Text.margin({ bottom: 6 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create({ "id": 16777624, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.width('100%');
            Text.padding({ left: 16, right: 16 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            ForEach.create();
            const forEachItemGenFunction = (_item, index: number) => {
                const item = _item;
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Row.create({ space: 24 });
                    Row.width('100%');
                    Row.padding({ left: 16, right: 16, top: 12, bottom: 12 });
                    Row.onClick(() => {
                        this.suggestChecks[index] = !this.suggestChecks[index];
                    });
                }, Row);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Text.create(item.label);
                    Text.fontSize(14);
                    Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.maxLines(1);
                    Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                    Text.layoutWeight(1);
                }, Text);
                Text.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Checkbox.create();
                    Checkbox.select(this.suggestChecks[index]);
                    Checkbox.selectedColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Checkbox.onChange((value: boolean) => {
                        this.suggestChecks[index] = value;
                    });
                }, Checkbox);
                Checkbox.pop();
                Row.pop();
            };
            this.forEachUpdateFunction(elmtId, SettingsSearchPage.SUGGEST_ITEMS, forEachItemGenFunction, (item: SuggestItem) => item.label, true, false);
        }, ForEach);
        ForEach.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.margin({ left: 16, right: 16, top: 12 });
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
                            this.closeSuggestDialog();
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsSearchPage.ets", line: 364, col: 9 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                this.closeSuggestDialog();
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
                            this.applySuggest();
                            this.closeSuggestDialog();
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsSearchPage.ets", line: 367, col: 9 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                this.applySuggest();
                                this.closeSuggestDialog();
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
    // 原版 b6.g3：勾选项求和为位掩码
    private applySuggest(): void {
        const items = SettingsSearchPage.SUGGEST_ITEMS;
        let flags = 0;
        for (let i = 0; i < items.length; i++) {
            if (this.suggestChecks[i]) {
                flags += items[i].bit;
            }
        }
        this.settings.setSearchSuggestion(flags);
    }
    private closeSuggestDialog(): void {
        if (this.suggestDialogId < 0) {
            return;
        }
        this.getUIContext().getPromptAction().closeCustomDialog(this.suggestDialogId);
        this.suggestDialogId = -1;
    }
    @Local
    engineTemplateInput: string;
    @Local
    engineNameInput: string;
    private engineDialogId: number;
    private inputCustomEngine(): void {
        this.engineTemplateInput = '';
        this.engineNameInput = '';
        this.getUIContext().getPromptAction().openCustomDialog({
            width: computeDialogWidthVp(),
            builder: (): void => {
                this.CustomEngineDialog();
            },
            isModal: true,
            backgroundColor: Color.Transparent,
            autoCancel: true,
            alignment: DialogAlignment.Center,
            maskColor: 'rgba(0,0,0,0.4)'
        }).then((dialogId: number) => {
            this.engineDialogId = dialogId;
        }).catch((error: BusinessError) => {
            console.error(`open custom engine dialog failed: ${error.message}`);
        });
    }
    CustomEngineDialog(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create({ space: 14 });
            Column.width('100%');
            Column.padding({ top: 12, bottom: 12 });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create('自定义搜索引擎');
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.width('100%');
            Text.padding({ left: 16, right: 16, top: 8, bottom: 8 });
            Text.margin({ bottom: 6 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create('用 %s 代表搜索词，例如：https://example.com/search?q=%s');
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.width('100%');
            Text.padding({ left: 16, right: 16 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.padding({ left: 16, right: 16 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            TextInput.create({ placeholder: { "id": 16777469, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, text: this.engineNameInput });
            TextInput.width('100%');
            TextInput.height(44);
            TextInput.fontSize(14);
            TextInput.onChange((value: string) => {
                this.engineNameInput = value;
            });
        }, TextInput);
        Row.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.padding({ left: 16, right: 16 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            TextInput.create({ placeholder: 'https://example.com/search?q=%s', text: this.engineTemplateInput });
            TextInput.width('100%');
            TextInput.height(44);
            TextInput.fontSize(14);
            TextInput.onChange((value: string) => {
                this.engineTemplateInput = value;
            });
        }, TextInput);
        Row.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.margin({ left: 16, right: 16, top: 12 });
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
                            this.closeEngineDialog();
                        } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsSearchPage.ets", line: 466, col: 9 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777320, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            onAction: () => {
                                this.closeEngineDialog();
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
                    let componentCall = new UiaDialogButton(this, {
                        label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                        actionEnabled: this.engineTemplateInput.includes('%s'),
                        onAction: () => {
                            const template = this.engineTemplateInput.trim();
                            if (!template.includes('%s')) {
                                return;
                            }
                            const name = this.engineNameInput.trim();
                            const newId = this.settings.addCustomEngine(name !== '' ? name : '自定义', template);
                            // 原版：新增后自动选中新引擎（列表末尾）
                            this.settings.setEngineKey(`custom:${newId}`);
                            this.closeEngineDialog();
                        }
                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsSearchPage.ets", line: 469, col: 9 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            actionEnabled: this.engineTemplateInput.includes('%s'),
                            onAction: () => {
                                const template = this.engineTemplateInput.trim();
                                if (!template.includes('%s')) {
                                    return;
                                }
                                const name = this.engineNameInput.trim();
                                const newId = this.settings.addCustomEngine(name !== '' ? name : '自定义', template);
                                // 原版：新增后自动选中新引擎（列表末尾）
                                this.settings.setEngineKey(`custom:${newId}`);
                                this.closeEngineDialog();
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        label: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                        actionEnabled: this.engineTemplateInput.includes('%s')
                    });
                }
            }, { name: "UiaDialogButton" });
        }
        Row.pop();
        Column.pop();
    }
    private closeEngineDialog(): void {
        if (this.engineDialogId < 0) {
            return;
        }
        this.getUIContext().getPromptAction().closeCustomDialog(this.engineDialogId);
        this.engineDialogId = -1;
    }
    rerender() {
        this.updateDirtyElements();
    }
}
export function SettingsSearchPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new SettingsSearchPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsSearchPage.ets", line: 507, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "SettingsSearchPage" });
    }
}
(function () {
    if (typeof NavigationBuilderRegister === "function") {
        NavigationBuilderRegister("settingsSearch", wrapBuilder(SettingsSearchPageBuilder));
    }
})();
