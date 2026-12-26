package io.reactivex.rxjava3.internal.disposables;

import defpackage.wj0;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class SequentialDisposable extends AtomicReference<wj0> implements wj0 {
    private static final long serialVersionUID = -754898800686245608L;

    public SequentialDisposable(wj0 wj0Var) {
        lazySet(wj0Var);
    }

    @Override // defpackage.wj0
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // defpackage.wj0
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    public boolean replace(wj0 wj0Var) {
        return DisposableHelper.replace(this, wj0Var);
    }

    public boolean update(wj0 wj0Var) {
        return DisposableHelper.set(this, wj0Var);
    }

    public SequentialDisposable() {
    }
}
