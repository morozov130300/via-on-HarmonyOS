import { http } from '@kit.NetworkKit'
import { util } from '@kit.ArkTS'
import { BusinessError } from '@kit.BasicServicesKit'
import { resourceManager } from '@kit.LocalizationKit'
import { AiBackend } from './CopilotStore'

// 请求消息（序列化形态：content + role）
export class ChatMsgIn {
  role: string = 'user'
  content: string = ''

  constructor(role: string, content: string) {
    this.role = role
    this.content = content
  }
}

// 流式结果
export class AiChatResult {
  // 1=完成（[DONE] / 非流式成功）、0=中间态、100=错误
  status: number = 0
  content: string = ''
  reasoning: string = ''
  role: string = ''
  finishReason: string | null = null
  // HTTP 状态码，0 表示非 HTTP 错误
  httpCode: number = 0
  httpBody: string = ''
  error: string = ''

  static done(content: string, reasoning: string, role: string, finishReason: string | null): AiChatResult {
    const r = new AiChatResult()
    r.status = 1
    r.content = content
    r.reasoning = reasoning
    r.role = role
    r.finishReason = finishReason
    return r
  }

  static partial(content: string, reasoning: string, role: string): AiChatResult {
    const r = new AiChatResult()
    r.status = 0
    r.content = content
    r.reasoning = reasoning
    r.role = role
    return r
  }

  static failed(error: string, httpCode: number = 0, httpBody: string = ''): AiChatResult {
    const r = new AiChatResult()
    r.status = 100
    r.error = error
    r.httpCode = httpCode
    r.httpBody = httpBody
    return r
  }
}

export function aiErrorText(rm: resourceManager.ResourceManager, result: AiChatResult): string {
  if (result.httpCode > 0) {
    return rm.getStringByNameSync('ai_http_error', result.httpCode, result.httpBody || 'Empty')
  }
  switch (result.error) {
    case 'Invalid backend': return rm.getStringByNameSync('ai_provider_misconfigured')
    case 'No provider': return rm.getStringByNameSync('ai_no_provider')
    case 'Empty messages': return rm.getStringByNameSync('ai_no_messages')
    case 'Request incomplete': return rm.getStringByNameSync('ai_request_incomplete')
    default: return rm.getStringByNameSync('ai_unknown_error', result.error || 'Unknown error')
  }
}

// 服务商配置无效判定
export function invalidBackend(backend: AiBackend | null): boolean {
  if (backend === null) {
    return true
  }
  const url = backend.url
  if (url === '' || url.trim() === '') {
    return true
  }
  const lowerUrl = url.toLowerCase()
  if (!(lowerUrl.startsWith('http://') || lowerUrl.startsWith('https://') ||
    lowerUrl.startsWith('file://'))) {
    return true
  }
  const schemeEnd = url.indexOf('://')
  const afterScheme = schemeEnd >= 0 ? url.substring(schemeEnd + 3) : ''
  if (lowerUrl.startsWith('file://') && afterScheme === '') {
    return true
  }
  if ((lowerUrl.startsWith('http://') || lowerUrl.startsWith('https://')) &&
    (afterScheme === '' || afterScheme.startsWith('/'))) {
    return true
  }
  const token = backend.token
  if (token === null || token === '') {
    return true
  }
  for (let i = 0; i < token.length; i++) {
    const ch = token.charAt(i)
    const code = ch.charCodeAt(0)
    if ((code <= 31 && code !== 9) || code >= 0x7f) {
      return true
    }
  }
  return false
}

// URL 拼接
export function chatUrl(backend: AiBackend): string {
  let u = backend.url
  if (!u.endsWith('/chat/completions')) {
    if (u.charAt(u.length - 1) === '/') {
      u = u + 'chat/completions'
    } else {
      u = u + '/chat/completions'
    }
  }
  return u
}

// 请求体（temperature 硬编码 0.5）
export function buildChatBody(model: string, messages: ChatMsgIn[], stream: boolean): string {
  const parts: string[] = []
  for (let i = 0; i < messages.length; i++) {
    parts.push(`{"content":${JSON.stringify(messages[i].content)},"role":${JSON.stringify(messages[i].role)}}`)
  }
  return `{"model":${JSON.stringify(model)},"stream":${stream},` +
    `"temperature":0.5,"messages":[${parts.join(',')}]}`
}

// 最先返回的候选增量。
class DeltaChunk {
  role: string | null = null
  content: string | null = null
  reasoning: string | null = null
  finishReason: string | null = null
}

// 解析一行 data JSON
function parseDeltaChunk(raw: string): DeltaChunk | null {
  let obj: Record<string, Object> | null = null
  try {
    obj = JSON.parse(raw) as Record<string, Object>
  } catch (error) {
    throw new Error('Invalid response data')
  }
  if (obj === null || typeof obj !== 'object' || Array.isArray(obj)) {
    throw new Error('Invalid response data')
  }
  const choices = obj['choices'] as Object[]
  if (!Array.isArray(choices) || choices.length === 0) {
    return null
  }
  const choice = choices[0] as Record<string, Object>
  if (choice === null || typeof choice !== 'object') {
    throw new Error('Invalid response choice')
  }
  const out = new DeltaChunk()
  const finish = choice['finish_reason']
  const delta = choice['delta'] as Record<string, Object> | undefined
  if (typeof finish === 'string') {
    out.finishReason = finish
  }
  if (delta !== undefined && delta !== null) {
    out.role = typeof delta['role'] === 'string' ? delta['role'] as string : null
    out.content = typeof delta['content'] === 'string' ? delta['content'] as string : null
    out.reasoning = typeof delta['reasoning_content'] === 'string' ? delta['reasoning_content'] as string : null
  }
  return out
}

// 非流式响应解析
function parseFullResponse(raw: string): AiChatResult {
  let obj: Record<string, Object> | null = null
  try {
    obj = JSON.parse(raw) as Record<string, Object>
  } catch (error) {
    return AiChatResult.failed('Bad response')
  }
  if (obj === null) {
    return AiChatResult.failed('Bad response')
  }
  const created = obj['created']
  const usage = obj['usage']
  if (typeof created !== 'number' || usage === null || usage === undefined || typeof usage !== 'object') {
    return AiChatResult.failed('Bad response')
  }
  const choices = obj['choices'] as Object[]
  if (choices === null || choices === undefined || choices.length === 0) {
    return AiChatResult.failed('Empty choices')
  }
  const choice = choices[0] as Record<string, Object>
  const message = choice['message'] as Record<string, Object>
  if (message === null || message === undefined) {
    return AiChatResult.failed('Empty message')
  }
  let content = ''
  let reasoning = ''
  let role = ''
  const c = message['content']
  if (typeof c === 'string') {
    content = c
  }
  const r = message['reasoning_content']
  if (typeof r === 'string') {
    reasoning = r
  }
  const ro = message['role']
  if (typeof ro === 'string') {
    role = ro
  }
  let finish: string | null = null
  const f = choice['finish_reason']
  if (typeof f === 'string') {
    finish = f
  }
  return AiChatResult.done(content, reasoning, role, finish)
}

// ----- 引擎 -----

export class AiEngine {
  private cancelStream: (() => void) | null = null

  stop(): void {
    this.cancelStream?.()
  }

  // 非流式完成（标题摘要等用）
  async complete(backend: AiBackend, model: string, messages: ChatMsgIn[]): Promise<AiChatResult> {
    if (invalidBackend(backend)) {
      return AiChatResult.failed('Invalid backend')
    }
    const session = http.createHttp()
    try {
      const response = await session.request(chatUrl(backend), {
        method: http.RequestMethod.POST,
        header: {
          'Authorization': `Bearer ${backend.token}`,
          'Content-Type': 'application/json; charset=utf-8'
        },
        extraData: buildChatBody(model, messages, false),
        expectDataType: http.HttpDataType.STRING,
        connectTimeout: 30000,
        readTimeout: 60000
      })
      if (response.responseCode === 200 && response.result !== null && response.result !== undefined) {
        return parseFullResponse(`${response.result}`)
      }
      const body = response.result === null || response.result === undefined ? '' : `${response.result}`
      return AiChatResult.failed(`HTTP ${response.responseCode}`, response.responseCode, body)
    } catch (error) {
      const err = error as BusinessError
      return AiChatResult.failed(err.message ?? 'Request failed')
    } finally {
      session.destroy()
    }
  }

  async stream(backend: AiBackend, model: string, messages: ChatMsgIn[],
    onResult: (result: AiChatResult) => void): Promise<void> {
    this.stop()
    if (invalidBackend(backend)) {
      onResult(AiChatResult.failed('Invalid backend'))
      return
    }

    const session = http.createHttp()
    const decoder = util.TextDecoder.create('utf-8')
    let content = ''
    let reasoning = ''
    let role = ''
    let finishReason: string | null = null
    let finished = false
    let lastEmit = 0
    let buffer = ''
    let rawBody = ''
    let eventData: string[] = []
    let acceptsSse = false
    let terminal: AiChatResult | null = null

    const finish = (result: AiChatResult): void => {
      if (finished) {
        return
      }
      finished = true
      this.cancelStream = null
      result.content = content
      result.reasoning = reasoning
      result.role = role
      result.finishReason = finishReason
      session.destroy()
      onResult(result)
    }

    this.cancelStream = (): void => finish(AiChatResult.failed('Request incomplete'))

    const processEvent = (data: string): void => {
      if (data === '[DONE]') {
        terminal = AiChatResult.done(content, reasoning, role, finishReason)
        if (acceptsSse) {
          finish(terminal)
        }
        return
      }
      if (data === '') {
        return
      }
      let chunk: DeltaChunk | null
      try {
        chunk = parseDeltaChunk(data)
      } catch (error) {
        terminal = AiChatResult.failed((error as Error).message)
        if (acceptsSse) {
          finish(terminal)
        }
        return
      }
      if (chunk === null) {
        return
      }
      if (chunk.finishReason) {
        finishReason = chunk.finishReason
      }
      if (chunk.role !== null) {
        role = chunk.role
      }
      if (chunk.content !== null) {
        content += chunk.content
      }
      if (chunk.reasoning !== null) {
        reasoning += chunk.reasoning
      }
      const now = Date.now()
      if (now - lastEmit > 50) {
        lastEmit = now
        onResult(AiChatResult.partial(content, reasoning, role))
      }
    }

    const processLine = (line: string): void => {
      if (line === '') {
        if (eventData.length > 0) {
          const data = eventData.join('\n')
          eventData = []
          processEvent(data)
        }
      } else if (line === 'data') {
        eventData.push('')
      } else if (line.startsWith('data:')) {
        const data = line.substring(5)
        eventData.push(data.startsWith(' ') ? data.substring(1) : data)
      }
    }

    const consume = (text: string, eof: boolean): void => {
      rawBody += text
      if (finished || terminal !== null) {
        return
      }
      buffer += text
      let i = buffer.search(/[\r\n]/)
      while (i >= 0) {
        const cr = buffer[i] === '\r'
        if (cr && i === buffer.length - 1 && !eof) {
          break
        }
        const line = buffer.substring(0, i)
        buffer = buffer.substring(i + (cr && buffer[i + 1] === '\n' ? 2 : 1))
        processLine(line)
        if (finished || terminal !== null) {
          return
        }
        i = buffer.search(/[\r\n]/)
      }
      if (eof && (buffer !== '' || eventData.length > 0)) {
        if (buffer !== '') {
          processLine(buffer)
        }
        processLine('')
      }
    }

    try {
      session.on('headersReceive', (header: Object) => {
        const headers = header as Record<string, Object>
        const key = Object.keys(headers).find((name: string): boolean => name.toLowerCase() === 'content-type')
        const type = key === undefined ? undefined : headers[key]
        acceptsSse = typeof type === 'string' && type.split(';')[0].trim().toLowerCase() === 'text/event-stream'
      })
      session.on('dataReceive', (data: ArrayBuffer) => {
        if (!finished) {
          consume(decoder.decodeToString(new Uint8Array(data), { stream: true }), false)
        }
      })

      const code = await session.requestInStream(chatUrl(backend), {
        method: http.RequestMethod.POST,
        header: {
          'Authorization': `Bearer ${backend.token}`,
          'Content-Type': 'application/json; charset=utf-8',
          'Accept': 'text/event-stream',
          'Cache-Control': 'no-cache'
        },
        extraData: buildChatBody(model, messages, true),
        connectTimeout: 30000,
        readTimeout: 60000,
        usingCache: false
      })
      if (finished) {
        return
      }
      if (code < 200 || code >= 300) {
        rawBody += decoder.decodeToString(new Uint8Array(0))
        content = ''
        reasoning = ''
        finish(AiChatResult.failed(`HTTP ${code}`, code, rawBody))
        return
      }
      consume(decoder.decodeToString(new Uint8Array(0)), true)
      finish(terminal ?? AiChatResult.failed('Request incomplete'))
    } catch (error) {
      finish(AiChatResult.failed((error as BusinessError).message ?? 'Request failed'))
    }
  }
}
