package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ri3 {
    public final String a;
    public final int b;
    public final int c;
    public final String d;

    public ri3(String str, int i, int i2, String str2) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = str2;
    }

    public static ri3 a(String str, String str2) {
        return new ri3(str, 0, 2, str2);
    }

    public static ri3 b(String str, int i) {
        return new ri3(str, i, 1, str);
    }

    public static ri3 h(String str) {
        return new ri3(str, 0, 0, str);
    }

    public int c() {
        return this.b;
    }

    public int d() {
        return this.c;
    }

    public String e() {
        return this.a;
    }

    public String f() {
        return this.d;
    }

    public boolean g() {
        return this.c == 1;
    }
}
