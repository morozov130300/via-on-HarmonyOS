package io.reactivex.rxjava3.internal.operators.observable;

import defpackage.b0;
import defpackage.ex1;
import defpackage.qk2;
import defpackage.wj0;
import defpackage.zw1;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ObservableSubscribeOn extends b0 {
    public final qk2 e;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class SubscribeOnObserver<T> extends AtomicReference<wj0> implements ex1, wj0 {
        private static final long serialVersionUID = 8094547886072529208L;
        final ex1 downstream;
        final AtomicReference<wj0> upstream = new AtomicReference<>();

        public SubscribeOnObserver(ex1 ex1Var) {
            this.downstream = ex1Var;
        }

        @Override // defpackage.wj0
        public void dispose() {
            DisposableHelper.dispose(this.upstream);
            DisposableHelper.dispose(this);
        }

        @Override // defpackage.wj0
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // defpackage.ex1
        public void onComplete() {
            this.downstream.onComplete();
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
            DisposableHelper.setOnce(this.upstream, wj0Var);
        }

        public void setDisposable(wj0 wj0Var) {
            DisposableHelper.setOnce(this, wj0Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public final class a implements Runnable {
        public final SubscribeOnObserver c;

        public a(SubscribeOnObserver subscribeOnObserver) {
            this.c = subscribeOnObserver;
        }

        @Override // java.lang.Runnable
        public void run() {
            ObservableSubscribeOn.this.c.b(this.c);
        }
    }

    public ObservableSubscribeOn(zw1 zw1Var, qk2 qk2Var) {
        super(zw1Var);
        this.e = qk2Var;
    }

    @Override // defpackage.iw1
    public void H(ex1 ex1Var) {
        SubscribeOnObserver subscribeOnObserver = new SubscribeOnObserver(ex1Var);
        ex1Var.onSubscribe(subscribeOnObserver);
        subscribeOnObserver.setDisposable(this.e.d(new a(subscribeOnObserver)));
    }
}
