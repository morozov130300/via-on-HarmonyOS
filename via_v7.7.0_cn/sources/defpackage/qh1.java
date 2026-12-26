package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class qh1 extends oh1 {
    public static final a o = new a(null);
    public static final qh1 p = new qh1(1, 0);

    public qh1(int i, int i2) {
        super(i, i2, 1);
    }

    @Override // defpackage.oh1
    public boolean equals(Object obj) {
        if (!(obj instanceof qh1)) {
            return false;
        }
        if (isEmpty() && ((qh1) obj).isEmpty()) {
            return true;
        }
        qh1 qh1Var = (qh1) obj;
        return c() == qh1Var.c() && f() == qh1Var.f();
    }

    @Override // defpackage.oh1
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (c() * 31) + f();
    }

    @Override // defpackage.oh1
    public boolean isEmpty() {
        return c() > f();
    }

    public boolean n(int i) {
        return c() <= i && i <= f();
    }

    public Integer o() {
        return Integer.valueOf(f());
    }

    public Integer p() {
        return Integer.valueOf(c());
    }

    @Override // defpackage.oh1
    public String toString() {
        return c() + ".." + f();
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a {
        public /* synthetic */ a(xe0 xe0Var) {
            this();
        }

        public final qh1 a() {
            return qh1.p;
        }

        public a() {
        }
    }
}
