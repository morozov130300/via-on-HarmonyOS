import { display } from '@kit.ArkUI'
import { pasteboard, emitter } from '@kit.BasicServicesKit'
import { common } from '@kit.AbilityKit'
import { systemShare } from '@kit.ShareKit'
import { uniformTypeDescriptor as utd } from '@kit.ArkData'
import { photoAccessHelper } from '@kit.MediaLibraryKit'
import { TabStore } from '../common/TabStore'
import { BrowserDb } from '../common/Database'
import { HomeFavRec } from '../common/Types'
import { AppSettings } from '../common/Settings'
import { BEZIER_0202_CURVE, dialogTransition } from '../common/Transitions'
import { isUrlLike, normalizeUrl } from '../common/SearchEngines'
import { deleteFaviconCache, HOME_FAVICON_UPDATED_EVENT_ID, saveImageFaviconCache } from '../common/FavIcons'
import { HomeDocSource, HOME_FAV_MENU_EVENT_ID } from '../common/HomePageDoc'
import { HomeFavEditor } from './HomeFavEditor'
import { showViaConfirm } from './ViaConfirmDialog'
import { ContextMenuState, CtxMenuEntry, filterCtxEntries } from './ContextMenuPopup'
import { computeDialogWidthVp } from './UiaDialogCard'
import { showViaToastOptions } from './ViaToast'

// 主页收藏菜单宿主：主页内容已由主页文档（WebView 内的生成页）呈现，
// 本组件只承载主页收藏的长按菜单、编辑对话框与收藏管理弹层，自身不接收触摸。
@ComponentV2
export struct HomeFavHost {
  private tabStore: TabStore = TabStore.getInstance()
  private db: BrowserDb = BrowserDb.getInstance()
  private settings: AppSettings = AppSettings.getInstance()
  // 长按菜单「定制菜单」等条目跳转设置页
  @Param onOpenPage: (page: string) => void = (_page: string): void => {}
  // 发起菜单的标签标识：标签卸载或切换时关闭它自己的菜单
  @Param ownerKey: string = ''
  @Local showEditor: boolean = false
  // e1.b3 高度状态
  @Local editorSheetHeightVp: number = 0
  // 长按收藏触点菜单
  @Local ctxEntries: CtxMenuEntry[] = []
  // 窗口坐标锚点（vp）
  @Local ctxAnchorX: number = 0
  @Local ctxAnchorY: number = 0
  private ctxCandidates: CtxMenuEntry[] = []
  // 「编辑」(14)：ma.h0 编辑对话框
  private editDialogId: number = -1
  private editingFavId: number = -1
  @Local editName: string = ''
  @Local editUrl: string = ''
  @Local editIcon: string = ''
  private editIconCleared: boolean = false
  @Local editNameShake: number = 0
  @Local editUrlShake: number = 0
  private screenH: number = 780
  // 视口宽高（vp）
  @Local vpW: number = 0
  @Local vpH: number = 0

  // 按宿主标识绑定事件：取消只移除本实例的监听，避免多标签时误删其他主页宿主
  private onFavMenuEvent: (event: emitter.EventData) => void = (event: emitter.EventData): void => {
    const data: Record<string, Object> = event.data ?? {}
    const owner = data['owner'] === undefined ? '' : `${data['owner']}`
    if (owner !== '' && owner !== this.ownerKey) {
      return
    }
    const id = Number(`${data['id']}`)
    const x = Number(`${data['x']}`)
    const y = Number(`${data['y']}`)
    const fav = HomeDocSource.getInstance().favById(id)
    if (fav !== null) {
      this.openFavContextMenu(fav, x, y)
    }
  }

  aboutToAppear(): void {
    emitter.on({ eventId: HOME_FAV_MENU_EVENT_ID }, this.onFavMenuEvent)
    try {
      const d = display.getDefaultDisplaySync()
      this.screenH = d.height / d.densityPixels
    } catch (error) {
      console.error('get display failed')
    }
  }

  aboutToDisappear(): void {
    emitter.off(HOME_FAV_MENU_EVENT_ID, this.onFavMenuEvent)
    ContextMenuState.getInstance().hideIfOwner(this.ownerKey)
  }

  // 主页首行收藏数：与主页样式表的列数规则一致
  private homeFirstRow(): number {
    const s = this.settings
    const size = s.homeFavWidth !== 0 ? s.homeFavWidth : (s.homeFavHeight !== 0 ? s.homeFavHeight : 48)
    const unit = size + 18
    const w = this.vpW > 0 ? this.vpW : 360
    const shown = s.homeAdvArea === 0 ? 1 : 0
    const count = HomeDocSource.getInstance().favsSnapshot().length
    return Math.max(1, Math.min(Math.floor(w / unit) - shown, Math.floor(540 / unit), count))
  }

  // 收藏增删改后通知主页标签重新生成文档
  private notifyFavsChanged(): void {
    HomeDocSource.getInstance().invalidate()
    emitter.emit({ eventId: HOME_FAVICON_UPDATED_EVENT_ID })
  }

  // 长按收藏（首页收藏）分支：
  // 后台打开/新标签打开（网络地址）、排序(32)、编辑(14)、删除(15)、
  // 复制链接(3)、分享(31)，hiddenctxmenus 过滤 + 尾项同 Z7（size2=3）
  // 锚点为窗口坐标（vp），由主页标签的触摸/右键指针位置换算后传入
  private openFavContextMenu(item: HomeFavRec, xVp: number, yVp: number): void {
    const anchor: number[] = [xVp, yVp]
    const networkLink = item.url.startsWith('http://') || item.url.startsWith('https://')
    // 非可分享地址（脚本/内部/本地文件链接）不提供复制链接与分享
    const shareable = item.url !== '' && !item.url.startsWith('folder://') &&
      !item.url.startsWith('v://') && !item.url.startsWith('file://')
    const candidates: CtxMenuEntry[] = []
    if (networkLink) {
      candidates.push(new CtxMenuEntry(0, $r('app.string.open_in_background'), (): void => {
        this.tabStore.newTabAt(item.url, true)
      }))
      candidates.push(new CtxMenuEntry(1, $r('app.string.open_new_tab_short'), (): void => {
        this.tabStore.newTabAt(item.url, false)
      }))
    }
    candidates.push(new CtxMenuEntry(32, $r('app.string.home_fav_sort'), (): void => {
      this.openFavManager()
    }))
    candidates.push(new CtxMenuEntry(14, $r('app.string.edit'), (): void => {
      this.openEditDialog(item)
    }))
    candidates.push(new CtxMenuEntry(15, $r('app.string.delete'), (): void => {
      showViaConfirm(this.getUIContext(), {
        message: $r('app.string.delete_confirm_tpl',
          item.title !== '' ? item.title : item.url),
        confirm: {
          value: $r('app.string.delete'),
          action: (): void => {
            this.db.deleteHomeFav(item.id).then(() => {
              this.notifyFavsChanged()
            }).catch(() => {
              console.error('delete home fav failed')
            })
          }
        }
      })
    }))
    if (shareable) {
      candidates.push(new CtxMenuEntry(3, $r('app.string.copy_link'), (): void => {
        this.copyText(item.url)
      }))
      candidates.push(new CtxMenuEntry(31, $r('app.string.share'), (): void => {
        this.shareLink(item.url)
      }))
    }
    this.ctxCandidates = candidates
    this.ctxAnchorX = anchor[0]
    this.ctxAnchorY = anchor[1]
    this.applyFavFilter(false)
    if (this.ctxEntries.length > 0) {
      ContextMenuState.getInstance().show(this.ctxEntries, this.ctxAnchorX, this.ctxAnchorY, this.ownerKey)
    }
  }

  // Z7 尾段过滤（iC==1 分支 size2=3，见 ContextMenuPopup.filterCtxEntries）
  private applyFavFilter(expand: boolean): void {
    this.ctxEntries = filterCtxEntries(this.ctxCandidates, this.settings.longPressHidden, expand, 3,
      $r('app.string.more_options'), $r('app.string.customize_menu'),
      (): void => {
        this.applyFavFilter(true)
        ContextMenuState.getInstance().show(this.ctxEntries, this.ctxAnchorX, this.ctxAnchorY, this.ownerKey)
      }, (): void => {
        this.onOpenPage('longPressCustom')
      })
  }

  private copyText(text: string): void {
    const data = pasteboard.createData(pasteboard.MIMETYPE_TEXT_PLAIN, text)
    pasteboard.getSystemPasteboard().setData(data).then(() => {
      showViaToastOptions(this.getUIContext(), {
        message: $r('app.string.link_copied')})
    }).catch(() => {
      console.error('copy link failed')
    })
  }

  private shareLink(link: string): void {
    const shareData: systemShare.SharedData = new systemShare.SharedData({
      utd: utd.UniformDataType.HYPERLINK,
      content: link,
      title: link,
      description: link
    })
    const controller: systemShare.ShareController = new systemShare.ShareController(shareData)
    const context = this.getUIContext().getHostContext() as common.UIAbilityContext
    controller.show(context, {
      selectionMode: systemShare.SelectionMode.SINGLE,
      previewMode: systemShare.SharePreviewMode.DETAIL
    }).catch(() => {
      console.error('share link failed')
    })
  }
  // 「编辑」(14)：ma.h0 编辑对话框（layout/g.xml 复刻）
  private openEditDialog(item: HomeFavRec): void {
    this.editingFavId = item.id
    this.editName = item.title
    this.editUrl = item.url
    this.editIcon = item.icon
    this.editIconCleared = false
    this.editNameShake = 0
    this.editUrlShake = 0
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.EditFavDialog()
      },
      isModal: true,
      backgroundColor: Color.Transparent,
      autoCancel: true,
      onWillDismiss: (action: DismissDialogAction) => {
        action.dismiss()
        this.editingFavId = -1
      },
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.editDialogId = dialogId
    }).catch((_error: BusinessError) => {
      this.editingFavId = -1
      console.error('open edit fav dialog failed')
    })
  }

  private closeEditDialog(): void {
    if (this.editDialogId >= 0) {
      this.getUIContext().getPromptAction().closeCustomDialog(this.editDialogId)
      this.editDialogId = -1
    }
    this.editingFavId = -1
  }

  // ma.h0 确定：空值抖动 + toast「%s 为必填项」，通过则落库刷新
  private async saveEditFav(): Promise<void> {
    const name = this.editName.trim()
    const url = this.editUrl.trim()
    if (name === '') {
      this.shakeEditInput(true)
      this.showRequiredHint('home_fav_title_hint')
      return
    }
    if (url === '' || !isUrlLike(url)) {
      this.shakeEditInput(false)
      this.showRequiredHint('home_fav_addr_hint')
      return
    }
    const target = normalizeUrl(url)
    const oldUrl = this.editUrl
    let newIcon = this.editIcon
    const ctx = this.getUIContext().getHostContext()
    if (ctx !== undefined) {
      if (this.editIconCleared || this.editIcon === '') {
        newIcon = ''
        if (this.editIconCleared) {
          await deleteFaviconCache(oldUrl, ctx.filesDir)
          if (target !== oldUrl) {
            await deleteFaviconCache(target, ctx.filesDir)
          }
        }
      } else {
        const saved = await saveImageFaviconCache(this.editIcon, target, ctx.filesDir)
        if (saved !== '') {
          newIcon = saved
        }
        if (target !== oldUrl) {
          await deleteFaviconCache(oldUrl, ctx.filesDir)
        }
      }
    }
    this.db.updateHomeFav(this.editingFavId, name, target, newIcon).then(() => {
      this.closeEditDialog()
      this.notifyFavsChanged()
    }).catch(() => {
      console.error('update home fav failed')
    })
  }

  private showRequiredHint(field: string): void {
    try {
      const rm = (this.getUIContext().getHostContext() as common.UIAbilityContext).resourceManager
      showViaToastOptions(this.getUIContext(), {
        message: rm.getStringByNameSync('required_field_hint', rm.getStringByNameSync(field))})
    } catch (error) {
      console.error('show required hint failed')
    }
  }

  // 抖动：translationX 0→24dp→0，iterations 3（与 HomeFavEditor 同源，PathInterpolator(0.2,0.2,0.8,0.8)）
  private shakeEditInput(isName: boolean): void {
    const kf: KeyframeState[] = [
      {
        duration: 140,
        curve: BEZIER_0202_CURVE,
        event: (): void => {
          if (isName) {
            this.editNameShake = 24
          } else {
            this.editUrlShake = 24
          }
        }
      },
      {
        duration: 140,
        curve: BEZIER_0202_CURVE,
        event: (): void => {
          if (isName) {
            this.editNameShake = 0
          } else {
            this.editUrlShake = 0
          }
        }
      }
    ]
    this.getUIContext().keyframeAnimateTo({ delay: 0, iterations: 3 }, kf)
  }

  // 相册选图（HomeFavEditor.pickIcon 同款）
  private pickEditIcon(): void {
    try {
      const photoPicker = new photoAccessHelper.PhotoViewPicker()
      const options = new photoAccessHelper.PhotoSelectOptions()
      options.MIMEType = photoAccessHelper.PhotoViewMIMETypes.IMAGE_TYPE
      options.maxSelectNumber = 1
      photoPicker.select(options).then((result: photoAccessHelper.PhotoSelectResult) => {
        if (result.photoUris.length > 0) {
          this.editIcon = result.photoUris[0]
          this.editIconCleared = false
        }
      }).catch((error: BusinessError) => {
        console.error(`pick icon failed: ${error.message}`)
      })
    } catch (error) {
      console.error('open photo picker failed')
    }
  }
  // ma.h0 布局（layout/g.xml）：
  // 标题(z4) + 36dp 图标预览(c6)/清除按钮(c0) + 名称/地址输入 + 取消/确定
  @Builder
  EditFavDialog() {
    Column() {
      Text($r('app.string.edit_home_fav'))
        .fontSize('16fp')
        .fontColor($r('app.color.fg'))
        .width('100%')
        .textAlign(TextAlign.Start)
        .padding({ left: 16, right: 16, top: 4, bottom: 4 })
      Row() {
        Stack() {
          if (this.editIcon !== '') {
            Image(this.editIcon)
              .width(36)
              .height(36)
              .objectFit(ImageFit.Cover)
          } else {
            Text(this.editName !== '' ? this.editName.substring(0, 1) : '')
              .fontSize('18fp')
              .fontColor(Color.White)
              .textAlign(TextAlign.Center)
              .width(36)
              .height(36)
              .backgroundColor('#99666666')
          }
          if (this.editIcon !== '') {
            // c0：28dp 清除按钮，叠图标右上角
            Text('×')
              .fontSize('14fp')
              .fontColor('#55ffffff')
              .textAlign(TextAlign.Center)
              .width(20)
              .height(20)
              .backgroundColor('#88000000')
              .borderRadius(10)
              .position({ x: 24, y: -6 })
              .onClick(() => {
                this.editIcon = ''
                this.editIconCleared = true
              })
          }
        }
        .width(36)
        .height(36)
        .margin({ left: 16, top: 8 })
        .onClick(() => {
          this.pickEditIcon()
        })
        Column({ space: 12 }) {
          TextInput({ text: this.editName, placeholder: $r('app.string.home_fav_title_hint') })
            .height(40)
            .fontSize('14fp')
            .backgroundColor(Color.Transparent)
            .padding({ left: 0, right: 0 })
            .translate({ x: this.editNameShake })
            .onChange((value: string) => {
              this.editName = value
            })
          TextInput({ text: this.editUrl, placeholder: $r('app.string.home_fav_addr_hint') })
            .height(40)
            .fontSize('14fp')
            .backgroundColor(Color.Transparent)
            .padding({ left: 0, right: 0 })
            .translate({ x: this.editUrlShake })
            .onChange((value: string) => {
              this.editUrl = value
            })
        }
        .layoutWeight(1)
        .margin({ left: 16, right: 16, top: 8, bottom: 8 })
      }
      .width('100%')
      .alignItems(VerticalAlign.Top)
      // 按钮：取消在左、确定在右（style y：14sp 主题色）
      Row() {
        Blank()
        Text($r('app.string.cancel'))
          .fontSize('14fp')
          .fontColor($r('app.color.dialog_action'))
          .textAlign(TextAlign.Center)
          .constraintSize({ minWidth: 56 })
          .padding(16)
          .onClick(() => {
            this.closeEditDialog()
          })
        Text($r('app.string.confirm'))
          .fontSize('14fp')
          .fontColor($r('app.color.dialog_action'))
          .textAlign(TextAlign.Center)
          .constraintSize({ minWidth: 56 })
          .padding(16)
          .onClick(() => {
            this.saveEditFav()
          })
      }
      .width('100%')
      .margin({ left: 16, right: 16, top: 12 })
    }
    .width(computeDialogWidthVp())
    .padding({ top: 12, bottom: 12 })
    .backgroundColor($r('app.color.dialog_bg'))
    .borderRadius(18)
    .border({ width: 1, color: $r('app.color.dialog_border') })
    .transition(dialogTransition())
  }
  @Builder
  HomeFavSheet() {
    HomeFavEditor({
      // f1.k()：主页首行收藏数
      homeFirstRow: this.homeFirstRow(),
      onClose: () => {
        this.showEditor = false
      },
      // favoriteChanged：管理页内保存/删除/撤销/拖拽即时刷新主页宫格
      onFavsChanged: () => {
        this.notifyFavsChanged()
      }
    })
  }

  // 收藏管理弹层（菜单 32「排序」）高度：
  //   iD = 视口高 − 首行收藏顶 + 54 + 4；无收藏/首行位置不可得 → iD = 54 + 屏高/2；
  //   iMin = clamp(iD, 54+168, 54+60%屏高)；
  //   iMin==iD 或 |Δ|>96 → 直接 iMin 打开；否则先按 iD 打开、100ms 后动画到 iMin。
  private openFavManager(): void {
    HomeDocSource.getInstance().firstFavRowTop().then((top: number): void => {
      this.showFavManager(top)
    }).catch((): void => {
      this.showFavManager(-1)
    })
  }

  private showFavManager(firstRowTop: number): void {
    let iD: number
    if (firstRowTop <= 0) {
      iD = 54 + this.screenH / 2
    } else {
      iD = this.vpH - (firstRowTop + 4) + 58
    }
    const iMin: number = Math.round(Math.min(Math.max(iD, 54 + 168), 54 + this.screenH * 3 / 5))
    iD = Math.round(iD)
    if (iMin === iD || Math.abs(iMin - iD) > 96) {
      this.editorSheetHeightVp = iMin
      this.showEditor = true
      return
    }
    this.editorSheetHeightVp = iD
    this.showEditor = true
    setTimeout(() => {
      this.getUIContext().animateTo({
        duration: Math.abs(iMin - iD) / 512 * 100 + 80,
        curve: BEZIER_0202_CURVE
      }, () => {
        this.editorSheetHeightVp = iMin
      })
    }, 100)
  }

  build() {
    Stack() {
    }
    .width('100%')
    .height('100%')
    .hitTestBehavior(HitTestMode.None)
    .onAreaChange((_old: Area, area: Area) => {
      this.vpW = Number(area.width)
      this.vpH = Number(area.height)
    })
    // 主页收藏管理底部弹层（ma.e1）
    .bindSheet($$this.showEditor, this.HomeFavSheet(), {
      height: this.editorSheetHeightVp,
      showClose: false,
      dragBar: false,
      maskColor: '#40808080',
      backgroundColor: Color.Transparent,
      onDisappear: () => {
        this.notifyFavsChanged()
      }
    })
  }
}
