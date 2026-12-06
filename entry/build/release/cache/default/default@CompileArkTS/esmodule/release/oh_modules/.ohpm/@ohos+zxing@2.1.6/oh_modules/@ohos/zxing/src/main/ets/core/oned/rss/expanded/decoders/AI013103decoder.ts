import AI013x0xDecoder from "@normalized:N&&&@ohos/zxing/src/main/ets/core/oned/rss/expanded/decoders/AI013x0xDecoder&2.1.6";
import type BitArray from '../../../../common/BitArray';
import type StringBuilder from '../../../../util/StringBuilder';
export default class AI013103decoder extends AI013x0xDecoder {
    constructor(information: BitArray) {
        super(information);
    }
    protected addWeightCode(buf: StringBuilder, weight: number): void {
        buf.append('(3103)');
    }
    protected checkWeight(weight: number): number {
        return weight;
    }
}
