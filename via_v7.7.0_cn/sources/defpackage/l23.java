package defpackage;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.e;
import com.tuyafeng.support.dialog.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class l23 extends ag2 {
    public int A0;
    public r82 u0;
    public o03 v0;
    public st1 w0;
    public String x0;
    public int y0;
    public xt1 z0;

    private void J3() {
        ((c03) nz2.k(new Callable() { // from class: j23
            @Override // java.util.concurrent.Callable
            public final Object call() {
                l23 l23Var = this.c;
                return l23Var.y3(l23Var.z0, l23Var.x0);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: k23
            @Override // defpackage.l20
            public final void accept(Object obj) {
                this.c.T3((List) obj);
            }
        }, new qx2());
    }

    public static Bundle M3(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("domain", str);
        return bundle;
    }

    public static Bundle N3(String str, int i) {
        Bundle bundle = new Bundle();
        bundle.putString("domain", str);
        bundle.putInt("flags", i);
        return bundle;
    }

    private void O3() {
        int i;
        Bundle bundle = new Bundle();
        g03 g03VarF = this.v0.f(this.x0, true);
        if ((g03VarF != null || this.z0.r()) && (g03VarF == null || g03VarF.equals(this.z0))) {
            i = 0;
        } else {
            boolean zR = this.z0.r();
            o03 o03Var = this.v0;
            if (zR) {
                o03Var.b(this.x0);
            } else {
                o03Var.e(this.x0, this.z0);
            }
            i = 1;
        }
        int i2 = (this.y0 & 1) == 0 ? i : 1;
        if ((this.A0 & 2) != 0) {
            i2 |= 2;
        }
        if (i2 != 0) {
            bundle.putInt("changed", i2);
        }
        I0().y1("result", bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P3(View view, int i, u73 u73Var) {
        if (u73Var.d() == 1) {
            this.z0.P(true ^ u73Var.j());
            J3();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q3(View view, int i, jc3 jc3Var) {
        switch (jc3Var.d()) {
            case 2:
                V3();
                break;
            case 3:
                C3();
                break;
            case 4:
                H3();
                break;
            case 5:
                x3();
                break;
            case 6:
                I3();
                break;
            case 7:
                A3();
                break;
            case 9:
                R3();
                break;
            case 10:
                S3();
                break;
            case 11:
                L3();
                break;
            case 12:
                z3();
                break;
            case 13:
                K3();
                break;
            case 14:
                U3();
                break;
            case 15:
                G3();
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T3(List list) {
        e.C0016e c0016eB = e.b(new k82(this.w0.H(), list));
        this.w0.M(list);
        c0016eB.c(this.w0);
    }

    public static /* synthetic */ void c3(l23 l23Var, View view, int i, long j) {
        xt1 xt1Var = l23Var.z0;
        if (i == 0) {
            xt1Var.I();
        } else {
            xt1Var.V(i == 1);
        }
        l23Var.J3();
    }

    public static /* synthetic */ void d3(l23 l23Var, View view, a.d dVar) {
        l23Var.getClass();
        if (e00.e(dVar.c, 1)) {
            return;
        }
        l23Var.z0.N(dVar.c[0].trim());
        l23Var.z0.a0(-999);
        l23Var.J3();
    }

    public static /* synthetic */ void e3(l23 l23Var) {
        l23Var.getClass();
        uu.T();
        l23Var.z0.C();
        l23Var.J3();
    }

    public static /* synthetic */ void f3(l23 l23Var, View view, int i, long j) {
        xt1 xt1Var = l23Var.z0;
        if (i == 0) {
            xt1Var.E();
        } else {
            xt1Var.O(i == 1);
        }
        l23Var.J3();
    }

    public static /* synthetic */ void h3(l23 l23Var, View view, int i, long j) {
        if (i == 0) {
            l23Var.z0.Y(0);
        } else {
            xt1 xt1Var = l23Var.z0;
            if (i == 3) {
                xt1Var.Y(3);
            } else {
                xt1Var.Y(i != 2 ? 1 : 2);
            }
        }
        l23Var.J3();
    }

    public static /* synthetic */ void i3(l23 l23Var, Integer num) {
        l23Var.z0.Z(num.intValue());
        l23Var.J3();
    }

    public static /* synthetic */ void k3(l23 l23Var, View view, int i, long j) {
        if (i == 0) {
            l23Var.z0.L(0);
        } else {
            xt1 xt1Var = l23Var.z0;
            if (i == 3) {
                xt1Var.L(3);
            } else {
                xt1Var.L(i != 2 ? 1 : 2);
            }
        }
        l23Var.J3();
    }

    public static /* synthetic */ void l3(l23 l23Var, View view, int i, long j) {
        xt1 xt1Var = l23Var.z0;
        if (i == 0) {
            xt1Var.G();
        } else {
            xt1Var.T(i == 1);
        }
        l23Var.J3();
    }

    public static /* synthetic */ void n3(l23 l23Var, View view, int i, long j) {
        if (i == 0) {
            l23Var.z0.K(0);
        } else {
            xt1 xt1Var = l23Var.z0;
            if (i == 3) {
                xt1Var.K(3);
            } else {
                xt1Var.K(i != 2 ? 1 : 2);
            }
        }
        l23Var.J3();
    }

    public static /* synthetic */ void o3(l23 l23Var, View view) {
        l23Var.z0.Z(0);
        l23Var.J3();
    }

    public static /* synthetic */ void p3(l23 l23Var, View view, int i, long j) {
        if (i == 0) {
            l23Var.z0.W(0);
        } else {
            xt1 xt1Var = l23Var.z0;
            if (i == 3) {
                xt1Var.W(3);
            } else {
                xt1Var.W(i != 2 ? 1 : 2);
            }
        }
        uu.T();
        l23Var.J3();
    }

    public static /* synthetic */ void q3(l23 l23Var, View view, int i, long j) {
        xt1 xt1Var = l23Var.z0;
        if (i == 0) {
            xt1Var.B();
        } else {
            xt1Var.J(i == 1);
        }
        l23Var.J3();
    }

    public static /* synthetic */ void r3(l23 l23Var, View view, int i, long j) {
        xt1 xt1Var = l23Var.z0;
        if (i == 0) {
            xt1Var.D();
        } else {
            xt1Var.M(i == 1);
        }
        l23Var.J3();
    }

    public static /* synthetic */ void s3(final l23 l23Var, View view) {
        l23Var.getClass();
        mj0.g(view.getContext(), l23Var.V0(dc2.yb, l23Var.x0), dc2.vb, new Runnable() { // from class: r13
            @Override // java.lang.Runnable
            public final void run() {
                l23.e3(this.c);
            }
        }).r0(view);
    }

    public static /* synthetic */ void u3(l23 l23Var, List list, View view, int i, long j) {
        l23Var.getClass();
        rw2 rw2Var = (rw2) list.get(i);
        if (rw2Var.d() == -999) {
            l23Var.B3();
            return;
        }
        if (rw2Var.d() == l23Var.z0.j()) {
            return;
        }
        int iD = rw2Var.d();
        xt1 xt1Var = l23Var.z0;
        if (iD == -1000) {
            xt1Var.a0(-1000);
            l23Var.J3();
        } else {
            xt1Var.a0(rw2Var.d());
            l23Var.J3();
        }
    }

    public static /* synthetic */ void v3(l23 l23Var, View view, int i, long j) {
        if (i == 0) {
            l23Var.z0.X(0);
        } else {
            xt1 xt1Var = l23Var.z0;
            if (i == 3) {
                xt1Var.X(3);
            } else {
                xt1Var.X(i != 2 ? 1 : 2);
            }
        }
        l23Var.J3();
    }

    public static /* synthetic */ void w3(l23 l23Var, View view, int i, long j) {
        xt1 xt1Var = l23Var.z0;
        if (i == 0) {
            xt1Var.H();
        } else {
            xt1Var.U(i != 2);
        }
        l23Var.J3();
    }

    public final void A3() {
        int iE = this.u0.f2().e();
        String strE3 = E3(iE != 2, false);
        if (iE == 3) {
            strE3 = U0(dc2.c0);
        }
        a.m(F()).k0(dc2.u1).j0(new String[]{W3(strE3), D3(true, false), D3(false, false), U0(dc2.c0)}, this.z0.b(), new a.InterfaceC0033a() { // from class: x13
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view, int i, long j) {
                l23.k3(this.a, view, i, j);
            }
        }).d0(dc2.U8, null).m0();
    }

    public final void B3() {
        a.m(F()).k0(dc2.A).w(false).j(this.z0.c(null), U0(dc2.w), 3).d0(dc2.U8, new a.c() { // from class: c23
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                l23.d3(this.a, view, dVar);
            }
        }).V(dc2.U0, null).m0();
    }

    public final void C3() {
        int i;
        if (this.z0.q()) {
            i = this.z0.p(false) ? 1 : 2;
        } else {
            i = 0;
        }
        a.m(F()).k0(dc2.n3).j0(new String[]{F3(this.u0.f2().l(), true), F3(true, false), F3(false, false)}, i, new a.InterfaceC0033a() { // from class: e23
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view, int i2, long j) {
                l23.f3(this.a, view, i2, j);
            }
        }).d0(dc2.U8, null).m0();
    }

    public final String D3(boolean z, boolean z2) {
        if (z2) {
            return W3(E3(z, false));
        }
        return z ? U0(dc2.P) : U0(dc2.w0);
    }

    public final String E3(boolean z, boolean z2) {
        if (z2) {
            return W3(E3(z, false));
        }
        return z ? U0(dc2.T) : U0(dc2.B0);
    }

    public final String F3(boolean z, boolean z2) {
        if (z2) {
            return W3(F3(z, false));
        }
        return z ? U0(dc2.V8) : U0(dc2.S8);
    }

    public final void G3() {
        int i;
        if (this.z0.w()) {
            i = this.z0.v(false) ? 1 : 2;
        } else {
            i = 0;
        }
        a.m(F()).k0(dc2.Qa).j0(new String[]{F3(this.u0.f2().p(), true), F3(true, false), F3(false, false)}, i, new a.InterfaceC0033a() { // from class: g23
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view, int i2, long j) {
                l23.l3(this.a, view, i2, j);
            }
        }).d0(dc2.U8, null).m0();
    }

    public final void H3() {
        int i;
        if (this.z0.y()) {
            i = this.z0.x(false) ? 1 : 2;
        } else {
            i = 0;
        }
        so3 so3VarF2 = this.u0.f2();
        String strE3 = E3(so3VarF2.q(), false);
        if (so3VarF2.r()) {
            strE3 = U0(dc2.J6);
        }
        a.m(F()).k0(dc2.E6).j0(new String[]{W3(strE3), D3(true, false), D3(false, false)}, i, new a.InterfaceC0033a() { // from class: t13
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view, int i2, long j) {
                l23.w3(this.a, view, i2, j);
            }
        }).d0(dc2.U8, null).m0();
    }

    public final void I3() {
        int i;
        if (this.z0.A()) {
            i = this.z0.z(false) ? 1 : 2;
        } else {
            i = 0;
        }
        a.m(F()).k0(dc2.n7).j0(new String[]{D3(this.u0.f2().t(), true), D3(true, false), D3(false, false)}, i, new a.InterfaceC0033a() { // from class: h23
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view, int i2, long j) {
                l23.c3(this.a, view, i2, j);
            }
        }).d0(dc2.U8, null).m0();
    }

    public final void K3() {
        char c = this.u0.f2().u() ? (char) 3 : (char) 2;
        String strE3 = E3(c != 2, false);
        if (c == 3) {
            strE3 = U0(dc2.c0);
        }
        a.m(F()).k0(dc2.I7).j0(new String[]{W3(strE3), D3(true, false), D3(false, false), U0(dc2.c0)}, this.z0.f(), new a.InterfaceC0033a() { // from class: y13
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view, int i, long j) {
                l23.p3(this.a, view, i, j);
            }
        }).d0(dc2.U8, null).m0();
    }

    public final void L3() {
        char c = this.u0.f2().v() ? (char) 3 : (char) 2;
        String strE3 = E3(c != 2, false);
        if (c == 3) {
            strE3 = U0(dc2.c0);
        }
        a.m(F()).k0(dc2.c8).j0(new String[]{W3(strE3), D3(true, false), D3(false, false), U0(dc2.c0)}, this.z0.g(), new a.InterfaceC0033a() { // from class: f23
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view, int i, long j) {
                l23.v3(this.a, view, i, j);
            }
        }).d0(dc2.U8, null).m0();
    }

    public final void R3() {
        int iF = this.u0.f2().f();
        String strE3 = E3(iF != 2, false);
        if (iF == 3) {
            strE3 = U0(dc2.c0);
        }
        a.m(F()).k0(dc2.c9).j0(new String[]{W3(strE3), D3(true, false), D3(false, false), U0(dc2.c0)}, this.z0.h(), new a.InterfaceC0033a() { // from class: z13
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view, int i, long j) {
                l23.h3(this.a, view, i, j);
            }
        }).d0(dc2.U8, null).m0();
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.u0 = sg1.j();
        this.v0 = sg1.k();
        this.t0.setLayoutManager(new LinearLayoutManager(F()));
        this.t0.setItemAnimator(new d());
        st1 st1Var = new st1(Collections.EMPTY_LIST);
        this.w0 = st1Var;
        st1Var.L(u73.class, new w73(new gz1() { // from class: b23
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                this.a.P3(view2, i, (u73) obj);
            }
        }));
        this.w0.L(jc3.class, new lc3(new gz1() { // from class: d23
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                this.a.Q3(view2, i, (jc3) obj);
            }
        }));
        this.w0.L(l82.class, new m82());
        this.t0.setAdapter(this.w0);
        this.x0 = t0() != null ? t0().getString("domain", "www.example.com") : "www.example.com";
        this.y0 = t0() != null ? t0().getInt("flags", 0) : 0;
        xt1 xt1VarJ = this.v0.j(this.x0);
        this.z0 = xt1VarJ;
        if (xt1VarJ.r() && (this.y0 & 4) != 0) {
            this.z0.P(true);
        }
        J3();
    }

    public final void S3() {
        int i;
        if (this.z0.o()) {
            i = this.z0.n(true) ? 1 : 2;
        } else {
            i = 0;
        }
        a.m(F()).k0(dc2.W9).j0(new String[]{W3(this.u0.f2().k() ? E3(true, false) : U0(dc2.ba)), E3(true, false), U0(dc2.ba)}, i, new a.InterfaceC0033a() { // from class: w13
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view, int i2, long j) {
                l23.r3(this.a, view, i2, j);
            }
        }).d0(dc2.U8, null).m0();
    }

    public final void U3() {
        if ((this.y0 & 2) != 0) {
            this.A0 |= 2;
            f0().onBackPressed();
            return;
        }
        int iB0 = this.u0.B0();
        int i = this.z0.i(iB0);
        a aVarB = r23.b(F(), iB0, i, new m20() { // from class: u13
            @Override // defpackage.m20
            public final void accept(Object obj) {
                l23.i3(this.a, (Integer) obj);
            }
        });
        if (i == this.z0.i(0)) {
            aVarB.Z(dc2.vb, new View.OnClickListener() { // from class: v13
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    l23.o3(this.a, view);
                }
            });
        }
        aVarB.m0();
    }

    public final void V3() {
        String strG;
        final List listE = tk3.e(F());
        int iH0 = this.u0.h0();
        Iterator it = listE.iterator();
        while (true) {
            if (!it.hasNext()) {
                strG = "";
                break;
            }
            rw2 rw2Var = (rw2) it.next();
            if (rw2Var.d() == iH0) {
                strG = rw2Var.g();
                break;
            }
        }
        listE.add(0, rw2.l(-1000, W3(strG), null));
        listE.add(rw2.l(-999, U0(dc2.A), this.z0.c(null)));
        int size = listE.size();
        String[] strArr = new String[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            strArr[i2] = ((rw2) listE.get(i2)).g();
            if (((rw2) listE.get(i2)).d() == this.z0.j()) {
                i = i2;
            }
        }
        a.m(F()).k0(dc2.w).j0(strArr, i, new a.InterfaceC0033a() { // from class: s13
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view, int i3, long j) {
                l23.u3(this.a, listE, view, i3, j);
            }
        }).m0();
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.a(pe3Var, dc2.hd);
        pe3Var.g(new ds1(0, U0(dc2.vb), true), new View.OnClickListener() { // from class: q13
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l23.s3(this.a, view);
            }
        });
    }

    public final String W3(String str) {
        return V0(dc2.a3, str);
    }

    public final void x3() {
        int i;
        if (this.z0.m()) {
            i = this.z0.l(false) ? 1 : 2;
        } else {
            i = 0;
        }
        a.m(F()).k0(dc2.y0).j0(new String[]{F3(this.u0.f2().g(), true), F3(true, false), F3(false, false)}, i, new a.InterfaceC0033a() { // from class: i23
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view, int i2, long j) {
                l23.q3(this.a, view, i2, j);
            }
        }).d0(dc2.U8, null).m0();
    }

    @Override // androidx.fragment.app.Fragment
    public void y1() {
        O3();
        super.y1();
    }

    public final List y3(g03 g03Var, String str) {
        String strW3;
        String strE3;
        String strE4;
        String strE5;
        String strE6;
        so3 so3VarF2 = this.u0.f2();
        ArrayList arrayList = new ArrayList();
        boolean zS = g03Var.s();
        arrayList.add(new u73(1, V0(dc2.n4, str), zS));
        arrayList.add(new l82(U0(dc2.n2)));
        int i = g03Var.i(this.u0.B0());
        String strW4 = String.format(Locale.ROOT, "%d%%", Integer.valueOf(i));
        if (i != g03Var.i(0)) {
            strW4 = W3(strW4);
        }
        arrayList.add(new jc3(14, U0(dc2.pd), strW4, !zS));
        List<rw2> listE = tk3.e(F());
        String strW5 = null;
        listE.add(rw2.l(-999, g03Var.c(null), null));
        int iH0 = g03Var.j() == -1000 ? this.u0.h0() : g03Var.j();
        for (rw2 rw2Var : listE) {
            if (rw2Var.d() == iH0) {
                strW5 = rw2Var.g();
                break;
            }
        }
        if (g03Var.j() == -1000 && strW5 != null) {
            strW5 = W3(strW5);
        }
        arrayList.add(new jc3(2, U0(dc2.w), strW5, !zS));
        arrayList.add(new jc3(3, U0(dc2.n3), F3(g03Var.p(so3VarF2.l()), !g03Var.q()), !zS));
        if (g03Var.y()) {
            strW3 = E3(g03Var.x(false), false);
        } else {
            String strE7 = E3(so3VarF2.q(), false);
            if (so3VarF2.r()) {
                strE7 = U0(dc2.J6);
            }
            strW3 = W3(strE7);
        }
        arrayList.add(new jc3(4, U0(dc2.E6), strW3, !zS));
        arrayList.add(new l82(U0(dc2.a1)));
        arrayList.add(new jc3(5, U0(dc2.y0), F3(g03Var.l(so3VarF2.g()), !g03Var.m()), !zS));
        arrayList.add(new l82(U0(dc2.b1)));
        int iG = g03Var.g();
        if (iG == 0) {
            char c = so3VarF2.v() ? (char) 3 : (char) 2;
            String strE8 = E3(c != 2, false);
            if (c == 3) {
                strE8 = U0(dc2.c0);
            }
            strE3 = W3(strE8);
        } else if (iG == 3) {
            strE3 = U0(dc2.c0);
        } else {
            strE3 = E3(iG == 1, false);
        }
        arrayList.add(new jc3(11, U0(dc2.c8), strE3, !zS));
        int iA = g03Var.a();
        if (iA == 0) {
            char c2 = so3VarF2.i() ? (char) 3 : (char) 2;
            String strE9 = E3(c2 != 2, false);
            if (c2 == 3) {
                strE9 = U0(dc2.c0);
            }
            strE4 = W3(strE9);
        } else if (iA == 3) {
            strE4 = U0(dc2.c0);
        } else {
            strE4 = E3(iA == 1, false);
        }
        arrayList.add(new jc3(12, U0(dc2.Q0), strE4, !zS));
        int iB = g03Var.b();
        if (iB == 0) {
            int iE = so3VarF2.e();
            String strE10 = E3(iE != 2, false);
            if (iE == 3) {
                strE10 = U0(dc2.c0);
            }
            strE5 = W3(strE10);
        } else if (iB == 3) {
            strE5 = U0(dc2.c0);
        } else {
            strE5 = E3(iB == 1, false);
        }
        arrayList.add(new jc3(7, U0(dc2.u1), strE5, !zS));
        int iH = g03Var.h();
        boolean z = iH == 0;
        if (z) {
            iH = so3VarF2.f();
        }
        String strE11 = E3(iH != 2, false);
        if (iH == 3) {
            strE11 = U0(dc2.c0);
        }
        if (z) {
            strE11 = W3(strE11);
        }
        arrayList.add(new jc3(9, U0(dc2.c9), strE11, !zS));
        boolean zO = g03Var.o();
        String strE12 = g03Var.n(so3VarF2.k()) ? E3(true, false) : U0(dc2.ba);
        if (!zO) {
            strE12 = W3(strE12);
        }
        arrayList.add(new jc3(10, U0(dc2.W9), strE12, !zS));
        int iF = g03Var.f();
        if (iF == 0) {
            char c3 = so3VarF2.u() ? (char) 3 : (char) 2;
            String strE13 = E3(c3 != 2, false);
            if (c3 == 3) {
                strE13 = U0(dc2.c0);
            }
            strE6 = W3(strE13);
        } else if (iF == 3) {
            strE6 = U0(dc2.c0);
        } else {
            strE6 = E3(iF == 1, false);
        }
        arrayList.add(new jc3(13, U0(dc2.I7), strE6, !zS));
        arrayList.add(new l82(U0(dc2.Oc)));
        arrayList.add(new jc3(6, U0(dc2.n7), E3(g03Var.z(so3VarF2.t()), !g03Var.A()), !zS));
        arrayList.add(new jc3(15, U0(dc2.Qa), F3(g03Var.v(so3VarF2.p()), !g03Var.w()), !zS));
        return arrayList;
    }

    public final void z3() {
        char c = this.u0.f2().i() ? (char) 3 : (char) 2;
        String strE3 = E3(c != 2, false);
        if (c == 3) {
            strE3 = U0(dc2.c0);
        }
        a.m(F()).k0(dc2.Q0).j0(new String[]{W3(strE3), D3(true, false), D3(false, false), U0(dc2.c0)}, this.z0.a(), new a.InterfaceC0033a() { // from class: a23
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view, int i, long j) {
                l23.n3(this.a, view, i, j);
            }
        }).d0(dc2.U8, null).m0();
    }
}
