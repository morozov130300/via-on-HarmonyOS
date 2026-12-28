import { BuilderNode, UIContext } from '@kit.ArkUI'
import { webview } from '@kit.ArkWeb'

@Builder
function blankRenderer(controller: webview.WebviewController) {
  Web({ src: 'about:blank', controller: controller })
    .width(1)
    .height(1)
}

// 只在外壳完成首帧且标签尚未构建时预启动共享渲染进程。
class StartupRenderer {
  private timer: number = -1
  private node?: BuilderNode<[webview.WebviewController]>

  schedule(context: UIContext): void {
    this.cancelPending()
    this.timer = setTimeout(() => {
      this.timer = -1
      this.start(context)
    }, 0)
  }

  cancelPending(): void {
    if (this.timer !== -1) {
      clearTimeout(this.timer)
      this.timer = -1
    }
  }

  private start(context: UIContext): void {
    if (this.node) {
      return
    }
    try {
      if (webview.WebviewController.getRenderProcessMode() === webview.RenderProcessMode.SINGLE) {
        this.node = new BuilderNode<[webview.WebviewController]>(context)
        this.node.build(wrapBuilder(blankRenderer), new webview.WebviewController())
      }
    } catch (error) {
      this.release()
      console.error('startup renderer unavailable')
    }
  }

  isWarming(): boolean {
    return this.node !== undefined
  }

  release(): void {
    this.cancelPending()
    const node = this.node
    this.node = undefined
    node?.dispose()
  }
}

export const startupRenderer = new StartupRenderer()
