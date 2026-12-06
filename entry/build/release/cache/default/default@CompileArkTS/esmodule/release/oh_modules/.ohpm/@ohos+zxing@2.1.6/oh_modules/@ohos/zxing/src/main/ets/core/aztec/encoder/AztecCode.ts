import type BitMatrix from '../../common/BitMatrix';
import type { int } from '../../../customTypings';
/**
 * Aztec 2D code representation
 *
 * @author Rustam Abdullaev
 */
export default /*public final*/ class AztecCode {
    private compact: boolean;
    private size: int;
    private layers: int;
    private codeWords: int;
    private matrix: BitMatrix;
    /**
     * @return {@code true} if compact instead of full mode
     */
    public isCompact(): boolean {
        return this.compact;
    }
    public setCompact(compact: boolean): void {
        this.compact = compact;
    }
    /**
     * @return size in pixels (width and height)
     */
    public getSize(): int {
        return this.size;
    }
    public setSize(size: int): void {
        this.size = size;
    }
    /**
     * @return number of levels
     */
    public getLayers(): int {
        return this.layers;
    }
    public setLayers(layers: int): void {
        this.layers = layers;
    }
    /**
     * @return number of data codewords
     */
    public getCodeWords(): int {
        return this.codeWords;
    }
    public setCodeWords(codeWords: int): void {
        this.codeWords = codeWords;
    }
    /**
     * @return the symbol image
     */
    public getMatrix(): BitMatrix {
        return this.matrix;
    }
    public setMatrix(matrix: BitMatrix): void {
        this.matrix = matrix;
    }
}
