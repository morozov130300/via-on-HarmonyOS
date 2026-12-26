package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class n5 implements p82 {
    public final s82 a;
    public final r82 b;

    public n5(s82 s82Var, r82 r82Var) {
        this.a = s82Var;
        this.b = r82Var;
    }

    @Override // defpackage.p82
    public void a() {
        m5 m5Var = new m5(m5.b);
        m5Var.D(this.a.getBoolean("hidestatus", m5Var.f()));
        m5Var.A(this.a.getBoolean("colormode", m5Var.i()));
        m5Var.x(this.a.getBoolean("autovideobtn", m5Var.f()));
        m5Var.N(this.a.getBoolean("volume", m5Var.v()));
        m5Var.F(this.a.getBoolean("pulltorefresh", m5Var.n()));
        m5Var.y(this.a.getBoolean("backforwardgesture", m5Var.g()));
        m5Var.z(this.a.getBoolean("builtin", m5Var.h()));
        this.b.N1(m5Var);
    }

    @Override // defpackage.p82
    public int b() {
        return 9;
    }
}
