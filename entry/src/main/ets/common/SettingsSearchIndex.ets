// 设置内搜索：全部设置条目的集中索引（对齐原版 7.5.0 mark/via/settings/search 48 个 provider）
import { i18n } from '@kit.LocalizationKit'
// 条目 = { label: 展示文案, desc: 副标题(可选), crumbs: 面包屑, keywords: 额外关键词,
//          route: 点击结果跳转的路由名, params: 路由参数, targetId: 目标页内行定位 id }
// targetId 与各设置子页中行的 searchId 一一对应；params 支持
// {"target": "..."}（行定位）、{"section": "..."}（定制页分区）、{"syncMode": 0|1}（同步页）
import { isChineseChar, buildTokenSets, PinyinTokens } from './Pinyin'

export class SettingsIndexEntry {
  label: ResourceStr
  desc?: ResourceStr
  crumbs: ResourceStr[]
  keywords: string[]
  route: string
  params?: string
  targetId: string

  constructor(label: ResourceStr, route: string, crumbs: ResourceStr[], keywords: string[],
    targetId: string, desc?: ResourceStr, params?: string) {
    this.label = label
    this.desc = desc
    this.crumbs = crumbs
    this.keywords = keywords
    this.route = route
    this.params = params
    this.targetId = targetId
  }
}
// hb/b4.e4（原版面包屑：通用）
function g_hb_b4_e4(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.general')]
  return [
    new SettingsIndexEntry($r('app.string.sync'), 'syncPage', crumbs, [] as string[], 'ssi_b4_26'),
    new SettingsIndexEntry($r('app.string.browser_ua'), 'uaPage', crumbs, ['UA', 'user agent'], 'mark_via_settings_site_UserAgentSettingsFragment_1'),
    new SettingsIndexEntry($r('app.string.clear_data'), 'settingsGeneral', crumbs, [] as string[], 'ssi_b4_3'),
    new SettingsIndexEntry($r('app.string.ad_block'), 'settingsAdBlock', crumbs, [] as string[], 'ssi_b4_4'),
    new SettingsIndexEntry($r('app.string.site_settings'), 'siteSettings', crumbs, [] as string[], 'ssi_b4_5'),
    new SettingsIndexEntry($r('app.string.password_manager'), 'settingsGeneral', crumbs, [] as string[], 'ssi_b4_36'),
    new SettingsIndexEntry($r('app.string.night_mode'), 'settingsNight', crumbs, [] as string[], 'ssi_b4_6'),
    new SettingsIndexEntry($r('app.string.reader_mode'), 'settingsReader', crumbs, [] as string[], 'ssi_b4_30'),
    new SettingsIndexEntry($r('app.string.toolbar_settings'), 'toolbarCustom', crumbs, [] as string[], 'ssi_b4_32'),
    new SettingsIndexEntry($r('app.string.customize_menu'), 'menuCustom', crumbs, [] as string[], 'ssi_b4_28'),
    new SettingsIndexEntry($r('app.string.customize_long_press_menu'), 'longPressCustom', crumbs, [] as string[], 'ssi_b4_37'),
    new SettingsIndexEntry($r('app.string.language'), 'settingsGeneral', crumbs, ['language'], 'ssi_b4_9'),
    new SettingsIndexEntry($r('app.string.home_page'), 'settingsGeneral', crumbs, [] as string[], 'ssi_b4_10'),
    new SettingsIndexEntry($r('app.string.search_settings'), 'settingsSearch', crumbs, [] as string[], 'ssi_b4_31'),
    new SettingsIndexEntry($r('app.string.ai_settings'), 'aiSettings', crumbs, [] as string[], 'ssi_b4_34'),
    new SettingsIndexEntry($r('app.string.screen_orientation'), 'settingsGeneral', crumbs, [] as string[], 'ssi_b4_13'),
    new SettingsIndexEntry($r('app.string.orig_go'), 'settingsGeneral', crumbs, ['下载路径', 'download directory'], 'ssi_b4_14'),
    new SettingsIndexEntry($r('app.string.orig_bf'), 'settingsGeneral', crumbs, [] as string[], 'ssi_b4_15'),
    new SettingsIndexEntry($r('app.string.orig_in'), 'settingsGeneral', crumbs, [] as string[], 'ssi_b4_27'),
    new SettingsIndexEntry($r('app.string.orig_dr'), 'settingsGeneral', crumbs, [] as string[], 'ssi_b4_18'),
    new SettingsIndexEntry($r('app.string.orig_jn'), 'fontPage', crumbs, [] as string[], 'ssi_b4_35'),
    new SettingsIndexEntry($r('app.string.orig_to'), 'settingsGesture', crumbs, [] as string[], 'ssi_b4_19'),
    new SettingsIndexEntry($r('app.string.orig_l6'), 'settingsGeneral', crumbs, [] as string[], 'ssi_b4_20'),
    new SettingsIndexEntry($r('app.string.orig_l1'), 'settingsGeneral', crumbs, [] as string[], 'ssi_b4_21'),
    new SettingsIndexEntry($r('app.string.orig_f7'), 'settingsGeneral', crumbs, [] as string[], 'ssi_b4_22'),
    new SettingsIndexEntry($r('app.string.orig_s3'), 'settingsGeneral', crumbs, ['恢复标签', '保留标签'], 'ssi_b4_23'),
    new SettingsIndexEntry($r('app.string.orig_tz'), 'settingsGeneral', crumbs, [] as string[], 'ssi_b4_33'),
    new SettingsIndexEntry($r('app.string.orig_ti'), 'settingsGeneral', crumbs, [] as string[], 'ssi_b4_24'),
  ]
}

// hb/u.k3（原版面包屑：通用 > 同步 > 云同步）
function g_hb_u_k3(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.general'), $r('app.string.sync'), $r('app.string.orig_tm')]
  return [
    new SettingsIndexEntry('从云端同步', 'syncPage', crumbs, [] as string[], 'mark_via_settings_AccountFragment_4', '{"syncMode":0}'),
    new SettingsIndexEntry('上传到云端', 'syncPage', crumbs, [] as string[], 'mark_via_settings_AccountFragment_5', '{"syncMode":0}'),
    new SettingsIndexEntry('注销账号', 'syncPage', crumbs, [] as string[], 'mark_via_settings_AccountFragment_6', '{"syncMode":0}'),
    new SettingsIndexEntry('登录/注册', 'syncPage', crumbs, [] as string[], 'mark_via_settings_AccountFragment_1', '{"syncMode":0}'),
    new SettingsIndexEntry('云同步服务器', 'syncPage', crumbs, [] as string[], 'mark_via_settings_AccountFragment_3', '{"syncMode":0}'),
  ]
}

// nb/n.h3（原版面包屑：通用 > 同步 > WebDAV）
function g_nb_n_h3(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.general'), $r('app.string.sync'), 'WebDAV']
  return [
    new SettingsIndexEntry('WebDAV', 'syncPage', crumbs, [] as string[], 'mark_via_syncing_SyncingFragment_2', '{"syncMode":1}'),
    new SettingsIndexEntry('自动同步', 'syncPage', crumbs, [] as string[], 'mark_via_syncing_SyncingFragment_3', '{"syncMode":1}'),
    new SettingsIndexEntry('同步的数据', 'syncPage', crumbs, [] as string[], 'mark_via_syncing_SyncingFragment_4', '{"syncMode":1}'),
    new SettingsIndexEntry('手动同步', 'syncPage', crumbs, [] as string[], 'mark_via_syncing_SyncingFragment_5', '{"syncMode":1}'),
  ]
}

// hb/w7.s3（原版面包屑：通用 > 浏览器标识）
function g_hb_w7_s3(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.general'), $r('app.string.browser_ua')]
  return [
    new SettingsIndexEntry($r('app.string.orig_a12'), 'uaPage', crumbs, [] as string[], 'ssi_w7_1'),
    new SettingsIndexEntry($r('app.string.orig_a13'), 'uaPage', crumbs, [] as string[], 'ssi_w7_2'),
  ]
}

// y7/d.j3（原版面包屑：通用 > 广告拦截）
function g_y7_d_j3(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.general'), $r('app.string.ad_block')]
  return [
    new SettingsIndexEntry($r('app.string.ad_block'), 'settingsAdBlock', crumbs, [] as string[], 'ssi_d_1'),
    new SettingsIndexEntry($r('app.string.orig_hj'), 'settingsAdBlock', crumbs, [] as string[], 'ssi_d_2'),
    new SettingsIndexEntry($r('app.string.custom_rules'), 'rules', crumbs, [] as string[], 'ssi_d_3'),
    new SettingsIndexEntry($r('app.string.orig_jf'), 'ruleSub', crumbs, [] as string[], 'ssi_d_4'),
    new SettingsIndexEntry($r('app.string.orig_ia'), 'settingsAdBlock', crumbs, [] as string[], 'ssi_d_5'),
  ]
}

// y7/t0.F3（原版面包屑：通用 > 广告拦截 > 规则订阅）
function g_y7_t0_F3(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.general'), $r('app.string.ad_block'), $r('app.string.orig_jf')]
  return [
    new SettingsIndexEntry($r('app.string.auto_update'), 'ruleSub', crumbs, [] as string[], 'ssi_t0_2'),
  ]
}

// jb/y4.l3（原版面包屑：通用 > 网站设定）
function g_jb_y4_l3(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.general'), $r('app.string.site_settings')]
  return [
    new SettingsIndexEntry($r('app.string.all_sites'), 'siteAll', crumbs, [] as string[], 'ssi_y4_1'),
    new SettingsIndexEntry($r('app.string.text_size'), 'fontSettings', crumbs, [] as string[], 'mark_via_settings_site_TextSizeSettingsFragment_1'),
    new SettingsIndexEntry($r('app.string.browser_ua'), 'uaPage', crumbs, [] as string[], 'mark_via_settings_site_UserAgentSettingsFragment_1'),
    new SettingsIndexEntry($r('app.string.pc_mode'), 'desktopMode', crumbs, [] as string[], 'mark_via_settings_site_DesktopModeSettingsFragment_1'),
    new SettingsIndexEntry($r('app.string.orig_kt'), 'imageSetting', crumbs, [] as string[], 'mark_via_settings_site_ImagesSettingsFragment_1'),
    new SettingsIndexEntry('JavaScript', 'jsSetting', crumbs, [] as string[], 'mark_via_settings_site_JavaScriptSettingsFragment_1'),
    new SettingsIndexEntry('Cookies', 'cookiesSetting', crumbs, [] as string[], 'mark_via_settings_site_CookiesSettingsFragment_1'),
    new SettingsIndexEntry($r('app.string.orig_qw'), 'popupSetting', crumbs, [] as string[], 'mark_via_settings_site_PopupsSettingsFragment_1'),
    new SettingsIndexEntry($r('app.string.ad_block'), 'adBlockException', crumbs, [] as string[], 'mark_via_blocker_AdBlockFragment_1'),
    new SettingsIndexEntry($r('app.string.orig_dx'), 'permissionPage', crumbs, [] as string[], 'mark_via_settings_site_ClipboardSettingsFragment_1', '{"kind":"clipboard"}'),
    new SettingsIndexEntry($r('app.string.orig_oz'), 'permissionPage', crumbs, [] as string[], 'mark_via_settings_site_OpenAppSettingsFragment_1', '{"kind":"openapp"}'),
    new SettingsIndexEntry($r('app.string.orig_mh'), 'permissionPage', crumbs, [] as string[], 'mark_via_settings_site_LocationSettingsFragment_1', '{"kind":"geo"}'),
    new SettingsIndexEntry($r('app.string.perm_camera_label'), 'permissionPage', crumbs, [] as string[], 'mark_via_settings_site_CameraSettingsFragment_1', '{"kind":"camera"}'),
    new SettingsIndexEntry($r('app.string.perm_mic_label'), 'permissionPage', crumbs, [] as string[], 'mark_via_settings_site_MicrophoneSettingsFragment_1', '{"kind":"mic"}'),
    new SettingsIndexEntry($r('app.string.orig_q5'), 'permissionPage', crumbs, [] as string[], 'mark_via_settings_site_PageRedirectionSettingsFragment_1', '{"kind":"redirect"}'),
    new SettingsIndexEntry($r('app.string.orig_a1f'), 'permissionPage', crumbs, [] as string[], 'mark_via_settings_site_VibrateSettingsFragment_1', '{"kind":"vibrate"}'),
    new SettingsIndexEntry($r('app.string.orig_r4'), 'permissionPage', crumbs, [] as string[], 'mark_via_settings_site_GoBackWithoutReloadingSettingsFragment_1', '{"kind":"backreload"}'),
  ]
}

// jb/k5.t3（原版面包屑：通用 > 网站设定 > 字体大小）
function g_jb_k5_t3(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.general'), $r('app.string.site_settings'), $r('app.string.text_size')]
  return [
    new SettingsIndexEntry($r('app.string.text_size'), 'fontSettings', crumbs, ['字号', 'font size'], 'ssi_k5_1'),
    new SettingsIndexEntry($r('app.string.orig_jr'), 'fontSettings', crumbs, [] as string[], 'ssi_k5_3'),
    new SettingsIndexEntry($r('app.string.orig_bc'), 'fontSettings', crumbs, [] as string[], 'ssi_k5_2'),
  ]
}

// jb/v5.r3（原版面包屑：通用 > 网站设定 > 浏览器标识）
function g_jb_v5_r3(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.general'), $r('app.string.site_settings'), $r('app.string.browser_ua')]
  return [
    new SettingsIndexEntry($r('app.string.browser_ua'), 'uaPage', crumbs, ['UA', 'user agent'], 'ssi_v5_1'),
    new SettingsIndexEntry($r('app.string.orig_bc'), 'uaException', crumbs, [] as string[], 'ssi_v5_2'),
  ]
}

// jb/r0.q3（原版面包屑：通用 > 网站设定 > 电脑模式）
function g_jb_r0_q3(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.general'), $r('app.string.site_settings'), $r('app.string.pc_mode')]
  return [
    new SettingsIndexEntry($r('app.string.pc_mode'), 'desktopMode', crumbs, [] as string[], 'ssi_r0_1'),
    new SettingsIndexEntry($r('app.string.orig_bc'), 'desktopMode', crumbs, [] as string[], 'ssi_r0_2'),
  ]
}

// jb/n1.r3（原版面包屑：通用 > 网站设定 > 图像）
function g_jb_n1_r3(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.general'), $r('app.string.site_settings'), $r('app.string.orig_kt')]
  return [
    new SettingsIndexEntry($r('app.string.orig_kt'), 'imageSetting', crumbs, [] as string[], 'ssi_n1_1'),
    new SettingsIndexEntry($r('app.string.orig_bc'), 'imageSetting', crumbs, [] as string[], 'ssi_n1_2'),
  ]
}

// jb/y1.q3（原版面包屑：通用 > 网站设定 > JavaScript）
function g_jb_y1_q3(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.general'), $r('app.string.site_settings'), 'JavaScript']
  return [
    new SettingsIndexEntry('JavaScript', 'jsSetting', crumbs, [] as string[], 'ssi_y1_1'),
    new SettingsIndexEntry($r('app.string.orig_bc'), 'jsSetting', crumbs, [] as string[], 'ssi_y1_2'),
  ]
}

// jb/i0.h3（原版面包屑：通用 > 网站设定 > Cookies）
function g_jb_i0_h3(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.general'), $r('app.string.site_settings'), 'Cookies']
  return [
    new SettingsIndexEntry('Cookies', 'cookiesSetting', crumbs, [] as string[], 'ssi_i0_1'),
    new SettingsIndexEntry($r('app.string.orig_cs'), 'cookiesSetting', crumbs, [] as string[], 'ssi_i0_2'),
  ]
}

// jb/u3.h3（原版面包屑：通用 > 网站设定 > 弹出式窗口）
function g_jb_u3_h3(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.general'), $r('app.string.site_settings'), $r('app.string.orig_qw')]
  return [
    new SettingsIndexEntry($r('app.string.orig_qw'), 'popupSetting', crumbs, [] as string[], 'ssi_u3_1'),
  ]
}

// jb/i.q3（原版面包屑：通用 > 网站设定 > 广告拦截）
function g_jb_i_q3(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.general'), $r('app.string.site_settings'), $r('app.string.ad_block')]
  return [
    new SettingsIndexEntry($r('app.string.ad_block'), 'settingsAdBlock', crumbs, [] as string[], 'mark_via_blocker_AdBlockFragment_1'),
    new SettingsIndexEntry($r('app.string.orig_bc'), 'adBlockException', crumbs, [] as string[], 'ssi_i_2'),
  ]
}

// jb/e0.q3（原版面包屑：通用 > 网站设定 > 剪贴板）
function g_jb_e0_q3(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.general'), $r('app.string.site_settings'), $r('app.string.orig_dx')]
  return [
    new SettingsIndexEntry($r('app.string.orig_dx'), 'permissionPage', crumbs, [] as string[], 'ssi_e0_1', '{"kind":"clipboard"}'),
    new SettingsIndexEntry($r('app.string.orig_bc'), 'permissionPage', crumbs, [] as string[], 'ssi_e0_2'),
  ]
}

// jb/f3.q3（原版面包屑：通用 > 网站设定 > 打开应用）
function g_jb_f3_q3(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.general'), $r('app.string.site_settings'), $r('app.string.orig_oz')]
  return [
    new SettingsIndexEntry($r('app.string.orig_oz'), 'permissionPage', crumbs, [] as string[], 'ssi_f3_1', '{"kind":"openapp"}'),
    new SettingsIndexEntry($r('app.string.orig_bc'), 'permissionPage', crumbs, [] as string[], 'ssi_f3_2'),
  ]
}

// jb/j2.q3（原版面包屑：通用 > 网站设定 > 位置信息）
function g_jb_j2_q3(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.general'), $r('app.string.site_settings'), $r('app.string.orig_mh')]
  return [
    new SettingsIndexEntry($r('app.string.orig_mh'), 'permissionPage', crumbs, [] as string[], 'ssi_j2_1', '{"kind":"geo"}'),
    new SettingsIndexEntry($r('app.string.orig_bc'), 'permissionPage', crumbs, [] as string[], 'ssi_j2_2'),
  ]
}

// jb/t.q3（原版面包屑：通用 > 网站设定 > 摄像头）
function g_jb_t_q3(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.general'), $r('app.string.site_settings'), $r('app.string.perm_camera_label')]
  return [
    new SettingsIndexEntry($r('app.string.perm_camera_label'), 'permissionPage', crumbs, [] as string[], 'ssi_t_1', '{"kind":"camera"}'),
    new SettingsIndexEntry($r('app.string.orig_bc'), 'permissionPage', crumbs, [] as string[], 'ssi_t_2'),
  ]
}

// jb/u2.q3（原版面包屑：通用 > 网站设定 > 麦克风）
function g_jb_u2_q3(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.general'), $r('app.string.site_settings'), $r('app.string.perm_mic_label')]
  return [
    new SettingsIndexEntry($r('app.string.perm_mic_label'), 'permissionPage', crumbs, [] as string[], 'ssi_u2_1', '{"kind":"mic"}'),
    new SettingsIndexEntry($r('app.string.orig_bc'), 'permissionPage', crumbs, [] as string[], 'ssi_u2_2'),
  ]
}

// jb/q3.q3（原版面包屑：通用 > 网站设定 > 页面重定向）
function g_jb_q3_q3(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.general'), $r('app.string.site_settings'), $r('app.string.orig_q5')]
  return [
    new SettingsIndexEntry($r('app.string.orig_q5'), 'permissionPage', crumbs, [] as string[], 'ssi_q3_1', '{"kind":"redirect"}'),
    new SettingsIndexEntry($r('app.string.orig_bc'), 'permissionPage', crumbs, [] as string[], 'ssi_q3_2'),
  ]
}

// jb/z5.g3（原版面包屑：通用 > 网站设定 > 振动）
function g_jb_z5_g3(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.general'), $r('app.string.site_settings'), $r('app.string.orig_a1f')]
  return [
    new SettingsIndexEntry($r('app.string.orig_a1f'), 'permissionPage', crumbs, [] as string[], 'ssi_z5_1', '{"kind":"vibrate"}'),
  ]
}

// jb/c1.q3（原版面包屑：通用 > 网站设定 > 返回不重载）
function g_jb_c1_q3(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.general'), $r('app.string.site_settings'), $r('app.string.orig_r4')]
  return [
    new SettingsIndexEntry($r('app.string.orig_r4'), 'permissionPage', crumbs, [] as string[], 'ssi_c1_1', '{"kind":"backreload"}'),
    new SettingsIndexEntry($r('app.string.orig_bc'), 'permissionPage', crumbs, [] as string[], 'ssi_c1_2'),
  ]
}

// va/e1.r3（原版面包屑：通用 > 密码管理器）
function g_va_e1_r3(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.general'), $r('app.string.password_manager')]
  return [
    new SettingsIndexEntry('提示保存密码', 'settingsGeneral', crumbs, [] as string[], 'ssi_e1_1'),
    new SettingsIndexEntry($r('app.string.orig_qj'), 'settingsGeneral', crumbs, [] as string[], 'ssi_e1_2'),
    new SettingsIndexEntry('不保存密码的网站', 'settingsGeneral', crumbs, [] as string[], 'ssi_e1_5'),
    new SettingsIndexEntry('导入密码', 'settingsGeneral', crumbs, [] as string[], 'ssi_e1_3'),
    new SettingsIndexEntry('导出密码', 'settingsGeneral', crumbs, [] as string[], 'ssi_e1_4'),
  ]
}

// hb/o4.m3（原版面包屑：通用 > 夜间模式）
function g_hb_o4_m3(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.general'), $r('app.string.night_mode')]
  return [
    new SettingsIndexEntry($r('app.string.web_mask_filter'), 'settingsNight', crumbs, [] as string[], 'ssi_o4_1'),
    new SettingsIndexEntry($r('app.string.night_force_dark'), 'settingsNight', crumbs, [] as string[], 'ssi_o4_2'),
  ]
}

// hb/o5.l3（原版面包屑：通用 > 阅读模式）
function g_hb_o5_l3(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.general'), $r('app.string.reader_mode')]
  return [
    new SettingsIndexEntry($r('app.string.reader_confirm'), 'settingsReader', crumbs, [] as string[], 'ssi_o5_1'),
    new SettingsIndexEntry($r('app.string.text_size'), 'settingsReader', crumbs, ['字号', 'font size'], 'ssi_o5_2'),
    new SettingsIndexEntry($r('app.string.custom_reader_css'), 'readerCss', crumbs, [] as string[], 'ssi_o5_3'),
    new SettingsIndexEntry($r('app.string.appearance'), 'settingsReader', crumbs, [] as string[], 'ssi_o5_m10003'),
  ]
}

// hb/l7.p3（原版面包屑：通用 > 工具栏设置）
function g_hb_l7_p3(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.general'), $r('app.string.toolbar_settings')]
  return [
    new SettingsIndexEntry($r('app.string.app_layout'), 'toolbarCustom', crumbs, [] as string[], 'ssi_l7_1'),
    new SettingsIndexEntry($r('app.string.auto_hide_toolbar'), 'toolbarCustom', crumbs, ['[总是显示|滑动来显示/隐藏|点击来显示/隐藏]'], 'ssi_l7_2'),
    new SettingsIndexEntry($r('app.string.enable_tab_bar'), 'toolbarCustom', crumbs, [] as string[], 'ssi_l7_3'),
    new SettingsIndexEntry($r('app.string.address_content'), 'toolbarCustom', crumbs, [] as string[], 'ssi_l7_4'),
    new SettingsIndexEntry($r('app.string.color_mode'), 'toolbarCustom', crumbs, ['变色', '上色'], 'ssi_l7_5'),
  ]
}

// g8/s.r3（原版面包屑：通用 > 定制菜单）
function g_g8_s_r3(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.general'), $r('app.string.customize_menu')]
  return [
    new SettingsIndexEntry($r('app.string.night_mode'), 'settingsNight', crumbs, [] as string[], 'ssi_s_1'),
    new SettingsIndexEntry($r('app.string.bookmarks'), 'menuCustom', crumbs, [] as string[], 'ssi_s_2'),
    new SettingsIndexEntry($r('app.string.history'), 'menuCustom', crumbs, [] as string[], 'ssi_s_3'),
    new SettingsIndexEntry($r('app.string.download_btn'), 'menuCustom', crumbs, [] as string[], 'ssi_s_4'),
    new SettingsIndexEntry($r('app.string.incognito'), 'menuCustom', crumbs, [] as string[], 'ssi_s_5'),
    new SettingsIndexEntry($r('app.string.share'), 'menuCustom', crumbs, [] as string[], 'ssi_s_6'),
    new SettingsIndexEntry($r('app.string.add_bookmark'), 'menuCustom', crumbs, [] as string[], 'ssi_s_7'),
    new SettingsIndexEntry($r('app.string.pc_mode'), 'desktopMode', crumbs, [] as string[], 'ssi_s_8'),
    new SettingsIndexEntry($r('app.string.toolbox'), 'menuCustom', crumbs, [] as string[], 'ssi_s_9'),
    new SettingsIndexEntry($r('app.string.settings'), 'menuCustom', crumbs, [] as string[], 'ssi_s_10'),
    new SettingsIndexEntry($r('app.string.find_in_page'), 'menuCustom', crumbs, [] as string[], 'ssi_s_11'),
    new SettingsIndexEntry($r('app.string.save'), 'menuCustom', crumbs, [] as string[], 'ssi_s_12'),
    new SettingsIndexEntry($r('app.string.offline_page'), 'menuCustom', crumbs, [] as string[], 'ssi_s_13'),
    new SettingsIndexEntry($r('app.string.translate'), 'menuCustom', crumbs, [] as string[], 'ssi_s_14'),
    new SettingsIndexEntry($r('app.string.view_source'), 'menuCustom', crumbs, [] as string[], 'ssi_s_15'),
    new SettingsIndexEntry($r('app.string.fullscreen'), 'menuCustom', crumbs, [] as string[], 'ssi_s_16'),
    new SettingsIndexEntry($r('app.string.image_mode'), 'menuCustom', crumbs, [] as string[], 'ssi_s_17'),
    new SettingsIndexEntry($r('app.string.res_sniffer'), 'menuCustom', crumbs, [] as string[], 'ssi_s_18'),
    new SettingsIndexEntry($r('app.string.browser_ua'), 'uaPage', crumbs, [] as string[], 'ssi_s_19'),
    new SettingsIndexEntry($r('app.string.net_log'), 'menuCustom', crumbs, [] as string[], 'ssi_s_20'),
    new SettingsIndexEntry($r('app.string.mark_ad'), 'menuCustom', crumbs, [] as string[], 'ssi_s_23'),
    new SettingsIndexEntry($r('app.string.refresh'), 'menuCustom', crumbs, [] as string[], 'ssi_s_24'),
    new SettingsIndexEntry($r('app.string.scan_qr_code'), 'menuCustom', crumbs, [] as string[], 'ssi_s_25'),
    new SettingsIndexEntry($r('app.string.site_settings'), 'siteSettings', crumbs, [] as string[], 'ssi_s_26'),
    new SettingsIndexEntry($r('app.string.scripts'), 'menuCustom', crumbs, [] as string[], 'ssi_s_27'),
    new SettingsIndexEntry($r('app.string.ad_block'), 'settingsAdBlock', crumbs, [] as string[], 'ssi_s_28'),
    new SettingsIndexEntry($r('app.string.clear_data'), 'menuCustom', crumbs, [] as string[], 'ssi_s_31'),
    new SettingsIndexEntry($r('app.string.text_size'), 'fontSettings', crumbs, [] as string[], 'ssi_s_29'),
    new SettingsIndexEntry($r('app.string.screen_orientation'), 'menuCustom', crumbs, [] as string[], 'ssi_s_30'),
    new SettingsIndexEntry($r('app.string.print_pdf'), 'menuCustom', crumbs, [] as string[], 'ssi_s_32'),
    new SettingsIndexEntry($r('app.string.read_aloud_menu'), 'menuCustom', crumbs, [] as string[], 'ssi_s_33'),
    new SettingsIndexEntry($r('app.string.add_to_desktop'), 'menuCustom', crumbs, ['快捷方式', '添加到主屏幕'], 'ssi_s_34'),
    new SettingsIndexEntry($r('app.string.customize_menu'), 'menuCustom', crumbs, [] as string[], 'ssi_s_35'),
    new SettingsIndexEntry($r('app.string.reader_mode'), 'settingsReader', crumbs, [] as string[], 'ssi_s_36'),
    new SettingsIndexEntry($r('app.string.open_with'), 'menuCustom', crumbs, [] as string[], 'ssi_s_37'),
    new SettingsIndexEntry($r('app.string.game_mode'), 'menuCustom', crumbs, [] as string[], 'ssi_s_38'),
    new SettingsIndexEntry($r('app.string.ai'), 'menuCustom', crumbs, [] as string[], 'ssi_s_39'),
    new SettingsIndexEntry($r('app.string.add_home_fav'), 'menuCustom', crumbs, [] as string[], 'ssi_s_40'),
    new SettingsIndexEntry($r('app.string.report_site'), 'menuCustom', crumbs, [] as string[], 'ssi_s_41'),
  ]
}

// g8/w.i3（原版面包屑：通用 > 定制长按菜单）
function g_g8_w_i3(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.general'), $r('app.string.customize_long_press_menu')]
  return [
    new SettingsIndexEntry($r('app.string.open_in_background'), 'longPressCustom', crumbs, [] as string[], 'ssi_w_0'),
    new SettingsIndexEntry($r('app.string.open_new_tab_short'), 'longPressCustom', crumbs, [] as string[], 'ssi_w_1'),
    new SettingsIndexEntry($r('app.string.orig_b0'), 'longPressCustom', crumbs, [] as string[], 'ssi_w_2'),
    new SettingsIndexEntry($r('app.string.orig_aq'), 'longPressCustom', crumbs, [] as string[], 'ssi_w_6'),
    new SettingsIndexEntry($r('app.string.orig_a1'), 'longPressCustom', crumbs, [] as string[], 'ssi_w_38'),
    new SettingsIndexEntry('复制图片', 'longPressCustom', crumbs, [] as string[], 'ssi_w_39'),
    new SettingsIndexEntry($r('app.string.orig_ts'), 'longPressCustom', crumbs, [] as string[], 'ssi_w_33'),
    new SettingsIndexEntry($r('app.string.orig_sw'), 'longPressCustom', crumbs, [] as string[], 'ssi_w_7'),
    new SettingsIndexEntry($r('app.string.orig_ak'), 'longPressCustom', crumbs, [] as string[], 'ssi_w_8'),
    new SettingsIndexEntry($r('app.string.orig_ah'), 'longPressCustom', crumbs, [] as string[], 'ssi_w_22'),
    new SettingsIndexEntry($r('app.string.mark_ad'), 'longPressCustom', crumbs, [] as string[], 'ssi_w_23'),
    new SettingsIndexEntry($r('app.string.orig_u'), 'longPressCustom', crumbs, [] as string[], 'ssi_w_29'),
    new SettingsIndexEntry($r('app.string.free_select'), 'longPressCustom', crumbs, [] as string[], 'ssi_w_35'),
    new SettingsIndexEntry($r('app.string.scan_qr_code'), 'longPressCustom', crumbs, ['扫码'], 'ssi_w_34'),
    new SettingsIndexEntry($r('app.string.copy_link'), 'longPressCustom', crumbs, [] as string[], 'ssi_w_3'),
    new SettingsIndexEntry($r('app.string.share'), 'longPressCustom', crumbs, [] as string[], 'ssi_w_31'),
  ]
}

// hb/b6.k3（原版面包屑：通用 > 搜索设置）
function g_hb_b6_k3(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.general'), $r('app.string.search_settings')]
  return [
    new SettingsIndexEntry($r('app.string.search_engine'), 'settingsSearch', crumbs, [] as string[], 'ssi_b6_1'),
    new SettingsIndexEntry($r('app.string.search_suggestion'), 'settingsSearch', crumbs, [] as string[], 'ssi_b6_2'),
    new SettingsIndexEntry($r('app.string.orig_t9'), 'settingsSearchToolbar', crumbs, [] as string[], 'ssi_b6_3'),
  ]
}

// hb/i6.q3（原版面包屑：通用 > 搜索设置 > 搜索工具栏）
function g_hb_i6_q3(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.general'), $r('app.string.search_settings'), $r('app.string.orig_t9')]
  return [
    new SettingsIndexEntry($r('app.string.orig_hn'), 'settingsSearchToolbar', crumbs, [] as string[], 'ssi_i6_1'),
  ]
}

// y8/o.j3（原版面包屑：通用 > AI 设置）
function g_y8_o_j3(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.general'), $r('app.string.ai_settings')]
  return [
    new SettingsIndexEntry($r('app.string.ai_provider'), 'aiProviders', crumbs, [] as string[], 'ssi_o_1'),
    new SettingsIndexEntry($r('app.string.ai_prompts'), 'aiPrompts', crumbs, [] as string[], 'ssi_o_2'),
  ]
}

// hb/v4.o3（原版面包屑：通用 > 操作设定）
function g_hb_v4_o3(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.general'), $r('app.string.orig_to')]
  return [
    new SettingsIndexEntry($r('app.string.orig_cm'), 'settingsGesture', crumbs, [] as string[], 'ssi_v4_1'),
    new SettingsIndexEntry($r('app.string.orig_a1l'), 'settingsGesture', crumbs, ['音量键', '翻页', '滚动', 'volume keys'], 'ssi_v4_2'),
    new SettingsIndexEntry('视频播放器手势', 'settingsGesture', crumbs, [] as string[], 'ssi_v4_4'),
    new SettingsIndexEntry($r('app.string.orig_m5'), 'keyboardShortcuts', crumbs, [] as string[], 'ssi_v4_3'),
    new SettingsIndexEntry('工具栏', 'settingsGesture', crumbs, [] as string[], 'ssi_v4_m10001'),
    new SettingsIndexEntry($r('app.string.fab_ball_title'), 'settingsGesture', crumbs, ['悬浮按钮', 'floating button'], 'ssi_v4_m10002'),
  ]
}

// hb/c8.g3（原版面包屑：通用 > 操作设定 > 视频播放器手势）
function g_hb_c8_g3(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.general'), $r('app.string.orig_to'), '视频播放器手势']
  return [
    new SettingsIndexEntry($r('app.string.orig_hq'), 'settingsGesture', crumbs, [] as string[], 'ssi_v4_4'),
  ]
}

// c9/t.h3（原版面包屑：定制 > Logo）
function g_c9_t_h3(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.customize'), $r('app.string.orig_ud')]
  return [
    new SettingsIndexEntry($r('app.string.orig_ud'), 'settingsCustom', crumbs, [] as string[], 'custom_logo_1', '{"section":"logo"}'),
    new SettingsIndexEntry($r('app.string.text_size'), 'fontSettings', crumbs, [] as string[], 'custom_logo_5', '{"section":"logo"}'),
    new SettingsIndexEntry($r('app.string.orig_jo'), 'settingsCustom', crumbs, [] as string[], 'custom_logo_6', '{"section":"logo"}'),
    new SettingsIndexEntry($r('app.string.orig_a1v'), 'settingsCustom', crumbs, [] as string[], 'custom_logo_3', '{"section":"logo"}'),
    new SettingsIndexEntry($r('app.string.orig_k8'), 'settingsCustom', crumbs, [] as string[], 'custom_logo_2', '{"section":"logo"}'),
    new SettingsIndexEntry($r('app.string.orig_en'), 'settingsCustom', crumbs, [] as string[], 'custom_logo_4', '{"section":"logo"}'),
  ]
}

// c9/u.Z2（原版面包屑：定制 > 搜索框）
function g_c9_u_Z2(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.customize'), $r('app.string.orig_ue')]
  return [
    new SettingsIndexEntry($r('app.string.orig_en'), 'settingsCustom', crumbs, [] as string[], 'custom_searchbar_1', '{"section":"search"}'),
    new SettingsIndexEntry($r('app.string.orig_ow'), 'settingsCustom', crumbs, [] as string[], 'custom_searchbar_2', '{"section":"search"}'),
    new SettingsIndexEntry($r('app.string.orig_v3'), 'settingsCustom', crumbs, [] as string[], 'custom_searchbar_4', '{"section":"search"}'),
    new SettingsIndexEntry($r('app.string.orig_v2'), 'settingsCustom', crumbs, [] as string[], 'custom_searchbar_3', '{"section":"search"}'),
    new SettingsIndexEntry($r('app.string.orig_st'), 'settingsCustom', crumbs, [] as string[], 'custom_searchbar_5', '{"section":"search"}'),
  ]
}

// c9/h.h3（原版面包屑：定制 > 背景）
function g_c9_h_h3(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.customize'), $r('app.string.orig_ub')]
  return [
    new SettingsIndexEntry($r('app.string.orig_ub'), 'settingsCustom', crumbs, [] as string[], 'custom_background_1', '{"section":"bg"}'),
    new SettingsIndexEntry($r('app.string.orig_yc'), 'settingsCustom', crumbs, [] as string[], 'custom_background_3', '{"section":"bg"}'),
    new SettingsIndexEntry($r('app.string.orig_ow'), 'settingsCustom', crumbs, [] as string[], 'custom_background_2', '{"section":"bg"}'),
  ]
}

// c9/k.Z2（原版面包屑：定制 > 收藏）
function g_c9_k_Z2(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.customize'), $r('app.string.orig_a4')]
  return [
    new SettingsIndexEntry($r('app.string.orig_a1v'), 'settingsCustom', crumbs, [] as string[], 'custom_favorite_1', '{"section":"fav"}'),
    new SettingsIndexEntry($r('app.string.orig_k8'), 'settingsCustom', crumbs, [] as string[], 'custom_favorite_2', '{"section":"fav"}'),
    new SettingsIndexEntry($r('app.string.orig_en'), 'settingsCustom', crumbs, [] as string[], 'custom_favorite_3', '{"section":"fav"}'),
    new SettingsIndexEntry($r('app.string.orig_j4'), 'settingsCustom', crumbs, [] as string[], 'custom_favorite_4', '{"section":"fav"}'),
    new SettingsIndexEntry($r('app.string.orig_j1'), 'settingsCustom', crumbs, [] as string[], 'custom_favorite_5', '{"section":"fav"}'),
  ]
}

// c9/x.b3（原版面包屑：定制 > 高级）
function g_c9_x_b3(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.customize'), $r('app.string.advanced')]
  return [
    new SettingsIndexEntry('搜索位置', 'settingsCustom', crumbs, [] as string[], 'custom_settings_5', '{"section":"adv"}'),
    new SettingsIndexEntry($r('app.string.orig_sq'), 'settingsCustom', crumbs, [] as string[], 'custom_settings_3', '{"section":"adv"}'),
    new SettingsIndexEntry($r('app.string.orig_t1'), 'settingsCustom', crumbs, [] as string[], 'custom_settings_1', '{"section":"adv"}'),
    new SettingsIndexEntry($r('app.string.orig_et'), 'homeCss', crumbs, [] as string[], 'custom_settings_0', '{"section":"adv"}'),
    new SettingsIndexEntry($r('app.string.orig_j0'), 'settingsCustom', crumbs, [] as string[], 'custom_settings_2', '{"section":"adv"}'),
    new SettingsIndexEntry($r('app.string.reset'), 'settingsCustom', crumbs, [] as string[], 'custom_settings_4', '{"section":"adv"}'),
  ]
}

// hb/y4.g3（原版面包屑：隐私）
function g_hb_y4_g3(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.privacy')]
  return [
    new SettingsIndexEntry($r('app.string.do_not_track'), 'settingsPrivacy', crumbs, ['DNT'], 'ssi_y4_p1'),
    new SettingsIndexEntry($r('app.string.disable_webrtc'), 'settingsPrivacy', crumbs, [] as string[], 'ssi_y4_p6'),
    new SettingsIndexEntry($r('app.string.do_not_sell'), 'settingsPrivacy', crumbs, ['GPC'], 'ssi_y4_p4'),
  ]
}

// hb/z.i3（原版面包屑：高级）
function g_hb_z_i3(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.advanced')]
  return [
    new SettingsIndexEntry($r('app.string.data_saver'), 'settingsAdvanced', crumbs, [] as string[], 'ssi_z_4'),
    new SettingsIndexEntry($r('app.string.auto_sniff_button'), 'settingsAdvanced', crumbs, [] as string[], 'ssi_z_1'),
    new SettingsIndexEntry($r('app.string.allow_web_debug'), 'settingsAdvanced', crumbs, [] as string[], 'ssi_z_3'),
    new SettingsIndexEntry('禁用预测返回手势', 'settingsAdvanced', crumbs, [] as string[], 'ssi_z_8'),
    new SettingsIndexEntry('禁用 Custom Tabs', 'settingsAdvanced', crumbs, [] as string[], 'ssi_z_7'),
    new SettingsIndexEntry($r('app.string.disable_safe_browsing'), 'settingsAdvanced', crumbs, [] as string[], 'ssi_z_5'),
    new SettingsIndexEntry($r('app.string.ignore_ssl_warning'), 'sslWhitelist', crumbs, [] as string[], 'ssi_z_6'),
  ]
}

// oa/f1.b4（原版面包屑：脚本）
function g_oa_f1_b4(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.scripts')]
  return [
    new SettingsIndexEntry($r('app.string.enable_script'), 'settingsScript', crumbs, [] as string[], 'ssi_f1_1'),
    new SettingsIndexEntry($r('app.string.auto_update'), 'settingsScript', crumbs, [] as string[], 'ssi_f1_2'),
  ]
}

// hb/b2.i3（原版面包屑：实验）
function g_hb_b2_i3(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.orig_ic')]
  return [
    new SettingsIndexEntry($r('app.string.orig_uf'), 'skinPage', crumbs, [] as string[], 'ssi_b2_2'),
    new SettingsIndexEntry($r('app.string.orig_cy'), 'settingsExperimental', crumbs, [] as string[], 'ssi_b2_1'),
    new SettingsIndexEntry($r('app.string.orig_tu'), 'settingsExperimental', crumbs, [] as string[], 'ssi_b2_3'),
  ]
}

// hb/d.i3（原版面包屑：关于）
function g_hb_d_i3(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.about')]
  return [
    new SettingsIndexEntry($r('app.string.check_update'), 'settingsAbout', crumbs, [] as string[], 'ssi_d_12'),
    new SettingsIndexEntry($r('app.string.orig_m2'), 'settingsAbout', crumbs, [] as string[], 'ssi_d_5'),
    new SettingsIndexEntry($r('app.string.join_qq_group'), 'settingsAbout', crumbs, [] as string[], 'ssi_d_6'),
    new SettingsIndexEntry($r('app.string.contact_by_email'), 'settingsAbout', crumbs, [] as string[], 'ssi_d_13'),
    new SettingsIndexEntry($r('app.string.wechat_account'), 'settingsAbout', crumbs, [] as string[], 'ssi_d_14'),
    new SettingsIndexEntry($r('app.string.help_translate'), 'settingsAbout', crumbs, [] as string[], 'ssi_d_4'),
    new SettingsIndexEntry($r('app.string.terms_of_use'), 'settingsAbout', crumbs, [] as string[], 'ssi_d_2'),
    new SettingsIndexEntry($r('app.string.privacy_policy'), 'settingsAbout', crumbs, [] as string[], 'ssi_d_3'),
    new SettingsIndexEntry($r('app.string.open_source_license'), 'licensePage', crumbs, [] as string[], 'ssi_d_1'),
    new SettingsIndexEntry('备案号', 'settingsAbout', crumbs, [] as string[], 'about_filing'),
  ]
}

// hb/n0.q3（原版面包屑：设置 > 关于 > 调试信息）
function g_hb_n0_q3(): SettingsIndexEntry[] {
  const crumbs: ResourceStr[] = [$r('app.string.settings'), $r('app.string.about'), '调试信息']
  return [
  ]
}

// 全量索引：按页面分组静态构建（文案随系统语言，通过资源引用运行时解析）
export function buildSettingsIndex(): SettingsIndexEntry[] {
  const all: SettingsIndexEntry[] = []
  const groups: SettingsIndexEntry[][] = [
    g_hb_b4_e4(),
    g_hb_u_k3(),
    g_nb_n_h3(),
    g_hb_w7_s3(),
    g_y7_d_j3(),
    g_y7_t0_F3(),
    g_jb_y4_l3(),
    g_jb_k5_t3(),
    g_jb_v5_r3(),
    g_jb_r0_q3(),
    g_jb_n1_r3(),
    g_jb_y1_q3(),
    g_jb_i0_h3(),
    g_jb_u3_h3(),
    g_jb_i_q3(),
    g_jb_e0_q3(),
    g_jb_f3_q3(),
    g_jb_j2_q3(),
    g_jb_t_q3(),
    g_jb_u2_q3(),
    g_jb_q3_q3(),
    g_jb_z5_g3(),
    g_jb_c1_q3(),
    g_va_e1_r3(),
    g_hb_o4_m3(),
    g_hb_o5_l3(),
    g_hb_l7_p3(),
    g_g8_s_r3(),
    g_g8_w_i3(),
    g_hb_b6_k3(),
    g_hb_i6_q3(),
    g_y8_o_j3(),
    g_hb_v4_o3(),
    g_hb_c8_g3(),
    g_c9_t_h3(),
    g_c9_u_Z2(),
    g_c9_h_h3(),
    g_c9_k_Z2(),
    g_c9_x_b3(),
    g_hb_y4_g3(),
    g_hb_z_i3(),
    g_oa_f1_b4(),
    g_hb_b2_i3(),
    g_hb_d_i3(),
    g_hb_n0_q3(),
  ]
  for (let i = 0; i < groups.length; i++) {
    for (let j = 0; j < groups[i].length; j++) {
      all.push(groups[i][j])
    }
  }
  return all
}

// ResourceStr → 当前语言文案
export function resolveText(context: Context, text: ResourceStr): string {
  if (typeof text === 'string') {
    return text
  }
  return context.resourceManager.getStringSync(text as Resource)
}

function textHasChinese(text: string): boolean {
  for (let i = 0; i < text.length; i++) {
    if (isChineseChar(text.charAt(i))) {
      return true
    }
  }
  return false
}

// 运行时搜索条目：标题（支持首字母匹配）+ 描述 + 关键词（均支持全拼）
class SearchItem {
  entry: SettingsIndexEntry
  sets: PinyinTokens[]

  constructor(entry: SettingsIndexEntry, sets: PinyinTokens[]) {
    this.entry = entry
    this.sets = sets
  }
}

// 索引缓存：按语言缓存，语言变化（locale 不同）时重建
let cacheLocale: string = ''
let cacheItems: SearchItem[] = []

function buildSearchItems(context: Context): SearchItem[] {
  const locale: string = i18n.System.getSystemLanguage()
  if (locale === cacheLocale && cacheItems.length > 0) {
    return cacheItems
  }
  const items: SearchItem[] = []
  const all = buildSettingsIndex()
  const isZh = locale.startsWith('zh')
  for (let i = 0; i < all.length; i++) {
    const entry = all[i]
    const sets: PinyinTokens[] = []
    buildTokenSets(resolveText(context, entry.label), true, sets)
    if (entry.desc !== undefined) {
      buildTokenSets(resolveText(context, entry.desc), false, sets)
    }
    if (entry.keywords.length > 0 && isZh) {
      // 原版 h.d：非 zh 环境剔除含中文关键词
      for (let k = 0; k < entry.keywords.length; k++) {
        buildTokenSets(entry.keywords[k], false, sets)
      }
    }
    items.push(new SearchItem(entry, sets))
  }
  cacheLocale = locale
  cacheItems = items
  return items
}

function matchAny(sets: PinyinTokens[], token: string): boolean {
  for (let i = 0; i < sets.length; i++) {
    if (sets[i].match(token)) {
      return true
    }
  }
  return false
}

// 设置内搜索：查询按空白分词，逐 token 全命中（AND）；支持全拼/拼音首字母/别名关键词
export function searchSettingsEntries(context: Context, keyword: string): SettingsIndexEntry[] {
  const query = keyword.trim().toLowerCase()
  if (query === '') {
    return []
  }
  const tokens = query.split(/\s+/)
  const items = buildSearchItems(context)
  const results: SettingsIndexEntry[] = []
  for (let i = 0; i < items.length; i++) {
    const item = items[i]
    let ok = true
    for (let t = 0; t < tokens.length; t++) {
      if (!matchAny(item.sets, tokens[t])) {
        ok = false
        break
      }
    }
    if (ok) {
      results.push(item.entry)
    }
  }
  return results
}
