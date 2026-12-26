package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class oh1 implements Iterable {
    public static final a n = new a(null);
    public final int c;
    public final int e;
    public final int m;

    public oh1(int i, int i2, int i3) {
        if (i3 == 0) {
            py1.a("Step must be non-zero.");
            throw null;
        }
        if (i3 == Integer.MIN_VALUE) {
            py1.a("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.c = i;
        this.e = h92.b(i, i2, i3);
        this.m = i3;
    }

    public final int c() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof oh1)) {
            return false;
        }
        if (isEmpty() && ((oh1) obj).isEmpty()) {
            return true;
        }
        oh1 oh1Var = (oh1) obj;
        return this.c == oh1Var.c && this.e == oh1Var.e && this.m == oh1Var.m;
    }

    public final int f() {
        return this.e;
    }

    public final int g() {
        return this.m;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public nh1 iterator() {
        return new ph1(this.c, this.e, this.m);
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.c * 31) + this.e) * 31) + this.m;
    }

    public boolean isEmpty() {
        int i = this.m;
        int i2 = this.c;
        if (i > 0) {
            return i2 > this.e;
        }
        return i2 < this.e;
    }

    public String toString() {
        StringBuilder sb;
        int i;
        int i2 = this.m;
        int i3 = this.c;
        if (i2 > 0) {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append("..");
            sb.append(this.e);
            sb.append(" step ");
            i = this.m;
        } else {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append(" downTo ");
            sb.append(this.e);
            sb.append(" step ");
            i = -this.m;
        }
        sb.append(i);
        return sb.toString();
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a {
        public /* synthetic */ a(xe0 xe0Var) {
            this();
        }

        public final oh1 a(int i, int i2, int i3) {
            return new oh1(i, i2, i3);
        }

        public a() {
        }
    }
}
