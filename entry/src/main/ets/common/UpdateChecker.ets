import { bundleManager } from '@kit.AbilityKit'
import { common, Want } from '@kit.AbilityKit'

// 豁免：更新检查使用华为应用市场官方入口；不请求第三方版本 JSON。
// 应用市场详情页负责显示版本状态并提供更新入口。
export class UpdateChecker {
  // 拉起华为应用市场本应用详情页（ohos.want.action.appdetail +
  // store://appgallery.huawei.com/app/detail?id=<bundleName>，见 AppGallery Kit 文档）
  static async openAppGalleryDetail(context: common.UIAbilityContext): Promise<void> {
    const want: Want = {
      action: 'ohos.want.action.appdetail',
      uri: `store://appgallery.huawei.com/app/detail?id=${context.abilityInfo.bundleName}`
    }
    try {
      await context.startAbility(want)
    } catch (error) {
      console.error('open appgallery detail failed')
    }
  }

  static getLocalVersionCode(): number {
    try {
      const info = bundleManager.getBundleInfoForSelfSync(bundleManager.BundleFlag.GET_BUNDLE_INFO_DEFAULT)
      return info.versionCode
    } catch (error) {
      return 0
    }
  }
}
