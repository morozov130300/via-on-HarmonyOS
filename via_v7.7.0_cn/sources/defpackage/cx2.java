package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import mark.via.syncing.a;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class cx2 {
    public static List a(Context context) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(t91.b4(context));
        arrayList.addAll(a.r3(context));
        arrayList.addAll(hk3.o3(context));
        arrayList.addAll(e2.g3(context));
        arrayList.addAll(d73.C3(context));
        arrayList.addAll(p23.i3(context));
        arrayList.addAll(xc3.m3(context));
        arrayList.addAll(qk3.o3(context));
        arrayList.addAll(ui0.n3(context));
        arrayList.addAll(gg1.o3(context));
        arrayList.addAll(ti1.n3(context));
        arrayList.addAll(c30.e3(context));
        arrayList.addAll(z72.e3(context));
        arrayList.addAll(s2.n3(context));
        arrayList.addAll(py.n3(context));
        arrayList.addAll(g02.n3(context));
        arrayList.addAll(bp1.n3(context));
        arrayList.addAll(ow.n3(context));
        arrayList.addAll(xs1.n3(context));
        arrayList.addAll(a22.n3(context));
        arrayList.addAll(ma1.n3(context));
        arrayList.addAll(v42.o3(context));
        arrayList.addAll(ou1.g3(context));
        arrayList.addAll(pe2.i3(context));
        arrayList.addAll(df3.m3(context));
        arrayList.addAll(kr0.o3(context));
        arrayList.addAll(or0.f3(context));
        arrayList.addAll(ms2.h3(context));
        arrayList.addAll(mt2.n3(context));
        arrayList.addAll(p60.g3(context));
        arrayList.addAll(z02.l3(context));
        arrayList.addAll(km3.d3(context));
        arrayList.addAll(za0.r3(context));
        arrayList.addAll(xp1.f3(context));
        arrayList.addAll(tr2.X2(context));
        arrayList.addAll(ja.f3(context));
        arrayList.addAll(fz0.X2(context));
        arrayList.addAll(qw2.Z2(context));
        arrayList.addAll(x82.d3(context));
        arrayList.addAll(a3.f3(context));
        arrayList.addAll(qq2.Y3(context));
        if (sg1.j().s().e()) {
            arrayList.addAll(by0.d3(context));
        }
        arrayList.addAll(m.f3(context));
        arrayList.addAll(od0.m3(context));
        return b(arrayList);
    }

    public static List b(List list) {
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            bx2 bx2Var = (bx2) it.next();
            if (hashSet.add(bx2Var.b())) {
                arrayList.add(bx2Var);
            }
        }
        return arrayList;
    }
}
