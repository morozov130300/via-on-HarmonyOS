package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class r03 {
    public String a;
    public String b;
    public boolean c;

    public r03(String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = z;
    }

    public String a() {
        return this.b;
    }

    public String b() {
        return this.a;
    }

    public boolean c() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            r03 r03Var = (r03) obj;
            if (this.c == r03Var.c && dw1.a(this.a, r03Var.a) && dw1.a(this.b, r03Var.b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return dw1.b(this.a, this.b, Boolean.valueOf(this.c));
    }
}
