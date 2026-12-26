package io.reactivex.rxjava3.internal.schedulers;

import defpackage.ii2;
import defpackage.mh1;
import defpackage.qk2;
import defpackage.sk2;
import defpackage.wj0;
import defpackage.yj0;
import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class a extends qk2.c implements wj0 {
    public final ScheduledExecutorService c;
    public volatile boolean e;

    public a(ThreadFactory threadFactory) {
        this.c = sk2.a(threadFactory);
    }

    @Override // qk2.c
    public wj0 b(Runnable runnable) {
        return c(runnable, 0L, null);
    }

    @Override // qk2.c
    public wj0 c(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.e ? EmptyDisposable.INSTANCE : e(runnable, j, timeUnit, null);
    }

    @Override // defpackage.wj0
    public void dispose() {
        if (this.e) {
            return;
        }
        this.e = true;
        this.c.shutdownNow();
    }

    public ScheduledRunnable e(Runnable runnable, long j, TimeUnit timeUnit, yj0 yj0Var) {
        ScheduledRunnable scheduledRunnable = new ScheduledRunnable(ii2.q(runnable), yj0Var);
        if (yj0Var != null && !yj0Var.a(scheduledRunnable)) {
            return scheduledRunnable;
        }
        ScheduledExecutorService scheduledExecutorService = this.c;
        try {
            scheduledRunnable.setFuture(j <= 0 ? scheduledExecutorService.submit((Callable) scheduledRunnable) : scheduledExecutorService.schedule((Callable) scheduledRunnable, j, timeUnit));
            return scheduledRunnable;
        } catch (RejectedExecutionException e) {
            if (yj0Var != null) {
                yj0Var.b(scheduledRunnable);
            }
            ii2.o(e);
            return scheduledRunnable;
        }
    }

    public wj0 f(Runnable runnable, long j, TimeUnit timeUnit) {
        ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(ii2.q(runnable), true);
        ScheduledExecutorService scheduledExecutorService = this.c;
        try {
            scheduledDirectTask.setFuture(j <= 0 ? scheduledExecutorService.submit(scheduledDirectTask) : scheduledExecutorService.schedule(scheduledDirectTask, j, timeUnit));
            return scheduledDirectTask;
        } catch (RejectedExecutionException e) {
            ii2.o(e);
            return EmptyDisposable.INSTANCE;
        }
    }

    public wj0 g(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        Runnable runnableQ = ii2.q(runnable);
        if (j2 > 0) {
            ScheduledDirectPeriodicTask scheduledDirectPeriodicTask = new ScheduledDirectPeriodicTask(runnableQ, true);
            try {
                scheduledDirectPeriodicTask.setFuture(this.c.scheduleAtFixedRate(scheduledDirectPeriodicTask, j, j2, timeUnit));
                return scheduledDirectPeriodicTask;
            } catch (RejectedExecutionException e) {
                ii2.o(e);
                return EmptyDisposable.INSTANCE;
            }
        }
        mh1 mh1Var = new mh1(runnableQ, this.c);
        ScheduledExecutorService scheduledExecutorService = this.c;
        try {
            mh1Var.c(j <= 0 ? scheduledExecutorService.submit(mh1Var) : scheduledExecutorService.schedule(mh1Var, j, timeUnit));
            return mh1Var;
        } catch (RejectedExecutionException e2) {
            ii2.o(e2);
            return EmptyDisposable.INSTANCE;
        }
    }

    public void h() {
        if (this.e) {
            return;
        }
        this.e = true;
        this.c.shutdown();
    }

    @Override // defpackage.wj0
    public boolean isDisposed() {
        return this.e;
    }
}
