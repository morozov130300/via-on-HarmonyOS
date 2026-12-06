import OneDimensionalCodeWriter from "@normalized:N&&&@ohos/zxing/src/main/ets/core/oned/OneDimensionalCodeWriter&2.1.6";
import type { int } from '../../customTypings';
import type EncodeHintType from '../EncodeHintType';
export default class UPCEANWriter extends OneDimensionalCodeWriter {
    // @Override
    public getDefaultMargin(): int {
        // Use a different default more appropriate for UPC/EAN
        return 9;
    }
    encodeCode(contents: String, hints: Map<EncodeHintType, any>): boolean[] {
        return [];
    }
}
