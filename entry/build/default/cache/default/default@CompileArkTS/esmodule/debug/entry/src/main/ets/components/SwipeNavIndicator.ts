if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { ViaIcon } from "@normalized:N&&&entry/src/main/ets/components/ViaIcon&";
export class SwipeNavIndicator extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.initParam("visible", (params && "visible" in params) ? params.visible : false);
        this.initParam("forward", (params && "forward" in params) ? params.forward : false);
        this.initParam("shiftX", (params && "shiftX" in params) ? params.shiftX : 0);
        this.initParam("alpha", (params && "alpha" in params) ? params.alpha : 1);
        this.initParam("centerY", (params && "centerY" in params) ? params.centerY : 0);
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.resetParam("visible", (params && "visible" in params) ? params.visible : false);
        this.resetParam("forward", (params && "forward" in params) ? params.forward : false);
        this.resetParam("shiftX", (params && "shiftX" in params) ? params.shiftX : 0);
        this.resetParam("alpha", (params && "alpha" in params) ? params.alpha : 1);
        this.resetParam("centerY", (params && "centerY" in params) ? params.centerY : 0);
    }
    @Param
    readonly visible: boolean;
    @Param
    readonly forward: boolean;
    @Param
    readonly shiftX: number;
    @Param
    readonly alpha: number;
    // 垂直位置（vp）：指示层高 60，父容器高度一半减 30 = CENTER_VERTICAL
    @Param
    readonly centerY: number;
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.visible) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Row.create();
                        Row.width(72);
                        Row.height(60);
                        Row.padding(20);
                        Row.backgroundColor('#E64E4E4E');
                        Row.borderRadius(18);
                        Row.border({ width: 1, color: '#40808080' });
                        Row.alignItems(VerticalAlign.Center);
                        Row.justifyContent(FlexAlign.Center);
                        Row.shadow({ radius: 12, color: 'rgba(0,0,0,0.2)', offsetY: 2 });
                        Row.position({
                            x: -73 + this.shiftX,
                            y: this.centerY
                        });
                        Row.opacity(this.alpha);
                        Row.hitTestBehavior(HitTestMode.None);
                    }, Row);
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new ViaIcon(this, {
                                    icon: { "id": 16777974, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    iconSize: 24,
                                    iconColor: '#FFFFFF',
                                    rotateDeg: this.forward ? 180 : 0
                                }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/SwipeNavIndicator.ets", line: 24, col: 9 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        icon: { "id": 16777974, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                        iconSize: 24,
                                        iconColor: '#FFFFFF',
                                        rotateDeg: this.forward ? 180 : 0
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                    icon: { "id": 16777974, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                    iconSize: 24,
                                    iconColor: '#FFFFFF',
                                    rotateDeg: this.forward ? 180 : 0
                                });
                            }
                        }, { name: "ViaIcon" });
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
    }
    public updateStateVars(params) {
        if (params === undefined) {
            return;
        }
        if ("visible" in params) {
            this.updateParam("visible", params.visible);
        }
        if ("forward" in params) {
            this.updateParam("forward", params.forward);
        }
        if ("shiftX" in params) {
            this.updateParam("shiftX", params.shiftX);
        }
        if ("alpha" in params) {
            this.updateParam("alpha", params.alpha);
        }
        if ("centerY" in params) {
            this.updateParam("centerY", params.centerY);
        }
    }
    rerender() {
        this.updateDirtyElements();
    }
}
