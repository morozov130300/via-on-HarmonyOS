import type BitMatrix from './common/BitMatrix';
import CodaBarWriter from "@normalized:N&&&@ohos/zxing/src/main/ets/core/oned/CodaBarWriter&2.1.6";
import Code128Writer from "@normalized:N&&&@ohos/zxing/src/main/ets/core/oned/Code128Writer&2.1.6";
import Code93Writer from "@normalized:N&&&@ohos/zxing/src/main/ets/core/oned/Code93Writer&2.1.6";
import EAN13Writer from "@normalized:N&&&@ohos/zxing/src/main/ets/core/oned/EAN13Writer&2.1.6";
import EAN8Writer from "@normalized:N&&&@ohos/zxing/src/main/ets/core/oned/EAN8Writer&2.1.6";
import UPCEWriter from "@normalized:N&&&@ohos/zxing/src/main/ets/core/oned/UPCEWriter&2.1.6";
import QRCodeWriter from "@normalized:N&&&@ohos/zxing/src/main/ets/core/qrcode/QRCodeWriter&2.1.6";
import type Writer from './Writer';
import BarcodeFormat from "@normalized:N&&&@ohos/zxing/src/main/ets/core/BarcodeFormat&2.1.6";
import type EncodeHintType from './EncodeHintType';
import IllegalArgumentException from "@normalized:N&&&@ohos/zxing/src/main/ets/core/IllegalArgumentException&2.1.6";
import AztecWriter from "@normalized:N&&&@ohos/zxing/src/main/ets/core/aztec/AztecWriter&2.1.6";
import PDF417Writer from "@normalized:N&&&@ohos/zxing/src/main/ets/core/pdf417/PDF417Writer&2.1.6";
import Code39Writer from "@normalized:N&&&@ohos/zxing/src/main/ets/core/oned/Code39Writer&2.1.6";
import ITFWriter from "@normalized:N&&&@ohos/zxing/src/main/ets/core/oned/ITFWriter&2.1.6";
import DataMatrixWriter from "@normalized:N&&&@ohos/zxing/src/main/ets/core/datamatrix/DataMatrixWriter&2.1.6";
import UPCAWriter from "@normalized:N&&&@ohos/zxing/src/main/ets/core/oned/UPCAWriter&2.1.6";
/*import java.util.Map;*/
/**
 * This is a factory class which finds the appropriate Writer subclass for the BarcodeFormat
 * requested and encodes the barcode with the supplied contents.
 *
 * @author dswitkin@google.com (Daniel Switkin)
 */
export default class MultiFormatWriter implements Writer {
    /*@Override*/
    // public encode(contents: string,
    //                         format: BarcodeFormat,
    //                         width: number /*int*/,
    //                         height: number /*int*/): BitMatrix /*throws WriterException */ {
    //   return encode(contents, format, width, height, null)
    // }
    /**
     * Encode the barcode with the supplied contents.
     * @param contents The text to encode
     * @param format The barcode format
     * @param width The desired width
     * @param height The desired height
     * @param hints Additional encoding hints
     * @return The encoded BitMatrix
     */
    /*@Override*/
    public encode(contents: string, format: BarcodeFormat, width: number /*int*/, height: number /*int*/, hints: Map<EncodeHintType, any> | null): BitMatrix /*throws WriterException */ {
        if (contents === null || contents === undefined) {
            throw new IllegalArgumentException('Contents cannot be null');
        }
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException('width and height must be > 0');
        }
        let writer: Writer;
        switch (format) {
            case BarcodeFormat.EAN_8:
                writer = new EAN8Writer();
                break;
            case BarcodeFormat.UPC_E:
                writer = new UPCEWriter();
                break;
            case BarcodeFormat.EAN_13:
                writer = new EAN13Writer();
                break;
            case BarcodeFormat.UPC_A:
                writer = new UPCAWriter();
                break;
            case BarcodeFormat.QR_CODE:
                writer = new QRCodeWriter();
                break;
            case BarcodeFormat.CODE_39:
                writer = new Code39Writer();
                break;
            case BarcodeFormat.CODE_93:
                writer = new Code93Writer();
                break;
            case BarcodeFormat.CODE_128:
                writer = new Code128Writer();
                break;
            case BarcodeFormat.ITF:
                writer = new ITFWriter();
                break;
            case BarcodeFormat.PDF_417:
                writer = new PDF417Writer();
                break;
            case BarcodeFormat.CODABAR:
                writer = new CodaBarWriter();
                break;
            case BarcodeFormat.DATA_MATRIX:
                writer = new DataMatrixWriter();
                break;
            case BarcodeFormat.AZTEC:
                writer = new AztecWriter();
                break;
            default:
                throw new IllegalArgumentException('No encoder available for format ' + format);
        }
        return writer.encode(contents, format, width, height, hints);
    }
}
