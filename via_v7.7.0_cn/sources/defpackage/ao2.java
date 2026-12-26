package defpackage;

import android.util.Pair;
import androidx.lifecycle.LiveData;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import mark.via.common.rx.AutoDisposeViewModel;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ao2 extends AutoDisposeViewModel {
    public final tl2 f;
    public int g;
    public tq2 h;
    public int i;
    public int l;
    public int o;
    public final List j = new ArrayList();
    public final List k = new ArrayList();
    public final List m = new ArrayList();
    public final List n = new ArrayList();
    public final List p = new ArrayList();
    public final List q = new ArrayList();
    public final List r = new ArrayList();
    public final List s = new ArrayList();
    public final xz2 t = new xz2();
    public final qv2 u = new qv2();
    public final qv2 v = new qv2();

    public ao2(jb3 jb3Var) {
        this.f = jb3Var.b();
    }

    public static /* synthetic */ void m(ao2 ao2Var, tq2 tq2Var) {
        ao2Var.getClass();
        if (tq2Var != null) {
            ao2Var.I(tq2Var.e());
        }
    }

    public static /* synthetic */ Pair p(ao2 ao2Var, int i, List list, List list2) {
        br2 br2VarF = ao2Var.f.f(i);
        if (br2VarF != null) {
            if (br2VarF.e() != null) {
                ao2Var.K(Arrays.asList(br2VarF.e()), list);
            }
            ao2Var.K(br2VarF.f().values(), list2);
        }
        return Pair.create(Pair.create(ao2Var.f.j(i), br2VarF), Pair.create(ao2Var.f.m(i), ao2Var.f.o(i)));
    }

    public static /* synthetic */ void q(ao2 ao2Var, List list, List list2, Pair pair) {
        ao2Var.getClass();
        Pair pair2 = (Pair) pair.first;
        ao2Var.h = (tq2) pair2.first;
        br2 br2Var = (br2) pair2.second;
        ao2Var.o = br2Var == null ? 0 : br2Var.a();
        ao2Var.r.clear();
        ao2Var.r.addAll(list);
        ao2Var.s.clear();
        ao2Var.s.addAll(list2);
        Pair pair3 = (Pair) pair.second;
        ao2Var.k.clear();
        ao2Var.j.clear();
        ao2Var.n.clear();
        ao2Var.m.clear();
        Object obj = pair3.first;
        if (obj != null) {
            ao2Var.i = ((ir2) obj).f();
            ao2Var.k.addAll(jt1.b(((ir2) pair3.first).e(), ((ir2) pair3.first).d()));
            ao2Var.j.addAll(jt1.b(((ir2) pair3.first).b(), ((ir2) pair3.first).c()));
        }
        Object obj2 = pair3.second;
        if (obj2 != null) {
            ao2Var.l = ((ir2) obj2).f();
            ao2Var.n.addAll(jt1.b(((ir2) pair3.second).e(), ((ir2) pair3.second).d()));
            ao2Var.m.addAll(jt1.b(((ir2) pair3.second).b(), ((ir2) pair3.second).c()));
        }
        ao2Var.M();
        ao2Var.L();
    }

    public static /* synthetic */ void r(ao2 ao2Var, int i, List list) {
        ao2Var.getClass();
        List listSubList = list.subList(0, i);
        List listSubList2 = list.subList(i, list.size());
        if (ao2Var.r.equals(listSubList) && ao2Var.s.equals(listSubList2)) {
            return;
        }
        ao2Var.r.clear();
        ao2Var.r.addAll(listSubList);
        ao2Var.s.clear();
        ao2Var.s.addAll(listSubList2);
        ao2Var.v();
    }

    public static /* synthetic */ void t(ao2 ao2Var, Boolean bool) {
        ao2Var.getClass();
        if (bool.booleanValue()) {
            ao2Var.L();
        }
    }

    public List A() {
        return Collections.unmodifiableList(this.p);
    }

    public List B() {
        return Collections.unmodifiableList(this.r);
    }

    public List C() {
        return Collections.unmodifiableList(this.s);
    }

    public int D() {
        return this.i;
    }

    public tq2 E() {
        return this.h;
    }

    public nz2 F() {
        final long j = this.o;
        final List listY = y();
        return nz2.k(new Callable() { // from class: wn2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Long.valueOf(j + yl2.c(listY));
            }
        }).r(tk2.c());
    }

    public LiveData G() {
        return this.t;
    }

    public int H() {
        return this.l;
    }

    public void I(final int i) {
        this.v.a(null);
        this.g = i;
        final ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        this.u.a(((c03) nz2.k(new Callable() { // from class: tn2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ao2.p(this.c, i, arrayList, arrayList2);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.c(this))).a(new l20() { // from class: un2
            @Override // defpackage.l20
            public final void accept(Object obj) {
                ao2.q(this.c, arrayList, arrayList2, (Pair) obj);
            }
        }, new qx2()));
    }

    public void J(final String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        this.v.a(null);
        this.u.a(((as1) pr1.i(new Callable() { // from class: rn2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.c.f.r(str);
            }
        }).o(tk2.c()).l(j4.b()).q(ji2.c(this))).a(new l20() { // from class: sn2
            @Override // defpackage.l20
            public final void accept(Object obj) {
                ao2.m(this.c, (tq2) obj);
            }
        }, new qx2()));
    }

    public final void K(Iterable iterable, List list) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            list.add(yl2.a(str, this.f.y(str)));
        }
        Collections.sort(list, new Comparator() { // from class: vn2
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((yl2) obj).d().compareTo(((yl2) obj2).d());
            }
        });
    }

    public final void L() {
        if (this.r.isEmpty() && this.s.isEmpty()) {
            return;
        }
        final int size = this.r.size();
        this.v.a(((ax1) dm2.c(y()).E(j4.b()).N(ji2.c(this))).a(new l20() { // from class: xn2
            @Override // defpackage.l20
            public final void accept(Object obj) {
                ao2.r(this.c, size, (List) obj);
            }
        }, new qx2()));
    }

    public final void M() {
        this.p.clear();
        this.q.clear();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (String str : this.j) {
            if (!this.n.contains(str) && !hashSet.contains(str)) {
                hashSet.add(str);
                this.q.add(new rq2(str, false, false));
            }
        }
        for (String str2 : this.m) {
            if (!hashSet.contains(str2)) {
                hashSet.add(str2);
                this.q.add(new rq2(str2, false, true));
            }
        }
        for (String str3 : this.k) {
            if (!hashSet.contains(str3) && !hashSet2.contains(str3)) {
                hashSet2.add(str3);
                this.p.add(new rq2(str3, true, false));
            }
        }
        for (String str4 : this.n) {
            if (!hashSet2.contains(str4)) {
                hashSet2.add(str4);
                this.p.add(new rq2(str4, true, true));
            }
        }
        v();
    }

    public void N() {
        this.n.clear();
        this.m.clear();
        this.l = 0;
        Q();
        M();
    }

    public void O(int i) {
        this.l = i;
        Q();
        v();
    }

    public void P(rq2 rq2Var, String str) {
        if (str != null) {
            String strTrim = str.trim();
            if (strTrim.isEmpty() || strTrim.equals(rq2Var.a())) {
                return;
            }
            if (rq2Var.c()) {
                this.n.remove(rq2Var.a());
                u(strTrim, true);
            } else {
                this.m.remove(rq2Var.a());
                u(strTrim, false);
            }
        }
    }

    public final void Q() {
        ir2 ir2Var = new ir2();
        int i = this.l;
        if (i != this.i && i != 0) {
            ir2Var.k(i);
        }
        if (!this.n.isEmpty()) {
            ir2Var.j(jt1.d(this.n));
        }
        if (!this.m.isEmpty()) {
            ir2Var.g(jt1.d(this.m));
        }
        this.f.q(this.g, ir2Var);
    }

    public void u(String str, boolean z) {
        if (str != null) {
            String strTrim = str.trim();
            if (strTrim.isEmpty()) {
                return;
            }
            if (z) {
                if (this.n.contains(strTrim)) {
                    return;
                }
                this.m.remove(strTrim);
                if (!this.k.contains(strTrim)) {
                    this.n.add(strTrim);
                }
            } else {
                if (this.m.contains(strTrim)) {
                    return;
                }
                this.n.remove(strTrim);
                if (!this.j.contains(strTrim)) {
                    this.m.add(strTrim);
                }
            }
            Q();
            M();
        }
    }

    public final void v() {
        this.t.o();
    }

    public void w(rq2 rq2Var) {
        if (!rq2Var.b()) {
            u(rq2Var.a(), !rq2Var.c());
            return;
        }
        if (rq2Var.c() && this.n.contains(rq2Var.a())) {
            this.n.remove(rq2Var.a());
        } else if (rq2Var.c() || !this.m.contains(rq2Var.a())) {
            return;
        } else {
            this.m.remove(rq2Var.a());
        }
        Q();
        M();
    }

    public nz2 x(final String str) {
        return nz2.k(new Callable() { // from class: yn2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Boolean.valueOf(this.c.f.x(str));
            }
        }).r(tk2.c()).n(j4.b()).f(new l20() { // from class: zn2
            @Override // defpackage.l20
            public final void accept(Object obj) {
                ao2.t(this.c, (Boolean) obj);
            }
        });
    }

    public final List y() {
        ArrayList arrayList = new ArrayList(this.r);
        arrayList.addAll(this.s);
        return arrayList;
    }

    public List z() {
        return Collections.unmodifiableList(this.q);
    }
}
