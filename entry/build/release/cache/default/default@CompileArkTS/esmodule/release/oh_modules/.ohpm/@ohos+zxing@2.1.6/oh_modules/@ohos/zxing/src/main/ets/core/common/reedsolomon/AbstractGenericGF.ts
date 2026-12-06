import IllegalArgumentException from "@normalized:N&&&@ohos/zxing/src/main/ets/core/IllegalArgumentException&2.1.6";
/**
 * <p>This class contains utility methods for performing mathematical operations over
 * the Galois Fields. Operations use a given primitive polynomial in calculations.</p>
 *
 * <p>Throughout this package, elements of the GF are represented as an {@code int}
 * for convenience and speed (but at the cost of memory).
 * </p>
 *
 * @author Sean Owen
 * @author David Olivier
 */
export default abstract class AbstractGenericGF {
    protected expTable: Int32Array;
    protected logTable: Int32Array;
    public abstract getZero(): any; // GenericGFPoly
    public abstract buildMonomial(degree: number /*int*/, coefficient: number /*int*/): any; // GenericGFPoly
    public abstract equals(o: Object): boolean;
    public abstract multiply(a: number /*int*/, b: number /*int*/): number;
    public abstract inverse(a: number /*int*/): number;
    /**
     * @return 2 to the power of a in GF(size)
     */
    public exp(a: number): number /*int*/ {
        return this.expTable[a];
    }
    /**
     * @return base 2 log of a in GF(size)
     */
    public log(a: number /*int*/): number /*int*/ {
        if (a === 0) {
            throw new IllegalArgumentException();
        }
        return this.logTable[a];
    }
    /**
     * Implements both addition and subtraction -- they are the same in GF(size).
     *
     * @return sum/difference of a and b
     */
    public static addOrSubtract(a: number /*int*/, b: number /*int*/): number /*int*/ {
        return a ^ b;
    }
}
