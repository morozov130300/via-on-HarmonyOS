package defpackage;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class wc4 extends gt3 {
    public final hs3 m;

    public wc4(hs3 hs3Var) {
        super("internal.eventLogger");
        this.m = hs3Var;
    }

    @Override // defpackage.gt3
    public final xt3 a(f54 f54Var, List list) {
        c74.h(this.c, 3, list);
        String strF = f54Var.b((xt3) list.get(0)).f();
        long jA = (long) c74.a(f54Var.b((xt3) list.get(1)).e().doubleValue());
        xt3 xt3VarB = f54Var.b((xt3) list.get(2));
        this.m.e(strF, jA, xt3VarB instanceof rt3 ? c74.g((rt3) xt3VarB) : new HashMap());
        return xt3.d;
    }
}
