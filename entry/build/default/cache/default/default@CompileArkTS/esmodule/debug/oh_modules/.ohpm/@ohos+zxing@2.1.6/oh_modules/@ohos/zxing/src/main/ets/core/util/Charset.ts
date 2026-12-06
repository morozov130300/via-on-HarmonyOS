import CharacterSetECI from "@normalized:N&&&@ohos/zxing/src/main/ets/core/common/CharacterSetECI&2.1.6";
/**
 * Just to make a shortcut between Java code and TS code.
 */
export default class Charset extends CharacterSetECI {
    public static forName(name: string): Charset {
        return this.getCharacterSetECIByName(name);
    }
}
