package io.reactivex.rxjava3.internal.operators.maybe;

import defpackage.hx0;
import defpackage.n71;
import defpackage.wj0;
import defpackage.x;
import defpackage.xr1;
import defpackage.zr1;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class MaybeFlatten extends x {
    public final n71 e;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class FlatMapMaybeObserver<T, R> extends AtomicReference<wj0> implements xr1, wj0 {
        private static final long serialVersionUID = 4375739915521278546L;
        final xr1 downstream;
        final n71 mapper;
        wj0 upstream;

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public final class a implements xr1 {
            public a() {
            }

            @Override // defpackage.xr1
            public void onComplete() {
                FlatMapMaybeObserver.this.downstream.onComplete();
            }

            @Override // defpackage.xr1
            public void onError(Throwable th) {
                FlatMapMaybeObserver.this.downstream.onError(th);
            }

            @Override // defpackage.xr1
            public void onSubscribe(wj0 wj0Var) {
                DisposableHelper.setOnce(FlatMapMaybeObserver.this, wj0Var);
            }

            @Override // defpackage.xr1
            public void onSuccess(Object obj) {
                FlatMapMaybeObserver.this.downstream.onSuccess(obj);
            }
        }

        public FlatMapMaybeObserver(xr1 xr1Var, n71 n71Var) {
            this.downstream = xr1Var;
            this.mapper = n71Var;
        }

        @Override // defpackage.wj0
        public void dispose() {
            DisposableHelper.dispose(this);
            this.upstream.dispose();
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
            if (DisposableHelper.validate(this.upstream, wj0Var)) {
                this.upstream = wj0Var;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // defpackage.xr1
        public void onSuccess(T t) {
            try {
                Object objApply = this.mapper.apply(t);
                Objects.requireNonNull(objApply, "The mapper returned a null MaybeSource");
                zr1 zr1Var = (zr1) objApply;
                if (isDisposed()) {
                    return;
                }
                zr1Var.c(new a());
            } catch (Throwable th) {
                hx0.b(th);
                this.downstream.onError(th);
            }
        }
    }

    public MaybeFlatten(zr1 zr1Var, n71 n71Var) {
        super(zr1Var);
        this.e = n71Var;
    }

    @Override // defpackage.pr1
    public void n(xr1 xr1Var) {
        this.c.c(new FlatMapMaybeObserver(xr1Var, this.e));
    }
}
