package defpackage;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class wr1 extends x {
    public final n71 e;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a implements xr1, wj0 {
        public final xr1 c;
        public final n71 e;
        public wj0 m;

        public a(xr1 xr1Var, n71 n71Var) {
            this.c = xr1Var;
            this.e = n71Var;
        }

        @Override // defpackage.wj0
        public void dispose() {
            wj0 wj0Var = this.m;
            this.m = DisposableHelper.DISPOSED;
            wj0Var.dispose();
        }

        @Override // defpackage.wj0
        public boolean isDisposed() {
            return this.m.isDisposed();
        }

        @Override // defpackage.xr1
        public void onComplete() {
            this.c.onComplete();
        }

        @Override // defpackage.xr1
        public void onError(Throwable th) {
            this.c.onError(th);
        }

        @Override // defpackage.xr1
        public void onSubscribe(wj0 wj0Var) {
            if (DisposableHelper.validate(this.m, wj0Var)) {
                this.m = wj0Var;
                this.c.onSubscribe(this);
            }
        }

        @Override // defpackage.xr1
        public void onSuccess(Object obj) {
            try {
                Object objApply = this.e.apply(obj);
                Objects.requireNonNull(objApply, "The mapper returned a null item");
                this.c.onSuccess(objApply);
            } catch (Throwable th) {
                hx0.b(th);
                this.c.onError(th);
            }
        }
    }

    public wr1(zr1 zr1Var, n71 n71Var) {
        super(zr1Var);
        this.e = n71Var;
    }

    @Override // defpackage.pr1
    public void n(xr1 xr1Var) {
        this.c.c(new a(xr1Var, this.e));
    }
}
