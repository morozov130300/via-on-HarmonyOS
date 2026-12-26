package defpackage;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class xj0 implements n00, wj0 {
    public final AtomicReference c = new AtomicReference();

    @Override // defpackage.wj0
    public final void dispose() {
        DisposableHelper.dispose(this.c);
    }

    @Override // defpackage.wj0
    public final boolean isDisposed() {
        return this.c.get() == DisposableHelper.DISPOSED;
    }

    @Override // defpackage.n00
    public final void onSubscribe(wj0 wj0Var) {
        if (ew0.c(this.c, wj0Var, getClass())) {
            a();
        }
    }

    public void a() {
    }
}
