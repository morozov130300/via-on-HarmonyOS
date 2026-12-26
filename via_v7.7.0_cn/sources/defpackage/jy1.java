package defpackage;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class jy1 {
    public Uri a;
    public String b;
    public String c;
    public long d;
    public long e;

    public jy1(Uri uri, String str, String str2, long j) {
        this.a = uri;
        this.b = str;
        this.c = str2;
        this.e = j;
    }

    public Uri a() {
        return this.a;
    }

    public long b() {
        return this.e;
    }

    public String c() {
        return this.c;
    }

    public String d() {
        return this.b;
    }

    public long e() {
        return this.d;
    }

    public String f() {
        return this.a.toString();
    }

    public boolean g() {
        return this.c.equals("application/pdf");
    }

    public void h(long j) {
        this.e = j;
    }

    public void i(String str) {
        this.c = str;
    }

    public void j(String str) {
        this.b = str;
    }

    public void k(long j) {
        this.d = j;
    }

    public String toString() {
        return "OfflinePage{fileUri=" + this.a + ", name='" + this.b + "', mimeType='" + this.c + "', lastModified=" + this.e + '}';
    }

    public jy1(Uri uri) {
        this(uri, null, null, 0L);
    }
}
