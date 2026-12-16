import { showViaToastOptions } from './ViaToast'
import { curves, display } from '@kit.ArkUI'
import { pasteboard, emitter } from '@kit.BasicServicesKit'
import { common } from '@kit.AbilityKit'
import { systemShare } from '@kit.ShareKit'
import { uniformTypeDescriptor as utd } from '@kit.ArkData'
import { photoAccessHelper } from '@kit.MediaLibraryKit'
import { TabStore } from '../common/TabStore'
import { BrowserDb } from '../common/Database'
import { HomeFavRec } from '../common/Types'
import { AppSettings } from '../common/Settings'
import { ACCELERATE_DECELERATE_CURVE, dialogTransition, BEZIER_0202_CURVE } from '../common/Transitions'
import { isUrlLike, normalizeUrl } from '../common/SearchEngines'
import {
  HOME_ADV_AREAS,
  HOME_FAV_ICON_STYLES,
  HOME_FAV_SHADOWS,
  HOME_LOGO_STYLES,
  HOME_LOGO_TYPES,
  HOME_PILL_HEIGHT,
  HOME_PILL_STYLES,
  homeFavColor
} from '../common/HomeStyle'
import { HOME_FAVICON_UPDATED_EVENT_ID, probeFaviconCache } from '../common/FavIcons'
import { HomeFavEditor } from './HomeFavEditor'
import { ContextMenuPopup, CtxMenuEntry, filterCtxEntries } from './ContextMenuPopup'
import { computeDialogWidthVp } from './ViaDialogCard'
// GestureTouchEvent 横滑前进/后退：主页与网页共用同一套横滑状态机，
// 故主页覆盖层与 TabWeb 共用同一套横滑实现
import { SwipeNavGesture } from '../common/SwipeNavGesture'
import { SwipeNavIndicator } from './SwipeNavIndicator'
import {
  HomeCssDecls,
  HomeRowCssModifier,
  HomeStackCssModifier,
  HomeTextCssModifier,
  parseHomeCss
} from '../common/HomeCss'

// 主页注入的 CSS：
//   writer.a("#content { top: 25%; transition: 0.14s; }")
// `transition: 0.14s` 是简写，等价 `transition: all 0.14s ease 0s` —— 即 **所有**可动画属性
// （transform、opacity、top）的变化都被 140ms、CSS 默认 ease（cubic-bezier(.25,.1,.25,1)）过渡。
// 这对两条脚本路径都成立（脚本里 `el.style.x = ...` 同样触发 CSS transition）：
//   ① initGesture 的 touchmove 每帧写 transform/opacity → 被 140ms ease 平滑（跟手带滞后）；
//   ② triggerSearchBar 的 transform/opacity 下沉与回位 → 同一条 140ms ease。
// 该 transition 仅在此分支（搜索区「展示」）注入；搜索区「隐藏」时只写
//   "#content { top: 18px; } .search_part { display: none; }" —— 不含 transition，
// 即隐藏态下变化是瞬时跳变，必须区别对待。
const CSS_EASE_CURVE: ICurve = curves.cubicBezierCurve(0.25, 0.1, 0.25, 1.0)
const HOME_TRANSITION_MS: number = 140

@ComponentV2
export struct HomePage {
  private tabStore: TabStore = TabStore.getInstance()
  private db: BrowserDb = BrowserDb.getInstance()
  private settings: AppSettings = AppSettings.getInstance()
  @Event onSearchTap: () => void = () => {}
  @Event onScanResult: (text: string) => void = (text: string): void => {}
  @Event onLogoTap: () => void = () => {}
  // 长按菜单「定制菜单」等条目跳转设置页
  @Param onOpenPage: (page: string) => void = (_page: string): void => {}
  // 原生搜索面板打开时下拉手势禁用（window.via.cmd(515)==0）
  @Param searchOpen: boolean = false
  // 主页触摸事件同样喂竖滑隐藏状态机
  @Param onAutoHideTouch: (action: number, x: number, y: number) => void =
    (_action: number, _x: number, _y: number): void => {}
  // 定制页预览态：滑动返回容器以 onInterceptTouchEvent 截获预览 WebView 的横滑
  // （44dp 放大 slop），预览内横滑切换/指示层不响应、由页面级滑动返回接管；
  // 竖滑（下拉联动）不拦截，照常喂预览。
  @Param preview: boolean = false
  // 横滑前进/后退状态机 + 指示层状态（主页与网页共用一个手势实例）
  @Local swipeIndicatorVisible: boolean = false
  @Local swipeIndicatorShift: number = 0
  @Local swipeIndicatorAlpha: number = 1
  @Local swipeIndicatorForward: boolean = false
  private swipeNavWidth: number = 0
  private swipeNavHeight: number = 0
  private swipeNav: SwipeNavGesture = new SwipeNavGesture(4, 500)
  // parallelGesture 的 PanGesture 参数载体：预览态运行期改为仅竖向
  // （手势绑定不支持三目切换，动态改属性走 PanGestureOptions，见 FAQ 640）
  private panOptions: PanGestureOptions = new PanGestureOptions({ fingers: 1, direction: PanDirection.All, distance: 5 })
  @Local favs: HomeFavRec[] = []
  @Local favColors: Record<string, string> = {}
  @Local searchShift: number = 0
  // #content 唯一的不透明度载体（两条脚本路径轮流写，见 build 内注释）
  @Local contentFade: number = 1
  @Local pullShift: number = 0
  @Local atTop: boolean = true
  @Local scrollY: number = 0
  @Local showEditor: boolean = false
  // e1.b3 高度状态：打开时按首行位置两段式更新（openFavManager）
  @Local editorSheetHeightVp: number = 0
  // 长按收藏触点菜单
  @Local ctxMenuVisible: boolean = false
  @Local ctxEntries: CtxMenuEntry[] = []
  @Local ctxAnchorX: number = 0
  @Local ctxAnchorY: number = 0
  private ctxCandidates: CtxMenuEntry[] = []
  // 「编辑」(14)：ma.h0 编辑对话框
  private editDialogId: number = -1
  private editingFavId: number = -1
  @Local editName: string = ''
  @Local editUrl: string = ''
  @Local editIcon: string = ''
  @Local editNameShake: number = 0
  @Local editUrlShake: number = 0
  // 屏幕宽高（vp），用于按屏宽/屏高的媒体查询分档
  private screenW: number = 360
  private screenH: number = 780
  // 主页实际视口宽高（vp）：媒体查询 min-width/min-height 匹配的是 WebView 视口，
  // 即「屏幕 - 状态栏 - 地址栏 - 操作栏」，不等于物理屏幕高
  @Local vpW: number = 0
  @Local vpH: number = 0
  // 主页自定义 CSS（csstheme）解析结果：@Computed 直接依赖 settings.customCss
  //（@Trace）→ 保存 CSS 的当下主页即刷新，无需重建标签页
  @Computed
  get cssDecls(): HomeCssDecls {
    return parseHomeCss(this.settings.customCss)
  }
  // 搜索区 display:none 时 #content top 固定 18px、.search_part 不渲染
  @Computed
  get cssSearchHidden(): boolean {
    return this.cssDecls.displayNone('.search_part')
  }
  // #bookmark_part display:none → 收藏区整块不渲染
  @Computed
  get cssFavsHidden(): boolean {
    return this.cssDecls.displayNone('#bookmark_part') || this.cssDecls.displayNone('#box_container')
  }
  @Computed
  get logoCssModifier(): HomeTextCssModifier {
    return new HomeTextCssModifier(this.cssDecls, ['.logo'])
  }
  @Computed
  get pillCssModifier(): HomeRowCssModifier {
    return new HomeRowCssModifier(this.cssDecls, ['.search_bar', '#search_input'])
  }
  @Computed
  get titleCssModifier(): HomeTextCssModifier {
    return new HomeTextCssModifier(this.cssDecls, ['.title'])
  }
  @Computed
  get urlCssModifier(): HomeTextCssModifier {
    return new HomeTextCssModifier(this.cssDecls, ['.url'])
  }
  @Computed
  get favStackCssModifier(): HomeStackCssModifier {
    return new HomeStackCssModifier(this.cssDecls, ['.overlay', '.box'])
  }
  @Computed
  get rootCssModifier(): HomeStackCssModifier {
    return new HomeStackCssModifier(this.cssDecls, ['body', 'html', '#content'])
  }
  // body background: url(...) → 主页背景图
  @Computed
  get cssBgUrl(): string {
    return this.cssDecls.urlValue(['body', 'html', '#content'])
  }
  // .search_part 隐藏（CSS）与 homeAdvArea=隐藏（设置项）取并集
  private searchPartHidden(): boolean {
    return this.cssSearchHidden || HOME_ADV_AREAS[this.settings.homeAdvArea] === '隐藏'
  }
  // #content 的 transition 只在搜索区「展示」分支注入，
  // 隐藏分支无 transition → 用这条 public 标志决定 animateTo 是否带参数。
  private contentTransitionEnabled(): boolean {
    return HOME_ADV_AREAS[this.settings.homeAdvArea] === '展示'
  }

  // #content 的 CSS transition 作用于 transform / opacity 变化（0.14s ease）。
  // 鸿蒙侧凡改动 searchShift / contentFade / pullShift 的赋值都要经这里包一层，
  // 才等价于 CSS transition；搜索区「隐藏」时无 transition，直接落值。
  private contentAnimate(duration: number, curve: ICurve, event: () => void): void {
    if (!this.contentTransitionEnabled()) {
      event()
      return
    }
    this.getUIContext().animateTo({ duration: duration, curve: curve }, event)
  }

  aboutToAppear(): void {
    this.swipeNav = new SwipeNavGesture(4, this.getUIContext().px2vp(500))
    emitter.on({ eventId: HOME_FAVICON_UPDATED_EVENT_ID }, () => {
      this.reload()
    })
    // 定制页预览态：横滑识别关闭（滑动返回容器截获预览横滑，交给页面级滑动返回），
    // 竖滑识别保留（不拦截竖向，下拉联动照常喂预览）。
    if (this.preview) {
      this.panOptions.setDirection(PanDirection.Vertical)
    }
    // 横滑状态机宿主绑定（主页触点：TabStore 用当前标签导航）
    // （ArkTS 禁无类型对象字面量，用 lambda 字段逐项绑定，与 TabWeb 同款）
    this.swipeNav.onNavigate = (action: number): void => {
      // 1=后退（退到底关标签）、2=前进（到底重开最近关闭）
      const tab = this.tabStore.current()
      if (action === 1) {
        this.tabStore.goBack(tab)
      } else if (action === 2) {
        this.tabStore.goForward(tab)
      }
    }
    this.swipeNav.onSetIcon = (forward: boolean): void => {
      this.swipeIndicatorForward = forward
    }
    this.swipeNav.indicatorWidth = (): number => 72
    this.swipeNav.viewportWidth = (): number => this.swipeNavWidth
    this.swipeNav.edgeGapVp = (): number => this.getUIContext().px2vp(10)
    this.swipeNav.setIndicatorAlpha = (alpha: number): void => {
      if (alpha === 0) {
        // ALPHA 1→0 300ms 加速减速插值器，结束复位（防 alpha=0 残留）
        this.getUIContext().animateTo({
          duration: 300,
          curve: ACCELERATE_DECELERATE_CURVE,
          onFinish: (): void => {
            this.swipeIndicatorVisible = false
            this.swipeIndicatorAlpha = 1
            this.swipeIndicatorShift = 0
          }
        }, () => {
          this.swipeIndicatorAlpha = 0
        })
      } else {
        this.swipeIndicatorAlpha = alpha
      }
    }
    this.swipeNav.setIndicatorTranslationX = (x: number): void => {
      this.swipeIndicatorShift = x
    }
    this.swipeNav.setIndicatorVisible = (visible: boolean): void => {
      this.swipeIndicatorVisible = visible
    }
    this.swipeNav.animateIndicatorBack = (targetX: number, durationMs: number): void => {
      this.getUIContext().animateTo({ duration: durationMs, curve: ACCELERATE_DECELERATE_CURVE }, () => {
        this.swipeIndicatorShift = targetX
      })
    }
    this.swipeNav.resetIndicator = (): void => {
      this.swipeIndicatorVisible = false
      this.swipeIndicatorAlpha = 1
      this.swipeIndicatorShift = 0
    }
    try {
      const d = display.getDefaultDisplaySync()
      this.screenW = d.width / d.densityPixels
      this.screenH = d.height / d.densityPixels
    } catch (error) {
      console.error('get display failed')
    }
    this.reload()
  }

  // 方向位（主页触点，实时查询当前标签）：
  //   bit1 后退 =（可后退 || 非主页）；bit2 前进 =（可前进 || 有最近关闭）。
  // 主页与网页同源导航栈：从网页退回主页时可后退，右滑回网页；
  // 有最近关闭标签时左滑重开。canScrollHorizontally 位 ArkWeb 无等价接口，不实现。
  private directionBits(): number {
    if (!this.settings.swipeSwitchTab) {
      return 0
    }
    const tab = this.tabStore.current()
    let bits = 0
    if (this.tabStore.canNavigateBack(tab)) {
      bits |= 1
    }
    if (this.tabStore.canNavigateForward(tab)) {
      bits |= 2
    }
    return bits
  }

  // 取手势触点屏幕绝对坐标（TabWeb.gestureGlobalPoint 同款）：
  // ArkUI 把 globalX/globalY 放在 GestureEvent.fingerList[i]，语义等同触点的
  // 屏幕绝对坐标。fingerList 为空或元素 undefined
  // （捏合缩放的补偿分发会出现）时退回 0,0——直接读属性会 JS_ERROR 闪退。
  private gestureGlobalPoint(event: GestureEvent): number[] {
    const fingers = event.fingerList
    if (fingers !== undefined) {
      for (let i = 0; i < fingers.length; i++) {
        const finger = fingers[i]
        if (finger !== undefined && finger !== null) {
          return [finger.globalX, finger.globalY]
        }
      }
    }
    return [0, 0]
  }

    // 菜单窗口以 content 左上角为原点，转换应用窗口坐标为 HomePage 视口坐标。
  private anchorPoint(event?: GestureEvent): number[] {
    if (event === undefined) {
      return [this.vpW / 2, this.vpH / 2]
    }
    const p = this.gestureGlobalPoint(event)
    try {
      const rect = this.getUIContext().getComponentUtils().getRectangleById('homeRoot')
      const off = rect.windowOffset
      return [p[0] - this.getUIContext().px2vp(Number(off.x)), p[1] - this.getUIContext().px2vp(Number(off.y))]
    } catch (error) {
      return p
    }
  }

  // 长按收藏（首页收藏）分支：
  // 后台打开/新标签打开（网络地址）、排序(32)、编辑(14)、删除(15)、
  // 复制链接(3)、分享(31)，hiddenctxmenus 过滤 + 尾项同 Z7（size2=3）
  private openFavContextMenu(item: HomeFavRec, event?: GestureEvent): void {
    const anchor = this.anchorPoint(event)
    const networkLink = item.url.startsWith('http://') || item.url.startsWith('https://')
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
      this.db.deleteHomeFav(item.id).then(() => {
        this.reload()
      }).catch(() => {
        console.error('delete home fav failed')
      })
    }))
    candidates.push(new CtxMenuEntry(3, $r('app.string.copy_link'), (): void => {
      this.copyText(item.url)
    }))
    candidates.push(new CtxMenuEntry(31, $r('app.string.share'), (): void => {
      this.shareLink(item.url)
    }))
    this.ctxCandidates = candidates
    this.ctxAnchorX = anchor[0]
    this.ctxAnchorY = anchor[1]
    this.applyFavFilter(false)
    if (this.ctxEntries.length > 0) {
      this.ctxMenuVisible = true
    }
  }

  // Z7 尾段过滤（iC==1 分支 size2=3，见 ContextMenuPopup.filterCtxEntries）
  private applyFavFilter(expand: boolean): void {
    this.ctxEntries = filterCtxEntries(this.ctxCandidates, this.settings.longPressHidden, expand, 3,
      $r('app.string.more_options'), $r('app.string.customize_menu'),
      (): void => {
        this.applyFavFilter(true)
        this.ctxMenuVisible = true
      }, (): void => {
        this.onOpenPage('longPressCustom')
      })
  }

  private closeCtxMenu(): void {
    this.ctxMenuVisible = false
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
  private saveEditFav(): void {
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
    this.db.updateHomeFav(this.editingFavId, name, normalizeUrl(url), this.editIcon).then(() => {
      this.closeEditDialog()
      this.reload()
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

  private reload(): void {
    this.db.listHomeFavs().then((items: HomeFavRec[]) => {
      this.favs = items
      this.loadFavColors(items)
      this.fillCachedFavIcons(items)
    }).catch((error: BusinessError) => {
      console.error(`list home favs failed: ${error.message}`)
    })
  }

  // 主页生成期按网址探测图标缓存文件：存在即显示站点图标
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

  // 多彩底色 = 网址 MD5 派生（见 HomeStyle.homeFavColor），异步预计算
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
    Stack() {
      // 背景图与不透明度遮罩都由外壳全屏绘制，主页内容透明叠其上
      // —— 此处不再自绘背景图与遮罩，
      // 壁纸+遮罩由 Index 根部全屏画一份，工具栏区域与视口统一无接缝。
      Scroll() {
      Column() {
      // #content top 按屏高分档：62/87/135/195/255px，低于 250px 用 25%
      // CSS .search_part{display:none} 时固定 18px（隐藏分支）
      Column()
        .height(this.searchPartHidden() ? 18 : this.contentTopOffset())

      if (!this.searchPartHidden()) {
        // #content（max-width:600 居中）内
        //   .search_part { display:table; width:90%; max-width:600px; margin:0 auto 20px }
        //     ├ <a class="logo">（inline，body text-align:center 继承居中）
        //     └ .search_bar_wrapper { width:100%; margin:15px auto 0 }
        //         └ .search_bar { width:100%; margin:0; height:46px }
        // logo 与搜索栏同属此 90% 容器：搜索栏 width:100% 相对的是 .search_part，
        // 绝非相对 #content 全屏宽。故二者必须包进同一个 90% Column，
        // 否则搜索栏 .width('100%') 会撑满整屏（应为 90% 居中窄栏）。
        Column() {
          // .search_part（父 Column 默认 HorizontalAlign.Center → margin:0 auto）
          Column() {
            if (HOME_LOGO_TYPES[this.settings.homeLogoType] === '文字') {
              Text(this.settings.homeLogoText)
                .fontSize(`${this.settings.homeLogoSize}fp`)
                .fontColor($r('app.color.home_text'))
                .fontWeight(this.logoBold())
                .fontStyle(this.logoItalic())
                // .logo 为 white-space:normal + overflow:auto，无行数限制
                .textAlign(TextAlign.Center)
                // 用户 CSS .logo { color/font-size/... } 追加在默认样式之后（后写覆盖先写）
                .attributeModifier(this.logoCssModifier)
            } else if (HOME_LOGO_TYPES[this.settings.homeLogoType] === '图片'
              && this.settings.homeLogoImage !== '') {
              Image(this.toFileUrl(this.settings.homeLogoImage))
                .width(this.logoWidth())
                .height(this.logoHeight())
                .borderRadius(this.logoRadius())
                // 所有 logo 图（含自定义图）都走 img.smaller，object-fit:cover
                .objectFit(ImageFit.Cover)
            } else if (HOME_LOGO_TYPES[this.settings.homeLogoType] === 'HTML 代码'
              && this.settings.homeLogoHtml !== '') {
              RichText(this.settings.homeLogoHtml)
                .width(this.logoWidth())
                .height(this.logoHeight())
            } else if (HOME_LOGO_TYPES[this.settings.homeLogoType] === '默认') {
              Image($rawfile('logo.png'))
                .width(this.logoWidth())
                .height(this.logoHeight())
                .borderRadius(this.logoRadius())
                // img.smaller 为 object-fit: cover
                .objectFit(ImageFit.Cover)
            }
          }
          .width('100%')
          // logo 是 <a onclick="window.via.cmd(257)">：
          // 点击打开书签管理页，并非进入主页定制设置。
          .onClick(() => {
            this.onLogoTap()
          })

          // .search_bar 内 #search_submit 默认 display:none、#search_input value=""：
          // 静态主页搜索框是纯描边空 pill，不含图标与占位文字
          Row()
          .height(HOME_PILL_HEIGHT)
          .width('100%')
          .backgroundColor(this.pillBackground())
          // `.search_bar { background: rgba(...,α); <str6> }`。
          // str6 仅在 usingBlur==true 时写
          // "backdrop-filter: blur(10px);"。
          // 即毛玻璃只做「背后内容模糊」，底色一律由 rgba 的 α 决定。
          // 不能用 backgroundBlurStyle(BlurStyle.*)：该材质自带背板色/蒙层，与 backgroundColor 的 α 无关，
          // 表现为「不透明度 0 仍有一层蒙版」。改用 backdropBlur 对应 backdrop-filter。
          .backdropBlur(this.settings.homeAdvEffect === 1 ? 10 : 0)
          // 官方 ts-universal-attributes-border / faqs-arkui-1376：border 的适用范围大于 borderRadius，
          // 两者都生效要求 border 配置在 borderRadius **之前**；否则 border 缺省的 radius=0 会覆盖圆角，
          // 搜索框变方角并显出一整圈突兀描边（应是圆角的下划线）。
          .border(this.pillBorder())
          .borderRadius(this.pillRadius())
          // 用户 CSS .search_bar/#search_input 的 background(-color)/border-radius/opacity
          .attributeModifier(this.pillCssModifier)
          // .search_bar 无任何按压态样式，故不加 stateStyles
          // .search_bar_wrapper margin:15px auto 0（仅 top 15）；bottom 20 归 .search_part
          .margin({ top: 15 })
          .onClick(() => {
            // triggerSearchBar：内容上滑 72px 渐隐后唤起搜索
            this.animateToSearch()
          })
        }
        // .search_part：width:90%; max-width:600px; margin:0 auto 20px
        .width('90%')
        .constraintSize({ maxWidth: 600 })
        .margin({ bottom: 20 })
      }

      if (this.favs.length > 0 && !this.cssFavsHidden) {
        Grid() {
          ForEach(this.favs, (item: HomeFavRec) => {
            GridItem() {
                // .url { margin: 2px 0 0 } —— 间距只有 2，不能再叠 Column space
                Column() {
                  Stack() {
                    // .title：宽=图标宽、行高=高=图标高、字号 15
                    if (!this.showFavicon() || item.icon === '') {
                      Text(this.iconText(item))
                      .fontSize('15fp')
                      // .title color = !config.d() ? str17 : "#ffffff"
                      // d()=多彩底色被禁用（本工程「透明」）→ 恒白字；多彩时用标题灰
                      .fontColor(this.favColor(item) === '' ? Color.White : this.favTextColor())
                      .textAlign(TextAlign.Center)
                      .width('100%')
                      .height('100%')
                      // line-height = height = 图标高 → 文字垂直居中
                      .align(Alignment.Center)
                      // .title 恒叠加 brightness(75%)
                      // 用户 CSS .title { color/font-size/... }
                      .attributeModifier(this.titleCssModifier)
                    }
                    if (this.showFavicon() && item.icon !== '') {
                      Image(item.icon)
                        .width('100%')
                        .height('100%')
                        .borderRadius(this.favRadius())
                        .objectFit(ImageFit.Contain)
                    }
                  }
                  .width(this.favSize())
                  .height(this.favHeight())
                  .borderRadius(this.favRadius())
                  .backgroundColor(this.showFavicon() && item.icon !== ''
                    ? Color.Transparent
                    : (this.favColor(item) === '' ? Color.Transparent : this.favColor(item)))
                  .clip(true)
                  // 用户 CSS .overlay/.box { border-radius/... }
                  .attributeModifier(this.favStackCssModifier)
                  // .url：宽=图标宽、margin-top 2px、height/line-height 20px、
                  // font-size 10px、overflow:hidden + text-overflow:clip（仅两行：图标字 + 名称）
                  Text(item.title)
                    .fontSize('10fp')
                    .fontColor(this.favTextColor())
                    .width(this.favSize())
                    .height(20)
                    .margin({ top: 2 })
                    .maxLines(1)
                    // line-height 20 = height 20 → 单行垂直居中
                    .align(Alignment.Center)
                    .textOverflow({ overflow: TextOverflow.Clip })
                    // 用户 CSS .url { color/font-size/... }
                    .attributeModifier(this.urlCssModifier)
                }
                .padding({ top: 4, bottom: 4 })
              }
              .margin({ left: 9, right: 9 })
              .onClick(() => {
                this.tabStore.navigate(item.url)
              })
              // 长按收藏 → Z7 iC==1 触点菜单
              .priorityGesture(LongPressGesture({ repeat: false, duration: 500 }).onAction((event: GestureEvent) => {
                this.openFavContextMenu(item, event)
              }))
          }, (item: HomeFavRec) => `${item.id}_${item.title}`)
        }
        // 列数按屏宽动态，上限 540/(item+18)
        .columnsTemplate(this.favColumnsTemplate())
        .columnsGap(0)
        // .box { margin: 4px 9px 4px } 由 GridItem 外边距还原
        .rowsGap(0)
        // #bookmark_part max-width:600px 居中，#box_container 按 item+左右 margin 定宽
        .width(this.favColumns() * (this.favSize() + 18))
        .constraintSize({ maxWidth: 600 })
        .alignSelf(ItemAlign.Center)
        // .box margin-top 4（与搜索框的 margin-bottom 20 累加 = 24）
        .margin({ top: 4 })
        // 每行高 = .box 上下 margin 8 + .title 高 f + .url margin-top 2 + .url 高 20
        .height(Math.ceil(this.favs.length / this.favColumns()) * (this.favHeight() + 30))
        // q4.U4：首行 .box 顶部位置（windowOffset）由 openFavManager 读取
        .id('homeFavGrid')
      }

      }
      .translate({ y: this.searchShift + this.pullShift })
      // #content 的 style.opacity 由两条脚本路径写入，二者互斥（同一时刻只有一个在写）：
      //   ① initGesture touchmove：max(.1, 1 - 位移/98)
      //   ② triggerSearchBar：0.1（下沉）→ 恢复原值（回位）
      // 故这里只读一个状态 contentFade，由两条路径各自维护，不做叠加。
      .opacity(this.contentFade)
      .width('100%')
      // #content 是 absolute 定位、高度随内容自适应；此处用 minHeight 撑满视口，
      // 内容超出时随 Scroll 滚动（固定 height:100% 会压缩收藏行、且无法滚到超出部分）
      .constraintSize({ minHeight: '100%' })
      // body/#content/#gesture-indicator 均 max-width:600px（margin auto 居中）
      // 顶部不额外加 insets.top：本组件已位于地址栏之下（Index 的 TopBarArea 已消费状态栏）
      .padding({
        left: this.contentSidePad(),
        right: this.contentSidePad()
      })
      }
      .scrollBar(BarState.Off)
      .width('100%')
      .height('100%')
      .onScrollEdge((side: Edge) => {
        if (side === Edge.Top) {
          this.scrollY = 0
          this.atTop = true
        }
      })
      .onDidScroll((offsetX: number, offsetY: number) => {
        this.scrollY += offsetY
        if (this.scrollY < 0) {
          this.scrollY = 0
        }
        this.atTop = this.scrollY <= 0
      })
      // 横滑指示层（主页触点，与 TabWeb 同款，见 SwipeNavIndicator.ets）：
      // 必须是 Stack 子节点（Scroll 之后），position 覆盖布局浮于主页之上
      SwipeNavIndicator({
        visible: this.settings.swipeSwitchTab && this.swipeIndicatorVisible,
        forward: this.swipeIndicatorForward,
        shiftX: this.swipeIndicatorShift,
        alpha: this.swipeIndicatorAlpha,
        centerY: this.swipeNavHeight / 2 - 30
      })
      // 长按收藏触点菜单（q5.k.i0 形态，Z7 iC==1 条目）
      ContextMenuPopup({
        visible: this.ctxMenuVisible,
        entries: this.ctxEntries,
        anchorX: this.ctxAnchorX,
        anchorY: this.ctxAnchorY,
        viewportW: this.vpW,
        viewportH: this.vpH,
        onClose: (): void => {
          this.closeCtxMenu()
        }
      })
    }
    .width('100%')
    .height('100%')
    .id('homeRoot')
    // 媒体查询按 WebView 视口（= 本组件实际宽高）分档，不用物理屏幕尺寸
    .onAreaChange((_old: Area, area: Area) => {
      this.vpW = Number(area.width)
      this.vpH = Number(area.height)
      // 左滑分支用 WebView 宽度；指示层垂直居中用容器高度
      this.swipeNavWidth = Number(area.width)
      this.swipeNavHeight = Number(area.height)
    })
    // 根容器的背景/CSS/弹层/手势属性链（media query 挂 WebView 视口，同位）
    .backgroundColor(this.homeBackground())
    // 用户 CSS body/html/#content { background(-color)/opacity }：追加在默认背景之后
    .attributeModifier(this.rootCssModifier)
    // 主页收藏管理底部弹层（ma.e1）
    .bindSheet($$this.showEditor, this.HomeFavSheet(), {
      // e1.b3：iMin 由 openFavManager 两段式计算（iD→iMin 动画）
      height: this.editorSheetHeightVp,
      showClose: false,
      dragBar: false,
      // scrim = color a8
      maskColor: '#40808080',
      // 圆角面板由 builder 根自绘（home_fav_sheet_bg + 上圆角 18dp）
      backgroundColor: Color.Transparent,
      onDisappear: () => {
        this.reload()
      }
    })
    // initGesture + isGestureDisabled：
    //   禁用条件 = 焦点在搜索框 || !via.cmd(515) || 页面已滚动。
    //   via.cmd(515) 即「工具栏显示或 FAB 可见」=1。⇒ 工具栏隐藏时主页下拉搜索被禁用，
    //   此时下滑只走原生竖滑状态机恢复工具栏；工具栏显示时下拉搜索照常。
    //   本端以 toolbarShown 标志等价 cmd(515)：隐藏态下不再累积下拉位移、
    //   不触发搜索，仅喂状态机。
    // 主页与网页走同一手势处理：竖滑
    // （onAutoHideTouch）与横滑（swipeNav）在 down/move/up 全程并行喂入。
    .parallelGesture(PanGesture(this.panOptions)
      .onActionStart((event: GestureEvent) => {
        const startPoint = this.gestureGlobalPoint(event)
        this.onAutoHideTouch(0, startPoint[0], startPoint[1])
        this.swipeNav.onDown(startPoint[0], startPoint[1], 0, this.directionBits())
        if (!this.atTop || this.searchOpen || !this.toolbarShownForGesture()) {
          return
        }
        this.applyPull(event.offsetY)
      })
      .onActionUpdate((event: GestureEvent) => {
        const movePoint = this.gestureGlobalPoint(event)
        this.onAutoHideTouch(2, movePoint[0], movePoint[1])
        this.swipeNav.onMove(movePoint[0], movePoint[1], event.velocityX, event.velocityY)
        if (!this.atTop || this.searchOpen || !this.toolbarShownForGesture()) {
          return
        }
        this.applyPull(event.offsetY)
      })
      .onActionEnd(() => {
        this.onAutoHideTouch(1, 0, 0)
        this.swipeNav.onFinish()
        const shift = this.pullShift
        // initGesture 的 touchend 分支：
        //   if(0!==a){ if(88.2<a) callNativeSearch();
        //              c.style.transform="translateY(0px)"; fadeIn(c) }
        // 即①唤起门限 88.2px；②transform 写回 0、opacity 交给 fadeIn(c) 恢复。
        // 两者都受 #content 的 "transition: 0.14s"（CSS 默认 ease）作用 ——
        // fadeIn 每 6ms 写一次 style.opacity，每次写入都重新触发一次 140ms ease，
        // 净效果是「指数逼近 + 每步都被 140ms ease 平滑」，比纯 150ms/EaseOut 更缓。
        // 本端以同一条 CSS ease 曲线承载这段回位，时长为 fadeIn 的总步进时长。
        const fromFade: number = this.contentFade
        // fadeIn：b 每 6ms ×1.1 直至 >=1，步数 = ln(1/b)/ln(1.1)
        const ticks: number = Math.max(1, Math.log(1 / Math.max(0.05, fromFade)) / Math.log(1.1))
        const restoreMs: number = Math.max(HOME_TRANSITION_MS, Math.round(ticks * 6))
        this.contentAnimate(restoreMs, CSS_EASE_CURVE, () => {
          this.pullShift = 0
          this.contentFade = 1
        })
        if (shift > 88.2) {
          this.onSearchTap()
        }
      })
      .onActionCancel(() => {
        this.onAutoHideTouch(3, 0, 0)
        // 取消动画、alpha=1、translationX=0
        this.swipeNav.onCancel()
        this.swipeIndicatorVisible = false
        this.swipeIndicatorAlpha = 1
      }))
  }

  // initGesture 的 isGestureDisabled → via.cmd(515)
  // （工具栏显示或 FAB 可见时为 1）。
  // 工具栏隐藏时=0 → 主页下拉搜索禁用，下滑只恢复工具栏。
  // Index 通过 onGestureEnabledQuery 回调查询当前显隐态。
  private toolbarShownForGesture(): boolean {
    return this.gestureEnabledQuery()
  }

  @Event gestureEnabledQuery: () => boolean = (): boolean => true

  // initGesture 的 touchmove 分支：
  //   g=b; b=e.touches[0].screenY-h; a=Math.min(98,Math.max(0,a+b-g));
  //   c.style.transform="translateY("+a+"px)"; c.style.opacity=Math.max(.1,1-a/98)
  // 位移与不透明度都是逐帧写 style，且 #content 带 "transition: 0.14s"，故每次写入
  // 都被 140ms ease 平滑（跟手会带一点滞后），这里用同一条 ease 包一层等价。
  private applyPull(offsetY: number): void {
    this.contentAnimate(HOME_TRANSITION_MS, CSS_EASE_CURVE, () => {
      this.pullShift = Math.max(0, Math.min(98, offsetY))
      this.contentFade = Math.max(0.1, 1 - this.pullShift / 98)
    })
  }

  @Builder
  HomeFavSheet() {
    HomeFavEditor({
      // f1.k()：主页首行收藏数
      homeFirstRow: Math.min(this.favColumns(), this.favs.length),
      onClose: () => {
        this.showEditor = false
      },
      // favoriteChanged：管理页内保存/删除/撤销/拖拽即时刷新主页宫格
      onFavsChanged: () => {
        this.reload()
      }
    })
  }

  // ma.e1.b3 高度端口的打开入口（菜单 32「排序」）：
  //   iD（bundle height）= vpH − 首行顶 + 54 + 4（q4.U4）；
  //   无收藏/首行位置不可得 → iD = 54 + 屏高/2；
  //   iMin = clamp(iD, 54+168, 54+60%屏高)；
  //   iMin==iD 或 |Δ|>96 → 直接 iMin 打开；
  //   否则先按 iD 打开、100ms 后 animateTo（时长 |Δ|/512×100+80、BEZIER_0202_CURVE）到 iMin。
  private openFavManager(): void {
    let iD: number
    let firstRowTop = 0
    try {
      const gridRect = this.getUIContext().getComponentUtils().getRectangleById('homeFavGrid')
      const rootRect = this.getUIContext().getComponentUtils().getRectangleById('homeRoot')
      firstRowTop = this.getUIContext().px2vp(Number(gridRect.windowOffset.y) - Number(rootRect.windowOffset.y)) +
        this.getUIContext().px2vp(4)
    } catch (error) {
      firstRowTop = 0
    }
    if (this.favs.length === 0 || firstRowTop <= 0) {
      iD = 54 + this.screenH / 2
    } else {
      iD = this.vpH - firstRowTop + 58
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

  // triggerSearchBar()：
  //   var t=c.style.transform,o=c.style.opacity;
  //   requestAnimationFrame(function(){
  //     c.style.transform="translateY(72px)"; c.style.opacity="0.1";
  //     setTimeout(function(){
  //       callNativeSearch();
  //       c.style.transform=t; c.style.opacity=o;      // ← 同一次 CSS transition 动画回位
  //       setTimeout(function(){ a.removeAttribute("aria-disabled") },160)
  //     },120) } )
  // 关键点：下沉/回位都是改 style，走 #content 的 "transition: 0.14s"（CSS 默认 ease）；
  // 120ms 只是「调起原生搜索」的延时（此时回位会打断 140ms 的进场），
  // 160ms 只是 aria-disabled 复位延时，与动画无关。
  // 旧实现的 120ms/EaseOut + 瞬时回位（无 animateTo）两处都与此不符。
  private animateToSearch(): void {
    // var o=c.style.opacity 记下的是「当前实际不透明度」，回位时写回该值
    const savedFade: number = this.contentFade
    this.contentAnimate(HOME_TRANSITION_MS, CSS_EASE_CURVE, () => {
      this.searchShift = 72
      this.contentFade = 0.1
    })
    setTimeout(() => {
      this.onSearchTap()
      // 此处同样是一只 CSS transition（0.14s ease），不是瞬跳
      this.contentAnimate(HOME_TRANSITION_MS, CSS_EASE_CURVE, () => {
        this.searchShift = 0
        this.contentFade = savedFade
      })
    }, 120)
  }

  // 本地文件路径 → Image 可加载的 file:// URI（裸路径解析失败，见 build 内注释）
  private toFileUrl(path: string): string {
    return path.startsWith('file://') ? path : `file://${path}`
  }

  private homeBackground(): ResourceColor {
    // 背景图（设置图/CSS 图）由 Index 根部绘制，此处透明露出
    if (this.settings.homeBgImage !== '' || this.cssBgUrl !== '') {
      return Color.Transparent
    }
    if (this.settings.homeBgColor !== '') {
      // 夜间联动：自设背景色经黑滤镜
      return this.settings.nightBlend(this.settings.homeBgColor)
    }
    return $r('app.color.home_bg')
  }

  // 背景图片遮罩不透明度（0-100 → 00-FF 黑色遮罩 alpha）
  private bgOverlayAlpha(): string {
    const alpha = Math.round(this.settings.homeBgOpacity * 2.55)
    let hex = alpha.toString(16)
    if (hex.length === 1) {
      hex = `0${hex}`
    }
    return hex
  }

  private logoBold(): FontWeight {
    const style = HOME_LOGO_STYLES[this.settings.homeLogoStyle]
    return style === '粗体' || style === '粗体 斜体' ? FontWeight.Bold : FontWeight.Normal
  }

  private logoItalic(): FontStyle {
    const style = HOME_LOGO_STYLES[this.settings.homeLogoStyle]
    return style === '斜体' || style === '粗体 斜体' ? FontStyle.Italic : FontStyle.Normal
  }

  // 宽高都为 0 时只把**高**置 72，宽保持 0；
  // img.smaller 规则在宽或高为 0 时省略该维度 → 由 124:90 内在比例决定另一维
  private logoWidth(): number {
    if (this.settings.homeLogoWidth !== 0) {
      return this.settings.homeLogoWidth
    }
    return Math.round(this.logoHeight() * 124 / 90)
  }

  private logoHeight(): number {
    if (this.settings.homeLogoHeight !== 0) {
      return this.settings.homeLogoHeight
    }
    // 宽高双 0：高 72，宽自动 = 72*124/90 ≈ 99
    if (this.settings.homeLogoWidth === 0) {
      return 72
    }
    return Math.round(this.settings.homeLogoWidth * 90 / 124)
  }

  // 夜间与日间（@media (prefers-color-scheme) 互补分支）两处各写一次同一条规则，
  // 即任何主题下都会命中：img.smaller/.overlay/.title 恒为 brightness(75%)
  private logoDim(): number {
    return 0.75
  }

  // 圆角按**设置里的声明值** max(宽, 高) 计算（宽为 0 时按 0 参与，
  // 不能用渲染时补出的比例宽，否则默认 99×72 会算成 49.5 而非 36）
  private logoDeclHeight(): number {
    if (this.settings.homeLogoHeight !== 0) {
      return this.settings.homeLogoHeight
    }
    return this.settings.homeLogoWidth === 0 ? 72 : 0
  }

  private logoRadius(): number {
    const size = Math.max(this.settings.homeLogoWidth, this.logoDeclHeight())
    return size / 2 * (this.settings.homeLogoCorner / 100)
  }

  // width、height 任一为 0 时以另一边补齐；
  // favinfo 默认 1638446 → width=46、height=0 → 46×46
  private favSize(): number {
    if (this.settings.homeFavWidth !== 0) {
      return this.settings.homeFavWidth
    }
    return this.settings.homeFavHeight !== 0 ? this.settings.homeFavHeight : 54
  }

  private favHeight(): number {
    if (this.settings.homeFavHeight !== 0) {
      return this.settings.homeFavHeight
    }
    return this.settings.homeFavWidth !== 0 ? this.settings.homeFavWidth : 54
  }

  private pillRadius(): number {
    if (HOME_PILL_STYLES[this.settings.homePillStyle] === '线条') {
      return 0
    }
    // searchBarRadius = corner% * (strokeWidth + 23)。
    // 渲染端是 CSS border-radius，浏览器自动钳制到盒尺寸一半（.search_bar 高 46px → 23px），
    // 描边粗细拉大时圆角值(24~30)全部被钳回 23 —— 这才是实际观感。
    // ArkUI borderRadius 不钳制，超限（默认 corner=100%、stroke=1 → 24 > 23）时
    // 描边跟随畸变圆角错位渲染。补齐钳制语义（HOME_PILL_HEIGHT=46 → 23）。
    return Math.min(
      (this.settings.homePillCorner / 100) * (this.settings.homePillStrokeWidth + 23),
      HOME_PILL_HEIGHT / 2
    )
  }

  // isNight = 应用夜间模式（nightmode2 为 1/3）。
  // 主题根据四态状态解析；资源颜色与 nightmode2 必须保持同一主题状态。
  // 读 colorEpoch（@Trace，系统配置/夜间变化时自增）建立渲染依赖，保证系统明暗切换时重算。
  private isNight(): boolean {
    const epoch: number = this.settings.colorEpoch
    return epoch >= 0 && this.settings.getApplicationDark()
  }

  // isLight 判定：定制页背景图片模式下按手动「主题色」覆盖（暗色→非亮/亮色→亮），
  // 无覆盖时按地址栏颜色亮度：R*.299+G*.587+B*.114 >= 192 → 亮。默认色 → 恒亮。
  private homeIsLight(): boolean {
    if (this.settings.homeBgImage !== '' && this.settings.homeThemeColor !== '') {
      // 手动明暗覆盖：暗色(dark)=非亮、亮色(light)=亮
      return this.settings.homeThemeColor === 'light'
    }
    const argb = this.settings.urlbarcolor
    const r = (argb >> 16) & 255
    const g = (argb >> 8) & 255
    const b = argb & 255
    return r * 0.299 + g * 0.587 + b * 0.114 >= 192
  }

  // 搜索框背景（白天恒 rgba(255,255,255,α)；夜间生效/系统深色时按 isLight 取 rgba(0,0,0,α)/rgba(255,255,255,α)）：
  // 线条样式时 f0.O() 把 searchBarAlpha 置 0 → rgba(...,0) 自然透明，非 CSS 特判
  private pillBackground(): ResourceColor {
    if (HOME_PILL_STYLES[this.settings.homePillStyle] === '线条') {
      return Color.Transparent
    }
    const alpha = this.settings.homePillOpacity / 100
    if (this.isNight()) {
      return this.homeIsLight()
        ? `rgba(0, 0, 0, ${alpha})`
        : `rgba(255, 255, 255, ${alpha})`
    }
    return `rgba(255, 255, 255, ${alpha})`
  }

  // #box_container 列数由 min-width 媒体查询逐级覆盖，
  // 搜索区展示时媒体查询门槛从 2 个 item+margin 起，列数比隐藏态少一列
  private favColumns(): number {
    const unit = this.favSize() + 18
    const cap = Math.floor(540 / unit)
    const w = this.vpW > 0 ? this.vpW : this.screenW
    const shown = this.searchPartHidden() ? 0 : 1
    const fit = Math.floor(w / unit) - shown
    return Math.max(1, Math.min(fit, cap))
  }

  private favColumnsTemplate(): string {
    let tpl = ''
    for (let i = 0; i < this.favColumns(); i++) {
      tpl += '1fr '
    }
    return tpl.trim()
  }

  // body/#content/#gesture-indicator max-width:600px 居中（margin:auto）
  private contentSidePad(): number {
    const w = this.vpW > 0 ? this.vpW : this.screenW
    return Math.max(0, (w - 600) / 2)
  }

  // #content top —— 搜索区隐藏时固定 18px，否则按屏高分档
  // 分档依据是 WebView 视口高（min-height 媒体查询），非物理屏幕高。
  // 调用方已用 searchPartHidden()（设置项 ∪ 用户 CSS display:none）分流 18px 分支。
  private contentTopOffset(): Length {
    if (HOME_ADV_AREAS[this.settings.homeAdvArea] === '隐藏') {
      return 18
    }
    const h = this.vpH > 0 ? this.vpH : this.screenH
    if (h >= 850) {
      return 255
    }
    if (h >= 650) {
      return 195
    }
    if (h >= 450) {
      return 135
    }
    if (h >= 350) {
      return 87
    }
    if (h >= 250) {
      return 62
    }
    return '25%'
  }

  private pillBorder(): BorderOptions {
    // 语义（用户真机对照确认）：矩形=四边线框、线条=仅底边一条线。
    // 字面 !p()?"border-bottom":"border" 的静态文本不可信：宿主方法整体
    // 标注 "Code decompiled incorrectly" 且布满控制流重建残渣（duplicated region
    // 警告），字符串常量三元在搅碎的方法里分支被装配反——
    // 四处同反 = 同一份复制代码的同一伪影，不是独立铁证。
    // 非损坏方法全链反向印证：usingLine=bit24（线条）；
    // 线条强制 α=0+圆角 0。语义自洽：
    // 线条=透明方角+仅底边线（本义）；矩形=圆角+四边框（本义，默认 0x260064 全圆+
    // 透明底+四边淡描边 = Via 经典圆角描边框）。
    if (HOME_PILL_STYLES[this.settings.homePillStyle] === '线条') {
      // EdgeWidths 是部分更新语义：{bottom:x} 不覆盖其余边（undefined 跳过旧值），
      // 矩形态先写入的四边 width 会残留 → 必须四边显式写全（0,0,sw,0）。
      return {
        width: { top: 0, right: 0, bottom: this.settings.homePillStrokeWidth, left: 0 },
        color: this.strokeColor()
      }
    }
    return {
      width: { top: this.settings.homePillStrokeWidth, right: this.settings.homePillStrokeWidth, bottom: this.settings.homePillStrokeWidth, left: this.settings.homePillStrokeWidth },
      color: this.strokeColor()
    }
  }

  private strokeColor(): string {
    // 构造两个候选色：
    //   rgba(233, 233, 233, α)
    //   isLight ? rgba(0, 0, 0, α) : rgba(255, 255, 255, α)
    // 按夜间标志取值：夜间 → 前者；否则 → 后者。
    // α = searchBarStrokeAlpha（默认 24 → 0.24）。
    const alpha = this.settings.homePillStrokeOpacity / 100
    if (this.isNight()) {
      return `rgba(233, 233, 233, ${alpha})`
    }
    return this.homeIsLight()
      ? `rgba(0, 0, 0, ${alpha})`
      : `rgba(255, 255, 255, ${alpha})`
  }

  private favRadius(): number {
    // 收藏圆角按 min(宽,高)
    const size = Math.min(this.favSize(), this.favHeight())
    return size / 2 * (this.settings.homeFavCorner / 100)
  }

  private favColor(item: HomeFavRec): string {
    // 透明=无底色（标题转灰），多彩=网址 MD5 派生色
    if (HOME_FAV_SHADOWS[this.settings.homeFavShadow] === '透明') {
      return ''
    }
    return this.favColors[item.url] ?? ''
  }

  // .title/.url 文字色：浅色 #afafaf、深色 #fafafa（与 .logo 同色，即 home_text）
  private favTextColor(): ResourceColor {
    return $r('app.color.home_text')
  }

  private showFavicon(): boolean {
    return HOME_FAV_ICON_STYLES[this.settings.homeFavIconStyle] === '图标优先'
  }

  // iconText = 标题首个码点，标题为空即空串（无回退、无占位字）
  private iconText(item: HomeFavRec): string {
    const title = item.title
    if (title === '') {
      return ''
    }
    const cp: number = title.codePointAt(0) ?? 0
    return cp > 0xFFFF ? title.substring(0, 2) : title.substring(0, 1)
  }
}
