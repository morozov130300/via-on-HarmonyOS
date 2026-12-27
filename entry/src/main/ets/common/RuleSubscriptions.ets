import { http } from '@kit.NetworkKit'
import { BusinessError } from '@kit.BasicServicesKit'
import { util } from '@kit.ArkTS'
import { RuleSubEntry } from './Types'
import { AdBlocker, isValidRuleLine } from './AdBlock'
import { mirrorUrlOf } from './ScriptUpdater'
import { RuleCache } from './RuleCache'
import { AppSettings } from './Settings'

export interface RuleUpdate {
  count: number
  changed: boolean
}

interface DownloadedRules {
  body: string
  count: number
}

function parseSubscription(body: string): DownloadedRules | null {
  let count = 0
  for (const raw of body.split('\n')) {
    const line = raw.trim()
    if (line === '' || line.startsWith('!') || line.startsWith('[')) {
      continue
    }
    if (count === 0 && line.startsWith('<') && line.includes('>')) {
      return null
    }
    if (isValidRuleLine(line)) {
      count++
    }
  }
  return count === 0 ? null : { body: body, count: count }
}

export class RuleSubManager {
  private static instance: RuleSubManager | null = null
  private updating: boolean = false
  private pending: Map<string, Promise<RuleUpdate>> = new Map<string, Promise<RuleUpdate>>()

  static getInstance(): RuleSubManager {
    if (RuleSubManager.instance === null) {
      RuleSubManager.instance = new RuleSubManager()
    }
    return RuleSubManager.instance
  }

  updateSubscription(context: Context, sub: RuleSubEntry): Promise<RuleUpdate> {
    const id = sub.key + '\n' + sub.url
    const existing = this.pending.get(id)
    if (existing !== undefined) {
      return existing
    }
    const task = this.download(context, sub.key, sub.url).finally(() => {
      this.pending.delete(id)
    })
    this.pending.set(id, task)
    return task
  }

  private async download(context: Context, key: string, url: string): Promise<RuleUpdate> {
    let rules = await this.fetchRules(url)
    if (rules === null) {
      const mirror = mirrorUrlOf(url)
      if (mirror !== null && mirror !== url) {
        rules = await this.fetchRules(mirror)
      }
    }
    if (rules === null) {
      throw new Error('download failed')
    }
    const settings = AppSettings.getInstance()
    if (!settings.ruleSubscriptions.some((item: RuleSubEntry): boolean => item.key === key && item.url === url)) {
      throw new Error('Subscription changed during download')
    }
    const changed = RuleCache.write(context, key, rules.body)
    settings.updateRuleSubEntry(key, rules.count, Date.now())
    return { count: rules.count, changed: changed }
  }

  private async fetchRules(url: string): Promise<DownloadedRules | null> {
    const request = http.createHttp()
    try {
      const response = await request.request(url, {
        method: http.RequestMethod.GET,
        connectTimeout: 5000,
        readTimeout: 15000,
        usingCache: false,
        expectDataType: http.HttpDataType.ARRAY_BUFFER,
        header: { 'User-Agent': 'Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_4) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/83.0.4103.116 Safari/537.36' }
      })
      if (response.responseCode !== 200 || !(response.result instanceof ArrayBuffer)) {
        return null
      }
      const bytes = new Uint8Array(response.result)
      const headers = response.header as Record<string, string>
      let length = -1
      let encoded = false
      for (const name of Object.keys(headers)) {
        if (name.toLowerCase() === 'content-length') {
          length = Number(headers[name])
        } else if (name.toLowerCase() === 'content-encoding') {
          encoded = headers[name].toLowerCase() !== 'identity'
        }
      }
      if (!encoded && length >= 0 && length !== bytes.length) {
        return null
      }
      return parseSubscription(new util.TextDecoder('utf-8').decodeToString(bytes))
    } catch (error) {
      return null
    } finally {
      request.destroy()
    }
  }

  readSubLines(context: Context, key: string): string[] {
    try {
      return RuleCache.read(context, key).split(/\r?\n/).filter((line: string): boolean => line.trim() !== '')
    } catch (error) {
      console.error(`read subscription failed: ${key}`)
      return []
    }
  }

  async removeSubFiles(context: Context, key: string): Promise<void> {
    try {
      RuleCache.remove(context, key)
    } catch (error) {
      console.error(`remove subscription failed: ${key}`)
    }
  }

  readEnabledLines(context: Context, subs: RuleSubEntry[]): string[] {
    const lines: string[] = []
    for (const sub of subs) {
      if (sub.enabled) {
        for (const line of this.readSubLines(context, sub.key)) {
          if (!line.startsWith('[') && !line.startsWith('!')) {
            lines.push(line.trim())
          }
        }
      }
    }
    return lines
  }

  async loadEnabledInto(context: Context, subs: RuleSubEntry[], blocker: AdBlocker): Promise<void> {
    blocker.setSubscriptionRules(this.readEnabledLines(context, subs))
  }

  async maybeAutoUpdate(context: Context, subs: RuleSubEntry[], intervalDays: number): Promise<boolean> {
    if (intervalDays <= 0 || this.updating) {
      return false
    }
    const spanMs = intervalDays * 24 * 60 * 60 * 1000
    const now = Date.now()
    const due: RuleSubEntry[] = []
    for (let i = 0; i < subs.length; i++) {
      if (subs[i].enabled && (subs[i].lastUpdate === 0 || now - subs[i].lastUpdate > spanMs)) {
        due.push(subs[i])
      }
    }
    if (due.length === 0) {
      return false
    }
    let changed = false
    this.updating = true
    try {
      for (let i = 0; i < due.length; i++) {
        try {
          const result = await this.updateSubscription(context, due[i])
          changed = result.changed || changed
        } catch (error) {
          const err = error as BusinessError
          console.error(`auto update sub failed: ${due[i].key}, ${err.message}`)
        }
      }
    } finally {
      this.updating = false
    }
    return changed
  }
}
