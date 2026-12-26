package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class nz3 implements gk4 {
    public final Executor a;
    public final u20 b;
    public final xm4 c;

    public nz3(Executor executor, u20 u20Var, xm4 xm4Var) {
        this.a = executor;
        this.b = u20Var;
        this.c = xm4Var;
    }

    @Override // defpackage.gk4
    public final void a(xb3 xb3Var) {
        this.a.execute(new nx3(this, xb3Var));
    }
}
