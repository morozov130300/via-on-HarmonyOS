package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class qe0 implements cj {
    public final dj a;
    public final Map b = new HashMap();
    public boolean c;

    public qe0(dj djVar) {
        this.a = djVar;
    }

    @Override // defpackage.cj
    public Map A(String... strArr) {
        Map mapY = this.a.y(strArr);
        Map mapA = this.a.A(strArr);
        if (mapY.isEmpty()) {
            return mapA;
        }
        if (!mapA.isEmpty()) {
            for (Map.Entry entry : mapA.entrySet()) {
                String str = (String) entry.getKey();
                Integer num = (Integer) mapY.get(str);
                mapY.put(str, Integer.valueOf(num == null ? ((Integer) entry.getValue()).intValue() : ((Integer) entry.getValue()).intValue() + num.intValue()));
            }
        }
        return mapY;
    }

    @Override // defpackage.cj
    public int B(m22 m22Var) {
        if (m22Var == null) {
            return -1;
        }
        mi.d(m22Var, j(), ni.r());
        int iZ = this.a.z((List) m22Var.a, (List) m22Var.b);
        if (iZ > 0) {
            for (ni niVar : (List) m22Var.a) {
                this.b.put(niVar.b(), niVar);
            }
        }
        return iZ;
    }

    @Override // defpackage.cj
    public List C(String str, String str2, int i) {
        if (str2 == null) {
            return Collections.EMPTY_LIST;
        }
        if (ni.g(str2)) {
            return this.a.C(str, null, i);
        }
        List listD = D(str2);
        if (listD.size() <= 0) {
            return Collections.EMPTY_LIST;
        }
        String[] strArr = new String[listD.size()];
        int size = listD.size();
        for (int i2 = 0; i2 < size; i2++) {
            strArr[i2] = ((ni) listD.get(i2)).b();
        }
        return this.a.C(str, strArr, i);
    }

    public final List D(String str) {
        List listJ = j();
        if (str == null || listJ.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        ni niVarD = d(str);
        if (niVarD == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(niVarD);
        int i = 0;
        for (int size = arrayList.size(); i < size; size = arrayList.size()) {
            ni niVar = (ni) arrayList.get(i);
            i++;
            for (int size2 = listJ.size() - 1; size2 >= 0; size2--) {
                ni niVar2 = (ni) listJ.get(size2);
                if (niVar2.d().equals(niVar.b())) {
                    arrayList.add(i, niVar2);
                    listJ.remove(size2);
                }
            }
        }
        return arrayList;
    }

    @Override // defpackage.cj
    public wi a(String str) {
        if (str == null) {
            return null;
        }
        return this.a.a(str);
    }

    @Override // defpackage.cj
    public boolean b(String... strArr) {
        return strArr != null && strArr.length > 0 && this.a.b(strArr);
    }

    @Override // defpackage.cj
    public boolean c(List list) {
        return list != null && list.size() > 0 && this.a.c(list);
    }

    @Override // defpackage.cj
    public ni d(String str) {
        if (str == null) {
            return null;
        }
        ni niVarD = (ni) this.b.get(str);
        if (niVarD == null && (niVarD = this.a.d(str)) != null) {
            this.b.put(str, niVarD);
        }
        return niVarD;
    }

    @Override // defpackage.cj
    public boolean e(wi wiVar) {
        return wiVar != null && this.a.e(wiVar);
    }

    @Override // defpackage.cj
    public boolean f(List list) {
        if (list == null || list.size() <= 0 || !this.a.f(list)) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ni niVar = (ni) it.next();
            this.b.put(niVar.b(), niVar);
        }
        return true;
    }

    @Override // defpackage.cj
    public int g(String str) {
        return this.a.g(str);
    }

    @Override // defpackage.cj
    public ni h(String str) {
        ni niVar = null;
        if (f53.f(str)) {
            return null;
        }
        for (ni niVar2 : this.b.values()) {
            if (str.equalsIgnoreCase(niVar2.e())) {
                niVar = niVar2;
                break;
            }
        }
        if (niVar != null) {
            return niVar;
        }
        ni niVarH = this.a.h(str);
        if (niVarH != null) {
            this.b.put(niVarH.b(), niVarH);
        }
        return niVarH;
    }

    @Override // defpackage.cj
    public boolean i(String str, ni niVar) {
        if (str == null || niVar == null || !this.a.i(str, niVar)) {
            return false;
        }
        this.b.put(str, niVar);
        return true;
    }

    @Override // defpackage.cj
    public List j() {
        if (this.c) {
            return new ArrayList(this.b.values());
        }
        this.c = true;
        List<ni> listJ = this.a.j();
        for (ni niVar : listJ) {
            this.b.put(niVar.b(), niVar);
        }
        return listJ;
    }

    @Override // defpackage.cj
    public boolean k(ni niVar) {
        if (niVar == null || !this.a.k(niVar)) {
            return false;
        }
        this.b.put(niVar.b(), niVar);
        return true;
    }

    @Override // defpackage.cj
    public boolean l() {
        if (!this.a.l()) {
            return false;
        }
        this.c = true;
        this.b.clear();
        return true;
    }

    @Override // defpackage.cj
    public int m(String str) {
        if (str == null) {
            return 0;
        }
        return this.a.m(str);
    }

    @Override // defpackage.cj
    public void n(m22 m22Var, m22 m22Var2, String str, String str2) {
        this.a.n(m22Var, m22Var2, str, str2);
        this.b.clear();
        this.c = false;
    }

    @Override // defpackage.cj
    public List o(String str) {
        return str == null ? Collections.EMPTY_LIST : this.a.o(str);
    }

    @Override // defpackage.cj
    public m22 p() {
        return this.a.p();
    }

    @Override // defpackage.cj
    public boolean q(String... strArr) {
        if (strArr != null && strArr.length != 0) {
            HashSet hashSet = new HashSet();
            for (String str : strArr) {
                Iterator it = D(str).iterator();
                while (it.hasNext()) {
                    hashSet.add(((ni) it.next()).b());
                }
            }
            String[] strArr2 = (String[]) hashSet.toArray(new String[0]);
            if (this.a.q(strArr2)) {
                this.a.D(strArr2);
                for (String str2 : strArr2) {
                    this.b.remove(str2);
                }
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.cj
    public boolean r(String str, String str2) {
        return this.a.r(str, str2);
    }

    @Override // defpackage.cj
    public boolean s(String str, wi wiVar) {
        return (str == null || wiVar == null || !this.a.s(str, wiVar)) ? false : true;
    }

    @Override // defpackage.cj
    public boolean t(String str) {
        return str != null && this.a.t(str);
    }

    @Override // defpackage.cj
    public wi u(String str) {
        if (str == null) {
            return null;
        }
        return this.a.u(str);
    }

    @Override // defpackage.cj
    public List v(String str) {
        if (str == null) {
            return Collections.EMPTY_LIST;
        }
        if (!this.c) {
            List<ni> listV = this.a.v(str);
            for (ni niVar : listV) {
                this.b.put(niVar.b(), niVar);
            }
            return listV;
        }
        ArrayList arrayList = new ArrayList();
        for (ni niVar2 : this.b.values()) {
            if (str.equals(niVar2.d())) {
                arrayList.add(niVar2);
            }
        }
        return arrayList;
    }

    @Override // defpackage.cj
    public List w() {
        return this.a.w();
    }

    @Override // defpackage.cj
    public boolean x() {
        return this.a.x();
    }

    @Override // defpackage.cj
    public List y(String str, String str2, int i) {
        if (str2 == null) {
            return Collections.EMPTY_LIST;
        }
        if (ni.g(str2)) {
            return this.a.B(str, null, i);
        }
        List listD = D(str2);
        if (listD.size() <= 1) {
            return Collections.EMPTY_LIST;
        }
        String[] strArr = new String[listD.size()];
        int size = listD.size();
        for (int i2 = 0; i2 < size; i2++) {
            strArr[i2] = ((ni) listD.get(i2)).b();
        }
        return this.a.B(str, strArr, i);
    }

    @Override // defpackage.cj
    public boolean z(String str) {
        if (str == null) {
            return false;
        }
        if (!this.c || this.b.containsKey(str)) {
            return q(str);
        }
        return false;
    }
}
