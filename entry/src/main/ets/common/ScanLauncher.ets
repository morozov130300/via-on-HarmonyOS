import { canUseSystemScanner } from './ScanCapability'
import { scanBarcode } from '@kit.ScanKit'
import { common } from '@kit.AbilityKit'
import { BusinessError } from '@kit.BasicServicesKit'
import { buildSearchUrl, isUrlLike, normalizeUrl } from './SearchEngines'
import { normalizeBookmarkletUrl } from './DeepLink'

// 扫码统一入口：后端路由 + 结果归一化。
//
// 后端 A（系统 ScanKit）：设备具备 SystemCapability.Multimedia.Scan.ScanBarcode 时用
//   startScanForResult 拉起系统扫码界面——远距离码、小码自动放大是系统 CV 能力，自己实现不了。
// 后端 B（自建）：系统扫码不可用时回落到 OpenHarmonyQrScanner（Camera Kit 取流 + 内置纯 ArkTS 解码）。
//
// 结果归一化只此一份：旧实现里 Index / MenuSheet / HomePage 各写一遍分流，行为已漂移
// （有的判 localhost、有的不判），收敛到这里。

export enum ScanOutcome {
  // 系统扫码拿到内容
  RESULT = 0,
  // 用户主动取消，什么都不做
  CANCELLED = 1,
  // 本机没有系统扫码能力或服务异常，调用方应切自建扫码器
  UNAVAILABLE = 2,
  // 扫到了但内容为空
  EMPTY = 3
}

export interface ScanAttempt {
  outcome: ScanOutcome
  text: string
}

// 扫码文本 → 可导航目标：网址直开，其余走当前搜索引擎。空串表示无有效内容。
export function resolveScanTarget(scanned: string, engineKey: string, engineTemplate: string): string {
  const value = scanned.trim()
  if (value === '') {
    return ''
  }
  if (isUrlLike(value) || value.toLowerCase().startsWith('localhost')) {
    return normalizeUrl(value)
  }
  return buildSearchUrl(engineKey, engineTemplate, value)
}

// 书签和主页收藏允许脚本地址，在普通网址或搜索词判定前保留完整脚本。
export function resolveBookmarkTarget(url: string, engineKey: string, engineTemplate: string): string {
  const value = url.trim()
  return normalizeBookmarkletUrl(value) ?? resolveScanTarget(value, engineKey, engineTemplate)
}

// 拉起系统扫码界面并给出三态结果，由调用方决定是否回落自建扫码器。
export async function scanWithSystem(context: common.UIAbilityContext): Promise<ScanAttempt> {
  if (!canUseSystemScanner()) {
    return { outcome: ScanOutcome.UNAVAILABLE, text: '' }
  }
  try {
    const data = await scanBarcode.startScanForResult(context)
    const value = data.originalValue.trim()
    return { outcome: value === '' ? ScanOutcome.EMPTY : ScanOutcome.RESULT, text: value }
  } catch (error) {
    const businessError = error as BusinessError
    // 1000500002 = 用户取消扫码界面，不是失败，绝不回落（否则取消后又弹出自己的取景框）
    if (businessError.code === 1000500002) {
      return { outcome: ScanOutcome.CANCELLED, text: '' }
    }
    console.error(`system scan failed: ${businessError.code}`)
    return { outcome: ScanOutcome.UNAVAILABLE, text: '' }
  }
}
