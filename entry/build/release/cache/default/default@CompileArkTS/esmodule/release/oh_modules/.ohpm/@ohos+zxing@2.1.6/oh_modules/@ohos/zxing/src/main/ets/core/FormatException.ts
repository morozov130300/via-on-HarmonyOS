import Exception from "@normalized:N&&&@ohos/zxing/src/main/ets/core/Exception&2.1.6";
/**
 * Custom Error class of type Exception.
 */
export default class FormatException extends Exception {
    static readonly kind: string = 'FormatException';
    static getFormatInstance(): FormatException {
        return new FormatException();
    }
}
