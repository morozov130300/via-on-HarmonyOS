import type { int } from '../../customTypings';
import type Writer from '../Writer';
import EAN13Writer from "@normalized:N&&&@ohos/zxing/src/main/ets/core/oned/EAN13Writer&2.1.6";
import BarcodeFormat from "@normalized:N&&&@ohos/zxing/src/main/ets/core/BarcodeFormat&2.1.6";
import IllegalArgumentException from "@normalized:N&&&@ohos/zxing/src/main/ets/core/IllegalArgumentException&2.1.6";
import type BitMatrix from '../common/BitMatrix';
import type EncodeHintType from '../EncodeHintType';
export default class UPCAWriter implements Writer {
    private subWriter: EAN13Writer = new EAN13Writer();
    public encode(contents: string, format: BarcodeFormat, width: int, height: int): BitMatrix {
        return this.encodeWithHints(contents, format, width, height, null);
    }
    public encodeWithHints(contents: string, format: BarcodeFormat, width: int, height: int, hints: Map<EncodeHintType, any>): BitMatrix {
        if (format !== BarcodeFormat.UPC_A) {
            throw new IllegalArgumentException('Can only encode UPC-A, but got ' + format);
        }
        // Transform a UPC-A code into the equivalent EAN-13 code and write it that way
        return this.subWriter.encode('0' + contents, BarcodeFormat.EAN_13, width, height, hints);
    }
}
