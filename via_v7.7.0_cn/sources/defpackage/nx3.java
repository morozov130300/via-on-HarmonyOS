package defpackage;

import com.google.android.gms.tasks.RuntimeExecutionException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class nx3 implements Runnable {
    public final /* synthetic */ xb3 c;
    public final /* synthetic */ nz3 e;

    public nx3(nz3 nz3Var, xb3 xb3Var) {
        this.e = nz3Var;
        this.c = xb3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zI = this.c.i();
        nz3 nz3Var = this.e;
        if (zI) {
            nz3Var.c.p();
            return;
        }
        try {
            this.e.c.o(nz3Var.b.a(this.c));
        } catch (RuntimeExecutionException e) {
            boolean z = e.getCause() instanceof Exception;
            nz3 nz3Var2 = this.e;
            if (z) {
                nz3Var2.c.n((Exception) e.getCause());
            } else {
                nz3Var2.c.n(e);
            }
        } catch (Exception e2) {
            this.e.c.n(e2);
        }
    }
}
