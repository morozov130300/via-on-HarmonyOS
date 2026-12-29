import { ImmersiveLight } from '../common/ImmersiveLight'
import { EdgeStretch } from '../common/EdgeStretch'
import { AppBar, AppBarSpacer } from '../components/AppBar'
import { formatTimeStamp } from '../common/DateFormat'
import { NetworkLogEntry, TabItem } from '../common/Types'
import { TabStore } from '../common/TabStore'
import { buildNavSlide } from './PageTransitions'
import { SettingsEdgeBackTracker } from '../common/SettingsEdgeBack'
import { VIEW_DRAG_CURVE } from '../common/SwipeBackGesture'

class NetLogSelectOption {
  value: string

  constructor(value: string) {
    this.value = value
  }
}

class NetLogFilterOption {
  label: string
  value: string

  constructor(label: string, value: string) {
    this.label = label
    this.value = value
  }
}

const NET_LOG_SELECT_OPTIONS: NetLogSelectOption[] = [
  new NetLogSelectOption('All'),
  new NetLogSelectOption('JS'),
  new NetLogSelectOption('CSS'),
  new NetLogSelectOption('Image'),
  new NetLogSelectOption('Blocked'),
  new NetLogSelectOption('Other')
]

const NET_LOG_FILTERS: NetLogFilterOption[] = [
  new NetLogFilterOption('All', ''),
  new NetLogFilterOption('JS', 'js'),
  new NetLogFilterOption('CSS', 'css'),
  new NetLogFilterOption('Image', 'ico|png|jpg|gif|jpeg|webp|svg|avif'),
  new NetLogFilterOption('Blocked', 'block'),
  new NetLogFilterOption('Other', '~js|css|ico|png|jpg|gif|jpeg|webp|svg|avif|block')
]

@ComponentV2
export struct NetLogPage {
  private readonly edgeStretch: EdgeStretch = new EdgeStretch(this.getUIContext())
  private navPathStack: NavPathStack = new NavPathStack()
  // 滑动返回（每个页面包一层可滑容器）
  private settingsEdgeBackTracker: SettingsEdgeBackTracker = new SettingsEdgeBackTracker()

  private tabStore: TabStore = TabStore.getInstance()
  @Local tab: TabItem = this.tabStore.current()
  @Local filterIndex: number = 0
  @Local slideOffset: string = '0'

  private bindAppBar(): void {
    AppBar.show({
      title: $r('app.string.net_log'),
      onBack: () => {
        this.navPathStack.pop()
      }
    }, this)
  }

  private isVisible(entry: NetworkLogEntry): boolean {
    const selected = NET_LOG_FILTERS[this.filterIndex]
    if (selected.value === '') {
      return true
    }
    const inverted = selected.value.startsWith('~')
    const expression = inverted ? selected.value.substring(1) : selected.value
    const rules = expression.split('|')
    let matched = false
    const itemTitle = `${entry.blocked ? 'block' : 'load'}${entry.resourceType}`
    for (let i = 0; i < rules.length; i++) {
      if (itemTitle.indexOf(rules[i]) >= 0) {
        matched = true
        break
      }
    }
    return inverted !== matched
  }

  build() {
    NavDestination() {
      // body{max-width:100%; width:600px; margin:auto} —— 600dp 定宽且**水平居中**。
      // NavDestination 的直接子节点默认贴起始边，故外层 Column 撑满并居中，内层才是 600dp 内容块。
      Column() {
        AppBarSpacer()
        Column() {
          if (this.tab.networkLogs.length > 0) {
            // #filter-box{padding:10px} #filter{border:1px solid <light/dark>;
            // border-radius:2px;background:transparent;padding:5px;width:100%;font-size:15px;color}
            // 下拉菜单选项需一并着色，否则深色模式下选项列表仍是系统白底黑字。
            Select(NET_LOG_SELECT_OPTIONS)
              .selected(this.filterIndex)
              .font({ size: 15 })
              .fontColor($r('app.color.net_log_url'))
              .selectedOptionFont({ size: 15 })
              .selectedOptionFontColor($r('app.color.accent'))
              .selectedOptionBgColor($r('app.color.dialog_btn_pressed'))
              .optionFont({ size: 15 })
              .optionFontColor($r('app.color.fg'))
              .optionBgColor(ImmersiveLight.innerColor($r('app.color.menu_bg')))
              .border({ width: 1, color: ImmersiveLight.innerColor($r('app.color.net_log_border')) })
              .borderRadius(2)
              .backgroundColor(Color.Transparent)
              .systemMaterial(ImmersiveLight.current?.select)
              .menuSystemMaterial(ImmersiveLight.current?.menu)
              .width('100%')
              .padding({ left: 10, right: 10, top: 10, bottom: 10 })
              .onSelect((index: number, value?: string) => {
                this.filterIndex = index
              })
          }
          if (this.tab.networkLogs.length === 0) {
            Column() {
              Text($r('app.string.net_log_empty'))
                .fontSize(14)
                .fontColor($r('app.color.fg_secondary'))
            }
            .width('100%')
            .layoutWeight(1)
            .justifyContent(FlexAlign.Center)
          } else {
            List({ space: 0, scroller: this.edgeStretch.scroller }) {
              ForEach(this.tab.networkLogs.slice(Math.max(0, this.tab.networkLogs.length - 64)).reverse(), (entry: NetworkLogEntry) => {
                if (this.isVisible(entry)) {
                  ListItem() {
                    Column({ space: 0 }) {
                      Row({ space: 0 }) {
                        Text(formatTimeStamp(new Date(entry.timestamp), ':'))
                          .fontSize(15)
                          .fontColor($r('app.color.net_log_title'))
                        Text(entry.blocked ? 'block' : 'load')
                          .fontSize(12)
                          .fontColor($r('app.color.net_log_tag_fg'))
                          .backgroundColor($r('app.color.net_log_tag_blocked_bg'))
                          .padding({ left: 8, right: 8 })
                          .margin({ left: 4, right: 4 })
                        if (entry.resourceType !== '') {
                          Text(entry.resourceType)
                            .fontSize(12)
                            .fontColor($r('app.color.net_log_tag_fg'))
                            .backgroundColor($r('app.color.net_log_tag_res_bg'))
                            .padding({ left: 8, right: 8 })
                            .margin({ left: 4, right: 4 })
                        }
                      }
                      .width('100%')
                      .padding({ top: 4, bottom: 4 })
                      // .url{line-height:1.2em;max-height:4.8em;font-size:15px;word-break:break-all}
                      Text() {
                        Span(entry.urlHostPrefix).fontColor($r('app.color.net_log_url'))
                        Span(entry.urlHost).fontColor($r('app.color.net_log_url')).fontWeight(FontWeight.Bold)
                        Span(entry.urlHostSuffix).fontColor($r('app.color.net_log_url'))
                      }
                        .fontSize(15)
                        .lineHeight(18)
                        .maxLines(4)
                        .textOverflow({ overflow: TextOverflow.Ellipsis })
                        .width('100%')
                        .wordBreak(WordBreak.BREAK_ALL)
                    }
                    .width('100%')
                    .alignItems(HorizontalAlign.Start)
                    // .box{padding:10px;margin:12px 0;text-align:left}
                    .padding(10)
                    .margin({ top: 12, bottom: 12 })
                    .opacity(entry.blocked ? 0.5 : 1)
                    .onClick(() => {
                      this.navPathStack.pop()
                      this.tabStore.navigate(entry.url)
                    })
                  }
                }
              }, (entry: NetworkLogEntry) => `${entry.id}-${entry.url}`)
            }
            .attributeModifier(this.edgeStretch)
            .width('100%')
            .layoutWeight(1)
          }
        }
        .width('100%')
        .layoutWeight(1)
        // body{width:600px; max-width:100%}
        .constraintSize({ maxWidth: 600 })
      }
      .width('100%')
      .height('100%')
      .alignItems(HorizontalAlign.Center)
    }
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
    .hideTitleBar(true)
    .backgroundColor($r('app.color.page_bg'))
    .translate({ x: this.slideOffset })
    .customTransition((operation: NavigationOperation, isEnter: boolean):
      Array<NavDestinationTransition> | undefined => {
      return buildNavSlide(this.getUIContext(), operation, isEnter, (value: string): void => {
        this.slideOffset = value
      })
    })
    .onReady((ctx: NavDestinationContext) => {
      this.navPathStack = ctx.pathStack
      this.tab = this.tabStore.current()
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
}

@Builder
export function NetLogPageBuilder() {
  NetLogPage()
}
