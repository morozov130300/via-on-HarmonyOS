package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class jw0 {
    public static final a c = new a(null);
    public static final jw0 d = new jw0(0, 0 == true ? 1 : 0, 2, 0 == true ? 1 : 0);
    public final int a;
    public final String b;

    public /* synthetic */ jw0(int i, String str, int i2, xe0 xe0Var) {
        this(i, (i2 & 2) != 0 ? null : str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jw0)) {
            return false;
        }
        jw0 jw0Var = (jw0) obj;
        return this.a == jw0Var.a && ai1.a(this.b, jw0Var.b);
    }

    public int hashCode() {
        int i = this.a * 31;
        String str = this.b;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "Error(code=" + this.a + ", message=" + this.b + ')';
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a {
        public /* synthetic */ a(xe0 xe0Var) {
            this();
        }

        public final jw0 a() {
            return jw0.d;
        }

        public a() {
        }
    }

    public jw0(int i, String str) {
        this.a = i;
        this.b = str;
    }
}
