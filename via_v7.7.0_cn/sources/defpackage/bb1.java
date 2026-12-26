package defpackage;

import android.util.Pair;
import com.tuyafeng.blocker.utils.FilterUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class bb1 implements iv0 {
    public static final String d = "bb1";
    public final Map a = new HashMap();
    public Map b = null;
    public int c;

    public bb1(int i) {
        this.c = i;
    }

    @Override // defpackage.iv0
    public void a() {
        if (this.b != null) {
            return;
        }
        this.b = new HashMap();
        if (this.a.isEmpty()) {
            return;
        }
        for (Map.Entry entry : this.a.entrySet()) {
            this.b.put(entry.getKey(), new HashSet(Arrays.asList((Object[]) entry.getValue())));
        }
        this.a.clear();
    }

    @Override // defpackage.iv0
    public void b(hv0 hv0Var) {
        if (!hv0Var.c(1) || this.c >= 105) {
            if (hv0Var.b() == null || hv0Var.b().length == 0) {
                k(hv0Var.a());
                return;
            }
            for (String str : hv0Var.b()) {
                if (str != null && str.length() > 2) {
                    j(hv0Var.a(), str);
                }
            }
        }
    }

    @Override // defpackage.iv0
    public void c() {
        Map map = this.b;
        if (map == null) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            this.a.put(entry.getKey(), ((Set) entry.getValue()).toArray(new String[0]));
        }
        this.b.clear();
        this.b = null;
        de.a(d, "load element filter done, total size: " + n());
    }

    @Override // defpackage.iv0
    public String d(String str) {
        Set setF = f(str);
        if (setF == null || setF.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        int size = setF.size();
        Iterator it = setF.iterator();
        int i = 0;
        while (it.hasNext()) {
            i++;
            sb.append((String) it.next());
            if (i % 100 == 0 || i == size) {
                sb.append("{display:none!important}\n");
            } else {
                sb.append(',');
            }
        }
        return sb.toString();
    }

    @Override // defpackage.iv0
    public void e(hv0 hv0Var) {
        if (hv0Var.b() == null || hv0Var.b().length == 0) {
            m(hv0Var.a());
            return;
        }
        for (String str : hv0Var.b()) {
            if (str == null || str.length() <= 2) {
                return;
            }
            l(hv0Var.a(), str);
        }
    }

    public final Set f(String str) {
        Pair pairH = h(str);
        if (pairH == null) {
            return null;
        }
        Object obj = pairH.first;
        Object obj2 = pairH.second;
        if (obj == null) {
            return (Set) obj2;
        }
        if (obj2 == null) {
            return (Set) obj;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll((Collection) pairH.first);
        linkedHashSet.addAll((Collection) pairH.second);
        return linkedHashSet;
    }

    public final String[] g(String str) {
        return (String[]) this.a.get(str);
    }

    public final Pair h(String str) {
        String[] strArrG = g(str);
        String strM = FilterUtils.m(str);
        String[] strArrG2 = !str.equals(strM) ? g(strM) : null;
        String[] strArrI = i();
        if ((strArrG == null || strArrG.length == 0) && ((strArrG2 == null || strArrG2.length == 0) && (strArrI == null || strArrI.length == 0))) {
            return null;
        }
        String[] strArrG3 = g("~".concat(str));
        String[] strArrG4 = str.equals(strM) ? null : g("~" + strM);
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        if (strArrG != null) {
            hashSet2.addAll(Arrays.asList(strArrG));
        }
        if (strArrG2 != null) {
            hashSet2.addAll(Arrays.asList(strArrG2));
        }
        if (strArrI != null) {
            hashSet.addAll(Arrays.asList(strArrI));
        }
        if (strArrG3 != null) {
            for (String str2 : strArrG3) {
                hashSet2.remove(str2);
                hashSet.remove(str2);
            }
        }
        if (strArrG4 != null) {
            for (String str3 : strArrG4) {
                hashSet2.remove(str3);
                hashSet.remove(str3);
            }
        }
        if (hashSet2.isEmpty()) {
            hashSet2 = null;
        }
        if (hashSet.isEmpty()) {
            hashSet = null;
        }
        if (hashSet2 == null && hashSet == null) {
            return null;
        }
        return new Pair(hashSet2, hashSet);
    }

    public final String[] i() {
        return g("");
    }

    public final void j(String str, String str2) {
        Set hashSet;
        if (str == null || str.isEmpty()) {
            return;
        }
        if (str2 == null) {
            str2 = "";
        }
        Map map = this.b;
        if (map != null) {
            hashSet = (Set) map.get(str2);
            if (hashSet == null) {
                hashSet = new HashSet();
                this.b.put(str2, hashSet);
            }
        } else {
            String[] strArr = (String[]) this.a.get(str2);
            hashSet = new HashSet(strArr == null ? new ArrayList() : Arrays.asList(strArr));
        }
        hashSet.add(str);
        if (this.b == null) {
            this.a.put(str2, hashSet.toArray(new String[0]));
        }
    }

    public final void k(String str) {
        j(str, "");
    }

    public final void l(String str, String str2) {
        Set hashSet;
        if (str == null || str.isEmpty()) {
            return;
        }
        if (str2 == null) {
            str2 = "";
        }
        Map map = this.b;
        if (map != null) {
            hashSet = (Set) map.get(str2);
            if (hashSet == null) {
                return;
            }
        } else {
            String[] strArr = (String[]) this.a.get(str2);
            if (strArr == null) {
                return;
            } else {
                hashSet = new HashSet(Arrays.asList(strArr));
            }
        }
        hashSet.remove(str);
        boolean zIsEmpty = hashSet.isEmpty();
        Map map2 = this.b;
        if (!zIsEmpty) {
            if (map2 == null) {
                this.a.put(str2, hashSet.toArray(new String[0]));
            }
        } else if (map2 != null) {
            map2.remove(str2);
        } else {
            this.a.remove(str2);
        }
    }

    public final void m(String str) {
        l(str, "");
    }

    public int n() {
        return this.a.size();
    }
}
