import type BitArray from '../common/BitArray';
import AbstractUPCEANReader from "@normalized:N&&&@ohos/zxing/src/main/ets/core/oned/AbstractUPCEANReader&2.1.6";
import UPCEANExtension5Support from "@normalized:N&&&@ohos/zxing/src/main/ets/core/oned/UPCEANExtension5Support&2.1.6";
import UPCEANExtension2Support from "@normalized:N&&&@ohos/zxing/src/main/ets/core/oned/UPCEANExtension2Support&2.1.6";
import type Result from '../Result';
export default class UPCEANExtensionSupport {
    private static EXTENSION_START_PATTERN = Int32Array.from([1, 1, 2]);
    static decodeRow(rowNumber: number, row: BitArray, rowOffset: number): Result {
        let extensionStartRange = AbstractUPCEANReader.findGuardPattern(row, rowOffset, false, this.EXTENSION_START_PATTERN, new Int32Array(this.EXTENSION_START_PATTERN.length).fill(0));
        try {
            // return null;
            let fiveSupport = new UPCEANExtension5Support();
            return fiveSupport.decodeRow(rowNumber, row, extensionStartRange);
        }
        catch (err) {
            // return null;
            let twoSupport = new UPCEANExtension2Support();
            return twoSupport.decodeRow(rowNumber, row, extensionStartRange);
        }
    }
}
