package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ta4 implements Runnable {
    public final /* synthetic */ oa4 c;
    public final /* synthetic */ oa4 e;
    public final /* synthetic */ long m;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ cb4 o;

    public ta4(cb4 cb4Var, oa4 oa4Var, oa4 oa4Var2, long j, boolean z) {
        this.o = cb4Var;
        this.c = oa4Var;
        this.e = oa4Var2;
        this.m = j;
        this.n = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.o.o(this.c, this.e, this.m, this.n, null);
    }
}
