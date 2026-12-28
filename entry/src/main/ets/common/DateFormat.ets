export function pad2(n: number): string {
  return n < 10 ? `0${n}` : `${n}`
}

export function formatDateStamp(date: Date, separator: string = ''): string {
  return `${date.getFullYear()}${separator}${pad2(date.getMonth() + 1)}${separator}${pad2(date.getDate())}`
}

export function formatTimeStamp(date: Date, separator: string = ''): string {
  return `${pad2(date.getHours())}${separator}${pad2(date.getMinutes())}${separator}${pad2(date.getSeconds())}`
}

export function localDayStart(date: Date): number {
  return new Date(date.getFullYear(), date.getMonth(), date.getDate()).getTime()
}

export function recentDayLabel(dayStart: number, todayStart: number): string | undefined {
  if (dayStart === todayStart) {
    return '今天'
  }
  return dayStart === todayStart - 86400000 ? '昨天' : undefined
}

export function relativeTimeLabel(ts: number, now: number, justNow: string, showYear: boolean): string {
  const diff = now - ts
  if (diff < 60000) {
    return justNow
  }
  const minutes = Math.floor(diff / 60000)
  if (minutes < 60) {
    return `${minutes} 分钟前`
  }
  const hours = Math.floor(minutes / 60)
  if (hours < 24) {
    return `${hours} 小时前`
  }
  const days = Math.floor(hours / 24)
  if (days === 1) {
    return '昨天'
  }
  if (days < 7) {
    return `${days} 天前`
  }
  const date = new Date(ts)
  const year = showYear && date.getFullYear() !== new Date(now).getFullYear() ? `${date.getFullYear()}年` : ''
  return `${year}${date.getMonth() + 1}月${date.getDate()}日`
}

export function recordDateLabel(date: Date, now: Date): string {
  const weekday = new Intl.DateTimeFormat('zh-CN', { weekday: 'short' }).format(date)
  if (date.getFullYear() === now.getFullYear()) {
    return `${date.getMonth() + 1}月${date.getDate()}日 ${weekday}`
  }
  return `${date.getFullYear()}年${date.getMonth() + 1}月${date.getDate()}日 ${weekday}`
}
