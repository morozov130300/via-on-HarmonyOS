import { EdgeStretch } from '../common/EdgeStretch'
import { AppBar, AppBarHeader } from '../components/AppBar'
import { SettingsPageMotion } from '../common/SettingsEdgeBack'

// 键盘快捷键静态列表页（14 项，无交互）
// 行布局 r/f/a3.xml：横向居中、padH 16dp、padV 12dp、ripple 背景；
// 按键列加粗 14sp accent，说明列 14sp accent 右对齐
class ShortcutItem {
  key: string
  desc: string

  constructor(key: string, desc: string) {
    this.key = key
    this.desc = desc
  }
}

@ComponentV2
export struct KeyboardShortcutsPage {
  private readonly edgeStretch: EdgeStretch = new EdgeStretch(this.getUIContext())
  private navPathStack: NavPathStack = new NavPathStack()
  private pageMotion: SettingsPageMotion = new SettingsPageMotion()
  private pageBar: AppBar = new AppBar()
  // 列表顺序与文案固定 14 项
  private items: ShortcutItem[] = [
    new ShortcutItem('Ctrl + t', '新建标签'),
    new ShortcutItem('Ctrl + Tab', '下一个标签'),
    new ShortcutItem('Ctrl + Shift + Tab', '上一个标签'),
    new ShortcutItem('Alt + ←', '网页后退'),
    new ShortcutItem('Alt + →', '网页前进'),
    new ShortcutItem('Ctrl + w', '关闭标签'),
    new ShortcutItem('Alt + f', '菜单'),
    new ShortcutItem('Ctrl + Shift + b', '书签'),
    new ShortcutItem('Ctrl + h', '历史'),
    new ShortcutItem('Ctrl + f', '页内查找'),
    new ShortcutItem('Ctrl + l', '输入网址'),
    new ShortcutItem('F5 / Ctrl + r', '刷新网页'),
    new ShortcutItem('Ctrl + u', '源码'),
    new ShortcutItem('Ctrl + d', '添加书签')
  ]

  private bindAppBar(): void {
    this.pageBar.apply({
      title: $r('app.string.orig_m5'),
      onBack: () => {
        this.navPathStack.pop()
      }
    })
  }

  build() {
    NavDestination() {
      Column() {
        AppBarHeader({ bar: this.pageBar })
        Scroll(this.edgeStretch.scroller) {
          Column() {
            ForEach(this.items, (item: ShortcutItem) => {
              Row() {
                Text(item.key)
                  .fontSize(14)
                  .fontWeight(FontWeight.Bold)
                  .fontColor($r('app.color.accent'))
                  .maxLines(1)
                Text(item.desc)
                  .fontSize(14)
                  .fontColor($r('app.color.accent'))
                  .maxLines(1)
                  .layoutWeight(1)
                  .textAlign(TextAlign.End)
              }
              .width('100%')
              .alignItems(VerticalAlign.Center)
              .padding({ left: 16, right: 16, top: 12, bottom: 12 })
            }, (item: ShortcutItem) => item.key)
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
    .gestureModifier(this.pageMotion)
    .hideTitleBar(true)
    .translate({ x: this.pageMotion.x })
    .clipShape(this.pageMotion.clip)
    .customTransition(this.pageMotion.transition)
    .onReady((ctx: NavDestinationContext) => {
      this.navPathStack = ctx.pathStack
      this.pageMotion.attach(ctx, this.getUIContext())
      this.bindAppBar()
    })
    .onWillAppear(() => {
      this.bindAppBar()
    })
    .onShown(() => {
      this.bindAppBar()
    })
    .onDisAppear(() => {
      this.pageMotion.detach()
    })
  }
}

@Builder
export function KeyboardShortcutsPageBuilder() {
  KeyboardShortcutsPage()
}
