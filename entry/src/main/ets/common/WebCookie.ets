import { webview } from '@kit.ArkWeb'
import { url as arkUrl, util } from '@kit.ArkTS'
import { resourceManager } from '@kit.LocalizationKit'
import { BusinessError } from '@kit.BasicServicesKit'

export function freshWebCookie(url: string): string {
  try {
    return webview.WebCookieManager.fetchCookieSync(url)
  } catch {
    return ''
  }
}

// 网页详情使用完整地址和当前标签的存储区，包含该页面的第一方分区。
export function readSiteCookies(pageUrl: string, incognito: boolean): string {
  try {
    return webview.WebCookieManager.fetchCookieSync(pageUrl, incognito, true)
  } catch (error) {
    if ((error as BusinessError).code === 17100002) {
      return ''
    }
    throw new Error('Cannot read site cookies')
  }
}

export function applyCookiePolicy(enabled: boolean, blockThirdParty: boolean): void {
  try {
    webview.WebCookieManager.putAcceptCookieEnabled(enabled)
    webview.WebCookieManager.putAcceptThirdPartyCookieEnabled(enabled && !blockThirdParty)
  } catch {
    console.error('Failed to apply cookie settings')
  }
}

export function cookieSiteHost(pageUrl: string): string {
  if (!/^https?:\/\//i.test(pageUrl)) {
    return ''
  }
  try {
    return arkUrl.URL.parseURL(pageUrl).hostname.toLowerCase()
  } catch {
    return ''
  }
}

// 只向上匹配到可注册域。公共后缀表含通配符及例外，IP 和单标签主机只匹配自身。
async function cookieHosts(host: string, resources: resourceManager.ResourceManager): Promise<Set<string>> {
  const hosts = new Set<string>([host])
  if (host.includes(':') || /^[\d.]+$/.test(host) || !host.includes('.') || host.endsWith('.')) {
    return hosts
  }
  const data = await resources.getRawFileContent('cookie_suffixes.dat')
  const rules = new Set<string>(util.TextDecoder.create('utf-8').decodeToString(data).split(/\r?\n/))
  let domain = host
  while (domain.includes('.')) {
    const parent = domain.substring(domain.indexOf('.') + 1)
    if (rules.has('!' + domain)) {
      hosts.add(domain)
      break
    }
    if (rules.has(domain) || rules.has('*.' + parent)) {
      break
    }
    hosts.add(domain)
    domain = parent
  }
  return hosts
}

function cookieDomain(cookie: webview.WebHttpCookie): string {
  return cookie.domain.replace(/^\./, '').toLowerCase()
}

// 按存储键逐条过期，保留仅主机与域 Cookie 的区别以及同名的不同路径。
function expireCookie(cookie: webview.WebHttpCookie, incognito: boolean, partitionScheme: string): Promise<void> {
  const host = cookieDomain(cookie)
  const partitioned = partitionScheme !== ''
  let header = cookie.name + '=; Max-Age=0; Path=' + cookie.path
  if (cookie.domain.startsWith('.')) {
    header += '; Domain=' + host
  }
  if (cookie.isSecure || partitioned) {
    header += '; Secure'
  }
  if (partitioned) {
    header += '; Partitioned'
  }
  if (cookie.isHttpOnly) {
    header += '; HttpOnly'
  }
  // 分区键包含页面协议，过期地址仍须使用条目自身的主机，避免混淆父域的仅主机条目。
  const url = (partitionScheme || 'https:') + '//' + host + '/'
  return webview.WebCookieManager.configCookie(url, header, incognito, true)
}

export async function deleteSiteCookies(pageUrl: string, incognito: boolean,
  resources: resourceManager.ResourceManager): Promise<boolean> {
  const host = cookieSiteHost(pageUrl)
  if (!host) {
    return false
  }
  const hosts = await cookieHosts(host, resources)
  const matches = (cookie: webview.WebHttpCookie): boolean => hosts.has(cookieDomain(cookie))
  let pending = (await webview.WebCookieManager.fetchAllCookies(incognito)).filter(matches)
  // 枚举结果不含分区键。先处理普通条目，仅对复查仍存在的条目尝试第一方分区。
  for (const partitionScheme of ['', pageUrl.slice(0, pageUrl.indexOf(':') + 1).toLowerCase()]) {
    if (pending.length === 0) {
      break
    }
    for (const cookie of pending) {
      try {
        await expireCookie(cookie, incognito, partitionScheme)
      } catch {
        // 单项被内核拒绝时继续处理其余条目，最终以实际剩余数量判断。
      }
    }
    pending = (await webview.WebCookieManager.fetchAllCookies(incognito)).filter(matches)
  }
  if (!incognito) {
    await webview.WebCookieManager.saveCookieAsync()
  }
  return pending.length === 0 && readSiteCookies(pageUrl, incognito) === ''
}
