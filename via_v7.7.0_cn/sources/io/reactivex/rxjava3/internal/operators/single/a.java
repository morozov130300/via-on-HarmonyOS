package io.reactivex.rxjava3.internal.operators.single;

import defpackage.b03;
import defpackage.hx0;
import defpackage.n71;
import defpackage.nz2;
import defpackage.wj0;
import defpackage.yz2;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class a extends nz2 {
    public final b03 a;
    public final n71 b;

    /* JADX INFO: renamed from: io.reactivex.rxjava3.internal.operators.single.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class C0038a implements yz2 {
        public final yz2 c;
        public final n71 e;

        public C0038a(yz2 yz2Var, n71 n71Var) {
            this.c = yz2Var;
            this.e = n71Var;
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
                Object objApply = this.e.apply(obj);
                Objects.requireNonNull(objApply, "The mapper function returned a null value.");
                this.c.onSuccess(objApply);
            } catch (Throwable th) {
                hx0.b(th);
                onError(th);
            }
        }
    }

    public a(b03 b03Var, n71 n71Var) {
        this.a = b03Var;
        this.b = n71Var;
    }

    @Override // defpackage.nz2
    public void q(yz2 yz2Var) {
        this.a.c(new C0038a(yz2Var, this.b));
    }
}
