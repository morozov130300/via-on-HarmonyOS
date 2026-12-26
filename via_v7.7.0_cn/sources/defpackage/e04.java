package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class e04 extends x04 {
    public final /* synthetic */ String o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ z14 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e04(z14 z14Var, boolean z, int i, String str, Object obj, Object obj2, Object obj3) {
        super(z14Var, false);
        this.q = z14Var;
        this.o = str;
        this.p = obj;
    }

    @Override // defpackage.x04
    public final void a() {
        ((ux3) c82.h(this.q.i)).logHealthData(5, this.o, ew1.Z(this.p), ew1.Z(null), ew1.Z(null));
    }
}
