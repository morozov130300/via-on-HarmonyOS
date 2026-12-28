import { showViaToastOptions } from '../components/ViaToast'
import { showViaConfirm } from '../components/ViaConfirmDialog'
import { AppSettings } from '../common/Settings'
import { CustomUaEntry, cleanUaInput } from '../common/UaTable'
import { AppBar, AppBarHeader } from '../components/AppBar'
import { SettingsPageMotion } from '../common/SettingsEdgeBack'

// 自定义浏览器标识 新建/编辑页
// 标题=新建/编辑；菜单=保存；返回时未保存 → 提示「修改的内容未保存，是否保存？」[保存并退出/退出]
// 校验：标题不能为空、浏览器标识不能为空
@ComponentV2
export struct UaEditPage {
  private settings: AppSettings = AppSettings.getInstance()
  private navPathStack: NavPathStack = new NavPathStack()
  private pageMotion: SettingsPageMotion = new SettingsPageMotion()
  private pageBar: AppBar = new AppBar()
  @Local titleInput: string = ''
  @Local uaInput: string = ''
  @Local isNew: boolean = true

  private bindAppBar(): void {
    this.pageBar.apply({
      title: this.isNew ? $r('app.string.new_home_fav') : $r('app.string.edit'),
      rightText: $r('app.string.save'),
      onBack: () => {
        this.confirmExit()
      },
      onRight: () => {
        this.save()
      }
    })
  }

  build() {
    NavDestination() {
      Column() {
        AppBarHeader({ bar: this.pageBar })
        Scroll() {
          Column() {
            TextInput({ placeholder: $r('app.string.content_title'), text: this.titleInput })
              .height(48)
              .fontSize(15)
              .fontColor($r('app.color.fg'))
              .placeholderColor($r('app.color.fg_secondary'))
              .backgroundColor($r('app.color.page_bg'))
              .borderRadius(0)
              .margin({ left: 16, right: 16 })
              .onChange((value: string) => {
                this.titleInput = value
              })
            TextArea({ placeholder: $r('app.string.browser_ua'), text: this.uaInput })
              .fontSize(14)
              .fontColor($r('app.color.fg'))
              .placeholderColor($r('app.color.fg_secondary'))
              .backgroundColor($r('app.color.page_bg'))
              .borderRadius(0)
              .margin({ left: 16, right: 16, top: 8 })
              .constraintSize({ minHeight: 120 })
              .onChange((value: string) => {
                this.uaInput = value
              })
          }
          .width('100%')
        }
        .width('100%')
        .layoutWeight(1)
        .align(Alignment.Top)
      }
      .width('100%')
      .height('100%')
    }
    .backgroundColor($r('app.color.page_bg'))
    .hideTitleBar(true)
    .gestureModifier(this.pageMotion)
    .translate({ x: this.pageMotion.x })
    .clipShape(this.pageMotion.clip)
    .customTransition(this.pageMotion.transition)
    .onReady((ctx: NavDestinationContext) => {
      this.navPathStack = ctx.pathStack
      this.pageMotion.attach(ctx, this.getUIContext(), () => !this.isUnchanged(), () => this.confirmExit())
      const param: Object | undefined = ctx.pathInfo.param === undefined ? undefined : ctx.pathInfo.param as Object
      if (typeof param === 'string' && param !== '' && param !== 'new') {
        const entry = this.findEntry(param)
        if (entry !== null) {
          this.titleInput = entry.title
          this.uaInput = entry.ua
          this.isNew = false
        }
      }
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

  private findEntry(title: string): CustomUaEntry | null {
    const found = this.settings.customUaList.find((item: CustomUaEntry): boolean => item.title === title)
    if (found !== undefined) {
      return found
    }
    return null
  }

  private isUnchanged(): boolean {
    if (this.isNew) {
      return this.titleInput.trim() === '' && this.uaInput.trim() === ''
    }
    const entry = this.findEntry(this.titleInput)
    return entry !== null && entry.title === this.titleInput && entry.ua === this.uaInput
  }

  private confirmExit(): void {
    if (this.isUnchanged()) {
      this.navPathStack.pop()
      return
    }
    showViaConfirm(this.getUIContext(), {
      title: $r('app.string.ai_unsaved_title'),
      message: $r('app.string.ai_unsaved_msg'),
      primaryButton: {
        value: $r('app.string.ai_save_and_exit'),
        action: (): void => {
          this.save()
        }
      },
      secondaryButton: {
        value: $r('app.string.exit_app'),
        action: (): void => {
          this.navPathStack.pop()
        }
      }
    })
  }

  private save(): void {
    const title = this.titleInput.trim()
    // [\t\n\r]+ → 空格 + trim（保存前归一化）
    const ua = cleanUaInput(this.uaInput)
    if (title === '') {
      showViaToastOptions(this.getUIContext(), { message: $r('app.string.orig_yj')})
      return
    }
    if (ua === '') {
      showViaToastOptions(this.getUIContext(), { message: $r('app.string.orig_a11')})
      return
    }
    const oldTitle = this.isNew ? '' : this.titleInput
    if (!this.isNew && oldTitle !== title) {
      this.settings.removeCustomUaEntry(oldTitle)
    }
    this.settings.saveCustomUaEntry(new CustomUaEntry(title, ua))
    this.navPathStack.pop()
  }
}

@Builder
export function UaEditPageBuilder() {
  UaEditPage()
}
