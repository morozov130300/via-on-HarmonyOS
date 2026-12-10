// 凭据安全存储：Asset Store Kit（系统级加密沙箱，等价原版 KeyStore 加密后端 u9.f）。
// 仅存 WebDAV 密码等敏感凭据；asset 数据不随应用备份导出（跨机行为与原版 KeyStore 一致）。
import { asset } from '@kit.AssetStoreKit'
import { BusinessError } from '@kit.BasicServicesKit'
import { util } from '@kit.ArkTS'

export class SecureStore {
  static readonly ALIAS_WEBDAV_PWD: string = 'webdavPwd'

  private static toArray(str: string): Uint8Array {
    return new util.TextEncoder().encodeInto(str)
  }

  // 写入：先移除旧值再新增（asset.add 不支持覆盖）
  static async put(alias: string, secret: string): Promise<void> {
    try {
      await SecureStore.remove(alias)
      if (secret === '') {
        return
      }
      const attr: asset.AssetMap = new Map<asset.Tag, asset.Value>()
      attr.set(asset.Tag.SECRET, SecureStore.toArray(secret))
      attr.set(asset.Tag.ALIAS, SecureStore.toArray(alias))
      attr.set(asset.Tag.ACCESSIBILITY, asset.Accessibility.DEVICE_FIRST_UNLOCKED)
      await asset.add(attr)
    } catch (error) {
      const e = error as BusinessError
      console.error(`secure put failed: ${e.code} ${e.message}`)
    }
  }

  // 读取：不存在返回空串
  static async get(alias: string): Promise<string> {
    try {
      const query: asset.AssetMap = new Map<asset.Tag, asset.Value>()
      query.set(asset.Tag.ALIAS, SecureStore.toArray(alias))
      query.set(asset.Tag.RETURN_TYPE, asset.ReturnType.ALL)
      const result: Array<asset.AssetMap> = await asset.query(query)
      if (result.length === 0) {
        return ''
      }
      const secret = result[0].get(asset.Tag.SECRET)
      if (secret instanceof Uint8Array) {
        return new util.TextDecoder('utf-8').decodeWithStream(secret)
      }
      return ''
    } catch (error) {
      const e = error as BusinessError
      if (e.code !== 24000002) {
        console.error(`secure get failed: ${e.code} ${e.message}`)
      }
      return ''
    }
  }

  static async remove(alias: string): Promise<void> {
    try {
      const query: asset.AssetMap = new Map<asset.Tag, asset.Value>()
      query.set(asset.Tag.ALIAS, SecureStore.toArray(alias))
      await asset.remove(query)
    } catch (error) {
      const e = error as BusinessError
      if (e.code !== 24000002) {
        console.error(`secure remove failed: ${e.code} ${e.message}`)
      }
    }
  }
}
