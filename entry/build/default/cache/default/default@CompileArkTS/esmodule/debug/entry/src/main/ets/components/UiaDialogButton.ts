if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
export class UiaDialogButton extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.initParam("label", (params && "label" in params) ? params.label : '');
        this.initParam("actionEnabled", (params && "actionEnabled" in params) ? params.actionEnabled : true);
        this.onAction = "onAction" in params ? params.onAction : () => { };
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.resetParam("label", (params && "label" in params) ? params.label : '');
        this.resetParam("actionEnabled", (params && "actionEnabled" in params) ? params.actionEnabled : true);
        this.onAction = "onAction" in params ? params.onAction : () => { };
    }
    @Param
    readonly label: ResourceStr;
    @Param
    readonly actionEnabled: boolean;
    @Event
    onAction: () => void;
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(this.label);
            Text.fontSize(14);
            Text.fontColor({ "id": 16777886, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
            Text.textAlign(TextAlign.Center);
            Text.constraintSize({ minWidth: 56 });
            Text.padding({ left: 16, right: 16, top: 16, bottom: 16 });
            Text.borderRadius(18);
            Text.opacity(this.actionEnabled ? 1 : 0.4);
            ViewStackProcessor.visualState("pressed");
            Text.backgroundColor({ "id": 16777889, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            ViewStackProcessor.visualState("normal");
            Text.backgroundColor(Color.Transparent);
            ViewStackProcessor.visualState();
            Text.onClick(() => {
                if (this.actionEnabled) {
                    this.onAction();
                }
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
        if ("actionEnabled" in params) {
            this.updateParam("actionEnabled", params.actionEnabled);
        }
    }
    rerender() {
        this.updateDirtyElements();
    }
}
