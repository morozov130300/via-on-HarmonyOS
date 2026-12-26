package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class os2 {
    public int a;
    public String b;
    public String c;
    public int d;
    public String e;

    public os2(int i, String str, String str2, int i2) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
    }

    public static os2 f(String str, String str2, int i) {
        return new os2(0, str2, str, i);
    }

    public static os2 g(String str) {
        return new os2(0, str, null, 16);
    }

    public static os2 i(int i, String str, String str2) {
        return new os2(i, str2, str, 4);
    }

    public int a() {
        return this.a;
    }

    public String b() {
        String str = this.e;
        if (str != null) {
            return str;
        }
        String str2 = this.c;
        return (str2 == null || str2.isEmpty()) ? this.b : this.c;
    }

    public String c() {
        return this.b;
    }

    public int d() {
        return this.d;
    }

    public String e() {
        return this.c;
    }

    public void h(String str) {
        this.e = str;
    }

    public String toString() {
        return "SearchSuggestion{title='" + this.b + "', url='" + this.c + "', type=" + this.d + '}';
    }
}
