package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class j04 extends x04 {
    public final /* synthetic */ String o;
    public final /* synthetic */ dx3 p;
    public final /* synthetic */ z14 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j04(z14 z14Var, String str, dx3 dx3Var) {
        super(z14Var, true);
        this.q = z14Var;
        this.o = str;
        this.p = dx3Var;
    }

    @Override // defpackage.x04
    public final void a() {
        ((ux3) c82.h(this.q.i)).getMaxUserProperties(this.o, this.p);
    }

    @Override // defpackage.x04
    public final void b() {
        this.p.v(null);
    }
}
