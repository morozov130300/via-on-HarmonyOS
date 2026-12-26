package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
import androidx.lifecycle.LiveData;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Callable;
import mark.via.common.rx.AutoDisposeViewModel;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class np0 extends AutoDisposeViewModel {
    public final lk f;
    public final cj g;
    public int h;
    public long i;
    public boolean o;
    public wj0 p;
    public boolean s;
    public final wt1 j = new wt1();
    public final wt1 k = new wt1();
    public final wt1 l = new wt1();
    public final wt1 m = new wt1();
    public final b41 n = new b41();
    public final qv2 q = new qv2();
    public boolean r = true;
    public List t = Collections.EMPTY_LIST;
    public final xz2 u = new xz2();
    public final xz2 v = new xz2();
    public final xz2 w = new xz2();
    public final xz2 x = new xz2();

    public np0(lk lkVar, cj cjVar) {
        this.f = lkVar;
        this.g = cjVar;
    }

    public static /* synthetic */ void l(np0 np0Var, List list) {
        np0Var.o = true;
        np0Var.n.c(list);
        np0Var.n.a(np0Var.U());
        np0Var.P();
    }

    public static /* synthetic */ void m(np0 np0Var, List list) {
        np0Var.t = list;
        np0Var.P();
    }

    public static /* synthetic */ m22 o(np0 np0Var, String str, String str2, String str3) {
        wi wiVarA;
        Bundle bundleC;
        if (str != null) {
            wiVarA = np0Var.g.u(str);
        } else if (str2 != null) {
            wiVarA = np0Var.g.a(str2);
        } else {
            np0Var.getClass();
            wiVarA = null;
        }
        ni niVarD = (wiVarA == null || f53.f(wiVarA.b())) ? null : np0Var.g.d(wiVarA.b());
        if (niVarD == null && (bundleC = xv.d().c("editbookmarkcache")) != null) {
            String string = bundleC.getString("id");
            if (!f53.f(string)) {
                niVarD = np0Var.g.d(string);
            }
        }
        if (niVarD == null) {
            niVarD = ni.r();
        }
        if (wiVarA == null) {
            wiVarA = new wi();
            wiVarA.j(null);
            if (str2 == null) {
                str2 = "https://";
            }
            wiVarA.n(str2);
            wiVarA.l(str3);
        }
        return new m22(wiVarA, niVarD);
    }

    public static /* synthetic */ f12 q(np0 np0Var, ni niVar) {
        return np0Var.g.k(niVar) ? f12.f(niVar) : f12.a();
    }

    public static /* synthetic */ void r(np0 np0Var, Boolean bool) {
        np0Var.getClass();
        if (bool.booleanValue()) {
            np0Var.w.o();
            np0Var.u.o();
        }
    }

    public static /* synthetic */ void t(np0 np0Var, m22 m22Var) {
        np0Var.k.m((wi) m22Var.a);
        np0Var.l.m((ni) m22Var.b);
        np0Var.n.a(np0Var.U());
        np0Var.r = true;
        np0Var.P();
    }

    public static /* synthetic */ void u(np0 np0Var, f12 f12Var) {
        np0Var.getClass();
        if (f12Var.d()) {
            np0Var.l.m((ni) f12Var.b());
            np0Var.r = true;
            np0Var.o = false;
            np0Var.N(true);
            np0Var.V(0);
        }
    }

    public static /* synthetic */ void v(np0 np0Var, Boolean bool) {
        np0Var.getClass();
        if (bool.booleanValue()) {
            np0Var.v.o();
            np0Var.u.o();
        }
    }

    public static /* synthetic */ Boolean w(np0 np0Var, boolean z, String str, String str2) {
        if (z) {
            np0Var.f.d(new xc1(str, str2));
            xh3.e().m(true);
        }
        wi wiVarR = np0Var.R();
        wiVarR.l(str2);
        wiVarR.n(str);
        wiVarR.i(np0Var.Q().b());
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        wiVarR.m(jCurrentTimeMillis);
        if (!f53.f(wiVarR.c())) {
            return Boolean.valueOf(np0Var.g.s(wiVarR.c(), wiVarR));
        }
        wiVarR.h(jCurrentTimeMillis);
        wiVarR.j(UUID.randomUUID().toString());
        if (np0Var.g.e(wiVarR)) {
            xv.a().e("editbookmarkcache").f(180).d("id", wiVarR.b()).a();
            return Boolean.TRUE;
        }
        wiVarR.j(null);
        return Boolean.FALSE;
    }

    public void A() {
        if (SystemClock.elapsedRealtime() - this.i < 300) {
            return;
        }
        this.i = SystemClock.elapsedRealtime();
        ((c03) nz2.k(new Callable() { // from class: lp0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                np0 np0Var = this.c;
                return Boolean.valueOf(np0Var.g.t(np0Var.R().c()));
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.c(this))).a(new l20() { // from class: mp0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                np0.r(this.c, (Boolean) obj);
            }
        }, new qx2());
    }

    public void B(final String str) {
        if (str == null) {
            str = "";
        }
        boolean z = this.s && str.isEmpty();
        this.s = !str.isEmpty();
        this.q.a(null);
        if (!str.isEmpty()) {
            this.t = Collections.EMPTY_LIST;
            P();
            this.q.a(((c03) nz2.k(new Callable() { // from class: hp0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.c.g.y(str, "", 0);
                }
            }).r(tk2.c()).n(j4.b()).t(ji2.c(this))).a(new l20() { // from class: ip0
                @Override // defpackage.l20
                public final void accept(Object obj) {
                    np0.m(this.c, (List) obj);
                }
            }, new qx2()));
        } else {
            if (z) {
                this.r = true;
            }
            if (this.o) {
                P();
            } else {
                M();
            }
        }
    }

    public LiveData C() {
        return this.l;
    }

    public LiveData D() {
        return this.m;
    }

    public LiveData E() {
        return this.k;
    }

    public LiveData F() {
        return this.w;
    }

    public LiveData G() {
        return this.u;
    }

    public LiveData H() {
        return this.x;
    }

    public LiveData I() {
        return this.j;
    }

    public int J() {
        return this.h;
    }

    public LiveData K() {
        return this.v;
    }

    public boolean L() {
        return this.s;
    }

    public final void M() {
        N(false);
    }

    public final void N(boolean z) {
        wj0 wj0Var = this.p;
        if (wj0Var != null && !wj0Var.isDisposed()) {
            if (!z) {
                return;
            } else {
                this.p.dispose();
            }
        }
        this.p = ((c03) nz2.k(new Callable() { // from class: jp0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ri.b(this.c.g.j(), "");
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.c(this))).a(new l20() { // from class: kp0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                np0.l(this.c, (List) obj);
            }
        }, new qx2());
    }

    public void O(final String str, final String str2, final String str3) {
        ((c03) nz2.k(new Callable() { // from class: bp0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return np0.o(this.c, str, str2, str3);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.c(this))).b(new l20() { // from class: ep0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                np0.t(this.c, (m22) obj);
            }
        });
    }

    public final void P() {
        if (this.s) {
            this.m.m(b41.b(this.t, U()));
        } else if (this.o) {
            this.m.m(this.n.e(U()));
        }
    }

    public ni Q() {
        ni niVar = (ni) this.l.e();
        if (niVar != null) {
            return niVar;
        }
        di2.a("Bookmark folder cannot be null");
        return null;
    }

    public wi R() {
        wi wiVar = (wi) this.k.e();
        if (wiVar != null) {
            return wiVar;
        }
        di2.a("Bookmark item cannot be null");
        return null;
    }

    public void S(final String str, final String str2, final boolean z) {
        if (SystemClock.elapsedRealtime() - this.i < 300) {
            return;
        }
        this.i = SystemClock.elapsedRealtime();
        ((c03) nz2.k(new Callable() { // from class: cp0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return np0.w(this.c, z, str, str2);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.c(this))).b(new l20() { // from class: dp0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                np0.v(this.c, (Boolean) obj);
            }
        });
    }

    public void T(String str) {
        List<yu2> list = (List) this.m.e();
        if (list == null) {
            return;
        }
        if (str == null) {
            str = "";
        }
        for (yu2 yu2Var : list) {
            if (str.equals(yu2Var.a().b())) {
                this.l.m(yu2Var.a());
                P();
                V(0);
                return;
            }
        }
    }

    public final String U() {
        ni niVar = (ni) this.l.e();
        return niVar == null ? "" : niVar.b();
    }

    public void V(int i) {
        if (i == 1) {
            this.n.a(U());
            this.r = true;
            if (this.o) {
                P();
            } else {
                M();
            }
        } else if (this.s) {
            this.s = false;
            this.q.a(null);
        }
        this.j.m(Integer.valueOf(i));
    }

    public void W(int i) {
        this.x.m(Integer.valueOf(i));
    }

    public void X(int i) {
        this.h = i;
    }

    public void Y(String str) {
        if (this.s || !this.n.d(str)) {
            return;
        }
        P();
    }

    public void x() {
        this.u.o();
    }

    public boolean y() {
        boolean z = this.r;
        this.r = false;
        return z;
    }

    public void z(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        final ni niVarH = ni.h(str);
        niVarH.o(Q().b());
        ((c03) nz2.k(new Callable() { // from class: fp0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return np0.q(this.c, niVarH);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.c(this))).a(new l20() { // from class: gp0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                np0.u(this.c, (f12) obj);
            }
        }, new qx2());
    }
}
