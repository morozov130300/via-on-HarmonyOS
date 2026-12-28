import { image } from '@kit.ImageKit'
import { hex6 } from './ColorHex'

// 仅预解码应用私有目录内的静态壁纸。首帧赶不上时由 Image 按原路径加载。
export class StartupWallpaper {
  private path: string = ''
  private pixels?: image.PixelMap

  async prepare(path: string, filesDir: string): Promise<void> {
    if (!path.startsWith(`${filesDir}/home/bg_`)) {
      return
    }
    this.path = path
    let source: image.ImageSource | undefined
    try {
      source = image.createImageSource('file://' + path)
      // 静态格式只读文件头即可提交异步解码，避免帧数回调排在窗口初始化之后。
      const type = source.getImageInfoSync().mimeType
      if (type !== 'image/jpeg' && type !== 'image/bmp' &&
        (await source.getFrameCount() !== 1 || this.path !== path)) {
        return
      }
      const pixels = await source.createPixelMap()
      if (this.path === path) {
        this.pixels = pixels
      } else {
        await pixels.release()
      }
    } catch {
      this.clear()
    } finally {
      source?.release()
    }
  }

  current(path: string): image.PixelMap | undefined {
    return this.path === path ? this.pixels : undefined
  }

  clear(): void {
    this.path = ''
    this.pixels = undefined
  }
}

// 按 1/8 尺寸解码后读取左上角，透明黑按黑色处理，其余非负 ARGB 回退白色。
export async function homeImageColor(path: string): Promise<string> {
  const source = image.createImageSource(path.startsWith('file://') ? path : 'file://' + path)
  try {
    const info = await source.getImageInfo()
    const pixels = await source.createPixelMap({
      desiredSize: { width: Math.max(1, Math.floor(info.size.width / 8)),
        height: Math.max(1, Math.floor(info.size.height / 8)) },
      desiredPixelFormat: image.PixelMapFormat.RGBA_8888
    })
    try {
      const buffer = new ArrayBuffer(4)
      await pixels.readPixels({ pixels: buffer, offset: 0, stride: 4,
        region: { x: 0, y: 0, size: { width: 1, height: 1 } } })
      const rgba = new Uint8Array(buffer)
      if (rgba[3] < 128) {
        return rgba[3] === 0 ? '#000000' : '#ffffff'
      }
      const rgb = (rgba[0] << 16) | (rgba[1] << 8) | rgba[2]
      return `#${hex6(rgb)}`
    } finally {
      await pixels.release()
    }
  } finally {
    await source.release()
  }
}
