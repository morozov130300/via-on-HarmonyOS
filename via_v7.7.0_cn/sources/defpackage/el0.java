package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class el0 {
    public final mx0 a;
    public final rn0 b;
    public final pz1 c;
    public final cc3 d;
    public final HashMap e = new HashMap();
    public final Set f = new HashSet();
    public final mc0 g = new mc0();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements Comparator {
        public a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(rl0 rl0Var, rl0 rl0Var2) {
            if (rl0Var.q() != rl0Var2.q()) {
                return rl0Var.q() > rl0Var2.q() ? 1 : -1;
            }
            if (rl0Var.b() != rl0Var2.b()) {
                return rl0Var.b() < rl0Var2.b() ? 1 : -1;
            }
            return 0;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public final class b implements Callable {
        public final rl0 c;
        public final bc3 e;

        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                b bVar = b.this;
                el0.this.h(bVar);
            }
        }

        public b(rl0 rl0Var, bc3 bc3Var) {
            this.c = rl0Var;
            this.e = bc3Var;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ol0 call() {
            try {
                return (ol0) this.e.call();
            } finally {
                el0.this.a.a().execute(new a());
            }
        }
    }

    public el0(cc3 cc3Var, mx0 mx0Var, rn0 rn0Var, pz1 pz1Var) {
        this.d = cc3Var;
        this.a = mx0Var;
        this.b = rn0Var;
        this.c = pz1Var;
    }

    public boolean c(long j) {
        if (this.e.containsKey(Long.valueOf(j))) {
            i(j);
        }
        if (this.b.l(j) == null) {
            return true;
        }
        this.b.m(j);
        this.b.f(j);
        return true;
    }

    public bc3 d(rl0 rl0Var) {
        return this.d.b(rl0Var);
    }

    public long e(rl0 rl0Var) {
        String strT = rl0Var.t();
        if (nc0.e(strT)) {
            rl0Var.T(null);
        }
        long jK = this.b.k(rl0Var);
        if (jK <= 0) {
            rl0Var.T(strT);
            return 0L;
        }
        rl0Var.H(jK);
        if (rl0Var.t() == null && strT != null) {
            this.g.a(jK, strT);
            rl0Var.T(strT);
        }
        n();
        return jK;
    }

    public boolean f() {
        return this.b.h(new int[]{90, 95});
    }

    public boolean g() {
        if (!this.f.isEmpty()) {
            return true;
        }
        Iterator it = this.e.values().iterator();
        boolean z = false;
        while (it.hasNext()) {
            int iQ = ((b) it.next()).c.q();
            if (!ql0.a(iQ) && !ql0.c(iQ) && !ql0.f(iQ)) {
                return true;
            }
            z |= !ql0.f(iQ);
        }
        if (z) {
            Iterator it2 = this.b.e(new int[]{90, 95}).iterator();
            while (it2.hasNext()) {
                if (!this.e.containsKey(Long.valueOf(((rl0) it2.next()).j()))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void h(b bVar) {
        rl0 rl0Var = bVar.c;
        long j = rl0Var.j();
        if (this.e.get(Long.valueOf(j)) != bVar) {
            return;
        }
        this.e.remove(Long.valueOf(j));
        if (this.f.remove(Long.valueOf(j))) {
            if (k(j)) {
                return;
            }
            gz2.d("DownloadQueue", "Could not restart task: " + j);
        }
        this.g.c(j);
        if (ql0.a(rl0Var.q()) || ql0.c(rl0Var.q())) {
            n();
        }
    }

    public boolean i(long j) {
        this.f.remove(Long.valueOf(j));
        b bVar = (b) this.e.get(Long.valueOf(j));
        if (bVar != null) {
            bVar.e.a();
            return true;
        }
        rl0 rl0VarL = this.b.l(j);
        if (rl0VarL != null && !ql0.a(rl0VarL.q())) {
            int iQ = rl0VarL.q();
            rl0VarL.Q(80);
            this.b.b(rl0VarL);
            this.c.b(rl0VarL, iQ, 80);
        }
        return true;
    }

    public boolean j() {
        this.f.clear();
        List<rl0> listA = this.b.a();
        ArrayList arrayList = new ArrayList();
        for (rl0 rl0Var : listA) {
            if (!this.e.containsKey(Long.valueOf(rl0Var.j())) && ql0.d(rl0Var.q())) {
                rl0Var.Q(80);
                arrayList.add(rl0Var);
            }
        }
        if (arrayList.size() > 0) {
            this.b.d(arrayList);
        }
        Iterator it = this.e.values().iterator();
        while (it.hasNext()) {
            ((b) it.next()).e.a();
        }
        return true;
    }

    public boolean k(long j) {
        b bVar = (b) this.e.get(Long.valueOf(j));
        if (bVar != null) {
            if (this.f.add(Long.valueOf(j))) {
                bVar.e.a();
            }
            return true;
        }
        rl0 rl0VarL = this.b.l(j);
        if (rl0VarL == null) {
            return false;
        }
        rl0VarL.w("ETag", null);
        rl0VarL.F(false);
        rl0VarL.x(8);
        return this.b.b(rl0VarL) && this.b.m(j) && l(j);
    }

    public boolean l(long j) {
        if (this.e.containsKey(Long.valueOf(j))) {
            return true;
        }
        rl0 rl0VarL = this.b.l(j);
        if (rl0VarL == null) {
            return false;
        }
        int iQ = rl0VarL.q();
        if (iQ != 90 && iQ != 95) {
            rl0VarL.Q(90);
            this.b.b(rl0VarL);
            this.c.b(rl0VarL, iQ, 90);
        }
        n();
        return true;
    }

    public boolean m() {
        return n() > 0;
    }

    public final int n() {
        int size = this.e.size();
        if (size >= 3) {
            return size;
        }
        List<rl0> listE = this.b.e(new int[]{95, 90});
        Collections.sort(listE, new a());
        for (rl0 rl0Var : listE) {
            if (!this.e.containsKey(Long.valueOf(rl0Var.j()))) {
                if (rl0Var.t() == null) {
                    rl0Var.T(this.g.b(rl0Var.j()));
                }
                b bVar = new b(rl0Var, this.d.a(rl0Var));
                this.e.put(Long.valueOf(rl0Var.j()), bVar);
                this.a.b().submit(bVar);
                size++;
                if (size >= 3) {
                    break;
                }
            }
        }
        return size;
    }
}
