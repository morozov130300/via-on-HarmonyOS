package defpackage;

import io.reactivex.rxjava3.exceptions.CompositeException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class zz2 extends nz2 {
    public final b03 a;
    public final n71 b;
    public final Object c;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public final class a implements yz2 {
        public final yz2 c;

        public a(yz2 yz2Var) {
            this.c = yz2Var;
        }

        @Override // defpackage.yz2
        public void onError(Throwable th) {
            Object objApply;
            zz2 zz2Var = zz2.this;
            n71 n71Var = zz2Var.b;
            if (n71Var != null) {
                try {
                    objApply = n71Var.apply(th);
                } catch (Throwable th2) {
                    hx0.b(th2);
                    this.c.onError(new CompositeException(th, th2));
                    return;
                }
            } else {
                objApply = zz2Var.c;
            }
            if (objApply != null) {
                this.c.onSuccess(objApply);
                return;
            }
            NullPointerException nullPointerException = new NullPointerException("Value supplied was null");
            nullPointerException.initCause(th);
            this.c.onError(nullPointerException);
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

    public zz2(b03 b03Var, n71 n71Var, Object obj) {
        this.a = b03Var;
        this.b = n71Var;
        this.c = obj;
    }

    @Override // defpackage.nz2
    public void q(yz2 yz2Var) {
        this.a.c(new a(yz2Var));
    }
}
