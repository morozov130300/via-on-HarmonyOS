package defpackage;

import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class rb0 {
    public final int a;
    public final byte[] b;

    public rb0(int i, byte[] bArr) {
        this.a = i;
        this.b = bArr;
    }

    public static rb0[] b(byte[] bArr, xl3 xl3Var, ErrorCorrectionLevel errorCorrectionLevel) {
        if (bArr.length != xl3Var.h()) {
            throw new IllegalArgumentException();
        }
        xl3.b bVarF = xl3Var.f(errorCorrectionLevel);
        xl3.a[] aVarArrA = bVarF.a();
        int iA = 0;
        for (xl3.a aVar : aVarArrA) {
            iA += aVar.a();
        }
        rb0[] rb0VarArr = new rb0[iA];
        int i = 0;
        for (xl3.a aVar2 : aVarArrA) {
            int i2 = 0;
            while (i2 < aVar2.a()) {
                int iB = aVar2.b();
                rb0VarArr[i] = new rb0(iB, new byte[bVarF.b() + iB]);
                i2++;
                i++;
            }
        }
        int length = rb0VarArr[0].b.length;
        int i3 = iA - 1;
        while (i3 >= 0 && rb0VarArr[i3].b.length != length) {
            i3--;
        }
        int i4 = i3 + 1;
        int iB2 = length - bVarF.b();
        int i5 = 0;
        for (int i6 = 0; i6 < iB2; i6++) {
            int i7 = 0;
            while (i7 < i) {
                rb0VarArr[i7].b[i6] = bArr[i5];
                i7++;
                i5++;
            }
        }
        int i8 = i4;
        while (i8 < i) {
            rb0VarArr[i8].b[iB2] = bArr[i5];
            i8++;
            i5++;
        }
        int length2 = rb0VarArr[0].b.length;
        while (iB2 < length2) {
            int i9 = 0;
            while (i9 < i) {
                rb0VarArr[i9].b[i9 < i4 ? iB2 : iB2 + 1] = bArr[i5];
                i9++;
                i5++;
            }
            iB2++;
        }
        return rb0VarArr;
    }

    public byte[] a() {
        return this.b;
    }

    public int c() {
        return this.a;
    }
}
