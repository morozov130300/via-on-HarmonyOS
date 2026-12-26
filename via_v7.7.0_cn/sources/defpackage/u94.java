package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class u94 implements Runnable {
    public final /* synthetic */ i74 c;
    public final /* synthetic */ long e;
    public final /* synthetic */ long m;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ i74 o;
    public final /* synthetic */ da4 p;

    public u94(da4 da4Var, i74 i74Var, long j, long j2, boolean z, i74 i74Var2) {
        this.p = da4Var;
        this.c = i74Var;
        this.e = j;
        this.m = j2;
        this.n = z;
        this.o = i74Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.p.J(this.c);
        this.p.z(this.e, false);
        da4.c0(this.p, this.c, this.m, true, this.n);
        cl4.b();
        if (this.p.a.z().B(null, a24.p0)) {
            da4.b0(this.p, this.c, this.o);
        }
    }
}
