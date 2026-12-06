if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
export class AppIcon extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.initParam("icon", (params && "icon" in params) ? params.icon : undefined);
        this.initParam("iconSize", (params && "iconSize" in params) ? params.iconSize : 24);
        this.initParam("iconColor", (params && "iconColor" in params) ? params.iconColor : { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.resetParam("icon", (params && "icon" in params) ? params.icon : undefined);
        this.resetParam("iconSize", (params && "iconSize" in params) ? params.iconSize : 24);
        this.resetParam("iconColor", (params && "iconColor" in params) ? params.iconColor : { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
    }
    @Param
    readonly icon: Resource;
    @Param
    readonly iconSize: number;
    @Param
    readonly iconColor: ResourceColor;
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            SymbolGlyph.create(this.icon);
            SymbolGlyph.fontSize(this.iconSize);
            SymbolGlyph.fontColor([this.iconColor]);
        }, SymbolGlyph);
    }
    public updateStateVars(params) {
        if (params === undefined) {
            return;
        }
        if ("icon" in params) {
            this.updateParam("icon", params.icon);
        }
        if ("iconSize" in params) {
            this.updateParam("iconSize", params.iconSize);
        }
        if ("iconColor" in params) {
            this.updateParam("iconColor", params.iconColor);
        }
    }
    rerender() {
        this.updateDirtyElements();
    }
}
