import type ResultPoint from '../ResultPoint';
import type BitMatrix from '../common/BitMatrix';
import DetectorResult from "@normalized:N&&&@ohos/zxing/src/main/ets/core/common/DetectorResult&2.1.6";
/**
 * <p>Extends {@link DetectorResult} with more information specific to the Aztec format,
 * like the number of layers and whether it's compact.</p>
 *
 * @author Sean Owen
 */
export default class AztecDetectorResult extends DetectorResult {
    private compact: boolean;
    private nbDatablocks: number;
    private nbLayers: number;
    public constructor(bits: BitMatrix, points: ResultPoint[], compact: boolean, nbDatablocks: number, nbLayers: number) {
        super(bits, points);
        this.compact = compact;
        this.nbDatablocks = nbDatablocks;
        this.nbLayers = nbLayers;
    }
    public getNbLayers(): number {
        return this.nbLayers;
    }
    public getNbDatablocks(): number {
        return this.nbDatablocks;
    }
    public isCompact(): boolean {
        return this.compact;
    }
}
