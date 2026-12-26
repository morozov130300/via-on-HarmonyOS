package defpackage;

import com.google.zxing.DecodeHintType;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class df0 implements wd0 {
    public Collection a;
    public Map b;
    public String c;
    public int d;

    public df0(int i) {
        this(bb.a(i));
    }

    @Override // defpackage.wd0
    public ud0 a(Map map) {
        EnumMap enumMap = new EnumMap(DecodeHintType.class);
        enumMap.putAll(map);
        Map map2 = this.b;
        if (map2 != null) {
            enumMap.putAll(map2);
        }
        Collection collection = this.a;
        if (collection != null) {
            enumMap.put(DecodeHintType.POSSIBLE_FORMATS, collection);
        }
        String str = this.c;
        if (str != null) {
            enumMap.put(DecodeHintType.CHARACTER_SET, str);
        }
        pt1 pt1Var = new pt1();
        pt1Var.e(enumMap);
        int i = this.d;
        if (i == 0) {
            return new ud0(pt1Var);
        }
        if (i != 1) {
            return i != 2 ? new ud0(pt1Var) : new ft1(pt1Var);
        }
        return new ci1(pt1Var);
    }

    public df0() {
    }

    public df0(Collection collection) {
        this.a = collection;
    }
}
