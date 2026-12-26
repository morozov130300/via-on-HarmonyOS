package androidx.recyclerview.widget;

import defpackage.aq1;
import defpackage.py1;
import defpackage.w72;
import defpackage.x72;
import defpackage.yy2;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class t {
    public final yy2 a = new yy2();
    public final aq1 b = new aq1();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class a {
        public static w72 d = new x72(20);
        public int a;
        public RecyclerView.l.c b;
        public RecyclerView.l.c c;

        public static void a() {
            while (d.b() != null) {
            }
        }

        public static a b() {
            a aVar = (a) d.b();
            return aVar == null ? new a() : aVar;
        }

        public static void c(a aVar) {
            aVar.a = 0;
            aVar.b = null;
            aVar.c = null;
            d.a(aVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface b {
        void a(RecyclerView.d0 d0Var);

        void b(RecyclerView.d0 d0Var, RecyclerView.l.c cVar, RecyclerView.l.c cVar2);

        void c(RecyclerView.d0 d0Var, RecyclerView.l.c cVar, RecyclerView.l.c cVar2);

        void d(RecyclerView.d0 d0Var, RecyclerView.l.c cVar, RecyclerView.l.c cVar2);
    }

    public void a(RecyclerView.d0 d0Var, RecyclerView.l.c cVar) {
        a aVarB = (a) this.a.get(d0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.a.put(d0Var, aVarB);
        }
        aVarB.a |= 2;
        aVarB.b = cVar;
    }

    public void b(RecyclerView.d0 d0Var) {
        a aVarB = (a) this.a.get(d0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.a.put(d0Var, aVarB);
        }
        aVarB.a |= 1;
    }

    public void c(long j, RecyclerView.d0 d0Var) {
        this.b.n(j, d0Var);
    }

    public void d(RecyclerView.d0 d0Var, RecyclerView.l.c cVar) {
        a aVarB = (a) this.a.get(d0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.a.put(d0Var, aVarB);
        }
        aVarB.c = cVar;
        aVarB.a |= 8;
    }

    public void e(RecyclerView.d0 d0Var, RecyclerView.l.c cVar) {
        a aVarB = (a) this.a.get(d0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.a.put(d0Var, aVarB);
        }
        aVarB.b = cVar;
        aVarB.a |= 4;
    }

    public void f() {
        this.a.clear();
        this.b.c();
    }

    public RecyclerView.d0 g(long j) {
        return (RecyclerView.d0) this.b.i(j);
    }

    public boolean h(RecyclerView.d0 d0Var) {
        a aVar = (a) this.a.get(d0Var);
        return (aVar == null || (aVar.a & 1) == 0) ? false : true;
    }

    public boolean i(RecyclerView.d0 d0Var) {
        a aVar = (a) this.a.get(d0Var);
        return (aVar == null || (aVar.a & 4) == 0) ? false : true;
    }

    public void j() {
        a.a();
    }

    public void k(RecyclerView.d0 d0Var) {
        p(d0Var);
    }

    public final RecyclerView.l.c l(RecyclerView.d0 d0Var, int i) {
        a aVar;
        RecyclerView.l.c cVar;
        int iG = this.a.g(d0Var);
        if (iG >= 0 && (aVar = (a) this.a.m(iG)) != null) {
            int i2 = aVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                aVar.a = i3;
                if (i == 4) {
                    cVar = aVar.b;
                } else if (i == 8) {
                    cVar = aVar.c;
                } else {
                    py1.a("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    this.a.k(iG);
                    a.c(aVar);
                }
                return cVar;
            }
        }
        return null;
    }

    public RecyclerView.l.c m(RecyclerView.d0 d0Var) {
        return l(d0Var, 8);
    }

    public RecyclerView.l.c n(RecyclerView.d0 d0Var) {
        return l(d0Var, 4);
    }

    public void o(b bVar) {
        for (int size = this.a.size() - 1; size >= 0; size--) {
            RecyclerView.d0 d0Var = (RecyclerView.d0) this.a.j(size);
            a aVar = (a) this.a.k(size);
            int i = aVar.a;
            if ((i & 3) == 3) {
                bVar.a(d0Var);
            } else if ((i & 1) != 0) {
                RecyclerView.l.c cVar = aVar.b;
                if (cVar == null) {
                    bVar.a(d0Var);
                } else {
                    bVar.c(d0Var, cVar, aVar.c);
                }
            } else if ((i & 14) == 14) {
                bVar.b(d0Var, aVar.b, aVar.c);
            } else if ((i & 12) == 12) {
                bVar.d(d0Var, aVar.b, aVar.c);
            } else if ((i & 4) != 0) {
                bVar.c(d0Var, aVar.b, null);
            } else if ((i & 8) != 0) {
                bVar.b(d0Var, aVar.b, aVar.c);
            }
            a.c(aVar);
        }
    }

    public void p(RecyclerView.d0 d0Var) {
        a aVar = (a) this.a.get(d0Var);
        if (aVar == null) {
            return;
        }
        aVar.a &= -2;
    }

    public void q(RecyclerView.d0 d0Var) {
        for (int iQ = this.b.q() - 1; iQ >= 0; iQ--) {
            if (d0Var == this.b.r(iQ)) {
                this.b.p(iQ);
                break;
            }
        }
        a aVar = (a) this.a.remove(d0Var);
        if (aVar != null) {
            a.c(aVar);
        }
    }
}
