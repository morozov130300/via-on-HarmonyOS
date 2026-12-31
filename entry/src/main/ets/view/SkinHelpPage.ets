import { EdgeStretch } from '../common/EdgeStretch'
import { pasteboard } from '@kit.BasicServicesKit'
import { AppBar, AppBarHeader } from '../components/AppBar'
import { UiaIcon } from '../components/UiaIcon'
import { showViaToastOptions } from '../components/ViaToast'
import { SettingsPageMotion } from '../common/SettingsEdgeBack'
import { MENU_ICON_SIZE } from '../common/MenuItems'
import { skinHelpIcon, SKIN_HELP_MENU_ICONS, SKIN_HELP_UI_GROUPS } from '../common/SkinHelp'

// 「皮肤图标」帮助页：展示可被皮肤覆盖的图标文件名。
// 界面图标分四段连续排列（段间留白），菜单图标单独一组；
// 点击任一图标复制其文件名并提示「已复制文本」。
@ComponentV2
export struct SkinHelpPage {
  private readonly edgeStretch: EdgeStretch = new EdgeStretch(this.getUIContext())
  private navPathStack: NavPathStack = new NavPathStack()
  private pageMotion: SettingsPageMotion = new SettingsPageMotion()
  private pageBar: AppBar = new AppBar()


  private bindAppBar(): void {
    this.pageBar.apply({
      title: $r('app.string.skin_help_title'),
      onBack: () => {
        this.navPathStack.pop()
      }
    })
  }

  private copyName(name: string): void {
    const data = pasteboard.createData(pasteboard.MIMETYPE_TEXT_PLAIN, name)
    pasteboard.getSystemPasteboard().setData(data).then(() => {
      showViaToastOptions(this.getUIContext(), { message: $r('app.string.copied') })
    }).catch(() => {
    })
  }

  @Builder
  IconCell(name: string, size: number) {
    Column() {
      UiaIcon({ icon: skinHelpIcon(name), iconSize: size, iconColor: $r('app.color.icon'), iconName: name })
      Text(name)
        .fontSize('11fp')
        .fontColor($r('app.color.fg_secondary'))
        .maxLines(2)
        .textAlign(TextAlign.Center)
        .margin({ top: 6 })
    }
    .width('100%')
    .padding({ top: 12, bottom: 12 })
    .onClick(() => {
      this.copyName(name)
    })
  }

  @Builder
  IconGrid(icons: string[], size: number) {
    Flex({ wrap: FlexWrap.Wrap }) {
      ForEach(icons, (name: string) => {
        Column() {
          this.IconCell(name, size)
        }
        .width('20%')
      }, (name: string) => name)
    }
    .width('100%')
  }

  @Builder
  SectionLabel(label: ResourceStr) {
    Text(label)
      .fontSize(14)
      .fontColor($r('app.color.fg'))
      .width('100%')
      .padding({ left: 16, right: 16, top: 16, bottom: 8 })
  }

  build() {
    NavDestination() {
      Column() {
        AppBarHeader({ bar: this.pageBar })
        Scroll(this.edgeStretch.scroller) {
          Column() {
            this.SectionLabel($r('app.string.skin_help_ui'))
            ForEach(SKIN_HELP_UI_GROUPS, (group: string[]) => {
              Column() {
                this.IconGrid(group, 22)
              }
              .width('100%')
              .padding({ left: 8, right: 8, bottom: 8 })
            }, (group: string[]) => group.join('_'))
            this.SectionLabel($r('app.string.skin_help_menu'))
            Column() {
              this.IconGrid(SKIN_HELP_MENU_ICONS, MENU_ICON_SIZE)
            }
            .width('100%')
            .padding({ left: 8, right: 8, bottom: 16 })
          }
          .width('100%')
        }
        .attributeModifier(this.edgeStretch)
        .layoutWeight(1)
        .scrollBar(BarState.Off)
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
export function SkinHelpPageBuilder() {
  SkinHelpPage()
}
