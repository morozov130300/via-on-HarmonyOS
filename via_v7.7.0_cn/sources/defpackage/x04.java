package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class x04 implements Runnable {
    public final long c;
    public final long e;
    public final boolean m;
    public final /* synthetic */ z14 n;

    public x04(z14 z14Var, boolean z) {
        this.n = z14Var;
        this.c = z14Var.b.a();
        this.e = z14Var.b.b();
        this.m = z;
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        if (this.n.g) {
            b();
            return;
        }
        try {
            a();
        } catch (Exception e) {
            this.n.h(e, false, this.m);
            b();
        }
    }

    public void b() {
    }
}
