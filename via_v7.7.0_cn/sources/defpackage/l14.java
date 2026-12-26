package defpackage;

import com.google.android.gms.tasks.RuntimeExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class l14 implements Runnable {
    public final /* synthetic */ xb3 c;
    public final /* synthetic */ m34 e;

    public l14(m34 m34Var, xb3 xb3Var) {
        this.e = m34Var;
        this.c = xb3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            xb3 xb3Var = (xb3) this.e.b.a(this.c);
            if (xb3Var == null) {
                this.e.c(new NullPointerException("Continuation returned null"));
                return;
            }
            Executor executor = ac3.b;
            xb3Var.c(executor, this.e);
            xb3Var.b(executor, this.e);
            xb3Var.a(executor, this.e);
        } catch (RuntimeExecutionException e) {
            boolean z = e.getCause() instanceof Exception;
            m34 m34Var = this.e;
            if (z) {
                m34Var.c.n((Exception) e.getCause());
            } else {
                m34Var.c.n(e);
            }
        } catch (Exception e2) {
            this.e.c.n(e2);
        }
    }
}
