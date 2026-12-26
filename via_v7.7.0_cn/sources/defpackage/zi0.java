package defpackage;

import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.qrcode.detector.FinderPatternFinder;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class zi0 {
    public final vc a;
    public uh2 b;
    public FinderPatternFinder c;

    public zi0(vc vcVar) {
        this.a = vcVar;
    }

    public static int c(th2 th2Var, th2 th2Var2, th2 th2Var3, float f) throws NotFoundException {
        int iC = (mr1.c(th2.b(th2Var, th2Var2) / f) + mr1.c(th2.b(th2Var, th2Var3) / f)) / 2;
        int i = iC + 7;
        int i2 = i & 3;
        if (i2 == 0) {
            return iC + 8;
        }
        if (i2 == 2) {
            return iC + 6;
        }
        if (i2 != 3) {
            return i;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static t52 d(th2 th2Var, th2 th2Var2, th2 th2Var3, th2 th2Var4, int i) {
        float fC;
        float fD;
        float f;
        float f2 = i - 3.5f;
        if (th2Var4 != null) {
            fC = th2Var4.c();
            fD = th2Var4.d();
            f = f2 - 3.0f;
        } else {
            fC = (th2Var2.c() - th2Var.c()) + th2Var3.c();
            fD = (th2Var2.d() - th2Var.d()) + th2Var3.d();
            f = f2;
        }
        return t52.b(3.5f, 3.5f, f2, 3.5f, f, f, 3.5f, f2, th2Var.c(), th2Var.d(), th2Var2.c(), th2Var2.d(), fC, fD, th2Var3.c(), th2Var3.d());
    }

    public static vc k(vc vcVar, t52 t52Var, int i) {
        return sa1.b().c(vcVar, i, i, t52Var);
    }

    public final float a(th2 th2Var, th2 th2Var2, th2 th2Var3) {
        return (b(th2Var, th2Var2) + b(th2Var, th2Var3)) / 2.0f;
    }

    public final float b(th2 th2Var, th2 th2Var2) {
        float fM = m((int) th2Var.c(), (int) th2Var.d(), (int) th2Var2.c(), (int) th2Var2.d());
        float fM2 = m((int) th2Var2.c(), (int) th2Var2.d(), (int) th2Var.c(), (int) th2Var.d());
        if (Float.isNaN(fM)) {
            return fM2 / 7.0f;
        }
        return Float.isNaN(fM2) ? fM / 7.0f : (fM + fM2) / 14.0f;
    }

    public final aj0 e(Map map) {
        this.b = map == null ? null : (uh2) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
        FinderPatternFinder finderPatternFinder = new FinderPatternFinder(this.a, this.b);
        this.c = finderPatternFinder;
        return i(finderPatternFinder.g(map));
    }

    public aj0 f(Map map) {
        FinderPatternFinder finderPatternFinder = this.c;
        if (finderPatternFinder == null || !finderPatternFinder.m()) {
            throw NotFoundException.getNotFoundInstance();
        }
        z21 z21VarG = new FinderPatternFinder(this.a, this.b, true).g(map);
        x21 x21VarB = z21VarG.b();
        return j(z21VarG, ((((h(x21VarB, z21VarG.c()) + h(z21VarG.c(), x21VarB)) + h(x21VarB, z21VarG.a())) + h(z21VarG.a(), x21VarB)) - 2.0f) / 14.0f);
    }

    public final g3 g(float f, int i, int i2, float f2) throws NotFoundException {
        int i3 = (int) (f2 * f);
        int iMax = Math.max(0, i - i3);
        int iMin = Math.min(this.a.m() - 1, i + i3) - iMax;
        float f3 = 3.0f * f;
        if (iMin < f3) {
            throw NotFoundException.getNotFoundInstance();
        }
        int iMax2 = Math.max(0, i2 - i3);
        int iMin2 = Math.min(this.a.k() - 1, i2 + i3) - iMax2;
        if (iMin2 >= f3) {
            return new h3(this.a, iMax, iMax2, iMin, iMin2, f, this.b).c();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final float h(th2 th2Var, th2 th2Var2) {
        return l((int) th2Var.c(), (int) th2Var.d(), (int) th2Var2.c(), (int) th2Var2.d());
    }

    public final aj0 i(z21 z21Var) {
        return j(z21Var, a(z21Var.b(), z21Var.c(), z21Var.a()));
    }

    public final aj0 j(z21 z21Var, float f) throws NotFoundException, FormatException {
        g3 g3VarG;
        x21 x21VarB = z21Var.b();
        x21 x21VarC = z21Var.c();
        x21 x21VarA = z21Var.a();
        if (Float.isNaN(f) || f < 1.0f) {
            throw NotFoundException.getNotFoundInstance();
        }
        int iC = c(x21VarB, x21VarC, x21VarA, f);
        xl3 xl3VarG = xl3.g(iC);
        int iE = xl3VarG.e() - 7;
        if (xl3VarG.d().length <= 0) {
            g3VarG = null;
            break;
        }
        float fC = (x21VarC.c() - x21VarB.c()) + x21VarA.c();
        float fD = (x21VarC.d() - x21VarB.d()) + x21VarA.d();
        float f2 = 1.0f - (3.0f / iE);
        int iC2 = (int) (x21VarB.c() + ((fC - x21VarB.c()) * f2));
        int iD = (int) (x21VarB.d() + (f2 * (fD - x21VarB.d())));
        int i = 4;
        while (true) {
            if (i > 16) {
                g3VarG = null;
                break;
            }
            try {
                g3VarG = g(f, iC2, iD, i);
                break;
            } catch (NotFoundException unused) {
                i <<= 1;
            }
        }
        return new aj0(k(this.a, d(x21VarB, x21VarC, x21VarA, g3VarG, iC), iC), g3VarG == null ? new th2[]{x21VarA, x21VarB, x21VarC} : new th2[]{x21VarA, x21VarB, x21VarC, g3VarG});
    }

    public final float l(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9 = 1;
        boolean z = Math.abs(i4 - i2) > Math.abs(i3 - i);
        if (z) {
            i6 = i;
            i5 = i2;
            i8 = i3;
            i7 = i4;
        } else {
            i5 = i;
            i6 = i2;
            i7 = i3;
            i8 = i4;
        }
        int iAbs = Math.abs(i7 - i5);
        int iAbs2 = Math.abs(i8 - i6);
        int i10 = (-iAbs) / 2;
        int i11 = i5 < i7 ? 1 : -1;
        int i12 = i6 < i8 ? 1 : -1;
        int i13 = i7 + i11;
        int i14 = i5;
        int i15 = i6;
        int i16 = 0;
        while (i14 != i13) {
            boolean z2 = z;
            int i17 = iAbs;
            if ((i16 == i9) == this.a.i(z ? i15 : i14, z ? i14 : i15)) {
                if (i16 == 2) {
                    return mr1.b(i14, i15, i5, i6);
                }
                i16++;
            }
            i10 += iAbs2;
            if (i10 > 0) {
                if (i15 == i8) {
                    break;
                }
                i15 += i12;
                i10 -= i17;
            }
            i14 += i11;
            iAbs = i17;
            z = z2;
            i9 = 1;
        }
        if (i16 == 2) {
            return mr1.b(i13, i8, i5, i6);
        }
        return Float.NaN;
    }

    public final float m(int i, int i2, int i3, int i4) {
        float fM;
        float fK;
        float fL = l(i, i2, i3, i4);
        int iM = i - (i3 - i);
        int iK = 0;
        if (iM < 0) {
            fM = i / (i - iM);
            iM = 0;
        } else if (iM >= this.a.m()) {
            fM = ((this.a.m() - 1) - i) / (iM - i);
            iM = this.a.m() - 1;
        } else {
            fM = 1.0f;
        }
        float f = i2;
        int i5 = (int) (f - ((i4 - i2) * fM));
        if (i5 < 0) {
            fK = f / (i2 - i5);
        } else if (i5 >= this.a.k()) {
            fK = ((this.a.k() - 1) - i2) / (i5 - i2);
            iK = this.a.k() - 1;
        } else {
            iK = i5;
            fK = 1.0f;
        }
        return (fL + l(i, i2, (int) (i + ((iM - i) * fK)), iK)) - 1.0f;
    }
}
