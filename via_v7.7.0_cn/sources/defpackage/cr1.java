package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class cr1 implements ar1 {
    public final uq1 a;
    public final ng2 b;
    public final b43 c;
    public final Map d;
    public final ar1.a e;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class a implements ar1.b {
        public final Map a = new HashMap();
        public ar1.a b;

        @Override // ar1.b
        public ar1 a(uq1 uq1Var, ng2 ng2Var) {
            ar1.a odVar = this.b;
            if (odVar == null) {
                odVar = new od();
            }
            return new cr1(uq1Var, ng2Var, new b43(), Collections.unmodifiableMap(this.a), odVar);
        }

        @Override // ar1.b
        public ar1.b b(Class cls, ar1.c cVar) {
            Map map = this.a;
            if (cVar == null) {
                map.remove(cls);
                return this;
            }
            map.put(cls, cVar);
            return this;
        }
    }

    public cr1(uq1 uq1Var, ng2 ng2Var, b43 b43Var, Map map, ar1.a aVar) {
        this.a = uq1Var;
        this.b = ng2Var;
        this.c = b43Var;
        this.d = map;
        this.e = aVar;
    }

    @Override // defpackage.ar1
    public void A() {
        if (this.c.length() <= 0 || '\n' == this.c.h()) {
            return;
        }
        this.c.append('\n');
    }

    @Override // defpackage.vn3
    public void B(qf1 qf1Var) {
        I(qf1Var);
    }

    @Override // defpackage.vn3
    public void C(bm1 bm1Var) {
        I(bm1Var);
    }

    @Override // defpackage.vn3
    public void D(lm1 lm1Var) {
        I(lm1Var);
    }

    @Override // defpackage.ar1
    public ng2 E() {
        return this.b;
    }

    @Override // defpackage.ar1
    public void F(qu1 qu1Var) {
        qu1 qu1VarC = qu1Var.c();
        while (qu1VarC != null) {
            qu1 qu1VarE = qu1VarC.e();
            qu1VarC.a(this);
            qu1VarC = qu1VarE;
        }
    }

    @Override // defpackage.vn3
    public void G(td tdVar) {
        I(tdVar);
    }

    public void H(Class cls, int i) {
        z33 z33VarA = this.a.c().a(cls);
        if (z33VarA != null) {
            d(i, z33VarA.a(this.a, this.b));
        }
    }

    public final void I(qu1 qu1Var) {
        ar1.c cVar = (ar1.c) this.d.get(qu1Var.getClass());
        if (cVar != null) {
            cVar.a(this, qu1Var);
        } else {
            F(qu1Var);
        }
    }

    @Override // defpackage.vn3
    public void a(iv ivVar) {
        I(ivVar);
    }

    @Override // defpackage.vn3
    public void b(nd1 nd1Var) {
        I(nd1Var);
    }

    @Override // defpackage.ar1
    public b43 builder() {
        return this.c;
    }

    @Override // defpackage.ar1
    public void c(qu1 qu1Var) {
        this.e.b(this, qu1Var);
    }

    @Override // defpackage.ar1
    public void d(int i, Object obj) {
        b43 b43Var = this.c;
        b43.k(b43Var, obj, i, b43Var.length());
    }

    @Override // defpackage.ar1
    public boolean e(qu1 qu1Var) {
        return qu1Var.e() != null;
    }

    @Override // defpackage.ar1
    public void f(qu1 qu1Var, int i) {
        H(qu1Var.getClass(), i);
    }

    @Override // defpackage.vn3
    public void g(l12 l12Var) {
        I(l12Var);
    }

    @Override // defpackage.vn3
    public void h(ib1 ib1Var) {
        I(ib1Var);
    }

    @Override // defpackage.vn3
    public void i(kd1 kd1Var) {
        I(kd1Var);
    }

    @Override // defpackage.ar1
    public void j(qu1 qu1Var) {
        this.e.a(this, qu1Var);
    }

    @Override // defpackage.vn3
    public void k(fc3 fc3Var) {
        I(fc3Var);
    }

    @Override // defpackage.vn3
    public void l(b63 b63Var) {
        I(b63Var);
    }

    @Override // defpackage.ar1
    public int length() {
        return this.c.length();
    }

    @Override // defpackage.vn3
    public void m(lg1 lg1Var) {
        I(lg1Var);
    }

    @Override // defpackage.vn3
    public void n(pd3 pd3Var) {
        I(pd3Var);
    }

    @Override // defpackage.vn3
    public void o(k01 k01Var) {
        I(k01Var);
    }

    @Override // defpackage.vn3
    public void p(mv0 mv0Var) {
        I(mv0Var);
    }

    @Override // defpackage.vn3
    public void q(ab1 ab1Var) {
        I(ab1Var);
    }

    @Override // defpackage.vn3
    public void r(dk0 dk0Var) {
        I(dk0Var);
    }

    @Override // defpackage.ar1
    public uq1 s() {
        return this.a;
    }

    @Override // defpackage.vn3
    public void t(n22 n22Var) {
        I(n22Var);
    }

    @Override // defpackage.vn3
    public void u(dz dzVar) {
        I(dzVar);
    }

    @Override // defpackage.ar1
    public void v() {
        this.c.append('\n');
    }

    @Override // defpackage.vn3
    public void w(v33 v33Var) {
        I(v33Var);
    }

    @Override // defpackage.vn3
    public void x(yl1 yl1Var) {
        I(yl1Var);
    }

    @Override // defpackage.vn3
    public void y(bb0 bb0Var) {
        I(bb0Var);
    }

    @Override // defpackage.vn3
    public void z(t90 t90Var) {
        I(t90Var);
    }
}
