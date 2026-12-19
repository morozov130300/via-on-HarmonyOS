// 链接二维码生成：
// QRCodeWriter 编码 → BitMatrix → RGBA PixelMap（黑 0xFF000000 / 白 0xFFFFFFFF）。
// 尺寸取不小于内容长度且为 2 的幂，默认 512。
import { image } from '@kit.ImageKit'
import BarcodeFormat from '../thirdparty/zxing/core/BarcodeFormat'
import EncodeHintType from '../thirdparty/zxing/core/EncodeHintType'
import QRCodeWriter from '../thirdparty/zxing/core/qrcode/QRCodeWriter'

export class QrImageGenerator {
  // 生成失败抛出；成功返回 PixelMap（调用方负责 release）
  static async generate(content: string, size: number): Promise<image.PixelMap> {
    const writer = new QRCodeWriter()
    const hints = new Map<EncodeHintType, string>()
    const matrix = writer.encode(content, BarcodeFormat.QR_CODE, size, size, hints)
    const w = matrix.getWidth()
    const h = matrix.getHeight()
    const buffer = new ArrayBuffer(w * h * 4)
    const pixels = new Uint32Array(buffer)
    for (let y = 0; y < h; y++) {
      for (let x = 0; x < w; x++) {
        pixels[y * w + x] = matrix.get(x, y) ? 0xFF000000 : 0xFFFFFFFF
      }
    }
    const opts: image.InitializationOptions = {
      size: { width: w, height: h },
      pixelFormat: image.PixelMapFormat.RGBA_8888
    }
    return await image.createPixelMap(buffer, opts)
  }
}
