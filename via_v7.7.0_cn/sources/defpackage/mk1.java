package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class mk1 implements Comparable {
    public static final a o = new a(null);
    public static final mk1 p = nk1.a();
    public final int c;
    public final int e;
    public final int m;
    public final int n;

    public mk1(int i, int i2, int i3) {
        this.c = i;
        this.e = i2;
        this.m = i3;
        this.n = d(i, i2, i3);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(mk1 mk1Var) {
        mk1Var.getClass();
        return this.n - mk1Var.n;
    }

    public final int d(int i, int i2, int i3) {
        if (i >= 0 && i < 256 && i2 >= 0 && i2 < 256 && i3 >= 0 && i3 < 256) {
            return (i << 16) + (i2 << 8) + i3;
        }
        throw new IllegalArgumentException(("Version components are out of range: " + i + '.' + i2 + '.' + i3).toString());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        mk1 mk1Var = obj instanceof mk1 ? (mk1) obj : null;
        return mk1Var != null && this.n == mk1Var.n;
    }

    public int hashCode() {
        return this.n;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.c);
        sb.append('.');
        sb.append(this.e);
        sb.append('.');
        sb.append(this.m);
        return sb.toString();
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a {
        public /* synthetic */ a(xe0 xe0Var) {
            this();
        }

        public a() {
        }
    }
}
