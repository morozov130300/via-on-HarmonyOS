package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class d00 {
    public static Comparator b(final y61... y61VarArr) {
        y61VarArr.getClass();
        if (y61VarArr.length > 0) {
            return new Comparator() { // from class: c00
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return d00.c(y61VarArr, obj, obj2);
                }
            };
        }
        py1.a("Failed requirement.");
        return null;
    }

    public static final int c(y61[] y61VarArr, Object obj, Object obj2) {
        return e(obj, obj2, y61VarArr);
    }

    public static int d(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    public static final int e(Object obj, Object obj2, y61[] y61VarArr) {
        for (y61 y61Var : y61VarArr) {
            int iD = d((Comparable) y61Var.invoke(obj), (Comparable) y61Var.invoke(obj2));
            if (iD != 0) {
                return iD;
            }
        }
        return 0;
    }
}
