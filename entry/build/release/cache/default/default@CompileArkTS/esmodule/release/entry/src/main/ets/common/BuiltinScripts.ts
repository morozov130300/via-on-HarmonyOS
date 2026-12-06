import type common from "@ohos:app.ability.common";
import util from "@ohos:util";
import i18n from "@ohos:i18n";
import { parseUserScriptMeta } from "@normalized:N&&&entry/src/main/ets/common/Types&";
import type { AppSettings } from './Settings';
// 原版 v7.5.0 x8/j0.d + c6/x1 + x8/x3：内置「Translate Web Pages」整页翻译引擎。
// 引擎本体是 xnx3/translate.js v3.14.0 改版用户脚本（rawfile/translate_web.js，153267 字节，
// 与原版 c6/v.b() 逐字节一致），以常驻内置脚本形式安装：
//   · rec id = -101（负数 id 为内置脚本，原版 qa.c 同号）
//   · script_id = '434ac3d1c485c21999283f07f207746d'（原版 j0.d 强制写入）
//   · @match http/https、@run-at document-end、
//     @grant GM_xmlhttpRequest/GM_getResourceText/GM_getValue/GM_setValue/
//            GM_registerMenuCommand/GM_unregisterMenuCommand
//   · @resource translatorI18n = data: JSON（按应用语言注入 zh/en，原版 x3.b 以系统语言生成）
// 脚本注册「Translate to <lang>」/「Restore original」/「Open settings」GM 菜单命令，
// 原版菜单「翻译」（q4.W9）即 evaluateJavascript(c6.x1.d(secret)) 点按该菜单命令；
// 翻译设置（翻译源/目标语言/双语/仅译文/自动翻译该站/连通性测试）为脚本页内面板，
// 与原版一致（无原生设置页）。
export const TRANSLATE_SCRIPT_MD5: string = '434ac3d1c485c21999283f07f207746d';
const TRANSLATE_REC_ID: number = -101;
// 原版 x1.g() meta 内嵌 zh-CN i18n（data: URL base64 段），替换时按前缀定位
const I18N_RESOURCE_PREFIX: string = 'data:application/json;charset=utf-8;base64,';
const I18N_RESOURCE_RE: RegExp = /(\/\/\s*@resource\s+translatorI18n\s+data:application\/json;charset=utf-8;base64,)[A-Za-z0-9+/=]+/;
// 原版 x8/x3.a 的 zh-CN 载荷（即 meta 内嵌值）；en 对齐 7.5.0 英文字符串
const I18N_ZH: string = '{"panelTitle":"翻译网页","targetLanguage":"目标语言","provider":"翻译源",' +
    '"autoTranslateSite":"自动翻译该网站","translate":"翻译","cancel":"取消","restoreOriginal":"恢复原文",' +
    '"translationStartFailed":"无法开始翻译，请重试。","translationFailed":"翻译失败，请稍后重试。",' +
    '"translationPaused":"连续 5 次 HTTP 请求失败，翻译已暂停。任务已保留，点击“翻译”继续。",' +
    '"openTranslationSettings":"打开翻译设置","settingsDragHint":"翻译设置",' +
    '"providerTestIdle":"测试翻译源连通性","providerTestTesting":"正在测试翻译源连通性",' +
    '"providerTestSuccess":"翻译源可用，点击重新测试","providerTestError":"翻译源不可用，点击重新测试",' +
    '"translationLoading":"正在翻译当前内容","translationComplete":"当前内容翻译完成",' +
    '"displayMode":"显示模式","translationOnly":"仅译文","bilingual":"双语"}';
const I18N_EN: string = '{"panelTitle":"Translate web page","targetLanguage":"Target language",' +
    '"provider":"Translation provider","autoTranslateSite":"Automatically translate this site",' +
    '"translate":"Translate","cancel":"Cancel","restoreOriginal":"Restore original",' +
    '"translationStartFailed":"Unable to start translation. Please try again.",' +
    '"translationFailed":"Translation failed. Please try again later.",' +
    '"translationPaused":"Translation paused after 5 consecutive HTTP request failures. ' +
    'Tasks retained; click \\"Translate\\" to continue.",' +
    '"openTranslationSettings":"Open translation settings","settingsDragHint":"Translation settings",' +
    '"providerTestIdle":"Test translation provider connectivity",' +
    '"providerTestTesting":"Testing translation provider connectivity",' +
    '"providerTestSuccess":"Translation provider is available; click to test again",' +
    '"providerTestError":"Translation provider is unavailable; click to test again",' +
    '"translationLoading":"Translating current content","translationComplete":"Current content translated",' +
    '"displayMode":"Display mode","translationOnly":"Translation only","bilingual":"Bilingual"}';
// 按系统语言生成 i18n data: URL（原版以应用语言 M0() 判定；本工程跟随系统）
function translateI18nDataUrl(): string | null {
    let zh = true;
    try {
        zh = i18n.System.getSystemLanguage().startsWith('zh');
    }
    catch (error) {
        zh = true;
    }
    try {
        const b64 = new util.Base64Helper().encodeToStringSync(new util.TextEncoder().encodeInto(zh ? I18N_ZH : I18N_EN));
        return I18N_RESOURCE_PREFIX + b64;
    }
    catch (error) {
        return null;
    }
}
// 原版 x8/j0.d：缺失即安装，安装一次后不再覆盖（保留脚本内 GM 值与用户语言版本）
export function ensureBuiltinTranslateScript(context: common.Context, settings: AppSettings): void {
    const scripts = settings.userScripts;
    for (let i = 0; i < scripts.length; i++) {
        if (scripts[i].id === TRANSLATE_REC_ID) {
            return;
        }
    }
    let code = '';
    try {
        const raw = context.resourceManager.getRawFileContentSync('translate_web.js');
        const decoder = util.TextDecoder.create('utf-8');
        code = decoder.decodeToString(raw);
    }
    catch (error) {
        console.error('read builtin translate script failed');
        return;
    }
    const resourceUrl = translateI18nDataUrl();
    if (resourceUrl === null) {
        return;
    }
    code = code.replace(I18N_RESOURCE_RE, '$1' + resourceUrl);
    const parsed = parseUserScriptMeta(code, '');
    if (parsed === null) {
        return;
    }
    parsed.id = TRANSLATE_REC_ID;
    parsed.enabled = true;
    parsed.scriptId = TRANSLATE_SCRIPT_MD5;
    settings.saveScript(parsed);
}
// 原版 c6/x1.d(secret)：点按内置脚本注册的 GM 菜单命令——
// 优先「Translate to <lang>」（触发整页翻译），否则「Open settings」；返回 "true"/"false"
export function translateEngineTriggerJs(secret: string): string {
    return '(function(){try{var r=window["' + secret + '"],m=r&&r.gm_menus,' +
        'items=m&&m["' + TRANSLATE_SCRIPT_MD5 + '"];if(!items)return "false";' +
        'var sel=null;for(var n in items){if(!Object.prototype.hasOwnProperty.call(items,n)||' +
        'typeof items[n]!=="function")continue;if(n.indexOf("Translate to ")===0){sel=n;break;}' +
        'if(n==="Open settings")sel=n;}if(sel===null)return "false";items[sel]();return "true";}' +
        'catch(e){return "false"}})();';
}
