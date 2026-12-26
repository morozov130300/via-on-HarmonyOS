package defpackage;

import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class jw2 extends iw2 {
    public static Set h(Set set, Iterable iterable) {
        int size;
        set.getClass();
        iterable.getClass();
        Integer numP = mz.p(iterable);
        if (numP != null) {
            size = set.size() + numP.intValue();
        } else {
            size = set.size() * 2;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(nq1.e(size));
        linkedHashSet.addAll(set);
        qz.s(linkedHashSet, iterable);
        return linkedHashSet;
    }
}
