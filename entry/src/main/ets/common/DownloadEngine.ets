import { http, connection } from '@kit.NetworkKit'
import { webview } from '@kit.ArkWeb'
import { fileIo } from '@kit.CoreFileKit'
import { util } from '@kit.ArkTS'
import { BusinessError } from '@kit.BasicServicesKit'
import { common } from '@kit.AbilityKit'
import { BrowserDb } from './Database'
import { DownloadRec, DownloadStatus } from './Types'
import { DownloadNotifier } from './DownloadNotifier'
import { DownloadPaths } from './DownloadPaths'

// ===== 下载引擎状态机 =====
// 状态码（g5.c.q()）：90=排队 91=探测 92=下载中 95=等待网络 80=已暂停 100=完成 200=失败
export const ENGINE_STATE_QUEUED: number = 90
export const ENGINE_STATE_PROBING: number = 91
export const ENGINE_STATE_DOWNLOADING: number = 92
export const ENGINE_STATE_WAIT_RETRY: number = 95
export const ENGINE_STATE_PAUSED: number = 80
export const ENGINE_STATE_COMPLETED: number = 100
export const ENGINE_STATE_FAILED: number = 200

// g5.b：状态判定
export function engineStateIsCompleted(state: number): boolean {
  return state >= 100 && state < 200
}

export function engineStateIsFailed(state: number): boolean {
  return state >= 200 && state < 300
}

export function engineStateIsPaused(state: number): boolean {
  return state === ENGINE_STATE_PAUSED
}

export function engineStateIsActive(state: number): boolean {
  return state > 0 && state < 100 && state !== ENGINE_STATE_PAUSED
}

// 状态→旧 downloads.status 列映射（页面兼容显示）
function statusOfState(state: number): DownloadStatus {
  if (engineStateIsCompleted(state)) {
    return DownloadStatus.Completed
  }
  if (engineStateIsFailed(state)) {
    return DownloadStatus.Failed
  }
  if (engineStateIsPaused(state)) {
    return DownloadStatus.Paused
  }
  return DownloadStatus.Running
}

// ===== m5.h：下载错误（code + message） =====
export class DownloadErr {
  readonly code: number
  readonly message: string

  constructor(code: number, message: string) {
    this.code = code
    this.message = message
  }

  // m5.h.b()：错误码文案
  static textOf(code: number): string {
    switch (code) {
      case 1:
        return 'User Cancel'
      case 2:
        return 'Unsupported Protocol'
      case 11:
        return 'Can Not Create File'
      case 12:
        return 'Can Not Write File'
      case 20:
        return 'Http Data Error'
      case 21:
        return 'Http Bad Request'
      case 22:
        return 'Certificate Error'
      case 23:
        return 'Network Timeout'
      case 24:
        return 'Non Resumable'
      case 25:
        return 'Too Many Redirects'
      case 30:
        return 'Task Submit Failed'
      case 31:
        return 'Chunk Verify Failed'
      case 32:
        return 'No Network Connection'
      case 40:
        return 'Decode Error'
      default:
        return ''
    }
  }

  static make(code: number, message: string = ''): DownloadErr {
    const text = message !== '' ? message : DownloadErr.textOf(code)
    return new DownloadErr(code, text)
  }

  // m5.h.i()：HTTP Error: code message（无消息时省略尾空格）
  static httpError(code: number, message: string): DownloadErr {
    return new DownloadErr(code, message !== '' ? `HTTP Error: ${code} ${message}` : `HTTP Error: ${code}`)
  }

  // m5.h.e()：可重试错误（500/503/20/23/31）
  isRetryable(): boolean {
    return this.code === 503 || this.code === 500 || this.code === 20 || this.code === 23 || this.code === 31
  }
}

// ===== MIME/扩展名表 =====
const MIME_EXT_PAIRS: string[] = [
  'aac', 'audio/aac', 'abw', 'application/x-abiword', 'apk', 'application/vnd.android.package-archive',
  'xapk', 'application/xapk-package-archive', 'arc', 'application/x-freearc', 'asf', 'video/x-ms-asf',
  'avi', 'video/x-msvideo', 'azw', 'application/vnd.amazon.ebook', 'bin', 'application/octet-stream',
  'bmp', 'image/bmp', 'bz', 'application/x-bzip', 'bz2', 'application/x-bzip2', 'bzip2', 'application/x-bzip2',
  'csh', 'application/x-csh', 'css', 'text/css', 'csv', 'text/csv', 'doc', 'application/msword',
  'docx', 'application/vnd.openxmlformats-officedocument.wordprocessingml.document',
  'eot', 'application/vnd.ms-fontobject', 'epub', 'application/epub+zip', 'exe', 'application/octet-stream',
  'gif', 'image/gif', 'gtar', 'application/x-gtar', 'gz', 'application/x-gzip', 'htm', 'text/html',
  'html', 'text/html', 'mht', 'multipart/related', 'ico', 'image/vnd.microsoft.icon', 'ics', 'text/calendar',
  'jar', 'application/java-archive', 'jpeg', 'image/jpeg', 'jpg', 'image/jpeg', 'js', 'text/javascript',
  'json', 'application/json', 'jsonld', 'application/ld+json', 'mid', 'audio/midi', 'midi', 'audio/x-midi',
  'mjs', 'text/javascript', 'mov', 'video/quicktime', 'mpc', 'application/vnd.mpohun.certificate',
  'mpe', 'video/mpeg', 'mpeg', 'video/mpeg', 'mpg', 'video/mpeg', 'mpga', 'audio/mpeg',
  'mp4', 'video/mp4', 'mpkg', 'application/vnd.apple.installer+xml', 'mp2', 'audio/x-mpeg',
  'mp3', 'audio/mpeg', 'm3u', 'audio/x-mpegurl', 'm4a', 'audio/mp4a-latm', 'm4b', 'audio/mp4a-latm',
  'm4p', 'audio/mp4a-latm', 'm4u', 'video/vnd.mpegurl', 'm4v', 'video/x-m4v',
  'odp', 'application/vnd.oasis.opendocument.presentation',
  'ods', 'application/vnd.oasis.opendocument.spreadsheet',
  'odt', 'application/vnd.oasis.opendocument.text',
  'oga', 'audio/ogg', 'ogg', 'audio/ogg', 'ogv', 'video/ogg', 'ogx', 'application/ogg',
  'otf', 'font/otf', 'png', 'image/png', 'pdf', 'application/pdf', 'pps', 'application/vnd.ms-powerpoint',
  'ppt', 'application/vnd.ms-powerpoint',
  'pptx', 'application/vnd.openxmlformats-officedocument.presentationml.presentation',
  'rar', 'application/x-rar-compressed', 'rmvb', 'audio/x-pn-realaudio', 'rtf', 'application/rtf',
  'sh', 'application/x-sh', 'svg', 'image/svg+xml', 'swf', 'application/x-shockwave-flash',
  'tar', 'application/x-tar', 'tgz', 'application/x-compressed', 'tif', 'image/tiff', 'tiff', 'image/tiff',
  'torrent', 'application/x-bittorrent', 'ttf', 'font/ttf', 'txt', 'text/plain', 'vsd', 'application/vnd.visio',
  'wav', 'audio/wav', 'weba', 'audio/webm', 'webm', 'video/webm', 'webp', 'image/webp',
  'wma', 'audio/x-ms-wma', 'wmv', 'audio/x-ms-wmv', 'woff', 'font/woff', 'woff2', 'font/woff2',
  'wps', 'application/vnd.ms-works', 'xhtml', 'application/xhtml+xml', 'xls', 'application/vnd.ms-excel',
  'xlsx', 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet', 'xml', 'text/xml',
  'xul', 'application/vnd.mozilla.xul+xml', 'z', 'application/x-compress', 'zip', 'application/zip',
  '3gp', 'video/3gpp', '3g2', 'video/3gpp2', '7z', 'application/x-7z-compressed'
]

// 扩展名→表下标
function mimeIndexOfExt(ext: string): number {
  if (ext === '') {
    return -1
  }
  const lower = ext.toLowerCase()
  for (let i = 0; i < MIME_EXT_PAIRS.length; i += 2) {
    if (MIME_EXT_PAIRS[i] === lower) {
      return i
    }
  }
  return -1
}

// MIME→表下标
function extIndexOfMime(mime: string): number {
  if (mime === '') {
    return -1
  }
  const lower = mime.toLowerCase()
  for (let i = 1; i < MIME_EXT_PAIRS.length; i += 2) {
    if (MIME_EXT_PAIRS[i] === lower) {
      return i
    }
  }
  return -1
}

// MIME→扩展名
export function extOfMime(mime: string): string | null {
  if (mime !== '') {
    const index = extIndexOfMime(mime)
    if (index > 0) {
      return MIME_EXT_PAIRS[index - 1]
    }
  }
  return null
}

// 扩展名→MIME（找不到回退 fallback）
export function mimeOfExt(ext: string, fallback: string): string {
  if (ext === '') {
    return fallback
  }
  const index = mimeIndexOfExt(ext)
  if (index > 0) {
    return MIME_EXT_PAIRS[index + 1]
  }
  return fallback
}

// 未知扩展名
export function isKnownExt(ext: string): boolean {
  return mimeIndexOfExt(ext) >= 0
}

// 未知 MIME
function looksLikeHtml(mime: string, ext: string): boolean {
  return mime === 'text/html' || ext === 'html' || ext === 'htm'
}

// Content-Disposition 文件名解析
function fileNameFromDisposition(disposition: string): string | null {
  let index = disposition.indexOf('filename*=')
  if (index < 0) {
    index = disposition.indexOf('filename')
  }
  if (disposition === '' || index < 0) {
    return null
  }
  let name = disposition.substring(index)
  while (true) {
    const semi = name.lastIndexOf(';')
    if (semi <= 0) {
      break
    }
    name = name.substring(0, semi).trim()
  }
  const eq = name.indexOf('=')
  if (eq > 0) {
    name = name.substring(eq + 1).trim()
    const charset = name.indexOf('\'\'')
    if (charset > 0) {
      name = name.substring(charset + 2).trim()
    }
    const lang = name.indexOf('\' \'')
    if (lang > 0) {
      name = name.substring(lang + 3).trim()
    }
  }
  if (name === '') {
    return null
  }
  if (name.charAt(0) === '"' || name.charAt(0) === '\'') {
    name = name.substring(1)
  }
  let end = name.length - 1
  while (end >= 0 && (name.charAt(end) === '"' || name.charAt(end) === '\'')) {
    end--
  }
  const result = name.substring(0, end + 1)
  if (result === '') {
    return null
  }
  // 解码失败回退原文
  if (result.indexOf('%') > 0) {
    try {
      return decodeURIComponent(result)
    } catch (error) {
      return result
    }
  }
  return result
}

// URL/Disposition/MIME 综合猜文件名（source 跟踪来源，'/'→'_'，
// 非 Disposition 来源且 URL 扩展名不在表内时用 MIME 扩展名替换）
export function guessFileName(url: string, disposition: string, mime: string): string {
  let base: string | null = null
  let source = 0
  if (disposition !== '') {
    base = fileNameFromDisposition(disposition)
    source = 1
  }
  if (base === null) {
    source = 2
    let u = url
    const query = u.indexOf('?')
    if (query > 0) {
      u = u.substring(0, query)
    }
    if (!u.endsWith('/')) {
      const slash = u.lastIndexOf('/') + 1
      if (slash > 0) {
        base = u.substring(slash)
      }
    }
  }
  if (base !== null) {
    if (base.indexOf('%') >= 0) {
      try {
        base = decodeURIComponent(base)
      } catch (error) {
      }
    }
    base = base.split('/').join('_')
  }
  if (base === null) {
    source = 3
    base = 'downloadfile'
  }
  const dot = base.lastIndexOf('.')
  if (dot < 0) {
    let extWithDot: string | null = null
    if (mime !== '') {
      const ext = extOfMime(mime)
      if (ext !== null) {
        extWithDot = `.${ext}`
      } else if (mime.startsWith('image/')) {
        extWithDot = '.png'
      }
    }
    if (extWithDot === null || extWithDot.toLowerCase() === '.bin') {
      extWithDot = ''
    }
    return `${base}${extWithDot}`
  }
  let extWithDot = base.substring(dot)
  const name = base.substring(0, dot)
  if (source !== 1 && !isKnownExt(extWithDot.substring(1)) && mime !== '') {
    const mimeExt = extOfMime(mime)
    if (mimeExt !== null && mimeExt.toLowerCase() !== 'bin' &&
      mimeExt.toLowerCase() !== extWithDot.substring(1).toLowerCase()) {
      extWithDot = `.${mimeExt}`
    }
  }
  return `${name}${extWithDot}`
}

// ===== l5.a / l5.c：data: URL 采样解码与嗅探（下载弹窗 V1/q3 用） =====

// l5.a.a 出参 iArr[0]（实际消耗长度）的类替代
export class DataSegment {
  bytes: Uint8Array = new Uint8Array(0)
  consumed: number = 0
}

// l5.a.g：URLDecoder 解码（%XX 且 '+'→空格），base64 场景把空格还原成 '+' 并去换行
function decodeUrlSegment(str: string, base64: boolean): string {
  let decoded: string
  try {
    decoded = decodeURIComponent(str.split('+').join(' '))
  } catch (error) {
    return str
  }
  if (base64) {
    decoded = decoded.split(' ').join('+').split('\r\n').join('').split('\n').join('')
  }
  return decoded
}

// l5.a.a：data: 负载采样解码——%尾修剪 → %解码 → base64 失败逐字重试修剪（≤min(len-4,12) 次）
function decodeDataSegment(input: string, base64: boolean): DataSegment {
  const result = new DataSegment()
  if (input === '') {
    return result
  }
  let str = input
  let length = str.length
  const pct = str.lastIndexOf('%')
  if (pct > 0) {
    let index = pct
    while (index >= 1 && str.charAt(index - 1) === '%') {
      index--
    }
    if (index === 0) {
      index = -1
    }
    if (index > 0) {
      length -= str.length - index
      str = str.substring(0, index)
    }
  }
  if (str.indexOf('%') >= 0) {
    str = decodeUrlSegment(str, base64)
  }
  let retry = Math.min(str.length - 4, 12)
  if (base64) {
    do {
      let decoded: Uint8Array | null = null
      try {
        const bytes = new util.Base64Helper().decodeSync(str)
        if (bytes.length > 0) {
          decoded = bytes
        }
      } catch (error) {
        decoded = null
      }
      if (decoded !== null) {
        result.bytes = decoded
        retry = 0
      } else {
        retry--
        length--
        str = str.substring(0, str.length - 1)
      }
    } while (retry > 0)
  } else {
    result.bytes = new util.TextEncoder().encodeInto(str)
  }
  result.consumed = length
  return result
}

// l5.a.b：data: URL 大小估算——采样解码，decoded.len × floor(总长/采样消耗长)
export function dataUrlSizeEstimate(url: string): number {
  if (!url.startsWith('data:')) {
    return 0
  }
  const comma = url.indexOf(',')
  if (comma < 0) {
    return 0
  }
  const base64 = url.indexOf(';base64') > 0
  const length = url.length - comma - 1
  const sample = url.substring(comma + 1, Math.min(comma + 257, url.length))
  if (sample === '') {
    return 0
  }
  const decoded = decodeDataSegment(sample, base64)
  if (decoded.consumed <= 0) {
    return 0
  }
  return decoded.bytes.length * Math.floor(length / decoded.consumed)
}

// l5.a.c(mime, null)：randomUUID 去横线 + [.扩展名]
export function dataUrlRandomName(mime: string): string {
  const ext = extOfMime(mime)
  const uuid = util.generateRandomUUID(false).split('-').join('')
  return ext === null ? uuid : `${uuid}.${ext}`
}

// l5.a.d：data: URL MIME 嗅探——声明的 mime 非空且非 octet-stream 直接用；否则前 144 字符魔数 + svg
export function sniffDataUrlMime(url: string): string {
  if (!url.startsWith('data:')) {
    return ''
  }
  const base64Idx = url.indexOf(';base64,')
  const base64 = base64Idx > 0
  let start = 0
  let declared = ''
  if (base64Idx > 0) {
    declared = url.substring(5, base64Idx).trim()
    start = base64Idx + 8
  } else {
    const comma = url.indexOf(',')
    if (comma < 0) {
      return ''
    }
    declared = url.substring(5, comma).trim()
    start = comma + 1
  }
  if (declared !== '' && declared !== 'application/octet-stream') {
    return declared
  }
  const sample = url.substring(start, Math.min(start + 144, url.length)).trim()
  const sniffed = sniffMagic(decodeDataSegment(sample, base64).bytes)
  if (sniffed !== '') {
    return sniffed
  }
  if (sample.includes('<svg ') || sample.includes('<SVG ') ||
    sample.includes('%3Csvg') || sample.includes('%3CSVG')) {
    return 'image/svg+xml'
  }
  return ''
}

// l5.c.d：前 4 字节魔数嗅探（JPEG/PNG/GIF/TIFF/BMP/ZIP/RAR）
export function sniffMagic(data: Uint8Array): string {
  if (data.length === 0) {
    return ''
  }
  let hex = ''
  const count = Math.min(4, data.length)
  for (let i = 0; i < count; i++) {
    const value = (data[i] & 0xFF).toString(16).toUpperCase()
    hex += value.length < 2 ? `0${value}` : value
  }
  if (hex.includes('FFD8FF')) {
    return 'image/jpeg'
  }
  if (hex.includes('89504E47')) {
    return 'image/png'
  }
  if (hex.includes('47494638')) {
    return 'image/gif'
  }
  if (hex.includes('49492A00')) {
    return 'image/tiff'
  }
  if (hex.includes('424D')) {
    return 'image/bmp'
  }
  if (hex.includes('504B0304')) {
    return 'application/zip'
  }
  if (hex.includes('52617221')) {
    return 'application/x-rar-compressed'
  }
  return ''
}

// Content-Range 总长解析
function totalFromContentRange(range: string): number {
  if (range === '') {
    return -1
  }
  const body = range.substring(6)
  const slash = body.indexOf('/')
  const dash = body.indexOf('-')
  if (slash > 0) {
    const after = body.substring(slash + 1)
    if (after !== '*') {
      return parseLong(after)
    }
  }
  if (!body.startsWith('*') && dash > 0) {
    const before = body.substring(0, dash)
    const endText = slash > 0 ? body.substring(dash + 1, slash) : body.substring(dash + 1)
    const total = parseLong(endText) - parseLong(before) + 1
    return total < 0 ? -1 : total
  }
  return -1
}

// ===== g5.a：分块 =====
class EngineChunk {
  id: number
  taskId: number
  start: number
  length: number
  downloaded: number
  speed: number

  constructor(id: number, taskId: number, start: number, length: number, downloaded: number) {
    this.id = id
    this.taskId = taskId
    this.start = start
    this.length = length
    this.downloaded = downloaded
    this.speed = 0
  }
}

// ===== g5.c：任务（镜像 downloads 行） =====
class EngineTask {
  rec: DownloadRec
  chunks: EngineChunk[] = []
  // flags 位：1=支持断点续传(v) 2=已探测(u) 4=允许按类型改名(T)
  flags: number
  threads: number
  headers: Record<string, string> = {}

  constructor(rec: DownloadRec) {
    this.rec = rec
    this.flags = rec.flags
    this.threads = rec.chunks > 0 ? rec.chunks : 1
    if (rec.header !== '') {
      try {
        const parsed: object = JSON.parse(rec.header)
        const record = parsed as Record<string, string>
        const keys = Object.keys(record)
        for (let i = 0; i < keys.length; i++) {
          this.headers[keys[i]] = record[keys[i]]
        }
      } catch (error) {
      }
    }
  }

  isResumable(): boolean {
    return (this.flags & 1) === 1
  }

  setResumable(value: boolean): void {
    if (value) {
      this.flags |= 1
    } else {
      this.flags &= ~1
    }
  }

  isProbed(): boolean {
    return (this.flags & 2) === 2
  }

  setProbed(value: boolean): void {
    if (value) {
      this.flags |= 2
    } else {
      this.flags &= ~2
    }
  }

  canRename(): boolean {
    return (this.flags & 4) === 4
  }

  setRename(value: boolean): void {
    if (value) {
      this.flags |= 4
    } else {
      this.flags &= ~4
    }
  }

  // g5.c.X()：MIME 未知（m1.A3 图片保存注入，flag 16）
  isMimeUnknown(): boolean {
    return (this.flags & 16) === 16
  }

  headerOf(key: string): string {
    const keys = Object.keys(this.headers)
    for (let i = 0; i < keys.length; i++) {
      if (keys[i].toLowerCase() === key.toLowerCase()) {
        return this.headers[keys[i]]
      }
    }
    return ''
  }

  setHeader(key: string, value: string): void {
    const keys = Object.keys(this.headers)
    for (let i = 0; i < keys.length; i++) {
      if (keys[i].toLowerCase() === key.toLowerCase()) {
        this.headers[keys[i]] = value
        return
      }
    }
    this.headers[key] = value
  }

  // ArkTS 禁用 delete，按 key 移除请求头
  removeHeader(key: string): void {
    const keys = Object.keys(this.headers)
    const next: Record<string, string> = {}
    for (let i = 0; i < keys.length; i++) {
      if (keys[i].toLowerCase() !== key.toLowerCase()) {
        next[keys[i]] = this.headers[keys[i]]
      }
    }
    this.headers = next
  }

  downloadedSize(): number {
    let sum = 0
    for (let i = 0; i < this.chunks.length; i++) {
      sum += this.chunks[i].downloaded
    }
    return sum
  }

  headerJson(): string {
    return JSON.stringify(this.headers)
  }
}

// 响应头取值（headersReceive 回调对象大小写不敏感）
export function headerValue(headers: Record<string, string>, key: string): string {
  const keys = Object.keys(headers)
  for (let i = 0; i < keys.length; i++) {
    if (keys[i].toLowerCase() === key.toLowerCase()) {
      return headers[keys[i]]
    }
  }
  return ''
}

// Long.parseLong——格式非法/越界返回 -1（'' 视为缺失而非 0）
export function parseLong(value: string): number {
  const trimmed = value.trim()
  if (!/^[+-]?\d+$/.test(trimmed)) {
    return -1
  }
  const num = Number(trimmed)
  if (!Number.isFinite(num) || num > 9223372036854775807 || num < -9223372036854775808) {
    return -1
  }
  return num
}

// m5.e：相对 Location 解析为绝对地址（协议相对 //、根相对 /、目录相对）
function resolveLocation(base: string, location: string): string {
  const trimmed = location.trim()
  if (trimmed === '') {
    return ''
  }
  if (trimmed.startsWith('http://') || trimmed.startsWith('https://')) {
    return trimmed
  }
  const schemeIndex = base.indexOf('://')
  if (schemeIndex < 0) {
    return ''
  }
  const scheme = base.substring(0, schemeIndex)
  if (trimmed.startsWith('//')) {
    return `${scheme}:${trimmed}`
  }
  const authorityEnd = base.indexOf('/', schemeIndex + 3)
  const origin = authorityEnd < 0 ? base : base.substring(0, authorityEnd)
  if (trimmed.startsWith('/')) {
    return `${origin}${trimmed}`
  }
  const noQuery = base.split('#')[0].split('?')[0]
  const dirEnd = noQuery.lastIndexOf('/')
  if (dirEnd < 0) {
    return `${origin}/${trimmed}`
  }
  return `${noQuery.substring(0, dirEnd + 1)}${trimmed}`
}

function sleep(ms: number): Promise<void> {
  return new Promise<void>((resolve: () => void) => {
    setTimeout(resolve, ms)
  })
}

// i5.b:88-94 + m5.d.e()：每请求实时取网页 Cookie（失败返回空，回退任务快照）
export function freshWebCookie(url: string): string {
  try {
    return webview.WebCookieManager.fetchCookieSync(url)
  } catch (error) {
    return ''
  }
}

// ===== m5.d：分块下载器 =====
class ChunkDownloader {
  private task: EngineTask
  private chunk: EngineChunk
  private runner: TaskRunner
  private cancelled: boolean = false
  private speedLastTime: number = 0
  private speedLastBytes: number = 0
  private persistLastTime: number = 0
  private persistLastBytes: number = 0
  private settleRequest: ((err: DownloadErr | null) => void) | null = null

  constructor(task: EngineTask, chunk: EngineChunk, runner: TaskRunner) {
    this.task = task
    this.chunk = chunk
    this.runner = runner
  }

  cancel(): void {
    this.cancelled = true
    const settle = this.settleRequest
    this.settleRequest = null
    if (settle !== null) {
      settle(DownloadErr.make(1))
    }
  }

  async run(): Promise<DownloadErr | null> {
    // m5.d.f()：分块已完成直接成功
    if (this.chunk.length > 0 && this.chunk.downloaded === this.chunk.length) {
      return null
    }
    if (!this.task.isResumable()) {
      this.chunk.downloaded = 0
    }
    this.speedLastTime = Date.now()
    this.speedLastBytes = this.chunk.downloaded
    this.persistLastTime = Date.now()
    this.persistLastBytes = this.chunk.downloaded
    this.runner.addChunkDownloader(this)
    const result = await this.doRequest()
    this.runner.removeChunkDownloader(this)
    return result
  }

  // m5.d.g()+j()：发起带 Range 的流式请求并落盘
  private async doRequest(): Promise<DownloadErr | null> {
    if (!connection.hasDefaultNet()) {
      return DownloadErr.make(32)
    }
    const resuming = this.chunk.downloaded > 0
    const session = http.createHttp()
    this.runner.addSession(session)
    const headers: Record<string, string> = {}
    const taskHeaders = Object.keys(this.task.headers)
    for (let i = 0; i < taskHeaders.length; i++) {
      headers[taskHeaders[i]] = this.task.headers[taskHeaders[i]]
    }
    headers['Accept-Encoding'] = 'identity'
    headers['Connection'] = 'close'
    const freshCookie = freshWebCookie(this.task.rec.url)
    if (freshCookie !== '') {
      headers['Cookie'] = freshCookie
    }
    if (this.chunk.length > 0) {
      headers['Range'] = `bytes=${this.chunk.start + this.chunk.downloaded}-${this.chunk.start + this.chunk.length - 1}`
      const etag = this.task.headerOf('ETag')
      if (resuming && etag !== '') {
        headers['If-Match'] = etag
      }
    }
    const finished: Promise<DownloadErr | null> = new Promise<DownloadErr | null>((resolve: (v: DownloadErr | null) => void) => {
      let responseHeaders: Record<string, string> = {}
      let resolved = false
      const finish = (err: DownloadErr | null): void => {
        if (!resolved) {
          resolved = true
          this.settleRequest = null
          resolve(err)
        }
      }
      this.settleRequest = finish
      session.on('headersReceive', (header: Object) => {
        responseHeaders = header as Record<string, string>
      })
      session.on('dataReceive', (data: ArrayBuffer) => {
        if (this.cancelled || this.runner.isCancelled()) {
          session.destroy()
          return
        }
        const err = this.writeData(data, responseHeaders)
        if (err !== null) {
          session.destroy()
          finish(err)
        }
      })
      session.on('dataEnd', () => {
        const err = this.verifyDone(responseHeaders)
        finish(err)
      })
      const options: http.HttpRequestOptions = {
        method: http.RequestMethod.GET,
        header: headers,
        expectDataType: http.HttpDataType.ARRAY_BUFFER,
        readTimeout: 20000,
        connectTimeout: 20000
      }
      session.requestInStream(this.task.rec.url, options).then((code: number) => {
        if (resolved) {
          return
        }
        // m5.d.a.c()：206=续传成功；200=仅允许非续传场景，否则 24 不可续传
        if (code !== 200 && code !== 206) {
          finish(DownloadErr.httpError(code, ''))
          return
        }
        if (code === 200 && resuming) {
          finish(DownloadErr.make(24))
          return
        }
        if (code === 200 && this.chunk.length > 0 && !this.task.isResumable() && this.chunk.start > 0) {
          finish(DownloadErr.make(24))
          return
        }
      }).catch((error: BusinessError) => {
        if (this.cancelled || this.runner.isCancelled()) {
          finish(DownloadErr.make(1))
          return
        }
        finish(this.mapHttpError(error))
      })
    })
    const err = await finished
    this.runner.removeSession(session)
    session.destroy()
    if (err !== null) {
      return err
    }
    if (this.cancelled || this.runner.isCancelled()) {
      return DownloadErr.make(1)
    }
    return null
  }

  // m5.d.j()：Content-Length 校验（无 Range 且响应非 Connection: close/chunked 时学习总长）
  private verifyLength(responseHeaders: Record<string, string>): DownloadErr | null {
    const contentLength = parseLong(headerValue(responseHeaders, 'Content-Length'))
    const mayLearn = this.chunk.length <= 0 && this.chunk.start === 0 &&
      headerValue(responseHeaders, 'Transfer-Encoding') === '' &&
      headerValue(responseHeaders, 'Connection').toLowerCase() !== 'close'
    if (contentLength < 0 && mayLearn) {
      return DownloadErr.make(24)
    }
    if (this.chunk.length > 0 && contentLength > this.chunk.length - this.chunk.downloaded) {
      return DownloadErr.make(24)
    }
    if (mayLearn && contentLength > 0) {
      this.chunk.length = contentLength
    } else if (mayLearn) {
      return DownloadErr.make(24)
    }
    return null
  }

  private writeData(data: ArrayBuffer, responseHeaders: Record<string, string>): DownloadErr | null {
    if (this.chunk.length <= 0 && this.chunk.start === 0) {
      // 首块响应若能从 Content-Range 解析出总大小，回填切回真实进度条
      const rangeTotal = totalFromContentRange(headerValue(responseHeaders, 'Content-Range'))
      if (rangeTotal > 0) {
        this.chunk.length = rangeTotal
        this.task.rec.size = rangeTotal
      } else {
        const learnErr = this.verifyLength(responseHeaders)
        if (learnErr !== null) {
          return learnErr
        }
      }
    }
    const err = this.runner.writeChunk(this.chunk, data)
    if (err !== null) {
      return err
    }
    this.chunk.downloaded += data.byteLength
    this.trackProgress(false)
    return null
  }

  private verifyDone(responseHeaders: Record<string, string>): DownloadErr | null {
    this.trackProgress(true)
    if (this.chunk.length <= 0 || Math.abs(this.chunk.downloaded - this.chunk.length) <= 1) {
      return null
    }
    return DownloadErr.make(31)
  }

  // m5.d.k()：速度平滑 + 周期持久化/上报
  private trackProgress(final: boolean): void {
    const now = Date.now()
    const bytes = this.chunk.downloaded
    const sinceSpeed = now - this.speedLastTime
    if (sinceSpeed > 500) {
      let speed = Math.floor((bytes - this.speedLastBytes) * 1000 / sinceSpeed)
      if (this.chunk.speed !== 0) {
        speed = Math.floor((this.chunk.speed * 3 + speed) / 4)
      }
      this.chunk.speed = speed
      this.speedLastTime = now
      this.speedLastBytes = bytes
    }
    if (now - this.persistLastTime <= 1000 && !final) {
      return
    }
    this.persistLastBytes = bytes
    this.persistLastTime = now
    this.runner.onChunkProgress(this.chunk, final)
  }

  // m5.d.e()：IOException 映射——SocketTimeout→23、Interrupted(取消)→1、UnknownHost→21、其余→20
  // （m5.h.h()：message 取 h.b() 文案，不带异常消息）
  private mapHttpError(error: BusinessError): DownloadErr {
    if (error.code === 2300028) {
      return DownloadErr.make(23)
    }
    if (error.code === 2300006) {
      return DownloadErr.make(21)
    }
    return DownloadErr.make(20)
  }
}

// ===== m5.e：任务执行器（探测→分块→聚合） =====
class TaskRunner {
  private task: EngineTask
  private engine: DownloadEngine
  private cancelled: boolean = false
  private sessions: http.HttpRequest[] = []
  private chunkDownloaders: ChunkDownloader[] = []
  private file: fileIo.File | null = null
  private completion: Promise<void> | null = null

  constructor(task: EngineTask, engine: DownloadEngine) {
    this.task = task
    this.engine = engine
  }

  taskRecord(): EngineTask {
    return this.task
  }

  isCancelled(): boolean {
    return this.cancelled
  }

  cancel(): void {
    this.cancelled = true
    const downloaders = this.chunkDownloaders.slice()
    for (let i = 0; i < downloaders.length; i++) {
      downloaders[i].cancel()
    }
    for (let i = 0; i < this.sessions.length; i++) {
      this.sessions[i].destroy()
    }
  }

  addChunkDownloader(downloader: ChunkDownloader): void {
    if (this.chunkDownloaders.indexOf(downloader) < 0) {
      this.chunkDownloaders.push(downloader)
    }
  }

  removeChunkDownloader(downloader: ChunkDownloader): void {
    const index = this.chunkDownloaders.indexOf(downloader)
    if (index >= 0) {
      this.chunkDownloaders.splice(index, 1)
    }
  }

  setCompletion(completion: Promise<void>): void {
    this.completion = completion
  }

  async cancelAndWait(): Promise<void> {
    this.cancel()
    if (this.completion !== null) {
      await this.completion
    }
  }

  addSession(session: http.HttpRequest): void {
    this.sessions.push(session)
  }

  removeSession(session: http.HttpRequest): void {
    const index = this.sessions.indexOf(session)
    if (index >= 0) {
      this.sessions.splice(index, 1)
    }
  }

  // k5.c 写入：定位写分块数据
  writeChunk(chunk: EngineChunk, data: ArrayBuffer): DownloadErr | null {
    try {
      if (this.file === null) {
        return DownloadErr.make(12)
      }
      fileIo.writeSync(this.file.fd, data, { offset: Math.floor(chunk.start + chunk.downloaded) })
      return null
    } catch (error) {
      return DownloadErr.make(12)
    }
  }

  // m5.d.k() 持久化回调
  onChunkProgress(chunk: EngineChunk, final: boolean): void {
    this.task.rec.received = this.task.downloadedSize()
    let speed = 0
    for (let i = 0; i < this.task.chunks.length; i++) {
      speed += this.task.chunks[i].speed
    }
    this.task.rec.speed = speed
    this.task.rec.updatedAt = Date.now()
    this.engine.persistChunk(chunk)
    this.engine.persistTask(this.task)
    this.engine.notifyTaskChanged(this.task)
    if (final) {
      this.engine.persistChunk(chunk)
    }
  }

  // m5.e.call()：主流程
  async run(): Promise<void> {
    const task = this.task
    let err: DownloadErr | null = null
    if (engineStateIsCompleted(task.rec.state) || engineStateIsFailed(task.rec.state)) {
      // m5.e.call()：已完成/失败任务重复调度静默返回，不触发持久化/监听/通知
      return
    }
    if (!task.isProbed()) {
      this.engine.setTaskState(task, ENGINE_STATE_PROBING)
      err = await this.probe()
    }
    if (err === null) {
      this.engine.setTaskState(task, ENGINE_STATE_DOWNLOADING)
      this.openFile()
      err = await this.execute()
      if (err !== null && err.code !== 1 && !this.cancelled) {
      // 任意首错后调整标记：24/416 且非可续传单线程时，切换为不可续传单线程；
        // 4xx 且非单线程→单线程
        if ((err.code === 24 || err.code === 416) && !(task.isResumable() && task.threads === 1)) {
          task.setResumable(false)
          task.threads = 1
        } else if (err.code >= 400 && err.code < 500 && task.threads !== 1) {
          task.threads = 1
        }
        // 非取消错误清分块并重试一次
        this.closeFile()
        await this.engine.clearChunks(task)
        await sleep(1000)
        this.openFile()
        err = await this.execute()
      }
      this.closeFile()
    }
    if (err === null) {
      this.engine.setTaskState(task, ENGINE_STATE_COMPLETED)
      await this.engine.onTaskCompleted(task)
      return
    }
    if (err.code === 1) {
      this.engine.setTaskState(task, ENGINE_STATE_PAUSED)
    } else if (err.code === 32) {
      this.engine.setTaskState(task, ENGINE_STATE_WAIT_RETRY)
    } else {
      task.rec.errorMessage = err.message
      this.engine.setTaskState(task, ENGINE_STATE_FAILED)
    }
    this.engine.onTaskFinished(task, err)
  }

  private openFile(): void {
    try {
      if (!fileIo.accessSync(this.task.rec.path)) {
        this.file = fileIo.openSync(this.task.rec.path,
          fileIo.OpenMode.READ_WRITE | fileIo.OpenMode.CREATE | fileIo.OpenMode.TRUNC)
      } else {
        this.file = fileIo.openSync(this.task.rec.path, fileIo.OpenMode.READ_WRITE)
      }
    } catch (error) {
      this.file = null
    }
  }

  private closeFile(): void {
    if (this.file !== null) {
      try {
        fileIo.closeSync(this.file)
      } catch (error) {
      }
      this.file = null
    }
  }

  // m5.e.j()：探测——Referer×UA 候选回退循环，每候选 T(strT) 重置起始 URL；
  // 任一候选命中（q() 匹配）即保存生效 Referer/UA（w() 语义，空=移除）并完成探测；
  // 错误 1/21 立即返回；全部候选耗尽返回最后一次错误
  private async probe(): Promise<DownloadErr | null> {
    if (!connection.hasDefaultNet()) {
      return DownloadErr.make(32)
    }
    const task = this.task
    const startUrl = task.rec.url
    // Referer 候选（o()=headers.Referer）：无→[无, 主URL]；==主→[主, 无]；否则→[备用, 主URL, 无]
    const referer = task.headerOf('Referer')
    let refererCandidates: string[] = []
    if (referer === '') {
      refererCandidates = ['', task.rec.url]
    } else if (referer === task.rec.url) {
      refererCandidates = [referer, '']
    } else {
      refererCandidates = [referer, task.rec.url, '']
    }
    // UA 候选（headers.User-Agent）：有→[任务UA, 无]；无→[无]
    const taskUa = task.headerOf('User-Agent')
    const uaCandidates: string[] = taskUa === '' ? [''] : [taskUa, '']
    let lastErr: DownloadErr | null = null
    for (let uaIdx = 0; uaIdx < uaCandidates.length; uaIdx++) {
      for (let refIdx = 0; refIdx < refererCandidates.length; refIdx++) {
        if (this.cancelled) {
          return DownloadErr.make(1)
        }
        const refererValue = refererCandidates[refIdx]
        const uaValue = uaCandidates[uaIdx]
        // m5.e.j()：T(strT) 每候选重置起始 URL
        task.rec.url = startUrl
        lastErr = await this.probeOnce(refererValue, uaValue)
        if (this.cancelled) {
          return DownloadErr.make(1)
        }
        if (lastErr === null) {
          // m5.e.q() w()：保存生效候选（空值=移除请求头）
          if (refererValue !== '') {
            task.setHeader('Referer', refererValue)
          } else {
            task.removeHeader('Referer')
          }
          if (uaValue !== '') {
            task.setHeader('User-Agent', uaValue)
          } else {
            task.removeHeader('User-Agent')
          }
          return null
        }
        // m5.e.j()：取消/域名解析失败不换候选
        if (lastErr.code === 1 || lastErr.code === 21) {
          return lastErr
        }
      }
    }
    return lastErr
  }

  // m5.e.a + i5.b：单候选探测请求链——重定向行内跟随（≤4 次请求，第 4 次仍重定向 → 25）；
  // 每跳 f() 复制任务头（排除 Referer/UA）+ 候选值 + 实时 Cookie；超时 20000；
  // 最终响应 q() 匹配即应用并断开（i5.b getResponseCode 头到达即 disconnect，响应体从不消费）
  private async probeOnce(referer: string, ua: string): Promise<DownloadErr | null> {
    const task = this.task
    for (let hop = 0; hop < 4; hop++) {
      if (this.cancelled) {
        return DownloadErr.make(1)
      }
      const headers: Record<string, string> = {}
      const taskHeaders = Object.keys(task.headers)
      for (let i = 0; i < taskHeaders.length; i++) {
        const key = taskHeaders[i]
        if (key.toLowerCase() !== 'referer' && key.toLowerCase() !== 'user-agent') {
          headers[key] = task.headers[key]
        }
      }
      headers['Accept-Encoding'] = 'identity'
      const freshCookie = freshWebCookie(task.rec.url)
      if (freshCookie !== '') {
        headers['Cookie'] = freshCookie
      }
      if (referer !== '') {
        headers['Referer'] = referer
      }
      if (ua !== '') {
        headers['User-Agent'] = ua
      }
      const session = http.createHttp()
      this.addSession(session)
      let responseHeaders: Record<string, string> = {}
      let sawHeaders = false
      let received = 0
      const gotHeaders: Promise<boolean> = new Promise<boolean>((resolve: (v: boolean) => void) => {
        session.on('headersReceive', (header: Object) => {
          responseHeaders = header as Record<string, string>
          sawHeaders = true
          resolve(true)
        })
      })
      // 类型不匹配时限量续读响应体取状态码（平台头阶段无状态码），128KB 封顶
      session.on('dataReceive', (data: ArrayBuffer) => {
        received += data.byteLength
        if (received > 131072) {
          session.destroy()
        }
      })
      const options: http.HttpRequestOptions = {
        method: http.RequestMethod.GET,
        header: headers,
        expectDataType: http.HttpDataType.ARRAY_BUFFER,
        readTimeout: 20000,
        connectTimeout: 20000,
        maxRedirects: 0
      }
      const result: Promise<number> = session.requestInStream(task.rec.url, options)
      // 头到达或请求结束（失败）都放行，避免挂起
      const settled: Promise<boolean> = result.then((): boolean => true, (): boolean => true)
      await Promise.race([gotHeaders, settled])
      if (!sawHeaders) {
        this.removeSession(session)
        session.destroy()
        if (this.cancelled) {
          return DownloadErr.make(1)
        }
        try {
          await result
          return DownloadErr.make(20)
        } catch (error) {
          if (this.cancelled) {
            return DownloadErr.make(1)
          }
          return this.mapProbeError(error as BusinessError)
        }
      }
      const location = headerValue(responseHeaders, 'Location')
      if (location !== '') {
        this.removeSession(session)
        session.destroy()
        if (this.cancelled) {
          return DownloadErr.make(1)
        }
        if (hop === 3) {
          // i5.b：第 4 次请求仍重定向（i10 将达 5）→ 错误 25
          return DownloadErr.make(25)
        }
        const next = resolveLocation(task.rec.url, location)
        if (next === '') {
          // i5.b：new URL(base, spec) 失败 → IOException → e() → 错误 20
          return DownloadErr.make(20)
        }
        // i5.b 回调 b()：跟随重定向更新任务 URL
        task.rec.url = next
        continue
      }
      // m5.e.a.c()：最终响应应用探测结果
      const matched = this.applyProbeResult(responseHeaders)
      if (matched) {
        this.removeSession(session)
        session.destroy()
        task.setProbed(true)
        return null
      }
      // q() 不匹配：续读取状态码——200/206 → h.f(20)；其余 → h.i(code)；
      // 128KB 封顶 destroy 后按请求失败映射（≈20）
      try {
        const code = await result
        this.removeSession(session)
        session.destroy()
        if (this.cancelled) {
          return DownloadErr.make(1)
        }
        if (code === 200 || code === 206) {
          return DownloadErr.make(20)
        }
        return DownloadErr.httpError(code, '')
      } catch (error) {
        this.removeSession(session)
        session.destroy()
        if (this.cancelled) {
          return DownloadErr.make(1)
        }
        return this.mapProbeError(error as BusinessError)
      }
    }
    return DownloadErr.make(25)
  }

  // m5.e.a.e()：IOException 映射——SocketTimeout→23、Interrupted(取消)→1、UnknownHost→21、其余→20
  private mapProbeError(error: BusinessError): DownloadErr {
    if (error.code === 2300028) {
      return DownloadErr.make(23)
    }
    if (error.code === 2300006) {
      return DownloadErr.make(21)
    }
    return DownloadErr.make(20)
  }

  // m5.e.q()：应用探测结果（修正 MIME/文件名/总长/续传判定/ETag/线程数）；false=类型与任务不匹配
  private applyProbeResult(responseHeaders: Record<string, string>): boolean {
    const task = this.task
    let contentType = headerValue(responseHeaders, 'Content-Type')
    if (contentType !== '') {
      const semi = contentType.indexOf(';')
      if (semi >= 0) {
        contentType = contentType.substring(0, semi)
      }
      // m5.e.q()：无论有无 ';' 一律 trim + 小写
      contentType = contentType.trim().toLowerCase()
    }
    let ext = extOfMime(contentType)
    if (contentType === '' || contentType === 'application/octet-stream') {
      const disposition = headerValue(responseHeaders, 'Content-Disposition')
      const guessed = guessFileName(task.rec.url, disposition, '')
      const dot = guessed.lastIndexOf('.')
      if (dot >= 0) {
        ext = guessed.substring(dot + 1)
        contentType = mimeOfExt(ext, contentType)
      }
    }
    const html = looksLikeHtml(contentType, ext === null ? '' : ext)
    // m5.e.q()：!X() 且 html 判定与任务 MIME 不一致 → false 换下一候选
    if (!task.isMimeUnknown() && html !== (task.rec.mime === 'text/html')) {
      return false
    }
    // 修正文件名（V() 且 MIME 有变）：换扩展名并回写任务 MIME（K()+J()）
    if (task.canRename() && contentType !== '' && task.rec.mime.toLowerCase() !== contentType) {
      let name = this.baseName()
      if (ext !== null && ext !== '' && ext !== 'bin') {
        const dot = name.lastIndexOf('.')
        if (dot >= 0) {
          name = `${name.substring(0, dot + 1)}${ext}`
        } else {
          name = `${name}.${ext}`
        }
      }
      task.rec.path = `${this.engine.saveDirOf()}/${name}`
      task.rec.mime = contentType
    } else if (task.isMimeUnknown()) {
      // m5.e.q()：X() 时回写真实 MIME（缺失回退 octet-stream）
      task.rec.mime = contentType !== '' ? contentType : 'application/octet-stream'
    }
    let total = parseLong(headerValue(responseHeaders, 'Content-Length'))
    if (headerValue(responseHeaders, 'Transfer-Encoding') !== '') {
      total = -1
    }
    if (total === -1) {
      total = totalFromContentRange(headerValue(responseHeaders, 'Content-Range'))
    }
    // m5.e.q():456：Accept-Ranges: bytes 或存在 Content-Range 才判可续传（即使 206）
    const acceptRanges = headerValue(responseHeaders, 'Accept-Ranges').toLowerCase() === 'bytes' ||
      headerValue(responseHeaders, 'Content-Range') !== ''
    task.setResumable(acceptRanges)
    if (html) {
      total = -1
      task.setResumable(false)
    }
    task.rec.size = total
    const etag = headerValue(responseHeaders, 'ETag')
    if (etag !== '') {
      task.setHeader('ETag', etag)
    }
    if (task.rec.size <= 0 || !task.isResumable()) {
      task.threads = 1
      task.setResumable(false)
    } else {
      task.threads = Math.min(Math.max(1, task.threads),
        Math.max(1, Math.ceil(task.rec.size / 1048576)))
    }
    return true
  }

  private baseName(): string {
    const path = this.task.rec.path
    const slash = path.lastIndexOf('/')
    return slash >= 0 ? path.substring(slash + 1) : path
  }

  // m5.e.i()+n()+r()
  private async execute(): Promise<DownloadErr | null> {
    if (this.cancelled) {
      return DownloadErr.make(1)
    }
    const task = this.task
    // n()：优先读库中分块，否则生成
    let chunks = await this.engine.loadChunks(task)
    if (chunks === null || chunks.length === 0) {
      const generated = this.generateChunks()
      await this.engine.saveChunks(task, generated)
      chunks = generated
    }
    task.chunks = chunks
    task.rec.received = task.downloadedSize()
    // m5.e.r()：文件长度≠预期时无条件截断/预分配到精确总长，仅 ≤0 才重置分块
    try {
      const expected = task.isResumable() ? task.rec.size : 0
      let size = -1
      if (fileIo.accessSync(task.rec.path)) {
        size = fileIo.statSync(task.rec.path).size
      }
      if (size !== expected) {
        if (size >= 0 && size <= 0) {
          await this.engine.resetChunks(task)
          for (let i = 0; i < task.chunks.length; i++) {
            task.chunks[i].downloaded = 0
          }
        }
        // 截断/预分配（openFile 已持句柄；size<0=文件不存在，CREATE 后同样校正）
        if (this.file === null) {
          this.openFile()
        }
        if (this.file !== null) {
          if (size > expected) {
            fileIo.truncateSync(this.file.fd, expected)
          } else if (expected > 0) {
            // 稀疏写末字节预分配到精确总长（等价 setLength）
            fileIo.writeSync(this.file.fd, new ArrayBuffer(1), { offset: expected - 1 })
          }
        }
      }
    } catch (error) {
      return DownloadErr.make(12)
    }
    return this.runChunks(task.chunks.slice())
  }

  // m5.e.m()：生成分块
  private generateChunks(): EngineChunk[] {
    const task = this.task
    const list: EngineChunk[] = []
    if (task.rec.size <= 0 || !task.isResumable()) {
      list.push(new EngineChunk(0, task.rec.id, 0, 0, 0))
      return list
    }
    const per = Math.floor(task.rec.size / task.threads)
    for (let i = 0; i < task.threads; i++) {
      const start = i * per
      const length = i === task.threads - 1 ? task.rec.size - start : per
      list.push(new EngineChunk(0, task.rec.id, start, length, 0))
    }
    return list
  }

  // m5.e.h()：并发执行分块（重试预算=分块数*2，轮间 300ms）
  private async runChunks(pending: EngineChunk[]): Promise<DownloadErr | null> {
    const task = this.task
    let retries = pending.length * 2
    // 每失败一次并发减一，最低 1
    let maxConnections = pending.length
    let queue = pending
    while (queue.length > 0 && retries > 0) {
      if (this.cancelled) {
        return DownloadErr.make(1)
      }
      const batch = queue.slice(0, Math.min(maxConnections, queue.length))
      const rest = queue.slice(batch.length)
      if (batch.length === 0) {
        return DownloadErr.make(30)
      }
      const downloaders: ChunkDownloader[] = []
      for (let i = 0; i < batch.length; i++) {
        downloaders.push(new ChunkDownloader(task, batch[i], this))
      }
      const results: (DownloadErr | null)[] = await Promise.all(downloaders.map(
        (downloader: ChunkDownloader): Promise<DownloadErr | null> => downloader.run()))
      queue = rest
      let failErr: DownloadErr | null = null
      const retryQueue: EngineChunk[] = []
      for (let i = 0; i < batch.length; i++) {
        const err = results[i]
        if (err !== null) {
          retries--
          if (maxConnections > 1) {
            maxConnections--
          }
          failErr = err
          if (err.isRetryable() && !this.cancelled) {
            retryQueue.push(batch[i])
          } else {
            // 不可重试错误：取消其余分块并终止
            for (let d = 0; d < downloaders.length; d++) {
              downloaders[d].cancel()
            }
            return err
          }
        }
      }
      queue = retryQueue.concat(queue)
      if (queue.length > 0 && retries > 0) {
        await sleep(300)
      }
      if (failErr !== null && queue.length === 0) {
        return failErr
      }
    }
    if (queue.length > 0 && retries <= 0) {
      return DownloadErr.make(30)
    }
    return null
  }
}

// ===== m5.i + f5：调度器与引擎 =====
export class DownloadEngine {
  private static instance: DownloadEngine | null = null
  private db: BrowserDb = BrowserDb.getInstance()
  private runners: Map<number, TaskRunner> = new Map<number, TaskRunner>()
  private taskOperations: Map<number, Promise<void>> = new Map<number, Promise<void>>()
  private netConnection: connection.NetConnection | null = null
  private networkAvailable: boolean = true
  private appContext: common.Context | null = null
  private saveDir: string = ''
  private started: boolean = false
  private databaseReady: boolean = false
  private taskChangeListeners: ((task: DownloadRec) => void)[] = []

  static getInstance(): DownloadEngine {
    if (DownloadEngine.instance === null) {
      DownloadEngine.instance = new DownloadEngine()
    }
    return DownloadEngine.instance
  }

  init(context: common.Context): void {
    if (this.started) {
      return
    }
    this.started = true
    this.appContext = context
    this.saveDir = `${context.filesDir}/Download`
    BrowserDb.getInstance().init(context).then((): void => {
      this.databaseReady = true
      this.schedule()
    }).catch((error: BusinessError) => {
      this.databaseReady = false
      console.error(`download database initialization failed: ${error.message}`)
    })
    try {
      if (!fileIo.accessSync(this.saveDir)) {
        fileIo.mkdirSync(this.saveDir)
      }
    } catch (error) {
      console.error('create engine download dir failed')
    }
    // 原版：无网络只保留 95 等待态，网络恢复后统一重新入队。
    try {
      const conn = connection.createNetConnection()
      this.netConnection = conn
      conn.on('netAvailable', () => {
        this.networkAvailable = true
        this.schedule()
      })
      conn.on('netUnavailable', () => {
        this.networkAvailable = false
        this.pauseWaitingTasks()
      })
      conn.register(() => {
      })
    } catch (error) {
      this.networkAvailable = true
      console.error('register engine net connection failed')
    }
  }

  saveDirOf(): string {
    return this.saveDir
  }

  addTaskChangeListener(listener: (task: DownloadRec) => void): void {
    if (this.taskChangeListeners.indexOf(listener) < 0) {
      this.taskChangeListeners.push(listener)
    }
  }

  removeTaskChangeListener(listener: (task: DownloadRec) => void): void {
    const index = this.taskChangeListeners.indexOf(listener)
    if (index >= 0) {
      this.taskChangeListeners.splice(index, 1)
    }
  }

  notifyTaskChanged(task: EngineTask): void {
    for (let i = 0; i < this.taskChangeListeners.length; i++) {
      this.taskChangeListeners[i](task.rec)
    }
  }

  // 目标文件已存在时，扩展名前自动加 `_+时间戳hex` 后缀（冲突处理）
  private conflictFreeName(fileName: string): string {
    try {
      if (!fileIo.accessSync(`${this.saveDir}/${fileName}`)) {
        return fileName
      }
    } catch (error) {
      return fileName
    }
    const suffix = `_${Date.now().toString(16)}`
    const dot = fileName.lastIndexOf('.')
    if (dot > 0) {
      return `${fileName.substring(0, dot)}${suffix}${fileName.substring(dot)}`
    }
    return `${fileName}${suffix}`
  }

  // 新建任务入库并入队（threads：新建下载弹窗 8 线程，默认单线程）
  // cookie：网页内下载接管时注入 Web Cookie，保证登录态下载
  // mime：网页下载时由 WebDownloadItem 透传，避免 MIME 空缺图标误显
  async createTask(url: string, fileName: string, referer: string, ua: string,
    threads: number = 1, cookie: string = '', mime: string = ''): Promise<number> {
    const context = this.appContext
    if (context === null) {
      throw new Error('Download engine is not initialized')
    }
    await this.db.init(context)
    this.databaseReady = true
    const rec = new DownloadRec()
    rec.url = url
    rec.path = `${this.saveDir}/${this.conflictFreeName(fileName)}`
    rec.mime = mime
    rec.size = 0
    rec.received = 0
    rec.status = DownloadStatus.Running
    rec.created = Date.now()
    rec.state = ENGINE_STATE_QUEUED
    rec.chunks = threads
    // 可续传建任务；不设改名标记
    rec.flags = 1
    rec.updatedAt = Date.now()
    const headers: Record<string, string> = {}
    if (referer !== '') {
      headers['Referer'] = referer
    }
    if (ua !== '') {
      headers['User-Agent'] = ua
    }
    if (cookie !== '') {
      headers['Cookie'] = cookie
    }
    rec.header = JSON.stringify(headers)
    const id = await this.db.insertDownload(rec)
    rec.id = id
    this.schedule()
    return id
  }

  private enqueueTaskOperation(id: number, operation: () => Promise<void>): Promise<void> {
    const previous = this.taskOperations.get(id)
    const next = (previous === undefined ? Promise.resolve() : previous.catch(() => {}))
      .then(operation)
    this.taskOperations.set(id, next)
    next.finally(() => {
      if (this.taskOperations.get(id) === next) {
        this.taskOperations.delete(id)
      }
    }).catch(() => {})
    return next
  }

  // m5.i.m()：同一任务的状态操作顺序执行，退出后再进入调度队列。
  async resumeTask(rec: DownloadRec): Promise<void> {
    await this.enqueueTaskOperation(rec.id, async (): Promise<void> => {
      const runner = this.runners.get(rec.id)
      if (runner !== undefined) {
        return
      }
      const latest = await this.db.getDownloadById(rec.id)
      if (latest === null || engineStateIsCompleted(latest.state)) {
        return
      }
      const task = new EngineTask(latest)
      if (latest.state !== ENGINE_STATE_QUEUED && latest.state !== ENGINE_STATE_WAIT_RETRY) {
        task.rec.state = ENGINE_STATE_QUEUED
        task.rec.status = statusOfState(ENGINE_STATE_QUEUED)
        task.rec.updatedAt = Date.now()
        await this.db.updateEngineTask(task.rec)
        this.notifyTaskChanged(task)
        DownloadNotifier.getInstance().notify(task.rec)
      }
      this.schedule()
    })
  }

  // 重新下载：等待旧 runner 退出后清 ETag/探测标记和分块，再重新入队。
  async restartTask(rec: DownloadRec): Promise<void> {
    await this.enqueueTaskOperation(rec.id, async (): Promise<void> => {
      const runner = this.runners.get(rec.id)
      if (runner !== undefined) {
        await runner.cancelAndWait()
      }
      const latest = await this.db.getDownloadById(rec.id)
      if (latest === null) {
        return
      }
      const task = new EngineTask(latest)
      task.removeHeader('ETag')
      task.setProbed(false)
      task.threads = 8
      task.rec.state = ENGINE_STATE_QUEUED
      task.rec.status = statusOfState(ENGINE_STATE_QUEUED)
      task.rec.received = 0
      task.rec.speed = 0
      task.rec.errorMessage = ''
      task.rec.header = task.headerJson()
      task.rec.chunks = task.threads
      task.rec.updatedAt = Date.now()
      await this.db.deleteChunks(rec.id)
      await this.db.updateEngineTask(task.rec)
      this.notifyTaskChanged(task)
      this.schedule()
    })
  }

  // m5.i.j()：取消并等待当前执行器收尾，再持久化暂停状态。
  async pauseTask(rec: DownloadRec): Promise<void> {
    await this.enqueueTaskOperation(rec.id, async (): Promise<void> => {
      const runner = this.runners.get(rec.id)
      if (runner !== undefined) {
        await runner.cancelAndWait()
        return
      }
      const latest = await this.db.getDownloadById(rec.id)
      if (latest !== null && latest.state > 0 && !engineStateIsCompleted(latest.state) &&
        !engineStateIsPaused(latest.state)) {
        const task = new EngineTask(latest)
        task.rec.state = ENGINE_STATE_PAUSED
        task.rec.status = statusOfState(ENGINE_STATE_PAUSED)
        task.rec.updatedAt = Date.now()
        await this.db.updateEngineTask(task.rec)
        this.notifyTaskChanged(task)
        DownloadNotifier.getInstance().notify(task.rec)
      }
    })
  }

  // m5.i.k()：暂停全部
  async pauseAll(): Promise<void> {
    const states = [ENGINE_STATE_QUEUED, ENGINE_STATE_PROBING, ENGINE_STATE_DOWNLOADING, ENGINE_STATE_WAIT_RETRY]
    const tasks = await this.db.listDownloadsByState(states)
    for (let i = 0; i < tasks.length; i++) {
      const runner = this.runners.get(tasks[i].id)
      if (runner !== undefined) {
        runner.cancel()
      } else {
        tasks[i].state = ENGINE_STATE_PAUSED
        tasks[i].status = statusOfState(ENGINE_STATE_PAUSED)
        await this.db.updateEngineTask(tasks[i])
      }
    }
  }

  // ===== 按 id 操作（通知栏按钮 / 下载页）=====
  async getDownloadById(id: number): Promise<DownloadRec | null> {
    await this.ensureDatabaseReady()
    return await this.db.getDownloadById(id)
  }

  private async ensureDatabaseReady(): Promise<void> {
    const context = this.appContext
    if (context === null) {
      return
    }
    await this.db.init(context)
    this.databaseReady = true
  }

  async pauseById(id: number): Promise<void> {
    const rec = await this.db.getDownloadById(id)
    if (rec !== null) {
      await this.pauseTask(rec)
    }
  }

  async resumeById(id: number): Promise<void> {
    const rec = await this.db.getDownloadById(id)
    if (rec !== null) {
      await this.resumeTask(rec)
    }
  }

  async restartById(id: number): Promise<void> {
    const rec = await this.db.getDownloadById(id)
    if (rec !== null) {
      await this.restartTask(rec)
    }
  }

  private async pauseWaitingTasks(): Promise<void> {
    // 正在运行的请求由 runner 自身收到网络错误后落入 95；断网期间禁止再次启动 95。
    return
  }

  // m5.i.o()：调度（并发上限 3；90 先于 95；组内按 created 降序）
  async schedule(): Promise<void> {
    if (this.appContext === null || !this.databaseReady || !this.networkAvailable || this.runners.size >= 3) {
      return
    }
    const states = [ENGINE_STATE_WAIT_RETRY, ENGINE_STATE_QUEUED]
    const tasks = await this.db.listDownloadsByState(states)
    // 比较器 b：state 升序（90 优先），created 降序
    tasks.sort((a: DownloadRec, b: DownloadRec): number => {
      if (a.state !== b.state) {
        return a.state < b.state ? -1 : 1
      }
      if (a.created !== b.created) {
        return a.created < b.created ? 1 : -1
      }
      return 0
    })
    for (let i = 0; i < tasks.length && this.runners.size < 3; i++) {
      if (this.runners.has(tasks[i].id)) {
        continue
      }
      const task = new EngineTask(tasks[i])
      const runner = new TaskRunner(task, this)
      this.runners.set(tasks[i].id, runner)
      const taskId = tasks[i].id
      const completion = runner.run().then(() => {
        if (this.runners.get(taskId) === runner) {
          this.runners.delete(taskId)
        }
        this.schedule()
      }).catch((error: Error) => {
        const failedTask = runner.taskRecord()
        failedTask.rec.errorMessage = error.message
        this.setTaskState(failedTask, ENGINE_STATE_FAILED)
        this.onTaskFinished(failedTask, DownloadErr.make(12))
        if (this.runners.get(taskId) === runner) {
          this.runners.delete(taskId)
        }
        this.schedule()
      })
      runner.setCompletion(completion)
    }
  }

  hasActiveTask(id: number): boolean {
    return this.runners.has(id)
  }

  // 状态流转（m5.e.p()）：持久化 + 通知
  setTaskState(task: EngineTask, state: number): void {
    if (task.rec.state === state) {
      return
    }
    task.rec.state = state
    task.rec.status = statusOfState(state)
    task.rec.updatedAt = Date.now()
    this.persistTask(task)
    this.notifyTaskChanged(task)
    DownloadNotifier.getInstance().notify(task.rec)
  }

  persistTask(task: EngineTask): void {
    task.rec.chunks = task.threads
    task.rec.flags = task.flags
    task.rec.header = task.headerJson()
    task.rec.status = statusOfState(task.rec.state)
    this.db.updateEngineTask(task.rec).catch(() => {
    })
  }

  persistChunk(chunk: EngineChunk): void {
    if (chunk.id > 0) {
      this.db.updateChunkDownloaded(chunk.id, chunk.downloaded).catch(() => {
      })
    }
  }

  async loadChunks(task: EngineTask): Promise<EngineChunk[] | null> {
    const rows = await this.db.listChunks(task.rec.id)
    if (rows.length === 0) {
      return null
    }
    const list: EngineChunk[] = []
    for (let i = 0; i < rows.length; i++) {
      list.push(new EngineChunk(rows[i][0], task.rec.id, rows[i][1], rows[i][2], rows[i][3]))
    }
    return list
  }

  async saveChunks(task: EngineTask, chunks: EngineChunk[]): Promise<void> {
    const plain: number[][] = []
    for (let i = 0; i < chunks.length; i++) {
      plain.push([chunks[i].start, chunks[i].length])
    }
    await this.db.insertChunks(task.rec.id, plain)
    const reloaded = await this.loadChunks(task)
    if (reloaded !== null) {
      for (let i = 0; i < reloaded.length && i < chunks.length; i++) {
        chunks[i].id = reloaded[i].id
      }
    }
  }

  async clearChunks(task: EngineTask): Promise<void> {
    await this.db.deleteChunks(task.rec.id)
    task.chunks = []
  }

  async resetChunks(task: EngineTask): Promise<void> {
    await this.db.resetChunks(task.rec.id)
  }

  // 任务结束回调（通知栏等）
  onTaskFinished(task: EngineTask, err: DownloadErr | null): void {
    this.persistTask(task)
    this.notifyTaskChanged(task)
    DownloadNotifier.getInstance().notify(task.rec)
  }

  // 完成：导出到用户下载目录（设置 downloadDir 时文件落用户目录、删沙箱中转、DB path 指向用户目录）
  async onTaskCompleted(task: EngineTask): Promise<void> {
    const finalPath = await DownloadPaths.exportFromSandbox(task.rec.path)
    if (finalPath !== task.rec.path) {
      task.rec.path = finalPath
    }
    try {
      this.persistTask(task)
      this.notifyTaskChanged(task)
      DownloadNotifier.getInstance().notify(task.rec)
    } catch (error) {
      console.error('persist completed download failed')
    }
  }
}
