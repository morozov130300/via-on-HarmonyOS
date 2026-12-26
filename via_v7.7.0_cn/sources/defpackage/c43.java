package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class c43 implements Cloneable {
    public static final Object o = new Object();
    public boolean c;
    public int[] e;
    public Object[] m;
    public int n;

    public c43(int i) {
        this.c = false;
        if (i == 0) {
            this.e = n20.a;
            this.m = n20.c;
        } else {
            int iE = n20.e(i);
            this.e = new int[iE];
            this.m = new Object[iE];
        }
    }

    public void c() {
        int i = this.n;
        Object[] objArr = this.m;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.n = 0;
        this.c = false;
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public c43 clone() {
        try {
            c43 c43Var = (c43) super.clone();
            c43Var.e = (int[]) this.e.clone();
            c43Var.m = (Object[]) this.m.clone();
            return c43Var;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public final void g() {
        int i = this.n;
        int[] iArr = this.e;
        Object[] objArr = this.m;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != o) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.c = false;
        this.n = i2;
    }

    public int h(int i) {
        if (this.c) {
            g();
        }
        return this.e[i];
    }

    public int i() {
        if (this.c) {
            g();
        }
        return this.n;
    }

    public Object j(int i) {
        if (this.c) {
            g();
        }
        return this.m[i];
    }

    public String toString() {
        if (i() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.n * 28);
        sb.append('{');
        for (int i = 0; i < this.n; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(h(i));
            sb.append('=');
            Object objJ = j(i);
            if (objJ != this) {
                sb.append(objJ);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public c43() {
        this(10);
    }
}
