package io.reactivex.rxjava3.internal.observers;

import defpackage.ex1;
import defpackage.ii2;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class DeferredScalarDisposable<T> extends BasicIntQueueDisposable<T> {
    static final int DISPOSED = 4;
    static final int FUSED_CONSUMED = 32;
    static final int FUSED_EMPTY = 8;
    static final int FUSED_READY = 16;
    static final int TERMINATED = 2;
    private static final long serialVersionUID = -5502432239815349361L;
    protected final ex1 downstream;
    protected T value;

    public DeferredScalarDisposable(ex1 ex1Var) {
        this.downstream = ex1Var;
    }

    @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, defpackage.jz2
    public final void clear() {
        lazySet(FUSED_CONSUMED);
        this.value = null;
    }

    public final void complete(T t) {
        int i = get();
        if ((i & 54) != 0) {
            return;
        }
        ex1 ex1Var = this.downstream;
        if (i == FUSED_EMPTY) {
            this.value = t;
            lazySet(FUSED_READY);
            ex1Var.onNext(null);
        } else {
            lazySet(2);
            ex1Var.onNext(t);
        }
        if (get() != 4) {
            ex1Var.onComplete();
        }
    }

    @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, defpackage.wj0
    public void dispose() {
        set(4);
        this.value = null;
    }

    public final void error(Throwable th) {
        if ((get() & 54) != 0) {
            ii2.o(th);
        } else {
            lazySet(2);
            this.downstream.onError(th);
        }
    }

    @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, defpackage.wj0
    public final boolean isDisposed() {
        return get() == 4;
    }

    @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, defpackage.jz2
    public final boolean isEmpty() {
        return get() != FUSED_READY;
    }

    @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, defpackage.jz2
    public final T poll() {
        if (get() != FUSED_READY) {
            return null;
        }
        T t = this.value;
        this.value = null;
        lazySet(FUSED_CONSUMED);
        return t;
    }

    @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, defpackage.ya2
    public final int requestFusion(int i) {
        if ((i & 2) == 0) {
            return 0;
        }
        lazySet(FUSED_EMPTY);
        return 2;
    }

    public final boolean tryDispose() {
        return getAndSet(4) != 4;
    }

    public final void complete() {
        if ((get() & 54) != 0) {
            return;
        }
        lazySet(2);
        this.downstream.onComplete();
    }
}
