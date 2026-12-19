import { http } from '@kit.NetworkKit'
import { util } from '@kit.ArkTS'
import { i18n } from '@kit.LocalizationKit'
import { BusinessError } from '@kit.BasicServicesKit'
import { buildSuggestUrl, findSuggestSource } from './SearchEngines'

// 网络搜索建议：请求 + 响应解析。搜索面板与主页页内建议共用。
const SUGGEST_LIMIT: number = 5
const SUGGEST_TIMEOUT: number = 3000
const SUGGEST_UA: string = 'Mozilla/5.0'

// 单个在途请求；重复 fetch 先取消上一个，被取消的 fetch 以拒绝收尾
export class SuggestRequest {
  private current: http.HttpRequest | null = null

  cancel(): void {
    if (this.current !== null) {
      this.current.destroy()
      this.current = null
    }
  }

  fetch(sourceKey: string, query: string): Promise<string[]> {
    this.cancel()
    const locale = i18n.System.getSystemLanguage()
    const parts = locale.split('-')
    const language = parts.length > 0 ? parts[0] : 'zh'
    const region = parts.length > 1 ? parts[1] : ''
    const url = buildSuggestUrl(sourceKey, query, language, region)
    if (url === null) {
      return Promise.resolve([])
    }
    return new Promise<string[]>((resolve, reject): void => {
      const request: http.HttpRequest = http.createHttp()
      this.current = request
      request.request(url, {
        method: http.RequestMethod.GET,
        connectTimeout: SUGGEST_TIMEOUT,
        readTimeout: SUGGEST_TIMEOUT,
        usingCache: false,
        expectDataType: http.HttpDataType.ARRAY_BUFFER,
        header: { 'User-Agent': SUGGEST_UA }
      }).then((response: http.HttpResponse) => {
        const stale = this.current !== request
        if (this.current === request) {
          this.current = null
        }
        request.destroy()
        if (stale) {
          reject(new Error('stale suggest request'))
          return
        }
        resolve(parseSuggestResponse(sourceKey, response))
      }).catch((error: BusinessError) => {
        const stale = this.current !== request
        if (this.current === request) {
          this.current = null
        }
        request.destroy()
        if (stale) {
          reject(new Error('stale suggest request'))
          return
        }
        reject(error)
      })
    })
  }
}

// 按建议源解析响应（百度 GB2312 JSONP / 必应 / 360 / 谷歌 XML）
export function parseSuggestResponse(sourceKey: string, response: http.HttpResponse): string[] {
  if (sourceKey === 'baidu') {
    // GB2312 + suggestion({...}) 前缀 + 实体反转义（仅百度）
    return parseBaidu(response)
  }
  if (sourceKey === 'bing') {
    return parseBing(response)
  }
  if (sourceKey === 'so360') {
    return parse360(response)
  }
  return parseGoogle(response)
}

// Google：XML <suggestion data="..."/>
function parseGoogle(response: http.HttpResponse): string[] {
  const raw = response.result
  if (typeof raw !== 'string') {
    return []
  }
  const body: string = raw
  const list: string[] = []
  const regex = /<suggestion data="([^"]*)"/g
  let match = regex.exec(body)
  while (match !== null && list.length < SUGGEST_LIMIT) {
    // 反转义 HTML 实体
    list.push(unescapeEntities(match[1]))
    match = regex.exec(body)
  }
  return list
}

// 百度：GB2312 JSONP suggestion({"s":[...]})
function parseBaidu(response: http.HttpResponse): string[] {
  const raw = response.result
  let body: string
  if (typeof raw === 'string') {
    body = raw
  } else if (raw instanceof ArrayBuffer) {
    try {
      const decoder = util.TextDecoder.create('gb2312')
      body = decoder.decodeToString(new Uint8Array(raw))
    } catch (error) {
      return []
    }
  } else {
    return []
  }
  // startsWith("suggestion({")，substring(11, lastIndexOf(')'))，取 "s" 数组
  if (body.length < 15 || !body.startsWith('suggestion({')) {
    return []
  }
  const end = body.lastIndexOf(')')
  const jsonText = body.substring(11, end > 0 ? end : body.length)
  try {
    const json = JSON.parse(jsonText) as Record<string, Object>
    const words = json['s'] as Object[]
    const list: string[] = []
    if (words instanceof Array) {
      for (const word of words) {
        if (typeof word === 'string' && list.length < SUGGEST_LIMIT) {
          // 实体反转义（仅百度做此处理）
          list.push(unescapeEntities(word as string))
        }
      }
    }
    return list
  } catch (error) {
    return []
  }
}

// 必应：JSON {"AS":{"Results":[{"Suggests":[{"Txt":"..."}]}]}}
function parseBing(response: http.HttpResponse): string[] {
  const raw = response.result
  if (typeof raw !== 'string') {
    return []
  }
  const body: string = raw
  if (body.length < 20) {
    return []
  }
  const suggestsIndex = body.indexOf(',"Suggests":[')
  if (suggestsIndex < 0) {
    return []
  }
  const end = body.indexOf(']}]}}', suggestsIndex + 13)
  if (end <= suggestsIndex + 13) {
    return []
  }
  try {
    const json = JSON.parse(body.substring(suggestsIndex + 12, end + 1)) as Object[]
    const list: string[] = []
    for (const item of json) {
      const txt = (item as Record<string, Object>)['Txt']
      if (typeof txt === 'string' && txt !== '' && list.length < SUGGEST_LIMIT) {
        list.push(txt)
      }
    }
    return list
  } catch (error) {
    return []
  }
}

// 360：JSON {"result":[{"word":"..."}]}
function parse360(response: http.HttpResponse): string[] {
  const raw = response.result
  if (typeof raw !== 'string') {
    return []
  }
  const body: string = raw
  if (body.length < 10) {
    return []
  }
  try {
    const json = JSON.parse(body) as Record<string, Object>
    const words = json['result'] as Object[]
    const list: string[] = []
    if (words instanceof Array) {
      for (const word of words) {
        if (list.length >= SUGGEST_LIMIT) {
          break
        }
        const text = (word as Record<string, Object>)['word']
        if (typeof text === 'string' && text !== '') {
          list.push(text)
        }
      }
    }
    return list
  } catch (error) {
    return []
  }
}

function unescapeEntities(text: string): string {
  return text
    .replace(/&amp;/g, '&')
    .replace(/&lt;/g, '<')
    .replace(/&gt;/g, '>')
    .replace(/&quot;/g, '"')
    .replace(/&apos;/g, "'")
    .replace(/&#39;/g, "'")
    .replace(/&#(\d+);/g, (match: string, code: string): string => {
      return String.fromCharCode(Number(code))
    })
}

// 引擎 → 建议源（google/bing/so360/baidu），其余引擎无建议接口
export function suggestSourceKeyOf(engineKey: string): string {
  if (engineKey.startsWith('custom')) {
    return ''
  }
  return findSuggestSource(engineKey) !== null ? engineKey : ''
}

// 建议词列表 → 页内 OpenSuggestion.pushSuggestions([...]) 调用脚本
export function pushSuggestionsJs(words: string[]): string {
  const quoted: string[] = []
  for (const word of words) {
    quoted.push(JSON.stringify(word))
  }
  return 'try{OpenSuggestion.pushSuggestions([' + quoted.join(',') + ']);}catch(e){}'
}
