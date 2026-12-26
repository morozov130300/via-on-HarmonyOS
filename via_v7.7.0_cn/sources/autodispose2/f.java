package autodispose2;

import defpackage.ex1;
import defpackage.ii2;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public static void a(ex1 ex1Var, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicInteger.getAndIncrement() == 0) {
            Throwable thTerminate = atomicThrowable.terminate();
            if (thTerminate != null) {
                ex1Var.onError(thTerminate);
            } else {
                ex1Var.onComplete();
            }
        }
    }

    public static void b(ex1 ex1Var, Throwable th, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (!atomicThrowable.addThrowable(th)) {
            ii2.o(th);
        } else if (atomicInteger.getAndIncrement() == 0) {
            ex1Var.onError(atomicThrowable.terminate());
        }
    }

    public static boolean c(ex1 ex1Var, Object obj, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicInteger.get() == 0 && atomicInteger.compareAndSet(0, 1)) {
            ex1Var.onNext(obj);
            if (atomicInteger.decrementAndGet() != 0) {
                Throwable thTerminate = atomicThrowable.terminate();
                if (thTerminate != null) {
                    ex1Var.onError(thTerminate);
                } else {
                    ex1Var.onComplete();
                }
                return true;
            }
        }
        return false;
    }
}
