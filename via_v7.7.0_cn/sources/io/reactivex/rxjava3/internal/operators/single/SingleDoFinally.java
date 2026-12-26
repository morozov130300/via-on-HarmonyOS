package io.reactivex.rxjava3.internal.operators.single;

import defpackage.b03;
import defpackage.h1;
import defpackage.hx0;
import defpackage.ii2;
import defpackage.nz2;
import defpackage.wj0;
import defpackage.yz2;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class SingleDoFinally extends nz2 {
    public final b03 a;
    public final h1 b;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class DoFinallyObserver<T> extends AtomicInteger implements yz2, wj0 {
        private static final long serialVersionUID = 4109457741734051389L;
        final yz2 downstream;
        final h1 onFinally;
        wj0 upstream;

        public DoFinallyObserver(yz2 yz2Var, h1 h1Var) {
            this.downstream = yz2Var;
            this.onFinally = h1Var;
        }

        @Override // defpackage.wj0
        public void dispose() {
            this.upstream.dispose();
            runFinally();
        }

        @Override // defpackage.wj0
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        @Override // defpackage.yz2
        public void onError(Throwable th) {
            this.downstream.onError(th);
            runFinally();
        }

        @Override // defpackage.yz2
        public void onSubscribe(wj0 wj0Var) {
            if (DisposableHelper.validate(this.upstream, wj0Var)) {
                this.upstream = wj0Var;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // defpackage.yz2
        public void onSuccess(T t) {
            this.downstream.onSuccess(t);
            runFinally();
        }

        public void runFinally() {
            if (compareAndSet(0, 1)) {
                try {
                    this.onFinally.run();
                } catch (Throwable th) {
                    hx0.b(th);
                    ii2.o(th);
                }
            }
        }
    }

    public SingleDoFinally(b03 b03Var, h1 h1Var) {
        this.a = b03Var;
        this.b = h1Var;
    }

    @Override // defpackage.nz2
    public void q(yz2 yz2Var) {
        this.a.c(new DoFinallyObserver(yz2Var, this.b));
    }
}
