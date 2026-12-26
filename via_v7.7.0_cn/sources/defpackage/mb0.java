package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class mb0 implements p82 {
    public final s82 a;
    public final r82 b;

    public mb0(s82 s82Var, r82 r82Var) {
        this.a = s82Var;
        this.b = r82Var;
    }

    @Override // defpackage.p82
    public void a() {
        he3.a("upgrade for customization preferences", new Object[0]);
        if (this.a.contains("searchinfo") || this.a.contains("logoinfo2") || this.a.contains("favinfo") || this.a.contains("custominfo")) {
            he3.a("there is the new data, stop upgrading", new Object[0]);
            return;
        }
        int i = this.a.getInt("homeskinchioce", 0);
        int iI1 = this.b.I1();
        yp1 yp1Var = new yp1(193766400);
        int i2 = iI1 == 1 ? 127 : 0;
        int i3 = iI1 == 1 ? 80 : 0;
        int i4 = iI1 != 1 ? 72 : 80;
        yp1Var.m(i2);
        yp1Var.n(i3);
        yp1Var.k(i4);
        this.b.G(yp1Var);
        ur2 ur2Var = new ur2(2490468);
        ur2Var.h(i == 1 ? 30 : 127);
        ur2Var.k(i == 2);
        this.b.H2(ur2Var);
        iz0 iz0Var = new iz0(1638448);
        int i5 = i == 1 ? 64 : 46;
        int i6 = i == 1 ? 42 : 0;
        int i7 = i == 1 ? 30 : 127;
        boolean z = i == 2;
        boolean z2 = i == 2;
        iz0Var.l(i5);
        iz0Var.h(i6);
        iz0Var.k(i7);
        iz0Var.i(z);
        iz0Var.j(z2);
        this.b.Q0(iz0Var);
        u90 u90Var = new u90(0);
        u90Var.i(this.a.getBoolean("hidesearchpart", false));
        this.b.W0(u90Var);
    }

    @Override // defpackage.p82
    public int b() {
        return 2;
    }
}
