import { webview } from '@kit.ArkWeb'

export function freshWebCookie(url: string): string {
  try {
    return webview.WebCookieManager.fetchCookieSync(url)
  } catch (error) {
    return ''
  }
}
