if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { showViaConfirm } from "@normalized:N&&&entry/src/main/ets/components/ViaConfirmDialog&";
import { TOAST_SHORT } from "@normalized:N&&&entry/src/main/ets/common/ToastDuration&";
import util from "@ohos:util";
import { CopilotStore, AiBackend, presetBackend, getKeyLink } from "@normalized:N&&&entry/src/main/ets/common/CopilotStore&";
import { AiEngine, ChatMsgIn } from "@normalized:N&&&entry/src/main/ets/common/AiEngine&";
import type { AiChatResult } from "@normalized:N&&&entry/src/main/ets/common/AiEngine&";
import { TabStore } from "@normalized:N&&&entry/src/main/ets/common/TabStore&";
import { AppBar, AppBarSpacer } from "@normalized:N&&&entry/src/main/ets/components/AppBar&";
import { buildNavSlide } from "@normalized:N&&&entry/src/main/ets/view/PageTransitions&";
import { SettingsEdgeBackTracker } from "@normalized:N&&&entry/src/main/ets/common/SettingsEdgeBack&";
import { VIEW_DRAG_CURVE } from "@normalized:N&&&entry/src/main/ets/common/SwipeBackGesture&";
import { UiaIcon } from "@normalized:N&&&entry/src/main/ets/components/UiaIcon&";
export class SettingsAiProviderEditPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.store = CopilotStore.getInstance();
        this.tabStore = TabStore.getInstance();
        this.navPathStack = new NavPathStack();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.slideOffset = '0';
        this.editing = null;
        this.nameDraft = '';
        this.addrDraft = '';
        this.keyDraft = '';
        this.modelDraft = '';
        this.models = [];
        this.isBusy = false;
        this.baseline = '';
        this.modelsChanged = false;
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.slideOffset = '0';
        this.editing = null;
        this.nameDraft = '';
        this.addrDraft = '';
        this.keyDraft = '';
        this.modelDraft = '';
        this.models = [];
        this.isBusy = false;
    }
    private store: CopilotStore;
    private tabStore: TabStore;
    private navPathStack: NavPathStack;
    private settingsEdgeBackTracker: SettingsEdgeBackTracker;
    // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
    @Local
    slideOffset: string;
    @Local
    editing: AiBackend | null;
    @Local
    nameDraft: string;
    @Local
    addrDraft: string;
    @Local
    keyDraft: string;
    @Local
    modelDraft: string;
    @Local
    models: string[];
    @Local
    isBusy: boolean;
    private baseline: string;
    private modelsChanged: boolean;
    private bindAppBar(): void {
        AppBar.show({
            // 原版 a3/o3：默认标题「新建」，加载到已存服务商（有 id）时改「编辑」
            title: this.editing !== null && this.editing.id !== '' ? { "id": 16777247, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777257, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            rightText: { "id": 16777269, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            onRight: () => {
                this.save(false);
            },
            rightText2: { "id": 16777285, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            onRight2: () => {
                this.verify();
            },
            onBack: () => {
                this.handleBack();
            }
        }, this);
    }
    // 原版 E3()：与进入时一致视为未修改（含模型列表变动标记 B0）
    private fingerprint(): string {
        return [this.nameDraft.trim(), this.addrDraft.trim(), this.keyDraft.trim(), this.modelDraft.trim()].join('\n');
    }
    private isUnchanged(): boolean {
        const current = this.fingerprint();
        return ((this.baseline === '' && current === '\n\n\n') || current === this.baseline) && !this.modelsChanged;
    }
    // 原版 m3()/o3()：按参数加载（preset → 预设；否则按 id 查库）
    private async load(param: string): Promise<void> {
        if (param !== '') {
            try {
                const obj = JSON.parse(param) as Record<string, Object>;
                const preset = obj['preset'];
                const id = obj['id'];
                if (typeof preset === 'string' && preset !== '') {
                    const p = presetBackend(preset);
                    if (p !== null) {
                        this.apply(p);
                        return;
                    }
                }
                if (typeof id === 'string' && id !== '') {
                    const b = await this.store.backend(id);
                    if (b !== null) {
                        this.apply(b);
                        return;
                    }
                }
            }
            catch (error) {
                console.error('parse ai provider edit params failed');
            }
        }
        this.baseline = '';
    }
    private apply(b: AiBackend): void {
        this.editing = b;
        this.nameDraft = b.name;
        this.addrDraft = b.url;
        this.keyDraft = b.token;
        this.models = b.models.slice();
        // 原版 o3：A0 = v0.d(name, url, key, "")（模型输入恒为空）
        this.baseline = [b.name, b.url, b.token, ''].join('\n');
        this.modelsChanged = false;
    }
    // 原版 H3()：打开 API 密钥生成和管理页面
    private openKeyPage(): void {
        const link = getKeyLink(this.addrDraft);
        if (link === null || link === '') {
            return;
        }
        this.tabStore.navigate(link);
        this.navPathStack.clear();
    }
    // 原版 C3()：添加模型（去重；置 B0 标记）
    private addModel(): void {
        const name = this.modelDraft.trim();
        if (name === '') {
            return;
        }
        this.modelDraft = '';
        if (this.models.includes(name)) {
            return;
        }
        this.modelsChanged = true;
        this.models.push(name);
    }
    private removeModel(name: string): void {
        this.modelsChanged = true;
        this.models = this.models.filter((m: string): boolean => m !== name);
    }
    // 原版 V2()/I3(true)：返回 = 未保存确认（保存并退出 / 退出）
    private handleBack(): void {
        this.save(true);
    }
    // 原版 I3(z)：保存；true = 返回触发（未修改直接退出，有修改弹确认），false = 菜单/确认触发
    private save(fromBack: boolean): void {
        if (this.isBusy) {
            return;
        }
        if (this.isUnchanged()) {
            this.navPathStack.pop();
            return;
        }
        if (fromBack) {
            showViaConfirm(this.getUIContext(), {
                title: { "id": 16777279, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                message: { "id": 16777278, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                primaryButton: {
                    value: { "id": 16777403, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                    action: () => {
                        this.navPathStack.pop();
                    }
                },
                secondaryButton: {
                    value: { "id": 16777270, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                    action: () => {
                        this.save(false);
                    }
                }
            });
            return;
        }
        // 原版空值校验：名称/地址/密钥逐个检查，空则抖动聚焦；模型输入与列表全空则聚焦模型输入
        const name = this.nameDraft.trim();
        const addr = this.addrDraft.trim();
        const key = this.keyDraft.trim();
        if (name === '' || addr === '' || key === '') {
            return;
        }
        if (this.modelDraft.trim() === '' && this.models.length === 0) {
            return;
        }
        this.isBusy = true;
        // 原版 I3：新建 → UUID + created；编辑 → 保留 id/created；url 去掉结尾 /chat/completions
        let url = addr;
        if (url.endsWith('/chat/completions')) {
            url = url.substring(0, url.length - 17);
        }
        const now = Date.now();
        let isNew = false;
        if (this.editing === null || this.editing.id === '') {
            isNew = true;
            this.editing = new AiBackend();
            this.editing.id = util.generateRandomUUID(false);
            this.editing.createdAt = now;
        }
        this.editing.name = name;
        this.editing.url = url;
        this.editing.token = key;
        if (!this.models.includes(this.modelDraft.trim()) && this.modelDraft.trim() !== '') {
            this.editing.models = this.models.concat([this.modelDraft.trim()]);
        }
        else {
            this.editing.models = this.models.slice();
        }
        this.editing.updatedAt = now;
        const target = this.editing;
        if (isNew) {
            this.store.insertBackend(target).then(() => {
                this.navPathStack.pop();
            }).catch(() => {
                this.isBusy = false;
            });
        }
        else {
            this.store.updateBackend(target.id, target).then(() => {
                this.navPathStack.pop();
            }).catch(() => {
                this.isBusy = false;
            });
        }
    }
    // 原版 K3()：验证 —— 组临时服务商，toast「稍等片刻…」，complete("Say 'test'")
    private verify(): void {
        if (this.isBusy) {
            return;
        }
        const name = this.nameDraft.trim();
        const addr = this.addrDraft.trim();
        const key = this.keyDraft.trim();
        if (name === '' || addr === '' || key === '') {
            return;
        }
        if (this.models.length === 0) {
            return;
        }
        const now = Date.now();
        const probe = new AiBackend();
        probe.id = util.generateRandomUUID(false);
        probe.name = name;
        probe.url = addr;
        probe.token = key;
        probe.models = this.models.slice();
        probe.createdAt = now;
        probe.updatedAt = now;
        const model = this.models[0];
        this.getUIContext().getPromptAction().showToast({ message: { "id": 16777288, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: TOAST_SHORT });
        const engine = new AiEngine();
        const messages: ChatMsgIn[] = [new ChatMsgIn('user', "Say 'test'")];
        engine.complete(probe, model, messages).then((result: AiChatResult) => {
            // 原版 J3：失败 → 标题「验证失败」+ p9.s.e；成功 → 标题「验证」+「验证成功」
            if (result.status === 100) {
                showViaConfirm(this.getUIContext(), {
                    title: { "id": 16777286, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                    message: this.verifyErrorText(result),
                    primaryButton: {
                        value: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                        action: () => {
                        }
                    }
                });
            }
            else {
                showViaConfirm(this.getUIContext(), {
                    title: { "id": 16777285, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                    message: { "id": 16777287, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                    primaryButton: {
                        value: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                        action: () => {
                        }
                    }
                });
            }
        });
    }
    // 原版 p9/s.e()：验证失败文案（HTTP 错误带码与响应体；其余未知错误）
    private verifyErrorText(result: AiChatResult): string {
        if (result.httpCode !== 0) {
            return this.getUIContext().getHostContext()!.resourceManager.getStringSync({ "id": 16777251, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }.id, result.httpCode, result.httpBody === '' ? 'Empty' : result.httpBody);
        }
        const err = result.error === '' ? 'Unknow error' : result.error;
        return this.getUIContext().getHostContext()!.resourceManager.getStringSync({ "id": 16777277, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }.id, err);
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
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsAiProviderEditPage.ets", line: 280, col: 9 });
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
                    Column.padding({ left: 16, right: 16, top: 12 });
                }, Column);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    // 名称（原版 hint =「标题」）
                    TextInput.create({ text: this.nameDraft, placeholder: { "id": 16777276, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
                    // 名称（原版 hint =「标题」）
                    TextInput.fontSize(15);
                    // 名称（原版 hint =「标题」）
                    TextInput.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    // 名称（原版 hint =「标题」）
                    TextInput.placeholderColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    // 名称（原版 hint =「标题」）
                    TextInput.backgroundColor({ "id": 16777931, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    // 名称（原版 hint =「标题」）
                    TextInput.width('100%');
                    // 名称（原版 hint =「标题」）
                    TextInput.height(46);
                    // 名称（原版 hint =「标题」）
                    TextInput.margin({ bottom: 12 });
                    // 名称（原版 hint =「标题」）
                    TextInput.onChange((value: string) => {
                        this.nameDraft = value;
                    });
                }, TextInput);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    // 地址
                    TextInput.create({ text: this.addrDraft, placeholder: { "id": 16777232, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
                    // 地址
                    TextInput.fontSize(15);
                    // 地址
                    TextInput.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    // 地址
                    TextInput.placeholderColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    // 地址
                    TextInput.backgroundColor({ "id": 16777931, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    // 地址
                    TextInput.width('100%');
                    // 地址
                    TextInput.height(46);
                    // 地址
                    TextInput.margin({ bottom: 12 });
                    // 地址
                    TextInput.onChange((value: string) => {
                        this.addrDraft = value;
                    });
                }, TextInput);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    // API 密钥（密码输入）
                    TextInput.create({ text: this.keyDraft, placeholder: { "id": 16777234, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
                    // API 密钥（密码输入）
                    TextInput.type(InputType.Password);
                    // API 密钥（密码输入）
                    TextInput.fontSize(15);
                    // API 密钥（密码输入）
                    TextInput.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    // API 密钥（密码输入）
                    TextInput.placeholderColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    // API 密钥（密码输入）
                    TextInput.backgroundColor({ "id": 16777931, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    // API 密钥（密码输入）
                    TextInput.width('100%');
                    // API 密钥（密码输入）
                    TextInput.height(46);
                    // API 密钥（密码输入）
                    TextInput.margin({ bottom: 12 });
                    // API 密钥（密码输入）
                    TextInput.onChange((value: string) => {
                        this.keyDraft = value;
                    });
                }, TextInput);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    If.create();
                    // 原版 l3()：密钥管理页链接（地址无已知 host 时隐藏）
                    if (getKeyLink(this.addrDraft) !== null) {
                        this.ifElseBranchUpdateFunction(0, () => {
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Text.create({ "id": 16777263, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                Text.fontSize(13);
                                Text.fontColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                Text.decoration({ type: TextDecorationType.Underline });
                                Text.maxLines(1);
                                Text.width('100%');
                                Text.margin({ bottom: 12 });
                                Text.onClick(() => {
                                    this.openKeyPage();
                                });
                            }, Text);
                            Text.pop();
                        });
                    }
                    // 原版「模型 ID」标题行
                    else {
                        this.ifElseBranchUpdateFunction(1, () => {
                        });
                    }
                }, If);
                If.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    // 原版「模型 ID」标题行
                    Text.create({ "id": 16777255, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    // 原版「模型 ID」标题行
                    Text.fontSize(14);
                    // 原版「模型 ID」标题行
                    Text.fontWeight(FontWeight.Bold);
                    // 原版「模型 ID」标题行
                    Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    // 原版「模型 ID」标题行
                    Text.width('100%');
                    // 原版「模型 ID」标题行
                    Text.padding({ top: 4, bottom: 4 });
                }, Text);
                // 原版「模型 ID」标题行
                Text.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Row.create();
                    Row.width('100%');
                    Row.margin({ bottom: 6 });
                }, Row);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    TextInput.create({ text: this.modelDraft, placeholder: { "id": 16777255, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
                    TextInput.fontSize(15);
                    TextInput.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    TextInput.placeholderColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    TextInput.backgroundColor({ "id": 16777931, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    TextInput.height(46);
                    TextInput.layoutWeight(1);
                    TextInput.onChange((value: string) => {
                        this.modelDraft = value;
                    });
                    TextInput.onSubmit(() => {
                        this.addModel();
                    });
                }, TextInput);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    // 原版 i3：加号按钮（48×40，icon 22）
                    Stack.create({ alignContent: Alignment.Center });
                    // 原版 i3：加号按钮（48×40，icon 22）
                    Stack.width(48);
                    // 原版 i3：加号按钮（48×40，icon 22）
                    Stack.height(40);
                    // 原版 i3：加号按钮（48×40，icon 22）
                    Stack.margin({ left: 6 });
                    // 原版 i3：加号按钮（48×40，icon 22）
                    Stack.onClick(() => {
                        this.addModel();
                    });
                }, Stack);
                {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        if (isInitialRender) {
                            let componentCall = new UiaIcon(this, { icon: { "id": 16777972, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 22, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsAiProviderEditPage.ets", line: 356, col: 17 });
                            ViewV2.create(componentCall);
                            let paramsLambda = () => {
                                return {
                                    icon: { "id": 16777972, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    iconSize: 22,
                                    iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                };
                            };
                            componentCall.paramsGenerator_ = paramsLambda;
                        }
                        else {
                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                icon: { "id": 16777972, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 22, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                            });
                        }
                    }, { name: "UiaIcon" });
                }
                // 原版 i3：加号按钮（48×40，icon 22）
                Stack.pop();
                Row.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    // 模型列表（原版 c9.n 行：名称 + × 删除）
                    ForEach.create();
                    const forEachItemGenFunction = _item => {
                        const model = _item;
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            Row.create();
                            Row.width('100%');
                            Row.height(44);
                            Row.padding({ left: 12, right: 6 });
                            Row.backgroundColor({ "id": 16777931, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                            Row.borderRadius(6);
                            Row.margin({ bottom: 6 });
                        }, Row);
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            Text.create(model);
                            Text.fontSize(14);
                            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                            Text.maxLines(1);
                            Text.layoutWeight(1);
                        }, Text);
                        Text.pop();
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            Stack.create({ alignContent: Alignment.Center });
                            Stack.width(40);
                            Stack.height(40);
                            Stack.onClick(() => {
                                this.removeModel(model);
                            });
                        }, Stack);
                        {
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                if (isInitialRender) {
                                    let componentCall = new UiaIcon(this, { icon: { "id": 16777992, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 14, iconColor: { "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsAiProviderEditPage.ets", line: 376, col: 19 });
                                    ViewV2.create(componentCall);
                                    let paramsLambda = () => {
                                        return {
                                            icon: { "id": 16777992, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                            iconSize: 14,
                                            iconColor: { "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                        };
                                    };
                                    componentCall.paramsGenerator_ = paramsLambda;
                                }
                                else {
                                    this.updateStateVarsOfChildByElmtId(elmtId, {
                                        icon: { "id": 16777992, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 14, iconColor: { "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                    });
                                }
                            }, { name: "UiaIcon" });
                        }
                        Stack.pop();
                        Row.pop();
                    };
                    this.forEachUpdateFunction(elmtId, this.models, forEachItemGenFunction, (model: string) => model, false, false);
                }, ForEach);
                // 模型列表（原版 c9.n 行：名称 + × 删除）
                ForEach.pop();
                Column.pop();
                Scroll.pop();
                Column.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/SettingsAiProviderEditPage" });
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
                    this.handleBack();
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
                const param: Object | undefined = ctx.pathInfo.param === undefined ? undefined : ctx.pathInfo.param as Object;
                this.load(typeof param === 'string' ? param : '').then(() => {
                    this.bindAppBar();
                });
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
export function SettingsAiProviderEditPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new SettingsAiProviderEditPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsAiProviderEditPage.ets", line: 463, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "SettingsAiProviderEditPage" });
    }
}
(function () {
    if (typeof NavigationBuilderRegister === "function") {
        NavigationBuilderRegister("aiProviderEdit", wrapBuilder(SettingsAiProviderEditPageBuilder));
    }
})();
