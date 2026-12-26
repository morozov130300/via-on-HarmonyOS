package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class zh1 implements Comparator {
    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(xh1 xh1Var, xh1 xh1Var2) {
        int size = xh1Var2.size() - xh1Var.size();
        return size == 0 ? xh1Var.b() - xh1Var2.b() : size;
    }
}
