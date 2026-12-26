package io.reactivex.rxjava3.internal.disposables;

import defpackage.hx0;
import defpackage.ii2;
import defpackage.tw;
import defpackage.wj0;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class CancellableDisposable extends AtomicReference<tw> implements wj0 {
    private static final long serialVersionUID = 5718521705281392066L;

    public CancellableDisposable(tw twVar) {
        super(twVar);
    }

    @Override // defpackage.wj0
    public void dispose() {
        tw andSet;
        if (get() == null || (andSet = getAndSet(null)) == null) {
            return;
        }
        try {
            andSet.cancel();
        } catch (Throwable th) {
            hx0.b(th);
            ii2.o(th);
        }
    }

    @Override // defpackage.wj0
    public boolean isDisposed() {
        return get() == null;
    }
}
