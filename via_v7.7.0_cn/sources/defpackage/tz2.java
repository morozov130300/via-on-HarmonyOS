package defpackage;

import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import io.reactivex.rxjava3.internal.util.ExceptionHelper;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class tz2 extends nz2 {
    public final k73 a;

    public tz2(k73 k73Var) {
        this.a = k73Var;
    }

    @Override // defpackage.nz2
    public void q(yz2 yz2Var) {
        try {
            th = (Throwable) ExceptionHelper.c(this.a.get(), "Supplier returned a null Throwable.");
        } catch (Throwable th) {
            th = th;
            hx0.b(th);
        }
        EmptyDisposable.error(th, yz2Var);
    }
}
