package defpackage;

import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class c20 {
    public static final Executor g = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), fl3.G("OkHttp ConnectionPool", true));
    public final int a;
    public final long b;
    public final Runnable c;
    public final Deque d;
    public final fi2 e;
    public boolean f;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            while (true) {
                long jA = c20.this.a(System.nanoTime());
                if (jA == -1) {
                    return;
                }
                if (jA > 0) {
                    long j = jA / 1000000;
                    long j2 = jA - (1000000 * j);
                    synchronized (c20.this) {
                        try {
                            c20.this.wait(j, (int) j2);
                        } catch (InterruptedException unused) {
                        }
                    }
                }
            }
        }
    }

    public c20(int i, long j, TimeUnit timeUnit) {
        this.c = new a();
        this.d = new ArrayDeque();
        this.e = new fi2();
        this.a = i;
        this.b = timeUnit.toNanos(j);
        if (j > 0) {
            return;
        }
        cv.a("keepAliveDuration <= 0: ", j);
        throw null;
    }

    public long a(long j) {
        synchronized (this) {
            try {
                ze2 ze2Var = null;
                long j2 = Long.MIN_VALUE;
                int i = 0;
                int i2 = 0;
                for (ze2 ze2Var2 : this.d) {
                    if (f(ze2Var2, j) > 0) {
                        i2++;
                    } else {
                        i++;
                        long j3 = j - ze2Var2.o;
                        if (j3 > j2) {
                            ze2Var = ze2Var2;
                            j2 = j3;
                        }
                    }
                }
                long j4 = this.b;
                if (j2 < j4 && i <= this.a) {
                    if (i > 0) {
                        return j4 - j2;
                    }
                    if (i2 > 0) {
                        return j4;
                    }
                    this.f = false;
                    return -1L;
                }
                this.d.remove(ze2Var);
                fl3.h(ze2Var.q());
                return 0L;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean b(ze2 ze2Var) {
        if (ze2Var.k || this.a == 0) {
            this.d.remove(ze2Var);
            return true;
        }
        notifyAll();
        return false;
    }

    public Socket c(w2 w2Var, z43 z43Var) {
        for (ze2 ze2Var : this.d) {
            if (ze2Var.l(w2Var, null) && ze2Var.n() && ze2Var != z43Var.d()) {
                return z43Var.m(ze2Var);
            }
        }
        return null;
    }

    public void d() {
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    ze2 ze2Var = (ze2) it.next();
                    if (ze2Var.n.isEmpty()) {
                        ze2Var.k = true;
                        arrayList.add(ze2Var);
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            fl3.h(((ze2) obj).q());
        }
    }

    public ze2 e(w2 w2Var, z43 z43Var, ei2 ei2Var) {
        for (ze2 ze2Var : this.d) {
            if (ze2Var.l(w2Var, ei2Var)) {
                z43Var.a(ze2Var, true);
                return ze2Var;
            }
        }
        return null;
    }

    public final int f(ze2 ze2Var, long j) {
        List list = ze2Var.n;
        int i = 0;
        while (i < list.size()) {
            Reference reference = (Reference) list.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                r62.j().q("A connection to " + ze2Var.p().a().l() + " was leaked. Did you forget to close a response body?", ((z43.a) reference).a);
                list.remove(i);
                ze2Var.k = true;
                if (list.isEmpty()) {
                    ze2Var.o = j - this.b;
                    return 0;
                }
            }
        }
        return list.size();
    }

    public void g(ze2 ze2Var) {
        if (!this.f) {
            this.f = true;
            g.execute(this.c);
        }
        this.d.add(ze2Var);
    }

    public c20() {
        this(5, 5L, TimeUnit.MINUTES);
    }
}
