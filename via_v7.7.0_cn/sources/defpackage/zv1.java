package defpackage;

import android.graphics.drawable.Drawable;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class zv1 extends cb0 {
    public final int a;
    public Drawable b;
    public String c;
    public int d;
    public int e;
    public int f;
    public String g;
    public String h;
    public int i;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class b {
        public final int a;
        public Drawable b;
        public String c;
        public String g;
        public String h;
        public int d = 0;
        public int e = 100;
        public int f = 0;
        public int i = -1;

        public b(int i) {
            this.a = i;
        }

        public zv1 a() {
            return new zv1(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i);
        }

        public b b(Drawable drawable) {
            this.b = drawable;
            return this;
        }

        public b c(int i) {
            this.f = i;
            return this;
        }

        public b d(int i, int i2) {
            this.d = i;
            this.e = i2;
            return this;
        }

        public b e(int i, String str) {
            this.i = i;
            this.h = str;
            return this;
        }

        public b f(String str) {
            this.g = str;
            return this;
        }

        public b g(String str) {
            this.c = str;
            return this;
        }
    }

    public zv1(int i, Drawable drawable, String str, int i2, int i3, int i4, String str2, String str3, int i5) {
        this.a = i;
        this.b = drawable;
        this.c = str;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = str2;
        this.h = str3;
        this.i = i5;
    }

    @Override // defpackage.cb0
    public Drawable a() {
        return this.b;
    }

    @Override // defpackage.cb0
    public int b() {
        return this.a;
    }

    @Override // defpackage.cb0
    public String c() {
        if (this.f == this.i) {
            return this.h;
        }
        String str = this.g;
        return (str == null || !str.contains("%")) ? this.g : String.format(Locale.getDefault(), this.g, Integer.valueOf(this.f));
    }

    @Override // defpackage.cb0
    public String d() {
        return this.c;
    }

    public int h() {
        return this.e;
    }

    public int i() {
        return this.d;
    }

    public int j() {
        return this.f;
    }

    public int k() {
        return this.i;
    }

    public void l(int i) {
        this.f = i;
    }
}
