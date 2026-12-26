package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class e74 implements gk4 {
    public final Executor a;
    public final Object b = new Object();
    public yy1 c;

    public e74(Executor executor, yy1 yy1Var) {
        this.a = executor;
        this.c = yy1Var;
    }

    @Override // defpackage.gk4
    public final void a(xb3 xb3Var) {
        if (xb3Var.i()) {
            synchronized (this.b) {
                try {
                    if (this.c == null) {
                        return;
                    }
                    this.a.execute(new h54(this));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
