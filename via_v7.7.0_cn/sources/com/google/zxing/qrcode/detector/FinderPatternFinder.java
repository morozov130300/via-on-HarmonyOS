package com.google.zxing.qrcode.detector;

import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import defpackage.th2;
import defpackage.uh2;
import defpackage.vc;
import defpackage.x21;
import defpackage.z21;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class FinderPatternFinder {
    public static final EstimatedModuleComparator h = new EstimatedModuleComparator();
    public final vc a;
    public final List b;
    public final boolean c;
    public boolean d;
    public boolean e;
    public final int[] f;
    public final uh2 g;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class EstimatedModuleComparator implements Comparator<x21>, Serializable {
        public EstimatedModuleComparator() {
        }

        @Override // java.util.Comparator
        public int compare(x21 x21Var, x21 x21Var2) {
            return Float.compare(x21Var.i(), x21Var2.i());
        }
    }

    public FinderPatternFinder(vc vcVar, uh2 uh2Var, boolean z) {
        this.c = z;
        this.a = vcVar;
        this.b = new ArrayList();
        this.f = new int[5];
        this.g = uh2Var;
    }

    public static float a(int[] iArr, int i) {
        return ((i - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    public static void e(int[] iArr) {
        Arrays.fill(iArr, 0);
    }

    public static void f(int[] iArr) {
        iArr[0] = iArr[2];
        iArr[1] = iArr[3];
        iArr[2] = iArr[4];
        iArr[3] = 1;
        iArr[4] = 0;
    }

    public static boolean i(int[] iArr) {
        int i = 0;
        for (int i2 = 0; i2 < 5; i2++) {
            int i3 = iArr[i2];
            if (i3 == 0) {
                return false;
            }
            i += i3;
        }
        if (i < 7) {
            return false;
        }
        float f = i / 7.0f;
        float f2 = f / 2.0f;
        return Math.abs(f - ((float) iArr[0])) < f2 && Math.abs(f - ((float) iArr[1])) < f2 && Math.abs((f * 3.0f) - ((float) iArr[2])) < 3.0f * f2 && Math.abs(f - ((float) iArr[3])) < f2 && Math.abs(f - ((float) iArr[4])) < f2;
    }

    public static boolean j(int[] iArr) {
        int i = 0;
        for (int i2 = 0; i2 < 5; i2++) {
            int i3 = iArr[i2];
            if (i3 == 0) {
                return false;
            }
            i += i3;
        }
        if (i < 7) {
            return false;
        }
        float f = i / 7.0f;
        float f2 = f / 1.333f;
        return Math.abs(f - ((float) iArr[0])) < f2 && Math.abs(f - ((float) iArr[1])) < f2 && Math.abs((f * 3.0f) - ((float) iArr[2])) < 3.0f * f2 && Math.abs(f - ((float) iArr[3])) < f2 && Math.abs(f - ((float) iArr[4])) < f2;
    }

    public static boolean p(int[] iArr, boolean z) {
        int i = iArr[1];
        float f = ((iArr[2] + i) + iArr[3]) / 5.0f;
        float f2 = (z ? 0.6f : 0.35f) * f;
        if (f >= 1.0f) {
            float f3 = f - f2;
            if (iArr[0] > f3 && iArr[4] > f3 && Math.abs(i - f) < f2 && Math.abs(iArr[2] - (f * 3.0f)) < 3.0f * f2 && Math.abs(iArr[3] - f) < f2) {
                return true;
            }
        }
        return false;
    }

    public static double s(x21 x21Var, x21 x21Var2) {
        double dC = x21Var.c() - x21Var2.c();
        double d = x21Var.d() - x21Var2.d();
        return (dC * dC) + (d * d);
    }

    public final boolean b(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int[] iArrK = k();
        int i6 = 0;
        while (i >= i6 && i2 >= i6 && this.a.i(i2 - i6, i - i6)) {
            iArrK[2] = iArrK[2] + 1;
            i6++;
        }
        if (iArrK[2] == 0) {
            return false;
        }
        while (i >= i6 && i2 >= i6 && !this.a.i(i2 - i6, i - i6)) {
            iArrK[1] = iArrK[1] + 1;
            i6++;
        }
        if (iArrK[1] == 0) {
            return false;
        }
        while (i >= i6 && i2 >= i6 && this.a.i(i2 - i6, i - i6)) {
            iArrK[0] = iArrK[0] + 1;
            i6++;
        }
        if (iArrK[0] == 0) {
            return false;
        }
        int iK = this.a.k();
        int iM = this.a.m();
        int i7 = 1;
        while (true) {
            int i8 = i + i7;
            if (i8 >= iK || (i5 = i2 + i7) >= iM || !this.a.i(i5, i8)) {
                break;
            }
            iArrK[2] = iArrK[2] + 1;
            i7++;
        }
        while (true) {
            int i9 = i + i7;
            if (i9 >= iK || (i4 = i2 + i7) >= iM || this.a.i(i4, i9)) {
                break;
            }
            iArrK[3] = iArrK[3] + 1;
            i7++;
        }
        if (iArrK[3] == 0) {
            return false;
        }
        while (true) {
            int i10 = i + i7;
            if (i10 >= iK || (i3 = i2 + i7) >= iM || !this.a.i(i3, i10)) {
                break;
            }
            iArrK[4] = iArrK[4] + 1;
            i7++;
        }
        if (iArrK[4] == 0) {
            return false;
        }
        return this.c ? p(iArrK, true) : j(iArrK);
    }

    public final float c(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        vc vcVar = this.a;
        int iM = vcVar.m();
        int[] iArrK = k();
        int i8 = i;
        while (i8 >= 0 && vcVar.i(i8, i2)) {
            iArrK[2] = iArrK[2] + 1;
            i8--;
        }
        if (i8 < 0) {
            return Float.NaN;
        }
        while (i8 >= 0 && !vcVar.i(i8, i2)) {
            int i9 = iArrK[1];
            if (i9 > i3) {
                break;
            }
            iArrK[1] = i9 + 1;
            i8--;
        }
        if (i8 >= 0 && iArrK[1] <= i3) {
            while (i8 >= 0 && vcVar.i(i8, i2) && (i7 = iArrK[0]) <= i3) {
                iArrK[0] = i7 + 1;
                i8--;
            }
            if (!this.c && iArrK[0] > i3) {
                return Float.NaN;
            }
            int i10 = i + 1;
            while (i10 < iM && vcVar.i(i10, i2)) {
                iArrK[2] = iArrK[2] + 1;
                i10++;
            }
            if (i10 == iM) {
                return Float.NaN;
            }
            while (i10 < iM && !vcVar.i(i10, i2) && (i6 = iArrK[3]) < i3) {
                iArrK[3] = i6 + 1;
                i10++;
            }
            if (i10 != iM && iArrK[3] < i3) {
                while (i10 < iM && vcVar.i(i10, i2) && (i5 = iArrK[4]) < i3) {
                    iArrK[4] = i5 + 1;
                    i10++;
                }
                if ((this.c || iArrK[4] < i3) && Math.abs(q(iArrK) - i4) * 5 < i4 && o(iArrK)) {
                    return a(iArrK, i10);
                }
            }
        }
        return Float.NaN;
    }

    public final float d(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        vc vcVar = this.a;
        int iK = vcVar.k();
        int[] iArrK = k();
        int i8 = i;
        while (i8 >= 0 && vcVar.i(i2, i8)) {
            iArrK[2] = iArrK[2] + 1;
            i8--;
        }
        if (i8 < 0) {
            return Float.NaN;
        }
        while (i8 >= 0 && !vcVar.i(i2, i8)) {
            int i9 = iArrK[1];
            if (i9 > i3) {
                break;
            }
            iArrK[1] = i9 + 1;
            i8--;
        }
        if (i8 >= 0 && iArrK[1] <= i3) {
            while (i8 >= 0 && vcVar.i(i2, i8) && (i7 = iArrK[0]) <= i3) {
                iArrK[0] = i7 + 1;
                i8--;
            }
            if (!this.c && iArrK[0] > i3) {
                return Float.NaN;
            }
            int i10 = i + 1;
            while (i10 < iK && vcVar.i(i2, i10)) {
                iArrK[2] = iArrK[2] + 1;
                i10++;
            }
            if (i10 == iK) {
                return Float.NaN;
            }
            while (i10 < iK && !vcVar.i(i2, i10) && (i6 = iArrK[3]) < i3) {
                iArrK[3] = i6 + 1;
                i10++;
            }
            if (i10 != iK && iArrK[3] < i3) {
                while (i10 < iK && vcVar.i(i2, i10) && (i5 = iArrK[4]) < i3) {
                    iArrK[4] = i5 + 1;
                    i10++;
                }
                if ((this.c || iArrK[4] < i3) && Math.abs(q(iArrK) - i4) * 5 < i4 * 2 && o(iArrK)) {
                    return a(iArrK, i10);
                }
            }
        }
        return Float.NaN;
    }

    public final z21 g(Map map) throws NotFoundException {
        boolean z = map != null && map.containsKey(DecodeHintType.TRY_HARDER);
        int iK = this.a.k();
        int iM = this.a.m();
        int i = (iK * 3) / 388;
        if (i < 3 || z) {
            i = 3;
        }
        int[] iArr = new int[5];
        int i2 = i - 1;
        boolean zN = false;
        while (i2 < iK && !zN) {
            e(iArr);
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i3 >= iM) {
                    break;
                }
                if (this.a.i(i3, i2)) {
                    if ((i4 & 1) == 1) {
                        i4++;
                    }
                    iArr[i4] = iArr[i4] + 1;
                } else if ((i4 & 1) != 0) {
                    iArr[i4] = iArr[i4] + 1;
                } else if (i4 != 4) {
                    i4++;
                    iArr[i4] = iArr[i4] + 1;
                } else if (o(iArr) && l(iArr, i2, i3)) {
                    if (this.e) {
                        zN = n();
                    } else {
                        int iH = this.c ? 0 : h();
                        int i5 = iArr[2];
                        if (iH > i5) {
                            i2 += (iH - i5) - 2;
                            i3 = iM - 1;
                        }
                    }
                    e(iArr);
                    i = 2;
                    i4 = 0;
                } else {
                    f(iArr);
                    i4 = 3;
                }
                i3++;
            }
            if (o(iArr) && l(iArr, i2, iM)) {
                int i6 = this.c ? 2 : iArr[0];
                if (this.e) {
                    zN = n();
                }
                i = i6;
            }
            i2 += i;
        }
        x21[] x21VarArrR = r();
        th2.e(x21VarArrR);
        return new z21(x21VarArrR);
    }

    public final int h() {
        if (this.b.size() <= 1) {
            return 0;
        }
        x21 x21Var = null;
        for (x21 x21Var2 : this.b) {
            if (x21Var2.h() >= 2) {
                if (x21Var != null) {
                    this.e = true;
                    return ((int) (Math.abs(x21Var.c() - x21Var2.c()) - Math.abs(x21Var.d() - x21Var2.d()))) / 2;
                }
                x21Var = x21Var2;
            }
        }
        return 0;
    }

    public final int[] k() {
        e(this.f);
        return this.f;
    }

    public final boolean l(int[] iArr, int i, int i2) {
        int iQ = q(iArr);
        int iA = (int) a(iArr, i2);
        float fD = d(i, iA, iArr[2], iQ);
        if (!Float.isNaN(fD)) {
            int i3 = (int) fD;
            float fC = c(iA, i3, iArr[2], iQ);
            if (!Float.isNaN(fC) && b(i3, (int) fC)) {
                float f = iQ / 7.0f;
                for (int i4 = 0; i4 < this.b.size(); i4++) {
                    x21 x21Var = (x21) this.b.get(i4);
                    if (x21Var.f(f, fD, fC)) {
                        this.b.set(i4, x21Var.g(fD, fC, f));
                        return true;
                    }
                }
                x21 x21Var2 = new x21(fC, fD, f);
                this.b.add(x21Var2);
                uh2 uh2Var = this.g;
                if (uh2Var == null) {
                    return true;
                }
                uh2Var.a(x21Var2);
                return true;
            }
        }
        return false;
    }

    public boolean m() {
        return this.d;
    }

    public final boolean n() {
        int size = this.b.size();
        float fAbs = 0.0f;
        int i = 0;
        float fI = 0.0f;
        for (x21 x21Var : this.b) {
            if (x21Var.h() >= 2) {
                i++;
                fI += x21Var.i();
            }
        }
        if (i < 3) {
            return false;
        }
        float f = fI / size;
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            fAbs += Math.abs(((x21) it.next()).i() - f);
        }
        return fAbs <= fI * 0.05f;
    }

    public final boolean o(int[] iArr) {
        if (this.c) {
            return p(iArr, false);
        }
        if (i(iArr)) {
            return true;
        }
        if (!this.d && iArr[2] >= 3 && (iArr[0] > iArr[1] || iArr[4] > iArr[3])) {
            this.d = p(iArr, false);
        }
        return false;
    }

    public final int q(int[] iArr) {
        int i = iArr[1] + iArr[2] + iArr[3];
        return this.c ? Math.round(i * 1.4f) : iArr[0] + i + iArr[4];
    }

    public final x21[] r() throws NotFoundException {
        int i;
        double d;
        if (this.b.size() < 3) {
            throw NotFoundException.getNotFoundInstance();
        }
        Iterator it = this.b.iterator();
        while (true) {
            i = 2;
            if (!it.hasNext()) {
                break;
            }
            if (((x21) it.next()).h() < 2) {
                it.remove();
            }
        }
        Collections.sort(this.b, h);
        x21[] x21VarArr = new x21[3];
        double d2 = Double.MAX_VALUE;
        int i2 = 0;
        while (i2 < this.b.size() - i) {
            x21 x21Var = (x21) this.b.get(i2);
            float fI = x21Var.i();
            i2++;
            int i3 = i2;
            while (i3 < this.b.size() - 1) {
                x21 x21Var2 = (x21) this.b.get(i3);
                double dS = s(x21Var, x21Var2);
                i3++;
                for (int i4 = i3; i4 < this.b.size(); i4++) {
                    x21 x21Var3 = (x21) this.b.get(i4);
                    if (x21Var3.i() <= 1.4f * fI) {
                        double dS2 = s(x21Var2, x21Var3);
                        double dS3 = s(x21Var, x21Var3);
                        if (dS < dS2) {
                            if (dS2 <= dS3) {
                                dS3 = dS2;
                                dS2 = dS3;
                            } else if (dS >= dS3) {
                                d = dS3;
                                dS3 = dS;
                            }
                            d = dS;
                        } else {
                            if (dS2 >= dS3) {
                                d = dS3;
                                dS3 = dS2;
                            } else if (dS < dS3) {
                                d = dS2;
                                dS2 = dS3;
                                dS3 = dS;
                            } else {
                                d = dS2;
                            }
                            dS2 = dS;
                        }
                        double dAbs = Math.abs(dS2 - (dS3 * 2.0d)) + Math.abs(dS2 - (d * 2.0d));
                        if (dAbs < d2) {
                            x21VarArr[0] = x21Var;
                            x21VarArr[1] = x21Var2;
                            x21VarArr[2] = x21Var3;
                            d2 = dAbs;
                        }
                    }
                }
                i = 2;
            }
        }
        if (d2 != Double.MAX_VALUE) {
            return x21VarArr;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public FinderPatternFinder(vc vcVar, uh2 uh2Var) {
        this(vcVar, uh2Var, false);
    }
}
