package defpackage;

import io.reactivex.rxjava3.internal.observers.DeferredScalarDisposable;
import io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class rw1 extends iw1 implements k73 {
    public final Callable c;

    public rw1(Callable callable) {
        this.c = callable;
    }

    @Override // defpackage.iw1
    public void H(ex1 ex1Var) {
        DeferredScalarDisposable deferredScalarDisposable = new DeferredScalarDisposable(ex1Var);
        ex1Var.onSubscribe(deferredScalarDisposable);
        if (deferredScalarDisposable.isDisposed()) {
            return;
        }
        try {
            deferredScalarDisposable.complete(ExceptionHelper.c(this.c.call(), "Callable returned a null value."));
        } catch (Throwable th) {
            hx0.b(th);
            if (deferredScalarDisposable.isDisposed()) {
                ii2.o(th);
            } else {
                ex1Var.onError(th);
            }
        }
    }

    @Override // defpackage.k73
    public Object get() {
        return ExceptionHelper.c(this.c.call(), "The Callable returned a null value.");
    }
}
