import i18n from "@ohos:i18n";
import { isChineseChar, buildTokenSets } from "@normalized:N&&&entry/src/main/ets/common/Pinyin&";
import type { PinyinTokens } from "@normalized:N&&&entry/src/main/ets/common/Pinyin&";
export class SettingsIndexEntry {
    label: ResourceStr;
    desc?: ResourceStr;
    crumbs: ResourceStr[];
    keywords: string[];
    route: string;
    params?: string;
    targetId: string;
    constructor(label: ResourceStr, route: string, crumbs: ResourceStr[], keywords: string[], targetId: string, desc?: ResourceStr, params?: string) {
        this.label = label;
        this.desc = desc;
        this.crumbs = crumbs;
        this.keywords = keywords;
        this.route = route;
        this.params = params;
        this.targetId = targetId;
    }
}
// hb/b4.e4（原版面包屑：通用）
function g_hb_b4_e4(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777422, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
    return [
        new SettingsIndexEntry({ "id": 16777827, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'syncPage', crumbs, [] as string[], 'ssi_b4_26'),
        new SettingsIndexEntry({ "id": 16777319, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'uaPage', crumbs, ['UA', 'user agent'], 'mark_via_settings_site_UserAgentSettingsFragment_1'),
        new SettingsIndexEntry({ "id": 16777323, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsGeneral', crumbs, [] as string[], 'ssi_b4_3'),
        new SettingsIndexEntry({ "id": 16777223, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsAdBlock', crumbs, [] as string[], 'ssi_b4_4'),
        new SettingsIndexEntry({ "id": 16777821, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'siteSettings', crumbs, [] as string[], 'ssi_b4_5'),
        new SettingsIndexEntry({ "id": 16777724, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsGeneral', crumbs, [] as string[], 'ssi_b4_36'),
        new SettingsIndexEntry({ "id": 16777484, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsNight', crumbs, [] as string[], 'ssi_b4_6'),
        new SettingsIndexEntry({ "id": 16777768, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsReader', crumbs, [] as string[], 'ssi_b4_30'),
        new SettingsIndexEntry({ "id": 16777835, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'toolbarCustom', crumbs, [] as string[], 'ssi_b4_32'),
        new SettingsIndexEntry({ "id": 16777352, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'menuCustom', crumbs, [] as string[], 'ssi_b4_28'),
        new SettingsIndexEntry({ "id": 16777351, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'longPressCustom', crumbs, [] as string[], 'ssi_b4_37'),
        new SettingsIndexEntry({ "id": 16777448, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsGeneral', crumbs, ['language'], 'ssi_b4_9'),
        new SettingsIndexEntry({ "id": 16777432, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsGeneral', crumbs, [] as string[], 'ssi_b4_10'),
        new SettingsIndexEntry({ "id": 16777808, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsSearch', crumbs, [] as string[], 'ssi_b4_31'),
        new SettingsIndexEntry({ "id": 16777273, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'aiSettings', crumbs, [] as string[], 'ssi_b4_34'),
        new SettingsIndexEntry({ "id": 16777799, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsGeneral', crumbs, [] as string[], 'ssi_b4_13'),
        new SettingsIndexEntry({ "id": 16777565, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsGeneral', crumbs, ['下载路径', 'download directory'], 'ssi_b4_14'),
        new SettingsIndexEntry({ "id": 16777530, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsGeneral', crumbs, [] as string[], 'ssi_b4_15'),
        new SettingsIndexEntry({ "id": 16777584, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsGeneral', crumbs, [] as string[], 'ssi_b4_27'),
        new SettingsIndexEntry({ "id": 16777546, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsGeneral', crumbs, [] as string[], 'ssi_b4_18'),
        new SettingsIndexEntry({ "id": 16777599, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'fontPage', crumbs, [] as string[], 'ssi_b4_35'),
        new SettingsIndexEntry({ "id": 16777683, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsGesture', crumbs, [] as string[], 'ssi_b4_19'),
        new SettingsIndexEntry({ "id": 16777610, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsGeneral', crumbs, [] as string[], 'ssi_b4_20'),
        new SettingsIndexEntry({ "id": 16777609, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsGeneral', crumbs, [] as string[], 'ssi_b4_21'),
        new SettingsIndexEntry({ "id": 16777558, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsGeneral', crumbs, [] as string[], 'ssi_b4_22'),
        new SettingsIndexEntry({ "id": 16777666, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsGeneral', crumbs, ['恢复标签', '保留标签'], 'ssi_b4_23'),
        new SettingsIndexEntry({ "id": 16777687, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsGeneral', crumbs, [] as string[], 'ssi_b4_33'),
        new SettingsIndexEntry({ "id": 16777680, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsGeneral', crumbs, [] as string[], 'ssi_b4_24'),
    ];
}
// hb/u.k3（原版面包屑：通用 > 同步 > 云同步）
function g_hb_u_k3(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777422, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777827, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777682, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
    return [
        new SettingsIndexEntry('从云端同步', 'syncPage', crumbs, [] as string[], 'mark_via_settings_AccountFragment_4', '{"syncMode":0}'),
        new SettingsIndexEntry('上传到云端', 'syncPage', crumbs, [] as string[], 'mark_via_settings_AccountFragment_5', '{"syncMode":0}'),
        new SettingsIndexEntry('注销账号', 'syncPage', crumbs, [] as string[], 'mark_via_settings_AccountFragment_6', '{"syncMode":0}'),
        new SettingsIndexEntry('登录/注册', 'syncPage', crumbs, [] as string[], 'mark_via_settings_AccountFragment_1', '{"syncMode":0}'),
        new SettingsIndexEntry('云同步服务器', 'syncPage', crumbs, [] as string[], 'mark_via_settings_AccountFragment_3', '{"syncMode":0}'),
    ];
}
// nb/n.h3（原版面包屑：通用 > 同步 > WebDAV）
function g_nb_n_h3(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777422, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777827, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'WebDAV'];
    return [
        new SettingsIndexEntry('WebDAV', 'syncPage', crumbs, [] as string[], 'mark_via_syncing_SyncingFragment_2', '{"syncMode":1}'),
        new SettingsIndexEntry('自动同步', 'syncPage', crumbs, [] as string[], 'mark_via_syncing_SyncingFragment_3', '{"syncMode":1}'),
        new SettingsIndexEntry('同步的数据', 'syncPage', crumbs, [] as string[], 'mark_via_syncing_SyncingFragment_4', '{"syncMode":1}'),
        new SettingsIndexEntry('手动同步', 'syncPage', crumbs, [] as string[], 'mark_via_syncing_SyncingFragment_5', '{"syncMode":1}'),
    ];
}
// hb/w7.s3（原版面包屑：通用 > 浏览器标识）
function g_hb_w7_s3(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777422, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777319, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
    return [
        new SettingsIndexEntry({ "id": 16777510, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'uaPage', crumbs, [] as string[], 'ssi_w7_1'),
        new SettingsIndexEntry({ "id": 16777511, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'uaPage', crumbs, [] as string[], 'ssi_w7_2'),
    ];
}
// y7/d.j3（原版面包屑：通用 > 广告拦截）
function g_y7_d_j3(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777422, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777223, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
    return [
        new SettingsIndexEntry({ "id": 16777223, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsAdBlock', crumbs, [] as string[], 'ssi_d_1'),
        new SettingsIndexEntry({ "id": 16777570, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsAdBlock', crumbs, [] as string[], 'ssi_d_2'),
        new SettingsIndexEntry({ "id": 16777349, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'rules', crumbs, [] as string[], 'ssi_d_3'),
        new SettingsIndexEntry({ "id": 16777595, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'ruleSub', crumbs, [] as string[], 'ssi_d_4'),
        new SettingsIndexEntry({ "id": 16777579, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsAdBlock', crumbs, [] as string[], 'ssi_d_5'),
    ];
}
// y7/t0.F3（原版面包屑：通用 > 广告拦截 > 规则订阅）
function g_y7_t0_F3(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777422, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777223, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777595, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
    return [
        new SettingsIndexEntry({ "id": 16777299, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'ruleSub', crumbs, [] as string[], 'ssi_t0_2'),
    ];
}
// jb/y4.l3（原版面包屑：通用 > 网站设定）
function g_jb_y4_l3(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777422, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777821, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
    return [
        new SettingsIndexEntry({ "id": 16777289, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'siteAll', crumbs, [] as string[], 'ssi_y4_1'),
        new SettingsIndexEntry({ "id": 16777833, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'fontSettings', crumbs, [] as string[], 'mark_via_settings_site_TextSizeSettingsFragment_1'),
        new SettingsIndexEntry({ "id": 16777319, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'uaPage', crumbs, [] as string[], 'mark_via_settings_site_UserAgentSettingsFragment_1'),
        new SettingsIndexEntry({ "id": 16777728, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'desktopMode', crumbs, [] as string[], 'mark_via_settings_site_DesktopModeSettingsFragment_1'),
        new SettingsIndexEntry({ "id": 16777606, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'imageSetting', crumbs, [] as string[], 'mark_via_settings_site_ImagesSettingsFragment_1'),
        new SettingsIndexEntry('JavaScript', 'jsSetting', crumbs, [] as string[], 'mark_via_settings_site_JavaScriptSettingsFragment_1'),
        new SettingsIndexEntry('Cookies', 'cookiesSetting', crumbs, [] as string[], 'mark_via_settings_site_CookiesSettingsFragment_1'),
        new SettingsIndexEntry({ "id": 16777655, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'popupSetting', crumbs, [] as string[], 'mark_via_settings_site_PopupsSettingsFragment_1'),
        new SettingsIndexEntry({ "id": 16777223, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'adBlockException', crumbs, [] as string[], 'mark_via_blocker_AdBlockFragment_1'),
        new SettingsIndexEntry({ "id": 16777549, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'permissionPage', crumbs, [] as string[], 'mark_via_settings_site_ClipboardSettingsFragment_1', '{"kind":"clipboard"}'),
        new SettingsIndexEntry({ "id": 16777631, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'permissionPage', crumbs, [] as string[], 'mark_via_settings_site_OpenAppSettingsFragment_1', '{"kind":"openapp"}'),
        new SettingsIndexEntry({ "id": 16777620, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'permissionPage', crumbs, [] as string[], 'mark_via_settings_site_LocationSettingsFragment_1', '{"kind":"geo"}'),
        new SettingsIndexEntry({ "id": 16777731, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'permissionPage', crumbs, [] as string[], 'mark_via_settings_site_CameraSettingsFragment_1', '{"kind":"camera"}'),
        new SettingsIndexEntry({ "id": 16777736, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'permissionPage', crumbs, [] as string[], 'mark_via_settings_site_MicrophoneSettingsFragment_1', '{"kind":"mic"}'),
        new SettingsIndexEntry({ "id": 16777649, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'permissionPage', crumbs, [] as string[], 'mark_via_settings_site_PageRedirectionSettingsFragment_1', '{"kind":"redirect"}'),
        new SettingsIndexEntry({ "id": 16777513, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'permissionPage', crumbs, [] as string[], 'mark_via_settings_site_VibrateSettingsFragment_1', '{"kind":"vibrate"}'),
        new SettingsIndexEntry({ "id": 16777657, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'permissionPage', crumbs, [] as string[], 'mark_via_settings_site_GoBackWithoutReloadingSettingsFragment_1', '{"kind":"backreload"}'),
    ];
}
// jb/k5.t3（原版面包屑：通用 > 网站设定 > 字体大小）
function g_jb_k5_t3(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777422, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777821, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777833, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
    return [
        new SettingsIndexEntry({ "id": 16777833, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'fontSettings', crumbs, ['字号', 'font size'], 'ssi_k5_1'),
        new SettingsIndexEntry({ "id": 16777601, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'fontSettings', crumbs, [] as string[], 'ssi_k5_3'),
        new SettingsIndexEntry({ "id": 16777529, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'fontSettings', crumbs, [] as string[], 'ssi_k5_2'),
    ];
}
// jb/v5.r3（原版面包屑：通用 > 网站设定 > 浏览器标识）
function g_jb_v5_r3(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777422, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777821, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777319, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
    return [
        new SettingsIndexEntry({ "id": 16777319, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'uaPage', crumbs, ['UA', 'user agent'], 'ssi_v5_1'),
        new SettingsIndexEntry({ "id": 16777529, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'uaException', crumbs, [] as string[], 'ssi_v5_2'),
    ];
}
// jb/r0.q3（原版面包屑：通用 > 网站设定 > 电脑模式）
function g_jb_r0_q3(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777422, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777821, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777728, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
    return [
        new SettingsIndexEntry({ "id": 16777728, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'desktopMode', crumbs, [] as string[], 'ssi_r0_1'),
        new SettingsIndexEntry({ "id": 16777529, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'desktopMode', crumbs, [] as string[], 'ssi_r0_2'),
    ];
}
// jb/n1.r3（原版面包屑：通用 > 网站设定 > 图像）
function g_jb_n1_r3(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777422, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777821, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777606, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
    return [
        new SettingsIndexEntry({ "id": 16777606, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'imageSetting', crumbs, [] as string[], 'ssi_n1_1'),
        new SettingsIndexEntry({ "id": 16777529, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'imageSetting', crumbs, [] as string[], 'ssi_n1_2'),
    ];
}
// jb/y1.q3（原版面包屑：通用 > 网站设定 > JavaScript）
function g_jb_y1_q3(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777422, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777821, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'JavaScript'];
    return [
        new SettingsIndexEntry('JavaScript', 'jsSetting', crumbs, [] as string[], 'ssi_y1_1'),
        new SettingsIndexEntry({ "id": 16777529, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'jsSetting', crumbs, [] as string[], 'ssi_y1_2'),
    ];
}
// jb/i0.h3（原版面包屑：通用 > 网站设定 > Cookies）
function g_jb_i0_h3(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777422, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777821, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'Cookies'];
    return [
        new SettingsIndexEntry('Cookies', 'cookiesSetting', crumbs, [] as string[], 'ssi_i0_1'),
        new SettingsIndexEntry({ "id": 16777539, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'cookiesSetting', crumbs, [] as string[], 'ssi_i0_2'),
    ];
}
// jb/u3.h3（原版面包屑：通用 > 网站设定 > 弹出式窗口）
function g_jb_u3_h3(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777422, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777821, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777655, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
    return [
        new SettingsIndexEntry({ "id": 16777655, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'popupSetting', crumbs, [] as string[], 'ssi_u3_1'),
    ];
}
// jb/i.q3（原版面包屑：通用 > 网站设定 > 广告拦截）
function g_jb_i_q3(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777422, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777821, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777223, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
    return [
        new SettingsIndexEntry({ "id": 16777223, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsAdBlock', crumbs, [] as string[], 'mark_via_blocker_AdBlockFragment_1'),
        new SettingsIndexEntry({ "id": 16777529, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'adBlockException', crumbs, [] as string[], 'ssi_i_2'),
    ];
}
// jb/e0.q3（原版面包屑：通用 > 网站设定 > 剪贴板）
function g_jb_e0_q3(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777422, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777821, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777549, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
    return [
        new SettingsIndexEntry({ "id": 16777549, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'permissionPage', crumbs, [] as string[], 'ssi_e0_1', '{"kind":"clipboard"}'),
        new SettingsIndexEntry({ "id": 16777529, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'permissionPage', crumbs, [] as string[], 'ssi_e0_2'),
    ];
}
// jb/f3.q3（原版面包屑：通用 > 网站设定 > 打开应用）
function g_jb_f3_q3(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777422, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777821, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777631, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
    return [
        new SettingsIndexEntry({ "id": 16777631, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'permissionPage', crumbs, [] as string[], 'ssi_f3_1', '{"kind":"openapp"}'),
        new SettingsIndexEntry({ "id": 16777529, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'permissionPage', crumbs, [] as string[], 'ssi_f3_2'),
    ];
}
// jb/j2.q3（原版面包屑：通用 > 网站设定 > 位置信息）
function g_jb_j2_q3(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777422, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777821, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777620, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
    return [
        new SettingsIndexEntry({ "id": 16777620, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'permissionPage', crumbs, [] as string[], 'ssi_j2_1', '{"kind":"geo"}'),
        new SettingsIndexEntry({ "id": 16777529, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'permissionPage', crumbs, [] as string[], 'ssi_j2_2'),
    ];
}
// jb/t.q3（原版面包屑：通用 > 网站设定 > 摄像头）
function g_jb_t_q3(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777422, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777821, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777731, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
    return [
        new SettingsIndexEntry({ "id": 16777731, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'permissionPage', crumbs, [] as string[], 'ssi_t_1', '{"kind":"camera"}'),
        new SettingsIndexEntry({ "id": 16777529, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'permissionPage', crumbs, [] as string[], 'ssi_t_2'),
    ];
}
// jb/u2.q3（原版面包屑：通用 > 网站设定 > 麦克风）
function g_jb_u2_q3(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777422, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777821, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777736, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
    return [
        new SettingsIndexEntry({ "id": 16777736, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'permissionPage', crumbs, [] as string[], 'ssi_u2_1', '{"kind":"mic"}'),
        new SettingsIndexEntry({ "id": 16777529, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'permissionPage', crumbs, [] as string[], 'ssi_u2_2'),
    ];
}
// jb/q3.q3（原版面包屑：通用 > 网站设定 > 页面重定向）
function g_jb_q3_q3(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777422, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777821, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777649, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
    return [
        new SettingsIndexEntry({ "id": 16777649, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'permissionPage', crumbs, [] as string[], 'ssi_q3_1', '{"kind":"redirect"}'),
        new SettingsIndexEntry({ "id": 16777529, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'permissionPage', crumbs, [] as string[], 'ssi_q3_2'),
    ];
}
// jb/z5.g3（原版面包屑：通用 > 网站设定 > 振动）
function g_jb_z5_g3(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777422, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777821, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777513, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
    return [
        new SettingsIndexEntry({ "id": 16777513, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'permissionPage', crumbs, [] as string[], 'ssi_z5_1', '{"kind":"vibrate"}'),
    ];
}
// jb/c1.q3（原版面包屑：通用 > 网站设定 > 返回不重载）
function g_jb_c1_q3(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777422, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777821, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777657, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
    return [
        new SettingsIndexEntry({ "id": 16777657, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'permissionPage', crumbs, [] as string[], 'ssi_c1_1', '{"kind":"backreload"}'),
        new SettingsIndexEntry({ "id": 16777529, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'permissionPage', crumbs, [] as string[], 'ssi_c1_2'),
    ];
}
// va/e1.r3（原版面包屑：通用 > 密码管理器）
function g_va_e1_r3(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777422, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777724, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
    return [
        new SettingsIndexEntry('提示保存密码', 'settingsGeneral', crumbs, [] as string[], 'ssi_e1_1'),
        new SettingsIndexEntry({ "id": 16777652, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsGeneral', crumbs, [] as string[], 'ssi_e1_2'),
        new SettingsIndexEntry('不保存密码的网站', 'settingsGeneral', crumbs, [] as string[], 'ssi_e1_5'),
        new SettingsIndexEntry('导入密码', 'settingsGeneral', crumbs, [] as string[], 'ssi_e1_3'),
        new SettingsIndexEntry('导出密码', 'settingsGeneral', crumbs, [] as string[], 'ssi_e1_4'),
    ];
}
// hb/o4.m3（原版面包屑：通用 > 夜间模式）
function g_hb_o4_m3(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777422, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777484, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
    return [
        new SettingsIndexEntry({ "id": 16777866, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsNight', crumbs, [] as string[], 'ssi_o4_1'),
        new SettingsIndexEntry({ "id": 16777480, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsNight', crumbs, [] as string[], 'ssi_o4_2'),
    ];
}
// hb/o5.l3（原版面包屑：通用 > 阅读模式）
function g_hb_o5_l3(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777422, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777768, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
    return [
        new SettingsIndexEntry({ "id": 16777765, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsReader', crumbs, [] as string[], 'ssi_o5_1'),
        new SettingsIndexEntry({ "id": 16777833, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsReader', crumbs, ['字号', 'font size'], 'ssi_o5_2'),
        new SettingsIndexEntry({ "id": 16777348, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'readerCss', crumbs, [] as string[], 'ssi_o5_3'),
        new SettingsIndexEntry({ "id": 16777293, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsReader', crumbs, [] as string[], 'ssi_o5_m10003'),
    ];
}
// hb/l7.p3（原版面包屑：通用 > 工具栏设置）
function g_hb_l7_p3(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777422, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777835, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
    return [
        new SettingsIndexEntry({ "id": 16777292, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'toolbarCustom', crumbs, [] as string[], 'ssi_l7_1'),
        new SettingsIndexEntry({ "id": 16777297, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'toolbarCustom', crumbs, ['[总是显示|滑动来显示/隐藏|点击来显示/隐藏]'], 'ssi_l7_2'),
        new SettingsIndexEntry({ "id": 16777400, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'toolbarCustom', crumbs, [] as string[], 'ssi_l7_3'),
        new SettingsIndexEntry({ "id": 16777228, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'toolbarCustom', crumbs, [] as string[], 'ssi_l7_4'),
        new SettingsIndexEntry({ "id": 16777335, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'toolbarCustom', crumbs, ['变色', '上色'], 'ssi_l7_5'),
    ];
}
// g8/s.r3（原版面包屑：通用 > 定制菜单）
function g_g8_s_r3(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777422, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777352, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
    return [
        new SettingsIndexEntry({ "id": 16777484, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsNight', crumbs, [] as string[], 'ssi_s_1'),
        new SettingsIndexEntry({ "id": 16777318, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'menuCustom', crumbs, [] as string[], 'ssi_s_2'),
        new SettingsIndexEntry({ "id": 16777426, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'menuCustom', crumbs, [] as string[], 'ssi_s_3'),
        new SettingsIndexEntry({ "id": 16777378, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'menuCustom', crumbs, [] as string[], 'ssi_s_4'),
        new SettingsIndexEntry({ "id": 16777443, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'menuCustom', crumbs, [] as string[], 'ssi_s_5'),
        new SettingsIndexEntry({ "id": 16777814, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'menuCustom', crumbs, [] as string[], 'ssi_s_6'),
        new SettingsIndexEntry({ "id": 16777224, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'menuCustom', crumbs, [] as string[], 'ssi_s_7'),
        new SettingsIndexEntry({ "id": 16777728, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'desktopMode', crumbs, [] as string[], 'ssi_s_8'),
        new SettingsIndexEntry({ "id": 16777836, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'menuCustom', crumbs, [] as string[], 'ssi_s_9'),
        new SettingsIndexEntry({ "id": 16777813, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'menuCustom', crumbs, [] as string[], 'ssi_s_10'),
        new SettingsIndexEntry({ "id": 16777413, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'menuCustom', crumbs, [] as string[], 'ssi_s_11'),
        new SettingsIndexEntry({ "id": 16777793, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'menuCustom', crumbs, [] as string[], 'ssi_s_12'),
        new SettingsIndexEntry({ "id": 16777491, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'menuCustom', crumbs, [] as string[], 'ssi_s_13'),
        new SettingsIndexEntry({ "id": 16777837, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'menuCustom', crumbs, [] as string[], 'ssi_s_14'),
        new SettingsIndexEntry({ "id": 16777863, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'menuCustom', crumbs, [] as string[], 'ssi_s_15'),
        new SettingsIndexEntry({ "id": 16777416, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'menuCustom', crumbs, [] as string[], 'ssi_s_16'),
        new SettingsIndexEntry({ "id": 16777436, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'menuCustom', crumbs, [] as string[], 'ssi_s_17'),
        new SettingsIndexEntry({ "id": 16777780, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'menuCustom', crumbs, [] as string[], 'ssi_s_18'),
        new SettingsIndexEntry({ "id": 16777319, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'uaPage', crumbs, [] as string[], 'ssi_s_19'),
        new SettingsIndexEntry({ "id": 16777470, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'menuCustom', crumbs, [] as string[], 'ssi_s_20'),
        new SettingsIndexEntry({ "id": 16777464, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'menuCustom', crumbs, [] as string[], 'ssi_s_23'),
        new SettingsIndexEntry({ "id": 16777770, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'menuCustom', crumbs, [] as string[], 'ssi_s_24'),
        new SettingsIndexEntry({ "id": 16777798, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'menuCustom', crumbs, [] as string[], 'ssi_s_25'),
        new SettingsIndexEntry({ "id": 16777821, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'siteSettings', crumbs, [] as string[], 'ssi_s_26'),
        new SettingsIndexEntry({ "id": 16777802, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'menuCustom', crumbs, [] as string[], 'ssi_s_27'),
        new SettingsIndexEntry({ "id": 16777223, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsAdBlock', crumbs, [] as string[], 'ssi_s_28'),
        new SettingsIndexEntry({ "id": 16777323, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'menuCustom', crumbs, [] as string[], 'ssi_s_31'),
        new SettingsIndexEntry({ "id": 16777833, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'fontSettings', crumbs, [] as string[], 'ssi_s_29'),
        new SettingsIndexEntry({ "id": 16777799, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'menuCustom', crumbs, [] as string[], 'ssi_s_30'),
        new SettingsIndexEntry({ "id": 16777748, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'menuCustom', crumbs, [] as string[], 'ssi_s_32'),
        new SettingsIndexEntry({ "id": 16777758, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'menuCustom', crumbs, [] as string[], 'ssi_s_33'),
        new SettingsIndexEntry({ "id": 16777227, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'menuCustom', crumbs, ['快捷方式', '添加到主屏幕'], 'ssi_s_34'),
        new SettingsIndexEntry({ "id": 16777352, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'menuCustom', crumbs, [] as string[], 'ssi_s_35'),
        new SettingsIndexEntry({ "id": 16777768, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsReader', crumbs, [] as string[], 'ssi_s_36'),
        new SettingsIndexEntry({ "id": 16777497, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'menuCustom', crumbs, [] as string[], 'ssi_s_37'),
        new SettingsIndexEntry({ "id": 16777419, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'menuCustom', crumbs, [] as string[], 'ssi_s_38'),
        new SettingsIndexEntry({ "id": 16777231, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'menuCustom', crumbs, [] as string[], 'ssi_s_39'),
        new SettingsIndexEntry({ "id": 16777225, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'menuCustom', crumbs, [] as string[], 'ssi_s_40'),
        new SettingsIndexEntry({ "id": 16777778, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'menuCustom', crumbs, [] as string[], 'ssi_s_41'),
    ];
}
// g8/w.i3（原版面包屑：通用 > 定制长按菜单）
function g_g8_w_i3(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777422, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777351, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
    return [
        new SettingsIndexEntry({ "id": 16777493, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'longPressCustom', crumbs, [] as string[], 'ssi_w_0'),
        new SettingsIndexEntry({ "id": 16777494, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'longPressCustom', crumbs, [] as string[], 'ssi_w_1'),
        new SettingsIndexEntry({ "id": 16777524, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'longPressCustom', crumbs, [] as string[], 'ssi_w_2'),
        new SettingsIndexEntry({ "id": 16777523, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'longPressCustom', crumbs, [] as string[], 'ssi_w_6'),
        new SettingsIndexEntry({ "id": 16777508, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'longPressCustom', crumbs, [] as string[], 'ssi_w_38'),
        new SettingsIndexEntry('复制图片', 'longPressCustom', crumbs, [] as string[], 'ssi_w_39'),
        new SettingsIndexEntry({ "id": 16777684, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'longPressCustom', crumbs, [] as string[], 'ssi_w_33'),
        new SettingsIndexEntry({ "id": 16777675, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'longPressCustom', crumbs, [] as string[], 'ssi_w_7'),
        new SettingsIndexEntry({ "id": 16777522, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'longPressCustom', crumbs, [] as string[], 'ssi_w_8'),
        new SettingsIndexEntry({ "id": 16777521, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'longPressCustom', crumbs, [] as string[], 'ssi_w_22'),
        new SettingsIndexEntry({ "id": 16777464, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'longPressCustom', crumbs, [] as string[], 'ssi_w_23'),
        new SettingsIndexEntry({ "id": 16777688, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'longPressCustom', crumbs, [] as string[], 'ssi_w_29'),
        new SettingsIndexEntry({ "id": 16777415, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'longPressCustom', crumbs, [] as string[], 'ssi_w_35'),
        new SettingsIndexEntry({ "id": 16777798, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'longPressCustom', crumbs, ['扫码'], 'ssi_w_34'),
        new SettingsIndexEntry({ "id": 16777346, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'longPressCustom', crumbs, [] as string[], 'ssi_w_3'),
        new SettingsIndexEntry({ "id": 16777814, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'longPressCustom', crumbs, [] as string[], 'ssi_w_31'),
    ];
}
// hb/b6.k3（原版面包屑：通用 > 搜索设置）
function g_hb_b6_k3(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777422, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777808, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
    return [
        new SettingsIndexEntry({ "id": 16777805, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsSearch', crumbs, [] as string[], 'ssi_b6_1'),
        new SettingsIndexEntry({ "id": 16777809, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsSearch', crumbs, [] as string[], 'ssi_b6_2'),
        new SettingsIndexEntry({ "id": 16777679, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsSearchToolbar', crumbs, [] as string[], 'ssi_b6_3'),
    ];
}
// hb/i6.q3（原版面包屑：通用 > 搜索设置 > 搜索工具栏）
function g_hb_i6_q3(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777422, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777808, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777679, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
    return [
        new SettingsIndexEntry({ "id": 16777572, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsSearchToolbar', crumbs, [] as string[], 'ssi_i6_1'),
    ];
}
// y8/o.j3（原版面包屑：通用 > AI 设置）
function g_y8_o_j3(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777422, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777273, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
    return [
        new SettingsIndexEntry({ "id": 16777267, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'aiProviders', crumbs, [] as string[], 'ssi_o_1'),
        new SettingsIndexEntry({ "id": 16777266, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'aiPrompts', crumbs, [] as string[], 'ssi_o_2'),
    ];
}
// hb/v4.o3（原版面包屑：通用 > 操作设定）
function g_hb_v4_o3(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777422, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777683, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
    return [
        new SettingsIndexEntry({ "id": 16777536, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsGesture', crumbs, [] as string[], 'ssi_v4_1'),
        new SettingsIndexEntry({ "id": 16777514, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsGesture', crumbs, ['音量键', '翻页', '滚动', 'volume keys'], 'ssi_v4_2'),
        new SettingsIndexEntry('视频播放器手势', 'settingsGesture', crumbs, [] as string[], 'ssi_v4_4'),
        new SettingsIndexEntry({ "id": 16777618, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'keyboardShortcuts', crumbs, [] as string[], 'ssi_v4_3'),
        new SettingsIndexEntry('工具栏', 'settingsGesture', crumbs, [] as string[], 'ssi_v4_m10001'),
        new SettingsIndexEntry({ "id": 16777409, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsGesture', crumbs, ['悬浮按钮', 'floating button'], 'ssi_v4_m10002'),
    ];
}
// hb/c8.g3（原版面包屑：通用 > 操作设定 > 视频播放器手势）
function g_hb_c8_g3(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777422, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777683, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, '视频播放器手势'];
    return [
        new SettingsIndexEntry({ "id": 16777573, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsGesture', crumbs, [] as string[], 'ssi_v4_4'),
    ];
}
// c9/t.h3（原版面包屑：定制 > Logo）
function g_c9_t_h3(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777350, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777693, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
    return [
        new SettingsIndexEntry({ "id": 16777693, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsCustom', crumbs, [] as string[], 'custom_logo_1', '{"section":"logo"}'),
        new SettingsIndexEntry({ "id": 16777833, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'fontSettings', crumbs, [] as string[], 'custom_logo_5', '{"section":"logo"}'),
        new SettingsIndexEntry({ "id": 16777600, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsCustom', crumbs, [] as string[], 'custom_logo_6', '{"section":"logo"}'),
        new SettingsIndexEntry({ "id": 16777517, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsCustom', crumbs, [] as string[], 'custom_logo_3', '{"section":"logo"}'),
        new SettingsIndexEntry({ "id": 16777602, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsCustom', crumbs, [] as string[], 'custom_logo_2', '{"section":"logo"}'),
        new SettingsIndexEntry({ "id": 16777552, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsCustom', crumbs, [] as string[], 'custom_logo_4', '{"section":"logo"}'),
    ];
}
// c9/u.Z2（原版面包屑：定制 > 搜索框）
function g_c9_u_Z2(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777350, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777694, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
    return [
        new SettingsIndexEntry({ "id": 16777552, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsCustom', crumbs, [] as string[], 'custom_searchbar_1', '{"section":"search"}'),
        new SettingsIndexEntry({ "id": 16777629, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsCustom', crumbs, [] as string[], 'custom_searchbar_2', '{"section":"search"}'),
        new SettingsIndexEntry({ "id": 16777697, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsCustom', crumbs, [] as string[], 'custom_searchbar_4', '{"section":"search"}'),
        new SettingsIndexEntry({ "id": 16777696, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsCustom', crumbs, [] as string[], 'custom_searchbar_3', '{"section":"search"}'),
        new SettingsIndexEntry({ "id": 16777672, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsCustom', crumbs, [] as string[], 'custom_searchbar_5', '{"section":"search"}'),
    ];
}
// c9/h.h3（原版面包屑：定制 > 背景）
function g_c9_h_h3(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777350, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777691, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
    return [
        new SettingsIndexEntry({ "id": 16777691, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsCustom', crumbs, [] as string[], 'custom_background_1', '{"section":"bg"}'),
        new SettingsIndexEntry({ "id": 16777703, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsCustom', crumbs, [] as string[], 'custom_background_3', '{"section":"bg"}'),
        new SettingsIndexEntry({ "id": 16777629, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsCustom', crumbs, [] as string[], 'custom_background_2', '{"section":"bg"}'),
    ];
}
// c9/k.Z2（原版面包屑：定制 > 收藏）
function g_c9_k_Z2(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777350, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777518, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
    return [
        new SettingsIndexEntry({ "id": 16777517, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsCustom', crumbs, [] as string[], 'custom_favorite_1', '{"section":"fav"}'),
        new SettingsIndexEntry({ "id": 16777602, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsCustom', crumbs, [] as string[], 'custom_favorite_2', '{"section":"fav"}'),
        new SettingsIndexEntry({ "id": 16777552, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsCustom', crumbs, [] as string[], 'custom_favorite_3', '{"section":"fav"}'),
        new SettingsIndexEntry({ "id": 16777590, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsCustom', crumbs, [] as string[], 'custom_favorite_4', '{"section":"fav"}'),
        new SettingsIndexEntry({ "id": 16777587, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsCustom', crumbs, [] as string[], 'custom_favorite_5', '{"section":"fav"}'),
    ];
}
// c9/x.b3（原版面包屑：定制 > 高级）
function g_c9_x_b3(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777350, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777230, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
    return [
        new SettingsIndexEntry('搜索位置', 'settingsCustom', crumbs, [] as string[], 'custom_settings_5', '{"section":"adv"}'),
        new SettingsIndexEntry({ "id": 16777669, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsCustom', crumbs, [] as string[], 'custom_settings_3', '{"section":"adv"}'),
        new SettingsIndexEntry({ "id": 16777676, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsCustom', crumbs, [] as string[], 'custom_settings_1', '{"section":"adv"}'),
        new SettingsIndexEntry({ "id": 16777554, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'homeCss', crumbs, [] as string[], 'custom_settings_0', '{"section":"adv"}'),
        new SettingsIndexEntry({ "id": 16777586, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsCustom', crumbs, [] as string[], 'custom_settings_2', '{"section":"adv"}'),
        new SettingsIndexEntry({ "id": 16777783, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsCustom', crumbs, [] as string[], 'custom_settings_4', '{"section":"adv"}'),
    ];
}
// hb/y4.g3（原版面包屑：隐私）
function g_hb_y4_g3(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777749, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
    return [
        new SettingsIndexEntry({ "id": 16777376, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsPrivacy', crumbs, ['DNT'], 'ssi_y4_p1'),
        new SettingsIndexEntry({ "id": 16777365, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsPrivacy', crumbs, [] as string[], 'ssi_y4_p6'),
        new SettingsIndexEntry({ "id": 16777374, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsPrivacy', crumbs, ['GPC'], 'ssi_y4_p4'),
    ];
}
// hb/z.i3（原版面包屑：高级）
function g_hb_z_i3(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777230, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
    return [
        new SettingsIndexEntry({ "id": 16777353, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsAdvanced', crumbs, [] as string[], 'ssi_z_4'),
        new SettingsIndexEntry({ "id": 16777298, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsAdvanced', crumbs, [] as string[], 'ssi_z_1'),
        new SettingsIndexEntry({ "id": 16777291, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsAdvanced', crumbs, [] as string[], 'ssi_z_3'),
        new SettingsIndexEntry('禁用预测返回手势', 'settingsAdvanced', crumbs, [] as string[], 'ssi_z_8'),
        new SettingsIndexEntry('禁用 Custom Tabs', 'settingsAdvanced', crumbs, [] as string[], 'ssi_z_7'),
        new SettingsIndexEntry({ "id": 16777364, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsAdvanced', crumbs, [] as string[], 'ssi_z_5'),
        new SettingsIndexEntry({ "id": 16777433, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'sslWhitelist', crumbs, [] as string[], 'ssi_z_6'),
    ];
}
// oa/f1.b4（原版面包屑：脚本）
function g_oa_f1_b4(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777802, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
    return [
        new SettingsIndexEntry({ "id": 16777399, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsScript', crumbs, [] as string[], 'ssi_f1_1'),
        new SettingsIndexEntry({ "id": 16777299, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsScript', crumbs, [] as string[], 'ssi_f1_2'),
    ];
}
// hb/b2.i3（原版面包屑：实验）
function g_hb_b2_i3(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777581, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
    return [
        new SettingsIndexEntry({ "id": 16777695, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'skinPage', crumbs, [] as string[], 'ssi_b2_2'),
        new SettingsIndexEntry({ "id": 16777541, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsExperimental', crumbs, [] as string[], 'ssi_b2_1'),
        new SettingsIndexEntry({ "id": 16777685, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsExperimental', crumbs, [] as string[], 'ssi_b2_3'),
    ];
}
// hb/d.i3（原版面包屑：关于）
function g_hb_d_i3(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777222, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }];
    return [
        new SettingsIndexEntry({ "id": 16777322, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsAbout', crumbs, [] as string[], 'ssi_d_12'),
        new SettingsIndexEntry({ "id": 16777617, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsAbout', crumbs, [] as string[], 'ssi_d_5'),
        new SettingsIndexEntry({ "id": 16777446, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsAbout', crumbs, [] as string[], 'ssi_d_6'),
        new SettingsIndexEntry({ "id": 16777338, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsAbout', crumbs, [] as string[], 'ssi_d_13'),
        new SettingsIndexEntry({ "id": 16777869, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsAbout', crumbs, [] as string[], 'ssi_d_14'),
        new SettingsIndexEntry({ "id": 16777425, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsAbout', crumbs, [] as string[], 'ssi_d_4'),
        new SettingsIndexEntry({ "id": 16777832, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsAbout', crumbs, [] as string[], 'ssi_d_2'),
        new SettingsIndexEntry({ "id": 16777750, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'settingsAbout', crumbs, [] as string[], 'ssi_d_3'),
        new SettingsIndexEntry({ "id": 16777496, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, 'licensePage', crumbs, [] as string[], 'ssi_d_1'),
        new SettingsIndexEntry('备案号', 'settingsAbout', crumbs, [] as string[], 'about_filing'),
    ];
}
// hb/n0.q3（原版面包屑：设置 > 关于 > 调试信息）
function g_hb_n0_q3(): SettingsIndexEntry[] {
    const crumbs: ResourceStr[] = [{ "id": 16777813, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, { "id": 16777222, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, '调试信息'];
    return [];
}
// 全量索引：按页面分组静态构建（文案随系统语言，通过资源引用运行时解析）
export function buildSettingsIndex(): SettingsIndexEntry[] {
    const all: SettingsIndexEntry[] = [];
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
    ];
    for (let i = 0; i < groups.length; i++) {
        for (let j = 0; j < groups[i].length; j++) {
            all.push(groups[i][j]);
        }
    }
    return all;
}
// ResourceStr → 当前语言文案
export function resolveText(context: Context, text: ResourceStr): string {
    if (typeof text === 'string') {
        return text;
    }
    return context.resourceManager.getStringSync(text as Resource);
}
function textHasChinese(text: string): boolean {
    for (let i = 0; i < text.length; i++) {
        if (isChineseChar(text.charAt(i))) {
            return true;
        }
    }
    return false;
}
// 运行时搜索条目：标题（支持首字母匹配）+ 描述 + 关键词（均支持全拼）
class SearchItem {
    entry: SettingsIndexEntry;
    sets: PinyinTokens[];
    constructor(entry: SettingsIndexEntry, sets: PinyinTokens[]) {
        this.entry = entry;
        this.sets = sets;
    }
}
// 索引缓存：按语言缓存，语言变化（locale 不同）时重建
let cacheLocale: string = '';
let cacheItems: SearchItem[] = [];
function buildSearchItems(context: Context): SearchItem[] {
    const locale: string = i18n.System.getSystemLanguage();
    if (locale === cacheLocale && cacheItems.length > 0) {
        return cacheItems;
    }
    const items: SearchItem[] = [];
    const all = buildSettingsIndex();
    const isZh = locale.startsWith('zh');
    for (let i = 0; i < all.length; i++) {
        const entry = all[i];
        const sets: PinyinTokens[] = [];
        buildTokenSets(resolveText(context, entry.label), true, sets);
        if (entry.desc !== undefined) {
            buildTokenSets(resolveText(context, entry.desc), false, sets);
        }
        if (entry.keywords.length > 0 && isZh) {
            // 原版 h.d：非 zh 环境剔除含中文关键词
            for (let k = 0; k < entry.keywords.length; k++) {
                buildTokenSets(entry.keywords[k], false, sets);
            }
        }
        items.push(new SearchItem(entry, sets));
    }
    cacheLocale = locale;
    cacheItems = items;
    return items;
}
function matchAny(sets: PinyinTokens[], token: string): boolean {
    for (let i = 0; i < sets.length; i++) {
        if (sets[i].match(token)) {
            return true;
        }
    }
    return false;
}
// 设置内搜索：查询按空白分词，逐 token 全命中（AND）；支持全拼/拼音首字母/别名关键词
export function searchSettingsEntries(context: Context, keyword: string): SettingsIndexEntry[] {
    const query = keyword.trim().toLowerCase();
    if (query === '') {
        return [];
    }
    const tokens = query.split(/s+/);
    const items = buildSearchItems(context);
    const results: SettingsIndexEntry[] = [];
    for (let i = 0; i < items.length; i++) {
        const item = items[i];
        let ok = true;
        for (let t = 0; t < tokens.length; t++) {
            if (!matchAny(item.sets, tokens[t])) {
                ok = false;
                break;
            }
        }
        if (ok) {
            results.push(item.entry);
        }
    }
    return results;
}
