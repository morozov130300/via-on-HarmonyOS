const WINDOW_MS: number = 60000
const WARNING_SCORE: number = 30

class SiteMessages {
  lastAt: number = 0
  score: number = 0
  muted: boolean = false
}

export enum WebMessageAction {
  SHOW,
  OFFER_MUTE,
  CANCEL
}

// 时间来自开机后的单调时钟。被忽略的请求不能延长静默期。
export class WebMessageRate {
  private readonly sites: Map<string, SiteMessages> = new Map()
  private lastCleanup: number = 0

  request(host: string, now: number): WebMessageAction {
    if (now - this.lastCleanup >= WINDOW_MS) {
      this.sites.forEach((state: SiteMessages, key: string) => {
        if (now - state.lastAt >= WINDOW_MS) {
          this.sites.delete(key)
        }
      })
      this.lastCleanup = now
    }
    const state = this.sites.get(host) ?? new SiteMessages()
    const elapsed = now - state.lastAt
    if (elapsed >= WINDOW_MS) {
      state.score = 0
      state.muted = false
    } else if (state.muted) {
      return WebMessageAction.CANCEL
    } else {
      const weight = elapsed <= 5000 ? 15 : elapsed <= 10000 ? 10 : elapsed <= 30000 ? 2 : 1
      state.score = Math.min(WARNING_SCORE, state.score + weight)
    }
    state.lastAt = now
    this.sites.set(host, state)
    return state.score === WARNING_SCORE ? WebMessageAction.OFFER_MUTE : WebMessageAction.SHOW
  }

  respond(host: string, now: number, mute: boolean): void {
    const state = this.sites.get(host) ?? new SiteMessages()
    if (!state.muted) {
      state.lastAt = now
      state.muted = mute
      this.sites.set(host, state)
    }
  }
}
