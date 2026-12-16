import { fileIo } from '@kit.CoreFileKit'
import { image } from '@kit.ImageKit'
import { BackupCrypto } from './BackupCrypto'

export const HOME_FAVICON_UPDATED_EVENT_ID: number = 30002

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

// 网页收到图标后保存缓存文件（filesDir/icon/<基名>.png）
export async function saveFaviconCache(favicon: image.PixelMap, url: string, filesDir: string): Promise<void> {
  const base = await favIconBaseName(url)
  const dir = `${filesDir}/icon`
  try {
    fileIo.accessSync(dir)
  } catch (error) {
    fileIo.mkdirSync(dir)
  }
  const packer = image.createImagePacker()
  try {
    const data: ArrayBuffer = await packer.packToData(favicon, { format: 'image/png', quality: 100 })
    const file = fileIo.openSync(`${dir}/${base}.png`,
      fileIo.OpenMode.READ_WRITE | fileIo.OpenMode.CREATE | fileIo.OpenMode.TRUNC)
    try {
      fileIo.writeSync(file.fd, data)
    } finally {
      fileIo.closeSync(file)
    }
    console.info(`favicon cache saved: ${url} ${dir}/${base}.png`)
  } catch (error) {
    console.error(`favicon cache save failed: ${url} ${JSON.stringify(error)}`)
  } finally {
    packer.release()
  }
}

// 主页生成期按网址探测图标缓存：文件存在即用，否则空串
export async function probeFaviconCache(url: string, filesDir: string): Promise<string> {
  if (url === '') {
    return ''
  }
  const base = await favIconBaseName(url)
  const path = `${filesDir}/icon/${base}.png`
  try {
    if (fileIo.statSync(path).isFile()) {
      console.info(`favicon cache hit: ${url} ${path}`)
      return `file://${path}`
    }
  } catch (error) {
    console.info(`favicon cache miss: ${url} ${path} ${JSON.stringify(error)}`)
  }
  return ''
}
