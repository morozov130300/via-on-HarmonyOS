package defpackage;

import java.lang.reflect.Array;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class we1 extends aa1 {
    public vc e;

    public we1(dq1 dq1Var) {
        super(dq1Var);
    }

    public static int[][] i(byte[] bArr, int i, int i2, int i3, int i4) {
        int i5 = 8;
        int i6 = i4 - 8;
        int i7 = i3 - 8;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i2, i);
        int i8 = 0;
        while (i8 < i2) {
            int i9 = i8 << 3;
            if (i9 > i6) {
                i9 = i6;
            }
            int i10 = 0;
            while (i10 < i) {
                int i11 = i10 << 3;
                if (i11 > i7) {
                    i11 = i7;
                }
                int i12 = (i9 * i3) + i11;
                int i13 = 255;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                while (i14 < i5) {
                    int i17 = i16;
                    int i18 = 0;
                    while (i18 < i5) {
                        int i19 = bArr[i12 + i18] & 255;
                        i15 += i19;
                        if (i19 < i13) {
                            i13 = i19;
                        }
                        if (i19 > i17) {
                            i17 = i19;
                        }
                        i18++;
                        i5 = 8;
                    }
                    if (i17 - i13 > 24) {
                        while (true) {
                            i14++;
                            i12 += i3;
                            if (i14 < 8) {
                                int i20 = 0;
                                for (int i21 = 8; i20 < i21; i21 = 8) {
                                    i15 += bArr[i12 + i20] & 255;
                                    i20++;
                                }
                            }
                        }
                    }
                    i14++;
                    i12 += i3;
                    i16 = i17;
                    i5 = 8;
                }
                int i22 = i15 >> 6;
                if (i16 - i13 <= 24) {
                    i22 = i13 / 2;
                    if (i8 > 0 && i10 > 0) {
                        int[] iArr2 = iArr[i8 - 1];
                        int i23 = i10 - 1;
                        int i24 = ((iArr2[i10] + (iArr[i8][i23] * 2)) + iArr2[i23]) / 4;
                        if (i13 < i24) {
                            i22 = i24;
                        }
                    }
                }
                iArr[i8][i10] = i22;
                i10++;
                i5 = 8;
            }
            i8++;
            i5 = 8;
        }
        return iArr;
    }

    public static void j(byte[] bArr, int i, int i2, int i3, int i4, int[][] iArr, vc vcVar) {
        int i5 = i4 - 8;
        int i6 = i3 - 8;
        for (int i7 = 0; i7 < i2; i7++) {
            int i8 = i7 << 3;
            int i9 = i8 > i5 ? i5 : i8;
            int iK = k(i7, i2 - 3);
            for (int i10 = 0; i10 < i; i10++) {
                int i11 = i10 << 3;
                int i12 = i11 > i6 ? i6 : i11;
                int iK2 = k(i10, i - 3);
                int i13 = 0;
                for (int i14 = -2; i14 <= 2; i14++) {
                    int[] iArr2 = iArr[iK + i14];
                    i13 += iArr2[iK2 - 2] + iArr2[iK2 - 1] + iArr2[iK2] + iArr2[iK2 + 1] + iArr2[2 + iK2];
                }
                l(bArr, i12, i9, i13 / 25, i3, vcVar);
            }
        }
    }

    public static int k(int i, int i2) {
        if (i < 2) {
            return 2;
        }
        return Math.min(i, i2);
    }

    public static void l(byte[] bArr, int i, int i2, int i3, int i4, vc vcVar) {
        int i5 = (i2 * i4) + i;
        int i6 = 0;
        while (i6 < 8) {
            for (int i7 = 0; i7 < 8; i7++) {
                if ((bArr[i5 + i7] & 255) <= i3) {
                    vcVar.n(i + i7, i2 + i6);
                }
            }
            i6++;
            i5 += i4;
        }
    }

    @Override // defpackage.oc
    public oc a(dq1 dq1Var) {
        return new we1(dq1Var);
    }

    @Override // defpackage.aa1, defpackage.oc
    public vc b() {
        vc vcVar = this.e;
        if (vcVar != null) {
            return vcVar;
        }
        dq1 dq1VarE = e();
        int iD = dq1VarE.d();
        int iA = dq1VarE.a();
        if (iD < 40 || iA < 40) {
            vc vcVarB = super.b();
            this.e = vcVarB;
            return vcVarB;
        }
        byte[] bArrB = dq1VarE.b();
        int i = iD >> 3;
        if ((iD & 7) != 0) {
            i++;
        }
        int i2 = i;
        int i3 = iA >> 3;
        if ((iA & 7) != 0) {
            i3++;
        }
        int i4 = i3;
        int[][] iArrI = i(bArrB, i2, i4, iD, iA);
        vc vcVar2 = new vc(iD, iA);
        j(bArrB, i2, i4, iD, iA, iArrI, vcVar2);
        this.e = vcVar2;
        return vcVar2;
    }
}
