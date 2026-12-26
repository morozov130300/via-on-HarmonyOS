package defpackage;

import io.reactivex.rxjava3.exceptions.CompositeException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class qz2 extends nz2 {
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
            try {
                qz2.this.b.accept(th);
            } catch (Throwable th2) {
                hx0.b(th2);
                th = new CompositeException(th, th2);
            }
            this.c.onError(th);
        }

        @Override // defpackage.yz2
        public void onSubscribe(wj0 wj0Var) {
            this.c.onSubscribe(wj0Var);
        }

        @Override // defpackage.yz2
        public void onSuccess(Object obj) {
            this.c.onSuccess(obj);
        }
    }

    public qz2(b03 b03Var, l20 l20Var) {
        this.a = b03Var;
        this.b = l20Var;
    }

    @Override // defpackage.nz2
    public void q(yz2 yz2Var) {
        this.a.c(new a(yz2Var));
    }
}
