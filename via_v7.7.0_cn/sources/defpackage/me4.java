package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class me4 implements Runnable {
    public final /* synthetic */ kf4 c;
    public final /* synthetic */ if4 e;

    public me4(if4 if4Var, kf4 kf4Var) {
        this.e = if4Var;
        this.c = kf4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if4.k0(this.e, this.c);
        this.e.x();
    }
}
