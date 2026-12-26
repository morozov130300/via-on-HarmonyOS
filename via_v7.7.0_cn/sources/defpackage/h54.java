package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class h54 implements Runnable {
    public final /* synthetic */ e74 c;

    public h54(e74 e74Var) {
        this.c = e74Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.c.b) {
            try {
                e74 e74Var = this.c;
                if (e74Var.c != null) {
                    e74Var.c.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
