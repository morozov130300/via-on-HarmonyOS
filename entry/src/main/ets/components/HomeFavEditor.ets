import { ImmersiveLight } from '../common/ImmersiveLight'
import { EdgeStretch } from '../common/EdgeStretch'
import { showViaToastOptions } from './ViaToast'
import { photoAccessHelper } from '@kit.MediaLibraryKit'
import { display } from '@kit.ArkUI'
import { common } from '@kit.AbilityKit'
import { HomeFavRec } from '../common/Types'
import { BrowserDb } from '../common/Database'
import { AppSettings } from '../common/Settings'
import { HOME_FAV_ICON_STYLES, HOME_FAV_SHADOWS, firstCodePoint, homeFavColor } from '../common/HomeStyle'
import { BEZIER_0202_CURVE } from '../common/Transitions'
import { resolveBookmarkTarget } from '../common/ScanLauncher'
import { deleteFaviconCache, probeFaviconCache, saveImageFaviconCache } from '../common/FavIcons'
import { UiaIcon } from './UiaIcon'

// 收藏管理与编辑共用一个底部弹层。
@ComponentV2
export struct HomeFavEditor {
  private readonly edgeStretch: EdgeStretch = new EdgeStretch(this.getUIContext())
  // 打开弹层时主页首行的收藏数量
  @Param homeFirstRow: number = 0
  @Event onClose: () => void = () => {}
  // 保存、删除、撤销和拖动后通知主页刷新。
  @Event onFavsChanged: () => void = () => {}
  @Local page: number = 0
  @Local favs: HomeFavRec[] = []
  @Local favColors: Record<string, string> = {}
  // 编辑中的收藏与图标选择状态
  private editingItem: HomeFavRec | null = null
  @Local editName: string = ''
  @Local editUrl: string = ''
  private pickedIcon: string | null = null
  // 必填字段为空时左右抖动三次。
  @Local nameShake: number = 0
  @Local urlShake: number = 0
  private lastDoneAt: number = 0
  // 每次删除只保留最近一项的撤销提示。
  @Local snackbarVisible: boolean = false
  @Local snackbarMsg: string = ''
  private pendingUndo: HomeFavRec | null = null
  private pendingUndoIndex: number = -1
  private snackbarTimer: number = -1
  private db: BrowserDb = BrowserDb.getInstance()
  private settings: AppSettings = AppSettings.getInstance()
  private screenW: number = 360

  aboutToAppear(): void {
    try {
      const d = display.getDefaultDisplaySync()
      this.screenW = d.width / d.densityPixels
    } catch (error) {
      console.error('get display failed')
    }
    this.reload()
  }

  private reload(): void {
    this.db.listHomeFavs().then((items: HomeFavRec[]) => {
      this.favs = items
      this.loadFavColors(items)
      this.fillCachedFavIcons(items)
    }).catch((error: BusinessError) => {
      console.error(`list home favs failed: ${error.message}`)
    })
  }

  // 管理宫格图标与主页同源：探测图标缓存文件，存在即显示站点图标
  private async fillCachedFavIcons(items: HomeFavRec[]): Promise<void> {
    const ctx = this.getUIContext().getHostContext()
    if (ctx === undefined) {
      return
    }
    let changed = false
    for (const item of items) {
      if (item.url !== '') {
        const found = await probeFaviconCache(item.url, ctx.filesDir)
        if (found !== '') {
          if (item.icon !== found) {
            item.icon = found
            changed = true
          }
        }
      }
    }
    if (changed) {
      this.favs = [...items]
    }
  }

  // 与主页共用按网址生成的图标底色。
  private async loadFavColors(items: HomeFavRec[]): Promise<void> {
    for (const item of items) {
      if (this.favColors[item.url] === undefined) {
        try {
          this.favColors[item.url] = await homeFavColor(item.url)
        } catch (error) {
          this.favColors[item.url] = ''
        }
      }
    }
  }

  build() {
    Stack({ alignContent: Alignment.Bottom }) {
      // 管理与编辑只能通过按钮切换。
      Swiper() {
        this.ManagePage()
        this.EditPage()
      }
      .index(this.page)
      .loop(false)
      .indicator(false)
      .disableSwipe(true)
      .width('100%')
      .height('100%')
      // 撤销提示居中显示在弹层底部。
      if (this.snackbarVisible) {
        Row() {
          Text(this.snackbarMsg)
            .fontSize('14fp')
            .fontColor($r('app.color.home_fav_snackbar_text'))
            .padding({ left: 4, right: 4, top: 14, bottom: 14 })
            .constraintSize({ maxWidth: 360 })
            .layoutWeight(1)
            .maxLines(1)
            .textOverflow({ overflow: TextOverflow.Ellipsis })
          Text($r('app.string.undo'))
            .fontSize('14fp')
            .fontColor($r('app.color.accent'))
            .fontWeight(FontWeight.Bold)
            .textCase(TextCase.UpperCase)
            .padding(8)
            .textAlign(TextAlign.Center)
            .constraintSize({ minWidth: 56, maxWidth: 200 })
            .onClick(() => {
              this.undoDelete()
            })
        }
        .padding({ left: 16, right: 16 })
        .backgroundColor($r('app.color.home_fav_snackbar_bg'))
        .borderRadius(30)
        .margin({ left: 16, right: 16, top: 16, bottom: 120 })
      }
    }
    .width('100%')
    .height('100%')
    .backgroundColor(ImmersiveLight.innerColor($r('app.color.home_fav_sheet_bg')))
    .borderRadius({ topLeft: 18, topRight: 18 })
  }

  // 管理页标题居中，完成按钮关闭弹层。
  @Builder
  ManagePage() {
    Column() {
      Stack() {
        Text($r('app.string.manage_home_favs'))
          .fontSize('16fp')
          .fontWeight(FontWeight.Bold)
          .fontColor($r('app.color.fg'))
          .maxLines(1)
          .textOverflow({ overflow: TextOverflow.Ellipsis })
          .height(48)
        Row() {
          Text($r('app.string.done'))
            .fontSize('14fp')
            .fontColor($r('app.color.accent'))
            .padding({ left: 16, right: 16 })
            .maxLines(1)
            .textOverflow({ overflow: TextOverflow.Ellipsis })
            .onClick(() => {
              this.onClose()
            })
        }
        .width('100%')
        .height(48)
        .alignItems(VerticalAlign.Center)
        .justifyContent(FlexAlign.End)
      }
      .width('100%')
      .height(48)
      // 列数至少容纳主页首行，剩余宽度平分到两侧。
      Grid(this.edgeStretch.scroller) {
        ForEach(this.favs, (item: HomeFavRec, index: number) => {
          GridItem() {
            FavManageCell({
              item: item,
              iconMode: this.showFavicon(),
              transparentBg: this.transparentBg(),
              favColorStr: this.favColor(item),
              favW: this.favSize(),
              favH: this.favHeight(),
              favRadiusV: this.favRadius(),
              onTap: (): void => {
                this.openEdit(item)
              },
              onDelete: (): void => {
                this.deleteFav(index)
              }
            })
          }
        }, (item: HomeFavRec) => `${item.id}_${item.title}_${item.icon}`)
          // 松手时位置有变化才更新排序并通知主页。
          .onMove((from: number, to: number) => {
            if (from === to) {
              return
            }
            const moved = this.favs.splice(from, 1)[0]
            this.favs.splice(to, 0, moved)
            const ids: number[] = []
            for (const fav of this.favs) {
              ids.push(fav.id)
            }
            this.db.reorderHomeFavs(ids)
            this.onFavsChanged()
          })
      }
      .attributeModifier(this.edgeStretch)
      .columnsTemplate(this.manageColumnsTemplate())
      .width('100%')
      .layoutWeight(1)
      .padding({ left: this.manageHPad(), right: this.manageHPad() })
      .scrollBar(BarState.Off)
    }
    .width('100%')
    .height('100%')
  }

  // 编辑页返回时放弃当前修改，完成时提交表单。
  @Builder
  EditPage() {
    Column() {
      Row() {
        UiaIcon({
          icon: $r('app.media.uia_ic_back'),
          iconName: 'ic_back2',
          iconSize: 22,
          iconColor: $r('app.color.menu_icon'),
          imageDraggable: false
        })
          .padding(13)
          .width(48)
          .height(48)
          .onClick(() => {
            this.page = 0
          })
        Text($r('app.string.edit_home_fav'))
          .fontSize('16fp')
          .fontWeight(FontWeight.Bold)
          .fontColor($r('app.color.fg'))
          .maxLines(1)
          .textOverflow({ overflow: TextOverflow.Ellipsis })
          .height(48)
          .textAlign(TextAlign.Center)
          .layoutWeight(1)
        Text($r('app.string.done'))
          .fontSize('14fp')
          .fontColor('#6F8DE1')
          .textAlign(TextAlign.Center)
          .constraintSize({ minWidth: 56 })
          .onClick(() => {
            this.saveEdit()
          })
      }
      .width('100%')
      .height(48)
      .alignItems(VerticalAlign.Center)

      Row() {
        // 文字模式隐藏预览，输入框占满剩余宽度。
        if (this.showFavicon()) {
          Stack({ alignContent: Alignment.TopEnd }) {
            if (this.pickedIcon !== null && this.pickedIcon !== '') {
              Image(this.pickedIcon)
                .width(42)
                .height(42)
                .borderRadius(this.previewRadius())
                .objectFit(ImageFit.Cover)
                .draggable(false)
            } else {
              // 无图标时显示虚线占位和选图按钮。
              Stack() {
                UiaIcon({
                  icon: $r('app.media.uia_ic_add'),
                  iconName: 'ic_add',
                  iconSize: 18,
                  iconColor: $r('app.color.home_fav_placeholder_tint'),
                  imageDraggable: false
                })
              }
              .width(42)
              .height(42)
              .borderRadius(this.placeholderRadius())
              .backgroundColor('#20C0C0C0')
              .border({
                width: 1,
                color: '#40000000',
                style: BorderStyle.Dashed
              })
            }
            // 有图标时才显示清除按钮。
            if (this.pickedIcon !== null && this.pickedIcon !== '') {
              UiaIcon({
                icon: $r('app.media.uia_ic_fav_clear'),
                iconName: 'ic_close',
                iconSize: 28,
                iconColor: '#FFFFFFFF',
                imageDraggable: false
              })
                .padding(5)
                .offset({ x: 8, y: -8 })
                .opacity(0.267)
                .onClick(() => {
                  this.clearIcon()
                })
            }
          }
          .width(42)
          .height(42)
          .margin({ left: 16, top: 8 })
          // 仅占位态可点击选图。
          .onClick(() => {
            if (this.pickedIcon === null || this.pickedIcon === '') {
              this.pickIcon()
            }
          })
          .gesture(LongPressGesture({ repeat: false, duration: 500 }).onAction(() => {
            // 长按清除图标。
            this.clearIcon()
          }))
        }
        Column() {
          // 标题输入完成后跳到地址栏。
          TextInput({ text: this.editName, placeholder: $r('app.string.home_fav_title_hint') })
            .fontSize('14fp')
            .fontColor($r('app.color.fg'))
            .placeholderColor($r('app.color.dialog_hint'))
            .height(36)
            .backgroundColor(Color.Transparent)
            .border({ width: { bottom: 1 }, color: { bottom: '#30808080' } })
            .padding({ left: 0, right: 0, top: 8, bottom: 8 })
            .margin({ left: 16, right: 16, bottom: 16 })
            .enterKeyType(EnterKeyType.Next)
            .translate({ x: this.nameShake })
            .onChange((value: string) => {
              this.editName = value
            })
          TextInput({ text: this.editUrl, placeholder: $r('app.string.home_fav_addr_hint') })
            .fontSize('14fp')
            .fontColor($r('app.color.fg'))
            .placeholderColor($r('app.color.dialog_hint'))
            .height(36)
            .backgroundColor(Color.Transparent)
            .border({ width: { bottom: 1 }, color: { bottom: '#30808080' } })
            .padding({ left: 0, right: 0, top: 8, bottom: 8 })
            .margin({ left: 16, right: 16, bottom: 16 })
            .enterKeyType(EnterKeyType.Done)
            .translate({ x: this.urlShake })
            .onChange((value: string) => {
              this.editUrl = value
            })
        }
        .layoutWeight(1)
      }
      .width('100%')
      .alignItems(VerticalAlign.Top)
    }
    .width('100%')
    .height('100%')
  }

  // 回填选中收藏的标题、地址和图标。
  private openEdit(item: HomeFavRec): void {
    this.editingItem = item
    this.editName = item.title
    this.editUrl = item.url
    this.pickedIcon = item.icon !== '' ? item.icon : null
    this.nameShake = 0
    this.urlShake = 0
    this.page = 1
  }

  // 保存操作防抖 300 毫秒，成功后刷新主页并返回管理页。
  private async saveEdit(): Promise<void> {
    const now = Date.now()
    if (now - this.lastDoneAt < 300) {
      return
    }
    this.lastDoneAt = now
    const title = this.editName
    if (title === '') {
      this.shakeInput(true)
      this.showRequiredHint('home_fav_title_hint')
      return
    }
    const url = this.editUrl.trim()
    if (url === '') {
      this.shakeInput(false)
      this.showRequiredHint('home_fav_addr_hint')
      return
    }
    const item = this.editingItem
    if (item === null) {
      return
    }
    const target = resolveBookmarkTarget(url, this.settings.engineKey, this.settings.activeEngineTemplate())
    const ctx = this.getUIContext().getHostContext()
    // 图标为 null 时保留现有图标，空串表示清除，其他值为新图标路径。
    let newIcon = this.pickedIcon === null ? item.icon : this.pickedIcon
    if (this.pickedIcon === '') {
      newIcon = ''
      if (ctx !== undefined) {
        await deleteFaviconCache(item.url, ctx.filesDir)
        if (target !== item.url) {
          await deleteFaviconCache(target, ctx.filesDir)
        }
      }
    } else if (this.pickedIcon !== null) {
      if (ctx !== undefined) {
        const saved = await saveImageFaviconCache(this.pickedIcon, target, ctx.filesDir)
        if (saved !== '') {
          newIcon = saved
        }
        if (target !== item.url) {
          await deleteFaviconCache(item.url, ctx.filesDir)
        }
      }
    } else if (target !== item.url && ctx !== undefined) {
      const found = await probeFaviconCache(target, ctx.filesDir)
      if (found !== '') {
        newIcon = found
      }
    }
    this.db.updateHomeFav(item.id, title, target, newIcon).then(() => {
      item.title = title
      item.url = target
      item.icon = newIcon
      this.favs = [...this.favs]
      this.onFavsChanged()
      this.page = 0
    }).catch((error: BusinessError) => {
      console.error(`update home fav failed: ${error.message}`)
      this.showToast($r('app.string.operation_failed'))
    })
  }

  private clearIcon(): void {
    this.pickedIcon = ''
  }

  // 删除后刷新主页，并保留一次撤销机会。
  private deleteFav(index: number): void {
    if (index < 0 || index >= this.favs.length) {
      return
    }
    const item = this.favs[index]
    this.favs.splice(index, 1)
    this.db.deleteHomeFav(item.id).catch((error: BusinessError) => {
      console.error(`delete home fav failed: ${error.message}`)
    })
    this.onFavsChanged()
    this.showSnackbar(item, index)
  }

  private showSnackbar(item: HomeFavRec, index: number): void {
    if (this.snackbarTimer >= 0) {
      clearTimeout(this.snackbarTimer)
      this.snackbarTimer = -1
    }
    this.pendingUndo = item
    this.pendingUndoIndex = index
    try {
      const rm = (this.getUIContext().getHostContext() as common.UIAbilityContext).resourceManager
      this.snackbarMsg = rm.getStringByNameSync('home_fav_deleted', item.title)
    } catch (error) {
      this.snackbarMsg = `"${item.title}"`
    }
    this.snackbarVisible = true
    this.snackbarTimer = setTimeout(() => {
      this.snackbarVisible = false
      this.pendingUndo = null
      this.pendingUndoIndex = -1
      this.snackbarTimer = -1
    }, 3500)
  }

  // 撤销时重新插入记录，按原下标恢复显示顺序。
  private undoDelete(): void {
    const item = this.pendingUndo
    const index = this.pendingUndoIndex
    if (this.snackbarTimer >= 0) {
      clearTimeout(this.snackbarTimer)
      this.snackbarTimer = -1
    }
    this.snackbarVisible = false
    this.pendingUndo = null
    this.pendingUndoIndex = -1
    if (item === null || index < 0) {
      return
    }
    this.db.addHomeFav(item.title, item.url, item.icon, index).then(() => {
      this.reload()
      this.onFavsChanged()
    }).catch((error: BusinessError) => {
      console.error(`undo delete fav failed: ${error.message}`)
    })
  }

  // 用输入框提示作为必填字段名称。
  private showRequiredHint(field: string): void {
    try {
      const rm = (this.getUIContext().getHostContext() as common.UIAbilityContext).resourceManager
      this.showToast(rm.getStringByNameSync('required_field_hint', rm.getStringByNameSync(field)))
    } catch (error) {
      console.error('show required hint failed')
    }
  }

  private showToast(message: ResourceStr): void {
    showViaToastOptions(this.getUIContext(), { message: message})
  }

  // 输入框左右抖动三次。
  private shakeInput(isName: boolean): void {
    const kf: KeyframeState[] = [
      {
        duration: 140,
        curve: BEZIER_0202_CURVE,
        event: (): void => {
          if (isName) {
            this.nameShake = 24
          } else {
            this.urlShake = 24
          }
        }
      },
      {
        duration: 140,
        curve: BEZIER_0202_CURVE,
        event: (): void => {
          if (isName) {
            this.nameShake = 0
          } else {
            this.urlShake = 0
          }
        }
      }
    ]
    this.getUIContext().keyframeAnimateTo({ delay: 0, iterations: 3 }, kf)
  }

  // 从相册选择图片并记录其 URI。
  private pickIcon(): void {
    try {
      const photoPicker = new photoAccessHelper.PhotoViewPicker()
      const options = new photoAccessHelper.PhotoSelectOptions()
      options.MIMEType = photoAccessHelper.PhotoViewMIMETypes.IMAGE_TYPE
      options.maxSelectNumber = 1
      photoPicker.select(options).then((result: photoAccessHelper.PhotoSelectResult) => {
        if (result.photoUris.length > 0) {
          this.pickedIcon = result.photoUris[0]
        }
      }).catch((error: BusinessError) => {
        console.error(`pick icon failed: ${error.message}`)
      })
    } catch (error) {
      console.error('open photo picker failed')
    }
  }

  // 按可用宽度从最大列数递减试排，多彩模式预留一列宽度。
  private manageColumns(): number {
    const unit = this.favSize() + 18
    const cap = Math.floor(540 / unit)
    const penalty = this.transparentBg() ? 0 : 1
    let fit = Math.floor(cap / 2)
    for (let i = cap; i >= 0; i--) {
      if (this.screenW >= (i + penalty) * unit) {
        fit = i
        break
      }
    }
    return Math.max(fit, this.homeFirstRow)
  }

  private manageColumnsTemplate(): string {
    let tpl = ''
    for (let i = 0; i < this.manageColumns(); i++) {
      tpl += '1fr '
    }
    return tpl.trim()
  }

  // H padding = max(0, (屏宽 − unit×cols)/2)
  private manageHPad(): number {
    const unit = this.favSize() + 18
    return Math.max(0, (this.screenW - unit * this.manageColumns()) / 2)
  }

  // 宽高缺一时取另一边，两者都为零时使用 48vp。
  private favSize(): number {
    if (this.settings.homeFavWidth !== 0) {
      return this.settings.homeFavWidth
    }
    return this.settings.homeFavHeight !== 0 ? this.settings.homeFavHeight : 48
  }

  private favHeight(): number {
    if (this.settings.homeFavHeight !== 0) {
      return this.settings.homeFavHeight
    }
    return this.settings.homeFavWidth !== 0 ? this.settings.homeFavWidth : 48
  }

  // 按短边的一半计算圆角比例。
  private favRadius(): number {
    const size = Math.min(this.favSize(), this.favHeight())
    return size / 2 * (this.settings.homeFavCorner / 100)
  }

  // 按预览框的半径计算圆角。
  private previewRadius(): number {
    return 42 / 2 * (this.settings.homeFavCorner / 100)
  }

  // 占位图圆角最多为预览框宽度的一半。
  private placeholderRadius(): number {
    return Math.min(42 * (this.settings.homeFavCorner / 100), 21)
  }

  private showFavicon(): boolean {
    return HOME_FAV_ICON_STYLES[this.settings.homeFavIconStyle] === '图标优先'
  }

  // 透明模式下省略图标底色。
  private transparentBg(): boolean {
    return HOME_FAV_SHADOWS[this.settings.homeFavShadow] === '透明'
  }

  private favColor(item: HomeFavRec): string {
    if (this.transparentBg()) {
      return ''
    }
    return this.favColors[item.url] ?? ''
  }
}

// 收藏管理宫格项包含图标、删除按钮和单行标题。
@ComponentV2
struct FavManageCell {
  @Param item: HomeFavRec = new HomeFavRec()
  @Param iconMode: boolean = true
  @Param transparentBg: boolean = false
  @Param favColorStr: string = ''
  @Param favW: number = 54
  @Param favH: number = 54
  @Param favRadiusV: number = 27
  @Event onTap: () => void = () => {}
  @Event onDelete: () => void = () => {}
  @Local pressed: boolean = false

  build() {
    Column() {
      Stack({ alignContent: Alignment.TopEnd }) {
        if (this.iconMode && this.item.icon !== '') {
          Image(this.item.icon)
            .width(this.favW)
            .height(this.favH)
            .borderRadius(this.favRadiusV)
            .objectFit(ImageFit.Cover)
            .draggable(false)
        } else {
          // 透明底使用主题前景色，多彩底使用白色首字。
          Stack() {
            if (this.item.title !== '') {
              Text(firstCodePoint(this.item.title))
                .fontSize('15fp')
                .fontColor(this.transparentBg ? $r('app.color.fg') : Color.White)
                .maxLines(1)
            }
          }
          .width(this.favW)
          .height(this.favH)
          .borderRadius(this.favRadiusV)
          .backgroundColor(this.transparentBg ? Color.Transparent : this.favColorStr)
        }
        UiaIcon({
          icon: $r('app.media.uia_ic_fav_clear'),
          iconName: 'ic_close',
          iconSize: 28,
          iconColor: '#FFFFFFFF',
          imageDraggable: false
        })
          .padding(5)
          .offset({ x: 8, y: -8 })
          .opacity(0.267)
          .onClick(() => {
            this.onDelete()
          })
      }
      .width(this.favW)
      .height(this.favH)
      .margin({ left: 9, right: 9, top: 4 })
      Text(this.item.title)
        .fontSize('10fp')
        .fontColor($r('app.color.fg'))
        .width(this.favW)
        .height(20)
        .margin({ top: 2, bottom: 4 })
        .maxLines(1)
        .textOverflow({ overflow: TextOverflow.Ellipsis })
        .textAlign(TextAlign.Center)
    }
    .backgroundColor(this.pressed ? '#30808080' : Color.Transparent)
    .borderRadius(18)
    .onTouch((event: TouchEvent) => {
      if (event.type === TouchType.Down) {
        this.pressed = true
      } else if (event.type === TouchType.Up || event.type === TouchType.Cancel) {
        this.pressed = false
      }
    })
    .onClick(() => {
      this.onTap()
    })
  }
}
