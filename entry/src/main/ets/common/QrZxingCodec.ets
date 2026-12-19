import BarcodeFormat from '../thirdparty/zxing/core/BarcodeFormat'
import BinaryBitmap from '../thirdparty/zxing/core/BinaryBitmap'
import DecodeHintType from '../thirdparty/zxing/core/DecodeHintType'
import InvertedLuminanceSource from '../thirdparty/zxing/core/InvertedLuminanceSource'
import LuminanceSource from '../thirdparty/zxing/core/LuminanceSource'
import RGBLuminanceSource from '../thirdparty/zxing/core/RGBLuminanceSource'
import GlobalHistogramBinarizer from '../thirdparty/zxing/core/common/GlobalHistogramBinarizer'
import HybridBinarizer from '../thirdparty/zxing/core/common/HybridBinarizer'
import QRCodeReader from '../thirdparty/zxing/core/qrcode/QRCodeReader'

// 二维码解码核：只编译二维码路径，供 taskpool 直接调用。
// 依次尝试 HybridBinarizer 正/反色、GlobalHistogramBinarizer 正/反色；
// YUV 输入在四次失败后按 90° 旋转再重复同样四次。

@Concurrent
export function decodeQrPixels(pixels: Int32Array, width: number, height: number): string {
  if (pixels === null || pixels === undefined) {
    throw new Error('decodeQrPixels: pixels is required')
  }
  if (width <= 0 || height <= 0) {
    throw new Error('decodeQrPixels: width and height must be > 0')
  }
  const hints: Map<DecodeHintType, Object> = new Map()
  hints.set(DecodeHintType.POSSIBLE_FORMATS, [BarcodeFormat.QR_CODE])
  hints.set(DecodeHintType.TRY_HARDER, [])
  const reader = new QRCodeReader()
  const source = new RGBLuminanceSource(pixels, width, height)
  const inverted = new InvertedLuminanceSource(source)
  try {
    return reader.decode(new BinaryBitmap(new HybridBinarizer(source)), hints).getText()
  } catch (e1) {
    try {
      return reader.decode(new BinaryBitmap(new HybridBinarizer(inverted)), hints).getText()
    } catch (e2) {
      try {
        return reader.decode(new BinaryBitmap(new GlobalHistogramBinarizer(source)), hints).getText()
      } catch (e3) {
        try {
          return reader.decode(new BinaryBitmap(new GlobalHistogramBinarizer(inverted)), hints).getText()
        } catch (e4) {
          throw new Error('No QR code detected')
        }
      }
    }
  }
}

@Concurrent
export function decodeQrYuv(yPlaneData: Uint8ClampedArray, imageWidth: number, imageHeight: number,
  stride: number): string {
  if (yPlaneData === null || yPlaneData === undefined) {
    throw new Error('decodeQrYuv: yPlaneData is required')
  }
  if (imageWidth <= 0 || imageHeight <= 0) {
    throw new Error('decodeQrYuv: imageWidth and imageHeight must be > 0')
  }
  const hints: Map<DecodeHintType, Object> = new Map()
  hints.set(DecodeHintType.POSSIBLE_FORMATS, [BarcodeFormat.QR_CODE])
  hints.set(DecodeHintType.TRY_HARDER, [])
  const reader = new QRCodeReader()
  const source = new RGBLuminanceSource(yPlaneData, imageWidth, imageHeight, stride, imageHeight)
  const rotated = new Uint8ClampedArray(imageWidth * imageHeight)
  for (let y = 0; y < imageHeight; y++) {
    for (let x = 0; x < imageWidth; x++) {
      rotated[(imageWidth - x - 1) * imageHeight + y] = yPlaneData[y * stride + x]
    }
  }
  const rotatedSource = new RGBLuminanceSource(rotated, imageHeight, imageWidth)
  const sources: LuminanceSource[] = [source, rotatedSource]
  for (const item of sources) {
    const inverted = new InvertedLuminanceSource(item)
    try {
      return reader.decode(new BinaryBitmap(new HybridBinarizer(item)), hints).getText()
    } catch (e1) {
      try {
        return reader.decode(new BinaryBitmap(new HybridBinarizer(inverted)), hints).getText()
      } catch (e2) {
        try {
          return reader.decode(new BinaryBitmap(new GlobalHistogramBinarizer(item)), hints).getText()
        } catch (e3) {
          try {
            return reader.decode(new BinaryBitmap(new GlobalHistogramBinarizer(inverted)), hints).getText()
          } catch (e4) {
            continue
          }
        }
      }
    }
  }
  throw new Error('No QR code detected')
}
