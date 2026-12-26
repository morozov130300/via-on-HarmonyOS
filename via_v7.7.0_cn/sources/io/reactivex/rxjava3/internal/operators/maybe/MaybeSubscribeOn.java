package io.reactivex.rxjava3.internal.operators.maybe;

import defpackage.qk2;
import defpackage.wj0;
import defpackage.x;
import defpackage.xr1;
import defpackage.zr1;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class MaybeSubscribeOn extends x {
    public final qk2 e;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class SubscribeOnMaybeObserver<T> extends AtomicReference<wj0> implements xr1, wj0 {
        private static final long serialVersionUID = 8571289934935992137L;
        final xr1 downstream;
        final SequentialDisposable task = new SequentialDisposable();

        public SubscribeOnMaybeObserver(xr1 xr1Var) {
            this.downstream = xr1Var;
        }

        @Override // defpackage.wj0
        public void dispose() {
            DisposableHelper.dispose(this);
            this.task.dispose();
        }

        @Override // defpackage.wj0
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // defpackage.xr1
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // defpackage.xr1
        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        @Override // defpackage.xr1
        public void onSubscribe(wj0 wj0Var) {
            DisposableHelper.setOnce(this, wj0Var);
        }

        @Override // defpackage.xr1
        public void onSuccess(T t) {
            this.downstream.onSuccess(t);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a implements Runnable {
        public final xr1 c;
        public final zr1 e;

        public a(xr1 xr1Var, zr1 zr1Var) {
            this.c = xr1Var;
            this.e = zr1Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.e.c(this.c);
        }
    }

    public MaybeSubscribeOn(zr1 zr1Var, qk2 qk2Var) {
        super(zr1Var);
        this.e = qk2Var;
    }

    @Override // defpackage.pr1
    public void n(xr1 xr1Var) {
        SubscribeOnMaybeObserver subscribeOnMaybeObserver = new SubscribeOnMaybeObserver(xr1Var);
        xr1Var.onSubscribe(subscribeOnMaybeObserver);
        subscribeOnMaybeObserver.task.replace(this.e.d(new a(subscribeOnMaybeObserver, this.c)));
    }
}
