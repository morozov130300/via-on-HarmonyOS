import { hostOf } from '../common/SearchEngines'

interface CrxCondition {
  urlFilter?: string
  isUrlFilterCaseSensitive?: boolean
  requestDomains?: string[]
  excludedRequestDomains?: string[]
  resourceTypes?: string[]
  excludedResourceTypes?: string[]
}

interface CrxAction {
  type: string
}

interface CrxRuleSpec {
  id: number
  priority?: number
  condition: CrxCondition
  action: CrxAction
}

function validDomains(domains?: string[]): boolean {
  return domains === undefined || (Array.isArray(domains) && domains.length > 0 &&
    domains.every((s: string): boolean => typeof s === 'string' && /^[a-z0-9._-]+$/i.test(s)))
}

function inDomains(host: string, domains: string[]): boolean {
  return domains.some((s: string): boolean => host === s || host.endsWith('.' + s))
}

// ArkWeb 不能准确区分子请求类型。条件有任何无法判定的字段时跳过整条规则，避免扩大拦截范围。
class CrxNetworkRule {
  priority: number
  allow: boolean
  main: boolean
  domain: string = ''
  prefix: boolean = false
  suffix: boolean = false
  pattern: string = ''
  sensitive: boolean
  included: string[]
  excluded: string[]

  constructor(spec: CrxRuleSpec) {
    const c = spec.condition
    this.priority = spec.priority ?? 1
    this.allow = spec.action.type === 'allow'
    this.main = c.resourceTypes !== undefined
    this.included = (c.requestDomains ?? []).map((d: string): string => d.toLowerCase())
    this.excluded = (c.excludedRequestDomains ?? []).map((d: string): string => d.toLowerCase())
    this.sensitive = c.isUrlFilterCaseSensitive === true
    const filter = c.urlFilter ?? ''
    if (filter.startsWith('||')) {
      this.domain = filter.slice(2, -1).toLowerCase()
    } else {
      this.prefix = filter.startsWith('|')
      this.suffix = filter.endsWith('|')
      this.pattern = (this.sensitive ? filter : filter.toLowerCase()).replace(/^\||\|$/g, '')
    }
  }

  static supported(spec: CrxRuleSpec): boolean {
    const c = spec?.condition
    if (!c || typeof c !== 'object' || Array.isArray(c) ||
      !['block', 'allow'].includes(spec.action?.type) || !Number.isInteger(spec.id) || spec.id < 1 ||
      !Number.isInteger(spec.priority ?? 1) || (spec.priority ?? 1) < 1 ||
      Object.keys(c).some((k: string): boolean => !['urlFilter', 'isUrlFilterCaseSensitive',
        'requestDomains', 'excludedRequestDomains', 'resourceTypes', 'excludedResourceTypes'].includes(k)) ||
      !validDomains(c.requestDomains) || !validDomains(c.excludedRequestDomains)) {
      return false
    }
    if (c.resourceTypes !== undefined && c.excludedResourceTypes !== undefined) {
      return false
    }
    const types = c.resourceTypes ?? c.excludedResourceTypes
    if (types !== undefined && (!Array.isArray(types) || types.length !== 1 || types[0] !== 'main_frame')) {
      return false
    }
    const f = c.urlFilter
    return f === undefined || (typeof f === 'string' && f.length <= 2048 &&
      ((/^\|\|[a-z0-9._-]+\^$/i.test(f) && !c.isUrlFilterCaseSensitive) || /^\|?[^*^|\\]+\|?$/.test(f)))
  }

  matches(address: string, lower: string, host: string, main: boolean): boolean {
    if (main !== this.main || (this.domain && host !== this.domain && !host.endsWith('.' + this.domain)) ||
      (this.included.length > 0 && !inDomains(host, this.included)) || inDomains(host, this.excluded)) {
      return false
    }
    const text = this.sensitive ? address : lower
    if (this.prefix) {
      return this.suffix ? text === this.pattern : text.startsWith(this.pattern)
    }
    return this.suffix ? text.endsWith(this.pattern) : text.includes(this.pattern)
  }
}

export class CrxRules {
  skipped: number = 0
  private rules: CrxNetworkRule[] = []

  get count(): number {
    return this.rules.length
  }

  add(json: string): void {
    const list = JSON.parse(json) as CrxRuleSpec[]
    if (!Array.isArray(list)) {
      throw new Error('invalid')
    }
    for (const spec of list) {
      if (this.rules.length >= 5000 || !CrxNetworkRule.supported(spec)) {
        this.skipped++
      } else {
        this.rules.push(new CrxNetworkRule(spec))
      }
    }
    this.rules.sort((a: CrxNetworkRule, b: CrxNetworkRule): number =>
      b.priority - a.priority || Number(b.allow) - Number(a.allow))
  }

  blocks(address: string, main: boolean): boolean {
    if (!this.rules.length) {
      return false
    }
    const host = hostOf(address)
    const lower = address.toLowerCase()
    for (const rule of this.rules) {
      if (rule.matches(address, lower, host, main)) {
        return !rule.allow
      }
    }
    return false
  }
}
