import PDF417Common from "@normalized:N&&&@ohos/zxing/src/main/ets/core/pdf417/PDF417Common&2.1.6";
import ModulusPoly from "@normalized:N&&&@ohos/zxing/src/main/ets/core/pdf417/decoder/ec/ModulusPoly&2.1.6";
import IllegalArgumentException from "@normalized:N&&&@ohos/zxing/src/main/ets/core/IllegalArgumentException&2.1.6";
import ModulusBase from "@normalized:N&&&@ohos/zxing/src/main/ets/core/pdf417/decoder/ec/ModulusBase&2.1.6";
/**
 * <p>A field based on powers of a generator integer, modulo some modulus.</p>
 *
 * @author Sean Owen
 * @see com.google.zxing.common.reedsolomon.GenericGF
 */
export default /*public final*/ class ModulusGF extends ModulusBase {
    public static /*final*/ PDF417_GF: ModulusGF = new ModulusGF(PDF417Common.NUMBER_OF_CODEWORDS, 3);
    // private /*final*/ expTable: Int32Array;
    // private /*final*/ logTable: Int32Array;
    private /*final*/ zero: ModulusPoly;
    private /*final*/ one: ModulusPoly;
    // private /*final*/ modulus: /*int*/ number;
    private constructor(modulus: number, generator: number) {
        super();
        this.modulus = modulus;
        this.expTable = new Int32Array(modulus);
        this.logTable = new Int32Array(modulus);
        let x: number = 1;
        for (let i /*int*/ = 0; i < modulus; i++) {
            this.expTable[i] = x;
            x = (x * generator) % modulus;
        }
        for (let i /*int*/ = 0; i < modulus - 1; i++) {
            this.logTable[this.expTable[i]] = i;
        }
        // logTable[0] == 0 but this should never be used
        this.zero = new ModulusPoly(this, new Int32Array([0]));
        this.one = new ModulusPoly(this, new Int32Array([1]));
    }
    getZero(): ModulusPoly {
        return this.zero;
    }
    getOne(): ModulusPoly {
        return this.one;
    }
    buildMonomial(degree: number, coefficient: number): ModulusPoly {
        if (degree < 0) {
            throw new IllegalArgumentException();
        }
        if (coefficient === 0) {
            return this.zero;
        }
        let coefficients: Int32Array = new Int32Array(degree + 1);
        coefficients[0] = coefficient;
        return new ModulusPoly(this, coefficients);
    }
}
