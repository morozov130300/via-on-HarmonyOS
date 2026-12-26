package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class mh1 implements Callable, wj0 {
    public static final FutureTask p = new FutureTask(y71.b, null);
    public final Runnable c;
    public final ExecutorService n;
    public Thread o;
    public final AtomicReference m = new AtomicReference();
    public final AtomicReference e = new AtomicReference();

    public mh1(Runnable runnable, ExecutorService executorService) {
        this.c = runnable;
        this.n = executorService;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Void call() {
        this.o = Thread.currentThread();
        try {
            this.c.run();
            this.o = null;
            d(this.n.submit(this));
            return null;
        } catch (Throwable th) {
            this.o = null;
            ii2.o(th);
            throw th;
        }
    }

    public void c(Future future) {
        Future future2;
        do {
            future2 = (Future) this.m.get();
            if (future2 == p) {
                future.cancel(this.o != Thread.currentThread());
                return;
            }
        } while (!v7.a(this.m, future2, future));
    }

    public void d(Future future) {
        Future future2;
        do {
            future2 = (Future) this.e.get();
            if (future2 == p) {
                future.cancel(this.o != Thread.currentThread());
                return;
            }
        } while (!v7.a(this.e, future2, future));
    }

    @Override // defpackage.wj0
    public void dispose() {
        AtomicReference atomicReference = this.m;
        FutureTask futureTask = p;
        Future future = (Future) atomicReference.getAndSet(futureTask);
        if (future != null && future != futureTask) {
            future.cancel(this.o != Thread.currentThread());
        }
        Future future2 = (Future) this.e.getAndSet(futureTask);
        if (future2 == null || future2 == futureTask) {
            return;
        }
        future2.cancel(this.o != Thread.currentThread());
    }

    @Override // defpackage.wj0
    public boolean isDisposed() {
        return this.m.get() == p;
    }
}
