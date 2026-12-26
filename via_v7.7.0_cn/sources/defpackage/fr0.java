package defpackage;

import android.os.SystemClock;
import androidx.lifecycle.LiveData;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Callable;
import mark.via.common.rx.AutoDisposeViewModel;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class fr0 extends AutoDisposeViewModel {
    public final lk f;
    public final cj g;
    public final wt1 h = new wt1();
    public final wt1 i = new wt1();
    public final wt1 j = new wt1();
    public final xz2 k = new xz2();
    public boolean l = false;
    public boolean m = false;
    public long n;

    public fr0(lk lkVar, cj cjVar) {
        this.f = lkVar;
        this.g = cjVar;
    }

    public static /* synthetic */ m22 l(fr0 fr0Var, String str, String str2, String str3, String str4) {
        wi wiVarA;
        fr0Var.getClass();
        if (f53.f(str)) {
            wiVarA = f53.f(str2) ? fr0Var.g.a(str2) : null;
        } else {
            wiVarA = fr0Var.g.u(str);
        }
        ni niVarD = (wiVarA == null || f53.f(wiVarA.b())) ? null : fr0Var.g.d(wiVarA.b());
        if (niVarD == null && !f53.f(str3)) {
            niVarD = fr0Var.g.d(str3);
        }
        if (niVarD == null) {
            niVarD = ni.r();
        }
        if (wiVarA == null) {
            fr0Var.l = true;
            wiVarA = new wi();
            wiVarA.j(null);
            if (str2 == null) {
                str2 = "https://";
            }
            wiVarA.n(str2);
            wiVarA.l(str4);
        }
        return new m22(wiVarA, niVarD);
    }

    public static /* synthetic */ Boolean m(fr0 fr0Var, String str, String str2, boolean z) {
        wi wiVarA = fr0Var.A();
        wiVarA.l(str);
        wiVarA.n(str2);
        wiVarA.i(fr0Var.z().b());
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        wiVarA.m(jCurrentTimeMillis);
        if (z) {
            fr0Var.f.d(new xc1(str2, str));
            xh3.e().m(true);
        }
        if (!f53.f(wiVarA.c())) {
            return Boolean.valueOf(fr0Var.g.s(wiVarA.c(), wiVarA));
        }
        wiVarA.h(jCurrentTimeMillis);
        wiVarA.j(UUID.randomUUID().toString());
        if (fr0Var.g.e(wiVarA)) {
            return Boolean.TRUE;
        }
        wiVarA.j(null);
        return Boolean.FALSE;
    }

    public static /* synthetic */ void n(fr0 fr0Var, Boolean bool) {
        fr0Var.getClass();
        if (bool.booleanValue()) {
            fr0Var.m = false;
            fr0Var.l = false;
            fr0Var.k.m(fr0Var.A());
        }
    }

    public static /* synthetic */ void p(fr0 fr0Var, m22 m22Var) {
        fr0Var.h.m((wi) m22Var.a);
        fr0Var.i.m((ni) m22Var.b);
        fr0Var.x();
    }

    public wi A() {
        wi wiVar = (wi) this.h.e();
        if (wiVar != null) {
            return wiVar;
        }
        di2.a("Bookmark item cannot be null");
        return null;
    }

    public void B(final String str, final String str2, final boolean z) {
        if (SystemClock.elapsedRealtime() - this.n < 300) {
            return;
        }
        this.n = SystemClock.elapsedRealtime();
        ((c03) nz2.k(new Callable() { // from class: br0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return fr0.m(this.c, str2, str, z);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.c(this))).b(new l20() { // from class: cr0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                fr0.n(this.c, (Boolean) obj);
            }
        });
    }

    public void C(ni niVar) {
        this.i.m(niVar);
        x();
    }

    public void D(final String str) {
        ((as1) pr1.i(new Callable() { // from class: dr0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.c.g.d(str);
            }
        }).o(tk2.c()).l(j4.b()).q(ji2.c(this))).a(new l20() { // from class: er0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                this.c.C((ni) obj);
            }
        }, new qx2());
    }

    public void E(boolean z) {
        this.m = z;
    }

    public LiveData r() {
        return this.i;
    }

    public LiveData s() {
        return this.j;
    }

    public LiveData t() {
        return this.h;
    }

    public LiveData u() {
        return this.k;
    }

    public boolean v() {
        return this.l;
    }

    public boolean w() {
        return this.m;
    }

    public void x() {
        c03 c03Var = (c03) nz2.k(new Callable() { // from class: ar0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                fr0 fr0Var = this.c;
                return ri.b(fr0Var.g.j(), fr0Var.z().b());
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.c(this));
        wt1 wt1Var = this.j;
        Objects.requireNonNull(wt1Var);
        c03Var.a(new gq0(wt1Var), new qx2());
    }

    public void y(final String str, final String str2, final String str3, final String str4) {
        ((c03) nz2.k(new Callable() { // from class: yq0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return fr0.l(this.c, str, str3, str4, str2);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.c(this))).b(new l20() { // from class: zq0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                fr0.p(this.c, (m22) obj);
            }
        });
    }

    public ni z() {
        ni niVar = (ni) this.i.e();
        if (niVar != null) {
            return niVar;
        }
        di2.a("Bookmark folder cannot be null");
        return null;
    }
}
