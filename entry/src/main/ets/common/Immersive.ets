import { window } from '@kit.ArkUI'
import { settings } from '@kit.BasicServicesKit'
import { hex6 } from './ColorHex'

/**
 * 全局沉浸式内边距（vp）。窗口全屏布局后，页面内容会铺到状态栏与导航条下方，
 * 需要避让的控件从这里取数值。
 */
@ObservedV2
export class UiInsets {
  private static instance: UiInsets | null = null
  @Trace top: number = 0
  @Trace bottom: number = 0
  @Trace gestureBottom: number = 0
  // 三键导航贴侧避让宽度（vp）：沉浸式全屏 + 横屏时三键贴屏幕侧边，
  // 该键区不计入系统避让区，内容需按键区宽度整体避让。
  @Trace right: number = 0

  static getInstance(): UiInsets {
    if (UiInsets.instance === null) {
      UiInsets.instance = new UiInsets()
    }
    return UiInsets.instance
  }

  refresh(win: window.Window): void {
    try {
      const sys = win.getWindowAvoidArea(window.AvoidAreaType.TYPE_SYSTEM)
      const indicator = win.getWindowAvoidArea(window.AvoidAreaType.TYPE_NAVIGATION_INDICATOR)
      const uiContext = win.getUIContext()
      this.top = uiContext.px2vp(sys.topRect.height)
      const bottomPx = sys.bottomRect.height > indicator.bottomRect.height
        ? sys.bottomRect.height
        : indicator.bottomRect.height
      this.bottom = uiContext.px2vp(bottomPx)
      const gesture = win.getWindowAvoidArea(window.AvoidAreaType.TYPE_SYSTEM_GESTURE)
      this.gestureBottom = uiContext.px2vp(Math.max(gesture.bottomRect.height, indicator.bottomRect.height))
    } catch (error) {
      console.error('refresh insets failed')
    }
  }
}

/**
 * 三键导航监听与避让（FAQ arkui-uimana-faq-0012 方案）。
 * registerKeyObserver 监听 USER_PROPERTY 域 float_navigation_info：
 *   showType 0 = 三键形式显示（-1 不显示、1 悬浮球）；
 *   region = [x, y, 宽, 高]（px），region[2] < region[3] 表示横屏时三键贴屏幕侧边。
 * 贴侧时取键区宽 region[2] 作为避让值写入 UiInsets.right（px→vp），
 * 由根布局右侧 padding 消费；其余形态避让值为 0。
 * 旋转时重新计算避让，返回当前窗口的监听清理函数。
 */
export function watchWindowInsets(win: window.Window): () => void {
  const ctx = win.getUIContext().getHostContext()
  const insets = UiInsets.getInstance()
  let active = true
  const adapt = (): void => {
    if (!active || !ctx) {
      return
    }
    try {
      const data = settings.getValueSync(ctx, 'float_navigation_info', '', settings.domainName.USER_PROPERTY)
      let adaptPx = 0
      if (data !== '') {
        const info = JSON.parse(data) as Record<string, Object>
        const showType = info['showType'] as number
        const region = info['region'] as number[]
        if (showType === 0 && region.length >= 4 && region[2] < region[3]) {
          adaptPx = region[2]
        }
      }
      insets.right = win.getUIContext().px2vp(adaptPx)
    } catch (error) {
      insets.right = 0
      console.error('adapt three-key navigation failed')
    }
  }
  const refresh = (): void => {
    if (active) {
      insets.refresh(win)
      adapt()
    }
  }
  refresh()
  let observingKeys = false
  try {
    if (ctx) {
      observingKeys = settings.registerKeyObserver(ctx, 'float_navigation_info', settings.domainName.USER_PROPERTY, adapt)
    }
  } catch (error) {
    console.error('watch float_navigation_info failed')
  }
  try {
    win.on('avoidAreaChange', refresh)
  } catch (error) {
    console.error('watch avoidAreaChange failed')
  }
  return (): void => {
    active = false
    try {
      win.off('avoidAreaChange', refresh)
    } catch (error) {
      console.error('unwatch avoidAreaChange failed')
    }
    if (observingKeys && ctx) {
      try {
        settings.unregisterKeyObserver(ctx, 'float_navigation_info', settings.domainName.USER_PROPERTY)
      } catch (error) {
        console.error('unwatch float_navigation_info failed')
      }
    }
  }
}

/**
 * 让窗口进入全屏布局并保持系统栏透明，实现状态栏/导航条沉浸。
 * 系统栏内容（时间、电量、手势条）明暗跟随界面
 * ——亮背景用深色内容，否则白色。固定白色会让浅色模式下状态栏时间在白底上隐形。
 */
export function applyImmersiveWindow(win: window.Window, showStatusBar: boolean, darkContent: boolean): void {
  try {
    win.setWindowLayoutFullScreen(true).catch(() => {
      // PC/2in1 自由多窗模式下该接口禁用，忽略即可
    })
  } catch (error) {
    console.error('setWindowLayoutFullScreen failed')
  }
  applyWindowBackgroundColor(win)
  applySystemBarContentColor(win, darkContent)
  applyStatusBarVisible(win, showStatusBar)
}

/**
 * 窗口背景色同步页面底色（base #FFFFFF / dark #000000，夜间纯黑）。
 * 旋转时系统释放渲染缓存（RS DisableCacheForRotation），新尺寸首帧合成前露出窗口底色：
 * 默认白底叠深色页面即「旋转闪屏」。底色与页面一致后空帧不可见。
 * 夜间切换后由 applyImmersiveWindow 的调用方（EntryAbility/夜间监听）重跑本函数刷新。
 */
export function applyWindowBackgroundColor(win: window.Window): void {
  try {
    const ctx = win.getUIContext().getHostContext()
    if (ctx === undefined) {
      return
    }
    // 资源按当前 colorMode 解析：dark 目录在夜间态返回 #000000，浅色态返回 #FFFFFF
    const color = ctx.resourceManager.getColorSync($r('app.color.page_bg').id)
    const hex = `#${hex6(color)}`
    try {
      win.setWindowBackgroundColor(hex)
    } catch (error) {
      // PC/2in1 自由多窗模式下该接口禁用，忽略即可
    }
  } catch (error) {
    console.error('applyWindowBackgroundColor failed')
  }
}

/** 系统栏图标与文字明暗（darkContent=true 用深色内容） */
export function applySystemBarContentColor(win: window.Window, darkContent: boolean): void {
  try {
    win.setWindowSystemBarProperties({
      statusBarColor: '#00000000',
      navigationBarColor: '#00000000',
      statusBarContentColor: darkContent ? '#000000' : '#FFFFFF',
      navigationBarContentColor: darkContent ? '#000000' : '#FFFFFF'
    }).catch(() => {
      console.error('setWindowSystemBarProperties failed')
    })
  } catch (error) {
    console.error('setWindowSystemBarProperties failed')
  }
}

// 进入或退出全屏时，状态栏和导航栏一起切换。
export function applyStatusBarVisible(win: window.Window, visible: boolean): void {
  try {
    win.setSpecificSystemBarEnabled('status', visible).catch(() => {
      // PC/2in1 自由多窗模式下该接口禁用，忽略即可
    })
  } catch (error) {
    console.error('setSpecificSystemBarEnabled status failed')
  }
  try {
    win.setSpecificSystemBarEnabled('navigation', visible).catch(() => {
    })
  } catch (error) {
    console.error('setSpecificSystemBarEnabled navigation failed')
  }
}
