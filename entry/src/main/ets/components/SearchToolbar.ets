import { TabItem } from '../common/Types'
import { showViaConfirm } from './ViaConfirmDialog'
import { TabStore } from '../common/TabStore'
import { AppSettings } from '../common/Settings'
import {
  SearchEngineDef, getSearchToolbarEngines, applyTemplate, matchSearchWord, isUrlLike, hostOf
} from '../common/SearchEngines'
import { pasteboard } from '@kit.BasicServicesKit'
import { i18n } from '@kit.LocalizationKit'
import { common } from '@kit.AbilityKit'
import { chromeTextColor, resolveColorHex, toolbarBackgroundColor } from '../common/ChromeColors'
import { ACCELERATE_DECELERATE_CURVE } from '../common/Transitions'

// 地址栏下方搜索工具栏，高 40dp 的横向列表；chips 与尾部「+」钮同列表滚动。
// 间距装饰：所有 item 上下 6dp、左右 4dp，
// List 水平 padding 12dp → 首内容距边 16dp、间隔 8dp。
// chip：高 28dp、圆角 18dp、描边 1dp（默认 #30808080、选中 accent、
// 按压透明+填充 #30808080）、文字 12sp、单行省略 maxWidth 96dp、水平 padding 12dp、
// 无字重强调；文字色亮 #232323、夜 #9F9F9F，选中 accent。
// footer：48dp 宽、图标 24dp（tint 随工具栏背景亮度取色：
// 亮 #DE000000、夜 #BEFFFFFF、暗背景白）、
// 背景 ripple（mask 圆角 18dp、#30808080、300ms 淡出）、内容描述「搜索设置」，
// 点击打开搜索设置页。
// 选中态：在可见引擎列表上取首个非空词命中者，切换 URL 时滚动到选中项。
// 点击：已选中不响应；取当前页搜索词，按目标模板重建 URL；
// URL 校验失败弹「无效链接」对话框（内容为新 URL，复制/取消）；合法则加载。
// 显隐：设置开启 && 非无痕 && 非主页等内部页 && 有命中引擎。
// 跳过项（工程无对应子系统）：回退栈复用、统计、输入历史、桌面模式分支（一律移动模板）。
@ComponentV2
export struct SearchToolbar {
  @Param tab: TabItem = new TabItem(0, false)
  @Event onOpenSettings: () => void = () => {}
  // chip 按压态（StateListDrawable pressed 项：填充 #30808080、描边透明，覆盖选中描边）
  @Local pressedKey: string = ''
  // footer 按压态（ripple：按压 #30808080，松手 300ms 淡出）
  @Local footerPressed: boolean = false

  // footer 图标 tint 随工具栏背景亮度取色——
  // 夜间 a2 #beffffff、亮背景 a1 #de000000、暗背景白色（与顶栏 chromeTextColor 同口径）。
  @Computed
  get footerIconTint(): string {
    const epoch: number = this.settings.colorEpoch
    if (epoch < 0) {
      return '#FFFFFF'
    }
    const ctx = this.getUIContext().getHostContext() as common.UIAbilityContext
    const bgHex = resolveColorHex(toolbarBackgroundColor(this.tab, this.settings), ctx)
    return chromeTextColor(bgHex, this.settings.isNightActive()) as string
  }

  // fillColor 只对 SVG 生效，本图标是位图（调色板黑+α 通道承载形状），用 colorFilter
  // 直接把 RGB 置为目标色、α 按目标 alpha 缩放源 α（保留 tRNS 抗锯齿边缘）。
  private tintFilter(hex: string): number[] {
    let v = hex.replace('#', '')
    if (v.length === 3) {
      v = `${v[0]}${v[0]}${v[1]}${v[1]}${v[2]}${v[2]}`
    }
    if (v.length === 6) {
      v = `ff${v}`
    }
    const a = parseInt(v.substring(0, 2), 16) / 255
    const r = parseInt(v.substring(2, 4), 16) / 255
    const g = parseInt(v.substring(4, 6), 16) / 255
    const b = parseInt(v.substring(6, 8), 16) / 255
    return [0, 0, 0, 0, r, 0, 0, 0, 0, g, 0, 0, 0, 0, b, 0, 0, 0, a, 0]
  }

  private settings: AppSettings = AppSettings.getInstance()
  private tabStore: TabStore = TabStore.getInstance()
  private scroller: Scroller = new Scroller()

  private allEngines(): SearchEngineDef[] {
    const locale = i18n.System.getSystemLanguage()
    const isChina = i18n.System.getSystemRegion().toUpperCase() === 'CN'
    const engines = getSearchToolbarEngines(isChina, locale.startsWith('ru'), this.settings.siteDesktopEnabled(hostOf(this.tab.url)))
    const all: SearchEngineDef[] = []
    for (let i = 0; i < engines.length; i++) {
      all.push(engines[i])
    }
    for (let i = 0; i < this.settings.customEngines.length; i++) {
      const entry = this.settings.customEngines[i]
      all.push(new SearchEngineDef(`custom:${entry.id}`, entry.name, entry.template, entry.id))
    }
    return all
  }

  // searchToolbarOrder（int id 逗号串）登记过的按登记序，未登记的按原相对序排后
  private enginesInOrder(): SearchEngineDef[] {
    const all = this.allEngines()
    const order = this.settings.searchToolbarOrder
    const rank = (engine: SearchEngineDef): number => {
      const idx = order.indexOf(String(engine.id))
      return idx >= 0 ? idx : Number.MAX_SAFE_INTEGER
    }
    all.sort((a: SearchEngineDef, b: SearchEngineDef): number => rank(a) - rank(b))
    return all
  }

  // 禁用表(searchToolbarDisabled，int id 逗号串)内引擎不显示，但当前搜索引擎始终保留
  @Computed
  get visibleEngines(): SearchEngineDef[] {
    const disabled = this.settings.searchToolbarDisabled.split(',')
    const defKey = this.settings.engineKey
    const result: SearchEngineDef[] = []
    const ordered = this.enginesInOrder()
    for (let i = 0; i < ordered.length; i++) {
      const engine = ordered[i]
      if (engine.key === defKey || disabled.indexOf(String(engine.id)) < 0) {
        result.push(engine)
      }
    }
    return result
  }

  // 原版按可见引擎顺序逐个使用该引擎的 URL 模板匹配，首个非空搜索词为当前引擎。
  private matchedEngineIndex(url: string): number {
    const engines = this.visibleEngines
    for (let i = 0; i < engines.length; i++) {
      const word = matchSearchWord(url, engines[i].template)
      if (word !== null && word !== '') {
        return i
      }
    }
    return -1
  }

  // 当前页命中的引擎索引；无命中返回 -1
  @Computed
  get matchIdx(): number {
    const url = this.tab.url
    if (url === '' || url === 'about:blank') {
      return -1
    }
    return this.matchedEngineIndex(url)
  }

  // 当前页搜索词按已命中的引擎模板提取
  @Computed
  get matchWord(): string {
    const url = this.tab.url
    const index = this.matchIdx
    if (url === '' || index < 0) {
      return ''
    }
    const word = matchSearchWord(url, this.visibleEngines[index].template)
    return word !== null ? word : ''
  }

  // 设置开启 && 非无痕 && 非主页 && 有命中引擎
  @Computed
  get visibleToolbar(): boolean {
    return this.settings.searchToolbarEnabled && !this.tab.incognito &&
      !this.tab.isHomePage() && this.matchIdx >= 0
  }

  // URL 变化时滚动到选中引擎
  @Monitor('tab.url')
  onTabUrlChange(): void {
    this.scrollToSelected()
  }

  aboutToAppear(): void {
    this.scrollToSelected()
  }

  private scrollToSelected(): void {
    if (this.matchIdx >= 0) {
      this.scroller.scrollToIndex(this.matchIdx, false, ScrollAlign.CENTER)
    }
  }

  build() {
    if (this.visibleToolbar) {
      List({ scroller: this.scroller }) {
        ForEach(this.visibleEngines, (engine: SearchEngineDef, index: number) => {
          ListItem() {
            Text(engine.name)
              .fontSize(12)
              .fontColor(index === this.matchIdx ? $r('app.color.accent') : $r('app.color.search_toolbar_text'))
              .maxLines(1)
              .textOverflow({ overflow: TextOverflow.Ellipsis })
              .constraintSize({ maxWidth: 96 })
              .textAlign(TextAlign.Center)
              .height(28)
              .padding({ left: 12, right: 12 })
              .borderRadius(18)
              .border({
                width: 1,
                color: this.pressedKey === engine.key ? Color.Transparent :
                  (index === this.matchIdx ? $r('app.color.accent') : '#30808080')
              })
              .backgroundColor(this.pressedKey === engine.key ? '#30808080' : Color.Transparent)
              .margin({ left: 4, right: 4, top: 6, bottom: 6 })
              .onClick(() => {
                this.selectEngine(index)
              })
              .onTouch((event: TouchEvent) => {
                if (event.type === TouchType.Down) {
                  this.pressedKey = engine.key
                } else if (event.type === TouchType.Up || event.type === TouchType.Cancel) {
                  this.pressedKey = ''
                }
              })
          }
        }, (engine: SearchEngineDef) => engine.key)

        // 尾部「+」钮（48dp 宽、按压 #30808080 圆角 18dp 300ms 淡出）
        ListItem() {
          Row() {
            Image($r('app.media.uia_search_toolbar_add'))
              .width(24)
              .height(24)
              .colorFilter(this.tintFilter(this.footerIconTint))
          }
          .width(48)
          .height(28)
          .justifyContent(FlexAlign.Center)
          .borderRadius(18)
          .backgroundColor(this.footerPressed ? '#30808080' : Color.Transparent)
          .margin({ left: 4, right: 4, top: 6, bottom: 6 })
          .onClick(() => {
            this.onOpenSettings()
          })
          .onTouch((event: TouchEvent) => {
            if (event.type === TouchType.Down) {
              this.footerPressed = true
            } else if (event.type === TouchType.Up || event.type === TouchType.Cancel) {
              // ripple：exitFadeDuration=300ms。
              // framework RippleForeground 的退出淡出用 ObjectAnimator 未 setInterpolator
              // → 默认 AccelerateDecelerateInterpolator，故显式补 curve。
              this.getUIContext().animateTo({ duration: 300, curve: ACCELERATE_DECELERATE_CURVE }, (): void => {
                this.footerPressed = false
              })
            }
          })
        }
      }
      .listDirection(Axis.Horizontal)
      .scrollBar(BarState.Off)
      .edgeEffect(EdgeEffect.None)
      .width('100%')
      .height(40)
      .padding({ left: 12, right: 12 })
    }
  }

  // 已选中引擎不响应；用当前页搜索词在目标引擎上重建 URL 加载；
  // 重建结果为空或 URL 校验失败不加载，校验失败弹「无效链接」对话框
  private selectEngine(index: number): void {
    if (index === this.matchIdx) {
      return
    }
    const word = this.matchWord
    if (word === '') {
      return
    }
    const target = applyTemplate(this.visibleEngines[index].template, word)
    if (target === '') {
      return
    }
    if (!isUrlLike(target)) {
      this.showInvalidUrl(target)
      return
    }
    this.tabStore.navigate(target)
  }

  // 标题「无效链接」、内容新 URL、复制/取消
  private showInvalidUrl(url: string): void {
    showViaConfirm(this.getUIContext(), {
      title: $r('app.string.invalid_url'),
      message: url,
      primaryButton: {
        value: $r('app.string.cancel'),
        action: (): void => {}
      },
      secondaryButton: {
        value: $r('app.string.copy'),
        action: (): void => {
          const data = pasteboard.createData(pasteboard.MIMETYPE_TEXT_PLAIN, url)
          pasteboard.getSystemPasteboard().setData(data).catch(() => {})
        }
      }
    })
  }
}
