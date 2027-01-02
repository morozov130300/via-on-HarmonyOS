import { util } from '@kit.ArkTS'
import { image } from '@kit.ImageKit'
import { webview } from '@kit.ArkWeb'
import { CrxExtension } from './CrxExtension'
import { TabStore } from '../common/TabStore'
import { TabItem } from '../common/Types'
import { hostOf } from '../common/SearchEngines'
import { skipsUserScripts } from '../common/SiteRules'
import { AppSettings } from '../common/Settings'

export function crxWebPage(address: string): boolean {
  const host = hostOf(address)
  return /^https?:\/\//.test(address) && !!host && !skipsUserScripts(host) && !host.endsWith('.uia-crx.invalid')
}

// 站点菜单的用户操作只授权当时的顶层文档。弹窗关闭后后台仍可完成本次操作。
export class CrxPage {
  extension: CrxExtension
  controller: webview.WebviewController
  id: number
  url: string
  private version: number
  private capturing: boolean = false

  constructor(extension: CrxExtension, tab: TabItem) {
    this.extension = extension
    this.controller = tab.controller
    this.id = tab.id
    this.url = tab.url
    this.version = tab.readerDocumentVersion
  }

  valid(extension: CrxExtension): boolean {
    const tab = TabStore.getInstance().current()
    return extension === this.extension && extension.enabled && extension.activeTab && !!tab &&
      (!tab.incognito || extension.prefs.privateMode) && extension.permits(tab.url, tab.id) && !tab.isError && !tab.parked && !tab.isClosed() && tab.id === this.id &&
      tab.readerDocumentVersion === this.version && tab.url === this.url && tab.controller === this.controller
  }

  // 导航沿用浏览器现有标签栈，不接受内部命令、文件、无痕站点或其他扩展的页面。
  navigate(action: string, url: string, active: boolean): number {
    const store = TabStore.getInstance()
    if (!this.valid(this.extension) || store.sessionIncognito) {
      throw new Error('Page unavailable')
    }
    if (action === 'reload') {
      this.controller.refresh()
    } else if (action === 'back' || action === 'forward') {
      // 标签管理的前进、后退在历史边界会重开或关闭标签，扩展只允许在当前文档栈内移动。
      const history = this.controller.getBackForwardEntries()
      const index = history.currentIndex + (action === 'back' ? -1 : 1)
      if (index < 0 || index >= history.size) {
        throw new Error('No history entry')
      }
      const address = history.getItemAtIndex(index).historyUrl
      if (!crxWebPage(address) || AppSettings.getInstance().siteIncognitoEnabled(hostOf(address), false)) {
        throw new Error('History entry unavailable')
      }
      store.current().prepareBackNavigation?.(address)
      if (action === 'back') {
        this.controller.backward()
      } else {
        this.controller.forward()
      }
    } else if (action === 'duplicate') {
      store.duplicateTab(store.currentIndex)
      return store.current().id
    } else {
      if (typeof url !== 'string' || !crxWebPage(url) || /[\s\\]/.test(url) ||
        AppSettings.getInstance().siteIncognitoEnabled(hostOf(url), false)) {
        throw new Error('Invalid page URL')
      }
      if (action === 'create' && store.newTabAt(url, !active)) {
        return store.tabs[store.tabs.length - 1].id
      }
      if (action !== 'update') {
        throw new Error('Unsupported tab operation')
      }
      store.navigate(url)
    }
    return this.id
  }

  async capture(format: string, quality: number): Promise<string> {
    if (this.capturing || !this.valid(this.extension) || (format !== 'png' && format !== 'jpeg') ||
      !Number.isInteger(quality) || quality < 0 || quality > 100) {
      throw new Error('Invalid capture request')
    }
    this.capturing = true
    try {
      // 只取 Web 的可见渲染面，工具栏、弹窗和其他应用不会进入结果。
      const map = await image.createPixelMapFromSurfaceWithTransformation(this.controller.getSurfaceId(), true)
      try {
        const packer = image.createImagePacker()
        try {
          const mime = 'image/' + format
          const bytes = await packer.packToData(map, { format: mime, quality: quality })
          const encoded = await new util.Base64Helper().encodeToString(new Uint8Array(bytes))
          return 'data:' + mime + ';base64,' + encoded
        } finally {
          await packer.release()
        }
      } finally {
        await map.release()
      }
    } finally {
      this.capturing = false
    }
  }
}
