import { common } from '@kit.AbilityKit'
import { preferences } from '@kit.ArkData'
import { webview } from '@kit.ArkWeb'
import { ClosedTabsStore } from './ClosedTabsStore'
import { BrowserDb } from './Database'
import { clearAllCache } from './DiskCleaner'
import { pruneScriptCaches } from './GmRuntime'
import Logger from './Logger'
import { sslSession } from './SslWhitelist'

export enum ClearDataFlag {
  Cache = 1,
  Form = 2,
  History = 4,
  Storage = 8,
  Cookies = 16,
  AppCache = 32,
  LegacyClosedTabs = 64
}

// Cookie 清理不依赖偏好存储或历史数据库，各项失败时继续处理其余选项。
export async function clearBrowsingData(context: common.Context, mask: number, onExit: boolean): Promise<boolean> {
  let success = true
  if ((mask & ClearDataFlag.Cookies) !== 0) {
    // 登录状态包含 HTTP 认证缓存。单站删除不走此分支。
    try {
      webview.WebDataBase.deleteHttpAuthCredentials()
    } catch (error) {
      success = false
      Logger.error('BrowsingData', 'Failed to clear HTTP authentication', JSON.stringify(error))
    }
    try {
      await webview.WebCookieManager.clearAllCookies()
    } catch (error) {
      success = false
      Logger.error('BrowsingData', 'Failed to clear cookies', JSON.stringify(error))
    }
  }
  if ((mask & ClearDataFlag.Storage) !== 0) {
    try {
      webview.WebStorage.deleteAllData()
    } catch (error) {
      success = false
      Logger.error('BrowsingData', 'Failed to clear web storage', JSON.stringify(error))
    }
  }
  // ArkWeb 未提供单独清除表单记录的接口。表单位只用于保存选择，不改动其他数据。
  const clearHistory = (mask & ClearDataFlag.History) !== 0
  if (clearHistory) {
    try {
      const db = BrowserDb.getInstance()
      await db.init(context)
      await db.clearHistory()
    } catch (error) {
      success = false
      Logger.error('BrowsingData', 'Failed to clear history', JSON.stringify(error))
    }
  }
  // 历史包含已关闭的标签记录。旧版单独勾选的清理位仅在启动时生效。
  if (clearHistory || (onExit && (mask & ClearDataFlag.LegacyClosedTabs) !== 0)) {
    try {
      const closed = ClosedTabsStore.getInstance()
      await closed.init(context)
      if (!await closed.clear()) {
        success = false
      }
    } catch (error) {
      success = false
      Logger.error('BrowsingData', 'Failed to clear closed tabs', JSON.stringify(error))
    }
  }
  if (!onExit && (mask & (ClearDataFlag.Cache | ClearDataFlag.AppCache)) === 0) {
    return success
  }
  try {
    const store = await preferences.getPreferences(context, 'uia_settings')
    const now = Date.now()
    const last = store.getSync('lastcleantime', now)
    // 自动清理仅在启动时判断，手动清理网页缓存同时更新最近清理时间。
    if ((mask & ClearDataFlag.Cache) !== 0 || (onExit && typeof last === 'number' && now - last >= 432000000)) {
      sslSession.clear()
      try {
        webview.WebviewController.removeAllCache(true)
      } catch (error) {
        success = false
        Logger.error('BrowsingData', 'Failed to clear web cache', JSON.stringify(error))
      }
      clearAllCache(context)
      pruneScriptCaches(context)
      store.putSync('lastcleantime', now)
      await store.flush()
    } else if ((mask & ClearDataFlag.AppCache) !== 0) {
      clearAllCache(context)
    }
  } catch (error) {
    success = false
    Logger.error('BrowsingData', 'Failed to clear cache', JSON.stringify(error))
  }
  return success
}
