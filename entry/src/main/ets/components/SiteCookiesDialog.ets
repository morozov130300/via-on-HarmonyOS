import { ComponentContent, UIContext } from '@kit.ArkUI'
import { pasteboard } from '@kit.BasicServicesKit'
import { cookieSiteHost, deleteSiteCookies, readSiteCookies } from '../common/WebCookie'
import { dialogActions, ViaStandardDialog, ViaStandardDialogAction } from './ViaStandardDialog'
import { showViaToast } from './ViaToast'

interface SiteCookieContent {
  host: string
  text: string
  actions: ViaStandardDialogAction[]
  deletion: ViaStandardDialogAction | null
}

@Builder
function siteCookieContent(data: SiteCookieContent): void {
  ViaStandardDialog({
    title: $r('app.string.site_cookies_title', data.host),
    actions: data.actions,
    leadingAction: data.deletion
  }) {
    Scroll() {
      Text(data.text || $r('app.string.site_cookies_empty'))
        .fontSize(14)
        .fontColor($r('app.color.dialog_text'))
        .copyOption(CopyOptions.LocalDevice)
        .textSelectable(TextSelectableMode.SELECTABLE_FOCUSABLE)
        .wordBreak(WordBreak.BREAK_ALL)
        .width('100%')
        .padding({ left: 16, right: 16, top: 8, bottom: 8 })
    }
    .constraintSize({ minHeight: 76, maxHeight: '45%' })
    .align(Alignment.TopStart)
  }
}

// 固定打开弹窗时的页面、存储区和正文，避免标签变化后复制或删除另一站点的数据。
export function showSiteCookies(ui: UIContext, pageUrl: string, incognito: boolean): void {
  const host = cookieSiteHost(pageUrl)
  const context = ui.getHostContext()
  if (!host || !context) {
    return
  }
  const failed = (): void => showViaToast(ui, $r('app.string.operation_failed'))
  const prompt = ui.getPromptAction()
  let text: string
  try {
    text = readSiteCookies(pageUrl, incognito)
  } catch {
    failed()
    return
  }
  let closing = false
  const close = (): boolean => {
    if (closing) {
      return false
    }
    closing = true
    prompt.closeCustomDialog(content).catch((): void => {
      closing = false
    })
    return true
  }
  const copy = async (): Promise<void> => {
    if (!close()) {
      return
    }
    try {
      const data = pasteboard.createData(pasteboard.MIMETYPE_TEXT_PLAIN, text)
      await pasteboard.getSystemPasteboard().setData(data)
      showViaToast(ui, $r('app.string.copied'), $r('app.media.uia_tab_menu_duplicate'))
    } catch {
      failed()
    }
  }
  const remove = async (): Promise<void> => {
    if (!close()) {
      return
    }
    try {
      if (await deleteSiteCookies(pageUrl, incognito, context.resourceManager)) {
        showViaToast(ui, $r('app.string.site_cookies_deleted', host), $r('app.media.uia_skin_ic_delete'))
      } else {
        failed()
      }
    } catch {
      failed()
    }
  }
  const model: SiteCookieContent = {
    host: host,
    text: text,
    actions: text ? dialogActions(close, copy, $r('app.string.copy')) :
      [new ViaStandardDialogAction($r('app.string.confirm'), close)],
    deletion: text ? new ViaStandardDialogAction($r('app.string.delete'), remove) : null
  }
  const content = new ComponentContent<SiteCookieContent>(ui, wrapBuilder<[SiteCookieContent]>(siteCookieContent), model)
  prompt.openCustomDialog(content, {
    isModal: true,
    autoCancel: true,
    alignment: DialogAlignment.Center,
    maskColor: 'rgba(0,0,0,0.4)',
    onDidDisappear: (): void => content.dispose()
  }).catch((): void => {
    content.dispose()
    failed()
  })
}
