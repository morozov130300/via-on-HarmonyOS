import { pasteboard } from '@kit.BasicServicesKit'
import { AppBar, AppBarSpacer } from '../components/AppBar'
import { UiaIcon } from '../components/UiaIcon'
import { showViaToastOptions } from '../components/ViaToast'
import { buildNavSlide } from './PageTransitions'
import { SettingsEdgeBackTracker } from '../common/SettingsEdgeBack'
import { VIEW_DRAG_CURVE } from '../common/SwipeBackGesture'
import { skinHelpIcon, SKIN_HELP_MENU_ICONS, SKIN_HELP_UI_GROUPS } from '../common/SkinHelp'

// 「皮肤图标」帮助页：展示可被皮肤覆盖的图标文件名。
// 界面图标分四段连续排列（段间留白），菜单图标单独一组；
// 点击任一图标复制其文件名并提示「已复制文本」。
@ComponentV2
export struct SkinHelpPage {
  private navPathStack: NavPathStack = new NavPathStack()
  private settingsEdgeBackTracker: SettingsEdgeBackTracker = new SettingsEdgeBackTracker()

  @Local slideOffset: string = '0'

  private bindAppBar(): void {
    AppBar.show({
      title: $r('app.string.skin_help_title'),
      onBack: () => {
        this.navPathStack.pop()
      }
    }, this)
  }

  private copyName(name: string): void {
    const data = pasteboard.createData(pasteboard.MIMETYPE_TEXT_PLAIN, name)
    pasteboard.getSystemPasteboard().setData(data).then(() => {
      showViaToastOptions(this.getUIContext(), { message: $r('app.string.copied') })
    }).catch(() => {
    })
  }

  @Builder
  IconCell(name: string) {
    Column() {
      UiaIcon({ icon: skinHelpIcon(name), iconSize: 22, iconColor: $r('app.color.fg'), iconName: name })
      Text(name)
        .fontSize(10)
        .fontColor($r('app.color.fg_secondary'))
        .maxLines(2)
        .textAlign(TextAlign.Center)
        .margin({ top: 4 })
    }
    .width('100%')
    .padding({ top: 6, bottom: 6 })
    .onClick(() => {
      this.copyName(name)
    })
  }

  @Builder
  IconGrid(icons: string[]) {
    Flex({ wrap: FlexWrap.Wrap }) {
      ForEach(icons, (name: string) => {
        Column() {
          this.IconCell(name)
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
        AppBarSpacer()
        Scroll() {
          Column() {
            this.SectionLabel($r('app.string.skin_help_ui'))
            ForEach(SKIN_HELP_UI_GROUPS, (group: string[]) => {
              Column() {
                this.IconGrid(group)
              }
              .width('100%')
              .padding({ left: 8, right: 8, bottom: 8 })
            }, (group: string[]) => group.join('_'))
            this.SectionLabel($r('app.string.skin_help_menu'))
            Column() {
              this.IconGrid(SKIN_HELP_MENU_ICONS)
            }
            .width('100%')
            .padding({ left: 8, right: 8, bottom: 16 })
          }
          .width('100%')
        }
        .layoutWeight(1)
        .scrollBar(BarState.Off)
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
    .onShown(() => {
      this.bindAppBar()
    })
    .onWillDisappear(() => {
      AppBar.maybeHide(this)
    })
  }
}

@Builder
export function SkinHelpPageBuilder() {
  SkinHelpPage()
}
