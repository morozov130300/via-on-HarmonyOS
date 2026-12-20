import { showViaToastOptions, ViaToastOptions } from '../components/ViaToast'
import { TOAST_SHORT, TOAST_MEDIUM } from '../common/ToastDuration'
import { BusinessError } from '@kit.BasicServicesKit'
import { AnimatorResult } from '@kit.ArkUI'
import { fileIo, fileShare, picker } from '@kit.CoreFileKit'
import { webview } from '@kit.ArkWeb'
import { AppSettings, applyOrientationSetting } from '../common/Settings'
import { common, Want } from '@kit.AbilityKit'
import { BrowserDb } from '../common/Database'
import { BackupManager } from '../common/Backup'
import { uaByKey } from '../common/UaTable'
import { SettingNavRow, SettingCheckRow } from '../components/SettingRows'
import { consumeSearchTarget, SearchTargetHost } from '../common/SettingsSearchLocator'
import { buildNavSlide } from './PageTransitions'
import { SettingsEdgeBackTracker, SettingsSwipeRevealState } from '../common/SettingsEdgeBack'
import { VIEW_DRAG_CURVE } from '../common/SwipeBackGesture'
import { createLinearAnimatorOptions } from '../common/SmoothProgress'
import { AppBar, AppBarSpacer } from '../components/AppBar'
import { computeDialogWidthVp } from '../components/UiaDialogCard'
import { dialogTransition } from '../common/Transitions'
import { UiaDialogButton } from '../components/UiaDialogButton'
import { ViaStandardDialog, ViaStandardDialogAction, ViaStandardDialogItem } from '../components/ViaStandardDialog'
import { clearAllCache } from '../common/DiskCleaner'
import { pruneScriptCaches } from '../common/GmRuntime'

@ComponentV2
export struct SettingsGeneralPage {
  private settings: AppSettings = AppSettings.getInstance()
  private db: BrowserDb = BrowserDb.getInstance()
  private navPathStack: NavPathStack = new NavPathStack()
  private settingsEdgeBackTracker: SettingsEdgeBackTracker = new SettingsEdgeBackTracker()
  private swipeReveal: SettingsSwipeRevealState = SettingsSwipeRevealState.getInstance()
  private swipePopStarted: boolean = false
  private swipeSettleAnimator: AnimatorResult | null = null
  // 左右推入转场：本页横向偏移由转场 delegate 驱动
  @Local slideOffset: string = '0'

  private bindAppBar(): void {
    AppBar.show({
      title: $r('app.string.general'),
      onBack: () => {
        this.navPathStack.pop()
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

  // 列表项装饰高亮：18dp 圆角矩形，颜色随主题亮暗（base/dark 双色资源）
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
    consumeSearchTarget(this.getUIContext(), params, host, 'searchScroll_SettingsGeneralPage', 'searchRoot_SettingsGeneralPage')
  }

  private settleSettingsSwipe(commit: boolean, velocityX: number): void {
    const animator: AnimatorResult | null = this.swipeSettleAnimator
    if (animator !== null) {
      this.swipeSettleAnimator = null
      animator.onFrame = (): void => {}
      animator.onFinish = (): void => {}
      animator.cancel()
    }
    const from: number = this.swipeReveal.progress
    const target: number = commit ? 1 : 0
    const duration: number = this.settingsEdgeBackTracker.settleDuration(commit, velocityX)
    if (duration <= 0 || Math.abs(target - from) < 0.001) {
      this.swipeReveal.update(target)
      if (commit) {
        this.swipeReveal.beginCommit()
      } else {
        this.swipeReveal.cancel()
      }
      return
    }
    const nextAnimator = this.getUIContext().createAnimator(createLinearAnimatorOptions(duration))
    this.swipeSettleAnimator = nextAnimator
    nextAnimator.onFrame = (progress: number): void => {
      const eased: number = VIEW_DRAG_CURVE.interpolate(progress)
      this.swipeReveal.update(from + (target - from) * eased)
    }
    nextAnimator.onFinish = (): void => {
      if (this.swipeSettleAnimator !== nextAnimator) {
        return
      }
      this.swipeSettleAnimator = null
      this.swipeReveal.update(target)
      if (commit) {
        this.swipeReveal.beginCommit()
      } else {
        this.swipeReveal.cancel()
      }
    }
    nextAnimator.play()
  }

  build() {
    NavDestination() {
      Column() {
        AppBarSpacer()
        Scroll(this.scroller) {
          Column() {
            SettingNavRow({ rowLabel: $r('app.string.sync'), searchId: 'ssi_b4_26', rowValue: this.syncLabel(), onTapRow: () => {
              this.navPathStack.pushPathByName('syncPage', '', true)
            } })
            SettingNavRow({ rowLabel: $r('app.string.browser_ua'), searchId: 'mark_via_settings_site_UserAgentSettingsFragment_1', rowValue: this.uaLabel(), onTapRow: () => {
              this.navPathStack.pushPathByName('uaPage', '', true)
            } })
            SettingNavRow({ rowLabel: $r('app.string.clear_data'), searchId: 'ssi_b4_3', onTapRow: () => {
              this.confirmClear()
            } })
            SettingNavRow({ rowLabel: $r('app.string.ad_block'), searchId: 'ssi_b4_4', onTapRow: () => {
              this.navPathStack.pushPathByName('settingsAdBlock', '', true)
            } })
            SettingNavRow({ rowLabel: $r('app.string.site_settings'), searchId: 'ssi_b4_5', onTapRow: () => {
              this.navPathStack.pushPathByName('siteSettings', '', true)
            } })
            SettingNavRow({ rowLabel: $r('app.string.password_manager'), searchId: 'ssi_b4_36', onTapRow: () => {
              this.showPasswordVaultGuide()
            } })
            SettingNavRow({ rowLabel: $r('app.string.night_mode'), searchId: 'ssi_b4_6', onTapRow: () => {
              this.navPathStack.pushPathByName('settingsNight', '', true)
            } })
            SettingNavRow({ rowLabel: $r('app.string.reader_mode'), searchId: 'ssi_b4_30', onTapRow: () => {
              this.navPathStack.pushPathByName('settingsReader', '', true)
            } })
            SettingNavRow({ rowLabel: $r('app.string.toolbar_settings'), searchId: 'ssi_b4_32', onTapRow: () => {
              this.navPathStack.pushPathByName('toolbarCustom', '', true)
            } })
            SettingNavRow({ rowLabel: $r('app.string.customize_menu'), searchId: 'ssi_b4_28', onTapRow: () => {
              this.navPathStack.pushPathByName('menuCustom', '', true)
            } })
            SettingNavRow({ rowLabel: $r('app.string.customize_long_press_menu'), searchId: 'ssi_b4_37', onTapRow: () => {
              this.navPathStack.pushPathByName('longPressCustom', '', true)
            } })
            SettingNavRow({ rowLabel: $r('app.string.language'), searchId: 'ssi_b4_9', rowValue: this.languageLabel(), onTapRow: () => {
              this.pickLanguage()
            } })
            SettingNavRow({ rowLabel: $r('app.string.home_page'), searchId: 'ssi_b4_10', rowValue: this.homeLabel(), onTapRow: () => {
              this.pickHome()
            } })
            // 搜索设置行无行值，跳搜索设置页
            SettingNavRow({ rowLabel: $r('app.string.search_settings'), searchId: 'ssi_b4_31', onTapRow: () => {
              this.navPathStack.pushPathByName('settingsSearch', '', true)
            } })
            SettingNavRow({ rowLabel: $r('app.string.ai_settings'), searchId: 'ssi_b4_34', onTapRow: () => {
              this.navPathStack.pushPathByName('aiSettings', '', true)
            } })
            SettingNavRow({ rowLabel: $r('app.string.screen_orientation'), searchId: 'ssi_b4_13', rowValue: this.orientationLabel(), onTapRow: () => {
              this.pickOrientation()
            } })
            SettingNavRow({ rowLabel: $r('app.string.orig_go'), searchId: 'ssi_b4_14', rowValue: this.downloadDirLabel(), onTapRow: () => {
              this.pickDownloadDir()
            } })
            // 下载管理 = 下载器选择（dlmanager）
            SettingNavRow({ rowLabel: $r('app.string.orig_bf'), searchId: 'ssi_b4_15', rowValue: this.dlManagerLabel(), onTapRow: () => {
              this.pickDlManager()
            } })
            // 外置视频播放器行：
            // 行值 = 当前播放器名（默认「系统分享」）；
            // 行序在下载管理之后、退出时清除数据之前，无条件显示。
            // 点击 → 标题「外置视频播放器」+ 说明「当选择外置播放器播放视频时，使用」+ 单选列表；
            // 列表 = 「系统分享」+ 第三方播放器（HarmonyOS 无法枚举，见说明）。
            SettingNavRow({ rowLabel: $r('app.string.orig_in'), searchId: 'ssi_b4_27', rowValue: this.videoPlayerLabel(), onTapRow: () => {
              this.pickVideoPlayer()
            } })
            SettingNavRow({ rowLabel: $r('app.string.orig_dr'), searchId: 'ssi_b4_18', onTapRow: () => {
              this.pickClearOnExit()
            } })
            // 字体行：value = 当前 uifont（默认空）→ 打开字体页
            SettingNavRow({ rowLabel: $r('app.string.orig_jn'), searchId: 'ssi_b4_35', rowValue: this.settings.uiFont, onTapRow: () => {
              this.navPathStack.pushPathByName('fontPage', '', true)
            } })
            // 操作设定（value =「手势，快捷方式，功能键」）
            SettingNavRow({ rowLabel: $r('app.string.orig_to'), searchId: 'ssi_b4_19', rowValue: $r('app.string.orig_pi'), onTapRow: () => {
              this.navPathStack.pushPathByName('settingsGesture', '', true)
            } })
            SettingNavRow({ rowLabel: $r('app.string.orig_l6'), searchId: 'ssi_b4_20', onTapRow: () => {
              this.pickBookmarkIO()
            } })
            SettingNavRow({ rowLabel: $r('app.string.orig_l1'), searchId: 'ssi_b4_21', onTapRow: () => {
              this.importData()
            } })
            // 「导出数据」行，「导出书签、设置、脚本和广告规则」为行摘要
            SettingNavRow({ rowLabel: $r('app.string.orig_f7'), searchId: 'ssi_b4_22', rowValue: $r('app.string.orig_ih'), onTapRow: () => {
              this.exportData()
            } })
            SettingNavRow({ rowLabel: $r('app.string.orig_s3'), searchId: 'ssi_b4_23', onTapRow: () => {
              // 三选一（禁用恢复/总是恢复/优先询问）
              this.pickRestoreMode()
            } })
            // 「显示撤销关闭标签的提示」开关，
            // 「如果开启了隐身模式，则不会显示提示」为副标题
            SettingCheckRow({
              rowLabel: $r('app.string.orig_tz'), searchId: 'ssi_b4_33',
              rowDesc: $r('app.string.orig_u0'),
              isChecked: this.settings.undoCloseToast,
              onCheckRow: (isOn: boolean) => {
                this.settings.setUndoCloseToast(isOn)
              }
            })
            SettingNavRow({ rowLabel: $r('app.string.orig_ti'), searchId: 'ssi_b4_24', onTapRow: () => {
              this.showDefaultBrowserGuide()
            } })
          }
          .width('100%')
        }
        .width('100%')
        .layoutWeight(1)
        .align(Alignment.Top)
        .id('searchScroll_SettingsGeneralPage')
      }
      .width('100%')
      .height('100%')
    }
    .backgroundColor(AppSettings.getInstance().isShowSettingsBackground()
      ? Color.Transparent : $r('app.color.page_bg'))
    .hideTitleBar(true)
    .gesture(PanGesture({ fingers: 1, direction: PanDirection.Horizontal, distance: 44 })
      .onActionStart((event: GestureEvent): void => {
        this.settingsEdgeBackTracker.onPanStart(event)
        this.swipePopStarted = false
      })
      .onActionUpdate((event: GestureEvent): void => {
        const progress: number = this.settingsEdgeBackTracker.onPanUpdate(event)
        if (progress >= 0) {
          if (!this.swipePopStarted) {
            this.swipePopStarted = true
            this.swipeReveal.start()
            this.navPathStack.pop()
          }
          this.swipeReveal.update(progress)
        }
      })
      .onActionEnd((event: GestureEvent): void => {
        if (!this.swipePopStarted) {
          return
        }
        const commit: boolean = this.settingsEdgeBackTracker.onPanEnd(event)
        this.settleSettingsSwipe(commit, event.velocityX)
      })
      .onActionCancel((): void => {
        if (this.swipePopStarted) {
          this.settleSettingsSwipe(false, 0)
        }
        this.settingsEdgeBackTracker.onPanCancel()
      }))
    .id('searchRoot_SettingsGeneralPage')
    .overlay(this.HlBox(), { align: Alignment.TopStart })
    .translate({ x: this.swipeReveal.active
      ? `${this.swipeReveal.progress * this.settingsEdgeBackTracker.width()}`
      : this.slideOffset })
    // 转场时长 220ms、accelerate_decelerate —— 改用鸿蒙原生 NavDestination 转场接口
    .customTransition((operation: NavigationOperation, isEnter: boolean):
      Array<NavDestinationTransition> | undefined => {
      if (operation === NavigationOperation.POP && !isEnter && this.swipeReveal.active) {
        return [{
          duration: 1,
          delay: 0,
          curve: Curve.Linear,
          event: (): void => {
          }
        }]
      }
      return buildNavSlide(this.getUIContext(), operation, isEnter, (value: string): void => {
        this.slideOffset = value
      })
    })
    .onReady((ctx: NavDestinationContext) => {
      this.navPathStack = ctx.pathStack
      this.bindAppBar()
      this.consumeTarget(typeof ctx.pathInfo.param === 'string' ? ctx.pathInfo.param : '')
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

  private syncLabel(): string {
    return this.settings.syncMode === 'webdav' ? 'WebDAV' : '华为云空间'
  }

  private uaLabel(): string {
    if (this.settings.uaKey === 'custom') {
      return '自定义'
    }
    const def = uaByKey(this.settings.uaKey)
    return def !== null ? def.label : '默认'
  }

  // 1..4 语义：1=跟随系统 2=自动 3=竖屏 4=横屏
  private orientationLabel(): string {
    if (this.settings.orientation === 2) {
      return this.getStringById('orientation_auto')
    }
    if (this.settings.orientation === 3) {
      return this.getStringById('orientation_portrait')
    }
    if (this.settings.orientation === 4) {
      return this.getStringById('orientation_landscape')
    }
    return this.getStringById('orientation_system')
  }

  private getStringById(name: string): string {
    const context = this.getUIContext().getHostContext()
    if (context === undefined) {
      return ''
    }
    return context.resourceManager.getStringByNameSync(name)
  }

  private downloadDirLabel(): string {
    if (this.settings.downloadDir === '') {
      return '应用下载目录'
    }
    const dir = this.settings.downloadDir
    const slash = dir.lastIndexOf('/')
    const encodedName = slash >= 0 && slash < dir.length - 1 ? dir.substring(slash + 1) : dir
    try {
      return decodeURIComponent(encodedName)
    } catch (error) {
      return encodedName
    }
  }

  // 屏幕方向单选弹窗，回调取 idx+1
  private pickOrientation(): void {
    this.openListDialog('屏幕方向', ['跟随系统', '自动', '竖屏', '横屏'],
      Math.max(0, this.settings.orientation - 1), false, (index: number): void => {
        this.applyOrientation(index + 1)
      })
  }

  private applyOrientation(value: number): void {
    this.settings.setOrientation(value)
    const context = this.getUIContext().getHostContext()
    if (context !== undefined) {
      applyOrientationSetting(context)
    }
  }

  private pickDownloadDir(): void {
    const context = this.getUIContext().getHostContext()
    if (context === undefined) {
      return
    }
    try {
      const documentPicker = new picker.DocumentViewPicker(context)
      // 目录选择；默认 FILE 模式选文件是不正确的。
      const options = new picker.DocumentSelectOptions()
      options.selectMode = picker.DocumentSelectMode.FOLDER
      options.maxSelectNumber = 1
      documentPicker.select(options).then((uris: Array<string>) => {
        if (uris.length > 0) {
          // 选定目录立即持久化读写授权（临时授权在应用退出/设备重启后失效，
          // 下载时点再持久化必然失败），持久化成功才保存设置。
          const policy: fileShare.PolicyInfo = {
            uri: uris[0],
            operationMode: fileShare.OperationMode.READ_MODE | fileShare.OperationMode.WRITE_MODE
          }
          fileShare.persistPermission([policy]).then(() => {
            this.settings.setDownloadDir(uris[0])
          }).catch((error: BusinessError) => {
            console.error(`persist download dir permission failed: ${error.message}`)
            const toastOptions: ViaToastOptions = { message: `无法授权所选下载目录：${error.message}` }
            showViaToastOptions(this.getUIContext(), toastOptions)
          })
        }
      }).catch((error: BusinessError) => {
        console.error(`pick download dir failed: ${error.message}`)
      })
    } catch (error) {
      console.error('open dir picker failed')
    }
  }

  // ---- 列表弹窗（卡片 + 单选项 / 纯列表项）----
  // 一次只显示一个，7 个选择器复用同一弹窗
  @Local listDialogTitle: string = ''
  @Local listDialogOptions: string[] = []
  @Local listDialogChecked: number = -1
  @Local listDialogPlain: boolean = false
  @Local listDialogOnSelect: (index: number) => void = (index: number) => {}
  private listDialogId: number = -1

  private openListDialog(title: string, options: string[], checked: number, plain: boolean,
    onSelect: (index: number) => void): void {
    this.listDialogTitle = title
    this.listDialogOptions = options
    this.listDialogChecked = checked
    this.listDialogPlain = plain
    this.listDialogOnSelect = onSelect
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.ListDialog()
      },
      isModal: true,
      backgroundColor: Color.Transparent,
      autoCancel: true,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.listDialogId = dialogId
    }).catch((error: BusinessError) => {
      console.error(`open list dialog failed: ${error.message}`)
    })
  }

  @Builder
  ListRadioItem(label: string, index: number) {
    // 16dp 圆形复选框在左，drawablePadding 24，
    // 14sp 文字，padV 12、padH 16
    Row({ space: 24 }) {
      Circle({ width: 16, height: 16 })
        .fill(this.listDialogChecked === index ? $r('app.color.accent') : Color.Transparent)
        .stroke(this.listDialogChecked === index ? Color.Transparent : $r('app.color.dialog_border'))
        .strokeWidth(2)
      Text(label)
        .fontSize(14)
        .fontColor($r('app.color.fg'))
        .maxLines(1)
        .textOverflow({ overflow: TextOverflow.Ellipsis })
        .textOverflow({ overflow: TextOverflow.Ellipsis })
        .layoutWeight(1)
    }
    .width('100%')
    .padding({ left: 16, right: 16, top: 12, bottom: 12 })
    .onClick(() => {
      const select = this.listDialogOnSelect
      this.closeListDialog()
      select(index)
    })
  }

  @Builder
  ListPlainItem(label: string, index: number) {
    // 居中文字，padH 16、padV 12，14sp
    Text(label)
      .fontSize(14)
      .fontColor($r('app.color.fg'))
      .maxLines(1)
      .textOverflow({ overflow: TextOverflow.Ellipsis })
      .width('100%')
      .textAlign(TextAlign.Center)
      .padding({ left: 16, right: 16, top: 12, bottom: 12 })
      .onClick(() => {
        const select = this.listDialogOnSelect
        this.closeListDialog()
        select(index)
      })
  }

  @Builder
  ListDialog() {
    ViaStandardDialog({ title: this.listDialogTitle }) {
      Column() {
        ForEach(this.listDialogOptions, (label: string, index: number) => {
          if (this.listDialogPlain) {
            this.ListPlainItem(label, index)
          } else {
            this.ListRadioItem(label, index)
          }
        }, (label: string) => label)
      }
    }
  }

  private closeListDialog(): void {
    if (this.listDialogId < 0) {
      return
    }
    this.getUIContext().getPromptAction().closeCustomDialog(this.listDialogId)
    this.listDialogId = -1
  }

  // 退出时清除数据多选，位表 [1,4,64,8,16,32]（表单数据位2已移除）
  @Local clearOnExitChecks: boolean[] = [false, false, false, false, false, false]
  private clearOnExitDialogId: number = -1

  private pickClearOnExit(): void {
    const mask = this.settings.clearOnExit
    for (let i = 0; i < CLEAR_ON_EXIT_ITEMS.length; i++) {
      this.clearOnExitChecks[i] = (mask & CLEAR_ON_EXIT_BITS[i]) !== 0
    }
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.ClearOnExitDialog()
      },
      isModal: true,
      backgroundColor: Color.Transparent,
      autoCancel: true,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.clearOnExitDialogId = dialogId
    }).catch((error: BusinessError) => {
      console.error(`open clear on exit dialog failed: ${error.message}`)
    })
  }

  @Builder
  ClearOnExitItem(label: string, index: number) {
    // 16dp 圆形复选框在左，drawablePadding 24，14sp 文字，padV 12、padH 16
    Row({ space: 24 }) {
      Circle({ width: 16, height: 16 })
        .fill(this.clearOnExitChecks[index] ? $r('app.color.accent') : Color.Transparent)
        .stroke(this.clearOnExitChecks[index] ? Color.Transparent : $r('app.color.dialog_border'))
        .strokeWidth(2)
      Text(label)
        .fontSize(14)
        .fontColor($r('app.color.fg'))
        .maxLines(1)
        .textOverflow({ overflow: TextOverflow.Ellipsis })
        .layoutWeight(1)
    }
    .width('100%')
    .padding({ left: 16, right: 16, top: 12, bottom: 12 })
    .onClick(() => {
      this.clearOnExitChecks[index] = !this.clearOnExitChecks[index]
    })
  }

  @Builder
  ClearOnExitDialog() {
    ViaStandardDialog({
      title: $r('app.string.orig_dr'),
      items: this.clearOnExitDialogItems(),
      actions: this.clearOnExitDialogActions(),
      selectable: true
    }) {
      Column() {}
    }
  }

  private clearOnExitDialogItems(): ViaStandardDialogItem[] {
    const items: ViaStandardDialogItem[] = []
    for (let i = 0; i < CLEAR_ON_EXIT_ITEMS.length; i++) {
      const item = new ViaStandardDialogItem()
      item.label = CLEAR_ON_EXIT_ITEMS[i]
      item.selected = this.clearOnExitChecks[i]
      item.action = (): void => {
        this.clearOnExitChecks[i] = !this.clearOnExitChecks[i]
      }
      items.push(item)
    }
    return items
  }

  private clearOnExitDialogActions(): ViaStandardDialogAction[] {
    const actions: ViaStandardDialogAction[] = []
    const cancel = new ViaStandardDialogAction()
    cancel.label = $r('app.string.cancel')
    cancel.action = (): void => {
      this.closeClearOnExitDialog()
    }
    actions.push(cancel)
    const confirm = new ViaStandardDialogAction()
    confirm.label = $r('app.string.confirm')
    confirm.action = (): void => {
      this.saveClearOnExit()
      this.closeClearOnExitDialog()
    }
    actions.push(confirm)
    return actions
  }

  private saveClearOnExit(): void {
    // 「表单数据」位2已从 UI 移除，保留原存储值以保证与安卓端备份互操作
    let mask = this.settings.clearOnExit & 2
    for (let i = 0; i < CLEAR_ON_EXIT_ITEMS.length; i++) {
      if (this.clearOnExitChecks[i]) {
        mask |= CLEAR_ON_EXIT_BITS[i]
      }
    }
    this.settings.setClearOnExit(mask)
  }

  private closeClearOnExitDialog(): void {
    if (this.clearOnExitDialogId < 0) {
      return
    }
    this.getUIContext().getPromptAction().closeCustomDialog(this.clearOnExitDialogId)
    this.clearOnExitDialogId = -1
  }

  // 导入/备份书签二选列表（纯列表项），
  // 回调：0→备份 1→导入
  private pickBookmarkIO(): void {
    this.openListDialog('导入/备份书签', ['备份书签', '导入书签'], -1, true, (index: number): void => {
      if (index === 0) {
        this.exportBookmarks()
      } else {
        this.importBookmarks()
      }
    })
  }

  private exportBookmarks(): void {
    BackupManager.getInstance().listBookmarksForExport().then((html: string) => {
      this.saveTextFile('uia_bookmarks.html', html)
    }).catch((error: BusinessError) => {
      console.error(`export bookmarks failed: ${error.message}`)
    })
  }

  private importBookmarks(): void {
    try {
      const documentPicker = new picker.DocumentViewPicker()
      documentPicker.select({ fileSuffixFilters: ['.html', '.htm'] }).then((uris: Array<string>) => {
        if (uris.length === 0) {
          return
        }
        this.readTextFile(uris[0]).then((html: string) => {
          BackupManager.getInstance().importBookmarksHtml(html).then(() => {
            showViaToastOptions(this.getUIContext(), { message: $r('app.string.import_done')})
          }).catch((error: BusinessError) => {
            console.error(`import bookmarks failed: ${error.message}`)
          })
        }).catch((error: BusinessError) => {
          console.error(`read bookmark file failed: ${error.message}`)
        })
      }).catch((error: BusinessError) => {
        console.error(`select bookmark file failed: ${error.message}`)
      })
    } catch (error) {
      console.error('open file picker failed')
    }
  }

  private importData(): void {
    try {
      const documentPicker = new picker.DocumentViewPicker()
      // 文件选择：.zip / .json（安卓端导出为 .zip）
      documentPicker.select({ fileSuffixFilters: ['.zip', '.json'] }).then((uris: Array<string>) => {
        if (uris.length === 0) {
          return
        }
        const uri = uris[0]
        // 按文件名 .zip 判定；文档 URI 不含可靠文件名时以 ZIP 魔数 PK 判定
        let isZip = false
        let zipMagicChecked = false
        try {
          const file = fileIo.openSync(uri, fileIo.OpenMode.READ_ONLY)
          try {
            const head = new ArrayBuffer(4)
            fileIo.readSync(file.fd, head)
            const bytes = new Uint8Array(head)
            isZip = bytes.length >= 4 && bytes[0] === 0x50 && bytes[1] === 0x4B
            zipMagicChecked = true
          } finally {
            fileIo.closeSync(file)
          }
        } catch (error) {
          const idx = uri.toLowerCase().lastIndexOf('.zip')
          isZip = idx >= 0 && idx + 4 === uri.length
        }
        if (isZip) {
          // .zip 走 ZIP 备份还原；返回 SKIPPED（含 pass.enc 未给密码）时弹密码框重试
          const context = this.getUIContext().getHostContext()
          if (context === undefined) {
            return
          }
          BackupManager.getInstance().restoreFromZipBackup(uri, context).then((result: number) => {
            if (result === BackupManager.RESTORE_FAILED) {
              showViaToastOptions(this.getUIContext(), { message: $r('app.string.import_failed')})
              return
            }
            if (result === BackupManager.RESTORE_SKIPPED) {
              this.importRetryUri = uri
              this.passwordInput = ''
              this.getUIContext().getPromptAction().openCustomDialog({
                width: computeDialogWidthVp(),
                builder: (): void => {
                  this.PasswordDialog()
                },
                isModal: true,
                backgroundColor: Color.Transparent,
                autoCancel: true,
                alignment: DialogAlignment.Center,
                maskColor: 'rgba(0,0,0,0.4)'
              }).then((dialogId: number) => {
                this.passwordDialogId = dialogId
              }).catch(() => {
                console.error('open import password dialog failed')
              })
              return
            }
            showViaToastOptions(this.getUIContext(), { message: $r('app.string.import_done')})
          }).catch((error: BusinessError) => {
            console.error(`import zip backup failed: ${error.message}`)
            showViaToastOptions(this.getUIContext(), { message: $r('app.string.import_failed')})
          })
          return
        }
        if (zipMagicChecked && !isZip && uri.toLowerCase().endsWith('.zip')) {
          showViaToastOptions(this.getUIContext(), { message: $r('app.string.import_failed')})
          return
        }
        this.readTextFile(uri).then((raw: string) => {
          BackupManager.getInstance().applyBackupJson(raw).then(() => {
            showViaToastOptions(this.getUIContext(), { message: $r('app.string.import_done')})
          }).catch((error: BusinessError) => {
            console.error(`import data failed: ${error.message}`)
            showViaToastOptions(this.getUIContext(), { message: $r('app.string.import_failed')})
          })
        }).catch((error: BusinessError) => {
          console.error(`read backup file failed: ${error.message}`)
        })
      }).catch((error: BusinessError) => {
        console.error(`select backup file failed: ${error.message}`)
      })
    } catch (error) {
      console.error('open file picker failed')
    }
  }

  // 导出数据六项多选，默认勾选前五项（位表 0→2 1→4 2→8 3→16 4→1 5→32）
  private static readonly EXPORT_ITEMS: string[] =
    ['书签', '主页收藏', '历史', '关闭的标签页', '设置', '保存的密码']
  private static readonly EXPORT_BITS: number[] = [2, 4, 8, 16, 1, 32]

  private exportSelection: boolean[] = [true, true, true, true, true, false]
  private exportDialogId: number = -1
  // 导出密码弹窗（hb/c4.F4）
  private pendingExportFlags: number = 0
  // 导入 ZIP 含 pass.enc 时的重试 URI（密码弹窗复用：有值=导入模式，-1=导出模式）
  private importRetryUri: string = ''
  private passwordInput: string = ''
  private passwordDialogId: number = -1

  // 弹窗宽 = min(窗口宽,窗口高) − 72dp；大屏或横屏时上限 300dp
  // （取应用窗口而非物理屏）
  private dialogWidthVp(): number {
    return computeDialogWidthVp()
  }

  private exportData(): void {
    // 先弹导出范围多选弹窗，确定后按位打包 ZIP
    this.exportSelection = [true, true, true, true, true, false]
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.ExportDataDialog()
      },
      isModal: true,
      backgroundColor: Color.Transparent,
      autoCancel: true,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.exportDialogId = dialogId
    }).catch(() => {
      console.error('open export dialog failed')
    })
  }

  private closeExportDialog(): void {
    if (this.exportDialogId < 0) {
      return
    }
    this.getUIContext().getPromptAction().closeCustomDialog(this.exportDialogId)
    this.exportDialogId = -1
  }

  private confirmExport(): void {
    this.closeExportDialog()
    let flags = 0
    for (let i = 0; i < this.exportSelection.length; i++) {
      if (this.exportSelection[i]) {
        flags += SettingsGeneralPage.EXPORT_BITS[i]
      }
    }
    if (flags === 0) {
      return
    }
    if ((flags & 32) !== 0) {
      // bit32 → 生物识别通过后弹密码输入框；
      // 本端无生物识别子系统，直接弹输入框（用户拍板）
      this.pendingExportFlags = flags
      this.passwordInput = ''
      this.getUIContext().getPromptAction().openCustomDialog({
        width: computeDialogWidthVp(),
        builder: (): void => {
          this.PasswordDialog()
        },
        isModal: true,
        backgroundColor: Color.Transparent,
        autoCancel: true,
        alignment: DialogAlignment.Center,
        maskColor: 'rgba(0,0,0,0.4)'
      }).then((dialogId: number) => {
        this.passwordDialogId = dialogId
      }).catch(() => {
        console.error('open password dialog failed')
      })
      return
    }
    this.doExport(flags, null)
  }

  private closePasswordDialog(): void {
    if (this.passwordDialogId < 0) {
      return
    }
    this.getUIContext().getPromptAction().closeCustomDialog(this.passwordDialogId)
    this.passwordDialogId = -1
  }

  // 输入为空时使用默认密码 "3_=cZHGxZ#FZgZA@"
  private confirmExportPassword(): void {
    const password = this.passwordInput === '' ? '3_=cZHGxZ#FZgZA@' : this.passwordInput
    // 导入模式：有 importRetryUri 时用密码重试 ZIP 还原（pass.enc 解密）
    if (this.importRetryUri !== '') {
      const uri = this.importRetryUri
      this.importRetryUri = ''
      this.closePasswordDialog()
      const context = this.getUIContext().getHostContext()
      if (context === undefined) {
        return
      }
      BackupManager.getInstance().restoreFromZipBackup(uri, context, password).then((result: number) => {
        showViaToastOptions(this.getUIContext(), {
          message: result === BackupManager.RESTORE_FAILED
            ? $r('app.string.import_failed') : $r('app.string.import_done')})
      }).catch((error: BusinessError) => {
        console.error(`retry import zip failed: ${error.message}`)
        showViaToastOptions(this.getUIContext(), { message: $r('app.string.import_failed')})
      })
      return
    }
    const flags = this.pendingExportFlags
    this.closePasswordDialog()
    this.doExport(flags, password)
  }

  private doExport(flags: number, password: string | null): void {
    const context = this.getUIContext().getHostContext()
    if (context === undefined) {
      return
    }
    const now = new Date()
    const ymd = `${now.getFullYear()}${this.pad2(now.getMonth() + 1)}${this.pad2(now.getDate())}`
    const fileName = `Uia_导出数据_${ymd}.zip`
    try {
      const documentPicker = new picker.DocumentViewPicker(context)
      const options = new picker.DocumentSaveOptions()
      options.newFileNames = [fileName]
      options.fileSuffixChoices = ['.zip']
      documentPicker.save(options).then((uris: Array<string>) => {
        if (uris.length === 0) {
          return
        }
        BackupManager.getInstance().buildZipBackup(flags, context, password).then((writer) => {
          try {
            const destination = fileIo.openSync(uris[0], fileIo.OpenMode.READ_WRITE | fileIo.OpenMode.TRUNC)
            let writtenBytes = 0
            try {
              writtenBytes = writer.writeToFd(destination.fd)
            } finally {
              fileIo.closeSync(destination)
            }
            if (writtenBytes <= 0) {
              throw new Error('generated backup zip is empty')
            }
            const verifyFile = fileIo.openSync(uris[0], fileIo.OpenMode.READ_ONLY)
            let destinationSize = 0
            try {
              destinationSize = fileIo.statSync(verifyFile.fd).size
            } finally {
              fileIo.closeSync(verifyFile)
            }
            if (destinationSize !== writtenBytes) {
              throw new Error(`backup size mismatch: ${writtenBytes} != ${destinationSize}`)
            }
            showViaToastOptions(this.getUIContext(), { message: $r('app.string.export_done')})
          } catch (error) {
            console.error(`write export zip failed: ${(error as BusinessError).message}`)
            showViaToastOptions(this.getUIContext(), { message: $r('app.string.import_failed')})
          }
        }).catch((error: BusinessError) => {
          console.error(`build zip backup failed: ${error.message}`)
          showViaToastOptions(this.getUIContext(), { message: $r('app.string.import_failed')})
        })
      }).catch((error: BusinessError) => {
        console.error(`save export file failed: ${error.message}`)
      })
    } catch (error) {
      console.error('open save picker failed')
    }
  }

  private pad2(n: number): string {
    return n < 10 ? `0${n}` : `${n}`
  }

  @Builder
  ExportDataItem(label: string, index: number) {
    // 复选列表项：padH 16 + 复选框(padV 12, padLeft 12, drawablePadding 24, 14sp 文字)；
    // 复选框 16dp 圆，未选中 2dp 描边，选中实心 accent
    Row({ space: 24 }) {
      Circle({ width: 16, height: 16 })
        .fill(this.exportSelection[index] ? $r('app.color.accent') : Color.Transparent)
        .stroke(this.exportSelection[index] ? Color.Transparent : $r('app.color.dialog_border'))
        .strokeWidth(2)
      Text(label)
        .fontSize(14)
        .fontColor($r('app.color.fg'))
        .maxLines(1)
        .textOverflow({ overflow: TextOverflow.Ellipsis })
        .layoutWeight(1)
    }
    .width('100%')
    .padding({ left: 16, right: 16, top: 12, bottom: 12 })
    .onClick(() => {
      this.exportSelection[index] = !this.exportSelection[index]
    })
  }

  // 导出数据弹窗：标题 + 六项多选 + 取消/确定
  // 布局：Space12 + 标题(16sp bold/边距16/底距6) + 复选列表 +
  // Space12 + 按钮行(取消/确定，14sp accent/pad16/minWidth56) + Space12；
  // 卡片：圆角 18dp、纯白/深色底、1dp 描边；遮罩 0.4
  @Builder
  ExportDataDialog() {
    ViaStandardDialog({
      title: $r('app.string.orig_f7'),
      actions: this.exportDialogActions(),
      selectable: true
    }) {
      Scroll() {
        Column() {
          ForEach(SettingsGeneralPage.EXPORT_ITEMS, (label: string, index: number) => {
            this.ExportDataItem(label, index)
          }, (label: string) => label)
        }
      }
      .width('100%')
      .constraintSize({ maxHeight: 384 })
    }
  }

  private exportDialogActions(): ViaStandardDialogAction[] {
    const actions: ViaStandardDialogAction[] = []
    const cancel = new ViaStandardDialogAction()
    cancel.label = $r('app.string.cancel')
    cancel.action = (): void => {
      this.closeExportDialog()
    }
    actions.push(cancel)
    const confirm = new ViaStandardDialogAction()
    confirm.label = $r('app.string.confirm')
    confirm.action = (): void => {
      this.confirmExport()
    }
    actions.push(confirm)
    return actions
  }

  // 密码输入弹窗：标题「输入密码」+ 正文 + 密码输入框 + 确定/取消；
  // 输入框：单行 14sp，容器 marginLeft16/right12/top8、底边线 1dp
  @Builder
  PasswordDialog() {
    Column() {
      Text($r('app.string.orig_ht'))
        .fontSize(16)
        .fontWeight(FontWeight.Bold)
        .fontColor($r('app.color.fg'))
        .maxLines(1)
        .width('100%')
        .padding({ top: 8, bottom: 8 })
        .margin({ left: 16, right: 16, bottom: 6 })
      Text($r('app.string.orig_hu'))
        .fontSize(14)
        .fontColor($r('app.color.fg'))
        .lineHeight(21)
        .width('100%')
        .padding({ left: 16, right: 16, top: 8, bottom: 8 })
      Row() {
        TextInput({ text: this.passwordInput, placeholder: $r('app.string.orig_ke') })
          .fontSize(14)
          .fontColor($r('app.color.fg'))
          .placeholderColor($r('app.color.dialog_hint'))
          .placeholderFont({ size: 14 })
          .backgroundColor(Color.Transparent)
          .padding({ left: 0, right: 0 })
          .height(40)
          .layoutWeight(1)
          .onChange((value: string) => {
            this.passwordInput = value
          })
      }
      .width('100%')
      .margin({ left: 16, right: 12, top: 8 })
      .border({ width: { bottom: 1 }, color: $r('app.color.dialog_border') })
      Row() {
        Blank().layoutWeight(1)
        UiaDialogButton({ label: $r('app.string.cancel'), onAction: () => {
          this.closePasswordDialog()
        } })
        UiaDialogButton({ label: $r('app.string.confirm'), onAction: () => {
          this.confirmExportPassword()
        } })
      }
      .width('100%')
      .margin({ left: 16, right: 16, top: 12 })
    }
    .width(this.dialogWidthVp())
    .padding({ top: 12, bottom: 12 })
    .backgroundColor($r('app.color.dialog_bg'))
    .borderRadius(18)
    .border({ width: 1, color: $r('app.color.dialog_border') })
    .transition(dialogTransition())
  }

  private saveTextFile(fileName: string, content: string): void {
    const context = this.getUIContext().getHostContext()
    if (context === undefined) {
      return
    }
    try {
      const documentPicker = new picker.DocumentViewPicker(context)
      documentPicker.save({ newFileNames: [fileName] }).then((uris: Array<string>) => {
        if (uris.length === 0) {
          return
        }
        try {
          const file = fileIo.openSync(uris[0], fileIo.OpenMode.READ_WRITE | fileIo.OpenMode.TRUNC)
          fileIo.writeSync(file.fd, content)
          fileIo.closeSync(file)
          showViaToastOptions(this.getUIContext(), { message: $r('app.string.export_done')})
        } catch (error) {
          console.error('write file failed')
          showViaToastOptions(this.getUIContext(), { message: $r('app.string.import_failed')})
        }
      }).catch((error: BusinessError) => {
        console.error(`save file failed: ${error.message}`)
      })
    } catch (error) {
      console.error('open save picker failed')
    }
  }

  private readTextFile(uri: string): Promise<string> {
    return new Promise<string>((resolve, reject) => {
      try {
        const content = fileIo.readTextSync(uri)
        resolve(content)
      } catch (error) {
        reject(error)
      }
    })
  }

  private showDefaultBrowserGuide(): void {
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.DefaultBrowserGuideDialog()
      },
      isModal: true,
      backgroundColor: Color.Transparent,
      autoCancel: true,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.defaultBrowserGuideDialogId = dialogId
    }).catch((error: BusinessError) => {
      console.error(`open default browser guide dialog failed: ${error.message}`)
    })
  }

  private defaultBrowserGuideDialogId: number = -1

  // 安卓端 API≥24 直跳系统默认应用设置（无弹窗）；
  // HarmonyOS 无对应深链，保留引导卡片
  @Builder
  DefaultBrowserGuideDialog() {
    ViaStandardDialog({
      title: $r('app.string.orig_ti'),
      actions: this.defaultBrowserGuideActions()
    }) {
      Column() {
        Text('请在系统"设置-应用-默认应用-浏览器"中将 UIA 设为默认浏览器。')
          .fontSize(14)
          .fontColor($r('app.color.fg'))
          .lineHeight(21)
          .width('100%')
          .padding({ left: 16, right: 16, top: 8, bottom: 8 })
      }
    }
  }

  private defaultBrowserGuideActions(): ViaStandardDialogAction[] {
    const actions: ViaStandardDialogAction[] = []
    const confirm = new ViaStandardDialogAction()
    confirm.label = $r('app.string.confirm')
    confirm.action = (): void => {
      this.closeDefaultBrowserGuideDialog()
    }
    actions.push(confirm)
    return actions
  }

  private closeDefaultBrowserGuideDialog(): void {
    if (this.defaultBrowserGuideDialogId < 0) {
      return
    }
    this.getUIContext().getPromptAction().closeCustomDialog(this.defaultBrowserGuideDialogId)
    this.defaultBrowserGuideDialogId = -1
  }

  private showPasswordVaultGuide(): void {
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.PasswordVaultGuideDialog()
      },
      isModal: true,
      backgroundColor: Color.Transparent,
      autoCancel: true,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.passwordVaultGuideDialogId = dialogId
    }).catch((error: BusinessError) => {
      console.error(`open password vault guide dialog failed: ${error.message}`)
    })
  }

  private passwordVaultGuideDialogId: number = -1

  // 密码管理器引导（用户拍板：弹系统密码保险箱说明，不建五项子页）；
  // 弹窗样式 = 标准卡片
  @Builder
  PasswordVaultGuideDialog() {
    ViaStandardDialog({
      title: $r('app.string.password_manager'),
      actions: this.passwordVaultGuideActions()
    }) {
      Column() {
        Text('密码由系统密码保险箱自动管理：网页登录时自动弹出保存与填充提示。可在系统"设置-隐私和安全-密码保险箱"中查看已保存的密码。')
          .fontSize(14)
          .fontColor($r('app.color.fg'))
          .lineHeight(21)
          .width('100%')
          .padding({ left: 16, right: 16, top: 8, bottom: 8 })
      }
    }
  }

  private passwordVaultGuideActions(): ViaStandardDialogAction[] {
    const actions: ViaStandardDialogAction[] = []
    const confirm = new ViaStandardDialogAction()
    confirm.label = $r('app.string.confirm')
    confirm.action = (): void => {
      this.closePasswordVaultGuideDialog()
    }
    actions.push(confirm)
    return actions
  }

  private closePasswordVaultGuideDialog(): void {
    if (this.passwordVaultGuideDialogId < 0) {
      return
    }
    this.getUIContext().getPromptAction().closeCustomDialog(this.passwordVaultGuideDialogId)
    this.passwordVaultGuideDialogId = -1
  }

  private languageLabel(): string {
    if (this.settings.appLanguage === 1) {
      return '简体中文'
    }
    if (this.settings.appLanguage === 2) {
      return 'English'
    }
    return '跟随系统'
  }

  // 主页四选（默认 about:home / 空白页 about:blank / 书签 about:bookmarks / 网页自定义 URL）
  private homeLabel(): string {
    if (this.settings.homepageMode === 1 && this.settings.homeUrl !== '') {
      return this.settings.homeUrl
    }
    if (this.settings.homepageMode === 2) {
      return '空白页'
    }
    if (this.settings.homepageMode === 3) {
      return '书签'
    }
    return '默认'
  }

  // 主页四选单选弹窗：
  // 0/1/2 → about:home/blank/bookmarks，3 → 自定义主页输入弹窗
  private pickHome(): void {
    this.openListDialog('主页', ['默认', '空白页', '书签', '网页'], this.homeIndex(), false,
      (index: number): void => {
        if (index === 3) {
          this.inputHomeUrl()
        } else {
          this.settings.setHomepageMode([0, 2, 3][index])
        }
      })
  }

  // 当前主页索引（0 默认 1 空白 2 书签 3 网页；本工程 mode 1=网页 URL）
  private homeIndex(): number {
    if (this.settings.homepageMode === 2) {
      return 1
    }
    if (this.settings.homepageMode === 3) {
      return 2
    }
    if (this.settings.homepageMode === 1) {
      return 3
    }
    return 0
  }

  // 语言单选弹窗：
  // 选择相同语言直接 return；不同 → 保存 + 重启确认
  private pickLanguage(): void {
    this.openListDialog('语言', ['跟随系统', '简体中文', 'English'], this.settings.appLanguage, false,
      (index: number): void => {
        if (this.settings.appLanguage === index) {
          return
        }
        this.settings.setAppLanguage(index)
        this.confirmRestart()
      })
  }

  // 语言切换后确认重启：
  // 「这将在下次启动应用时生效，你希望立即重启应用以生效吗？」+ 重启应用/取消
  private confirmRestart(): void {
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.RestartConfirmDialog()
      },
      isModal: true,
      backgroundColor: Color.Transparent,
      autoCancel: true,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.restartConfirmDialogId = dialogId
    }).catch((error: BusinessError) => {
      console.error(`open restart confirm dialog failed: ${error.message}`)
    })
  }

  private restartConfirmDialogId: number = -1

  @Builder
  RestartConfirmDialog() {
    ViaStandardDialog({
      title: $r('app.string.language'),
      actions: this.restartConfirmActions()
    }) {
      Column() {
        Text($r('app.string.orig_s2'))
          .fontSize(14)
          .fontColor($r('app.color.fg'))
          .lineHeight(21)
          .width('100%')
          .padding({ left: 16, right: 16, top: 8, bottom: 8 })
      }
    }
  }

  private restartConfirmActions(): ViaStandardDialogAction[] {
    const actions: ViaStandardDialogAction[] = []
    const cancel = new ViaStandardDialogAction()
    cancel.label = $r('app.string.cancel')
    cancel.action = (): void => {
      this.closeRestartConfirmDialog()
    }
    actions.push(cancel)
    const restart = new ViaStandardDialogAction()
    restart.label = $r('app.string.orig_er')
    restart.action = (): void => {
      this.closeRestartConfirmDialog()
      this.restartApp()
    }
    actions.push(restart)
    return actions
  }

  private closeRestartConfirmDialog(): void {
    if (this.restartConfirmDialogId < 0) {
      return
    }
    this.getUIContext().getPromptAction().closeCustomDialog(this.restartConfirmDialogId)
    this.restartConfirmDialogId = -1
  }

  private restartApp(): void {
    const context = this.getUIContext().getHostContext() as common.UIAbilityContext
    if (context === undefined || context.abilityInfo === undefined) {
      return
    }
    const want: Want = {
      bundleName: context.abilityInfo.bundleName,
      abilityName: context.abilityInfo.name
    }
    context.startAbility(want).then(() => {
      context.terminateSelf()
    }).catch((error: BusinessError) => {
      console.error(`restart app failed: ${error.message}`)
    })
  }

  // 网页主页输入弹窗（自定义主页），确定时 URL 需含 ://
  private inputHomeUrl(): void {
    this.homeUrlInput = this.settings.homeUrl
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.HomeUrlDialog()
      },
      isModal: true,
      backgroundColor: Color.Transparent,
      autoCancel: true,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.homeUrlDialogId = dialogId
    }).catch((error: BusinessError) => {
      console.error(`open home url dialog failed: ${error.message}`)
    })
  }

  @Local homeUrlInput: string = ''
  private homeUrlDialogId: number = -1

  // 自定义主页输入弹窗：标题「自定义主页」+ 主页URL 输入 + 确定/取消
  // 输入框直挂内容槽，底边线，
  // padH 12、padTop 8，14sp 文字
  @Builder
  HomeUrlDialog() {
    ViaStandardDialog({
      title: $r('app.string.orig_ym'),
      actions: this.homeUrlActions()
    }) {
      Column() {
      Row() {
        TextInput({ placeholder: $r('app.string.orig_ym'), text: this.homeUrlInput })
          .fontSize(14)
          .fontColor($r('app.color.fg'))
          .placeholderColor($r('app.color.dialog_hint'))
          .placeholderFont({ size: 14 })
          .backgroundColor(Color.Transparent)
          .padding({ left: 0, right: 0 })
          .height(40)
          .layoutWeight(1)
          .onChange((value: string) => {
            this.homeUrlInput = value
          })
      }
      .width('100%')
      .padding({ left: 12, right: 12 })
      .margin({ top: 8 })
      .border({ width: { bottom: 1 }, color: $r('app.color.dialog_border') })
      }
    }
  }

  private homeUrlActions(): ViaStandardDialogAction[] {
    const actions: ViaStandardDialogAction[] = []
    const cancel = new ViaStandardDialogAction()
    cancel.label = $r('app.string.cancel')
    cancel.action = (): void => {
      this.closeHomeUrlDialog()
    }
    actions.push(cancel)
    const confirm = new ViaStandardDialogAction()
    confirm.label = $r('app.string.confirm')
    confirm.action = (): void => {
      const url = this.homeUrlInput.trim()
      if (url.includes('://')) {
        this.settings.setHomeUrl(url)
        this.settings.setHomepageMode(1)
      }
      this.closeHomeUrlDialog()
    }
    actions.push(confirm)
    return actions
  }

  private closeHomeUrlDialog(): void {
    if (this.homeUrlDialogId < 0) {
      return
    }
    this.getUIContext().getPromptAction().closeCustomDialog(this.homeUrlDialogId)
    this.homeUrlDialogId = -1
  }

  // 下载管理（dlmanager）：唯一项「内建下载器」
  private dlManagerLabel(): string {
    return '内建下载器'
  }

  private pickDlManager(): void {
    this.openListDialog('下载器', ['内建下载器'], 0, false, (index: number): void => {
      this.settings.setDlManager('builtin')
    })
  }

  // 行值取当前外置播放器显示名
  private videoPlayerLabel(): string {
    // 键语义：videoplayer 空串/null = 系统分享；
    // 非空 = 指定播放器。本工程扩展值 'builtin' = 站内播放。
    // 显示上鸿蒙无法枚举播放器，非空一律呈现「系统分享」。
    if (this.settings.videoPlayer === 'builtin') {
      return '内置播放器'
    }
    return '系统分享'
  }

  // 外置视频播放器单选：列表首项「系统分享」，其后为可播放 mp4 的应用。
  // HarmonyOS 无法枚举"能打开某个视频"的第三方播放器（无此能力），故列表只保留可实现项：
  //   内置播放器（videoPlayer=''，站内 VideoPlayerOverlay/MediaListPage 播放）
  //   系统分享（videoPlayer='share'，拉起系统打开方式，消费点 MediaListPage.ets:104-129）
  // 取舍说明：安卓端可逐条列出已安装播放器并直投，鸿蒙端需由系统分发器自选，
  // 故不再产生"特定应用"选项；videoPlayer 键与 BackupSettings 的 videoplayer 映射保持不变。
  private pickVideoPlayer(): void {
    // 选项「系统分享」写 ''（键语义即空串）；
    // 选项「内置播放器」写工程扩展值 'builtin'。
    this.openListDialog('外置视频播放器', ['系统分享', '内置播放器'],
      this.settings.videoPlayer === 'builtin' ? 1 : 0, false, (index: number): void => {
        this.settings.setVideoPlayer(index === 0 ? '' : 'builtin')
      })
  }

  // 默认选中 = 已存掩码 cleardata2，位表 {1,4,64,8,16,32}（表单数据位2已移除）
  private static readonly CLEAR_DATA_BITS: number[] = [1, 4, 64, 8, 16, 32]

  private confirmClear(): void {
    const mask = this.settings.clearData2
    for (let i = 0; i < CLEAR_DATA_ITEMS.length; i++) {
      this.clearDataSelection[i] = (mask & SettingsGeneralPage.CLEAR_DATA_BITS[i]) !== 0
    }
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.ClearDataDialog()
      },
      isModal: true,
      backgroundColor: Color.Transparent,
      autoCancel: true,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.clearDataDialogId = dialogId
    }).catch((error: BusinessError) => {
      console.error(`open clear data dialog failed: ${error.message}`)
    })
  }

  @Local clearDataSelection: boolean[] = [true, true, false, false, false, false]
  private clearDataDialogId: number = -1

  @Builder
  ClearDataItem(label: string, index: number) {
    // 16dp 圆形复选框在左，drawablePadding 24，14sp 文字，padV 12、padH 16
    Row({ space: 24 }) {
      Circle({ width: 16, height: 16 })
        .fill(this.clearDataSelection[index] ? $r('app.color.accent') : Color.Transparent)
        .stroke(this.clearDataSelection[index] ? Color.Transparent : $r('app.color.dialog_border'))
        .strokeWidth(2)
      Text(label)
        .fontSize(14)
        .fontColor($r('app.color.fg'))
        .maxLines(1)
        .textOverflow({ overflow: TextOverflow.Ellipsis })
        .layoutWeight(1)
    }
    .width('100%')
    .padding({ left: 16, right: 16, top: 12, bottom: 12 })
    .onClick(() => {
      this.clearDataSelection[index] = !this.clearDataSelection[index]
    })
  }

  @Builder
  ClearDataDialog() {
    // 标题「清除数据」+ 已选位多选 + 确定/取消
    // 布局同款卡片（详见 ExportDataDialog 注释）
    Column() {
      Text($r('app.string.clear_data'))
        .fontSize(16)
        .fontWeight(FontWeight.Bold)
        .fontColor($r('app.color.fg'))
        .maxLines(1)
        .width('100%')
        .padding({ top: 8, bottom: 8 })
        .margin({ left: 16, right: 16, bottom: 6 })
      ForEach(CLEAR_DATA_ITEMS, (label: string, index: number) => {
        this.ClearDataItem(label, index)
      }, (label: string) => label)
      Row() {
        Blank().layoutWeight(1)
        UiaDialogButton({ label: $r('app.string.cancel'), onAction: () => {
          this.closeClearDataDialog()
        } })
        UiaDialogButton({ label: $r('app.string.confirm'), onAction: () => {
          this.applyClearData()
          this.closeClearDataDialog()
        } })
      }
      .width('100%')
      .margin({ left: 16, right: 16, top: 12 })
    }
    .width(this.dialogWidthVp())
    .padding({ top: 12, bottom: 12 })
    .backgroundColor($r('app.color.dialog_bg'))
    .borderRadius(18)
    .border({ width: 1, color: $r('app.color.dialog_border') })
    .transition(dialogTransition())
  }

  private closeClearDataDialog(): void {
    if (this.clearDataDialogId < 0) {
      return
    }
    this.getUIContext().getPromptAction().closeCustomDialog(this.clearDataDialogId)
    this.clearDataDialogId = -1
  }

  // 启动时恢复未关闭标签三选单选弹窗：
  // 选中即保存；idx≠0 时 toast（开启“隐身模式”时不会恢复未关闭标签。）
  private pickRestoreMode(): void {
    this.openListDialog('启动时恢复未关闭标签', ['禁用恢复', '总是恢复', '优先询问'],
      this.settings.restoreTabsMode, false, (index: number): void => {
        this.settings.setRestoreTabsMode(index)
        if (index !== 0) {
          showViaToastOptions(this.getUIContext(), { message: '开启“隐身模式”时不会恢复未关闭标签。'})
        }
      })
  }

  private applyClearData(): void {
    const selected = this.clearDataSelection
    // bit1：Http缓存 + 内核缓存目录 + 脚本资源白名单
    if (selected[0]) {
      try {
        webview.WebviewController.removeAllCache(true)
      } catch (error) {
        console.error('clear web cache failed')
      }
      this.clearAppCache()
      const ctx = this.getUIContext().getHostContext()
      if (ctx !== undefined) {
        pruneScriptCaches(ctx)
      }
    }
    if (selected[1]) {
      this.db.clearHistory().catch((error: BusinessError) => {
        console.error(`clear history failed: ${error.message}`)
      })
      this.settings.clearSearchHistory()
    }
    if (selected[2]) {
      AppStorage.setOrCreate('uia_undo_close_url', '')
    }
    if (selected[3]) {
      try {
        webview.WebStorage.deleteAllData()
      } catch (error) {
        console.error('clear web storage failed')
      }
    }
    if (selected[4]) {
      webview.WebCookieManager.clearAllCookies().catch((error: BusinessError) => {
        console.error(`clear cookies failed: ${error.message}`)
      })
    }
    if (selected[5]) {
      this.clearAppCache()
    }
    // 确认后保存选中掩码，有清除项时 toast「数据已清除」
    // 「表单数据」位2已从 UI 移除，保留原存储值以保证与安卓端备份互操作
    let mask = this.settings.clearData2 & 2
    for (let i = 0; i < CLEAR_DATA_ITEMS.length; i++) {
      if (selected[i]) {
        mask |= SettingsGeneralPage.CLEAR_DATA_BITS[i]
      }
    }
    this.settings.setClearData2(mask)
    if (mask !== 0) {
      showViaToastOptions(this.getUIContext(), { message: $r('app.string.orig_f4')})
    }
  }

  private clearAppCache(): void {
    const context = this.getUIContext().getHostContext()
    if (context === undefined) {
      return
    }
    clearAllCache(context)
  }
}

// 项与顺序：缓存/历史/关闭的标签页/网页存储/Cookies/应用缓存
// 鸿蒙端已移除「表单数据」（ArkWeb 无表单自动填充数据），位2仅保留存储语义
const CLEAR_DATA_ITEMS: string[] = [
  '缓存',
  '历史',
  '关闭的标签页',
  '网页存储',
  'Cookies (登录状态)',
  '应用缓存'
]

// 退出时清除数据同表，位表 [1,4,64,8,16,32]（表单数据位2已移除）
const CLEAR_ON_EXIT_ITEMS: string[] = [
  '缓存',
  '历史',
  '关闭的标签页',
  '网页存储',
  'Cookies (登录状态)',
  '应用缓存'
]

const CLEAR_ON_EXIT_BITS: number[] = [1, 4, 64, 8, 16, 32]

@Builder
export function SettingsGeneralPageBuilder() {
  SettingsGeneralPage()
}
