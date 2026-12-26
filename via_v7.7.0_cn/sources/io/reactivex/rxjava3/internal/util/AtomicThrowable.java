package io.reactivex.rxjava3.internal.util;

import defpackage.ex1;
import defpackage.f73;
import defpackage.ii2;
import defpackage.lv0;
import defpackage.n00;
import defpackage.xr1;
import defpackage.yz2;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class AtomicThrowable extends AtomicReference<Throwable> {
    private static final long serialVersionUID = 3949248817947090603L;

    public boolean isTerminated() {
        return get() == ExceptionHelper.a;
    }

    public Throwable terminate() {
        return ExceptionHelper.e(this);
    }

    public boolean tryAddThrowable(Throwable th) {
        return ExceptionHelper.a(this, th);
    }

    public boolean tryAddThrowableOrReport(Throwable th) {
        if (tryAddThrowable(th)) {
            return true;
        }
        ii2.o(th);
        return false;
    }

    public void tryTerminateAndReport() {
        Throwable thTerminate = terminate();
        if (thTerminate == null || thTerminate == ExceptionHelper.a) {
            return;
        }
        ii2.o(thTerminate);
    }

    public void tryTerminateConsumer(f73 f73Var) {
        Throwable thTerminate = terminate();
        if (thTerminate == null) {
            f73Var.onComplete();
        } else if (thTerminate != ExceptionHelper.a) {
            f73Var.onError(thTerminate);
        }
    }

    public void tryTerminateConsumer(ex1 ex1Var) {
        Throwable thTerminate = terminate();
        if (thTerminate == null) {
            ex1Var.onComplete();
        } else if (thTerminate != ExceptionHelper.a) {
            ex1Var.onError(thTerminate);
        }
    }

    public void tryTerminateConsumer(xr1 xr1Var) {
        Throwable thTerminate = terminate();
        if (thTerminate == null) {
            xr1Var.onComplete();
        } else if (thTerminate != ExceptionHelper.a) {
            xr1Var.onError(thTerminate);
        }
    }

    public void tryTerminateConsumer(yz2 yz2Var) {
        Throwable thTerminate = terminate();
        if (thTerminate == null || thTerminate == ExceptionHelper.a) {
            return;
        }
        yz2Var.onError(thTerminate);
    }

    public void tryTerminateConsumer(n00 n00Var) {
        Throwable thTerminate = terminate();
        if (thTerminate == null) {
            n00Var.onComplete();
        } else if (thTerminate != ExceptionHelper.a) {
            n00Var.onError(thTerminate);
        }
    }

    public void tryTerminateConsumer(lv0 lv0Var) {
        Throwable thTerminate = terminate();
        if (thTerminate == null) {
            lv0Var.onComplete();
        } else if (thTerminate != ExceptionHelper.a) {
            lv0Var.onError(thTerminate);
        }
    }
}
