package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ei0 implements ScheduledExecutorService, AutoCloseable {
    public final ExecutorService c;
    public final ScheduledExecutorService e;

    public ei0(ExecutorService executorService, ScheduledExecutorService scheduledExecutorService) {
        this.c = executorService;
        this.e = scheduledExecutorService;
    }

    public static /* synthetic */ void g(Callable callable, fi0.b bVar) {
        try {
            bVar.set(callable.call());
        } catch (Exception e) {
            bVar.a(e);
        }
    }

    public static /* synthetic */ void h(Runnable runnable, fi0.b bVar) throws Exception {
        try {
            runnable.run();
        } catch (Exception e) {
            bVar.a(e);
            throw e;
        }
    }

    public static /* synthetic */ void l(Runnable runnable, fi0.b bVar) {
        try {
            runnable.run();
        } catch (Exception e) {
            bVar.a(e);
        }
    }

    public static /* synthetic */ void n(Runnable runnable, fi0.b bVar) {
        try {
            runnable.run();
            bVar.set(null);
        } catch (Exception e) {
            bVar.a(e);
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, TimeUnit timeUnit) {
        return this.c.awaitTermination(j, timeUnit);
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        nk0.a(this);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.c.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection) {
        return this.c.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection) {
        return this.c.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.c.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.c.isTerminated();
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture schedule(final Runnable runnable, final long j, final TimeUnit timeUnit) {
        return new fi0(new fi0.c() { // from class: sh0
            @Override // fi0.c
            public final ScheduledFuture a(fi0.b bVar) {
                ei0 ei0Var = this.a;
                return ei0Var.e.schedule(new Runnable() { // from class: zh0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ei0Var.c.execute(new Runnable() { // from class: ci0
                            @Override // java.lang.Runnable
                            public final void run() {
                                ei0.n(runnable, bVar);
                            }
                        });
                    }
                }, j, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture scheduleAtFixedRate(final Runnable runnable, final long j, final long j2, final TimeUnit timeUnit) {
        return new fi0(new fi0.c() { // from class: vh0
            @Override // fi0.c
            public final ScheduledFuture a(fi0.b bVar) {
                ei0 ei0Var = this.a;
                return ei0Var.e.scheduleAtFixedRate(new Runnable() { // from class: yh0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ei0Var.c.execute(new Runnable() { // from class: th0
                            @Override // java.lang.Runnable
                            public final void run() throws Exception {
                                ei0.h(runnable, bVar);
                            }
                        });
                    }
                }, j, j2, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture scheduleWithFixedDelay(final Runnable runnable, final long j, final long j2, final TimeUnit timeUnit) {
        return new fi0(new fi0.c() { // from class: wh0
            @Override // fi0.c
            public final ScheduledFuture a(fi0.b bVar) {
                ei0 ei0Var = this.a;
                return ei0Var.e.scheduleWithFixedDelay(new Runnable() { // from class: bi0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.c.c.execute(new Runnable() { // from class: uh0
                            @Override // java.lang.Runnable
                            public final void run() {
                                ei0.l(runnable, bVar);
                            }
                        });
                    }
                }, j, j2, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        throw new UnsupportedOperationException("Shutting down is not allowed.");
    }

    @Override // java.util.concurrent.ExecutorService
    public List shutdownNow() {
        throw new UnsupportedOperationException("Shutting down is not allowed.");
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Callable callable) {
        return this.c.submit(callable);
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection, long j, TimeUnit timeUnit) {
        return this.c.invokeAll(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection, long j, TimeUnit timeUnit) {
        return this.c.invokeAny(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable, Object obj) {
        return this.c.submit(runnable, obj);
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable) {
        return this.c.submit(runnable);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture schedule(final Callable callable, final long j, final TimeUnit timeUnit) {
        return new fi0(new fi0.c() { // from class: xh0
            @Override // fi0.c
            public final ScheduledFuture a(fi0.b bVar) {
                ei0 ei0Var = this.a;
                return ei0Var.e.schedule(new Callable() { // from class: ai0
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return this.c.c.submit(new Runnable() { // from class: di0
                            @Override // java.lang.Runnable
                            public final void run() {
                                ei0.g(callable, bVar);
                            }
                        });
                    }
                }, j, timeUnit);
            }
        });
    }
}
