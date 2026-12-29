import { TabItem } from './Types'
import { AppSettings } from './Settings'
import { parseHomeCss } from './HomeCss'
import { hex6, hexByte } from './ColorHex'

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
  return hexByte(Math.max(floor, Math.floor(settings.homeBgOpacity * 255 / 100)))
}

export function chromeForeground(tab: TabItem, settings: AppSettings, icon: boolean): string {
  if (settings.isNightActive()) {
    return icon ? '#bcbcbc' : '#dedede'
  }
  if (!systemBarDarkContent(tab, settings)) {
    return '#ffffff'
  }
  return icon ? '#232323' : '#de000000'
}

// 空白页和等待目标地址的新窗口不使用主页底色、壁纸或遮罩。
export function usesHomeColors(tab: TabItem, settings: AppSettings): boolean {
  return tab.isHomeShown() && !tab.pendingWindow && settings.homepageMode !== 2
}

export function homeWallpaperThrough(tab: TabItem, settings: AppSettings): boolean {
  if (!usesHomeColors(tab, settings)) {
    return false
  }
  if (settings.homeBgImage !== '') {
    return true
  }
  return parseHomeCss(settings.customCss).urlValue(['body', 'html', '#content']) !== ''
}

export function defaultToolbarColor(settings: AppSettings): string {
  return settings.isNightActive() ? '#121212' : '#ffffff'
}

// 纯色主页在夜间与黑色各占一半，壁纸遮罩独立处理。
export function homeBackgroundColor(settings: AppSettings): string {
  const rgb = parseHexColor(settings.homeBgColor)
  if (rgb === 0xffffff) {
    return defaultToolbarColor(settings)
  }
  return '#' + hex6(settings.isNightActive() ? (rgb & 0xfefefe) >>> 1 : rgb)
}

export function toolbarBackgroundColor(tab: TabItem, settings: AppSettings): string {
  if (usesHomeColors(tab, settings)) {
    return homeWallpaperThrough(tab, settings) ? '#00000000' : homeBackgroundColor(settings)
  }
  if (settings.toolbarColorAdapt && !settings.isNightActive() && !tab.isHomeShown() &&
    !tab.pendingWindow && !tab.isError && tab.themeColor !== '') {
    return tab.themeColor
  }
  return defaultToolbarColor(settings)
}

export function systemBarDarkContent(tab: TabItem | undefined, settings: AppSettings): boolean {
  if (settings.isNightActive()) {
    return false
  }
  if (tab === undefined) {
    return true
  }
  const background = toolbarBackgroundColor(tab, settings)
  return background === '#00000000' ? homeUsesDarkInk(settings) : luminanceOf(background) >= 192
}
