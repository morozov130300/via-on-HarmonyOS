// 菜单条目共享定义：定制菜单编辑页与播放端 MenuSheet 两侧共用同一套 id/图标/文案。
// 默认顺序按原版 Uia 7.4.0 反编译结果对齐（w9/k.java t0() 默认数组，z8.c0.f() 在本包恒为 true）：
// 默认 30 项（1..20 + 25,34,33,39,30,28,23,29,41,35，其中下标 28 由 31→41 替换）=
// 夜间模式/书签/历史/下载/隐身 + 分享/添加书签/电脑模式/工具箱/设置 +
// 页内查找/保存/离线网页/翻译/源码 + 全屏/有图模式/资源嗅探/浏览器标识/网络日志 +
// 扫描二维码/添加到桌面/朗读网页/AI/屏幕方向 + 广告拦截/标记广告/字体大小/举报网站/定制菜单，
// 其余为默认不在菜单、仅可在定制菜单添加的条目（清除数据/刷新网页/网站设定/脚本/打印PDF/
// 阅读模式/其它应用打开/游戏模式/添加主页收藏）。
export const MENU_DEFAULT_ORDER: string[] = [
    'night_mode', 'bookmarks', 'history', 'downloads', 'incognito',
    'share', 'add_bookmark', 'pc_mode', 'toolbox', 'settings',
    'find', 'save', 'offline', 'translate', 'view_source',
    'fullscreen', 'image_mode', 'res_sniffer', 'ua', 'netlog',
    'scan_qr', 'add_to_desktop', 'read_aloud', 'ai', 'screen_orientation',
    'adblock', 'mark_ad', 'font_size', 'report_site', 'customize_menu',
    'clear_data', 'refresh_page', 'site_settings', 'script', 'print',
    'reading_mode', 'open_with', 'game_mode', 'add_home_fav',
    // v7.5.0 新增：自由复制（原版 FreeSelectController，默认不在菜单、可在定制菜单添加）
    'free_select'
];
export const MENU_INITIAL_DISPLAYED: string[] = MENU_DEFAULT_ORDER.slice(0, 30);
export const MENU_INITIAL_HIDDEN: string[] = MENU_DEFAULT_ORDER.slice(30);
export function isMenuId(id: string): boolean {
    return MENU_DEFAULT_ORDER.indexOf(id) >= 0;
}
// 原版 i8/l.a 菜单数字 id（1..41，21/22 为无条目占位）↔ 本工程字符串 id 映射。
// 逐项按 i8/l.java case 表第三个字符串资源（标签）核对：
// 1=夜间模式 2=书签 3=历史 4=下载 5=隐身 6=分享 7=添加书签 8=电脑模式
// 9=工具箱 10=设置 11=页内查找 12=保存 13=离线页面 14=翻译 15=源码
// 16=全屏 17=有图模式 18=资源嗅探 19=浏览器标识 20=网络日志 23=标记广告
// 24=刷新网页 25=扫描二维码 26=网站设定 27=脚本 28=广告拦截 29=字体大小
// 30=屏幕方向 31=清除数据 32=打印/PDF 33=朗读网页 34=添加到桌面 35=定制菜单
// 36=阅读模式 37=其它应用打开 38=游戏模式 39=AI 40=添加主页收藏 41=举报网站
export const MENU_NUMERIC_ID_TO_KEY: Record<string, string> = {
    '1': 'night_mode', '2': 'bookmarks', '3': 'history', '4': 'downloads',
    '5': 'incognito', '6': 'share', '7': 'add_bookmark', '8': 'pc_mode',
    '9': 'toolbox', '10': 'settings', '11': 'find', '12': 'save',
    '13': 'offline', '14': 'translate', '15': 'view_source', '16': 'fullscreen',
    '17': 'image_mode', '18': 'res_sniffer', '19': 'ua', '20': 'netlog',
    '23': 'mark_ad', '24': 'refresh_page', '25': 'scan_qr', '26': 'site_settings',
    '27': 'script', '28': 'adblock', '29': 'font_size', '30': 'screen_orientation',
    '31': 'clear_data', '32': 'print', '33': 'read_aloud', '34': 'add_to_desktop',
    '35': 'customize_menu', '36': 'reading_mode', '37': 'open_with', '38': 'game_mode',
    '39': 'ai', '40': 'add_home_fav', '41': 'report_site',
    // v7.5.0 新增
    '42': 'free_select'
};
export function menuKeyToNumericId(id: string): number {
    const keys = Object.keys(MENU_NUMERIC_ID_TO_KEY);
    for (let i = 0; i < keys.length; i++) {
        if (MENU_NUMERIC_ID_TO_KEY[keys[i]] === id) {
            return Number(keys[i]);
        }
    }
    return 0;
}
// 原版 displayedmenus/hiddenmenus 存逗号数字串（w9/k.java t0()/F2()/h5()，
// g6.p.h(',', iArr) 拼接）；本工程 menuOrder/menuHidden 存字符串 id 数组。
// 本工程字符串 id 数组 → 原版逗号数字串（未知 id 跳过）
export function menuKeysToIdCsv(keys: string[]): string {
    const parts: string[] = [];
    for (let i = 0; i < keys.length; i++) {
        const num = menuKeyToNumericId(keys[i]);
        if (num > 0) {
            parts.push(String(num));
        }
    }
    return parts.join(',');
}
// 原版逗号数字串 → 本工程字符串 id 数组（g6.p.p 语义：未知数字 id 跳过，保序）
export function menuIdCsvToKeys(csv: string): string[] {
    const result: string[] = [];
    if (csv === '') {
        return result;
    }
    const tokens = csv.split(',');
    for (let i = 0; i < tokens.length; i++) {
        const token = tokens[i].trim();
        if (token === '') {
            continue;
        }
        const key = MENU_NUMERIC_ID_TO_KEY[token];
        if (key !== undefined && result.indexOf(key) < 0) {
            result.push(key);
        }
    }
    return result;
}
// 原版 i8/l.a：菜单条目皮肤图标名（lb.b.a 第二参字符串值，皮肤目录下 <name>.png 覆盖）
// 菜单数字 id → 皮肤名（i8/l.java case 表，已逐项按字符串资源值核对）
export function menuSkinIconName(id: string): string {
    switch (id) {
        case 'night_mode':
            return 'ic_menu_night';
        case 'bookmarks':
            return 'ic_menu_bookmark';
        case 'history':
            return 'ic_menu_history';
        case 'downloads':
            return 'ic_menu_downloads';
        case 'incognito':
            return 'ic_menu_incognito_mode';
        case 'share':
            return 'ic_menu_share';
        case 'add_bookmark':
            return 'ic_menu_add_bookmark';
        case 'pc_mode':
            return 'ic_menu_desktop_mode';
        case 'toolbox':
            return 'ic_menu_tools';
        case 'settings':
            return 'ic_menu_settings';
        case 'find':
            return 'ic_menu_find';
        case 'save':
            return 'ic_menu_save';
        case 'offline':
            return 'ic_menu_offline';
        case 'translate':
            return 'ic_menu_translate';
        case 'view_source':
            return 'ic_menu_view_source';
        case 'fullscreen':
            return 'ic_menu_fullscreen';
        case 'image_mode':
            return 'ic_menu_image_mode';
        case 'res_sniffer':
            return 'ic_menu_resource';
        case 'ua':
            return 'ic_menu_useragent';
        case 'netlog':
            return 'ic_menu_network_log';
        case 'scan_qr':
            return 'ic_menu_scan';
        case 'add_to_desktop':
            return 'ic_menu_add_to_home_screen';
        case 'read_aloud':
            return 'ic_menu_read_aloud';
        case 'ai':
            return 'ic_menu_ai';
        case 'screen_orientation':
            return 'ic_menu_rotation';
        case 'adblock':
            return 'ic_menu_adblock';
        case 'mark_ad':
            return 'ic_menu_mark';
        case 'font_size':
            return 'ic_menu_font_size';
        case 'report_site':
            return 'ic_menu_report_abuse';
        case 'customize_menu':
            return 'ic_menu_customize_menu';
        case 'clear_data':
            return 'ic_menu_delete';
        case 'refresh_page':
            return 'ic_menu_reload';
        case 'site_settings':
            return 'ic_menu_site_conf';
        case 'script':
            return 'ic_menu_scripts';
        case 'print':
            return 'ic_menu_print';
        case 'reading_mode':
            return 'ic_menu_reader';
        case 'open_with':
            return 'ic_menu_open_with';
        case 'game_mode':
            return 'ic_menu_game_mode';
        case 'add_home_fav':
            return 'ic_menu_add_favorite';
        case 'free_select':
            return 'ic_menu_select_text';
        default:
            return '';
    }
}
// 图标为原版 Uia 7.4.0 APK 反解资源（resources.arsc drawable → r/j/<name>.png，
// 原样拷贝至 media/uia_menu_<id>.png，未做任何压缩/裁剪/转码）
export function menuIcon(id: string): Resource {
    switch (id) {
        case 'night_mode':
            return { "id": 16778043, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'bookmarks':
            return { "id": 16778030, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'history':
            return { "id": 16778038, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'downloads':
            return { "id": 16778033, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'incognito':
            return { "id": 16778040, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'share':
            return { "id": 16778058, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'add_bookmark':
            return { "id": 16778026, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'pc_mode':
            return { "id": 16778046, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'save':
            return { "id": 16778053, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'toolbox':
            return { "id": 16778060, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'settings':
            return { "id": 16778057, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'find':
            return { "id": 16778034, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'offline':
            return { "id": 16778044, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'translate':
            return { "id": 16778061, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'view_source':
            return { "id": 16778063, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'fullscreen':
            return { "id": 16778036, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'image_mode':
            return { "id": 16778039, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'res_sniffer':
            return { "id": 16778052, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'ua':
            return { "id": 16778062, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'netlog':
            return { "id": 16778042, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'scan_qr':
            return { "id": 16778054, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'add_to_desktop':
            return { "id": 16778028, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'read_aloud':
            return { "id": 16778048, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'ai':
            return { "id": 16778029, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'screen_orientation':
            return { "id": 16778055, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'adblock':
            return { "id": 16778025, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'mark_ad':
            return { "id": 16778041, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'font_size':
            return { "id": 16778035, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'report_site':
            return { "id": 16778051, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'customize_menu':
            return { "id": 16778032, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'refresh_page':
            return { "id": 16778050, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'site_settings':
            return { "id": 16778059, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'script':
            return { "id": 16778056, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'clear_data':
            return { "id": 16778031, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'print':
            return { "id": 16778047, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'reading_mode':
            return { "id": 16778049, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'open_with':
            return { "id": 16778045, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'game_mode':
            return { "id": 16778037, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'add_home_fav':
            return { "id": 16778027, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'free_select':
            // v7.5.0 新增：图标取自 HarmonyOS 图标库 ic_public_text.svg（原始字节未动）
            return { "id": 16777996, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        default:
            return { "id": 16778057, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
    }
}
export function menuLabel(id: string): Resource {
    switch (id) {
        case 'night_mode':
            return { "id": 16777484, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'bookmarks':
            return { "id": 16777318, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'history':
            return { "id": 16777426, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'downloads':
            return { "id": 16777389, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'incognito':
            return { "id": 16777443, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'share':
            return { "id": 16777814, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'add_bookmark':
            return { "id": 16777224, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'pc_mode':
            return { "id": 16777728, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'save':
            return { "id": 16777793, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'toolbox':
            return { "id": 16777836, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'settings':
            return { "id": 16777813, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'find':
            return { "id": 16777413, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'offline':
            return { "id": 16777491, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'translate':
            return { "id": 16777837, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'view_source':
            return { "id": 16777863, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'res_sniffer':
            return { "id": 16777780, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'add_to_desktop':
            return { "id": 16777227, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'script':
            return { "id": 16777802, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'adblock':
            return { "id": 16777223, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'ai':
            return { "id": 16777231, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'print':
            return { "id": 16777748, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'ua':
            return { "id": 16777319, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'netlog':
            return { "id": 16777470, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'screen_orientation':
            return { "id": 16777799, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'clear_data':
            return { "id": 16777323, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'mark_ad':
            return { "id": 16777464, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'scan_qr':
            return { "id": 16777797, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'customize_menu':
            return { "id": 16777352, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'refresh_page':
            return { "id": 16777771, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'read_aloud':
            return { "id": 16777758, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'font_size':
            return { "id": 16777414, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'report_site':
            return { "id": 16777778, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'fullscreen':
            return { "id": 16777416, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'image_mode':
            return { "id": 16777436, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'site_settings':
            return { "id": 16777821, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'reading_mode':
            return { "id": 16777768, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'open_with':
            return { "id": 16777497, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'game_mode':
            return { "id": 16777419, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'add_home_fav':
            return { "id": 16777225, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        case 'free_select':
            return { "id": 16777415, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
        default:
            return { "id": 16777813, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" };
    }
}
