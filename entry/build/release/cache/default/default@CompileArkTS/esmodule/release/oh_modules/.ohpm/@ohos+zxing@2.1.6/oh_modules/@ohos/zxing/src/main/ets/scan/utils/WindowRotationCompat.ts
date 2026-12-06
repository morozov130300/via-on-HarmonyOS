import type window from "@ohos:window";
import deviceInfo from "@ohos:deviceInfo";
// API 19 window rotation contract, isolated so API 12 SDKs need no newer declarations.
export interface PreviewRotationInfo {
    type: number;
    orientation: number;
}
export interface PreviewRotationResult {
    rectType: number;
    windowRect: window.Rect;
}
interface RotationWindow {
    on(type: string, callback: (info: PreviewRotationInfo) => PreviewRotationResult | void): void;
    off(type: string, callback: (info: PreviewRotationInfo) => PreviewRotationResult | void): void;
}
export function observeWindowRotation(win: window.Window, subscribe: boolean, callback: (info: PreviewRotationInfo) => PreviewRotationResult | void): void {
    if (deviceInfo.sdkApiVersion < 19) {
        return;
    }
    const target = (win as Object) as RotationWindow;
    if (subscribe) {
        target.on('rotationChange', callback);
    }
    else {
        target.off('rotationChange', callback);
    }
}
