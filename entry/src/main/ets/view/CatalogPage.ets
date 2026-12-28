import { EdgeStretch } from '../common/EdgeStretch'
import { AppBar, AppBarSpacer } from '../components/AppBar'
import { buildNavSlide } from './PageTransitions'
import { SettingsEdgeBackTracker } from '../common/SettingsEdgeBack'
import { VIEW_DRAG_CURVE } from '../common/SwipeBackGesture'
import { TabStore } from '../common/TabStore'

// 站点目录页：
// v:// 未知命令 → 站点目录页 catalog.html。
//
// catalog.html 内容结构：
//   <head> 标题
//   内联 CSS
//   <body><div class='frosted-glass' id='gesture-indicator'></div><div id="content">
//   6 个入口
//   </div></body></html>
// 每条输出：
//   <div class="box"><div class="icon_handle"><div class="tag icon"></div></div>
//     <a href="v://xxx" title="名称"></a><p class="title">名称</p></div>
// 注意 "tag icon" 是**纯 CSS 绘制的同一个标签字形**（不是每项一个不同图标），
// 6 项只有名称与 href 不同。
//
// 6 个入口的名称与命令（顺序固定）：
//   名称取自字符串资源。
//   书签      → v://bookmarks
//   历史      → v://history
//   网络日志  → v://log
//   离线页面  → v://offline
//   主页      → v://home
//   关于      → v://about
// 页面标题 = Uia
class CatalogEntry {
  label: string
  cmd: string
  // 点击后落到的本端 NavDestination 路由名（空串表示「回主页」动作，不压栈）
  route: string

  constructor(label: string, cmd: string, route: string) {
    this.label = label
    this.cmd = cmd
    this.route = route
  }
}

const CATALOG_ENTRIES: CatalogEntry[] = [
  // v://bookmarks → 书签页
  new CatalogEntry('书签', 'v://bookmarks', 'bookmarks'),
  // v://history → 历史页
  new CatalogEntry('历史', 'v://history', 'history'),
  // v://log → 网络日志页（本端 netLog）
  new CatalogEntry('网络日志', 'v://log', 'netLog'),
  // v://offline → 离线页面（本端 offlinePage）
  new CatalogEntry('离线页面', 'v://offline', 'offlinePage'),
  // v://home → 回主页（动作，不入路由栈）
  new CatalogEntry('主页', 'v://home', ''),
  // v://about → 关于页（本端 settingsAbout）
  new CatalogEntry('关于', 'v://about', 'settingsAbout')
]

// .tag.icon 是 CSS 手绘的**标签字形**：
//   .tag.icon 本体 = 7x7 方块，border-radius 1px 1px 1px 0，左/上 1px currentColor 描边；
//   ::before = 旋转 -45° 的折角三角，::after = 2x2 圆点挂孔。
// 6 项共用同一字形。此处用 Path 在 7x7 viewBox 内复刻：右上缺角的标签轮廓 +
// 左上折角 + 挂孔圆点，描边 1px（currentColor）。
const TAG_GLYPH: string = 'M6 0 L0 0 L0 7 L7 7 L7 1 Z M0 0 L2 0 L0 2 Z M5 1.5 A1 1 0 1 0 5 1.51 Z'

@ComponentV2
export struct CatalogPage {
  private readonly edgeStretch: EdgeStretch = new EdgeStretch(this.getUIContext())
  private navPathStack: NavPathStack = new NavPathStack()
  private tabStore: TabStore = TabStore.getInstance()
  // 滑动返回
  private settingsEdgeBackTracker: SettingsEdgeBackTracker = new SettingsEdgeBackTracker()

  // 左右推入转场：本页横向偏移由转场 delegate 驱动
  @Local slideOffset: string = '0'

  private bindAppBar(): void {
    AppBar.show({
      title: 'Uia',
      onBack: () => {
        this.navPathStack.pop()
      }
    }, this)
  }

  build() {
    NavDestination() {
      Column() {
        AppBarSpacer()
        Scroll(this.edgeStretch.scroller) {
          Column() {
            ForEach(CATALOG_ENTRIES, (entry: CatalogEntry) => {
              this.CatalogRow(entry)
            }, (entry: CatalogEntry) => entry.cmd)
          }
          .width('100%')
        }
        .attributeModifier(this.edgeStretch)
        .width('100%')
        .layoutWeight(1)
        .align(Alignment.Top)
      }
      .width('100%')
      .height('100%')
    }
    .backgroundColor($r('app.color.page_bg'))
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
    .translate({ x: this.slideOffset })
    .customTransition((operation: NavigationOperation, isEnter: boolean):
      Array<NavDestinationTransition> | undefined => {
      return buildNavSlide(this.getUIContext(), operation, isEnter, (value: string): void => {
        this.slideOffset = value
      })
    })
    .onReady((ctx: NavDestinationContext) => {
      this.navPathStack = ctx.pathStack
      this.bindAppBar()
    })
    .onWillAppear(() => {
      this.bindAppBar()
    })
    .onWillDisappear(() => {
      AppBar.maybeHide(this)
    })
  }

  // 目录项（名称, href, "tag"）：
  //   #content { text-align: left }
  //   .box     { display:block; padding: 20px 14px; border-bottom: 0 }
  //   .title   { padding-left: 28px; font-size: 15px; color: str4;
  //              white-space: nowrap; overflow: hidden; text-overflow: ellipsis }
  //   .tag.icon{ color: str6; position:absolute; margin-left:3px; margin-top:5px;
  //              width:7px; height:7px; border-radius:1px 1px 1px 0;
  //              border-left:solid 1px; border-top:solid 1px }
  // str4 = 夜间 #fafafa / 白天 #1b1b1b（正文），str6 = 夜间 #e9e9e9 / 白天 #313131（图标）。
  @Builder
  CatalogRow(entry: CatalogEntry) {
    Row() {
      // 标签字形（.tag.icon）：margin-left 3dp、7x7dp 轮廓
      Path()
        .width(12)
        .height(12)
        .commands(TAG_GLYPH)
        .fill(Color.Transparent)
        .stroke($r('app.color.fg_tertiary'))
        .strokeWidth(1)
        .margin({ left: 3 })
      // .title：padding-left 28px 为绝对定位的图标让位
      Text(entry.label)
        .fontSize(15)
        .fontColor($r('app.color.fg'))
        .layoutWeight(1)
        .maxLines(1)
        .textOverflow({ overflow: TextOverflow.Ellipsis })
        .margin({ left: 14 })
    }
    .width('100%')
    .padding({ left: 14, right: 14, top: 20, bottom: 20 })
    .onClick(() => {
      this.onEntryTap(entry)
    })
  }

  // <a href="v://xxx"> 点击 → 再次进入 v:// 命令分发。
  // 本页已位于 NavDestination 栈顶，等价做法是把当前页**替换**成目标页（避免多压一层
  // 目录页）；"回主页" 是动作而非页面，直接 gotoHome 后 pop。
  private onEntryTap(entry: CatalogEntry): void {
    if (entry.route === '') {
      // v://home：回主页
      this.tabStore.gotoHome()
      this.navPathStack.pop()
      return
    }
    this.navPathStack.replacePathByName(entry.route, '', true)
  }
}

@Builder
export function CatalogPageBuilder() {
  CatalogPage()
}
