package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class w94 implements Runnable {
    public final /* synthetic */ i74 c;
    public final /* synthetic */ long e;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ i74 n;
    public final /* synthetic */ da4 o;

    public w94(da4 da4Var, i74 i74Var, long j, boolean z, i74 i74Var2) {
        this.o = da4Var;
        this.c = i74Var;
        this.e = j;
        this.m = z;
        this.n = i74Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.o.J(this.c);
        da4.c0(this.o, this.c, this.e, false, this.m);
        cl4.b();
        if (this.o.a.z().B(null, a24.p0)) {
            da4.b0(this.o, this.c, this.n);
        }
    }
}
