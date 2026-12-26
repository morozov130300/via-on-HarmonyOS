package defpackage;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class yn0 {
    public int a = 0;
    public final float[] b = new float[8];
    public int c = 0;
    public int d = 0;
    public int e = 0;
    public int f = 0;
    public final int[] g = new int[2];

    public Drawable a() {
        GradientDrawable gradientDrawableB = b(this.c);
        return this.d == 0 ? gradientDrawableB : new RippleDrawable(ColorStateList.valueOf(this.d), gradientDrawableB, b(-16777216));
    }

    public final GradientDrawable b(int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(this.a);
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadii(this.b);
        int[] iArr = this.g;
        int i2 = iArr[0];
        if (i2 != 0 || iArr[1] != 0) {
            gradientDrawable.setSize(i2, iArr[1]);
        }
        int i3 = this.f;
        if (i3 > 0) {
            gradientDrawable.setStroke(i3, this.e);
        }
        return gradientDrawable;
    }

    public yn0 c(float f) {
        return d(f, f, f, f);
    }

    public yn0 d(float f, float f2, float f3, float f4) {
        float[] fArr = this.b;
        fArr[0] = f;
        fArr[1] = f;
        fArr[2] = f2;
        fArr[3] = f2;
        fArr[4] = f3;
        fArr[5] = f3;
        fArr[6] = f4;
        fArr[7] = f4;
        return this;
    }

    public yn0 e(int i) {
        this.a = i;
        return this;
    }

    public yn0 f(int i, int i2) {
        int[] iArr = this.g;
        iArr[0] = i;
        iArr[1] = i2;
        return this;
    }

    public yn0 g(int i) {
        this.c = i;
        return this;
    }

    public yn0 h(int i) {
        this.d = i;
        return this;
    }

    public yn0 i(int i) {
        this.e = i;
        return this;
    }

    public yn0 j(int i) {
        this.f = i;
        return this;
    }
}
