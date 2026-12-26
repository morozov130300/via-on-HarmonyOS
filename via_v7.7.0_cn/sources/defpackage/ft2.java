package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ft2 implements p82 {
    public final r82 a;

    public ft2(r82 r82Var) {
        this.a = r82Var;
    }

    @Override // defpackage.p82
    public void a() {
        m5 m5VarU = this.a.u();
        m5VarU.J((gx.d() || m6.f()) && !gx.g());
        this.a.N1(m5VarU);
        int iO1 = this.a.O1();
        if ((iO1 & 8) != 0) {
            this.a.g(iO1 | 32);
        }
    }

    @Override // defpackage.p82
    public int b() {
        return 12;
    }
}
