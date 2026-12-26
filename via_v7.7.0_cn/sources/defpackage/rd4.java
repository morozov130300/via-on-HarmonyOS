package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class rd4 {
    public qd4 a;
    public final /* synthetic */ zd4 b;

    public rd4(zd4 zd4Var) {
        this.b = zd4Var;
    }

    public final void a(long j) {
        this.a = new qd4(this, this.b.a.a().a(), j);
        this.b.c.postDelayed(this.a, 2000L);
    }

    public final void b() {
        this.b.h();
        qd4 qd4Var = this.a;
        if (qd4Var != null) {
            this.b.c.removeCallbacks(qd4Var);
        }
        this.b.a.F().r.a(false);
        this.b.s(false);
    }
}
