package defpackage;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class j43 implements hz2 {
    public static final int s = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();
    public static final Object t = new Object();
    public int e;
    public long m;
    public final int n;
    public AtomicReferenceArray o;
    public final int p;
    public AtomicReferenceArray q;
    public final AtomicLong c = new AtomicLong();
    public final AtomicLong r = new AtomicLong();

    public j43(int i) {
        int iA = a82.a(Math.max(8, i));
        int i2 = iA - 1;
        AtomicReferenceArray atomicReferenceArray = new AtomicReferenceArray(iA + 1);
        this.o = atomicReferenceArray;
        this.n = i2;
        a(iA);
        this.q = atomicReferenceArray;
        this.p = i2;
        this.m = iA - 2;
        o(0L);
    }

    public static int c(long j, int i) {
        return b(((int) j) & i);
    }

    public static Object g(AtomicReferenceArray atomicReferenceArray, int i) {
        return atomicReferenceArray.get(i);
    }

    private void l(long j) {
        this.r.lazySet(j);
    }

    public static void m(AtomicReferenceArray atomicReferenceArray, int i, Object obj) {
        atomicReferenceArray.lazySet(i, obj);
    }

    private void o(long j) {
        this.c.lazySet(j);
    }

    public final void a(int i) {
        this.e = Math.min(i / 4, s);
    }

    @Override // defpackage.jz2
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    public final long d() {
        return this.r.get();
    }

    public final long e() {
        return this.c.get();
    }

    public final long f() {
        return this.r.get();
    }

    public final AtomicReferenceArray h(AtomicReferenceArray atomicReferenceArray, int i) {
        int iB = b(i);
        AtomicReferenceArray atomicReferenceArray2 = (AtomicReferenceArray) g(atomicReferenceArray, iB);
        m(atomicReferenceArray, iB, null);
        return atomicReferenceArray2;
    }

    public final long i() {
        return this.c.get();
    }

    @Override // defpackage.jz2
    public boolean isEmpty() {
        return i() == f();
    }

    public final Object j(AtomicReferenceArray atomicReferenceArray, long j, int i) {
        this.q = atomicReferenceArray;
        int iC = c(j, i);
        Object objG = g(atomicReferenceArray, iC);
        if (objG != null) {
            m(atomicReferenceArray, iC, null);
            l(j + 1);
        }
        return objG;
    }

    public final void k(AtomicReferenceArray atomicReferenceArray, long j, int i, Object obj, long j2) {
        AtomicReferenceArray atomicReferenceArray2 = new AtomicReferenceArray(atomicReferenceArray.length());
        this.o = atomicReferenceArray2;
        this.m = (j2 + j) - 1;
        m(atomicReferenceArray2, i, obj);
        n(atomicReferenceArray, atomicReferenceArray2);
        m(atomicReferenceArray, i, t);
        o(j + 1);
    }

    public final void n(AtomicReferenceArray atomicReferenceArray, AtomicReferenceArray atomicReferenceArray2) {
        m(atomicReferenceArray, b(atomicReferenceArray.length() - 1), atomicReferenceArray2);
    }

    @Override // defpackage.jz2
    public boolean offer(Object obj) {
        if (obj == null) {
            di2.a("Null is not a valid element");
            return false;
        }
        AtomicReferenceArray atomicReferenceArray = this.o;
        long jE = e();
        int i = this.n;
        int iC = c(jE, i);
        if (jE < this.m) {
            return p(atomicReferenceArray, obj, jE, iC);
        }
        long j = ((long) this.e) + jE;
        if (g(atomicReferenceArray, c(j, i)) == null) {
            this.m = j - 1;
            return p(atomicReferenceArray, obj, jE, iC);
        }
        if (g(atomicReferenceArray, c(jE + 1, i)) == null) {
            return p(atomicReferenceArray, obj, jE, iC);
        }
        k(atomicReferenceArray, jE, iC, obj, i);
        return true;
    }

    public final boolean p(AtomicReferenceArray atomicReferenceArray, Object obj, long j, int i) {
        m(atomicReferenceArray, i, obj);
        o(j + 1);
        return true;
    }

    @Override // defpackage.hz2, defpackage.jz2
    public Object poll() {
        AtomicReferenceArray atomicReferenceArray = this.q;
        long jD = d();
        int i = this.p;
        int iC = c(jD, i);
        Object objG = g(atomicReferenceArray, iC);
        boolean z = objG == t;
        if (objG == null || z) {
            if (z) {
                return j(h(atomicReferenceArray, i + 1), jD, i);
            }
            return null;
        }
        m(atomicReferenceArray, iC, null);
        l(jD + 1);
        return objG;
    }

    public static int b(int i) {
        return i;
    }
}
