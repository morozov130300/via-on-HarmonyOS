package defpackage;

import io.reactivex.rxjava3.disposables.a;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ur1 extends pr1 implements k73 {
    public final Callable c;

    public ur1(Callable callable) {
        this.c = callable;
    }

    @Override // defpackage.k73
    public Object get() {
        return this.c.call();
    }

    @Override // defpackage.pr1
    public void n(xr1 xr1Var) {
        wj0 wj0VarB = a.b();
        xr1Var.onSubscribe(wj0VarB);
        if (wj0VarB.isDisposed()) {
            return;
        }
        try {
            Object objCall = this.c.call();
            if (wj0VarB.isDisposed()) {
                return;
            }
            if (objCall == null) {
                xr1Var.onComplete();
            } else {
                xr1Var.onSuccess(objCall);
            }
        } catch (Throwable th) {
            hx0.b(th);
            if (wj0VarB.isDisposed()) {
                ii2.o(th);
            } else {
                xr1Var.onError(th);
            }
        }
    }
}
