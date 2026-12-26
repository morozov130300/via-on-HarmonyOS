package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class sm4 extends gt3 {
    public final hn4 m;

    public sm4(hn4 hn4Var) {
        super("internal.registerCallback");
        this.m = hn4Var;
    }

    @Override // defpackage.gt3
    public final xt3 a(f54 f54Var, List list) {
        c74.h(this.c, 3, list);
        String strF = f54Var.b((xt3) list.get(0)).f();
        xt3 xt3VarB = f54Var.b((xt3) list.get(1));
        if (!(xt3VarB instanceof vt3)) {
            py1.a("Invalid callback type");
            return null;
        }
        xt3 xt3VarB2 = f54Var.b((xt3) list.get(2));
        if (!(xt3VarB2 instanceof rt3)) {
            py1.a("Invalid callback params");
            return null;
        }
        rt3 rt3Var = (rt3) xt3VarB2;
        if (!rt3Var.k("type")) {
            py1.a("Undefined rule type");
            return null;
        }
        this.m.a(strF, rt3Var.k("priority") ? c74.b(rt3Var.o("priority").e().doubleValue()) : 1000, (vt3) xt3VarB, rt3Var.o("type").f());
        return xt3.d;
    }
}
