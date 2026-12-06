import type { int } from '../../../customTypings';
// package com.google.zxing.pdf417.decoder;
/**
 * @author Guenther Grau
 */
export default /*final*/ class Codeword {
    private static /*final*/ BARCODE_ROW_UNKNOWN: int = -1;
    private /*final*/ startX: int;
    private /*final*/ endX: int;
    private /*final*/ bucket: int;
    private /*final*/ value: int;
    private rowNumber: int = Codeword.BARCODE_ROW_UNKNOWN;
    constructor(startX: int, endX: int, bucket: int, value: int) {
        this.startX = Math.trunc(startX);
        this.endX = Math.trunc(endX);
        this.bucket = Math.trunc(bucket);
        this.value = Math.trunc(value);
    }
    hasValidRowNumber(): boolean {
        return this.isValidRowNumber(this.rowNumber);
    }
    isValidRowNumber(rowNumber: int): boolean {
        return rowNumber !== Codeword.BARCODE_ROW_UNKNOWN && this.bucket === (rowNumber % 3) * 3;
    }
    setRowNumberAsRowIndicatorColumn(): void {
        this.rowNumber = Math.trunc((Math.trunc(this.value / 30)) * 3 + Math.trunc(this.bucket / 3));
    }
    getWidth(): int {
        return this.endX - this.startX;
    }
    getStartX(): int {
        return this.startX;
    }
    getEndX(): int {
        return this.endX;
    }
    getBucket(): int {
        return this.bucket;
    }
    getValue(): int {
        return this.value;
    }
    getRowNumber(): int {
        return this.rowNumber;
    }
    setRowNumber(rowNumber: int): void {
        this.rowNumber = rowNumber;
    }
    //   @Override
    public toString(): string {
        return this.rowNumber + '|' + this.value;
    }
}
