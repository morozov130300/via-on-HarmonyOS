import type Reader from '../Reader';
import Decoder from "@normalized:N&&&@ohos/zxing/src/main/ets/core/maxicode/decoder/Decoder&2.1.6";
import type { int } from '../../customTypings';
import type ResultPoint from '../ResultPoint';
import type DecodeHintType from '../DecodeHintType';
import type BinaryBitmap from '../BinaryBitmap';
import Result from "@normalized:N&&&@ohos/zxing/src/main/ets/core/Result&2.1.6";
import BitMatrix from "@normalized:N&&&@ohos/zxing/src/main/ets/core/common/BitMatrix&2.1.6";
import type DecoderResult from '../common/DecoderResult';
import BarcodeFormat from "@normalized:N&&&@ohos/zxing/src/main/ets/core/BarcodeFormat&2.1.6";
import ResultMetadataType from "@normalized:N&&&@ohos/zxing/src/main/ets/core/ResultMetadataType&2.1.6";
import NotFoundException from "@normalized:N&&&@ohos/zxing/src/main/ets/core/NotFoundException&2.1.6";
export default class MaxiCodeReader implements Reader {
    private static NO_POINTS: ResultPoint[] = new Array<ResultPoint>(0);
    private static MATRIX_WIDTH: int = 30;
    private static MATRIX_HEIGHT: int = 33;
    private decoder: Decoder = new Decoder();
    //
    //   /**
    //    * Locates and decodes a MaxiCode in an image.
    //    *
    //    * @return a String representing the content encoded by the MaxiCode
    //    * @throws NotFoundException if a MaxiCode cannot be found
    //    * @throws FormatException if a MaxiCode cannot be decoded
    //    * @throws ChecksumException if error correction fails
    //    */
    //   @Override
    //   public  decode( image:BinaryBitmap):Result{
    //   return decode(image, null);
    // }
    // @Override
    public decode(image: BinaryBitmap, hints: Map<DecodeHintType, any>): Result {
        // Note that MaxiCode reader effectively always assumes PURE_BARCODE mode
        // and can't detect it in an image
        let bits: BitMatrix = MaxiCodeReader.extractPureBits(image.getBlackMatrix());
        let decoderResult: DecoderResult = this.decoder.decode(bits, hints);
        let result: Result = new Result(decoderResult.getText(), decoderResult.getRawBytes(), decoderResult.getRawBytes().length, MaxiCodeReader.NO_POINTS, BarcodeFormat.MAXICODE);
        let ecLevel: string = decoderResult.getECLevel();
        if (ecLevel != null) {
            result.putMetadata(ResultMetadataType.ERROR_CORRECTION_LEVEL, ecLevel);
        }
        return result;
    }
    // @Override
    public reset(): void {
        // do nothing
    }
    /**
     * This method detects a code in a "pure" image -- that is, pure monochrome image
     * which contains only an unrotated, unskewed, image of a code, with some white border
     * around it. This is a specialized method that works exceptionally fast in this special
     * case.
     */
    private static extractPureBits(image: BitMatrix): BitMatrix {
        let enclosingRectangle: Int32Array = image.getEnclosingRectangle();
        if (enclosingRectangle == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        let left: int = enclosingRectangle[0];
        let top: int = enclosingRectangle[1];
        let width: int = enclosingRectangle[2];
        let height: int = enclosingRectangle[3];
        // Now just read off the bits
        let bits: BitMatrix = new BitMatrix(MaxiCodeReader.MATRIX_WIDTH, MaxiCodeReader.MATRIX_HEIGHT);
        for (let y: int = 0; y < MaxiCodeReader.MATRIX_HEIGHT; y++) {
            let iy: int = Math.min(Math.floor(top + (y * height + height / 2) / MaxiCodeReader.MATRIX_HEIGHT), height - 1);
            for (let x: int = 0; x < MaxiCodeReader.MATRIX_WIDTH; x++) {
                // srowen: I don't quite understand why the formula below is necessary, but it
                // can walk off the image if left + width = the right boundary. So cap it.
                let ix: int = left + Math.min(Math.floor((x * width + width / 2 + (y & 0x01) * width / 2) / MaxiCodeReader.MATRIX_WIDTH), width - 1);
                if (image.get(ix, iy)) {
                    bits.set(x, y);
                }
            }
        }
        return bits;
    }
}
