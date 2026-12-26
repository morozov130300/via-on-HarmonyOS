package io.reactivex.rxjava3.internal.operators.single;

import defpackage.b03;
import defpackage.nz2;
import defpackage.qk2;
import defpackage.wj0;
import defpackage.yz2;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class SingleObserveOn extends nz2 {
    public final b03 a;
    public final qk2 b;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class ObserveOnSingleObserver<T> extends AtomicReference<wj0> implements yz2, wj0, Runnable {
        private static final long serialVersionUID = 3528003840217436037L;
        final yz2 downstream;
        Throwable error;
        final qk2 scheduler;
        T value;

        public ObserveOnSingleObserver(yz2 yz2Var, qk2 qk2Var) {
            this.downstream = yz2Var;
            this.scheduler = qk2Var;
        }

        @Override // defpackage.wj0
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // defpackage.wj0
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // defpackage.yz2
        public void onError(Throwable th) {
            this.error = th;
            DisposableHelper.replace(this, this.scheduler.d(this));
        }

        @Override // defpackage.yz2
        public void onSubscribe(wj0 wj0Var) {
            if (DisposableHelper.setOnce(this, wj0Var)) {
                this.downstream.onSubscribe(this);
            }
        }

        @Override // defpackage.yz2
        public void onSuccess(T t) {
            this.value = t;
            DisposableHelper.replace(this, this.scheduler.d(this));
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th = this.error;
            yz2 yz2Var = this.downstream;
            if (th != null) {
                yz2Var.onError(th);
            } else {
                yz2Var.onSuccess(this.value);
            }
        }
    }

    public SingleObserveOn(b03 b03Var, qk2 qk2Var) {
        this.a = b03Var;
        this.b = qk2Var;
    }

    @Override // defpackage.nz2
    public void q(yz2 yz2Var) {
        this.a.c(new ObserveOnSingleObserver(yz2Var, this.b));
    }
}
