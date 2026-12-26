package defpackage;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class tw1 extends b0 {

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a implements ex1, wj0 {
        public final ex1 c;
        public wj0 e;

        public a(ex1 ex1Var) {
            this.c = ex1Var;
        }

        @Override // defpackage.wj0
        public void dispose() {
            this.e.dispose();
        }

        @Override // defpackage.wj0
        public boolean isDisposed() {
            return this.e.isDisposed();
        }

        @Override // defpackage.ex1
        public void onComplete() {
            this.c.onComplete();
        }

        @Override // defpackage.ex1
        public void onError(Throwable th) {
            this.c.onError(th);
        }

        @Override // defpackage.ex1
        public void onNext(Object obj) {
            this.c.onNext(obj);
        }

        @Override // defpackage.ex1
        public void onSubscribe(wj0 wj0Var) {
            if (DisposableHelper.validate(this.e, wj0Var)) {
                this.e = wj0Var;
                this.c.onSubscribe(this);
            }
        }
    }

    public tw1(zw1 zw1Var) {
        super(zw1Var);
    }

    @Override // defpackage.iw1
    public void H(ex1 ex1Var) {
        this.c.b(new a(ex1Var));
    }
}
