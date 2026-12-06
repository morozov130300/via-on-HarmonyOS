import type BitArray from '../../../../common/BitArray';
import GeneralAppIdDecoder from "@normalized:N&&&@ohos/zxing/src/main/ets/core/oned/rss/expanded/decoders/GeneralAppIdDecoder&2.1.6";
export default abstract class AbstractExpandedDecoder {
    private readonly information: BitArray;
    private readonly generalDecoder: GeneralAppIdDecoder;
    constructor(information: BitArray) {
        this.information = information;
        this.generalDecoder = new GeneralAppIdDecoder(information);
    }
    protected getInformation(): BitArray {
        return this.information;
    }
    protected getGeneralDecoder(): GeneralAppIdDecoder {
        return this.generalDecoder;
    }
    public abstract parseInformation(): string;
}
