package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class xc1 {
    public int a;
    public String b;
    public String c;
    public String d;
    public int e;
    public long f;
    public long g;

    public xc1(int i, String str, String str2, String str3, int i2, long j, long j2) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = i2;
        this.f = j2;
        this.g = j;
    }

    public static xc1 i(int i, String str, String str2) {
        xc1 xc1Var = new xc1();
        xc1Var.m(i);
        xc1Var.q(str);
        xc1Var.o(str2);
        return xc1Var;
    }

    public static xc1 j(int i, String str, String str2, long j) {
        xc1 xc1Var = new xc1();
        xc1Var.m(i);
        xc1Var.q(str);
        xc1Var.o(str2);
        xc1Var.p(j);
        return xc1Var;
    }

    public long a() {
        return this.f;
    }

    public String b() {
        return this.d;
    }

    public int c() {
        return this.a;
    }

    public int d() {
        return this.e;
    }

    public String e() {
        String str = this.c;
        return str == null ? "" : str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            xc1 xc1Var = (xc1) obj;
            if (this.a != xc1Var.a || this.e != xc1Var.e || this.f != xc1Var.f || this.g != xc1Var.g) {
                return false;
            }
            String str = this.b;
            String str2 = xc1Var.b;
            if (str == null ? str2 != null : !str.equals(str2)) {
                return false;
            }
            String str3 = this.c;
            String str4 = xc1Var.c;
            if (str3 == null ? str4 != null : !str3.equals(str4)) {
                return false;
            }
            String str5 = this.d;
            String str6 = xc1Var.d;
            if (str5 != null) {
                return str5.equals(str6);
            }
            if (str6 == null) {
                return true;
            }
        }
        return false;
    }

    public long f() {
        return this.g;
    }

    public String g() {
        String str = this.b;
        return str == null ? "" : str;
    }

    public boolean h() {
        String str = this.b;
        return str == null || str.isEmpty();
    }

    public int hashCode() {
        int i = this.a * 31;
        String str = this.b;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.d;
        int iHashCode3 = (((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.e) * 31;
        long j = this.f;
        int i2 = (iHashCode3 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.g;
        return i2 + ((int) (j2 ^ (j2 >>> 32)));
    }

    public void k(long j) {
        this.f = j;
    }

    public void l(String str) {
        this.d = str;
    }

    public void m(int i) {
        this.a = i;
    }

    public void n(int i) {
        this.e = i;
    }

    public void o(String str) {
        this.c = str;
    }

    public void p(long j) {
        this.g = j;
    }

    public void q(String str) {
        this.b = str;
    }

    public String toString() {
        return "HistoryItem{id=" + this.a + ", url='" + this.b + "', title='" + this.c + "', folder='" + this.d + "', order=" + this.e + ", createdAt=" + this.f + ", updatedAt=" + this.g + '}';
    }

    public xc1(String str, String str2) {
        this(str, str2, null);
    }

    public xc1(String str, String str2, String str3) {
        this(str, str2, str3, -1, 0L, 0L);
    }

    public xc1(String str, String str2, String str3, int i, long j, long j2) {
        this(0, str, str2, str3, i, j, j2);
    }

    public xc1() {
        this(null, null);
    }
}
