if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import pasteboard from "@ohos:pasteboard";
import { TabStore } from "@normalized:N&&&entry/src/main/ets/common/TabStore&";
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { buildSearchUrl } from "@normalized:N&&&entry/src/main/ets/common/SearchEngines&";
import { TranslateState } from "@normalized:N&&&entry/src/main/ets/components/TranslatePanel&";
import { dialogTransition, dimTransition } from "@normalized:N&&&entry/src/main/ets/common/Transitions&";
import { freeSelectCancelJs } from "@normalized:N&&&entry/src/main/ets/common/FreeSelect&";
// v7.5.0 对齐（原版 7.5.0 layout/t.xml 重写形态 + FreeSelectController）：
// 自由复制底部面板——标题 + 可选中/可复制的文本区 + 文字按钮（复制/翻译/搜索/退出）。
// 文本区 Text 使用 copyOption(InApp) 等价原版 android:textIsSelectable。
@ObservedV2
export class FreeSelectState {
    private static instance: FreeSelectState | null = null;
    static getInstance(): FreeSelectState {
        if (FreeSelectState.instance === null) {
            FreeSelectState.instance = new FreeSelectState();
        }
        return FreeSelectState.instance;
    }
    @Trace
    visible: boolean = false;
    @Trace
    text: string = '';
    open(text: string): void {
        this.text = text;
        this.visible = true;
    }
    close(): void {
        this.visible = false;
        this.text = '';
        // 模式仍在页面待选状态时解除监听
        cancelFreeSelectOnCurrentTab();
    }
}
function cancelFreeSelectOnCurrentTab(): void {
    try {
        const tab = TabStore.getInstance().current();
        tab.controller.runJavaScript(freeSelectCancelJs()).catch(() => {
        });
    }
    catch (error) {
    }
}
export class FreeSelectPanel extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.state = FreeSelectState.getInstance();
        this.tabStore = TabStore.getInstance();
        this.settings = AppSettings.getInstance();
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
    }
    private state: FreeSelectState;
    private tabStore: TabStore;
    private settings: AppSettings;
    private copyText(): void {
        try {
            const data = pasteboard.createData(pasteboard.MIMETYPE_TEXT_PLAIN, this.state.text);
            pasteboard.getSystemPasteboard().setData(data).catch(() => {
            });
            this.getUIContext().getPromptAction().showToast({
                message: { "id": 16777342, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: 1500
            });
        }
        catch (error) {
            console.error('free select copy failed');
        }
    }
    // 原版 k6.C → Ua(str,false,true)：划词搜索（新标签）
    private searchText(): void {
        const text = this.state.text;
        this.state.close();
        if (text === '') {
            return;
        }
        const url = buildSearchUrl(this.settings.engineKey, this.settings.activeEngineTemplate(), text);
        this.tabStore.newTabAt(url, false);
    }
    private translateText(): void {
        const text = this.state.text;
        this.state.close();
        TranslateState.getInstance().open(text);
    }
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Stack.create({ alignContent: Alignment.Bottom });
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
                        Column.borderRadius({ topLeft: 20, topRight: 20 });
                        Column.backgroundColor({ "id": 16777911, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Column.transition(dialogTransition());
                    }, Column);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        // 原版 t.xml fk：标题
                        Text.create({ "id": 16777415, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        // 原版 t.xml fk：标题
                        Text.fontSize(16);
                        // 原版 t.xml fk：标题
                        Text.fontWeight(FontWeight.Medium);
                        // 原版 t.xml fk：标题
                        Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        // 原版 t.xml fk：标题
                        Text.width('100%');
                        // 原版 t.xml fk：标题
                        Text.padding({ left: 16, right: 16, top: 14, bottom: 4 });
                    }, Text);
                    // 原版 t.xml fk：标题
                    Text.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        // 原版 t.xml f9：ScrollView 内 textIsSelectable 文本区
                        Scroll.create();
                        // 原版 t.xml f9：ScrollView 内 textIsSelectable 文本区
                        Scroll.width('100%');
                        // 原版 t.xml f9：ScrollView 内 textIsSelectable 文本区
                        Scroll.constraintSize({ maxHeight: 240 });
                        // 原版 t.xml f9：ScrollView 内 textIsSelectable 文本区
                        Scroll.align(Alignment.Top);
                    }, Scroll);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create(this.state.text);
                        Text.fontSize(14);
                        Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.copyOption(CopyOptions.InApp);
                        Text.width('100%');
                        Text.padding({ left: 16, right: 16, top: 8, bottom: 8 });
                    }, Text);
                    Text.pop();
                    // 原版 t.xml f9：ScrollView 内 textIsSelectable 文本区
                    Scroll.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        // 原版 t.xml 底部按钮行：文字按钮（ep/eo/eq）
                        Row.create();
                        // 原版 t.xml 底部按钮行：文字按钮（ep/eo/eq）
                        Row.width('100%');
                        // 原版 t.xml 底部按钮行：文字按钮（ep/eo/eq）
                        Row.padding({ left: 16, right: 16, top: 6, bottom: 14 });
                    }, Row);
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new TextButton(this, {
                                    label: { "id": 16777344, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    action: (): void => {
                                        this.copyText();
                                    }
                                }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/FreeSelectPanel.ets", line: 117, col: 13 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        label: { "id": 16777344, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                        action: (): void => {
                                            this.copyText();
                                        }
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                    label: { "id": 16777344, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                });
                            }
                        }, { name: "TextButton" });
                    }
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Blank.create();
                    }, Blank);
                    Blank.pop();
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new TextButton(this, {
                                    label: { "id": 16777837, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    action: (): void => {
                                        this.translateText();
                                    }
                                }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/FreeSelectPanel.ets", line: 124, col: 13 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        label: { "id": 16777837, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                        action: (): void => {
                                            this.translateText();
                                        }
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                    label: { "id": 16777837, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                });
                            }
                        }, { name: "TextButton" });
                    }
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new TextButton(this, {
                                    label: { "id": 16777804, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    action: (): void => {
                                        this.searchText();
                                    }
                                }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/FreeSelectPanel.ets", line: 130, col: 13 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        label: { "id": 16777804, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                        action: (): void => {
                                            this.searchText();
                                        }
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                    label: { "id": 16777804, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                });
                            }
                        }, { name: "TextButton" });
                    }
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new TextButton(this, {
                                    label: { "id": 16777403, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    action: (): void => {
                                        this.state.close();
                                    }
                                }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/FreeSelectPanel.ets", line: 136, col: 13 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        label: { "id": 16777403, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                        action: (): void => {
                                            this.state.close();
                                        }
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                    label: { "id": 16777403, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                });
                            }
                        }, { name: "TextButton" });
                    }
                    // 原版 t.xml 底部按钮行：文字按钮（ep/eo/eq）
                    Row.pop();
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
    rerender() {
        this.updateDirtyElements();
    }
}
class TextButton extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.initParam("label", (params && "label" in params) ? params.label : { "id": 16777344, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        this.action = "action" in params ? params.action : () => { };
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.resetParam("label", (params && "label" in params) ? params.label : { "id": 16777344, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        this.action = "action" in params ? params.action : () => { };
    }
    @Param
    readonly label: Resource;
    @Event
    action: () => void;
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(this.label);
            Text.fontSize(14);
            Text.fontColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.padding({ left: 12, right: 12, top: 8, bottom: 8 });
            Text.onClick(() => {
                this.action();
            });
        }, Text);
        Text.pop();
    }
    public updateStateVars(params) {
        if (params === undefined) {
            return;
        }
        if ("label" in params) {
            this.updateParam("label", params.label);
        }
    }
    rerender() {
        this.updateDirtyElements();
    }
}
