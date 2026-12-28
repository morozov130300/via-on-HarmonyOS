import { common, Want } from '@kit.AbilityKit'
import { pasteboard } from '@kit.BasicServicesKit'
import { showViaToastOptions } from '../components/ViaToast'
import { uniformTypeDescriptor as utd } from '@kit.ArkData'
import lazy { systemShare } from '@kit.ShareKit'

function showShare(controller: systemShare.ShareController, context: common.UIAbilityContext): Promise<void> {
  return controller.show(context, {
    selectionMode: systemShare.SelectionMode.SINGLE,
    previewMode: systemShare.SharePreviewMode.DETAIL
  })
}

export function shareTextUrl(url: string, ui: UIContext, errorMessage: string): void {
  const context = ui.getHostContext()
  if (context === undefined) {
    return
  }
  const data = new systemShare.SharedData({
    utd: utd.UniformDataType.PLAIN_TEXT,
    content: url
  })
  showShare(new systemShare.ShareController(data), context as common.UIAbilityContext).catch(() => {
    console.error(errorMessage)
  })
}

export function shareHyperlink(getUI: () => UIContext, url: string, title: string,
  description: string = url): Promise<void> {
  const data = new systemShare.SharedData({
    utd: utd.UniformDataType.HYPERLINK,
    content: url,
    title: title,
    description: description
  })
  const controller = new systemShare.ShareController(data)
  return showShare(controller, getUI().getHostContext() as common.UIAbilityContext)
}

export function shareLink(getUI: () => UIContext, link: string, errorMessage: string = 'share link failed'): void {
  shareHyperlink(getUI, link, link).catch(() => {
    console.error(errorMessage)
  })
}

export function copyLink(ui: UIContext, link: string): void {
  const data = pasteboard.createData(pasteboard.MIMETYPE_TEXT_PLAIN, link)
  pasteboard.getSystemPasteboard().setData(data).then((): void => {
    showViaToastOptions(ui, { message: $r('app.string.link_copied') })
  }).catch((): void => {
    console.error('copy link failed')
  })
}

export async function launchLink(ui: UIContext, target: string | Want, onOpened?: () => void): Promise<void> {
  const want: Want = typeof target === 'string' ?
    { action: 'ohos.want.action.viewData', uri: target, type: 'text/html' } : target
  try {
    await (ui.getHostContext() as common.UIAbilityContext).startAbility(want)
    onOpened?.()
  } catch {
    showViaToastOptions(ui, { message: $r('app.string.open_with_failed') })
  }
}
