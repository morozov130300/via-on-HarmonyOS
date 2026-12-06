if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
interface ViaDialogCard_Params {
    content?: () => void;
    cardWidth?: number;
}
import display from "@ohos:display";
import type window from "@ohos:window";
import { dialogTransition } from "@normalized:N&&&entry/src/main/ets/common/Transitions&";
// 原版 w5.k.f0()：弹窗宽 = min(窗口宽,窗口高) − 72dp；
// 大屏（g6.y.E）或横屏时上限 300dp
// f13288c/f13289d 取自 Activity content view 宽高 = 应用窗口尺寸，
// 分屏/悬浮窗时是窗口而非物理屏，故此处必须用 windowRect。
export function computeDialogWidthVp(): number {
    try {
        let wPx = 0;
        let hPx = 0;
        try {
            // EntryAbility.setupWindow 已把主窗口存入 AppStorage（分屏/悬浮窗时即当前应用窗口）
            const win = AppStorage.get<window.Window>('mainWindow');
            if (win) {
                const rect = win.getWindowProperties().windowRect;
                wPx = rect.width;
                hPx = rect.height;
            }
        }
        catch (error) {
            // 取不到窗口时退回物理屏
        }
        if (wPx <= 0) {
            const d = display.getDefaultDisplaySync();
            wPx = d.width;
            hPx = d.height;
        }
        const density = display.getDefaultDisplaySync().densityPixels;
        if (density <= 0 || wPx <= 0) {
            return 288;
        }
        const wVp = wPx / density;
        const hVp = hPx / density;
        let width = Math.min(wVp, hVp) - 72;
        const isLargeScreen = wVp >= 600;
        if ((isLargeScreen || wVp > hVp) && width > 300) {
            width = 300;
        }
        return width;
    }
    catch (error) {
        return 288;
    }
}
export { dialogTransition };
export class ViaDialogCard extends ViewPU {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda = undefined, extraInfo) {
        super(parent, __localStorage, elmtId, extraInfo);
        if (typeof paramsLambda === "function") {
            this.paramsGenerator_ = paramsLambda;
        }
        this.content = undefined;
        this.cardWidth = 0;
        this.setInitiallyProvidedValue(params);
        this.finalizeConstruction();
    }
    setInitiallyProvidedValue(params: ViaDialogCard_Params) {
        if (params.content !== undefined) {
            this.content = params.content;
        }
        if (params.cardWidth !== undefined) {
            this.cardWidth = params.cardWidth;
        }
    }
    updateStateVars(params: ViaDialogCard_Params) {
    }
    purgeVariableDependenciesOnElmtId(rmElmtId) {
    }
    aboutToBeDeleted() {
        SubscriberManager.Get().delete(this.id__());
        this.aboutToBeDeletedInternal();
    }
    private __content;
    private cardWidth: number;
    aboutToAppear(): void {
        this.cardWidth = computeDialogWidthVp();
    }
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width(this.cardWidth);
            Column.padding({ top: 12, bottom: 12 });
            Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Column.borderRadius(18);
            Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            Column.transition(dialogTransition());
        }, Column);
        this.content.bind(this)();
        Column.pop();
    }
    rerender() {
        this.updateDirtyElements();
    }
    public __resetStateVarsOnReuse__Internal(params: Object): void {
    }
}
