package defpackage;

import io.reactivex.rxjava3.disposables.a;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class uz2 extends nz2 {
    public final Callable a;

    public uz2(Callable callable) {
        this.a = callable;
    }

    @Override // defpackage.nz2
    public void q(yz2 yz2Var) {
        wj0 wj0VarB = a.b();
        yz2Var.onSubscribe(wj0VarB);
        if (wj0VarB.isDisposed()) {
            return;
        }
        try {
            Object objCall = this.a.call();
            Objects.requireNonNull(objCall, "The callable returned a null value");
            if (wj0VarB.isDisposed()) {
                return;
            }
            yz2Var.onSuccess(objCall);
        } catch (Throwable th) {
            hx0.b(th);
            if (wj0VarB.isDisposed()) {
                ii2.o(th);
            } else {
                yz2Var.onError(th);
            }
        }
    }
}
