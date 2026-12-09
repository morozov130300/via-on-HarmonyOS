import { util } from '@kit.ArkTS'

// uia://(v://) 深链内部命令协议解析。
// 入口链路：鸿蒙侧 EntryAbility.extractEntryUrl（uia scheme want）→ AppStorage/emitter → Index.handleInternalCmd。

export const UIA_CMD_EVENT_ID = 10004
// 页面重定向确认：TabWeb 内的导航拦截无法直接画宿主级 Snackbar，经此事件交给 Index 呈现
// 「允许页面重定向到 %s 吗？」+「允许一次」。
export const UIA_REDIRECT_EVENT_ID: number = 10012
// 站点设定页返回时通知当前标签：清站点缓存标签位 + 重新应用 UA/缩放/JS/图像等站点级设置 + reload。
// 站点设定页在 NavDestination 栈内，拿不到目标 TabWeb，经此事件交 Index 转发给当前标签。
export const UIA_SITE_CONF_CHANGED_EVENT_ID: number = 10013

// 命令 → 动作对照：
// folder://X → 书签文件夹（主页型 2/11 时进主页文件夹，否则进文件夹页）
// history:// → 历史页
// v://blocker/jump?url= → 打开解码后 url
// v://error/jump?url= → 打开解码后 url
// v://scanner → 扫码
// v://skins → 皮肤页
// v://search[?q=] → 取 q；空→搜索界面，否则搜索
// v://history → 主页型 5 时进历史页，否则历史页
// v://downloader → 下载页
// v://readaloud → 朗读
// v://bookmarks[/?folder=&folderName=] → 书签页
// v://translator/translate?text= → 翻译文本弹窗
// v://tabs/restore?ids=&selected= → 恢复标签
// 非 v:// 的特殊 scheme（注意顺序在 v:// 判定之后）：
//   thunder:// / qqdl:// / flashget:// → 解出直链后下载
//   baidubox:// / baiduboxapp:// / baiduboxlite:// → 直接 return true（忽略）
//   file:// 且扩展名 pdf → 内置 PDF 查看器
//   其余 → 外部 Intent / 应用内跳转
// 其余 v://xxx → 通用分发：home→主页、log→日志页、offline→离线页、about→关于页、未知→catalog
export enum UiaCmdKind {
  NONE = 0,
  FOLDER = 1,
  HISTORY_URI = 2,
  BLOCKER_JUMP = 3,
  ERROR_JUMP = 4,
  SCANNER = 5,
  SKINS = 6,
  SEARCH = 7,
  HISTORY = 8,
  DOWNLOADER = 9,
  READ_ALOUD = 10,
  BOOKMARKS = 11,
  TRANSLATE_TEXT = 12,
  TABS_RESTORE = 13,
  HOME = 14,
  LOG = 15,
  OFFLINE = 16,
  ABOUT = 17,
  CATALOG = 18,
  // —— 非 v:// 特殊 scheme ——
  // 三种下载描述 scheme → 解直链后走下载管线
  SCHEME_DOWNLOAD = 19,
  // baidubox:// / baiduboxapp:// / baiduboxlite:// → 忽略，不打开
  SCHEME_IGNORED = 20,
  // file:// 且扩展名 pdf → 内置 PDF 查看器
  SCHEME_PDF = 21
}

export class UiaDeepLink {
  kind: UiaCmdKind = UiaCmdKind.NONE
  url: string = ''
  query: string = ''
  text: string = ''
  folder: string = ''
  folderName: string = ''
  ids: string[] = []
  selected: string = ''
}

// 忽略大小写前缀匹配
function hasPrefix(text: string, prefix: string): boolean {
  return text.length >= prefix.length &&
    prefix.toLowerCase() === text.substring(0, prefix.length).toLowerCase()
}

// 前缀匹配 + 紧随字符为 '?' 或 '/'
function hasPrefixSep(text: string, prefix: string): boolean {
  if (!hasPrefix(text, prefix)) {
    return false
  }
  if (text.length <= prefix.length) {
    return true
  }
  const next: string = text.charAt(prefix.length)
  return next === '?' || next === '/'
}

// 严格 http:// 或 https://（忽略大小写），
// 且要求长度足够（http 要 >6、https 要 >7）。
export function isStrictHttp(url: string): boolean {
  if (url.length > 6 && url.substring(0, 7).toLowerCase() === 'http://') {
    return true
  }
  return url.length > 7 && url.substring(0, 8).toLowerCase() === 'https://'
}

// 长度 > 10 且前 11 字符忽略大小写为 "javascript:"
export function isJavaScriptUrl(url: string): boolean {
  if (url.length <= 10) {
    return false
  }
  return url.substring(0, 11).toLowerCase() === 'javascript:'
}

// v0.i：URL 解码（失败回退原文）
function urlDecode(text: string): string {
  try {
    return decodeURIComponent(text)
  } catch (error) {
    return text
  }
}

// 取 q 参数值并解码
function extractQuery(text: string): string {
  const marker: string = 'q='
  const from: number = text.indexOf('?')
  if (from < 0) {
    return ''
  }
  let idx: number = text.indexOf(marker, from)
  while (idx >= 0) {
    const head: string = text.charAt(idx - 1)
    if (head === '?' || head === '&') {
      const start: number = idx + marker.length
      let end: number = text.indexOf('&', start)
      if (end < 0) {
        end = text.length
      }
      if (start >= end) {
        return ''
      }
      return urlDecode(text.substring(start, end))
    }
    idx = text.indexOf(marker, idx + 1)
  }
  return ''
}

// v://bookmarks 的 ?folder= 值（不解码，原样保留）
function extractFolder(text: string): string {
  const marker: string = '?folder='
  const idx: number = text.indexOf(marker)
  if (idx < 0) {
    return ''
  }
  const start: number = idx + marker.length
  let end: number = text.indexOf('&', start)
  if (end < 0) {
    end = text.length
  }
  return text.substring(start, end)
}

// &folderName= 值（解码）
function extractFolderName(text: string): string {
  const marker: string = '&folderName='
  const idx: number = text.indexOf(marker)
  if (idx < 0) {
    return ''
  }
  const start: number = idx + marker.length
  let end: number = text.indexOf('&', start)
  if (end < 0) {
    end = text.length
  }
  return urlDecode(text.substring(start, end))
}

// 取 URL 扩展名（忽略大小写）。
// 从串尾反向扫：'#'/'?' 收缩右界、'.' 记录起点、'/' 截断。
function urlExtension(url: string): string {
  let right: number = url.length
  let dotIndex: number = -1
  let i: number = url.length - 1
  while (i >= 0) {
    const ch: string = url.charAt(i)
    if (ch === '#' || ch === '?') {
      right = i
    } else if (ch === '.') {
      if (dotIndex === -1 || dotIndex > right) {
        dotIndex = i + 1
      }
    } else if (ch === '/') {
      if (dotIndex === -1 || dotIndex > right ||
        (i >= 2 && url.charAt(i - 1) === '/' && url.charAt(i - 2) === ':')) {
        return ''
      }
      break
    }
    i--
  }
  if (dotIndex === -1 || dotIndex >= right) {
    return ''
  }
  return url.substring(dotIndex, right).toLowerCase()
}

// Base64 解码（失败回退空串）
function base64Decode(text: string): string {
  try {
    const helper: util.Base64Helper = new util.Base64Helper()
    const bytes: Uint8Array = helper.decodeSync(text)
    return util.TextDecoder.create('utf-8').decodeToString(bytes)
  } catch (error) {
    return ''
  }
}

// 迅雷/快车/QQ 旋风三种下载描述 scheme 解出真实直链。
//   thunder://  解码后去掉首尾各 2 字符（AA...ZZ）
//   qqdl://     直接解码
//   flashget:// 解码后去掉 "[FLASHGET]"
export function decodeDownloadScheme(raw: string): string {
  const text: string = raw.trim()
  let decoded: string = ''
  if (text.startsWith('thunder://')) {
    const body: string = base64Decode(text.replace('thunder://', ''))
    if (body.length > 4) {
      decoded = body.substring(2, body.length - 2)
    }
  } else if (text.startsWith('qqdl://')) {
    decoded = base64Decode(text.replace('qqdl://', ''))
  } else if (text.startsWith('flashget://')) {
    decoded = base64Decode(text.replace('flashget://', '')).replace('[FLASHGET]', '')
  }
  return decoded.trim()
}

// 非 v:// 的 scheme 分流（顺序即代码顺序，不可调换）。
//  thunder:// / qqdl:// / flashget:// → 解直链后下载（空直链则忽略）
//  baidubox:// / baiduboxapp:// / baiduboxlite:// → return true（什么都不做）
//  file:// 且扩展名 == "pdf" → 内置 PDF 查看器
//  其余 → 外部 Intent，鸿蒙侧由系统 want 打开，本命令表不处理
function parseSpecialScheme(text: string): UiaDeepLink | null {
  const result: UiaDeepLink = new UiaDeepLink()
  if (text.startsWith('thunder://') || text.startsWith('qqdl://') || text.startsWith('flashget://')) {
    const link: string = decodeDownloadScheme(text)
    if (link === '') {
      // 直链为空时仍视为已消费，只是不发起下载
      result.kind = UiaCmdKind.SCHEME_IGNORED
      return result
    }
    result.kind = UiaCmdKind.SCHEME_DOWNLOAD
    result.url = link
    return result
  }
  if (text.startsWith('baidubox://') || text.startsWith('baiduboxapp://') ||
    text.startsWith('baiduboxlite://')) {
    result.kind = UiaCmdKind.SCHEME_IGNORED
    return result
  }
  if (text.startsWith('file://') && urlExtension(text) === 'pdf') {
    result.kind = UiaCmdKind.SCHEME_PDF
    result.url = text
    return result
  }
  return null
}

// uia:// → v://（前 6 位忽略大小写匹配即替换）。
// 豁免项5：本工程对外协议为 uia://；via:// 深链（清单仍声明 scheme via）
// 同样归一到 v:// 处理，避免被当网页 URL 塞进标签。
export function parseUiaDeepLink(raw: string): UiaDeepLink | null {
  let text: string = raw
  if (text.length >= 6 && 'uia://'.toLowerCase() === text.substring(0, 6).toLowerCase()) {
    text = 'v://' + text.substring(6)
  } else if (text.length >= 6 && 'via://'.toLowerCase() === text.substring(0, 6).toLowerCase()) {
    text = 'v://' + text.substring(6)
  }
  const result: UiaDeepLink = new UiaDeepLink()
  // 分发顺序逐一对齐
  if (hasPrefix(text, 'folder://')) {
    result.kind = UiaCmdKind.FOLDER
    result.url = text.substring(9)
    return result
  }
  if (hasPrefix(text, 'history://')) {
    result.kind = UiaCmdKind.HISTORY_URI
    return result
  }
  // 先判定是否 v://。非 v:// 才进入下面的
  // 「特殊 scheme → 外部拉起」分支；v:// 继续走后面的内部命令表。
  if (!hasPrefix(text, 'v://')) {
    return parseSpecialScheme(text)
  }
  // 两条跳转分支的守卫条件不同，必须分别对齐：
  //  · blocker/jump：取 url 后要求严格 http:// 或 https:// 前缀才打开，否则不打开。
  //  · error/jump：取 url 后要求非空且非 javascript: 才打开，
  //    即明确阻止 error/jump 打开 javascript: URL（安全约束）。
  if (hasPrefix(text, 'v://blocker/jump?url=')) {
    const jump: string = urlDecode(text.substring(21))
    if (isStrictHttp(jump)) {
      result.kind = UiaCmdKind.BLOCKER_JUMP
      result.url = jump
    }
    return result
  }
  // error/jump：取参后要求非空且非 javascript: 才打开。
  // 即在解析层就拒绝把 javascript: URL 变成可执行跳转（安全约束）。
  if (hasPrefix(text, 'v://error/jump?url=')) {
    let end: number = text.indexOf('&', 19)
    if (end < 0) {
      end = text.length
    }
    const jump: string = urlDecode(text.substring(19, end))
    if (jump !== '' && !isJavaScriptUrl(jump)) {
      result.kind = UiaCmdKind.ERROR_JUMP
      result.url = jump
    }
    return result
  }
  if (hasPrefixSep(text, 'v://scanner')) {
    result.kind = UiaCmdKind.SCANNER
    return result
  }
  if (hasPrefixSep(text, 'v://skins')) {
    result.kind = UiaCmdKind.SKINS
    return result
  }
  if (hasPrefixSep(text, 'v://search')) {
    result.kind = UiaCmdKind.SEARCH
    result.query = extractQuery(text)
    return result
  }
  if (hasPrefixSep(text, 'v://history')) {
    result.kind = UiaCmdKind.HISTORY
    return result
  }
  if (hasPrefixSep(text, 'v://downloader')) {
    result.kind = UiaCmdKind.DOWNLOADER
    return result
  }
  if (hasPrefixSep(text, 'v://readaloud')) {
    result.kind = UiaCmdKind.READ_ALOUD
    return result
  }
  if (hasPrefixSep(text, 'v://bookmarks')) {
    result.kind = UiaCmdKind.BOOKMARKS
    result.folder = extractFolder(text)
    result.folderName = extractFolderName(text)
    return result
  }
  if (hasPrefix(text, 'v://translator/translate?text=')) {
    result.kind = UiaCmdKind.TRANSLATE_TEXT
    let end: number = text.indexOf('&', 30)
    if (end < 0) {
      end = text.length
    }
    result.text = urlDecode(text.substring(30, end))
    return result
  }
  if (hasPrefix(text, 'v://tabs')) {
    // 仅 /restore?ids= 变体有动作；纯 v://tabs 为 no-op
    const restoreIdx: number = text.indexOf('/restore?ids=')
    if (restoreIdx < 0) {
      return result
    }
    const idsStart: number = restoreIdx + '/restore?ids='.length
    const selectedIdx: number = text.indexOf('&selected=')
    let idsText: string
    if (selectedIdx < 0) {
      idsText = text.substring(idsStart)
      result.selected = ''
    } else {
      idsText = text.substring(idsStart, selectedIdx)
      result.selected = text.substring(selectedIdx + '&selected='.length)
    }
    result.kind = UiaCmdKind.TABS_RESTORE
    result.ids = idsText.split(',')
    return result
  }
  // 通用 v://xxx → host 段分发
  let segEnd: number = text.indexOf('/', 4)
  if (segEnd < 0) {
    segEnd = text.indexOf('?', 4)
  }
  if (segEnd < 0) {
    segEnd = text.length
  }
  const segment: string = text.substring(4, segEnd)
  if (segment === 'home') {
    result.kind = UiaCmdKind.HOME
  } else if (segment === 'log') {
    result.kind = UiaCmdKind.LOG
  } else if (segment === 'offline') {
    result.kind = UiaCmdKind.OFFLINE
  } else if (segment === 'about') {
    result.kind = UiaCmdKind.ABOUT
  } else {
    // 未知段默认 → catalog（站点目录页）
    result.kind = UiaCmdKind.CATALOG
  }
  return result
}

// —— 外部应用拉起链接分类 ——
// GENERIC 走 openLink/隐式 Want 拉起；DIAL/SMS/MAIL/BUNDLE 走各专用 API。
export enum AppLaunchKind {
  GENERIC = 0,
  DIAL = 1,
  SMS = 2,
  MAIL = 3,
  BUNDLE = 4
}

export class AppLaunchTarget {
  kind: AppLaunchKind = AppLaunchKind.GENERIC
  // 实际用于拉起的链接（intent:// 已解出 scheme 链接；tg: 已归一为 tg://）
  link: string = ''
  // DIAL 专用：tel: 后的电话号码
  phone: string = ''
  // BUNDLE 专用：intent:// 无 scheme= 时按 package= 显式拉起
  bundleName: string = ''
}

// intent://host/path#Intent;scheme=a;package=b;end
// → data = a://host/path，package=b 作为目标约束。仅解析 scheme=/package= 两个参数。
// 无 #Intent; 段 = 解析失败 → 返回 null → 走内部加载。
function parseIntentUri(url: string): AppLaunchTarget | null {
  const body: string = url.substring('intent://'.length)
  const hash: number = body.indexOf('#Intent;')
  if (hash < 0) {
    return null
  }
  const hostPath: string = body.substring(0, hash)
  const params: string = body.substring(hash + '#Intent;'.length)
  let end: number = params.indexOf(';end')
  if (end < 0) {
    end = params.length
  }
  let scheme: string = ''
  let pkg: string = ''
  const segments: string[] = params.substring(0, end).split(';')
  for (let i = 0; i < segments.length; i++) {
    const seg: string = segments[i]
    if (seg.startsWith('scheme=')) {
      scheme = seg.substring('scheme='.length)
    } else if (seg.startsWith('package=')) {
      pkg = seg.substring('package='.length)
    }
  }
  const target: AppLaunchTarget = new AppLaunchTarget()
  if (scheme !== '') {
    target.kind = AppLaunchKind.GENERIC
    target.link = scheme + '://' + hostPath
    return target
  }
  if (pkg !== '') {
    target.kind = AppLaunchKind.BUNDLE
    target.bundleName = pkg
    return target
  }
  return null
}

// 含 "://" 分支的排除表：file/http/https/v:///
// folder:///data:/javascript:/ftp:// / tg:/view-source:。
// uia/folder/history 由 parseUiaDeepLink 在调用方先行消费；about/blob/asset/resource/inline/
// content/ws/wss 为 ArkWeb 与本应用内部 scheme，照内部加载处理。
const GENERIC_EXCLUDED: string[] = [
  'file', 'http', 'https', 'ftp', 'data', 'javascript', 'view-source', 'tg',
  'v', 'uia', 'folder', 'history', 'about', 'blob', 'asset', 'resource', 'inline', 'content', 'ws', 'wss'
]

// 逐段判定哪些链接要交给系统拉起外部应用。
// 顺序固定：mailto → tel/sms → intent:// → magnet: → tg: → 含 :// → 裸 scheme。
export function parseAppLaunch(raw: string): AppLaunchTarget | null {
  const url: string = raw
  if (url.startsWith('mailto:')) {
    const target: AppLaunchTarget = new AppLaunchTarget()
    target.kind = AppLaunchKind.MAIL
    target.link = url
    return target
  }
  if (url.startsWith('tel:')) {
    const target: AppLaunchTarget = new AppLaunchTarget()
    target.kind = AppLaunchKind.DIAL
    target.phone = url.substring('tel:'.length)
    return target
  }
  if (url.startsWith('sms:')) {
    const target: AppLaunchTarget = new AppLaunchTarget()
    target.kind = AppLaunchKind.SMS
    target.link = url
    return target
  }
  if (url.startsWith('intent://')) {
    return parseIntentUri(url)
  }
  if (url.startsWith('magnet:')) {
    const target: AppLaunchTarget = new AppLaunchTarget()
    target.kind = AppLaunchKind.GENERIC
    target.link = url
    return target
  }
  if (url.startsWith('tg:')) {
    const target: AppLaunchTarget = new AppLaunchTarget()
    target.kind = AppLaunchKind.GENERIC
    target.link = url.startsWith('tg://') ? url : 'tg://' + url.substring(url.indexOf('tg:') + 'tg:'.length)
    return target
  }
  const schemeIdx: number = url.indexOf('://')
  if (schemeIdx > 0) {
    const scheme: string = url.substring(0, schemeIdx).toLowerCase()
    if (GENERIC_EXCLUDED.indexOf(scheme) >= 0) {
      return null
    }
    const target: AppLaunchTarget = new AppLaunchTarget()
    target.kind = AppLaunchKind.GENERIC
    target.link = url
    return target
  }
  // 裸 scheme：str.indexOf(':') > 0 且非 data:/javascript:/about: → 外部拉起
  const colonIdx: number = url.indexOf(':')
  if (colonIdx > 0 && !url.startsWith('data:') && !url.startsWith('javascript:') && !url.startsWith('about:')) {
    const target: AppLaunchTarget = new AppLaunchTarget()
    target.kind = AppLaunchKind.GENERIC
    target.link = url
    return target
  }
  return null
}
