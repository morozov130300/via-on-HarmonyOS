package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ql3 {
    public static ug3 a(List list) {
        TreeSet treeSet = new TreeSet();
        ug3.b bVarD = ug3.d();
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            d62 d62Var = (d62) it.next();
            if (d62Var != null && d62Var.a() != null) {
                treeSet.addAll(d62Var.a());
            }
        }
        if (treeSet.size() <= 0) {
            return null;
        }
        Iterator it2 = treeSet.iterator();
        while (it2.hasNext()) {
            bVarD.a((String) it2.next());
        }
        return bVarD.b();
    }
}
