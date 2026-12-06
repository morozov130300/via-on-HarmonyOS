import UPCEANWriter from "@normalized:N&&&@ohos/zxing/src/main/ets/core/oned/UPCEANWriter&2.1.6";
import type { Collection, int } from '../../customTypings';
import Collections from "@normalized:N&&&@ohos/zxing/src/main/ets/core/util/Collections&2.1.6";
import UPCEANReader from "@normalized:N&&&@ohos/zxing/src/main/ets/core/oned/UPCEANReader&2.1.6";
import UPCEReader from "@normalized:N&&&@ohos/zxing/src/main/ets/core/oned/UPCEReader&2.1.6";
import OneDimensionalCodeWriter from "@normalized:N&&&@ohos/zxing/src/main/ets/core/oned/OneDimensionalCodeWriter&2.1.6";
import BarcodeFormat from "@normalized:N&&&@ohos/zxing/src/main/ets/core/BarcodeFormat&2.1.6";
import type EncodeHintType from '../EncodeHintType';
import IllegalArgumentException from "@normalized:N&&&@ohos/zxing/src/main/ets/core/IllegalArgumentException&2.1.6";
import UPCLAndGPatterns from "@normalized:N&&&@ohos/zxing/src/main/ets/core/oned/UPCLANDGPATTERNS&2.1.6";
export default class UPCEWriter extends UPCEANWriter {
    private static CODE_WIDTH: number = 3 + // start guard
        (7 * 6) + // bars
        6; // end guard
    protected getSupportedWriteFormats(): Collection<BarcodeFormat> {
        return Collections.singletonList(BarcodeFormat.UPC_E);
    }
    encodeCode(contents: string, hints: Map<EncodeHintType, any>): boolean[] {
        let length: int = contents.length;
        switch (length) {
            case 7:
                // No check digit present, calculate it and add it
                let check: int;
                try {
                    check = UPCEANReader.getStandardUPCEANChecksum(UPCEReader.convertUPCEtoUPCA(contents));
                }
                catch (fe) {
                    throw new IllegalArgumentException(fe);
                }
                contents += check;
                break;
            case 8:
                try {
                    if (!UPCEANReader.checkStandardUPCEANChecksum(UPCEReader.convertUPCEtoUPCA(contents))) {
                        throw new IllegalArgumentException('Contents do not pass checksum');
                    }
                }
                catch (ignored) {
                    throw new IllegalArgumentException('Illegal contents');
                }
                break;
            default:
                throw new IllegalArgumentException('Requested contents should be 7 digits long, but got ' + length);
        }
        OneDimensionalCodeWriter.checkNumeric(contents);
        let firstDigit: int = parseInt(contents.charAt(0), 10);
        if (firstDigit !== 0 && firstDigit !== 1) {
            throw new IllegalArgumentException('Number system must be 0 or 1');
        }
        let checkDigit: int = parseInt(contents.charAt(7), 10);
        let parities: int = UPCEReader.NUMSYS_AND_CHECK_DIGIT_PATTERNS[firstDigit][checkDigit];
        let result: boolean[] = new Array<boolean>(UPCEWriter.CODE_WIDTH);
        let pos: int = OneDimensionalCodeWriter.appendPattern(result, 0, UPCEANReader.START_END_PATTERN, true);
        for (let i: int = 1; i <= 6; i++) {
            let digit: int = parseInt(contents.charAt(i), 10);
            if ((parities >> (6 - i) & 1) === 1) {
                digit += 10;
            }
            pos += OneDimensionalCodeWriter.appendPattern(result, pos, UPCLAndGPatterns.L_AND_G_PATTERNS[digit], false);
        }
        OneDimensionalCodeWriter.appendPattern(result, pos, UPCEANReader.END_PATTERN, false);
        return result;
    }
}
