package defpackage;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class cx1 extends b0 {
    public final g82 e;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a implements ex1, wj0 {
        public final ex1 c;
        public final g82 e;
        public wj0 m;
        public boolean n;

        public a(ex1 ex1Var, g82 g82Var) {
            this.c = ex1Var;
            this.e = g82Var;
        }

        @Override // defpackage.wj0
        public void dispose() {
            this.m.dispose();
        }

        @Override // defpackage.wj0
        public boolean isDisposed() {
            return this.m.isDisposed();
        }

        @Override // defpackage.ex1
        public void onComplete() {
            if (this.n) {
                return;
            }
            this.n = true;
            this.c.onComplete();
        }

        @Override // defpackage.ex1
        public void onError(Throwable th) {
            if (this.n) {
                ii2.o(th);
            } else {
                this.n = true;
                this.c.onError(th);
            }
        }

        @Override // defpackage.ex1
        public void onNext(Object obj) {
            if (this.n) {
                return;
            }
            this.c.onNext(obj);
            try {
                if (this.e.test(obj)) {
                    this.n = true;
                    this.m.dispose();
                    this.c.onComplete();
                }
            } catch (Throwable th) {
                hx0.b(th);
                this.m.dispose();
                onError(th);
            }
        }

        @Override // defpackage.ex1
        public void onSubscribe(wj0 wj0Var) {
            if (DisposableHelper.validate(this.m, wj0Var)) {
                this.m = wj0Var;
                this.c.onSubscribe(this);
            }
        }
    }

    public cx1(zw1 zw1Var, g82 g82Var) {
        super(zw1Var);
        this.e = g82Var;
    }

    @Override // defpackage.iw1
    public void H(ex1 ex1Var) {
        this.c.b(new a(ex1Var, this.e));
    }
}
