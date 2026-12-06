import Exception from "@normalized:N&&&@ohos/zxing/src/main/ets/core/Exception&2.1.6";
/**
 * Custom Error class of type Exception.
 */
export default class ChecksumException extends Exception {
    static readonly kind: string = 'ChecksumException';
    static getChecksumInstance(): ChecksumException {
        return new ChecksumException();
    }
}
