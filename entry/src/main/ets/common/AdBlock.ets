import { collections } from '@kit.ArkTS'
import { abpWildcardMatch, allSubstrings, foldHost, hasFivePlainChars, hostOfUrl, isThirdParty, padWithStars,
  splitSkipEmpty, TYPE_ALL_MASK, TYPE_DOCUMENT, TYPE_DTD, TYPE_FONT, TYPE_IMAGE, TYPE_MEDIA, TYPE_OTHER,
  TYPE_POPUP, TYPE_SCRIPT, TYPE_STYLESHEET, TYPE_SUBDOCUMENT, TYPE_WEBSOCKET, TYPE_XHR } from './AdRuleUtils'

// ===== 广告拦截引擎 =====
// 网络规则（类型位掩码/第三方/域名数组/异常位）→ Filter
// 匹配引擎（hostSet + 5 字符子串 Map + 域名域 Map）→ FilterEngine
// 元素隐藏规则与存储 → CosmeticFilter / CosmeticStore
// 工具（host 折叠、第三方判定、通配匹配、子串扫描）
// 组合装载（custom + 内建 + 订阅）→ AdBlocker

export { TYPE_ALL_MASK, TYPE_DOCUMENT } from './AdRuleUtils'

@Sendable
export class NetFilter {
  content: string | null = null
  domains: collections.Array<string> | null = null
  flags: number = 0

  // 解析一行网络规则；不合法返回 null
  static parse(line: string): NetFilter | null {
    const text = line.trim()
    if (text.length < 5 || text.charAt(0) === '!' || text.indexOf('\\') >= 0) {
      return null
    }
    const filter = new NetFilter()
    const spaceIndex = text.indexOf(' ')
    if (spaceIndex > 0) {
      // 127.0.0.1 hosts 形式 → |host^
      if (!text.startsWith('127.0.0.1')) {
        return null
      }
      filter.content = `|${text.substring(spaceIndex + 1).trim()}^`
      return filter
    }
    let start = 0
    let extra = 0
    if (text.charAt(0) === '@' && text.charAt(1) === '@') {
      start = 2
      extra = 1
    }
    const dollarIndex = text.indexOf('$', start)
    let end = dollarIndex < 0 ? text.length : dollarIndex
    if (end - start > 1) {
      if (text.charAt(start) === '|') {
        start = (text.charAt(start + 1) === '|' && text.charAt(start + 2) === '*') ? start + 3 : start + 1
      } else if (text.charAt(start) === '*') {
        start++
      }
      if (text.charAt(end - 1) === '*') {
        end--
      }
    }
    filter.content = start === end ? '' : text.substring(start, end)
    if (dollarIndex >= 0) {
      let i = dollarIndex + 1
      let hasUnknown = false
      let typeBits = 0
      while (i < text.length) {
        let commaIndex = text.indexOf(',', i)
        if (commaIndex < 0) {
          commaIndex = text.length
        }
        const negated = text.charAt(i) === '~'
        if (negated) {
          i++
        }
        const option = text.substring(i, commaIndex)
        let bit = 0
        let known = true
        switch (option) {
          case 'background':
          case 'image':
            bit = TYPE_IMAGE
            break
          case 'xmlhttprequest':
            bit = TYPE_XHR
            break
          case 'object':
          case 'webrtc':
          case 'genericblock':
          case 'elemhide':
          case 'csp':
          case 'ping':
          case 'object-subrequest':
          case 'generichide':
            // 不支持：置未知不计类型位
            known = false
            hasUnknown = true
            break
          case 'third-party':
            extra |= negated ? 4 : 2
            break
          case 'script':
            bit = TYPE_SCRIPT
            break
          case 'websocket':
            bit = TYPE_WEBSOCKET
            break
          case 'dtd':
          case 'xbl':
            bit = TYPE_DTD
            break
          case 'font':
            bit = TYPE_FONT
            break
          case 'media':
            bit = TYPE_MEDIA
            break
          case 'popup':
            bit = TYPE_POPUP
            break
          case 'stylesheet':
            bit = TYPE_STYLESHEET
            break
          case 'document':
            bit = TYPE_DOCUMENT
            break
          case 'subdocument':
            bit = TYPE_SUBDOCUMENT
            break
          case 'other':
            bit = TYPE_OTHER
            break
          default:
            if (text.startsWith('domain=', i)) {
              filter.domains = collections.Array.from(splitSkipEmpty(text.substring(i + 7, commaIndex), '|'))
            } else {
              if (text.indexOf('=', i) > 0) {
                // 带值未知选项（rewrite= 等）→ 丢弃整条
                return filter.content === '' ? null : filter
              }
              hasUnknown = true
            }
            known = false
            break
        }
        if (known && bit > 0) {
          if (negated) {
            if ((typeBits & TYPE_ALL_MASK) === 0) {
              typeBits = TYPE_ALL_MASK
            }
            typeBits &= ~bit
          } else {
            typeBits |= bit
          }
        }
        i = commaIndex + 1
      }
      if (hasUnknown && typeBits === 0) {
        // 未知选项且无类型位 → 丢弃
        return null
      }
      filter.flags = typeBits | extra
    } else {
      filter.flags = extra
    }
    return filter
  }

  // 类型位
  typeBits(): number {
    return this.flags & TYPE_ALL_MASK
  }

  // 第三方位（2=第三方 4=第一方）
  partyBits(): number {
    return this.flags & 6
  }

  // 异常规则（@@）
  isException(): boolean {
    return (this.flags & 1) !== 0
  }

  // URL 匹配（含类型/第三方/域名限定）
  matches(url: string, pageHost: string, requestBits: number, thirdParty: boolean): boolean {
    if (this.typeBits() !== 0 && (requestBits & this.typeBits()) === 0) {
      return false
    }
    if (this.partyBits() !== 0) {
      if (((this.partyBits() & 2) === 0) === thirdParty) {
        return false
      }
    }
    if (this.domains !== null && this.domains.length > 0) {
      if (pageHost !== '') {
        let matched = false
        for (let i = 0; i < this.domains.length; i++) {
          const domain = this.domains[i]
          if (domain !== '') {
            if (domain.charAt(0) !== '~') {
              if (pageHost.includes(domain)) {
                matched = true
                break
              }
            } else {
              if (pageHost.includes(domain.substring(1))) {
                return false
              }
              matched = true
            }
          }
        }
        if (!matched) {
          return false
        }
      } else if (this.domains[0].charAt(0) !== '~') {
        return false
      }
    }
    const content = this.content
    if (content === null || content === '') {
      return true
    }
    for (let i = 0; i < content.length; i++) {
      const c = content.charAt(i)
      if (c === '*' || c === '^' || c === '|') {
        return abpWildcardMatch(padWithStars(content), url)
      }
    }
    return url.includes(content)
  }

  // 还原规则文本（拦截页展示用）
  toRuleString(): string {
    let sb = ''
    if (this.isException()) {
      sb += '@@'
    }
    const content = this.content
    if (content !== null) {
      if (content.startsWith('|') || content.startsWith('http://') || content.startsWith('https://')) {
        sb += `|${content}`
      } else {
        sb += content
      }
    }
    const typeBits = this.typeBits()
    if ((this.flags & ~1) !== 0 || (this.domains !== null && this.domains.length > 0)) {
      sb += '$'
    }
    if (typeBits !== 0) {
      const bits: number[] = [TYPE_SCRIPT, TYPE_OTHER, TYPE_IMAGE, TYPE_STYLESHEET, TYPE_SUBDOCUMENT,
        TYPE_DOCUMENT, TYPE_MEDIA, TYPE_FONT, TYPE_POPUP, TYPE_WEBSOCKET, TYPE_XHR]
      const names: string[] = ['script', 'other', 'image', 'stylesheet', 'subdocument', 'document',
        'media', 'font', 'popup', 'websocket', 'xmlhttprequest']
      for (let i = 0; i < 11; i++) {
        if ((typeBits & bits[i]) === bits[i]) {
          sb += `${names[i]},`
        }
      }
    }
    if ((this.flags & 2) === 2) {
      sb += 'third-party,'
    }
    if ((this.flags & 4) === 4) {
      sb += '~third-party,'
    }
    if (this.domains !== null) {
      sb += 'domain='
      for (let i = 0; i < this.domains.length; i++) {
        if (i !== 0) {
          sb += '|'
        }
        sb += this.domains[i]
      }
    }
    return sb
  }

  equalsFilter(other: NetFilter): boolean {
    return this.flags === other.flags && this.content === other.content && this.domainsEquals(other)
  }

  private domainsEquals(other: NetFilter): boolean {
    const a = this.domains
    const b = other.domains
    if (a === null && b === null) {
      return true
    }
    if (a === null || b === null || a.length !== b.length) {
      return false
    }
    for (let i = 0; i < a.length; i++) {
      if (a[i] !== b[i]) {
        return false
      }
    }
    return true
  }
}

// ---- 元素隐藏 ----

export class CosmeticFilter {
  content: string = ''
  domains: string[] | null = null
  flag: number = 0

  // 选择器合法性校验
  static validateSelector(selector: string): string | null {
    if (selector === '') {
      return null
    }
    let quote = ''
    let brackets = 0
    let parens = 0
    let seen = false
    let i = 0
    while (i < selector.length) {
      const c = selector.charAt(i)
      if (c === '\\') {
        i += 2
        if (i > selector.length) {
          return null
        }
        seen = true
        continue
      }
      if (quote !== '') {
        if (c === quote) {
          quote = ''
        }
      } else if (c === '"' || c === '\'') {
        quote = c
      } else {
        if (c === '{' || c === '}' || c === ';' || c === '!' || c === '&' || c === '?') {
          return null
        }
        if (c === '[') {
          brackets++
        } else if (c === ']') {
          if (brackets === 0) {
            return null
          }
          brackets--
        } else if (c === '(') {
          parens++
        } else if (c === ')') {
          if (parens === 0) {
            return null
          }
          parens--
        } else {
          if (c === '=' && brackets === 0) {
            return null
          }
          if (c === ',' && brackets === 0 && parens === 0) {
            if (!seen) {
              return null
            }
            seen = false
          }
        }
        if (c !== ' ' && c !== '\t' && c !== '\n' && c !== '\r' && c !== '\f' && c !== '\v') {
          seen = true
        }
      }
      i++
    }
    if (quote === '' && brackets === 0 && parens === 0 && seen) {
      return selector
    }
    return null
  }

  // 解析一行元素隐藏规则
  static parse(line: string): CosmeticFilter | null {
    const text = line.trim()
    if (text === '') {
      return null
    }
    if (text.charAt(0) === '!' || text.includes('->m:') || text.includes('#?#')) {
      return null
    }
    let hashIndex = text.indexOf('##')
    const isExceptionHash = hashIndex < 0 && (hashIndex = text.indexOf('#@#')) >= 0
    if (hashIndex < 0) {
      return null
    }
    let domains: string[] | null = null
    if (hashIndex !== 0) {
      domains = splitSkipEmpty(text.substring(0, hashIndex), ',')
      if (isExceptionHash) {
        for (let i = 0; i < domains.length; i++) {
          if (domains[i].charAt(0) !== '~') {
            domains[i] = `~${domains[i]}`
          }
        }
      }
    } else {
      if (isExceptionHash) {
        return null
      }
      domains = null
    }
    const selStart = hashIndex + (isExceptionHash ? 3 : 2)
    if (selStart === text.length || text.charAt(selStart) === '^' || text.indexOf('js(', selStart) >= 0) {
      return null
    }
    let flag = 0
    const colonIndex = text.indexOf(':', selStart)
    if (colonIndex > 0) {
      const parenIndex = text.indexOf('(', colonIndex)
      if (parenIndex > colonIndex) {
        const pseudo = text.substring(colonIndex, parenIndex + 1)
        if (':has-text(...), :matches-attr(...), :matches-css(...), :matches-css-before(...), :matches-css-after(...), :matches-media(...), :matches-path(...), :min-text-length(n), :NOT(...), :others(...), :upward(...), :watch-attr(...), :xpath(...).:remove(), :style(arg), :remove-attr(arg), :remove-class(arg)'.includes(pseudo)) {
          return null
        }
        if (':has(...)'.includes(pseudo)) {
          flag = 1
        }
      }
    }
    const selector = CosmeticFilter.validateSelector(text.substring(selStart))
    if (selector === null) {
      return null
    }
    const result = new CosmeticFilter()
    result.content = selector
    result.domains = domains
    result.flag = flag
    return result
  }
}

// domain → 选择器集合
@Sendable
class CosmeticStore {
  // key '' = 通用；'~domain' = 异常；domain = 域名限定
  private map: collections.Map<string, collections.Set<string>> = new collections.Map()

  add(filter: CosmeticFilter): void {
    if (filter.domains === null || filter.domains.length === 0) {
      this.addInternal(filter.content, '')
      return
    }
    for (let i = 0; i < filter.domains.length; i++) {
      const domain = filter.domains[i]
      if (domain !== null && domain.length > 2) {
        this.addInternal(filter.content, domain)
      }
    }
  }

  private addInternal(selector: string, key: string): void {
    if (selector === '') {
      return
    }
    let list = this.map.get(key)
    if (list === undefined) {
      list = new collections.Set<string>()
      this.map.set(key, list)
    }
    list.add(selector)
  }

  // 按 host 生成元素隐藏 CSS（每 100 条一组 {display:none!important}）
  cssForHost(host: string): string {
    const selectors = this.selectorsFor(host)
    if (selectors === null) {
      return ''
    }
    let css = ''
    for (let i = 0; i < selectors.length; i++) {
      css += selectors[i]
      if ((i + 1) % 100 === 0 || i + 1 === selectors.length) {
        css += '{display:none!important}\n'
      } else {
        css += ','
      }
    }
    return css
  }

  // 域名限定 ∪ 通用 - 异常
  private selectorsFor(host: string): string[] | null {
    const folded = foldHost(host)
    const result = new Set<string>()
    const include = (key: string): void => {
      const list = this.map.get(key)
      if (list) {
        for (const selector of list) {
          result.add(selector)
        }
      }
    }
    const exclude = (key: string): void => {
      const list = this.map.get(key)
      if (list) {
        for (const selector of list) {
          result.delete(selector)
        }
      }
    }
    include(host)
    if (host !== folded) {
      include(folded)
    }
    include('')
    exclude(`~${host}`)
    if (host !== folded) {
      exclude(`~${folded}`)
    }
    return result.size === 0 ? null : Array.from(result)
  }
}

// ---- 匹配引擎 ----

@Sendable
class FilterEngine {
  private allowSubstr: collections.Map<string, NetFilter> = new collections.Map()
  private blockSubstr: collections.Map<string, NetFilter> = new collections.Map()
  private domainAllow: collections.Map<string, NetFilter> = new collections.Map()
  private domainBlock: collections.Map<string, NetFilter> = new collections.Map()
  private hostSet: collections.Set<string> = new collections.Set()

  add(filter: NetFilter): void {
    const host = this.simpleHostOf(filter)
    if (host !== null) {
      this.hostSet.add(host)
      return
    }
    this.addToIndex(filter)
  }

  private addToIndex(filter: NetFilter): void {
    const subs = filter.content === null ? null : allSubstrings(filter.content)
    if (subs === null || subs.length === 0) {
      this.addToDomainIndex(filter)
      return
    }
    for (let i = 0; i < subs.length; i++) {
      const existing = (filter.isException() ? this.allowSubstr : this.blockSubstr).get(subs[i])
      if (existing !== undefined && existing.equalsFilter(filter)) {
        return
      }
    }
    for (let i = 0; i < subs.length; i++) {
      const target = filter.isException() ? this.allowSubstr : this.blockSubstr
      if (!target.has(subs[i])) {
        target.set(subs[i], filter)
        return
      }
    }
  }

  // domain= 限定规则按域名建索引
  private addToDomainIndex(filter: NetFilter): void {
    if (filter.domains === null || filter.domains.length === 0 || hasFivePlainChars(filter.content ?? '')) {
      return
    }
    if (filter.domains.length !== 1) {
      for (let i = 0; i < filter.domains.length; i++) {
        const split = new NetFilter()
        split.content = filter.content
        split.domains = new collections.Array<string>(filter.domains[i])
        split.flags = filter.flags
        this.addToDomainIndex(split)
      }
      return
    }
    const subs = filter.content === null ? null : allSubstrings(filter.domains[0])
    if (subs === null || subs.length === 0) {
      return
    }
    for (let i = 0; i < subs.length; i++) {
      const target = filter.isException() ? this.domainAllow : this.domainBlock
      const existing = target.get(subs[i])
      if (existing !== undefined && existing.equalsFilter(filter)) {
        return
      }
    }
    for (let i = 0; i < subs.length; i++) {
      const target = filter.isException() ? this.domainAllow : this.domainBlock
      if (!target.has(subs[i])) {
        target.set(subs[i], filter)
        return
      }
    }
  }

  // ||host^ 简单域名规则 → host；否则 null
  private simpleHostOf(filter: NetFilter): string | null {
    if (filter.flags !== 0 || filter.content === null || filter.content.length < 3) {
      return null
    }
    const content = filter.content
    const end = content.length - 1
    if (content.charAt(0) !== '|') {
      return null
    }
    if (content.charAt(end) !== '^' || content.charAt(1) === '.' || content.charAt(end - 1) === '.') {
      return null
    }
    let lastDot = -1
    for (let i = 1; i < end; i++) {
      const c = content.charAt(i)
      if (c === '.') {
        if (lastDot === i - 1) {
          return null
        }
        lastDot = i
      } else if ((c < 'A' || c > 'Z') && (c < 'a' || c > 'z') && (c < '0' || c > '9') && c !== '-') {
        return null
      }
    }
    if (lastDot < 0) {
      return null
    }
    return content.substring(1, end)
  }

  // URL 匹配（返回命中的规则）
  match(url: string, requestBits: number, pageUrl: string): NetFilter | null {
    const host = hostOfUrl(url)
    let hostHit: NetFilter | null = null
    if (this.hostSet.has(host)) {
      hostHit = new NetFilter()
      hostHit.content = `|${host}^`
    }
    if (hostHit === null && host !== '') {
      const folded = foldHost(host)
      if (folded !== host && this.hostSet.has(folded)) {
        hostHit = new NetFilter()
        hostHit.content = `|${folded}^`
      }
    }
    if (this.allowSubstr.size === 0 && this.domainAllow.size === 0) {
      return hostHit
    }
    const pageHost = hostOfUrl(pageUrl)
    const thirdParty = isThirdParty(host, pageHost)
    // URL 5 字符窗口扫描（从 "://" 后开始，最多 32 次拦截候选）
    const schemeIndex = url.indexOf('://')
    let windowEnd = schemeIndex < 0 ? -1 : schemeIndex + 2
    const limit = url.length - 5
    let blockTries = 0
    while (true) {
      const start = windowEnd + 1
      if (start > limit || blockTries >= 32) {
        break
      }
      const sub = url.substring(start, windowEnd + 6)
      const exception = this.allowSubstr.get(sub)
      if (exception !== undefined && exception.matches(url, pageHost, requestBits, thirdParty)) {
        return exception
      }
      if (hostHit === null) {
        const block = this.blockSubstr.get(sub)
        if (block !== undefined) {
          hostHit = block
          blockTries++
          if (!block.matches(url, pageHost, requestBits, thirdParty)) {
            hostHit = null
          } else if (this.allowSubstr.size === 0) {
            break
          }
        }
      }
      windowEnd = start
    }
    // 域名域规则：page host 的 5 字符窗口扫描
    let result: NetFilter | null = hostHit
    if (pageHost !== '') {
      let i = -1
      const pageLimit = pageHost.length - 5
      while (i < pageLimit) {
        let broken = false
        const sub = pageHost.substring(i + 1, i + 6)
        for (let j = 0; j < 5; j++) {
          const c = sub.charAt(j)
          if (c === '@' || c === '|' || c === '*' || c === '^') {
            broken = true
            break
          }
        }
        if (broken) {
          i++
          continue
        }
        const exception = this.domainAllow.get(sub)
        if (exception !== undefined && exception.matches(url, pageHost, requestBits, thirdParty)) {
          return exception
        }
        if (result === null) {
          const block = this.domainBlock.get(sub)
          if (block !== undefined && block.matches(url, pageHost, requestBits, thirdParty)) {
            result = block
          }
        }
        i++
      }
    }
    return result
  }
}

// ---- 行分类 ----

type ParsedLine = NetFilter | CosmeticFilter | null

function parseRuleLine(line: string): ParsedLine {
  if (line === '' || line.charAt(0) === '!') {
    return null
  }
  if (line.includes('##') || line.includes('#@#')) {
    return CosmeticFilter.parse(line)
  }
  return NetFilter.parse(line)
}

// 规则行可解析判定（规则编辑器非法行校验用；空行/! 注释视为有效跳过）
export function isValidRuleLine(line: string): boolean {
  try {
    return parseRuleLine(line) !== null
  } catch (error) {
    return false
  }
}

// ---- 拦截页 HTML ----

export function buildBlockedPageHtml(pageUrl: string, rule: string, blockedText: string, reasonText: string,
  continueText: string, dark: boolean): string {
  const bg = dark ? '#000' : '#fff'
  const codeBg = dark ? '#303030' : '#e0e0e6'
  const fg = dark ? '#fff' : '#000'
  const host = hostOfUrl(pageUrl)
  const jump = `v://blocker/jump?url=${encodeURIComponent(pageUrl)}`
  return `<html><head><meta name="color-scheme" content="light dark"><meta charset="utf-8">` +
    `<meta name="viewport" content="width=device-width, initial-scale=1, user-scalable=true, minimal-ui">` +
    `<title>${host}</title><style>body{background:${bg};color:${fg};text-align:center;margin:auto;` +
    `padding:40px;box-sizing:border-box}.icon{width:100px;height:100px;text-align:center;margin:auto;` +
    `fill:#dd4747}.btn{background-color:#5a5a5a;color:#fff;padding:8px 12px;border:none;border-radius:8px;` +
    `stroke:none;size:15px;text-decoration:none;margin-top:36px;max-width:120px;font-size:15px}` +
    `.text{font-size:15px;margin:16px 0 8px}.code{background-color:${codeBg};font-family:monospace;` +
    `font-size:13px;white-space:normal;word-break:break-all;padding:4px;margin:0 0 16px;line-height:1.5}` +
    `.op{margin-top:32px}</style></head><body><div class="icon"><svg viewBox="0 0 1794 1664">` +
    `<path d="m 1025.0139,1375 0,-190 q 0,-14 -9.5,-23.5 -9.5,-9.5 -22.5,-9.5 l -192,0 q -13,0 -22.5,9.5 ` +
    `-9.5,9.5 -9.5,23.5 l 0,190 q 0,14 9.5,23.5 9.5,9.5 22.5,9.5 l 192,0 q 13,0 22.5,-9.5 9.5,-9.5 ` +
    `9.5,-23.5 z m -2,-374 18,-459 q 0,-12 -10,-19 -13,-11 -24,-11 l -220,0 q -11,0 -24,11 -10,7 -10,21 ` +
    `l 17,457 q 0,10 10,16.5 10,6.5 24,6.5 l 185,0 q 14,0 23.5,-6.5 9.5,-6.5 10.5,-16.5 z m -14,-934 ` +
    `768,1408 q 35,63 -2,126 -17,29 -46.5,46 -29.5,17 -63.5,17 l -1536,0 q -34,0 -63.5,-17 -29.5,-17 ` +
    `-46.5,-46 -37,-63 -2,-126 L 785.01389,67 q 17,-31 47,-49 30,-18 65,-18 35,0 65,18 30,18 47,49 z">` +
    `</path></svg></div><p class="text">${blockedText}</p><p class="code">${pageUrl}</p>` +
    `<p class="text">${reasonText}</p><p class="code">${rule}</p>` +
    `<div class="op"><a class="btn" href="${jump}">${continueText}</a></div></body></html>`
}

// 在同一个后台任务中构建两个索引，发布后只读。
@Sendable
export class AdRuleIndex {
  readonly engine: FilterEngine = new FilterEngine()
  readonly cosmetic: CosmeticStore = new CosmeticStore()
}

export function addRuleText(index: AdRuleIndex, text: string, subscription: boolean = false): void {
  let start = 0
  while (start < text.length) {
    const newline = text.indexOf('\n', start)
    const line = text.substring(start, newline < 0 ? text.length : newline).trim()
    start = newline < 0 ? text.length : newline + 1
    if (subscription && line.startsWith('[')) {
      continue
    }
    const parsed = parseRuleLine(line)
    if (parsed instanceof NetFilter) {
      index.engine.add(parsed)
    } else if (parsed !== null) {
      index.cosmetic.add(parsed)
    }
  }
}
