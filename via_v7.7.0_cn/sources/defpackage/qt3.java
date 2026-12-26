package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class qt3 implements Runnable {
    public final /* synthetic */ x64 c;
    public final /* synthetic */ st3 e;

    public qt3(st3 st3Var, x64 x64Var) {
        this.e = st3Var;
        this.c = x64Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.b();
        if (is3.a()) {
            this.c.f().z(this);
            return;
        }
        boolean zE = this.e.e();
        this.e.c = 0L;
        if (zE) {
            this.e.c();
        }
    }
}
