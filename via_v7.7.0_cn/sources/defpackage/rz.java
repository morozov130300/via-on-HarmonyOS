package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class rz extends qz {
    public static final int A(List list, int i) {
        if (i >= 0 && i <= lz.j(list)) {
            return lz.j(list) - i;
        }
        throw new IndexOutOfBoundsException("Element index " + i + " must be in range [" + new qh1(0, lz.j(list)) + "].");
    }

    public static final int B(List list, int i) {
        return lz.j(list) - i;
    }

    public static final int C(List list, int i) {
        if (i >= 0 && i <= list.size()) {
            return list.size() - i;
        }
        throw new IndexOutOfBoundsException("Position index " + i + " must be in range [" + new qh1(0, list.size()) + "].");
    }

    public static List z(List list) {
        list.getClass();
        return new yh2(list);
    }
}
