import type common from "@ohos:app.ability.common";
import fileIo from "@ohos:file.fs";
import type { BusinessError } from "@ohos:base";
import http from "@ohos:net.http";
import webview from "@ohos:web.webview";
import util from "@ohos:util";
import type { TabItem } from './Types';
import type { TabStore } from './TabStore';
import { AppSettings } from "@normalized:N&&&entry/src/main/ets/common/Settings&";
// 原版 na.i2()（c8/na.java:1542-1558）：
//   URL 为空 → toast「仅支持 "http" 或 "https" 开头的网址」（M1）；
//   SDK < 21 → 取 document.documentElement.outerHTML，以纯文本写进新窗口 body.innerText；
//   SDK >= 21 → 新标签加载 "view-source:" + 原 URL。
//
// 关键：现代原版走 SDK >= 21 的 view-source: 分支，Chromium 会**重新发一次请求取原始响应体**
// 并交给内核渲染——不是读取渲染后的 DOM。因此本端的主路径也必须是「重新抓取原始 HTML」：
//   1. 用与 Web 视图一致的 UA + Cookie 重新 GET 页面，取原始响应体（保留服务端原始空白与注释）；
//   2. 抓取失败或非 http(s)（file:// / 离线页等）时，回退到 outerHTML 快照（对应原版 SDK<21 兜底）；
//   3. 渲染按内核 view-source 的表现复刻：左侧行号、等宽字体、语法高亮、按标签嵌套缩进，
//      明亮/暗黑两套配色。
//
// 渲染用「按行状态机」而非结构化切词：脚本/样式正文里常带尖括号字符串，
// 一旦被当成标签，行包装就会被撕开，整段漏成无行号的裸文本。
const TAG_LIGHT: string = '#881280';
const TAG_DARK: string = '#569cd6';
const ATTR_LIGHT: string = '#994500';
const ATTR_DARK: string = '#9cdcfe';
const VALUE_LIGHT: string = '#1a1aa6';
const VALUE_DARK: string = '#ce9178';
const COMMENT_LIGHT: string = '#236e25';
const COMMENT_DARK: string = '#6a9955';
const LINENO_LIGHT: string = '#999999';
const LINENO_DARK: string = '#6e7681';
// 着色上限：超出只做缩进与转义，避免超大页面卡住 JS 线程
const HIGHLIGHT_LIMIT: number = 3145728;
const INDENT_UNIT: string = '  ';
const VOID_TAGS: string[] = ['area', 'base', 'br', 'col', 'embed', 'hr', 'img', 'input',
    'link', 'meta', 'param', 'source', 'track', 'wbr'];
const SELF_CLOSING_SIBLINGS: string[] = ['li', 'p', 'dt', 'dd', 'option', 'optgroup', 'tr', 'td', 'th',
    'thead', 'tbody', 'tfoot', 'colgroup', 'rt', 'rp'];
const P_CLOSERS: string[] = ['address', 'article', 'aside', 'blockquote', 'div', 'dl', 'fieldset',
    'figure', 'footer', 'form', 'h1', 'h2', 'h3', 'h4', 'h5', 'h6', 'header', 'hr', 'main', 'nav',
    'ol', 'p', 'pre', 'section', 'table', 'ul'];
const CELL_TAGS: string[] = ['td', 'th'];
function sourcePageHead(dark: boolean): string {
    const bg: string = dark ? '#000000' : '#ffffff';
    const fg: string = dark ? '#dddddd' : '#666666';
    const lineNo: string = dark ? LINENO_DARK : LINENO_LIGHT;
    return '<html><head><meta charset="utf-8">' +
        `<meta name="color-scheme" content="${dark ? 'dark' : 'light'}">` +
        '<meta name="viewport" content="width=device-width, initial-scale=1, user-scalable=no, minimal-ui">' +
        '<title>Source</title>' +
        '<style type="text/css">* {padding: 0; margin: 0}' +
        ` html, body{background-color: ${bg};color: ${fg}}` +
        // 内核 view-source：正文等宽字体，行高 1.4，内边距 5px 10px
        ' body{padding: 5px 10px;line-height: 1.4;' +
        ' font-family: monospace, "Courier New", Menlo, Consolas, "HarmonyOS Sans SC", sans-serif;' +
        ' font-size: 13px}' +
        ' .l{display: flex; align-items: flex-start}' +
        ` .n{flex: 0 0 auto; min-width: 2.5em; padding-right: .8em; text-align: right;` +
        ` color: ${lineNo}; user-select: none; -webkit-user-select: none}` +
        ' .c{flex: 1 1 auto; min-width: 0; white-space: pre-wrap; word-break: break-all}' +
        '</style></head><body>';
}
// runJavaScript 回调把字符串按 JSON 序列化回传（首尾引号 + \u003c 之类转义）
function normalizeSource(result: string): string {
    const trimmed: string = result.trim();
    if (trimmed.length >= 2 && trimmed.charAt(0) === '"' && trimmed.charAt(trimmed.length - 1) === '"') {
        try {
            const parsed: string = JSON.parse(trimmed) as string;
            if (typeof parsed === 'string') {
                return parsed;
            }
        }
        catch (error) {
            // 落到手工反转义
        }
    }
    if (trimmed.indexOf('\\') === -1) {
        return result;
    }
    return trimmed
        .replace(/\\u([0-9a-fA-F]{4})/g, (match: string, hex: string): string => String.fromCharCode(parseInt(hex, 16)))
        .replace(/\\n/g, '\n')
        .replace(/\\r/g, '\r')
        .replace(/\\t/g, '\t')
        .replace(/\\"/g, '"')
        .replace(/\\\\/g, '\\');
}
function escapeHtml(text: string): string {
    return text.replace(/&/g, '&amp;')
        .replace(/</g, '&lt;')
        .replace(/>/g, '&gt;')
        .replace(/"/g, '&quot;');
}
function colorSpan(color: string, text: string, colored: boolean): string {
    if (text === '') {
        return '';
    }
    if (!colored) {
        return escapeHtml(text);
    }
    return `<span style="color:${color}">${escapeHtml(text)}</span>`;
}
function tagNameAt(line: string, from: number): string {
    let end: number = from;
    while (end < line.length) {
        const ch: string = line.charAt(end);
        const isName: boolean = (ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z') ||
            (ch >= '0' && ch <= '9') || ch === '-' || ch === '_' || ch === ':' || ch === '.';
        if (!isName) {
            break;
        }
        end++;
    }
    return line.substring(from, end).toLowerCase();
}
// 原始响应体本来就是多行；outerHTML 快照通常单行，需要按标签边界补换行
function ensureLineBreaks(source: string): string {
    if (source.indexOf('\n') !== -1) {
        return source;
    }
    return source.replace(/>\s*</g, '>\n<');
}
class ViewSourceRenderer {
    private dark: boolean = false;
    private colored: boolean = true;
    private stack: string[] = [];
    private inComment: boolean = false;
    private inRaw: boolean = false;
    private rawTag: string = '';
    private out: string[] = [];
    constructor(dark: boolean, colored: boolean) {
        this.dark = dark;
        this.colored = colored;
    }
    private tagColor(): string {
        return this.dark ? TAG_DARK : TAG_LIGHT;
    }
    private attrColor(): string {
        return this.dark ? ATTR_DARK : ATTR_LIGHT;
    }
    private valueColor(): string {
        return this.dark ? VALUE_DARK : VALUE_LIGHT;
    }
    private commentColor(): string {
        return this.dark ? COMMENT_DARK : COMMENT_LIGHT;
    }
    // HTML 允许省略 </p></li></td> 等，未补偿会让缩进无限加深
    private implicitPop(incoming: string): void {
        let guard: number = 0;
        while (this.stack.length > 0 && guard < 64) {
            guard++;
            const top: string = this.stack[this.stack.length - 1];
            let pop: boolean = false;
            if (top === incoming && SELF_CLOSING_SIBLINGS.indexOf(incoming) !== -1) {
                pop = true;
            }
            if (P_CLOSERS.indexOf(incoming) !== -1 && top === 'p') {
                pop = true;
            }
            if ((incoming === 'td' || incoming === 'th') && (top === 'td' || top === 'th')) {
                pop = true;
            }
            if (incoming === 'tr' && (top === 'td' || top === 'th' || top === 'tr')) {
                pop = true;
            }
            if ((incoming === 'tbody' || incoming === 'tfoot' || incoming === 'thead') &&
                (CELL_TAGS.indexOf(top) !== -1 || top === 'tr')) {
                pop = true;
            }
            if (!pop) {
                break;
            }
            this.stack.pop();
        }
    }
    private popTo(name: string): void {
        for (let k = this.stack.length - 1; k >= 0; k--) {
            if (this.stack[k] === name) {
                while (this.stack.length > k) {
                    this.stack.pop();
                }
                return;
            }
        }
    }
    private highlightTag(chunk: string): string {
        if (!this.colored) {
            return escapeHtml(chunk);
        }
        const tagColor: string = this.tagColor();
        const attrColor: string = this.attrColor();
        const valueColor: string = this.valueColor();
        const pattern: RegExp = /(<\s*\/?)([a-zA-Z][\w:.-]*)|([a-zA-Z_:][\w:.-]*)(?=\s*=)|("[^"]*"|'[^']*')/g;
        return chunk.replace(pattern, (match: string, open: string, name: string, attr: string, value: string): string => {
            if (name !== undefined && name !== null && name !== '') {
                return `${escapeHtml(open === undefined ? '' : open)}${colorSpan(tagColor, name, this.colored)}`;
            }
            if (attr !== undefined && attr !== null && attr !== '') {
                return colorSpan(attrColor, attr, this.colored);
            }
            if (value !== undefined && value !== null && value !== '') {
                return colorSpan(valueColor, value, this.colored);
            }
            return escapeHtml(match);
        });
    }
    private scanMarkup(line: string): string {
        let out: string = '';
        let i: number = 0;
        while (i < line.length) {
            const lt: number = line.indexOf('<', i);
            if (lt === -1) {
                out += escapeHtml(line.substring(i));
                break;
            }
            if (lt > i) {
                out += escapeHtml(line.substring(i, lt));
            }
            if (line.startsWith('<!--', lt)) {
                const end: number = line.indexOf('-->', lt + 4);
                if (end === -1) {
                    this.inComment = true;
                    out += colorSpan(this.commentColor(), line.substring(lt), this.colored);
                    return out;
                }
                out += colorSpan(this.commentColor(), line.substring(lt, end + 3), this.colored);
                i = end + 3;
                continue;
            }
            let j: number = lt + 1;
            let quote: string = '';
            while (j < line.length) {
                const ch: string = line.charAt(j);
                if (quote !== '') {
                    if (ch === quote) {
                        quote = '';
                    }
                }
                else if (ch === '"' || ch === '\'') {
                    quote = ch;
                }
                else if (ch === '>') {
                    j++;
                    break;
                }
                j++;
            }
            const raw: string = line.substring(lt, j);
            out += this.highlightTag(raw);
            this.trackTag(raw);
            i = j;
        }
        return out;
    }
    private trackTag(raw: string): void {
        if (raw.startsWith('<!') || raw.startsWith('<?')) {
            return;
        }
        if (raw.startsWith('</')) {
            this.popTo(tagNameAt(raw, 2));
            return;
        }
        const name: string = tagNameAt(raw, 1);
        if (name === '' || VOID_TAGS.indexOf(name) !== -1 || raw.endsWith('/>')) {
            return;
        }
        this.implicitPop(name);
        this.stack.push(name);
        if (name === 'script' || name === 'style') {
            this.inRaw = true;
            this.rawTag = name;
        }
    }
    addLine(line: string): void {
        const text: string = line.replace(/\r$/, '');
        const startDepth: number = this.stack.length;
        const trimmed: string = text.replace(/^\s+/, '');
        // 本行是否整行属于 script/style 正文或注释内部（结束行不算，结束行按标签行缩进）
        let rawWholeLine: boolean = false;
        let body: string = '';
        if (this.inRaw) {
            const end: number = text.toLowerCase().indexOf(`</${this.rawTag}`);
            if (end === -1) {
                body = escapeHtml(text);
                rawWholeLine = true;
            }
            else {
                body = escapeHtml(text.substring(0, end)) + this.scanMarkup(text.substring(end));
                this.inRaw = false;
                this.rawTag = '';
            }
        }
        else if (this.inComment) {
            const end: number = text.indexOf('-->');
            if (end === -1) {
                body = colorSpan(this.commentColor(), text, this.colored);
                rawWholeLine = true;
            }
            else {
                body = colorSpan(this.commentColor(), text.substring(0, end + 3), this.colored) +
                    this.scanMarkup(text.substring(end + 3));
                this.inComment = false;
            }
        }
        else {
            body = this.scanMarkup(text);
        }
        // 正文行保留原始空白；其余按嵌套层级缩进，闭标签对齐到它对应的开标签层级
        let depthUsed: number = startDepth;
        if (!rawWholeLine && trimmed.startsWith('</')) {
            depthUsed = this.stack.length;
        }
        const indent: string = rawWholeLine ? '' : (depthUsed > 0 ? INDENT_UNIT.repeat(depthUsed) : '');
        const content: string = body === '' ? '' : indent + body;
        const lineNo: number = this.out.length + 1;
        this.out.push(`<div class="l"><span class="n">${lineNo}</span><span class="c">${content}</span></div>`);
    }
    result(): string {
        return this.out.join('');
    }
}
function charsetOf(contentType: string): string {
    const upper: string = contentType.toUpperCase();
    const idx: number = upper.indexOf('CHARSET=');
    if (idx < 0) {
        return 'utf-8';
    }
    const start: number = idx + 8;
    let end: number = upper.indexOf(';', start);
    if (end < 0) {
        end = upper.length;
    }
    const cs: string = contentType.substring(start, end).trim().replace(/["']/g, '');
    return cs === '' ? 'utf-8' : cs;
}
function decodeBody(buffer: ArrayBuffer, contentType: string): string {
    const bytes: Uint8Array = new Uint8Array(buffer);
    const cs: string = charsetOf(contentType);
    try {
        return util.TextDecoder.create(cs).decodeToString(bytes);
    }
    catch (error) {
        try {
            return util.TextDecoder.create('utf-8').decodeToString(bytes);
        }
        catch (innerError) {
            return '';
        }
    }
}
// 原版 view-source 会带上当前会话的 Cookie 与 UA 重新请求
function freshCookie(url: string): string {
    try {
        return webview.WebCookieManager.fetchCookieSync(url);
    }
    catch (error) {
        return '';
    }
}
// 主路径：重新抓取服务端原始响应体
function fetchRawSource(url: string, ua: string): Promise<string> {
    return new Promise<string>((resolve: (value: string) => void) => {
        const session: http.HttpRequest = http.createHttp();
        const headers: Record<string, string> = {};
        if (ua !== '') {
            headers['User-Agent'] = ua;
        }
        const cookie: string = freshCookie(url);
        if (cookie !== '') {
            headers['Cookie'] = cookie;
        }
        const finish = (text: string): void => {
            try {
                session.destroy();
            }
            catch (error) {
                // ignore
            }
            resolve(text);
        };
        session.request(url, {
            method: http.RequestMethod.GET,
            header: headers,
            expectDataType: http.HttpDataType.ARRAY_BUFFER,
            // 与内核 view-source 一致：不跟随重定向之外的特殊处理，只取正文
            connectTimeout: 15000,
            readTimeout: 20000
        }).then((response: http.HttpResponse) => {
            const code: number = response.responseCode as number;
            if (code < 200 || code >= 300) {
                finish('');
                return;
            }
            const data = response.result;
            if (data instanceof ArrayBuffer) {
                const ct: string = (response.header as Record<string, string>)['content-type'] ?? '';
                finish(decodeBody(data as ArrayBuffer, ct));
                return;
            }
            finish('');
        }).catch((error: BusinessError) => {
            finish('');
        });
    });
}
export class ViewSource {
    // 返回 true = 已新开标签；false = URL 为空（调用方负责 toast M1）
    static open(context: common.UIAbilityContext, tab: TabItem, tabStore: TabStore): boolean {
        const url: string = tab.url;
        if (url === '' || url === 'about:blank') {
            return false;
        }
        const lower: string = url.toLowerCase();
        const isHttp: boolean = lower.startsWith('http://') || lower.startsWith('https://');
        const writeAndOpen = (source: string): void => {
            if (source === '') {
                return;
            }
            const dark: boolean = AppSettings.getInstance().isNightActive();
            const colored: boolean = source.length <= HIGHLIGHT_LIMIT;
            const renderer: ViewSourceRenderer = new ViewSourceRenderer(dark, colored);
            const lines: string[] = ensureLineBreaks(source).split('\n');
            for (let i = 0; i < lines.length; i++) {
                renderer.addLine(lines[i]);
            }
            const path: string = `${context.cacheDir}/via_source_${tab.id}.html`;
            try {
                const file = fileIo.openSync(path, fileIo.OpenMode.READ_WRITE | fileIo.OpenMode.CREATE | fileIo.OpenMode.TRUNC);
                fileIo.writeSync(file.fd, `${sourcePageHead(dark)}${renderer.result()}</body></html>`);
                fileIo.closeSync(file);
                // 原版 g1(url, true, L0() + 1)：新标签插在当前标签之后并选中
                tabStore.newTabAtAfterCurrent(`file://${path}`);
            }
            catch (ioError) {
                console.error('write view source failed');
            }
        };
        // 回退路径（原版 SDK<21 兜底）：取当前渲染后的 outerHTML 快照
        const snapshot = (): void => {
            try {
                let ua: string = '';
                try {
                    ua = tab.controller.getUserAgent();
                }
                catch (uaError) {
                    ua = '';
                }
                tab.controller.runJavaScript('document.documentElement.outerHTML', (error: BusinessError, result: string) => {
                    if (error) {
                        console.error(`get source failed: ${error.code}`);
                        return;
                    }
                    const raw: string = typeof result === 'string' ? result : '';
                    if (raw === '') {
                        return;
                    }
                    writeAndOpen(normalizeSource(raw));
                });
            }
            catch (error) {
                console.error('runJavaScript view source failed');
            }
        };
        if (!isHttp) {
            // file:// / 离线页等没有可重新抓取的原始响应，直接快照
            snapshot();
            return true;
        }
        let ua: string = '';
        try {
            ua = tab.controller.getUserAgent();
        }
        catch (uaError) {
            ua = '';
        }
        fetchRawSource(url, ua).then((text: string) => {
            if (text !== '') {
                writeAndOpen(text);
            }
            else {
                snapshot();
            }
        }).catch(() => {
            snapshot();
        });
        return true;
    }
}
