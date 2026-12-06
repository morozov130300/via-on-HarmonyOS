if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import camera from "@ohos:multimedia.camera";
import image from "@ohos:multimedia.image";
import { BarcodeFormat, decodeFromYUV } from "@normalized:N&&&@ohos/zxing/index&2.1.6";
import abilityAccessCtrl from "@ohos:abilityAccessCtrl";
import type common from "@ohos:app.ability.common";
import type { Permissions } from "@ohos:abilityAccessCtrl";
import type { BusinessError } from "@ohos:base";
import taskpool from "@ohos:taskpool";
// OpenHarmony 设备专用扫码器（无 ScanKit 时兜底）：
// Camera Kit 预览流经 ImageReceiver 直取 Y 平面 → 紧凑灰度缓冲 → @ohos/zxing 纯 ArkTS 解码。
//
// 解码核 @ohos/zxing 是 ZXing 的 ArkTS 移植版（纯 TS，无 native so）。相机预览的 Y 平面本身
// 就是灰度图，RGBLuminanceSource 单通道构造器直接吃它，省掉 Y→RGBA 的 4 倍内存与转换。
//
// 解码在 taskpool 里跑：HybridBinarizer + 检测是纯计算，放主线程会卡住取景与手势。
// 只扫二维码；formatKeys 跨线程只能传 number[]
const QR_FORMATS: number[] = [BarcodeFormat.QR_CODE as number];
// 中心裁切区域（软件变焦用）
interface ScanRegion {
    left: number;
    top: number;
    width: number;
    height: number;
}
// 紧凑灰度帧：宽度已压紧到无行尾填充，可直接交给解码器
interface CopyResult {
    pixels: Uint8ClampedArray;
    width: number;
    height: number;
}
export class OpenHarmonyQrScanner extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.initParam("context", (params && "context" in params) ? params.context : undefined);
        this.onResult = "onResult" in params ? params.onResult : (_value: string): void => { };
        this.onClose = "onClose" in params ? params.onClose : (): void => { };
        this.surfaceId = '';
        this.status = '正在准备相机';
        this.zoomRatio = 1;
        this.xController = new XComponentController();
        this.imageReceiver = undefined;
        this.cameraInput = undefined;
        this.previewOutput = undefined;
        this.frameOutput = undefined;
        this.session = undefined;
        this.stopped = false;
        this.cameraStarting = false;
        this.reading = false;
        this.lastDecodeAt = 0;
        this.permissionGranted = false;
        this.zoomRange = [1, 1];
        this.systemZoom = false;
        this.gestureBaseZoom = 1;
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.resetParam("context", (params && "context" in params) ? params.context : undefined);
        this.onResult = "onResult" in params ? params.onResult : (_value: string): void => { };
        this.onClose = "onClose" in params ? params.onClose : (): void => { };
        this.surfaceId = '';
        this.status = '正在准备相机';
        this.zoomRatio = 1;
    }
    @Param
    readonly context: common.UIAbilityContext;
    @Event
    onResult: (value: string) => void;
    @Event
    onClose: () => void;
    @Local
    private surfaceId: string;
    @Local
    private status: string;
    @Local
    private zoomRatio: number;
    private xController: XComponentController;
    private imageReceiver: image.ImageReceiver | undefined;
    private cameraInput: camera.CameraInput | undefined;
    private previewOutput: camera.PreviewOutput | undefined;
    private frameOutput: camera.PreviewOutput | undefined;
    private session: camera.CaptureSession | undefined;
    private stopped: boolean;
    private cameraStarting: boolean;
    private reading: boolean;
    private lastDecodeAt: number;
    private permissionGranted: boolean;
    private zoomRange: number[];
    private systemZoom: boolean;
    private gestureBaseZoom: number;
    aboutToAppear(): void {
        this.requestCameraPermission();
    }
    aboutToDisappear(): void {
        this.stopCamera();
    }
    private async requestCameraPermission(): Promise<void> {
        try {
            const manager = abilityAccessCtrl.createAtManager();
            const result = await manager.requestPermissionsFromUser(this.context, ['ohos.permission.CAMERA' as Permissions]);
            if (result.authResults.length === 0 || result.authResults[0] !== 0) {
                this.status = '未获得相机权限';
                return;
            }
            this.permissionGranted = true;
            this.status = '将二维码放入取景范围';
            if (this.surfaceId !== '') {
                await this.startCamera();
            }
        }
        catch (error) {
            const businessError = error as BusinessError;
            this.status = `相机权限失败 (${businessError.code})`;
        }
    }
    private async startCamera(): Promise<void> {
        if (this.stopped || this.cameraStarting || !this.permissionGranted || this.surfaceId === '') {
            return;
        }
        this.cameraStarting = true;
        let stage: string = '获取相机服务';
        try {
            const manager = camera.getCameraManager(this.context);
            stage = '枚举摄像头';
            const cameras = manager.getSupportedCameras();
            console.info(`OpenHarmony camera devices: ${cameras.length}`);
            if (cameras.length === 0) {
                this.status = '设备没有可用摄像头';
                return;
            }
            let selected = cameras[0];
            for (let i = 0; i < cameras.length; i++) {
                if (cameras[i].cameraPosition === camera.CameraPosition.CAMERA_POSITION_BACK) {
                    selected = cameras[i];
                    break;
                }
            }
            stage = '查询相机输出能力';
            const capabilities = manager.getSupportedOutputCapability(selected);
            if (capabilities.previewProfiles.length === 0) {
                this.status = '摄像头不支持扫码预览';
                return;
            }
            const preview = this.pickPreviewProfile(capabilities.previewProfiles);
            stage = '创建取帧接收器';
            // 接收器尺寸与预览档位一致（2000=JPEG 组件槽位，底层透传预览原始缓冲）
            this.imageReceiver = image.createImageReceiver(preview.size.width, preview.size.height, 2000, 8);
            this.imageReceiver.on('imageArrival', (): void => {
                this.onFrameArrival();
            });
            stage = '创建摄像头输入';
            this.cameraInput = manager.createCameraInput(selected);
            stage = '创建预览输出';
            this.previewOutput = manager.createPreviewOutput(preview, this.surfaceId);
            this.xController.setXComponentSurfaceSize({
                surfaceWidth: preview.size.width,
                surfaceHeight: preview.size.height
            });
            stage = '创建取帧输出';
            const receiverSurfaceId = await this.imageReceiver.getReceivingSurfaceId();
            this.frameOutput = manager.createPreviewOutput(preview, receiverSurfaceId);
            stage = '打开摄像头';
            await this.cameraInput.open();
            stage = '创建相机会话';
            this.session = manager.createCaptureSession();
            stage = '配置相机会话';
            this.session.beginConfig();
            this.session.addInput(this.cameraInput);
            this.session.addOutput(this.previewOutput);
            this.session.addOutput(this.frameOutput);
            stage = '提交相机配置';
            await this.session.commitConfig();
            stage = '启动相机预览';
            await this.session.start();
            // 连续自动对焦：对焦拉胯会让识别整段拖慢，支持就开
            try {
                this.session.setFocusMode(camera.FocusMode.FOCUS_MODE_CONTINUOUS_AUTO);
            }
            catch (_error) {
            }
            // 变焦范围（会话级）：硬件支持则走相机变焦，否则解码/显示层软件变焦兜底
            try {
                this.zoomRange = this.session.getZoomRatioRange();
                this.session.setZoomRatio(1);
            }
            catch (_error) {
                this.zoomRange = [1, 1];
            }
            this.systemZoom = this.zoomRange.length >= 2 && this.zoomRange[1] > this.zoomRange[0];
            this.cameraStarting = false;
        }
        catch (error) {
            const businessError = error as BusinessError;
            this.status = `${stage}失败 (${businessError.code})`;
            console.error(`OpenHarmony camera stage ${stage} failed: ${businessError.code}`);
            await this.releaseCamera();
            this.cameraStarting = false;
        }
    }
    // 预览档位选择：最接近 1280×720（16:9）的一档，取景满幅、解码量适中
    private pickPreviewProfile(profiles: camera.Profile[]): camera.Profile {
        let best = profiles[0];
        let bestGap = Number.MAX_VALUE;
        for (let i = 0; i < profiles.length; i++) {
            const w = profiles[i].size.width;
            const h = profiles[i].size.height;
            const gap = Math.abs(w * 9 - h * 16) + Math.abs(w - 1280);
            if (gap < bestGap) {
                bestGap = gap;
                best = profiles[i];
            }
        }
        return best;
    }
    // 双指捏合缩放：硬件变焦优先；不支持时软件变焦（视觉放大 + 解码 ROI 裁剪）
    private applyZoom(scale: number): void {
        const max = this.systemZoom ? this.zoomRange[1] : 5;
        const ratio = Math.min(max, Math.max(1, this.gestureBaseZoom * scale));
        if (this.systemZoom && this.session !== undefined) {
            try {
                this.session.setZoomRatio(ratio);
            }
            catch (_error) {
            }
        }
        this.zoomRatio = Math.round(ratio * 10) / 10;
    }
    // 软件变焦：只裁中心区域投给解码器，省掉每帧一次全图二值化
    private centerRegion(width: number, height: number): ScanRegion {
        const cw = Math.floor(width / this.zoomRatio);
        const ch = Math.floor(height / this.zoomRatio);
        const region: ScanRegion = {
            left: Math.floor((width - cw) / 2),
            top: Math.floor((height - ch) / 2),
            width: cw,
            height: ch
        };
        return region;
    }
    // Y 平面 → 紧凑灰度缓冲：stride 有行尾填充时压紧，可选裁中心 ROI。
    // 相机 Y 平面本身就是灰度图，直接喂 RGBLuminanceSource 的单通道构造器，零色彩转换。
    private copyLuminance(yuv: Uint8ClampedArray, width: number, height: number, stride: number, region: ScanRegion | undefined): CopyResult {
        const cropWidth = region === undefined ? width : region.width;
        const cropHeight = region === undefined ? height : region.height;
        const left = region === undefined ? 0 : region.left;
        const top = region === undefined ? 0 : region.top;
        const pixels = new Uint8ClampedArray(cropWidth * cropHeight);
        for (let row = 0; row < cropHeight; row++) {
            const from = (top + row) * stride + left;
            pixels.set(yuv.subarray(from, from + cropWidth), row * cropWidth);
        }
        const result: CopyResult = { pixels: pixels, width: cropWidth, height: cropHeight };
        return result;
    }
    // 排空最新帧：节流/解码占用时不读帧会让接收队列积满、预览流帧率崩塌
    private async drainFrame(): Promise<void> {
        try {
            const img = await this.imageReceiver?.readLatestImage();
            try {
                await img?.release();
            }
            catch (_error) {
            }
        }
        catch (_error) {
        }
    }
    // 帧到达即读最新帧投递 taskpool 解码；reading 防重入，节流控制解码频率
    private async onFrameArrival(): Promise<void> {
        if (this.stopped || this.imageReceiver === undefined) {
            return;
        }
        if (this.reading) {
            await this.drainFrame();
            return;
        }
        this.reading = true;
        let captured: image.Image | undefined = undefined;
        try {
            const now = Date.now();
            if (now - this.lastDecodeAt < 50) {
                await this.drainFrame();
                return;
            }
            this.lastDecodeAt = now;
            captured = await this.imageReceiver.readLatestImage();
            if (this.stopped || captured === undefined) {
                return;
            }
            const component = await captured.getComponent(image.ComponentType.JPEG);
            const width = captured.size.width;
            const height = captured.size.height;
            const stride = component.rowStride > 0 ? component.rowStride : width;
            const yuv = new Uint8ClampedArray(component.byteBuffer);
            await captured.release();
            captured = undefined;
            if (this.stopped) {
                return;
            }
            const region = !this.systemZoom && this.zoomRatio > 1 ? this.centerRegion(width, height) : undefined;
            const frame = this.copyLuminance(yuv, width, height, stride, region);
            const startedAt = Date.now();
            const text = await this.decodeLuminance(frame);
            console.info(`OH scan decode ${Date.now() - startedAt}ms plane=${width}x${height} ` +
                `roi=${region === undefined ? 'full' : 'center'} hit=${text !== ''}`);
            if (!this.stopped && text !== '') {
                this.stopCamera();
                this.onResult(text);
            }
        }
        catch (error) {
            // 无码帧属正常轮询；相机异常已在 startCamera 上报
            const businessError = error as BusinessError;
            if (businessError.code !== undefined) {
                console.error(`OH scan frame failed: ${businessError.code} ${businessError.message ?? ''}`);
            }
        }
        finally {
            if (captured !== undefined) {
                try {
                    await captured.release();
                }
                catch (_error) {
                }
            }
            this.reading = false;
        }
    }
    // taskpool 解码：纯 ArkTS 检测 + 二值化，扔到并发线程，主线程只管取景与手势
    private async decodeLuminance(frame: CopyResult): Promise<string> {
        const task = new taskpool.Task(decodeFromYUV, frame.pixels, frame.width, frame.height, frame.width, QR_FORMATS);
        task.setTransferList([frame.pixels.buffer]);
        try {
            const text = await taskpool.execute(task) as string;
            return text === undefined || text === null ? '' : text;
        }
        catch (_error) {
            // 无码帧是常态，不当作错误上报
            return '';
        }
    }
    private async releaseCamera(): Promise<void> {
        try {
            await this.session?.stop();
        }
        catch (_error) {
        }
        try {
            await this.session?.release();
        }
        catch (_error) {
        }
        try {
            await this.frameOutput?.release();
        }
        catch (_error) {
        }
        try {
            await this.previewOutput?.release();
        }
        catch (_error) {
        }
        try {
            await this.cameraInput?.close();
        }
        catch (_error) {
        }
        try {
            await this.imageReceiver?.release();
        }
        catch (_error) {
        }
        this.session = undefined;
        this.frameOutput = undefined;
        this.previewOutput = undefined;
        this.cameraInput = undefined;
        this.imageReceiver = undefined;
    }
    private async stopCamera(): Promise<void> {
        if (this.stopped) {
            return;
        }
        this.stopped = true;
        this.permissionGranted = false;
        await this.releaseCamera();
    }
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Stack.create();
            Stack.width('100%');
            Stack.height('100%');
            globalThis.Gesture.create(GesturePriority.Low);
            PinchGesture.create({ fingers: 2 });
            PinchGesture.onActionStart((event: GestureEvent): void => {
                this.gestureBaseZoom = this.zoomRatio;
            });
            PinchGesture.onActionUpdate((event: GestureEvent): void => {
                this.applyZoom(event.scale);
            });
            PinchGesture.pop();
            globalThis.Gesture.pop();
        }, Stack);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            XComponent.create({ id: 'uia_oh_qr_camera', type: XComponentType.SURFACE, controller: this.xController }, "cn.edu.whut.uia/entry");
            XComponent.width('100%');
            XComponent.height('100%');
            XComponent.onLoad((): void => {
                this.surfaceId = this.xController.getXComponentSurfaceId();
                this.xController.setXComponentSurfaceSize({
                    surfaceWidth: 1280,
                    surfaceHeight: 720
                });
                if (this.permissionGranted) {
                    this.startCamera();
                }
            });
            XComponent.scale({
                x: this.systemZoom ? 1 : this.zoomRatio,
                y: this.systemZoom ? 1 : this.zoomRatio,
                centerX: '50%',
                centerY: '50%'
            });
        }, XComponent);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create({ space: 16 });
            Column.width('100%');
            Column.height('100%');
            Column.justifyContent(FlexAlign.SpaceBetween);
            Column.padding({ top: 48, bottom: 48 });
            Column.backgroundColor(Color.Transparent);
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create('扫描二维码');
            Text.fontSize(20);
            Text.fontWeight(FontWeight.Medium);
            Text.fontColor(Color.White);
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(this.zoomRatio > 1 ? `${this.status} ×${this.zoomRatio}` : this.status);
            Text.fontSize(14);
            Text.fontColor(Color.White);
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Button.createWithLabel('取消');
            Button.onClick((): void => this.onClose());
        }, Button);
        Button.pop();
        Column.pop();
        Stack.pop();
    }
    public updateStateVars(params) {
        if (params === undefined) {
            return;
        }
        if ("context" in params) {
            this.updateParam("context", params.context);
        }
    }
    rerender() {
        this.updateDirtyElements();
    }
}
