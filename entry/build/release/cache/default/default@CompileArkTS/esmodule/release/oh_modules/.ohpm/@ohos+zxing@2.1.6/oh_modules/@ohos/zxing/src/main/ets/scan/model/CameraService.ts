import camera from "@ohos:multimedia.camera";
import type { BusinessError } from "@ohos:base";
import { CameraPosition, CameraPreviewAspectRatio, CameraResolutionType, CaptureMode } from "@normalized:N&&&@ohos/zxing/src/main/ets/scan/constants/CameraConstants&2.1.6";
import CameraLifecycleProxy from "@normalized:N&&&@ohos/zxing/src/main/ets/scan/model/CameraLifecycleProxy&2.1.6";
import image from "@ohos:multimedia.image";
import type CameraLifecycle from './CameraLifecycle';
import BarcodeFormat from "@normalized:N&&&@ohos/zxing/src/main/ets/core/BarcodeFormat&2.1.6";
import type { DecodeResultAttribute, ImageAttribute } from '../constants/CameraCodeScanConst';
import display from "@ohos:display";
import type common from "@ohos:app.ability.common";
import photoAccessHelper from "@ohos:file.photoAccessHelper";
import dataSharePredicates from "@ohos:data.dataSharePredicates";
import { MyStorage } from "@normalized:N&&&@ohos/zxing/src/main/ets/scan/utils/CameraType&2.1.6";
import type { profileType } from "@normalized:N&&&@ohos/zxing/src/main/ets/scan/utils/CameraType&2.1.6";
import { CameraOrientationHelper } from "@normalized:N&&&@ohos/zxing/src/main/ets/scan/utils/CameraOrientation&2.1.6";
import taskpool from "@ohos:taskpool";
import hilog from "@ohos:hilog";
import { decodeFromPixels, decodeFromYUV } from "@normalized:N&&&@ohos/zxing/src/main/ets/scan/utils/DecodeTask&2.1.6";
import { copyScanLuminance } from "@normalized:N&&&@ohos/zxing/src/main/ets/scan/utils/ScanLuminance&2.1.6";
import type { ScanLuminanceFrame, ScanPixelRegion } from "@normalized:N&&&@ohos/zxing/src/main/ets/scan/utils/ScanLuminance&2.1.6";
import type { ScanOptions } from './ScanOptions';
// Older ImageReceiver SDKs expose release() without an off() declaration.
interface ImageReceiverEvents {
    off?: (type: 'imageArrival') => void;
}
export default class CameraService {
    private static instance: CameraService | null = null;
    private static teardownTask: Promise<void> = Promise.resolve();
    private cameraManager: camera.CameraManager | null = null;
    private camerasInfo: Array<camera.CameraDevice> | null = null;
    private cameraInput: camera.CameraInput | null = null;
    private outputCapability: camera.CameraOutputCapability | null = null;
    private previewProfile: camera.Profile | null = null;
    private outputRation: number = 0;
    private outputRationRange: Array<number> = [];
    private curMode: CaptureMode = CaptureMode.PHOTO;
    private curCameraPosition: CameraPosition = CameraPosition.BACK;
    private previewId: string = "";
    private previewOutput: camera.PreviewOutput | null = null;
    private cameraOutput: camera.CameraOutput | null = null;
    private captureSession: camera.CaptureSession | null = null;
    private isSessionStart: boolean = false;
    private isSessionCapture: boolean = false;
    private cameraLifecycleProxy: CameraLifecycleProxy;
    private isRun: boolean = true;
    private nextDecodeAt: number = 0;
    private mReceiver: image.ImageReceiver | null = null;
    private isDestroyed: boolean = false;
    private operationQueue: Promise<void> = Promise.resolve();
    private lifecycleVersion: number = 0;
    private configurationRequest: number = 0;
    private runtimeErrorCleanups: Array<() => void> = [];
    private runtimeErrorTimer: number = -1;
    private destroyTask: Promise<void> = Promise.resolve();
    private orientationPreviewOnly: boolean = false;
    private scanPreviewEnabled: boolean = false;
    private scanRegion: ScanPixelRegion | undefined = undefined;
    private scanFormats: BarcodeFormat[] = [];
    private decodeIntervalMs: number = 200;
    private scanningPaused: boolean = false;
    private requestedPreviewRatio: number = 0;
    private activeCameraLabel: string = '';
    private static readonly DOMAIN: number = 0x0001;
    private static readonly TAG: string = 'CameraService';
    private static readonly IMAGE_RECEIVER_FORMAT: number = 2000;
    private static readonly IMAGE_RECEIVER_CAPACITY: number = 8;
    private static readonly IMAGE_COMPONENT_TYPE: number = 4;
    private static readonly DECODE_INTERVAL_MS: number = 200;
    private static readonly DECODE_RECOVERY_MS: number = 60;
    private static readonly PROFILE_FORMAT_JPEG: number = 1003;
    private globalDisplay: display.Display | null = null;
    private constructor() {
        this.operationQueue = CameraService.teardownTask;
        this.cameraLifecycleProxy = new CameraLifecycleProxy();
    }
    /**
     * 获取 CameraService 单例。
     * @returns CameraService 单例
     */
    public static getInstance() {
        if (CameraService.instance == null) {
            CameraService.instance = new CameraService();
        }
        return CameraService.instance;
    }
    /**
     * 初始化相机服务。
     * @param context UIAbility 上下文
     * @param previewId XComponent surfaceId
     * @param captureMode 拍摄模式
     * @param capturePosition 相机位置（前/后置）
     */
    public init(context: any, previewId?: string, captureMode?: CaptureMode, capturePosition?: CameraPosition) {
        if (context === null || context === undefined) {
            throw new Error('CameraService.init: context is required');
        }
        // Preserve synchronous state/setup errors of the legacy void-returning entry.
        this.previewId = previewId ?? this.previewId;
        this.curMode = captureMode ?? this.curMode;
        this.curCameraPosition = capturePosition ?? this.curCameraPosition;
        this.globalDisplay = display.getDefaultDisplaySync();
        this.cameraManager = camera.getCameraManager(context);
        this.camerasInfo = this.cameraManager.getSupportedCameras();
        this.initialize(context, this.previewId, this.curMode, this.curCameraPosition, false).catch((e: Error) => {
            hilog.error(CameraService.DOMAIN, CameraService.TAG, `init failed: ${e.message}`);
        });
    }
    // All camera mutations share one queue, including setup and teardown.
    private enqueueOperation(operation: () => Promise<void>): Promise<void> {
        let result = this.operationQueue.then(operation);
        this.operationQueue = result.catch((e: Error) => {
            hilog.error(CameraService.DOMAIN, CameraService.TAG, `camera operation failed: ${e.message}`);
        });
        return result;
    }
    private initialize(context: any, previewId: string, captureMode: CaptureMode, capturePosition: CameraPosition, previewOnly: boolean, previewRatio: number = 0, enableScanning: boolean = false, scanOptions?: ScanOptions): Promise<void> {
        let version = ++this.lifecycleVersion;
        this.isDestroyed = false;
        return this.enqueueOperation(async () => {
            if (version !== this.lifecycleVersion) {
                return;
            }
            await this.releaseResources();
            if (version !== this.lifecycleVersion) {
                return;
            }
            this.orientationPreviewOnly = previewOnly;
            this.scanPreviewEnabled = enableScanning;
            this.scanRegion = undefined;
            this.scanFormats = scanOptions?.formats?.slice() ?? (previewOnly ? [BarcodeFormat.QR_CODE] : []);
            const interval = scanOptions?.decodeIntervalMs ?? (previewOnly ? CameraService.DECODE_INTERVAL_MS : 0);
            this.decodeIntervalMs = Number.isFinite(interval) && interval >= 0 ? interval : CameraService.DECODE_INTERVAL_MS;
            this.scanningPaused = false;
            this.requestedPreviewRatio = previewRatio;
            this.globalDisplay = display.getDefaultDisplaySync();
            this.previewId = previewId;
            this.curMode = captureMode;
            this.curCameraPosition = capturePosition;
            this.cameraManager = camera.getCameraManager(context);
            this.camerasInfo = this.cameraManager.getSupportedCameras();
            await this.configureCameraInternal(capturePosition, version);
        });
    }
    // 创建相机
    private async buildCameraIO(cameraDevice: camera.CameraDevice) {
        // Release previous session outputs and receiver before rebuilding
        await this.releaseSessionResources();
        this.isRun = true;
        this.nextDecodeAt = 0;
        if (!!this.cameraInput) {
            try {
                await this.cameraInput.close();
            }
            catch (e) {
                hilog.warn(CameraService.DOMAIN, CameraService.TAG, `buildCameraIO: close old cameraInput failed: ${e == null ? 'null' : (e as Error).message ?? e}`);
            }
        }
        this.cameraInput = (this.cameraManager as camera.CameraManager).createCameraInput(cameraDevice);
        await (this.cameraInput as camera.CameraInput).open();
        CameraOrientationHelper.enablePhysicalOrientation(this.cameraInput);
        this.previewOutput = (this.cameraManager as camera.CameraManager).createPreviewOutput(this.previewProfile as camera.Profile, this.previewId);
        this.captureSession = (this.cameraManager as camera.CameraManager).createCaptureSession();
        (this.captureSession as camera.CaptureSession).beginConfig();
        (this.captureSession as camera.CaptureSession).addInput((this.cameraInput as camera.CameraInput));
        (this.captureSession as camera.CaptureSession).addOutput(this.previewOutput as camera.CameraOutput);
        if (!this.orientationPreviewOnly || this.scanPreviewEnabled) {
            await this.initPreviewFrame();
        }
        this.watchRuntimeErrors(cameraDevice);
    }
    private watchRuntimeErrors(device: camera.CameraDevice): void {
        const version = this.lifecycleVersion;
        let reported = false;
        const callback = (error: BusinessError): void => {
            if (reported || version !== this.lifecycleVersion || this.isDestroyed) {
                return;
            }
            reported = true;
            this.scanningPaused = true;
            const code = error.code;
            const message = error.message || '相机已断开或被其他应用占用';
            // Native error dispatch holds the listener lock. Promise microtasks may still
            // run inside that dispatch; defer consumers (and off/release) to a new task.
            this.runtimeErrorTimer = setTimeout(() => {
                this.runtimeErrorTimer = -1;
                if (version !== this.lifecycleVersion || this.isDestroyed) {
                    return;
                }
                this.cameraLifecycleProxy.onCameraError(code, message);
            }, 0);
        };
        const input = this.cameraInput;
        const session = this.captureSession;
        const preview = this.previewOutput;
        const output = this.cameraOutput as camera.PreviewOutput | null;
        const register = (subscribe: () => void, unsubscribe: () => void): void => {
            try {
                subscribe();
                this.runtimeErrorCleanups.push(unsubscribe);
            }
            catch (error) {
                hilog.warn(CameraService.DOMAIN, CameraService.TAG, `Watch camera error: ${(error as Error).message}`);
            }
        };
        if (input !== null) {
            register(() => input.on('error', device, callback), () => input.off('error', device, callback));
        }
        if (session !== null) {
            register(() => session.on('error', callback), () => session.off('error', callback));
        }
        if (preview !== null) {
            register(() => preview.on('error', callback), () => preview.off('error', callback));
        }
        if (output !== null) {
            register(() => output.on('error', callback), () => output.off('error', callback));
        }
    }
    public setScanRegion(region?: ScanPixelRegion): void {
        this.scanRegion = region === undefined ? undefined : {
            left: region.left, top: region.top, width: region.width, height: region.height
        };
    }
    /** Shared preview component entry. The component owns rotation and fold events. */
    public initScanPreview(context: common.UIAbilityContext, previewId: string, options: ScanOptions = {}): Promise<void> {
        return this.initialize(context, previewId, options.captureMode ?? CaptureMode.PREVIEW_FRAME, options.cameraPosition ?? CameraPosition.BACK, true, options.previewRatio ?? 4 / 3, true, options);
    }
    public setScanningPaused(paused: boolean): void {
        this.scanningPaused = paused;
    }
    public getActiveCameraLabel(): string {
        return this.activeCameraLabel;
    }
    public getCameraPosition(): CameraPosition {
        return this.curCameraPosition;
    }
    private async startPreview(version: number) {
        await (this.captureSession as camera.CaptureSession).commitConfig();
        if (version !== this.lifecycleVersion) {
            return;
        }
        if (this.orientationPreviewOnly) {
            this.applyPreviewRotation();
        }
        await (this.captureSession as camera.CaptureSession).start();
        this.isSessionStart = true;
        if (version === this.lifecycleVersion) {
            this.configureScanFocus();
            this.cameraLifecycleProxy.onPreviewStart(this.curMode);
            this.setDefaultPreviewRation();
        }
    }
    private configureScanFocus(): void {
        const session = this.captureSession;
        if (!this.scanPreviewEnabled || session === null) {
            return;
        }
        try {
            const continuous = session.isFocusModeSupported(camera.FocusMode.FOCUS_MODE_CONTINUOUS_AUTO);
            const auto = session.isFocusModeSupported(camera.FocusMode.FOCUS_MODE_AUTO);
            hilog.info(CameraService.DOMAIN, CameraService.TAG, 'Scan focus: position=%{public}d continuous=%{public}s auto=%{public}s', this.curCameraPosition, String(continuous), String(auto));
            if (continuous) {
                session.setFocusMode(camera.FocusMode.FOCUS_MODE_CONTINUOUS_AUTO);
            }
            else if (auto) {
                session.setFocusMode(camera.FocusMode.FOCUS_MODE_AUTO);
                // The centered scan area is invariant under rotation and mirroring.
                session.setFocusPoint({ x: 0.5, y: 0.5 });
            }
        }
        catch (error) {
            // Optional focus control must never prevent preview or decoding.
            hilog.warn(CameraService.DOMAIN, CameraService.TAG, 'Configure scan focus failed: %{public}s', (error as Error).message);
        }
    }
    public applyPreviewRotation(displayRotationDegree: number = -1): number {
        return CameraOrientationHelper.applyPreviewRotation(this.previewOutput, true, displayRotationDegree);
    }
    public getPreviewStreamSize(): camera.Size {
        if (this.previewProfile !== null) {
            return (this.previewProfile as camera.Profile).size;
        }
        let fallback: camera.Size = { width: 1920, height: 1080 };
        return fallback;
    }
    private async setDefaultPreviewResolution() {
        this.previewProfile = this.getOutputScaleProfile(CameraResolutionType.PREVIEW);
        this.cameraLifecycleProxy.onCameraConfigure(this.curMode, this.curCameraPosition, (this.previewProfile as camera.Profile).size, (this.outputCapability as camera.CameraOutputCapability).previewProfiles);
    }
    private getOutputScaleProfile(resolutionType: CameraResolutionType): camera.Profile {
        const currentDisplay = this.globalDisplay ?? display.getDefaultDisplaySync();
        let targetScale = this.getAspectRatio();
        let outputProfiles = this.getOutputProfiles(resolutionType);
        if (outputProfiles === null || outputProfiles.length === 0) {
            throw new Error('getOutputScaleProfile: no output profiles for resolution ' + resolutionType);
        }
        let profiles: camera.Profile[] = outputProfiles as camera.Profile[];
        let index = -1;
        let distances: number = Number.MAX_VALUE;
        let newProfiles: profileType[] = [];
        for (let i = 0; i < profiles.length; i++) {
            let resolution: camera.Size = profiles[i].size;
            let resolutionScale = resolution.width / resolution.height;
            let temp = Math.abs(resolution.width - currentDisplay.width);
            if (Math.abs(resolutionScale - targetScale) < 0.01 && temp < distances) {
                distances = temp;
                index = i;
            }
            if (profiles[i].format == CameraService.PROFILE_FORMAT_JPEG) {
                newProfiles.push(profiles[i] as profileType);
            }
        }
        let profile: camera.Profile = (index === -1 ? profiles[0]
            : profiles[index]);
        for (let index = 0; index < newProfiles.length; index++) {
            if (newProfiles[index].size.width == profile.size.width && newProfiles[index].size.height == profile.size.height) {
                profile = newProfiles[index] as camera.Profile;
            }
        }
        return profile;
    }
    private getAspectRatio(): number {
        if (this.orientationPreviewOnly && this.requestedPreviewRatio > 0) {
            return this.requestedPreviewRatio;
        }
        switch (this.curMode) {
            case CaptureMode.PHOTO:
            case CaptureMode.PREVIEW_FRAME:
                return CameraPreviewAspectRatio.ASPECT_RATIO_4_3;
            case CaptureMode.VIDEO:
                return CameraPreviewAspectRatio.ASPECT_RATIO_16_9;
            default:
                return CameraPreviewAspectRatio.ASPECT_RATIO_1_1;
                break;
        }
    }
    private setDefaultPreviewRation() {
        if (this.curCameraPosition === CameraPosition.BACK) {
            this.outputRationRange = (this.captureSession as camera.CaptureSession).getZoomRatioRange();
            this.setZoomRatio(this.outputRationRange[0]);
        }
    }
    private async stopPreview() {
        if (this.isSessionStart) {
            this.cameraLifecycleProxy.onPreviewStop();
            await (this.captureSession as camera.CaptureSession).stop();
            this.isSessionStart = false;
        }
    }
    // 扫码解析
    async initPreviewFrame() {
        let mReceiver = image.createImageReceiver((this.previewProfile as camera.Profile).size.width, (this.previewProfile as camera.Profile).size.height, CameraService.IMAGE_RECEIVER_FORMAT, CameraService.IMAGE_RECEIVER_CAPACITY);
        this.mReceiver = mReceiver;
        let mSurfaceId = await mReceiver.getReceivingSurfaceId();
        this.cameraOutput = (this.cameraManager as camera.CameraManager).createPreviewOutput(this.previewProfile as camera.Profile, mSurfaceId);
        (this.captureSession as camera.CaptureSession).addOutput(this.cameraOutput as camera.CameraOutput);
        // 相机扫描
        const version = this.lifecycleVersion;
        let reading: boolean = false;
        let frameReported: boolean = false;
        mReceiver.on('imageArrival', async () => {
            if (reading || version !== this.lifecycleVersion || this.mReceiver !== mReceiver) {
                return;
            }
            reading = true;
            let imageData: image.Image | null = null;
            let frame: ScanLuminanceFrame | null = null;
            let reserved: boolean = false;
            try {
                imageData = await mReceiver.readLatestImage();
                if (version !== this.lifecycleVersion || this.mReceiver !== mReceiver) {
                    return;
                }
                const canDecode = this.isRun && !this.scanningPaused && Date.now() >= this.nextDecodeAt &&
                    version === this.lifecycleVersion && this.mReceiver === mReceiver;
                const needsCapture = this.cameraLifecycleProxy.hasCaptureSuccessListener();
                if (!canDecode && !needsCapture) {
                    return;
                }
                if (canDecode) {
                    this.isRun = false;
                    reserved = true;
                }
                let imageComponent = await imageData.getComponent(CameraService.IMAGE_COMPONENT_TYPE);
                if (!frameReported) {
                    frameReported = true;
                    hilog.info(CameraService.DOMAIN, CameraService.TAG, 'Scan buffer: position=%{public}d format=%{public}d width=%{public}d height=%{public}d row=%{public}d pixel=%{public}d bytes=%{public}d', this.curCameraPosition, this.previewProfile?.format ?? -1, imageData.size.width, imageData.size.height, imageComponent.rowStride, imageComponent.pixelStride, imageComponent.byteBuffer.byteLength);
                }
                if (version !== this.lifecycleVersion || this.mReceiver !== mReceiver) {
                    return;
                }
                if (needsCapture) {
                    this.cameraLifecycleProxy.onCaptureSuccess(this.curMode, imageComponent.byteBuffer);
                }
                if (canDecode) {
                    frame = this.copyCameraLuminance(imageData, imageComponent);
                }
            }
            catch (e) {
                hilog.error(CameraService.DOMAIN, CameraService.TAG, `imageArrival callback error: ${e == null ? 'null' : (e as Error).message ?? e}`);
            }
            finally {
                if (imageData !== null) {
                    try {
                        await imageData.release();
                    }
                    catch (releaseErr) {
                        hilog.warn(CameraService.DOMAIN, CameraService.TAG, `imageData.release failed: ${releaseErr == null ? 'null' : (releaseErr as Error).message ?? releaseErr}`);
                    }
                }
                reading = false;
                if (reserved && frame === null && version === this.lifecycleVersion) {
                    this.isRun = true;
                }
            }
            if (frame === null || version !== this.lifecycleVersion || this.mReceiver !== mReceiver) {
                return;
            }
            const result = await this.decodeFrame(frame, version);
            if (result !== undefined && !this.scanningPaused && version === this.lifecycleVersion && this.mReceiver === mReceiver) {
                MyStorage.instance().qrCodeParseResult = result;
                this.cameraLifecycleProxy.onScanResult(result);
            }
        });
    }
    // 相机扫码解析函数
    private static readonly DECODE_MAX_WIDTH: number = 800;
    private copyCameraLuminance(imageData: image.Image, component: image.Component): ScanLuminanceFrame {
        // ImageReceiver's JPEG component exposes the raw preview buffer; its layout
        // is determined by the camera output profile, not by the component enum name.
        const format = this.previewProfile?.format;
        const bytesPerPixel = format === camera.CameraFormat.CAMERA_FORMAT_RGBA_8888 ? 4 : 1;
        if (format !== undefined && format !== camera.CameraFormat.CAMERA_FORMAT_RGBA_8888 &&
            format !== camera.CameraFormat.CAMERA_FORMAT_YUV_420_SP) {
            throw new Error(`Unsupported scanner preview format: ${format}`);
        }
        return copyScanLuminance(new Uint8ClampedArray(component.byteBuffer), imageData.size.width, imageData.size.height, component.rowStride > 0 ? component.rowStride : imageData.size.width * bytesPerPixel, this.scanPreviewEnabled ? this.scanRegion : undefined, bytesPerPixel);
    }
    async decode(imageData: image.Image, imageComponent: image.Component): Promise<string | undefined | void> {
        try {
            const frame = this.copyCameraLuminance(imageData, imageComponent);
            return await this.decodeFrame(frame, this.lifecycleVersion);
        }
        catch (error) {
            hilog.warn(CameraService.DOMAIN, CameraService.TAG, `decode failed: ${(error as Error).message}`);
            return undefined;
        }
    }
    private async decodeFrame(frame: ScanLuminanceFrame, version: number): Promise<string | undefined> {
        const started = Date.now();
        let succeeded = false;
        try {
            const task = new taskpool.Task(decodeFromYUV, frame.pixels, frame.width, frame.height, frame.width, this.scanFormats);
            task.setTransferList([frame.pixels.buffer]);
            let text = await taskpool.execute(task) as string;
            if (version !== this.lifecycleVersion) {
                return;
            }
            succeeded = true;
            return text;
        }
        catch (e) {
            // No QR in the current region is normal; keep the next camera frame flowing.
            return undefined;
        }
        finally {
            if (version === this.lifecycleVersion) {
                const recovery = this.orientationPreviewOnly ? CameraService.DECODE_RECOVERY_MS : (succeeded ? 0 : 100);
                this.nextDecodeAt = Math.max(started + this.decodeIntervalMs, Date.now() + recovery);
                this.isRun = true;
            }
        }
    }
    /**
     * 解析图片条码信息，支持全格式解码
     *
     * @param imageSrc 图片uri路径
     * @param callBack 图片数据回调
     * @returns Promise<void>
     */
    async parseImageQRCode(imageSrc: string, callBack: Function): Promise<void> {
        if (imageSrc === null || imageSrc === undefined || imageSrc.length === 0) {
            hilog.error(CameraService.DOMAIN, CameraService.TAG, 'parseImageQRCode: imageSrc is empty');
            callBack(undefined);
            return;
        }
        if (typeof callBack !== 'function') {
            hilog.error(CameraService.DOMAIN, CameraService.TAG, 'parseImageQRCode: callBack is not a function');
            return;
        }
        await this.getImageSource(imageSrc, async (imageSource: ImageAttribute) => {
            if (imageSource === undefined) {
                callBack(undefined);
                return;
            }
            // 相册图片的宽高
            let width = imageSource.width;
            let height = imageSource.height;
            if (width > CameraService.DECODE_MAX_WIDTH) {
                const scaleRatio = CameraService.DECODE_MAX_WIDTH / width;
                await imageSource.pixelMap.scale(scaleRatio, scaleRatio);
                const scaledInfo = await imageSource.pixelMap.getImageInfo();
                width = scaledInfo.size.width;
                height = scaledInfo.size.height;
            }
            let num = imageSource.pixelMap.getPixelBytesNumber();
            let arrayBuffer: ArrayBuffer = new ArrayBuffer(num);
            // 相册图片的arrayBuffer
            await imageSource.pixelMap.readPixelsToBuffer(arrayBuffer);
            const int32Array = new Int32Array(arrayBuffer);
            const task = new taskpool.Task(decodeFromPixels, int32Array, width, height, []);
            let decodeResultAttribute: DecodeResultAttribute;
            try {
                // 解析二维码
                let decodeText = await taskpool.execute(task) as string;
                decodeResultAttribute = {
                    isSucess: true, decodeResult: decodeText
                };
            }
            catch (err) {
                let error = `The error is ${err}`;
                decodeResultAttribute = {
                    isSucess: false, decodeResult: error
                };
            }
            callBack(decodeResultAttribute);
        });
    }
    /**
     * 获取图片的属性
     *
     * @param imageSrc 图片uri路径
     * @param callBack 图片资源数据回调函数
     * @returns Promise<void>
     */
    async getImageSource(imageSrc: string, callBack: Function): Promise<void> {
        if (typeof callBack !== 'function') {
            hilog.error(CameraService.DOMAIN, CameraService.TAG, 'getImageSource: callBack is not a function');
            return;
        }
        let fetchResult: photoAccessHelper.FetchResult<photoAccessHelper.PhotoAsset> | null = null;
        try {
            let context = AppStorage.get<common.UIAbilityContext>('context');
            let media = photoAccessHelper.getPhotoAccessHelper(context);
            let predicates: dataSharePredicates.DataSharePredicates = new dataSharePredicates.DataSharePredicates();
            predicates.equalTo(photoAccessHelper.PhotoKeys.URI, imageSrc);
            let fetchOptions: photoAccessHelper.FetchOptions = {
                fetchColumns: [],
                predicates: predicates
            };
            fetchResult = await media.getAssets(fetchOptions);
            let photoAsset: photoAccessHelper.PhotoAsset = await fetchResult.getFirstObject();
            let requestOptions: photoAccessHelper.RequestOptions = {
                deliveryMode: photoAccessHelper.DeliveryMode.FAST_MODE
            };
            await photoAccessHelper.MediaAssetManager.requestImage(context, photoAsset, requestOptions, {
                async onDataPrepared(data: image.ImageSource) {
                    if (data === undefined || data === null) {
                        callBack(undefined);
                        return;
                    }
                    let pixelMap: image.PixelMap | null = null;
                    try {
                        pixelMap = await data.createPixelMap();
                        let imageInfo = await data.getImageInfo(0);
                        let imageAttribute: ImageAttribute = {
                            width: imageInfo.size.width, height: imageInfo.size.height, pixelMap: pixelMap
                        };
                        // Await caller's callback so we know when pixelMap is no longer needed
                        await callBack(imageAttribute);
                    }
                    catch (e) {
                        hilog.error(CameraService.DOMAIN, CameraService.TAG, `getImageSource onDataPrepared failed: ${e == null ? 'null' : (e as Error).message ?? e}`);
                        callBack(undefined);
                    }
                    finally {
                        // Release PixelMap and ImageSource after callback chain completes.
                        if (pixelMap !== null) {
                            try {
                                pixelMap.release();
                            }
                            catch (releaseErr) {
                                hilog.warn(CameraService.DOMAIN, CameraService.TAG, `pixelMap.release failed: ${releaseErr == null ? 'null' : (releaseErr as Error).message ?? releaseErr}`);
                            }
                        }
                        try {
                            data.release();
                        }
                        catch (releaseErr) {
                            hilog.warn(CameraService.DOMAIN, CameraService.TAG, `data.release failed: ${releaseErr == null ? 'null' : (releaseErr as Error).message ?? releaseErr}`);
                        }
                    }
                }
            });
        }
        catch (e) {
            hilog.error(CameraService.DOMAIN, CameraService.TAG, `getImageSource failed: ${e == null ? 'null' : (e as Error).message ?? e}`);
            callBack(undefined);
        }
        finally {
            if (fetchResult !== null) {
                try {
                    fetchResult.close();
                }
                catch (closeErr) {
                    hilog.warn(CameraService.DOMAIN, CameraService.TAG, `fetchResult.close failed: ${closeErr == null ? 'null' : (closeErr as Error).message ?? closeErr}`);
                }
            }
        }
    }
    /**
     * 开始拍照 capture。
     */
    public async startCapture() {
        if (this.isSessionStart && !this.isCapturing()) {
            this.isSessionCapture = true;
        }
    }
    /**
     * 停止拍照 capture。
     */
    public async stopCapture() {
        if (this.isCapturing()) {
            this.isSessionCapture = false;
            this.cameraLifecycleProxy.onCaptureStop(this.curMode);
        }
    }
    /**
     * 切换前后摄像头。
     */
    public async switchCamera() {
        let targetPosition = (this.curCameraPosition === CameraPosition.FRONT)
            ? CameraPosition.BACK
            : CameraPosition.FRONT;
        this.configureCamera(targetPosition).catch((e: Error) => {
            hilog.error(CameraService.DOMAIN, CameraService.TAG, `switchCamera: configureCamera failed: ${e == null ? 'null' : e.message ?? e}`);
        });
    }
    /**
     * 配置相机并启动预览。
     * @param cameraPosition 目标相机位置
     */
    public async configureCamera(cameraPosition: CameraPosition) {
        const request = ++this.configurationRequest;
        const generation = this.lifecycleVersion;
        return this.enqueueOperation(async (): Promise<void> => {
            if (request !== this.configurationRequest || generation !== this.lifecycleVersion) {
                return;
            }
            // Do not cancel the initialization this request depends on.
            const version = ++this.lifecycleVersion;
            await this.configureCameraInternal(cameraPosition, version);
        });
    }
    private async configureCameraInternal(cameraPosition: CameraPosition, version: number) {
        if (this.isDestroyed || version !== this.lifecycleVersion) {
            return;
        }
        try {
            this.camerasInfo = (this.cameraManager as camera.CameraManager).getSupportedCameras();
            let targetCameraIndex = this.camerasInfo.findIndex((checkCamera) => {
                return checkCamera.cameraPosition.valueOf() === cameraPosition.valueOf();
            });
            // On the cover display the requested position may no longer be exposed.
            if (targetCameraIndex < 0 && this.orientationPreviewOnly && this.camerasInfo.length > 0) {
                targetCameraIndex = 0;
            }
            if (targetCameraIndex >= 0) {
                let cameraDevice = (this.camerasInfo as Array<camera.CameraDevice>)[targetCameraIndex];
                this.curCameraPosition = cameraDevice.cameraPosition.valueOf() as CameraPosition;
                this.activeCameraLabel = cameraDevice.cameraPosition === camera.CameraPosition.CAMERA_POSITION_FRONT ?
                    '前置' : cameraDevice.cameraPosition === camera.CameraPosition.CAMERA_POSITION_BACK ? '后置' :
                    `可用镜头(${cameraDevice.cameraPosition})`;
                await this.stopCapture();
                await this.stopPreview();
                if (version !== this.lifecycleVersion) {
                    return;
                }
                this.outputCapability = (this.cameraManager as camera.CameraManager).getSupportedOutputCapability(cameraDevice);
                await this.setDefaultPreviewResolution();
                if (version !== this.lifecycleVersion) {
                    return;
                }
                await this.buildCameraIO(cameraDevice);
                if (version !== this.lifecycleVersion) {
                    return;
                }
                await this.startPreview(version);
            }
            else {
                hilog.warn(CameraService.DOMAIN, CameraService.TAG, `Requested camera is unavailable: ${cameraPosition}`);
                if (this.orientationPreviewOnly) {
                    throw new Error('Requested camera is unavailable');
                }
            }
        }
        catch (e) {
            let errMsg = e == null ? 'null' : (e as Error).message ?? String(e);
            hilog.error(CameraService.DOMAIN, CameraService.TAG, `configureCamera failed: ${errMsg}`);
            await this.releaseResources();
            throw new Error(`CameraService.configureCamera failed: ${errMsg}`);
        }
    }
    /**
     * 获取指定分辨率的输出 Profile 列表。
     * @param resolution 分辨率类型
     * @returns Profile 数组
     */
    public getOutputProfiles(resolution: CameraResolutionType): camera.Profile[] | null {
        switch (resolution) {
            case CameraResolutionType.PREVIEW:
                return (this.outputCapability as camera.CameraOutputCapability).previewProfiles;
            default:
                return null;
        }
    }
    /**
     * 获取指定分辨率的当前输出 Profile。
     * @param resolution 分辨率类型
     * @returns 当前 Profile
     */
    public getOutputProfile(resolution: CameraResolutionType): camera.Profile | null {
        switch (resolution) {
            case CameraResolutionType.PREVIEW:
                return (this.previewProfile as camera.Profile);
            default:
                return null;
        }
    }
    /**
     * 设置缩放比例。
     * @param zoomRatio 目标缩放比例
     * @returns 实际生效的缩放比例
     */
    public async setZoomRatio(zoomRatio: number): Promise<number> {
        if (this.curCameraPosition === CameraPosition.FRONT) {
            return this.outputRation;
        }
        if (this.outputRationRange != null && this.captureSession !== null) {
            try {
                let ratioMin = this.outputRationRange[0];
                let ratioMax = this.outputRationRange[1];
                let ratio = Number(Math.max(ratioMin, Math.min(ratioMax, zoomRatio)).toFixed(1));
                (this.captureSession as camera.CaptureSession).setZoomRatio(ratio);
                this.outputRation = ratio;
                this.cameraLifecycleProxy.onRatioChanged(this.outputRation, this.outputRationRange);
            }
            catch (e) {
                hilog.error(CameraService.DOMAIN, CameraService.TAG, `setZoomRatio failed: ${e == null ? 'null' : (e as Error).message ?? e}`);
            }
        }
        return this.outputRation;
    }
    /**
     * 获取缩放比例范围。
     * @returns 缩放比例数组
     */
    public getZoomRatioRange(): Array<number> {
        return this.outputRationRange;
    }
    /**
     * 是否正在拍照。
     * @returns 是否在拍照
     */
    public isCapturing() {
        return this.isSessionCapture;
    }
    /**
     * 获取当前拍摄模式。
     * @returns 当前拍摄模式
     */
    public getCaptureMode(): CaptureMode {
        return this.curMode;
    }
    /**
     * 注册生命周期监听器。
     * @param listener 生命周期回调接口
     */
    public addLifecycleListener(listener: CameraLifecycle) {
        if (listener === null || listener === undefined) {
            return;
        }
        this.cameraLifecycleProxy.addListener(listener);
    }
    /**
     * 移除生命周期监听器。
     * @param listener 生命周期回调接口
     */
    public removeLifecycleListener(listener: CameraLifecycle) {
        if (listener === null || listener === undefined) {
            return;
        }
        this.cameraLifecycleProxy.removeListener(listener);
    }
    // Release session-level resources (preview/camera outputs, captureSession, mReceiver)
    // Used by buildCameraIO before rebuilding and by release()
    private async releaseSessionResources() {
        if (this.runtimeErrorTimer !== -1) {
            clearTimeout(this.runtimeErrorTimer);
            this.runtimeErrorTimer = -1;
        }
        this.runtimeErrorCleanups.forEach((unsubscribe) => {
            try {
                unsubscribe();
            }
            catch (error) {
                hilog.warn(CameraService.DOMAIN, CameraService.TAG, `Remove camera error listener: ${(error as Error).message}`);
            }
        });
        this.runtimeErrorCleanups = [];
        if (this.captureSession !== null) {
            if (this.isSessionStart) {
                try {
                    await this.captureSession.stop();
                }
                catch (e) {
                    hilog.warn(CameraService.DOMAIN, CameraService.TAG, `releaseSessionResources: captureSession.stop failed: ${e == null ? 'null' : (e as Error).message ?? e}`);
                }
            }
            try {
                await (this.captureSession as camera.CaptureSession).release();
            }
            catch (e) {
                hilog.warn(CameraService.DOMAIN, CameraService.TAG, `releaseSessionResources: captureSession.release failed: ${e == null ? 'null' : (e as Error).message ?? e}`);
            }
            this.isSessionStart = false;
        }
        if (this.previewOutput !== null) {
            try {
                await (this.previewOutput as camera.PreviewOutput).release();
            }
            catch (e) {
                hilog.warn(CameraService.DOMAIN, CameraService.TAG, `releaseSessionResources: previewOutput.release failed: ${e == null ? 'null' : (e as Error).message ?? e}`);
            }
            this.previewOutput = null;
        }
        if (this.cameraOutput !== null) {
            try {
                await (this.cameraOutput as camera.CameraOutput).release();
            }
            catch (e) {
                hilog.warn(CameraService.DOMAIN, CameraService.TAG, `releaseSessionResources: cameraOutput.release failed: ${e == null ? 'null' : (e as Error).message ?? e}`);
            }
            this.cameraOutput = null;
        }
        if (this.mReceiver !== null) {
            try {
                (this.mReceiver as ImageReceiverEvents).off?.('imageArrival');
            }
            catch (e) {
                hilog.warn(CameraService.DOMAIN, CameraService.TAG, `releaseSessionResources: imageArrival off failed: ${e == null ? 'null' : (e as Error).message ?? e}`);
            }
            try {
                await this.mReceiver.release();
            }
            catch (e) {
                hilog.warn(CameraService.DOMAIN, CameraService.TAG, `releaseSessionResources: mReceiver.release failed: ${e == null ? 'null' : (e as Error).message ?? e}`);
            }
            this.mReceiver = null;
        }
        this.captureSession = null;
    }
    /**
     * 释放相机会话和所有系统资源（cameraInput、previewOutput、cameraOutput、ImageReceiver、captureSession）。
     */
    async release() {
        ++this.lifecycleVersion;
        return this.enqueueOperation((): Promise<void> => this.releaseResources());
    }
    private async releaseResources() {
        await this.stopCapture();
        await this.releaseSessionResources();
        this.isSessionCapture = false;
        // Release cameraInput
        if (this.cameraInput !== null) {
            try {
                await (this.cameraInput as camera.CameraInput).close();
            }
            catch (e) {
                hilog.warn(CameraService.DOMAIN, CameraService.TAG, `release: cameraInput.close failed: ${e == null ? 'null' : (e as Error).message ?? e}`);
            }
            this.cameraInput = null;
        }
        this.nextDecodeAt = 0;
        // Reset state and null out large references
        this.isRun = true;
        this.captureSession = null;
        this.cameraManager = null;
        this.camerasInfo = null;
        this.outputCapability = null;
        this.previewProfile = null;
        this.outputRationRange = [];
        this.outputRation = 0;
        this.globalDisplay = null;
    }
    /**
     * 销毁相机服务，释放所有资源并清理监听器。幂等，重复调用安全。
     */
    destroy(): Promise<void> {
        if (this.isDestroyed) {
            hilog.warn(CameraService.DOMAIN, CameraService.TAG, 'destroy called twice, skipping');
            return this.destroyTask;
        }
        this.isDestroyed = true;
        ++this.lifecycleVersion;
        // Detach the old listener set before a new page can register its listeners.
        let oldProxy = this.cameraLifecycleProxy;
        this.cameraLifecycleProxy = new CameraLifecycleProxy();
        this.destroyTask = this.enqueueOperation(async () => {
            try {
                await this.releaseResources();
            }
            finally {
                oldProxy.onDestroy();
                oldProxy.removeAllListener();
            }
        });
        // A replacement singleton must wait for this instance's native resources.
        CameraService.teardownTask = this.operationQueue;
        if (CameraService.instance === this) {
            CameraService.instance = null;
        }
        return this.destroyTask;
    }
}
