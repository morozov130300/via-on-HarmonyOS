package defpackage;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class t73 extends cb0 {
    public final int a;
    public Drawable b;
    public String c;
    public String d;
    public String e;
    public String f;
    public boolean g;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class b {
        public final int a;
        public Drawable b;
        public String c;
        public String d;
        public String e;
        public String f;
        public boolean g;

        public b(int i) {
            this.a = i;
        }

        public t73 a() {
            return new t73(this.a, this.b, this.c, this.d, this.e, this.f, this.g);
        }

        public b b(Drawable drawable) {
            this.b = drawable;
            return this;
        }

        public b c(String str, String str2) {
            this.e = str;
            this.f = str2;
            return this;
        }

        public b d(boolean z) {
            this.g = z;
            return this;
        }

        public b e(String str, String str2) {
            this.c = str;
            this.d = str2;
            return this;
        }
    }

    public t73(int i, Drawable drawable, String str, String str2, String str3, String str4, boolean z) {
        this.a = i;
        this.b = drawable;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = z;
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
        String str;
        return (this.g || (str = this.f) == null) ? this.d : str;
    }

    @Override // defpackage.cb0
    public String d() {
        String str;
        return (this.g || (str = this.e) == null) ? this.c : str;
    }

    public boolean h() {
        return this.g;
    }

    public void i(boolean z) {
        this.g = z;
    }
}
