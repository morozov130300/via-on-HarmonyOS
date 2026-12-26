package defpackage;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class kw1 extends nz2 {
    public final zw1 a;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a implements ex1, wj0 {
        public final yz2 c;
        public wj0 e;
        public long m;

        public a(yz2 yz2Var) {
            this.c = yz2Var;
        }

        @Override // defpackage.wj0
        public void dispose() {
            this.e.dispose();
            this.e = DisposableHelper.DISPOSED;
        }

        @Override // defpackage.wj0
        public boolean isDisposed() {
            return this.e.isDisposed();
        }

        @Override // defpackage.ex1
        public void onComplete() {
            this.e = DisposableHelper.DISPOSED;
            this.c.onSuccess(Long.valueOf(this.m));
        }

        @Override // defpackage.ex1
        public void onError(Throwable th) {
            this.e = DisposableHelper.DISPOSED;
            this.c.onError(th);
        }

        @Override // defpackage.ex1
        public void onNext(Object obj) {
            this.m++;
        }

        @Override // defpackage.ex1
        public void onSubscribe(wj0 wj0Var) {
            if (DisposableHelper.validate(this.e, wj0Var)) {
                this.e = wj0Var;
                this.c.onSubscribe(this);
            }
        }
    }

    public kw1(zw1 zw1Var) {
        this.a = zw1Var;
    }

    @Override // defpackage.nz2
    public void q(yz2 yz2Var) {
        this.a.b(new a(yz2Var));
    }
}
