// 设置搜索定位器：目标页解析搜索参数，滚动到被索引行并在其位置播放 1800ms 渐隐高亮
// 对照原版 mark/via/settings/search/SettingsSearchLocator：
// settings_search_target（行 id）+ settings_search_consumed（防重复）
export interface SearchTargetHost {
  scroller: Scroller
  // 高亮矩形与透明度写入页面（@Local），驱动页级 overlay
  showHighlight(x: number, y: number, w: number, h: number): void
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

// 目标页调用：延时等首帧布局完成，测量行位置后滚动定位，再在行位置播放高亮
export function consumeSearchTarget(ui: UIContext, params: string, host: SearchTargetHost): void {
  const target = parseSearchTarget(params)
  if (target === '') {
    return
  }
  setTimeout(() => {
    let rect: Rectangle | undefined = undefined
    try {
      const comp = ui.getComponentUtils()
      rect = comp.getRectangleById(target)
      const scrollRect = comp.getRectangleById('searchScroll')
      const y = rect.y - scrollRect.y
      host.scroller.scrollTo({ xOffset: 0, yOffset: Math.max(y, 0),
        animation: { duration: 220, curve: Curve.EaseInOut } })
    } catch (e) {
      // 行未找到（页面布局差异）：不滚动不高亮
      return
    }
    // 高亮矩形相对 NavDestination（searchRoot）定位
    try {
      const rootRect = ui.getComponentUtils().getRectangleById('searchRoot')
      host.showHighlight(rect.x - rootRect.x, rect.y - rootRect.y, rect.width, rect.height)
    } catch (e) {
    }
  }, 100)
}
