package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class j7 extends ne3 {
    public static final long h = 60000;
    public static final long i = TimeUnit.MILLISECONDS.toNanos(60000);
    public static j7 j;
    public boolean e;
    public j7 f;
    public long g;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements d03 {
        public final /* synthetic */ d03 c;

        public a(d03 d03Var) {
            this.c = d03Var;
        }

        @Override // defpackage.d03
        public void M(okio.a aVar, long j) throws IOException {
            hl3.b(aVar.e, 0L, j);
            while (true) {
                long j2 = 0;
                if (j <= 0) {
                    return;
                }
                st2 st2Var = aVar.c;
                while (j2 < 65536) {
                    j2 += (long) (st2Var.c - st2Var.b);
                    if (j2 >= j) {
                        j2 = j;
                        break;
                    }
                    st2Var = st2Var.f;
                }
                j7.this.k();
                try {
                    try {
                        this.c.M(aVar, j2);
                        j -= j2;
                        j7.this.m(true);
                    } catch (IOException e) {
                        throw j7.this.l(e);
                    }
                } catch (Throwable th) {
                    j7.this.m(false);
                    throw th;
                }
            }
        }

        @Override // defpackage.d03, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            j7.this.k();
            try {
                try {
                    this.c.close();
                    j7.this.m(true);
                } catch (IOException e) {
                    throw j7.this.l(e);
                }
            } catch (Throwable th) {
                j7.this.m(false);
                throw th;
            }
        }

        @Override // defpackage.d03, java.io.Flushable
        public void flush() throws IOException {
            j7.this.k();
            try {
                try {
                    this.c.flush();
                    j7.this.m(true);
                } catch (IOException e) {
                    throw j7.this.l(e);
                }
            } catch (Throwable th) {
                j7.this.m(false);
                throw th;
            }
        }

        @Override // defpackage.d03
        public ne3 i() {
            return j7.this;
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.c + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b implements w33 {
        public final /* synthetic */ w33 c;

        public b(w33 w33Var) {
            this.c = w33Var;
        }

        @Override // defpackage.w33
        public long V(okio.a aVar, long j) throws IOException {
            j7.this.k();
            try {
                try {
                    long jV = this.c.V(aVar, j);
                    j7.this.m(true);
                    return jV;
                } catch (IOException e) {
                    throw j7.this.l(e);
                }
            } catch (Throwable th) {
                j7.this.m(false);
                throw th;
            }
        }

        @Override // defpackage.w33, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            try {
                try {
                    this.c.close();
                    j7.this.m(true);
                } catch (IOException e) {
                    throw j7.this.l(e);
                }
            } catch (Throwable th) {
                j7.this.m(false);
                throw th;
            }
        }

        @Override // defpackage.w33
        public ne3 i() {
            return j7.this;
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.c + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class c extends Thread {
        public c() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0017, code lost:
        
            r1.t();
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                r3 = this;
            L0:
                java.lang.Class<j7> r0 = defpackage.j7.class
                monitor-enter(r0)     // Catch: java.lang.InterruptedException -> L0
                j7 r1 = defpackage.j7.i()     // Catch: java.lang.Throwable -> Lb
                if (r1 != 0) goto Ld
                monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
                goto L0
            Lb:
                r1 = move-exception
                goto L1b
            Ld:
                j7 r2 = defpackage.j7.j     // Catch: java.lang.Throwable -> Lb
                if (r1 != r2) goto L16
                r1 = 0
                defpackage.j7.j = r1     // Catch: java.lang.Throwable -> Lb
                monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
                return
            L16:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
                r1.t()     // Catch: java.lang.InterruptedException -> L0
                goto L0
            L1b:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
                throw r1     // Catch: java.lang.InterruptedException -> L0
            */
            throw new UnsupportedOperationException("Method not decompiled: j7.c.run():void");
        }
    }

    public static j7 i() throws InterruptedException {
        j7 j7Var = j.f;
        if (j7Var == null) {
            long jNanoTime = System.nanoTime();
            j7.class.wait(h);
            if (j.f != null || System.nanoTime() - jNanoTime < i) {
                return null;
            }
            return j;
        }
        long jP = j7Var.p(System.nanoTime());
        if (jP > 0) {
            long j2 = jP / 1000000;
            j7.class.wait(j2, (int) (jP - (1000000 * j2)));
            return null;
        }
        j.f = j7Var.f;
        j7Var.f = null;
        return j7Var;
    }

    public static synchronized boolean j(j7 j7Var) {
        j7 j7Var2 = j;
        while (j7Var2 != null) {
            j7 j7Var3 = j7Var2.f;
            if (j7Var3 == j7Var) {
                j7Var2.f = j7Var.f;
                j7Var.f = null;
                return false;
            }
            j7Var2 = j7Var3;
        }
        return true;
    }

    public static synchronized void q(j7 j7Var, long j2, boolean z) {
        try {
            if (j == null) {
                j = new j7();
                new c().start();
            }
            long jNanoTime = System.nanoTime();
            if (j2 != 0 && z) {
                j7Var.g = Math.min(j2, j7Var.c() - jNanoTime) + jNanoTime;
            } else if (j2 != 0) {
                j7Var.g = j2 + jNanoTime;
            } else {
                if (!z) {
                    throw new AssertionError();
                }
                j7Var.g = j7Var.c();
            }
            long jP = j7Var.p(jNanoTime);
            j7 j7Var2 = j;
            while (true) {
                j7 j7Var3 = j7Var2.f;
                if (j7Var3 == null || jP < j7Var3.p(jNanoTime)) {
                    break;
                    break;
                }
                j7Var2 = j7Var2.f;
            }
            j7Var.f = j7Var2.f;
            j7Var2.f = j7Var;
            if (j7Var2 == j) {
                j7.class.notify();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void k() {
        if (this.e) {
            xu.a("Unbalanced enter/exit");
            return;
        }
        long jH = h();
        boolean zE = e();
        if (jH != 0 || zE) {
            this.e = true;
            q(this, jH, zE);
        }
    }

    public final IOException l(IOException iOException) {
        return !n() ? iOException : o(iOException);
    }

    public final void m(boolean z) throws IOException {
        if (n() && z) {
            throw o(null);
        }
    }

    public final boolean n() {
        if (!this.e) {
            return false;
        }
        this.e = false;
        return j(this);
    }

    public IOException o(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public final long p(long j2) {
        return this.g - j2;
    }

    public final d03 r(d03 d03Var) {
        return new a(d03Var);
    }

    public final w33 s(w33 w33Var) {
        return new b(w33Var);
    }

    public void t() {
    }
}
