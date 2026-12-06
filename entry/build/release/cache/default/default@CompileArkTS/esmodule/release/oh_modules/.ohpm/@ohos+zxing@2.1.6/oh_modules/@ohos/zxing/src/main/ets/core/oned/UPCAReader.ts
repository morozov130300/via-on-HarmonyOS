import BarcodeFormat from "@normalized:N&&&@ohos/zxing/src/main/ets/core/BarcodeFormat&2.1.6";
import type BinaryBitmap from '../BinaryBitmap';
import type BitArray from '../common/BitArray';
import type DecodeHintType from '../DecodeHintType';
import Result from "@normalized:N&&&@ohos/zxing/src/main/ets/core/Result&2.1.6";
import NotFoundException from "@normalized:N&&&@ohos/zxing/src/main/ets/core/NotFoundException&2.1.6";
import EAN13Reader from "@normalized:N&&&@ohos/zxing/src/main/ets/core/oned/EAN13Reader&2.1.6";
import UPCEANReader from "@normalized:N&&&@ohos/zxing/src/main/ets/core/oned/UPCEANReader&2.1.6";
/**
 * Encapsulates functionality and implementation that is common to all families
 * of one-dimensional barcodes.
 *
 * @author dswitkin@google.com (Daniel Switkin)
 * @author Sean Owen
 * @author sam2332 (Sam Rudloff)
 *
 * @source https://github.com/zxing/zxing/blob/3c96923276dd5785d58eb970b6ba3f80d36a9505/core/src/main/java/com/google/zxing/oned/UPCAReader.java
 *
 * @experimental
 */
export default class UPCAReader extends UPCEANReader {
    private readonly ean13Reader = new EAN13Reader();
    // @Override
    public getBarcodeFormat(): BarcodeFormat {
        return BarcodeFormat.UPC_A;
    }
    // Note that we don't try rotation without the try harder flag, even if rotation was supported.
    // @Override
    public decode(image: BinaryBitmap, hints?: Map<DecodeHintType, any>): Result {
        return this.maybeReturnResult(this.ean13Reader.decode(image));
    }
    // @Override
    public decodeRow(rowNumber: number, row: BitArray, hints?: Map<DecodeHintType, any>): Result {
        return this.maybeReturnResult(this.ean13Reader.decodeRow(rowNumber, row, hints));
    }
    // @Override
    public decodeMiddle(row: BitArray, startRange: Int32Array, resultString: string) {
        return this.ean13Reader.decodeMiddle(row, startRange, resultString);
    }
    public maybeReturnResult(result: Result) {
        let text = result.getText();
        if (text.charAt(0) === '0') {
            let upcaResult = new Result(text.substring(1), null, null, result.getResultPoints(), BarcodeFormat.UPC_A);
            if (result.getResultMetadata() != null) {
                upcaResult.putAllMetadata(result.getResultMetadata());
            }
            return upcaResult;
        }
        else {
            throw new NotFoundException();
        }
    }
    public reset() {
        this.ean13Reader.reset();
    }
}
