if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { showViaConfirm } from "@normalized:N&&&entry/src/main/ets/components/ViaConfirmDialog&";
import { TOAST_SHORT } from "@normalized:N&&&entry/src/main/ets/common/ToastDuration&";
import util from "@ohos:util";
import pasteboard from "@ohos:pasteboard";
import { CopilotStore, AiSuggestion, extractVars, webpageVarFlags } from "@normalized:N&&&entry/src/main/ets/common/CopilotStore&";
import { AppBar, AppBarSpacer } from "@normalized:N&&&entry/src/main/ets/components/AppBar&";
import { buildNavSlide } from "@normalized:N&&&entry/src/main/ets/view/PageTransitions&";
import { SettingsEdgeBackTracker } from "@normalized:N&&&entry/src/main/ets/common/SettingsEdgeBack&";
import { VIEW_DRAG_CURVE } from "@normalized:N&&&entry/src/main/ets/common/SwipeBackGesture&";
class PromptVariable {
    name: string;
    desc: ResourceStr;
    constructor(name: string, desc: ResourceStr) {
        this.name = name;
        this.desc = desc;
    }
}
export class SettingsAiPromptEditPage extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.store = CopilotStore.getInstance();
        this.navPathStack = new NavPathStack();
        this.settingsEdgeBackTracker = new SettingsEdgeBackTracker();
        this.slideOffset = '0';
        this.editing = null;
        this.promptType = 1;
        this.titleDraft = '';
        this.contentDraft = '';
        this.baseline = '';
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.slideOffset = '0';
        this.editing = null;
        this.promptType = 1;
        this.titleDraft = '';
        this.contentDraft = '';
    }
    private store: CopilotStore;
    private navPathStack: NavPathStack;
    private settingsEdgeBackTracker: SettingsEdgeBackTracker;
    // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
    @Local
    slideOffset: string;
    @Local
    editing: AiSuggestion | null;
    @Local
    promptType: number;
    @Local
    titleDraft: string;
    @Local
    contentDraft: string;
    private baseline: string;
    private bindAppBar(): void {
        AppBar.show({
            // 原版 f1.b3/a3：编辑已有提示词标题「编辑」，新建标题「新建」
            title: this.editing !== null && this.editing.id !== '' ? { "id": 16777247, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777257, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            rightText: { "id": 16777269, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
            onRight: () => {
                this.save(false);
            },
            onBack: () => {
                this.save(true);
            }
        }, this);
    }
    // 原版 X1：按参数加载（id → 查库；否则按 type 新建）
    private async load(param: string): Promise<void> {
        if (param !== '') {
            try {
                const obj = JSON.parse(param) as Record<string, Object>;
                const id = obj['id'];
                const type = obj['type'];
                if (typeof id === 'string' && id !== '') {
                    const found = await this.store.suggestion(id);
                    if (found !== null) {
                        this.apply(found);
                        return;
                    }
                }
                if (typeof type === 'number') {
                    this.promptType = type;
                }
            }
            catch (error) {
                console.error('parse ai prompt edit params failed');
            }
        }
        this.baseline = '';
    }
    private apply(found: AiSuggestion): void {
        this.editing = found;
        this.promptType = found.type;
        this.titleDraft = found.name;
        this.contentDraft = found.content;
        // 原版 b3：f304s0 = v0.d(name, content)
        this.baseline = `${found.name}\n${found.content}`;
    }
    // 原版 o3()：与进入时一致视为未修改
    private isUnchanged(): boolean {
        const current = `${this.titleDraft.trim()}\n${this.contentDraft}`;
        return (this.baseline === '' && current === '\n') || current === this.baseline;
    }
    // 原版 V2()/r3(z)：保存；true = 返回触发（未修改直接退出，有修改弹确认）
    private save(fromBack: boolean): void {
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
        const title = this.titleDraft.trim();
        const content = this.contentDraft;
        // 原版 g6.y.X + g6.n.i：空值抖动聚焦，无文字提示
        if (title === '') {
            return;
        }
        if (content === '') {
            return;
        }
        // 原版 d3：required = s.i(content, type)，flags = s.g(required)，时间戳刷新
        const now = Date.now();
        let isNew = false;
        if (this.editing === null || this.editing.id === '') {
            isNew = true;
            this.editing = new AiSuggestion();
            this.editing.id = util.generateRandomUUID(false);
            this.editing.createdAt = now;
        }
        this.editing.name = title;
        this.editing.content = content;
        this.editing.type = this.promptType;
        this.editing.required = extractVars(content, this.promptType);
        this.editing.flags = webpageVarFlags(this.editing.required);
        this.editing.updatedAt = now;
        const target = this.editing;
        if (isNew) {
            this.store.insertSuggestion(target).then(() => {
                this.navPathStack.pop();
            });
        }
        else {
            this.store.updateSuggestion(target.id, target).then(() => {
                this.navPathStack.pop();
            });
        }
    }
    // 原版 f1.s3(type)：可用变量列表（type1 含 webpage_* 三项，type2 仅 input，均含 time）
    private variables(): PromptVariable[] {
        const list: PromptVariable[] = [];
        if (this.promptType === 1) {
            list.push(new PromptVariable('{{webpage_url}}', { "id": 16777282, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }));
            list.push(new PromptVariable('{{webpage_title}}', { "id": 16777284, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }));
            list.push(new PromptVariable('{{webpage_content}}', { "id": 16777280, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }));
        }
        else {
            list.push(new PromptVariable('{{input}}', { "id": 16777281, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }));
        }
        list.push(new PromptVariable('{{time}}', { "id": 16777283, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }));
        return list;
    }
    // 原版 f1.j3：点击变量 → 复制到剪贴板 + toast「已复制文本」
    private copyVariable(name: string): void {
        const data = pasteboard.createData(pasteboard.MIMETYPE_TEXT_PLAIN, name);
        pasteboard.getSystemPasteboard().setData(data);
        this.getUIContext().getPromptAction().showToast({ message: { "id": 16777243, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: TOAST_SHORT });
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
                            let componentCall = new AppBarSpacer(this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsAiPromptEditPage.ets", line: 176, col: 9 });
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
                    // 原版 f1.k3：标题输入框（hint「标题」）
                    TextInput.create({ text: this.titleDraft, placeholder: { "id": 16777276, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
                    // 原版 f1.k3：标题输入框（hint「标题」）
                    TextInput.fontSize(15);
                    // 原版 f1.k3：标题输入框（hint「标题」）
                    TextInput.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    // 原版 f1.k3：标题输入框（hint「标题」）
                    TextInput.placeholderColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    // 原版 f1.k3：标题输入框（hint「标题」）
                    TextInput.backgroundColor({ "id": 16777931, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    // 原版 f1.k3：标题输入框（hint「标题」）
                    TextInput.width('100%');
                    // 原版 f1.k3：标题输入框（hint「标题」）
                    TextInput.height(46);
                    // 原版 f1.k3：标题输入框（hint「标题」）
                    TextInput.margin({ bottom: 12 });
                    // 原版 f1.k3：标题输入框（hint「标题」）
                    TextInput.onChange((value: string) => {
                        this.titleDraft = value;
                    });
                }, TextInput);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    // 原版 f1.g3：内容输入框（hint「内容」，多行）
                    TextArea.create({ text: this.contentDraft, placeholder: { "id": 16777242, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
                    // 原版 f1.g3：内容输入框（hint「内容」，多行）
                    TextArea.fontSize(15);
                    // 原版 f1.g3：内容输入框（hint「内容」，多行）
                    TextArea.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    // 原版 f1.g3：内容输入框（hint「内容」，多行）
                    TextArea.placeholderColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    // 原版 f1.g3：内容输入框（hint「内容」，多行）
                    TextArea.backgroundColor({ "id": 16777931, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    // 原版 f1.g3：内容输入框（hint「内容」，多行）
                    TextArea.width('100%');
                    // 原版 f1.g3：内容输入框（hint「内容」，多行）
                    TextArea.constraintSize({ minHeight: 160 });
                    // 原版 f1.g3：内容输入框（hint「内容」，多行）
                    TextArea.alignSelf(ItemAlign.Stretch);
                    // 原版 f1.g3：内容输入框（hint「内容」，多行）
                    TextArea.margin({ bottom: 12 });
                    // 原版 f1.g3：内容输入框（hint「内容」，多行）
                    TextArea.onChange((value: string) => {
                        this.contentDraft = value;
                    });
                }, TextArea);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    // 原版 f1.s3：「可用变量」区
                    Text.create({ "id": 16777236, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    // 原版 f1.s3：「可用变量」区
                    Text.fontSize(13);
                    // 原版 f1.s3：「可用变量」区
                    Text.fontWeight(FontWeight.Bold);
                    // 原版 f1.s3：「可用变量」区
                    Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    // 原版 f1.s3：「可用变量」区
                    Text.width('100%');
                    // 原版 f1.s3：「可用变量」区
                    Text.padding({ top: 4, bottom: 4 });
                }, Text);
                // 原版 f1.s3：「可用变量」区
                Text.pop();
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    ForEach.create();
                    const forEachItemGenFunction = _item => {
                        const variable = _item;
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            Column.create();
                            Column.width('100%');
                            Column.alignItems(HorizontalAlign.Start);
                            Column.padding({ top: 8, bottom: 8 });
                            Column.onClick(() => {
                                this.copyVariable(variable.name);
                            });
                        }, Column);
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            Text.create(variable.name);
                            Text.fontSize(14);
                            Text.fontColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                            Text.maxLines(1);
                        }, Text);
                        Text.pop();
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            Text.create(variable.desc);
                            Text.fontSize(12);
                            Text.fontColor({ "id": 16777894, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                            Text.maxLines(2);
                            Text.margin({ top: 1 });
                        }, Text);
                        Text.pop();
                        Column.pop();
                    };
                    this.forEachUpdateFunction(elmtId, this.variables(), forEachItemGenFunction, (variable: PromptVariable) => variable.name, false, false);
                }, ForEach);
                ForEach.pop();
                Column.pop();
                Scroll.pop();
                Column.pop();
            }, { moduleName: "entry", pagePath: "entry/src/main/ets/view/SettingsAiPromptEditPage" });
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
                    this.save(true);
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
export function SettingsAiPromptEditPageBuilder(parent = null) {
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender) => {
            if (isInitialRender) {
                let componentCall = new SettingsAiPromptEditPage(parent ? parent : this, {}, undefined, elmtId, () => { }, { page: "entry/src/main/ets/view/SettingsAiPromptEditPage.ets", line: 302, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {};
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {});
            }
        }, { name: "SettingsAiPromptEditPage" });
    }
}
(function () {
    if (typeof NavigationBuilderRegister === "function") {
        NavigationBuilderRegister("aiPromptEdit", wrapBuilder(SettingsAiPromptEditPageBuilder));
    }
})();
