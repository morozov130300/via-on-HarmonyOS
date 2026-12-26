package defpackage;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class nc2 extends d0 {
    public static final int[] i = {1, 10, 34, 70, 126};
    public static final int[] j = {4, 20, 48, 81};
    public static final int[] k = {0, 161, 961, 2015, 2715};
    public static final int[] l = {0, 336, 1036, 1516};
    public static final int[] m = {8, 6, 4, 3, 1};
    public static final int[] n = {2, 4, 6, 8};
    public static final int[][] o = {new int[]{3, 8, 2, 1}, new int[]{3, 5, 5, 1}, new int[]{3, 3, 7, 1}, new int[]{3, 1, 9, 1}, new int[]{2, 7, 4, 1}, new int[]{2, 5, 6, 1}, new int[]{2, 3, 8, 1}, new int[]{1, 5, 7, 1}, new int[]{1, 3, 9, 1}};
    public final List g = new ArrayList();
    public final List h = new ArrayList();

    public static void r(Collection collection, k22 k22Var) {
        if (k22Var == null) {
            return;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            k22 k22Var2 = (k22) it.next();
            if (k22Var2.b() == k22Var.b()) {
                k22Var2.e();
                return;
            }
        }
        collection.add(k22Var);
    }

    public static boolean t(k22 k22Var, k22 k22Var2) {
        int iA = (k22Var.a() + (k22Var2.a() * 16)) % 79;
        int iC = (k22Var.d().c() * 9) + k22Var2.d().c();
        if (iC > 72) {
            iC--;
        }
        if (iC > 8) {
            iC--;
        }
        return iA == iC;
    }

    public static sh2 u(k22 k22Var, k22 k22Var2) {
        String strValueOf = String.valueOf((((long) k22Var.b()) * 4537077) + ((long) k22Var2.b()));
        StringBuilder sb = new StringBuilder(14);
        for (int length = 13 - strValueOf.length(); length > 0; length--) {
            sb.append('0');
        }
        sb.append(strValueOf);
        int i2 = 0;
        for (int i3 = 0; i3 < 13; i3++) {
            int iCharAt = sb.charAt(i3) - '0';
            if ((i3 & 1) == 0) {
                iCharAt *= 3;
            }
            i2 += iCharAt;
        }
        int i4 = 10 - (i2 % 10);
        if (i4 == 10) {
            i4 = 0;
        }
        sb.append(i4);
        th2[] th2VarArrA = k22Var.d().a();
        th2[] th2VarArrA2 = k22Var2.d().a();
        sh2 sh2Var = new sh2(sb.toString(), null, new th2[]{th2VarArrA[0], th2VarArrA[1], th2VarArrA2[0], th2VarArrA2[1]}, BarcodeFormat.RSS_14);
        sh2Var.h(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]e0");
        return sh2Var;
    }

    @Override // defpackage.vz1
    public sh2 c(int i2, tc tcVar, Map map) throws NotFoundException {
        r(this.g, w(tcVar, false, i2, map));
        tcVar.r();
        r(this.h, w(tcVar, true, i2, map));
        tcVar.r();
        for (k22 k22Var : this.g) {
            if (k22Var.c() > 1) {
                for (k22 k22Var2 : this.h) {
                    if (k22Var2.c() > 1 && t(k22Var, k22Var2)) {
                        return u(k22Var, k22Var2);
                    }
                }
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // defpackage.vz1, defpackage.de2
    public void reset() {
        this.g.clear();
        this.h.clear();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0025 A[PHI: r6 r7
  0x0025: PHI (r6v9 boolean) = (r6v3 boolean), (r6v13 boolean) binds: [B:26:0x0040, B:11:0x0023] A[DONT_GENERATE, DONT_INLINE]
  0x0025: PHI (r7v9 boolean) = (r7v1 boolean), (r7v11 boolean) binds: [B:26:0x0040, B:11:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:14:0x002a A[PHI: r6 r7
  0x002a: PHI (r6v7 boolean) = (r6v3 boolean), (r6v13 boolean) binds: [B:28:0x0043, B:13:0x0028] A[DONT_GENERATE, DONT_INLINE]
  0x002a: PHI (r7v5 boolean) = (r7v1 boolean), (r7v11 boolean) binds: [B:28:0x0043, B:13:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:16:0x002d A[PHI: r6 r7
  0x002d: PHI (r6v5 boolean) = (r6v3 boolean), (r6v13 boolean) binds: [B:28:0x0043, B:13:0x0028] A[DONT_GENERATE, DONT_INLINE]
  0x002d: PHI (r7v3 boolean) = (r7v1 boolean), (r7v11 boolean) binds: [B:28:0x0043, B:13:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    public final void s(boolean z, int i2) throws NotFoundException {
        boolean z2;
        boolean z3;
        boolean z4;
        int iD = mr1.d(m());
        int iD2 = mr1.d(k());
        boolean z5 = true;
        if (z) {
            if (iD > 12) {
                z5 = false;
                z2 = true;
            } else {
                z5 = iD < 4;
                z2 = false;
            }
            if (iD2 > 12) {
                z3 = false;
                z4 = true;
            } else {
                if (iD2 < 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = false;
            }
        } else {
            if (iD > 11) {
                z5 = false;
                z2 = true;
            } else {
                z5 = iD < 5;
                z2 = false;
            }
            if (iD2 > 10) {
                z3 = false;
                z4 = true;
            } else {
                if (iD2 < 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = false;
            }
        }
        int i3 = (iD + iD2) - i2;
        boolean z6 = (iD & 1) == z;
        boolean z7 = (iD2 & 1) == 1;
        if (i3 != -1) {
            if (i3 != 0) {
                if (i3 != 1) {
                    throw NotFoundException.getNotFoundInstance();
                }
                if (z6) {
                    if (z7) {
                        throw NotFoundException.getNotFoundInstance();
                    }
                    z2 = true;
                } else {
                    if (!z7) {
                        throw NotFoundException.getNotFoundInstance();
                    }
                    z5 = z5;
                    z4 = true;
                }
            } else if (z6) {
                if (!z7) {
                    throw NotFoundException.getNotFoundInstance();
                }
                if (iD < iD2) {
                    z4 = true;
                } else {
                    z3 = true;
                    z2 = true;
                }
            } else {
                if (z7) {
                    throw NotFoundException.getNotFoundInstance();
                }
                z5 = z5;
            }
        } else if (z6) {
            if (z7) {
                throw NotFoundException.getNotFoundInstance();
            }
        } else {
            if (!z7) {
                throw NotFoundException.getNotFoundInstance();
            }
            z5 = z5;
            z3 = true;
        }
        if (z5) {
            if (z2) {
                throw NotFoundException.getNotFoundInstance();
            }
            d0.o(m(), n());
        }
        if (z2) {
            d0.h(m(), n());
        }
        if (z3) {
            if (z4) {
                throw NotFoundException.getNotFoundInstance();
            }
            d0.o(k(), n());
        }
        if (z4) {
            d0.h(k(), l());
        }
    }

    public final sb0 v(tc tcVar, y21 y21Var, boolean z) throws NotFoundException {
        int[] iArrI = i();
        Arrays.fill(iArrI, 0);
        if (z) {
            vz1.g(tcVar, y21Var.b()[0], iArrI);
        } else {
            vz1.f(tcVar, y21Var.b()[1], iArrI);
            int i2 = 0;
            for (int length = iArrI.length - 1; i2 < length; length--) {
                int i3 = iArrI[i2];
                iArrI[i2] = iArrI[length];
                iArrI[length] = i3;
                i2++;
            }
        }
        int i4 = z ? 16 : 15;
        float fD = mr1.d(iArrI) / i4;
        int[] iArrM = m();
        int[] iArrK = k();
        float[] fArrN = n();
        float[] fArrL = l();
        for (int i5 = 0; i5 < iArrI.length; i5++) {
            float f = iArrI[i5] / fD;
            int i6 = (int) (0.5f + f);
            if (i6 < 1) {
                i6 = 1;
            } else if (i6 > 8) {
                i6 = 8;
            }
            int i7 = i5 / 2;
            if ((i5 & 1) == 0) {
                iArrM[i7] = i6;
                fArrN[i7] = f - i6;
            } else {
                iArrK[i7] = i6;
                fArrL[i7] = f - i6;
            }
        }
        s(z, i4);
        int i8 = 0;
        int i9 = 0;
        for (int length2 = iArrM.length - 1; length2 >= 0; length2--) {
            int i10 = iArrM[length2];
            i8 = (i8 * 9) + i10;
            i9 += i10;
        }
        int i11 = 0;
        int i12 = 0;
        for (int length3 = iArrK.length - 1; length3 >= 0; length3--) {
            int i13 = iArrK[length3];
            i11 = (i11 * 9) + i13;
            i12 += i13;
        }
        int i14 = i8 + (i11 * 3);
        if (!z) {
            if ((i12 & 1) != 0 || i12 > 10 || i12 < 4) {
                throw NotFoundException.getNotFoundInstance();
            }
            int i15 = (10 - i12) / 2;
            int i16 = n[i15];
            return new sb0((pc2.b(iArrK, 9 - i16, false) * j[i15]) + pc2.b(iArrM, i16, true) + l[i15], i14);
        }
        if ((i9 & 1) != 0 || i9 > 12 || i9 < 4) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i17 = (12 - i9) / 2;
        int i18 = m[i17];
        return new sb0((pc2.b(iArrM, i18, false) * i[i17]) + pc2.b(iArrK, 9 - i18, true) + k[i17], i14);
    }

    public final k22 w(tc tcVar, boolean z, int i2, Map map) {
        try {
            y21 y21VarY = y(tcVar, i2, z, x(tcVar, z));
            uh2 uh2Var = map == null ? null : (uh2) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
            if (uh2Var != null) {
                int[] iArrB = y21VarY.b();
                float fN = ((iArrB[0] + iArrB[1]) - 1) / 2.0f;
                if (z) {
                    fN = (tcVar.n() - 1) - fN;
                }
                uh2Var.a(new th2(fN, i2));
            }
            sb0 sb0VarV = v(tcVar, y21VarY, true);
            sb0 sb0VarV2 = v(tcVar, y21VarY, false);
            return new k22((sb0VarV.b() * 1597) + sb0VarV2.b(), sb0VarV.a() + (sb0VarV2.a() * 4), y21VarY);
        } catch (NotFoundException unused) {
            return null;
        }
    }

    public final int[] x(tc tcVar, boolean z) throws NotFoundException {
        int[] iArrJ = j();
        iArrJ[0] = 0;
        iArrJ[1] = 0;
        iArrJ[2] = 0;
        iArrJ[3] = 0;
        int iN = tcVar.n();
        int i2 = 0;
        boolean z2 = false;
        while (i2 < iN) {
            z2 = !tcVar.k(i2);
            if (z == z2) {
                break;
            }
            i2++;
        }
        int i3 = i2;
        int i4 = 0;
        while (i2 < iN) {
            if (tcVar.k(i2) != z2) {
                iArrJ[i4] = iArrJ[i4] + 1;
            } else {
                if (i4 != 3) {
                    i4++;
                } else {
                    if (d0.p(iArrJ)) {
                        return new int[]{i3, i2};
                    }
                    i3 += iArrJ[0] + iArrJ[1];
                    iArrJ[0] = iArrJ[2];
                    iArrJ[1] = iArrJ[3];
                    iArrJ[2] = 0;
                    iArrJ[3] = 0;
                    i4--;
                }
                iArrJ[i4] = 1;
                z2 = !z2;
            }
            i2++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final y21 y(tc tcVar, int i2, boolean z, int[] iArr) throws NotFoundException {
        int i3;
        boolean zK = tcVar.k(iArr[0]);
        int i4 = iArr[0] - 1;
        while (i4 >= 0 && zK != tcVar.k(i4)) {
            i4--;
        }
        int i5 = i4 + 1;
        int i6 = iArr[0] - i5;
        int[] iArrJ = j();
        System.arraycopy(iArrJ, 0, iArrJ, 1, iArrJ.length - 1);
        iArrJ[0] = i6;
        int iQ = d0.q(iArrJ, o);
        int iN = iArr[1];
        if (z) {
            int iN2 = (tcVar.n() - 1) - i5;
            iN = (tcVar.n() - 1) - iN;
            i3 = iN2;
        } else {
            i3 = i5;
        }
        return new y21(iQ, new int[]{i5, iArr[1]}, i3, iN, i2);
    }
}
