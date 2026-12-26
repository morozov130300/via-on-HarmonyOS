package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class c04 extends x04 {
    public final /* synthetic */ String o;
    public final /* synthetic */ String p;
    public final /* synthetic */ boolean q;
    public final /* synthetic */ dx3 r;
    public final /* synthetic */ z14 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c04(z14 z14Var, String str, String str2, boolean z, dx3 dx3Var) {
        super(z14Var, true);
        this.s = z14Var;
        this.o = str;
        this.p = str2;
        this.q = z;
        this.r = dx3Var;
    }

    @Override // defpackage.x04
    public final void a() {
        ((ux3) c82.h(this.s.i)).getUserProperties(this.o, this.p, this.q, this.r);
    }

    @Override // defpackage.x04
    public final void b() {
        this.r.v(null);
    }
}
