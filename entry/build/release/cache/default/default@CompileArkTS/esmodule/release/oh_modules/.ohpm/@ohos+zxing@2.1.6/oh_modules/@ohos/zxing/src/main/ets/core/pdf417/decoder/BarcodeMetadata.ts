import type { int } from '../../../customTypings';
// package com.google.zxing.pdf417.decoder;
/**
 * @author Guenther Grau
 */
export default /*final*/ class BarcodeMetadata {
    private /*final*/ columnCount: int;
    private /*final*/ errorCorrectionLevel: int;
    private /*final*/ rowCountUpperPart: int;
    private /*final*/ rowCountLowerPart: int;
    private /*final*/ rowCount: int;
    constructor(columnCount: int, rowCountUpperPart: int, rowCountLowerPart: int, errorCorrectionLevel: int) {
        this.columnCount = columnCount;
        this.errorCorrectionLevel = errorCorrectionLevel;
        this.rowCountUpperPart = rowCountUpperPart;
        this.rowCountLowerPart = rowCountLowerPart;
        this.rowCount = rowCountUpperPart + rowCountLowerPart;
    }
    getColumnCount(): int {
        return this.columnCount;
    }
    getErrorCorrectionLevel(): int {
        return this.errorCorrectionLevel;
    }
    getRowCount(): int {
        return this.rowCount;
    }
    getRowCountUpperPart(): int {
        return this.rowCountUpperPart;
    }
    getRowCountLowerPart(): int {
        return this.rowCountLowerPart;
    }
}
