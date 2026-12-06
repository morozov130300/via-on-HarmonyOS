if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { TabStore } from "@normalized:N&&&entry/src/main/ets/common/TabStore&";
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { TranslateState } from "@normalized:N&&&entry/src/main/ets/components/TranslatePanel&";
import { dialogTransition, dimTransition } from "@normalized:N&&&entry/src/main/ets/common/Transitions&";
import { buildBaiduPageTranslateUrl, buildGooglePageTranslateUrl } from "@normalized:N&&&entry/src/main/ets/common/TranslateInject&";
import { translateEngineTriggerJs } from "@normalized:N&&&entry/src/main/ets/common/BuiltinScripts&";
import { gmSecret } from "@normalized:N&&&entry/src/main/ets/common/GmRuntime&";
// v7.5.0 对齐（原版 q4.W9/D9 + c6/x1）：
//   · 菜单「翻译」→ triggerTranslateEngine()：点按内置翻译脚本的 GM 菜单命令（Translate to <lang>），
//     脚本页内横幅执行整页翻译；脚本未运行（返回 "false"）时静默关闭（原版 g4）；
//     页面 JS 停用 → 弹跳转菜单 D9()
//   · CSP 回落（postMessage action 108）→ 同一跳转菜单：百度翻译 / 谷歌翻译（新标签 URL 跳转）
@ObservedV2
export class TranslateMenuState {
    private static instance: TranslateMenuState | null = null;
    static getInstance(): TranslateMenuState {
        if (TranslateMenuState.instance === null) {
            TranslateMenuState.instance = new TranslateMenuState();
        }
        return TranslateMenuState.instance;
    }
    @Trace
    visible: boolean = false;
    open(): void {
        this.visible = true;
    }
    close(): void {
        this.visible = false;
    }
}
export class TranslateMenuDialog extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.state = TranslateMenuState.getInstance();
        this.tabStore = TabStore.getInstance();
        this.settings = AppSettings.getInstance();
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
    }
    private state: TranslateMenuState;
    private tabStore: TabStore;
    private settings: AppSettings;
    // 原版 k6.Db 首段：非 http(s) 页 toast dc，返回 false
    private httpGuard(): boolean {
        const tab = this.tabStore.current();
        if (!tab.url.startsWith('http://') && !tab.url.startsWith('https://')) {
            this.getUIContext().getPromptAction().showToast({
                message: { "id": 16777465, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                duration: 1500
            });
            return false;
        }
        return true;
    }
    // 原版 y3 case1 → i1(f0.a)：百度翻译网页（新标签，to 用短语言码）
    private baiduPage(): void {
        if (!this.httpGuard()) {
            return;
        }
        this.tabStore.newTabAt(buildBaiduPageTranslateUrl(this.tabStore.current().url), false);
        this.state.close();
    }
    // 原版 y3 case3 → i1(f0.c)：谷歌翻译网页（新标签，tl 用完整语言码）
    private googlePage(): void {
        if (!this.httpGuard()) {
            return;
        }
        this.tabStore.newTabAt(buildGooglePageTranslateUrl(this.tabStore.current().url), false);
        this.state.close();
    }
    // 原版 f8.w0 文本翻译面板（划词翻译，两版一致保留）
    private textPanel(): void {
        this.state.close();
        TranslateState.getInstance().open('');
    }
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Stack.create({ alignContent: Alignment.Center });
            Stack.width('100%');
            Stack.height('100%');
            Stack.hitTestBehavior(HitTestMode.Transparent);
        }, Stack);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.state.visible) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Column.create();
                        Column.width('100%');
                        Column.height('100%');
                        Column.backgroundColor('rgba(0,0,0,0.2)');
                        Column.transition(dimTransition(240));
                        Column.onClick(() => {
                            this.state.close();
                        });
                    }, Column);
                    Column.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Column.create();
                        Column.width('100%');
                        Column.constraintSize({ maxHeight: '70%' });
                        Column.borderRadius(20);
                        Column.backgroundColor({ "id": 16777911, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Column.shadow({ radius: 24, color: 'rgba(0,0,0,0.5)', offsetY: 4 });
                        Column.transition(dialogTransition());
                    }, Column);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create({ "id": 16777837, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.fontSize(17);
                        Text.fontWeight(FontWeight.Medium);
                        Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.width('100%');
                        Text.padding({ left: 20, top: 18, bottom: 8 });
                    }, Text);
                    Text.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Column.create();
                        Column.width('100%');
                        Column.padding({ bottom: 12 });
                    }, Column);
                    // 原版 q4.D9：JS 停用/CSP 回落弹窗仅百度、谷歌两项跳转
                    this.MenuRow.bind(this)({ "id": 16777716, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, (): void => {
                        this.baiduPage();
                    });
                    this.MenuRow.bind(this)({ "id": 16777717, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, (): void => {
                        this.googlePage();
                    });
                    Column.pop();
                    Column.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        Stack.pop();
    }
    MenuRow(label: Resource, action: () => void, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(label);
            Text.fontSize(15);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.width('100%');
            Text.height(44);
            Text.padding({ left: 20, right: 20 });
            Text.onClick(() => {
                action();
            });
        }, Text);
        Text.pop();
    }
    rerender() {
        this.updateDirtyElements();
    }
}
// CSP 回落（TabWeb action 108）：弹跳转菜单（原版 q4 case108 → D9）
export function openTranslateMenu(): void {
    TranslateMenuState.getInstance().open();
}
// 菜单「翻译」（原版 q4.W9）：触发内置引擎；JS 停用或非网络页 → 跳转菜单；
// 脚本未运行（结果非 "true"）→ 静默（原版 g4 仅关闭菜单）
export function triggerTranslateEngine(): void {
    const state = TranslateMenuState.getInstance();
    const tabStore = TabStore.getInstance();
    const settings = AppSettings.getInstance();
    const tab = tabStore.current();
    if (!tab.url.startsWith('http://') && !tab.url.startsWith('https://')) {
        state.close();
        return;
    }
    if (!settings.jsEnabled) {
        state.close();
        openTranslateMenu();
        return;
    }
    tab.controller.runJavaScript(translateEngineTriggerJs(gmSecret())).then((result: string) => {
        if (result !== 'true') {
            state.close();
        }
    }).catch(() => {
        state.close();
    });
}
