package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class hd4 implements Runnable {
    public final /* synthetic */ if4 c;
    public final /* synthetic */ Runnable e;

    public hd4(kd4 kd4Var, if4 if4Var, Runnable runnable) {
        this.c = if4Var;
        this.e = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.e();
        this.c.l0(this.e);
        this.c.C();
    }
}
