if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import type { UserScriptRec } from '../common/Types';
import { SettingCheckControl } from "@normalized:N&&&entry/src/main/ets/components/SettingRows&";
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { TabStore } from "@normalized:N&&&entry/src/main/ets/common/TabStore&";
import { hostOf } from "@normalized:N&&&entry/src/main/ets/common/SearchEngines&";
import { AppBar, AppBarSpacer } from "@normalized:N&&&entry/src/main/ets/components/AppBar&";
import { ScriptEditOverlay } from "@normalized:N&&&entry/src/main/ets/view/UserScriptsPage&";
import { buildNavSlide } from "@normalized:N&&&entry/src/main/ets/view/PageTransitions&";
import { SettingsEdgeBackTracker } from "@normalized:N&&&entry/src/main/ets/common/SettingsEdgeBack&";
import { VIEW_DRAG_CURVE } from "@normalized:N&&&entry/src/main/ets/common/SwipeBackGesture&";
import { scriptMatchesUrl } from "@normalized:N&&&entry/src/main/ets/common/ScriptMatch&";
import { gmSecret, gmMenusJs, gmMenuInvokeJs } from "@normalized:N&&&entry/src/main/ets/common/GmRuntime&";
export class WebScriptsPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.settings = AppSettings.getInstance();
        this.navPathStack = new NavPathStack();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.slideOffset = '0';
        this.adding = false;
        this.refreshTick = 0;
        this.saveRequested = 0;
        this.helpRequested = 0;
        this.pageTitleText = '';
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.slideOffset = '0';
        this.adding = false;
        this.refreshTick = 0;
        this.saveRequested = 0;
        this.helpRequested = 0;
        this.pageTitleText = '';
    }
    private settings: AppSettings;
    private navPathStack: NavPathStack;
    // 滑动返回（原版 x.a0(fragment, view, U2(), W2()) 给每个 Fragment 包的 d0 容器）
    private settingsEdgeBackTracker: SettingsEdgeBackTracker;
    // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
    @Local
    slideOffset: string;
    @Local
    adding: boolean;
    @Local
    refreshTick: number;
    @Local
    saveRequested: number;
    @Local
    helpRequested: number;
    // ua.t:202-203：标题 z4「作用于 %1$s 的脚本」/ uc「脚本」，走资源以支持语言切换
    @Local
    pageTitleText: string;
    aboutToAppear(): void {
        const host = hostOf(this.pageUrl());
        try {
            const ctx = this.getUIContext().getHostContext();
            if (ctx !== undefined) {
                if (host === '') {
                    this.pageTitleText = ctx.resourceManager.getStringSync({ "id": 16777802, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }.id);
                }
                else {
                    const tpl = ctx.resourceManager.getStringSync({ "id": 16777803, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }.id);
                    this.pageTitleText = tpl.replace('%1$s', host).replace('%s', host);
                }
            }
        }
        catch (error) {
            // 资源读取异常时保留空标题，不使用中文硬编码，避免英文环境下回退中文
        }
    }
    private pageUrl(): string {
        return TabStore.getInstance().current().url;
    }
    // ua.t:202-203：标题 = i0.f(url) 非空 ? z4「作用于 %1$s 的脚本」 : uc「脚本」
    // 走资源 + getStringSync 保证英文切换生效（原版 R.string 占位符语义）
    private pageTitle(): string {
        return this.pageTitleText;
    }
    // ua.y c0.C(url)（p5.G）：匹配当前网址的脚本列表（id>=0，不筛启用位）
    private matchedScripts(): UserScriptRec[] {
        const url = this.pageUrl();
        const matched: UserScriptRec[] = [];
        const scripts = this.settings.userScripts;
        for (let i = 0; i < scripts.length; i++) {
            const script = scripts[i];
            if (script.id >= 0 && scriptMatchesUrl(script, url)) {
                matched.push(script);
            }
        }
        return matched;
    }
    private bindAppBar(): void {
        if (this.adding) {
            AppBar.show({
                title: { "id": 16777226, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                rightText2: { "id": 16777603, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                rightText: { "id": 16777793, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                onBack: () => {
                    this.adding = false;
                    this.bindAppBar();
                },
                onRight2: () => {
                    this.helpRequested++;
                },
                onRight: () => {
                    this.saveRequested++;
                }
            }, this);
            return;
        }
        AppBar.show({
            title: this.pageTitle(),
            rightIcon2: { "id": 125831481, "type": 40000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            onBack: () => {
                this.navPathStack.pop();
            },
            onRight2: () => {
                this.adding = true;
                this.saveRequested = 0;
                this.helpRequested = 0;
                this.bindAppBar();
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
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    If.create();
                    if (this.adding) {
                        this.ifElseBranchUpdateFunction(0, () => {
                            {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    if (isInitialRender) {
                                        let componentCall = new ScriptEditOverlay(this, {
                                            script: null,
                                            initUrl: this.pageUrl(),
                                            onClose: () => {
                                                this.adding = false;
                                                this.bindAppBar();
                                            },
                                            onSaved: () => {
                                                this.adding = false;
                                                this.refreshTick++;
                                                this.saveRequested = 0;
                                                this.helpRequested = 0;
                                                this.bindAppBar();
                                            },
                                            onDirtyChange: (dirty: boolean): void => { },
                                            saveRequest: this.saveRequested,
                                            helpRequest: this.helpRequested
                                        }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/WebScriptsPage.ets", line: 113, col: 11 });
                                        ViewV2.create(componentCall);
                                        let paramsLambda = () => {
                                            return {
                                                script: null,
                                                initUrl: this.pageUrl(),
                                                onClose: () => {
                                                    this.adding = false;
                                                    this.bindAppBar();
                                                },
                                                onSaved: () => {
                                                    this.adding = false;
                                                    this.refreshTick++;
                                                    this.saveRequested = 0;
                                                    this.helpRequested = 0;
                                                    this.bindAppBar();
                                                },
                                                onDirtyChange: (dirty: boolean): void => { },
                                                saveRequest: this.saveRequested,
                                                helpRequest: this.helpRequested
                                            };
                                        };
                                        componentCall.paramsGenerator_ = paramsLambda;
                                    }
                                    else {
                                        this.updateStateVarsOfChildByElmtId(elmtId, {
                                            script: null,
                                            initUrl: this.pageUrl(),
                                            saveRequest: this.saveRequested,
                                            helpRequest: this.helpRequested
                                        });
                                    }
                                }, { name: "ScriptEditOverlay" });
                            }
                        });
                    }
                    else {
                        this.ifElseBranchUpdateFunction(1, () => {
                            {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    if (isInitialRender) {
                                        let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/WebScriptsPage.ets", line: 132, col: 11 });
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
                                Scroll.layoutWeight(1);
                                Scroll.align(Alignment.Top);
                                Scroll.width('100%');
                            }, Scroll);
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Column.create();
                                Column.width('100%');
                            }, Column);
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                ForEach.create();
                                const forEachItemGenFunction = _item => {
                                    const script = _item;
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        Row.create();
                                        Row.width('100%');
                                        Row.height(48);
                                        Row.padding({ left: 16, right: 16 });
                                    }, Row);
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        Text.create(script.name);
                                        Text.fontSize(15);
                                        Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                        Text.maxLines(1);
                                        Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                                        Text.layoutWeight(1);
                                        Text.onClick(() => {
                                            this.showGmCommands(script);
                                        });
                                    }, Text);
                                    Text.pop();
                                    {
                                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                                            if (isInitialRender) {
                                                let componentCall = new SettingCheckControl(this, {
                                                    isChecked: script.enabled,
                                                    onChange: (isOn: boolean): void => {
                                                        script.enabled = isOn;
                                                        this.settings.saveScript(script);
                                                        this.refreshTick++;
                                                    }
                                                }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/WebScriptsPage.ets", line: 146, col: 17 });
                                                ViewV2.create(componentCall);
                                                let paramsLambda = () => {
                                                    return {
                                                        isChecked: script.enabled,
                                                        onChange: (isOn: boolean): void => {
                                                            script.enabled = isOn;
                                                            this.settings.saveScript(script);
                                                            this.refreshTick++;
                                                        }
                                                    };
                                                };
                                                componentCall.paramsGenerator_ = paramsLambda;
                                            }
                                            else {
                                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                                    isChecked: script.enabled
                                                });
                                            }
                                        }, { name: "SettingCheckControl" });
                                    }
                                    Row.pop();
                                };
                                this.forEachUpdateFunction(elmtId, this.matchedScripts(), forEachItemGenFunction, (script: UserScriptRec) => `${script.id}_${script.enabled}_${script.name}_${this.refreshTick}`, false, false);
                            }, ForEach);
                            ForEach.pop();
                            Column.pop();
                            Scroll.pop();
                        });
                    }
                }, If);
                If.pop();
                Column.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/WebScriptsPage" });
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
    // ua.i：该脚本 GM_registerMenuCommand 注册的命令列表（sa.i1.b），点击执行（k6.j5）
    private showGmCommands(script: UserScriptRec): void {
        const scriptId = String(script.id);
        const controller = TabStore.getInstance().current().controller;
        controller.runJavaScript(gmMenusJs(gmSecret())).then((raw: string) => {
            const commands = this.parseGmMenusResult(raw, scriptId);
            if (commands.length === 0) {
                return;
            }
            const sheets: SheetInfo[] = [];
            for (let i = 0; i < commands.length; i++) {
                const command = commands[i];
                sheets.push({
                    title: command,
                    action: (): void => {
                        TabStore.getInstance().current().controller
                            .runJavaScript(gmMenuInvokeJs(gmSecret(), scriptId, command)).catch(() => {
                        });
                    }
                });
            }
            ActionSheet.show({
                title: script.name,
                message: '',
                sheets: sheets
            });
        }).catch(() => {
        });
    }
    // runJavaScript 结果可能是 JSON 编码字符串（带引号），两层容错解析后取命令名列表
    private parseGmMenusResult(raw: string, scriptId: string): string[] {
        let json: string = raw;
        try {
            const first = JSON.parse(raw) as Object;
            if (typeof first === 'string') {
                json = first;
            }
        }
        catch (error) {
        }
        try {
            const menus = JSON.parse(json) as Record<string, Object>;
            const list = menus[scriptId];
            if (list instanceof Array) {
                const names: string[] = [];
                for (let i = 0; i < list.length; i++) {
                    if (typeof list[i] === 'string') {
                        names.push(list[i] as string);
                    }
                }
                return names;
            }
        }
        catch (error) {
        }
        return [];
    }
    rerender() {
        this.updateDirtyElements();
    }
}
export function WebScriptsPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new WebScriptsPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/WebScriptsPage.ets", line: 283, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "WebScriptsPage" });
    }
}
(function () {
    if (typeof NavigationBuilderRegister === "function") {
        NavigationBuilderRegister("webScripts", wrapBuilder(WebScriptsPageBuilder));
    }
})();
