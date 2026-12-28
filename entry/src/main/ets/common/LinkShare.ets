import { common } from '@kit.AbilityKit'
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
