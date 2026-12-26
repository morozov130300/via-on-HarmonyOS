package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class q5 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public boolean f;

    public q5(String str, String str2, String str3, String str4, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
    }

    public String a() {
        return this.d;
    }

    public int b() {
        return this.e;
    }

    public String c() {
        return this.a;
    }

    public String d() {
        return this.f ? this.c : this.b;
    }

    public boolean e() {
        boolean z = !this.f;
        this.f = z;
        return z;
    }
}
