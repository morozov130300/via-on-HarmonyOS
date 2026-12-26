package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class t52 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;

    public t52(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        this.a = f;
        this.b = f4;
        this.c = f7;
        this.d = f2;
        this.e = f5;
        this.f = f8;
        this.g = f3;
        this.h = f6;
        this.i = f9;
    }

    public static t52 b(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
        return d(f9, f10, f11, f12, f13, f14, f15, f16).e(c(f, f2, f3, f4, f5, f6, f7, f8));
    }

    public static t52 c(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        return d(f, f2, f3, f4, f5, f6, f7, f8).a();
    }

    public static t52 d(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        float f9 = ((f - f3) + f5) - f7;
        float f10 = ((f2 - f4) + f6) - f8;
        if (f9 == 0.0f && f10 == 0.0f) {
            return new t52(f3 - f, f5 - f3, f, f4 - f2, f6 - f4, f2, 0.0f, 0.0f, 1.0f);
        }
        float f11 = f3 - f5;
        float f12 = f7 - f5;
        float f13 = f4 - f6;
        float f14 = f8 - f6;
        float f15 = (f11 * f14) - (f12 * f13);
        float f16 = ((f14 * f9) - (f12 * f10)) / f15;
        float f17 = ((f11 * f10) - (f9 * f13)) / f15;
        return new t52((f3 - f) + (f16 * f3), (f7 - f) + (f17 * f7), f, (f4 - f2) + (f16 * f4), (f8 - f2) + (f17 * f8), f2, f16, f17, 1.0f);
    }

    public t52 a() {
        float f = this.e;
        float f2 = this.i;
        float f3 = this.f;
        float f4 = this.h;
        float f5 = (f * f2) - (f3 * f4);
        float f6 = this.g;
        float f7 = this.d;
        float f8 = (f3 * f6) - (f7 * f2);
        float f9 = (f7 * f4) - (f * f6);
        float f10 = this.c;
        float f11 = this.b;
        float f12 = (f10 * f4) - (f11 * f2);
        float f13 = this.a;
        return new t52(f5, f8, f9, f12, (f2 * f13) - (f10 * f6), (f6 * f11) - (f4 * f13), (f11 * f3) - (f10 * f), (f10 * f7) - (f3 * f13), (f13 * f) - (f11 * f7));
    }

    public t52 e(t52 t52Var) {
        float f = this.a;
        float f2 = t52Var.a;
        float f3 = this.d;
        float f4 = t52Var.b;
        float f5 = this.g;
        float f6 = t52Var.c;
        float f7 = (f * f2) + (f3 * f4) + (f5 * f6);
        float f8 = t52Var.d;
        float f9 = t52Var.e;
        float f10 = t52Var.f;
        float f11 = (f * f8) + (f3 * f9) + (f5 * f10);
        float f12 = t52Var.g;
        float f13 = t52Var.h;
        float f14 = t52Var.i;
        float f15 = (f * f12) + (f3 * f13) + (f5 * f14);
        float f16 = this.b;
        float f17 = this.e;
        float f18 = (f16 * f2) + (f17 * f4);
        float f19 = this.h;
        float f20 = f18 + (f19 * f6);
        float f21 = (f16 * f8) + (f17 * f9) + (f19 * f10);
        float f22 = (f16 * f12) + (f17 * f13) + (f19 * f14);
        float f23 = this.c;
        float f24 = f2 * f23;
        float f25 = this.f;
        float f26 = f24 + (f4 * f25);
        float f27 = this.i;
        return new t52(f7, f11, f15, f20, f21, f22, f26 + (f6 * f27), (f23 * f8) + (f9 * f25) + (f10 * f27), (f23 * f12) + (f25 * f13) + (f27 * f14));
    }

    public void f(float[] fArr) {
        float f = this.a;
        float f2 = this.b;
        float f3 = this.c;
        float f4 = this.d;
        float f5 = this.e;
        float f6 = this.f;
        float f7 = this.g;
        float f8 = this.h;
        float f9 = this.i;
        int length = fArr.length - 1;
        for (int i = 0; i < length; i += 2) {
            float f10 = fArr[i];
            int i2 = i + 1;
            float f11 = fArr[i2];
            float f12 = (f3 * f10) + (f6 * f11) + f9;
            fArr[i] = (((f * f10) + (f4 * f11)) + f7) / f12;
            fArr[i2] = (((f10 * f2) + (f11 * f5)) + f8) / f12;
        }
    }
}
