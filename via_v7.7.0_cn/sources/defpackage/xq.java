package defpackage;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class xq {
    public final int a;
    public Drawable b;
    public String c;
    public boolean d;

    public xq(int i, Drawable drawable, String str, boolean z) {
        this.a = i;
        this.b = drawable;
        this.c = str;
        this.d = z;
    }

    public Drawable a() {
        return this.b;
    }

    public int b() {
        return this.a;
    }

    public String c() {
        return this.c;
    }

    public void d(boolean z) {
        this.d = z;
    }

    public String toString() {
        return "BrowserMenuWrapper{id=" + this.a + ", title='" + this.c + "', isAdded=" + this.d + '}';
    }
}
