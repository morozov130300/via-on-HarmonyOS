package io.reactivex.rxjava3.internal.observers;

import defpackage.h1;
import defpackage.hx0;
import defpackage.ii2;
import defpackage.l20;
import defpackage.n00;
import defpackage.wj0;
import io.reactivex.rxjava3.exceptions.OnErrorNotImplementedException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class CallbackCompletableObserver extends AtomicReference<wj0> implements n00, wj0, l20 {
    private static final long serialVersionUID = -4361286194466301354L;
    final h1 onComplete;
    final l20 onError;

    public CallbackCompletableObserver(h1 h1Var) {
        this.onError = this;
        this.onComplete = h1Var;
    }

    @Override // defpackage.l20
    public void accept(Throwable th) {
        ii2.o(new OnErrorNotImplementedException(th));
    }

    @Override // defpackage.wj0
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean hasCustomOnError() {
        return this.onError != this;
    }

    @Override // defpackage.wj0
    public boolean isDisposed() {
        return get() == DisposableHelper.DISPOSED;
    }

    @Override // defpackage.n00
    public void onComplete() {
        try {
            this.onComplete.run();
        } catch (Throwable th) {
            hx0.b(th);
            ii2.o(th);
        }
        lazySet(DisposableHelper.DISPOSED);
    }

    @Override // defpackage.n00
    public void onError(Throwable th) {
        try {
            this.onError.accept(th);
        } catch (Throwable th2) {
            hx0.b(th2);
            ii2.o(th2);
        }
        lazySet(DisposableHelper.DISPOSED);
    }

    @Override // defpackage.n00
    public void onSubscribe(wj0 wj0Var) {
        DisposableHelper.setOnce(this, wj0Var);
    }

    public CallbackCompletableObserver(l20 l20Var, h1 h1Var) {
        this.onError = l20Var;
        this.onComplete = h1Var;
    }
}
