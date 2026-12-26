package defpackage;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.EmptySet;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class iw2 extends hw2 {
    public static Set d() {
        return EmptySet.INSTANCE;
    }

    public static Set e(Object... objArr) {
        objArr.getClass();
        return (Set) c7.y(objArr, new LinkedHashSet(nq1.e(objArr.length)));
    }

    public static final Set f(Set set) {
        set.getClass();
        int size = set.size();
        if (size != 0) {
            return size != 1 ? set : hw2.c(set.iterator().next());
        }
        return d();
    }

    public static Set g(Object... objArr) {
        objArr.getClass();
        return c7.B(objArr);
    }
}
