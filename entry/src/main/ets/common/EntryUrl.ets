import { Want } from '@kit.AbilityKit'

const EXTRA = 'android.support.customtabs.extra.'
const ACTION = 'android.support.customtabs.customaction.'
const SCHEME = 'androidx.browser.customtabs.extra.COLOR_SCHEME'

export interface CustomTabAction {
  label: string
  id: string | number
}

// Want 可传基本类型和对象。跨应用传送对象数组时也接受整组 JSON 文本。
function readExtra(raw: Object | undefined): Object | undefined {
  if (typeof raw !== 'string') {
    return raw
  }
  try {
    return JSON.parse(raw) as Object
  } catch {
    return undefined
  }
}

function readAction(raw: Object | undefined, labelKey: string): CustomTabAction | undefined {
  if (!raw || typeof raw !== 'object' || Array.isArray(raw)) {
    return undefined
  }
  const fields = raw as Record<string, Object>
  const label = fields[ACTION + labelKey]
  const id = fields[ACTION + 'ID']
  if (typeof label !== 'string' || !label.trim() ||
    !((typeof id === 'string' && id.trim() !== '') || (typeof id === 'number' && Number.isSafeInteger(id)))) {
    return undefined
  }
  return { label: label.trim(), id: id }
}

export class CustomTabOptions {
  readonly colorMode: ThemeColorMode
  readonly button?: CustomTabAction
  readonly menu: CustomTabAction[] = []
  private readonly bundle: string = ''
  private readonly ability: string = ''
  private readonly session?: string | number

  constructor(params: Record<string, Object>, ownBundle: string) {
    const scheme = params[SCHEME]
    this.colorMode = scheme === 2 ? ThemeColorMode.DARK : scheme === 1 ? ThemeColorMode.LIGHT : ThemeColorMode.SYSTEM
    // 回传目的地只取系统标注的来源，不接受操作条目自行指定的应用或组件。
    const bundle = params['ohos.aafwk.param.callerBundleName']
    const ability = params['ohos.aafwk.param.callerAbilityName']
    if (typeof bundle !== 'string' || !bundle || bundle === ownBundle || typeof ability !== 'string' || !ability) {
      return
    }
    this.bundle = bundle
    this.ability = ability
    const session = params[EXTRA + 'SESSION']
    if (typeof session === 'string' || typeof session === 'number') {
      this.session = session
    }
    this.button = readAction(readExtra(params[EXTRA + 'ACTION_BUTTON_BUNDLE']), 'DESCRIPTION')
    const menu = readExtra(params[EXTRA + 'MENU_ITEMS'])
    if (Array.isArray(menu)) {
      for (const item of menu as Object[]) {
        const action = readAction(item, 'MENU_ITEM_TITLE')
        if (action) {
          this.menu.push(action)
        }
      }
    }
  }

  reply(action: CustomTabAction, url: string): Want {
    const params: Record<string, Object> = {}
    params[ACTION + 'ID'] = action.id
    if (this.session !== undefined) {
      params[EXTRA + 'SESSION'] = this.session
    }
    return { bundleName: this.bundle, abilityName: this.ability, uri: url, parameters: params }
  }
}

export interface EntryUrl {
  url: string
  customTab?: CustomTabOptions
  sharedText?: boolean
  openAsText?: boolean
}

// 启动期间可能连续收到多个 Want。地址、操作和调用方作为同一项入队，页面就绪后按序取走。
export const pendingEntryUrls: EntryUrl[] = []
