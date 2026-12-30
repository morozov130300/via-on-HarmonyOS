import { ImmersiveLight } from '../common/ImmersiveLight'
import { AppSettings } from '../common/Settings'
import { dialogTransition } from '../common/Transitions'
import { isValidRuleLine } from '../common/AdBlock'
import { AdBlocker } from '../common/AdBlocker'
import { AppBar, AppBarHeader } from '../components/AppBar'
import { SettingsPageMotion } from '../common/SettingsEdgeBack'
import { BusinessError } from '@kit.BasicServicesKit'
import { common } from '@kit.AbilityKit'
import { computeDialogWidthVp } from '../components/UiaDialogCard'
import { UiaDialogButton } from '../components/UiaDialogButton'

@ComponentV2
export struct RulesPage {
  private settings: AppSettings = AppSettings.getInstance()
  private navPathStack: NavPathStack = new NavPathStack()
  private pageMotion: SettingsPageMotion = new SettingsPageMotion()
  private pageBar: AppBar = new AppBar()
  @Local rulesDraft: string = ''
  @Local dirty: boolean = false
  @Local invalidLinesText: string = ''
  private helpDialogId: number = -1
  private unsavedDialogId: number = -1
  private invalidDialogId: number = -1

  aboutToAppear(): void {
    this.rulesDraft = this.settings.customRulesText
  }

  private bindAppBar(): void {
    this.pageBar.apply({
      title: $r('app.string.custom_rules'),
      rightText2: $r('app.string.orig_k9'),
      rightText: $r('app.string.save'),
      onBack: () => {
        this.navPathStack.pop()
      },
      onRight: () => {
        // 未改动直接退出；有改动走校验保存退出
        if (!this.dirty) {
          this.navPathStack.pop()
          return
        }
        this.validateSaveExit()
      },
      onRight2: () => {
        this.showHelp()
      }
    })
  }

  build() {
    NavDestination() {
      Column() {
        AppBarHeader({ bar: this.pageBar })
        // hint =「一个过滤规则一行。」，等宽字体，顶部对齐
        TextArea({ text: this.rulesDraft, placeholder: $r('app.string.orig_ot') })
          .fontSize(14)
          .fontColor($r('app.color.fg'))
          .fontFamily('monospace')
          .backgroundColor(Color.Transparent)
          .placeholderColor($r('app.color.fg_secondary'))
          .caretColor($r('app.color.accent'))
          .constraintSize({ minHeight: 200 })
          .width('100%')
          .layoutWeight(1)
          .padding({ left: 16, right: 16, top: 12 })
          .onChange((value: string) => {
            this.rulesDraft = value
            this.dirty = value !== this.settings.customRulesText
            this.bindAppBar()
          })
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
    .onBackPressed(() => {
      // 未改动放行；有改动弹未保存确认
      if (!this.dirty) {
        return false
      }
      this.showUnsaved()
      return true
    })
  }

  // 保存 + 非法行收集与警告
  private validateSaveExit(): void {
    this.doSave()
    const invalid: string[] = []
    const lines = this.rulesDraft.split('\n')
    for (let i = 0; i < lines.length; i++) {
      const line = lines[i]
      if (line !== '' && line.charAt(0) !== '!' && !isValidRuleLine(line)) {
        invalid.push(line)
      }
    }
    if (invalid.length > 0) {
      // 列表头部插入「下列规则格式不正确：」
      invalid.unshift('下列规则格式不正确：')
      this.invalidLinesText = invalid.join('\n')
      this.showInvalid()
      return
    }
    this.navPathStack.pop()
  }

  private doSave(): void {
    // 保存无 toast（写盘 + 重载）
    this.settings.setCustomRulesText(this.rulesDraft)
    AdBlocker.getInstance().refresh()
    this.dirty = false
    this.bindAppBar()
  }

  private showHelp(): void {
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.HelpDialog()
      },
      isModal: true,
      backgroundColor: ImmersiveLight.hostColor,
      systemMaterial: ImmersiveLight.current?.dialog,
      autoCancel: true,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.helpDialogId = dialogId
    }).catch((error: BusinessError) => {
      console.error(`open help dialog failed: ${error.message}`)
    })
  }

  private closeHelp(): void {
    if (this.helpDialogId < 0) {
      return
    }
    this.getUIContext().getPromptAction().closeCustomDialog(this.helpDialogId)
    this.helpDialogId = -1
  }

  private openHelpDoc(): void {
    const context = this.getUIContext().getHostContext() as common.UIAbilityContext | undefined
    this.closeHelp()
    if (context === undefined) {
      return
    }
    try {
      context.openLink('https://help.eyeo.com/en/adblockplus/how-to-write-filters')
    } catch (error) {
      console.error('open help doc failed')
    }
  }

  // 未保存退出确认弹窗
  private showUnsaved(): void {
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.UnsavedDialog()
      },
      isModal: true,
      backgroundColor: ImmersiveLight.hostColor,
      systemMaterial: ImmersiveLight.current?.dialog,
      autoCancel: false,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.unsavedDialogId = dialogId
    }).catch((error: BusinessError) => {
      console.error(`open unsaved dialog failed: ${error.message}`)
    })
  }

  private closeUnsaved(): void {
    if (this.unsavedDialogId < 0) {
      return
    }
    this.getUIContext().getPromptAction().closeCustomDialog(this.unsavedDialogId)
    this.unsavedDialogId = -1
  }

  // 非法行警告弹窗（确定后退出）
  private showInvalid(): void {
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.InvalidDialog()
      },
      isModal: true,
      backgroundColor: ImmersiveLight.hostColor,
      systemMaterial: ImmersiveLight.current?.dialog,
      autoCancel: false,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.invalidDialogId = dialogId
    }).catch((error: BusinessError) => {
      console.error(`open invalid dialog failed: ${error.message}`)
    })
  }

  private closeInvalid(): void {
    if (this.invalidDialogId < 0) {
      return
    }
    this.getUIContext().getPromptAction().closeCustomDialog(this.invalidDialogId)
    this.invalidDialogId = -1
  }

  @Builder
  UnsavedDialog() {
    Column({ space: 14 }) {
      Text($r('app.string.ai_unsaved_title'))
        .fontSize(16)
        .fontWeight(FontWeight.Bold)
        .fontColor($r('app.color.fg'))
        .maxLines(1)
        .textOverflow({ overflow: TextOverflow.Ellipsis })
        .width('100%')
        .padding({ left: 16, right: 16, top: 8, bottom: 8 })
        .margin({ bottom: 6 })
      Text($r('app.string.ai_unsaved_msg'))
        .fontSize(14)
        .fontColor($r('app.color.fg'))
        .width('100%')
      Row() {
        Blank().layoutWeight(1)
        UiaDialogButton({ label: $r('app.string.ai_save_and_exit'), onAction: () => {
          this.closeUnsaved()
          // 保存 + 非法行校验 + 退出
          this.validateSaveExit()
        } })
        UiaDialogButton({ label: $r('app.string.exit_app'), onAction: () => {
          this.closeUnsaved()
          // 不保存直接退出
          this.navPathStack.pop()
        } })
      }
      .width('100%')
      .margin({ top: 4 })
    }
    .width('100%')
    .padding({ top: 12, bottom: 12 })
    .backgroundColor(ImmersiveLight.innerColor($r('app.color.dialog_bg')))
    .borderRadius(18)
    .border({ width: 1, color: ImmersiveLight.innerColor($r('app.color.dialog_border')) })
    .transition(ImmersiveLight.current ? TransitionEffect.IDENTITY : dialogTransition())
  }

  @Builder
  InvalidDialog() {
    Column({ space: 14 }) {
      Text($r('app.string.orig_z_'))
        .fontSize(16)
        .fontWeight(FontWeight.Bold)
        .fontColor($r('app.color.fg'))
        .maxLines(1)
        .textOverflow({ overflow: TextOverflow.Ellipsis })
        .width('100%')
        .padding({ left: 16, right: 16, top: 8, bottom: 8 })
        .margin({ bottom: 6 })
      Text(this.invalidLinesText)
        .fontSize(14)
        .fontColor($r('app.color.fg'))
        .width('100%')
      Row() {
        Blank().layoutWeight(1)
        UiaDialogButton({ label: $r('app.string.confirm'), onAction: () => {
          this.closeInvalid()
          this.navPathStack.pop()
        } })
      }
      .width('100%')
      .margin({ top: 4 })
    }
    .width('100%')
    .padding({ top: 12, bottom: 12 })
    .backgroundColor(ImmersiveLight.innerColor($r('app.color.dialog_bg')))
    .borderRadius(18)
    .border({ width: 1, color: ImmersiveLight.innerColor($r('app.color.dialog_border')) })
    .transition(ImmersiveLight.current ? TransitionEffect.IDENTITY : dialogTransition())
  }

  @Builder
  HelpDialog() {
    Column({ space: 14 }) {
      Text($r('app.string.orig_k9'))
        .fontSize(16)
        .fontWeight(FontWeight.Bold)
        .fontColor($r('app.color.fg'))
        .maxLines(1)
        .textOverflow({ overflow: TextOverflow.Ellipsis })
        .width('100%')
        .padding({ left: 16, right: 16, top: 8, bottom: 8 })
        .margin({ bottom: 6 })
      Column({ space: 12 }) {
        Text('Uia 几乎支持所有的 Adblock Plus 规则。\n你可以这样拦截 example.com 的所有请求：\n||example.com^（或 example.com）')
          .fontSize(14)
          .fontColor($r('app.color.fg'))
        Text('通配符也是支持的，比如：\n||example.com/js/ads_*.js')
          .fontSize(14)
          .fontColor($r('app.color.fg'))
        Text('你也可以允许指定的请求，例如：\n@@||example.com^')
          .fontSize(14)
          .fontColor($r('app.color.fg'))
        Text('对于网页的元素，规则类似：\nexample.com###ad')
          .fontSize(14)
          .fontColor($r('app.color.fg'))
      }
      .width('100%')
      .alignItems(HorizontalAlign.Start)
      Row() {
        Blank().layoutWeight(1)
        UiaDialogButton({ label: $r('app.string.orig_m_'), onAction: () => {
          this.openHelpDoc()
        } })
        UiaDialogButton({ label: $r('app.string.confirm'), onAction: () => {
          this.closeHelp()
        } })
      }
      .width('100%')
      .margin({ top: 4 })
    }
    .width('100%')
    .padding({ top: 12, bottom: 12 })
    .backgroundColor(ImmersiveLight.innerColor($r('app.color.dialog_bg')))
    .borderRadius(18)
    .border({ width: 1, color: ImmersiveLight.innerColor($r('app.color.dialog_border')) })
    .transition(ImmersiveLight.current ? TransitionEffect.IDENTITY : dialogTransition())
  }
}

@Builder
export function RulesPageBuilder() {
  RulesPage()
}
