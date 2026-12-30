import { ImmersiveLight } from '../common/ImmersiveLight'
import { EdgeStretch } from '../common/EdgeStretch'
import { showViaToastOptions } from '../components/ViaToast'
import { showViaConfirm } from '../components/ViaConfirmDialog'
import { BusinessError } from '@kit.BasicServicesKit'
import { common } from '@kit.AbilityKit'
import { i18n } from '@kit.LocalizationKit'
import { CloudAction } from '../common/CloudPreferences'
import { AppSettings } from '../common/Settings'
import { dialogTransition } from '../common/Transitions'
import { SettingsPageMotion } from '../common/SettingsEdgeBack'
import { SyncOpMode, SyncResultError, WebDavSyncIssue, runWebDavSync } from '../common/BookmarkSync'
import { SettingNavRow, SettingCheckRow } from '../components/SettingRows'
import { consumeSearchTarget, SearchTargetHost } from '../common/SettingsSearchLocator'
import { AppBar, AppBarHeader } from '../components/AppBar'
import { computeDialogWidthVp } from '../components/UiaDialogCard'
import { UiaDialogButton } from '../components/UiaDialogButton'

const CLOUD_SPACE_LINK: string = 'hicloud://cloudDrive/getInfo?path=MainActivity'

@ComponentV2
export struct SyncPage {
  private settings: AppSettings = AppSettings.getInstance()
  private navPathStack: NavPathStack = new NavPathStack()
  private pageMotion: SettingsPageMotion = new SettingsPageMotion()
  private pageBar: AppBar = new AppBar()
  @Local syncing: boolean = false
  @Local mode: string = 'cloud'
  @Local working: boolean = false

  aboutToAppear(): void {
    this.mode = this.settings.syncMode
  }

  private bindAppBar(): void {
    this.pageBar.apply({
      title: $r('app.string.sync'),
      rightText: this.mode === 'cloud' ? 'WebDAV' : $r('app.string.orig_tm'),
      onBack: () => {
        this.navPathStack.pop()
      },
      onRight: () => {
        this.switchMode()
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
    consumeSearchTarget(this.getUIContext(), params, host, 'searchScroll_SyncPage', 'searchRoot_SyncPage')
  }

  build() {
    NavDestination() {
      Column() {
        AppBarHeader({ bar: this.pageBar })
        Scroll(this.scroller) {
          Column() {
            if (this.mode === 'cloud') {
              this.CloudPanel()
            } else {
              this.WebDavPanel()
            }
          }
          .width('100%')
        }
        .attributeModifier(this.edgeStretch)
        .width('100%')
        .layoutWeight(1)
        .align(Alignment.Top)
        .id('searchScroll_SyncPage')
      }
      .width('100%')
      .height('100%')
    }
    .backgroundColor($r('app.color.page_bg'))
    .hideTitleBar(true)
    .gestureModifier(this.pageMotion)
    .id('searchRoot_SyncPage')
    .overlay(this.HlBox(), { align: Alignment.TopStart })
    .translate({ x: this.pageMotion.x })
    .clipShape(this.pageMotion.clip)
    .customTransition(this.pageMotion.transition)
    .onReady((ctx: NavDestinationContext) => {
      this.navPathStack = ctx.pathStack
      this.pageMotion.attach(ctx, this.getUIContext())
      // 搜索定位：syncMode 0=云同步 1=WebDAV
      const param = typeof ctx.pathInfo.param === 'string' ? ctx.pathInfo.param : ''
      if (param !== '') {
        try {
          const obj = JSON.parse(param) as Record<string, string>
          if (obj.syncMode !== undefined) {
            this.mode = Number(obj.syncMode) === 0 ? 'cloud' : 'webdav'
          }
        } catch (e) {
        }
      }
      this.bindAppBar()
      this.consumeTarget(param)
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

  @Builder
  CloudPanel() {
    Column() {
      Text('书签、主页收藏、浏览历史和设置（含用户脚本、订阅和外观文件）可通过同一华为账号同步。')
        .fontSize(13)
        .fontColor($r('app.color.fg_secondary'))
        .width('100%')
        .padding({ left: 16, right: 16, top: 12, bottom: 12 })

      SettingNavRow({ rowLabel: '跳转到华为云空间', searchId: 'mark_via_settings_AccountFragment_4', rowValue: '在系统云空间中管理同步数据', onTapRow: () => {
        this.openCloudSpace()
      } })
      SettingNavRow({ rowLabel: '覆盖云空间', searchId: 'mark_via_settings_AccountFragment_5',
        rowValue: '用本地数据替换云空间中的数据', onTapRow: () => this.confirmOverwrite(CloudAction.Upload) })
      SettingNavRow({ rowLabel: '和云空间合并', searchId: 'mark_via_settings_AccountFragment_6',
        rowValue: '合并两端的更改，同时更新本地和云空间', onTapRow: () => this.syncNow(CloudAction.Sync) })
      SettingNavRow({ rowLabel: '从云空间恢复', searchId: 'mark_via_settings_AccountFragment_7',
        rowValue: '选择合并或覆盖本地数据', onTapRow: () => this.chooseRestore() })

      Column() {
        Text('说明')
          .fontSize(13)
          .fontColor($r('app.color.fg_secondary'))
          .width('100%')
          .padding({ left: 16, top: 16, bottom: 6 })
        Text('· 请在系统设置的云空间中开启本应用的同步开关。\n· 进入前台时自动合并，距上次成功至少 15 分钟。删除也会同步。\n· 密码不参与同步。')
          .fontSize(13)
          .fontColor($r('app.color.fg_secondary'))
          .width('100%')
          .padding({ left: 16, right: 16 })
          .lineHeight(22)
      }
      .width('100%')
    }
    .width('100%')
  }

  @Builder
  WebDavPanel() {
    Column() {
      SettingNavRow({ rowLabel: '服务器地址', searchId: 'mark_via_syncing_SyncingFragment_2', rowValue: this.settings.webdavUrl === '' ? '未设置' : this.settings.webdavUrl, onTapRow: () => {
        this.editField('webdav_url')
      } })
      SettingNavRow({ rowLabel: '服务器路径', rowValue: this.settings.webdavPath === '' ? '/Via' : this.settings.webdavPath, onTapRow: () => {
        this.editField('webdav_path')
      } })
      SettingNavRow({ rowLabel: '账号', searchId: 'mark_via_syncing_SyncingFragment_3', rowValue: this.settings.webdavUser === '' ? '未设置' : this.settings.webdavUser, onTapRow: () => {
        this.editField('webdav_user')
      } })
      SettingNavRow({ rowLabel: $r('app.string.orig_ke'), rowValue: this.settings.webdavPwd === '' ? '未设置' : '已设置', onTapRow: () => {
        this.editField('webdav_pwd')
      } })
      SettingNavRow({ rowLabel: 'Digest 认证', rowValue: this.settings.webdavDigestAuth ? '开启' : '关闭', onTapRow: () => {
        this.settings.setWebdavDigestAuth(!this.settings.webdavDigestAuth)
      } })
      SettingCheckRow({ rowLabel: $r('app.string.auto_sync'), searchId: 'webdav_auto', isChecked: this.settings.webdavAutoSync, onCheckRow: (isOn: boolean) => {
        this.settings.setWebdavAutoSync(isOn)
      } })
      SettingNavRow({ rowLabel: $r('app.string.sync_data'), searchId: 'webdav_data', rowValue: this.syncDataSummary(), onTapRow: () => {
        this.openDataSelectDialog()
      } })
      SettingNavRow({ rowLabel: $r('app.string.sync_manually'), searchId: 'mark_via_syncing_SyncingFragment_4', rowValue: this.manualSyncStatus(), onTapRow: () => {
        this.openManualSyncDialog()
      } })
    }
    .width('100%')
  }

  private switchMode(): void {
    this.mode = this.mode === 'cloud' ? 'webdav' : 'cloud'
    this.bindAppBar()
    this.settings.setSyncMode(this.mode)
  }

  private openCloudSpace(): void {
    try {
      const context = this.getUIContext().getHostContext() as common.UIAbilityContext
      context.openLink(CLOUD_SPACE_LINK, { appLinkingOnly: false })
        .catch((error: BusinessError) => {
          console.error(`open cloud space failed: ${error.message}`)
        })
    } catch (error) {
      console.error('open cloud space link failed')
    }
  }

  private chooseRestore(): void {
    if (this.syncing) {
      return
    }
    showViaConfirm(this.getUIContext(), {
      title: '从云空间恢复',
      message: '合并会保留仅在本地的数据，冲突时采用云端版本。本次恢复不会上传。',
      primaryButton: { value: '合并本地数据', action: () => this.syncNow(CloudAction.RestoreMerge) },
      secondaryButton: { value: '覆盖本地数据', action: () => this.confirmOverwrite(CloudAction.RestoreReplace) }
    })
  }

  private confirmOverwrite(action: CloudAction): void {
    if (this.syncing) {
      return
    }
    const upload = action === CloudAction.Upload
    showViaConfirm(this.getUIContext(), {
      title: action,
      message: upload ? '云空间现有数据将被本地数据替换，仅在云端的数据会被删除。确定覆盖吗？' :
        '本地书签、主页收藏、历史和同步范围内的设置将被云端数据替换，仅在本地的数据会被删除。确定覆盖吗？',
      primaryButton: { value: $r('app.string.cancel') },
      secondaryButton: { value: '覆盖', action: () => this.syncNow(action) }
    })
  }

  private async syncNow(action: CloudAction): Promise<void> {
    if (this.syncing) {
      return
    }
    this.syncing = true
    this.cloudAction = action
    this.showCloudSyncProgress()
    let message = action + '完成'
    try {
      await this.settings.cloudSyncNow(action)
    } catch (error) {
      const reason = (error as Error).message
      message = reason.startsWith('云空间') ? reason : action + '失败，请检查网络、云空间开关和附件后重试。'
    } finally {
      this.syncing = false
      this.closeCloudSyncProgress()
    }
    this.showCloudSyncResult(message)
  }

  @Local cloudAction: CloudAction = CloudAction.Sync
  @Local cloudProgressDialogId: number = -1
  @Local cloudResultDialogId: number = -1

  private showCloudSyncProgress(): void {
    if (this.cloudProgressDialogId >= 0) {
      return
    }
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.CloudSyncProgressDialog()
      },
      isModal: true,
      backgroundColor: ImmersiveLight.hostColor,
      systemMaterial: ImmersiveLight.current?.dialog,
      autoCancel: false,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.cloudProgressDialogId = dialogId
      if (!this.syncing) {
        this.closeCloudSyncProgress()
      }
    }).catch((error: BusinessError) => {
      console.error(`open cloud sync progress failed: ${error.message}`)
    })
  }

  private closeCloudSyncProgress(): void {
    if (this.cloudProgressDialogId < 0) {
      return
    }
    this.getUIContext().getPromptAction().closeCustomDialog(this.cloudProgressDialogId)
    this.cloudProgressDialogId = -1
  }

  @Builder
  CloudSyncProgressDialog() {
    Column({ space: 16 }) {
      LoadingProgress()
        .width(36)
        .height(36)
        .color($r('app.color.fg_secondary'))
      Text(this.cloudAction + '…')
        .fontSize(14)
        .fontColor($r('app.color.fg'))
    }
    .width('100%')
    .padding({ top: 24, bottom: 24 })
    .backgroundColor(ImmersiveLight.innerColor($r('app.color.dialog_bg')))
    .borderRadius(18)
    .border({ width: 1, color: ImmersiveLight.innerColor($r('app.color.dialog_border')) })
    .transition(ImmersiveLight.current ? TransitionEffect.IDENTITY : dialogTransition())
  }

  private showCloudSyncResult(message: string): void {
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.CloudSyncResultDialog(message)
      },
      isModal: true,
      backgroundColor: ImmersiveLight.hostColor,
      systemMaterial: ImmersiveLight.current?.dialog,
      autoCancel: false,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.cloudResultDialogId = dialogId
    }).catch((error: BusinessError) => {
      console.error(`open cloud sync result failed: ${error.message}`)
    })
  }

  @Builder
  CloudSyncResultDialog(message: string) {
    Column({ space: 12 }) {
      Text(this.cloudAction)
        .fontSize(16)
        .fontWeight(FontWeight.Bold)
        .fontColor($r('app.color.fg'))
        .width('100%')
        .padding({ left: 20, right: 20, top: 24 })
      Text(message)
        .fontSize(14)
        .fontColor($r('app.color.fg_secondary'))
        .width('100%')
        .padding({ left: 20, right: 20 })
      Row() {
        UiaDialogButton({ label: $r('app.string.confirm'), onAction: () => {
          if (this.cloudResultDialogId >= 0) {
            this.getUIContext().getPromptAction().closeCustomDialog(this.cloudResultDialogId)
            this.cloudResultDialogId = -1
          }
        } })
      }
      .justifyContent(FlexAlign.End)
      .padding({ left: 20, right: 20, bottom: 16 })
    }
    .width('100%')
    .backgroundColor(ImmersiveLight.innerColor($r('app.color.dialog_bg')))
    .borderRadius(18)
    .border({ width: 1, color: ImmersiveLight.innerColor($r('app.color.dialog_border')) })
    .transition(ImmersiveLight.current ? TransitionEffect.IDENTITY : dialogTransition())
  }

  @Local fieldDraft: string = ''
  private fieldDialogId: number = -1

  private editField(fieldKey: string): void {
    if (fieldKey === 'webdav_url') {
      this.fieldDraft = this.settings.webdavUrl
    } else if (fieldKey === 'webdav_path') {
      this.fieldDraft = this.settings.webdavPath
    } else if (fieldKey === 'webdav_user') {
      this.fieldDraft = this.settings.webdavUser
    } else {
      this.fieldDraft = this.settings.webdavPwd
    }
    const promptAction = this.getUIContext().getPromptAction()
    promptAction.openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.FieldDialog(fieldKey)
      },
      isModal: true,
      backgroundColor: ImmersiveLight.hostColor,
      systemMaterial: ImmersiveLight.current?.dialog,
      autoCancel: true,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.fieldDialogId = dialogId
    }).catch((error: BusinessError) => {
      console.error(`open webdav field dialog failed: ${error.message}`)
    })
  }

  @Builder
  FieldDialog(fieldKey: string) {
    Column({ space: 16 }) {
      Text(this.fieldTitle(fieldKey))
        .fontSize(16)
        .fontWeight(FontWeight.Bold)
        .width('100%')
        .padding({ left: 16, right: 16, top: 8, bottom: 8 })
        .margin({ bottom: 6 })
      Row() {
        TextInput({
          placeholder: fieldKey === 'webdav_url' ? 'https://example.com/dav' : '',
          text: this.fieldDraft
        })
          .type(fieldKey === 'webdav_pwd' ? InputType.Password : InputType.Normal)
          .showPasswordIcon(fieldKey === 'webdav_pwd')
          .width('100%')
          .height(44)
          .fontSize(14)
          .onChange((value: string) => {
            this.fieldDraft = value
          })
      }
      .width('100%')
      .padding({ left: 16, right: 16 })
      Row() {
        Blank().layoutWeight(1)
        UiaDialogButton({ label: $r('app.string.cancel'), onAction: () => {
          this.closeFieldDialog()
        } })
        UiaDialogButton({ label: $r('app.string.confirm'), onAction: () => {
          this.saveField(fieldKey)
          this.closeFieldDialog()
        } })
      }
      .width('100%')
    }
    .width('100%')
    .padding({ top: 12, bottom: 12 })
    .backgroundColor(ImmersiveLight.innerColor($r('app.color.dialog_bg')))
    .borderRadius(18)
    .border({ width: 1, color: ImmersiveLight.innerColor($r('app.color.dialog_border')) })
    .transition(ImmersiveLight.current ? TransitionEffect.IDENTITY : dialogTransition())
  }

  private fieldTitle(fieldKey: string): string {
    if (fieldKey === 'webdav_url') {
      return '服务器地址'
    }
    if (fieldKey === 'webdav_user') {
      return '账号'
    }
    if (fieldKey === 'webdav_path') {
      return '服务器路径'
    }
    return '密码'
  }

  private saveField(fieldKey: string): void {
    const value = this.fieldDraft.trim()
    if (fieldKey === 'webdav_url') {
      this.settings.setWebdavUrl(value)
    } else if (fieldKey === 'webdav_path') {
      this.settings.setWebdavPath(value)
    } else if (fieldKey === 'webdav_user') {
      this.settings.setWebdavUser(value)
    } else {
      this.settings.setWebdavPwd(this.fieldDraft)
    }
  }

  private closeFieldDialog(): void {
    if (this.fieldDialogId < 0) {
      return
    }
    this.getUIContext().getPromptAction().closeCustomDialog(this.fieldDialogId)
    this.fieldDialogId = -1
  }

  // WebDAV 同步交互。

  private resString(res: Resource): string {
    const context = this.getUIContext().getHostContext() as common.Context | undefined
    return context === undefined ? '' : context.resourceManager.getStringSync(res.id)
  }

  private formatTime(ms: number): string {
    if (ms <= 0) {
      return this.resString($r('app.string.unknown_time'))
    }
    const lang = i18n.System.getSystemLanguage()
    return new Intl.DateTimeFormat(lang, {
      year: 'numeric', month: 'short', day: 'numeric', hour: '2-digit', minute: '2-digit'
    }).format(new Date(ms))
  }

  private syncDataSummary(): ResourceStr {
    const flags = this.settings.webdavSyncFlags
    const parts: string[] = []
    if ((flags & 16) !== 0) {
      parts.push(this.resString($r('app.string.sync_data_bookmarks')))
    }
    if ((flags & 64) !== 0) {
      parts.push(this.resString($r('app.string.sync_data_home_favorites')))
    }
    if ((flags & 32) !== 0) {
      parts.push(this.resString($r('app.string.sync_data_settings')))
    }
    if (parts.length === 0) {
      return $r('app.string.sync_data_none')
    }
    return parts.join('、')
  }

  private manualSyncStatus(): ResourceStr {
    if (this.working) {
      return ''
    }
    if (!this.settings.webdavConfigured()) {
      return $r('app.string.webdav_no_configuration')
    }
    if (this.settings.webdavLastSyncTime <= 0) {
      return $r('app.string.webdav_never_synced')
    }
    return $r('app.string.webdav_synced_at', this.formatTime(this.settings.webdavLastSyncTime))
  }

  @Local dataDialogId: number = -1
  @Local dataDraftFav: boolean = false
  @Local dataDraftBk: boolean = false
  @Local dataDraftSet: boolean = false

  private openDataSelectDialog(): void {
    const flags = this.settings.webdavSyncFlags
    this.dataDraftFav = (flags & 64) !== 0
    this.dataDraftBk = (flags & 16) !== 0
    this.dataDraftSet = (flags & 32) !== 0
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.DataSelectDialog()
      },
      isModal: true,
      backgroundColor: ImmersiveLight.hostColor,
      systemMaterial: ImmersiveLight.current?.dialog,
      autoCancel: true,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.dataDialogId = dialogId
    }).catch((error: BusinessError) => {
      console.error(`open sync data dialog failed: ${error.message}`)
    })
  }

  private closeDataDialog(): void {
    if (this.dataDialogId < 0) {
      return
    }
    this.getUIContext().getPromptAction().closeCustomDialog(this.dataDialogId)
    this.dataDialogId = -1
  }

  @Builder
  DataSelectDialog() {
    Column({ space: 8 }) {
      Text($r('app.string.sync_data'))
        .fontSize(16)
        .fontWeight(FontWeight.Bold)
        .width('100%')
        .padding({ left: 16, right: 16, top: 12, bottom: 4 })
      SettingCheckRow({ rowLabel: $r('app.string.sync_data_bookmarks'), isChecked: this.dataDraftBk, onCheckRow: (isOn: boolean) => {
        this.dataDraftBk = isOn
      } })
      SettingCheckRow({ rowLabel: $r('app.string.sync_data_home_favorites'), isChecked: this.dataDraftFav, onCheckRow: (isOn: boolean) => {
        this.dataDraftFav = isOn
      } })
      SettingCheckRow({ rowLabel: $r('app.string.sync_data_settings'), isChecked: this.dataDraftSet, onCheckRow: (isOn: boolean) => {
        this.dataDraftSet = isOn
      } })
      Row() {
        Blank().layoutWeight(1)
        UiaDialogButton({ label: $r('app.string.cancel'), onAction: () => {
          this.closeDataDialog()
        } })
        UiaDialogButton({ label: $r('app.string.confirm'), onAction: () => {
          this.settings.setWebdavSyncFlags((this.dataDraftBk ? 16 : 0) | (this.dataDraftSet ? 32 : 0) |
            (this.dataDraftFav ? 64 : 0))
          this.closeDataDialog()
        } })
      }
      .width('100%')
      .padding({ top: 4 })
    }
    .width('100%')
    .padding({ top: 12, bottom: 12 })
    .backgroundColor(ImmersiveLight.innerColor($r('app.color.dialog_bg')))
    .borderRadius(18)
    .border({ width: 1, color: ImmersiveLight.innerColor($r('app.color.dialog_border')) })
    .transition(ImmersiveLight.current ? TransitionEffect.IDENTITY : dialogTransition())
  }

  @Local manualDialogId: number = -1

  private openManualSyncDialog(): void {
    if (this.working) {
      return
    }
    if (!this.settings.webdavConfigured()) {
      showViaToastOptions(this.getUIContext(), { message: $r('app.string.webdav_not_configured')})
      return
    }
    if ((this.settings.webdavSyncFlags & (16 | 32 | 64)) === 0) {
      showViaToastOptions(this.getUIContext(), { message: $r('app.string.webdav_not_configured')})
      return
    }
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.ManualSyncDialog()
      },
      isModal: true,
      backgroundColor: ImmersiveLight.hostColor,
      systemMaterial: ImmersiveLight.current?.dialog,
      autoCancel: true,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.manualDialogId = dialogId
    }).catch((error: BusinessError) => {
      console.error(`open manual sync dialog failed: ${error.message}`)
    })
  }

  private closeManualDialog(): void {
    if (this.manualDialogId < 0) {
      return
    }
    this.getUIContext().getPromptAction().closeCustomDialog(this.manualDialogId)
    this.manualDialogId = -1
  }

  @Builder
  ManualSyncDialog() {
    Column({ space: 8 }) {
      Text($r('app.string.sync_manually'))
        .fontSize(16)
        .fontWeight(FontWeight.Bold)
        .width('100%')
        .padding({ left: 16, right: 16, top: 12, bottom: 4 })
      Text($r('app.string.webdav_overwrite_remote'))
        .fontSize(14)
        .fontColor($r('app.color.fg'))
        .width('100%')
        .padding({ left: 16, right: 16, top: 14, bottom: 14 })
        .onClick(() => {
          this.closeManualDialog()
          showViaConfirm(this.getUIContext(), {
            title: $r('app.string.sync'),
            message: $r('app.string.webdav_confirm_upload'),
            primaryButton: {
              value: $r('app.string.cancel'),
              action: () => {
              }
            },
            secondaryButton: {
              value: $r('app.string.confirm'),
              action: () => {
                this.runSync(SyncOpMode.PUSH, null)
              }
            }
          })
        })
      Divider().strokeWidth(0.5).color($r('app.color.dialog_border')).margin({ left: 16, right: 16 })
      Text($r('app.string.webdav_overwrite_local'))
        .fontSize(14)
        .fontColor($r('app.color.fg'))
        .width('100%')
        .padding({ left: 16, right: 16, top: 14, bottom: 14 })
        .onClick(() => {
          this.closeManualDialog()
          showViaConfirm(this.getUIContext(), {
            title: $r('app.string.sync'),
            message: $r('app.string.webdav_confirm_download'),
            primaryButton: {
              value: $r('app.string.cancel'),
              action: () => {
              }
            },
            secondaryButton: {
              value: $r('app.string.confirm'),
              action: () => {
                this.runSync(SyncOpMode.PULL, null)
              }
            }
          })
        })
      Divider().strokeWidth(0.5).color($r('app.color.dialog_border')).margin({ left: 16, right: 16 })
      Text($r('app.string.webdav_merge_data'))
        .fontSize(14)
        .fontColor($r('app.color.fg'))
        .width('100%')
        .padding({ left: 16, right: 16, top: 14, bottom: 14 })
        .onClick(() => {
          this.closeManualDialog()
          this.runSync(SyncOpMode.SYNC, null)
        })
    }
    .width('100%')
    .padding({ top: 12, bottom: 16 })
    .backgroundColor(ImmersiveLight.innerColor($r('app.color.dialog_bg')))
    .borderRadius(18)
    .border({ width: 1, color: ImmersiveLight.innerColor($r('app.color.dialog_border')) })
    .transition(ImmersiveLight.current ? TransitionEffect.IDENTITY : dialogTransition())
  }

  private runSync(mode: SyncOpMode, retry: SyncResultError | null): void {
    if (this.working) {
      return
    }
    this.working = true
    runWebDavSync(mode, this.settings.webdavSyncFlags, retry).then((report) => {
      this.working = false
      if (report.conflict !== null) {
        this.conflictIssues = report.issues.map((issue: WebDavSyncIssue): string => this.issueText(issue)).join('\n')
        this.openConflictDialog(report.conflict)
        return
      }
      if (report.issues.length > 0) {
        if (retry !== null && report.issues.some((issue: WebDavSyncIssue): boolean => issue.code === 302)) {
          showViaToastOptions(this.getUIContext(), { message: $r('app.string.webdav_conflict_changed')})
          return
        }
        this.showErrorDialog(report.issues, report.succeeded > 0)
        return
      }
      if (retry !== null) {
        showViaToastOptions(this.getUIContext(), { message: $r('app.string.webdav_bookmarks_updated')})
      } else {
        showViaToastOptions(this.getUIContext(), { message: $r('app.string.webdav_sync_done')})
      }
    }).catch((error: BusinessError) => {
      this.working = false
      console.error(`webdav sync failed: ${error.message}`)
      showViaToastOptions(this.getUIContext(), { message: $r('app.string.webdav_sync_failed')})
    })
  }

  private issueText(issue: WebDavSyncIssue): string {
    if (issue.directMessage) {
      return issue.message
    }
    if (issue.code === 101) {
      return this.resString($r('app.string.webdav_err_merge_prefix')).replace('%1$s', issue.message)
    }
    if (issue.code === 201) {
      return this.resString($r('app.string.webdav_err_push_prefix')).replace('%1$s', issue.message)
    }
    if (issue.code === 301) {
      return this.resString($r('app.string.webdav_err_pull_prefix')).replace('%1$s', issue.message)
    }
    return issue.message
  }

  @Local errorDialogId: number = -1
  @Local errorText: string = ''
  @Local partialFailure: boolean = false

  private showErrorDialog(issues: WebDavSyncIssue[], partial: boolean): void {
    this.partialFailure = partial
    const lines: string[] = []
    for (let i = 0; i < issues.length; i++) {
      lines.push(this.issueText(issues[i]))
    }
    this.errorText = lines.join('\n')
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.ErrorDialog()
      },
      isModal: true,
      backgroundColor: ImmersiveLight.hostColor,
      systemMaterial: ImmersiveLight.current?.dialog,
      autoCancel: true,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.errorDialogId = dialogId
    }).catch((error: BusinessError) => {
      console.error(`open sync error dialog failed: ${error.message}`)
    })
  }

  private closeErrorDialog(): void {
    if (this.errorDialogId < 0) {
      return
    }
    this.getUIContext().getPromptAction().closeCustomDialog(this.errorDialogId)
    this.errorDialogId = -1
  }

  @Builder
  ErrorDialog() {
    Column({ space: 16 }) {
      Text(this.partialFailure ? $r('app.string.webdav_failure_partial') : $r('app.string.webdav_sync_failed'))
        .fontSize(16)
        .fontWeight(FontWeight.Bold)
        .width('100%')
        .padding({ left: 16, right: 16, top: 12, bottom: 8 })
      Text(this.errorText)
        .fontSize(14)
        .fontColor($r('app.color.fg'))
        .width('100%')
        .padding({ left: 16, right: 16 })
      Row() {
        Blank().layoutWeight(1)
        UiaDialogButton({ label: $r('app.string.confirm'), onAction: () => {
          this.closeErrorDialog()
        } })
      }
      .width('100%')
    }
    .width('100%')
    .padding({ top: 12, bottom: 12 })
    .backgroundColor(ImmersiveLight.innerColor($r('app.color.dialog_bg')))
    .borderRadius(18)
    .border({ width: 1, color: ImmersiveLight.innerColor($r('app.color.dialog_border')) })
    .transition(ImmersiveLight.current ? TransitionEffect.IDENTITY : dialogTransition())
  }

  @Local conflictDialogId: number = -1
  @Local conflictTime: string = ''
  @Local conflictIssues: string = ''

  private openConflictDialog(conflict: SyncResultError): void {
    this.conflictTime = this.formatTime(conflict.remoteTime)
    this.conflictError = conflict
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.ConflictDialog()
      },
      isModal: false,
      backgroundColor: ImmersiveLight.hostColor,
      systemMaterial: ImmersiveLight.current?.dialog,
      autoCancel: false,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.conflictDialogId = dialogId
    }).catch((error: BusinessError) => {
      console.error(`open conflict dialog failed: ${error.message}`)
    })
  }

  private closeConflictDialog(): void {
    if (this.conflictDialogId < 0) {
      return
    }
    this.getUIContext().getPromptAction().closeCustomDialog(this.conflictDialogId)
    this.conflictDialogId = -1
  }

  @Local conflictError: SyncResultError | null = null

  @Builder
  ConflictDialog() {
    Column({ space: 16 }) {
      Text($r('app.string.webdav_bookmark_conflict'))
        .fontSize(16)
        .fontWeight(FontWeight.Bold)
        .width('100%')
        .padding({ left: 16, right: 16, top: 12, bottom: 8 })
      if (this.conflictIssues !== '') {
        Text(this.conflictIssues)
          .fontSize(14)
          .fontColor($r('app.color.fg'))
          .width('100%')
          .padding({ left: 16, right: 16 })
      }
      Text($r('app.string.webdav_conflict_choose', this.conflictTime))
        .fontSize(14)
        .fontColor($r('app.color.fg'))
        .width('100%')
        .padding({ left: 16, right: 16 })
      Row() {
        UiaDialogButton({ label: $r('app.string.cancel'), onAction: () => {
          this.closeConflictDialog()
        } })
        Blank().layoutWeight(1)
        UiaDialogButton({ label: $r('app.string.webdav_conflict_cloud'), onAction: () => {
          const err = this.conflictError
          this.closeConflictDialog()
          if (err !== null) {
            this.runSync(SyncOpMode.PULL, err)
          }
        } })
        UiaDialogButton({ label: $r('app.string.webdav_conflict_local'), onAction: () => {
          const err = this.conflictError
          this.closeConflictDialog()
          if (err !== null) {
            this.runSync(SyncOpMode.PUSH, err)
          }
        } })
      }
      .width('100%')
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
export function SyncPageBuilder() {
  SyncPage()
}
