package defpackage;

import android.os.Looper;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ol3 {
    public static final ExecutorService a = nx0.c("awaitEvenIfOnMainThread task continuation executor");

    public static /* synthetic */ Object a(yb3 yb3Var, xb3 xb3Var) {
        if (xb3Var.k()) {
            yb3Var.c(xb3Var.h());
            return null;
        }
        if (xb3Var.g() == null) {
            return null;
        }
        yb3Var.b(xb3Var.g());
        return null;
    }

    public static /* synthetic */ Object b(CountDownLatch countDownLatch, xb3 xb3Var) {
        countDownLatch.countDown();
        return null;
    }

    public static /* synthetic */ Void c(yb3 yb3Var, xb3 xb3Var) {
        if (xb3Var.k()) {
            yb3Var.e(xb3Var.h());
            return null;
        }
        if (xb3Var.g() == null) {
            return null;
        }
        yb3Var.d(xb3Var.g());
        return null;
    }

    public static /* synthetic */ Void d(yb3 yb3Var, xb3 xb3Var) {
        if (xb3Var.k()) {
            yb3Var.e(xb3Var.h());
            return null;
        }
        if (xb3Var.g() == null) {
            return null;
        }
        yb3Var.d(xb3Var.g());
        return null;
    }

    public static /* synthetic */ void e(Callable callable, Executor executor, final yb3 yb3Var) {
        try {
            ((xb3) callable.call()).e(executor, new u20() { // from class: nl3
                @Override // defpackage.u20
                public final Object a(xb3 xb3Var) {
                    return ol3.a(yb3Var, xb3Var);
                }
            });
        } catch (Exception e) {
            yb3Var.b(e);
        }
    }

    public static Object f(xb3 xb3Var) throws InterruptedException, TimeoutException {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        xb3Var.e(a, new u20() { // from class: jl3
            @Override // defpackage.u20
            public final Object a(xb3 xb3Var2) {
                return ol3.b(countDownLatch, xb3Var2);
            }
        });
        Looper mainLooper = Looper.getMainLooper();
        Looper looperMyLooper = Looper.myLooper();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (mainLooper == looperMyLooper) {
            countDownLatch.await(3L, timeUnit);
        } else {
            countDownLatch.await(4L, timeUnit);
        }
        if (xb3Var.k()) {
            return xb3Var.h();
        }
        if (xb3Var.i()) {
            throw new CancellationException("Task is already canceled");
        }
        if (xb3Var.j()) {
            throw new IllegalStateException(xb3Var.g());
        }
        throw new TimeoutException();
    }

    public static boolean g(CountDownLatch countDownLatch, long j, TimeUnit timeUnit) {
        boolean zAwait;
        boolean z = false;
        try {
            long nanos = timeUnit.toNanos(j);
            long jNanoTime = System.nanoTime() + nanos;
            while (true) {
                try {
                    zAwait = countDownLatch.await(nanos, TimeUnit.NANOSECONDS);
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                    nanos = jNanoTime - System.nanoTime();
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
            return zAwait;
        } catch (Throwable th) {
            if (z) {
                Thread.currentThread().interrupt();
            }
            throw th;
        }
    }

    public static xb3 h(final Executor executor, final Callable callable) {
        final yb3 yb3Var = new yb3();
        executor.execute(new Runnable() { // from class: kl3
            @Override // java.lang.Runnable
            public final void run() {
                ol3.e(callable, executor, yb3Var);
            }
        });
        return yb3Var.a();
    }

    public static xb3 i(xb3 xb3Var, xb3 xb3Var2) {
        final yb3 yb3Var = new yb3();
        u20 u20Var = new u20() { // from class: ml3
            @Override // defpackage.u20
            public final Object a(xb3 xb3Var3) {
                return ol3.d(yb3Var, xb3Var3);
            }
        };
        xb3Var.d(u20Var);
        xb3Var2.d(u20Var);
        return yb3Var.a();
    }

    public static xb3 j(Executor executor, xb3 xb3Var, xb3 xb3Var2) {
        final yb3 yb3Var = new yb3();
        u20 u20Var = new u20() { // from class: ll3
            @Override // defpackage.u20
            public final Object a(xb3 xb3Var3) {
                return ol3.c(yb3Var, xb3Var3);
            }
        };
        xb3Var.e(executor, u20Var);
        xb3Var2.e(executor, u20Var);
        return yb3Var.a();
    }
}
