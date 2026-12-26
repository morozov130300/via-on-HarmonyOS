package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class h02 implements p82 {
    public final r82 a;

    public h02(r82 r82Var) {
        this.a = r82Var;
    }

    @Override // defpackage.p82
    public void a() {
        so3 so3VarF2 = this.a.f2();
        so3VarF2.X(3);
        this.a.T1(so3VarF2);
        he3.a("upgrade web settings flag done, result: %s", Long.toBinaryString(so3VarF2.a()));
    }

    @Override // defpackage.p82
    public int b() {
        return 8;
    }
}
