package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ya4 implements Runnable {
    public final /* synthetic */ oa4 c;
    public final /* synthetic */ long e;
    public final /* synthetic */ cb4 m;

    public ya4(cb4 cb4Var, oa4 oa4Var, long j) {
        this.m = cb4Var;
        this.c = oa4Var;
        this.e = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.m.p(this.c, false, this.e);
        cb4 cb4Var = this.m;
        cb4Var.e = null;
        cb4Var.a.L().u(null);
    }
}
