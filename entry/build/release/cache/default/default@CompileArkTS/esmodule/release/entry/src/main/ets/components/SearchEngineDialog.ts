if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import type { SearchEngineDef } from '../common/SearchEngines';
import { computeDialogWidthVp, dialogTransition } from "@normalized:N&&&entry/src/main/ets/components/ViaDialogCard&";
export class SearchEngineDialog extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.initParam("title", (params && "title" in params) ? params.title : undefined);
        this.initParam("items", (params && "items" in params) ? params.items : undefined);
        this.initParam("selectedKey", (params && "selectedKey" in params) ? params.selectedKey : undefined);
        this.onSelect = "onSelect" in params ? params.onSelect : (_key: string): void => { };
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.resetParam("title", (params && "title" in params) ? params.title : undefined);
        this.resetParam("items", (params && "items" in params) ? params.items : undefined);
        this.resetParam("selectedKey", (params && "selectedKey" in params) ? params.selectedKey : undefined);
        this.onSelect = "onSelect" in params ? params.onSelect : (_key: string): void => { };
    }
    @Param
    readonly title: ResourceStr;
    @Param
    readonly items: SearchEngineDef[];
    @Param
    readonly selectedKey: string;
    @Event
    onSelect: (key: string) => void;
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
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Scroll.create();
            Scroll.constraintSize({ maxHeight: 384 });
        }, Scroll);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            ForEach.create();
            const forEachItemGenFunction = _item => {
                const item = _item;
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Row.create({ space: 24 });
                    Row.width('100%');
                    Row.padding({ left: 16, right: 16, top: 12, bottom: 12 });
                    Row.onClick(() => {
                        this.onSelect(item.key);
                    });
                }, Row);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Circle.create({ width: 16, height: 16 });
                    Circle.fill(this.selectedKey === item.key ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : Color.Transparent);
                    Circle.stroke(this.selectedKey === item.key ? Color.Transparent : { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Circle.strokeWidth(2);
                }, Circle);
                this.observeComponentCreation2((elmtId, isInitialRender) => {
                    Text.create(item.name);
                    Text.fontSize(14);
                    Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    Text.maxLines(1);
                    Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                    Text.layoutWeight(1);
                }, Text);
                Text.pop();
                Row.pop();
            };
            this.forEachUpdateFunction(elmtId, this.items, forEachItemGenFunction, (item: SearchEngineDef) => item.key, false, false);
        }, ForEach);
        ForEach.pop();
        Column.pop();
        Scroll.pop();
        Column.pop();
    }
    public updateStateVars(params) {
        if (params === undefined) {
            return;
        }
        if ("title" in params) {
            this.updateParam("title", params.title);
        }
        if ("items" in params) {
            this.updateParam("items", params.items);
        }
        if ("selectedKey" in params) {
            this.updateParam("selectedKey", params.selectedKey);
        }
    }
    rerender() {
        this.updateDirtyElements();
    }
}
