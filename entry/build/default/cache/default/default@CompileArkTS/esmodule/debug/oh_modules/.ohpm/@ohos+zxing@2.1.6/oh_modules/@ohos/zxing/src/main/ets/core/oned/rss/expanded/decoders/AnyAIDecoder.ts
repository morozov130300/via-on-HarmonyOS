import type BitArray from '../../../../common/BitArray';
import StringBuilder from "@normalized:N&&&@ohos/zxing/src/main/ets/core/util/StringBuilder&2.1.6";
import AbstractExpandedDecoder from "@normalized:N&&&@ohos/zxing/src/main/ets/core/oned/rss/expanded/decoders/AbstractExpandedDecoder&2.1.6";
export default class AnyAIDecoder extends AbstractExpandedDecoder {
    private static HEADER_SIZE: number = 2 + 1 + 2;
    constructor(information: BitArray) {
        super(information);
    }
    public parseInformation(): string {
        let buf = new StringBuilder();
        return this.getGeneralDecoder().decodeAllCodes(buf, AnyAIDecoder.HEADER_SIZE);
    }
}
