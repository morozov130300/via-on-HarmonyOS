import { consumeSearchTarget, SearchTargetHost } from '../common/SettingsSearchLocator'
import { i18n } from '@kit.LocalizationKit'
import { BusinessError } from '@kit.BasicServicesKit'
import { AppSettings } from '../common/Settings'
import { SEARCH_ENGINES, SearchEngineDef, getBuiltinEngines } from '../common/SearchEngines'
import { SearchEngineDialog } from '../components/SearchEngineDialog'
import { dialogTransition } from '../common/Transitions'
import { SettingNavRow } from '../components/SettingRows'
import { AppBar, AppBarSpacer } from '../components/AppBar'
import { computeDialogWidthVp } from '../components/UiaDialogCard'
import { UiaDialogButton } from '../components/UiaDialogButton'
import { buildNavSlide } from './PageTransitions'
import { SettingsEdgeBackTracker } from '../common/SettingsEdgeBack'
import { VIEW_DRAG_CURVE } from '../common/SwipeBackGesture'

class SuggestItem {
  label: string = ''
  bit: number = 0

  constructor(label: string, bit: number) {
    this.label = label
    this.bit = bit
  }
}

// 原版 hb/b6：搜索设置页（搜索引擎 / 搜索建议多选 / 搜索工具栏）
// 搜索工具栏已完整移植：SearchToolbar.ets + SettingsSearchToolbarPage.ets，路由 settingsSearchToolbar
@ComponentV2
export struct SettingsSearchPage {
  private settings: AppSettings = AppSettings.getInstance()
  private navPathStack: NavPathStack = new NavPathStack()
  private settingsEdgeBackTracker: SettingsEdgeBackTracker = new SettingsEdgeBackTracker()
  // g6/i.java:67 的 anim/f..i 左右推入转场：本页横向偏移由转场 delegate 驱动
  @Local slideOffset: string = '0'

  // 原版 hb/b6.n3：多选项按序 [收藏, 书签, 标签页, 历史, 搜索引擎, 搜索历史]，位 = 1<<下标
  // 搜索建议源位表（la/a.a + ka/g.l）：收藏1/书签2/标签页4/历史8/搜索引擎16/搜索历史32
  private static readonly SUGGEST_ITEMS: SuggestItem[] = [
    new SuggestItem('收藏', 1),
    new SuggestItem('书签', 2),
    new SuggestItem('标签页', 4),
    new SuggestItem('历史', 8),
    new SuggestItem('搜索引擎', 16),
    new SuggestItem('搜索历史', 32)
  ]

  private bindAppBar(): void {
    AppBar.show({
      title: $r('app.string.search_settings'),
      onBack: () => {
        this.navPathStack.pop()
      }
    }, this)
  }

  private scroller: Scroller = new Scroller()
  // 搜索定位高亮（页级 overlay，SettingsSearchLocator 触发）
  @Local hlX: number = 0
  @Local hlY: number = 0
  @Local hlW: number = 0
  @Local hlH: number = 0
  @Local hlAlpha: number = 0

  // 原版 ValueAnimator：alpha 85→25→85→0 共 1800ms，四段各 450ms
  showHighlight(x: number, y: number, w: number, h: number): void {
    this.hlX = x
    this.hlY = y
    this.hlW = w
    this.hlH = h
    this.hlAlpha = 0.333
    this.getUIContext().animateTo({ duration: 450, curve: Curve.Linear }, () => {
      this.hlAlpha = 0.098
    })
    setTimeout(() => {
      this.getUIContext().animateTo({ duration: 450, curve: Curve.Linear }, () => {
        this.hlAlpha = 0.333
      })
    }, 450)
    setTimeout(() => {
      this.getUIContext().animateTo({ duration: 450, curve: Curve.Linear }, () => {
        this.hlAlpha = 0
      })
    }, 900)
    setTimeout(() => {
      this.hlAlpha = 0
      this.hlH = 0
    }, 1800)
  }

  // 原版 ItemDecoration 高亮：18dp 圆角矩形，颜色随主题亮暗（base/dark 双色资源）
  @Builder
  HlBox() {
    if (this.hlH > 0) {
      Rect()
        .width(this.hlW)
        .height(this.hlH)
        .radius(18)
        .fill($r('app.color.search_highlight'))
        .opacity(this.hlAlpha)
        .position({ x: this.hlX, y: this.hlY })
    }
  }

  private consumeTarget(params: string): void {
    const host = new SearchTargetHost(this.scroller, (x: number, y: number, w: number, h: number): void => {
      this.showHighlight(x, y, w, h)
    })
    consumeSearchTarget(this.getUIContext(), params, host)
  }

  build() {
    NavDestination() {
      Column() {
        AppBarSpacer()
        Scroll(this.scroller) {
          Column() {
            SettingNavRow({
              rowLabel: $r('app.string.search_engine'), searchId: 'ssi_b6_1',
              rowValue: this.engineLabel(),
              onTapRow: () => {
                this.pickEngine()
              }
            })
            SettingNavRow({
              rowLabel: $r('app.string.search_suggestion'), searchId: 'ssi_b6_2',
              rowValue: this.suggestValue(),
              onTapRow: () => {
                this.openSuggestDialog()
              }
            })
            // 原版 hb/b6.k3 第三项（id3）：搜索工具栏，值 = 已启用/已禁用（w9.a.r）
            SettingNavRow({
              rowLabel: $r('app.string.orig_t9'), searchId: 'ssi_b6_3',
              rowValue: this.settings.searchToolbarEnabled ? $r('app.string.script_enabled') : $r('app.string.orig_gf'),
              onTapRow: () => {
                this.navPathStack.pushPathByName('settingsSearchToolbar', '', true)
              }
            })
          }
          .width('100%')
          .padding({ bottom: 20 })
        }
        .width('100%')
        .layoutWeight(1)
        .align(Alignment.Top)
.id('searchScroll')
      }
      .width('100%')
      .height('100%')
    }
    .backgroundColor(AppSettings.getInstance().isShowSettingsBackground()
      ? Color.Transparent : $r('app.color.page_bg'))
    .hideTitleBar(true)
    .gesture(PanGesture({ fingers: 1, direction: PanDirection.Horizontal, distance: 44 })
      .onActionStart((event: GestureEvent): void => {
        this.settingsEdgeBackTracker.onPanStart(event)
      })
      .onActionUpdate((event: GestureEvent): void => {
        const progress: number = this.settingsEdgeBackTracker.onPanUpdate(event)
        if (progress >= 0) {
          this.slideOffset = `${progress * this.settingsEdgeBackTracker.width()}`
        }
      })
      .onActionEnd((event: GestureEvent): void => {
        const commit: boolean = this.settingsEdgeBackTracker.onPanEnd(event)
        if (commit) {
          this.navPathStack.pop()
          return
        }
        // 未提交：按 b0/d 的结算时长与五次方曲线回弹
        const duration: number = this.settingsEdgeBackTracker.settleDuration(false, event.velocityX)
        this.getUIContext().animateTo({ duration: duration, curve: VIEW_DRAG_CURVE }, () => {
          this.slideOffset = '0'
        })
      })
      .onActionCancel((): void => {
        const duration: number = this.settingsEdgeBackTracker.onPanCancel()
        this.getUIContext().animateTo({ duration: duration, curve: VIEW_DRAG_CURVE }, () => {
          this.slideOffset = '0'
        })
      }))
    .id('searchRoot')
    .overlay(this.HlBox(), { align: Alignment.TopStart })
    .translate({ x: this.slideOffset })
    // 原版 g6/i.java:67 = setCustomAnimations(anim/f, anim/g, anim/h, anim/i)，
    // 时长 integer/b=220、accelerate_decelerate —— 改用鸿蒙原生 NavDestination 转场接口
    .customTransition((operation: NavigationOperation, isEnter: boolean):
      Array<NavDestinationTransition> | undefined => {
      return buildNavSlide(operation, isEnter, (value: string): void => {
        this.slideOffset = value
      })
    })
    .onReady((ctx: NavDestinationContext) => {
      this.navPathStack = ctx.pathStack
      this.consumeTarget(typeof ctx.pathInfo.param === 'string' ? ctx.pathInfo.param : '')
      this.bindAppBar()
    })
    .onWillAppear(() => {
      this.bindAppBar()
    })
    .onShown(() => {
      this.bindAppBar()
    })
    .onWillDisappear(() => {
      AppBar.maybeHide(this)
    })
  }

  // 原版 b6.k3：已选建议项以 '/' 连接展示
  private suggestValue(): string {
    const labels: string[] = []
    const items = SettingsSearchPage.SUGGEST_ITEMS
    for (let i = 0; i < items.length; i++) {
      if ((this.settings.searchSuggestion & items[i].bit) !== 0) {
        labels.push(items[i].label)
      }
    }
    return labels.join('/')
  }

  private engineLabel(): string {
    const key = this.settings.engineKey
    if (key.startsWith('custom')) {
      const rec = this.settings.resolveCustomEngineKey(key)
      if (rec !== null) {
        return rec.name
      }
      if (key === 'custom' && this.settings.customEngineTemplate !== '') {
        return '自定义'
      }
    }
    const matched = SEARCH_ENGINES.find((engine: SearchEngineDef): boolean => engine.key === key)
    return matched !== undefined ? matched.name : '百度'
  }

  // 原版 hb/b6：搜索引擎选择走 w5.k 居中卡片单选窗（与地址栏长按/搜索面板同壳），
  // 条目 = 按 locale 排序的内置引擎 + 自定义引擎，末尾「添加自定义搜索引擎」
  private static readonly ADD_ENGINE_KEY = '__add_custom_engine__'
  private pickDialogId: number = -1

  private pickEngine(): void {
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.PickEngineDialog()
      },
      isModal: true,
      backgroundColor: Color.Transparent,
      autoCancel: true,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.pickDialogId = dialogId
    }).catch((error: BusinessError) => {
      console.error(`open engine pick dialog failed: ${error.message}`)
    })
  }

  private closePickDialog(): void {
    if (this.pickDialogId < 0) {
      return
    }
    this.getUIContext().getPromptAction().closeCustomDialog(this.pickDialogId)
    this.pickDialogId = -1
  }

  private pickEngineItems(): SearchEngineDef[] {
    const items: SearchEngineDef[] = []
    const locale = i18n.System.getSystemLanguage()
    const engines = getBuiltinEngines(locale.startsWith('zh'), locale.startsWith('ru'))
    for (let i = 0; i < engines.length; i++) {
      items.push(engines[i])
    }
    for (let i = 0; i < this.settings.customEngines.length; i++) {
      const rec = this.settings.customEngines[i]
      items.push(new SearchEngineDef(`custom:${rec.id}`, rec.name, rec.template, rec.id))
    }
    items.push(new SearchEngineDef(SettingsSearchPage.ADD_ENGINE_KEY, '添加自定义搜索引擎', '', 0))
    return items
  }

  @Builder
  PickEngineDialog() {
    SearchEngineDialog({
      title: $r('app.string.search_engine'),
      items: this.pickEngineItems(),
      selectedKey: this.settings.engineKey,
      onSelect: (key: string): void => {
        if (key === SettingsSearchPage.ADD_ENGINE_KEY) {
          this.closePickDialog()
          this.inputCustomEngine()
          return
        }
        this.settings.setEngineKey(key)
        this.closePickDialog()
      }
    })
  }

  // 原版 b6.n3：搜索建议多选弹窗（标题 搜索建议，说明 使用地址栏时，从下列内容获取建议，确定/取消）
  @Local suggestChecks: boolean[] = [false, false, false, false, false, false]
  private suggestDialogId: number = -1

  private openSuggestDialog(): void {
    const items = SettingsSearchPage.SUGGEST_ITEMS
    for (let i = 0; i < items.length; i++) {
      this.suggestChecks[i] = (this.settings.searchSuggestion & items[i].bit) !== 0
    }
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.SuggestDialog()
      },
      isModal: true,
      backgroundColor: Color.Transparent,
      autoCancel: true,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.suggestDialogId = dialogId
    }).catch((error: BusinessError) => {
      console.error(`open suggest dialog failed: ${error.message}`)
    })
  }

  @Builder
  SuggestDialog() {
    Column({ space: 12 }) {
      Text($r('app.string.search_suggestion'))
        .fontSize(16)
        .fontWeight(FontWeight.Bold)
        .fontColor($r('app.color.fg'))
        .width('100%')
        .padding({ left: 16, right: 16, top: 8, bottom: 8 })
        .margin({ bottom: 6 })
      Text($r('app.string.orig_ni'))
        .fontSize(14)
        .fontColor($r('app.color.fg'))
        .width('100%')
        .padding({ left: 16, right: 16 })
      ForEach(SettingsSearchPage.SUGGEST_ITEMS, (item: SuggestItem, index: number) => {
        Row({ space: 24 }) {
          Text(item.label)
            .fontSize(14)
            .fontColor($r('app.color.fg'))
            .maxLines(1)
            .textOverflow({ overflow: TextOverflow.Ellipsis })
            .layoutWeight(1)
          Checkbox()
            .select(this.suggestChecks[index])
            .selectedColor($r('app.color.accent'))
            .onChange((value: boolean) => {
              this.suggestChecks[index] = value
            })
        }
        .width('100%')
        .padding({ left: 16, right: 16, top: 12, bottom: 12 })
        .onClick(() => {
          this.suggestChecks[index] = !this.suggestChecks[index]
        })
      }, (item: SuggestItem) => item.label)
      Row() {
        Blank().layoutWeight(1)
        UiaDialogButton({ label: $r('app.string.cancel'), onAction: () => {
          this.closeSuggestDialog()
        } })
        UiaDialogButton({ label: $r('app.string.confirm'), onAction: () => {
          this.applySuggest()
          this.closeSuggestDialog()
        } })
      }
      .width('100%')
      .margin({ left: 16, right: 16, top: 12 })
    }
    .width('100%')
    .padding({ top: 12, bottom: 12 })
    .backgroundColor($r('app.color.dialog_bg'))
    .borderRadius(18)
    .border({ width: 1, color: $r('app.color.dialog_border') })
    .transition(dialogTransition())
  }

  // 原版 b6.g3：勾选项求和为位掩码
  private applySuggest(): void {
    const items = SettingsSearchPage.SUGGEST_ITEMS
    let flags = 0
    for (let i = 0; i < items.length; i++) {
      if (this.suggestChecks[i]) {
        flags += items[i].bit
      }
    }
    this.settings.setSearchSuggestion(flags)
  }

  private closeSuggestDialog(): void {
    if (this.suggestDialogId < 0) {
      return
    }
    this.getUIContext().getPromptAction().closeCustomDialog(this.suggestDialogId)
    this.suggestDialogId = -1
  }

  @Local engineTemplateInput: string = ''
  @Local engineNameInput: string = ''
  private engineDialogId: number = -1

  private inputCustomEngine(): void {
    this.engineTemplateInput = ''
    this.engineNameInput = ''
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.CustomEngineDialog()
      },
      isModal: true,
      backgroundColor: Color.Transparent,
      autoCancel: true,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.engineDialogId = dialogId
    }).catch((error: BusinessError) => {
      console.error(`open custom engine dialog failed: ${error.message}`)
    })
  }

  @Builder
  CustomEngineDialog() {
    Column({ space: 14 }) {
      Text('自定义搜索引擎')
        .fontSize(16)
        .fontWeight(FontWeight.Bold)
        .fontColor($r('app.color.fg'))
        .width('100%')
        .padding({ left: 16, right: 16, top: 8, bottom: 8 })
        .margin({ bottom: 6 })
      Text('用 %s 代表搜索词，例如：https://example.com/search?q=%s')
        .fontSize(14)
        .fontColor($r('app.color.fg'))
        .width('100%')
        .padding({ left: 16, right: 16 })
      Row() {
        TextInput({ placeholder: $r('app.string.name_label'), text: this.engineNameInput })
          .width('100%')
          .height(44)
          .fontSize(14)
          .onChange((value: string) => {
            this.engineNameInput = value
          })
      }
      .width('100%')
      .padding({ left: 16, right: 16 })
      Row() {
        TextInput({ placeholder: 'https://example.com/search?q=%s', text: this.engineTemplateInput })
          .width('100%')
          .height(44)
          .fontSize(14)
          .onChange((value: string) => {
            this.engineTemplateInput = value
          })
      }
      .width('100%')
      .padding({ left: 16, right: 16 })
      Row() {
        Blank().layoutWeight(1)
        UiaDialogButton({ label: $r('app.string.cancel'), onAction: () => {
          this.closeEngineDialog()
        } })
        UiaDialogButton({
          label: $r('app.string.confirm'),
          actionEnabled: this.engineTemplateInput.includes('%s'),
          onAction: () => {
            const template = this.engineTemplateInput.trim()
            if (!template.includes('%s')) {
              return
            }
            const name = this.engineNameInput.trim()
            const newId = this.settings.addCustomEngine(name !== '' ? name : '自定义', template)
            // 原版：新增后自动选中新引擎（列表末尾）
            this.settings.setEngineKey(`custom:${newId}`)
            this.closeEngineDialog()
          }
        })
      }
      .width('100%')
      .margin({ left: 16, right: 16, top: 12 })
    }
    .width('100%')
    .padding({ top: 12, bottom: 12 })
    .backgroundColor($r('app.color.dialog_bg'))
    .borderRadius(18)
    .border({ width: 1, color: $r('app.color.dialog_border') })
    .transition(dialogTransition())
  }

  private closeEngineDialog(): void {
    if (this.engineDialogId < 0) {
      return
    }
    this.getUIContext().getPromptAction().closeCustomDialog(this.engineDialogId)
    this.engineDialogId = -1
  }
}

@Builder
export function SettingsSearchPageBuilder() {
  SettingsSearchPage()
}
