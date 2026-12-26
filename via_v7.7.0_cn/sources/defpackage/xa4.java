package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class xa4 implements Runnable {
    public final /* synthetic */ long c;
    public final /* synthetic */ cb4 e;

    public xa4(cb4 cb4Var, long j) {
        this.e = cb4Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.e.a.y().n(this.c);
        this.e.e = null;
    }
}
