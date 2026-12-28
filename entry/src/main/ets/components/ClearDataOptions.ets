import { dialogSelectionItems, ViaStandardDialogItem } from './ViaStandardDialog'

// 顺序同时用于多选列表和清除操作。
const CLEAR_DATA_LABELS: string[] = ['缓存', '历史', '关闭的标签页', '网页存储', 'Cookies (登录状态)', '应用缓存']
const CLEAR_DATA_BITS: number[] = [1, 4, 64, 8, 16, 32]

export function clearDataChecks(mask: number): boolean[] {
  return CLEAR_DATA_BITS.map((bit: number): boolean => (mask & bit) !== 0)
}

export function clearDataMask(previous: number, checks: boolean[]): number {
  // 保留隐藏的表单数据位，确保备份兼容。
  let mask = previous & 2
  for (let i = 0; i < CLEAR_DATA_BITS.length; i++) {
    if (checks[i]) {
      mask |= CLEAR_DATA_BITS[i]
    }
  }
  return mask
}

export function clearDataItems(checks: boolean[]): ViaStandardDialogItem[] {
  return dialogSelectionItems(CLEAR_DATA_LABELS, checks, (index: number): void => {
    checks[index] = !checks[index]
  })
}
