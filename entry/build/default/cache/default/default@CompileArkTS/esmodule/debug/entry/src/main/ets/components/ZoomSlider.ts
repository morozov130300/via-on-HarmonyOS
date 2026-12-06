if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
export class ZoomSlider extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.initParam("zoom", (params && "zoom" in params) ? params.zoom : 100);
        this.initParam("highlightZoom", (params && "highlightZoom" in params) ? params.highlightZoom : -1);
        this.onZoomChange = "onZoomChange" in params ? params.onZoomChange : (zoom: number) => { };
        this.onZoomEnd = "onZoomEnd" in params ? params.onZoomEnd : (zoom: number) => { };
        this.trackWidth = 0;
        this.dragZoom = 100;
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.resetParam("zoom", (params && "zoom" in params) ? params.zoom : 100);
        this.resetParam("highlightZoom", (params && "highlightZoom" in params) ? params.highlightZoom : -1);
        this.onZoomChange = "onZoomChange" in params ? params.onZoomChange : (zoom: number) => { };
        this.onZoomEnd = "onZoomEnd" in params ? params.onZoomEnd : (zoom: number) => { };
        this.trackWidth = 0;
        this.dragZoom = 100;
        this.resetMonitorsOnReuse();
    }
    @Param
    readonly zoom: number;
    // 高亮圆点所在缩放值（w0.setHighlightProgress，缩放域）；<50 不显示
    @Param
    readonly highlightZoom: number;
    @Event
    onZoomChange: (zoom: number) => void;
    @Event
    onZoomEnd: (zoom: number) => void;
    @Local
    trackWidth: number;
    @Local
    dragZoom: number;
    aboutToAppear(): void {
        this.dragZoom = this.zoom;
    }
    // 外部值变化时同步拖动值（页面级提交/设置变更回写场景）
    @Monitor('zoom')
    onZoomParamChange(): void {
        this.dragZoom = this.zoom;
    }
    private clampZoom(zoom: number): number {
        let value = Math.round(zoom / 5) * 5;
        if (value < 50) {
            value = 50;
        }
        if (value > 200) {
            value = 200;
        }
        return value;
    }
    private pct(zoom: number): string {
        return `${((zoom - 50) / 150 * 100).toFixed(2)}%`;
    }
    private handleTouch(event: TouchEvent): void {
        if (this.trackWidth <= 0) {
            return;
        }
        const touch = event.touches[0];
        const fraction = Math.min(1, Math.max(0, touch.x / this.trackWidth));
        const next = this.clampZoom(50 + fraction * 150);
        if (next !== this.dragZoom) {
            this.dragZoom = next;
            this.onZoomChange(next);
        }
        if (event.type === TouchType.Up || event.type === TouchType.Cancel) {
            this.onZoomEnd(next);
        }
    }
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Stack.create({ alignContent: Alignment.Start });
            Stack.width('100%');
            Stack.height(24);
            Stack.onAreaChange((_oldArea: Area, newArea: Area) => {
                this.trackWidth = newArea.width as number;
            });
            Stack.onTouch((event: TouchEvent) => {
                this.handleTouch(event);
            });
        }, Stack);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 轨道底（x8.h.n：高 2dp、圆角 5dp、色 a8 #40808080）
            Row.create();
            // 轨道底（x8.h.n：高 2dp、圆角 5dp、色 a8 #40808080）
            Row.width('100%');
            // 轨道底（x8.h.n：高 2dp、圆角 5dp、色 a8 #40808080）
            Row.height(2);
            // 轨道底（x8.h.n：高 2dp、圆角 5dp、色 a8 #40808080）
            Row.borderRadius(1);
            // 轨道底（x8.h.n：高 2dp、圆角 5dp、色 a8 #40808080）
            Row.backgroundColor('#40808080');
        }, Row);
        // 轨道底（x8.h.n：高 2dp、圆角 5dp、色 a8 #40808080）
        Row.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 进度（accent）
            Column.create();
            // 进度（accent）
            Column.width(this.pct(this.dragZoom));
            // 进度（accent）
            Column.height(2);
            // 进度（accent）
            Column.borderRadius(1);
            // 进度（accent）
            Column.backgroundColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        }, Column);
        // 进度（accent）
        Column.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            // highlight 圆点（w0.onDraw）
            if (this.highlightZoom >= 50 && this.highlightZoom <= 200) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Circle.create({ width: 8, height: 8 });
                        Circle.fill(this.highlightZoom <= this.dragZoom ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : '#40808080');
                        Circle.position({ x: this.pct(this.highlightZoom), y: '50%' });
                        Circle.markAnchor({ x: 4, y: 4 });
                    }, Circle);
                });
            }
            // 滑块（x8.h.w：12dp accent 圆）
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 滑块（x8.h.w：12dp accent 圆）
            Circle.create({ width: 12, height: 12 });
            // 滑块（x8.h.w：12dp accent 圆）
            Circle.fill({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            // 滑块（x8.h.w：12dp accent 圆）
            Circle.position({ x: this.pct(this.dragZoom), y: '50%' });
            // 滑块（x8.h.w：12dp accent 圆）
            Circle.markAnchor({ x: 6, y: 6 });
        }, Circle);
        Stack.pop();
    }
    public updateStateVars(params) {
        if (params === undefined) {
            return;
        }
        if ("zoom" in params) {
            this.updateParam("zoom", params.zoom);
        }
        if ("highlightZoom" in params) {
            this.updateParam("highlightZoom", params.highlightZoom);
        }
    }
    rerender() {
        this.updateDirtyElements();
    }
}
