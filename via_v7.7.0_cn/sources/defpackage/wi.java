package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class wi {
    public String a;
    public String b;
    public String c;
    public String d;
    public int e;
    public long f;
    public long g;

    public wi(String str, String str2, String str3, String str4, int i, long j, long j2) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
        this.f = j;
        this.g = j2;
    }

    public long a() {
        return this.f;
    }

    public String b() {
        return this.d;
    }

    public String c() {
        return this.a;
    }

    public int d() {
        return this.e;
    }

    public String e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            wi wiVar = (wi) obj;
            if (this.e == wiVar.e && this.f == wiVar.f && this.g == wiVar.g && dw1.a(this.a, wiVar.a) && dw1.a(this.b, wiVar.b) && dw1.a(this.c, wiVar.c) && dw1.a(this.d, wiVar.d)) {
                return true;
            }
        }
        return false;
    }

    public long f() {
        return this.g;
    }

    public String g() {
        return this.b;
    }

    public void h(long j) {
        this.f = j;
    }

    public int hashCode() {
        return dw1.b(this.a, this.b, this.c, this.d, Integer.valueOf(this.e), Long.valueOf(this.f), Long.valueOf(this.g));
    }

    public void i(String str) {
        this.d = str;
    }

    public void j(String str) {
        this.a = str;
    }

    public void k(int i) {
        this.e = i;
    }

    public void l(String str) {
        this.c = f53.l(str);
    }

    public void m(long j) {
        this.g = j;
    }

    public void n(String str) {
        this.b = str;
    }

    public String toString() {
        return "BookmarkItem{id='" + this.a + "', url='" + this.b + "', title='" + this.c + "', folderId='" + this.d + "', order=" + this.e + ", createdAt=" + this.f + ", updatedAt=" + this.g + '}';
    }

    public wi() {
        this.d = "";
    }
}
