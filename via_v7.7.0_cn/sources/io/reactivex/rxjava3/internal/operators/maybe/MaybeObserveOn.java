package io.reactivex.rxjava3.internal.operators.maybe;

import defpackage.qk2;
import defpackage.wj0;
import defpackage.x;
import defpackage.xr1;
import defpackage.zr1;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class MaybeObserveOn extends x {
    public final qk2 e;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class ObserveOnMaybeObserver<T> extends AtomicReference<wj0> implements xr1, wj0, Runnable {
        private static final long serialVersionUID = 8571289934935992137L;
        final xr1 downstream;
        Throwable error;
        final qk2 scheduler;
        T value;

        public ObserveOnMaybeObserver(xr1 xr1Var, qk2 qk2Var) {
            this.downstream = xr1Var;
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

        @Override // defpackage.xr1
        public void onComplete() {
            DisposableHelper.replace(this, this.scheduler.d(this));
        }

        @Override // defpackage.xr1
        public void onError(Throwable th) {
            this.error = th;
            DisposableHelper.replace(this, this.scheduler.d(this));
        }

        @Override // defpackage.xr1
        public void onSubscribe(wj0 wj0Var) {
            if (DisposableHelper.setOnce(this, wj0Var)) {
                this.downstream.onSubscribe(this);
            }
        }

        @Override // defpackage.xr1
        public void onSuccess(T t) {
            this.value = t;
            DisposableHelper.replace(this, this.scheduler.d(this));
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th = this.error;
            if (th != null) {
                this.error = null;
                this.downstream.onError(th);
                return;
            }
            T t = this.value;
            if (t == null) {
                this.downstream.onComplete();
            } else {
                this.value = null;
                this.downstream.onSuccess(t);
            }
        }
    }

    public MaybeObserveOn(zr1 zr1Var, qk2 qk2Var) {
        super(zr1Var);
        this.e = qk2Var;
    }

    @Override // defpackage.pr1
    public void n(xr1 xr1Var) {
        this.c.c(new ObserveOnMaybeObserver(xr1Var, this.e));
    }
}
