if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
class DarkSearchWidgetCard extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
    }
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.height('100%');
            Column.justifyContent(FlexAlign.Center);
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            FormLink.create({
                action: 'router',
                abilityName: 'EntryAbility',
                params: { 'uiaCmd': 'uia://search' }
            });
            FormLink.width('100%');
        }, FormLink);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.height(48);
            Row.borderRadius(18);
            Row.backgroundColor('#000000');
            Row.alignItems(VerticalAlign.Center);
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Image.create({ "id": 16778081, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Image.width(24);
            Image.height(24);
            Image.margin({ left: 16, right: 16 });
            Image.colorFilter([
                0, 0, 0, 0, 1,
                0, 0, 0, 0, 1,
                0, 0, 0, 0, 1,
                0, 0, 0, 1, 0
            ]);
        }, Image);
        Row.pop();
        FormLink.pop();
        Column.pop();
    }
    rerender() {
        this.updateDirtyElements();
    }
    static getEntryName(): string {
        return "DarkSearchWidgetCard";
    }
}
ViewStackProcessor.StartGetAccessRecordingFor(ViewStackProcessor.AllocateNewElmetIdForNextComponent());
loadEtsCard(new DarkSearchWidgetCard(undefined, {}), "cn.edu.whut.uia/entry/ets/widget/pages/DarkSearchWidgetCard");
ViewStackProcessor.StopGetAccessRecording();
