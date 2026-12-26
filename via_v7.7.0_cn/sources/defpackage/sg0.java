package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class sg0 implements o03 {
    public final p03 a;
    public final Map b = new HashMap();
    public Map c = null;

    public sg0(p03 p03Var) {
        this.a = p03Var;
        l7.b(new Runnable() { // from class: rg0
            @Override // java.lang.Runnable
            public final void run() {
                this.c.n();
            }
        });
    }

    @Override // defpackage.o03
    public synchronized boolean a(Map map) {
        this.a.a(map);
        n();
        return map.size() > 0;
    }

    @Override // defpackage.o03
    public synchronized void b(String str) {
        if (this.b.remove(str) != null) {
            this.a.b(str);
        }
    }

    @Override // defpackage.o03
    public synchronized boolean c(String str, String str2) {
        if (str != null) {
            if (!str.isEmpty() && str2 != null && !str2.isEmpty() && !str.equals(str2) && !this.b.containsKey(str2)) {
                g03 g03Var = (g03) this.b.get(str);
                if (g03Var != null && this.a.c(str, str2)) {
                    this.b.remove(str);
                    this.b.put(str2, g03Var);
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    @Override // defpackage.o03
    public synchronized void d(List list) {
        this.a.d(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.b.remove((String) it.next());
        }
    }

    @Override // defpackage.o03
    public synchronized void e(String str, g03 g03Var) {
        if (str != null) {
            if (!str.isEmpty() && g03Var != null && !g03Var.r()) {
                this.b.put(str, g03Var);
                this.a.f(str, g03Var);
            }
        }
    }

    @Override // defpackage.o03
    public synchronized g03 f(String str, boolean z) {
        Map map;
        if (str != null) {
            if (!str.isEmpty()) {
                g03 g03Var = (g03) this.b.get(str);
                if (!z && (map = this.c) != null) {
                    ec3 ec3Var = (ec3) map.get(str);
                    if (ec3Var == null) {
                        return g03Var;
                    }
                    if (!ec3Var.c() && ec3Var.b() != null) {
                        int iA = ec3Var.a();
                        if (iA != 0) {
                            return iA != 1 ? g03Var : q03.a(g03Var, ec3Var.b());
                        }
                        return ec3Var.b();
                    }
                    l(str);
                    return g03Var;
                }
                return g03Var;
            }
        }
        return null;
    }

    @Override // defpackage.o03
    public g03 g(String str) {
        return f(str, false);
    }

    @Override // defpackage.o03
    public void h(String str, ec3 ec3Var) {
        if (str == null || str.isEmpty() || ec3Var == null || ec3Var.b() == null || ec3Var.c()) {
            return;
        }
        Map map = this.c;
        if (map == null) {
            map = new HashMap();
            this.c = map;
        }
        map.put(str, ec3Var);
    }

    @Override // defpackage.o03
    public synchronized Map i() {
        n();
        return new HashMap(this.b);
    }

    @Override // defpackage.o03
    public xt1 j(String str) {
        g03 g03VarF = f(str, false);
        return g03VarF == null ? new xt1() : q03.c(g03VarF);
    }

    @Override // defpackage.o03
    public synchronized List k() {
        ArrayList arrayList;
        arrayList = new ArrayList(this.b.keySet());
        Collections.sort(arrayList);
        return arrayList;
    }

    @Override // defpackage.o03
    public void l(String str) {
        if (this.c == null || str == null || str.isEmpty()) {
            return;
        }
        this.c.remove(str);
        if (this.c.isEmpty()) {
            this.c = null;
        }
    }

    public final synchronized void n() {
        this.b.clear();
        this.b.putAll(this.a.e());
    }
}
