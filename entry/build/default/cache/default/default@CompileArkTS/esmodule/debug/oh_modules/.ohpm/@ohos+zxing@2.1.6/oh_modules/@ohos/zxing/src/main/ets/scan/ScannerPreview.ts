if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import display from "@ohos:display";
import camera from "@ohos:multimedia.camera";
import window from "@ohos:window";
import type common from "@ohos:app.ability.common";
import hilog from "@ohos:hilog";
import BarcodeFormat from "@normalized:N&&&@ohos/zxing/src/main/ets/core/BarcodeFormat&2.1.6";
import CameraService from "@normalized:N&&&@ohos/zxing/src/main/ets/scan/model/CameraService&2.1.6";
import type CameraLifecycle from './model/CameraLifecycle';
import { CameraPosition, CaptureMode } from "@normalized:N&&&@ohos/zxing/src/main/ets/scan/constants/CameraConstants&2.1.6";
import { CameraOrientationHelper } from "@normalized:N&&&@ohos/zxing/src/main/ets/scan/utils/CameraOrientation&2.1.6";
import { computeCenteredScanArea } from "@normalized:N&&&@ohos/zxing/src/main/ets/scan/utils/ScanArea&2.1.6";
import { observeWindowRotation } from "@normalized:N&&&@ohos/zxing/src/main/ets/scan/utils/WindowRotationCompat&2.1.6";
import type { PreviewRotationInfo, PreviewRotationResult } from "@normalized:N&&&@ohos/zxing/src/main/ets/scan/utils/WindowRotationCompat&2.1.6";
import type { ScanOptions, ScanPreviewState } from './model/ScanOptions';
class ScanSweep extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.initParam("lineWidth", (params && "lineWidth" in params) ? params.lineWidth : 0);
        this.initParam("extent", (params && "extent" in params) ? params.extent : 0);
        this.progress = 0;
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.resetParam("lineWidth", (params && "lineWidth" in params) ? params.lineWidth : 0);
        this.resetParam("extent", (params && "extent" in params) ? params.extent : 0);
        this.progress = 0;
    }
    @Param
    readonly lineWidth: number;
    @Param
    readonly extent: number;
    @Local
    progress: number;
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width(Math.max(0, this.lineWidth - 8));
            Column.height(2);
            Column.backgroundColor('#5EEAD4');
            Column.position({ x: 4, y: 4 });
            Column.translate({ y: Math.max(0, this.extent - 10) * this.progress });
            Column.onAppear(() => {
                this.getUIContext().animateTo({ duration: 1800, curve: Curve.Linear,
                    iterations: -1, playMode: PlayMode.Normal }, () => { this.progress = 1; });
            });
            Column.onDisAppear(() => {
                this.getUIContext().animateTo({ duration: 0, iterations: 1 }, () => { this.progress = 0; });
            });
        }, Column);
        Column.pop();
    }
    public updateStateVars(params) {
        if (params === undefined) {
            return;
        }
        if ("lineWidth" in params) {
            this.updateParam("lineWidth", params.lineWidth);
        }
        if ("extent" in params) {
            this.updateParam("extent", params.extent);
        }
    }
    rerender() {
        this.updateDirtyElements();
    }
}
export default class ScannerPreview extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.initParam("active", (params && "active" in params) ? params.active : true);
        this.initParam("paused", (params && "paused" in params) ? params.paused : false);
        this.initParam("previewRatio", (params && "previewRatio" in params) ? params.previewRatio : 4 / 3);
        this.initParam("cover", (params && "cover" in params) ? params.cover : false);
        this.initParam("cameraPosition", (params && "cameraPosition" in params) ? params.cameraPosition : CameraPosition.BACK);
        this.initParam("mirrorFrontPreview", (params && "mirrorFrontPreview" in params) ? params.mirrorFrontPreview : true);
        this.initParam("captureMode", (params && "captureMode" in params) ? params.captureMode : CaptureMode.PREVIEW_FRAME);
        this.initParam("formats", (params && "formats" in params) ? params.formats : [BarcodeFormat.QR_CODE]);
        this.initParam("decodeIntervalMs", (params && "decodeIntervalMs" in params) ? params.decodeIntervalMs : 200);
        this.initParam("singleScan", (params && "singleScan" in params) ? params.singleScan : false);
        this.initParam("retryToken", (params && "retryToken" in params) ? params.retryToken : 0);
        this.initParam("scanAreaWidth", (params && "scanAreaWidth" in params) ? params.scanAreaWidth : 0);
        this.initParam("scanAreaHeight", (params && "scanAreaHeight" in params) ? params.scanAreaHeight : 0);
        this.initParam("scanAreaMaxSize", (params && "scanAreaMaxSize" in params) ? params.scanAreaMaxSize : 260);
        this.initParam("scanAreaAspectRatio", (params && "scanAreaAspectRatio" in params) ? params.scanAreaAspectRatio : 0);
        this.initParam("showScanFrame", (params && "showScanFrame" in params) ? params.showScanFrame : true);
        this.onScanResult = "onScanResult" in params ? params.onScanResult : () => { };
        this.onStateChange = "onStateChange" in params ? params.onStateChange : () => { };
        this.ready = false;
        this.frontPreview = false;
        this.completed = false;
        this.surfaceWidth = 0;
        this.surfaceHeight = 0;
        this.surfaceLeft = 0;
        this.surfaceTop = 0;
        this.scanWidth = 0;
        this.scanHeight = 0;
        this.scanLeft = 0;
        this.scanTop = 0;
        this.viewWidth = 0;
        this.viewHeight = 0;
        this.controller = new XComponentController();
        this.surfaceId = '';
        this.mounted = false;
        this.windowVisible = true;
        this.requested = false;
        this.runtimeFailed = false;
        this.version = 0;
        this.restartTimer = -1;
        this.rotation = -1;
        this.hostWindow = undefined;
        this.manager = undefined;
        this.listener = null;
        this.onDisplay = (): void => { this.updateGeometry(); };
        this.onFold = (): void => {
            if (!this.mounted || !this.active || !this.windowVisible) {
                return;
            }
            this.stop();
            this.runtimeFailed = false;
            this.emitState('starting', '折叠状态变化，正在重新连接相机…');
            this.restartTimer = setTimeout(() => { this.restartTimer = -1; this.start(); }, 350);
        };
        this.onWindowEvent = (event: window.WindowEventType): void => {
            if (event === window.WindowEventType.WINDOW_HIDDEN) {
                this.windowVisible = false;
                this.stop();
            }
            else if (event === window.WindowEventType.WINDOW_SHOWN) {
                this.windowVisible = true;
                this.runtimeFailed = false;
                this.start();
            }
        };
        this.onRotation = (info: PreviewRotationInfo): PreviewRotationResult | void => {
            this.rotation = info.type === 0 ?
                CameraOrientationHelper.fromWindowOrientation(info.orientation) : -1;
            this.updateGeometry();
            if (info.type === 0) {
                const rect = this.hostWindow?.getWindowProperties().windowRect;
                if (rect !== undefined) {
                    return { rectType: 0, windowRect: rect };
                }
            }
        };
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.resetParam("active", (params && "active" in params) ? params.active : true);
        this.resetParam("paused", (params && "paused" in params) ? params.paused : false);
        this.resetParam("previewRatio", (params && "previewRatio" in params) ? params.previewRatio : 4 / 3);
        this.resetParam("cover", (params && "cover" in params) ? params.cover : false);
        this.resetParam("cameraPosition", (params && "cameraPosition" in params) ? params.cameraPosition : CameraPosition.BACK);
        this.resetParam("mirrorFrontPreview", (params && "mirrorFrontPreview" in params) ? params.mirrorFrontPreview : true);
        this.resetParam("captureMode", (params && "captureMode" in params) ? params.captureMode : CaptureMode.PREVIEW_FRAME);
        this.resetParam("formats", (params && "formats" in params) ? params.formats : [BarcodeFormat.QR_CODE]);
        this.resetParam("decodeIntervalMs", (params && "decodeIntervalMs" in params) ? params.decodeIntervalMs : 200);
        this.resetParam("singleScan", (params && "singleScan" in params) ? params.singleScan : false);
        this.resetParam("retryToken", (params && "retryToken" in params) ? params.retryToken : 0);
        this.resetParam("scanAreaWidth", (params && "scanAreaWidth" in params) ? params.scanAreaWidth : 0);
        this.resetParam("scanAreaHeight", (params && "scanAreaHeight" in params) ? params.scanAreaHeight : 0);
        this.resetParam("scanAreaMaxSize", (params && "scanAreaMaxSize" in params) ? params.scanAreaMaxSize : 260);
        this.resetParam("scanAreaAspectRatio", (params && "scanAreaAspectRatio" in params) ? params.scanAreaAspectRatio : 0);
        this.resetParam("showScanFrame", (params && "showScanFrame" in params) ? params.showScanFrame : true);
        this.onScanResult = "onScanResult" in params ? params.onScanResult : () => { };
        this.onStateChange = "onStateChange" in params ? params.onStateChange : () => { };
        this.ready = false;
        this.frontPreview = false;
        this.completed = false;
        this.surfaceWidth = 0;
        this.surfaceHeight = 0;
        this.surfaceLeft = 0;
        this.surfaceTop = 0;
        this.scanWidth = 0;
        this.scanHeight = 0;
        this.scanLeft = 0;
        this.scanTop = 0;
        this.viewWidth = 0;
        this.viewHeight = 0;
        this.resetMonitorsOnReuse();
    }
    @Param
    readonly active: boolean;
    @Param
    readonly paused: boolean;
    @Param
    readonly previewRatio: number;
    @Param
    readonly cover: boolean;
    @Param
    readonly cameraPosition: CameraPosition;
    // Preserve the native selfie preview by default; scanners may request a scene view.
    @Param
    readonly mirrorFrontPreview: boolean;
    @Param
    readonly captureMode: CaptureMode;
    @Param
    readonly formats: BarcodeFormat[];
    @Param
    readonly decodeIntervalMs: number;
    @Param
    readonly singleScan: boolean;
    @Param
    readonly retryToken: number;
    @Param
    readonly scanAreaWidth: number;
    @Param
    readonly scanAreaHeight: number;
    @Param
    readonly scanAreaMaxSize: number;
    @Param
    readonly scanAreaAspectRatio: number;
    @Param
    readonly showScanFrame: boolean;
    @Event
    onScanResult: (text: string) => void;
    @Event
    onStateChange: (state: ScanPreviewState) => void;
    @Local
    ready: boolean;
    @Local
    frontPreview: boolean;
    @Local
    completed: boolean;
    @Local
    surfaceWidth: number;
    @Local
    surfaceHeight: number;
    @Local
    surfaceLeft: number;
    @Local
    surfaceTop: number;
    @Local
    scanWidth: number;
    @Local
    scanHeight: number;
    @Local
    scanLeft: number;
    @Local
    scanTop: number;
    @Local
    viewWidth: number;
    @Local
    viewHeight: number;
    private controller: XComponentController;
    private surfaceId: string;
    private mounted: boolean;
    private windowVisible: boolean;
    private requested: boolean;
    private runtimeFailed: boolean;
    private version: number;
    private restartTimer: number;
    private rotation: number;
    private hostWindow: window.Window | undefined;
    private manager: camera.CameraManager | undefined;
    private listener: CameraLifecycle | null;
    aboutToAppear(): void {
        this.mounted = true;
        this.listener = { onScanResult: (text: string) => {
                if (!this.mounted || !this.active || !this.windowVisible || this.paused || this.completed || !this.ready) {
                    return;
                }
                if (this.singleScan) {
                    this.completed = true;
                    CameraService.getInstance().setScanningPaused(true);
                }
                this.onScanResult(text);
            }, onCameraError: (code: number, message: string) => {
                if (!this.mounted || !this.active || !this.windowVisible) {
                    return;
                }
                this.stop();
                this.runtimeFailed = true;
                this.emitState('error', `相机连接中断（${code}）：${message}`);
            } };
        CameraService.getInstance().addLifecycleListener(this.listener);
        this.observe('camera fold', () => {
            this.manager = camera.getCameraManager(this.getUIContext().getHostContext() as common.UIAbilityContext);
            this.manager.on('foldStatusChange', this.onFold);
        });
        this.observe('display change', () => display.on('change', this.onDisplay));
        this.observe('display fold', () => display.on('foldStatusChange', this.onFold));
        this.observe('display mode', () => display.on('foldDisplayModeChange', this.onFold));
        window.getLastWindow(this.getUIContext().getHostContext() as common.UIAbilityContext).then((win: window.Window) => {
            if (!this.mounted) {
                return;
            }
            this.hostWindow = win;
            this.observe('rotation', () => observeWindowRotation(win, true, this.onRotation));
            this.observe('visibility', () => win.on('windowEvent', this.onWindowEvent));
            this.observe('size', () => win.on('windowSizeChange', this.onDisplay));
        }).catch((error: Error) => this.log('Bind window', error));
        this.start();
    }
    aboutToDisappear(): void {
        this.mounted = false;
        this.stop();
        this.observe('remove camera fold', () => this.manager?.off('foldStatusChange', this.onFold));
        this.manager = undefined;
        this.observe('remove display change', () => display.off('change', this.onDisplay));
        this.observe('remove display fold', () => display.off('foldStatusChange', this.onFold));
        this.observe('remove display mode', () => display.off('foldDisplayModeChange', this.onFold));
        const win = this.hostWindow;
        if (win !== undefined) {
            this.observe('remove rotation', () => observeWindowRotation(win, false, this.onRotation));
            this.observe('remove visibility', () => win.off('windowEvent', this.onWindowEvent));
            this.observe('remove size', () => win.off('windowSizeChange', this.onDisplay));
        }
        this.hostWindow = undefined;
        if (this.listener !== null) {
            CameraService.getInstance().removeLifecycleListener(this.listener);
            this.listener = null;
        }
    }
    @Monitor('active')
    private activeChanged(): void {
        if (this.active) {
            this.runtimeFailed = false;
            this.start();
        }
        else {
            this.stop();
        }
    }
    @Monitor('previewRatio', 'cameraPosition', 'captureMode', 'formats', 'decodeIntervalMs', 'retryToken')
    private optionsChanged(): void {
        this.stop();
        this.runtimeFailed = false;
        this.completed = false;
        this.start();
    }
    @Monitor('paused')
    private pauseChanged(): void {
        if (this.ready) {
            CameraService.getInstance().setScanningPaused(this.paused || this.completed);
        }
    }
    @Monitor('cover', 'scanAreaWidth', 'scanAreaHeight', 'scanAreaMaxSize', 'scanAreaAspectRatio')
    private geometryChanged(): void { this.updateGeometry(); }
    private onDisplay;
    private onFold;
    private onWindowEvent;
    private onRotation;
    private start(): void {
        if (!this.mounted || !this.active || !this.windowVisible || this.runtimeFailed || this.requested ||
            this.restartTimer >= 0 || this.surfaceId.length === 0 || this.viewWidth <= 0 || this.viewHeight <= 0) {
            return;
        }
        this.requested = true;
        this.emitState('starting', '正在连接相机…');
        const version = ++this.version;
        const options: ScanOptions = { previewRatio: this.previewRatio, cameraPosition: this.cameraPosition,
            formats: this.formats, decodeIntervalMs: this.decodeIntervalMs, captureMode: this.captureMode };
        CameraService.getInstance().initScanPreview(this.getUIContext().getHostContext() as common.UIAbilityContext, this.surfaceId, options).then(() => {
            if (!this.mounted || !this.active || !this.windowVisible || version !== this.version) {
                return;
            }
            this.ready = true;
            CameraService.getInstance().setScanningPaused(this.paused || this.completed);
            if (this.updateGeometry()) {
                this.emitState('ready', '相机已就绪');
            }
        }).catch((error: Error) => {
            if (this.mounted && version === this.version) {
                this.ready = false;
                this.emitState('error', error.message);
            }
        });
    }
    private stop(): void {
        ++this.version;
        clearTimeout(this.restartTimer);
        this.restartTimer = -1;
        this.ready = false;
        if (this.requested) {
            this.requested = false;
            CameraService.getInstance().release().catch((error: Error) => this.log('Release', error));
        }
    }
    private emitState(status: string, message: string): void {
        const service = CameraService.getInstance();
        const size = service.getPreviewStreamSize();
        this.onStateChange({ status, message, cameraLabel: service.getActiveCameraLabel(),
            streamWidth: size.width, streamHeight: size.height });
    }
    private updateGeometry(): boolean {
        if (!this.ready || !this.mounted || !this.active || !this.windowVisible ||
            this.viewWidth <= 0 || this.viewHeight <= 0) {
            return false;
        }
        try {
            const ui = this.getUIContext();
            const width = ui.vp2px(this.viewWidth);
            const height = ui.vp2px(this.viewHeight);
            const service = CameraService.getInstance();
            this.frontPreview = service.getCameraPosition() === CameraPosition.FRONT;
            const stream = service.getPreviewStreamSize();
            const rotation = service.applyPreviewRotation(this.rotation);
            if (rotation < 0) {
                throw new Error('无法更新预览旋转角度');
            }
            const rect = CameraOrientationHelper.computeSurfaceRectForRotation(width, height, stream.width, stream.height, rotation, this.cover);
            this.controller.setXComponentSurfaceRotation({ lock: true });
            this.controller.setXComponentSurfaceRect({ surfaceWidth: rect.surfaceWidth,
                surfaceHeight: rect.surfaceHeight, offsetX: 0, offsetY: 0 });
            this.surfaceWidth = ui.px2vp(rect.surfaceWidth);
            this.surfaceHeight = ui.px2vp(rect.surfaceHeight);
            this.surfaceLeft = (this.viewWidth - this.surfaceWidth) / 2;
            this.surfaceTop = (this.viewHeight - this.surfaceHeight) / 2;
            const scale = rect.surfaceWidth / ((rotation === 90 || rotation === 270) ? stream.height : stream.width);
            const area = computeCenteredScanArea(width, height, Math.min(width, rect.surfaceWidth), Math.min(height, rect.surfaceHeight), stream.width, stream.height, rotation, scale, this.scanAreaWidth, this.scanAreaHeight, ui.vp2px(this.scanAreaMaxSize), this.scanAreaAspectRatio);
            this.scanWidth = ui.px2vp(area.width);
            this.scanHeight = ui.px2vp(area.height);
            this.scanLeft = ui.px2vp(area.left);
            this.scanTop = ui.px2vp(area.top);
            service.setScanRegion(area.region);
            return true;
        }
        catch (error) {
            this.log('Geometry', error as Error);
            this.emitState('error', (error as Error).message);
            return false;
        }
    }
    private observe(action: string, operation: () => void): void {
        try {
            operation();
        }
        catch (error) {
            this.log(action, error as Error);
        }
    }
    private log(action: string, error: Error): void {
        hilog.warn(0x0001, 'ScannerPreview', action + ': ' + error.message);
    }
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Stack.create({ alignContent: Alignment.TopStart });
            Stack.width('100%');
            Stack.height('100%');
            Stack.clip(true);
            Stack.backgroundColor(Color.Black);
            Stack.onAreaChange((_old: Area, area: Area) => {
                this.viewWidth = typeof area.width === 'number' ? area.width : 0;
                this.viewHeight = typeof area.height === 'number' ? area.height : 0;
                this.start();
                this.updateGeometry();
            });
        }, Stack);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            XComponent.create({ id: 'zxingScannerPreview', type: XComponentType.SURFACE, controller: this.controller }, "cn.edu.whut.uia/entry");
            XComponent.scale({ x: this.frontPreview && !this.mirrorFrontPreview ? -1 : 1, y: 1 });
            XComponent.width(this.surfaceWidth > 0 ? this.surfaceWidth : '100%');
            XComponent.height(this.surfaceHeight > 0 ? this.surfaceHeight : '100%');
            XComponent.position({ x: this.surfaceLeft, y: this.surfaceTop });
            XComponent.onLoad(() => {
                this.controller.setXComponentSurfaceRotation({ lock: true });
                this.surfaceId = this.controller.getXComponentSurfaceId();
                this.start();
            });
            XComponent.onDestroy(() => { this.surfaceId = ''; this.stop(); });
        }, XComponent);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.showScanFrame && this.ready && this.scanWidth > 0) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Column.create();
                        Column.width(this.viewWidth);
                        Column.height(this.scanTop);
                        Column.backgroundColor('#66000000');
                        Column.position({ x: 0, y: 0 });
                        Column.hitTestBehavior(HitTestMode.None);
                    }, Column);
                    Column.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Column.create();
                        Column.width(this.viewWidth);
                        Column.height(this.scanTop);
                        Column.backgroundColor('#66000000');
                        Column.position({ x: 0, y: this.scanTop + this.scanHeight });
                        Column.hitTestBehavior(HitTestMode.None);
                    }, Column);
                    Column.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Column.create();
                        Column.width(this.scanLeft);
                        Column.height(this.scanHeight);
                        Column.backgroundColor('#66000000');
                        Column.position({ x: 0, y: this.scanTop });
                        Column.hitTestBehavior(HitTestMode.None);
                    }, Column);
                    Column.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Column.create();
                        Column.width(this.scanLeft);
                        Column.height(this.scanHeight);
                        Column.backgroundColor('#66000000');
                        Column.position({ x: this.scanLeft + this.scanWidth, y: this.scanTop });
                        Column.hitTestBehavior(HitTestMode.None);
                    }, Column);
                    Column.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Stack.create({ alignContent: Alignment.TopStart });
                        Stack.width(this.scanWidth);
                        Stack.height(this.scanHeight);
                        Stack.position({ x: this.scanLeft, y: this.scanTop });
                        Stack.hitTestBehavior(HitTestMode.None);
                    }, Stack);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Column.create();
                        Column.width('100%');
                        Column.height('100%');
                        Column.border({ width: 1, color: '#FFD166' });
                    }, Column);
                    Column.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Column.create();
                        Column.width(20);
                        Column.height(20);
                        Column.border({ width: { left: 3, top: 3 }, color: '#FFD166' });
                    }, Column);
                    Column.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Column.create();
                        Column.width(20);
                        Column.height(20);
                        Column.border({ width: { right: 3, top: 3 }, color: '#FFD166' });
                        Column.position({ x: this.scanWidth - 20, y: 0 });
                    }, Column);
                    Column.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Column.create();
                        Column.width(20);
                        Column.height(20);
                        Column.border({ width: { left: 3, bottom: 3 }, color: '#FFD166' });
                        Column.position({ x: 0, y: this.scanHeight - 20 });
                    }, Column);
                    Column.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Column.create();
                        Column.width(20);
                        Column.height(20);
                        Column.border({ width: { right: 3, bottom: 3 }, color: '#FFD166' });
                        Column.position({ x: this.scanWidth - 20, y: this.scanHeight - 20 });
                    }, Column);
                    Column.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        If.create();
                        if (!this.paused && !this.completed) {
                            this.ifElseBranchUpdateFunction(0, () => {
                                {
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        if (isInitialRender) {
                                            let componentCall = new ScanSweep(this, { lineWidth: this.scanWidth, extent: this.scanHeight }, undefined, elmtId, () => { }, { page: "oh_modules/.ohpm/@ohos+zxing@2.1.6/oh_modules/@ohos/zxing/src/main/ets/scan/ScannerPreview.ets", line: 321, col: 50 });
                                            ViewV2.create(componentCall);
                                            let paramsLambda = () => {
                                                return {
                                                    lineWidth: this.scanWidth,
                                                    extent: this.scanHeight
                                                };
                                            };
                                            componentCall.paramsGenerator_ = paramsLambda;
                                        }
                                        else {
                                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                                lineWidth: this.scanWidth, extent: this.scanHeight
                                            });
                                        }
                                    }, { name: "ScanSweep" });
                                }
                            });
                        }
                        else {
                            this.ifElseBranchUpdateFunction(1, () => {
                            });
                        }
                    }, If);
                    If.pop();
                    Stack.pop();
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
        if ("paused" in params) {
            this.updateParam("paused", params.paused);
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
        if ("mirrorFrontPreview" in params) {
            this.updateParam("mirrorFrontPreview", params.mirrorFrontPreview);
        }
        if ("captureMode" in params) {
            this.updateParam("captureMode", params.captureMode);
        }
        if ("formats" in params) {
            this.updateParam("formats", params.formats);
        }
        if ("decodeIntervalMs" in params) {
            this.updateParam("decodeIntervalMs", params.decodeIntervalMs);
        }
        if ("singleScan" in params) {
            this.updateParam("singleScan", params.singleScan);
        }
        if ("retryToken" in params) {
            this.updateParam("retryToken", params.retryToken);
        }
        if ("scanAreaWidth" in params) {
            this.updateParam("scanAreaWidth", params.scanAreaWidth);
        }
        if ("scanAreaHeight" in params) {
            this.updateParam("scanAreaHeight", params.scanAreaHeight);
        }
        if ("scanAreaMaxSize" in params) {
            this.updateParam("scanAreaMaxSize", params.scanAreaMaxSize);
        }
        if ("scanAreaAspectRatio" in params) {
            this.updateParam("scanAreaAspectRatio", params.scanAreaAspectRatio);
        }
        if ("showScanFrame" in params) {
            this.updateParam("showScanFrame", params.showScanFrame);
        }
    }
    rerender() {
        this.updateDirtyElements();
    }
}
