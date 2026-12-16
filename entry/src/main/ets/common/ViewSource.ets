import { common } from '@kit.AbilityKit'
import { fileIo } from '@kit.CoreFileKit'
import { BusinessError } from '@kit.BasicServicesKit'
import { http } from '@kit.NetworkKit'
import { webview } from '@kit.ArkWeb'
import { util } from '@kit.ArkTS'
import { TabItem } from './Types'
import { TabStore } from './TabStore'
import { AppSettings } from './Settings'

// 查看源码：URL 为空或 about:blank 时不处理，由调用方 toast「仅支持 "http" 或 "https" 开头的网址」。
// http(s) 页面：用与 Web 视图一致的 UA + Cookie 重新 GET，取原始响应体（保留服务端原始空白与注释）；
// 抓取失败或非 http(s)（file:// / 离线页等）时，回退 outerHTML 快照兜底。
// 渲染：左侧行号、等宽字体、语法高亮，明亮/暗黑两套配色；缩进与空白按源文件原样呈现，不做重新缩进。
//
// 渲染用「按行状态机」而非结构化切词：脚本/样式正文里常带尖括号字符串，
// 一旦被当成标签，行包装就会被撕开，整段漏成无行号的裸文本。

const TAG_LIGHT: string = '#881280'
const TAG_DARK: string = '#569cd6'
const ATTR_LIGHT: string = '#994500'
const ATTR_DARK: string = '#9cdcfe'
const VALUE_LIGHT: string = '#1a1aa6'
const VALUE_DARK: string = '#ce9178'
const COMMENT_LIGHT: string = '#236e25'
const COMMENT_DARK: string = '#6a9955'
const KEYWORD_LIGHT: string = '#0000ff'
const KEYWORD_DARK: string = '#c586c0'
const NUMBER_LIGHT: string = '#098658'
const NUMBER_DARK: string = '#b5cea8'
const LINENO_LIGHT: string = '#999999'
const LINENO_DARK: string = '#6e7681'

// 着色上限：超出只做转义，不着色，避免超大页面卡住 JS 线程
const HIGHLIGHT_LIMIT: number = 3145728

function sourcePageHead(dark: boolean): string {
  const bg: string = dark ? '#000000' : '#ffffff'
  const fg: string = dark ? '#dddddd' : '#666666'
  const lineNo: string = dark ? LINENO_DARK : LINENO_LIGHT
  return '<html><head><meta charset="utf-8">' +
    `<meta name="color-scheme" content="${dark ? 'dark' : 'light'}">` +
    '<meta name="viewport" content="width=device-width, initial-scale=1, user-scalable=no, minimal-ui">' +
    '<title>Source</title>' +
    '<style type="text/css">* {padding: 0; margin: 0}' +
    ` html, body{background-color: ${bg};color: ${fg}}` +
    // 正文等宽字体，行高 1.4，内边距 5px 10px
    ' body{padding: 5px 10px;line-height: 1.4;' +
    ' font-family: monospace, "Courier New", Menlo, Consolas, "HarmonyOS Sans SC", sans-serif;' +
    ' font-size: 13px}' +
    ' .l{display: flex; align-items: flex-start}' +
    ` .n{flex: 0 0 auto; min-width: 2.5em; padding-right: .8em; text-align: right;` +
    ` color: ${lineNo}; user-select: none; -webkit-user-select: none}` +
    ' .c{flex: 1 1 auto; min-width: 0; white-space: pre-wrap; word-break: break-all}' +
    '</style></head><body>'
}

// runJavaScript 回调把字符串按 JSON 序列化回传（首尾引号 + \u003c 之类转义）
function normalizeSource(result: string): string {
  const trimmed: string = result.trim()
  if (trimmed.length >= 2 && trimmed.charAt(0) === '"' && trimmed.charAt(trimmed.length - 1) === '"') {
    try {
      const parsed: string = JSON.parse(trimmed) as string
      if (typeof parsed === 'string') {
        return parsed
      }
    } catch (error) {
      // 落到手工反转义
    }
  }
  if (trimmed.indexOf('\\') === -1) {
    return result
  }
  return trimmed
    .replace(/\\u([0-9a-fA-F]{4})/g, (match: string, hex: string): string => String.fromCharCode(parseInt(hex, 16)))
    .replace(/\\n/g, '\n')
    .replace(/\\r/g, '\r')
    .replace(/\\t/g, '\t')
    .replace(/\\"/g, '"')
    .replace(/\\\\/g, '\\')
}

function escapeHtml(text: string): string {
  return text.replace(/&/g, '&amp;')
    .replace(/</g, '&lt;')
    .replace(/>/g, '&gt;')
    .replace(/"/g, '&quot;')
}

function colorSpan(color: string, text: string, colored: boolean): string {
  if (text === '') {
    return ''
  }
  if (!colored) {
    return escapeHtml(text)
  }
  return `<span style="color:${color}">${escapeHtml(text)}</span>`
}

function tagNameAt(line: string, from: number): string {
  let end: number = from
  while (end < line.length) {
    const ch: string = line.charAt(end)
    const isName: boolean = (ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z') ||
      (ch >= '0' && ch <= '9') || ch === '-' || ch === '_' || ch === ':' || ch === '.'
    if (!isName) {
      break
    }
    end++
  }
  return line.substring(from, end).toLowerCase()
}

const VOID_TAGS: Set<string> = new Set<string>([
  'area', 'base', 'br', 'col', 'embed', 'hr', 'img', 'input', 'link', 'meta', 'param', 'source', 'track', 'wbr'
])

function formatCss(source: string): string {
  let result: string = ''
  let token: string = ''
  let depth: number = 0
  let quote: string = ''
  let comment: boolean = false
  let parens: number = 0
  const flush = (ending: string): void => {
    const value: string = token.trim()
    if (value !== '') {
      result += `${'  '.repeat(depth)}${value}${ending}\n`
    } else if (ending === '}') {
      result += `${'  '.repeat(depth)}}\n`
    }
    token = ''
  }
  for (let i = 0; i < source.length; i++) {
    const ch: string = source.charAt(i)
    const next: string = i + 1 < source.length ? source.charAt(i + 1) : ''
    if (comment) {
      token += ch
      if (ch === '*' && next === '/') {
        token += next
        i++
        comment = false
      }
      continue
    }
    if (quote !== '') {
      token += ch
      if (ch === '\\' && i + 1 < source.length) {
        token += source.charAt(++i)
      } else if (ch === quote) {
        quote = ''
      }
      continue
    }
    if (ch === '/' && next === '*') {
      token += '/*'
      i++
      comment = true
    } else if (ch === '"' || ch === "'") {
      token += ch
      quote = ch
    } else if (ch === '(') {
      parens++
      token += ch
    } else if (ch === ')') {
      parens = Math.max(0, parens - 1)
      token += ch
    } else if (parens === 0 && ch === '{') {
      flush('{')
      depth++
    } else if (parens === 0 && ch === ';') {
      flush(';')
    } else if (parens === 0 && ch === '}') {
      flush('')
      depth = Math.max(0, depth - 1)
      result += `${'  '.repeat(depth)}}\n`
    } else {
      token += ch
    }
  }
  flush('')
  return result
}

const BLOCK_TAGS: Set<string> = new Set<string>([
  'address', 'article', 'aside', 'blockquote', 'body', 'caption', 'dd', 'details', 'dialog', 'div', 'dl', 'dt',
  'fieldset', 'figcaption', 'figure', 'footer', 'form', 'h1', 'h2', 'h3', 'h4', 'h5', 'h6', 'head', 'header',
  'hr', 'html', 'legend', 'li', 'main', 'nav', 'ol', 'p', 'pre', 'section', 'summary', 'table', 'tbody', 'td',
  'tfoot', 'th', 'thead', 'tr', 'ul'
])

// Format block elements by depth while keeping inline markup and its text together.
function ensureLineBreaks(source: string): string {
  let result: string = ''
  let line: string = ''
  let depth: number = 0
  let cursor: number = 0
  const appendText = (text: string): void => {
    const parts: string[] = text.split('\n')
    for (let i = 0; i < parts.length; i++) {
      if (parts[i].trim() !== '') {
        if (line === '') {
          line = '  '.repeat(depth)
        }
        line += parts[i].trim()
      }
      if (i < parts.length - 1 && line !== '') {
        result += `${line}\n`
        line = ''
      }
    }
  }
  const flushLine = (): void => {
    if (line.trim() !== '') {
      result += `${line}\n`
      line = ''
    }
  }
  const tagPattern: RegExp = /<!--[\s\S]*?-->|<\?[\s\S]*?\?>|<![^>]*>|<\/?[a-zA-Z][^>]*>/g
  const rawClosePattern: RegExp = /<\/\s*(script|style)\s*>/ig
  let match: RegExpExecArray | null = tagPattern.exec(source)
  while (match !== null) {
    appendText(source.substring(cursor, match.index))
    const tag: string = match[0]
    const closing: boolean = /^<\//.test(tag)
    const nameMatch: RegExpMatchArray | null = tag.match(/^<\/?\s*([a-zA-Z][\w:.-]*)/)
    const name: string = nameMatch === null ? '' : nameMatch[1].toLowerCase()
    const isBlock: boolean = BLOCK_TAGS.has(name) || tag.startsWith('<!--') || tag.startsWith('<!') || tag.startsWith('<?')
    if (closing && isBlock) {
      depth = Math.max(0, depth - 1)
      if (line.trim() !== '') {
        line += tag
        flushLine()
      } else {
        line = `${'  '.repeat(depth)}${tag}`
        flushLine()
      }
    } else if (!closing && isBlock) {
      flushLine()
      line = `${'  '.repeat(depth)}${tag}`
      if (!tag.endsWith('/>') && !tag.startsWith('<!') && !tag.startsWith('<?')) {
        depth++
      }
    } else {
      if (line === '') {
        line = '  '.repeat(depth)
      }
      line += tag
      if (closing) {
        depth = Math.max(0, depth - 1)
      } else if (!tag.endsWith('/>') && !VOID_TAGS.has(name)) {
        depth++
      }
    }
    cursor = match.index + tag.length
    if (!closing && (name === 'script' || name === 'style') && !tag.endsWith('/>')) {
      rawClosePattern.lastIndex = cursor
      const rawClose: RegExpExecArray | null = rawClosePattern.exec(source)
      if (rawClose !== null) {
        flushLine()
        const rawText: string = source.substring(cursor, rawClose.index)
        if (rawText.trim() !== '') {
          if (name === 'style') {
            result += formatCss(rawText)
          } else {
            result += rawText
            if (!rawText.endsWith('\n')) {
              result += '\n'
            }
          }
        }
        depth = Math.max(0, depth - 1)
        line = `${'  '.repeat(depth)}${rawClose[0]}`
        flushLine()
        cursor = rawClose.index + rawClose[0].length
        tagPattern.lastIndex = cursor
      }
    }
    match = tagPattern.exec(source)
  }
  appendText(source.substring(cursor))
  flushLine()
  return result
}

class ViewSourceRenderer {
  private dark: boolean = false
  private colored: boolean = true
  private inComment: boolean = false
  private inRaw: boolean = false
  private rawTag: string = ''
  private inStyle: boolean = false
  private out: string[] = []

  constructor(dark: boolean, colored: boolean) {
    this.dark = dark
    this.colored = colored
  }

  private tagColor(): string {
    return this.dark ? TAG_DARK : TAG_LIGHT
  }

  private attrColor(): string {
    return this.dark ? ATTR_DARK : ATTR_LIGHT
  }

  private valueColor(): string {
    return this.dark ? VALUE_DARK : VALUE_LIGHT
  }

  private commentColor(): string {
    return this.dark ? COMMENT_DARK : COMMENT_LIGHT
  }

  private highlightCode(code: string): string {
    if (!this.colored) {
      return escapeHtml(code)
    }
    const pattern: RegExp = /(\/\*[\s\S]*?\*\/|\/\/[^\n]*|<!--[^\n]*|"(?:\\.|[^"\\])*"|'(?:\\.|[^'\\])*'|`(?:\\.|[^`\\])*`|\b(?:const|let|var|function|return|if|else|for|while|new|this|true|false|null|undefined|async|await|class|try|catch|throw|import|from|export|default|typeof|instanceof|in|of|switch|case|break|continue)\b|\b\d+(?:\.\d+)?\b|[a-zA-Z-]+(?=\s*:)|#[0-9a-fA-F]{3,8}\b)/g
    return code.replace(pattern, (token: string): string => {
      if (token.startsWith('//') || token.startsWith('/*') || token.startsWith('<!--')) {
        return colorSpan(this.commentColor(), token, true)
      }
      if (token.startsWith('"') || token.startsWith("'") || token.startsWith('`')) {
        return colorSpan(this.valueColor(), token, true)
      }
      if (/^\d/.test(token)) {
        return colorSpan(this.dark ? NUMBER_DARK : NUMBER_LIGHT, token, true)
      }
      return colorSpan(this.dark ? KEYWORD_DARK : KEYWORD_LIGHT, token, true)
    })
  }

  private highlightCss(code: string): string {
    if (!this.colored) {
      return escapeHtml(code)
    }
    const trimmed: string = code.trim()
    if (trimmed.endsWith('{') && !trimmed.startsWith('/*')) {
      const start: number = code.indexOf(trimmed)
      const selector: string = trimmed.substring(0, trimmed.length - 1).trimEnd()
      const suffix: string = trimmed.substring(selector.length)
      return escapeHtml(code.substring(0, start)) + colorSpan(this.dark ? TAG_DARK : TAG_LIGHT, selector, true) +
        escapeHtml(suffix) + escapeHtml(code.substring(start + trimmed.length))
    }
    const pattern: RegExp = /(\/\*[\s\S]*?\*\/|"(?:\\.|[^"\\])*"|'(?:\\.|[^'\\])*'|#[0-9a-fA-F]{3,8}\b|\b[a-zA-Z-]+(?=\s*:)|\b\d+(?:\.\d+)?(?:px|em|rem|vh|vw|%|s|ms)?\b|!important)/g
    let output: string = ''
    let cursor: number = 0
    let match: RegExpExecArray | null = pattern.exec(code)
    while (match !== null) {
      output += escapeHtml(code.substring(cursor, match.index))
      const token: string = match[0]
      let color: string = this.valueColor()
      if (token.startsWith('/*')) {
        color = this.commentColor()
      } else if (/^[a-zA-Z-]+$/.test(token)) {
        color = this.dark ? ATTR_DARK : ATTR_LIGHT
      } else if (/^(#|\d|!)/.test(token)) {
        color = this.dark ? NUMBER_DARK : NUMBER_LIGHT
      }
      output += colorSpan(color, token, true)
      cursor = match.index + token.length
      match = pattern.exec(code)
    }
    output += escapeHtml(code.substring(cursor))
    return output
  }

  private highlightTag(chunk: string): string {
    if (!this.colored) {
      return escapeHtml(chunk)
    }
    const tagColor: string = this.tagColor()
    const attrColor: string = this.attrColor()
    const valueColor: string = this.valueColor()
    const pattern: RegExp =
      /(<\s*\/?)([a-zA-Z][\w:.-]*)|([a-zA-Z_:][\w:.-]*)(?=\s*=)|("[^"]*"|'[^']*')/g
    return chunk.replace(pattern,
      (match: string, open: string, name: string, attr: string, value: string): string => {
        if (name !== undefined && name !== null && name !== '') {
          return `${escapeHtml(open === undefined ? '' : open)}${colorSpan(tagColor, name, this.colored)}`
        }
        if (attr !== undefined && attr !== null && attr !== '') {
          return colorSpan(attrColor, attr, this.colored)
        }
        if (value !== undefined && value !== null && value !== '') {
          return colorSpan(valueColor, value, this.colored)
        }
        return escapeHtml(match)
      })
  }

  // 只跟踪 script/style 正文区间：开标签进入正文态，匹配的闭标签退出
  private trackTag(raw: string): void {
    if (raw.startsWith('<!') || raw.startsWith('<?')) {
      return
    }
    if (raw.startsWith('</')) {
      const name: string = tagNameAt(raw, 2)
      if (this.inRaw && name === this.rawTag) {
        this.inRaw = false
        this.rawTag = ''
      }
      return
    }
    const name: string = tagNameAt(raw, 1)
    if (name === '' || raw.endsWith('/>')) {
      return
    }
    if (name === 'script' || name === 'style') {
      this.inRaw = true
      this.rawTag = name
      this.inStyle = name === 'style'
    }
  }

  private scanMarkup(line: string): string {
    let out: string = ''
    let i: number = 0
    while (i < line.length) {
      const lt: number = line.indexOf('<', i)
      if (lt === -1) {
        out += escapeHtml(line.substring(i))
        break
      }
      if (lt > i) {
        out += escapeHtml(line.substring(i, lt))
      }
      if (line.startsWith('<!--', lt)) {
        const end: number = line.indexOf('-->', lt + 4)
        if (end === -1) {
          this.inComment = true
          out += colorSpan(this.commentColor(), line.substring(lt), this.colored)
          return out
        }
        out += colorSpan(this.commentColor(), line.substring(lt, end + 3), this.colored)
        i = end + 3
        continue
      }
      let j: number = lt + 1
      let quote: string = ''
      while (j < line.length) {
        const ch: string = line.charAt(j)
        if (quote !== '') {
          if (ch === quote) {
            quote = ''
          }
        } else if (ch === '"' || ch === '\'') {
          quote = ch
        } else if (ch === '>') {
          j++
          break
        }
        j++
      }
      const raw: string = line.substring(lt, j)
      out += this.highlightTag(raw)
      this.trackTag(raw)
      i = j
      // 开出 script/style 后，同行剩余内容按正文转义，跳到闭标签处继续扫描
      if (this.inRaw) {
        const rest: string = line.substring(i)
        const end: number = rest.toLowerCase().indexOf(`</${this.rawTag}`)
        if (end === -1) {
          out += this.inStyle ? this.highlightCss(rest) : this.highlightCode(rest)
          return out
        }
        out += this.inStyle ? this.highlightCss(rest.substring(0, end)) : this.highlightCode(rest.substring(0, end))
        i += end
      }
    }
    return out
  }

  addLine(line: string): void {
    const text: string = line.replace(/\r$/, '')
    let body: string = ''
    if (this.inRaw) {
      const end: number = text.toLowerCase().indexOf(`</${this.rawTag}`)
      if (end === -1) {
        body = this.inStyle ? this.highlightCss(text) : this.highlightCode(text)
      } else {
        this.inRaw = false
        this.rawTag = ''
        const rawBody: string = text.substring(0, end)
        body = (this.inStyle ? this.highlightCss(rawBody) : this.highlightCode(rawBody)) +
          this.scanMarkup(text.substring(end))
        this.inStyle = false
      }
    } else if (this.inComment) {
      const end: number = text.indexOf('-->')
      if (end === -1) {
        body = colorSpan(this.commentColor(), text, this.colored)
      } else {
        this.inComment = false
        body = colorSpan(this.commentColor(), text.substring(0, end + 3), this.colored) +
          this.scanMarkup(text.substring(end + 3))
      }
    } else {
      body = this.scanMarkup(text)
    }
    const lineNo: number = this.out.length + 1
    this.out.push(`<div class="l"><span class="n">${lineNo}</span><span class="c">${body}</span></div>`)
  }

  result(): string {
    return this.out.join('')
  }
}

function charsetOf(contentType: string): string {
  const upper: string = contentType.toUpperCase()
  const idx: number = upper.indexOf('CHARSET=')
  if (idx < 0) {
    return 'utf-8'
  }
  const start: number = idx + 8
  let end: number = upper.indexOf(';', start)
  if (end < 0) {
    end = upper.length
  }
  const cs: string = contentType.substring(start, end).trim().replace(/["']/g, '')
  return cs === '' ? 'utf-8' : cs
}

function decodeBody(buffer: ArrayBuffer, contentType: string): string {
  const bytes: Uint8Array = new Uint8Array(buffer)
  const cs: string = charsetOf(contentType)
  try {
    return util.TextDecoder.create(cs).decodeToString(bytes)
  } catch (error) {
    try {
      return util.TextDecoder.create('utf-8').decodeToString(bytes)
    } catch (innerError) {
      return ''
    }
  }
}

// 重新抓取时带上当前会话的 Cookie
function freshCookie(url: string): string {
  try {
    return webview.WebCookieManager.fetchCookieSync(url)
  } catch (error) {
    return ''
  }
}

// 主路径：重新抓取服务端原始响应体
function fetchRawSource(url: string, ua: string): Promise<string> {
  return new Promise<string>((resolve: (value: string) => void) => {
    const session: http.HttpRequest = http.createHttp()
    const headers: Record<string, string> = {}
    if (ua !== '') {
      headers['User-Agent'] = ua
    }
    const cookie: string = freshCookie(url)
    if (cookie !== '') {
      headers['Cookie'] = cookie
    }
    const finish = (text: string): void => {
      try {
        session.destroy()
      } catch (error) {
        // ignore
      }
      resolve(text)
    }
    session.request(url, {
      method: http.RequestMethod.GET,
      header: headers,
      expectDataType: http.HttpDataType.ARRAY_BUFFER,
      // 只取响应正文
      connectTimeout: 15000,
      readTimeout: 20000
    }).then((response: http.HttpResponse) => {
      const code: number = response.responseCode as number
      if (code < 200 || code >= 300) {
        finish('')
        return
      }
      const data = response.result
      if (data instanceof ArrayBuffer) {
        const ct: string = (response.header as Record<string, string>)['content-type'] ?? ''
        finish(decodeBody(data as ArrayBuffer, ct))
        return
      }
      finish('')
    }).catch((error: BusinessError) => {
      finish('')
    })
  })
}

export class ViewSource {
  // 返回 true = 已新开标签；false = URL 为空，由调用方提示
  static open(context: common.UIAbilityContext, tab: TabItem, tabStore: TabStore): boolean {
    const url: string = tab.url
    if (url === '' || url === 'about:blank') {
      return false
    }
    const lower: string = url.toLowerCase()
    const isHttp: boolean = lower.startsWith('http://') || lower.startsWith('https://')
    const writeAndOpen = (source: string): void => {
      if (source === '') {
        return
      }
      const dark: boolean = AppSettings.getInstance().isNightActive()
      const colored: boolean = source.length <= HIGHLIGHT_LIMIT
      const renderer: ViewSourceRenderer = new ViewSourceRenderer(dark, colored)
      const lines: string[] = ensureLineBreaks(source).split('\n')
      for (let i = 0; i < lines.length; i++) {
        renderer.addLine(lines[i])
      }
      const path: string = `${context.cacheDir}/via_source_${tab.id}.html`
      try {
        const file = fileIo.openSync(path,
          fileIo.OpenMode.READ_WRITE | fileIo.OpenMode.CREATE | fileIo.OpenMode.TRUNC)
        fileIo.writeSync(file.fd, `${sourcePageHead(dark)}${renderer.result()}</body></html>`)
        fileIo.closeSync(file)
        // 新标签插在当前标签之后并选中
        tabStore.newTabAtAfterCurrent(`file://${path}`)
      } catch (ioError) {
        console.error('write view source failed')
      }
    }
    // 回退路径：取当前渲染后的 outerHTML 快照
    const snapshot = (): void => {
      try {
        let ua: string = ''
        try {
          ua = tab.controller.getUserAgent()
        } catch (uaError) {
          ua = ''
        }
        tab.controller.runJavaScript('document.documentElement.outerHTML',
          (error: BusinessError, result: string) => {
            if (error) {
              console.error(`get source failed: ${error.code}`)
              return
            }
            const raw: string = typeof result === 'string' ? result : ''
            if (raw === '') {
              return
            }
            writeAndOpen(normalizeSource(raw))
          })
      } catch (error) {
        console.error('runJavaScript view source failed')
      }
    }
    if (!isHttp) {
      // file:// / 离线页等没有可重新抓取的原始响应，直接快照
      snapshot()
      return true
    }
    let ua: string = ''
    try {
      ua = tab.controller.getUserAgent()
    } catch (uaError) {
      ua = ''
    }
    fetchRawSource(url, ua).then((text: string) => {
      if (text !== '') {
        writeAndOpen(text)
      } else {
        snapshot()
      }
    }).catch(() => {
      snapshot()
    })
    return true
  }
}
