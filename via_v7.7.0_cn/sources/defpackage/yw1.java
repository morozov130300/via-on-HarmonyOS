package defpackage;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class yw1 extends b0 {
    public final long e;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a implements ex1, wj0 {
        public final ex1 c;
        public long e;
        public wj0 m;

        public a(ex1 ex1Var, long j) {
            this.c = ex1Var;
            this.e = j;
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
            this.c.onComplete();
        }

        @Override // defpackage.ex1
        public void onError(Throwable th) {
            this.c.onError(th);
        }

        @Override // defpackage.ex1
        public void onNext(Object obj) {
            long j = this.e;
            if (j != 0) {
                this.e = j - 1;
            } else {
                this.c.onNext(obj);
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

    public yw1(zw1 zw1Var, long j) {
        super(zw1Var);
        this.e = j;
    }

    @Override // defpackage.iw1
    public void H(ex1 ex1Var) {
        this.c.b(new a(ex1Var, this.e));
    }
}
