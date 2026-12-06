import RGBLuminanceSource from "@normalized:N&&&@ohos/zxing/src/main/ets/core/RGBLuminanceSource&2.1.6";
import InvertedLuminanceSource from "@normalized:N&&&@ohos/zxing/src/main/ets/core/InvertedLuminanceSource&2.1.6";
import BinaryBitmap from "@normalized:N&&&@ohos/zxing/src/main/ets/core/BinaryBitmap&2.1.6";
import HybridBinarizer from "@normalized:N&&&@ohos/zxing/src/main/ets/core/common/HybridBinarizer&2.1.6";
import GlobalHistogramBinarizer from "@normalized:N&&&@ohos/zxing/src/main/ets/core/common/GlobalHistogramBinarizer&2.1.6";
import MultiFormatReader from "@normalized:N&&&@ohos/zxing/src/main/ets/core/MultiFormatReader&2.1.6";
import DecodeHintType from "@normalized:N&&&@ohos/zxing/src/main/ets/core/DecodeHintType&2.1.6";
import type BarcodeFormat from '../../core/BarcodeFormat';
import MultiFormatOneDReader from "@normalized:N&&&@ohos/zxing/src/main/ets/core/oned/MultiFormatOneDReader&2.1.6";
import QRCodeReader from "@normalized:N&&&@ohos/zxing/src/main/ets/core/qrcode/QRCodeReader&2.1.6";
import BitArray from "@normalized:N&&&@ohos/zxing/src/main/ets/core/common/BitArray&2.1.6";
import type LuminanceSource from '../../core/LuminanceSource';
import hilog from "@ohos:hilog";
/**
 * 从 Int32Array 像素数据解码条码。
 * @param pixels ARGB 像素数组
 * @param width 图像宽度
 * @param height 图像高度
 * @param formatKeys 支持的条码格式列表
 * @returns 解码文本
 */
export function decodeFromPixels(pixels: Int32Array, width: number, height: number, formatKeys: number[]): string {
    "use concurrent";
    if (pixels === null || pixels === undefined) {
        throw new Error('decodeFromPixels: pixels is required');
    }
    if (width <= 0 || height <= 0) {
        throw new Error('decodeFromPixels: width and height must be > 0');
    }
    const luminanceSource = new RGBLuminanceSource(pixels, width, height);
    const reader = new MultiFormatReader();
    const hints: Map<DecodeHintType, Array<BarcodeFormat>> = new Map();
    const formats: BarcodeFormat[] = [];
    for (const key of formatKeys) {
        formats.push(key as BarcodeFormat);
    }
    hints.set(DecodeHintType.POSSIBLE_FORMATS, formats);
    hints.set(DecodeHintType.TRY_HARDER, []);
    reader.setHints(hints);
    const inv = new InvertedLuminanceSource(luminanceSource);
    try {
        return reader.decodeWithState(new BinaryBitmap(new HybridBinarizer(luminanceSource))).getText();
    }
    catch (e1) {
        try {
            return reader.decodeWithState(new BinaryBitmap(new HybridBinarizer(inv))).getText();
        }
        catch (e2) {
            try {
                return reader.decodeWithState(new BinaryBitmap(new GlobalHistogramBinarizer(luminanceSource))).getText();
            }
            catch (e3) {
                try {
                    return reader.decodeWithState(new BinaryBitmap(new GlobalHistogramBinarizer(inv))).getText();
                }
                catch (e4) {
                    throw new Error('No barcode detected');
                }
            }
        }
    }
}
/**
 * 从传入的完整 Y 平面解码条码；区域裁剪由帧复制入口负责。
 * @param yPlaneData Y 平面数据
 * @param imageWidth 图像宽度
 * @param imageHeight 图像高度
 * @param stride 行跨度
 * @param formatKeys 支持的条码格式列表
 * @returns 解码文本
 */
export function decodeFromYUV(yPlaneData: Uint8ClampedArray, imageWidth: number, imageHeight: number, stride: number, formatKeys: number[]): string {
    "use concurrent";
    if (yPlaneData === null || yPlaneData === undefined) {
        throw new Error('decodeFromYUV: yPlaneData is required');
    }
    if (imageWidth <= 0 || imageHeight <= 0) {
        throw new Error('decodeFromYUV: imageWidth and imageHeight must be > 0');
    }
    const luminanceSource = new RGBLuminanceSource(yPlaneData, imageWidth, imageHeight, stride, imageHeight);
    if (formatKeys.length === 0) {
        const rotated = new Uint8ClampedArray(imageWidth * imageHeight);
        for (let y = 0; y < imageHeight; y++) {
            for (let x = 0; x < imageWidth; x++) {
                rotated[(imageWidth - x - 1) * imageHeight + y] = yPlaneData[y * stride + x];
            }
        }
        const rotatedSource = new RGBLuminanceSource(rotated, imageHeight, imageWidth);
        const sources: LuminanceSource[] = [luminanceSource, rotatedSource];
        const scanHints = new Map<DecodeHintType, Object>();
        const oneDReader = new MultiFormatOneDReader();
        for (const source of sources) {
            const bitmap = new BinaryBitmap(new HybridBinarizer(source));
            let row = new BitArray(source.getWidth());
            const lineCount = Math.min(32, source.getHeight());
            for (let line = 0; line < lineCount; line++) {
                const rowNumber = Math.floor((line + 0.5) * source.getHeight() / lineCount);
                try {
                    row = bitmap.getBlackRow(rowNumber, row);
                }
                catch (error) {
                    continue;
                }
                for (let polarity = 0; polarity < 2; polarity++) {
                    for (let reverse = 0; reverse < 2; reverse++) {
                        try {
                            return oneDReader.decodeRow(rowNumber, row, scanHints).getText();
                        }
                        catch (error) {
                            // Try the opposite scan direction before moving to another row.
                            // Log only the first attempt per orientation to avoid per-row log traffic.
                            if (line === 0 && polarity === 0 && reverse === 0) {
                                hilog.debug(0x0001, 'DecodeTask', 'Initial 1D scan missed; trying remaining directions and rows');
                            }
                        }
                        row.reverse();
                    }
                    const bits = row.getBitArray();
                    const wordCount = Math.ceil(row.getSize() / 32);
                    for (let word = 0; word < wordCount; word++) {
                        bits[word] = ~bits[word];
                    }
                    const remainder = row.getSize() % 32;
                    if (remainder > 0) {
                        bits[wordCount - 1] &= (1 << remainder) - 1;
                    }
                }
            }
            oneDReader.reset();
        }
        const qrReader = new QRCodeReader();
        const qrSources: LuminanceSource[] = [luminanceSource, new InvertedLuminanceSource(luminanceSource)];
        for (const source of qrSources) {
            try {
                return qrReader.decode(new BinaryBitmap(new HybridBinarizer(source)), scanHints).getText();
            }
            catch (error) {
                // Continue with the next polarity when the QR code is not found.
                hilog.debug(0x0001, 'DecodeTask', 'QR scan missed for current polarity');
            }
        }
        throw new Error('No QR code or one-dimensional barcode detected');
    }
    const reader = new MultiFormatReader();
    const hints: Map<DecodeHintType, Array<BarcodeFormat>> = new Map();
    const formats: BarcodeFormat[] = [];
    for (const key of formatKeys) {
        formats.push(key as BarcodeFormat);
    }
    hints.set(DecodeHintType.POSSIBLE_FORMATS, formats);
    hints.set(DecodeHintType.TRY_HARDER, []);
    reader.setHints(hints);
    const inv = new InvertedLuminanceSource(luminanceSource);
    try {
        return reader.decodeWithState(new BinaryBitmap(new HybridBinarizer(luminanceSource))).getText();
    }
    catch (e1) {
        try {
            return reader.decodeWithState(new BinaryBitmap(new HybridBinarizer(inv))).getText();
        }
        catch (e2) {
            try {
                return reader.decodeWithState(new BinaryBitmap(new GlobalHistogramBinarizer(luminanceSource))).getText();
            }
            catch (e3) {
                try {
                    return reader.decodeWithState(new BinaryBitmap(new GlobalHistogramBinarizer(inv))).getText();
                }
                catch (e4) {
                    const rotated = new Uint8ClampedArray(imageWidth * imageHeight);
                    for (let y = 0; y < imageHeight; y++) {
                        for (let x = 0; x < imageWidth; x++) {
                            rotated[(imageWidth - x - 1) * imageHeight + y] = yPlaneData[y * stride + x];
                        }
                    }
                    const rotatedSource = new RGBLuminanceSource(rotated, imageHeight, imageWidth);
                    const rotatedInverse = new InvertedLuminanceSource(rotatedSource);
                    try {
                        return reader.decodeWithState(new BinaryBitmap(new HybridBinarizer(rotatedSource))).getText();
                    }
                    catch (e5) {
                        try {
                            return reader.decodeWithState(new BinaryBitmap(new HybridBinarizer(rotatedInverse))).getText();
                        }
                        catch (e6) {
                            try {
                                return reader.decodeWithState(new BinaryBitmap(new GlobalHistogramBinarizer(rotatedSource))).getText();
                            }
                            catch (e7) {
                                return reader.decodeWithState(new BinaryBitmap(new GlobalHistogramBinarizer(rotatedInverse))).getText();
                            }
                        }
                    }
                }
            }
        }
    }
}
