package defpackage;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class oq {
    public static final oq f = new oq(22, null, null, false);
    public final int a;
    public Drawable b;
    public String c;
    public boolean d;
    public String e;

    public oq(int i, Drawable drawable, String str, boolean z) {
        this.a = i;
        this.b = drawable;
        this.c = str;
        this.d = z;
    }

    public static oq f() {
        return f;
    }

    public String a() {
        String str = this.e;
        return str == null ? this.c : str;
    }

    public Drawable b() {
        return this.b;
    }

    public int c() {
        return this.a;
    }

    public String d() {
        return this.c;
    }

    public boolean e() {
        return this.d;
    }

    public void g(String str) {
        this.e = str;
    }

    public void h(boolean z) {
        this.d = z;
    }

    public void i(Drawable drawable) {
        this.b = drawable;
    }

    public void j(String str) {
        this.c = str;
    }

    public oq(int i, Drawable drawable, String str) {
        this(i, drawable, str, true);
    }
}
