if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { CameraConstants, CameraPosition, CaptureMode } from "@normalized:N&&&@ohos/zxing/src/main/ets/scan/constants/CameraConstants&2.1.6";
import CameraService from "@normalized:N&&&@ohos/zxing/src/main/ets/scan/model/CameraService&2.1.6";
import router from "@ohos:router";
import CameraPreview from "@normalized:N&&&@ohos/zxing/src/main/ets/scan/CameraPreview&2.1.6";
import type BarcodeFormat from '../core/BarcodeFormat';
import type { ScanPreviewState } from './model/ScanOptions';
import type CameraLifecycle from './model/CameraLifecycle';
import type camera from "@ohos:multimedia.camera";
import MainModel from "@normalized:N&&&@ohos/zxing/src/main/ets/scan/viewmodel/CustomCameraModel&2.1.6";
import DimensionUtil from "@normalized:N&&&@ohos/zxing/src/main/ets/scan/utils/DimensionUtil&2.1.6";
import prompt from "@ohos:promptAction";
import type { DecodeResultAttribute } from './constants/CameraCodeScanConst';
import photoAccessHelper from "@ohos:file.photoAccessHelper";
import hilog from "@ohos:hilog";
import { MyStorage } from "@normalized:N&&&@ohos/zxing/src/main/ets/scan/utils/CameraType&2.1.6";
export default class CameraView extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.initParam("active", (params && "active" in params) ? params.active : true);
        this.initParam("previewRatio", (params && "previewRatio" in params) ? params.previewRatio : 0);
        this.initParam("cover", (params && "cover" in params) ? params.cover : false);
        this.initParam("cameraPosition", (params && "cameraPosition" in params) ? params.cameraPosition : CameraPosition.BACK);
        this.initParam("formats", (params && "formats" in params) ? params.formats : []);
        this.initParam("decodeIntervalMs", (params && "decodeIntervalMs" in params) ? params.decodeIntervalMs : 200);
        this.initParam("scanAreaWidth", (params && "scanAreaWidth" in params) ? params.scanAreaWidth : 0);
        this.initParam("scanAreaHeight", (params && "scanAreaHeight" in params) ? params.scanAreaHeight : 0);
        this.initParam("scanAreaAspectRatio", (params && "scanAreaAspectRatio" in params) ? params.scanAreaAspectRatio : 0);
        this.initParam("singleScan", (params && "singleScan" in params) ? params.singleScan : false);
        this.initParam("restartToken", (params && "restartToken" in params) ? params.restartToken : 0);
        this.onScanResult = "onScanResult" in params ? params.onScanResult : () => { };
        this.onStateChange = "onStateChange" in params ? params.onStateChange : () => { };
        this.previewError = '';
        this.retryToken = 0;
        this.mainModel = null;
        this.listenerData = null;
        this.isQRCodeScanStopped = false;
        this.curCaptureMode = CaptureMode.PREVIEW_FRAME;
        this.isRatioChanging = false;
        this.curRatio = CameraConstants.RATIO_DEFAULT_VALUE;
        this.isRatioEnable = false;
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.resetParam("active", (params && "active" in params) ? params.active : true);
        this.resetParam("previewRatio", (params && "previewRatio" in params) ? params.previewRatio : 0);
        this.resetParam("cover", (params && "cover" in params) ? params.cover : false);
        this.resetParam("cameraPosition", (params && "cameraPosition" in params) ? params.cameraPosition : CameraPosition.BACK);
        this.resetParam("formats", (params && "formats" in params) ? params.formats : []);
        this.resetParam("decodeIntervalMs", (params && "decodeIntervalMs" in params) ? params.decodeIntervalMs : 200);
        this.resetParam("scanAreaWidth", (params && "scanAreaWidth" in params) ? params.scanAreaWidth : 0);
        this.resetParam("scanAreaHeight", (params && "scanAreaHeight" in params) ? params.scanAreaHeight : 0);
        this.resetParam("scanAreaAspectRatio", (params && "scanAreaAspectRatio" in params) ? params.scanAreaAspectRatio : 0);
        this.resetParam("singleScan", (params && "singleScan" in params) ? params.singleScan : false);
        this.resetParam("restartToken", (params && "restartToken" in params) ? params.restartToken : 0);
        this.onScanResult = "onScanResult" in params ? params.onScanResult : () => { };
        this.onStateChange = "onStateChange" in params ? params.onStateChange : () => { };
        this.previewError = '';
        this.retryToken = 0;
        this.isQRCodeScanStopped = false;
        this.curCaptureMode = CaptureMode.PREVIEW_FRAME;
        this.isRatioChanging = false;
        this.curRatio = CameraConstants.RATIO_DEFAULT_VALUE;
        this.isRatioEnable = false;
    }
    @Param
    readonly active: boolean;
    @Param
    readonly previewRatio: number;
    @Param
    readonly cover: boolean;
    @Param
    readonly cameraPosition: CameraPosition;
    // Preserve the upstream camera scanner's default QR and 1D decoding path.
    @Param
    readonly formats: BarcodeFormat[];
    @Param
    readonly decodeIntervalMs: number;
    @Param
    readonly scanAreaWidth: number;
    @Param
    readonly scanAreaHeight: number;
    @Param
    readonly scanAreaAspectRatio: number;
    @Param
    readonly singleScan: boolean;
    @Param
    readonly restartToken: number;
    @Event
    onScanResult: (text: string) => void;
    @Event
    onStateChange: (state: ScanPreviewState) => void;
    @Local
    previewError: string;
    @Local
    retryToken: number;
    private mainModel: MainModel | null;
    private listenerData: CameraLifecycle | null;
    @Local
    isQRCodeScanStopped: boolean;
    @Provider(CameraConstants.CAPTURE_MODE_KEY)
    curCaptureMode: CaptureMode;
    @Provider(CameraConstants.RATION_CHANGE_KEY)
    isRatioChanging: boolean;
    @Provider(CameraConstants.RATION_KEY)
    curRatio: number;
    @Provider(CameraConstants.RATION_ENABLE)
    isRatioEnable: boolean;
    aboutToAppear() {
        DimensionUtil.getInstance().init(this.getUIContext().getHostContext()!);
        let that = this;
        that.mainModel = MainModel.getInstant();
        let listenerData: CameraLifecycle = {
            onCameraConfigure(mode: CaptureMode, position: CameraPosition, resolution: camera.Size, resolutions: camera.Profile[]) {
                that.isRatioEnable = (position === CameraPosition.BACK);
                that.curCaptureMode = mode;
                (that.mainModel as MainModel).hideRationMenu(0, () => {
                    that.isRatioChanging = false;
                });
            },
            onRatioChanged(outputRation: number, outputRationRage: number[]) {
                that.curRatio = outputRation;
            },
        };
        this.listenerData = listenerData;
        CameraService.getInstance().addLifecycleListener(listenerData);
    }
    aboutToDisappear() {
        if (this.listenerData !== null) {
            CameraService.getInstance().removeLifecycleListener(this.listenerData);
            this.listenerData = null;
        }
        if (this.mainModel !== null) {
            (this.mainModel as MainModel).destroy();
            this.mainModel = null;
        }
        DimensionUtil.release();
        CameraService.getInstance().destroy().catch((error: Error) => {
            hilog.error(0x0001, 'CameraView', `destroy failed: ${error == null ? 'null' : error.message ?? error}`);
        });
    }
    TopButton(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width("100%");
            Row.margin({ top: 24 });
            Row.padding({ left: 24, right: 24 });
            Row.alignItems(VerticalAlign.Top);
            Row.justifyContent(FlexAlign.SpaceBetween);
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 返回按钮
            Button.createWithChild({ type: ButtonType.Normal, stateEffect: true });
            // 返回按钮
            Button.backgroundColor('#00000000');
            // 返回按钮
            Button.width(DimensionUtil.getVp({ "id": 16778091, "type": 10002, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }));
            // 返回按钮
            Button.height(DimensionUtil.getVp({ "id": 16778091, "type": 10002, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }));
            // 返回按钮
            Button.onClick(() => {
                router.back();
            });
        }, Button);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Image.create({ "id": 16778131, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Image.width(DimensionUtil.getVp({ "id": 16778091, "type": 10002, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }) / 2);
            Image.height(DimensionUtil.getVp({ "id": 16778091, "type": 10002, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }) / 2);
            Image.objectFit(ImageFit.Fill);
        }, Image);
        // 返回按钮
        Button.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 相册图片
            Button.createWithChild({ type: ButtonType.Normal, stateEffect: true });
            // 相册图片
            Button.backgroundColor('#00000000');
            // 相册图片
            Button.width(DimensionUtil.getVp({ "id": 16778091, "type": 10002, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }));
            // 相册图片
            Button.height(DimensionUtil.getVp({ "id": 16778091, "type": 10002, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }));
            // 相册图片
            Button.onClick(async () => {
                try {
                    this.isQRCodeScanStopped = true;
                    let photoSelectOptions = new photoAccessHelper.PhotoSelectOptions();
                    photoSelectOptions.MIMEType = photoAccessHelper.PhotoViewMIMETypes.IMAGE_TYPE;
                    photoSelectOptions.maxSelectNumber = 1;
                    let photoViewPicker = new photoAccessHelper.PhotoViewPicker();
                    let photoSelectResult: photoAccessHelper.PhotoSelectResult = await photoViewPicker.select(photoSelectOptions);
                    let uris: Array<string> = photoSelectResult.photoUris;
                    if (uris === null || uris === undefined || uris.length === 0) {
                        hilog.warn(0x0001, 'CameraView', 'photoViewPicker.select returned empty uris');
                        return;
                    }
                    await CameraService.getInstance().parseImageQRCode(uris[0], (showResult: DecodeResultAttribute) => {
                        if (showResult != undefined && showResult.isSucess) {
                            let decodeText = showResult.decodeResult;
                            MyStorage.instance().qrCodeParseResult = decodeText;
                        }
                        else {
                            prompt.showToast({
                                message: { "id": 16778089, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                            });
                        }
                    });
                }
                catch (e) {
                    hilog.error(0x0001, 'CameraView', `onClick photo pick/parse failed: ${e == null ? 'null' : (e as Error).message ?? e}`);
                    prompt.showToast({
                        message: { "id": 16778089, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                    });
                }
                finally {
                    this.isQRCodeScanStopped = false;
                }
            });
        }, Button);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Image.create({ "id": 16778133, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Image.width(DimensionUtil.getVp({ "id": 16778091, "type": 10002, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }) / 2);
            Image.height(DimensionUtil.getVp({ "id": 16778091, "type": 10002, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }) / 2);
            Image.objectFit(ImageFit.Fill);
        }, Image);
        // 相册图片
        Button.pop();
        Row.pop();
    }
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Stack.create({ alignContent: Alignment.Top });
            Stack.backgroundColor(Color.Black);
            Stack.height("100%");
        }, Stack);
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new CameraPreview(this, { active: this.active, paused: this.isQRCodeScanStopped,
                        captureMode: this.curCaptureMode,
                        previewRatio: this.previewRatio, cover: this.cover, cameraPosition: this.cameraPosition,
                        formats: this.formats, decodeIntervalMs: this.decodeIntervalMs,
                        scanAreaWidth: this.scanAreaWidth, scanAreaHeight: this.scanAreaHeight,
                        scanAreaAspectRatio: this.scanAreaAspectRatio, singleScan: this.singleScan,
                        retryToken: this.retryToken + this.restartToken, onScanResult: this.onScanResult,
                        onStateChange: (state: ScanPreviewState) => {
                            this.previewError = state.status === 'error' ? state.message : '';
                            this.onStateChange(state);
                        }
                    }, undefined, elmtId, () => { }, { page: "oh_modules/.ohpm/@ohos+zxing@2.1.6/oh_modules/@ohos/zxing/src/main/ets/scan/CameraView.ets", line: 159, col: 7 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            active: this.active,
                            paused: this.isQRCodeScanStopped,
                            captureMode: this.curCaptureMode,
                            previewRatio: this.previewRatio,
                            cover: this.cover,
                            cameraPosition: this.cameraPosition,
                            formats: this.formats,
                            decodeIntervalMs: this.decodeIntervalMs,
                            scanAreaWidth: this.scanAreaWidth,
                            scanAreaHeight: this.scanAreaHeight,
                            scanAreaAspectRatio: this.scanAreaAspectRatio,
                            singleScan: this.singleScan,
                            retryToken: this.retryToken + this.restartToken,
                            onScanResult: this.onScanResult,
                            onStateChange: (state: ScanPreviewState) => {
                                this.previewError = state.status === 'error' ? state.message : '';
                                this.onStateChange(state);
                            }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        active: this.active, paused: this.isQRCodeScanStopped,
                        captureMode: this.curCaptureMode,
                        previewRatio: this.previewRatio, cover: this.cover, cameraPosition: this.cameraPosition,
                        formats: this.formats, decodeIntervalMs: this.decodeIntervalMs,
                        scanAreaWidth: this.scanAreaWidth, scanAreaHeight: this.scanAreaHeight,
                        scanAreaAspectRatio: this.scanAreaAspectRatio, singleScan: this.singleScan,
                        retryToken: this.retryToken + this.restartToken
                    });
                }
            }, { name: "CameraPreview" });
        }
        this.TopButton.bind(this)();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.previewError.length > 0) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Column.create();
                        Column.margin({ top: 80 });
                    }, Column);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create(this.previewError);
                        Text.fontColor(Color.White);
                    }, Text);
                    Text.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Button.createWithLabel('重试');
                        Button.onClick(() => { this.retryToken++; });
                    }, Button);
                    Button.pop();
                    Column.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        Stack.pop();
    }
    public updateStateVars(params) {
        if (params === undefined) {
            return;
        }
        if ("active" in params) {
            this.updateParam("active", params.active);
        }
        if ("previewRatio" in params) {
            this.updateParam("previewRatio", params.previewRatio);
        }
        if ("cover" in params) {
            this.updateParam("cover", params.cover);
        }
        if ("cameraPosition" in params) {
            this.updateParam("cameraPosition", params.cameraPosition);
        }
        if ("formats" in params) {
            this.updateParam("formats", params.formats);
        }
        if ("decodeIntervalMs" in params) {
            this.updateParam("decodeIntervalMs", params.decodeIntervalMs);
        }
        if ("scanAreaWidth" in params) {
            this.updateParam("scanAreaWidth", params.scanAreaWidth);
        }
        if ("scanAreaHeight" in params) {
            this.updateParam("scanAreaHeight", params.scanAreaHeight);
        }
        if ("scanAreaAspectRatio" in params) {
            this.updateParam("scanAreaAspectRatio", params.scanAreaAspectRatio);
        }
        if ("singleScan" in params) {
            this.updateParam("singleScan", params.singleScan);
        }
        if ("restartToken" in params) {
            this.updateParam("restartToken", params.restartToken);
        }
    }
    rerender() {
        this.updateDirtyElements();
    }
}
