package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class kt3 {
    public static xt3 a(pt3 pt3Var, xt3 xt3Var, f54 f54Var, List list) {
        if (pt3Var.k(xt3Var.f())) {
            xt3 xt3VarO = pt3Var.o(xt3Var.f());
            if (xt3VarO instanceof gt3) {
                return ((gt3) xt3VarO).a(f54Var, list);
            }
            bv.a("%s is not a function", new Object[]{xt3Var.f()});
            return null;
        }
        if ("hasOwnProperty".equals(xt3Var.f())) {
            c74.h("hasOwnProperty", 1, list);
            return pt3Var.k(f54Var.b((xt3) list.get(0)).f()) ? xt3.j : xt3.k;
        }
        bv.a("Object has no function %s", new Object[]{xt3Var.f()});
        return null;
    }

    public static Iterator b(Map map) {
        return new lt3(map.keySet().iterator());
    }
}
