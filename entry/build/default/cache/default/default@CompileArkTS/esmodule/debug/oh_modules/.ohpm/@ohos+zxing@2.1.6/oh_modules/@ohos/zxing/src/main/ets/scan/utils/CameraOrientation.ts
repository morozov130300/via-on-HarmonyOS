import type camera from "@ohos:multimedia.camera";
import display from "@ohos:display";
import deviceInfo from "@ohos:deviceInfo";
import hilog from "@ohos:hilog";
export interface PreviewSurfaceRect {
    surfaceWidth: number;
    surfaceHeight: number;
}
interface PhysicalCameraOrientationApi {
    isPhysicalCameraOrientationVariable(): boolean;
    usePhysicalCameraOrientation(isUsed: boolean): void;
}
export class CameraOrientationHelper {
    private static readonly DOMAIN: number = 0x0001;
    private static readonly TAG: string = 'CameraOrientation';
    static getDisplayRotationDegree(): number {
        return display.getDefaultDisplaySync().rotation * 90;
    }
    static fromWindowOrientation(orientation: number): number {
        if (orientation === 1) {
            return 270;
        }
        if (orientation === 2) {
            return 180;
        }
        if (orientation === 3) {
            return 90;
        }
        return 0;
    }
    static applyPreviewRotation(previewOutput: camera.PreviewOutput | null, isDisplayLocked: boolean, displayRotationDegree: number = -1): number {
        if (previewOutput === null) {
            return -1;
        }
        try {
            let displayRotation: number = displayRotationDegree >= 0 ? displayRotationDegree :
                CameraOrientationHelper.getDisplayRotationDegree();
            let previewRotation: camera.ImageRotation = previewOutput.getPreviewRotation(displayRotation);
            previewOutput.setPreviewRotation(previewRotation, isDisplayLocked);
            return previewRotation.valueOf();
        }
        catch (e) {
            hilog.warn(CameraOrientationHelper.DOMAIN, CameraOrientationHelper.TAG, `applyPreviewRotation failed: ${e == null ? 'null' : (e as Error).message ?? e}`);
        }
        return -1;
    }
    static enablePhysicalOrientation(cameraInput: camera.CameraInput | null): void {
        if (cameraInput === null || deviceInfo.sdkApiVersion < 22) {
            return;
        }
        try {
            let physicalApi: PhysicalCameraOrientationApi = (cameraInput as Object) as PhysicalCameraOrientationApi;
            if (physicalApi.isPhysicalCameraOrientationVariable()) {
                physicalApi.usePhysicalCameraOrientation(true);
            }
        }
        catch (e) {
            hilog.warn(CameraOrientationHelper.DOMAIN, CameraOrientationHelper.TAG, `enablePhysicalOrientation failed: ${e == null ? 'null' : (e as Error).message ?? e}`);
        }
    }
    // Use the same camera-output rotation that was applied to the displayed stream.
    // Unlike display rotation, this includes the selected camera's mounting orientation.
    static computeSurfaceRectForRotation(windowWidth: number, windowHeight: number, streamWidth: number, streamHeight: number, previewRotation: number, cover: boolean = false): PreviewSurfaceRect {
        let needSwap: boolean = (previewRotation === 90 || previewRotation === 270);
        let srcW: number = needSwap ? streamHeight : streamWidth;
        let srcH: number = needSwap ? streamWidth : streamHeight;
        let rect: PreviewSurfaceRect = {
            surfaceWidth: windowWidth,
            surfaceHeight: windowHeight
        };
        if (srcW <= 0 || srcH <= 0 || windowWidth <= 0 || windowHeight <= 0) {
            return rect;
        }
        let scale: number = cover ? Math.max(windowWidth / srcW, windowHeight / srcH) :
            Math.min(windowWidth / srcW, windowHeight / srcH);
        // SurfaceRect accepts numeric pixel sizes. Use one scale, without independently
        // rounding the two axes; rasterization handles the final subpixel rounding.
        rect.surfaceWidth = srcW * scale;
        rect.surfaceHeight = srcH * scale;
        return rect;
    }
}
