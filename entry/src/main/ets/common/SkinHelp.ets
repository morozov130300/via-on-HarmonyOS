// 界面与菜单分组列出皮肤可覆盖的图标名。
export const SKIN_HELP_UI_GROUPS: string[][] = [
  [
    'ic_search', 'ic_lock', 'ic_incognito_mode', 'ic_reload',
    'ic_scan', 'ic_close', 'ic_reader', 'ic_resource'
  ],
  [
    'ic_back', 'ic_forward', 'ic_home', 'ic_tabs',
    'ic_menu'
  ],
  [
    'ic_collapse_text', 'ic_expand_text', 'ic_go', 'ic_fill_url',
    'ic_favorite', 'ic_bookmark', 'ic_history', 'ic_tab',
    'ic_qrcode'
  ],
  [
    'ic_settings2', 'ic_customization', 'ic_settings3', 'ic_lab',
    'ic_info'
  ],
  [
    'ic_add', 'ic_back2', 'ic_delete', 'ic_exit',
    'ic_eye_off', 'ic_eye_on', 'ic_folder', 'ic_folder_add',
    'ic_folder_open', 'ic_help', 'ic_image', 'ic_next',
    'ic_open_external', 'ic_overflow', 'ic_passwords', 'ic_prev',
    'ic_send', 'ic_settings', 'ic_share', 'ic_stop',
    'ic_thread', 'ic_threads', 'ic_torch', 'ic_webpage',
    'ic_add_to_homepage', 'ic_archive', 'ic_audio', 'ic_block_domain',
    'ic_block_link', 'ic_check', 'ic_clear_all', 'ic_copy_image',
    'ic_copy_link', 'ic_copy_text', 'ic_document', 'ic_download',
    'ic_download_pause', 'ic_download_resume', 'ic_drag', 'ic_edit',
    'ic_export', 'ic_fastforward', 'ic_file', 'ic_import',
    'ic_logo', 'ic_next_tab', 'ic_none', 'ic_open_in_background',
    'ic_open_in_new_tab', 'ic_overflow_circle', 'ic_pause', 'ic_play',
    'ic_play_external', 'ic_pre_tab', 'ic_pulse', 'ic_reorder',
    'ic_rewind', 'ic_save_image_to_gallery', 'ic_scroll_to_bottom', 'ic_scroll_to_top',
    'ic_select_text', 'ic_share2', 'ic_unblock_domain', 'ic_unblock_link',
    'ic_upload', 'ic_video', 'ic_warning'
  ]
]

export const SKIN_HELP_MENU_ICONS: string[] = [
  'ic_menu_adblock', 'ic_menu_add_bookmark', 'ic_menu_add_favorite', 'ic_menu_add_to_home_screen',
  'ic_menu_ai', 'ic_menu_bookmark', 'ic_menu_customize_menu', 'ic_menu_day',
  'ic_menu_delete', 'ic_menu_desktop_mode', 'ic_menu_disable_adblock', 'ic_menu_downloads',
  'ic_menu_edit_bookmark', 'ic_menu_edit_favorite', 'ic_menu_exit_fullscreen', 'ic_menu_exit_incognito',
  'ic_menu_find', 'ic_menu_font_size', 'ic_menu_fullscreen', 'ic_menu_game_mode',
  'ic_menu_history', 'ic_menu_image_mode', 'ic_menu_incognito_mode', 'ic_menu_mark',
  'ic_menu_mobile_mode', 'ic_menu_network_log', 'ic_menu_night', 'ic_menu_offline',
  'ic_menu_open_with', 'ic_menu_print', 'ic_menu_read_aloud', 'ic_menu_reader',
  'ic_menu_reload', 'ic_menu_report_abuse', 'ic_menu_resource', 'ic_menu_rotation',
  'ic_menu_save', 'ic_menu_scan', 'ic_menu_scripts', 'ic_menu_settings',
  'ic_menu_share', 'ic_menu_site_conf', 'ic_menu_tools', 'ic_menu_translate',
  'ic_menu_useragent', 'ic_menu_view_source'
]

// 皮肤没有覆盖对应文件时显示内置资源。
export function skinHelpIcon(name: string): Resource {
  switch (name) {
    case 'ic_search':
      return $r('app.media.uia_skin_ic_search')
    case 'ic_lock':
      return $r('app.media.uia_skin_ic_lock')
    case 'ic_incognito_mode':
      return $r('app.media.uia_skin_ic_incognito_mode')
    case 'ic_reload':
      return $r('app.media.uia_skin_ic_reload')
    case 'ic_scan':
      return $r('app.media.uia_skin_ic_scan')
    case 'ic_close':
      return $r('app.media.uia_skin_ic_close')
    case 'ic_reader':
      return $r('app.media.uia_skin_ic_reader')
    case 'ic_resource':
      return $r('app.media.uia_skin_ic_resource')
    case 'ic_back':
      return $r('app.media.uia_skin_ic_back')
    case 'ic_forward':
      return $r('app.media.uia_skin_ic_forward')
    case 'ic_home':
      return $r('app.media.uia_skin_ic_home')
    case 'ic_tabs':
      return $r('app.media.uia_skin_ic_tabs')
    case 'ic_menu':
      return $r('app.media.uia_skin_ic_menu')
    case 'ic_collapse_text':
      return $r('app.media.uia_skin_ic_collapse_text')
    case 'ic_expand_text':
      return $r('app.media.uia_skin_ic_expand_text')
    case 'ic_go':
      return $r('app.media.uia_skin_ic_forward')
    case 'ic_fill_url':
      return $r('app.media.uia_skin_ic_fill_url')
    case 'ic_favorite':
      return $r('app.media.uia_skin_ic_favorite')
    case 'ic_bookmark':
      return $r('app.media.uia_skin_ic_bookmark')
    case 'ic_history':
      return $r('app.media.uia_skin_ic_history')
    case 'ic_tab':
      return $r('app.media.uia_skin_ic_tab')
    case 'ic_qrcode':
      return $r('app.media.uia_skin_ic_qrcode')
    case 'ic_settings2':
      return $r('app.media.uia_skin_ic_settings2')
    case 'ic_customization':
      return $r('app.media.uia_skin_ic_customization')
    case 'ic_settings3':
      return $r('app.media.uia_skin_ic_settings3')
    case 'ic_lab':
      return $r('app.media.uia_skin_ic_lab')
    case 'ic_info':
      return $r('app.media.uia_skin_ic_info')
    case 'ic_add':
      return $r('app.media.uia_skin_ic_add')
    case 'ic_back2':
      return $r('app.media.uia_skin_ic_back2')
    case 'ic_delete':
      return $r('app.media.uia_skin_ic_delete')
    case 'ic_exit':
      return $r('app.media.uia_skin_ic_exit')
    case 'ic_eye_off':
      return $r('app.media.uia_skin_ic_eye_off')
    case 'ic_eye_on':
      return $r('app.media.uia_skin_ic_eye_on')
    case 'ic_folder':
      return $r('app.media.uia_skin_ic_folder')
    case 'ic_folder_add':
      return $r('app.media.uia_skin_ic_folder_add')
    case 'ic_folder_open':
      return $r('app.media.uia_skin_ic_folder_open')
    case 'ic_help':
      return $r('app.media.uia_skin_ic_help')
    case 'ic_image':
      return $r('app.media.uia_skin_ic_image')
    case 'ic_next':
      return $r('app.media.uia_skin_ic_next')
    case 'ic_open_external':
      return $r('app.media.uia_skin_ic_open_external')
    case 'ic_overflow':
      return $r('app.media.uia_skin_ic_overflow')
    case 'ic_passwords':
      return $r('app.media.uia_skin_ic_passwords')
    case 'ic_prev':
      return $r('app.media.uia_skin_ic_prev')
    case 'ic_send':
      return $r('app.media.uia_skin_ic_send')
    case 'ic_settings':
      return $r('app.media.uia_skin_ic_settings')
    case 'ic_share':
      return $r('app.media.uia_skin_ic_share')
    case 'ic_stop':
      return $r('app.media.uia_skin_ic_stop')
    case 'ic_thread':
      return $r('app.media.uia_skin_ic_thread')
    case 'ic_threads':
      return $r('app.media.uia_skin_ic_threads')
    case 'ic_torch':
      return $r('app.media.uia_skin_ic_torch')
    case 'ic_webpage':
      return $r('app.media.uia_skin_ic_webpage')
    case 'ic_add_to_homepage':
      return $r('app.media.uia_skin_ic_add_to_homepage')
    case 'ic_archive':
      return $r('app.media.uia_skin_ic_archive')
    case 'ic_audio':
      return $r('app.media.uia_skin_ic_audio')
    case 'ic_block_domain':
      return $r('app.media.uia_skin_ic_block_domain')
    case 'ic_block_link':
      return $r('app.media.uia_skin_ic_block_link')
    case 'ic_check':
      return $r('app.media.uia_skin_ic_check')
    case 'ic_clear_all':
      return $r('app.media.uia_skin_ic_clear_all')
    case 'ic_copy_image':
      return $r('app.media.uia_skin_ic_copy_image')
    case 'ic_copy_link':
      return $r('app.media.uia_skin_ic_copy_link')
    case 'ic_copy_text':
      return $r('app.media.uia_skin_ic_copy_text')
    case 'ic_document':
      return $r('app.media.uia_skin_ic_document')
    case 'ic_download':
      return $r('app.media.uia_skin_ic_download')
    case 'ic_download_pause':
      return $r('app.media.uia_skin_ic_download_pause')
    case 'ic_download_resume':
      return $r('app.media.uia_skin_ic_download_resume')
    case 'ic_drag':
      return $r('app.media.uia_skin_ic_drag')
    case 'ic_edit':
      return $r('app.media.uia_skin_ic_edit')
    case 'ic_export':
      return $r('app.media.uia_skin_ic_export')
    case 'ic_fastforward':
      return $r('app.media.uia_skin_ic_fastforward')
    case 'ic_file':
      return $r('app.media.uia_skin_ic_file')
    case 'ic_import':
      return $r('app.media.uia_skin_ic_import')
    case 'ic_logo':
      return $r('app.media.uia_skin_ic_logo')
    case 'ic_next_tab':
      return $r('app.media.uia_skin_ic_next_tab')
    case 'ic_none':
      return $r('app.media.uia_skin_ic_none')
    case 'ic_open_in_background':
      return $r('app.media.uia_skin_ic_open_in_background')
    case 'ic_open_in_new_tab':
      return $r('app.media.uia_skin_ic_open_in_new_tab')
    case 'ic_overflow_circle':
      return $r('app.media.uia_skin_ic_overflow_circle')
    case 'ic_pause':
      return $r('app.media.uia_skin_ic_pause')
    case 'ic_play':
      return $r('app.media.uia_skin_ic_play')
    case 'ic_play_external':
      return $r('app.media.uia_skin_ic_play_external')
    case 'ic_pre_tab':
      return $r('app.media.uia_skin_ic_pre_tab')
    case 'ic_pulse':
      return $r('app.media.uia_skin_ic_pulse')
    case 'ic_reorder':
      return $r('app.media.uia_skin_ic_reorder')
    case 'ic_rewind':
      return $r('app.media.uia_skin_ic_rewind')
    case 'ic_save_image_to_gallery':
      return $r('app.media.uia_skin_ic_save_image_to_gallery')
    case 'ic_scroll_to_bottom':
      return $r('app.media.uia_skin_ic_scroll_to_bottom')
    case 'ic_scroll_to_top':
      return $r('app.media.uia_skin_ic_scroll_to_top')
    case 'ic_select_text':
      return $r('app.media.uia_skin_ic_select_text')
    case 'ic_share2':
      return $r('app.media.uia_skin_ic_share2')
    case 'ic_unblock_domain':
      return $r('app.media.uia_skin_ic_unblock_domain')
    case 'ic_unblock_link':
      return $r('app.media.uia_skin_ic_unblock_link')
    case 'ic_upload':
      return $r('app.media.uia_skin_ic_upload')
    case 'ic_video':
      return $r('app.media.uia_skin_ic_video')
    case 'ic_warning':
      return $r('app.media.uia_skin_ic_warning')
    case 'ic_menu_adblock':
      return $r('app.media.uia_menu_adblock')
    case 'ic_menu_add_bookmark':
      return $r('app.media.uia_menu_add_bookmark')
    case 'ic_menu_add_favorite':
      return $r('app.media.uia_menu_add_home_fav')
    case 'ic_menu_add_to_home_screen':
      return $r('app.media.uia_menu_add_to_desktop')
    case 'ic_menu_ai':
      return $r('app.media.uia_menu_ai')
    case 'ic_menu_bookmark':
      return $r('app.media.uia_menu_bookmarks')
    case 'ic_menu_customize_menu':
      return $r('app.media.uia_menu_customize_menu')
    case 'ic_menu_day':
      return $r('app.media.uia_menu_day')
    case 'ic_menu_delete':
      return $r('app.media.uia_menu_clear_data')
    case 'ic_menu_desktop_mode':
      return $r('app.media.uia_menu_pc_mode')
    case 'ic_menu_disable_adblock':
      return $r('app.media.uia_menu_disable_adblock')
    case 'ic_menu_downloads':
      return $r('app.media.uia_menu_downloads')
    case 'ic_menu_edit_bookmark':
      return $r('app.media.uia_menu_edit_bookmark')
    case 'ic_menu_edit_favorite':
      return $r('app.media.uia_menu_edit_favorite')
    case 'ic_menu_exit_fullscreen':
      return $r('app.media.uia_menu_exit_fullscreen')
    case 'ic_menu_exit_incognito':
      return $r('app.media.uia_menu_exit_incognito')
    case 'ic_menu_find':
      return $r('app.media.uia_menu_find')
    case 'ic_menu_font_size':
      return $r('app.media.uia_menu_font_size')
    case 'ic_menu_fullscreen':
      return $r('app.media.uia_menu_fullscreen')
    case 'ic_menu_game_mode':
      return $r('app.media.uia_menu_game_mode')
    case 'ic_menu_history':
      return $r('app.media.uia_menu_history')
    case 'ic_menu_image_mode':
      return $r('app.media.uia_menu_image_mode')
    case 'ic_menu_incognito_mode':
      return $r('app.media.uia_menu_incognito')
    case 'ic_menu_mark':
      return $r('app.media.uia_menu_mark_ad')
    case 'ic_menu_mobile_mode':
      return $r('app.media.uia_menu_mobile_mode')
    case 'ic_menu_network_log':
      return $r('app.media.uia_menu_netlog')
    case 'ic_menu_night':
      return $r('app.media.uia_menu_night_mode')
    case 'ic_menu_offline':
      return $r('app.media.uia_menu_offline')
    case 'ic_menu_open_with':
      return $r('app.media.uia_menu_open_with')
    case 'ic_menu_print':
      return $r('app.media.uia_menu_print')
    case 'ic_menu_read_aloud':
      return $r('app.media.uia_menu_read_aloud')
    case 'ic_menu_reader':
      return $r('app.media.uia_menu_reading_mode')
    case 'ic_menu_reload':
      return $r('app.media.uia_menu_refresh_page')
    case 'ic_menu_report_abuse':
      return $r('app.media.uia_menu_report_site')
    case 'ic_menu_resource':
      return $r('app.media.uia_menu_res_sniffer')
    case 'ic_menu_rotation':
      return $r('app.media.uia_menu_screen_orientation')
    case 'ic_menu_save':
      return $r('app.media.uia_menu_save')
    case 'ic_menu_scan':
      return $r('app.media.uia_menu_scan_qr')
    case 'ic_menu_scripts':
      return $r('app.media.uia_menu_script')
    case 'ic_menu_settings':
      return $r('app.media.uia_menu_settings')
    case 'ic_menu_share':
      return $r('app.media.uia_menu_share')
    case 'ic_menu_site_conf':
      return $r('app.media.uia_menu_site_settings')
    case 'ic_menu_tools':
      return $r('app.media.uia_menu_toolbox')
    case 'ic_menu_translate':
      return $r('app.media.uia_menu_translate')
    case 'ic_menu_useragent':
      return $r('app.media.uia_menu_ua')
    case 'ic_menu_view_source':
      return $r('app.media.uia_menu_view_source')
    default:
      return $r('app.media.uia_skin_ic_help')
  }
}

let skinNamesByResource: Map<number, string> | undefined

// 从内置资源识别皮肤文件名。不同尺寸的内置变体共享同一个皮肤文件。
export function skinNameForIcon(icon: Resource): string {
  if (skinNamesByResource === undefined) {
    const names = new Map<number, string>()
    for (const group of SKIN_HELP_UI_GROUPS) {
      for (const name of group) {
        const id = skinHelpIcon(name).id
        if (!names.has(id)) {
          names.set(id, name)
        }
      }
    }
    for (const name of SKIN_HELP_MENU_ICONS) {
      names.set(skinHelpIcon(name).id, name)
    }
    names.set($r('app.media.uia_skin_ic_menu_adblock').id, 'ic_menu_adblock')
    names.set($r('app.media.uia_skin_ic_menu_add_bookmark').id, 'ic_menu_add_bookmark')
    names.set($r('app.media.uia_skin_ic_menu_day').id, 'ic_menu_day')
    names.set($r('app.media.uia_skin_ic_menu_desktop_mode').id, 'ic_menu_desktop_mode')
    names.set($r('app.media.uia_skin_ic_menu_disable_adblock').id, 'ic_menu_disable_adblock')
    names.set($r('app.media.uia_skin_ic_menu_exit_fullscreen').id, 'ic_menu_exit_fullscreen')
    names.set($r('app.media.uia_skin_ic_menu_exit_incognito').id, 'ic_menu_exit_incognito')
    names.set($r('app.media.uia_skin_ic_menu_font_size').id, 'ic_menu_font_size')
    names.set($r('app.media.uia_skin_ic_menu_fullscreen').id, 'ic_menu_fullscreen')
    names.set($r('app.media.uia_skin_ic_menu_game_mode').id, 'ic_menu_game_mode')
    names.set($r('app.media.uia_skin_ic_menu_mobile_mode').id, 'ic_menu_mobile_mode')
    names.set($r('app.media.uia_skin_ic_menu_night').id, 'ic_menu_night')
    names.set($r('app.media.uia_skin_ic_menu_read_aloud').id, 'ic_menu_read_aloud')
    names.set($r('app.media.uia_skin_ic_menu_rotation').id, 'ic_menu_rotation')
    names.set($r('app.media.uia_skin_ic_menu_save').id, 'ic_menu_save')
    names.set($r('app.media.uia_skin_ic_menu_scripts').id, 'ic_menu_scripts')
    names.set($r('app.media.uia_skin_ic_menu_translate').id, 'ic_menu_translate')
    names.set($r('app.media.uia_skin_ic_menu_useragent').id, 'ic_menu_useragent')
    names.set($r('app.media.uia_skin_ic_menu_view_source').id, 'ic_menu_view_source')
    names.set($r('app.media.uia_menu_free_select').id, 'ic_select_text')
    names.set($r('app.media.uia_dl_audio').id, 'ic_audio')
    names.set($r('app.media.uia_dl_video').id, 'ic_video')
    names.set($r('app.media.uia_dl_image').id, 'ic_image')
    names.set($r('app.media.uia_dl_apk').id, 'ic_menu_open_with')
    names.set($r('app.media.uia_dl_doc').id, 'ic_document')
    names.set($r('app.media.uia_dl_archive').id, 'ic_archive')
    names.set($r('app.media.uia_dl_other').id, 'ic_file')
    skinNamesByResource = names
  }
  return skinNamesByResource.get(icon.id) ?? ''
}
