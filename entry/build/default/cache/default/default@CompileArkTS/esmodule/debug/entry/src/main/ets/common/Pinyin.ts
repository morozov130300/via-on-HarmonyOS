import { SYLLABLES, T1_BIT, T1_LOW, T2_BIT, T2_LOW, T3_BIT, T3_LOW } from "@normalized:N&&&entry/src/main/ets/common/PinyinData&";
// 多音字词典（原版 a.java C0098a），词 → 音节序列
const WORD_DICT: string[][][] = [
    [['长', '按'], ['CHANG', 'AN']],
    [['调', '试'], ['TIAO', 'SHI']],
    [['弹', '出'], ['TAN', 'CHU']],
    [['收', '藏'], ['SHOU', 'CANG']],
    [['隐', '藏'], ['YIN', 'CANG']],
    [['重', '置'], ['CHONG', 'ZHI']]
];
function tableIndex(bit: number[], low: number[], offset: number, code: number): number {
    const i = code - offset;
    let value = low[i] & 255;
    if ((bit[Math.floor(i / 8)] & (1 << (i % 8))) !== 0) {
        value |= 256;
    }
    return value;
}
// a1.c.c(char)：汉字 → 音节表下标（无效字符返回 0 = 空串）
function charIndex(code: number): number {
    const i = code - 19968;
    if (i >= 0 && i < 7000) {
        return tableIndex(T1_BIT, T1_LOW, 19968, code);
    }
    if (i >= 7000 && i < 14000) {
        return tableIndex(T2_BIT, T2_LOW, 26968, code);
    }
    return tableIndex(T3_BIT, T3_LOW, 33968, code);
}
// a1.c.e：是否为收录汉字
export function isChineseChar(c: string): boolean {
    const code = c.charCodeAt(0);
    return (code >= 19968 && code <= 40869 && charIndex(code) > 0) || code === 12295;
}
// a1.c.f：单字 → 全拼（大写），非汉字原样返回
export function pinyinOf(c: string): string {
    const code = c.charCodeAt(0);
    if (!isChineseChar(c)) {
        return c;
    }
    return code === 12295 ? 'LING' : SYLLABLES[charIndex(code)];
}
function dictAt(text: string, pos: number): number {
    for (let w = 0; w < WORD_DICT.length; w++) {
        const word = WORD_DICT[w][0];
        if (pos + word.length > text.length) {
            continue;
        }
        let ok = true;
        for (let k = 0; k < word.length; k++) {
            if (text.charAt(pos + k) !== word[k]) {
                ok = false;
                break;
            }
        }
        if (ok) {
            return w;
        }
    }
    return -1;
}
// a1.c.g / a1.a.b：中文串转全拼（多音字词典贪心最长匹配，音节间以 sep 连接）
export function chineseToPinyin(text: string, sep: string): string {
    let out = '';
    let pos = 0;
    while (pos < text.length) {
        const w = dictAt(text, pos);
        if (w >= 0) {
            const word = WORD_DICT[w][0];
            const syllables = WORD_DICT[w][1];
            for (let k = 0; k < syllables.length; k++) {
                out += syllables[k];
                if (k !== syllables.length - 1) {
                    out += sep;
                }
            }
            pos += word.length;
            if (pos !== text.length) {
                out += sep;
            }
            continue;
        }
        out += pinyinOf(text.charAt(pos));
        if (pos !== text.length - 1) {
            out += sep;
        }
        pos++;
    }
    return out;
}
// ===== 分词与匹配（原版 a.java / b.java / g.java） =====
// 单条文本的分词结果：token 数组 + 是否标题（标题支持拼音首字母匹配）
export class PinyinTokens {
    private tokens: string[];
    private title: boolean;
    constructor(tokens: string[], title: boolean) {
        this.tokens = tokens;
        this.title = title;
    }
    // a.c(query)：查询串与 token 序列做前缀式逐段匹配（含首字母模式）
    match(query: string): boolean {
        if (query === '') {
            return false;
        }
        for (let start = 0; start < this.tokens.length; start++) {
            let cursor = 0;
            for (let i = start; i < this.tokens.length; i++) {
                if (this.title && this.matchInitials(i, query, cursor)) {
                    return true;
                }
                const token = this.tokens[i];
                const len = Math.min(token.length, query.length - cursor);
                if (token.substring(0, len) !== query.substring(cursor, cursor + len)) {
                    break;
                }
                cursor += len;
                if (cursor === query.length) {
                    return true;
                }
            }
        }
        return false;
    }
    // a.d：首字母匹配 —— query 逐字符对齐每个 token 的首字符
    private matchInitials(start: number, query: string, cursor: number): boolean {
        if (query.length - cursor > this.tokens.length - start) {
            return false;
        }
        let i = start;
        let q = cursor;
        while (q < query.length) {
            if (this.tokens[i].charAt(0) !== query.charAt(q)) {
                return false;
            }
            i++;
            q++;
        }
        return true;
    }
}
function isSingleChinese(token: string): boolean {
    return token.length === 1 && isChineseChar(token);
}
// a.a(set, str, title)：camelCase 拆词；汉字逐字成 token，并补一份拼音展开的变体
export function buildTokenSets(text: string, title: boolean, sets: PinyinTokens[]): void {
    if (text === '') {
        return;
    }
    const tokens: string[] = [];
    let anchor = -1;
    let hasChinese = false;
    for (let i = 0; i < text.length; i++) {
        const c = text.charAt(i);
        const chinese = isChineseChar(c);
        if (chinese || !/[0-9a-zA-Z]/.test(c)) {
            if (anchor >= 0) {
                tokens.push(text.substring(anchor, i).toLowerCase());
                anchor = -1;
            }
            if (chinese) {
                tokens.push(c);
                hasChinese = true;
            }
            continue;
        }
        // camelCase：大写且前小写，或大写且后为小写 → 断词
        if (anchor >= 0 && c >= 'A' && c <= 'Z') {
            const prev = text.charAt(i - 1);
            const next = i + 1 < text.length ? text.charAt(i + 1) : '';
            const prevLower = prev >= 'a' && prev <= 'z';
            const prevUpper = prev >= 'A' && prev <= 'Z';
            const nextLower = next >= 'a' && next <= 'z';
            if (prevLower || (prevUpper && nextLower)) {
                tokens.push(text.substring(anchor, i).toLowerCase());
                anchor = i;
            }
        }
        if (anchor < 0) {
            anchor = i;
        }
    }
    if (anchor >= 0) {
        tokens.push(text.substring(anchor).toLowerCase());
    }
    if (tokens.length === 0) {
        return;
    }
    sets.push(new PinyinTokens(tokens, title));
    if (hasChinese) {
        // 汉字连续段 → 多音字词典感知的全拼展开（a1.c.g(run, ' ')）
        const expanded: string[] = tokens.slice();
        let i = 0;
        while (i < tokens.length) {
            if (isSingleChinese(tokens[i])) {
                let run = '';
                let end = i;
                while (end < tokens.length && isSingleChinese(tokens[end])) {
                    run += tokens[end];
                    end++;
                }
                const parts = chineseToPinyin(run, ' ').split(' ');
                for (let k = 0; k < parts.length; k++) {
                    expanded[i + k] = parts[k];
                }
                i = end;
            }
            else {
                i++;
            }
        }
        sets.push(new PinyinTokens(expanded, title));
    }
}
