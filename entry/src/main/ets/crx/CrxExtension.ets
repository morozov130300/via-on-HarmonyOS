import { util } from '@kit.ArkTS'
import { i18n } from '@kit.LocalizationKit'
import { CrxArchive, requireCrx } from './CrxArchive'
import { CrxRules } from './CrxRules'

export interface CrxContent {
  matches: string[]
  exclude_matches?: string[]
  include_globs?: string[]
  exclude_globs?: string[]
  all_frames?: boolean
  match_about_blank?: boolean
  match_origin_as_fallback?: boolean
  js?: string[]
  css?: string[]
  run_at?: string
  world?: string
}

export interface CrxInstallEvent {
  reason: string
  previousVersion?: string
}

interface CrxBackground {
  scripts?: string[]
  page?: string
  service_worker?: string
  type?: string
}

interface CrxPopup {
  default_popup?: string
}

interface CrxSandbox {
  pages: string[]
}

interface CrxResource {
  matches?: string[]
  resources: string[]
}

interface CrxRuleSet {
  enabled: boolean
  path: string
}

interface CrxDeclarative {
  rule_resources: CrxRuleSet[]
}

interface CrxFileHandler {
  action: string
  accept: Record<string, string[]>
}

interface CrxFileAction {
  action: string
  mime: string
}

interface CrxCsp {
  extension_pages?: string
}

interface CrxManifest {
  mime_types_handler?: string
  mime_types?: string[]
  file_handlers?: CrxFileHandler[]
  content_security_policy?: CrxCsp | string
  manifest_version: number
  version: string
  name: string
  description?: string
  icons?: Record<string, string>
  optional_permissions?: string[]
  optional_host_permissions?: string[]
  default_locale?: string
  content_scripts?: CrxContent[]
  permissions?: string[]
  host_permissions?: string[]
  background?: CrxBackground
  action?: CrxPopup
  browser_action?: CrxPopup
  page_action?: CrxPopup
  sandbox?: CrxSandbox
  commands?: Object
  web_accessible_resources?: (string | CrxResource)[]
  declarative_net_request?: CrxDeclarative
  options_page?: string
  options_ui?: CrxOptions
  side_panel?: Object
  chrome_url_overrides?: Object
}

interface CrxOptions {
  page?: string
}

export interface RegisteredScript {
  id: string
  matches: string[]
  excludeMatches?: string[]
  js: ScriptSource[]
  allFrames?: boolean
  runAt?: string
}

interface ScriptSource {
  code?: string
  file?: string
}

export class CrxPreferences {
  privateMode: boolean = false
  files: boolean = false
  users: boolean = false
  pinned: boolean = false
  errors: boolean = false
  mode: number = 0
  sites: string[] = []
  grants: string[] = []
}

interface CrxTranslation {
  message: string
}

function validPattern(pattern: string): boolean {
  return pattern.startsWith('file:///') || pattern === '<all_urls>' || /^(\*|https?):\/\/(\*|(\*\.)?[\w.-]+)\/[^#]*$/i.test(pattern)
}

function strings(list: string[] | undefined): string[] {
  if (list === undefined) {
    return []
  }
  requireCrx(Array.isArray(list) && list.length <= 512 &&
    list.every((s: string): boolean => typeof s === 'string' && s.length > 0 && s.length <= 2048))
  return list
}

// 逐段处理通配符，清单文本不会作为正则表达式执行。
function wildcard(pattern: string, text: string, question: boolean = false): boolean {
  let i = 0
  let j = 0
  let star = -1
  let mark = 0
  while (j < text.length) {
    if (pattern[i] === '*') {
      star = i++
      mark = j
    } else if (pattern[i] === text[j] || (question && pattern[i] === '?')) {
      i++
      j++
    } else if (star >= 0) {
      i = star + 1
      j = ++mark
    } else {
      return false
    }
  }
  while (pattern[i] === '*') {
    i++
  }
  return i === pattern.length
}

export function crxMatches(pattern: string, address: string): boolean {
  if (address.startsWith('file:///')) {
    return pattern === '<all_urls>' || (pattern.startsWith('file:///') && wildcard(pattern, address))
  }
  const parts = /^(https?):\/\/(?:[^/?#]*@)?([^:/?#]+)(?::\d+)?(\/[^#]*)?(?:#.*)?$/i.exec(address)
  if (!parts) {
    return false
  }
  if (pattern === '<all_urls>') {
    return true
  }
  const rule = /^(\*|https?):\/\/([^/]+)(\/.*)$/i.exec(pattern)
  if (!rule || (rule[1] !== '*' && rule[1].toLowerCase() !== parts[1].toLowerCase())) {
    return false
  }
  const host = parts[2].toLowerCase()
  const filter = rule[2].toLowerCase()
  return (filter === '*' || filter === host || (filter.startsWith('*.') &&
    (host === filter.substring(2) || host.endsWith(filter.substring(1))))) && wildcard(rule[3], parts[3] || '/')
}

function matchesContent(script: CrxContent, address: string, top: boolean): boolean {
  return (top || script.all_frames === true) &&
    script.matches.some((p: string): boolean => crxMatches(p, address)) &&
    !(script.exclude_matches ?? []).some((p: string): boolean => crxMatches(p, address)) &&
    (!script.include_globs || script.include_globs.some((p: string): boolean => wildcard(p, address, true))) &&
    !(script.exclude_globs ?? []).some((p: string): boolean => wildcard(p, address, true))
}

@ObservedV2
export class CrxExtension {
  @Trace prefs: CrxPreferences = new CrxPreferences()
  @Trace logs: string[] = []
  @Trace running: string[] = []
  @Trace registered: RegisteredScript[] = []
  options: string = ''
  description: string = ''
  icon: string = ''

  log(message: string): void {
    if (this.prefs.errors) {
      this.logs = [new Date().toLocaleTimeString() + '  ' + message.slice(0, 500)].concat(this.logs.slice(0, 49))
    }
  }

  grantedTab: number = -1
  grantedSite: string = ''

  permits(url: string, tab: number = -1): boolean {
    if (url.startsWith('file://')) {
      return this.prefs.files
    }
    if (this.prefs.mode === 2 && this.grantedTab === tab && tab >= 0 && this.grantedSite !== '') {
      return this.grantedSite === this.site(url)
    }
    return this.prefs.mode === 0 || (this.prefs.mode === 1 && this.prefs.sites.includes(this.site(url)))
  }

  site(url: string): string {
    return /^https?:\/\/([^/?#@]+)(?:[/?#]|$)/i.exec(url)?.[1]?.toLowerCase() ?? ''
  }

  permissions(): string[] {
    return strings(this.manifest.permissions).concat(this.prefs.grants.filter((p: string): boolean =>
      !!this.manifest.optional_permissions?.includes(p)))
  }

  origins(): string[] {
    const patterns = strings(this.manifest.host_permissions).concat(this.permissions(),
      this.prefs.grants.filter((p: string): boolean => !!this.manifest.optional_host_permissions?.includes(p)))
    return patterns.filter((p: string): boolean => validPattern(p) && (!p.startsWith('file:') || this.prefs.files))
  }

  grantedOrigins(): string[] {
    const patterns = this.origins()
    if (this.prefs.mode === 0) {
      return patterns
    }
    const result = patterns.filter((p: string): boolean => p.startsWith('file:'))
    const sites = this.prefs.mode === 1 ? this.prefs.sites : []
    for (const site of sites) {
      for (const scheme of ['http://', 'https://']) {
        const address = scheme + site + '/'
        if (patterns.some((pattern: string): boolean => crxMatches(pattern, address))) {
          result.push(address + '*')
        }
      }
    }
    return result
  }

  userAllowed(): boolean {
    return this.prefs.users && this.permissions().includes('userScripts')
  }

  userMatches(address: string, top: boolean, tab: number): RegisteredScript[] {
    if (!this.userAllowed() || !this.permits(address, tab) ||
      !this.origins().some((p: string): boolean => crxMatches(p, address))) {
      return []
    }
    return this.registered.filter((s: RegisteredScript): boolean => (top || !!s.allFrames) &&
      s.matches.some((p: string): boolean => crxMatches(p, address)) &&
      !s.excludeMatches?.some((p: string): boolean => crxMatches(p, address)))
  }
  archive: CrxArchive
  manifest: CrxManifest
  id: string
  name: string
  @Trace enabled: boolean = true
  session: string = util.generateRandomUUID(false)
  origin: string
  scripts: CrxContent[] = []
  background: string = ''
  popup: string = ''
  sandboxPages: Set<string> = new Set<string>()
  frameSources: string = "'none'"
  mimeHandler: string = ''
  mimeTypes: Set<string> = new Set<string>()
  fileHandlers: Map<string, CrxFileAction> = new Map<string, CrxFileAction>()
  wasm: boolean = false
  messages: Record<string, CrxTranslation> = {}
  locale: string = i18n.System.getSystemLanguage().replace(/-/g, '_')
  access: Set<string> = new Set<string>()
  unsupported: Set<string> = new Set<string>()
  rules: CrxRules = new CrxRules()
  storage: boolean = false
  activeTab: boolean = false
  scripting: boolean = false
  storageAreas: Map<string, string> = new Map<string, string>()
  alarms: boolean = false
  installed?: CrxInstallEvent
  injection: string = ''

  constructor(archive: CrxArchive) {
    this.archive = archive
    this.id = archive.id
    this.origin = 'https://' + this.id + '.uia-crx.invalid/'
    const m = JSON.parse(archive.text('manifest.json')) as CrxManifest
    requireCrx(m.manifest_version === 2 || m.manifest_version === 3, 'format')
    requireCrx(typeof m.name === 'string' && m.name.length > 0 && typeof m.version === 'string' &&
      /^\d{1,5}(\.\d{1,5}){0,3}$/.test(m.version))
    this.manifest = m
    this.loadMessages(m.default_locale ?? '')
    const key = /^__MSG_(.+)__$/.exec(m.name)
    this.name = (key ? this.messages[key[1].toLowerCase()]?.message ?? m.name : m.name)
      .replace(/[\x00-\x1f\u202a-\u202e\u2066-\u2069]/g, ' ').slice(0, 128)
    const desc = m.description ?? ''
    const msg = /^__MSG_(.+)__$/.exec(desc)
    this.description = msg ? this.messages[msg[1].toLowerCase()]?.message ?? desc : desc
    const icons = m.icons ?? {} as Record<string, string>
    for (const size of Object.keys(icons).sort((a: string, b: string): number => Number(b) - Number(a))) {
      const path = icons[size].replace(/^\/+/, '')
      const bytes = this.archive.files.get(path)
      if (bytes && bytes.length <= 1024 * 1024 && /\.(png|webp|jpe?g)$/i.test(path)) {
        this.icon = 'data:image/' + path.split('.').pop()?.toLowerCase().replace('jpg', 'jpeg') +
          ';base64,' + new util.Base64Helper().encodeToStringSync(bytes)
        break
      }
    }
    this.loadContent(m.content_scripts ?? [])
    this.popup = m.action?.default_popup || m.browser_action?.default_popup || m.page_action?.default_popup || ''
    if (this.popup) {
      this.popup = this.path(this.popup)
    }
    for (const page of strings(m.sandbox?.pages)) {
      this.sandboxPages.add(this.path(page))
    }
    if (this.sandboxPages.size > 0) {
      this.frameSources = Array.from(this.sandboxPages).map((page: string): string =>
        this.origin + page.split('/').map((part: string): string => encodeURIComponent(part)
          .replace(/'/g, '%27').replace(/\*/g, '%2A')).join('/')).join(' ')
    }
    this.loadBackground(m.background)
    const csp = m.content_security_policy
    const policy = typeof csp === 'string' ? csp : csp?.extension_pages ?? ''
    this.wasm = /(?:^|;)\s*script-src\s+[^;]*'wasm-unsafe-eval'/.test(policy)
    if (typeof m.mime_types_handler === 'string' && m.mime_types_handler) {
      this.mimeHandler = this.path(m.mime_types_handler)
      for (const type of strings(m.mime_types)) {
        this.mimeTypes.add(type.trim().toLowerCase())
      }
    }
    if (Array.isArray(m.file_handlers)) {
      for (const handler of m.file_handlers) {
        if (typeof handler.action === 'string' && handler.accept) {
          const action = this.path(handler.action)
          for (const type of Object.keys(handler.accept)) {
            for (const suffix of strings(handler.accept[type])) {
              if (/^\.[a-z0-9]+$/i.test(suffix) && !this.fileHandlers.has(suffix.toLowerCase())) {
                this.fileHandlers.set(suffix.toLowerCase(), { action: action, mime: type.toLowerCase() })
              }
            }
          }
        }
      }
    }
    const permissions = strings(m.permissions)
    this.storage = permissions.includes('storage')
    this.activeTab = permissions.includes('activeTab')
    this.scripting = this.activeTab && (permissions.includes('scripting') || m.manifest_version === 2)
    this.alarms = permissions.includes('alarms')
    for (const p of permissions.concat(strings(m.host_permissions))) {
      if (p === '<all_urls>' || p.includes('://')) {
        this.access.add(p)
        this.unsupported.add('host_permissions: cross-origin fetch')
      } else if (!['storage', 'alarms', 'declarativeNetRequest', 'activeTab', 'userScripts'].includes(p) &&
        !(p === 'scripting' && this.scripting)) {
        this.unsupported.add(p)
      }
    }
    if (m.declarative_net_request) {
      if (permissions.includes('declarativeNetRequest')) {
        for (const set of m.declarative_net_request.rule_resources) {
          if (set.enabled === true) {
            this.rules.add(archive.text(this.path(set.path)))
          }
        }
      } else {
        this.unsupported.add('declarative_net_request')
      }
    }
    if (m.options_page || m.options_ui) {
      const option = (m.options_ui?.page || m.options_page || '').replace(/^\/+/, '')
      if (this.archive.files.has(option) && !this.sandboxPages.has(option)) {
        this.options = option
      } else {
        this.unsupported.add('options_ui')
      }
    }
    if (m.side_panel) {
      this.unsupported.add('side_panel')
    }
    if (m.chrome_url_overrides) {
      this.unsupported.add('chrome_url_overrides')
    }
    requireCrx(!!this.options || this.scripts.length > 0 || !!this.background || !!this.popup || this.rules.count > 0 ||
      !!this.mimeHandler || this.fileHandlers.size > 0, 'unsupported')
  }

  isPage(address: string): boolean {
    const path = this.resourcePath(address)
    return /\.html?$/i.test(path) && this.archive.files.has(path) &&
      !this.sandboxPages.has(path) && path !== this.background
  }

  private path(name: string): string {
    const path = name.replace(/^\/+/, '')
    requireCrx(this.archive.files.has(path))
    return path
  }

  resourcePath(address: string): string {
    if (!address.startsWith(this.origin)) {
      return ''
    }
    try {
      return decodeURIComponent(address.slice(this.origin.length).split(/[?#]/)[0])
    } catch (_) {
      return ''
    }
  }

  private loadMessages(fallback: string): void {
    for (const locale of [fallback, this.locale.split('_')[0], this.locale]) {
      const path = '_locales/' + locale + '/messages.json'
      if (locale && this.archive.files.has(path)) {
        const table = JSON.parse(this.archive.text(path)) as Record<string, CrxTranslation>
        for (const k of Object.keys(table)) {
          if (typeof table[k]?.message === 'string' && k !== '__proto__') {
            this.messages[k.toLowerCase()] = table[k]
          }
        }
      }
    }
  }

  private loadContent(items: CrxContent[]): void {
    requireCrx(Array.isArray(items) && items.length <= 128)
    let total = 0
    for (const item of items) {
      const patterns = strings(item.matches)
      const excludes = strings(item.exclude_matches)
      strings(item.include_globs)
      strings(item.exclude_globs)
      if (excludes.some((p: string): boolean => !validPattern(p))) {
        this.unsupported.add('exclude_matches')
        continue
      }
      item.matches = patterns.filter((p: string): boolean => validPattern(p))
      if (item.matches.length !== patterns.length) {
        this.unsupported.add('matches')
      }
      if (item.match_about_blank || item.match_origin_as_fallback) {
        this.unsupported.add('about:blank / data:')
      }
      if (!item.matches.length) {
        continue
      }
      item.js = strings(item.js).map((p: string): string => this.path(p))
      item.css = strings(item.css).map((p: string): string => this.path(p))
      requireCrx(item.js.length + item.css.length > 0)
      for (const p of item.js.concat(item.css)) {
        total += this.archive.files.get(p)?.byteLength ?? 0
      }
      requireCrx(total <= 8 * 1024 * 1024, 'size')
      item.matches.forEach((s: string): void => { this.access.add(s) })
      this.scripts.push(item)
    }
  }

  private loadBackground(bg?: CrxBackground): void {
    if (!bg) {
      return
    }
    if (bg.page) {
      this.background = this.path(bg.page)
      return
    }
    const scripts = bg.service_worker ? [bg.service_worker] : strings(bg.scripts)
    if (!scripts.length) {
      return
    }
    const tag = bg.type === 'module' ? ' type="module"' : ''
    const html = '<!doctype html><meta charset="utf-8">' + scripts.map((s: string): string => {
      const src = this.path(s).split('/').map((segment: string): string => encodeURIComponent(segment)).join('/')
      return '<script' + tag + ' src="/' + src + '"></script>'
    }).join('')
    this.background = '__uia_background__.html'
    requireCrx(!this.archive.files.has(this.background))
    this.archive.files.set(this.background, new util.TextEncoder().encodeInto(html))
    if (bg.service_worker) {
      this.unsupported.add('Service Worker')
    }
  }

  matching(address: string, top: boolean): number[] {
    const indexes: number[] = []
    this.scripts.forEach((s: CrxContent, i: number): void => {
      if (matchesContent(s, address, top)) {
        indexes.push(i)
      }
    })
    return indexes
  }

  accessible(path: string, page: string): boolean {
    if (!/^https?:\/\//.test(page) || path === '__uia_background__.html') {
      return false
    }
    for (const spec of this.manifest.web_accessible_resources ?? []) {
      if (typeof spec === 'string') {
        if (this.manifest.manifest_version === 2 && wildcard(spec, path)) {
          return true
        }
      } else if (Array.isArray(spec?.resources) && Array.isArray(spec?.matches) &&
        spec.matches.some((s: string): boolean => crxMatches(s, page)) &&
        spec.resources.some((s: string): boolean => wildcard(s, path))) {
        return true
      }
    }
    return false
  }
}
