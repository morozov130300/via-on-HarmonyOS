package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class mm1 extends n {
    public final lm1 a = new lm1();
    public int b;
    public boolean c;

    public mm1(int i) {
        this.b = i;
    }

    @Override // defpackage.n, defpackage.rd
    public boolean a() {
        return true;
    }

    @Override // defpackage.rd
    public md b(r22 r22Var) {
        if (!r22Var.a()) {
            return r22Var.b() >= this.b ? md.a(r22Var.f() + this.b) : md.d();
        }
        if (this.a.c() == null) {
            return md.d();
        }
        kd kdVarG = r22Var.e().g();
        this.c = (kdVarG instanceof n22) || (kdVarG instanceof lm1);
        return md.b(r22Var.d());
    }

    @Override // defpackage.n, defpackage.rd
    public boolean f(kd kdVar) {
        if (!this.c) {
            return true;
        }
        kd kdVarF = this.a.f();
        if (!(kdVarF instanceof hm1)) {
            return true;
        }
        ((hm1) kdVarF).o(false);
        return true;
    }

    @Override // defpackage.rd
    public kd g() {
        return this.a;
    }
}
