import { TabItem } from './Types'
import { hex6 } from './ColorHex'
import { common } from '@kit.AbilityKit'
import { util } from '@kit.ArkTS'

// 阅读模式注入引擎
// - readability.js（Readability 库）
// - readerable.js（isProbablyReaderable）
// - reader_enter.js（进入阅读模式，生成 .uia-reader-body/.uia-reader-header 覆盖层）
// - 退出清理脚本
// - reader_check.js（状态 0/1/3/5）
// - 快速检查（已在阅读模式返回 3，否则 0）
// - 静态 CSS 注入（__uia_reader__）
// - 主题/字号/自定义 CSS 注入（__uia_reader_custom__）
// - 正文提取（TTS 用）
// 阅读视图的基础样式。
const READER_STATIC_CSS: string = '@media print{body{overflow:auto!important}body>*{display:none!important}.uia-reader-body{display:block!important;position:static!important}}.uia-reader-body{position:fixed;left:0;right:0;top:0;bottom:0;overflow:auto;z-index:2147483647!important;color:#000}.uia-reader-body *{background-color:transparent!important}.uia-reader-header{text-align:start;margin:0 16px 32px}.uia-reader-header>h1{font-size:1.4em;font-weight:700;line-height:1.8;width:100%;padding:32px 0 0;margin:0;text-indent:0!important}.uia-reader-header>div{opacity:.8;font-size:.8em}.uia-reader-header>div>a{color:#0269c8}.uia-reader-content{font-size:1em;line-height:1.2;margin:10px 16px 0;overflow-wrap:break-word}.uia-reader-content a,.uia-reader-content a:active,.uia-reader-content a:hover,.uia-reader-content a:visited{color:#0269c8}.uia-reader-content h1,.uia-reader-content h2,.uia-reader-content h3,.uia-reader-content h4,.uia-reader-content h5{margin-top:16px;margin-bottom:16px;font-weight:700;line-height:1.8}.uia-reader-content h1{font-size:1.4em}.uia-reader-content h2{font-size:1.2em}.uia-reader-content h3{font-size:1.1em}.uia-reader-content *{max-width:100%;height:auto}.uia-reader-content p{font-size:1em;line-height:1.8;padding:0 0 20px}.uia-reader-content .wp-caption,.uia-reader-content figure{width:100%;margin:0 0 32px}.uia-reader-content .wp-caption img,.uia-reader-content figure img,.uia-reader-content p>a:only-child>img:only-child,.uia-reader-content p>img:only-child{margin-left:auto;margin-right:auto}.uia-reader-content .caption,.uia-reader-content .wp-caption-text,.uia-reader-content figcaption{font-size:.9em;margin:0;padding-top:4px}.uia-reader-content code,.uia-reader-content pre{white-space:pre-wrap;margin-bottom:3px;font-family:monospace!important}.uia-reader-content code{padding:2px 4px;font-size:.9em;background-color:#f9f2f4;border-radius:4px}.uia-reader-content pre{padding:9px;font-size:.9em;border:1px solid #ccc;border-radius:4px}.uia-reader-content blockquote{margin:0 0 20px;padding:0;padding-inline-start:16px;border:0;border-left:2px solid}.uia-reader-content ol,.uia-reader-content ul{margin:0 0 20px;padding:0;line-height:1.5}.uia-reader-content ul{padding-inline-start:30px;list-style:disc!important}.uia-reader-content ol{padding-inline-start:35px;list-style:decimal!important}.uia-reader-content img.emoji,.uia-reader-content img.wp-smiley{border-width:0;width:1em;margin:0 .07em;padding:0}.uia-reader-content table{border-collapse:collapse;border:1px solid hsla(0,0%,50.2%,.5)}.uia-reader-content td,.uia-reader-content th{border:1px solid hsla(0,0%,50.2%,.5);padding:2px}'

// 退出阅读模式清理脚本
const READER_EXIT_SCRIPT: string = `(function() {
  document.querySelectorAll('.uia-reader-body, #__uia_reader__, #__uia_reader_custom__').forEach(node => node.remove());
  const saved = 'uia-reader-data';
  const body = document.body;
  if (body && body.hasAttribute(saved)) {
    body.style.overflow = body.getAttribute(saved);
    body.removeAttribute(saved);
  }
  const viewport = document.querySelector('meta[name="viewport"]');
  if (viewport && viewport.hasAttribute(saved)) {
    viewport.setAttribute('content', viewport.getAttribute(saved));
    viewport.removeAttribute(saved);
  } else if (viewport && viewport.hasAttribute('data-uia-reader-viewport')) {
    viewport.removeAttribute('content');
    viewport.removeAttribute('data-uia-reader-viewport');
  }
})()`

// 快速检查（阅读模式中 → 3，否则 0）
const READER_QUICK_CHECK_SCRIPT: string = 'document.getElementsByClassName("uia-reader-body").length>0?3:0;'

// 阅读模式、朗读和网页问答共用正文提取。
const READER_EXTRACT_TEXT_SCRIPT: string = '(function(){if(!document||!document.body)return"";var e=document.getElementsByClassName("uia-reader-body");if(e.length>0)return e[0].innerText;var t=document.body.innerText;const n=document.getElementsByTagName("iframe");for(let e=0;e<n.length;e++)try{n[e].contentDocument&&n[e].contentDocument.body&&(t+="\\n"+n[e].contentDocument.body.innerText)}catch(e){}if(t.length<2e3)return t;if("undefined"!=typeof Readability){var o=document.cloneNode(!0),i=new Readability(o,{classesToPreserve:["caption","emoji","hidden","invisible","sr-only","visually-hidden","visuallyhidden","wp-caption","wp-caption-text","wp-smiley"],keepIds:!1}).parse();if(i&&i.textContent&&i.textContent.length>200)return i.textContent}return t})()'

// 阅读模式状态
export const READER_STATE_NONE: number = 0
export const READER_STATE_AVAILABLE: number = 1
export const READER_STATE_IN_READER: number = 3
export const READER_STATE_AUTO_ENTER: number = 5

// 主题色：0(默认白)/黄/绿/蓝灰/深灰，ARGB int
export const READER_THEME_COLORS: number[] = [0, -462365, -4133433, -11908531, -15592942]

export function readerThemeHex(themeColor: number): string {
  return themeColor === 0 ? '#FFFFFF' : `#${hex6(themeColor)}`
}

export class Reader {
  private static readabilityScript: string | null = null
  private static readerableScript: string | null = null
  private static enterScript: string | null = null
  private static checkScript: string | null = null

  // 注入 Readability + isProbablyReaderable（可读页面准备）
  static async injectReaderScripts(tab: TabItem): Promise<void> {
    if (tab.isHomePage() || !Reader.supportsUrl(tab.url)) {
      return
    }
    const documentVersion = tab.readerDocumentVersion
    const url = tab.url
    try {
      const readability = await Reader.loadScript('readability.js', (v: string) => Reader.readabilityScript = v,
        (): string | null => Reader.readabilityScript)
      const readerable = await Reader.loadScript('readerable.js', (v: string) => Reader.readerableScript = v,
        (): string | null => Reader.readerableScript)
      if (tab.readerDocumentVersion !== documentVersion || tab.url !== url) {
        return
      }
      await tab.controller.runJavaScript(readability)
      if (tab.readerDocumentVersion === documentVersion && tab.url === url) {
        await tab.controller.runJavaScript(readerable)
      }
    } catch (error) {
      console.error('inject reader scripts failed')
    }
  }

  // 检查阅读状态（0 不可读 / 1 可读 / 3 阅读模式中 / 5 自动开启已确认）
  static async checkState(tab: TabItem): Promise<number> {
    if (tab.isHomePage() || !Reader.supportsUrl(tab.url)) {
      return READER_STATE_NONE
    }
    const documentVersion = tab.readerDocumentVersion
    const url = tab.url
    try {
      const script = Reader.canDetectReader(url) ?
        await Reader.loadScript('reader_check.js', (v: string) => Reader.checkScript = v,
          (): string | null => Reader.checkScript) : READER_QUICK_CHECK_SCRIPT
      if (tab.readerDocumentVersion !== documentVersion || tab.url !== url) {
        return READER_STATE_NONE
      }
      const result = await tab.controller.runJavaScript(script)
      return Reader.parseState(result)
    } catch (error) {
      return READER_STATE_NONE
    }
  }

  // 进入阅读模式（注入静态 CSS + 生成 uia-reader-body 覆盖层）
  static async enterReader(tab: TabItem, themeColor: number, fontSize: number, customCss: string): Promise<boolean> {
    if (tab.isHomePage() || !Reader.supportsUrl(tab.url)) {
      return false
    }
    const documentVersion = tab.readerDocumentVersion
    const url = tab.url
    try {
      const enter = await Reader.loadScript('reader_enter.js', (v: string) => Reader.enterScript = v,
        (): string | null => Reader.enterScript)
      if (tab.readerDocumentVersion !== documentVersion || tab.url !== url) {
        return false
      }
      const result = await tab.controller.runJavaScript(`(function() {
        if (!(${enter})) return 0;
        ${Reader.styleScript('__uia_reader__', READER_STATIC_CSS)};
        ${Reader.themeScript(themeColor, fontSize, customCss)};
        return ${READER_STATE_IN_READER};
      })()`)
      return Reader.parseState(result) === READER_STATE_IN_READER
    } catch (error) {
      console.error('enter reader failed')
      return false
    }
  }

  // 退出阅读模式
  static async exitReader(tab: TabItem): Promise<boolean> {
    try {
      await tab.controller.runJavaScript(READER_EXIT_SCRIPT)
      return true
    } catch (error) {
      console.error('exit reader failed')
      return false
    }
  }

  static async applyTheme(tab: TabItem, themeColor: number, fontSize: number, customCss: string): Promise<boolean> {
    try {
      const result = await tab.controller.runJavaScript(`(function() {
        if (!document.querySelector('.uia-reader-body')) return 0;
        ${Reader.themeScript(themeColor, fontSize, customCss)};
        return ${READER_STATE_IN_READER};
      })()`)
      return Reader.parseState(result) === READER_STATE_IN_READER
    } catch (error) {
      return false
    }
  }

  static async isInReader(tab: TabItem): Promise<boolean> {
    try {
      const result = await tab.controller.runJavaScript(READER_QUICK_CHECK_SCRIPT)
      return Reader.parseState(result) === READER_STATE_IN_READER
    } catch (error) {
      return false
    }
  }

  static async extractText(tab: TabItem): Promise<string> {
    if (tab.isHomePage()) {
      return ''
    }
    try {
      const result = await tab.controller.runJavaScript(`JSON.stringify({ text: ${READER_EXTRACT_TEXT_SCRIPT} })`)
      const decoded = JSON.parse(result) as Object
      const payload = (typeof decoded === 'string' ? JSON.parse(decoded) : decoded) as Record<string, Object>
      const text = payload['text']
      return typeof text === 'string' ? text : ''
    } catch (error) {
      console.error('extract page text failed')
      return ''
    }
  }

  // 主题 CSS（背景色/文字色/暗色变体/字号/自定义 CSS）
  static buildThemeCss(themeColor: number, fontSize: number, customCss: string): string {
    let color = themeColor
    if (color === 0) {
      // 0 → -1（白）
      color = -1
    }
    const textColor = Reader.isLightColor(color) ? -16777216 : -1
    const darkBg = color === -1 ? -16777216 : Reader.darkenColor(color)
    const darkText = Reader.isLightColor(darkBg) ? -16777216 : -1
    const bg = hex6(color)
    const darkBgHex = hex6(darkBg)
    const text = hex6(textColor)
    const darkTextHex = hex6(darkText)
    return `.uia-reader-body,.uia-reader-body>div{background-color: #${bg} !important;}` +
      `.uia-reader-body {color: #${text} !important;font-size: ${fontSize}px !important;}` +
      `@media (prefers-color-scheme: dark) {.uia-reader-body,.uia-reader-body>div{background-color: #${darkBgHex} !important;}` +
      `.uia-reader-body {color: #${darkTextHex} !important;}}` + customCss
  }

  private static themeScript(themeColor: number, fontSize: number, customCss: string): string {
    const size = Math.min(84, Math.max(8, fontSize))
    return Reader.styleScript('__uia_reader_custom__', Reader.buildThemeCss(themeColor, size, customCss))
  }

  // 创建或更新 <style id> 注入脚本
  private static styleScript(elementId: string, content: string): string {
    return `(function() {
      let style = document.getElementById(${JSON.stringify(elementId)});
      if (!style) {
        style = document.createElement('style');
        style.id = ${JSON.stringify(elementId)};
        document.head.appendChild(style);
      }
      style.textContent = ${JSON.stringify(content)};
    })()`
  }

  static supportsUrl(url: string): boolean {
    return /^https?:\/\//i.test(url)
  }

  // 搜索结果和工具页面不主动提示阅读模式，仍可通过菜单手动开启。
  private static canDetectReader(url: string): boolean {
    return !(Reader.fileTypeOf(url) === 'js' ||
      (url.includes('.baidu.com/') && url.includes('/s?')) ||
      (url.includes('.bing.com/') && url.includes('/search?')) ||
      (url.includes('.sogou.com/') && url.includes('/sl?')) ||
      (url.includes('.so.com/') && url.includes('/s?')) ||
      (url.includes('.google.com/') && url.includes('/search?')) ||
      (url.includes('.metaso.cn/') && url.includes('/search/')) ||
      url.includes('://tool.lu/') || url.endsWith('.user.js'))
  }

  // 按扩展名判定文件类型
  private static fileTypeOf(url: string): string {
    const queryIndex = url.indexOf('?')
    const hashIndex = url.indexOf('#')
    let end = url.length
    if (queryIndex >= 0) {
      end = queryIndex
    }
    if (hashIndex >= 0 && hashIndex < end) {
      end = hashIndex
    }
    const path = url.substring(0, end)
    const dotIndex = path.lastIndexOf('.')
    const slashIndex = path.lastIndexOf('/')
    if (dotIndex < 0 || dotIndex < slashIndex) {
      return ''
    }
    return path.substring(dotIndex + 1).toLowerCase()
  }

  private static parseState(result: string): number {
    if (result === '') {
      return READER_STATE_NONE
    }
    const value = Number(result)
    return Number.isNaN(value) ? READER_STATE_NONE : value
  }

  // 颜色亮度判定（亮色 → 深色文字）
  private static isLightColor(argb: number): boolean {
    const r = (argb >> 16) & 0xFF
    const g = (argb >> 8) & 0xFF
    const b = argb & 0xFF
    return r * 0.299 + g * 0.587 + b * 0.114 >= 192
  }

  // 暗色模式保留主题色各通道的 30%。
  private static darkenColor(argb: number): number {
    const r = Math.floor(((argb >> 16) & 0xFF) * 0.3)
    const g = Math.floor(((argb >> 8) & 0xFF) * 0.3)
    const b = Math.floor((argb & 0xFF) * 0.3)
    return 0xFF000000 | (r << 16) | (g << 8) | b
  }

  private static async loadScript(name: string,
    save: (v: string) => void, cached: () => string | null): Promise<string> {
    const hit = cached()
    if (hit !== null) {
      return hit
    }
    const content = await Reader.readRawFile(name)
    save(content)
    return content
  }

  private static rawFileCache: Map<string, string> = new Map()

  private static async readRawFile(name: string): Promise<string> {
    const hit = Reader.rawFileCache.get(name)
    if (hit !== undefined) {
      return hit
    }
    const context = AppContextHolder.getContext()
    if (context === null) {
      return ''
    }
    const data: Uint8Array = await context.resourceManager.getRawFileContent(name)
    const decoder = util.TextDecoder.create('utf-8')
    const text = decoder.decodeToString(data)
    Reader.rawFileCache.set(name, text)
    return text
  }
}


// 应用上下文持有（rawfile 读取需要）
export class AppContextHolder {
  private static context: common.Context | null = null

  static setContext(context: common.Context): void {
    AppContextHolder.context = context
  }

  static getContext(): common.Context | null {
    return AppContextHolder.context
  }
}

export function initReaderContext(context: common.Context): void {
  AppContextHolder.setContext(context)
}
