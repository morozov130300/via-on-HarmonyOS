package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ld4 implements Runnable {
    public final /* synthetic */ long c;
    public final /* synthetic */ zd4 e;

    public ld4(zd4 zd4Var, long j) {
        this.e = zd4Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zd4.r(this.e, this.c);
    }
}
