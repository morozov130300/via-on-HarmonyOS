package io.reactivex.rxjava3.internal.operators.single;

import defpackage.b03;
import defpackage.nz2;
import defpackage.qk2;
import defpackage.wj0;
import defpackage.yz2;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class SingleSubscribeOn extends nz2 {
    public final b03 a;
    public final qk2 b;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class SubscribeOnObserver<T> extends AtomicReference<wj0> implements yz2, wj0, Runnable {
        private static final long serialVersionUID = 7000911171163930287L;
        final yz2 downstream;
        final b03 source;
        final SequentialDisposable task = new SequentialDisposable();

        public SubscribeOnObserver(yz2 yz2Var, b03 b03Var) {
            this.downstream = yz2Var;
            this.source = b03Var;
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

        @Override // defpackage.yz2
        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        @Override // defpackage.yz2
        public void onSubscribe(wj0 wj0Var) {
            DisposableHelper.setOnce(this, wj0Var);
        }

        @Override // defpackage.yz2
        public void onSuccess(T t) {
            this.downstream.onSuccess(t);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.source.c(this);
        }
    }

    public SingleSubscribeOn(b03 b03Var, qk2 qk2Var) {
        this.a = b03Var;
        this.b = qk2Var;
    }

    @Override // defpackage.nz2
    public void q(yz2 yz2Var) {
        SubscribeOnObserver subscribeOnObserver = new SubscribeOnObserver(yz2Var, this.a);
        yz2Var.onSubscribe(subscribeOnObserver);
        subscribeOnObserver.task.replace(this.b.d(subscribeOnObserver));
    }
}
