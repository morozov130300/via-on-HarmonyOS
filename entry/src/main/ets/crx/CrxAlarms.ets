export interface CrxAlarm {
  name: string
  scheduledTime: number
  periodInMinutes?: number
}

export interface CrxAlarmRequest {
  name: string
  when?: number
  delayInMinutes?: number
  periodInMinutes?: number
}

// 每个扩展在应用运行期间共用一个唤醒定时器。挂起后每项只补发一次。
export class CrxAlarms {
  private entries: Map<string, CrxAlarm> = new Map<string, CrxAlarm>()
  private timer: number = -1
  private notify: (alarm: CrxAlarm) => void

  constructor(notify: (alarm: CrxAlarm) => void) {
    this.notify = notify
  }

  private schedule(): void {
    if (this.timer !== -1) {
      clearTimeout(this.timer)
      this.timer = -1
    }
    if (this.entries.size === 0) {
      return
    }
    let next = Number.MAX_SAFE_INTEGER
    this.entries.forEach((alarm: CrxAlarm): void => {
      next = Math.min(next, alarm.scheduledTime)
    })
    this.timer = setTimeout((): void => {
      this.timer = -1
      const now = Date.now()
      this.entries.forEach((alarm: CrxAlarm): void => {
        if (alarm.scheduledTime > now) {
          return
        }
        this.notify(alarm)
        if (alarm.periodInMinutes !== undefined) {
          alarm.scheduledTime = now + alarm.periodInMinutes * 60000
        } else {
          this.entries.delete(alarm.name)
        }
      })
      this.schedule()
    }, Math.max(0, Math.min(2147483647, next - Date.now())))
  }

  clear(): void {
    this.entries.clear()
    this.schedule()
  }

  handle(op: string, info: CrxAlarmRequest): string {
    if (op === 'getAll') {
      return JSON.stringify(Array.from(this.entries.values()))
    }
    if (op === 'clearAll') {
      const existed = this.entries.size > 0
      this.clear()
      return JSON.stringify(existed)
    }
    const name = info.name
    if (typeof name !== 'string' || name.length > 1024) {
      return 'null'
    }
    if (op === 'get') {
      const found = this.entries.get(name)
      return found ? JSON.stringify(found) : 'false'
    }
    if (op === 'clear') {
      const removed = this.entries.delete(name)
      if (removed) {
        this.schedule()
      }
      return JSON.stringify(removed)
    }
    const period = info.periodInMinutes
    const delay = info.delayInMinutes
    const time = info.when
    if (op !== 'create' || (this.entries.size >= 500 && !this.entries.has(name)) ||
      (time !== undefined && (!Number.isFinite(time) || delay !== undefined)) ||
      (delay !== undefined && (!Number.isFinite(delay) || delay < 0)) ||
      (period !== undefined && (!Number.isFinite(period) || period <= 0 || period > Number.MAX_SAFE_INTEGER / 60000)) ||
      (time === undefined && delay === undefined && period === undefined)) {
      return 'null'
    }
    const now = Date.now()
    const first = time ?? now + (delay ?? period ?? 0) * 60000
    if (first > Number.MAX_SAFE_INTEGER) {
      return 'null'
    }
    const alarm: CrxAlarm = { name: name, scheduledTime: Math.max(first, now + 1000) }
    if (period !== undefined) {
      alarm.periodInMinutes = Math.max(period, 1 / 60)
    }
    this.entries.set(name, alarm)
    this.schedule()
    return 'true'
  }
}
