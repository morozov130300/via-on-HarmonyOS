import lazy { cert } from '@kit.DeviceCertificateKit'
import { BusinessError } from '@kit.BasicServicesKit'
import { url } from '@kit.ArkTS'
import { webview } from '@kit.ArkWeb'

export const SSL_BIT_UNTRUSTED: number = 1
export const SSL_BIT_DATE_INVALID: number = 2
export const SSL_BIT_EXPIRED: number = 4
export const SSL_BIT_ID_MISMATCH: number = 8
export const SSL_BIT_NOT_YET_VALID: number = 16
export const SSL_BIT_INVALID: number = 32
export const SSL_SUPPORTED_MASK: number =
  SSL_BIT_UNTRUSTED | SSL_BIT_DATE_INVALID | SSL_BIT_EXPIRED | SSL_BIT_ID_MISMATCH |
  SSL_BIT_NOT_YET_VALID | SSL_BIT_INVALID

export interface SslRow {
  bit: number
  label: Resource
}

export const SSL_ROWS: SslRow[] = [
  { bit: SSL_BIT_UNTRUSTED, label: $r('app.string.ssl_untrusted') },
  { bit: SSL_BIT_DATE_INVALID, label: $r('app.string.ssl_date_invalid') },
  { bit: SSL_BIT_EXPIRED, label: $r('app.string.ssl_expired') },
  { bit: SSL_BIT_ID_MISMATCH, label: $r('app.string.ssl_host_mismatch') },
  { bit: SSL_BIT_NOT_YET_VALID, label: $r('app.string.ssl_not_yet_valid') },
  { bit: SSL_BIT_INVALID, label: $r('app.string.ssl_invalid') }
]

export interface SslWarning {
  host: string
  bits: number
  certificate: cert.X509Cert
  der: Uint8Array
}

// 事件只提供一种主错误。日期可由证书链独立验证，其他错误仅采信内核明确报告的类型。
async function inspectWarning(event: SslErrorEvent): Promise<SslWarning | undefined> {
  const chain = event.certChainData
  if (event.isMainFrame !== true || event.isFatalError !== false || !chain || !chain.length) {
    return undefined
  }
  const address = url.URL.parseURL(event.url)
  if (address.protocol !== 'https:' || !address.hostname) {
    return undefined
  }
  let bits = 0
  switch (event.error) {
    case SslError.Untrusted:
      bits = SSL_BIT_UNTRUSTED
      break
    case SslError.HostMismatch:
      bits = SSL_BIT_ID_MISMATCH
      break
    case SslError.Invalid:
      bits = SSL_BIT_INVALID
      break
    case SslError.DateInvalid:
      break
    default:
      return undefined
  }
  const now = new Date().toISOString().slice(0, 19).replace(/[-T:]/g, '') + 'Z'
  let leaf: cert.X509Cert | undefined = undefined
  for (const data of chain) {
    const certificate = await cert.createX509Cert({ data: data, encodingFormat: cert.EncodingFormat.FORMAT_DER })
    if (!leaf) {
      leaf = certificate
    }
    try {
      certificate.checkValidityWithDate(now)
    } catch (error) {
      const code = (error as BusinessError).code
      if (code === cert.CertResult.ERR_CERT_HAS_EXPIRED) {
        bits |= SSL_BIT_EXPIRED
      } else if (code === cert.CertResult.ERR_CERT_NOT_YET_VALID) {
        bits |= SSL_BIT_NOT_YET_VALID
      } else {
        return undefined
      }
    }
  }
  if (!leaf) {
    return undefined
  }
  return { host: address.hostname, bits: bits || SSL_BIT_DATE_INVALID, certificate: leaf, der: chain[0] }
}

type PresentWarning = (warning: SslWarning) => () => void

interface SslRequest {
  tabId: number
  show: PresentWarning
  warning?: SslWarning
}

class SslSession {
  private controllers: Map<number, webview.WebviewController> = new Map<number, webview.WebviewController>()
  private decisions: Map<string, boolean> = new Map<string, boolean>()
  private pending: Map<SslErrorHandler, SslRequest> = new Map<SslErrorHandler, SslRequest>()
  private seen: WeakSet<SslErrorHandler> = new WeakSet<SslErrorHandler>()
  private active?: SslWarning
  private dismiss?: () => void

  attach(tabId: number, controller: webview.WebviewController): void {
    this.controllers.set(tabId, controller)
  }

  detach(tabId: number): void {
    this.controllers.delete(tabId)
    this.cancelTab(tabId)
  }

  async request(event: SslErrorEvent, tabId: number, getMask: () => number, show: PresentWarning): Promise<void> {
    const handler = event.handler
    if (this.seen.has(handler)) {
      return
    }
    this.seen.add(handler)
    const request: SslRequest = { tabId: tabId, show: show }
    this.pending.set(handler, request)
    try {
      if (!this.controllers.has(tabId)) {
        this.finish(handler, false)
        return
      }
      const mask = getMask()
      const warning = await inspectWarning(event)
      if (!this.pending.has(handler)) {
        return
      }
      if (!warning) {
        this.finish(handler, false)
        return
      }
      // 验证期间新增或撤销的选择均不能自动放行当前请求。
      if ((mask & getMask() & warning.bits) === warning.bits) {
        this.finish(handler, true)
        return
      }
      const decision = this.decisions.get(warning.host)
      if (decision !== undefined) {
        this.finish(handler, decision)
        return
      }
      if (event.originalUrl && event.error !== SslError.Untrusted) {
        const originalHost = url.URL.parseURL(event.originalUrl).hostname
        if (originalHost && originalHost !== warning.host) {
          this.finish(handler, false)
          return
        }
      }
      // 同一主机、同组错误只呈现一次。不同组串行呈现，避免弹窗互相遮挡。
      for (const item of this.pending.values()) {
        if (item.warning?.host === warning.host && item.warning.bits === warning.bits) {
          request.warning = item.warning
          return
        }
      }
      request.warning = warning
    } catch {
      this.finish(handler, false)
    } finally {
      this.advance()
    }
  }

  private finish(handler: SslErrorHandler, allow: boolean): void {
    if (!this.pending.delete(handler)) {
      return
    }
    try {
      if (allow) {
        handler.handleConfirm()
      } else {
        handler.handleCancel()
      }
    } catch {
      // 单个 Web 已释放时仍须处理其余请求。
      console.warn('SSL request is no longer available')
    }
  }

  private advance(): void {
    if (this.active) {
      for (const item of this.pending.values()) {
        if (item.warning === this.active) {
          return
        }
      }
      this.active = undefined
      this.dismiss?.()
      this.dismiss = undefined
    }
    // 保持到达顺序，较短的证书链先解析完也不能越过仍在检查的队首。
    const next = this.pending.values().next().value as SslRequest | undefined
    if (!next?.warning) {
      return
    }
    this.active = next.warning
    try {
      this.dismiss = next.show(next.warning)
    } catch {
      this.answer(next.warning, false, false)
    }
  }

  answer(warning: SslWarning, allow: boolean, remember: boolean): void {
    if (this.active !== warning) {
      return
    }
    if (remember) {
      this.decisions.set(warning.host, allow)
    }
    this.pending.forEach((item: SslRequest, handler: SslErrorHandler): void => {
      if (item.warning === warning) {
        this.finish(handler, allow)
      }
    })
    this.advance()
  }

  // 同步移除解析中的请求。异步结果返回时须先核对请求是否仍在队列。
  cancelTab(tabId: number): void {
    this.pending.forEach((item: SslRequest, handler: SslErrorHandler): void => {
      if (item.tabId === tabId) {
        this.finish(handler, false)
      }
    })
    this.advance()
  }

  destroy(): void {
    this.clear()
    this.controllers.clear()
  }

  clear(): void {
    this.decisions.clear()
    this.pending.forEach((_item: SslRequest, handler: SslErrorHandler): void => this.finish(handler, false))
    this.advance()
    this.controllers.forEach((controller: webview.WebviewController): void => {
      try {
        controller.clearSslCache()
      } catch {
        // Web 可能正从窗口移除，其余实例仍需清理。
        console.warn('SSL cache unavailable for detached Web')
      }
    })
  }
}

export const sslSession = new SslSession()
