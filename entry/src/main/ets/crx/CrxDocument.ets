import { fileIo } from '@kit.CoreFileKit'
import { util } from '@kit.ArkTS'

// 仅保存选择器返回的 URI。页面只持有本次授权标识，不能传入文件路径。
export class CrxSaveTarget {
  readonly token: string = util.generateRandomUUID(false)
  private uri: string
  private writing: boolean = false
  private received: number = 0

  constructor(uri: string) {
    this.uri = uri
  }

  async write(part: string, offset: number, size: number): Promise<boolean> {
    if (this.writing || !Number.isSafeInteger(offset) || !Number.isSafeInteger(size) ||
      (offset !== 0 && offset !== this.received) || offset < 0 || size <= offset || !part) {
      return false
    }
    this.writing = true
    try {
      const data = new util.Base64Helper().decodeSync(part)
      const end = offset + data.byteLength
      if (!data.byteLength || end > size) {
        return false
      }
      const file = await fileIo.open(this.uri, fileIo.OpenMode.WRITE_ONLY)
      try {
        if (await fileIo.write(file.fd, data.buffer, { offset: offset, length: data.byteLength }) !== data.byteLength) {
          return false
        }
        if (end === size) {
          await fileIo.truncate(file.fd, size)
          await fileIo.fsync(file.fd)
        }
        this.received = end === size ? 0 : end
      } finally {
        await fileIo.close(file)
      }
      return true
    } catch (_) {
      console.warn('Extension document write failed')
      return false
    } finally {
      this.writing = false
    }
  }
}

// 文件只交给创建它的扩展标签。网页和其他标签都不能用流地址读取文件。
export class CrxDocument {
  readonly streamUrl: string
  readonly originalUrl: string
  readonly mimeType: string
  readonly disposition: string
  private path: string
  private temporary: boolean

  constructor(origin: string, url: string, mime: string, disposition: string, path: string, temporary: boolean) {
    this.streamUrl = origin + util.generateRandomUUID(false)
    this.originalUrl = url
    this.mimeType = mime
    this.disposition = disposition
    this.path = path
    this.temporary = temporary
  }

  info(tabId: number): string {
    if (!this.path) {
      return 'false'
    }
    const headers: Record<string, string> = { 'Content-Type': this.mimeType }
    if (this.disposition) {
      headers['Content-Disposition'] = this.disposition
    }
    return JSON.stringify({ streamUrl: this.streamUrl, originalUrl: this.originalUrl, mimeType: this.mimeType,
      responseHeaders: headers, tabId: tabId, embedded: false })
  }

  // ArkWeb 接管只读句柄，临时文件在移交后即可删除。
  response(): WebResourceResponse {
    const response = new WebResourceResponse()
    response.setResponseMimeType(this.mimeType)
    response.setResponseHeader([{ headerKey: 'Cache-Control', headerValue: 'no-store' },
      { headerKey: 'Content-Type', headerValue: this.mimeType },
      { headerKey: 'Cross-Origin-Resource-Policy', headerValue: 'same-origin' }])
    try {
      const file = fileIo.openSync(this.path, fileIo.OpenMode.READ_ONLY)
      response.setResponseCode(200)
      response.setReasonMessage('OK')
      response.setResponseData(file.fd)
    } catch (_) {
      response.setResponseCode(404)
      response.setReasonMessage('Not Found')
      response.setResponseData('')
    }
    this.release()
    return response
  }

  release(): void {
    if (this.temporary && this.path) {
      try {
        fileIo.unlinkSync(this.path)
      } catch (_) {
        console.warn('Extension stream cleanup failed')
      }
    }
    this.path = ''
  }
}
