package io.reactivex.rxjava3.internal.observers;

import defpackage.ex1;
import defpackage.h1;
import defpackage.hx0;
import defpackage.ii2;
import defpackage.l20;
import defpackage.wj0;
import defpackage.y71;
import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class LambdaObserver<T> extends AtomicReference<wj0> implements ex1, wj0 {
    private static final long serialVersionUID = -7251123623727029452L;
    final h1 onComplete;
    final l20 onError;
    final l20 onNext;
    final l20 onSubscribe;

    public LambdaObserver(l20 l20Var, l20 l20Var2, h1 h1Var, l20 l20Var3) {
        this.onNext = l20Var;
        this.onError = l20Var2;
        this.onComplete = h1Var;
        this.onSubscribe = l20Var3;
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

    @Override // defpackage.ex1
    public void onComplete() {
        if (isDisposed()) {
            return;
        }
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.onComplete.run();
        } catch (Throwable th) {
            hx0.b(th);
            ii2.o(th);
        }
    }

    @Override // defpackage.ex1
    public void onError(Throwable th) {
        if (isDisposed()) {
            ii2.o(th);
            return;
        }
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.onError.accept(th);
        } catch (Throwable th2) {
            hx0.b(th2);
            ii2.o(new CompositeException(th, th2));
        }
    }

    @Override // defpackage.ex1
    public void onNext(T t) {
        if (isDisposed()) {
            return;
        }
        try {
            this.onNext.accept(t);
        } catch (Throwable th) {
            hx0.b(th);
            get().dispose();
            onError(th);
        }
    }

    @Override // defpackage.ex1
    public void onSubscribe(wj0 wj0Var) {
        if (DisposableHelper.setOnce(this, wj0Var)) {
            try {
                this.onSubscribe.accept(this);
            } catch (Throwable th) {
                hx0.b(th);
                wj0Var.dispose();
                onError(th);
            }
        }
    }
}
