package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class y94 implements Runnable {
    public final /* synthetic */ boolean c;
    public final /* synthetic */ da4 e;

    public y94(da4 da4Var, boolean z) {
        this.e = da4Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zO = this.e.a.o();
        boolean zN = this.e.a.n();
        this.e.a.k(this.c);
        if (zN == this.c) {
            this.e.a.d().v().b("Default data collection state already set to", Boolean.valueOf(this.c));
        }
        if (this.e.a.o() == zO || this.e.a.o() != this.e.a.n()) {
            this.e.a.d().x().c("Default data collection is different than actual status", Boolean.valueOf(this.c), Boolean.valueOf(zO));
        }
        this.e.P();
    }
}
