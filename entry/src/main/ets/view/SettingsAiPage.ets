import { EdgeStretch } from '../common/EdgeStretch'
import { consumeSearchTarget, SearchTargetHost } from '../common/SettingsSearchLocator'
import { CopilotStore } from '../common/CopilotStore'
import { AppSettings } from '../common/Settings'
import { SettingNavRow } from '../components/SettingRows'
import { AppBar, AppBarHeader } from '../components/AppBar'
import { SettingsPageMotion } from '../common/SettingsEdgeBack'

// AI 设置页显示当前服务商，并提供提示词管理入口。
@ComponentV2
export struct SettingsAiPage {
  private settings: AppSettings = AppSettings.getInstance()
  private store: CopilotStore = CopilotStore.getInstance()
  private navPathStack: NavPathStack = new NavPathStack()
  private pageMotion: SettingsPageMotion = new SettingsPageMotion()
  private pageBar: AppBar = new AppBar()
  @Local providerName: string = ''

  private async reloadProvider(): Promise<void> {
    const backend = await this.store.backend(this.settings.aiBackend)
    this.providerName = backend === null ? '' : backend.name
  }

  private bindAppBar(): void {
    this.pageBar.apply({
      title: $r('app.string.ai_settings'),
      onBack: () => {
        this.navPathStack.pop()
      }
    })
  }

  private scroller: Scroller = new Scroller()
  private readonly edgeStretch: EdgeStretch = new EdgeStretch(this.getUIContext(), { scroller: this.scroller })
  // 搜索定位高亮（页级 overlay，SettingsSearchLocator 触发）
  @Local hlX: number = 0
  @Local hlY: number = 0
  @Local hlW: number = 0
  @Local hlH: number = 0
  @Local hlAlpha: number = 0

  // alpha 85→25→85→0 共 1800ms，四段各 450ms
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

  // 高亮：18dp 圆角矩形，颜色随主题亮暗（base/dark 双色资源）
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
    consumeSearchTarget(this.getUIContext(), params, host, 'searchScroll_SettingsAiPage', 'searchRoot_SettingsAiPage')
  }

  build() {
    NavDestination() {
      Column() {
        AppBarHeader({ bar: this.pageBar })
        Scroll(this.scroller) {
          Column() {
            SettingNavRow({
              rowLabel: $r('app.string.ai_provider'), searchId: 'ssi_o_1',
              rowValue: this.providerName === '' ? $r('app.string.ai_none_label') : this.providerName,
              onTapRow: () => {
                this.navPathStack.pushPathByName('aiProviders', '', true)
              }
            })
            SettingNavRow({
              rowLabel: $r('app.string.ai_prompts'), searchId: 'ssi_o_2',
              onTapRow: () => {
                this.navPathStack.pushPathByName('aiPrompts', '', true)
              }
            })
          }
          .width('100%')
        }
        .attributeModifier(this.edgeStretch)
        .width('100%')
        .layoutWeight(1)
        .align(Alignment.Top)
.id('searchScroll_SettingsAiPage')
      }
      .width('100%')
      .height('100%')
    }
    .backgroundColor(AppSettings.getInstance().isShowSettingsBackground()
      ? Color.Transparent : $r('app.color.page_bg'))
    .hideTitleBar(true)
    .gestureModifier(this.pageMotion)
    .id('searchRoot_SettingsAiPage')
    .overlay(this.HlBox(), { align: Alignment.TopStart })
    .translate({ x: this.pageMotion.x })
    .clipShape(this.pageMotion.clip)
    .customTransition(this.pageMotion.transition)
    .onReady((ctx: NavDestinationContext) => {
      this.navPathStack = ctx.pathStack
      this.pageMotion.attach(ctx, this.getUIContext())
      this.consumeTarget(typeof ctx.pathInfo.param === 'string' ? ctx.pathInfo.param : '')
      this.bindAppBar()
      this.reloadProvider()
    })
    .onWillAppear(() => {
      this.bindAppBar()
    })
    .onShown(() => {
      this.bindAppBar()
      this.reloadProvider()
    })
    .onDisAppear(() => {
      this.pageMotion.detach()
    })
  }
}

@Builder
export function SettingsAiPageBuilder() {
  SettingsAiPage()
}
