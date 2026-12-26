package io.reactivex.rxjava3.internal.operators.single;

import defpackage.nz2;
import defpackage.qk2;
import defpackage.wj0;
import defpackage.yz2;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class SingleTimer extends nz2 {
    public final long a;
    public final TimeUnit b;
    public final qk2 c;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class TimerDisposable extends AtomicReference<wj0> implements wj0, Runnable {
        private static final long serialVersionUID = 8465401857522493082L;
        final yz2 downstream;

        public TimerDisposable(yz2 yz2Var) {
            this.downstream = yz2Var;
        }

        @Override // defpackage.wj0
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // defpackage.wj0
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // java.lang.Runnable
        public void run() {
            this.downstream.onSuccess(0L);
        }

        public void setFuture(wj0 wj0Var) {
            DisposableHelper.replace(this, wj0Var);
        }
    }

    public SingleTimer(long j, TimeUnit timeUnit, qk2 qk2Var) {
        this.a = j;
        this.b = timeUnit;
        this.c = qk2Var;
    }

    @Override // defpackage.nz2
    public void q(yz2 yz2Var) {
        TimerDisposable timerDisposable = new TimerDisposable(yz2Var);
        yz2Var.onSubscribe(timerDisposable);
        timerDisposable.setFuture(this.c.e(timerDisposable, this.a, this.b));
    }
}
