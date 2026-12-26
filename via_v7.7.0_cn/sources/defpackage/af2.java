package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class af2 implements sh1.a {
    public final List a;
    public final z43 b;
    public final ge1 c;
    public final ze2 d;
    public final int e;
    public final yg2 f;
    public final aw g;
    public final sw0 h;
    public final int i;
    public final int j;
    public final int k;
    public int l;

    public af2(List list, z43 z43Var, ge1 ge1Var, ze2 ze2Var, int i, yg2 yg2Var, aw awVar, sw0 sw0Var, int i2, int i3, int i4) {
        this.a = list;
        this.d = ze2Var;
        this.b = z43Var;
        this.c = ge1Var;
        this.e = i;
        this.f = yg2Var;
        this.g = awVar;
        this.h = sw0Var;
        this.i = i2;
        this.j = i3;
        this.k = i4;
    }

    @Override // sh1.a
    public int a() {
        return this.j;
    }

    @Override // sh1.a
    public int b() {
        return this.k;
    }

    @Override // sh1.a
    public oh2 c(yg2 yg2Var) {
        return j(yg2Var, this.b, this.c, this.d);
    }

    @Override // sh1.a
    public int d() {
        return this.i;
    }

    @Override // sh1.a
    public yg2 e() {
        return this.f;
    }

    public aw f() {
        return this.g;
    }

    public a20 g() {
        return this.d;
    }

    public sw0 h() {
        return this.h;
    }

    public ge1 i() {
        return this.c;
    }

    public oh2 j(yg2 yg2Var, z43 z43Var, ge1 ge1Var, ze2 ze2Var) {
        if (this.e >= this.a.size()) {
            throw new AssertionError();
        }
        this.l++;
        if (this.c != null && !this.d.s(yg2Var.h())) {
            a51.a("network interceptor ", this.a.get(this.e - 1), " must retain the same host and port");
            return null;
        }
        if (this.c != null && this.l > 1) {
            a51.a("network interceptor ", this.a.get(this.e - 1), " must call proceed() exactly once");
            return null;
        }
        af2 af2Var = new af2(this.a, z43Var, ge1Var, ze2Var, this.e + 1, yg2Var, this.g, this.h, this.i, this.j, this.k);
        sh1 sh1Var = (sh1) this.a.get(this.e);
        oh2 oh2VarA = sh1Var.a(af2Var);
        if (ge1Var != null && this.e + 1 < this.a.size() && af2Var.l != 1) {
            qm1.a("network interceptor ", sh1Var, " must call proceed() exactly once");
            return null;
        }
        if (oh2VarA != null) {
            if (oh2VarA.a() != null) {
                return oh2VarA;
            }
            qm1.a("interceptor ", sh1Var, " returned a response with no body");
            return null;
        }
        throw new NullPointerException("interceptor " + sh1Var + " returned null");
    }

    public z43 k() {
        return this.b;
    }
}
