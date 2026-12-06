if (!("finalizeConstruction" in ViewPU.prototype)) {
    Reflect.set(ViewPU.prototype, "finalizeConstruction", () => { });
}
import { showViaConfirm } from "@normalized:N&&&entry/src/main/ets/components/ViaConfirmDialog&";
import pasteboard from "@ohos:pasteboard";
import fs from "@ohos:file.fs";
import picker from "@ohos:file.picker";
import util from "@ohos:util";
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
import { AiEngine, AiChatResult, ChatMsgIn } from "@normalized:N&&&entry/src/main/ets/common/AiEngine&";
import { CopilotStore, AiThread, AiSuggestion, userMsg, assistantMsg, systemMsg, ROLE_SYSTEM, ROLE_USER, defaultSystemPrompt, webpageSystemPrompt } from "@normalized:N&&&entry/src/main/ets/common/CopilotStore&";
import type { AiMsg, AiBackend, AiAttachment } from "@normalized:N&&&entry/src/main/ets/common/CopilotStore&";
import { ViaIcon } from "@normalized:N&&&entry/src/main/ets/components/ViaIcon&";
import { computeDialogWidthVp } from "@normalized:N&&&entry/src/main/ets/components/ViaDialogCard&";
// ----- 展示模型 -----
class MsgDisplay {
    id: string = '';
    isUser: boolean = false;
    text: string = '';
}
class ChipDisplay {
    id: string = '';
    label: string = '';
    selected: boolean = false;
}
class ThreadDisplay {
    thread: AiThread = new AiThread();
    title: string = '';
    time: string = '';
    preview: string = '';
    selected: boolean = false;
}
// g6.p.j()：截断
function truncate(text: string | null, max: number): string {
    if (text === null) {
        return '';
    }
    return text.length > max ? text.substring(0, max) : text;
}
// z8/u3.a()：相对时间（zh：刚刚 / N 分钟前 / N 小时前 / 昨天 / N 天前 / M月d日 / yyyy年M月d日）
function formatRelativeTime(ts: number, justNow: string): string {
    const now = Date.now();
    const diff = now - ts;
    if (diff < 60000) {
        return justNow;
    }
    const minutes = Math.floor(diff / 60000);
    if (minutes < 60) {
        return `${minutes} 分钟前`;
    }
    const hours = Math.floor(minutes / 60);
    if (hours < 24) {
        return `${hours} 小时前`;
    }
    const date = new Date(ts);
    const nowDate = new Date(now);
    const days = Math.floor(hours / 24);
    if (days === 1) {
        return '昨天';
    }
    if (days < 7) {
        return `${days} 天前`;
    }
    const sameYear = date.getFullYear() === nowDate.getFullYear();
    if (sameYear) {
        return `${date.getMonth() + 1}月${date.getDate()}日`;
    }
    return `${date.getFullYear()}年${date.getMonth() + 1}月${date.getDate()}日`;
}
function two(n: number): string {
    return n < 10 ? `0${n}` : `${n}`;
}
// p9/e0.o0() 的 {{time}}：yyyy-MM-dd HH:mm:ss EEEE (ZZZZ)
function formatVarTime(): string {
    const d = new Date();
    const weekdays = ['星期日', '星期一', '星期二', '星期三', '星期四', '星期五', '星期六'];
    const offset = -d.getTimezoneOffset();
    const sign = offset >= 0 ? '+' : '-';
    const oh = Math.floor(Math.abs(offset) / 60);
    const om = Math.abs(offset) % 60;
    return `${d.getFullYear()}-${two(d.getMonth() + 1)}-${two(d.getDate())} ` +
        `${two(d.getHours())}:${two(d.getMinutes())}:${two(d.getSeconds())} ` +
        `${weekdays[d.getDay()]} (${sign}${two(oh)}:${two(om)})`;
}
// z8/t1.d()：导出文件名日期 yyyy-MM-dd
function formatFileDate(): string {
    const d = new Date();
    return `${d.getFullYear()}-${two(d.getMonth() + 1)}-${two(d.getDate())}`;
}
export class AiPanel extends ViewV2 {
    constructor(parent, params, __localStorage, elmtId = -1, paramsLambda, extraInfo) {
        super(parent, elmtId, extraInfo);
        this.onClose = "onClose" in params ? params.onClose : () => { };
        this.onOpenSettings = "onOpenSettings" in params ? params.onOpenSettings : () => { };
        this.registerBack = "registerBack" in params ? params.registerBack : () => { };
        this.initParam("initAttachment", (params && "initAttachment" in params) ? params.initAttachment : null);
        this.initParam("initThreadId", (params && "initThreadId" in params) ? params.initThreadId : '');
        this.store = CopilotStore.getInstance();
        this.settings = AppSettings.getInstance();
        this.engine = new AiEngine();
        this.scroller = new Scroller();
        this.page = 0;
        this.swipeEnabled = true;
        this.busy = false;
        this.titleText = '';
        this.input = '';
        this.msgs = [];
        this.chips = [];
        this.threadRows = [];
        this.multiSelect = false;
        this.previewVisible = false;
        this.previewText = '';
        this.previewMarkdown = false;
        this.inputFocused = false;
        this.sendVisible = false;
        this.modelSheetVisible = false;
        this.gen = 0;
        this.thread = null;
        this.sysPrompt = '';
        this.ctx = [];
        this.ctxIds = [];
        this.backend = null;
        this.attachment = null;
        this.lastPersist = 0;
        this.selectedIds = new Set();
        this.chipSugs = [];
        this.selectedChipId = 'default';
        this.models = [];
        this.inputController = new TextInputController();
        this.finalizeConstruction();
    }
    public resetStateVarsOnReuse(params: Object): void {
        this.onClose = "onClose" in params ? params.onClose : () => { };
        this.onOpenSettings = "onOpenSettings" in params ? params.onOpenSettings : () => { };
        this.registerBack = "registerBack" in params ? params.registerBack : () => { };
        this.resetParam("initAttachment", (params && "initAttachment" in params) ? params.initAttachment : null);
        this.resetParam("initThreadId", (params && "initThreadId" in params) ? params.initThreadId : '');
        this.page = 0;
        this.swipeEnabled = true;
        this.busy = false;
        this.titleText = '';
        this.input = '';
        this.msgs = [];
        this.chips = [];
        this.threadRows = [];
        this.multiSelect = false;
        this.previewVisible = false;
        this.previewText = '';
        this.previewMarkdown = false;
        this.inputFocused = false;
        this.sendVisible = false;
        this.modelSheetVisible = false;
    }
    @Event
    onClose: () => void;
    @Event
    onOpenSettings: () => void;
    @Event
    registerBack: (handler: () => boolean) => void;
    // 入口参数（k6.ba()：网页附件 + 已绑定线程）
    @Param
    readonly initAttachment: AiAttachment | null;
    @Param
    readonly initThreadId: string;
    private store: CopilotStore;
    private settings: AppSettings;
    private engine: AiEngine;
    private scroller: Scroller;
    // ----- UI 状态（LiveData 对应）-----
    @Local
    page: number;
    @Local
    swipeEnabled: boolean;
    @Local
    busy: boolean;
    @Local
    titleText: string;
    @Local
    input: string;
    @Local
    msgs: MsgDisplay[];
    @Local
    chips: ChipDisplay[];
    @Local
    threadRows: ThreadDisplay[];
    @Local
    multiSelect: boolean;
    @Local
    previewVisible: boolean;
    @Local
    previewText: string;
    @Local
    previewMarkdown: boolean;
    @Local
    inputFocused: boolean;
    @Local
    sendVisible: boolean;
    @Local
    modelSheetVisible: boolean;
    // ----- ViewModel 私有状态（e0 字段）-----
    private gen: number;
    private thread: AiThread | null;
    private sysPrompt: string;
    private ctx: ChatMsgIn[];
    private ctxIds: string[];
    private backend: AiBackend | null;
    private attachment: AiAttachment | null;
    private lastPersist: number;
    private selectedIds: Set<string>;
    private chipSugs: AiSuggestion[];
    private selectedChipId: string;
    private models: string[];
    private inputController: TextInputController;
    aboutToAppear(): void {
        this.registerBack((): boolean => this.panelBack());
        this.attachment = this.initAttachment;
        if (this.initAttachment !== null || this.initThreadId !== '') {
            this.page = 1;
        }
        this.s0();
        this.w0();
        this.v0();
        if (this.initThreadId !== '') {
            this.t0(this.initThreadId);
        }
    }
    // ----- e0.s0()：加载当前服务商 -----
    private async s0(): Promise<void> {
        this.backend = await this.store.backend(this.settings.aiBackend);
        this.models = this.backend === null ? [] : this.backend.models;
    }
    // ----- e0.w0()：刷新主题列表 -----
    private async w0(): Promise<void> {
        const list = await this.store.threads();
        const rows: ThreadDisplay[] = [];
        const justNow = this.str('ai_just_now');
        for (let i = 0; i < list.length; i++) {
            const t = list[i];
            const row = new ThreadDisplay();
            row.thread = t;
            row.title = t.name === '' ? this.str('ai_no_title') : t.name;
            row.time = formatRelativeTime(t.updatedAt, justNow);
            row.preview = t.preview === '' ? this.str('ai_no_messages') : t.preview;
            row.selected = this.selectedIds.has(t.id);
            rows.push(row);
        }
        this.threadRows = rows;
    }
    // ----- e0.v0()/D()：构建 chips -----
    private async v0(): Promise<void> {
        const noThread = this.thread === null;
        const hasAtt = noThread && this.attachment !== null;
        const sugs = await this.store.suggestionsByType(noThread ? 1 : 2);
        const picked: AiSuggestion[] = [];
        for (let i = 0; i < sugs.length; i++) {
            const s = sugs[i];
            const webVar = (s.flags & 1) === 1;
            if (hasAtt !== (!webVar)) {
                continue;
            }
            picked.push(s);
        }
        const chips: ChipDisplay[] = [];
        const chipSugs: AiSuggestion[] = [];
        if (picked.length > 0) {
            const def = new AiSuggestion();
            def.id = 'default';
            def.content = 'Casual chat';
            def.type = noThread ? 1 : 2;
            chips.push(this.chipDisplay(def));
            chipSugs.push(def);
        }
        for (let i = 0; i < picked.length; i++) {
            chips.push(this.chipDisplay(picked[i]));
            chipSugs.push(picked[i]);
        }
        this.chips = chips;
        this.chipSugs = chipSugs;
    }
    private chipDisplay(s: AiSuggestion): ChipDisplay {
        const c = new ChipDisplay();
        c.id = s.id;
        c.label = s.id === 'default' ? this.str('ai_casual') : s.name;
        c.selected = s.id === this.selectedChipId;
        return c;
    }
    // e0.e0()：当前选中提示词
    private selectedSug(): AiSuggestion | null {
        for (let i = 0; i < this.chipSugs.length; i++) {
            if (this.chipSugs[i].id === this.selectedChipId) {
                return this.chipSugs[i];
            }
        }
        return null;
    }
    // e0.C0()：切换选中 chip
    private selectChip(id: string): void {
        if (this.selectedChipId === id) {
            return;
        }
        this.selectedChipId = id;
        const next: ChipDisplay[] = [];
        for (let i = 0; i < this.chips.length; i++) {
            next.push(this.chips[i]);
        }
        for (let i = 0; i < next.length; i++) {
            next[i].selected = next[i].id === id;
        }
        this.chips = next;
    }
    // ----- e0.Y()：消息模板套用 -----
    private applyTemplate(input: string): string {
        const sug = this.selectedSug();
        if (sug === null || sug.id === 'default') {
            return input;
        }
        if (sug.required.length === 0) {
            return `${sug.content}\n${input}`;
        }
        let out = sug.content;
        for (let i = 0; i < sug.required.length; i++) {
            out = out.split(sug.required[i]).join(this.resolveVar(sug.required[i], null, input) ?? '');
        }
        return out;
    }
    // ----- e0.g0()：系统提示词 -----
    private buildSystemPrompt(att: AiAttachment | null): string {
        const sug = this.selectedSug();
        if (sug === null || sug.id === 'default') {
            return att !== null ? webpageSystemPrompt(att) : defaultSystemPrompt();
        }
        if (sug.required.length === 0) {
            return sug.content;
        }
        let out = sug.content;
        for (let i = 0; i < sug.required.length; i++) {
            out = out.split(sug.required[i]).join(this.resolveVar(sug.required[i], att, null) ?? '');
        }
        return out;
    }
    // e0.o0()：占位符解析
    private resolveVar(name: string, att: AiAttachment | null, input: string | null): string | null {
        if (name === '{{webpage_url}}') {
            return att !== null ? att.url : null;
        }
        if (name === '{{webpage_title}}') {
            return att !== null ? att.title : null;
        }
        if (name === '{{webpage_content}}') {
            return att !== null ? att.content : null;
        }
        if (name === '{{time}}') {
            return formatVarTime();
        }
        if (name === '{{input}}') {
            return input;
        }
        return null;
    }
    // ----- e0.X()：消息展示文本 -----
    private displayText(m: AiMsg): string {
        if (m.reasoning === '') {
            return m.content;
        }
        const prefix = `>${m.reasoning.split('\n').join('\n>')}`;
        if (m.content !== '') {
            return `${prefix}\n\n${m.content}`;
        }
        return prefix;
    }
    // ----- e0.H()：上下文缓存（cap 18）-----
    private pushCtx(m: AiMsg): void {
        if ((m.flags & 1) === 1 || m.content === '') {
            return;
        }
        if (this.ctx.length > 18) {
            this.ctx.shift();
            this.ctxIds.shift();
        }
        this.ctx.push(new ChatMsgIn(m.role, m.content));
        this.ctxIds.push(m.id);
    }
    // ----- e0.U()：当前模型 -----
    private currentModel(): string {
        if (this.backend === null || this.backend.models.length === 0) {
            return this.settings.aiModel;
        }
        const want = this.settings.aiModel;
        return this.backend.models.indexOf(want) >= 0 ? want : this.backend.models[0];
    }
    // e0.S()：模型列表
    private modelList(): string[] {
        return this.models;
    }
    // ----- e0.z0()：发送 -----
    private async send(): Promise<void> {
        const raw = this.input;
        if (raw === '') {
            return;
        }
        this.gen++;
        this.busy = true;
        let t = this.thread;
        let text = raw;
        if (t === null) {
            t = this.createThread(raw);
            this.v0();
        }
        else {
            text = this.applyTemplate(raw);
        }
        const reqs: ChatMsgIn[] = [];
        if (this.sysPrompt !== '') {
            reqs.push(new ChatMsgIn(ROLE_SYSTEM, this.sysPrompt));
        }
        const um = userMsg(text, t.id);
        await this.store.insertMessage(um);
        this.pushCtx(um);
        for (let i = 0; i < this.ctx.length; i++) {
            reqs.push(this.ctx[i]);
        }
        const am = assistantMsg('', t.id);
        await this.store.insertMessage(am);
        const du = new MsgDisplay();
        du.id = um.id;
        du.isUser = true;
        du.text = um.content;
        const da = new MsgDisplay();
        da.id = am.id;
        da.isUser = false;
        da.text = '';
        const next: MsgDisplay[] = [];
        for (let i = 0; i < this.msgs.length; i++) {
            next.push(this.msgs[i]);
        }
        next.push(du);
        next.push(da);
        this.msgs = next;
        this.scrollToBottom();
        this.input = '';
        this.inputController.caretPosition(0);
        this.streamChat(t, am, reqs);
    }
    // p9/v.A()：取服务商并流式请求
    private async streamChat(t: AiThread, am: AiMsg, reqs: ChatMsgIn[]): Promise<void> {
        if (reqs.length === 0) {
            this.onStreamResult(t, am, AiChatResult.failed(this.str('ai_no_messages')));
            return;
        }
        if (this.backend === null) {
            this.onStreamResult(t, am, AiChatResult.failed(this.str('ai_no_provider')));
            return;
        }
        const backend = this.backend;
        const model = this.currentModel();
        await this.engine.stream(backend, model, reqs, (r: AiChatResult) => {
            this.onStreamResult(t, am, r);
        });
    }
    // e0.p()：流回调
    private onStreamResult(t: AiThread, am: AiMsg, r: AiChatResult): void {
        if (r.status === 0 || r.status === 1) {
            am.content = r.content;
            am.reasoning = r.reasoning;
            am.updatedAt = Date.now();
        }
        const done = r.status === 1 || r.status === 100;
        const hasContent = !(r.status === 1 && am.content === '' && am.reasoning === '');
        if (done && !hasContent) {
            am.flags |= 1;
            am.content = `❗${this.errorText(r)}`;
        }
        this.updateMsgDisplay(am);
        const now = Date.now();
        if (done || now - this.lastPersist > 2000) {
            this.store.updateMessage(am.id, am);
            this.lastPersist = now;
        }
        if (done) {
            t.updatedAt = Date.now();
            t.preview = truncate(this.displayText(am), 200) || ' ';
            this.w0();
            if (hasContent) {
                this.pushCtx(am);
            }
            this.store.updateThread(t.id, t);
            this.busy = false;
            if (this.thread !== null && this.thread.id === t.id) {
                this.titleText = t.name;
            }
        }
        this.scrollToBottom();
    }
    // p9/s.e()：错误文案
    private errorText(r: AiChatResult): string {
        const rm = this.context().resourceManager;
        if (r.httpCode > 0) {
            return rm.getStringByNameSync('ai_http_error', r.httpCode, r.httpBody);
        }
        if (r.error === 'Invalid backend') {
            return rm.getStringByNameSync('ai_provider_misconfigured');
        }
        if (r.error === 'Stopped') {
            return rm.getStringByNameSync('ai_unknown_error', 'Unknow error');
        }
        return rm.getStringByNameSync('ai_unknown_error', r.error);
    }
    private updateMsgDisplay(am: AiMsg): void {
        const next: MsgDisplay[] = [];
        for (let i = 0; i < this.msgs.length; i++) {
            next.push(this.msgs[i]);
        }
        for (let i = 0; i < next.length; i++) {
            if (next[i].id === am.id) {
                next[i].text = this.displayText(am);
                break;
            }
        }
        this.msgs = next;
    }
    private scrollToBottom(): void {
        this.scroller.scrollToIndex(this.msgs.length - 1, false, ScrollAlign.END);
    }
    // ----- e0.x0()：新建主题 -----
    private createThread(input: string): AiThread {
        const t = new AiThread();
        t.id = util.generateRandomUUID(false);
        t.createdAt = Date.now();
        t.updatedAt = t.createdAt;
        t.name = '';
        t.preview = truncate(input, 200) || ' ';
        this.thread = t;
        this.titleText = this.str('ai_new_topic');
        this.sysPrompt = this.buildSystemPrompt(this.attachment);
        this.store.insertThread(t);
        this.store.insertMessage(systemMsg(this.sysPrompt, t.id));
        this.genTitle(input);
        if (this.attachment !== null) {
            this.store.bindUrl(t.id, this.attachment.url);
        }
        this.w0();
        return t;
    }
    // e0.p0()/l()：标题摘要
    private async genTitle(input: string): Promise<void> {
        const t = this.thread;
        if (t === null) {
            return;
        }
        const myGen = this.gen;
        const reqs: ChatMsgIn[] = [new ChatMsgIn(ROLE_SYSTEM, 'Act as an Expert Title Summarizer. Generate a concise summary title (max 10 words, one sentence) ' +
                'in the same language as the input text. If the input contains proper terms (e.g., \'Java/Python\'), ' +
                'prioritize the user\'s language context over term language. Avoid markdown formatting.')];
        if (this.attachment !== null) {
            reqs.push(new ChatMsgIn(ROLE_USER, this.attachment.title));
        }
        reqs.push(new ChatMsgIn(ROLE_USER, input));
        let name = truncate(input, 20);
        if (this.backend !== null) {
            const r = await this.engine.complete(this.backend, this.currentModel(), reqs);
            if (r.status === 1 && r.content !== '') {
                name = r.content.trim();
            }
        }
        if (this.gen !== myGen || this.thread === null || this.thread.id !== t.id) {
            return;
        }
        t.name = name;
        this.titleText = name;
        this.store.updateThread(t.id, t);
        this.w0();
    }
    // ----- e0.u0()/q()：打开/重置会话 -----
    private async t0(id: string): Promise<void> {
        const cur = this.thread;
        if (id === '') {
            if (cur === null) {
                return;
            }
        }
        else if (cur !== null && id === cur.id) {
            return;
        }
        this.gen++;
        this.engine.stop();
        if (id !== '') {
            const t = await this.store.thread(id);
            const list = await this.store.messages(id);
            this.thread = t;
            this.ctx = [];
            this.ctxIds = [];
            this.sysPrompt = '';
            let sysIdx = -1;
            for (let i = 0; i < list.length; i++) {
                if (this.sysPrompt === '' && list[i].role === ROLE_SYSTEM) {
                    this.sysPrompt = list[i].content;
                    sysIdx = i;
                    break;
                }
            }
            const start = sysIdx + 1;
            const cap = Math.max(start, list.length - 18);
            const msgs: MsgDisplay[] = [];
            for (let i = start; i < list.length; i++) {
                const m = list[i];
                const d = new MsgDisplay();
                d.id = m.id;
                d.isUser = m.role === ROLE_USER;
                d.text = m.role === ROLE_USER ? m.content : this.displayText(m);
                msgs.push(d);
                if (i >= cap && (m.flags & 1) === 0 && m.content !== '') {
                    this.ctx.push(new ChatMsgIn(m.role, m.content));
                    this.ctxIds.push(m.id);
                }
            }
            this.msgs = msgs;
            this.busy = false;
            this.titleText = t !== null ? (t.name === '' ? this.str('ai_new_topic') : t.name) : this.str('ai_new_topic');
        }
        else {
            this.sysPrompt = '';
            this.ctx = [];
            this.ctxIds = [];
            this.thread = null;
            const empty: MsgDisplay[] = [];
            this.msgs = empty;
            this.busy = false;
            this.titleText = this.str('ai_new_topic');
        }
        this.v0();
    }
    // ----- e0.M()：清空消息 -----
    private async clearMessages(): Promise<void> {
        const t = this.thread;
        if (t === null) {
            return;
        }
        await this.store.clearMessages(t.id);
        t.preview = '';
        t.updatedAt = Date.now();
        await this.store.updateThread(t.id, t);
        this.t0(t.id);
        this.w0();
    }
    // ----- e0.N()：删除单条消息 -----
    private async deleteMessage(id: string): Promise<void> {
        await this.store.deleteMessage(id);
        const idx = this.ctxIds.indexOf(id);
        if (idx >= 0) {
            this.ctxIds.splice(idx, 1);
            this.ctx.splice(idx, 1);
        }
        const next: MsgDisplay[] = [];
        let removedLast = false;
        for (let i = 0; i < this.msgs.length; i++) {
            if (this.msgs[i].id === id) {
                removedLast = i === this.msgs.length - 1;
                continue;
            }
            next.push(this.msgs[i]);
        }
        this.msgs = next;
        if (removedLast) {
            const t = this.thread;
            if (t !== null) {
                if (next.length === 0) {
                    t.preview = '';
                }
                else {
                    t.preview = truncate(next[next.length - 1].text, 200) || ' ';
                }
                await this.store.updateThread(t.id, t);
                this.w0();
            }
        }
    }
    // ----- e0.O()/w()：批量删除主题 -----
    private async deleteThreads(ids: string[]): Promise<void> {
        await this.store.deleteThreads(ids);
        const cur = this.thread;
        let hitCurrent = false;
        for (let i = 0; i < ids.length; i++) {
            if (cur !== null && ids[i] === cur.id) {
                hitCurrent = true;
                break;
            }
        }
        this.w0();
        if (hitCurrent) {
            this.t0('');
        }
    }
    // ----- e0.n()：导出文本 -----
    private async exportText(): Promise<string> {
        const t = this.thread;
        if (t === null) {
            return '';
        }
        const list = await this.store.messages(t.id);
        let sb = '';
        let skippingSystem = true;
        for (let i = 0; i < list.length; i++) {
            const m = list[i];
            if (skippingSystem) {
                if (m.role !== ROLE_SYSTEM) {
                    skippingSystem = false;
                }
            }
            if (m.role === ROLE_USER) {
                sb += `## ${m.content}\n\n`;
            }
            else {
                if (m.reasoning !== '') {
                    sb += `> ${m.reasoning}`;
                }
                sb += `${m.content}\n\n`;
            }
        }
        return sb;
    }
    // a2.J3()/K3()/l3()：导出聊天
    private async exportChat(): Promise<void> {
        const t = this.thread;
        if (t === null) {
            return;
        }
        const content = await this.exportText();
        if (content === '') {
            return;
        }
        const name = `${(this.titleText === this.str('ai_new_topic') ? this.str('ai_no_title') : this.titleText)}_${formatFileDate()}.txt`;
        try {
            const docPicker = new picker.DocumentViewPicker(this.context());
            const options = new picker.DocumentSaveOptions();
            options.newFileNames = [name];
            options.fileSuffixChoices = ['.txt'];
            const uris = await docPicker.save(options);
            if (uris === undefined || uris === null || uris.length === 0) {
                this.toast(this.str('ai_export_ok'));
                return;
            }
            const file = fs.openSync(uris[0], fs.OpenMode.WRITE_ONLY | fs.OpenMode.TRUNC);
            fs.writeSync(file.fd, content);
            fs.closeSync(file);
            this.toast(this.context().resourceManager.getStringByNameSync('ai_exported_to', uris[0]));
        }
        catch (error) {
            this.toast(this.str('ai_export_ok'));
        }
    }
    // a2.H3()：复制全文
    private async copyFull(id: string): Promise<void> {
        const m = await this.store.message(id);
        if (m === null || m.content === '') {
            return;
        }
        const data = pasteboard.createData(pasteboard.MIMETYPE_TEXT_PLAIN, this.displayText(m));
        pasteboard.getSystemPasteboard().setData(data);
        this.toast(this.str('ai_copied'));
    }
    // a2.M3()：预览
    private async openPreview(id: string): Promise<void> {
        const m = await this.store.message(id);
        if (m === null || m.content === '') {
            return;
        }
        let text = '';
        if (m.reasoning === '') {
            text = m.content.trim();
        }
        else {
            text = `> ${m.reasoning.trim().split('\n').join('\n> ')}\n\n${m.content.trim()}`;
        }
        this.previewText = text;
        this.previewMarkdown = true;
        this.previewVisible = true;
        this.swipeEnabled = false;
    }
    private closePreview(): void {
        this.previewVisible = false;
        this.swipeEnabled = true;
    }
    // a2.O3()/x3()：选择模型
    private openModelSelect(): void {
        const list = this.modelList();
        if (list === null || list.length === 0) {
            this.onOpenSettings();
            return;
        }
        if (list.length === 1) {
            return;
        }
        this.modelSheetVisible = true;
    }
    private pickModel(model: string): void {
        this.modelSheetVisible = false;
        this.settings.setAiModel(model);
        this.toast(model);
    }
    // ----- r2：多选 -----
    private enterMultiSelect(id: string): void {
        this.multiSelect = true;
        this.selectedIds = new Set<string>();
        this.selectedIds.add(id);
        this.w0();
    }
    private exitMultiSelect(): void {
        this.multiSelect = false;
        this.selectedIds = new Set<string>();
        this.w0();
    }
    private toggleSelected(id: string): void {
        if (this.selectedIds.has(id)) {
            this.selectedIds.delete(id);
        }
        else {
            this.selectedIds.add(id);
        }
        if (this.selectedIds.size === 0) {
            this.multiSelect = false;
        }
        this.w0();
    }
    private rowClick(t: AiThread): void {
        if (!this.multiSelect) {
            this.t0(t.id);
            this.page = 1;
            return;
        }
        this.toggleSelected(t.id);
    }
    // r2.s3()：删除确认
    private confirmDeleteSelected(): void {
        const ids: string[] = [];
        this.selectedIds.forEach((id: string) => {
            ids.push(id);
        });
        if (ids.length === 0) {
            return;
        }
        const rm = this.context().resourceManager;
        const message = ids.length === 1
            ? rm.getStringByNameSync('ai_confirm_delete_item', this.selectedName(ids[0]))
            : rm.getStringByNameSync('ai_confirm_delete_items', ids.length);
        showViaConfirm(this.getUIContext(), {
            title: this.str('ai_delete'),
            message: message,
            primaryButton: {
                value: this.str('ai_cancel'),
                action: (): void => { }
            },
            secondaryButton: {
                value: this.str('ai_ok'),
                action: (): void => {
                    this.deleteThreads(ids);
                    this.multiSelect = false;
                    this.selectedIds = new Set<string>();
                }
            }
        });
    }
    private selectedName(id: string): string {
        for (let i = 0; i < this.threadRows.length; i++) {
            if (this.threadRows[i].thread.id === id) {
                return this.threadRows[i].thread.name;
            }
        }
        return '';
    }
    // a2.G3()：清空消息确认
    private confirmClear(): void {
        showViaConfirm(this.getUIContext(), {
            title: this.str('ai_clear_messages'),
            message: this.str('ai_confirm_clear'),
            primaryButton: {
                value: this.str('ai_cancel'),
                action: (): void => { }
            },
            secondaryButton: {
                value: this.str('ai_ok'),
                action: (): void => {
                    this.clearMessages();
                }
            }
        });
    }
    // a2.I3()：删除单条确认
    private confirmDeleteMsg(id: string, preview: string): void {
        const rm = this.context().resourceManager;
        showViaConfirm(this.getUIContext(), {
            title: this.str('ai_delete'),
            message: rm.getStringByNameSync('ai_confirm_delete_item', truncate(preview, 50).split('\n').join(' ')),
            primaryButton: {
                value: this.str('ai_cancel'),
                action: (): void => { }
            },
            secondaryButton: {
                value: this.str('ai_ok'),
                action: (): void => {
                    this.deleteMessage(id);
                }
            }
        });
    }
    // ----- 返回路由（g.onBackPressed → C0.J(page)）-----
    private panelBack(): boolean {
        if (this.page === 1) {
            if (this.previewVisible) {
                this.closePreview();
                return true;
            }
            this.onClose();
            return true;
        }
        if (this.page === 0) {
            if (this.multiSelect) {
                this.exitMultiSelect();
                return true;
            }
            this.onClose();
            return true;
        }
        return false;
    }
    private str(name: string): string {
        return this.context().resourceManager.getStringByNameSync(name);
    }
    private context(): Context {
        return this.getUIContext().getHostContext() as Context;
    }
    private toast(msg: string): void {
        this.getUIContext().getPromptAction().showToast({ message: msg, duration: 2000 });
    }
    // ================= UI =================
    pageThreads(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.height('100%');
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 工具栏（r2.C1 linearLayout2）
            Row.create();
            // 工具栏（r2.C1 linearLayout2）
            Row.width('100%');
            // 工具栏（r2.C1 linearLayout2）
            Row.padding({ left: 7, right: 7, top: 7, bottom: 7 });
            // 工具栏（r2.C1 linearLayout2）
            Row.alignItems(VerticalAlign.Center);
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.multiSelect) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Row.create();
                        Row.width(40);
                        Row.height(40);
                        Row.justifyContent(FlexAlign.Center);
                    }, Row);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        __Common__.create();
                        __Common__.onClick(() => {
                            this.exitMultiSelect();
                        });
                    }, __Common__);
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new ViaIcon(this, { icon: { "id": 16777992, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 24, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/AiPanel.ets", line: 931, col: 13 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        icon: { "id": 16777992, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                        iconSize: 24,
                                        iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                    icon: { "id": 16777992, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 24, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                });
                            }
                        }, { name: "ViaIcon" });
                    }
                    __Common__.pop();
                    Row.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(this.multiSelect ? `${this.selectedIds.size}` : this.str('ai_all_topics'));
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
            Text.layoutWeight(1);
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (!this.multiSelect) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Row.create();
                        Row.width(40);
                        Row.height(40);
                        Row.justifyContent(FlexAlign.Center);
                        Row.margin({ left: 3 });
                    }, Row);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        __Common__.create();
                        __Common__.onClick(() => {
                            this.onOpenSettings();
                        });
                    }, __Common__);
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new ViaIcon(this, { icon: { "id": 16777960, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 24, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/AiPanel.ets", line: 949, col: 13 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        icon: { "id": 16777960, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                        iconSize: 24,
                                        iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                    icon: { "id": 16777960, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 24, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                });
                            }
                        }, { name: "ViaIcon" });
                    }
                    __Common__.pop();
                    Row.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width(40);
            Row.height(40);
            Row.justifyContent(FlexAlign.Center);
            Row.margin({ left: 3 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.multiSelect) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        __Common__.create();
                        __Common__.accessibilityText({ "id": 16777355, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        __Common__.onClick(() => {
                            this.confirmDeleteSelected();
                        });
                    }, __Common__);
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new 
                                // 多选态：删除（b9/r2:87 描述 f14215x→x「删除」）
                                ViaIcon(this, { icon: { "id": 16777957, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 24, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/AiPanel.ets", line: 962, col: 13 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        icon: { "id": 16777957, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                        iconSize: 24,
                                        iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                    icon: { "id": 16777957, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 24, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                });
                            }
                        }, { name: "ViaIcon" });
                    }
                    __Common__.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        __Common__.create();
                        __Common__.accessibilityText({ "id": 16777258, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        __Common__.onClick(() => {
                            this.t0('');
                            this.page = 1;
                        });
                    }, __Common__);
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new 
                                // 新建主题（b9/r2:87 描述 H8→o7「新主题」）
                                ViaIcon(this, { icon: { "id": 16777972, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 24, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/AiPanel.ets", line: 969, col: 13 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        icon: { "id": 16777972, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                        iconSize: 24,
                                        iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                    icon: { "id": 16777972, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 24, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                });
                            }
                        }, { name: "ViaIcon" });
                    }
                    __Common__.pop();
                });
            }
        }, If);
        If.pop();
        Row.pop();
        // 工具栏（r2.C1 linearLayout2）
        Row.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            // 主题列表（c9.y 行）
            if (this.threadRows.length > 0) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        List.create();
                        List.width('100%');
                        List.layoutWeight(1);
                        List.scrollBar(BarState.Off);
                    }, List);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        ForEach.create();
                        const forEachItemGenFunction = _item => {
                            const row = _item;
                            {
                                const itemCreation = (elmtId, isInitialRender) => {
                                    ViewStackProcessor.StartGetAccessRecordingFor(elmtId);
                                    ListItem.create(deepRenderFunction, true);
                                    if (!isInitialRender) {
                                        ListItem.pop();
                                    }
                                    ViewStackProcessor.StopGetAccessRecording();
                                };
                                const itemCreation2 = (elmtId, isInitialRender) => {
                                    ListItem.create(deepRenderFunction, true);
                                };
                                const deepRenderFunction = (elmtId, isInitialRender) => {
                                    itemCreation(elmtId, isInitialRender);
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        Row.create();
                                        Row.width('100%');
                                        Row.padding({ left: 12, right: 16, top: 10, bottom: 10 });
                                        Row.alignItems(VerticalAlign.Center);
                                        Row.backgroundColor(row.selected ? { "id": 16777892, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : Color.Transparent);
                                        Row.onClick(() => {
                                            this.rowClick(row.thread);
                                        });
                                        globalThis.Gesture.create(GesturePriority.Low);
                                        LongPressGesture.create();
                                        LongPressGesture.onAction(() => {
                                            if (!this.multiSelect) {
                                                this.enterMultiSelect(row.thread.id);
                                            }
                                        });
                                        LongPressGesture.pop();
                                        globalThis.Gesture.pop();
                                    }, Row);
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        __Common__.create();
                                        __Common__.margin({ left: 3, right: 13 });
                                    }, __Common__);
                                    {
                                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                                            if (isInitialRender) {
                                                let componentCall = new ViaIcon(this, { icon: { "id": 16777961, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 20, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/AiPanel.ets", line: 992, col: 17 });
                                                ViewV2.create(componentCall);
                                                let paramsLambda = () => {
                                                    return {
                                                        icon: { "id": 16777961, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                                        iconSize: 20,
                                                        iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                                    };
                                                };
                                                componentCall.paramsGenerator_ = paramsLambda;
                                            }
                                            else {
                                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                                    icon: { "id": 16777961, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 20, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                                });
                                            }
                                        }, { name: "ViaIcon" });
                                    }
                                    __Common__.pop();
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        Column.create();
                                        Column.layoutWeight(1);
                                        Column.alignItems(HorizontalAlign.Start);
                                    }, Column);
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        Row.create();
                                        Row.width('100%');
                                    }, Row);
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        Text.create(row.title);
                                        Text.fontSize(14);
                                        Text.fontWeight(FontWeight.Bold);
                                        Text.fontColor({ "id": 16777890, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                        Text.maxLines(1);
                                        Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                                        Text.layoutWeight(1);
                                    }, Text);
                                    Text.pop();
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        Text.create(row.time);
                                        Text.fontSize(11);
                                        Text.fontColor({ "id": 16777890, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                        Text.margin({ left: 8 });
                                    }, Text);
                                    Text.pop();
                                    Row.pop();
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        Text.create(row.preview);
                                        Text.fontSize(12);
                                        Text.fontColor({ "id": 16777890, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                        Text.maxLines(1);
                                        Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                                        Text.margin({ top: 2 });
                                    }, Text);
                                    Text.pop();
                                    Column.pop();
                                    Row.pop();
                                    ListItem.pop();
                                };
                                this.observeComponentCreation2(itemCreation2, ListItem);
                                ListItem.pop();
                            }
                        };
                        this.forEachUpdateFunction(elmtId, this.threadRows, forEachItemGenFunction, (row: ThreadDisplay) => `${row.thread.id}_${row.selected}_${row.time}`, false, false);
                    }, ForEach);
                    ForEach.pop();
                    List.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        // r3.b()/r3.e()：空态
                        Column.create();
                        // r3.b()/r3.e()：空态
                        Column.width('100%');
                        // r3.b()/r3.e()：空态
                        Column.layoutWeight(1);
                        // r3.b()/r3.e()：空态
                        Column.justifyContent(FlexAlign.Center);
                    }, Column);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create('¯\\_(ツ)_/¯');
                        Text.fontSize(22);
                        Text.fontColor({ "id": 16777890, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    }, Text);
                    Text.pop();
                    // r3.b()/r3.e()：空态
                    Column.pop();
                });
            }
        }, If);
        If.pop();
        Column.pop();
    }
    pageChat(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.height('100%');
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 工具栏（a2.C1 linearLayout）
            Row.create();
            // 工具栏（a2.C1 linearLayout）
            Row.width('100%');
            // 工具栏（a2.C1 linearLayout）
            Row.padding({ left: 7, right: 7, top: 7, bottom: 7 });
            // 工具栏（a2.C1 linearLayout）
            Row.alignItems(VerticalAlign.Center);
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width(40);
            Row.height(40);
            Row.justifyContent(FlexAlign.Center);
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            __Common__.create();
            __Common__.onClick(() => {
                this.page = 0;
            });
        }, __Common__);
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new ViaIcon(this, { icon: { "id": 16777974, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 24, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/AiPanel.ets", line: 1059, col: 11 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            icon: { "id": 16777974, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            iconSize: 24,
                            iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        icon: { "id": 16777974, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 24, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                    });
                }
            }, { name: "ViaIcon" });
        }
        __Common__.pop();
        Row.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(this.titleText === '' ? this.str('ai_new_topic') : this.titleText);
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.maxLines(1);
            Text.textOverflow({ overflow: TextOverflow.Ellipsis });
            Text.layoutWeight(1);
            Text.margin({ left: 3, right: 16 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width(40);
            Row.height(40);
            Row.justifyContent(FlexAlign.Center);
            Row.margin({ left: 3 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            __Common__.create();
            __Common__.bindMenu({ builder: this.overflowMenu.bind(this) });
        }, __Common__);
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new ViaIcon(this, { icon: { "id": 16777958, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 24, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/AiPanel.ets", line: 1076, col: 11 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            icon: { "id": 16777958, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            iconSize: 24,
                            iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        icon: { "id": 16777958, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 24, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                    });
                }
            }, { name: "ViaIcon" });
        }
        __Common__.pop();
        Row.pop();
        // 工具栏（a2.C1 linearLayout）
        Row.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            // 消息列表（a2.f1927n0）
            if (this.msgs.length > 0) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        List.create({ scroller: this.scroller });
                        List.width('100%');
                        List.layoutWeight(1);
                        List.scrollBar(BarState.Off);
                        List.padding({ bottom: 4 });
                    }, List);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        ForEach.create();
                        const forEachItemGenFunction = _item => {
                            const m = _item;
                            {
                                const itemCreation = (elmtId, isInitialRender) => {
                                    ViewStackProcessor.StartGetAccessRecordingFor(elmtId);
                                    ListItem.create(deepRenderFunction, true);
                                    if (!isInitialRender) {
                                        ListItem.pop();
                                    }
                                    ViewStackProcessor.StopGetAccessRecording();
                                };
                                const itemCreation2 = (elmtId, isInitialRender) => {
                                    ListItem.create(deepRenderFunction, true);
                                };
                                const deepRenderFunction = (elmtId, isInitialRender) => {
                                    itemCreation(elmtId, isInitialRender);
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        If.create();
                                        if (m.isUser) {
                                            this.ifElseBranchUpdateFunction(0, () => {
                                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                                    // c9.g0：用户气泡
                                                    Column.create();
                                                    // c9.g0：用户气泡
                                                    Column.width('100%');
                                                    // c9.g0：用户气泡
                                                    Column.padding({ left: 16, right: 16, top: 8, bottom: 8 });
                                                    // c9.g0：用户气泡
                                                    Column.alignItems(HorizontalAlign.End);
                                                }, Column);
                                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                                    Text.create(m.text);
                                                    Text.fontSize(14);
                                                    Text.fontColor(Color.White);
                                                    Text.padding(8);
                                                    Text.backgroundColor({ "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                                    Text.borderRadius(18);
                                                    Text.constraintSize({ maxWidth: '82%' });
                                                }, Text);
                                                Text.pop();
                                                // c9.g0：用户气泡
                                                Column.pop();
                                            });
                                        }
                                        else {
                                            this.ifElseBranchUpdateFunction(1, () => {
                                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                                    // c9.l：助手气泡
                                                    Column.create();
                                                    // c9.l：助手气泡
                                                    Column.width('100%');
                                                    // c9.l：助手气泡
                                                    Column.padding({ left: 16, right: 16, top: 8, bottom: 8 });
                                                    // c9.l：助手气泡
                                                    Column.alignItems(HorizontalAlign.Start);
                                                    // c9.l：助手气泡
                                                    Column.bindContextMenu({ builder: () => {
                                                            this.msgMenu.call(this, m);
                                                        } }, ResponseType.LongPress);
                                                }, Column);
                                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                                    Text.create(this.str('ai_assistant').toUpperCase());
                                                    Text.fontSize(11);
                                                    Text.fontWeight(FontWeight.Bold);
                                                    Text.fontColor({ "id": 16777890, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                                    Text.margin({ bottom: 4 });
                                                }, Text);
                                                Text.pop();
                                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                                    Text.create(m.text);
                                                    Text.fontSize(14);
                                                    Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                                    Text.padding(8);
                                                    Text.backgroundColor('#15808080');
                                                    Text.borderRadius(18);
                                                    Text.constraintSize({ maxWidth: '82%' });
                                                }, Text);
                                                Text.pop();
                                                // c9.l：助手气泡
                                                Column.pop();
                                            });
                                        }
                                    }, If);
                                    If.pop();
                                    ListItem.pop();
                                };
                                this.observeComponentCreation2(itemCreation2, ListItem);
                                ListItem.pop();
                            }
                        };
                        this.forEachUpdateFunction(elmtId, this.msgs, forEachItemGenFunction, (m: MsgDisplay) => `${m.id}_${m.text.length}`, false, false);
                    }, ForEach);
                    ForEach.pop();
                    List.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        // a2.f1934u0 + r3.e()：空态
                        Column.create();
                        // a2.f1934u0 + r3.e()：空态
                        Column.width('100%');
                        // a2.f1934u0 + r3.e()：空态
                        Column.layoutWeight(1);
                        // a2.f1934u0 + r3.e()：空态
                        Column.justifyContent(FlexAlign.Center);
                    }, Column);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create('¯\\_(ツ)_/¯');
                        Text.fontSize(22);
                        Text.fontColor({ "id": 16777890, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                    }, Text);
                    Text.pop();
                    // a2.f1934u0 + r3.e()：空态
                    Column.pop();
                });
            }
        }, If);
        If.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            // chips 行（a2.f1929p0）
            if (this.chips.length > 0) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Scroll.create();
                        Scroll.scrollable(ScrollDirection.Horizontal);
                        Scroll.scrollBar(BarState.Off);
                        Scroll.width('100%');
                    }, Scroll);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Row.create({ space: 4 });
                        Row.padding({ left: 12, right: 12, top: 8, bottom: 8 });
                    }, Row);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        ForEach.create();
                        const forEachItemGenFunction = _item => {
                            const c = _item;
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Text.create(c.label);
                                Text.fontSize(12);
                                Text.fontColor(c.selected ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                Text.maxLines(1);
                                Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                                Text.constraintSize({ maxWidth: 96 });
                                Text.padding({ left: 12, right: 12, top: 6, bottom: 6 });
                                Text.borderRadius(18);
                                Text.border({ width: 1, color: c.selected ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777892, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
                                Text.onClick(() => {
                                    if (!c.selected) {
                                        this.selectChip(c.id);
                                    }
                                });
                            }, Text);
                            Text.pop();
                        };
                        this.forEachUpdateFunction(elmtId, this.chips, forEachItemGenFunction, (c: ChipDisplay) => `${c.id}_${c.selected}`, false, false);
                    }, ForEach);
                    ForEach.pop();
                    Row.pop();
                    Scroll.pop();
                });
            }
            // 附件 chip（c9.e）
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            // 附件 chip（c9.e）
            if (this.attachment !== null) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Scroll.create();
                        Scroll.scrollable(ScrollDirection.Horizontal);
                        Scroll.scrollBar(BarState.Off);
                        Scroll.width('100%');
                    }, Scroll);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Row.create();
                        Row.padding({ left: 12, right: 12 });
                    }, Row);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Row.create({ space: 4 });
                        Row.padding({ left: 8, right: 8, top: 6, bottom: 6 });
                        Row.borderRadius(18);
                        Row.border({ width: 1, color: { "id": 16777892, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
                    }, Row);
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new ViaIcon(this, { icon: { "id": 16778024, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 16, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/AiPanel.ets", line: 1180, col: 15 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        icon: { "id": 16778024, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                        iconSize: 16,
                                        iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                    icon: { "id": 16778024, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 16, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                });
                            }
                        }, { name: "ViaIcon" });
                    }
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create(this.attachment.title === '' ? this.attachment.url : this.attachment.title);
                        Text.fontSize(12);
                        Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.maxLines(1);
                        Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                        Text.constraintSize({ minWidth: 0, maxWidth: 120 });
                    }, Text);
                    Text.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        __Common__.create();
                        __Common__.onClick(() => {
                            this.attachment = null;
                            this.v0();
                        });
                    }, __Common__);
                    {
                        this.observeComponentCreation2((elmtId, isInitialRender) => {
                            if (isInitialRender) {
                                let componentCall = new ViaIcon(this, { icon: { "id": 16777992, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 16, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/AiPanel.ets", line: 1187, col: 15 });
                                ViewV2.create(componentCall);
                                let paramsLambda = () => {
                                    return {
                                        icon: { "id": 16777992, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                        iconSize: 16,
                                        iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                    };
                                };
                                componentCall.paramsGenerator_ = paramsLambda;
                            }
                            else {
                                this.updateStateVarsOfChildByElmtId(elmtId, {
                                    icon: { "id": 16777992, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 16, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                                });
                            }
                        }, { name: "ViaIcon" });
                    }
                    __Common__.pop();
                    Row.pop();
                    Row.pop();
                    Scroll.pop();
                });
            }
            // 输入行（a2.f1931r0/f1932s0）
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // 输入行（a2.f1931r0/f1932s0）
            Row.create();
            // 输入行（a2.f1931r0/f1932s0）
            Row.width('100%');
            // 输入行（a2.f1931r0/f1932s0）
            Row.padding({ left: 8, right: 8 });
            // 输入行（a2.f1931r0/f1932s0）
            Row.margin({ bottom: 16 });
            // 输入行（a2.f1931r0/f1932s0）
            Row.borderRadius(18);
            // 输入行（a2.f1931r0/f1932s0）
            Row.border({ width: 2, color: { "id": 16777892, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
            // 输入行（a2.f1931r0/f1932s0）
            Row.alignItems(VerticalAlign.Center);
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            TextArea.create({ text: this.input, placeholder: this.str('ai_messages'), controller: this.inputController });
            TextArea.layoutWeight(1);
            TextArea.fontSize(14);
            TextArea.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextArea.placeholderColor({ "id": 16777890, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            TextArea.placeholderFont({ size: 14 });
            TextArea.maxLines(5);
            TextArea.padding({ left: 12, right: 12, top: 9, bottom: 9 });
            TextArea.backgroundColor(Color.Transparent);
            TextArea.border({ width: 0 });
            TextArea.onChange((value: string) => {
                this.input = value;
                this.sendVisible = value !== '' || this.busy;
            });
            TextArea.onFocus(() => {
                this.inputFocused = true;
                this.sendVisible = true;
            });
            TextArea.onBlur(() => {
                this.inputFocused = false;
                if (!this.busy && this.input === '') {
                    this.sendVisible = false;
                }
            });
        }, TextArea);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.sendVisible || this.busy) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        If.create();
                        if (this.busy) {
                            this.ifElseBranchUpdateFunction(0, () => {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    // S3(true)：停止（b9/a2:677 描述 ld→uy「停止」）
                                    Row.create();
                                    // S3(true)：停止（b9/a2:677 描述 ld→uy「停止」）
                                    Row.width(32);
                                    // S3(true)：停止（b9/a2:677 描述 ld→uy「停止」）
                                    Row.height(32);
                                    // S3(true)：停止（b9/a2:677 描述 ld→uy「停止」）
                                    Row.borderRadius(16);
                                    // S3(true)：停止（b9/a2:677 描述 ld→uy「停止」）
                                    Row.backgroundColor({ "id": 16777885, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                    // S3(true)：停止（b9/a2:677 描述 ld→uy「停止」）
                                    Row.justifyContent(FlexAlign.Center);
                                    // S3(true)：停止（b9/a2:677 描述 ld→uy「停止」）
                                    Row.margin({ left: 6, right: 6, top: 4, bottom: 4 });
                                    // S3(true)：停止（b9/a2:677 描述 ld→uy「停止」）
                                    Row.accessibilityText({ "id": 16777274, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                    // S3(true)：停止（b9/a2:677 描述 ld→uy「停止」）
                                    Row.onClick(() => {
                                        this.engine.stop();
                                    });
                                }, Row);
                                {
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        if (isInitialRender) {
                                            let componentCall = new ViaIcon(this, { icon: { "id": 16778007, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 20, iconColor: Color.White }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/AiPanel.ets", line: 1234, col: 15 });
                                            ViewV2.create(componentCall);
                                            let paramsLambda = () => {
                                                return {
                                                    icon: { "id": 16778007, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                                    iconSize: 20,
                                                    iconColor: Color.White
                                                };
                                            };
                                            componentCall.paramsGenerator_ = paramsLambda;
                                        }
                                        else {
                                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                                icon: { "id": 16778007, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 20, iconColor: Color.White
                                            });
                                        }
                                    }, { name: "ViaIcon" });
                                }
                                // S3(true)：停止（b9/a2:677 描述 ld→uy「停止」）
                                Row.pop();
                            });
                        }
                        else {
                            this.ifElseBranchUpdateFunction(1, () => {
                                this.observeComponentCreation2((elmtId, isInitialRender) => {
                                    // S3(false)：发送（b9/a2:681 描述 jc→td「发送」）
                                    Row.create();
                                    // S3(false)：发送（b9/a2:681 描述 jc→td「发送」）
                                    Row.width(32);
                                    // S3(false)：发送（b9/a2:681 描述 jc→td「发送」）
                                    Row.height(32);
                                    // S3(false)：发送（b9/a2:681 描述 jc→td「发送」）
                                    Row.borderRadius(16);
                                    // S3(false)：发送（b9/a2:681 描述 jc→td「发送」）
                                    Row.backgroundColor(this.input === '' ? { "id": 16777892, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                    // S3(false)：发送（b9/a2:681 描述 jc→td「发送」）
                                    Row.justifyContent(FlexAlign.Center);
                                    // S3(false)：发送（b9/a2:681 描述 jc→td「发送」）
                                    Row.margin({ left: 6, right: 6, top: 4, bottom: 4 });
                                    // S3(false)：发送（b9/a2:681 描述 jc→td「发送」）
                                    Row.accessibilityText({ "id": 16777272, "type": 10003, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                    // S3(false)：发送（b9/a2:681 描述 jc→td「发送」）
                                    Row.onClick(() => {
                                        this.send();
                                    });
                                }, Row);
                                {
                                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                                        if (isInitialRender) {
                                            let componentCall = new ViaIcon(this, { icon: { "id": 16777959, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 20, iconColor: Color.White }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/AiPanel.ets", line: 1249, col: 15 });
                                            ViewV2.create(componentCall);
                                            let paramsLambda = () => {
                                                return {
                                                    icon: { "id": 16777959, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                                                    iconSize: 20,
                                                    iconColor: Color.White
                                                };
                                            };
                                            componentCall.paramsGenerator_ = paramsLambda;
                                        }
                                        else {
                                            this.updateStateVarsOfChildByElmtId(elmtId, {
                                                icon: { "id": 16777959, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 20, iconColor: Color.White
                                            });
                                        }
                                    }, { name: "ViaIcon" });
                                }
                                // S3(false)：发送（b9/a2:681 描述 jc→td「发送」）
                                Row.pop();
                            });
                        }
                    }, If);
                    If.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        // 输入行（a2.f1931r0/f1932s0）
        Row.pop();
        Column.pop();
    }
    // a2.N3()：溢出菜单
    overflowMenu(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Menu.create();
        }, Menu);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.msgs.length > 0) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        MenuItem.create({
                            content: this.msgs.length > 0 ? this.currentModel() : this.str('ai_select_model')
                        });
                        MenuItem.contentFont({ size: 14 });
                        MenuItem.onClick(() => {
                            this.openModelSelect();
                        });
                    }, MenuItem);
                    MenuItem.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        MenuItem.create({ content: this.str('ai_export_chat') });
                        MenuItem.contentFont({ size: 14 });
                        MenuItem.onClick(() => {
                            this.exportChat();
                        });
                    }, MenuItem);
                    MenuItem.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        MenuItem.create({ content: this.str('ai_clear_messages') });
                        MenuItem.contentFont({ size: 14 });
                        MenuItem.onClick(() => {
                            this.confirmClear();
                        });
                    }, MenuItem);
                    MenuItem.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        MenuItem.create({ content: this.str('ai_select_model') });
                        MenuItem.contentFont({ size: 14 });
                        MenuItem.onClick(() => {
                            this.openModelSelect();
                        });
                    }, MenuItem);
                    MenuItem.pop();
                });
            }
        }, If);
        If.pop();
        Menu.pop();
    }
    // a2.P3()：消息长按菜单
    msgMenu(m: MsgDisplay, parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Menu.create();
        }, Menu);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            MenuItem.create({ content: this.str('ai_copy_full') });
            MenuItem.contentFont({ size: 14 });
            MenuItem.onClick(() => {
                this.copyFull(m.id);
            });
        }, MenuItem);
        MenuItem.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            MenuItem.create({ content: this.str('ai_preview') });
            MenuItem.contentFont({ size: 14 });
            MenuItem.onClick(() => {
                this.openPreview(m.id);
            });
        }, MenuItem);
        MenuItem.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            MenuItem.create({ content: this.str('ai_delete') });
            MenuItem.contentFont({ size: 14 });
            MenuItem.onClick(() => {
                this.confirmDeleteMsg(m.id, m.text);
            });
        }, MenuItem);
        MenuItem.pop();
        Menu.pop();
    }
    // q0：消息预览覆盖层
    previewLayer(parent = null) {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Column.create();
            Column.width('100%');
            Column.height('100%');
            Column.backgroundColor({ "id": 16777921, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        }, Column);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width('100%');
            Row.padding({ left: 7, right: 7, top: 7, bottom: 7 });
            Row.alignItems(VerticalAlign.Center);
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.width(40);
            Row.height(40);
            Row.justifyContent(FlexAlign.Center);
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            __Common__.create();
            __Common__.onClick(() => {
                this.closePreview();
            });
        }, __Common__);
        {
            this.observeComponentCreation2((elmtId, isInitialRender) => {
                if (isInitialRender) {
                    let componentCall = new ViaIcon(this, { icon: { "id": 16777974, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 24, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } }, undefined, elmtId, () => { }, { page: "entry/src/main/ets/components/AiPanel.ets", line: 1335, col: 11 });
                    ViewV2.create(componentCall);
                    let paramsLambda = () => {
                        return {
                            icon: { "id": 16777974, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" },
                            iconSize: 24,
                            iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                        };
                    };
                    componentCall.paramsGenerator_ = paramsLambda;
                }
                else {
                    this.updateStateVarsOfChildByElmtId(elmtId, {
                        icon: { "id": 16777974, "type": 20000, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }, iconSize: 24, iconColor: { "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" }
                    });
                }
            }, { name: "ViaIcon" });
        }
        __Common__.pop();
        Row.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(this.str('ai_messages'));
            Text.fontSize(16);
            Text.fontWeight(FontWeight.Bold);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.layoutWeight(1);
            Text.margin({ left: 3 });
        }, Text);
        Text.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Row.create();
            Row.height(40);
            Row.justifyContent(FlexAlign.Center);
            Row.padding({ left: 8, right: 8 });
        }, Row);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            if (this.previewMarkdown) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create(this.str('ai_plain_text'));
                        Text.fontSize(14);
                        Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.onClick(() => {
                            this.previewMarkdown = false;
                        });
                    }, Text);
                    Text.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create(this.str('ai_markdown'));
                        Text.fontSize(14);
                        Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.onClick(() => {
                            this.previewMarkdown = true;
                        });
                    }, Text);
                    Text.pop();
                });
            }
        }, If);
        If.pop();
        Row.pop();
        Row.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Scroll.create();
            Scroll.align(Alignment.Top);
            Scroll.layoutWeight(1);
            Scroll.scrollBar(BarState.Off);
        }, Scroll);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Text.create(this.previewText);
            Text.fontSize(14);
            Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
            Text.textSelectable(TextSelectableMode.SELECTABLE_FOCUSABLE);
            Text.width('100%');
            Text.padding(16);
        }, Text);
        Text.pop();
        Scroll.pop();
        Column.pop();
    }
    initialRender() {
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            Stack.create();
            Stack.width('100%');
            Stack.height('100%');
            Stack.backgroundColor({ "id": 16777921, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
        }, Stack);
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            // b9.g：ViewPager2 两页
            Swiper.create();
            // b9.g：ViewPager2 两页
            Swiper.index(this.page, newValue => { this.page = newValue; });
            // b9.g：ViewPager2 两页
            Swiper.indicator(false);
            // b9.g：ViewPager2 两页
            Swiper.loop(false);
            // b9.g：ViewPager2 两页
            Swiper.disableSwipe(!this.swipeEnabled);
            // b9.g：ViewPager2 两页
            Swiper.width('100%');
            // b9.g：ViewPager2 两页
            Swiper.height('100%');
        }, Swiper);
        this.pageThreads.bind(this)();
        this.pageChat.bind(this)();
        // b9.g：ViewPager2 两页
        Swiper.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            // q0 预览覆盖层
            if (this.previewVisible) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.previewLayer.bind(this)();
                });
            }
            // a2.O3()：选择模型（单选列表对话框）
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        this.observeComponentCreation2((elmtId, isInitialRender) => {
            If.create();
            // a2.O3()：选择模型（单选列表对话框）
            if (this.modelSheetVisible) {
                this.ifElseBranchUpdateFunction(0, () => {
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Column.create();
                        Column.width('100%');
                        Column.height('100%');
                        Column.position({ x: 0, y: 0 });
                    }, Column);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        // 遮罩
                        Column.create();
                        // 遮罩
                        Column.width('100%');
                        // 遮罩
                        Column.height('100%');
                        // 遮罩
                        Column.backgroundColor('#66000000');
                        // 遮罩
                        Column.onClick(() => {
                            this.modelSheetVisible = false;
                        });
                    }, Column);
                    // 遮罩
                    Column.pop();
                    Column.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Column.create();
                        Column.width(computeDialogWidthVp());
                        Column.padding({ top: 12, bottom: 12 });
                        Column.backgroundColor({ "id": 16777887, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Column.borderRadius(18);
                        Column.border({ width: 1, color: { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } });
                        Column.alignItems(HorizontalAlign.Center);
                    }, Column);
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        Text.create(this.str('ai_select_model'));
                        Text.fontSize(16);
                        Text.fontWeight(FontWeight.Bold);
                        Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                        Text.width('100%');
                        Text.padding({ left: 16, right: 16, top: 8, bottom: 8 });
                        Text.margin({ bottom: 6 });
                    }, Text);
                    Text.pop();
                    this.observeComponentCreation2((elmtId, isInitialRender) => {
                        ForEach.create();
                        const forEachItemGenFunction = _item => {
                            const model = _item;
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Row.create({ space: 24 });
                                Row.width('100%');
                                Row.padding({ left: 16, right: 16, top: 12, bottom: 12 });
                                Row.onClick(() => {
                                    this.pickModel(model);
                                });
                            }, Row);
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Circle.create({ width: 16, height: 16 });
                                Circle.fill(model === this.settings.aiModel ? { "id": 16777878, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" } : Color.Transparent);
                                Circle.stroke(model === this.settings.aiModel ? Color.Transparent : { "id": 16777888, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                Circle.strokeWidth(2);
                            }, Circle);
                            this.observeComponentCreation2((elmtId, isInitialRender) => {
                                Text.create(model);
                                Text.fontSize(14);
                                Text.fontColor({ "id": 16777893, "type": 10001, params: [], "bundleName": "cn.edu.whut.uia", "moduleName": "entry" });
                                Text.maxLines(1);
                                Text.textOverflow({ overflow: TextOverflow.Ellipsis });
                                Text.layoutWeight(1);
                            }, Text);
                            Text.pop();
                            Row.pop();
                        };
                        this.forEachUpdateFunction(elmtId, this.modelList(), forEachItemGenFunction, (model: string) => model, false, false);
                    }, ForEach);
                    ForEach.pop();
                    Column.pop();
                });
            }
            else {
                this.ifElseBranchUpdateFunction(1, () => {
                });
            }
        }, If);
        If.pop();
        Stack.pop();
    }
    public updateStateVars(params) {
        if (params === undefined) {
            return;
        }
        if ("initAttachment" in params) {
            this.updateParam("initAttachment", params.initAttachment);
        }
        if ("initThreadId" in params) {
            this.updateParam("initThreadId", params.initThreadId);
        }
    }
    rerender() {
        this.updateDirtyElements();
    }
}
