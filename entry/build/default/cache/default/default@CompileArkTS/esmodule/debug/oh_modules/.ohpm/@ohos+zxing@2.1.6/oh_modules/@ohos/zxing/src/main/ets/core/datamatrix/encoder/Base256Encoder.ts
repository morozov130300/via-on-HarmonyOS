import type Encoder from './Encoder';
import HighLevelEncoder from "@normalized:N&&&@ohos/zxing/src/main/ets/core/datamatrix/encoder/HighLevelEncoder&2.1.6";
import type { int, char } from '../../../customTypings';
import type EncoderContext from './EncoderContext';
import StringBuilder from "@normalized:N&&&@ohos/zxing/src/main/ets/core/util/StringBuilder&2.1.6";
import IllegalStateException from "@normalized:N&&&@ohos/zxing/src/main/ets/core/IllegalStateException&2.1.6";
import StringUtils from "@normalized:N&&&@ohos/zxing/src/main/ets/core/common/StringUtils&2.1.6";
export default class Base256Encoder implements Encoder {
    // @Override
    public getEncodingMode(): int {
        return HighLevelEncoder.BASE256_ENCODATION;
    }
    // @Override
    public encode(context: EncoderContext): void {
        let buffer: StringBuilder = new StringBuilder();
        buffer.append('\0'); // Initialize length field
        while (context.hasMoreCharacters()) {
            let c: char = context.getCurrentChar();
            buffer.append(c);
            context.pos++;
            let newMode: int = HighLevelEncoder.lookAheadTest(context.getMessage(), context.pos, this.getEncodingMode());
            if (newMode !== this.getEncodingMode()) {
                // Return to ASCII encodation, which will actually handle latch to new mode
                context.signalEncoderChange(HighLevelEncoder.ASCII_ENCODATION);
                break;
            }
        }
        let dataCount: int = buffer.length() - 1;
        let lengthFieldSize: int = 1;
        let currentSize: int = context.getCodewordCount() + dataCount + lengthFieldSize;
        context.updateSymbolInfo(currentSize);
        let mustPad: boolean = (context.getSymbolInfo().getDataCapacity() - currentSize) > 0;
        if (context.hasMoreCharacters() || mustPad) {
            if (dataCount <= 249) {
                buffer.setCharAt(0, /*(char)*/ StringUtils.getCharAt(dataCount));
            }
            else if (dataCount <= 1555) {
                buffer.setCharAt(0, /*(char)*/ StringUtils.getCharAt((Math.floor((dataCount / 250)) + 249)));
                buffer.insert(1, /*(char)*/ StringUtils.getCharAt((dataCount % 250)));
            }
            else {
                throw new IllegalStateException('Message length not in valid ranges: ' + dataCount);
            }
        }
        for (let i: int = 0, c = buffer.length(); i < c; i++) {
            context.writeCodeword(Base256Encoder.randomize255State(StringUtils.getCharCode(buffer.charAt(i)), context.getCodewordCount() + 1));
        }
    }
    private static randomize255State(ch: char, codewordPosition: int): char {
        let pseudoRandom: int = ((149 * codewordPosition) % 255) + 1;
        let tempVariable: int = ch + pseudoRandom;
        if (tempVariable <= 255) {
            return /*(char) */ tempVariable;
        }
        else {
            return /*(char) */ (tempVariable - 256);
        }
    }
}
