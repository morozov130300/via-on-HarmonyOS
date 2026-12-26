package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class uw1 extends g00 {
    public final zw1 a;

    public uw1(zw1 zw1Var) {
        this.a = zw1Var;
    }

    @Override // defpackage.g00
    public void i(n00 n00Var) {
        this.a.b(new a(n00Var));
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a implements ex1, wj0 {
        public final n00 c;
        public wj0 e;

        public a(n00 n00Var) {
            this.c = n00Var;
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
        public void onSubscribe(wj0 wj0Var) {
            this.e = wj0Var;
            this.c.onSubscribe(this);
        }

        @Override // defpackage.ex1
        public void onNext(Object obj) {
        }
    }
}
