package defpackage;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class cz2 extends cb0 {
    public final int a;
    public Drawable b;
    public String c;
    public String d;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class b {
        public final int a;
        public Drawable b;
        public String c;
        public String d;

        public b(int i) {
            this.a = i;
        }

        public cz2 a() {
            return new cz2(this.a, this.b, this.c, this.d);
        }

        public b b(Drawable drawable) {
            this.b = drawable;
            return this;
        }

        public b c(String str) {
            this.d = str;
            return this;
        }

        public b d(String str) {
            this.c = str;
            return this;
        }
    }

    public cz2(int i, Drawable drawable, String str, String str2) {
        this.a = i;
        this.b = drawable;
        this.c = str;
        this.d = str2;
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
        return this.d;
    }

    @Override // defpackage.cb0
    public String d() {
        return this.c;
    }

    public void h(String str) {
        this.d = str;
    }
}
