import { image } from '@kit.ImageKit'
import { webview } from '@kit.ArkWeb'
import { hexByte } from './ColorHex'

// 仅在日间采样。区域读取返回 BGRA，透明通道叠加在日间默认的白底上。
async function readPageCorner(controller: webview.WebviewController): Promise<string> {
  const region: image.Region = { x: 0, y: 0, size: { width: 1, height: 1 } }
  try {
    const map = await image.createPixelMapFromSurface(controller.getSurfaceId(), region)
    try {
      const buffer = new ArrayBuffer(4)
      map.readPixelsToAreaSync({ pixels: buffer, offset: 0, stride: 4, region: region })
      const bytes = new Uint8Array(buffer)
      const alpha = bytes[3]
      const channel = (value: number): string => hexByte(Math.floor(value * alpha / 255) + 255 - alpha)
      return '#' + channel(bytes[2]) + channel(bytes[1]) + channel(bytes[0])
    } finally {
      await map.release()
    }
  } catch {
    return ''
  }
}

// 同站点共用会话颜色，刷新或阅读主题变更时作废未完成的采样。
export class ThemeColorCache {
  private static instance: ThemeColorCache | null = null
  private cache: Map<string, string> = new Map<string, string>()
  private pending: Map<string, Promise<string | undefined>> = new Map<string, Promise<string | undefined>>()

  static getInstance(): ThemeColorCache {
    if (ThemeColorCache.instance === null) {
      ThemeColorCache.instance = new ThemeColorCache()
    }
    return ThemeColorCache.instance
  }

  // 源码页使用默认色，文件按去掉查询的路径分组，网络页按主机和端口分组。
  static keyOf(url: string): string {
    if (url === '' || url.length < 3) {
      return ''
    }
    const schemeEnd = url.indexOf('://')
    if (schemeEnd <= 0) {
      return ''
    }
    if (schemeEnd > 12 && url.substring(0, 12).toLowerCase() === 'view-source:') {
      return ''
    }
    if (schemeEnd === 4 && url.substring(0, 4).toLowerCase() === 'file') {
      const query = url.lastIndexOf('?')
      const end = query < 0 ? url.length : query
      return url.substring(schemeEnd + 3, end)
    }
    let pathStart = url.indexOf('/', schemeEnd + 3)
    if (pathStart < 0) {
      pathStart = url.indexOf('?', schemeEnd + 3)
    }
    if (pathStart < 0) {
      pathStart = url.length
    }
    const end = Math.min(pathStart, schemeEnd + 128)
    return url.substring(schemeEnd + 3, end)
  }

  get(url: string): string {
    return this.cache.get(ThemeColorCache.keyOf(url)) ?? ''
  }

  async sample(url: string, controller: webview.WebviewController, valid: () => boolean): Promise<string> {
    const key = ThemeColorCache.keyOf(url)
    if (key === '' || !valid()) {
      return ''
    }
    const existing = this.cache.get(key)
    if (existing !== undefined) {
      return existing
    }
    const running = this.pending.get(key)
    if (running !== undefined) {
      const result = await running
      if (!valid()) {
        return ''
      }
      // 发起采样的标签已离开文档时，由仍有效的同站标签接手。显式刷新不重试旧请求。
      return result === undefined ? this.sample(url, controller, valid) : this.cache.get(key) ?? ''
    }
    const job: Promise<string | undefined> = readPageCorner(controller).then(async (color: string): Promise<string | undefined> => {
      // 新窗口的首帧可能晚于加载完成。只在没有读到像素时补采一次，保留同站共享的请求。
      if (color === '' && this.pending.get(key) === job && valid()) {
        await new Promise<void>((resolve: () => void) => { setTimeout(resolve, 200) })
        if (this.pending.get(key) === job && valid()) {
          color = await readPageCorner(controller)
        }
      }
      if (this.pending.get(key) !== job) {
        return ''
      }
      this.pending.delete(key)
      if (!valid() || color === '') {
        return undefined
      }
      this.cache.set(key, color)
      return color
    })
    this.pending.set(key, job)
    return (await job) ?? ''
  }

  put(url: string, colorHex: string): void {
    const key = ThemeColorCache.keyOf(url)
    if (key !== '') {
      this.pending.delete(key)
      this.cache.set(key, colorHex)
    }
  }

  remove(url: string): void {
    const key = ThemeColorCache.keyOf(url)
    this.pending.delete(key)
    this.cache.delete(key)
  }
}
