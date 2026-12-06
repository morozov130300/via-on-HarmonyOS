import type Encoder from './Encoder';
import type { int, char } from '../../../customTypings';
import HighLevelEncoder from "@normalized:N&&&@ohos/zxing/src/main/ets/core/datamatrix/encoder/HighLevelEncoder&2.1.6";
import IllegalArgumentException from "@normalized:N&&&@ohos/zxing/src/main/ets/core/IllegalArgumentException&2.1.6";
import IllegalStateException from "@normalized:N&&&@ohos/zxing/src/main/ets/core/IllegalStateException&2.1.6";
import type EncoderContext from './EncoderContext';
import StringUtils from "@normalized:N&&&@ohos/zxing/src/main/ets/core/common/StringUtils&2.1.6";
export default class ASCIIEncoder implements Encoder {
    // @Override
    public getEncodingMode(): int {
        return HighLevelEncoder.ASCII_ENCODATION;
    }
    // @Override
    public encode(context: EncoderContext): void {
        // step B
        let n: int = HighLevelEncoder.determineConsecutiveDigitCount(context.getMessage(), context.pos);
        if (n >= 2) {
            context.writeCodeword(ASCIIEncoder.encodeASCIIDigits(StringUtils.getCharCode(context.getMessage().charAt(context.pos)), StringUtils.getCharCode(context.getMessage().charAt(context.pos + 1))));
            context.pos += 2;
        }
        else {
            let c: char = context.getCurrentChar();
            let newMode: int = HighLevelEncoder.lookAheadTest(context.getMessage(), context.pos, this.getEncodingMode());
            if (newMode !== this.getEncodingMode()) {
                switch (newMode) {
                    case HighLevelEncoder.BASE256_ENCODATION:
                        context.writeCodeword(HighLevelEncoder.LATCH_TO_BASE256);
                        context.signalEncoderChange(HighLevelEncoder.BASE256_ENCODATION);
                        return;
                    case HighLevelEncoder.C40_ENCODATION:
                        context.writeCodeword(HighLevelEncoder.LATCH_TO_C40);
                        context.signalEncoderChange(HighLevelEncoder.C40_ENCODATION);
                        return;
                    case HighLevelEncoder.X12_ENCODATION:
                        context.writeCodeword(HighLevelEncoder.LATCH_TO_ANSIX12);
                        context.signalEncoderChange(HighLevelEncoder.X12_ENCODATION);
                        break;
                    case HighLevelEncoder.TEXT_ENCODATION:
                        context.writeCodeword(HighLevelEncoder.LATCH_TO_TEXT);
                        context.signalEncoderChange(HighLevelEncoder.TEXT_ENCODATION);
                        break;
                    case HighLevelEncoder.EDIFACT_ENCODATION:
                        context.writeCodeword(HighLevelEncoder.LATCH_TO_EDIFACT);
                        context.signalEncoderChange(HighLevelEncoder.EDIFACT_ENCODATION);
                        break;
                    default:
                        throw new IllegalStateException('Illegal mode: ' + newMode);
                }
            }
            else if (HighLevelEncoder.isExtendedASCII(c)) {
                context.writeCodeword(HighLevelEncoder.UPPER_SHIFT);
                context.writeCodeword(/*(char)*/ (c - 128 + 1));
                context.pos++;
            }
            else {
                context.writeCodeword(/*(char)*/ (c + 1));
                context.pos++;
            }
        }
    }
    private static encodeASCIIDigits(digit1: char, digit2: char): char {
        if (HighLevelEncoder.isDigit(digit1) && HighLevelEncoder.isDigit(digit2)) {
            let num: int = (digit1 - 48) * 10 + (digit2 - 48);
            return (num + 130);
        }
        throw new IllegalArgumentException('not digits: ' + digit1 + digit2);
    }
}
