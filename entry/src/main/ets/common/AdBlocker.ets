import { taskpool, util } from '@kit.ArkTS'
import { AdRuleIndex, addRuleText, NetFilter } from './AdBlock'
import { RuleCache } from './RuleCache'
import { hostOf } from './SearchEngines'
import type { AppSettings } from './Settings'
import type { RuleEntry } from './Types'

// 工作线程只接收快照，逐个读取订阅，不持有窗口或响应式设置对象。
@Concurrent
function buildRuleIndex(filesDir: string, custom: string, legacy: string[], builtin: Uint8Array,
  subscriptions: string[]): AdRuleIndex {
  const index = new AdRuleIndex()
  addRuleText(index, custom)
  for (const line of legacy) {
    addRuleText(index, line)
  }
  if (builtin.length > 0) {
    addRuleText(index, util.TextDecoder.create('utf-8').decodeToString(builtin))
  }
  for (const key of subscriptions) {
    try {
      addRuleText(index, RuleCache.readFromDir(filesDir, key), true)
    } catch (error) {
      console.error('load subscription rules failed')
    }
  }
  return index
}

export class AdBlocker {
  private static instance: AdBlocker | null = null
  private settings: AppSettings | null = null
  private index: AdRuleIndex | null = null
  private filesDir: string = ''
  private builtin?: Promise<Uint8Array>
  private building: boolean = false
  private pending: boolean = false
  private bypassHosts: Set<string> = new Set()

  private constructor() {
  }

  static getInstance(): AdBlocker {
    if (AdBlocker.instance === null) {
      AdBlocker.instance = new AdBlocker()
    }
    return AdBlocker.instance
  }

  init(context: Context, settings: AppSettings): void {
    this.settings = settings
    this.filesDir = context.filesDir
    this.builtin = this.readBuiltin(context)
    settings.setAdBlockRulesRefresh((): void => this.refresh())
    this.refresh()
  }

  private async readBuiltin(context: Context): Promise<Uint8Array> {
    try {
      return await context.resourceManager.getRawFileContent('simple.txt')
    } catch (error) {
      console.error('load builtin ad rules failed')
      return new Uint8Array(0)
    }
  }

  // 同一时间只构建一份。设置或缓存有更新时丢弃过期结果，合并重建请求。
  refresh(): void {
    this.pending = true
    if (!this.building) {
      this.rebuild().catch(() => {
        console.error('ad block refresh failed')
      })
    }
  }

  private async rebuild(): Promise<void> {
    this.building = true
    try {
      while (this.pending && this.settings && this.builtin) {
        this.pending = false
        const settings = this.settings
        const builtin = settings.adBlockBuiltin ? await this.builtin : new Uint8Array(0)
        if (this.pending) {
          continue
        }
        const keys: string[] = []
        for (const sub of settings.ruleSubscriptions) {
          if (sub.enabled) {
            keys.push(sub.key)
          }
        }
        const legacy = settings.customRules.map((rule: RuleEntry): string => {
          const domain = rule.domain.trim().toLowerCase()
          return domain === '' ? '' : (rule.isAllow ? `@@||${domain}^` : `||${domain}^`)
        })
        try {
          const task = new taskpool.Task(buildRuleIndex, this.filesDir, settings.customRulesText,
            legacy, builtin, keys)
          // 后续重建仍需同一份内置文件，不能转移其缓冲区所有权。
          task.setTransferList([])
          const next = await taskpool.execute(task) as AdRuleIndex
          if (!this.pending) {
            this.index = next
          }
        } catch (error) {
          console.error('build ad rules failed')
        }
      }
    } finally {
      this.building = false
    }
  }

  // 「继续加载」加入会话级放行
  addBypassHost(host: string): void {
    if (host !== '') {
      this.bypassHosts.add(host)
    }
  }

  hasBypassHost(host: string): boolean {
    return this.bypassHosts.has(host)
  }

  // 匹配入口：返回命中的拦截/例外规则（供占位与拦截页区分）
  matchFilter(url: string, requestBits: number, pageUrl: string): NetFilter | null {
    if (this.index === null || !this.settings?.siteAdBlockEnabled(hostOf(pageUrl))) {
      return null
    }
    return this.index.engine.match(url, requestBits, pageUrl)
  }

  // 是否拦截（例外规则命中返回 null）
  shouldBlock(url: string, requestBits: number, pageUrl: string): NetFilter | null {
    const filter = this.matchFilter(url, requestBits, pageUrl)
    if (filter === null || filter.isException()) {
      return null
    }
    return filter
  }

  // 元素隐藏 CSS（uia_inject_blocker.css 等价）
  cssForPage(pageUrl: string): string {
    if (this.index === null || !this.settings?.siteAdBlockEnabled(hostOf(pageUrl))) {
      return ''
    }
    return this.index.cosmetic.cssForHost(hostOf(pageUrl))
  }

  // 元素隐藏 CSS 注入脚本
  cssInjectScript(pageUrl: string): string {
    const css = this.cssForPage(pageUrl)
    if (css === '') {
      return ''
    }
    const escaped = css.replace(/\\/g, '\\\\').replace(/`/g, '\\`').replace(/\$/g, '\\$')
    return `(function(){var s=document.getElementById('uia_inject_blocker');` +
      `if(!s){s=document.createElement('style');s.id='uia_inject_blocker';document.head.appendChild(s);}` +
      `s.textContent=\`${escaped}\`;})();`
  }
}
