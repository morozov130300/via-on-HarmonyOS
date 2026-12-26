package defpackage;

import com.google.zxing.BarcodeFormat;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class io0 extends lh3 {
    public final int[] i = new int[4];

    @Override // defpackage.lh3
    public int l(tc tcVar, int[] iArr, StringBuilder sb) {
        int[] iArr2 = this.i;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iN = tcVar.n();
        int i = iArr[1];
        for (int i2 = 0; i2 < 4 && i < iN; i2++) {
            sb.append((char) (lh3.j(tcVar, iArr2, i, lh3.g) + 48));
            for (int i3 : iArr2) {
                i += i3;
            }
        }
        int i4 = lh3.n(tcVar, i, true, lh3.e)[1];
        for (int i5 = 0; i5 < 4 && i4 < iN; i5++) {
            sb.append((char) (lh3.j(tcVar, iArr2, i4, lh3.g) + 48));
            for (int i6 : iArr2) {
                i4 += i6;
            }
        }
        return i4;
    }

    @Override // defpackage.lh3
    public BarcodeFormat q() {
        return BarcodeFormat.EAN_8;
    }
}
