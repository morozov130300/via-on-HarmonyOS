import { showViaToastOptions } from './ViaToast'
import { i18n } from '@kit.LocalizationKit'
import { showViaConfirm } from './ViaConfirmDialog'
﻿import { common, Want } from '@kit.AbilityKit'
import { print, BusinessError, emitter } from '@kit.BasicServicesKit'
import { preferences } from '@kit.ArkData'
import { productViewManager } from '@kit.AppGalleryKit'
import { fileIo } from '@kit.CoreFileKit'
import { image } from '@kit.ImageKit'
import { common2D, drawing } from '@kit.ArkGraphics2D'
import { webview } from '@kit.ArkWeb'
import { http } from '@kit.NetworkKit'
import { window, display } from '@kit.ArkUI'
import { AppSettings, applyOrientationSetting } from '../common/Settings'
import { TabStore } from '../common/TabStore'
import { BrowserDb } from '../common/Database'
import { BookmarkFolderRec, BookmarkRec, HomeFavRec, md5Hex } from '../common/Types'
import { probePageIconCache } from '../common/FavIcons'
import { notifyHomeFavsChanged } from '../common/HomePageDoc'
import { hostOf } from '../common/SearchEngines'
import { ScanAttempt, ScanOutcome, resolveScanTarget, scanWithSystem } from '../common/ScanLauncher'
import { skipsMediaDetection, skipsUserScripts, skipsAdBlocking } from '../common/SiteRules'
import { scriptPatternMatches } from '../common/ScriptMatch'
import { isMenuId, MENU_DEFAULT_ORDER, menuIcon, menuLabel, menuSkinIconName,
  menuStateIcon, menuStateLabel, menuStateSkinIconName } from '../common/MenuItems'
import { CustomUaEntry } from '../common/UaTable'
import { UiaIcon } from './UiaIcon'
import { ZoomSlider } from './ZoomSlider'
import { triggerTranslateEngine } from './TranslateMenu'
import { computeDialogWidthVp } from './UiaDialogCard'
import { UiInsets, applyStatusBarVisible } from '../common/Immersive'
import { UiaDialogButton } from './UiaDialogButton'
import { ViaStandardDialog, ViaStandardDialogAction, ViaStandardDialogItem } from './ViaStandardDialog'
import { showViaToast } from './ViaToast'
import { dialogTransition, menuTransition, menuTransitionTop, dimTransition, BEZIER_0202_CURVE } from '../common/Transitions'
import { ViewSource } from '../common/ViewSource'
import { TAB_BOUNCE_EVENT_ID } from './Toolbar'
import { clearAllCache } from '../common/DiskCleaner'
import { pruneScriptCaches } from '../common/GmRuntime'
import { photoAccessHelper } from '@kit.MediaLibraryKit'

// 「浏览器标识」弹窗选项文案
class UaChoice {
  key: string
  label: string

  constructor(key: string, label: string) {
    this.key = key
    this.label = label
  }
}

const UA_CHOICES: UaChoice[] = [
  new UaChoice('default', '默认'),
  new UaChoice('android_phone', 'Android (手机)'),
  new UaChoice('android_tablet', 'Android (平板)'),
  new UaChoice('win_chrome', 'Windows (Chrome)'),
  new UaChoice('win_ie11', 'Windows (IE 11)'),
  new UaChoice('mac', 'macOS'),
  new UaChoice('iphone', 'iPhone'),
  new UaChoice('ipad', 'iPad'),
  new UaChoice('symbian', '塞班 (Symbian)')
]

// 添加/编辑书签弹窗「选择文件夹」页列表行
class AbFolderRow {
  id: number
  title: string
  level: number
  hasChildren: boolean
  expanded: boolean

  constructor(id: number, title: string, level: number, hasChildren: boolean, expanded: boolean) {
    this.id = id
    this.title = title
    this.level = level
    this.hasChildren = hasChildren
    this.expanded = expanded
  }
}

// 清除数据项（鸿蒙已移除「表单数据」）
const CLEAR_DATA_ITEMS: string[] = [
  '缓存',
  '历史',
  '关闭的标签页',
  '网页存储',
  'Cookies (登录状态)',
  '应用缓存'
]
// 各项对应 cleardata2 位：缓存1|历史4|关闭的标签页64|网页存储8|Cookies16|应用缓存32（表单数据位2仅保留存储语义）
const CLEAR_DATA_BITS: number[] = [1, 4, 64, 8, 16, 32]

// 举报网站上报接口与鉴权
const REPORT_ENDPOINT: string = 'https://ra.viayoo.com/report_abuse'
const REPORT_TOKEN: string = 'Bearer tk_o4s4ghe1tqu60mj0ljy5im762ebrr'

// 「标记广告」：注入元素选择器，点击广告元素后经 console 通道
// （TabWeb.onConsole）回传资源域名，加入自定义拦截规则并刷新。
// 图片长按菜单「标记广告」项复用同一注入脚本
export const MARK_AD_INJECT_JS: string = `(function(){if(window.__uia_mark_ad__){return;}`
  + `window.__uia_mark_ad__=true;var prev=null;`
  + `function host(u){try{var h=new URL(u,location.href).hostname;return h&&h!==location.hostname?h:'';}catch(e){return '';}}`
  + `function findUrl(el){var c=[el.getAttribute('src'),el.getAttribute('data-src'),el.getAttribute('href')];`
  + `var bg=getComputedStyle(el).backgroundImage;if(bg&&bg.indexOf('url(')>=0){c.push(bg.replace(/^.*url\\(["']?/,'').replace(/["']?\\).*$/,''));}`
  + `var img=el.querySelector('img[src],img[data-src]');if(img){c.push(img.getAttribute('src'));c.push(img.getAttribute('data-src'));}`
  + `for(var i=0;i<c.length;i++){if(c[i]){var h=host(c[i]);if(h){return h;}}}return '';}`
  + `document.addEventListener('click',function(e){e.preventDefault();e.stopPropagation();`
  + `if(prev){prev.style.outline='';}prev=e.target;prev.style.outline='2px solid #f00';`
  + `var h=findUrl(prev);if(h){console.log('uia_mark_ad:'+h);}},true);})();`

@ComponentV2
export struct MenuSheet {
  @Event onClose: () => void = () => {}
  @Event onOpenHarmonyScan: () => void = () => {}
  @Event onOpenPage: (page: string) => void = (page: string) => {}
  // 保留给 Index 的既有接线（Index 侧仍传入）。选中书签当前标签存在时
  // **在当前标签打开**，故 MenuSheet 内
  // 直接用 tabStore.navigate(url)，此回调不再参与该链路。
  @Event onOpenUrlInNewTab: (url: string) => void = (url: string) => {}
  // 请求上层打开书签快捷选择对话框（承载在 Index，避免 MenuSheet 自建一份）
  @Event onOpenBookmarkDialog: () => void = () => {}
  @Event onFindInPage: () => void = () => {}
  // 自由复制（进入模式，下次点按选中文本块）
  @Event onFreeSelect: () => void = () => {}
  @Event onShare: () => void = () => {}
  @Event onSavePage: () => void = () => {}
  @Event onOpenMedia: (urls: string[]) => void = (_urls: string[]) => {}
  @Event onOpenAi: () => void = () => {}
  @Event onOpenReader: () => void = () => {}

  @Event onReadAloud: () => void = () => {}
  private settings: AppSettings = AppSettings.getInstance()
  private tabStore: TabStore = TabStore.getInstance()
  @Local pageIndex: number = 0
  @Local showUaDialog: boolean = false
  @Local showClearDataDialog: boolean = false
  // 默认 cleardata2=7（缓存|历史），aboutToAppear 按 settings.clearData2 重算
  @Local clearDataSelection: boolean[] = [true, true, false, false, false, false]
  @Local showImageModeDialog: boolean = false
  // 下载管理选择弹窗
  @Local showDlManagerDialog: boolean = false
  // 书签快捷选择对话框（承载在 Index，此处只发事件）
  @Local showReportDialog: boolean = false
  @Local showOrientationDialog: boolean = false
  @Local showAddHomeFavDialog: boolean = false
  // 添加书签弹窗（标题/网址可编辑）
  @Local showAddBookmarkDialog: boolean = false
  @Local reportFlag1: boolean = false
  @Local reportFlag2: boolean = false
  @Local reportFlag3: boolean = false
  @Local reportRemarks: string = ''
  @Local addHomeFavTitle: string = ''
  @Local addHomeFavUrl: string = ''
  // 添加/编辑主页收藏弹窗
  @Local ahfEditing: boolean = false
  @Local ahfFaviconPath: string = ''
  @Local ahfTitleShakeX: number = 0
  @Local ahfUrlShakeX: number = 0
  // 添加到桌面弹窗：图标预览可换图、标题/网址可编辑
  @Local showAddShortcutDialog: boolean = false
  @Local scIconPath: string = ''
  @Local scTitle: string = ''
  @Local scUrl: string = ''
  @Local scTitleShakeX: number = 0
  @Local scUrlShakeX: number = 0
  private scCustomIcon: boolean = false
  @Local addBookmarkTitle: string = ''
  @Local addBookmarkUrl: string = ''
  // 添加/编辑书签弹窗双页状态（表单页 + 选文件夹页）
  @Local abPage: number = 0
  @Local abEditing: boolean = false
  @Local abBookmarkId: number = -1
  @Local abFolderId: number = 0
  @Local abFolderName: string = ''
  @Local abFolders: BookmarkFolderRec[] = []
  @Local abCollapsed: Record<string, boolean> = {}
  @Local abShowSearch: boolean = false
  @Local abFolderSearch: string = ''
  @Local abShowNewFolder: boolean = false
  @Local abNewFolderName: string = ''
  @Local abAddHomeFavChecked: boolean = false
  @Local abTitleShakeX: number = 0
  @Local abUrlShakeX: number = 0
  @Local abNewFolderShakeX: number = 0
  @Local orientationIndex: number = 0
  // 已收藏时「添加书签」条目文案变「已添加」
  @Local bookmarkUrls: string[] = []
  // 已收藏时「添加主页收藏」文案变「已添加」
  @Local homeFavUrls: string[] = []
  // 统一翻页式菜单（工具箱即往后翻一页），由 SwiperController 驱动点击翻页
  private swiperController: SwiperController = new SwiperController()
  private insets: UiInsets = UiInsets.getInstance()

  aboutToAppear(): void {
    BrowserDb.getInstance().listBookmarks().then((items) => {
      const urls: string[] = []
      for (const item of items) {
        urls.push(item.url)
      }
      this.bookmarkUrls = urls
    })
    BrowserDb.getInstance().listHomeFavs().then((items) => {
      const urls: string[] = []
      for (const item of items) {
        urls.push(item.url)
      }
      this.homeFavUrls = urls
    })
    // 持久化上次清除数据勾选
    const selection: boolean[] = []
    for (let i = 0; i < CLEAR_DATA_BITS.length; i++) {
      selection.push((this.settings.clearData2 & CLEAR_DATA_BITS[i]) !== 0)
    }
    this.clearDataSelection = selection
  }

  // 布局1=工具栏在上 → 菜单容器贴顶，其余贴底，
  // 由 Index 经 AppStorage 'uia_menu_layout' 提供。
  private menuLayout(): number {
    return AppStorage.get<number>('uia_menu_layout') ?? 0
  }

  // 菜单宽 = min(容器宽,容器高)；大屏非布局0 时
  //   min(短边-96dp, 384dp)。由 Index 经 AppStorage 'uia_menu_size_vp' 提供（含 384dp 宽限）。
  private menuWidthVp(): number {
    const size: number = AppStorage.get<number>('uia_menu_size_vp') ?? 0
    return size > 0 ? size : 0
  }

  // 菜单横向**永远贴右缘**（TOP|END / BOTTOM|END）。
  // 手机竖屏菜单宽=短边=全宽看不出差异；
  // 横屏（窗口宽>>菜单宽）时必须贴右，纵向对齐按布局贴顶/贴底，居中渲染是移植偏差。
  private menuAlignEnd(): boolean {
    return true
  }

  build() {
    // 纵向按布局贴顶/贴底、横向贴 END（右缘）。
    // ArkUI Stack 用九宫格 Alignment 等价表达：TopEnd/BottomEnd。
    Stack({ alignContent: this.menuAlignEnd()
      ? (this.menuLayout() === 1 ? Alignment.TopEnd : Alignment.BottomEnd)
      : (this.menuLayout() === 1 ? Alignment.Top : Alignment.Bottom) }) {
      Column()
        .width('100%')
        .height('100%')
        .backgroundColor('rgba(0,0,0,0.2)')
        .transition(dimTransition(160))
        .onClick(() => {
          this.onClose()
        })

      Column() {
        this.MainPager()
        this.DotsBar()
        this.BottomRow()
      }
      // 菜单宽 = min(容器宽,容器高)，大屏非布局0 时 min(短边-96, 384)。
      // ★ 必须给显式 width：容器原先只有 constraintSize.maxWidth，而内部 Grid/Button 全是
      //   width('100%')，百分比相对父宽、父宽又由内容决定 → 循环依赖，Column 塌成最小内容宽
      //   （表现为菜单变一条窄条、Grid 5 列挤成 1 列、文案被裁）。
      // 窗口宽度取全量、贴右缘，无左右 margin。
      .width(this.menuWidthVp() > 0 ? this.menuWidthVp() : '92%')
      // 悬浮菜单不侵入系统栏：贴顶时顶 = 状态栏底、贴底时底 = 导航条顶，
      // 无额外 +8/16 偏移；横屏贴右同理贴边。
      .margin({
        top: this.menuLayout() === 1 ? this.insets.top : 0,
        bottom: this.menuLayout() === 1 ? 0 : this.insets.bottom
      })
      // 圆角 18dp
      .borderRadius(18)
      .clip(true)
      // 1dp 描边，无阴影、无容器 padding
      .border({ width: 1, color: $r('app.color.dialog_border') })
      .backgroundColor($r('app.color.menu_bg'))
      // 贴底/贴顶两种窗口动画位移方向相反，必须分支。
      .transition(this.menuLayout() === 1
        ? menuTransitionTop(this.getUIContext())
        : menuTransition(this.getUIContext()))

      if (this.showUaDialog) {
        this.UaDialog()
      }
      if (this.showFontDialog) {
        this.FontSizeDialog()
      }
      if (this.showClearDataDialog) {
        this.ClearDataDialog()
      }
      if (this.showImageModeDialog) {
        this.ImageModeDialog()
      }
      if (this.showDlManagerDialog) {
        this.DlManagerDialog()
      }
      // 书签快捷选择对话框的承载统一收敛到 Index.ets（showBookmarkPicker），
      // 此处不再自建一份：菜单长按经 onOpenBookmarkDialog 交回 Index，避免双份入口。
      if (this.showReportDialog) {
        this.ReportDialog()
      }
      if (this.showOrientationDialog) {
        this.OrientationDialog()
      }
      if (this.showAddHomeFavDialog) {
        this.AddHomeFavDialog()
      }
      if (this.showAddBookmarkDialog) {
        this.AddBookmarkDialog()
      }
      if (this.showAddShortcutDialog) {
        this.AddShortcutDialog()
      }
    }
    .width('100%')
    .height('100%')
  }

  // 有选中标识时标题显示「浏览器标识（名称）」，
  // 自定义 UA 取条目名，预设取 UA_CHOICES 名；无匹配回退原静态标题
  private uaDialogTitle(): string | Resource {
    const key = this.settings.uaKey
    let name: string | null = null
    if (key === 'custom') {
      const list = this.settings.customUaList
      for (let i = 0; i < list.length; i++) {
        if (list[i].ua === this.settings.customUa) {
          name = list[i].title
          break
        }
      }
    } else {
      for (let i = 0; i < UA_CHOICES.length; i++) {
        if (UA_CHOICES[i].key === key) {
          name = UA_CHOICES[i].label
          break
        }
      }
    }
    return name !== null ? $r('app.string.ua_title_fmt', name) : $r('app.string.browser_ua')
  }

  // 「浏览器标识」居中弹窗：视频同款标题 + 单选列表
  @Builder
  UaDialog() {
    Stack({ alignContent: Alignment.Center }) {
      Column() {
        Text(this.uaDialogTitle())
          .fontSize('16fp')
          .fontWeight(FontWeight.Bold)
          .fontColor($r('app.color.fg'))
          .maxLines(1)
          .textOverflow({ overflow: TextOverflow.Ellipsis })
          .width('100%')
          .padding({ left: 16, right: 16, top: 8, bottom: 8 })
          .margin({ bottom: 6 })
        Scroll() {
          Column() {
            ForEach(UA_CHOICES, (choice: UaChoice) => {
              Row({ space: 24 }) {
                Circle({ width: 16, height: 16 })
                  .fill(this.settings.uaKey === choice.key ? $r('app.color.accent') : Color.Transparent)
                  .stroke(this.settings.uaKey === choice.key ? $r('app.color.accent') : $r('app.color.dialog_border'))
                  .strokeWidth(2)
                Text(choice.label)
                  .fontSize('14fp')
                  .fontColor($r('app.color.fg'))
                  .maxLines(1)
                  .textOverflow({ overflow: TextOverflow.Ellipsis })
                  .layoutWeight(1)
              }
              .width('100%')
              .padding({ left: 16, right: 16, top: 12, bottom: 12 })
              .onClick(() => {
                this.applyUaChoice(choice.key)
              })
            }, (choice: UaChoice) => choice.key)
            // 固定 9 项后追加用户自定义 UA 列表
            ForEach(this.settings.customUaList, (entry: CustomUaEntry) => {
              Row({ space: 24 }) {
                Circle({ width: 16, height: 16 })
                  .fill(this.settings.uaKey === 'custom' && this.settings.customUa === entry.ua
                    ? $r('app.color.accent') : Color.Transparent)
                  .stroke(this.settings.uaKey === 'custom' && this.settings.customUa === entry.ua
                    ? $r('app.color.accent') : $r('app.color.dialog_border'))
                  .strokeWidth(2)
                Text(entry.title)
                  .fontSize('14fp')
                  .fontColor($r('app.color.fg'))
                  .maxLines(1)
                  .textOverflow({ overflow: TextOverflow.Ellipsis })
                  .layoutWeight(1)
              }
              .width('100%')
              .padding({ left: 16, right: 16, top: 12, bottom: 12 })
              .onClick(() => {
                this.settings.setCustomUa(entry.ua)
                this.applyUaChoice('custom')
              })
            }, (entry: CustomUaEntry) => entry.title + entry.ua)
          }
          .width('100%')
        }
        .width('100%')
      }
      .width(computeDialogWidthVp())
      .padding({ top: 12, bottom: 12 })
      .constraintSize({ maxHeight: '70%' })
      .backgroundColor($r('app.color.dialog_bg'))
      .borderRadius(18)
      .border({ width: 1, color: $r('app.color.dialog_border') })
      .transition(dialogTransition())
      // 卡片吞掉点击：防止点标题/空白等无手势区域透传到遮罩误关弹窗
      .onClick(() => {
      })
    }
    .width('100%')
    .height('100%')
    .backgroundColor('rgba(0,0,0,0.4)')
    .transition(dimTransition(240))
    .onClick(() => {
      this.showUaDialog = false
    })
  }

  // 菜单条目顺序：定制菜单页写入的 settings.menuOrder 为主序，
  // 旧数据/新增条目按 MENU_DEFAULT_ORDER 补齐；隐藏条目（menuHidden）不渲染
  private mainItemIds(): string[] {
    const ids: string[] = []
    for (const id of this.settings.menuOrder) {
      if (isMenuId(id) && !this.hidden(id) && ids.indexOf(id) < 0) {
        ids.push(id)
      }
    }
    for (const id of MENU_DEFAULT_ORDER) {
      if (ids.indexOf(id) < 0 && !this.hidden(id)) {
        ids.push(id)
      }
    }
    if (ids.length === 0) {
      return MENU_DEFAULT_ORDER.slice()
    }
    return ids
  }

  // 行数 = 总条目数 > 5 ? 2 : 1（网格
  // 每页恒同高）；网格高 = 行数 × 行高（行高 ≈ 87dp：条目上下
  // padding 15×2 + 图标 24 + drawablePadding 2 + 两行 11sp 文本）。
  private gridRows(): number {
    return this.mainItemIds().length > 5 ? 2 : 1
  }

  private gridHeightVp(): number {
    return this.gridRows() * 87
  }

  @Builder
  MainPager() {
    Swiper(this.swiperController) {
      ForEach(this.chunk(this.mainItemIds(), 10), (page: string[]) => {
        Grid() {
          ForEach(page, (menuId: string) => {
            GridItem() {
              this.MainCell(menuId)
            }
          }, (menuId: string) => menuId)
        }
        .columnsTemplate('1fr 1fr 1fr 1fr 1fr')
        .rowsTemplate(this.gridRows() > 1 ? '1fr 1fr' : '1fr')
        .rowsGap(6)
        .width('100%')
        .height(this.gridHeightVp())
      }, (page: string[], index: number) => `page_${index}_${page.length}`)
    }
    .width('100%')
    .height(this.gridHeightVp())
    // 网格 topMargin 12dp
    .margin({ top: 12 })
    .loop(false)
    .indicator(false)
    .onChange((index: number) => {
      this.pageIndex = index
    })
  }

  // 视频同款：每页 5 列 × 2 行（10 个条目），工具箱页即下一页
  private chunk(list: string[], size: number): string[][] {
    const pages: string[][] = []
    for (let i = 0; i < list.length; i += size) {
      pages.push(list.slice(i, i + size))
    }
    return pages
  }

  @Builder
  MainCell(id: string) {
    // enabled 状态按 id 单独同步；激活态一律换图标/标题，不做染色。
    if (id === 'save') {
      this.GridCellBody(menuIcon(id), menuLabel(id), this.menuItemEnabled(id), () => {
        this.onClose()
        this.onSavePage()
      }, () => {
      }, $r('app.color.menu_icon'), null, null, '', menuSkinIconName(id))
    } else if (id === 'night_mode') {
      // 夜间开→「日间模式」+日间图标，关→「夜间模式」+夜间图标；
      // 点击切换，长按进夜间模式设置页
      this.GridCellBody(this.menuStateOn(id) ? menuStateIcon(id) : menuIcon(id),
        this.menuStateOn(id) ? menuStateLabel(id) : menuLabel(id),
        this.menuItemEnabled(id), () => {
          this.menuAction(id)
        }, () => {
          this.onClose()
          this.onOpenPage('settingsNight')
        }, $r('app.color.menu_icon'), null, null, '',
        this.menuStateOn(id) ? menuStateSkinIconName(id) : menuSkinIconName(id))
    } else if (id === 'image_mode') {
      // 点击弹三选一弹窗（选项 有图模式/无图模式/仅 Wi-Fi 有图，勾选当前态）；
      // 标签随状态切换
      this.GridCellBody(menuIcon(id), this.imageModeLabel(), true, () => {
        this.menuAction(id)
      }, () => {
      }, $r('app.color.menu_icon'), null, null, '', menuSkinIconName(id))
    } else if (id === 'add_bookmark') {
      // 已收藏：换编辑图标 +「已添加」，点击进编辑弹窗
      this.GridCellBody(this.menuStateOn(id) ? menuStateIcon(id) : menuIcon(id),
        this.menuStateOn(id) ? menuStateLabel(id) : menuLabel(id),
        this.menuItemEnabled(id), () => {
          if (this.menuStateOn(id)) {
            this.openAddBookmarkDialog()
          } else {
            this.menuAction(id)
          }
        }, () => {
        }, $r('app.color.menu_icon'), null, null, '',
        this.menuStateOn(id) ? menuStateSkinIconName(id) : menuSkinIconName(id))
    } else if (id === 'add_home_fav') {
      // 已收藏：换编辑图标 +「已添加」；未收藏点击弹标题/网址编辑框
      this.GridCellBody(this.menuStateOn(id) ? menuStateIcon(id) : menuIcon(id),
        this.menuStateOn(id) ? menuStateLabel(id) : menuLabel(id),
        this.menuItemEnabled(id), () => {
          if (!this.menuStateOn(id)) {
            this.menuAction(id)
          }
        }, () => {
        }, $r('app.color.menu_icon'), null, null, '',
        this.menuStateOn(id) ? menuStateSkinIconName(id) : menuSkinIconName(id))
    } else if (id === 'incognito' || id === 'pc_mode' || id === 'fullscreen' || id === 'adblock') {
      // 状态开启换图标与标题（隐身→退出隐身、电脑模式→手机模式、全屏→关闭全屏、广告拦截→关闭拦截）
      this.GridCellBody(this.menuStateOn(id) ? menuStateIcon(id) : menuIcon(id),
        this.menuStateOn(id) ? menuStateLabel(id) : menuLabel(id),
        this.menuItemEnabled(id), () => {
          this.menuAction(id)
        }, () => {
          this.menuLongPress(id)
        }, $r('app.color.menu_icon'), null, null, '',
        this.menuStateOn(id) ? menuStateSkinIconName(id) : menuSkinIconName(id))
    } else if (id === 'script') {
      // 可见标签恒为「脚本」；描述随勾选态「脚本 已开启/已关闭」
      this.GridCellBody(menuIcon(id), menuLabel(id), this.menuItemEnabled(id), () => {
        this.scriptMenuAction()
      }, () => {
        this.menuLongPress(id)
      }, $r('app.color.menu_icon'), null, null,
      this.scriptMenuChecked() ? '脚本 已开启' : '脚本 已关闭', menuSkinIconName(id))
    } else if (id === 'site_settings') {
      // 描述「网站设定 已开启/已关闭」（该站点存在启用的网站设定时为开）
      this.GridCellBody(menuIcon(id), menuLabel(id), this.menuItemEnabled(id), () => {
        this.menuAction(id)
      }, () => {
        this.menuLongPress(id)
      }, $r('app.color.menu_icon'), null, null,
      this.siteConfActive() ? '网站设定 已开启' : '网站设定 已关闭', menuSkinIconName(id))
    } else if (id === 'ua') {
      // 非「默认」标识：标签显示当前标识名，描述「已设置 浏览器标识 为 X」
      this.GridCellBody(menuIcon(id), menuLabel(id), this.menuItemEnabled(id), () => {
        this.menuAction(id)
      }, () => {
        this.menuLongPress(id)
      }, $r('app.color.menu_icon'), this.effectiveUaName(), null,
      this.menuUaAccessibilityText(), menuSkinIconName(id))
    } else if (id === 'font_size') {
      // 缩放非 100%：标签显示「N%」，描述「已设置 字体大小 为 N%」
      this.GridCellBody(menuIcon(id), menuLabel(id), this.menuItemEnabled(id), () => {
        this.menuAction(id)
      }, () => {
        this.menuLongPress(id)
      }, $r('app.color.menu_icon'), this.fontZoomOverride(), null,
      this.fontZoomAccessibilityText(), menuSkinIconName(id))
    } else if (id === 'reading_mode') {
      // 阅读模式中且可用：标签变「关闭阅读模式」
      this.GridCellBody(menuIcon(id), this.readerModeLabel(), this.menuItemEnabled(id), () => {
        this.menuAction(id)
      }, () => {
        this.menuLongPress(id)
      }, $r('app.color.menu_icon'), null, null, '', menuSkinIconName(id))
    } else {
      this.GridCellBody(menuIcon(id), menuLabel(id), this.menuItemEnabled(id), () => {
        this.menuAction(id)
      }, () => {
        this.menuLongPress(id)
      }, $r('app.color.menu_icon'), null, null, '', menuSkinIconName(id))
    }
  }

  // 状态开启判定（夜间/隐身/已收藏/电脑模式/全屏/广告拦截）
  private menuStateOn(id: string): boolean {
    const tab = this.tabStore.current()
    switch (id) {
      case 'night_mode':
        return this.settings.isNightActive()
      case 'incognito':
        return this.tabStore.sessionIncognito
      case 'add_bookmark':
        return this.bookmarkUrls.indexOf(tab.url) >= 0
      case 'add_home_fav':
        return this.homeFavUrls.indexOf(tab.url) >= 0
      case 'pc_mode':
        return this.settings.siteDesktopEnabled(hostOf(tab.url))
      case 'fullscreen':
        return this.settings.fullScreen
      case 'adblock':
        return this.settings.siteAdBlockEnabled(hostOf(tab.url))
      default:
        return false
    }
  }

  // 该站点存在启用的网站设定
  private siteConfActive(): boolean {
    const tab = this.tabStore.current()
    if (!tab.url.startsWith('http')) {
      return false
    }
    const site = this.settings.getSiteSetting(hostOf(tab.url))
    return site !== null && site.enabled
  }

  // 当前生效标识名（站点条目优先；自定义取条目名，未匹配回退「自定义」）；默认返回 null
  private effectiveUaName(): string | null {
    const tab = this.tabStore.current()
    if (tab.url.startsWith('http')) {
      const site = this.settings.getSiteSetting(hostOf(tab.url))
      if (site !== null && site.enabled && site.uaMode !== '') {
        return this.uaNameForKey(site.uaMode, site.customUa)
      }
    }
    return this.uaNameForKey(this.settings.uaKey, this.settings.customUa)
  }

  private uaNameForKey(key: string, customUaValue: string): string | null {
    if (key === '' || key === 'default') {
      return null
    }
    if (key === 'custom') {
      const list = this.settings.customUaList
      for (let i = 0; i < list.length; i++) {
        if (list[i].ua === customUaValue) {
          return list[i].title
        }
      }
      return '自定义'
    }
    for (let i = 0; i < UA_CHOICES.length; i++) {
      if (UA_CHOICES[i].key === key) {
        return UA_CHOICES[i].label
      }
    }
    return null
  }

  private menuUaAccessibilityText(): string {
    const name = this.effectiveUaName()
    return name !== null ? `已设置 浏览器标识 为 ${name}` : ''
  }

  // 当前生效缩放（拖动预览 > 站点缩放 > 全局缩放，非网页 100）
  private effectiveFontZoom(): number {
    const tab = this.tabStore.current()
    if (tab.liveZoom > 0) {
      return tab.liveZoom
    }
    if (!tab.url.startsWith('http')) {
      return 100
    }
    const siteZoom = this.settings.getSiteFontZoom(hostOf(tab.url))
    return siteZoom > 0 ? siteZoom : this.settings.textZoom
  }

  private fontZoomOverride(): string | null {
    const zoom = this.effectiveFontZoom()
    return zoom !== 100 ? `${zoom}%` : null
  }

  private fontZoomAccessibilityText(): string {
    const zoom = this.effectiveFontZoom()
    return zoom !== 100 ? `已设置 字体大小 为 ${zoom}%` : ''
  }

  private readerModeLabel(): Resource {
    const tab = this.tabStore.current()
    return tab.readerActive && this.menuItemEnabled('reading_mode') ?
      $r('app.string.menu_close_reader') : menuLabel('reading_mode')
  }

  // 长按直达对应页面/弹窗
  //
  // 【锚定结论——本菜单的所有长按弹层都是「居中」，不用触点锚定】
  //   两种弹层：
  //     (a) 居中 Dialog：本菜单长按全部走这一种（书签选择/下载管理/添加书签等）。
  //     (b) 按触点 x/y + gravity(贴顶/贴底) 锚定的浮动菜单
  //         （触点离边 <10px 夹到 12dp，距边 >半屏时翻到另一侧，
  //          再减系统栏 insets）——**只** 用于 WebView 上下文菜单：
  //           图片/链接长按菜单、以图搜图引擎菜单。
  //   故本文件（菜单弹层宿主）不需要锚定；需要的锚定在 TabWeb 域（图片/链接长按 → 以图搜图），
  //   若将来要做：LongPressGesture 的 GestureEvent.fingerList[0].globalX/globalY 已是 vp 窗口坐标，
  //   菜单层是铺满窗口的 Stack，可直接用 .position()/bindPopup placement+offset 复现夹边逻辑。
  private menuLongPress(id: string): void {
    switch (id) {
      case 'settings':
        // 定制菜单页
        this.onClose()
        this.onOpenPage('menuCustom')
        break
      case 'ua':
        // 浏览器标识页
        this.onClose()
        this.onOpenPage('uaPage')
        break
      // 广告拦截**设置页**（5 行：主开关/内建规则/自定义规则/规则订阅/自动展开），
      // 对应本工程 view/SettingsAdBlockPage.ets（路由 settingsAdBlock）。
      // 注意：不是 'rules'（RulesPage = 自定义拦截规则编辑器）。
      case 'adblock':
        this.onClose()
        this.onOpenPage('settingsAdBlock')
        break
      case 'font_size':
        // 字体大小页
        this.onClose()
        this.onOpenPage('fontSettings')
        break
      case 'site_settings':
        // 网站设定页
        this.onClose()
        this.onOpenPage('siteSettings')
        break
      case 'reading_mode':
        this.onClose()
        this.onOpenPage('settingsReader')
        break
      case 'ai':
        // AI 设置页
        this.onClose()
        this.onOpenPage('aiSettings')
        break
      // 书签**快捷选择对话框**
      // （从当前页快速挑一个书签打开）。
      // 不是书签管理页；早期实现退化为跳 bookmarks，已改回对话框。
      case 'bookmarks':
        this.onClose()
        this.onOpenBookmarkDialog()
        break
      // 历史内部页
      case 'history':
        this.onClose()
        this.onOpenPage('history')
        break
      // 弹「下载管理」选择弹窗
      // （选项来自下载器枚举，勾选当前项，选中写 dlmanager 键）。
      // 鸿蒙无法枚举第三方下载器，列表只保留「内建下载器」（Settings.dlManager='builtin'），
      // 与通用设置页「下载管理」行同一数据源与写回键（settings.setDlManager）。
      case 'downloads':
        this.showDlManagerDialog = true
        break
      // 分享当前页
      case 'share':
        this.onClose()
        this.onShare()
        break
      // 添加书签弹窗（标题/网址可编辑后入库）
      case 'add_bookmark':
        this.openAddBookmarkDialog()
        break
      // 浏览器标识单选弹窗
      case 'pc_mode':
        this.showUaDialog = true
        break
      // 资源嗅探
      case 'toolbox':
        this.sniffResources()
        break
      // 点按内置翻译脚本 GM 菜单命令执行整页翻译
      case 'translate':
        this.onClose()
        triggerTranslateEngine()
        break
      // 工具栏设置页
      case 'fullscreen':
        this.onClose()
        this.onOpenPage('toolbarCustom')
        break
      // 自定义拦截规则页（网络日志/标记广告长按同页）
      case 'netlog':
      case 'mark_ad':
        this.onClose()
        this.onOpenPage('rules')
        break
      // 脚本管理页
      case 'script':
        this.onClose()
        this.onOpenPage('userScripts')
        break
      // 朗读网页
      case 'read_aloud':
        this.readAloud()
        break
      default:
        break
    }
  }

  // ===== 「脚本」菜单 ===== 「网页脚本」页由 view/WebScriptsPage 承载 =====

  // 脚本会在当前页执行判定：http(s) && 白名单豁免 && 匹配脚本
  private scriptWouldRun(): boolean {
    const url = this.tabStore.current().url
    if (!(url.startsWith('http://') || url.startsWith('https://'))) {
      return false
    }
    if (skipsUserScripts(hostOf(url))) {
      return false
    }
    return scriptPatternMatches(url, this.settings.userScripts)
  }

  // 勾选态 = 脚本已启用 && 会在当前页执行
  private scriptMenuChecked(): boolean {
    return this.settings.scriptEnabled && this.scriptWouldRun()
  }

  private scriptMenuAction(): void {
    const wouldRun = this.scriptWouldRun()
    if (!this.settings.scriptEnabled) {
      // 开启脚本并持久化，会在当前页执行时重载当前页并收起菜单；toast「脚本已启用」
      this.settings.setScriptEnabled(true)
      if (wouldRun) {
        this.onClose()
        try {
          this.tabStore.current().controller.refresh()
        } catch (error) {
          console.error('refresh after script enable failed')
        }
      }
      showViaToastOptions(this.getUIContext(), { message: '脚本已启用'})
      return
    }
    if (!wouldRun) {
      // → 脚本管理页
      this.onOpenPage('userScripts')
      return
    }
    // 收起菜单 → 「网页脚本」页（该网址匹配脚本 + GM 菜单命令）
    this.onOpenPage('webScripts')
  }

  // 菜单项在当前 URL/页面状态下是否可用。
  private menuItemEnabled(id: string): boolean {
    const tab = this.tabStore.current()
    const url: string = tab.url
    const httpUrl: boolean = url.startsWith('http://') || url.startsWith('https://')
    const homePage: boolean = tab.isHomePage()
    const fileUrl: boolean = url.startsWith('file://') || homePage
    const internalPage: boolean = this.isViaInternalPage(url) || homePage
    switch (id) {
      case 'save':
        return !fileUrl
      case 'translate':
        return httpUrl
      case 'view_source':
        return httpUrl || fileUrl
      case 'font_size':
        return !fileUrl
      case 'print':
      case 'read_aloud':
      case 'reading_mode':
      case 'open_with':
      case 'game_mode':
        return !internalPage
      case 'mark_ad': {
        const host: string = hostOf(url)
        return httpUrl && this.settings.siteAdBlockEnabled(host) && this.settings.siteJavaScriptEnabled(host)
      }
      case 'report_site':
        return httpUrl
      case 'screen_orientation':
        return this.orientationChangeAvailable()
      default:
        return true
    }
  }

  private orientationChangeAvailable(): boolean {
    try {
      const currentDisplay = display.getDefaultDisplaySync()
      const density: number = currentDisplay.densityPixels > 0 ? currentDisplay.densityPixels : 1.0
      const widthVp: number = currentDisplay.width / density
      const heightVp: number = currentDisplay.height / density
      return Math.min(widthVp, heightVp) < 600
    } catch (error) {
      return true
    }
  }

  private isViaInternalPage(url: string): boolean {
    if (!url.startsWith('file://')) {
      return false
    }
    const context = this.getUIContext().getHostContext() as common.UIAbilityContext
    const root: string = `file://${context.filesDir}/`
    if (!url.startsWith(root)) {
      return false
    }
    const relative: string = url.substring(root.length).split('?')[0].split('#')[0]
    const internalFiles: string[] = [
      'homepage.html', 'homepage2.html', 'bookmarks.html', 'folder.html', 'history.html',
      'catalog.html', 'log.html', 'res.html', 'save.html', 'blank.html', 'images.html'
    ]
    return internalFiles.indexOf(relative) >= 0
  }

  // 三态标签：有图模式/无图模式/仅 Wi-Fi 有图
  private imageModeLabel(): Resource {
    const index = this.imageModeIndex()
    if (index === 1) {
      return $r('app.string.no_image_mode')
    }
    if (index === 2) {
      return $r('app.string.image_mode_wifi')
    }
    return $r('app.string.image_mode')
  }

  // 菜单「字体大小」点击快捷弹窗。
  // 无标题无按钮，仅外点取消。
  // 内容 = 预览 "%d%%"（16sp、居中、fg、上下 margin 16）+
  // 滑条（max 30、progress=(当前-50)/5、highlight：站点模式取全局否则 100、
  // 步进 5、padH16、marginBottom16）+ 站点模式下提示「仅对当前网站生效」
  // （12sp、居中、fg_secondary、margin 上 2 下 8）
  @Local showFontDialog: boolean = false
  private fontSiteMode: boolean = false
  private fontHost: string = ''
  @Local fontDialogZoom: number = 100
  private fontHighlight: number = 100

  private openFontDialog(): void {
    const tab = this.tabStore.current()
    const host = tab.url.startsWith('http') ? hostOf(tab.url) : ''
    const siteZoom = host !== '' ? this.settings.getSiteFontZoom(host) : 0
    const siteMode = siteZoom > 0
    this.fontSiteMode = siteMode
    this.fontHost = host
    this.fontDialogZoom = siteMode ? siteZoom : this.settings.textZoom
    this.fontHighlight = siteMode ? this.settings.textZoom : 100
    this.showFontDialog = true
  }

  // 仅当当前页为网页时实时 setTextZoom
  private applyFontPreview(zoom: number): void {
    const tab = this.tabStore.current()
    if (tab.url.startsWith('http')) {
      tab.liveZoom = zoom
    }
  }

  // 站点模式写站点否则写全局
  private commitFontZoom(zoom: number): void {
    if (this.fontSiteMode && this.fontHost !== '') {
      this.settings.setSiteFontZoom(this.fontHost, zoom)
    } else {
      this.settings.setTextZoom(zoom)
    }
    this.tabStore.current().liveZoom = 0
  }

  @Builder
  FontSizeDialog() {
    Stack({ alignContent: Alignment.Center }) {
      Column() {
        Text(`${this.fontDialogZoom}%`)
          .fontSize('16fp')
          .fontColor($r('app.color.fg'))
          .width('100%')
          .textAlign(TextAlign.Center)
          .margin({ top: 16, bottom: 16 })
        ZoomSlider({
          zoom: this.fontDialogZoom,
          highlightZoom: this.fontHighlight,
          onZoomChange: (zoom: number): void => {
            this.fontDialogZoom = zoom
            this.applyFontPreview(zoom)
          },
          onZoomEnd: (zoom: number): void => {
            this.commitFontZoom(zoom)
          }
        })
          .margin({ left: 16, right: 16, bottom: 16 })
        if (this.fontSiteMode) {
          Text('仅对当前网站生效')
            .fontSize('12fp')
            .fontColor($r('app.color.fg_secondary'))
            .width('100%')
            .textAlign(TextAlign.Center)
            .margin({ top: 2, bottom: 8 })
        }
      }
      .width(computeDialogWidthVp())
      .padding({ top: 12, bottom: 12 })
      .backgroundColor($r('app.color.dialog_bg'))
      .borderRadius(18)
      .border({ width: 1, color: $r('app.color.dialog_border') })
      .transition(dialogTransition())
      // 卡片吞掉点击：防止点百分比文字/空白等无手势区域透传到遮罩误关弹窗
      .onClick(() => {
      })
    }
    .width('100%')
    .height('100%')
    .backgroundColor('rgba(0,0,0,0.4)')
    .transition(dimTransition(240))
    .onClick(() => {
      this.showFontDialog = false
    })
  }

  // 清除数据弹窗：条目与设置-通用-清除数据完全一致
  private clearDataDialogItems(): ViaStandardDialogItem[] {
    const items: ViaStandardDialogItem[] = []
    for (let i = 0; i < CLEAR_DATA_ITEMS.length; i++) {
      const item = new ViaStandardDialogItem()
      item.label = CLEAR_DATA_ITEMS[i]
      item.selected = this.clearDataSelection[i]
      item.action = (): void => {
        this.clearDataSelection[i] = !this.clearDataSelection[i]
      }
      items.push(item)
    }
    return items
  }

  private clearDataDialogActions(): ViaStandardDialogAction[] {
    const actions: ViaStandardDialogAction[] = []
    const cancel = new ViaStandardDialogAction()
    cancel.label = $r('app.string.cancel')
    cancel.action = (): void => {
      this.showClearDataDialog = false
    }
    actions.push(cancel)
    const confirm = new ViaStandardDialogAction()
    confirm.label = $r('app.string.confirm')
    confirm.action = (): void => {
      this.applyClearData()
      this.showClearDataDialog = false
      this.onClose()
    }
    actions.push(confirm)
    return actions
  }

  @Builder
  ClearDataDialog() {
    Stack({ alignContent: Alignment.Center }) {
      ViaStandardDialog({
        title: $r('app.string.clear_data'),
        items: this.clearDataDialogItems(),
        actions: this.clearDataDialogActions(),
        selectable: true
      }) {
        Column() {}
      }
    }
    .width('100%')
    .height('100%')
    .backgroundColor('rgba(0,0,0,0.4)')
    .transition(dimTransition(240))
    .onClick(() => {
      this.showClearDataDialog = false
    })
  }

  private simpleSelectionItems(labels: ResourceStr[], selectedIndex: number,
    onSelect: (index: number) => void): ViaStandardDialogItem[] {
    const items: ViaStandardDialogItem[] = []
    for (let i = 0; i < labels.length; i++) {
      const item = new ViaStandardDialogItem()
      item.label = labels[i]
      item.selected = i === selectedIndex
      item.action = (): void => {
        onSelect(i)
      }
      items.push(item)
    }
    return items
  }

  // 图片模式三选一：初始勾选即 wifiOnly→2、无图→1、有图→0
  private imageModeIndex(): number {
    if (this.settings.wifiOnlyImages) {
      return 2
    }
    if (this.settings.noImage) {
      return 1
    }
    return 0
  }


  // 「下载管理」居中选择弹窗：
  //   列表 = 下载器枚举（[0]=下载器键, [1]=显示名；首项「内建下载器」）；
  //   当前项 = dlmanager 在 [0] 中的下标；
  //   居中弹窗（锚定只用于图片长按/文本选择菜单）。
  //   点击 → 写 dlmanager、应用、toast「已设置 %1$s 为 %2$s」。
  // 鸿蒙无法枚举第三方下载器（无 cross-app Intent 查询），列表只保留「内建下载器」，
  // 写回键与通用设置页「下载管理」行一致（settings.dlManager='builtin'）。
  @Builder
  DlManagerDialog() {
    Stack({ alignContent: Alignment.Center }) {
      ViaStandardDialog({
        title: $r('app.string.orig_bf'),
        items: this.simpleSelectionItems(['内建下载器'], 0, (index: number): void => {
          this.settings.setDlManager('builtin')
          this.showDlManagerDialog = false
          this.onClose()
          showViaToast(this.getUIContext(), '已设置 下载器 为 内建下载器', $r('app.media.uia_ic_downloader'))
        }),
        selectable: true
      }) {
        Column() {}
      }
    }
    .width('100%')
    .height('100%')
    .backgroundColor('rgba(0,0,0,0.4)')
    .transition(dimTransition(240))
    .onClick(() => {
      this.showDlManagerDialog = false
    })
  }

  @Builder
  ImageModeDialog() {
    Stack({ alignContent: Alignment.Center }) {
      ViaStandardDialog({
        title: '图像',
        items: this.simpleSelectionItems([
          $r('app.string.image_mode'),
          $r('app.string.image_mode_block'),
          $r('app.string.image_mode_wifi')
        ], this.imageModeIndex(), (index: number): void => {
          this.applyImageMode(index)
        }),
        selectable: true
      }) {
        Column() {}
      }
    }
    .width('100%')
    .height('100%')
    .backgroundColor('rgba(0,0,0,0.4)')
    .transition(dimTransition(240))
    .onClick(() => {
      this.showImageModeDialog = false
    })
  }

  @Builder
  ImageModeRow(index: number, label: Resource) {
    Row({ space: 24 }) {
      Circle({ width: 16, height: 16 })
        .fill(this.imageModeIndex() === index ? $r('app.color.accent') : Color.Transparent)
        .stroke(this.imageModeIndex() === index ? Color.Transparent : $r('app.color.dialog_border'))
        .strokeWidth(2)
      Text(label)
        .fontSize('14fp')
        .fontColor($r('app.color.fg'))
        .maxLines(1)
        .textOverflow({ overflow: TextOverflow.Ellipsis })
        .layoutWeight(1)
    }
    .width('100%')
    .padding({ left: 16, right: 16, top: 12, bottom: 12 })
    .onClick(() => {
      this.applyImageMode(index)
    })
  }

  // 举报网站弹窗：三复选（位 1/2/4）+ 备注，确认后 POST 上报
  private reportDialogActions(): ViaStandardDialogAction[] {
    const actions: ViaStandardDialogAction[] = []
    const cancel = new ViaStandardDialogAction()
    cancel.label = $r('app.string.cancel')
    cancel.action = (): void => {
      this.showReportDialog = false
    }
    actions.push(cancel)
    const submit = new ViaStandardDialogAction()
    submit.label = $r('app.string.confirm')
    submit.action = (): void => {
      this.submitReport()
    }
    actions.push(submit)
    return actions
  }

  @Builder
  ReportDialog() {
    Stack({ alignContent: Alignment.Center }) {
      ViaStandardDialog({
        title: $r('app.string.report_site'),
        actions: this.reportDialogActions()
      }) {
        Column() {
          this.ReportCheckRow(1, $r('app.string.report_reason_distracting'))
          this.ReportCheckRow(2, $r('app.string.report_reason_dangerous'))
          this.ReportCheckRow(3, $r('app.string.report_reason_broken'))
          Row() {
            TextInput({ text: this.reportRemarks, placeholder: $r('app.string.report_remarks_hint') })
              .fontSize('14fp')
              .fontColor($r('app.color.fg'))
              .placeholderColor($r('app.color.fg_secondary'))
              .backgroundColor($r('app.color.surface'))
              .width('100%')
              .onChange((value: string) => {
                this.reportRemarks = value
              })
          }
          .width('100%')
          .padding({ left: 16, right: 16, top: 4, bottom: 4 })
        }
      }
    }
    .width('100%')
    .height('100%')
    .backgroundColor('rgba(0,0,0,0.4)')
    .transition(dimTransition(240))
    .onClick(() => {
      this.showReportDialog = false
    })
  }

  @Builder
  ReportCheckRow(which: number, label: Resource) {
    // checked 经 this 读取：@Builder 按值传参不刷新，勾选圈必须绑定状态字段本身
    Row({ space: 24 }) {
      Circle({ width: 16, height: 16 })
        .fill(this.reportChecked(which) ? $r('app.color.accent') : Color.Transparent)
        .stroke(this.reportChecked(which) ? Color.Transparent : $r('app.color.dialog_border'))
        .strokeWidth(2)
      Text(label)
        .fontSize('14fp')
        .fontColor($r('app.color.fg'))
        .maxLines(1)
        .textOverflow({ overflow: TextOverflow.Ellipsis })
        .layoutWeight(1)
    }
    .width('100%')
    .padding({ left: 16, right: 16, top: 12, bottom: 12 })
    .onClick(() => {
      this.toggleReport(which)
    })
  }

  private reportChecked(which: number): boolean {
    if (which === 1) {
      return this.reportFlag1
    }
    if (which === 2) {
      return this.reportFlag2
    }
    return this.reportFlag3
  }

  private toggleReport(which: number): void {
    if (which === 1) {
      this.reportFlag1 = !this.reportFlag1
    } else if (which === 2) {
      this.reportFlag2 = !this.reportFlag2
    } else {
      this.reportFlag3 = !this.reportFlag3
    }
  }

  // 屏幕方向四选一：跟随系统/自动/竖屏/横屏
  @Builder
  OrientationDialog() {
    Stack({ alignContent: Alignment.Center }) {
      ViaStandardDialog({
        title: $r('app.string.screen_orientation'),
        items: this.simpleSelectionItems([
          $r('app.string.orientation_system'),
          $r('app.string.orientation_auto'),
          $r('app.string.orientation_portrait'),
          $r('app.string.orientation_landscape')
        ], this.orientationIndex, (index: number): void => {
          this.applyOrientationChoice(index)
        }),
        selectable: true
      }) {
        Column() {}
      }
    }
    .width('100%')
    .height('100%')
    .backgroundColor('rgba(0,0,0,0.4)')
    .transition(dimTransition(240))
    .onClick(() => {
      this.showOrientationDialog = false
    })
  }

  @Builder
  OrientationRow(index: number, label: Resource) {
    Row({ space: 24 }) {
      Circle({ width: 16, height: 16 })
        .fill(this.orientationIndex === index ? $r('app.color.accent') : Color.Transparent)
        .stroke(this.orientationIndex === index ? Color.Transparent : $r('app.color.dialog_border'))
        .strokeWidth(2)
      Text(label)
        .fontSize('14fp')
        .fontColor($r('app.color.fg'))
        .maxLines(1)
        .textOverflow({ overflow: TextOverflow.Ellipsis })
        .layoutWeight(1)
    }
    .width('100%')
    .padding({ left: 16, right: 16, top: 12, bottom: 12 })
    .onClick(() => {
      this.applyOrientationChoice(index)
    })
  }

  // 添加/编辑主页收藏弹窗：
  // 标题（新=添加主页收藏 / 既有=编辑主页收藏）+ favicon 36vp +
  // 标题/地址输入（顶边框样式，hint 标题/地址）+
  // 取消/确定
  @Builder
  AddHomeFavDialog() {
    Stack({ alignContent: Alignment.Center }) {
      Column() {
        // fk（style a0）
        Text(this.ahfEditing ? $r('app.string.edit') : $r('app.string.add_home_fav'))
          .fontSize('16fp')
          .fontWeight(FontWeight.Bold)
          .fontColor($r('app.color.fg'))
          .maxLines(1)
          .textOverflow({ overflow: TextOverflow.Ellipsis })
          .width('100%')
          .padding({ left: 16, right: 16, top: 8, bottom: 8 })
          .margin({ bottom: 6 })
        Row() {
          // c6 favicon 36dp（x3：缓存 favicon；无缓存 → 无背景纯文字占位，不加灰底）
          if (this.ahfFaviconPath !== '') {
            Image(this.ahfFaviconPath)
              .width(36)
              .height(36)
              .margin({ left: 16, right: 12, top: 8 })
              .borderRadius(4)
              .objectFit(ImageFit.Cover)
          } else {
            Text(this.ahfIconText())
              .fontSize('16fp')
              .fontColor($r('app.color.fg_secondary'))
              .width(36)
              .height(36)
              .margin({ left: 16, right: 12, top: 8 })
              .textAlign(TextAlign.Center)
          }
          Column() {
            // b1 标题输入（style i/j：14sp + drawable/x 顶边框），空值校验失败时抖动
            TextInput({ text: this.addHomeFavTitle, placeholder: $r('app.string.bookmark_title_hint') })
              .fontSize('14fp')
              .fontColor($r('app.color.fg'))
              .placeholderColor($r('app.color.fg_secondary'))
              .placeholderFont({ size: 14 })
              .backgroundColor(Color.Transparent)
              .padding({ left: 0, right: 0 })
              .height(44)
              .width('100%')
              .margin({ bottom: 12 })
              .border({ width: { top: 1 }, color: $r('app.color.divider') })
              .translate({ x: this.ahfTitleShakeX })
              .onChange((value: string) => {
                this.addHomeFavTitle = value
              })
            // b2 地址输入
            TextInput({ text: this.addHomeFavUrl, placeholder: $r('app.string.bookmark_url_hint') })
              .fontSize('14fp')
              .fontColor($r('app.color.fg'))
              .placeholderColor($r('app.color.fg_secondary'))
              .placeholderFont({ size: 14 })
              .backgroundColor(Color.Transparent)
              .padding({ left: 0, right: 0 })
              .height(44)
              .width('100%')
              .margin({ bottom: 12 })
              .border({ width: { top: 1 }, color: $r('app.color.divider') })
              .translate({ x: this.ahfUrlShakeX })
              .onChange((value: string) => {
                this.addHomeFavUrl = value
              })
          }
          .layoutWeight(1)
        }
        .width('100%')
        .alignItems(VerticalAlign.Top)
        // er 取消 + ew 确定（style y）
        Row() {
          Blank()
          UiaDialogButton({
            label: $r('app.string.cancel'),
            onAction: (): void => {
              this.showAddHomeFavDialog = false
            }
          })
          UiaDialogButton({
            label: $r('app.string.confirm'),
            onAction: (): void => {
              this.submitAddHomeFav()
            }
          })
        }
        .width('100%')
        .alignItems(VerticalAlign.Center)
      }
      .width(computeDialogWidthVp())
      .padding({ top: 12, bottom: 12 })
      .backgroundColor($r('app.color.dialog_bg'))
      .borderRadius(18)
      .border({ width: 1, color: $r('app.color.dialog_border') })
      .transition(dialogTransition())
      // 卡片吞掉点击：防止点标题/空白等无手势区域透传到遮罩误关弹窗
      .onClick(() => {
      })
    }
    .width('100%')
    .height('100%')
    .backgroundColor('rgba(0,0,0,0.4)')
    .transition(dimTransition(240))
    .onClick(() => {
      this.showAddHomeFavDialog = false
    })
  }

  // 占位图标文字 = 标题首个码点（HomePage iconText 同口径）
  private ahfIconText(): string {
    const title = this.addHomeFavTitle.trim()
    if (title === '') {
      return ''
    }
    return Array.from(title)[0]
  }

  // 添加到桌面弹窗：图标预览（48vp，可点击换图）+ 标题/网址输入 + 取消/确定
  @Builder
  AddShortcutDialog() {
    Stack({ alignContent: Alignment.Center }) {
      Column() {
        Text($r('app.string.add_shortcut_title'))
          .fontSize('16fp')
          .fontWeight(FontWeight.Bold)
          .fontColor($r('app.color.fg'))
          .maxLines(1)
          .textOverflow({ overflow: TextOverflow.Ellipsis })
          .width('100%')
          .padding({ left: 16, right: 16, top: 8, bottom: 8 })
          .margin({ bottom: 6 })
        Row() {
          // 图标预览 48vp：点击唤起相册选图换图标
          if (this.scIconPath !== '') {
            Image(`file://${this.scIconPath}`)
              .width(48)
              .height(48)
              .margin({ left: 16, right: 12, top: 8 })
              .borderRadius(4)
              .objectFit(ImageFit.Cover)
              .onClick(() => {
                this.pickShortcutIcon()
              })
          } else {
            Text(this.ahfIconText())
              .fontSize('20fp')
              .fontColor($r('app.color.fg_secondary'))
              .width(48)
              .height(48)
              .margin({ left: 16, right: 12, top: 8 })
              .textAlign(TextAlign.Center)
              .onClick(() => {
                this.pickShortcutIcon()
              })
          }
          Column() {
            // 标题输入，空值校验失败时抖动
            TextInput({ text: this.scTitle, placeholder: $r('app.string.bookmark_title_hint') })
              .fontSize('14fp')
              .fontColor($r('app.color.fg'))
              .placeholderColor($r('app.color.fg_secondary'))
              .placeholderFont({ size: 14 })
              .backgroundColor(Color.Transparent)
              .padding({ left: 0, right: 0 })
              .height(44)
              .margin({ bottom: 12 })
              .border({ width: { top: 1 }, color: $r('app.color.divider') })
              .translate({ x: this.scTitleShakeX })
              .onChange((value: string) => {
                this.scTitle = value
              })
              .width('100%')
              .clip(true)
            // 网址输入，空值校验失败时抖动
            TextInput({ text: this.scUrl, placeholder: $r('app.string.bookmark_url_hint') })
              .fontSize('14fp')
              .fontColor($r('app.color.fg'))
              .placeholderColor($r('app.color.fg_secondary'))
              .placeholderFont({ size: 14 })
              .backgroundColor(Color.Transparent)
              .padding({ left: 0, right: 0 })
              .height(44)
              .margin({ bottom: 12 })
              .border({ width: { top: 1 }, color: $r('app.color.divider') })
              .translate({ x: this.scUrlShakeX })
              .onChange((value: string) => {
                this.scUrl = value
              })
              .width('100%')
              .clip(true)
          }
          .layoutWeight(1)
        }
        .width('100%')
        .padding({ right: 16 })
        .alignItems(VerticalAlign.Top)
        Row() {
          Blank()
          UiaDialogButton({
            label: $r('app.string.cancel'),
            onAction: (): void => {
              this.showAddShortcutDialog = false
            }
          })
          UiaDialogButton({
            label: $r('app.string.confirm'),
            onAction: (): void => {
              this.confirmAddShortcut()
            }
          })
        }
        .width('100%')
        .alignItems(VerticalAlign.Center)
      }
      .width(computeDialogWidthVp())
      .padding({ top: 12, bottom: 12 })
      .backgroundColor($r('app.color.dialog_bg'))
      .borderRadius(18)
      .border({ width: 1, color: $r('app.color.dialog_border') })
      .transition(dialogTransition())
      // 卡片吞掉点击：防止透传到遮罩误关弹窗
      .onClick(() => {
      })
    }
    .width('100%')
    .height('100%')
    .backgroundColor('rgba(0,0,0,0.4)')
    .transition(dimTransition(240))
    .onClick(() => {
      this.showAddShortcutDialog = false
    })
  }

  // 添加/编辑书签弹窗：双页结构（表单页 + 文件夹选择页），
  // 编辑/新增模式由入口按 URL 是否已入库判定
  @Builder
  AddBookmarkDialog() {
    Stack({ alignContent: Alignment.Center }) {
      Column() {
        if (this.abPage === 0) {
          this.AbFormPage()
        } else {
          this.AbFolderPage()
        }
      }
      .width(computeDialogWidthVp())
      .constraintSize({ maxHeight: '70%' })
      // f.xml 根 paddingTop=12 / l.xml 根 paddingTop=6，均无 bottom；
      // 底距由表单页按钮 padding（style y=16）或列表贴边提供
      .padding({ top: this.abPage === 0 ? 12 : 6 })
      .backgroundColor($r('app.color.dialog_bg'))
      .borderRadius(18)
      .border({ width: 1, color: $r('app.color.dialog_border') })
      .transition(dialogTransition())
      // 卡片吞掉点击：防止点标题/空白等无手势区域透传到遮罩误关弹窗
      .onClick(() => {
      })
    }
    .width('100%')
    .height('100%')
    .backgroundColor('rgba(0,0,0,0.4)')
    .transition(dimTransition(240))
    .onClick(() => {
      this.showAddBookmarkDialog = false
    })
  }

  // 表单页（layout/f.xml）：fk 标题头 + bo/b1 标题输入 + bp/b2 地址输入 +
  // f4 文件夹行 + am 主页收藏勾选 + et/er/ew 删除/取消/确定
  @Builder
  AbFormPage() {
    Column() {
      // fk（style a0：bold 16sp paddingV8 marginH16 mb6），编辑=编辑书签/新增=添加书签
      Text(this.abEditing ? $r('app.string.edit_bookmark') : $r('app.string.add_bookmark'))
        .fontSize('16fp')
        .fontWeight(FontWeight.Bold)
        .fontColor($r('app.color.fg'))
        .maxLines(1)
        .textOverflow({ overflow: TextOverflow.Ellipsis })
        .width('100%')
        .padding({ left: 16, right: 16, top: 8, bottom: 8 })
        .margin({ bottom: 6 })
      // bo/b1（style j + drawable/x：底部 1dp 发丝线 #30808080；f.xml 覆盖 mb=16）：
      // EditText style i（14sp、fg、hint ae、左对齐），空值校验失败时左右抖动；
      // 外层用 padding 实现 marginH16（width('100%') + margin 会横向溢出卡片）
      Row() {
        TextInput({ text: this.addBookmarkTitle, placeholder: $r('app.string.bookmark_title_hint') })
          .fontSize('14fp')
          .fontColor($r('app.color.fg'))
          .placeholderColor($r('app.color.dialog_hint'))
          .placeholderFont({ size: 14 })
          .backgroundColor(Color.Transparent)
          .padding({ left: 0, right: 0 })
          .height(44)
          .width('100%')
          .border({ width: { bottom: 1 }, color: $r('app.color.divider') })
          .translate({ x: this.abTitleShakeX })
          .onChange((value: string) => {
            this.addBookmarkTitle = value
          })
      }
      .width('100%')
      .padding({ left: 16, right: 16 })
      .margin({ bottom: 16 })
      // bp/b2
      Row() {
        TextInput({ text: this.addBookmarkUrl, placeholder: $r('app.string.bookmark_url_hint') })
          .fontSize('14fp')
          .fontColor($r('app.color.fg'))
          .placeholderColor($r('app.color.dialog_hint'))
          .placeholderFont({ size: 14 })
          .backgroundColor(Color.Transparent)
          .padding({ left: 0, right: 0 })
          .height(44)
          .width('100%')
          .border({ width: { bottom: 1 }, color: $r('app.color.divider') })
          .translate({ x: this.abUrlShakeX })
          .onChange((value: string) => {
            this.addBookmarkUrl = value
          })
      }
      .width('100%')
      .padding({ left: 16, right: 16 })
      .margin({ bottom: 16 })
      // f4 文件夹行（style z/a1 + drawable/y：同款底部发丝线，触摸无按压态），
      // 点击进选择文件夹页；空值显示 hint（ae 色），非空显示文件夹名（fg 色）
      Row() {
        Text(this.abFolderName === '' ? $r('app.string.bookmark_folder_hint') : this.abFolderName)
          .fontSize('14fp')
          .fontColor(this.abFolderName === '' ? $r('app.color.dialog_hint') : $r('app.color.fg'))
          .maxLines(1)
          .textOverflow({ overflow: TextOverflow.Ellipsis })
          .width('100%')
          .padding({ top: 8, bottom: 8 })
          .border({ width: { bottom: 1 }, color: $r('app.color.divider') })
          .onClick(() => {
            this.abFolderSearch = ''
            this.abShowSearch = false
            this.abShowNewFolder = false
            this.abNewFolderName = ''
            this.abPage = 1
          })
      }
      .width('100%')
      .padding({ left: 16, right: 16 })
      .margin({ bottom: 16 })
      // am 添加到主页收藏（style a3：12sp ae + padding 8 + marginH 16 + mb 12）
      // 整行可点：点文字与点复选框等效（Toggle 自身手势优先，点框不会二次翻转）
      Row() {
        Row() {
          Toggle({ type: ToggleType.Checkbox, isOn: this.abAddHomeFavChecked })
            .selectedColor($r('app.color.accent'))
            .onChange((isOn: boolean) => {
              this.abAddHomeFavChecked = isOn
            })
          Text($r('app.string.add_to_home_fav'))
            .fontSize('12fp')
            .fontColor($r('app.color.dialog_hint'))
            .margin({ left: 4 })
        }
        .width('100%')
        .padding(8)
        .onClick(() => {
          this.abAddHomeFavChecked = !this.abAddHomeFavChecked
        })
      }
      .width('100%')
      .padding({ left: 16, right: 16 })
      .margin({ bottom: 12 })
      // 按钮：et 删除（编辑态，textColor=@color/g 红）居左；er 取消 + ew 确定（style y）居右；
      // 行无 margin，按钮 padding 16 提供底距（f.xml 根无 bottom padding）
      Row() {
        if (this.abEditing) {
          UiaDialogButton({
            label: $r('app.string.delete'),
            labelColor: $r('app.color.danger'),
            onAction: (): void => {
              this.abDeleteBookmark()
            }
          })
        }
        Blank().layoutWeight(1)
        UiaDialogButton({
          label: $r('app.string.cancel'),
          onAction: (): void => {
            this.showAddBookmarkDialog = false
          }
        })
        UiaDialogButton({
          label: $r('app.string.confirm'),
          onAction: (): void => {
            this.abSubmitBookmark()
          }
        })
      }
      .width('100%')
      .alignItems(VerticalAlign.Center)
    }
    .width('100%')
  }

  // 文件夹选择页（layout/l.xml）：by 返回 + fk 标题/az 搜索输入 +
  // cg 搜索图标 + c_ 新建图标（旋转 45°）+ ej 新建面板 + 列表 + ey 空态
  @Builder
  AbFolderPage() {
    Column() {
      Row() {
        // by 返回（54x48、padding 13、drawable/p 按压 18dp 圆角灰底）：收面板/搜索并回表单页
        Row() {
          UiaIcon({ icon: $r('app.media.uia_ic_back'), iconSize: 22, iconColor: $r('app.color.fg'),
            iconName: 'ic_back2' })
        }
        .width(54)
        .height(48)
        .justifyContent(FlexAlign.Center)
        .alignItems(VerticalAlign.Center)
        .borderRadius(18)
        .stateStyles({
          pressed: { .backgroundColor($r('app.color.dialog_btn_pressed')) },
          normal: { .backgroundColor(Color.Transparent) }
        })
        .onClick(() => {
          this.abBackFromFolderPage()
        })
        // az 搜索输入（搜索态）替代 fk 标题：16sp 粗体 + style a1 底部发丝线，左对齐
        if (this.abShowSearch) {
          TextInput({ text: this.abFolderSearch, placeholder: $r('app.string.search') })
            .fontSize('16fp')
            .fontWeight(FontWeight.Bold)
            .fontColor($r('app.color.fg'))
            .placeholderColor($r('app.color.dialog_hint'))
            .placeholderFont({ size: 16, weight: FontWeight.Bold })
            .backgroundColor(Color.Transparent)
            .padding({ left: 0, right: 0 })
            .height(48)
            .layoutWeight(1)
            .border({ width: { bottom: 1 }, color: $r('app.color.divider') })
            .onChange((value: string) => {
              this.abFolderSearch = value
            })
        } else {
          // fk 标题（l.xml 覆盖 a0：padding/margin 归零、高对齐 by=48、垂直居中）
          Text($r('app.string.select_folder'))
            .fontSize('16fp')
            .fontWeight(FontWeight.Bold)
            .fontColor($r('app.color.fg'))
            .maxLines(1)
            .textOverflow({ overflow: TextOverflow.Ellipsis })
            .height(48)
            .layoutWeight(1)
        }
        // cg 搜索图标（48x48、padding 13、drawable/r 按压椭圆灰底）：切换搜索输入显隐
        Row() {
          UiaIcon({ icon: $r('app.media.uia_skin_ic_search'), iconSize: 22, iconColor: $r('app.color.fg'),
            iconName: 'ic_search' })
        }
        .width(48)
        .height(48)
        .justifyContent(FlexAlign.Center)
        .alignItems(VerticalAlign.Center)
        .borderRadius(24)
        .stateStyles({
          pressed: { .backgroundColor($r('app.color.dialog_btn_pressed')) },
          normal: { .backgroundColor(Color.Transparent) }
        })
        .onClick(() => {
          this.abShowSearch = !this.abShowSearch
          if (!this.abShowSearch) {
            this.abFolderSearch = ''
          }
        })
        // c_ 新建图标（48x48、drawable/r 按压椭圆灰底）：面板打开时旋转 45°
        Row() {
          UiaIcon({
            icon: $r('app.media.uia_ic_add'), iconSize: 22, iconColor: $r('app.color.fg'),
            iconName: 'ic_add',
            rotateDeg: this.abShowNewFolder ? 45 : 0
          })
        }
        .width(48)
        .height(48)
        .justifyContent(FlexAlign.Center)
        .alignItems(VerticalAlign.Center)
        .borderRadius(24)
        .stateStyles({
          pressed: { .backgroundColor($r('app.color.dialog_btn_pressed')) },
          normal: { .backgroundColor(Color.Transparent) }
        })
        .onClick(() => {
          if (this.abShowSearch) {
            this.abShowSearch = false
            this.abFolderSearch = ''
          } else {
            this.abShowNewFolder = !this.abShowNewFolder
            if (!this.abShowNewFolder) {
              this.abNewFolderName = ''
            }
          }
        })
      }
      .width('100%')
      .alignItems(VerticalAlign.Center)
      // ej 新建文件夹面板（高 48、mb 4）：ca 文件夹图标（54x48）+ aw 输入（marginV 4 → 高 40）+ f_ 确定
      if (this.abShowNewFolder) {
        Row() {
          Row() {
            UiaIcon({ icon: $r('app.media.uia_skin_ic_folder_add'), iconSize: 22, iconColor: $r('app.color.fg'),
              iconName: 'ic_folder_add' })
          }
          .width(54)
          .height(48)
          .justifyContent(FlexAlign.Center)
          .alignItems(VerticalAlign.Center)
          TextInput({ text: this.abNewFolderName, placeholder: $r('app.string.new_download') })
            .fontSize('14fp')
            .fontColor($r('app.color.fg'))
            .placeholderColor($r('app.color.dialog_hint'))
            .placeholderFont({ size: 14 })
            .backgroundColor(Color.Transparent)
            .padding({ left: 0, right: 0 })
            .height(40)
            .margin({ top: 4, bottom: 4 })
            .layoutWeight(1)
            .border({ width: { bottom: 1 }, color: $r('app.color.divider') })
            .translate({ x: this.abNewFolderShakeX })
            .onChange((value: string) => {
              this.abNewFolderName = value
            })
          // f_ 确定（14sp ?attr/a8 蓝、padding 12、minWidth 54、高 48、drawable/p 按压反馈）
          Row() {
            Text($r('app.string.confirm'))
              .fontSize('14fp')
              .fontColor($r('app.color.dialog_action'))
              .maxLines(1)
          }
          .height(48)
          .constraintSize({ minWidth: 54 })
          .justifyContent(FlexAlign.Center)
          .alignItems(VerticalAlign.Center)
          .padding({ left: 12, right: 12 })
          .borderRadius(18)
          .stateStyles({
            pressed: { .backgroundColor($r('app.color.dialog_btn_pressed')) },
            normal: { .backgroundColor(Color.Transparent) }
          })
          .onClick(() => {
            this.abCreateFolder()
          })
        }
        .width('100%')
        .height(48)
        .alignItems(VerticalAlign.Center)
        .margin({ bottom: 4 })
      }
      // 列表（搜索态扁平过滤，树态跳过折叠后代；根目录为虚拟行 id 0），贴卡片底边（无 margin）
      List() {
        ForEach(this.abVisibleRows(), (row: AbFolderRow) => {
          ListItem() {
            this.AbFolderRowView(row)
          }
        }, (row: AbFolderRow) => `${row.id}_${row.level}_${row.hasChildren}_${row.expanded}_${this.abFolderId}_${this.abFolderSearch}`)
      }
      .width('100%')
      .layoutWeight(1)
      // ey 空态（空空如也…：16sp ae 色，centerInParent）
      if (this.abVisibleRows().length === 0) {
        Text($r('app.string.empty_downloads'))
          .fontSize('16fp')
          .fontColor($r('app.color.dialog_hint'))
          .width('100%')
          .textAlign(TextAlign.Center)
          .margin({ top: 24, bottom: 24 })
      }
    }
    .width('100%')
  }

  // 文件夹行：缩进 min(9,level)*16+3 + 展开箭头 + 文件夹图标 + 标题；
  // 选中行半透明灰背景；箭头点击展开/折叠（搜索态无箭头）
  @Builder
  AbFolderRowView(row: AbFolderRow) {
    Row() {
      Row() {
        if (row.hasChildren && this.abFolderSearch.trim() === '') {
          UiaIcon({
            icon: row.expanded ? $r('app.media.uia_ic_folder_expand') : $r('app.media.uia_ic_folder_collapse'),
            iconName: row.expanded ? 'ic_folder_open' : 'ic_folder',
            iconSize: 16, iconColor: $r('app.color.fg')
          })
            .width(48)
            .height(48)
            .onClick(() => {
              this.abToggleCollapse(row.id)
            })
        } else {
          Row().width(48).height(48)
        }
        UiaIcon({ icon: $r('app.media.uia_ic_folder'), iconSize: 20, iconColor: $r('app.color.fg'),
          iconName: 'ic_folder' })
        Text(row.id === 0 ? $r('app.string.root_folder') : row.title)
          .fontSize('14fp')
          .fontColor($r('app.color.fg'))
          .maxLines(1)
          .textOverflow({ overflow: TextOverflow.Ellipsis })
          .margin({ left: 4 })
          .layoutWeight(1)
      }
      .width('100%')
      .height(48)
      .alignItems(VerticalAlign.Center)
      .padding({ left: Math.min(9, row.level) * 16 + 3, right: 12 })
      .backgroundColor(this.abFolderId === row.id ? $r('app.color.folder_row_selected') : Color.Transparent)
      .onClick(() => {
        this.abSelectFolder(row)
      })
    }
    .width('100%')
  }

  // 扫码入口：先尝试系统能力，失败后交给宿主弹自建取景器
  private startScan(): void {
    const context = this.getUIContext().getHostContext() as common.UIAbilityContext
    if (context === undefined) {
      return
    }
    this.onClose()
    scanWithSystem(context).then((attempt: ScanAttempt) => {
      if (attempt.outcome === ScanOutcome.UNAVAILABLE) {
        this.onOpenHarmonyScan()
        return
      }
      const target = resolveScanTarget(attempt.text, this.settings.engineKey,
        this.settings.activeEngineTemplate())
      if (target !== '') {
        this.tabStore.navigate(target)
      }
    })
  }

  private applyClearData(): void {
    const selected = this.clearDataSelection
    // 缓存（Http 缓存 + 内核缓存目录 + 脚本资源白名单）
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
    // 历史
    if (selected[1]) {
      BrowserDb.getInstance().clearHistory().catch((error: BusinessError) => {
        console.error(`clear history failed: ${error.message}`)
      })
      this.settings.clearSearchHistory()
    }
    // 关闭的标签页
    if (selected[2]) {
      AppStorage.setOrCreate('uia_undo_close_url', '')
    }
    // 网页存储
    if (selected[3]) {
      try {
        webview.WebStorage.deleteAllData()
      } catch (error) {
        console.error('clear web storage failed')
      }
    }
    // Cookies (登录状态)
    if (selected[4]) {
      webview.WebCookieManager.clearAllCookies().catch((error: BusinessError) => {
        console.error(`clear cookies failed: ${error.message}`)
      })
    }
    // 应用缓存
    if (selected[5]) {
      this.clearAppCache()
    }
    // 确认后持久化本次勾选（cleardata2）；
    // 「表单数据」位2已从 UI 移除，保留原存储值以保证与安卓端备份互操作
    let flags = this.settings.clearData2 & 2
    for (let i = 0; i < CLEAR_DATA_BITS.length; i++) {
      if (selected[i]) {
        flags |= CLEAR_DATA_BITS[i]
      }
    }
    this.settings.setClearData2(flags)
    showViaToastOptions(this.getUIContext(), { message: $r('app.string.cleared')})
  }

  private clearAppCache(): void {
    const context = this.getUIContext().getHostContext()
    if (context === undefined) {
      return
    }
    clearAllCache(context)
  }

  private menuAction(id: string): void {
    switch (id) {
      case 'bookmarks':
        this.onOpenPage('bookmarks')
        break
      case 'history':
        this.onOpenPage('history')
        break
      case 'downloads':
        this.onOpenPage('downloads')
        break
      case 'incognito':
        this.openIncognito()
        break
      case 'share':
        this.onClose()
        this.onShare()
        break
      case 'add_bookmark':
        this.openAddBookmarkDialog()
        break
      // 电脑模式切换当前站点桌面版标识，toast「电脑模式 已开启/已关闭」
      case 'pc_mode':
        this.togglePcMode()
        break
      // 工具箱即往后翻一页（菜单整体翻页，不存在独立的二级面板）；
      // 末页回绕到第 0 页
      case 'toolbox': {
        const pageCount = this.chunk(this.mainItemIds(), 10).length
        if (this.pageIndex >= pageCount - 1) {
          this.swiperController.changeIndex(0, true)
        } else {
          this.swiperController.showNext()
        }
        break
      }
      case 'settings':
        this.onOpenPage('settings')
        break
      // 点击直接切换夜间模式；长按 → 夜间模式设置页
      case 'night_mode':
        this.toggleNightMode()
        break
      case 'customize_menu':
        this.onClose()
        this.onOpenPage('menuCustom')
        break
      case 'refresh_page':
        this.refreshCurrent()
        break
      case 'res_sniffer':
        this.sniffResources()
        break
      case 'find':
        this.onClose()
        this.onFindInPage()
        break
      case 'offline':
        this.onOpenPage('offlinePage')
        break
      case 'translate':
        // 触发内置整页翻译引擎
        this.onClose()
        triggerTranslateEngine()
        break
      case 'add_to_desktop':
        this.addToDesktop()
        break
      case 'script':
        this.scriptMenuAction()
        break
      // 点击切换广告拦截开关 + 持久化 + 刷新当前页 + toast「广告拦截 已开启/已关闭」
      case 'adblock':
        this.toggleAdBlock()
        break
      case 'ai':
        this.onClose()
        this.onOpenAi()
        break
      case 'print':
        this.printPage()
        break
      case 'netlog':
        // 无网络日志时不打开日志页，toast 提示
        if (this.tabStore.current().networkLogs.length === 0) {
          this.onClose()
          showViaToastOptions(this.getUIContext(), {
            message: $r('app.string.net_log_empty')})
          break
        }
        this.onOpenPage('netLog')
        break
      case 'ua':
        this.showUaDialog = true
        break
      // 直达当前站点/全局网站设定页
      case 'site_settings':
        this.onOpenPage('siteSettings')
        break
      // 抽取正文进入阅读模式
      case 'reading_mode':
        this.onClose()
        this.onOpenReader()
        break
      // 直接拉起扫码，结果按网址/搜索词处理
      case 'scan_qr':
        this.startScan()
        break
      // 进入自由复制模式，下次点按选中文本块
      case 'free_select':
        this.onClose()
        this.onFreeSelect()
        break
      // 快捷滑条弹窗
      case 'font_size':
        this.openFontDialog()
        break
      // 弹出与设置页一致的清除数据多选框
      case 'clear_data':
        this.showClearDataDialog = true
        break
      // 新标签查看网页源码（outerHTML 方案落盘 file:// 打开）
      case 'view_source':
        this.viewSource()
        break
      // 切换全屏（沉浸系统栏），toast「全屏 已开启/已关闭」
      case 'fullscreen':
        this.toggleFullScreen()
        break
      // 图片三态（有图/无图/仅 Wi-Fi 有图）
      case 'image_mode':
        this.showImageModeDialog = true
        break
      // 注入元素选择器标记广告
      case 'mark_ad':
        this.markAd()
        break
      // 举报网站（POST ra.viayoo.com）
      case 'report_site':
        this.openReportDialog()
        break
      // 隐式 Want 交由其它应用打开链接
      case 'open_with':
        this.openWith()
        break
      // 游戏模式（隐藏工具栏，双击返回退出）
      case 'game_mode':
        this.toggleGameMode()
        break
      // 读取正文朗读
      case 'read_aloud':
        this.readAloud()
        break
      // 屏幕方向四选一，toast「已设置 屏幕方向 为 X」
      case 'screen_orientation':
        this.orientationIndex = Math.max(0, Math.min(3, this.settings.orientation - 1))
        this.showOrientationDialog = true
        break
      // 添加主页收藏（弹标题/网址编辑框，确认入书签）
      case 'add_home_fav':
        this.openAddHomeFavDialog()
        break
      default:
        // 死分支：39 个菜单 id 均已有 case（save 在 MainCell 单独处理），仅为穷尽兜底
        if (this.tabStore.current().isHomePage()) {
          this.homePageGuard()
        } else {
          showViaToastOptions(this.getUIContext(), { message: $r('app.string.feature_wip')})
        }
        break
    }
  }

  @Builder
  DotsBar() {
    // 半径 2dp、间距 4dp、仅一页时不渲染；自身高 4dp，
    // 上/下边距 = 布局1（贴顶）? 4/2 : 2/4；
    // 选中色 = 主题 accent，未选中 = #40808080
    if (this.chunk(this.mainItemIds(), 10).length > 1) {
      Row({ space: 4 }) {
        ForEach(this.chunk(this.mainItemIds(), 10), (_: string[], index: number) => {
          Circle({ width: 4, height: 4 })
            .fill(index === this.pageIndex ? $r('app.color.accent') : '#40808080')
        }, (_: string[], index: number) => `dot_${index}`)
      }
      .width('100%')
      .justifyContent(FlexAlign.Center)
      .height(4)
      .margin({
        top: this.menuLayout() === 1 ? 4 : 2,
        bottom: this.menuLayout() === 1 ? 2 : 4
      })
    }
  }

  // 菜单条目内容（GridCellBody 主体抽出，便于按描述类型分支挂 accessibilityText——
  // 该属性重载只收 string / Resource 单类型，不接受联合）
  @Builder
  CellContent(icon: Resource, iconColor: ResourceColor, iconName: string, label: Resource,
    labelOverride: ResourceStr | null, labelColor: ResourceColor | null, textZoom: number) {
    UiaIcon({ icon: icon, iconSize: 24, iconColor: iconColor, iconName: iconName })
    Text(labelOverride === null ? label : labelOverride)
      .fontSize(`${11 * textZoom / 100}fp`)
      .fontColor(labelColor === null ? $r('app.color.menu_text') : labelColor)
      .maxLines(2)
  }

  @Builder
  GridCellBody(icon: Resource, label: Resource, enabled: boolean, action: () => void, longPress: () => void = () => {},
    iconColor: ResourceColor = $r('app.color.menu_icon'), labelOverride: ResourceStr | null = null,
    labelColor: ResourceColor | null = null, accessibilityText: string = '', iconName: string = '') {
    if (accessibilityText === '') {
      // 菜单条目描述默认 = 条目标签
      Column({ space: 4 }) {
        this.CellContent(icon, iconColor, iconName, label, labelOverride, labelColor, this.settings.textZoom)
      }
      .width('100%')
      .height('100%')
      .justifyContent(FlexAlign.Center)
      .alignItems(HorizontalAlign.Center)
      // 菜单项 disabled 时 alpha=0.35。
      .opacity(enabled ? 1 : 0.35)
      .accessibilityText(label)
      .onClick(() => {
        if (enabled) {
          action()
        }
      })
      .parallelGesture(LongPressGesture({ repeat: false, duration: 400 }).onAction(() => {
        if (enabled) {
          longPress()
        }
      }), GestureMask.Normal)
    } else {
      Column({ space: 4 }) {
        this.CellContent(icon, iconColor, iconName, label, labelOverride, labelColor, this.settings.textZoom)
      }
      .width('100%')
      .height('100%')
      .justifyContent(FlexAlign.Center)
      .alignItems(HorizontalAlign.Center)
      // 菜单项 disabled 时 alpha=0.35。
      .opacity(enabled ? 1 : 0.35)
      .accessibilityText(accessibilityText)
      .onClick(() => {
        if (enabled) {
          action()
        }
      })
      .parallelGesture(LongPressGesture({ repeat: false, duration: 400 }).onAction(() => {
        if (enabled) {
          longPress()
        }
      }), GestureMask.Normal)
    }
  }

  // 底部行高 48dp；
  // 两个图标高撑满 + padding 13dp → 图标本体 ≈ 22dp
  @Builder
  BottomRow() {
    Row() {
      // 底部行：Space(weight3) + 退出(weight1) + 关闭(weight1)
      Blank()
        .layoutWeight(3)
      Column() {
        UiaIcon({ icon: $r('app.media.uia_ic_exit'), iconSize: 22, iconColor: $r('app.color.menu_icon'),
          iconName: 'ic_exit' })
      }
      .layoutWeight(1)
      .height(48)
      .justifyContent(FlexAlign.Center)
      .alignItems(HorizontalAlign.Center)
      // 退出应用键 contentDescription「退出」
      .accessibilityText($r('app.string.orig_i9'))
      .onClick(() => {
        this.exitApp()
      })

      Column() {
        UiaIcon({ icon: $r('app.media.uia_ic_cancel'), iconSize: 22, iconColor: $r('app.color.menu_icon'),
          iconName: 'ic_close' })
      }
      .layoutWeight(1)
      .height(48)
      .justifyContent(FlexAlign.Center)
      .alignItems(HorizontalAlign.Center)
      // 关闭菜单键 contentDescription「取消」
      .accessibilityText($r('app.string.cancel'))
      .onClick(() => {
        this.onClose()
      })
    }
    .width('100%')
    .height(48)
    .alignItems(VerticalAlign.Center)
  }

  // 桌面快捷方式（AGC 应用内快捷方式）错误码与图标约束：
  // 1006620003 = 快捷方式已存在；1006620004 = 数量达上限；图标文件 ≤100KB
  private static readonly SHORTCUT_CODE_EXISTS: number = 1006620003
  private static readonly SHORTCUT_CODE_LIMIT: number = 1006620004
  private static readonly SHORTCUT_ICON_MAX_BYTES: number = 100 * 1024

  // 菜单「添加到桌面」：带入当前页网址/标题弹窗；
  // 主页/内部页网址置空，标题为空时回退应用名
  private addToDesktop(): void {
    const tab = this.tabStore.current()
    const context = this.getUIContext().getHostContext() as common.UIAbilityContext
    const appName = context.resourceManager.getStringSync($r('app.string.app_name').id)
    this.scUrl = tab.isHomePage() ? '' : tab.url
    const rawTitle = tab.title.trim()
    this.scTitle = rawTitle !== '' ? rawTitle : appName
    this.scIconPath = ''
    this.scCustomIcon = false
    this.scTitleShakeX = 0
    this.scUrlShakeX = 0
    this.showAddShortcutDialog = true
    this.refreshShortcutPreview()
  }

  // 弹窗图标预览：站点图标缓存优先，无缓存生成首字符图标
  private refreshShortcutPreview(): void {
    const context = this.getUIContext().getHostContext() as common.UIAbilityContext
    probePageIconCache(this.scUrl, context.filesDir).then((found: string): Promise<void> => {
      if (found !== '') {
        const path = found.startsWith('file://') ? found.substring(7) : found
        try {
          fileIo.statSync(path)
          this.scIconPath = path
          return Promise.resolve()
        } catch (error) {
          console.error(`stat shortcut preview failed: ${JSON.stringify(error)}`)
        }
      }
      return this.generateLetterIcon(context, this.scUrl, this.scTitle, 216,
        `${context.filesDir}/via_shortcut_preview.png`).then((path: string): void => {
        this.scIconPath = path
      })
    }).catch((error: BusinessError): void => {
      console.error(`refresh shortcut preview failed: ${error.code} ${error.message}`)
    })
  }

  // 弹窗确认：网址空 → 抖动网址框；标题空 → 抖动标题框；
  // 通过后按当前编辑值合成图标并走 AGC 校验/请求链路
  private confirmAddShortcut(): void {
    const url = this.scUrl.trim()
    if (url === '') {
      this.shakeShortcutInput(false)
      return
    }
    const rawTitle = this.scTitle.trim()
    if (rawTitle === '') {
      this.shakeShortcutInput(true)
      return
    }
    this.showAddShortcutDialog = false
    const label = this.clampShortcutLabel(rawTitle)
    const context = this.getUIContext().getHostContext() as common.UIAbilityContext
    this.resolveShortcutIcon(context, url, rawTitle).then((iconPath: string): Promise<void> => {
      if (iconPath === '') {
        this.reportShortcutOutcome(-1, '')
        return Promise.resolve()
      }
      return this.requestDesktopShortcut(context, url, label, iconPath)
    }).catch((error: BusinessError): void => {
      console.error(`add shortcut failed: ${error.code} ${error.message}`)
      this.reportShortcutOutcome(-1, '')
    })
  }

  // AGC 校验 → 系统确认弹窗 → 添加结果 toast（toast 参数为网址 host，空取前 32 字符）；
  // 快捷方式已存在时先移除再重建（对应原版更新路径），toast 用「已更新」
  private requestDesktopShortcut(context: common.UIAbilityContext, url: string, label: string,
    iconPath: string): Promise<void> {
    const shortcutId = `sc_${md5Hex(url)}`
    const want: Want = {
      bundleName: context.abilityInfo.bundleName,
      moduleName: 'entry',
      abilityName: 'EntryAbility',
      parameters: { 'uiaUrl': url }
    }
    const host = hostOf(url)
    const toastArg = host !== '' ? host : url.substring(0, 32)
    let updated = false
    return productViewManager.checkPinShortcutPermitted(context, shortcutId, want, label, iconPath, '')
      .then((result: productViewManager.CheckShortcutResult): Promise<string> => {
        if (result.code === MenuSheet.SHORTCUT_CODE_EXISTS) {
          updated = true
          return productViewManager.removePinShortcut(context, shortcutId).then((): Promise<string> => {
            return productViewManager.checkPinShortcutPermitted(context, shortcutId, want, label, iconPath, '')
              .then((recheck: productViewManager.CheckShortcutResult): string => {
                if (recheck.code !== 0) {
                  this.reportShortcutOutcome(recheck.code, toastArg)
                  return ''
                }
                return recheck.tid ?? ''
              })
          }).catch((): string => {
            this.reportShortcutOutcome(-1, toastArg)
            return ''
          })
        }
        if (result.code !== 0) {
          this.reportShortcutOutcome(result.code, toastArg)
          return Promise.resolve('')
        }
        return Promise.resolve(result.tid ?? '')
      }).then((tid: string): Promise<void> => {
        if (tid === '') {
          return Promise.resolve()
        }
        this.onClose()
        return productViewManager.requestNewPinShortcut(context, tid).then((): void => {
          showViaToastOptions(this.getUIContext(), updated
            ? { message: $r('app.string.shortcut_updated', toastArg) }
            : { message: $r('app.string.shortcut_created', toastArg) })
        })
      }).catch((error: BusinessError): void => {
        console.error(`add shortcut failed: ${error.code} ${error.message}`)
        this.reportShortcutOutcome(error.code, toastArg)
      })
  }

  // 抖动：translationX 0→24vp→0、iterations 3
  private shakeShortcutInput(isTitle: boolean): void {
    const kf: KeyframeState[] = [
      {
        duration: 140,
        curve: BEZIER_0202_CURVE,
        event: (): void => {
          if (isTitle) {
            this.scTitleShakeX = 24
          } else {
            this.scUrlShakeX = 24
          }
        }
      },
      {
        duration: 140,
        curve: BEZIER_0202_CURVE,
        event: (): void => {
          if (isTitle) {
            this.scTitleShakeX = 0
          } else {
            this.scUrlShakeX = 0
          }
        }
      }
    ]
    this.getUIContext().keyframeAnimateTo({ delay: 0, iterations: 3 }, kf)
  }

  // 相册选图换图标：原始字节拷贝到沙箱，预览与合成共用
  private pickShortcutIcon(): void {
    try {
      const photoPicker = new photoAccessHelper.PhotoViewPicker()
      const options = new photoAccessHelper.PhotoSelectOptions()
      options.MIMEType = photoAccessHelper.PhotoViewMIMETypes.IMAGE_TYPE
      options.maxSelectNumber = 1
      photoPicker.select(options).then((result: photoAccessHelper.PhotoSelectResult) => {
        if (result.photoUris.length === 0) {
          return
        }
        const context = this.getUIContext().getHostContext() as common.UIAbilityContext
        const dst = `${context.filesDir}/via_shortcut_custom.png`
        const src = fileIo.openSync(result.photoUris[0], fileIo.OpenMode.READ_ONLY)
        try {
          fileIo.copyFileSync(src.fd, dst)
        } finally {
          fileIo.closeSync(src)
        }
        this.scCustomIcon = true
        this.scIconPath = dst
      }).catch((error: BusinessError) => {
        console.error(`pick shortcut icon failed: ${error.code} ${error.message}`)
      })
    } catch (error) {
      console.error('open photo picker failed')
    }
  }

  // 最终快捷方式图标：自定义图标 > 站点图标缓存 > 首字符图标；
  // 一律经 composeShortcutIcon 加 32% 边距导出
  private resolveShortcutIcon(context: common.UIAbilityContext, url: string,
    title: string): Promise<string> {
    if (this.scCustomIcon && this.scIconPath !== '') {
      return this.composeShortcutIcon(context, this.scIconPath)
    }
    return probePageIconCache(url, context.filesDir).then((found: string): Promise<string> => {
      if (found !== '') {
        const path = found.startsWith('file://') ? found.substring(7) : found
        try {
          fileIo.statSync(path)
          return this.composeShortcutIcon(context, path)
        } catch (error) {
          console.error(`stat shortcut icon failed: ${JSON.stringify(error)}`)
        }
      }
      return this.generateLetterIcon(context, url, title, 147,
        `${context.filesDir}/via_shortcut_base.png`).then((path: string): Promise<string> => {
        return this.composeShortcutIcon(context, path)
      })
    })
  }

  // 合成最终图标：216px 画布，边距底色取源图左上角像素，
  // 源图等比缩到 68% 居中绘制；PNG 超 100KB 时改存 WebP
  private composeShortcutIcon(context: common.UIAbilityContext, srcPath: string): Promise<string> {
    const size = 216
    const inner = 147
    const offset = 34
    const source = image.createImageSource(`file://${srcPath}`)
    return source.createPixelMap({ desiredPixelFormat: image.PixelMapFormat.RGBA_8888 })
      .then((src: image.PixelMap): Promise<image.PixelMap> => {
        return this.readCornerColor(src).then((): image.PixelMap => {
          return this.drawComposedIcon(src, size, inner, offset)
        })
      }).then((composed: image.PixelMap): Promise<string> => {
        source.release()
        return this.packShortcutIcon(context, composed)
      }).catch((error: BusinessError): string => {
        source.release()
        console.error(`compose shortcut icon failed: ${error.code} ${error.message}`)
        return ''
      })
  }

  // 按源图左上角色铺 216 画布边距，源图等比缩到 147 居中绘制
  private drawComposedIcon(src: image.PixelMap, size: number, inner: number,
    offset: number): image.PixelMap {
    const info = src.getImageInfoSync()
    // 等比缩到 147 内（只缩小不放大）
    const scale = Math.min(inner / info.size.width, inner / info.size.height, 1)
    const dstW = info.size.width * scale
    const dstH = info.size.height * scale
    const pixelMap = image.createPixelMapSync(new ArrayBuffer(size * size * 4), {
      size: { width: size, height: size },
      pixelFormat: image.PixelMapFormat.RGBA_8888
    })
    const bg = this.cornerColorCache
    const canvas = new drawing.Canvas(pixelMap)
    canvas.drawColor(bg.alpha, bg.red, bg.green, bg.blue)
    canvas.drawImageRect(src, {
      left: offset + (inner - dstW) / 2,
      top: offset + (inner - dstH) / 2,
      right: offset + (inner + dstW) / 2,
      bottom: offset + (inner + dstH) / 2
    }, new drawing.SamplingOptions(drawing.FilterMode.FILTER_MODE_LINEAR))
    src.release()
    return pixelMap
  }

  // 打包最终图标：PNG ≤100KB 直接用，超限改存 WebP（quality 80）
  private packShortcutIcon(context: common.UIAbilityContext, pixelMap: image.PixelMap): Promise<string> {
    const packer = image.createImagePacker()
    let webp = false
    return packer.packToData(pixelMap, { format: 'image/png', quality: 100 })
      .then((data: ArrayBuffer): Promise<ArrayBuffer> => {
        if (data.byteLength <= MenuSheet.SHORTCUT_ICON_MAX_BYTES) {
          return Promise.resolve(data)
        }
        webp = true
        return packer.packToData(pixelMap, { format: 'image/webp', quality: 80 })
      }).then((data: ArrayBuffer): string => {
        packer.release()
        pixelMap.release()
        const iconPath = `${context.filesDir}/via_shortcut_icon.${webp ? 'webp' : 'png'}`
        const file = fileIo.openSync(iconPath,
          fileIo.OpenMode.READ_WRITE | fileIo.OpenMode.CREATE | fileIo.OpenMode.TRUNC)
        try {
          fileIo.writeSync(file.fd, data)
        } finally {
          fileIo.closeSync(file)
        }
        return iconPath
      }).catch((error: BusinessError): string => {
        packer.release()
        pixelMap.release()
        console.error(`pack shortcut icon failed: ${error.code} ${error.message}`)
        return ''
      })
  }

  // 源图左上角像素色（边距底色），读取失败回退白色
  private cornerColorCache: common2D.Color = { alpha: 255, red: 255, green: 255, blue: 255 }

  private readCornerColor(src: image.PixelMap): Promise<void> {
    const buffer = new ArrayBuffer(4)
    const area: image.PositionArea = {
      pixels: buffer,
      offset: 0,
      stride: 4,
      region: { x: 0, y: 0, size: { width: 1, height: 1 } }
    }
    return src.readPixels(area).then((): void => {
      const px = new Uint8Array(buffer)
      this.cornerColorCache = { alpha: px[3], red: px[0], green: px[1], blue: px[2] }
    }).catch((): void => {
      this.cornerColorCache = { alpha: 255, red: 255, green: 255, blue: 255 }
    })
  }

  // 首字符图标：纯色底（颜色由网址 MD5 派生）+ 居中白色首字符，导出 PNG
  private generateLetterIcon(context: common.UIAbilityContext, url: string, title: string,
    size: number, outPath: string): Promise<string> {
    const buffer = new ArrayBuffer(size * size * 4)
    const pixelMapOptions: image.InitializationOptions = {
      size: { width: size, height: size },
      pixelFormat: image.PixelMapFormat.RGBA_8888
    }
    const pixelMap = image.createPixelMapSync(buffer, pixelMapOptions)
    const canvas = new drawing.Canvas(pixelMap)
    const bgBrush = new drawing.Brush()
    bgBrush.setColor(this.shortcutLetterColor(url))
    canvas.attachBrush(bgBrush)
    canvas.drawRect(0, 0, size, size)
    canvas.detachBrush()
    const cp = title.codePointAt(0)
    if (cp !== undefined) {
      const font = new drawing.Font()
      font.setSize(size / 4)
      const text = String.fromCodePoint(cp)
      const textWidth = font.measureText(text, drawing.TextEncoding.TEXT_ENCODING_UTF8)
      const blob = drawing.TextBlob.makeFromString(text, font)
      if (blob !== undefined) {
        const fgBrush = new drawing.Brush()
        fgBrush.setColor({ alpha: 255, red: 255, green: 255, blue: 255 })
        canvas.attachBrush(fgBrush)
        canvas.drawTextBlob(blob, (size - textWidth) / 2, size * 0.62)
        canvas.detachBrush()
      }
    }
    const packer = image.createImagePacker()
    return packer.packToData(pixelMap, { format: 'image/png', quality: 100 }).then((data: ArrayBuffer): string => {
      packer.release()
      pixelMap.release()
      const file = fileIo.openSync(outPath,
        fileIo.OpenMode.READ_WRITE | fileIo.OpenMode.CREATE | fileIo.OpenMode.TRUNC)
      try {
        fileIo.writeSync(file.fd, data)
      } finally {
        fileIo.closeSync(file)
      }
      return outPath
    }).catch((error: BusinessError): string => {
      packer.release()
      pixelMap.release()
      console.error(`pack shortcut icon failed: ${error.code} ${error.message}`)
      return ''
    })
  }

  // 按错误码给用户反馈：已存在→更新提示；达上限→上限提示；其余→失败提示
  private reportShortcutOutcome(code: number, label: string): void {
    if (code === MenuSheet.SHORTCUT_CODE_EXISTS) {
      this.onClose()
      showViaToastOptions(this.getUIContext(), { message: $r('app.string.shortcut_updated', label) })
      return
    }
    if (code === MenuSheet.SHORTCUT_CODE_LIMIT) {
      showViaToastOptions(this.getUIContext(), { message: $r('app.string.shortcut_limit') })
      return
    }
    showViaToastOptions(this.getUIContext(), { message: $r('app.string.shortcut_failed') })
  }

  // 图标底色：MD5(url) 十六进制串取三段 %128 + 100 得到 RGB
  private shortcutLetterColor(url: string): common2D.Color {
    const h = md5Hex(url)
    if (h.length < 6) {
      return { alpha: 255, red: 102, green: 102, blue: 102 }
    }
    const mid = Math.floor(h.length / 2)
    const r = 100 + parseInt(h.substring(0, 3), 16) % 128
    const g = 100 + parseInt(h.substring(h.length - 3), 16) % 128
    const b = 100 + parseInt(h.substring(mid - 3, mid), 16) % 128
    return { alpha: 255, red: r, green: g, blue: b }
  }

  // 桌面名称上限 255 字符；截断时避开代理对边界
  private clampShortcutLabel(label: string): string {
    if (label.length <= 255) {
      return label
    }
    let end = 255
    if ((label.codePointAt(254) ?? 0) > 0xFFFF) {
      end = 254
    }
    return label.substring(0, end)
  }

  // 添加/编辑书签弹窗入口：
  //   当前页 URL 已入库 → 编辑模式；未入库 → 新增；
  //   主页/内部页 → 空地址新增。文件夹初值 = 书签文件夹 → 缓存 → 根目录。
  private openAddBookmarkDialog(): void {
    const tab = this.tabStore.current()
    const isHome = tab.isHomePage()
    const url = isHome ? 'https://' : tab.url
    const title = isHome ? '' : (tab.title !== '' ? tab.title : hostOf(tab.url))
    const db = BrowserDb.getInstance()
    db.findBookmarkByUrl(url).then((rec: BookmarkRec | null) => {
      this.abEditing = rec !== null
      this.abBookmarkId = rec !== null ? rec.id : -1
      this.addBookmarkTitle = rec !== null ? rec.title : title
      this.addBookmarkUrl = rec !== null ? rec.url : url
      this.abAddHomeFavChecked = this.homeFavUrls.indexOf(url) >= 0
      if (rec !== null) {
        return Promise.resolve(rec.folderId)
      }
      return this.readAbCachedFolderId()
    }).then((folderId: number) => {
      return db.listAllBookmarkFolders().then((folders: BookmarkFolderRec[]) => {
        this.abFolders = folders
        this.abFolderId = folderId
        this.abFolderName = this.abResolveFolderName(folderId)
        this.abCollapsed = {}
        this.abExpandAncestors(folderId)
        this.abPage = 0
        this.abShowSearch = false
        this.abFolderSearch = ''
        this.abShowNewFolder = false
        this.abNewFolderName = ''
        this.showAddBookmarkDialog = true
      })
    }).catch((error: BusinessError) => {
      console.error(`open add bookmark dialog failed: ${error.message}`)
    })
  }

  // 新增书签的文件夹缓存（新建成功后记住所选文件夹）
  private readAbCachedFolderId(): Promise<number> {
    const context = this.getUIContext().getHostContext()
    if (context === undefined) {
      return Promise.resolve(0)
    }
    return preferences.getPreferences(context, 'uia_settings').then((store: preferences.Preferences) => {
      return store.getSync('editbookmarkcache', 0) as number
    }).catch(() => {
      return 0
    })
  }

  private writeAbCachedFolderId(folderId: number): void {
    const context = this.getUIContext().getHostContext()
    if (context === undefined) {
      return
    }
    preferences.getPreferences(context, 'uia_settings').then((store: preferences.Preferences) => {
      store.putSync('editbookmarkcache', folderId)
      return store.flush()
    }).catch((error: BusinessError) => {
      console.error(`cache bookmark folder failed: ${error.message}`)
    })
  }

  // 文件夹名：根目录=根目录，其余按 id 在全量文件夹中查找
  private abResolveFolderName(folderId: number): string {
    if (folderId === 0) {
      const context = this.getUIContext().getHostContext()
      if (context !== undefined) {
        return context.resourceManager.getStringSync($r('app.string.root_folder').id)
      }
      return ''
    }
    for (const folder of this.abFolders) {
      if (folder.id === folderId) {
        return folder.title
      }
    }
    return ''
  }

  // ===== 文件夹树 =====

  private abChildFolders(parentId: number): BookmarkFolderRec[] {
    const result: BookmarkFolderRec[] = []
    for (const folder of this.abFolders) {
      if (folder.parentId === parentId) {
        result.push(folder)
      }
    }
    result.sort((a: BookmarkFolderRec, b: BookmarkFolderRec) => a.created - b.created)
    return result
  }

  private abIsCollapsed(id: number): boolean {
    return this.abCollapsed[`${id}`] === true
  }

  // 展开/折叠切换（切换折叠集成员）
  private abToggleCollapse(id: number): void {
    const next: Record<string, boolean> = {}
    for (const key of Object.keys(this.abCollapsed)) {
      next[key] = this.abCollapsed[key]
    }
    next[`${id}`] = !this.abIsCollapsed(id)
    this.abCollapsed = next
  }

  // 展开选中文件夹的祖先链
  private abExpandAncestors(folderId: number): void {
    const next: Record<string, boolean> = {}
    for (const key of Object.keys(this.abCollapsed)) {
      next[key] = this.abCollapsed[key]
    }
    let current = folderId
    let guard = 0
    while (current !== 0 && guard < 64) {
      guard++
      let parent: number = -1
      for (const folder of this.abFolders) {
        if (folder.id === current) {
          parent = folder.parentId
          break
        }
      }
      if (parent < 0) {
        break
      }
      next[`${parent}`] = false
      current = parent
    }
    this.abCollapsed = next
  }

  // 可见行：搜索态扁平过滤（c0.b），树态根目录 + 递归跳过折叠后代
  private abVisibleRows(): AbFolderRow[] {
    const rows: AbFolderRow[] = []
    const search = this.abFolderSearch.trim().toLowerCase()
    if (search !== '') {
      for (const folder of this.abFolders) {
        if (folder.title.toLowerCase().indexOf(search) >= 0) {
          rows.push(new AbFolderRow(folder.id, folder.title, 0,
            this.abChildFolders(folder.id).length > 0, false))
        }
      }
      return rows
    }
    rows.push(new AbFolderRow(0, '', 0, this.abChildFolders(0).length > 0, true))
    this.abAppendChildren(rows, 0, 1)
    return rows
  }

  private abAppendChildren(rows: AbFolderRow[], parentId: number, level: number): void {
    const children = this.abChildFolders(parentId)
    for (const folder of children) {
      const hasChildren = this.abChildFolders(folder.id).length > 0
      const expanded = !this.abIsCollapsed(folder.id)
      rows.push(new AbFolderRow(folder.id, folder.title, level, hasChildren, expanded))
      if (hasChildren && expanded) {
        this.abAppendChildren(rows, folder.id, level + 1)
      }
    }
  }

  // 选中文件夹 → 回表单页
  private abSelectFolder(row: AbFolderRow): void {
    this.abFolderId = row.id
    this.abFolderName = row.id === 0 ? this.abResolveFolderName(0) : row.title
    this.abPage = 0
  }

  // 返回（by）：收面板/搜索并回表单页
  private abBackFromFolderPage(): void {
    if (this.abShowSearch) {
      this.abShowSearch = false
      this.abFolderSearch = ''
      return
    }
    if (this.abShowNewFolder) {
      this.abShowNewFolder = false
      this.abNewFolderName = ''
      return
    }
    this.abPage = 0
  }

  // 新建文件夹（ej 面板 f_ 确定）：父级=当前选中文件夹，成功后选中新夹并回表单页
  private abCreateFolder(): void {
    const name = this.abNewFolderName.trim()
    if (name === '') {
      this.abShakeNewFolder()
      return
    }
    const db = BrowserDb.getInstance()
    db.addBookmarkFolder(name, this.abFolderId).then((rowId: number) => {
      return db.listAllBookmarkFolders().then((folders: BookmarkFolderRec[]) => {
        this.abFolders = folders
        this.abFolderId = rowId
        this.abFolderName = name
        this.abNewFolderName = ''
        this.abShowNewFolder = false
        this.abExpandAncestors(rowId)
        this.abPage = 0
      })
    }).catch((error: BusinessError) => {
      console.error(`create bookmark folder failed: ${error.message}`)
    })
  }

  // 空值抖动（输入框左右摇晃提示）
  private abShakeTitle(): void {
    this.abShakeField('title')
  }

  private abShakeUrl(): void {
    this.abShakeField('url')
  }

  private abShakeNewFolder(): void {
    this.abShakeField('folder')
  }

  private abShakeField(field: string): void {
    this.getUIContext().keyframeAnimateTo({ iterations: 1 }, [
      {
        duration: 100,
        curve: Curve.Linear,
        event: () => {
          this.applyAbShake(field, -8)
        }
      },
      {
        duration: 100,
        curve: Curve.Linear,
        event: () => {
          this.applyAbShake(field, 8)
        }
      },
      {
        duration: 100,
        curve: Curve.Linear,
        event: () => {
          this.applyAbShake(field, -8)
        }
      },
      {
        duration: 100,
        curve: Curve.Linear,
        event: () => {
          this.applyAbShake(field, 8)
        }
      },
      {
        duration: 100,
        curve: Curve.Linear,
        event: () => {
          this.applyAbShake(field, 0)
        }
      }
    ])
  }

  private applyAbShake(field: string, offset: number): void {
    if (field === 'title') {
      this.abTitleShakeX = offset
    } else if (field === 'url') {
      this.abUrlShakeX = offset
    } else {
      this.abNewFolderShakeX = offset
    }
  }

  // 保存：校验空值抖动 + 目标地址规范化（非网址转搜索，无协议头按后缀补 http/https）+
  // 勾选则加主页收藏 + 更新/插入 + toast「已添加书签」+ 关弹窗（菜单保持打开）
  private abSubmitBookmark(): void {
    const title = this.addBookmarkTitle.trim()
    const url = this.addBookmarkUrl.trim()
    if (title === '') {
      this.abShakeTitle()
      return
    }
    if (url === '') {
      this.abShakeUrl()
      return
    }
    const normalizedUrl = resolveScanTarget(url, this.settings.engineKey, this.settings.activeEngineTemplate())
    const db = BrowserDb.getInstance()
    const persist: Promise<void> = this.abEditing
      ? db.updateBookmarkWithFolder(this.abBookmarkId, title, normalizedUrl, this.abFolderId)
      : db.addBookmark(title, normalizedUrl, this.abFolderId).then((_id: number) => {
        this.writeAbCachedFolderId(this.abFolderId)
      })
    const homeFavNeeded = this.abAddHomeFavChecked && this.homeFavUrls.indexOf(normalizedUrl) < 0
    const homeFavAdd: Promise<void> = homeFavNeeded
      ? db.listHomeFavs().then((items: HomeFavRec[]) => {
        return db.addHomeFav(title, normalizedUrl, '', items.length)
      }).then((_id: number) => {
        notifyHomeFavsChanged()
      })
      : Promise.resolve()
    Promise.all([persist, homeFavAdd]).then(() => {
      const bookmarkUrls: string[] = []
      for (const item of this.bookmarkUrls) {
        bookmarkUrls.push(item)
      }
      if (bookmarkUrls.indexOf(normalizedUrl) < 0) {
        bookmarkUrls.push(normalizedUrl)
      }
      this.bookmarkUrls = bookmarkUrls
      if (homeFavNeeded) {
        const homeFavUrls: string[] = []
        for (const item of this.homeFavUrls) {
          homeFavUrls.push(item)
        }
        homeFavUrls.push(normalizedUrl)
        this.homeFavUrls = homeFavUrls
      }
      this.showAddBookmarkDialog = false
      showViaToast(this.getUIContext(), $r('app.string.bookmark_added'), $r('app.media.uia_menu_bookmarks'))
    }).catch((error: BusinessError) => {
      console.error(`save bookmark failed: ${error.message}`)
    })
  }

  // 删除（仅编辑态）：删除书签 + toast「已删除」
  private abDeleteBookmark(): void {
    if (!this.abEditing) {
      return
    }
    const title = this.addBookmarkTitle.trim()
    const url = this.addBookmarkUrl
    const db = BrowserDb.getInstance()
    db.deleteBookmark(this.abBookmarkId).then(() => {
      const bookmarkUrls: string[] = []
      for (const item of this.bookmarkUrls) {
        if (item !== url) {
          bookmarkUrls.push(item)
        }
      }
      this.bookmarkUrls = bookmarkUrls
      this.showAddBookmarkDialog = false
      const context = this.getUIContext().getHostContext()
      if (context !== undefined) {
        const template = context.resourceManager.getStringSync($r('app.string.bookmark_deleted').id)
        showViaToast(this.getUIContext(), template.replace('%s', title), $r('app.media.uia_ic_trash'))
      }
    }).catch((error: BusinessError) => {
      console.error(`delete bookmark failed: ${error.message}`)
    })
  }

  private printPage(): void {
    const tab = this.tabStore.current()
    if (tab.isHomePage()) {
      this.homePageGuard()
      return
    }
    try {
      const adapter = tab.controller.createWebPrintDocumentAdapter(`${hostOf(tab.url)}.pdf`)
      const context = this.getUIContext().getHostContext() as common.UIAbilityContext
      print.print('uia_print_job', adapter, null, context)
      this.onClose()
    } catch (error) {
      console.error('launch print failed')
    }
  }

  // 选中浏览器标识：与 UaPage 一致仅持久化 uaKey 并刷新页面
  private applyUaChoice(key: string): void {
    const name = this.uaNameForKey(key, this.settings.customUa)
    this.settings.setUaKey(key)
    this.showUaDialog = false
    try {
      this.tabStore.current().controller.refresh()
    } catch (error) {
      console.error('refresh after ua change failed')
    }
    showViaToast(this.getUIContext(), `已设置 浏览器标识 为 ${name !== null ? name : '默认'}`,
      $r('app.media.uia_menu_ua'))
    this.onClose()
  }

  private refreshCurrent(): void {
    if (this.tabStore.current().isHomePage()) {
      this.homePageGuard()
      return
    }
    try {
      this.tabStore.current().controller.refresh()
      this.onClose()
    } catch (error) {
      console.error('refresh failed')
    }
  }

  // 资源嗅探：媒体白名单页（v.qq/youku/iqiyi/mgtv/bilibili/ximalaya/film.qq）
  // 直接 toast「该网站不支持资源嗅探」；否则空结果提示（页面无资源时的 Snackbar 同文案）
  private sniffResources(): void {
    const tab = this.tabStore.current()
    if (tab.isHomePage()) {
      this.homePageGuard()
      return
    }
    if (skipsMediaDetection(hostOf(tab.url))) {
      this.onClose()
      showViaToastOptions(this.getUIContext(), { message: $r('app.string.res_sniffer_unsupported')})
      return
    }
    const urls: string[] = []
    // 遍历该标签全部日志取 media 类条目（不截 64，64 只是 log.html 的展示上限）
    for (let i = tab.networkLogs.length - 1; i >= 0; i--) {
      const entry = tab.networkLogs[i]
      if (entry.media) {
        urls.push(entry.url)
      }
    }
    this.onClose()
    if (urls.length > 0) {
      this.onOpenMedia(urls)
      return
    }
    showViaToastOptions(this.getUIContext(), { message: $r('app.string.res_sniffer_empty')})
  }

  // 切换全局 requestdesktopsite、保存并刷新当前页；首页也可切换
  private togglePcMode(): void {
    const next = this.settings.desktopAllSites !== 1
    this.settings.setDesktopAllSites(next ? 1 : 0)
    showViaToast(this.getUIContext(),
      `${this.getUIContext().getHostContext()!.resourceManager.getStringSync($r('app.string.pc_mode').id)} ${next ? '已开启' : '已关闭'}`,
      next ? $r('app.media.uia_menu_pc_mode') : $r('app.media.uia_menu_mobile_mode'))
    try {
      const tab = this.tabStore.current()
      if (!tab.isHomePage()) {
        tab.controller.refresh()
      }
    } catch (error) {
      console.error('refresh after pc mode toggle failed')
    }
    this.onClose()
  }

  private hidden(id: string): boolean {
    return this.settings.menuHidden.indexOf(id) >= 0
  }

  private homePageGuard(): void {
    this.onClose()
    showViaToastOptions(this.getUIContext(), { message: $r('app.string.no_page_open')})
  }

  // 进入隐身；退出时按导航历史、主页状态和媒体嗅探结果确认是否处理标签。
  private openIncognito(): void {
    this.onClose()
    if (!this.tabStore.sessionIncognito) {
      this.tabStore.setSessionIncognito(true)
      showViaToast(this.getUIContext(), $r('app.string.entered_incognito'), $r('app.media.uia_menu_incognito'))
      // 进入隐身前标签栈回弹
      emitter.emit({ eventId: TAB_BOUNCE_EVENT_ID })
      return
    }
    const current = this.tabStore.current()
    const currentUrl = current.url
    const customHomeUrl = this.settings.homepageMode === 1 ? this.settings.homeUrl : ''
    const isOriginalHomePage = currentUrl === '' ||
      (customHomeUrl !== '' &&
        (currentUrl === customHomeUrl || currentUrl === `${customHomeUrl}/`))
    const needAsk = this.tabStore.tabs.length > 1 || this.tabStore.canGoBack(current) || !isOriginalHomePage ||
      this.tabStore.canGoForward(current) || current.sniffedMedia.length > 0
    if (needAsk) {
      showViaConfirm(this.getUIContext(), {
        title: $r('app.string.close_all_tabs_title'),
        message: $r('app.string.exit_incognito_confirm_msg'),
        primaryButton: {
          value: $r('app.string.close_btn'),
          action: () => {
            this.exitIncognito(true)
          }
        },
        secondaryButton: {
          value: $r('app.string.keep_tabs'),
          action: () => {
            this.exitIncognito(false)
          }
        },
        cancel: () => {
        }
      })
      return
    }
    this.exitIncognito(false)
  }

  // close=关闭全部隐身标签后退出；否则保留标签仅退出会话；toast「退出隐身浏览」
  private exitIncognito(close: boolean): void {
    this.tabStore.exitIncognitoSession(close)
    showViaToast(this.getUIContext(), $r('app.string.exit_incognito'), $r('app.media.uia_menu_exit_incognito'))
  }

  private exitApp(): void {
    this.tabStore.snapshot(this.settings)
    this.settings.persistAdBlockTotal()
    const context = this.getUIContext().getHostContext() as common.UIAbilityContext
    context.terminateSelf()
  }

  // 夜间模式：点击切换，进入跟随态时 toast「跟随系统暗模式已启用」
  private toggleNightMode(): void {
    this.onClose()
    const target = !this.settings.isNightActive()
    const follow = this.settings.toggleNightMode()
    if (follow) {
      showViaToast(this.getUIContext(), $r('app.string.night_follow_toast'),
        target ? $r('app.media.uia_menu_night_mode') : $r('app.media.uia_menu_day'))
    }
  }

  // 广告拦截：点击切换开关 + 刷新当前页 + toast
  private toggleAdBlock(): void {
    this.onClose()
    const next = !this.settings.adBlockOn
    this.settings.setAdBlockOn(next)
    try {
      this.tabStore.current().controller.refresh()
    } catch (error) {
      console.error('refresh after adblock toggle failed')
    }
    const context = this.getUIContext().getHostContext()
    if (context !== undefined) {
      const template = context.resourceManager.getStringSync(
        (next ? $r('app.string.status_enabled') : $r('app.string.status_disabled')).id)
      const label = context.resourceManager.getStringSync($r('app.string.ad_block').id)
      showViaToast(this.getUIContext(), template.replace('%s', label),
        next ? $r('app.media.uia_menu_adblock') : $r('app.media.uia_menu_disable_adblock'))
    }
  }

  // 查看源码。URL 为空 → toast「仅支持 http/https 开头的网址」；
  // 否则 outerHTML 快照落盘，新标签插入当前标签之后并选中。
  private viewSource(): void {
    const tab = this.tabStore.current()
    const context = this.getUIContext().getHostContext() as common.UIAbilityContext
    if (context === undefined) {
      return
    }
    const opened: boolean = ViewSource.open(context, tab, this.tabStore)
    if (!opened) {
      showViaToastOptions(this.getUIContext(), {
        message: $r('app.string.view_source_http_only')})
      return
    }
    this.onClose()
  }

  // 全屏：切换沉浸（隐藏状态栏），toast「全屏 已开启/已关闭」
  private toggleFullScreen(): void {
    const next = !this.settings.fullScreen
    this.settings.setFullScreen(next)
    const win = AppStorage.get<window.Window>('mainWindow')
    if (win !== undefined) {
      applyStatusBarVisible(win, !next)
      setTimeout(() => {
        UiInsets.getInstance().refresh(win)
      }, 200)
    }
    showViaToast(this.getUIContext(),
      next ? $r('app.string.fullscreen_toast_on') : $r('app.string.fullscreen_toast_off'),
      next ? $r('app.media.uia_menu_fullscreen') : $r('app.media.uia_menu_exit_fullscreen'))
    this.onClose()
  }

  // 选中项写位（0 有图 / 1 无图 / 2 仅 Wi-Fi）→ 持久化 → 工具栏刷新 → toast 所选项文案。
  // 不重载当前页（仅应用 WebView 设置，无 reload）
  private applyImageMode(index: number): void {
    this.settings.setWifiOnlyImages(index === 2)
    this.settings.setNoImage(index === 1)
    this.showImageModeDialog = false
    const labels: Resource[] = [
      $r('app.string.image_mode'),
      $r('app.string.image_mode_block'),
      $r('app.string.image_mode_wifi')
    ]
    showViaToast(this.getUIContext(), labels[index], $r('app.media.uia_menu_image_mode'))
    this.onClose()
  }

  // 标记广告：非 http(s) 提示（dc），随后注入选择器
  private markAd(): void {
    const tab = this.tabStore.current()
    if (skipsAdBlocking(hostOf(tab.url))) {
      showViaToastOptions(this.getUIContext(), { message: $r('app.string.site_not_supported') })
      return
    }
    if (tab.isHomePage()) {
      this.homePageGuard()
      return
    }
    if (!tab.url.startsWith('http')) {
      showViaToastOptions(this.getUIContext(), {
        message: $r('app.string.mark_ad_http_only')})
      return
    }
    try {
      tab.controller.runJavaScript(MARK_AD_INJECT_JS)
      this.onClose()
    } catch (error) {
      console.error('inject mark ad failed')
    }
  }

  private openReportDialog(): void {
    const tab = this.tabStore.current()
    if (tab.isHomePage()) {
      this.homePageGuard()
      return
    }
    this.reportFlag1 = false
    this.reportFlag2 = false
    this.reportFlag3 = false
    this.reportRemarks = ''
    this.showReportDialog = true
  }

  // POST {url, reason(位1/2/4), title?, note?, locale}
  private submitReport(): void {
    const tab = this.tabStore.current()
    if (tab.url === '') {
      return
    }
    let reason = 0
    if (this.reportFlag1) {
      reason = reason | 1
    }
    if (this.reportFlag2) {
      reason = reason | 2
    }
    if (this.reportFlag3) {
      reason = reason | 4
    }
    const note = this.reportRemarks.trim()
    if (reason === 0 && note === '') {
      return
    }
    const body: Record<string, Object> = {
      'url': tab.url,
      'reason': reason,
      'locale': i18n.System.getSystemLanguage()
    }
    if (tab.title !== '') {
      body['title'] = tab.title
    }
    if (note !== '') {
      body['note'] = note
    }
    const client = http.createHttp()
    client.request(REPORT_ENDPOINT, {
      method: http.RequestMethod.POST,
      header: {
        'Authorization': REPORT_TOKEN,
        'Content-Type': 'application/json; charset=UTF-8'
      },
      extraData: JSON.stringify(body)
    }).then(() => {
      client.destroy()
      this.showReportDialog = false
      showViaToast(this.getUIContext(), $r('app.string.report_success'))
      this.onClose()
    }).catch((error: BusinessError) => {
      client.destroy()
      console.error(`report failed: ${error.code}`)
    })
  }

  // 其它应用打开：隐式 Want，失败 toast p5
  private openWith(): void {
    const tab = this.tabStore.current()
    if (tab.isHomePage()) {
      this.homePageGuard()
      return
    }
    const context = this.getUIContext().getHostContext() as common.UIAbilityContext
    const want: Want = {
      action: 'ohos.want.action.viewData',
      uri: tab.url,
      type: 'text/html'
    }
    context.startAbility(want).then(() => {
      this.onClose()
    }).catch((error: BusinessError) => {
      console.error(`open with failed: ${error.code}`)
      showViaToastOptions(this.getUIContext(), {
        message: $r('app.string.open_with_failed')})
    })
  }

  private toggleGameMode(): void {
    const next = !this.settings.gameMode
    this.settings.setGameMode(next)
    showViaToast(this.getUIContext(),
      next ? $r('app.string.game_mode_toast_on') : $r('app.string.game_mode_toast_off'),
      $r('app.media.uia_menu_game_mode'))
    this.onClose()
  }

  // 朗读网页：交由主页处理（抽取正文 → 朗读管线）
  private readAloud(): void {
    this.onReadAloud()
    this.onClose()
  }

  private applyOrientationChoice(index: number): void {
    this.settings.setOrientation(index + 1)
    const context = this.getUIContext().getHostContext()
    if (context !== undefined) {
      applyOrientationSetting(context)
    }
    this.showOrientationDialog = false
    const labels: Resource[] = [
      $r('app.string.orientation_system'),
      $r('app.string.orientation_auto'),
      $r('app.string.orientation_portrait'),
      $r('app.string.orientation_landscape')
    ]
    const resourceContext = this.getUIContext().getHostContext()
    if (resourceContext !== undefined) {
      const template = resourceContext.resourceManager.getStringSync($r('app.string.orientation_toast').id)
      const label = resourceContext.resourceManager.getStringSync(labels[index].id)
      showViaToast(this.getUIContext(), template.replace('%s', label),
        $r('app.media.uia_menu_screen_orientation'))
    }
    this.onClose()
  }

  // 添加主页收藏入口：内部页 → 空标题 + 空地址，
  // 普通页 → url + 页面标题；一律弹窗，不拦截、不关菜单
  private openAddHomeFavDialog(): void {
    const tab = this.tabStore.current()
    if (tab.isHomePage()) {
      this.addHomeFavTitle = ''
      this.addHomeFavUrl = 'https://'
    } else {
      this.addHomeFavTitle = tab.title
      this.addHomeFavUrl = tab.url
    }
    this.showAddHomeFavDialog = true
  }

  private submitAddHomeFav(): void {
    const title = this.addHomeFavTitle.trim()
    const url = this.addHomeFavUrl.trim()
    if (title === '' || url === '') {
      return
    }
    const db = BrowserDb.getInstance()
    db.listHomeFavs().then((items) => {
      // 主页收藏为独立表（与书签分开）；目标地址与其他入库口同源规范化
      const target = resolveScanTarget(url, this.settings.engineKey, this.settings.activeEngineTemplate())
      db.addHomeFav(title, target, '', items.length).then(() => {
        notifyHomeFavsChanged()
        this.showAddHomeFavDialog = false
        this.onClose()
        showViaToastOptions(this.getUIContext(), { message: $r('app.string.home_fav_added')})
      })
    }).catch((error: BusinessError) => {
      console.error(`add home fav failed: ${error.message}`)
    })
  }
}
