import detectBarcode from "@hms:core.scan.detectBarcode";
import type scanBarcode from "@hms:core.scan.scanBarcode";
import image from "@ohos:multimedia.image";
import { BarcodeFormat, decodeFromPixels } from "@normalized:N&&&@ohos/zxing/index&2.1.6";
import fileIo from "@ohos:file.fs";
import type { BusinessError } from "@ohos:base";
import taskpool from "@ohos:taskpool";
// 静态图片识码：图片长按识码、下载记录二维码缓存共用。
//
// 双后端：系统 ScanKit 的 detectBarcode 识别率更高（多码制、复杂场景调优），能用就用；
// OpenHarmony 设备没有 ScanKit 时回落到 @ohos/zxing（纯 ArkTS 移植版 ZXing）兜底。
// 旧实现只调 detectBarcode，在这种设备上直接静默失败。
//
// 解码在 taskpool 里跑：纯 ArkTS 的 QR 检测是纯计算，放主线程会卡 UI。
function systemDecodeAvailable(): boolean {
    return canIUse('SystemCapability.Multimedia.Scan.ScanBarcode');
}
// 只扫二维码；formatKeys 是 BarcodeFormat 的枚举值数组，跨线程只能传 number[]
const QR_FORMATS: number[] = [BarcodeFormat.QR_CODE as number];
// 超过这个宽度先缩放：4K 截图逐像素跑 HybridBinarizer 太慢，且对识别率无增益
const MAX_DECODE_WIDTH: number = 1600;
// 用库解码一个 PixelMap；无结果返回 ''
export async function decodePixelMapWithLib(pixelMap: image.PixelMap): Promise<string> {
    try {
        const info = await pixelMap.getImageInfo();
        let width = info.size.width;
        let height = info.size.height;
        if (width > MAX_DECODE_WIDTH) {
            const ratio = MAX_DECODE_WIDTH / width;
            await pixelMap.scale(ratio, ratio);
            const scaled = await pixelMap.getImageInfo();
            width = scaled.size.width;
            height = scaled.size.height;
        }
        const buffer = new ArrayBuffer(pixelMap.getPixelBytesNumber());
        await pixelMap.readPixelsToBuffer(buffer);
        // RGBA_8888 的像素按 32 位读进来，RGBLuminanceSource 内部取 R/G/B 算灰度
        const task = new taskpool.Task(decodeFromPixels, new Int32Array(buffer), width, height, QR_FORMATS);
        task.setTransferList([buffer]);
        const text = await taskpool.execute(task) as string;
        if (text !== undefined && text !== null && text !== '') {
            return text;
        }
    }
    catch (error) {
        const businessError = error as BusinessError;
        console.error(`lib decode pixelmap failed: ${businessError.code} ${businessError.message ?? ''}`);
    }
    return '';
}
// 用库解码沙箱文件（图片文件路径）
export async function decodeFileWithLib(path: string): Promise<string> {
    let source: image.ImageSource | undefined = undefined;
    let pixelMap: image.PixelMap | undefined = undefined;
    try {
        const file = fileIo.openSync(path, fileIo.OpenMode.READ_ONLY);
        try {
            source = image.createImageSource(file.fd);
            pixelMap = await source.createPixelMap();
        }
        finally {
            fileIo.closeSync(file);
        }
        return await decodePixelMapWithLib(pixelMap);
    }
    catch (error) {
        const businessError = error as BusinessError;
        console.error(`lib decode file failed: ${businessError.code}`);
        return '';
    }
    finally {
        if (pixelMap !== undefined) {
            try {
                await pixelMap.release();
            }
            catch (_error) {
            }
        }
        if (source !== undefined) {
            try {
                await source.release();
            }
            catch (_error) {
            }
        }
    }
}
// 识别一个沙箱图片文件：系统优先，缺失时用库兜底
export async function decodeImageFile(path: string): Promise<string> {
    if (systemDecodeAvailable()) {
        try {
            const results: Array<scanBarcode.ScanResult> = await detectBarcode.decode({ uri: `file://${path}` });
            if (results.length > 0 && results[0].originalValue !== '') {
                return results[0].originalValue;
            }
            // 系统认得但没结果，交给库再试一次（两者检测策略不同，能互补）
        }
        catch (error) {
            const businessError = error as BusinessError;
            console.error(`system decode file failed: ${businessError.code}`);
        }
    }
    return decodeFileWithLib(path);
}
