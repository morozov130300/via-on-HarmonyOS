import UPCEANWriter from "@normalized:N&&&@ohos/zxing/src/main/ets/core/oned/UPCEANWriter&2.1.6";
import type { Collection, int } from '../../customTypings';
import Collections from "@normalized:N&&&@ohos/zxing/src/main/ets/core/util/Collections&2.1.6";
import UPCEANReader from "@normalized:N&&&@ohos/zxing/src/main/ets/core/oned/UPCEANReader&2.1.6";
import OneDimensionalCodeWriter from "@normalized:N&&&@ohos/zxing/src/main/ets/core/oned/OneDimensionalCodeWriter&2.1.6";
import BarcodeFormat from "@normalized:N&&&@ohos/zxing/src/main/ets/core/BarcodeFormat&2.1.6";
import type EncodeHintType from '../EncodeHintType';
import IllegalArgumentException from "@normalized:N&&&@ohos/zxing/src/main/ets/core/IllegalArgumentException&2.1.6";
export default class EAN8Writer extends UPCEANWriter {
    private static CODE_WIDTH: int = 3 + // start guard
        (7 * 4) + // left bars
        5 + // middle guard
        (7 * 4) + // right bars
        3; // end guard
    protected getSupportedWriteFormats(): Collection<BarcodeFormat> {
        return Collections.singletonList(BarcodeFormat.EAN_8);
    }
    /**
     * @return a byte array of horizontal pixels (false = white, true = black)
     */
    encodeCode(contents: string, hints: Map<EncodeHintType, any>): boolean[] {
        let length: int = contents.length;
        switch (length) {
            case 7:
                // No check digit present, calculate it and add it
                let check: int;
                try {
                    check = UPCEANReader.getStandardUPCEANChecksum(contents);
                }
                catch (fe) {
                    throw new IllegalArgumentException(fe);
                }
                contents += check;
                break;
            case 8:
                try {
                    if (!UPCEANReader.checkStandardUPCEANChecksum(contents)) {
                        throw new IllegalArgumentException('Contents do not pass checksum');
                    }
                }
                catch (ignored) {
                    throw new IllegalArgumentException('Illegal contents');
                }
                break;
            default:
                throw new IllegalArgumentException('Requested contents should be 7  digits long, but got ' + length);
        }
        OneDimensionalCodeWriter.checkNumeric(contents);
        let result: boolean[] = new Array<boolean>(EAN8Writer.CODE_WIDTH);
        let pos: int = 0;
        pos += OneDimensionalCodeWriter.appendPattern(result, pos, UPCEANReader.START_END_PATTERN, true);
        for (let i: int = 0; i <= 3; i++) {
            let digit: int = parseInt(contents.charAt(i), 10);
            pos += OneDimensionalCodeWriter.appendPattern(result, pos, UPCEANReader.L_PATTERNS[digit], false);
        }
        pos += OneDimensionalCodeWriter.appendPattern(result, pos, UPCEANReader.MIDDLE_PATTERN, false);
        for (let i: int = 4; i <= 7; i++) {
            let digit: int = parseInt(contents.charAt(i), 10);
            pos += OneDimensionalCodeWriter.appendPattern(result, pos, UPCEANReader.L_PATTERNS[digit], true);
        }
        OneDimensionalCodeWriter.appendPattern(result, pos, UPCEANReader.START_END_PATTERN, true);
        return result;
    }
}
