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
import { resolveScanTarget } from '../common/ScanLauncher'
import { deleteFaviconCache, probeFaviconCache, saveImageFaviconCache } from '../common/FavIcons'
import { UiaIcon } from './UiaIcon'

// ma.e1「管理收藏」底部弹层：v0（管理页）+ o（编辑页）双页（layout s.xml / z.xml 复刻）
@ComponentV2
export struct HomeFavEditor {
  private readonly edgeStretch: EdgeStretch = new EdgeStretch(this.getUIContext())
  // f1.k()：打开时主页首行收藏数（q4.U4 的 count）
  @Param homeFirstRow: number = 0
  @Event onClose: () => void = () => {}
  // u9.n.e().u(true) → favoriteChanged：保存/删除/撤销/拖拽后通知主页刷新
  @Event onFavsChanged: () => void = () => {}
  @Local page: number = 0
  @Local favs: HomeFavRec[] = []
  @Local favColors: Record<string, string> = {}
  // 编辑页状态（o：f8042v0 编辑项 + f8044x0 图标状态机 null|''|path）
  private editingItem: HomeFavRec | null = null
  @Local editName: string = ''
  @Local editUrl: string = ''
  private pickedIcon: string | null = null
  // n.i 抖动：translationX 0→24dp→0，iterations 3、PathInterpolator(0.2,0.2,0.8,0.8)
  @Local nameShake: number = 0
  @Local urlShake: number = 0
  private lastDoneAt: number = 0
  // h3 删除 + a6.h snackbar 撤销（n.t 单例队列：新删旧除）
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

  // 多彩底色 = 网址 MD5 派生（w3.o + p8.d.j），与 HomePage 同源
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
      // e1：ViewPager2 双页（v0=管理、o=编辑），setUserInputEnabled(false)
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
      // a6.h snackbar：BOTTOM|CENTER_HORIZONTAL，margin l/r16 top16 bottom120、时长 3500ms（带动作）
      if (this.snackbarVisible) {
        Row() {
          // h.g：msg 14sp、maxWidth 360、T(1,14) padV14 + N(1,4) padH4
          Text(this.snackbarMsg)
            .fontSize('14fp')
            .fontColor($r('app.color.home_fav_snackbar_text'))
            .padding({ left: 4, right: 4, top: 14, bottom: 14 })
            .constraintSize({ maxWidth: 360 })
            .layoutWeight(1)
            .maxLines(1)
            .textOverflow({ overflow: TextOverflow.Ellipsis })
          // h.c：动作 minW/maxW 56/200、14sp accent 粗体、setAllCaps、F(1,8) 四边 8dp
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
    // e1：ViewPager2 bg attr a4 + 圆角 dimen ae=18dp
    .backgroundColor($r('app.color.home_fav_sheet_bg'))
    .borderRadius({ topLeft: 18, topRight: 18 })
  }

  // v0 管理页（A1）：标题 wrap×48dp（dimen g）CENTER_HORIZONTAL（h(9)），Z2 置字 16sp 粗体
  // fg、r3.r 单行 END 省略；完成 h(8)=ALIGN_PARENT_END + g(144) 上下对齐标题、N(1,16) padH16，
  // W2 置字 14sp attr a8=accent、r3.r，点击 → f1.j(true) 关弹层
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
      // RecyclerView：cols = max(fit, f1.k())，H padding 居中公式（v0.j3）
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
          // ItemTouchHelper dragDirs=51：落手换位（from≠to）→ favoriteChanged + DB reorder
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

  // o 编辑页（layout s.xml）：by 返回 48dp pad13 → 回管理页；
  // fk 标题 toRightOf(by)/toLeftOf(ew)（style a0→a7：16sp 粗体 fg 单行省略，s.xml 覆盖 pad/margin=0）；
  // ew 完成 style x（@dimen/a_=14sp、@color/p 固定色、minWidth56）alignParentEnd 上下对齐 fk → m3()；
  // c6 预览 42dp + c0 × 徽标；b1/b2 输入 style z→a1（14sp fg、hint ae、bg drawable/x、padV8、单行）
  @Builder
  EditPage() {
    Column() {
      Row() {
        // by：返回 48dp（dimen g）pad13（dimen e），src b0、tint attr a_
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
        // ew：完成 style x（minWidth56、gravity center、14sp @color/p 无夜间覆盖）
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
        // c6：预览 42dp（文字模式 bit21 整块隐藏，b1/b2 变全宽）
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
              // w3.p 占位：bg #20C0C0C0、1dp 虚线 #40000000、
              // 内嵌 aw（+）18dp tint attr ac、inset12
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
            // c0：× 徽标 28dp pad5、margin top/end −8，tint #55ffffff alpha0.8（有图才显）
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
          // o.Y2：仅占位态（c0 GONE）点击开 picker
          .onClick(() => {
            if (this.pickedIcon === null || this.pickedIcon === '') {
              this.pickIcon()
            }
          })
          .gesture(LongPressGesture({ repeat: false, duration: 500 }).onAction(() => {
            // o.b3：长按 = 清除（h3）
            this.clearIcon()
          }))
        }
        Column() {
          // b1：标题输入（hint kq 标题、actionNext）。style z→a1：14sp fg、padV8、单行；
          // bg drawable/x：item 负 inset −2dp 裁掉上/左/右描边 → 仅剩底部 1dp @color/o 下划线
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
          // b2：地址输入（hint kr 地址、actionDone）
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

  // 进入编辑（f1.m + o.n3）：表单回填、图标按当前项状态
  private openEdit(item: HomeFavRec): void {
    this.editingItem = item
    this.editName = item.title
    this.editUrl = item.url
    this.pickedIcon = item.icon !== '' ? item.icon : null
    this.nameShake = 0
    this.urlShake = 0
    this.page = 1
  }

  // o.m3：300ms 防抖；title 不 trim 查空、url trim 查空；空 → 抖动 + toast 必填；
  // url = a2.w（合法 URI 规范化、否则搜索引擎 URL）；成功 → favoriteChanged + 回管理页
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
    const target = resolveScanTarget(url, this.settings.engineKey, this.settings.activeEngineTemplate())
    const ctx = this.getUIContext().getHostContext()
    // c3 图标语义：pickedIcon null=保持原 icon、''=清除、path=新图标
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
      // o.a3：iS<0 → toast zz（操作失败）
      console.error(`update home fav failed: ${error.message}`)
      this.showToast($r('app.string.operation_failed'))
    })
  }

  // o.h3：清除图标（j3("") + f8044x0 = ""）
  private clearIcon(): void {
    this.pickedIcon = ''
  }

  // v0.h3：移除列表项 + DB delete + favoriteChanged + snackbar（n.t：Y0(home_fav_deleted, title)）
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
    // a6.h：带动作 3500ms
    this.snackbarTimer = setTimeout(() => {
      this.snackbarVisible = false
      this.pendingUndo = null
      this.pendingUndoIndex = -1
      this.snackbarTimer = -1
    }, 3500)
  }

  // v0.T2：撤销 → DB 重插（新 rowid）+ 按原下标插回 + favoriteChanged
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

  // n.i：toast「%s 为必填项」用输入框 hint 作 %s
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

  // x.Y 抖动：translationX 0→24dp→0、iterations 3、PathInterpolator(0.2,0.2,0.8,0.8)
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

  // 相册选图（s5.e picker）：URI 直接作为图标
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

  // v0.j3：unit = 图标宽 + 18；cap = 540/unit；透明模式无惩罚、多彩 +1 列门槛；
  // fit 初值 cap/2（j3 兜底 i12 = iH/2），循环 cap 递减首个 screenW ≥ (n+penalty)×unit；cols = max(fit, f1.k())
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

  // j0：宽、高任一为 0 时以另一边补齐，双 0 兜底 48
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

  // j0：radius = corner% × min(宽,高) / 2
  private favRadius(): number {
    const size = Math.min(this.favSize(), this.favHeight())
    return size / 2 * (this.settings.homeFavCorner / 100)
  }

  // o.W2：预览 radius = corner% × 42 / 2
  private previewRadius(): number {
    return 42 / 2 * (this.settings.homeFavCorner / 100)
  }

  // o.W2/Z2：占位 GradientDrawable cornerRadius = iC×2 = corner% × 42，渲染钳到 42dp 盒一半
  private placeholderRadius(): number {
    return Math.min(42 * (this.settings.homeFavCorner / 100), 21)
  }

  private showFavicon(): boolean {
    return HOME_FAV_ICON_STYLES[this.settings.homeFavIconStyle] === '图标优先'
  }

  // g9.c.e()：bit22 透明（无底色）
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

// z.xml + j0：管理宫格单元。根 bg @drawable/p（pressed #30808080 圆角18dp）；
// f0 图标框（margin l/r9 top4、文字模式首字母 15dp/多彩底、透明 → 字色 fg）；
// bz × 徽标 28dp pad5 margin top/end −8 src bb tint #55ffffff alpha0.8 恒显；
// f1 标题 10dp fg 高20 margin t2 b4 maxLines1 宽=图标宽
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
          // 首字母（j0：p.a 标题首码点），透明 → 字色 attr ad=fg；非透明 → 白字多彩底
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
        // bz × 徽标：UiaIcon 纯白 + opacity 0.267 = tint #55ffffff × alpha 0.8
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
      // f1 标题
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
