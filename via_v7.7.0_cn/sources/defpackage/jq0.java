package defpackage;

import android.os.SystemClock;
import androidx.lifecycle.LiveData;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Callable;
import mark.via.common.rx.AutoDisposeViewModel;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class jq0 extends AutoDisposeViewModel {
    public final cj f;
    public final wt1 g = new wt1();
    public final wt1 h = new wt1();
    public final wt1 i = new wt1();
    public final xz2 j = new xz2();
    public boolean k = false;
    public long l;

    public jq0(cj cjVar) {
        this.f = cjVar;
    }

    public static /* synthetic */ void l(jq0 jq0Var, m22 m22Var) {
        jq0Var.g.m((ni) m22Var.a);
        jq0Var.h.m((ni) m22Var.b);
        jq0Var.w();
    }

    public static /* synthetic */ void o(jq0 jq0Var, Boolean bool) {
        jq0Var.getClass();
        if (bool.booleanValue()) {
            jq0Var.k = false;
            jq0Var.j.m(jq0Var.y());
        }
    }

    public static /* synthetic */ m22 p(jq0 jq0Var, String str, String str2) {
        ni niVarD = jq0Var.f.d(str);
        if (niVarD == null) {
            jq0Var.k = true;
            niVarD = new ni();
            niVarD.p("");
        }
        if (str2 == null) {
            str2 = niVarD.d();
        }
        ni niVarD2 = !"".equals(str2) ? jq0Var.f.d(str2) : null;
        if (niVarD2 == null) {
            niVarD2 = ni.r();
        }
        return new m22(niVarD, niVarD2);
    }

    public static /* synthetic */ Boolean q(jq0 jq0Var, String str) {
        ni niVarY = jq0Var.y();
        niVarY.p(str);
        long jCurrentTimeMillis = System.currentTimeMillis() / 100;
        niVarY.q(jCurrentTimeMillis);
        if (f53.f(niVarY.b())) {
            niVarY.o(jq0Var.z().b());
            niVarY.m(UUID.randomUUID().toString());
            niVarY.l(jCurrentTimeMillis);
            if (jq0Var.f.k(niVarY)) {
                return Boolean.TRUE;
            }
            niVarY.m(null);
            return Boolean.FALSE;
        }
        ni niVarZ = jq0Var.z();
        if (!niVarZ.b().equals(niVarY.b())) {
            do {
                niVarZ = jq0Var.f.d(niVarZ.d());
                if (niVarZ == null || !niVarY.b().equals(niVarZ.b())) {
                }
            } while (niVarZ != null);
            niVarY.o(jq0Var.z().b());
        }
        return Boolean.valueOf(jq0Var.f.i(niVarY.b(), niVarY));
    }

    public void A(final String str) {
        if (SystemClock.elapsedRealtime() - this.l < 300) {
            return;
        }
        this.l = SystemClock.elapsedRealtime();
        ((c03) nz2.k(new Callable() { // from class: dq0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return jq0.q(this.c, str);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.c(this))).b(new l20() { // from class: eq0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                jq0.o(this.c, (Boolean) obj);
            }
        });
    }

    public void B(ni niVar) {
        this.h.m(niVar);
        w();
    }

    public void C(final String str) {
        ((as1) pr1.i(new Callable() { // from class: hq0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.c.f.d(str);
            }
        }).o(tk2.c()).l(j4.b()).q(ji2.c(this))).a(new l20() { // from class: iq0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                this.c.B((ni) obj);
            }
        }, new qx2());
    }

    public LiveData r() {
        return this.g;
    }

    public LiveData s() {
        return this.i;
    }

    public LiveData t() {
        return this.h;
    }

    public LiveData u() {
        return this.j;
    }

    public boolean v() {
        return this.k;
    }

    public void w() {
        c03 c03Var = (c03) nz2.k(new Callable() { // from class: fq0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                jq0 jq0Var = this.c;
                return ri.b(jq0Var.f.j(), jq0Var.z().b());
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.c(this));
        wt1 wt1Var = this.i;
        Objects.requireNonNull(wt1Var);
        c03Var.a(new gq0(wt1Var), new qx2());
    }

    public void x(final String str, final String str2) {
        ((c03) nz2.k(new Callable() { // from class: bq0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return jq0.p(this.c, str, str2);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.c(this))).a(new l20() { // from class: cq0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                jq0.l(this.c, (m22) obj);
            }
        }, new qx2());
    }

    public ni y() {
        ni niVar = (ni) this.g.e();
        if (niVar != null) {
            return niVar;
        }
        di2.a("Editing folder cannot be null");
        return null;
    }

    public ni z() {
        ni niVar = (ni) this.h.e();
        if (niVar != null) {
            return niVar;
        }
        di2.a("Parent folder cannot be null");
        return null;
    }
}
