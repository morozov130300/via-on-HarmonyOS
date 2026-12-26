package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class uf implements Comparator {
    public int c;

    public uf(int i) {
        this.c = i;
    }

    public static uf c(int i) {
        return new uf(i);
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(tf tfVar, tf tfVar2) {
        int iA;
        int iCompareTo = -1;
        if (tfVar.i() != tfVar2.i()) {
            return tfVar.i() ? -1 : 1;
        }
        if (tfVar.h() != tfVar2.h()) {
            return tfVar.h() ? -1 : 1;
        }
        if (this.c == 2 && (iA = f62.a(tfVar.g(), tfVar2.g())) != 0) {
            return iA;
        }
        int iCompare = Integer.compare(tfVar.f(), tfVar2.f());
        if (iCompare == 0) {
            iCompare = Long.compare(tfVar.d(), tfVar2.d());
        }
        if (iCompare == 0) {
            String strE = tfVar.e();
            String strE2 = tfVar2.e();
            if (strE != null) {
                iCompareTo = strE2 == null ? 1 : strE.compareTo(strE2);
            } else if (strE2 == null) {
                iCompareTo = 0;
            }
            iCompare = iCompareTo;
        }
        return this.c == 1 ? -iCompare : iCompare;
    }

    public int b() {
        return this.c;
    }

    public boolean d(int i) {
        if (this.c == i) {
            return false;
        }
        this.c = i;
        return true;
    }
}
