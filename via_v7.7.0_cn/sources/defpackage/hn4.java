package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class hn4 {
    public final TreeMap a = new TreeMap();
    public final TreeMap b = new TreeMap();

    public static final int c(f54 f54Var, vt3 vt3Var, xt3 xt3Var) {
        xt3 xt3VarA = vt3Var.a(f54Var, Collections.singletonList(xt3Var));
        if (xt3VarA instanceof dt3) {
            return c74.b(xt3VarA.e().doubleValue());
        }
        return -1;
    }

    public final void a(String str, int i, vt3 vt3Var, String str2) {
        TreeMap treeMap;
        if ("create".equals(str2)) {
            treeMap = this.b;
        } else {
            if (!"edit".equals(str2)) {
                xu.a("Unknown callback type: ".concat(String.valueOf(str2)));
                return;
            }
            treeMap = this.a;
        }
        if (treeMap.containsKey(Integer.valueOf(i))) {
            i = ((Integer) treeMap.lastKey()).intValue() + 1;
        }
        treeMap.put(Integer.valueOf(i), vt3Var);
    }

    public final void b(f54 f54Var, hs3 hs3Var) {
        se4 se4Var = new se4(hs3Var);
        for (Integer num : this.a.keySet()) {
            gs3 gs3VarClone = hs3Var.b().clone();
            int iC = c(f54Var, (vt3) this.a.get(num), se4Var);
            if (iC == 2 || iC == -1) {
                hs3Var.f(gs3VarClone);
            }
        }
        Iterator it = this.b.keySet().iterator();
        while (it.hasNext()) {
            c(f54Var, (vt3) this.b.get((Integer) it.next()), se4Var);
        }
    }
}
