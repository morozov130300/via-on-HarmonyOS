import { common } from '@kit.AbilityKit'
import { TabItem } from './Types'
import { AppSettings } from './Settings'
import { parseHomeCss } from './HomeCss'

// 工具栏/地址栏按背景亮度二分支，图标与文字各一套色。
// 图片主题名称描述前景色。手动选择只改变前景，夜间蒙层仍按取样色计算。
//
// 入参一律用已解析的 #RRGGBB 字符串，不传 Resource：
// Resource 在不同 colorMode 下解析结果不同，运行时取色会与页面实际底色错位（曾导致深底黑图标）。
export function parseHexColor(hex: string): number {
  let value: string = hex.trim()
  if (value.startsWith('#')) {
    value = value.substring(1)
  }
  if (value.length === 3) {
    value = `${value[0]}${value[0]}${value[1]}${value[1]}${value[2]}${value[2]}`
  }
  if (value.length === 8) {
    value = value.substring(2)
  }
  if (value.length !== 6) {
    return 0xFFFFFF
  }
  return parseInt(value, 16)
}

export function luminanceOf(hex: string): number {
  const color: number = parseHexColor(hex)
  const red: number = (color >>> 16) & 255
  const green: number = (color >>> 8) & 255
  const blue: number = color & 255
  return red * 0.299 + green * 0.587 + blue * 0.114
}

export function homeUsesDarkInk(settings: AppSettings): boolean {
  if (settings.homeBgImage !== '' && settings.homeThemeColor !== '') {
    return settings.homeThemeColor === 'dark'
  }
  return luminanceOf(settings.homeBgColor) >= 192
}

export function wallpaperAlpha(settings: AppSettings): string {
  const floor = settings.isNightActive() ? (luminanceOf(settings.homeBgColor) >= 192 ? 128 : 64) : 0
  return Math.max(floor, Math.floor(settings.homeBgOpacity * 255 / 100)).toString(16).padStart(2, '0')
}

export function chromeForeground(tab: TabItem, settings: AppSettings, context: common.UIAbilityContext,
  icon: boolean): string {
  if (settings.isNightActive()) {
    if (tab.isHomeShown() && !tab.pendingWindow) {
      return icon ? '#bcbcbc' : '#dedede'
    }
    return icon ? '#9f9f9f' : '#beffffff'
  }
  if (!systemBarDarkContent(tab, settings, context)) {
    return '#FFFFFF'
  }
  return icon ? '#232323' : '#de000000'
}

// 把 ResourceColor（#RRGGBB 字符串 / 数字 / Resource 引用）按当前应用 colorMode 解析成 #RRGGBB。
// Resource 在不同 colorMode 下解析结果不同：夜间关 + 系统深色时 home_bg 解析为深色，
// 若当作浅色会算出深色图标叠深底（顶栏图标不可见）。与 Toolbar.resolveResourceHex 同口径。
export function resolveColorHex(color: ResourceColor, context: common.UIAbilityContext): string {
  if (typeof color === 'string') {
    return color
  }
  if (typeof color === 'number') {
    const to2 = (v: number): string => v.toString(16).padStart(2, '0')
    return `#${to2((color >>> 16) & 255)}${to2((color >>> 8) & 255)}${to2(color & 255)}`
  }
  try {
    // FAQ faqs-arkui-354：传完整 Resource 不按深浅色限定词解析，传 res.id 才会
    const argb: number = context.resourceManager.getColorSync((color as Resource).id)
    const to2 = (v: number): string => v.toString(16).padStart(2, '0')
    return `#${to2((argb >>> 16) & 255)}${to2((argb >>> 8) & 255)}${to2(argb & 255)}`
  } catch (error) {
    return '#FFFFFF'
  }
}

// 主页设置了自定义背景图
// 时，底栏容器与搜索工具栏背景
// setBackgroundColor(0) 全透明，主页壁纸从工具栏底下透出；其余情况实色。
// 工程口径：homeBgImage 或自定义 CSS 的 body/html/#content 背景图（与 Index
// 壁纸渲染条件一致）。
export function homeWallpaperThrough(tab: TabItem, settings: AppSettings): boolean {
  // 窗口待定标签（target=_blank）目标页落定前不按主页呈现，
  // 壁纸透出分支同样不放行，否则新开标签跳转前整屏闪主页壁纸。
  if (tab.pendingWindow) {
    return false
  }
  if (!tab.isHomeShown()) {
    return false
  }
  if (settings.homeBgImage !== '') {
    return true
  }
  return parseHomeCss(settings.customCss).urlValue(['body', 'html', '#content']) !== ''
}

// 网页 theme-color 规范化为 ArkUI 可用的 #RRGGBB，无法解析返回空串
export function normalizeThemeColor(raw: string): string {
  const s: string = raw.trim()
  if (s === '') {
    return ''
  }
  if (s.startsWith('#')) {
    if (s.length === 4) {
      return `#${s[1]}${s[1]}${s[2]}${s[2]}${s[3]}${s[3]}`
    }
    if (s.length === 7 || s.length === 9) {
      return s
    }
    return ''
  }
  const matched: RegExpMatchArray | null = s.match(/^rgba?\(([^)]+)\)$/i)
  if (matched === null) {
    return ''
  }
  const parts: string[] = matched[1].split(',')
  if (parts.length < 3) {
    return ''
  }
  const r: number = Math.round(Number(parts[0].trim()))
  const g: number = Math.round(Number(parts[1].trim()))
  const b: number = Math.round(Number(parts[2].trim()))
  if (isNaN(r) || isNaN(g) || isNaN(b)) {
    return ''
  }
  let hex: string = '#'
  hex += Math.min(255, Math.max(0, r)).toString(16).padStart(2, '0')
  hex += Math.min(255, Math.max(0, g)).toString(16).padStart(2, '0')
  hex += Math.min(255, Math.max(0, b)).toString(16).padStart(2, '0')
  return hex
}

// 工具栏的站点底色：网页 theme-color 自适应生效时取页面主题色，否则取默认底色。
// 主页自设背景色只属于主页内容，不计入站点底色；进入内容页后应直接显示目标色。
export function toolbarMotionBackgroundColor(tab: TabItem, settings: AppSettings): ResourceColor {
  if (settings.toolbarColorAdapt && !settings.isNightActive()) {
    const themed: string = normalizeThemeColor(tab.themeColor)
    if (themed !== '') {
      return themed
    }
  }
  return $r('app.color.home_bg')
}

// 工具栏实际呈现底色（含网页 theme-color 自适应、主页自设背景色夜间联动）。
// 供图标/文字对比度计算及非动画取色使用；主页自设色随主页覆盖层即时显隐，不参与站点色补间。
export function toolbarBackgroundColor(tab: TabItem, settings: AppSettings): ResourceColor {
  const base: ResourceColor = toolbarMotionBackgroundColor(tab, settings)
  if (typeof base === 'string') {
    return base
  }
  // pendingWindow 标签（target=_blank）目标页落定前不按主页呈现自设背景色
  if (tab.isHomeShown() && !tab.pendingWindow && settings.homeBgColor !== '') {
    return settings.nightBlend(settings.homeBgColor)
  }
  return base
}

// 系统栏内容明暗与工具栏图标同一来源：夜间取白色内容；否则按工具栏实际背景
// （theme-color 自适应/主页自设背景/默认 home_bg）判亮度，>=192 取深色内容，否则白色内容。
// 主页自设背景色在非夜间按 nightBlend 后的颜色判亮度。
// tab 为空（启动极早期）按默认 home_bg 资源色判定，与窗口底色保持一致。
export function systemBarDarkContent(tab: TabItem | undefined, settings: AppSettings,
  context: common.UIAbilityContext): boolean {
  if (settings.isNightActive()) {
    return false
  }
  if (tab !== undefined && tab.isHomeShown() && !tab.pendingWindow && settings.homeBgImage !== '') {
    return homeUsesDarkInk(settings)
  }
  const bg: ResourceColor = tab === undefined
    ? $r('app.color.home_bg')
    : toolbarBackgroundColor(tab, settings)
  // 主页无 theme-color 且自设背景为空时 toolbarBackgroundColor 也返回 home_bg 资源，
  // resolveColorHex 统一按当前 colorMode 解析（深色资源夜间态已在上方拦截）
  return luminanceOf(resolveColorHex(bg, context)) >= 192
}
