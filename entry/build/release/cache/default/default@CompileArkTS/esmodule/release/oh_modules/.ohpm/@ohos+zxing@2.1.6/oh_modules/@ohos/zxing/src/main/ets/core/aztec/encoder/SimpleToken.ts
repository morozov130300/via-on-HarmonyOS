import type BitArray from '../../common/BitArray';
import Token from "@normalized:N&&&@ohos/zxing/src/main/ets/core/aztec/encoder/Token&2.1.6";
import Integer from "@normalized:N&&&@ohos/zxing/src/main/ets/core/util/Integer&2.1.6";
import type { short, int } from '../../../customTypings';
export default /*final*/ class SimpleToken extends Token {
    // For normal words, indicates value and bitCount
    private /*final*/ value: short;
    private /*final*/ bitCount: short;
    constructor(previous: Token, value: int, bitCount: int) {
        super(previous);
        this.value = <short>value;
        this.bitCount = <short>bitCount;
    }
    /**
     * @Override
     */
    appendTo(bitArray: BitArray, text: Uint8Array): void {
        bitArray.appendBits(this.value, this.bitCount);
    }
    public /*final*/ add(value: int, bitCount: int): Token {
        return new SimpleToken(this, value, bitCount);
    }
    public /*final*/ addBinaryShift(start: int, byteCount: int): Token {
        // no-op can't binary shift a simple token
        return new SimpleToken(this, start, byteCount);
    }
    /**
     * @Override
     */
    public toString(): String {
        let value: int = this.value & ((1 << this.bitCount) - 1);
        value |= 1 << this.bitCount;
        return '<' + Integer.toBinaryString(value | (1 << this.bitCount)).substring(1) + '>';
    }
}
