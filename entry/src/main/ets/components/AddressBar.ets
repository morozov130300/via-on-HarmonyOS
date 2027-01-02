import { ImmersiveLight } from '../common/ImmersiveLight'
import { TabItem } from '../common/Types'
import { pasteboard, emitter } from '@kit.BasicServicesKit'
import { AppSettings } from '../common/Settings'
import { TabStore } from '../common/TabStore'
import { UiaIcon } from './UiaIcon'
import { hostOf, SearchEngineDef, getBuiltinEngines, extractUrlsFromText } from '../common/SearchEngines'
import { i18n } from '@kit.LocalizationKit'
import { BusinessError } from '@kit.BasicServicesKit'
import { computeDialogWidthVp } from './UiaDialogCard'
import { BEZIER_0202_CURVE, dialogTransition } from '../common/Transitions'
import { SearchEngineDialog } from './SearchEngineDialog'
import { ViaListDialog } from './ViaListDialog'
import { cookieSiteHost } from '../common/WebCookie'
import lazy { showSiteCookies } from './SiteCookiesDialog'
import lazy { CrxStore } from '../crx/CrxStore'
import lazy { CrxExtension } from '../crx/CrxExtension'
import lazy { CrxSiteMenu, CrxIcon } from '../crx/CrxHost'
import { chromeForeground } from '../common/ChromeColors'
import { BROWSER_BAR_HEIGHT_VP } from '../common/ChromeMetrics'
import { READER_THEME_COLORS, readerThemeHex } from '../common/Reader'

// 两侧按钮各留 13vp 内边距。
const ICON_SIZE: number = 22
// 按钮左右 margin 13vp
const ICON_MARGIN: number = 13
// 图标视图宽 48vp
const ICON_SLOT: number = 48

// 抽 URL 逻辑已移入 SearchEngines.extractUrlsFromText，
// 供「粘贴并前往」与「系统分享文本」两个入口共用同一实现。

// 标题长按菜单项（复制/粘贴/粘贴并前往）
class TitleMenuItem {
  label: ResourceStr = ''
  action: () => void = () => {}

  constructor(label: ResourceStr, action: () => void) {
    this.label = label
    this.action = action
  }
}

// 左图标长按搜索引擎对话框条目（引擎表 + 搜索引擎单选）
class EngineItem {
  key: string = ''
  name: string = ''
  template: string = ''
  id: number = 0

  constructor(key: string, name: string, template: string, id: number) {
    this.key = key
    this.name = name
    this.template = template
    this.id = id
  }

  toSearchEngineDef(): SearchEngineDef {
    return new SearchEngineDef(this.key, this.name, this.template, this.id)
  }
}

@ComponentV2
export struct AddressBar {
  @Param @Require tab: TabItem
  // 布局 0/1/2 透明底，布局 3 圆角胶囊底
  @Param style: string = 'plain'
  @Event onAddressTap: () => void = () => {}
  @Event onOpenMedia: (urls: string[]) => void = (urls: string[]) => {
  }
  @Event onSiteInfo: () => void = () => {}
  @Event onScan: () => void = () => {}
  // 阅读图标显示期点击左图标 → 进阅读
  @Event onReader: () => void = () => {}
  @Event onReaderCss: () => void = () => {}
  // 点击地址栏左图标前，若当前有面板/内部页面栈非空，
  // 先弹栈关面板并**拦截**本次点击，不再执行网站信息/阅读模式。
  // 返回 true = 已消费（已关面板），调用方不再继续。
  // 由 Index 注入（Index 侧持有菜单/搜索/标签面板状态）；未注入时恒 false（行为回落旧逻辑）。
  @Event onTryClosePanels: () => boolean = (): boolean => false
  @Local settings: AppSettings = AppSettings.getInstance()
  private tabStore: TabStore = TabStore.getInstance()
  @Local showTitleMenu: boolean = false
  @Local showSiteMenu: boolean = false
  @Local crxStore: CrxStore = CrxStore.getInstance()
  @Local pinnedSession: string = ''
  @Local showExtensions: boolean = false
  @Local siteMenuUrl: string = ''
  @Local showReaderTools: boolean = false
  // 左图标长按：单选弹窗（一次一个）
  private engineDialogId: number = -1
  @Local pulseScale: number = 1
  // 阅读图标 3s 显示窗口（postDelayed 3000 后复位）
  @Local readerHint: boolean = false
  private readerHintTimer: number = -1
  private pulseEventId: number = 30001
  private onPulse: (event: emitter.EventData) => void = (event: emitter.EventData): void => {
    if (event.data?.['tabId'] === this.tab.pageId && !this.tab.readerActive) {
      this.playReaderPulse()
    }
  }

  aboutToAppear(): void {
    emitter.on({ eventId: this.pulseEventId }, this.onPulse)
  }

  aboutToDisappear(): void {
    emitter.off(this.pulseEventId, this.onPulse)
    this.resetSiteMenu()
  }

  @Monitor('tab', 'tab.url', 'tab.incognito', 'tab.readerDocumentVersion', 'tab.readerActive')
  resetSiteMenu(): void {
    if (this.readerHintTimer >= 0) {
      clearTimeout(this.readerHintTimer)
      this.readerHintTimer = -1
    }
    this.readerHint = false
    this.showSiteMenu = false
    this.showExtensions = false
    this.pulseScale = 1
  }

  // 左图标脉冲：
  //   1.0 → 1.15 → 1.0；PathInterpolator(0.2,0.2,0.8,0.8)；时长 1200ms；作用属性 = 左图标 scaleX/scaleY；
  //   动画取消时把 scale 复位为 1.0。
  // 单条 1200ms 三关键帧动画（关键帧 0 / 0.5 / 1），鸿蒙用 keyframeAnimateTo 一条时间轴承载
  // 两段 600ms，替代原分段 animateTo + setTimeout 拼接（后者相位与曲线都会断）。
  private playReaderPulse(): void {
    const frames: KeyframeState[] = [
      {
        duration: 600,
        curve: BEZIER_0202_CURVE,
        event: (): void => {
          this.pulseScale = 1.15
        }
      },
      {
        duration: 600,
        curve: BEZIER_0202_CURVE,
        event: (): void => {
          this.pulseScale = 1
        }
      }
    ]
    this.getUIContext().keyframeAnimateTo({ delay: 0, iterations: 1 }, frames)
    if (this.readerHintTimer >= 0) {
      clearTimeout(this.readerHintTimer)
    }
    this.readerHint = true
    this.readerHintTimer = setTimeout(() => {
      this.readerHint = false
      this.readerHintTimer = -1
    }, 3000)
  }

  // 标题字号基数 16sp 跟随「字体大小」设置
  private titleFontSize(): string {
    return `${16 * this.settings.textZoom / 100}fp`
  }

  // mode 1 网址仅截断 8192；网络 URL 去 scheme 且仅当尾字符为 '/' 去掉尾斜杠
  private formattedUrl(): string {
    let str = this.tab.url.length > 8192 ? this.tab.url.substring(0, 8192) : this.tab.url
    if (str.startsWith('http://') || str.startsWith('https://')) {
      const schemeIndex = str.indexOf('://')
      str = str.substring(schemeIndex + 3)
      if (str.length > 0 && str.charAt(str.length - 1) === '/') {
        str = str.substring(0, str.length - 1)
      }
    }
    return str
  }

  private titleText(): ResourceStr {
    // 主页时无条件显示页面标题「主页」，不受地址栏内容设置影响；
    // 空白页主页（homepageMode=2）标题为「空白页」。
    if (this.tab.isHomePage()) {
      if (this.settings.homepageMode === 2) {
        return $r('app.string.orig_g')
      }
      return $r('app.string.home_page')
    }
    const mode = this.settings.addressBarContent
    if (mode === 1) {
      // mode 1：显示格式化网址
      return this.formattedUrl()
    }
    if (mode === 2) {
      // mode 2：显示域名（不做 scheme 剥离）
      return hostOf(this.tab.url)
    }
    if (this.tab.title !== '') {
      return this.tab.title
    }
    // 标题为空回退「无标题」
    return $r('app.string.no_title')
  }

  // 隐身+https 用隐身锁，https 用锁，非 https 显示网站信息图标
  private siteIcon(): Resource {
    if (this.tab.incognito && this.tab.url.startsWith('https://')) {
      return $r('app.media.uia_skin_ic_incognito_mode')
    }
    if (this.tab.url.startsWith('https://')) {
      return $r('app.media.uia_skin_ic_lock')
    }
    return $r('app.media.uia_skin_ic_search')
  }

  // 阅读提示期左图标换成阅读图标，无障碍描述「打开阅读模式」
  private leftIcon(): Resource {
    if (this.readerHint) {
      return $r('app.media.uia_skin_ic_reader')
    }
    return this.siteIcon()
  }

  // 左图标对应的皮肤文件名：阅读提示 / 隐身安全 / 安全 / 普通站点
  private leftIconName(): string {
    if (this.readerHint) {
      return 'ic_reader'
    }
    if (this.tab.incognito && this.tab.url.startsWith('https://')) {
      return 'ic_incognito_mode'
    }
    if (this.tab.url.startsWith('https://')) {
      return 'ic_lock'
    }
    return 'ic_search'
  }

  // 加载中→停止，主页→扫码，其余→刷新
  private actionIcon(): Resource {
    if (this.tab.loading) {
      return $r('app.media.uia_skin_ic_close')
    }
    if (this.tab.isHomePage()) {
      return $r('app.media.uia_skin_ic_scan')
    }
    return $r('app.media.uia_skin_ic_reload')
  }

  // 右图标对应的皮肤文件名：加载中 / 主页扫码 / 刷新
  private actionIconName(): string {
    if (this.tab.loading) {
      return 'ic_close'
    }
    if (this.tab.isHomePage()) {
      return 'ic_scan'
    }
    return 'ic_reload'
  }

  private onAction(): void {
    if (this.tab.loading) {
      try {
        this.tab.controller.stop()
      } catch (error) {
        console.error('stop loading failed')
      }
      return
    }
    if (this.tab.isHomePage()) {
      this.onScan()
      return
    }
    try {
      this.tab.controller.refresh()
    } catch (error) {
      console.error('refresh failed')
    }
  }

  // 布局 0 透明；1/2/3 用分层底色
  // 夜间 0x22FFFFFF / 浅色 0x10000000，圆角 18vp
  private pillBackground(): ResourceColor {
    if (this.style === 'plain') {
      return Color.Transparent
    }
    if (this.settings.isNightActive()) {
      return '#22FFFFFF'
    }
    return '#10000000'
  }

  // 非 0 布局四边内缩 4vp → 视觉高 48-8=40vp
  private barHeight(): number {
    return this.style === 'plain' ? BROWSER_BAR_HEIGHT_VP : BROWSER_BAR_HEIGHT_VP - 8
  }

  // 布局 3 额外 padding 左右 16vp（背景与其同心）；1/2 仅 4vp 内缩
  private barMargin(): Margin {
    if (this.style === 'pill') {
      return { left: 16, right: 16, top: 4, bottom: 4 }
    }
    if (this.style === 'card') {
      return { left: 4, right: 4, top: 4, bottom: 4 }
    }
    return { left: 0, right: 0, top: 0, bottom: 0 }
  }

  // 顶栏地址栏图标/标题与底栏共用一次着色计算（亮度自适应）。
  // @Computed 保证同一次 build 中多图标取值一致（对齐底栏 toolbarAccent 的做法）。
  @Computed
  get chromeIcon(): ResourceColor {
    return chromeForeground(this.tab, this.settings, true)
  }

  @Computed
  get chromeText(): ResourceColor {
    return chromeForeground(this.tab, this.settings, false)
  }

  // 左图标长按对话框条目（引擎名数组，含自定义引擎）
  private engineItems(): EngineItem[] {
    let lang = 'zh'
    try {
      lang = i18n.System.getSystemLanguage()
    } catch (error) {
      lang = 'zh'
    }
    const isZh = lang.startsWith('zh')
    const isRu = lang.startsWith('ru')
    const items: EngineItem[] = []
    const builtins = getBuiltinEngines(isZh, isRu)
    for (const engine of builtins) {
      items.push(new EngineItem(engine.key, engine.name, engine.template, engine.id))
    }
    for (let i = 0; i < this.settings.customEngines.length; i++) {
      const rec = this.settings.customEngines[i]
      items.push(new EngineItem(`custom:${rec.id}`, rec.name, rec.template, rec.id))
    }
    return items
  }

  // 标题长按菜单：首项「复制」（仅 URL 非内部页）
  // /「粘贴」/「粘贴并前往」（→ 剪贴板多 URL 流程）
  private titleMenuItems(): TitleMenuItem[] {
    const items: TitleMenuItem[] = []
    if (this.tab.url !== '' && !this.tab.isHomePage()) {
      items.push(new TitleMenuItem($r('app.string.copy'), (): void => {
        const data = pasteboard.createData(pasteboard.MIMETYPE_TEXT_PLAIN, this.tab.url)
        pasteboard.getSystemPasteboard().setData(data).then(() => {
          // 复制后弹「已复制链接」
          this.getUIContext().getPromptAction().showToast({ message: $r('app.string.copied_link') })
        }).catch(() => {})
      }))
    }
    // 把剪贴板文本放入地址输入框
    items.push(new TitleMenuItem($r('app.string.paste'), (): void => {
      pasteboard.getSystemPasteboard().getData().then((data: pasteboard.PasteData) => {
        const text = data.getPrimaryText().trim()
        if (text !== '') {
          AppStorage.setOrCreate('uia_paste_url', text)
          this.onAddressTap()
        }
      }).catch(() => {})
    }))
    // 粘贴并前往：剪贴板含多个 URL 时弹选择弹窗
    items.push(new TitleMenuItem($r('app.string.paste_and_go'), (): void => {
      this.pasteAndGo()
    }))
    return items
  }

  // 剪贴板文本提取 URL；
  // 多个 URL → 弹选择弹窗（标题「提示」/正文=剪贴板文本/逐条列出），
  // 点击一条 = 新标签打开、末项「打开全部」= 逐个新标签打开
  // （最后一个前台）；单个/无 URL → 当前往
  private pasteAndGo(): void {
    pasteboard.getSystemPasteboard().getData().then((data: pasteboard.PasteData) => {
      const text = data.getPrimaryText().trim()
      if (text === '') {
        return
      }
      const urls = extractUrlsFromText(text)
      if (urls.length > 1) {
        this.showMultiUrlDialog(text, urls)
        return
      }
      this.tabStore.navigate(urls.length === 1 ? urls[0] : text)
    }).catch(() => {})
  }

  // 多 URL 弹窗：卡片（标题「提示」/正文=剪贴板文本/逐条列表/
  // 确定钮「打开全部」）；点单条不关弹窗（后台打开继续挑）
  @Local multiUrlMessage: string = ''
  @Local multiUrlItems: string[] = []
  private multiUrlDialogId: number = -1

  private showMultiUrlDialog(text: string, urls: string[]): void {
    this.multiUrlMessage = text
    this.multiUrlItems = urls
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.MultiUrlDialog()
      },
      isModal: true,
      backgroundColor: ImmersiveLight.hostColor,
      systemMaterial: ImmersiveLight.current?.dialog,
      autoCancel: true,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.multiUrlDialogId = dialogId
    }).catch((error: BusinessError) => {
      console.error(`open multi url dialog failed: ${error.message}`)
    })
  }

  private closeMultiUrlDialog(): void {
    if (this.multiUrlDialogId < 0) {
      return
    }
    this.getUIContext().getPromptAction().closeCustomDialog(this.multiUrlDialogId)
    this.multiUrlDialogId = -1
  }

  @Builder
  MultiUrlDialog() {
    ViaListDialog({
      title: '提示',
      message: this.multiUrlMessage,
      items: this.multiUrlItems,
      actionLabel: $r('app.string.orig_oy'),
      onSelect: (index: number): void => {
        // 多 URL 弹窗点单条 → 后台打开该标签，
        // 让用户继续在弹窗里挑下一个。
        if (index >= 0 && index < this.multiUrlItems.length) {
          this.tabStore.newTabAt(this.multiUrlItems[index], true)
        }
      },
      onAction: (): void => {
        // 确定钮「打开全部」：逐个新标签打开，最后一个前台
        for (let i = 0; i < this.multiUrlItems.length; i++) {
          this.tabStore.newTabAt(this.multiUrlItems[i], i < this.multiUrlItems.length - 1)
        }
        this.closeMultiUrlDialog()
      }
    })
  }

  // 左图标长按 → 搜索引擎单选弹窗
  private openEngineDialog(): void {
    this.getUIContext().getPromptAction().openCustomDialog({
      width: computeDialogWidthVp(),
      builder: (): void => {
        this.EngineDialog()
      },
      isModal: true,
      backgroundColor: ImmersiveLight.hostColor,
      systemMaterial: ImmersiveLight.current?.dialog,
      autoCancel: true,
      alignment: DialogAlignment.Center,
      maskColor: 'rgba(0,0,0,0.4)'
    }).then((dialogId: number) => {
      this.engineDialogId = dialogId
    }).catch((error: BusinessError) => {
      console.error(`open engine dialog failed: ${error.message}`)
    })
  }

  private closeEngineDialog(): void {
    if (this.engineDialogId < 0) {
      return
    }
    this.getUIContext().getPromptAction().closeCustomDialog(this.engineDialogId)
    this.engineDialogId = -1
  }

  // 页内 history 导航可只改变路径，读取时以当前文档而非上次加载事件为准。
  private currentSiteUrl(): string {
    if (this.tab.isClosed() || this.tab.isHomePage()) {
      return ''
    }
    try {
      return this.tab.controller.getUrl()
    } catch {
      return ''
    }
  }

  build() {
    Row() {
      Stack() {
        UiaIcon({ icon: this.leftIcon(), iconSize: ICON_SIZE, iconColor: this.chromeIcon,
          iconName: this.leftIconName() })
          .scale({ x: this.pulseScale, y: this.pulseScale })
          .accessibilityText(this.readerHint
            ? $r('app.string.open_reader_mode') : $r('app.string.site_info'))
      }
      .width(ICON_SLOT)
      .height('100%')
      .alignContent(Alignment.Center)
      .margin({ left: ICON_MARGIN })
      .onClick(() => {
        // 左图标点击：
        //   1) 面板/内部页栈非空则弹栈关闭并**拦截**点击
        //   2) 否则才走阅读提示期判定 → 网站信息 / 阅读模式
        if (this.onTryClosePanels()) {
          return
        }
        if (this.readerHint && !this.tab.readerActive && !this.settings.readerConfirm && !this.tab.isHomePage()) {
          this.onReader()
          return
        }
        this.siteMenuUrl = this.currentSiteUrl()
        if (this.tab.readerActive || cookieSiteHost(this.siteMenuUrl) !== '') {
          this.showReaderTools = this.tab.readerActive
          this.showSiteMenu = true
        } else {
          this.onSiteInfo()
        }
      })
      .bindPopup(this.showSiteMenu, {
        builder: this.SiteMenu(),
        placement: this.settings.appLayout >= 2 ? Placement.TopLeft : Placement.BottomLeft,
        popupColor: ImmersiveLight.hostColor,
        systemMaterial: ImmersiveLight.current?.menu,
        enableArrow: false,
        autoCancel: true,
        onStateChange: (event: PopupStateChangeParam): void => {
          if (!event.isVisible) {
            this.showSiteMenu = false
            this.pinnedSession = ''
            this.showExtensions = false
          }
        }
      })
      // 左图标长按 → 搜索引擎单选对话框（选中写 searchengine）
      .gesture(LongPressGesture({ repeat: false, duration: 400 }).onAction(() => {
        this.openEngineDialog()
      }))

      Text(this.titleText())
        .fontSize(this.titleFontSize())
        .fontColor(this.chromeText)
        .maxLines(1)
        // 不显示省略号，超出裁切
        .textOverflow({ overflow: TextOverflow.Clip })
        // 仅垂直居中，水平方向靠左
        .textAlign(TextAlign.Start)
        .layoutWeight(1)
        // 标题长按 → 复制/粘贴/粘贴并前往 横排 pill 弹窗
        // 动画：240ms，alpha 线性、translateY +10% 与 scale
        //   0.9→1 用 bounce，pivot 50%/100%。故转场必须用 dialogTransition()。
        .bindPopup(this.showTitleMenu, {
          builder: this.TitleMenu(),
          placement: Placement.Bottom,
          popupColor: ImmersiveLight.hostColor,
          systemMaterial: ImmersiveLight.current?.menu,
          enableArrow: false,
          autoCancel: true,
          transition: dialogTransition(),
          onStateChange: (e: PopupStateChangeParam) => {
            if (!e.isVisible) {
              this.showTitleMenu = false
            }
          }
        })
        // 标题长按 → 复制/粘贴/粘贴并前往
        .gesture(LongPressGesture({ repeat: false, duration: 400 }).onAction(() => {
          this.showTitleMenu = true
        }))

      if (this.settings.crxEnabled) {
        Scroll() {
          Row({ space: 6 }) {
            ForEach(this.crxStore.items.filter((ext: CrxExtension): boolean =>
              ext.enabled && ext.prefs.pinned && (!this.tab.incognito || ext.prefs.privateMode)),
              (ext: CrxExtension) => {
                CrxIcon({ extension: ext, iconSize: 24 })
                  .onClick((): void => {
                    this.crxStore.activate(ext, this.tab.pageId)
                    if (ext.popup) {
                      this.pinnedSession = ext.session
                      this.showExtensions = true
                      this.showSiteMenu = true
                    }
                  })
              }, (ext: CrxExtension): string => ext.session)
          }
        }.scrollable(ScrollDirection.Horizontal).scrollBar(BarState.Off).constraintSize({ maxWidth: '32%' })
      }
      // 资源嗅探图标位于标题与右图标之间；渐隐渐显：
      //   隐藏 → translationX 0→图标宽、alpha 1→0、150ms；
      //   显示 → translationX 图标宽→0、alpha 0→1、150ms；
      //   图标槽宽 48vp
      // 「自动展示嗅探按钮」开关只控图标自动出现；
      // 嗅探数据采集（tab.sniffedMedia）不受开关影响，菜单入口始终可用
      if (this.settings.autoSniffButton && this.tab.sniffedMedia.length > 0) {
        Stack() {
          UiaIcon({ icon: $r('app.media.uia_skin_ic_resource'), iconSize: ICON_SIZE, iconColor: this.chromeIcon,
            iconName: 'ic_resource' })
        }
        .width(ICON_SLOT)
        .height('100%')
        .alignContent(Alignment.Center)
        .accessibilityText($r('app.string.res_sniffer'))
        .transition(TransitionEffect.OPACITY.animation({ duration: 150, curve: BEZIER_0202_CURVE })
          .combine(TransitionEffect.translate({ x: ICON_SLOT })
            .animation({ duration: 150, curve: BEZIER_0202_CURVE })))
        .onClick(() => {
          // 点击 → 打开资源嗅探面板
          this.onOpenMedia(this.tab.sniffedMedia)
        })
      }

      Stack() {
        UiaIcon({ icon: this.actionIcon(), iconSize: ICON_SIZE, iconColor: this.chromeIcon,
          iconName: this.actionIconName() })
      }
      .width(ICON_SLOT)
      .height('100%')
      .alignContent(Alignment.Center)
      .margin({ right: ICON_MARGIN })
      .accessibilityText(this.tab.isHomePage() ? $r('app.string.scan_qr') : $r('app.string.refresh_page'))
      .onClick(() => {
        this.onAction()
      })
    }
    .width('100%')
    .height(this.barHeight())
    .backgroundColor(this.pillBackground())
    .borderRadius(this.style === 'plain' ? 0 : 18)
    .margin(this.barMargin())
    .onClick(() => {
      this.onAddressTap()
    })
  }

  @Builder
  private SiteMenu() {
    Column() {
      if (this.showExtensions && this.settings.crxEnabled) {
        CrxSiteMenu({ pageId: this.tab.pageId, privateMode: this.tab.incognito, initialSession: this.pinnedSession, onClose: (): void => { this.showSiteMenu = false } })
      } else {
        this.SiteInfoMenu()
      }
    }
    .backgroundColor(ImmersiveLight.innerColor($r('app.color.menu_bg')))
    .borderRadius(18)
    .clip(true)
  }

  @Builder
  private SiteInfoMenu() {
    Column({ space: 8 }) {
      Column({ space: 4 }) {
        Text(this.tab.title || $r('app.string.no_title'))
          .fontSize(16)
          .fontColor($r('app.color.fg'))
          .maxLines(2)
          .textOverflow({ overflow: TextOverflow.Ellipsis })
          .width('100%')
        Text(this.siteMenuUrl)
          .fontSize(14)
          .fontColor($r('app.color.fg_secondary'))
          .maxLines(2)
          .textOverflow({ overflow: TextOverflow.Ellipsis })
          .width('100%')
      }
      if (this.showReaderTools) {
        Row({ space: 8 }) {
          ForEach(READER_THEME_COLORS, (color: number, index: number) => {
            Button()
              .width(32)
              .height(32)
              .backgroundColor(readerThemeHex(color))
              .border({ width: 2, color: this.settings.readerTheme === index ?
                $r('app.color.accent') : $r('app.color.dialog_border') })
              .accessibilityText(readerThemeHex(color))
              .onClick(() => { this.settings.setReaderTheme(index) })
          }, (color: number): string => color.toString())
        }
        Row() {
          Text(`${this.settings.readerFontSize}px`)
            .fontColor($r('app.color.fg'))
          Slider({ value: this.settings.readerFontSize, min: 10, max: 30, step: 1 })
            .systemMaterial(ImmersiveLight.current?.regular)
            .layoutWeight(1)
            .accessibilityText($r('app.string.font_size'))
            .onChange((value: number, mode: SliderChangeMode): void => {
              const size = Math.round(value)
              if (mode === SliderChangeMode.End || mode === SliderChangeMode.Click) {
                this.settings.setReaderFontSize(size)
              } else {
                this.settings.readerFontSize = size
              }
            })
        }
        this.SiteMenuItem($r('app.string.custom_reader_css'), this.onReaderCss)
      } else {
        if (cookieSiteHost(this.siteMenuUrl) !== '') {
          this.SiteMenuItem($r('app.string.view_cookies'), (): void => {
            showSiteCookies(this.getUIContext(), this.currentSiteUrl(), this.tab.incognito)
          })
        }
        this.SiteMenuItem(this.settings.getSiteSetting(hostOf(this.siteMenuUrl))?.enabled ?
          $r('app.string.site_settings_enabled') : $r('app.string.site_settings'), this.onSiteInfo)
        if (this.settings.crxEnabled) {
          this.SiteMenuItem($r('app.string.crx_installed'), (): void => {
            this.showExtensions = true
          }, false)
        }
      }
      if (this.tab.readerActive || this.readerHint) {
        this.SiteMenuItem(this.tab.readerActive ? $r('app.string.menu_close_reader') :
          $r('app.string.open_reader_mode'), this.onReader)
      }
      if (this.showReaderTools) {
        this.SiteMenuItem($r('app.string.more_options'), (): void => {
          this.showReaderTools = false
        }, false)
      }
    }
    .width(260)
    .padding(16)
  }

  @Builder
  private SiteMenuItem(label: ResourceStr, action: () => void, dismiss: boolean = true) {
    Text(label)
      .width('100%')
      .height(40)
      .fontSize(14)
      .fontColor($r('app.color.fg'))
      .onClick(() => {
        if (dismiss) {
          this.showSiteMenu = false
        }
        action()
      })
  }

  // 标题长按弹窗：横向布局 + 每项 48vp 高、padH16、
  // 14sp、居中、容器 padH18、底 menu_bg 圆角 18vp、遮罩 0.4
  @Builder
  TitleMenu() {
    Row() {
      ForEach(this.titleMenuItems(), (item: TitleMenuItem) => {
        Text(item.label)
          .fontSize('14fp')
          .fontColor($r('app.color.fg'))
          .height(48)
          .padding({ left: 16, right: 16 })
          .textAlign(TextAlign.Center)
          .maxLines(1)
          .onClick(() => {
            this.showTitleMenu = false
            item.action()
          })
      }, (item: TitleMenuItem, index: number) => `${index}`)
    }
    .padding({ left: 18, right: 18 })
    .backgroundColor(ImmersiveLight.innerColor($r('app.color.menu_bg')))
    .borderRadius(18)
  }

  // 左图标引擎单选窗：两处入口共用单选布局
  @Builder
  EngineDialog() {
    SearchEngineDialog({
      title: $r('app.string.search_engine'),
      items: this.searchEngineDefs(),
      selectedKey: this.settings.engineKey,
      onSelect: (key: string): void => {
        this.settings.setEngineKey(key)
        this.closeEngineDialog()
      }
    })
  }

  private searchEngineDefs(): SearchEngineDef[] {
    const items: SearchEngineDef[] = []
    for (const item of this.engineItems()) {
      items.push(item.toSearchEngineDef())
    }
    return items
  }
}
