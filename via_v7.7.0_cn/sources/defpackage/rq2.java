package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class rq2 {
    public String a;
    public boolean b;
    public boolean c;

    public rq2(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public String a() {
        return this.a;
    }

    public boolean b() {
        return this.c;
    }

    public boolean c() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            rq2 rq2Var = (rq2) obj;
            if (this.b == rq2Var.b && this.c == rq2Var.c && dw1.a(this.a, rq2Var.a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return dw1.b(this.a, Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }
}
