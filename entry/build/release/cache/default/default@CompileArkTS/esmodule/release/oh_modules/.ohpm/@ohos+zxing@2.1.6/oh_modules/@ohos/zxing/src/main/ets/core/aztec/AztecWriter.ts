import BarcodeFormat from "@normalized:N&&&@ohos/zxing/src/main/ets/core/BarcodeFormat&2.1.6";
import EncodeHintType from "@normalized:N&&&@ohos/zxing/src/main/ets/core/EncodeHintType&2.1.6";
import type Writer from '../Writer';
import type AztecCode from './encoder/AztecCode';
import Encoder from "@normalized:N&&&@ohos/zxing/src/main/ets/core/aztec/encoder/Encoder&2.1.6";
import BitMatrix from "@normalized:N&&&@ohos/zxing/src/main/ets/core/common/BitMatrix&2.1.6";
import Charset from "@normalized:N&&&@ohos/zxing/src/main/ets/core/util/Charset&2.1.6";
import StandardCharsets from "@normalized:N&&&@ohos/zxing/src/main/ets/core/util/StandardCharsets&2.1.6";
import Integer from "@normalized:N&&&@ohos/zxing/src/main/ets/core/util/Integer&2.1.6";
import IllegalStateException from "@normalized:N&&&@ohos/zxing/src/main/ets/core/IllegalStateException&2.1.6";
import IllegalArgumentException from "@normalized:N&&&@ohos/zxing/src/main/ets/core/IllegalArgumentException&2.1.6";
import StringUtils from "@normalized:N&&&@ohos/zxing/src/main/ets/core/common/StringUtils&2.1.6";
import type { int } from '../../customTypings';
/**
 * Renders an Aztec code as a {@link BitMatrix}.
 */
export default /*public final*/ class AztecWriter implements Writer {
    // @Override
    public encode(contents: string, format: BarcodeFormat, width: int, height: int): BitMatrix {
        return this.encodeWithHints(contents, format, width, height, null);
    }
    // @Override
    public encodeWithHints(contents: string, format: BarcodeFormat, width: int, height: int, hints: Map<EncodeHintType, any>): BitMatrix {
        let charset: Charset = StandardCharsets.ISO_8859_1;
        let eccPercent: int = Encoder.DEFAULT_EC_PERCENT;
        let layers: int = Encoder.DEFAULT_AZTEC_LAYERS;
        if (hints != null) {
            if (hints.has(EncodeHintType.CHARACTER_SET)) {
                charset = Charset.forName(hints.get(EncodeHintType.CHARACTER_SET).toString());
            }
            if (hints.has(EncodeHintType.ERROR_CORRECTION)) {
                eccPercent = Integer.parse(hints.get(EncodeHintType.ERROR_CORRECTION).toString());
            }
            if (hints.has(EncodeHintType.AZTEC_LAYERS)) {
                layers = Integer.parse(hints.get(EncodeHintType.AZTEC_LAYERS).toString());
            }
        }
        return AztecWriter.encodeLayers(contents, format, width, height, charset, eccPercent, layers);
    }
    private static encodeLayers(contents: string, format: BarcodeFormat, width: int, height: int, charset: Charset, eccPercent: int, layers: int): BitMatrix {
        if (format !== BarcodeFormat.AZTEC) {
            throw new IllegalArgumentException('Can only encode AZTEC, but got ' + format);
        }
        let aztec: AztecCode = Encoder.encode(StringUtils.getBytes(contents, charset), eccPercent, layers);
        return AztecWriter.renderResult(aztec, width, height);
    }
    private static renderResult(code: AztecCode, width: int, height: int): BitMatrix {
        let input: BitMatrix = code.getMatrix();
        if (input == null) {
            throw new IllegalStateException();
        }
        let inputWidth: int = input.getWidth();
        let inputHeight: int = input.getHeight();
        let outputWidth: int = Math.max(width, inputWidth);
        let outputHeight: int = Math.max(height, inputHeight);
        let multiple: int = Math.floor(Math.min(outputWidth / inputWidth, outputHeight / inputHeight));
        let leftPadding: int = Math.floor((outputWidth - (inputWidth * multiple)) / 2);
        let topPadding: int = Math.floor((outputHeight - (inputHeight * multiple)) / 2);
        let output: BitMatrix = new BitMatrix(outputWidth, outputHeight);
        for (let inputY /*int*/ = 0, outputY = topPadding; inputY < inputHeight; inputY++, outputY += multiple) {
            // Write the contents of this row of the barcode
            for (let inputX /*int*/ = 0, outputX = leftPadding; inputX < inputWidth; inputX++, outputX += multiple) {
                if (input.get(inputX, inputY)) {
                    output.setRegion(outputX, outputY, multiple, multiple);
                }
            }
        }
        return output;
    }
}
