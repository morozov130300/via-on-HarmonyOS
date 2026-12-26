package io.reactivex.rxjava3.internal.schedulers;

import defpackage.ii2;
import defpackage.mh1;
import defpackage.qk2;
import defpackage.sk2;
import defpackage.v10;
import defpackage.wj0;
import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class b extends qk2 {
    public static final RxThreadFactory e;
    public static final ScheduledExecutorService f;
    public final ThreadFactory c;
    public final AtomicReference d;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a extends qk2.c {
        public final ScheduledExecutorService c;
        public final v10 e = new v10();
        public volatile boolean m;

        public a(ScheduledExecutorService scheduledExecutorService) {
            this.c = scheduledExecutorService;
        }

        @Override // qk2.c
        public wj0 c(Runnable runnable, long j, TimeUnit timeUnit) {
            if (this.m) {
                return EmptyDisposable.INSTANCE;
            }
            ScheduledRunnable scheduledRunnable = new ScheduledRunnable(ii2.q(runnable), this.e);
            this.e.a(scheduledRunnable);
            ScheduledExecutorService scheduledExecutorService = this.c;
            try {
                scheduledRunnable.setFuture(j <= 0 ? scheduledExecutorService.submit((Callable) scheduledRunnable) : scheduledExecutorService.schedule((Callable) scheduledRunnable, j, timeUnit));
                return scheduledRunnable;
            } catch (RejectedExecutionException e) {
                dispose();
                ii2.o(e);
                return EmptyDisposable.INSTANCE;
            }
        }

        @Override // defpackage.wj0
        public void dispose() {
            if (this.m) {
                return;
            }
            this.m = true;
            this.e.dispose();
        }

        @Override // defpackage.wj0
        public boolean isDisposed() {
            return this.m;
        }
    }

    static {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(0);
        f = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.shutdown();
        e = new RxThreadFactory("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx3.single-priority", 5).intValue())), true);
    }

    public b(ThreadFactory threadFactory) {
        AtomicReference atomicReference = new AtomicReference();
        this.d = atomicReference;
        this.c = threadFactory;
        atomicReference.lazySet(g(threadFactory));
    }

    public static ScheduledExecutorService g(ThreadFactory threadFactory) {
        return sk2.a(threadFactory);
    }

    @Override // defpackage.qk2
    public qk2.c c() {
        return new a((ScheduledExecutorService) this.d.get());
    }

    @Override // defpackage.qk2
    public wj0 e(Runnable runnable, long j, TimeUnit timeUnit) {
        ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(ii2.q(runnable), true);
        AtomicReference atomicReference = this.d;
        try {
            scheduledDirectTask.setFuture(j <= 0 ? ((ScheduledExecutorService) atomicReference.get()).submit(scheduledDirectTask) : ((ScheduledExecutorService) atomicReference.get()).schedule(scheduledDirectTask, j, timeUnit));
            return scheduledDirectTask;
        } catch (RejectedExecutionException e2) {
            ii2.o(e2);
            return EmptyDisposable.INSTANCE;
        }
    }

    @Override // defpackage.qk2
    public wj0 f(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        Runnable runnableQ = ii2.q(runnable);
        if (j2 > 0) {
            ScheduledDirectPeriodicTask scheduledDirectPeriodicTask = new ScheduledDirectPeriodicTask(runnableQ, true);
            try {
                scheduledDirectPeriodicTask.setFuture(((ScheduledExecutorService) this.d.get()).scheduleAtFixedRate(scheduledDirectPeriodicTask, j, j2, timeUnit));
                return scheduledDirectPeriodicTask;
            } catch (RejectedExecutionException e2) {
                ii2.o(e2);
                return EmptyDisposable.INSTANCE;
            }
        }
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.d.get();
        mh1 mh1Var = new mh1(runnableQ, scheduledExecutorService);
        try {
            mh1Var.c(j <= 0 ? scheduledExecutorService.submit(mh1Var) : scheduledExecutorService.schedule(mh1Var, j, timeUnit));
            return mh1Var;
        } catch (RejectedExecutionException e3) {
            ii2.o(e3);
            return EmptyDisposable.INSTANCE;
        }
    }

    public b() {
        this(e);
    }
}
