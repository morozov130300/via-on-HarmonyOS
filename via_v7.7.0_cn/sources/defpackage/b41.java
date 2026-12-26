package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class b41 {
    public List a = Collections.EMPTY_LIST;
    public final Map b = new HashMap();
    public final Set c = new HashSet();

    public static List b(List list, String str) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ni niVar = (ni) it.next();
            arrayList.add(new yu2(niVar, 0, niVar.b().equals(str), false));
        }
        return arrayList;
    }

    public void a(String str) {
        ni niVar = (ni) this.b.get(str);
        HashSet hashSet = new HashSet();
        while (niVar != null && !ni.g(niVar.b()) && hashSet.add(niVar.b())) {
            this.c.remove(niVar.d());
            niVar = (ni) this.b.get(niVar.d());
        }
    }

    public void c(List list) {
        this.a = new ArrayList(list);
        int i = 0;
        while (i < list.size()) {
            oi oiVar = (oi) list.get(i);
            String strB = oiVar.a().b();
            i++;
            boolean z = i < list.size() && ((oi) list.get(i)).b() > oiVar.b();
            if (!this.b.containsKey(strB) && !z) {
                this.c.add(strB);
            }
        }
        this.b.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ni niVarA = ((oi) it.next()).a();
            this.b.put(niVarA.b(), niVarA);
        }
        this.c.retainAll(this.b.keySet());
    }

    public boolean d(String str) {
        if (!this.b.containsKey(str)) {
            return false;
        }
        if (this.c.remove(str)) {
            return true;
        }
        int iB = -1;
        for (oi oiVar : this.a) {
            if (iB >= 0) {
                if (oiVar.b() <= iB) {
                    break;
                }
                this.c.add(oiVar.a().b());
            } else if (str.equals(oiVar.a().b())) {
                iB = oiVar.b();
                this.c.add(str);
            }
        }
        return true;
    }

    public List e(String str) {
        ArrayList arrayList = new ArrayList();
        while (true) {
            int iB = -1;
            for (oi oiVar : this.a) {
                ni niVarA = oiVar.a();
                if (iB < 0 || oiVar.b() <= iB) {
                    boolean zContains = this.c.contains(niVarA.b());
                    arrayList.add(new yu2(niVarA, oiVar.b(), niVarA.b().equals(str), !zContains));
                    if (zContains) {
                        iB = oiVar.b();
                    }
                }
            }
            return arrayList;
        }
    }
}
