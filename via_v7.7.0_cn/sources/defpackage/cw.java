package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class cw {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;

    public cw(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
        this.g = f7;
        this.h = f8;
        this.i = f9;
    }

    public static cw b(float f, float f2, float f3) {
        float f4 = 100.0f;
        float f5 = 1000.0f;
        cw cwVar = null;
        float f6 = 1000.0f;
        float f7 = 0.0f;
        while (Math.abs(f7 - f4) > 0.01f) {
            float f8 = ((f4 - f7) / 2.0f) + f7;
            int iP = e(f8, f2, f).p();
            float fB = dw.b(iP);
            float fAbs = Math.abs(f3 - fB);
            if (fAbs < 0.2f) {
                cw cwVarC = c(iP);
                float fA = cwVarC.a(e(cwVarC.k(), cwVarC.i(), f));
                if (fA <= 1.0f) {
                    cwVar = cwVarC;
                    f5 = fAbs;
                    f6 = fA;
                }
            }
            if (f5 == 0.0f && f6 == 0.0f) {
                return cwVar;
            }
            if (fB < f3) {
                f7 = f8;
            } else {
                f4 = f8;
            }
        }
        return cwVar;
    }

    public static cw c(int i) {
        return d(i, un3.k);
    }

    public static cw d(int i, un3 un3Var) {
        float[] fArrF = dw.f(i);
        float[][] fArr = dw.a;
        float f = fArrF[0];
        float[] fArr2 = fArr[0];
        float f2 = fArr2[0] * f;
        float f3 = fArrF[1];
        float f4 = f2 + (fArr2[1] * f3);
        float f5 = fArrF[2];
        float f6 = f4 + (fArr2[2] * f5);
        float[] fArr3 = fArr[1];
        float f7 = (fArr3[0] * f) + (fArr3[1] * f3) + (fArr3[2] * f5);
        float[] fArr4 = fArr[2];
        float f8 = (f * fArr4[0]) + (f3 * fArr4[1]) + (f5 * fArr4[2]);
        float f9 = un3Var.i()[0] * f6;
        float f10 = un3Var.i()[1] * f7;
        float f11 = un3Var.i()[2] * f8;
        float fPow = (float) Math.pow(((double) (un3Var.c() * Math.abs(f9))) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow(((double) (un3Var.c() * Math.abs(f10))) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow(((double) (un3Var.c() * Math.abs(f11))) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f9) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f10) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f11) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d = fSignum3;
        float f12 = ((float) (((((double) fSignum) * 11.0d) + (((double) fSignum2) * (-12.0d))) + d)) / 11.0f;
        float f13 = ((float) (((double) (fSignum + fSignum2)) - (d * 2.0d))) / 9.0f;
        float f14 = fSignum2 * 20.0f;
        float f15 = (((fSignum * 20.0f) + f14) + (21.0f * fSignum3)) / 20.0f;
        float f16 = (((fSignum * 40.0f) + f14) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f13, f12)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f17 = fAtan2;
        float f18 = (3.1415927f * f17) / 180.0f;
        float fPow4 = ((float) Math.pow((f16 * un3Var.f()) / un3Var.a(), un3Var.b() * un3Var.j())) * 100.0f;
        float fB = (4.0f / un3Var.b()) * ((float) Math.sqrt(fPow4 / 100.0f)) * (un3Var.a() + 4.0f) * un3Var.d();
        float fPow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, un3Var.e()), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((((double) (((double) f17) < 20.14d ? 360.0f + f17 : f17)) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * un3Var.g()) * un3Var.h()) * ((float) Math.sqrt((f12 * f12) + (f13 * f13)))) / (f15 + 0.305f), 0.9d));
        float fSqrt = fPow5 * ((float) Math.sqrt(((double) fPow4) / 100.0d));
        float fD = fSqrt * un3Var.d();
        float fSqrt2 = ((float) Math.sqrt((fPow5 * un3Var.b()) / (un3Var.a() + 4.0f))) * 50.0f;
        float f19 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((0.0228f * fD) + 1.0f)) * 43.85965f;
        double d2 = f18;
        return new cw(f17, fSqrt, fPow4, fB, fD, fSqrt2, f19, fLog * ((float) Math.cos(d2)), fLog * ((float) Math.sin(d2)));
    }

    public static cw e(float f, float f2, float f3) {
        return f(f, f2, f3, un3.k);
    }

    public static cw f(float f, float f2, float f3, un3 un3Var) {
        double d = ((double) f) / 100.0d;
        float fB = (4.0f / un3Var.b()) * ((float) Math.sqrt(d)) * (un3Var.a() + 4.0f) * un3Var.d();
        float fD = un3Var.d() * f2;
        float fSqrt = ((float) Math.sqrt(((f2 / ((float) Math.sqrt(d))) * un3Var.b()) / (un3Var.a() + 4.0f))) * 50.0f;
        float f4 = (1.7f * f) / ((0.007f * f) + 1.0f);
        float fLog = ((float) Math.log((((double) fD) * 0.0228d) + 1.0d)) * 43.85965f;
        double d2 = (3.1415927f * f3) / 180.0f;
        return new cw(f3, f2, f, fB, fD, fSqrt, f4, ((float) Math.cos(d2)) * fLog, fLog * ((float) Math.sin(d2)));
    }

    public static int m(float f, float f2, float f3) {
        return n(f, f2, f3, un3.k);
    }

    public static int n(float f, float f2, float f3, un3 un3Var) {
        if (f2 < 1.0d || Math.round(f3) <= 0.0d || Math.round(f3) >= 100.0d) {
            return dw.a(f3);
        }
        float fMin = f < 0.0f ? 0.0f : Math.min(360.0f, f);
        float f4 = f2;
        cw cwVar = null;
        float f5 = 0.0f;
        boolean z = true;
        while (Math.abs(f5 - f2) >= 0.4f) {
            cw cwVarB = b(fMin, f4, f3);
            if (!z) {
                if (cwVarB == null) {
                    f2 = f4;
                } else {
                    f5 = f4;
                    cwVar = cwVarB;
                }
                f4 = ((f2 - f5) / 2.0f) + f5;
            } else {
                if (cwVarB != null) {
                    return cwVarB.o(un3Var);
                }
                f4 = ((f2 - f5) / 2.0f) + f5;
                z = false;
            }
        }
        return cwVar == null ? dw.a(f3) : cwVar.o(un3Var);
    }

    public float a(cw cwVar) {
        float fL = l() - cwVar.l();
        float fG = g() - cwVar.g();
        float fH = h() - cwVar.h();
        return (float) (Math.pow(Math.sqrt((fL * fL) + (fG * fG) + (fH * fH)), 0.63d) * 1.41d);
    }

    public float g() {
        return this.h;
    }

    public float h() {
        return this.i;
    }

    public float i() {
        return this.b;
    }

    public float j() {
        return this.a;
    }

    public float k() {
        return this.c;
    }

    public float l() {
        return this.g;
    }

    public int o(un3 un3Var) {
        float fPow = (float) Math.pow(((double) ((((double) i()) == 0.0d || ((double) k()) == 0.0d) ? 0.0f : i() / ((float) Math.sqrt(((double) k()) / 100.0d)))) / Math.pow(1.64d - Math.pow(0.29d, un3Var.e()), 0.73d), 1.1111111111111112d);
        double dJ = (j() * 3.1415927f) / 180.0f;
        float fCos = ((float) (Math.cos(2.0d + dJ) + 3.8d)) * 0.25f;
        float fA = un3Var.a() * ((float) Math.pow(((double) k()) / 100.0d, (1.0d / ((double) un3Var.b())) / ((double) un3Var.j())));
        float fG = fCos * 3846.1538f * un3Var.g() * un3Var.h();
        float f = fA / un3Var.f();
        float fSin = (float) Math.sin(dJ);
        float fCos2 = (float) Math.cos(dJ);
        float f2 = (((0.305f + f) * 23.0f) * fPow) / (((fG * 23.0f) + ((11.0f * fPow) * fCos2)) + ((fPow * 108.0f) * fSin));
        float f3 = fCos2 * f2;
        float f4 = f2 * fSin;
        float f5 = f * 460.0f;
        float f6 = (((451.0f * f3) + f5) + (288.0f * f4)) / 1403.0f;
        float f7 = ((f5 - (891.0f * f3)) - (261.0f * f4)) / 1403.0f;
        float f8 = ((f5 - (f3 * 220.0f)) - (f4 * 6300.0f)) / 1403.0f;
        float fSignum = Math.signum(f6) * (100.0f / un3Var.c()) * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f6)) * 27.13d) / (400.0d - ((double) Math.abs(f6)))), 2.380952380952381d));
        float fSignum2 = Math.signum(f7) * (100.0f / un3Var.c()) * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f7)) * 27.13d) / (400.0d - ((double) Math.abs(f7)))), 2.380952380952381d));
        float fSignum3 = Math.signum(f8) * (100.0f / un3Var.c()) * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f8)) * 27.13d) / (400.0d - ((double) Math.abs(f8)))), 2.380952380952381d));
        float f9 = fSignum / un3Var.i()[0];
        float f10 = fSignum2 / un3Var.i()[1];
        float f11 = fSignum3 / un3Var.i()[2];
        float[][] fArr = dw.b;
        float[] fArr2 = fArr[0];
        float f12 = (fArr2[0] * f9) + (fArr2[1] * f10) + (fArr2[2] * f11);
        float[] fArr3 = fArr[1];
        float f13 = (fArr3[0] * f9) + (fArr3[1] * f10) + (fArr3[2] * f11);
        float[] fArr4 = fArr[2];
        return yz.a(f12, f13, (f9 * fArr4[0]) + (f10 * fArr4[1]) + (f11 * fArr4[2]));
    }

    public int p() {
        return o(un3.k);
    }
}
