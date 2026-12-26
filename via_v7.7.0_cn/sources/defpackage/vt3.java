package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class vt3 extends gt3 implements pt3 {
    public final List m;
    public final List n;
    public f54 o;

    public vt3(String str, List list, List list2, f54 f54Var) {
        super(str);
        this.m = new ArrayList();
        this.o = f54Var;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.m.add(((xt3) it.next()).f());
            }
        }
        this.n = new ArrayList(list2);
    }

    @Override // defpackage.gt3
    public final xt3 a(f54 f54Var, List list) {
        f54 f54VarA = this.o.a();
        for (int i = 0; i < this.m.size(); i++) {
            int size = list.size();
            List list2 = this.m;
            if (i < size) {
                f54VarA.e((String) list2.get(i), f54Var.b((xt3) list.get(i)));
            } else {
                f54VarA.e((String) list2.get(i), xt3.d);
            }
        }
        for (xt3 xt3Var : this.n) {
            xt3 xt3VarB = f54VarA.b(xt3Var);
            if (xt3VarB instanceof zt3) {
                xt3VarB = f54VarA.b(xt3Var);
            }
            if (xt3VarB instanceof zs3) {
                return ((zs3) xt3VarB).a();
            }
        }
        return xt3.d;
    }

    @Override // defpackage.gt3, defpackage.xt3
    public final xt3 c() {
        return new vt3(this);
    }

    public vt3(vt3 vt3Var) {
        super(vt3Var.c);
        ArrayList arrayList = new ArrayList(vt3Var.m.size());
        this.m = arrayList;
        arrayList.addAll(vt3Var.m);
        ArrayList arrayList2 = new ArrayList(vt3Var.n.size());
        this.n = arrayList2;
        arrayList2.addAll(vt3Var.n);
        this.o = vt3Var.o;
    }
}
