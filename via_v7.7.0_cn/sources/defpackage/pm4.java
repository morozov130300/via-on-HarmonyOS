package defpackage;

import com.google.android.gms.internal.measurement.m;
import com.google.android.gms.internal.measurement.n;
import com.google.android.gms.internal.measurement.v;
import com.google.android.gms.internal.measurement.w;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class pm4 {
    public String a;
    public boolean b;
    public v c;
    public BitSet d;
    public BitSet e;
    public Map f;
    public Map g;
    public final /* synthetic */ fs3 h;

    public /* synthetic */ pm4(fs3 fs3Var, String str, v vVar, BitSet bitSet, BitSet bitSet2, Map map, Map map2, km4 km4Var) {
        this.h = fs3Var;
        this.a = str;
        this.d = bitSet;
        this.e = bitSet2;
        this.f = map;
        this.g = new w6();
        for (Integer num : map2.keySet()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((Long) map2.get(num));
            this.g.put(num, arrayList);
        }
        this.b = false;
        this.c = vVar;
    }

    public final m a(int i) {
        ArrayList arrayList;
        List list;
        n44 n44VarE = m.E();
        n44VarE.s(i);
        n44VarE.u(this.b);
        v vVar = this.c;
        if (vVar != null) {
            n44VarE.v(vVar);
        }
        w54 w54VarH = v.H();
        w54VarH.t(mf4.J(this.d));
        w54VarH.v(mf4.J(this.e));
        Map map = this.f;
        if (map == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(map.size());
            for (Integer num : this.f.keySet()) {
                int iIntValue = num.intValue();
                Long l = (Long) this.f.get(num);
                if (l != null) {
                    q44 q44VarF = n.F();
                    q44VarF.t(iIntValue);
                    q44VarF.s(l.longValue());
                    arrayList2.add((n) q44VarF.o());
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList != null) {
            w54VarH.s(arrayList);
        }
        Map map2 = this.g;
        if (map2 == null) {
            list = Collections.EMPTY_LIST;
        } else {
            ArrayList arrayList3 = new ArrayList(map2.size());
            for (Integer num2 : this.g.keySet()) {
                z54 z54VarG = w.G();
                z54VarG.t(num2.intValue());
                List list2 = (List) this.g.get(num2);
                if (list2 != null) {
                    Collections.sort(list2);
                    z54VarG.s(list2);
                }
                arrayList3.add((w) z54VarG.o());
            }
            list = arrayList3;
        }
        w54VarH.u(list);
        n44VarE.t(w54VarH);
        return (m) n44VarE.o();
    }

    public final void c(fn4 fn4Var) {
        int iA = fn4Var.a();
        if (fn4Var.c != null) {
            this.e.set(iA, true);
        }
        Boolean bool = fn4Var.d;
        if (bool != null) {
            this.d.set(iA, bool.booleanValue());
        }
        if (fn4Var.e != null) {
            Map map = this.f;
            Integer numValueOf = Integer.valueOf(iA);
            Long l = (Long) map.get(numValueOf);
            long jLongValue = fn4Var.e.longValue() / 1000;
            if (l == null || jLongValue > l.longValue()) {
                this.f.put(numValueOf, Long.valueOf(jLongValue));
            }
        }
        if (fn4Var.f != null) {
            Map map2 = this.g;
            Integer numValueOf2 = Integer.valueOf(iA);
            List arrayList = (List) map2.get(numValueOf2);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.g.put(numValueOf2, arrayList);
            }
            if (fn4Var.c()) {
                arrayList.clear();
            }
            wi4.b();
            at3 at3VarZ = this.h.a.z();
            String str = this.a;
            y14 y14Var = a24.a0;
            if (at3VarZ.B(str, y14Var) && fn4Var.b()) {
                arrayList.clear();
            }
            wi4.b();
            boolean zB = this.h.a.z().B(this.a, y14Var);
            Long l2 = fn4Var.f;
            if (!zB) {
                arrayList.add(Long.valueOf(l2.longValue() / 1000));
                return;
            }
            Long lValueOf = Long.valueOf(l2.longValue() / 1000);
            if (arrayList.contains(lValueOf)) {
                return;
            }
            arrayList.add(lValueOf);
        }
    }

    public /* synthetic */ pm4(fs3 fs3Var, String str, km4 km4Var) {
        this.h = fs3Var;
        this.a = str;
        this.b = true;
        this.d = new BitSet();
        this.e = new BitSet();
        this.f = new w6();
        this.g = new w6();
    }
}
