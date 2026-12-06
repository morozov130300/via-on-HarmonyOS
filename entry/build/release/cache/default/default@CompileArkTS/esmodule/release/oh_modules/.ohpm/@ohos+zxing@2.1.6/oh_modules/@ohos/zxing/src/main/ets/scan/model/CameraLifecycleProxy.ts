import { ListenerManager } from "@normalized:N&&&@ohos/zxing/src/main/ets/scan/model/ListenerManger&2.1.6";
import type { CaptureMode, CameraPosition } from '../constants/CameraConstants';
import type CameraLifecycle from './CameraLifecycle';
import type camera from "@ohos:multimedia.camera";
import hilog from "@ohos:hilog";
export default class CameraLifecycleProxy extends ListenerManager<CameraLifecycle> {
    public onCameraError(code: number, message: string): void {
        this.listeners.forEach((listener) => {
            try {
                listener.onCameraError?.(code, message);
            }
            catch (error) {
                hilog.warn(0x0001, 'CameraLifecycleProxy', `Camera error listener failed: ${(error as Error).message}`);
            }
        });
    }
    public hasCaptureSuccessListener(): boolean {
        return this.listeners.some((listener) => listener.onCaptureSuccess !== undefined);
    }
    public onScanResult(text: string): void {
        this.listeners.forEach((listener) => {
            try {
                listener.onScanResult?.(text);
            }
            catch (error) {
                hilog.warn(0x0001, 'CameraLifecycleProxy', `onScanResult listener failed: ${(error as Error).message}`);
            }
        });
    }
    public onRatioChanged(outputRation: number, outputRations: number[]): void {
        this.listeners.forEach((lifecycle) => {
            try {
                lifecycle.onRatioChanged?.(outputRation, outputRations);
            }
            catch (error) {
                this.logListenerError('onRatioChanged', error as Error);
            }
        });
    }
    public onCameraConfigure(captureMode: CaptureMode, cameraPosition: CameraPosition, outputResolution: camera.Size, outputResolutions: camera.Profile[]): void {
        this.listeners.forEach((lifecycle) => {
            try {
                lifecycle.onCameraConfigure?.(captureMode, cameraPosition, outputResolution, outputResolutions);
            }
            catch (error) {
                this.logListenerError('onCameraConfigure', error as Error);
            }
        });
    }
    onPreviewStart(mode: CaptureMode): void {
        this.listeners.forEach((lifecycle) => {
            try {
                lifecycle.onPreviewStart?.(mode);
            }
            catch (error) {
                this.logListenerError('onPreviewStart', error as Error);
            }
        });
    }
    onPreviewStop(): void {
        this.listeners.forEach((lifecycle) => {
            try {
                lifecycle.onPreviewStop?.();
            }
            catch (error) {
                this.logListenerError('onPreviewStop', error as Error);
            }
        });
    }
    onCaptureStart(mode: CaptureMode): void {
        this.listeners.forEach((lifecycle) => {
            try {
                lifecycle.onCaptureStart?.(mode);
            }
            catch (error) {
                this.logListenerError('onCaptureStart', error as Error);
            }
        });
    }
    onCaptureSuccess(mode: CaptureMode, data: ArrayBuffer): void {
        this.listeners.forEach((lifecycle) => {
            try {
                lifecycle.onCaptureSuccess?.(mode, data);
            }
            catch (error) {
                this.logListenerError('onCaptureSuccess', error as Error);
            }
        });
    }
    onCaptureStop(mode: CaptureMode): void {
        this.listeners.forEach((lifecycle) => {
            try {
                lifecycle.onCaptureStop?.(mode);
            }
            catch (error) {
                this.logListenerError('onCaptureStop', error as Error);
            }
        });
    }
    private logListenerError(event: string, error: Error): void {
        hilog.warn(0x0001, 'CameraLifecycleProxy', `${event} listener failed: ${error == null ? 'null' : error.message ?? String(error)}`);
    }
    onDestroy() {
        for (const lifecycle of this.listeners) {
            if (lifecycle.onDestroy) {
                try {
                    lifecycle.onDestroy();
                }
                catch (e) {
                    hilog.warn(0x0001, 'CameraLifecycleProxy', `onDestroy listener failed: ${e == null ? 'null' : (e as Error).message ?? e}`);
                }
            }
        }
    }
}
