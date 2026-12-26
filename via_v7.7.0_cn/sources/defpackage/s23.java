package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class s23 implements Comparable {
    public String c;
    public int e;
    public String m;
    public String n;

    public s23(String str, int i, String str2, String str3) {
        this.c = str;
        this.e = i;
        this.m = str2;
        this.n = str3;
    }

    public static s23 d(String str, rw2 rw2Var) {
        return rw2Var == null ? new s23(str) : new s23(str, rw2Var.d(), rw2Var.g(), rw2Var.a());
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(s23 s23Var) {
        if (s23Var == null) {
            return 1;
        }
        if (this.c == null && s23Var.h() == null) {
            return 0;
        }
        return this.c.compareTo(s23Var.h());
    }

    public String e() {
        return this.n;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            String str = this.c;
            String str2 = ((s23) obj).c;
            if (str != null) {
                return str.equals(str2);
            }
            if (str2 == null) {
                return true;
            }
        }
        return false;
    }

    public String f() {
        return this.m;
    }

    public int g() {
        return this.e;
    }

    public String h() {
        return this.c;
    }

    public int hashCode() {
        String str = this.c;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public void i(String str) {
        this.n = str;
    }

    public rw2 j() {
        return rw2.l(g(), f(), e());
    }

    public s23(String str) {
        this(str, -1000, null, null);
    }
}
