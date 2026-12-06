import type FinderPattern from './FinderPattern';
/**
 * <p>Encapsulates information about finder patterns in an image, including the location of
 * the three finder patterns, and their estimated module size.</p>
 *
 * @author Sean Owen
 */
export default class FinderPatternInfo {
    private bottomLeft: FinderPattern;
    private topLeft: FinderPattern;
    private topRight: FinderPattern;
    public constructor(patternCenters: FinderPattern[]) {
        this.bottomLeft = patternCenters[0];
        this.topLeft = patternCenters[1];
        this.topRight = patternCenters[2];
    }
    public getBottomLeft(): FinderPattern {
        return this.bottomLeft;
    }
    public getTopLeft(): FinderPattern {
        return this.topLeft;
    }
    public getTopRight(): FinderPattern {
        return this.topRight;
    }
}
