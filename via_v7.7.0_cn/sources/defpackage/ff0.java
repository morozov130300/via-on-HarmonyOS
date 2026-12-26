package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ff0 implements rn0 {
    public final sl0 a;
    public final HashMap b = new HashMap();

    public ff0(sl0 sl0Var) {
        this.a = sl0Var;
    }

    @Override // defpackage.rn0
    public List a() {
        return this.a.a();
    }

    @Override // defpackage.rn0
    public boolean b(rl0 rl0Var) {
        return this.a.b(rl0Var);
    }

    @Override // defpackage.rn0
    public boolean c(long j) {
        if (!this.a.o(j)) {
            return false;
        }
        List list = (List) this.b.get(Long.valueOf(j));
        if (list == null) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((uk0) it.next()).i(0L);
        }
        return true;
    }

    @Override // defpackage.rn0
    public boolean d(List list) {
        return this.a.d(list);
    }

    @Override // defpackage.rn0
    public List e(int[] iArr) {
        return this.a.e(iArr);
    }

    @Override // defpackage.rn0
    public boolean f(long j) {
        return this.a.f(j);
    }

    @Override // defpackage.rn0
    public List g(long j) {
        List listG = (List) this.b.get(Long.valueOf(j));
        if (listG == null && (listG = this.a.g(j)) != null) {
            this.b.put(Long.valueOf(j), listG);
        }
        return listG;
    }

    @Override // defpackage.rn0
    public boolean h(int[] iArr) {
        return this.a.h(iArr);
    }

    @Override // defpackage.rn0
    public boolean i(uk0 uk0Var) {
        if (!this.a.n(uk0Var.d(), uk0Var.b())) {
            return false;
        }
        List list = (List) this.b.get(Long.valueOf(uk0Var.h()));
        if (list == null) {
            return true;
        }
        for (int i = 0; i < list.size(); i++) {
            if (((uk0) list.get(i)).d() == uk0Var.d()) {
                list.set(i, uk0Var);
                return true;
            }
        }
        return true;
    }

    @Override // defpackage.rn0
    public boolean j(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.b.remove(Long.valueOf(((uk0) it.next()).h()));
        }
        return this.a.j(list);
    }

    @Override // defpackage.rn0
    public long k(rl0 rl0Var) {
        return this.a.k(rl0Var);
    }

    @Override // defpackage.rn0
    public rl0 l(long j) {
        return this.a.l(j);
    }

    @Override // defpackage.rn0
    public boolean m(long j) {
        if (!this.a.m(j)) {
            return false;
        }
        this.b.remove(Long.valueOf(j));
        return true;
    }
}
