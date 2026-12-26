package io.reactivex.rxjava3.internal.operators.completable;

import defpackage.g00;
import defpackage.n00;
import defpackage.p00;
import defpackage.qk2;
import defpackage.wj0;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class CompletableSubscribeOn extends g00 {
    public final p00 a;
    public final qk2 b;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class SubscribeOnObserver extends AtomicReference<wj0> implements n00, wj0, Runnable {
        private static final long serialVersionUID = 7000911171163930287L;
        final n00 downstream;
        final p00 source;
        final SequentialDisposable task = new SequentialDisposable();

        public SubscribeOnObserver(n00 n00Var, p00 p00Var) {
            this.downstream = n00Var;
            this.source = p00Var;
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

        @Override // defpackage.n00
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // defpackage.n00
        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        @Override // defpackage.n00
        public void onSubscribe(wj0 wj0Var) {
            DisposableHelper.setOnce(this, wj0Var);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.source.a(this);
        }
    }

    public CompletableSubscribeOn(p00 p00Var, qk2 qk2Var) {
        this.a = p00Var;
        this.b = qk2Var;
    }

    @Override // defpackage.g00
    public void i(n00 n00Var) {
        SubscribeOnObserver subscribeOnObserver = new SubscribeOnObserver(n00Var, this.a);
        n00Var.onSubscribe(subscribeOnObserver);
        subscribeOnObserver.task.replace(this.b.d(subscribeOnObserver));
    }
}
