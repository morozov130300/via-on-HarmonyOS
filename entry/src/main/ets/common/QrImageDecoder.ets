import { detectBarcode, scanBarcode } from '@kit.ScanKit'
import { image } from '@kit.ImageKit'
import { BarcodeReader, Binarizer, Format, Options } from '@harmony-lib/zxing'
import { fileIo } from '@kit.CoreFileKit'
import { BusinessError } from '@kit.BasicServicesKit'

// 静态图片识码：图片长按识码、下载记录二维码缓存共用。
//
// 双后端：系统 ScanKit 的 detectBarcode 识别率更高（多码制、复杂场景调优），能用就用；
// OpenHarmony 设备没有 ScanKit 时回落到 @harmony-lib/zxing 原生解码，保证功能不掉。
// 旧实现只调 detectBarcode，在这种设备上直接静默失败。

function systemDecodeAvailable(): boolean {
  return canIUse('SystemCapability.Multimedia.Scan.ScanBarcode')
}

// 单个复用实例：BarcodeReader 构造含 options 解析，逐次新建没必要
let imageReader: BarcodeReader | undefined = undefined

function libReader(): BarcodeReader {
  if (imageReader === undefined) {
    imageReader = new BarcodeReader(new Options(
      new Set<Format>([Format.QR_CODE]),
      true, // tryHarder：静态图不赶时间，识别率优先
      true, // tryRotate
      true, // tryInvert：图片可能存在反色码
      true, // tryDownscale：手机截图动辄 4K
      false, // tryDenoise
      false, // isPure
      Binarizer.LOCAL_AVERAGE,
      3,
      500,
      2,
      1
    ))
  }
  return imageReader
}

// 用库解码一个 PixelMap；无结果返回 ''
export async function decodePixelMapWithLib(pixelMap: image.PixelMap): Promise<string> {
  try {
    const results = await libReader().read(pixelMap, undefined, 0)
    if (results.length > 0 && results[0].text !== undefined) {
      return results[0].text
    }
  } catch (error) {
    const businessError = error as BusinessError
    console.error(`lib decode pixelmap failed: ${businessError.code}`)
  }
  return ''
}

// 用库解码沙箱文件（图片文件路径）
export async function decodeFileWithLib(path: string): Promise<string> {
  let source: image.ImageSource | undefined = undefined
  let pixelMap: image.PixelMap | undefined = undefined
  try {
    const file = fileIo.openSync(path, fileIo.OpenMode.READ_ONLY)
    try {
      source = image.createImageSource(file.fd)
      pixelMap = await source.createPixelMap()
    } finally {
      fileIo.closeSync(file)
    }
    return await decodePixelMapWithLib(pixelMap)
  } catch (error) {
    const businessError = error as BusinessError
    console.error(`lib decode file failed: ${businessError.code}`)
    return ''
  } finally {
    if (pixelMap !== undefined) {
      try {
        await pixelMap.release()
      } catch (_error) {
      }
    }
    if (source !== undefined) {
      try {
        await source.release()
      } catch (_error) {
      }
    }
  }
}

// 识别一个沙箱图片文件：系统优先，缺失时用库兜底
export async function decodeImageFile(path: string): Promise<string> {
  if (systemDecodeAvailable()) {
    try {
      const results: Array<scanBarcode.ScanResult> = await detectBarcode.decode({ uri: `file://${path}` })
      if (results.length > 0 && results[0].originalValue !== '') {
        return results[0].originalValue
      }
      // 系统认得但没结果，交给库再试一次（两者检测策略不同，能互补）
    } catch (error) {
      const businessError = error as BusinessError
      console.error(`system decode file failed: ${businessError.code}`)
    }
  }
  return decodeFileWithLib(path)
}
