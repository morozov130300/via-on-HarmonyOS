// 只匹配域名或其子域名，忽略大小写，避免误命中相似域名。
function matchesSite(host: string, domains: string[]): boolean {
  const name = host.toLowerCase().split('?')[0].split('#')[0]
  return domains.some((domain: string): boolean => name === domain || name.endsWith('.' + domain))
}

const AD_EXEMPT: string[] = ['youku.com', 'iqiyi.com', 'mgtv.com', 'qq.com', 'c.gdt.qq.com']
const MEDIA_EXEMPT: string[] = ['v.qq.com', 'youku.com', 'iqiyi.com', 'mgtv.com', 'bilibili.com',
  'ximalaya.com', 'film.qq.com']
const SCRIPT_EXEMPT: string[] = ['v.qq.com', 'film.qq.com']

export function skipsAdBlocking(host: string): boolean {
  return matchesSite(host, AD_EXEMPT)
}

export function skipsMediaDetection(host: string): boolean {
  return matchesSite(host, MEDIA_EXEMPT)
}

export function skipsUserScripts(host: string): boolean {
  return matchesSite(host, SCRIPT_EXEMPT)
}
