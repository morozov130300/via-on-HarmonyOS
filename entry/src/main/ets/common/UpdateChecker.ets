import { bundleManager } from '@kit.AbilityKit'
import { http } from '@kit.NetworkKit'
import { decodeNamedRefs, decodeNumericRefs } from './BookmarkHtml'

const PUBLIC_REPOSITORY: string = 'morozov130300/via-on-HarmonyOS'
export const PUBLIC_REPOSITORY_URL: string = `https://github.com/${PUBLIC_REPOSITORY}`
const RELEASES_API: string = `https://api.github.com/repos/${PUBLIC_REPOSITORY}/releases`
const RELEASES_URL: string = PUBLIC_REPOSITORY_URL + '/releases'
const TAG_URL: string = RELEASES_URL + '/tag/'
const PAGE_SIZE: number = 100

interface GitHubRelease {
  prerelease: boolean
  draft: boolean
  name: string | null
  tag_name: string
  html_url: string
  body: string | null
}

export interface UpdateInfo {
  versionCode: number
  title: string
  notes: string
  url: string
}

export class UpdateChecker {
  static getLocalVersion(): bundleManager.BundleInfo | null {
    try {
      return bundleManager.getBundleInfoForSelfSync(bundleManager.BundleFlag.GET_BUNDLE_INFO_DEFAULT)
    } catch {
      return null
    }
  }

  private static async fetchPage(page: number, web: boolean): Promise<http.HttpResponse | null> {
    const url = web ? RELEASES_URL + (page === 1 ? '' : '?page=' + page)
      : `${RELEASES_API}?per_page=${PAGE_SIZE}&page=${page}`
    const request = http.createHttp()
    try {
      return await request.request(url, {
        method: http.RequestMethod.GET,
        header: {
          'Accept': web ? 'text/html' : 'application/vnd.github+json',
          'User-Agent': PUBLIC_REPOSITORY
        },
        expectDataType: http.HttpDataType.STRING,
        usingCache: false,
        connectTimeout: 10000,
        readTimeout: 10000
      })
    } catch {
      return null
    } finally {
      request.destroy()
    }
  }

  private static rateLimited(response: http.HttpResponse): boolean {
    const headers = response.header as Record<string, string>
    return response.responseCode === 429 || (response.responseCode === 403 &&
      (headers['x-ratelimit-remaining'] === '0' || headers['X-RateLimit-Remaining'] === '0' ||
        (typeof response.result === 'string' && /rate limit/i.test(response.result))))
  }

  private static plainText(html: string): string {
    const text = html.replace(/<br\s*\/?>|<\/(?:p|li|h[1-6])>/gi, '\n').replace(/<[^>]+>/g, '')
    return decodeNamedRefs(decodeNumericRefs(text)).trim()
  }

  // 限流时逐条读取公开发布页。仅识别标题区的预发布徽标，忽略正文中的链接和标记。
  private static parseWebPage(html: string): GitHubRelease[] {
    const sections = html.match(/<section\b[^>]*\bid="release-[^"]+"[^>]*>[\s\S]*?<\/section>/gi)
    if (sections === null) {
      if (/There aren['’]t any releases here/i.test(html)) {
        return []
      }
      throw new Error('Invalid releases page')
    }
    const releases: GitHubRelease[] = []
    for (const section of sections) {
      const body = section.match(/<div\b[^>]*\bclass="[^"]*\bmarkdown-body\b[^"]*"[^>]*>([\s\S]*?)<\/div>/i)
      const header = body === null ? section : section.substring(0, body.index)
      if (!/<span\b[^>]*\bclass="[^"]*\bLabel\b[^"]*"[^>]*>\s*Pre-release\s*<\/span>/i.test(header)) {
        continue
      }
      const link = header.match(/<a\b[^>]*\bhref="([^"]+\/releases\/tag\/[^"]+)"[^>]*>([\s\S]*?)<\/a>/i)
      if (link === null) {
        throw new Error('Missing prerelease link')
      }
      const href = decodeNamedRefs(link[1])
      const url = href.startsWith('/') ? 'https://github.com' + href : href
      if (!url.startsWith(TAG_URL)) {
        throw new Error('Unexpected prerelease link')
      }
      releases.push({
        prerelease: true,
        draft: false,
        name: UpdateChecker.plainText(link[2]),
        tag_name: url.substring(TAG_URL.length),
        html_url: url,
        body: body === null ? '' : UpdateChecker.plainText(body[1])
      })
    }
    return releases
  }

  // 同一版本名可重复发包，构建号优先取发布标题中括号内的八位 versionCode。
  private static parseRelease(release: GitHubRelease): UpdateInfo | null {
    const name = release.name?.trim() ?? ''
    const tag = release.tag_name.trim()
    const code = name.match(/[（(]\s*(\d{8})\s*[)）]/) ??
      (name + ' ' + tag).match(/(?:versionCode\s*[:=]?\s*|(?:^|\s)v?\d+\.\d+\.\d+[-+_ ]+)(\d{8})(?!\d)/i)
    if (code === null) {
      return null
    }
    return {
      versionCode: Number(code[1]),
      title: name || tag,
      notes: release.body?.trim() ?? '',
      url: release.html_url
    }
  }

  // 只有请求成功且没有更高的预发布构建时才返回 null。
  static async check(): Promise<UpdateInfo | null> {
    const local = UpdateChecker.getLocalVersion()
    if (local === null || local.versionCode <= 0) {
      throw new Error('Missing local version')
    }
    let latest: UpdateInfo | null = null
    let hasPrerelease = false
    let web = false
    let page = 1
    while (true) {
      const response = await UpdateChecker.fetchPage(page, web)
      if (response === null) {
        throw new Error('Release request failed')
      }
      if (!web && UpdateChecker.rateLimited(response)) {
        // 网页与接口的每页条数不同，切换时从第一页开始。
        web = true
        page = 1
        continue
      }
      if (response.responseCode !== 200 || typeof response.result !== 'string') {
        throw new Error('Invalid release response')
      }
      const text = response.result
      const releases = web ? UpdateChecker.parseWebPage(text) : JSON.parse(text) as GitHubRelease[]
      if (!Array.isArray(releases)) {
        throw new Error('Invalid release list')
      }
      for (const release of releases) {
        if (release.prerelease !== true || release.draft !== false) {
          continue
        }
        hasPrerelease = true
        const info = UpdateChecker.parseRelease(release)
        if (info !== null && (latest === null || info.versionCode > latest.versionCode)) {
          latest = info
        }
      }
      const hasNext = web ? /<a\b[^>]*\brel="next"[^>]*>/i.test(text) : releases.length === PAGE_SIZE
      if (!hasNext) {
        break
      }
      page++
    }
    if (hasPrerelease && latest === null) {
      throw new Error('Missing prerelease version')
    }
    if (latest === null || latest.versionCode <= local.versionCode) {
      return null
    }
    if (!latest.url.startsWith(TAG_URL) || latest.url.length === TAG_URL.length) {
      throw new Error('Invalid prerelease URL')
    }
    return latest
  }
}
