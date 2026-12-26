package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class aq1 implements Cloneable {
    public static final Object o = new Object();
    public boolean c;
    public long[] e;
    public Object[] m;
    public int n;

    public aq1(int i) {
        this.c = false;
        if (i == 0) {
            this.e = n20.b;
            this.m = n20.c;
        } else {
            int iF = n20.f(i);
            this.e = new long[iF];
            this.m = new Object[iF];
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
    public aq1 clone() {
        try {
            aq1 aq1Var = (aq1) super.clone();
            aq1Var.e = (long[]) this.e.clone();
            aq1Var.m = (Object[]) this.m.clone();
            return aq1Var;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public boolean g(long j) {
        return k(j) >= 0;
    }

    public final void h() {
        int i = this.n;
        long[] jArr = this.e;
        Object[] objArr = this.m;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != o) {
                if (i3 != i2) {
                    jArr[i2] = jArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.c = false;
        this.n = i2;
    }

    public Object i(long j) {
        return j(j, null);
    }

    public Object j(long j, Object obj) {
        Object obj2;
        int iB = n20.b(this.e, this.n, j);
        return (iB < 0 || (obj2 = this.m[iB]) == o) ? obj : obj2;
    }

    public int k(long j) {
        if (this.c) {
            h();
        }
        return n20.b(this.e, this.n, j);
    }

    public boolean l() {
        return q() == 0;
    }

    public long m(int i) {
        if (this.c) {
            h();
        }
        return this.e[i];
    }

    public void n(long j, Object obj) {
        int iB = n20.b(this.e, this.n, j);
        if (iB >= 0) {
            this.m[iB] = obj;
            return;
        }
        int i = ~iB;
        int i2 = this.n;
        if (i < i2) {
            Object[] objArr = this.m;
            if (objArr[i] == o) {
                this.e[i] = j;
                objArr[i] = obj;
                return;
            }
        }
        if (this.c && i2 >= this.e.length) {
            h();
            i = ~n20.b(this.e, this.n, j);
        }
        int i3 = this.n;
        long[] jArr = this.e;
        if (i3 >= jArr.length) {
            int iF = n20.f(i3 + 1);
            jArr = new long[iF];
            Object[] objArr2 = new Object[iF];
            long[] jArr2 = this.e;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.m;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.e = jArr;
            this.m = objArr2;
        }
        int i4 = this.n;
        if (i4 - i != 0) {
            int i5 = i + 1;
            System.arraycopy(jArr, i, jArr, i5, i4 - i);
            Object[] objArr4 = this.m;
            System.arraycopy(objArr4, i, objArr4, i5, this.n - i);
        }
        this.e[i] = j;
        this.m[i] = obj;
        this.n++;
    }

    public void o(long j) {
        int iB = n20.b(this.e, this.n, j);
        if (iB >= 0) {
            Object[] objArr = this.m;
            Object obj = objArr[iB];
            Object obj2 = o;
            if (obj != obj2) {
                objArr[iB] = obj2;
                this.c = true;
            }
        }
    }

    public void p(int i) {
        Object[] objArr = this.m;
        Object obj = objArr[i];
        Object obj2 = o;
        if (obj != obj2) {
            objArr[i] = obj2;
            this.c = true;
        }
    }

    public int q() {
        if (this.c) {
            h();
        }
        return this.n;
    }

    public Object r(int i) {
        if (this.c) {
            h();
        }
        return this.m[i];
    }

    public String toString() {
        if (q() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.n * 28);
        sb.append('{');
        for (int i = 0; i < this.n; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(m(i));
            sb.append('=');
            Object objR = r(i);
            if (objR != this) {
                sb.append(objR);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public aq1() {
        this(10);
    }
}
