// ---- 工具 ----

// 取 URL host（去 scheme、路径、端口）
export function hostOfUrl(url: string): string {
  if (url === '') {
    return ''
  }
  let str = url
  const schemeIndex = str.indexOf('://')
  if (schemeIndex >= 0) {
    str = str.substring(schemeIndex + 3)
  }
  const slashIndex = str.indexOf('/')
  if (slashIndex > 0) {
    str = str.substring(0, slashIndex)
  }
  const colonIndex = str.lastIndexOf(':')
  return colonIndex > 0 ? str.substring(0, colonIndex) : str
}

// 域名折叠到主域（处理 com/net/org/gov/co 双级后缀）
export function foldHost(host: string): string {
  if (host === '') {
    return host
  }
  const lastDot = host.lastIndexOf('.')
  if (lastDot < 0) {
    return host
  }
  const secondDot = host.lastIndexOf('.', lastDot - 1)
  if (secondDot < 0) {
    return host
  }
  let cut = secondDot
  if ('|com|net|org|gov|co|'.includes(`|${host.substring(secondDot + 1, lastDot)}|`)) {
    cut = host.lastIndexOf('.', secondDot - 1)
  }
  return host.substring(cut + 1)
}

// 第三方判定（host 与 pageHost 不同域）
export function isThirdParty(host: string, pageHost: string): boolean {
  return host !== '' && pageHost !== '' && host !== pageHost && !host.includes(foldHost(pageHost))
}

// URL 主体是否含 ≥5 连续普通字符（复杂规则判定用）
export function hasFivePlainChars(url: string): boolean {
  if (url.length < 5) {
    return false
  }
  const schemeIndex = url.indexOf('://')
  let start = schemeIndex < 0 ? 0 : schemeIndex + 3
  const dollarIndex = url.indexOf('$', start)
  const end = dollarIndex < 0 ? url.length : dollarIndex
  let run = 0
  while (start < end) {
    const c = url.charAt(start)
    if (c === '@' || c === '|' || c === '*' || c === '^') {
      run = 0
    } else {
      run++
      if (run >= 5) {
        return true
      }
    }
    start++
  }
  return false
}

// URL 主体全部 5 字符子串（域名域规则索引键）
export function allSubstrings(url: string): string[] | null {
  if (url.length < 5) {
    return null
  }
  const schemeIndex = url.indexOf('://')
  let start = schemeIndex < 0 ? 0 : schemeIndex + 3
  const dollarIndex = url.indexOf('$')
  const end = dollarIndex === -1 ? url.length : dollarIndex
  if (end - start < 5) {
    return null
  }
  const result: string[] = []
  const limit = end - 5
  while (start <= limit) {
    let broken = false
    for (let i = 0; i < 5; i++) {
      const c = url.charAt(start + i)
      if (c === '@' || c === '|' || c === '*' || c === '^') {
        start += i + 1
        broken = true
        break
      }
    }
    if (broken) {
      continue
    }
    result.push(url.substring(start, start + 5))
    start++
  }
  return result.length === 0 ? null : result
}

// 按分隔符切分（跳过空段）
export function splitSkipEmpty(text: string, sep: string): string[] {
  if (text.length === 0) {
    return []
  }
  const result: string[] = []
  let current = ''
  for (let i = 0; i < text.length; i++) {
    if (text.charAt(i) === sep) {
      if (current !== '') {
        result.push(current)
        current = ''
      }
    } else {
      current += text.charAt(i)
    }
  }
  if (current !== '') {
    result.push(current)
  }
  return result
}

// ^ 通配可匹配的非 URL 字符
function isSeparatorChar(c: string): boolean {
  return c === '/' || c === '.'
}

// ^ 可匹配字符判定
function isWildcardStopChar(c: string): boolean {
  return !((c >= '0' && c <= '9') || (c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z') ||
    c === '_' || c === '-' || c === '.' || c === '%')
}

// 规则首尾补 *
export function padWithStars(pattern: string): string {
  let str = pattern
  if (str.charAt(0) !== '*') {
    str = `*${str}`
  }
  if (str.charAt(str.length - 1) !== '*') {
    str = `${str}*`
  }
  return str
}

// ABP 通配匹配（^ 分隔符、| 斜杠点、* 任意）
export function abpWildcardMatch(pattern: string, url: string): boolean {
  let p = 0
  let u = 0
  let starP = -1
  let starU = -1
  while (u < url.length) {
    if (p < pattern.length && ((pattern.charAt(p) === '^' && isWildcardStopChar(url.charAt(u)))
      || (pattern.charAt(p) === '|' && isSeparatorChar(url.charAt(u)))
      || pattern.charAt(p) === url.charAt(u))) {
      u++
      p++
    } else if (p < pattern.length && pattern.charAt(p) === '*') {
      starP = p
      p++
      starU = u
    } else {
      if (starP === -1) {
        return false
      }
      p = starP + 1
      starU++
      u = starU
    }
  }
  while (p < pattern.length && pattern.charAt(p) === '*') {
    p++
  }
  return p === pattern.length
}

// ---- 网络规则 ----

// 类型位映射
export const TYPE_SCRIPT = 32
export const TYPE_OTHER = 16
export const TYPE_IMAGE = 64
export const TYPE_STYLESHEET = 128
export const TYPE_SUBDOCUMENT = 256
export const TYPE_DOCUMENT = 512
export const TYPE_MEDIA = 1024
export const TYPE_FONT = 2048
export const TYPE_POPUP = 4096
export const TYPE_WEBSOCKET = 8192
export const TYPE_XHR = 16384
export const TYPE_DTD = 16
export const TYPE_ALL_MASK = 32752
