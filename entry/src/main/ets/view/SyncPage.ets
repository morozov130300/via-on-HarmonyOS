import { TOAST_SHORT, TOAST_MEDIUM } from '../common/ToastDuration'
import { showViaConfirm } from '../components/ViaConfirmDialog'
import { BusinessError } from '@kit.BasicServicesKit'
import { common } from '@kit.AbilityKit'
import { BrowserDb } from '../common/Database'
import { AppSettings } from '../common/Settings'
import { dialogTransition } from '../common/Transitions'
import { buildNavSlide } from './PageTransitions'
import { SettingsEdgeBackTracker } from '../common/SettingsEdgeBack'
import { VIEW_DRAG_CURVE } from '../common/SwipeBackGesture'
import { WebDavClient } from '../common/WebDav'
import { SettingNavRow } from '../components/SettingRows'
import { consumeSearchTarget, SearchTargetHost } from '../common/SettingsSearchLocator'
import { AppBar, AppBarSpacer } from '../components/AppBar'
import { computeDialogWidthVp } from '../components/UiaDialogCard'
import { UiaDialogButton } from '../components/UiaDialogButton'

const CLOUD_SPACE_LINK: string = 'hicloud://cloudDrive/getInfo?path=MainActivity'

@ComponentV2
export struct SyncPage {
  private db: BrowserDb = BrowserDb.getInstance()
  private settings: AppSettings = AppSettings.getInstance()
  private navPathStack: NavPathStack = new NavPathStack()
  private settingsEdgeBackTracker: SettingsEdgeBackTracker = new SettingsEdgeBackTracker()
  // 左右推入转场：本页横向偏移由转场 delegate 驱动
  @Local slideOffset: string = '0'
  @Local syncing: boolean = false
  @Local mode: string = 'cloud'
  @Local working: boolean = false

  aboutToAppear(): void {
    this.mode = this.settings.syncMode
  }

  private bindAppBar(): void {
    AppBar.show({
      title: $r('app.string.sync'),
      rightText: this.mode === 'cloud' ? 'WebDAV' : $r('app.string.orig_tm'),
      onBack: () => {
        this.navPathStack.pop()
      },
      onRight: () => {
        this.switchMode()
      }
    }, this)
  }

  private scroller: Scroller = new Scroller()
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
    consumeSearchTarget(this.getUIContext(), params, host)
  }

  build() {
    NavDestination() {
      Column() {
        AppBarSpacer()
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
        .width('100%')
        .layoutWeight(1)
        .align(Alignment.Top)
      }
      .width('100%')
      .height('100%')
    }
    .backgroundColor($r('app.color.page_bg'))
    .hideTitleBar(true)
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
        // 未提交：按 b0/d 的结算时长与五次方曲线回弹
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
    .id('searchRoot')
    .overlay(this.HlBox(), { align: Alignment.TopStart })
    .translate({ x: this.slideOffset })
    // 转场时长 220ms、accelerate_decelerate，改用鸿蒙原生 NavDestination 转场接口
    .customTransition((operation: NavigationOperation, isEnter: boolean):
      Array<NavDestinationTransition> | undefined => {
      return buildNavSlide(operation, isEnter, (value: string): void => {
        this.slideOffset = value
      })
    })
    .onReady((ctx: NavDestinationContext) => {
      this.navPathStack = ctx.pathStack
      this.bindAppBar()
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
      this.consumeTarget(param)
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

  @Builder
  CloudPanel() {
    Column() {
      Text('书签、历史与设置将通过华为云空间在登录同一华为账号的设备间自动同步。')
        .fontSize(13)
        .fontColor($r('app.color.fg_secondary'))
        .width('100%')
        .padding({ left: 16, right: 16, top: 12, bottom: 12 })

      SettingNavRow({ rowLabel: '跳转到华为云空间', searchId: 'mark_via_settings_AccountFragment_4', rowValue: '在系统云空间中管理同步数据', onTapRow: () => {
        this.openCloudSpace()
      } })
      SettingNavRow({ rowLabel: '立即备份', rowValue: this.syncing ? '正在同步…' : '手动同步书签、历史与设置', searchId: 'mark_via_settings_AccountFragment_5', onTapRow: () => {
        this.syncNow()
      } })

      Column() {
        Text('说明')
          .fontSize(13)
          .fontColor($r('app.color.fg_secondary'))
          .width('100%')
          .padding({ left: 16, top: 16, bottom: 6 })
        Text('· 需 HarmonyOS 6.1 及以上版本，并在"设置-云空间"中开启本应用的同步开关\n· 设置冲突时以较新的修改为准\n· 密码由系统密码保险箱保护，不参与同步')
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
      SettingNavRow({ rowLabel: '立即备份', rowValue: this.working ? '正在备份…' : '上传书签、历史与设置到 WebDAV 服务器', searchId: 'mark_via_syncing_SyncingFragment_4', onTapRow: () => {
        this.webdavBackup()
      } })
      SettingNavRow({ rowLabel: $r('app.string.read_aloud_resume'), searchId: 'mark_via_syncing_SyncingFragment_5', rowValue: '从 WebDAV 服务器下载并合并到本地数据', onTapRow: () => {
        this.webdavRestore()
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

  private syncNow(): void {
    if (this.syncing) {
      return
    }
    this.syncing = true
    this.db.cloudSyncNow().then(() => {
      this.syncing = false
      this.getUIContext().getPromptAction().showToast({ message: $r('app.string.sync_done'), duration: TOAST_SHORT })
    }).catch(() => {
      this.syncing = false
      this.getUIContext().getPromptAction().showToast({ message: $r('app.string.sync_failed'), duration: TOAST_SHORT })
    })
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
      backgroundColor: Color.Transparent,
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
    .backgroundColor($r('app.color.dialog_bg'))
    .borderRadius(18)
    .border({ width: 1, color: $r('app.color.dialog_border') })
    .transition(dialogTransition())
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

  private webdavBackup(): void {
    if (this.working) {
      return
    }
    if (this.settings.webdavUrl.trim() === '') {
      this.getUIContext().getPromptAction().showToast({ message: $r('app.string.webdav_not_configured'), duration: TOAST_SHORT })
      return
    }
    this.working = true
    WebDavClient.getInstance().backup().then(() => {
      this.working = false
      this.getUIContext().getPromptAction().showToast({ message: $r('app.string.backup_done'), duration: TOAST_SHORT })
    }).catch((error: BusinessError) => {
      this.working = false
      console.error(`webdav backup failed: ${error.message}`)
      // 远端备份比本地新：拒绝覆盖（新者胜），提示先从云端恢复
      if (`${error.message}`.indexOf('webdav remote newer') >= 0) {
        this.getUIContext().getPromptAction().showToast({ message: '云端备份比本地新，请先恢复云端再备份', duration: TOAST_MEDIUM })
        return
      }
      this.getUIContext().getPromptAction().showToast({ message: $r('app.string.backup_failed'), duration: TOAST_SHORT })
    })
  }

  private webdavRestore(): void {
    if (this.working) {
      return
    }
    if (this.settings.webdavUrl.trim() === '') {
      this.getUIContext().getPromptAction().showToast({ message: $r('app.string.webdav_not_configured'), duration: TOAST_SHORT })
      return
    }
    showViaConfirm(this.getUIContext(), {
      title: $r('app.string.read_aloud_resume'),
      message: '将从 WebDAV 服务器下载数据并合并到当前书签、历史与设置',
      primaryButton: {
        value: $r('app.string.cancel'),
        action: () => {
        }
      },
      secondaryButton: {
        value: $r('app.string.confirm'),
        action: () => {
          this.working = true
          WebDavClient.getInstance().restore().then(() => {
            this.working = false
            this.getUIContext().getPromptAction().showToast({ message: $r('app.string.restore_done'), duration: TOAST_SHORT })
          }).catch((error: BusinessError) => {
            this.working = false
            console.error(`webdav restore failed: ${error.message}`)
            this.getUIContext().getPromptAction().showToast({ message: $r('app.string.backup_failed'), duration: TOAST_SHORT })
          })
        }
      }
    })
  }
}

@Builder
export function SyncPageBuilder() {
  SyncPage()
}
