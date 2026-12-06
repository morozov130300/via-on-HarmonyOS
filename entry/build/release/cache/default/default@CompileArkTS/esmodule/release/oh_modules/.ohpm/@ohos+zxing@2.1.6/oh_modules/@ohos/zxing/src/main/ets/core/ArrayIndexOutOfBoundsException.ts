import IndexOutOfBoundsException from "@normalized:N&&&@ohos/zxing/src/main/ets/core/IndexOutOfBoundsException&2.1.6";
/**
 * Custom Error class of type Exception.
 */
export default class ArrayIndexOutOfBoundsException extends IndexOutOfBoundsException {
    static readonly kind: string = 'ArrayIndexOutOfBoundsException';
    constructor(public index: number = undefined, public message: string = undefined) {
        super(message);
    }
}
