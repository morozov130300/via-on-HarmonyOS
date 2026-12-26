package com.google.zxing.qrcode.decoder;

import com.google.zxing.FormatException;
import defpackage.t41;
import defpackage.vc;
import defpackage.xl3;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final vc a;
    public xl3 b;
    public t41 c;
    public boolean d;

    public a(vc vcVar) throws FormatException {
        int iK = vcVar.k();
        if (iK < 21 || (iK & 3) != 1) {
            throw FormatException.getFormatInstance();
        }
        this.a = vcVar;
    }

    public final int a(int i, int i2, int i3) {
        boolean z = this.d;
        vc vcVar = this.a;
        return z ? vcVar.i(i2, i) : vcVar.i(i, i2) ? (i3 << 1) | 1 : i3 << 1;
    }

    public void b() {
        int i = 0;
        while (i < this.a.m()) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < this.a.k(); i3++) {
                if (this.a.i(i, i3) != this.a.i(i3, i)) {
                    this.a.h(i3, i);
                    this.a.h(i, i3);
                }
            }
            i = i2;
        }
    }

    public byte[] c() throws FormatException {
        t41 t41VarD = d();
        xl3 xl3VarE = e();
        DataMask dataMask = DataMask.values()[t41VarD.c()];
        int iK = this.a.k();
        dataMask.unmaskBitMatrix(this.a, iK);
        vc vcVarA = xl3VarE.a();
        byte[] bArr = new byte[xl3VarE.h()];
        int i = iK - 1;
        boolean z = true;
        int i2 = i;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i2 > 0) {
            if (i2 == 6) {
                i2--;
            }
            for (int i6 = 0; i6 < iK; i6++) {
                int i7 = z ? i - i6 : i6;
                for (int i8 = 0; i8 < 2; i8++) {
                    int i9 = i2 - i8;
                    if (!vcVarA.i(i9, i7)) {
                        i4++;
                        i5 <<= 1;
                        if (this.a.i(i9, i7)) {
                            i5 |= 1;
                        }
                        if (i4 == 8) {
                            bArr[i3] = (byte) i5;
                            i3++;
                            i4 = 0;
                            i5 = 0;
                        }
                    }
                }
            }
            z = !z;
            i2 -= 2;
        }
        if (i3 == xl3VarE.h()) {
            return bArr;
        }
        throw FormatException.getFormatInstance();
    }

    public t41 d() throws FormatException {
        t41 t41Var = this.c;
        if (t41Var != null) {
            return t41Var;
        }
        int iA = 0;
        int iA2 = 0;
        for (int i = 0; i < 6; i++) {
            iA2 = a(i, 8, iA2);
        }
        int iA3 = a(8, 7, a(8, 8, a(7, 8, iA2)));
        for (int i2 = 5; i2 >= 0; i2--) {
            iA3 = a(8, i2, iA3);
        }
        int iK = this.a.k();
        int i3 = iK - 7;
        for (int i4 = iK - 1; i4 >= i3; i4--) {
            iA = a(8, i4, iA);
        }
        for (int i5 = iK - 8; i5 < iK; i5++) {
            iA = a(i5, 8, iA);
        }
        t41 t41VarA = t41.a(iA3, iA);
        this.c = t41VarA;
        if (t41VarA != null) {
            return t41VarA;
        }
        throw FormatException.getFormatInstance();
    }

    public xl3 e() throws FormatException {
        xl3 xl3Var = this.b;
        if (xl3Var != null) {
            return xl3Var;
        }
        int iK = this.a.k();
        int i = (iK - 17) / 4;
        if (i <= 6) {
            return xl3.i(i);
        }
        int i2 = iK - 11;
        int iA = 0;
        int iA2 = 0;
        for (int i3 = 5; i3 >= 0; i3--) {
            for (int i4 = iK - 9; i4 >= i2; i4--) {
                iA2 = a(i4, i3, iA2);
            }
        }
        xl3 xl3VarC = xl3.c(iA2);
        if (xl3VarC != null && xl3VarC.e() == iK) {
            this.b = xl3VarC;
            return xl3VarC;
        }
        for (int i5 = 5; i5 >= 0; i5--) {
            for (int i6 = iK - 9; i6 >= i2; i6--) {
                iA = a(i5, i6, iA);
            }
        }
        xl3 xl3VarC2 = xl3.c(iA);
        if (xl3VarC2 == null || xl3VarC2.e() != iK) {
            throw FormatException.getFormatInstance();
        }
        this.b = xl3VarC2;
        return xl3VarC2;
    }

    public void f() {
        if (this.c == null) {
            return;
        }
        DataMask.values()[this.c.c()].unmaskBitMatrix(this.a, this.a.k());
    }

    public void g(boolean z) {
        this.b = null;
        this.c = null;
        this.d = z;
    }
}
