package autodispose2;

import defpackage.ex1;
import defpackage.p00;
import defpackage.wj0;
import defpackage.xj0;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
final class AutoDisposingObserverImpl<T> extends AtomicInteger implements ex1, wj0 {
    private final ex1 delegate;
    private final p00 scope;
    final AtomicReference<wj0> mainDisposable = new AtomicReference<>();
    final AtomicReference<wj0> scopeDisposable = new AtomicReference<>();
    private final AtomicThrowable error = new AtomicThrowable();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends xj0 {
        public a() {
        }

        @Override // defpackage.n00
        public void onComplete() {
            AutoDisposingObserverImpl.this.scopeDisposable.lazySet(AutoDisposableHelper.DISPOSED);
            AutoDisposableHelper.dispose(AutoDisposingObserverImpl.this.mainDisposable);
        }

        @Override // defpackage.n00
        public void onError(Throwable th) {
            AutoDisposingObserverImpl.this.scopeDisposable.lazySet(AutoDisposableHelper.DISPOSED);
            AutoDisposingObserverImpl.this.onError(th);
        }
    }

    public AutoDisposingObserverImpl(p00 p00Var, ex1 ex1Var) {
        this.scope = p00Var;
        this.delegate = ex1Var;
    }

    public ex1 delegateObserver() {
        return this.delegate;
    }

    @Override // defpackage.wj0
    public void dispose() {
        AutoDisposableHelper.dispose(this.scopeDisposable);
        AutoDisposableHelper.dispose(this.mainDisposable);
    }

    @Override // defpackage.wj0
    public boolean isDisposed() {
        return this.mainDisposable.get() == AutoDisposableHelper.DISPOSED;
    }

    @Override // defpackage.ex1
    public void onComplete() {
        if (isDisposed()) {
            return;
        }
        this.mainDisposable.lazySet(AutoDisposableHelper.DISPOSED);
        AutoDisposableHelper.dispose(this.scopeDisposable);
        f.a(this.delegate, this, this.error);
    }

    @Override // defpackage.ex1
    public void onError(Throwable th) {
        if (isDisposed()) {
            return;
        }
        this.mainDisposable.lazySet(AutoDisposableHelper.DISPOSED);
        AutoDisposableHelper.dispose(this.scopeDisposable);
        f.b(this.delegate, th, this, this.error);
    }

    @Override // defpackage.ex1
    public void onNext(T t) {
        if (isDisposed() || !f.c(this.delegate, t, this, this.error)) {
            return;
        }
        this.mainDisposable.lazySet(AutoDisposableHelper.DISPOSED);
        AutoDisposableHelper.dispose(this.scopeDisposable);
    }

    @Override // defpackage.ex1
    public void onSubscribe(wj0 wj0Var) {
        a aVar = new a();
        if (autodispose2.a.c(this.scopeDisposable, aVar, AutoDisposingObserverImpl.class)) {
            this.delegate.onSubscribe(this);
            this.scope.a(aVar);
            autodispose2.a.c(this.mainDisposable, wj0Var, AutoDisposingObserverImpl.class);
        }
    }
}
