import { EdgeStretch } from '../common/EdgeStretch'
import { showViaToastOptions } from '../components/ViaToast'
import { sloganText, AppSettings } from '../common/Settings'
import { showViaConfirm } from '../components/ViaConfirmDialog'
import { pasteboard } from '@kit.BasicServicesKit'
import { common, OpenLinkOptions, Want } from '@kit.AbilityKit'
import { TabStore } from '../common/TabStore'
import { PUBLIC_REPOSITORY_URL, UpdateChecker, UpdateInfo } from '../common/UpdateChecker'
import { consumeSearchTarget, SearchTargetHost } from '../common/SettingsSearchLocator'
import { AppBar, AppBarHeader } from '../components/AppBar'
import { SettingsPageMotion } from '../common/SettingsEdgeBack'

const PRIVACY_POLICY_URL: string = 'https://agreement-drcn.hispace.dbankcloud.cn/index.html?lang=zh&agreementId=2088394613189516032'
const CONTACT_EMAIL: string = 'jihuanyu417@126.com'
const QQ_GROUP_NUMBER: string = '1137069520'
const QQ_GROUP_JOIN_URL: string =
  `mqqapi://card/show_pslcard?src_type=internal&version=1&card_type=group&uin=${QQ_GROUP_NUMBER}`

@ComponentV2
export struct SettingsAboutPage {
  private tabStore: TabStore = TabStore.getInstance()
  private navPathStack: NavPathStack = new NavPathStack()
  private pageMotion: SettingsPageMotion = new SettingsPageMotion()
  private pageBar: AppBar = new AppBar()
  private pendingUpdate: Promise<UpdateInfo | null> | null = null

  private bindAppBar(): void {
    this.pageBar.apply({
      title: $r('app.string.about'),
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
    consumeSearchTarget(this.getUIContext(), params, host, 'searchScroll_SettingsAboutPage', 'searchRoot_SettingsAboutPage')
  }

  build() {
    NavDestination() {
      Column() {
        AppBarHeader({ bar: this.pageBar })
        Scroll(this.scroller) {
        Column() {
          // 点击应用图标检查更新，点击版本号展示应用标语。
          Column({ space: 0 }) {
            Stack() {
              Image($r('app.media.background'))
                .width(60)
                .height(60)
                .objectFit(ImageFit.Cover)
              Image($r('app.media.foreground'))
                .width(60)
                .height(60)
                .objectFit(ImageFit.Cover)
            }
            .width(60)
            .height(60)
            .borderRadius(12)
            .clip(true)
            .margin({ bottom: 12 })
            .onClick(() => {
              this.checkUpdate()
            })
            Text('Uia')
              .fontSize(16)
              .fontWeight(FontWeight.Bold)
              .fontColor($r('app.color.fg'))
              .maxLines(1)
            Text(this.getLocalVersionName())
              .fontSize(14)
              .fontColor($r('app.color.fg'))
              .margin({ top: 2 })
              .onClick(() => {
                showViaConfirm(this.getUIContext(), {
                  title: this.getLocalVersionName(),
                  message: sloganText(),
                  confirm: {
                    value: $r('app.string.confirm'),
                    action: () => {
                    }
                  }
                })
              })
          }
          .width('100%')
          .alignItems(HorizontalAlign.Center)
          .padding({ top: 24, bottom: 24 })

          this.AboutRow('检查更新', () => {
            this.checkUpdate()
          }, 'ssi_d_12')
          this.AboutQqGroupRow()
          this.AboutRow('通过邮件联系我', () => {
            this.copyEmail()
          }, 'ssi_d_13')
          this.AboutRow('隐私政策', () => {
            this.openLink(PRIVACY_POLICY_URL)
          }, 'ssi_d_3')
          this.AboutRow('开源许可协议', () => {
            this.navPathStack.pushPathByName('licensePage', '', true)
          }, 'ssi_d_1')
          this.AboutRow('仓库地址', () => {
            this.copyRepositoryUrl()
          })
          this.AboutValueRow('备案号', '无')
        }
        .width('100%')
        }
        .attributeModifier(this.edgeStretch)
        .width('100%')
        .layoutWeight(1)
        .align(Alignment.Top)
.id('searchScroll_SettingsAboutPage')
      }
      .width('100%')
      .height('100%')
    }
    .backgroundColor(AppSettings.getInstance().isShowSettingsBackground()
      ? Color.Transparent : $r('app.color.page_bg'))
    .hideTitleBar(true)
    .gestureModifier(this.pageMotion)
    .id('searchRoot_SettingsAboutPage')
    .overlay(this.HlBox(), { align: Alignment.TopStart })
    .translate({ x: this.pageMotion.x })
    .clipShape(this.pageMotion.clip)
    .customTransition(this.pageMotion.transition)
    .onReady((ctx: NavDestinationContext) => {
      this.navPathStack = ctx.pathStack
      this.pageMotion.attach(ctx, this.getUIContext())
      this.consumeTarget(typeof ctx.pathInfo.param === 'string' ? ctx.pathInfo.param : '')
      this.bindAppBar()
    })
    .onWillAppear(() => {
      this.bindAppBar()
    })
    .onShown(() => {
      this.bindAppBar()
    })
    .onWillHide(() => {
      this.pendingUpdate = null
    })
    .onDisAppear(() => {
      this.pageMotion.detach()
    })
  }

  private getLocalVersionName(): string {
    return UpdateChecker.getLocalVersion()?.versionName ?? ''
  }

  @Builder
  AboutRow(label: string, action: () => void, searchId: string = '') {
    Text(label)
      .fontSize(15)
      .fontColor($r('app.color.fg'))
      .maxLines(1)
      .width('100%')
      .padding({ left: 16, right: 16, top: 20, bottom: 20 })
      .onClick(() => {
        action()
      })
  }

  @Builder
  AboutValueRow(label: string, value: string, searchId: string = '') {
    Column() {
      Text(label)
        .fontSize(15)
        .fontColor($r('app.color.fg'))
        .maxLines(1)
      Text(value)
        .fontSize(13)
        .fontColor($r('app.color.fg_secondary'))
        .margin({ top: 2 })
    }
    .width('100%')
    .padding({ left: 16, right: 16, top: 20, bottom: 20 })
    .alignItems(HorizontalAlign.Start)
  }

  // QQ 群号右侧提供加入按钮，点击直接拉起 QQ 群聊
  @Builder
  AboutQqGroupRow() {
    Row() {
      Column() {
      Text('QQ 群组')
        .fontSize(15)
        .fontColor($r('app.color.fg'))
        .maxLines(1)
        Text(QQ_GROUP_NUMBER)
          .fontSize(13)
          .fontColor($r('app.color.fg_secondary'))
          .maxLines(1)
      }
      .layoutWeight(1)
      .alignItems(HorizontalAlign.Start)
      Button({ type: ButtonType.Capsule, stateEffect: true }) {
        Text($r('app.string.join_qq_group'))
          .fontSize(13)
          .fontColor(Color.White)
          .fontWeight(FontWeight.Medium)
          .maxLines(1)
      }
      .height(32)
      .padding({ left: 12, right: 12, top: 0, bottom: 0 })
      .backgroundColor($r('app.color.accent'))
      .onClick(() => {
        this.joinQqGroup()
      })
    }
    .width('100%')
    .padding({ left: 16, right: 16, top: 20, bottom: 20 })
    .alignItems(VerticalAlign.Center)
  }

  // 通过 QQ 应用链接直接打开群卡片；openLink 无匹配时退回隐式 Want
  private joinQqGroup(): void {
    const context = this.getUIContext().getHostContext() as common.UIAbilityContext
    const options: OpenLinkOptions = { appLinkingOnly: false }
    try {
      context.openLink(QQ_GROUP_JOIN_URL, options).catch(() => {
        context.startAbility({ uri: QQ_GROUP_JOIN_URL } as Want).catch(() => {
          this.showQqLaunchFail()
        })
      })
    } catch (error) {
      this.showQqLaunchFail()
    }
  }

  private showQqLaunchFail(): void {
    showViaToastOptions(this.getUIContext(), { message: '无法拉起 QQ，请确认已安装 QQ' })
  }

  private copyRepositoryUrl(): void {
    const data = pasteboard.createData(pasteboard.MIMETYPE_TEXT_PLAIN, PUBLIC_REPOSITORY_URL)
    pasteboard.getSystemPasteboard().setData(data).then(() => {
      showViaToastOptions(this.getUIContext(), { message: '已复制链接' })
    }).catch(() => {
      console.error('copy repository URL failed')
    })
  }

  // 当前标签加载链接，并退出设置页显示浏览器。
  private openLink(url: string): void {
    this.tabStore.navigate(url)
    this.navPathStack.clear()
  }

  // 通过邮件联系我 → 拉起邮件应用写信；
  // 鸿蒙无邮件应用时回退为复制邮箱并提示
  private copyEmail(): void {
    const context = this.getUIContext().getHostContext() as common.UIAbilityContext
    const want: Want = {
      action: 'ohos.want.action.sendToData',
      uri: `mailto:${CONTACT_EMAIL}`
    }
    try {
      context.startAbility(want).catch(() => {
        this.copyEmailToPasteboard()
      })
    } catch (error) {
      this.copyEmailToPasteboard()
    }
  }

  private copyEmailToPasteboard(): void {
    const data = pasteboard.createData(pasteboard.MIMETYPE_TEXT_PLAIN, CONTACT_EMAIL)
    pasteboard.getSystemPasteboard().setData(data).then(() => {
      showViaToastOptions(this.getUIContext(), { message: $r('app.string.email_copied') })
    }).catch(() => {
      console.error('copy email failed')
    })
  }

  private async checkUpdate(): Promise<void> {
    if (this.pendingUpdate !== null) {
      return
    }
    const pending = UpdateChecker.check()
    this.pendingUpdate = pending
    let update: UpdateInfo | null
    try {
      update = await pending
    } catch {
      if (this.pendingUpdate === pending) {
        this.pendingUpdate = null
        showViaToastOptions(this.getUIContext(), { message: $r('app.string.update_check_failed') })
      }
      return
    }
    if (this.pendingUpdate !== pending) {
      return
    }
    this.pendingUpdate = null
    if (update === null) {
      showViaToastOptions(this.getUIContext(), { message: $r('app.string.latest_version') })
      return
    }
    const url = update.url
    showViaConfirm(this.getUIContext(), {
      title: $r('app.string.new_version_available'),
      message: update.notes ? update.title + '\n\n' + update.notes : update.title,
      primaryButton: { value: $r('app.string.cancel') },
      secondaryButton: {
        value: $r('app.string.update_btn'),
        action: () => {
          this.openLink(url)
        }
      }
    })
  }
}

@Builder
export function SettingsAboutPageBuilder() {
  SettingsAboutPage()
}
