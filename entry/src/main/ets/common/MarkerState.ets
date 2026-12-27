type MarkerCommandHandler = (op: string, value: Object) => string

class MarkerDocument {
  session: string = ''
  issue: MarkerCommandHandler

  constructor(handler: MarkerCommandHandler) {
    this.issue = handler
  }
}

// 标签内各文档独立接收选择事件，面板只操作最近选中元素所属的文档。
@ObservedV2
export class MarkerState {
  @Trace visible: boolean = false
  @Trace paused: boolean = false
  @Trace preview: boolean = false
  @Trace selector: string = ''

  private documents: Map<string, MarkerDocument> = new Map<string, MarkerDocument>()
  private selected: MarkerDocument | undefined = undefined

  bind(id: string, handler: MarkerCommandHandler): void {
    if (this.documents.has(id)) {
      return
    }
    const doc = new MarkerDocument(handler)
    this.documents.set(id, doc)
    if (this.visible) {
      this.enable(doc)
    }
  }

  private enable(doc: MarkerDocument): void {
    // 以本次启动命令的请求号识别会话，丢弃关闭再开启前的迟到回包。
    doc.session = doc.issue('mark', true)
    if (this.paused) {
      doc.issue('pauseMark', true)
    }
  }

  start(): void {
    if (this.visible) {
      return
    }
    this.visible = true
    this.documents.forEach((doc: MarkerDocument): void => this.enable(doc))
  }

  updateSelector(id: string, session: string, selector: string): void {
    const doc = this.documents.get(id)
    if (!this.visible || !doc || !session || doc.session !== session || !selector) {
      return
    }
    if (this.selected !== doc) {
      this.clearSelection()
      this.selected = doc
    }
    this.selector = selector
  }

  setPaused(value: boolean): void {
    this.paused = value
    this.documents.forEach((doc: MarkerDocument): void => {
      doc.issue('pauseMark', value)
    })
  }

  setPreview(value: boolean): void {
    if (this.selected) {
      this.preview = value
      this.selected.issue('preview', value)
    }
  }

  parent(): void {
    this.selected?.issue('parent', true)
  }

  child(): void {
    this.selected?.issue('child', true)
  }

  hide(): void {
    this.selected?.issue('hide', true)
  }

  clearSelection(): void {
    this.selected?.issue('clear', true)
    this.resetSelection()
  }

  private resetSelection(): void {
    this.selected = undefined
    this.selector = ''
    this.preview = false
  }

  stop(): void {
    if (!this.visible) {
      return
    }
    this.visible = false
    this.paused = false
    this.resetSelection()
    this.documents.forEach((doc: MarkerDocument): void => {
      doc.session = ''
      doc.issue('mark', false)
    })
  }

  unload(id: string): void {
    if (this.selected && this.documents.get(id) === this.selected) {
      this.resetSelection()
    }
    this.documents.delete(id)
  }

  resetForDocument(): void {
    this.documents.clear()
    this.stop()
  }
}
