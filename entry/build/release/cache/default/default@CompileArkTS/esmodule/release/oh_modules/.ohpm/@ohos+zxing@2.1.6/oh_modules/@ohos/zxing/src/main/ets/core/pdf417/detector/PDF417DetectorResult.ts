import type ResultPoint from '../../ResultPoint';
import type BitMatrix from '../../common/BitMatrix';
// import java.util.List;
/**
 * @author Guenther Grau
 */
export default /*public final*/ class PDF417DetectorResult {
    private /*final*/ bits: BitMatrix;
    private /*final*/ points: ResultPoint[][];
    constructor(bits: BitMatrix, points: ResultPoint[][]) {
        this.bits = bits;
        this.points = points;
    }
    public getBits(): BitMatrix {
        return this.bits;
    }
    public getPoints(): ResultPoint[][] {
        return this.points;
    }
}
