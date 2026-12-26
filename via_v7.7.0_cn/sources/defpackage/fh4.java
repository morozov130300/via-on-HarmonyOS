package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class fh4 implements gk4 {
    public final Executor a;
    public final Object b = new Object();
    public nz1 c;

    public fh4(Executor executor, nz1 nz1Var) {
        this.a = executor;
        this.c = nz1Var;
    }

    @Override // defpackage.gk4
    public final void a(xb3 xb3Var) {
        if (xb3Var.k()) {
            synchronized (this.b) {
                try {
                    if (this.c == null) {
                        return;
                    }
                    this.a.execute(new ig4(this, xb3Var));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
