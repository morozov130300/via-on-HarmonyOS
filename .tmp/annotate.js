const fs = require('fs');

function annotate(file, rowMap, opts) {
  const p = 'D:/Uia/entry/src/main/ets/view/' + file + '.ets';
  let s = fs.readFileSync(p, 'utf8');
  let n = 0;
  for (const [needle, id] of rowMap) {
    if (!s.includes(needle)) { console.log('  MISS', file, id, needle); continue; }
    s = s.replace(needle, needle + ", searchId: '" + id + "', highlighted: this.isHl('" + id + "')");
    n++;
  }
  // 成员注入：每个 struct 的 build() 前
  const members = `  private scroller: Scroller = new Scroller()
  // 搜索定位高亮（SettingsSearchLocator 触发）
  @Local searchHighlightId: string = ''

  private isHl(id: string): boolean {
    return this.searchHighlightId === id
  }

  private consumeTarget(params: string): void {
    consumeSearchTarget(this.getUIContext(), params, {
      scroller: this.scroller,
      setSearchHighlight: (id: string): void => {
        this.searchHighlightId = id
      } as SearchTargetHost)
  }

`;
  s = s.replace(/\n  build\(\) \{/g, '\n' + members + '  build() {');
  // Scroll 挂控制器与 id
  s = s.replace(/Scroll\(\) \{/g, 'Scroll(this.scroller) {');
  s = s.replace(/\.layoutWeight\(1\)\n(\s*)\.align\(Alignment\.Top\)/g, m => m + '\n' + '$1' + ".id('searchScroll')");
  // onReady 注入
  s = s.replace(/(\.onReady\(\(ctx: NavDestinationContext\) => \{\s*\n\s*this\.navPathStack = ctx\.pathStack)/g,
    "$1\n      this.consumeTarget(typeof ctx.pathInfo.param === 'string' ? ctx.pathInfo.param : '')");
  // import
  if (!s.includes('SettingsSearchLocator')) {
    if (s.includes("from '../components/SettingRows'")) {
      s = s.replace(/(import \{[^}]*\} from '\.\.\/components\/SettingRows'\n)/, "$1import { consumeSearchTarget, SearchTargetHost } from '../common/SettingsSearchLocator'\n");
    } else {
      s = s.replace(/(^import [^\n]*\n)/, "$1import { consumeSearchTarget, SearchTargetHost } from '../common/SettingsSearchLocator'\n");
    }
  }
  fs.writeFileSync(p, s);
  console.log(file, 'rows:', n);
}

// ---- 单 struct 页面 ----
annotate('SettingsNightPage', [
  ["rowLabel: $r('app.string.night_filter_opacity')", 'ssi_o4_1'],
  ["rowLabel: $r('app.string.night_force_dark')", 'ssi_o4_2']
]);
annotate('SettingsAdBlockPage', [
  ["rowLabel: $r('app.string.ad_block')", 'ssi_d_1'],
  ["rowLabel: $r('app.string.orig_hj')", 'ssi_d_2'],
  ["rowLabel: $r('app.string.custom_rules')", 'ssi_d_3'],
  ["rowLabel: $r('app.string.orig_jf')", 'ssi_d_4'],
  ["rowLabel: $r('app.string.orig_ia')", 'ssi_d_5']
]);
annotate('SettingsSearchPage', [
  ["rowLabel: $r('app.string.search_engine')", 'ssi_b6_1'],
  ["rowLabel: $r('app.string.search_suggestion')", 'ssi_b6_2'],
  ["rowLabel: $r('app.string.orig_t9')", 'ssi_b6_3']
]);
annotate('SettingsSearchToolbarPage', [
  ["rowLabel: $r('app.string.orig_hn')", 'ssi_i6_1']
]);
annotate('SettingsPrivacyPage', [
  ["rowLabel: $r('app.string.do_not_track')", 'ssi_hb_y4_1'],
  ["rowLabel: $r('app.string.disable_webrtc')", 'ssi_hb_y4_6'],
  ["rowLabel: $r('app.string.do_not_sell')", 'ssi_hb_y4_4']
]);
annotate('SettingsAdvancedPage', [
  ["rowLabel: $r('app.string.data_saver')", 'ssi_z_4'],
  ["rowLabel: $r('app.string.auto_sniff_button')", 'ssi_z_1'],
  ["rowLabel: $r('app.string.allow_web_debug')", 'ssi_z_3'],
  ["rowLabel: $r('app.string.disable_safe_browsing')", 'ssi_z_5'],
  ["rowLabel: $r('app.string.ignore_ssl_warning')", 'ssi_z_6']
]);
annotate('SettingsScriptPage', [
  ["rowLabel: $r('app.string.enable_script')", 'ssi_f1_1']
]);
annotate('SettingsExperimentalPage', [
  ["rowLabel: $r('app.string.orig_uf')", 'ssi_b2_2'],
  ["rowLabel: $r('app.string.orig_cy')", 'ssi_b2_1'],
  ["rowLabel: $r('app.string.orig_tu')", 'ssi_b2_3'],
  ["rowLabel: $r('app.string.log_file_title')", 'about_debugging_log']
]);
annotate('SettingsGesturePage', [
  ["rowLabel: $r('app.string.orig_cm')", 'ssi_v4_1'],
  ["rowLabel: $r('app.string.orig_a1l')", 'ssi_v4_2'],
  ["rowLabel: $r('app.string.orig_hq')", 'ssi_v4_4'],
  ["rowLabel: $r('app.string.vg_seek')", 'ssi_c8_1'],
  ["rowLabel: $r('app.string.vg_hold')", 'ssi_c8_2'],
  ["rowLabel: $r('app.string.vg_volume')", 'ssi_c8_4'],
  ["rowLabel: $r('app.string.vg_brightness')", 'ssi_c8_8'],
  ["rowLabel: $r('app.string.orig_m5')", 'ssi_v4_3']
]);
annotate('SettingsToolbarPage', [
  ["rowLabel: $r('app.string.fab_ball_title')", 'ssi_v4_m10002'],
  ["rowLabel: $r('app.string.app_layout')", 'ssi_l7_1'],
  ["rowLabel: $r('app.string.auto_hide_toolbar')", 'ssi_l7_2'],
  ["rowLabel: $r('app.string.enable_tab_bar')", 'ssi_l7_3'],
  ["rowLabel: $r('app.string.address_content')", 'ssi_l7_4'],
  ["rowLabel: $r('app.string.color_mode')", 'ssi_l7_5']
]);
annotate('SettingsAiPage', [
  ["rowLabel: $r('app.string.ai_provider')", 'ssi_o_1'],
  ["rowLabel: $r('app.string.ai_prompts')", 'ssi_o_2']
]);
annotate('SettingsAiProvidersPage', [
  ["rowLabel: $r('app.string.ai_none_label')", 'ssi_o_1']
]);
annotate('SettingsReaderPage', [
  ["rowLabel: $r('app.string.reader_confirm')", 'ssi_o5_1'],
  ["rowLabel: $r('app.string.custom_reader_css')", 'ssi_o5_3']
]);
annotate('SiteSettingsPage', [
  ["rowLabel: $r('app.string.all_sites')", 'ssi_y4_1'],
  ["rowLabel: $r('app.string.text_size')", 'mark_via_settings_site_TextSizeSettingsFragment_1'],
  ["rowLabel: $r('app.string.browser_ua')", 'mark_via_settings_site_UserAgentSettingsFragment_1'],
  ["rowLabel: $r('app.string.pc_mode')", 'mark_via_settings_site_DesktopModeSettingsFragment_1'],
  ["rowLabel: $r('app.string.orig_kt')", 'mark_via_settings_site_ImagesSettingsFragment_1'],
  ["rowLabel: 'JavaScript'", 'mark_via_settings_site_JavaScriptSettingsFragment_1'],
  ["rowLabel: 'Cookies'", 'mark_via_settings_site_CookiesSettingsFragment_1'],
  ["rowLabel: $r('app.string.orig_qw')", 'mark_via_settings_site_PopupsSettingsFragment_1'],
  ["rowLabel: $r('app.string.ad_block')", 'mark_via_blocker_AdBlockFragment_1'],
  ["rowLabel: $r('app.string.orig_dx')", 'mark_via_settings_site_ClipboardSettingsFragment_1'],
  ["rowLabel: $r('app.string.orig_oz')", 'mark_via_settings_site_OpenAppSettingsFragment_1'],
  ["rowLabel: $r('app.string.orig_mh')", 'mark_via_settings_site_LocationSettingsFragment_1'],
  ["rowLabel: $r('app.string.perm_camera_label')", 'mark_via_settings_site_CameraSettingsFragment_1'],
  ["rowLabel: $r('app.string.perm_mic_label')", 'mark_via_settings_site_MicrophoneSettingsFragment_1'],
  ["rowLabel: $r('app.string.orig_q5')", 'mark_via_settings_site_PageRedirectionSettingsFragment_1'],
  ["rowLabel: $r('app.string.orig_a1f')", 'mark_via_settings_site_VibrateSettingsFragment_1'],
  ["rowLabel: $r('app.string.orig_r4')", 'mark_via_settings_site_GoBackWithoutReloadingSettingsFragment_1']
]);
annotate('SiteSubPages', [
  ["rowLabel: $r('app.string.orig_jr')", 'ssi_k5_1'],
  ["rowLabel: $r('app.string.orig_qw')", 'ssi_u3_1'],
  ["rowLabel: $r('app.string.ad_block')", 'ssi_i_1']
]);
annotate('SiteConfPages', [
  ["rowLabel: $r('app.string.pc_mode')", 'mark_via_settings_site_DesktopModeSettingsFragment_1'],
  ["rowLabel: 'JavaScript'", 'mark_via_settings_site_JavaScriptSettingsFragment_1']
]);
annotate('UaPage', [
  ["rowLabel: $r('app.string.orig_a12')", 'ssi_w7_1'],
  ["rowLabel: $r('app.string.orig_a13')", 'ssi_w7_2']
]);
console.log('done');
