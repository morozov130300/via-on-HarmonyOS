package defpackage;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class af0 implements k60 {
    public final q60 a;
    public final Map c = new HashMap();
    public final s30 b = new s30();

    public af0(q60 q60Var) {
        this.a = q60Var;
    }

    @Override // defpackage.k60
    public String A(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        return (String) this.c.get(str);
    }

    @Override // defpackage.k60
    public rx B(List list, String str, String str2) {
        g30 g30VarG;
        if (list == null || list.isEmpty()) {
            return rx.a(101, null);
        }
        if (str == null || (g30VarG = g(str)) == null) {
            return rx.a(102, null);
        }
        try {
            nx nxVarD = this.b.d(g30VarG, str2, list);
            if (nxVarD != null && !nxVarD.c().isEmpty()) {
                return rx.k(((lx) nxVarD.c().get(0)).c(), ((lx) nxVarD.c().get(0)).b());
            }
            return rx.a(103, null);
        } catch (Exception e) {
            return rx.c(e);
        }
    }

    @Override // defpackage.k60
    public boolean C() {
        return this.b.c();
    }

    @Override // defpackage.k60
    public void D(List list, String str, String str2, final sx sxVar) {
        g30 g30VarG;
        if (sxVar == null) {
            return;
        }
        if (list == null || list.isEmpty()) {
            sxVar.a(rx.a(101, null));
        } else if (str == null || (g30VarG = g(str)) == null) {
            sxVar.a(rx.a(102, null));
        } else {
            this.b.f(g30VarG, str2, list, null, new sx() { // from class: ze0
                @Override // defpackage.sx
                public final void a(rx rxVar) {
                    sxVar.a(rxVar);
                }
            });
        }
    }

    @Override // defpackage.k60
    public boolean a(z40 z40Var) {
        return this.a.a(z40Var);
    }

    @Override // defpackage.k60
    public boolean b(String str, z40 z40Var) {
        return this.a.b(str, z40Var);
    }

    @Override // defpackage.k60
    public boolean d(String str, g70 g70Var) {
        return this.a.d(str, g70Var);
    }

    @Override // defpackage.k60
    public boolean e(String str) {
        return this.a.e(str);
    }

    @Override // defpackage.k60
    public boolean f(g30 g30Var) {
        return this.a.f(g30Var);
    }

    @Override // defpackage.k60
    public g30 g(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        return this.a.g(str);
    }

    @Override // defpackage.k60
    public boolean h(String str, g30 g30Var) {
        return this.a.h(str, g30Var);
    }

    @Override // defpackage.k60
    public List j(int i) {
        return this.a.j(i);
    }

    @Override // defpackage.k60
    public boolean k(String[] strArr) {
        return this.a.k(strArr);
    }

    @Override // defpackage.k60
    public boolean l(String str) {
        return this.a.l(str);
    }

    @Override // defpackage.k60
    public boolean m(String str) {
        return this.a.m(str);
    }

    @Override // defpackage.k60
    public List n() {
        return this.a.n();
    }

    @Override // defpackage.k60
    public z40 o(String str) {
        return this.a.o(str);
    }

    @Override // defpackage.k60
    public g70 p(String str) {
        return this.a.p(str);
    }

    @Override // defpackage.k60
    public List q() {
        return this.a.q();
    }

    @Override // defpackage.k60
    public List r() {
        return this.a.r();
    }

    @Override // defpackage.k60
    public boolean s(g70 g70Var) {
        return this.a.s(g70Var);
    }

    @Override // defpackage.k60
    public boolean t(String str, r60 r60Var) {
        return this.a.t(str, r60Var);
    }

    @Override // defpackage.k60
    public boolean u(r60 r60Var) {
        return this.a.u(r60Var);
    }

    @Override // defpackage.k60
    public boolean v(String str) {
        return this.a.v(str);
    }

    @Override // defpackage.k60
    public r60 w(String str) {
        return this.a.w(str);
    }

    @Override // defpackage.k60
    public List x(String str) {
        return this.a.x(str);
    }

    @Override // defpackage.k60
    public void y(List list, g30 g30Var, String str, final sx sxVar) {
        if (sxVar == null) {
            return;
        }
        if (list == null || list.isEmpty()) {
            sxVar.a(rx.a(101, null));
        } else if (g30Var == null) {
            sxVar.a(rx.a(102, null));
        } else {
            this.b.f(g30Var, str, list, null, new sx() { // from class: ye0
                @Override // defpackage.sx
                public final void a(rx rxVar) {
                    sxVar.a(rxVar);
                }
            });
        }
    }

    @Override // defpackage.k60
    public void z(String str, String str2) {
        if (str == null || str2 == null || str.isEmpty() || str2.isEmpty()) {
            return;
        }
        this.c.put(str2, str);
    }
}
