import { http } from '@kit.NetworkKit'
import { util } from '@kit.ArkTS'
import { cryptoFramework } from '@kit.CryptoArchitectureKit'
import { AppSettings } from './Settings'
import { AppContextHolder } from './Reader'
import { BusinessError } from '@kit.BasicServicesKit'

export function webDavText(key: string): string {
  const context = AppContextHolder.getContext()
  return context === null ? key : context.resourceManager.getStringByNameSync(key)
}

export class WebDavError extends Error {
  readonly fatal: boolean
  readonly status: number

  constructor(method: string, status: number = 0, networkCode: number = 0) {
    let key = 'webdav_failure_request'
    let fatal = false
    switch (status) {
      case 401: key = 'webdav_failure_auth'; fatal = true; break
      case 403: key = 'webdav_failure_forbidden'; break
      case 404: key = 'webdav_failure_not_found'; break
      case 405: key = 'webdav_failure_method'; break
      case 407: key = 'webdav_failure_proxy'; fatal = true; break
      case 413: key = 'webdav_failure_too_large'; break
      case 423: key = 'webdav_failure_locked'; break
      case 429: key = 'webdav_failure_rate'; fatal = true; break
      case 503: key = 'webdav_failure_unavailable'; fatal = true; break
      case 507: key = 'webdav_failure_no_space'; break
    }
    if (status === 0) {
      switch (networkCode) {
        case 2300005:
        case 2300006: key = 'webdav_failure_host'; fatal = true; break
        case 2300007: key = 'webdav_failure_connection'; fatal = true; break
        case 2300028: key = 'webdav_failure_timeout'; break
        case 2300052:
        case 2300018: key = 'webdav_failure_eof'; break
        case 2300055:
        case 2300056: key = 'webdav_failure_socket'; break
        case 2300058:
        case 2300060:
        case 2300077: key = 'webdav_failure_certificate'; fatal = true; break
        case 2300035:
        case 2300059: key = 'webdav_failure_tls'; fatal = true; break
        case 2300063: key = 'webdav_failure_too_large'; break
        case 2300070: key = 'webdav_failure_no_space'; break
        case 2300078: key = 'webdav_failure_not_found'; break
        case 2300094: key = 'webdav_failure_auth'; fatal = true; break
      }
    }
    const detail = status !== 0 ? `HTTP ${status}` : networkCode !== 0 ? `${networkCode}` : ''
    super(`${webDavText(key)}${method === '' && detail === '' ? '' : ` (${method}${method !== '' && detail !== '' ? ', ' : ''}${detail})`}`)
    this.fatal = fatal
    this.status = status
  }
}

interface WebDavRemoteStat {
  path: string
  modified: number
}

// 远端文件（exists/body/etag/lastModified 原文/mtime 毫秒）
export interface RemoteFile {
  exists: boolean
  body: string
  etag: string
  lastModified: string
  mtime: number
}

function applyExtraHeaders(headers: Record<string, string>, extraHeaders?: Record<string, string>): void {
  if (extraHeaders === undefined) {
    return
  }
  const names = Object.keys(extraHeaders)
  for (let i = 0; i < names.length; i++) {
    const name = names[i]
    headers[name] = extraHeaders[name]
  }
}

function readResponseHeader(response: http.HttpResponse, name: string): string {
  const header = response.header as Record<string, string>
  const lower = name.toLowerCase()
  for (const key of Object.keys(header)) {
    if (key.toLowerCase() === lower && typeof header[key] === 'string') {
      return header[key]
    }
  }
  return ''
}

function parseHttpDateMs(text: string): number {
  if (text === '') {
    return 0
  }
  const parsed = Date.parse(text)
  return Number.isNaN(parsed) ? 0 : parsed
}

interface WebDavDigestChallenge {
  realm: string
  nonce: string
  qop: string
  algorithm: string
  opaque: string
}

export class WebDavClient {
  private static instance: WebDavClient | null = null

  static getInstance(): WebDavClient {
    if (WebDavClient.instance === null) {
      WebDavClient.instance = new WebDavClient()
    }
    return WebDavClient.instance
  }

  private identity: string = ''

  private currentIdentity(): string {
    const s = AppSettings.getInstance()
    return JSON.stringify([this.baseUrl(), this.basePath(), s.webdavUser])
  }

  beginSync(): void {
    this.identity = this.currentIdentity()
  }

  endSync(): void {
    this.identity = ''
  }

  checkIdentity(): void {
    if (this.identity !== '' && this.currentIdentity() !== this.identity) {
      throw new Error('WebDAV account changed during sync')
    }
  }

  private baseUrl(): string {
    let base = AppSettings.getInstance().webdavUrl.trim()
    while (base.endsWith('/')) {
      base = base.substring(0, base.length - 1)
    }
    return base
  }

  private basePath(): string {
    let path = AppSettings.getInstance().webdavPath.trim()
    if (path === '') {
      path = '/Via'
    }
    while (path.startsWith('/')) {
      path = path.substring(1)
    }
    while (path.endsWith('/')) {
      path = path.substring(0, path.length - 1)
    }
    return path
  }

  private authHeader(): string {
    const settings = AppSettings.getInstance()
    const helper = new util.Base64Helper()
    const raw = `${settings.webdavUser}:${settings.webdavPwd}`
    return `Basic ${helper.encodeToStringSync(new util.TextEncoder().encodeInto(raw))}`
  }

  private async request(path: string, method: http.RequestMethod, data?: string,
    customMethod?: string, extraHeaders?: Record<string, string>): Promise<http.HttpResponse> {
    this.checkIdentity()
    const client = http.createHttp()
    try {
      const settings = AppSettings.getInstance()
      const header: Record<string, string> = { 'Depth': '0' }
      if (!settings.webdavDigestAuth) {
        header['Authorization'] = this.authHeader()
      }
      applyExtraHeaders(header, extraHeaders)
      if (data !== undefined && header['Content-Type'] === undefined) {
        header['Content-Type'] = 'text/xml; charset=utf-8'
      }
      const options: http.HttpRequestOptions = {
        method: method,
        header: header,
        extraData: data,
        expectDataType: http.HttpDataType.STRING,
        connectTimeout: 15000,
        readTimeout: 30000
      }
      if (customMethod !== undefined) {
        options.customMethod = customMethod
      }
      try {
        return await client.request(path, options)
      } catch (error) {
        throw new WebDavError(customMethod ?? method.toString(), 0, (error as BusinessError).code)
      }
    } finally {
      client.destroy()
    }
  }

  private remoteUrl(path: string): string {
    const base = this.baseUrl()
    if (base === '') {
      throw new Error('webdav url empty')
    }
    let normalized = path
    while (normalized.startsWith('/')) {
      normalized = normalized.substring(1)
    }
    let root = this.basePath()
    if (root !== '') {
      root += '/'
    }
    return `${base}/${root}${normalized}`
  }

  private async digestHex(value: string): Promise<string> {
    const md = cryptoFramework.createMd('MD5')
    const bytes = new util.TextEncoder().encodeInto(value)
    await md.update({ data: bytes })
    const result = await md.digest()
    let hex = ''
    for (let i = 0; i < result.data.length; i++) {
      const part = result.data[i].toString(16)
      hex += part.length === 1 ? `0${part}` : part
    }
    return hex
  }

  private parseDigestChallenge(challenge: string): WebDavDigestChallenge {
    const realmMatch = challenge.match(new RegExp('realm="([^"]*)"', 'i'))
    const nonceMatch = challenge.match(new RegExp('nonce="([^"]*)"', 'i'))
    const qopMatch = challenge.match(new RegExp('qop="([^"]*)"', 'i'))
    const algorithmMatch = challenge.match(new RegExp('algorithm=([^,\\s]+)', 'i'))
    const opaqueMatch = challenge.match(new RegExp('opaque="([^"]*)"', 'i'))
    if (realmMatch === null || nonceMatch === null) {
      throw new Error('webdav digest challenge invalid')
    }
    const parsed: WebDavDigestChallenge = {
      realm: realmMatch[1],
      nonce: nonceMatch[1],
      qop: qopMatch === null ? '' : qopMatch[1].split(',').map((item: string): string => item.trim()).filter((item: string): boolean => item === 'auth')[0] ?? '',
      algorithm: algorithmMatch === null ? 'MD5' : algorithmMatch[1].replace(/"/g, ''),
      opaque: opaqueMatch === null ? '' : opaqueMatch[1]
    }
    return parsed
  }

  private async digestAuthorization(path: string, method: string, challenge: string): Promise<string> {
    const parsed = this.parseDigestChallenge(challenge)
    const settings = AppSettings.getInstance()
    const realm = parsed.realm
    const nonce = parsed.nonce
    const qop = parsed.qop
    if (parsed.algorithm.toLowerCase() !== 'md5' && parsed.algorithm.toLowerCase() !== 'md5-sess') {
      throw new Error(`unsupported webdav digest algorithm: ${parsed.algorithm}`)
    }
    if (qop === '' && challenge.includes('qop=')) {
      throw new Error('unsupported webdav digest quality of protection')
    }
    const uriStart = path.indexOf('/', path.indexOf('://') + 3)
    const uri = uriStart < 0 ? '/' : path.substring(uriStart)
    const cnonce = `${Date.now().toString(16)}${Math.floor(Math.random() * 0x7fffffff).toString(16)}`
    const nc = '00000001'
    let ha1 = await this.digestHex(`${settings.webdavUser}:${realm}:${settings.webdavPwd}`)
    if (parsed.algorithm.toLowerCase() === 'md5-sess') {
      ha1 = await this.digestHex(`${ha1}:${nonce}:${cnonce}`)
    }
    const ha2 = await this.digestHex(`${method}:${uri}`)
    const response = qop === ''
      ? await this.digestHex(`${ha1}:${nonce}:${ha2}`)
      : await this.digestHex(`${ha1}:${nonce}:${nc}:${cnonce}:${qop}:${ha2}`)
    const qopPart = qop === '' ? '' : `, qop=${qop}, nc=${nc}, cnonce="${cnonce}"`
    const algorithmPart = `, algorithm=${parsed.algorithm}`
    const opaquePart = parsed.opaque === '' ? '' : `, opaque="${parsed.opaque}"`
    return `Digest username="${settings.webdavUser}", realm="${realm}", nonce="${nonce}", uri="${uri}", response="${response}"${algorithmPart}${qopPart}${opaquePart}`
  }

  private async authenticatedRequest(path: string, method: http.RequestMethod, data?: string,
    customMethod?: string, extraHeaders?: Record<string, string>): Promise<http.HttpResponse> {
    const settings = AppSettings.getInstance()
    const response = await this.request(path, method, data, customMethod, extraHeaders)
    this.checkIdentity()
    if (!settings.webdavDigestAuth || response.responseCode !== 401) {
      return response
    }
    const challenge = this.readDigestChallenge(response.header)
    if (typeof challenge !== 'string' || !challenge.toLowerCase().startsWith('digest')) {
      throw new WebDavError(customMethod ?? method.toString(), 401)
    }
    const actualMethod = customMethod === undefined ? method.toString() : customMethod
    const headers: Record<string, string> = { 'Authorization': await this.digestAuthorization(path, actualMethod, challenge) }
    applyExtraHeaders(headers, extraHeaders)
    const retried = await this.request(path, method, data, customMethod, headers)
    this.checkIdentity()
    if (retried.responseCode === 401) {
      throw new WebDavError(customMethod ?? method.toString(), 401)
    }
    return retried
  }

  private readDigestChallenge(header: Object): string {
    const text = JSON.stringify(header)
    const keyMatch = text.match(new RegExp('"([^"\\\\]*(?:www-authenticate)[^"\\\\]*)"\\s*:', 'i'))
    if (keyMatch === null) {
      return ''
    }
    const valueStart = text.indexOf(':', keyMatch.index ?? 0) + 1
    const valueText = text.substring(valueStart).trimStart()
    const valueMatch = valueText.match(new RegExp('^"((?:\\\\.|[^"\\\\])*)"'))
    return valueMatch === null ? '' : JSON.parse(`"${valueMatch[1]}"`) as string
  }

  async ensureDirectory(): Promise<void> {
    const root = this.remoteUrl('')
    const rootStat = await this.authenticatedRequest(root, http.RequestMethod.GET, undefined, 'PROPFIND')
    if (rootStat.responseCode === 207 || rootStat.responseCode === 200 || rootStat.responseCode === 405) {
      return
    }
    if (rootStat.responseCode !== 404) {
      throw new WebDavError('PROPFIND', rootStat.responseCode)
    }
    const created = await this.authenticatedRequest(root, http.RequestMethod.GET, undefined, 'MKCOL')
    if (created.responseCode < 200 || created.responseCode >= 300) {
      throw new WebDavError('MKCOL', created.responseCode)
    }
  }

  private async listRemote(path: string): Promise<WebDavRemoteStat[]> {
    const body = '<?xml version="1.0" encoding="utf-8"?><d:propfind xmlns:d="DAV:"><d:prop><d:getlastmodified/><d:resourcetype/></d:prop></d:propfind>'
    const response = await this.authenticatedRequest(path, http.RequestMethod.GET, body, 'PROPFIND', { 'Depth': '1' })
    if (response.responseCode !== 207 && response.responseCode !== 200) {
      if (response.responseCode === 404) {
        return []
      }
      throw new WebDavError('PROPFIND', response.responseCode)
    }
    const xml = typeof response.result === 'string' ? response.result : ''
    const results: WebDavRemoteStat[] = []
    const responseBlocks = xml.match(new RegExp('<(?:[A-Za-z0-9_]+:)?response[\\s\\S]*?<\\/(?:[A-Za-z0-9_]+:)?response>', 'gi')) ?? []
    for (let i = 0; i < responseBlocks.length; i++) {
      const block = responseBlocks[i]
      const hrefMatch = block.match(new RegExp('<(?:[A-Za-z0-9_]+:)?href[^>]*>([\\s\\S]*?)<\\/(?:[A-Za-z0-9_]+:)?href>', 'i'))
      const modifiedMatch = block.match(new RegExp('<(?:[A-Za-z0-9_]+:)?getlastmodified[^>]*>([\\s\\S]*?)<\\/(?:[A-Za-z0-9_]+:)?getlastmodified>', 'i'))
      if (hrefMatch === null) {
        continue
      }
      const href = decodeURIComponent(hrefMatch[1].replace(/&amp;/g, '&'))
      const filename = href.substring(href.lastIndexOf('/') + 1)
      const modified = modifiedMatch === null ? 0 : Date.parse(modifiedMatch[1])
      results.push({ path: filename, modified: Number.isNaN(modified) ? 0 : modified })
    }
    return results
  }

  private async remoteModified(path: string): Promise<number> {
    const parent = path.substring(0, path.lastIndexOf('/') + 1)
    const file = path.substring(path.lastIndexOf('/') + 1)
    const entries = await this.listRemote(parent)
    for (let i = 0; i < entries.length; i++) {
      if (entries[i].path === file) {
        return entries[i].modified
      }
    }
    return 0
  }


  // 同步引擎用的远端路径（公开）
  remoteFilePath(name: string): string {
    return this.remoteUrl(name)
  }

  // 不存在时条件创建；存在时优先使用 ETag，否则使用修改时间。
  static conditionalHeaders(file: RemoteFile): Record<string, string> {
    if (!file.exists) {
      return { 'If-None-Match': '*' }
    }
    if (file.etag !== '' && !file.etag.startsWith('W/')) {
      return { 'If-Match': file.etag }
    }
    if (file.lastModified !== '') {
      return { 'If-Unmodified-Since': file.lastModified }
    }
    throw new Error('The server provides no file version for a safe update')
  }

  // GET 远端文件（404 → exists:false）
  async getRemoteFile(path: string): Promise<RemoteFile> {
    const response = await this.authenticatedRequest(path, http.RequestMethod.GET, undefined, 'GET')
    if (response.responseCode === 404) {
      return { exists: false, body: '', etag: '', lastModified: '', mtime: 0 }
    }
    if (response.responseCode < 200 || response.responseCode >= 300) {
      throw new WebDavError('GET', response.responseCode)
    }
    const etag = readResponseHeader(response, 'etag')
    const lastModified = readResponseHeader(response, 'last-modified')
    let mtime = parseHttpDateMs(lastModified)
    if (mtime === 0) {
      mtime = await this.remoteModifiedSafe(path)
    }
    return {
      exists: true,
      body: typeof response.result === 'string' ? response.result : '',
      etag: etag,
      lastModified: lastModified,
      mtime: mtime
    }
  }

  private async remoteModifiedSafe(path: string): Promise<number> {
    try {
      return await this.remoteModified(path)
    } catch (error) {
      if (error instanceof WebDavError && error.fatal) {
        throw error
      }
      return 0
    }
  }

  // PUT 远端文件（extraHeaders 传条件头；非 2xx 抛错）
  async putRemoteFile(path: string, body: string, mime: string,
    extraHeaders?: Record<string, string>): Promise<void> {
    const headers: Record<string, string> = { 'Content-Type': `${mime}; charset=utf-8` }
    applyExtraHeaders(headers, extraHeaders)
    const response = await this.authenticatedRequest(path, http.RequestMethod.PUT, body, 'PUT', headers)
    if (response.responseCode < 200 || response.responseCode >= 300) {
      throw new WebDavError('PUT', response.responseCode)
    }
  }

  // DELETE 远端文件
  async deleteRemoteFile(path: string, extraHeaders?: Record<string, string>): Promise<void> {
    const response = await this.authenticatedRequest(path, http.RequestMethod.DELETE, undefined, 'DELETE', extraHeaders)
    if (response.responseCode < 200 || response.responseCode >= 300 && response.responseCode !== 404) {
      throw new WebDavError('DELETE', response.responseCode)
    }
  }

}
