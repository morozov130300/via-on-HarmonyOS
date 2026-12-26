package io.reactivex.rxjava3.internal.operators.observable;

import defpackage.b0;
import defpackage.ex1;
import defpackage.iw1;
import defpackage.wj0;
import defpackage.xr1;
import defpackage.zr1;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ObservableConcatWithMaybe extends b0 {
    public final zr1 e;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class ConcatWithObserver<T> extends AtomicReference<wj0> implements ex1, xr1, wj0 {
        private static final long serialVersionUID = -1953724749712440952L;
        final ex1 downstream;
        boolean inMaybe;
        zr1 other;

        public ConcatWithObserver(ex1 ex1Var, zr1 zr1Var) {
            this.downstream = ex1Var;
            this.other = zr1Var;
        }

        @Override // defpackage.wj0
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // defpackage.wj0
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // defpackage.ex1
        public void onComplete() {
            if (this.inMaybe) {
                this.downstream.onComplete();
                return;
            }
            this.inMaybe = true;
            DisposableHelper.replace(this, null);
            zr1 zr1Var = this.other;
            this.other = null;
            zr1Var.c(this);
        }

        @Override // defpackage.ex1
        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        @Override // defpackage.ex1
        public void onNext(T t) {
            this.downstream.onNext(t);
        }

        @Override // defpackage.ex1
        public void onSubscribe(wj0 wj0Var) {
            if (!DisposableHelper.setOnce(this, wj0Var) || this.inMaybe) {
                return;
            }
            this.downstream.onSubscribe(this);
        }

        @Override // defpackage.xr1
        public void onSuccess(T t) {
            this.downstream.onNext(t);
            this.downstream.onComplete();
        }
    }

    public ObservableConcatWithMaybe(iw1 iw1Var, zr1 zr1Var) {
        super(iw1Var);
        this.e = zr1Var;
    }

    @Override // defpackage.iw1
    public void H(ex1 ex1Var) {
        this.c.b(new ConcatWithObserver(ex1Var, this.e));
    }
}
