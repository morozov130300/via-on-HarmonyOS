package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class rz2 extends nz2 {
    public final b03 a;
    public final l20 b;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public final class a implements yz2 {
        public final yz2 c;

        public a(yz2 yz2Var) {
            this.c = yz2Var;
        }

        @Override // defpackage.yz2
        public void onError(Throwable th) {
            this.c.onError(th);
        }

        @Override // defpackage.yz2
        public void onSubscribe(wj0 wj0Var) {
            this.c.onSubscribe(wj0Var);
        }

        @Override // defpackage.yz2
        public void onSuccess(Object obj) {
            try {
                rz2.this.b.accept(obj);
                this.c.onSuccess(obj);
            } catch (Throwable th) {
                hx0.b(th);
                this.c.onError(th);
            }
        }
    }

    public rz2(b03 b03Var, l20 l20Var) {
        this.a = b03Var;
        this.b = l20Var;
    }

    @Override // defpackage.nz2
    public void q(yz2 yz2Var) {
        this.a.c(new a(yz2Var));
    }
}
