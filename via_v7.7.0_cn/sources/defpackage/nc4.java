package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class nc4 implements Runnable {
    public final /* synthetic */ f24 c;
    public final /* synthetic */ rc4 e;

    public nc4(rc4 rc4Var, f24 f24Var) {
        this.e = rc4Var;
        this.c = f24Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.e) {
            try {
                this.e.a = false;
                if (!this.e.c.z()) {
                    this.e.c.a.d().q().a("Connected to remote service");
                    this.e.c.x(this.c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
