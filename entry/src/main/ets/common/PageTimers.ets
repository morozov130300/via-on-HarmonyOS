// 跟踪可并存的延迟回调，页面离开时一次取消。
export class PageTimers {
  private pending: Set<number> = new Set()

  schedule(callback: () => void, delay: number): number {
    const id = setTimeout((): void => {
      this.pending.delete(id)
      callback()
    }, delay)
    this.pending.add(id)
    return id
  }

  cancel(id: number): void {
    if (this.pending.delete(id)) {
      clearTimeout(id)
    }
  }

  clear(): void {
    for (const id of this.pending) {
      clearTimeout(id)
    }
    this.pending.clear()
  }
}
