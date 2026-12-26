package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class wr2 implements Comparator {
    public int[] c;

    public wr2(String str) {
        this.c = null;
        b(str);
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(rw2 rw2Var, rw2 rw2Var2) {
        int[] iArr = this.c;
        if (iArr != null && iArr.length != 0) {
            int iC = y6.c(iArr, rw2Var.d());
            int iC2 = y6.c(this.c, rw2Var2.d());
            if (iC2 >= 0 && iC >= 0) {
                if (iC < iC2) {
                    return -1;
                }
                return iC == iC2 ? 0 : 1;
            }
            if (iC >= 0) {
                return -1;
            }
            if (iC2 >= 0) {
                return 1;
            }
        }
        return 0;
    }

    public void b(String str) {
        this.c = f53.p(str, ',');
    }

    public wr2() {
        this(null);
    }
}
