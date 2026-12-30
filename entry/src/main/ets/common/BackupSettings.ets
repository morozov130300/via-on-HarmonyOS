import { RuleCache } from './RuleCache'
import { AppSettings, CustomEngineRec, applyOrientationSetting, isBackupSettingKey } from './Settings'
import { SiteSetting, UserScriptRec, RuleSubEntry, parseUserScriptMeta, parseJsonArray } from './Types'
import { CustomUaEntry } from './UaTable'
import { engineIdFromKey, builtinKeyById } from './SearchEngines'
import { BackupCrypto } from './BackupCrypto'
import { menuKeysToIdCsv, menuIdCsvToKeys } from './MenuItems'
import { encodeSyncScript, decodeSyncScript } from './SyncScriptCodec'
import { scriptIdOf, loadScriptMeta, prefetchScriptResources } from './ScriptResources'
import { DAY_MS, fetchScriptText } from './ScriptUpdater'
import { hex6 } from './ColorHex'

// 导出时搜索引擎/UA 状态（settings 行与 ZIP 导出共用同一数据源）
export interface SettingsExportState {
  search2: number
  selectedEngine: CustomEngineRec | null
  uastring: string
  uachoice: number
  skipUaRecordIdx: number
}

const DENY_BITS: number[] = [64, 256, 65536, 8192, 2048]
const ASK_BITS: number[] = [128, 512, 32768, 16384, 4096]

// settings.txt 每行是按类型包装的 JSON，附件以压缩包中的文件名引用。
export class BackupSettings {
  // 预设 UA id 表（键为本工程 uaKey）
  private static readonly UA_PRESET_CHOICE: Record<string, number> = {
    'default': 0,
    'android_phone': -1,
    'android_tablet': -2,
    'win_chrome': -3,
    'win_ie11': -4,
    'mac': -5,
    'iphone': -6,
    'ipad': -7,
    'symbian': -8
  }

  // 桌面 UA：duachoice 0=默认（Win Chrome）
  private static readonly DESKTOP_UA_CHOICE: Record<string, number> = {
    'win_chrome': 0,
    'win_ie11': -4,
    'mac': -5
  }

  private static bit(value: number, mask: number, on: boolean): number {
    return on ? (value | mask) : (value & ~mask)
  }

  // 单行序列化（obj 为空跳过）
  private static line(type: string, obj: Record<string, Object>): string {
    if (obj === null) {
      return ''
    }
    const wrapper: Record<string, Object> = {}
    wrapper[type] = obj
    return JSON.stringify(wrapper) + '\n'
  }

  // 文件名清洗（trim → 非法字符与空白替换为 '-' → 连续 '-' 合并 →
  // 小写 → 截断 128 → 追加 '-'；空返回 ''）
  private static namePrefix(name: string | null): string {
    if (name === null || name === '') {
      return ''
    }
    let cleaned = name.trim().replace(/[\\/:*?"<>|\s]/g, '-').replace(/-{2,}/g, '-').toLowerCase()
    if (cleaned.length > 128) {
      cleaned = cleaned.substring(0, 128)
    }
    if (cleaned === '') {
      return ''
    }
    return cleaned + '-'
  }

  // 搜索引擎 + UA 导出状态（settings 行前置计算，ZIP 导出复用）
  static collectExportState(s: AppSettings): SettingsExportState {
    let search2 = engineIdFromKey(s.engineKey)
    let selectedEngine: CustomEngineRec | null = null
    if (search2 === null) {
      const rec = s.resolveCustomEngineKey(s.engineKey)
      selectedEngine = rec
      search2 = rec !== null ? rec.id : -2
    } else if (search2 >= 1) {
      selectedEngine = s.resolveCustomEngineKey(s.engineKey)
    }
    let uachoice = 0
    const preset = BackupSettings.UA_PRESET_CHOICE[s.uaKey]
    if (preset !== undefined) {
      uachoice = preset
    }
    let uastring = ''
    let skipUaRecordIdx = -1
    if (s.uaKey === 'custom') {
      uastring = s.customUa.replace(/[\t\r\n]/g, ' ')
      for (let i = 0; i < s.customUaList.length; i++) {
        if (s.customUaList[i].ua === s.customUa) {
          skipUaRecordIdx = i
          uachoice = i + 1
          break
        }
      }
      if (skipUaRecordIdx < 0) {
        uachoice = 1
      }
    }
    const state: SettingsExportState = {
      search2: search2,
      selectedEngine: selectedEngine,
      uastring: uastring,
      uachoice: uachoice,
      skipUaRecordIdx: skipUaRecordIdx
    }
    return state
  }

  private static webFlags(s: AppSettings): number {
    let webflag = 96495257
    webflag = BackupSettings.bit(webflag, 1, s.adBlockOn)
    webflag = BackupSettings.bit(webflag, 268435456, !s.scriptEnabled)
    webflag = BackupSettings.bit(webflag, 2, s.geoAskFirst)
    webflag = BackupSettings.bit(webflag, 8, s.jsEnabled)
    webflag = BackupSettings.bit(webflag, 16, !s.noImage)
    webflag = BackupSettings.bit(webflag, 32, s.wifiOnlyImages)
    webflag = BackupSettings.bit(webflag, 512, s.backReloadEnabled)
    webflag = BackupSettings.bit(webflag, 32768, s.popupAskFirst)
    webflag = BackupSettings.bit(webflag, 8388608, s.cameraAskFirst)
    webflag = BackupSettings.bit(webflag, 16777216, s.micAskFirst)
    webflag = BackupSettings.bit(webflag, 134217728, s.redirectAskFirst)
    webflag = BackupSettings.bit(webflag, 131072, s.clipboardState === 2)
    webflag = BackupSettings.bit(webflag, 262144, s.clipboardState === 3)
    webflag = BackupSettings.bit(webflag, 33554432, s.openAppState === 2)
    webflag = BackupSettings.bit(webflag, 67108864, s.openAppState === 3)
    webflag = BackupSettings.bit(webflag, 128, s.doNotTrack)
    webflag = BackupSettings.bit(webflag, 2048, s.desktopAllSites !== 0)
    webflag = BackupSettings.bit(webflag, 4096, s.allowDebugWeb)
    webflag = BackupSettings.bit(webflag, 8192, s.cookiesEnabled)
    webflag = BackupSettings.bit(webflag, 16384, !s.cookiesBlockThirdParty)
    webflag = BackupSettings.bit(webflag, 524288, s.forceZoom)
    webflag = BackupSettings.bit(webflag, 65536, s.doNotSell)
    return BackupSettings.bit(webflag, 536870912, s.disableWebRtc)
  }

  private static appFlags(s: AppSettings): number {
    let appflag = 1250
    appflag = BackupSettings.bit(appflag, 1, s.fullScreen)
    appflag = BackupSettings.bit(appflag, 64, s.adBlockBuiltin)
    appflag = BackupSettings.bit(appflag, 128, s.videoGesture)
    appflag = BackupSettings.bit(appflag, 2, s.toolbarColorAdapt)
    appflag = BackupSettings.bit(appflag, 256, s.tabBarEnabled)
    appflag = BackupSettings.bit(appflag, 512, s.undoCloseToast)
    appflag = BackupSettings.bit(appflag, 8192, s.readerConfirm)
    appflag = BackupSettings.bit(appflag, 32768, !s.searchToolbarEnabled)
    appflag = BackupSettings.bit(appflag, 4, s.autoSniffButton)
    appflag = BackupSettings.bit(appflag, 262144, s.disableCustomTabs)
    appflag = BackupSettings.bit(appflag, 32, s.swipeSwitchTab)
    return BackupSettings.bit(appflag, 8, s.volumePageFlip)
  }

  // 部分备份只共享掩码内的位，其余位保留同一条记录或本机的设置。
  private static mergeSharedFlags(st: Record<string, Object>, s: AppSettings): void {
    if (typeof st['sharedWebFlags'] === 'number') {
      const base = BackupSettings.getNumber(st, 'webflag', BackupSettings.webFlags(s))
      st['webflag'] = (base & ~25208955) | ((st['sharedWebFlags'] as number) & 25208955)
    }
    if (typeof st['sharedAppFlags'] === 'number') {
      const base = BackupSettings.getNumber(st, 'appflag', BackupSettings.appFlags(s))
      st['appflag'] = (base & ~42082) | ((st['sharedAppFlags'] as number) & 42082)
    }
    if (typeof st['sharedSuggestions'] === 'number') {
      const base = BackupSettings.getNumber(st, 'searchsuggestion', s.searchSuggestion)
      st['searchsuggestion'] = (base & ~63) | ((st['sharedSuggestions'] as number) & 63)
    }
  }

  static buildSettingsRecord(s: AppSettings, state: SettingsExportState): Record<string, Object> {
    const st: Record<string, Object> = {}
    // boolean 白名单（[nightcss]）
    st['nightcss'] = s.nightCss
    // String 白名单（仅导出有对应值的键）
    if (s.homepageMode === 1 && s.homeUrl !== '') {
      st['home'] = s.homeUrl
    } else if (s.homepageMode === 2) {
      st['home'] = 'about:blank'
    } else if (s.homepageMode === 3) {
      st['home'] = 'about:bookmarks'
    }
    if (state.selectedEngine !== null) {
      // 自定义搜索引擎模板（默认 google，自定义时用作
      // 记录缺失的回退模板）
      st['searchurl'] = state.selectedEngine.template
    }
    if (state.uastring !== '') {
      st['uastring'] = state.uastring
    }
    if (s.desktopUaKey === 'custom' && s.desktopCustomUa !== '') {
      st['duastring'] = s.desktopCustomUa.replace(/[\t\r\n]/g, ' ')
    }
    if (s.appLanguage === 1) {
      st['language'] = 'zh-CN'
    } else if (s.appLanguage === 2) {
      st['language'] = 'en-US'
    }
    if (s.searchToolbarOrder !== '') {
      st['searchtoolbarorder'] = s.searchToolbarOrder
    }
    if (s.searchToolbarDisabled !== '') {
      st['searchtoolbardisabled'] = s.searchToolbarDisabled
    }
    // 搜索快捷词 JSON 串（{"<引擎id>":"<快捷词>"}）；
    // 仅 pref 存在才导，本工程未实施值为空不导
    if (s.searchshortcuts !== '') {
      st['searchshortcuts'] = s.searchshortcuts
    }
    // 主页 logo 内容，pref 存 Base64(trim(内容))，
    // 仅 pref 存在才导；按当前 homeLogoType（=logochioce 0默认/1图片/2文字/3HTML/4无）取内容：
    // 图片使用 img 标签，无 Logo 时使用 <br>。
    let taghomeContent = ''
    if (s.homeLogoType === 1 && s.homeLogoImage !== '') {
      taghomeContent = `<img class="smaller" src="${s.homeLogoImage}" />`
    } else if (s.homeLogoType === 2 && s.homeLogoText !== '') {
      taghomeContent = s.homeLogoText
    } else if (s.homeLogoType === 3 && s.homeLogoHtml !== '') {
      taghomeContent = s.homeLogoHtml
    } else if (s.homeLogoType === 4) {
      taghomeContent = '<br>'
    }
    if (taghomeContent !== '') {
      st['taghome'] = BackupCrypto.base64Wrap76(BackupCrypto.utf8Encode(taghomeContent.trim()))
    }
    // 存 Base64(trim 后 CSS)，导出即 pref 原值（Base64）
    if (s.customCss !== '') {
      st['csstheme'] = BackupCrypto.base64Wrap76(BackupCrypto.utf8Encode(s.customCss.trim()))
    }
    // Base64 原值
    if (s.readerCustomCss !== '') {
      st['readercustomcss'] = BackupCrypto.base64Wrap76(BackupCrypto.utf8Encode(s.readerCustomCss))
    }
    // 仅 prefs 含键才导出；键语义：
  // 空串 = 系统分享、非空 = 播放器包名，导出条件 = 键存在且非空
    if (s.videoPlayer !== '') {
      st['videoplayer'] = s.videoPlayer
    }
    // 默认值时不导
    if (s.dlManager !== '' && s.dlManager !== 'builtin') {
      st['dlmanager'] = s.dlManager
    }
    // 两份列表独立保存。已设置的空列表也要导出，缺失时保留接收端的设置。
    if (s.menuOrderInitialized) {
      st['displayedmenus'] = menuKeysToIdCsv(s.menuOrder)
    }
    if (s.menuHiddenInitialized) {
      st['hiddenmenus'] = menuKeysToIdCsv(s.menuHidden)
    }
    // int 白名单（仅导出有对应值的键）
    st['search2'] = state.search2
    st['textsize'] = s.textZoom
    st['uachoice'] = state.uachoice
    st['duachoice'] = BackupSettings.DESKTOP_UA_CHOICE[s.desktopUaKey] !== undefined
      ? BackupSettings.DESKTOP_UA_CHOICE[s.desktopUaKey] : (s.desktopUaKey === 'custom' ? 1 : 0)
    st['keyback'] = s.keyback
    st['keyforward'] = s.keyforward
    st['keyhome'] = s.keyhome
    st['keytab'] = s.keytab
    st['keymenu'] = s.keymenu
    st['gesturetoolbarleft'] = s.gesturetoolbarleft
    st['gesturetoolbarright'] = s.gesturetoolbarright
    st['searchsuggestion'] = s.searchSuggestion
    st['restoreclosedtabs'] = s.restoreTabsMode
    st['cleardataonexit2'] = s.clearOnExit
    st['nightfilter'] = s.nightFilter
    st['readertextsize'] = s.readerFontSize
    st['readerthemecolor'] = s.readerTheme
    st['fullscreenmode'] = s.toolbarAutoHide
    st['disabledvideogestures'] = (~s.videoGestureFlags) & 15
    // 1..4 直传（默认 1=跟随系统）
    if (s.orientation !== 1) {
      st['screenOrientation'] = s.orientation
    }
    // 默认 0=自动，不导
    if (s.videoOrientation !== 0) {
      st['videoorientation'] = s.videoOrientation
    }
    // 默认 7，不导
    if (s.clearData2 !== 7) {
      st['cleardata2'] = s.clearData2
    }
    // 默认 0，不导
    if (s.labFlag !== 0) {
      st['labflag'] = s.labFlag
    }
    st['bookmarksviewmode'] = s.bookmarksviewmode
    st['bookmarksorder'] = s.bookmarksorder
    // 主页收藏设计打包 int（默认 1638446）——
    // 宽 bits0-6 / 高 bits7-13 / 圆角 bits14-20 / 隐藏图标 bit21 / 无彩色 bit22；
    // 鸿蒙 homeFavIconStyle 1=文字（隐藏图标→bit21）、homeFavShadow 1=透明（无彩色→bit22）
    st['favinfo'] = (s.homeFavWidth & 127)
      | ((s.homeFavHeight & 127) << 7)
      | ((s.homeFavCorner & 127) << 14)
      | (s.homeFavIconStyle === 1 ? 2097152 : 0)
      | (s.homeFavShadow === 1 ? 4194304 : 0)
    // 主页 Logo 设计打包 int（默认 193766400）——
    // 宽 bits0-6 / 高 bits7-13 / 圆角 bits14-20 / 字号 bits21-26(6b) / 粗体 bit27 / 斜体 bit28；
    // 鸿蒙 homeLogoStyle 0常规/1粗体/2斜体/3粗斜体 → 粗体/斜体位
    st['logoinfo2'] = (s.homeLogoWidth & 127)
      | ((s.homeLogoHeight & 127) << 7)
      | ((s.homeLogoCorner & 127) << 14)
      | ((s.homeLogoSize & 63) << 21)
      | ((s.homeLogoStyle === 1 || s.homeLogoStyle === 3) ? 134217728 : 0)
      | ((s.homeLogoStyle === 2 || s.homeLogoStyle === 3) ? 268435456 : 0)
    // 搜索框设计打包 int（默认 2490468）——
    // 圆角 bits0-6 / 不透明度 bits7-13 / 描边不透明度 bits14-20 / 描边宽 bits21-23(3b) /
    // 线条样式 bit24；鸿蒙 homePillStyle 0矩形/1线条 → bit24
    st['searchinfo'] = (s.homePillCorner & 127)
      | ((s.homePillOpacity & 127) << 7)
      | ((s.homePillStrokeOpacity & 127) << 14)
      | ((s.homePillStrokeWidth & 7) << 21)
      | (s.homePillStyle === 1 ? 16777216 : 0)
    st['custominfo'] = (s.homeAdvEffect === 1 ? 1 : 0)
      | (s.homeAdvArea === 1 ? 2 : 0)
      | ((s.homeBgOpacity & 127) << 2)
      | (s.homeSearchPosition === 1 ? 512 : 0)
    // 0 是明确选择的传统布局，合并时必须能覆盖已有的其他布局。
    st['appui2'] = s.appLayout
    // 鸿蒙 addressBarContent 0-2 同序，默认不导
    if (s.addressBarContent !== 0) {
      st['urlbox'] = s.addressBarContent
    }
    // 主页 Logo 类型 0默认/1图片/2文字/3HTML/4无（默认 0）；
    // 鸿蒙 homeLogoType 0-4 同序，默认不导
    if (s.homeLogoType !== 0) {
      st['logochioce'] = s.homeLogoType
    }
    // 默认值（80/12/13/23/1/-1）不导
    //（「pref 未定制不持久化 → 不导」）
    if (s.fab !== 80) {
      st['fab'] = s.fab
    }
    if (s.fableftaction !== 12) {
      st['fableftaction'] = s.fableftaction
    }
    if (s.fabrightaction !== 13) {
      st['fabrightaction'] = s.fabrightaction
    }
    if (s.fabupaction !== 23) {
      st['fabupaction'] = s.fabupaction
    }
    st['fabmiddleaction'] = s.fabmiddleaction
    if (s.fabdownaction !== 1) {
      st['fabdownaction'] = s.fabdownaction
    }
    if (s.urlbarcolor !== -1) {
      st['urlbarcolor'] = s.urlbarcolor
    }
    st['version'] = 15
    st['webflag'] = BackupSettings.webFlags(s)
    st['webflag2'] = s.simplifyUa ? 1 : 0
    st['appflag'] = BackupSettings.appFlags(s)
    // 自动更新间隔以毫秒保存，0 表示关闭。
    st['updater_filter_subscriptions'] = s.ruleAutoUpdate * DAY_MS
    st['updater_scripts'] = s.scriptAutoUpdate * DAY_MS
    return st
  }

  // settingsData 记录（putOpt 跳过 null；时间戳 = Date.now()）
  // mode 0 = settings.txt，选中的 UA 和搜索引擎带 selected 标记。
  // mode 1 = data-for-older-versions kvdata（type1 id==uachoice 跳过、
  // type2 id==uachoice 加 selected，基准同为 uachoice）
  static settingsDataRecords(s: AppSettings, state: SettingsExportState, mode: number,
    forSync: boolean = false): Record<string, Object>[] {
    const records: Record<string, Object>[] = []
    const now = Date.now()
    for (let i = 0; i < s.customUaList.length; i++) {
      if (mode === 1 && i + 1 === state.uachoice) {
        continue
      }
      const entry: CustomUaEntry = s.customUaList[i]
      const rec: Record<string, Object> = {}
      rec['id'] = i + 1
      rec['title'] = entry.title
      rec['content'] = entry.ua
      rec['flag'] = 0
      rec['type'] = 1
      if (!forSync) {
        rec['lastUpdatedAt'] = now
        rec['createdAt'] = now
      }
      if (mode === 0 && i === state.skipUaRecordIdx) {
        rec['selected'] = true
      }
      records.push(rec)
    }
    for (let i = 0; i < s.customEngines.length; i++) {
      const rec = s.customEngines[i]
      const item: Record<string, Object> = {}
      item['id'] = rec.id
      item['title'] = rec.name
      item['content'] = rec.template
      item['flag'] = 0
      item['type'] = 2
      if (!forSync) {
        item['lastUpdatedAt'] = now
        item['createdAt'] = now
      }
      if (mode === 0) {
        if (rec.id === state.search2) {
          item['selected'] = true
        }
      } else if (rec.id === state.uachoice) {
        item['selected'] = true
      }
      records.push(item)
    }
    return records
  }

  // 单个 siteConf 序列化：
  //   uastring（非空才写）、uachoice（≠-1000 才写）、enabled（≠0 才写）、textsize（≠0 才写）、flags（恒写）
  // 位集对应 enabledFlags/flags；U(bit,on,val) 同步写两个位集。
  static siteConfRecord(site: SiteSetting): Record<string, Object> {
    const conf: Record<string, Object> = {}
    if (site.customUa !== '') {
      conf['uastring'] = site.customUa
    }
    if (site.uaMode !== '') {
      // uachoice：-999 = 自定义 UA，内置项为负索引；本工程以 key 字符串存在，
      // 导出时按 UA_TABLE 下标取 -idx，custom 映射 -999。
      conf['uachoice'] = site.uaMode === 'custom' ? -999 : -BackupSettings.uaIndex(site.uaMode)
    }
    let enabled = 0
    let flags = 0
    enabled = BackupSettings.bit(enabled, 1, site.enabled)
    flags = BackupSettings.bit(flags, 1, site.enabled)
    enabled = BackupSettings.bit(enabled, 2, site.javaScriptMode !== 0)
    flags = BackupSettings.bit(flags, 2, site.javaScriptMode === 1)
    enabled = BackupSettings.bit(enabled, 4, site.imageMode !== 0)
    flags = BackupSettings.bit(flags, 4, site.imageMode === 1)
    enabled = BackupSettings.bit(enabled, 16, site.adBlockMode !== 0)
    flags = BackupSettings.bit(flags, 16, site.adBlockMode === 1)
    // R(8)：电脑模式（ba/b bit8）
    if (site.desktopMode !== 0) {
      enabled = BackupSettings.bit(enabled, 8, true)
      flags = BackupSettings.bit(flags, 8, site.desktopMode === 1)
    }
    // Y(32)：隐身（ba/b bit32）
    if (site.incognitoMode !== 0) {
      enabled = BackupSettings.bit(enabled, 32, true)
      flags = BackupSettings.bit(flags, 32, site.incognitoMode === 1)
    }
    // I(131072)：返回不重载
    if (site.backReloadMode !== 0) {
      enabled = BackupSettings.bit(enabled, 131072, true)
      flags = BackupSettings.bit(flags, 131072, site.backReloadMode === 1)
    }
    // F(1024)：页面重定向（允许=1 清位；优先询问/关闭=2 → 置位）
    if (site.redirectMode !== 0) {
      enabled = BackupSettings.bit(enabled, 1024, true)
      flags = BackupSettings.bit(flags, 1024, site.redirectMode !== 1)
    }
    // 权限的拒绝位和询问位独立于 JavaScript、图片等开关。
    const modes = [site.clipboardMode, site.openAppMode, site.geoMode, site.cameraMode, site.micMode]
    for (let i = 0; i < modes.length; i++) {
      if (modes[i] === 0) {
        continue
      }
      const bit = modes[i] === 3 ? ASK_BITS[i] : DENY_BITS[i]
      enabled |= bit
      flags = BackupSettings.bit(flags, bit, modes[i] !== 1)
    }
    if (enabled !== 0) {
      conf['enabled'] = enabled
    }
    if (site.fontZoom !== 0) {
      conf['textsize'] = site.fontZoom
    }
    conf['flags'] = flags
    return conf
  }

  private static uaIndex(key: string): number {
    return -(BackupSettings.UA_PRESET_CHOICE[key] ?? 0)
  }

  private static presetKey(choice: number): string {
    return Object.keys(BackupSettings.UA_PRESET_CHOICE).find((key: string): boolean =>
      BackupSettings.UA_PRESET_CHOICE[key] === choice) ?? 'default'
  }

  static siteConfMap(s: AppSettings): Record<string, Object> {
    const map: Record<string, Object> = {}
    for (let i = 0; i < s.siteSettings.length; i++) {
      const site: SiteSetting = s.siteSettings[i]
      if (site.host === '') {
        continue
      }
      map[site.host] = BackupSettings.siteConfRecord(site)
    }
    return map
  }

  // 导出 settings.txt 全部内容；writeText 用于落盘附带文件
  // （script-*.txt 脚本代码、filters-*.txt 订阅规则、filters-custom.txt 自定义规则，
  // 与 settings.txt 平铺同目录）
  static async buildSettingsTxt(s: AppSettings, context: Context,
    writeText: (name: string, content: string) => void, forSync: boolean = false,
    exportImage?: (path: string, logo: boolean) => string): Promise<string> {
    let out = ''

    // 数据版本
    const meta: Record<string, Object> = {}
    meta['dataVersion'] = 1
    meta['appVersion'] = 20261222
    out += BackupSettings.line('meta', meta)

    // ---- settings----
    const state = BackupSettings.collectExportState(s)
    let st = BackupSettings.buildSettingsRecord(s, state)
    if (forSync && s.homeLogoType === 1) {
      const shared: Record<string, Object> = {}
      for (const key of Object.keys(st)) {
        if (key !== 'logochioce' && key !== 'taghome') {
          shared[key] = st[key]
        }
      }
      st = shared
    }
    if (forSync) {
      st['fableftaction'] = s.fableftaction
      st['fabrightaction'] = s.fabrightaction
      st['fabupaction'] = s.fabupaction
      st['fabdownaction'] = s.fabdownaction
      st['searchtoolbarorder'] = s.searchToolbarOrder
      st['searchtoolbardisabled'] = s.searchToolbarDisabled
      st['searchshortcuts'] = s.searchshortcuts
    }
    if (!forSync && exportImage !== undefined) {
      const background = exportImage(s.homeBgImage, false)
      if (background !== '') {
        st['backgroundPath'] = background
      }
      if (s.homeLogoType === 1) {
        const logo = exportImage(s.homeLogoImage, true)
        if (logo !== '') {
          st['logoPath'] = logo
        }
      }
    }
    out += BackupSettings.line('settings', st)

    // ---- settingsData----
    const records = BackupSettings.settingsDataRecords(s, state, 0, forSync)
    for (let i = 0; i < records.length; i++) {
      out += BackupSettings.line('settingsData', records[i])
    }

    // ---- siteConf----
    for (let i = 0; i < s.siteSettings.length; i++) {
      const site: SiteSetting = s.siteSettings[i]
      if (site.host === '') {
        continue
      }
      // {"siteConf": {"<host>": {...}}}，host 为内层键
      const hostMap: Record<string, Object> = {}
      hostMap[site.host] = BackupSettings.siteConfRecord(site)
      out += BackupSettings.line('siteConf', hostMap)
    }

    // ---- script（倒序输出）----
    // 负数 id 为内置脚本（翻译引擎），不参与备份导出
    for (let i = s.userScripts.length - 1; i >= 0; i--) {
      const script: UserScriptRec = s.userScripts[i]
      if (script.id < 0) {
        continue
      }
      const fileName = `script-${BackupSettings.namePrefix(script.name)}${script.id}.txt`
      if (!forSync) {
        writeText(fileName, script.code)
      }
      const rec: Record<string, Object> = {}
      rec['scriptId'] = scriptIdOf(script)
      if (script.userOverrides !== '') {
        rec['userOverrides'] = script.userOverrides
      }
      if (script.downloadUrl !== '') {
        rec['url'] = script.downloadUrl
      }
      if (script.name !== '') {
        rec['name'] = script.name
      }
      if (script.enabled) {
        rec['enabled'] = true
      }
      if (forSync) {
        if (script.downloadUrl === '') {
          rec['code'] = await encodeSyncScript(script.code)
          const updatedAt = Math.max(script.lastUpdatedAt, loadScriptMeta(script.id)?.lastUpdatedAt ?? 0)
          if (updatedAt > 0) {
            rec['lastUpdated'] = updatedAt
          }
        }
      } else {
        rec['path'] = fileName
        rec['lastUpdated'] = Math.max(script.lastUpdatedAt, loadScriptMeta(script.id)?.lastUpdatedAt ?? 0) || Date.now()
      }
      out += BackupSettings.line('script', rec)
    }

    // ---- filters----
    for (let i = 0; i < s.ruleSubscriptions.length; i++) {
      const sub = s.ruleSubscriptions[i]
      if (sub.url === '') {
        continue
      }
      // 已添加订阅列表：启用中或已有规则文件的订阅视为已添加
      const ruleContent = RuleCache.read(context, sub.key)
      if (!sub.enabled && ruleContent === '' && sub.isPreset) {
        continue
      }
      const rec: Record<string, Object> = {}
      rec['url'] = sub.url
      if (sub.name !== '') {
        rec['title'] = sub.name
      }
      if (sub.enabled) {
        rec['enabled'] = true
      }
      if (!forSync && ruleContent !== '') {
        const path = `filters-${BackupSettings.namePrefix(sub.name)}${await BackupCrypto.md5Hex(sub.url)}.txt`
        rec['path'] = path
        writeText(path, ruleContent)
        rec['size'] = BackupCrypto.utf8Encode(ruleContent).length
        rec['lastUpdated'] = sub.lastUpdate
      }
      out += BackupSettings.line('filters', rec)
    }
    if (!forSync && s.customRulesText !== '') {
      writeText('filters-custom.txt', s.customRulesText)
    }
    return out
  }

  // ---------------------------------------------------------------------
  // 导入：settings 行即时语义；EOF 后按
  // settingsData → siteConf → script → filters 顺序恢复
  // ---------------------------------------------------------------------

  private static getBool(obj: Record<string, Object> | null, key: string, def: boolean): boolean {
    if (obj === null) {
      return def
    }
    const v = obj[key]
    return typeof v === 'boolean' ? v : def
  }

  private static getNumber(obj: Record<string, Object> | null, key: string, def: number): number {
    if (obj === null) {
      return def
    }
    const v = obj[key]
    return typeof v === 'number' ? v : def
  }

  private static getString(obj: Record<string, Object> | null, key: string, def: string): string {
    if (obj === null) {
      return def
    }
    const v = obj[key]
    return typeof v === 'string' ? v : def
  }

  // 逗号串逐 token 重映射（负 id 原样；正 id 查 map 未命中丢弃；去重保序）
  private static remapIdList(raw: string, map: Record<string, number>): string {
    if (raw === '') {
      return raw
    }
    const tokens = raw.split(',')
    const seen: string[] = []
    let result = ''
    for (let i = 0; i < tokens.length; i++) {
      const token = tokens[i].trim()
      if (token === '') {
        continue
      }
      const n = Number(token)
      let mapped = token
      if (!Number.isNaN(n) && n > 0) {
        const target = map[token]
        if (target === undefined) {
          continue
        }
        mapped = String(target)
      }
      if (seen.indexOf(mapped) < 0) {
        seen.push(mapped)
        result += (result === '' ? '' : ',') + mapped
      }
    }
    return result
  }

  // 搜索快捷词 JSON 串引擎 id 键重映射（负 id 原样；0/正 id 查 map 未命中丢弃；
  // 去重；解析失败原样返回）
  private static remapShortcutJson(raw: string, map: Record<string, number>): string {
    if (raw === '') {
      return raw
    }
    try {
      const parsed = JSON.parse(raw) as Record<string, Object>
      const out: Record<string, Object> = {}
      const keys = Object.keys(parsed)
      for (let i = 0; i < keys.length; i++) {
        const n = Number(keys[i])
        if (Number.isNaN(n) || n === 0) {
          continue
        }
        let mapped = n
        if (n > 0) {
          const target = map[keys[i]]
          if (target === undefined) {
            continue
          }
          mapped = target
        }
        const mappedKey = String(mapped)
        if (out[mappedKey] === undefined) {
          out[mappedKey] = parsed[keys[i]]
        }
      }
      return JSON.stringify(out)
    } catch (error) {
      return raw
    }
  }

  // 三态位 → 0 跟随 / 1 置位 / 2 清位
  private static siteTri(enabled: number, flags: number, bit: number): number {
    if ((enabled & bit) === 0) {
      return 0
    }
    return (flags & bit) !== 0 ? 1 : 2
  }

  private static decodeText(value: string): string | null {
    if (value === '') {
      return ''
    }
    try {
      return BackupCrypto.utf8Decode(BackupCrypto.base64Decode(value)).trim()
    } catch (error) {
      console.error('Invalid encoded backup text')
      return null
    }
  }

  private static mergeSettings(settings: Record<string, Object>, record: Record<string, Object>,
    local?: Record<string, Object>): void {
    for (const key of Object.keys(record)) {
      const value = record[key]
      if (typeof value === 'string' || typeof value === 'boolean' ||
        (typeof value === 'number' && Number.isSafeInteger(value))) {
        settings[key] = value
        if (local !== undefined && isBackupSettingKey(key)) {
          local[key] = value
        }
      }
    }
  }

  // 独立 JSON 和 settings.txt 共用字段转换。仅 ZIP 可通过 readFile 读取附件。
  static async applySettingsTxt(source: string | Record<string, Object>, readFile: (name: string) => string | null,
    s: AppSettings, context?: Context, forSync: boolean = false, expectedRevision: number = -1,
    receiptKey: string = '', operationId: string = '',
    restoreImage?: (name: string, logo: boolean) => Promise<string>,
    beforeFileWrite?: (path: string) => void): Promise<number> {
    const settings: Record<string, Object> = {}
    const kv: Record<string, Object> = {}
    if (typeof source !== 'string') {
      // 本机快照直接恢复。混合记录保留本机字段，再合并转换结果，一次提交。
      if (Object.keys(source).length === 0) {
        throw new Error('Empty settings record')
      }
      if (Object.keys(source).every(isBackupSettingKey)) {
        await s.applyBackupKv(source)
        return -1
      }
      BackupSettings.mergeSettings(settings, source, kv)
    }
    const settingsData: Record<string, Object>[] = []
    const siteConfLines: Record<string, Object>[] = []
    const scriptLines: Record<string, Object>[] = []
    const filterLines: Record<string, Object>[] = []
    const lines = typeof source === 'string' ? source.split('\n') : []
    for (let i = 0; i < lines.length; i++) {
      const lineText = lines[i].trim()
      if (lineText === '') {
        continue
      }
      try {
        const parsed = JSON.parse(lineText) as Record<string, Object>
        const keys = Object.keys(parsed)
        if (keys.length === 0) {
          continue
        }
        const type = keys[0]
        const inner = parsed[type]
        if (typeof inner !== 'object' || inner === null || Array.isArray(inner)) {
          continue
        }
        const obj = inner as Record<string, Object>
        if (type === 'settings') {
          BackupSettings.mergeSettings(settings, obj)
        } else if (type === 'settingsData') {
          settingsData.push(obj)
        } else if (type === 'siteConf') {
          siteConfLines.push(obj)
        } else if (type === 'script') {
          scriptLines.push(obj)
        } else if (type === 'filters') {
          filterLines.push(obj)
        }
      } catch (error) {
        throw new Error('Invalid settings record')
      }
    }
    const customFilters = readFile('filters-custom.txt')
    const st = Object.keys(settings).length > 0 ? settings : null
    if (st === null && settingsData.length === 0 && siteConfLines.length === 0 &&
      scriptLines.length === 0 && filterLines.length === 0 && !customFilters) {
      if (!forSync) {
        throw new Error('No readable settings in backup')
      }
      return -1
    }
    // ---- settings 行 ----
    if (st !== null) {
      BackupSettings.mergeSharedFlags(st, s)
      if (typeof st['nightcss'] === 'boolean') {
        kv['nightCss'] = st['nightcss']
      }
      const home = BackupSettings.getString(st, 'home', '')
      if (typeof st['home'] === 'string') {
        if (home === 'about:blank') {
          kv['homepageMode'] = 2
        } else if (home === 'about:bookmarks') {
          kv['homepageMode'] = 3
        } else if (home === '' || home === 'about:home') {
          kv['homepageMode'] = 0
        } else {
          kv['homepageMode'] = 1
          kv['homeUrl'] = home
        }
      }
      const language = BackupSettings.getString(st, 'language', '')
      if (language === 'zh-CN' || language === 'zh-Hans' || language === 'zh') {
        kv['appLanguage'] = 1
      } else if (language === 'en-US' || language === 'en') {
        kv['appLanguage'] = 2
      } else if (st['language'] === '' || language === 'default') {
        kv['appLanguage'] = 0
      }
      if (typeof st['textsize'] === 'number') {
        const size = st['textsize'] as number
        kv['textZoom'] = size > 5 ? size : [100, 130, 115, 100, 85, 70][Math.max(0, size)]
      }
      if (typeof st['searchsuggestion'] === 'number') {
        kv['searchsuggestion'] = st['searchsuggestion'] as number
      }
      const intKeys: Record<string, string> = {
        'keyback': 'keyback',
        'keyforward': 'keyforward',
        'keyhome': 'keyhome',
        'keytab': 'keytab',
        'keymenu': 'keymenu',
        'gesturetoolbarleft': 'gesturetoolbarleft',
        'gesturetoolbarright': 'gesturetoolbarright',
        'restoreclosedtabs': 'restoreclosedtabs',
        'cleardataonexit2': 'clearOnExit',
        'nightfilter': 'nightFilter',
        'readertextsize': 'readerFontSize',
        'readerthemecolor': 'readerTheme'
      }
      const intKeyNames = Object.keys(intKeys)
      for (let i = 0; i < intKeyNames.length; i++) {
        const androidKey = intKeyNames[i]
        const v = st[androidKey]
        if (typeof v === 'number') {
          kv[intKeys[androidKey]] = v
        }
      }
      // 旧备份曾将全屏布尔值写到自动隐藏字段。
      const legacy = st['version'] === 14 && typeof st['webflag2'] === 'number'
      const hide = BackupSettings.getNumber(st, 'fullscreenmode', -1)
      if (legacy && hide >= 0) {
        kv['fullScreen'] = hide !== 0
      } else if (hide >= 0 && hide <= 2) {
        kv['toolbarAutoHide'] = hide
      }
      if (typeof st['disabledvideogestures'] === 'number') {
        kv['videoGestureFlags'] = (~(st['disabledvideogestures'] as number)) & 15
      }
      // screenOrientation（默认 1）：1..4 直传（本工程 orientation 同语义）；
      // 同时写 orientationV2 标记跳过旧枚举迁移
      if (typeof st['screenOrientation'] === 'number') {
        kv['orientation'] = st['screenOrientation'] as number
        kv['orientationV2'] = 1
      }
      // favinfo：宽 bits0-6 / 高 bits7-13 / 圆角 bits14-20 /
      // 隐藏图标 bit21 / 无彩色 bit22 → 鸿蒙分散键
      if (typeof st['favinfo'] === 'number') {
        const favinfo = st['favinfo'] as number
        kv['homeFavWidth'] = favinfo & 127
        kv['homeFavHeight'] = (favinfo >> 7) & 127
        kv['homeFavCorner'] = (favinfo >> 14) & 127
        kv['homeFavIconStyle'] = (favinfo & 2097152) !== 0 ? 1 : 0
        kv['homeFavShadow'] = (favinfo & 4194304) !== 0 ? 1 : 0
      }
      // logoinfo2：宽 bits0-6 / 高 bits7-13 / 圆角 bits14-20 /
      // 字号 bits21-26(6b) / 粗体 bit27 / 斜体 bit28 → 鸿蒙分散键（style 0常规/1粗体/2斜体/3粗斜体）
      if (typeof st['logoinfo2'] === 'number') {
        const logoinfo2 = st['logoinfo2'] as number
        kv['homeLogoWidth'] = logoinfo2 & 127
        kv['homeLogoHeight'] = (logoinfo2 >> 7) & 127
        kv['homeLogoCorner'] = (logoinfo2 >> 14) & 127
        kv['homeLogoSize'] = (logoinfo2 >> 21) & 63
        const bold = (logoinfo2 & 134217728) !== 0
        const italic = (logoinfo2 & 268435456) !== 0
        kv['homeLogoStyle'] = (bold ? 1 : 0) + (italic ? 2 : 0)
      }
      // searchinfo：圆角 bits0-6 / 不透明度 bits7-13 / 描边不透明度 bits14-20 /
      // 描边宽 bits21-23(3b) / 线条样式 bit24 → 鸿蒙分散键
      if (typeof st['searchinfo'] === 'number') {
        const searchinfo = st['searchinfo'] as number
        kv['homePillCorner'] = searchinfo & 127
        kv['homePillOpacity'] = (searchinfo >> 7) & 127
        kv['homePillStrokeOpacity'] = (searchinfo >> 14) & 127
        kv['homePillStrokeWidth'] = (searchinfo >> 21) & 7
        kv['homePillStyle'] = (searchinfo & 16777216) !== 0 ? 1 : 0
      }
      if (typeof st['custominfo'] === 'number') {
        const custominfo = st['custominfo'] as number
        kv['homeAdvEffect'] = custominfo & 1
        kv['homeAdvArea'] = (custominfo >> 1) & 1
        if (!legacy) {
          kv['homeBgOpacity'] = Math.min(100, (custominfo >> 2) & 127)
          kv['homeSearchPosition'] = (custominfo >> 9) & 1
        }
      }
      const layout = st['appui2']
      if (typeof layout === 'number' && layout >= 0 && layout <= 3) {
        kv['appLayout'] = layout
      }
      // urlbox（默认 0）：0标题/1地址/2域名；鸿蒙 addressBarContent 同序
      if (typeof st['urlbox'] === 'number') {
        const urlbox = st['urlbox'] as number
        if (urlbox >= 0 && urlbox <= 2) {
          kv['addressBarContent'] = urlbox
        }
      }
      // logochioce（默认 0）：0默认/1图片/2文字/3HTML/4无；
      // 鸿蒙 homeLogoType 0-4 同序
      if (typeof st['logochioce'] === 'number') {
        const logochioce = st['logochioce'] as number
        if (logochioce >= 0 && logochioce <= 4) {
          kv['homeLogoType'] = logochioce
        }
      }
      // 使用相同键名的整数设置。
      const intDirectKeys: string[] = ['videoorientation', 'cleardata2', 'labflag',
        'bookmarksviewmode', 'bookmarksorder',
        'fab', 'fableftaction', 'fabrightaction', 'fabupaction', 'fabdownaction', 'fabmiddleaction', 'urlbarcolor']
      for (let dk = 0; dk < intDirectKeys.length; dk++) {
        const rawKey = intDirectKeys[dk]
        if (typeof st[rawKey] === 'number') {
          kv[rawKey] = st[rawKey] as number
        }
      }
      const textFields: Record<string, string> = { 'csstheme': 'customCss', 'readercustomcss': 'readerCustomCss' }
      for (const key of Object.keys(textFields)) {
        if (typeof st[key] === 'string') {
          const value = BackupSettings.decodeText(st[key] as string)
          if (value !== null) {
            kv[textFields[key]] = value
          }
        }
      }
      if (typeof st['videoplayer'] === 'string') {
        kv['videoPlayer'] = st['videoplayer']
      }
      if (typeof st['dlmanager'] === 'string') {
        kv['dlManager'] = st['dlmanager'] || 'builtin'
      }
      // displayedmenus / hiddenmenus（逗号数字串 → 本工程字符串 id 数组 JSON）
      if (typeof st['displayedmenus'] === 'string') {
        kv['menuOrder'] = JSON.stringify(menuIdCsvToKeys(st['displayedmenus'] as string))
      }
      if (typeof st['hiddenmenus'] === 'string') {
        kv['menuHidden'] = JSON.stringify(menuIdCsvToKeys(st['hiddenmenus'] as string))
      }
      // 旧版本写入了上次检查的时间戳，不能将其作为更新间隔。
      if (legacy) {
        if (BackupSettings.getNumber(st, 'updater_scripts', 0) > 0) {
          kv['lastScriptUpdate'] = st['updater_scripts']
        }
      } else {
        const intervals: Record<string, string> = {
          'updater_filter_subscriptions': 'ruleAutoUpdate',
          'updater_scripts': 'scriptautoupdate'
        }
        for (const key of Object.keys(intervals)) {
          const days = BackupSettings.getNumber(st, key, -1) / DAY_MS
          if ([0, 1, 3, 7, 15].includes(days)) {
            kv[intervals[key]] = days
          }
        }
      }
      // webflag 位分解
      if (typeof st['webflag'] === 'number') {
        const webflag = st['webflag'] as number
        kv['adBlockOn'] = legacy ? (webflag & 268435456) === 0 : (webflag & 1) !== 0
        if (!legacy) {
          kv['scriptEnabled'] = (webflag & 268435456) === 0
          kv['wifiOnlyImages'] = (webflag & 32) !== 0
          kv['backReloadEnabled'] = (webflag & 512) !== 0
          kv['popupAskFirst'] = (webflag & 32768) !== 0
          kv['geoAskFirst'] = (webflag & 2) !== 0
          kv['cameraAskFirst'] = (webflag & 8388608) !== 0
          kv['micAskFirst'] = (webflag & 16777216) !== 0
          kv['redirectAskFirst'] = (webflag & 134217728) !== 0
          kv['clipboardState'] = (webflag & 262144) !== 0 ? 3 : (webflag & 131072) !== 0 ? 2 : 1
          kv['openAppState'] = (webflag & 67108864) !== 0 ? 3 : (webflag & 33554432) !== 0 ? 2 : 1
        }
        kv['jsEnabled'] = (webflag & 8) !== 0
        kv['noImage'] = (webflag & 16) === 0
        kv['doNotTrack'] = (webflag & 128) !== 0
        kv['desktopAllSites'] = (webflag & 2048) !== 0 ? 1 : 0
        kv['allowDebugWeb'] = (webflag & 4096) !== 0
        kv['cookiesEnabled'] = (webflag & 8192) !== 0
        kv['cookiesBlockThirdParty'] = (webflag & 16384) === 0
        kv['forceZoom'] = (webflag & 524288) !== 0
        kv['doNotSell'] = (webflag & 65536) !== 0
        kv['disableWebRtc'] = (webflag & 536870912) !== 0
      }
      // webflag2：bit0 = 自定义 UA 兼容规整
      if (typeof st['webflag2'] === 'number') {
        const webflag2 = st['webflag2'] as number
        kv['simplifyUa'] = (webflag2 & 1) !== 0
      }
      if (typeof st['appflag'] === 'number') {
        const appflag = st['appflag'] as number
        if (!legacy) {
          kv['fullScreen'] = (appflag & 1) !== 0
          kv['adBlockBuiltin'] = (appflag & 64) !== 0
          kv['videoGesture'] = (appflag & 128) !== 0
          kv['undoCloseToast'] = (appflag & 512) !== 0
          kv['readerConfirm'] = (appflag & 8192) !== 0
          kv['searchToolbarEnabled'] = (appflag & 32768) === 0
        }
        kv['toolbarColorAdapt'] = (appflag & 2) !== 0
        kv['tabBarEnabled'] = (appflag & 256) !== 0
        kv['autoSniffButton'] = (appflag & 4) !== 0
        kv['disableCustomTabs'] = (appflag & 262144) !== 0
        kv['swipeSwitchTab'] = (appflag & 32) !== 0
        kv['volumePageFlip'] = (appflag & 8) !== 0
      }
      // 桌面 UA（duachoice/duastring）
      const duachoice = BackupSettings.getNumber(st, 'duachoice', -1000)
      if (duachoice === 0) {
        kv['desktopUaKey'] = 'win_chrome'
      } else if (duachoice === -4) {
        kv['desktopUaKey'] = 'win_ie11'
      } else if (duachoice === -5) {
        kv['desktopUaKey'] = 'mac'
      } else if (duachoice >= 1) {
        kv['desktopUaKey'] = 'custom'
        kv['desktopCustomUa'] = BackupSettings.getString(st, 'duastring', '')
      }
      const searchtoolbarorder = BackupSettings.getString(st, 'searchtoolbarorder', '')
      if (typeof st['searchtoolbarorder'] === 'string') {
        kv['searchToolbarOrder'] = searchtoolbarorder
      }
      const searchtoolbardisabled = BackupSettings.getString(st, 'searchtoolbardisabled', '')
      if (typeof st['searchtoolbardisabled'] === 'string') {
        kv['searchToolbarDisabled'] = searchtoolbardisabled
      }
      // searchshortcuts：搜索快捷词 JSON 串，原样存储，
      // 引擎 id 键在 settingsData 合并后重映射
      const searchshortcuts = BackupSettings.getString(st, 'searchshortcuts', '')
      if (typeof st['searchshortcuts'] === 'string') {
        kv['searchshortcuts'] = searchshortcuts
      }
      const logoPath = BackupSettings.getString(st, 'logoPath', '')
      if (logoPath !== '') {
        // 附件缺失时保留本机图标，不能将其他设备的绝对路径作为图片来源。
        kv['homeLogoType'] = s.homeLogoType
        const path = await restoreImage?.(logoPath, true) ?? ''
        if (path !== '') {
          kv['homeLogoType'] = 1
          kv['homeLogoImage'] = path
        }
      } else if (typeof st['taghome'] === 'string') {
        const content = BackupSettings.decodeText(st['taghome'] as string)
        if (content !== null) {
          const type = BackupSettings.getNumber(st, 'logochioce',
            content === '<br>' ? 4 : content.includes('<') ? 3 : content === '' ? 0 : 2)
          if (type === 2 || type === 3) {
            kv['homeLogoType'] = type
            kv[type === 2 ? 'homeLogoText' : 'homeLogoHtml'] = content
          } else if (type === 4 || type === 0) {
            kv['homeLogoType'] = type
          } else if (type === 1) {
            kv['homeLogoType'] = s.homeLogoType
          }
        }
      }
      const background = BackupSettings.getString(st, 'backgroundPath', '')
      if (background !== '') {
        const path = await restoreImage?.(background, false) ?? ''
        if (path !== '') {
          kv['homeBgImage'] = path
          kv['homeThemeColor'] = ''
          kv['homeBgColor'] = ''
        }
      }
      if (typeof st['urlbarcolor'] === 'number' && (st['urlbarcolor'] as number) < 0 && st['urlbarcolor'] !== -1 &&
        (background === '' || kv['homeBgImage'] !== undefined)) {
        kv['homeBgColor'] = '#' + hex6(st['urlbarcolor'] as number)
      }
    }

    // 模板和 UA 内容标识记录，标题可以重名。正数 ID 只在各自的库内有效。
    const engines: CustomEngineRec[] = forSync ? [] : s.customEngines.slice()
    const uaList: CustomUaEntry[] = forSync ? [] : s.customUaList.slice()
    const engineIdMap: Record<string, number> = {}
    const uaById: Record<string, CustomUaEntry> = {}
    let maxEngineId = engines.reduce((max: number, engine: CustomEngineRec): number => Math.max(max, engine.id), 0)
    let selectedEngineId = -1
    let uachoice = BackupSettings.getNumber(st, 'uachoice', -1000)
    const uastring = BackupSettings.getString(st, 'uastring', '')
    for (const rec of settingsData) {
      const type = BackupSettings.getNumber(rec, 'type', 0)
      const id = BackupSettings.getNumber(rec, 'id', 0)
      const content = BackupSettings.getString(rec, 'content', '')
      if (content === '') {
        continue
      }
      const title = BackupSettings.getString(rec, 'title', '') || content
      const selected = BackupSettings.getBool(rec, 'selected', false)
      if (type === 2) {
        let engine = engines.find((item: CustomEngineRec): boolean => item.template === content)
        if (engine === undefined) {
          engine = new CustomEngineRec(title, content, ++maxEngineId)
          engines.push(engine)
        }
        engineIdMap[String(id)] = engine.id
        if (selected) {
          selectedEngineId = engine.id
        }
      } else if (type === 1) {
        let entry = uaList.find((item: CustomUaEntry): boolean => item.ua === content)
        if (entry === undefined) {
          entry = new CustomUaEntry(title, content)
          uaList.push(entry)
        }
        uaById[String(id)] = entry
        if (selected) {
          uachoice = id
        }
      }
    }
    const choiceId = BackupSettings.getNumber(st, 'search2', 0)
    const template = BackupSettings.getString(st, 'searchurl', '')
    if (choiceId > 0 && engineIdMap[String(choiceId)] === undefined && template !== '') {
      let fallback = engines.find((engine: CustomEngineRec): boolean => engine.template === template)
      if (fallback === undefined) {
        fallback = new CustomEngineRec(template, template, ++maxEngineId)
        engines.push(fallback)
      }
      engineIdMap[String(choiceId)] = fallback.id
    }
    if (forSync || engines.length !== s.customEngines.length) {
      kv['customEngines'] = JSON.stringify(engines)
      if (forSync && engines.length === 0) {
        kv['customEngineTemplate'] = ''
      }
    }
    if (forSync || uaList.length !== s.customUaList.length) {
      kv['customUaList'] = JSON.stringify(uaList)
    }
    const desktopId = BackupSettings.getNumber(st, 'duachoice', 0)
    if (desktopId > 0 && uaById[String(desktopId)] !== undefined) {
      kv['desktopCustomUa'] = uaById[String(desktopId)].ua
    }
    const mappedId = selectedEngineId > 0 ? selectedEngineId : engineIdMap[String(choiceId)]
    if (mappedId !== undefined) {
      kv['engineKey'] = `custom:${mappedId}`
    } else if (choiceId < 0) {
      const builtin = builtinKeyById(choiceId)
      if (builtin !== null) {
        kv['engineKey'] = builtin
      }
    }
    const orderRaw = typeof kv['searchToolbarOrder'] === 'string' ? kv['searchToolbarOrder'] as string : ''
    if (orderRaw !== '') {
      kv['searchToolbarOrder'] = BackupSettings.remapIdList(orderRaw, engineIdMap)
    }
    const disabledRaw = typeof kv['searchToolbarDisabled'] === 'string'
      ? kv['searchToolbarDisabled'] as string : ''
    if (disabledRaw !== '') {
      kv['searchToolbarDisabled'] = BackupSettings.remapIdList(disabledRaw, engineIdMap)
    }
    // searchshortcuts：引擎 id JSON 键重映射
    const shortcutsRaw = typeof kv['searchshortcuts'] === 'string'
      ? kv['searchshortcuts'] as string : ''
    if (shortcutsRaw !== '') {
      kv['searchshortcuts'] = BackupSettings.remapShortcutJson(shortcutsRaw, engineIdMap)
    }
    if (uachoice > 0) {
      const ua = uaById[String(uachoice)]?.ua ?? uastring
      if (ua !== '') {
        kv['uaKey'] = 'custom'
        kv['customUa'] = ua
      }
    } else if (uachoice !== -1000) {
      kv['uaKey'] = BackupSettings.presetKey(uachoice)
    }

    // ---- siteConf 位分解 ----
    if (siteConfLines.length > 0 || forSync) {
      const sites = new Map<string, SiteSetting>()
      for (let i = 0; !forSync && i < s.siteSettings.length; i++) {
        const existing = s.siteSettings[i]
        sites.set(existing.host, existing)
      }
      for (let i = 0; i < siteConfLines.length; i++) {
        const lineObj = siteConfLines[i]
        const hosts = Object.keys(lineObj)
        for (let j = 0; j < hosts.length; j++) {
          const host = hosts[j]
          if (host === '') {
            continue
          }
          const conf = lineObj[host]
          if (typeof conf !== 'object' || conf === null || Array.isArray(conf)) {
            continue
          }
          const confObj = conf as Record<string, Object>
          if (typeof confObj['flags'] !== 'number') {
            continue
          }
          const enabled = BackupSettings.getNumber(confObj, 'enabled', 0)
          const flags = BackupSettings.getNumber(confObj, 'flags', 0)
          const site = new SiteSetting(host)
          site.enabled = (enabled & flags & 1) !== 0
          site.javaScriptMode = BackupSettings.siteTri(enabled, flags, 2)
          site.imageMode = BackupSettings.siteTri(enabled, flags, 4)
          site.adBlockMode = BackupSettings.siteTri(enabled, flags, 16)
          site.desktopMode = BackupSettings.siteTri(enabled, flags, 8)
          site.incognitoMode = BackupSettings.siteTri(enabled, flags, 32)
          site.backReloadMode = BackupSettings.siteTri(enabled, flags, 131072)
          site.redirectMode = BackupSettings.siteTri(enabled, ~flags, 1024)
          site.javaScript = site.javaScriptMode !== 2
          site.noImage = site.imageMode === 2
          site.allowAds = site.adBlockMode === 2
          site.pcMode = site.desktopMode === 1
          const modes = DENY_BITS.map((bit: number, index: number): number =>
            (enabled & flags & ASK_BITS[index]) !== 0 ? 3 : BackupSettings.siteTri(enabled, ~flags, bit))
          site.clipboardMode = modes[0]
          site.openAppMode = modes[1]
          site.geoMode = modes[2]
          site.cameraMode = modes[3]
          site.micMode = modes[4]
          const choice = BackupSettings.getNumber(confObj, 'uachoice', -1000)
          if (choice > 0 || choice === -999) {
            const ua = choice === -999 ? BackupSettings.getString(confObj, 'uastring', '') :
              BackupSettings.getString(confObj, 'uafallback', '') || (uaById[String(choice)]?.ua ?? '')
            if (ua !== '') {
              site.uaMode = 'custom'
              site.customUa = ua
            }
          } else if (choice !== -1000) {
            site.uaMode = BackupSettings.presetKey(choice)
          }
          const textSize = BackupSettings.getNumber(confObj, 'textsize', 0)
          if (textSize > 0) {
            site.fontZoom = textSize
          }
          sites.set(host, site)
        }
      }
      kv['siteSettings'] = JSON.stringify(Array.from(sites.values()))
    }

    const importedScripts: UserScriptRec[] = []
    if (scriptLines.length > 0 || forSync) {
      const scripts = s.userScripts.filter((item: UserScriptRec): boolean => !forSync || item.id < 0)
      let nextId = s.userScripts.reduce((next: number, item: UserScriptRec): number =>
        Math.max(next, item.id + 1), Math.max(1, s.scriptNextId))
      for (const line of scriptLines) {
        const name = BackupSettings.getString(line, 'name', '')
        const url = BackupSettings.getString(line, 'url', '')
        const scriptId = BackupSettings.getString(line, 'scriptId', '')
        const path = BackupSettings.getString(line, 'path', '')
        const updated = BackupSettings.getNumber(line, 'lastUpdated', 1)
        const enabled = BackupSettings.getBool(line, 'enabled', false)
        const source = forSync ? s.userScripts : scripts
        let target = source.findIndex((item: UserScriptRec): boolean =>
          item.id >= 0 && scriptId !== '' && scriptIdOf(item) === scriptId)
        if (target < 0) {
          target = source.findIndex((item: UserScriptRec): boolean => item.id >= 0 &&
            (url !== '' ? item.downloadUrl === url : scriptId === '' && name !== '' &&
              item.name === name && item.downloadUrl === ''))
        }
        const previous = target >= 0 ? source[target] : null
        const previousTime = previous === null ? 0 :
          Math.max(previous.lastUpdatedAt, loadScriptMeta(previous.id)?.lastUpdatedAt ?? 0)
        let code = ''
        if (forSync || previous === null || updated > previousTime) {
          const inline = BackupSettings.getString(line, 'code', '')
          if (inline !== '') {
            try {
              code = await decodeSyncScript(inline)
            } catch (error) {
              throw new Error('Invalid script attachment')
            }
          }
          if (code === '' && path !== '') {
            code = readFile(path) ?? ''
            if (code === '') {
              throw new Error('Missing script attachment')
            }
          }
          if (code === '' && forSync) {
            code = previous !== null && previous.downloadUrl === url ? previous.code :
              (url !== '' ? await fetchScriptText(url) ?? '' : '')
            if (code === '') {
              throw new Error('Cannot restore synced script')
            }
          }
        }
        if (code === '' && previous !== null && !forSync) {
          const retained = UserScriptRec.fromJson(JSON.parse(JSON.stringify(previous)) as Record<string, Object>)
          if (retained !== null) {
            retained.enabled = enabled
            scripts[target] = retained
          }
          continue
        }
        if (code === '' && url === '') {
          continue
        }
        const rec = parseUserScriptMeta(code, url) ?? new UserScriptRec()
        rec.id = previous?.id ?? nextId++
        rec.name = name || rec.name || url
        rec.code = code
        rec.enabled = enabled
        rec.downloadUrl = url || rec.downloadUrl
        rec.scriptId = scriptId || rec.scriptId
        rec.lastUpdatedAt = code !== '' ? updated : 0
        rec.userOverrides = BackupSettings.getString(line, 'userOverrides', '')
        if (rec.userOverrides !== '') {
          try {
            const custom = JSON.parse(rec.userOverrides) as Record<string, Object>
            const at = BackupSettings.getNumber(custom, 'runAt', 0)
            if ([1, 2, 4, 8].includes(at)) {
              rec.runAt = at
            }
            rec.includes = JSON.stringify(parseJsonArray(rec.includes)
              .concat(parseJsonArray(BackupSettings.getString(custom, 'matches', '[]')))
              .concat(parseJsonArray(BackupSettings.getString(custom, 'includes', '[]'))))
            rec.excludes = JSON.stringify(parseJsonArray(rec.excludes)
              .concat(parseJsonArray(BackupSettings.getString(custom, 'excludeMatches', '[]')))
              .concat(parseJsonArray(BackupSettings.getString(custom, 'excludes', '[]'))))
          } catch (error) {
            console.error('Invalid script overrides')
          }
        }
        if (!forSync && target >= 0) {
          scripts[target] = rec
        } else {
          scripts.push(rec)
        }
        if (!forSync && rec.resources !== '') {
          importedScripts.push(rec)
        }
      }
      kv['userScripts'] = JSON.stringify(scripts)
      kv['scriptNextId'] = nextId
    }

    // 解码结束后检查快照，避免网络与解码等待期间覆盖用户的新修改。
    if (forSync && s.mutationRevision !== expectedRevision) {
      throw new Error('Local settings changed during synchronization')
    }
    // ---- filters：订阅按 url 合并 + 规则文件落盘 ----
    let subsChanged = false
    let firstUrl = ''
    let newKeySeq = 0
    const subscriptions = s.ruleSubscriptions.map((sub: RuleSubEntry): RuleSubEntry =>
      new RuleSubEntry(sub.key, sub.name, sub.url, forSync ? false : sub.enabled,
        sub.ruleCount, sub.lastUpdate, sub.isPreset))
    for (let i = 0; i < filterLines.length; i++) {
      const lineObj = filterLines[i]
      const url = BackupSettings.getString(lineObj, 'url', '')
      if (url === '') {
        continue
      }
      if (firstUrl === '') {
        firstUrl = url
      }
      const title = BackupSettings.getString(lineObj, 'title', '')
      const enabled = BackupSettings.getBool(lineObj, 'enabled', false)
      const lastUpdated = BackupSettings.getNumber(lineObj, 'lastUpdated', 0)
      const path = BackupSettings.getString(lineObj, 'path', '')
      let ruleContent = ''
      if (path !== '') {
        const fileContent = readFile(path)
        if (fileContent === null) {
          throw new Error('Missing filter attachment')
        }
        ruleContent = fileContent
      }
      let targetIdx = -1
      for (let j = 0; j < subscriptions.length; j++) {
        if (subscriptions[j].url === url) {
          targetIdx = j
          break
        }
      }
      if (targetIdx >= 0) {
        const sub = subscriptions[targetIdx]
        if (sub.enabled !== enabled) {
          sub.enabled = enabled
          subsChanged = true
        }
        if (context !== undefined && ruleContent !== '' && (forSync || sub.lastUpdate < (lastUpdated || 1))) {
          beforeFileWrite?.(RuleCache.textPath(context, sub.key))
          RuleCache.write(context, sub.key, ruleContent)
          sub.lastUpdate = lastUpdated
          sub.ruleCount = BackupSettings.getNumber(lineObj, 'size', 0)
          subsChanged = true
        }
      } else {
        const key = `c${Date.now()}${newKeySeq}`
        newKeySeq++
        const entry = new RuleSubEntry(key, title !== '' ? title : url, url, enabled,
          ruleContent !== '' ? BackupSettings.getNumber(lineObj, 'size', 0) : 0, ruleContent !== '' ? lastUpdated : 0, false)
        subscriptions.push(entry)
        if (context !== undefined && ruleContent !== '') {
          beforeFileWrite?.(RuleCache.textPath(context, key))
          RuleCache.write(context, key, ruleContent)
        }
        subsChanged = true
      }
    }
    if (forSync) {
      kv['ruleSubscriptions'] = JSON.stringify(subscriptions.filter((sub: RuleSubEntry): boolean =>
        sub.isPreset || filterLines.some((record: Record<string, Object>): boolean => record['url'] === sub.url)))
    } else if (subsChanged) {
      kv['ruleSubscriptions'] = s.serializeRuleSubs(subscriptions)
    }
    if (firstUrl !== '') {
      kv['ruleSubUrl'] = firstUrl
    }
    if (customFilters !== null && customFilters !== '') {
      // 本地与备份自定义规则逐行并集去重
      const merged = new Set<string>()
      const sources: string[] = [s.customRulesText, customFilters]
      for (let sIdx = 0; sIdx < sources.length; sIdx++) {
        const parts = sources[sIdx].split('\n')
        for (let i = 0; i < parts.length; i++) {
          const ruleLine = parts[i].trim()
          if (ruleLine !== '') {
            merged.add(ruleLine)
          }
        }
      }
      const text = Array.from(merged).join('\n')
      kv['customRulesText'] = text
      kv['customRules'] = JSON.stringify(s.rulesFromText(text))
    }

    if (forSync) {
      return await s.applySyncedKv(kv, expectedRevision, receiptKey, operationId)
    }
    if (Object.keys(kv).length === 0) {
      if (filterLines.length > 0 && filterLines.every((line: Record<string, Object>): boolean =>
        typeof line['url'] === 'string' && line['url'] !== '')) {
        return -1
      }
      throw new Error('No supported settings in backup')
    }
    const orientation = s.orientation
    await s.applyBackupKv(kv)
    if (context !== undefined && orientation !== s.orientation) {
      applyOrientationSetting(context)
    }
    for (const script of importedScripts) {
      prefetchScriptResources(script)
    }
    return -1
  }
}
