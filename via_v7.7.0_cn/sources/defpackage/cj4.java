package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class cj4 implements nz1, fz1, yy1, gk4 {
    public final Executor a;
    public final j73 b;
    public final xm4 c;

    public cj4(Executor executor, j73 j73Var, xm4 xm4Var) {
        this.a = executor;
        this.b = j73Var;
        this.c = xm4Var;
    }

    @Override // defpackage.gk4
    public final void a(xb3 xb3Var) {
        this.a.execute(new yh4(this, xb3Var));
    }

    @Override // defpackage.yy1
    public final void b() {
        this.c.p();
    }

    @Override // defpackage.fz1
    public final void c(Exception exc) {
        this.c.n(exc);
    }

    @Override // defpackage.nz1
    public final void onSuccess(Object obj) {
        this.c.o(obj);
    }
}
