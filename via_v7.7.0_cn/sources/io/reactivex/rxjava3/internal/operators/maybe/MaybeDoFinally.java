package io.reactivex.rxjava3.internal.operators.maybe;

import defpackage.h1;
import defpackage.hx0;
import defpackage.ii2;
import defpackage.wj0;
import defpackage.x;
import defpackage.xr1;
import defpackage.zr1;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class MaybeDoFinally extends x {
    public final h1 e;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class DoFinallyObserver<T> extends AtomicInteger implements xr1, wj0 {
        private static final long serialVersionUID = 4109457741734051389L;
        final xr1 downstream;
        final h1 onFinally;
        wj0 upstream;

        public DoFinallyObserver(xr1 xr1Var, h1 h1Var) {
            this.downstream = xr1Var;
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

        @Override // defpackage.xr1
        public void onComplete() {
            this.downstream.onComplete();
            runFinally();
        }

        @Override // defpackage.xr1
        public void onError(Throwable th) {
            this.downstream.onError(th);
            runFinally();
        }

        @Override // defpackage.xr1
        public void onSubscribe(wj0 wj0Var) {
            if (DisposableHelper.validate(this.upstream, wj0Var)) {
                this.upstream = wj0Var;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // defpackage.xr1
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

    public MaybeDoFinally(zr1 zr1Var, h1 h1Var) {
        super(zr1Var);
        this.e = h1Var;
    }

    @Override // defpackage.pr1
    public void n(xr1 xr1Var) {
        this.c.c(new DoFinallyObserver(xr1Var, this.e));
    }
}
