import { preferences } from '@kit.ArkData'
import { homeImageColor, StartupWallpaper } from './HomeImageColor'
import { hexByte } from './ColorHex'
import { SSL_SUPPORTED_MASK } from './SslWhitelist'
import { window } from '@kit.ArkUI'
import { ConfigurationConstant, common } from '@kit.AbilityKit'
import { resourceManager, i18n } from '@kit.LocalizationKit'
import { SiteSetting, RuleEntry, UserScriptRec, RuleSubEntry, RULE_SUB_PRESETS, SITE_MODE_DEFAULT, SITE_MODE_ON, SITE_MODE_OFF, SITE_PERM_ASK } from './Types'
import { builtinEngineId, SearchEngineDef } from './SearchEngines'
import { BrowserDb } from './Database'
import { uaByKey, simplifyUaString, CustomUaEntry } from './UaTable'
import { skipsAdBlocking } from './SiteRules'
import { MENU_DEFAULT_ORDER, MENU_INITIAL_DISPLAYED, MENU_INITIAL_HIDDEN } from './MenuItems'
import { emitter } from '@kit.BasicServicesKit'
import { fileShare } from '@kit.CoreFileKit'
import { UIA_SITE_CONF_CHANGED_EVENT_ID } from './DeepLink'
import { SecureStore } from './SecureStore'

// orientation 存 1..4（1=跟随系统 2=自动 3=竖屏 4=横屏）
// 鸿蒙枚举对照（官方 bpta-multi-device-window-direction）：
//   跟随系统(1) = AUTO_ROTATION_RESTRICTED(8)：四向跟随传感器旋转、受控制中心旋转锁开关控制
//     —— 与安卓 screenOrientation 未设置行为一致。
//     不用 UNSPECIFIED(0)：那是「跟随桌面显示策略」，手机桌面竖屏锁定 → 应用恒竖屏（X7 真机实测）。
//     不用 AUTO_ROTATION_UNSPECIFIED(12)：可旋转方向「受系统判定」，折叠机内屏展开态被系统判死竖屏（X7 真机实测）。
//   自动(2) = AUTO_ROTATION(5)：跟随传感器旋转、不受旋转锁开关控制（等价安卓 fullSensor）。
export function applyOrientationSetting(context: Context): void {
  const settings = AppSettings.getInstance()
  window.getLastWindow(context).then((win: window.Window) => {
    if (settings.orientation === 3) {
      win.setPreferredOrientation(window.Orientation.PORTRAIT)
    } else if (settings.orientation === 4) {
      win.setPreferredOrientation(window.Orientation.LANDSCAPE)
    } else if (settings.orientation === 2) {
      win.setPreferredOrientation(window.Orientation.AUTO_ROTATION)
    } else {
      win.setPreferredOrientation(window.Orientation.AUTO_ROTATION_RESTRICTED)
    }
  }).catch(() => {
  })
}

export const UA_MODE_DEFAULT: number = 0
export const UA_MODE_PC: number = 1
export const UA_MODE_MOBILE: number = 2
export const UA_MODE_CUSTOM: number = 3

const SNAPSHOT_TS_KEY: string = 'uia_snapshot_ts'
const SYNC_KEYS: string[] = [
  'engineKey', 'customEngineTemplate', 'customEngines', 'searchsuggestion', 'adBlockOn', 'textZoom', 'nightMode2', 'nightFilter', 'nightCss',
  'uaMode', 'customUa', 'noImage', 'homepageMode', 'homeUrl',
  'ruleSubUrl', 'scriptEnabled', 'doNotTrack', 'disableWebRtc', 'doNotSell', 'privacyProxy',
  'autoSniffButton', 'allowDebugWeb',
  'homeBgColor', 'homeLogoText', 'homeLogoType', 'homeLogoSize', 'homeLogoStyle',
  'homeLogoWidth', 'homeLogoHeight', 'homeLogoCorner', 'homeBgImage',
  'homeLogoImage', 'homeLogoHtml',
  'homePillCorner', 'homePillOpacity', 'homePillStrokeWidth', 'homePillStrokeOpacity',
  'homePillStyle', 'homeFavCorner', 'homeFavShadow', 'homeFavIconStyle',
  'homeFavWidth', 'homeFavHeight',
  'homeBgOpacity', 'homeThemeColor', 'homeIconEpoch',
  'homeAdvEffect', 'homeAdvArea', 'homeSearchPosition',
  'readerAuto', 'customCss', 'appLanguage', 'menuHidden', 'longPressHidden',
  'menuOrder', 'toolbarHidden', 'scriptautoupdate', 'lastScriptUpdate', 'aibackend', 'aimodel',
  'readerConfirm', 'readerTheme', 'readerFontSize', 'readerCustomCss',
  'appLayout', 'toolbarAutoHide', 'tabBarEnabled', 'addressBarContent', 'toolbarColorAdapt',
  'searchHistory', 'customRules', 'userScripts', 'siteSettings',
  'customRulesText', 'siteExceptions', 'desktopAllSites', 'forceZoom', 'siteFontZooms',
  'uaKey', 'customUaList', 'desktopUaKey', 'desktopCustomUa', 'simplifyUa',
  'syncMode', 'orientation', 'orientationV2', 'videoPlayer', 'dlManager', 'clearOnExit',
  'volumePageFlip', 'swipeSwitchTab', 'videoGesture', 'videoorientation', 'uifont', 'undoCloseToast', 'showStatusBar',
  'skin',
  'fullScreen', 'gameMode', 'wifiOnlyImages', 'cleardata2', 'labflag', 'fabEnabled', 'videoGestureFlags',
  'bookmarksviewmode', 'bookmarksorder',
  'fab', 'fableftaction', 'fabrightaction', 'fabupaction', 'fabdownaction', 'fabmiddleaction', 'urlbarcolor',
  'jsEnabled',
  'searchToolbarEnabled', 'searchToolbarOrder', 'searchToolbarDisabled', 'searchshortcuts',
  'keyback', 'keyforward', 'keyhome', 'keytab', 'keymenu',
  'gesturetoolbarleft', 'gesturetoolbarright', 'restoreclosedtabs', 'scriptNextId',
  'readaloudspeed',
  'cookiesEnabled', 'cookiesBlockThirdParty', 'popupAskFirst',
  'clipboardState', 'openAppState', 'geoAskFirst', 'cameraAskFirst', 'micAskFirst',
  'redirectAskFirst', 'backReloadEnabled'
]
const SNAPSHOT_DEBOUNCE_MS: number = 1500
const AD_BLOCK_ESTIMATED_BYTES: number = 20 * 1024

export class SavedTab {
  url: string
  incognito: boolean
  // 持久化标签标题：恢复标签需回填标题
  title: string = ''

  constructor(url: string, incognito: boolean, title: string = '') {
    this.url = url
    this.incognito = incognito
    this.title = title
  }
}

// 自定义搜索引擎记录（settings 表 type=2 行：title=名称、content=URL 模板；
// id=记录主键（DB 自增 ≥1），用于 search2/searchtoolbarorder 等引擎 id 引用
export class CustomEngineRec {
  name: string
  template: string
  id: number

  constructor(name: string, template: string, id: number = 0) {
    this.name = name
    this.template = template
    this.id = id
  }
}

// 默认搜索引擎固定为必应
export function defaultEngineKeyForSystem(): string {
  return 'bing'
}

// 一次加载只使用一份偏好快照，避免多次跨线程取值。单键读取和后续加载不共享快照。
class SettingsFields {
  readonly store: preferences.Preferences
  private values: Record<string, preferences.ValueType> | null = null

  constructor(store: preferences.Preferences) {
    this.store = store
  }

  async load(): Promise<void> {
    try {
      this.values = await this.store.getAll() as Record<string, preferences.ValueType>
    } catch (error) {
      console.error('settings batch read failed, falling back to individual keys')
    }
  }

  private value(key: string, fallback: preferences.ValueType): preferences.ValueType {
    return this.values === null ? this.store.getSync(key, fallback) : this.values[key]
  }

  readString(key: string, fallback: string): string {
    const value = this.value(key, fallback)
    return typeof value === 'string' ? value : fallback
  }

  readNumber(key: string, fallback: number): number {
    const value = this.value(key, fallback)
    return typeof value === 'number' ? value : fallback
  }

  readBoolean(key: string, fallback: boolean): boolean {
    const value = this.value(key, fallback)
    return typeof value === 'boolean' ? value : fallback
  }
}

export const FONT_ZOOM_PREVIEW: string = '莫忧世事兼身事，须著人间比梦间。'

export function sloganText(): string {
  if (i18n.System.getSystemRegion().toUpperCase() === 'CN') {
    return FONT_ZOOM_PREVIEW
  }
  return 'Less is more.'
}

export function isHostDark(getUI: () => UIContext): boolean {
  try {
    const ctx = getUI().getHostContext() as common.UIAbilityContext
    return ctx.config.colorMode === ConfigurationConstant.ColorMode.COLOR_MODE_DARK
  } catch (error) {
    return false
  }
}

@ObservedV2
export class AppSettings {
  private static instance: AppSettings | null = null
  private store: preferences.Preferences | null = null
  private startupFields?: Promise<SettingsFields | undefined>
  readonly startupWallpaper: StartupWallpaper = new StartupWallpaper()
  private appContext: common.ApplicationContext | null = null
  private systemDark: boolean = false
  private hasSystemDarkValue: boolean = false
  private lastAppliedColorMode: ConfigurationConstant.ColorMode = ConfigurationConstant.ColorMode.COLOR_MODE_NOT_SET
  // 工具栏按钮长按动作（keyback/keyforward/keyhome/keytab/keymenu）
  @Trace keyback: number = 2
  @Trace keyforward: number = 3
  @Trace keyhome: number = 4
  @Trace keytab: number = 5
  @Trace keymenu: number = 1
  // 工具栏横滑左右方向动作（gesturetoolbarleft=10 上一标签 / gesturetoolbarright=11 下一标签）
  @Trace gesturetoolbarleft: number = 10
  @Trace gesturetoolbarright: number = 11
  private abilityContext: common.UIAbilityContext | null = null
  private nightListeners: Array<() => void> = []
  private snapshotTimer: number = -1
  private applyingSnapshot: boolean = false
  mutationRevision: number = 0

  @Trace engineKey: string = 'baidu'
  @Trace customEngineTemplate: string = ''
  // 多个自定义搜索引擎（名称 + URL 模板），id 为列表下标
  @Trace customEngines: CustomEngineRec[] = []
  // searchsuggestion 位掩码，默认 31（1 标签页|2 书签|4 自定义|8 历史|16 网络建议）
  @Trace searchSuggestion: number = 31
  @Trace adBlockOn: boolean = true
  @Trace adBlockBuiltin: boolean = true
  @Trace adBlockTotal: number = 0
  @Trace adBlockSavedBytes: number = 0
  private adBlockRulesRefresh: (() => void) | null = null
  // 首启默认开启全文自动展开
  @Trace autoExpandFullText: boolean = true
  @Trace textZoom: number = 100
  // nightmode2：0=手动关 1=手动开 2=跟随系统(当前浅) 3=跟随系统(当前深)，默认 2
  @Trace nightMode2: number = 2
  // 颜色模式代数：isNightActive/systemDark/colorMode 任一变化时自增。
  // 供 UI 侧 @Computed 依赖追踪——ArkUI 无法感知 colorMode/resourceManager 解析值这类
  // 非状态量，工具栏图标亮度判定等需要它来重算。
  @Trace colorEpoch: number = 0
  // nightfilter：网页蒙版黑色滤镜不透明度，默认 77
  @Trace nightFilter: number = 77
  // nightcss「强制网页暗色」，默认开
  @Trace nightCss: boolean = true
  @Trace uaMode: number = UA_MODE_DEFAULT
  @Trace customUa: string = ''
  @Trace noImage: boolean = false
  @Trace restoreTabsMode: number = 0
  @Trace homepageMode: number = 0
  @Trace homeUrl: string = ''
  @Trace searchHistory: string[] = []
  @Trace siteSettings: SiteSetting[] = []
  @Trace customRules: RuleEntry[] = []
  @Trace customRulesText: string = ''
  @Trace siteExceptions: string[] = []
  @Trace desktopAllSites: number = 0
  @Trace forceZoom: boolean = false
  // 每站字体缩放 map，host → 缩放百分比
  @Trace siteFontZooms: Map<string, number> = new Map()
  @Trace userScripts: UserScriptRec[] = []
  @Trace scriptNextId: number = 1
  @Trace ruleSubUrl: string = ''
  @Trace ruleSubscriptions: RuleSubEntry[] = []
  @Trace ruleAutoUpdate: number = 0
  // 脚本默认启用
  @Trace scriptEnabled: boolean = true
  // 网站设定 JavaScript 全局默认，默认允许
  @Trace jsEnabled: boolean = true
  // 朗读语速（readaloudspeed，存储 int(speed*100)），范围 0.25-5.0
  @Trace readAloudSpeed: number = 1.0
  @Trace doNotTrack: boolean = false
  @Trace disableWebRtc: boolean = false
  @Trace doNotSell: boolean = false
  @Trace privacyProxy: boolean = false
  @Trace autoSniffButton: boolean = false
  @Trace allowDebugWeb: boolean = false
  @Trace sslWarningMask: number = 0
  // 实验页「开启日志」：WARN/ERROR 级日志追加写入沙箱日志文件（详细开关开启时 DEBUG/INFO 也写）
  @Trace logFileEnabled: boolean = false
  // 实验页「详细日志」：仅基础开关开启时生效，DEBUG/INFO 也写盘
  @Trace logFileVerbose: boolean = false
  // 实验页「展开后打开」：展开折叠屏自动打开电脑模式，当前页不重载，后续页面按电脑模式 UA 发请求
  @Trace foldAutoPcMode: boolean = false
  // 实验页「立即应用」：展开/合上导致电脑模式切换时当前页立即刷新应用新模式（上面开关至少一个开启时生效）
  @Trace foldPcModeCurrentPage: boolean = false
  // 实验页「合上后关闭」：合上折叠屏自动关闭电脑模式
  @Trace foldAutoClosePcMode: boolean = false
  @Trace homeBgColor: string = ''
  @Trace homeLogoText: string = 'UIA'
  @Trace homeLogoType: number = 0
  @Trace homeLogoSize: number = 28
  @Trace homeLogoStyle: number = 1
  // searchinfo 缺省 0x260064 位域（BackupSettings 同映射）：
  // radius bits0-6=100（全圆角）、opacity bits7-13=0（透明底）、描边不透明度 24、描边宽 1、矩形
  @Trace homePillCorner: number = 100
  @Trace homePillOpacity: number = 0
  @Trace homePillStrokeWidth: number = 1
  @Trace homePillStrokeOpacity: number = 24
  @Trace homePillStyle: number = 0
  @Trace homeLogoWidth: number = 0
  @Trace homeLogoHeight: number = 72
  @Trace homeLogoCorner: number = 50
  @Trace homeBgImage: string = ''
  @Trace homeLogoImage: string = ''
  @Trace homeLogoHtml: string = ''
  @Trace homeFavCorner: number = 100
  @Trace homeFavShadow: number = 0
  @Trace homeFavWidth: number = 64
  @Trace homeFavHeight: number = 0
  @Trace homeFavIconStyle: number = 0
  @Trace homeBgOpacity: number = 0
  @Trace homeThemeColor: string = ''
  @Trace homeIconEpoch: number = 0
  @Trace homeAdvEffect: number = 0
  @Trace homeAdvArea: number = 0
  // 高级「搜索位置」：0 地址栏 1 主页
  @Trace homeSearchPosition: number = 0
  @Trace readerAuto: boolean = false
  @Trace customCss: string = ''
  @Trace readerConfirm: boolean = false
  @Trace readerTheme: number = 0
  @Trace readerFontSize: number = 17
  @Trace readerCustomCss: string = ''
  @Trace appLayout: number = 0
  @Trace toolbarAutoHide: number = 0
  @Trace tabBarEnabled: boolean = false
  // 搜索工具栏（默认启用；searchtoolbarorder/searchtoolbardisabled
  // 为引擎 id 逗号串，默认禁用表 "-1,-10"）
  @Trace searchToolbarEnabled: boolean = true
  @Trace searchToolbarOrder: string = ''
  @Trace searchToolbarDisabled: string = '-1,-10'
  @Trace addressBarContent: number = 0
  @Trace toolbarColorAdapt: boolean = true
  // language：0=跟随系统，1=简体中文，2=English
  @Trace appLanguage: number = 0
  @Trace menuHidden: string[] = []
  @Trace menuOrderInitialized: boolean = false
  private menuLayoutWrite: Promise<void> = Promise.resolve()
  // 菜单条目显示顺序（id 数组，仅含当前在菜单里的条目；
  // 空数组 = 从未定制过，使用 MenuItems.MENU_DEFAULT_ORDER 兜底）
  @Trace menuOrder: string[] = []
  @Trace longPressHidden: string[] = []
  @Trace toolbarHidden: string[] = []
  @Trace scriptAutoUpdate: number = 0
  @Trace lastScriptUpdate: number = 0
  // 当前 AI 服务商 id（键名 aibackend），空 = 未设置
  @Trace aiBackend: string = ''
  // 当前模型 id（键名 aimodel），空 = 未设置
  @Trace aiModel: string = ''
  @Trace uaKey: string = 'default'
  @Trace customUaList: CustomUaEntry[] = []
  @Trace desktopUaKey: string = 'win_chrome'
  @Trace desktopCustomUa: string = ''
  @Trace simplifyUa: boolean = false
  @Trace syncMode: string = 'cloud'
  @Trace webdavUrl: string = ''
  @Trace webdavUser: string = ''
  @Trace webdavPwd: string = ''
  @Trace webdavPath: string = ''
  @Trace webdavDigestAuth: boolean = false
  @Trace webdavAutoSync: boolean = false
  @Trace webdavSyncFlags: number = 81
  @Trace webdavLastSyncTime: number = 0
  private webdavBookmarkPushTime: number = 0
  private webdavFavoritePushTime: number = 0
  private webdavSettingsPushTime: number = 0
  @Trace orientation: number = 0
  @Trace showStatusBar: boolean = true
  @Trace downloadDir: string = ''
  // videoplayer：''=关闭（内置播放），'share'=系统分享；HarmonyOS 无法枚举第三方播放器
  @Trace videoPlayer: string = ''
  // dlmanager：下载器选择，'builtin'=内建下载器
  @Trace dlManager: string = 'builtin'
  // clearonexit 位掩码：[1 缓存,2 表单数据,4 历史,64 关闭的标签页,8 网页存储,16 Cookies,32 应用缓存]
  @Trace clearOnExit: number = 0
  @Trace volumePageFlip: boolean = false
  @Trace swipeSwitchTab: boolean = true
  // 启用视频播放器手势，默认开
  @Trace videoGesture: boolean = true
  // videoorientation（同步键）：视频全屏方向 0=自动 1=横屏 2=竖屏 3=跟随系统
  @Trace videoOrientation: number = 0
  // uifont：网页自定义字体文件名，空 = 默认
  @Trace uiFont: string = ''
  // skin：当前皮肤目录名，空 = 默认
  @Trace skin: string = ''
  @Trace undoCloseToast: boolean = false
  // 全屏模式开关（菜单「全屏」）
  @Trace fullScreen: boolean = false
  // 游戏模式开关（菜单「游戏模式」，隐藏工具栏）
  @Trace gameMode: boolean = false
  // 「仅 Wi-Fi 有图」；与 noImage 共同构成图片三态
  @Trace wifiOnlyImages: boolean = false
  // cleardata2：清除数据多选位掩码，默认 7 = 缓存|表单数据|历史
  @Trace clearData2: number = 7
  // labflag：位1=设置根页「实验」入口（五连点切换）、位2=模糊效果
  @Trace labFlag: number = 0
  // searchshortcuts：搜索快捷词 JSON 串（{"<引擎id>":"<快捷词>"}，如 {"-1":"gg","-3":"bn"}）；
  // 本工程功能未实施，仅备份互通存储
  @Trace searchshortcuts: string = ''
  // bookmarksviewmode：书签视图 0=列表 1=网格，默认 0；
  // 本工程书签页功能未实施，仅备份互通存储
  @Trace bookmarksviewmode: number = 0
  // bookmarksorder：书签排序方式，默认 0；
  // 本工程书签页功能未实施，仅备份互通存储
  @Trace bookmarksorder: number = 0
  // fab：悬浮球布局位标志，默认 80（水平居中+垂直底部）；
  // 位语义：bit0+bit1(3)=左、bit0+bit2(5)=右、否则居中；
  // bit4+bit6(80)=下、否则上
  @Trace fab: number = 80
  // 悬浮球常驻开关，开启后支持点击和四向滑动。
  @Trace fabEnabled: boolean = false
  // videoGestureFlags 位掩码：
  // bit1=滑动快进快退(SEEK) bit2=长按倍速(HOLD) bit4=音量调节(VOLUME) bit8=亮度调节(BRIGHTNESS)，默认全开 15
  @Trace videoGestureFlags: number = 15
  // fableftaction：悬浮球左滑动作 id，默认 12；未实施仅存储
  @Trace fableftaction: number = 12
  // fabrightaction：悬浮球右滑动作 id，默认 13；未实施仅存储
  @Trace fabrightaction: number = 13
  // fabupaction：悬浮球上滑动作 id，默认 23；未实施仅存储
  @Trace fabupaction: number = 23
  // fabdownaction：悬浮球下滑动作 id，默认 1；未实施仅存储
  @Trace fabdownaction: number = 1
  @Trace fabmiddleaction: number = 4
  // urlbarcolor：地址栏自定义颜色（Android ARGB 负数 int），
  // 默认 -1（未设置，非负旧值迁移为 -1）；本工程地址栏自定义色未实施，仅备份互通存储
  @Trace urlbarcolor: number = -1
  // ---- 网站设定全局态（webflag 位，默认 96495261）----
  // Cookies（bit8192 启用、bit16384 清位 = 拦截第三方），默认 允许
  @Trace cookiesEnabled: boolean = true
  @Trace cookiesBlockThirdParty: boolean = false
  // 弹出式窗口（bit32768 置位 = 优先询问），默认 允许
  @Trace popupAskFirst: boolean = false
  // 剪贴板：1 允许 / 2 已禁止 / 3 优先询问，默认 允许
  @Trace clipboardState: number = 1
  // 打开应用，默认 优先询问
  @Trace openAppState: number = 3
  // 位置信息（bit2 置位 = 优先询问，否则已禁止），默认 已禁止
  @Trace geoAskFirst: boolean = false
  // 摄像头（bit8388608），默认 优先询问
  @Trace cameraAskFirst: boolean = true
  // 麦克风（bit16777216），默认 优先询问
  @Trace micAskFirst: boolean = true
  // 页面重定向（bit134217728 置位 = 优先询问），默认 允许
  @Trace redirectAskFirst: boolean = false
  // 返回不重载（bit512），默认 打开
  @Trace backReloadEnabled: boolean = true

  // 站点设定变更合并发射标记（变更通知去抖）
  private siteConfPendingEmit: boolean = false

  static getInstance(): AppSettings {
    if (AppSettings.instance === null) {
      AppSettings.instance = new AppSettings()
    }
    return AppSettings.instance
  }

  private async readString(key: string, defaultValue: string): Promise<string> {
    if (this.store === null) {
      return defaultValue
    }
    const value = await this.store.get(key, defaultValue)
    if (typeof value === 'string') {
      return value
    }
    return defaultValue
  }

  private async readNumber(key: string, defaultValue: number): Promise<number> {
    if (this.store === null) {
      return defaultValue
    }
    const value = await this.store.get(key, defaultValue)
    if (typeof value === 'number') {
      return value
    }
    return defaultValue
  }

  // 只预读本地偏好，仍由首页初始化时决定是否采用更新的云端设置。
  prepareStartup(context: Context): void {
    if (this.store === null && !this.startupFields) {
      this.startupFields = preferences.getPreferences(context, 'uia_settings')
        .then(async (store: preferences.Preferences): Promise<SettingsFields> => {
          const fields = new SettingsFields(store)
          if (!AppStorage.get<string>('uia_launch_url') && !AppStorage.get<boolean>('uia_open_downloads')) {
            this.startupWallpaper.prepare(fields.readString('homeBgImage', ''), context.filesDir)
          }
          await fields.load()
          return fields
        }).catch((): undefined => undefined)
    }
  }

  async init(context: Context): Promise<void> {
    if (this.store !== null) {
      return
    }
    try {
      this.appContext = context.getApplicationContext() as common.ApplicationContext
      this.systemDark = this.readSystemDark()
      this.hasSystemDarkValue = true
      this.abilityContext = context as common.UIAbilityContext
      const prepared = await this.startupFields
      this.startupFields = undefined
      this.store = prepared?.store ?? await preferences.getPreferences(context, 'uia_settings')
      const db = BrowserDb.getInstance()
      const remote = await this.parseRemoteSnapshot(prepared)
      if (remote !== null) {
        await this.applySnapshot(remote)
      }
      await this.loadFields(remote === null ? prepared : undefined)
      db.addDataChangeListener(() => {
        this.onCloudDataChange()
      })
    } catch (error) {
      const err = error as BusinessError
      console.error(`settings init failed: ${err.code} ${err.message}`)
    }
  }

  private async loadFields(prepared?: SettingsFields): Promise<void> {
    if (this.store === null) {
      return
    }
    try {
      const fields = prepared ?? new SettingsFields(this.store)
      if (!prepared) {
        await fields.load()
      }
      this.engineKey = fields.readString('engineKey', defaultEngineKeyForSystem())
      this.customEngineTemplate = fields.readString('customEngineTemplate', '')
      this.customEngines = this.parseCustomEngines(fields.readString('customEngines', '[]'))
      // 迁移：旧版单个 customEngineTemplate → customEngines[0]
      if (this.customEngines.length === 0 && this.customEngineTemplate !== '') {
        this.customEngines = [new CustomEngineRec('自定义', this.customEngineTemplate)]
        this.persistCustomEngines()
      }
      this.searchSuggestion = fields.readNumber('searchsuggestion', 31)
      this.adBlockOn = fields.readBoolean('adBlockOn', true)
      this.adBlockBuiltin = fields.readBoolean('adBlockBuiltin', true)
      this.adBlockTotal = fields.readNumber('adBlockTotal', 0)
      this.adBlockSavedBytes = fields.readNumber('adBlockSavedBytes', 0)
      this.autoExpandFullText = fields.readBoolean('autoExpandFullText', true)
      this.textZoom = fields.readNumber('textZoom', 100)
      // nightmode2 迁移：旧布尔 nightMode → 手动开(1)/跟随系统(2)
      const legacyNight = fields.readBoolean('nightMode', false)
      const rawNight = fields.readNumber('nightMode2', -1)
      this.nightMode2 = rawNight === -1 ? (legacyNight ? 1 : 2) : rawNight
      this.nightFilter = Math.max(0, Math.min(255, fields.readNumber('nightFilter', 77)))
      this.nightCss = fields.readBoolean('nightCss', true)
      this.uaMode = fields.readNumber('uaMode', UA_MODE_DEFAULT)
      this.customUa = fields.readString('customUa', '')
      this.noImage = fields.readBoolean('noImage', false)
      this.restoreTabsMode = fields.readNumber('restoreclosedtabs', 0)
      this.homepageMode = fields.readNumber('homepageMode', 0)
      this.homeUrl = fields.readString('homeUrl', '')
      this.searchHistory = this.parseStringArray(fields.readString('searchHistory', '[]'), 'searchHistory')
      this.siteSettings = this.parseSiteSettings(fields.readString('siteSettings', '[]'))
      this.siteExceptions = this.parseStringArray(fields.readString('siteExceptions', '[]'), 'siteExceptions')
      this.desktopAllSites = fields.readNumber('desktopAllSites', 0)
      this.forceZoom = fields.readBoolean('forceZoom', false)
      this.siteFontZooms = this.parseSiteFontZooms(fields.readString('siteFontZooms', '{}'))
      this.customRules = this.parseRules(fields.readString('customRules', '[]'))
      this.customRulesText = this.parseCustomRulesText(fields.readString('customRulesText', ''))
      this.userScripts = this.parseScripts(fields.readString('userScripts', '[]'))
      this.scriptNextId = fields.readNumber('scriptNextId', 1)
      this.ruleSubUrl = fields.readString('ruleSubUrl', '')
      this.ruleAutoUpdate = fields.readNumber('ruleAutoUpdate', 0)
      this.ruleSubscriptions = this.parseRuleSubs(fields.readString('ruleSubscriptions', ''))
      this.scriptEnabled = fields.readBoolean('scriptEnabled', true)
      this.jsEnabled = fields.readBoolean('jsEnabled', true)
      // 网站设定全局态（webflag 位默认见字段注释）
      this.cookiesEnabled = fields.readBoolean('cookiesEnabled', true)
      this.cookiesBlockThirdParty = fields.readBoolean('cookiesBlockThirdParty', false)
      this.popupAskFirst = fields.readBoolean('popupAskFirst', false)
      this.clipboardState = fields.readNumber('clipboardState', 1)
      this.openAppState = fields.readNumber('openAppState', 3)
      this.geoAskFirst = fields.readBoolean('geoAskFirst', false)
      this.cameraAskFirst = fields.readBoolean('cameraAskFirst', true)
      this.micAskFirst = fields.readBoolean('micAskFirst', true)
      this.redirectAskFirst = fields.readBoolean('redirectAskFirst', false)
      this.backReloadEnabled = fields.readBoolean('backReloadEnabled', true)
      // max(0.25, min(5.0, readNumber('readaloudspeed', 100)/100))
      this.readAloudSpeed = Math.max(0.25, Math.min(5.0, (fields.readNumber('readaloudspeed', 100)) / 100))
      this.doNotTrack = fields.readBoolean('doNotTrack', false)
      this.disableWebRtc = fields.readBoolean('disableWebRtc', false)
      this.doNotSell = fields.readBoolean('doNotSell', false)
      this.privacyProxy = fields.readBoolean('privacyProxy', false)
      this.autoSniffButton = fields.readBoolean('autoSniffButton', false)
      this.allowDebugWeb = fields.readBoolean('allowDebugWeb', false)
      this.sslWarningMask = (fields.readNumber('ignoredsslwarning', 0)) & SSL_SUPPORTED_MASK
      this.logFileEnabled = fields.readBoolean('logFileEnabled', false)
      this.logFileVerbose = fields.readBoolean('logFileVerbose', false)
      this.foldAutoPcMode = fields.readBoolean('foldAutoPcMode', false)
      this.foldPcModeCurrentPage = fields.readBoolean('foldPcModeCurrentPage', false)
      this.foldAutoClosePcMode = fields.readBoolean('foldAutoClosePcMode', false)
      this.homeBgColor = fields.readString('homeBgColor', '')
      this.homeLogoText = fields.readString('homeLogoText', 'UIA')
      this.homeLogoType = fields.readNumber('homeLogoType', 0)
      this.homeLogoSize = fields.readNumber('homeLogoSize', 28)
      this.homeLogoStyle = fields.readNumber('homeLogoStyle', 1)
      this.homePillCorner = fields.readNumber('homePillCorner', 100)
      this.homePillOpacity = fields.readNumber('homePillOpacity', 0)
      this.homePillStrokeWidth = fields.readNumber('homePillStrokeWidth', 1)
      this.homePillStrokeOpacity = fields.readNumber('homePillStrokeOpacity', 24)
      this.homePillStyle = fields.readNumber('homePillStyle', 0)
      this.homeLogoWidth = fields.readNumber('homeLogoWidth', 0)
      this.homeLogoHeight = fields.readNumber('homeLogoHeight', 72)
      this.homeLogoCorner = fields.readNumber('homeLogoCorner', 50)
      this.homeBgImage = fields.readString('homeBgImage', '')
      if (this.homeBgImage !== '' && this.homeBgColor === '') {
        try {
          this.setHomeBgColor(await homeImageColor(this.homeBgImage))
        } catch (error) {
          console.error('Could not sample saved wallpaper')
        }
      }
      this.homeLogoImage = fields.readString('homeLogoImage', '')
      this.homeLogoHtml = fields.readString('homeLogoHtml', '')
      this.homeFavCorner = fields.readNumber('homeFavCorner', 100)
      this.homeFavShadow = fields.readNumber('homeFavShadow', 0)
      this.homeFavWidth = fields.readNumber('homeFavWidth', 64)
      this.homeFavHeight = fields.readNumber('homeFavHeight', 0)
      this.homeFavIconStyle = fields.readNumber('homeFavIconStyle', 0)
      this.homeBgOpacity = fields.readNumber('homeBgOpacity', 0)
      this.keyback = fields.readNumber('keyback', 2)
      this.keyforward = fields.readNumber('keyforward', 3)
      this.keyhome = fields.readNumber('keyhome', 4)
      this.keytab = fields.readNumber('keytab', 5)
      this.keymenu = fields.readNumber('keymenu', 1)
      this.gesturetoolbarleft = fields.readNumber('gesturetoolbarleft', 10)
      this.gesturetoolbarright = fields.readNumber('gesturetoolbarright', 11)
      this.homeThemeColor = fields.readString('homeThemeColor', '')
      this.homeIconEpoch = fields.readNumber('homeIconEpoch', 0)
      this.homeAdvEffect = fields.readNumber('homeAdvEffect', 0)
      this.homeAdvArea = fields.readNumber('homeAdvArea', 0)
      this.homeSearchPosition = fields.readNumber('homeSearchPosition', 0)
      this.readerAuto = fields.readBoolean('readerAuto', false)
      this.customCss = fields.readString('customCss', '')
      this.readerConfirm = fields.readBoolean('readerConfirm', false)
      this.readerTheme = fields.readNumber('readerTheme', 0)
      this.readerFontSize = fields.readNumber('readerFontSize', 17)
      this.readerCustomCss = fields.readString('readerCustomCss', '')
      this.appLayout = fields.readNumber('appLayout', 0)
      this.toolbarAutoHide = fields.readNumber('toolbarAutoHide', 0)
      this.tabBarEnabled = fields.readBoolean('tabBarEnabled', false)
      this.searchToolbarEnabled = fields.readBoolean('searchToolbarEnabled', true)
      // searchtoolbarorder/searchtoolbardisabled：引擎 int id 逗号串（如 "-1,-10"）；
      // 旧版存引擎 key（'baidu'/'custom:0'）时迁移为 id 串（'custom:<下标>'→下标+1）
      this.searchToolbarOrder = await this.migrateEngineIdList(
        fields.readString('searchToolbarOrder', ''), 'searchToolbarOrder')
      this.searchToolbarDisabled = await this.migrateEngineIdList(
        fields.readString('searchToolbarDisabled', '-1,-10'), 'searchToolbarDisabled', '-1,-10')
      this.addressBarContent = fields.readNumber('addressBarContent', 0)
      this.toolbarColorAdapt = fields.readBoolean('toolbarColorAdapt', true)
      this.appLanguage = fields.readNumber('appLanguage', 0)
      this.menuHidden = this.parseStringArray(fields.readString('menuHidden', '[]'), 'menuHidden')
      const menuOrderUnset: string = '__uia_menu_order_unset__'
      const storedMenuOrder: string = fields.readString('menuOrder', menuOrderUnset)
      this.menuOrderInitialized = storedMenuOrder !== menuOrderUnset
      this.menuOrder = this.menuOrderInitialized
        ? this.parseStringArray(storedMenuOrder, 'menuOrder') : MENU_INITIAL_DISPLAYED.slice()
      const legacySettingsOnly: boolean = this.menuOrder.length === 1 &&
        this.menuOrder[0] === 'settings' && this.menuHidden.length === MENU_DEFAULT_ORDER.length - 1 &&
        this.menuHidden.indexOf('settings') < 0
      if (!this.menuOrderInitialized || legacySettingsOnly) {
        this.menuOrder = MENU_INITIAL_DISPLAYED.slice()
        this.menuHidden = MENU_INITIAL_HIDDEN.slice()
        this.menuOrderInitialized = true
        await this.setMenuLayout(this.menuOrder, this.menuHidden)
      }
      // hiddenctxmenus 默认 {6,29,39}（保存图片/复制链接文本/复制图片）
      this.longPressHidden = this.parseStringArray(
        fields.readString('longPressHidden', '["save_image","copy_link_text","copy_image"]'),
        'longPressHidden')
      this.toolbarHidden = this.parseStringArray(fields.readString('toolbarHidden', '[]'), 'toolbarHidden')
      this.scriptAutoUpdate = fields.readNumber('scriptautoupdate', 0)
      this.lastScriptUpdate = fields.readNumber('lastScriptUpdate', 0)
      this.aiBackend = fields.readString('aibackend', '')
      this.aiModel = fields.readString('aimodel', '')
      this.customUaList = this.parseCustomUaList(fields.readString('customUaList', '[]'))
      this.uaKey = fields.readString('uaKey', '')
      if (this.uaKey === '') {
        if (this.uaMode === UA_MODE_PC) {
          this.uaKey = 'win_chrome'
        } else if (this.uaMode === UA_MODE_MOBILE) {
          this.uaKey = 'android_phone'
        } else if (this.uaMode === UA_MODE_CUSTOM) {
          this.uaKey = 'custom'
        } else {
          this.uaKey = 'default'
        }
        this.flushKey('uaKey', this.uaKey)
      }
      this.desktopUaKey = fields.readString('desktopUaKey', 'win_chrome')
      this.desktopCustomUa = fields.readString('desktopCustomUa', '')
      this.simplifyUa = fields.readBoolean('simplifyUa', false)
      this.syncMode = fields.readString('syncMode', 'cloud')
      this.webdavUrl = fields.readString('webdavUrl', '')
      this.webdavUser = fields.readString('webdavUser', '')
      this.webdavPath = fields.readString('webdavPath', '')
      this.webdavDigestAuth = fields.readBoolean('webdavDigestAuth', false)
      this.webdavAutoSync = fields.readBoolean('webdavAutoSync', false)
      this.webdavSyncFlags = fields.readNumber('webdavSyncFlags', 81)
      this.webdavLastSyncTime = fields.readNumber('webdavLastSyncTime', 0)
      this.webdavBookmarkPushTime = fields.readNumber('webdavBookmarkPushTime', 0)
      this.webdavFavoritePushTime = fields.readNumber('webdavFavoritePushTime', 0)
      this.webdavSettingsPushTime = fields.readNumber('webdavSettingsPushTime', 0)
      // WebDAV 密码走 Asset Store 加密存储。
      // 旧明文迁移：prefs 中残留非空 webdavPwd → 写入 asset 后删除明文键。
      this.webdavPwd = await SecureStore.get(SecureStore.ALIAS_WEBDAV_PWD)
      if (this.webdavPwd === '' && this.store !== null) {
        const legacyPwd = fields.readString('webdavPwd', '')
        if (legacyPwd !== '') {
          this.webdavPwd = legacyPwd
          await SecureStore.put(SecureStore.ALIAS_WEBDAV_PWD, legacyPwd)
          try {
            await this.store.delete('webdavPwd')
            await this.store.flush()
          } catch (error) {
            console.error('remove legacy webdavPwd failed')
          }
        }
      }
      // orientation 语义版本标记：orientationV2=1 表示已是 1..4 语义，直读；
      // 否则做旧数据迁移：0(跟随系统)→1、1(竖屏)→3、2(横屏)→4。
      // 缺少 orientation 键时必须保持新默认值 1（跟随系统）；不能把 readNumber 默认 1
      // 当成旧版已存值，否则首次启动会误迁移成 3（竖屏），并覆盖系统旋转策略。
      const orientationV2 = fields.readNumber('orientationV2', 0) === 1
      const rawOrientation = fields.readNumber('orientation', -1)
      if (orientationV2) {
        this.orientation = rawOrientation < 1 ? 1 : rawOrientation
      } else if (rawOrientation < 0 || rawOrientation === 0) {
        this.orientation = 1
      } else if (rawOrientation === 1) {
        this.orientation = 3
      } else if (rawOrientation === 2) {
        this.orientation = 4
      } else {
        this.orientation = rawOrientation
      }
      this.showStatusBar = fields.readBoolean('showStatusBar', true)
      this.downloadDir = fields.readString('downloadDir', '')
      if (this.downloadDir !== '') {
        const policy: fileShare.PolicyInfo = {
          uri: this.downloadDir,
          operationMode: fileShare.OperationMode.READ_MODE | fileShare.OperationMode.WRITE_MODE
        }
        try {
          await fileShare.activatePermission([policy])
        } catch (error) {
          console.error(`activate download directory failed: ${JSON.stringify(error)}`)
        }
      }
      this.videoPlayer = fields.readString('videoPlayer', '')
      // 旧工程值 'share' 与空串语义相同（都走系统分享），统一归一为空串
      if (this.videoPlayer === 'share') {
        this.videoPlayer = ''
      }
      // 旧版布尔 externalPlayer 迁移：true → 系统分享（键语义：空串 = 系统分享）
      if (fields.readBoolean('externalPlayer', false)) {
        this.videoPlayer = ''
      }
      this.dlManager = fields.readString('dlManager', 'builtin')
      this.clearOnExit = fields.readNumber('clearOnExit', 0)
      // 旧版字符串 clearOnExit（history/bookmarks/cookies）迁移为位掩码：历史=4、Cookies=16
      if (this.clearOnExit === 0) {
        const legacy = fields.readString('clearOnExit', '')
        if (legacy.includes('history') || legacy.includes('cookies')) {
          let mask = 0
          if (legacy.includes('history')) {
            mask |= 4
          }
          if (legacy.includes('cookies')) {
            mask |= 16
          }
          this.clearOnExit = mask
          this.flushKey('clearOnExit', mask)
        }
      }
      this.volumePageFlip = fields.readBoolean('volumePageFlip', false)
      this.swipeSwitchTab = fields.readBoolean('swipeSwitchTab', true)
      // 启用视频播放器手势默认开
      this.videoGesture = fields.readBoolean('videoGesture', true)
      // 视频手势细分位掩码（SEEK1|HOLD2|VOLUME4|BRIGHTNESS8）
      this.videoGestureFlags = fields.readNumber('videoGestureFlags', 15)
      this.videoOrientation = fields.readNumber('videoorientation', 0)
      this.uiFont = fields.readString('uifont', '')
      this.skin = fields.readString('skin', '')
      this.undoCloseToast = fields.readBoolean('undoCloseToast', false)
      this.fullScreen = fields.readBoolean('fullScreen', false)
      this.gameMode = fields.readBoolean('gameMode', false)
      this.wifiOnlyImages = fields.readBoolean('wifiOnlyImages', false)
      this.clearData2 = fields.readNumber('cleardata2', 7)
      this.labFlag = fields.readNumber('labflag', 0)
      this.searchshortcuts = fields.readString('searchshortcuts', '')
      this.bookmarksviewmode = fields.readNumber('bookmarksviewmode', 0)
      this.bookmarksorder = fields.readNumber('bookmarksorder', 0)
      this.fab = fields.readNumber('fab', 80)
      // 悬浮球常驻开关
      this.fabEnabled = fields.readBoolean('fabEnabled', false)
      this.fableftaction = fields.readNumber('fableftaction', 12)
      this.fabrightaction = fields.readNumber('fabrightaction', 13)
      this.fabupaction = fields.readNumber('fabupaction', 23)
      this.fabdownaction = fields.readNumber('fabdownaction', 1)
      this.fabmiddleaction = fields.readNumber('fabmiddleaction', 4)
      this.urlbarcolor = fields.readNumber('urlbarcolor', -1)
      this.applyAppTheme()
    } catch (error) {
      const err = error as BusinessError
      console.error(`settings load failed: ${err.code} ${err.message}`)
    }
  }

  // FAB 九宫重力位持久化
  setFab(gravity: number): void {
    this.fab = gravity
    this.flushKey('fab', gravity)
  }

  // 悬浮球常驻开关
  setFabEnabled(on: boolean): void {
    this.fabEnabled = on
    this.flushKey('fabEnabled', on)
  }

  // 系统当前是否深色
  getSystemDark(): boolean {
    return this.systemDark
  }

  getApplicationDark(): boolean {
    return this.nightMode2 === 1 || this.nightMode2 === 3 ||
      (this.nightMode2 === 2 && this.systemDark)
  }

  private readSystemDark(): boolean {
    try {
      return this.appContext !== null && this.appContext.resourceManager.getConfigurationSync().colorMode
        === resourceManager.ColorMode.DARK
    } catch (error) {
      return false
    }
  }

  // nightmode2 为 1（手动开）或 3（跟随且系统深）时夜间生效
  isNightActive(): boolean {
    return this.nightMode2 === 1 || this.nightMode2 === 3
  }

  // 系统深浅变化：
  // 仅跟随系统态(2/3)时随系统深浅切换 2↔3，持久化并重设主题
  onSystemConfigChange(systemDark: boolean): void {
    this.systemDark = systemDark
    this.hasSystemDarkValue = true
    if ((this.nightMode2 === 2 || this.nightMode2 === 3) &&
      systemDark !== (this.nightMode2 === 3)) {
      this.nightMode2 = systemDark ? 3 : 2
      this.flushKey('nightMode2', this.nightMode2)
      this.applyAppTheme()
      return
    }
    this.notifyNightChanged()
    this.bumpColorEpoch()
  }

  // 颜色模式变化后由 applyAppTheme 调用：自增代数触发 UI 侧 @Computed 重算
  private bumpColorEpoch(): void {
    this.colorEpoch++
  }

  // 目标态与系统深浅一致时进入跟随模式（2/3），否则手动开/关（1/0）
  // 返回是否进入跟随模式（用于 toast「跟随系统暗模式已启用」）
  toggleNightMode(): boolean {
    const target = !this.isNightActive()
    const systemDark = this.hasSystemDarkValue ? this.getSystemDark() : false
    if (target === systemDark) {
      this.nightMode2 = systemDark ? 3 : 2
    } else {
      this.nightMode2 = target ? 1 : 0
    }
    this.flushKey('nightMode2', this.nightMode2)
    this.applyAppTheme()
    return target === systemDark
  }

  // 夜间模式对主页自设背景色叠加黑色滤镜后用于工具栏/窗口背景
  // 遮罩 alpha 取背景亮度对应的下限（128 或 64）和遮罩强度百分比乘 255 的较大值。
  nightBlend(hexColor: string): string {
    if (!this.isNightActive()) {
      return hexColor
    }
    let hex = hexColor.replace('#', '')
    if (hex.length === 8) {
      hex = hex.substring(2)
    }
    if (hex.length !== 6) {
      return hexColor
    }
    const r = parseInt(hex.substring(0, 2), 16)
    const g = parseInt(hex.substring(2, 4), 16)
    const b = parseInt(hex.substring(4, 6), 16)
    const lum = r * 0.299 + g * 0.587 + b * 0.114
    const dimAlpha = Math.round(this.homeBgOpacity * 2.55)
    const alpha = Math.max(lum >= 192 ? 128 : 64, dimAlpha) / 255
    const mix = (c: number): number => Math.round(c * (1 - alpha))
    return `#${hexByte(mix(r))}${hexByte(mix(g))}${hexByte(mix(b))}`
  }

  applyAppTheme(): void {
    if (this.appContext !== null) {
      try {
        // 值未变化时不调用：setColorMode 即便同值也会触发全局 configuration change → 页面重建卡顿
        const target = this.nightMode2 === 1 || this.nightMode2 === 3
          ? ConfigurationConstant.ColorMode.COLOR_MODE_DARK
          : this.nightMode2 === 0
            ? ConfigurationConstant.ColorMode.COLOR_MODE_LIGHT
            : ConfigurationConstant.ColorMode.COLOR_MODE_NOT_SET
        if (this.lastAppliedColorMode !== target) {
          this.lastAppliedColorMode = target
          this.appContext.setColorMode(target)
        }
      } catch (error) {
        console.error('set color mode failed')
      }
    }
    this.notifyNightChanged()
    this.bumpColorEpoch()
  }

  addNightListener(cb: () => void): void {
    this.nightListeners.push(cb)
  }

  removeNightListener(cb: () => void): void {
    const i = this.nightListeners.indexOf(cb)
    if (i >= 0) {
      this.nightListeners.splice(i, 1)
    }
  }

  private notifyNightChanged(): void {
    for (const cb of this.nightListeners) {
      try {
        cb()
      } catch (error) {
        console.error('night listener failed')
      }
    }
  }

  private async parseRemoteSnapshot(prepared?: SettingsFields): Promise<Record<string, Object> | null> {
    const db = BrowserDb.getInstance()
    const raw = await db.loadSettingsSnapshot()
    if (raw === '') {
      return null
    }
    try {
      const parsed = JSON.parse(raw) as Record<string, Object>
      const ts = parsed['ts']
      if (typeof ts !== 'number') {
        return null
      }
      const localTs = prepared ? prepared.readNumber(SNAPSHOT_TS_KEY, 0) : await this.readNumber(SNAPSHOT_TS_KEY, 0)
      if (ts <= localTs) {
        return null
      }
      return parsed
    } catch (error) {
      console.error('parse remote snapshot failed')
      return null
    }
  }

  private async applySnapshot(snapshot: Record<string, Object>): Promise<void> {
    if (this.store === null) {
      return
    }
    this.applyingSnapshot = true
    try {
      const kv = snapshot['kv']
      if (typeof kv === 'object' && kv !== null) {
        const pairs = kv as Record<string, Object>
        for (let i = 0; i < SYNC_KEYS.length; i++) {
          const key = SYNC_KEYS[i]
          const value = pairs[key]
          if (value !== undefined) {
            await this.store.put(key, value as preferences.ValueType)
          }
        }
        const ts = snapshot['ts']
        if (typeof ts === 'number') {
          await this.store.put(SNAPSHOT_TS_KEY, ts)
        }
        await this.store.flush()
      }
    } catch (error) {
      console.error('apply snapshot failed')
    } finally {
      this.applyingSnapshot = false
    }
  }

  private async onCloudDataChange(): Promise<void> {
    if (this.applyingSnapshot) {
      return
    }
    const remote = await this.parseRemoteSnapshot()
    if (remote !== null) {
      await this.applySnapshot(remote)
      await this.loadFields()
    }
  }

  async applyBackupKv(kv: Record<string, Object>): Promise<void> {
    const snapshot: Record<string, Object> = {}
    snapshot['ts'] = Date.now()
    snapshot['kv'] = kv
    await this.applySnapshot(snapshot)
    await this.loadFields()
  }

  hasSettingsSyncReceipt(key: string, operationId: string): boolean {
    return this.store !== null && this.store.getSync(`webdavReceipt_${key}`, '') === operationId
  }

  async applySyncedKv(kv: Record<string, Object>, expectedRevision: number,
    receiptKey: string = '', operationId: string = ''): Promise<number> {
    if (this.store === null) {
      throw new Error('settings unavailable')
    }
    if (this.mutationRevision !== expectedRevision) {
      throw new Error('Local settings changed during synchronization')
    }
    const previous = this.store.getAllSync() as Record<string, preferences.ValueType>
    const changed: string[] = []
    try {
      for (const key of SYNC_KEYS.concat(['ruleSubscriptions'])) {
        if (kv[key] !== undefined && previous[key] !== kv[key]) {
          this.store.putSync(key, kv[key] as preferences.ValueType)
          changed.push(key)
        }
      }
      if (receiptKey !== '') {
        const key = `webdavReceipt_${receiptKey}`
        this.store.putSync(key, operationId)
        changed.push(key)
      }
      this.store.flushSync()
    } catch (error) {
      for (const key of changed) {
        if (previous[key] === undefined) {
          this.store.deleteSync(key)
        } else {
          this.store.putSync(key, previous[key])
        }
      }
      this.store.flushSync()
      throw error as Error
    }
    this.mutationRevision++
    const committed = this.mutationRevision
    for (let attempt = 0; attempt < 3; attempt++) {
      const revision = this.mutationRevision
      await this.loadFields()
      if (this.mutationRevision === revision) {
        this.scheduleSnapshot()
        return revision === committed ? this.mutationRevision : -1
      }
    }
    throw new Error('Local settings changed during synchronization')
  }

  private scheduleSnapshot(): void {
    this.mutationRevision++
    if (this.snapshotTimer >= 0) {
      clearTimeout(this.snapshotTimer)
    }
    this.snapshotTimer = setTimeout(() => {
      this.snapshotTimer = -1
      this.writeSnapshot()
    }, SNAPSHOT_DEBOUNCE_MS)
  }

  private async writeSnapshot(): Promise<void> {
    if (this.store === null || this.applyingSnapshot) {
      return
    }
    try {
      const kv = await this.buildSyncKv()
      const ts = Date.now()
      kv[SNAPSHOT_TS_KEY] = ts
      await this.store.put(SNAPSHOT_TS_KEY, ts)
      await this.store.flush()
      const snapshot: Record<string, Object> = {}
      snapshot['ts'] = ts
      snapshot['kv'] = kv
      await BrowserDb.getInstance().saveSettingsSnapshot(JSON.stringify(snapshot))
    } catch (error) {
      console.error('write snapshot failed')
    }
  }

  async buildSyncKv(): Promise<Record<string, Object>> {
    const kv: Record<string, Object> = {}
    if (this.store === null) {
      return kv
    }
    for (let i = 0; i < SYNC_KEYS.length; i++) {
      const key = SYNC_KEYS[i]
      const value = await this.store.get(key, '')
      kv[key] = value as Object
    }
    return kv
  }

  private flushKey(key: string, value: preferences.ValueType): void {
    if (this.store === null) {
      return
    }
    this.store.put(key, value).catch((error: BusinessError) => {
      console.error(`settings put ${key} failed: ${error.message}`)
    })
    this.store.flush().catch((error: BusinessError) => {
      console.error(`settings flush failed: ${error.message}`)
    })
    if (SYNC_KEYS.indexOf(key) >= 0) {
      this.scheduleSnapshot()
    } else if (key === 'ruleSubscriptions') {
      this.mutationRevision++
    }
  }

  setEngineKey(key: string): void {
    this.engineKey = key
    this.flushKey('engineKey', key)
  }

  // engineKey 解析：'custom:<id>'（id=记录主键，≥1）优先按 id 匹配；
  // 兼容旧版 'custom:<下标>'（下标入列表）与单引擎时代 'custom'
  resolveCustomEngineKey(key: string): CustomEngineRec | null {
    if (key === 'custom') {
      return this.customEngines.length > 0 ? this.customEngines[0] : null
    }
    if (key.startsWith('custom:')) {
      const n = Number(key.substring('custom:'.length))
      if (!Number.isNaN(n)) {
        const byId = this.customEngines.find((rec: CustomEngineRec): boolean => rec.id === n)
        if (byId !== undefined) {
          return byId
        }
        if (n >= 0 && n < this.customEngines.length) {
          return this.customEngines[n]
        }
      }
    }
    return null
  }

  // engineKey 为 'custom:<id>' / 旧版 'custom:<下标>' / 'custom' 时返回对应模板
  activeEngineTemplate(): string {
    const rec = this.resolveCustomEngineKey(this.engineKey)
    return rec !== null ? rec.template : ''
  }

  setCustomEngineTemplate(template: string): void {
    this.customEngineTemplate = template
    this.flushKey('customEngineTemplate', template)
  }

  // 网络建议开关：searchsuggestion 位 16
  isNetworkSuggestOn(): boolean {
    return (this.searchSuggestion & 16) !== 0
  }

  setSearchSuggestion(flags: number): void {
    this.searchSuggestion = flags
    this.flushKey('searchsuggestion', flags)
  }

  setNetworkSuggest(on: boolean): void {
    const flags = on ? this.searchSuggestion | 16 : this.searchSuggestion & ~16
    this.setSearchSuggestion(flags)
  }

  // 记录主键自增：新 id = 现有最大 id + 1；返回新记录 id
  addCustomEngine(name: string, template: string): number {
    let maxId = 0
    for (const rec of this.customEngines) {
      if (rec.id > maxId) {
        maxId = rec.id
      }
    }
    const id = maxId + 1
    const next = this.customEngines.slice(0)
    next.push(new CustomEngineRec(name, template, id))
    this.customEngines = next
    this.persistCustomEngines()
    return id
  }

  updateCustomEngine(index: number, name: string, template: string): void {
    if (index < 0 || index >= this.customEngines.length) {
      return
    }
    const next = this.customEngines.slice(0)
    next[index] = new CustomEngineRec(name, template)
    this.customEngines = next
    this.persistCustomEngines()
  }

  removeCustomEngine(index: number): void {
    if (index < 0 || index >= this.customEngines.length) {
      return
    }
    const next: CustomEngineRec[] = []
    for (let i = 0; i < this.customEngines.length; i++) {
      if (i !== index) {
        next.push(this.customEngines[i])
      }
    }
    this.customEngines = next
    this.persistCustomEngines()
  }

  private persistCustomEngines(): void {
    const payload: Record<string, Object>[] = []
    for (const item of this.customEngines) {
      const entry: Record<string, Object> = {}
      entry['id'] = item.id
      entry['name'] = item.name
      entry['template'] = item.template
      payload.push(entry)
    }
    this.flushKey('customEngines', JSON.stringify(payload))
  }

  // 读取自定义引擎；旧数据无 id 时按下标+1 补齐（一次性迁移并回写）
  private parseCustomEngines(raw: string): CustomEngineRec[] {
    const result: CustomEngineRec[] = []
    let migrated = false
    try {
      const parsed = JSON.parse(raw) as Object[]
      for (let i = 0; i < parsed.length; i++) {
        const rec = parsed[i] as Record<string, Object>
        const name = rec['name']
        const template = rec['template']
        if (typeof name === 'string' && typeof template === 'string') {
          const id = rec['id']
          if (typeof id === 'number' && id >= 1) {
            result.push(new CustomEngineRec(name, template, id))
          } else {
            result.push(new CustomEngineRec(name, template, i + 1))
            migrated = true
          }
        }
      }
    } catch (error) {
      console.error('parse customEngines failed')
    }
    if (migrated && result.length > 0) {
      const payload: Record<string, Object>[] = []
      for (const item of result) {
        payload.push({ 'id': item.id, 'name': item.name, 'template': item.template })
      }
      if (this.store !== null) {
        this.store.put('customEngines', JSON.stringify(payload)).catch(() => {})
        this.store.flush().catch(() => {})
      }
    }
    return result
  }

  setAdBlockOn(on: boolean): void {
    this.adBlockOn = on
    this.flushKey('adBlockOn', on)
    this.adBlockRulesRefresh?.()
  }

  setAdBlockBuiltin(on: boolean): void {
    this.adBlockBuiltin = on
    this.flushKey('adBlockBuiltin', on)
    this.adBlockRulesRefresh?.()
  }

  setAdBlockRulesRefresh(callback: (() => void) | null): void {
    this.adBlockRulesRefresh = callback
  }

  setAutoExpandFullText(on: boolean): void {
    this.autoExpandFullText = on
    this.flushKey('autoExpandFullText', on)
  }

  addAdBlocked(count: number): void {
    this.adBlockTotal = this.adBlockTotal + count
    // ArkWeb 拦截请求拿不到响应体积，按单个广告请求平均约 20KB 估算节省流量
    this.adBlockSavedBytes = this.adBlockSavedBytes + count * AD_BLOCK_ESTIMATED_BYTES
    if (this.store !== null) {
      this.store.put('adBlockTotal', this.adBlockTotal).catch((error: BusinessError) => {
        console.error(`settings put adBlockTotal failed: ${error.message}`)
      })
      this.store.put('adBlockSavedBytes', this.adBlockSavedBytes).catch((error: BusinessError) => {
        console.error(`settings put adBlockSavedBytes failed: ${error.message}`)
      })
    }
  }

  persistAdBlockTotal(): void {
    if (this.store !== null) {
      this.store.flush().catch((error: BusinessError) => {
        console.error(`settings flush failed: ${error.message}`)
      })
    }
  }

  private isZhLocale(): boolean {
    // 系统语言判定（i18n.System.getSystemLanguage）
    return i18n.System.getSystemLanguage().startsWith('zh')
  }

  private parseRuleSubs(raw: string): RuleSubEntry[] {
    const result: RuleSubEntry[] = []
    for (let i = 0; i < RULE_SUB_PRESETS.length; i++) {
      const p = RULE_SUB_PRESETS[i]
      result.push(new RuleSubEntry(p.key, p.name, p.url, p.enabled, p.ruleCount, p.lastUpdate, p.isPreset))
    }
    if (raw === '') {
      // 首次启动 Easylist 恒选，中文环境追加 easylistchina
      for (let i = 0; i < result.length; i++) {
        if (result[i].key === 'easylist') {
          result[i].enabled = true
        }
        if (result[i].key === 'easylistchina' && this.isZhLocale()) {
          result[i].enabled = true
        }
      }
      return result
    }
    try {
      const arr = JSON.parse(raw) as Object[]
      for (let i = 0; i < arr.length; i++) {
        const obj = arr[i] as Record<string, Object>
        const key = obj['key']
        if (typeof key !== 'string') {
          continue
        }
        const name = typeof obj['name'] === 'string' ? obj['name'] as string : ''
        const url = typeof obj['url'] === 'string' ? obj['url'] as string : ''
        const enabled = typeof obj['enabled'] === 'boolean' ? obj['enabled'] as boolean : false
        const ruleCount = typeof obj['ruleCount'] === 'number' ? obj['ruleCount'] as number : 0
        const lastUpdate = typeof obj['lastUpdate'] === 'number' ? obj['lastUpdate'] as number : 0
        const isPreset = typeof obj['isPreset'] === 'boolean' ? obj['isPreset'] as boolean : false
        const existing = result.find((s: RuleSubEntry): boolean => s.key === key)
        if (existing !== undefined) {
          existing.enabled = enabled
          existing.ruleCount = ruleCount
          existing.lastUpdate = lastUpdate
        } else {
          result.push(new RuleSubEntry(key, name, url, enabled, ruleCount, lastUpdate, isPreset))
        }
      }
    } catch (error) {
      console.error('parse ruleSubscriptions failed')
    }
    return result
  }

  saveRuleSubs(): void {
    const payload = this.ruleSubscriptions.map((s: RuleSubEntry): Record<string, Object> => {
      return { 'key': s.key, 'name': s.name, 'url': s.url, 'enabled': s.enabled, 'ruleCount': s.ruleCount, 'lastUpdate': s.lastUpdate, 'isPreset': s.isPreset } as Record<string, Object>
    })
    this.flushKey('ruleSubscriptions', JSON.stringify(payload))
  }

  // 单条开关切换。
  // ArkUI 侧 ForEach 靠数组引用变更感知列表刷新，故按 updateRuleSubEntry 同样方式重建数组，
  // 不原地改属性（原地写不触发 ForEach 重建，会留下陈旧条目导致后续点击失效）。
  setRuleSubEnabled(key: string, enabled: boolean): void {
    const next: RuleSubEntry[] = []
    let changed = false
    for (let i = 0; i < this.ruleSubscriptions.length; i++) {
      const sub = this.ruleSubscriptions[i]
      if (sub.key === key && sub.enabled !== enabled) {
        next.push(new RuleSubEntry(sub.key, sub.name, sub.url, enabled, sub.ruleCount, sub.lastUpdate, sub.isPreset))
        changed = true
      } else {
        next.push(sub)
      }
    }
    if (changed) {
      this.ruleSubscriptions = next
      this.saveRuleSubs()
    }
  }

  updateRuleSubEntry(key: string, ruleCount: number, lastUpdate: number): void {
    const next: RuleSubEntry[] = []
    let changed = false
    for (let i = 0; i < this.ruleSubscriptions.length; i++) {
      const sub = this.ruleSubscriptions[i]
      if (sub.key === key) {
        next.push(new RuleSubEntry(sub.key, sub.name, sub.url, sub.enabled, ruleCount, lastUpdate, sub.isPreset))
        changed = true
      } else {
        next.push(sub)
      }
    }
    if (changed) {
      this.ruleSubscriptions = next
      this.saveRuleSubs()
    }
  }

  addRuleSub(name: string, url: string): void {
    this.ruleSubscriptions.push(new RuleSubEntry(`c${Date.now()}`, name, url, false, 0, 0, false))
    this.saveRuleSubs()
  }

  removeRuleSub(key: string): void {
    const next: RuleSubEntry[] = []
    for (let i = 0; i < this.ruleSubscriptions.length; i++) {
      if (this.ruleSubscriptions[i].key !== key) {
        next.push(this.ruleSubscriptions[i])
      }
    }
    this.ruleSubscriptions = next
    this.saveRuleSubs()
  }

  setRuleAutoUpdate(days: number): void {
    this.ruleAutoUpdate = days
    this.flushKey('ruleAutoUpdate', days)
  }

  setTextZoom(zoom: number): void {
    this.textZoom = zoom
    this.flushKey('textZoom', zoom)
  }

  setNightFilter(value: number): void {
    const boundedValue = Math.max(0, Math.min(255, Math.round(value)))
    this.nightFilter = boundedValue
    this.flushKey('nightFilter', boundedValue)
    this.notifyNightChanged()
  }

  setNightCss(on: boolean): void {
    this.nightCss = on
    this.flushKey('nightCss', on)
    this.notifyNightChanged()
  }

  setReaderConfirm(on: boolean): void {
    this.readerConfirm = on
    this.flushKey('readerConfirm', on)
  }

  setReaderTheme(theme: number): void {
    this.readerTheme = theme
    this.flushKey('readerTheme', theme)
  }

  setReaderFontSize(size: number): void {
    this.readerFontSize = size
    this.flushKey('readerFontSize', size)
  }

  setReaderCustomCss(css: string): void {
    this.readerCustomCss = css
    this.flushKey('readerCustomCss', css)
  }

  setAppLayout(layout: number): void {
    this.appLayout = layout
    this.flushKey('appLayout', layout)
  }

  setToolbarAutoHide(mode: number): void {
    this.toolbarAutoHide = mode
    this.flushKey('toolbarAutoHide', mode)
  }

  setTabBarEnabled(on: boolean): void {
    this.tabBarEnabled = on
    this.flushKey('tabBarEnabled', on)
  }

  setSearchToolbarEnabled(on: boolean): void {
    this.searchToolbarEnabled = on
    this.flushKey('searchToolbarEnabled', on)
  }

  // 按配置串中 ID 的首次出现位置排序，未登记的引擎保持相对顺序。
  orderedToolbarEngines(engines: SearchEngineDef[]): SearchEngineDef[] {
    const all = engines.slice()
    for (let i = 0; i < this.customEngines.length; i++) {
      const entry = this.customEngines[i]
      all.push(new SearchEngineDef(`custom:${entry.id}`, entry.name, entry.template, entry.id))
    }
    const order = this.searchToolbarOrder
    const rank = (engine: SearchEngineDef): number => {
      const idx = order.indexOf(String(engine.id))
      return idx >= 0 ? idx : Number.MAX_SAFE_INTEGER
    }
    all.sort((a: SearchEngineDef, b: SearchEngineDef): number => rank(a) - rank(b))
    return all
  }

  setSearchToolbarOrder(order: string): void {
    this.searchToolbarOrder = order
    this.flushKey('searchToolbarOrder', order)
  }

  // 旧版 order/disabled 存引擎 key（'baidu'、'custom:0'），新版存 int id 逗号串；
  // 逐 token 迁移：内置 key→负 id、'custom:<下标>'→下标+1；纯数字 token 原样保留
  private async migrateEngineIdList(raw: string, key: string, defaultValue: string = ''): Promise<string> {
    if (raw === '' || raw === defaultValue) {
      return raw
    }
    const tokens = raw.split(',')
    const out: string[] = []
    let changed = false
    for (let i = 0; i < tokens.length; i++) {
      const token = tokens[i]
      if (/^-?\d+$/.test(token)) {
        out.push(token)
        continue
      }
      changed = true
      const id = builtinEngineId(token)
      if (id !== null) {
        out.push(String(id))
        continue
      }
      if (token.startsWith('custom:')) {
        const n = Number(token.substring('custom:'.length))
        if (!Number.isNaN(n) && n >= 0) {
          out.push(String(n + 1))
        }
      }
    }
    const result = out.join(',')
    if (changed && this.store !== null) {
      this.store.put(key, result).catch(() => {
      })
      this.store.flush().catch(() => {
      })
    }
    return result
  }

  setSearchToolbarDisabled(disabled: string): void {
    this.searchToolbarDisabled = disabled
    this.flushKey('searchToolbarDisabled', disabled)
  }

  setAddressBarContent(mode: number): void {
    this.addressBarContent = mode
    this.flushKey('addressBarContent', mode)
  }

  setToolbarColorAdapt(on: boolean): void {
    this.toolbarColorAdapt = on
    this.flushKey('toolbarColorAdapt', on)
  }

  // 工具栏和设置页分别以 tabs 和 tab 标识标签按钮。
  toolbarButtonAction(target: string, tabId: string = 'tab'): number | undefined {
    if (target === 'back') {
      return this.keyback
    }
    if (target === 'forward') {
      return this.keyforward
    }
    if (target === 'home') {
      return this.keyhome
    }
    if (target === tabId) {
      return this.keytab
    }
    return target === 'menu' ? this.keymenu : undefined
  }

  toolbarGestureAction(target: string): number | undefined {
    if (target === 'swipe0') {
      return this.gesturetoolbarleft
    }
    if (target === 'swipe1') {
      return this.gesturetoolbarright
    }
    return this.toolbarButtonAction(target)
  }

  // 工具栏按钮长按动作写入
  setToolbarKey(target: string, action: number): void {
    if (target === 'back') {
      this.keyback = action
      this.flushKey('keyback', action)
    } else if (target === 'forward') {
      this.keyforward = action
      this.flushKey('keyforward', action)
    } else if (target === 'home') {
      this.keyhome = action
      this.flushKey('keyhome', action)
    } else if (target === 'tab') {
      this.keytab = action
      this.flushKey('keytab', action)
    } else if (target === 'menu') {
      this.keymenu = action
      this.flushKey('keymenu', action)
    }
  }

  // 工具栏横滑方向动作写入（0=左滑 1=右滑）
  setGestureToolbar(side: number, action: number): void {
    if (side === 0) {
      this.gesturetoolbarleft = action
      this.flushKey('gesturetoolbarleft', action)
    } else {
      this.gesturetoolbarright = action
      this.flushKey('gesturetoolbarright', action)
    }
  }

  // 悬浮球四向动作写入（0=左 1=右 2=上 3=下；
  // 对应键 fableftaction/fabrightaction/fabupaction/fabdownaction）
  setFabAction(dir: number, action: number): void {
    if (dir === 0) {
      this.fableftaction = action
      this.flushKey('fableftaction', action)
    } else if (dir === 1) {
      this.fabrightaction = action
      this.flushKey('fabrightaction', action)
    } else if (dir === 2) {
      this.fabupaction = action
      this.flushKey('fabupaction', action)
    } else if (dir === 4) {
      this.fabmiddleaction = action
      this.flushKey('fabmiddleaction', action)
    } else {
      this.fabdownaction = action
      this.flushKey('fabdownaction', action)
    }
  }

  setUaMode(mode: number): void {
    this.uaMode = mode
    this.flushKey('uaMode', mode)
  }

  setCustomUa(ua: string): void {
    this.customUa = ua
    this.flushKey('customUa', ua)
  }

  clipboardPolicyLabel(): string {
    if (this.clipboardState === 3) {
      return '优先询问'
    }
    return this.clipboardState === 2 ? '已禁止' : '允许'
  }

  openAppPolicyLabel(): string {
    if (this.openAppState === 3) {
      return '优先询问'
    }
    return this.openAppState === 2 ? '已禁止' : '允许'
  }

  imagePolicyLabel(): string {
    if (this.wifiOnlyImages) {
      return '仅在 Wi-Fi 连接时允许'
    }
    return this.noImage ? '已禁止' : '允许'
  }

  uaLabel(): string {
    if (this.uaKey === 'custom') {
      return '自定义'
    }
    const def = uaByKey(this.uaKey)
    return def !== null ? def.label : '默认'
  }

  setUaKey(key: string): void {
    this.uaKey = key
    this.flushKey('uaKey', key)
  }

  setDesktopUaKey(key: string): void {
    this.desktopUaKey = key
    this.flushKey('desktopUaKey', key)
  }

  setDesktopCustomUa(ua: string): void {
    this.desktopCustomUa = ua
    this.flushKey('desktopCustomUa', ua)
  }

  setSimplifyUa(on: boolean): void {
    this.simplifyUa = on
    this.flushKey('simplifyUa', on)
  }

  saveCustomUaEntry(entry: CustomUaEntry): void {
    const next: CustomUaEntry[] = []
    let replaced = false
    for (let i = 0; i < this.customUaList.length; i++) {
      if (this.customUaList[i].title === entry.title) {
        next.push(entry)
        replaced = true
      } else {
        next.push(this.customUaList[i])
      }
    }
    if (!replaced) {
      next.push(entry)
    }
    this.customUaList = next
    this.persistCustomUaList()
  }

  removeCustomUaEntry(title: string): void {
    const next: CustomUaEntry[] = []
    for (let i = 0; i < this.customUaList.length; i++) {
      if (this.customUaList[i].title !== title) {
        next.push(this.customUaList[i])
      }
    }
    this.customUaList = next
    this.persistCustomUaList()
  }

  private persistCustomUaList(): void {
    const payload: Record<string, Object>[] = []
    for (let i = 0; i < this.customUaList.length; i++) {
      const entry: Record<string, Object> = {}
      entry['title'] = this.customUaList[i].title
      entry['ua'] = this.customUaList[i].ua
      payload.push(entry)
    }
    this.flushKey('customUaList', JSON.stringify(payload))
  }

  private parseCustomUaList(raw: string): CustomUaEntry[] {
    const result: CustomUaEntry[] = []
    try {
      const parsed = JSON.parse(raw) as Object[]
      for (let i = 0; i < parsed.length; i++) {
        const element = parsed[i] as Record<string, Object>
        const item = CustomUaEntry.fromJson(element)
        if (item !== null) {
          result.push(item)
        }
      }
    } catch (error) {
      console.error('parse customUaList failed')
    }
    return result
  }

  setNoImage(on: boolean): void {
    this.noImage = on
    this.flushKey('noImage', on)
  }

  setRestoreTabsMode(mode: number): void {
    this.restoreTabsMode = mode
    this.flushKey('restoreclosedtabs', mode)
  }

  setHomepageMode(mode: number): void {
    this.homepageMode = mode
    this.flushKey('homepageMode', mode)
  }

  setHomeUrl(url: string): void {
    this.homeUrl = url
    this.flushKey('homeUrl', url)
  }

  setRuleSubUrl(url: string): void {
    this.ruleSubUrl = url
    this.flushKey('ruleSubUrl', url)
  }

  setScriptEnabled(on: boolean): void {
    this.scriptEnabled = on
    this.flushKey('scriptEnabled', on)
  }

  // 网站设定 JavaScript 全局默认
  setJsEnabled(on: boolean): void {
    this.jsEnabled = on
    this.flushKey('jsEnabled', on)
  }

  // ---- 网站设定全局态 setters（webflag 位映射见字段注释）----

  // Cookies bit8192
  setCookiesEnabled(on: boolean): void {
    this.cookiesEnabled = on
    this.flushKey('cookiesEnabled', on)
  }

  // bit16384 清位 = 拦截第三方（置位 = 允许第三方）
  setCookiesBlockThirdParty(on: boolean): void {
    this.cookiesBlockThirdParty = on
    this.flushKey('cookiesBlockThirdParty', on)
  }

  // bit32768（置位 = 优先询问）
  setPopupAskFirst(on: boolean): void {
    this.popupAskFirst = on
    this.flushKey('popupAskFirst', on)
  }

  // bit262144 = 优先询问、bit131072 = 已禁止
  setClipboardState(state: number): void {
    this.clipboardState = state
    this.flushKey('clipboardState', state)
  }

  // bit67108864 = 优先询问、bit33554432 = 已禁止
  setOpenAppState(state: number): void {
    this.openAppState = state
    this.flushKey('openAppState', state)
  }

  // bit2 置位 = 优先询问
  setGeoAskFirst(on: boolean): void {
    this.geoAskFirst = on
    this.flushKey('geoAskFirst', on)
  }

  // bit8388608 置位 = 优先询问
  setCameraAskFirst(on: boolean): void {
    this.cameraAskFirst = on
    this.flushKey('cameraAskFirst', on)
  }

  // bit16777216 置位 = 优先询问
  setMicAskFirst(on: boolean): void {
    this.micAskFirst = on
    this.flushKey('micAskFirst', on)
  }

  // bit134217728（置位 = 优先询问）
  setRedirectAskFirst(on: boolean): void {
    this.redirectAskFirst = on
    this.flushKey('redirectAskFirst', on)
  }

  // bit512
  setBackReloadEnabled(on: boolean): void {
    this.backReloadEnabled = on
    this.flushKey('backReloadEnabled', on)
  }

  // 存储 int(clamp(speed,0.25,5)*100)
  setReadAloudSpeed(speed: number): void {
    const clamped = Math.max(0.25, Math.min(5.0, speed))
    this.readAloudSpeed = clamped
    this.flushKey('readaloudspeed', Math.round(clamped * 100))
  }

  setDoNotTrack(on: boolean): void {
    this.doNotTrack = on
    this.flushKey('doNotTrack', on)
  }

  setDisableWebRtc(on: boolean): void {
    this.disableWebRtc = on
    this.flushKey('disableWebRtc', on)
  }

  setDoNotSell(on: boolean): void {
    this.doNotSell = on
    this.flushKey('doNotSell', on)
  }

  setPrivacyProxy(on: boolean): void {
    this.privacyProxy = on
    this.flushKey('privacyProxy', on)
  }

  setAutoSniffButton(on: boolean): void {
    this.autoSniffButton = on
    this.flushKey('autoSniffButton', on)
  }

  setAllowDebugWeb(on: boolean): void {
    this.allowDebugWeb = on
    this.flushKey('allowDebugWeb', on)
  }

  toggleSslWarning(bit: number): void {
    if (this.store === null || (bit & SSL_SUPPORTED_MASK) !== bit || bit <= 0 || (bit & (bit - 1)) !== 0) {
      return
    }
    const next = this.sslWarningMask ^ bit
    try {
      this.store.putSync('ignoredsslwarning', next)
      this.store.flushSync()
      this.sslWarningMask = next
    } catch {
      console.error('Failed to persist certificate warning preferences')
    }
  }

  setLogFileEnabled(on: boolean): void {
    this.logFileEnabled = on
    this.flushKey('logFileEnabled', on)
  }

  setLogFileVerbose(on: boolean): void {
    this.logFileVerbose = on
    this.flushKey('logFileVerbose', on)
  }

  setFoldAutoPcMode(on: boolean): void {
    this.foldAutoPcMode = on
    this.flushKey('foldAutoPcMode', on)
  }

  setFoldPcModeCurrentPage(on: boolean): void {
    this.foldPcModeCurrentPage = on
    this.flushKey('foldPcModeCurrentPage', on)
  }

  setFoldAutoClosePcMode(on: boolean): void {
    this.foldAutoClosePcMode = on
    this.flushKey('foldAutoClosePcMode', on)
  }

  setHomeBgColor(color: string): void {
    this.homeBgColor = color
    this.flushKey('homeBgColor', color)
  }

  setHomeBgImage(uri: string): void {
    this.homeBgImage = uri
    this.flushKey('homeBgImage', uri)
  }

  setHomeLogoImage(uri: string): void {
    this.homeLogoImage = uri
    this.flushKey('homeLogoImage', uri)
  }

  setHomeLogoHtml(html: string): void {
    this.homeLogoHtml = html
    this.flushKey('homeLogoHtml', html)
  }

  setHomeBgOpacity(pct: number): void {
    this.homeBgOpacity = pct
    this.flushKey('homeBgOpacity', pct)
  }

  setHomeThemeColor(color: string): void {
    this.homeThemeColor = color
    this.flushKey('homeThemeColor', color)
  }

  // 清除网站图标缓存：递增代数使主页收藏的 favicon URL 变化，强制重新下载
  bumpIconEpoch(): void {
    this.homeIconEpoch = this.homeIconEpoch + 1
    this.flushKey('homeIconEpoch', this.homeIconEpoch)
  }

  setHomeLogoWidth(value: number): void {
    this.homeLogoWidth = value
    this.flushKey('homeLogoWidth', value)
  }

  setHomeLogoHeight(value: number): void {
    this.homeLogoHeight = value
    this.flushKey('homeLogoHeight', value)
  }

  setHomeLogoCorner(pct: number): void {
    this.homeLogoCorner = pct
    this.flushKey('homeLogoCorner', pct)
  }

  setHomeFavWidth(value: number): void {
    this.homeFavWidth = value
    this.flushKey('homeFavWidth', value)
  }

  setHomeFavHeight(value: number): void {
    this.homeFavHeight = value
    this.flushKey('homeFavHeight', value)
  }

  setHomeLogoText(text: string): void {
    const value = text.trim() !== '' ? text : 'UIA'
    this.homeLogoText = value
    this.flushKey('homeLogoText', value)
  }

  setHomeLogoType(index: number): void {
    this.homeLogoType = index
    this.flushKey('homeLogoType', index)
  }

  setHomeLogoSize(px: number): void {
    this.homeLogoSize = px
    this.flushKey('homeLogoSize', px)
  }

  setHomeLogoStyle(index: number): void {
    this.homeLogoStyle = index
    this.flushKey('homeLogoStyle', index)
  }

  setHomePillCorner(pct: number): void {
    this.homePillCorner = pct
    this.flushKey('homePillCorner', pct)
  }

  setHomePillOpacity(pct: number): void {
    this.homePillOpacity = pct
    this.flushKey('homePillOpacity', pct)
  }

  setHomePillStrokeWidth(px: number): void {
    this.homePillStrokeWidth = px
    this.flushKey('homePillStrokeWidth', px)
  }

  setHomePillStrokeOpacity(pct: number): void {
    this.homePillStrokeOpacity = pct
    this.flushKey('homePillStrokeOpacity', pct)
  }

  setHomePillStyle(index: number): void {
    this.homePillStyle = index
    this.flushKey('homePillStyle', index)
  }

  setHomeFavCorner(pct: number): void {
    this.homeFavCorner = pct
    this.flushKey('homeFavCorner', pct)
  }

  setHomeFavShadow(index: number): void {
    this.homeFavShadow = index
    this.flushKey('homeFavShadow', index)
  }

  setHomeFavIconStyle(index: number): void {
    this.homeFavIconStyle = index
    this.flushKey('homeFavIconStyle', index)
  }

  setHomeAdvEffect(index: number): void {
    this.homeAdvEffect = index
    this.flushKey('homeAdvEffect', index)
  }

  setHomeAdvArea(index: number): void {
    this.homeAdvArea = index
    this.flushKey('homeAdvArea', index)
  }

  setHomeSearchPosition(index: number): void {
    this.homeSearchPosition = index
    this.flushKey('homeSearchPosition', index)
  }

  setReaderAuto(on: boolean): void {
    this.readerAuto = on
    this.flushKey('readerAuto', on)
  }

  setCustomCss(css: string): void {
    this.customCss = css
    this.flushKey('customCss', css)
  }

  // 语言切换：i18n.System.setAppPreferredLanguage(language)
  // （@kit.LocalizationKit，API 11+，见官方《应用偏好语言》指南与 js-apis-i18n）
  //   0 = 跟随系统 → 'default'（清除应用偏好语言，跟随系统语言，冷启动生效）
  //   1 = 简体中文 → 'zh-Hans'（官方指南示例值）
  //   2 = English  → 'en-Latn-US'（官方 FAQ/系统语言列表示例值；资源目录为 en_US）
  // 写入失败不影响持久化（try/catch 包裹），仍需重启生效，保留 confirmRestart 流程
  setAppLanguage(index: number): void {
    this.appLanguage = index
    this.flushKey('appLanguage', index)
    let language: string = 'default'
    if (index === 1) {
      language = 'zh-Hans'
    } else if (index === 2) {
      language = 'en-Latn-US'
    }
    try {
      i18n.System.setAppPreferredLanguage(language)
    } catch (error) {
      const err = error as BusinessError
      console.error(`setAppPreferredLanguage failed: ${err.code} ${err.message}`)
    }
  }

  setMenuHidden(list: string[]): void {
    this.menuHidden = list
    this.flushKey('menuHidden', JSON.stringify(list))
  }

  setMenuOrder(list: string[]): void {
    this.menuOrder = list
    this.menuOrderInitialized = true
    this.flushKey('menuOrder', JSON.stringify(list))
  }

  setMenuLayout(order: string[], hidden: string[]): Promise<void> {
    this.menuOrder = order
    this.menuHidden = hidden
    this.menuOrderInitialized = true
    const write = this.menuLayoutWrite.catch(() => {}).then(async (): Promise<void> => {
      if (this.store === null) {
        return
      }
      await this.store.put('menuOrder', JSON.stringify(order))
      await this.store.put('menuHidden', JSON.stringify(hidden))
      await this.store.flush()
      await this.writeSnapshot()
    })
    this.menuLayoutWrite = write
    return write
  }

  setLongPressHidden(list: string[]): void {
    this.longPressHidden = list
    this.flushKey('longPressHidden', JSON.stringify(list))
  }

  setToolbarHidden(list: string[]): void {
    this.toolbarHidden = list
    this.flushKey('toolbarHidden', JSON.stringify(list))
  }

  setScriptAutoUpdate(days: number): void {
    this.scriptAutoUpdate = days
    this.flushKey('scriptautoupdate', days)
  }

  markScriptsUpdated(): void {
    this.lastScriptUpdate = Date.now()
    this.flushKey('lastScriptUpdate', this.lastScriptUpdate)
  }

  // 键名 aibackend
  setAiBackend(id: string): void {
    this.aiBackend = id
    this.flushKey('aibackend', id)
  }

  // 键名 aimodel
  setAiModel(model: string): void {
    this.aiModel = model
    this.flushKey('aimodel', model)
  }

  setSyncMode(mode: string): void {
    this.syncMode = mode
    this.flushKey('syncMode', mode)
  }

  setWebdavUrl(url: string): void {
    this.webdavUrl = url
    this.flushKey('webdavUrl', url)
  }

  setWebdavUser(user: string): void {
    this.webdavUser = user
    this.flushKey('webdavUser', user)
  }

  setWebdavPwd(pwd: string): void {
    this.webdavPwd = pwd
    // 加密存储：不落 preferences，仅 Asset Store。
    SecureStore.put(SecureStore.ALIAS_WEBDAV_PWD, pwd)
  }

  setWebdavPath(path: string): void {
    this.webdavPath = path
    this.flushKey('webdavPath', path)
  }

  setWebdavDigestAuth(enabled: boolean): void {
    this.webdavDigestAuth = enabled
    this.flushKey('webdavDigestAuth', enabled)
  }

  setWebdavAutoSync(enabled: boolean): void {
    this.webdavAutoSync = enabled
    this.flushKey('webdavAutoSync', enabled)
  }

  setWebdavSyncFlags(flags: number): void {
    this.webdavSyncFlags = flags
    this.flushKey('webdavSyncFlags', flags)
  }

  setWebdavLastSyncTime(time: number): void {
    this.webdavLastSyncTime = time
    this.flushKey('webdavLastSyncTime', time)
  }

  readWebDavSyncState(): Record<string, number> {
    const state: Record<string, number> = {}
    state['bookmarks'] = this.webdavBookmarkPushTime
    state['favorites'] = this.webdavFavoritePushTime
    state['settings'] = this.webdavSettingsPushTime
    return state
  }

  writeWebDavSyncState(bookmarks: number, favorites: number, settings: number): void {
    this.webdavBookmarkPushTime = bookmarks
    this.webdavFavoritePushTime = favorites
    this.webdavSettingsPushTime = settings
    this.flushKey('webdavBookmarkPushTime', bookmarks)
    this.flushKey('webdavFavoritePushTime', favorites)
    this.flushKey('webdavSettingsPushTime', settings)
  }

  setOrientation(value: number): void {
    this.orientation = value
    // 标记已是 1..4 语义，避免 loadFields 旧枚举迁移误转（0/1/2 → 1/3/4）
    this.flushKey('orientationV2', 1)
    this.flushKey('orientation', value)
  }

  setDownloadDir(dir: string): void {
    this.downloadDir = dir
    this.flushKey('downloadDir', dir)
  }

  setVideoPlayer(value: string): void {
    this.videoPlayer = value
    this.flushKey('videoPlayer', value)
  }

  setDlManager(value: string): void {
    this.dlManager = value
    this.flushKey('dlManager', value)
  }

  setClearOnExit(mask: number): void {
    this.clearOnExit = mask
    this.flushKey('clearOnExit', mask)
  }

  setVolumePageFlip(on: boolean): void {
    this.volumePageFlip = on
    this.flushKey('volumePageFlip', on)
  }

  setSwipeSwitchTab(on: boolean): void {
    this.swipeSwitchTab = on
    this.flushKey('swipeSwitchTab', on)
  }

  // appflag bit128
  setVideoGesture(on: boolean): void {
    this.videoGesture = on
    this.flushKey('videoGesture', on)
  }

  // 视频手势细分位掩码
  setVideoGestureFlags(flags: number): void {
    this.videoGestureFlags = flags
    this.flushKey('videoGestureFlags', flags)
  }

  setVideoOrientation(value: number): void {
    this.videoOrientation = value
    this.flushKey('videoorientation', value)
  }

  // 键名 uifont
  setUiFont(name: string): void {
    this.uiFont = name
    this.flushKey('uifont', name)
  }

  setUndoCloseToast(on: boolean): void {
    this.undoCloseToast = on
    this.flushKey('undoCloseToast', on)
  }

  setFullScreen(on: boolean): void {
    this.fullScreen = on
    this.flushKey('fullScreen', on)
  }

  setGameMode(on: boolean): void {
    this.gameMode = on
    this.flushKey('gameMode', on)
  }

  setWifiOnlyImages(on: boolean): void {
    this.wifiOnlyImages = on
    this.flushKey('wifiOnlyImages', on)
  }

  setClearData2(flags: number): void {
    this.clearData2 = flags
    this.flushKey('cleardata2', flags)
  }

  // labflag 位1 = 设置根页「实验」入口（五连点切换）
  isLabEntryVisible(): boolean {
    return (this.labFlag & 1) !== 0
  }

  // labflag 位2 = 模糊效果开关
  isBlurEffect(): boolean {
    return (this.labFlag & 2) !== 0
  }

  setLabFlag(flags: number): void {
    this.labFlag = flags
    this.flushKey('labflag', flags)
  }

  setBlurEffect(on: boolean): void {
    this.setLabFlag(on ? (this.labFlag | 2) : (this.labFlag & ~2))
  }

  @Trace settingsBackgroundVisible: boolean = false

  // labflag 位4 = 实验页「在设置中显示背景」开关
  isShowSettingsBackground(): boolean {
    return (this.labFlag & 4) !== 0
  }

  refreshSettingsBackgroundVisible(): void {
    this.settingsBackgroundVisible = this.isShowSettingsBackground()
  }

  setShowSettingsBackground(on: boolean): void {
    this.setLabFlag(on ? (this.labFlag | 4) : (this.labFlag & ~4))
  }

  // 键名 skin
  setSkin(name: string): void {
    if (this.store !== null) {
      this.store.putSync('skin', name)
      this.store.flushSync()
    }
    this.skin = name
    this.scheduleSnapshot()
  }

  resetHomeStyle(): void {
    this.setHomeBgColor('')
    this.setHomeBgImage('')
    this.setHomeLogoText('UIA')
    this.setHomeLogoType(0)
    this.setHomeLogoSize(28)
    this.setHomeLogoStyle(1)
    // 默认位域：宽 50、高 0、圆角 72、字体 28、粗体
    this.setHomeLogoWidth(0)
    this.setHomeLogoHeight(72)
    this.setHomeLogoCorner(50)
    this.setHomeLogoImage('')
    this.setHomeLogoHtml('')
    // searchinfo 缺省 0x260064：圆角 100 + 透明底（与字段声明处缺省一致）
    this.setHomePillCorner(100)
    this.setHomePillOpacity(0)
    this.setHomePillStrokeWidth(1)
    this.setHomePillStrokeOpacity(24)
    this.setHomePillStyle(0)
    this.setHomeFavCorner(100)
    this.setHomeFavShadow(0)
    this.setHomeFavWidth(46)
    this.setHomeFavHeight(0)
    this.setHomeFavIconStyle(0)
    this.setHomeBgOpacity(0)
    this.setHomeThemeColor('')
    this.setCustomCss('')
    this.setHomeAdvEffect(0)
    this.setHomeAdvArea(0)
    this.setHomeSearchPosition(0)
  }

  siteDesktopEnabled(host: string): boolean {
    const site = this.getSiteSetting(host)
    if (site !== null && site.enabled && site.desktopMode !== SITE_MODE_DEFAULT) {
      return site.desktopMode === SITE_MODE_ON
    }
    return this.desktopAllSites === 1
  }

  siteJavaScriptEnabled(host: string): boolean {
    const site = this.getSiteSetting(host)
    if (site !== null && site.enabled && site.javaScriptMode !== SITE_MODE_DEFAULT) {
      return site.javaScriptMode === SITE_MODE_ON
    }
    return this.jsEnabled
  }

  siteImagesEnabled(host: string, onWifi: boolean): boolean {
    const site = this.getSiteSetting(host)
    if (site !== null && site.enabled && site.imageMode !== SITE_MODE_DEFAULT) {
      return site.imageMode === SITE_MODE_ON
    }
    if (this.wifiOnlyImages) {
      return onWifi
    }
    return !this.noImage
  }

  siteAdBlockEnabled(host: string): boolean {
    if (skipsAdBlocking(host)) {
      return false
    }
    const site = this.getSiteSetting(host)
    if (site !== null && site.enabled && site.adBlockMode !== SITE_MODE_DEFAULT) {
      return site.adBlockMode === SITE_MODE_ON
    }
    return this.adBlockOn
  }

  // 该页是否隐身：未启用站点条目 → 全局隐身态；启用 → 取站点覆盖。
  // 全局隐身位不在 AppSettings（由 TabStore.sessionIncognito 承载），故由调用方传入。
  siteIncognitoEnabled(host: string, globalIncognito: boolean): boolean {
    const site = this.getSiteSetting(host)
    if (site === null || !site.enabled) {
      return globalIncognito
    }
    if (site.incognitoMode === SITE_MODE_ON) {
      return true
    }
    if (site.incognitoMode === SITE_MODE_OFF) {
      return false
    }
    return globalIncognito
  }

  // 该页是否「返回不重载」（返回时走「插历史项 + loadUrl」的短路）
  //   未启用站点条目 → 全局 backReloadEnabled；启用 → 取站点覆盖
  siteBackReloadAllowed(host: string): boolean {
    const globalAllow = this.backReloadEnabled
    const site = this.getSiteSetting(host)
    if (site === null || !site.enabled) {
      return globalAllow
    }
    if (site.backReloadMode === SITE_MODE_ON) {
      return true
    }
    if (site.backReloadMode === SITE_MODE_OFF) {
      return false
    }
    return globalAllow
  }

  // 站点剪贴板三态（1 允许 / 2 禁止 / 3 优先询问）
  siteClipboardMode(host: string): number {
    const site = this.getSiteSetting(host)
    if (site !== null && site.enabled && site.clipboardMode !== SITE_MODE_DEFAULT) {
      return site.clipboardMode
    }
    return this.clipboardState
  }

  // 该页是否允许重定向到任何页面。
  // 全局「允许」= 不勾「优先询问」；站点条目未启用取全局；
  // 站点三态：允许(1) → true；询问(2)/关闭 → false；跟随全局(0) → 取全局。
  siteRedirectAllowed(host: string): boolean {
    // 全局「允许」= 不勾「优先询问」
    const globalAllow = !this.redirectAskFirst
    const site = this.getSiteSetting(host)
    if (site === null || !site.enabled) {
      return globalAllow
    }
    if (site.redirectMode === SITE_MODE_ON) {
      return true
    }
    if (site.redirectMode === SITE_MODE_OFF || site.redirectMode === SITE_PERM_ASK) {
      return false
    }
    // SITE_MODE_DEFAULT：跟随全局
    return globalAllow
  }

  // 站点 UA 选取：
  //   启用站点配置且已指定 UA 时，优先使用站点预设或自定义内容。
  //   否则回落到桌面模式 UA / 全局 uaKey。
  uaForHost(host: string): string | null {
    const site = this.getSiteSetting(host)
    if (site !== null && site.enabled && site.uaMode !== '') {
      let siteUa: string | null = null
      if (site.uaMode === 'custom') {
        siteUa = site.customUa !== '' ? site.customUa : null
      } else {
        const def = uaByKey(site.uaMode)
        siteUa = def !== null && def.ua !== '' ? def.ua : null
      }
      if (siteUa !== null) {
        return this.simplifyUa ? simplifyUaString(siteUa) : siteUa
      }
      // 站点选了「默认」：回落系统 UA，不与全局叠加
      return null
    }
    const desktop = this.siteDesktopEnabled(host)
    if (desktop) {
      // 电脑模式 UA 可选内置 {默认, Chrome(PC), IE11(PC), macOS} 或自定义
      let ua: string | null = null
      if (this.desktopUaKey === 'custom') {
        ua = this.desktopCustomUa !== '' ? this.desktopCustomUa : null
      } else {
        const globalDef = uaByKey(this.desktopUaKey)
        ua = globalDef !== null && globalDef.ua !== '' ? globalDef.ua : null
      }
      if (ua === null) {
        return null
      }
      if (this.simplifyUa) {
        return simplifyUaString(ua)
      }
      return ua
    }
    let key = this.uaKey
    let ua: string | null = null
    if (key === 'custom') {
      ua = this.customUa !== '' ? this.customUa : null
    } else {
      const def = uaByKey(key)
      // uachoice=0 → null 表示用系统 WebView 默认 UA
      ua = def !== null && def.ua !== '' ? def.ua : null
    }
    if (ua === null) {
      return null
    }
    if (this.simplifyUa) {
      return simplifyUaString(ua)
    }
    return ua
  }

  addSearchHistory(query: string): void {
    const text = query.trim()
    if (text === '') {
      return
    }
    const next: string[] = [text]
    for (let i = 0; i < this.searchHistory.length; i++) {
      if (this.searchHistory[i] !== text && next.length < 20) {
        next.push(this.searchHistory[i])
      }
    }
    this.searchHistory = next
    this.flushKey('searchHistory', JSON.stringify(this.searchHistory))
  }

  clearSearchHistory(): void {
    this.searchHistory = []
    this.flushKey('searchHistory', JSON.stringify(this.searchHistory))
  }

  removeSearchHistory(index: number): void {
    if (index < 0 || index >= this.searchHistory.length) {
      return
    }
    const next: string[] = []
    for (let i = 0; i < this.searchHistory.length; i++) {
      if (i !== index) {
        next.push(this.searchHistory[i])
      }
    }
    this.searchHistory = next
    this.flushKey('searchHistory', JSON.stringify(this.searchHistory))
  }

  getSiteSetting(host: string): SiteSetting | null {
    const found = this.siteSettings.find((item: SiteSetting): boolean => item.host === host)
    if (found !== undefined) {
      return found
    }
    return null
  }

  upsertSiteSetting(setting: SiteSetting): void {
    const next: SiteSetting[] = []
    let replaced = false
    for (let i = 0; i < this.siteSettings.length; i++) {
      if (this.siteSettings[i].host === setting.host) {
        next.push(setting)
        replaced = true
      } else {
        next.push(this.siteSettings[i])
      }
    }
    if (!replaced) {
      next.push(setting)
    }
    this.siteSettings = next
    this.persistSiteSettings()
  }

  removeSiteSetting(host: string): void {
    const next: SiteSetting[] = []
    for (let i = 0; i < this.siteSettings.length; i++) {
      if (this.siteSettings[i].host !== host) {
        next.push(this.siteSettings[i])
      }
    }
    this.siteSettings = next
    this.persistSiteSettings()
  }

  private persistSiteSettings(): void {
    const payload: Record<string, Object>[] = []
    for (let i = 0; i < this.siteSettings.length; i++) {
      const item = this.siteSettings[i]
      const entry: Record<string, Object> = {}
      entry['host'] = item.host
      entry['pcMode'] = item.pcMode
      entry['noImage'] = item.noImage
      entry['allowAds'] = item.allowAds
      entry['forceDark'] = item.forceDark
      entry['javaScript'] = item.javaScript
      entry['enabled'] = item.enabled
      entry['fontZoom'] = item.fontZoom
      entry['uaMode'] = item.uaMode
      entry['customUa'] = item.customUa
      entry['desktopMode'] = item.desktopMode
      entry['imageMode'] = item.imageMode
      entry['javaScriptMode'] = item.javaScriptMode
      entry['adBlockMode'] = item.adBlockMode
      entry['incognitoMode'] = item.incognitoMode
      entry['backReloadMode'] = item.backReloadMode
      entry['redirectMode'] = item.redirectMode
      entry['clipboardMode'] = item.clipboardMode
      entry['openAppMode'] = item.openAppMode
      entry['geoMode'] = item.geoMode
      entry['cameraMode'] = item.cameraMode
      entry['micMode'] = item.micMode
      payload.push(entry)
    }
    this.flushKey('siteSettings', JSON.stringify(payload))
  }

  // 全部网站和各项例外列表都按域名升序排列，不改变配置顺序。
  sortedSiteHosts(matches?: (site: SiteSetting) => boolean): string[] {
    let hosts: string[]
    if (matches === undefined) {
      hosts = this.siteSettings.map((item: SiteSetting): string => item.host)
    } else {
      hosts = []
      for (let i = 0; i < this.siteSettings.length; i++) {
        const site = this.siteSettings[i]
        if (matches(site)) {
          hosts.push(site.host)
        }
      }
    }
    hosts.sort((a: string, b: string): number => {
      if (a === b) {
        return 0
      }
      return a < b ? -1 : 1
    })
    return hosts
  }

  // 重命名（目标已存在返回 false）
  renameSiteSetting(fromHost: string, toHost: string): boolean {
    if (fromHost === toHost || this.getSiteSetting(toHost) !== null) {
      return false
    }
    const site = this.getSiteSetting(fromHost)
    if (site === null) {
      return false
    }
    site.host = toHost
    const next: SiteSetting[] = []
    for (let i = 0; i < this.siteSettings.length; i++) {
      if (this.siteSettings[i].host === fromHost) {
        next.push(site)
      } else {
        next.push(this.siteSettings[i])
      }
    }
    this.siteSettings = next
    this.persistSiteSettings()
    return true
  }

  // 写 SiteConf 新字段的同时同步旧布尔字段，
  // 保证既有 Web 层消费者（TabWeb/AdBlock/MenuSheet）行为一致
  applySiteConf(site: SiteSetting): void {
    site.pcMode = this.resolveSiteMode(site.desktopMode, this.desktopAllSites === 1)
    site.noImage = !this.resolveSiteMode(site.imageMode, !this.noImage)
    site.allowAds = !this.resolveSiteMode(site.adBlockMode, this.adBlockOn)
    site.javaScript = this.resolveSiteMode(site.javaScriptMode, this.jsEnabled)
    this.upsertSiteSetting(site)
    // 设置变更后，任何「站点级设置已改」都需要让当前页面
    // 需要刷新时重新应用。挂在写入总入口，
    // 覆盖单站点页、所有例外页、字体缩放、权限记忆等全部路径。
    this.notifySiteConfChanged()
  }

  // 站点级设定变更通知
  private notifySiteConfChanged(): void {
    if (this.siteConfPendingEmit) {
      return
    }
    this.siteConfPendingEmit = true
    // 合并同一帧内的多次写入（一次滑动/连续勾选只 reload 一次）
    setTimeout((): void => {
      this.siteConfPendingEmit = false
      emitter.emit({ eventId: UIA_SITE_CONF_CHANGED_EVENT_ID }, { data: {} })
    }, 0)
  }

  private resolveSiteMode(mode: number, globalValue: boolean): boolean {
    if (mode === SITE_MODE_ON) {
      return true
    }
    if (mode === SITE_MODE_OFF) {
      return false
    }
    return globalValue
  }

  // 取站点条目，无则新建（不落盘，由 applySiteConf/upsert 提交）
  obtainSiteSetting(host: string): SiteSetting {
    const found = this.getSiteSetting(host)
    if (found !== null) {
      return found
    }
    return new SiteSetting(host)
  }

  private parseSiteSettings(raw: string): SiteSetting[] {
    const result: SiteSetting[] = []
    try {
      const parsed = JSON.parse(raw) as Object[]
      for (let i = 0; i < parsed.length; i++) {
        const element = parsed[i] as Record<string, Object>
        const item = SiteSetting.fromJson(element)
        if (item !== null) {
          result.push(item)
        }
      }
    } catch (error) {
      console.error('parse siteSettings failed')
    }
    return result
  }

  addRule(domain: string, isAllow: boolean): void {
    const text = domain.trim().toLowerCase()
    if (text === '') {
      return
    }
    const next: RuleEntry[] = []
    let replaced = false
    for (let i = 0; i < this.customRules.length; i++) {
      if (this.customRules[i].domain === text) {
        next.push(new RuleEntry(text, isAllow))
        replaced = true
      } else {
        next.push(this.customRules[i])
      }
    }
    if (!replaced) {
      next.push(new RuleEntry(text, isAllow))
    }
    this.customRules = next
    this.persistRules()
  }

  removeRule(domain: string): void {
    const next: RuleEntry[] = []
    for (let i = 0; i < this.customRules.length; i++) {
      if (this.customRules[i].domain !== domain) {
        next.push(this.customRules[i])
      }
    }
    this.customRules = next
    this.persistRules()
  }

  private persistRules(): void {
    const payload: Record<string, Object>[] = []
    for (let i = 0; i < this.customRules.length; i++) {
      const item = this.customRules[i]
      const entry: Record<string, Object> = {}
      entry['domain'] = item.domain
      entry['isAllow'] = item.isAllow
      payload.push(entry)
    }
    this.flushKey('customRules', JSON.stringify(payload))
  }

  private parseRules(raw: string): RuleEntry[] {
    const result: RuleEntry[] = []
    try {
      const parsed = JSON.parse(raw) as Object[]
      for (let i = 0; i < parsed.length; i++) {
        const element = parsed[i] as Record<string, Object>
        const item = RuleEntry.fromJson(element)
        if (item !== null) {
          result.push(item)
        }
      }
    } catch (error) {
      console.error('parse customRules failed')
    }
    return result
  }

  private parseCustomRulesText(raw: string): string {
    if (raw !== '') {
      return raw
    }
    // 旧版本仅存结构化规则时，从规则数组合成文本
    const lines: string[] = []
    for (let i = 0; i < this.customRules.length; i++) {
      lines.push(this.customRules[i].isAllow ? `@@||${this.customRules[i].domain}^` : `||${this.customRules[i].domain}^`)
    }
    return lines.join('\n')
  }

  setCustomRulesText(text: string): void {
    this.customRulesText = text
    this.flushKey('customRulesText', text)
    const next: RuleEntry[] = []
    const lines = text.split('\n')
    for (let i = 0; i < lines.length; i++) {
      const line = lines[i].trim()
      if (line === '' || line.startsWith('!') || line.startsWith('[')) {
        continue
      }
      const isAllow = line.startsWith('@@')
      const rest = isAllow ? line.substring(2) : line
      if (!rest.startsWith('||')) {
        continue
      }
      let host = rest.substring(2).toLowerCase()
      const cutChars = ['^', '/', '$', '|', '?', ',']
      for (let j = 0; j < cutChars.length; j++) {
        const pos = host.indexOf(cutChars[j])
        if (pos >= 0) {
          host = host.substring(0, pos)
        }
      }
      if (host !== '' && host.indexOf('*') < 0 && host.indexOf('.') > 0) {
        let duplicated = false
        for (let j = 0; j < next.length; j++) {
          if (next[j].domain === host && next[j].isAllow === isAllow) {
            duplicated = true
            break
          }
        }
        if (!duplicated) {
          next.push(new RuleEntry(host, isAllow))
        }
      }
    }
    this.customRules = next
    this.flushKey('customRules', JSON.stringify(next.map((r: RuleEntry): Record<string, Object> => {
      return { 'domain': r.domain, 'isAllow': r.isAllow } as Record<string, Object>
    })))
  }

  getExceptions(kind: string): string[] {
    const result: string[] = []
    for (let i = 0; i < this.siteExceptions.length; i++) {
      const item = this.siteExceptions[i]
      if (item.startsWith(kind + '|')) {
        result.push(item.substring(kind.length + 1))
      }
    }
    return result
  }

  addException(kind: string, host: string): void {
    const value = kind + '|' + host
    if (this.siteExceptions.indexOf(value) >= 0) {
      return
    }
    const next = this.siteExceptions.slice(0)
    next.push(value)
    this.siteExceptions = next
    this.flushKey('siteExceptions', JSON.stringify(next))
  }

  removeException(kind: string, host: string): void {
    const value = kind + '|' + host
    const next: string[] = []
    for (let i = 0; i < this.siteExceptions.length; i++) {
      if (this.siteExceptions[i] !== value) {
        next.push(this.siteExceptions[i])
      }
    }
    this.siteExceptions = next
    this.flushKey('siteExceptions', JSON.stringify(next))
  }

  setDesktopAllSites(value: number): void {
    this.desktopAllSites = value
    this.flushKey('desktopAllSites', value)
  }

  setForceZoom(on: boolean): void {
    this.forceZoom = on
    this.flushKey('forceZoom', on)
  }

  // ---- 每站字体缩放 ----

  private persistSiteFontZooms(): void {
    const payload: Record<string, Object> = {}
    this.siteFontZooms.forEach((zoom: number, host: string) => {
      payload[host] = zoom
    })
    this.flushKey('siteFontZooms', JSON.stringify(payload))
  }

  private parseSiteFontZooms(raw: string): Map<string, number> {
    const result = new Map<string, number>()
    try {
      const parsed = JSON.parse(raw) as Record<string, Object>
      const keys = Object.keys(parsed)
      for (let i = 0; i < keys.length; i++) {
        const host = keys[i]
        const value = parsed[host]
        if (typeof value === 'number' && value > 0) {
          result.set(host, value)
        }
      }
    } catch (error) {
      console.error('parse siteFontZooms failed')
    }
    return result
  }

  // 站点条目有缩放位则用站点值。
  // 完整版把「站点详情页 fontZoom」与「字体大小页例外」分裂成两个存储，两边互相看不见；
  // 此处以站点条目为准，siteFontZooms 仅作旧数据兜底。
  getSiteFontZoom(host: string): number {
    const site = this.getSiteSetting(host)
    if (site !== null && site.enabled && site.fontZoom > 0) {
      return site.fontZoom
    }
    const value = this.siteFontZooms.get(host)
    return value !== undefined ? value : 0
  }

  hasSiteFontZoom(host: string): boolean {
    return this.getSiteFontZoom(host) > 0
  }

  // host 规范化后写站点条目（唯一存储）
  setSiteFontZoom(host: string, zoom: number): void {
    const normalized = host.trim().toLowerCase()
    if (normalized === '' || zoom <= 0) {
      return
    }
    const site = this.obtainSiteSetting(normalized)
    site.enabled = true
    site.fontZoom = zoom
    this.applySiteConf(site)
    if (this.siteFontZooms.get(normalized) !== undefined) {
      this.siteFontZooms.delete(normalized)
      this.persistSiteFontZooms()
    }
  }

  // 缩放清零，空条目随删
  removeSiteFontZoom(host: string): void {
    const normalized = host.trim().toLowerCase()
    const site = this.getSiteSetting(normalized)
    if (site !== null) {
      site.fontZoom = 0
      if (site.isEmptyConf()) {
        this.removeSiteSetting(normalized)
      } else {
        this.applySiteConf(site)
      }
    }
    if (this.siteFontZooms.get(normalized) !== undefined) {
      this.siteFontZooms.delete(normalized)
      this.persistSiteFontZooms()
    }
  }

  // 单站点页的重置也必须清掉旧版独立 Map 数据，否则新站点条目删除后会被遗留缩放重新激活。
  removeLegacySiteFontZoom(host: string): void {
    const normalized = host.trim().toLowerCase()
    if (this.siteFontZooms.get(normalized) === undefined) {
      return
    }
    this.siteFontZooms.delete(normalized)
    this.persistSiteFontZooms()
  }

  // 按域名标签从 TLD 往前逐段比较
  static compareDomainLabels(a: string, b: string): number {
    let length = a.length
    let length2 = b.length
    let i11 = length
    let i10 = length2
    while (length > 0 && length2 > 0) {
      const iLastIndexOf = a.lastIndexOf('.', length)
      const i12 = iLastIndexOf + 1
      const iLastIndexOf2 = b.lastIndexOf('.', length2)
      const i13 = iLastIndexOf2 + 1
      const i14 = length - i12
      const iMin = Math.min(i14, length2 - i13)
      for (let i15 = 0; i15 < iMin; i15++) {
        const diff = a.charAt(i12 + i15).charCodeAt(0) - b.charAt(i13 + i15).charCodeAt(0)
        if (diff !== 0) {
          return diff
        }
      }
      const i16 = (i14 - length2) + i13
      if (i16 !== 0) {
        return i16
      }
      length = iLastIndexOf - 1
      length2 = iLastIndexOf2 - 1
      i11 = i12
      i10 = i13
    }
    return i11 - i10
  }

  // 取有缩放位的站点条目（含站点详情页写入的），旧 Map 兜底合并
  siteFontZoomHosts(): string[] {
    const seen: string[] = []
    for (let i = 0; i < this.siteSettings.length; i++) {
      const site = this.siteSettings[i]
      if (site.enabled && site.fontZoom > 0) {
        seen.push(site.host)
      }
    }
    this.siteFontZooms.forEach((zoom: number, host: string) => {
      if (seen.indexOf(host) < 0) {
        seen.push(host)
      }
    })
    seen.sort((a: string, b: string): number => AppSettings.compareDomainLabels(a, b))
    return seen
  }

  saveScript(script: UserScriptRec): void {
    const next: UserScriptRec[] = []
    let replaced = false
    for (let i = 0; i < this.userScripts.length; i++) {
      if (this.userScripts[i].id === script.id) {
        next.push(script)
        replaced = true
      } else {
        next.push(this.userScripts[i])
      }
    }
    if (!replaced) {
      next.push(script)
    }
    this.userScripts = next
    this.persistScripts()
  }

  removeScript(id: number): void {
    const next: UserScriptRec[] = []
    for (let i = 0; i < this.userScripts.length; i++) {
      if (this.userScripts[i].id !== id) {
        next.push(this.userScripts[i])
      }
    }
    this.userScripts = next
    this.persistScripts()
  }

  private persistScripts(): void {
    const payload: Record<string, Object>[] = []
    for (let i = 0; i < this.userScripts.length; i++) {
      const item = this.userScripts[i]
      const entry: Record<string, Object> = {}
      entry['id'] = item.id
      entry['name'] = item.name
      entry['code'] = item.code
      entry['enabled'] = item.enabled
      entry['includes'] = item.includes
      entry['excludes'] = item.excludes
      entry['runAt'] = item.runAt
      entry['grantBits'] = item.grantBits
      entry['unwrap'] = item.unwrap
      entry['downloadUrl'] = item.downloadUrl
      entry['homepageUrl'] = item.homepageUrl
      entry['version'] = item.version
      entry['requires'] = item.requires
      entry['noframes'] = item.noframes
      entry['scriptId'] = item.scriptId
      payload.push(entry)
    }
    this.flushKey('userScripts', JSON.stringify(payload))
    this.flushKey('scriptNextId', this.scriptNextId)
  }

  private parseScripts(raw: string): UserScriptRec[] {
    const result: UserScriptRec[] = []
    try {
      const parsed = JSON.parse(raw) as Object[]
      for (let i = 0; i < parsed.length; i++) {
        const element = parsed[i] as Record<string, Object>
        const item = UserScriptRec.fromJson(element)
        if (item !== null) {
          result.push(item)
        }
      }
    } catch (error) {
      console.error('parse userScripts failed')
    }
    return result
  }

  private parseStringArray(raw: string, key: string): string[] {
    const result: string[] = []
    try {
      const parsed = JSON.parse(raw) as Object[]
      for (let i = 0; i < parsed.length; i++) {
        const element = parsed[i]
        if (typeof element === 'string') {
          result.push(element)
        }
      }
    } catch (error) {
      console.error(`parse ${key} failed`)
    }
    return result
  }

  saveTabsSnapshot(tabs: SavedTab[], activeIndex: number): void {
    this.saveTabsSnapshotSync(tabs, activeIndex)
  }

  saveTabsSnapshotSync(tabs: SavedTab[], activeIndex: number): void {
    if (this.store === null) {
      return
    }
    const payload: Record<string, Object>[] = []
    for (let i = 0; i < tabs.length; i++) {
      const entry: Record<string, Object> = {}
      entry['url'] = tabs[i].url
      entry['incognito'] = tabs[i].incognito
      entry['title'] = tabs[i].title
      payload.push(entry)
    }
    this.store.putSync('tabsSnapshot', JSON.stringify(payload))
    this.store.putSync('tabsSnapshotIndex', activeIndex)
    this.store.flushSync()
  }

  async readTabsSnapshot(): Promise<SavedTab[]> {
    const raw = await this.readString('tabsSnapshot', '[]')
    const result: SavedTab[] = []
    try {
      const parsed = JSON.parse(raw) as Object[]
      for (let i = 0; i < parsed.length; i++) {
        const element = parsed[i] as Record<string, Object>
        const url = element['url']
        const incognito = element['incognito']
        const title = element['title']
        if (typeof url === 'string' && typeof incognito === 'boolean') {
          const tab = new SavedTab(url, incognito)
          if (typeof title === 'string') {
            tab.title = title
          }
          result.push(tab)
        }
      }
    } catch (error) {
      console.error('parse tabsSnapshot failed')
    }
    return result
  }

  async readTabsSnapshotIndex(): Promise<number> {
    return await this.readNumber('tabsSnapshotIndex', 0)
  }

  // 页内查找词缓存，TTL 180 秒
  saveFindCache(text: string): void {
    this.flushKey('findCachedText', text)
    this.flushKey('findCachedTs', Date.now())
  }

  async readFindCache(): Promise<string> {
    const ts = await this.readNumber('findCachedTs', 0)
    if (ts === 0 || Date.now() - ts > 180 * 1000) {
      return ''
    }
    return await this.readString('findCachedText', '')
  }
}
