import { fileIo } from '@kit.CoreFileKit'
import { common } from '@kit.AbilityKit'
import { BusinessError } from '@kit.BasicServicesKit'
import { AppSettings } from './Settings'
import { HomeFavRec } from './Types'
import { isJavaScriptUrl } from './DeepLink'
import { HOME_FAV_SHADOWS, HOME_LOGO_STYLES, HOME_LOGO_TYPES, HOME_PILL_STYLES,
  firstCodePoint, homeFavColor } from './HomeStyle'
import { BrowserDb } from './Database'
import { favIconBaseName, favIconRelativePathForBase, HOME_FAVICON_UPDATED_EVENT_ID, probeFaviconByBase } from './FavIcons'
import { homeUsesDarkInk } from './ChromeColors'
import { BROWSER_BAR_HEIGHT_VP } from './ChromeMetrics'
import { i18n } from '@kit.LocalizationKit'
import { emitter } from '@kit.BasicServicesKit'

// 主页收藏增删改后调用：数据源置为待重读，并通知显示中的主页标签重新生成并重载文档
export function notifyHomeFavsChanged(): void {
  HomeDocSource.getInstance().invalidate()
  emitter.emit({ eventId: HOME_FAVICON_UPDATED_EVENT_ID })
}

// 系统语言区域是否为右到左布局
export function isRtlLanguage(): boolean {
  try {
    return i18n.isRTL(i18n.System.getSystemLanguage())
  } catch (error) {
    return false
  }
}

// 主页收藏长按：TabWeb → 主页收藏菜单宿主（HomeFavHost）。data: {id, x, y}（vp，窗口坐标）
export const HOME_FAV_MENU_EVENT_ID: number = 30003
// 回主页时主页文档尚未生成：通知当前主页标签补载
export const HOME_DOC_REQUEST_EVENT_ID: number = 30004

// 主页文档：生成 homepage2.html + homepage.css，由主页标签以 file:// 加载。
// 样式表由主页设置拼出固定规则，用户「自定义 CSS」原文追加在末尾，交给浏览器引擎执行。

const HOME_HTML: string = 'homepage2.html'
const HOME_CSS: string = 'homepage.css'

const HOME_LOGO: string = 'logo.png'
const COLOR_BATCH_SIZE: number = 8


// 浮点数拼接为 CSS 数值：整数带 .0
function num(value: number): string {
  return Number.isInteger(value) ? `${value}.0` : `${value}`
}

function attrEscape(text: string): string {
  return text.replace(/&/g, '&amp;').replace(/"/g, '&quot;').replace(/</g, '&lt;').replace(/>/g, '&gt;')
}

// 主页收藏链接（href 为收藏 id，相对主页文档解析后路径末段即 id）→ 收藏 id；非收藏链接返回 -1
export function parseHomeFavId(url: string): number {
  let raw = url.includes('/') ? url.substring(url.lastIndexOf('/') + 1) : url
  const query = raw.indexOf('?')
  if (query >= 0) {
    raw = raw.substring(0, query)
  }
  return /^[1-9][0-9]*$/.test(raw) ? Number(raw) : -1
}

// 参与生成的设置项签名，任一变化即需重新生成
export function homeDocSettingsSignature(s: AppSettings): string {
  return JSON.stringify([s.homepageMode, s.homeBgColor, s.homeLogoText, s.homeLogoType, s.homeLogoSize, s.homeLogoStyle,
    s.homePillCorner, s.homePillOpacity, s.homePillStrokeWidth, s.homePillStrokeOpacity, s.homePillStyle,
    s.homeLogoWidth, s.homeLogoHeight, s.homeLogoCorner, s.homeBgImage, s.homeLogoImage, s.homeLogoHtml,
    s.homeFavCorner, s.homeFavShadow, s.homeFavWidth, s.homeFavHeight, s.homeFavIconStyle, s.homeBgOpacity,
    s.homeThemeColor, s.homeAdvEffect, s.homeAdvArea, s.homeSearchPosition, s.homeIconEpoch, s.customCss,
    s.urlbarcolor, s.colorEpoch])
}

function favSize(s: AppSettings): number {
  if (s.homeFavWidth !== 0) {
    return s.homeFavWidth
  }
  return s.homeFavHeight !== 0 ? s.homeFavHeight : 48
}

function favHeight(s: AppSettings): number {
  if (s.homeFavHeight !== 0) {
    return s.homeFavHeight
  }
  return s.homeFavWidth !== 0 ? s.homeFavWidth : 48
}

function favRadius(s: AppSettings): number {
  return Math.min(favSize(s), favHeight(s)) / 2 * (s.homeFavCorner / 100)
}

// 收藏底色关闭（「透明」）：标题字用 Logo 色，有底色时为白字
function favColorDisabled(s: AppSettings): boolean {
  return HOME_FAV_SHADOWS[s.homeFavShadow] === '透明'
}

// ============ 样式表 ============

export function buildHomeCss(s: AppSettings, isNight: boolean): string {
  const rules: string[] = []
  const usingLine = HOME_PILL_STYLES[s.homePillStyle] === '线条'
  const borderProp = usingLine ? 'border-bottom' : 'border'
  // 线条样式：背景不透明度与圆角按 0 生效（设置值保留，切回矩形后恢复）
  const pillAlpha = usingLine ? 0 : s.homePillOpacity / 100
  const strokeAlpha = s.homePillStrokeOpacity / 100
  const strokeW = s.homePillStrokeWidth
  const radius = usingLine ? 0 : (s.homePillCorner / 100) * (strokeW + 23)
  const searchShown = s.homeAdvArea === 0
  const blur = s.homeAdvEffect === 1
  const lightTheme = homeUsesDarkInk(s)
  let str6 = '#1b1b1b'
  let str7 = lightTheme ? '#1b1b1b' : '#fafafa'
  const str8 = lightTheme ? 'rgba(0,0,0,0.1)' : 'rgba(255,255,255,0.1)'
  let string2 = `rgba(${lightTheme ? '0, 0, 0' : '255, 255, 255'}, ${num(strokeAlpha)})`
  const str9 = `rgba(233, 233, 233, ${num(strokeAlpha)})`
  let str10 = `rgba(255, 255, 255, ${num(pillAlpha)})`
  const string3 = `rgba(${lightTheme ? '0, 0, 0' : '255, 255, 255'}, ${num(pillAlpha)})`
  let str11 = pillAlpha < 0.5 ? str7 : '#1b1b1b'
  const z4 = !lightTheme && pillAlpha >= 0.5
  const str12 = z4 ? '#1b1b1b' : '#dedede'
  const str13 = z4 ? 'inherit' : '#bcbcbc'
  const z3 = isNight
  let str: string
  let str2: string
  let string: string
  if (blur) {
    str = string3
    str6 = str11
    str2 = str12
    string = str10
  } else {
    string = `rgba(255, 255, 255, ${num(pillAlpha)})`
    str = `rgba(0, 0, 0, ${num(pillAlpha)})`
    str2 = '#dedede'
  }
  let str14 = z3 ? '#dedede' : str7
  if (!z3) {
    str7 = '#dedede'
  }
  const str15 = z3 ? 'rgba(255,255,255,0.1)' : str8
  const str16 = z3 ? str8 : 'rgba(255,255,255,0.1)'
  let str17 = z3 ? str9 : string2
  if (!z3) {
    string2 = str9
  }
  let str18 = z3 ? string3 : str10
  if (!z3) {
    str10 = string3
  }
  let str19 = z3 ? str12 : str11
  if (!z3) {
    str11 = str12
  }
  let str20 = z3 ? str : string
  if (z3) {
    str = string
  }
  let str21 = z3 ? str2 : str6
  if (z3) {
    str2 = str6
  }
  const str22 = blur ? 'backdrop-filter: blur(10px);' : ''
  const str23 = str
  rules.push('* { padding:0; margin:0; box-sizing:border-box; user-drag:none; -webkit-user-drag:none; }')
  rules.push(`html { height:100%; overscroll-behavior-y:none; -webkit-focus-ring-color: transparent; -webkit-tap-highlight-color: ${str15}; -webkit-user-select: none; user-select: none; font-family: -apple-system,system-ui,sans-serif; }`)
  rules.push('body { min-height:100%; max-width:100%; width:600px; margin: auto; text-align: center; }')
  rules.push('#gesture-indicator { height:100%; width:100%; max-width:600px; position:absolute; top:0; bottom:0; z-index:0; overflow:hidden; word-break:break-all; }')
  // 首页布局豁免：保留视口高度分档，Logo、搜索框和收藏整体上移一个地址栏高度（48vp），最多移至网页顶边。
  // 仅限内置首页及其定制预览，不调整普通网页视口或工具栏。首页初始缩放为 1，用 top 定位，保留 transform 供下拉手势使用。
  rules.push(`#content { position: absolute; max-width: 600px; width: 100%; top: max(0px, var(--uia-home-top) - ${BROWSER_BAR_HEIGHT_VP}px); }`)
  const logoStyle = HOME_LOGO_STYLES[s.homeLogoStyle]
  rules.push(`.logo { position: relative; display: inline-block; max-width: 100%; vertical-align: middle; -webkit-tap-highlight-color: transparent; color: ${str14}; font-size: ${s.homeLogoSize}px; ${logoStyle.indexOf('粗体') >= 0 ? 'font-weight: bold;' : ''} ${logoStyle.indexOf('斜体') >= 0 ? 'font-style: italic;' : ''} white-space: normal; word-wrap: break-word; text-decoration: none; }`)
  rules.push(".logo:active::after { content: ''; position: absolute; top: 0; right: 0; bottom: 0; left: 0; border-radius: 12px; background: currentColor; opacity: 0.12; pointer-events: none; }")
  const taghome = logoTagHome(s)
  if (taghome !== '') {
    rules.push(`img.smaller {${s.homeLogoWidth !== 0 ? `width: ${s.homeLogoWidth}px;` : ''} ${s.homeLogoHeight !== 0 ? `height: ${s.homeLogoHeight}px;` : ''} border-radius: ${Math.max(s.homeLogoWidth, s.homeLogoHeight) * s.homeLogoCorner / 200}px; object-fit: cover; }`)
  }
  if (z3) {
    rules.push('img.smaller, .overlay, .title { -webkit-filter: brightness(75%); filter: brightness(75%); }')
  }
  rules.push('span { display:block; overflow:hidden; padding-left:5px; vertical-align:middle; }')
  rules.push('.search_part { display:table; vertical-align:middle; width:90%; max-width:600px; margin:0 auto 20px; padding:0; }')
  rules.push('.search.icon { width: 12px; height: 12px; border: solid 2px currentColor; border-radius: 100%; -webkit-transform: rotate(-45deg); transform: rotate(-45deg); text-align: center; margin: auto; }')
  rules.push(".search.icon:before { content: ''; position: absolute; top: 10px; left: 3px; height: 5px; width: 2px; background-color: currentColor; }")
  rules.push('.search_bar_wrapper { position: relative; display: table; width: 100%; margin: 15px auto 0; }')
  rules.push('.search_bar { position: relative; display: table; width: 100%; margin: 0; }')
  rules.push('input, button { font-family: inherit; }')
  rules.push('#search_input { -webkit-user-select: text; user-select: text; height: 46px; padding: 0 12px; width: 100%; outline: none; border: none; font-size: 15px; background-color: transparent; }')
  rules.push('#search_submit { display: none; outline: none; height: 46px; width: 56px; float: right; font-size: 15px; font-weight: bold; border: none; background-color: transparent; padding: 0 10px; }')
  rules.push(`#search_bar_trigger { position: absolute; inset: 0; z-index: 1; width: 100%; height: 46px; padding: 0; border: 0; border-radius: ${radius}px; background: transparent; color: inherit; }`)
  rules.push('#search_bar_trigger:focus-visible { outline: 2px solid currentColor; outline-offset: 2px; }')
  rules.push(`.search_bar {${borderProp}: ${strokeW}px solid ${str17}; border-radius: ${radius}px; background: ${str18}; ${str22} }`)
  rules.push(`.search_bar { color: ${str19}; }`)
  rules.push('#search_input, #search_submit, .search_bar_active .search.icon { color: inherit; }')
  rules.push(`.search.icon { color: ${z3 ? str13 : 'inherit'}; }`)
  rules.push(`.opSug_wpr { background: ${str20}; ${str22} border: ${strokeW}px solid ${str17}; border-radius: 0 0 ${radius}px ${radius}px; overflow-y: scroll; line-height: normal; position: absolute; width: 100%; max-width: 600px; margin: -${strokeW}px 0 0; z-index: 9999; }`)
  rules.push('.opSug_wpr::-webkit-scrollbar {width: 0;}')
  rules.push('.opSug_wpr table {background: none; padding: 0px; width: 100%; border-spacing: 0;}')
  rules.push('.opSug_wpr tr {padding: 0px; margin: 0px; display: table-row; vertical-align: inherit; border-color: inherit;}')
  rules.push('.opSug_wpr tr:hover {color: #FFF; background: #7B90E3;}')
  rules.push(`.opSug_wpr td { color: ${str21}; font-size: 14px; padding: 10px 17px; background: none; text-align: left; vertical-align: middle; text-decoration: none; text-indent: 0px;}`)
  rules.push(`.search_bar_active {border-radius: ${radius}px ${radius}px 0 0; }`)
  rules.push(`.search_bar_active { color: ${str21}; background: ${str20}; }`)
  rules.push('#bookmark_part { text-align: center; max-width:600px; background-color: transparent; margin: 0 auto; padding: 0; border-radius: 0px; }')
  rules.push('#box_container { text-align: left; margin: 0 auto; font-size: 0; }')
  rules.push(`.box { vertical-align: top; margin: 4px 9px 4px; width: ${favSize(s)}px; border: 0; position: relative; display: inline-block; text-align: center; }`)
  rules.push('.box a { width: 100%; height: 100%; position: absolute; left: 0; top: 0; }')
  rules.push(`.overlay { position: absolute; left: 0; top: 0; border-radius: ${favRadius(s)}px; width: ${favSize(s)}px; height: ${favHeight(s)}px; }`)
  rules.push(`.title { border-radius: ${favRadius(s)}px; color: ${favColorDisabled(s) ? str14 : '#ffffff'}; width: ${favSize(s)}px; line-height: ${favHeight(s)}px; height: ${favHeight(s)}px; font-size: 15px; }`)
  rules.push(`.url { color: ${str14}; margin: 2px 0 0; width: ${favSize(s)}px; height: 20px; line-height: 20px; white-space: normal; word-wrap: break-word; overflow: hidden; text-overflow: clip; ms-text-overflow: clip; font-size: 10px; }`)
  const unit = favSize(s) + 18
  const cap = Math.floor(540 / unit)
  for (let n = 1; n <= cap; n++) {
    rules.push(`@media only screen and (min-width: ${(n + (searchShown ? 1 : 0)) * unit}px) { #box_container { width: ${unit * n}px } }`)
  }
  rules.push('@supports (display: grid) {')
  rules.push('#bookmark_part { width:90%; padding: 0 12px; }')
  rules.push(`#box_container { display:grid; grid-template-columns:repeat(auto-fill, ${favSize(s)}px); justify-content:space-between; column-gap:18px; width:auto; }`)
  rules.push('.box { margin:4px 0; }')
  rules.push('}')
  if (searchShown) {
    rules.push('#content { --uia-home-top: 25%; transition: 0.14s; }')
    rules.push('@media only screen and (min-height:250px) { #content { --uia-home-top: 62px } }')
    rules.push('@media only screen and (min-height:350px) { #content { --uia-home-top: 87px } }')
    rules.push('@media only screen and (min-height:450px) { #content { --uia-home-top: 135px } }')
    rules.push('@media only screen and (min-height:650px) { #content { --uia-home-top: 195px } }')
    rules.push('@media only screen and (min-height:850px) { #content { --uia-home-top: 255px } }')
  } else {
    rules.push('#content { --uia-home-top: 18px; transition: opacity .14s; } .search_part { display: none; }')
  }
  rules.push('.sort-ghost { opacity: 0.3; }')
  if (isRtlLanguage()) {
    rules.push('html { direction: rtl; } #box_container { text-align: right; } #search_submit { float: left; }')
  }
  // 深色分支：写与应用夜间相反的 prefers-color-scheme；主页文档的深浅色跟随应用夜间
  //（TabWeb/HomeDocWeb 的 darkMode），该分支用于系统/应用夜间不一致时的互补配色
  const mediaScheme = isNight ? 'light' : 'dark'
  rules.push(`@media (prefers-color-scheme: ${mediaScheme}){`)
  rules.push(`html { -webkit-tap-highlight-color: ${str16}; }`)
  rules.push(`.logo { color: ${str7}; }`)
  rules.push(`.opSug_wpr td { color: ${str11}; }`)
  rules.push(`.title { color: ${favColorDisabled(s) ? str7 : '#ffffff'}; }`)
  rules.push(`.url { color: ${str7}; }`)
  rules.push(`.search_bar { ${borderProp}: ${strokeW}px solid ${string2}; background: ${str10}; }`)
  rules.push(`.search_bar { color: ${str11}; }`)
  rules.push(`.search.icon { color: ${z3 ? 'inherit' : str13}; }`)
  if (!z3) {
    rules.push('img.smaller, .overlay, .title { -webkit-filter: brightness(75%); filter: brightness(75%); }')
  }
  rules.push(`.opSug_wpr { background: ${str23}; border: ${strokeW}px solid ${string2}; }`)
  rules.push(`.search_bar_active { color: ${str2}; background: ${str23}; }`)
  rules.push(`.opSug_wpr td { color: ${str2}; }`)
  rules.push('}')
  // 搜索位置=主页：隐藏覆盖搜索框的触发按钮，页内输入框接管输入与建议
  if (s.homeSearchPosition === 1) {
    rules.push('#search_bar_trigger { display: none; }')
  }
  // 自定义 CSS 原文追加在末尾
  if (s.customCss !== '') {
    rules.push(s.customCss)
  }
  return rules.join('\n')
}

// Logo 区内容：空串 = 默认图标（img.smaller）
function logoTagHome(s: AppSettings): string {
  const type = HOME_LOGO_TYPES[s.homeLogoType]
  if (type === '图片' && s.homeLogoImage !== '') {
    return `<img class="smaller" src="file://${s.homeLogoImage.startsWith('file://') ? s.homeLogoImage.substring(7) : s.homeLogoImage}">`
  }
  if (type === '文字') {
    return s.homeLogoText
  }
  if (type === 'HTML 代码') {
    return s.homeLogoHtml
  }
  if (type === '无') {
    return '<br>'
  }
  return `<img class="smaller" src="${HOME_LOGO}">`
}

// ============ 文档 ============

// 主页文档输入：收藏列表 + 多彩底色表 + 每项图标地址
export class HomeDocFavs {
  favs: HomeFavRec[] = []
  colors: Record<string, string> = {}
  iconUrls: Record<number, string> = {}
}

export function buildHomeHtml(s: AppSettings, items: HomeDocFavs, bookmarksTitle: string,
  searchTitle: string): string {
  let html = '<!DOCTYPE html><html><head>' +
    '<meta content="text/html; charset=utf-8" http-equiv="Content-Type"/>' +
    '<meta name="color-scheme" content="light dark">' +
    '<meta name="viewport" content="width=device-width, initial-scale=1, user-scalable=no, minimal-ui">' +
    `<title>Uia</title><link id="uia_home_style" rel="stylesheet" href="${HOME_CSS}"></head>` +
    '<body><div class=\'frosted-glass\' id=\'gesture-indicator\'></div><div id="content">' +
    '<div class="search_part">' +
    `<a class="logo" href="via://bookmarks" title="${attrEscape(bookmarksTitle)}">${logoTagHome(s)}</a>` +
    '<div class="search_bar_wrapper">' +
    `<form onsubmit="return search()" class="search_bar" title="${attrEscape(searchTitle)}">` +
    `<button onclick="search()" id="search_submit" value="" aria-label="${attrEscape(searchTitle)}">` +
    '<div class="search icon"></div>' +
    `</button><span><input class="search" onfocus="showButton()" onblur="hideButton()" type="text" value="" ` +
    `autocomplete="off" id="search_input" title="${attrEscape(searchTitle)}"></span></form>` +
    `<button type="button" id="search_bar_trigger" aria-label="${attrEscape(searchTitle)}"></button></div></div>`
  const favs = items.favs
  if (favs.length > 0) {
    html += '<div id="bookmark_part"><div id="box_container">'
    const iconFirst = s.homeFavIconStyle === 0
    for (const item of favs) {
      const title = item.title.trim().replace(/<.*?>/g, '')
      const color = favColorDisabled(s) ? '' : (items.colors[item.url] ?? '')
      const iconUrl = items.iconUrls[item.id] ?? ''
      // 首字始终输出，图标作为覆盖层叠加在首字上
      const hasOverlay = iconFirst && iconUrl !== ''
      html += '<div class="box"><p class="title" aria-hidden="true"' +
        `${color === '' ? '' : ` style="background:${color};"`}>${firstCodePoint(title)}</p>` +
        `<div class="overlay"${hasOverlay ? ` style="background: url('${iconUrl}') no-repeat;background-size: cover;background-position:center center;"` : ''}></div>` +
        `<p class="url" aria-hidden="true">${title}</p>` +
        `<a href="${item.id}" draggable="false"${isJavaScriptUrl(item.url) ? ` data-script="${attrEscape(item.url)}" onclick="location.href=this.dataset.script;return false"` : ''} title="${attrEscape(title)}"></a></div>`
    }
    html += '</div></div>'
  }
  html += HOME_DISABLE_DRAG_SCRIPT + HOME_SEARCH_SCRIPT + HOME_SUGGESTION_SCRIPT
  html += '</div></body></html>'
  return html
}

// 主页内禁止默认拖拽，避免长按收藏触发链接拖放而吞掉上下文菜单
const HOME_DISABLE_DRAG_SCRIPT: string = '<script type="text/javascript">' +
  '(function(){if(window.__uiaDisableDrag){return}window.__uiaDisableDrag=true;' +
  'document.addEventListener("dragstart",function(e){var t=e.target;while(t&&t!==document){' +
  'if(t.getAttribute&&t.getAttribute("draggable")==="true"){return}t=t.parentNode}' +
  'e.preventDefault()},true)})();</script>'

const HOME_SEARCH_SCRIPT: string = '<script type="text/javascript">' +
  'function showButton(){document.getElementById("search_submit").style.display="block"}\n' +
  'function hideButton(){""==document.getElementById("search_input").value&&(document.getElementById("search_submit").style.display="none")}\n' +
  'function search(){var a=document.getElementById("search_input");if(""!=a.value){try{location.href=\'via://search?q=\'+encodeURIComponent(a.value);}catch(b){}a.value="";document.getElementById("search_submit").style.display="none";document.activeElement.blur()}return!1}\n' +
  'function callNativeSearch(){location.href=\'via://search\'}\n' +
  'function initSearchBarTrigger(){var a=document.getElementById("search_bar_trigger"),f=document.querySelector(".search_bar");' +
  'if(!a||!f||"none"==window.getComputedStyle(a).display)return;f.inert=!0;f.setAttribute("aria-hidden","true");' +
  'for(var e=f.querySelectorAll("input,button"),i=0;i<e.length;i++)e[i].disabled=!0;a.addEventListener("click",callNativeSearch,!1)}\n' +
  'function initGesture(){var e,t,n=document.getElementById("content");' +
  'function a(a){var c="touchend"===a.type&&t>88.2;if(null!=t){n.style.transition="";n.style.transform="";n.style.opacity=""}e=null;t=null;c&&callNativeSearch()}' +
  'document.body.addEventListener("touchstart",function(t){a(t);var n=document.scrollingElement||document.documentElement;' +
  '1===t.touches.length&&n.scrollTop<=0&&document.activeElement!==document.getElementById("search_input")&&(e=t.touches[0])});' +
  'document.body.addEventListener("touchmove",function(a){if(e){var c=a.touches[0],l=c.screenY-e.screenY;' +
  'if(null==t){var o=c.screenX-e.screenX;if(!o&&!l)return;Math.abs(o)>=Math.abs(l)&&a.cancelable&&a.preventDefault();' +
  'if(l<=Math.abs(o)||!a.cancelable){e=null;return}n.style.transition="none"}a.cancelable&&a.preventDefault();' +
  't=Math.max(0,Math.min(98,l));n.style.transform="translateY("+t+"px)";n.style.opacity=Math.max(.1,1-t/98)}},{passive:!1});' +
  'document.body.addEventListener("touchend",a);document.body.addEventListener("touchcancel",a)}' +
  'initSearchBarTrigger();initGesture();</script>'

const HOME_SUGGESTION_SCRIPT: string = '<script type="text/javascript">' +
  'var OpenSuggestion=function(){function m(b){function a(c){c=c.target.value;' +
  'try{if(window.__uiaDocument)window.__uiaDocument.send("requestSuggestions",{text:c});else window.uia.postMessage(JSON.stringify({action:106,text:c}))}catch(g){}}' +
  'b.addEventListener("input",a);b.addEventListener("focus",a);document.addEventListener("click",function(c){b.contains(c.target)||k()},!1)}' +
  'function n(b){e.innerHTML="";if(b&&0!==b.length){d.style.display="block";f.classList.add(h);' +
  'for(var a=0;a<b.length;a++){var c=document.createElement("tr"),g=document.createElement("td");' +
  'g.appendChild(document.createTextNode(b[a].toString()));\nc.onclick=function(){l(this.getElementsByTagName("td")[0].textContent)};' +
  'c.className="sug-item";c.appendChild(g);e.appendChild(c)}}else k()}' +
  'function k(){"none"!==d.style.display&&(d.style.display="none",f.classList.remove(h))}var f,d,e,l,h;' +
  'return{bind:function(b,a,c){if(b=document.getElementById(b)){l=c;h=a.formActiveClassName||"sug-form-active";' +
  'for(a=b;a&&"FORM"!==a.tagName;)a=a.parentElement;a&&(f=a,d||(d=document.createElement("div"),d.className="opSug_wpr",' +
  'd.style.display="none",a=document.createElement("table"),\ne=document.createElement("tbody"),e.id="sug_tbody",a.appendChild(e),' +
  'd.appendChild(a),f.parentNode.insertBefore(d,f.nextSibling)),m(b))}},pushSuggestions:function(b){n(b)}}}();</script>' +
  '<script type="text/javascript">function show(str){var searchbox = document.getElementById("search_input"); ' +
  'searchbox.value = str; searchbox.blur(); search();}var params = {"formActiveClassName":\'search_bar_active\' }; ' +
  'OpenSuggestion.bind("search_input",params,show); </script>'

// ============ 文件 ============

export class HomeDocFile {
  private static instance: HomeDocFile | null = null

  static getInstance(): HomeDocFile {
    if (HomeDocFile.instance === null) {
      HomeDocFile.instance = new HomeDocFile()
    }
    return HomeDocFile.instance
  }

  private cssSignature: string = ''
  private htmlSignature: string = ''
  private dir: string = ''

  private async readExisting(path: string): Promise<string> {
    try {
      return await fileIo.readText(path)
    } catch (error) {
      return ''
    }
  }

  // 冷启动只预读以便比对；核对当前内容之前不向导航暴露文件地址。
  async prepare(context: common.Context): Promise<void> {
    if (this.dir !== '') {
      return
    }
    const dir = context.filesDir
    const saved = await Promise.all([
      this.readExisting(`${dir}/${HOME_CSS}`), this.readExisting(`${dir}/${HOME_HTML}`)
    ])
    this.cssSignature = saved[0]
    this.htmlSignature = saved[1]
  }

  // 样式与结构分别按签名判等，内容变了才重写对应文件（尽量少磁盘擦写）；返回主页文档 file:// 地址
  ensure(context: common.Context, css: string, html: string): string {
    const first = this.dir === ''
    if (first) {
      this.dir = context.filesDir
    }
    const url = `file://${this.dir}/${HOME_HTML}`
    const cssChanged = css !== this.cssSignature
    const htmlChanged = html !== this.htmlSignature
    if (!first && !cssChanged && !htmlChanged) {
      return url
    }
    try {
      if (cssChanged) {
        this.cssSignature = css
        this.writeText(`${this.dir}/${HOME_CSS}`, css)
      }
      if (htmlChanged) {
        this.htmlSignature = html
        this.writeText(`${this.dir}/${HOME_HTML}`, html)
      }
      if (!fileIo.accessSync(`${this.dir}/${HOME_LOGO}`)) {
        const raw = context.resourceManager.getMediaContentSync($r('app.media.foreground').id)
        const file = fileIo.openSync(`${this.dir}/${HOME_LOGO}`,
          fileIo.OpenMode.READ_WRITE | fileIo.OpenMode.CREATE | fileIo.OpenMode.TRUNC)
        try {
          fileIo.writeSync(file.fd, raw.buffer.slice(raw.byteOffset, raw.byteOffset + raw.byteLength))
        } finally {
          fileIo.closeSync(file)
        }
      }
    } catch (error) {
      console.error(`write home doc failed: ${(error as BusinessError).message}`)
      this.cssSignature = ''
      this.htmlSignature = ''
      return ''
    }
    return url
  }

  // 当前主页文档地址（尚未生成时为空串）
  url(): string {
    return this.dir === '' ? '' : `file://${this.dir}/${HOME_HTML}`
  }

  // 只响应本应用生成的主页样式表，预览和主页都读取最近写入的完整内容。
  styleResponse(url: string): WebResourceResponse | null {
    if (this.dir === '' || url !== `file://${this.dir}/${HOME_CSS}` || this.cssSignature === '') {
      return null
    }
    const response = new WebResourceResponse()
    response.setResponseCode(200)
    response.setReasonMessage('OK')
    response.setResponseMimeType('text/css')
    response.setResponseEncoding('utf-8')
    response.setResponseHeader([{ headerKey: 'Cache-Control', headerValue: 'no-cache' }])
    response.setResponseData(this.cssSignature)
    return response
  }

  // 外部要求重写（如收藏变更后签名恰好未变）
  invalidate(): void {
    this.cssSignature = ''
    this.htmlSignature = ''
  }

  private writeText(path: string, text: string): void {
    const file = fileIo.openSync(path, fileIo.OpenMode.READ_WRITE | fileIo.OpenMode.CREATE | fileIo.OpenMode.TRUNC)
    try {
      fileIo.writeSync(file.fd, text)
    } finally {
      fileIo.closeSync(file)
    }
  }
}

// 主页文档数据源：读取主页收藏（图标探测、多彩底色），生成并落盘主页文档。
// 收藏或图标变化后调用 invalidate，下次 ensure 重新读取。
export class HomeDocSource {
  private static instance: HomeDocSource | null = null

  static getInstance(): HomeDocSource {
    if (HomeDocSource.instance === null) {
      HomeDocSource.instance = new HomeDocSource()
    }
    return HomeDocSource.instance
  }

  private favs: HomeFavRec[] = []
  private colors: Record<string, string> = {}
  private iconUrls: Record<number, string> = {}
  private dirty: boolean = true
  private documentKey: string = ''
  // 进行中的收藏重读任务：主页标签与定制预览会同时调用 ensure，必须共用同一次重读
  private reloadTask: Promise<void> | null = null

  invalidate(): void {
    this.dirty = true
  }

  // 收藏是否需要重新读取
  isDirty(): boolean {
    return this.dirty
  }

  // 当前显示主页文档的标签提供的脚本执行入口（vp 量测用）
  pageProbe: ((js: string) => Promise<string>) | null = null

  // 主页首个收藏到标签视口顶部的距离（vp）；无收藏或不可得返回 -1
  async firstFavRowTop(): Promise<number> {
    if (this.favs.length === 0 || this.pageProbe === null) {
      return -1
    }
    try {
      const raw = await this.pageProbe(
        '(function(){var b=document.querySelector(".box");if(!b)return "-1";return String(b.getBoundingClientRect().top)})()')
      const top = Number(raw.replace(/^"|"$/g, ''))
      return Number.isNaN(top) ? -1 : top
    } catch (error) {
      return -1
    }
  }

  favById(id: number): HomeFavRec | null {
    for (const fav of this.favs) {
      if (fav.id === id) {
        return fav
      }
    }
    return null
  }

  favsSnapshot(): HomeFavRec[] {
    return this.favs
  }

  private async loadColor(url: string, colors: Record<string, string>): Promise<void> {
    try {
      colors[url] = await homeFavColor(url)
    } catch (error) {
      colors[url] = ''
    }
  }

  // 重读主页收藏：读完后一次性替换快照，避免读到写了一半的数据
  private async reloadFavs(context: common.Context, s: AppSettings): Promise<void> {
    const colors: Record<string, string> = {}
    const iconUrls: Record<number, string> = {}
    let items: HomeFavRec[] = []
    try {
      items = await BrowserDb.getInstance().listHomeFavs(true)
      const filesDir = context.filesDir
      const icons = new Map<string, string>()
      const pending: Promise<void>[] = []
      const useColor = !favColorDisabled(s)
      for (const item of items) {
        const base = await favIconBaseName(item.url)
        iconUrls[item.id] = favIconRelativePathForBase(base)
        if (item.url !== '') {
          let found = icons.get(base)
          if (found === undefined) {
            found = probeFaviconByBase(base, filesDir)
            icons.set(base, found)
          }
          if (found !== '') {
            item.icon = found
          }
        }
        if (!useColor || colors[item.url] !== undefined) {
          continue
        }
        // 颜色只由网址决定；本次快照只保留仍在收藏中的网址。
        colors[item.url] = this.colors[item.url] ?? ''
        if (colors[item.url] === '') {
          pending.push(this.loadColor(item.url, colors))
          if (pending.length === COLOR_BATCH_SIZE) {
            await Promise.all(pending)
            pending.length = 0
          }
        }
      }
      if (pending.length > 0) {
        await Promise.all(pending)
      }
    } catch (error) {
      console.error(`list home favs failed: ${(error as BusinessError).message}`)
    }
    this.favs = items
    this.colors = colors
    this.iconUrls = iconUrls
    this.documentKey = ''
  }

  private async refresh(context: common.Context, s: AppSettings): Promise<void> {
    try {
      await Promise.all([this.reloadFavs(context, s), HomeDocFile.getInstance().prepare(context)])
    } finally {
      this.reloadTask = null
    }
  }

  // 重读期间再次收到变更时，所有等待者都以最后一次读取为准。
  async prepare(context: common.Context, s: AppSettings): Promise<void> {
    while (this.dirty || this.reloadTask !== null) {
      if (this.reloadTask === null) {
        this.dirty = false
        this.reloadTask = this.refresh(context, s)
      }
      await this.reloadTask
    }
  }

  // 生成主页文档；返回 file:// 地址，失败返回空串
  async ensure(context: common.Context, s: AppSettings): Promise<string> {
    if (this.dirty || this.reloadTask !== null) {
      await this.prepare(context, s)
    }
    let bookmarksTitle = 'Bookmarks'
    let searchTitle = 'Search'
    try {
      bookmarksTitle = context.resourceManager.getStringByNameSync('bookmarks')
      searchTitle = context.resourceManager.getStringByNameSync('search')
    } catch (error) {
    }
    const night = s.getApplicationDark()
    const key = JSON.stringify([homeDocSettingsSignature(s), night, isRtlLanguage(), bookmarksTitle, searchTitle])
    if (key !== this.documentKey) {
      const favs = new HomeDocFavs()
      favs.favs = this.favs
      favs.colors = this.colors
      favs.iconUrls = this.iconUrls
      this.lastCss = buildHomeCss(s, night)
      this.lastHtml = buildHomeHtml(s, favs, bookmarksTitle, searchTitle)
      this.documentKey = key
    }
    return HomeDocFile.getInstance().ensure(context, this.lastCss, this.lastHtml)
  }

  // 最近一次生成的样式与结构，供预览判断能否只换样式不重载
  lastCss: string = ''
  lastHtml: string = ''
}

// 主页文档网址判定（主页标签以该文档呈现主页）
export function isHomeDocUrl(url: string): boolean {
  const home = HomeDocFile.getInstance().url()
  return home !== '' && url === home
}
