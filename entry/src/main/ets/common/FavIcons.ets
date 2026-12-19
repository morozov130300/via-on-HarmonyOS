import { fileIo } from '@kit.CoreFileKit'
import { image } from '@kit.ImageKit'
import { http } from '@kit.NetworkKit'
import { drawing } from '@kit.ArkGraphics2D'
import { BackupCrypto } from './BackupCrypto'

export const HOME_FAVICON_UPDATED_EVENT_ID: number = 30002

const FAVICON_ICON_DIR: string = 'icon'
const FAVICON_MAX_SIZE: number = 144

// 图标缓存文件基名
// 空→"untitled"；http(s)（长度>6/>7 前缀忽略大小写）→ host 小写
// （截到首个 '/'，无则 '?'，再无则串尾，且 end>start 才取 host）；其余→md5hex(小写)
export async function favIconBaseName(url: string): Promise<string> {
  if (url === '') {
    return 'untitled'
  }
  let httpLike = false
  if (url.length > 6 && url.substring(0, 7).toLowerCase() === 'http://') {
    httpLike = true
  } else if (url.length > 7 && url.substring(0, 8).toLowerCase() === 'https://') {
    httpLike = true
  }
  if (httpLike) {
    const start = url.indexOf('://') + 3
    let end = url.indexOf('/', start)
    if (end < 0) {
      end = url.indexOf('?', start)
    }
    if (end < 0) {
      end = url.length
    }
    if (end > start) {
      return url.substring(start, end).toLowerCase()
    }
  }
  return await BackupCrypto.md5Hex(url.toLowerCase())
}

// 主页文档中以文档所在目录为基准的图标相对路径
export async function favIconRelativePath(url: string): Promise<string> {
  return `./${FAVICON_ICON_DIR}/${await favIconBaseName(url)}.png`
}

function faviconDir(filesDir: string): string {
  return `${filesDir}/${FAVICON_ICON_DIR}`
}

function faviconFilePath(filesDir: string, base: string): string {
  return `${faviconDir(filesDir)}/${base}.png`
}

function ensureFaviconDir(filesDir: string): void {
  const dir = faviconDir(filesDir)
  // accessSync 对不存在的路径返回 false，不抛异常
  if (!fileIo.accessSync(dir)) {
    fileIo.mkdirSync(dir)
  }
}

function faviconFileExists(path: string): boolean {
  try {
    return fileIo.statSync(path).isFile()
  } catch (error) {
    return false
  }
}

// 主页图标归一：等比缩放、只缩不放（每边上限 144），保持原宽高比；
// 画在纯白不透明底上，四周留白，透明处全部变白
function normalizeFavicon(src: image.PixelMap): image.PixelMap | null {
  const info = src.getImageInfoSync()
  const width = info.size.width
  const height = info.size.height
  if (width <= 0 || height <= 0) {
    return null
  }
  const scale = Math.min(FAVICON_MAX_SIZE / width, FAVICON_MAX_SIZE / height, 1)
  const dstWidth = Math.max(1, Math.round(width * scale))
  const dstHeight = Math.max(1, Math.round(height * scale))
  // 新建缓冲区全字节填 255：每个像素都是不透明纯白（#FFFFFFFF），不依赖绘制层填色
  const buffer = new ArrayBuffer(dstWidth * dstHeight * 4)
  new Uint8Array(buffer).fill(255)
  const dst = image.createPixelMapSync(buffer, {
    size: { width: dstWidth, height: dstHeight },
    pixelFormat: image.PixelMapFormat.RGBA_8888
  })
  try {
    const canvas = new drawing.Canvas(dst)
    canvas.drawImageRectWithSrc(src,
      { left: 0, top: 0, right: width, bottom: height },
      { left: 0, top: 0, right: dstWidth, bottom: dstHeight },
      new drawing.SamplingOptions(drawing.FilterMode.FILTER_MODE_LINEAR))
    return dst
  } catch (error) {
    dst.release()
    console.error(`normalize favicon failed: ${JSON.stringify(error)}`)
    return null
  }
}

async function writeFaviconPng(src: image.PixelMap, path: string, url: string): Promise<boolean> {
  const normalized = normalizeFavicon(src)
  if (normalized === null) {
    return false
  }
  const saved = await writePixelMapPng(normalized, path, url)
  normalized.release()
  return saved
}

// 把像素图按原样编码写入文件（不归一）
async function writePixelMapPng(src: image.PixelMap, path: string, url: string): Promise<boolean> {
  const packer = image.createImagePacker()
  try {
    const data: ArrayBuffer = await packer.packToData(src, { format: 'image/png', quality: 100 })
    if (data.byteLength === 0) {
      return false
    }
    const file = fileIo.openSync(path,
      fileIo.OpenMode.READ_WRITE | fileIo.OpenMode.CREATE | fileIo.OpenMode.TRUNC)
    try {
      fileIo.writeSync(file.fd, data)
    } finally {
      fileIo.closeSync(file)
    }
    console.info(`favicon cache saved: ${url} ${path}`)
    return true
  } catch (error) {
    console.error(`favicon cache save failed: ${url} ${JSON.stringify(error)}`)
    return false
  } finally {
    packer.release()
  }
}

// 网页回调的站点图标目录（filesDir/favicons）：保留原样（含透明），不用于主页，
// 供站点图标场景（如添加快捷方式）取用
const PAGE_FAVICON_DIR: string = 'favicons'

function pageFaviconFilePath(filesDir: string, base: string): string {
  return `${filesDir}/${PAGE_FAVICON_DIR}/${base}.png`
}

function ensurePageFaviconDir(filesDir: string): void {
  const dir = `${filesDir}/${PAGE_FAVICON_DIR}`
  if (!fileIo.accessSync(dir)) {
    fileIo.mkdirSync(dir)
  }
}

// 网页收到图标后按原样保存（filesDir/favicons/<基名>.png）。
// replaceExisting=false 时已有文件直接复用，不覆盖。
export async function saveFaviconCache(favicon: image.PixelMap, url: string, filesDir: string,
  replaceExisting: boolean = true): Promise<string> {
  if (url === '') {
    return ''
  }
  const base = await favIconBaseName(url)
  const path = pageFaviconFilePath(filesDir, base)
  if (!replaceExisting && faviconFileExists(path)) {
    return `file://${path}`
  }
  ensurePageFaviconDir(filesDir)
  const saved = await writePixelMapPng(favicon, path, url)
  return saved ? `file://${path}` : ''
}

// 站点图标取用：网页回调图标优先，没有再取主页图标缓存
export async function probePageIconCache(url: string, filesDir: string): Promise<string> {
  if (url === '') {
    return ''
  }
  const base = await favIconBaseName(url)
  const path = pageFaviconFilePath(filesDir, base)
  if (faviconFileExists(path)) {
    return `file://${path}`
  }
  return probeFaviconCache(url, filesDir)
}

// 从图片地址（file:// 或相册 URI）读取图片并写入图标缓存，返回图标文件地址
export async function saveImageFaviconCache(sourceUri: string, url: string, filesDir: string): Promise<string> {
  if (sourceUri === '' || url === '') {
    return ''
  }
  const base = await favIconBaseName(url)
  const path = faviconFilePath(filesDir, base)
  let openPath = sourceUri
  if (openPath.startsWith('file:///')) {
    openPath = openPath.substring(7)
  }
  let file: fileIo.File | null = null
  let source: image.ImageSource | null = null
  let pixelMap: image.PixelMap | null = null
  try {
    file = fileIo.openSync(openPath, fileIo.OpenMode.READ_ONLY)
    source = image.createImageSource(file.fd)
    pixelMap = await source.createPixelMap()
    ensureFaviconDir(filesDir)
    const saved = await writeFaviconPng(pixelMap, path, url)
    return saved ? `file://${path}` : ''
  } catch (error) {
    console.error(`favicon import failed: ${sourceUri} ${JSON.stringify(error)}`)
    return ''
  } finally {
    if (pixelMap !== null) {
      pixelMap.release()
    }
    if (source !== null) {
      source.release()
    }
    if (file !== null) {
      fileIo.closeSync(file)
    }
  }
}

// 下载网页声明的触屏图标地址并写入图标缓存
export async function downloadFaviconCache(iconUrl: string, pageUrl: string, filesDir: string,
  replaceExisting: boolean = true): Promise<string> {
  if (iconUrl === '' || pageUrl === '') {
    return ''
  }
  const base = await favIconBaseName(pageUrl)
  const path = faviconFilePath(filesDir, base)
  if (!replaceExisting && faviconFileExists(path)) {
    return `file://${path}`
  }
  const session = http.createHttp()
  let pixelMap: image.PixelMap | null = null
  let source: image.ImageSource | null = null
  try {
    const response = await session.request(iconUrl, {
      method: http.RequestMethod.GET,
      expectDataType: http.HttpDataType.ARRAY_BUFFER,
      connectTimeout: 10000,
      readTimeout: 10000
    })
    if (response.responseCode !== http.ResponseCode.OK || !(response.result instanceof ArrayBuffer)) {
      return ''
    }
    const bytes = response.result as ArrayBuffer
    if (bytes.byteLength === 0) {
      return ''
    }
    source = image.createImageSource(bytes)
    pixelMap = await source.createPixelMap()
    ensureFaviconDir(filesDir)
    const saved = await writeFaviconPng(pixelMap, path, pageUrl)
    return saved ? `file://${path}` : ''
  } catch (error) {
    console.error(`favicon download failed: ${iconUrl} ${JSON.stringify(error)}`)
    return ''
  } finally {
    if (pixelMap !== null) {
      pixelMap.release()
    }
    if (source !== null) {
      source.release()
    }
    session.destroy()
  }
}

// 删除某网址对应的图标缓存文件
export async function deleteFaviconCache(url: string, filesDir: string): Promise<void> {
  if (url === '') {
    return
  }
  const base = await favIconBaseName(url)
  const path = faviconFilePath(filesDir, base)
  try {
    if (faviconFileExists(path)) {
      fileIo.unlinkSync(path)
    }
  } catch (error) {
    console.error(`favicon cache delete failed: ${url} ${JSON.stringify(error)}`)
  }
}

// 清空全部图标缓存文件
export function clearFaviconCache(filesDir: string): void {
  const dir = faviconDir(filesDir)
  try {
    if (!fileIo.accessSync(dir)) {
      return
    }
    const names = fileIo.listFileSync(dir)
    for (let i = 0; i < names.length; i++) {
      try {
        fileIo.unlinkSync(`${dir}/${names[i]}`)
      } catch (error) {
      }
    }
  } catch (error) {
    console.error(`favicon cache clear failed: ${JSON.stringify(error)}`)
  }
}

// 主页图标缓存补白：含透明像素的图标文件（透明处会透出首字）按主页图标规则重画为白底后原位覆盖；
// 全不透明的文件不动。在应用启动后调用一次。
export async function repaintTransparentFaviconCache(filesDir: string): Promise<void> {
  const dir = faviconDir(filesDir)
  if (!fileIo.accessSync(dir)) {
    return
  }
  let names: string[] = []
  try {
    names = fileIo.listFileSync(dir)
  } catch (error) {
    return
  }
  for (let i = 0; i < names.length; i++) {
    const name = names[i]
    if (!name.endsWith('.png')) {
      continue
    }
    const path = `${dir}/${name}`
    if (!faviconFileExists(path)) {
      continue
    }
    let pixelMap: image.PixelMap | null = null
    try {
      const source = image.createImageSource(path)
      pixelMap = await source.createPixelMap()
      source.release()
      if (!hasTransparentPixel(pixelMap)) {
        continue
      }
      await writeFaviconPng(pixelMap, path, name)
    } catch (error) {
      console.error(`repaint favicon failed: ${name} ${JSON.stringify(error)}`)
    } finally {
      if (pixelMap !== null) {
        pixelMap.release()
      }
    }
  }
}

// 像素图是否存在 alpha < 255 的像素
function hasTransparentPixel(pixelMap: image.PixelMap): boolean {
  const size = pixelMap.getImageInfoSync().size
  const buffer = new ArrayBuffer(size.width * size.height * 4)
  try {
    pixelMap.readPixelsToBuffer(buffer)
  } catch (error) {
    return false
  }
  const bytes = new Uint8Array(buffer)
  for (let i = 3; i < bytes.length; i += 4) {
    if (bytes[i] < 255) {
      return true
    }
  }
  return false
}

// 主页生成期按网址探测图标缓存：文件存在即用，否则空串
export async function probeFaviconCache(url: string, filesDir: string): Promise<string> {
  if (url === '') {
    return ''
  }
  const base = await favIconBaseName(url)
  const path = faviconFilePath(filesDir, base)
  if (faviconFileExists(path)) {
    console.info(`favicon cache hit: ${url} ${path}`)
    return `file://${path}`
  }
  console.info(`favicon cache miss: ${url} ${path}`)
  return ''
}
