import CameraCaptureMode from "@normalized:N&&&@ohos/zxing/src/main/ets/scan/constants/CameraCaptureMode&2.1.6";
import { CameraConstants } from "@normalized:N&&&@ohos/zxing/src/main/ets/scan/constants/CameraConstants&2.1.6";
import DimensionUtil from "@normalized:N&&&@ohos/zxing/src/main/ets/scan/utils/DimensionUtil&2.1.6";
export default class MainModel {
    private static instant: MainModel | null = null;
    private cameraModes: Array<CameraCaptureMode> = new Array();
    private bigScales: Array<number> = new Array(CameraConstants.RATION_SLIDER_BIG_SUM);
    private ratioStepSize: number = DimensionUtil.getVp({ "id": 16778123, "type": 10002, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
    private ratioStepOffset: number = DimensionUtil.getVp({ "id": 16778128, "type": 10002, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
    private ratioSliderMaxValue: number = 0;
    private ratioMenuShowTasker: number | null = null;
    private constructor() {
        this.setRatioSliderTrackWidth();
        this.setCameraModes();
        this.setBigScales();
    }
    private setCameraModes() {
        this.cameraModes.push(new CameraCaptureMode('', 0));
        this.cameraModes.push(new CameraCaptureMode('', 1));
        this.cameraModes.push(new CameraCaptureMode('XXX', 2));
        this.cameraModes.push(new CameraCaptureMode('XXX', 3));
        this.cameraModes.push(new CameraCaptureMode('XXXX', 4));
        this.cameraModes.push(new CameraCaptureMode('', 5));
        this.cameraModes.push(new CameraCaptureMode('', 6));
    }
    private setBigScales() {
        for (let i = 0; i < CameraConstants.RATION_SLIDER_BIG_SUM; i++) {
            this.bigScales.push(i);
        }
    }
    public static getInstant(): MainModel {
        if (MainModel.instant == null) {
            MainModel.instant = new MainModel();
        }
        return MainModel.instant;
    }
    private setRatioSliderTrackWidth() {
        let circleSum = CameraConstants.RATION_SLIDER_BIG_SUM;
        let circleLength = circleSum * this.ratioStepSize;
        let offsetLength = (circleSum - 1) * this.ratioStepOffset;
        this.ratioSliderMaxValue = (circleLength + offsetLength);
    }
    public hideRationMenu(delay: number, callback: Function) {
        clearTimeout(this.ratioMenuShowTasker as number);
        this.ratioMenuShowTasker = setTimeout(() => {
            callback();
        }, delay);
    }
    public destroy() {
        if (this.ratioMenuShowTasker !== null) {
            clearTimeout(this.ratioMenuShowTasker as number);
            this.ratioMenuShowTasker = null;
        }
        this.cameraModes.length = 0;
        this.bigScales.length = 0;
        if (MainModel.instant === this) {
            MainModel.instant = null;
        }
    }
}
