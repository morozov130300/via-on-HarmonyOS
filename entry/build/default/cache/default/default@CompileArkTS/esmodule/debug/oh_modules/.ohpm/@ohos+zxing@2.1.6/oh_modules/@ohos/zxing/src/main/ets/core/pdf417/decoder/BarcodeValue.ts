import PDF417Common from "@normalized:N&&&@ohos/zxing/src/main/ets/core/pdf417/PDF417Common&2.1.6";
import type { int, Collection } from '../../../customTypings';
// import java.util.ArrayList;
// import java.util.Collection;
// import java.util.HashMap;
// import java.util.Map;
// import java.util.Map.Entry;
/**
 * @author Guenther Grau
 */
export default /*final*/ class BarcodeValue {
    private /*final*/ values = new Map<int, int>();
    /**
     * Add an occurrence of a value
     */
    setValue(value: int): void {
        value = Math.trunc(value);
        let confidence: int = this.values.get(value);
        if (confidence == null) {
            confidence = 0;
        }
        confidence++;
        this.values.set(value, confidence);
    }
    /**
     * Determines the maximum occurrence of a set value and returns all values which were set with this occurrence.
     * @return an array of int, containing the values with the highest occurrence, or null, if no value was set
     */
    getValue(): Int32Array {
        let maxConfidence: int = -1;
        let result: Collection<int> = new Array<int>();
        this.values.forEach((value, key) => {
            const entry = {
                getKey: () => key,
                getValue: () => value,
            };
            if (entry.getValue() > maxConfidence) {
                maxConfidence = entry.getValue();
                result = [];
                result.push(entry.getKey());
            }
            else if (entry.getValue() === maxConfidence) {
                result.push(entry.getKey());
            }
        });
        return PDF417Common.toIntArray(result);
    }
    getConfidence(value: int): int {
        return this.values.get(value);
    }
}
