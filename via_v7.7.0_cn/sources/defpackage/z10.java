package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class z10 implements sh1 {
    public final oy1 a;

    public z10(oy1 oy1Var) {
        this.a = oy1Var;
    }

    @Override // defpackage.sh1
    public oh2 a(sh1.a aVar) {
        af2 af2Var = (af2) aVar;
        yg2 yg2VarE = af2Var.e();
        z43 z43VarK = af2Var.k();
        return af2Var.j(yg2VarE, z43VarK, z43VarK.i(this.a, aVar, !yg2VarE.f().equals("GET")), z43VarK.d());
    }
}
