import BarcodeFormat from "@normalized:N&&&@ohos/zxing/src/main/ets/core/BarcodeFormat&2.1.6";
import type BitArray from '../common/BitArray';
import DecodeHintType from "@normalized:N&&&@ohos/zxing/src/main/ets/core/DecodeHintType&2.1.6";
import NotFoundException from "@normalized:N&&&@ohos/zxing/src/main/ets/core/NotFoundException&2.1.6";
import type Result from '../Result';
import Code128Reader from "@normalized:N&&&@ohos/zxing/src/main/ets/core/oned/Code128Reader&2.1.6";
import Code39Reader from "@normalized:N&&&@ohos/zxing/src/main/ets/core/oned/Code39Reader&2.1.6";
import ITFReader from "@normalized:N&&&@ohos/zxing/src/main/ets/core/oned/ITFReader&2.1.6";
import MultiFormatUPCEANReader from "@normalized:N&&&@ohos/zxing/src/main/ets/core/oned/MultiFormatUPCEANReader&2.1.6";
import OneDReader from "@normalized:N&&&@ohos/zxing/src/main/ets/core/oned/OneDReader&2.1.6";
import RSSExpandedReader from "@normalized:N&&&@ohos/zxing/src/main/ets/core/oned/rss/expanded/RSSExpandedReader&2.1.6";
import RSS14Reader from "@normalized:N&&&@ohos/zxing/src/main/ets/core/oned/rss/RSS14Reader&2.1.6";
import Code93Reader from "@normalized:N&&&@ohos/zxing/src/main/ets/core/oned/Code93Reader&2.1.6";
import CodaBarReader from "@normalized:N&&&@ohos/zxing/src/main/ets/core/oned/CodaBarReader&2.1.6";
/**
 * @author Daniel Switkin <dswitkin@google.com>
 * @author Sean Owen
 */
export default class MultiFormatOneDReader extends OneDReader {
    private readers: OneDReader[] = [];
    public constructor(hints?: Map<DecodeHintType, any>) {
        super();
        const possibleFormats = !hints ? null : <BarcodeFormat[]>hints.get(DecodeHintType.POSSIBLE_FORMATS);
        const useCode39CheckDigit = hints && hints.get(DecodeHintType.ASSUME_CODE_39_CHECK_DIGIT) !== undefined;
        if (possibleFormats) {
            if (this.includes(possibleFormats, BarcodeFormat.EAN_13) ||
                this.includes(possibleFormats, BarcodeFormat.UPC_A) ||
                this.includes(possibleFormats, BarcodeFormat.EAN_8) ||
                this.includes(possibleFormats, BarcodeFormat.UPC_E)) {
                this.readers.push(new MultiFormatUPCEANReader(hints));
            }
            if (this.includes(possibleFormats, BarcodeFormat.CODE_39)) {
                this.readers.push(new Code39Reader(useCode39CheckDigit));
            }
            if (this.includes(possibleFormats, BarcodeFormat.CODE_93)) {
                this.readers.push(new Code93Reader());
            }
            if (this.includes(possibleFormats, BarcodeFormat.CODE_128)) {
                this.readers.push(new Code128Reader());
            }
            if (this.includes(possibleFormats, BarcodeFormat.ITF)) {
                this.readers.push(new ITFReader());
            }
            if (this.includes(possibleFormats, BarcodeFormat.CODABAR)) {
                this.readers.push(new CodaBarReader());
            }
            if (this.includes(possibleFormats, BarcodeFormat.RSS_14)) {
                this.readers.push(new RSS14Reader());
            }
            if (this.includes(possibleFormats, BarcodeFormat.RSS_EXPANDED)) {
                this.readers.push(new RSSExpandedReader());
            }
        }
        if (this.readers.length === 0) {
            this.readers.push(new MultiFormatUPCEANReader(hints));
            this.readers.push(new Code39Reader());
            this.readers.push(new CodaBarReader());
            this.readers.push(new Code93Reader());
            this.readers.push(new MultiFormatUPCEANReader(hints));
            this.readers.push(new Code128Reader());
            this.readers.push(new ITFReader());
            this.readers.push(new RSS14Reader());
            this.readers.push(new RSSExpandedReader());
        }
    }
    // @Override
    public decodeRow(rowNumber: number, row: BitArray, hints: Map<DecodeHintType, any>): Result {
        for (let i = 0; i < this.readers.length; i++) {
            try {
                return this.readers[i].decodeRow(rowNumber, row, hints);
            }
            catch (re) {
                // continue
            }
        }
        throw new NotFoundException();
    }
    // @Override
    public reset(): void {
        this.readers.forEach(reader => reader.reset());
    }
    private includes(array, item) {
        return array.indexOf(item) !== -1;
    }
}
