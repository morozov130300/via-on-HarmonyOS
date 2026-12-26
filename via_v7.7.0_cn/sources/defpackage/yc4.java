package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class yc4 implements Runnable {
    public final /* synthetic */ xb3 c;
    public final /* synthetic */ ue4 e;

    public yc4(ue4 ue4Var, xb3 xb3Var) {
        this.e = ue4Var;
        this.c = xb3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.e.b) {
            try {
                ue4 ue4Var = this.e;
                if (ue4Var.c != null) {
                    ue4Var.c.c((Exception) c82.h(this.c.g()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
