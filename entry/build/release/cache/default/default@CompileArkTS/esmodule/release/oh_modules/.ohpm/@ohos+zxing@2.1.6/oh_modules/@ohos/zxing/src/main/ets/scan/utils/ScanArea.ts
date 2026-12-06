/*
 * Copyright (c) 2023 Huawei Device Co., Ltd.
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
import type { ScanPixelRegion } from './ScanLuminance';
export interface CenteredScanArea {
    left: number;
    top: number;
    width: number;
    height: number;
    region?: ScanPixelRegion;
}
/** Centered rectangles are invariant under front-preview mirroring. Zero fractions mean full-frame decode. */
export function computeCenteredScanArea(viewWidth: number, viewHeight: number, visibleWidth: number, visibleHeight: number, streamWidth: number, streamHeight: number, rotation: number, scale: number, widthFraction: number, heightFraction: number, maxSize: number, aspectRatio: number = 0): CenteredScanArea {
    const crop = Number.isFinite(widthFraction) && Number.isFinite(heightFraction) &&
        widthFraction > 0 && heightFraction > 0;
    const limit = Number.isFinite(maxSize) && maxSize > 0 ? maxSize : Number.MAX_VALUE;
    let width = Math.min(visibleWidth * (crop ? Math.min(1, widthFraction) : 0.72), limit);
    let height = Math.min(visibleHeight * (crop ? Math.min(1, heightFraction) : 0.72), limit);
    if (Number.isFinite(aspectRatio) && aspectRatio > 0) {
        width = Math.min(width, height * aspectRatio);
        height = width / aspectRatio;
    }
    if (!crop) {
        const side = Math.min(width, height);
        return { left: (viewWidth - side) / 2, top: (viewHeight - side) / 2, width: side, height: side };
    }
    const swapped = rotation === 90 || rotation === 270;
    const rawWidth = Math.max(1, Math.min(streamWidth, Math.floor((swapped ? height : width) / scale)));
    const rawHeight = Math.max(1, Math.min(streamHeight, Math.floor((swapped ? width : height) / scale)));
    return { left: (viewWidth - width) / 2, top: (viewHeight - height) / 2, width, height,
        region: { left: Math.floor((streamWidth - rawWidth) / 2), top: Math.floor((streamHeight - rawHeight) / 2),
            width: rawWidth, height: rawHeight } };
}
