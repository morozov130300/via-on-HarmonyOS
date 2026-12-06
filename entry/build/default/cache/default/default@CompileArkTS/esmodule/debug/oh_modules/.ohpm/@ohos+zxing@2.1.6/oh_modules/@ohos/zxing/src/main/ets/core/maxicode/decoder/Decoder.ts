import type { int } from '../../../customTypings';
import ReedSolomonDecoder from "@normalized:N&&&@ohos/zxing/src/main/ets/core/common/reedsolomon/ReedSolomonDecoder&2.1.6";
import GenericGF from "@normalized:N&&&@ohos/zxing/src/main/ets/core/common/reedsolomon/GenericGF&2.1.6";
import type BitMatrix from '../../common/BitMatrix';
import type DecodeHintType from '../../DecodeHintType';
import { BitMatrixParser } from "@normalized:N&&&@ohos/zxing/src/main/ets/core/maxicode/decoder/BitMatrixParser&2.1.6";
import type DecoderResult from '../../common/DecoderResult';
import FormatException from "@normalized:N&&&@ohos/zxing/src/main/ets/core/FormatException&2.1.6";
import System from "@normalized:N&&&@ohos/zxing/src/main/ets/core/util/System&2.1.6";
import { DecodedBitStreamParser } from "@normalized:N&&&@ohos/zxing/src/main/ets/core/maxicode/decoder/DecodedBitStreamParser&2.1.6";
import ChecksumException from "@normalized:N&&&@ohos/zxing/src/main/ets/core/ChecksumException&2.1.6";
/**
 * <p>The main class which implements MaxiCode decoding -- as opposed to locating and extracting
 * the MaxiCode from an image.</p>
 *
 * @author Manuel Kasten
 */
export default /*final*/ class Decoder {
    private static ALL: int = 0;
    private static EVEN: int = 1;
    private static ODD: int = 2;
    private rsDecoder: ReedSolomonDecoder;
    public constructor() {
        this.rsDecoder = new ReedSolomonDecoder(GenericGF.MAXICODE_FIELD_64);
    }
    // public decode(bits: BitMatrix): DecoderResult {
    //   return decode(bits, null);
    // }
    public decode(bits: BitMatrix, hints: Map<DecodeHintType, any>): DecoderResult {
        let parser: BitMatrixParser = new BitMatrixParser(bits);
        let codewords: Int8Array = parser.readCodewords();
        this.correctErrors(codewords, 0, 10, 10, Decoder.ALL);
        let mode: int = codewords[0] & 0x0F;
        let datawords: Uint8Array;
        switch (mode) {
            case 2:
            case 3:
            case 4:
                this.correctErrors(codewords, 20, 84, 40, Decoder.EVEN);
                this.correctErrors(codewords, 20, 84, 40, Decoder.ODD);
                datawords = new Uint8Array(94);
                break;
            case 5:
                this.correctErrors(codewords, 20, 68, 56, Decoder.EVEN);
                this.correctErrors(codewords, 20, 68, 56, Decoder.ODD);
                datawords = new Uint8Array(78);
                break;
            default:
                throw FormatException.getFormatInstance();
        }
        System.arraycopy(codewords, 0, datawords, 0, 10);
        System.arraycopy(codewords, 20, datawords, 10, datawords.length - 10);
        return DecodedBitStreamParser.decode(datawords, mode);
    }
    private correctErrors(codewordBytes: Int8Array, start: int, dataCodewords: int, ecCodewords: int, mode: int): void {
        let codewords: int = dataCodewords + ecCodewords;
        // in EVEN or ODD mode only half the codewords
        let divisor: int = mode === Decoder.ALL ? 1 : 2;
        // First read into an array of ints
        let codewordsInts: Int32Array = new Int32Array(Math.trunc(codewords / divisor));
        for (let i: int = 0; i < codewords; i++) {
            if ((mode === Decoder.ALL) || (i % 2 === (mode - 1))) {
                codewordsInts[Math.trunc(i / divisor)] = codewordBytes[i + start] & 0xFF;
            }
        }
        try {
            this.rsDecoder.decode(codewordsInts, Math.trunc(ecCodewords / divisor));
        }
        catch (ignored) {
            throw ChecksumException.getChecksumInstance();
        }
        // Copy back into array of bytes -- only need to worry about the bytes that were data
        // We don't care about errors in the error-correction codewords
        for (let i: int = 0; i < dataCodewords; i++) {
            if ((mode === Decoder.ALL) || (i % 2 === (mode - 1))) {
                codewordBytes[i + start] = codewordsInts[Math.trunc(i / divisor)];
            }
        }
    }
}
