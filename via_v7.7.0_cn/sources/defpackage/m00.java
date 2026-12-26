package defpackage;

import io.reactivex.rxjava3.disposables.a;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class m00 extends g00 {
    public final h1 a;

    public m00(h1 h1Var) {
        this.a = h1Var;
    }

    @Override // defpackage.g00
    public void i(n00 n00Var) {
        wj0 wj0VarB = a.b();
        n00Var.onSubscribe(wj0VarB);
        if (wj0VarB.isDisposed()) {
            return;
        }
        try {
            this.a.run();
            if (wj0VarB.isDisposed()) {
                return;
            }
            n00Var.onComplete();
        } catch (Throwable th) {
            hx0.b(th);
            if (wj0VarB.isDisposed()) {
                ii2.o(th);
            } else {
                n00Var.onError(th);
            }
        }
    }
}
