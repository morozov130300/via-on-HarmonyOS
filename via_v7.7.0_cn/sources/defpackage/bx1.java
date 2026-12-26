package defpackage;

import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class bx1 extends b0 {
    public final zw1 e;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a implements ex1 {
        public final ex1 c;
        public final zw1 e;
        public boolean n = true;
        public final SequentialDisposable m = new SequentialDisposable();

        public a(ex1 ex1Var, zw1 zw1Var) {
            this.c = ex1Var;
            this.e = zw1Var;
        }

        @Override // defpackage.ex1
        public void onComplete() {
            if (!this.n) {
                this.c.onComplete();
            } else {
                this.n = false;
                this.e.b(this);
            }
        }

        @Override // defpackage.ex1
        public void onError(Throwable th) {
            this.c.onError(th);
        }

        @Override // defpackage.ex1
        public void onNext(Object obj) {
            if (this.n) {
                this.n = false;
            }
            this.c.onNext(obj);
        }

        @Override // defpackage.ex1
        public void onSubscribe(wj0 wj0Var) {
            this.m.update(wj0Var);
        }
    }

    public bx1(zw1 zw1Var, zw1 zw1Var2) {
        super(zw1Var);
        this.e = zw1Var2;
    }

    @Override // defpackage.iw1
    public void H(ex1 ex1Var) {
        a aVar = new a(ex1Var, this.e);
        ex1Var.onSubscribe(aVar.m);
        this.c.b(aVar);
    }
}
