import bundleManager from "@ohos:bundle.bundleManager";
import type common from "@ohos:app.ability.common";
import type OpenLinkOptions from "@ohos:app.ability.OpenLinkOptions";
import type Want from "@ohos:app.ability.Want";
import call from "@ohos:telephony.call";
import type { BusinessError } from "@ohos:base";
import type { UIContext } from "@ohos:arkui.UIContext";
import type { AppSettings } from '../common/Settings';
import { SITE_MODE_DEFAULT } from "@normalized:N&&&entry/src/main/ets/common/Types&";
import { hostOf } from "@normalized:N&&&entry/src/main/ets/common/SearchEngines&";
import { AppLaunchKind } from "@normalized:N&&&entry/src/main/ets/common/DeepLink&";
import type { AppLaunchTarget } from "@normalized:N&&&entry/src/main/ets/common/DeepLink&";
import { showViaConfirm } from "@normalized:N&&&entry/src/main/ets/components/ViaConfirmDialog&";
import Logger from "@normalized:N&&&entry/src/main/ets/common/Logger&";
// 原版 na.P0（c8/na.java:1181-1184）：分站点 ba/b.h()（bit256/512 显式覆盖，站点未启用 s()==false
// 或覆盖为 0 时走全局）→ 全局 w9/p.f()。档位语义 1 允许（直接拉起）/ 2 已禁止（静默吞掉）/ 3 优先询问。
function resolveOpenAppMode(settings: AppSettings, pageUrl: string): number {
    const pageHost: string = hostOf(pageUrl);
    if (pageHost !== '') {
        const site = settings.getSiteSetting(pageHost);
        if (site !== null && site.enabled && site.openAppMode !== SITE_MODE_DEFAULT) {
            return site.openAppMode;
        }
    }
    return settings.openAppState;
}
// 解析结果：canOpen=false → 原版 f1.a==null 分支（静默吞掉）；label='' → 通用文案（o0）；
// label=应用名 → 完全对齐原版「允许网站打开 %s 吗？」（c_）。
class ResolveResult {
    canOpen: boolean = false;
    label: string = '';
}
// 原版 z8.f1.a（7.5.0 x8/e1.java:23-30）+ t8 6986：intent.resolveActivityInfo(pm, 128) 按
// AndroidManifest intent-filter 隐式匹配 → pm.getApplicationLabel(applicationInfo) 取**应用名**
// （不是 Ability 名！应用市场处理 store:// 的 Ability 叫「我的应用」，应用名才是「应用市场」）；
// 解析不到 → t8 return 2 静默吞掉；解析到系统选择器（包名 android）→ 空名 → 通用文案。
// 鸿蒙等价链（API 20+）：bundleManager.getAbilityInfo(uri, flags) 按 uri 隐式匹配
// （权限 GET_ABILITY_INFO，system_grant），applicationInfo.label 自 API 20 起官方注释
// 「the application name visible to users」——与原版 getApplicationLabel 同源。
// 多个匹配时 openLink 会拉起系统选择框，等价原版解析到 android resolver → 通用文案。
// 201（GET_ABILITY_INFO 异常）→ null → canOpenLink 兜底。
async function resolveTarget(launch: AppLaunchTarget): Promise<ResolveResult | null> {
    if (launch.kind === AppLaunchKind.BUNDLE) {
        try {
            bundleManager.getBundleInfoSync(launch.bundleName, bundleManager.BundleFlag.GET_BUNDLE_INFO_DEFAULT);
            // BUNDLE 拿不到应用名（getApplicationLabel 要 GET_BUNDLE_INFO_PRIVILEGED），放行 + 通用文案
            const result: ResolveResult = new ResolveResult();
            result.canOpen = true;
            return result;
        }
        catch (error) {
            const code: number = (error as BusinessError).code;
            // 17700001 未安装 → 原版 f1.a==null → 吞；201 无权限 → 判定不了，放行照常尝试
            const result: ResolveResult = new ResolveResult();
            result.canOpen = code !== 17700001;
            return result;
        }
    }
    try {
        const abilities = await bundleManager.getAbilityInfo(launch.link, bundleManager.AbilityFlag.GET_ABILITY_INFO_WITH_APPLICATION);
        const result: ResolveResult = new ResolveResult();
        if (abilities.length === 0) {
            return result;
        }
        result.canOpen = true;
        if (abilities.length === 1) {
            // 应用名必须取**应用级** label（原版 getApplicationLabel(applicationInfo) 语义）。
            // getAbilityInfo 回带的 applicationInfo.label 真机上可能落到 Ability 级名（实测
            // store:// 弹「我的应用」= 应用市场内部承接页 Ability 名），故再用 GET_BUNDLE_INFO
            // 权限（module.json5 已声明）按包名拉应用信息，取应用级 label；查不到才用兜底。
            const bundle = abilities[0].bundleName;
            let appName: string = '';
            try {
                const info = await bundleManager.getBundleInfo(bundle, bundleManager.BundleFlag.GET_BUNDLE_INFO_WITH_APPLICATION);
                appName = info.appInfo.label;
            }
            catch (error) {
                console.error(`getBundleInfo label failed: ${(error as BusinessError).code}`);
            }
            if (appName === '') {
                appName = abilities[0].applicationInfo.label;
            }
            result.label = appName;
            Logger.info('AppLaunch', `resolve uri=${launch.link} bundle=${bundle} label=${appName} ` +
                `abilityLabel=${abilities[0].label}`);
        }
        return result;
    }
    catch (error) {
        const code: number = (error as BusinessError).code;
        // 17700003 无匹配 → 原版 f1.a==null → 吞；其余（201 无权限）→ 判定不了
        if (code === 17700003) {
            return new ResolveResult();
        }
        return null;
    }
}
// GET_ABILITY_INFO 拿不到时的兜底：canOpenLink 只对 module.json5 querySchemes 已声明的
// scheme 给出布尔值；false（已声明但设备上无应用可打开）→ 与原版一致静默吞掉；
// 未声明的 scheme 抛 17700056 → 判定不了，放行照常尝试（保持未收录 scheme 可拉起）。
function canResolveLaunch(launch: AppLaunchTarget): boolean {
    if (launch.kind !== AppLaunchKind.GENERIC) {
        return true;
    }
    try {
        return bundleManager.canOpenLink(launch.link);
    }
    catch (error) {
        return true;
    }
}
// 原版 g6.n.q(I(), x7.u.xg)：拉起失败 toast「操作失败」（x7.u.xg → 资源 zl）
function launchFailToast(uiContext: UIContext): void {
    uiContext.getPromptAction().showToast({ message: { "id": 16777714, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, duration: 1500 });
}
// 原版 k6.P2(intentC)（startActivity）→ 鸿蒙各拉起 API。
// tel/sms/mailto 按 ArkWeb 官方 FAQ（faqs-arkweb-144）的拉起方式；
// 自定义 scheme 先 openLink（官方 Deep Linking 文档 Web 组件示例），失败再用隐式 Want 兜底
// ——目标应用只声明 uris 未声明 entity.system.browsable 时 openLink 匹配不到。
function doLaunch(uiContext: UIContext, launch: AppLaunchTarget): void {
    const context = uiContext.getHostContext() as common.UIAbilityContext;
    try {
        if (launch.kind === AppLaunchKind.DIAL) {
            // call.makeCall：跳转拨号界面并显示待拨号码（原版 ACTION_VIEW tel:）
            call.makeCall(launch.phone, (err: BusinessError): void => {
                if (err) {
                    launchFailToast(uiContext);
                }
            });
            return;
        }
        if (launch.kind === AppLaunchKind.SMS) {
            const want: Want = {
                bundleName: 'com.ohos.mms',
                action: 'ohos.want.action.viewData',
                uri: launch.link
            };
            context.startAbility(want).catch((): void => launchFailToast(uiContext));
            return;
        }
        if (launch.kind === AppLaunchKind.MAIL) {
            const want: Want = {
                action: 'ohos.want.action.sendToData',
                uri: launch.link
            };
            context.startAbility(want).catch((): void => launchFailToast(uiContext));
            return;
        }
        if (launch.kind === AppLaunchKind.BUNDLE) {
            // 原版按 package 约束 resolveActivity：解析不到（未安装）静默吞掉（f1.a == null 分支）。
            // getBundleInfoSync 抛 17700001 = 未安装 → 吞；201（GET_BUNDLE_INFO 拿不到）→ 判定不了，
            // 照常尝试 startAbility（由系统匹配结果决定成败）。
            try {
                bundleManager.getBundleInfoSync(launch.bundleName, bundleManager.BundleFlag.GET_BUNDLE_INFO_DEFAULT);
            }
            catch (error) {
                const code: number = (error as BusinessError).code;
                if (code === 17700001) {
                    return;
                }
            }
            const want: Want = {
                bundleName: launch.bundleName
            };
            context.startAbility(want).catch((): void => launchFailToast(uiContext));
            return;
        }
        const options: OpenLinkOptions = { appLinkingOnly: false };
        context.openLink(launch.link, options).catch((): void => {
            context.startAbility({ uri: launch.link } as Want).catch((): void => launchFailToast(uiContext));
        });
    }
    catch (error) {
        launchFailToast(uiContext);
    }
}
// 原版 k6.V9 尾段（6132-6158）：档位 2 → 静默拦截；3 → 弹确认框（标题按是否解析到
// 目标应用名取 x7.u.Y0「允许网站打开 %s 吗？」/ x7.u.B8「该网站请求打开你的应用，
// 是否继续？」，单确定钮）后拉起；1 → 直接拉起，失败 toast「操作失败」。
export function dispatchAppLaunch(uiContext: UIContext, settings: AppSettings, launch: AppLaunchTarget, pageUrl: string): void {
    const mode: number = resolveOpenAppMode(settings, pageUrl);
    if (mode === 2) {
        return;
    }
    resolveTarget(launch).then((result: ResolveResult | null): void => {
        let label: string = '';
        if (result === null) {
            // GET_ABILITY_INFO 不可用（201 等）→ canOpenLink 兜底判定
            if (!canResolveLaunch(launch)) {
                return;
            }
        }
        else if (!result.canOpen) {
            // 无应用可打开 → 原版 f1.a==null 分支：静默吞掉
            return;
        }
        else {
            label = result.label;
        }
        if (mode === 3) {
            showViaConfirm(uiContext, {
                title: label !== '' ? { "id": 16777534, "type": 10003, params: [label], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777625, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                message: '',
                confirm: {
                    value: { "id": 16777337, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                    action: (): void => doLaunch(uiContext, launch)
                }
            });
            return;
        }
        doLaunch(uiContext, launch);
    });
}
