import { UIContext } from '@kit.ArkUI'
import { clearBrowsingData, ClearDataFlag } from '../common/BrowsingData'
import { AppSettings } from '../common/Settings'
import { dialogSelectionItems, ViaStandardDialogItem } from './ViaStandardDialog'
import { showViaToast } from './ViaToast'

const CLEAR_DATA_LABELS: ResourceStr[] = [
  $r('app.string.clear_web_cache'), $r('app.string.clear_form_data'), $r('app.string.history'),
  $r('app.string.clear_web_storage'), $r('app.string.clear_cookies'), $r('app.string.clear_app_cache')
]
const CLEAR_DATA_BITS: ClearDataFlag[] = [
  ClearDataFlag.Cache, ClearDataFlag.Form, ClearDataFlag.History,
  ClearDataFlag.Storage, ClearDataFlag.Cookies, ClearDataFlag.AppCache
]

export function clearDataChecks(mask: number): boolean[] {
  return CLEAR_DATA_BITS.map((bit: number): boolean => (mask & bit) !== 0)
}

// 旧设置及备份按存储值读取。重新确认时只写可见选项，避免清空勾选后仍触发隐藏项。
function clearDataMask(checks: boolean[]): number {
  let mask = 0
  for (let i = 0; i < CLEAR_DATA_BITS.length; i++) {
    if (checks[i]) {
      mask |= CLEAR_DATA_BITS[i]
    }
  }
  return mask
}

export async function confirmClearData(ui: UIContext, checks: boolean[], onExit: boolean): Promise<void> {
  const settings = AppSettings.getInstance()
  const mask = clearDataMask(checks)
  if (onExit) {
    settings.setClearOnExit(mask)
  } else {
    settings.setClearData2(mask)
    if (mask === 0) {
      return
    }
    const context = ui.getHostContext()
    if ((mask & ClearDataFlag.History) !== 0) {
      settings.clearSearchHistory()
    }
    if (!context || !await clearBrowsingData(context, mask, false)) {
      showViaToast(ui, $r('app.string.operation_failed'))
      return
    }
  }
  if ((mask & ClearDataFlag.Form) !== 0) {
    showViaToast(ui, $r('app.string.clear_form_unavailable'))
  } else if (!onExit) {
    showViaToast(ui, $r('app.string.orig_f4'))
  }
}

export function clearDataItems(checks: boolean[]): ViaStandardDialogItem[] {
  return dialogSelectionItems(CLEAR_DATA_LABELS, checks, (index: number): void => {
    checks[index] = !checks[index]
  })
}
