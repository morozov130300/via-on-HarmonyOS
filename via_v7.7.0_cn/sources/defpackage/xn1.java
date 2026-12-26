package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class xn1 implements vs2 {
    public final lk a;
    public final cj b;
    public List c = null;

    public xn1(lk lkVar, cj cjVar) {
        this.a = lkVar;
        this.b = cjVar;
    }

    @Override // defpackage.vs2
    public List a(String str, int i, int i2) {
        if (i <= 0 || str == null || str.isEmpty() || (i2 & 15) == 0) {
            return null;
        }
        List listA = ws2.a((i2 & 4) == 4 ? d(str, i) : null, (i2 & 1) == 1 ? c(this.a.l(str, i), 1) : null, (i2 & 2) == 2 ? b(this.b.C(str, "", i), 2) : null, (i2 & 8) == 8 ? c(this.a.j(str, i), 8) : null);
        if (listA != null && listA.size() > 1) {
            HashSet hashSet = new HashSet();
            Iterator it = listA.iterator();
            while (it.hasNext()) {
                String strE = ((os2) it.next()).e();
                if (strE != null && !strE.isEmpty()) {
                    if (hashSet.contains(strE)) {
                        it.remove();
                    } else {
                        hashSet.add(strE);
                    }
                }
            }
        }
        return listA;
    }

    public final List b(List list, int i) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wi wiVar = (wi) it.next();
            arrayList.add(os2.f(wiVar.g(), wiVar.e(), i));
        }
        return arrayList;
    }

    public final List c(List list, int i) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            xc1 xc1Var = (xc1) it.next();
            arrayList.add(os2.f(xc1Var.g(), xc1Var.e(), i));
        }
        return arrayList;
    }

    public final List d(String str, int i) {
        List list;
        if (i <= 0 || (list = this.c) == null || list.isEmpty() || str == null || str.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        boolean z = sj3.a.u(str) && str.length() > str.indexOf("://") + 3;
        for (xc1 xc1Var : this.c) {
            String strG = xc1Var.g();
            if (sj3.a.u(strG)) {
                int iIndexOf = z ? 0 : strG.indexOf("://") + 3;
                if (xc1Var.e().contains(str) || strG.indexOf(str, iIndexOf) >= 0) {
                    arrayList.add(os2.i(xc1Var.c(), strG, xc1Var.e()));
                    if (arrayList.size() >= i) {
                        break;
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public void e(List list) {
        this.c = list;
    }
}
