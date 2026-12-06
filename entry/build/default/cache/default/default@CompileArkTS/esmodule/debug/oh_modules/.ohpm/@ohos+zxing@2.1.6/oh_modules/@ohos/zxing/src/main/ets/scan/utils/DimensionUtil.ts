import type common from "@ohos:app.ability.common";
import display from "@ohos:display";
const DESIGN_WIDTH = 360;
const DESIGN_HEIGHT = 780;
export default class DimensionUtil {
    private static instance: DimensionUtil | null = null;
    private static globalContext: common.Context | null = null;
    public static getInstance() {
        if (DimensionUtil.instance == null) {
            DimensionUtil.instance = new DimensionUtil();
        }
        return DimensionUtil.instance;
    }
    init(context: common.Context) {
        DimensionUtil.globalContext = context;
    }
    static release(): void {
        DimensionUtil.globalContext = null;
        DimensionUtil.instance = null;
    }
    private static getResourceContext(): common.Context {
        if (DimensionUtil.globalContext === null) {
            throw new Error('DimensionUtil.init(context) must be called before reading resources');
        }
        return DimensionUtil.globalContext;
    }
    static adaptDimension(value: number): number {
        let deviceDisplay = display.getDefaultDisplaySync();
        let widthScale = deviceDisplay.width / DESIGN_WIDTH;
        let virtualHeight = widthScale * DESIGN_HEIGHT;
        let designDim = Math.sqrt(DESIGN_WIDTH * DESIGN_WIDTH + DESIGN_HEIGHT * DESIGN_HEIGHT);
        let virtualDim = Math.sqrt(deviceDisplay.width * deviceDisplay.width + virtualHeight * virtualHeight);
        return virtualDim * value / designDim;
    }
    static getPx(value: Resource): number {
        let beforeVp = DimensionUtil.getResourceContext().resourceManager.getNumber(value.id);
        return DimensionUtil.adaptDimension(beforeVp);
    }
    static getVp(value: Resource): number {
        let beforeVp = DimensionUtil.getResourceContext().resourceManager.getNumber(value.id);
        return px2vp(DimensionUtil.adaptDimension(beforeVp));
    }
    static getFp(value: Resource): number {
        let beforeFp = DimensionUtil.getResourceContext().resourceManager.getNumber(value.id);
        return px2fp(DimensionUtil.adaptDimension(beforeFp));
    }
}
