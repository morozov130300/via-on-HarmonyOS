package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ig4 implements Runnable {
    public final /* synthetic */ xb3 c;
    public final /* synthetic */ fh4 e;

    public ig4(fh4 fh4Var, xb3 xb3Var) {
        this.e = fh4Var;
        this.c = xb3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.e.b) {
            try {
                fh4 fh4Var = this.e;
                if (fh4Var.c != null) {
                    fh4Var.c.onSuccess(this.c.h());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
