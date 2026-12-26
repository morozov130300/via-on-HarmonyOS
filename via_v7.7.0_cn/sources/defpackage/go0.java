package defpackage;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class go0 extends lh3 {
    public static final int[] j = {0, 11, 13, 14, 19, 25, 28, 21, 22, 26};
    public final int[] i = new int[4];

    public static void s(StringBuilder sb, int i) throws NotFoundException {
        for (int i2 = 0; i2 < 10; i2++) {
            if (i == j[i2]) {
                sb.insert(0, (char) (i2 + 48));
                return;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // defpackage.lh3
    public int l(tc tcVar, int[] iArr, StringBuilder sb) throws NotFoundException {
        int[] iArr2 = this.i;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iN = tcVar.n();
        int i = iArr[1];
        int i2 = 0;
        for (int i3 = 0; i3 < 6 && i < iN; i3++) {
            int iJ = lh3.j(tcVar, iArr2, i, lh3.h);
            sb.append((char) ((iJ % 10) + 48));
            for (int i4 : iArr2) {
                i += i4;
            }
            if (iJ >= 10) {
                i2 |= 1 << (5 - i3);
            }
        }
        s(sb, i2);
        int i5 = lh3.n(tcVar, i, true, lh3.e)[1];
        for (int i6 = 0; i6 < 6 && i5 < iN; i6++) {
            sb.append((char) (lh3.j(tcVar, iArr2, i5, lh3.g) + 48));
            for (int i7 : iArr2) {
                i5 += i7;
            }
        }
        return i5;
    }

    @Override // defpackage.lh3
    public BarcodeFormat q() {
        return BarcodeFormat.EAN_13;
    }
}
