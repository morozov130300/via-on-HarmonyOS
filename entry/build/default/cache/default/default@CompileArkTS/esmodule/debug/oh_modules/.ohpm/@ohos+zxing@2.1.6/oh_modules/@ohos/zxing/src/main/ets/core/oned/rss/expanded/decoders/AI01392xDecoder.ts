import AI01decoder from "@normalized:N&&&@ohos/zxing/src/main/ets/core/oned/rss/expanded/decoders/AI01decoder&2.1.6";
import type BitArray from '../../../../common/BitArray';
import NotFoundException from "@normalized:N&&&@ohos/zxing/src/main/ets/core/NotFoundException&2.1.6";
import StringBuilder from "@normalized:N&&&@ohos/zxing/src/main/ets/core/util/StringBuilder&2.1.6";
export default class AI01392xDecoder extends AI01decoder {
    private static readonly HEADER_SIZE = 5 + 1 + 2;
    private static readonly LAST_DIGIT_SIZE = 2;
    constructor(information: BitArray) {
        super(information);
    }
    public parseInformation(): string {
        if (this.getInformation().getSize() < AI01392xDecoder.HEADER_SIZE + AI01decoder.GTIN_SIZE) {
            throw new NotFoundException();
        }
        let buf = new StringBuilder();
        this.encodeCompressedGtin(buf, AI01392xDecoder.HEADER_SIZE);
        let lastAIdigit = this.getGeneralDecoder().extractNumericValueFromBitArray(AI01392xDecoder.HEADER_SIZE + AI01decoder.GTIN_SIZE, AI01392xDecoder.LAST_DIGIT_SIZE);
        buf.append('(392');
        buf.append(lastAIdigit.toString());
        buf.append(')');
        let decodedInformation = this.getGeneralDecoder().decodeGeneralPurposeField(AI01392xDecoder.HEADER_SIZE + AI01decoder.GTIN_SIZE + AI01392xDecoder.LAST_DIGIT_SIZE, null);
        buf.append(decodedInformation.getNewString());
        return buf.toString();
    }
}
