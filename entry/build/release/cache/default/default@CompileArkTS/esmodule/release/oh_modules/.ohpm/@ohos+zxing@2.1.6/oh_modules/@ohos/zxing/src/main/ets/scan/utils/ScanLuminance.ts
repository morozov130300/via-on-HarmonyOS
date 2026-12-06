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
export interface ScanLuminanceFrame {
    pixels: Uint8ClampedArray;
    width: number;
    height: number;
}
export interface ScanPixelRegion {
    left: number;
    top: number;
    width: number;
    height: number;
}
function validateLuminanceBuffer(source: Uint8ClampedArray, width: number, height: number, stride: number, bytesPerPixel: number): void {
    if (!Number.isInteger(width) || !Number.isInteger(height) || !Number.isInteger(stride) ||
        (bytesPerPixel !== 1 && bytesPerPixel !== 4) ||
        width <= 0 || height <= 0 || stride < width * bytesPerPixel ||
        source.length < (height - 1) * stride + width * bytesPerPixel) {
        throw new Error('Invalid camera luminance buffer');
    }
}
function validateScanRegion(left: number, top: number, cropWidth: number, cropHeight: number, width: number, height: number): void {
    if (!Number.isInteger(left) || !Number.isInteger(top) || !Number.isInteger(cropWidth) ||
        !Number.isInteger(cropHeight) || left < 0 || top < 0 || cropWidth <= 0 || cropHeight <= 0 ||
        left + cropWidth > width || top + cropHeight > height) {
        throw new Error('Invalid scan region');
    }
}
// Own the cropped Y plane so the camera buffer can be released before decoding.
// Keep every pixel: dense/small QR codes retain the original decoding resolution.
export function copyScanLuminance(source: Uint8ClampedArray, width: number, height: number, stride: number, region?: ScanPixelRegion, bytesPerPixel: number = 1): ScanLuminanceFrame {
    validateLuminanceBuffer(source, width, height, stride, bytesPerPixel);
    const cropWidth = region === undefined ? width : region.width;
    const cropHeight = region === undefined ? height : region.height;
    const left = region === undefined ? Math.floor((width - cropWidth) / 2) : region.left;
    const top = region === undefined ? Math.floor((height - cropHeight) / 2) : region.top;
    validateScanRegion(left, top, cropWidth, cropHeight, width, height);
    const pixels = new Uint8ClampedArray(cropWidth * cropHeight);
    for (let row = 0; row < cropHeight; row++) {
        const offset = (top + row) * stride + left * bytesPerPixel;
        if (bytesPerPixel === 1) {
            pixels.set(source.subarray(offset, offset + cropWidth), row * cropWidth);
        }
        else {
            for (let column = 0; column < cropWidth; column++) {
                const pixel = offset + column * 4;
                // Same green-weighted luminance conversion as upstream RGBLuminanceSource.
                pixels[row * cropWidth + column] = (source[pixel] + 2 * source[pixel + 1] + source[pixel + 2]) >>> 2;
            }
        }
    }
    return { pixels, width: cropWidth, height: cropHeight };
}
