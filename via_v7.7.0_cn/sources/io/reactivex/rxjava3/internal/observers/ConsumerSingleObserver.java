package io.reactivex.rxjava3.internal.observers;

import defpackage.hx0;
import defpackage.ii2;
import defpackage.l20;
import defpackage.wj0;
import defpackage.y71;
import defpackage.yz2;
import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ConsumerSingleObserver<T> extends AtomicReference<wj0> implements yz2, wj0 {
    private static final long serialVersionUID = -7012088219455310787L;
    final l20 onError;
    final l20 onSuccess;

    public ConsumerSingleObserver(l20 l20Var, l20 l20Var2) {
        this.onSuccess = l20Var;
        this.onError = l20Var2;
    }

    @Override // defpackage.wj0
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean hasCustomOnError() {
        return this.onError != y71.f;
    }

    @Override // defpackage.wj0
    public boolean isDisposed() {
        return get() == DisposableHelper.DISPOSED;
    }

    @Override // defpackage.yz2
    public void onError(Throwable th) {
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.onError.accept(th);
        } catch (Throwable th2) {
            hx0.b(th2);
            ii2.o(new CompositeException(th, th2));
        }
    }

    @Override // defpackage.yz2
    public void onSubscribe(wj0 wj0Var) {
        DisposableHelper.setOnce(this, wj0Var);
    }

    @Override // defpackage.yz2
    public void onSuccess(T t) {
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.onSuccess.accept(t);
        } catch (Throwable th) {
            hx0.b(th);
            ii2.o(th);
        }
    }
}
