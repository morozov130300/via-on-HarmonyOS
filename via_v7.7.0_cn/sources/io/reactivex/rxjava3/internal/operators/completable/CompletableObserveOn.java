package io.reactivex.rxjava3.internal.operators.completable;

import defpackage.g00;
import defpackage.n00;
import defpackage.p00;
import defpackage.qk2;
import defpackage.wj0;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class CompletableObserveOn extends g00 {
    public final p00 a;
    public final qk2 b;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class ObserveOnCompletableObserver extends AtomicReference<wj0> implements n00, wj0, Runnable {
        private static final long serialVersionUID = 8571289934935992137L;
        final n00 downstream;
        Throwable error;
        final qk2 scheduler;

        public ObserveOnCompletableObserver(n00 n00Var, qk2 qk2Var) {
            this.downstream = n00Var;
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

        @Override // defpackage.n00
        public void onComplete() {
            DisposableHelper.replace(this, this.scheduler.d(this));
        }

        @Override // defpackage.n00
        public void onError(Throwable th) {
            this.error = th;
            DisposableHelper.replace(this, this.scheduler.d(this));
        }

        @Override // defpackage.n00
        public void onSubscribe(wj0 wj0Var) {
            if (DisposableHelper.setOnce(this, wj0Var)) {
                this.downstream.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th = this.error;
            if (th == null) {
                this.downstream.onComplete();
            } else {
                this.error = null;
                this.downstream.onError(th);
            }
        }
    }

    public CompletableObserveOn(p00 p00Var, qk2 qk2Var) {
        this.a = p00Var;
        this.b = qk2Var;
    }

    @Override // defpackage.g00
    public void i(n00 n00Var) {
        this.a.a(new ObserveOnCompletableObserver(n00Var, this.b));
    }
}
