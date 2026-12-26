package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class at2 {
    public int a;
    public String b;
    public String c;
    public boolean d;
    public boolean e;

    public at2(int i, String str, String str2, boolean z, boolean z2) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.e = z;
        this.d = z2;
    }

    public int a() {
        return this.a;
    }

    public String b() {
        return this.c;
    }

    public String c() {
        return this.b;
    }

    public boolean d() {
        return this.e;
    }

    public boolean e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj != null && getClass() == obj.getClass()) {
            at2 at2Var = (at2) obj;
            if (this.a == at2Var.a && this.d == at2Var.d && this.e == at2Var.e && dw1.a(this.b, at2Var.b) && dw1.a(this.c, at2Var.c)) {
                return true;
            }
        }
        return false;
    }

    public void f(boolean z) {
        this.e = z;
    }

    public int hashCode() {
        return dw1.b(Integer.valueOf(this.a), this.b, this.c, Boolean.valueOf(this.d), Boolean.valueOf(this.e));
    }
}
