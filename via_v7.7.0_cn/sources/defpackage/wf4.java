package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class wf4 extends ag4 {
    public static final Class c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    public /* synthetic */ wf4(vf4 vf4Var) {
        super(null);
    }

    @Override // defpackage.ag4
    public final void a(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) rh4.k(obj, j);
        if (list instanceof uf4) {
            objUnmodifiableList = ((uf4) list).d();
        } else {
            if (c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof ug4) && (list instanceof lf4)) {
                lf4 lf4Var = (lf4) list;
                if (lf4Var.b()) {
                    lf4Var.a();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        rh4.x(obj, j, objUnmodifiableList);
    }

    @Override // defpackage.ag4
    public final void b(Object obj, Object obj2, long j) {
        List list;
        List list2;
        List listJ;
        List list3 = (List) rh4.k(obj2, j);
        int size = list3.size();
        List list4 = (List) rh4.k(obj, j);
        if (list4.isEmpty()) {
            if (list4 instanceof uf4) {
                listJ = new tf4(size);
            } else {
                listJ = ((list4 instanceof ug4) && (list4 instanceof lf4)) ? ((lf4) list4).j(size) : new ArrayList(size);
            }
            rh4.x(obj, j, listJ);
            list2 = listJ;
        } else {
            if (c.isAssignableFrom(list4.getClass())) {
                ArrayList arrayList = new ArrayList(list4.size() + size);
                arrayList.addAll(list4);
                rh4.x(obj, j, arrayList);
                list = arrayList;
            } else if (list4 instanceof mh4) {
                tf4 tf4Var = new tf4(list4.size() + size);
                tf4Var.addAll(tf4Var.size(), (mh4) list4);
                rh4.x(obj, j, tf4Var);
                list = tf4Var;
            } else {
                boolean z = list4 instanceof ug4;
                list2 = list4;
                if (z) {
                    boolean z2 = list4 instanceof lf4;
                    list2 = list4;
                    if (z2) {
                        lf4 lf4Var = (lf4) list4;
                        list2 = list4;
                        if (!lf4Var.b()) {
                            lf4 lf4VarJ = lf4Var.j(list4.size() + size);
                            rh4.x(obj, j, lf4VarJ);
                            list2 = lf4VarJ;
                        }
                    }
                }
            }
            list2 = list;
        }
        int size2 = list2.size();
        int size3 = list3.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list3);
        }
        if (size2 > 0) {
            list3 = list2;
        }
        rh4.x(obj, j, list3);
    }
}
