package defpackage;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class qv2 implements wj0 {
    public final AtomicReference c = new AtomicReference();

    public boolean a(wj0 wj0Var) {
        return DisposableHelper.set(this.c, wj0Var);
    }

    @Override // defpackage.wj0
    public void dispose() {
        DisposableHelper.dispose(this.c);
    }

    @Override // defpackage.wj0
    public boolean isDisposed() {
        return DisposableHelper.isDisposed((wj0) this.c.get());
    }
}
