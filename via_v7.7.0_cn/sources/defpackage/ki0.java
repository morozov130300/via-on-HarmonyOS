package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ki0 {
    public final ua2 a;
    public final int b;
    public final int c;

    public ki0(ua2 ua2Var, int i, int i2) {
        this.a = (ua2) d82.c(ua2Var, "Null dependency anInterface.");
        this.b = i;
        this.c = i2;
    }

    public static ki0 a(Class cls) {
        return new ki0(cls, 0, 2);
    }

    public static String b(int i) {
        if (i == 0) {
            return "direct";
        }
        if (i == 1) {
            return "provider";
        }
        if (i == 2) {
            return "deferred";
        }
        throw new AssertionError("Unsupported injection: " + i);
    }

    public static ki0 h(Class cls) {
        return new ki0(cls, 0, 1);
    }

    public static ki0 i(ua2 ua2Var) {
        return new ki0(ua2Var, 1, 0);
    }

    public static ki0 j(Class cls) {
        return new ki0(cls, 1, 0);
    }

    public static ki0 k(Class cls) {
        return new ki0(cls, 1, 1);
    }

    public static ki0 l(Class cls) {
        return new ki0(cls, 2, 0);
    }

    public ua2 c() {
        return this.a;
    }

    public boolean d() {
        return this.c == 2;
    }

    public boolean e() {
        return this.c == 0;
    }

    public boolean equals(Object obj) {
        if (obj instanceof ki0) {
            ki0 ki0Var = (ki0) obj;
            if (this.a.equals(ki0Var.a) && this.b == ki0Var.b && this.c == ki0Var.c) {
                return true;
            }
        }
        return false;
    }

    public boolean f() {
        return this.b == 1;
    }

    public boolean g() {
        return this.b == 2;
    }

    public int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.a);
        sb.append(", type=");
        int i = this.b;
        if (i == 1) {
            str = "required";
        } else {
            str = i == 0 ? "optional" : "set";
        }
        sb.append(str);
        sb.append(", injection=");
        sb.append(b(this.c));
        sb.append("}");
        return sb.toString();
    }

    public ki0(Class cls, int i, int i2) {
        this(ua2.b(cls), i, i2);
    }
}
