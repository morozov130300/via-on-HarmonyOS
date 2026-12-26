package defpackage;

import com.google.android.gms.tasks.RuntimeExecutionException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class yh4 implements Runnable {
    public final /* synthetic */ xb3 c;
    public final /* synthetic */ cj4 e;

    public yh4(cj4 cj4Var, xb3 xb3Var) {
        this.e = cj4Var;
        this.c = xb3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            xb3 xb3VarA = this.e.b.a(this.c.h());
            if (xb3VarA == null) {
                this.e.c(new NullPointerException("Continuation returned null"));
                return;
            }
            Executor executor = ac3.b;
            xb3VarA.c(executor, this.e);
            xb3VarA.b(executor, this.e);
            xb3VarA.a(executor, this.e);
        } catch (RuntimeExecutionException e) {
            boolean z = e.getCause() instanceof Exception;
            cj4 cj4Var = this.e;
            if (z) {
                cj4Var.c((Exception) e.getCause());
            } else {
                cj4Var.c(e);
            }
        } catch (CancellationException unused) {
            this.e.b();
        } catch (Exception e2) {
            this.e.c(e2);
        }
    }
}
