package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class vw1 {
    public final List a = new ArrayList();
    public List b = null;

    public void a(int i, Object obj) {
        this.a.add(i, obj);
        g(i, obj);
    }

    public void b(om1 om1Var) {
        if (om1Var == null) {
            return;
        }
        List arrayList = this.b;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.b = arrayList;
        }
        arrayList.add(om1Var);
    }

    public Object c(int i) {
        return this.a.get(i);
    }

    public List d() {
        return this.a;
    }

    public boolean e() {
        return this.a.isEmpty();
    }

    public final void f() {
        List list = this.b;
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((om1) it.next()).c(this.a);
        }
    }

    public final void g(int i, Object obj) {
        List list = this.b;
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((om1) it.next()).a(i, obj);
        }
    }

    public final void h(int i, Object obj) {
        List list = this.b;
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((om1) it.next()).d(i, obj);
        }
    }

    public final void i(int i, Object obj, Object obj2) {
        List list = this.b;
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((om1) it.next()).b(i, obj, obj2);
        }
    }

    public void j(int i) {
        h(i, this.a.remove(i));
    }

    public void k(int i, Object obj, Object obj2) {
        this.a.set(i, obj);
        i(i, obj, obj2);
    }

    public void l(List list) {
        this.a.clear();
        if (list != null) {
            this.a.addAll(list);
        }
        f();
    }

    public int m() {
        return this.a.size();
    }
}
