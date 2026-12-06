import type BitArray from '../../../../common/BitArray';
import type StringBuilder from '../../../../util/StringBuilder';
import AI01decoder from "@normalized:N&&&@ohos/zxing/src/main/ets/core/oned/rss/expanded/decoders/AI01decoder&2.1.6";
export default abstract class AI01weightDecoder extends AI01decoder {
    constructor(information: BitArray) {
        super(information);
    }
    encodeCompressedWeight(buf: StringBuilder, currentPos: number, weightSize: number): void {
        let originalWeightNumeric = this.getGeneralDecoder().extractNumericValueFromBitArray(currentPos, weightSize);
        this.addWeightCode(buf, originalWeightNumeric);
        let weightNumeric = this.checkWeight(originalWeightNumeric);
        let currentDivisor = 100000;
        for (let i = 0; i < 5; ++i) {
            if (Math.trunc(weightNumeric / currentDivisor) === 0) {
                buf.append('0');
            }
            currentDivisor /= 10;
        }
        buf.append(weightNumeric.toString());
    }
    protected abstract addWeightCode(buf: StringBuilder, weight: number): void;
    protected abstract checkWeight(weight: number): number;
}
