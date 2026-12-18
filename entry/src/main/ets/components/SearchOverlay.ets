import { http } from '@kit.NetworkKit'
import { showViaConfirm } from './ViaConfirmDialog'
import { util } from '@kit.ArkTS'
import { i18n } from '@kit.LocalizationKit'
import { display } from '@kit.ArkUI'
import { AppSettings, CustomEngineRec } from '../common/Settings'
import { TabStore } from '../common/TabStore'
import { BrowserDb } from '../common/Database'
import {
  SearchEngineDef,
  getBuiltinEngines,
  applyTemplate,
  buildSearchUrl,
  buildSuggestUrl,
  findEngine,
  findSuggestSource,
  isUrlLike,
  normalizeUrl,
  engineKeyFromId
} from '../common/SearchEngines'
import { ViaIcon } from './ViaIcon'
import { computeDialogWidthVp } from './ViaDialogCard'
import { SearchEngineDialog } from './SearchEngineDialog'
import { parseUiaDeepLink } from '../common/DeepLink'

// 输入行高 = 图标槽 = 建议行图标 = 48dp
const URL_BAR_HEIGHT: number = 48
// 图标 padding 13dp，实图 48-2*13 = 22dp
const URL_ICON_PADDING: number = 13
const URL_ICON_SIZE: number = 22
// 输入条/建议列表外侧圆角 18dp
const URL_PANEL_RADIUS: number = 18
// 建议列表远离输入条一侧留 72dp
const URL_FAR_MARGIN: number = 72
// paddingTop/Bottom 4dp + 图标 48dp = 56dp 恒定行高
const URL_ROW_HEIGHT: number = 56

// 固定 5 条
const SUGGEST_LIMIT: number = 5
// connectTimeout 3000，UA 固定 Mozilla/5.0
const SUGGEST_TIMEOUT: number = 3000
const SUGGEST_UA: string = 'Mozilla/5.0'
// 建议 LRU 缓存 128 条，缓存键 "source:query"
const SUGGEST_CACHE_SIZE: number = 128
// 网络建议仅当输入长度 ≤ 200
const SUGGEST_MAX_INPUT: number = 200

// 建议行类型：0 URL、1 标签页、2 书签、8 历史、16 网络、64 计算器
class SuggestRow {
  type: number = 0
  text: string = ''
  sub: string = ''
  tabIndex: number = -1

  constructor(type: number, text: string, sub: string = '', tabIndex: number = -1) {
    this.type = type
    this.text = text
    this.sub = sub
    this.tabIndex = tabIndex
  }
}

// 计算器求值（BigDecimal 14 位 HALF_UP、% 后缀除 100、^ 右结合、
// 隐式乘法、pi/e、sin/cos/tan/log/ln/abs/sqrt、×÷、≤256 字符、结果 0 → "0"）
class Calculator {
  private src: string = ''
  private pos: number = 0
  // 必须出现过运算符才算计算器
  private hasOp: boolean = false

  static evaluate(input: string): string | null {
    const trimmed = input.trim()
    if (trimmed === '' || input.length > 256) {
      return null
    }
    try {
      const calc = new Calculator()
      calc.src = trimmed.toLowerCase()
      const value = calc.parseRoot()
      if (calc.hasOp && Number.isFinite(value)) {
        return Calculator.formatResult(value)
      }
    } catch (error) {
      // 吞掉解析异常返回 null
    }
    return null
  }

  // BigDecimal(double, MathContext(14, HALF_UP)).stripTrailingZeros().toPlainString()，0 → "0"
  private static formatResult(value: number): string {
    if (value === 0) {
      return '0'
    }
    const rounded = Number(value.toPrecision(14))
    let text = rounded.toString()
    if (text.indexOf('e') >= 0 || text.indexOf('E') >= 0) {
      // 展开科学计数法为纯小数（toPlainString 语义）
      const negative = text.startsWith('-')
      if (negative) {
        text = text.substring(1)
      }
      const eIndex = text.indexOf('e') >= 0 ? text.indexOf('e') : text.indexOf('E')
      const mantissa = text.substring(0, eIndex)
      const exponent = Number(text.substring(eIndex + 1))
      let digits = mantissa.replace('.', '')
      let point = mantissa.indexOf('.') >= 0 ? mantissa.indexOf('.') : mantissa.length
      point += exponent
      let plain = ''
      if (point <= 0) {
        plain = '0.' + '0'.repeat(-point) + digits
      } else if (point >= digits.length) {
        plain = digits + '0'.repeat(point - digits.length)
      } else {
        plain = digits.substring(0, point) + '.' + digits.substring(point)
      }
      text = (negative ? '-' : '') + plain
    }
    // stripTrailingZeros：去掉小数部分末尾 0
    if (text.indexOf('.') >= 0) {
      text = text.replace(/0+$/, '').replace(/\.$/, '')
    }
    if (text === '-0') {
      text = '0'
    }
    return text
  }

  private peek(): string {
    return this.src.charAt(this.pos)
  }

  private skipSpace(): void {
    while (this.pos < this.src.length && /\s/.test(this.src.charAt(this.pos))) {
      this.pos++
    }
  }

  private consume(ch: string): boolean {
    this.skipSpace()
    if (this.pos < this.src.length && this.src.charAt(this.pos) === ch) {
      this.pos++
      return true
    }
    return false
  }

  // 整串解析，结尾必须到达末尾
  private parseRoot(): number {
    const value = this.parseAddSub()
    this.skipSpace()
    if (this.pos !== this.src.length) {
      throw new Error('trailing')
    }
    return value
  }

  // 加减
  private parseAddSub(): number {
    let value = this.parseMulDiv()
    while (true) {
      if (this.consume('+')) {
        this.hasOp = true
        value += this.parseMulDiv()
      } else if (this.consume('-')) {
        this.hasOp = true
        value -= this.parseMulDiv()
      } else {
        return value
      }
    }
  }

  // 乘除/÷× 与隐式乘法（"2pi"、"2(3)"），"2 3" 抛异常
  private parseMulDiv(): number {
    let value = this.parseUnary()
    while (true) {
      if (this.consume('*') || this.consume('×')) {
        this.hasOp = true
        value *= this.parseUnary()
      } else if (this.consume('/') || this.consume('÷')) {
        this.hasOp = true
        const divisor = this.parseUnary()
        if (divisor === 0) {
          throw new Error('div0')
        }
        value /= divisor
      } else {
        if (!this.startsFactor()) {
          return value
        }
        if (this.startsNumber()) {
          // 隐式乘法右侧是纯数字（"2 3"）→ 非法
          throw new Error('implicit-number')
        }
        this.hasOp = true
        value *= this.parseUnary()
      }
    }
  }

  // 一元正负
  private parseUnary(): number {
    if (this.consume('+')) {
      return this.parseUnary()
    }
    if (this.consume('-')) {
      this.hasOp = true
      return -this.parseUnary()
    }
    return this.parsePower()
  }

  // ^ 右结合 + % 后缀（连续 % 连除 100）
  private parsePower(): number {
    let value = this.parseAtom()
    if (this.consume('^')) {
      this.hasOp = true
      value = Math.pow(value, this.parseUnary())
    }
    while (this.consume('%')) {
      this.hasOp = true
      value /= 100
    }
    return value
  }

  // 下一字符是否 ( . 数字 字母（隐式乘法判定）
  private startsFactor(): boolean {
    this.skipSpace()
    if (this.pos >= this.src.length) {
      return false
    }
    const ch = this.peek()
    return ch === '(' || ch === '.' || this.isDigit(ch) || this.isLetter(ch)
  }

  // 下一字符是否 . 或数字
  private startsNumber(): boolean {
    this.skipSpace()
    if (this.pos >= this.src.length) {
      return false
    }
    const ch = this.peek()
    return ch === '.' || this.isDigit(ch)
  }

  private isDigit(ch: string): boolean {
    return ch >= '0' && ch <= '9'
  }

  private isLetter(ch: string): boolean {
    return (ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')
  }

  // 括号 / 数字 / pi / e / 函数
  private parseAtom(): number {
    this.skipSpace()
    if (this.consume('(')) {
      const value = this.parseAddSub()
      if (!this.consume(')')) {
        throw new Error('paren')
      }
      return value
    }
    if (this.pos < this.src.length && (this.isDigit(this.peek()) || this.peek() === '.')) {
      return this.parseNumber()
    }
    const name = this.parseName()
    if (name === 'pi') {
      return 3.141592653589793
    }
    if (name === 'e') {
      return 2.718281828459045
    }
    if (name === '' || !this.consume('(')) {
      throw new Error('name')
    }
    const value = this.parseAddSub()
    if (!this.consume(')')) {
      throw new Error('paren')
    }
    this.hasOp = true
    if (name === 'ln') {
      if (value <= 0) {
        throw new Error('domain')
      }
      return Math.log(value)
    }
    if (name === 'abs') {
      return Math.abs(value)
    }
    if (name === 'cos') {
      return Math.cos(value)
    }
    if (name === 'log') {
      if (value <= 0) {
        throw new Error('domain')
      }
      return Math.log10(value)
    }
    if (name === 'sin') {
      return Math.sin(value)
    }
    if (name === 'tan') {
      return Math.tan(value)
    }
    if (name === 'sqrt') {
      if (value < 0) {
        throw new Error('domain')
      }
      return Math.sqrt(value)
    }
    throw new Error('unknown-func')
  }

  // 数字
  private parseNumber(): number {
    this.skipSpace()
    const start = this.pos
    let seenDot = false
    while (this.pos < this.src.length) {
      const ch = this.peek()
      if (this.isDigit(ch)) {
        this.pos++
      } else if (ch === '.' && !seenDot) {
        this.pos++
        seenDot = true
      } else {
        break
      }
    }
    return Number.parseFloat(this.src.substring(start, this.pos))
  }

  // 连续字母（函数名/pi/e）
  private parseName(): string {
    this.skipSpace()
    const start = this.pos
    while (this.pos < this.src.length && this.isLetter(this.peek())) {
      this.pos++
    }
    return this.src.substring(start, this.pos)
  }
}

// 书签/历史轻量匹配项
class LinkItem {
  title: string = ''
  url: string = ''

  constructor(title: string, url: string) {
    this.title = title
    this.url = url
  }
}

// 默认引擎快捷词表条目（负 id 内置，≥1 自定义主键）
class ShortcutPair {
  id: number = 0
  word: string = ''

  constructor(id: number, word: string) {
    this.id = id
    this.word = word
  }
}

// borderRadius 四角对象（arkts 要求显式类型）
class PanelCorners {
  topLeft: number = 0
  topRight: number = 0
  bottomLeft: number = 0
  bottomRight: number = 0
}

@ComponentV2
export struct SearchOverlay {
  @Event onClose: () => void = () => {}
  @Param initialText: string = ''
  // uiflags bit1：布局0/1 输入条贴顶、2/3 贴底
  @Param barAtTop: boolean = true
  // 工具栏当前背景色（theme-color 适配）；0/'' = 默认色。
  // 对应 uiflags bit2：非默认时图标/文字按背景亮度反色，
  // 输入条底色直接用该背景色。
  @Param toolbarBg: string = ''
  @Param nightActive: boolean = false
  @Param themeEpoch: number = 0
  // 输入命中内部命令协议（uia:// / via:// / v://）时交宿主分发，不当作搜索词或网址
  @Event onOpenCommand: (url: string) => void = (_url: string) => {}
  @Local inputText: string = ''
  @Local rows: SuggestRow[] = []
  @Local showExpandEditor: boolean = false
  @Local expandDraft: string = ''
  // 命中引擎快捷词的暂存引擎 id（0=无）；仅 ≠0 时 chip 显示且 commit 走该引擎
  @Local qualifiedEngineId: number = 0
  private settings: AppSettings = AppSettings.getInstance()
  private tabStore: TabStore = TabStore.getInstance()
  private db: BrowserDb = BrowserDb.getInstance()
  private textController: TextInputController = new TextInputController()
  // 清空按钮只清文本并重取建议、不清快捷词命中引擎 id；
  // ArkTS 的 onChange 无法区分「清空按钮」与「回删到空」，用该一次性旗标标记清空动作来源：
  // 置位后第一个空值 onChange 视为清空按钮路径（不复位 K0），随后立即失效
  private clearButtonArmed: boolean = false
  private engineDialogId: number = -1
  private timerId: number = -1
  private currentRequest: http.HttpRequest | null = null
  // LRU 建议缓存，键 "source:query"
  private cache: Map<string, string[]> = new Map()
  private bookmarks: LinkItem[] = []
  private histories: LinkItem[] = []
  // 主页收藏（搜索收藏表）
  private favorites: LinkItem[] = []
  private networkRows: SuggestRow[] = []
  private activeQuery: string = ''

  // 亮度 0.299R+0.587G+0.114B >= 192 判亮
  private static isLightColor(hex: string): boolean {
    const value = hex.replace('#', '')
    if (value.length < 6) {
      return false
    }
    const r = Number.parseInt(value.substring(value.length - 6, value.length - 4), 16)
    const g = Number.parseInt(value.substring(value.length - 4, value.length - 2), 16)
    const b = Number.parseInt(value.substring(value.length - 2), 16)
    return (r * 0.299 + g * 0.587 + b * 0.114) >= 192.0
  }

  // 自定义背景色时的前景色 —— 背景亮用 #232323，否则白；
  // 同时染四个图标与文字/chip 同色
  private fgOnCustomBg(): string {
    if (this.toolbarBg !== '' && SearchOverlay.isLightColor(this.toolbarBg)) {
      return '#232323'
    }
    return '#FFFFFF'
  }

  // 正常面板底色 —— 亮白/暗黑。
  // 自定义背景色时输入条底色直接用该背景色。
  private panelThemeColor(colorResource: Resource): ResourceColor {
    const epoch: number = this.themeEpoch
    if (epoch < 0) {
      return '#FFFFFF'
    }
    try {
      const context = this.getUIContext().getHostContext()
      if (context === undefined) {
        return colorResource
      }
      return context.resourceManager.getColorSync(colorResource.id)
    } catch (error) {
      return colorResource
    }
  }

  private panelBg(): ResourceColor {
    const epoch: number = this.themeEpoch
    if (epoch >= 0 && this.hasCustomBg()) {
      return this.toolbarBg
    }
    return this.panelThemeColor($r('app.color.url_input_panel_bg'))
  }

  // 自定义背景色时输入行整体反色 ——
  // 图标染 fgOnCustomBg、文字/输入框/chip 同色。
  // 无自定义背景时输入行走主题 attr：日 #de000000 / 夜 #beffffff。
  // chip 描边：日间 #DE000000、夜间 #BEFFFFFF，1dp 描边，近纯黑/近纯白。
  private chipBorderColor(): ResourceColor {
    const epoch: number = this.themeEpoch
    if (epoch < 0) {
      return '#DE000000'
    }
    return this.nightActive ? '#BEFFFFFF' : '#DE000000'
  }

  private inputFg(): ResourceColor {
    if (this.hasCustomBg()) {
      return this.fgOnCustomBg()
    }
    const epoch: number = this.themeEpoch
    return epoch >= 0 ? this.panelThemeColor($r('app.color.url_input_text')) : $r('app.color.url_input_text')
  }

  // 自定义背景色时四个输入行图标染前景色
  private inputIconFg(): ResourceColor {
    if (this.hasCustomBg()) {
      return this.fgOnCustomBg()
    }
    const epoch: number = this.themeEpoch
    return epoch >= 0 ? this.panelThemeColor($r('app.color.url_input_icon_tint')) : $r('app.color.url_input_icon_tint')
  }

  // 自定义背景态 = 非夜间且工具栏背景色非空。
  private hasCustomBg(): boolean {
    const epoch: number = this.themeEpoch
    return epoch >= 0 && !this.nightActive && this.toolbarBg !== ''
  }

  // 输入条底色 View 圆角；
  // 上侧圆角 = (贴顶 || 列表空) ? 18 : 0；下侧圆角 = (贴顶 && 列表非空) ? 0 : 18
  private barRadius(): PanelCorners {
    const radius = URL_PANEL_RADIUS
    const listEmpty = this.displayRows().length === 0
    const top = (this.barAtTop || listEmpty) ? radius : 0
    const bottom = (this.barAtTop && !listEmpty) ? 0 : radius
    const corners = new PanelCorners()
    corners.topLeft = top
    corners.topRight = top
    corners.bottomLeft = bottom
    corners.bottomRight = bottom
    return corners
  }

  // 建议列表圆角恒为远侧两角 18dp（贴顶圆下侧、贴底圆上侧）
  private listRadius(): PanelCorners {
    const radius = URL_PANEL_RADIUS
    const corners = new PanelCorners()
    if (this.barAtTop) {
      corners.topLeft = 0
      corners.topRight = 0
      corners.bottomLeft = radius
      corners.bottomRight = radius
    } else {
      corners.topLeft = radius
      corners.topRight = radius
      corners.bottomLeft = 0
      corners.bottomRight = 0
    }
    return corners
  }

  aboutToAppear(): void {
    // 每次打开面板快捷词命中引擎 id 复位 0、chip 隐藏；初始文本同样走资格判定
    this.qualifiedEngineId = 0
    this.inputText = this.initialText
    this.applyShortcutQualification(this.inputText)
    this.db.listBookmarks().then((items) => {
      const list: LinkItem[] = []
      for (const item of items) {
        list.push(new LinkItem(item.title, item.url))
      }
      this.bookmarks = list
    })
    this.db.listHistory().then((items) => {
      const list: LinkItem[] = []
      for (const item of items) {
        list.push(new LinkItem(item.title, item.url))
      }
      this.histories = list
    })
    this.db.listHomeFavs().then((items) => {
      const list: LinkItem[] = []
      for (const item of items) {
        list.push(new LinkItem(item.title, item.url))
      }
      this.favorites = list
    })
  }

  aboutToDisappear(): void {
    this.cancelPending()
    if (this.currentRequest !== null) {
      this.currentRequest.destroy()
      this.currentRequest = null
    }
  }

  build() {
    // 整屏压暗，三个独立兄弟视图——
    // 输入条底色 / 建议 RecyclerView / 输入行，全宽 edge-to-edge，
    // 贴顶（布局0/1）或贴底（布局2/3），绝不是包在一起的居中浮卡。
    // 这里只渲染「输入行 + 建议列表」两个兄弟视图；压暗层与贴顶/底定位由 Index.ets 承载。
    // 展开编辑器占满整个面板
    if (this.showExpandEditor) {
      this.ExpandEditor()
    } else {
      this.InputPanel()
    }
  }

  @Builder
  InputPanel() {
    // 贴顶时输入条在上、建议列表 BELOW；
    // 贴底时输入条在下、建议列表 ABOVE。两个视图各自独立底色，绝不合并成一张卡。
    // 动画：面板内部**没有任何** alpha/translate/scale 动效，
    // 整个搜索面板的进出场由外层容器承担 = 进场 alpha 0→1，240ms 线性，
    // 退场无视觉变化。
    // 故此处不再挂 dialogTransition（无 translate/scale/bounce），
    // alpha 淡入由 Index.ets 外层容器的 fadeInTransition()（240ms Linear）实现。
    Column() {
      if (this.barAtTop) {
        this.InputBar()
        this.SuggestionList()
      } else {
        this.SuggestionList()
        this.InputBar()
      }
    }
    .width('100%')
  }

  // 建议 RecyclerView：全宽 wrap 高、远离输入条一侧留 72dp、
  // 外侧两角 18dp 圆角、底色主题色、滚动条 3dp/#80808080。
  // 贴底时条目自下往上堆叠（reverseLayout/stackFromEnd）。
  @Builder
  SuggestionList() {
    Scroll() {
      Column() {
        ForEach(this.displayRows(), (row: SuggestRow, index: number) => {
          this.EntryRow(row, () => {
            this.commitRow(row)
          })
        }, (row: SuggestRow, index: number) => `${row.type}_${row.text}_${index}`)
      }
      .width('100%')
      .backgroundColor(this.panelThemeColor($r('app.color.url_input_panel_bg')))
      .borderRadius(this.listRadius())
      .clip(true)
    }
    .width('100%')
    // 列表为 wrap 高；上限取屏高扣除输入条与 72dp 留白
    .constraintSize({ maxHeight: this.maxListHeight() })
    .scrollBar(BarState.Auto)
    .scrollBarColor($r('app.color.url_input_scrollbar'))
    .scrollBarWidth(3)
    .align(this.barAtTop ? Alignment.Top : Alignment.Bottom)
    // 远离输入条一侧 72dp 留白
    .margin(this.barAtTop ? { bottom: URL_FAR_MARGIN } : { top: URL_FAR_MARGIN })
    .visibility(this.displayRows().length > 0 ? Visibility.Visible : Visibility.None)
  }

  // 列表无固定高度（wrap），但必须不越出屏幕：
  // 上限 = 屏高 - 输入条 48dp - 远侧留白 72dp
  private maxListHeight(): number {
    try {
      const d = display.getDefaultDisplaySync()
      const screen = d.height / d.densityPixels
      return screen - URL_BAR_HEIGHT - URL_FAR_MARGIN
    } catch (error) {
      return 600
    }
  }

  // 候选行在前，搜索历史(type32) 在后；
  // 贴底布局 reverseLayout 时整体倒序，保证贴近输入条的是第一条候选
  private displayRows(): SuggestRow[] {
    const list: SuggestRow[] = []
    for (const row of this.rows) {
      list.push(row)
    }
    if (this.inputText.length === 0 && (this.settings.searchSuggestion & 32) !== 0) {
      const history = this.settings.searchHistory
      for (let i = 0; i < history.length && i < SUGGEST_LIMIT; i++) {
        list.push(new SuggestRow(32, history[i]))
      }
    }
    if (this.barAtTop) {
      return list
    }
    const reversed: SuggestRow[] = []
    for (let i = list.length - 1; i >= 0; i--) {
      reversed.push(list[i])
    }
    return reversed
  }

  // 输入行：全宽 48dp，无行级 padding，
  // 子控件顺序 = 引擎 → 引擎名 chip → 输入框 → 清空 → 展开 → 前往
  @Builder
  InputBar() {
    Row() {
      // 1) 引擎选择：点弹引擎单选
      this.IconSlot($r('app.media.uia_ic_url_engine'), $r('app.string.search_engine'), () => {
        this.openEngineDialog()
      })
      // 2) 引擎名 chip：仅命中引擎快捷词时显示；
      // 16sp + 1dp 描边 + 4dp 圆角，空输入恒隐藏
      if (this.qualifiedEngineId !== 0) {
        Text(this.engineNameById(this.qualifiedEngineId))
          .fontSize(16)
          .fontColor(this.inputFg())
          .maxLines(1)
          .padding({ left: 6, right: 6, top: 2, bottom: 2 })
          .margin({ left: 4, right: 4 })
          .border({ width: 1, color: this.chipBorderColor() })
          .borderRadius(4)
      }
      // 3) 输入框：16sp、正文与 hint 同色 ?attr/ac、透明底、IME Go
      TextInput({ text: this.inputText, placeholder: $r('app.string.search'), controller: this.textController })
        .layoutWeight(1)
        .height(URL_BAR_HEIGHT)
        .fontSize(16)
        .backgroundColor(Color.Transparent)
        .fontColor(this.inputFg())
        .placeholderColor(this.inputFg())
        .enterKeyType(EnterKeyType.Go)
        .maxLength(Number.MAX_SAFE_INTEGER)
        .defaultFocus(true)
        .selectAll(true)
        .id('search_overlay_input')
        .onAppear(() => {
          this.getUIContext().getFocusController().requestFocus('search_overlay_input')
        })
        .onChange((value: string) => {
          this.inputText = value
          // 每次变更先做快捷词资格判定（命中则剥离前缀并重取建议）
          this.applyShortcutQualification(value)
        })
        .onSubmit((enterKey: EnterKeyType) => {
          this.commit(this.inputText)
        })
      // 4) 清空：空文本隐藏
      // 清空按钮**只**清文本并重取建议，
      // **不复位快捷词命中引擎 id**（引擎 chip 保持）。该 id 只在「回删到空」或
      // 「切换引擎」时复位。
      // 注意：不能走 applyShortcutQualification('')——那条路会清 K0。
      if (this.inputText.length > 0) {
        this.IconSlot($r('app.media.uia_ic_url_clear'), $r('app.string.url_input_clear_text'), () => {
          // 标记「本次置空来自清空按钮」，供 applyShortcutQualification 判定不清 K0。
          // 若 TextInput 的程序化置空不触发 onChange，旗标会在 300ms 后自动失效，
          // 不会污染之后的「回删到空」判定。
          this.clearButtonArmed = true
          this.inputText = ''
          this.rows = []
          this.fetchSuggestions('')
          setTimeout(() => {
            this.clearButtonArmed = false
          }, 300)
        })
      }
      // 5) 展开文本：全屏编辑器
      this.IconSlot($r('app.media.uia_ic_url_expand'), $r('app.string.url_input_expand_text'), () => {
        this.expandDraft = this.inputText
        this.showExpandEditor = true
      })
      // 6) 前往：返回图标旋转 180°（箭头朝右），与工具栏前进按钮同一画法
      this.IconSlot($r('app.media.uia_ic_back'), $r('app.string.search'), (): void => {
        this.commit(this.inputText)
      }, 180)
    }
    .width('100%')
    .height(URL_BAR_HEIGHT)
    .backgroundColor(this.panelBg())
    .borderRadius(this.barRadius())
    .clip(true)
  }

  // ImageView 48×48dp、padding 13dp（实图 22dp）、圆形按压背景；
  // 自定义背景色时染 fgOnCustomBg
  @Builder
  IconSlot(icon: Resource, desc: Resource, action: () => void, rotateDeg: number = 0) {
    Stack() {
      ViaIcon({ icon: icon, iconSize: URL_ICON_SIZE, iconColor: this.inputIconFg(),
        rotateDeg: rotateDeg })
    }
    .width(URL_BAR_HEIGHT)
    .height(URL_BAR_HEIGHT)
    .padding(URL_ICON_PADDING)
    .alignContent(Alignment.Center)
    .accessibilityText(desc)
    .borderRadius(URL_BAR_HEIGHT / 2)
    .stateStyles({
      pressed: { .backgroundColor($r('app.color.url_input_pressed')) },
      normal: { .backgroundColor(Color.Transparent) }
    })
    .onClick(() => {
      action()
    })
  }

  // 引擎单选弹窗
  private openEngineDialog(): void {
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.EngineDialog()
      },
      isModal: true,
      backgroundColor: Color.Transparent,
      autoCancel: true,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.engineDialogId = dialogId
    }).catch((error: BusinessError) => {
      console.error(`open engine dialog failed: ${error.message}`)
    })
  }

  private closeEngineDialog(): void {
    if (this.engineDialogId < 0) {
      return
    }
    this.getUIContext().getPromptAction().closeCustomDialog(this.engineDialogId)
    this.engineDialogId = -1
  }

  // 内置引擎按 locale 排序 + 自定义引擎
  private builtinEngines(): SearchEngineDef[] {
    const locale = i18n.System.getSystemLanguage()
    const isZh = locale.startsWith('zh')
    const isRu = locale.startsWith('ru')
    return getBuiltinEngines(isZh, isRu)
  }

  // 单选引擎窗与地址栏共用同一壳和条目几何。
  @Builder
  EngineDialog() {
    SearchEngineDialog({
      title: $r('app.string.search_engine'),
      items: this.allEngines(),
      selectedKey: this.settings.engineKey,
      onSelect: (key: string): void => {
        this.settings.setEngineKey(key)
        this.qualifiedEngineId = 0
        this.closeEngineDialog()
        this.fetchSuggestions(this.inputText)
      }
    })
  }

  private allEngines(): SearchEngineDef[] {
    const items: SearchEngineDef[] = []
    for (const engine of this.builtinEngines()) {
      items.push(engine)
    }
    for (let i = 0; i < this.settings.customEngines.length; i++) {
      const rec: CustomEngineRec = this.settings.customEngines[i]
      items.push(new SearchEngineDef(`custom:${rec.id}`, rec.name, rec.template, rec.id))
    }
    return items
  }

  // 建议行：水平行、48dp 图标槽(13dp padding)、双行 14sp/11sp、
  // 右侧 48dp 箭头按钮 点击填入输入框；行按压底 #30808080
  @Builder
  EntryRow(row: SuggestRow, action: () => void) {
    Row() {
      // 左图标：按类型 —— 收藏1/书签2/标签页4/历史8,32/其它
      Stack() {
        ViaIcon({ icon: this.suggestIcon(row.type), iconSize: URL_ICON_SIZE,
          iconColor: this.panelThemeColor($r('app.color.url_input_icon_tint')) })
      }
      .width(URL_BAR_HEIGHT)
      .height(URL_BAR_HEIGHT)
      .padding(URL_ICON_PADDING)
      .alignContent(Alignment.Center)
      .accessibilityText($r('app.string.url_input_suggestion'))
      Column() {
        Text(row.text)
          .fontSize(14)
          .fontColor(this.rowTextFg())
          .maxLines(1)
          .width('100%')
        if (row.sub !== '') {
          Text(row.sub)
            .fontSize(11)
            .fontColor(this.panelThemeColor($r('app.color.url_input_sub_text')))
            .maxLines(1)
            .width('100%')
        }
      }
      .alignItems(HorizontalAlign.Start)
      .layoutWeight(1)
      // 右箭头：填入文本，贴底布局时旋转 -90°
      Stack() {
        ViaIcon({ icon: $r('app.media.uia_ic_sug_fill'), iconSize: URL_ICON_SIZE,
          iconColor: this.panelThemeColor($r('app.color.url_input_icon_tint')) })
          .rotate({ angle: this.barAtTop ? 0 : -90 })
      }
      .width(URL_BAR_HEIGHT)
      .height(URL_BAR_HEIGHT)
      .padding(URL_ICON_PADDING)
      .alignContent(Alignment.Center)
      .accessibilityText($r('app.string.url_input_fill_text'))
      .borderRadius(URL_BAR_HEIGHT / 2)
      .stateStyles({
        pressed: { .backgroundColor($r('app.color.url_input_pressed')) },
        normal: { .backgroundColor(Color.Transparent) }
      })
      .onClick(() => {
        this.fillFromRow(row)
      })
    }
    .width('100%')
    .height(URL_ROW_HEIGHT)
    .padding({ top: 4, bottom: 4 })
    .stateStyles({
      pressed: { .backgroundColor($r('app.color.url_input_pressed')) },
      normal: { .backgroundColor(Color.Transparent) }
    })
    .onClick(() => {
      action()
    })
    // 长按 type32 搜索历史行 → 清除搜索历史确认弹窗
    .gesture(LongPressGesture({ repeat: false, duration: 400 }).onAction(() => {
      if (row.type === 32) {
        this.confirmClearHistory()
      }
    }))
  }

  // 建议行文字色（日 #de000000 / 夜 #beffffff），
  // 副文字（日 #8a000000 / 夜 #99ffffff）——均经主题资源自适应，非 fg 通用色
  private rowTextFg(): ResourceColor {
    const epoch: number = this.themeEpoch
    return epoch >= 0 ? this.panelThemeColor($r('app.color.url_input_text')) : $r('app.color.url_input_text')
  }

  private suggestIcon(type: number): Resource {
    if (type === 1) {
      return $r('app.media.uia_ic_sug_bt')
    }
    if (type === 2) {
      return $r('app.media.uia_ic_sug_b5')
    }
    if (type === 4) {
      return $r('app.media.uia_ic_sug_dw')
    }
    if (type === 8 || type === 32) {
      return $r('app.media.uia_ic_sug_c_')
    }
    return $r('app.media.uia_ic_sug_de')
  }

  // 把建议文本填入输入框并把光标移到末尾
  private fillFromRow(row: SuggestRow): void {
    const text = row.type === 2 ? row.text : (row.sub !== '' ? row.sub : row.text)
    this.inputText = text
    this.textController.caretPosition(text.length)
    this.fetchSuggestions(text)
  }

  // 确认弹窗
  private confirmClearHistory(): void {
    showViaConfirm(this.getUIContext(), {
      title: $r('app.string.clear_search_history'),
      message: $r('app.string.url_input_confirm_clear_history'),
      primaryButton: {
        value: $r('app.string.confirm'),
        action: () => {
          this.settings.clearSearchHistory()
          this.fetchSuggestions('')
        }
      },
      secondaryButton: {
        value: $r('app.string.cancel'),
        action: () => {}
      }
    })
  }

  // type4 切标签、type64 只回填输入、其余前往；
  // 前往目标优先取 url(sub)，为空则取标题(text)。
  private commitRow(row: SuggestRow): void {
    if (row.type === 64) {
      // 计算器结果：只填回输入框，不跳转
      this.fillFromRow(row)
      return
    }
    if (row.type === 4) {
      // 切换到该标签页
      if (row.tabIndex >= 0 && row.tabIndex < this.tabStore.tabs.length) {
        this.tabStore.switchTo(row.tabIndex)
        this.onClose()
      }
      return
    }
    this.commit(row.sub !== '' ? row.sub : row.text)
  }

  // 默认引擎快捷词表（id→词），locale 无关
  private static readonly DEFAULT_SHORTCUTS: ShortcutPair[] = [
    new ShortcutPair(-1, 'gg'), new ShortcutPair(-2, 'bd'), new ShortcutPair(-3, 'bn'),
    new ShortcutPair(-4, 'sm'), new ShortcutPair(-5, 'qh'), new ShortcutPair(-6, 'sg'),
    new ShortcutPair(-7, 'yd'), new ShortcutPair(-8, 'yh'), new ShortcutPair(-9, 'sp'),
    new ShortcutPair(-10, 'dd'), new ShortcutPair(-11, 'tt'), new ShortcutPair(-12, 'mt')
  ]

  // 默认表叠加用户 searchshortcuts JSON（{"<引擎id>":"<词>"}）
  private shortcutWordToEngine(): Map<string, number> {
    const map: Map<string, number> = new Map()
    for (const pair of SearchOverlay.DEFAULT_SHORTCUTS) {
      map.set(pair.word, pair.id)
    }
    const raw = this.settings.searchshortcuts
    if (raw !== '') {
      try {
        const obj = JSON.parse(raw) as Record<string, string>
        for (const key of Object.keys(obj)) {
          const id = Number(key)
          const word = String(obj[key]).trim().toLowerCase()
          if (!Number.isNaN(id) && word !== '') {
            map.set(word, id)
          }
        }
      } catch (error) {
      }
    }
    return map
  }

  // 引擎名（截 16）
  private engineNameById(id: number): string {
    const key = engineKeyFromId(id)
    if (key === null) {
      return ''
    }
    let name: string
    if (id >= 1) {
      const rec = this.settings.resolveCustomEngineKey(key)
      name = rec !== null ? rec.name : ''
    } else {
      name = findEngine(key).name
    }
    return name.length > 16 ? name.substring(0, 16) : name
  }

  // 命中引擎 id 非 0 且非空 → 按命中引擎搜索
  private buildSearchUrlForEngine(id: number, query: string): string {
    const key = engineKeyFromId(id)
    if (key === null) {
      return buildSearchUrl(this.settings.engineKey, this.settings.activeEngineTemplate(), query)
    }
    if (id >= 1) {
      const rec = this.settings.resolveCustomEngineKey(key)
      if (rec !== null) {
        return applyTemplate(rec.template, query)
      }
      return buildSearchUrl(this.settings.engineKey, this.settings.activeEngineTemplate(), query)
    }
    return applyTemplate(findEngine(key).template, query)
  }

  // 首词命中快捷词表 → 记下引擎 id、chip 显示、
  // 剥离快捷词前缀（首空格位之后 trim）并重取建议；已命中不重复判定。
  // 空文本分支对应两条**互不相同**的路径：
  //   · 回删到空：复位命中引擎 id、chip 隐藏
  //   · 清空按钮：只清文本并重取建议，**不清命中引擎 id**
  // ArkTS 的 TextInput 无法在 onChange 里区分这两者（都得到 value===''），
  // 故用 clearButtonArmed 一次性旗标把「点清空按钮引起的这一次置空」排除在外；
  // 切换引擎时另行复位命中引擎 id。
  private applyShortcutQualification(value: string): void {
    if (value === '') {
      // 清空按钮路径：保留命中引擎 id，仅重取建议；旗标只消费一次
      if (this.clearButtonArmed) {
        this.clearButtonArmed = false
        this.fetchSuggestions('')
        return
      }
      // 回删到空：复位命中引擎 id、chip 隐藏
      this.qualifiedEngineId = 0
      this.fetchSuggestions('')
      return
    }
    // 出现任何非空内容即撤销清空标记，避免旗标滞留影响之后的回删判定
    this.clearButtonArmed = false
    if (this.qualifiedEngineId !== 0) {
      this.fetchSuggestions(value)
      return
    }
    const iE = value.search(/\s/)
    if (iE <= 0) {
      this.fetchSuggestions(value)
      return
    }
    const token = value.substring(0, iE).trim().toLowerCase()
    const id = this.shortcutWordToEngine().get(token)
    if (id === undefined) {
      this.fetchSuggestions(value)
      return
    }
    const remaining = value.substring(iE).trim()
    this.qualifiedEngineId = id
    // 数据绑定改写输入框（等价程序化 setText），命中引擎 id 已置位 → 后续判定早退
    this.inputText = remaining
    this.textController.caretPosition(remaining.length)
    this.fetchSuggestions(remaining)
  }

  private commit(text: string): void {
    const input = text.trim()
    if (input === '') {
      return
    }
    // 内部命令协议先于网址/搜索判定分发（否则 via://skins 会被当搜索词）
    if (parseUiaDeepLink(input) !== null) {
      this.onOpenCommand(input)
      this.onClose()
      return
    }
    let target: string
    if (isUrlLike(input)) {
      target = normalizeUrl(input)
    } else {
      this.settings.addSearchHistory(input)
      if (this.qualifiedEngineId !== 0) {
        target = this.buildSearchUrlForEngine(this.qualifiedEngineId, input)
      } else {
        target = buildSearchUrl(this.settings.engineKey, this.settings.activeEngineTemplate(), input)
      }
    }
    this.tabStore.navigate(target)
    this.onClose()
  }

  // 全屏「展开文本」编辑器（多行输入 + 收起/前往两个按钮）
  @Builder
  ExpandEditor() {
    Column() {
      Scroll() {
        TextArea({ text: this.expandDraft, placeholder: $r('app.string.search') })
          .width('100%')
          .constraintSize({ minHeight: 160 })
          .backgroundColor(Color.Transparent)
          .fontColor($r('app.color.fg'))
          .placeholderColor($r('app.color.fg'))
          .fontSize(16)
          .padding(16)
          .onChange((value: string) => {
            this.expandDraft = value
          })
      }
      .width('100%')
      .layoutWeight(1)
      Row() {
        // 收起（w0.d3：drawable A/ic_collapse_text）
        this.IconSlot($r('app.media.uia_ic_url_collapse'), $r('app.string.url_input_collapse_text'), () => {
          this.applyExpandDraft(false)
        })
        Blank()
        // 前往（w0.c3：drawable j0 = a3，b2 旋转 180°，箭头朝右；同工具栏前进画法）
        this.IconSlot($r('app.media.uia_ic_back'), $r('app.string.search'), (): void => {
          this.applyExpandDraft(true)
        }, 180)
      }
      .width('100%')
      .height(URL_BAR_HEIGHT)
      .backgroundColor(this.panelThemeColor($r('app.color.url_input_panel_bg')))
    }
    .width('100%')
    .height('100%')
    .backgroundColor(this.panelThemeColor($r('app.color.url_input_panel_bg')))
  }

  private applyExpandDraft(go: boolean): void {
    this.inputText = this.expandDraft
    this.textController.caretPosition(this.expandDraft.length)
    this.fetchSuggestions(this.expandDraft)
    this.showExpandEditor = false
    if (go) {
      this.commit(this.expandDraft)
    }
  }

  private cancelPending(): void {
    if (this.timerId !== -1) {
      clearTimeout(this.timerId)
      this.timerId = -1
    }
  }

  private cacheGet(key: string): string[] | null {
    const value = this.cache.get(key)
    if (value === undefined) {
      return null
    }
    // LRU 触达前置
    this.cache.delete(key)
    this.cache.set(key, value)
    return value
  }

  private cachePut(key: string, value: string[]): void {
    this.cache.set(key, value)
    if (this.cache.size > SUGGEST_CACHE_SIZE) {
      for (const oldest of this.cache.keys()) {
        this.cache.delete(oldest)
        break
      }
    }
  }

  private suggestSourceKey(): string {
    // 引擎 → 建议源（google/bing/so360/baidu），其余引擎无建议接口
    const key = this.settings.engineKey
    if (key.startsWith('custom')) {
      return ''
    }
    const source = findSuggestSource(key)
    return source !== null ? key : ''
  }

  // 候选（URL/标签页/书签/历史/计算器）先发，网络建议后发追加
  private fetchSuggestions(query: string): void {
    this.cancelPending()
    const text = query.trim()
    this.activeQuery = text
    this.networkRows = []
    if (text === '') {
      this.rows = []
      return
    }
    this.rows = this.buildLocalRows(text)
    this.maybeFetchNetwork(text)
  }

  private buildLocalRows(query: string): SuggestRow[] {
    // 计算器命中 → 单行结果（type 64），取代其他建议
    const calc = Calculator.evaluate(query)
    if (calc !== null) {
      return [new SuggestRow(64, calc, query)]
    }
    const rows: SuggestRow[] = []
    const lower = query.toLowerCase()
    // URL 候选行（type 0 → 走网络建议/直接前往）
    if (isUrlLike(query)) {
      rows.push(new SuggestRow(0, query, normalizeUrl(query)))
    }
    // 位表 收藏1/书签2/标签页4/历史8，行序 = 标签页(4)→收藏(1)→书签(2)→历史(8)，
    // 各源 limit 5，按 url 去重；bit16 走网络建议；bit32 搜索历史仅在空输入时展示
    const flags = this.settings.searchSuggestion
    const seen = new Set<string>()
    const pushCandidate = (title: string, url: string, type: number): void => {
      if (seen.has(url)) {
        return
      }
      seen.add(url)
      rows.push(new SuggestRow(type, title !== '' ? title : url, url))
    }
    let count = 0
    if ((flags & 4) !== 0) {
      for (let i = 0; i < this.tabStore.tabs.length && count < SUGGEST_LIMIT; i++) {
        const tab = this.tabStore.tabs[i]
        if (tab.url.toLowerCase().indexOf(lower) >= 0 || tab.title.toLowerCase().indexOf(lower) >= 0) {
          pushCandidate(tab.title !== '' ? tab.title : tab.url, tab.url, 4)
          count++
        }
      }
    }
    if ((flags & 1) !== 0) {
      for (const item of this.favorites) {
        if (count >= SUGGEST_LIMIT) {
          break
        }
        if (item.title.toLowerCase().indexOf(lower) >= 0 || item.url.toLowerCase().indexOf(lower) >= 0) {
          pushCandidate(item.title, item.url, 1)
          count++
        }
      }
    }
    if ((flags & 2) !== 0) {
      for (const item of this.bookmarks) {
        if (count >= SUGGEST_LIMIT) {
          break
        }
        if (item.title.toLowerCase().indexOf(lower) >= 0 || item.url.toLowerCase().indexOf(lower) >= 0) {
          pushCandidate(item.title, item.url, 2)
          count++
        }
      }
    }
    if ((flags & 8) !== 0) {
      for (const item of this.histories) {
        if (count >= SUGGEST_LIMIT) {
          break
        }
        if (item.title.toLowerCase().indexOf(lower) >= 0 || item.url.toLowerCase().indexOf(lower) >= 0) {
          pushCandidate(item.title, item.url, 8)
          count++
        }
      }
    }
    return rows
  }

  // (flags & 16) 且输入 ≤ 200 才请求网络建议
  private maybeFetchNetwork(query: string): void {
    if (!this.settings.isNetworkSuggestOn() || query.length > SUGGEST_MAX_INPUT) {
      return
    }
    const sourceKey = this.suggestSourceKey()
    if (sourceKey === '') {
      return
    }
    const cached = this.cacheGet(`${sourceKey}:${query}`)
    if (cached !== null) {
      this.applyNetworkRows(query, cached)
      return
    }
    this.timerId = setTimeout(() => {
      this.requestSuggestions(sourceKey, query)
    }, 200)
  }

  private applyNetworkRows(query: string, words: string[]): void {
    const rows: SuggestRow[] = []
    for (let i = 0; i < words.length && i < SUGGEST_LIMIT; i++) {
      rows.push(new SuggestRow(16, words[i]))
    }
    this.networkRows = rows
    // 网络建议到达后追加到候选之后（第二次发射）
    if (this.activeQuery === query) {
      this.rows = this.buildLocalRows(query).concat(rows)
    }
  }

  private requestSuggestions(sourceKey: string, query: string): void {
    if (this.currentRequest !== null) {
      this.currentRequest.destroy()
      this.currentRequest = null
    }
    const locale = i18n.System.getSystemLanguage()
    const parts = locale.split('-')
    const language = parts.length > 0 ? parts[0] : 'zh'
    const region = parts.length > 1 ? parts[1] : ''
    const url = buildSuggestUrl(sourceKey, query, language, region)
    if (url === null) {
      return
    }
    const request: http.HttpRequest = http.createHttp()
    this.currentRequest = request
    request.request(url, {
      method: http.RequestMethod.GET,
      connectTimeout: SUGGEST_TIMEOUT,
      readTimeout: SUGGEST_TIMEOUT,
      usingCache: false,
      expectDataType: http.HttpDataType.ARRAY_BUFFER,
      header: { 'User-Agent': SUGGEST_UA }
    }).then((response: http.HttpResponse) => {
      if (this.currentRequest !== request) {
        return
      }
      this.currentRequest = null
      const words = this.parseSuggestions(sourceKey, response, query)
      this.cachePut(`${sourceKey}:${query}`, words)
      this.applyNetworkRows(query, words)
      request.destroy()
    }).catch((error: BusinessError) => {
      if (this.currentRequest === request) {
        this.currentRequest = null
      }
      request.destroy()
    })
  }

  private parseSuggestions(sourceKey: string, response: http.HttpResponse, query: string): string[] {
    if (sourceKey === 'baidu') {
      // GB2312 + suggestion({...}) 前缀 + 实体反转义（仅百度）
      return this.parseBaidu(response)
    }
    if (sourceKey === 'bing') {
      return this.parseBing(response)
    }
    if (sourceKey === 'so360') {
      return this.parse360(response)
    }
    return this.parseGoogle(response)
  }

  // Google：XML <suggestion data="..."/>
  private parseGoogle(response: http.HttpResponse): string[] {
    const raw = response.result
    if (typeof raw !== 'string') {
      return []
    }
    const body: string = raw
    const list: string[] = []
    const regex = /<suggestion data="([^"]*)"/g
    let match = regex.exec(body)
    while (match !== null && list.length < SUGGEST_LIMIT) {
      // 反转义 HTML 实体
      list.push(unescapeEntities(match[1]))
      match = regex.exec(body)
    }
    return list
  }

  // 百度：GB2312 JSONP suggestion({"s":[...]})
  private parseBaidu(response: http.HttpResponse): string[] {
    const raw = response.result
    let body: string
    if (typeof raw === 'string') {
      body = raw
    } else if (raw instanceof ArrayBuffer) {
      try {
        const decoder = util.TextDecoder.create('gb2312')
        body = decoder.decodeToString(new Uint8Array(raw))
      } catch (error) {
        return []
      }
    } else {
      return []
    }
    // startsWith("suggestion({")，substring(11, lastIndexOf(')'))，取 "s" 数组
    if (body.length < 15 || !body.startsWith('suggestion({')) {
      return []
    }
    const end = body.lastIndexOf(')')
    const jsonText = body.substring(11, end > 0 ? end : body.length)
    try {
      const json = JSON.parse(jsonText) as Record<string, Object>
      const words = json['s'] as Object[]
      const list: string[] = []
      if (words instanceof Array) {
        for (const word of words) {
          if (typeof word === 'string' && list.length < SUGGEST_LIMIT) {
            // 实体反转义（仅百度做此处理）
            list.push(unescapeEntities(word as string))
          }
        }
      }
      return list
    } catch (error) {
      return []
    }
  }

  // 必应：JSON {"AS":{"Results":[{"Suggests":[{"Txt":"..."}]}]}}
  private parseBing(response: http.HttpResponse): string[] {
    const raw = response.result
    if (typeof raw !== 'string') {
      return []
    }
    const body: string = raw
    if (body.length < 20) {
      return []
    }
    const suggestsIndex = body.indexOf(',"Suggests":[')
    if (suggestsIndex < 0) {
      return []
    }
    const end = body.indexOf(']}]}}', suggestsIndex + 13)
    if (end <= suggestsIndex + 13) {
      return []
    }
    try {
      const json = JSON.parse(body.substring(suggestsIndex + 12, end + 1)) as Object[]
      const list: string[] = []
      for (const item of json) {
        const txt = (item as Record<string, Object>)['Txt']
        if (typeof txt === 'string' && txt !== '' && list.length < SUGGEST_LIMIT) {
          list.push(txt)
        }
      }
      return list
    } catch (error) {
      return []
    }
  }

  // 360：JSON {"result":[{"word":"..."}]}
  private parse360(response: http.HttpResponse): string[] {
    const raw = response.result
    if (typeof raw !== 'string') {
      return []
    }
    const body: string = raw
    if (body.length < 10) {
      return []
    }
    try {
      const json = JSON.parse(body) as Record<string, Object>
      const words = json['result'] as Object[]
      const list: string[] = []
      if (words instanceof Array) {
        for (const word of words) {
          if (list.length >= SUGGEST_LIMIT) {
            break
          }
          const text = (word as Record<string, Object>)['word']
          if (typeof text === 'string' && text !== '') {
            list.push(text)
          }
        }
      }
      return list
    } catch (error) {
      return []
    }
  }
}

// HTML 实体反转义（含数字实体）
function unescapeEntities(text: string): string {
  return text
    .replace(/&amp;/g, '&')
    .replace(/&lt;/g, '<')
    .replace(/&gt;/g, '>')
    .replace(/&quot;/g, '"')
    .replace(/&apos;/g, "'")
    .replace(/&#39;/g, "'")
    .replace(/&#(\d+);/g, (match: string, code: string): string => {
      return String.fromCharCode(Number(code))
    })
}
