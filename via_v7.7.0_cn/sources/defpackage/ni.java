package defpackage;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ni {
    public static final ni g = new ni("", null, "", 0, 0, 0);
    public String a;
    public String b;
    public String c;
    public int d;
    public long e;
    public long f;

    public ni(String str, String str2, String str3, int i, long j, long j2) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = i;
        this.e = j;
        this.f = j2;
    }

    public static boolean g(String str) {
        return "".equals(str);
    }

    public static ni h(String str) {
        return i(UUID.randomUUID().toString(), str);
    }

    public static ni i(String str, String str2) {
        return j(str, str2, "");
    }

    public static ni j(String str, String str2, String str3) {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        return new ni(str, str2, str3, 0, jCurrentTimeMillis, jCurrentTimeMillis);
    }

    public static ni k(ni niVar) {
        if (niVar == null) {
            return null;
        }
        return new ni(niVar.b(), niVar.e(), niVar.d(), niVar.c(), niVar.a(), niVar.f());
    }

    public static ni r() {
        return g;
    }

    public long a() {
        return this.e;
    }

    public String b() {
        return this.a;
    }

    public int c() {
        return this.d;
    }

    public String d() {
        return this.c;
    }

    public String e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ni niVar = (ni) obj;
            if (this.d == niVar.d && this.e == niVar.e && this.f == niVar.f && dw1.a(this.a, niVar.a) && dw1.a(this.b, niVar.b) && dw1.a(this.c, niVar.c)) {
                return true;
            }
        }
        return false;
    }

    public long f() {
        return this.f;
    }

    public int hashCode() {
        return dw1.b(this.a, this.b, this.c, Integer.valueOf(this.d), Long.valueOf(this.e), Long.valueOf(this.f));
    }

    public void l(long j) {
        this.e = j;
    }

    public void m(String str) {
        this.a = str;
    }

    public void n(int i) {
        this.d = i;
    }

    public void o(String str) {
        this.c = str;
    }

    public void p(String str) {
        this.b = f53.l(str);
    }

    public void q(long j) {
        this.f = j;
    }

    public String toString() {
        return "BookmarkFolder{id='" + this.a + "', title='" + this.b + "', parentFolderId='" + this.c + "', order=" + this.d + ", createdAt=" + this.e + ", updatedAt=" + this.f + '}';
    }

    public ni() {
        this.c = "";
    }
}
