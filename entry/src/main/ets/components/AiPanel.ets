import { ImmersiveLight } from '../common/ImmersiveLight'
import { EdgeStretch } from '../common/EdgeStretch'
import { formatDateStamp, formatTimeStamp, pad2, relativeTimeLabel } from '../common/DateFormat'
import { showViaToastOptions } from './ViaToast'
// AiPanel.ets —— AI 面板
import { showViaConfirm } from './ViaConfirmDialog'
//
// 结构：
// - 面板容器（两页：0=主题列表、1=聊天）
// - 页0：主题列表（多选、删除、设置入口、新建）
// - 页1：聊天（气泡、chips、输入区、溢出菜单、导出）
// - 消息预览覆盖层（Markdown/纯文本切换）
// - ViewModel（全部逻辑）
// - 主题行（图标+标题+时间+预览）
// - 用户/助手气泡
// - 提示词 chip；网页附件 chip
//
// 视觉规格：
// - 气泡圆角 18dp；用户气泡 accent、文字 14sp 白色；
//   助手气泡 #15808080、文字 14sp；ASSISTANT 标签 11sp 加粗大写 #8a000000
// - chip：圆角 18dp、描边 1dp #30808080、选中描边/文字 accent、文字 12sp、maxWidth 96dp
// - 输入容器：圆角 18dp、描边 2dp #30808080；输入 14sp、maxLines 5、hint「消息」
// - 发送按钮：圆形 accent + via_ai_send；busy：圆形 #d64146 + via_ic_stop
// - 主题行：via_ai_thread 图标、标题 14sp 加粗 #8a000000、时间 11sp、预览 12sp（单行省略）
// - 空态：「¯\_(ツ)_/¯」22sp；选中行背景 #30808080

import { pasteboard } from '@kit.BasicServicesKit'
import { fileIo as fs, picker } from '@kit.CoreFileKit'
import { util } from '@kit.ArkTS'
import { AppSettings } from '../common/Settings'
import { AiEngine, AiChatResult, ChatMsgIn, aiErrorText } from '../common/AiEngine'
import { CopilotStore, AiThread, AiMsg, AiBackend, AiAttachment, AiSuggestion,
  userMsg, assistantMsg, systemMsg, ROLE_SYSTEM, ROLE_USER,
  defaultSystemPrompt, webpageSystemPrompt } from '../common/CopilotStore'
import { UiaIcon } from './UiaIcon'
import { computeDialogWidthVp } from './UiaDialogCard'
import { AiMarkdownPreview } from './AiMarkdownPreview'

// ----- 展示模型 -----

@ObservedV2
class MsgDisplay {
  id: string = ''
  isUser: boolean = false
  @Trace text: string = ''
}

class ChipDisplay {
  id: string = ''
  label: string = ''
  selected: boolean = false
}

class ThreadDisplay {
  thread: AiThread = new AiThread()
  title: string = ''
  time: string = ''
  preview: string = ''
}

// 截断
function truncate(text: string | null, max: number): string {
  if (text === null) {
    return ''
  }
  return text.length > max ? text.substring(0, max) : text
}

// {{time}}：yyyy-MM-dd HH:mm:ss EEEE (ZZZZ)
function formatVarTime(): string {
  const d = new Date()
  const weekdays = ['星期日', '星期一', '星期二', '星期三', '星期四', '星期五', '星期六']
  const offset = -d.getTimezoneOffset()
  const sign = offset >= 0 ? '+' : '-'
  const oh = Math.floor(Math.abs(offset) / 60)
  const om = Math.abs(offset) % 60
  return `${formatDateStamp(d, '-')} ${formatTimeStamp(d, ':')} ` +
    `${weekdays[d.getDay()]} (${sign}${pad2(oh)}:${pad2(om)})`
}

@ComponentV2
export struct AiPanel {
  @Event onClose: () => void = () => {}
  @Event onOpenSettings: () => void = () => {}
  @Event onOpenWebLink: (url: string) => void = () => {}
  @Event registerBack: (handler: () => boolean) => void = () => {}
  // 入口参数（网页附件 + 已绑定线程）
  @Param initAttachment: AiAttachment | null = null
  @Param initThreadId: string = ''

  private store: CopilotStore = CopilotStore.getInstance()
  private settings: AppSettings = AppSettings.getInstance()
  private engine: AiEngine = new AiEngine()
  private scroller: Scroller = new Scroller()
  private readonly threadsStretch: EdgeStretch = new EdgeStretch(this.getUIContext())
  private readonly messagesStretch: EdgeStretch = new EdgeStretch(this.getUIContext(), { scroller: this.scroller })
  private readonly chipsStretch: EdgeStretch = new EdgeStretch(this.getUIContext(), { horizontal: true })

  // ----- UI 状态（LiveData 对应）-----
  @Local page: number = 0
  @Local swipeEnabled: boolean = true
  @Local busy: boolean = false
  @Local titleText: string = ''
  @Local input: string = ''
  @Local msgs: MsgDisplay[] = []
  @Local chips: ChipDisplay[] = []
  @Local threadRows: ThreadDisplay[] = []
  @Local multiSelect: boolean = false
  @Local selectedIds: string[] = []
  @Local previewVisible: boolean = false
  @Local previewText: string = ''
  @Local previewMarkdown: boolean = false
  @Local inputFocused: boolean = false
  @Local sendVisible: boolean = false
  @Local modelSheetVisible: boolean = false
  @Local attachment: AiAttachment | null = null
  @Local backend: AiBackend | null = null

  private ready: boolean = false
  private openingThread: boolean = false
  private stopRequested: boolean = false
  private pendingTurn: Promise<void> | null = null
  private gen: number = 0
  private thread: AiThread | null = null
  private sysPrompt: string = ''
  private ctx: ChatMsgIn[] = []
  private ctxIds: string[] = []
  private lastPersist: number = 0
  private chipSugs: AiSuggestion[] = []
  private selectedChipId: string = 'default'
  private inputController: TextInputController = new TextInputController()

  aboutToAppear(): void {
    this.registerBack((): boolean => this.panelBack())
    this.attachment = this.initAttachment
    if (this.initAttachment !== null || this.initThreadId !== '') {
      this.page = 1
    }
    this.initialize()
  }

  aboutToDisappear(): void {
    this.gen++
    this.engine.stop()
  }

  private async initialize(): Promise<void> {
    const generation = this.gen
    try {
      await this.store.init(this.context())
      this.backend = await this.store.backend(this.settings.aiBackend)
      if (this.gen !== generation) {
        return
      }
      this.ready = true
      this.refreshThreads()
      if (this.initThreadId !== '') {
        await this.openThread(this.initThreadId)
      } else {
        await this.refreshChips()
      }
    } catch (error) {
      if (this.gen === generation) {
        this.toast(this.str('operation_failed'))
      }
    }
  }

  // ----- 刷新主题列表 -----
  private async refreshThreads(): Promise<void> {
    const list = await this.store.threads()
    const rows: ThreadDisplay[] = []
    const justNow = this.str('ai_just_now')
    for (let i = 0; i < list.length; i++) {
      const t = list[i]
      const row = new ThreadDisplay()
      row.thread = t
      row.title = t.name === '' ? this.str('ai_no_title') : t.name
      row.time = relativeTimeLabel(t.updatedAt, Date.now(), justNow, true)
      row.preview = t.preview === '' ? this.str('ai_no_messages') : t.preview
      rows.push(row)
    }
    this.threadRows = rows
  }

  // ----- 构建 chips -----
  private async refreshChips(): Promise<void> {
    const threadId = this.thread?.id
    const attachment = this.attachment
    const noThread = threadId === undefined
    const hasAtt = noThread && attachment !== null
    const sugs = await this.store.suggestionsByType(noThread ? 1 : 2)
    if (threadId !== this.thread?.id || attachment !== this.attachment) {
      return
    }
    this.selectedChipId = 'default'
    const picked: AiSuggestion[] = []
    for (let i = 0; i < sugs.length; i++) {
      const s = sugs[i]
      const webVar = (s.flags & 1) === 1
      if (hasAtt === webVar) {
        continue
      }
      picked.push(s)
    }
    const chips: ChipDisplay[] = []
    const chipSugs: AiSuggestion[] = []
    if (picked.length > 0) {
      const def = new AiSuggestion()
      def.id = 'default'
      def.content = 'Casual chat'
      def.type = noThread ? 1 : 2
      chips.push(this.chipDisplay(def))
      chipSugs.push(def)
    }
    for (let i = 0; i < picked.length; i++) {
      chips.push(this.chipDisplay(picked[i]))
      chipSugs.push(picked[i])
    }
    this.chips = chips
    this.chipSugs = chipSugs
  }

  private chipDisplay(s: AiSuggestion): ChipDisplay {
    const c = new ChipDisplay()
    c.id = s.id
    c.label = s.id === 'default' ? this.str('ai_casual') : s.name
    c.selected = s.id === this.selectedChipId
    return c
  }

  // 当前选中提示词
  private selectedSug(): AiSuggestion | null {
    for (let i = 0; i < this.chipSugs.length; i++) {
      if (this.chipSugs[i].id === this.selectedChipId) {
        return this.chipSugs[i]
      }
    }
    return null
  }

  // 切换当前提示词。
  private selectChip(id: string): void {
    if (this.selectedChipId === id) {
      return
    }
    this.selectedChipId = id
    const next: ChipDisplay[] = []
    for (let i = 0; i < this.chips.length; i++) {
      next.push(this.chips[i])
    }
    for (let i = 0; i < next.length; i++) {
      next[i].selected = next[i].id === id
    }
    this.chips = next
  }

  // 对后续消息应用选中的模板。
  private applyTemplate(input: string): string {
    const sug = this.selectedSug()
    if (sug === null || sug.id === 'default') {
      return input
    }
    if (sug.required.length === 0) {
      return `${sug.content}\n${input}`
    }
    let out = sug.content
    for (let i = 0; i < sug.required.length; i++) {
      out = out.split(sug.required[i]).join(this.resolveVar(sug.required[i], null, input) ?? '')
    }
    return out
  }

  // ----- 系统提示词 -----
  private buildSystemPrompt(att: AiAttachment | null): string {
    const sug = this.selectedSug()
    if (sug === null || sug.id === 'default') {
      return att !== null ? webpageSystemPrompt(att) : defaultSystemPrompt()
    }
    if (sug.required.length === 0) {
      return sug.content
    }
    let out = sug.content
    for (let i = 0; i < sug.required.length; i++) {
      out = out.split(sug.required[i]).join(this.resolveVar(sug.required[i], att, null) ?? '')
    }
    return out
  }

  // 占位符解析
  private resolveVar(name: string, att: AiAttachment | null, input: string | null): string | null {
    if (name === '{{webpage_url}}') {
      return att !== null ? att.url : null
    }
    if (name === '{{webpage_title}}') {
      return att !== null ? att.title : null
    }
    if (name === '{{webpage_content}}') {
      return att !== null ? att.content : null
    }
    if (name === '{{time}}') {
      return formatVarTime()
    }
    if (name === '{{input}}') {
      return input
    }
    return null
  }

  // 以引用标记展示服务商返回的思考内容。
  private displayText(m: AiMsg): string {
    if (m.reasoning === '') {
      return m.content
    }
    const prefix = `>${m.reasoning.split('\n').join('\n>')}`
    if (m.content !== '') {
      return `${prefix}\n\n${m.content}`
    }
    return prefix
  }

  // 保留最近的有效消息作为请求上下文。
  private pushCtx(m: AiMsg): void {
    if ((m.flags & 1) === 1 || m.content === '') {
      return
    }
    if (this.ctx.length > 18) {
      this.ctx.shift()
      this.ctxIds.shift()
    }
    this.ctx.push(new ChatMsgIn(m.role, m.content))
    this.ctxIds.push(m.id)
  }

  private currentModel(): string {
    if (this.backend === null || this.backend.models.length === 0) {
      return ''
    }
    const want = this.settings.aiModel
    return this.backend.models.indexOf(want) >= 0 ? want : this.backend.models[0]
  }

  private modelList(): string[] {
    return this.backend?.models ?? []
  }

  private async send(): Promise<void> {
    const input = this.input
    if (input === '' || this.busy || !this.ready || this.openingThread) {
      return
    }
    const generation = ++this.gen
    this.busy = true
    this.stopRequested = false
    const backend = this.backend
    const model = this.currentModel()
    const existingThread = this.thread
    const attachment = this.attachment
    const thread = existingThread ?? this.newThread(input)
    const prompt = existingThread === null ? this.buildSystemPrompt(attachment) : this.sysPrompt
    const user = userMsg(existingThread === null ? input : this.applyTemplate(input), thread.id)
    const reply = assistantMsg('', thread.id)
    const records = existingThread === null ? [systemMsg(prompt, thread.id), user, reply] : [user, reply]
    const save = this.store.insertTurn(existingThread === null ? thread : null, records)
    this.pendingTurn = save
    try {
      await save
    } catch (error) {
      if (this.gen === generation) {
        this.busy = false
        this.toast(this.str('operation_failed'))
      }
      return
    } finally {
      if (this.pendingTurn === save) {
        this.pendingTurn = null
      }
    }
    if (existingThread === null && attachment !== null) {
      this.store.bindUrl(thread.id, attachment.url)
    }
    if (this.gen !== generation) {
      return
    }
    this.input = ''
    this.inputController.caretPosition(0)
    if (existingThread === null) {
      this.thread = thread
      this.titleText = this.str('ai_new_topic')
      this.sysPrompt = prompt
      this.genTitle(thread, input, attachment, backend, model)
      this.refreshChips()
    }

    this.pushCtx(user)
    const messages: ChatMsgIn[] = []
    if (prompt !== '') {
      messages.push(new ChatMsgIn(ROLE_SYSTEM, prompt))
    }
    messages.push(...this.ctx)

    const userRow = new MsgDisplay()
    userRow.id = user.id
    userRow.isUser = true
    userRow.text = user.content
    const replyRow = new MsgDisplay()
    replyRow.id = reply.id
    this.msgs = this.msgs.concat([userRow, replyRow])
    this.scrollToBottom()

    this.lastPersist = 0
    if (this.stopRequested) {
      this.onStreamResult(thread, reply, AiChatResult.failed('Request incomplete'))
    } else if (messages.length === 0) {
      this.onStreamResult(thread, reply, AiChatResult.failed('Empty messages'))
    } else if (backend === null) {
      this.onStreamResult(thread, reply, AiChatResult.failed('No provider'))
    } else {
      await this.engine.stream(backend, model, messages, (result: AiChatResult) => {
        if (this.gen === generation) {
          this.onStreamResult(thread, reply, result)
        } else if (result.status === 100 && (result.content !== '' || result.reasoning !== '')) {
          reply.content = result.content
          reply.reasoning = result.reasoning
          reply.updatedAt = Date.now()
          this.saveReply(reply)
        }
      })
    }
  }

  private stopChat(): void {
    this.stopRequested = true
    this.engine.stop()
  }

  private onStreamResult(thread: AiThread, reply: AiMsg, result: AiChatResult): void {
    if (result.status !== 100 || result.content !== '' || result.reasoning !== '') {
      reply.content = result.content
      reply.reasoning = result.reasoning
      reply.updatedAt = Date.now()
    }
    const done = result.status === 1 || result.status === 100
    const hasContent = result.status === 1 || reply.content !== '' || reply.reasoning !== ''
    if (done && !hasContent) {
      reply.flags |= 1
      reply.content = `❗${aiErrorText(this.context().resourceManager, result)}`
    }
    this.updateMsgDisplay(reply)
    const now = Date.now()
    if (done || now - this.lastPersist > 2000) {
      this.lastPersist = now
      this.saveReply(reply)
    }
    if (done) {
      thread.updatedAt = now
      thread.preview = truncate(this.displayText(reply), 200) || ' '
      this.store.updateThreadPreview(thread.id, thread.preview, now).then(() => {
        this.refreshThreads()
      }).catch(() => {
        this.toast(this.str('operation_failed'))
      })
      if (hasContent) {
        this.pushCtx(reply)
      }
      this.busy = false
    }
    this.scrollToBottom()
  }

  private saveReply(reply: AiMsg): void {
    this.store.updateMessage(reply.id, reply).catch(() => {
      console.error('Failed to save AI reply')
    })
  }

  private updateMsgDisplay(reply: AiMsg): void {
    const row = this.msgs.find((item: MsgDisplay): boolean => item.id === reply.id)
    if (row !== undefined) {
      row.text = this.displayText(reply)
    }
  }

  private scrollToBottom(): void {
    this.scroller.scrollToIndex(this.msgs.length - 1, false, ScrollAlign.END)
  }

  private newThread(input: string): AiThread {
    const thread = new AiThread()
    thread.id = util.generateRandomUUID(false)
    thread.createdAt = Date.now()
    thread.updatedAt = thread.createdAt
    thread.preview = truncate(input, 200) || ' '
    return thread
  }

  private async genTitle(thread: AiThread, input: string, attachment: AiAttachment | null,
    backend: AiBackend | null, model: string): Promise<void> {
    const messages: ChatMsgIn[] = [new ChatMsgIn(ROLE_SYSTEM,
      'Act as an Expert Title Summarizer. Generate a concise summary title (max 10 words, one sentence) ' +
      'in the same language as the input text. If the input contains proper terms (e.g., \'Java/Python\'), ' +
      'prioritize the user\'s language context over term language. Avoid markdown formatting.')]
    if (attachment !== null) {
      messages.push(new ChatMsgIn(ROLE_USER, attachment.title))
    }
    messages.push(new ChatMsgIn(ROLE_USER, input))
    let name = truncate(input, 20)
    try {
      if (backend !== null) {
        const result = await this.engine.complete(backend, model, messages)
        if (result.status === 1 && result.content !== '') {
          name = result.content.trim()
        }
      }
      await this.store.updateThreadName(thread.id, name)
      const active = this.thread
      if (active !== null && active.id === thread.id) {
        active.name = name
        this.titleText = name
      }
      this.refreshThreads()
    } catch (error) {
      console.error('Failed to save AI conversation title')
    }
  }

  private async openThread(id: string): Promise<void> {
    if (!this.ready || (id !== '' && this.thread?.id === id && !this.openingThread)) {
      return
    }
    const generation = ++this.gen
    this.engine.stop()
    this.openingThread = true
    this.busy = false
    try {
      await this.pendingTurn?.catch(() => {})
      const thread = await this.store.thread(id)
      const list = thread === null ? [] : await this.store.messages(id)
      if (generation !== this.gen) {
        return
      }
      this.thread = thread
      this.ctx = []
      this.ctxIds = []
      const systemIndex = list.findIndex((message: AiMsg): boolean => message.role === ROLE_SYSTEM)
      this.sysPrompt = systemIndex >= 0 ? list[systemIndex].content : ''
      const start = systemIndex + 1
      const contextStart = Math.max(start, list.length - 18)
      const rows: MsgDisplay[] = []
      for (let i = start; i < list.length; i++) {
        const message = list[i]
        const row = new MsgDisplay()
        row.id = message.id
        row.isUser = message.role === ROLE_USER
        row.text = row.isUser ? message.content : this.displayText(message)
        rows.push(row)
        if (i >= contextStart) {
          this.pushCtx(message)
        }
      }
      this.msgs = rows
      this.titleText = thread?.name || this.str('ai_new_topic')
      await this.refreshChips()
      if (rows.length > 0 && generation === this.gen) {
        this.scrollToBottom()
      }
    } catch (error) {
      if (generation === this.gen) {
        this.toast(this.str('operation_failed'))
      }
    } finally {
      if (generation === this.gen) {
        this.openingThread = false
      }
    }
  }

  private async clearMessages(): Promise<void> {
    const t = this.thread
    if (t === null || this.openingThread) {
      return
    }
    const generation = ++this.gen
    this.engine.stop()
    this.openingThread = true
    this.busy = false
    try {
      await this.pendingTurn?.catch(() => {})
      await this.store.clearMessages(t.id)
      this.refreshThreads()
      if (generation === this.gen) {
        this.msgs = []
        this.ctx = []
        this.ctxIds = []
      }
    } catch (error) {
      if (generation === this.gen) {
        this.toast(this.str('operation_failed'))
      }
    } finally {
      if (generation === this.gen) {
        this.openingThread = false
      }
    }
  }

  private async deleteMessage(id: string): Promise<void> {
    const thread = this.thread
    if (thread === null || this.openingThread) {
      return
    }
    const last = this.msgs[this.msgs.length - 1]
    if (last?.id === id && this.busy) {
      this.stopChat()
    }
    try {
      await this.store.deleteMessage(id)
      if (this.thread?.id !== thread.id) {
        return
      }
      const idx = this.ctxIds.indexOf(id)
      if (idx >= 0) {
        this.ctxIds.splice(idx, 1)
        this.ctx.splice(idx, 1)
      }
      this.msgs = this.msgs.filter((row: MsgDisplay): boolean => row.id !== id)
      if (last?.id === id) {
        const lastRow = this.msgs[this.msgs.length - 1]
        const preview = lastRow === undefined ? '' : truncate(lastRow.text, 200) || ' '
        await this.store.updateThreadPreview(thread.id, preview)
        this.refreshThreads()
      }
    } catch (error) {
      this.toast(this.str('operation_failed'))
    }
  }

  private async deleteThreads(ids: string[]): Promise<void> {
    try {
      await this.pendingTurn?.catch(() => {})
      await this.store.deleteThreads(ids)
      const current = this.thread
      if (current !== null && ids.includes(current.id)) {
        await this.openThread('')
      }
      this.refreshThreads()
    } catch (error) {
      this.toast(this.str('operation_failed'))
    }
  }

  // ----- 导出文本 -----
  private async exportText(): Promise<string> {
    const t = this.thread
    if (t === null) {
      return ''
    }
    const list = await this.store.messages(t.id)
    let sb = ''
    for (let i = 0; i < list.length; i++) {
      const m = list[i]
      if (m.role === ROLE_SYSTEM) {
        continue
      }
      if (m.role === ROLE_USER) {
        sb += `## ${m.content}\n\n`
      } else {
        if (m.reasoning !== '') {
          sb += `> ${m.reasoning.split('\n').join('\n> ')}`
        }
        sb += `${m.content}\n\n`
      }
    }
    return sb
  }

  private async exportChat(): Promise<void> {
    const t = this.thread
    if (t === null) {
      return
    }
    const content = await this.exportText()
    if (content === '') {
      return
    }
    const title = this.titleText === this.str('ai_new_topic') ? this.str('ai_no_title') : this.titleText
    const name = `${title}_${formatDateStamp(new Date(), '-')}.txt`
    try {
      const docPicker = new picker.DocumentViewPicker(this.context())
      const options = new picker.DocumentSaveOptions()
      options.newFileNames = [name]
      options.fileSuffixChoices = ['.txt']
      const uris = await docPicker.save(options)
      if (uris === undefined || uris === null || uris.length === 0) {
        return
      }
      const file = fs.openSync(uris[0], fs.OpenMode.WRITE_ONLY | fs.OpenMode.TRUNC)
      try {
        fs.writeSync(file.fd, content)
      } finally {
        fs.closeSync(file)
      }
      this.toast(this.context().resourceManager.getStringByNameSync('ai_exported_to', uris[0]))
    } catch (error) {
      this.toast(this.str('operation_failed'))
    }
  }

  private async copyFull(id: string): Promise<void> {
    const m = await this.store.message(id)
    if (m === null || (m.content === '' && m.reasoning === '')) {
      return
    }
    const data = pasteboard.createData(pasteboard.MIMETYPE_TEXT_PLAIN, this.displayText(m))
    pasteboard.getSystemPasteboard().setData(data)
    this.toast(this.str('ai_copied'))
  }

  private async openPreview(id: string): Promise<void> {
    const m = await this.store.message(id)
    if (m === null || (m.content === '' && m.reasoning === '')) {
      return
    }
    let text = ''
    if (m.reasoning === '') {
      text = m.content.trim()
    } else {
      text = `> ${m.reasoning.trim().split('\n').join('\n> ')}\n\n${m.content.trim()}`
    }
    this.previewText = text
    this.previewMarkdown = true
    this.previewVisible = true
    this.swipeEnabled = false
  }

  private closePreview(): void {
    this.previewVisible = false
    this.swipeEnabled = true
  }

  private confirmOpenLink(url: string): void {
    showViaConfirm(this.getUIContext(), {
      title: $r('app.string.open_action'),
      message: url,
      primaryButton: {
        value: $r('app.string.copy_link'),
        action: () => {
          const data = pasteboard.createData(pasteboard.MIMETYPE_TEXT_PLAIN, url)
          pasteboard.getSystemPasteboard().setData(data).then(() => {
            this.toast(this.str('ai_copied'))
          }).catch(() => {
            this.toast(this.str('operation_failed'))
          })
        }
      },
      secondaryButton: {
        value: $r('app.string.confirm'),
        action: () => {
          this.onOpenWebLink(url)
        }
      }
    })
  }

  private openModelSelect(): void {
    const list = this.modelList()
    if (list === null || list.length === 0) {
      this.onOpenSettings()
      return
    }
    if (list.length === 1) {
      return
    }
    this.modelSheetVisible = true
  }

  private pickModel(model: string): void {
    this.modelSheetVisible = false
    if (model === this.currentModel()) {
      return
    }
    this.settings.setAiModel(model)
    this.toast(model)
  }

  // 会话多选。
  private enterMultiSelect(id: string): void {
    this.multiSelect = true
    this.selectedIds = [id]
  }

  private exitMultiSelect(): void {
    this.multiSelect = false
    this.selectedIds = []
  }

  private toggleSelected(id: string): void {
    this.selectedIds = this.selectedIds.includes(id)
      ? this.selectedIds.filter((selected: string): boolean => selected !== id)
      : this.selectedIds.concat([id])
    if (this.selectedIds.length === 0) {
      this.multiSelect = false
    }
  }

  private rowClick(t: AiThread): void {
    if (!this.multiSelect) {
      this.openThread(t.id)
      this.page = 1
      return
    }
    this.toggleSelected(t.id)
  }

  // 删除确认
  private confirmDeleteSelected(): void {
    const ids = this.selectedIds.slice()
    if (ids.length === 0) {
      return
    }
    const rm = this.context().resourceManager
    const message = ids.length === 1
      ? rm.getStringByNameSync('ai_confirm_delete_item', this.selectedName(ids[0]))
      : rm.getStringByNameSync('ai_confirm_delete_items', ids.length)
    showViaConfirm(this.getUIContext(), {
      title: this.str('ai_delete'),
      message: message,
      primaryButton: {
        value: this.str('ai_cancel'),
        action: (): void => {}
      },
      secondaryButton: {
        value: this.str('ai_ok'),
        action: (): void => {
          this.deleteThreads(ids)
          this.exitMultiSelect()
        }
      }
    })
  }

  private selectedName(id: string): string {
    for (let i = 0; i < this.threadRows.length; i++) {
      if (this.threadRows[i].thread.id === id) {
        return this.threadRows[i].thread.name
      }
    }
    return ''
  }

  private confirmClear(): void {
    showViaConfirm(this.getUIContext(), {
      title: this.str('ai_clear_messages'),
      message: this.str('ai_confirm_clear'),
      primaryButton: {
        value: this.str('ai_cancel'),
        action: (): void => {}
      },
      secondaryButton: {
        value: this.str('ai_ok'),
        action: (): void => {
          this.clearMessages()
        }
      }
    })
  }

  private confirmDeleteMsg(id: string, preview: string): void {
    const rm = this.context().resourceManager
    showViaConfirm(this.getUIContext(), {
      title: this.str('ai_delete'),
      message: rm.getStringByNameSync('ai_confirm_delete_item', truncate(preview, 50).split('\n').join(' ')),
      primaryButton: {
        value: this.str('ai_cancel'),
        action: (): void => {}
      },
      secondaryButton: {
        value: this.str('ai_ok'),
        action: (): void => {
          this.deleteMessage(id)
        }
      }
    })
  }

  private panelBack(): boolean {
    if (this.modelSheetVisible) {
      this.modelSheetVisible = false
      return true
    }
    if (this.page === 1) {
      if (this.previewVisible) {
        this.closePreview()
        return true
      }
      this.onClose()
      return true
    }
    if (this.page === 0) {
      if (this.multiSelect) {
        this.exitMultiSelect()
        return true
      }
      this.onClose()
      return true
    }
    return false
  }

  private str(name: string): string {
    return this.context().resourceManager.getStringByNameSync(name)
  }

  private context(): Context {
    return this.getUIContext().getHostContext() as Context
  }

  private toast(msg: string): void {
    showViaToastOptions(this.getUIContext(), { message: msg})
  }

  // ================= UI =================

  @Builder
  pageThreads() {
    Column() {
      // 会话列表工具栏。
      Row() {
        if (this.multiSelect) {
          Row() {
            UiaIcon({ icon: $r('app.media.uia_skin_ic_close'), iconSize: 24, iconColor: $r('app.color.icon'),
              iconName: 'ic_close' })
              .onClick(() => {
                this.exitMultiSelect()
              })
          }
          .width(40)
          .height(40)
          .justifyContent(FlexAlign.Center)
        }
        Text(this.multiSelect ? `${this.selectedIds.length}` : this.str('ai_all_topics'))
          .fontSize('16fp')
          .fontWeight(FontWeight.Bold)
          .fontColor($r('app.color.fg'))
          .maxLines(1)
          .textOverflow({ overflow: TextOverflow.Ellipsis })
          .layoutWeight(1)
        if (!this.multiSelect) {
          Row() {
            UiaIcon({ icon: $r('app.media.uia_skin_ic_settings'), iconName: 'ic_settings', iconSize: 24, iconColor: $r('app.color.icon') })
              .onClick(() => {
                this.onOpenSettings()
              })
          }
          .width(40)
          .height(40)
          .justifyContent(FlexAlign.Center)
          .margin({ left: 3 })
        }
        Row() {
          if (this.multiSelect) {
            // 多选态：删除（描述「删除」）
            UiaIcon({ icon: $r('app.media.uia_skin_ic_delete'), iconName: 'ic_delete', iconSize: 24, iconColor: $r('app.color.icon') })
              .accessibilityText($r('app.string.delete'))
              .onClick(() => {
                this.confirmDeleteSelected()
              })
          } else {
            // 新建主题（描述「新主题」）
            UiaIcon({ icon: $r('app.media.uia_skin_ic_add'), iconSize: 24, iconColor: $r('app.color.icon'),
              iconName: 'ic_add' })
              .accessibilityText($r('app.string.ai_new_topic'))
              .onClick(() => {
                this.openThread('')
                this.page = 1
              })
          }
        }
        .width(40)
        .height(40)
        .justifyContent(FlexAlign.Center)
        .margin({ left: 3 })
      }
      .width('100%')
      .padding({ left: 7, right: 7, top: 7, bottom: 7 })
      .alignItems(VerticalAlign.Center)

      // 主题列表
      if (this.threadRows.length > 0) {
        List({ scroller: this.threadsStretch.scroller }) {
          ForEach(this.threadRows, (row: ThreadDisplay) => {
            ListItem() {
              Row() {
                UiaIcon({ icon: $r('app.media.uia_skin_ic_thread'), iconName: 'ic_thread', iconSize: 20, iconColor: $r('app.color.icon') })
                  .margin({ left: 3, right: 13 })
                Column() {
                  Row() {
                    Text(row.title)
                      .fontSize('14fp')
                      .fontWeight(FontWeight.Bold)
                      .fontColor($r('app.color.dialog_hint'))
                      .maxLines(1)
                      .textOverflow({ overflow: TextOverflow.Ellipsis })
                      .layoutWeight(1)
                    Text(row.time)
                      .fontSize('11fp')
                      .fontColor($r('app.color.dialog_hint'))
                      .margin({ left: 8 })
                  }
                  .width('100%')
                  Text(row.preview)
                    .fontSize('12fp')
                    .fontColor($r('app.color.dialog_hint'))
                    .maxLines(1)
                    .textOverflow({ overflow: TextOverflow.Ellipsis })
                    .margin({ top: 2 })
                }
                .layoutWeight(1)
                .alignItems(HorizontalAlign.Start)
              }
              .width('100%')
              .padding({ left: 12, right: 16, top: 10, bottom: 10 })
              .alignItems(VerticalAlign.Center)
              .backgroundColor(this.selectedIds.includes(row.thread.id) ? $r('app.color.divider') : Color.Transparent)
              .onClick(() => {
                this.rowClick(row.thread)
              })
              .gesture(LongPressGesture().onAction(() => {
                if (this.multiSelect) {
                  this.toggleSelected(row.thread.id)
                } else {
                  this.enterMultiSelect(row.thread.id)
                }
              }))
            }
          }, (row: ThreadDisplay) => `${row.thread.id}_${row.title}_${row.preview}_${row.time}`)
        }
        .attributeModifier(this.threadsStretch)
        .width('100%')
        .layoutWeight(1)
        .scrollBar(BarState.Off)
      } else {
        // 空态
        Column() {
          Text('¯\\_(ツ)_/¯')
            .fontSize('22fp')
            .fontColor($r('app.color.dialog_hint'))
        }
        .width('100%')
        .layoutWeight(1)
        .justifyContent(FlexAlign.Center)
      }
    }
    .width('100%')
    .height('100%')
  }

  @Builder
  pageChat() {
    Column() {
      // 对话工具栏。
      Row() {
        Row() {
          UiaIcon({ icon: $r('app.media.uia_skin_ic_threads'), iconSize: 24, iconColor: $r('app.color.icon'),
            iconName: 'ic_threads' })
            .onClick(() => {
              this.page = 0
            })
        }
        .width(40)
        .height(40)
        .justifyContent(FlexAlign.Center)
        Text(this.titleText === '' ? this.str('ai_new_topic') : this.titleText)
          .fontSize('16fp')
          .fontWeight(FontWeight.Bold)
          .fontColor($r('app.color.fg'))
          .maxLines(1)
          .textOverflow({ overflow: TextOverflow.Ellipsis })
          .layoutWeight(1)
          .margin({ left: 3, right: 16 })
        Row() {
          UiaIcon({ icon: $r('app.media.uia_skin_ic_overflow'), iconName: 'ic_overflow', iconSize: 24, iconColor: $r('app.color.icon') })
            .bindMenu(this.overflowMenu, { systemMaterial: ImmersiveLight.current?.menu })
        }
        .width(40)
        .height(40)
        .justifyContent(FlexAlign.Center)
        .margin({ left: 3 })
      }
      .width('100%')
      .padding({ left: 7, right: 7, top: 7, bottom: 7 })
      .alignItems(VerticalAlign.Center)

      // 消息列表
      if (this.msgs.length > 0) {
        List({ scroller: this.scroller }) {
          ForEach(this.msgs, (m: MsgDisplay) => {
            ListItem() {
              if (m.isUser) {
                // 用户气泡
                Column() {
                  Text(m.text)
                    .fontSize('14fp')
                    .fontColor(Color.White)
                    .padding(8)
                    .backgroundColor($r('app.color.accent'))
                    .borderRadius(18)
                    .constraintSize({ maxWidth: '82%' })
                }
                .width('100%')
                .padding({ left: 16, right: 16, top: 8, bottom: 8 })
                .alignItems(HorizontalAlign.End)
                .bindContextMenu(this.msgMenu(m), ResponseType.LongPress, { systemMaterial: ImmersiveLight.current?.menu })
              } else {
                // 助手气泡
                Column() {
                  Text(this.str('ai_assistant').toUpperCase())
                    .fontSize('11fp')
                    .fontWeight(FontWeight.Bold)
                    .fontColor($r('app.color.dialog_hint'))
                    .margin({ bottom: 4 })
                  AiMarkdownPreview({
                    value: m.text,
                    compact: true,
                    onOpenLink: (url: string): void => this.confirmOpenLink(url)
                  })
                    .padding(8)
                    .backgroundColor('#15808080')
                    .borderRadius(18)
                    .constraintSize({ maxWidth: '82%' })
                }
                .width('100%')
                .padding({ left: 16, right: 16, top: 8, bottom: 8 })
                .alignItems(HorizontalAlign.Start)
                .bindContextMenu(this.msgMenu(m), ResponseType.LongPress, { systemMaterial: ImmersiveLight.current?.menu })
              }
            }
          }, (m: MsgDisplay) => m.id)
        }
        .attributeModifier(this.messagesStretch)
        .width('100%')
        .layoutWeight(1)
        .scrollBar(BarState.Off)
        .padding({ bottom: 4 })
      } else {
        // 空态
        Column() {
          Text('¯\\_(ツ)_/¯')
            .fontSize('22fp')
            .fontColor($r('app.color.dialog_hint'))
        }
        .width('100%')
        .layoutWeight(1)
        .justifyContent(FlexAlign.Center)
      }

      // chips 行
      if (this.chips.length > 0) {
        Scroll(this.chipsStretch.scroller) {
          Row({ space: 4 }) {
            ForEach(this.chips, (c: ChipDisplay) => {
              Text(c.label)
                .fontSize('12fp')
                .fontColor(c.selected ? $r('app.color.accent') : $r('app.color.fg'))
                .maxLines(1)
                .textOverflow({ overflow: TextOverflow.Ellipsis })
                .constraintSize({ maxWidth: 96 })
                .padding({ left: 12, right: 12, top: 6, bottom: 6 })
                .borderRadius(18)
                .border({ width: 1, color: c.selected ? $r('app.color.accent') : $r('app.color.divider') })
                .onClick(() => {
                  if (!c.selected) {
                    this.selectChip(c.id)
                  }
                })
            }, (c: ChipDisplay) => `${c.id}_${c.selected}`)
          }
          .padding({ left: 12, right: 12, top: 8, bottom: 8 })
        }
        .attributeModifier(this.chipsStretch)
        .scrollable(ScrollDirection.Horizontal)
        .scrollBar(BarState.Off)
        .width('100%')
      }

      // 附件 chip
      if (this.attachment !== null && this.msgs.length === 0) {
        Scroll() {
          Row() {
            Row({ space: 4 }) {
              UiaIcon({ icon: $r('app.media.uia_skin_ic_webpage'), iconSize: 16, iconColor: $r('app.color.icon'),
                iconName: 'ic_webpage' })
              Text(this.attachment.title === '' ? this.attachment.url : this.attachment.title)
                .fontSize('12fp')
                .fontColor($r('app.color.fg'))
                .maxLines(1)
                .textOverflow({ overflow: TextOverflow.Ellipsis })
                .constraintSize({ minWidth: 0, maxWidth: 120 })
              UiaIcon({ icon: $r('app.media.uia_skin_ic_close'), iconSize: 16, iconColor: $r('app.color.icon'),
                iconName: 'ic_close' })
                .onClick(() => {
                  this.attachment = null
                  this.refreshChips()
                })
            }
            .padding({ left: 8, right: 8, top: 6, bottom: 6 })
            .borderRadius(18)
            .border({ width: 1, color: $r('app.color.divider') })
          }
          .padding({ left: 12, right: 12 })
        }
        .scrollable(ScrollDirection.Horizontal)
        .scrollBar(BarState.Off)
        .width('100%')
      }

      // 输入行
      Row() {
        TextArea({ text: this.input, placeholder: this.str('ai_messages'), controller: this.inputController })
          .layoutWeight(1)
          .fontSize('14fp')
          .fontColor($r('app.color.fg'))
          .placeholderColor($r('app.color.dialog_hint'))
          .placeholderFont({ size: 14 })
          .maxLines(5)
          .padding({ left: 12, right: 12, top: 9, bottom: 9 })
          .backgroundColor(Color.Transparent)
          .border({ width: 0 })
          .onChange((value: string) => {
            this.input = value
            this.sendVisible = value !== '' || this.busy
          })
          .onFocus(() => {
            this.inputFocused = true
            this.sendVisible = true
          })
          .onBlur(() => {
            this.inputFocused = false
            if (!this.busy && this.input === '') {
              this.sendVisible = false
            }
          })
        if (this.sendVisible || this.busy) {
          if (this.busy) {
            // 停止（描述「停止」）
            Row() {
              UiaIcon({ icon: $r('app.media.uia_skin_ic_stop'), iconSize: 20, iconColor: Color.White,
                iconName: 'ic_stop' })
            }
            .width(32)
            .height(32)
            .borderRadius(16)
            .backgroundColor($r('app.color.danger'))
            .justifyContent(FlexAlign.Center)
            .margin({ left: 6, right: 6, top: 4, bottom: 4 })
            .accessibilityText($r('app.string.ai_stop_label'))
            .onClick(() => {
              this.stopChat()
            })
          } else {
            // 发送（描述「发送」）
            Row() {
              UiaIcon({ icon: $r('app.media.uia_skin_ic_send'), iconSize: 20, iconColor: Color.White,
                iconName: 'ic_send' })
            }
            .width(32)
            .height(32)
            .borderRadius(16)
            .backgroundColor(this.input === '' ? $r('app.color.divider') : $r('app.color.accent'))
            .justifyContent(FlexAlign.Center)
            .margin({ left: 6, right: 6, top: 4, bottom: 4 })
            .accessibilityText($r('app.string.ai_send_label'))
            .onClick(() => {
              this.send()
            })
          }
        }
      }
      .width('100%')
      .padding({ left: 8, right: 8 })
      .margin({ bottom: 16 })
      .borderRadius(18)
      .border({ width: 2, color: $r('app.color.divider') })
      .alignItems(VerticalAlign.Center)
    }
    .width('100%')
    .height('100%')
  }

  @Builder
  overflowMenu() {
    Menu() {
      if (this.msgs.length > 0) {
        MenuItem({
          content: this.currentModel() || this.str('ai_select_model')
        })
          .contentFont({ size: 14 })
          .onClick(() => {
            this.openModelSelect()
          })
        MenuItem({ content: this.str('ai_export_chat') })
          .contentFont({ size: 14 })
          .onClick(() => {
            this.exportChat()
          })
        MenuItem({ content: this.str('ai_clear_messages') })
          .contentFont({ size: 14 })
          .onClick(() => {
            this.confirmClear()
          })
      } else {
        MenuItem({ content: this.str('ai_select_model') })
          .contentFont({ size: 14 })
          .onClick(() => {
            this.openModelSelect()
          })
      }
    }
  }

  @Builder
  msgMenu(m: MsgDisplay) {
    Menu() {
      MenuItem({ content: this.str('ai_copy_full') })
        .contentFont({ size: 14 })
        .onClick(() => {
          this.copyFull(m.id)
        })
      MenuItem({ content: this.str('ai_preview') })
        .contentFont({ size: 14 })
        .onClick(() => {
          this.openPreview(m.id)
        })
      MenuItem({ content: this.str('ai_delete') })
        .contentFont({ size: 14 })
        .onClick(() => {
          this.confirmDeleteMsg(m.id, m.text)
        })
    }
  }

  @Builder
  previewLayer() {
    Column() {
      Row() {
        Row() {
          UiaIcon({ icon: $r('app.media.uia_skin_ic_back2'), iconSize: 24, iconColor: $r('app.color.icon'),
            iconName: 'ic_back2' })
            .onClick(() => {
              this.closePreview()
            })
        }
        .width(40)
        .height(40)
        .justifyContent(FlexAlign.Center)
        Text(this.str('ai_messages'))
          .fontSize('16fp')
          .fontWeight(FontWeight.Bold)
          .fontColor($r('app.color.fg'))
          .layoutWeight(1)
          .margin({ left: 3 })
        Row() {
          if (this.previewMarkdown) {
            Text(this.str('ai_plain_text'))
              .fontSize('14fp')
              .fontColor($r('app.color.fg'))
              .onClick(() => {
                this.previewMarkdown = false
              })
          } else {
            Text(this.str('ai_markdown'))
              .fontSize('14fp')
              .fontColor($r('app.color.fg'))
              .onClick(() => {
                this.previewMarkdown = true
              })
          }
        }
        .height(40)
        .justifyContent(FlexAlign.Center)
        .padding({ left: 8, right: 8 })
      }
      .width('100%')
      .padding({ left: 7, right: 7, top: 7, bottom: 7 })
      .alignItems(VerticalAlign.Center)
      Scroll() {
        if (this.previewMarkdown) {
          AiMarkdownPreview({
            value: this.previewText,
            onOpenLink: (url: string): void => this.confirmOpenLink(url)
          })
            .padding(16)
        } else {
          Text(this.previewText)
            .fontSize('14fp')
            .fontColor($r('app.color.fg'))
            .textSelectable(TextSelectableMode.SELECTABLE_FOCUSABLE)
            .width('100%')
            .padding(16)
        }
      }
      .align(Alignment.Top)
      .layoutWeight(1)
      .scrollBar(BarState.Off)
    }
    .width('100%')
    .height('100%')
    .backgroundColor($r('app.color.page_bg'))
  }

  build() {
    Stack() {
      // 两页：主题列表 + 聊天
      Swiper() {
        this.pageThreads()
        this.pageChat()
      }
      .index($$this.page)
      .indicator(false)
      .loop(false)
      .disableSwipe(!this.swipeEnabled)
      .width('100%')
      .height('100%')

      if (this.previewVisible) {
        this.previewLayer()
      }

      if (this.modelSheetVisible) {
        Column() {
          // 遮罩
          Column()
            .width('100%')
            .height('100%')
            .backgroundColor('#66000000')
            .onClick(() => {
              this.modelSheetVisible = false
            })
        }
        .width('100%')
        .height('100%')
        .position({ x: 0, y: 0 })

        Column() {
          Text(this.str('ai_select_model'))
            .fontSize('16fp')
            .fontWeight(FontWeight.Bold)
            .fontColor($r('app.color.fg'))
            .width('100%')
            .padding({ left: 16, right: 16, top: 8, bottom: 8 })
            .margin({ bottom: 6 })
          ForEach(this.modelList(), (model: string) => {
            Row({ space: 24 }) {
              Circle({ width: 16, height: 16 })
                .fill(model === this.currentModel() ? $r('app.color.accent') : Color.Transparent)
                .stroke(model === this.currentModel() ? Color.Transparent : $r('app.color.dialog_border'))
                .strokeWidth(2)
              Text(model)
                .fontSize('14fp')
                .fontColor($r('app.color.fg'))
                .maxLines(1)
                .textOverflow({ overflow: TextOverflow.Ellipsis })
                .layoutWeight(1)
            }
            .width('100%')
            .padding({ left: 16, right: 16, top: 12, bottom: 12 })
            .onClick(() => {
              this.pickModel(model)
            })
          }, (model: string) => model)
        }
        .width(computeDialogWidthVp())
        .padding({ top: 12, bottom: 12 })
        .backgroundColor($r('app.color.dialog_bg'))
        .borderRadius(18)
        .border({ width: 1, color: $r('app.color.dialog_border') })
        .alignItems(HorizontalAlign.Center)
      }
    }
    .width('100%')
    .height('100%')
    .backgroundColor($r('app.color.page_bg'))
  }
}
