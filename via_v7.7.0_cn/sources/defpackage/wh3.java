package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class wh3 {
    public int a;
    public String b;
    public Throwable c;

    public wh3(int i, String str, Throwable th) {
        this.a = i;
        this.b = str;
        this.c = th;
    }

    public static wh3 a(String str) {
        return new wh3(1, str, null);
    }

    public static wh3 b(String str) {
        return new wh3(0, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            wh3 wh3Var = (wh3) obj;
            if (this.a == wh3Var.a && dw1.a(this.b, wh3Var.b) && dw1.a(this.c, wh3Var.c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return dw1.b(Integer.valueOf(this.a), this.b, this.c);
    }

    public String toString() {
        return "UpdateResult{code=" + this.a + ", message='" + this.b + "', error=" + this.c + '}';
    }

    public wh3(int i, String str) {
        this(i, str, null);
    }
}
