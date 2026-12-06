import type { int, char } from '../../../customTypings';
import StringBuilder from "@normalized:N&&&@ohos/zxing/src/main/ets/core/util/StringBuilder&2.1.6";
import IllegalArgumentException from "@normalized:N&&&@ohos/zxing/src/main/ets/core/IllegalArgumentException&2.1.6";
import StringUtils from "@normalized:N&&&@ohos/zxing/src/main/ets/core/common/StringUtils&2.1.6";
import type Dimension from '../../Dimension';
import StandardCharsets from "@normalized:N&&&@ohos/zxing/src/main/ets/core/util/StandardCharsets&2.1.6";
import SymbolInfo from "@normalized:N&&&@ohos/zxing/src/main/ets/core/datamatrix/encoder/SymbolInfo&2.1.6";
import SymbolShapeHint from "@normalized:N&&&@ohos/zxing/src/main/ets/core/datamatrix/encoder/SymbolShapeHint&2.1.6";
/*final*/
export default class EncoderContext {
    private msg: string;
    private shape: SymbolShapeHint;
    private minSize: Dimension;
    private maxSize: Dimension;
    private codewords: StringBuilder;
    pos: int = 0;
    private newEncoding: int = 0;
    private symbolInfo: SymbolInfo;
    private skipAtEnd: int = 0;
    constructor(msg: string) {
        // From this point on Strings are not Unicode anymore!
        let msgBinary: Uint8Array = StringUtils.getBytes(msg, StandardCharsets.ISO_8859_1);
        let sb: StringBuilder = new StringBuilder();
        for (let i: int = 0, c = msgBinary.length; i < c; i++) {
            let ch: char = /*(char)*/ (msgBinary[i] & 0xff);
            if (ch === StringUtils.getCharCode('?') && StringUtils.getCharCode(msg.charAt(i)) !== StringUtils.getCharCode('?')) {
                throw new IllegalArgumentException('Message contains characters outside ISO-8859-1 encoding.');
            }
            sb.append(ch);
        }
        this.msg = sb.toString(); // Not Unicode here!
        this.shape = SymbolShapeHint.FORCE_NONE;
        this.codewords = new StringBuilder();
        this.newEncoding = -1;
    }
    public setSymbolShape(shape: SymbolShapeHint): void {
        this.shape = shape;
    }
    public setSizeConstraints(minSize: Dimension, maxSize: Dimension): void {
        this.minSize = minSize;
        this.maxSize = maxSize;
    }
    public getMessage(): string {
        return this.msg;
    }
    public setSkipAtEnd(count: int): void {
        this.skipAtEnd = count;
    }
    public getCurrentChar(): char {
        return StringUtils.getCharCode(this.msg.charAt(this.pos));
    }
    public getCurrent(): char {
        return StringUtils.getCharCode(this.msg.charAt(this.pos));
    }
    public getCodewords(): StringBuilder {
        return this.codewords;
    }
    public writeCodewords(codewords: string): void {
        this.codewords.append(codewords);
    }
    public writeCodeword(codeword: char): void {
        this.codewords.append(codeword);
    }
    public getCodewordCount(): int {
        return this.codewords.length();
    }
    public getNewEncoding(): int {
        return this.newEncoding;
    }
    public signalEncoderChange(encoding: int): void {
        this.newEncoding = encoding;
    }
    public resetEncoderSignal(): void {
        this.newEncoding = -1;
    }
    public hasMoreCharacters(): boolean {
        return this.pos < this.getTotalMessageCharCount();
    }
    private getTotalMessageCharCount(): int {
        return this.msg.length - this.skipAtEnd;
    }
    public getRemainingCharacters(): int {
        return this.getTotalMessageCharCount() - this.pos;
    }
    public getSymbolInfo(): SymbolInfo {
        return this.symbolInfo;
    }
    public updateSymbolInfoNoArgs(): void {
        this.updateSymbolInfo(this.getCodewordCount());
    }
    public updateSymbolInfo(len: int): void {
        if (this.symbolInfo == null || len > this.symbolInfo.getDataCapacity()) {
            this.symbolInfo = SymbolInfo.lookup(len, this.shape, this.minSize, this.maxSize, true);
        }
    }
    public resetSymbolInfo(): void {
        this.symbolInfo = null;
    }
}
