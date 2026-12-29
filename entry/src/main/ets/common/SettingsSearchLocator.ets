import { FrameCallback } from '@kit.ArkUI'

export class SearchTargetHost {
  scroller: Scroller
  show: (x: number, y: number, w: number, h: number) => void

  constructor(scroller: Scroller, show: (x: number, y: number, w: number, h: number) => void) {
    this.scroller = scroller
    this.show = show
  }
}

class SearchHighlightFrame extends FrameCallback {
  private readonly highlight: () => void

  constructor(highlight: () => void) {
    super()
    this.highlight = highlight
  }

  onIdle(_timeLeftInNano: number): void {
    this.highlight()
  }
}

export function parseSearchTarget(params: string): string {
  if (params === '' || params === undefined) {
    return ''
  }
  try {
    const obj = JSON.parse(params) as Record<string, string>
    return obj.target ?? ''
  } catch (e) {
    return ''
  }
}

// 首帧布局后尽量将目标行滚动到可视区域中部，滚动布局完成后再测量高亮位置。
export function consumeSearchTarget(ui: UIContext, params: string, host: SearchTargetHost,
  scrollId: string = 'searchScroll', rootId: string = 'searchRoot'): void {
  const target = parseSearchTarget(params)
  if (target === '') {
    return
  }
  setTimeout(() => {
    try {
      const components = ui.getComponentUtils()
      const row = components.getRectangleById(target)
      const scroll = components.getRectangleById(scrollId)
      if (row.size.height <= 0 || scroll.size.height <= 0) {
        return
      }

      const rowCenter = row.windowOffset.y + row.size.height / 2
      const scrollCenter = scroll.windowOffset.y + scroll.size.height / 2
      const offset = host.scroller.currentOffset()
      const yOffset = Math.max(offset.yOffset + ui.px2vp(rowCenter - scrollCenter), 0)
      if (yOffset !== offset.yOffset) {
        host.scroller.scrollTo({ xOffset: offset.xOffset, yOffset: yOffset, animation: false })
      }

      ui.postFrameCallback(new SearchHighlightFrame((): void => {
        try {
          const positionedRow = components.getRectangleById(target)
          const root = components.getRectangleById(rootId)
          if (positionedRow.size.width <= 0 || positionedRow.size.height <= 0 || root.size.height <= 0) {
            return
          }
          host.show(ui.px2vp(positionedRow.windowOffset.x - root.windowOffset.x),
            ui.px2vp(positionedRow.windowOffset.y - root.windowOffset.y),
            ui.px2vp(positionedRow.size.width), ui.px2vp(positionedRow.size.height))
        } catch (e) {
          // 动画开始前页面已移除时跳过高亮。
        }
      }))
    } catch (e) {
      // 页面或目标行已不可测量时跳过定位。
    }
  }, 100)
}
