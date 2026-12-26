package defpackage;

import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class nf3 extends qk2 {
    public static final nf3 c = new nf3();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a implements Runnable {
        public final Runnable c;
        public final c e;
        public final long m;

        public a(Runnable runnable, c cVar, long j) {
            this.c = runnable;
            this.e = cVar;
            this.m = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.e.n) {
                return;
            }
            long jA = this.e.a(TimeUnit.MILLISECONDS);
            long j = this.m;
            if (j > jA) {
                try {
                    Thread.sleep(j - jA);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    ii2.o(e);
                    return;
                }
            }
            if (this.e.n) {
                return;
            }
            this.c.run();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b implements Comparable {
        public final Runnable c;
        public final long e;
        public final int m;
        public volatile boolean n;

        public b(Runnable runnable, Long l, int i) {
            this.c = runnable;
            this.e = l.longValue();
            this.m = i;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            int iCompare = Long.compare(this.e, bVar.e);
            return iCompare == 0 ? Integer.compare(this.m, bVar.m) : iCompare;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class c extends qk2.c implements wj0 {
        public final PriorityBlockingQueue c = new PriorityBlockingQueue();
        public final AtomicInteger e = new AtomicInteger();
        public final AtomicInteger m = new AtomicInteger();
        public volatile boolean n;

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public final class a implements Runnable {
            public final b c;

            public a(b bVar) {
                this.c = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.c.n = true;
                c.this.c.remove(this.c);
            }
        }

        @Override // qk2.c
        public wj0 b(Runnable runnable) {
            return e(runnable, a(TimeUnit.MILLISECONDS));
        }

        @Override // qk2.c
        public wj0 c(Runnable runnable, long j, TimeUnit timeUnit) {
            long jA = a(TimeUnit.MILLISECONDS) + timeUnit.toMillis(j);
            return e(new a(runnable, this, jA), jA);
        }

        @Override // defpackage.wj0
        public void dispose() {
            this.n = true;
        }

        public wj0 e(Runnable runnable, long j) {
            if (this.n) {
                return EmptyDisposable.INSTANCE;
            }
            b bVar = new b(runnable, Long.valueOf(j), this.m.incrementAndGet());
            this.c.add(bVar);
            if (this.e.getAndIncrement() != 0) {
                return io.reactivex.rxjava3.disposables.a.c(new a(bVar));
            }
            int iAddAndGet = 1;
            while (true) {
                boolean z = this.n;
                PriorityBlockingQueue priorityBlockingQueue = this.c;
                if (z) {
                    priorityBlockingQueue.clear();
                    return EmptyDisposable.INSTANCE;
                }
                b bVar2 = (b) priorityBlockingQueue.poll();
                if (bVar2 == null) {
                    iAddAndGet = this.e.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return EmptyDisposable.INSTANCE;
                    }
                } else if (!bVar2.n) {
                    bVar2.c.run();
                }
            }
        }

        @Override // defpackage.wj0
        public boolean isDisposed() {
            return this.n;
        }
    }

    public static nf3 g() {
        return c;
    }

    @Override // defpackage.qk2
    public qk2.c c() {
        return new c();
    }

    @Override // defpackage.qk2
    public wj0 d(Runnable runnable) {
        ii2.q(runnable).run();
        return EmptyDisposable.INSTANCE;
    }

    @Override // defpackage.qk2
    public wj0 e(Runnable runnable, long j, TimeUnit timeUnit) {
        try {
            timeUnit.sleep(j);
            ii2.q(runnable).run();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            ii2.o(e);
        }
        return EmptyDisposable.INSTANCE;
    }
}
