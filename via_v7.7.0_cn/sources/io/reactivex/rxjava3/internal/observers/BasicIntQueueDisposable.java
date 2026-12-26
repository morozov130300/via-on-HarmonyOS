package io.reactivex.rxjava3.internal.observers;

import defpackage.va2;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class BasicIntQueueDisposable<T> extends AtomicInteger implements va2 {
    private static final long serialVersionUID = -1001730202384742097L;

    @Override // defpackage.jz2
    public abstract /* synthetic */ void clear();

    @Override // defpackage.wj0
    public abstract /* synthetic */ void dispose();

    @Override // defpackage.wj0
    public abstract /* synthetic */ boolean isDisposed();

    @Override // defpackage.jz2
    public abstract /* synthetic */ boolean isEmpty();

    @Override // defpackage.jz2
    public final boolean offer(T t) {
        throw new UnsupportedOperationException("Should not be called");
    }

    @Override // defpackage.jz2
    public abstract /* synthetic */ Object poll();

    @Override // defpackage.ya2
    public abstract /* synthetic */ int requestFusion(int i);

    public final boolean offer(T t, T t2) {
        throw new UnsupportedOperationException("Should not be called");
    }
}
