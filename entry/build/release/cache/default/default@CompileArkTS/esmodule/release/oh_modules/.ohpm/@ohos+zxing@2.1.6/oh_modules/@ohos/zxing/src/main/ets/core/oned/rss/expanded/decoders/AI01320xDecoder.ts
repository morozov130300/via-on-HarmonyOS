import AI013x0xDecoder from "@normalized:N&&&@ohos/zxing/src/main/ets/core/oned/rss/expanded/decoders/AI013x0xDecoder&2.1.6";
import type BitArray from '../../../../common/BitArray';
import type StringBuilder from '../../../../util/StringBuilder';
export default class AI01320xDecoder extends AI013x0xDecoder {
    constructor(information: BitArray) {
        super(information);
    }
    protected addWeightCode(buf: StringBuilder, weight: number): void {
        if (weight < 10000) {
            buf.append('(3202)');
        }
        else {
            buf.append('(3203)');
        }
    }
    protected checkWeight(weight: number): number {
        if (weight < 10000) {
            return weight;
        }
        return weight - 10000;
    }
}
