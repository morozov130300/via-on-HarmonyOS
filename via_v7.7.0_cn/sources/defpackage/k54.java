package defpackage;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class k54 extends v64 {
    public static final AtomicLong l = new AtomicLong(Long.MIN_VALUE);
    public c54 c;
    public c54 d;
    public final PriorityBlockingQueue e;
    public final BlockingQueue f;
    public final Thread.UncaughtExceptionHandler g;
    public final Thread.UncaughtExceptionHandler h;
    public final Object i;
    public final Semaphore j;
    public volatile boolean k;

    public k54(p54 p54Var) {
        super(p54Var);
        this.i = new Object();
        this.j = new Semaphore(2);
        this.e = new PriorityBlockingQueue();
        this.f = new LinkedBlockingQueue();
        this.g = new z44(this, "Thread death: Uncaught exception on worker thread");
        this.h = new z44(this, "Thread death: Uncaught exception on network thread");
    }

    public static /* bridge */ /* synthetic */ boolean B(k54 k54Var) {
        boolean z = k54Var.k;
        return false;
    }

    public final void A(Runnable runnable) {
        k();
        c82.h(runnable);
        D(new a54(this, runnable, true, "Task exception on worker thread"));
    }

    public final boolean C() {
        return Thread.currentThread() == this.c;
    }

    public final void D(a54 a54Var) {
        synchronized (this.i) {
            try {
                this.e.add(a54Var);
                c54 c54Var = this.c;
                if (c54Var == null) {
                    c54 c54Var2 = new c54(this, "Measurement Worker", this.e);
                    this.c = c54Var2;
                    c54Var2.setUncaughtExceptionHandler(this.g);
                    this.c.start();
                } else {
                    c54Var.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.t64
    public final void g() {
        if (Thread.currentThread() == this.d) {
            return;
        }
        xu.a("Call expected from network thread");
    }

    @Override // defpackage.t64
    public final void h() {
        if (Thread.currentThread() == this.c) {
            return;
        }
        xu.a("Call expected from worker thread");
    }

    @Override // defpackage.v64
    public final boolean j() {
        return false;
    }

    public final Object r(AtomicReference atomicReference, long j, String str, Runnable runnable) {
        synchronized (atomicReference) {
            this.a.f().z(runnable);
            try {
                atomicReference.wait(j);
            } catch (InterruptedException unused) {
                this.a.d().w().a("Interrupted waiting for " + str);
                return null;
            }
        }
        Object obj = atomicReference.get();
        if (obj == null) {
            this.a.d().w().a("Timed out waiting for ".concat(str));
        }
        return obj;
    }

    public final Future s(Callable callable) {
        k();
        c82.h(callable);
        a54 a54Var = new a54(this, callable, false, "Task exception on worker thread");
        if (Thread.currentThread() != this.c) {
            D(a54Var);
            return a54Var;
        }
        if (!this.e.isEmpty()) {
            this.a.d().w().a("Callable skipped the worker queue.");
        }
        a54Var.run();
        return a54Var;
    }

    public final Future t(Callable callable) {
        k();
        c82.h(callable);
        a54 a54Var = new a54(this, callable, true, "Task exception on worker thread");
        if (Thread.currentThread() == this.c) {
            a54Var.run();
            return a54Var;
        }
        D(a54Var);
        return a54Var;
    }

    public final void y(Runnable runnable) {
        k();
        c82.h(runnable);
        a54 a54Var = new a54(this, runnable, false, "Task exception on network thread");
        synchronized (this.i) {
            try {
                this.f.add(a54Var);
                c54 c54Var = this.d;
                if (c54Var == null) {
                    c54 c54Var2 = new c54(this, "Measurement Network", this.f);
                    this.d = c54Var2;
                    c54Var2.setUncaughtExceptionHandler(this.h);
                    this.d.start();
                } else {
                    c54Var.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void z(Runnable runnable) {
        k();
        c82.h(runnable);
        D(new a54(this, runnable, false, "Task exception on worker thread"));
    }
}
