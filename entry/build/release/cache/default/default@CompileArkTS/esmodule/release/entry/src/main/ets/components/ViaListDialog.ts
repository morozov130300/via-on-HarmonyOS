if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { computeDialogWidthVp } from "@normalized:N&&&entry/src/main/ets/components/ViaDialogCard&";
import { dialogTransition } from "@normalized:N&&&entry/src/main/ets/common/Transitions&";
import { UiaDialogButton } from "@normalized:N&&&entry/src/main/ets/components/UiaDialogButton&";
export class ViaListDialog extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.initParam("title", (params && "title" in params) ? params.title : '');
        this.initParam("message", (params && "message" in params) ? params.message : '');
        this.initParam("items", (params && "items" in params) ? params.items : []);
        this.initParam("checkedIndex", (params && "checkedIndex" in params) ? params.checkedIndex : -1);
        this.initParam("isRadio", (params && "isRadio" in params) ? params.isRadio : false);
        this.initParam("actionLabel", (params && "actionLabel" in params) ? params.actionLabel : '');
        this.onSelect = "onSelect" in params ? params.onSelect : (index: number) => { };
        this.onAction = "onAction" in params ? params.onAction : () => { };
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.resetParam("title", (params && "title" in params) ? params.title : '');
        this.resetParam("message", (params && "message" in params) ? params.message : '');
        this.resetParam("items", (params && "items" in params) ? params.items : []);
        this.resetParam("checkedIndex", (params && "checkedIndex" in params) ? params.checkedIndex : -1);
        this.resetParam("isRadio", (params && "isRadio" in params) ? params.isRadio : false);
        this.resetParam("actionLabel", (params && "actionLabel" in params) ? params.actionLabel : '');
        this.onSelect = "onSelect" in params ? params.onSelect : (index: number) => { };
        this.onAction = "onAction" in params ? params.onAction : () => { };
    }
    @Param
    readonly title: ResourceStr;
    @Param
    readonly message: ResourceStr;
    @Param
    readonly items: ResourceStr[];
    // >= 0 时单选模式该项画选中圈；isRadio = false 时不渲染圈
    @Param
    readonly checkedIndex: number;
    @Param
    readonly isRadio: boolean;
    @Param
    readonly actionLabel: ResourceStr;
    @Event
    onSelect: (index: number) => void;
    @Event
    onAction: () => void;
    // 原版 layout v.xml + q5.d：16dp 圆形复选框在左，drawablePadding 24（dimen a4），
    // 14sp 文字（style a6），padV 12（a3）、padH 16
    RadioItem(label: ResourceStr, index: number, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create({ space: 24 });
            Row.width('100%');
            Row.padding({ left: 16, right: 16, top: 12, bottom: 12 });
            Row.onClick(() => {
                this.onSelect(index);
            });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Circle.create({ width: 16, height: 16 });
            Circle.fill(this.checkedIndex === index ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : Color.Transparent);
            Circle.stroke(this.checkedIndex === index ? Color.Transparent : { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Circle.strokeWidth(2);
        }, Circle);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(label);
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
            Text.layoutWeight(1);
        }, Text);
        Text.pop();
        Row.pop();
    }
    // 原版 layout w.xml：居中 TextView，padH 16（a2）、padV 12（a3），14sp（style a6）
    PlainItem(label: ResourceStr, index: number, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(label);
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
            Text.width('100%');
            Text.textAlign(TextAlign.Center);
            Text.padding({ left: 16, right: 16, top: 12, bottom: 12 });
            Text.onClick(() => {
                this.onSelect(index);
            });
        }, Text);
        Text.pop();
    }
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
            if (this.title !== ('' as ResourceStr)) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create(this.title);
                        Text.fontSize(16);
                        Text.fontWeight(FontWeight.Bold);
                        Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.maxLines(1);
                        Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                        Text.width('100%');
                        Text.padding({ top: 8, bottom: 8 });
                        Text.margin({ left: 16, right: 16, bottom: 6 });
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
            If.create();
            if (this.message !== ('' as ResourceStr)) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create(this.message);
                        Text.fontSize(14);
                        Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.maxLines(4);
                        Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                        Text.width('100%');
                        Text.padding({ left: 16, right: 16, top: 4, bottom: 4 });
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
            Scroll.constraintSize({ maxHeight: 384 });
            Scroll.width('100%');
        }, Scroll);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            ForEach.create();
            const forEachItemGenFunction = (_item, index: number) => {
                const label = _item;
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    If.create();
                    if (this.isRadio) {
                        this.ifElseBranchUpdateFunction(0, () => {
                            this.RadioItem.bind(this)(label, index);
                        });
                    }
                    else {
                        this.ifElseBranchUpdateFunction(1, () => {
                            this.PlainItem.bind(this)(label, index);
                        });
                    }
                }, If);
                If.pop();
            };
            this.forEachUpdateFunction(elmtId, this.items, forEachItemGenFunction, (label: ResourceStr, index: number) => `${index}`, true, true);
        }, ForEach);
        ForEach.pop();
        Column.pop();
        Scroll.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.actionLabel !== ('' as ResourceStr)) {
                this.ifElseBranchUpdateFunction(0, () => {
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
                                let componentCall = new UiaDialogButton(this, {
                                    label: this.actionLabel,
                                    onAction: (): void => {
                                        this.onAction();
                                    }
                                }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/ViaListDialog.ets", line: 101, col: 11 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        label: this.actionLabel,
                                        onAction: (): void => {
                                            this.onAction();
                                        }
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                    label: this.actionLabel
                                });
                            }
                        }, { name: "UiaDialogButton" });
                    }
                    Row.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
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
        if ("items" in params) {
            this.updateParam("items", params.items);
        }
        if ("checkedIndex" in params) {
            this.updateParam("checkedIndex", params.checkedIndex);
        }
        if ("isRadio" in params) {
            this.updateParam("isRadio", params.isRadio);
        }
        if ("actionLabel" in params) {
            this.updateParam("actionLabel", params.actionLabel);
        }
    }
    rerender() {
        this.updateDirtyElements();
    }
}
