package defpackage;

import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class qk2 {
    public static boolean a = Boolean.getBoolean("rx3.scheduler.use-nanotime");
    public static final long b = a(Long.getLong("rx3.scheduler.drift-tolerance", 15).longValue(), System.getProperty("rx3.scheduler.drift-tolerance-unit", "minutes"));

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a implements wj0, Runnable {
        public final Runnable c;
        public final c e;
        public Thread m;

        public a(Runnable runnable, c cVar) {
            this.c = runnable;
            this.e = cVar;
        }

        @Override // defpackage.wj0
        public void dispose() {
            if (this.m == Thread.currentThread()) {
                c cVar = this.e;
                if (cVar instanceof io.reactivex.rxjava3.internal.schedulers.a) {
                    ((io.reactivex.rxjava3.internal.schedulers.a) cVar).h();
                    return;
                }
            }
            this.e.dispose();
        }

        @Override // defpackage.wj0
        public boolean isDisposed() {
            return this.e.isDisposed();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.m = Thread.currentThread();
            try {
                this.c.run();
                dispose();
                this.m = null;
            } catch (Throwable th) {
                try {
                    ii2.o(th);
                    throw th;
                } catch (Throwable th2) {
                    dispose();
                    this.m = null;
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b implements wj0, Runnable {
        public final Runnable c;
        public final c e;
        public volatile boolean m;

        public b(Runnable runnable, c cVar) {
            this.c = runnable;
            this.e = cVar;
        }

        @Override // defpackage.wj0
        public void dispose() {
            this.m = true;
            this.e.dispose();
        }

        @Override // defpackage.wj0
        public boolean isDisposed() {
            return this.m;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.m) {
                return;
            }
            try {
                this.c.run();
            } catch (Throwable th) {
                dispose();
                ii2.o(th);
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static abstract class c implements wj0 {

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public final class a implements Runnable {
            public final Runnable c;
            public final SequentialDisposable e;
            public final long m;
            public long n;
            public long o;
            public long p;

            public a(long j, Runnable runnable, long j2, SequentialDisposable sequentialDisposable, long j3) {
                this.c = runnable;
                this.e = sequentialDisposable;
                this.m = j3;
                this.o = j2;
                this.p = j;
            }

            /* JADX WARN: Code duplicated, block: B:10:0x0035  */
            @Override // java.lang.Runnable
            public void run() {
                long j;
                this.c.run();
                if (this.e.isDisposed()) {
                    return;
                }
                c cVar = c.this;
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                long jA = cVar.a(timeUnit);
                long j2 = qk2.b;
                long j3 = jA + j2;
                long j4 = this.o;
                if (j3 >= j4) {
                    long j5 = this.m;
                    if (jA >= j4 + j5 + j2) {
                        long j6 = this.m;
                        long j7 = jA + j6;
                        long j8 = this.n + 1;
                        this.n = j8;
                        this.p = j7 - (j6 * j8);
                        j = j7;
                    } else {
                        long j9 = this.p;
                        long j10 = this.n + 1;
                        this.n = j10;
                        j = j9 + (j10 * j5);
                    }
                } else {
                    long j11 = this.m;
                    long j12 = jA + j11;
                    long j13 = this.n + 1;
                    this.n = j13;
                    this.p = j12 - (j11 * j13);
                    j = j12;
                }
                this.o = jA;
                this.e.replace(c.this.c(this, j - jA, timeUnit));
            }
        }

        public long a(TimeUnit timeUnit) {
            return qk2.b(timeUnit);
        }

        public wj0 b(Runnable runnable) {
            return c(runnable, 0L, TimeUnit.NANOSECONDS);
        }

        public abstract wj0 c(Runnable runnable, long j, TimeUnit timeUnit);

        public wj0 d(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
            SequentialDisposable sequentialDisposable = new SequentialDisposable();
            SequentialDisposable sequentialDisposable2 = new SequentialDisposable(sequentialDisposable);
            Runnable runnableQ = ii2.q(runnable);
            long nanos = timeUnit.toNanos(j2);
            long jA = a(TimeUnit.NANOSECONDS);
            wj0 wj0VarC = c(new a(jA + timeUnit.toNanos(j), runnableQ, jA, sequentialDisposable2, nanos), j, timeUnit);
            if (wj0VarC == EmptyDisposable.INSTANCE) {
                return wj0VarC;
            }
            sequentialDisposable.replace(wj0VarC);
            return sequentialDisposable2;
        }
    }

    public static long a(long j, String str) {
        if ("seconds".equalsIgnoreCase(str)) {
            return TimeUnit.SECONDS.toNanos(j);
        }
        return "milliseconds".equalsIgnoreCase(str) ? TimeUnit.MILLISECONDS.toNanos(j) : TimeUnit.MINUTES.toNanos(j);
    }

    public static long b(TimeUnit timeUnit) {
        return !a ? timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS) : timeUnit.convert(System.nanoTime(), TimeUnit.NANOSECONDS);
    }

    public abstract c c();

    public wj0 d(Runnable runnable) {
        return e(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    public wj0 e(Runnable runnable, long j, TimeUnit timeUnit) {
        c cVarC = c();
        a aVar = new a(ii2.q(runnable), cVarC);
        cVarC.c(aVar, j, timeUnit);
        return aVar;
    }

    public wj0 f(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        c cVarC = c();
        b bVar = new b(ii2.q(runnable), cVarC);
        wj0 wj0VarD = cVarC.d(bVar, j, j2, timeUnit);
        return wj0VarD == EmptyDisposable.INSTANCE ? wj0VarD : bVar;
    }
}
