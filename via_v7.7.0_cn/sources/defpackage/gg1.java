package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.k;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.e;
import com.tuyafeng.support.dialog.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import mark.via.settings.search.SettingsSearchLocator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class gg1 extends ag2 {
    public hg1 u0;
    public st1 v0;

    public static /* synthetic */ void c3(gg1 gg1Var, View view, int i, jc3 jc3Var) {
        gg1Var.getClass();
        if (jc3Var.d() == 2) {
            gg1Var.k3();
        } else {
            gg1Var.q3();
        }
    }

    public static /* synthetic */ void d3(gg1 gg1Var, int i, View view, int i2, long j) {
        if (i2 == i) {
            gg1Var.getClass();
        } else {
            gg1Var.u0.u(i2 == 2, i2 != 1);
        }
    }

    public static /* synthetic */ void j3(gg1 gg1Var, View view, a.d dVar) {
        gg1Var.getClass();
        String strF = q03.f(dVar.c[0]);
        hg1 hg1Var = gg1Var.u0;
        hg1Var.l(strF, !hg1Var.q());
    }

    private void k3() {
        a.m(F()).k0(dc2.p).P(U0(this.u0.q() ? dc2.G6 : dc2.F6)).j("", "www.example.com", 1).d0(dc2.U8, new a.c() { // from class: dg1
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                gg1.j3(this.a, view, dVar);
            }
        }).V(dc2.U0, null).m0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m3(final String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        a.m(F()).l0(q03.e(str)).j0(new String[]{U0(dc2.P), U0(dc2.w0)}, !this.u0.r(str) ? 1 : 0, new a.InterfaceC0033a() { // from class: ag1
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view, int i, long j) {
                this.a.u0.l(str, i == 0);
            }
        }).d0(dc2.U8, null).Z(dc2.d3, new View.OnClickListener() { // from class: bg1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.u0.t(str);
            }
        }).m0();
    }

    public static List o3(Context context) {
        ex2 ex2Var = new ex2(context, gg1.class, dc2.Qc, dc2.hd, dc2.E6);
        ex2Var.b(1, dc2.E6, new String[0]);
        ex2Var.b(2, dc2.p, new String[0]);
        return ex2Var.f();
    }

    private void p3() {
        this.u0.p().g(Y0(), new fx1() { // from class: eg1
            @Override // defpackage.fx1
            public final void a(Object obj) {
                gg1 gg1Var = this.a;
                gg1Var.r3(gg1Var.l3((so3) obj, gg1Var.u0.m()));
            }
        });
        this.u0.n().g(Y0(), new fx1() { // from class: fg1
            @Override // defpackage.fx1
            public final void a(Object obj) {
                gg1 gg1Var = this.a;
                gg1Var.r3(gg1Var.l3(gg1Var.u0.o(), (lz2) obj));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r3(List list) {
        e.C0016e c0016eB = e.b(new k82(this.v0.H(), list));
        this.v0.M(list);
        c0016eB.c(this.v0);
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.t0.setLayoutManager(new LinearLayoutManager(F()));
        this.t0.setItemAnimator(new d());
        st1 st1Var = new st1(Collections.EMPTY_LIST);
        this.v0 = st1Var;
        st1Var.L(jc3.class, new lc3(new gz1() { // from class: yf1
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                gg1.c3(this.a, view2, i, (jc3) obj);
            }
        }));
        this.v0.L(m13.class, new o13(new a03() { // from class: zf1
            @Override // defpackage.a03
            public final void a(Object obj) {
                this.a.m3((String) obj);
            }
        }));
        this.v0.L(l82.class, new m82());
        this.t0.setAdapter(this.v0);
        SettingsSearchLocator.b(this, this.t0);
        p3();
        this.u0.s();
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.b(pe3Var, U0(dc2.E6));
    }

    public final List l3(so3 so3Var, lz2 lz2Var) {
        ArrayList arrayList = new ArrayList();
        boolean z = so3Var == null || so3Var.q() || so3Var.r();
        if (so3Var == null) {
            arrayList.add(new jc3(1, U0(dc2.E6)));
        } else {
            arrayList.add(new jc3(1, U0(dc2.E6), n3(so3Var.q(), so3Var.r())));
        }
        arrayList.add(new jc3(2, mb2.l, U0(dc2.p)));
        if (lz2Var != null) {
            if (lz2Var.i() != null && !lz2Var.i().isEmpty()) {
                arrayList.add(new l82(U0(dc2.B0)));
                Iterator it = lz2Var.i().iterator();
                while (it.hasNext()) {
                    arrayList.add(new m13((String) it.next()));
                }
            }
            if (lz2Var.j() != null && !lz2Var.j().isEmpty()) {
                arrayList.add(new l82(U0(z ? dc2.T : dc2.z4)));
                Iterator it2 = lz2Var.j().iterator();
                while (it2.hasNext()) {
                    arrayList.add(new m13((String) it2.next()));
                }
            }
        }
        return arrayList;
    }

    public final String n3(boolean z, boolean z2) {
        if (z2) {
            return U0(dc2.I6);
        }
        return z ? U0(dc2.H6) : U0(dc2.B0);
    }

    public final void q3() {
        final int i;
        so3 so3VarO = this.u0.o();
        if (so3VarO == null) {
            return;
        }
        String[] strArr = {U0(dc2.C6), U0(dc2.B6), U0(dc2.A6)};
        if (so3VarO.r()) {
            i = 2;
        } else {
            i = so3VarO.q() ? 0 : 1;
        }
        a.m(F()).l0(U0(dc2.E6)).j0(strArr, i, new a.InterfaceC0033a() { // from class: cg1
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view, int i2, long j) {
                gg1.d3(this.a, i, view, i2, j);
            }
        }).m0();
    }

    @Override // androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        this.u0 = (hg1) new k(this, sg1.n()).a(hg1.class);
    }
}
