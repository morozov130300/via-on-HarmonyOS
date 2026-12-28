import { showViaToastOptions, ViaToastOptions } from '../components/ViaToast'
import { consumeSearchTarget, SearchTargetHost } from '../common/SettingsSearchLocator'
import { AppSettings, FONT_ZOOM_PREVIEW } from '../common/Settings'
import { buildNavSlide } from './PageTransitions'
import { SettingsEdgeBackTracker } from '../common/SettingsEdgeBack'
import { VIEW_DRAG_CURVE } from '../common/SwipeBackGesture'
import { SiteSetting, SITE_MODE_DEFAULT, SITE_MODE_ON, SITE_MODE_OFF, SITE_PERM_ASK } from '../common/Types'
import { dialogTransition } from '../common/Transitions'
import { SettingCheckControl, SettingCheckRow, SettingNavRow } from '../components/SettingRows'
import { AppBar, AppBarSpacer } from '../components/AppBar'
import { UiaIcon } from '../components/UiaIcon'
import { BusinessError } from '@kit.BasicServicesKit'
import { ZoomSlider } from '../components/ZoomSlider'
import { computeDialogWidthVp } from '../components/UiaDialogCard'
import { ViaListDialog } from '../components/ViaListDialog'
import { normalizeHostInput } from '../common/SearchEngines'

// 网站设定子页：
// SiteAllPage = 所有网站；FontSizePage = 字体大小；
// PermissionPage = 权限类八种；
// CookiesSettingPage = Cookies；PopupSettingPage = 弹出式窗口；AdBlockExceptionPage = 广告拦截例外

@ComponentV2
export struct SiteAllPage {
  private settings: AppSettings = AppSettings.getInstance()
  private navPathStack: NavPathStack = new NavPathStack()
  private settingsEdgeBackTracker: SettingsEdgeBackTracker = new SettingsEdgeBackTracker()
  // 左右推入转场：本页横向偏移由转场 delegate 驱动
  @Local slideOffset: string = '0'
  // 新建输入弹窗
  @Local addDialogId: number = -1
  @Local addHostInput: string = ''
  // 重命名弹窗
  @Local renameDialogId: number = -1
  @Local renameFrom: string = ''
  @Local renameInput: string = ''

  private bindAppBar(): void {
    AppBar.show({
      title: $r('app.string.all_sites'),
      rightText: $r('app.string.new_home_fav'),
      onBack: () => {
        this.navPathStack.pop()
      },
      onRight: () => {
        this.openAddDialog()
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

  // 行高亮：18dp 圆角矩形，颜色随主题亮暗（base/dark 双色资源）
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
    consumeSearchTarget(this.getUIContext(), params, host, 'searchScroll_SiteAllPage', 'searchRoot_SiteAllPage')
  }

  build() {
    NavDestination() {
      Column() {
        AppBarSpacer()
        if (this.settings.siteSettings.length === 0) {
          Column() {
            Text('¯\\_(ツ)_/¯')
              .fontSize(20)
              .fontColor($r('app.color.fg_secondary'))
          }
          .width('100%')
          .layoutWeight(1)
          .justifyContent(FlexAlign.Center)
        } else {
          Scroll(this.scroller) {
            Column() {
              // 按域名排序，点击进入站点详情，长按可编辑或删除。
              ForEach(this.settings.sortedSiteHosts(), (host: string) => {
                Text(host)
                  .fontSize(15)
                  .fontColor($r('app.color.fg'))
                  .maxLines(1)
                  .textOverflow({ overflow: TextOverflow.Ellipsis })
                  .width('100%')
                  .padding({ left: 16, right: 16, top: 14, bottom: 14 })
                  .onClick(() => {
                    this.openSite(host)
                  })
                  .gesture(LongPressGesture()
                    .onAction(() => {
                      this.showSiteMenu(host)
                    }))
              }, (host: string) => host)
            }
            .width('100%')
          }
          .width('100%')
          .layoutWeight(1)
          .align(Alignment.Top)
.id('searchScroll_SiteAllPage')
        }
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
    .id('searchRoot_SiteAllPage')
    .overlay(this.HlBox(), { align: Alignment.TopStart })
    .translate({ x: this.slideOffset })
    // 转场时长 220ms、加速减速曲线 —— 改用鸿蒙原生 NavDestination 转场接口
    .customTransition((operation: NavigationOperation, isEnter: boolean):
      Array<NavDestinationTransition> | undefined => {
      return buildNavSlide(this.getUIContext(), operation, isEnter, (value: string): void => {
        this.slideOffset = value
      })
    })
    .onReady((ctx: NavDestinationContext) => {
      this.navPathStack = ctx.pathStack
      this.consumeTarget(typeof ctx.pathInfo.param === 'string' ? ctx.pathInfo.param : '')
      this.bindAppBar()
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

  // 带监听跳转站点详情（domain）
  private openSite(host: string): void {
    this.navPathStack.pushPathByName('siteDetail', host, true)
  }

  // 长按菜单 [编辑, 删除]（标题为 host 的纯文本列表）
  private showSiteMenu(host: string): void {
    this.menuTitle = host
    this.menuItems = [$r('app.string.edit'), $r('app.string.delete')]
    this.menuOnSelect = (index: number): void => {
      this.closeMenuDialog()
      if (index === 0) {
        this.openRenameDialog(host)
      } else {
        this.settings.removeSiteSetting(host)
      }
    }
    this.openMenuDialog()
  }

  // ---- 列表弹窗共享状态（本页仅一处菜单，单实例即可）----
  @Local menuTitle: ResourceStr = ''
  @Local menuItems: ResourceStr[] = []
  private menuOnSelect: (index: number) => void = (index: number) => {}
  private menuDialogId: number = -1

  private openMenuDialog(): void {
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.MenuDialog()
      },
      isModal: true,
      backgroundColor: Color.Transparent,
      autoCancel: true,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.menuDialogId = dialogId
    }).catch((error: BusinessError) => {
      console.error(`open site menu dialog failed: ${error.message}`)
    })
  }

  @Builder
  MenuDialog() {
    ViaListDialog({
      title: this.menuTitle,
      items: this.menuItems,
      onSelect: (index: number): void => {
        this.menuOnSelect(index)
      }
    })
  }

  private closeMenuDialog(): void {
    if (this.menuDialogId < 0) {
      return
    }
    this.getUIContext().getPromptAction().closeCustomDialog(this.menuDialogId)
    this.menuDialogId = -1
  }

  // 新建时输入框为空。
  private openAddDialog(): void {
    this.addHostInput = ''
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.AddHostDialog('新建')
      },
      isModal: true,
      backgroundColor: Color.Transparent,
      autoCancel: true,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.addDialogId = dialogId
    }).catch((error: BusinessError) => {
      console.error(`open add site dialog failed: ${error.message}`)
    })
  }

  // 编辑时预填当前域名。
  private openRenameDialog(host: string): void {
    this.renameFrom = host
    this.renameInput = host
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.RenameHostDialog()
      },
      isModal: true,
      backgroundColor: Color.Transparent,
      autoCancel: true,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.renameDialogId = dialogId
    }).catch((error: BusinessError) => {
      console.error(`open rename site dialog failed: ${error.message}`)
    })
  }

  @Builder
  HostInputRow(placeholder: string, input: string, onChange: (value: string) => void) {
    // 单行输入框仅显示底边线。
    Row() {
      TextInput({ placeholder: placeholder, text: input })
        .fontSize(14)
        .fontColor($r('app.color.fg'))
        .placeholderColor($r('app.color.dialog_hint'))
        .placeholderFont({ size: 14 })
        .backgroundColor(Color.Transparent)
        .padding({ left: 0, right: 0 })
        .height(40)
        .layoutWeight(1)
        .onChange((value: string) => {
          onChange(value)
        })
    }
    .width('100%')
    .margin({ left: 16, right: 12, top: 8, bottom: 12 })
    .border({ width: { bottom: 1 }, color: $r('app.color.dialog_border') })
  }

  @Builder
  DialogActions(onCancel: () => void, onOk: () => void) {
    Row() {
      Blank()
      Text($r('app.string.cancel'))
        .fontSize(14)
        .fontColor($r('app.color.dialog_action'))
        .textAlign(TextAlign.Center)
        .constraintSize({ minWidth: 56 })
        .padding(16)
        .onClick(() => {
          onCancel()
        })
      Text($r('app.string.confirm'))
        .fontSize(14)
        .fontColor($r('app.color.dialog_action'))
        .textAlign(TextAlign.Center)
        .constraintSize({ minWidth: 56 })
        .padding(16)
        .onClick(() => {
          onOk()
        })
    }
    .width('100%')
    .margin({ left: 16, right: 16 })
  }

  @Builder
  AddHostDialog(title: string) {
    Column() {
      Text(title)
        .fontSize(16)
        .fontWeight(FontWeight.Bold)
        .fontColor($r('app.color.fg'))
        .maxLines(1)
        .width('100%')
        .padding({ top: 8, bottom: 8 })
        .margin({ left: 16, right: 16, bottom: 6 })
      this.HostInputRow('www.example.com', this.addHostInput, (value: string) => {
        this.addHostInput = value
      })
      this.DialogActions(() => {
        this.closeAddDialog()
      }, () => {
        // 非空域名归一化后进入站点详情。
        const host = normalizeHostInput(this.addHostInput)
        if (host === '') {
          return
        }
        this.closeAddDialog()
        this.openSite(host)
      })
    }
    .width('100%')
    .padding({ top: 12, bottom: 12 })
    .backgroundColor($r('app.color.dialog_bg'))
    .borderRadius(18)
    .border({ width: 1, color: $r('app.color.dialog_border') })
    .transition(dialogTransition())
  }

  private closeAddDialog(): void {
    if (this.addDialogId < 0) {
      return
    }
    this.getUIContext().getPromptAction().closeCustomDialog(this.addDialogId)
    this.addDialogId = -1
  }

  @Builder
  RenameHostDialog() {
    Column() {
      Text($r('app.string.edit'))
        .fontSize(16)
        .fontWeight(FontWeight.Bold)
        .fontColor($r('app.color.fg'))
        .maxLines(1)
        .width('100%')
        .padding({ top: 8, bottom: 8 })
        .margin({ left: 16, right: 16, bottom: 6 })
      this.HostInputRow('www.example.com', this.renameInput, (value: string) => {
        this.renameInput = value
      })
      this.DialogActions(() => {
        this.closeRenameDialog()
      }, () => {
        // 跳过空输入和未修改的名称，重名时提示。
        const host = normalizeHostInput(this.renameInput)
        if (host === '' || host === this.renameFrom) {
          return
        }
        const renamed = this.settings.renameSiteSetting(this.renameFrom, host)
        this.closeRenameDialog()
        if (!renamed) {
          const toastOptions: ViaToastOptions = { message: `${host} 的网站设定已存在。` }
          showViaToastOptions(this.getUIContext(), toastOptions)
        }
      })
    }
    .width('100%')
    .padding({ top: 12, bottom: 12 })
    .backgroundColor($r('app.color.dialog_bg'))
    .borderRadius(18)
    .border({ width: 1, color: $r('app.color.dialog_border') })
    .transition(dialogTransition())
  }

  private closeRenameDialog(): void {
    if (this.renameDialogId < 0) {
      return
    }
    this.getUIContext().getPromptAction().closeCustomDialog(this.renameDialogId)
    this.renameDialogId = -1
  }
}

// 字体大小页（网站设定 → 所有网站行进入）
// 列表：全局滑条行 + 添加例外网站 +
// 有例外时「例外」表头 + 站点行（域名序）
@ComponentV2
export struct FontSizePage {
  private settings: AppSettings = AppSettings.getInstance()
  private navPathStack: NavPathStack = new NavPathStack()
  private settingsEdgeBackTracker: SettingsEdgeBackTracker = new SettingsEdgeBackTracker()
  // 左右推入转场：本页横向偏移由转场 delegate 驱动
  @Local slideOffset: string = '0'
  // 拖动时实时更新百分比和预览字号，松手后保存。
  @Local pageZoom: number = 100
  // 添加例外网站
  @Local addDialogId: number = -1
  @Local addHostInput: string = ''
  // 站点缩放
  @Local siteDialogId: number = -1
  @Local siteDialogHost: string = ''
  @Local siteDialogZoom: number = 100
  @Local siteDialogEditing: boolean = false

  aboutToAppear(): void {
    this.pageZoom = this.settings.textZoom
  }

  private bindAppBar(): void {
    AppBar.show({
      title: $r('app.string.text_size'),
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

  // 行高亮：18dp 圆角矩形，颜色随主题亮暗（base/dark 双色资源）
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
    consumeSearchTarget(this.getUIContext(), params, host, 'searchScroll_FontSizePage', 'searchRoot_FontSizePage')
  }

  build() {
    NavDestination() {
      Column() {
        AppBarSpacer()
        Scroll(this.scroller) {
          Column() {
            // 标题与百分比同行，数值区域至少宽 32vp。
            // 全宽滑条（max 30、步进 5），预览诗（14sp×zoom/100、minHeight 36、maxLines 3）
            Column() {
              Row() {
                Text($r('app.string.text_size'))
                  .fontSize(14)
                  .fontColor($r('app.color.fg'))
                  .maxLines(1)
                  .textOverflow({ overflow: TextOverflow.Ellipsis })
                  .layoutWeight(1)
                Text(`${this.pageZoom}%`)
                  .fontSize(14)
                  .fontColor($r('app.color.fg_secondary'))
                  .textAlign(TextAlign.Center)
                  .constraintSize({ minWidth: 32 })
              }
              .width('100%')
              ZoomSlider({
                zoom: this.pageZoom,
                highlightZoom: -1,
                onZoomChange: (zoom: number): void => {
                  this.pageZoom = zoom
                  // 拖动中实时生效：@Trace textZoom 驱动各 TabWeb textZoomRatio 即时变化（不落盘）
                  this.settings.textZoom = zoom
                },
                onZoomEnd: (zoom: number): void => {
                  this.pageZoom = zoom
                  // 松手持久化（拖动中已实时写入内存值）
                  this.settings.setTextZoom(zoom)
                }
              })
                .width('100%')
                .margin({ top: 4, bottom: 4 })
              Text(FONT_ZOOM_PREVIEW)
                .fontSize(14 * this.pageZoom / 100)
                .fontColor($r('app.color.fg'))
                .maxLines(3)
                .textOverflow({ overflow: TextOverflow.Ellipsis })
                .constraintSize({ minHeight: 36 })
                .width('100%')
                .padding({ left: 16, right: 16 })
                .margin({ top: 12 })
            }
            .width('100%')
            .padding({ left: 16, right: 16, top: 20, bottom: 20 })
            .id('ssi_k5_1')

            Row({ space: 18 }) {
              UiaIcon({ icon: $r('app.media.uia_ic_add'), iconSize: 18, iconColor: $r('app.color.fg'),
                iconName: 'ic_add' })
              Text($r('app.string.orig_bc'))
                .fontSize(14)
                .fontColor($r('app.color.fg'))
                .maxLines(1)
                .textOverflow({ overflow: TextOverflow.Ellipsis })
            }
            .width('100%')
            .padding({ left: 16, right: 16, top: 20, bottom: 20 })
            .id('ssi_k5_2')
            .onClick(() => {
              this.openAddHostDialog()
            })

            if (this.settings.siteFontZoomHosts().length > 0) {
              Text($r('app.string.orig_i4'))
                .fontSize(12)
                .fontWeight(FontWeight.Bold)
                .fontColor($r('app.color.accent'))
                .width('100%')
                .padding({ left: 16, right: 16, top: 12, bottom: 4 })
              ForEach(this.settings.siteFontZoomHosts(), (host: string) => {
                Column() {
                  Text(host)
                    .fontSize(14)
                    .fontColor($r('app.color.fg'))
                    .maxLines(1)
                    .textOverflow({ overflow: TextOverflow.Ellipsis })
                    .width('100%')
                  Text(`${this.settings.getSiteFontZoom(host)}%`)
                    .fontSize(12)
                    .fontColor($r('app.color.fg_secondary'))
                    .maxLines(3)
                    .textOverflow({ overflow: TextOverflow.Ellipsis })
                    .width('100%')
                }
                .width('100%')
                .padding({ left: 16, right: 16, top: 20, bottom: 20 })
                .alignItems(HorizontalAlign.Start)
                .onClick(() => {
                  this.openSiteZoomDialog(host, true)
                })
              }, (host: string) => host)
            }
          }
          .width('100%')
          .padding({ bottom: 20 })
        }
        .width('100%')
        .layoutWeight(1)
        .align(Alignment.Top)
.id('searchScroll_FontSizePage')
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
    .id('searchRoot_FontSizePage')
    .overlay(this.HlBox(), { align: Alignment.TopStart })
    .translate({ x: this.slideOffset })
    // 转场时长 220ms、加速减速曲线 —— 改用鸿蒙原生 NavDestination 转场接口
    .customTransition((operation: NavigationOperation, isEnter: boolean):
      Array<NavDestinationTransition> | undefined => {
      return buildNavSlide(this.getUIContext(), operation, isEnter, (value: string): void => {
        this.slideOffset = value
      })
    })
    .onReady((ctx: NavDestinationContext) => {
      this.navPathStack = ctx.pathStack
      this.consumeTarget(typeof ctx.pathInfo.param === 'string' ? ctx.pathInfo.param : '')
      this.bindAppBar()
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

  // 添加例外网站输入弹窗（占位 www.example.com，确定/取消）
  private openAddHostDialog(): void {
    this.addHostInput = ''
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.AddHostDialog()
      },
      isModal: true,
      backgroundColor: Color.Transparent,
      autoCancel: true,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.addDialogId = dialogId
    }).catch((error: BusinessError) => {
      console.error(`open add host dialog failed: ${error.message}`)
    })
  }

  @Builder
  AddHostDialog() {
    Column() {
      Text($r('app.string.orig_bc'))
        .fontSize(16)
        .fontWeight(FontWeight.Bold)
        .fontColor($r('app.color.fg'))
        .maxLines(1)
        .width('100%')
        .padding({ top: 8, bottom: 8 })
        .margin({ left: 16, right: 16, bottom: 6 })
      // 单行输入：margin start16/top8/bottom12，底边线
      Row() {
        TextInput({ placeholder: 'www.example.com', text: this.addHostInput })
          .fontSize(14)
          .fontColor($r('app.color.fg'))
          .placeholderColor($r('app.color.dialog_hint'))
          .placeholderFont({ size: 14 })
          .backgroundColor(Color.Transparent)
          .padding({ left: 0, right: 0 })
          .height(40)
          .layoutWeight(1)
          .onChange((value: string) => {
            this.addHostInput = value
          })
      }
      .width('100%')
      .margin({ left: 16, right: 12, top: 8, bottom: 12 })
      .border({ width: { bottom: 1 }, color: $r('app.color.dialog_border') })
      Row() {
        Blank()
        Text($r('app.string.cancel'))
          .fontSize(14)
          .fontColor($r('app.color.dialog_action'))
          .textAlign(TextAlign.Center)
          .constraintSize({ minWidth: 56 })
          .padding(16)
          .onClick(() => {
            this.closeAddHostDialog()
          })
        Text($r('app.string.confirm'))
          .fontSize(14)
          .fontColor($r('app.color.dialog_action'))
          .textAlign(TextAlign.Center)
          .constraintSize({ minWidth: 56 })
          .padding(16)
          .onClick(() => {
            // 输入为空不动作
            const host = normalizeHostInput(this.addHostInput)
            if (host === '') {
              return
            }
            const zoom = this.settings.textZoom
            this.closeAddHostDialog()
            // 打开站点缩放弹窗（全局缩放作初值）
            this.openSiteZoomDialog(host, false, zoom)
          })
      }
      .width('100%')
      .margin({ left: 16, right: 16 })
    }
    .width('100%')
    .padding({ top: 12, bottom: 12 })
    .backgroundColor($r('app.color.dialog_bg'))
    .borderRadius(18)
    .border({ width: 1, color: $r('app.color.dialog_border') })
    .transition(dialogTransition())
  }

  private closeAddHostDialog(): void {
    if (this.addDialogId < 0) {
      return
    }
    this.getUIContext().getPromptAction().closeCustomDialog(this.addDialogId)
    this.addDialogId = -1
  }

  // 站点缩放弹窗：预览诗 + 滑条 + 确定/取消 +（编辑态）删除
  private openSiteZoomDialog(host: string, editing: boolean, zoom?: number): void {
    this.siteDialogHost = host
    this.siteDialogEditing = editing
    const initial = zoom !== undefined ? zoom : this.settings.getSiteFontZoom(host)
    this.siteDialogZoom = initial > 0 ? initial : this.settings.textZoom
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.SiteZoomDialog()
      },
      isModal: true,
      backgroundColor: Color.Transparent,
      autoCancel: true,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.siteDialogId = dialogId
    }).catch((error: BusinessError) => {
      console.error(`open site zoom dialog failed: ${error.message}`)
    })
  }

  @Builder
  SiteZoomDialog() {
    Column() {
      // 预览文字居中，高度固定为 76vp。
      Text(FONT_ZOOM_PREVIEW)
        .fontSize(14 * this.siteDialogZoom / 100)
        .fontColor($r('app.color.fg'))
        .width('100%')
        .height(76)
        .textAlign(TextAlign.Center)
        .margin({ left: 12, right: 12, top: 16 })
      // 滑块每步对应 5%，高亮位置表示全局缩放。
      ZoomSlider({
        zoom: this.siteDialogZoom,
        highlightZoom: this.settings.textZoom,
        onZoomChange: (value: number): void => {
          this.siteDialogZoom = value
        },
        onZoomEnd: (value: number): void => {
          this.siteDialogZoom = value
        }
      })
        .width('100%')
        .margin({ left: 16, right: 16, bottom: 16 })
      Row() {
        if (this.siteDialogEditing) {
          // 删除该站点的缩放设置。
          Text($r('app.string.delete'))
            .fontSize(14)
            .fontColor($r('app.color.dialog_action'))
            .textAlign(TextAlign.Center)
            .constraintSize({ minWidth: 56 })
            .padding(16)
            .onClick(() => {
              this.settings.removeSiteFontZoom(this.siteDialogHost)
              this.closeSiteZoomDialog()
            })
        }
        Blank()
        Text($r('app.string.cancel'))
          .fontSize(14)
          .fontColor($r('app.color.dialog_action'))
          .textAlign(TextAlign.Center)
          .constraintSize({ minWidth: 56 })
          .padding(16)
          .onClick(() => {
            this.closeSiteZoomDialog()
          })
        // 确认时保存换算后的缩放比例。
        Text($r('app.string.confirm'))
          .fontSize(14)
          .fontColor($r('app.color.dialog_action'))
          .textAlign(TextAlign.Center)
          .constraintSize({ minWidth: 56 })
          .padding(16)
          .onClick(() => {
            this.settings.setSiteFontZoom(this.siteDialogHost, this.siteDialogZoom)
            this.closeSiteZoomDialog()
          })
      }
      .width('100%')
      .margin({ left: 16, right: 16 })
    }
    .width('100%')
    .padding({ top: 12, bottom: 12 })
    .backgroundColor($r('app.color.dialog_bg'))
    .borderRadius(18)
    .border({ width: 1, color: $r('app.color.dialog_border') })
    .transition(dialogTransition())
  }

  private closeSiteZoomDialog(): void {
    if (this.siteDialogId < 0) {
      return
    }
    this.getUIContext().getPromptAction().closeCustomDialog(this.siteDialogId)
    this.siteDialogId = -1
  }
}

// 权限页按全局控件与例外列表的组合区分。
// 0 为剪贴板、打开应用的三态选择。
// 1 为位置、摄像头、麦克风的询问复选框。
// 2 为带例外列表的页面重定向、返回不重载开关。
// 3 为独立振动开关。
const PERM_SHAPE_TRI: number = 0
const PERM_SHAPE_ASK: number = 1
const PERM_SHAPE_TOGGLE: number = 2
const PERM_SHAPE_SINGLE: number = 3

// Cookies 的两行只传固定标识，状态由组件读取。
const COOKIE_ROW_MAIN: string = 'cookies'
const COOKIE_ROW_THIRD_PARTY: string = 'cookies_3rd'

// 例外分组标题标识（同上：只传标识，文案在 Builder 内取）
const GROUP_DENIED: string = 'denied'
const GROUP_ALLOWED: string = 'allowed'

@ComponentV2
export struct PermissionPage {
  private settings: AppSettings = AppSettings.getInstance()
  private navPathStack: NavPathStack = new NavPathStack()
  private settingsEdgeBackTracker: SettingsEdgeBackTracker = new SettingsEdgeBackTracker()
  // 左右推入转场：本页横向偏移由转场 delegate 驱动
  @Local slideOffset: string = '0'
  @Local pageKind: string = 'clipboard'
  @Local addDialogId: number = -1
  @Local addHostInput: string = ''
  @Local addAskCheck: boolean = false
  // 全局与站点设置共用单选弹窗。
  @Local siteDialogHost: string = ''

  private bindAppBar(): void {
    AppBar.show({
      title: this.permTitle(this.pageKind),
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

  // 行高亮：18dp 圆角矩形，颜色随主题亮暗（base/dark 双色资源）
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
    consumeSearchTarget(this.getUIContext(), params, host, 'searchScroll_PermissionPage', 'searchRoot_PermissionPage')
  }

  build() {
    NavDestination() {
      Column() {
        AppBarSpacer()
        Scroll(this.scroller) {
          Column() {
            if (this.permShape(this.pageKind) === PERM_SHAPE_TRI) {
              SettingNavRow({
                rowLabel: this.permTitle(this.pageKind),
                rowValue: this.globalValueText(),
                searchId: this.permGlobalSearchId(),
                onTapRow: () => {
                  this.openGlobalTriState()
                }
              })
            } else if (this.permShape(this.pageKind) === PERM_SHAPE_ASK) {
              // 选中时优先询问，未选中时禁止。
              SettingCheckRow({
                rowLabel: this.permTitle(this.pageKind),
                rowDesc: this.globalValueText(),
                searchId: this.permGlobalSearchId(),
                isChecked: this.globalAskOn(),
                onCheckRow: (isOn: boolean) => {
                  this.setGlobalAsk(isOn)
                }
              })
            } else {
              // 振动开关不显示例外分组。
              this.GlobalToggleRow()
            }
            if (this.permShape(this.pageKind) !== PERM_SHAPE_SINGLE) {
              Row({ space: 18 }) {
                UiaIcon({ icon: $r('app.media.uia_ic_add'), iconSize: 18, iconColor: $r('app.color.fg'),
                  iconName: 'ic_add' })
                Text($r('app.string.orig_bc'))
                  .fontSize(14)
                  .fontColor($r('app.color.fg'))
                  .maxLines(1)
                  .textOverflow({ overflow: TextOverflow.Ellipsis })
              }
              .width('100%')
              .padding({ left: 16, right: 16, top: 20, bottom: 20 })
              .id(this.permAddSearchId())
              .onClick(() => {
                this.openAddDialog()
              })
              this.ExceptionGroups()
            }
          }
          .width('100%')
          .padding({ bottom: 20 })
        }
        .width('100%')
        .layoutWeight(1)
        .align(Alignment.Top)
.id('searchScroll_PermissionPage')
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
    .id('searchRoot_PermissionPage')
    .overlay(this.HlBox(), { align: Alignment.TopStart })
    .translate({ x: this.slideOffset })
    // 转场时长 220ms、加速减速曲线 —— 改用鸿蒙原生 NavDestination 转场接口
    .customTransition((operation: NavigationOperation, isEnter: boolean):
      Array<NavDestinationTransition> | undefined => {
      return buildNavSlide(this.getUIContext(), operation, isEnter, (value: string): void => {
        this.slideOffset = value
      })
    })
    .onReady((ctx: NavDestinationContext) => {
      this.navPathStack = ctx.pathStack
      this.consumeTarget(typeof ctx.pathInfo.param === 'string' ? ctx.pathInfo.param : '')
      this.readParams(ctx)
      this.bindAppBar()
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

  private readParams(ctx: NavDestinationContext): void {
    try {
      const rawParams: string | undefined = JSON.stringify(ctx.pathStack.getParamByName('permissionPage'))
      const params: string[] = rawParams !== undefined && rawParams !== 'undefined' && rawParams !== '[]' ? JSON.parse(rawParams) as string[] : []
      if (params.length > 0) {
        const param: string = params[params.length - 1]
        if (typeof param === 'string' && param !== '') {
          const obj = JSON.parse(param) as Record<string, string>
          this.pageKind = obj['kind'] ?? 'clipboard'
        }
      }
    } catch (error) {
      console.error('read permission params failed')
    }
  }


  // ---- 搜索定位 id（SettingsSearchLocator：目标页按 id 测量行矩形后高亮）----
  // 页面首行的定位 id；无索引的 kind 返回空串。
  private permGlobalSearchId(): string {
    const kind = this.pageKind
    if (kind === 'clipboard') {
      return 'ssi_e0_1'
    }
    if (kind === 'openapp') {
      return 'ssi_f3_1'
    }
    if (kind === 'geo') {
      return 'ssi_j2_1'
    }
    if (kind === 'camera') {
      return 'ssi_t_1'
    }
    if (kind === 'mic') {
      return 'ssi_u2_1'
    }
    if (kind === 'redirect') {
      return 'ssi_q3_1'
    }
    return 'ssi_c1_1'
  }

  // 页面第二行（添加例外网站）的定位 id
  private permAddSearchId(): string {
    const kind = this.pageKind
    if (kind === 'clipboard') {
      return 'ssi_e0_2'
    }
    if (kind === 'openapp') {
      return 'ssi_f3_2'
    }
    if (kind === 'geo') {
      return 'ssi_j2_2'
    }
    if (kind === 'camera') {
      return 'ssi_t_2'
    }
    if (kind === 'mic') {
      return 'ssi_u2_2'
    }
    if (kind === 'redirect') {
      return 'ssi_q3_2'
    }
    return 'ssi_c1_2'
  }

  private permShape(kind: string): number {
    if (kind === 'clipboard' || kind === 'openapp') {
      return PERM_SHAPE_TRI
    }
    if (kind === 'geo' || kind === 'camera' || kind === 'mic') {
      return PERM_SHAPE_ASK
    }
    if (kind === 'redirect' || kind === 'backreload') {
      return PERM_SHAPE_TOGGLE
    }
    return PERM_SHAPE_SINGLE
  }

  private permTitle(kind: string): string {
    if (kind === 'clipboard') {
      return '剪贴板'
    }
    if (kind === 'openapp') {
      return '打开应用'
    }
    if (kind === 'geo') {
      return '位置信息'
    }
    if (kind === 'camera') {
      return '摄像头'
    }
    if (kind === 'mic') {
      return '麦克风'
    }
    if (kind === 'redirect') {
      return '页面重定向'
    }
    return '返回不重载'
  }

  private globalValueText(): string {
    const kind = this.pageKind
    if (kind === 'clipboard') {
      if (this.settings.clipboardState === 3) {
        return '网站需先询问并得到许可才能使用剪贴板'
      }
      return this.settings.clipboardState === 2 ? '禁止网站使用剪贴板' : '允许网站使用剪贴板'
    }
    if (kind === 'openapp') {
      if (this.settings.openAppState === 3) {
        return '网站需先询问并得到许可才能打开应用'
      }
      return this.settings.openAppState === 2 ? '禁止网站打开应用' : '允许网站打开应用'
    }
    if (kind === 'geo') {
      return this.settings.geoAskFirst ? '网站需先询问并得到许可才能获取你的位置信息' : '已禁止'
    }
    if (kind === 'camera') {
      return this.settings.cameraAskFirst ? '网站需先询问并得到许可才能使用摄像头' : '已禁用'
    }
    if (kind === 'mic') {
      return this.settings.micAskFirst ? '网站需先询问并得到许可才能使用麦克风' : '已禁止'
    }
    if (kind === 'redirect') {
      return this.settings.redirectAskFirst ? '当页面重定向到非同源页面前先询问' : '允许页面重定向到任何页面'
    }
    return this.settings.backReloadEnabled ? '打开' : '关闭'
  }

  private globalAskOn(): boolean {
    if (this.pageKind === 'geo') {
      return this.settings.geoAskFirst
    }
    if (this.pageKind === 'camera') {
      return this.settings.cameraAskFirst
    }
    return this.settings.micAskFirst
  }

  private setGlobalAsk(on: boolean): void {
    // 勾选时优先询问，取消勾选时禁止。
    if (this.pageKind === 'geo') {
      this.settings.setGeoAskFirst(on)
    } else if (this.pageKind === 'camera') {
      this.settings.setCameraAskFirst(on)
    } else {
      this.settings.setMicAskFirst(on)
    }
  }

  private globalToggleState(): boolean {
    if (this.pageKind === 'redirect') {
      return !this.settings.redirectAskFirst
    }
    return this.settings.backReloadEnabled
  }

  private setGlobalToggle(on: boolean): void {
    if (this.pageKind === 'redirect') {
      // 重定向开关与禁止标志位取反。
      this.settings.setRedirectAskFirst(!on)
    } else {
      this.settings.setBackReloadEnabled(on)
    }
  }

  // 站点权限读写

  private sitePermMode(site: SiteSetting | null): number {
    if (site === null) {
      return SITE_MODE_DEFAULT
    }
    if (this.pageKind === 'clipboard') {
      return site.clipboardMode
    }
    if (this.pageKind === 'openapp') {
      return site.openAppMode
    }
    if (this.pageKind === 'geo') {
      return site.geoMode
    }
    if (this.pageKind === 'camera') {
      return site.cameraMode
    }
    if (this.pageKind === 'mic') {
      return site.micMode
    }
    if (this.pageKind === 'redirect') {
      return site.redirectMode
    }
    if (this.pageKind === 'backreload') {
      return site.backReloadMode
    }
    return 0
  }

  // 站点选项的默认项使用全局短标签。
  private globalShortValue(): string {
    const kind = this.pageKind
    if (kind === 'clipboard') {
      return this.settings.clipboardPolicyLabel()
    }
    if (kind === 'openapp') {
      return this.settings.openAppPolicyLabel()
    }
    if (kind === 'geo') {
      return this.settings.geoAskFirst ? '优先询问' : '已禁止'
    }
    if (kind === 'camera') {
      return this.settings.cameraAskFirst ? '优先询问' : '已禁止'
    }
    if (kind === 'mic') {
      return this.settings.micAskFirst ? '优先询问' : '已禁止'
    }
    if (kind === 'redirect') {
      return this.settings.redirectAskFirst ? '重定向到非同源页面前先询问' : '允许'
    }
    return this.settings.backReloadEnabled ? '打开' : '关闭'
  }

  private setSitePermMode(host: string, mode: number): void {
    // 写入路径统一为启用站点设置 + 对应位；mode 0 = 清除覆盖，空站点条目随删
    const site = this.settings.obtainSiteSetting(host)
    site.enabled = true
    if (this.pageKind === 'clipboard') {
      site.clipboardMode = mode
    } else if (this.pageKind === 'openapp') {
      site.openAppMode = mode
    } else if (this.pageKind === 'geo') {
      site.geoMode = mode
    } else if (this.pageKind === 'camera') {
      site.cameraMode = mode
    } else if (this.pageKind === 'mic') {
      site.micMode = mode
    } else if (this.pageKind === 'redirect') {
      site.redirectMode = mode
    } else if (this.pageKind === 'backreload') {
      site.backReloadMode = mode
    }
    if (mode === SITE_MODE_DEFAULT) {
      if (site.isEmptyConf()) {
        this.settings.removeSiteSetting(host)
      } else {
        this.settings.applySiteConf(site)
      }
    } else {
      this.settings.applySiteConf(site)
    }
  }

  private groupDeniedHosts(): string[] {
    return this.settings.sortedSiteHosts((site: SiteSetting): boolean => site.enabled && this.sitePermMode(site) === 2)
  }

  private groupAllowedHosts(): string[] {
    return this.settings.sortedSiteHosts((site: SiteSetting): boolean => {
      const mode = this.sitePermMode(site)
      return site.enabled && (mode === 1 || mode === SITE_PERM_ASK)
    })
  }

  // 全局禁止时第二组显示例外，否则显示允许或打开。
  private groupAllowedHeader(): string {
    if (this.pageKind === 'redirect') {
      return this.globalToggleState() ? '允许' : '例外'
    }
    if (this.pageKind === 'backreload') {
      return this.settings.backReloadEnabled ? '打开' : '例外'
    }
    if (this.pageKind === 'clipboard') {
      return this.settings.clipboardState !== 2 ? '允许' : '例外'
    }
    if (this.pageKind === 'openapp') {
      return this.settings.openAppState !== 2 ? '允许' : '例外'
    }
    if (this.pageKind === 'geo') {
      return this.settings.geoAskFirst ? '例外' : '允许'
    }
    if (this.pageKind === 'camera') {
      return this.settings.cameraAskFirst ? '例外' : '允许'
    }
    return this.settings.micAskFirst ? '例外' : '允许'
  }

  // 分组标题只传固定标识，文案在 Builder 内按当前状态读取。
  @Builder
  GroupHeader(which: string) {
    Text(this.groupHeaderText(which))
      .fontSize(12)
      .fontWeight(FontWeight.Bold)
      .fontColor($r('app.color.accent'))
      .width('100%')
      .padding({ left: 16, right: 16, top: 12, bottom: 4 })
  }

  private groupHeaderText(which: string): string {
    return which === GROUP_DENIED ? '已禁止' : this.groupAllowedHeader()
  }

  // 站点副标题随权限变化，必须在 Builder 内读取。
  @Builder
  SiteRow(host: string) {
    Column() {
      Text(host)
        .fontSize(14)
        .fontColor($r('app.color.fg'))
        .maxLines(1)
        .textOverflow({ overflow: TextOverflow.Ellipsis })
        .width('100%')
      if (this.siteRowSubLabel(host) !== '') {
        Text(this.siteRowSubLabel(host))
          .fontSize(12)
          .fontColor($r('app.color.fg_secondary'))
          .maxLines(1)
          .textOverflow({ overflow: TextOverflow.Ellipsis })
          .width('100%')
      }
    }
    .width('100%')
    .padding({ left: 16, right: 16, top: 20, bottom: 20 })
    .alignItems(HorizontalAlign.Start)
    .onClick(() => {
      this.openSiteDialog(host)
    })
  }

  private siteRowSubLabel(host: string): string {
    return this.sitePermMode(this.settings.getSiteSetting(host)) === SITE_PERM_ASK ? '优先询问' : ''
  }

  @Builder
  ExceptionGroups() {
    if (this.groupDeniedHosts().length > 0) {
      this.GroupHeader(GROUP_DENIED)
      ForEach(this.groupDeniedHosts(), (host: string) => {
        this.SiteRow(host)
      }, (host: string) => `d-${host}`)
    }
    // 第二组：允许|例外（state3 + state1），state3 行带 优先询问 副标签
    if (this.groupAllowedHosts().length > 0) {
      this.GroupHeader(GROUP_ALLOWED)
      ForEach(this.groupAllowedHosts(), (host: string) => {
        this.SiteRow(host)
      }, (host: string) => `a-${host}`)
    }
  }

  // 页面重定向、返回不重载和振动共用全局开关行。
  // 状态与文案一律在 Builder 内经 this 读取——@Builder 按值传参会丢失刷新，
  // 多个参数时也不刷新（官方 arkts-builder「按值传递参数」/「两个或两个以上参数」），
  // 故不得把 isOn/value 当参数传入。
  @Builder
  GlobalToggleRow() {
    Row({ space: 12 }) {
      Column() {
        Text(this.permTitle(this.pageKind))
          .fontSize(15)
          .fontColor($r('app.color.fg'))
          .maxLines(1)
        Text(this.globalValueText())
          .fontSize(13)
          .fontColor($r('app.color.fg_secondary'))
          .maxLines(2)
          .textOverflow({ overflow: TextOverflow.Ellipsis })
          .margin({ top: 2 })
      }
      .alignItems(HorizontalAlign.Start)
      .layoutWeight(1)
      SettingCheckControl({
        isChecked: this.globalToggleState(),
        onChange: (state: boolean): void => {
          this.setGlobalToggle(state)
        }
      })
    }
    .width('100%')
    .padding({ left: 16, right: 16, top: 13, bottom: 13 })
    .alignItems(VerticalAlign.Center)
    .id(this.permGlobalSearchId())
  }


  // 全局单选点击后立即生效并关闭。
  private openGlobalTriState(): void {
    const state = this.pageKind === 'clipboard' ? this.settings.clipboardState : this.settings.openAppState
    const checked = state === 2 ? 1 : (state === 3 ? 2 : 0)
    this.openPickDialog(this.permTitle(this.pageKind), ['允许', '禁止', '优先询问'], checked, false, '',
      (index: number): void => {
        const mode = index === 2 ? 3 : (index === 1 ? 2 : 1)
        if (this.pageKind === 'clipboard') {
          this.settings.setClipboardState(mode)
        } else {
          this.settings.setOpenAppState(mode)
        }
      }, (_host: string): void => {
      })
  }

  // 首项 = 跟随全局（mode 0），点击即改选项、确认提交
  private openSiteDialog(host: string): void {
    const mode = this.sitePermMode(this.settings.getSiteSetting(host))
    const isToggleShape = this.permShape(this.pageKind) === PERM_SHAPE_TOGGLE
    let options: string[] = []
    if (this.pageKind === 'redirect') {
      options = [`${this.globalShortValue()}（默认）`, '允许', '重定向到非同源页面前先询问']
    } else if (isToggleShape) {
      options = [`${this.globalShortValue()}（默认）`, '打开', '关闭']
    } else {
      options = [`${this.globalShortValue()}（默认）`, '允许', '禁止', '优先询问']
    }
    this.siteDialogHost = host
    this.openPickDialog(host, options, mode, true, '删除',
      (index: number): void => {
        let mode2: number
        if (isToggleShape || this.pageKind === 'redirect') {
          mode2 = index <= 0 ? SITE_MODE_DEFAULT : (index === 1 ? 1 : 2)
        } else {
          mode2 = index <= 0 ? SITE_MODE_DEFAULT : index
        }
        this.setSitePermMode(this.siteDialogHost, mode2)
      }, (_host: string): void => {
        // 清除权限覆盖，若站点没有其他设置则一并删除。
        this.setSitePermMode(this.siteDialogHost, SITE_MODE_DEFAULT)
      })
  }

  // 全局禁止时可勾选优先询问。
  private openAddDialog(): void {
    this.addHostInput = ''
    this.addAskCheck = false
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.AddExceptionDialog()
      },
      isModal: true,
      backgroundColor: Color.Transparent,
      autoCancel: true,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.addDialogId = dialogId
    }).catch((error: BusinessError) => {
      console.error(`open add exception dialog failed: ${error.message}`)
    })
  }

  // 添加例外时，优先采用询问选项，否则取与全局相反的值。
  private addException(): void {
    const host = normalizeHostInput(this.addHostInput)
    if (host === '') {
      return
    }
    const shape = this.permShape(this.pageKind)
    let mode: number
    if (shape === PERM_SHAPE_TOGGLE) {
      mode = this.globalToggleState() ? 2 : 1
    } else if (shape === PERM_SHAPE_ASK) {
      // 全局已禁止 → 例外=允许(1)；全局优先询问 → 例外=禁止(2)
      mode = this.globalAskOn() ? 2 : 1
    } else if (this.addAskCheck) {
      mode = SITE_PERM_ASK
    } else {
      const global = this.pageKind === 'clipboard' ? this.settings.clipboardState : this.settings.openAppState
      mode = global === 2 ? 1 : 2
    }
    this.setSitePermMode(host, mode)
  }

  // 提示文案描述此次例外将启用的行为。
  private addDialogMessage(): string {
    const kind = this.pageKind
    if (kind === 'clipboard') {
      return this.settings.clipboardState !== 2 ? '禁止特定网站使用剪贴板。' : '允许特定网站使用剪贴板。'
    }
    if (kind === 'openapp') {
      return this.settings.openAppState !== 2 ? '禁止特定网站打开应用。' : '允许特定网站打开应用。'
    }
    if (kind === 'geo') {
      return this.settings.geoAskFirst ? '允许特定网站使用位置信息。' : '禁止特定网站使用位置信息。'
    }
    if (kind === 'camera') {
      return this.settings.cameraAskFirst ? '允许特定网站使用摄像头。' : '禁止特定网站使用摄像头。'
    }
    if (kind === 'mic') {
      return this.settings.micAskFirst ? '允许特定网站使用麦克风。' : '禁止特定网站使用麦克风。'
    }
    if (kind === 'redirect') {
      return this.settings.redirectAskFirst ? '允许特定网站重定向到任何页面。' : '在特定网站重定向到非同源页面前先询问。'
    }
    return this.settings.backReloadEnabled ? '为特定网站关闭返回不重载。' : '为特定网站打开返回不重载。'
  }

  private addDialogShowAskCheck(): boolean {
    if (this.pageKind === 'clipboard') {
      return this.settings.clipboardState === 2
    }
    if (this.pageKind === 'openapp') {
      return this.settings.openAppState === 2
    }
    return false
  }

  @Builder
  AddExceptionDialog() {
    Column() {
      Text($r('app.string.orig_bc'))
        .fontSize(16)
        .fontWeight(FontWeight.Bold)
        .fontColor($r('app.color.fg'))
        .maxLines(1)
        .width('100%')
        .padding({ top: 8, bottom: 8 })
        .margin({ left: 16, right: 16, bottom: 6 })
      Text(this.addDialogMessage())
        .fontSize(14)
        .fontColor($r('app.color.fg_secondary'))
        .width('100%')
        .margin({ left: 16, right: 16, bottom: 4 })
      Row() {
        TextInput({ placeholder: 'www.example.com', text: this.addHostInput })
          .fontSize(14)
          .fontColor($r('app.color.fg'))
          .placeholderColor($r('app.color.dialog_hint'))
          .placeholderFont({ size: 14 })
          .backgroundColor(Color.Transparent)
          .padding({ left: 0, right: 0 })
          .height(40)
          .layoutWeight(1)
          .onChange((value: string) => {
            this.addHostInput = value
          })
      }
      .width('100%')
      .margin({ left: 16, right: 12, top: 8, bottom: 12 })
      .border({ width: { bottom: 1 }, color: $r('app.color.dialog_border') })
      if (this.addDialogShowAskCheck()) {
        Row({ space: 24 }) {
          Circle({ width: 16, height: 16 })
            .fill(this.addAskCheck ? $r('app.color.accent') : Color.Transparent)
            .stroke(this.addAskCheck ? Color.Transparent : $r('app.color.dialog_border'))
            .strokeWidth(2)
          Text($r('app.string.orig_ch'))
            .fontSize(14)
            .fontColor($r('app.color.fg'))
            .maxLines(1)
        }
        .width('100%')
        .padding({ left: 16, right: 16, top: 12, bottom: 12 })
        .onClick(() => {
          this.addAskCheck = !this.addAskCheck
        })
      }
      Row() {
        Blank()
        Text($r('app.string.cancel'))
          .fontSize(14)
          .fontColor($r('app.color.dialog_action'))
          .textAlign(TextAlign.Center)
          .constraintSize({ minWidth: 56 })
          .padding(16)
          .onClick(() => {
            this.closeAddDialog()
          })
        Text($r('app.string.confirm'))
          .fontSize(14)
          .fontColor($r('app.color.dialog_action'))
          .textAlign(TextAlign.Center)
          .constraintSize({ minWidth: 56 })
          .padding(16)
          .onClick(() => {
            this.addException()
            this.closeAddDialog()
          })
      }
      .width('100%')
      .margin({ left: 16, right: 16 })
    }
    .width('100%')
    .padding({ top: 12, bottom: 12 })
    .backgroundColor($r('app.color.dialog_bg'))
    .borderRadius(18)
    .border({ width: 1, color: $r('app.color.dialog_border') })
    .transition(dialogTransition())
  }

  private closeAddDialog(): void {
    if (this.addDialogId < 0) {
      return
    }
    this.getUIContext().getPromptAction().closeCustomDialog(this.addDialogId)
    this.addDialogId = -1
  }

  // 单选列表按 showOk 决定是否展示确认和取消按钮。
  @Local pickDialogTitle: string = ''
  @Local pickDialogOptions: string[] = []
  @Local pickDialogChecked: number = -1
  @Local pickDialogShowOk: boolean = false
  @Local pickDialogNegative: string = ''
  @Local pickDialogOnPick: (index: number) => void = (_index: number): void => {
  }
  private pickDialogId: number = -1
  @Local pickDialogOnNegative: (host: string) => void = (_host: string): void => {
  }

  private openPickDialog(title: string, options: string[], checked: number, showOk: boolean, negative: string,
    onPick: (index: number) => void, onNegative: (host: string) => void): void {
    this.pickDialogTitle = title
    this.pickDialogOptions = options
    this.pickDialogChecked = checked
    this.pickDialogShowOk = showOk
    this.pickDialogNegative = negative
    this.pickDialogOnPick = onPick
    this.pickDialogOnNegative = onNegative
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.PickDialog()
      },
      isModal: true,
      backgroundColor: Color.Transparent,
      autoCancel: true,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.pickDialogId = dialogId
    }).catch((error: BusinessError) => {
      console.error(`open pick dialog failed: ${error.message}`)
    })
  }

  @Builder
  PickDialog() {
    Column() {
      Text(this.pickDialogTitle)
        .fontSize(16)
        .fontWeight(FontWeight.Bold)
        .fontColor($r('app.color.fg'))
        .maxLines(1)
        .width('100%')
        .padding({ top: 8, bottom: 8 })
        .margin({ left: 16, right: 16, bottom: 6 })
      ForEach(this.pickDialogOptions, (label: string, index: number) => {
        // 16dp 圆形复选框在左，间距 24，padV 12 padH 16
        Row({ space: 24 }) {
          Circle({ width: 16, height: 16 })
            .fill(this.pickDialogChecked === index ? $r('app.color.accent') : Color.Transparent)
            .stroke(this.pickDialogChecked === index ? Color.Transparent : $r('app.color.dialog_border'))
            .strokeWidth(2)
          Text(label)
            .fontSize(14)
            .fontColor($r('app.color.fg'))
            .maxLines(2)
            .textOverflow({ overflow: TextOverflow.Ellipsis })
            .layoutWeight(1)
        }
        .width('100%')
        .padding({ left: 16, right: 16, top: 12, bottom: 12 })
        .onClick(() => {
          if (this.pickDialogShowOk) {
            // 有确认键的单选：原地改选，确认时提交
            this.pickDialogChecked = index
          } else {
            const pick = this.pickDialogOnPick
            this.closePickDialog()
            pick(index)
          }
        })
      }, (label: string) => label)
      if (this.pickDialogShowOk) {
        Row() {
          if (this.pickDialogNegative !== '') {
            Text(this.pickDialogNegative)
              .fontSize(14)
              .fontColor($r('app.color.dialog_action'))
              .textAlign(TextAlign.Center)
              .constraintSize({ minWidth: 56 })
              .padding(16)
              .onClick(() => {
                const negative = this.pickDialogOnNegative
                this.closePickDialog()
                negative(this.siteDialogHost)
              })
          }
          Blank()
          Text($r('app.string.cancel'))
            .fontSize(14)
            .fontColor($r('app.color.dialog_action'))
            .textAlign(TextAlign.Center)
            .constraintSize({ minWidth: 56 })
            .padding(16)
            .onClick(() => {
              this.closePickDialog()
            })
          Text($r('app.string.confirm'))
            .fontSize(14)
            .fontColor($r('app.color.dialog_action'))
            .textAlign(TextAlign.Center)
            .constraintSize({ minWidth: 56 })
            .padding(16)
            .onClick(() => {
              const pick = this.pickDialogOnPick
              this.closePickDialog()
              pick(this.pickDialogChecked)
            })
        }
        .width('100%')
        .margin({ left: 16, right: 16 })
      }
    }
    .width('100%')
    .padding({ top: 12, bottom: 12 })
    .backgroundColor($r('app.color.dialog_bg'))
    .borderRadius(18)
    .border({ width: 1, color: $r('app.color.dialog_border') })
    .transition(dialogTransition())
  }

  private closePickDialog(): void {
    if (this.pickDialogId < 0) {
      return
    }
    this.getUIContext().getPromptAction().closeCustomDialog(this.pickDialogId)
    this.pickDialogId = -1
  }
}

// Cookies 页（两开关行）
@ComponentV2
export struct CookiesSettingPage {
  private settings: AppSettings = AppSettings.getInstance()
  private navPathStack: NavPathStack = new NavPathStack()
  private settingsEdgeBackTracker: SettingsEdgeBackTracker = new SettingsEdgeBackTracker()
  // 左右推入转场：本页横向偏移由转场 delegate 驱动
  @Local slideOffset: string = '0'

  private bindAppBar(): void {
    AppBar.show({
      title: 'Cookies',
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

  // 行高亮：18dp 圆角矩形，颜色随主题亮暗（base/dark 双色资源）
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
    consumeSearchTarget(this.getUIContext(), params, host, 'searchScroll_CookiesSettingPage', 'searchRoot_CookiesSettingPage')
  }

  build() {
    NavDestination() {
      Column() {
        AppBarSpacer()
        Scroll(this.scroller) {
          Column() {
            this.CookieRow(COOKIE_ROW_MAIN)
            // 关闭 Cookies 后，拦截第三方 Cookies 的开关不可用。
            this.CookieRow(COOKIE_ROW_THIRD_PARTY)
          }
          .width('100%')
          .padding({ bottom: 20 })
        }
        .width('100%')
        .layoutWeight(1)
        .align(Alignment.Top)
.id('searchScroll_CookiesSettingPage')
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
    .id('searchRoot_CookiesSettingPage')
    .overlay(this.HlBox(), { align: Alignment.TopStart })
    .translate({ x: this.slideOffset })
    // 转场时长 220ms、加速减速曲线 —— 改用鸿蒙原生 NavDestination 转场接口
    .customTransition((operation: NavigationOperation, isEnter: boolean):
      Array<NavDestinationTransition> | undefined => {
      return buildNavSlide(this.getUIContext(), operation, isEnter, (value: string): void => {
        this.slideOffset = value
      })
    })
    .onReady((ctx: NavDestinationContext) => {
      this.navPathStack = ctx.pathStack
      this.consumeTarget(typeof ctx.pathInfo.param === 'string' ? ctx.pathInfo.param : '')
      this.bindAppBar()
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

  // 两行开关的状态、文案和禁用位均在 Builder 内直接读取。
  @Builder
  CookieRow(which: string) {
    Row({ space: 12 }) {
      Column() {
        Text(which === COOKIE_ROW_MAIN ? 'Cookies' : '拦截第三方 Cookies')
          .fontSize(15)
          .fontColor(this.cookieRowDisabled(which) ? $r('app.color.fg_secondary') : $r('app.color.fg'))
          .maxLines(1)
        if (which === COOKIE_ROW_MAIN) {
          Text(this.settings.cookiesEnabled ? '允许网站保存和读取 Cookie 数据' : '已禁止')
            .fontSize(13)
            .fontColor($r('app.color.fg_secondary'))
            .maxLines(2)
            .textOverflow({ overflow: TextOverflow.Ellipsis })
            .margin({ top: 2 })
        }
      }
      .alignItems(HorizontalAlign.Start)
      .layoutWeight(1)
      SettingCheckControl({
        isChecked: this.cookieRowChecked(which),
        disabled: this.cookieRowDisabled(which),
        onChange: (state: boolean): void => {
          if (this.cookieRowDisabled(which)) {
            return
          }
          if (which === COOKIE_ROW_MAIN) {
            this.settings.setCookiesEnabled(state)
          } else {
            this.settings.setCookiesBlockThirdParty(state)
          }
        }
      })
    }
    .width('100%')
    .padding({ left: 16, right: 16, top: 13, bottom: 13 })
    .alignItems(VerticalAlign.Center)
    .id(which === COOKIE_ROW_MAIN ? 'ssi_i0_1' : 'ssi_i0_2')
  }

  private cookieRowChecked(which: string): boolean {
    return which === COOKIE_ROW_MAIN ? this.settings.cookiesEnabled : this.settings.cookiesBlockThirdParty
  }

  // 全局 Cookies 关闭时第二行整行禁用
  private cookieRowDisabled(which: string): boolean {
    return which === COOKIE_ROW_THIRD_PARTY && !this.settings.cookiesEnabled
  }
}

// 弹出式窗口页（单开关行）
@ComponentV2
export struct PopupSettingPage {
  private settings: AppSettings = AppSettings.getInstance()
  private navPathStack: NavPathStack = new NavPathStack()
  private settingsEdgeBackTracker: SettingsEdgeBackTracker = new SettingsEdgeBackTracker()
  // 左右推入转场：本页横向偏移由转场 delegate 驱动
  @Local slideOffset: string = '0'

  private bindAppBar(): void {
    AppBar.show({
      title: $r('app.string.orig_qw'),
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

  // 行高亮：18dp 圆角矩形，颜色随主题亮暗（base/dark 双色资源）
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
    consumeSearchTarget(this.getUIContext(), params, host, 'searchScroll_PopupSettingPage', 'searchRoot_PopupSettingPage')
  }

  build() {
    NavDestination() {
      Column() {
        AppBarSpacer()
        Scroll(this.scroller) {
          Column() {
            SettingCheckRow({
              rowLabel: $r('app.string.orig_qw'), searchId: 'ssi_u3_1',
              rowDesc: this.settings.popupAskFirst ? $r('app.string.orig_qx') : $r('app.string.perm_allow'),
              isChecked: !this.settings.popupAskFirst,
              onCheckRow: (isOn: boolean): void => {
                this.settings.setPopupAskFirst(!isOn)
              }
            })
          }
          .width('100%')
          .padding({ bottom: 20 })
        }
        .width('100%')
        .layoutWeight(1)
        .align(Alignment.Top)
.id('searchScroll_PopupSettingPage')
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
    .id('searchRoot_PopupSettingPage')
    .overlay(this.HlBox(), { align: Alignment.TopStart })
    .translate({ x: this.slideOffset })
    // 转场时长 220ms、加速减速曲线 —— 改用鸿蒙原生 NavDestination 转场接口
    .customTransition((operation: NavigationOperation, isEnter: boolean):
      Array<NavDestinationTransition> | undefined => {
      return buildNavSlide(this.getUIContext(), operation, isEnter, (value: string): void => {
        this.slideOffset = value
      })
    })
    .onReady((ctx: NavDestinationContext) => {
      this.navPathStack = ctx.pathStack
      this.consumeTarget(typeof ctx.pathInfo.param === 'string' ? ctx.pathInfo.param : '')
      this.bindAppBar()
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
}

// 广告拦截例外页
// 全局开关 + 添加例外网站（提示随全局态）+
// 分组 [关闭] / [打开 ?: 例外]，站点弹窗 [打开, 关闭] + 删除
@ComponentV2
export struct AdBlockExceptionPage {
  private settings: AppSettings = AppSettings.getInstance()
  private navPathStack: NavPathStack = new NavPathStack()
  private settingsEdgeBackTracker: SettingsEdgeBackTracker = new SettingsEdgeBackTracker()
  // 左右推入转场：本页横向偏移由转场 delegate 驱动
  @Local slideOffset: string = '0'
  @Local addDialogId: number = -1
  @Local addHostInput: string = ''
  @Local siteDialogId: number = -1
  @Local siteDialogHost: string = ''
  @Local pickDialogChecked: number = -1

  private bindAppBar(): void {
    AppBar.show({
      title: $r('app.string.ad_block'),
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

  // 行高亮：18dp 圆角矩形，颜色随主题亮暗（base/dark 双色资源）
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
    consumeSearchTarget(this.getUIContext(), params, host, 'searchScroll_AdBlockExceptionPage', 'searchRoot_AdBlockExceptionPage')
  }

  build() {
    NavDestination() {
      Column() {
        AppBarSpacer()
        Scroll(this.scroller) {
          Column() {
            SettingCheckRow({
              rowLabel: $r('app.string.ad_block'), searchId: 'ssi_i_1',
              isChecked: this.settings.adBlockOn,
              onCheckRow: (isOn: boolean): void => {
                this.settings.setAdBlockOn(isOn)
              }
            })
            Row({ space: 18 }) {
              UiaIcon({ icon: $r('app.media.uia_ic_add'), iconSize: 18, iconColor: $r('app.color.fg'),
                iconName: 'ic_add' })
              Text($r('app.string.orig_bc'))
                .fontSize(14)
                .fontColor($r('app.color.fg'))
                .maxLines(1)
                .textOverflow({ overflow: TextOverflow.Ellipsis })
            }
            .width('100%')
            .padding({ left: 16, right: 16, top: 20, bottom: 20 })
            .id('ssi_i_2')
            .onClick(() => {
              this.openAddDialog()
            })
            // 第一组列出不拦截广告的网站。
            if (this.adBlockHosts(SITE_MODE_OFF).length > 0) {
              Text($r('app.string.close_btn'))
                .fontSize(12)
                .fontWeight(FontWeight.Bold)
                .fontColor($r('app.color.accent'))
                .width('100%')
                .padding({ left: 16, right: 16, top: 12, bottom: 4 })
              ForEach(this.adBlockHosts(SITE_MODE_OFF), (host: string) => {
                Text(host)
                  .fontSize(14)
                  .fontColor($r('app.color.fg'))
                  .maxLines(1)
                  .textOverflow({ overflow: TextOverflow.Ellipsis })
                  .width('100%')
                  .padding({ left: 16, right: 16, top: 20, bottom: 20 })
                  .onClick(() => {
                    this.openSiteDialog(host)
                  })
              }, (host: string) => `off-${host}`)
            }
            // 全局拦截开启时显示打开，否则显示例外。
            if (this.adBlockHosts(SITE_MODE_ON).length > 0) {
              Text(this.settings.adBlockOn ? $r('app.string.open_action') : $r('app.string.orig_i4'))
                .fontSize(12)
                .fontWeight(FontWeight.Bold)
                .fontColor($r('app.color.accent'))
                .width('100%')
                .padding({ left: 16, right: 16, top: 12, bottom: 4 })
              ForEach(this.adBlockHosts(SITE_MODE_ON), (host: string) => {
                Text(host)
                  .fontSize(14)
                  .fontColor($r('app.color.fg'))
                  .maxLines(1)
                  .textOverflow({ overflow: TextOverflow.Ellipsis })
                  .width('100%')
                  .padding({ left: 16, right: 16, top: 20, bottom: 20 })
                  .onClick(() => {
                    this.openSiteDialog(host)
                  })
              }, (host: string) => `on-${host}`)
            }
          }
          .width('100%')
          .padding({ bottom: 20 })
        }
        .width('100%')
        .layoutWeight(1)
        .align(Alignment.Top)
.id('searchScroll_AdBlockExceptionPage')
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
    .id('searchRoot_AdBlockExceptionPage')
    .overlay(this.HlBox(), { align: Alignment.TopStart })
    .translate({ x: this.slideOffset })
    // 转场时长 220ms、加速减速曲线 —— 改用鸿蒙原生 NavDestination 转场接口
    .customTransition((operation: NavigationOperation, isEnter: boolean):
      Array<NavDestinationTransition> | undefined => {
      return buildNavSlide(this.getUIContext(), operation, isEnter, (value: string): void => {
        this.slideOffset = value
      })
    })
    .onReady((ctx: NavDestinationContext) => {
      this.navPathStack = ctx.pathStack
      this.consumeTarget(typeof ctx.pathInfo.param === 'string' ? ctx.pathInfo.param : '')
      this.bindAppBar()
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

  private adBlockHosts(mode: number): string[] {
    return this.settings.sortedSiteHosts((site: SiteSetting): boolean => site.enabled && site.adBlockMode === mode)
  }

  // 首项 = 跟随全局（mode 0）
  private openSiteDialog(host: string): void {
    const site = this.settings.getSiteSetting(host)
    const mode = site !== null ? site.adBlockMode : SITE_MODE_DEFAULT
    this.siteDialogHost = host
    this.pickDialogChecked = mode
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.SiteDialog()
      },
      isModal: true,
      backgroundColor: Color.Transparent,
      autoCancel: true,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.siteDialogId = dialogId
    }).catch((error: BusinessError) => {
      console.error(`open adblock site dialog failed: ${error.message}`)
    })
  }

  // 模式 0 清除站点覆盖，空配置随之删除。
  private setSiteAdblockMode(host: string, mode: number): void {
    const site = this.settings.obtainSiteSetting(host)
    site.enabled = true
    site.adBlockMode = mode
    if (mode === SITE_MODE_DEFAULT && site.isEmptyConf()) {
      this.settings.removeSiteSetting(host)
    } else {
      this.settings.applySiteConf(site)
    }
  }

  @Builder
  SiteDialog() {
    Column() {
      Text(this.siteDialogHost)
        .fontSize(16)
        .fontWeight(FontWeight.Bold)
        .fontColor($r('app.color.fg'))
        .maxLines(1)
        .width('100%')
        .padding({ top: 8, bottom: 8 })
        .margin({ left: 16, right: 16, bottom: 6 })
      Row({ space: 24 }) {
        Circle({ width: 16, height: 16 })
          .fill(this.pickDialogChecked === 0 ? $r('app.color.accent') : Color.Transparent)
          .stroke(this.pickDialogChecked === 0 ? Color.Transparent : $r('app.color.dialog_border'))
          .strokeWidth(2)
        Text(`${this.settings.adBlockOn ? '打开' : '关闭'}（默认）`)
          .fontSize(14)
          .fontColor($r('app.color.fg'))
          .maxLines(1)
          .layoutWeight(1)
      }
      .width('100%')
      .padding({ left: 16, right: 16, top: 12, bottom: 12 })
      .onClick(() => {
        this.pickDialogChecked = 0
      })
      Row({ space: 24 }) {
        Circle({ width: 16, height: 16 })
          .fill(this.pickDialogChecked === 1 ? $r('app.color.accent') : Color.Transparent)
          .stroke(this.pickDialogChecked === 1 ? Color.Transparent : $r('app.color.dialog_border'))
          .strokeWidth(2)
        Text($r('app.string.open_action'))
          .fontSize(14)
          .fontColor($r('app.color.fg'))
          .maxLines(1)
          .layoutWeight(1)
      }
      .width('100%')
      .padding({ left: 16, right: 16, top: 12, bottom: 12 })
      .onClick(() => {
        this.pickDialogChecked = 1
      })
      Row({ space: 24 }) {
        Circle({ width: 16, height: 16 })
          .fill(this.pickDialogChecked === 2 ? $r('app.color.accent') : Color.Transparent)
          .stroke(this.pickDialogChecked === 2 ? Color.Transparent : $r('app.color.dialog_border'))
          .strokeWidth(2)
        Text($r('app.string.close_btn'))
          .fontSize(14)
          .fontColor($r('app.color.fg'))
          .maxLines(1)
          .layoutWeight(1)
      }
      .width('100%')
      .padding({ left: 16, right: 16, top: 12, bottom: 12 })
      .onClick(() => {
        this.pickDialogChecked = 2
      })
      Row() {
        Text($r('app.string.delete'))
          .fontSize(14)
          .fontColor($r('app.color.dialog_action'))
          .textAlign(TextAlign.Center)
          .constraintSize({ minWidth: 56 })
          .padding(16)
          .onClick(() => {
            // 删除后恢复全局设置。
            this.setSiteAdblockMode(this.siteDialogHost, SITE_MODE_DEFAULT)
            this.closeSiteDialog()
          })
        Blank()
        Text($r('app.string.cancel'))
          .fontSize(14)
          .fontColor($r('app.color.dialog_action'))
          .textAlign(TextAlign.Center)
          .constraintSize({ minWidth: 56 })
          .padding(16)
          .onClick(() => {
            this.closeSiteDialog()
          })
        Text($r('app.string.confirm'))
          .fontSize(14)
          .fontColor($r('app.color.dialog_action'))
          .textAlign(TextAlign.Center)
          .constraintSize({ minWidth: 56 })
          .padding(16)
          .onClick(() => {
            this.setSiteAdblockMode(this.siteDialogHost, this.pickDialogChecked)
            this.closeSiteDialog()
          })
      }
      .width('100%')
      .margin({ left: 16, right: 16 })
    }
    .width('100%')
    .padding({ top: 12, bottom: 12 })
    .backgroundColor($r('app.color.dialog_bg'))
    .borderRadius(18)
    .border({ width: 1, color: $r('app.color.dialog_border') })
    .transition(dialogTransition())
  }

  private closeSiteDialog(): void {
    if (this.siteDialogId < 0) {
      return
    }
    this.getUIContext().getPromptAction().closeCustomDialog(this.siteDialogId)
    this.siteDialogId = -1
  }

  private openAddDialog(): void {
    this.addHostInput = ''
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.AddExceptionDialog()
      },
      isModal: true,
      backgroundColor: Color.Transparent,
      autoCancel: true,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.addDialogId = dialogId
    }).catch((error: BusinessError) => {
      console.error(`open adblock add dialog failed: ${error.message}`)
    })
  }

  @Builder
  AddExceptionDialog() {
    Column() {
      Text($r('app.string.orig_bc'))
        .fontSize(16)
        .fontWeight(FontWeight.Bold)
        .fontColor($r('app.color.fg'))
        .maxLines(1)
        .width('100%')
        .padding({ top: 8, bottom: 8 })
        .margin({ left: 16, right: 16, bottom: 6 })
      Text(this.settings.adBlockOn ? $r('app.string.orig_b4') : $r('app.string.orig_b5'))
        .fontSize(14)
        .fontColor($r('app.color.fg_secondary'))
        .width('100%')
        .margin({ left: 16, right: 16, bottom: 4 })
      Row() {
        TextInput({ placeholder: 'www.example.com', text: this.addHostInput })
          .fontSize(14)
          .fontColor($r('app.color.fg'))
          .placeholderColor($r('app.color.dialog_hint'))
          .placeholderFont({ size: 14 })
          .backgroundColor(Color.Transparent)
          .padding({ left: 0, right: 0 })
          .height(40)
          .layoutWeight(1)
          .onChange((value: string) => {
            this.addHostInput = value
          })
      }
      .width('100%')
      .margin({ left: 16, right: 12, top: 8, bottom: 12 })
      .border({ width: { bottom: 1 }, color: $r('app.color.dialog_border') })
      Row() {
        Blank()
        Text($r('app.string.cancel'))
          .fontSize(14)
          .fontColor($r('app.color.dialog_action'))
          .textAlign(TextAlign.Center)
          .constraintSize({ minWidth: 56 })
          .padding(16)
          .onClick(() => {
            this.closeAddDialog()
          })
        Text($r('app.string.confirm'))
          .fontSize(14)
          .fontColor($r('app.color.dialog_action'))
          .textAlign(TextAlign.Center)
          .constraintSize({ minWidth: 56 })
          .padding(16)
          .onClick(() => {
            // 新增站点使用与全局相反的拦截策略。
            const host = normalizeHostInput(this.addHostInput)
            if (host !== '') {
              const site = this.settings.obtainSiteSetting(host)
              site.enabled = true
              site.adBlockMode = this.settings.adBlockOn ? SITE_MODE_OFF : SITE_MODE_ON
              this.settings.applySiteConf(site)
            }
            this.closeAddDialog()
          })
      }
      .width('100%')
      .margin({ left: 16, right: 16 })
    }
    .width('100%')
    .padding({ top: 12, bottom: 12 })
    .backgroundColor($r('app.color.dialog_bg'))
    .borderRadius(18)
    .border({ width: 1, color: $r('app.color.dialog_border') })
    .transition(dialogTransition())
  }

  private closeAddDialog(): void {
    if (this.addDialogId < 0) {
      return
    }
    this.getUIContext().getPromptAction().closeCustomDialog(this.addDialogId)
    this.addDialogId = -1
  }
}

@Builder
export function SiteAllPageBuilder() {
  SiteAllPage()
}

@Builder
export function FontSizePageBuilder() {
  FontSizePage()
}

@Builder
export function PermissionPageBuilder() {
  PermissionPage()
}

@Builder
export function CookiesSettingPageBuilder() {
  CookiesSettingPage()
}

@Builder
export function PopupSettingPageBuilder() {
  PopupSettingPage()
}

@Builder
export function AdBlockExceptionPageBuilder() {
  AdBlockExceptionPage()
}
