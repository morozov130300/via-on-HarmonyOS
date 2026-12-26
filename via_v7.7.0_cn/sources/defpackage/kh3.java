package defpackage;

import com.google.zxing.ReaderException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class kh3 {
    public static final int[] c = {1, 1, 2};
    public final ih3 a = new ih3();
    public final jh3 b = new jh3();

    public sh2 a(int i, tc tcVar, int i2) {
        int[] iArrN = lh3.n(tcVar, i2, false, c);
        try {
            return this.b.b(i, tcVar, iArrN);
        } catch (ReaderException unused) {
            return this.a.b(i, tcVar, iArrN);
        }
    }
}
