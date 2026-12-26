package defpackage;

import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import io.reactivex.rxjava3.internal.schedulers.RxThreadFactory;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ei1 extends qk2 {
    public static final RxThreadFactory e;
    public static final RxThreadFactory f;
    public static final c i;
    public static boolean j;
    public static final a k;
    public final ThreadFactory c;
    public final AtomicReference d;
    public static final TimeUnit h = TimeUnit.SECONDS;
    public static final long g = Long.getLong("rx3.io-keep-alive-time", 60).longValue();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a implements Runnable {
        public final long c;
        public final ConcurrentLinkedQueue e;
        public final v10 m;
        public final ScheduledExecutorService n;
        public final Future o;
        public final ThreadFactory p;

        public a(long j, TimeUnit timeUnit, ThreadFactory threadFactory) {
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool;
            ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
            long nanos = timeUnit != null ? timeUnit.toNanos(j) : 0L;
            this.c = nanos;
            this.e = new ConcurrentLinkedQueue();
            this.m = new v10();
            this.p = threadFactory;
            if (timeUnit != null) {
                scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, ei1.f);
                scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(this, nanos, nanos, TimeUnit.NANOSECONDS);
            } else {
                scheduledExecutorServiceNewScheduledThreadPool = null;
                scheduledFutureScheduleWithFixedDelay = null;
            }
            this.n = scheduledExecutorServiceNewScheduledThreadPool;
            this.o = scheduledFutureScheduleWithFixedDelay;
        }

        public static void a(ConcurrentLinkedQueue concurrentLinkedQueue, v10 v10Var) {
            if (concurrentLinkedQueue.isEmpty()) {
                return;
            }
            long jC = c();
            Iterator it = concurrentLinkedQueue.iterator();
            while (it.hasNext()) {
                c cVar = (c) it.next();
                if (cVar.i() > jC) {
                    return;
                }
                if (concurrentLinkedQueue.remove(cVar)) {
                    v10Var.b(cVar);
                }
            }
        }

        public static long c() {
            return System.nanoTime();
        }

        public c b() {
            if (this.m.isDisposed()) {
                return ei1.i;
            }
            while (!this.e.isEmpty()) {
                c cVar = (c) this.e.poll();
                if (cVar != null) {
                    return cVar;
                }
            }
            c cVar2 = new c(this.p);
            this.m.a(cVar2);
            return cVar2;
        }

        public void d(c cVar) {
            cVar.j(c() + this.c);
            this.e.offer(cVar);
        }

        public void e() {
            this.m.dispose();
            Future future = this.o;
            if (future != null) {
                future.cancel(true);
            }
            ScheduledExecutorService scheduledExecutorService = this.n;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            a(this.e, this.m);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class b extends qk2.c implements Runnable {
        public final a e;
        public final c m;
        public final AtomicBoolean n = new AtomicBoolean();
        public final v10 c = new v10();

        public b(a aVar) {
            this.e = aVar;
            this.m = aVar.b();
        }

        @Override // qk2.c
        public wj0 c(Runnable runnable, long j, TimeUnit timeUnit) {
            return this.c.isDisposed() ? EmptyDisposable.INSTANCE : this.m.e(runnable, j, timeUnit, this.c);
        }

        @Override // defpackage.wj0
        public void dispose() {
            if (this.n.compareAndSet(false, true)) {
                this.c.dispose();
                if (ei1.j) {
                    this.m.e(this, 0L, TimeUnit.NANOSECONDS, null);
                } else {
                    this.e.d(this.m);
                }
            }
        }

        @Override // defpackage.wj0
        public boolean isDisposed() {
            return this.n.get();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.e.d(this.m);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class c extends io.reactivex.rxjava3.internal.schedulers.a {
        public long m;

        public c(ThreadFactory threadFactory) {
            super(threadFactory);
            this.m = 0L;
        }

        public long i() {
            return this.m;
        }

        public void j(long j) {
            this.m = j;
        }
    }

    static {
        c cVar = new c(new RxThreadFactory("RxCachedThreadSchedulerShutdown"));
        i = cVar;
        cVar.dispose();
        int iMax = Math.max(1, Math.min(10, Integer.getInteger("rx3.io-priority", 5).intValue()));
        RxThreadFactory rxThreadFactory = new RxThreadFactory("RxCachedThreadScheduler", iMax);
        e = rxThreadFactory;
        f = new RxThreadFactory("RxCachedWorkerPoolEvictor", iMax);
        j = Boolean.getBoolean("rx3.io-scheduled-release");
        a aVar = new a(0L, null, rxThreadFactory);
        k = aVar;
        aVar.e();
    }

    public ei1(ThreadFactory threadFactory) {
        this.c = threadFactory;
        this.d = new AtomicReference(k);
        g();
    }

    @Override // defpackage.qk2
    public qk2.c c() {
        return new b((a) this.d.get());
    }

    public void g() {
        a aVar = new a(g, h, this.c);
        if (v7.a(this.d, k, aVar)) {
            return;
        }
        aVar.e();
    }

    public ei1() {
        this(e);
    }
}
