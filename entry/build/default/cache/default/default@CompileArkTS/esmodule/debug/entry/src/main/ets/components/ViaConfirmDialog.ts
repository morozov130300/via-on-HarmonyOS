if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { ComponentContent } from "@ohos:arkui.node";
import type { UIContext } from "@ohos:arkui.UIContext";
import type { BusinessError } from "@ohos:base";
import { computeDialogWidthVp, dialogTransition } from "@normalized:N&&&entry/src/main/ets/components/ViaDialogCard&";
import { UiaDialogButton } from "@normalized:N&&&entry/src/main/ets/components/UiaDialogButton&";
export class ViaConfirmDialog extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.initParam("title", (params && "title" in params) ? params.title : '');
        this.initParam("message", (params && "message" in params) ? params.message : undefined);
        this.initParam("leftLabel", (params && "leftLabel" in params) ? params.leftLabel : '');
        this.initParam("rightLabel", (params && "rightLabel" in params) ? params.rightLabel : '');
        this.onLeft = "onLeft" in params ? params.onLeft : (): void => { };
        this.onRight = "onRight" in params ? params.onRight : (): void => { };
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.resetParam("title", (params && "title" in params) ? params.title : '');
        this.resetParam("message", (params && "message" in params) ? params.message : undefined);
        this.resetParam("leftLabel", (params && "leftLabel" in params) ? params.leftLabel : '');
        this.resetParam("rightLabel", (params && "rightLabel" in params) ? params.rightLabel : '');
        this.onLeft = "onLeft" in params ? params.onLeft : (): void => { };
        this.onRight = "onRight" in params ? params.onRight : (): void => { };
    }
    @Param
    readonly title: ResourceStr;
    @Param
    readonly message: ResourceStr;
    @Param
    readonly leftLabel: ResourceStr;
    @Param
    readonly rightLabel: ResourceStr;
    @Event
    onLeft: () => void;
    @Event
    onRight: () => void;
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width(computeDialogWidthVp());
            Column.padding({ top: 12, bottom: 12 });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.transition(dialogTransition());
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.title !== '') {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create(this.title);
                        Text.fontSize(16);
                        Text.fontWeight(FontWeight.Bold);
                        Text.fontColor({ "id": 16777891, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.maxLines(1);
                        Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                        Text.width('100%');
                        Text.padding({ left: 16, right: 16, top: 8, bottom: 8 });
                        Text.margin({ bottom: 6 });
                    }, Text);
                    Text.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Scroll.create();
            Scroll.constraintSize({ maxHeight: 320 });
        }, Scroll);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(this.message);
            Text.fontSize(14);
            Text.fontColor({ "id": 16777891, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.width('100%');
            Text.padding({ left: 16, right: 16, top: 8, bottom: 8 });
        }, Text);
        Text.pop();
        Scroll.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.height(48);
            Row.alignItems(VerticalAlign.Center);
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Blank.create();
        }, Blank);
        Blank.pop();
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new UiaDialogButton(this, {
                        label: this.leftLabel,
                        actionEnabled: this.leftLabel !== '',
                        onAction: (): void => {
                            this.onLeft();
                        }
                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/ViaConfirmDialog.ets", line: 42, col: 9 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: this.leftLabel,
                            actionEnabled: this.leftLabel !== '',
                            onAction: (): void => {
                                this.onLeft();
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        label: this.leftLabel,
                        actionEnabled: this.leftLabel !== ''
                    });
                }
            }, { name: "UiaDialogButton" });
        }
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new UiaDialogButton(this, {
                        label: this.rightLabel,
                        actionEnabled: this.rightLabel !== '',
                        onAction: (): void => {
                            this.onRight();
                        }
                    }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/ViaConfirmDialog.ets", line: 49, col: 9 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            label: this.rightLabel,
                            actionEnabled: this.rightLabel !== '',
                            onAction: (): void => {
                                this.onRight();
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        label: this.rightLabel,
                        actionEnabled: this.rightLabel !== ''
                    });
                }
            }, { name: "UiaDialogButton" });
        }
        Row.pop();
        Column.pop();
    }
    public updateStateVars(params) {
        if (params === undefined) {
            return;
        }
        if ("title" in params) {
            this.updateParam("title", params.title);
        }
        if ("message" in params) {
            this.updateParam("message", params.message);
        }
        if ("leftLabel" in params) {
            this.updateParam("leftLabel", params.leftLabel);
        }
        if ("rightLabel" in params) {
            this.updateParam("rightLabel", params.rightLabel);
        }
    }
    rerender() {
        this.updateDirtyElements();
    }
}
export class ViaDialogButtonSpec {
    value: ResourceStr = '';
    action?: () => void;
    // 原版允许单项自定义文字色（如删除项用强调色）
    fontColor?: ResourceColor;
}
// 兼容 AlertDialog.show / showAlertDialog 的原参数形态，便于逐点替换。
export class ViaConfirmOptions {
    title?: ResourceStr;
    message: ResourceStr = '';
    primaryButton?: ViaDialogButtonSpec;
    secondaryButton?: ViaDialogButtonSpec;
    confirm?: ViaDialogButtonSpec;
    cancel?: () => void;
    autoCancel?: boolean;
}
// ComponentContent 为 @Builder 提供 ArkUI 组件构建上下文。
class ViaConfirmRuntime {
    title: ResourceStr = '';
    message: ResourceStr = '';
    leftLabel: ResourceStr = '';
    rightLabel: ResourceStr = '';
    onLeft: () => void = (): void => { };
    onRight: () => void = (): void => { };
}
function viaConfirmContent(rt: ViaConfirmRuntime, parent = null): void {
    const __rt__ = rt;
    {
        (parent ? parent : this).observeComponentCreation2((elmtId, isInitialRender, rt = __rt__) => {
            if (isInitialRender) {
                let componentCall = new ViaConfirmDialog(parent ? parent : this, {
                    title: rt.title,
                    message: rt.message,
                    leftLabel: rt.leftLabel,
                    rightLabel: rt.rightLabel,
                    onLeft: rt.onLeft,
                    onRight: rt.onRight
                }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/ViaConfirmDialog.ets", line: 100, col: 3 });
                ViewV2.create(componentCall);
                let paramsLambda = () => {
                    return {
                        title: rt.title,
                        message: rt.message,
                        leftLabel: rt.leftLabel,
                        rightLabel: rt.rightLabel,
                        onLeft: rt.onLeft,
                        onRight: rt.onRight
                    };
                };
                componentCall.paramsGenerator_ = paramsLambda;
            }
            else {
                (parent ? parent : this).updateStateVarsOfChildByElmtId(elmtId, {
                    title: rt.title,
                    message: rt.message,
                    leftLabel: rt.leftLabel,
                    rightLabel: rt.rightLabel
                });
            }
        }, { name: "ViaConfirmDialog" });
    }
}
// 以原版卡片样式打开确认框；按钮按原顺序左右排布。
export function showViaConfirm(ctx: UIContext, opts: ViaConfirmOptions): void {
    let content: ComponentContent<ViaConfirmRuntime> | null = null;
    const closeThen = (action?: () => void): void => {
        const dialogContent = content;
        if (dialogContent !== null) {
            content = null;
            ctx.getPromptAction().closeCustomDialog(dialogContent).then((): void => {
                dialogContent.dispose();
            }).catch((error: BusinessError): void => {
                console.error(`close confirm dialog failed: ${error.message}`);
                dialogContent.dispose();
            });
        }
        if (action !== undefined) {
            action();
        }
    };
    let leftLabel: ResourceStr = '';
    let rightLabel: ResourceStr = '';
    let leftAction: () => void = (): void => closeThen(opts.cancel);
    let rightAction: () => void = (): void => closeThen(opts.cancel);
    const primary = opts.primaryButton;
    const secondary = opts.secondaryButton;
    const confirmBtn = opts.confirm;
    if (secondary !== undefined) {
        leftLabel = primary !== undefined ? primary.value : '';
        leftAction = (): void => closeThen(primary !== undefined ? primary.action : opts.cancel);
        rightLabel = secondary.value;
        rightAction = (): void => closeThen(secondary.action);
    }
    else if (confirmBtn !== undefined) {
        rightLabel = confirmBtn.value;
        rightAction = (): void => closeThen(confirmBtn.action);
    }
    else if (primary !== undefined) {
        rightLabel = primary.value;
        rightAction = (): void => closeThen(primary.action);
    }
    const runtime = new ViaConfirmRuntime();
    runtime.title = opts.title !== undefined ? opts.title : '';
    runtime.message = opts.message;
    runtime.leftLabel = leftLabel;
    runtime.rightLabel = rightLabel;
    runtime.onLeft = leftAction;
    runtime.onRight = rightAction;
    const dialogContent = new ComponentContent<ViaConfirmRuntime>(ctx, wrapBuilder<[
        ViaConfirmRuntime
    ]>(viaConfirmContent), runtime);
    content = dialogContent;
    ctx.getPromptAction().openCustomDialog(dialogContent, {
        isModal: true,
        autoCancel: opts.autoCancel !== undefined ? opts.autoCancel : true,
        alignment: DialogAlignment.Center,
        maskColor: 'rgba(0,0,0,0.4)'
    }).catch((error: BusinessError): void => {
        if (content === dialogContent) {
            content = null;
        }
        dialogContent.dispose();
        console.error(`open confirm dialog failed: ${error.message}`);
    });
}
